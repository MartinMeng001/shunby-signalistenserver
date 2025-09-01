package com.smp2.annuniatorService.toolsZX.GB2017;

import com.alibaba.fastjson.JSONObject;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_GB2017_UpdateCurrentScheme extends RequestCmdOperationObject {
	public CMD_GB2017_UpdateCurrentScheme() {
		super("UpdateCurrentScheme_2017");
	}
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		JSONObject rtnmap = wsClient.getCmdAnswer_GB2017(this, signalIP, 1, 5000);
		System.out.println("CMD_GB2017_UpdateCurrentScheme ret = "+rtnmap.toJSONString());
		return rtnmap;
	}
}
