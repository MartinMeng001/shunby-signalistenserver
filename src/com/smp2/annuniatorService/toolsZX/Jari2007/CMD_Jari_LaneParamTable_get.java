package com.smp2.annuniatorService.toolsZX.Jari2007;

import java.util.ArrayList;
import java.util.List;

import com.alibaba.fastjson.JSONObject;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_Jari_LaneParamTable_get extends RequestCmdOperationObject {
	public CMD_Jari_LaneParamTable_get() {
		super("GetLaneParamTable", (byte) Jari2007_common.JariCommandType.InquireAnswer.getIndex(),
				(byte) Jari2007_common.JariOperationObjectType.LaneParamTable.getIndex());
	}

	public JSONObject Parse_Jari2007(JSONObject param, String RspType) {
		try {
			/*
			 * System.out.println(param.toJSONString()); LaneParamTable_Jari2007 obj = new
			 * LaneParamTable_Jari2007(); if ("ERR".equals(RspType)) {
			 * obj.setSuccess(false); if (param.containsKey("ErrorInfo"))
			 * obj.setErrInfo(param.get("ErrorInfo").toString()); } else { if
			 * (param.containsKey("LaneTable")) { for (int i = 0; i <
			 * param.getJSONArray("LaneTable").size(); i++) { JSONObject lane =
			 * param.getJSONArray("LaneTable").getJSONObject(i); LaneParam item = new
			 * LaneParam();
			 * 
			 * item.LaneNo = lane.getIntValue("LaneNo"); item.PhaseNo =
			 * lane.getIntValue("PhaseNo"); item.AutoFlashModeLightColor =
			 * lane.getString("AutoFlashModeLightColor"); item.AutoFlashType =
			 * lane.getString("AutoFlashType"); item.LaneType = lane.getString("LaneType");
			 * item.Enabled = lane.getIntValue("Enabled") == 1 ? true : false;
			 * item.LaneCurrentDetect = lane.getIntValue("LaneCurrentDetect") == 1 ? true :
			 * false; item.LaneVoltageDetect = lane.getIntValue("LaneVoltageDetect") == 1 ?
			 * true : false; item.RedGreenConflictDetect =
			 * lane.getIntValue("RedGreenConflictDetect") == 1 ? true : false;
			 * item.DetectLastCount = lane.getIntValue("DetectLastCount");
			 * 
			 * obj.LaneParamTable.add(item); } } } return obj;
			 */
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

	public class LaneParamTable_Jari2007 extends Jari2007_JsonBase {
		public List<LaneParam> LaneParamTable = new ArrayList<LaneParam>();
	}

	public class LaneParam{
		public LaneParam() {
			
		}
		public int LaneNo;
		public int PhaseNo;
		public String AutoFlashModeLightColor;
		public String AutoFlashType;
		public String LaneType;
		public boolean Enabled;
		public boolean LaneCurrentDetect;
		public boolean LaneVoltageDetect;
		public boolean RedGreenConflictDetect;
		public int DetectLastCount;
	}
	
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		//ownSignalBaseInformationEntry rtn = (ownSignalBaseInformationEntry)wsClient.getCmdAnswer_5U(this, signalIP, 1, 5000);
		JSONObject rtnmap = wsClient.getCmdAnswer_Jari2007(this, signalIP, 4, 4000);
		return rtnmap;
	}
}
