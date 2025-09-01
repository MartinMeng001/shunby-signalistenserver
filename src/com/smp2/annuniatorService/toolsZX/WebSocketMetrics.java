package com.smp2.annuniatorService.toolsZX;

import com.smp.test.LogTestServer;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class WebSocketMetrics {
    private final AtomicInteger processedMessageCount = new AtomicInteger(0);
    private final AtomicInteger failedMessageCount = new AtomicInteger(0);
    private final AtomicInteger queuedMessageCount = new AtomicInteger(0);
    private final AtomicInteger droppedMessageCount = new AtomicInteger(0);
    private final AtomicInteger sentMessageCount = new AtomicInteger(0);
    private final AtomicLong lastProcessTime = new AtomicLong(0);
    private final AtomicInteger activeConnections = new AtomicInteger(0);

    // 基本计数器操作
    public void incrementProcessedCount() {
        processedMessageCount.incrementAndGet();
        lastProcessTime.set(System.currentTimeMillis());
    }

    public void incrementFailedCount() {
        failedMessageCount.incrementAndGet();
    }

    public void incrementQueuedCount() {
        queuedMessageCount.incrementAndGet();
    }

    public void incrementDroppedCount() {
        droppedMessageCount.incrementAndGet();
    }

    public void incrementSentCount() {
        sentMessageCount.incrementAndGet();
    }

    // 连接计数器操作
    public void incrementActiveConnections() {
        activeConnections.incrementAndGet();
    }

    public void decrementActiveConnections() {
        activeConnections.decrementAndGet();
    }

    // 获取计数
    public int getProcessedCount() {
        return processedMessageCount.get();
    }

    public int getFailedCount() {
        return failedMessageCount.get();
    }

    public int getQueuedCount() {
        return queuedMessageCount.get();
    }

    public int getDroppedCount() {
        return droppedMessageCount.get();
    }

    public int getSentCount() {
        return sentMessageCount.get();
    }

    public int getActiveConnectionCount() {
        return activeConnections.get();
    }

    public long getLastProcessTime() {
        return lastProcessTime.get();
    }

    // 重置计数器
    public void resetCounters() {
        processedMessageCount.set(0);
        failedMessageCount.set(0);
        queuedMessageCount.set(0);
        droppedMessageCount.set(0);
        sentMessageCount.set(0);
        lastProcessTime.set(0);
    }

    // 记录指标
    public void logMetrics(BlockingQueue<String> messageQueue, BlockingQueue<String> sendQueue) {
        StringBuilder sb = new StringBuilder("\n=== WebSocket Client Metrics ===\n");
        
        // 消息统计
        sb.append(String.format("Processed Messages: %d\n", processedMessageCount.get()));
        sb.append(String.format("Failed Messages: %d\n", failedMessageCount.get()));
        sb.append(String.format("Queued Messages: %d\n", queuedMessageCount.get()));
        sb.append(String.format("Dropped Messages: %d\n", droppedMessageCount.get()));
        sb.append(String.format("Sent Messages: %d\n", sentMessageCount.get()));
        
        // 队列状态
        sb.append(String.format("Message Queue Size: %d/%d\n", 
            messageQueue.size(), messageQueue.remainingCapacity() + messageQueue.size()));
        sb.append(String.format("Send Queue Size: %d/%d\n", 
            sendQueue.size(), sendQueue.remainingCapacity() + sendQueue.size()));
        
        // 连接状态
        sb.append(String.format("Active Connections: %d\n", activeConnections.get()));
        
        // 处理时间
        long lastProcess = lastProcessTime.get();
        if (lastProcess > 0) {
            sb.append(String.format("Last Message Processed: %d ms ago\n", 
                System.currentTimeMillis() - lastProcess));
        }
        
        // 计算成功率
        int total = processedMessageCount.get() + failedMessageCount.get();
        if (total > 0) {
            double successRate = (processedMessageCount.get() * 100.0) / total;
            sb.append(String.format("Success Rate: %.2f%%\n", successRate));
        }
        
        LogTestServer.WriteDebugLog(sb.toString());
    }

    // 获取摘要信息
    public String getMetricsSummary() {
        return String.format("Processed: %d, Failed: %d, Queued: %d, Dropped: %d, Sent: %d, Active Connections: %d",
            processedMessageCount.get(),
            failedMessageCount.get(),
            queuedMessageCount.get(),
            droppedMessageCount.get(),
            sentMessageCount.get(),
            activeConnections.get());
    }
}