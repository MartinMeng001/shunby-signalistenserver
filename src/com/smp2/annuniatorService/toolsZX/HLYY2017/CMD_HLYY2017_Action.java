package com.smp2.annuniatorService.toolsZX.HLYY2017;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;
import com.smp2.annuniatorService.toolsZX.GB2017.CMD_GB2017_AllParamsModified;
import com.smp2.annuniatorService.toolsZX.GB2017.CMD_GB2017_GetCurrentScheme;
import com.smp2.annuniatorService.toolsZX.GB2017.CMD_GB2017_GetParamsCount;
import com.smp2.annuniatorService.toolsZX.GB2017.CMD_GB2017_UpdateCurrentScheme;

import MartinClassLibrary.GB2017.communication.AlarmDataComm;
import MartinClassLibrary.GB2017.communication.BasicInfoComm;
import MartinClassLibrary.GB2017.communication.CenterControlComm;
import MartinClassLibrary.GB2017.communication.CommandPipeComm;
import MartinClassLibrary.GB2017.communication.DayPlanComm;
import MartinClassLibrary.GB2017.communication.DetectorInfoComm;
import MartinClassLibrary.GB2017.communication.DeviceInfoComm;
import MartinClassLibrary.GB2017.communication.LightGroupComm;
import MartinClassLibrary.GB2017.communication.PhaseInfoComm;
import MartinClassLibrary.GB2017.communication.PhaseSecurityComm;
import MartinClassLibrary.GB2017.communication.PhaseStageComm;
import MartinClassLibrary.GB2017.communication.PriorityComm;
import MartinClassLibrary.GB2017.communication.RunningStatusComm;
import MartinClassLibrary.GB2017.communication.ScheduleComm;
import MartinClassLibrary.GB2017.communication.SchemeInfoComm;
import MartinClassLibrary.GB2017.communication.TrafficDataComm;
import MartinClassLibrary.GB2017.communication.TransitionLimitationComm;
import MartinClassLibrary.GB2017.communication.TroubleDataComm;
import MartinClassLibrary.GB2017.dataObject.DayplanDO;
import MartinClassLibrary.GB2017.dataObject.DetectorInfoDO;
import MartinClassLibrary.GB2017.dataObject.LightGroupDO;
import MartinClassLibrary.GB2017.dataObject.PhaseInfoDO;
import MartinClassLibrary.GB2017.dataObject.PhaseSecurityDO;
import MartinClassLibrary.GB2017.dataObject.PhaseStageDO;
import MartinClassLibrary.GB2017.dataObject.PriorityEmergencyDO;
import MartinClassLibrary.GB2017.dataObject.ScheduleDO;
import MartinClassLibrary.GB2017.dataObject.SchemeDO;
import MartinClassLibrary.GB2017.dataObject.TransportDO;

public class CMD_HLYY2017_Action {
	public CMD_HLYY2017_Action() {
		
	}
	
	public static JSONObject getDeviceInfoObject(JSONObject param, String signalIP, WebSocketClientStart wsClient){
		// 获得Get OID 列表
		try {		
			CMD_HLYY_GB2017 cmd_gb2017 = new CMD_HLYY_GB2017();
			int index = param.getIntValue("index");
			if(index<0) return null;
			if(index==0) {
				return null;
			} if(index>100) {
				index -= 100; //System.out.println("Basicinfo Set - "+index);
				cmd_gb2017.setTransaction(param);
				JSONObject obj = cmd_gb2017.setData(DeviceInfoComm.setAppDataAsFmt(param), signalIP, wsClient);
				return obj;
			}else {
				JSONObject obj = cmd_gb2017.setData(DeviceInfoComm.getAllStd(), signalIP, wsClient);
				JSONObject ret = new JSONObject();
				if(obj!=null) {
					System.out.println("getDeviceInfoObject HLYY get obj = "+obj.toJSONString());
					ret = DeviceInfoComm.getAppDataAsFmt(index, obj);
				}
				System.out.println("ret = "+ret.toJSONString());
				return ret;				
			}
		}catch(Exception e) {
			System.out.println("getDeviceInfoObject HLYY Exception = "+e.toString());
		}
		return null;
	}
	
	public static JSONObject getBasicInfoObject(JSONObject param, String signalIP, WebSocketClientStart wsClient){
		// 获得Get OID 列表
		try {
			CMD_HLYY_GB2017 cmd_gb2017 = new CMD_HLYY_GB2017();
			int index = param.getIntValue("index");
			if(index<0) {
				if(index==-1) { // GetParamsCount
					CMD_GB2017_GetParamsCount paramcount = new CMD_GB2017_GetParamsCount();
					JSONObject obj = paramcount.setData(null, signalIP, wsClient);
					return obj;
				}
				return null;
			}
			if(index==0) {
				return null;
			} else if(index>100) {
				index -= 100; //System.out.println("Basicinfo Set - "+index);
				cmd_gb2017.setTransaction(param);
				JSONObject obj = cmd_gb2017.setData(BasicInfoComm.setAppDataAsFmt(param), signalIP, wsClient);
				return obj;
			}else {
				JSONObject obj = cmd_gb2017.setData(BasicInfoComm.getAllStd(), signalIP, wsClient);
				JSONObject ret = new JSONObject();
				//System.out.println("getBasicInfoObject obj = "+obj);
				if(obj!=null) {
					ret = BasicInfoComm.getAppDataAsFmt(index, obj);
				}
				//System.out.println("getBasicInfoObject ret = "+ret);
				return ret;				
			}
		}catch(Exception e) {
			System.out.println("getBasicInfoObject Exception = "+e.toString());
		}
		return null;
	}
	public static JSONObject getLightGroupInfoObject(JSONObject param, String signalIP, WebSocketClientStart wsClient){
		// 获得Get OID 列表
		try {
			CMD_HLYY_GB2017 cmd_gb2017 = new CMD_HLYY_GB2017();
			int index = param.getIntValue("index");
			if(index<0) return null;
			int maxNum = 16;
			if(param.containsKey("maxChannels")) {
				maxNum = param.getIntValue("maxChannels");
			}
			JSONObject ret = new JSONObject();
			if(param.containsKey("Config")) {
				LightGroupDO lightgroup = new LightGroupDO();
				int begin = LightGroupDO.MIN_INDEX;
				int end = LightGroupDO.MAX_INDEX;
				if(param.containsKey("Begin"))begin = param.getIntValue("Begin");
				if(param.containsKey("End"))end = param.getIntValue("End");
				int maxnum = 32;
				if(maxnum>maxNum) maxnum = maxNum;
				for(int i=begin;i<=end;) {
					int last = end;
					if(i+maxnum <= (end)) last = i+maxnum-1;	// 确定一次读取的数量
					JSONObject obj = cmd_gb2017.setData(LightGroupComm.getAllStd(i, last), signalIP, wsClient);// 读取
					if(obj!=null) {
						LightGroupComm.parseDataObject(i, last, lightgroup, obj); // 解析
					}
					i=last+1;	// 设置下一个起点
				}
				ret = LightGroupComm.getAppTotalDataAsFmt(lightgroup, param);
				return ret;
			}else if(index==0) {
				JSONObject obj = cmd_gb2017.setData(LightGroupComm.getTableNumbers(), signalIP, wsClient);				
				//System.out.println("LightGroup obj = "+obj);
				if(obj!=null) {
					ret = LightGroupComm.getAppDataAsFmt(index, param, obj);
				}
				//System.out.println("LightGroup ret = "+ret);
				return ret;
			} else if(index>100) {
				index -= 100; //System.out.println("LightGroup Set - "+index);
				if(param.containsKey("Control")) {
					JSONObject obj = cmd_gb2017.setData(LightGroupComm.setAppControlDataAsFmt(param), signalIP, wsClient);
					return obj;					
				}else {
					cmd_gb2017.setTransaction(param);
					JSONObject obj = cmd_gb2017.setData(LightGroupComm.setAppDataAsFmt(index, param), signalIP, wsClient);
					return obj;
				}
			}else {
				JSONObject obj=null;
				if(param.containsKey("Status")) {
					obj = cmd_gb2017.setData(LightGroupComm.getStatusStd(param, maxNum), signalIP, wsClient);
				}else if(param.containsKey("Control")) {
					obj = cmd_gb2017.setData(LightGroupComm.getControlStd(maxNum), signalIP, wsClient);
				}else if(param.containsKey("Config")) {
					obj = cmd_gb2017.setData(LightGroupComm.getConfigItems(), signalIP, wsClient);
				}else obj = cmd_gb2017.setData(LightGroupComm.getAllStd(param, maxNum), signalIP, wsClient);
				//JSONObject ret = new JSONObject();
				//System.out.println("getLightGroupInfoObject obj = "+obj);
	
				if(obj!=null) {
					if(param.containsKey("Status")) {
						ret = LightGroupComm.getAppStatusDataASFmt(obj);
					}else if(param.containsKey("Control")) {
						ret = LightGroupComm.getAppControlDataStdASFmt(obj, maxNum);
					}else if(param.containsKey("Config")) {
						ret = LightGroupComm.getAppConfigDataASFmt(param, obj);
					}else
						ret = LightGroupComm.getAppDataAsFmt(index, param, obj);
				}
				System.out.println("getLightGroupInfoObject ret = "+ret);
				return ret;
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	public static JSONObject getPhaseInfoObject(JSONObject param, String signalIP, WebSocketClientStart wsClient){
		// 获得Get OID 列表
		try {
			CMD_HLYY_GB2017 cmd_gb2017 = new CMD_HLYY_GB2017();
			int index = param.getIntValue("index");
			if(index<0) return null;
			int maxNum = 16;
			if(param.containsKey("maxChannels")) {
				maxNum = param.getIntValue("maxChannels");
			}
			JSONObject ret = new JSONObject();
			if(param.containsKey("Config")) {
				PhaseInfoDO phaseinfo = new PhaseInfoDO();
				int begin = PhaseInfoDO.MIN_INDEX;
				int end = PhaseInfoDO.MAX_INDEX;
				if(param.containsKey("Begin"))begin = param.getIntValue("Begin");
				if(param.containsKey("End"))end = param.getIntValue("End");
				for(int i=begin;i<=end;) {
					int last = end;
					if(i+PhaseInfoDO.MAX_NUMS_READ <= (end)) last = i+PhaseInfoDO.MAX_NUMS_READ-1;	// 确定一次读取的数量
					JSONObject obj = cmd_gb2017.setData(PhaseInfoComm.getAll(i, last), signalIP, wsClient);// 读取
					if(obj!=null) {
						PhaseInfoComm.parseDataObject(i, last, phaseinfo, obj); // 解析
					}
					i=last+1;	// 设置下一个起点
				}
				ret = PhaseInfoComm.getAppTotalDataAsFmt(phaseinfo, param);
				return ret;
			}else if(index==0) {
				JSONObject obj = cmd_gb2017.setData(PhaseInfoComm.getTableNumbers(), signalIP, wsClient);
				
				//System.out.println("getPhaseInfoObject obj = "+obj);
				if(obj!=null) {
					ret = PhaseInfoComm.getAppDataAsFmt(index, param, obj);
				}
				//System.out.println("getPhaseInfoObject ret = "+ret);
				return ret;
			}else if(index==90){	// read table by table objectid
				String tabletype = "";
				tabletype = param.getString("tableType");
				JSONObject obj = cmd_gb2017.setData(PhaseInfoComm.getTableDataFull(tabletype), signalIP, wsClient);

				if(obj!=null) {
					ret = PhaseInfoComm.getAppDataAsFmt(index, param, obj);
				}
				//System.out.println("getPhaseInfoObject ret = "+ret);
				return ret;
			}else if(index>100) {
				index -= 100; //System.out.println("getPhaseInfoObject Set - "+index);
				if(param.containsKey("Control")) {
					JSONObject obj = cmd_gb2017.setData(PhaseInfoComm.setAppControlDataAsFmt(param), signalIP, wsClient);
					return obj;					
				}else {
					cmd_gb2017.setTransaction(param);
					JSONObject obj = cmd_gb2017.setData(PhaseInfoComm.setAppDataAsFmt(index, param), signalIP, wsClient);
					return obj;
				}
				
			}else {			
				if(param.containsKey("Status")) {
					ret.put("result", "DontSupportNow");//LightGroupComm.getAppStatusDataASFmt(obj);
				}else if(param.containsKey("Control")) {
					JSONObject obj = cmd_gb2017.setData(PhaseInfoComm.getControl(maxNum), signalIP, wsClient);
					if(obj!=null) {
						ret = PhaseInfoComm.getAppControlDataASFmt(obj);
					}			
				}else if(param.containsKey("Config")) {
					PhaseInfoDO phaseinfo = new PhaseInfoDO();
					for(int i=1;i<=maxNum;i++) {
						JSONObject obj = cmd_gb2017.setData(PhaseInfoComm.getAll(i), signalIP, wsClient);
						if(obj!=null) {
							PhaseInfoComm.parseDataObject(i, phaseinfo, obj);
						}else break;
					}
					ret = PhaseInfoComm.getAppTotalDataAsFmt(phaseinfo, param);
				}else {
					JSONObject obj = cmd_gb2017.setData(PhaseInfoComm.getAll(param), signalIP, wsClient);
					if(obj!=null) {
						ret = PhaseInfoComm.getAppDataAsFmt(index, param, obj);
					}
				}
			
				//System.out.println("getPhaseInfoObject ret = "+ret);
				return ret;
			}
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	public static JSONObject getDetectorInfoObject(JSONObject param, String signalIP, WebSocketClientStart wsClient){
		// 获得Get OID 列表
		try {
			CMD_HLYY_GB2017 cmd_gb2017 = new CMD_HLYY_GB2017();
			int index = param.getIntValue("index");
			if(index<0) return null;
			JSONObject ret = new JSONObject();
			if(param.containsKey("Config")) {
				DetectorInfoDO detectorinfo = new DetectorInfoDO();
				int begin = DetectorInfoDO.MIN_INDEX;
				int end = DetectorInfoDO.MAX_INDEX;
				if(param.containsKey("Begin"))begin = param.getIntValue("Begin");
				if(param.containsKey("End"))end = param.getIntValue("End");

				for(int i=begin;i<=end;) {
					int last = end;
					if(i+DetectorInfoDO.MAX_NUMS_READ <= (end)) last = i+DetectorInfoDO.MAX_NUMS_READ-1;	// 确定一次读取的数量
					JSONObject obj = cmd_gb2017.setData(DetectorInfoComm.getAll(i, last), signalIP, wsClient);// 读取
					if(obj!=null) {
						DetectorInfoComm.parseDataObject(i, last, detectorinfo, obj); // 解析
					}
					i=last+1;	// 设置下一个起点
				}
				ret = DetectorInfoComm.getAppTotalDataAsFmt(detectorinfo, param);
				return ret;
			}else if(index==0) {
				JSONObject obj = cmd_gb2017.setData(DetectorInfoComm.getTableNumbers(), signalIP, wsClient);
				
				//System.out.println("getDetectorInfoObject obj = "+obj);
				if(obj!=null) {
					ret = DetectorInfoComm.getAppDataAsFmt(index, param, obj);
				}
				//System.out.println("getDetectorInfoObject ret = "+ret);
				return ret;
			}else if(index>100) {
				index -= 100; //System.out.println("getDetectorInfoObject Set - "+index);
				cmd_gb2017.setTransaction(param);
				JSONObject obj = cmd_gb2017.setData(DetectorInfoComm.setAppDataAsFmt(index, param), signalIP, wsClient);
				return obj;
			}else {			
				//JSONObject ret = new JSONObject();
				//System.out.println("getDetectorInfoObject obj = "+obj);
				if(param.containsKey("Config")) {
					DetectorInfoDO detectorinfo = new DetectorInfoDO();
					for(int i=1;i<=128;i++) {
						JSONObject obj = cmd_gb2017.setData(DetectorInfoComm.getAll(i), signalIP, wsClient);
						if(obj!=null) {
							DetectorInfoComm.parseDataObject(i, detectorinfo, obj);
						}else break;
					}
					ret = DetectorInfoComm.getAppTotalDataAsFmt(detectorinfo, param);
				}else if(param.containsKey("Status")) {
					DetectorInfoDO detectorinfo = new DetectorInfoDO();
					for(int i=1;i<=128;i++) {
						JSONObject obj = cmd_gb2017.setData(DetectorInfoComm.getAll(i), signalIP, wsClient);
						if(obj!=null) {
							DetectorInfoComm.parseDataObject(i, detectorinfo, obj);
						}else break;
					}
					ret = DetectorInfoComm.getAppStatusDataAsFmt(detectorinfo, param);
				}else {
					JSONObject obj = cmd_gb2017.setData(DetectorInfoComm.getAll(param), signalIP, wsClient);
					if(obj!=null) {
						ret = DetectorInfoComm.getAppDataAsFmt(index, param, obj);
					}
				}
				//System.out.println("getDetectorInfoObject ret = "+ret);
				return ret;
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	public static JSONObject getPhaseStageInfoObject(JSONObject param, String signalIP, WebSocketClientStart wsClient){
		// 获得Get OID 列表
		try {
			CMD_HLYY_GB2017 cmd_gb2017 = new CMD_HLYY_GB2017();
			int index = param.getIntValue("index");
			if(index<0) return null;
			int maxNum = 0;
			if(param.containsKey("maxChannels")) {
				maxNum = param.getIntValue("maxChannels");
			}
			JSONObject ret = new JSONObject();
			if(param.containsKey("Config")) {
				PhaseStageDO phasestage = new PhaseStageDO();
				int begin = PhaseStageDO.MIN_INDEX;
				int end = PhaseStageDO.MAX_INDEX;
				if(param.containsKey("Begin"))begin = param.getIntValue("Begin");
				if(param.containsKey("End"))end = param.getIntValue("End");

				for(int i=begin;i<=end;) {
					int last = end;
					if(i+PhaseStageDO.MAX_NUMS_READ <= (end)) last = i+PhaseStageDO.MAX_NUMS_READ-1;	// 确定一次读取的数量
					JSONObject obj = cmd_gb2017.setData(PhaseStageComm.getAll(i, last), signalIP, wsClient);// 读取
					if(obj!=null) {
						PhaseStageComm.parseDataObject(i, last, phasestage, obj); // 解析
					}
					i=last+1;	// 设置下一个起点
				}
				ret = PhaseStageComm.getAppTotalDataAsFmt(phasestage, param);
				return ret;
			}else if(index==0) {
				JSONObject obj = cmd_gb2017.setData(PhaseStageComm.getTableNumbers(), signalIP, wsClient);
				
				//System.out.println("getPhaseStageInfoObject obj = "+obj);
				if(obj!=null) {
					ret = PhaseStageComm.getAppDataAsFmt(index, param, obj);
				}
				//System.out.println("getPhaseStageInfoObject ret = "+ret);
				return ret;
			}else if(index>100) {
				index -= 100; //System.out.println("getPhaseStageInfoObject Set - "+index);
				if(param.containsKey("Control")) {
					JSONObject obj = cmd_gb2017.setData(PhaseStageComm.setAppControlDataAsFmt(param), signalIP, wsClient);
					return obj;					
				}else {
					cmd_gb2017.setTransaction(param);
					JSONObject obj = cmd_gb2017.setData(PhaseStageComm.setAppDataAsFmt(index, param), signalIP, wsClient);
					return obj;
				}
			}else {
				//JSONObject ret = new JSONObject();
				//System.out.println("getPhaseInfoObject obj = "+obj);				
				if(param.containsKey("Status")) {
					JSONObject obj = cmd_gb2017.setData(PhaseStageComm.getStatusStd(maxNum), signalIP, wsClient);
					ret = PhaseStageComm.getAppStatusDataASFmt(obj);
				}else if(param.containsKey("Control")) {
					int begin=1, end=32;
					if(param.containsKey("Begin")) begin = param.getIntValue("Begin");
					if(param.containsKey("End")) end = param.getIntValue("End");
					JSONObject obj = cmd_gb2017.setData(PhaseStageComm.getControl(begin, end), signalIP, wsClient);
					ret = PhaseStageComm.getAppControlDataASFmt(obj);
				}else if(param.containsKey("Config")) {
					PhaseStageDO phasestage = new PhaseStageDO();
					for(int i=1;i<=maxNum;i++) {
						JSONObject obj = cmd_gb2017.setData(PhaseStageComm.getAll(i), signalIP, wsClient);
						if(obj!=null) {
							PhaseStageComm.parseDataObject(i, phasestage, obj);
						}else break;
					}
					ret = PhaseStageComm.getAppTotalDataAsFmt(phasestage, param);
				}else {
					JSONObject obj = cmd_gb2017.setData(PhaseStageComm.getAll(param), signalIP, wsClient);
					if(obj!=null) {
						ret = PhaseStageComm.getAppDataAsFmt(index, param, obj);
					}
				}
				return ret;
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	public static JSONObject getPhaseSecurityObject(JSONObject param, String signalIP, WebSocketClientStart wsClient){
		// 获得Get OID 列表
		try {
			CMD_HLYY_GB2017 cmd_gb2017 = new CMD_HLYY_GB2017();
			int index = param.getIntValue("index");
			if(index<0) return null;
			JSONObject ret = new JSONObject();
			if(param.containsKey("Config")) {
				PhaseSecurityDO phasesecurity = new PhaseSecurityDO();
				int begin = PhaseSecurityDO.MIN_INDEX;
				int end = PhaseSecurityDO.MAX_INDEX;
				if(param.containsKey("Begin"))begin = param.getIntValue("Begin");
				if(param.containsKey("End"))end = param.getIntValue("End");

				for(int i=begin;i<=end;) {
					int last = end;
					if(i+PhaseSecurityDO.MAX_NUMS_READ <= (end)) last = i+PhaseSecurityDO.MAX_NUMS_READ-1;	// 确定一次读取的数量
					JSONObject obj = cmd_gb2017.setData(PhaseSecurityComm.getAll(index, i, last), signalIP, wsClient);// 读取
					if(obj!=null) {
						PhaseSecurityComm.parseDataObject(i, last, phasesecurity, obj); // 解析
					}
					i=last+1;	// 设置下一个起点
				}
				ret = PhaseSecurityComm.getAppTotalDataAsFmt(index, phasesecurity, param);
				return ret;
			}else if(index==0) {
				return null;
			}else if(index>100) {
				index -= 100; //System.out.println("getPhaseSecurityInfoObject Set - "+index);
				cmd_gb2017.setTransaction(param);
				JSONObject obj = cmd_gb2017.setData(PhaseSecurityComm.setAppDataAsFmt(index, param), signalIP, wsClient);
				return obj;
			}else {		
				JSONObject obj = cmd_gb2017.setData(PhaseSecurityComm.getAll(index, param), signalIP, wsClient);
				if(obj!=null) {
					ret = PhaseSecurityComm.getAppDataAsFmt(index, param, obj);
				}				
				return ret;
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	public static JSONObject getPriorityInfoObject(JSONObject param, String signalIP, WebSocketClientStart wsClient){
		// 获得Get OID 列表
		try {
			CMD_HLYY_GB2017 cmd_gb2017 = new CMD_HLYY_GB2017();
			int index = param.getIntValue("index");
			if(index<0) return null;
			JSONObject ret = new JSONObject();
			if(param.containsKey("Config")) {
				PriorityEmergencyDO priorityinfo = new PriorityEmergencyDO();
				int begin = PriorityEmergencyDO.MIN_INDEX;
				int end = PriorityEmergencyDO.MAX_INDEX;
				if(param.containsKey("Begin"))begin = param.getIntValue("Begin");
				if(param.containsKey("End"))end = param.getIntValue("End");

				for(int i=begin;i<=end;) {
					int last = end;
					if(i+PriorityEmergencyDO.MAX_NUMS_READ <= (end)) last = i+PriorityEmergencyDO.MAX_NUMS_READ-1;	// 确定一次读取的数量
					JSONObject obj = cmd_gb2017.setData(PriorityComm.getAll(index, i, last), signalIP, wsClient);// 读取
					if(obj!=null) {
						PriorityComm.parseDataObject(i, last, priorityinfo, obj); // 解析
					}
					i=last+1;	// 设置下一个起点
				}
				ret = PriorityComm.getAppTotalDataAsFmt(index, priorityinfo, param);
				return ret;
			}else if(index==0) {
				JSONObject obj = cmd_gb2017.setData(PriorityComm.getPriorityEmergencyTableNumbers(), signalIP, wsClient);
				//System.out.println("getPriorityObject obj = "+obj);
				if(obj!=null) {
					ret = PriorityComm.getAppDataAsFmt(index, param, obj);
				}
				//System.out.println("getPriorityObject ret = "+ret);
				return ret;
			}else if(index>100) {
				index -= 100; //System.out.println("getPriorityObject Set - "+index);
				cmd_gb2017.setTransaction(param);
				JSONObject obj = cmd_gb2017.setData(PriorityComm.setAppDataAsFmt(index, param), signalIP, wsClient);
				return obj;
			}else {		
				//JSONObject ret = new JSONObject();
				if(param.containsKey("Config")) {
					PriorityEmergencyDO priorityinfo = new PriorityEmergencyDO();
					for(int i=1;i<=64;i++) {
						JSONObject obj = cmd_gb2017.setData(PriorityComm.getAll(i), signalIP, wsClient);
						if(obj!=null) {
							PriorityComm.parseDataObject(i, priorityinfo, obj);
						}else break;
					}
					ret = PriorityComm.getAppTotalDataAsFmt(index, priorityinfo, param);
				}else {
					JSONObject obj = cmd_gb2017.setData(PriorityComm.getAll(index, param), signalIP, wsClient);
					if(obj!=null) {
						ret = PriorityComm.getAppDataAsFmt(index, param, obj);
					}					
				}
				//System.out.println("getPriorityObject ret = "+ret);
				return ret;
			}
		}catch(Exception e) {
			System.out.println("getPriorityObject Exception = "+e.toString());
		}
		return null;
	}
	public static JSONObject getSchemeInfoObject(JSONObject param, String signalIP, WebSocketClientStart wsClient){
		// 获得Get OID 列表
		try {
			CMD_HLYY_GB2017 cmd_gb2017 = new CMD_HLYY_GB2017();
			int index = param.getIntValue("index");
			if(index<0) {
				if(index==-1) { // current scheme
					CMD_GB2017_GetCurrentScheme currentScheme = new CMD_GB2017_GetCurrentScheme();
					JSONObject obj = currentScheme.setData(null, signalIP, wsClient);
					return obj;
				}
				else if(index==-2) { // update current scheme
					//StatusSetAllDevices.resetAllChannels(signalIP);
					CMD_GB2017_UpdateCurrentScheme currentScheme = new CMD_GB2017_UpdateCurrentScheme();
					JSONObject obj = currentScheme.setData(null, signalIP, wsClient);
					return obj;
				}
				else if(index==-3) { // update all params
					//StatusSetAllDevices.resetAllChannels(signalIP);
					CMD_GB2017_AllParamsModified allparam = new CMD_GB2017_AllParamsModified();
					JSONObject obj = allparam.setData(null, signalIP, wsClient);
					return obj;
				}
				return null;
			}
			int maxNum = 0;
			if(param.containsKey("maxChannels")) {
				maxNum = param.getIntValue("maxChannels");
			}
			JSONObject ret = new JSONObject();
			if(param.containsKey("Config")) {
				SchemeDO schemeinfo = new SchemeDO();
				int begin = SchemeDO.MIN_INDEX;
				int end = SchemeDO.MAX_INDEX;
				if(param.containsKey("Begin"))begin = param.getIntValue("Begin");
				if(param.containsKey("End"))end = param.getIntValue("End");
				for(int i=begin;i<=end;) {
					int last = end;
					if(i+SchemeDO.MAX_NUMS_READ <= (end)) last = i+SchemeDO.MAX_NUMS_READ-1;	// 确定一次读取的数量
					JSONObject obj = cmd_gb2017.setData(SchemeInfoComm.getAllStd(i, last), signalIP, wsClient);// 读取
					if(obj!=null) {
						SchemeInfoComm.parseDataObject(i, last, schemeinfo, obj); // 解析
					}
					i=last+1;	// 设置下一个起点
				}
				ret = SchemeInfoComm.getAppTotalDataAsFmt(schemeinfo, param);
				return ret;
			}else if(index==0) {
				JSONObject obj = cmd_gb2017.setData(SchemeInfoComm.getTableNumbers(), signalIP, wsClient);
				
				//System.out.println("getSchemeObject obj = "+obj);
				if(obj!=null) {
					ret = SchemeInfoComm.getAppDataAsFmt(index, param, obj);
				}
				//System.out.println("getSchemeObject ret = "+ret);
				return ret;
			}else if(index>100) {
				index -= 100; //System.out.println("getSchemeObject Set - "+index);
				cmd_gb2017.setTransaction(param);
				JSONObject obj = cmd_gb2017.setData(SchemeInfoComm.setAppDataAsFmt(index, param), signalIP, wsClient);
				return obj;
			}else {			
				if(param.containsKey("Status")) {
					ret.put("result", "DontSupportNow");//LightGroupComm.getAppStatusDataASFmt(obj);
				}else if(param.containsKey("Config")) {
					SchemeDO schemeinfo = new SchemeDO();
					for(int i=1;i<=maxNum;i++) {
						JSONObject obj = cmd_gb2017.setData(SchemeInfoComm.getAllStd(i), signalIP, wsClient);
						if(obj!=null) {
							SchemeInfoComm.parseDataObject(i, schemeinfo, obj);
						}else break;
					}
					ret = SchemeInfoComm.getAppTotalDataAsFmt(schemeinfo, param);
				}else {
					JSONObject obj = cmd_gb2017.setData(SchemeInfoComm.getAllStd(param), signalIP, wsClient);
					if(obj!=null) {
						ret = SchemeInfoComm.getAppDataAsFmt(index, param, obj);
					}
				}
				
				return ret;
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	public static JSONObject getTransitionLimitationObject(JSONObject param, String signalIP, WebSocketClientStart wsClient){
		// 获得Get OID 列表
		try {
			CMD_HLYY_GB2017 cmd_gb2017 = new CMD_HLYY_GB2017();
			int index = param.getIntValue("index");
			if(index<0) return null;
			int maxNum = 0;
			if(param.containsKey("maxChannels")) {
				maxNum = param.getIntValue("maxChannels");
			}
			JSONObject ret = new JSONObject();
			if(param.containsKey("Config")) {
				TransportDO transportinfo = new TransportDO();
				int begin = TransportDO.MIN_INDEX;
				int end = TransportDO.MAX_INDEX;
				if(param.containsKey("Begin"))begin = param.getIntValue("Begin");
				if(param.containsKey("End"))end = param.getIntValue("End");
				for(int i=begin;i<=end;) {
					int last = end;
					if(i+TransportDO.MAX_NUMS_READ <= (end)) last = i+TransportDO.MAX_NUMS_READ-1;	// 确定一次读取的数量
					JSONObject obj = cmd_gb2017.setData(TransitionLimitationComm.getAll(i, last), signalIP, wsClient);// 读取
					if(obj!=null) {
						TransitionLimitationComm.parseDataObject(i, last, transportinfo, obj); // 解析
					}
					i=last+1;	// 设置下一个起点
				}
				ret = TransitionLimitationComm.getAppTotalDataAsFmt(transportinfo, param);
				return ret;
			}else if(index==0) {
				return null;
			}else if(index>100) {
				index -= 100; //System.out.println("getTransitionLimitationObject Set - "+index);
				cmd_gb2017.setTransaction(param);
				JSONObject obj = cmd_gb2017.setData(TransitionLimitationComm.setAppDataAsFmt(index, param), signalIP, wsClient);
				return obj;
			}else {
				JSONObject obj = cmd_gb2017.setData(TransitionLimitationComm.getAll(param), signalIP, wsClient);

				if(obj!=null) {
					ret = TransitionLimitationComm.getAppDataAsFmt(index, param, obj);
				}
				//System.out.println("getTransitionLimitationObject ret = "+ret);
				return ret;
			}
		}catch(Exception e) {
			System.out.println("getTransitionLimitationObject Exception = "+e.toString());
		}
		return null;
	}
	public static JSONObject getDayplanInfoObject(JSONObject param, String signalIP, WebSocketClientStart wsClient){
		// 获得Get OID 列表
		try {
			CMD_HLYY_GB2017 cmd_gb2017 = new CMD_HLYY_GB2017();
			int index = param.getIntValue("index");
			if(index<0) return null;
			int maxNum = 0;
			if(param.containsKey("maxChannels")) {
				maxNum = param.getIntValue("maxChannels");
			}
			JSONObject ret = new JSONObject();
			if(param.containsKey("Config")) {
				DayplanDO dayplaninfo = new DayplanDO();
				int begin = DayplanDO.MIN_INDEX;
				int end = DayplanDO.MAX_INDEX;
				int maxOnce = 1;
				if(param.containsKey("Begin"))begin = param.getIntValue("Begin");
				if(param.containsKey("End"))end = param.getIntValue("End");

				for(int i=begin;i<=end;) {
					int last = end;
					if(i+maxOnce <= (end)) last = i+maxOnce-1;	// 确定一次读取的数量
					JSONObject obj = cmd_gb2017.setData(DayPlanComm.getAllStd(i, last), signalIP, wsClient);// 读取
					if(obj!=null) {
						DayPlanComm.parseDataObject(i, last, dayplaninfo, obj); // 解析
					}
					i=last+1;	// 设置下一个起点
				}
				ret = DayPlanComm.getAppTotalDataAsFmt(dayplaninfo, param);
				return ret;
			}else if(index==0) {
				JSONObject obj = cmd_gb2017.setData(DayPlanComm.getTableNumbers(), signalIP, wsClient);
				
				//System.out.println("getDayplanInfoObject obj = "+obj);
				if(obj!=null) {
					ret = DayPlanComm.getAppDataAsFmt(index, param, obj);
				}
				//System.out.println("getDayplanInfoObject ret = "+ret);
				return ret;
			} else if(index>100) {
				index -= 100; //System.out.println("getDayplanInfoObject Set - "+index);
				cmd_gb2017.setTransaction(param);
				JSONObject obj = cmd_gb2017.setData(DayPlanComm.setAppDataAsFmt(index, param), signalIP, wsClient);
				return obj;
			}else {
				JSONObject obj = cmd_gb2017.setData(DayPlanComm.getAllStd(param), signalIP, wsClient);

				if(obj!=null) {
					ret = DayPlanComm.getAppDataAsFmt(index, param, obj);
				}
				//System.out.println("getDayplanInfoObject ret = "+ret);
				return ret;
			}
		}catch(Exception e) {
			System.out.println("getDayplanInfoObject Exception = "+e.toString());
		}
		return null;
	}
	public static JSONObject getScheduleInfoObject(JSONObject param, String signalIP, WebSocketClientStart wsClient){
		// 获得Get OID 列表
		try {
			CMD_HLYY_GB2017 cmd_gb2017 = new CMD_HLYY_GB2017();
			int index = param.getIntValue("index");
			if(index<0) return null;
			JSONObject ret = new JSONObject();
			if(param.containsKey("Config")) {
				ScheduleDO schedule = new ScheduleDO();
				int begin = ScheduleDO.MIN_INDEX;
				int end = ScheduleDO.MAX_INDEX;
				if(param.containsKey("Begin"))begin = param.getIntValue("Begin");
				if(param.containsKey("End"))end = param.getIntValue("End");
				for(int i=begin;i<=end;) {
					int last = end;
					if(i+ScheduleDO.MAX_NUMS_READ <= (end)) last = i+ScheduleDO.MAX_NUMS_READ-1;	// 确定一次读取的数量
					JSONObject obj = cmd_gb2017.setData(ScheduleComm.getAll(i, last), signalIP, wsClient);// 读取
					if(obj!=null) {
						ScheduleComm.parseDataObject(i, last, schedule, obj); // 解析
					}
					i=last+1;	// 设置下一个起点
				}
				ret = ScheduleComm.getAppTotalDataAsFmt(schedule, param);
				return ret;
			}else if(index==0) {
				JSONObject obj = cmd_gb2017.setData(ScheduleComm.getTableNumbers(), signalIP, wsClient);
				//System.out.println("getScheduleInfoObject obj = "+obj);
				if(obj!=null) {
					ret = ScheduleComm.getAppDataAsFmt(index, param, obj);
				}
				//System.out.println("getScheduleInfoObject ret = "+ret);
				return ret;
			}else if(index>100) {
				index -= 100; //System.out.println("getScheduleInfoObject Set - "+index);
				cmd_gb2017.setTransaction(param);
				JSONObject obj = cmd_gb2017.setData(ScheduleComm.setAppDataAsFmt(index, param), signalIP, wsClient);
				return obj;
			}else {
				JSONObject obj = cmd_gb2017.setData(ScheduleComm.getAll(param), signalIP, wsClient);

				if(obj!=null) {
					ret = ScheduleComm.getAppDataAsFmt(index, param, obj);
				}
				//System.out.println("getScheduleInfoObject ret = "+ret);
				return ret;
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	public static JSONObject getRunningStatusObject(JSONObject param, String signalIP, WebSocketClientStart wsClient){
		// 获得Get OID 列表
		try {
			CMD_HLYY_GB2017 cmd_gb2017 = new CMD_HLYY_GB2017();
			int index = param.getIntValue("index");
			if(index<0) return null;
			if(index==0) {
				return null;
			}else if(index>100) {	// 设置时间
				index -= 100; //System.out.println("getRunningStatusObject Set - "+index);
				cmd_gb2017.setTransaction(param);
				JSONObject obj = cmd_gb2017.setData(RunningStatusComm.setAppDataAsFmt(index, param), signalIP, wsClient);
				return obj;
			}else {
				JSONObject obj = null;
				if(param.containsKey("configItems")) {
					JSONArray array = param.getJSONArray("configItems");
					obj = cmd_gb2017.setData(RunningStatusComm.getItemsAsReq(index, array), signalIP, wsClient);
				}else{
					obj = cmd_gb2017.setData(RunningStatusComm.getAllStd(index), signalIP, wsClient);
				}
				JSONObject ret = new JSONObject();
				//System.out.println("getRunningStatusObject obj = "+obj);
	
				if(obj!=null) {
					ret = RunningStatusComm.getAppDataAsFmt(index, param, obj);
				}
				//WriteRunLog("getRunningStatusObject return");
				return ret;
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	public static JSONObject getTrafficDataObject(JSONObject param, String signalIP, WebSocketClientStart wsClient){
		// 获得Get OID 列表
		try {
			CMD_HLYY_GB2017 cmd_gb2017 = new CMD_HLYY_GB2017();
			int index = param.getIntValue("index");
			if(index<0) return null;
			if(index==0) {
				JSONObject obj = cmd_gb2017.setData(TrafficDataComm.getRealtimeNumbers(), signalIP, wsClient);
				JSONObject ret = new JSONObject();
				if(obj!=null) {
					ret = TrafficDataComm.getAppDataAsFmt(index, param, obj);
				}
				return ret;
			}else if(index>100) {	// 不支持设置
				return null;
			}else {
				JSONObject obj = cmd_gb2017.setData(TrafficDataComm.getAll(param), signalIP, wsClient);
				JSONObject ret = new JSONObject();

				if(obj!=null) {
					ret = TrafficDataComm.getAppDataAsFmt(index, param, obj);
				}

				return ret;
			}
		}catch(Exception e) {
			System.out.println("getTrafficDataObject Exception = "+e.toString());
		}
		return null;
	}
	public static JSONObject getAlarmDataObject(JSONObject param, String signalIP, WebSocketClientStart wsClient){
		// 获得Get OID 列表
		try {
			CMD_HLYY_GB2017 cmd_gb2017 = new CMD_HLYY_GB2017();
			int index = param.getIntValue("index");
			if(index<0) return null;
			if(index==0) {
				JSONObject obj = cmd_gb2017.setData(AlarmDataComm.getTableNumbers(), signalIP, wsClient);
				JSONObject ret = new JSONObject();
				//System.out.println("getAlarmDataObject obj = "+obj);
				if(obj!=null) {
					ret = AlarmDataComm.getAppDataAsFmt(index, param, obj);
				}
				//System.out.println("getAlarmDataObject ret = "+ret);
				return ret;
			}else if(index>100) {	// 不支持设置
				//return null;
			}else {
				if(index == 10) {
					//CMD_GB2017_DoorImage cmd_doorImage = new CMD_GB2017_DoorImage();
					//return cmd_doorImage.setData(param, signalIP, wsClient);					
				}else {
					JSONObject obj = cmd_gb2017.setData(AlarmDataComm.getAll(param, 1), signalIP, wsClient);
					JSONObject ret = new JSONObject();
					if(obj!=null) {
						ret = AlarmDataComm.getAppDataAsFmt(index, param, obj);
					}
					//System.out.println("getAlarmDataObject ret = "+ret);
					return ret;
				}
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	public static JSONObject getTroubleInfoObject(JSONObject param, String signalIP, WebSocketClientStart wsClient){
		// 获得Get OID 列表
		try {
			CMD_HLYY_GB2017 cmd_gb2017 = new CMD_HLYY_GB2017();
			int index = param.getIntValue("index");
			if(index<0) return null;
			if(index==0) {
				JSONObject obj = cmd_gb2017.setData(TroubleDataComm.getTableNumbers(), signalIP, wsClient);
				JSONObject ret = new JSONObject();
				//System.out.println("getTroubleInfoObject obj = "+obj);
				if(obj!=null) {
					ret = TroubleDataComm.getAppDataAsFmt(index, param, obj);
				}
				//System.out.println("getTroubleInfoObject ret = "+ret);
				return ret;
			}else if(index>100) {	// 不支持设置
				return null;
			}else {
				JSONObject obj = cmd_gb2017.setData(TroubleDataComm.getAll(param, 1), signalIP, wsClient);
				JSONObject ret = new JSONObject();
				//System.out.println("getTroubleInfoObject obj = "+obj);
	
				if(obj!=null) {
					ret = TroubleDataComm.getAppDataAsFmt(index, param, obj);
				}
				//System.out.println("getTroubleInfoObject ret = "+ret);
				return ret;
			}
		}catch(Exception e) {
			System.out.println("getPhaseInfoObject Exception = "+e.toString());
		}
		return null;
	}
	public static JSONObject getCenterControlObject(JSONObject param, String signalIP, WebSocketClientStart wsClient){
		// 获得Get OID 列表
		try {
			CMD_HLYY_GB2017 cmd_gb2017 = new CMD_HLYY_GB2017();
			int index = param.getIntValue("index");
			if(index<0) return null;
			if(index==0) {
				return null;
			}else if(index>100) {	
				index -= 100; //System.out.println("getCenterControlObject Set - "+index);
				cmd_gb2017.setTransaction(param);
				JSONObject obj = cmd_gb2017.setData(CenterControlComm.setAppDataAsFmt(index, param), signalIP, wsClient);
				return obj;
			}else {
				JSONObject obj = cmd_gb2017.setData(CenterControlComm.getAllStd(index), signalIP, wsClient);
				JSONObject ret = new JSONObject();
				//System.out.println("getCenterControlObject obj = "+obj);
	
				if(obj!=null) {
					ret = CenterControlComm.getAppDataAsFmt(index, obj);
				}
				//System.out.println("getCenterControlObject ret = "+ret);
				return ret;
			}
		}catch(Exception e) {
			System.out.println("getPhaseInfoObject Exception = "+e.toString());
		}
		return null;
	}
	public static JSONObject HLYYGuard(int ctrlIdx, int stageNo, String signalIP, WebSocketClientStart wsClient) {
		JSONObject param = new JSONObject();
		param.put("index", 101);
		switch(ctrlIdx) {
		case 0: param.put("RunningMode", 0x21); break;	// cancel guard, 切换到本地定周期
		case 1: param.put("PhaseStage", 10); break; 	// east-west go
		case 2: param.put("PhaseStage", 8); break;	// east-west left
		case 3: param.put("PhaseStage", 7); break;	// east-west 全放
		case 4: param.put("PhaseStage", 9); break;	// south-north go
		case 5: param.put("PhaseStage", 4); break;	// south-north left
		case 6: param.put("PhaseStage", 3); break; 	// south-north 全放
		case 7: param.put("PhaseStage", 5); break;	// east all
		case 8: param.put("PhaseStage", 6); break;	// west all
		case 9: param.put("PhaseStage", 2); break;	// south all
		case 10: param.put("PhaseStage", 1); break;	// north all
		case 50: param.put("RunningMode", 0x21); break;	// cancel guard
		case 51: param.put("RunningMode", 0x31); break;	// yellow flash
		case 52: param.put("RunningMode", 0x32); break;	// allred
		case 53: param.put("RunningMode", 0x33); break;	// off
		case 57: // 按阶段管控
			if(stageNo==0) break;
			param.put("PhaseStage", stageNo); 
			break;	
		}
		return getCenterControlObject(param, signalIP, wsClient);
	}
	public static JSONObject getCommandPipeObject(JSONObject param, String signalIP, WebSocketClientStart wsClient){
		// 获得Get OID 列表
		try {
			CMD_HLYY_GB2017 cmd_gb2017 = new CMD_HLYY_GB2017();
			int index = param.getIntValue("index");
			if(index<=0) return null;
			if(index>100) {
				index -= 100; //System.out.println("CommandPipe Set - "+index);
				cmd_gb2017.setTransaction(param);
				JSONObject obj = cmd_gb2017.setData(CommandPipeComm.setAppDataAsFmt(index, param), signalIP, wsClient);
				return obj;
			}else {
				JSONObject obj = cmd_gb2017.setData(CommandPipeComm.getAll(param), signalIP, wsClient);
				JSONObject ret = new JSONObject();
				//System.out.println("CommandPipe obj = "+obj);
				if(obj!=null) {
					ret = CommandPipeComm.getAppDataAsFmt(obj);
				}
				return ret;
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return null;
	}
}
