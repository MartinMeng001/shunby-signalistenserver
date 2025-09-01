package com.smp2.annuniatorService.toolsZX.GB2017;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;
import com.smp2.collections.StatusSetAllDevices;

import MartinClassLibrary.GB2017.communication.AlarmDataComm;
import MartinClassLibrary.GB2017.communication.BRTInfoComm;
import MartinClassLibrary.GB2017.communication.BasicInfoComm;
import MartinClassLibrary.GB2017.communication.CenterControlComm;
import MartinClassLibrary.GB2017.communication.CommandPipeComm;
import MartinClassLibrary.GB2017.communication.ControlDeviceMapComm;
import MartinClassLibrary.GB2017.communication.DataTbActionComm;
import MartinClassLibrary.GB2017.communication.DayPlanComm;
import MartinClassLibrary.GB2017.communication.DetectorInfoComm;
import MartinClassLibrary.GB2017.communication.DetectorInfoExComm;
import MartinClassLibrary.GB2017.communication.DetectorQueueComm;
import MartinClassLibrary.GB2017.communication.DeviceInfoComm;
import MartinClassLibrary.GB2017.communication.G4InfoComm;
import MartinClassLibrary.GB2017.communication.GreenRatioComm;
import MartinClassLibrary.GB2017.communication.LTEDeviceInfoComm;
import MartinClassLibrary.GB2017.communication.LTEOfflineLogComm;
import MartinClassLibrary.GB2017.communication.LaneInfoComm;
import MartinClassLibrary.GB2017.communication.LightGroupComm;
import MartinClassLibrary.GB2017.communication.LightnessComm;
import MartinClassLibrary.GB2017.communication.OperatorLogComm;
import MartinClassLibrary.GB2017.communication.OverlapPhaseComm;
import MartinClassLibrary.GB2017.communication.ParalleActionComm;
import MartinClassLibrary.GB2017.communication.PedstrainPreemptComm;
import MartinClassLibrary.GB2017.communication.PhaseExtendComm;
import MartinClassLibrary.GB2017.communication.PhaseInfoComm;
import MartinClassLibrary.GB2017.communication.PhaseListComm;
import MartinClassLibrary.GB2017.communication.PhaseSecurityComm;
import MartinClassLibrary.GB2017.communication.PhaseStageComm;
import MartinClassLibrary.GB2017.communication.PresetPhaseComm;
import MartinClassLibrary.GB2017.communication.PriorityComm;
import MartinClassLibrary.GB2017.communication.PriorityExComm;
import MartinClassLibrary.GB2017.communication.RunningStatusComm;
import MartinClassLibrary.GB2017.communication.ScheduleComm;
import MartinClassLibrary.GB2017.communication.SchemeInfoComm;
import MartinClassLibrary.GB2017.communication.SpecialTaskComm;
import MartinClassLibrary.GB2017.communication.StrategyComm;
import MartinClassLibrary.GB2017.communication.TrafficDataComm;
import MartinClassLibrary.GB2017.communication.TrainPreemptComm;
import MartinClassLibrary.GB2017.communication.TransitionLimitationComm;
import MartinClassLibrary.GB2017.communication.TroubleDataComm;
import MartinClassLibrary.GB2017.communication.UtilsParamsComm;
import MartinClassLibrary.GB2017.communication.VariableMessageSignComm;
import MartinClassLibrary.GB2017.communication.VmsLaneActionComm;
import MartinClassLibrary.GB2017.dataObject.BRTInfoDO;
import MartinClassLibrary.GB2017.dataObject.ControlDeviceMapDO;
import MartinClassLibrary.GB2017.dataObject.DayplanDO;
import MartinClassLibrary.GB2017.dataObject.DetectorInfoDO;
import MartinClassLibrary.GB2017.dataObject.DetectorInfoExDO;
import MartinClassLibrary.GB2017.dataObject.DetectorQueueDO;
import MartinClassLibrary.GB2017.dataObject.G4InfoDO;
import MartinClassLibrary.GB2017.dataObject.GreenRatioDO;
import MartinClassLibrary.GB2017.dataObject.LaneDO;
import MartinClassLibrary.GB2017.dataObject.LightGroupDO;
import MartinClassLibrary.GB2017.dataObject.LightnessDO;
import MartinClassLibrary.GB2017.dataObject.OverlapPhaseDO;
import MartinClassLibrary.GB2017.dataObject.ParalleActionDO;
import MartinClassLibrary.GB2017.dataObject.PedstrainPreemptDO;
import MartinClassLibrary.GB2017.dataObject.PhaseExtendDO;
import MartinClassLibrary.GB2017.dataObject.PhaseInfoDO;
import MartinClassLibrary.GB2017.dataObject.PhaseListDO;
import MartinClassLibrary.GB2017.dataObject.PhaseSecurityDO;
import MartinClassLibrary.GB2017.dataObject.PhaseStageDO;
import MartinClassLibrary.GB2017.dataObject.PresetPhaseDO;
import MartinClassLibrary.GB2017.dataObject.PriorityEmergencyDO;
import MartinClassLibrary.GB2017.dataObject.PriorityEmergencyExdDO;
import MartinClassLibrary.GB2017.dataObject.ScheduleDO;
import MartinClassLibrary.GB2017.dataObject.SchemeDO;
import MartinClassLibrary.GB2017.dataObject.SpecialTaskDO;
import MartinClassLibrary.GB2017.dataObject.TrainPreemptDO;
import MartinClassLibrary.GB2017.dataObject.TransportDO;
import MartinClassLibrary.GB2017.dataObject.VariableMessageSign2DO;
import MartinClassLibrary.GB2017.dataObject.VmsLaneActionDO;

public class CMD_GB2017_Action {
	public CMD_GB2017_Action() {
		
	}
	
	
	public static JSONObject getDeviceInfoObject(JSONObject param, String signalIP, WebSocketClientStart wsClient){
		// 获得Get OID 列表
		try {		
			//System.out.println("getDeviceInfoObject obj = "+param);
			//System.out.println("getDeviceInfoObject signalIP = "+signalIP);
			CMD_GB2017 cmd_gb2017 = new CMD_GB2017();
			int index = param.getIntValue("index");
			if(index<0) return null;
			if(index==0) {
				return null;
//				JSONObject obj = cmd_gb2017.setData(DeviceInfoComm.getTableNumbers(), signalIP, wsClient);
//				JSONObject ret = new JSONObject();
//				//System.out.println("getBasicInfoObject obj = "+obj);
//				if(obj!=null) {
//					ret = DayPlanComm.getAppDataAsFmt(index, obj);
//				}
//				//System.out.println("getBasicInfoObject ret = "+ret);
//				return ret;
			} if(index>100) {
				index -= 100; //System.out.println("Basicinfo Set - "+index);
				cmd_gb2017.setTransaction(param);
				JSONObject obj = cmd_gb2017.setData(DeviceInfoComm.setAppDataAsFmt(param), signalIP, wsClient);
				return obj;
			}else {
				JSONObject obj = cmd_gb2017.setData(DeviceInfoComm.getAll(), signalIP, wsClient);
				JSONObject ret = new JSONObject();
				//System.out.println("getBasicInfoObject obj = "+obj);
	
				if(obj!=null) {
					ret = DeviceInfoComm.getAppDataAsFmt(index, obj);
				}
				//System.out.println("getBasicInfoObject ret = "+ret);
				return ret;				
			}
		}catch(Exception e) {
			//System.out.println("getDeviceInfoObject Exception = "+e.toString());
		}
		return null;
	}
	public static JSONObject getBasicInfoObject(JSONObject param, String signalIP, WebSocketClientStart wsClient){
		// 获得Get OID 列表
		try {
//			System.out.println("getDasicInfoObject obj = "+param);
//			System.out.println("getDasicInfoObject signalIP = "+signalIP);
			CMD_GB2017 cmd_gb2017 = new CMD_GB2017();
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
//				JSONObject obj = cmd_gb2017.setData(BasicInfoComm.getTableNumbers(), signalIP, wsClient);
//				JSONObject ret = new JSONObject();
//				//System.out.println("getDasicInfoObject obj = "+obj);
//				if(obj!=null) {
//					ret = DayPlanComm.getAppDataAsFmt(index, obj);
//				}
//				//System.out.println("getDasicInfoObject ret = "+ret);
//				return ret;
			} else if(index>100) {
				index -= 100; //System.out.println("Basicinfo Set - "+index);
				cmd_gb2017.setTransaction(param);
				JSONObject obj = cmd_gb2017.setData(BasicInfoComm.setAppDataAsFmt(param), signalIP, wsClient);
				return obj;
			}else {
				JSONObject obj = cmd_gb2017.setData(BasicInfoComm.getAll(), signalIP, wsClient);
				JSONObject ret = new JSONObject();
				//System.out.println("getBasicInfoObject obj = "+obj);
	
				if(obj!=null) {
					ret = BasicInfoComm.getAppDataAsFmt(index, obj);
				}
				//System.out.println("getBasicInfoObject ret = "+ret);
				return ret;				
			}
		}catch(Exception e) {
			//System.out.println("getBasicInfoObject Exception = "+e.toString());
		}
		return null;
	}

	public static JSONObject getLightGroupInfoObject(JSONObject param, String signalIP, WebSocketClientStart wsClient){
		// 获得Get OID 列表
		try {
			CMD_GB2017 cmd_gb2017 = new CMD_GB2017();
			int index = param.getIntValue("index");
			if(index<0) return null;
			JSONObject ret = new JSONObject();
			if(param.containsKey("Config")) {
				LightGroupDO lightgroup = new LightGroupDO();
				int begin = LightGroupDO.MIN_INDEX;
				int end = LightGroupDO.MAX_INDEX;
				if(param.containsKey("Begin"))begin = param.getIntValue("Begin");
				if(param.containsKey("End"))end = param.getIntValue("End");
				for(int i=begin;i<=end;) {
					int last = end;
					if(i+LightGroupDO.MAX_NUMS_READ <= (end)) last = i+LightGroupDO.MAX_NUMS_READ-1;	// 确定一次读取的数量
					JSONObject obj = cmd_gb2017.setData(LightGroupComm.getAll(i, last), signalIP, wsClient);// 读取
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
					obj = cmd_gb2017.setData(LightGroupComm.getStatus(param), signalIP, wsClient);
				}else if(param.containsKey("Control")) {
					obj = cmd_gb2017.setData(LightGroupComm.getControl(), signalIP, wsClient);
				}else if(param.containsKey("Config")) {
					obj = cmd_gb2017.setData(LightGroupComm.getConfigItems(), signalIP, wsClient);
				}else obj = cmd_gb2017.setData(LightGroupComm.getAll(param), signalIP, wsClient);
				//JSONObject ret = new JSONObject();
				//System.out.println("getLightGroupInfoObject obj = "+obj);
	
				if(obj!=null) {
					if(param.containsKey("Status")) {
						ret = LightGroupComm.getAppStatusDataASFmt(obj);
					}else if(param.containsKey("Control")) {
						ret = LightGroupComm.getAppControlDataASFmt(obj);
					}else if(param.containsKey("Config")) {
						ret = LightGroupComm.getAppConfigDataASFmt(param, obj);
					}else
						ret = LightGroupComm.getAppDataAsFmt(index, param, obj);
//					LightGroupDO lightgroup = LightGroupComm.parseData2Object(index, obj);
//					lightGrpConfigItem item = lightgroup.getConfigTableItemByIdx(index);
//					if(item!=null) {
//						ret.put("LightGroupIndex", item.idx);
//						ret.put("LightGroupType", item.type);
//						ret.put("LightGroupStyle", item.style);
//						ret.put("LightGroupFlowType", item.flowtype);
//						ret.put("LightGroupDirection", item.direction);
//						ret.put("LightGroupCanalization", item.canalizationIdx);
//					}
//					lightGrpStatusItem item2 = lightgroup.getStatusTableItemByIdx(index);
//					if(item2!=null) {
//						ret.put("LightGroupStatus", item2.status);
//					}
//					lightGrpControlItem item3 = lightgroup.getControlTableItemByIdx(index);
//					if(item3!=null) {
//						ret.put("LightGroupMask", item3.mask);
//						ret.put("LightGroupDisable", item3.disable);
//					}
				}
				System.out.println("getLightGroupInfoObject ret = "+ret);
				return ret;
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return null;
	}
//	public static JSONObject setLightGroupInfoObject(JSONObject param, String signalIP, WebSocketClientStart wsClient) {
//		
//	}
	
	public static JSONObject getPhaseInfoObject(JSONObject param, String signalIP, WebSocketClientStart wsClient){
		// 获得Get OID 列表
		try {
			CMD_GB2017 cmd_gb2017 = new CMD_GB2017();
			int index = param.getIntValue("index");
			if(index<0) return null;
			JSONObject ret = new JSONObject();
			if(param.containsKey("Config")) {
				PhaseInfoDO phaseinfo = new PhaseInfoDO();
				int begin = PhaseInfoDO.MIN_INDEX;
				int end = PhaseInfoDO.MAX_INDEX;
				if(param.containsKey("Begin"))begin = param.getIntValue("Begin");
				if(param.containsKey("End"))end = param.getIntValue("End");
//				for(int i=begin;i<=end;i++) {
//					JSONObject obj = cmd_gb2017.setData(PhaseInfoComm.getAll(i), signalIP, wsClient);
//					if(obj!=null) {
//						PhaseInfoComm.parseDataObject(i, phaseinfo, obj);
//					}
//				}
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
				//JSONObject ret = new JSONObject();
				//System.out.println("getPhaseInfoObject obj = "+obj);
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
				//JSONObject ret = new JSONObject();
				//System.out.println("getPhaseInfoObject obj = "+obj);				
				if(param.containsKey("Status")) {
					ret.put("result", "DontSupportNow");//LightGroupComm.getAppStatusDataASFmt(obj);
				}else if(param.containsKey("Control")) {
					JSONObject obj = cmd_gb2017.setData(PhaseInfoComm.getControl(), signalIP, wsClient);
					if(obj!=null) {
						ret = PhaseInfoComm.getAppControlDataASFmt(obj);
					}			
				}else if(param.containsKey("Config")) {
					PhaseInfoDO phaseinfo = new PhaseInfoDO();
					for(int i=1;i<=64;i++) {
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
			CMD_GB2017 cmd_gb2017 = new CMD_GB2017();
			int index = param.getIntValue("index");
			if(index<0) return null;
			JSONObject ret = new JSONObject();
			if(param.containsKey("Config")) {
				DetectorInfoDO detectorinfo = new DetectorInfoDO();
				int begin = DetectorInfoDO.MIN_INDEX;
				int end = DetectorInfoDO.MAX_INDEX;
				if(param.containsKey("Begin"))begin = param.getIntValue("Begin");
				if(param.containsKey("End"))end = param.getIntValue("End");
//				for(int i=begin;i<=end;i++) {
//					JSONObject obj = cmd_gb2017.setData(DetectorInfoComm.getAll(i), signalIP, wsClient);
//					if(obj!=null) {
//						DetectorInfoComm.parseDataObject(i, detectorinfo, obj);
//					}
//				}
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
			CMD_GB2017 cmd_gb2017 = new CMD_GB2017();
			int index = param.getIntValue("index");
			if(index<0) return null;
			JSONObject ret = new JSONObject();
			if(param.containsKey("Config")) {
				PhaseStageDO phasestage = new PhaseStageDO();
				int begin = PhaseStageDO.MIN_INDEX;
				int end = PhaseStageDO.MAX_INDEX;
				if(param.containsKey("Begin"))begin = param.getIntValue("Begin");
				if(param.containsKey("End"))end = param.getIntValue("End");
//				for(int i=begin;i<=end;i++) {
//					JSONObject obj = cmd_gb2017.setData(PhaseStageComm.getAll(i), signalIP, wsClient);
//					if(obj!=null) {
//						PhaseStageComm.parseDataObject(i, phasestage, obj);
//					}
//				}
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
					JSONObject obj = cmd_gb2017.setData(PhaseStageComm.getStatus(), signalIP, wsClient);
					ret = PhaseStageComm.getAppStatusDataASFmt(obj);
				}else if(param.containsKey("Control")) {
					int begin=1, end=32;
					if(param.containsKey("begin")) begin = param.getIntValue("begin");
					if(param.containsKey("end")) end = param.getIntValue("end");
					JSONObject obj = cmd_gb2017.setData(PhaseStageComm.getControl(begin, end), signalIP, wsClient);
					ret = PhaseStageComm.getAppControlDataASFmt(obj);
				}else if(param.containsKey("Config")) {
					PhaseStageDO phasestage = new PhaseStageDO();
					for(int i=1;i<=64;i++) {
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
			CMD_GB2017 cmd_gb2017 = new CMD_GB2017();
			int index = param.getIntValue("index");
			if(index<0) return null;
			JSONObject ret = new JSONObject();
			if(param.containsKey("Config")) {
				PhaseSecurityDO phasesecurity = new PhaseSecurityDO();
				int begin = PhaseSecurityDO.MIN_INDEX;
				int end = PhaseSecurityDO.MAX_INDEX;
				if(param.containsKey("Begin"))begin = param.getIntValue("Begin");
				if(param.containsKey("End"))end = param.getIntValue("End");
//				for(int i=begin;i<=end;i++) {
//					JSONObject obj = cmd_gb2017.setData(PhaseSecurityComm.getAll(i), signalIP, wsClient);
//					if(obj!=null) {
//						PhaseSecurityComm.parseDataObject(i, phasesecurity, obj);
//					}
//				}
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
//				JSONObject obj = cmd_gb2017.setData(PhaseSecurityComm.getTableNumbers(), signalIP, wsClient);
//				JSONObject ret = new JSONObject();
//				//System.out.println("getPhaseSecurityInfoObject obj = "+obj);
//				if(obj!=null) {
//					ret = PhaseSecurityComm.getAppDataAsFmt(index, obj);
//				}
//				//System.out.println("getPhaseSecurityInfoObject ret = "+ret);
//				return ret;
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
			CMD_GB2017 cmd_gb2017 = new CMD_GB2017();
			int index = param.getIntValue("index");
			if(index<0) return null;
			JSONObject ret = new JSONObject();
			if(param.containsKey("Config")) {
				PriorityEmergencyDO priorityinfo = new PriorityEmergencyDO();
				int begin = PriorityEmergencyDO.MIN_INDEX;
				int end = PriorityEmergencyDO.MAX_INDEX;
				if(param.containsKey("Begin"))begin = param.getIntValue("Begin");
				if(param.containsKey("End"))end = param.getIntValue("End");
//				for(int i=begin;i<=end;i++) {
//					JSONObject obj = cmd_gb2017.setData(PriorityComm.getAll(i), signalIP, wsClient);
//					if(obj!=null) {
//						PriorityComm.parseDataObject(i, priorityinfo, obj);
//					}
//				}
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
			//System.out.println("getPriorityObject Exception = "+e.toString());
		}
		return null;
	}
	
	public static JSONObject getSchemeInfoObject(JSONObject param, String signalIP, WebSocketClientStart wsClient){
		// 获得Get OID 列表
		try {
			CMD_GB2017 cmd_gb2017 = new CMD_GB2017();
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
					JSONObject obj = cmd_gb2017.setData(SchemeInfoComm.getAll(i, last), signalIP, wsClient);// 读取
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
				//JSONObject ret = new JSONObject();
				//System.out.println("getPhaseInfoObject obj = "+obj);				
				if(param.containsKey("Status")) {
					ret.put("result", "DontSupportNow");//LightGroupComm.getAppStatusDataASFmt(obj);
				}else if(param.containsKey("Config")) {
					SchemeDO schemeinfo = new SchemeDO();
					for(int i=1;i<=128;i++) {
						JSONObject obj = cmd_gb2017.setData(SchemeInfoComm.getAll(i), signalIP, wsClient);
						if(obj!=null) {
							SchemeInfoComm.parseDataObject(i, schemeinfo, obj);
						}else break;
					}
					ret = SchemeInfoComm.getAppTotalDataAsFmt(schemeinfo, param);
				}else {
					JSONObject obj = cmd_gb2017.setData(SchemeInfoComm.getAll(param), signalIP, wsClient);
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
			CMD_GB2017 cmd_gb2017 = new CMD_GB2017();
			int index = param.getIntValue("index");
			if(index<0) return null;
			JSONObject ret = new JSONObject();
			if(param.containsKey("Config")) {
				TransportDO transportinfo = new TransportDO();
				int begin = TransportDO.MIN_INDEX;
				int end = TransportDO.MAX_INDEX;
				if(param.containsKey("Begin"))begin = param.getIntValue("Begin");
				if(param.containsKey("End"))end = param.getIntValue("End");
//				for(int i=begin;i<=end;i++) {
//					JSONObject obj = cmd_gb2017.setData(TransitionLimitationComm.getAll(i), signalIP, wsClient);
//					if(obj!=null) {
//						TransitionLimitationComm.parseDataObject(i, transportinfo, obj);
//					}
//				}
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
//				JSONObject obj = cmd_gb2017.setData(TransitionLimitationComm.getTableNumbers(), signalIP, wsClient);
//				JSONObject ret = new JSONObject();
//				//System.out.println("getTransitionLimitationObject obj = "+obj);
//				if(obj!=null) {
//					ret = DayPlanComm.getAppDataAsFmt(index, obj);
//				}
//				//System.out.println("getTransitionLimitationObject ret = "+ret);
//				return ret;
			}else if(index>100) {
				index -= 100; //System.out.println("getTransitionLimitationObject Set - "+index);
				cmd_gb2017.setTransaction(param);
				JSONObject obj = cmd_gb2017.setData(TransitionLimitationComm.setAppDataAsFmt(index, param), signalIP, wsClient);
				return obj;
			}else {
				JSONObject obj = cmd_gb2017.setData(TransitionLimitationComm.getAll(param), signalIP, wsClient);
				
				//System.out.println("getTransitionLimitationObject obj = "+obj);
	
				if(obj!=null) {
					ret = TransitionLimitationComm.getAppDataAsFmt(index, param, obj);
				}
				//System.out.println("getTransitionLimitationObject ret = "+ret);
				return ret;
			}
		}catch(Exception e) {
			//System.out.println("getTransitionLimitationObject Exception = "+e.toString());
		}
		return null;
	}
	
	public static JSONObject getDayplanInfoObject(JSONObject param, String signalIP, WebSocketClientStart wsClient){
		// 获得Get OID 列表
		try {
			CMD_GB2017 cmd_gb2017 = new CMD_GB2017();
			int index = param.getIntValue("index");
			if(index<0) return null;
			JSONObject ret = new JSONObject();
			if(param.containsKey("Config")) {
				DayplanDO dayplaninfo = new DayplanDO();
				int begin = DayplanDO.MIN_INDEX;
				int end = DayplanDO.MAX_INDEX;
				if(param.containsKey("Begin"))begin = param.getIntValue("Begin");
				if(param.containsKey("End"))end = param.getIntValue("End");
//				for(int i=begin;i<=end;i++) {
//					JSONObject obj = cmd_gb2017.setData(DayPlanComm.getAll(i), signalIP, wsClient);
//					if(obj!=null) {
//						DayPlanComm.parseDataObject(i, dayplaninfo, obj);
//					}
//				}
				for(int i=begin;i<=end;) {
					int last = end;
					if(i+DayplanDO.MAX_NUMS_READ <= (end)) last = i+DayplanDO.MAX_NUMS_READ-1;	// 确定一次读取的数量
					JSONObject obj = cmd_gb2017.setData(DayPlanComm.getAll(i, last), signalIP, wsClient);// 读取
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
				JSONObject obj = cmd_gb2017.setData(DayPlanComm.getAll(param), signalIP, wsClient);
				//JSONObject ret = new JSONObject();
				//System.out.println("getDayplanInfoObject obj = "+obj);
	
				if(obj!=null) {
					ret = DayPlanComm.getAppDataAsFmt(index, param, obj);
				}
				//System.out.println("getDayplanInfoObject ret = "+ret);
				return ret;
			}
		}catch(Exception e) {
			//System.out.println("getDayplanInfoObject Exception = "+e.toString());
		}
		return null;
	}
	public static JSONObject getScheduleInfoObject(JSONObject param, String signalIP, WebSocketClientStart wsClient){
		// 获得Get OID 列表
		try {
			CMD_GB2017 cmd_gb2017 = new CMD_GB2017();
			int index = param.getIntValue("index");
			if(index<0) return null;
			JSONObject ret = new JSONObject();
			if(param.containsKey("Config")) {
				ScheduleDO schedule = new ScheduleDO();
				int begin = ScheduleDO.MIN_INDEX;
				int end = ScheduleDO.MAX_INDEX;
				if(param.containsKey("Begin"))begin = param.getIntValue("Begin");
				if(param.containsKey("End"))end = param.getIntValue("End");
//				for(int i=begin;i<=end;i++) {
//					JSONObject obj = cmd_gb2017.setData(ScheduleComm.getAll(i), signalIP, wsClient);
//					if(obj!=null) {
//						ScheduleComm.parseDataObject(i, schedule, obj);
//					}
//				}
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
				
				//System.out.println("getScheduleInfoObject obj = "+obj);
	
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
			CMD_GB2017 cmd_gb2017 = new CMD_GB2017();
			int index = param.getIntValue("index");
			if(index<0) return null;
			if(index==0) {
				return null;
//				JSONObject obj = cmd_gb2017.setData(RunningStatusComm.getTableNumbers(), signalIP, wsClient);
//				JSONObject ret = new JSONObject();
//				//System.out.println("getRunningStatusObject obj = "+obj);
//				if(obj!=null) {
//					ret = RunningStatusComm.getAppDataAsFmt(index, obj);
//				}
//				//System.out.println("getRunningStatusObject ret = "+ret);
//				return ret;
			}else if(index>100) {	// 设置时间
				index -= 100; //System.out.println("getRunningStatusObject Set - "+index);
				cmd_gb2017.setTransaction(param);
				JSONObject obj = cmd_gb2017.setData(RunningStatusComm.setAppDataAsFmt(index, param), signalIP, wsClient);
				return obj;
			}else {
				JSONObject obj = null;
				JSONArray array = null;
				if(param.containsKey("configItems")) {
					array = param.getJSONArray("configItems");
					obj = cmd_gb2017.setData(RunningStatusComm.getItemsAsReq(index, array), signalIP, wsClient);
				}else{
					obj = cmd_gb2017.setData(RunningStatusComm.getAll(index), signalIP, wsClient);
				}
				JSONObject ret = new JSONObject();
				//System.out.println("getRunningStatusObject obj = "+obj);
	
				if(obj!=null) {
					if(array!=null) {
						ret = RunningStatusComm.getAppDataAsFmt(index, param, obj, array);
					}else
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
			CMD_GB2017 cmd_gb2017 = new CMD_GB2017();
			int index = param.getIntValue("index");
			if(index<0) return null;
			if(index==0) {
				JSONObject obj = cmd_gb2017.setData(TrafficDataComm.getRealtimeNumbers(), signalIP, wsClient);
				JSONObject ret = new JSONObject();
				//System.out.println("getTrafficDataObject obj = "+obj);
				if(obj!=null) {
					ret = TrafficDataComm.getAppDataAsFmt(index, param, obj);
				}
				//System.out.println("getTrafficDataObject ret = "+ret);
				return ret;
			}else if(index>100) {	// 不支持设置
//				index -= 100; //System.out.println("getRunningStatusObject Set - "+index);
//				JSONObject obj = cmd_gb2017.setData(RunningStatusComm.setAppDataAsFmt(index, param), signalIP, wsClient);
				return null;
			}else {
				JSONObject obj = cmd_gb2017.setData(TrafficDataComm.getAll(param), signalIP, wsClient);
				JSONObject ret = new JSONObject();
				//System.out.println("getTrafficDataObject obj = "+obj);
	
				if(obj!=null) {
					ret = TrafficDataComm.getAppDataAsFmt(index, param, obj);
				}
				//System.out.println("getTrafficDataObject ret = "+ret);
				return ret;
			}
		}catch(Exception e) {
			//System.out.println("getTrafficDataObject Exception = "+e.toString());
		}
		return null;
	}
	
	public static JSONObject getAlarmDataObject(JSONObject param, String signalIP, WebSocketClientStart wsClient){
		// 获得Get OID 列表
		try {
			CMD_GB2017 cmd_gb2017 = new CMD_GB2017();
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

//				index -= 100; //System.out.println("getRunningStatusObject Set - "+index);
//				JSONObject obj = cmd_gb2017.setData(RunningStatusComm.setAppDataAsFmt(index, param), signalIP, wsClient);
				//return null;
			}else {
				if(index == 10) {
					CMD_GB2017_DoorImage cmd_doorImage = new CMD_GB2017_DoorImage();
					return cmd_doorImage.setData(param, signalIP, wsClient);					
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
			CMD_GB2017 cmd_gb2017 = new CMD_GB2017();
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
//				index -= 100; //System.out.println("getRunningStatusObject Set - "+index);
//				JSONObject obj = cmd_gb2017.setData(RunningStatusComm.setAppDataAsFmt(index, param), signalIP, wsClient);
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
			//System.out.println("getPhaseInfoObject Exception = "+e.toString());
		}
		return null;
	}
	
	public static JSONObject getCenterControlObject(JSONObject param, String signalIP, WebSocketClientStart wsClient){
		// 获得Get OID 列表
		try {
			CMD_GB2017 cmd_gb2017 = new CMD_GB2017();
			int index = param.getIntValue("index");
			if(index<0) return null;
			if(index==0) {
				return null;
//				JSONObject obj = cmd_gb2017.setData(CenterControlComm.getTableNumbers(), signalIP, wsClient);
//				JSONObject ret = new JSONObject();
//				//System.out.println("getCenterControlObject obj = "+obj);
//				if(obj!=null) {
//					ret = CenterControlComm.getAppDataAsFmt(index, obj);
//				}
//				//System.out.println("getCenterControlObject ret = "+ret);
//				return ret;
			}else if(index>100) {	
				index -= 100; //System.out.println("getCenterControlObject Set - "+index);
				cmd_gb2017.setTransaction(param);
				JSONObject obj = cmd_gb2017.setData(CenterControlComm.setAppDataAsFmt(index, param), signalIP, wsClient);
				return obj;
			}else {
				JSONObject obj = cmd_gb2017.setData(CenterControlComm.getAll(index), signalIP, wsClient);
				JSONObject ret = new JSONObject();
				//System.out.println("getCenterControlObject obj = "+obj);
	
				if(obj!=null) {
					ret = CenterControlComm.getAppDataAsFmt(index, obj);
				}
				//System.out.println("getCenterControlObject ret = "+ret);
				return ret;
			}
		}catch(Exception e) {
			//System.out.println("getPhaseInfoObject Exception = "+e.toString());
		}
		return null;
	}
	
	public static JSONObject getLaneInfoObject(JSONObject param, String signalIP, WebSocketClientStart wsClient){
		// 获得Get OID 列表
		try {
			CMD_GB2017 cmd_gb2017 = new CMD_GB2017();
			int index = param.getIntValue("index");
			if(index<0) return null;
			JSONObject ret = new JSONObject();
			if(param.containsKey("Config")) {
				LaneDO lane = new LaneDO();
				int begin = LaneDO.MIN_INDEX;
				int end = LaneDO.MAX_INDEX;
				if(param.containsKey("Begin"))begin = param.getIntValue("Begin");
				if(param.containsKey("End"))end = param.getIntValue("End");
//				for(int i=begin;i<=end;i++) {
//					JSONObject obj = cmd_gb2017.setData(LaneInfoComm.getAll(i), signalIP, wsClient);
//					if(obj!=null) {
//						LaneInfoComm.parseDataObject(i, lane, obj);
//					}
//				}
				for(int i=begin;i<=end;) {
					int last = end;
					if(i+LaneDO.MAX_NUMS_READ <= (end)) last = i+LaneDO.MAX_NUMS_READ-1;	// 确定一次读取的数量
					JSONObject obj = cmd_gb2017.setData(LaneInfoComm.getAll(i, last), signalIP, wsClient);// 读取
					if(obj!=null) {
						LaneInfoComm.parseDataObject(i, last, lane, obj); // 解析
					}
					i=last+1;	// 设置下一个起点
				}
				ret = LaneInfoComm.getAppTotalDataAsFmt(lane, param);
				return ret;
			}else if(index==0) {
				JSONObject obj = cmd_gb2017.setData(LaneInfoComm.getTableNumbers(), signalIP, wsClient);
				//JSONObject ret = new JSONObject();
				//System.out.println("getLaneInfoObject obj = "+obj);
				if(obj!=null) {
					ret = LaneInfoComm.getAppDataAsFmt(index, param, obj);
				}
				//System.out.println("getLaneInfoObject ret = "+ret);
				return ret;
			}else if(index>100) {	
				index -= 100; //System.out.println("getLaneInfoObject Set - "+index);
				
				if(param.containsKey("rows")) {
					LaneDO lane = new LaneDO();
					//
					JSONArray array = param.getJSONArray("rows");
					JSONObject obj = new JSONObject();
					if(LaneInfoComm.setAppDataPhaseRowMode(lane, array)==1) {
						for(int i=0;i<8;i++) {
							if(i==0) {
								obj.put("Transaction", "Open");
								cmd_gb2017.setTransaction(obj);
							}else if(i==7) {
								obj.put("Transaction", "Close");
								cmd_gb2017.setTransaction(obj);
							}else {
								obj.put("Transaction", "None");
								cmd_gb2017.setTransaction(obj);
							}
							
							ret = cmd_gb2017.setData(LaneInfoComm.getConfigItems(i, 16, lane), signalIP, wsClient);
						}
					}
					return ret;
				}
				
				
				cmd_gb2017.setTransaction(param);
				JSONObject obj = cmd_gb2017.setData(LaneInfoComm.setAppDataAsFmt(index, param), signalIP, wsClient);
				return obj;
			}else {				
				//JSONObject ret = new JSONObject();
				//System.out.println("getLaneInfoObject obj = "+obj);
				if(param.containsKey("Config")) {
					LaneDO lane = new LaneDO();
					for(int i=1;i<=128;i++) {
						JSONObject obj = cmd_gb2017.setData(LaneInfoComm.getAll(i), signalIP, wsClient);
						if(obj!=null) {
							LaneInfoComm.parseDataObject(i, lane, obj);
						}else break;
					}
					ret = LaneInfoComm.getAppTotalDataAsFmt(lane, param);
					//ret = LaneInfoComm.getAppConfigDataASFmt(param, obj);
				}else {
					JSONObject obj = cmd_gb2017.setData(LaneInfoComm.getAll(param), signalIP, wsClient);
					ret = LaneInfoComm.getAppDataAsFmt(index, param, obj);
				}
				
				//System.out.println("getLaneInfoObject ret = "+ret);
				return ret;
			}
		}catch(Exception e) {
			//System.out.println("getLaneInfoObject Exception = "+e.toString());
		}
		return null;
	}
	public static JSONObject getDetectorExInfoObject(JSONObject param, String signalIP, WebSocketClientStart wsClient){
		// 获得Get OID 列表
		try {
			CMD_GB2017 cmd_gb2017 = new CMD_GB2017();
			int index = param.getIntValue("index");
			if(index<0) return null;
			JSONObject ret = new JSONObject();
			if(param.containsKey("Config")) {
				DetectorInfoExDO detectorExInfo = new DetectorInfoExDO();
				int begin = DetectorInfoExDO.MIN_INDEX;
				int end = DetectorInfoExDO.MAX_INDEX;
				if(param.containsKey("Begin"))begin = param.getIntValue("Begin");
				if(param.containsKey("End"))end = param.getIntValue("End");
//				for(int i=begin;i<=end;i++) {
//					JSONObject obj = cmd_gb2017.setData(DetectorInfoExComm.getAll(i), signalIP, wsClient);
//					if(obj!=null) {
//						DetectorInfoExComm.parseDataObject(i, detectorExInfo, obj);
//					}
//				}
				for(int i=begin;i<=end;) {
					int last = end;
					if(i+DetectorInfoExDO.MAX_NUMS_READ <= (end)) last = i+DetectorInfoExDO.MAX_NUMS_READ-1;	// 确定一次读取的数量
					JSONObject obj = cmd_gb2017.setData(DetectorInfoExComm.getAll(i, last), signalIP, wsClient);// 读取
					if(obj!=null) {
						DetectorInfoExComm.parseDataObject(i, last, detectorExInfo, obj); // 解析
					}
					i=last+1;	// 设置下一个起点
				}
				ret = DetectorInfoExComm.getAppTotalDataAsFmt(detectorExInfo, param);
				return ret;
			}else if(index==0) {
				JSONObject obj = cmd_gb2017.setData(DetectorInfoComm.getTableNumbers(), signalIP, wsClient);
				
				if(obj!=null) {
					ret = DetectorInfoComm.getAppDataAsFmt(index, param, obj);
				}
				return ret;
			}else if(index>100) {	
				index -= 100; //System.out.println("getDetectorExInfoObject Set - "+index);
				cmd_gb2017.setTransaction(param);
				JSONObject obj = cmd_gb2017.setData(DetectorInfoExComm.setAppDataAsFmt(index, param), signalIP, wsClient);
				return obj;
			}else {				
				//JSONObject ret = new JSONObject();
				//System.out.println("getDetectorExInfoObject obj = "+obj);
				if(param.containsKey("Config")) {
					DetectorInfoExDO detectorExInfo = new DetectorInfoExDO();
					for(int i=1;i<=128;i++) {
						JSONObject obj = cmd_gb2017.setData(DetectorInfoExComm.getAll(i), signalIP, wsClient);
						if(obj!=null) {
							DetectorInfoExComm.parseDataObject(i, detectorExInfo, obj);
						}else break;
					}
					ret = DetectorInfoExComm.getAppTotalDataAsFmt(detectorExInfo, param);
				}else {
					JSONObject obj = cmd_gb2017.setData(DetectorInfoExComm.getAll(param), signalIP, wsClient);
					if(obj!=null) {
						ret = DetectorInfoExComm.getAppDataAsFmt(index, param, obj);
					}
				}
				//System.out.println("getDetectorExInfoObject ret = "+ret);
				return ret;
			}
		}catch(Exception e) {
			//System.out.println("getDetectorExInfoObject Exception = "+e.toString());
		}
		return null;
	}
	public static JSONObject getPhaseListInfoObject(JSONObject param, String signalIP, WebSocketClientStart wsClient){
		// 获得Get OID 列表
		try {
			CMD_GB2017 cmd_gb2017 = new CMD_GB2017();
			int index = param.getIntValue("index");
			if(index<0) return null;
			JSONObject ret = new JSONObject();
			if(param.containsKey("Config")) {
				PhaseListDO phaselist = new PhaseListDO();
				int begin = PhaseListDO.MIN_INDEX;
				int end = PhaseListDO.MAX_INDEX;
				if(param.containsKey("Begin"))begin = param.getIntValue("Begin");
				if(param.containsKey("End"))end = param.getIntValue("End");
//				for(int i=begin;i<=end;i++) {
//					JSONObject obj = cmd_gb2017.setData(PhaseListComm.getAll(i), signalIP, wsClient);
//					if(obj!=null) {
//						PhaseListComm.parseDataObject(i, phaselist, obj);
//					}
//				}
				for(int i=begin;i<=end;) {
					int last = end;
					if(i+PhaseListDO.MAX_NUMS_READ <= (end)) last = i+PhaseListDO.MAX_NUMS_READ-1;	// 确定一次读取的数量
					JSONObject obj = cmd_gb2017.setData(PhaseListComm.getAll(i, last), signalIP, wsClient);// 读取
					if(obj!=null) {
						PhaseListComm.parseDataObject(i, last, phaselist, obj); // 解析
					}
					i=last+1;	// 设置下一个起点
				}
				ret = PhaseListComm.getAppTotalDataAsFmt(phaselist, param);
				return ret;
			}else if(index==0) {
				JSONObject obj = cmd_gb2017.setData(PhaseListComm.getTableNumbers(), signalIP, wsClient);
				
				//System.out.println("getPhaseListInfoObject obj = "+obj);
				if(obj!=null) {
					ret = PhaseListComm.getAppDataAsFmt(index, param, obj);
				}
				//System.out.println("getPhaseListInfoObject ret = "+ret);
				return ret;
			}else if(index>100) {	
				index -= 100; //System.out.println("getPhaseListInfoObject Set - "+index);
				cmd_gb2017.setTransaction(param);
				JSONObject obj = cmd_gb2017.setData(PhaseListComm.setAppDataAsFmt(index, param), signalIP, wsClient);
				return obj;
			}else {
				JSONObject obj = cmd_gb2017.setData(PhaseListComm.getAll(param), signalIP, wsClient);
				//JSONObject ret = new JSONObject();
				//System.out.println("getPhaseListInfoObject obj = "+obj);
	
				if(obj!=null) {
					ret = PhaseListComm.getAppDataAsFmt(index, param, obj);
				}
				//System.out.println("getPhaseListInfoObject ret = "+ret);
				return ret;
			}
		}catch(Exception e) {
			//System.out.println("getPhaseListInfoObject Exception = "+e.toString());
		}
		return null;
	}
	public static JSONObject getOverlapPhaseInfoObject(JSONObject param, String signalIP, WebSocketClientStart wsClient){
		// 获得Get OID 列表
		try {
			CMD_GB2017 cmd_gb2017 = new CMD_GB2017();
			int index = param.getIntValue("index");
			if(index<0) return null;
			JSONObject ret = new JSONObject();
			if(param.containsKey("Config")) {
				OverlapPhaseDO overlap = new OverlapPhaseDO();
				int begin = OverlapPhaseDO.MIN_INDEX;
				int end = OverlapPhaseDO.MAX_INDEX;
				if(param.containsKey("Begin"))begin = param.getIntValue("Begin");
				if(param.containsKey("End"))end = param.getIntValue("End");
//				for(int i=begin;i<=end;i++) {
//					JSONObject obj = cmd_gb2017.setData(OverlapPhaseComm.getAll(i), signalIP, wsClient);
//					if(obj!=null) {
//						OverlapPhaseComm.parseDataObject(i, overlap, obj);
//					}
//				}
				for(int i=begin;i<=end;) {
					int last = end;
					if(i+OverlapPhaseDO.MAX_NUMS_READ <= (end)) last = i+OverlapPhaseDO.MAX_NUMS_READ-1;	// 确定一次读取的数量
					JSONObject obj = cmd_gb2017.setData(OverlapPhaseComm.getAll(i, last), signalIP, wsClient);// 读取
					if(obj!=null) {
						OverlapPhaseComm.parseDataObject(i, last, overlap, obj); // 解析
					}
					i=last+1;	// 设置下一个起点
				}
				ret = OverlapPhaseComm.getAppTotalDataAsFmt(overlap, param);
				return ret;
			}else if(index==0) {
				JSONObject obj = cmd_gb2017.setData(OverlapPhaseComm.getTableNumbers(), signalIP, wsClient);
				
				//System.out.println("getOverlapPhaseInfoObject obj = "+obj);
				if(obj!=null) {
					ret = OverlapPhaseComm.getAppDataAsFmt(index, param, obj);
				}
				//System.out.println("getOverlapPhaseInfoObject ret = "+ret);
				return ret;
			}else if(index>100) {	
				index -= 100; //System.out.println("getOverlapPhaseInfoObject Set - "+index);
				cmd_gb2017.setTransaction(param);
				JSONObject obj = cmd_gb2017.setData(OverlapPhaseComm.setAppDataAsFmt(index, param), signalIP, wsClient);
				return obj;
			}else {
				JSONObject obj = cmd_gb2017.setData(OverlapPhaseComm.getAll(param), signalIP, wsClient);
				//System.out.println("getOverlapPhaseInfoObject obj = "+obj);
				if(obj!=null) {
					ret = OverlapPhaseComm.getAppDataAsFmt(index, param, obj);
				}
				//System.out.println("getOverlapPhaseInfoObject ret = "+ret);
				return ret;
			}
		}catch(Exception e) {
			//System.out.println("getOverlapPhaseInfoObject Exception = "+e.toString());
		}
		return null;
	}
	public static JSONObject getG4InfoObject(JSONObject param, String signalIP, WebSocketClientStart wsClient){
		// 获得Get OID 列表
		try {
			CMD_GB2017 cmd_gb2017 = new CMD_GB2017();
			int index = param.getIntValue("index");
			if(index<0) return null;
			JSONObject ret = new JSONObject();
			if(param.containsKey("Config")) {
				G4InfoDO g4info = new G4InfoDO();
				int begin = G4InfoDO.MIN_INDEX;
				int end = G4InfoDO.MAX_INDEX;
				if(param.containsKey("Begin"))begin = param.getIntValue("Begin");
				if(param.containsKey("End"))end = param.getIntValue("End");
				for(int i=begin;i<=end;i++) {
					JSONObject obj = cmd_gb2017.setData(G4InfoComm.getAll(i), signalIP, wsClient);
					if(obj!=null) {
						G4InfoComm.parseDataObject(i, g4info, obj);
					}
				}
				ret = G4InfoComm.getAppTotalDataAsFmt(index, g4info, param);
				return ret;
			}else if(index==0) {
				JSONObject obj = cmd_gb2017.setData(G4InfoComm.getTableNumbers(), signalIP, wsClient);			
				//System.out.println("getG4InfoObject obj = "+obj);
				if(obj!=null) {
					ret = G4InfoComm.getAppDataAsFmt(index, param, obj);
				}
				//System.out.println("getG4InfoObject ret = "+ret);
				return ret;
			}else if(index>100) {	
				index -= 100; //System.out.println("getG4InfoObject Set - "+index);
				cmd_gb2017.setTransaction(param);
				JSONObject obj = cmd_gb2017.setData(G4InfoComm.setAppDataAsFmt(index, param), signalIP, wsClient);
				return obj;
			}else {
				JSONObject obj = cmd_gb2017.setData(G4InfoComm.getAll(param), signalIP, wsClient);
				//JSONObject ret = new JSONObject();
				//System.out.println("getG4InfoObject obj = "+obj);
	
				if(obj!=null) {
					ret = G4InfoComm.getAppDataAsFmt(index, param, obj);
				}
				//System.out.println("getG4InfoObject ret = "+ret);
				return ret;
			}
		}catch(Exception e) {
			//System.out.println("getG4InfoObject Exception = "+e.toString());
		}
		return null;
	}
	public static JSONObject getLightnessObject(JSONObject param, String signalIP, WebSocketClientStart wsClient){
		// 获得Get OID 列表
		try {
			CMD_GB2017 cmd_gb2017 = new CMD_GB2017();
			int index = param.getIntValue("index");
			if(index<0) return null;
			JSONObject ret = new JSONObject();
			if(param.containsKey("Config")) {
				LightnessDO lightness = new LightnessDO();
				int begin = LightnessDO.MIN_INDEX;
				int end = LightnessDO.MAX_INDEX;
				if(param.containsKey("Begin"))begin = param.getIntValue("Begin");
				if(param.containsKey("End"))end = param.getIntValue("End");
//				for(int i=begin;i<=end;i++) {
//					JSONObject obj = cmd_gb2017.setData(LightnessComm.getAll(i), signalIP, wsClient);
//					if(obj!=null) {
//						LightnessComm.parseDataObject(i, lightness, obj);
//					}
//				}
				for(int i=begin;i<=end;) {
					int last = end;
					if(i+LightnessDO.MAX_NUMS_READ <= (end)) last = i+LightnessDO.MAX_NUMS_READ-1;	// 确定一次读取的数量
					JSONObject obj = cmd_gb2017.setData(LightnessComm.getAll(i, last), signalIP, wsClient);// 读取
					if(obj!=null) {
						LightnessComm.parseDataObject(i, last, lightness, obj); // 解析
					}
					i=last+1;	// 设置下一个起点
				}
				ret = LightnessComm.getAppTotalDataAsFmt(lightness, param);
				return ret;
			}else if(index==0) {
				JSONObject obj = cmd_gb2017.setData(LightnessComm.getTableNumbers(), signalIP, wsClient);
				
				//System.out.println("getLightnessObject obj = "+obj);
				if(obj!=null) {
					ret = LightnessComm.getAppDataAsFmt(index, param, obj);
				}
				//System.out.println("getLightnessObject ret = "+ret);
				return ret;
			}else if(index>100) {	
				index -= 100; //System.out.println("getLightnessObject Set - "+index);
				cmd_gb2017.setTransaction(param);
				JSONObject obj = cmd_gb2017.setData(LightnessComm.setAppDataAsFmt(index, param), signalIP, wsClient);
				return obj;
			}else {
				JSONObject obj = cmd_gb2017.setData(LightnessComm.getAll(param), signalIP, wsClient);
				//JSONObject ret = new JSONObject();
				//System.out.println("getLightnessObject obj = "+obj);
	
				if(obj!=null) {
					ret = LightnessComm.getAppDataAsFmt(index, param, obj);
				}
				//System.out.println("getLightnessObject ret = "+ret);
				return ret;
			}
		}catch(Exception e) {
			//System.out.println("getLightnessObject Exception = "+e.toString());
		}
		return null;
	}
	public static JSONObject getVMSInfoObject(JSONObject param, String signalIP, WebSocketClientStart wsClient){
		// 获得Get OID 列表
		try {
			CMD_GB2017 cmd_gb2017 = new CMD_GB2017();
			int index = param.getIntValue("index");
			if(index<0) return null;
			JSONObject ret = new JSONObject();
			if(param.containsKey("Config")) {
				VariableMessageSign2DO vmsinfo = new VariableMessageSign2DO();
				int begin = VariableMessageSign2DO.MIN_INDEX;
				int end = VariableMessageSign2DO.MAX_INDEX;
				if(param.containsKey("Begin"))begin = param.getIntValue("Begin");
				if(param.containsKey("End"))end = param.getIntValue("End");
//				for(int i=begin;i<=end;i++) {
//					JSONObject obj = cmd_gb2017.setData(VariableMessageSignComm.getAll(i), signalIP, wsClient);
//					if(obj!=null) {
//						VariableMessageSignComm.parseDataObject(i, vmsinfo, obj);
//					}
//				}
				for(int i=begin;i<=end;) {
					int last = end;
					if(i+VariableMessageSign2DO.MAX_NUMS_READ <= (end)) last = i+VariableMessageSign2DO.MAX_NUMS_READ-1;	// 确定一次读取的数量,i不是从0开始的
					JSONObject obj = cmd_gb2017.setData(VariableMessageSignComm.getAll(i, last), signalIP, wsClient);// 读取
					if(obj!=null) {
						VariableMessageSignComm.parseDataObject(i, last, vmsinfo, obj); // 解析
					}
					i=last+1;	// 设置下一个起点
				}
				ret = VariableMessageSignComm.getAppTotalDataAsFmt(vmsinfo, param);
				return ret;
			}else if(index==0) {
				JSONObject obj = cmd_gb2017.setData(VariableMessageSignComm.getTableNumbers(), signalIP, wsClient);
				
				//System.out.println("getVMSInfoObject obj = "+obj);
				if(obj!=null) {
					ret = VariableMessageSignComm.getAppDataAsFmt(index, param, obj);
				}
				//System.out.println("getVMSInfoObject ret = "+ret);
				return ret;
			}else if(index>100) {	
				index -= 100; //System.out.println("getVMSInfoObject Set - "+index);
				cmd_gb2017.setTransaction(param);
				JSONObject obj = cmd_gb2017.setData(VariableMessageSignComm.setAppDataAsFmt(index, param), signalIP, wsClient);
				return obj;
			}else {
				JSONObject obj = cmd_gb2017.setData(VariableMessageSignComm.getAll(param), signalIP, wsClient);
				//JSONObject ret = new JSONObject();
				//System.out.println("getVMSInfoObject obj = "+obj);
	
				if(obj!=null) {
					ret = VariableMessageSignComm.getAppDataAsFmt(index, param, obj);
				}
				//System.out.println("getVMSInfoObject ret = "+ret);
				return ret;
			}
		}catch(Exception e) {
			//System.out.println("getVMSInfoObject Exception = "+e.toString());
		}
		return null;
	}
	public static JSONObject getBRTInfoObject(JSONObject param, String signalIP, WebSocketClientStart wsClient){
		// 获得Get OID 列表
		try {
			CMD_GB2017 cmd_gb2017 = new CMD_GB2017();
			int index = param.getIntValue("index");
			if(index<0) return null;
			JSONObject ret = new JSONObject();
			if(param.containsKey("Config")) {
				BRTInfoDO brtinfo = new BRTInfoDO();
				int begin = BRTInfoDO.MIN_INDEX;
				int end = BRTInfoDO.MAX_INDEX;
				if(param.containsKey("Begin"))begin = param.getIntValue("Begin");
				if(param.containsKey("End"))end = param.getIntValue("End");
//				for(int i=begin;i<=end;i++) {
//					JSONObject obj = cmd_gb2017.setData(BRTInfoComm.getAll(i), signalIP, wsClient);
//					if(obj!=null) {
//						BRTInfoComm.parseDataObject(i, brtinfo, obj);
//					}
//				}
				for(int i=begin;i<=end;) {
					int last = end;
					if(i+BRTInfoDO.MAX_NUMS_READ <= (end)) last = i+BRTInfoDO.MAX_NUMS_READ-1;	// 确定一次读取的数量
					JSONObject obj = cmd_gb2017.setData(BRTInfoComm.getAll(i, last), signalIP, wsClient);// 读取
					if(obj!=null) {
						BRTInfoComm.parseDataObject(i, last, brtinfo, obj); // 解析
					}
					i=last+1;	// 设置下一个起点
				}
				ret = BRTInfoComm.getAppTotalDataAsFmt(brtinfo, param);
				return ret;
			}else if(index==0) {
				JSONObject obj = cmd_gb2017.setData(BRTInfoComm.getTableNumbers(), signalIP, wsClient);
				//JSONObject ret = new JSONObject();
				//System.out.println("getBRTInfoObject obj = "+obj);
				if(obj!=null) {
					ret = BRTInfoComm.getAppDataAsFmt(index, param, obj);
				}
				//System.out.println("getBRTInfoObject ret = "+ret);
				return ret;
			}else if(index>100) {	
				index -= 100; //System.out.println("getBRTInfoObject Set - "+index);
				cmd_gb2017.setTransaction(param);
				JSONObject obj = cmd_gb2017.setData(BRTInfoComm.setAppDataAsFmt(index, param), signalIP, wsClient);
				return obj;
			}else {
				JSONObject obj = cmd_gb2017.setData(BRTInfoComm.getAll(param), signalIP, wsClient);
				
				//System.out.println("getBRTInfoObject obj = "+obj);
	
				if(obj!=null) {
					ret = BRTInfoComm.getAppDataAsFmt(index, param, obj);
				}
				//System.out.println("getBRTInfoObject ret = "+ret);
				return ret;
			}
		}catch(Exception e) {
			//System.out.println("getBRTInfoObject Exception = "+e.toString());
		}
		return null;
	}
	public static JSONObject getPhaseExtendObject(JSONObject param, String signalIP, WebSocketClientStart wsClient){
		// 获得Get OID 列表
		try {
			CMD_GB2017 cmd_gb2017 = new CMD_GB2017();
			int index = param.getIntValue("index");
			if(index<0) return null;
			JSONObject ret = new JSONObject();
			if(param.containsKey("Config")) {
				PhaseExtendDO phaseextinfo = new PhaseExtendDO();
				int begin = PhaseExtendDO.MIN_INDEX;
				int end = PhaseExtendDO.MAX_INDEX;
				if(param.containsKey("Begin"))begin = param.getIntValue("Begin");
				if(param.containsKey("End"))end = param.getIntValue("End");
//				for(int i=begin;i<=end;i++) {
//					JSONObject obj = cmd_gb2017.setData(PhaseExtendComm.getAll(i), signalIP, wsClient);
//					if(obj!=null) {
//						PhaseExtendComm.parseDataObject(i, phaseextinfo, obj);
//					}
//				}
				for(int i=begin;i<=end;) {
					int last = end;
					if(i+PhaseExtendDO.MAX_NUMS_READ <= (end)) last = i+PhaseExtendDO.MAX_NUMS_READ-1;	// 确定一次读取的数量
					JSONObject obj = cmd_gb2017.setData(PhaseExtendComm.getAll(i, last), signalIP, wsClient);// 读取
					if(obj!=null) {
						PhaseExtendComm.parseDataObject(i, last, phaseextinfo, obj); // 解析
					}
					i=last+1;	// 设置下一个起点
				}
				ret = PhaseExtendComm.getAppTotalDataAsFmt(phaseextinfo, param);
				return ret;
			}else if(index==0) {
				JSONObject obj = cmd_gb2017.setData(PhaseInfoComm.getTableNumbers(), signalIP, wsClient);				
				//System.out.println("getPhaseInfobject obj = "+obj);
				if(obj!=null) {
					ret = PhaseInfoComm.getAppDataAsFmt(index, param, obj);
				}
				//System.out.println("getPhaseInfobject ret = "+ret);
				return ret;
			}else if(index>100) {	
				index -= 100; //System.out.println("getPhaseExtendObject Set - "+index);
				cmd_gb2017.setTransaction(param);
				JSONObject obj = cmd_gb2017.setData(PhaseExtendComm.setAppDataAsFmt(index, param), signalIP, wsClient);
				return obj;
			}else {
				JSONObject obj = null;
				if(param.containsKey("Status")) {
					obj = cmd_gb2017.setData(PhaseExtendComm.getAllCountDown(param.getJSONArray("phases")), signalIP, wsClient);
				}else obj = cmd_gb2017.setData(PhaseExtendComm.getAll(param), signalIP, wsClient);
				//JSONObject obj = cmd_gb2017.setData(PhaseExtendComm.getAll(param), signalIP, wsClient);
				//JSONObject ret = new JSONObject();
				//System.out.println("getPhaseExtendObject obj = "+obj);
	
				if(obj!=null) {
					if(param.containsKey("Status")) {
						ret = PhaseExtendComm.getCountDownDataAsFmt(obj);
					}else {
						ret = PhaseExtendComm.getAppDataAsFmt(index, param, obj);
					}
				}
				//System.out.println("getPhaseExtendObject ret = "+ret);
				return ret;
			}
		}catch(Exception e) {
			//System.out.println("getPhaseExtendObject Exception = "+e.toString());
		}
		return null;
	}
	public static JSONObject getStrategyInfoObject(JSONObject param, String signalIP, WebSocketClientStart wsClient){
		// 获得Get OID 列表
		try {
			CMD_GB2017 cmd_gb2017 = new CMD_GB2017();
			int index = param.getIntValue("index");
			if(index<=0) return null;
			if(index>100) {	
				index -= 100; //System.out.println("getStrategyInfoObject Set - "+index);
				cmd_gb2017.setTransaction(param);
				JSONObject obj = cmd_gb2017.setData(StrategyComm.setAppDataAsFmt(index, param), signalIP, wsClient);
				return obj;
			}else {
				JSONObject obj = cmd_gb2017.setData(StrategyComm.getAll(index), signalIP, wsClient);
				JSONObject ret = new JSONObject();
				//System.out.println("getStrategyInfoObject obj = "+obj);
	
				if(obj!=null) {
					ret = StrategyComm.getAppDataAsFmt(index, obj);
				}
				//System.out.println("getStrategyInfoObject ret = "+ret);
				return ret;
			}
		}catch(Exception e) {
			//System.out.println("getStrategyInfoObject Exception = "+e.toString());
		}
		return null;
	}
	public static JSONObject getPriorityExObject(JSONObject param, String signalIP, WebSocketClientStart wsClient){
		// 获得Get OID 列表
		try {
			CMD_GB2017 cmd_gb2017 = new CMD_GB2017();
			int index = param.getIntValue("index");
			if(index<0) return null;
			JSONObject ret = new JSONObject();
			if(param.containsKey("Config")) {
				PriorityEmergencyExdDO priorityinfo = new PriorityEmergencyExdDO();
				int begin = PriorityEmergencyExdDO.MIN_INDEX;
				int end = PriorityEmergencyExdDO.MAX_INDEX;
				if(param.containsKey("Begin"))begin = param.getIntValue("Begin");
				if(param.containsKey("End"))end = param.getIntValue("End");
				for(int i=begin;i<=end;i++) {
					JSONObject obj = cmd_gb2017.setData(PriorityExComm.getAll(i), signalIP, wsClient);
					if(obj!=null) {
						PriorityExComm.parseDataObject(i, priorityinfo, obj);
					}
				}
				ret = PriorityExComm.getAppTotalDataAsFmt(index, priorityinfo, param);
				return ret;
			}else if(index==0) {
				JSONObject obj = cmd_gb2017.setData(PriorityExComm.getPriorityEmergencyTableNumbers(), signalIP, wsClient);				
				//System.out.println("getPriorityExObject obj = "+obj);
				if(obj!=null) {
					ret = PriorityExComm.getAppDataAsFmt(index, param, obj);
				}
				//System.out.println("getPriorityExObject ret = "+ret);
				return ret;
			}else if(index>100) {	
				index -= 100; //System.out.println("getPriorityExObject Set - "+index);
				cmd_gb2017.setTransaction(param);
				JSONObject obj = cmd_gb2017.setData(PriorityExComm.setAppDataAsFmt(index, param), signalIP, wsClient);
				return obj;
			}else {
				JSONObject obj = cmd_gb2017.setData(PriorityExComm.getAll(index, param), signalIP, wsClient);
				//JSONObject ret = new JSONObject();
				//System.out.println("getPriorityExObject obj = "+obj);
	
				if(obj!=null) {
					ret = PriorityExComm.getAppDataAsFmt(index, param, obj);
				}
				//System.out.println("getPriorityExObject ret = "+ret);
				return ret;
			}
		}catch(Exception e) {
			//System.out.println("getPriorityExObject Exception = "+e.toString());
		}
		return null;
	}
	public static JSONObject getDataTableActionObject(JSONObject param, String signalIP, WebSocketClientStart wsClient){
		// 获得Get OID 列表
		System.out.println("getDataTableActionObject");
		try {
			CMD_GB2017 cmd_gb2017 = new CMD_GB2017();
			int index = param.getIntValue("index");
			if(index<=0) {
				if(index == -1) {
					System.out.println("getDataTableActionObject");
					CMD_GB2017_PhaseDatasHistory phaseDataHistory = new CMD_GB2017_PhaseDatasHistory();
					JSONObject obj = phaseDataHistory.setData(param, signalIP, wsClient);
					System.out.println("getDataTableActionObject obj="+obj.toJSONString());
					return obj;
				}
				return null;
			}
			else if(index>100) {	
				index -= 100; //System.out.println("getDataTableActionObject Set - "+index);
				cmd_gb2017.setTransaction(param);
				JSONObject obj = cmd_gb2017.setData(DataTbActionComm.setAppDataAsFmt(index, param), signalIP, wsClient);
				return obj;
			}else {
				JSONObject obj = cmd_gb2017.setData(DataTbActionComm.getAll(index), signalIP, wsClient);
				JSONObject ret = new JSONObject();
				//System.out.println("getDataTableActionObject obj = "+obj);
	
				if(obj!=null) {
					ret = PriorityExComm.getAppDataAsFmt(index, param, obj);
				}
				//System.out.println("getDataTableActionObject ret = "+ret);
				return ret;
			}
		}catch(Exception e) {
			//System.out.println("getDataTableActionObject Exception = "+e.toString());
		}
		return null;
	}
	public static JSONObject getGreenRatioObject(JSONObject param, String signalIP, WebSocketClientStart wsClient){
		// 获得Get OID 列表
		try {
			CMD_GB2017 cmd_gb2017 = new CMD_GB2017();
			int index = param.getIntValue("index");
			if(index<0) return null;
			JSONObject ret = new JSONObject();
			if(param.containsKey("Config")) {
				GreenRatioDO greenratio = new GreenRatioDO();
				int begin = GreenRatioDO.MIN_INDEX;
				int end = GreenRatioDO.MAX_INDEX;
				if(param.containsKey("Begin"))begin = param.getIntValue("Begin");
				if(param.containsKey("End"))end = param.getIntValue("End");
//				for(int i=begin;i<=end;i++) {
//					JSONObject obj = cmd_gb2017.setData(GreenRatioComm.getAll(i), signalIP, wsClient);
//					if(obj!=null) {
//						GreenRatioComm.parseDataObject(i, greenratio, obj);
//					}
//				}
				for(int i=begin;i<=end;) {
					int last = end;
					if(i+GreenRatioDO.MAX_NUMS_READ <= (end)) last = i+GreenRatioDO.MAX_NUMS_READ-1;	// 确定一次读取的数量
					JSONObject obj = cmd_gb2017.setData(GreenRatioComm.getAll(i, last), signalIP, wsClient);// 读取
					if(obj!=null) {
						GreenRatioComm.parseDataObject(i, last, greenratio, obj); // 解析
					}
					i=last+1;	// 设置下一个起点
				}
				ret = GreenRatioComm.getAppTotalDataAsFmt(greenratio, param);
				return ret;
			}else if(index==0) {
				JSONObject obj = cmd_gb2017.setData(GreenRatioComm.getTableNumbers(), signalIP, wsClient);
				
				//System.out.println("getGreenRatioObject obj = "+obj);
				if(obj!=null) {
					ret = GreenRatioComm.getAppDataAsFmt(index, param, obj);
				}
				//System.out.println("getGreenRatioObject ret = "+ret);
				return ret;
			}else if(index>100) {	
				index -= 100; //System.out.println("getGreenRatioObject Set - "+index);
				cmd_gb2017.setTransaction(param);
				JSONObject obj = cmd_gb2017.setData(GreenRatioComm.setAppDataAsFmt(index, param), signalIP, wsClient);
				return obj;
			}else {
				JSONObject obj = cmd_gb2017.setData(GreenRatioComm.getAll(param), signalIP, wsClient);
				//JSONObject ret = new JSONObject();
				//System.out.println("getGreenRatioObject obj = "+obj);
	
				if(obj!=null) {
					ret = GreenRatioComm.getAppDataAsFmt(index, param, obj);
				}
				//System.out.println("getGreenRatioObject ret = "+ret);
				return ret;
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	public static JSONObject getCommandPipeObject(JSONObject param, String signalIP, WebSocketClientStart wsClient){
		// 获得Get OID 列表
		try {
			CMD_GB2017 cmd_gb2017 = new CMD_GB2017();
			int index = param.getIntValue("index");
			if(index<0) return null;
			if(index==0) {	// 单个oid读取
				String oid = param.getString("OID");
				if(oid==null) return null;
				JSONObject obj = cmd_gb2017.setData(CommandPipeComm.getCustomer(oid), signalIP, wsClient);
				return obj;
			}
			else if(index>100) {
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
	
	public static JSONObject getUtilsParamObject(JSONObject param, String signalIP, WebSocketClientStart wsClient){
		// 获得Get OID 列表
		try {
			CMD_GB2017 cmd_gb2017 = new CMD_GB2017();
			int index = param.getIntValue("index");
			if(index<=0) return null;
			if(index>100) {
				index -= 100; //System.out.println("UtilsParam Set - "+index);
				cmd_gb2017.setTransaction(param);
				JSONObject obj = cmd_gb2017.setData(UtilsParamsComm.setAppDataAsFmt(index, param), signalIP, wsClient);
				return obj;
			}else {
				JSONObject obj = cmd_gb2017.setData(UtilsParamsComm.getAll(1), signalIP, wsClient);
				JSONObject ret = new JSONObject();
				//System.out.println("UtilsParam obj = "+obj);
				if(obj!=null) {
					ret = UtilsParamsComm.getAppDataAsFmt(index, obj);
				}
				return ret;
			}
		}catch(Exception e) {
			System.out.println("UtilsParam Exception = "+e.toString());
		}
		return null;
	}
	
	public static JSONObject getLTEDevInfoObject(JSONObject param, String signalIP, WebSocketClientStart wsClient){
		// 获得Get OID 列表
		try {
			CMD_GB2017 cmd_gb2017 = new CMD_GB2017();
			int index = param.getIntValue("index");
			if(index<=0) return null;
			if(index>100) {
				index -= 100; //System.out.println("UtilsParam Set - "+index);
				cmd_gb2017.setTransaction(param);
				JSONObject obj = cmd_gb2017.setData(LTEDeviceInfoComm.setAppDataAsFmt(index, param), signalIP, wsClient);
				return obj;
			}else {
				JSONObject obj = cmd_gb2017.setData(LTEDeviceInfoComm.getAll(1), signalIP, wsClient);
				JSONObject ret = new JSONObject();
				//System.out.println("UtilsParam obj = "+obj);
				if(obj!=null) {
					ret = LTEDeviceInfoComm.getAppDataAsFmt(index, obj);
				}
				return ret;
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	
	public static JSONObject getPresetPhaseObject(JSONObject param, String signalIP, WebSocketClientStart wsClient){
		// 获得Get OID 列表
		try {
			CMD_GB2017 cmd_gb2017 = new CMD_GB2017();
			int index = param.getIntValue("index");
			if(index<0) return null;
			JSONObject ret = new JSONObject();
			if(param.containsKey("Config")) {
				PresetPhaseDO presetphase = new PresetPhaseDO();
				int begin = PresetPhaseDO.MIN_INDEX;
				int end = PresetPhaseDO.MAX_INDEX;
				if(param.containsKey("Begin"))begin = param.getIntValue("Begin");
				if(param.containsKey("End"))end = param.getIntValue("End");
//				for(int i=begin;i<=end;i++) {
//					JSONObject obj = cmd_gb2017.setData(PresetPhaseComm.getAll(i), signalIP, wsClient);
//					if(obj!=null) {
//						PresetPhaseComm.parseDataObject(i, presetphase, obj);
//					}
//				}
				for(int i=begin;i<=end;) {
					int last = end;
					if(i+PresetPhaseDO.MAX_NUMS_READ <= (end)) last = i+PresetPhaseDO.MAX_NUMS_READ-1;	// 确定一次读取的数量
					JSONObject obj = cmd_gb2017.setData(PresetPhaseComm.getAll(i, last), signalIP, wsClient);// 读取
					if(obj!=null) {
						PresetPhaseComm.parseDataObject(i, last, presetphase, obj); // 解析
					}
					i=last+1;	// 设置下一个起点
				}
				ret = PresetPhaseComm.getAppTotalDataAsFmt(presetphase, param);
				return ret;
			}else if(index==0) {
				JSONObject obj = cmd_gb2017.setData(PresetPhaseComm.getTableNumbers(), signalIP, wsClient);		
				//System.out.println("getPresetPhaseObject obj = "+obj);
				if(obj!=null) {
					ret = PresetPhaseComm.getAppDataAsFmt(index, param, obj);
				}
				//System.out.println("getPresetPhaseObject ret = "+ret);
				return ret;
			}else if(index>100) {	
				index -= 100; //System.out.println("getPresetPhaseObject Set - "+index);
				cmd_gb2017.setTransaction(param);
				JSONObject obj = cmd_gb2017.setData(PresetPhaseComm.setAppDataAsFmt(index, param), signalIP, wsClient);
				return obj;
			}else {
				JSONObject obj = cmd_gb2017.setData(PresetPhaseComm.getAll(param), signalIP, wsClient);
				//System.out.println("getPresetPhaseObject obj = "+obj);
				if(obj!=null) {
					ret = PresetPhaseComm.getAppDataAsFmt(index, param, obj);
				}
				//System.out.println("getPresetPhaseObject ret = "+ret);
				return ret;
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	public static JSONObject getControlDeviceObject(JSONObject param, String signalIP, WebSocketClientStart wsClient){
		// 获得Get OID 列表
		try {
			CMD_GB2017 cmd_gb2017 = new CMD_GB2017();
			int index = param.getIntValue("index");
			if(index<0) return null;
			JSONObject ret = new JSONObject();
			if(param.containsKey("Config")) {
				ControlDeviceMapDO controlDevmap = new ControlDeviceMapDO();
				int begin = ControlDeviceMapDO.MIN_INDEX;
				int end = ControlDeviceMapDO.MAX_INDEX;
				if(param.containsKey("Begin"))begin = param.getIntValue("Begin");
				if(param.containsKey("End"))end = param.getIntValue("End");
				for(int i=begin;i<=end;i++) {
					JSONObject obj = cmd_gb2017.setData(ControlDeviceMapComm.getAll(i), signalIP, wsClient);
					if(obj!=null) {
						ControlDeviceMapComm.parseDataObject(i, controlDevmap, obj);
					}
				}
				ret = ControlDeviceMapComm.getAppTotalDataAsFmt(index, controlDevmap, param);
				return ret;
			}else if(index==0) {
				JSONObject obj = cmd_gb2017.setData(ControlDeviceMapComm.getTableNumbers(), signalIP, wsClient);
				//System.out.println("getControlDeviceObject obj = "+obj);
				if(obj!=null) {
					ret = ControlDeviceMapComm.getAppDataAsFmt(index, param, obj);
				}
				//System.out.println("getControlDeviceObject ret = "+ret);
				return ret;
			}else if(index>100) {	
				index -= 100; //System.out.println("getControlDeviceObject Set - "+index);
				cmd_gb2017.setTransaction(param);
				JSONObject obj = cmd_gb2017.setData(ControlDeviceMapComm.setAppDataAsFmt(index, param), signalIP, wsClient);
				return obj;
			}else {
				JSONObject obj = cmd_gb2017.setData(ControlDeviceMapComm.getAll(index, param), signalIP, wsClient);
				//JSONObject ret = new JSONObject();
				//System.out.println("getControlDeviceObject obj = "+obj);
	
				if(obj!=null) {
					ret = ControlDeviceMapComm.getAppDataAsFmt(index, param, obj);
				}
				//System.out.println("getControlDeviceObject ret = "+ret);
				return ret;
			}
		}catch(Exception e) {
			//System.out.println("getControlDeviceObject Exception = "+e.toString());
		}
		return null;
	}
	
	public static JSONObject getSpecialTaskObject(JSONObject param, String signalIP, WebSocketClientStart wsClient){
		// 获得Get OID 列表
		try {
			CMD_GB2017 cmd_gb2017 = new CMD_GB2017();
			int index = param.getIntValue("index");
			if(index<0) return null;
			JSONObject ret = new JSONObject();
			if(param.containsKey("Config")) {
				SpecialTaskDO specialtask = new SpecialTaskDO();
				int begin = SpecialTaskDO.MIN_INDEX;
				int end = SpecialTaskDO.MAX_INDEX;
				if(param.containsKey("Begin"))begin = param.getIntValue("Begin");
				if(param.containsKey("End"))begin = param.getIntValue("End");
//				for(int i=begin;i<=end;i++) {
//					JSONObject obj = cmd_gb2017.setData(SpecialTaskComm.getAll(i), signalIP, wsClient);
//					if(obj!=null) {
//						SpecialTaskComm.parseDataObject(i, specialtask, obj);
//					}
//				}
				for(int i=begin;i<=end;) {
					int last = end;
					if(i+SpecialTaskDO.MAX_NUMS_READ <= (end)) last = i+SpecialTaskDO.MAX_NUMS_READ-1;	// 确定一次读取的数量
					JSONObject obj = cmd_gb2017.setData(SpecialTaskComm.getAll(i, last), signalIP, wsClient);// 读取
					if(obj!=null) {
						SpecialTaskComm.parseDataObject(i, last, specialtask, obj); // 解析
					}
					i=last+1;	// 设置下一个起点
				}
				ret = SpecialTaskComm.getAppTotalDataAsFmt(specialtask, param);
				return ret;
			}else if(index==0) {
				JSONObject obj = cmd_gb2017.setData(SpecialTaskComm.getTableNumbers(), signalIP, wsClient);				
				//System.out.println("getControlDeviceObject obj = "+obj);
				if(obj!=null) {
					ret = SpecialTaskComm.getAppDataAsFmt(index, param, obj);
				}
				//System.out.println("getControlDeviceObject ret = "+ret);
				return ret;
			}else if(index>100) {	
				index -= 100; //System.out.println("getControlDeviceObject Set - "+index);
				cmd_gb2017.setTransaction(param);
				JSONObject obj = cmd_gb2017.setData(SpecialTaskComm.setAppDataAsFmt(index, param), signalIP, wsClient);
				return obj;
			}else {
				JSONObject obj = cmd_gb2017.setData(SpecialTaskComm.getAll(param), signalIP, wsClient);
				//JSONObject ret = new JSONObject();
				//System.out.println("getControlDeviceObject obj = "+obj);
	
				if(obj!=null) {
					ret = SpecialTaskComm.getAppDataAsFmt(index, param, obj);
				}
				//System.out.println("getControlDeviceObject ret = "+ret);
				return ret;
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	public static JSONObject getParallelActionObject(JSONObject param, String signalIP, WebSocketClientStart wsClient){
		// 获得Get OID 列表
		try {
			CMD_GB2017 cmd_gb2017 = new CMD_GB2017();
			int index = param.getIntValue("index");
			if(index<0) return null;
			JSONObject ret = new JSONObject();
			if(param.containsKey("Config")) {
				ParalleActionDO parallelaction = new ParalleActionDO();
				int begin = ParalleActionDO.MIN_INDEX;
				int end = ParalleActionDO.MAX_INDEX;
				if(param.containsKey("Begin"))begin = param.getIntValue("Begin");
				if(param.containsKey("End"))end = param.getIntValue("End");
//				for(int i=begin;i<=end;i++) {
//					JSONObject obj = cmd_gb2017.setData(ParalleActionComm.getAll(i), signalIP, wsClient);
//					if(obj!=null) {
//						ParalleActionComm.parseDataObject(i, parallelaction, obj);
//					}
//				}
				for(int i=begin;i<=end;) {
					int last = end;
					if(i+ParalleActionDO.MAX_NUMS_READ <= (end)) last = i+ParalleActionDO.MAX_NUMS_READ-1;	// 确定一次读取的数量
					JSONObject obj = cmd_gb2017.setData(ParalleActionComm.getAll(i, last), signalIP, wsClient);// 读取
					if(obj!=null) {
						ParalleActionComm.parseDataObject(i, last, parallelaction, obj); // 解析
					}
					i=last+1;	// 设置下一个起点
				}
				ret = ParalleActionComm.getAppTotalDataAsFmt(parallelaction, param);
				return ret;
			}else if(index==0) {
				JSONObject obj = cmd_gb2017.setData(ParalleActionComm.getTableNumbers(), signalIP, wsClient);
				//JSONObject ret = new JSONObject();
				//System.out.println("getControlDeviceObject obj = "+obj);
				if(obj!=null) {
					ret = ParalleActionComm.getAppDataAsFmt(index, param, obj);
				}
				//System.out.println("getControlDeviceObject ret = "+ret);
				return ret;
			}else if(index>100) {	
				index -= 100; //System.out.println("getControlDeviceObject Set - "+index);
				cmd_gb2017.setTransaction(param);
				JSONObject obj = cmd_gb2017.setData(ParalleActionComm.setAppDataAsFmt(index, param), signalIP, wsClient);
				return obj;
			}else {
				JSONObject obj = cmd_gb2017.setData(ParalleActionComm.getAll(param), signalIP, wsClient);			
				//System.out.println("getControlDeviceObject obj = "+obj);
	
				if(obj!=null) {
					ret = ParalleActionComm.getAppDataAsFmt(index, param, obj);
				}
				//System.out.println("getControlDeviceObject ret = "+ret);
				return ret;
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	public static JSONObject getDetectorQueueObject(JSONObject param, String signalIP, WebSocketClientStart wsClient){
		// 获得Get OID 列表
		try {
			CMD_GB2017 cmd_gb2017 = new CMD_GB2017();
			int index = param.getIntValue("index");
			if(index<0) return null;
			JSONObject ret = new JSONObject();
			if(param.containsKey("Config")) {
				DetectorQueueDO detectorqueue = new DetectorQueueDO();
				int begin = DetectorQueueDO.MIN_INDEX;
				int end = DetectorQueueDO.MAX_INDEX;
				if(param.containsKey("Begin"))begin = param.getIntValue("Begin");
				if(param.containsKey("End"))end = param.getIntValue("End");
//				for(int i=begin;i<=end;i++) {
//					JSONObject obj = cmd_gb2017.setData(DetectorQueueComm.getAll(i), signalIP, wsClient);
//					if(obj!=null) {
//						DetectorQueueComm.parseDataObject(i, detectorqueue, obj);
//					}
//				}
				for(int i=begin;i<=end;) {
					int last = end;
					if(i+DetectorQueueDO.MAX_NUMS_READ <= (end)) last = i+DetectorQueueDO.MAX_NUMS_READ-1;	// 确定一次读取的数量
					JSONObject obj = cmd_gb2017.setData(DetectorQueueComm.getAll(i, last), signalIP, wsClient);// 读取
					if(obj!=null) {
						DetectorQueueComm.parseDataObject(i, last, detectorqueue, obj); // 解析
					}
					i=last+1;	// 设置下一个起点
				}
				ret = DetectorQueueComm.getAppTotalDataAsFmt(detectorqueue, param);
				return ret;
			}else if(index==0) {
//				JSONObject obj = cmd_gb2017.setData(DetectorQueueComm.getTableNumbers(), signalIP, wsClient);
//				JSONObject ret = new JSONObject();
//				//System.out.println("getControlDeviceObject obj = "+obj);
//				if(obj!=null) {
//					ret = DetectorQueueComm.getAppDataAsFmt(index, param, obj);
//				}
				//System.out.println("getControlDeviceObject ret = "+ret);
				return null;
			}else if(index>100) {	
				index -= 100; //System.out.println("getControlDeviceObject Set - "+index);
				cmd_gb2017.setTransaction(param);
				JSONObject obj = cmd_gb2017.setData(DetectorQueueComm.setAppDataAsFmt(index, param), signalIP, wsClient);
				return obj;
			}else {
				JSONObject obj = cmd_gb2017.setData(DetectorQueueComm.getAll(param), signalIP, wsClient);
				
				//System.out.println("getControlDeviceObject obj = "+obj);
	
				if(obj!=null) {
					ret = DetectorQueueComm.getAppDataAsFmt(index, param, obj);
				}
				//System.out.println("getControlDeviceObject ret = "+ret);
				return ret;
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	public static JSONObject getVmsLaneActionObject(JSONObject param, String signalIP, WebSocketClientStart wsClient){
		// 获得Get OID 列表
		try {
			CMD_GB2017 cmd_gb2017 = new CMD_GB2017();
			int index = param.getIntValue("index");
			if(index<0) return null;
			JSONObject ret = new JSONObject();
			if(param.containsKey("Config")) {
				VmsLaneActionDO vmslaneAction = new VmsLaneActionDO();
				int begin = VmsLaneActionDO.MIN_INDEX;
				int end = VmsLaneActionDO.MAX_INDEX;
				if(param.containsKey("Begin"))begin = param.getIntValue("Begin");
				if(param.containsKey("End"))end = param.getIntValue("End");
//				for(int i=begin;i<=end;i++) {
//					JSONObject obj = cmd_gb2017.setData(VmsLaneActionComm.getAll(i), signalIP, wsClient);
//					if(obj!=null) {
//						VmsLaneActionComm.parseDataObject(i, vmslaneAction, obj);
//					}
//				}
				for(int i=begin;i<=end;) {
					int last = end;
					if(i+VmsLaneActionDO.MAX_NUMS_READ <= (end)) last = i+VmsLaneActionDO.MAX_NUMS_READ-1;	// 确定一次读取的数量
					JSONObject obj = cmd_gb2017.setData(VmsLaneActionComm.getAll(i, last), signalIP, wsClient);// 读取
					if(obj!=null) {
						VmsLaneActionComm.parseDataObject(i, last, vmslaneAction, obj); // 解析
					}
					i=last+1;	// 设置下一个起点
				}
				ret = VmsLaneActionComm.getAppTotalDataAsFmt(vmslaneAction, param);
				return ret;
			}else if(index==0) {
				JSONObject obj = cmd_gb2017.setData(VmsLaneActionComm.getTableNumbers(), signalIP, wsClient);			
				//System.out.println("getControlDeviceObject obj = "+obj);
				if(obj!=null) {
					ret = VmsLaneActionComm.getAppDataAsFmt(index, param, obj);
				}
				//System.out.println("getControlDeviceObject ret = "+ret);
				return null;
			}else if(index>100) {	
				index -= 100; //System.out.println("getControlDeviceObject Set - "+index);
				cmd_gb2017.setTransaction(param);
				JSONObject obj = cmd_gb2017.setData(VmsLaneActionComm.setAppDataAsFmt(index, param), signalIP, wsClient);
				return obj;
			}else {
				JSONObject obj = cmd_gb2017.setData(VmsLaneActionComm.getAll(param), signalIP, wsClient);
				//System.out.println("getControlDeviceObject obj = "+obj);
	
				if(obj!=null) {
					ret = VmsLaneActionComm.getAppDataAsFmt(index, param, obj);
				}
				//System.out.println("getControlDeviceObject ret = "+ret);
				return ret;
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return null;
	}	
	public static JSONObject getPedstrainPreemptActionObject(JSONObject param, String signalIP, WebSocketClientStart wsClient){
		// 获得Get OID 列表
		try {
			CMD_GB2017 cmd_gb2017 = new CMD_GB2017();
			int index = param.getIntValue("index");
			if(index<0) return null;
			JSONObject ret = new JSONObject();
			if(param.containsKey("Config")) {
				PedstrainPreemptDO pedstrainPreempt = new PedstrainPreemptDO();
				int begin = PedstrainPreemptDO.MIN_INDEX;
				int end = PedstrainPreemptDO.MAX_INDEX;
				if(param.containsKey("Begin"))begin = param.getIntValue("Begin");
				if(param.containsKey("End"))end = param.getIntValue("End");
//				for(int i=begin;i<=end;i++) {
//					JSONObject obj = cmd_gb2017.setData(PedstrainPreemptComm.getAll(i), signalIP, wsClient);
//					if(obj!=null) {
//						PedstrainPreemptComm.parseDataObject(i, pedstrainPreempt, obj);
//					}
//				}
				for(int i=begin;i<=end;) {
					int last = end;
					if(i+PedstrainPreemptDO.MAX_NUMS_READ <= (end)) last = i+PedstrainPreemptDO.MAX_NUMS_READ-1;	// 确定一次读取的数量
					JSONObject obj = cmd_gb2017.setData(PedstrainPreemptComm.getAll(index, i, last), signalIP, wsClient);// 读取
					if(obj!=null) {
						PedstrainPreemptComm.parseDataObject(i, last, pedstrainPreempt, obj); // 解析
					}
					i=last+1;	// 设置下一个起点
				}
				ret = PedstrainPreemptComm.getAppTotalDataAsFmt(index, pedstrainPreempt, param);
				return ret;
			}else if(index==0) {
				JSONObject obj = cmd_gb2017.setData(PedstrainPreemptComm.getPedstrainPreemptConfigTableNumbers(), signalIP, wsClient);
				
				//System.out.println("getControlDeviceObject obj = "+obj);
				if(obj!=null) {
					ret = PedstrainPreemptComm.getAppDataAsFmt(index, param, obj);
				}
				//System.out.println("getControlDeviceObject ret = "+ret);
				return null;
			}else if(index>100) {	
				index -= 100; //System.out.println("getControlDeviceObject Set - "+index);
				cmd_gb2017.setTransaction(param);
				JSONObject obj = cmd_gb2017.setData(PedstrainPreemptComm.setAppDataAsFmt(index, param), signalIP, wsClient);
				return obj;
			}else {
				JSONObject obj = cmd_gb2017.setData(PedstrainPreemptComm.getAll(index, param), signalIP, wsClient);
				//JSONObject ret = new JSONObject();
				//System.out.println("getControlDeviceObject obj = "+obj);
	
				if(obj!=null) {
					ret = PedstrainPreemptComm.getAppDataAsFmt(index, param, obj);
				}
				//System.out.println("getControlDeviceObject ret = "+ret);
				return ret;
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	public static JSONObject getTrainPreemptActionObject(JSONObject param, String signalIP, WebSocketClientStart wsClient){
		// 获得Get OID 列表
		try {
			CMD_GB2017 cmd_gb2017 = new CMD_GB2017();
			int index = param.getIntValue("index");
			if(index<0) return null;
			JSONObject ret = new JSONObject();
			if(param.containsKey("Config")) {
				TrainPreemptDO trainPreempt = new TrainPreemptDO();
				int begin = TrainPreemptDO.MIN_INDEX;
				int end = TrainPreemptDO.MAX_INDEX;
				if(param.containsKey("Begin"))begin = param.getIntValue("Begin");
				if(param.containsKey("End"))end = param.getIntValue("End");
//				for(int i=begin;i<=end;i++) {
//					JSONObject obj = cmd_gb2017.setData(TrainPreemptComm.getAll(i), signalIP, wsClient);
//					if(obj!=null) {
//						TrainPreemptComm.parseDataObject(i, trainPreempt, obj);
//					}
//				}
				for(int i=begin;i<=end;) {
					int last = end;
					if(i+TrainPreemptDO.MAX_NUMS_READ <= (end)) last = i+TrainPreemptDO.MAX_NUMS_READ-1;	// 确定一次读取的数量
					JSONObject obj = cmd_gb2017.setData(TrainPreemptComm.getAll(index, i, last), signalIP, wsClient);// 读取
					if(obj!=null) {
						TrainPreemptComm.parseDataObject(i, last, trainPreempt, obj); // 解析
					}
					i=last+1;	// 设置下一个起点
				}
				ret = TrainPreemptComm.getAppTotalDataAsFmt(index, trainPreempt, param);
				return ret;
			}else if(index==0) {
				JSONObject obj = cmd_gb2017.setData(TrainPreemptComm.getTrainPreemptConfigTableNumbers(), signalIP, wsClient);
				//System.out.println("getControlDeviceObject obj = "+obj);
				if(obj!=null) {
					ret = TrainPreemptComm.getAppDataAsFmt(index, param, obj);
				}
				//System.out.println("getControlDeviceObject ret = "+ret);
				return null;
			}else if(index>100) {	
				index -= 100; //System.out.println("getControlDeviceObject Set - "+index);
				cmd_gb2017.setTransaction(param);
				JSONObject obj = cmd_gb2017.setData(TrainPreemptComm.setAppDataAsFmt(index, param), signalIP, wsClient);
				return obj;
			}else {
				JSONObject obj = cmd_gb2017.setData(TrainPreemptComm.getAll(index, param), signalIP, wsClient);
				//JSONObject ret = new JSONObject();
				//System.out.println("getControlDeviceObject obj = "+obj);
	
				if(obj!=null) {
					ret = TrainPreemptComm.getAppDataAsFmt(index, param, obj);
				}
				//System.out.println("getControlDeviceObject ret = "+ret);
				return ret;
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	
	public static JSONObject getOperatorLogObject(JSONObject param, String signalIP, WebSocketClientStart wsClient){
		// 获得Get OID 列表
		try {
			CMD_GB2017 cmd_gb2017 = new CMD_GB2017();
			int index = param.getIntValue("index");
			int type = param.getIntValue("type");
			if(index<0) return null;
			if(index==0) {
				if(type == 1) {
					JSONObject obj = cmd_gb2017.setData(LTEOfflineLogComm.getTableNumbers(), signalIP, wsClient);
					JSONObject ret = new JSONObject();
					if(StatusSetAllDevices.getCrossUnitByIP(signalIP).is4GType()==false) return ret;
					//System.out.println("getTroubleInfoObject obj = "+obj);
					if(obj!=null) {
						ret = LTEOfflineLogComm.getAppDataAsFmt(index, param, obj);
					}
					//System.out.println("getTroubleInfoObject ret = "+ret);
					return ret;
				}else {
					JSONObject obj = cmd_gb2017.setData(OperatorLogComm.getTableNumbers(), signalIP, wsClient);
					JSONObject ret = new JSONObject();
					if(obj!=null) {
						ret = OperatorLogComm.getAppDataAsFmt(index, param, obj);
					}
					//System.out.println("getTroubleInfoObject ret = "+ret);
					return ret;
				}
			}else if(index>100) {	// 不支持设置
//				index -= 100; //System.out.println("getRunningStatusObject Set - "+index);
//				JSONObject obj = cmd_gb2017.setData(RunningStatusComm.setAppDataAsFmt(index, param), signalIP, wsClient);
				return null;
			}else {
				if(type==1) {
					JSONObject obj = cmd_gb2017.setData(LTEOfflineLogComm.getAll(param, 1), signalIP, wsClient);
					JSONObject ret = new JSONObject();
					//System.out.println("getTroubleInfoObject obj = "+obj);
		
					if(obj!=null) {
						ret = LTEOfflineLogComm.getAppDataAsFmt(index, param, obj);
					}
					//System.out.println("getTroubleInfoObject ret = "+ret);
					return ret;
				}else {
					JSONObject obj = cmd_gb2017.setData(OperatorLogComm.getAll(param, 1), signalIP, wsClient);
					JSONObject ret = new JSONObject();
					//System.out.println("getTroubleInfoObject obj = "+obj);
		
					if(obj!=null) {
						ret = OperatorLogComm.getAppDataAsFmt(index, param, obj);
					}
					//System.out.println("getTroubleInfoObject ret = "+ret);
					return ret;
				}
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	
//	public static void WriteRunLog(String content) {
//		Date now = new Date();
//		SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
//
//		BufferedWriter out = null;
//		try {
//			out = new BufferedWriter(new OutputStreamWriter(new FileOutputStream("c:/mfz-gb2017status.txt", true)));
//			out.write(df.format(now) + "    " + content + "\r\n");
//		} catch (Exception e) {
//			e.printStackTrace();
//		} finally {
//			try {
//				out.close();
//			} catch (IOException e) {
//				e.printStackTrace();
//			}
//		}
//	}
}
