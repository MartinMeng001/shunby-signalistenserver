package com.smp.common.processtask;

import java.util.concurrent.atomic.AtomicReference;

import com.smp.test.dbsaveSets.NewCrossInfo2DB;

/**
 * 信号机缓冲系统管理器
 * 提供单例模式的缓冲系统管理
 */
public class SignalBufferManager {
    
    // 单例实例
    private static final AtomicReference<NewCrossInfo2DB> INSTANCE = new AtomicReference<>();
    
    // 私有构造函数
    private SignalBufferManager() {}
    
    /**
     * 获取缓冲系统实例
     * @return 缓冲系统实例
     */
    public static NewCrossInfo2DB getInstance() {
    	NewCrossInfo2DB current = INSTANCE.get();
        if (current == null) {
            synchronized (SignalBufferManager.class) {
                current = INSTANCE.get();
                if (current == null) {
                    current = new NewCrossInfo2DB();
                    INSTANCE.set(current);
                }
            }
        }
        return current;
    }
    
    /**
     * 获取缓冲系统实例（自定义配置）
     * @param bufferCapacity 缓冲区容量
     * @param batchSize 批处理大小
     * @param batchTimeoutMs 批处理超时时间
     * @param processingThreads 处理线程数
     * @return 缓冲系统实例
     */
    public static NewCrossInfo2DB getInstance(int bufferCapacity, int batchSize, 
                                                   long batchTimeoutMs, int processingThreads) {
    	NewCrossInfo2DB current = INSTANCE.get();
        if (current == null) {
            synchronized (SignalBufferManager.class) {
                current = INSTANCE.get();
                if (current == null) {
                    current = new NewCrossInfo2DB(bufferCapacity, batchSize, batchTimeoutMs, processingThreads);
                    INSTANCE.set(current);
                }
            }
        }
        return current;
    }
    
    /**
     * 启动缓冲系统
     */
    public static void startSystem() {
        getInstance().start();
    }
    
    /**
     * 停止缓冲系统
     */
    public static void stopSystem() {
    	NewCrossInfo2DB current = INSTANCE.get();
        if (current != null) {
            current.stop();
        }
    }
    
    /**
     * 接收信号机数据（便捷方法）
     * @param jsonData JSON格式的数据
     * @return 是否成功接收
     */
    public static boolean receiveData(String jsonData) {
        return getInstance().receiveSignalData(jsonData);
    }
    public static boolean receiveRemoveData(String jsonData) {
    	return getInstance().deleteSignalData(jsonData);
    }
    
    /**
     * 接收信号机数据（便捷方法）
     * @param signalType 信号机类型
     * @param lon 经度
     * @param signalIp 信号机IP
     * @param crossName 路口名称
     * @param lat 纬度
     * @return 是否成功接收
     */
    public static boolean receiveData(int signalType, double lon, String signalIp, 
                                    String crossName, double lat) {
        return getInstance().receiveSignalData(signalType, lon, signalIp, crossName, lat);
    }
}
