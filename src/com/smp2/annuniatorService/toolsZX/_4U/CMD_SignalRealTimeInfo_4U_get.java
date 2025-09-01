package com.smp2.annuniatorService.toolsZX._4U;

import com.alibaba.fastjson.JSONObject;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_SignalRealTimeInfo_4U_get extends RequestCmdOperationObject {
	public CMD_SignalRealTimeInfo_4U_get() {
		super("GetSignalRealTimeInfo_4U");
	}
	public String SignalIP="";
	
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		try {
			SignalIP = signalIP;
			JSONObject rtnmap = wsClient.send2SignalConnector(this);
			//JSONObject rtnmap = wsClient.getCmdAnswer_4U1(this, signalIP, 0, 5000);
			//JSONObject rtnmap = this.entry2JsonObj(rtn);
			return rtnmap;
		}catch(Exception e) {
			JSONObject rtnmap = new JSONObject();
			rtnmap.put("success", "");
			return rtnmap;
		}
	}
}
