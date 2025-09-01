package com.smp2.annuniatorService.toolsZX.hikVision;

import com.alibaba.fastjson.JSONObject;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_Hik_AllConfig_set extends RequestCmdOperationObject {
	public CMD_Hik_AllConfig_set() {
		super("SetAllConfig");
	}
	
	public void initSignalConfig(JSONObject data) {
		SignalConfig.getAllConfigFromJson(data);
	}
	
	public HikAllConfig SignalConfig = new HikAllConfig();
	
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		JSONObject rtnmap = wsClient.getCmdAnswer_Hik(this, signalIP, 1, 60000);
		return rtnmap;
	}
}
