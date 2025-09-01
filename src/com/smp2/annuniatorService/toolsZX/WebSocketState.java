package com.smp2.annuniatorService.toolsZX;

import serverInfo.ServerInfo;

public class WebSocketState {
    private final String wsUri;
    private final String strFromIp;
    private final String strToIp;
    private volatile String token = "";

    // 无参构造函数，使用 ServerInfo
    public WebSocketState() {
        this(
            String.format("ws://%s:%d", 
                ServerInfo.getWebSocketServerIP(), 
                ServerInfo.getWebSocketServerPort()
            ),
            ServerInfo.getServerIP(),
            ServerInfo.getWebSocketServerIP()
        );
    }
    public WebSocketState(String wsUri, String fromIp, String toIp) {
        this.wsUri = wsUri != null ? wsUri : "";
        this.strFromIp = fromIp != null ? fromIp : "";
        this.strToIp = toIp != null ? toIp : "";
    }

    // 有参构造函数，支持外部配置
//    public WebSocketState(String wsUri, String fromIp, String toIp) {
//        this.wsUri = wsUri;
//        this.strFromIp = fromIp;
//        this.strToIp = toIp;
//    }

    public String getWsUri() {
        return wsUri;
    }

    public String getFromIp() {
        return strFromIp;
    }

    public String getToIp() {
        return strToIp;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }
}