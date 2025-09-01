package com.smp2.annuniatorService.toolsZX._5U;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.smp.sysSet.domain.Signaldayplan;
import com.smp.sysSet.domain.Signaldayplanperiod;
import com.smp.sysSet.domain.Signalscheme;
import com.smp.sysSet.serviceImpl.SignaldayplanService;
import com.smp.sysSet.serviceImpl.SignalschemeService;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;
import com.smp2.collections.StatusSetAllDevices;

import communicate.ownCommand.ownCommandBase;
import communicate.ownCommand.ownDailyPlanEntry;
import communicate.ownCommand.ownDailyPlanEntry.ownDailayControlSchemeControlMode;
import communicate.ownCommand.ownDailyPlanEntry.ownTimeInterval;

public class CMD_5U_015_DailyPlan_get extends RequestCmdOperationObject {
	public CMD_5U_015_DailyPlan_get(int planNo) {
		super("GetDailyPlan", (byte) ownCommandBase.ownCommandType.InquireSucceedAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.DailyPlan.getIndex());
		PlanNo = planNo;
	}
	public CMD_5U_015_DailyPlan_get() {
		super("GetDailyPlan", (byte) ownCommandBase.ownCommandType.InquireSucceedAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.DailyPlan.getIndex());
	}

	public int PlanNo;
	public JSONObject setData2(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		int dayplanid = param.getIntValue("DAYPLANID");
		int dayplanid4db = param.getIntValue("DAYPLANID4DB");
		int sigid = param.getIntValue("SIGID");
		ownDailyPlanEntry rtn = (ownDailyPlanEntry)wsClient.getCmdAnswer_5U(this, signalIP, 1, CMD5U_SingletonSetting.getTimeoutMs());
		this.entry2JsonObj(rtn, sigid, dayplanid4db);
		JSONObject rtnmap = this.entry2JsonObjWithoutDB(rtn, dayplanid);
		return rtnmap;
	}
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		if(param==null) return null;
		PlanNo = param.getIntValue("DAYPLANID");
		//int dayplanid = param.getIntValue("DAYPLAYID");
		int dayplanid4db = param.getIntValue("DAYPLANID4DB");
		int sigid = param.getIntValue("SIGID");
		ownDailyPlanEntry rtn = (ownDailyPlanEntry)wsClient.getCmdAnswer_5U(this, signalIP, 1, CMD5U_SingletonSetting.getTimeoutMs());
		if(rtn==null) return null;
		JSONObject rtnmap = null;
		if(dayplanid4db==0) {
			rtnmap = this.entry2JsonObjWithoutDB(rtn, PlanNo);
		}else if(dayplanid4db==-1){
			rtnmap = this.schemeExportFmt1(rtn, PlanNo, signalIP, wsClient);
		}else {
			rtnmap = this.entry2JsonObj(rtn, sigid, dayplanid4db);
		}
		return rtnmap;
	}
	public JSONObject setDataWithObj(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		if(param==null) return null;
		PlanNo = param.getIntValue("DAYPLANID");
		//int dayplanid = param.getIntValue("DAYPLAYID");
		int dayplanid4db = param.getIntValue("DAYPLANID4DB");
		int sigid = param.getIntValue("SIGID");
		JSONObject rtn = wsClient.getCmdAnswer1_5U(this, signalIP, 1, 5000);
		JSONObject rtnmap = null;
		if(dayplanid4db==0) {
			//rtnmap = this.entry2JsonObjWithoutDB(rtn, PlanNo);
		}else {
			//rtnmap = this.entry2JsonObj(rtn, sigid, dayplanid4db);
		}
		return rtnmap;
	}
	protected JSONObject getSchemeById(int schemeid, int controlmode, String signalIP, WebSocketClientStart wsClient) throws Exception{
		CMD_5U_008_ControlSchemeConfiguration_get schemeGet = new CMD_5U_008_ControlSchemeConfiguration_get();
		JSONObject obj = schemeGet.getSchemeItem(schemeid, controlmode, signalIP, wsClient);
		return obj;
	}
//	public JSONObject entry2JsonObjWithoutDB2(JSONObject rtn, int dayplanid) throws Exception {
//		ArrayList<Map<String, Object>> al = new ArrayList<>();
//		Map<String, Object> rtnmap = new HashMap<>();
//		int count = rtn.getIntValue("TimeIntervalCount");
//		rtnmap.put("dayplanid", rtn.getIntValue("PlanNo"));
//		rtnmap.put("TimeIntervalCount", count);
//		JSONArray array = rtn.getJSONArray("Schedules");
//		for (int i=0;i<array.size();i++){
//				JSONObject model = array.getJSONObject(i);
//				Map<String, Object> m = new HashMap<>();
//				m.put("StartHour", model.getString("StartTime"));
//				m.put("StartMinute", model.StartMinute);
//				m.put("ControlMode", model.ControlMode.getIndex());
//				m.put("schemeNo", model.PlanNo);
//				al.add(m);
//			}
//				
//    	rtnmap.put("success", "ok");	
//
//		rtnmap.put("total", al.size());
//		rtnmap.put("rows", al);	
//		return JSONObject.parseObject(JSON.toJSONString(rtnmap));
//	}
	protected JSONObject schemeExportFmt1(ownDailyPlanEntry rtn, int dayplanid, String signalIP, WebSocketClientStart wsClient) throws Exception {
		JSONArray al = new JSONArray();
		JSONObject rtnmap = new JSONObject();
		rtnmap.put("dayplanid", rtn.PlanNo);
		rtnmap.put("CrossName", StatusSetAllDevices.getCrossUnitByIP(signalIP)==null?"":StatusSetAllDevices.getCrossUnitByIP(signalIP).getCrossParam_name());
		int maxstages = 0;
		//rtnmap.put("TimeIntervalCount", rtn.TimeIntervalCount());
		if (rtn.getSucceed()){
			
			for (int i=0;i<rtn.TimeIntervalCount();i++){
					ownTimeInterval model = rtn.TimeIntervals.get(i);
					JSONObject m = new JSONObject();
					m.put("timeSlice", String.format("%02d:%02d", model.StartHour, model.StartMinute));
					m.put("mode", ownDailayControlSchemeControlMode.ControlModeString(model.ControlMode.getIndex()));
					m.put("ControlMode", model.ControlMode.getIndex());
					m.put("schemeNo", String.format("方案%d", model.PlanNo));
					m.put("schemeCode",  model.PlanNo);
					int schemeMode = ownDailayControlSchemeControlMode.ControlMode2SchemeMode(model.ControlMode.getIndex());
					int schemeid = model.PlanNo;
					if(schemeMode==0) {
						m.put("cycle", "0s");
						m.put("coordPhase", "0");
						m.put("phasediff", "0s");
						m.put("stages", new JSONArray());
					}else {
						JSONObject objitem = getSchemeById(schemeid, schemeMode, signalIP, wsClient);
						if("ok".equals(objitem.getString("success"))==false){
							m.put("cycle", "0s");
							m.put("coordPhase", "0s");
							m.put("phasediff", "0s");
							m.put("stages", new JSONArray());
						}else {
							if(maxstages<objitem.getIntValue("stageNums")) {
								maxstages = objitem.getIntValue("stageNums");
							}
							m.put("cycle", objitem.getString("cycle"));
							m.put("coordPhase", objitem.getString("coordPhase"));
							m.put("phasediff", objitem.getString("phasediff"));
							m.put("stages", objitem.getJSONArray("stages"));
						}
					}
					al.add(m);
				}
			rtnmap.put("MaxStageNums", maxstages);
			rtnmap.put("SchemeArray", al);		
	    	rtnmap.put("success", "ok");	
	    	
	    }else{
	    	rtnmap.put("SchemeArray", new JSONArray());	
	    	rtnmap.put("success", "");	
	    	
	    }	
		return rtnmap;
	}
	
	
	public JSONObject entry2JsonObjWithoutDB(ownDailyPlanEntry rtn, int dayplanid) throws Exception {
		ArrayList<Map<String, Object>> al = new ArrayList<>();
		Map<String, Object> rtnmap = new HashMap<>();
		rtnmap.put("dayplanid", rtn.PlanNo);
		rtnmap.put("TimeIntervalCount", rtn.TimeIntervalCount());
		if (rtn.getSucceed()){
			
			for (int i=0;i<rtn.TimeIntervalCount();i++){
					ownTimeInterval model = rtn.TimeIntervals.get(i);
					Map<String, Object> m = new HashMap<>();
					m.put("StartHour", model.StartHour);
					m.put("StartMinute", model.StartMinute);
					m.put("ControlMode", model.ControlMode.getIndex());
					m.put("schemeNo", model.PlanNo);
					al.add(m);
				}
					
	    	rtnmap.put("success", "ok");	
	    	
	    }else{
	    	rtnmap.put("success", "");	
	    	
	    }	
		rtnmap.put("total", al.size());
		rtnmap.put("rows", al);	
		return JSONObject.parseObject(JSON.toJSONString(rtnmap));
	}

	public JSONObject entry2JsonObj(ownDailyPlanEntry rtn, int sigid, int dayplanId4db) throws Exception {
		Signaldayplan signaldayplan = new SignaldayplanService().FindById(Integer.valueOf(dayplanId4db));
		Set signaldayplanperiods = new HashSet(0);
		Map rtnmap = new HashMap();
		if (rtn.getSucceed()) {
			List arrlist = new SignalschemeService().FindBySingalId(Integer.valueOf(sigid));

			for (int i = 0; i < rtn.TimeIntervalCount(); i++) {
				ownDailyPlanEntry.ownTimeInterval model = (ownDailyPlanEntry.ownTimeInterval) rtn.TimeIntervals.get(i);
				Signaldayplanperiod planperiod = new Signaldayplanperiod();

				if (i < rtn.TimeIntervalCount()) {
					ownDailyPlanEntry.ownTimeInterval modelnext = (ownDailyPlanEntry.ownTimeInterval) rtn.TimeIntervals
							.get(i);
					planperiod.setStarthour(Integer.valueOf(modelnext.StartHour));
					planperiod.setStartminute(Integer.valueOf(modelnext.StartMinute));
					System.out.println(modelnext.StartHour);
					System.out.println(modelnext.StartMinute);
					planperiod.setStartsecond(Integer.valueOf(0));
				}
				planperiod.setSignaldayplan(signaldayplan);

				int mode = model.ControlMode.getIndex();
				int schememode = 1;
				if (model.ControlMode == ownDailyPlanEntry.ownDailayControlSchemeControlMode.Timing)
					schememode = 1;
				else if (model.ControlMode == ownDailyPlanEntry.ownDailayControlSchemeControlMode.Sensing)
					schememode = 2;
				else if (model.ControlMode == ownDailyPlanEntry.ownDailayControlSchemeControlMode.LineCoordination)
					schememode = 3;
				else if (model.ControlMode == ownDailyPlanEntry.ownDailayControlSchemeControlMode.RegionalCoordination)
					schememode = 4;
				else if (model.ControlMode == ownDailyPlanEntry.ownDailayControlSchemeControlMode.AdaptiveControl)
					schememode = 5;
				else if (model.ControlMode == ownDailyPlanEntry.ownDailayControlSchemeControlMode.LineCoordinationInduction)
					schememode = 6;
				else if (model.ControlMode == ownDailyPlanEntry.ownDailayControlSchemeControlMode.Close) {
					schememode = 8;
				} else if (model.ControlMode == ownDailyPlanEntry.ownDailayControlSchemeControlMode.YellowFlash) {
					schememode = 9;
				}
				planperiod.setControlmode(Integer.valueOf(schememode));
				Signalscheme signalscheme = new Signalscheme();
				for (int j = 0; j < arrlist.size(); j++) {
					int useschemeno = ((Signalscheme) arrlist.get(j)).getSchemeno() == null ? 0
							: ((Signalscheme) arrlist.get(j)).getSchemeno().intValue();
					if ((model.PlanNo == useschemeno)
							&& (schememode == ((Signalscheme) arrlist.get(j)).getControlmode().intValue())) {
						signalscheme = (Signalscheme) arrlist.get(j);
						break;
					}
				}
				planperiod.setSignalscheme(signalscheme);

				signaldayplanperiods.add(planperiod);
			}
			signaldayplan.setSignaldayplanperiods(signaldayplanperiods);
			signaldayplan.setAvailable("1");

			signaldayplan.setHaswrite("0");
			signaldayplan.setSchemeno(Integer.valueOf(rtn.PlanNo));
			new SignaldayplanService().Update(signaldayplan);

			rtnmap.put("success", "ok");
		} else {
			rtnmap.put("success", "");
		}
		return JSONObject.parseObject(JSON.toJSONString(rtnmap));
	}

	public ownDailyPlanEntry Parse_get(JSONObject param) throws Exception {
		byte[] deviceResultBuffer = new byte[] { 4, OperationObject, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 };
		ownDailyPlanEntry ret = new ownDailyPlanEntry(deviceResultBuffer);
		if (param != null && param.getJSONArray("Bytes") != null) {
			byte[] tmp = GetResultData(param.getJSONArray("Bytes"));
			ret = new ownDailyPlanEntry(tmp);
			if (ret.getSucceed()) {
				ret.PlanNo = (tmp[2] & 0xFF);
				int i = 4;
				while (i < tmp.length) {
					ownDailyPlanEntry.ownTimeInterval t = ret.NewTimeInterval();

					t.StartHour = (tmp[i] & 0xFF);
					t.StartMinute = (tmp[(i + 1)] & 0xFF);
					t.ControlMode = ownDailyPlanEntry.ownDailayControlSchemeControlMode.IndexOf(tmp[(i + 2)] & 0xFF);
					t.PlanNo = (tmp[(i + 3)] & 0xFF);

					ret.TimeIntervals.add(t);
					i += 4;
				}
			}

			return ret;
		}
		return ret;
	}
	
	public JSONObject Parse_get1(JSONObject param) throws Exception {
		return param;
	}
}
