package com.smp2.annuniatorService.toolsZX;

import java.nio.charset.StandardCharsets;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

import com.smp.common.MyApplicationContextUtil;
import com.smp.test.LogTestServer;

public class MessageProcessor {
    private static final int CORE_POOL_SIZE = Runtime.getRuntime().availableProcessors();
    private static final int MAX_POOL_SIZE = CORE_POOL_SIZE * 2;
    private static final int QUEUE_CAPACITY = 10000;
    private static final int BUFFER_SIZE = 1024 * 1024;

    private final BlockingQueue<byte[]> tcpDataQueue;
    private final BlockingQueue<byte[]> udpDataQueue;
    private final ExecutorService processExecutor;
    private final AtomicBoolean isRunning;
    private final WebSocketClientStart wsClient;
    //private final MessageProcessorMetrics metrics = new MessageProcessorMetrics();

    public MessageProcessor() {
        this.tcpDataQueue = new LinkedBlockingQueue<>(QUEUE_CAPACITY);
        this.udpDataQueue = new LinkedBlockingQueue<>(QUEUE_CAPACITY);
        this.isRunning = new AtomicBoolean(true);
        
        this.processExecutor = new ThreadPoolExecutor(
            2,
            2,
            60L,
            TimeUnit.SECONDS,
            new LinkedBlockingQueue<>(QUEUE_CAPACITY*2),
            new ThreadFactory() {
                private int counter = 0;
                @Override
                public Thread newThread(Runnable r) {
                    return new Thread(r, "Processor-" + counter++);
                }
            },
            new ThreadPoolExecutor.CallerRunsPolicy()
        );
        
        // 每30秒打印一次监控数据
//        ScheduledExecutorService scheduler = Executors.newSingleThreadScheduledExecutor(r -> {
//            Thread t = new Thread(r, "Metrics-Monitor");
//            t.setDaemon(true);
//            return t;
//        });
//        
//        scheduler.scheduleAtFixedRate(() -> {
//            metrics.logMetrics(udpDataQueue, tcpDataQueue);
//        }, 30, 30, TimeUnit.SECONDS);
        
        // 获取WebSocket客户端实例
        this.wsClient = MyApplicationContextUtil.getContext().getBean(WebSocketClientStart.class);
    }

    public void start() {	// 使用1个线程处理原始数据
        // 启动TCP数据处理线程
        //for (int i = 0; i < CORE_POOL_SIZE / 2; i++) {
            processExecutor.submit(new TcpProcessor());
        //}
        
        // 启动UDP数据处理线程
        //for (int i = 0; i < CORE_POOL_SIZE / 2; i++) {
            processExecutor.submit(new UdpProcessor());
        //}
    }

    public void processTcpData(byte[] data) {
        if (!tcpDataQueue.offer(data)) {
        	System.out.println("[MessageProcessor] TCP queue full, dropping message");
        }
    }

    public class UdpFlowControl {
        private static final int MAX_MESSAGES_PER_SECOND = 10000;
        private final AtomicInteger messageCount = new AtomicInteger(0);
        
        public UdpFlowControl() {
            // 每秒重置计数器
            Executors.newSingleThreadScheduledExecutor()
                .scheduleAtFixedRate(() -> messageCount.set(0), 
                    1, 1, TimeUnit.SECONDS);
        }
        
        public boolean canProcess() {
            return messageCount.incrementAndGet() <= MAX_MESSAGES_PER_SECOND;
        }
    }

    // 在消息处理中使用
    private final UdpFlowControl flowControl = new UdpFlowControl();
    
    public void processUdpData(byte[] data) {
        //metrics.recordReceived(MessageType.UDP);
        if (flowControl.canProcess()) {
            if (!udpDataQueue.offer(data)) {
                System.out.println("[MessageProcessor] UDP queue full, current size=" + udpDataQueue.size() 
                    + ", capacity=" + (udpDataQueue.remainingCapacity() + udpDataQueue.size()));
            } else {
                //System.out.println("[MessageProcessor] UDP data queued successfully, queue size=" + udpDataQueue.size());
            }
        } else {
            System.out.println("[MessageProcessor] Flow control triggered, dropping message");
        }
    }
    
 // 辅助方法：将字节数组转换为十六进制字符串
    private static String bytesToHex(byte[] bytes) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bytes) {
            sb.append(String.format("%02X ", b));
        }
        return sb.toString();
    }

    private class TcpProcessor implements Runnable {
        @Override
        public void run() {
            StringBuilder messageBuilder = new StringBuilder(BUFFER_SIZE);
            
            while (isRunning.get() && !Thread.currentThread().isInterrupted()) {
                try {
                    byte[] data = tcpDataQueue.poll(100, TimeUnit.MILLISECONDS);
                    if (data != null) {
                        processData(data, messageBuilder);
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                } catch (Exception e) {
                    LogTestServer.WriteDebugLog("[MessageProcessor] TCP processing error: " + e.getMessage());
                }
            }
        }
    }

    private class UdpProcessor implements Runnable {
        @Override
        public void run() {
            StringBuilder messageBuilder = new StringBuilder(BUFFER_SIZE);
            while (isRunning.get() && !Thread.currentThread().isInterrupted()) {
                try {
                    byte[] data = udpDataQueue.poll(100, TimeUnit.MILLISECONDS);
                    if (data != null) {
                    	processData_udp(data, messageBuilder);
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                } catch (Exception e) {
                    LogTestServer.WriteDebugLog("[MessageProcessor] UDP processing error: " + e.getMessage());
                }
            }
        }
    }

    private void processData(byte[] data, StringBuilder messageBuilder) {
        try {
            for (byte b : data) {
                if (b == (byte)0xFE) {	// 数据起点
                    messageBuilder.setLength(0);
                } else if (b == (byte)0xFD) {	// 数据结尾
                    String message = messageBuilder.toString();
                    if (!message.isEmpty()) {
                        //wsClient.HandleDataByThreadPool(message, message.getBytes(StandardCharsets.UTF_8));
                        wsClient.HandleData(message);
                    }
                    messageBuilder.setLength(0);
                } else if (b != (byte)0xFF) {
                    messageBuilder.append((char)b);
                }
            }
        } catch (Exception e) {
            LogTestServer.WriteDebugLog("[MessageProcessor] Data processing error: " + e.getMessage());
        }
    }
    private void processData_udp(byte[] data, StringBuilder messageBuilder) {
        try {
//            int messagesProcessed = 0;  // 添加计数器
//            // 预分配容量
//            if(messageBuilder.capacity() < data.length) {
//                messageBuilder = new StringBuilder(data.length);
//            }
//            messageBuilder.setLength(0);
            
            // 批量处理消息
            for (byte b : data) {
                if (b == (byte)0xFE) {
                    messageBuilder.setLength(0);
                } else if (b == (byte)0xFD) {
                    if (messageBuilder.length() > 0) {
                        String message = messageBuilder.toString();
                        wsClient.HandleDataByThreadPool(message, message.getBytes(StandardCharsets.UTF_8));
                        //messagesProcessed++;  // 增加计数
                        messageBuilder.setLength(0);
                    }
                } else if (b != (byte)0xFF) {
                    messageBuilder.append((char)b);
                }
            }
            
            // 记录处理的消息数
//            if (messagesProcessed > 0) {
//                //metrics.recordProcessed(MessageType.UDP, messagesProcessed);
//            }
        } catch (Exception e) {
            //metrics.recordError();  // 记录错误
            System.out.println("[MessageProcessor] UDP Data processing error: " + e.getMessage());
            e.printStackTrace();  // 添加详细错误信息
        }
    }

    public void shutdown() {
        isRunning.set(false);
        processExecutor.shutdown();
        try {
            if (!processExecutor.awaitTermination(5, TimeUnit.SECONDS)) {
                processExecutor.shutdownNow();
            }
        } catch (InterruptedException e) {
            processExecutor.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }
    public enum MessageType { TCP, UDP }
    public class MessageProcessorMetrics {    
        private final AtomicLong udpReceived = new AtomicLong();
        private final AtomicLong udpDropped = new AtomicLong();
        private final AtomicLong udpProcessed = new AtomicLong();
        private final AtomicLong udpErrors = new AtomicLong();
        
//        private final AtomicLong tcpReceived = new AtomicLong();
//        private final AtomicLong tcpDropped = new AtomicLong();
//        private final AtomicLong tcpProcessed = new AtomicLong();
//        private final AtomicLong tcpErrors = new AtomicLong();
        
        // 记录接收到的消息
        public void recordReceived(MessageType type) {
        	udpReceived.incrementAndGet();
        }
        
        // 记录丢弃的消息
        public void recordDropped(MessageType type) {
        	udpDropped.incrementAndGet();
        }
        
        // 记录处理的消息
        public void recordProcessed(MessageType type, int count) {
        	udpProcessed.addAndGet(count);        
        }
        
        // 记录错误
        public void recordError() {
        	udpErrors.incrementAndGet();
        }
        
        // 打印监控数据
        public void logMetrics(BlockingQueue<byte[]> udpQueue, BlockingQueue<byte[]> tcpQueue) {
            StringBuilder sb = new StringBuilder();
            sb.append("\n=== Message Processor Metrics ===\n");
            
            // UDP 指标
            sb.append("UDP Metrics:\n");
            sb.append(String.format("  Queue Size: %d/%d\n", udpQueue.size(), udpQueue.remainingCapacity() + udpQueue.size()));
            sb.append(String.format("  Received: %d\n", udpReceived.get()));
            sb.append(String.format("  Dropped: %d\n", udpDropped.get()));
            sb.append(String.format("  Processed: %d\n", udpProcessed.get()));
            sb.append(String.format("  Errors: %d\n", udpErrors.get()));
            
            // 计算处理率
            double udpDropRate = udpReceived.get() > 0 ? (double)udpDropped.get() / udpReceived.get() * 100 : 0;
            
            sb.append(String.format("UDP Drop Rate: %.2f%%\n", udpDropRate));
            
            System.out.println(sb.toString());
        }
    }
}