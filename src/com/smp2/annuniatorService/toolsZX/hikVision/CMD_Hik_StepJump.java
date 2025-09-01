package com.smp2.annuniatorService.toolsZX.hikVision;

import com.alibaba.fastjson.JSONObject;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;
import com.smp2.collections.StatusSetAllDevices;

public class CMD_Hik_StepJump extends RequestCmdOperationObject {
	public CMD_Hik_StepJump(int stageNO) {
		super("StepJump");
		StageNO = stageNO;
	}
	public CMD_Hik_StepJump() {
		super("StepJump");
		StageNO = 0;
	}

	public int StageNO = 0;
	private String PhaseName = "";
	private String sigIP = "";
	public JSONObject Parse_result(JSONObject params) throws Exception{
		JSONObject retobj=new JSONObject();
		if(params==null) {
			retobj.put("success", "");
			return retobj;
		}
		if(params.getInteger("Success")==1) {
			updateGuard2Status(PhaseName, sigIP);
			retobj.put("success", "ok");
			retobj.put("result", params);
		}else {
			retobj.put("success", "");
		}
		return retobj;
	}
	protected void updateGuard2Status(String direction, String signalIP) {
		StatusSetAllDevices.setGuardStatusFromPlatformHK(direction, false, signalIP);
	}
	protected void jsonObj2Param(JSONObject param) {
		if(param == null) return;
		StageNO = param.getIntValue("StageNO");
		PhaseName = param.getString("PhaseName");
	}
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		sigIP = signalIP;
		jsonObj2Param(param);
		JSONObject rtnmap = wsClient.getCmdAnswer_Hik(this, signalIP, 1, 5000);
		return Parse_result(rtnmap);
	}
}
