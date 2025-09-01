package com.smp2.annuniatorService.toolsZX.Jari2007;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_Jari_PhaseParamTable_get extends RequestCmdOperationObject {
	public CMD_Jari_PhaseParamTable_get(int phaseNo) {
		super("GetPhaseParamTable", (byte) Jari2007_common.JariCommandType.InquireAnswer.getIndex(),
				(byte) Jari2007_common.JariOperationObjectType.PhaseParamTable.getIndex());
		PhaseNo = phaseNo;
	}
	public CMD_Jari_PhaseParamTable_get() {
		super("GetPhaseParamTable", (byte) Jari2007_common.JariCommandType.InquireAnswer.getIndex(),
				(byte) Jari2007_common.JariOperationObjectType.PhaseParamTable.getIndex());
	}
	
	public int PhaseNo = 1;
	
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
	protected JSONObject ReadAllPhases(String signalIP, WebSocketClientStart wsClient) throws Exception{
		JSONObject rtnmap = new JSONObject();
		JSONArray array = new JSONArray();
		for(int i=0;i<24;i++) {
			PhaseNo = i+1;
			JSONObject obj = wsClient.getCmdAnswer_Jari2007(this, signalIP, 4, 4000);
			array.add(obj.getJSONArray("PhaseTable").get(0));
		}
		rtnmap.put("rows", array);
		rtnmap.put("success", "ok");
		return rtnmap;
	}
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		if(param == null) return null;
		System.out.println("GetPhaseParamTable = "+param.toJSONString());
		PhaseNo = param.getIntValue("PhaseNo");
		JSONObject rtnmap = null;
		if(PhaseNo==0) {
			rtnmap = ReadAllPhases(signalIP, wsClient);
		}else {
			//ownSignalBaseInformationEntry rtn = (ownSignalBaseInformationEntry)wsClient.getCmdAnswer_5U(this, signalIP, 1, 5000);
			rtnmap = wsClient.getCmdAnswer_Jari2007(this, signalIP, 4, 4000);
		}
		return rtnmap;
	}
}
