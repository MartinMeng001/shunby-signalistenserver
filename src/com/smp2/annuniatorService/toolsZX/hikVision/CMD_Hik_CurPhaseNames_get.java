package com.smp2.annuniatorService.toolsZX.hikVision;

import com.alibaba.fastjson.JSONObject;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_Hik_CurPhaseNames_get extends RequestCmdOperationObject {
	public CMD_Hik_CurPhaseNames_get() {
		super("GetCurPhaseNames");
	}
	public JSONObject Parse_result(JSONObject params) throws Exception{
		JSONObject retobj=new JSONObject();
		if(params==null) {
			retobj.put("success", "");
			return retobj;
		}
		if(params.getInteger("Success")==1) {
			retobj.put("success", "ok");
			retobj.put("result", params);
		}else {
			retobj.put("success", "");
		}
		return retobj;
	}
	
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		JSONObject rtnmap = wsClient.getCmdAnswer_Hik(this, signalIP, 1, 5000);
		return Parse_result(rtnmap);
	}
}
