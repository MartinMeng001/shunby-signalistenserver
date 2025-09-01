package com.smp2.annuniatorService.toolsZX.Jari2007;

import java.util.ArrayList;
import java.util.List;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_Jari_PhaseConflictTable_set extends RequestCmdOperationObject {
	public CMD_Jari_PhaseConflictTable_set() {
		super("SetPhaseConflictTable", (byte) Jari2007_common.JariCommandType.SetUpAnswer.getIndex(),
				(byte) Jari2007_common.JariOperationObjectType.PhaseConflictTable.getIndex());
	}
	
	public List<String> PhaseConflict = new ArrayList<String>();
	
	public void SetConflictPhase(int phaseNo1, int phaseNo2) {
		String cft = String.format("%d-%d", phaseNo1, phaseNo2);
		PhaseConflict.add(cft);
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
	
	protected void jsonobj2params(JSONObject param) {
		PhaseConflict.clear();
		JSONArray array = param.getJSONArray("rows");
		if(array == null) return;
		for(int i=0;i<array.size();i++) {
			JSONObject obj = array.getJSONObject(i);
			int a = obj.getIntValue("PhaseA");
			int b = obj.getIntValue("PhaseB");
			SetConflictPhase(a, b);
		}
	}
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		jsonobj2params(param);
		JSONObject rtnmap = wsClient.getCmdAnswer_Jari2007(this, signalIP, 4, 5000);
		//JSONObject rtnmap = this.entry2JsonObj(rtn);
		return rtnmap;
	}
}
