package com.smp.test;

import static java.lang.Thread.sleep;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.zip.GZIPOutputStream;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.smp.test.SchemeReq.SchemeReqFunction;
import com.smp2.collections.StatusSetAllDevices;

import serverInfo.ServerInfo;

public class Mqtt4RealtimeStatusEvent implements Runnable {
	private static int JustAllowOnce=0;
	// Mqtt服务
	private static String HOST = "";
	// 客户端id
	private static String clientId = "mqtt_signalListenserver";
	// 用户名
	private static String userName = "";
	// 密码
	private static String password = "";
	// 客户端与服务端消息传递的最大间隔。它能够使服务器检测到客户端的网络是否已经丢失，而无需等待TCP/IP超时
	private static short KEEP_ALIVE = 20;
	// 
	//private static MQTT mqtt = null;
	//private static CallbackConnection connection = null;
	public static int getJustAllowOnce() {
        return JustAllowOnce;
    }
	// 配置mqtt连接
	@SuppressWarnings("deprecation")
	public static void startMqtt() throws Exception{
		if(ServerInfo.getMqttServerIP().equals("")) return;
		
	}
	
	@Override
	public void run() {
		// TODO Auto-generated method stub
		try {
	        if(Mqtt4RealtimeStatusEvent.JustAllowOnce==1) return;
	        System.out.println("Mqtt4RealtimeStatusEvent thread start");
	        if(Mqtt4RealtimeStatusEvent.JustAllowOnce==0){
	        	Mqtt4RealtimeStatusEvent.JustAllowOnce=1;
	        	Mqtt4RealtimeStatusEvent.startMqtt();      
	        }
			Mqtt4RealtimeStatusEvent.startMqtt();
		}catch(Exception e) {
			//WriteRunLog("mqtt thread start exception - "+e.toString());
			e.printStackTrace();
			return;
		}
		while(true){
			try {
				sleep(1000);
	        	JSONArray jsonarray = StatusSetAllDevices.GetAllAnnuniatorStatus2Std(1000);
	        	//System.out.println("Auto Mqtt Data items="+jsonarray.size());
	        	//WriteRunLog("Mqtt data send to server");
				/*
				 * for(int i=0;i<jsonarray.size();i++) { if(connection!=null) {
				 * //System.out.println("Send Mqtt Data to Sub");
				 * //Mqtt4RealtimeStatus.sendRealtimeJSONObject2MQTT(jsonarray.getJSONObject(i),
				 * "mqtt/smp/publish/std_annuniatorstatus");
				 * Mqtt4RealtimeStatusEvent.sendRealtimeByteArray2MQTT(compressData(jsonarray.
				 * getJSONObject(i).toJSONString()), "mqtt/smp/publish/std_annuniatorstatus"); }
				 * }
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
				 * if(item==null) continue; if(connection!=null) {
				 * //System.out.println("Send Mqtt Data to Sub");
				 * Mqtt4RealtimeStatusEvent.sendRealtimeJSONObject2MQTT(item,
				 * subscriptiontitle); } }
				 */
			} catch (InterruptedException ex) {
            	//WriteRunLog("Mqtt InterruptedException - "+ex.toString());
            	//System.out.println("Mqtt4RealtimeStatus thread InterruptedException = " + ex.toString());
            	//Date errordate = new Date();
            	//errorInfo2 = "InterruptedException-"+errordate.toString();
            	Mqtt4RealtimeStatusEvent.JustAllowOnce=0;
            	//closeMqtt();   
            	return;
            } catch(Exception ex){
            	//WriteRunLog("Mqtt Exception - "+ex.toString());
            	//Date errordate = new Date();
            	//errorInfo2 = "Exception-"+errordate.toString();
            	Mqtt4RealtimeStatusEvent.JustAllowOnce=0;
            	return;
                //System.out.println("Mqtt4RealtimeStatus thread Exception = " + ex.toString());        	
            }  
		}
		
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
    public static void sendSmsInfoByMqtt(String smsinfo) throws Exception {
		/*
		 * if(connection==null) return; { System.out.println("send sms : "+smsinfo);
		 * System.out.println("/sms/aliYun/message/ ");
		 * Mqtt4RealtimeStatusEvent.sendRealtimeData2MQTT(smsinfo,
		 * "/sms/aliYun/message/"); }
		 */
    }
    public static void sendRealtimeData2MQTT(String datastr, String topic) throws Exception{

        //System.out.println("Send to Artemis");
        //Topic[] topics={new Topic("mqtt/smp/publish/realtimestatus", QoS.AT_LEAST_ONCE)};
		/*
		 * if(connection==null) return; Topic[] topics={new Topic(topic,
		 * QoS.AT_MOST_ONCE)}; connection.publish(topic, datastr.getBytes("UTF8"),
		 * QoS.AT_MOST_ONCE, false, new Callback<Void>() {
		 * 
		 * @Override public void onFailure(Throwable arg0) { // TODO Auto-generated
		 * method stub
		 * //WriteRunLog("Mqtt Callback sendRealtimeJSONObject2MQTT Failure");
		 * arg0.printStackTrace(); }
		 * 
		 * @Override public void onSuccess(Void arg0) { // TODO Auto-generated method
		 * stub
		 * 
		 * }
		 * 
		 * });
		 */
    }
    public static void sendRealtimeJSONObject2MQTT(JSONObject jsondata, String topic) throws Exception{
		/*
		 * if(connection==null) return; Topic[] topics={new Topic(topic,
		 * QoS.AT_MOST_ONCE)}; connection.publish(topic,
		 * jsondata.toJSONString().getBytes("UTF8"), QoS.AT_MOST_ONCE, false, new
		 * Callback<Void>() {
		 * 
		 * @Override public void onFailure(Throwable arg0) { // TODO Auto-generated
		 * method stub
		 * //WriteRunLog("Mqtt Callback sendRealtimeJSONObject2MQTT Failure");
		 * arg0.printStackTrace(); }
		 * 
		 * @Override public void onSuccess(Void arg0) { // TODO Auto-generated method
		 * stub
		 * 
		 * }
		 * 
		 * });
		 */
    }
    public static void sendRealtimeByteArray2MQTT(byte[] jsondata, String topic) throws Exception{
		/*
		 * if(connection==null) return; Topic[] topics={new Topic(topic,
		 * QoS.AT_MOST_ONCE)}; connection.publish(topic, jsondata, QoS.AT_MOST_ONCE,
		 * false, new Callback<Void>() {
		 * 
		 * @Override public void onFailure(Throwable arg0) { // TODO Auto-generated
		 * method stub
		 * //WriteRunLog("Mqtt Callback sendRealtimeJSONObject2MQTT Failure");
		 * arg0.printStackTrace(); }
		 * 
		 * @Override public void onSuccess(Void arg0) { // TODO Auto-generated method
		 * stub
		 * 
		 * }
		 * 
		 * });
		 */
    }
}
