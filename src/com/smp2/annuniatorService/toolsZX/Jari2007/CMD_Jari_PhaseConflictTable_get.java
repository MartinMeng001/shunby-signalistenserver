package com.smp2.annuniatorService.toolsZX.Jari2007;

import com.alibaba.fastjson.JSONObject;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_Jari_PhaseConflictTable_get extends RequestCmdOperationObject {
	public CMD_Jari_PhaseConflictTable_get() {
		super("GetPhaseConflictTable", (byte) Jari2007_common.JariCommandType.InquireAnswer.getIndex(),
				(byte) Jari2007_common.JariOperationObjectType.PhaseConflictTable.getIndex());
	}
	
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
		//ownSignalBaseInformationEntry rtn = (ownSignalBaseInformationEntry)wsClient.getCmdAnswer_5U(this, signalIP, 1, 5000);
		JSONObject rtnmap = wsClient.getCmdAnswer_Jari2007(this, signalIP, 4, 4000);
		return rtnmap;
	}
}
