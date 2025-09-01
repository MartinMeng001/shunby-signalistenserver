/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.smp.test;

import static java.lang.Thread.sleep;

import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import java.util.zip.GZIPOutputStream;

//import org.fusesource.mqtt.client.BlockingConnection;
//import org.fusesource.mqtt.client.MQTT;
//import org.fusesource.mqtt.client.Message;
//import org.fusesource.mqtt.client.QoS;
//import org.fusesource.mqtt.client.Topic;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.smp.test.SchemeReq.SchemeReqFunction;
import com.smp2.collections.StatusSetAllDevices;

import serverInfo.ServerInfo;

/**
 *
 * @author Martin Meng
 */
public class Mqtt4RealtimeStatus implements Runnable{
    private static int JustAllowOnce=0;
    //private static MQTT mqttProductor = null;
    //private static BlockingConnection mqttConnection = null;
    
    //private static MQTT mqttProductor_std = null;
    //private static BlockingConnection mqttConnection_std = null;  
    //private static CallbackConnection mqttConnection_std = null;
    private static String errorInfo = "";
    private static String errorInfo2 = "";
    private static  int counttime = 0;
    public static String getErrorInfo() {
    	if(errorInfo2.equals("")==false) return errorInfo2;
    	errorInfo = String.format("---No Error:%d\r\n", counttime);
		return errorInfo;
	}
	public static int getJustAllowOnce() {
        return JustAllowOnce;
    }
    private static void closeMqtt(){
		/*
		 * if(mqttConnection!=null) { try { mqttConnection.disconnect();
		 * }catch(Exception e) {
		 * System.out.println("closeMqtt Exception = "+e.toString()); } mqttConnection =
		 * null; } if(mqttConnection_std!=null) { try { mqttConnection_std.disconnect();
		 * }catch(Exception e) {
		 * System.out.println("closeMqtt Exception = "+e.toString()); }
		 * mqttConnection_std = null; }
		 */
    }
    private static void initMqtt() throws Exception{
    	if(ServerInfo.getMqttServerIP2().equals("")) return;
		/*
		 * if(mqttProductor==null) { mqttProductor=new MQTT(); String
		 * mqtturl=String.format("tcp://%s", ServerInfo.getMqttServerIP2()); //String
		 * mqtturl="tcp://192.168.1.151:1884"; mqttProductor.setHost(mqtturl);
		 * mqttProductor.setCleanSession(true);
		 * mqttProductor.setConnectAttemptsMax(100); mqttProductor.setReconnectDelay(4);
		 * mqttProductor.setReceiveBufferSize(10485760);
		 * System.out.println("Connected to emqx:"+mqtturl); }
		 */
		/*
		 * mqttConnection=mqttProductor.blockingConnection();
		 * mqttConnection.setReceiveBuffer(10485760); mqttConnection.connect();
		 */
        //System.out.println("Connected to emqx");
    }
    private static void initMqttStd() throws Exception{
    	if(ServerInfo.getMqttServerIP().equals("")) return;
		/*
		 * if(mqttProductor_std==null) { mqttProductor_std=new MQTT(); String
		 * mqtturl=String.format("tcp://%s", ServerInfo.getMqttServerIP());
		 * //System.out.println("try to Artemis2 "+mqtturl);
		 * mqttProductor_std.setHost(mqtturl); mqttProductor_std.setCleanSession(true);
		 * mqttProductor_std.setConnectAttemptsMax(100);
		 * mqttProductor_std.setReconnectDelay(4);
		 * mqttProductor_std.setReceiveBufferSize(10485760);
		 * System.out.println("Connected to emqx:"+mqtturl); }
		 * mqttConnection_std=mqttProductor_std.blockingConnection();
		 * mqttConnection_std.setReceiveBuffer(10485760); mqttConnection_std.connect();
		 */
        subscribeTopics2MQTTStd();
        
    }
    public Mqtt4RealtimeStatus(){
        
    }
    public static void sendSmsInfoByMqtt(String smsinfo) throws Exception {
		/*
		 * if(mqttProductor_std!=null) { System.out.println("send sms : "+smsinfo);
		 * System.out.println("/sms/aliYun/message/ ");
		 * Mqtt4RealtimeStatus.sendRealtimeData2MQTTStd(smsinfo,
		 * "/sms/aliYun/message/"); }
		 */
    }
    @Override
    public void run(){
        if(Mqtt4RealtimeStatus.JustAllowOnce==1) return;
        System.out.println("Mqtt4RealtimeStatus thread start");
        if(Mqtt4RealtimeStatus.JustAllowOnce==0){
        	Mqtt4RealtimeStatus.JustAllowOnce=1;
            try{
                Mqtt4RealtimeStatus.initMqtt();
                Mqtt4RealtimeStatus.initMqttStd();
            }catch(Exception e){
                System.out.println("Mqtt4RealtimeStatus Initial Exception = " + e.toString());
                return;
            }          
        }
        //errorInfo = "No Error";
        counttime = 0;
        while(true){
            try {     	
            	// 向两个不同的服务发送同一份信息，所以一份信息发两次
            	//sleep(1000);
            	//errorInfo = String.format("No Error:%d\r\n", counttime);
            	sleep(800);
            	//WriteRunLog("recevieTopics2MQTTStd enter");
            	Mqtt4RealtimeStatus.recevieTopics2MQTTStd(200);
            	//WriteRunLog("GetAllAnnuniatorStatus2Std enter");
            	// Martin Temp
            	JSONArray jsonarray = StatusSetAllDevices.GetAllAnnuniatorStatus2Std(1000);
            	//System.out.println("Auto Mqtt Data items="+jsonarray.size());
            	//WriteRunLog("Mqtt data send to server");
				/*
				 * for(int i=0;i<jsonarray.size();i++) { if(mqttConnection!=null) {
				 * //System.out.println("Send Mqtt Data to Sub");
				 * //Mqtt4RealtimeStatus.sendRealtimeJSONObject2MQTT(jsonarray.getJSONObject(i),
				 * "mqtt/smp/publish/std_annuniatorstatus");
				 * Mqtt4RealtimeStatus.sendRealtimeByteArray2MQTT(compressData(jsonarray.
				 * getJSONObject(i).toJSONString()), "mqtt/smp/publish/std_annuniatorstatus"); }
				 * if(mqttConnection_std!=null) {
				 * //System.out.println("Send Mqtt Data to Main");
				 * //Mqtt4RealtimeStatus.sendRealtimeJSONObject2MQTT(jsonarray.getJSONObject(i),
				 * "mqtt/smp/publish/std_annuniatorstatus");
				 * Mqtt4RealtimeStatus.sendRealtimeByteArray2MQTT(compressData(jsonarray.
				 * getJSONObject(i).toJSONString()), "mqtt/smp/publish/std_annuniatorstatus"); }
				 * //compressData(jsonarray.getJSONObject(i).toJSONString()); }
				 */
            	ArrayList<String> singleItemSubscriptions = StatusSetAllDevices.getSubscriptionItems();
            	if(singleItemSubscriptions.size()==0) continue;
            	int maxsize = singleItemSubscriptions.size();
            	if(maxsize>50)maxsize=50;
            	//WriteRunLog("Mqtt data send to server - single subscription");
				/*
				 * for(int i=0;i<maxsize;i++) { String subscriptiontitle =
				 * "mqtt/smp/publish/std_annuniatorstatus/"+singleItemSubscriptions.get(i);
				 * JSONObject item =
				 * StatusSetAllDevices.getOneSubscription(singleItemSubscriptions.get(i));
				 * if(item==null) continue; if(mqttConnection!=null) {
				 * //System.out.println("Send Mqtt Data to Sub");
				 * Mqtt4RealtimeStatus.sendRealtimeJSONObject2MQTT(item, subscriptiontitle); }
				 * if(mqttConnection_std!=null) {
				 * //System.out.println("Send Mqtt Data to Main");
				 * Mqtt4RealtimeStatus.sendRealtimeJSONObject2MQTT(item, subscriptiontitle); } }
				 */
//            	counttime++;
                //CommunicateListenAction.Get3_4_5UAnnuniatorStatus();//zx--20210219   添加     发送3_4_5U信号机状态 短信                   
            } catch (InterruptedException ex) {
            	//WriteRunLog("Mqtt InterruptedException - "+ex.toString());
            	//System.out.println("Mqtt4RealtimeStatus thread InterruptedException = " + ex.toString());
            	Date errordate = new Date();
            	errorInfo2 = "InterruptedException-"+errordate.toString();
            	//Mqtt4RealtimeStatus.JustAllowOnce=0;
            	//closeMqtt();        
            } catch(Exception ex){
            	//WriteRunLog("Mqtt Exception - "+ex.toString());
            	Date errordate = new Date();
            	errorInfo2 = "Exception-"+errordate.toString();
            	Mqtt4RealtimeStatus.JustAllowOnce=0;
            	closeMqtt();
            	return;
                //System.out.println("Mqtt4RealtimeStatus thread Exception = " + ex.toString());        	
            }   
            
        }
        
//        Mqtt4RealtimeStatus.JustAllowOnce=0;
    }

    protected byte[] compressData(String datasrc) throws Exception {
    	if(datasrc==null || datasrc.length()==0) return null;
    	long start = System.currentTimeMillis();
    	ByteArrayOutputStream out = new ByteArrayOutputStream();
    	GZIPOutputStream gzip = new GZIPOutputStream(out);
    	gzip.write(datasrc.getBytes("UTF-8"));
    	gzip.close();
    	long end = System.currentTimeMillis();
    	//System.out.println("压缩完成，耗时：" + (end - start) + " ms");
    	//System.out.println("压缩完成，原始大小:：" + datasrc.length() + ", 压缩后大小:"+out.toByteArray().length);
    	return out.toByteArray();
    }
    
    public static void sendRealtimeJSONObject2MQTT(JSONObject jsondata, String topic) throws Exception{
        //Topic[] topics={new Topic(topic, QoS.AT_MOST_ONCE)};     
        //mqttConnection_std.publish(topic, jsondata.toJSONString().getBytes("UTF8"), QoS.AT_MOST_ONCE, false);
    }
    public static void sendRealtimeByteArray2MQTT(byte[] jsondata, String topic) throws Exception{
        //Topic[] topics={new Topic(topic, QoS.AT_MOST_ONCE)};     
        //mqttConnection_std.publish(topic, jsondata, QoS.AT_MOST_ONCE, false);
    }
    public static void sendRealtimeData2MQTT(String datastr, String topic) throws Exception{
        //Topic[] topics={new Topic(topic, QoS.AT_MOST_ONCE)};
        //mqttConnection.publish(topic, datastr.getBytes("UTF8"), QoS.AT_MOST_ONCE, false);
    }
    public static void sendRealtimeData2MQTTStd(String datastr, String topic) throws Exception{
        //Topic[] topics={new Topic(topic, QoS.AT_MOST_ONCE)};
        //mqttConnection_std.publish(topic, datastr.getBytes("UTF8"), QoS.AT_MOST_ONCE, false);
    }
    public static void subscribeTopics2MQTTStd() throws Exception{
    	//Topic[] topics= {new Topic("mqtt/Simulator/reqScheme", QoS.AT_MOST_ONCE)};
    	//mqttConnection_std.subscribe(topics);
    }
    public static void recevieTopics2MQTTStd(int timeout) throws Exception{
    	try {
			/*
			 * Message msg = mqttConnection_std.receive(timeout, TimeUnit.MILLISECONDS);
			 * if(msg==null) return; byte[] payload = msg.getPayload(); if(payload!=null) {
			 * if(payload.length>0) { String param = new String(payload, "utf-8");
			 * JSONObject paramsobj = JSONObject.parseObject(param);
			 * //System.out.printf("recevied topic[%s], msg[%s]\r\n", msg.getTopic(),
			 * param); //WriteRunLog("recevieTopics2MQTTStd param - "+param);
			 * SchemeReqFunction.addSchemeReqDataItem(paramsobj.getString("ip"),
			 * paramsobj.getString("type")); } } msg.ack();
			 */
    	}catch(Exception e) {
    		//WriteRunLog("recevieTopics2MQTTStd Exception - "+e.toString());
    	}
    }
}
