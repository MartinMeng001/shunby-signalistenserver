package com.smp2.annuniatorService.toolsZX.GB2017;

import com.alibaba.fastjson.JSONObject;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_GB2017_PhaseDatasHistory extends RequestCmdOperationObject {
	public CMD_GB2017_PhaseDatasHistory() {
		super("GetPhaseDatas_2017");
	}
	public String DateTime_Begin = "";
	public String DateTime_End = "";
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		if(param.containsKey("Begin")==false) return null;
		if(param.containsKey("End")==false) return null;
		DateTime_Begin = param.getString("Begin");
		DateTime_End = param.getString("End");
		JSONObject rtnmap = wsClient.getCmdAnswer_GB2017(this, signalIP, 1, 10000);
		System.out.println("CMD_GB2017_PhaseDatasHistory ret = "+rtnmap.toJSONString());
		return rtnmap;
	}
}
