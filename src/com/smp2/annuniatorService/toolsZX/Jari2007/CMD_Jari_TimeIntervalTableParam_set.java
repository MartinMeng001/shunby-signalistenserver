package com.smp2.annuniatorService.toolsZX.Jari2007;

import java.util.ArrayList;
import java.util.List;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_Jari_TimeIntervalTableParam_set extends RequestCmdOperationObject {
	public CMD_Jari_TimeIntervalTableParam_set() {
		super("SetTimeIntervalTableParam", (byte) Jari2007_common.JariCommandType.SetUpAnswer.getIndex(),
				(byte) Jari2007_common.JariOperationObjectType.TimeIntervalTableParam.getIndex());
	}
	
	public int TimeIntervalTableNo = 0;//1~16
	
	public List<TimeIntervalParam> TimeIntervalTable = new ArrayList<TimeIntervalParam>();//最大长度48
	
	public void AddTimeInterval(int schemeNo, String startTime, String controlMode) {
		TimeIntervalParam timeInterval = new TimeIntervalParam();
		timeInterval.SchemeNo = schemeNo;
		timeInterval.StartTime = startTime;
		timeInterval.ControlMode = controlMode;
		TimeIntervalTable.add(timeInterval);
	}
	
	public class TimeIntervalParam{
		public int SchemeNo = 0;//1~32
		public String StartTime = "";//eg. "06:08"  第一个时段必须为"00:00"
		public String ControlMode = "";//"AutoControl" "OffControl" "FlashControl" "AllRedControl" "SensingControl" "PedestrianCross" "SingleSelfAdaption" "BusPrior" "AreaControl" "LineCoordinate" "SelfAdaptionCoordinate"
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
		TimeIntervalTable.clear();
		TimeIntervalTableNo = param.getIntValue("TimeIntervalTableNo");
		JSONArray array = param.getJSONArray("rows");
		if(array == null) return;
		for(int i=0;i<array.size();i++) {
			if(i>=48)break;
			JSONObject obj = array.getJSONObject(i);
			AddTimeInterval(obj.getIntValue("SchemeNo"), obj.getString("StartTime"), obj.getString("ControlMode"));
		}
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
