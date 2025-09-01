/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.smp.test;

import serverInfo.ServerInfo;

/**
 *
 * @author Martin Meng
 */
public class MqttServer4RealtimeStatus implements Runnable {

	@Override
	public void run() {
		// TODO Auto-generated method stub
		
	}
	
	/*
	 * public Topic[] topics = {new Topic("mqtt/smp/publish/realtimestatus",
	 * QoS.AT_MOST_ONCE), new Topic("mqtt/smp/publish/std_realtimestatus",
	 * QoS.AT_MOST_ONCE)}; public MQTT mqtt = new MQTT(); public BlockingConnection
	 * connection=null; public MqttServer4RealtimeStatus(){
	 * 
	 * } public int initMqtt() throws Exception{ String
	 * mqtturl=String.format("tcp://%s", ServerInfo.getMqttServerIP());
	 * mqtt.setCleanSession(true); mqtt.setConnectAttemptsMax(1);
	 * mqtt.setReconnectDelay(4); mqtt.setSendBufferSize(10485760);
	 * mqtt.setHost(mqtturl); connection = mqtt.blockingConnection();
	 * connection.setReceiveBuffer(10485760); connection.connect();
	 * //connection.subscribe(topics); return 1; } public void run(){ try {
	 * if(initMqtt()==1) { System.out.println("mqtt server run OK:"); MqttReceiver
	 * receiver = new MqttReceiver(topics, connection); MqttSender sender = new
	 * MqttSender(topics, connection); Thread recthread=new Thread(receiver); Thread
	 * sendthread=new Thread(sender); sendthread.start(); recthread.start(); //
	 * while(true){ // Thread.sleep(1000); // } } } catch (Exception e) { // TODO
	 * Auto-generated catch block e.printStackTrace();
	 * System.out.println(e.toString()); } }
	 */
}
