package com.smp2.annuniatorService.toolsZX.Hisense;

import java.util.ArrayList;
import java.util.List;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_Hisense_Schedule_set extends RequestCmdOperationObject {
	public CMD_Hisense_Schedule_set() {
		super("SetSchedule");
	}
	public List<Schedule_param_entry> ScheduleTable = new ArrayList<Schedule_param_entry>();// 长度必须为16

	protected void setScheduleMonthObj(Schedule_param_month monthparam, JSONObject monthobj) {
		if(monthobj==null) return;
		if(monthparam==null) return;
		monthparam.Month_1 = monthobj.getIntValue("Month_1");
		monthparam.Month_2 = monthobj.getIntValue("Month_2");
		monthparam.Month_3 = monthobj.getIntValue("Month_3");
		monthparam.Month_4 = monthobj.getIntValue("Month_4");
		monthparam.Month_5 = monthobj.getIntValue("Month_5");
		monthparam.Month_6 = monthobj.getIntValue("Month_6");
		monthparam.Month_7 = monthobj.getIntValue("Month_7");
		monthparam.Month_8 = monthobj.getIntValue("Month_8");
		monthparam.Month_9 = monthobj.getIntValue("Month_9");
		monthparam.Month_10 = monthobj.getIntValue("Month_10");
		monthparam.Month_11 = monthobj.getIntValue("Month_11");
		monthparam.Month_12 = monthobj.getIntValue("Month_12");
	}
	protected void clearScheduleMonthObj(Schedule_param_month monthparam) {
		if(monthparam==null) return;
		monthparam.Month_1 = 0;
		monthparam.Month_2 = 0;
		monthparam.Month_3 = 0;
		monthparam.Month_4 = 0;
		monthparam.Month_5 = 0;
		monthparam.Month_6 = 0;
		monthparam.Month_7 = 0;
		monthparam.Month_8 = 0;
		monthparam.Month_9 = 0;
		monthparam.Month_10 = 0;
		monthparam.Month_11 = 0;
		monthparam.Month_12 = 0;
	}
	protected void setScheduleDayObj(Schedule_param_day dayparam, JSONObject dayobj) {
		if(dayobj==null) return;
		if(dayparam==null) return;
		dayparam.Day_1 = dayobj.getIntValue("Day_1"); dayparam.Day_2 = dayobj.getIntValue("Day_2"); dayparam.Day_3 = dayobj.getIntValue("Day_3");
		dayparam.Day_4 = dayobj.getIntValue("Day_4"); dayparam.Day_5 = dayobj.getIntValue("Day_5"); dayparam.Day_6 = dayobj.getIntValue("Day_6");
		dayparam.Day_7 = dayobj.getIntValue("Day_7"); dayparam.Day_8 = dayobj.getIntValue("Day_8"); dayparam.Day_9 = dayobj.getIntValue("Day_9");
		dayparam.Day_10 = dayobj.getIntValue("Day_10"); dayparam.Day_11 = dayobj.getIntValue("Day_11"); dayparam.Day_12 = dayobj.getIntValue("Day_12");
		dayparam.Day_13 = dayobj.getIntValue("Day_13"); dayparam.Day_14 = dayobj.getIntValue("Day_14"); dayparam.Day_15 = dayobj.getIntValue("Day_15");
		dayparam.Day_16 = dayobj.getIntValue("Day_16"); dayparam.Day_17 = dayobj.getIntValue("Day_17"); dayparam.Day_18 = dayobj.getIntValue("Day_18");
		dayparam.Day_19 = dayobj.getIntValue("Day_19"); dayparam.Day_20 = dayobj.getIntValue("Day_20"); dayparam.Day_21 = dayobj.getIntValue("Day_21");
		dayparam.Day_22 = dayobj.getIntValue("Day_22"); dayparam.Day_23 = dayobj.getIntValue("Day_23"); dayparam.Day_24 = dayobj.getIntValue("Day_24");
		dayparam.Day_25 = dayobj.getIntValue("Day_25"); dayparam.Day_26 = dayobj.getIntValue("Day_26"); dayparam.Day_27 = dayobj.getIntValue("Day_27");
		dayparam.Day_28 = dayobj.getIntValue("Day_28"); dayparam.Day_29 = dayobj.getIntValue("Day_29"); dayparam.Day_30 = dayobj.getIntValue("Day_30");
		dayparam.Day_31 = dayobj.getIntValue("Day_31"); 
	}
	protected void clearScheduleDayObj(Schedule_param_day dayparam) {
		if(dayparam==null) return;
		dayparam.Day_1 = 0; dayparam.Day_2 = 0; dayparam.Day_3 = 0;
		dayparam.Day_4 = 0; dayparam.Day_5 = 0; dayparam.Day_6 = 0;
		dayparam.Day_7 = 0; dayparam.Day_8 = 0; dayparam.Day_9 = 0;
		dayparam.Day_10 = 0; dayparam.Day_11 = 0; dayparam.Day_12 = 0;
		dayparam.Day_13 = 0; dayparam.Day_14 = 0; dayparam.Day_15 = 0;
		dayparam.Day_16 = 0; dayparam.Day_17 = 0; dayparam.Day_18 = 0;
		dayparam.Day_19 = 0; dayparam.Day_20 = 0; dayparam.Day_21 = 0;
		dayparam.Day_22 = 0; dayparam.Day_23 = 0; dayparam.Day_24 = 0;
		dayparam.Day_25 = 0; dayparam.Day_26 = 0; dayparam.Day_27 = 0;
		dayparam.Day_28 = 0; dayparam.Day_29 = 0; dayparam.Day_30 = 0;
		dayparam.Day_31 = 0; 
	}
	protected void setScheduleWeekObj(Schedule_param_week weekparam, JSONObject weekobj) {
		if(weekobj==null) return;
		if(weekparam==null) return;
		weekparam.Week_1 = weekobj.getIntValue("Week_1");
		weekparam.Week_2 = weekobj.getIntValue("Week_2");
		weekparam.Week_3 = weekobj.getIntValue("Week_3");
		weekparam.Week_4 = weekobj.getIntValue("Week_4");
		weekparam.Week_5 = weekobj.getIntValue("Week_5");
		weekparam.Week_6 = weekobj.getIntValue("Week_6");
		weekparam.Week_7 = weekobj.getIntValue("Week_7");
	}
	protected void clearScheduleWeekObj(Schedule_param_week weekparam) {
		if(weekparam==null) return;
		weekparam.Week_1 = 0;
		weekparam.Week_2 = 0;
		weekparam.Week_3 = 0;
		weekparam.Week_4 = 0;
		weekparam.Week_5 = 0;
		weekparam.Week_6 = 0;
		weekparam.Week_7 = 0;
	}
	protected void jsonobj2params(JSONObject param) {
		ScheduleTable.clear();
		JSONArray array = param.getJSONArray("rows");
		for(int i=0;i<array.size();i++) {
			JSONObject obj = array.getJSONObject(i);
			Schedule_param_entry item = new Schedule_param_entry();
			item.timeBaseScheduleNumber = obj.getIntValue("timeBaseScheduleNumber");
			item.timeBaseScheduleDayPlan = obj.getIntValue("timeBaseScheduleDayPlan");
			setScheduleMonthObj(item.timeBaseScheduleMonth, obj.getJSONObject("timeBaseScheduleMonth"));
			setScheduleDayObj(item.timeBaseScheduleDay, obj.getJSONObject("timeBaseScheduleDay"));
			setScheduleWeekObj(item.timeBaseScheduleWeek, obj.getJSONObject("timeBaseScheduleWeek"));
			ScheduleTable.add(item);
		}
	}
	
	public boolean initObj2params(JSONObject param) {
		if("ok".equals(param.getString("success"))==false) return false;
		ScheduleTable.clear();
		JSONArray array = param.getJSONArray("ScheduleTable");
		for(int i=0;i<array.size();i++) {
			JSONObject obj = array.getJSONObject(i);
			Schedule_param_entry item = new Schedule_param_entry();
			item.timeBaseScheduleNumber = obj.getIntValue("timeBaseScheduleNumber");
			item.timeBaseScheduleDayPlan = obj.getIntValue("timeBaseScheduleDayPlan");
			setScheduleMonthObj(item.timeBaseScheduleMonth, obj.getJSONObject("timeBaseScheduleMonth"));
			setScheduleDayObj(item.timeBaseScheduleDay, obj.getJSONObject("timeBaseScheduleDay"));
			setScheduleWeekObj(item.timeBaseScheduleWeek, obj.getJSONObject("timeBaseScheduleWeek"));
			ScheduleTable.add(item);
		}
		return true;
	}
	
	protected boolean clearJsonObj2params(JSONObject param) {
		if(ScheduleTable.size()>16) return false;
		int begin = param.getIntValue("ScheduleTableNoBegin");
		int end = param.getIntValue("ScheduleTableNoEnd");
		for(int i=0;i<ScheduleTable.size();i++) {
			if((i+1)<=begin && (i+1)>=end) {
				Schedule_param_entry item = new Schedule_param_entry();
				item.timeBaseScheduleNumber = i+1;
				item.timeBaseScheduleDayPlan = 0;
				clearScheduleMonthObj(item.timeBaseScheduleMonth);
				clearScheduleDayObj(item.timeBaseScheduleDay);
				clearScheduleWeekObj(item.timeBaseScheduleWeek);
				ScheduleTable.set(i, item);
			}
		}
		return true;
	}
	protected boolean updateJsonobj2params(JSONObject param) {
		//System.out.println("updateJsonobj2params = "+param.toJSONString());
		int tableid = param.getIntValue("timeBaseScheduleDayPlan");
		if(tableid==0) {
			return clearJsonObj2params(param);
		}
		int beAdd = param.getIntValue("add");
		if(tableid<1 || tableid>16) return false;
		if(ScheduleTable.size()>=16 && beAdd!=0) return false;
		Schedule_param_entry item = makeNewItem(param);
		if(beAdd==1) {
			item.timeBaseScheduleNumber = ScheduleTable.size()+1;
			ScheduleTable.add(item);
		}
		else ScheduleTable.set(tableid-1, item);
		return true;
	}
	protected Schedule_param_entry makeNewItem(JSONObject obj) {
		Schedule_param_entry item = new Schedule_param_entry();
		item.timeBaseScheduleNumber = obj.getIntValue("timeBaseScheduleNumber");
		item.timeBaseScheduleDayPlan = obj.getIntValue("timeBaseScheduleDayPlan");
		setScheduleMonthObj(item.timeBaseScheduleMonth, obj.getJSONObject("timeBaseScheduleMonth"));
		setScheduleDayObj(item.timeBaseScheduleDay, obj.getJSONObject("timeBaseScheduleDay"));
		setScheduleWeekObj(item.timeBaseScheduleWeek, obj.getJSONObject("timeBaseScheduleWeek"));
		return item;
	}
	
	public JSONObject updateData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		if(param==null) return null;
		if(updateJsonobj2params(param)==false) return null;
		JSONObject rtnmap = wsClient.getCmdAnswer_Hisense(this, signalIP, 0, 4000);
		return rtnmap;
	}
	
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		if(param==null) return null;
		jsonobj2params(param);
		JSONObject rtnmap = wsClient.getCmdAnswer_Hisense(this, signalIP, 0, 4000);
		return rtnmap;
	}
	
	public class Schedule_param_entry {
		public Schedule_param_entry() {
			timeBaseScheduleNumber = 0;
			timeBaseScheduleDayPlan = 0;
			timeBaseScheduleMonth = new Schedule_param_month();
			timeBaseScheduleDay = new Schedule_param_day();
			timeBaseScheduleWeek = new Schedule_param_week();
		}

		public int timeBaseScheduleNumber;// 1~16
		public int timeBaseScheduleDayPlan;// 0~16 --0表示该调度计划未设置
		public Schedule_param_month timeBaseScheduleMonth;
		public Schedule_param_day timeBaseScheduleDay;
		public Schedule_param_week timeBaseScheduleWeek;
	}

	public class Schedule_param_month {
		public Schedule_param_month() {
			Month_1 = 0;
			Month_2 = 0;
			Month_3 = 0;
			Month_4 = 0;
			Month_5 = 0;
			Month_6 = 0;
			Month_7 = 0;
			Month_8 = 0;
			Month_9 = 0;
			Month_10 = 0;
			Month_11 = 0;
			Month_12 = 0;
		}

		public int Month_1;// 0：未设置 1：设置
		public int Month_2;
		public int Month_3;
		public int Month_4;
		public int Month_5;
		public int Month_6;
		public int Month_7;
		public int Month_8;
		public int Month_9;
		public int Month_10;
		public int Month_11;
		public int Month_12;
	}

	public class Schedule_param_day {
		public Schedule_param_day() {
			Day_1 = 0;
			Day_2 = 0;
			Day_3 = 0;
			Day_4 = 0;
			Day_5 = 0;
			Day_6 = 0;
			Day_7 = 0;
			Day_8 = 0;
			Day_9 = 0;
			Day_10 = 0;
			Day_11 = 0;
			Day_12 = 0;
			Day_13 = 0;
			Day_14 = 0;
			Day_15 = 0;
			Day_16 = 0;
			Day_17 = 0;
			Day_18 = 0;
			Day_19 = 0;
			Day_20 = 0;
			Day_21 = 0;
			Day_22 = 0;
			Day_23 = 0;
			Day_24 = 0;
			Day_25 = 0;
			Day_26 = 0;
			Day_27 = 0;
			Day_28 = 0;
			Day_29 = 0;
			Day_30 = 0;
			Day_31 = 0;
		}

		public int Day_1;// 0：未设置 1：设置
		public int Day_2;
		public int Day_3;
		public int Day_4;
		public int Day_5;
		public int Day_6;
		public int Day_7;
		public int Day_8;
		public int Day_9;
		public int Day_10;
		public int Day_11;
		public int Day_12;
		public int Day_13;
		public int Day_14;
		public int Day_15;
		public int Day_16;
		public int Day_17;
		public int Day_18;
		public int Day_19;
		public int Day_20;
		public int Day_21;
		public int Day_22;
		public int Day_23;
		public int Day_24;
		public int Day_25;
		public int Day_26;
		public int Day_27;
		public int Day_28;
		public int Day_29;
		public int Day_30;
		public int Day_31;
	}

	public class Schedule_param_week {
		public Schedule_param_week() {
			Week_1 = 0;
			Week_2 = 0;
			Week_3 = 0;
			Week_4 = 0;
			Week_5 = 0;
			Week_6 = 0;
			Week_7 = 0;
		}

		public int Week_1;// 0：未设置 1：设置
		public int Week_2;
		public int Week_3;
		public int Week_4;
		public int Week_5;
		public int Week_6;
		public int Week_7;
	}
}
