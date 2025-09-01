package webservice;

import com.alibaba.fastjson.JSONObject;
import com.smp2.annuniatorService.toolsZX.DataPublishModeJsonStyleA;
import com.smp2.collections.StatusSetAllDevices;
import com.smp.extendunit.AutoGuardLine.*;
import com.smp.sysSet.action.BasicGuardDefAction;
import com.smp.sysSet.action.SingletonCommonAction;

public class SignalListenSMP2 {
	public String HelloSMP2() {
		try {
			BasicGuardDefAction defAction = new BasicGuardDefAction();
			defAction.testAdd();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return "Hello, SMP2!!";
	}
	// 对接数据库接口 
	public String basicGuardDefTbAction(String params, String signalIP) {
		try {
			BasicGuardDefAction defAction = new BasicGuardDefAction();
			return defAction.parse(params);
		}catch(Exception e) {
			e.printStackTrace();
		}
		return "";
	}
	public String GetCarFlowDataDB(String params, String signalIP){
		try {
			JSONObject jsonobj = null;
			//JSONObject.
			jsonobj = DataPublishModeJsonStyleA.GetCarFlowData(params, signalIP);
			if(jsonobj==null) return "";
			return jsonobj.toJSONString();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return "";
	}
	public String getTrajectoryPoints(String params, String signalIP) {
		try {
			return SingletonCommonAction.trajectoryAction.queryTrajectoryByCrossIds(params);
		}catch(Exception e) {
			e.printStackTrace();
		}
		return "";
	}
	public String setTrajectoryPoints(String params, String signalIP) {
		try {
			//System.out.println(signalIP+ " -- " +params);
			if("mode-single".equals(signalIP)) return SingletonCommonAction.trajectoryAction.updateTrajectoryByCrossIds(params);	// 单独更新特定路段
			return SingletonCommonAction.trajectoryAction.processVertexData(params);
		}catch(Exception e) {
			e.printStackTrace();
		}
		return "";
	}
	// 基础信息数据库
	public String getBasicDataLanes(String params, String signalIP) {
		try {
			return SingletonCommonAction.getBasicDataLanes(params, signalIP);
		}catch(Exception e) {
			e.printStackTrace();
		}
		return "";
	}
	public String getBasicDataPhases(String params, String signalIP) {
		try {
			return SingletonCommonAction.getBasicSignalPhase(params, signalIP);
		}catch(Exception e) {
			e.printStackTrace();
		}
		return "";
	}
	// 对接状态接口
//	public String getRunningStatus4Device(String params, String signalIP) {
//		try {
//			JSONObject jsonobj = null;
//			//JSONObject.
//			jsonobj = DataPublishModeJsonStyleA.GetCarFlowData(params, signalIP);
//			if(jsonobj==null) return "";
//			return jsonobj.toJSONString();
//		}catch(Exception e) {
//			
//		}
//		return "";
//	}
	// 对接信号机服务程序接口 
	// GuardLines Method
	public String getGuardLinesToken(String params){
		try {
			JSONObject jsonobj = null;
			jsonobj = DataPublishModeJsonStyleA.getGuardLinesToken(params);
			if(jsonobj==null) return "";
			return jsonobj.toJSONString();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return "";
	}
	public String getGuardLinesCrosses(String params){
		
		try {
			JSONObject jsonobj = null;
			jsonobj = DataPublishModeJsonStyleA.getGuardLinesCrosses(params);
			if(jsonobj==null) return "";
			return jsonobj.toJSONString();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return "";
	}
	// AutoGuardLine
	public String AutoGuardLineAction(String params, String action){
		try {
			JSONObject jsonobj = null;
			jsonobj = AutoGuardLineAction.autoguardLineAction01(params, action);
			if(jsonobj==null) return "";
			return jsonobj.toJSONString();
		}catch(Exception e) {
			
		}
		return "";
	}
	// Common 
	public String SetCommonCmd(String params){
		try {
			JSONObject jsonobj = null;
			jsonobj = DataPublishModeJsonStyleA.SetCommonCmd(params);
			if(jsonobj==null) return "";
			return jsonobj.toJSONString();
		}catch(Exception e) {
			
		}
		return "";
	}
	public String SetGuardControl(String params){
		try {
			JSONObject jsonobj = null;
			jsonobj = DataPublishModeJsonStyleA.SetGuardControl(params);
			if(jsonobj==null) return "";
			return jsonobj.toJSONString();
		}catch(Exception e) {
			
		}
		return "";
	}
	
	public String SetGuardControl_Linkong(String params){
		try {
			JSONObject jsonobj = null;
			jsonobj = DataPublishModeJsonStyleA.SetGuardControl_Linkong(params);
			if(jsonobj==null) return "";
			return jsonobj.toJSONString();
		}catch(Exception e) {
			
		}
		return "";
	}
	public String SetGuardControlWithAthority(String params){
		try {
			JSONObject jsonobj = null;
			jsonobj = DataPublishModeJsonStyleA.SetGuardControlWithAthority(params);
			if(jsonobj==null) return "";
			return jsonobj.toJSONString();
		}catch(Exception e) {
			
		}
		return "";
	}
	public String SetCustomGuardControl(String params){
		try {
			JSONObject jsonobj = null;
			jsonobj = DataPublishModeJsonStyleA.SetCustomGuardControl(params);
			if(jsonobj==null) return "";
			return jsonobj.toJSONString();
		}catch(Exception e) {
			
		}
		return "";
	}
	public String SetChannelGuardControl(String params){
		try {
			JSONObject jsonobj = null;
			jsonobj = DataPublishModeJsonStyleA.SetChannelGuardControl(params);
			if(jsonobj==null) return "";
			return jsonobj.toJSONString();
		}catch(Exception e) {
			
		}
		return "";
	}
	public String SetSignalSubScription(String params){
		try {
			JSONObject jsonobj = null;
			jsonobj = DataPublishModeJsonStyleA.SetSignalSubScription(params);
			if(jsonobj==null) return "";
			return jsonobj.toJSONString();
		}catch(Exception e) {
			
		}
		return "";
	}
	// Set
	public String SetSignalTimeCheckMode(String params){
		try {
			JSONObject jsonobj = null;
			jsonobj = DataPublishModeJsonStyleA.SetSignalTimeCheck(params);
			if(jsonobj==null) return "";
			return jsonobj.toJSONString();
		}catch(Exception e) {
			
		}
		return "";
	}
	public String SetSignalScheme(String params, String signalIP){
		try {
			JSONObject jsonobj = null;
			//JSONObject.
			jsonobj = DataPublishModeJsonStyleA.SchemeSet(params, signalIP);
			if(jsonobj==null) return "";
			return jsonobj.toJSONString();
		}catch(Exception e) {
			
		}
		return "";
	}
	public String SetSignalSchemeNew(String params, String signalIP){
		try {
			JSONObject jsonobj = null;
			//JSONObject.
			jsonobj = DataPublishModeJsonStyleA.SchemeSetNew(params, signalIP);
			if(jsonobj==null) return "";
			return jsonobj.toJSONString();
		}catch(Exception e) {
			
		}
		return "";
	}
	// Get
	public String GetSignalTimeCheckMode(){
		try {
			JSONObject jsonobj = null;
			jsonobj = DataPublishModeJsonStyleA.GetSignalTimeCheck();
			if(jsonobj==null) return "";
			return jsonobj.toJSONString();
		}catch(Exception e) {
			
		}
		return "";
	}	
	public String GetSignalScheme(String params, String signalIP){
		try {
			JSONObject jsonobj = null;
			jsonobj = DataPublishModeJsonStyleA.SchemeGet(params, signalIP);
			if(jsonobj==null) return "";
			return jsonobj.toJSONString();
		}catch(Exception e) {
			
		}
		return "";
	}
	public String GetBrtPhaseSetting(String params, String signalIP){
		try {
			JSONObject jsonobj = null;
			jsonobj = DataPublishModeJsonStyleA.BrtPhaseSettingGet(params, signalIP);
			if(jsonobj==null) return "";
			return jsonobj.toJSONString();
		}catch(Exception e) {
			
		}
		return "";
	}
	public String GetSignalBrt(String params, String signalIP){
		try {
			JSONObject jsonobj=null;
			jsonobj = DataPublishModeJsonStyleA.SignalBRTGet(params, signalIP);
			if(jsonobj==null) return "";
			return jsonobj.toJSONString();
		}catch(Exception e) {
			
		}
		return "";
	}
	public String GetLightsChannel(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.LoadLightsGet(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String GetSignalBaseInfo(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.SignalBaseInfo(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String GetSignalDailyPlan(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.DailyPlanGet(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}	
	public String GetSignalDailyPlan2(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.DailyPlanGet2(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}	
	public String GetSignalWeekSchedule(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.WeekScheduleGet(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String GetSignalHolidaySchedule(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.HolidayScheduleGet(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}	
	public String GetSignalSpecialSchedule(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.SpecialScheduleGet(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}	
	// Del
	public String DelDailyPlan(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.DailyPlanDel(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	// 对接状态管理接口
	public void UpdateAnnuniatorServer() throws Exception{
		StatusSetAllDevices.setRequiredUpdateWithReload();
	}
	public String UpdateOneCross(String params, String signalIP) throws Exception{
		if("online".equals(params)) {
			JSONObject ret = StatusSetAllDevices.getOnlineStatus(signalIP);
			return ret.toJSONString();
		}else if("runmode".equals(params)) {
			JSONObject ret = StatusSetAllDevices.getGuardStatus(signalIP);
			return ret.toJSONString();
		}
		return StatusSetAllDevices.checkNewDevice(signalIP);
	}
	public String getAllAnnuniatorsBasicInfo(String params) throws Exception{
		JSONObject jsonobj = null;
		if(params!=null && params.isEmpty()==false && ("Mode4GVideo".endsWith(params))) {
			return DataPublishModeJsonStyleA.getSignalList_4GInVideo("44.44.44.44").toJSONString();
		}else {
			jsonobj = StatusSetAllDevices.getAllBasicCurrentInfoWithGuardLines(params);
			if(jsonobj == null) return "";
			return jsonobj.toJSONString();
		}
	}
	public String GetAnnuniatoList() throws Exception{
		return "";
	}

	/////============================================================	
	public String SignalOnlineGet(String params, String signalIP) throws Exception{		
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.SignalOnlineGet(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String CrossingChannelizationInfoGet(String params, String signalIP) throws Exception{		
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal003Get(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String CrossingChannelizationInfo2DB(String params, String signalIP) throws Exception{		
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal003Get2DB(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}	
	public String CrossingChannelizationInfoSet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal003Set(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}	
	public String OutputConfigurationGet(String params, String signalIP){
		try {
			JSONObject jsonobj=null;
			jsonobj = DataPublishModeJsonStyleA.Signal004Get(params, signalIP);
			if(jsonobj==null) return "";
			return jsonobj.toJSONString();
		}catch(Exception e) {
			
		}
		return "";
	}
	public String OutputConfigurationSet(String params, String signalIP){
		try {
			JSONObject jsonobj=null;
			jsonobj = DataPublishModeJsonStyleA.Signal004Set(params, signalIP);
			if(jsonobj==null) return "";
			return jsonobj.toJSONString();
		}catch(Exception e) {
			
		}
		return "";
	}
	public String DetectorConfigurationGet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal005Get(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String DetectorConfigurationSet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal005Set(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}	
	public String CurrentControlSchemeGet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal007Get(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String CurrentControlSchemeSet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal007Set(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}	
	public String CenterManualControlSet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal010Set(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}	
	public String PresetGreenLightPhaseDel(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal011Del(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}	
	public String PresetGreenLightPhaseGet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal011Get(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String PresetGreenLightPhaseSet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal011Set(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}	
	public String CenterSecretControlDel(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal012Del(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}	
	public String CenterSecretControlGet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal012Get(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();		
	}
	public String CenterSecretControlSet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal012Set(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();	
	}	
	
	public String DailyScheduleForWeeklyGet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal013Get(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();	
	}
	public String DailyScheduleForWeeklySet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal013Set(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();	
	}	
	
	public String TimeIntervalScheduleDel(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal014Del(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}	
	public String TimeIntervalScheduleGet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal014Get(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String TimeIntervalScheduleSet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal014Set(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}

	public String DailyPlanDel(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal015Del(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}	
	public String DailyPlanGet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal015Get(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String DailyPlanSet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal015Set(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}	
	
	public String SignalTimeGet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.SignalTimeGet(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String SignalTimeSet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.SignalTimeSet(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}

	public String SignalTimeNew_Get(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal017NewGet(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String SignalTimeNewSet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal017NewSet(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}	
	
	public String FaultInfoDel(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal018Del(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}		
	public String FaultInfoGet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal018Get(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}	
	
	public String DetectionPeriodGet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal021Get(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String DetectionPeriodSet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal021Set(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}	

	public String ControlSchemeListGet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal022Get(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}

	public String RestartNewsSet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal023Set(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}

	public String ConflictRulesGet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal024Get(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String ConflictRulesSet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal024Set(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}

	public String IPAddressAndPortGet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal025Get(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String IPAddressAndPortSet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal025Set(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}

	public String PedestrianLightsGet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal026Get(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String PedestrianLightsSet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal026Set(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}	
	
	public String DiagnosticDebugModeGet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal027Get(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String DiagnosticDebugModeSet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal027Set(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	
	public String DeviceInformationGet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal028Get(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String DeviceInformationSet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal028Set(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	
	public String BasicParameterSettingsGet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal029Get(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String BasicParameterSettingsSet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal029Set(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	
	public String ExpirationPeriodGet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal030Get(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String ExpirationPeriodSet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal030Set(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	
	public String TrafficSignsDayplanDel(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal031Del(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}	
	public String TrafficSignsDayplanGet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal031Get(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String TrafficSignsDayplanSet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal031Set(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}

	public String TrafficSignsDel(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal032Del(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}	
	public String TrafficSignsGet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal032Get(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String TrafficSignsSet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal032Set(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}	
	
	public String InPhaseControlSet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal033Set(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}	
	
	public String AssignationPhaseControlSet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal034Set(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}

	public String CenterManualSecretControlSet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal035Set(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}

	public String AdjacentOverflowControlSet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal036Set(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}	
	
	public String TrainPriorityControlGet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal037Get(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String TrainPriorityControlSet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal037Set(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}	

	public String BusPriorityControlDel(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal038Del(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}	
	public String BusPriorityControlGet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal038Get(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String BusPriorityControlSet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal038Set(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}	
	
	public String SerialNumberGet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal039Get(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}

	public String TouchScreenManualControlSet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal040Set(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}	

	public String SpecialHoursDel(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal041Del(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}	
	public String SpecialHoursGet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal041Get(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String SpecialHoursSet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal041Set(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}	

	public String CurrentScheduleGet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal042Get(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}	
	
	public String CheckTimeGet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal043Get(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String CheckTimeSet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal043Set(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}

	public String LightGroupBrightnessGet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal044Get(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String LightGroupBrightnessSet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal044Set(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}	
	
	public String PedestrianCrossingGet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal045Get(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String PedestrianCrossingSet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal045Set(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}	
	
	public String ControlPriorityGet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal046Get(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String ControlPrioritySet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal046Set(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}	

	public String InductionInfoDel(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal047Del(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}	
	public String InductionInfoGet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal047Get(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String InductionInfoSet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal047Set(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}	

	public String TemperatureGet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal048Get(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}	
	
	public String InductionInfoControlGet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal050Get(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String InductionInfoControlSet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal050Set(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}	

	public String MobilePhoneAlarmDel(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal055Del(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}	
	public String MobilePhoneAlarmGet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal055Get(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String MobilePhoneAlarmSet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal055Set(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}	

	public String TrafficGudiceScreenDel(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal056Del(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}	
	public String TrafficGudiceScreenGet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal056Get(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String TrafficGudiceScreenSet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal056Set(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}	
	
	public String DegradedModeConfigGet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal057Get(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String DegradedModeConfigSet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal057Set(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}	

	public String CommunicationPortSettingsGet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal058Get(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String CommunicationPortSettingsSet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal058Set(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}	
	
	public String SystemComponentsGet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal059Get(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String SystemComponentsSet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal059Set(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}	

	public String CrossingInformationGet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal060Get(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String CrossingInformationSet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal060Set(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}	

	public String OperationalRecordsDel(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal061Del(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}	
	public String OperationalRecordsGet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal061Get(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}	
	
	public String CopySignalSet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal062Set(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}	
	
	public String ChannelDetectionConfigurationGet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal063Get(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String ChannelDetectionConfigurationSet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal063Set(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	
	public String ChannelConfigurationGet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal064Get(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String ChannelConfigurationSet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal064Set(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}	
	
	public String TGuidanceTemplateDel(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal065Del(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}	
	public String TGuidanceTemplateGet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal065Get(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String TGuidanceTemplateSet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal065Set(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}

	public String TGuidanceRuleDel(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal066Del(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}	
	public String TGuidanceRuleGet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal066Get(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String TGuidanceRuleSet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal066Set(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}	
	
	public String GuardSwitchGet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal067Get(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String GuardSwitchSet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal067Set(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}	

	public String AutomaticSwitchGet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal068Get(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String AutomaticSwitchSet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal068Set(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}	

	public String ConfigExtensionAGet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal070Get(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String ConfigExtensionASet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal070Set(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}	
	
	public String VoltageCurrentValueGet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal246Get(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}

	public String BRTPhaseSettingDel(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal251Del(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}	
	public String BRTPhaseSettingGet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal251Get(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String BRTPhaseSettingSet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal251Set(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}	

	public String ConventionalCountdownGet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal252Get(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String ConventionalCountdownSet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal252Set(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}	
	
	public String VoltageDetectionThresholdGet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal254Get(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String VoltageDetectionThresholdSet(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.Signal254Set(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}	

	/////=======================Ladar Info===========================
	public String LadarInfoUpdate(String params, String signalIP) throws Exception{
		//System.out.println("LadarInfoUpdate - "+params);
		String signalip = StatusSetAllDevices.getSignalIPByLadarIP(signalIP);
		System.out.println("LadarInfoUpdate find - "+signalip);
		if(signalip==null) return "";
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.SetTrafficInfo2Signal4U(params, signalip);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	///////////////////////////////4U////////////////////////////////////////
	public String SetSignalTime4U(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.SetSignalTime4U(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}

	public String GetSignalTime4U(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.GetSignalTime4U(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	
	public String SetCoilParam4U(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.SetCoilParam4U(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	
	public String GetCoilParam4U(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.GetCoilParam4U(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}

	public String GetPrdListCur4U(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.GetPrdListCur4U(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}


	public String GetPrdList4U(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.GetPrdList4U(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}

	public String SetPrdList4U(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.SetPrdList4U(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}

	public String GetTrouble4U(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.GetTrouble4U(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}

	public String ClearAllTrouble4U(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.ClearAllTrouble4U(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}

	public String ForceChangeState4U(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.ForceChangeState4U(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}

	public String SetCtrlMode4U(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.SetCtrlMode4U(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}

	public String GetCtrlMode4U(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.GetCtrlMode4U(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}

	public String StepAcion4U(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.StepAcion4U(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}

	public String GetPrjCur4U(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.GetPrjCur4U(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}

	public String GetGLedTimeCurPhrase4U(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.GetGLedTimeCurPhrase4U(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}

	public String GetProject4U(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.GetProject4U(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}

	public String GetBRT4U(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.GetBRT4U(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}

	public String GetGreenConflict4U(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.GetGreenConflict4U(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}

	public String SetGreenConflict4U(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.SetGreenConflict4U(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}

	public String GetOutDetect4U(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.GetOutDetect4U(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}

	public String SetOutDetect4U(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.SetOutDetect4U(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}

	public String CancelCtrl4U(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.CancelCtrl4U(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}

	public String ResetAction4U(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.ResetAction4U(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}

	public String SetLedRTClr4U(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.SetLedRTClr4U(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}

	public String SetProject4U(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.SetProject4U(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}

	public String SetGreenBand4U(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.SetGreenBand4U(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}

	public String GetGreenBand4U(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.GetGreenBand4U(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}

	public String SetBRT4U(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.SetBRT4U(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}

	public String QueryFlow4U(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.QueryFlow4U(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String QueryRealtimeInfo4U(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.QueryRealtimeInfo4U(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String SetSensingParam4U(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.SetSensingParam4U(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String GetSensingParam4U(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.GetSensingParam4U(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	
	
	// Jari 
	public String QueryLaneParamsJari(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.QueryLaneParamsJari(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String SetLaneParamsJari(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.SetLaneParamsJari(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String QueryPhaseCrashJari(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.QueryPhaseCrashJari(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String SetPhaseCrashJari(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.SetPhaseCrashJari(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String QueryPhaseParamsJari(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.QueryPhaseParamsJari(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	
	public String SetPhaseParamsJari(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.SetPhaseParamsJari(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String QueryScheduleJari(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.QueryScheduleJari(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String ClearScheduleJari(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.ClearScheduleJari(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String SetScheduleJari(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.SetScheduleJari(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String QuerySchemeParamJari(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.QuerySchemeParamJari(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	
	public String SetSchemeParamJari(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.SetSchemeParamJari(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String QuerySchemeTableJari(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.QuerySchemeTableJari(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	
	public String SetSchemeTableJari(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.SetSchemeTableJari(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String QuerySignalTimeJari(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.QuerySignalTimeJari(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String SetSignalTimeJari(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.SetSignalTimeJari(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}	
	
	public String SetCommonParamJari(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.SetCommonParamJari(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String QueryCommonParamJari(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.QueryCommonParamJari(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}

	public String QueryStageJari(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.QueryStageJari(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	
	public String SetStageJari(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.SetStageJari(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String QueryDayplanJari(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.QueryDayplanJari(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	
	public String SetDayplanJari(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.SetDayplanJari(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	// hisense
	public String QueryAllConfigHisense(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.QueryAllConfigHisense(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String QueryDayPlanHisense(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.QueryDayPlanHisense(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String SetDayPlanHisense(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.SetDayPlanHisense(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String QueryScheduleHisense(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.QueryScheduleHisense(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String SetScheduleHisense(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.SetScheduleHisense(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String ActionStopPhaseHisense(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.ActionStopPhaseHisense(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String QueryStrategyConfigHisense(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.QueryStrategyConfigHisense(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String SetStrategyConfigHisense(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.SetStrategyConfigHisense(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String QueryUnitParamsHisense(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.QueryUnitParamsHisense(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String SetUnitParamsHisense(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.SetUnitParamsHisense(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String QueryChannelInfoHisense(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.QueryChannelInfoHisense(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	
	// hikvision
	// 访问海康配置之前，必须先通过这个接口获取accesskey，如果有人占用，则不允许访问
	// 每次只允许一个人访问，每次只允许修改一台信号机
	public String getControlModeHK(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.getControlModeHK(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}	
	public String setControlModeHK(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.setControlModeHK(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String getCurPhaseNameHK(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.getCurPhaseNameHK(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String getCurSchemeNameHK(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.getCurSchemeNameHK(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String guardControlHK(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.guardControlHK(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String guardControlHK2020(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.guardControlHK2020(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String queryAllConfigHK2020(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.queryAllConfigHK2020(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	
	public String resetHkDevice(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.resetHkDevice(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String rebootHkDevice(String params, String signalIP) throws Exception{
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.rebootHkDevice(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String readyConfigFile(String params, String signalIP) throws Exception {
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.readyConfigFile(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	// 修改内容，需要写入信号机才能生效
	public String writeConfigFile(String params, String signalIP) throws Exception {
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.writeConfigFile(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	// 修改完毕后，必须调用停止修改接口，允许其它用户访问修改接口
	public String stopConfigFile(String params, String signalIP) throws Exception {
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.stopConfigFile(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	// 修改过程中如果时间不够，可以调用这个接口，更新许可操作的时间
	public String updateAccessPermit(String params, String signalIP) throws Exception {
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.updateAccessPermit(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	
	// 001
	public String setChannelName(String params, String signalIP) {
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.setChannelName(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	// 002
	public String setChannelTable(String params, String signalIP) {
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.setChannelTable(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	// 003
	public String setCountdownParam(String params, String signalIP) {
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.setCountdownParam(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	// 004
	public String setDayPlan(String params, String signalIP) {
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.setDayPlan(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	// 005
	public String setDetectParam(String params, String signalIP) {
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.setDetectParam(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	// 006
	public String setFollowPhaseTable(String params, String signalIP) {
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.setFollowPhaseTable(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	// 007
	public String setPhaseTable(String params, String signalIP) {
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.setPhaseTable(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	// 008
	public String setSchedule(String params, String signalIP) {
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.setSchedule(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	// 009
	public String setScheme(String params, String signalIP) {
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.setScheme(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	// 010
	public String setSystemParam(String params, String signalIP) {
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.setSystemParam(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	// 011
	public String setVehicleDetector(String params, String signalIP) {
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.setVehicleDetector(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	
	
	// 001
	public String getChannelName(String params, String signalIP) {
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.getChannelName(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	// 002
	public String getChannelTable(String params, String signalIP) {
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.getChannelTable(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	// 003
	public String getCountdownParam(String params, String signalIP) {
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.getCountdownParam(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	// 004
	public String getDayPlan(String params, String signalIP) {
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.getDayPlan(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	// 005
	public String getDetectParam(String params, String signalIP) {
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.getDetectParam(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	// 006
	public String getFollowPhaseTable(String params, String signalIP) {
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.getFollowPhaseTable(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	// 007
	public String getPhaseTable(String params, String signalIP) {
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.getPhaseTable(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	// 008
	public String getSchedule(String params, String signalIP) {
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.getSchedule(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	// 009
	public String getScheme(String params, String signalIP) {
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.getScheme(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	// 010
	public String getSystemParam(String params, String signalIP) {
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.getSystemParam(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	// 011
	public String getVehicleDetector(String params, String signalIP) {
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.getVehicleDetector(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	// GB2017 
	public String getDeviceInfoGB2017(String params, String signalIP) {
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.getDeviceInfoGB2017(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String getBasicInfoGB2017(String params, String signalIP) {
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.getBasicInfoGB2017(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String getLightGroupInfoGB2017(String params, String signalIP) {
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.getLightGroupInfoGB2017(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String getPhaseInfoGB2017(String params, String signalIP) {
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.getPhaseInfoGB2017(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String getDetectorInfoGB2017(String params, String signalIP) {
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.getDetectorInfoGB2017(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String getPhaseStageInfoGB2017(String params, String signalIP) {
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.getPhaseStageInfoGB2017(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String getPhaseSecurityGB2017(String params, String signalIP) {
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.getPhaseSecurityGB2017(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String getPriorityInfoGB2017(String params, String signalIP) {
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.getPriorityInfoGB2017(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String getSchemeInfoGB2017(String params, String signalIP) {
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.getSchemeInfoGB2017(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String getTransitionLimitationGB2017(String params, String signalIP) {
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.getTransitionLimitationGB2017(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String getDayplanInfoGB2017(String params, String signalIP) {
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.getDayplanInfoGB2017(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String getScheduleInfoGB2017(String params, String signalIP) {
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.getScheduleInfoGB2017(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String getRunningStatusGB2017(String params, String signalIP) {
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.getRunningStatusGB2017(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String getTrafficDataGB2017(String params, String signalIP) {
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.getTrafficDataGB2017(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String getAlarmDataGB2017(String params, String signalIP) {
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.getAlarmDataGB2017(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String getTroubleInfoGB2017(String params, String signalIP) {
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.getTroubleInfoGB2017(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String getOperatorLogGB2017(String params, String signalIP) {
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.getOperatorLogGB2017(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String getCenterControlGB2017(String params, String signalIP) {
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.getCenterControlGB2017(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String getCommandPipeGB2017(String params, String signalIP) {
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.getCommandPipeGB2017(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String getLaneInfoGB2017(String params, String signalIP) {
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.getLaneInfoGB2017(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String getDetectorExInfoGB2017(String params, String signalIP) {
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.getDetectorExInfoGB2017(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String getPhaseListInfoGB2017(String params, String signalIP) {
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.getPhaseListInfoGB2017(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String getOverlapPhaseInfoGB2017(String params, String signalIP) {
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.getOverlapPhaseInfoGB2017(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String getG4InfoGB2017(String params, String signalIP) {
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.getG4InfoGB2017(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String getLightnessGB2017(String params, String signalIP) {
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.getLightnessGB2017(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String getVMSInfoGB2017(String params, String signalIP) {
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.getVMSInfoGB2017(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String getBRTInfoGB2017(String params, String signalIP) {
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.getBRTInfoGB2017(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String getPhaseExtendGB2017(String params, String signalIP) {
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.getPhaseExtendGB2017(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String getStrategyInfoGB2017(String params, String signalIP) {
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.getStrategyInfoGB2017(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String getPriorityExGB2017(String params, String signalIP) {
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.getPriorityExGB2017(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String getDataTableActionGB2017(String params, String signalIP) {
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.getDataTableActionGB2017(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String getGreenRatioGB2017(String params, String signalIP) {
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.getGreenRatioGB2017(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String getUtilsParamObject(String params, String signalIP) {
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.getUtilsParamObject(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String getLTEDevInfoObject(String params, String signalIP) {
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.getLTEDevInfoObject(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String getPresetPhaseObject(String params, String signalIP) {
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.getPresetPhaseObject(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String getControlDeviceObject(String params, String signalIP) {
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.getControlDeviceObject(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String getSpecialTaskObject(String params, String signalIP) {
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.getSpecialTaskObject(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String getParallelActionObject(String params, String signalIP) {
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.getParallelActionObject(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String getDetectorQueueObject(String params, String signalIP) {
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.getDetectorQueueObject(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String getVmsLaneActionObject(String params, String signalIP) {
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.getVmsLaneActionObject(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String getPedstrainPreemptActionObject(String params, String signalIP) {
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.getPedstrainPreemptActionObject(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String getTrainPreemptActionObject(String params, String signalIP) {
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.getTrainPreemptActionObject(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String getNtcIPDataActionObject(String params, String signalIP) {
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.getNtcIPData(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	public String setNtcIPDataActionObject(String params, String signalIP) {
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.setNtcIPData(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
}
