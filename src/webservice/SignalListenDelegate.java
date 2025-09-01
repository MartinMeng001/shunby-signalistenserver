package webservice;

import com.alibaba.fastjson.JSONObject;
import com.smp2.annuniatorService.toolsZX.DataPublishModeJsonStyleA;

@javax.jws.WebService(targetNamespace = "http://webservice/", serviceName = "SignalListenService", portName = "SignalListenPort")
//@javax.jws.WebService(targetNamespace = "http://webservice/", serviceName = "SignalListenService", portName = "SignalListenDelegate")
public class SignalListenDelegate {

	webservice.SignalListen signalListen = new webservice.SignalListen();
	webservice.SignalListenSMP2 signalListenSMP2 = new webservice.SignalListenSMP2();
	
	/* SMP2 INTERFACE */
	public String SayHelloSMP2() {
		return signalListenSMP2.HelloSMP2();
	}
	// 对接数据库接口 
	public String basicGuardDefTbAction(String params, String signalIP) {
		try {
			return signalListenSMP2.basicGuardDefTbAction(params, signalIP);
		}catch(Exception e) {
			e.printStackTrace();
		}
		return "";
	}
	public String GetCarFlowDataDB(String params, String signalIP) {
		try {
			return signalListenSMP2.GetCarFlowDataDB(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String getTrajectoryPoints(String params, String signalIP) {
		try {
			return signalListenSMP2.getTrajectoryPoints(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String setTrajectoryPoints(String params, String signalIP) {
		try {
			return signalListenSMP2.setTrajectoryPoints(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	// 基础信息数据库
	public String getBasicDataLanesDB(String params, String signalIP) {
		try {
			return signalListenSMP2.getBasicDataLanes(params, signalIP);
		}catch(Exception e) {
			e.printStackTrace();
		}
		return "";
	}
	public String getBasicDataPhasesDB(String params, String signalIP) {
		try {
			return signalListenSMP2.getBasicDataPhases(params, signalIP);
		}catch(Exception e) {
			e.printStackTrace();
		}
		return "";
	}
	// GuardLines Methods
	public String getGuardLinesToken(String params) {
		try {
			return signalListenSMP2.getGuardLinesToken(params);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String getGuardLinesCrosses(String params) {
		try {
			return signalListenSMP2.getGuardLinesCrosses(params);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	// Common 
	public String SetCommonCmd(String params) {
		try {
			return signalListenSMP2.SetCommonCmd(params);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String SetGuardControl(String params) {
		try {
			return signalListenSMP2.SetGuardControl(params);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String SetGuardControl_Linkong(String params) {
		try {
			return signalListenSMP2.SetGuardControl_Linkong(params);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}	
	public String SetGuardControlWithAthority(String params) {
		try {
			return signalListenSMP2.SetGuardControlWithAthority(params);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String SetCustomGuardControl(String params) {
		try {
			return signalListenSMP2.SetCustomGuardControl(params);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String SetChannelGuardControl(String params) {
		try {
			return signalListenSMP2.SetChannelGuardControl(params);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String SetSignalSubScription(String params) {
		try {
			return signalListenSMP2.SetSignalSubScription(params);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}	
	// AutoGuardLine
	public String AutoGuardLineAction(String params, String action) {
		try {
			return signalListenSMP2.AutoGuardLineAction(params, action);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	// Common End
	// Get
	public String GetSignalTimeCheckMode() {
		try {
			return signalListenSMP2.GetSignalTimeCheckMode();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String GetSignalScheme(String params, String signalIP) {
		try {
			return signalListenSMP2.GetSignalScheme(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String GetBrtPhaseSetting(String params, String signalIP) {
		try {
			return signalListenSMP2.GetBrtPhaseSetting(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String GetSignalBrt(String params, String signalIP) {
		try {
			return signalListenSMP2.GetSignalBrt(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String GetLightsChannel(String params, String signalIP) {
		try {
			return signalListenSMP2.GetLightsChannel(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String GetSignalBaseInfo(String params, String signalIP) {
		try {
			return signalListenSMP2.GetSignalBaseInfo(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String GetSignalDailyPlan(String params, String signalIP) {
		try {
			return signalListenSMP2.GetSignalDailyPlan(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}	
	public String GetSignalDailyPlan2(String params, String signalIP) {
		try {
			return signalListenSMP2.GetSignalDailyPlan2(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}		
	public String GetSignalWeekSchedule(String params, String signalIP) {
		try {
			return signalListenSMP2.GetSignalWeekSchedule(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}	
	public String GetSignalHolidaySchedule(String params, String signalIP) {
		try {
			return signalListenSMP2.GetSignalHolidaySchedule(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String GetSignalSpecialSchedule(String params, String signalIP) {
		try {
			return signalListenSMP2.GetSignalSpecialSchedule(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}	
	// Set
	public String SetSignalTimeCheckMode(String params) {
		try {
			return signalListenSMP2.SetSignalTimeCheckMode(params);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String SetSignalScheme(String params, String signalIP) {
		try {
			return signalListenSMP2.SetSignalScheme(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String SetSignalSchemeNew(String params, String signalIP) {
		try {
			return signalListenSMP2.SetSignalSchemeNew(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	// Del
	public String DelDayplan(String params, String signalIP) {
		try {
			return signalListenSMP2.DelDailyPlan(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	// Update
	public void UpdateAnnuniatorServer() {
		try {
			signalListenSMP2.UpdateAnnuniatorServer();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	public String UpdateOneCross(String params, String signalIP) {
		try {
			return signalListenSMP2.UpdateOneCross(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	/* SMP2 INTERFACE END */

	public String SayHello(String name) {
		try {
			//return null;	
			return signalListenSMP2.getAllAnnuniatorsBasicInfo(name);
			//return signalListen.SayHello(name);
		}catch(Exception e) {
			e.printStackTrace();
		}
		return "";
	}

	public String[] GetStatusByIP(String ip) {
		return signalListen.GetStatusByIP(ip);
	}

	public String[] GetStatusByIPs(String ips) {
		return signalListen.GetStatusByIPs(ips);
	}
	
	////////////////////////////////////////////////////////////////////
	public String SignalOnlineGet(String params, String signalIP){		
		try {
			return signalListenSMP2.SignalOnlineGet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String CrossingChannelizationInfoGet(String params, String signalIP){		
		try {
			return signalListenSMP2.CrossingChannelizationInfoGet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String CrossingChannelizationInfo2DB(String params, String signalIP){		
		try {
			return signalListenSMP2.CrossingChannelizationInfo2DB(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}	
	public String CrossingChannelizationInfoSet(String params, String signalIP){
		try {
			return signalListenSMP2.CrossingChannelizationInfoSet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}	
	public String OutputConfigurationGet(String params, String signalIP){
		try {
			return signalListenSMP2.OutputConfigurationGet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String OutputConfigurationSet(String params, String signalIP){
		try {
			return signalListenSMP2.OutputConfigurationSet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String DetectorConfigurationGet(String params, String signalIP){
		try {
			return signalListenSMP2.DetectorConfigurationGet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String DetectorConfigurationSet(String params, String signalIP){
		try {
			return signalListenSMP2.DetectorConfigurationSet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}	
	public String CurrentControlSchemeGet(String params, String signalIP){
		try {
			return signalListenSMP2.CurrentControlSchemeGet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String CurrentControlSchemeSet(String params, String signalIP){
		try {
			return signalListenSMP2.CurrentControlSchemeSet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}	
	public String CenterManualControlSet(String params, String signalIP){
		try {
			return signalListenSMP2.CenterManualControlSet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}	
	public String PresetGreenLightPhaseDel(String params, String signalIP){
		try {
			return signalListenSMP2.PresetGreenLightPhaseDel(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}	
	public String PresetGreenLightPhaseGet(String params, String signalIP){
		try {
			return signalListenSMP2.PresetGreenLightPhaseGet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String PresetGreenLightPhaseSet(String params, String signalIP) {
		try {
			return signalListenSMP2.PresetGreenLightPhaseSet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}	
	public String CenterSecretControlDel(String params, String signalIP){
		try {
			return signalListenSMP2.CenterSecretControlDel(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}	
	public String CenterSecretControlGet(String params, String signalIP){
		try {
			return signalListenSMP2.CenterSecretControlGet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";	
	}
	public String CenterSecretControlSet(String params, String signalIP){
		try {
			return signalListenSMP2.CenterSecretControlSet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}	
	
	public String DailyScheduleForWeeklyGet(String params, String signalIP){
		try {
			return signalListenSMP2.DailyScheduleForWeeklyGet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String DailyScheduleForWeeklySet(String params, String signalIP){
		try {
			return signalListenSMP2.DailyScheduleForWeeklySet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}	
	
	public String TimeIntervalScheduleDel(String params, String signalIP){
		try {
			return signalListenSMP2.TimeIntervalScheduleDel(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}	
	public String TimeIntervalScheduleGet(String params, String signalIP){
		try {
			return signalListenSMP2.TimeIntervalScheduleGet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String TimeIntervalScheduleSet(String params, String signalIP){
		try {
			return signalListenSMP2.TimeIntervalScheduleSet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}

	public String DailyPlanDel(String params, String signalIP){
		try {
			return signalListenSMP2.DailyPlanDel(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}	
	public String DailyPlanGet(String params, String signalIP){
		try {
			return signalListenSMP2.DailyPlanGet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String DailyPlanSet(String params, String signalIP){
		try {
			return signalListenSMP2.DailyPlanSet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}	
	
	public String SignalTimeGet(String params, String signalIP){
		try {
			return signalListenSMP2.SignalTimeGet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String SignalTimeSet(String params, String signalIP){
		try {
			return signalListenSMP2.SignalTimeSet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}

	public String SignalTimeNew_Get(String params, String signalIP){
		try {
			return signalListenSMP2.SignalTimeNew_Get(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String SignalTimeNewSet(String params, String signalIP){
		try {
			return signalListenSMP2.SignalTimeNewSet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}	
	
	public String FaultInfoDel(String params, String signalIP){
		try {
			return signalListenSMP2.FaultInfoDel(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}		
	public String FaultInfoGet(String params, String signalIP){
		try {
			return signalListenSMP2.FaultInfoGet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}	
	
	public String DetectionPeriodGet(String params, String signalIP){
		try {
			return signalListenSMP2.DetectionPeriodGet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String DetectionPeriodSet(String params, String signalIP){
		try {
			return signalListenSMP2.DetectionPeriodSet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}	

	public String ControlSchemeListGet(String params, String signalIP){
		try {
			return signalListenSMP2.ControlSchemeListGet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}

	public String RestartNewsSet(String params, String signalIP){
		try {
			return signalListenSMP2.RestartNewsSet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}

	public String ConflictRulesGet(String params, String signalIP){
		try {
			return signalListenSMP2.ConflictRulesGet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String ConflictRulesSet(String params, String signalIP){
		try {
			return signalListenSMP2.ConflictRulesSet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}

	public String IPAddressAndPortGet(String params, String signalIP){
		try {
			return signalListenSMP2.IPAddressAndPortGet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String IPAddressAndPortSet(String params, String signalIP) {
		try {
			return signalListenSMP2.IPAddressAndPortSet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}

	public String PedestrianLightsGet(String params, String signalIP){
		try {
			return signalListenSMP2.PedestrianLightsGet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String PedestrianLightsSet(String params, String signalIP){
		try {
			return signalListenSMP2.PedestrianLightsSet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}	
	
	public String DiagnosticDebugModeGet(String params, String signalIP){
		try {
			return signalListenSMP2.DiagnosticDebugModeGet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String DiagnosticDebugModeSet(String params, String signalIP){
		try {
			return signalListenSMP2.DiagnosticDebugModeSet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	
	public String DeviceInformationGet(String params, String signalIP){
		try {
			return signalListenSMP2.DeviceInformationGet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String DeviceInformationSet(String params, String signalIP){
		try {
			return signalListenSMP2.DeviceInformationSet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	
	public String BasicParameterSettingsGet(String params, String signalIP){
		try {
			return signalListenSMP2.BasicParameterSettingsGet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String BasicParameterSettingsSet(String params, String signalIP){
		try {
			return signalListenSMP2.BasicParameterSettingsSet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	
	public String ExpirationPeriodGet(String params, String signalIP){
		try {
			return signalListenSMP2.ExpirationPeriodGet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String ExpirationPeriodSet(String params, String signalIP){
		try {
			return signalListenSMP2.ExpirationPeriodSet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	
	public String TrafficSignsDayplanDel(String params, String signalIP){
		try {
			return signalListenSMP2.TrafficSignsDayplanDel(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}	
	public String TrafficSignsDayplanGet(String params, String signalIP){
		try {
			return signalListenSMP2.TrafficSignsDayplanGet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String TrafficSignsDayplanSet(String params, String signalIP){
		try {
			return signalListenSMP2.TrafficSignsDayplanSet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}

	public String TrafficSignsDel(String params, String signalIP){
		try {
			return signalListenSMP2.TrafficSignsDel(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}	
	public String TrafficSignsGet(String params, String signalIP){
		try {
			return signalListenSMP2.TrafficSignsGet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String TrafficSignsSet(String params, String signalIP){
		try {
			return signalListenSMP2.TrafficSignsSet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}	
	
	public String InPhaseControlSet(String params, String signalIP){
		try {
			return signalListenSMP2.InPhaseControlSet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}	
	
	public String AssignationPhaseControlSet(String params, String signalIP){
		try {
			return signalListenSMP2.AssignationPhaseControlSet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}

	public String CenterManualSecretControlSet(String params, String signalIP){
		try {
			return signalListenSMP2.CenterManualSecretControlSet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}

	public String AdjacentOverflowControlSet(String params, String signalIP){
		try {
			return signalListenSMP2.AdjacentOverflowControlSet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}	
	
	public String TrainPriorityControlGet(String params, String signalIP){
		try {
			return signalListenSMP2.TrainPriorityControlGet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String TrainPriorityControlSet(String params, String signalIP){
		try {
			return signalListenSMP2.TrainPriorityControlSet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}	

	public String BusPriorityControlDel(String params, String signalIP){
		try {
			return signalListenSMP2.BusPriorityControlDel(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}	
	public String BusPriorityControlGet(String params, String signalIP){
		try {
			return signalListenSMP2.BusPriorityControlGet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String BusPriorityControlSet(String params, String signalIP){
		try {
			return signalListenSMP2.BusPriorityControlSet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}	
	
	public String SerialNumberGet(String params, String signalIP){
		try {
			return signalListenSMP2.SerialNumberGet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}

	public String TouchScreenManualControlSet(String params, String signalIP){
		try {
			return signalListenSMP2.TouchScreenManualControlSet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}	

	public String SpecialHoursDel(String params, String signalIP){
		try {
			return signalListenSMP2.SpecialHoursDel(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}	
	public String SpecialHoursGet(String params, String signalIP){
		try {
			return signalListenSMP2.SpecialHoursGet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String SpecialHoursSet(String params, String signalIP){
		try {
			return signalListenSMP2.SpecialHoursSet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}	

	public String CurrentScheduleGet(String params, String signalIP){
		try {
			return signalListenSMP2.CurrentScheduleGet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}	
	
	public String CheckTimeGet(String params, String signalIP){
		try {
			return signalListenSMP2.CheckTimeGet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String CheckTimeSet(String params, String signalIP){
		try {
			return signalListenSMP2.CheckTimeSet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}

	public String LightGroupBrightnessGet(String params, String signalIP){
		try {
			return signalListenSMP2.LightGroupBrightnessGet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String LightGroupBrightnessSet(String params, String signalIP){
		try {
			return signalListenSMP2.LightGroupBrightnessSet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}	
	
	public String PedestrianCrossingGet(String params, String signalIP){
		try {
			return signalListenSMP2.PedestrianCrossingGet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String PedestrianCrossingSet(String params, String signalIP){
		try {
			return signalListenSMP2.PedestrianCrossingSet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}	
	
	public String ControlPriorityGet(String params, String signalIP){
		try {
			return signalListenSMP2.ControlPriorityGet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String ControlPrioritySet(String params, String signalIP){
		try {
			return signalListenSMP2.ControlPrioritySet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}	

	public String InductionInfoDel(String params, String signalIP){
		try {
			return signalListenSMP2.InductionInfoDel(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}	
	public String InductionInfoGet(String params, String signalIP){
		try {
			return signalListenSMP2.InductionInfoGet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String InductionInfoSet(String params, String signalIP){
		try {
			return signalListenSMP2.InductionInfoSet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}	

	public String TemperatureGet(String params, String signalIP){
		try {
			return signalListenSMP2.TemperatureGet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}	
	
	public String InductionInfoControlGet(String params, String signalIP){
		try {
			return signalListenSMP2.InductionInfoControlGet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String InductionInfoControlSet(String params, String signalIP){
		try {
			return signalListenSMP2.InductionInfoControlSet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}	

	public String MobilePhoneAlarmDel(String params, String signalIP){
		try {
			return signalListenSMP2.MobilePhoneAlarmDel(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}	
	public String MobilePhoneAlarmGet(String params, String signalIP){
		try {
			return signalListenSMP2.MobilePhoneAlarmGet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String MobilePhoneAlarmSet(String params, String signalIP){
		try {
			return signalListenSMP2.MobilePhoneAlarmSet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}	

	public String TrafficGudiceScreenDel(String params, String signalIP){
		try {
			return signalListenSMP2.TrafficGudiceScreenDel(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}	
	public String TrafficGudiceScreenGet(String params, String signalIP){
		try {
			return signalListenSMP2.TrafficGudiceScreenGet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String TrafficGudiceScreenSet(String params, String signalIP){
		try {
			return signalListenSMP2.TrafficGudiceScreenSet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}	
	
	public String DegradedModeConfigGet(String params, String signalIP){
		try {
			return signalListenSMP2.DegradedModeConfigGet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String DegradedModeConfigSet(String params, String signalIP){
		try {
			return signalListenSMP2.DegradedModeConfigSet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}	

	public String CommunicationPortSettingsGet(String params, String signalIP){
		try {
			return signalListenSMP2.CommunicationPortSettingsGet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String CommunicationPortSettingsSet(String params, String signalIP){
		try {
			return signalListenSMP2.CommunicationPortSettingsSet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}	
	
	public String SystemComponentsGet(String params, String signalIP){
		try {
			return signalListenSMP2.SystemComponentsGet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String SystemComponentsSet(String params, String signalIP){
		try {
			return signalListenSMP2.SystemComponentsSet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}	

	public String CrossingInformationGet(String params, String signalIP){
		try {
			return signalListenSMP2.CrossingInformationGet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String CrossingInformationSet(String params, String signalIP){
		try {
			return signalListenSMP2.CrossingInformationSet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}	

	public String OperationalRecordsDel(String params, String signalIP){
		try {
			return signalListenSMP2.OperationalRecordsDel(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}	
	public String OperationalRecordsGet(String params, String signalIP){
		try {
			return signalListenSMP2.OperationalRecordsGet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}	
	
	public String CopySignalSet(String params, String signalIP){
		try {
			return signalListenSMP2.CopySignalSet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}	
	
	public String ChannelDetectionConfigurationGet(String params, String signalIP){
		try {
			return signalListenSMP2.ChannelDetectionConfigurationGet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String ChannelDetectionConfigurationSet(String params, String signalIP){
		try {
			return signalListenSMP2.ChannelDetectionConfigurationSet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	
	public String ChannelConfigurationGet(String params, String signalIP){
		try {
			return signalListenSMP2.ChannelConfigurationGet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String ChannelConfigurationSet(String params, String signalIP)  {
		try {
			return signalListenSMP2.ChannelConfigurationSet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}	
	
	public String TGuidanceTemplateDel(String params, String signalIP)  {
		try {
			return signalListenSMP2.TGuidanceTemplateDel(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}	
	public String TGuidanceTemplateGet(String params, String signalIP)  {
		try {
			return signalListenSMP2.TGuidanceTemplateGet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String TGuidanceTemplateSet(String params, String signalIP)  {
		try {
			return signalListenSMP2.TGuidanceTemplateSet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}

	public String TGuidanceRuleDel(String params, String signalIP)  {
		try {
			return signalListenSMP2.TGuidanceRuleDel(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}	
	public String TGuidanceRuleGet(String params, String signalIP)  {
		try {
			return signalListenSMP2.TGuidanceRuleGet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String TGuidanceRuleSet(String params, String signalIP)  {
		try {
			return signalListenSMP2.TGuidanceRuleSet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}	
	
	public String GuardSwitchGet(String params, String signalIP)  {
		try {
			return signalListenSMP2.GuardSwitchGet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String GuardSwitchSet(String params, String signalIP)  {
		try {
			return signalListenSMP2.GuardSwitchSet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}	

	public String AutomaticSwitchGet(String params, String signalIP)  {
		try {
			return signalListenSMP2.AutomaticSwitchGet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String AutomaticSwitchSet(String params, String signalIP)  {
		try {
			return signalListenSMP2.AutomaticSwitchSet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}	

	public String ConfigExtensionAGet(String params, String signalIP)  {
		try {
			return signalListenSMP2.ConfigExtensionAGet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String ConfigExtensionASet(String params, String signalIP)  {
		try {
			return signalListenSMP2.ConfigExtensionASet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}	
	
	public String VoltageCurrentValueGet(String params, String signalIP)  {
		try {
			return signalListenSMP2.VoltageCurrentValueGet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}

	public String BRTPhaseSettingDel(String params, String signalIP)  {
		try {
			return signalListenSMP2.BRTPhaseSettingDel(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}	
	public String BRTPhaseSettingGet(String params, String signalIP)  {
		try {
			return signalListenSMP2.BRTPhaseSettingGet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String BRTPhaseSettingSet(String params, String signalIP)  {
		try {
			return signalListenSMP2.BRTPhaseSettingSet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}	

	public String ConventionalCountdownGet(String params, String signalIP)  {
		try {
			return signalListenSMP2.ConventionalCountdownGet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String ConventionalCountdownSet(String params, String signalIP)  {
		try {
			return signalListenSMP2.ConventionalCountdownSet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}	
	
	public String VoltageDetectionThresholdGet(String params, String signalIP)  {
		try {
			return signalListenSMP2.VoltageDetectionThresholdGet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String VoltageDetectionThresholdSet(String params, String signalIP)  {
		try {
			return signalListenSMP2.VoltageDetectionThresholdSet(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}	
	
	///////////////////////////////4U////////////////////////////////////////
	public String LadarInfoUpdate(String params, String signalIP){		
		try {
			return signalListenSMP2.LadarInfoUpdate(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	
	public String SetSignalTime4U(String params, String signalIP)  {
		try {
			return signalListenSMP2.SetSignalTime4U(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}

	public String GetSignalTime4U(String params, String signalIP)  {
		try {
			return signalListenSMP2.GetSignalTime4U(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	
	public String SetCoilParam4U(String params, String signalIP)  {
		try {
			return signalListenSMP2.SetCoilParam4U(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	
	public String GetCoilParam4U(String params, String signalIP)  {
		try {
			return signalListenSMP2.GetCoilParam4U(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}

	public String GetPrdListCur4U(String params, String signalIP)  {
		try {
			return signalListenSMP2.GetPrdListCur4U(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}

	public String GetPrdList4U(String params, String signalIP)  {
		try {
			return signalListenSMP2.GetPrdList4U(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}

	public String SetPrdList4U(String params, String signalIP)  {
		try {
			return signalListenSMP2.SetPrdList4U(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}

	public String GetTrouble4U(String params, String signalIP)  {
		try {
			return signalListenSMP2.GetTrouble4U(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}

	public String ClearAllTrouble4U(String params, String signalIP)  {
		try {
			return signalListenSMP2.ClearAllTrouble4U(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}

	public String ForceChangeState4U(String params, String signalIP)  {
		try {
			return signalListenSMP2.ForceChangeState4U(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}

	public String SetCtrlMode4U(String params, String signalIP)  {
		try {
			return signalListenSMP2.SetCtrlMode4U(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}

	public String GetCtrlMode4U(String params, String signalIP)  {
		try {
			return signalListenSMP2.GetCtrlMode4U(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}

	public String StepAcion4U(String params, String signalIP)  {
		try {
			return signalListenSMP2.StepAcion4U(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}

	public String GetPrjCur4U(String params, String signalIP)  {
		try {
			return signalListenSMP2.GetPrjCur4U(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}

	public String GetGLedTimeCurPhrase4U(String params, String signalIP)  {
		try {
			return signalListenSMP2.GetGLedTimeCurPhrase4U(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}

	public String GetProject4U(String params, String signalIP)  {
		try {
			return signalListenSMP2.GetProject4U(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}

	public String GetBRT4U(String params, String signalIP)  {
		try {
			return signalListenSMP2.GetBRT4U(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}

	public String GetGreenConflict4U(String params, String signalIP)  {
		try {
			return signalListenSMP2.GetGreenConflict4U(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}

	public String SetGreenConflict4U(String params, String signalIP)  {
		try {
			return signalListenSMP2.SetGreenConflict4U(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}

	public String GetOutDetect4U(String params, String signalIP)  {
		try {
			return signalListenSMP2.GetOutDetect4U(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}

	public String SetOutDetect4U(String params, String signalIP)  {
		try {
			return signalListenSMP2.SetOutDetect4U(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}

	public String CancelCtrl4U(String params, String signalIP)  {
		try {
			return signalListenSMP2.CancelCtrl4U(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}

	public String ResetAction4U(String params, String signalIP)  {
		try {
			return signalListenSMP2.ResetAction4U(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}

	public String SetLedRTClr4U(String params, String signalIP)  {
		try {
			return signalListenSMP2.SetLedRTClr4U(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}

	public String SetProject4U(String params, String signalIP)  {
		try {
			return signalListenSMP2.SetProject4U(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}

	public String SetGreenBand4U(String params, String signalIP)  {
		try {
			return signalListenSMP2.SetGreenBand4U(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}

	public String GetGreenBand4U(String params, String signalIP)  {
		try {
			return signalListenSMP2.GetGreenBand4U(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}

	public String SetBRT4U(String params, String signalIP)  {
		try {
			return signalListenSMP2.SetBRT4U(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	
	public String QueryFlow4U(String params, String signalIP)  {
		try {
			return signalListenSMP2.QueryFlow4U(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	
	public String QueryRealtimeInfo4U(String params, String signalIP)  {
		try {
			return signalListenSMP2.QueryRealtimeInfo4U(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	
	public String SetSensingParam4U(String params, String signalIP)  {
		try {
			return signalListenSMP2.SetSensingParam4U(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String GetSensingParam4U(String params, String signalIP)  {
		try {
			return signalListenSMP2.GetSensingParam4U(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}

	// Jari 
	public String QueryLaneParamsJari(String params, String signalIP)  {
		try {
			return signalListenSMP2.QueryLaneParamsJari(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String SetLaneParamsJari(String params, String signalIP)  {
		try {
			return signalListenSMP2.SetLaneParamsJari(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String QueryPhaseCrashJari(String params, String signalIP)  {
		try {
			return signalListenSMP2.QueryPhaseCrashJari(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String SetPhaseCrashJari(String params, String signalIP)  {
		try {
			return signalListenSMP2.SetPhaseCrashJari(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String QueryPhaseParamsJari(String params, String signalIP)  {
		try {
			return signalListenSMP2.QueryPhaseParamsJari(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	
	public String SetPhaseParamsJari(String params, String signalIP)  {
		try {
			return signalListenSMP2.SetPhaseParamsJari(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String QueryScheduleJari(String params, String signalIP)  {
		try {
			return signalListenSMP2.QueryScheduleJari(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String ClearScheduleJari(String params, String signalIP)  {
		try {
			return signalListenSMP2.ClearScheduleJari(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String SetScheduleJari(String params, String signalIP)  {
		try {
			return signalListenSMP2.SetScheduleJari(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String QuerySchemeParamJari(String params, String signalIP)  {
		try {
			JSONObject jsonobj=null;
			jsonobj = DataPublishModeJsonStyleA.QuerySchemeParamJari(params, signalIP);
			if(jsonobj==null) return "";
			return jsonobj.toJSONString();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return "";
	}
	
	public String SetSchemeParamJari(String params, String signalIP)  {
		try {
			return signalListenSMP2.SetSchemeParamJari(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String QuerySchemeTableJari(String params, String signalIP)  {
		try {
			return signalListenSMP2.QuerySchemeTableJari(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	
	public String SetSchemeTableJari(String params, String signalIP)  {
		try {
			return signalListenSMP2.SetSchemeTableJari(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String QuerySignalTimeJari(String params, String signalIP)  {
		try {
			return signalListenSMP2.QuerySignalTimeJari(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	
	public String SetSignalTimeJari(String params, String signalIP)  {
		try {
			return signalListenSMP2.SetSignalTimeJari(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String QueryStageJari(String params, String signalIP)  {
		try {
			return signalListenSMP2.QueryStageJari(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	
	public String SetCommonParamJari(String params, String signalIP)  {
		try {
			return signalListenSMP2.SetCommonParamJari(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String QueryCommonParamJari(String params, String signalIP)  {
		try {
			return signalListenSMP2.QueryCommonParamJari(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	
	public String SetStageJari(String params, String signalIP)  {
		try {
			return signalListenSMP2.SetStageJari(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String QueryDayplanJari(String params, String signalIP)  {
		try {
			return signalListenSMP2.QueryDayplanJari(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	
	public String SetDayplanJari(String params, String signalIP)  {
		try {
			return signalListenSMP2.SetDayplanJari(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	// hisense
	public String queryAllConfigHisense(String params, String signalIP)   {
		try {
			return signalListenSMP2.QueryAllConfigHisense(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}	
	public String queryDayPlanHisense(String params, String signalIP)   {
		try {
			return signalListenSMP2.QueryDayPlanHisense(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}	
	public String setDayPlanHisense(String params, String signalIP)   {
		try {
			return signalListenSMP2.SetDayPlanHisense(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String queryScheduleHisense(String params, String signalIP)   {
		try {
			return signalListenSMP2.QueryScheduleHisense(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String setScheduleHisense(String params, String signalIP)   {
		try {
			return signalListenSMP2.SetScheduleHisense(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String actionStopPhaseHisense(String params, String signalIP)   {
		try {
			return signalListenSMP2.ActionStopPhaseHisense(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String queryStrategyConfigHisense(String params, String signalIP)   {
		try {
			return signalListenSMP2.QueryStrategyConfigHisense(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String setStrategyConfigHisense(String params, String signalIP)   {
		try {
			return signalListenSMP2.SetStrategyConfigHisense(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String queryUnitParamsHisense(String params, String signalIP)   {
		try {
			return signalListenSMP2.QueryUnitParamsHisense(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String setUnitParamsHisense(String params, String signalIP)   {
		try {
			return signalListenSMP2.SetUnitParamsHisense(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String queryChannelInfoHisense(String params, String signalIP)   {
		try {
			return signalListenSMP2.QueryChannelInfoHisense(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	
	// hikvision
	// 访问海康配置之前，必须先通过这个接口获取accesskey，如果有人占用，则不允许访问
	// 每次只允许一个人访问，每次只允许修改一台信号机

	public String getControlModeHK(String params, String signalIP)   {
		try {
			return signalListenSMP2.getControlModeHK(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	
	public String setControlModeHK(String params, String signalIP)   {
		try {
			return signalListenSMP2.setControlModeHK(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	
	public String getCurPhaseNameHK(String params, String signalIP)   {
		try {
			return signalListenSMP2.getCurPhaseNameHK(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	
	public String getCurSchemeNameHK(String params, String signalIP)   {
		try {
			return signalListenSMP2.getCurSchemeNameHK(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	
	public String guardControlHK(String params, String signalIP)   {
		try {
			return signalListenSMP2.guardControlHK(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String guardControlHK2020(String params, String signalIP)   {
		try {
			return signalListenSMP2.guardControlHK2020(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String queryAllConfigHK2020(String params, String signalIP)   {
		try {
			return signalListenSMP2.queryAllConfigHK2020(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	
	public String resetHkDeviceHK(String params, String signalIP)   {
		try {
			return signalListenSMP2.resetHkDevice(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String rebootHkDeviceHK(String params, String signalIP)   {
		try {
			return signalListenSMP2.rebootHkDevice(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String readyConfigFileHK(String params, String signalIP)   {
		try {
			return signalListenSMP2.readyConfigFile(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	// 修改内容，需要写入信号机才能生效
	public String writeConfigFileHK(String params, String signalIP)   {
		try {
			return signalListenSMP2.writeConfigFile(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	// 修改完毕后，必须调用停止修改接口，允许其它用户访问修改接口
	public String stopConfigFileHK(String params, String signalIP)   {
		try {
			return signalListenSMP2.stopConfigFile(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	// 修改过程中如果时间不够，可以调用这个接口，更新许可操作的时间
	public String updateAccessPermitHK(String params, String signalIP)   {
		try {
			return signalListenSMP2.updateAccessPermit(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	
	// 001
	public String setChannelNameHK(String params, String signalIP) {
		JSONObject jsonobj=null;
		jsonobj = DataPublishModeJsonStyleA.setChannelName(params, signalIP);
		if(jsonobj==null) return "";
		return jsonobj.toJSONString();
	}
	// 002
	public String setChannelTableHK(String params, String signalIP) {
		try {
			return signalListenSMP2.setChannelTable(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	// 003
	public String setCountdownParamHK(String params, String signalIP) {
		try {
			return signalListenSMP2.setCountdownParam(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	// 004
	public String setDayPlanHK(String params, String signalIP) {
		try {
			return signalListenSMP2.setDayPlan(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	// 005
	public String setDetectParamHK(String params, String signalIP) {
		try {
			return signalListenSMP2.setDetectParam(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	// 006
	public String setFollowPhaseTableHK(String params, String signalIP) {
		try {
			return signalListenSMP2.setFollowPhaseTable(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	// 007
	public String setPhaseTableHK(String params, String signalIP) {
		try {
			return signalListenSMP2.setPhaseTable(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	// 008
	public String setScheduleHK(String params, String signalIP) {
		try {
			return signalListenSMP2.setSchedule(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	// 009
	public String setSchemeHK(String params, String signalIP) {
		try {
			return signalListenSMP2.setScheme(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	// 010
	public String setSystemParamHK(String params, String signalIP) {
		try {
			return signalListenSMP2.setSystemParam(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	// 011
	public String setVehicleDetectorHK(String params, String signalIP) {
		try {
			return signalListenSMP2.setVehicleDetector(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	
	
	// 001
	public String getChannelNameHK(String params, String signalIP) {
		try {
			return signalListenSMP2.getChannelName(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	// 002
	public String getChannelTableHK(String params, String signalIP) {
		try {
			return signalListenSMP2.getChannelTable(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	// 003
	public String getCountdownParamHK(String params, String signalIP) {
		try {
			return signalListenSMP2.getCountdownParam(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	// 004
	public String getDayPlanHK(String params, String signalIP) {
		try {
			return signalListenSMP2.getDayPlan(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	// 005
	public String getDetectParamHK(String params, String signalIP) {
		try {
			return signalListenSMP2.getDetectParam(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	// 006
	public String getFollowPhaseTableHK(String params, String signalIP) {
		try {
			return signalListenSMP2.getFollowPhaseTable(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	// 007
	public String getPhaseTableHK(String params, String signalIP) {
		try {
			return signalListenSMP2.getPhaseTable(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	// 008
	public String getScheduleHK(String params, String signalIP) {
		try {
			return signalListenSMP2.getSchedule(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	// 009
	public String getSchemeHK(String params, String signalIP) {
		try {
			return signalListenSMP2.getScheme(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	// 010
	public String getSystemParamHK(String params, String signalIP) {
		try {
			return signalListenSMP2.getSystemParam(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	// 011
	public String getVehicleDetectorHK(String params, String signalIP) {
		try {
			return signalListenSMP2.getVehicleDetector(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	// GB2017 
	public String getDeviceInfoGB2017(String params, String signalIP) {
		try {
			return signalListenSMP2.getDeviceInfoGB2017(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String getBasicInfoGB2017(String params, String signalIP) {
		try {
			return signalListenSMP2.getBasicInfoGB2017(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String getLightGroupInfoGB2017(String params, String signalIP) {
		try {
			return signalListenSMP2.getLightGroupInfoGB2017(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String getPhaseInfoGB2017(String params, String signalIP) {
		try {
			return signalListenSMP2.getPhaseInfoGB2017(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String getDetectorInfoGB2017(String params, String signalIP) {
		try {
			return signalListenSMP2.getDetectorInfoGB2017(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String getPhaseStageInfoGB2017(String params, String signalIP) {
		try {
			return signalListenSMP2.getPhaseStageInfoGB2017(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String getPhaseSecurityGB2017(String params, String signalIP) {
		try {
			return signalListenSMP2.getPhaseSecurityGB2017(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String getPriorityInfoGB2017(String params, String signalIP) {
		try {
			return signalListenSMP2.getPriorityInfoGB2017(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String getSchemeInfoGB2017(String params, String signalIP) {
		try {
			return signalListenSMP2.getSchemeInfoGB2017(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String getTransitionLimitationGB2017(String params, String signalIP) {
		try {
			return signalListenSMP2.getTransitionLimitationGB2017(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String getDayplanInfoGB2017(String params, String signalIP) {
		try {
			return signalListenSMP2.getDayplanInfoGB2017(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String getScheduleInfoGB2017(String params, String signalIP) {
		try {
			return signalListenSMP2.getScheduleInfoGB2017(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String getRunningStatusGB2017(String params, String signalIP) {
		try {
			return signalListenSMP2.getRunningStatusGB2017(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String getTrafficDataGB2017(String params, String signalIP) {
		try {
			return signalListenSMP2.getTrafficDataGB2017(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String getAlarmDataGB2017(String params, String signalIP) {
		try {
			return signalListenSMP2.getAlarmDataGB2017(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String getTroubleInfoGB2017(String params, String signalIP) {
		try {
			return signalListenSMP2.getTroubleInfoGB2017(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String getOperatorLogGB2017(String params, String signalIP) {
		try {
			return signalListenSMP2.getOperatorLogGB2017(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String getCenterControlGB2017(String params, String signalIP) {
		try {
			return signalListenSMP2.getCenterControlGB2017(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String getCommandPipeGB2017(String params, String signalIP) {
		try {
			return signalListenSMP2.getCommandPipeGB2017(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String getLaneInfoGB2017(String params, String signalIP) {
		try {
			return signalListenSMP2.getLaneInfoGB2017(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String getDetectorExInfoGB2017(String params, String signalIP) {
		try {
			return signalListenSMP2.getDetectorExInfoGB2017(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String getPhaseListInfoGB2017(String params, String signalIP) {
		try {
			return signalListenSMP2.getPhaseListInfoGB2017(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String getOverlapPhaseInfoGB2017(String params, String signalIP) {
		try {
			return signalListenSMP2.getOverlapPhaseInfoGB2017(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String getG4InfoGB2017(String params, String signalIP) {
		try {
			return signalListenSMP2.getG4InfoGB2017(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String getLightnessGB2017(String params, String signalIP) {
		try {
			return signalListenSMP2.getLightnessGB2017(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String getVMSInfoGB2017(String params, String signalIP) {
		try {
			return signalListenSMP2.getVMSInfoGB2017(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String getBRTInfoGB2017(String params, String signalIP) {
		try {
			return signalListenSMP2.getBRTInfoGB2017(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String getPhaseExtendGB2017(String params, String signalIP) {
		try {
			return signalListenSMP2.getPhaseExtendGB2017(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String getStrategyInfoGB2017(String params, String signalIP) {
		try {
			return signalListenSMP2.getStrategyInfoGB2017(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String getPriorityExGB2017(String params, String signalIP) {
		try {
			return signalListenSMP2.getPriorityExGB2017(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String getDataTableActionGB2017(String params, String signalIP) {
		try {
			return signalListenSMP2.getDataTableActionGB2017(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String getGreenRatioGB2017(String params, String signalIP) {	// 149
		try {
			return signalListenSMP2.getGreenRatioGB2017(params, signalIP);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "";
	}
	public String getUnitInfoGB2017(String params, String signalIP) {	// 142
		try {
			return signalListenSMP2.getUtilsParamObject(params, signalIP);
		}catch(Exception e) {
			e.printStackTrace();
		}
		return "";
	}
	public String getLTEDevInfoGB2017(String params, String signalIP) {	// 152
		try {
			return signalListenSMP2.getLTEDevInfoObject(params, signalIP);
		}catch(Exception e) {
			e.printStackTrace();
		}
		return "";
	}
	public String getSpecialTaskGB2017(String params, String signalIP) {	// 143
		try {
			return signalListenSMP2.getSpecialTaskObject(params, signalIP);
		}catch(Exception e) {
			e.printStackTrace();
		}
		return "";
	}
	public String getControlPanelInfoGB2017(String params, String signalIP) {	// 144
		try {
			return signalListenSMP2.getPresetPhaseObject(params, signalIP);
		}catch(Exception e) {
			e.printStackTrace();
		}
		return "";
	}
	public String getControlPanelMapGB2017(String params, String signalIP) {	// 145
		try {
			return signalListenSMP2.getControlDeviceObject(params, signalIP);
		}catch(Exception e) {
			e.printStackTrace();
		}
		return "";
	}
	public String getParallelActionGB2017(String params, String signalIP) {	// 146
		try {
			return signalListenSMP2.getParallelActionObject(params, signalIP);
		}catch(Exception e) {
			e.printStackTrace();
		}
		return "";
	}
	public String getQueueLenDetectorGB2017(String params, String signalIP) {	// 147
		try {
			return signalListenSMP2.getDetectorQueueObject(params, signalIP);
		}catch(Exception e) {
			e.printStackTrace();
		}
		return "";
	}
	public String getVariableLaneGB2017(String params, String signalIP) {	// 148
		try {
			return signalListenSMP2.getVmsLaneActionObject(params, signalIP);
		}catch(Exception e) {
			e.printStackTrace();
		}
		return "";
	}
	public String getPedstrainPreemptActionGB2017(String params, String signalIP) {	// 148
		try {
			return signalListenSMP2.getPedstrainPreemptActionObject(params, signalIP);
		}catch(Exception e) {
			e.printStackTrace();
		}
		return "";
	}
	public String getTrainPreemptActionGB2017(String params, String signalIP) {	// 148
		try {
			return signalListenSMP2.getTrainPreemptActionObject(params, signalIP);
		}catch(Exception e) {
			e.printStackTrace();
		}
		return "";
	}
	public String getNtcIPDataAction(String params, String signalIP) {	
		try {
			return signalListenSMP2.getNtcIPDataActionObject(params, signalIP);
		}catch(Exception e) {
			e.printStackTrace();
		}
		return "";
	}
	public String setNtcIPDataAction(String params, String signalIP) {	
		try {
			return signalListenSMP2.setNtcIPDataActionObject(params, signalIP);
		}catch(Exception e) {
			e.printStackTrace();
		}
		return "";
	}
}