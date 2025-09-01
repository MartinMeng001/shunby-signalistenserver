package com.smp2.annuniatorService.toolsZX.Jari2007;

import com.alibaba.fastjson.JSONObject;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_Jari_TimeIntervalTableParam_get extends RequestCmdOperationObject {
	public CMD_Jari_TimeIntervalTableParam_get(int timeIntervalTableNo) {
		super("GetTimeIntervalTableParam", (byte) Jari2007_common.JariCommandType.InquireAnswer.getIndex(),
				(byte) Jari2007_common.JariOperationObjectType.TimeIntervalTableParam.getIndex());
		TimeIntervalTableNo = timeIntervalTableNo;
	}
	public CMD_Jari_TimeIntervalTableParam_get() {
		super("GetTimeIntervalTableParam", (byte) Jari2007_common.JariCommandType.InquireAnswer.getIndex(),
				(byte) Jari2007_common.JariOperationObjectType.TimeIntervalTableParam.getIndex());
	}
	
	public int TimeIntervalTableNo = 1;
	
	public JSONObject Parse_Jari2007(JSONObject param, String RspType) {
		try {
			if("ERR".equals(RspType)) {
				param.put("success", "");
			} else {
				param.put("success", "ok");
			}
		} catch (Exception e) {
			param.put("success", "");
			System.out.println("Parse_Jari2007 err : " + e.toString());
		}
		return param;
	}
	
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		if(param==null) return null;
		TimeIntervalTableNo = param.getIntValue("TimeIntervalTableNo");
		//ownSignalBaseInformationEntry rtn = (ownSignalBaseInformationEntry)wsClient.getCmdAnswer_5U(this, signalIP, 1, 5000);
		JSONObject rtnmap = wsClient.getCmdAnswer_Jari2007(this, signalIP, 4, 4000);
		return rtnmap;
	}
}
