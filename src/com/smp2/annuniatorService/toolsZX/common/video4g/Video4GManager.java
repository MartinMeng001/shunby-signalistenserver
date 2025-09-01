package com.smp2.annuniatorService.toolsZX.common.video4g;

import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;

import serverInfo.ServerInfo;

// 解析数据初始化列表
// 支持订阅管理
// 支持对外发布在线离线
public class Video4GManager {
	private static Map<String, Video4GItem> allDevices = new HashMap<>();
	private static int be4GInVideo = ServerInfo.get4GInVideoMode();
	
	public static int getSignalOnline(String ip) {
		if(be4GInVideo==1) {
			if(allDevices.containsKey(ip)) {
				return allDevices.get(ip).getOnline();
			}
		}
		return -1;
	}
	public static JSONObject parseVideo4G(JSONObject dataobj) {
		try {
			if(dataobj==null) return null;
			if(dataobj.isEmpty()) return null;
			JSONArray array = dataobj.getJSONArray("SignalList");
			if(array==null || array.isEmpty()) return null;
			allDevices.clear();
			JSONObject ret = new JSONObject();
			JSONArray retarray = new JSONArray();			
			for(int i=0; i<array.size(); i++) {
				String item = array.getString(i);
				Video4GItem device = parseTrafficSignalString(item);
				if(device==null)continue;
				allDevices.put(device.getIp(), device);
			}
			JSONArray posArray = dataobj.getJSONArray("SignalPos");
			for(int i=0;i<posArray.size();i++) {
				JSONObject obj = posArray.getJSONObject(i);
				Video4GItem device = allDevices.get(obj.getString("ip"));
				if(device==null)continue;
				device.setbAddManual(obj.getIntValue("bAddManual"));
				device.setLongtitude(obj.getDoubleValue("lon"));
				device.setLatitude(obj.getDoubleValue("lat"));
				System.out.println(device.toString());
				retarray.add(device.toJSONObject());
			}
			ret.put("SignalList", retarray);
			return ret;
		}catch(Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	private static Video4GItem parseTrafficSignalString(String input) {
		Video4GItem item = new Video4GItem();
		// 使用@分割字符串
		String[] parts = input.split("@");

		if (parts.length < 4) {
			System.out.println("格式错误: 字符串应不少于4个部分，由@分隔:");
			return null;
		}

		// 解析各部分
		item.setIp(parts[0]);
		int signalType = Integer.parseInt(parts[1]);
		item.setSignalType(signalType);
		String base64Intersection = parts[2];
		int onlineStatus = Integer.parseInt(parts[3]);
		item.setOnline(onlineStatus);
		String version = "";
		if(parts.length==5) {	// 最后的版本信息可能不存在
			version = parts[4];
		}
		item.setVersion(version);

		// 解码路口名
		String intersectionName = decodeBase64(base64Intersection);
		item.setCrossName(intersectionName);
		return item;
	}

	private static String decodeBase64(String base64String) {
		try {
			byte[] decodedBytes = Base64.getDecoder().decode(base64String);
			return new String(decodedBytes, StandardCharsets.UTF_8);
		} catch (Exception e) {
			return "解码失败: " + e.getMessage();
		}
	}

	// 订阅管理部分
	public static Video4GSubscriptionManager subscriptionMgr = new Video4GSubscriptionManager(5);
}
