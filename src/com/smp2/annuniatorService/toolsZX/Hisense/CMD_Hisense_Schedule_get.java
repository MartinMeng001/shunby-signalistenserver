package com.smp2.annuniatorService.toolsZX.Hisense;

import com.alibaba.fastjson.JSONObject;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_Hisense_Schedule_get extends RequestCmdOperationObject {
	public CMD_Hisense_Schedule_get() {
		super("GetSchedule");
	}
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		JSONObject rtnmap = wsClient.getCmdAnswer_Hisense(this, signalIP, 0, 4000);
		return rtnmap;
	}
	public JSONObject setDataItem(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		if(param==null) return null;
		JSONObject rtnmap = wsClient.getCmdAnswer_Hisense(this, signalIP, 0, 4000);
		CMD_Hisense_Schedule_set scheduleset = new CMD_Hisense_Schedule_set();
		if(scheduleset.initObj2params(rtnmap)==false) return null;
		return scheduleset.updateData(param, signalIP, wsClient);
	}
}
