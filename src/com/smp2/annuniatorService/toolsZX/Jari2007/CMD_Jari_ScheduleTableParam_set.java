package com.smp2.annuniatorService.toolsZX.Jari2007;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_Jari_ScheduleTableParam_set extends RequestCmdOperationObject {
	public CMD_Jari_ScheduleTableParam_set() {
		super("SetScheduleTableParam", (byte) Jari2007_common.JariCommandType.SetUpAnswer.getIndex(),
				(byte) Jari2007_common.JariOperationObjectType.ScheduleTableParam.getIndex());
	}
	
	public int ScheduleTableNo = 0;//1~32
	public int TimeIntervalTableNo = 0; //1-16
	public Schedule_Month Month = new Schedule_Month();
	public Schedule_Week Week = new Schedule_Week();
	public Schedule_Day Day = new Schedule_Day();
	
	public class Schedule_Month{
		public int Month_1 = 0;
		public int Month_2 = 0;
		public int Month_3 = 0;
		public int Month_4 = 0;
		public int Month_5 = 0;
		public int Month_6 = 0;
		public int Month_7 = 0;
		public int Month_8 = 0;
		public int Month_9 = 0;
		public int Month_10 = 0;
		public int Month_11 = 0;
		public int Month_12 = 0;
	}
	
	public class Schedule_Week{
		public int Week_1 = 0;//周一
		public int Week_2 = 0;//周二
		public int Week_3 = 0;//周三
		public int Week_4 = 0;//周四
		public int Week_5 = 0;//周五
		public int Week_6 = 0;//周六
		public int Week_7 = 0;//周日
	}
	
	public class Schedule_Day{
		public int Day_1 = 0;
		public int Day_2 = 0;
		public int Day_3 = 0;
		public int Day_4 = 0;
		public int Day_5 = 0;
		public int Day_6 = 0;
		public int Day_7 = 0;
		public int Day_8 = 0;
		public int Day_9 = 0;
		public int Day_10 = 0;
		public int Day_11 = 0;
		public int Day_12 = 0;
		public int Day_13 = 0;
		public int Day_14 = 0;
		public int Day_15 = 0;
		public int Day_16 = 0;
		public int Day_17 = 0;
		public int Day_18 = 0;
		public int Day_19 = 0;
		public int Day_20 = 0;
		public int Day_21 = 0;
		public int Day_22 = 0;
		public int Day_23 = 0;
		public int Day_24 = 0;
		public int Day_25 = 0;
		public int Day_26 = 0;
		public int Day_27 = 0;
		public int Day_28 = 0;
		public int Day_29 = 0;
		public int Day_30 = 0;
		public int Day_31 = 0;
		//public int Day_32 = 0;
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
			System.out.println("Parse_Jari2007 err : "+e.toString());
		}
		return param;
	}
	protected void defaultparams(int scheduleTableNo) {
		ScheduleTableNo = scheduleTableNo;
		TimeIntervalTableNo = 0;
		Month.Month_1 = 0;
		Month.Month_2 = 0;
		Month.Month_3 = 0;
		Month.Month_4 = 0;
		Month.Month_5 = 0;
		Month.Month_6 = 0;
		Month.Month_7 = 0;
		Month.Month_8 = 0;
		Month.Month_9 = 0;
		Month.Month_10 = 0;
		Month.Month_11 = 0;
		Month.Month_12 = 0;
		Week.Week_1 = 0;
		Week.Week_2 = 0;
		Week.Week_3 = 0;
		Week.Week_4 = 0;
		Week.Week_5 = 0;
		Week.Week_6 = 0;
		Week.Week_7 = 0;
		Day.Day_1 = 0;
		Day.Day_2 = 0;
		Day.Day_3 = 0;
		Day.Day_4 = 0;
		Day.Day_5 = 0;
		Day.Day_6 = 0;
		Day.Day_7 = 0;
		Day.Day_8 = 0;
		Day.Day_9 = 0;
		Day.Day_10 = 0;
		Day.Day_11 = 0;
		Day.Day_12 = 0;
		Day.Day_13 = 0;
		Day.Day_14 = 0;
		Day.Day_15 = 0;
		Day.Day_16 = 0;
		Day.Day_17 = 0;
		Day.Day_18 = 0;
		Day.Day_19 = 0;
		Day.Day_20 = 0;
		Day.Day_21 = 0;
		Day.Day_22 = 0;
		Day.Day_23 = 0;
		Day.Day_24 = 0;
		Day.Day_25 = 0;
		Day.Day_26 = 0;
		Day.Day_27 = 0;
		Day.Day_28 = 0;
		Day.Day_29 = 0;
		Day.Day_30 = 0;
		Day.Day_31 = 0;
	}
	protected void jsonobj2params(JSONObject param) {
		ScheduleTableNo = param.getIntValue("ScheduleTableNo");
		TimeIntervalTableNo = param.getIntValue("TimeIntervalTableNo");
		Month.Month_1 = param.getJSONObject("Month").getIntValue("Month_1");
		Month.Month_2 = param.getJSONObject("Month").getIntValue("Month_2");
		Month.Month_3 = param.getJSONObject("Month").getIntValue("Month_3");
		Month.Month_4 = param.getJSONObject("Month").getIntValue("Month_4");
		Month.Month_5 = param.getJSONObject("Month").getIntValue("Month_5");
		Month.Month_6 = param.getJSONObject("Month").getIntValue("Month_6");
		Month.Month_7 = param.getJSONObject("Month").getIntValue("Month_7");
		Month.Month_8 = param.getJSONObject("Month").getIntValue("Month_8");
		Month.Month_9 = param.getJSONObject("Month").getIntValue("Month_9");
		Month.Month_10 = param.getJSONObject("Month").getIntValue("Month_10");
		Month.Month_11 = param.getJSONObject("Month").getIntValue("Month_11");
		Month.Month_12 = param.getJSONObject("Month").getIntValue("Month_12");
		Week.Week_1 = param.getJSONObject("Week").getIntValue("Week_1");
		Week.Week_2 = param.getJSONObject("Week").getIntValue("Week_2");
		Week.Week_3 = param.getJSONObject("Week").getIntValue("Week_3");
		Week.Week_4 = param.getJSONObject("Week").getIntValue("Week_4");
		Week.Week_5 = param.getJSONObject("Week").getIntValue("Week_5");
		Week.Week_6 = param.getJSONObject("Week").getIntValue("Week_6");
		Week.Week_7 = param.getJSONObject("Week").getIntValue("Week_7");
		Day.Day_1 = param.getJSONObject("Day").getIntValue("Day_1");
		Day.Day_2 = param.getJSONObject("Day").getIntValue("Day_2");
		Day.Day_3 = param.getJSONObject("Day").getIntValue("Day_3");
		Day.Day_4 = param.getJSONObject("Day").getIntValue("Day_4");
		Day.Day_5 = param.getJSONObject("Day").getIntValue("Day_5");
		Day.Day_6 = param.getJSONObject("Day").getIntValue("Day_6");
		Day.Day_7 = param.getJSONObject("Day").getIntValue("Day_7");
		Day.Day_8 = param.getJSONObject("Day").getIntValue("Day_8");
		Day.Day_9 = param.getJSONObject("Day").getIntValue("Day_9");
		Day.Day_10 = param.getJSONObject("Day").getIntValue("Day_10");
		Day.Day_11 = param.getJSONObject("Day").getIntValue("Day_11");
		Day.Day_12 = param.getJSONObject("Day").getIntValue("Day_12");
		Day.Day_13 = param.getJSONObject("Day").getIntValue("Day_13");
		Day.Day_14 = param.getJSONObject("Day").getIntValue("Day_14");
		Day.Day_15 = param.getJSONObject("Day").getIntValue("Day_15");
		Day.Day_16 = param.getJSONObject("Day").getIntValue("Day_16");
		Day.Day_17 = param.getJSONObject("Day").getIntValue("Day_17");
		Day.Day_18 = param.getJSONObject("Day").getIntValue("Day_18");
		Day.Day_19 = param.getJSONObject("Day").getIntValue("Day_19");
		Day.Day_20 = param.getJSONObject("Day").getIntValue("Day_20");
		Day.Day_21 = param.getJSONObject("Day").getIntValue("Day_21");
		Day.Day_22 = param.getJSONObject("Day").getIntValue("Day_22");
		Day.Day_23 = param.getJSONObject("Day").getIntValue("Day_23");
		Day.Day_24 = param.getJSONObject("Day").getIntValue("Day_24");
		Day.Day_25 = param.getJSONObject("Day").getIntValue("Day_25");
		Day.Day_26 = param.getJSONObject("Day").getIntValue("Day_26");
		Day.Day_27 = param.getJSONObject("Day").getIntValue("Day_27");
		Day.Day_28 = param.getJSONObject("Day").getIntValue("Day_28");
		Day.Day_29 = param.getJSONObject("Day").getIntValue("Day_29");
		Day.Day_30 = param.getJSONObject("Day").getIntValue("Day_30");
		Day.Day_31 = param.getJSONObject("Day").getIntValue("Day_31");	
	}
	public JSONObject clearData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		if(param==null) return null;
		int beginTableNo = param.getIntValue("ScheduleTableNoBegin");
		int endTableNo = param.getIntValue("ScheduleTableNoEnd");
		if(beginTableNo==0 || endTableNo==0) return null;
		if(beginTableNo>endTableNo) return null;
		JSONArray resultArray = new JSONArray();
		boolean resultOK = false;
		for(int i=beginTableNo; i<endTableNo;i++) {
			defaultparams(i);
			JSONObject rtnmap = wsClient.getCmdAnswer_Jari2007(this, signalIP, 4, 5000);
			resultArray.add(rtnmap);
			if(resultOK==false) {
				if("ok".equals(rtnmap.getString("success")))resultOK=true;
			}
		}
		JSONObject resultmap = new JSONObject();
		if(resultOK)resultmap.put("success", "ok");
		else resultmap.put("success", "");
		resultmap.put("resultArray", resultArray);
		return resultmap;
	}
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		jsonobj2params(param);
		JSONObject rtnmap = wsClient.getCmdAnswer_Jari2007(this, signalIP, 4, 5000);
		//JSONObject rtnmap = this.entry2JsonObj(rtn);
		return rtnmap;
	}
}
