/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.smp.test;


/**
 *
 * @author Martin Meng
 */
public class MqttSender implements Runnable{

	@Override
	public void run() {
		// TODO Auto-generated method stub
		
	}
	/*
	 * private Topic[] topics_send=null; private BlockingConnection
	 * connection_send=null; public MqttSender(Topic[] topics, BlockingConnection
	 * connection) { topics_send=topics; connection_send=connection; } public void
	 * run() { if(topics_send==null) return; if(connection_send==null) return; int
	 * count=0; while(true) { try { for(int i=0;i<topics_send.length;i++) {
	 * if(i==1){ String
	 * payload=CommunicateListenAction.GetAllAnnuniatorStatus5U2Std();
	 * //System.out.println(payload);Encoding.UTF8.GetBytes(payload1)
	 * connection_send.publish(topics_send[i].name().toString(),
	 * payload.getBytes("UTF8"), QoS.AT_MOST_ONCE, false);
	 * 
	 * //connection_send.publish(topics_send[i].name().toString(),
	 * Encoding.UTF8.GetBytes(payload), QoS.AT_LEAST_ONCE, false); }else if(i==0){
	 * String payload2=CommunicateListenAction.GetAllAnnuniatorStatus();
	 * //payload2.getBytes(Charset.)
	 * connection_send.publish(topics_send[i].name().toString(),
	 * payload2.getBytes("UTF8"), QoS.AT_MOST_ONCE, false); }
	 * System.out.println("******************************Sent messages to "
	 * +topics_send[i].name() + " "+ count); } count++; Thread.sleep(1000); } catch
	 * (Exception e) { e.printStackTrace(); } } };
	 */
}
