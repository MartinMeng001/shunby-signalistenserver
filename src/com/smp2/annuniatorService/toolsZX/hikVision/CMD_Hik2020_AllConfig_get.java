package com.smp2.annuniatorService.toolsZX.hikVision;

import com.alibaba.fastjson.JSONObject;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_Hik2020_AllConfig_get extends RequestCmdOperationObject {
	public CMD_Hik2020_AllConfig_get() {
		super("GetAllConfig");
	}
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		JSONObject rtnmap = wsClient.getCmdAnswer_Hik2020(this, signalIP, 1, 20000);
		return rtnmap;
	}
}
