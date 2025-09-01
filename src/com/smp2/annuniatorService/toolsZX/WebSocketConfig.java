package com.smp2.annuniatorService.toolsZX;

public class WebSocketConfig {
	// 线程池配置
    public static final int CORE_POOL_SIZE = Runtime.getRuntime().availableProcessors() * 2;
    public static final int MAX_POOL_SIZE = CORE_POOL_SIZE * 2;
    public static final int QUEUE_CAPACITY = 10000;
    public static final long KEEP_ALIVE_TIME = 60L;
    
    // 消息队列配置
    public static final int MAX_QUEUE_SIZE = 500;
    public static final int MESSAGE_BATCH_SIZE = 100;
    
    // 监控配置
    public static final int MONITOR_INTERVAL_SECONDS = 30;
    public static final int SHUTDOWN_TIMEOUT_SECONDS = 5;

    // 超时配置（毫秒）
    public static final int DEFAULT_CONNECT_TIMEOUT = 3000;      // 基础连接超时
    public static final int DEFAULT_WAIT_TIMEOUT = 3000;         // 基础等待超时
    public static final int DEFAULT_4G_TIMEOUT_ADDITION = 3000;  // 4G设备额外等待时间
    public static final int LOGIN_WAIT_TIMEOUT = 3000;          // 登录等待超时
    public static final int HEARTBEAT_INTERVAL = 10000;         // 心跳间隔
}
