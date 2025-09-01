package com.smp2.annuniatorService.toolsZX.Jari2007;

import java.util.ArrayList;
import java.util.List;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_Jari_LaneParamTable_set extends RequestCmdOperationObject {
	public CMD_Jari_LaneParamTable_set() {
		super("SetLaneParamTable", (byte) Jari2007_common.JariCommandType.SetUpAnswer.getIndex(),
				(byte) Jari2007_common.JariOperationObjectType.LaneParamTable.getIndex());
	}
	
	public List<LaneParam> LaneTable = new ArrayList<LaneParam>();//长度必须为24
	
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
	
	public class LaneParam{
		public LaneParam() {
			
		}
		public int LaneNo;//1~24
		public int PhaseNo;//1~24
		public String AutoFlashModeLightColor;//"YellowFlash"  "RedFlash"
		public String AutoFlashType;//"BeforeLightUp"  "AfterLightUp"
		public String LaneType;//"Vehicle"  "Pedestrian"
		public int Enabled;
		
		//以下设置有效
		public int LaneCurrentDetect;
		public int LaneVoltageDetect;
		public int RedGreenConflictDetect;
		public int DetectLastCount;//0~15
	}
	protected void jsonobj2params(JSONObject param) {
		LaneTable.clear();
		JSONArray array = param.getJSONArray("rows");
		if(array == null) return;
		for(int i=0;i<24;i++) {
			LaneParam item = new LaneParam();
			if(i>=array.size()) {
				LaneTable.add(item);
			}else {
				JSONObject obj = array.getJSONObject(i);
				item.LaneNo = obj.getIntValue("LaneNo");
				item.PhaseNo = obj.getIntValue("PhaseNo");
				item.AutoFlashModeLightColor = obj.getString("AutoFlashModeLightColor");
				item.AutoFlashType = obj.getString("AutoFlashType");
				item.Enabled = obj.getIntValue("enable");
				item.LaneCurrentDetect = obj.getIntValue("LaneCurrentDetect");
				item.LaneVoltageDetect = obj.getIntValue("LaneVoltageDetect");
				item.RedGreenConflictDetect = obj.getIntValue("RedGreenConflictDetect");
				item.DetectLastCount = obj.getIntValue("DetectLastCount");
				item.LaneType = obj.getString("LaneType");
				LaneTable.add(item);
			}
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
