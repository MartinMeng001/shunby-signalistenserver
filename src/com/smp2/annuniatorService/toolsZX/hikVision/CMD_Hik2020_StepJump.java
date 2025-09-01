package com.smp2.annuniatorService.toolsZX.hikVision;

import com.alibaba.fastjson.JSONObject;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;
import com.smp2.collections.StatusSetAllDevices;

public class CMD_Hik2020_StepJump extends RequestCmdOperationObject {
	public CMD_Hik2020_StepJump(int phaseNO, int ctrlTime) {
		super("StepJump");
		PhaseNO = phaseNO;
		CtrlTime = ctrlTime;
	}
	public CMD_Hik2020_StepJump() {
		super("StepJump");
	}

	public int PhaseNO = 0;
	public int CtrlTime = 0;
	private String sigIP = "";
	
	public JSONObject Parse_result(JSONObject params) throws Exception{
		JSONObject retobj=new JSONObject();
		if(params==null) {
			retobj.put("success", "");
			return retobj;
		}
		if(params.getInteger("Success")==1) {
			updateGuard2Status("锁相", sigIP);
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
		PhaseNO = param.getIntValue("StageNO");
		CtrlTime = param.getIntValue("CtrlTime");
	}
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		sigIP = signalIP;
		jsonObj2Param(param);
		JSONObject rtnmap = wsClient.getCmdAnswer_Hik2020(this, signalIP, 1, 5000);
		return Parse_result(rtnmap);
	}
}
