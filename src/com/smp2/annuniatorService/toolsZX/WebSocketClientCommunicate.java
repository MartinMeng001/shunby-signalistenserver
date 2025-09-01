package com.smp2.annuniatorService.toolsZX;

import java.net.URI;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Date;

import org.java_websocket.client.WebSocketClient;
import org.java_websocket.handshake.ServerHandshake;
import org.springframework.context.ApplicationContext;

import com.smp.common.MyApplicationContextUtil;

public class WebSocketClientCommunicate {
	private String WsUri = "";
	private static boolean bConnected = false;
	private WebSocketClient webSocketClient = null;
	private static boolean bInit = false;
	//public StatusManager signalStatusManager = null;
	//private AnnuniatorServerDataProcess JsonDataProcess = new AnnuniatorServerDataProcess();
	private Date LastSendTime = null;
	
	public static boolean getConnected() {
		return bConnected;
	}
	
	public static boolean getInit() {
		return bInit;
	}
	
	public void Start() {
		if(!bInit) {
			bInit = true;
			System.out.println("############ WebSocketClientCommunicate Started... ############");
			SendThread t = new SendThread();
			t.start();
			
			ApplicationContext context = MyApplicationContextUtil.getContext();
			//signalStatusManager = (StatusManager) context.getBean("statusmanager");
			WebSocketClientStart wsClient = (WebSocketClientStart) context.getBean("websocketclient");
			WsUri = wsClient.getWsUri();
			
			getWebSocketServer().start();
			
			webSocketClient = _getWebSocketClient();
			if (webSocketClient != null) {
				webSocketClient.connect();
			}
			
			new Thread(new Runnable() {

				public void run() {
					System.out.println("webSocketClient Runnable running..");
				}

			}) {

				public void run() {
					int sleep_time = 3000;
					try {
						Thread.sleep(1000);
						//signalStatusManager.StartParseJsonThread();
						wsClient.StartParseJsonThread();
						//signalStatusManager.StartPublishThread();
					} catch (Exception ex) {

					}
					while (true) {
						try {
							if (webSocketClient == null) {
								webSocketClient = _getWebSocketClient();
								if (webSocketClient != null) {
									webSocketClient.connect();
								}
							}
							Thread.sleep(sleep_time);
							WebSocketClientStart wsClient = (WebSocketClientStart) context.getBean("websocketclient");
							if (bConnected) {
								if (sleep_time == 3000) {
									sleep_time = 1000;
									String Seq = RequestCmd.GenerateSeq();
									String seed = "1A2X3a4^5=6?" + Seq;
									try {
										
										MessageDigest messageDigest = MessageDigest.getInstance("MD5");
										byte[] md5Bytes = messageDigest.digest(seed.getBytes());
										CMD_Login cmd = new CMD_Login("smp", WebSocketUtils.bytsToStr(md5Bytes));
										RequestCmd req = new RequestCmd("", wsClient.getStrFromIp(), wsClient.getStrToIp(), Seq);
										req.SetOperation(cmd);
										// wsMessage msg = new wsMessage(req.Message.Seq);
										wsClient.SendReq(req);
										if (req.waitForResult(3000)) {
											if (req.GetRspType().equals("RESPONSE")) {
												wsClient.setToken(req.GetRspToken());
												//wsClient.strToken = req.GetRspToken();
												System.out.println("WebSocket Login SignalConnector OK!!!!!!!!!!!!");
											}
										} else {
											System.out.println("Login error = " + req.msg.errMessage);
										}
										wsClient.RemovewsMessage(Seq);
										
									} catch (NoSuchAlgorithmException e) {
										// TODO Auto-generated catch block
										e.printStackTrace();
									} catch (Exception e) {
										System.out.println("[websocket] Login 错误=" + e.toString());
									}/**/
								} else {
									Date _t = new Date();
									if (LastSendTime == null || (_t.getTime() - LastSendTime.getTime()) > 10000) {
										//wsClient.SendReq("Heart_Beat");// 发送心跳
										webSocketClient.send("Heart_Beat");
										LastSendTime = new Date();
									}
								}
							} else {
								webSocketClient.close();
								webSocketClient = null;
								webSocketClient = _getWebSocketClient();
								if (webSocketClient != null) {
									webSocketClient.connect();
									sleep(3000);
								}
							}
						} catch (Exception e) {
							System.out.println("[websocket] 重连线程检测到错误=" + e.getMessage());
							bConnected = false;
							sleep_time = 3000;
						}
					}

				}

			}.start();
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
					WebSocketClientStart wsClient = (WebSocketClientStart) context.getBean("websocketclient");
					String m;
					while (bConnected && wsClient != null && (m = wsClient.PopStr2Send()) != null) {
						System.out.println("WebSocket_Client_SendThread = "+m.length());
						webSocketClient.send(m);
						LastSendTime = new Date();
						Thread.sleep(20);
					}
					Thread.sleep(20);
				}
			} catch (Exception e) {
				System.out.println("WebSocket Client SendThread error, restart...");
				e.printStackTrace();
				RestartSendThread();
			}
		}
	}
	
	private WebSocketClient _getWebSocketClient() {
		if ("".equals(WsUri)) {
			return null;
		}
		ApplicationContext context = MyApplicationContextUtil.getContext();
		//WebSocketClientStart wsClient = (WebSocketClientStart) context.getBean("websocketclient");
		try {
			WebSocketClient _webSocketClient = new WebSocketClient(new URI(WsUri)) {
				@Override
				public void onOpen(ServerHandshake handshakedata) {
					System.out.println("[websocket] 连接成功");
					bConnected = true;
				}

				@Override
				public void onMessage(String msg) {
					try {
						WebSocketClientStart wsClient = (WebSocketClientStart) context.getBean("websocketclient");
						if(wsClient != null) {
							//System.out.println(msg);
							wsClient.HandleData(msg);
						}
					} catch (Exception e) {
						System.out.println("[*websocket*] 收到消息 Json解析异常=" + e.toString());
						//this.close();
					}
				}

				@Override
				public void onClose(int code, String reason, boolean remote) {
					System.out.println("[websocket] 退出连接");
					//bConnected = false;
				}

				@Override
				public void onError(Exception ex) {
					System.out.println("[websocket] 连接错误=" + ex.getMessage());
					//bConnected = false;
				}
			};
			return _webSocketClient;
		} catch (Exception e) {
			// e.printStackTrace();
			System.out.println("_getWebSocketClient err: " + e.toString());
		}
		return null;
	}

}
