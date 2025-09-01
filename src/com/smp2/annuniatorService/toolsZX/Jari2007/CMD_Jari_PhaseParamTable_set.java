package com.smp2.annuniatorService.toolsZX.Jari2007;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_Jari_PhaseParamTable_set extends RequestCmdOperationObject {
	public CMD_Jari_PhaseParamTable_set() {
		super("SetPhaseParamTable", (byte) Jari2007_common.JariCommandType.SetUpAnswer.getIndex(),
				(byte) Jari2007_common.JariOperationObjectType.PhaseParamTable.getIndex());
	}
	
	public int PhaseNo = 0;//1~24
	public int PedestrianGreenSeconds = 0;
	public int PedestrianClearTime = 0;
	public int GreenTimeMin = 0;
	public int GreenProlongTime = 0;
	public int GreenTimeMax1 = 0;
	public int GreenTimeMax2 = 0;
	public int GreenTimeFix = 0;
	public int GreenFlashTime = 0;
	public String PhaseType = "";//"FixPhase" "PendingPhase" "FlexiblePhase" "CriticalPhase" "FollowingPhase"
	public String PhaseProperty = "";//"Pedestrian" "Bicycle" "Vehicle"
	public int Enabled = 0;
	public String PedestrianCrossType = "";//"Cross" "Section"
	public String Direction = "";//"East" "West" "South" "North" "Other"
	public String Lane = "";//"Left" "Straight" "Right" "Pedestrian1" "Pedestrian2"
	
	public JSONObject Parse_Jari2007(JSONObject param, String RspType) {
		try {
			if("ERR".equals(RspType)) {
				param.put("success", "");
			} else {
				param.put("success", "ok");
			}
		} catch (Exception e) {
			param.put("success", "");
			System.out.println("Parse_Jari2007 err : "+e.toString());
		}
		return param;
	}
	
	protected void jsonobj2params(JSONObject param) {
		PhaseNo = param.getIntValue("PhaseNo");
		PedestrianGreenSeconds = param.getIntValue("PedestrianGreenSeconds");
		PedestrianClearTime = param.getIntValue("PedestrianClearTime");
		GreenTimeMin = param.getIntValue("GreenTimeMin");
		GreenProlongTime = param.getIntValue("GreenProlongTime");
		GreenTimeMax1 = param.getIntValue("GreenTimeMax1");
		GreenTimeMax2 = param.getIntValue("GreenTimeMax2");
		GreenTimeFix = param.getIntValue("GreenTimeFix");
		GreenFlashTime = param.getIntValue("GreenFlashTime");
		
		PhaseType = param.getString("PhaseType");
		PhaseProperty = param.getString("PhaseProperty");
		Enabled = param.getIntValue("Enabled");
		PedestrianCrossType = param.getString("PedestrianCrossType");
		Direction = param.getString("Direction");
		Lane = param.getString("Lane");
	}
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		if(param==null) return null;
		JSONObject rtnmap = null;
		if(param.containsKey("rows")) {
			JSONArray array = param.getJSONArray("rows");
			JSONArray retarray = new JSONArray();
			boolean retOK=false;
			for(int i=0;i<array.size();i++) {
				JSONObject item = array.getJSONObject(i);
				jsonobj2params(item);
				JSONObject rtnitem = wsClient.getCmdAnswer_Jari2007(this, signalIP, 4, 5000);
				if(retOK==false) {
					if("ok".equals(rtnitem.getString("success"))) retOK=true;
				}
				retarray.add(rtnitem);
			}
			rtnmap = new JSONObject();
			if(retOK) rtnmap.put("success", "ok");
			else rtnmap.put("success", "");
			rtnmap.put("rows", retarray);
		}else {
			jsonobj2params(param);
			rtnmap = wsClient.getCmdAnswer_Jari2007(this, signalIP, 4, 5000);
		}
		//JSONObject rtnmap = this.entry2JsonObj(rtn);
		return rtnmap;
	}
}
