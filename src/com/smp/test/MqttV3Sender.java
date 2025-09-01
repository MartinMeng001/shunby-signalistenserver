package com.smp.test;

import static java.lang.Thread.sleep;

import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.zip.GZIPOutputStream;

import org.eclipse.paho.client.mqttv3.MqttClient;
import org.eclipse.paho.client.mqttv3.MqttConnectOptions;
import org.eclipse.paho.client.mqttv3.MqttDeliveryToken;
import org.eclipse.paho.client.mqttv3.MqttException;
import org.eclipse.paho.client.mqttv3.MqttMessage;
import org.eclipse.paho.client.mqttv3.MqttPersistenceException;
import org.eclipse.paho.client.mqttv3.MqttTopic;
import org.eclipse.paho.client.mqttv3.persist.MemoryPersistence;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.smp.extendunit.AutoGuardLine.AutoGuardLineAction;
import com.smp2.collections.StatusSetAllDevices;

import dataServer.mqtt.MqttDataPublisher;
import serverInfo.ServerInfo;

public class MqttV3Sender implements Runnable {
	private static String HOST = "";
	private static String clientId = "mqttV3server";
	
	private static MqttClient client=null;
	private static MqttTopic topic = null;
	private static String username = "";
	private static String password = "";
	private static MqttMessage message = null;
	
	public MqttV3Sender() {
		
	}
	
	private static void connect() throws MqttException {
		if(ServerInfo.getMqttServerIP().equals("")) return;
		HOST=String.format("tcp://%s", ServerInfo.getMqttServerIP());
		//MemoryPersistence设置clientid的保存形式，默认为以内存保存  
		client = new MqttClient(HOST, clientId, new MemoryPersistence());  
		MqttConnectOptions options = new MqttConnectOptions();
		options.setCleanSession(false);
		options.setUserName(username);
		options.setPassword(password.toCharArray());
		// 设置超时时间 
		options.setConnectionTimeout(10);
		// 设置会话心跳时间 
		options.setKeepAliveInterval(20); 
        try {  
            client.setCallback(new MqttV3Callbackj());  
            client.connect(options);  
            //topic = client.getTopic(TOPIC);  
	     } catch (Exception e) {  
	        e.printStackTrace();  
	     }  
	}
	
    public static void publish(MqttMessage message, String sendtopic) throws MqttPersistenceException, MqttException{  
    	topic = client.getTopic(sendtopic);
        MqttDeliveryToken token = topic.publish(message);  
        token.waitForCompletion();  
        //System.out.println(token.isComplete()+"========");  
    }  
	
	public void run2() {
		// TODO Auto-generated method stub
		if(client==null) {
			try {
				MqttV3Sender.connect();
			} catch (MqttException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		System.out.println("MqttV3Sender thread running");
		while(true) {
			try {
				sleep(1000);
	        	JSONArray jsonarray = StatusSetAllDevices.GetAllAnnuniatorStatus2Std(1000);
	        	//System.out.println("Auto Mqtt Data items="+jsonarray.size());
	        	for(int i=0;i<jsonarray.size();i++) {
	        		if(client!=null) {
	        			MqttV3Sender.sendRealtimeByteArray2MQTT(compressData(jsonarray.getJSONObject(i).toJSONString()), "mqtt/smp/publish/std_annuniatorstatus");
	        		}
	        	}
	        	ArrayList<String> singleItemSubscriptions = StatusSetAllDevices.getSubscriptionItems();
	        	if(singleItemSubscriptions.size()==0) continue;
	        	int maxsize = singleItemSubscriptions.size();
	        	if(maxsize>50)maxsize=50;

	        	for(int i=0;i<maxsize;i++) {
	        		String subscriptiontitle = "mqtt/smp/publish/std_annuniatorstatus/"+singleItemSubscriptions.get(i);
	        		JSONObject item = StatusSetAllDevices.getOneSubscription(singleItemSubscriptions.get(i));
	        		if(item==null) continue;
	        		if(client!=null) {
	        			MqttV3Sender.sendRealtimeJSONObject2MQTT(item, subscriptiontitle);
	        		}
	        	}
			} catch (InterruptedException ex) {
            	//return;
            } catch(Exception ex){
            	//return;     	
            }  
		}
	}
	@Override
	public void run() {
		while(true) {
			try {
				sleep(1000);
				MqttDataPublisher.addAutoGuardLineStatus(AutoGuardLineAction.guardLineStatus(), true);
	        	JSONArray jsonarray = StatusSetAllDevices.GetAllAnnuniatorStatus2Std(1000);
	        	//System.out.println("Auto Mqtt Data items="+jsonarray.size());
	        	for(int i=0;i<jsonarray.size();i++) {
	        		if(i==0)MqttDataPublisher.addRealtimeInfo(compressData(jsonarray.getJSONObject(i).toJSONString()), true);
	        		else MqttDataPublisher.addRealtimeInfo(compressData(jsonarray.getJSONObject(i).toJSONString()), false);
	        	}
	        	ArrayList<String> singleItemSubscriptions = StatusSetAllDevices.getSubscriptionItems();
	        	if(singleItemSubscriptions.size()==0) continue;
	        	int maxsize = singleItemSubscriptions.size();
	        	if(maxsize>50)maxsize=50;
	        	System.out.println("Single subscribe size="+maxsize);
	        	for(int i=0;i<maxsize;i++) {
	        		JSONObject item = StatusSetAllDevices.getOneSubscription(singleItemSubscriptions.get(i));
	        		if(item==null) continue;
	        		System.out.println("add for ip:"+singleItemSubscriptions.get(i));
	        		MqttDataPublisher.addSingleRealtimeInfo(singleItemSubscriptions.get(i), item.toJSONString(), false);
//	        		if(i==0)MqttDataPublisher.addSingleRealtimeInfo(singleItemSubscriptions.get(i), item.toJSONString(), true);
//	        		else MqttDataPublisher.addSingleRealtimeInfo(singleItemSubscriptions.get(i), item.toJSONString(), false);
	        	}
	        	
	        	
			} catch (InterruptedException ex) {
            	ex.printStackTrace();
            } catch(Exception ex){
            	ex.printStackTrace();    	
            }  
		}
	}

    protected static byte[] compressData(String datasrc) throws Exception {
    	if(datasrc==null || datasrc.length()==0) return null;
    	long start = System.currentTimeMillis();
    	ByteArrayOutputStream out = new ByteArrayOutputStream();
    	GZIPOutputStream gzip = new GZIPOutputStream(out);
    	gzip.write(datasrc.getBytes("UTF-8"));
    	gzip.close();
    	long end = System.currentTimeMillis();
    	//System.out.println("压缩完成，耗时：" + (end - start) + " ms");
    	//System.out.println("压缩完成，原始大小:：" + datasrc.length() + ", 压缩后大小:"+out.toByteArray().length);
    	byte[] ret = out.toByteArray();
    	out.close();
    	return ret;
    }
    
    public static void sendRealtimeJSONObject2MQTT(JSONObject jsondata, String topic) throws Exception{
//        Topic[] topics={new Topic(topic, QoS.AT_MOST_ONCE)};     
//        mqttConnection_std.publish(topic, jsondata.toJSONString().getBytes("UTF8"), QoS.AT_MOST_ONCE, false);       
        if(message==null) {
        	message = new MqttMessage();
        	message.setQos(1);
        	message.setRetained(true);	
        }
        message.setPayload(jsondata.toJSONString().getBytes("UTF8"));
        publish(message, topic);
    }
    public static void sendRealtimeByteArray2MQTT(byte[] jsondata, String topic) throws Exception{
//        Topic[] topics={new Topic(topic, QoS.AT_MOST_ONCE)};     
//        mqttConnection_std.publish(topic, jsondata, QoS.AT_MOST_ONCE, false);
        if(message==null) {
        	message = new MqttMessage();
        	message.setQos(1);
        	message.setRetained(true);	
        }
        message.setPayload(jsondata);
        publish(message, topic);
    }
    public static void sendSmsInfoByMqtt(String smsinfo) throws Exception {
        if(message==null) {
        	message = new MqttMessage();
        	message.setQos(1);
        	message.setRetained(true);	
        }
        message.setPayload(smsinfo.getBytes("UTF8"));
        publish(message, "/sms/aliYun/message/");
    }

}
