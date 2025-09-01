package com.smp2.annuniatorService.toolsZX.Hisense;

import com.alibaba.fastjson.JSONObject;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_Hisense_ChannelInfo_get extends RequestCmdOperationObject {
	public CMD_Hisense_ChannelInfo_get() {
		super("GetChannelInfo");
	}
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		JSONObject rtnmap = wsClient.getCmdAnswer_Hisense(this, signalIP, 0, 4000);
		return rtnmap;
	}
}
