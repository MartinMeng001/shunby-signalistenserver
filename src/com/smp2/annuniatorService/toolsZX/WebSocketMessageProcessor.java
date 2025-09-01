package com.smp2.annuniatorService.toolsZX;

import com.alibaba.fastjson.JSONObject;
import com.smp.test.LogTestServer;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

public class WebSocketMessageProcessor {
    private final WebSocketMetrics metrics;
    private final WebSocketState state;
    private final AnnuniatorServerDataProcess jsonDataProcess;
    private final AnnuniatorServerDataProcessThreadPool autoUploadDataProcessByPool;
    private final ConcurrentHashMap<String, wsMessage> wsMessageMap;

    public WebSocketMessageProcessor(WebSocketState state, WebSocketMetrics metrics, 
                                   ConcurrentHashMap<String, wsMessage> wsMessageMap) {
        this.state = state;
        this.metrics = metrics;
        this.wsMessageMap = wsMessageMap;
        this.jsonDataProcess = new AnnuniatorServerDataProcess();
        this.autoUploadDataProcessByPool = new AnnuniatorServerDataProcessThreadPool();
    }

    public void processMessage(String msg) {
        try {
            if (!msg.startsWith("{\"Message\":")) {
                LogTestServer.WriteDebugLog("[WebSocket] Invalid message format");
                return;
            }

            JSONObject objectRoot = JSONObject.parseObject(msg);
            if (!validateMessage(objectRoot)) {
                LogTestServer.WriteDebugLog("[WebSocket] Message validation failed");
                return;
            }

            JSONObject message = objectRoot.getJSONObject("Message");
            String operation = message.getJSONObject("Body").getString("Operation");
            String token = message.getString("Token");
            String seq = message.getString("Seq");
            String type = message.getString("Type");

            switch (type) {
                case "RESPONSE":
                case "ERR":
                    handleResponseMessage(operation, token, seq, objectRoot, msg);
                    break;
                case "PUSH":
                    handlePushMessage(token, objectRoot);
                    break;
                default:
                    LogTestServer.WriteDebugLog("[WebSocket] Unknown message type: " + type);
            }

            metrics.incrementProcessedCount();
        } catch (Exception e) {
            metrics.incrementFailedCount();
            LogTestServer.WriteDebugLog("[WebSocket] Process message error: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public void handleDataByThreadPool(String msg, byte[] respByte) {
        try {
            autoUploadDataProcessByPool.addAutouploadDataItem(msg, respByte);
        } catch (Exception e) {
            metrics.incrementFailedCount();
            LogTestServer.WriteDebugLog("[WebSocket] HandleDataByThreadPool error: " + e.getMessage());
        }
    }

    private void handleResponseMessage(String operation, String token, String seq, 
                                     JSONObject objectRoot, String msg) {
        try {
            if ("Login".equals(operation)) {
                handleLoginResponse(token, msg);
            } else {
                if (!validateToken(token)) return;
                
                wsMessage ws = wsMessageMap.get(seq);
                if (ws != null) {
                    ws.setStrJsonString(msg);
                    ws.notifyForResult();
                }
            }
        } catch (Exception e) {
            LogTestServer.WriteDebugLog("[WebSocket] Handle response error: " + e.getMessage());
        }
    }

    private void handleLoginResponse(String token, String msg) {
        if (token.isEmpty()) {
            LogTestServer.WriteDebugLog("[WebSocket] Login failed: Empty token");
            return;
        }
        
        state.setToken(token);
        autoUploadDataProcessByPool.setValidToken(token);
        LogTestServer.WriteDebugLog("[WebSocket] Login success with token: " + token);
    }

    private void handlePushMessage(String token, JSONObject objectRoot) {
        if (!validateToken(token)) return;
        jsonDataProcess.AddJsonObj(objectRoot);
    }

    private boolean validateMessage(JSONObject root) {
        if (!root.containsKey("Message")) return false;
        JSONObject message = root.getJSONObject("Message");
        
        return message != null &&
               message.containsKey("Body") &&
               message.containsKey("Token") &&
               message.containsKey("Seq") &&
               message.containsKey("Type") &&
               message.getJSONObject("Body").containsKey("Operation");
    }

    private boolean validateToken(String token) {
        return !token.isEmpty() && token.equals(state.getToken());
    }

    public void startParseJsonThread() {
        jsonDataProcess.StartParseJsonThread();
    }
}