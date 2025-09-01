package com.smp2.annuniatorService.toolsZX;

import java.io.BufferedWriter;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.springframework.context.ApplicationContext;

import com.alibaba.fastjson.JSONObject;
import com.smp.common.MyApplicationContextUtil;
import com.smp.sysSet.action.DetectionDataAction;
import com.smp.sysSet.action.GuardDevicestableAction;
import com.smp.test.LogTestServer;
import com.smp2.annuniatorService.toolsZX.GB2017.CMD_GB2017_Action;
import com.smp2.annuniatorService.toolsZX.HLYY2017.CMD_HLYY2017_Action;
import com.smp2.annuniatorService.toolsZX.Hisense.CMD_Hisense_AllConfig_get;
import com.smp2.annuniatorService.toolsZX.Hisense.CMD_Hisense_ChannelInfo_get;
import com.smp2.annuniatorService.toolsZX.Hisense.CMD_Hisense_DayPlan_get;
import com.smp2.annuniatorService.toolsZX.Hisense.CMD_Hisense_DayPlan_set;
import com.smp2.annuniatorService.toolsZX.Hisense.CMD_Hisense_Schedule_get;
import com.smp2.annuniatorService.toolsZX.Hisense.CMD_Hisense_Schedule_set;
import com.smp2.annuniatorService.toolsZX.Hisense.CMD_Hisense_StopPhase_set;
import com.smp2.annuniatorService.toolsZX.Hisense.CMD_Hisense_StrategyConfig_get;
import com.smp2.annuniatorService.toolsZX.Hisense.CMD_Hisense_StrategyConfig_set;
import com.smp2.annuniatorService.toolsZX.Hisense.CMD_Hisense_UnitParams_get;
import com.smp2.annuniatorService.toolsZX.Hisense.CMD_Hisense_UnitParams_set;
import com.smp2.annuniatorService.toolsZX.Jari2007.CMD_Jari_CommonParamTable_get;
import com.smp2.annuniatorService.toolsZX.Jari2007.CMD_Jari_CommonParamTable_set;
import com.smp2.annuniatorService.toolsZX.Jari2007.CMD_Jari_GetCurrentStatus;
import com.smp2.annuniatorService.toolsZX.Jari2007.CMD_Jari_LaneParamTable_get;
import com.smp2.annuniatorService.toolsZX.Jari2007.CMD_Jari_LaneParamTable_set;
import com.smp2.annuniatorService.toolsZX.Jari2007.CMD_Jari_PhaseConflictTable_get;
import com.smp2.annuniatorService.toolsZX.Jari2007.CMD_Jari_PhaseConflictTable_set;
import com.smp2.annuniatorService.toolsZX.Jari2007.CMD_Jari_PhaseParamTable_get;
import com.smp2.annuniatorService.toolsZX.Jari2007.CMD_Jari_PhaseParamTable_set;
import com.smp2.annuniatorService.toolsZX.Jari2007.CMD_Jari_ScheduleTableParam_get;
import com.smp2.annuniatorService.toolsZX.Jari2007.CMD_Jari_ScheduleTableParam_set;
import com.smp2.annuniatorService.toolsZX.Jari2007.CMD_Jari_SchemeParam_get;
import com.smp2.annuniatorService.toolsZX.Jari2007.CMD_Jari_SchemeParam_set;
import com.smp2.annuniatorService.toolsZX.Jari2007.CMD_Jari_SchemeTable_get;
import com.smp2.annuniatorService.toolsZX.Jari2007.CMD_Jari_SchemeTable_set;
import com.smp2.annuniatorService.toolsZX.Jari2007.CMD_Jari_SignalTime_get;
import com.smp2.annuniatorService.toolsZX.Jari2007.CMD_Jari_SignalTime_set;
import com.smp2.annuniatorService.toolsZX.Jari2007.CMD_Jari_StageTimingTable_get;
import com.smp2.annuniatorService.toolsZX.Jari2007.CMD_Jari_StageTimingTable_set;
import com.smp2.annuniatorService.toolsZX.Jari2007.CMD_Jari_TimeIntervalTableParam_get;
import com.smp2.annuniatorService.toolsZX.Jari2007.CMD_Jari_TimeIntervalTableParam_set;
import com.smp2.annuniatorService.toolsZX.Ntcip.NTCIPCommonAction;
import com.smp2.annuniatorService.toolsZX._4U.*;
import com.smp2.annuniatorService.toolsZX._5U.*;
import com.smp2.annuniatorService.toolsZX.common.CMD_4GInVideo_GetSignalList;
import com.smp2.annuniatorService.toolsZX.common.CMD_4GInVideo_SubscribeAscMsg;
import com.smp2.annuniatorService.toolsZX.common.CMD_4GInVideo_UnSubscribeAscMsg;
import com.smp2.annuniatorService.toolsZX.common.CMD_CommonFunction;
import com.smp2.annuniatorService.toolsZX.common.CMD_DirectionManualControl;
import com.smp2.annuniatorService.toolsZX.common.CMD_SignalTime_get;
import com.smp2.annuniatorService.toolsZX.common.CMD_SignalTime_set;
import com.smp2.annuniatorService.toolsZX.common.video4g.Video4GManager;
import com.smp2.annuniatorService.toolsZX.hikVision.CMD_Hik2020_AllConfig_get;
import com.smp2.annuniatorService.toolsZX.hikVision.CMD_Hik2020_StepJump;
import com.smp2.annuniatorService.toolsZX.hikVision.CMD_Hik_AllConfig_get;
import com.smp2.annuniatorService.toolsZX.hikVision.CMD_Hik_ControlMode_get;
import com.smp2.annuniatorService.toolsZX.hikVision.CMD_Hik_ControlMode_set;
import com.smp2.annuniatorService.toolsZX.hikVision.CMD_Hik_CurPhaseNames_get;
import com.smp2.annuniatorService.toolsZX.hikVision.CMD_Hik_Reboot;
import com.smp2.annuniatorService.toolsZX.hikVision.CMD_Hik_Reset;
import com.smp2.annuniatorService.toolsZX.hikVision.CMD_Hik_SchemeNames_get;
import com.smp2.annuniatorService.toolsZX.hikVision.CMD_Hik_StepJump;
import com.smp2.annuniatorService.toolsZX.hikVision.FileMode_Hik_Access;
import com.smp2.collections.StatusSetAllDevices;

import LogCommon.LogTest;
import MartinClassLibrary.GB2017.dataObject.DataTbActionDO.StandardTbParamsObj;
import communicate.ownCommand.ownCmdSignalBaseInformation;
import communicate.ownCommand.ownControlSchemeConfigurationEntry;
import communicate.ownCommand.ownTimeIntervalScheduleEntry.ownScheduleType;
import serverInfo.ServerInfo;

/**
 * 传入数据——原始参数方式（）
 * 组织符合该模式统一格式
 * 返回Json格式数据(使用张工定义统一格式)
 * @author Martin
 *	静态方法类
 */
public class DataPublishModeJsonStyleA {
	static protected FileMode_Hik_Access hikAccess = new FileMode_Hik_Access();
	static protected WebSocketClientStart getWebSocket4AnnuniatorServer() {
		ApplicationContext context = MyApplicationContextUtil.getContext();
		WebSocketClientStart wsClient = (WebSocketClientStart) context.getBean("websocketclient");
		return wsClient;
	}
	// 数据库接口
	// 流量部分
	static public JSONObject GetCarFlowData(String params, String signalIP) throws Exception{
		DetectionDataAction detectionDataAction = new DetectionDataAction();
		JSONObject rtnmap = detectionDataAction.QueryFlowDataByMode(params);
		return rtnmap;
	}
	
	
	// 无参数方法
	static public JSONObject GetSignalTimeCheck() throws Exception{
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_SignalTimeCheck_get cmd = new CMD_SignalTimeCheck_get();
		JSONObject rtnmap = wsClient.send2SignalConnector(cmd);
		int autocheck = rtnmap.getIntValue("AutoCheck");
		System.out.println(rtnmap.toJSONString());
		System.out.println("checkServerTimeCorrect autocheck="+autocheck);
		StatusSetAllDevices.UpdateTimeCheckMode(autocheck);
		return rtnmap;
	}	
//	public static void WriteRunLog(String content) {
//		Date now = new Date();
//		SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
//
//		BufferedWriter out = null;
//		try {
//			out = new BufferedWriter(new OutputStreamWriter(new FileOutputStream("c:/mfz-guardLog.txt", true)));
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
	// 带参数方法
	// 4G In Video
	static public JSONObject getSignalList_4GInVideo(String signalIp) throws Exception{
		try {
			WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
			if(wsClient==null) return null;
			CMD_4GInVideo_GetSignalList cmd = new CMD_4GInVideo_GetSignalList();
			JSONObject rtnmap = cmd.setData(null, signalIp, wsClient);
			if("ok".equals(rtnmap.getString("success"))) {
				return Video4GManager.parseVideo4G(rtnmap);
			}
			return null;
		}catch(Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	// GuardLines Methods
	static public JSONObject getGuardLinesToken(String params) throws Exception{
		try {
			JSONObject paramobj = JSONObject.parseObject(params);
			GuardDevicestableAction guardDevAction = new GuardDevicestableAction();
			JSONObject ret = guardDevAction.getGuardLinesToken(paramobj.getString("DeviceID"), paramobj.getBoolean("allowTempToken"), paramobj.getString("GuardLineList"));
			return ret;
		}catch(Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	static public JSONObject getGuardLinesCrosses(String params) throws Exception{
		try {
			JSONObject paramobj = JSONObject.parseObject(params);
			GuardDevicestableAction guardDevAction = new GuardDevicestableAction();
			JSONObject ret = guardDevAction.getGuardLinesCrosses(paramobj.getString("DeviceID"), paramobj.getString("Token"));
			return ret;
		}catch(Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	// Common method start 
	static public JSONObject SetCommonCmd(String params) throws Exception{
		JSONObject paramobj = JSONObject.parseObject(params);
		//System.out.println("SetGuardControl +++ "+ paramobj.toJSONString());
		String SignalIP = paramobj.getString("CheckSignalIP");
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_CommonFunction cmd = new CMD_CommonFunction();
		JSONObject rtnmap = cmd.setData(paramobj, SignalIP, wsClient);
		return rtnmap;
	}
	static public JSONObject SetGuardControlWithAthority(String params) throws Exception{
		JSONObject paramobj = JSONObject.parseObject(params);
		GuardDevicestableAction guardDevAction = new GuardDevicestableAction();
		JSONObject ret = new JSONObject();
		if(guardDevAction.checkTokenValid(paramobj.getString("DeviceID"), paramobj.getString("Token"))==false) {
			ret.put("result", "NoValidItem");
			LogTestServer.WriteRunLog("SetGuardControlWithAthority - "+"无权限");
			return ret;
			//LogTest.WriteRunLog("SetGuardControlWithAthority - "+"无权限");
		}else {
			int status = StatusSetAllDevices.checkGuardStatus(paramobj.getString("CheckSignalIP"), paramobj.getIntValue("mode"));
			if(status==1) ret.put("result", "Guarded");
			else if(status==-1) ret.put("result", "NoGuardPermit");
			else if(status==-2) ret.put("result", "NoCrossFound");
			return SetGuardControl(params);
		}
		//return null;
	}
	static public JSONObject SetGuardControlWithStatus(String params) throws Exception{
		JSONObject paramobj = JSONObject.parseObject(params);
		JSONObject ret = new JSONObject();
		int status = StatusSetAllDevices.checkGuardStatus(paramobj.getString("CheckSignalIP"), paramobj.getIntValue("mode"));
		if(status==1) ret.put("result", "Guarded");
		else if(status==-1) {
			if(paramobj.getIntValue("mode")==0) {
				return SetGuardControl(params);
			}else {
				ret.put("result", "NoGuardPermit");
			}
		}
		else if(status==-2) ret.put("result", "NoCrossFound");
		else if(status==0) {
			if(paramobj.getIntValue("mode")==0)ret.put("result", "Cancel");	// 取消管控，不重复管控
			else return SetGuardControl(params);
		}
		
		return ret;
	}
	static public JSONObject SetGuardControl(String params) throws Exception{
		JSONObject paramobj = JSONObject.parseObject(params);
		//System.out.println("SetGuardControl +++ "+ paramobj.toJSONString());
		String SignalIP = paramobj.getString("CheckSignalIP");
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;

		CMD_DirectionManualControl cmd = new CMD_DirectionManualControl();
		JSONObject rtnmap = cmd.setData(paramobj, SignalIP, wsClient);
		return rtnmap;
	}
	/*过期的接口，不再使用*/
	static public JSONObject SetGuardControl_Linkong(String params) throws Exception{
		JSONObject paramobj = JSONObject.parseObject(params);
		//System.out.println("SetGuardControl +++ "+ paramobj.toJSONString());
		String SignalIP = paramobj.getString("CheckSignalIP");
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		//WriteRunLog(params);
		CMD_DirectionManualControl cmd = new CMD_DirectionManualControl();
		JSONObject rtnmap = cmd.setDataLinKong(paramobj, SignalIP, wsClient);
		return rtnmap;
	}
	static public JSONObject SetCustomGuardControl(String params) throws Exception{
		JSONObject paramobj = JSONObject.parseObject(params);
		//System.out.println("SetGuardControl +++ "+ paramobj.toJSONString());
		String SignalIP = paramobj.getString("CheckSignalIP");
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_DirectionManualControl cmd = new CMD_DirectionManualControl();
		JSONObject rtnmap = cmd.setCustomControlData(paramobj, SignalIP, wsClient);
		return rtnmap;
	}
	/*过期的接口，不再使用*/
	static public JSONObject SetChannelGuardControl(String params) throws Exception{
		JSONObject paramobj = JSONObject.parseObject(params);
		//System.out.println("SetGuardControl +++ "+ paramobj.toJSONString());
		String SignalIP = paramobj.getString("CheckSignalIP");
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_DirectionManualControl cmd = new CMD_DirectionManualControl();
		JSONObject rtnmap = cmd.setChannelControlCommon(paramobj, SignalIP, wsClient);
		return rtnmap;
	}
	static public JSONObject SetSignalSubScription(String params) throws Exception{
		JSONObject paramobj = JSONObject.parseObject(params);
		System.out.println("SetSignalSubScription +++ "+ paramobj.toJSONString());
		String SignalIP = paramobj.getString("CheckSignalIP");
		String subscriptionType = null;
		if(paramobj.containsKey("ScriptionType")) {
			subscriptionType = paramobj.getString("ScriptionType");
		}
		if(subscriptionType==null)StatusSetAllDevices.setSubscription(SignalIP);
		else StatusSetAllDevices.setSubscription(SignalIP, subscriptionType);
		JSONObject rtnmap = new JSONObject();
		rtnmap.put("scriptionips", StatusSetAllDevices.getSubscriptionItems());
		rtnmap.put("success", "ok");
		{
			int is4GVideoMode = ServerInfo.get4GInVideoMode();
			if(is4GVideoMode==1) {
				WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
				if(wsClient==null) return null;
				CMD_4GInVideo_SubscribeAscMsg cmd = new CMD_4GInVideo_SubscribeAscMsg();
				cmd.setData(null, SignalIP, wsClient);
				Video4GManager.subscriptionMgr.addOrUpdateSubscription(SignalIP, true);
			}
		}
		return rtnmap;
	}
	static public JSONObject SetSignalUnSubscription(String signalIp) throws Exception{
		int is4GVideoMode = ServerInfo.get4GInVideoMode();
		if(is4GVideoMode==1) {
			WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
			if(wsClient==null) return null;
			CMD_4GInVideo_UnSubscribeAscMsg cmd = new CMD_4GInVideo_UnSubscribeAscMsg();
			JSONObject rtnmap = cmd.setData(null, signalIp, wsClient);
			return rtnmap;
		}
		return null;
	}
	static public JSONObject SignalTimeGet(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_SignalTime_get cmd = new CMD_SignalTime_get();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		System.out.println("SignalTimeGet - "+rtnmap.toJSONString());
		return rtnmap;
	}
	static public JSONObject SignalTimeSet(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_SignalTime_set cmd = new CMD_SignalTime_set();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		System.out.println("SignalTimeSet - "+rtnmap.toJSONString());
		return rtnmap;
	}
	// Common method end
	static public JSONObject SetSignalTimeCheck(String params) throws Exception{
		JSONObject paramobj = JSONObject.parseObject(params);
		int AutoCheck = paramobj.getIntValue("AutoCheck");
		String CheckMode = paramobj.getString("CheckMode");
		String SignalIP = paramobj.getString("CheckSignalIP");
		String GPSCheckServer = paramobj.getString("GPSCheckServer");
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_SignalTimeCheck_set cmd = new CMD_SignalTimeCheck_set(AutoCheck==1?true:false, CheckMode, SignalIP, GPSCheckServer);
		JSONObject rtnmap = wsClient.send2SignalConnector(cmd);
		System.out.println("SetSignalTimeCheck" + rtnmap.toJSONString());
		return rtnmap;
	}
	// 兼容性方法，为了兼容旧接口提供的方法, 对象到entry，然后entry到对象
	// Set
	static public JSONObject SchemeSet(String params, String signalIP) throws Exception{
		JSONObject paramobj = JSONObject.parseObject(params);
		//int schemeid = paramobj.getIntValue("SCHEMEID");
		
		ownControlSchemeConfigurationEntry entry = JsonObj2EntryObj.jsonObj2SchemeEntry(paramobj);
		if(entry == null) return null;
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_008_ControlSchemeConfiguration_set cmd = new CMD_5U_008_ControlSchemeConfiguration_set(entry);
		JSONObject rtnmap = cmd.setData(paramobj, signalIP, wsClient);

		return rtnmap;
	}
	static public JSONObject SchemeSetNew(String params, String signalIP) throws Exception{
		JSONObject paramobj = JSONObject.parseObject(params);
		//int schemeid = paramobj.getIntValue("SCHEMEID");
		
		ownControlSchemeConfigurationEntry entry = JsonObj2EntryObj.jsonObj2SchemeEntry(paramobj);
		if(entry == null) return null;
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_008_ControlSchemeConfiguration_set cmd = new CMD_5U_008_ControlSchemeConfiguration_set(entry);
		JSONObject rtnmap = cmd.setDataNew(paramobj, signalIP, wsClient);

		return rtnmap;
	}
	// Get
	static public JSONObject SchemeGet(String params, String signalIP) throws Exception{
		System.out.println("SchemeGet : "+params+ " "+signalIP);
		JSONObject paramobj = JSONObject.parseObject(params);
		int schemeid = paramobj.getIntValue("SCHEMEID");//System.out.println("SCHEMEID : "+schemeid);
		//int schemeid4db = paramobj.getIntValue("SCHEMEID4DB");//System.out.println("schemeid4db : "+schemeid4db);
		//int sigid = paramobj.getIntValue("SIGID");//System.out.println("sigid : "+sigid);
		int controlmode = paramobj.getIntValue("CTRLMODE");//System.out.println("controlmode : "+controlmode);
		
		ownControlSchemeConfigurationEntry.ownControlSchemeControlMode QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.IndexOf(0);
		if(controlmode==1)QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.Timing;
		else if(controlmode==2)QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.Sensing;
		else if(controlmode==3)QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.LineCoordination;
		else if(controlmode==4)QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.RegionalCoordination;
		else if(controlmode==5)QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.AdaptiveControl;
		else if(controlmode==6)QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.LineCoordinationInduction;
		else if(controlmode==7)QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.TrainPriority;
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_008_ControlSchemeConfiguration_get cmd = new CMD_5U_008_ControlSchemeConfiguration_get(QueryMode, schemeid);
		//ownControlSchemeConfigurationEntry rtn = (ownControlSchemeConfigurationEntry)wsClient.getCmdAnswer_5U(cmd, signalIP, 1, 5000);
		JSONObject rtnmap = cmd.setData(paramobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn, schemeid4db, sigid, QueryMode);
		return rtnmap;
	}
	static public JSONObject DailyPlanGet(String params, String signalIP) throws Exception{
		JSONObject paramobj = JSONObject.parseObject(params);
		int dayplanid = paramobj.getIntValue("DAYPLAYID");
		//int dayplanid4db = paramobj.getIntValue("DAYPLANID4DB");
		//int sigid = paramobj.getIntValue("SIGID");
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_015_DailyPlan_get cmd = new CMD_5U_015_DailyPlan_get(dayplanid);
		//ownDailyPlanEntry rtn = (ownDailyPlanEntry)wsClient.getCmdAnswer_5U(cmd, signalIP, 1, 5000);
		JSONObject rtnmap = cmd.setData(paramobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn, sigid, dayplanid4db);
		return rtnmap;
	}
	// 存入数据库，并直接返回数据，不需要两步
	static public JSONObject DailyPlanGet2(String params, String signalIP) throws Exception{
		JSONObject paramobj = JSONObject.parseObject(params);
		int dayplanid = paramobj.getIntValue("DAYPLAYID");
		//int dayplanid4db = paramobj.getIntValue("DAYPLANID4DB");
		//int sigid = paramobj.getIntValue("SIGID");
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_015_DailyPlan_get cmd = new CMD_5U_015_DailyPlan_get(dayplanid);
//		ownDailyPlanEntry rtn = (ownDailyPlanEntry)wsClient.getCmdAnswer_5U(cmd, signalIP, 1, 5000);
//		cmd.entry2JsonObj(rtn, sigid, dayplanid4db);
		JSONObject rtnmap = cmd.setData2(paramobj, signalIP, wsClient);//cmd.entry2JsonObjWithoutDB(rtn, dayplanid);
		return rtnmap;
	}
	static public JSONObject BrtPhaseSettingGet(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		//int sigid = paramsobj.getIntValue("SIGID");
		int phaseid = paramsobj.getIntValue("PHASEID");
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_251_BRTPhaseSetting_get cmd = new CMD_5U_251_BRTPhaseSetting_get(phaseid);
		//ownBRTPhaseSettingEntry rtn = (ownBRTPhaseSettingEntry)wsClient.getCmdAnswer_5U(cmd, signalIP, 1, 5000);
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn, sigid, phaseid);
		return rtnmap;
	}
	static public JSONObject SignalBRTGet(String params, String signalIP) throws Exception{
		//JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_038_BusPriorityControl_get cmd = new CMD_5U_038_BusPriorityControl_get(0);	// 0表示查询所有
		//ownBusPriorityControlEntry rtn = (ownBusPriorityControlEntry)wsClient.getCmdAnswer_5U(cmd, signalIP, 1, 5000);
		JSONObject rtnmap = cmd.setData(null, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}
	static public JSONObject WeekScheduleGet(String params, String signalIP) throws Exception{
		JSONObject paramobj = JSONObject.parseObject(params);
		//int sigid = paramobj.getIntValue("SIGID");
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_013_DailyScheduleForWeekly_get cmd = new CMD_5U_013_DailyScheduleForWeekly_get(0);
		//ownDailyScheduleForWeeklyEntry rtn = (ownDailyScheduleForWeeklyEntry)wsClient.getCmdAnswer_5U(cmd, signalIP, 1, 5000);
		JSONObject rtnmap = cmd.setData(paramobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn, sigid);
		return rtnmap;
	}
	static public JSONObject HolidayScheduleGet(String params, String signalIP) throws Exception{
		JSONObject paramobj = JSONObject.parseObject(params);
		//int sigid = paramobj.getIntValue("SIGID");
		int type = paramobj.getIntValue("type");
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_014_TimeIntervalSchedule_get cmd = new CMD_5U_014_TimeIntervalSchedule_get(0, type==0?ownScheduleType.Holiday:ownScheduleType.Template);
		//ownTimeIntervalScheduleEntry rtn = (ownTimeIntervalScheduleEntry)wsClient.getCmdAnswer_5U(cmd, signalIP, 1, 5000);
		JSONObject rtnmap = cmd.setData(paramobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn, sigid);
		return rtnmap;
	}
	static public JSONObject SpecialScheduleGet(String params, String signalIP) throws Exception{
		JSONObject paramobj = JSONObject.parseObject(params);
		//int sigid = paramobj.getIntValue("SIGID");
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_041_SpecialHours_get cmd = new CMD_5U_041_SpecialHours_get(0);
		JSONObject rtnmap = cmd.setData(paramobj, signalIP, wsClient);
		return rtnmap;
	}
	static public JSONObject LoadLightsGet(String params, String signalIP) throws Exception{
		JSONObject paramobj = JSONObject.parseObject(params);
		//int sigid = paramobj.getIntValue("SIGID");
		//JSONArray array = paramobj.getJSONArray("signallights");
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_064_ChannelConfiguration_get cmd = new CMD_5U_064_ChannelConfiguration_get();
		JSONObject rtnmap = cmd.setData(paramobj, signalIP, wsClient);
		return rtnmap;
	}
	static public JSONObject SignalBaseInfo(String params, String signalIP) throws Exception{
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_001_SignalBaseInformation_get cmd = new CMD_5U_001_SignalBaseInformation_get(new ownCmdSignalBaseInformation.ownSignalBaseInformationCommand[] { 
			       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.maxPhase, 
			       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.maxPrePassPhase, 
			       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.maxTimingSchemeCount, 
			       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.maxInductionSchemeCount, 
			       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.maxCoordinationSchemeCount, 
			       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.maxAreaCoordinationSchemeCount, 
			       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.maxDailyPlanCount, 
			       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.maxNumberOfWeekSchedule, 
			       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.maxNumberOfHolidaySchedule, 
			       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.maxDetectorCount, 
			       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.softVersion, 
			       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.configuredPerPassPhaseCount, 
			       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.configuredTimingSchemeCount, 
			       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.configuredInductionSchemeCount, 
			       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.configuredCoordinationSchemeCount, 
			       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.configuredAreaCoordinationSchemeCount, 
			       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.configuredDailyPlanCount, 
			       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.configuredNumberOfWeekSchedule, 
			       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.configuredNumberOfHolidaySchedule, 
			       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.configuredDetectorCount, 
			       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.faultCount, 
			       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.signalDeviceNumber, 
			       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.signalInternalVersion, 
			       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.configuredMaxSecretPhaseCount, 
			       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.configuredMaxTrafficSignsDailyPlanNumber, 
			       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.configuredMaxTrafficSignsNumber, 
			       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.configuredCoordinationInductionSchemeCount, 
			       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.currentControlPriority, 
			       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.configuredSpecialHoursCount, 
			       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.maxAdaptiveSchemeCount, 
			       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.configuredAdaptiveSchemeCount, 
			       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.maxMobileNumberCount, 
			       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.configuredMobileNumberCount, 
			       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.currentLightGroupBrightness, 
			       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.configuredTrainSchemeCount, 
			       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.configuredInducedInfoCount, 
			       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.configuredTGScreenCount,
			       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.configuredTGTemplatgeCount,
			       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.operationRecordCount, 
			       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.configuredBusPhaseCount });	
		//ownSignalBaseInformationEntry rtn = (ownSignalBaseInformationEntry)wsClient.getCmdAnswer_5U(cmd, signalIP, 1, 5000);
		JSONObject rtnmap = cmd.setData(null, signalIP, wsClient);
		return rtnmap;
	}
	static public JSONObject SignalOnlineGet(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_002_SignalOnlineStatus_get cmd = new CMD_5U_002_SignalOnlineStatus_get();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}
	//Del
	static public JSONObject DailyPlanDel(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		int dayplanid = paramsobj.getIntValue("DAYPLAYID");
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_015_DailyPlan_del cmd = new CMD_5U_015_DailyPlan_del(dayplanid);	// 0表示查询所有
		//ownDailyPlanSetAnswer rtn = (ownDailyPlanSetAnswer)wsClient.getCmdAnswer_5U(cmd, signalIP, 1, 5000);
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}
	
	static public JSONObject Signal003Get(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_003_CrossingChannelizationInfo_get cmd = new CMD_5U_003_CrossingChannelizationInfo_get();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}
	static public JSONObject Signal003Get2DB(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_003_CrossingChannelizationInfo_get cmd = new CMD_5U_003_CrossingChannelizationInfo_get();
		JSONObject rtnmap = cmd.setData2DB(paramsobj, signalIP, wsClient);
		return rtnmap;
	}
	static public JSONObject Signal003Set(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_003_CrossingChannelizationInfo_set cmd = new CMD_5U_003_CrossingChannelizationInfo_set();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}	
	static public JSONObject Signal004Get(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_004_OutputConfiguration_get cmd = new CMD_5U_004_OutputConfiguration_get();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}
	static public JSONObject Signal004Set(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_004_OutputConfiguration_set cmd = new CMD_5U_004_OutputConfiguration_set();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}
	static public JSONObject Signal005Get(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_005_DetectorConfiguration_get cmd = new CMD_5U_005_DetectorConfiguration_get();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}
	static public JSONObject Signal005Set(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_005_DetectorConfiguration_set cmd = new CMD_5U_005_DetectorConfiguration_set();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}	
	static public JSONObject Signal007Get(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_007_CurrentControlScheme_get cmd = new CMD_5U_007_CurrentControlScheme_get();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}
	static public JSONObject Signal007Set(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_007_CurrentControlScheme_set cmd = new CMD_5U_007_CurrentControlScheme_set();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}	
	static public JSONObject Signal010Set(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_010_CenterManualControl_set cmd = new CMD_5U_010_CenterManualControl_set();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}	
	static public JSONObject Signal011Del(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_011_PresetGreenLightPhase_del cmd = new CMD_5U_011_PresetGreenLightPhase_del();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}	
	static public JSONObject Signal011Get(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_011_PresetGreenLightPhase_get cmd = new CMD_5U_011_PresetGreenLightPhase_get();
		JSONObject rtnmap = cmd.setData1(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}
	static public JSONObject Signal011Set(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_011_PresetGreenLightPhase_set cmd = new CMD_5U_011_PresetGreenLightPhase_set();
		JSONObject rtnmap = cmd.setData1(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}	
	static public JSONObject Signal012Del(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_012_CenterSecretControl_del cmd = new CMD_5U_012_CenterSecretControl_del();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}	
	static public JSONObject Signal012Get(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_012_CenterSecretControl_get cmd = new CMD_5U_012_CenterSecretControl_get();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}
	static public JSONObject Signal012Set(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_012_CenterSecretControl_set cmd = new CMD_5U_012_CenterSecretControl_set();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}	
	
	static public JSONObject Signal013Get(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_013_DailyScheduleForWeekly_get cmd = new CMD_5U_013_DailyScheduleForWeekly_get();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}
	static public JSONObject Signal013Set(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_013_DailyScheduleForWeekly_set cmd = new CMD_5U_013_DailyScheduleForWeekly_set();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}	
	
	static public JSONObject Signal014Del(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_014_TimeIntervalSchedule_del cmd = new CMD_5U_014_TimeIntervalSchedule_del();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}	
	static public JSONObject Signal014Get(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_014_TimeIntervalSchedule_get cmd = new CMD_5U_014_TimeIntervalSchedule_get();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}
	static public JSONObject Signal014Set(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_014_TimeIntervalSchedule_set cmd = new CMD_5U_014_TimeIntervalSchedule_set();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}

	static public JSONObject Signal015Del(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_015_DailyPlan_del cmd = new CMD_5U_015_DailyPlan_del();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}	
	static public JSONObject Signal015Get(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_015_DailyPlan_get cmd = new CMD_5U_015_DailyPlan_get();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}
	static public JSONObject Signal015Set(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_015_DailyPlan_set cmd = new CMD_5U_015_DailyPlan_set();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}	
	
	static public JSONObject Signal017Get(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_017_SignalTime_get cmd = new CMD_5U_017_SignalTime_get();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}
	static public JSONObject Signal017Set(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_017_SignalTime_set cmd = new CMD_5U_017_SignalTime_set();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}

	static public JSONObject Signal017NewGet(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_017_SignalTimeNew_get cmd = new CMD_5U_017_SignalTimeNew_get();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}
	static public JSONObject Signal017NewSet(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_017_SignalTimeNew_set cmd = new CMD_5U_017_SignalTimeNew_set();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}	
	
	static public JSONObject Signal018Del(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_018_FaultInfo_del cmd = new CMD_5U_018_FaultInfo_del();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}		
	static public JSONObject Signal018Get(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_018_FaultInfo_get cmd = new CMD_5U_018_FaultInfo_get();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}	
	
	static public JSONObject Signal021Get(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_021_DetectionPeriod_get cmd = new CMD_5U_021_DetectionPeriod_get();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}
	static public JSONObject Signal021Set(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_021_DetectionPeriod_set cmd = new CMD_5U_021_DetectionPeriod_set();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}	

	static public JSONObject Signal022Get(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_022_ControlSchemeList_get cmd = new CMD_5U_022_ControlSchemeList_get();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}

	static public JSONObject Signal023Set(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_023_RestartNews_set cmd = new CMD_5U_023_RestartNews_set();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}

	static public JSONObject Signal024Get(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_024_ConflictRules_get cmd = new CMD_5U_024_ConflictRules_get();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}
	static public JSONObject Signal024Set(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_024_ConflictRules_set cmd = new CMD_5U_024_ConflictRules_set();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}

	static public JSONObject Signal025Get(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_025_IPAddressAndPort_get cmd = new CMD_5U_025_IPAddressAndPort_get();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}
	static public JSONObject Signal025Set(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_025_IPAddressAndPort_set cmd = new CMD_5U_025_IPAddressAndPort_set();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}

	static public JSONObject Signal026Get(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_026_PedestrianLights_get cmd = new CMD_5U_026_PedestrianLights_get();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}
	static public JSONObject Signal026Set(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_026_PedestrianLights_set cmd = new CMD_5U_026_PedestrianLights_set();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}	
	
	static public JSONObject Signal027Get(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_027_DiagnosticDebugMode_get cmd = new CMD_5U_027_DiagnosticDebugMode_get();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}
	static public JSONObject Signal027Set(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_027_DiagnosticDebugMode_set cmd = new CMD_5U_027_DiagnosticDebugMode_set();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}
	
	static public JSONObject Signal028Get(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_028_DeviceInformation_get cmd = new CMD_5U_028_DeviceInformation_get();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}
	static public JSONObject Signal028Set(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_028_DeviceInformation_set cmd = new CMD_5U_028_DeviceInformation_set();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}
	
	static public JSONObject Signal029Get(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_029_BasicParameterSettings_get cmd = new CMD_5U_029_BasicParameterSettings_get();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}
	static public JSONObject Signal029Set(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_029_BasicParameterSettings_set cmd = new CMD_5U_029_BasicParameterSettings_set();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}
	
	static public JSONObject Signal030Get(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_030_ExpirationPeriodSet_get cmd = new CMD_5U_030_ExpirationPeriodSet_get();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}
	static public JSONObject Signal030Set(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_030_ExpirationPeriodSet_set cmd = new CMD_5U_030_ExpirationPeriodSet_set();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}
	
	static public JSONObject Signal031Del(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_031_TrafficSignsDayplan_del cmd = new CMD_5U_031_TrafficSignsDayplan_del();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}	
	static public JSONObject Signal031Get(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_031_TrafficSignsDayplan_get cmd = new CMD_5U_031_TrafficSignsDayplan_get();
		JSONObject rtnmap = cmd.setDataCommon(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}
	static public JSONObject Signal031Set(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_031_TrafficSignsDayplan_set cmd = new CMD_5U_031_TrafficSignsDayplan_set();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}

	static public JSONObject Signal032Del(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_032_TrafficSigns_del cmd = new CMD_5U_032_TrafficSigns_del();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}	
	static public JSONObject Signal032Get(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_032_TrafficSigns_get cmd = new CMD_5U_032_TrafficSigns_get();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}
	static public JSONObject Signal032Set(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_032_TrafficSigns_set cmd = new CMD_5U_032_TrafficSigns_set();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}	
	
	static public JSONObject Signal033Set(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_033_InPhaseControl_set cmd = new CMD_5U_033_InPhaseControl_set();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}	
	
	static public JSONObject Signal034Set(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_034_AssignationPhaseControl_set cmd = new CMD_5U_034_AssignationPhaseControl_set();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}

	static public JSONObject Signal035Set(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_035_CenterManualSecretControl_set cmd = new CMD_5U_035_CenterManualSecretControl_set();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}

	static public JSONObject Signal036Set(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_036_AdjacentOverflowControl_set cmd = new CMD_5U_036_AdjacentOverflowControl_set();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}	
	
	static public JSONObject Signal037Get(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_037_TrainPriorityControl_get cmd = new CMD_5U_037_TrainPriorityControl_get();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}
	static public JSONObject Signal037Set(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_037_TrainPriorityControl_set cmd = new CMD_5U_037_TrainPriorityControl_set();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}	

	static public JSONObject Signal038Del(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_038_BusPriorityControl_del cmd = new CMD_5U_038_BusPriorityControl_del();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}	
	static public JSONObject Signal038Get(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_038_BusPriorityControl_get cmd = new CMD_5U_038_BusPriorityControl_get();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}
	static public JSONObject Signal038Set(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_038_BusPriorityControl_set cmd = new CMD_5U_038_BusPriorityControl_set();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}	
	
	static public JSONObject Signal039Get(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_039_SerialNumber_get cmd = new CMD_5U_039_SerialNumber_get();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}

	static public JSONObject Signal040Set(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_040_TouchScreenManualControl_set cmd = new CMD_5U_040_TouchScreenManualControl_set();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}	

	static public JSONObject Signal041Del(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_041_SpecialHours_del cmd = new CMD_5U_041_SpecialHours_del();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}	
	static public JSONObject Signal041Get(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_041_SpecialHours_get cmd = new CMD_5U_041_SpecialHours_get();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}
	static public JSONObject Signal041Set(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_041_SpecialHours_set cmd = new CMD_5U_041_SpecialHours_set();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}	

	static public JSONObject Signal042Get(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_042_CurrentSchedule_get cmd = new CMD_5U_042_CurrentSchedule_get();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}	
	
	static public JSONObject Signal043Get(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_043_CheckTime_get cmd = new CMD_5U_043_CheckTime_get();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}
	static public JSONObject Signal043Set(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_043_CheckTime_set cmd = new CMD_5U_043_CheckTime_set();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}

	static public JSONObject Signal044Get(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_044_LightGroupBrightness_get cmd = new CMD_5U_044_LightGroupBrightness_get();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}
	static public JSONObject Signal044Set(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_044_LightGroupBrightness_set cmd = new CMD_5U_044_LightGroupBrightness_set();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}	
	
	static public JSONObject Signal045Get(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_045_PedestrianCrossing_get cmd = new CMD_5U_045_PedestrianCrossing_get();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}
	static public JSONObject Signal045Set(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_045_PedestrianCrossing_set cmd = new CMD_5U_045_PedestrianCrossing_set();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}	
	
	static public JSONObject Signal046Get(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_046_ControlPriority_get cmd = new CMD_5U_046_ControlPriority_get();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}
	static public JSONObject Signal046Set(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_046_ControlPriority_set cmd = new CMD_5U_046_ControlPriority_set();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}	

	static public JSONObject Signal047Del(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_047_InductionInfo_del cmd = new CMD_5U_047_InductionInfo_del();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}	
	static public JSONObject Signal047Get(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_047_InductionInfo_get cmd = new CMD_5U_047_InductionInfo_get();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}
	static public JSONObject Signal047Set(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_047_InductionInfo_set cmd = new CMD_5U_047_InductionInfo_set();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}	

	static public JSONObject Signal048Get(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_048_Temperature_get cmd = new CMD_5U_048_Temperature_get();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}	
	
	static public JSONObject Signal050Get(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_050_InductionInfoControl_get cmd = new CMD_5U_050_InductionInfoControl_get();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}
	static public JSONObject Signal050Set(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_050_InductionInfoControl_set cmd = new CMD_5U_050_InductionInfoControl_set();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}	

	static public JSONObject Signal055Del(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_055_MobilePhoneAlarm_del cmd = new CMD_5U_055_MobilePhoneAlarm_del();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}	
	static public JSONObject Signal055Get(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_055_MobilePhoneAlarm_get cmd = new CMD_5U_055_MobilePhoneAlarm_get();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}
	static public JSONObject Signal055Set(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_055_MobilePhoneAlarm_set cmd = new CMD_5U_055_MobilePhoneAlarm_set();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}	

	static public JSONObject Signal056Del(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_056_TrafficGudiceScreen_del cmd = new CMD_5U_056_TrafficGudiceScreen_del();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}	
	static public JSONObject Signal056Get(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_056_TrafficGudiceScreen_get cmd = new CMD_5U_056_TrafficGudiceScreen_get();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}
	static public JSONObject Signal056Set(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_056_TrafficGudiceScreen_set cmd = new CMD_5U_056_TrafficGudiceScreen_set();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}	
	
	static public JSONObject Signal057Get(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_057_DegradedModeConfig_get cmd = new CMD_5U_057_DegradedModeConfig_get();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}
	static public JSONObject Signal057Set(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_057_DegradedModeConfig_set cmd = new CMD_5U_057_DegradedModeConfig_set();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}	

	static public JSONObject Signal058Get(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_058_CommunicationPortSettings_get cmd = new CMD_5U_058_CommunicationPortSettings_get();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}
	static public JSONObject Signal058Set(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_058_CommunicationPortSettings_set cmd = new CMD_5U_058_CommunicationPortSettings_set();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}	
	
	static public JSONObject Signal059Get(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_059_SystemComponents_get cmd = new CMD_5U_059_SystemComponents_get();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}
	static public JSONObject Signal059Set(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_059_SystemComponents_set cmd = new CMD_5U_059_SystemComponents_set();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}	

	static public JSONObject Signal060Get(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_060_CrossingInformation_get cmd = new CMD_5U_060_CrossingInformation_get();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}
	static public JSONObject Signal060Set(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_060_CrossingInformation_set cmd = new CMD_5U_060_CrossingInformation_set();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}	

	static public JSONObject Signal061Del(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_061_OperationalRecords_del cmd = new CMD_5U_061_OperationalRecords_del();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}	
	static public JSONObject Signal061Get(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_061_OperationalRecords_get cmd = new CMD_5U_061_OperationalRecords_get();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}	
	
	static public JSONObject Signal062Set(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_062_CopySignal_set cmd = new CMD_5U_062_CopySignal_set();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}	
	
	static public JSONObject Signal063Get(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_063_ChannelDetectionConfiguration_get cmd = new CMD_5U_063_ChannelDetectionConfiguration_get();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}
	static public JSONObject Signal063Set(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_063_ChannelDetectionConfiguration_set cmd = new CMD_5U_063_ChannelDetectionConfiguration_set();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}
	
	static public JSONObject Signal064Get(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_064_ChannelConfiguration_get cmd = new CMD_5U_064_ChannelConfiguration_get();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}
	static public JSONObject Signal064Set(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_064_ChannelConfiguration_set cmd = new CMD_5U_064_ChannelConfiguration_set();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}	
	
	static public JSONObject Signal065Del(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_065_TGuidanceTemplate_del cmd = new CMD_5U_065_TGuidanceTemplate_del();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}	
	static public JSONObject Signal065Get(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_065_TGuidanceTemplate_get cmd = new CMD_5U_065_TGuidanceTemplate_get();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}
	static public JSONObject Signal065Set(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_065_TGuidanceTemplate_set cmd = new CMD_5U_065_TGuidanceTemplate_set();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}

	static public JSONObject Signal066Del(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_066_TGuidanceRule_del cmd = new CMD_5U_066_TGuidanceRule_del();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}	
	static public JSONObject Signal066Get(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_066_TGuidanceRule_get cmd = new CMD_5U_066_TGuidanceRule_get();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}
	static public JSONObject Signal066Set(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_066_TGuidanceRule_set cmd = new CMD_5U_066_TGuidanceRule_set();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}	
	
	static public JSONObject Signal067Get(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_067_GuardSwitch_get cmd = new CMD_5U_067_GuardSwitch_get();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}
	static public JSONObject Signal067Set(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_067_GuardSwitch_set cmd = new CMD_5U_067_GuardSwitch_set();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}	

	static public JSONObject Signal068Get(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_068_AutomaticSwitch_get cmd = new CMD_5U_068_AutomaticSwitch_get();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}
	static public JSONObject Signal068Set(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_068_AutomaticSwitch_set cmd = new CMD_5U_068_AutomaticSwitch_set();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}	

	static public JSONObject Signal070Get(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_070_ConfigExtensionA_get cmd = new CMD_5U_070_ConfigExtensionA_get();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}
	static public JSONObject Signal070Set(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_070_ConfigExtensionA_set cmd = new CMD_5U_070_ConfigExtensionA_set();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}	
	
	static public JSONObject Signal246Get(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_246_VoltageCurrentValue_get cmd = new CMD_5U_246_VoltageCurrentValue_get();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}

	static public JSONObject Signal251Del(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_251_BRTPhaseSetting_del cmd = new CMD_5U_251_BRTPhaseSetting_del();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}	
	static public JSONObject Signal251Get(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_251_BRTPhaseSetting_get cmd = new CMD_5U_251_BRTPhaseSetting_get();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}
	static public JSONObject Signal251Set(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_251_BRTPhaseSetting_set cmd = new CMD_5U_251_BRTPhaseSetting_set();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}	

	static public JSONObject Signal252Get(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_252_ConventionalCountdownSet_get cmd = new CMD_5U_252_ConventionalCountdownSet_get();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}
	static public JSONObject Signal252Set(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_252_ConventionalCountdownSet_set cmd = new CMD_5U_252_ConventionalCountdownSet_set();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}	
	
	static public JSONObject Signal254Get(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_254_VoltageDetectionThreshold_get cmd = new CMD_5U_254_VoltageDetectionThreshold_get();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}
	static public JSONObject Signal254Set(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_5U_254_VoltageDetectionThreshold_set cmd = new CMD_5U_254_VoltageDetectionThreshold_set();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
		return rtnmap;
	}	
	///////////////////////////////4U////////////////////////////////////////
	static public JSONObject SetTrafficInfo2Signal4U(String params, String signalIP) throws Exception{
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    CMD_4U_F5_SetCarCheckSwitch cmd = new CMD_4U_F5_SetCarCheckSwitch();
	    JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
	    return rtnmap;
	}
	static public JSONObject SetSignalTime4U(String params, String signalIP) throws Exception{
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    CMD_4U_87_SetSignalTime cmd = new CMD_4U_87_SetSignalTime();
	    JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
	    return rtnmap;
	}

	static public JSONObject GetSignalTime4U(String params, String signalIP) throws Exception{
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    CMD_4U_88_GetSignalTime cmd = new CMD_4U_88_GetSignalTime();
	    JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
	    return rtnmap;
	}
	
	static public JSONObject SetCoilParam4U(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_4U_9D_SetClxq cmd = new CMD_4U_9D_SetClxq();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);
		return rtnmap;
	}
	
	static public JSONObject GetCoilParam4U(String params, String signalIP) throws Exception{
		JSONObject paramsobj = JSONObject.parseObject(params);
		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
		if(wsClient==null) return null;
		CMD_4U_9C_GetClxq cmd = new CMD_4U_9C_GetClxq();
		JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);
		return rtnmap;
	}

	static public JSONObject GetPrdListCur4U(String params, String signalIP) throws Exception{
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    CMD_4U_8A_GetPrdListCur cmd = new CMD_4U_8A_GetPrdListCur();
	    JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
	    return rtnmap;
	}


	static public JSONObject GetPrdList4U(String params, String signalIP) throws Exception{
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    CMD_4U_8B_GetPrdList cmd = new CMD_4U_8B_GetPrdList();
	    JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
	    return rtnmap;
	}

	static public JSONObject SetPrdList4U(String params, String signalIP) throws Exception{
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    CMD_4U_8C_SetPrdList cmd = new CMD_4U_8C_SetPrdList();
	    JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
	    return rtnmap;
	}

	static public JSONObject GetTrouble4U(String params, String signalIP) throws Exception{
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    CMD_4U_A1_GetTrouble cmd = new CMD_4U_A1_GetTrouble();
	    JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
	    return rtnmap;
	}

	static public JSONObject ClearAllTrouble4U(String params, String signalIP) throws Exception{
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    CMD_4U_A9_ClearAllTrouble cmd = new CMD_4U_A9_ClearAllTrouble();
	    JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
	    return rtnmap;
	}

	static public JSONObject ForceChangeState4U(String params, String signalIP) throws Exception{
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    CMD_4U_B5_ForceChangeState cmd = new CMD_4U_B5_ForceChangeState();
	    JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
	    return rtnmap;
	}

	static public JSONObject SetCtrlMode4U(String params, String signalIP) throws Exception{
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    CMD_4U_B6_SetCtrlMode cmd = new CMD_4U_B6_SetCtrlMode();
	    JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
	    return rtnmap;
	}

	static public JSONObject GetCtrlMode4U(String params, String signalIP) throws Exception{
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    CMD_4U_B8_GetCtrlMode cmd = new CMD_4U_B8_GetCtrlMode();
	    JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
	    return rtnmap;
	}

	static public JSONObject StepAcion4U(String params, String signalIP) throws Exception{
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    CMD_4U_BB_Step cmd = new CMD_4U_BB_Step();
	    JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
	    return rtnmap;
	}

	static public JSONObject GetPrjCur4U(String params, String signalIP) throws Exception{
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    CMD_4U_BE_GetPrjCur cmd = new CMD_4U_BE_GetPrjCur();
	    JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
	    return rtnmap;
	}

	static public JSONObject GetGLedTimeCurPhrase4U(String params, String signalIP) throws Exception{
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    CMD_4U_BF_GetGLedTimeCurPhrase cmd = new CMD_4U_BF_GetGLedTimeCurPhrase();
	    JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
	    return rtnmap;
	}

	static public JSONObject GetProject4U(String params, String signalIP) throws Exception{
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    CMD_4U_C0_GetProject cmd = new CMD_4U_C0_GetProject();
	    JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
	    return rtnmap;
	}

	static public JSONObject GetBRT4U(String params, String signalIP) throws Exception{
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    CMD_4U_D0_GetBRT cmd = new CMD_4U_D0_GetBRT();
	    JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
	    return rtnmap;
	}

	static public JSONObject GetGreenConflict4U(String params, String signalIP) throws Exception{
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    CMD_4U_E2_GetGreenConflict cmd = new CMD_4U_E2_GetGreenConflict();
	    JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
	    return rtnmap;
	}

	static public JSONObject SetGreenConflict4U(String params, String signalIP) throws Exception{
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    CMD_4U_E3_SetGreenConflict cmd = new CMD_4U_E3_SetGreenConflict();
	    JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
	    return rtnmap;
	}

	static public JSONObject GetOutDetect4U(String params, String signalIP) throws Exception{
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    CMD_4U_E4_GetOutDetect cmd = new CMD_4U_E4_GetOutDetect();
	    JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
	    return rtnmap;
	}

	static public JSONObject SetOutDetect4U(String params, String signalIP) throws Exception{
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    CMD_4U_E5_SetOutDetect cmd = new CMD_4U_E5_SetOutDetect();
	    JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
	    return rtnmap;
	}

	static public JSONObject CancelCtrl4U(String params, String signalIP) throws Exception{
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    CMD_4U_E7_CancelCtrl cmd = new CMD_4U_E7_CancelCtrl();
	    JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
	    return rtnmap;
	}

	static public JSONObject ResetAction4U(String params, String signalIP) throws Exception{
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    JSONObject rtnmap = null;
	    if(paramsobj.containsKey("beInit")) {
	    	CMD_4U_82_SystemInit cmd = new CMD_4U_82_SystemInit();
	    	rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
	    }else {
		    CMD_4U_E8_Reset cmd = new CMD_4U_E8_Reset();
		    rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
	    }
	    return rtnmap;
	}

	static public JSONObject SetLedRTClr4U(String params, String signalIP) throws Exception{
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    CMD_4U_E9_SetLedRTClr cmd = new CMD_4U_E9_SetLedRTClr();
	    JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
	    return rtnmap;
	}

	static public JSONObject SetProject4U(String params, String signalIP) throws Exception{
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    CMD_4U_ED_SetProject cmd = new CMD_4U_ED_SetProject();
	    JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
	    return rtnmap;
	}

	static public JSONObject SetGreenBand4U(String params, String signalIP) throws Exception{
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    CMD_4U_EE_SetGreenBand cmd = new CMD_4U_EE_SetGreenBand();
	    JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
	    return rtnmap;
	}

	static public JSONObject GetGreenBand4U(String params, String signalIP) throws Exception{
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    CMD_4U_EF_GetGreenBand cmd = new CMD_4U_EF_GetGreenBand();
	    JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
	    return rtnmap;
	}

	static public JSONObject SetBRT4U(String params, String signalIP) throws Exception{
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    CMD_4U_F0_SetBRT cmd = new CMD_4U_F0_SetBRT();
	    JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
	    return rtnmap;
	}

	static public JSONObject QueryFlow4U(String params, String signalIP) throws Exception{
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    CMD_4U_F1_QueryFlow cmd = new CMD_4U_F1_QueryFlow();
	    JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
	    return rtnmap;
	}
	
	static public JSONObject QueryRealtimeInfo4U(String params, String signalIP) throws Exception{
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    CMD_4U_BE_GetPrjCur cmd = new CMD_4U_BE_GetPrjCur();
	    JSONObject rtnmap = cmd.setDataAsFmt1(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
	    return rtnmap;
	}
	static public JSONObject SetSensingParam4U(String params, String signalIP) throws Exception{
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    CMD_4U_9B_SetInduce cmd = new CMD_4U_9B_SetInduce();
	    JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
	    return rtnmap;
	}
	static public JSONObject GetSensingParam4U(String params, String signalIP) throws Exception{
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    CMD_4U_9A_GetInduce cmd = new CMD_4U_9A_GetInduce();
	    JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
	    return rtnmap;
	}
	
	// Jari 
	static public JSONObject QueryLaneParamsJari(String params, String signalIP) throws Exception{
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    CMD_Jari_LaneParamTable_get cmd = new CMD_Jari_LaneParamTable_get();
	    JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
	    return rtnmap;
	}
	static public JSONObject SetLaneParamsJari(String params, String signalIP) throws Exception{
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    CMD_Jari_LaneParamTable_set cmd = new CMD_Jari_LaneParamTable_set();
	    JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
	    return rtnmap;
	}
	
	static public JSONObject QueryPhaseCrashJari(String params, String signalIP) throws Exception{
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    CMD_Jari_PhaseConflictTable_get cmd = new CMD_Jari_PhaseConflictTable_get();
	    JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
	    return rtnmap;
	}
	static public JSONObject SetPhaseCrashJari(String params, String signalIP) throws Exception{
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    CMD_Jari_PhaseConflictTable_set cmd = new CMD_Jari_PhaseConflictTable_set();
	    JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
	    return rtnmap;
	}
	
	static public JSONObject QueryPhaseParamsJari(String params, String signalIP) throws Exception{
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    CMD_Jari_PhaseParamTable_get cmd = new CMD_Jari_PhaseParamTable_get();
	    JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
	    return rtnmap;
	}
	static public JSONObject SetPhaseParamsJari(String params, String signalIP) throws Exception{
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    CMD_Jari_PhaseParamTable_set cmd = new CMD_Jari_PhaseParamTable_set();
	    JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
	    return rtnmap;
	}
	
	static public JSONObject QueryScheduleJari(String params, String signalIP) throws Exception{
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    CMD_Jari_ScheduleTableParam_get cmd = new CMD_Jari_ScheduleTableParam_get();
	    JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
	    return rtnmap;
	}
	static public JSONObject SetScheduleJari(String params, String signalIP) throws Exception{
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    CMD_Jari_ScheduleTableParam_set cmd = new CMD_Jari_ScheduleTableParam_set();
	    JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
	    return rtnmap;
	}//clearData
	static public JSONObject ClearScheduleJari(String params, String signalIP) throws Exception{
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    CMD_Jari_ScheduleTableParam_set cmd = new CMD_Jari_ScheduleTableParam_set();
	    JSONObject rtnmap = cmd.clearData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
	    return rtnmap;
	}
	
	static public JSONObject QuerySchemeParamJari(String params, String signalIP) throws Exception{
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    CMD_Jari_SchemeParam_get cmd = new CMD_Jari_SchemeParam_get();
	    JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
	    return rtnmap;
	}
	static public JSONObject SetSchemeParamJari(String params, String signalIP) throws Exception{
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    CMD_Jari_SchemeParam_set cmd = new CMD_Jari_SchemeParam_set();
	    JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
	    return rtnmap;
	}
	
	static public JSONObject QuerySchemeTableJari(String params, String signalIP) throws Exception{
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    CMD_Jari_SchemeTable_get cmd = new CMD_Jari_SchemeTable_get();
	    JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
	    return rtnmap;
	}
	static public JSONObject SetSchemeTableJari(String params, String signalIP) throws Exception{
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    CMD_Jari_SchemeTable_set cmd = new CMD_Jari_SchemeTable_set();
	    JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
	    return rtnmap;
	}
	
	static public JSONObject QuerySignalTimeJari(String params, String signalIP) throws Exception{
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    CMD_Jari_SignalTime_get cmd = new CMD_Jari_SignalTime_get();
	    JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
	    return rtnmap;
	}
	static public JSONObject SetSignalTimeJari(String params, String signalIP) throws Exception{
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    CMD_Jari_SignalTime_set cmd = new CMD_Jari_SignalTime_set();
	    JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
	    return rtnmap;
	}
	
	static public JSONObject QueryCommonParamJari(String params, String signalIP) throws Exception{
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    try {
		    if(paramsobj.containsKey("beCurrentStatus")) {
		    	CMD_Jari_GetCurrentStatus cmd2 = new CMD_Jari_GetCurrentStatus();
		    	return cmd2.setData(paramsobj, signalIP, wsClient);
		    }
	    }catch(Exception e) {
	    	e.printStackTrace();
	    }
	    CMD_Jari_CommonParamTable_get cmd = new CMD_Jari_CommonParamTable_get();
	    JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
	    return rtnmap;
	}
	static public JSONObject SetCommonParamJari(String params, String signalIP) throws Exception{
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    CMD_Jari_CommonParamTable_set cmd = new CMD_Jari_CommonParamTable_set();
	    JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
	    return rtnmap;
	}
	
	static public JSONObject QueryStageJari(String params, String signalIP) throws Exception{
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    CMD_Jari_StageTimingTable_get cmd = new CMD_Jari_StageTimingTable_get();
	    JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
	    return rtnmap;
	}
	static public JSONObject SetStageJari(String params, String signalIP) throws Exception{
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    CMD_Jari_StageTimingTable_set cmd = new CMD_Jari_StageTimingTable_set();
	    JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
	    return rtnmap;
	}
	
	static public JSONObject QueryDayplanJari(String params, String signalIP) throws Exception{
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    CMD_Jari_TimeIntervalTableParam_get cmd = new CMD_Jari_TimeIntervalTableParam_get();
	    JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
	    return rtnmap;
	}
	static public JSONObject SetDayplanJari(String params, String signalIP) throws Exception{
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    CMD_Jari_TimeIntervalTableParam_set cmd = new CMD_Jari_TimeIntervalTableParam_set();
	    JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
	    return rtnmap;
	}
	// hisense
	static public JSONObject QueryAllConfigHisense(String params, String signalIP) throws Exception{
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    CMD_Hisense_AllConfig_get cmd = new CMD_Hisense_AllConfig_get();
	    JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
	    return rtnmap;
	}
	static public JSONObject QueryDayPlanHisense(String params, String signalIP) throws Exception{
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    CMD_Hisense_DayPlan_get cmd = new CMD_Hisense_DayPlan_get();
	    JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
	    return rtnmap;
	}
	static public JSONObject SetDayPlanHisense(String params, String signalIP) throws Exception{
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    //CMD_Hisense_DayPlan_set cmd = new CMD_Hisense_DayPlan_set();
	    CMD_Hisense_DayPlan_get cmd = new CMD_Hisense_DayPlan_get();
	    JSONObject rtnmap = cmd.setDataItem(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
	    return rtnmap;
	}
	static public JSONObject QueryScheduleHisense(String params, String signalIP) throws Exception{
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    CMD_Hisense_Schedule_get cmd = new CMD_Hisense_Schedule_get();
	    JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
	    return rtnmap;
	}
	static public JSONObject SetScheduleHisense(String params, String signalIP) throws Exception{
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    //CMD_Hisense_Schedule_set cmd = new CMD_Hisense_Schedule_set();
	    CMD_Hisense_Schedule_get cmd = new CMD_Hisense_Schedule_get();
	    JSONObject rtnmap = cmd.setDataItem(paramsobj, signalIP, wsClient);
	    return rtnmap;
	}
	static public JSONObject ActionStopPhaseHisense(String params, String signalIP) throws Exception{
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    CMD_Hisense_StopPhase_set cmd = new CMD_Hisense_StopPhase_set();
	    JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
	    return rtnmap;
	}
	static public JSONObject QueryStrategyConfigHisense(String params, String signalIP) throws Exception{
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    CMD_Hisense_StrategyConfig_get cmd = new CMD_Hisense_StrategyConfig_get();
	    JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
	    return rtnmap;
	}
	static public JSONObject SetStrategyConfigHisense(String params, String signalIP) throws Exception{
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
//	    CMD_Hisense_StrategyConfig_get cmd = new CMD_Hisense_StrategyConfig_get();
//	    JSONObject rtnmap = cmd.setDataItem(paramsobj, signalIP, wsClient);
	    
	    CMD_Hisense_StrategyConfig_set cmd = new CMD_Hisense_StrategyConfig_set();
	    JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);
	    return rtnmap;
	}
	static public JSONObject QueryUnitParamsHisense(String params, String signalIP) throws Exception{
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    CMD_Hisense_UnitParams_get cmd = new CMD_Hisense_UnitParams_get();
	    JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
	    return rtnmap;
	}
	static public JSONObject SetUnitParamsHisense(String params, String signalIP) throws Exception{
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    CMD_Hisense_UnitParams_set cmd = new CMD_Hisense_UnitParams_set();
	    JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
	    return rtnmap;
	}
	static public JSONObject QueryChannelInfoHisense(String params, String signalIP) throws Exception{
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    CMD_Hisense_ChannelInfo_get cmd = new CMD_Hisense_ChannelInfo_get();
	    JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
	    return rtnmap;
	}
	
	// hikvision
	//
	static public JSONObject getControlModeHK(String params, String signalIP) throws Exception{
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    CMD_Hik_ControlMode_get cmd = new CMD_Hik_ControlMode_get();
	    JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
	    return rtnmap;
	}
	static public JSONObject setControlModeHK(String params, String signalIP) throws Exception{
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    CMD_Hik_ControlMode_set cmd = new CMD_Hik_ControlMode_set();
	    JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
	    return rtnmap;
	}	
	static public JSONObject getCurPhaseNameHK(String params, String signalIP) throws Exception{
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    CMD_Hik_CurPhaseNames_get cmd = new CMD_Hik_CurPhaseNames_get();
	    JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
	    return rtnmap;
	}	
	static public JSONObject getCurSchemeNameHK(String params, String signalIP) throws Exception{
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    CMD_Hik_SchemeNames_get cmd = new CMD_Hik_SchemeNames_get();
	    JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
	    return rtnmap;
	}	
	static public JSONObject guardControlHK(String params, String signalIP) throws Exception{
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    CMD_Hik_StepJump cmd = new CMD_Hik_StepJump();
	    JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
	    return rtnmap;
	}	
	static public JSONObject guardControlHK2020(String params, String signalIP) throws Exception{
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    CMD_Hik2020_StepJump cmd = new CMD_Hik2020_StepJump();
	    JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
	    return rtnmap;
	}	
	static public JSONObject queryAllConfigHK2020(String params, String signalIP) throws Exception{
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    CMD_Hik2020_AllConfig_get cmd = new CMD_Hik2020_AllConfig_get();
	    JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
	    return rtnmap;
	}	
	// reboot CMD_Hik_Reboot
	static public JSONObject rebootHkDevice(String params, String signalIP) throws Exception{
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    CMD_Hik_Reboot cmd = new CMD_Hik_Reboot();
	    JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
	    return rtnmap;
	}
	// reset CMD_Hik_Reset
	static public JSONObject resetHkDevice(String params, String signalIP) throws Exception{
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    CMD_Hik_Reset cmd = new CMD_Hik_Reset();
	    JSONObject rtnmap = cmd.setData(paramsobj, signalIP, wsClient);//cmd.entry2JsonObj(rtn);
	    return rtnmap;
	}
	// 访问海康配置之前，必须先通过这个接口获取accesskey，如果有人占用，则不允许访问
	// 每次只允许一个人访问，每次只允许修改一台信号机
	static public JSONObject readyConfigFile(String params, String signalIp) throws Exception {	
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;  
	    if(params==null) return null;
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    JSONObject rtnmap = hikAccess.readyConfigFile(paramsobj, signalIp, wsClient);
	    return rtnmap;
	}
	// 修改内容，需要写入信号机才能生效
	static public JSONObject writeConfigFile(String params, String signalIp) throws Exception {
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    if(params==null) return null;
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    JSONObject rtnmap = hikAccess.writeConfigFile(paramsobj, signalIp, wsClient);
	    return rtnmap;
	}
	// 修改完毕后，必须调用停止修改接口，允许其它用户访问修改接口
	static public JSONObject stopConfigFile(String params, String signalIp) throws Exception {
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    if(params==null) return null;
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    JSONObject rtnmap = hikAccess.stopConfigFile(paramsobj, signalIp, wsClient);
	    return rtnmap;
	}
	// 修改过程中如果时间不够，可以调用这个接口，更新许可操作的时间
	static public JSONObject updateAccessPermit(String params, String signalIp) throws Exception {
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    if(params==null) return null;
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    JSONObject rtnmap = hikAccess.updateAccessPermit(paramsobj, signalIp, wsClient);
	    return rtnmap;
	}
	
	// 001
	static public JSONObject setChannelName(String params, String signalIp) {
		if(params==null) return null;
		JSONObject paramsobj = JSONObject.parseObject(params);
	    JSONObject rtnmap = hikAccess.setChannelName(paramsobj);
	    return rtnmap;
	}
	// 002
	static public JSONObject setChannelTable(String params, String signalIp) {
		if(params==null) return null;
		JSONObject paramsobj = JSONObject.parseObject(params);
	    JSONObject rtnmap = hikAccess.setChannelTable(paramsobj);
	    return rtnmap;
	}
	// 003
	static public JSONObject setCountdownParam(String params, String signalIp) {
		if(params==null) return null;
		JSONObject paramsobj = JSONObject.parseObject(params);
	    JSONObject rtnmap = hikAccess.setCountdownParam(paramsobj);
	    return rtnmap;
	}
	// 004
	static public JSONObject setDayPlan(String params, String signalIp) {
		if(params==null) return null;
		JSONObject paramsobj = JSONObject.parseObject(params);
	    JSONObject rtnmap = hikAccess.setDayPlan(paramsobj);
	    return rtnmap;
	}
	// 005
	static public JSONObject setDetectParam(String params, String signalIp) {
		if(params==null) return null;
		JSONObject paramsobj = JSONObject.parseObject(params);
	    JSONObject rtnmap = hikAccess.setDetectParam(paramsobj);
	    return rtnmap;
	}
	// 006
	static public JSONObject setFollowPhaseTable(String params, String signalIp) {
		if(params==null) return null;
		JSONObject paramsobj = JSONObject.parseObject(params);
	    JSONObject rtnmap = hikAccess.setFollowPhaseTable(paramsobj);
	    return rtnmap;
	}
	// 007
	static public JSONObject setPhaseTable(String params, String signalIp) {
		if(params==null) return null;
		JSONObject paramsobj = JSONObject.parseObject(params);
	    JSONObject rtnmap = hikAccess.setPhaseTable(paramsobj);
	    return rtnmap;
	}
	// 008
	static public JSONObject setSchedule(String params, String signalIp) {
		if(params==null) return null;
		JSONObject paramsobj = JSONObject.parseObject(params);
	    JSONObject rtnmap = hikAccess.setSchedule(paramsobj);
	    return rtnmap;
	}
	// 009
	static public JSONObject setScheme(String params, String signalIp) {
		if(params==null) return null;
		JSONObject paramsobj = JSONObject.parseObject(params);
	    JSONObject rtnmap = hikAccess.setScheme(paramsobj);
	    return rtnmap;
	}
	// 010
	static public JSONObject setSystemParam(String params, String signalIp) {
		if(params==null) return null;
		JSONObject paramsobj = JSONObject.parseObject(params);
	    JSONObject rtnmap = hikAccess.setSystemParam(paramsobj);
	    return rtnmap;
	}
	// 011
	static public JSONObject setVehicleDetector(String params, String signalIp) {
		if(params==null) return null;
		JSONObject paramsobj = JSONObject.parseObject(params);
	    JSONObject rtnmap = hikAccess.setVehicleDetector(paramsobj);
	    return rtnmap;
	}
	
	
	// 001
	static public JSONObject getChannelName(String params, String signalIp) {
		if(params==null) return null;
		JSONObject paramsobj = JSONObject.parseObject(params);
	    JSONObject rtnmap = hikAccess.getChannelName(paramsobj);
	    return rtnmap;
	}
	// 002
	static public JSONObject getChannelTable(String params, String signalIp) {
		if(params==null) return null;
		JSONObject paramsobj = JSONObject.parseObject(params);
	    JSONObject rtnmap = hikAccess.getChannelTable(paramsobj);
	    return rtnmap;
	}
	// 003
	static public JSONObject getCountdownParam(String params, String signalIp) {
		if(params==null) return null;
		JSONObject paramsobj = JSONObject.parseObject(params);
	    JSONObject rtnmap = hikAccess.getCountdownParam(paramsobj);
	    return rtnmap;
	}
	// 004
	static public JSONObject getDayPlan(String params, String signalIp) {
		if(params==null) return null;
		JSONObject paramsobj = JSONObject.parseObject(params);
	    JSONObject rtnmap = hikAccess.getDayPlan(paramsobj);
	    return rtnmap;
	}
	// 005
	static public JSONObject getDetectParam(String params, String signalIp) {
		if(params==null) return null;
		JSONObject paramsobj = JSONObject.parseObject(params);
	    JSONObject rtnmap = hikAccess.getDetectParam(paramsobj);
	    return rtnmap;
	}
	// 006
	static public JSONObject getFollowPhaseTable(String params, String signalIp) {
		if(params==null) return null;
		JSONObject paramsobj = JSONObject.parseObject(params);
	    JSONObject rtnmap = hikAccess.getFollowPhaseTable(paramsobj);
	    return rtnmap;
	}
	// 007
	static public JSONObject getPhaseTable(String params, String signalIp) {
		if(params==null) return null;
		JSONObject paramsobj = JSONObject.parseObject(params);
	    JSONObject rtnmap = hikAccess.getPhaseTable(paramsobj);
	    return rtnmap;
	}
	// 008
	static public JSONObject getSchedule(String params, String signalIp) {
		if(params==null) return null;
		JSONObject paramsobj = JSONObject.parseObject(params);
	    JSONObject rtnmap = hikAccess.getSchedule(paramsobj);
	    return rtnmap;
	}
	// 009
	static public JSONObject getScheme(String params, String signalIp) {
		if(params==null) return null;
		JSONObject paramsobj = JSONObject.parseObject(params);
	    JSONObject rtnmap = hikAccess.getScheme(paramsobj);
	    return rtnmap;
	}
	// 010
	static public JSONObject getSystemParam(String params, String signalIp) {
		if(params==null) return null;
		JSONObject paramsobj = JSONObject.parseObject(params);
	    JSONObject rtnmap = hikAccess.getSystemParam(paramsobj);
	    return rtnmap;
	}
	// 011
	static public JSONObject getVehicleDetector(String params, String signalIp) {
		if(params==null) return null;
		JSONObject paramsobj = JSONObject.parseObject(params);
	    JSONObject rtnmap = hikAccess.getVehicleDetector(paramsobj);
	    return rtnmap;
	}
	// GB2017 
	static public JSONObject getDeviceInfoGB2017(String params, String signalIp) {
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    if(params==null) return null;
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    if(paramsobj.containsKey("gb2017Type")) {
	    	String gb2017Type = paramsobj.getString("gb2017Type");
	    	if("HLYY".equals(gb2017Type)) {
	    		return CMD_HLYY2017_Action.getDeviceInfoObject(paramsobj, signalIp, wsClient);
	    	}
	    }
	    JSONObject rtnmap = CMD_GB2017_Action.getDeviceInfoObject(paramsobj, signalIp, wsClient);//hikAccess.stopConfigFile(paramsobj, signalIp, wsClient);
	    return rtnmap;	    
	}
	static public JSONObject getBasicInfoGB2017(String params, String signalIp) {
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    if(params==null) return null;
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    if(paramsobj.containsKey("gb2017Type")) {
	    	String gb2017Type = paramsobj.getString("gb2017Type");
	    	if("HLYY".equals(gb2017Type)) {
	    		return CMD_HLYY2017_Action.getBasicInfoObject(paramsobj, signalIp, wsClient);
	    	}
	    }
	    JSONObject rtnmap = CMD_GB2017_Action.getBasicInfoObject(paramsobj, signalIp, wsClient);//hikAccess.stopConfigFile(paramsobj, signalIp, wsClient);
	    return rtnmap;	    
	}
	static public JSONObject getLightGroupInfoGB2017(String params, String signalIp) {
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    if(params==null) return null;
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    if(paramsobj.containsKey("gb2017Type")) {
	    	String gb2017Type = paramsobj.getString("gb2017Type");
	    	if("HLYY".equals(gb2017Type)) {
	    		return CMD_HLYY2017_Action.getLightGroupInfoObject(paramsobj, signalIp, wsClient);
	    	}
	    }
	    JSONObject rtnmap = CMD_GB2017_Action.getLightGroupInfoObject(paramsobj, signalIp, wsClient);//hikAccess.stopConfigFile(paramsobj, signalIp, wsClient);
	    return rtnmap;	    
	}
	static public JSONObject getPhaseInfoGB2017(String params, String signalIp) {
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    if(params==null) return null;
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    if(paramsobj.containsKey("gb2017Type")) {
	    	String gb2017Type = paramsobj.getString("gb2017Type");
	    	if("HLYY".equals(gb2017Type)) {
	    		return CMD_HLYY2017_Action.getPhaseInfoObject(paramsobj, signalIp, wsClient);
	    	}
	    }
	    JSONObject rtnmap = CMD_GB2017_Action.getPhaseInfoObject(paramsobj, signalIp, wsClient);//hikAccess.stopConfigFile(paramsobj, signalIp, wsClient);
	    return rtnmap;	    
	}
	static public JSONObject getDetectorInfoGB2017(String params, String signalIp) {
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    if(params==null) return null;
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    if(paramsobj.containsKey("gb2017Type")) {
	    	String gb2017Type = paramsobj.getString("gb2017Type");
	    	if("HLYY".equals(gb2017Type)) {
	    		return CMD_HLYY2017_Action.getDetectorInfoObject(paramsobj, signalIp, wsClient);
	    	}
	    }
	    JSONObject rtnmap = CMD_GB2017_Action.getDetectorInfoObject(paramsobj, signalIp, wsClient);//hikAccess.stopConfigFile(paramsobj, signalIp, wsClient);
	    return rtnmap;	    
	}
	static public JSONObject getPhaseStageInfoGB2017(String params, String signalIp) {
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    if(params==null) return null;
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    if(paramsobj.containsKey("gb2017Type")) {
	    	String gb2017Type = paramsobj.getString("gb2017Type");
	    	if("HLYY".equals(gb2017Type)) {
	    		return CMD_HLYY2017_Action.getPhaseStageInfoObject(paramsobj, signalIp, wsClient);
	    	}
	    }
	    JSONObject rtnmap = CMD_GB2017_Action.getPhaseStageInfoObject(paramsobj, signalIp, wsClient);//hikAccess.stopConfigFile(paramsobj, signalIp, wsClient);
	    return rtnmap;	    
	}
	static public JSONObject getPhaseSecurityGB2017(String params, String signalIp) {
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    if(params==null) return null;
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    if(paramsobj.containsKey("gb2017Type")) {
	    	String gb2017Type = paramsobj.getString("gb2017Type");
	    	if("HLYY".equals(gb2017Type)) {
	    		return CMD_HLYY2017_Action.getPhaseSecurityObject(paramsobj, signalIp, wsClient);
	    	}
	    }
	    JSONObject rtnmap = CMD_GB2017_Action.getPhaseSecurityObject(paramsobj, signalIp, wsClient);//hikAccess.stopConfigFile(paramsobj, signalIp, wsClient);
	    return rtnmap;	    
	}
	static public JSONObject getPriorityInfoGB2017(String params, String signalIp) {
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    if(params==null) return null;
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    if(paramsobj.containsKey("gb2017Type")) {
	    	String gb2017Type = paramsobj.getString("gb2017Type");
	    	if("HLYY".equals(gb2017Type)) {
	    		return CMD_HLYY2017_Action.getPriorityInfoObject(paramsobj, signalIp, wsClient);
	    	}
	    }
	    JSONObject rtnmap = CMD_GB2017_Action.getPriorityInfoObject(paramsobj, signalIp, wsClient);//hikAccess.stopConfigFile(paramsobj, signalIp, wsClient);
	    return rtnmap;	    
	}
	static public JSONObject getSchemeInfoGB2017(String params, String signalIp) {
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    if(params==null) return null;
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    if(paramsobj.containsKey("gb2017Type")) {
	    	String gb2017Type = paramsobj.getString("gb2017Type");
	    	if("HLYY".equals(gb2017Type)) {
	    		return CMD_HLYY2017_Action.getSchemeInfoObject(paramsobj, signalIp, wsClient);
	    	}
	    }
	    JSONObject rtnmap = CMD_GB2017_Action.getSchemeInfoObject(paramsobj, signalIp, wsClient);//hikAccess.stopConfigFile(paramsobj, signalIp, wsClient);
	    return rtnmap;	    
	}
	static public JSONObject getTransitionLimitationGB2017(String params, String signalIp) {
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    if(params==null) return null;
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    if(paramsobj.containsKey("gb2017Type")) {
	    	String gb2017Type = paramsobj.getString("gb2017Type");
	    	if("HLYY".equals(gb2017Type)) {
	    		return CMD_HLYY2017_Action.getTransitionLimitationObject(paramsobj, signalIp, wsClient);
	    	}
	    }
	    JSONObject rtnmap = CMD_GB2017_Action.getTransitionLimitationObject(paramsobj, signalIp, wsClient);//hikAccess.stopConfigFile(paramsobj, signalIp, wsClient);
	    return rtnmap;	    
	}
	static public JSONObject getDayplanInfoGB2017(String params, String signalIp) {
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    if(params==null) return null;
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    if(paramsobj.containsKey("gb2017Type")) {
	    	String gb2017Type = paramsobj.getString("gb2017Type");
	    	if("HLYY".equals(gb2017Type)) {
	    		return CMD_HLYY2017_Action.getDayplanInfoObject(paramsobj, signalIp, wsClient);
	    	}
	    }
	    JSONObject rtnmap = CMD_GB2017_Action.getDayplanInfoObject(paramsobj, signalIp, wsClient);//hikAccess.stopConfigFile(paramsobj, signalIp, wsClient);
	    return rtnmap;	    
	}
	static public JSONObject getScheduleInfoGB2017(String params, String signalIp) {
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    if(params==null) return null;
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    if(paramsobj.containsKey("gb2017Type")) {
	    	String gb2017Type = paramsobj.getString("gb2017Type");
	    	if("HLYY".equals(gb2017Type)) {
	    		return CMD_HLYY2017_Action.getScheduleInfoObject(paramsobj, signalIp, wsClient);
	    	}
	    }
	    JSONObject rtnmap = CMD_GB2017_Action.getScheduleInfoObject(paramsobj, signalIp, wsClient);//hikAccess.stopConfigFile(paramsobj, signalIp, wsClient);
	    return rtnmap;	    
	}
	static public JSONObject getRunningStatusGB2017(String params, String signalIp) {
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    if(params==null) return null;
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    if(paramsobj.containsKey("gb2017Type")) {
	    	String gb2017Type = paramsobj.getString("gb2017Type");
	    	if("HLYY".equals(gb2017Type)) {
	    		return CMD_HLYY2017_Action.getRunningStatusObject(paramsobj, signalIp, wsClient);
	    	}
	    }
	    JSONObject rtnmap = CMD_GB2017_Action.getRunningStatusObject(paramsobj, signalIp, wsClient);//hikAccess.stopConfigFile(paramsobj, signalIp, wsClient);
	    return rtnmap;	    
	}
	static public JSONObject getTrafficDataGB2017(String params, String signalIp) {
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    if(params==null) return null;
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    if(paramsobj.containsKey("gb2017Type")) {
	    	String gb2017Type = paramsobj.getString("gb2017Type");
	    	if("HLYY".equals(gb2017Type)) {
	    		return CMD_HLYY2017_Action.getTrafficDataObject(paramsobj, signalIp, wsClient);
	    	}
	    }
	    JSONObject rtnmap = CMD_GB2017_Action.getTrafficDataObject(paramsobj, signalIp, wsClient);//hikAccess.stopConfigFile(paramsobj, signalIp, wsClient);
	    return rtnmap;	    
	}
	static public JSONObject getAlarmDataGB2017(String params, String signalIp) {
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    if(params==null) return null;
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    if(paramsobj.containsKey("gb2017Type")) {
	    	String gb2017Type = paramsobj.getString("gb2017Type");
	    	if("HLYY".equals(gb2017Type)) {
	    		return CMD_HLYY2017_Action.getAlarmDataObject(paramsobj, signalIp, wsClient);
	    	}
	    }
	    JSONObject rtnmap = CMD_GB2017_Action.getAlarmDataObject(paramsobj, signalIp, wsClient);//hikAccess.stopConfigFile(paramsobj, signalIp, wsClient);
	    return rtnmap;	    
	}
	static public JSONObject getTroubleInfoGB2017(String params, String signalIp) {
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    if(params==null) return null;
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    if(paramsobj.containsKey("gb2017Type")) {
	    	String gb2017Type = paramsobj.getString("gb2017Type");
	    	if("HLYY".equals(gb2017Type)) {
	    		return CMD_HLYY2017_Action.getTroubleInfoObject(paramsobj, signalIp, wsClient);
	    	}
	    }
	    JSONObject rtnmap = CMD_GB2017_Action.getTroubleInfoObject(paramsobj, signalIp, wsClient);//hikAccess.stopConfigFile(paramsobj, signalIp, wsClient);
	    return rtnmap;	    
	}
	static public JSONObject getOperatorLogGB2017(String params, String signalIp) {
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    if(params==null) return null;
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    JSONObject rtnmap = CMD_GB2017_Action.getOperatorLogObject(paramsobj, signalIp, wsClient);//hikAccess.stopConfigFile(paramsobj, signalIp, wsClient);
	    return rtnmap;	    
	}
	static public JSONObject getCenterControlGB2017(String params, String signalIp) {
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    if(params==null) return null;
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    if(paramsobj.containsKey("gb2017Type")) {
	    	String gb2017Type = paramsobj.getString("gb2017Type");
	    	if("HLYY".equals(gb2017Type)) {
	    		return CMD_HLYY2017_Action.getCenterControlObject(paramsobj, signalIp, wsClient);
	    	}
	    }
	    JSONObject rtnmap = CMD_GB2017_Action.getCenterControlObject(paramsobj, signalIp, wsClient);//hikAccess.stopConfigFile(paramsobj, signalIp, wsClient);
	    return rtnmap;	    
	}
	static public JSONObject getCommandPipeGB2017(String params, String signalIp) {
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    if(params==null) return null;
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    if(paramsobj.containsKey("gb2017Type")) {
	    	String gb2017Type = paramsobj.getString("gb2017Type");
	    	if("HLYY".equals(gb2017Type)) {
	    		return CMD_HLYY2017_Action.getCommandPipeObject(paramsobj, signalIp, wsClient);
	    	}
	    }
	    JSONObject rtnmap = CMD_GB2017_Action.getCommandPipeObject(paramsobj, signalIp, wsClient);//hikAccess.stopConfigFile(paramsobj, signalIp, wsClient);
	    return rtnmap;	    
	}
	static public JSONObject getLaneInfoGB2017(String params, String signalIp) {
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    if(params==null) return null;
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    JSONObject rtnmap = CMD_GB2017_Action.getLaneInfoObject(paramsobj, signalIp, wsClient);//hikAccess.stopConfigFile(paramsobj, signalIp, wsClient);
	    return rtnmap;	    
	}
	static public JSONObject getDetectorExInfoGB2017(String params, String signalIp) {
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    if(params==null) return null;
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    JSONObject rtnmap = CMD_GB2017_Action.getDetectorExInfoObject(paramsobj, signalIp, wsClient);//hikAccess.stopConfigFile(paramsobj, signalIp, wsClient);
	    return rtnmap;	    
	}
	static public JSONObject getPhaseListInfoGB2017(String params, String signalIp) {
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    if(params==null) return null;
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    JSONObject rtnmap = CMD_GB2017_Action.getPhaseListInfoObject(paramsobj, signalIp, wsClient);//hikAccess.stopConfigFile(paramsobj, signalIp, wsClient);
	    return rtnmap;	    
	}
	static public JSONObject getOverlapPhaseInfoGB2017(String params, String signalIp) {
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    if(params==null) return null;
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    JSONObject rtnmap = CMD_GB2017_Action.getOverlapPhaseInfoObject(paramsobj, signalIp, wsClient);//hikAccess.stopConfigFile(paramsobj, signalIp, wsClient);
	    return rtnmap;	    
	}
	static public JSONObject getG4InfoGB2017(String params, String signalIp) {
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    if(params==null) return null;
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    JSONObject rtnmap = CMD_GB2017_Action.getG4InfoObject(paramsobj, signalIp, wsClient);//hikAccess.stopConfigFile(paramsobj, signalIp, wsClient);
	    return rtnmap;	    
	}
	static public JSONObject getLightnessGB2017(String params, String signalIp) {
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    if(params==null) return null;
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    JSONObject rtnmap = CMD_GB2017_Action.getLightnessObject(paramsobj, signalIp, wsClient);//hikAccess.stopConfigFile(paramsobj, signalIp, wsClient);
	    return rtnmap;	    
	}
	static public JSONObject getVMSInfoGB2017(String params, String signalIp) {
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    if(params==null) return null;
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    JSONObject rtnmap = CMD_GB2017_Action.getVMSInfoObject(paramsobj, signalIp, wsClient);//hikAccess.stopConfigFile(paramsobj, signalIp, wsClient);
	    return rtnmap;	    
	}
	static public JSONObject getBRTInfoGB2017(String params, String signalIp) {
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    if(params==null) return null;
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    JSONObject rtnmap = CMD_GB2017_Action.getBRTInfoObject(paramsobj, signalIp, wsClient);//hikAccess.stopConfigFile(paramsobj, signalIp, wsClient);
	    return rtnmap;	    
	}
	static public JSONObject getPhaseExtendGB2017(String params, String signalIp) {
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    if(params==null) return null;
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    JSONObject rtnmap = CMD_GB2017_Action.getPhaseExtendObject(paramsobj, signalIp, wsClient);//hikAccess.stopConfigFile(paramsobj, signalIp, wsClient);
	    return rtnmap;	    
	}
	static public JSONObject getStrategyInfoGB2017(String params, String signalIp) {
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    if(params==null) return null;
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    JSONObject rtnmap = CMD_GB2017_Action.getStrategyInfoObject(paramsobj, signalIp, wsClient);//hikAccess.stopConfigFile(paramsobj, signalIp, wsClient);
	    return rtnmap;	    
	}
	static public JSONObject getPriorityExGB2017(String params, String signalIp) {
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    if(params==null) return null;
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    JSONObject rtnmap = CMD_GB2017_Action.getPriorityExObject(paramsobj, signalIp, wsClient);//hikAccess.stopConfigFile(paramsobj, signalIp, wsClient);
	    return rtnmap;	    
	}
	static public JSONObject getDataTableActionGB2017(String params, String signalIp) {
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    if(params==null) return null;
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    JSONObject rtnmap = CMD_GB2017_Action.getDataTableActionObject(paramsobj, signalIp, wsClient);//hikAccess.stopConfigFile(paramsobj, signalIp, wsClient);
	    return rtnmap;	    
	}
	static public JSONObject getGreenRatioGB2017(String params, String signalIp) {
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    if(params==null) return null;
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    JSONObject rtnmap = CMD_GB2017_Action.getGreenRatioObject(paramsobj, signalIp, wsClient);//hikAccess.stopConfigFile(paramsobj, signalIp, wsClient);
	    return rtnmap;	    
	}
	static public JSONObject getUtilsParamObject(String params, String signalIp) {
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    if(params==null) return null;
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    JSONObject rtnmap = CMD_GB2017_Action.getUtilsParamObject(paramsobj, signalIp, wsClient);//hikAccess.stopConfigFile(paramsobj, signalIp, wsClient);
	    return rtnmap;	    
	}
	static public JSONObject getLTEDevInfoObject(String params, String signalIp) {
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    if(params==null) return null;
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    JSONObject rtnmap = CMD_GB2017_Action.getLTEDevInfoObject(paramsobj, signalIp, wsClient);//hikAccess.stopConfigFile(paramsobj, signalIp, wsClient);
	    return rtnmap;	    
	}
	static public JSONObject getPresetPhaseObject(String params, String signalIp) {
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    if(params==null) return null;
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    JSONObject rtnmap = CMD_GB2017_Action.getPresetPhaseObject(paramsobj, signalIp, wsClient);//hikAccess.stopConfigFile(paramsobj, signalIp, wsClient);
	    return rtnmap;	    
	}
	static public JSONObject getControlDeviceObject(String params, String signalIp) {
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    if(params==null) return null;
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    JSONObject rtnmap = CMD_GB2017_Action.getControlDeviceObject(paramsobj, signalIp, wsClient);//hikAccess.stopConfigFile(paramsobj, signalIp, wsClient);
	    return rtnmap;	    
	}
	static public JSONObject getSpecialTaskObject(String params, String signalIp) {
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    if(params==null) return null;
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    JSONObject rtnmap = CMD_GB2017_Action.getSpecialTaskObject(paramsobj, signalIp, wsClient);//hikAccess.stopConfigFile(paramsobj, signalIp, wsClient);
	    return rtnmap;	    
	}
	static public JSONObject getParallelActionObject(String params, String signalIp) {
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    if(params==null) return null;
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    JSONObject rtnmap = CMD_GB2017_Action.getParallelActionObject(paramsobj, signalIp, wsClient);//hikAccess.stopConfigFile(paramsobj, signalIp, wsClient);
	    return rtnmap;	    
	}
	static public JSONObject getDetectorQueueObject(String params, String signalIp) {
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    if(params==null) return null;
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    JSONObject rtnmap = CMD_GB2017_Action.getDetectorQueueObject(paramsobj, signalIp, wsClient);//hikAccess.stopConfigFile(paramsobj, signalIp, wsClient);
	    return rtnmap;	    
	}
	static public JSONObject getVmsLaneActionObject(String params, String signalIp) {
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    if(params==null) return null;
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    JSONObject rtnmap = CMD_GB2017_Action.getVmsLaneActionObject(paramsobj, signalIp, wsClient);//hikAccess.stopConfigFile(paramsobj, signalIp, wsClient);
	    return rtnmap;	    
	}
	static public JSONObject getPedstrainPreemptActionObject(String params, String signalIp) {
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    if(params==null) return null;
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    JSONObject rtnmap = CMD_GB2017_Action.getPedstrainPreemptActionObject(paramsobj, signalIp, wsClient);//hikAccess.stopConfigFile(paramsobj, signalIp, wsClient);
	    return rtnmap;	    
	}
	static public JSONObject getTrainPreemptActionObject(String params, String signalIp) {
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    if(params==null) return null;
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    JSONObject rtnmap = CMD_GB2017_Action.getTrainPreemptActionObject(paramsobj, signalIp, wsClient);//hikAccess.stopConfigFile(paramsobj, signalIp, wsClient);
	    return rtnmap;	    
	}
	// NTCIP interface
	static public JSONObject getNtcIPData(String params, String signalIp) {
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    if(params==null) return null;
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    JSONObject rtnmap = NTCIPCommonAction.queryNtcIP(paramsobj, signalIp, wsClient);//hikAccess.stopConfigFile(paramsobj, signalIp, wsClient);
	    return rtnmap;	 
	}
	static public JSONObject setNtcIPData(String params, String signalIp) {
	    WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
	    if(wsClient==null) return null;
	    if(params==null) return null;
	    JSONObject paramsobj = JSONObject.parseObject(params);
	    JSONObject rtnmap = NTCIPCommonAction.setNtcIP(paramsobj, signalIp, wsClient);//hikAccess.stopConfigFile(paramsobj, signalIp, wsClient);
	    return rtnmap;	 
	}
}
