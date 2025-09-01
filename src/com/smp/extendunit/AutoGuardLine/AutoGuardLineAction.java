package com.smp.extendunit.AutoGuardLine;

import java.util.HashMap;
import java.util.Map;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.smp.extendunit.AutoGuardLine.AutoGuardLineItem.CrossAction;

public class AutoGuardLineAction {
	public AutoGuardLineAction() {
		guardCrossesMap.clear();
	}
	// 对接平台接口
	public static JSONObject autoguardLineAction01(String params, String action) {
		//System.out.println("autoguardLineAction01"+" params["+params+"] action["+action+"]");
		JSONObject ret = new JSONObject();
		if("ActionON".equals(action)) { return actionON(params);}
		if("ActionOFF".equals(action)) { return actionOFF(params); }
		if("ActionRESUME".equals(action)) { return actionRESUME(params); }
		if("ActionCrossIgnore".equals(action)) { return actionCrossIgnore(params); }
		if("ActionCrossValid".equals(action)) { return actionCrossValid(params); }
		if("ActionCrossBegin".equals(action)) { return actionCrossBegin(params); }
		if("ActionStatus".equals(action)) { return actionStatus(params); };
		return ret;
	}
	protected static JSONObject actionON(String params) {
		JSONObject ret = new JSONObject();
		JSONObject obj = JSONObject.parseObject(params); 
		if(obj==null) {
			ret.put("result", "");
			return ret;
		}
		AutoGuardLineItem guardline = new AutoGuardLineItem();
		guardline.actionON(params);
		guardCrossesMap.put(obj.getString("guardDevId"), guardline);
		ret.put("result", "ok");
		ret.put("guardDevId", obj.getString("guardDevId"));
		return ret;
	}
	protected static JSONObject actionOFF(String params) {
		JSONObject ret = new JSONObject();
		JSONObject obj = JSONObject.parseObject(params);
		if(obj==null) {
			ret.put("result", "");
			ret.put("info", "ParamError");
			return ret;
		}
		if(guardCrossesMap.containsKey(obj.getString("guardDevId"))==false) {
			ret.put("result", "");
			ret.put("info", "NoGuardDevInRunning");
			return ret;
		}
		AutoGuardLineItem guardline = guardCrossesMap.get(obj.getString("guardDevId"));
		guardline.actionOFF(obj.getString("guardDevId"));
		guardCrossesMap.put(obj.getString("guardDevId"), guardline);
		ret.put("result", "ok");
		ret.put("guardDevId", obj.getString("guardDevId"));
		return ret;
	}
	protected static JSONObject actionRESUME(String params) {
		JSONObject ret = new JSONObject();
		JSONObject obj = JSONObject.parseObject(params);
		if(obj==null) {
			ret.put("result", "");
			ret.put("info", "ParamError");
			return ret;
		}
		if(guardCrossesMap.containsKey(obj.getString("guardDevId"))==false) {
			ret.put("result", "");
			ret.put("info", "NoGuardDevInRunning");
			return ret;
		}
		AutoGuardLineItem guardline = guardCrossesMap.get(obj.getString("guardDevId"));
		guardline.actionRESUME(params);
		guardCrossesMap.put(obj.getString("guardDevId"), guardline);
		ret.put("result", "ok");
		ret.put("guardDevId", obj.getString("guardDevId"));
		return ret;
	}
	protected static JSONObject actionCrossIgnore(String params) {
		JSONObject ret = new JSONObject();
		JSONObject obj = JSONObject.parseObject(params);
		if(obj==null) {
			ret.put("result", "");
			ret.put("info", "ParamError");
			return ret;
		}
		if(guardCrossesMap.containsKey(obj.getString("guardDevId"))==false) {
			ret.put("result", "");
			ret.put("info", "NoGuardDevInRunning");
			return ret;
		}
		AutoGuardLineItem guardline = guardCrossesMap.get(obj.getString("guardDevId"));
		guardline.actionCrossIgnore(params);
		guardCrossesMap.put(obj.getString("guardDevId"), guardline);
		ret.put("result", "ok");
		ret.put("guardDevId", obj.getString("guardDevId"));
		return ret;
	}
	protected static JSONObject actionCrossValid(String params) {
		JSONObject ret = new JSONObject();
		JSONObject obj = JSONObject.parseObject(params);
		if(obj==null) {
			ret.put("result", "");
			ret.put("info", "ParamError");
			return ret;
		}
		if(guardCrossesMap.containsKey(obj.getString("guardDevId"))==false) {
			ret.put("result", "");
			ret.put("info", "NoGuardDevInRunning");
			return ret;
		}
		AutoGuardLineItem guardline = guardCrossesMap.get(obj.getString("guardDevId"));
		guardline.actionCrossValid(params);
		guardCrossesMap.put(obj.getString("guardDevId"), guardline);
		ret.put("result", "ok");
		ret.put("guardDevId", obj.getString("guardDevId"));
		return ret;
	}
	protected static JSONObject actionCrossBegin(String params) {
		JSONObject ret = new JSONObject();
		JSONObject obj = JSONObject.parseObject(params);
		if(obj==null) {
			ret.put("result", "");
			ret.put("info", "ParamError");
			return ret;
		}
		if(guardCrossesMap.containsKey(obj.getString("guardDevId"))==false) {
			ret.put("result", "");
			ret.put("info", "NoGuardDevInRunning");
			return ret;
		}
		AutoGuardLineItem guardline = guardCrossesMap.get(obj.getString("guardDevId"));
		guardline.actionCrossBegin(params);
		guardCrossesMap.put(obj.getString("guardDevId"), guardline);
		ret.put("result", "ok");
		ret.put("guardDevId", obj.getString("guardDevId"));
		return ret;
	}
	protected static JSONObject actionStatus(String params) {
		JSONObject ret = new JSONObject();
		JSONObject obj = JSONObject.parseObject(params);
		if(obj==null) {
			ret.put("result", "");
			ret.put("info", "ParamError");
			return ret;
		}
		if(guardCrossesMap.containsKey(obj.getString("guardDevId"))==false) {
			ret.put("result", "");
			ret.put("info", "NoGuardDevInRunning");
			return ret;
		}
		AutoGuardLineItem guardline = guardCrossesMap.get(obj.getString("guardDevId"));
//		guardline.getStatus();
//		guardline.actionCrossBegin(params);
		ret.put("result", "ok");
		//ret.put("guardlineId", guardline.getGuardLineId());
		ret.put("status", guardline.getStatus());
		return ret;
	}
	public static JSONObject guardLineStatus(){
		JSONArray array = new JSONArray();
		for(String key : guardCrossesMap.keySet()) {
			JSONObject obj = new JSONObject();
			obj.put(key, guardCrossesMap.get(key).getStatus());
			array.add(obj);
		}
		JSONObject ret = new JSONObject();
		ret.put("GuardLineStatus", array);
		return ret;
	}
	// 对接服务接口
	// 设置警卫路线路口
	public static void actionRun(String params) {
		JSONObject obj = JSONObject.parseObject(params);
		if(obj==null) return;
		if(guardCrossesMap.containsKey(obj.getString("guardDevId"))==false) return;
		AutoGuardLineItem guardline = guardCrossesMap.get(obj.getString("guardDevId"));
		int allbeOff = 0;
		if(obj.containsKey("action")) {
			if("off".equals(obj.getString("action"))) {
				allbeOff=1;
			}
		}
		JSONArray array = obj.getJSONArray("rows");
		for(int i=0;i<array.size();i++) {
			JSONObject obj1 = array.getJSONObject(i);
			String currentStatus = obj1.getString("currentStatus");
			if(allbeOff==1) {	// 取消所有路口管控，但不停止警卫路线运行
				guardline.guardAction(obj.getString("guardDevId"), obj1.getIntValue("crossid"), 0);
				continue;
			}
			if("cancel".equals(currentStatus)) {
				guardline.guardAction(obj.getString("guardDevId"), obj1.getIntValue("crossid"), 0);
				//guardCrossesMap.put(obj.getString("guardDevId"), guardline);
			}
			else if("guarded".equals(currentStatus)) {
				guardline.guardAction(obj.getString("guardDevId"), obj1.getIntValue("crossid"), obj1.getIntValue("guardMode"));
				//guardCrossesMap.put(obj.getString("guardDevId"), guardline);
			}
		}
	}
	// 对内接口
	public static void updateItem(String guarddevid, int crossid, CrossAction action) {
		if(guardCrossesMap.containsKey(guarddevid)==false) return;
		AutoGuardLineItem guardline = guardCrossesMap.get(guarddevid);
		guardline.updateItem(crossid, action);
		guardCrossesMap.put(guarddevid, guardline);
		System.out.println("[updateItem] ip="+action.signalIP+" guarded="+action.guarded);
	}

	// 运行参数
	private static Map<String, AutoGuardLineItem> guardCrossesMap = new HashMap<>();
}
