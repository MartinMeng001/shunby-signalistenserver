package dataServer.mqtt;

import org.eclipse.paho.client.mqttv3.MqttClient;
import org.eclipse.paho.client.mqttv3.MqttConnectOptions;
import org.eclipse.paho.client.mqttv3.MqttException;
import org.eclipse.paho.client.mqttv3.persist.MemoryPersistence;

import com.smp2.collections.StatusSetAllDevices;
import com.smp2.collections.SubScriptionDataItem;

import dataServer.mqtt.dataDefine.*;
import serverInfo.ServerInfo;
import template.threadMonitor.ThreadProcess;

public class MqttExchangeSvr extends ThreadProcess {

	@Override
	public void init() throws Exception {
		try {
			// 读配置文件
			String ipaddr = ServerInfo.getMqttServerIP();
			System.out.println("mqtt:ip=" + ipaddr);
			if (ipaddr == null) {
				System.out.println("MQTT服务器IP配置为空，初始化失败");
				return;
			}

			username = "";
			password = "";

			Host = String.format("tcp://%s", ipaddr);

			// 创建MQTT客户端
			client = new MqttClient(Host, clientId, new MemoryPersistence());
			System.out.println("mqtt: Host=" + Host + " clientId=" + clientId);

			// MQTT连接设置
			options = new MqttConnectOptions();
			// 设置清理会话
			options.setCleanSession(false);
			// 设置用户名密码
			options.setUserName(username);
			options.setPassword(password.toCharArray());
			// 增加超时时间为30秒
			options.setConnectionTimeout(30);
			// 心跳时间
			options.setKeepAliveInterval(60);

			// 设置自动重连 - 关键改动点
			options.setAutomaticReconnect(true);
			System.out.println("已启用MQTT自动重连机制");

			// 设置遗嘱消息
			String willTopic = "mqtt/client/status";
			String willPayload = "{\"clientId\":\"" + clientId + "\",\"status\":\"offline\"}";
			options.setWill(willTopic, willPayload.getBytes(), 1, true);

			// 设置回调，使用增强版的回调处理类
			client.setCallback(new EnhancedMqttCallback(client, options, topics_sub));

			// 尝试连接
			connectToBroker();

		} catch (Exception e) {
			System.out.println("mqtt: init exception: " + e.getMessage());
			e.printStackTrace();
			throw e;
		}
	}

	// 添加连接方法
	private void connectToBroker() {
		int maxAttempts = 10;
		int attemptCount = 0;
		long reconnectInterval = 5000; // 初始重连间隔5秒

		while (attemptCount < maxAttempts) {
			try {
				System.out.println("尝试连接MQTT服务器 (尝试 " + (attemptCount + 1) + "/" + maxAttempts + ")");

				// 检查服务器可达性
				if (isServerReachable()) {
					client.connect(options);
					System.out.println("MQTT服务器连接成功");

					// 订阅主题
					if (topics_sub != null) {
						int Qos = 1;
						for (String item : topics_sub) {
							System.out.println("订阅主题: " + item);
							client.subscribe(item, Qos);
						}
					}
					// 连接成功，退出循环
					return;
				} else {
					System.out.println("MQTT服务器不可达，等待重试");
				}
			} catch (MqttException e) {
				System.out.println("MQTT连接失败: " + e.getMessage());
				System.out.println("错误代码: " + e.getReasonCode());
				// 获取根本原因
				Throwable cause = e.getCause();
				if (cause != null) {
					System.out.println("根本原因: " + cause.getMessage());
				}
			}

			attemptCount++;

			// 如果未达到最大尝试次数，等待后重试
			if (attemptCount < maxAttempts) {
				try {
					System.out.println("等待 " + reconnectInterval + "ms 后重试连接...");
					Thread.sleep(reconnectInterval);
					// 使用指数退避增加等待时间，但最大不超过30秒
					reconnectInterval = Math.min(reconnectInterval * 2, 30000);
				} catch (InterruptedException ie) {
					System.out.println("等待被中断: " + ie.getMessage());
					Thread.currentThread().interrupt();
					break;
				}
			}
		}

		if (attemptCount >= maxAttempts) {
			System.out.println("达到最大连接尝试次数，无法连接到MQTT服务器");
		}
	}

	// 检查服务器可达性
	private boolean isServerReachable() {
		try {
			// 从Host中提取IP地址和端口
			String host = Host.substring(6); // 移除tcp://
			String ip = host;
			int port = 1883; // 默认MQTT端口

			if (host.contains(":")) {
				String[] parts = host.split(":");
				ip = parts[0];
				port = Integer.parseInt(parts[1]);
			}

			// 尝试建立TCP连接
			java.net.Socket socket = new java.net.Socket();
			socket.connect(new java.net.InetSocketAddress(ip, port), 3000); // 3秒超时
			socket.close();
			return true;
		} catch (Exception e) {
			System.out.println("服务器可达性检查失败: " + e.getMessage());
			return false;
		}
	}
	static long lastConnectionCheckTime = 0;
	@Override
	public void run() throws Exception {
		// 检查连接状态，如果断开则尝试重连		
	    long currentTime = System.currentTimeMillis();
	    
	    // 只在需要时检查连接状态（每30秒检查一次）
	    if (currentTime - lastConnectionCheckTime > 30000) {
	        if (client != null && !client.isConnected()) {
	            System.out.println("检测到MQTT连接已断开，尝试重新连接");
	            try {
	                if (isServerReachable()) {
	                    if (!client.isConnected()) {
	                        client.reconnect();
	                        System.out.println("MQTT重新连接成功");
	                    }
	                } else {
	                    System.out.println("MQTT服务器不可达，等待下次检查");
	                }
	            } catch (MqttException e) {
	                System.out.println("MQTT重连失败: " + e.getMessage());
	            }
	        }
	        lastConnectionCheckTime = currentTime;
	    }
	    boolean isConnected = (client != null && client.isConnected());
		// 只有在连接正常时执行消息发布逻辑
		
		// 原有的消息发布逻辑
		byte[] realtimeinfo = MqttDataPublisher.getRealtimeInfo();
		while (realtimeinfo != null) {
			if(isConnected)postData2Topic(topic_pub_realtimeinfo, realtimeinfo);
			realtimeinfo = MqttDataPublisher.getRealtimeInfo();
		}

		SingleRealtimeInfoItem singlerealtimeinfo = MqttDataPublisher.getSingleRealtimeInfo();
		int maxCounts = 20;
		while (singlerealtimeinfo != null) {
			String topic = topic_pub_singlerealtimeinfo + singlerealtimeinfo.ip;
			if(isConnected)postData2Topic(topic, singlerealtimeinfo.data);
			singlerealtimeinfo = MqttDataPublisher.getSingleRealtimeInfo();
			maxCounts--;
			if (maxCounts == 0)
				break;
		}

		maxCounts = 20;
		SubScriptionDataItem subscriptitem = StatusSetAllDevices.getSubScriptionItem();
		while (subscriptitem != null) {
			String topic = topic_pub_singlelastperiodinfo + subscriptitem.signalIp;
			if(isConnected)postData2Topic(topic, subscriptitem.data);
			subscriptitem = StatusSetAllDevices.getSubScriptionItem();
			maxCounts--;
			if (maxCounts == 0)
				break;
			System.out.println("[MQTT]TOPIC:" + topic);
		}

		String guardDevinfo = MqttDataPublisher.getGuardDevInfo();
		if (guardDevinfo != null) {
			// System.out.println("publish the info: "+guardDevinfo);
			if(isConnected)postData2Topic(topic_pub_guardLineDev, guardDevinfo);
			// guardDevinfo = MqttDataPublisher.getGuardDevInfo();
		}
		String autoguardlinestatus = MqttDataPublisher.getAutoGuardLineStatus();
		if (autoguardlinestatus != null) {
			// System.out.println("publish the autoguardlineinfo: "+autoguardlinestatus);
			if(isConnected)postData2Topic(topic_pub_autoguardline, autoguardlinestatus);
		}
		String aliyuninfo = MqttDataPublisher.getAliYunSmsItem();
		if (aliyuninfo != null) {
			if(isConnected)postData2Topic(topic_pub_aliyunSms, aliyuninfo);
		}
		RobotInfoItem robotinfo = MqttDataPublisher.getRobotSmsItem();
		if (robotinfo != null) {
			if (robotinfo.info != null && robotinfo.title.size() > 0) {
				for (int i = 0; i < robotinfo.title.size(); i++) {
					String title = robotinfo.title.get(i);
					if (title == null || "".equals(title) || "100".equals(title))
						if(isConnected)postData2Topic(topic_pub_robotInfo, robotinfo.info);
						else System.out.println("[MQTT]Unconnected, can't send to "+topic_pub_robotInfo);
					else
						if(isConnected)postData2Topic(topic_pub_robotInfo + title, robotinfo.info);
						else System.out.println("[MQTT]Unconnected, can't send to "+topic_pub_robotInfo+title);
				}
			}
		}

		Thread.sleep(10); // 增加休眠时间，避免频繁检查连接状态
	}

	@Override
	public void close() throws Exception {
		try {
			if (client != null) {
				if (client.isConnected()) {
					System.out.println("正在断开MQTT连接...");
					client.disconnect();
				}
				System.out.println("正在关闭MQTT客户端...");
				client.close();
			}
			options = null;
			System.out.println("MQTT资源已释放");
		} catch (MqttException e) {
			System.out.println("关闭MQTT连接时出错: " + e.getMessage());
			e.printStackTrace();
			throw e;
		}
	}

	/* 功能 */
	protected void postData2Topic(String topics, String message) throws MqttException {
		if (client == null)
			return;
		if (client.isConnected() == false) {
			System.out.println("MQTT未连接，无法发布消息到主题: " + topics);
			return;
		}
		int qos = 1;
		try {
			client.publish(topics, message.getBytes("UTF8"), qos, false);
		} catch (Exception e) {
			System.out.println("发布消息到主题 " + topics + " 失败: " + e.getMessage());
			e.printStackTrace();
		}
	}

	protected void postData2Topic(String topics, byte[] message) throws MqttException {
		if (client == null)
			return;
		if (client.isConnected() == false) {
			System.out.println("MQTT未连接，无法发布消息到主题: " + topics);
			return;
		}
		int qos = 1;
		try {
			client.publish(topics, message, qos, false);
		} catch (Exception e) {
			System.out.println("发布消息到主题 " + topics + " 失败: " + e.getMessage());
			e.printStackTrace();
		}
	}

	/* 参数 */
	private String Host = "";
	private String clientId = "clientid_listen";
	private MqttClient client = null;
	private MqttConnectOptions options = null;
	private String username = "";
	private String password = "";
	private final String[] topics_sub = { "mqtt/AppData/crossStatusData", "mqtt/Simulator/reqScheme" };
	private final String topic_pub_guardLineDev = "mqtt/AppData/platform_guardDevInfo";
	private final String topic_pub_realtimeinfo = "mqtt/smp/publish/std_annuniatorstatus";
	private final String topic_pub_autoguardline = "mqtt/smp/publish/autoguardlinestatus";
	private final String topic_pub_singlerealtimeinfo = "mqtt/smp/publish/std_annuniatorstatus/";
	private final String topic_pub_singlelastperiodinfo = "mqtt/smp/publish/LastPeriodInfo/";
	private final String topic_pub_status4baidu = "mqtt/Simulator/status";
	private final String topic_pub_scheme4baidu = "mqtt/Simulator/reqScheme";
	private final String topic_pub_aliyunSms = "/sms/aliYun/message/";
	private final String topic_pub_robotInfo = "mqtt/shungby/publish/SmsMessage";

	/* 构造 */
	public MqttExchangeSvr() {
		clientId = "mqttV3SignalListenServer01";
	}
}