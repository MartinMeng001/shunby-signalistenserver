package com.smp2.annuniatorService.toolsZX._5U;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.smp.sysSet.domain.Signaldayplan;
import com.smp.sysSet.serviceImpl.BasHolidayService;
import com.smp.sysSet.serviceImpl.SignalHolidayscheduleService;
import com.smp.sysSet.serviceImpl.SignaldayplanService;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;
import com.smp.sysSet.domain.Signaldayschedule;
import communicate.ownCommand.ownCommandBase;
import communicate.ownCommand.ownTimeIntervalScheduleEntry;
import communicate.ownCommand.ownTimeIntervalScheduleEntry.ownScheduleType;

public class CMD_5U_014_TimeIntervalSchedule_get extends RequestCmdOperationObject {
	public CMD_5U_014_TimeIntervalSchedule_get(int scheduleNo, ownScheduleType scheduleType) {
		super("GetTimeIntervalSchedule", (byte) ownCommandBase.ownCommandType.InquireSucceedAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.TimeIntervalSchedule.getIndex());
		ScheduleNo = scheduleNo;
		ScheduleType = scheduleType == ownScheduleType.Holiday ? 0 : 1;
	}
	public CMD_5U_014_TimeIntervalSchedule_get() {
		super("GetTimeIntervalSchedule", (byte) ownCommandBase.ownCommandType.InquireSucceedAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.TimeIntervalSchedule.getIndex());
	}

	public int ScheduleNo;// =0 表示查询所有
	public int ScheduleType;// 0 表示节假日 1 表示临时
	
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		if(param==null) return null;
		int sigid = param.getIntValue("SIGID");
		jsonObj2params(param);
		//ownTimeIntervalScheduleEntry rtn = (ownTimeIntervalScheduleEntry)wsClient.getCmdAnswer_5U(this, signalIP, 1, 5000);
		JSONObject rtnmap = wsClient.getCmdAnswer1_5U(this, signalIP, 1, CMD5U_SingletonSetting.getTimeoutMs());//this.entry2JsonObj(rtn, sigid);
		return rtnmap;
	}
	public void jsonObj2params(JSONObject param) throws Exception {
    	this.ScheduleNo = param.getIntValue("ScheduleNo");
    	this.ScheduleType = param.getIntValue("ScheduleType");
	}
	public JSONObject entry2JsonObj(ownTimeIntervalScheduleEntry rtn, int sigid) throws Exception{
		Map<String, Object> rtnmap = new HashMap<>();
		ArrayList<Object> al = new ArrayList<Object>();
		List<Signaldayschedule> signaldayschedules = new SignalHolidayscheduleService().FindBySingalId(Integer.valueOf(sigid), true);
		List<Signaldayplan> signaldayplans = new SignaldayplanService().FindBySingalId(Integer.valueOf(sigid));
		BasHolidayService holidayService = new BasHolidayService();
		int existed=0;
		   if (rtn.getSucceed()) {
			   for (int i = 0; i < rtn.ScheduleCount(); i++) {
				   ownTimeIntervalScheduleEntry.ownTimeIntervalSchedule model = (ownTimeIntervalScheduleEntry.ownTimeIntervalSchedule)rtn.Schedules.get(i);
				  // if (1 == ((Signaldayplan)signaldayplans.get(j)).getWritecode().intValue()) 
				   Signaldayplan signaldayplan = new Signaldayplan();
				   existed=0;
				   for (int j = 0; j < signaldayplans.size(); j++)
				   {
					   if (model.DailyPlanNo == ((Signaldayplan)signaldayplans.get(j)).getSchemeno().intValue()) {
					   //if ((i+8) == ((Signaldayplan)signaldayplans.get(j)).getWritecode().intValue()) {
						   //System.out.println("model.DailyPlanNo:"+model.DailyPlanNo);
						   existed=1;
						   signaldayplan = (Signaldayplan)signaldayplans.get(j);
						   break;
					   }
				   }
				   if(i >= signaldayschedules.size())continue;
		           ((Signaldayschedule)signaldayschedules.get(i)).setAvailable("1");
		           ((Signaldayschedule)signaldayschedules.get(i)).setSchemeno(Integer.valueOf(model.ScheduleNo));
		           ((Signaldayschedule)signaldayschedules.get(i)).setDay(Integer.valueOf(model.StartDay));
		           ((Signaldayschedule)signaldayschedules.get(i)).setMonth(Integer.valueOf(model.StartMonth));
		           ((Signaldayschedule)signaldayschedules.get(i)).setYear(Integer.valueOf(model.StartYear));
		           ((Signaldayschedule)signaldayschedules.get(i)).setTomonth(Integer.valueOf(model.EndMonth));
		           ((Signaldayschedule)signaldayschedules.get(i)).setToday(Integer.valueOf(model.EndDay));
		           ((Signaldayschedule)signaldayschedules.get(i)).setToyear(Integer.valueOf(model.EndYear));
		           ((Signaldayschedule)signaldayschedules.get(i)).setSourcetype(String.valueOf(model.DailyPlanNo));

		           if(existed==0)
		           {
		        	   ((Signaldayschedule)signaldayschedules.get(i)).setAvailable("0");
		        	   ((Signaldayschedule)signaldayschedules.get(i)).setSignaldayplan(null);
		           }
		           else 
		           {
			           signaldayplan.setSchemeno(Integer.valueOf(model.ScheduleNo));
			           signaldayplan.setWritecode(Integer.valueOf(i + 8));
		        	   ((Signaldayschedule)signaldayschedules.get(i)).setSignaldayplan(signaldayplan);
		           }
				   Map<String, Object> m = new HashMap<String, Object>();
				   m.put("scheduleid", model.ScheduleNo);
				   m.put("dayplan", model.DailyPlanNo);
				   m.put("Syear", model.StartYear);m.put("Smonth", model.StartMonth);m.put("SDay", model.StartDay);
				   m.put("Eyear", model.EndYear);m.put("Emonth", model.EndMonth);m.put("EDay", model.EndDay);
				   String holidayname = holidayService.FindHolidayName(model.StartYear, model.StartMonth, model.StartDay, model.EndYear, model.EndMonth, model.EndDay);
				   if(holidayname==null) m.put("HolidayName", "未知");
				   else m.put("HolidayName", holidayname);
				   al.add(m);
			   }
	 
			   for (int i = rtn.ScheduleCount(); i < signaldayschedules.size(); i++) {
				   ((Signaldayschedule)signaldayschedules.get(i)).setSignaldayplan(null);
				   ((Signaldayschedule)signaldayschedules.get(i)).setAvailable("0");
				   ((Signaldayschedule)signaldayschedules.get(i)).setDay(null);
				   ((Signaldayschedule)signaldayschedules.get(i)).setMonth(null);
				   ((Signaldayschedule)signaldayschedules.get(i)).setTomonth(null);
				   ((Signaldayschedule)signaldayschedules.get(i)).setToday(null);
				   ((Signaldayschedule)signaldayschedules.get(i)).setSchemeno(Integer.valueOf(0));
			   }
			   new SignalHolidayscheduleService().Update(signaldayschedules);
			   rtnmap.put("success", "ok");
		       rtnmap.put("total", Integer.valueOf(al.size()));
		       rtnmap.put("rows", al);
	     }
	     else {
	       rtnmap.put("success", "");
	     }
	 
        return JSONObject.parseObject(JSON.toJSONString(rtnmap));
	}
	public ownTimeIntervalScheduleEntry Parse_get(JSONObject param) throws Exception {
		byte[] deviceResultBuffer = new byte[] { 4, OperationObject, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 };
		ownTimeIntervalScheduleEntry ret = new ownTimeIntervalScheduleEntry(deviceResultBuffer);
		if (param != null && param.getJSONArray("Bytes") != null) {
			byte[] tmp = GetResultData(param.getJSONArray("Bytes"));
			ret = new ownTimeIntervalScheduleEntry(tmp);
			if (ret.getSucceed()) {
				int i = 3;
				int count = ret.getScheduleCount();
				while (i < tmp.length && count>0) {
					count--;
					ownTimeIntervalScheduleEntry.ownTimeIntervalSchedule p = ret.NewTimeIntervalSchedule();

					p.ScheduleNo = (tmp[i] & 0xFF);
					p.StartYear = byteArrayToInt(
							new byte[] { (byte) (tmp[(i + 1)] & 0xFF), (byte) (tmp[(i + 2)] & 0xFF) });
					p.StartMonth = (tmp[(i + 3)] & 0xFF);
					p.StartDay = (tmp[(i + 4)] & 0xFF);
					p.EndYear = byteArrayToInt(
							new byte[] { (byte) (tmp[(i + 5)] & 0xFF), (byte) (tmp[(i + 6)] & 0xFF) });
					p.EndMonth = (tmp[(i + 7)] & 0xFF);
					p.EndDay = (tmp[(i + 8)] & 0xFF);
					p.DailyPlanNo = (tmp[(i + 9)] & 0xFF);

					ret.Schedules.add(p);
					i += 10;
				}
			}

			return ret;
		}
		return ret;
	}
	public JSONObject Parse_get1(JSONObject param) throws Exception {
		JSONObject ret = new JSONObject();
		if(param==null) {
			ret.put("success", "");
			return ret;
		}
		ret.put("success", "ok");
		ret.put("total", param.getJSONArray("Schedules").size());
		ret.put("rows", param.getJSONArray("Schedules"));
		ret.put("ScheduleType", param.getInteger("ScheduleType"));
		return ret;
	}
}
