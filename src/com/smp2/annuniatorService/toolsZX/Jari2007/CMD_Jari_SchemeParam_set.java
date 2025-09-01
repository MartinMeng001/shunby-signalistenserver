package com.smp2.annuniatorService.toolsZX.Jari2007;

import com.alibaba.fastjson.JSONObject;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_Jari_SchemeParam_set extends RequestCmdOperationObject {
	public CMD_Jari_SchemeParam_set() {
		super("SetSchemeParam", (byte) Jari2007_common.JariCommandType.SetUpAnswer.getIndex(),
				(byte) Jari2007_common.JariOperationObjectType.SchemeTable.getIndex());
	}
	
	public int SchemeNo = 0;
	public int PhaseDiff = 0;
	public int CoordinatePhase = 0;
	public int StageTableNo = 0;
	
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
		SchemeNo = param.getIntValue("SchemeNo");
		PhaseDiff = param.getIntValue("PhaseDiff");
		CoordinatePhase = param.getIntValue("CoordinatePhase");
		StageTableNo = param.getIntValue("StageTableNo");
	}
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		if(param==null) return null;
		jsonobj2params(param);
		JSONObject rtnmap = wsClient.getCmdAnswer_Jari2007(this, signalIP, 4, 5000);
		//JSONObject rtnmap = this.entry2JsonObj(rtn);
		return rtnmap;
	}
}
