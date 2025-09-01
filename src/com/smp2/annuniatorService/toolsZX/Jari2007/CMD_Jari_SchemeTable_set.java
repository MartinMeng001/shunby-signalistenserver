package com.smp2.annuniatorService.toolsZX.Jari2007;

import java.util.ArrayList;
import java.util.List;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_Jari_SchemeTable_set extends RequestCmdOperationObject {
	public CMD_Jari_SchemeTable_set() {
		super("SetSchemeTable", (byte) Jari2007_common.JariCommandType.SetUpAnswer.getIndex(),
				(byte) Jari2007_common.JariOperationObjectType.SchemeTable.getIndex());
	}
	
	public List<SchemeParam> SchemeTable = new ArrayList<SchemeParam>();//长度必须为32
	
	public class SchemeParam{
		public int PhaseDiff = 0;
		public int CoordinatePhase = 0;
		public int StageTableNo = 0;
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
		SchemeTable.clear();
		JSONArray array = param.getJSONArray("rows");
		if(array == null) return;
		for(int i=0;i<array.size();i++) {
			SchemeParam item = new SchemeParam();

			JSONObject obj = array.getJSONObject(i);
			item.PhaseDiff = obj.getIntValue("PhaseDiff");
			item.CoordinatePhase = obj.getIntValue("CoordinatePhase");
			item.StageTableNo = obj.getIntValue("StageTableNo");

			SchemeTable.add(item);
		}
	}
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		if(param==null)return null;
		jsonobj2params(param);
		JSONObject rtnmap = wsClient.getCmdAnswer_Jari2007(this, signalIP, 4, 8000);
		//JSONObject rtnmap = this.entry2JsonObj(rtn);
		return rtnmap;
	}
}
