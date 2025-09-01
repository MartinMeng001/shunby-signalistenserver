package com.smp2.statusUnit.statusExtension;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.smp.sysSet.action.AlphaAlarmPhoneNumberAction;
import com.smp.sysSet.action.LightGroupsAction;
import com.smp.sysSet.domain.Signallights;
import com.smp2.annuniatorService.toolsZX.AnnuniatorServerDataProcessThreadPool;
import com.smp2.statusUnit.statusExtension.KernelStatus.GuardRunningMode;
import com.smp2.statusUnit.statusExtension.KernelStatus.NormalRunningMode;
import com.smp2.statusUnit.statusExtension.KernelStatus.TroubleRunningMode;
import com.smp2.statusUnit.statusExtension.KernelStatus.NormalMode.PhaseItem;

import Annuniator.SchemeSource.SchemeDataMgr;
import Annuniator.StandardModeA.SchemeManager;
import MartinClassLibrary.GB2017.hlYY.SignalStatusParser;
import MartinClassLibrary.GB2017.hlYY.SignalStatusParser.PhaseStatus;
import communicate.CommunicateListenAction;
import communicate.ownCommand.ownOutputStatusEntry;

public class AnnuniatorKernelInfo {
// Scheme Info, Schedule Info, Day plan Info
// Current Running Status, CountDown, mode, Time
// Guard Info
	private static final Logger logger = LoggerFactory.getLogger(AnnuniatorKernelInfo.class);
	final private int NORTH = 1;
	final private int EAST = 2;
	final private int SOUTH = 3;
	final private int WEST = 4;
	private int onlineStatus=0;	// 大于0是在线状态（正常运行1，故障2，管控3），小于0是离线状态，等于0，未知状态, 状态优先级 管控>故障>正常运行
	private int guardFromSignal = 0;	// 管控状态来源于信号机实时状态
	//private int stepPhase=0;	// 指定阶段控制时，控制的相位
	//private int mode4G=0;			// 1 开启，0 关闭
	public NormalRunningMode normalRunningMode = new NormalRunningMode();
	private GuardRunningMode guardRunningMode = new GuardRunningMode();
	private TroubleRunningMode troubleRunningMode = new TroubleRunningMode();
	
	public JSONObject info2JSONObject() {
		JSONObject jsondata = new JSONObject();
		jsondata.put("currentRunning", getCurrentRunningMode());
		if(this.onlineStatus==0) {		
			jsondata.put("normalMode", normalRunningMode.info2JSONObjectDef());
			jsondata.put("guardMode", guardRunningMode.info2JSONObjectDef());
			jsondata.put("troubleMode", troubleRunningMode.info2JSONObjectDef());
		}else {
			jsondata.put("normalMode", normalRunningMode.info2JSONObject());
			jsondata.put("guardMode", guardRunningMode.info2JSONObject());
			jsondata.put("troubleMode", troubleRunningMode.info2JSONObject());
		}
		return jsondata;
	}
	public int checkGuardStatus(int guarddir) {
		if(onlineStatus==3) {
			if(guarddir==guardRunningMode.getPlatformGuard()) return 1;
			else return -1;
		}
		return 0;
	}
	public String getCurrentRunningMode() {
		String ret="offline";
		if(onlineStatus==3) ret="guard";
		else if(onlineStatus==2) ret="trouble";
		else if(onlineStatus==1) {
			boolean updatingOvertime = normalRunningMode.checkOvertime();
			if(updatingOvertime==true) onlineStatus=0;
			else ret="normal";
		}
		return ret;
	}
	public String getPlatformGuardInfoSMS() {
		return guardRunningMode.getPlatformGuardInfoSMS();
	}
	public void setPlatformGuardInfo(int guarddirection, boolean isquitted) {
		if(isquitted)onlineStatus=1; else onlineStatus=3;
		guardRunningMode.setPlatformGuard(guarddirection, isquitted);
	}
	public void setPlatformGuardInfo(int guarddirection, int stepPhase, boolean isquitted) {
		if(isquitted)onlineStatus=1; else onlineStatus=3;
		guardRunningMode.setPlatformGuardStepPhase(guarddirection, stepPhase, isquitted);
	}
	public void setPlatformGuardInfo(int guarddirection, boolean isquitted, int period) {
		if(isquitted)onlineStatus=1; else onlineStatus=3;
		guardRunningMode.setPlatformGuard(guarddirection, isquitted, period);
	}
	public void setPlatformGuardInfo(int guarddirection, int stepPhase, boolean isquitted, int period) {
		if(isquitted)onlineStatus=1; else onlineStatus=3;
		guardRunningMode.setPlatformGuardStepPhase(guarddirection, stepPhase, isquitted, period);
	}
	public void setPlatformGuardInfoHK(String guarddirection, boolean isquitted) {
		if(isquitted)onlineStatus=1; else onlineStatus=3;
		guardRunningMode.setPlatformGuardHK(guarddirection, isquitted);
	}
	public int getPlatformGuardInfo() {
		return guardRunningMode.getPlatformGuard();
	}	
	public void setHandControlInfoZXJson(JSONObject jsondata, String signalip) {
		if(jsondata.getIntValue("Action")==1)onlineStatus=3; else onlineStatus=1;
		guardRunningMode.setHandControlGuard(jsondata.getIntValue("Direction_Byte"), jsondata.getIntValue("Action")==1?false:true, jsondata.getIntValue("HandControlId"), jsondata.getIntValue("Organization"));
		logger.debug("[GUARD] from handremote {}:", signalip);
	}
	public void setCommonTroubleRunningModeZXJson(JSONObject jsondata) {
		TroubleRunningMode.TroubleItem item = troubleRunningMode.getNewTroubleItem();
		item.eventTime = jsondata.getString("EventTime");
		item.remarkInfo = jsondata.getString("Remark");
		item.solveTime = jsondata.getString("SolveTime");
		item.troubleChildType = jsondata.getIntValue("ChildType");
		item.troubleType = jsondata.getIntValue("Type");
		item.troubleRepTime = new Date();
		troubleRunningMode.setNewTroubleItem(item);
	}
	public void setCommonTrouble4URunningMode(int childno, String remarkInfo, String troubletime, boolean beFixed) {
		TroubleRunningMode.TroubleItem item = troubleRunningMode.getNewTroubleItem();
		item.eventTime = "";
		item.solveTime = "";
		item.remarkInfo = remarkInfo;
		if(beFixed==false)item.eventTime = troubletime;
		else item.solveTime = troubletime;
		item.troubleChildType = childno;
		item.troubleType = 4;
		item.troubleRepTime = new Date();
		troubleRunningMode.setNewTroubleItem(item);
	}
	public void setCorrectTimeTrouble(String troubletime) {
		TroubleRunningMode.TroubleItem item = troubleRunningMode.getNewTroubleItem();
		item.solveTime = "";
		item.remarkInfo = "连续校时故障";
		item.eventTime = troubletime;
		item.troubleChildType = 10;
		item.troubleType = 8;
		item.troubleRepTime = new Date();
		troubleRunningMode.setNewTroubleItem(item);
	}
	public void setPowerOffTrouble(int childno, String remarkInfo, String troubletime, boolean beFixed) {
		TroubleRunningMode.TroubleItem item = troubleRunningMode.getNewTroubleItem();
		item.eventTime = "";
		item.solveTime = "";
		item.remarkInfo = remarkInfo;
		if(beFixed==false)item.eventTime = troubletime;
		else item.solveTime = troubletime;
		item.troubleChildType = childno;
		item.troubleType = 9;
		item.troubleRepTime = new Date();
		troubleRunningMode.setNewTroubleItem(item);
	}
	public boolean checkOfflineAsPowerOff() {
		return troubleRunningMode.checkOfflineAsPowerOff();
	}
	public void tempAQ_sendSms(int crossid, String crossname) {
		try {
			if(checkOfflineAsPowerOff()==false) return;
			AlphaAlarmPhoneNumberAction phonenumber = new AlphaAlarmPhoneNumberAction();
			String faultType = "4002";//"Power";
			String eventcontent="信号机电源断开";
			List<String> validnumbers = phonenumber.getValidPhoneNumberListByCrossIdAndType(crossid, faultType);
			System.out.println("[TEMPAQ]PowerOff SMS ready "+validnumbers);
			CommunicateListenAction.smsMessageBuffer.setSmsMessage(eventcontent, crossname, validnumbers, 0);				
			if(validnumbers == null) {
				System.out.println("[SMSINVALID]validnumbers == null");
				return;
			}
			if(validnumbers.size()==0) {
				System.out.println("[SMSINVALID]validnumbers.size()==0");
				return;
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	// type: 11, childtype:1 通讯中断
	public void setOfflineTrouble(String troubletime) {
		TroubleRunningMode.TroubleItem item = troubleRunningMode.getNewTroubleItem();
		item.solveTime = "";
		item.remarkInfo = "信号机离线";
		item.beFixed=false;
		item.eventTime = troubletime;
		item.troubleChildType = 1;
		item.troubleType = 17;
		item.troubleRepTime = new Date();
		troubleRunningMode.setNewTroubleItem(item);
	}
	// type: 11, childtype:1 通讯恢复
	public void setOnlineTrouble(String troubletime) {
		TroubleRunningMode.TroubleItem item = troubleRunningMode.getNewTroubleItem();
		item.solveTime = troubletime;
		item.remarkInfo = "信号机上线";
		item.beFixed=true;
		item.eventTime = troubletime;
		item.troubleChildType = 1;
		item.troubleType = 17;
		item.troubleRepTime = new Date();
		troubleRunningMode.setNewTroubleItem(item);
	}
	
	public void setCountDownCurrentlyZXJson(JSONObject jsondata) {
		setOnlineStatus(1);	// 设置正常运行
		normalRunningMode.setCountdown(jsondata.getIntValue("CountDown"));
		normalRunningMode.setCurrentcolor(jsondata.getString("CountDownColor"));
	}
	public void setInvalidGreenTimeInfoByPhase(JSONObject jsondata) throws Exception{
		normalRunningMode.setInvalidGreenTimeByPhases(jsondata);
	}
	public void setInvalidGreenTimeInfoByChannels(JSONObject jsondata) throws Exception{
		normalRunningMode.setInvalidGreenTimeByChannels(jsondata);
	}
	public void setInvalidGreenTimeInfoByPhaseGB2017(JSONObject jsondata) throws Exception{
		normalRunningMode.setInvalidGreenTimeByPhasesGB2017(jsondata);
	}
	public void setInvalidGreenTimeInfoByChannelsGB2017(JSONObject jsondata) throws Exception{
		normalRunningMode.setInvalidGreenTimeByChannelsGB2017(jsondata);
	}
	public int get3U4UDataSource() {
		return normalRunningMode.getU3U4DataSource();
	}
	protected void setCurrentLightsInfoFilter(int direction, int colorGo, int colorLeft, int colorRight, int colorPerson) {
		int offset=0;
		if(direction==NORTH)offset=0;
		else if(direction==EAST)offset=8;
		else if(direction==SOUTH)offset=16;
		else if(direction==WEST)offset=24;
		setGB2017LightColor(offset+1, colorGo);	// straight
		setGB2017LightColor(offset+2, colorLeft);	// left
		setGB2017LightColor(offset+3, colorRight);	// right
		setGB2017LightColor(offset+4, colorPerson);	// person
		//setCurrentLightsInfoByZXJson(offset+5, jsonobj.getJSONObject("NonMotorized"));
		//setCurrentLightsInfoByZXJson(offset+6, jsonobj.getJSONObject("TurnRound"));
		//setCurrentLightsInfoByZXJson(offset+7, jsonobj.getJSONObject("Extend1"));
		//setCurrentLightsInfoByZXJson(offset+8, jsonobj.getJSONObject("Extend2"));
	}
	// 1=north, 2
	protected void setCurrentLightsInfoFilter(int direction, JSONObject jsonobj) {
		if(jsonobj == null) {
			System.out.println("setCurrentLightsInfoFilter direction="+direction+" is null");
			return;
		}
		int offset=0;
		if(direction==NORTH)offset=0;
		else if(direction==EAST)offset=8;
		else if(direction==SOUTH)offset=16;
		else if(direction==WEST)offset=24;
		setCurrentLightsInfoByZXJson(offset+1, jsonobj.getJSONObject("Straight"));
		setCurrentLightsInfoByZXJson(offset+2, jsonobj.getJSONObject("TurnLeft"));
		setCurrentLightsInfoByZXJson(offset+3, jsonobj.getJSONObject("TurnRight"));
		setCurrentLightsInfoByZXJson(offset+4, jsonobj.getJSONObject("Sidewalk"));
		setCurrentLightsInfoByZXJson(offset+5, jsonobj.getJSONObject("NonMotorized"));
		setCurrentLightsInfoByZXJson(offset+6, jsonobj.getJSONObject("TurnRound"));
		setCurrentLightsInfoByZXJson(offset+7, jsonobj.getJSONObject("Extend1"));
		setCurrentLightsInfoByZXJson(offset+8, jsonobj.getJSONObject("Extend2"));
	}
	public void setPhaseSessionCurrentlyZXJson(JSONObject jsondata, String signalIP) throws Exception {
		normalRunningMode.setNormalModeType(jsondata.getIntValue("ModeCur"));
		normalRunningMode.setModeCurItem(jsondata.getIntValue("ModeItemCur"));
		normalRunningMode.setControlModeType(jsondata.getIntValue("ControlType"));
		normalRunningMode.setCurrentDayplan(jsondata.getIntValue("DayplanCur"));
		normalRunningMode.setCurrentDayplanItem(jsondata.getIntValue("DayplanItemCur"));
		int icountdown = jsondata.getIntValue("CountDown");
		if(icountdown==0) icountdown = -1;
		normalRunningMode.setCountdown(icountdown);
		normalRunningMode.setCurrentcolor(jsondata.getString("CountDownColor"));
		normalRunningMode.setCurrentPhase(jsondata.getIntValue("PhaseCur"));
		normalRunningMode.setCurrentScheme(jsondata.getIntValue("SchemeCur"));
		normalRunningMode.setTimediff(jsondata.getIntValue("DifftimeWithServer"));
		normalRunningMode.setCurrentDayplanTotalItems(jsondata.getIntValue("TotalDayplansCur"));
		normalRunningMode.setCurrentPhaseTotalItems(jsondata.getIntValue("TotalPhasesCur"));
		normalRunningMode.resetCurrentPhaseInfo();
		setCurrentLightsInfoFilter(NORTH, jsondata.getJSONObject("LedColor").getJSONObject("North"));

		setCurrentLightsInfoFilter(EAST, jsondata.getJSONObject("LedColor").getJSONObject("East"));

		setCurrentLightsInfoFilter(SOUTH, jsondata.getJSONObject("LedColor").getJSONObject("South"));

		setCurrentLightsInfoFilter(WEST, jsondata.getJSONObject("LedColor").getJSONObject("West"));
	
		if(guardRunningMode.setGuardControlRealtime(normalRunningMode.getNormalModeType(), normalRunningMode.getModeCurItem())==1) {
			if(getOnlineStatus()!=3) {
				setOnlineStatus(3);
				logger.debug("[GUARD] from realtime {}:", signalIP);
			}
		}else if(troubleRunningMode.setTroubles(jsondata)==1){
			setOnlineStatus(2);
		}else {
			setOnlineStatus(1, jsondata.getIntValue("ModeCur"));	// 设置正常运行isFixedCycleMode
			//if(normalRunningMode.isFixedCycleMode()) {
				JSONObject obj1 = new JSONObject();
				Date current = new Date();
				obj1.put("signalIP", signalIP);
				obj1.put("schemeno", normalRunningMode.getCurrentScheme());
				obj1.put("phaseid", normalRunningMode.getCurrentPhase());
				obj1.put("countdown", jsondata.getIntValue("CountDown"));
				obj1.put("date", current);
				SchemeDataMgr.addRealDataItem(obj1);
		}
	}
	protected JSONObject getMinPhaseGB2017(JSONArray phases) {
		if(phases==null) return null;
		JSONObject obj = null;
		ArrayList<Integer> phaseslst = new ArrayList<Integer>();
		for(int i=0;i<phases.size();i++) {
			if(i==0) {
				obj = phases.getJSONObject(i);
				phaseslst.add(obj.getInteger("phaseNo"));
			}else {
				JSONObject item = phases.getJSONObject(i);
				phaseslst.add(item.getInteger("phaseNo"));
				int phasestatus = item.getIntValue("phaseStatus");
				if(phasestatus == (int)0x30) {	// 处于过渡状态
					if(obj.getIntValue("phaseStatus")!=0x30) {	// 先显示过渡状态
						obj = item;
					}else if(obj.getIntValue("transitionStage") < item.getIntValue("transitionStage")) {	// 先显示过渡快要结束的状态
						obj = item;
					}
				}else if(phasestatus == (int)0x20) {	// 处于绿灯状态
					if(obj.getIntValue("phaseStatus")==0x20) {
						if(obj.getIntValue("remainTime") > item.getIntValue("remainTime")) {	// 先显示绿灯快要结束的状态
							obj = item;
						}
					}
				}
			}
		}
		normalRunningMode.setGB2017CurrentPhase(phaseslst);
		return obj;
	}
	public void setRealtimeInfoHLYY(SignalStatusParser.SignalStatus status, String signalIP, String countdownColor) throws Exception{
		int runmode = normalRunningMode.setGB2017RunMode(status.getIntersectionModes().get(0).getModeValue()&0x0FF); 
		if(runmode == 4)this.onlineStatus = 3;
		else this.onlineStatus = runmode;
		if(runmode==3) {
			guardRunningMode.updateGuardStatus(true);
		}
		normalRunningMode.setCurrentScheme(status.getCurrentPlans().get(0).getCurrentPlan()&0xFF);
		normalRunningMode.setCurrentCycle(status.getCurrentPlans().get(0).getCycleDuration());
		normalRunningMode.setCurrentPhase(status.getIntersectionStages().get(0).getCurrentStage()&0xFF);
		normalRunningMode.setCountDownPeriod(status.getIntersectionStages().get(0).getRemainingTime());
		normalRunningMode.setCountDown2017(status.getIntersectionStages().get(0).getRemainingTime());
		normalRunningMode.setCountDownColorHLYY(countdownColor, status.getIntersectionStages().get(0).isCycleStart());
		List<PhaseStatus> phase = status.getPhases();
		if(phase.size()<16) return;
		normalRunningMode.resetCurrentPhaseInfo();
		setCurrentLightsInfoFilter(NORTH, phase.get(9).getSignalColor()&0xFF, phase.get(8).getSignalColor()&0xFF, phase.get(10).getSignalColor()&0xFF, phase.get(3).getSignalColor()&0xFF);
		setCurrentLightsInfoFilter(EAST, phase.get(13).getSignalColor()&0xFF, phase.get(12).getSignalColor()&0xFF, phase.get(14).getSignalColor()&0xFF, phase.get(7).getSignalColor()&0xFF);
		setCurrentLightsInfoFilter(SOUTH, phase.get(1).getSignalColor()&0xFF, phase.get(0).getSignalColor()&0xFF, phase.get(2).getSignalColor()&0xFF, phase.get(11).getSignalColor()&0xFF);
		setCurrentLightsInfoFilter(WEST, phase.get(5).getSignalColor()&0xFF, phase.get(4).getSignalColor()&0xFF, phase.get(6).getSignalColor()&0xFF, phase.get(15).getSignalColor()&0xFF);
	}
	public void setRealtimeInfoGB2017(JSONObject jsondata, String signalIP, int sigid) throws Exception{
		int runmode = normalRunningMode.setGB2017RunMode(jsondata.getIntValue("curControlMode")); 
		if(runmode == 4)this.onlineStatus = 3;
		else this.onlineStatus = runmode;
		if(runmode==3) {	// 本地或遥控控制
			guardRunningMode.updateGuardStatus(true);
			guardFromSignal = 1;
		}else {
			if(guardFromSignal == 1 && runmode==1) {	// 如果管控状态来源于信号机，且当前为非管控状态，取消管控, 对于正常平台管控，不能这么处理，因为平台管控上，信号机端可能还不是管控状态
				guardFromSignal = 0;
				guardRunningMode.updateGuardStatus(false);
			}
		}
		normalRunningMode.setCurrentScheme(jsondata.getIntValue("curSchemeNo"));
		normalRunningMode.setCountDownPeriod(jsondata.getIntValue("curCountdown"));
		normalRunningMode.setCurScheduleNo(jsondata.getIntValue("curScheduleNo"));
		normalRunningMode.setCurrentCycle(jsondata.getIntValue("curPeriod"));
		normalRunningMode.setCurrentPhase(jsondata.getIntValue("curPhaseStage"));
		normalRunningMode.setRemoteControlAddr(jsondata.getIntValue("remoteControlAddr"));
		normalRunningMode.setControlPanelNo(jsondata.getIntValue("curControlPanelNo"));
		normalRunningMode.setBasePeriodCount(jsondata.getIntValue("curCountdown_base"));
		normalRunningMode.setFlagIsAdjusting(jsondata.getIntValue("IsAdjusting"));
		normalRunningMode.setCurrentDayplan(jsondata.getIntValue("curDayplanNo"));
		
		JSONObject countobj = getMinPhaseGB2017(jsondata.getJSONArray("phases"));
		if(countobj!=null && countobj.isEmpty()==false) {
			normalRunningMode.setCurrentColorGB2017(countobj.getIntValue("phaseStatus"), countobj.getInteger("transitionStage"));
			int icountdown = countobj.getIntValue("remainTime");
			if(icountdown==0) icountdown = -1;
			normalRunningMode.setCountDown2017(icountdown);
		}else {
			normalRunningMode.setCountDown2017(-1);
		}
		JSONArray lightGroupColor = jsondata.getJSONArray("lightGroupColor");
		normalRunningMode.resetCurrentPhaseInfo();
		if(lightGroupColor==null) {
			System.out.println("[WARN]2017 REALTIME:lightGroupColor==null");
			return;
		}

		for(int i=0;i<lightGroupColor.size();i++) {
			ChannelsUnit unit = getChannelItemByChanIdx(i+1, sigid);
			if(unit==null) continue;
			//System.out.println("index="+unit.getIndex()+" color="+lightGroupColor.getIntValue(i));
			setGB2017LightColor(unit.getIndex(), lightGroupColor.getIntValue(i));
		}
//		if(guardRunningMode.setGuardControlRealtime(normalRunningMode.getNormalModeType(), normalRunningMode.getModeCurItem())==1) {
//			setOnlineStatus(3);
//		}else if(troubleRunningMode.setTroubles(jsondata)==1){
//			setOnlineStatus(2);
//		}else {
//			setOnlineStatus(1, jsondata.getIntValue("ModeCur"));	// 设置正常运行
//		}
	}
	public void setPhaseSessionCurrentlyZXJson(JSONObject jsondata) throws Exception {
		normalRunningMode.setNormalModeType(jsondata.getIntValue("ModeCur"));
		normalRunningMode.setModeCurItem(jsondata.getIntValue("ModeItemCur"));
		normalRunningMode.setControlModeType(jsondata.getIntValue("ControlType"));
		normalRunningMode.setCurrentDayplan(jsondata.getIntValue("DayplanCur"));
		normalRunningMode.setCurrentDayplanItem(jsondata.getIntValue("DayplanItemCur"));
		int icountdown = jsondata.getIntValue("CountDown");
		if(icountdown==0) icountdown = -1;
		normalRunningMode.setCountdown(icountdown);
		normalRunningMode.setCurrentcolor(jsondata.getString("CountDownColor"));
		normalRunningMode.setCurrentPhase(jsondata.getIntValue("PhaseCur"));
		normalRunningMode.setCurrentScheme(jsondata.getIntValue("SchemeCur"));
		normalRunningMode.setTimediff(jsondata.getIntValue("DifftimeWithServer"));
		normalRunningMode.setCurrentDayplanTotalItems(jsondata.getIntValue("TotalDayplansCur"));
		normalRunningMode.setCurrentPhaseTotalItems(jsondata.getIntValue("TotalPhasesCur"));
		normalRunningMode.resetCurrentPhaseInfo();
		setCurrentLightsInfoFilter(NORTH, jsondata.getJSONObject("LedColor").getJSONObject("North"));

		setCurrentLightsInfoFilter(EAST, jsondata.getJSONObject("LedColor").getJSONObject("East"));

		setCurrentLightsInfoFilter(SOUTH, jsondata.getJSONObject("LedColor").getJSONObject("South"));

		setCurrentLightsInfoFilter(WEST, jsondata.getJSONObject("LedColor").getJSONObject("West"));
	
//		if(normalRunningMode.getCurrentcolor()==1 && jsondata.getIntValue("CountDown")>0) {
//			JSONObject obj1 = new JSONObject();
//			Date current = new Date();
//			obj1.put("signalIP", signalIP);
//			obj1.put("schemeno", normalRunningMode.getCurrentScheme());
//			obj1.put("phaseid", normalRunningMode.getCurrentPhase());
//			obj1.put("countdown", jsondata.getIntValue("CountDown"));
//			obj1.put("date", current);
//			SchemeDataMgr.addRealDataItem(obj1);
//		}
		
		if(guardRunningMode.setGuardControlRealtime(normalRunningMode.getNormalModeType(), normalRunningMode.getModeCurItem())==1) {
			if(getOnlineStatus()!=3) {
				setOnlineStatus(3);
				logger.debug("[GUARD] from realtime");
			}
		}else if(troubleRunningMode.setTroubles(jsondata)==1){
			setOnlineStatus(2);
		}else {
			setOnlineStatus(1, jsondata.getIntValue("ModeCur"));	// 设置正常运行
		}
	}
	protected boolean allow2UpdatePhase4U(JSONObject jsondata) {
		if(checkCurrentFlash4U(jsondata.getJSONObject("LedColorCur"))) {
			//System.out.println("allow2UpdatePhase4U found flash");
			if(guardRunningMode.beStopPhase4U()) {
				System.out.println("allow2UpdatePhase4U in stopPhase");
				return false;
			}
		}
		return true;
	}
	public void setPhaseSessionCurrently4UZXJson(JSONObject jsondata, String signalIP) {
//		if(guardRunningMode.getGuardInOut()==1 && normalRunningMode.getU3U4DataSource()==0) {
//			normalRunningMode.set3U4UControlMode(16, guardRunningMode.getPlatformGuard());
//			//return;	// 如果是老版程序，管控不能通过实时状态解除
//		}
		setOnlineStatus(1);	// 设置正常运行
		//if(allow2UpdatePhase4U(jsondata)==false) return;
		int ischemeno = jsondata.getIntValue("CurProjectNo");
		if(ischemeno==39) {
			normalRunningMode.setU3U4DataSource(jsondata.getIntValue("DataSource"));
			normalRunningMode.setCountdown(-1);
			normalRunningMode.setCurrentcolor4U(jsondata.getString("CountDownColor"));
			normalRunningMode.setCurrentPhase(1);
			normalRunningMode.setCurrentScheme(39);
			normalRunningMode.setCurrentPhaseTotalItems(0);
			normalRunningMode.set3U4UControlMode(39);
			setOnlineStatus(1, 1);
		}else if(ischemeno==40) {
			normalRunningMode.setU3U4DataSource(jsondata.getIntValue("DataSource"));
			normalRunningMode.setCountdown(-1);
			normalRunningMode.setCurrentcolor4U(jsondata.getString("CountDownColor"));
			normalRunningMode.setCurrentPhase(1);
			normalRunningMode.setCurrentScheme(40);
			normalRunningMode.setCurrentPhaseTotalItems(0);
			normalRunningMode.set3U4UControlMode(40);
			setOnlineStatus(1, 1);
		}else {
			normalRunningMode.setU3U4DataSource(jsondata.getIntValue("DataSource"));
			normalRunningMode.setCountdown(jsondata.getIntValue("CountDown"));
			normalRunningMode.setCurrentcolor4U(jsondata.getString("CountDownColor"));
			normalRunningMode.setCurrentPhase(jsondata.getIntValue("CurPhaseNo"));
			normalRunningMode.setCurrentScheme(jsondata.getIntValue("CurProjectNo"));
			normalRunningMode.setCurrentPhaseTotalItems(jsondata.getIntValue("PhaseCount"));
			int ctrlmode = jsondata.getIntValue("ControlMode");
			if(guardRunningMode.getGuardInOut()==1 && normalRunningMode.getU3U4DataSource()==0) { // 如果是老版程序，手动设置管控状态
				ctrlmode = 16;
			}
			normalRunningMode.set3U4UControlMode(ctrlmode, guardRunningMode.getPlatformGuard());			
			
			if(ctrlmode!=16) {// 不是管控模式
				//System.out.println("setPhaseSessionCurrently4UZXJson non-guard");
				if(normalRunningMode.getU3U4DataSource()==1 && guardRunningMode.beStopPhase4U()==false) {
					//System.out.println("setPhaseSessionCurrently4UZXJson non-guard source 1");
					setOnlineStatus(1, 1);
					if(normalRunningMode.getCurrentcolor()==1 && jsondata.getIntValue("CountDown")>0) {
						JSONObject obj1 = new JSONObject();
						Date current = new Date();
						obj1.put("signalIP", signalIP);
						obj1.put("schemeno", normalRunningMode.getCurrentScheme());
						obj1.put("phaseid", normalRunningMode.getCurrentPhase());
						obj1.put("countdown", jsondata.getIntValue("CountDown"));
						obj1.put("date", current);
						SchemeDataMgr.addRealDataItem(obj1);
					}
				}else if(normalRunningMode.getU3U4DataSource()==0){
					setOnlineStatus(1, 1);
					if(normalRunningMode.getCurrentcolor()==1 && jsondata.getIntValue("CountDown")>0) {
						//System.out.println("setPhaseSessionCurrently4UZXJson add realtime info 0");
						JSONObject obj1 = new JSONObject();
						Date current = new Date();
						obj1.put("signalIP", signalIP);
						obj1.put("schemeno", normalRunningMode.getCurrentScheme());
						obj1.put("phaseid", normalRunningMode.getCurrentPhase());
						obj1.put("countdown", jsondata.getIntValue("CountDown"));
						obj1.put("date", current);
						SchemeDataMgr.addRealDataItem(obj1);
					}
				}
			}else {
				if(getOnlineStatus()!=3) {
					setOnlineStatus(3);
					logger.debug("[GUARD] from realtime {}:", signalIP);
					guardRunningMode.updateGuardStatus(true);
				}		
			}
		}
		normalRunningMode.resetCurrentPhaseInfo();	
		setCurrentLightsInfo4UByZXJson(1, jsondata.getJSONObject("LedColorCur").getJSONObject("N").getString("Go")); setCurrentLightsInfo4UByZXJson(2, jsondata.getJSONObject("LedColorCur").getJSONObject("N").getString("Left"));
		setCurrentLightsInfo4UByZXJson(3, jsondata.getJSONObject("LedColorCur").getJSONObject("N").getString("Right")); setCurrentLightsInfo4UByZXJson(4, jsondata.getJSONObject("LedColorCur").getJSONObject("N").getString("Foot1"));
		setCurrentLightsInfo4UByZXJson(5, jsondata.getJSONObject("LedColorCur").getJSONObject("N").getString("NonDrive")); setCurrentLightsInfo4UByZXJson(6, jsondata.getJSONObject("LedColorCur").getJSONObject("N").getString("Reserve"));
		setCurrentLightsInfo4UByZXJson(7, ""); setCurrentLightsInfo4UByZXJson(8, "");//jsondata.getJSONObject("LedColorCur").getJSONObject("N").getString("Foot2")
		
		setCurrentLightsInfo4UByZXJson(9, jsondata.getJSONObject("LedColorCur").getJSONObject("E").getString("Go")); setCurrentLightsInfo4UByZXJson(10, jsondata.getJSONObject("LedColorCur").getJSONObject("E").getString("Left"));
		setCurrentLightsInfo4UByZXJson(11, jsondata.getJSONObject("LedColorCur").getJSONObject("E").getString("Right")); setCurrentLightsInfo4UByZXJson(12, jsondata.getJSONObject("LedColorCur").getJSONObject("E").getString("Foot1"));
		setCurrentLightsInfo4UByZXJson(13, jsondata.getJSONObject("LedColorCur").getJSONObject("E").getString("NonDrive")); setCurrentLightsInfo4UByZXJson(14, jsondata.getJSONObject("LedColorCur").getJSONObject("E").getString("Reserve"));
		setCurrentLightsInfo4UByZXJson(15, ""); setCurrentLightsInfo4UByZXJson(16, "");//jsondata.getJSONObject("LedColorCur").getJSONObject("E").getString("Foot2")
		
		setCurrentLightsInfo4UByZXJson(17, jsondata.getJSONObject("LedColorCur").getJSONObject("S").getString("Go")); setCurrentLightsInfo4UByZXJson(18, jsondata.getJSONObject("LedColorCur").getJSONObject("S").getString("Left"));
		setCurrentLightsInfo4UByZXJson(19, jsondata.getJSONObject("LedColorCur").getJSONObject("S").getString("Right")); setCurrentLightsInfo4UByZXJson(20, jsondata.getJSONObject("LedColorCur").getJSONObject("S").getString("Foot1"));
		setCurrentLightsInfo4UByZXJson(21, jsondata.getJSONObject("LedColorCur").getJSONObject("S").getString("NonDrive")); setCurrentLightsInfo4UByZXJson(22, jsondata.getJSONObject("LedColorCur").getJSONObject("S").getString("Reserve"));
		setCurrentLightsInfo4UByZXJson(23, ""); setCurrentLightsInfo4UByZXJson(24, "");//jsondata.getJSONObject("LedColorCur").getJSONObject("S").getString("Foot2")
		
		setCurrentLightsInfo4UByZXJson(25, jsondata.getJSONObject("LedColorCur").getJSONObject("W").getString("Go")); setCurrentLightsInfo4UByZXJson(26, jsondata.getJSONObject("LedColorCur").getJSONObject("W").getString("Left"));
		setCurrentLightsInfo4UByZXJson(27, jsondata.getJSONObject("LedColorCur").getJSONObject("W").getString("Right")); setCurrentLightsInfo4UByZXJson(28, jsondata.getJSONObject("LedColorCur").getJSONObject("W").getString("Foot1"));
		setCurrentLightsInfo4UByZXJson(29, jsondata.getJSONObject("LedColorCur").getJSONObject("W").getString("NonDrive")); setCurrentLightsInfo4UByZXJson(30, jsondata.getJSONObject("LedColorCur").getJSONObject("W").getString("Reserve"));
		setCurrentLightsInfo4UByZXJson(31, ""); setCurrentLightsInfo4UByZXJson(32, "");//jsondata.getJSONObject("LedColorCur").getJSONObject("W").getString("Foot2")
	}
	public void setPhaseSessionCurrently4UZXJson(JSONObject jsondata) {
		setOnlineStatus(1);	// 设置正常运行
		//if(allow2UpdatePhase4U(jsondata)==false) return;
		int ischemeno = jsondata.getIntValue("CurProjectNo");
		if(ischemeno==39) {
			normalRunningMode.setU3U4DataSource(jsondata.getIntValue("DataSource"));
			normalRunningMode.setCountdown(-1);
			normalRunningMode.setCurrentcolor4U(jsondata.getString("CountDownColor"));
			normalRunningMode.setCurrentPhase(1);
			normalRunningMode.setCurrentScheme(39);
			normalRunningMode.setCurrentPhaseTotalItems(0);
			normalRunningMode.set3U4UControlMode(39);
			setOnlineStatus(1, 1);
		}else if(ischemeno==40) {
			normalRunningMode.setU3U4DataSource(jsondata.getIntValue("DataSource"));
			normalRunningMode.setCountdown(-1);
			normalRunningMode.setCurrentcolor4U(jsondata.getString("CountDownColor"));
			normalRunningMode.setCurrentPhase(1);
			normalRunningMode.setCurrentScheme(40);
			normalRunningMode.setCurrentPhaseTotalItems(0);
			normalRunningMode.set3U4UControlMode(40);
			setOnlineStatus(1, 1);
		}else {
			normalRunningMode.setU3U4DataSource(jsondata.getIntValue("DataSource"));
			normalRunningMode.setCountdown(jsondata.getIntValue("CountDown"));
			normalRunningMode.setCurrentcolor4U(jsondata.getString("CountDownColor"));
			normalRunningMode.setCurrentPhase(jsondata.getIntValue("CurPhaseNo"));
			normalRunningMode.setCurrentScheme(jsondata.getIntValue("CurProjectNo"));
			normalRunningMode.setCurrentPhaseTotalItems(jsondata.getIntValue("PhaseCount"));
			int ctrlmode = jsondata.getIntValue("ControlMode");
			normalRunningMode.set3U4UControlMode(ctrlmode);			
			if(ctrlmode!=16) {// 不是管控模式
				if(normalRunningMode.getU3U4DataSource()==1 && guardRunningMode.beStopPhase4U()==false) {
					setOnlineStatus(1, 1);
				}
			}else {
				setOnlineStatus(3);
			}
		}
		normalRunningMode.resetCurrentPhaseInfo();	
		setCurrentLightsInfo4UByZXJson(1, jsondata.getJSONObject("LedColorCur").getJSONObject("N").getString("Go")); setCurrentLightsInfo4UByZXJson(2, jsondata.getJSONObject("LedColorCur").getJSONObject("N").getString("Left"));
		setCurrentLightsInfo4UByZXJson(3, jsondata.getJSONObject("LedColorCur").getJSONObject("N").getString("Right")); setCurrentLightsInfo4UByZXJson(4, jsondata.getJSONObject("LedColorCur").getJSONObject("N").getString("Foot1"));
		setCurrentLightsInfo4UByZXJson(5, jsondata.getJSONObject("LedColorCur").getJSONObject("N").getString("NonDrive")); setCurrentLightsInfo4UByZXJson(6, jsondata.getJSONObject("LedColorCur").getJSONObject("N").getString("Reserve"));
		setCurrentLightsInfo4UByZXJson(7, jsondata.getJSONObject("LedColorCur").getJSONObject("N").getString("Foot2")); setCurrentLightsInfo4UByZXJson(8, "");
		
		setCurrentLightsInfo4UByZXJson(9, jsondata.getJSONObject("LedColorCur").getJSONObject("E").getString("Go")); setCurrentLightsInfo4UByZXJson(10, jsondata.getJSONObject("LedColorCur").getJSONObject("E").getString("Left"));
		setCurrentLightsInfo4UByZXJson(11, jsondata.getJSONObject("LedColorCur").getJSONObject("E").getString("Right")); setCurrentLightsInfo4UByZXJson(12, jsondata.getJSONObject("LedColorCur").getJSONObject("E").getString("Foot1"));
		setCurrentLightsInfo4UByZXJson(13, jsondata.getJSONObject("LedColorCur").getJSONObject("E").getString("NonDrive")); setCurrentLightsInfo4UByZXJson(14, jsondata.getJSONObject("LedColorCur").getJSONObject("E").getString("Reserve"));
		setCurrentLightsInfo4UByZXJson(15, jsondata.getJSONObject("LedColorCur").getJSONObject("E").getString("Foot2")); setCurrentLightsInfo4UByZXJson(16, "");
		
		setCurrentLightsInfo4UByZXJson(17, jsondata.getJSONObject("LedColorCur").getJSONObject("S").getString("Go")); setCurrentLightsInfo4UByZXJson(18, jsondata.getJSONObject("LedColorCur").getJSONObject("S").getString("Left"));
		setCurrentLightsInfo4UByZXJson(19, jsondata.getJSONObject("LedColorCur").getJSONObject("S").getString("Right")); setCurrentLightsInfo4UByZXJson(20, jsondata.getJSONObject("LedColorCur").getJSONObject("S").getString("Foot1"));
		setCurrentLightsInfo4UByZXJson(21, jsondata.getJSONObject("LedColorCur").getJSONObject("S").getString("NonDrive")); setCurrentLightsInfo4UByZXJson(22, jsondata.getJSONObject("LedColorCur").getJSONObject("S").getString("Reserve"));
		setCurrentLightsInfo4UByZXJson(23, jsondata.getJSONObject("LedColorCur").getJSONObject("S").getString("Foot2")); setCurrentLightsInfo4UByZXJson(24, "");
		
		setCurrentLightsInfo4UByZXJson(25, jsondata.getJSONObject("LedColorCur").getJSONObject("W").getString("Go")); setCurrentLightsInfo4UByZXJson(26, jsondata.getJSONObject("LedColorCur").getJSONObject("W").getString("Left"));
		setCurrentLightsInfo4UByZXJson(27, jsondata.getJSONObject("LedColorCur").getJSONObject("W").getString("Right")); setCurrentLightsInfo4UByZXJson(28, jsondata.getJSONObject("LedColorCur").getJSONObject("W").getString("Foot1"));
		setCurrentLightsInfo4UByZXJson(29, jsondata.getJSONObject("LedColorCur").getJSONObject("W").getString("NonDrive")); setCurrentLightsInfo4UByZXJson(30, jsondata.getJSONObject("LedColorCur").getJSONObject("W").getString("Reserve"));
		setCurrentLightsInfo4UByZXJson(31, jsondata.getJSONObject("LedColorCur").getJSONObject("W").getString("Foot2")); setCurrentLightsInfo4UByZXJson(32, "");
	}
	protected int getLaneNum(String lanestr) {
		if(lanestr.contains("Go")) return 1;
		if(lanestr.contains("Left")) return 2;
		if(lanestr.contains("Right")) return 3;
		if(lanestr.contains("PedestrianIn")) return 4;
		if(lanestr.contains("NonDrive")) return 5;
		if(lanestr.contains("Pedestrian")) return 7;
		if(lanestr.contains("Extend1")) return 6;
		if(lanestr.contains("Extend2")) return 8;
		//if(lanestr.contains("Pedestrian")) return 11;
		return 0;
	}
	protected int getChannelNum(String direction, String lanestr) {
		int base = 0, offset = 0;
		if(direction.contains("N")) base = 0;
		else if(direction.contains("E")) base = 8;
		else if(direction.contains("S")) base = 16;
		else if(direction.contains("W")) base = 24;
		offset = getLaneNum(lanestr);
		return base+offset;
	}
	protected void setCurrentLightsInfoHisense(JSONObject obj) {
		int index = getChannelNum(obj.getString("Direction"), obj.getString("LaneType"));
		if(index == 7 || index == 15 || index == 23 || index == 31) {
			setCurrentLightsInfoHisenseByZXJson(index, obj.getString("LightColor")); 
			setCurrentLightsInfoHisenseByZXJson(index-3, obj.getString("LightColor")); 
		}else {
			setCurrentLightsInfoHisenseByZXJson(index, obj.getString("LightColor")); 
		}
	}
	public void setPhaseTimeCurrentlyHisenseZXJson(JSONObject jsondata) {
		setOnlineStatus(1);	// 设置正常运行
		//System.out.println(jsondata.toJSONString());
		normalRunningMode.setCurrentStrategyNo(jsondata.getIntValue("StrategyNo"));
		normalRunningMode.setCurrentScheme(jsondata.getIntValue("SchemeNo"));
		normalRunningMode.setCurrentPhaseTotalItems(jsondata.getIntValue("PhaseCount"));
		normalRunningMode.setCurrentCycle(jsondata.getIntValue("Period"));
		normalRunningMode.setRemainsCycle(jsondata.getIntValue("Period_Remain"));
		normalRunningMode.setHisenseMode(jsondata.getString("ControlMode"), jsondata.getString("ControlStyle"));
		normalRunningMode.setHisenseCurrentPhase(jsondata.getJSONArray("PhaseStatus"));
		normalRunningMode.setYellowtime(0);// 无jsondata.getIntValue("YellowTime")
		normalRunningMode.setAllredtime(0);// 无jsondata.getIntValue("AllRedTime")
		normalRunningMode.setCurrentDayplan(0); // 无
		normalRunningMode.setCurrentDayplanItem(0);// 无 jsondata.getIntValue("TimeIntervalItemNo")
		normalRunningMode.resetCurrentPhaseInfo();
		//System.out.println("setPhaseTimeCurrentlyHisenseZXJson - 001 getNormalModeType="+normalRunningMode.getNormalModeType()+" getModeCurItem="+normalRunningMode.getModeCurItem());
		if(guardRunningMode.setGuardControlRealtimeHX(normalRunningMode.getNormalModeType(), normalRunningMode.getModeCurItem())==1) {
			//setOnlineStatus(3);
			//System.out.println("setPhaseTimeCurrentlyHisenseZXJson - 001.1");
		}else {
			setOnlineStatus(1, normalRunningMode.getNormalModeType());	// 设置正常运行
		}
		//System.out.println("setPhaseTimeCurrentlyHisenseZXJson - 002");
//		for(int i=0;i<32;i++) {
//			setCurrentLightsInfo4UByZXJson(i+1, "");
//		}
		//System.out.println("setPhaseTimeCurrentlyHisenseZXJson - 003");
		JSONArray phasearray = jsondata.getJSONArray("ChannelStatus");
		if(phasearray==null) return;
		for(int i=0;i<phasearray.size();i++) {
			setCurrentLightsInfoHisense(phasearray.getJSONObject(i));
		}
		//System.out.println("setPhaseTimeCurrentlyHisenseZXJson - 004");
	}
	public void setPhaseTimeCurrentlyHK2020ZXJson(JSONObject jsondata) {
		setOnlineStatus(1);	// 设置正常运行
		normalRunningMode.setCountdown(jsondata.getIntValue("CountDown_Ring1"));
		normalRunningMode.setCountdownHK2020(jsondata.getJSONArray("phase"));
		normalRunningMode.setCurrentPhase(jsondata.getIntValue("stage"));
		normalRunningMode.setCurrentScheme(0);// 无jsondata.getIntValue("SchemeNo")
		normalRunningMode.setCurrentPhaseTotalItems(jsondata.getIntValue("maxStage"));
		normalRunningMode.setCurrentCycle(jsondata.getIntValue("cycle"));
		normalRunningMode.setHKCurrentSchemeName(jsondata.getString("desc"));
		normalRunningMode.setHK2020ControlMode(jsondata);
		
		normalRunningMode.setYellowtime(0);// 无jsondata.getIntValue("YellowTime")
		normalRunningMode.setAllredtime(0);// 无jsondata.getIntValue("AllRedTime")
		normalRunningMode.setCurrentDayplan(0); // 无
		normalRunningMode.setCurrentDayplanItem(0);// 无 jsondata.getIntValue("TimeIntervalItemNo")
		
		normalRunningMode.resetCurrentPhaseInfo();
		setCurrentLightsHK2020ByJSON(jsondata.getJSONArray("channel"));
	}
	public void setPhaseTimeCurrentlyHK2020Json(JSONObject jsondata) {
		setOnlineStatusHK(jsondata.getBooleanValue("locked"), jsondata.getBooleanValue("hasfault"));	// 设置正常运行
		normalRunningMode.setCurrentcolor4U("G");
		normalRunningMode.setCountdownHK2020(jsondata.getJSONArray("phase"));
		normalRunningMode.setCurrentScheme(0); //海康没有数字的方案号
		normalRunningMode.setCurrentPhaseTotalItems(jsondata.getIntValue("maxStage"));
		normalRunningMode.setCurrentStageTableNoGB2007(jsondata.getIntValue("stage"));
		normalRunningMode.setCurrentPhase(jsondata.getIntValue("stage"));
		normalRunningMode.setCurrentCycle(jsondata.getIntValue("cycle"));
		normalRunningMode.setHK2020ControlMode(jsondata);
		normalRunningMode.setHKCurrentSchemeName(jsondata.getString("desc"));
		normalRunningMode.setYellowtime(0);// 无jsondata.getIntValue("YellowTime")
		normalRunningMode.setAllredtime(0);// 无jsondata.getIntValue("AllRedTime")
		normalRunningMode.setCurrentDayplan(0); // 无
		normalRunningMode.setCurrentDayplanItem(0);// 无 jsondata.getIntValue("TimeIntervalItemNo")
		normalRunningMode.resetCurrentPhaseInfo();
		setCurrentLightsHK2020ByJSON(jsondata.getJSONArray("channel"));
	}
	public void setPhaseTimeCurrentlyHKZXJson(JSONObject jsondata) {
		setOnlineStatus(1);	// 设置正常运行
		normalRunningMode.setCountdown(jsondata.getIntValue("CountDown_Ring1"));
		normalRunningMode.setCurrentcolor4U("G");
		normalRunningMode.setCurrentPhase(jsondata.getIntValue("CurrentPhaseNo_Ring1"));
		normalRunningMode.setCurrentScheme(0);// 无jsondata.getIntValue("SchemeNo")
		normalRunningMode.setCurrentPhaseTotalItems(jsondata.getJSONArray("PhaseParam_Ring1").size());
		normalRunningMode.setCurrentStageTableNoGB2007(jsondata.getIntValue("StageTableNo"));//
		normalRunningMode.setHKGreenInfo(jsondata.getJSONArray("PhaseParam_Ring1"), jsondata.getIntValue("CurrentPhaseNo_Ring1"));
		normalRunningMode.setHKControlMode(jsondata.getString("ControlMode"));
		normalRunningMode.setHKCurrentSchemeName(jsondata.getString("SchemeName"));
		
		normalRunningMode.setYellowtime(0);// 无jsondata.getIntValue("YellowTime")
		normalRunningMode.setAllredtime(0);// 无jsondata.getIntValue("AllRedTime")
		
		normalRunningMode.setControlModeJariType(jsondata.getString("ControlMode"));
		normalRunningMode.setCurrentDayplan(0); // 无
		normalRunningMode.setCurrentDayplanItem(0);// 无 jsondata.getIntValue("TimeIntervalItemNo")
		
		//setOnlineStatus(1);	// 设置正常运行
		normalRunningMode.resetCurrentPhaseInfo();
		//System.out.println("setcolor start");
		setCurrentLightsJariInfoByZXJson(1, jsondata.getJSONObject("LightColor").getJSONObject("South").getString("Straight")); setCurrentLightsJariInfoByZXJson(2, jsondata.getJSONObject("LightColor").getJSONObject("South").getString("Left"));
		setCurrentLightsJariInfoByZXJson(3, jsondata.getJSONObject("LightColor").getJSONObject("South").getString("Right")); setCurrentLightsJariInfoByZXJson(4, jsondata.getJSONObject("LightColor").getJSONObject("South").getString("Pedestrian"));
		setCurrentLightsJariInfoByZXJson(5, ""); setCurrentLightsJariInfoByZXJson(6, "");
		setCurrentLightsJariInfoByZXJson(7, jsondata.getJSONObject("LightColor").getJSONObject("South").getString("Pedestrian")); setCurrentLightsJariInfoByZXJson(8, "");
		
		setCurrentLightsJariInfoByZXJson(9, jsondata.getJSONObject("LightColor").getJSONObject("West").getString("Straight")); setCurrentLightsJariInfoByZXJson(10, jsondata.getJSONObject("LightColor").getJSONObject("West").getString("Left"));
		setCurrentLightsJariInfoByZXJson(11, jsondata.getJSONObject("LightColor").getJSONObject("West").getString("Right")); setCurrentLightsJariInfoByZXJson(12, jsondata.getJSONObject("LightColor").getJSONObject("West").getString("Pedestrian"));
		setCurrentLightsJariInfoByZXJson(13, ""); setCurrentLightsJariInfoByZXJson(14, "");
		setCurrentLightsJariInfoByZXJson(15, jsondata.getJSONObject("LightColor").getJSONObject("West").getString("Pedestrian")); setCurrentLightsJariInfoByZXJson(16, "");
		
		setCurrentLightsJariInfoByZXJson(17, jsondata.getJSONObject("LightColor").getJSONObject("North").getString("Straight")); setCurrentLightsJariInfoByZXJson(18, jsondata.getJSONObject("LightColor").getJSONObject("North").getString("Left"));
		setCurrentLightsJariInfoByZXJson(19, jsondata.getJSONObject("LightColor").getJSONObject("North").getString("Right")); setCurrentLightsJariInfoByZXJson(20, jsondata.getJSONObject("LightColor").getJSONObject("North").getString("Pedestrian"));
		setCurrentLightsJariInfoByZXJson(21, ""); setCurrentLightsJariInfoByZXJson(22, "");
		setCurrentLightsJariInfoByZXJson(23, jsondata.getJSONObject("LightColor").getJSONObject("North").getString("Pedestrian")); setCurrentLightsJariInfoByZXJson(24, "");
		
		setCurrentLightsJariInfoByZXJson(25, jsondata.getJSONObject("LightColor").getJSONObject("East").getString("Straight")); setCurrentLightsJariInfoByZXJson(26, jsondata.getJSONObject("LightColor").getJSONObject("East").getString("Left"));
		setCurrentLightsJariInfoByZXJson(27, jsondata.getJSONObject("LightColor").getJSONObject("East").getString("Right")); setCurrentLightsJariInfoByZXJson(28, jsondata.getJSONObject("LightColor").getJSONObject("East").getString("Pedestrian"));
		setCurrentLightsJariInfoByZXJson(29, ""); setCurrentLightsJariInfoByZXJson(30, "");
		setCurrentLightsJariInfoByZXJson(31, jsondata.getJSONObject("LightColor").getJSONObject("East").getString("Pedestrian")); setCurrentLightsJariInfoByZXJson(32, "");
		//System.out.println("setcolor end");
	}
	public void setPhaseTimeCurrentlyJariZXJson(JSONObject jsondata, String signalip) {
		setOnlineStatus(1);	// 设置正常运行
		normalRunningMode.setCountdown(jsondata.getIntValue("StageTime"));
		normalRunningMode.setCurrentcolor4U("G");
		normalRunningMode.setCurrentPhaseJari(jsondata.getIntValue("StageNo"));
		normalRunningMode.setCurrentScheme(jsondata.getIntValue("SchemeNo"));
		normalRunningMode.setCurrentPhaseTotalItems(jsondata.getIntValue("StageItemCount"));
		normalRunningMode.setCurrentStageTableNoGB2007(jsondata.getIntValue("StageTableNo"));
		
		normalRunningMode.setYellowtime(jsondata.getIntValue("YellowTime"));
		normalRunningMode.setAllredtime(jsondata.getIntValue("AllRedTime"));
		
		normalRunningMode.setControlModeJariType(jsondata.getString("ControlMode"));
		normalRunningMode.setCurrentDayplan(jsondata.getIntValue("TimeIntervalTableNo"));
		normalRunningMode.setCurrentDayplanItem(jsondata.getIntValue("TimeIntervalItemNo"));
		
		if(guardRunningMode.setGuardControlRealtime(normalRunningMode.getNormalModeType(), normalRunningMode.getModeCurItem())==1) {
			if(getOnlineStatus()!=3) {
				setOnlineStatus(3);
				logger.debug("[GUARD] from realtime {}:", signalip);
			}
		}else {
			//setOnlineStatus(1, normalRunningMode.getModeCurItem());
			guardRunningMode.setPlatformGuard(0, true);
			this.onlineStatus = 1;
		}

	}
	public void setPhaseColorCurrentlyJariZXJson(JSONObject jsondata) {
		setOnlineStatus(1);	// 设置正常运行
		normalRunningMode.resetCurrentPhaseInfo();
	
		setCurrentLightsJariInfoByZXJson(1, jsondata.getJSONObject("LightColor").getJSONObject("South").getString("Straight")); setCurrentLightsJariInfoByZXJson(2, jsondata.getJSONObject("LightColor").getJSONObject("South").getString("Left"));
		setCurrentLightsJariInfoByZXJson(3, jsondata.getJSONObject("LightColor").getJSONObject("South").getString("Right")); setCurrentLightsJariInfoByZXJson(4, jsondata.getJSONObject("LightColor").getJSONObject("South").getString("Pedestrian1"));
		setCurrentLightsJariInfoByZXJson(5, ""); setCurrentLightsJariInfoByZXJson(6, "");
		setCurrentLightsJariInfoByZXJson(7, jsondata.getJSONObject("LightColor").getJSONObject("North").getString("Pedestrian1")); setCurrentLightsJariInfoByZXJson(8, "");
		
		setCurrentLightsJariInfoByZXJson(9, jsondata.getJSONObject("LightColor").getJSONObject("West").getString("Straight")); setCurrentLightsJariInfoByZXJson(10, jsondata.getJSONObject("LightColor").getJSONObject("West").getString("Left"));
		setCurrentLightsJariInfoByZXJson(11, jsondata.getJSONObject("LightColor").getJSONObject("West").getString("Right")); setCurrentLightsJariInfoByZXJson(12, jsondata.getJSONObject("LightColor").getJSONObject("West").getString("Pedestrian1"));
		setCurrentLightsJariInfoByZXJson(13, ""); setCurrentLightsJariInfoByZXJson(14, "");
		setCurrentLightsJariInfoByZXJson(15, jsondata.getJSONObject("LightColor").getJSONObject("East").getString("Pedestrian1")); setCurrentLightsJariInfoByZXJson(16, "");
		
		setCurrentLightsJariInfoByZXJson(17, jsondata.getJSONObject("LightColor").getJSONObject("North").getString("Straight")); setCurrentLightsJariInfoByZXJson(18, jsondata.getJSONObject("LightColor").getJSONObject("North").getString("Left"));
		setCurrentLightsJariInfoByZXJson(19, jsondata.getJSONObject("LightColor").getJSONObject("North").getString("Right")); setCurrentLightsJariInfoByZXJson(20, jsondata.getJSONObject("LightColor").getJSONObject("North").getString("Pedestrian1"));
		setCurrentLightsJariInfoByZXJson(21, ""); setCurrentLightsJariInfoByZXJson(22, "");
		setCurrentLightsJariInfoByZXJson(23, jsondata.getJSONObject("LightColor").getJSONObject("South").getString("Pedestrian1")); setCurrentLightsJariInfoByZXJson(24, "");
		
		setCurrentLightsJariInfoByZXJson(25, jsondata.getJSONObject("LightColor").getJSONObject("East").getString("Straight")); setCurrentLightsJariInfoByZXJson(26, jsondata.getJSONObject("LightColor").getJSONObject("East").getString("Left"));
		setCurrentLightsJariInfoByZXJson(27, jsondata.getJSONObject("LightColor").getJSONObject("East").getString("Right")); setCurrentLightsJariInfoByZXJson(28, jsondata.getJSONObject("LightColor").getJSONObject("East").getString("Pedestrian1"));
		setCurrentLightsJariInfoByZXJson(29, ""); setCurrentLightsJariInfoByZXJson(30, "");
		setCurrentLightsJariInfoByZXJson(31, jsondata.getJSONObject("LightColor").getJSONObject("West").getString("Pedestrian1")); setCurrentLightsJariInfoByZXJson(32, "");
	}
	public void setPhaseSessionCurrently(ownOutputStatusEntry rtn) {
		setOnlineStatus(1);	// 设置正常运行
		normalRunningMode.setNormalModeType(rtn.modeCur);
		normalRunningMode.setControlModeType(rtn.controlType);
		normalRunningMode.setCurrentDayplan(rtn.dayplanCur);
		normalRunningMode.setCurrentDayplanItem(rtn.dayplanItemCur);
		normalRunningMode.setCountdown(rtn.countdown);
		normalRunningMode.setCurrentcolor(rtn.countdowncolor);
		normalRunningMode.setCurrentPhase(rtn.phaseCur);
		normalRunningMode.setCurrentScheme(rtn.schemeCur);
		normalRunningMode.setTimediff(rtn.difftimeWithServer);
		normalRunningMode.setCurrentDayplanTotalItems(rtn.totalDayplansCur);
		normalRunningMode.setCurrentPhaseTotalItems(rtn.totalPhasesCur);
		normalRunningMode.resetCurrentPhaseInfo();
		setCurrentLightsInfo(1, rtn.NorthStraight); setCurrentLightsInfo(2, rtn.NorthTurnLeft);
		setCurrentLightsInfo(3, rtn.NorthTurnRight); setCurrentLightsInfo(4, rtn.NorthSidewalk);
		setCurrentLightsInfo(5, rtn.NorthNonMotorized); setCurrentLightsInfo(6, rtn.NorthTurnRound);
		setCurrentLightsInfo(7, rtn.NorthExtend1); setCurrentLightsInfo(8, rtn.NorthExtend2);
		
		setCurrentLightsInfo(9, rtn.EastStraight); setCurrentLightsInfo(10, rtn.EastTurnLeft);
		setCurrentLightsInfo(11, rtn.EastTurnRight); setCurrentLightsInfo(12, rtn.EastSidewalk);
		setCurrentLightsInfo(13, rtn.EastNonMotorized); setCurrentLightsInfo(14, rtn.EastTurnRound);
		setCurrentLightsInfo(15, rtn.EastExtend1); setCurrentLightsInfo(16, rtn.EastExtend2);
		
		setCurrentLightsInfo(17, rtn.SouthStraight); setCurrentLightsInfo(18, rtn.SouthTurnLeft);
		setCurrentLightsInfo(19, rtn.SouthTurnRight); setCurrentLightsInfo(20, rtn.SouthSidewalk);
		setCurrentLightsInfo(21, rtn.SouthNonMotorized); setCurrentLightsInfo(22, rtn.SouthTurnRound);
		setCurrentLightsInfo(23, rtn.SouthExtend1); setCurrentLightsInfo(24, rtn.SouthExtend2);
		
		setCurrentLightsInfo(25, rtn.WesternStraight); setCurrentLightsInfo(26, rtn.WesternTurnLeft);
		setCurrentLightsInfo(27, rtn.WesternTurnRight); setCurrentLightsInfo(28, rtn.WesternSidewalk);
		setCurrentLightsInfo(29, rtn.WesternNonMotorized); setCurrentLightsInfo(30, rtn.WesternTurnRound);
		setCurrentLightsInfo(31, rtn.WesternExtend1); setCurrentLightsInfo(32, rtn.WesternExtend2);
	}
	// 有管控报管控，没有管控报故障，没有故障报正常运行，没有正常运行报未知
	public int getOnlineStatus() {
		if(onlineStatus==2 || onlineStatus==1) {
			if(troubleRunningMode.getValidTroubleCount()==0) {
				onlineStatus=1;
			}else {
				onlineStatus=2;
			}
		}
		return onlineStatus;
	}

	public void setOnlineStatus(int onlineStatus) {
		if(onlineStatus==0)this.onlineStatus = onlineStatus;
		if(onlineStatus < this.onlineStatus) return;
		this.onlineStatus = onlineStatus;
	}
	
	public void setOnlineStatus(int onlineStatus, int modeType) {
		if(modeType==1) {
			if(guardRunningMode.getGuardInOut()==1 && onlineStatus==1) {
				guardRunningMode.setPlatformGuard(0, true);
			}
			this.onlineStatus = onlineStatus;
		}
	}
	public void setOnlineStatusHK(boolean isGuard, boolean isTrouble) {
		if(isGuard) this.onlineStatus = 3;
		else if(isTrouble) this.onlineStatus = 2;
		else this.onlineStatus = 1;
	}
	public void setOnlineStatusHx(int onlineStatus, int modeType) {
		//if(modeType==1) {
			if(guardRunningMode.getGuardInOut()==1 && onlineStatus==1) {
				guardRunningMode.setPlatformGuard(0, true);
			}
			this.onlineStatus = onlineStatus;
		//}
	}
	
	protected void setCurrentLightsInfo(int index, ownOutputStatusEntry.ownLightGroupStatus status) {
		int color = 6;
		if (status.getGreenStatus()){color= 3;}else if(status.getGreenFlashStatus()){color= 5;}		
		else if (status.getYellowFlashStatus()){color= 4;}else if(status.getYellowStatus()){color= 2;}
		else if (status.getRedFlashStatus()){color= 7;}else if(status.getRedStatus()){color= 1;}
		normalRunningMode.addPhase(index, color);
	}
	protected void setCurrentLightsInfoByZXJson(int index, JSONObject jsondata) {
		if(jsondata==null) return;
		int color = 6;
		if (jsondata.getIntValue("Green")==1){color= 3;}else if(jsondata.getIntValue("Green_Flash")==1){color= 5;}		
		else if (jsondata.getIntValue("Yellow_Flash")==1){color= 4;}else if(jsondata.getIntValue("Yellow")==1){color= 2;}
		else if (jsondata.getIntValue("Red_Flash")==1){color= 7;}else if(jsondata.getIntValue("Red")==1){color= 1;}
		normalRunningMode.addPhase(index, color);
	}
	protected void setGB2017LightColor(int index, int color) {
		if(normalRunningMode.getGB2017RunModeOrg(1)) {	// 黄闪
			normalRunningMode.addPhase(index, 4);
		}else if(normalRunningMode.getGB2017RunModeOrg(2)) { // 全红
			normalRunningMode.addPhase(index, 1);
		}else if(normalRunningMode.getGB2017RunModeOrg(3)) { // 灭灯
			normalRunningMode.addPhase(index, 0);
		}else {
			switch(color) {
			case 0x01: normalRunningMode.addPhase(index, 0); break;	// 灭灯
			case 0x10: normalRunningMode.addPhase(index, 1); break;	// 红灯
			case 0x11: normalRunningMode.addPhase(index, 7); break;	// 红闪
			case 0x12: normalRunningMode.addPhase(index, 7); break;	// 红闪
			case 0x20: normalRunningMode.addPhase(index, 3); break;	// 绿灯
			case 0x21: normalRunningMode.addPhase(index, 5); break;	// 绿闪
			case 0x22: normalRunningMode.addPhase(index, 5); break;	// 绿闪
			case 0x30: normalRunningMode.addPhase(index, 2); break;	// 黄灯
			case 0x31: normalRunningMode.addPhase(index, 4); break;	// 黄闪
			case 0x32: normalRunningMode.addPhase(index, 4); break;	// 黄闪
			case 0x40: normalRunningMode.addPhase(index, 4); break;	// 红黄等
			}
		}
	}
	protected int getIndexByLaneHK2020(int direction, int lane) {
		int offset=0;
		if(direction==2) {// north
			if(lane==11) offset = 1;
			if(lane==12) offset = 2;
			if(lane==13) offset = 3;
		}else if(direction==3) {// east
			if(lane==11) offset = 9;
			if(lane==12) offset = 10;
			if(lane==13) offset = 11;
		}else if(direction==4) {// south
			if(lane==11) offset = 17;
			if(lane==12) offset = 18;
			if(lane==13) offset = 19;
		}else if(direction==1) {// west
			if(lane==11) offset = 25;
			if(lane==12) offset = 26;
			if(lane==13) offset = 27;
		}
		
//		if(direction==2) offset=1;		
//		else if(direction==3) offset=9;
//		else if(direction==4) offset=17;
//		else if(direction==1) offset=25;
//		if(lane==1||lane==6||lane==5)offset+=0;	// 直
//		else if(lane==2||lane==8)offset+=1;	// 左
//		else if(lane==3)offset+=2;	// 右
//		else if(lane==7)offset+=3;	// 人行
//		else if(lane==9)offset+=6;	// 扩展
//		else if(lane==4 || lane==10)offset+=5;	// 掉头
		return offset;
	}
	protected void setCurrentLightsHK2020ByJSON(JSONArray dataobj) {
		if(dataobj==null);
		for(int i=0;i<dataobj.size();i++) {
			JSONObject obj = dataobj.getJSONObject(i);
			int dir = obj.getIntValue("dir");
			int lane = obj.getIntValue("type");
			int color = obj.getIntValue("status");
			int index = getIndexByLaneHK2020(dir, lane);
			
			setCurrentLightsHK2020(index, color);
		}
	}
	protected void setCurrentLightsHK2020(int index, int lightdata) {
		int color = 6;
		if(lightdata==1)color = 3; else if(lightdata==4) color = 5;
		else if(lightdata==3)color = 2; else if(lightdata==3) color = 4;
		else if(lightdata==2)color = 1; 
		normalRunningMode.addPhase(index, color);
	}
	protected void setCurrentLightsJariInfoByZXJson(int index, String lightdata) {
		if(lightdata==null) return;
		int color = 6;
		if("Green".equals(lightdata))color = 3; else if("GreenFlash".equals(lightdata)) color = 5;
		else if("Yellow".equals(lightdata))color = 2; else if("YellowFlash".equals(lightdata)) color = 4;
		else if("Red".equals(lightdata))color = 1; else if("RedFlash".equals(lightdata)) color = 7;
		//normalRunningMode.addPhaseJari(index, color);
		normalRunningMode.addPhaseFlashLogic3(index, color, guardRunningMode.getGuardDrectionByStr());
	}
	
	protected void setCurrentLightsInfoHisenseByZXJson(int index, String lightdata) {
		if(lightdata==null) return;
		int color = 6;
		if("Green".equals(lightdata))color = 3; else if("GreenFlash".equals(lightdata)) color = 5;
		else if("Yellow".equals(lightdata))color = 2; else if("YellowFlash".equals(lightdata)) color = 4;
		else if("Red".equals(lightdata))color = 1; else if("RedFlash".equals(lightdata)) color = 7;
		normalRunningMode.addPhaseFlashLogicHX(index, color);
	}
	
	protected void setCurrentLightsInfo4UByZXJson(int index, String lightdata) {
		if(lightdata==null) return;
		int color = 6;
		if(normalRunningMode.getCurrentScheme()==39) {
			normalRunningMode.addPhase(index, 4);
		}else if(normalRunningMode.getCurrentScheme()==40) {
			normalRunningMode.addPhase(index, 6);
		}else {
			if("G".equals(lightdata))color = 3; else if("GF".equals(lightdata)) color = 5;
			else if("Y".equals(lightdata))color = 2; else if("YF".equals(lightdata)) color = 4;
			else if("R".equals(lightdata))color = 1; else if("RF".equals(lightdata)) color = 7;
			if(normalRunningMode.getU3U4ControlModeValue()==-1)
				normalRunningMode.addPhase(index, color);
			else {
				normalRunningMode.addPhaseFalshLogic2(index, color);
				//normalRunningMode.addPhase(index, color);
			}
		}
	}
//	protected void setCurrentLightsInfo4UByZXJson2(int index, String lightdata) {
//		if(lightdata==null) return;
//		int color = 6;
//		if("G".equals(lightdata))color = 3; else if("GF".equals(lightdata)) color = 5;
//		else if("Y".equals(lightdata))color = 2; else if("YF".equals(lightdata)) color = 4;
//		else if("R".equals(lightdata))color = 1; else if("RF".equals(lightdata)) color = 7;
//		normalRunningMode.addPhaseJari(index, color);
//		//public void addPhaseJari(int index, int color) {
//	}
	protected boolean checkCurrentFlash4U(JSONObject curobj) {
		if(checkDirectionFlash4U(curobj.getJSONObject("N"))) return true;
		if(checkDirectionFlash4U(curobj.getJSONObject("E"))) return true;
		if(checkDirectionFlash4U(curobj.getJSONObject("S"))) return true;
		if(checkDirectionFlash4U(curobj.getJSONObject("W"))) return true;
		return false;
	}
	protected boolean checkDirectionFlash4U(JSONObject direction4U) {
		if(checkFlash4U(direction4U.getString("Go"))) return true;
		if(checkFlash4U(direction4U.getString("Left"))) return true;
		if(checkFlash4U(direction4U.getString("Right"))) return true;
		return false;
	}
	protected boolean checkFlash4U(String lightdata) {
		if("GF".equals(lightdata)) return true;
		if("YF".equals(lightdata)) return true;
		if("RF".equals(lightdata)) return true;
		return false;
	}
	
	public ChannelsUnit getChannelItemByChanIdx(int idx, int sigid) {
		if(allchannels==null) if(initAllChannels(sigid)==0) {
			System.out.println("[WARN]2017 REALTIME:allchannels==null");
			return null;
		}
		if(resetAllChannels) {
			resetAllChannels = false;
			if(initAllChannels(sigid)==0) {
				System.out.println("[WARN]2017 REALTIME:initAllChannels(sigid)==0");
				return null;
			}
		}
		if(idx<1 || idx>32) {
			System.out.println("[WARN]2017 REALTIME:idx is over range[1,32], cur="+idx);
			return null;
		}
		return allchannels[idx-1];
	}
	public void resetAllChannels() {
		resetAllChannels = true;
	}
	protected int initAllChannels(int sigid) {
		try {
			LightGroupsAction lightgroup = new LightGroupsAction();
			List<Signallights> allLights = lightgroup.findAllLightsBySigid(sigid);
			if(allLights==null) {
				System.out.println("initAllChannels allLights is null");
				return 0;
			}
			allchannels = new ChannelsUnit[32];
			//System.out.println("read all channels size="+allLights.size());
			for(int i=0;i<allLights.size();i++) {
				Signallights item = allLights.get(i);
				int idx = item.getSeq().intValue(); //System.out.println("[LightGroup]"+sigid+" "+item.getSignal().getIp() +" step1 direction="+item.getDirection()+" light="+item.getLights()+" seq="+item.getSeq().intValue());
				if(item.getDirection()==null) continue;
				if("".equals(item.getDirection())) continue;
				if(item.getLights()==null) continue;
				if("".equals(item.getLights())) continue;
				int direction = Integer.parseInt(item.getDirection(),16);
				int light = Integer.parseInt(item.getLights(),16);
				if(idx<1 || idx>32) continue;
				ChannelsUnit unit = new ChannelsUnit();
				unit.direction = direction;
				unit.lane = light;
				allchannels[idx-1] = unit; //System.out.println("[LightGroup]"+sigid+" step2 direction="+item.getDirection()+" light="+item.getLights()+" seq="+item.getSeq().intValue());
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return 1;
	}
	private ChannelsUnit[] allchannels = null;
	private Boolean resetAllChannels = false;
	// 保存通道设置
	class ChannelsUnit{
		public int direction;	// 1=north, 4=east, 7=south, A=west
		public int lane;		// 1=go,2=left,3=right,4=person1,5=bicycle,6=turnback,7=person2,8=extend
		
		public int getIndex() {
			if(direction == 1) return lane;
			if(direction == 4) return 8+lane;
			if(direction == 7) return 16+lane;
			if(direction ==10) return 24+lane;
			return 0;
		}
	}
}
