package com.smp2.annuniatorService.toolsZX;

import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Vector;
import java.net.InetSocketAddress;

import org.java_websocket.WebSocket;
import org.java_websocket.handshake.ClientHandshake;
import org.java_websocket.server.WebSocketServer;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;

public class WebSocketServerStart extends WebSocketServer {

	public WebSocketServerStart() throws UnknownHostException {
		super(new InetSocketAddress(Port));
		System.out.println("websocket Server start at port:" + Port);
	}
	
	private Object _sync_socket_client = new Object();
	private Object _sync_msg = new Object();
	private static boolean Started = false;
	private ArrayList<Msg> MessageQueue = new ArrayList<Msg>();
	private HashMap<Integer, ClientEnd> SocketClientMap = new HashMap<Integer, ClientEnd>();
	public static int Port = 8210;
	
	public int getPort() {
		return Port;
	}

	public void setPort(int port) {
		Port = port;
	}
	
	private void AddMessage(String subject, String message) {
		if (message.length() >= 65400)
			return;
		synchronized (_sync_msg) {
			Msg m = new Msg(subject, message);
			MessageQueue.add(m);
		}
	}
	
	public void PublishRealTimeInfo(String message) {
		AddMessage("RealTimeInfo", message);
	}
	
	public void PublishRealTimeInfoStd(String message) {
		AddMessage("RealTimeInfoStd", message);
	}
	
	public void PublishLatestTroubleStd(String message) {
		AddMessage("LatestTroubleInfo", message);
	}
	
	public Msg PopMessage() {
		Msg m = null;
		synchronized (_sync_msg) {
			if (MessageQueue.size() > 0) {
				m = MessageQueue.remove(0);
			}
		}
		return m;
	}
	
	public void RestartSendThread(int id) {
		SendThread t = new SendThread(id);
		t.start();
	}
	
	@Override
	public void onClose(WebSocket conn, int code, String reason, boolean remote) {
		// TODO Auto-generated method stub
		try {
			System.out.println("WebSocket connection close, hashcode === " + conn.hashCode());
			synchronized (_sync_socket_client) {
				conn.close();
				SocketClientMap.remove(conn.hashCode());
			}
		} catch (Exception ex) {
			System.out.println("websocketServer onClose error=" + ex.toString());
		}
	}

	@Override
	public void onError(WebSocket conn, Exception e) {
		// TODO Auto-generated method stub
		try {
			if (conn != null) {
				System.out.println(
						"WebSocket connection error ===" + conn.getRemoteSocketAddress().getAddress().getHostAddress());
				ClientEnd c = SocketClientMap.get(conn.hashCode());
				if (c != null) {
					c.connected = false;
				}
				synchronized (_sync_socket_client) {
					SocketClientMap.remove(conn.hashCode());
				}
				conn.close();
			}
		} catch (Exception ex) {
			System.out.println("websocketServer onError error=" + ex.toString());
		}
	}

	@Override
	public void onMessage(WebSocket conn, String message) {
		// TODO Auto-generated method stub
		try {
			System.out.println("recv from: " + conn.getRemoteSocketAddress().getAddress().getHostAddress() + ", hashcode=" + conn.hashCode() + ",  message=" + message);
			ClientEnd client = SocketClientMap.get(conn.hashCode());
			if (client == null)
				return;
			client.UpdateTimeTick();
			if (!message.startsWith("{") || !message.endsWith("}"))
				return;
			JSONObject jsonMsg = JSONObject.parseObject(message);
			if (jsonMsg == null || !jsonMsg.containsKey("Operation")) 
				return;
			String Operation = jsonMsg.getString("Operation");
			if ("Publish".equals(Operation) && jsonMsg.containsKey("Subject") && jsonMsg.containsKey("Message")) {
				String subject = jsonMsg.getString("Subject");
				String msg = jsonMsg.getString("Message");
				if (!"".equals(subject)) {
					AddMessage(subject, msg);
				}
			} else if ("Subscribe".equals(Operation) && jsonMsg.containsKey("Subject")) {
				JSONArray subjectArray = jsonMsg.getJSONArray("Subject");
				if(subjectArray == null) return;
				for(int s=0; s<subjectArray.size();s++) {
					String subject = subjectArray.getString(s);
					if (!"".equals(subject)) {
						if(("RealTimeInfo".equals(subject) || "RealTimeInfoStd".equals(subject)) && jsonMsg.containsKey("Ips")) {
							JSONArray ipsArray = jsonMsg.getJSONArray("Ips");
							if(ipsArray != null && ipsArray.size() > 0) {
								String [] ips = new String[ipsArray.size()];
								for(int i=0;i<ipsArray.size();i++) {
									ips[i] = ipsArray.getString(i);
								}
								client.SubscribeRealTimeInfoAtIps(subject, ips);
							}
						}
						else {
							client.SubscribeSubject(subject);
						}
					}
				}
			} else if ("Unsubscribe".equals(Operation) && jsonMsg.containsKey("Subject")) {
				String subject = jsonMsg.getString("Subject");
				if (!"".equals(subject)) {
					client.UnSubscribeSubject(subject);
				}
			} else if ("test".equals(Operation)) {
				
				//conn.send("你好，这是测试！ 123456!");
				byte [] msg = new byte[4];
				msg[0] = (byte)0xf0;
				msg[1] = (byte)0xf1;
				msg[2] = (byte)0xf2;
				msg[3] = (byte)0xf3;
				
				conn.send(msg);
			}
			
		} catch (Exception ex) {
			System.out.println("websocketServer onMessage error=" + ex.toString());
		}
	}

	@Override
	public void onOpen(WebSocket conn, ClientHandshake clientHandshake) {
		// TODO Auto-generated method stub
		try {
			System.out.println("new WebSocket connection ==="
					+ conn.getRemoteSocketAddress().getAddress().getHostAddress() + ", hashcode=" + conn.hashCode());
			ClientEnd client = new ClientEnd(conn);
			synchronized (_sync_socket_client) {
				SocketClientMap.put(conn.hashCode(), client);
			}
		} catch (Exception ex) {
			System.out.println("websocketServer onOpen error=" + ex.toString());
		}
	}

	@Override
	public void onStart() {
		// TODO Auto-generated method stub
		System.out.println("WebSocketServer Started...");
		if (!Started) {
			Started = true;
			try {
				for (int i = 0; i < 1; i++) {//开启一个线程 就差不多够了

					Thread.sleep(200);
					SendThread t = new SendThread(i + 1);
					t.start();
				}
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	}
	
	public class ClientEnd {
		public ClientEnd(WebSocket conn) {
			socket = conn;
			if (socket != null) {
				ClientIp = conn.getRemoteSocketAddress().getAddress().getHostAddress();
				connected = true;
				UpdateTimeTick();
			}
		}

		private long _timeTick = 0;

		public WebSocket socket;

		public boolean connected = false;

		public String ClientIp = "";
		
		private ArrayList<String> _ips = new ArrayList<String>();

		public void UpdateTimeTick() {
			if(connected)
				_timeTick = System.currentTimeMillis();
		}

		private boolean CheckClientEndValide() {
			return (System.currentTimeMillis() - _timeTick) < 60000;//大于60秒，表示客户端已失去连接
		}

		private ArrayList<String> SubjectsList = new ArrayList<String>();

		public void SubscribeSubject(String subject) {
			if (!SubjectsList.contains(subject)) {
				SubjectsList.add(new String(subject));
			}
		}
		
		public void SubscribeRealTimeInfoAtIps(String subject, String [] ips) {
			if (!SubjectsList.contains(subject)) {
				SubjectsList.add(new String(subject));
				_ips.clear();
				for(int i=0;i<ips.length;i++)
					_ips.add(ips[i]);
			}
		}

		public void UnSubscribeSubject(String subject) {
			if (SubjectsList.contains(subject)) {
				SubjectsList.remove(subject);
			}
		}

		public void PublishMessage(String subject, String message) {
			try {
				if (connected && SubjectsList.contains(subject)) {
					if(_ips.size()>0 && ("RealTimeInfo".equals(subject) || "RealTimeInfoStd".equals(subject))){
						JSONObject obj = (JSONObject) JSON.parse(message);
						JSONObject obj1 = (JSONObject) JSON.parse(message);
						
						if(obj != null) {
							String success = obj.getString("success");
							int total = obj.getIntValue("total");
							JSONArray arr = obj.getJSONArray("rows");
							if("ok".equals(success) && total > 0) {
								obj1.getJSONArray("rows").clear();
								for(int i=0;i<arr.size();i++) {
									String ip = arr.getJSONObject(i).getString("ip");
									if(_ips.contains(ip)) {
										obj1.getJSONArray("rows").add(arr.getJSONObject(i));
									}
								}
								obj1.put("total", obj1.getJSONArray("rows").size());
							}
						}
						if (obj1.getJSONArray("rows").size() > 0)
							socket.send(obj1.toJSONString());
					}else {
						socket.send(message);
					}
				}
			} catch (Exception ex) {
				System.out.println(
						"websocketServer PublishMessage error, hashcode=" + socket.hashCode() + ", " + ex.toString());
				connected = false;
			}
		}
	}
	
	public class Msg {
		public Msg(String subject, String message) {
			Subject = new String(subject);
			Message = new String(message);
		}

		public String Subject;
		public String Message;
	}
	
	public class SendThread extends Thread {
		public SendThread(int id) {
			tid = id;
		}
		private int tid;
		private HashMap<Integer, ClientEnd> SocketClientMap_copy = new HashMap<Integer, ClientEnd>();
		public void run() {
			super.run();
			try {
				System.out.println("SendThread ["+tid+"] start...");
				Vector<Integer> invalidClientKey = new Vector<Integer>();
				while (true) {
					synchronized (_sync_socket_client) {
						SocketClientMap_copy.putAll(SocketClientMap);
					}
					Msg m;
					while ((m = PopMessage()) != null) {
						invalidClientKey.clear();
						for (int key : SocketClientMap_copy.keySet()) {
							if(SocketClientMap_copy.get(key).CheckClientEndValide()) {
								SocketClientMap_copy.get(key).PublishMessage(m.Subject, m.Message);
							}
							else {
								invalidClientKey.add(key);
							}
						}
						for (int i=0; i<invalidClientKey.size(); i++) {
							synchronized (_sync_socket_client) {
								int key = invalidClientKey.get(i);
								ClientEnd c = SocketClientMap.get(key);
								if(c != null && SocketClientMap.get(key).socket != null) {
									SocketClientMap.get(key).socket.close();
									SocketClientMap.remove(key);
									System.out.println("remove inactive client, current client count="+SocketClientMap.size());
								}
							}
						}
					}
					SocketClientMap_copy.clear();
					Thread.sleep(10);
				}
			} catch (Exception e) {
				System.out.println("SendThread ["+tid+"] error, restart...");
				e.printStackTrace();
				RestartSendThread(tid);
			}
		}

	}
}
