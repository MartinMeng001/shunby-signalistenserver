package com.smp2.annuniatorService.toolsZX._5U;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;
import com.smp.sysSet.domain.Signalperiodschedule;
import com.smp.sysSet.domain.Signalscheme;
import com.smp.sysSet.serviceImpl.BasSpecialPeriodService;
import com.smp.sysSet.serviceImpl.SignalperiodscheduleService;
import com.smp.sysSet.serviceImpl.SignalschemeService;

import communicate.ownCommand.ownCommandBase;
import communicate.ownCommand.ownSpecialHoursEntry;

public class CMD_5U_041_SpecialHours_get extends RequestCmdOperationObject {
	public CMD_5U_041_SpecialHours_get(int specialHoursNo) {
		super("GetSpecialHours", (byte) ownCommandBase.ownCommandType.InquireSucceedAnswer.getIndex(),
				(byte) (ownCommandBase.ownOperationObject.SpecialHours.getIndex()));
		this.SpecialHoursNo = specialHoursNo;
	}
	public CMD_5U_041_SpecialHours_get() {
		super("GetSpecialHours", (byte) ownCommandBase.ownCommandType.InquireSucceedAnswer.getIndex(),
				(byte) (ownCommandBase.ownOperationObject.SpecialHours.getIndex()));
	}

	public int SpecialHoursNo;
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		int sigid = param.getIntValue("SIGID");
		SpecialHoursNo = param.getIntValue("specialNO");
		JSONObject rtnmap = this.entry2JsonObj(signalIP, sigid, wsClient);
		return rtnmap;
	}
	public JSONObject entry2JsonObj(String signalIP, int sigid, WebSocketClientStart wsClient) throws Exception {
		List<Signalperiodschedule> signalperiodschedules = new SignalperiodscheduleService()
				.FindBySingalId(Integer.valueOf(sigid));
		Map<String, Object> rtnmap = new HashMap<>();
		ArrayList<Object> al = new ArrayList<Object>();
		List<?> signalschemes = new SignalschemeService().FindBySingalId(Integer.valueOf(sigid));
		BasSpecialPeriodService specialPeriodService = new BasSpecialPeriodService();
		for (int index = 0; index < signalperiodschedules.size(); index++) {
			Integer code = Integer.valueOf(index + 1);
			CMD_5U_041_SpecialHours_get cmd = new CMD_5U_041_SpecialHours_get(index);
			ownSpecialHoursEntry rtn = (ownSpecialHoursEntry) wsClient.getCmdAnswer_5U(cmd, signalIP, 1, CMD5U_SingletonSetting.getTimeoutMs());
			if (rtn.getSucceed()) {
				((Signalperiodschedule) signalperiodschedules.get(index)).setAvailable("1");
				((Signalperiodschedule) signalperiodschedules.get(index)).setMonth(Integer.valueOf(rtn.StartMonth));
				((Signalperiodschedule) signalperiodschedules.get(index)).setDay(Integer.valueOf(rtn.StartDay));
				((Signalperiodschedule) signalperiodschedules.get(index)).setStarthour(Integer.valueOf(rtn.StartHour));
				((Signalperiodschedule) signalperiodschedules.get(index)).setStartminute(Integer.valueOf(rtn.StartMinute));
				((Signalperiodschedule) signalperiodschedules.get(index)).setStartsecond(Integer.valueOf(rtn.SchemeNo));
				((Signalperiodschedule) signalperiodschedules.get(index)).setEndmonth(Integer.valueOf(rtn.EndMonth));
				((Signalperiodschedule) signalperiodschedules.get(index)).setEndday(Integer.valueOf(rtn.EndDay));
				((Signalperiodschedule) signalperiodschedules.get(index)).setEndhour(Integer.valueOf(rtn.EndHour));
				((Signalperiodschedule) signalperiodschedules.get(index)).setEndsecond(Integer.valueOf(rtn.HoursControlMode.getIndex()));
				((Signalperiodschedule) signalperiodschedules.get(index)).setEndminute(Integer.valueOf(rtn.EndMinute));
				((Signalperiodschedule) signalperiodschedules.get(index)).setYear(Integer.valueOf(rtn.StartYear));
				((Signalperiodschedule) signalperiodschedules.get(index)).setEndyear(Integer.valueOf(rtn.EndYear));
				//System.out.println("get data");
				Signalscheme signalscheme = null;// = new Signalscheme();
				for (int j = 0; j < signalschemes.size(); j++) {
					int itemid = 0;
					if (rtn.HoursControlMode == ownSpecialHoursEntry.ownHoursControlMode.Timing)
						itemid = rtn.SchemeNo;
					else if (rtn.HoursControlMode == ownSpecialHoursEntry.ownHoursControlMode.Sensing)
						itemid = 64 + rtn.SchemeNo;
					else if (rtn.HoursControlMode == ownSpecialHoursEntry.ownHoursControlMode.LineCoordination)
						itemid = 64 * 2 + rtn.SchemeNo;
					else if (rtn.HoursControlMode == ownSpecialHoursEntry.ownHoursControlMode.RegionalCoordination)
						itemid = 64 * 3 + rtn.SchemeNo;
					else if (rtn.HoursControlMode == ownSpecialHoursEntry.ownHoursControlMode.AdaptiveControl)
						itemid = 64 * 4 + rtn.SchemeNo;
					else if (rtn.HoursControlMode == ownSpecialHoursEntry.ownHoursControlMode.LineCoordinationInduction)
						itemid = 64 * 5 + rtn.SchemeNo;
					else if (rtn.HoursControlMode == ownSpecialHoursEntry.ownHoursControlMode.Close)
						itemid = 449;
					else if (rtn.HoursControlMode == ownSpecialHoursEntry.ownHoursControlMode.YellowFlash)
						itemid = 450;

					if (itemid == ((Signalscheme) signalschemes.get(j)).getWritecode().intValue()) {
						signalscheme = new Signalscheme();
						signalscheme = (Signalscheme) signalschemes.get(j);
						break;
					}
				}
				//System.out.println("set scheme");
				((Signalperiodschedule) signalperiodschedules.get(index)).setSignalscheme(signalscheme);

				((Signalperiodschedule) signalperiodschedules.get(index)).setHaswrite("1");
				((Signalperiodschedule) signalperiodschedules.get(index)).setSchemeno(Integer.valueOf(rtn.SchemeNo));

				Map<String, Object> m = new HashMap<String, Object>();
				m.put("enable", rtn.SpecialEnable ? 1 : 0);
				m.put("scheme", rtn.SchemeNo);
				m.put("mode", rtn.HoursControlMode.getIndex());
				m.put("specialNO", rtn.SpecialHoursNo);
				m.put("syear", rtn.StartYear);
				m.put("smonth", rtn.StartMonth);
				m.put("sday", rtn.StartDay);
				m.put("shour", rtn.StartHour);
				m.put("sminute", rtn.StartMinute);
				m.put("Eyear", rtn.EndYear);
				m.put("Emonth", rtn.EndMonth);
				m.put("Eday", rtn.EndDay);
				m.put("Ehour", rtn.EndHour);
				m.put("Eminute", rtn.EndMinute);
				String specialPeriodName = specialPeriodService.FindHolidayName(rtn.StartYear, rtn.StartMonth, rtn.StartDay, rtn.StartHour, rtn.StartMinute, 0, rtn.EndHour, rtn.EndMinute, 0);
				if(specialPeriodName==null)m.put("SpecialPeriodName", "未知");
				else m.put("SpecialPeriodName", specialPeriodName);
				// m.put("Eyear", model.EndYear);m.put("Emonth", model.EndMonth);m.put("EDay",
				// model.EndDay);
				al.add(m);
			} else {
				((Signalperiodschedule) signalperiodschedules.get(index)).setAvailable("0");
				((Signalperiodschedule) signalperiodschedules.get(index)).setMonth(null);
				((Signalperiodschedule) signalperiodschedules.get(index)).setDay(null);
				((Signalperiodschedule) signalperiodschedules.get(index)).setStarthour(null);
				((Signalperiodschedule) signalperiodschedules.get(index)).setStartminute(null);
				((Signalperiodschedule) signalperiodschedules.get(index)).setEndmonth(null);
				((Signalperiodschedule) signalperiodschedules.get(index)).setEndday(null);
				((Signalperiodschedule) signalperiodschedules.get(index)).setEndhour(null);
				((Signalperiodschedule) signalperiodschedules.get(index)).setEndminute(null);
				((Signalperiodschedule) signalperiodschedules.get(index)).setSignalscheme(null);
				((Signalperiodschedule) signalperiodschedules.get(index)).setHaswrite("0");
				((Signalperiodschedule) signalperiodschedules.get(index)).setSchemeno(Integer.valueOf(0));
				((Signalperiodschedule) signalperiodschedules.get(index)).setYear(null);
				((Signalperiodschedule) signalperiodschedules.get(index)).setEndyear(null);
				((Signalperiodschedule) signalperiodschedules.get(index)).setName(Integer.toString(code.intValue()));
			}

		}
		rtnmap.put("success", "ok");
		rtnmap.put("total", Integer.valueOf(al.size()));
		rtnmap.put("rows", al);
		new SignalperiodscheduleService().Update(signalperiodschedules);
		return JSONObject.parseObject(JSON.toJSONString(rtnmap));
	}

	public ownSpecialHoursEntry Parse_get(JSONObject param) throws Exception {
		//System.out.println("[ownSpecialHoursEntry] - "+param.toJSONString());
		byte[] deviceResultBuffer = new byte[] { 4, OperationObject, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 };
		ownSpecialHoursEntry ret = new ownSpecialHoursEntry(deviceResultBuffer);
		if (param != null && param.getJSONArray("Bytes") != null) {
			byte[] tmp = GetResultData(param.getJSONArray("Bytes"));
			ret = new ownSpecialHoursEntry(tmp);
			if (ret.getSucceed()) {
				ret.SpecialEnable = ((tmp[2] & 0xFF) == 1);
				ret.SpecialHoursNo = (tmp[3] & 0xFF);
				ret.StartYear = byteArrayToInt(new byte[] { (byte) (tmp[4] & 0xFF), (byte) (tmp[5] & 0xFF) });
				ret.StartMonth = (tmp[6] & 0xFF);
				ret.StartDay = (tmp[7] & 0xFF);
				ret.StartHour = (tmp[8] & 0xFF);
				ret.StartMinute = (tmp[9] & 0xFF);
				ret.EndYear = byteArrayToInt(new byte[] { (byte) (tmp[10] & 0xFF), (byte) (tmp[11] & 0xFF) });
				ret.EndMonth = (tmp[12] & 0xFF);
				ret.EndDay = (tmp[13] & 0xFF);
				ret.EndHour = (tmp[14] & 0xFF);
				ret.EndMinute = (tmp[15] & 0xFF);
				ret.HoursControlMode = ownSpecialHoursEntry.ownHoursControlMode.IndexOf(tmp[16] & 0xFF);
				ret.SchemeNo = (tmp[17] & 0xFF);
			}
			return ret;
		}
		return ret;
	}
	public JSONObject Parse_get1(JSONObject param) throws Exception{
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
