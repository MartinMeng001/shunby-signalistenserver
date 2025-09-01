package com.smp2.annuniatorService.toolsZX;

import java.util.Date;
import java.util.TimerTask;

import org.springframework.context.ApplicationContext;

import com.smp.common.MyApplicationContextUtil;

public class NettyTcpClientRealtimeCommunicate {
	private static boolean bConnected = false;
	private static boolean bInit = false;
	private static boolean bDisable = true;
	//private Date LastSendTime = null;
	private int ServerPort = 8212;
	
	public NettyTcpClientRealtimeCommunicate() {
		
	}
	
	public int getServerPort() {
		return ServerPort;
	}
	
	public void setServerPort(int serverPort) {
		ServerPort = serverPort;
	}
	
	public class MyTask extends TimerTask{

		@Override
		public void run() {
			System.out.println("TimerTask start....................");
			//StartWebSocketClient();
			
			//WorkerThread w = new WorkerThread();
			//w.start();
			
			//StartNettyClient();
		}
		
	}
	public static void setConnected(boolean state) {
		bConnected = state;
	}

	public static boolean getConnected() {
		return bConnected;
	}
	
	public static boolean getInit() {
		return bInit;
	}
	//private NettyClientMode netty_client;
	
	public void Start() {
		if(bDisable) return;
		System.out.println("StartNettyRealtimeClient Before");
		if(!bInit) {
			StartNettyClient();
		}
	}
	public void StartNettyClient() {
		bInit = true;
		ApplicationContext context = MyApplicationContextUtil.getContext();
		WebSocketClientStart wsClient = (WebSocketClientStart) context.getBean("websocketclient");
		//netty_client = new NettyClientMode(wsClient.getStrToIp(), getServerPort(), 10);
		System.out.println("StartNettyRealtimeClient run.."+wsClient.getStrToIp());
		System.out.println("StartNettyRealtimeClient port.."+getServerPort());
		try {
			//SendThread t = new SendThread(); 本端口只接收，不发送，不需要开启发送线程
			//t.start();

			wsClient.StartParseJsonThread();

			//netty_client.Run();
		} catch (Exception e) {
			System.out.println("StartNettyRealtimeClient ERR: "+e.toString());
		}
	}
	
	public WebSocketServerStart getWebSocketServer() {
		ApplicationContext context = MyApplicationContextUtil.getContext();
		WebSocketServerStart wsServer = (WebSocketServerStart) context.getBean("websocketserver");
		return wsServer;
	}
	
}
