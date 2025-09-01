package com.smp2.annuniatorService.toolsZX._4U;

import com.alibaba.fastjson.JSONObject;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_4U_9C_GetClxq extends RequestCmdOperationObject {
	public CMD_4U_9C_GetClxq() {
		super("GetClxq");
	}
	
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		JSONObject rtnmap = wsClient.send2SignalConnector(this, signalIP, 0, CMD4U_SingletonSetting.getTimeoutMs());
		return rtnmap;
	}
}
