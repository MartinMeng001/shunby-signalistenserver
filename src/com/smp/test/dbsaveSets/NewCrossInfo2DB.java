package com.smp.test.dbsaveSets;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicLong;

import com.alibaba.fastjson.JSONObject;
import com.smp.common.dataobj.SignalData;
import com.smp.sysSet.serviceImpl.SignalService;

public class NewCrossInfo2DB {
	// 缓冲队列，存储待处理的信号机数据
    private final BlockingQueue<SignalDataItem> dataBuffer;
    // 线程池，用于异步处理数据库操作
    private final ExecutorService processingExecutor;
    // 批处理线程池，用于批量处理数据
    private final ScheduledExecutorService batchExecutor;
    
    // 信号机服务
    private final SignalService signalService;
    // 统计信息
    private final AtomicLong receivedCount = new AtomicLong(0);
    private final AtomicLong processedCount = new AtomicLong(0);
    private final AtomicLong errorCount = new AtomicLong(0);
    
    // 配置参数
    private final int bufferCapacity;
    private final int batchSize;
    private final long batchTimeoutMs;
    private final int processingThreads;
    
    // 运行状态
    private volatile boolean running = false;
    
    // 重复数据检测缓存（防止短时间内重复处理同一设备数据）
    private final Map<String, Long> lastProcessTime = new ConcurrentHashMap<>();
    private final long duplicateDetectionWindowMs = 5000; // 5秒内的重复数据忽略
    /**
     * 构造函数
     * @param bufferCapacity 缓冲区容量
     * @param batchSize 批处理大小
     * @param batchTimeoutMs 批处理超时时间（毫秒）
     * @param processingThreads 处理线程数
     */
    public NewCrossInfo2DB(int bufferCapacity, int batchSize, long batchTimeoutMs, int processingThreads) {
        this.bufferCapacity = bufferCapacity;
        this.batchSize = batchSize;
        this.batchTimeoutMs = batchTimeoutMs;
        this.processingThreads = processingThreads;
        
        // 初始化缓冲队列
        this.dataBuffer = new LinkedBlockingQueue<>(bufferCapacity);
        
        // 初始化线程池
        this.processingExecutor = Executors.newFixedThreadPool(processingThreads, 
            new ThreadFactory() {
                private int counter = 0;
                @Override
                public Thread newThread(Runnable r) {
                    Thread t = new Thread(r, "SignalDataProcessor-" + (++counter));
                    t.setDaemon(true);
                    return t;
                }
            });
            
        this.batchExecutor = Executors.newScheduledThreadPool(2,
            new ThreadFactory() {
                private int counter = 0;
                @Override
                public Thread newThread(Runnable r) {
                    Thread t = new Thread(r, "SignalDataBatchProcessor-" + (++counter));
                    t.setDaemon(true);
                    return t;
                }
            });
        
        this.signalService = new SignalService();
    }
    /**
     * 默认构造函数，使用默认配置
     */
    public NewCrossInfo2DB() {
        this(100, 50, 5000, 1); // 默认：100容量，50批处理，5秒超时，1个处理线程
    }
    /**
     * 启动缓冲处理系统
     */
    public void start() {
        if (running) {
            System.out.println("SignalDataBufferSystem 已经在运行中");
            return;
        }
        
        running = true;
        System.out.println("启动 SignalDataBufferSystem...");
        
        // 启动数据处理线程
        for (int i = 0; i < processingThreads; i++) {
            processingExecutor.submit(new DataProcessor());
        }
        
        // 启动批处理线程
        batchExecutor.scheduleWithFixedDelay(new BatchProcessor(), 
            batchTimeoutMs, batchTimeoutMs, TimeUnit.MILLISECONDS);
        
        // 启动统计线程 - 正常不需要启动该线程
        //batchExecutor.scheduleWithFixedDelay(new StatisticsReporter(), 
        //    30000, 30000, TimeUnit.MILLISECONDS); // 每30秒输出一次统计
        
        System.out.println("SignalDataBufferSystem 启动完成");
    }
    /**
     * 停止缓冲处理系统
     */
    public void stop() {
        if (!running) {
            return;
        }
        
        running = false;
        System.out.println("正在停止 SignalDataBufferSystem...");
        
        // 处理剩余数据
        processRemainingData();
        
        // 关闭线程池
        processingExecutor.shutdown();
        batchExecutor.shutdown();
        
        try {
            if (!processingExecutor.awaitTermination(30, TimeUnit.SECONDS)) {
                processingExecutor.shutdownNow();
            }
            if (!batchExecutor.awaitTermination(10, TimeUnit.SECONDS)) {
                batchExecutor.shutdownNow();
            }
        } catch (InterruptedException e) {
            processingExecutor.shutdownNow();
            batchExecutor.shutdownNow();
            Thread.currentThread().interrupt();
        }
        
        System.out.println("SignalDataBufferSystem 已停止");
    }
    /**
     * 接收实时上传的信号机数据（主要入口方法）
     * @param jsonData JSON格式的信号机数据
     * @return 是否成功添加到缓冲区
     */
    public boolean receiveSignalData(String jsonData) {
        if (!running) {
            System.err.println("SignalDataBufferSystem 未运行，忽略数据");
            return false;
        }
        
        try {
            // 解析JSON数据
            JSONObject jsonObject = JSONObject.parseObject(jsonData);
            SignalDataItem dataItem = parseSignalData(jsonObject);
            
            if (dataItem == null) {
                System.err.println("无效的信号机数据: " + jsonData);
                return false;
            }
            
            // 重复数据检测
            if (isDuplicateData(dataItem)) {
                System.out.println("检测到重复数据，忽略: " + dataItem.getSignalIp());
                return true; // 返回true，因为这不是错误
            }
            
            // 添加到缓冲队列
            boolean added = dataBuffer.offer(dataItem);
            if (added) {
                receivedCount.incrementAndGet();
                updateLastProcessTime(dataItem.getSignalIp());
                return true;
            } else {
                System.err.println("缓冲区已满，丢弃数据: " + dataItem.getSignalIp());
                return false;
            }
            
        } catch (Exception e) {
            System.err.println("接收信号机数据时发生异常: " + e.getMessage());
            errorCount.incrementAndGet();
            return false;
        }
    }
    public boolean deleteSignalData(String jsonData) {
        if (!running) {
            System.err.println("SignalDataBufferSystem 未运行，忽略数据");
            return false;
        }
        
        try {
            // 解析JSON数据
            JSONObject jsonObject = JSONObject.parseObject(jsonData);
            SignalDataItem dataItem = deleteSignalData(jsonObject);
            
            if (dataItem == null) {
                System.err.println("无效的信号机数据: " + jsonData);
                return false;
            }
            
            // 重复数据检测
            if (isDuplicateData(dataItem)) {
                System.out.println("检测到重复数据，忽略: " + dataItem.getSignalIp());
                return true; // 返回true，因为这不是错误
            }
            
            // 添加到缓冲队列
            boolean added = dataBuffer.offer(dataItem);
            if (added) {
                receivedCount.incrementAndGet();
                updateLastProcessTime(dataItem.getSignalIp());
                return true;
            } else {
                System.err.println("缓冲区已满，丢弃数据: " + dataItem.getSignalIp());
                return false;
            }
            
        } catch (Exception e) {
            System.err.println("接收信号机数据时发生异常: " + e.getMessage());
            errorCount.incrementAndGet();
            return false;
        }
    }
    /**
     * 接收实时上传的信号机数据（重载方法）
     * @param signalType 信号机类型
     * @param lon 经度（高德坐标）
     * @param signalIp 信号机IP
     * @param crossName 路口名称
     * @param lat 纬度（高德坐标）
     * @return 是否成功添加到缓冲区
     */
    public boolean receiveSignalData(int signalType, double lon, String signalIp, 
                                   String crossName, double lat) {
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("signalType", signalType);
        jsonObject.put("lon", lon);
        jsonObject.put("signalIp", signalIp);
        jsonObject.put("crossName", crossName);
        jsonObject.put("lat", lat);
        
        return receiveSignalData(jsonObject.toJSONString());
    }
    /**
     * 解析信号机数据
     * @param jsonObject JSON对象
     * @return 信号机数据项
     */
    private SignalDataItem parseSignalData(JSONObject jsonObject) {
        try {
            String signalIp = jsonObject.getString("signalIp");
            String crossName = jsonObject.getString("crossName");
            Double lon = jsonObject.getDouble("lon");
            Double lat = jsonObject.getDouble("lat");
            Integer signalType = jsonObject.getInteger("signalType");
            
            // 基本验证
            if (signalIp == null || signalIp.trim().isEmpty() ||
                crossName == null || crossName.trim().isEmpty() ||
                lon == null || lat == null) {
                return null;
            }
            
            // 坐标有效性验证
            if (lon < -180 || lon > 180 || lat < -90 || lat > 90) {
                System.err.println("无效的坐标: lon=" + lon + ", lat=" + lat);
                return null;
            }
            
            SignalDataItem item = new SignalDataItem();
            item.setSignalIp(signalIp.trim());
            item.setCrossName(crossName.trim());
            item.setLongitude(lon);
            item.setLatitude(lat);
            item.setSignalType(signalType != null ? signalType : 1);
            item.setRemove(false);
            item.setReceiveTime(System.currentTimeMillis());
            
            return item;
            
        } catch (Exception e) {
            System.err.println("解析信号机数据失败: " + e.getMessage());
            return null;
        }
    }
    private SignalDataItem deleteSignalData(JSONObject jsonObject) {
        try {
            String signalIp = jsonObject.getString("signalIp");
            //String crossName = jsonObject.getString("crossName");
            //Double lon = jsonObject.getDouble("lon");
            //Double lat = jsonObject.getDouble("lat");
            //Integer signalType = jsonObject.getInteger("signalType");
            
            // 基本验证
            //if (signalIp == null || signalIp.trim().isEmpty() ||
            //    crossName == null || crossName.trim().isEmpty() ||
            //    lon == null || lat == null) {
            //    return null;
            //}
            
            // 坐标有效性验证
            //if (lon < -180 || lon > 180 || lat < -90 || lat > 90) {
            //    System.err.println("无效的坐标: lon=" + lon + ", lat=" + lat);
            //    return null;
            //}
            
            SignalDataItem item = new SignalDataItem();
            item.setSignalIp(signalIp.trim());
            ///item.setCrossName(crossName.trim());
            //item.setLongitude(lon);
            //item.setLatitude(lat);
            //item.setSignalType(signalType != null ? signalType : 1);
            item.setRemove(true);
            item.setReceiveTime(System.currentTimeMillis());
            
            return item;
            
        } catch (Exception e) {
            System.err.println("解析信号机数据失败: " + e.getMessage());
            return null;
        }
    }
    /**
     * 检测是否为重复数据
     * @param dataItem 数据项
     * @return 是否为重复数据
     */
    private boolean isDuplicateData(SignalDataItem dataItem) {
        String key = dataItem.getSignalIp();
        Long lastTime = lastProcessTime.get(key);
        long currentTime = System.currentTimeMillis();
        
        return lastTime != null && (currentTime - lastTime) < duplicateDetectionWindowMs;
    }
    /**
     * 更新最后处理时间
     * @param signalIp 信号机IP
     */
    private void updateLastProcessTime(String signalIp) {
        lastProcessTime.put(signalIp, System.currentTimeMillis());
        
        // 清理过期数据
        if (lastProcessTime.size() > 10000) { // 防止内存泄漏
            cleanupExpiredEntries();
        }
    }
    /**
     * 清理过期的重复检测条目
     */
    private void cleanupExpiredEntries() {
        long currentTime = System.currentTimeMillis();
        long expirationTime = duplicateDetectionWindowMs * 2; // 保留时间为检测窗口的2倍
        
        lastProcessTime.entrySet().removeIf(entry -> 
            (currentTime - entry.getValue()) > expirationTime);
    }
    /**
     * 处理剩余数据
     */
    private void processRemainingData() {
        System.out.println("处理剩余的 " + dataBuffer.size() + " 条数据...");
        
        List<SignalDataItem> remainingData = new ArrayList<>();
        dataBuffer.drainTo(remainingData);
        
        if (!remainingData.isEmpty()) {
            processBatch(remainingData);
        }
    }
    /**
     * 获取统计信息
     * @return 统计信息
     */
    public Map<String, Object> getStatistics() {
        Map<String, Object> stats = new ConcurrentHashMap<>();
        stats.put("receivedCount", receivedCount.get());
        stats.put("processedCount", processedCount.get());
        stats.put("errorCount", errorCount.get());
        stats.put("bufferSize", dataBuffer.size());
        stats.put("bufferCapacity", bufferCapacity);
        stats.put("running", running);
        stats.put("duplicateDetectionCacheSize", lastProcessTime.size());
        
        return stats;
    }
    /**
     * 数据处理器（单个数据处理）
     */
    private class DataProcessor implements Runnable {
        @Override
        public void run() {
            while (running) {
                try {
                    SignalDataItem dataItem = dataBuffer.poll(1, TimeUnit.SECONDS);
                    if (dataItem != null) {
                        processSignalData(dataItem);
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                } catch (Exception e) {
                    System.err.println("数据处理异常: " + e.getMessage());
                    errorCount.incrementAndGet();
                }
            }
        }
    }
    /**
     * 批处理器（批量数据处理）
     */
    private class BatchProcessor implements Runnable {
        @Override
        public void run() {
            if (!running || dataBuffer.isEmpty()) {
                return;
            }
            
            try {
                List<SignalDataItem> batch = new ArrayList<>();
                dataBuffer.drainTo(batch, batchSize);
                
                if (!batch.isEmpty()) {
                    processBatch(batch);
                }
            } catch (Exception e) {
                System.err.println("批处理异常: " + e.getMessage());
                errorCount.incrementAndGet();
            }
        }
    }
    /**
     * 统计报告器
     */
    private class StatisticsReporter implements Runnable {
        @Override
        public void run() {
            try {
                Map<String, Object> stats = getStatistics();
                System.out.println("=== SignalDataBufferSystem 统计信息 ===");
                System.out.println("接收数据: " + stats.get("receivedCount"));
                System.out.println("处理数据: " + stats.get("processedCount"));
                System.out.println("错误数据: " + stats.get("errorCount"));
                System.out.println("缓冲区大小: " + stats.get("bufferSize") + "/" + stats.get("bufferCapacity"));
                System.out.println("系统状态: " + (Boolean.TRUE.equals(stats.get("running")) ? "运行中" : "已停止"));
                System.out.println("时间: " + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
                System.out.println("==========================================");
            } catch (Exception e) {
                System.err.println("统计报告异常: " + e.getMessage());
            }
        }
    }
    /**
     * 处理单个信号机数据
     * @param dataItem 信号机数据项
     */
    private void processSignalData(SignalDataItem dataItem) {
        try {
        	if(dataItem.isRemove) {
        		// 调用信号机服务处理数据
	            String result = signalService.deleteSignalByIP(dataItem.getSignalIp());    
	            processedCount.incrementAndGet();
	            System.out.println("处理信号机数据成功[删除]: IP=" + dataItem.getSignalIp() + ", 结果=" + result);
        	}else {
        	
	            // 创建SignalData对象
	            SignalData signalData = new SignalData();
	            signalData.setIp(dataItem.getSignalIp());
	            signalData.setCrossName(dataItem.getCrossName());
	            
	            // 设置高德坐标（会自动转换为百度坐标存储）
	            signalData.setAMapCoordinate(dataItem.getLongitude(), dataItem.getLatitude());
	            
	            // 根据signalType设置相关参数
	            //String ntcip = String.valueOf(dataItem.getSignalType());
	            signalData.setNtcip(dataItem.getSignalType());
	            signalData.setIsown(dataItem.getSignalType() == 1 ? "1" : "0");
	            signalData.setActive(true);
	            
	            // 调用信号机服务处理数据
	            String result = signalService.addOrUpdateSignalByIP(signalData);
	            
	            processedCount.incrementAndGet();
	            System.out.println("处理信号机数据成功: IP=" + dataItem.getSignalIp() + ", 结果=" + result);
        	}
            
        } catch (Exception e) {
            errorCount.incrementAndGet();
            System.err.println("处理信号机数据失败: IP=" + dataItem.getSignalIp() + ", 错误=" + e.getMessage());
        }
    }

    /**
     * 批量处理信号机数据
     * @param batch 数据批次
     */
    private void processBatch(List<SignalDataItem> batch) {
        System.out.println("开始批量处理 " + batch.size() + " 条数据");
        
        for (SignalDataItem item : batch) {
            processSignalData(item);
        }
        
        System.out.println("批量处理完成");
    }
    /**
     * 信号机数据项
     */
    public static class SignalDataItem {
        private String signalIp;
        private String crossName;
        private double longitude;
        private double latitude;
        private int signalType;
        private long receiveTime;
        private boolean isRemove = false;
        
        public boolean isRemove() {
			return isRemove;
		}
		public void setRemove(boolean isRemove) {
			this.isRemove = isRemove;
		}
		// Getter和Setter方法
        public String getSignalIp() { return signalIp; }
        public void setSignalIp(String signalIp) { this.signalIp = signalIp; }
        
        public String getCrossName() { return crossName; }
        public void setCrossName(String crossName) { this.crossName = crossName; }
        
        public double getLongitude() { return longitude; }
        public void setLongitude(double longitude) { this.longitude = longitude; }
        
        public double getLatitude() { return latitude; }
        public void setLatitude(double latitude) { this.latitude = latitude; }
        
        public int getSignalType() { return signalType; }
        public void setSignalType(int signalType) { this.signalType = signalType; }
        
        public long getReceiveTime() { return receiveTime; }
        public void setReceiveTime(long receiveTime) { this.receiveTime = receiveTime; }
        
        @Override
        public String toString() {
            return String.format("SignalDataItem{ip='%s', name='%s', lon=%.6f, lat=%.6f, type=%d}", 
                signalIp, crossName, longitude, latitude, signalType);
        }
    }
}
