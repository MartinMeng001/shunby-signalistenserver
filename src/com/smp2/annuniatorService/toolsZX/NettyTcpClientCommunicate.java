package com.smp2.annuniatorService.toolsZX;

import java.util.Date;
import java.util.TimerTask;

import org.springframework.context.ApplicationContext;

import com.smp.common.MyApplicationContextUtil;
import com.smp.test.LogTestServer;

import serverInfo.ServerInfo;

public class NettyTcpClientCommunicate {
	private static boolean bConnected = false;
	private static boolean bInit = false;
	private static boolean bDisableRealtime = false;
	private Date LastSendTime = null;
	private int ServerPort = 8211;
	
	public NettyTcpClientCommunicate() {
		this.ServerPort = ServerInfo.getWebSocketServerPort();
	}
	
	public int getServerPort() {
		return ServerPort;
	}
	
	public void setServerPort(int serverPort) {
		ServerPort = serverPort;
		
//		if(!bInit) {
//			System.out.println("==============>>>>> SMP will start 20 seconds later ...");
//			
//			Timer timer = new Timer();
//			timer.schedule(new MyTask(), 20000);
//		}
	}
	
	public class MyTask extends TimerTask{

		@Override
		public void run() {
			System.out.println("TimerTask start....................");
			//StartWebSocketClient();
			
			//WorkerThread w = new WorkerThread();
			//w.start();
			
			StartNettyClient();
		}
		
	}
	public static void setConnected(boolean state) {
		bConnected = state;
	}

	public static boolean getConnected() {
		try {
			if(netty_client==null) return false;
			bConnected = netty_client.getConnected();
			//return netty_client.getConnected();
			return bConnected;
		}catch(Exception e) {
			e.printStackTrace();
		}
		return false;
	}
	
	public static boolean getInit() {
		return bInit;
	}
	private static NettyClientMode netty_client;
	
	public void Start() {
		System.out.println("StartNettyClient Before");
		if(!bInit) {
			StartNettyClient();
		}
	}
	public void StartNettyClient() {
		bInit = true;
		ApplicationContext context = MyApplicationContextUtil.getContext();
		WebSocketClientStart wsClient = (WebSocketClientStart) context.getBean("websocketclient");
		netty_client = new NettyClientMode(wsClient.getStrToIp(), getServerPort(), 10);
		System.out.println("StartNettyClient run.."+wsClient.getStrToIp());
		System.out.println("StartNettyClient port.."+getServerPort());
		try {
			SendThread t = new SendThread();
			t.start();
			//getWebSocketServer().start();
			//if(bDisableRealtime==false)wsClient.StartParseJsonThread();
			wsClient.StartParseJsonThread();
			//signalStatusManager.StartParseJsonThread();
			//signalStatusManager.StartPublishThread();
			
			netty_client.Run();
		} catch (Exception e) {
			System.out.println("StartNettyClient ERR: "+e.toString());
		}
	}
	
	public WebSocketServerStart getWebSocketServer() {
		ApplicationContext context = MyApplicationContextUtil.getContext();
		WebSocketServerStart wsServer = (WebSocketServerStart) context.getBean("websocketserver");
		return wsServer;
	}
	
	public void RestartSendThread() {
		SendThread t = new SendThread();
		t.start();
	}
	
	public class SendThread extends Thread {
		public void run() {
			super.run();
			try {
				ApplicationContext context = MyApplicationContextUtil.getContext();
				while (true) {
					WebSocketClientStart wsClient = null;
					try {
						wsClient = (WebSocketClientStart) context.getBean("websocketclient");
						if(wsClient == null) break; 
					} catch (Exception e1) {
						break;
					}
					
					String m;
					while (bConnected && wsClient != null) {
						if((m = wsClient.PopStr2Send()) != null) {
							//System.out.println("WebSocket_Client_SendThread = "+m.length());
							//LogTestServer.WriteDebugLog("[SignalConnect] - Send:="+m);
							//System.out.println("NettyClient Send = "+m.length());
							netty_client.Send2Server(m);
							LastSendTime = new Date();
						} else {
							Date _t = new Date();
							if (LastSendTime == null || (_t.getTime() - LastSendTime.getTime()) > 10000) {
								//LogTestServer.WriteDebugLog("[SignalConnect] - Send:Heart_Beat");
								netty_client.Send2Server("Heart_Beat");// 发送心跳
								LastSendTime = new Date();
							}
						}
						
						Thread.sleep(10);
					}
					//System.out.println("[SignalConnect] sendthread Invalid");
					Thread.sleep(10);
				}
			} catch (Exception e) {
				System.out.println("WebSocket Client SendThread error, restart...");
				e.printStackTrace();
				RestartSendThread();
			}
			System.out.println("WebSocket Client SendThread exit ++++++++");
		}
	}
	
}
