package com.smp2.annuniatorService.toolsZX.hikVision;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class FileMode_Hik_Access {
	public FileMode_Hik_Access() {
	}
	
	public CMD_Hik_AllConfig_set configSet = new CMD_Hik_AllConfig_set();
	private AccessManager accessManager = new AccessManager();
	
	// 访问海康配置之前，必须先通过这个接口获取accesskey，如果有人占用，则不允许访问
	// 每次只允许一个人访问，每次只允许修改一台信号机
	public JSONObject readyConfigFile(JSONObject params, String signalIp, WebSocketClientStart wsClient) throws Exception {
		JSONObject retobj = new JSONObject();
		String key = params.getString("key");
		if(accessManager.checkAccessKey(key)) {
			configSet.SignalConfig.resetAllItems();
			CMD_Hik_AllConfig_get configGet = new CMD_Hik_AllConfig_get();
			JSONObject dataobj = configGet.setData(null, signalIp, wsClient);
			configSet.initSignalConfig(dataobj);
			String accesskey = accessManager.getAccessKey();
			retobj.put("success", "ok");
			retobj.put("key", accesskey);
			retobj.put("access", "allowed");
			retobj.put("timecount", accessManager.getRemainsTime());
			return retobj;
		}
		if(accessManager.checkAccessPriority()==false) {
			String accesskey = accessManager.getAccessKey();
			retobj.put("success", "");
			//retobj.put("key", accesskey);
			retobj.put("access", "denied");
		}else {
			configSet.SignalConfig.resetAllItems();
			CMD_Hik_AllConfig_get configGet = new CMD_Hik_AllConfig_get();
			JSONObject dataobj = configGet.setData(null, signalIp, wsClient);
			configSet.initSignalConfig(dataobj);
			String accesskey = accessManager.getAccessKey();
			retobj.put("success", "ok");
			retobj.put("key", accesskey);
			retobj.put("access", "allowed");
			retobj.put("timecount", accessManager.getRemainsTime());
			//retobj.put("datalength", dataobj.size());
			//retobj.put("data", dataobj);
		}
		return retobj;
	}
	// 修改内容，需要写入信号机才能生效
	public JSONObject writeConfigFile(JSONObject params, String signalIp, WebSocketClientStart wsClient) throws Exception {
		JSONObject retobj = new JSONObject();
		String key = params.getString("key");
		if(accessManager.checkAccessKey(key)) {
			configSet.setData(null, signalIp, wsClient);
			//String accesskey = accessManager.getAccessKey();
			retobj.put("success", "ok");
			retobj.put("access", "allowed");
			retobj.put("timecount", accessManager.getRemainsTime());	
			retobj.put("data", JSON.toJSONString(configSet.SignalConfig));
		} else {
			retobj.put("success", "");
			retobj.put("access", "denied");
		}
		return retobj;
	}
	// 修改完毕后，必须调用停止修改接口，允许其它用户访问修改接口
	public JSONObject stopConfigFile(JSONObject params, String signalIp, WebSocketClientStart wsClient) throws Exception {
		JSONObject retobj = new JSONObject();
		String key = params.getString("key");
		if(accessManager.checkAccessKey(key)==false) {
			retobj.put("success", "");
			retobj.put("access", "denied");
			retobj.put("timecount", accessManager.getRemainsTime());
		}else {
			accessManager.stop();
			String accesskey = accessManager.getAccessKey();
			retobj.put("success", "ok");
			//retobj.put("key", accesskey);
			retobj.put("access", "allowed");
			retobj.put("timecount", accessManager.getRemainsTime());
		}
		return retobj;
	}
	// 修改过程中如果时间不够，可以调用这个接口，更新许可操作的时间
	public JSONObject updateAccessPermit(JSONObject params, String signalIp, WebSocketClientStart wsClient) throws Exception {
		JSONObject retobj = new JSONObject();
		String key = params.getString("key");
		if(accessManager.checkAccessKey(key)==false) {
			retobj.put("success", "");
			retobj.put("access", "denied");
			retobj.put("timecount", accessManager.getRemainsTime());
		}else {
			accessManager.update();
			//String accesskey = accessManager.getAccessKey();
			retobj.put("success", "ok");
			//retobj.put("key", accesskey);
			retobj.put("access", "allowed");
			retobj.put("timecount", accessManager.getRemainsTime());
		}
		return retobj;
	}
	
	// 001
	public JSONObject setChannelName(JSONObject param) {
		JSONObject retobj = new JSONObject();
		String key = param.getString("key");
		if(accessManager.checkAccessKey(key)==false) {
			retobj.put("success", "");
			retobj.put("access", "denied");
			retobj.put("timecount", accessManager.getRemainsTime());
		}else {
			retobj.put("success", "ok");
			retobj.put("data", configSet.SignalConfig.setChannelName(param));
			retobj.put("access", "allowed");
			retobj.put("timecount", accessManager.getRemainsTime());
		}
		return retobj;
	}
	// 002
	public JSONObject setChannelTable(JSONObject param) {
		JSONObject retobj = new JSONObject();
		String key = param.getString("key");
		if(accessManager.checkAccessKey(key)==false) {
			retobj.put("success", "");
			retobj.put("access", "denied");
			retobj.put("timecount", accessManager.getRemainsTime());
		}else {
			retobj.put("success", "ok");
			retobj.put("data", configSet.SignalConfig.setChannelTable(param));
			retobj.put("access", "allowed");
			retobj.put("timecount", accessManager.getRemainsTime());
		}
		return retobj;
	}
	// 003
	public JSONObject setCountdownParam(JSONObject param) {
		JSONObject retobj = new JSONObject();
		String key = param.getString("key");
		if(accessManager.checkAccessKey(key)==false) {
			retobj.put("success", "");
			retobj.put("access", "denied");
			retobj.put("timecount", accessManager.getRemainsTime());
		}else {
			retobj.put("success", "ok");
			retobj.put("data", configSet.SignalConfig.setCountdownParam(param));
			retobj.put("access", "allowed");
			retobj.put("timecount", accessManager.getRemainsTime());
		}
		return retobj;
	}
	// 004
	public JSONObject setDayPlan(JSONObject param) {
		JSONObject retobj = new JSONObject();
		String key = param.getString("key");
		if(accessManager.checkAccessKey(key)==false) {
			retobj.put("success", "");
			retobj.put("access", "denied");
			retobj.put("timecount", accessManager.getRemainsTime());
		}else {
			retobj.put("success", "ok");
			retobj.put("data", configSet.SignalConfig.setDayPlan(param));
			retobj.put("access", "allowed");
			retobj.put("timecount", accessManager.getRemainsTime());
		}
		return retobj;
	}
	// 005
	public JSONObject setDetectParam(JSONObject param) {
		JSONObject retobj = new JSONObject();
		String key = param.getString("key");
		if(accessManager.checkAccessKey(key)==false) {
			retobj.put("success", "");
			retobj.put("access", "denied");
			retobj.put("timecount", accessManager.getRemainsTime());
		}else {
			retobj.put("success", "ok");
			retobj.put("data", configSet.SignalConfig.setDetectParam(param));
			retobj.put("access", "allowed");
			retobj.put("timecount", accessManager.getRemainsTime());
		}
		return retobj;
	}
	// 006
	public JSONObject setFollowPhaseTable(JSONObject param) {
		JSONObject retobj = new JSONObject();
		String key = param.getString("key");
		if(accessManager.checkAccessKey(key)==false) {
			retobj.put("success", "");
			retobj.put("access", "denied");
			retobj.put("timecount", accessManager.getRemainsTime());
		}else {
			retobj.put("success", "ok");
			retobj.put("data", configSet.SignalConfig.setFollowPhaseTable(param));
			retobj.put("access", "allowed");
			retobj.put("timecount", accessManager.getRemainsTime());
		}
		return retobj;
	}
	// 007
	public JSONObject setPhaseTable(JSONObject param) {
		JSONObject retobj = new JSONObject();
		String key = param.getString("key");
		if(accessManager.checkAccessKey(key)==false) {
			retobj.put("success", "");
			retobj.put("access", "denied");
			retobj.put("timecount", accessManager.getRemainsTime());
		}else {
			retobj.put("success", "ok");
			retobj.put("data", configSet.SignalConfig.setPhaseTable(param));
			retobj.put("access", "allowed");
			retobj.put("timecount", accessManager.getRemainsTime());
		}
		return retobj;
	}
	// 008
	public JSONObject setSchedule(JSONObject param) {
		JSONObject retobj = new JSONObject();
		String key = param.getString("key");
		if(accessManager.checkAccessKey(key)==false) {
			retobj.put("success", "");
			retobj.put("access", "denied");
			retobj.put("timecount", accessManager.getRemainsTime());
		}else {
			retobj.put("success", "ok");
			retobj.put("data", configSet.SignalConfig.setSchedule(param));
			retobj.put("access", "allowed");
			retobj.put("timecount", accessManager.getRemainsTime());
		}
		return retobj;
	}
	// 009
	public JSONObject setScheme(JSONObject param) {
		JSONObject retobj = new JSONObject();
		String key = param.getString("key");
		if(accessManager.checkAccessKey(key)==false) {
			retobj.put("success", "");
			retobj.put("access", "denied");
			retobj.put("timecount", accessManager.getRemainsTime());
		}else {
			retobj.put("success", "ok");
			retobj.put("data", configSet.SignalConfig.setScheme(param));
			retobj.put("access", "allowed");
			retobj.put("timecount", accessManager.getRemainsTime());
		}
		return retobj;
	}
	// 010
	public JSONObject setSystemParam(JSONObject param) {
		JSONObject retobj = new JSONObject();
		String key = param.getString("key");
		if(accessManager.checkAccessKey(key)==false) {
			retobj.put("success", "");
			retobj.put("access", "denied");
			retobj.put("timecount", accessManager.getRemainsTime());
		}else {
			retobj.put("success", "ok");
			retobj.put("data", configSet.SignalConfig.setSystemParam(param));
			retobj.put("access", "allowed");
			retobj.put("timecount", accessManager.getRemainsTime());
		}
		return retobj;
	}
	// 011
	public JSONObject setVehicleDetector(JSONObject param) {
		JSONObject retobj = new JSONObject();
		String key = param.getString("key");
		if(accessManager.checkAccessKey(key)==false) {
			retobj.put("success", "");
			retobj.put("access", "denied");
			retobj.put("timecount", accessManager.getRemainsTime());
		}else {
			retobj.put("success", "ok");
			retobj.put("data", configSet.SignalConfig.setVehicleDetector(param));
			retobj.put("access", "allowed");
			retobj.put("timecount", accessManager.getRemainsTime());
		}
		return retobj;
	}
	
	
	// 001
	public JSONObject getChannelName(JSONObject param) {
		JSONObject retobj = new JSONObject();
		String key = param.getString("key");
		if(accessManager.checkAccessKey(key)==false) {
			retobj.put("success", "ok");
			retobj.put("access", "denied");
			retobj.put("data", configSet.SignalConfig.getChannelName());
			retobj.put("timecount", accessManager.getRemainsTime());
		}else {
			retobj.put("success", "ok");
			retobj.put("data", configSet.SignalConfig.getChannelName());
			retobj.put("access", "allowed");
			retobj.put("timecount", accessManager.getRemainsTime());
		}
		return retobj;
	}
	// 002
	public JSONObject getChannelTable(JSONObject param) {
		JSONObject retobj = new JSONObject();
		String key = param.getString("key");
		if(accessManager.checkAccessKey(key)==false) {
			retobj.put("success", "ok");
			retobj.put("access", "denied");
			retobj.put("data", configSet.SignalConfig.getChannelTable());
			retobj.put("timecount", accessManager.getRemainsTime());
		}else {
			retobj.put("success", "ok");
			retobj.put("data", configSet.SignalConfig.getChannelTable());
			retobj.put("access", "allowed");
			retobj.put("timecount", accessManager.getRemainsTime());
		}
		return retobj;
	}
	// 003
	public JSONObject getCountdownParam(JSONObject param) {
		JSONObject retobj = new JSONObject();
		String key = param.getString("key");
		if(accessManager.checkAccessKey(key)==false) {
			retobj.put("success", "ok");
			retobj.put("access", "denied");
			retobj.put("data", configSet.SignalConfig.getCountdownParam());
			retobj.put("timecount", accessManager.getRemainsTime());
		}else {
			retobj.put("success", "ok");
			retobj.put("data", configSet.SignalConfig.getCountdownParam());
			retobj.put("access", "allowed");
			retobj.put("timecount", accessManager.getRemainsTime());
		}
		return retobj;
	}
	// 004
	public JSONObject getDayPlan(JSONObject param) {
		JSONObject retobj = new JSONObject();
		String key = param.getString("key");
		if(accessManager.checkAccessKey(key)==false) {
			retobj.put("success", "ok");
			retobj.put("access", "denied");
			retobj.put("data", configSet.SignalConfig.getDayPlan());
			retobj.put("timecount", accessManager.getRemainsTime());
		}else {
			retobj.put("success", "ok");
			retobj.put("data", configSet.SignalConfig.getDayPlan());
			retobj.put("access", "allowed");
			retobj.put("timecount", accessManager.getRemainsTime());
		}
		return retobj;
	}
	// 005
	public JSONObject getDetectParam(JSONObject param) {
		JSONObject retobj = new JSONObject();
		String key = param.getString("key");
		if(accessManager.checkAccessKey(key)==false) {
			retobj.put("success", "ok");
			retobj.put("access", "denied");
			retobj.put("data", configSet.SignalConfig.getDetectParam());
			retobj.put("timecount", accessManager.getRemainsTime());
		}else {
			retobj.put("success", "ok");
			retobj.put("data", configSet.SignalConfig.getDetectParam());
			retobj.put("access", "allowed");
			retobj.put("timecount", accessManager.getRemainsTime());
		}
		return retobj;
	}
	// 006
	public JSONObject getFollowPhaseTable(JSONObject param) {
		JSONObject retobj = new JSONObject();
		String key = param.getString("key");
		if(accessManager.checkAccessKey(key)==false) {
			retobj.put("success", "ok");
			retobj.put("access", "denied");
			retobj.put("data", configSet.SignalConfig.getFollowPhaseTable());
			retobj.put("timecount", accessManager.getRemainsTime());
		}else {
			retobj.put("success", "ok");
			retobj.put("data", configSet.SignalConfig.getFollowPhaseTable());
			retobj.put("access", "allowed");
			retobj.put("timecount", accessManager.getRemainsTime());
		}
		return retobj;
	}
	// 007
	public JSONObject getPhaseTable(JSONObject param) {
		JSONObject retobj = new JSONObject();
		String key = param.getString("key");
		if(accessManager.checkAccessKey(key)==false) {
			retobj.put("success", "ok");
			retobj.put("access", "denied");
			retobj.put("data", configSet.SignalConfig.getPhaseTable());
			retobj.put("timecount", accessManager.getRemainsTime());
		}else {
			retobj.put("success", "ok");
			retobj.put("data", configSet.SignalConfig.getPhaseTable());
			retobj.put("access", "allowed");
			retobj.put("timecount", accessManager.getRemainsTime());
		}
		return retobj;
	}
	// 008
	public JSONObject getSchedule(JSONObject param) {
		JSONObject retobj = new JSONObject();
		String key = param.getString("key");
		if(accessManager.checkAccessKey(key)==false) {
			retobj.put("success", "ok");
			retobj.put("access", "denied");
			retobj.put("data", configSet.SignalConfig.getSchedule());
			retobj.put("timecount", accessManager.getRemainsTime());
		}else {
			retobj.put("success", "ok");
			retobj.put("data", configSet.SignalConfig.getSchedule());
			retobj.put("access", "allowed");
			retobj.put("timecount", accessManager.getRemainsTime());
		}
		return retobj;
	}
	// 009
	public JSONObject getScheme(JSONObject param) {
		JSONObject retobj = new JSONObject();
		String key = param.getString("key");
		if(accessManager.checkAccessKey(key)==false) {
			retobj.put("success", "ok");
			retobj.put("access", "denied");
			retobj.put("data", configSet.SignalConfig.getScheme());
			retobj.put("timecount", accessManager.getRemainsTime());
		}else {
			retobj.put("success", "ok");
			retobj.put("data", configSet.SignalConfig.getScheme());
			retobj.put("access", "allowed");
			retobj.put("timecount", accessManager.getRemainsTime());
		}
		return retobj;
	}
	// 010
	public JSONObject getSystemParam(JSONObject param) {
		JSONObject retobj = new JSONObject();
		String key = param.getString("key");
		if(accessManager.checkAccessKey(key)==false) {
			retobj.put("success", "ok");
			retobj.put("access", "denied");
			retobj.put("data", configSet.SignalConfig.getSystemParam());
			retobj.put("timecount", accessManager.getRemainsTime());
		}else {
			retobj.put("success", "ok");
			retobj.put("data", configSet.SignalConfig.getSystemParam());
			retobj.put("access", "allowed");
			retobj.put("timecount", accessManager.getRemainsTime());
		}
		return retobj;
	}
	// 011
	public JSONObject getVehicleDetector(JSONObject param) {
		JSONObject retobj = new JSONObject();
		String key = param.getString("key");
		if(accessManager.checkAccessKey(key)==false) {
			retobj.put("success", "ok");
			retobj.put("access", "denied");
			retobj.put("data", configSet.SignalConfig.getVehicleDetector());
			retobj.put("timecount", accessManager.getRemainsTime());
		}else {
			retobj.put("success", "ok");
			retobj.put("data", configSet.SignalConfig.getVehicleDetector());
			retobj.put("access", "allowed");
			retobj.put("timecount", accessManager.getRemainsTime());
		}
		return retobj;
	}
}
