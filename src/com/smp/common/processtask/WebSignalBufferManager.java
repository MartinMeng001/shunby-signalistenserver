package com.smp.common.processtask;

import java.util.concurrent.atomic.AtomicReference;
import java.util.Map;
import java.util.HashMap;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Web系统信号机缓冲管理器
 * 专为Web应用设计的缓冲系统管理
 */
public class WebSignalBufferManager {
    
    // 系统状态枚举
    public enum SystemStatus {
        UNSTARTED("unstarted"),
        STARTING("starting"), 
        STARTED("started"),
        STOPPING("stopping"),
        STOPPED("stopped"),
        ERROR("error");
        
        private final String value;
        
        SystemStatus(String value) {
            this.value = value;
        }
        
        public String getValue() {
            return value;
        }
    }
    
    // 系统状态
    private static final AtomicReference<SystemStatus> systemStatus = new AtomicReference<>(SystemStatus.UNSTARTED);
    
    // 启动时间
    private static volatile long startTime = 0;
    
    // 错误信息
    private static volatile String lastError = null;
    
    // 私有构造函数
    private WebSignalBufferManager() {}
    
    /**
     * 启动缓冲系统（线程安全）
     * @return 启动结果
     */
    public static synchronized String startSystem() {
        SystemStatus currentStatus = systemStatus.get();
        
        // 检查当前状态
        if (currentStatus == SystemStatus.STARTED) {
            return "系统已经在运行中，无需重复启动";
        }
        
        if (currentStatus == SystemStatus.STARTING) {
            return "系统正在启动中，请稍候...";
        }
        
        try {
            // 设置为启动中状态
            systemStatus.set(SystemStatus.STARTING);
            lastError = null;
            
            // 启动缓冲系统
            SignalBufferManager.startSystem();
            
            // 记录启动时间
            startTime = System.currentTimeMillis();
            
            // 设置为已启动状态
            systemStatus.set(SystemStatus.STARTED);
            
            System.out.println("信号机缓冲系统启动成功 - " + new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()));
            return "系统启动成功";
            
        } catch (Exception e) {
            // 启动失败，恢复状态
            systemStatus.set(SystemStatus.ERROR);
            lastError = e.getMessage();
            
            System.err.println("信号机缓冲系统启动失败: " + e.getMessage());
            e.printStackTrace();
            
            return "系统启动失败: " + e.getMessage();
        }
    }
    
    /**
     * 停止缓冲系统（线程安全）
     * @param reason 停止原因
     * @return 停止结果
     */
    public static synchronized String stopSystem(String reason) {
        SystemStatus currentStatus = systemStatus.get();
        
        if (currentStatus == SystemStatus.UNSTARTED || currentStatus == SystemStatus.STOPPED) {
            return "系统未启动或已停止";
        }
        
        if (currentStatus == SystemStatus.STOPPING) {
            return "系统正在停止中，请稍候...";
        }
        
        try {
            // 设置为停止中状态
            systemStatus.set(SystemStatus.STOPPING);
            
            // 停止缓冲系统
            SignalBufferManager.stopSystem();
            
            // 设置为已停止状态
            systemStatus.set(SystemStatus.STOPPED);
            
            String stopMessage = "信号机缓冲系统已停止 - " + reason + " - " + 
                new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
            System.out.println(stopMessage);
            
            return "系统停止成功: " + reason;
            
        } catch (Exception e) {
            systemStatus.set(SystemStatus.ERROR);
            lastError = e.getMessage();
            
            System.err.println("信号机缓冲系统停止失败: " + e.getMessage());
            e.printStackTrace();
            
            return "系统停止失败: " + e.getMessage();
        }
    }
    
    /**
     * 重启缓冲系统
     * @return 重启结果
     */
    public static synchronized String restartSystem() {
        String stopResult = stopSystem("系统重启");
        
        // 等待系统完全停止
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        String startResult = startSystem();
        return "重启结果 - 停止: " + stopResult + ", 启动: " + startResult;
    }
    
    /**
     * 获取系统状态
     * @return 系统状态
     */
    public static SystemStatus getSystemStatus() {
        return systemStatus.get();
    }
    
    /**
     * 获取系统状态字符串（兼容原有代码）
     * @return 状态字符串
     */
    public static String getSystemStatusString() {
        return systemStatus.get().getValue();
    }
    
    /**
     * 系统是否正在运行
     * @return true表示正在运行
     */
    public static boolean isRunning() {
        return systemStatus.get() == SystemStatus.STARTED;
    }
    
    /**
     * 系统是否可以接收数据
     * @return true表示可以接收数据
     */
    public static boolean canReceiveData() {
        SystemStatus status = systemStatus.get();
        return status == SystemStatus.STARTED;
    }
    
    /**
     * 接收信号机数据（带状态检查）
     * @param jsonData JSON数据
     * @return 接收结果
     */
    public static boolean receiveSignalData(String jsonData) {
        if (!canReceiveData()) {
            System.err.println("系统未启动或不可用，无法接收数据: " + systemStatus.get().getValue());
            return false;
        }
        
        return SignalBufferManager.receiveData(jsonData);
    }
    public static boolean receiveRemoveSignalData(String jsonData) {
        if (!canReceiveData()) {
            System.err.println("系统未启动或不可用，无法接收数据: " + systemStatus.get().getValue());
            return false;
        }
        
        return SignalBufferManager.receiveRemoveData(jsonData);
    }
    
    /**
     * 接收信号机数据（重载方法）
     */
    public static boolean receiveSignalData(int signalType, double lon, String signalIp, 
                                          String crossName, double lat) {
        if (!canReceiveData()) {
            System.err.println("系统未启动或不可用，无法接收数据: " + systemStatus.get().getValue());
            return false;
        }
        
        return SignalBufferManager.receiveData(signalType, lon, signalIp, crossName, lat);
    }
    
    /**
     * 获取详细的系统信息
     * @return 系统信息
     */
    public static Map<String, Object> getSystemInfo() {
        Map<String, Object> info = new HashMap<>();
        
        SystemStatus status = systemStatus.get();
        info.put("status", status.getValue());
        info.put("statusDescription", getStatusDescription(status));
        info.put("startTime", startTime > 0 ? new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date(startTime)) : "未启动");
        info.put("runningDuration", startTime > 0 ? formatDuration(System.currentTimeMillis() - startTime) : "0");
        info.put("lastError", lastError);
        info.put("canReceiveData", canReceiveData());
        
        // 如果系统运行中，获取缓冲系统统计信息
        if (status == SystemStatus.STARTED) {
            try {
                Map<String, Object> bufferStats = SignalBufferManager.getInstance().getStatistics();
                info.putAll(bufferStats);
            } catch (Exception e) {
                info.put("bufferStatsError", e.getMessage());
            }
        }
        
        return info;
    }
    
    /**
     * 获取状态描述
     */
    private static String getStatusDescription(SystemStatus status) {
        switch (status) {
            case UNSTARTED: return "未启动";
            case STARTING: return "启动中";
            case STARTED: return "运行中";
            case STOPPING: return "停止中";
            case STOPPED: return "已停止";
            case ERROR: return "错误状态";
            default: return "未知状态";
        }
    }
    
    /**
     * 格式化运行时长
     */
    private static String formatDuration(long milliseconds) {
        long seconds = milliseconds / 1000;
        long minutes = seconds / 60;
        long hours = minutes / 60;
        long days = hours / 24;
        
        if (days > 0) {
            return String.format("%d天%d小时%d分钟", days, hours % 24, minutes % 60);
        } else if (hours > 0) {
            return String.format("%d小时%d分钟", hours, minutes % 60);
        } else if (minutes > 0) {
            return String.format("%d分钟%d秒", minutes, seconds % 60);
        } else {
            return String.format("%d秒", seconds);
        }
    }
    
    /**
     * 系统健康检查
     * @return 健康检查结果
     */
    public static Map<String, Object> healthCheck() {
        Map<String, Object> health = new HashMap<>();
        SystemStatus status = systemStatus.get();
        
        // 基本状态检查
        health.put("status", status.getValue());
        health.put("healthy", status == SystemStatus.STARTED);
        
        if (status == SystemStatus.STARTED) {
            try {
                // 获取缓冲系统统计
                Map<String, Object> stats = SignalBufferManager.getInstance().getStatistics();
                
                // 检查缓冲区使用率
                int bufferSize = (Integer) stats.get("bufferSize");
                int bufferCapacity = (Integer) stats.get("bufferCapacity");
                double usage = (double) bufferSize / bufferCapacity;
                
                health.put("bufferUsage", String.format("%.1f%%", usage * 100));
                health.put("bufferHealthy", usage < 0.8);
                
                // 检查错误率
                long errorCount = (Long) stats.get("errorCount");
                long totalCount = (Long) stats.get("receivedCount");
                if (totalCount > 0) {
                    double errorRate = (double) errorCount / totalCount;
                    health.put("errorRate", String.format("%.2f%%", errorRate * 100));
                    health.put("errorHealthy", errorRate < 0.1);
                } else {
                    health.put("errorRate", "0%");
                    health.put("errorHealthy", true);
                }
                
                // 整体健康状态
                boolean overallHealthy = usage < 0.8 && (totalCount == 0 || (double) errorCount / totalCount < 0.1);
                health.put("overallHealthy", overallHealthy);
                
            } catch (Exception e) {
                health.put("healthy", false);
                health.put("error", e.getMessage());
            }
        } else {
            health.put("bufferHealthy", false);
            health.put("errorHealthy", false);
            health.put("overallHealthy", false);
        }
        
        health.put("checkTime", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()));
        return health;
    }
}
