package com.smp.extendunit.AutoGuardLine;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.smp.sysSet.action.GuardDevicestableAction;
import com.smp2.annuniatorService.toolsZX.DataPublishModeJsonStyleA;

import dataServer.mqtt.MqttDataPublisher;

public class AutoGuardLineItem {
	public AutoGuardLineItem() {
		
	}
	
	private String guardlineId = "";
	private String guarddevId = "";
	public String getGuardLineId() {
		return this.guardlineId;
	}
	public String getGuardDevId() {
		return this.guarddevId;
	}
	
	public void actionON(String params) {
		JSONObject obj = JSONObject.parseObject(params);
		if(obj==null) return;
		// 获取警卫路线路口
		GuardDevicestableAction guardDevAction = new GuardDevicestableAction(); 
		JSONObject ret = guardDevAction.getGuardLinesCrosses(obj.getString("guardlineid"));
		guardlineId = obj.getString("guardlineid");
		if(ret==null) return; //System.out.println("LineItem ActionON 002");
		// 组织数据
		ret.put("guardDevId", obj.getString("guardDevId"));
		guarddevId = obj.getString("guardDevId");
		ret.put("Action", "ON");
		if(obj.containsKey("guardDistance")) {
			ret.put("guardDistance", obj.getInteger("guardDistance"));
		}
		if(obj.containsKey("cancelGuardDistance")) {
			ret.put("cancelGuardDistance", obj.getInteger("cancelGuardDistance"));
		}
		init(ret.getJSONArray("rows"));
		// 设置发布数据
		MqttDataPublisher.addGuardDevInfo(ret.toJSONString()); System.out.println("LineItem ActionON 003");
	}
	// 取消所有管控
	public void actionOFF(String deviceid) {
		System.out.println("enter actionOFF");
		for(Integer key:crossesAction.keySet()) {
			CrossAction action = crossesAction.get(key);
			if(action.action!=0) {
				action.action=0;
				cancelGuardAction(deviceid, key, action);
				crossesAction.put(key, action);	
			}
		}
	}
	// 恢复警卫路线
	public void actionRESUME(String params) {
		System.out.println("enter actionRESUME");
		for(Integer key:crossesAction.keySet()) {
			CrossAction action = crossesAction.get(key);
			action.action=1;
			crossesAction.put(key, action);		
		}
	}
	public void actionCrossIgnore(String params) {
		JSONObject obj = JSONObject.parseObject(params);
		if(obj==null) return;
		CrossAction crossact = crossesAction.get(obj.getInteger("crossid"));
		if(crossact == null) return;
		cancelGuardAction(obj.getString("guardDevId"), obj.getInteger("crossid"), crossact);
		crossact.action = 0;
		crossact.guarded = 0;
		crossesAction.put(obj.getInteger("crossid"), crossact);
	}
	public void actionCrossValid(String params) {
		JSONObject obj = JSONObject.parseObject(params);
		if(obj==null) return;
		CrossAction crossact = crossesAction.get(obj.getInteger("crossid"));
		if(crossact == null) return;
		crossact.action = 1;
		crossesAction.put(obj.getInteger("crossid"), crossact);
	}
	public void actionCrossBegin(String params) {
		
	}
	public JSONObject getStatus() {
		JSONObject ret = new JSONObject();
		int status = 0;
		JSONArray array = new JSONArray();
		for(Integer key:crossesAction.keySet()) {
			JSONObject item = new JSONObject();
			CrossAction action = crossesAction.get(key);
			item.put("crossid", key);
			item.put("action", action.action==1?"running":"stop");
			item.put("guarded", action.guarded>0?"guarded":"free");
			if(status==0 && action.action==1) status = 1;
			array.add(item);
		}
		ret.put("runStatus", status==1?"running":"stop");
		ret.put("rows", array);
		ret.put("guardlineId", this.guardlineId);
		ret.put("guarddevId", this.guarddevId);
		return ret;
	}
	public void updateItem(int crossid, CrossAction action) {
		crossesAction.put(crossid, action);
	}
	protected void init(JSONArray array) {
		crossesAction.clear();
		for(int i=0;i<array.size();i++) {
			JSONObject obj = array.getJSONObject(i);
			CrossAction crossact = new CrossAction();
			crossact.signalIP = obj.getString("ip");
			crossesAction.put(obj.getInteger("crossid"), crossact);
		}
	}
	public void guardAction(String deviceid, int crossid, int direction) {
		try {
			CrossAction crossact = crossesAction.get(crossid);
			if(crossact == null) return;
			if(crossact.action == 0) return;	// 本路口不允许管控
			if(crossact.guarded==direction) return;	// 如果通过自动管控过，不再重复管控，避免通过其它方式取消管控后，会被本管控重新管控
			if(direction==0) {
				cancelGuardAction(deviceid, crossid, crossact);
			}else {
				JSONObject cmd = new JSONObject();
				cmd.put("CheckSignalIP", crossact.signalIP);
				cmd.put("mode", direction);
				cmd.put("period", 180);
				//DataPublishModeJsonStyleA.SetGuardControlWithStatus(cmd.toJSONString());
				guardProcess(deviceid, crossid, cmd.toJSONString(), direction);
			}
			//crossesAction.put(crossid, crossact);
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	protected void cancelGuardAction(String deviceid, int crossid, CrossAction action) {
		try {
			JSONObject cmd = new JSONObject();
			cmd.put("CheckSignalIP", action.signalIP);
			cmd.put("mode", 0);
			cmd.put("period", 0);
			//DataPublishModeJsonStyleA.SetGuardControlWithStatus(cmd.toJSONString());
			guardProcess(deviceid, crossid, cmd.toJSONString(), 0);
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	protected void guardProcess(String deviceid, int crossid, String guardstr, int mode) {
		if(guardstr==null) return;
		CompletableFuture<String> future = CompletableFuture.supplyAsync(() -> {
			try {
				JSONObject ret = DataPublishModeJsonStyleA.SetGuardControlWithStatus(guardstr);
				System.out.println("guardResult="+ret.toJSONString());
				if("ok".equals(ret.getString("success"))){
					return "guardOK";
				}else {
					return "guardFailed";
				}
			}catch(Exception e) {
				e.printStackTrace();
			}
			return "guardFailed";
		});
		future.thenAccept(result -> {
			System.out.println("crossid="+crossid+" "+result);
			if("guardOK".equals(result)) {
				CrossAction crossact = crossesAction.get(crossid);
				if(mode==0)crossact.guarded=0;
				else crossact.guarded=mode;
				AutoGuardLineAction.updateItem(deviceid, crossid, crossact);
			}
		});
	}
	
	
	private Map<Integer, CrossAction> crossesAction = new HashMap<>();
	public class CrossAction{
		public String signalIP;
		public int action=1;	// 0=disable, 1=enable
		public int guarded=0;	// 0=unguarded 1=guarded
		public void info() {
			System.out.println("CrossAction: "+ signalIP + " action="+action+" guarded="+guarded);
		}
	}
}
