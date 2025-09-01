// WebSocketClientStart.java
package com.smp2.annuniatorService.toolsZX;

import com.alibaba.fastjson.JSONObject;
import com.smp.test.LogTestServer;

import communicate.ownCommand.ownCommandAnswerBase;
import communicate.ownCommand.ownCommandEntry;
import communicate.sbCommand.sbCommandEntry;

import java.util.ArrayList;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

public class WebSocketClientStart {
    private final ExecutorService messageProcessExecutor;
    private final ScheduledExecutorService scheduledExecutor;
    private final BlockingQueue<String> messageQueue;
    private final BlockingQueue<String> sendQueue;
    private final ConcurrentHashMap<String, wsMessage> wsMessageMap;
    
    private WebSocketState state;
    private final WebSocketMetrics metrics;
    private WebSocketMessageProcessor messageProcessor;
    private WebSocketCommandHandler commandHandler;

 // 有参构造函数，允许外部配置
    public WebSocketClientStart(String wsUri, String fromIp, String toIp) {
        // 初始化队列和Map
        this.messageQueue = new LinkedBlockingQueue<>(WebSocketConfig.QUEUE_CAPACITY);
        this.sendQueue = new LinkedBlockingQueue<>(WebSocketConfig.MAX_QUEUE_SIZE);
        this.wsMessageMap = new ConcurrentHashMap<>();
        
        // 初始化状态和监控
        this.state = new WebSocketState(wsUri, fromIp, toIp);
        this.metrics = new WebSocketMetrics();
        
        // 初始化线程池
        this.messageProcessExecutor = createMessageProcessExecutor();
        this.scheduledExecutor = createScheduledExecutor();
        
        // 初始化处理器
        this.messageProcessor = new WebSocketMessageProcessor(state, metrics, wsMessageMap);
        this.commandHandler = new WebSocketCommandHandler(state, wsMessageMap, this);
        
        // 启动监控
        startMonitoring();
        
        LogTestServer.WriteDebugLog(String.format("[WebSocket] Initialized with URI: %s, FromIP: %s, ToIP: %s",
            wsUri, fromIp, toIp));
    }
    private String wsUri;
    private String strFromIp;
    private String strToIp;

    public WebSocketClientStart() {
        // 先初始化不依赖配置的组件
        this.messageQueue = new LinkedBlockingQueue<>(WebSocketConfig.QUEUE_CAPACITY);
        this.sendQueue = new LinkedBlockingQueue<>(WebSocketConfig.MAX_QUEUE_SIZE);
        this.wsMessageMap = new ConcurrentHashMap<>();
        this.metrics = new WebSocketMetrics();
        this.messageProcessExecutor = createMessageProcessExecutor();
        this.scheduledExecutor = createScheduledExecutor();
    }

    // 提供 setter 方法用于 Spring 属性注入
    public void setWsUri(String wsUri) {
        this.wsUri = wsUri;
    }

    public void setStrFromIp(String strFromIp) {
        this.strFromIp = strFromIp;
    }

    public void setStrToIp(String strToIp) {
        this.strToIp = strToIp;
    }

    // Spring 在设置完所有属性后会调用这个方法
    public void afterPropertiesSet() {
        // 使用注入的属性初始化其他组件
        this.state = new WebSocketState(wsUri, strFromIp, strToIp);
        this.messageProcessor = new WebSocketMessageProcessor(state, metrics, wsMessageMap);
        this.commandHandler = new WebSocketCommandHandler(state, wsMessageMap, this);
        
        // 启动监控
        startMonitoring();
        
        LogTestServer.WriteDebugLog(String.format("[WebSocket] Initialized with URI: %s, FromIP: %s, ToIP: %s",
            wsUri, strFromIp, strToIp));
    }
//    public WebSocketClientStart() {
//        // 初始化队列和Map
//        this.messageQueue = new LinkedBlockingQueue<>(WebSocketConfig.QUEUE_CAPACITY);
//        this.sendQueue = new LinkedBlockingQueue<>(WebSocketConfig.MAX_QUEUE_SIZE);
//        this.wsMessageMap = new ConcurrentHashMap<>();
//        
//        // 初始化状态和监控
//        this.state = new WebSocketState();
//        this.metrics = new WebSocketMetrics();
//        
//        // 初始化线程池
//        this.messageProcessExecutor = createMessageProcessExecutor();
//        this.scheduledExecutor = createScheduledExecutor();
//        
//        // 初始化处理器
//        this.messageProcessor = new WebSocketMessageProcessor(state, metrics, wsMessageMap);
//        this.commandHandler = new WebSocketCommandHandler(state, wsMessageMap, this);
//        
//        // 启动监控
//        startMonitoring();
//    }

    /**
     * 从发送队列中获取一条消息
     * 与旧版本的 PopStr2Send 功能相同
     * @return 待发送的消息，如果队列为空则返回 null
     */
    public String PopStr2Send() {
        try {
            return sendQueue.poll();  // 非阻塞获取
        } catch (Exception e) {
            LogTestServer.WriteDebugLog("[WebSocket] PopStr2Send error: " + e.getMessage());
            return null;
        }
    }

    /**
     * 向发送队列添加一条消息
     * @param message 要发送的消息
     */
    private void AddStr2Send(String message) {
        if (message == null || message.isEmpty()) {
            LogTestServer.WriteDebugLog("[WebSocket] AddStr2Send - message is empty");
            return;
        }

        try {
            if (!sendQueue.offer(message)) {
                LogTestServer.WriteDebugLog("[WebSocket] Send queue full, message dropped");
                metrics.incrementDroppedCount();
            } else {
                metrics.incrementQueuedCount();
            }
        } catch (Exception e) {
            LogTestServer.WriteDebugLog("[WebSocket] AddStr2Send error: " + e.getMessage());
        }
    }
    private ExecutorService createMessageProcessExecutor() {
        return new ThreadPoolExecutor(
            WebSocketConfig.CORE_POOL_SIZE,
            WebSocketConfig.MAX_POOL_SIZE,
            WebSocketConfig.KEEP_ALIVE_TIME,
            TimeUnit.SECONDS,
            new LinkedBlockingQueue<>(WebSocketConfig.QUEUE_CAPACITY),
            new ThreadFactory() {
                private final AtomicInteger counter = new AtomicInteger(0);
                @Override
                public Thread newThread(Runnable r) {
                    Thread thread = new Thread(r, "MessageProcess-" + counter.incrementAndGet());
                    thread.setDaemon(true);
                    return thread;
                }
            },
            new ThreadPoolExecutor.CallerRunsPolicy()
        );
    }

    private ScheduledExecutorService createScheduledExecutor() {
        return Executors.newScheduledThreadPool(2, r -> {
            Thread t = new Thread(r, "WSScheduler");
            t.setDaemon(true);
            return t;
        });
    }

    private void startMonitoring() {
        scheduledExecutor.scheduleAtFixedRate(
            () -> metrics.logMetrics(messageQueue, sendQueue),
            WebSocketConfig.MONITOR_INTERVAL_SECONDS,
            WebSocketConfig.MONITOR_INTERVAL_SECONDS,
            TimeUnit.SECONDS
        );
    }

    public void StartParseJsonThread() {
        messageProcessor.startParseJsonThread();
    }

    public void HandleData(String msg) {
        try {
            messageQueue.offer(msg);
            metrics.incrementQueuedCount();
            messageProcessExecutor.submit(() -> messageProcessor.processMessage(msg));
        } catch (Exception e) {
            metrics.incrementFailedCount();
            LogTestServer.WriteDebugLog("[WebSocket] HandleData error: " + e.getMessage());
        }
    }

    public void HandleDataByThreadPool(String msg, byte[] respByte) {
        messageProcessor.handleDataByThreadPool(msg, respByte);
        //System.out.println("AutoUpload data:"+msg);
    }

    public void SendReq(RequestCmd req) {
        if (!CommunicationManager.currentUsedCommunicate.getConnected()) {
            LogTestServer.WriteDebugLog("[WebSocket] Communication not connected");
            return;
        }

        try {
            synchronized (wsMessageMap) {
                wsMessageMap.put(req.Message.Seq, req.msg);
                String strToSend = req.toJsonString();
                
                if (!sendQueue.offer(strToSend)) {
                    LogTestServer.WriteDebugLog("[WebSocket] Send queue full, message dropped");
                    metrics.incrementDroppedCount();
                } else {
                    metrics.incrementSentCount();
                }
            }
        } catch (Exception e) {
            metrics.incrementFailedCount();
            LogTestServer.WriteDebugLog("[WebSocket] Send request error: " + e.getMessage());
        }
    }

    public void shutdown() {
        try {
            messageProcessExecutor.shutdown();
            scheduledExecutor.shutdown();
            
            if (!messageProcessExecutor.awaitTermination(
                    WebSocketConfig.SHUTDOWN_TIMEOUT_SECONDS, TimeUnit.SECONDS)) {
                messageProcessExecutor.shutdownNow();
            }
            if (!scheduledExecutor.awaitTermination(
                    WebSocketConfig.SHUTDOWN_TIMEOUT_SECONDS, TimeUnit.SECONDS)) {
                scheduledExecutor.shutdownNow();
            }
            
            messageQueue.clear();
            sendQueue.clear();
            wsMessageMap.clear();
            
            LogTestServer.WriteDebugLog("[WebSocket] Shutdown completed");
        } catch (Exception e) {
            LogTestServer.WriteDebugLog("[WebSocket] Shutdown error: " + e.getMessage());
            Thread.currentThread().interrupt();
        }
    }

    // State getters
    public String getStrFromIp() {
        return state.getFromIp();
    }

    public String getStrToIp() {
        return state.getToIp();
    }

    public String getWsUri() {
        return state.getWsUri();
    }

    public void setToken(String token) {
        state.setToken(token);
    }

    public void RemovewsMessage(String seq) {
        wsMessageMap.remove(seq);
    }

    // Command delegation methods
    public JSONObject getCmdAnswer_common(RequestCmdOperationObject cmd, String signal_ip, int signal_type, int waitMilliSec) throws Exception {
        return commandHandler.getCmdAnswer_common(cmd, signal_ip, signal_type, waitMilliSec);
    }

    public JSONObject getCmdAnswer_GB2017(RequestCmdOperationObject cmd, String signal_ip, int signal_type, int waitMilliSec) throws Exception {
    	return commandHandler.getCmdAnswer_GB2017(cmd, signal_ip, signal_type, waitMilliSec);
	}

    public JSONObject getCmdAnswer_NtcIP(RequestCmdOperationObject cmd, String signal_ip, int signal_type, int waitMilliSec) throws Exception {
    	return commandHandler.getCmdAnswer_NtcIP(cmd, signal_ip, signal_type, waitMilliSec);
	}

    public JSONObject getCmdAnswer_4G(RequestCmdOperationObject cmd, String signal_ip, int waitMilliSec) throws Exception {
        return commandHandler.getCmdAnswer_4G(cmd, signal_ip, waitMilliSec);
    }
 // 5U 设备相关方法
    public ownCommandEntry getCmdAnswer_5U(RequestCmdOperationObject cmd, String signal_ip, int signal_type, int waitMilliSec) throws Exception {
        return commandHandler.getCmdAnswer_5U(cmd, signal_ip, signal_type, waitMilliSec);
    }

    public JSONObject getCmdAnswer1_5U(RequestCmdOperationObject cmd, String signal_ip, int signal_type, int waitMilliSec) throws Exception {
        return commandHandler.getCmdAnswer1_5U(cmd, signal_ip, signal_type, waitMilliSec);
    }

    public ownCommandAnswerBase setCmdAnswer_5U(RequestCmdOperationObject cmd, String signal_ip, int signal_type, int waitMilliSec) throws Exception {
        return commandHandler.setCmdAnswer_5U(cmd, signal_ip, signal_type, waitMilliSec);
    }

    public JSONObject setCmdAnswer1_5U(RequestCmdOperationObject cmd, String signal_ip, int signal_type, int waitMilliSec) throws Exception {
        return commandHandler.setCmdAnswer1_5U(cmd, signal_ip, signal_type, waitMilliSec);
    }

    public ownCommandAnswerBase delCmdAnswer_5U(RequestCmdOperationObject cmd, String signal_ip, int signal_type, int waitMilliSec) throws Exception {
        return commandHandler.delCmdAnswer_5U(cmd, signal_ip, signal_type, waitMilliSec);
    }

    public JSONObject delCmdAnswer_5U1(RequestCmdOperationObject cmd, String signal_ip, int signal_type, int waitMilliSec) throws Exception {
        return commandHandler.delCmdAnswer_5U1(cmd, signal_ip, signal_type, waitMilliSec);
    }
    
    // 4U 设备相关方法
    public sbCommandEntry getCmdAnswer_4U(RequestCmdOperationObject cmd, String signal_ip,  int signal_type, int waitMilliSec) throws Exception {
        return commandHandler.getCmdAnswer_4U(cmd, signal_ip, signal_type, waitMilliSec);
    }

    public JSONObject getCmdAnswer_4U1(RequestCmdOperationObject cmd, String signal_ip, int signal_type, int waitMilliSec) throws Exception {
        return commandHandler.getCmdAnswer_4U1(cmd, signal_ip, signal_type, waitMilliSec);
    }
    // Jari2007 设备相关方法
    public JSONObject getCmdAnswer_Jari2007(RequestCmdOperationObject cmd, String signal_ip, int signal_type, int waitMilliSec) throws Exception {
        return commandHandler.getCmdAnswer_Jari2007(cmd, signal_ip, signal_type, waitMilliSec);
    }
    // 海康设备相关方法
    public JSONObject getCmdAnswer_Hik(RequestCmdOperationObject cmd, String signal_ip, int signal_type, int waitMilliSec) throws Exception {
        return commandHandler.getCmdAnswer_Hik(cmd, signal_ip, signal_type, waitMilliSec);
    }

    public JSONObject getCmdAnswer_Hik2020(RequestCmdOperationObject cmd, String signal_ip, int signal_type, int waitMilliSec) throws Exception {
        return commandHandler.getCmdAnswer_Hik2020(cmd, signal_ip, signal_type, waitMilliSec);
    }
    // 海信设备相关方法
    public JSONObject getCmdAnswer_Hisense(RequestCmdOperationObject cmd, String signal_ip, int signal_type, int waitMilliSec) throws Exception {
        return commandHandler.getCmdAnswer_Hisense(cmd, signal_ip, signal_type, waitMilliSec);
    }
    
 // 添加信号连接器方法 - 无IP版本
    public JSONObject send2SignalConnector(RequestCmdOperationObject cmd) throws Exception {
        return commandHandler.send2SignalConnector(cmd);
    }
    public JSONObject send2SignalConnector(RequestCmdOperationObject cmd, String signal_ip, int waitMilliSec) throws Exception {
        return commandHandler.send2SignalConnector(cmd, signal_ip, waitMilliSec);
    }

    // 添加信号连接器方法 - 带IP版本
    public JSONObject send2SignalConnector(RequestCmdOperationObject cmd, String signal_ip, int signal_type, int waitMilliSec) throws Exception {
        return commandHandler.send2SignalConnector(cmd, signal_ip, signal_type, waitMilliSec);
    }
    /**
     * 发送信号类型信息
     * @param infoList 信号信息列表
     */
    public void sendSignalInfo(ArrayList<String> infoList) {
        if (state.getToken().isEmpty()) {
            //LogTestServer.WriteDebugLog("[WebSocket] sendSignalInfo - token is empty");
            return;
        }
        
        if (infoList == null) {
            //LogTestServer.WriteDebugLog("[WebSocket] sendSignalInfo - infoList is null");
            return;
        }
        System.out.println("[SIGLIST]"+infoList);
        try {
            CMD_SignalTypeInfo cmd = new CMD_SignalTypeInfo(infoList);
            String seq = RequestCmd.GenerateSeq();
            RequestCmd req = new RequestCmd(state.getToken(), state.getFromIp(), state.getToIp(), seq);
            req.SetOperation(cmd);
            SendReq(req);
        } catch (Exception e) {
            LogTestServer.WriteDebugLog("[WebSocket] sendSignalInfo error: " + e.getMessage());
        }
    }
}