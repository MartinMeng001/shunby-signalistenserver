package com.smp.test;

import org.eclipse.paho.client.mqttv3.IMqttDeliveryToken;
import org.eclipse.paho.client.mqttv3.MqttCallback;
import org.eclipse.paho.client.mqttv3.MqttMessage;

import com.alibaba.fastjson.JSONObject;
import com.smp.test.SchemeReq.SchemeReqFunction;
/**  
 * 发布消息的回调类  
 *   
 * 必须实现MqttCallback的接口并实现对应的相关接口方法  
 *      ◦CallBack 类将实现 MqttCallBack。每个客户机标识都需要一个回调实例。在此示例中，构造函数传递客户机标识以另存为实例数据。在回调中，将它用来标识已经启动了该回调的哪个实例。  
 *  ◦必须在回调类中实现三个方法：  
 *   
 *  public void messageArrived(MqttTopic topic, MqttMessage message)  
 *  接收已经预订的发布。  
 *   
 *  public void connectionLost(Throwable cause)  
 *  在断开连接时调用。  
 *   
 *  public void deliveryComplete(MqttDeliveryToken token))  
 *      接收到已经发布的 QoS 1 或 QoS 2 消息的传递令牌时调用。  
 *  ◦由 MqttClient.connect 激活此回调。  
 *   
 */  
public class MqttV3Callbackj implements MqttCallback {

	@Override
	public void connectionLost(Throwable arg0) {
		// TODO Auto-generated method stub
		// 连接丢失后，一般在这里面进行重连 
		//WriteRunLog("MqttV3 连接丢失");
	}

	@Override
	public void deliveryComplete(IMqttDeliveryToken arg0) {
		// publish后会执行到这里  
		//WriteRunLog("deliveryComplete---------"+ arg0.isComplete());  
	}

	@Override
	public void messageArrived(String arg0, MqttMessage arg1) throws Exception {
		// TODO Auto-generated method stub
    	byte[] payload = arg1.getPayload();
    	if(payload!=null) {
    		if(payload.length>0) {
    			try {
	    			String param = new String(payload, "utf-8");
	    			System.out.printf("recevied msg[%s]\r\n", param);
	    			JSONObject paramsobj = JSONObject.parseObject(param);
	    			//
	    			SchemeReqFunction.addSchemeReqDataItem(paramsobj.getString("ip"), paramsobj.getString("type"));
	    			//WriteRunLog("recevieTopics2MQTTStd param - "+param);
    			}catch(Exception e) {
    				//WriteRunLog("recevieTopics2MQTTStd param - Exception: "+e.toString());
    				//e.printStackTrace();
    			}
    		}
    	}
	}

}
