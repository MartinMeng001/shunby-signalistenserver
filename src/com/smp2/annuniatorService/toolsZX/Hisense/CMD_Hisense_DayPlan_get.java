package com.smp2.annuniatorService.toolsZX.Hisense;

import com.alibaba.fastjson.JSONObject;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_Hisense_DayPlan_get extends RequestCmdOperationObject {
	public CMD_Hisense_DayPlan_get() {
		super("GetDayPlan");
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
		CMD_Hisense_DayPlan_set dayplanset = new CMD_Hisense_DayPlan_set();
		if(dayplanset.initObj2params(rtnmap)==false) return null;
		return dayplanset.updateData(param, signalIP, wsClient);
	}
}
