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
public class MqttReceiver implements Runnable{

	@Override
	public void run() {
		// TODO Auto-generated method stub
		
	}
	/*
	 * private Topic[] topics_rec=null; private BlockingConnection
	 * connection_rec=null; public MqttReceiver(Topic[] topics, BlockingConnection
	 * connection) { topics_rec=topics; connection_rec=connection; } public void
	 * run() { if(topics_rec==null) return; if(connection_rec==null) return;
	 * 
	 * // try { // System.out.println("subscribe "+topics_rec[0].name() + " " +
	 * topics_rec[1].name());connection_rec.subscribe(topics_rec); // } catch
	 * (Exception ex) { // System.out.println(ex.toString()); // }
	 * //System.out.println("mqtt server run OK: 05"); while(true) { try { Message
	 * message = connection_rec.receive(200, TimeUnit.MILLISECONDS);
	 * if(message!=null) { System.out.println("rec:" + new
	 * String(message.getPayload())); } Thread.sleep(200); } catch (Exception e) {
	 * // TODO Auto-generated catch block e.printStackTrace(); } } };
	 */
}
