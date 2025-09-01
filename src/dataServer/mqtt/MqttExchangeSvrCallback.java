package dataServer.mqtt;

import java.util.Date;
import java.util.Random;

import org.eclipse.paho.client.mqttv3.IMqttDeliveryToken;
import org.eclipse.paho.client.mqttv3.MqttCallback;
import org.eclipse.paho.client.mqttv3.MqttClient;
import org.eclipse.paho.client.mqttv3.MqttConnectOptions;
import org.eclipse.paho.client.mqttv3.MqttException;
import org.eclipse.paho.client.mqttv3.MqttMessage;

import com.alibaba.fastjson.JSONObject;
import com.smp.extendunit.AutoGuardLine.AutoGuardLineAction;
import com.smp.test.SchemeReq.SchemeReqFunction;

public class MqttExchangeSvrCallback implements MqttCallback {

	@Override
	public void connectionLost(Throwable arg0) {
	    // 记录详细的断开连接原因
	    System.out.println("=== MQTT 连接断开 ===");
	    System.out.println("断开原因: " + arg0.getMessage());
	    System.out.println("异常类型: " + arg0.getClass().getName());
	    System.out.println("堆栈跟踪: ");
	    arg0.printStackTrace();
	    
	    // 检查是否由于服务器不可达导致的连接问题
	    if (isConnectionRefused(arg0)) {
	    	System.out.println("服务器不可达，停止MQTT回调重连，将交由线程重启机制处理...");
	        // 关键修改：主动抛出异常，使ThreadRebootable能够捕获并重启线程
	        throw new RuntimeException("MQTT服务器不可达，需要重启线程", arg0);
	    }
	    
	    System.out.println("当前重连尝试次数: " + currentReconnectAttempts + " / 最大重连次数: " + maxReconnectAttempts);
	    
	    if (currentReconnectAttempts < maxReconnectAttempts) {
	        try {
	            // 等待一段时间后进行重连
	            long waitTime = getNextReconnectInterval();
	            System.out.println("等待 " + waitTime + "ms 后尝试重连...");
	            Thread.sleep(waitTime);
	        } catch (InterruptedException e) {
	            System.out.println("重连等待被中断: " + e.getMessage());
	            e.printStackTrace();
	        }

	        try {
	            // 检查客户端状态
	            System.out.println("重连前客户端状态: isConnected=" + client.isConnected());
	            
	            // 使用原始用户名
	            // 不修改原用户名
	            System.out.println("重连使用原始用户名: " + options.getUserName());
	            
	            // 添加重连选项日志
	            System.out.println("重连选项: ");
	            System.out.println("  - 清理会话: " + options.isCleanSession());
	            System.out.println("  - 连接超时: " + options.getConnectionTimeout() + "秒");
	            System.out.println("  - 保持活动间隔: " + options.getKeepAliveInterval() + "秒");
	            
	            // 重新连接
	            System.out.println("正在尝试重新连接到MQTT代理...");
	            client.connect(options);
	            System.out.println("重连成功! 当前客户端状态: isConnected=" + client.isConnected());
	            currentReconnectAttempts = 0; // 重置重连尝试次数
	            
	            // 订阅消息
	            resubscribeTopics();
	            
	        } catch (MqttException e) {
	            currentReconnectAttempts++;
	            System.out.println("重连失败! 尝试次数: " + currentReconnectAttempts);
	            System.out.println("MQTT异常代码: " + e.getReasonCode());
	            System.out.println("MQTT异常消息: " + e.getMessage());
	            e.printStackTrace();
	            
	            // 如果是服务器不可达问题，不再尝试通过回调重连
	            if (isConnectionRefused(e)) {
	                System.out.println("服务器不可达，停止MQTT回调重连，将交由线程重启机制处理...");
	                currentReconnectAttempts = maxReconnectAttempts; // 强制停止重连尝试
	            }
	        }
	    } else {
	        // 达到最大重连次数，执行适当的处理逻辑
	        System.out.println("达到最大重连次数 (" + maxReconnectAttempts + ")，交由线程重启机制处理");
	    }
	}
	// 添加判断连接被拒绝的辅助方法
	private boolean isConnectionRefused(Throwable e) {
	    Throwable cause = e;
	    while (cause != null) {
	        if (cause instanceof java.net.ConnectException && 
	            cause.getMessage() != null && 
	            cause.getMessage().contains("Connection refused")) {
	            return true;
	        }
	        cause = cause.getCause();
	    }
	    return false;
	}
	// 添加指数退避算法
	private long getNextReconnectInterval() {
	    // 指数退避算法
	    long baseInterval = 1000; // 初始1秒
	    long maxInterval = 30000; // 最大30秒
	    
	    long interval = baseInterval * (long)Math.pow(2, Math.min(currentReconnectAttempts, 5));
	    interval = Math.min(interval, maxInterval);
	    
	    // 添加随机抖动，避免连接风暴
	    interval += (long)(Math.random() * 1000);
	    
	    return interval;
	}

	// 主题重新订阅封装为方法
	private void resubscribeTopics() {
	    System.out.println("正在尝试重新订阅主题...");
	    if(topics != null) {
	        if(topics.length > 0) {
	            int Qos = 1;
	            for(String item : topics) {
	                System.out.println("  - 正在订阅主题: " + item + " (QoS=" + Qos + ")");
	                try {
	                    client.subscribe(item, Qos);
	                    System.out.println("    订阅成功: " + item);
	                } catch (Exception e) {
	                    System.out.println("    订阅失败: " + item + " - 错误: " + e.getMessage());
	                    e.printStackTrace();
	                }
	            }
	            System.out.println("所有主题订阅处理完成");
	        } else {
	            System.out.println("没有主题需要订阅 (topics数组长度为0)");
	        }
	    } else {
	        System.out.println("没有主题需要订阅 (topics为null)");
	    }
	}

	@Override
	public void deliveryComplete(IMqttDeliveryToken arg0) {
		// 消息传递完成回调
		try {
			//System.out.println("消息发送完成 - token ID: " + arg0.getMessageId());
		} catch(Exception e) {
			System.out.println("处理消息发送完成回调时出错: " + e.getMessage());
			e.printStackTrace();
		}
	}

	@Override
	public void messageArrived(String topics, MqttMessage arg1) throws Exception {
		// 消息到达回调
		if(topics == null) {
		    System.out.println("收到消息但主题为null，忽略消息");
		    return;
		}
		
		System.out.println("收到消息 - 主题: " + topics + ", QoS: " + arg1.getQos() + ", 重复: " + arg1.isDuplicate());
		
		// 处理特定主题
		if("mqtt/Simulator/reqScheme".equals(topics)) {
			byte[] payload = arg1.getPayload();
	    	if(payload!=null) {
	    		if(payload.length>0) {
	    			try {
		    			String param = new String(payload, "utf-8");
		    			System.out.println("处理 reqScheme 消息: " + param);
		    			JSONObject paramsobj = JSONObject.parseObject(param);
		    			SchemeReqFunction.addSchemeReqDataItem(paramsobj.getString("ip"), paramsobj.getString("type"));
		    			System.out.println("reqScheme 消息处理成功");
	    			} catch(Exception e) {
	    				System.out.println("处理 reqScheme 消息时出错: " + e.getMessage());
	    				e.printStackTrace();
	    			}
	    		} else {
	    		    System.out.println("reqScheme 消息的 payload 为空");
	    		}
	    	} else {
	    	    System.out.println("reqScheme 消息的 payload 为 null");
	    	}
	    	return;
		}
		
		if("mqtt/AppData/crossStatusData".equals(topics)) {
			byte[] payload = arg1.getPayload();
	    	if(payload!=null) {
	    		if(payload.length>0) {
	    			try {
		    			String param = new String(payload, "utf-8");
		    			System.out.println("处理 crossStatusData 消息 (长度: " + param.length() + ")");
		    			AutoGuardLineAction.actionRun(param);
		    			System.out.println("crossStatusData 消息处理成功");
	    			} catch(Exception e) {
	    				System.out.println("处理 crossStatusData 消息时出错: " + e.getMessage());
	    				e.printStackTrace();
	    			}
	    		} else {
	    		    System.out.println("crossStatusData 消息的 payload 为空");
	    		}
	    	} else {
	    	    System.out.println("crossStatusData 消息的 payload 为 null");
	    	}
		} else {
		    System.out.println("收到未知主题的消息: " + topics + " (未处理)");
		}
	}

	/* 参数 */
	private int maxReconnectAttempts = 100;
	private int currentReconnectAttempts = 0;
	private long reconnectInterval = 10000; // 从50000ms改为10000ms (10秒)，更合理的重连间隔
	private MqttClient client = null;
	private MqttConnectOptions options = null;
	private String[] topics = null;
	
	/* 构造 */
	public MqttExchangeSvrCallback(MqttClient client, MqttConnectOptions options, String[] Topics) {
		this.client = client;
		this.options = options;
		this.topics = Topics;
		
		// 打印初始化信息
		System.out.println("=== MQTT回调初始化 ===");
		System.out.println("客户端ID: " + client.getClientId());
		System.out.println("代理URI: " + client.getServerURI());
		System.out.println("主题数量: " + (Topics != null ? Topics.length : 0));
		System.out.println("最大重连尝试次数: " + maxReconnectAttempts);
		System.out.println("重连间隔: " + reconnectInterval + "ms");
	}
}