package com.smp2.annuniatorService.toolsZX._5U;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.smp.sysSet.domain.Signaldayplan;
import com.smp.sysSet.serviceImpl.SignalWeekscheduleService;
import com.smp.sysSet.serviceImpl.SignaldayplanService;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

import communicate.ownCommand.ownCommandBase;
import communicate.ownCommand.ownDailySchedule;
import communicate.ownCommand.ownDailyScheduleForWeeklyEntry;
import com.smp.sysSet.domain.Signaldayschedule;

public class CMD_5U_013_DailyScheduleForWeekly_get extends RequestCmdOperationObject {
	public CMD_5U_013_DailyScheduleForWeekly_get(int scheduleNo) {
		super("GetDailyScheduleForWeekly", (byte) ownCommandBase.ownCommandType.InquireSucceedAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.DailyScheduleForWeekly.getIndex());
		ScheduleNo = scheduleNo;
	}
	public CMD_5U_013_DailyScheduleForWeekly_get() {
		super("GetDailyScheduleForWeekly", (byte) ownCommandBase.ownCommandType.InquireSucceedAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.DailyScheduleForWeekly.getIndex());
	}

	public int ScheduleNo;// =0 表示查询所有

	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		if(param==null)return null;
		ScheduleNo = param.getIntValue("ScheduleNo");
		int sigid = param.getIntValue("SIGID");
		int disDB = 0;
		try {
			disDB = param.getIntValue("DisDB");
		}catch(Exception e) {
			e.printStackTrace();
		}
		if(disDB==0) {
			ownDailyScheduleForWeeklyEntry rtn = (ownDailyScheduleForWeeklyEntry)wsClient.getCmdAnswer_5U(this, signalIP, 1, 5000);
			if(rtn==null) return null;
			JSONObject rtnmap = this.entry2JsonObj(rtn, sigid);
			return rtnmap;
		}else {
			return wsClient.getCmdAnswer1_5U(this, signalIP, 1, CMD5U_SingletonSetting.getTimeoutMs());
		}
	}
	
	public JSONObject entry2JsonObj(ownDailyScheduleForWeeklyEntry rtn, int sigid) throws Exception {
		List signaldayschedules = new SignalWeekscheduleService().FindBySingalId(Integer.valueOf(sigid));
		Map<String, Object> rtnmap = new HashMap<>();
		ArrayList<Object> al = new ArrayList<Object>();
		int found = 1, MonOk = 0, TueOk = 0, WedOk = 0, ThuOk = 0, FriOk = 0, SatOk = 0, SunOk = 0;
		if (rtn.getSucceed()) {
			List signaldayplans = new SignaldayplanService().FindBySingalId(Integer.valueOf(sigid));
			for (int i = 0; i < rtn.ScheduleCount; i++) {
				ownDailySchedule model = (ownDailySchedule) rtn.Schedules.get(i);
				int i2 = 0;			
				if (model.WeekdayOk()) {
					if(i2>=signaldayschedules.size()) continue;
					if (model.MondayOk()) {		
						((Signaldayschedule) signaldayschedules.get(i2)).setAvailable("1");
						((Signaldayschedule) signaldayschedules.get(i2)).setSchemeno(Integer.valueOf(i + 1));
						((Signaldayschedule) signaldayschedules.get(i2))
								.setSourcetype(String.valueOf(model.DailyPlanNo));
						Signaldayplan signaldayplan = new Signaldayplan();
						found = 0;
						for (int j = 0; j < signaldayplans.size(); j++) {
							if (1 == ((Signaldayplan) signaldayplans.get(j)).getWritecode().intValue())
							// if (1 == ((Signaldayplan)signaldayplans.get(j)).getSchemeno().intValue())
							{
								signaldayplan = (Signaldayplan) signaldayplans.get(j);
								found = 1;
								break;
							}
						}
						// if(found==0)signaldayplan.setDayplanid(null);
						signaldayplan.setSchemeno(model.DailyPlanNo);// signaldayplan.setSchemeno(model.ScheduleNo);
						signaldayplan.setWritecode(1);
						if (found == 0 && MonOk == 0) {
							System.out.println("found Monday Invalid");
							((Signaldayschedule) signaldayschedules.get(i2)).setAvailable("0");
							((Signaldayschedule) signaldayschedules.get(i2)).setSignaldayplan(null);
						} else {
							((Signaldayschedule) signaldayschedules.get(i2)).setSignaldayplan(signaldayplan);
							((Signaldayschedule) signaldayschedules.get(i2)).setAvailable("1");
							MonOk = 1;
						}
						Map<String, Object> m = new HashMap<String, Object>();
						m.put("scheduleid", model.ScheduleNo);
						m.put("dayplan", model.DailyPlanNo);
						m.put("dayweek", 1);
						al.add(m);
					} else {
						if (MonOk == 0) {
							((Signaldayschedule) signaldayschedules.get(i2)).setAvailable("0");
							((Signaldayschedule) signaldayschedules.get(i2)).setSignaldayplan(null);
						}
					}
					i2++;
					if(i2>=signaldayschedules.size()) continue;
					if (model.TuesdayOk()) {
						((Signaldayschedule) signaldayschedules.get(i2)).setAvailable("1");
						((Signaldayschedule) signaldayschedules.get(i2)).setSchemeno(Integer.valueOf(i + 1));
						((Signaldayschedule) signaldayschedules.get(i2))
								.setSourcetype(String.valueOf(model.DailyPlanNo));
						Signaldayplan signaldayplan = new Signaldayplan();
						// if(found==0)((Signaldayschedule)signaldayschedules.get(i2)).setSignaldayplan(null);
						// else
						{
							found = 0;
							for (int j = 0; j < signaldayplans.size(); j++) {
								if (2 == ((Signaldayplan) signaldayplans.get(j)).getWritecode().intValue())
								// if (2 == ((Signaldayplan)signaldayplans.get(j)).getSchemeno().intValue())
								{
									signaldayplan = (Signaldayplan) signaldayplans.get(j);
									found = 1;
									break;
								}
							}
							// if(found==0)signaldayplan.setDayplanid(null);
							signaldayplan.setSchemeno(model.DailyPlanNo);// signaldayplan.setSchemeno(model.ScheduleNo);
							signaldayplan.setWritecode(2);
							if (found == 0 && TueOk == 0) {
								((Signaldayschedule) signaldayschedules.get(i2)).setAvailable("0");
								((Signaldayschedule) signaldayschedules.get(i2)).setSignaldayplan(null);
							} else {
								((Signaldayschedule) signaldayschedules.get(i2)).setSignaldayplan(signaldayplan);
								TueOk = 1;
							}
						}
						Map<String, Object> m = new HashMap<String, Object>();
						m.put("scheduleid", model.ScheduleNo);
						m.put("dayplan", model.DailyPlanNo);
						m.put("dayweek", 2);
						al.add(m);
					} else {
						if (TueOk == 0) {
							((Signaldayschedule) signaldayschedules.get(i2)).setAvailable("0");
							((Signaldayschedule) signaldayschedules.get(i2)).setSignaldayplan(null);
						}
					}
					i2++;if(i2>=signaldayschedules.size()) continue;
					if (model.WednesdayOk()) {
						((Signaldayschedule) signaldayschedules.get(i2)).setAvailable("1");
						((Signaldayschedule) signaldayschedules.get(i2)).setSchemeno(Integer.valueOf(i + 1));
						((Signaldayschedule) signaldayschedules.get(i2))
								.setSourcetype(String.valueOf(model.DailyPlanNo));
						Signaldayplan signaldayplan = new Signaldayplan();
						// if(found==0)((Signaldayschedule)signaldayschedules.get(i2)).setSignaldayplan(null);
						// else
						{
							found = 0;
							for (int j = 0; j < signaldayplans.size(); j++) {
								if (3 == ((Signaldayplan) signaldayplans.get(j)).getWritecode().intValue())
								// if (model.DailyPlanNo ==
								// ((Signaldayplan)signaldayplans.get(j)).getSchemeno().intValue())
								{
									signaldayplan = (Signaldayplan) signaldayplans.get(j);
									found = 1;
									break;
								}
							}
							// if(found==0)signaldayplan.setDayplanid(null);
							signaldayplan.setSchemeno(model.DailyPlanNo);// signaldayplan.setSchemeno(model.ScheduleNo);
							signaldayplan.setWritecode(3);
							if (found == 0 && WedOk == 0) {
								((Signaldayschedule) signaldayschedules.get(i2)).setAvailable("0");
								((Signaldayschedule) signaldayschedules.get(i2)).setSignaldayplan(null);
							} else {
								((Signaldayschedule) signaldayschedules.get(i2)).setSignaldayplan(signaldayplan);
								WedOk = 1;
							}
						}
						Map<String, Object> m = new HashMap<String, Object>();
						m.put("scheduleid", model.ScheduleNo);
						m.put("dayplan", model.DailyPlanNo);
						m.put("dayweek", 3);
						al.add(m);

					} else {
						if (WedOk == 0) {
							((Signaldayschedule) signaldayschedules.get(i2)).setAvailable("0");
							((Signaldayschedule) signaldayschedules.get(i2)).setSignaldayplan(null);
						}
					}
					i2++;if(i2>=signaldayschedules.size()) continue;
					if (model.ThursdayOk()) {
						((Signaldayschedule) signaldayschedules.get(i2)).setAvailable("1");
						((Signaldayschedule) signaldayschedules.get(i2)).setSchemeno(Integer.valueOf(i + 1));
						((Signaldayschedule) signaldayschedules.get(i2))
								.setSourcetype(String.valueOf(model.DailyPlanNo));
						Signaldayplan signaldayplan = new Signaldayplan();
						// if(found==0)((Signaldayschedule)signaldayschedules.get(i2)).setSignaldayplan(null);
						// else
						{
							found = 0;
							for (int j = 0; j < signaldayplans.size(); j++) {
								if (4 == ((Signaldayplan) signaldayplans.get(j)).getWritecode().intValue())
								// if (model.DailyPlanNo ==
								// ((Signaldayplan)signaldayplans.get(j)).getSchemeno().intValue())
								{
									signaldayplan = (Signaldayplan) signaldayplans.get(j);
									found = 1;
									break;
								}
							}
							// if(found==0)signaldayplan.setDayplanid(null);
							signaldayplan.setSchemeno(model.DailyPlanNo);// signaldayplan.setSchemeno(model.ScheduleNo);
							signaldayplan.setWritecode(4);
							if (found == 0 && ThuOk == 0) {
								((Signaldayschedule) signaldayschedules.get(i2)).setAvailable("0");
								((Signaldayschedule) signaldayschedules.get(i2)).setSignaldayplan(null);
							} else {
								((Signaldayschedule) signaldayschedules.get(i2)).setSignaldayplan(signaldayplan);
								ThuOk = 1;
							}
						}
						Map<String, Object> m = new HashMap<String, Object>();
						m.put("scheduleid", model.ScheduleNo);
						m.put("dayplan", model.DailyPlanNo);
						m.put("dayweek", 4);
						al.add(m);
					} else {
						if (ThuOk == 0) {
							((Signaldayschedule) signaldayschedules.get(i2)).setAvailable("0");
							((Signaldayschedule) signaldayschedules.get(i2)).setSignaldayplan(null);
						}
					}
					i2++;if(i2>=signaldayschedules.size()) continue;
					if (model.FridayOk()) {
						((Signaldayschedule) signaldayschedules.get(i2)).setAvailable("1");
						((Signaldayschedule) signaldayschedules.get(i2)).setSchemeno(Integer.valueOf(i + 1));
						((Signaldayschedule) signaldayschedules.get(i2))
								.setSourcetype(String.valueOf(model.DailyPlanNo));
						Signaldayplan signaldayplan = new Signaldayplan();
						{
							found = 0;
							for (int j = 0; j < signaldayplans.size(); j++) {
								if (5 == ((Signaldayplan) signaldayplans.get(j)).getWritecode().intValue())
								// if (model.DailyPlanNo ==
								// ((Signaldayplan)signaldayplans.get(j)).getSchemeno().intValue())
								{
									signaldayplan = (Signaldayplan) signaldayplans.get(j);
									found = 1;
									break;
								}
							}
							// if(found==0)signaldayplan.setDayplanid(null);
							signaldayplan.setSchemeno(model.DailyPlanNo);// signaldayplan.setSchemeno(model.ScheduleNo);
							signaldayplan.setWritecode(5);
							if (found == 0 && FriOk == 0) {
								((Signaldayschedule) signaldayschedules.get(i2)).setAvailable("0");
								((Signaldayschedule) signaldayschedules.get(i2)).setSignaldayplan(null);
							} else {
								((Signaldayschedule) signaldayschedules.get(i2)).setSignaldayplan(signaldayplan);
								FriOk = 1;
							}
						}
						Map<String, Object> m = new HashMap<String, Object>();
						m.put("scheduleid", model.ScheduleNo);
						m.put("dayplan", model.DailyPlanNo);
						m.put("dayweek", 5);
						al.add(m);
					} else {
						if (FriOk == 0) {
							((Signaldayschedule) signaldayschedules.get(i2)).setAvailable("0");
							((Signaldayschedule) signaldayschedules.get(i2)).setSignaldayplan(null);
						}
					}
					i2++;if(i2>=signaldayschedules.size()) continue;
					if (model.SaturdayOk()) {
						((Signaldayschedule) signaldayschedules.get(i2)).setAvailable("1");
						((Signaldayschedule) signaldayschedules.get(i2)).setSchemeno(Integer.valueOf(i + 1));
						((Signaldayschedule) signaldayschedules.get(i2))
								.setSourcetype(String.valueOf(model.DailyPlanNo));
						Signaldayplan signaldayplan = new Signaldayplan();
						// if(found==0)((Signaldayschedule)signaldayschedules.get(i2)).setSignaldayplan(null);
						// else
						{
							found = 0;
							for (int j = 0; j < signaldayplans.size(); j++) {
								if (6 == ((Signaldayplan) signaldayplans.get(j)).getWritecode().intValue())
								// if (model.DailyPlanNo ==
								// ((Signaldayplan)signaldayplans.get(j)).getSchemeno().intValue())
								{
									signaldayplan = (Signaldayplan) signaldayplans.get(j);
									found = 1;
									break;
								}
							}
							// if(found==0)signaldayplan.setDayplanid(null);
							signaldayplan.setSchemeno(model.DailyPlanNo);// signaldayplan.setSchemeno(model.ScheduleNo);
							signaldayplan.setWritecode(6);
							if (found == 0 && SatOk == 0) {
								((Signaldayschedule) signaldayschedules.get(i2)).setAvailable("0");
								((Signaldayschedule) signaldayschedules.get(i2)).setSignaldayplan(null);
							} else {
								((Signaldayschedule) signaldayschedules.get(i2)).setSignaldayplan(signaldayplan);
								SatOk = 1;
							}
						}
						Map<String, Object> m = new HashMap<String, Object>();
						m.put("scheduleid", model.ScheduleNo);
						m.put("dayplan", model.DailyPlanNo);
						m.put("dayweek", 6);
						al.add(m);
					} else {
						if (SatOk == 0) {
							((Signaldayschedule) signaldayschedules.get(i2)).setAvailable("0");
							((Signaldayschedule) signaldayschedules.get(i2)).setSignaldayplan(null);
						}
					}
					i2++;if(i2>=signaldayschedules.size()) continue;
					if (model.SundayOk()) {
						((Signaldayschedule) signaldayschedules.get(i2)).setAvailable("1");
						((Signaldayschedule) signaldayschedules.get(i2)).setSchemeno(Integer.valueOf(i + 1));
						((Signaldayschedule) signaldayschedules.get(i2))
								.setSourcetype(String.valueOf(model.DailyPlanNo));
						Signaldayplan signaldayplan = new Signaldayplan();
						// if(found==0)((Signaldayschedule)signaldayschedules.get(i2)).setSignaldayplan(null);
						// else
						{
							found = 0;
							for (int j = 0; j < signaldayplans.size(); j++) {
								if (7 == ((Signaldayplan) signaldayplans.get(j)).getWritecode().intValue())
								// if (model.DailyPlanNo ==
								// ((Signaldayplan)signaldayplans.get(j)).getSchemeno().intValue())
								{
									signaldayplan = (Signaldayplan) signaldayplans.get(j);
									found = 1;
									break;
								}
							}
							// if(found==0)signaldayplan.setDayplanid(null);
							signaldayplan.setSchemeno(model.DailyPlanNo);// signaldayplan.setSchemeno(model.ScheduleNo);
							signaldayplan.setWritecode(7);
							if (found == 0 && SunOk == 0) {
								((Signaldayschedule) signaldayschedules.get(i2)).setAvailable("0");
								((Signaldayschedule) signaldayschedules.get(i2)).setSignaldayplan(null);
							} else {
								((Signaldayschedule) signaldayschedules.get(i2)).setSignaldayplan(signaldayplan);
								SunOk = 1;
							}
						}
						Map<String, Object> m = new HashMap<String, Object>();
						m.put("scheduleid", model.ScheduleNo);
						m.put("dayplan", model.DailyPlanNo);
						m.put("dayweek", 7);
						al.add(m);
					} else {
						if (SunOk == 0) {
							((Signaldayschedule) signaldayschedules.get(i2)).setAvailable("0");
							((Signaldayschedule) signaldayschedules.get(i2)).setSignaldayplan(null);
						}
					}
				}
			}
			new SignalWeekscheduleService().Update(signaldayschedules);
			rtnmap.put("success", "ok");
			rtnmap.put("total", Integer.valueOf(al.size()));
			rtnmap.put("rows", al);
		} else {
			rtnmap.put("success", "");
		}
		return JSONObject.parseObject(JSON.toJSONString(rtnmap));
	}

	public ownDailyScheduleForWeeklyEntry Parse_get(JSONObject param) throws Exception {
		byte[] deviceResultBuffer = new byte[] { 4, OperationObject, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 };
		ownDailyScheduleForWeeklyEntry ret = new ownDailyScheduleForWeeklyEntry(deviceResultBuffer);
		ret.ScheduleCount = 0;
		if (param != null && param.getJSONArray("Bytes") != null) {
			byte[] tmp = GetResultData(param.getJSONArray("Bytes"));
			ret = new ownDailyScheduleForWeeklyEntry(tmp);
			if (ret.getSucceed()) {
				ret.ScheduleCount = (tmp[2] & 0xFF);
				int i = 3;
				while (i < tmp.length) {
					ownDailySchedule p = ret.NewDailySchedule();

					p.ScheduleNo = (tmp[i] & 0xFF);
					p.ScheduleWeekDay = ownDailySchedule.WeekDay.IndexOf(tmp[(i + 1)] & 0xFF);
					p.WeekDayIndex = (tmp[(i + 1)] & 0xFF);
					p.DailyPlanNo = (tmp[(i + 2)] & 0xFF);

					ret.Schedules.add(p);
					i += 3;
					System.out.println("**weekschedule item**"+i);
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
		ret.put("total", param.getJSONArray("DailySchedule").size());
		ret.put("rows", param.getJSONArray("DailySchedule"));
		return ret;
	}
}
