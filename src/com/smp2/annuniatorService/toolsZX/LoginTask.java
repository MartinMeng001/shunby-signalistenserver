package com.smp2.annuniatorService.toolsZX;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.TimerTask;
import com.smp.test.LogTestServer;

public class LoginTask extends TimerTask {
    private final WebSocketClientStart wsClient;

    public LoginTask(WebSocketClientStart wsClient) {
        this.wsClient = wsClient;
    }

    @Override
    public void run() {
        try {
        	System.out.println("[LoginTask] Starting login process");
            String seq = RequestCmd.GenerateSeq();
            String seed = "1A2X3a4^5=6?" + seq;

            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            byte[] md5Bytes = messageDigest.digest(seed.getBytes());
            
            CMD_Login cmd = new CMD_Login("smp", WebSocketUtils.bytsToStr(md5Bytes));
            RequestCmd req = new RequestCmd("", wsClient.getStrFromIp(), wsClient.getStrToIp(), seq);
            req.SetOperation(cmd);
            
            wsClient.SendReq(req);            
        } catch (NoSuchAlgorithmException e) {
            LogTestServer.WriteDebugLog("[LoginTask] MD5 error: " + e.getMessage());
        } catch (Exception e) {
            LogTestServer.WriteDebugLog("[LoginTask] Error: " + e.getMessage());
        }
    }
}