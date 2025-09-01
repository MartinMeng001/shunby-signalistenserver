package com.smp2.annuniatorService.toolsZX.hikVision;

import com.alibaba.fastjson.JSONObject;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_Hik_ControlMode_set extends RequestCmdOperationObject {
//	SYSTEM_CONTROL = 0,//系统控制 =====================> DirectionManualControl:Cancel
//	FIX_PERIOD_CONTROL = 1,//定周期控制  需要指定方案号
//	SENSE_CONTROL = 2,//感应控制  需要指定方案号
//	COORDINATE_CONTROL = 3,//协调感应控制  需要指定方案号
//	ADAPTIVE_CONTROL = 4,//自适应控制 Adaptive
//	YELLOW_FLASH_CONTROL = 5,//黄闪控制================> DirectionManualControl
//	ALL_RED_CONTROL = 6,//全红控制=====================> DirectionManualControl
//	OFF_CONTROL = 7//关灯控制==========================> DirectionManualControl
	public CMD_Hik_ControlMode_set(String controlMode) {
		super("SetControlMode");
		ControlMode = controlMode;
	}

	public CMD_Hik_ControlMode_set(String controlMode, int schemeNO) {
		super("SetControlMode");
		ControlMode = controlMode;
		SchemeNO = schemeNO;
	}
	public CMD_Hik_ControlMode_set() {
		super("SetControlMode");
		ControlMode = "SYSTEM_CONTROL";
		SchemeNO = 0;
	}

	public String ControlMode = "";
	public int SchemeNO = 0;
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
	protected void jsonObj2Param(JSONObject param) {
		if(param == null) return;
		SchemeNO = param.getIntValue("SchemeNO");
		ControlMode = param.getString("ControlMode");
	}
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		jsonObj2Param(param);
		JSONObject rtnmap = wsClient.getCmdAnswer_Hik(this, signalIP, 1, 5000);
		return Parse_result(rtnmap);
	}
}
