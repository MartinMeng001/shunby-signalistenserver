package dataServer.mqtt;

import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;

import com.alibaba.fastjson.JSONObject;
import com.smp.extendunit.AutoGuardLine.AutoGuardLineAction;

import dataServer.mqtt.dataDefine.RobotInfoItem;
import dataServer.mqtt.dataDefine.SingleRealtimeInfoItem;

public class MqttDataPublisher {
	/* 只保留最新的一条数据 */
	public static void addRealtimeInfo(byte[] info, boolean refresh) {
		if(refresh)realtimeinfo.clear();
		realtimeinfo.add(info);
	}
	public static byte[] getRealtimeInfo() {
		return realtimeinfo.poll();
	}
	public static void addAutoGuardLineStatus(JSONObject obj, boolean refresh) {
		if(obj==null) return;
		if(refresh) autoGuardlineStatus.clear();
		autoGuardlineStatus.add(obj.toJSONString());
	}
	public static String getAutoGuardLineStatus() {
		return autoGuardlineStatus.poll();
	}
	public static void addSingleRealtimeInfo(String ip, String info, boolean refresh) {
		//if(refresh) singleRealtimeinfo.clear();
		//MqttDataPublisher datapub = new MqttDataPublisher();
		SingleRealtimeInfoItem item = new SingleRealtimeInfoItem();
		item.ip = ip;
		item.data = info;
		singleRealtimeinfo.add(item);
	}
	public static SingleRealtimeInfoItem getSingleRealtimeInfo() {
		return singleRealtimeinfo.poll();
	}
	public static void addGuardDevInfo(String info) {
		guardDevInfo.add(info);
		//AutoGuardLineAction.actionRun(info);
	}
	public static String getGuardDevInfo() {
		return guardDevInfo.poll();
	}
	public static void addAliYunSmsItem(String info, boolean refresh) {
		if(refresh) aliyunSmsInfo.clear();
		aliyunSmsInfo.add(info);
	}
	public static String getAliYunSmsItem() {
		return aliyunSmsInfo.poll();
	}
	public static void addRobotSmsItem(String info, List<String> title, boolean refresh) {
		if(refresh) robotSmsInfo.clear();
		RobotInfoItem item = new RobotInfoItem();
		item.info = info;
		item.title = title;
		robotSmsInfo.add(item);
	}
	public static RobotInfoItem getRobotSmsItem() {
		return robotSmsInfo.poll();
	}
	
	/* 参数 */
	private static ConcurrentLinkedQueue<byte[]> realtimeinfo = new ConcurrentLinkedQueue<>();
	private static ConcurrentLinkedQueue<SingleRealtimeInfoItem> singleRealtimeinfo = new ConcurrentLinkedQueue<>();
	private static ConcurrentLinkedQueue<String> guardDevInfo = new ConcurrentLinkedQueue<>();
	private static ConcurrentLinkedQueue<String> autoGuardlineStatus = new ConcurrentLinkedQueue<>();
	private static ConcurrentLinkedQueue<String> aliyunSmsInfo = new ConcurrentLinkedQueue<>();
	private static ConcurrentLinkedQueue<RobotInfoItem> robotSmsInfo = new ConcurrentLinkedQueue<>();
	/* 构造 */
	public MqttDataPublisher() {
		realtimeinfo.clear();
		singleRealtimeinfo.clear();
		aliyunSmsInfo.clear();
	}

}
