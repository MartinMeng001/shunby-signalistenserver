package communicate;

import java.text.SimpleDateFormat;
import java.util.*;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.math.BigDecimal;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.apache.struts2.interceptor.ServletRequestAware;
import org.apache.struts2.ServletActionContext;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.FileSystemXmlApplicationContext;

import serverInfo.ServerInfo;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
//import net.sf.json.JSONArray;
//import net.sf.json.JSONObject;
import com.smp.base.BaseAction;
import com.smp.common.ApplicationContextFactory;
import com.smp.common.MyApplicationContextUtil;
import com.smp.common.TimeHelper;
import com.smp.sysSet.action.AlphaRemoteGuardEventAction;
import com.smp.sysSet.action.AlphaRemoteGuardParamsAction;
import com.smp.sysSet.domain.AlphaRemoteGuardEvent;
import com.smp.sysSet.domain.AlphaRemoteGuardParams;
import com.smp.sysSet.domain.BasChannelization;
import com.smp.sysSet.domain.BasCross;
import com.smp.sysSet.domain.EventBuffer;
import com.smp.sysSet.domain.Signal;
import com.smp.sysSet.domain.Signaldayplan;
import com.smp.sysSet.domain.Signaldayplanperiod;
import com.smp.sysSet.domain.Signaldayschedule;
import com.smp.sysSet.domain.Signaldetector;
import com.smp.sysSet.domain.Signalexoutput;
import com.smp.sysSet.domain.Signalexoutputtime;
import com.smp.sysSet.domain.Signallights;
import com.smp.sysSet.domain.Signallightsrule;
import com.smp.sysSet.domain.Signalperiodschedule;
import com.smp.sysSet.domain.Signalphase;
import com.smp.sysSet.domain.Signalscheme;
import com.smp.sysSet.domain.Signalstagetable;
import com.smp.sysSet.domain.Signalvmscontent;
import com.smp.sysSet.domain.Detectiondata;
import com.smp.sysSet.domain.Specialservicecontrol;
import com.smp.sysSet.serviceImpl.AlphaRemoteGuardEventService;
import com.smp.sysSet.serviceImpl.AlphaRemoteGuardParamsService;
import com.smp.sysSet.serviceImpl.BasCrossService;
import com.smp.sysSet.serviceImpl.CommonService;
import com.smp.sysSet.serviceImpl.SignalExoutputService;
import com.smp.sysSet.serviceImpl.SignalHolidayscheduleService;
import com.smp.sysSet.serviceImpl.SignalService;
import com.smp.sysSet.serviceImpl.SignalWeekscheduleService;
import com.smp.sysSet.serviceImpl.SignaldayplanService;
import com.smp.sysSet.serviceImpl.SignallightsService;
import com.smp.sysSet.serviceImpl.SignalperiodscheduleService;
import com.smp.sysSet.serviceImpl.SignalschemeService;
import com.smp.sysSet.serviceImpl.SpecialLineService;

import communicate.ownCommand.ownAssignationPhaseControlAnswer;
import communicate.ownCommand.ownAssignationPhaseControlEntry;
import communicate.ownCommand.ownCenterManualControlSetAnswer;
import communicate.ownCommand.ownCenterManualControlSetEntry;
import communicate.ownCommand.ownCenterSecretControlEntry;
import communicate.ownCommand.ownCenterSecretControlSetAnswer;
import communicate.ownCommand.ownCheckTimeAnswer;
import communicate.ownCommand.ownCheckTimeEntry;
import communicate.ownCommand.ownCmdCenterSecretControl;
import communicate.ownCommand.ownCmdCrossingChannelizationInfo;
import communicate.ownCommand.ownCmdDailyPlan;
import communicate.ownCommand.ownCmdDailyScheduleForWeekly;
import communicate.ownCommand.ownCmdDiagnosticDebugMode;
import communicate.ownCommand.ownCmdExpirationPeriodSet;
import communicate.ownCommand.ownCmdIPAddressAndPort;
import communicate.ownCommand.ownCmdLightGroupBrightness;
import communicate.ownCommand.ownCmdPedestrianLights;
import communicate.ownCommand.ownCmdPhaseConfiguration;
import communicate.ownCommand.ownCmdPresetGreenLightPhase;
import communicate.ownCommand.ownCmdSignalTime;
import communicate.ownCommand.ownCmdTimeIntervalSchedule;
import communicate.ownCommand.ownCmdVoltageDetectionThreshold;
import communicate.ownCommand.ownCommandEntry;
import communicate.ownCommand.ownCommunicateCore;
import communicate.ownCommand.ownConflictRulesEntry;
import communicate.ownCommand.ownConflictRulesSetAnswer;
import communicate.ownCommand.ownControlPriorityAnswer;
import communicate.ownCommand.ownControlPriorityEntry;
import communicate.ownCommand.ownControlSchemeConfigurationEntry;
import communicate.ownCommand.ownControlSchemeConfigurationSetAnswer;
import communicate.ownCommand.ownControlSchemeListEntry;
import communicate.ownCommand.ownCountdownEntry;
import communicate.ownCommand.ownCrossingChannelizationInfoEntry;
import communicate.ownCommand.ownCrossingChannelizationInfoSetAnswer;
import communicate.ownCommand.ownCurrentConfigurationEntry;
import communicate.ownCommand.ownCurrentControlSchemeEntry;
import communicate.ownCommand.ownCurrentControlSchemeSetAnswer;
import communicate.ownCommand.ownCurrentControlSchemeSetEntry;
import communicate.ownCommand.ownDailyPlanEntry;
import communicate.ownCommand.ownDailyPlanSetAnswer;
import communicate.ownCommand.ownDailySchedule;
import communicate.ownCommand.ownDailyScheduleForWeeklyEntry;
import communicate.ownCommand.ownDailyScheduleForWeeklySetAnswer;
import communicate.ownCommand.ownDetectionDataUploadEntry;
import communicate.ownCommand.ownDetectionPeriodEntry;
import communicate.ownCommand.ownDetectionPeriodSetAnswer;
import communicate.ownCommand.ownDetectorEntry;
import communicate.ownCommand.ownDetectorSetAnswer;
import communicate.ownCommand.ownDeviceInformationEntry;
import communicate.ownCommand.ownDeviceInformationSetAnswer;
import communicate.ownCommand.ownDiagnosticDebugModeEntry;
import communicate.ownCommand.ownDiagnosticDebugModeSetAnswer;
import communicate.ownCommand.ownExpirationPeriodSetAnswer;
import communicate.ownCommand.ownExpirationPeriodSetEntry;
import communicate.ownCommand.ownFanAndHeaterQueryAndConfigEntry;
import communicate.ownCommand.ownFanAndHeaterQueryAndConfigSetAnswer;
import communicate.ownCommand.ownFaultInfoUploadEntry;
import communicate.ownCommand.ownHandControlInfo;
import communicate.ownCommand.ownIPAddressAndPortEntry;
import communicate.ownCommand.ownIPAddressAndPortSetAnswer;
import communicate.ownCommand.ownInPhaseControlAnswer;
import communicate.ownCommand.ownInPhaseControlEntry;
import communicate.ownCommand.ownInductionInfoEntry;
import communicate.ownCommand.ownLanePassage;
import communicate.ownCommand.ownLightGroupBrightnessAnswer;
import communicate.ownCommand.ownLightGroupBrightnessEntry;
import communicate.ownCommand.ownOutputConfigurationEntry;
import communicate.ownCommand.ownOutputConfigurationSetAnswer;
import communicate.ownCommand.ownOutputStatusEntry;
import communicate.ownCommand.ownPedestrianCrossingAnswer;
import communicate.ownCommand.ownPedestrianCrossingEntry;
import communicate.ownCommand.ownPedestrianLightsEntry;
import communicate.ownCommand.ownPedestrianLightsSetAnswer;
import communicate.ownCommand.ownPhaseConfigurationEntry;
import communicate.ownCommand.ownPhaseConfigurationSetAnswer;
import communicate.ownCommand.ownPresetGreenLightPhaseEntry;
import communicate.ownCommand.ownPresetGreenLightPhaseSetAnswer;
import communicate.ownCommand.ownQueueLengthUploadEntry;
import communicate.ownCommand.ownRestartNewsEntry;
import communicate.ownCommand.ownRestartNewsSetAnswer;
import communicate.ownCommand.ownSignalBaseInformationEntry;
import communicate.ownCommand.ownSignalOnlineStatusEntry;
import communicate.ownCommand.ownSignalTimeEntry;
import communicate.ownCommand.ownSignalTimeSetAnswer;
import communicate.ownCommand.ownSpecialHoursAnswer;
import communicate.ownCommand.ownSpecialHoursEntry;
import communicate.ownCommand.ownTemperatureEntry;
import communicate.ownCommand.ownTimeIntervalScheduleEntry;
import communicate.ownCommand.ownTimeIntervalScheduleSetAnswer;
import communicate.ownCommand.ownTrafficSignsDayplanEntry;
import communicate.ownCommand.ownTrafficSignsEntry;
import communicate.ownCommand.ownVoltageDetectionThresholdAnswer;
import communicate.ownCommand.ownVoltageDetectionThresholdEntry;
import communicate.ownCommand.ownCenterManualControlSetEntry.ownCenterManualControlInstruction;
import communicate.ownCommand.ownCenterSecretControlEntry.ownSecretRoute;
import communicate.ownCommand.ownCheckTimeEntry.ownCheckTimeType;
import communicate.ownCommand.ownCmdCurrentConfiguration.ownCurrentConfigurationCommand;
import communicate.ownCommand.ownCmdSignalBaseInformation.ownSignalBaseInformationCommand;
import communicate.ownCommand.ownCommandBase.ownCommandType;
import communicate.ownCommand.ownCommandBase.ownOperationObject;
import communicate.ownCommand.ownConflictRulesEntry.ConflicRule;
import communicate.ownCommand.ownConflictRulesEntry.Direction;
import communicate.ownCommand.ownConflictRulesEntry.Lanes;
import communicate.ownCommand.ownControlSchemeConfigurationEntry.ownControlSchemeControlMode;
import communicate.ownCommand.ownControlSchemeConfigurationEntry.ownPhaseConfiguration;
import communicate.ownCommand.ownControlSchemeListEntry.ownScheme;
import communicate.ownCommand.ownCrossingChannelizationInfoEntry.ownCrossingType;
import communicate.ownCommand.ownCrossingChannelizationInfoEntry.ownDirectionLanesInfo;
import communicate.ownCommand.ownCurrentControlSchemeSetEntry.ownControlSetMode;
import communicate.ownCommand.ownCurrentScheduleEntry.ownScheduleType;
import communicate.ownCommand.ownDailyPlanEntry.ownTimeInterval;
import communicate.ownCommand.ownDailySchedule.WeekDay;
import communicate.ownCommand.ownDetectorEntry.ownDetector;
import communicate.ownCommand.ownDetectorEntry.ownDetectorType;
import communicate.ownCommand.ownDetectorEntry.ownPositionDirection;
import communicate.ownCommand.ownDetectorEntry.ownDetector.ownDetectorFunction;
import communicate.ownCommand.ownDiagnosticDebugModeEntry.DebugMode;
import communicate.ownCommand.ownOutputConfigurationEntry.ownDirectionMode;
//import communicate.ownCommand.ownPedestrianLightsEntry.DetectPeriod;
import communicate.ownCommand.ownPresetGreenLightPhaseEntry.ownPresetGreenLightPhase;
import communicate.ownCommand.ownRestartNewsEntry.RestartMode;
import communicate.ownCommand.ownSpecialHoursEntry.ownHoursControlMode;
import communicate.ownCommand.ownTimeIntervalScheduleEntry.ownTimeIntervalSchedule;
import communicate.ownCommand.ownTrafficSignsDayplanEntry.ownTrafficSignsDayplan;
import communicate.ownCommand.ownTrafficSignsEntry.ownTrafficSigns;
import communicate.smpCommunicate.ownSignal;

import AcutatedForitop.acuted;
import AcutatedForitop.start;
import com.smp.test.SmsMessageBufferMgr;
import com.smp.test.dbsaveSets.DetectorInfo2DB;
import com.smp.test.dbsaveSets.DetectorInfo2DB.DetectorDBItem;
import com.smp2.collections.StatusSetAllDevices;

public class CommunicateListenAction implements ServletRequestAware {
	private static final long serialVersionUID = -2935007868903382201L;
	private static HttpServletRequest request;
	private static CommonService sw = new CommonService();

	private static ApplicationContext context = MyApplicationContextUtil.getContext();
	private static CommonService _CommonService = (CommonService) context.getBean("CommonService");
	//private static AlphaRemoteGuardParamsService alphaRemoteGuardParamsService = (AlphaRemoteGuardParamsService) context.getBean("AlphaRemoteGuardParamsService");
	//private static AlphaRemoteGuardEventService alphaRemoteGuardEventService = (AlphaRemoteGuardEventService) context.getBean("AlphaRemoteGuardEventService");
	public static SmsMessageBufferMgr smsMessageBuffer = new SmsMessageBufferMgr();

	private static int beInited = 0;
	private Integer port = 1111;
	private static String iip;
	private static int offlineThreshold=10;
	public static String StatusServerIp = ServerInfo.getStatusServerIP();
	public static int StatusServerPort = ServerInfo.getStatusServerPort();
	// ServerInfo.
	public static ownCommunicateCore core = ownCommunicateCore.getCore("127.0.0.1", ServerInfo.getServerListenPort());
	private ownSignal signal;
	private static List<Signal> signallist = new ArrayList();

	public static List<Signal> getSignallist() {
		return signallist;
	}

	public void setSignallist(List<Signal> signallist) {
		this.signallist = signallist;
	}

	private static List<EventBuffer> bufferlist = new ArrayList();
	private static List<Detectiondata> detectionlist = new ArrayList();
	private static List<Detectiondata> detectionlist2 = new ArrayList();

	public static String GetIdByIp(String ip) {
		for (int i = 0; i < signallist.size(); i++) {
			if (signallist.get(i).getIp() == null)
				continue;
			if (signallist.get(i).getIp().equals(ip) == false)
				continue;
			return signallist.get(i).getSigid().toString();
		}
		return "";
	}

	public static String GetIpById(int id) {
		for (int i = 0; i < signallist.size(); i++) {
			if (signallist.get(i).getSigid() == id) {
				// System.out.println("found id="+id);
				return signallist.get(i).getIp();
			}
		}
		return "";
	}

	public List<Detectiondata> getDetectionlist2() {
		return detectionlist2;
	}

	public void setDetectionlist2(List<Detectiondata> detectionlist2) {
		this.detectionlist2 = detectionlist2;
	}

	public List<Detectiondata> getDetectionlist() {
		return detectionlist;
	}

	public void setDetectionlist(List<Detectiondata> detectionlist) {
		this.detectionlist = detectionlist;
	}

	public static void ListenSignal() throws Exception {
		core.Open();
		core.StartListen();
		try {
			ApplicationContext context = MyApplicationContextUtil.getContext();
			SignalService signalService = (SignalService) context.getBean("SignalService");
			signallist = signalService.getSignalDAO().findAll();
			Date timecur = new Date();
			for (int i = 0; i < signallist.size(); i++) {
				if(signallist.get(i).getNtcip()==null) continue;
				iip = signallist.get(i).getIp() == null ? "" : signallist.get(i).getIp();
				if (!iip.equals("")) {
					annuniator_id annuid = new annuniator_id();
					annuid.setId(signallist.get(i).getSigid());
					annuid.setIp(signallist.get(i).getIp());
					if(signallist.get(i).getIp2()==null)annuid.setIp4G("");
					else annuid.setIp4G(signallist.get(i).getIp2());
					annuid.online.setOnline(false);
					//annuid.setRcvTime(timecur);//zx--
					AddAnnuniatorStatusModel(annuid);
					// System.out.println("AddAnnuniatorStatusModel ip="+iip);
					if (signallist.get(i).getNtcip().equals("0") == false
							&& signallist.get(i).getNtcip().equals("1") == false
							&& signallist.get(i).getNtcip().equals("2") == false)
						continue;
					InitAllSignal();
					// System.out.println("AddAnnuniatorStatusModel ok");
				}
			}
		} catch (Exception e) {
			core.StopListen();
			core.Close();
		}
	}

	public static String setPowerTrouble(String ip, int type) {
		int no = 905;
		int faulttype = 9;
		int childno = 3;
		long eventtime = ((new Date()).getTime()+8*60*60)/1000;
		long solve = 0;
		String Eventcontent = "漏保断电   断电报警";		// 0
		if(type==2)Eventcontent = "漏保断电已恢复";
		else if(type==3)Eventcontent = "路口断电已恢复";
		else if(type==1)Eventcontent = "路口断电   断电报警";	// 1
		
		if (FindbyIP(ip) > 0) {
			EventBuffer e = new EventBuffer(FindbyIP(ip), (int) eventtime, no, childno);// info.TimeIntervalInSeconds
			
			//smsMessageBuffer.setSmsMessage(Eventcontent, crossName4currentFault);
			smsMessageBuffer.setSmsMessage(Eventcontent, crossName4currentFault);
			//if(info.isResotred()) smsMessageBuffer.setSmsMessage3("", Eventcontent, crossName4currentFault, "platformRestore");
			//else 
			// 阿里云报警
			//smsMessageBuffer.setSmsMessage3(Eventcontent, "", crossName4currentFault, "platformAlert");
			if (bufferlist.indexOf(e) < 0) {
				bufferlist.add(e);
				try {
					System.out.println(e.getSigid().toString() + "************sigid*******" + ip + "-" + Eventcontent);
					_CommonService.getCommonDAO().UpdateSignalEvent(e.getSigid(), String.valueOf(e.getNo()),
							String.valueOf(e.getNo()), Integer.valueOf((int) eventtime), "",
							Integer.valueOf((int) solve), String.valueOf(e.getChildno()), Eventcontent);

				} catch (Exception e1) {
				}
				if (bufferlist.size() == 2) {
					bufferlist.remove(bufferlist.size() - 1);
				}
			}
			return Eventcontent;
		}
		return "";
	}
	private static void savefault2(String ip, ownFaultInfoUploadEntry info) {
		int no = 0;
		int faulttype = info.GetFaultType();
		int childno = info.GetChildNum();
		long solve = info.GetEventResolveTime();
		long eventtime = info.GetEventTime();
		String Eventcontent = info.GetEventContent();

		switch (faulttype) {
		case 5:
			no = 901;
			break; // 检测器故障
		// case 6: no=902; break; //配置错误
		case 8:
			no = 903;
			break; // 时钟错误
		case 19:
			no = 904;
			break; // 输出板硬黄闪
		case 9:
			no = 905;
			break; // 电源故障
		case 14:
		case 10:
			no = 906;
			break; // 配时方案转换
		case 1:
			no = 907;
			break; // 输出板通信故障
		case 3:
			no = 908;
			break; // 红灯熄灭故障
		case 11:
			no = 909;
			break; // 在线离线
		case 12:
			no = 910;
			break; // 机柜门开启
		case 6:
			no = 911;
			break; // 配时方案异常
		case 4:
			no = 912;
			break; // 信号冲突
		case 13:
			no = 913;
			break; // 信号电源错误
		case 2:
		case 21:
			no = 914;
			break; // 重启
		case 16:
			no = 916;
			break; // 编码格式错误
		case 255:
			no = 255;
			break;
		}
		if (FindbyIP(ip) > 0) {
			EventBuffer e = new EventBuffer(FindbyIP(ip), (int) eventtime, no, childno);// info.TimeIntervalInSeconds
			if (info.isSMSInfo()) {
				smsMessageBuffer.setSmsMessage(Eventcontent, crossName4currentFault);
				//if(info.isResotred()) smsMessageBuffer.setSmsMessage3("", Eventcontent, crossName4currentFault, "platformRestore");
				//else smsMessageBuffer.setSmsMessage3(Eventcontent, "", crossName4currentFault, "platformAlert");
			}
			if (bufferlist.indexOf(e) < 0) {
				bufferlist.add(e);
				try {
					System.out.println(e.getSigid().toString() + "************sigid*******" + ip + "-" + Eventcontent);
					_CommonService.getCommonDAO().UpdateSignalEvent(e.getSigid(), String.valueOf(e.getNo()),
							String.valueOf(e.getNo()), Integer.valueOf((int) eventtime), "",
							Integer.valueOf((int) solve), String.valueOf(e.getChildno()), Eventcontent);

				} catch (Exception e1) {
				}
				if (bufferlist.size() == 2) {
					bufferlist.remove(bufferlist.size() - 1);
				}
			}
		}

	}
	static private AlphaRemoteGuardEventAction guardEventAction = new AlphaRemoteGuardEventAction();
	//static private AlphaRemoteGuardParamsAction guardParamAction = new AlphaRemoteGuardParamsAction();
//	private static AlphaRemoteGuardParams queryRemoteGuardParamsByDeviceId(String deviceid) throws Exception{
//		
//		AlphaRemoteGuardParams item = null;
//		try {
//			item = alphaRemoteGuardParamsService.queryItemByDeviceId(deviceid);
//		}catch(Exception e) {
//			
//		}
//		if(item == null) {
//			item = new AlphaRemoteGuardParams(0, deviceid, "未知", "未知");	// 如果该遥控未在数据库中注册，相关信息保存为未知
//		}
//		return item;
//	}
//	private static void SaveGuardInfo2DB(Date guardtime, String guardinfo, String deviceid) throws Exception{
//		
//		System.out.println("SaveGuardInfo2DB guardinfo="+guardinfo+" deviceid="+deviceid);
//		//AlphaRemoteGuardParams guardparams = queryRemoteGuardParamsByDeviceId(deviceid); System.out.println("guardparams is null?"+guardparams==null?"true":"false");
//		AlphaRemoteGuardEvent aresult = new AlphaRemoteGuardEvent();
//		aresult.setGuardTime(guardtime);	System.out.println("guardparams 1");
//		aresult.setGuardInfo(guardinfo);	System.out.println("guardparams 2");
//		aresult.setDeviceId(deviceid);		System.out.println("guardparams 3");
//		aresult.setBelongUnit("Unit1");	System.out.println("guardparams 4");//guardparams.getBelongUnit()
//		aresult.setBelongPerson("Person1");	System.out.println("guardparams 5");//guardparams.getBelongPerson()
//		alphaRemoteGuardEventService.save(aresult);	System.out.println("guardparams 6");
//	}
	public static void saveRemoteControlInfo(String ip, ownHandControlInfo info) {
		if (FindbyIP(ip) > 0) {
			EventBuffer e = new EventBuffer(FindbyIP(ip), (int) info.time4HandControl, 7, 3);// info.TimeIntervalInSeconds
			//if (info.isSMSInfo()) {
			smsMessageBuffer.setSmsMessage(info.getHandControlInfoMore(), crossName4currentFault);
			//}
			if (bufferlist.indexOf(e) < 0) {
				bufferlist.add(e);
				try {
					System.out.println(e.getSigid().toString() + "************sigid*******" + ip + "-" + info.getHandControlInfo());
					_CommonService.getCommonDAO().UpdateSignalEvent(e.getSigid(), String.valueOf(e.getNo()),
							String.valueOf(e.getNo()), Integer.valueOf((int) info.time4HandControl), "",
							0, String.valueOf(e.getChildno()), info.getHandControlInfoMore());

				} catch (Exception e1) {
				}
				System.out.println("saveRemoteControlInfo 001");
				try {
					
					String fmtmsg=String.format("%s:%s ", crossName4currentFault==null?"":crossName4currentFault, info.getHandControlInfoMore());//System.out.println("saveRemoteControlInfo 002");
					guardEventAction.SaveGuardInfo2DB(new Date(), fmtmsg, info.getHandControlId());//System.out.println("saveRemoteControlInfo 004");
				}catch(Exception e2) {
					System.out.println("saveRemoteControlInfo e2 exception="+e2.toString());
				}
				System.out.println("saveRemoteControlInfo 005");
				if (bufferlist.size() == 2) {
					bufferlist.remove(bufferlist.size() - 1);
				}
			}
		}
	}
	
	private static void savefault(String ip, ownFaultInfoUploadEntry info) {
		int no = 0;
		int childno = 0;
		// System.out.println("save fault");
		no = info.DetectFault() == true ? 1 : no;
		no = info.ConfigurationError() == true ? 2 : no;
		no = info.ClockError() == true ? 3 : no;
		no = info.HardYellowFlash() == true ? 4 : no;
		no = info.PowerAnomaly() == true ? 5 : no;
		no = info.TimingPlanChange() == true ? 6 : no;
		no = info.SignalDrivingModuleFault() == true ? 7 : no;
		no = info.RedLightOut() == true ? 8 : no;

		no = info.Connected() == true ? 9 : no;
		no = info.CabinetDoorOpened() == true ? 10 : no;
		no = info.TimingPlanFault() == true ? 11 : no;
		no = info.SignalCollision() == true ? 12 : no;
		no = info.SignalPowerError() == true ? 13 : no;
		no = info.CoilINVoltageLow() == true ? 14 : no;
		no = info.ElectricLeakage() == true ? 15 : no;
		no = info.CodeFormatError() == true ? 16 : no;

		String Eventcontent = "";
		switch (no) {
		case 1:
			Eventcontent = "检测器故障";
			no = 901;
			break;
		case 2:
			Eventcontent = "配置错误";
			no = 902;
			break;
		case 3:
			Eventcontent = "时钟错误";
			no = 903;
			break;
		case 4:
			Eventcontent = "输出版硬黄闪";
			no = 904;
			break;
		case 5:
			Eventcontent = "电源异常";
			no = 905;
			break;
		case 6:
			Eventcontent = "配时方案转换";
			no = 906;
			break;
		case 7:
			Eventcontent = "信号驱动模块故障";
			no = 907;
			break;
		case 8:
			Eventcontent = "红灯熄灭故障";
			no = 908;
			break;
		case 9:
			Eventcontent = "在线、离线";
			no = 909;
			break;
		case 10:
			Eventcontent = "机柜门开启";
			no = 910;
			break;
		case 11:
			Eventcontent = "配时方案异常";
			no = 911;
			break;
		case 12:
			Eventcontent = "信号冲突";
			no = 912;
			break;
		case 13:
			Eventcontent = "信号电源错误";
			no = 913;
			break;
		case 14:
			Eventcontent = "进线电压过低";
			no = 914;
			break;
		case 15:
			Eventcontent = "漏电";
			no = 915;
			break;
		case 16:
			Eventcontent = "编码格式错误";
			no = 916;
			break;

		}

		EventBuffer e = new EventBuffer(FindbyIP(ip), info.TimeIntervalInSeconds, no, childno);
		if (bufferlist.indexOf(e) < 0) {
			bufferlist.add(e);
			try {
				// _CommonService.getCommonDAO().UpdateSignalEvent(661, "901", "901", 12, "", 1,
				// "", "456");
				System.out.println(e.getSigid().toString() + "************sigid*******" + ip);
				_CommonService.getCommonDAO().UpdateSignalEvent(e.getSigid(), String.valueOf(e.getNo()),
						String.valueOf(e.getNo()), Integer.valueOf(e.getFindtime()), "", 0,
						String.valueOf(e.getChildno()), Eventcontent);
				// _CommonService.getCommonDAO().UpdateSignalEvent(e.getSigid().intValue(),
				// e.getNo().ToString(), e.getNo(), e.getFindtime(),0,0,e.getChildno(),
				// Eventcontent);
				// System.out.println("fault DAO");
			} catch (Exception e1) {
				// TODO Auto-generated catch block
				// e1.printStackTrace();
			}
			if (bufferlist.size() == 2) {
				bufferlist.remove(bufferlist.size() - 1);
			}
		}
	}
	public static int saveDetectionDataByOriginalData(byte[] packet, String ipaddr) {
		ownDetectionDataUploadEntry detectStatus = new ownDetectionDataUploadEntry(packet);
		saveDetectionData(ipaddr, (ownDetectionDataUploadEntry) detectStatus);
		return 1;
	}
	public static int saveQueueLengthDataByOriginalData(byte[] packet, String ipaddr) {
		ownQueueLengthUploadEntry queueStatus = new ownQueueLengthUploadEntry(packet);
		savequeueLength(ipaddr, queueStatus);
		return 1;
	}
	public static int saveHandRemoteDataByOriginalData(byte[] packet, String ipaddr) {
		ownHandControlInfo handControlInfo = new ownHandControlInfo(packet);
		CommunicateListenAction.saveRemoteControlInfo(ipaddr, handControlInfo);
		return 1;
	}
	public static int savePowerOffDataByOriginalData(byte[] packet, String ipaddr) {
		byte type=(byte)(packet[9]&0xFF);
		int ret=-1;
		if((type&0xE0)!=0) {
			if((type&0x80) != 0) {
				System.out.println("4G Alarm: All Power Off restored, ip=" + ipaddr);
//				if((type&0x60) != 0) {
//					ret = 5;
//				}else 
				if((type&0x40) != 0) {
					//CommunicateListenAction.setPowerTrouble(ipaddr, 3); 	// AC power restore
					ret=3;
				}else if((type&0x20) != 0) {
					//CommunicateListenAction.setPowerTrouble(ipaddr, 2);	// power restore
					ret = 2;
				}	 
			}
			else if((type&0x40) != 0) {
				System.out.println("4G Alarm: AcPowerOff, ip=" + ipaddr);
				//CommunicateListenAction.setPowerTrouble(ipaddr, 1);
				ret = 1;
			}else if((type&0x20) != 0) {
				System.out.println("4G Alarm: PowerOff, ip=" + ipaddr);
				//CommunicateListenAction.setPowerTrouble(ipaddr, 0);
				ret = 0;
			}
		}
		return ret;
	}
	public static void saveDetectionData(String ip, JSONArray array) {
		if(array==null || array.size()==0) return;
		long time = (new Date().getTime()/1000);
		for(int i=0;i<array.size();i++) {
			JSONObject obj = array.getJSONObject(i);
			try {
				if(obj.getInteger("AvgFlow")<=0) continue;
				DetectorDBItem item = DetectorInfo2DB.createNewItem();
				item.sigip = ip;
				item.time = (int)time;
				item.speed = obj.getInteger("AvgSpeed");
				item.flow = obj.getInteger("AvgFlow");
				item.occupancy = obj.getInteger("Occupancy");
				item.density = obj.getInteger("Density");
				item.vehicleLength = obj.getInteger("AvgVehicleLength");
				item.vehicleBig=obj.getInteger("BigVehicleRatio");
				item.vehicleMiddle = obj.getInteger("MediumVehicleRatio");
				item.vehicleSmall = obj.getInteger("MiniVehicleRatio");
				item.detectorno = obj.getInteger("DetectorNo");
				item.queueLength = 0;
				item.vehicleTimespan=obj.getInteger("AvgTimeInterval");
				item.isQueueLength = 0;
				DetectorInfo2DB.addDetectorInfoDBItem(item);
				
			} catch (Exception e1) {
				// TODO Auto-generated catch block
				System.out.println("saveDetectionData Exception:"+e1.toString());
				//e1.printStackTrace();
			}
		}
	}
	private static void saveDetectionData(String ip, ownDetectionDataUploadEntry info) {

		if (info.DetectionCount() > 0) {
			// Prepare need update record list
			List<Detectiondata> needUpdate = null;
			// Scan every upload object check it need to update
			long stime = System.currentTimeMillis();
			for (int i = 0; i < info.DetectionCount(); i++) {			
				if (info.DetectionData.get(i).AvgFlow == 0)
					continue;
				Detectiondata e = new Detectiondata();
				Signal s = new Signal();
				s.setIp(ip);
				e.setSignal(s);
				e.setDetectno(info.DetectionData.get(i).DetecotrNo);
				e.setSecond(info.DetectionTime);
				e.setFlow(info.DetectionData.get(i).AvgFlow);
				e.setSpeed((short) info.DetectionData.get(i).AvgSpeed);
				e.setVehicletimespan((short) info.DetectionData.get(i).AvgTimeInterval);
				e.setVehiclelength((short) info.DetectionData.get(i).AvgVehicleLength);
				e.setBigvehicle((short) info.DetectionData.get(i).BigVehicleRatio);
				e.setDensity((short) info.DetectionData.get(i).Density);
				e.setMiddlevehicle((short) info.DetectionData.get(i).MediumVehicleRatio);
				e.setSmallvehicle((short) info.DetectionData.get(i).MiniVehicleRatio);
				e.setOccupancy((short) info.DetectionData.get(i).Occupancy);
				if (needUpdate == null) {
					needUpdate = new ArrayList();
				}

				needUpdate.add(e);
				// Record in detection list when it's new
				// if ( j >= detectionlist.size() ) { detectionlist.add(e); }

			}
			long etime2 = System.currentTimeMillis();
			if(etime2-stime>1000) {
				System.out.printf("saveDetectionData dataorganize overtime %d\r\n", etime2-stime);
			}
			if ((needUpdate != null) && (needUpdate.size() > 0)) {
				// save
				for (int i = 0; i < needUpdate.size(); i++) {
					// save current data
					try {
						DetectorDBItem item = DetectorInfo2DB.createNewItem();
						item.sigip = ip;
						item.time = needUpdate.get(i).getSecond();
						item.speed = (int)needUpdate.get(i).getSpeed();
						item.flow = needUpdate.get(i).getFlow();
						item.occupancy = (int)needUpdate.get(i).getOccupancy();
						item.density = (int)needUpdate.get(i).getDensity();
						item.vehicleLength = (int)needUpdate.get(i).getVehiclelength();
						item.vehicleBig=(int)needUpdate.get(i).getBigvehicle();
						item.vehicleMiddle = (int)needUpdate.get(i).getMiddlevehicle();
						item.vehicleSmall = (int)needUpdate.get(i).getSmallvehicle();
						item.detectorno = needUpdate.get(i).getDetectno();
						item.queueLength = 0;
						item.vehicleTimespan=(int)needUpdate.get(i).getVehicletimespan();
						item.isQueueLength = 0;
						DetectorInfo2DB.addDetectorInfoDBItem(item);
						
					} catch (Exception e1) {
						// TODO Auto-generated catch block
						System.out.println("saveDetectionData Exception:"+e1.toString());
						//e1.printStackTrace();
					}
				}
			}
			long etime = System.currentTimeMillis();
			if(etime-stime>1000) {
				System.out.printf("saveDetectionData data store overtime %d\r\n", etime-stime);
			}
		}
	}

	private static void savequeueLength(String ip, ownQueueLengthUploadEntry info) {

		if (info.DetectionCount() > 0) {
			// Prepare need update record list
			List<Detectiondata> needUpdate = null;
			// Scan every upload object check it need to update
			for (int i = 0; i < info.DetectionCount(); i++) {
				// Find upload item in detectionlist
				int j = 0;
				while (j < detectionlist.size()) {
					Detectiondata item = detectionlist.get(j);
					// Find detection by Signal ( IP ) and Detection No. ( * warning: exclude
					// detection time )
					if ((item.getSignal().getIp().equals(ip))
							&& (item.getDetectno() == info.DetectionData.get(i).DetecotrNo)) {
						// Found, break;
						break;
					}
					j++;
				}
				// If not fonund or detection time diff, upload item will be update
				if ((j >= detectionlist.size()) || (detectionlist.get(j).getSecond() != info.DetectionTime)) {
					// Get exists detection for update or create new detection
					Detectiondata e = (j >= detectionlist.size()) ? new Detectiondata() : detectionlist.get(j);
					// Initialization created detection
					if (j >= detectionlist.size()) {
						Signal s = new Signal();
						s.setIp(ip);

						e.setSignal(s);
						e.setDetectno(info.DetectionData.get(i).DetecotrNo);
					}
					// Update detection data
					e.setSecond(info.DetectionTime);
					e.setQueuelength(info.DetectionData.get(i).QueueLength);
					// Record in update list
					if (needUpdate == null) {
						needUpdate = new ArrayList();
					}
					;
					needUpdate.add(e);
					// Record in detection list when it's new
					if (j >= detectionlist.size()) {
						detectionlist.add(e);
					}
				}
			}

			if ((needUpdate != null) && (needUpdate.size() > 0)) {
				// save
				for (int i = 0; i < needUpdate.size(); i++) {
					// save current data
					try {
						
						DetectorDBItem item = DetectorInfo2DB.createNewItem();
						item.sigip = ip;
						item.time = needUpdate.get(i).getSecond();
						item.speed = 0;
						item.flow = 0;
						item.occupancy = 0;
						item.density = 0;
						item.vehicleLength = 0;
						item.vehicleBig=0;
						item.vehicleTimespan=0;
						item.vehicleMiddle = 0;
						item.vehicleSmall = 0;
						item.detectorno = needUpdate.get(i).getDetectno();
						item.queueLength = needUpdate.get(i).getQueuelength();
						item.isQueueLength = 1;
						DetectorInfo2DB.addDetectorInfoDBItem(item);
						
						_CommonService.getCommonDAO().UpdateDetectionData(ip,
								needUpdate.get(i).getSecond(), // Integer.valueOf(String.valueOf(needUpdate.get(i).getTime())),
								null, null, null, null, null, null, null, null, null,
								Integer.valueOf(needUpdate.get(i).getDetectno()), needUpdate.get(i).getQueuelength(), 1// QueueLength
						);
					} catch (Exception e1) {
						// TODO Auto-generated catch block
						e1.printStackTrace();
					}
				}
			}
		}
	}

	private static String crossName4currentFault = new String();

	private static Integer FindbyIP(String ip) {
		crossName4currentFault = "";
		if (beInited == 0) {
			beInited = 1;
			ApplicationContext context = MyApplicationContextUtil.getContext();
			SignalService signalService = (SignalService) context.getBean("SignalService");
			signallist = signalService.getSignalDAO().findAll();
		}
		for (int i = 0; i < signallist.size(); i++) {
			if (signallist.get(i).getIp().equals(ip)) {
				crossName4currentFault = signallist.get(i).getBasCross().getName();
				return signallist.get(i).getSigid();
			}
		}
		return 0;
	}

	private static String FindCrossNameByIP(String ip) {
		if (beInited == 0) {
			beInited = 1;
			ApplicationContext context = MyApplicationContextUtil.getContext();
			SignalService signalService = (SignalService) context.getBean("SignalService");
			signallist = signalService.getSignalDAO().findAll();
		}
		for (int i = 0; i < signallist.size(); i++) {
			if (signallist.get(i).getIp().equals(ip)) {
				return signallist.get(i).getBasCross().getName();
			}
		}
		return "";
	}

	public static void savePhaseSessionExtDev(String ip) {
		String[] statusArray = new String[33];
		for (int i = 0; i < statusArray.length; i++) {
			statusArray[i] = "0";
		}
		SingleStatusModel model = new SingleStatusModel(ip.toString(), statusArray);
		model.setGuardCarInfo(0, 0, 0, 0, 0);
		model.setControlType(0); // just for 5U
		// model.setCountDown(rtn.countdown, rtn.countdowncolor); // 需要确定是否还有其它地方设置倒计时
		model.setDayplanCur(0);
		model.setDayplanItemCur(0);
		model.setModeCur(0);
		model.setModeItemCur(0);
		model.setPhaseCur(0);
		model.setSchemeCur(0);
		model.setSignalTimeDiffCur(0);
		model.setTotalDayplansCur(0);
		model.setTotalPhasesCur(0);
		// SetAnnuniatorStatus();
		AddSingleStatusModel(model);
	}

	private static void savePhaseSession(String ip, ownOutputStatusEntry rtn) {
		Integer lightstatus;
		String[] statusArray = new String[33];
		for (int i = 0; i < statusArray.length; i++) {
			statusArray[i] = "0";
		}
		if (rtn.NorthStraight == null && rtn.EastStraight == null && rtn.SouthStraight == null
				&& rtn.WesternStraight == null) {
			System.out.println("All be Null");
		} else {
			rtn.lastSignalTime = new Date();
			lightstatus = 6;
			if (rtn.NorthStraight.getGreenStatus()) {
				lightstatus = 3;
			} else if (rtn.NorthStraight.getGreenFlashStatus()) {
				lightstatus = 5;
			} else {
			}
			if (rtn.NorthStraight.getYellowFlashStatus()) {
				lightstatus = 4;
			} else if (rtn.NorthStraight.getYellowStatus()) {
				lightstatus = 2;
			} else {
			}
			if (rtn.NorthStraight.getRedFlashStatus()) {
				lightstatus = 7;
			} else if (rtn.NorthStraight.getRedStatus()) {
				lightstatus = 1;
			} else {
			}
			statusArray[0] = lightstatus.toString();

			Map m2 = new HashMap();
			lightstatus = 6;
			if (rtn.NorthTurnLeft.getGreenStatus()) {
				lightstatus = 3;
			} else if (rtn.NorthTurnLeft.getGreenFlashStatus()) {
				lightstatus = 5;
			} else {
			}
			if (rtn.NorthTurnLeft.getYellowFlashStatus()) {
				lightstatus = 4;
			} else if (rtn.NorthTurnLeft.getYellowStatus()) {
				lightstatus = 2;
			} else {
			}
			if (rtn.NorthTurnLeft.getRedFlashStatus()) {
				lightstatus = 7;
			} else if (rtn.NorthTurnLeft.getRedStatus()) {
				lightstatus = 1;
			} else {
			}
			statusArray[1] = lightstatus.toString();

			Map m3 = new HashMap();
			lightstatus = 6;
			if (rtn.NorthTurnRight.getGreenStatus()) {
				lightstatus = 3;
			} else if (rtn.NorthTurnRight.getGreenFlashStatus()) {
				lightstatus = 5;
			} else {
			}
			if (rtn.NorthTurnRight.getYellowFlashStatus()) {
				lightstatus = 4;
			} else if (rtn.NorthTurnRight.getYellowStatus()) {
				lightstatus = 2;
			} else {
			}
			if (rtn.NorthTurnRight.getRedFlashStatus()) {
				lightstatus = 7;
			} else if (rtn.NorthTurnRight.getRedStatus()) {
				lightstatus = 1;
			} else {
			}
			statusArray[2] = lightstatus.toString();

			Map m4 = new HashMap();
			lightstatus = 6;
			if (rtn.NorthSidewalk.getGreenStatus()) {
				lightstatus = 3;
			} else if (rtn.NorthSidewalk.getGreenFlashStatus()) {
				lightstatus = 5;
			} else {
			}
			if (rtn.NorthSidewalk.getYellowFlashStatus()) {
				lightstatus = 4;
			} else if (rtn.NorthSidewalk.getYellowStatus()) {
				lightstatus = 2;
			} else {
			}
			if (rtn.NorthSidewalk.getRedFlashStatus()) {
				lightstatus = 7;
			} else if (rtn.NorthSidewalk.getRedStatus()) {
				lightstatus = 1;
			} else {
			}
			statusArray[3] = lightstatus.toString();

			Map m5 = new HashMap();
			lightstatus = 6;
			if (rtn.NorthNonMotorized.getGreenStatus()) {
				lightstatus = 3;
			} else if (rtn.NorthNonMotorized.getGreenFlashStatus()) {
				lightstatus = 5;
			} else {
			}
			if (rtn.NorthNonMotorized.getYellowFlashStatus()) {
				lightstatus = 4;
			} else if (rtn.NorthNonMotorized.getYellowStatus()) {
				lightstatus = 2;
			} else {
			}
			if (rtn.NorthNonMotorized.getRedFlashStatus()) {
				lightstatus = 7;
			} else if (rtn.NorthNonMotorized.getRedStatus()) {
				lightstatus = 1;
			} else {
			}
			statusArray[4] = lightstatus.toString();

			Map m6 = new HashMap();
			lightstatus = 6;
			if (rtn.NorthTurnRound.getGreenStatus()) {
				lightstatus = 3;
			} else if (rtn.NorthTurnRound.getGreenFlashStatus()) {
				lightstatus = 5;
			} else {
			}
			if (rtn.NorthTurnRound.getYellowFlashStatus()) {
				lightstatus = 4;
			} else if (rtn.NorthTurnRound.getYellowStatus()) {
				lightstatus = 2;
			} else {
			}
			if (rtn.NorthTurnRound.getRedFlashStatus()) {
				lightstatus = 7;
			} else if (rtn.NorthTurnRound.getRedStatus()) {
				lightstatus = 1;
			} else {
			}
			statusArray[5] = lightstatus.toString();

			Map m7 = new HashMap();
			lightstatus = 6;
			if (rtn.NorthExtend1.getGreenStatus()) {
				lightstatus = 3;
			} else if (rtn.NorthExtend1.getGreenFlashStatus()) {
				lightstatus = 5;
			} else {
			}
			if (rtn.NorthExtend1.getYellowFlashStatus()) {
				lightstatus = 4;
			} else if (rtn.NorthExtend1.getYellowStatus()) {
				lightstatus = 2;
			} else {
			}
			if (rtn.NorthExtend1.getRedFlashStatus()) {
				lightstatus = 7;
			} else if (rtn.NorthExtend1.getRedStatus()) {
				lightstatus = 1;
			} else {
			}
			statusArray[6] = lightstatus.toString();

			Map m8 = new HashMap();
			lightstatus = 6;
			if (rtn.NorthExtend2.getGreenStatus()) {
				lightstatus = 3;
			} else if (rtn.NorthExtend2.getGreenFlashStatus()) {
				lightstatus = 5;
			} else {
			}
			if (rtn.NorthExtend2.getYellowFlashStatus()) {
				lightstatus = 4;
			} else if (rtn.NorthExtend2.getYellowStatus()) {
				lightstatus = 2;
			} else {
			}
			if (rtn.NorthExtend2.getRedFlashStatus()) {
				lightstatus = 7;
			} else if (rtn.NorthExtend2.getRedStatus()) {
				lightstatus = 1;
			} else {
			}
			statusArray[7] = lightstatus.toString();

			Map m9 = new HashMap();
			lightstatus = 6;
			if (rtn.EastStraight.getGreenStatus()) {
				lightstatus = 3;
			} else if (rtn.EastStraight.getGreenFlashStatus()) {
				lightstatus = 5;
			} else {
			}
			if (rtn.EastStraight.getYellowFlashStatus()) {
				lightstatus = 4;
			} else if (rtn.EastStraight.getYellowStatus()) {
				lightstatus = 2;
			} else {
			}
			if (rtn.EastStraight.getRedFlashStatus()) {
				lightstatus = 7;
			} else if (rtn.EastStraight.getRedStatus()) {
				lightstatus = 1;
			} else {
			}
			statusArray[8] = lightstatus.toString();

			Map m10 = new HashMap();
			lightstatus = 6;
			if (rtn.EastTurnLeft.getGreenStatus()) {
				lightstatus = 3;
			} else if (rtn.EastTurnLeft.getGreenFlashStatus()) {
				lightstatus = 5;
			} else {
			}
			if (rtn.EastTurnLeft.getYellowFlashStatus()) {
				lightstatus = 4;
			} else if (rtn.EastTurnLeft.getYellowStatus()) {
				lightstatus = 2;
			} else {
			}
			if (rtn.EastTurnLeft.getRedFlashStatus()) {
				lightstatus = 7;
			} else if (rtn.EastTurnLeft.getRedStatus()) {
				lightstatus = 1;
			} else {
			}
			statusArray[9] = lightstatus.toString();

			Map m11 = new HashMap();
			lightstatus = 6;
			if (rtn.EastTurnRight.getGreenStatus()) {
				lightstatus = 3;
			} else if (rtn.EastTurnRight.getGreenFlashStatus()) {
				lightstatus = 5;
			} else {
			}
			if (rtn.EastTurnRight.getYellowFlashStatus()) {
				lightstatus = 4;
			} else if (rtn.EastTurnRight.getYellowStatus()) {
				lightstatus = 2;
			} else {
			}
			if (rtn.EastTurnRight.getRedFlashStatus()) {
				lightstatus = 7;
			} else if (rtn.EastTurnRight.getRedStatus()) {
				lightstatus = 1;
			} else {
			}
			statusArray[10] = lightstatus.toString();

			Map m12 = new HashMap();
			lightstatus = 6;
			if (rtn.EastSidewalk.getGreenStatus()) {
				lightstatus = 3;
			} else if (rtn.EastSidewalk.getGreenFlashStatus()) {
				lightstatus = 5;
			} else {
			}
			if (rtn.EastSidewalk.getYellowFlashStatus()) {
				lightstatus = 4;
			} else if (rtn.EastSidewalk.getYellowStatus()) {
				lightstatus = 2;
			} else {
			}
			if (rtn.EastSidewalk.getRedFlashStatus()) {
				lightstatus = 7;
			} else if (rtn.EastSidewalk.getRedStatus()) {
				lightstatus = 1;
			} else {
			}
			statusArray[11] = lightstatus.toString();

			Map m13 = new HashMap();
			lightstatus = 6;
			if (rtn.EastNonMotorized.getGreenStatus()) {
				lightstatus = 3;
			} else if (rtn.EastNonMotorized.getGreenFlashStatus()) {
				lightstatus = 5;
			} else {
			}
			if (rtn.EastNonMotorized.getYellowFlashStatus()) {
				lightstatus = 4;
			} else if (rtn.EastNonMotorized.getYellowStatus()) {
				lightstatus = 2;
			} else {
			}
			if (rtn.EastNonMotorized.getRedFlashStatus()) {
				lightstatus = 7;
			} else if (rtn.EastNonMotorized.getRedStatus()) {
				lightstatus = 1;
			} else {
			}
			statusArray[12] = lightstatus.toString();

			Map m14 = new HashMap();
			lightstatus = 6;
			if (rtn.EastTurnRound.getGreenStatus()) {
				lightstatus = 3;
			} else if (rtn.EastTurnRound.getGreenFlashStatus()) {
				lightstatus = 5;
			} else {
			}
			if (rtn.EastTurnRound.getYellowFlashStatus()) {
				lightstatus = 4;
			} else if (rtn.EastTurnRound.getYellowStatus()) {
				lightstatus = 2;
			} else {
			}
			if (rtn.EastTurnRound.getRedFlashStatus()) {
				lightstatus = 7;
			} else if (rtn.EastTurnRound.getRedStatus()) {
				lightstatus = 1;
			} else {
			}
			statusArray[13] = lightstatus.toString();

			Map m15 = new HashMap();
			lightstatus = 6;
			if (rtn.EastExtend1.getGreenStatus()) {
				lightstatus = 3;
			} else if (rtn.EastExtend1.getGreenFlashStatus()) {
				lightstatus = 5;
			} else {
			}
			if (rtn.EastExtend1.getYellowFlashStatus()) {
				lightstatus = 4;
			} else if (rtn.EastExtend1.getYellowStatus()) {
				lightstatus = 2;
			} else {
			}
			if (rtn.EastExtend1.getRedFlashStatus()) {
				lightstatus = 7;
			} else if (rtn.EastExtend1.getRedStatus()) {
				lightstatus = 1;
			} else {
			}
			statusArray[14] = lightstatus.toString();

			Map m16 = new HashMap();
			lightstatus = 6;
			if (rtn.EastExtend2.getGreenStatus()) {
				lightstatus = 3;
			} else if (rtn.EastExtend2.getGreenFlashStatus()) {
				lightstatus = 5;
			} else {
			}
			if (rtn.EastExtend2.getYellowFlashStatus()) {
				lightstatus = 4;
			} else if (rtn.EastExtend2.getYellowStatus()) {
				lightstatus = 2;
			} else {
			}
			if (rtn.EastExtend2.getRedFlashStatus()) {
				lightstatus = 7;
			} else if (rtn.EastExtend2.getRedStatus()) {
				lightstatus = 1;
			} else {
			}
			statusArray[15] = lightstatus.toString();

			Map m17 = new HashMap();
			lightstatus = 6;
			if (rtn.SouthStraight.getGreenStatus()) {
				lightstatus = 3;
			} else if (rtn.SouthStraight.getGreenFlashStatus()) {
				lightstatus = 5;
			} else {
			}
			if (rtn.SouthStraight.getYellowFlashStatus()) {
				lightstatus = 4;
			} else if (rtn.SouthStraight.getYellowStatus()) {
				lightstatus = 2;
			} else {
			}
			if (rtn.SouthStraight.getRedFlashStatus()) {
				lightstatus = 7;
			} else if (rtn.SouthStraight.getRedStatus()) {
				lightstatus = 1;
			} else {
			}
			statusArray[16] = lightstatus.toString();

			Map m18 = new HashMap();
			lightstatus = 6;
			if (rtn.SouthTurnLeft.getGreenStatus()) {
				lightstatus = 3;
			} else if (rtn.SouthTurnLeft.getGreenFlashStatus()) {
				lightstatus = 5;
			} else {
			}
			if (rtn.SouthTurnLeft.getYellowFlashStatus()) {
				lightstatus = 4;
			} else if (rtn.SouthTurnLeft.getYellowStatus()) {
				lightstatus = 2;
			} else {
			}
			if (rtn.SouthTurnLeft.getRedFlashStatus()) {
				lightstatus = 7;
			} else if (rtn.SouthTurnLeft.getRedStatus()) {
				lightstatus = 1;
			} else {
			}
			statusArray[17] = lightstatus.toString();

			Map m19 = new HashMap();
			lightstatus = 6;
			if (rtn.SouthTurnRight.getGreenStatus()) {
				lightstatus = 3;
			} else if (rtn.SouthTurnRight.getGreenFlashStatus()) {
				lightstatus = 5;
			} else {
			}
			if (rtn.SouthTurnRight.getYellowFlashStatus()) {
				lightstatus = 4;
			} else if (rtn.SouthTurnRight.getYellowStatus()) {
				lightstatus = 2;
			} else {
			}
			if (rtn.SouthTurnRight.getRedFlashStatus()) {
				lightstatus = 7;
			} else if (rtn.SouthTurnRight.getRedStatus()) {
				lightstatus = 1;
			} else {
			}
			statusArray[18] = lightstatus.toString();

			Map m20 = new HashMap();
			lightstatus = 6;
			if (rtn.SouthSidewalk.getGreenStatus()) {
				lightstatus = 3;
			} else if (rtn.SouthSidewalk.getGreenFlashStatus()) {
				lightstatus = 5;
			} else {
			}
			if (rtn.SouthSidewalk.getYellowFlashStatus()) {
				lightstatus = 4;
			} else if (rtn.SouthSidewalk.getYellowStatus()) {
				lightstatus = 2;
			} else {
			}
			if (rtn.SouthSidewalk.getRedFlashStatus()) {
				lightstatus = 7;
			} else if (rtn.SouthSidewalk.getRedStatus()) {
				lightstatus = 1;
			} else {
			}
			statusArray[19] = lightstatus.toString();

			Map m21 = new HashMap();
			lightstatus = 6;
			if (rtn.SouthNonMotorized.getGreenStatus()) {
				lightstatus = 3;
			} else if (rtn.SouthNonMotorized.getGreenFlashStatus()) {
				lightstatus = 5;
			} else {
			}
			if (rtn.SouthNonMotorized.getYellowFlashStatus()) {
				lightstatus = 4;
			} else if (rtn.SouthNonMotorized.getYellowStatus()) {
				lightstatus = 2;
			} else {
			}
			if (rtn.SouthNonMotorized.getRedFlashStatus()) {
				lightstatus = 7;
			} else if (rtn.SouthNonMotorized.getRedStatus()) {
				lightstatus = 1;
			} else {
			}
			statusArray[20] = lightstatus.toString();

			Map m22 = new HashMap();
			lightstatus = 6;
			if (rtn.SouthTurnRound.getGreenStatus()) {
				lightstatus = 3;
			} else if (rtn.SouthTurnRound.getGreenFlashStatus()) {
				lightstatus = 5;
			} else {
			}
			if (rtn.SouthTurnRound.getYellowFlashStatus()) {
				lightstatus = 4;
			} else if (rtn.SouthTurnRound.getYellowStatus()) {
				lightstatus = 2;
			} else {
			}
			if (rtn.SouthTurnRound.getRedFlashStatus()) {
				lightstatus = 7;
			} else if (rtn.SouthTurnRound.getRedStatus()) {
				lightstatus = 1;
			} else {
			}
			statusArray[21] = lightstatus.toString();

			Map m23 = new HashMap();
			lightstatus = 6;
			if (rtn.SouthExtend1.getGreenStatus()) {
				lightstatus = 3;
			} else if (rtn.SouthExtend1.getGreenFlashStatus()) {
				lightstatus = 5;
			} else {
			}
			if (rtn.SouthExtend1.getYellowFlashStatus()) {
				lightstatus = 4;
			} else if (rtn.SouthExtend1.getYellowStatus()) {
				lightstatus = 2;
			} else {
			}
			if (rtn.SouthExtend1.getRedFlashStatus()) {
				lightstatus = 7;
			} else if (rtn.SouthExtend1.getRedStatus()) {
				lightstatus = 1;
			} else {
			}
			statusArray[22] = lightstatus.toString();

			Map m24 = new HashMap();
			lightstatus = 6;
			if (rtn.SouthExtend2.getGreenStatus()) {
				lightstatus = 3;
			} else if (rtn.SouthExtend2.getGreenFlashStatus()) {
				lightstatus = 5;
			} else {
			}
			if (rtn.SouthExtend2.getYellowFlashStatus()) {
				lightstatus = 4;
			} else if (rtn.SouthExtend2.getYellowStatus()) {
				lightstatus = 2;
			} else {
			}
			if (rtn.SouthExtend2.getRedFlashStatus()) {
				lightstatus = 7;
			} else if (rtn.SouthExtend2.getRedStatus()) {
				lightstatus = 1;
			} else {
			}
			statusArray[23] = lightstatus.toString();

			Map m25 = new HashMap();
			lightstatus = 6;
			if (rtn.WesternStraight.getGreenStatus()) {
				lightstatus = 3;
			} else if (rtn.WesternStraight.getGreenFlashStatus()) {
				lightstatus = 5;
			} else {
			}
			if (rtn.WesternStraight.getYellowFlashStatus()) {
				lightstatus = 4;
			} else if (rtn.WesternStraight.getYellowStatus()) {
				lightstatus = 2;
			} else {
			}
			if (rtn.WesternStraight.getRedFlashStatus()) {
				lightstatus = 7;
			} else if (rtn.WesternStraight.getRedStatus()) {
				lightstatus = 1;
			} else {
			}
			statusArray[24] = lightstatus.toString();

			Map m26 = new HashMap();
			lightstatus = 6;
			if (rtn.WesternTurnLeft.getGreenStatus()) {
				lightstatus = 3;
			} else if (rtn.WesternTurnLeft.getGreenFlashStatus()) {
				lightstatus = 5;
			} else {
			}
			if (rtn.WesternTurnLeft.getYellowFlashStatus()) {
				lightstatus = 4;
			} else if (rtn.WesternTurnLeft.getYellowStatus()) {
				lightstatus = 2;
			} else {
			}
			if (rtn.WesternTurnLeft.getRedFlashStatus()) {
				lightstatus = 7;
			} else if (rtn.WesternTurnLeft.getRedStatus()) {
				lightstatus = 1;
			} else {
			}
			statusArray[25] = lightstatus.toString();

			Map m27 = new HashMap();
			lightstatus = 6;
			if (rtn.WesternTurnRight.getGreenStatus()) {
				lightstatus = 3;
			} else if (rtn.WesternTurnRight.getGreenFlashStatus()) {
				lightstatus = 5;
			} else {
			}
			if (rtn.WesternTurnRight.getYellowFlashStatus()) {
				lightstatus = 4;
			} else if (rtn.WesternTurnRight.getYellowStatus()) {
				lightstatus = 2;
			} else {
			}
			if (rtn.WesternTurnRight.getRedFlashStatus()) {
				lightstatus = 7;
			} else if (rtn.WesternTurnRight.getRedStatus()) {
				lightstatus = 1;
			} else {
			}
			statusArray[26] = lightstatus.toString();

			Map m28 = new HashMap();
			lightstatus = 6;
			if (rtn.WesternSidewalk.getGreenStatus()) {
				lightstatus = 3;
			} else if (rtn.WesternSidewalk.getGreenFlashStatus()) {
				lightstatus = 5;
			} else {
			}
			if (rtn.WesternSidewalk.getYellowFlashStatus()) {
				lightstatus = 4;
			} else if (rtn.WesternSidewalk.getYellowStatus()) {
				lightstatus = 2;
			} else {
			}
			if (rtn.WesternSidewalk.getRedFlashStatus()) {
				lightstatus = 7;
			} else if (rtn.WesternSidewalk.getRedStatus()) {
				lightstatus = 1;
			} else {
			}
			statusArray[27] = lightstatus.toString();

			Map m29 = new HashMap();
			lightstatus = 6;
			if (rtn.WesternNonMotorized.getGreenStatus()) {
				lightstatus = 3;
			} else if (rtn.WesternNonMotorized.getGreenFlashStatus()) {
				lightstatus = 5;
			} else {
			}
			if (rtn.WesternNonMotorized.getYellowFlashStatus()) {
				lightstatus = 4;
			} else if (rtn.WesternNonMotorized.getYellowStatus()) {
				lightstatus = 2;
			} else {
			}
			if (rtn.WesternNonMotorized.getRedFlashStatus()) {
				lightstatus = 7;
			} else if (rtn.WesternNonMotorized.getRedStatus()) {
				lightstatus = 1;
			} else {
			}
			statusArray[28] = lightstatus.toString();

			Map m30 = new HashMap();
			lightstatus = 6;
			if (rtn.WesternTurnRound.getGreenStatus()) {
				lightstatus = 3;
			} else if (rtn.WesternTurnRound.getGreenFlashStatus()) {
				lightstatus = 5;
			} else {
			}
			if (rtn.WesternTurnRound.getYellowFlashStatus()) {
				lightstatus = 4;
			} else if (rtn.WesternTurnRound.getYellowStatus()) {
				lightstatus = 2;
			} else {
			}
			if (rtn.WesternTurnRound.getRedFlashStatus()) {
				lightstatus = 7;
			} else if (rtn.WesternTurnRound.getRedStatus()) {
				lightstatus = 1;
			} else {
			}
			statusArray[29] = lightstatus.toString();

			Map m31 = new HashMap();
			lightstatus = 6;
			if (rtn.WesternExtend1.getGreenStatus()) {
				lightstatus = 3;
			} else if (rtn.WesternExtend1.getGreenFlashStatus()) {
				lightstatus = 5;
			} else {
			}
			if (rtn.WesternExtend1.getYellowFlashStatus()) {
				lightstatus = 4;
			} else if (rtn.WesternExtend1.getYellowStatus()) {
				lightstatus = 2;
			} else {
			}
			if (rtn.WesternExtend1.getRedFlashStatus()) {
				lightstatus = 7;
			} else if (rtn.WesternExtend1.getRedStatus()) {
				lightstatus = 1;
			} else {
			}
			statusArray[30] = lightstatus.toString();

			Map m32 = new HashMap();
			lightstatus = 6;
			if (rtn.WesternExtend2.getGreenStatus()) {
				lightstatus = 3;
			} else if (rtn.WesternExtend2.getGreenFlashStatus()) {
				lightstatus = 5;
			} else {
			}
			if (rtn.WesternExtend2.getYellowFlashStatus()) {
				lightstatus = 4;
			} else if (rtn.WesternExtend2.getYellowStatus()) {
				lightstatus = 2;
			} else {
			}
			if (rtn.WesternExtend2.getRedFlashStatus()) {
				lightstatus = 7;
			} else if (rtn.WesternExtend2.getRedStatus()) {
				lightstatus = 1;
			} else {
			}
			statusArray[31] = lightstatus.toString();
			SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
			statusArray[32] = formatter.format(rtn.lastSignalTime);
		}

		SingleStatusModel model = new SingleStatusModel(ip.toString(), statusArray);
		model.setGuardCarInfo(rtn.guardCarId, rtn.guardCarLongtitude, rtn.guardCarLantitude, rtn.guardCarSpeed,
				rtn.guardCarAngle);
		model.setControlType(rtn.controlType);
		model.setCountDown(rtn.countdown, rtn.countdowncolor); // 需要确定是否还有其它地方设置倒计时
		model.setDayplanCur(rtn.dayplanCur);
		model.setDayplanItemCur(rtn.dayplanItemCur);
		model.setModeCur(rtn.modeCur);
		model.setModeItemCur(rtn.modeItemCur);
		model.setPhaseCur(rtn.phaseCur);
		model.setSchemeCur(rtn.schemeCur);
		model.setSignalTimeDiffCur(rtn.difftimeWithServer);
		model.setTotalDayplansCur(rtn.totalDayplansCur);
		model.setTotalPhasesCur(rtn.totalPhasesCur);
		// SetAnnuniatorStatus();
		AddSingleStatusModel(model);
		// ServletActionContext.getRequest().setAttribute(ip.toString(),statusArray[0]);
	}

	///////////////////////////////////////////////////////////////////////////////////////////
	private static List<annuniator_id> annuniatorStatusList = new ArrayList<annuniator_id>();

//	public static void SetAnnuniatorStatus(int id, String ip) {
//		
//	}
	
	public static void SetAnnuniatorStatus(int id, String ip) {
		if(id==0) return;	// 不允许id为0
		Date timecur = new Date();
		annuniator_id annuid = new annuniator_id();
		annuid.setId(id);
		annuid.setIp(ip);
		annuid.online.setOnline(true);
		annuid.setRcvTime(timecur);
		AddAnnuniatorStatusModel(annuid);
	}

	public static void SetAnnuniatorStatusRemote(int id, String ip, String remip) {
		if(id==0) return;	// 不允许id为0
		Date timecur = new Date();
		annuniator_id annuid = new annuniator_id();
		annuid.setId(id);
		annuid.setIp(ip);
		annuid.online.setOnline(true);
		annuid.setRemoteIp(remip);
		annuid.setRcvTime(timecur);
		AddAnnuniatorStatusModel(annuid);
	}

	public static void SetAnnuniatorTrouble(int id, String ip, int troubleid, String troubleinfo) {
		if(id==0) return;	// 不允许id为0
		Date timecur = new Date();
		annuniator_id annuid = new annuniator_id();
		annuid.setId(id);
		annuid.setIp(ip);
		// annuid.online.setOnline(true);
		annuid.setRcvTime(timecur);
		annuid.trouble.setTroubleId(troubleid);
		annuid.trouble.setTroubleInfo(troubleinfo);
		AddAnnuniatorStatusModel(annuid);
	}

	public static void setAnnuniatorRemoteIp(String ip, String remoteip) {
		Date timecur = new Date();
		//System.out.println("AnnuniatorListSize = " + annuniatorStatusList.size());
		String validip="";
		if(ip.equals("")==false)validip = ip;
		else validip = remoteip;
		for (int i = 0; i < annuniatorStatusList.size(); i++) {
			if (annuniatorStatusList.get(i).getIp().trim().equals(validip.trim())) {
				//System.out.println("No 4G mode set!!");
				annuniatorStatusList.get(i).setRemoteIp(remoteip);
				break;
			}else if(annuniatorStatusList.get(i).getIp4G().trim().equals(validip.trim())) {
				if(annuniatorStatusList.get(i).getIp4G().equals("")) continue;
				//System.out.println("4G mode set!!");
				annuniatorStatusList.get(i).setRemoteIp(remoteip);
				break;
			}
		}
	}

	public static void setStatus_3_4U(int sigid,int status) {//zx--20210227 添加函数
		for (int i = 0; i < annuniatorStatusList.size(); i++) {
			if (annuniatorStatusList.get(i).getId() == sigid) {
				annuniatorStatusList.get(i).setStatus_3_4U(status);
				break;
			}
		}
	}
	
	private static void AddAnnuniatorStatusModel(annuniator_id model) {
		Date timecur = new Date();

		for (int i = 0; i < annuniatorStatusList.size(); i++) {
			if (annuniatorStatusList.get(i).getIp().trim().equals(model.getIp().trim())) {
				// System.out.println("******Add Status----"+ model.getTroubleStringCommon());
				annuniatorStatusList.get(i).setRcvTime(timecur);//zx--
				annuniatorStatusList.get(i).online.setOnline(true);//zx--
				annuniatorStatusList.get(i).trouble.setTroubleId(model.getId());
				annuniatorStatusList.get(i).setRemoteIp(model.getRemoteIp());
				annuniatorStatusList.get(i).trouble.setTroubleInfoWithTime(model.getTroubleStringCommon());
				return;
			}else if (annuniatorStatusList.get(i).getIp4G().trim().equals(model.getIp().trim())) {
				if(annuniatorStatusList.get(i).getIp4G().equals(""))continue;
				// System.out.println("******Add Status----"+ model.getTroubleStringCommon());
				annuniatorStatusList.get(i).setRcvTime(timecur);//zx--
				annuniatorStatusList.get(i).online.setOnline(true);//zx--
				annuniatorStatusList.get(i).trouble.setTroubleId(model.getId());
				annuniatorStatusList.get(i).setRemoteIp(model.getRemoteIp());
				annuniatorStatusList.get(i).trouble.setTroubleInfoWithTime(model.getTroubleStringCommon());
				return;
			}
			
		}
		// System.out.println("Add----"+ model.getIp().trim());
		annuniatorStatusList.add(model);
	}
	
	public static List<annuniator_id> offLineAnnuniators = new ArrayList();
	public static List<annuniator_id> onLineAnnuniators = new ArrayList();
	public static List<annuniator_id> offLineAnnuniators_4G = new ArrayList();//zx--20210227 添加变量
	public static List<annuniator_id> onLineAnnuniators_4G = new ArrayList();//zx--20210227 修改变量  
	
	public static void WriteRunLog(String content) {
		Date now = new Date();
		SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

		BufferedWriter out = null;
		/*try {
			out = new BufferedWriter(new OutputStreamWriter(new FileOutputStream("d:/zx.txt", true)));
			out.write(df.format(now) + "    " + content + "\r\n");
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				out.close();
			} catch (IOException e) {
				e.printStackTrace();
			}
		}*/
	}
	
	public static void Get3_4_5UAnnuniatorStatus() throws Exception  {//zx--20210227 修改函数  
		//System.out.println("XXXXXXXXXXXXXXXXXXXXX#######************  Get3_4_5UAnnuniatorStatus");
		offLineAnnuniators.clear();
		onLineAnnuniators.clear();
		offLineAnnuniators_4G.clear();
		onLineAnnuniators_4G.clear();
		for (int i = 0; i < annuniatorStatusList.size(); i++) {
			annuniator_id annuid = annuniatorStatusList.get(i);
			int offline_event = annuid.getOfflineStatusEvent();
			if (offline_event == EventTrigger.TRIGGERSTATUS_CHANGE2OFF) {
				offLineAnnuniators.add(annuid);
				System.out.println("单个离线  ip="+annuid.getIp());
				//setOfflineEvent(annuid.getIp());
			} else if (offline_event == EventTrigger.TRIGGERSTATUS_CHANGE2ON) {
				onLineAnnuniators.add(annuid);
			}
			
			int offline_event_4G = annuid.getOfflineStatusEvent_4G();
			if (offline_event_4G == EventTrigger.TRIGGERSTATUS_CHANGE2OFF) {
				//setOfflineEvent_4G(annuid.getIp());
				offLineAnnuniators_4G.add(annuid);
				System.out.println("4G单个离线  ip="+annuid.getIp());
			} else if (offline_event_4G == EventTrigger.TRIGGERSTATUS_CHANGE2ON) {
				onLineAnnuniators_4G.add(annuid);
			}
		}
//		if((offLineAnnuniators.size()+offLineAnnuniators_4G.size()) >= 5){//超过5个离线，认为是大面积离线
//			List<String> offLineIps = new ArrayList();
//			offLineIps.clear();
//			for (int i = 0; i < offLineAnnuniators.size(); i++) {
//				annuniator_id annuid = offLineAnnuniators.get(i);
//				offLineIps.add(annuid.getIp());
//				//WriteRunLog("大面积离线  ip="+annuid.getIp());
//			}
//			setOfflineEvents(offLineIps);
//		}
//		else 
		{//离线
			for (int i = 0; i < offLineAnnuniators.size(); i++) {//光纤离线
				annuniator_id annuid = offLineAnnuniators.get(i);
				//WriteRunLog("单个离线  ip="+annuid.getIp());
				setOfflineEvent(annuid.getIp());
				//写入数据库
				Date eventtime = new Date();
				EventBuffer e = new EventBuffer(FindbyIP(annuid.getIp()), (int)(long) (eventtime.getTime()/1000 + 8*60*60), 909, 0);
				if (bufferlist.indexOf(e) < 0) {
					bufferlist.add(e);
					try {
						//WriteRunLog("单个离线  ip="+annuid.getIp()+" 信息入库");
						_CommonService.getCommonDAO().UpdateSignalEvent(e.getSigid(), String.valueOf(e.getNo()),
								String.valueOf(e.getNo()), Integer.valueOf((int)(long) (eventtime.getTime()/1000 + 8*60*60)), "",
								Integer.valueOf(0), String.valueOf(e.getChildno()), "光纤离线");

					} catch (Exception e1) {
					}
					if (bufferlist.size() == 2) {
						bufferlist.remove(bufferlist.size() - 1);
					}
				}
			}
			
			for (int i = 0; i < offLineAnnuniators_4G.size(); i++) {//4G离线
				annuniator_id annuid = offLineAnnuniators_4G.get(i);
				//WriteRunLog("单个离线  ip="+annuid.getIp());
				setOfflineEvent_4G(annuid.getIp());
				//写入数据库
				Date eventtime = new Date();
				EventBuffer e = new EventBuffer(FindbyIP(annuid.getIp()), (int)(long) (eventtime.getTime()/1000 + 8*60*60), 909, 0);
				if (bufferlist.indexOf(e) < 0) {
					bufferlist.add(e);
					try {
						//WriteRunLog("单个离线  ip="+annuid.getIp()+" 信息入库");
						_CommonService.getCommonDAO().UpdateSignalEvent(e.getSigid(), String.valueOf(e.getNo()),
								String.valueOf(e.getNo()), Integer.valueOf((int)(long) (eventtime.getTime()/1000 + 8*60*60)), "",
								Integer.valueOf(0), String.valueOf(e.getChildno()), "4G离线");

					} catch (Exception e1) {
					}
					if (bufferlist.size() == 2) {
						bufferlist.remove(bufferlist.size() - 1);
					}
				}
			}
		}
		
		if(onLineAnnuniators.size() >= 0){//光纤上线
			for (int i = 0; i < onLineAnnuniators.size(); i++) {
				annuniator_id annuid = onLineAnnuniators.get(i);
				//setOnlineEvent(annuid.getIp());//上线通知    //去掉这行注释，则给手机发上线短信 zx--
				//WriteRunLog("上线  ip="+annuid.getIp());
				Date eventtime = new Date();
				EventBuffer e = new EventBuffer(FindbyIP(annuid.getIp()), (int)(long) (eventtime.getTime()/1000 + 8*60*60), 909, 0);
				if (bufferlist.indexOf(e) < 0) {
					bufferlist.add(e);
					try {
						WriteRunLog("上线  ip="+annuid.getIp()+" 信息入库");
						_CommonService.getCommonDAO().UpdateSignalEvent(e.getSigid(), String.valueOf(e.getNo()),
								String.valueOf(e.getNo()), Integer.valueOf(0), "",
								Integer.valueOf((int)(long) (eventtime.getTime()/1000 + 8*60*60)), String.valueOf(e.getChildno()), "光纤上线");

					} catch (Exception e1) {
					}
					if (bufferlist.size() == 2) {
						bufferlist.remove(bufferlist.size() - 1);
					}
				}
			}
		}
		
		if(onLineAnnuniators_4G.size() >= 0){//4G上线
			for (int i = 0; i < onLineAnnuniators_4G.size(); i++) {
				annuniator_id annuid = onLineAnnuniators_4G.get(i);
				//setOnlineEvent_4G(annuid.getIp());//上线通知    //去掉这行注释，则给手机发上线短信 zx--
				//WriteRunLog("上线  ip="+annuid.getIp());
				Date eventtime = new Date();
				EventBuffer e = new EventBuffer(FindbyIP(annuid.getIp()), (int)(long) (eventtime.getTime()/1000 + 8*60*60), 909, 0);
				if (bufferlist.indexOf(e) < 0) {
					bufferlist.add(e);
					try {
						//WriteRunLog("上线  ip="+annuid.getIp()+" 信息入库");
						_CommonService.getCommonDAO().UpdateSignalEvent(e.getSigid(), String.valueOf(e.getNo()),
								String.valueOf(e.getNo()), Integer.valueOf(0), "",
								Integer.valueOf((int)(long) (eventtime.getTime()/1000 + 8*60*60)), String.valueOf(e.getChildno()), "4G上线");

					} catch (Exception e1) {
					}
					if (bufferlist.size() == 2) {
						bufferlist.remove(bufferlist.size() - 1);
					}
				}
			}
		}
	}

	public static boolean GetAnnuniatorStatus(String ip) throws Exception {
		Date curtime = new Date();
		for (int i = 0; i < annuniatorStatusList.size(); i++) {
			if (annuniatorStatusList.get(i).getIp().trim().equals(ip.trim())) {
				// System.out.println("GetStatus-- "+ip.trim());
				return annuniatorStatusList.get(i).getStatus(curtime);
			}
		}
		return false;
	}

	public static annuniator_id GetAnnuniatorInfoByIP(String ip) {
		for (int i = 0; i < annuniatorStatusList.size(); i++) {
			if (annuniatorStatusList.get(i).getIp().trim().equals(ip.trim())) {
				return annuniatorStatusList.get(i);
			}
		}
		return null;
	}

	public static String GetAnnuniatorRemoteIP(String ip) {
		for (int i = 0; i < annuniatorStatusList.size(); i++) {
			if (annuniatorStatusList.get(i).getIp().trim().equals(ip.trim())) {
				if (annuniatorStatusList.get(i).getRemoteIp() == null) {
					break;
				}
				return annuniatorStatusList.get(i).getRemoteIp();
			}
		}
		return "";
	}

	public static String GetAnnuniatorTrouble(String ip) {
		for (int i = 0; i < annuniatorStatusList.size(); i++) {
			if (annuniatorStatusList.get(i).getIp().trim().equals(ip.trim())) {
				return "tr;" + annuniatorStatusList.get(i).getTroubleString();
			}
		}
		return "tr;null;";
	}

	////////////////////////////////////////////////////////////////////////////////////////////
	public void setServletRequest(HttpServletRequest arg0) {
		this.request = arg0;

	}

	private static List<SingleStatusModel> StatusList = new ArrayList<SingleStatusModel>();

	private static void AddSingleStatusModel(SingleStatusModel model) {
		System.out.println("AddSingleStatusModel StatusList length is "+StatusList.size());
		//if(StatusList.size() > 144) return;
		for (int i = 0; i < StatusList.size(); i++) {
			if (StatusList.get(i).getIp().trim().equals(model.getIp().trim())) {
				StatusList.get(i).setStatus(model.getStatus());
				StatusList.get(i).setControlType(model.getControlType());
				StatusList.get(i).setGuardCarInfo(model.getGuardCardId(), model.getGuardCarLongtitude(),
						model.getGuardCarLatitude(), model.getGuardCarSpeed(), model.getGuardCarAngle());
				 StatusList.get(i).setCountDown(model.getCountDown(),
				 model.getCountDownColor());
				StatusList.get(i).setDayplanCur(model.getDayplanCur());
				StatusList.get(i).setDayplanItemCur(model.getDayplanItemCur());
				StatusList.get(i).setModeCur(model.getModeCur());
				StatusList.get(i).setModeItemCur(model.getModeItemCur());
				StatusList.get(i).setPhaseCur(model.getPhaseCur());
				StatusList.get(i).setSchemeCur(model.getSchemeCur());
				StatusList.get(i).setSignalTimeDiffCur(model.getSignalTimeDiffCur());
				StatusList.get(i).setTotalDayplansCur(model.getTotalDayplansCur());
				StatusList.get(i).setTotalPhasesCur(model.getTotalPhasesCur());
				return;
			}
		}
		StatusList.add(model);
	}

	// private static void AddSingleStatusModelExtDev(SingleStatusModel model)
	// {
	// for ( int i = 0; i < StatusList.size(); i++ )
	// {
	// if(StatusList.get(i).getIp().trim().equals(model.getIp().trim())){
	// StatusList.get(i).setStatus(model.getStatus());
	// StatusList.get(i).setControlType(model.getControlType());
	// StatusList.get(i).setGuardCarInfo(model.getGuardCardId(),
	// model.getGuardCarLongtitude(), model.getGuardCarLatitude(),
	// model.getGuardCarSpeed(), model.getGuardCarAngle());
	// //StatusList.get(i).setCountDown(model.getCountDown(),
	// model.getCountDownColor());
	// StatusList.get(i).setDayplanCur(model.getDayplanCur());
	// StatusList.get(i).setDayplanItemCur(model.getDayplanItemCur());
	// StatusList.get(i).setModeCur(model.getModeCur());
	// StatusList.get(i).setModeItemCur(model.getModeItemCur());
	// StatusList.get(i).setPhaseCur(model.getPhaseCur());
	// StatusList.get(i).setSchemeCur(model.getSchemeCur());
	// StatusList.get(i).setSignalTimeDiffCur(model.getSignalTimeDiffCur());
	// StatusList.get(i).setTotalDayplansCur(model.getTotalDayplansCur());
	// StatusList.get(i).setTotalPhasesCur(model.getTotalPhasesCur());
	// return;
	// }
	// }
	// StatusList.add(model);
	// }
	private static void SetSingleStatusModelCountdown(String ip, int countdown, int color) {
		for (int i = 0; i < StatusList.size(); i++) {
			if (StatusList.get(i).getIp().trim().equals(ip.trim())) {
				StatusList.get(i).setCountDown(countdown, color);
				return;
			}
		}
	}

	public static SingleStatusModel GetSingleStatusModel(String ip) {
		for (int i = 0; i < StatusList.size(); i++) {
			if (StatusList.get(i).getIp().trim().equals(ip.trim())) {
				return StatusList.get(i);
			}
		}
		return null;
	}

	protected static String getStatusStringItem(ArrayList<Map<String, String>> stringitem) throws Exception {
		Map rtnmap = new HashMap();
		rtnmap.put("success", "ok");
		rtnmap.put("total", stringitem.size());
		rtnmap.put("rows", stringitem);
		JSONObject resultObj = new JSONObject(rtnmap);
		return resultObj.toString();
	}

	public static ArrayList<String> GetAllAnnuniatorStatus2() throws Exception {
		ArrayList<String> statusStringList = new ArrayList<String>();
		try {
			int count = 0;
			ArrayList<Map<String, String>> al = new ArrayList();
			for (int i = 0; i < StatusList.size(); i++) {
				SingleStatusModel model = StatusList.get(i);
				annuniator_id annuid = GetAnnuniatorInfoByIP(model.getIp());
				if (annuid == null)
					continue;
				Map m = new HashMap();
				m.put("ip", model.getIp());
				m.put("sigid", annuid.getId());
				// m.put("online", model.getStatus());
				m.put("remoteip", annuid.getRemoteIp() == null ? "" : annuid.getRemoteIp());
				m.put("online", annuid.getStatus(new Date()) ? "1" : "0");
				m.put("is4Gonline", annuid.getStatus4G(new Date()) ? "1" : "0");
				m.put("trouble", annuid.getTroubleString() == null ? "" : annuid.getTroubleString());
				// m.put("guardinfo",model.getGuardRemark()==null?"":model.getGuardRemark());
				m.put("signaltime", model.getSignalTime() == null ? "" : model.getSignalTime());
				m.put("realtimeinfo", model.getRealTimeInfo() == null ? "" : model.getRealTimeInfo());
				m.put("carguardinfo", model.getGuardCarInfo() == null ? "" : model.getGuardCarInfo());
				m.put("coutdowninfo", model.getCountDownInfo() == null ? "" : model.getCountDownInfo());
				// m.put("centercontrolinfo",
				// GetAnnuniatorRemoteIP(iptemp)==null?"":GetAnnuniatorRemoteIP(iptemp));
				// m.put("guardinline",
				// model.getGuardInLineFlag()==null?"":model.getGuardInLineFlag());
				al.add(m);
				count++;
				if (count == 10) {
					statusStringList.add(getStatusStringItem(al));
					count = 0;
					al.clear();
				} else if (i == (StatusList.size() - 1)) {
					statusStringList.add(getStatusStringItem(al));
					count = 0;
					al.clear();
				}
			}
		} catch (Exception e) {
			statusStringList.add("\"success\", \"\"");
		}
		
		return statusStringList;
	}

	public static String GetAllAnnuniatorStatus() throws Exception {
		// CommunicateListenAction.GetAnnuniatorTrouble(ipArr[1]);
		// CommunicateListenAction.GetAnnuniatorRemoteIP(ipArr[1]);
		Map rtnmap = new HashMap();
		try {
			rtnmap.put("success", "ok");
			rtnmap.put("deviceNums", StatusList.size());
			// System.out.println("StatusList size="+StatusList.size());
			ArrayList<Map<String, String>> al = new ArrayList();
			for (int i = 0; i < StatusList.size(); i++) {
				SingleStatusModel model = StatusList.get(i);// System.out.println("model ip:"+model.getIp());
				annuniator_id annuid = GetAnnuniatorInfoByIP(model.getIp());
				if (annuid == null)
					continue;// System.out.println("annuid");
				Map m = new HashMap();
				m.put("ip", model.getIp());
				m.put("sigid", annuid.getId());
				// m.put("online", model.getStatus());
				m.put("remoteip", annuid.getRemoteIp() == null ? "" : annuid.getRemoteIp());
				m.put("online", annuid.getStatus(new Date()) ? "1" : "0");
				m.put("is4Gonline", annuid.getStatus4G(new Date()) ? "1" : "0");
				m.put("trouble", annuid.getTroubleString() == null ? "" : annuid.getTroubleString());
				// m.put("guardinfo",model.getGuardRemark()==null?"":model.getGuardRemark());
				m.put("signaltime", model.getSignalTime() == null ? "" : model.getSignalTime());
				m.put("realtimeinfo", model.getRealTimeInfo() == null ? "" : model.getRealTimeInfo());
				m.put("carguardinfo", model.getGuardCarInfo() == null ? "" : model.getGuardCarInfo());
				m.put("coutdowninfo", model.getCountDownInfo() == null ? "" : model.getCountDownInfo());
				// m.put("centercontrolinfo",
				// GetAnnuniatorRemoteIP(iptemp)==null?"":GetAnnuniatorRemoteIP(iptemp));
				// m.put("guardinline",
				// model.getGuardInLineFlag()==null?"":model.getGuardInLineFlag());
				al.add(m);
			}
			rtnmap.put("total", al.size());
			rtnmap.put("rows", al);
		} catch (Exception e) {
			rtnmap.put("success", "");
			// System.out.println("GetAllAnnuniatorStatus:"+e.toString());
		}
		JSONObject resultObj = new JSONObject(rtnmap);
		return resultObj.toString();
	}

	public static ArrayList<String> GetAllAnnuniatorStatus5U2Std2() throws Exception {
		ArrayList<String> statusStringList = new ArrayList<String>();
		try {
			int count = 0;
			ArrayList<Map<String, String>> al = new ArrayList();
			for (int i = 0; i < StatusList.size(); i++) {
				SingleStatusModel model = StatusList.get(i);// System.out.println("model ip:"+model.getIp());
				annuniator_id annuid = GetAnnuniatorInfoByIP(model.getIp());
				if (annuid == null)
					continue;// System.out.println("annuid");
				if (annuid.getStatus(new Date())) {
					Map m = new HashMap();
					m.put("ip", model.getIp());
					m.put("sigid", annuid.getId());
					// m.put("online", model.getStatus());
					m.put("remoteip", annuid.getRemoteIp() == null ? "" : annuid.getRemoteIp());
					m.put("online", annuid.getStatus(new Date()) ? "1" : "0");
					m.put("is4Gonline", annuid.getStatus4G(new Date()) ? "1" : "0");
					m.put("trouble", annuid.getTroubleStringStd());
					// m.put("guardinfo",model.getGuardRemark()==null?"":model.getGuardRemark());
					m.put("signaltime", model.getSignalTimeStd());
					m.put("realtimeinfo", model.getRealTimeInfoStd());
					m.put("carguardinfo", model.getGuardCarInfoStd());
					m.put("coutdowninfo", model.getCountDownInfoStd());
					// m.put("centercontrolinfo",
					// GetAnnuniatorRemoteIP(iptemp)==null?"":GetAnnuniatorRemoteIP(iptemp));
					// m.put("guardinline",
					// model.getGuardInLineFlag()==null?"":model.getGuardInLineFlag());

					al.add(m);
					count++;
					if (count == 10) {
						statusStringList.add(getStatusStringItem(al));
						count = 0;
						al.clear();
					} else if (i == (StatusList.size() - 1)) {
						statusStringList.add(getStatusStringItem(al));
						count = 0;
						al.clear();
					}
				}
			}
		} catch (Exception e) {
			statusStringList.add("\"success\", \"\"");
		}
		return statusStringList;
	}

	public static String GetAllLatestTroubleStd() throws Exception {
		Map rtnmap = new HashMap();
		try {
			rtnmap.put("success", "ok");
			ArrayList<Map<String, String>> al = new ArrayList();
			for (int i = 0; i < StatusList.size(); i++) {
				SingleStatusModel model = StatusList.get(i);// System.out.println("GetAllLatestTroubleStd 001");
				annuniator_id annuid = GetAnnuniatorInfoByIP(model.getIp());// System.out.println("GetAllLatestTroubleStd
																			// 002");
				if (annuid == null)
					continue;// System.out.println("GetAllLatestTroubleStd 003");
				if (annuid.isNewTrouble()) {
					Map m = new HashMap();
					m.put("ip", model.getIp());// System.out.println("GetAllLatestTroubleStd 004");
					m.put("sigid", annuid.getId());// System.out.println("GetAllLatestTroubleStd 005");
					m.put("crossName", FindCrossNameByIP(model.getIp()));
					m.put("trouble", annuid.getTroubleStringStd());// System.out.println("GetAllLatestTroubleStd 006");
					al.add(m);
				}
			}
			rtnmap.put("totalTroubles", al.size());
			rtnmap.put("totalAll", StatusList.size());
			rtnmap.put("rows", al);
		} catch (Exception e) {
			System.out.println("***##GetAllLatestTroubleStd " + e.toString());
		}
		JSONObject resultObj = new JSONObject(rtnmap);
		// System.out.println(resultObj.toString());
		return resultObj.toString();
	}
	
	public static void setOfflineEvents(List<String> ips) throws Exception { //zx--20210219  添加函数
		/*String crossNames4currentFault = "";
		for (int i = 0; i < ips.size(); i++) {
			String ip = ips.get(i);
			if (FindbyIP(ip) != 0) {
				crossNames4currentFault += crossName4currentFault+"；";
				//crossNames4currentFault += "\r";
				if(ips.size()>5 && i==4) {
					crossNames4currentFault += "......";
					break;
				}
			}
		}
		String EventTrigger = "[一级预警]多个信号机离线（数量："+ips.size()+"）";
		smsMessageBuffer.setSmsMessage(EventTrigger, crossNames4currentFault);*/
		String EventTrigger = "[一级预警]多个信号机离线";
		smsMessageBuffer.setSmsMessage(EventTrigger, "");
	}

	public static void setOfflineEvent(String ip) throws Exception {//zx--  20210227  修改函数
		if (FindbyIP(ip) != 0) {
			String EventTrigger = "[一级预警]信号机光纤离线";
			//smsMessageBuffer.setSmsMessage(EventTrigger, crossName4currentFault);
			smsMessageBuffer.setSmsOfflineMessage(EventTrigger, crossName4currentFault);
		}
	}
	
	public static void setOfflineEvent_4G(String ip) throws Exception {//zx--  20210227 添加函数
		if (FindbyIP(ip) != 0) {
			String EventTrigger = "[一级预警]信号机4G离线";
			//smsMessageBuffer.setSmsMessage(EventTrigger, crossName4currentFault);
			smsMessageBuffer.setSmsOfflineMessage(EventTrigger, crossName4currentFault);
		}
	}

	public static void setOnlineEvent(String ip) throws Exception {//zx--  20210227 修改函数
		if (FindbyIP(ip) != 0) {
			String EventTrigger = "[状态报告]信号机光纤上线";
			smsMessageBuffer.setSmsMessage(EventTrigger, crossName4currentFault);
		}
	}
	
	public static void setOnlineEvent_4G(String ip) throws Exception {//zx--  20210227 添加函数
		if (FindbyIP(ip) != 0) {
			String EventTrigger = "[状态报告]信号机4G上线";
			smsMessageBuffer.setSmsMessage(EventTrigger, crossName4currentFault);
		}
	}

	public static String GetAllAnnuniatorStatus5U2Std() throws Exception {
		Map rtnmap = new HashMap();
		try {
			rtnmap.put("success", "ok");
			// rtnmap.put("guardcarsw", "0");
			// System.out.println("StatusList size="+StatusList.size());
			ArrayList<Map<String, Object>> al = new ArrayList();
			// int count=0;
			for (int i = 0; i < StatusList.size(); i++) {
				SingleStatusModel model = StatusList.get(i);
				annuniator_id annuid = GetAnnuniatorInfoByIP(model.getIp());

				if (annuid == null)
					continue;
				boolean status4G = annuid.getStatus4G(new Date());
				boolean status = annuid.getStatus(new Date());
				int online = 1;
				if(status4G == false && status == false) online = 0;
				// if(annuid.getStatus(new Date()) || annuid.getStatus4G(new Date())){
				// crossName4currentFault= signallist.get(i).getBasCross().getName();
				Map m = new HashMap();
				m.put("ip", model.getIp());
				m.put("sigid", annuid.getId());
				// m.put("online", model.getStatus());
				m.put("remoteip", annuid.getRemoteIp() == null ? "" : annuid.getRemoteIp());
				m.put("online", status ? "1" : "0");
				m.put("is4Gonline", status4G ? "1" : "0");
				m.put("trouble", annuid.getTroubleStringStd());	// 注意这里返回为map
				// m.put("guardinfo",model.getGuardRemark()==null?"":model.getGuardRemark());
				if(online == 0) {
					m.put("signaltime", "-");
					m.put("realtimeinfo", "");
					m.put("carguardinfo", "");
					m.put("coutdowninfo", "");
				} else {
					m.put("signaltime", model.getSignalTimeStd());
					m.put("realtimeinfo", model.getRealTimeInfoStd());
					m.put("carguardinfo", model.getGuardCarInfoStd());
					m.put("coutdowninfo", model.getCountDownInfoStd());
				}
				// m.put("centercontrolinfo",
				// GetAnnuniatorRemoteIP(iptemp)==null?"":GetAnnuniatorRemoteIP(iptemp));
				// m.put("guardinline",
				// model.getGuardInLineFlag()==null?"":model.getGuardInLineFlag());
				al.add(m);
				// }//if(count>10)break;
				/*int offline_event = annuid.getOfflineStatusEvent();//zx--20210220  注释掉
				if (offline_event == EventTrigger.TRIGGERSTATUS_CHANGE2OFF) {
					 //setOfflineEvent(model.getIp());  //zx--20210219  注释掉
				} else if (offline_event == EventTrigger.TRIGGERSTATUS_CHANGE2ON) {
					 //setOnlineEvent(model.getIp());   //zx--20210219  注释掉
				}*/
			}
			rtnmap.put("total", al.size());
			rtnmap.put("rows", al);
		} catch (Exception e) {
			rtnmap.put("success", "");
		}
		JSONObject resultObj = new JSONObject(rtnmap);
		// System.out.println(resultObj.toString());
		return resultObj.toString();
	}

	private static List<ownSignal> coreList = new ArrayList<ownSignal>();

	public static void InitAllSignal() throws Exception {
		ownSignal ret = CreateSignal();
		coreList.add(ret);
	}

	// Get ownSignal
	public static ownSignal getCore(String IPAddress, int Port) throws Exception {
		for (int i = 0; i < coreList.size(); i++) {
			if ((coreList.get(i).getIP().equals(IPAddress.trim())) && (coreList.get(i).getPort() == Port)) {
				return coreList.get(i);
			}
		}
		ownSignal ret = CreateSignal();
		coreList.add(ret);

		return ret;
	}

	// Remove ownSignal
	public static void RemoveCore(String IPAddress, int Port) {
		for (int i = 0; i < coreList.size(); i++) {
			if ((coreList.get(i).getIP().trim().equals(IPAddress.trim())) && (coreList.get(i).getPort() == Port)) {
				coreList.remove(i);
			}
		}
	}

	public static int SetDataPacket(String ipAddress, byte[] packet, int type) throws Exception {
		switch (type) {
		case 0x06:
//			 if ( ipAddress.equals("192.168.3.100") || ipAddress.equals("192.168.3.101") )
//			 {
//				 System.out.print( "SetDataPacket: { " );
//				 for ( int i = 0 ; i < packet.length; i++ )
//				 {
//				 String dhs = "00" + Integer.toHexString(((int)packet[i] & 0xFF));
//				 System.out.print( dhs.substring(dhs.length() - 2, dhs.length()).toUpperCase()
//				 + " ");
//				 }
//				 System.out.println(" } ");
//			 }
			ownOutputStatusEntry outputStatus = new ownOutputStatusEntry(packet);

			//savePhaseSession(ipAddress, outputStatus);
			StatusSetAllDevices.setPhaseSessionCurrently(ipAddress, outputStatus);
			break;
		case 0x31:
			// System.out.println("*****************************0x31 for "+ipAddress);
			int countdown = (int) (packet[3] & 0xff);
			int color = (int) (packet[2] & 0xff);
			//SetSingleStatusModelCountdown(ipAddress, countdown, color);
			break;
		case 0x12:
			// ownFaultInfoUploadEntry faultStatus = new ownFaultInfoUploadEntry( packet );
			// savefault(ipAddress,faultStatus);
			// break;
		case 0x15:
			ownFaultInfoUploadEntry faultStatus2 = new ownFaultInfoUploadEntry(packet);
			savefault2(ipAddress, faultStatus2);
			break;
		case 0x13:
			// {
			// System.out.print( "SetDataPacket: { " );
			// for ( int i = 0 ; i < packet.length; i++ )
			// {
			// String dhs = "00" + Integer.toHexString(((int)packet[i] & 0xFF));
			// System.out.print( dhs.substring(dhs.length() - 2, dhs.length()).toUpperCase()
			// + " ");
			// }
			// System.out.println(" } ");
			// }
			ownDetectionDataUploadEntry detectStatus = new ownDetectionDataUploadEntry(packet);
			saveDetectionData(ipAddress, (ownDetectionDataUploadEntry) detectStatus);
			break;
		case 0x14:
			ownQueueLengthUploadEntry queueStatus = new ownQueueLengthUploadEntry(packet);
			savequeueLength(ipAddress, queueStatus);
			break;
		case 0x47:	// 自动上传手持遥控信息
			ownHandControlInfo handControlInfo = new ownHandControlInfo(packet);
			CommunicateListenAction.saveRemoteControlInfo(ipAddress, handControlInfo);
			break;
		default:
			break;
		}
		return 1;
	}

	private static ownSignal CreateSignal() throws Exception {
		return new ownSignal(iip, 1111, core) {
			@Override
			public void OnReceiveNewPacket(ownCommandEntry entry) {
				// System.out.println("This message on main process ");
				// try {
				// switch ( ( ((ownCommandEntry)entry).getDevBuffer()[1] & 0xFF ) )
				// {
				// case 0x06: {
				// outputStatus = ((ownOutputStatusEntry)entry);
				// savePhaseSession(ipAddress,outputStatus);
				// //System.out.println("i excute once ");
				// break;
				// }
				// case 0x12: {
				// savefault(ipAddress,(ownFaultInfoUploadEntry)entry);
				// //System.out.println("This message on savefault process ");
				// break;
				// }
				// case 0x13: {
				// saveDetectionData(ipAddress,(ownDetectionDataUploadEntry)entry);
				// //System.out.println("This message on saveDetectionData process ");
				// break;
				// }
				// case 0x14: {
				// savequeueLength(ipAddress,(ownQueueLengthUploadEntry)entry);
				// //System.out.println("This message on savequeueLength process ");
				// break;
				// }
				// default: break;
				// }
				// } catch (Exception ex) {
				// System.out.println(ex.toString());
				// core.Close();
				// }

			}
		};
	}
}