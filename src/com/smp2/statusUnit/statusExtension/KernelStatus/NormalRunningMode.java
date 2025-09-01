package com.smp2.statusUnit.statusExtension.KernelStatus;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Vector;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.smp2.statusUnit.statusExtension.KernelStatus.NormalMode.PhaseItem;
import com.smp2.statusUnit.statusExtension.KernelStatus.NormalMode.SchemeInvalidGreenTimeInfo;

public class NormalRunningMode {
	private static Object _sync = new Object();
	private static Object _sync2_hx = new Object();
	public NormalRunningMode() {
		
	}
		
	public int getCurrentPhase() {
		return currentPhase;
	}
	public void setCurrentPhase(int currentPhase) {
		this.currentPhase = currentPhase;
	}
	public void setCurrentPhaseJari(int currentPhase) {
		if(this.currentPhase!=currentPhase) resetCountUp();
		this.currentPhase = currentPhase;
	}
	protected void addCurrentPhase(int value) {
		if(this.currentPhaseArr==null) return;
		this.currentPhaseArr.add(value);
	}
	public int getCurrentScheme() {
		return currentScheme;
	}
	public void setCurrentScheme(int currentScheme) {
		this.currentScheme = currentScheme;
	}
	public int getCurrentDayplan() {
		return currentDayplan;
	}
	public void setCurrentDayplan(int currentDayplan) {
		this.currentDayplan = currentDayplan;
	}
	public int getCurrentDayplanItem() {
		return currentDayplanItem;
	}
	public void setCurrentDayplanItem(int currentDayplanItem) {
		this.currentDayplanItem = currentDayplanItem;
	}
	public int getCurrentScheduleMode() {
		return currentScheduleMode;
	}
	public void setCurrentScheduleMode(int currentScheduleMode) {
		this.currentScheduleMode = currentScheduleMode;
	}
	public int getNormalModeType() {
		return normalModeType;
	}
	public void setNormalModeType(int normalModeType) {
		this.normalModeType = normalModeType;
	}
	public int getControlModeType() {
		return controlModeType;
	}
	public void setControlModeJariType(String mode) {
		if("AutoControl".equals(mode)) {
			this.normalModeType = 1;
			this.modeCurItem = 1;
		}else if("OffControl".equals(mode)) {
			this.normalModeType = 1;
			this.modeCurItem = 6;		
		}else if("FlashControl".equals(mode)) {
			this.normalModeType = 1;
			this.modeCurItem = 7;
		}else if("AllRedControl".equals(mode)) {
			this.normalModeType = 1;
			this.modeCurItem = 8;
		}else if("CenterHandleControl".equals(mode)) {
			this.normalModeType = 2;
			this.modeCurItem = 4;
		}else if("Sensing".equals(mode)) {	// 感应
			this.normalModeType = 1;
			this.modeCurItem = 2;
		}else if("Pedestrian".equals(mode)) {
			this.normalModeType = 1;
			this.modeCurItem = 10;
		}else if("SingleAdaption".equals(mode)) {
			this.normalModeType = 1;
			this.modeCurItem = 5;
		}else if("BusPriority".equals(mode)) {
			this.normalModeType = 3;
			this.modeCurItem = 1;
		}else if("SystemOptimize".equals(mode)) {
			this.normalModeType = 1;
			this.modeCurItem = 4;
		}else if("LineCoordination".equals(mode)) {
			this.normalModeType = 1;
			this.modeCurItem = 3;
		}else if("AdaptionCoordination".equals(mode)) {
			this.normalModeType = 1;
			this.modeCurItem = 9;
		}
	}
	public void setControlModeType(int controlModeType) {
		this.controlModeType = controlModeType;
	}
	public int getCountdown() {
		return countdown;
	}
	public void setCountdown(int countdown) {
		if(countdown==0) return;
//		if(this.countdown==0) {
		if(countdown!=-1)this.countdown = countdown;
		this.countdownDate = new Date();
//		}else if(countdown<this.countdown) {
//			this.countdown = countdown;
//			this.countdownDate = new Date();
//		}
	}
	public void setCountDown2017(int countdown) {
		// 特殊模式, 设置countdown为-1, 更新countdown date
		switch(gb2017_runMode_org) {
		case 0x026: //gb2017_runMode="本地黄闪"; ret = 3; break;
		case 0x027: //gb2017_runMode="本地全红"; ret = 3; break;	
		case 0x029: //gb2017_runMode="本地驻相"; ret = 3; break;
		case 0x040: //gb2017_runMode="遥控控制"; ret = 3;break;
		case 0x041: //gb2017_runMode="遥控全红"; ret = 3;break;
		case 0x042: //gb2017_runMode="遥控黄闪"; ret = 3;break;
		case 0x016: //gb2017_runMode="中心全红"; ret = 4;break;
		case 0x017: //gb2017_runMode="中心黄闪"; ret = 4;break;
		case 0x019: //gb2017_runMode="中心驻相"; ret = 4;break;
		case 0x01A: //gb2017_runMode="中心关灯"; ret = 4;break;		
		case 0x015: //gb2017_runMode="中心手动控制"; ret = 4;break;
		case 0x025: //gb2017_runMode="本地手动控制"; ret = 3;break;
		case 0x030: //gb2017_runMode="特殊控制"; break;
		case 0x031: //gb2017_runMode="黄闪控制"; break;
		case 0x032: //gb2017_runMode="全红控制"; break;
		case 0x033: //gb2017_runMode="关灯控制"; break;		
			if(this.countdown!=-1) this.countdown=-1;
			this.countdownDate = new Date();
			break;
//		case 0x02A: gb2017_runMode="本地协调感应"; break;
//		case 0x043: gb2017_runMode="遥控步进"; ret = 3;break;
//		case 0x028: //gb2017_runMode="本地步进"; ret = 3; break;
//		case 0x018: gb2017_runMode="中心步进"; ret = 4;break;
//
//		case 0x01B: gb2017_runMode="指定阶段"; ret = 4;break;
//		case 0x01C: gb2017_runMode="单灯测试"; break;
//		case 0x010: gb2017_runMode="中心控制"; break;
//		case 0x011: gb2017_runMode="中心控制日计划"; break;
//		case 0x012: gb2017_runMode="中心优化控制"; break;
//		case 0x013: gb2017_runMode="中心协调控制"; break;
//		case 0x014: gb2017_runMode="中心自适应控制"; break;
//		
//		case 0x020: gb2017_runMode="本地控制"; break;
//		case 0x021: gb2017_runMode="本地定周期控制"; break;
//		case 0x022: gb2017_runMode="本地感应控制"; break;
//		case 0x023: gb2017_runMode="本地协调控制"; break;
//		case 0x024: gb2017_runMode="本地自适应控制"; break;

		default: setCountdown(countdown); break;
		}
		// 非特殊模式, 正常设置countdown
	}
	public void setCountdownHK2020(JSONArray phases) {
		if(phases==null) return;
		findCountdown(phases);
		this.countdownDate = new Date();
	}
	protected int findCountdown(JSONArray phases) {
		int countdownG = 0, beFlashG=0;
		int countdownY = 0, beFlashY=0;
		int countdownR = 0;

		for(int i=0;i<phases.size();i++) {
			JSONObject obj = phases.getJSONObject(i);
			int status= obj.getIntValue("status");
			int countdwn = obj.getIntValue("countdown");
			if(status==1 || status==4) { // Green
				if(countdwn>countdownG) {
					countdownG = countdwn;
					if(status==1) beFlashG=0;
					else beFlashG=1;
				}
			}else if(status==3 || status==5) {
				if(countdwn>countdownY) {
					countdownY = countdwn;
				}
				if(status==3)beFlashY=0;
				else beFlashY=1;
			}else if(status==2) {
				if(countdwn>countdownR) {
					countdownR = countdwn;
				}
			}
		}
		if(countdownG>0) {
			this.countdown = countdownG;
			if(beFlashG==0)this.currentcolor=1;
			else this.currentcolor=4;
		}else if(countdownY>0) {
			this.countdown=countdownY;
			if(beFlashY==0)this.currentcolor=2;
			else this.currentcolor=5;
		}else {
			this.countdown=countdownR;
			this.currentcolor=3;
		}
		return 1;
	}
	public int getCurrentcolor() {
		return currentcolor;
	}
	public void setCurrentcolor(int currentcolor) {
		this.currentcolor = currentcolor;
	}
	protected void resetCountUp() {
		this.countupDate = new Date();
		this.countup=0;
	}
	// 0=off, 1=green, 2=yellow, 3=red, 4=greenflash, 5=yellowflash, 6=redflash
	public void setCurrentcolor(String colorstr) {
		if("Green".equals(colorstr)) {
			if(this.currentcolor!=1) resetCountUp();
			this.currentcolor=1;
		}
		else if("Red".equals(colorstr)) {
			if(this.currentcolor!=3) resetCountUp();
			this.currentcolor=3;
		}
		else if("Yellow".equals(colorstr)) {
			if(this.currentcolor!=2) resetCountUp();
			this.currentcolor=2;
		}
		else this.currentcolor=0;
	}
	public void setCountDownColorHLYY(String color, boolean beCycleStart) {
		if(beCycleStart)resetCountUp();
		switch(color) {
		case "G": this.currentcolor=1; break;
		case "GF": this.currentcolor=4; break;
		case "Y": this.currentcolor=2; break;
		case "YF": this.currentcolor=5; break;
		case "R": this.currentcolor=3; break;
		case "RF": this.currentcolor=7;	break;
		default:
			break;
		}
	}
	public void setCurrentColorGB2017(int color, int transistorStage) {
		if(color == 0x20) {
			if(this.currentcolor!=1) resetCountUp();
			this.currentcolor=1;
		}else if(color==0x30) {
			if(transistorStage==1) {
				//if(this.currentcolor!=4) resetCountUp();
				this.currentcolor=4;
			}else if(transistorStage==2) {
				if(this.currentcolor!=2) resetCountUp();
				this.currentcolor=2;
			}
			else this.currentcolor=0;
		}else this.currentcolor=0;
//		if(color==0x20) {	// 绿
//			if(this.currentcolor!=1) resetCountUp();
//			this.currentcolor=1;
//		}
//		else if(color==0x21 || color==0x22) {	// 绿
//			if(this.currentcolor!=4) resetCountUp();
//			this.currentcolor=4;
//		}
//		else if(color==0x30) {	// 黄
//			if(this.currentcolor!=2) resetCountUp();
//			this.currentcolor=2;
//		}
//		else if(color==0x31||color==0x32) {	// 黄闪
//			if(this.currentcolor!=5) resetCountUp();
//			this.currentcolor=5;
//		}
//		else if(color==0x10) {	// 红
//			if(this.currentcolor!=3) resetCountUp();
//			this.currentcolor=3;
//		}
//		else if(color==0x11||color==0x12) {	// 红闪
//			if(this.currentcolor!=7) resetCountUp();
//			this.currentcolor=7;
//		}
//		else this.currentcolor=0;
	}
	public void setCurrentcolor4U(String colorstr) {
		if("G".equals(colorstr)) {
			if(this.currentcolor!=1) resetCountUp();
			this.currentcolor=1;
		}
		else if("GF".equals(colorstr)) {
			if(this.currentcolor!=4) resetCountUp();
			this.currentcolor=4;
		}
		else if("Y".equals(colorstr)) {
			if(this.currentcolor!=2) resetCountUp();
			this.currentcolor=2;
		}
		else if("YF".equals(colorstr)) {
			if(this.currentcolor!=5) resetCountUp();
			this.currentcolor=5;
		}
		else if("R".equals(colorstr)) {
			if(this.currentcolor!=3) resetCountUp();
			this.currentcolor=3;
		}
		else if("RF".equals(colorstr)) {
			if(this.currentcolor!=7) resetCountUp();
			this.currentcolor=7;
		}
		else this.currentcolor=0;
	}
	public int getTimediff() {
		return timediff;
	}
	public void setTimediff(int timediff) {
		this.timediff = timediff;
	}

	public int getCurrentPhaseTotalItems() {
		return currentPhaseTotalItems;
	}


	public void setCurrentPhaseTotalItems(int currentPhaseTotalItems) {
		this.currentPhaseTotalItems = currentPhaseTotalItems;
	}


	public int getCurrentDayplanTotalItems() {
		return currentDayplanTotalItems;
	}


	public int getCurrentStrategyNo() {
		return currentStrategyNo;
	}

	public void setCurrentStrategyNo(int currentStrategyNo) {
		this.currentStrategyNo = currentStrategyNo;
	}

	public int getModeCurItem() {
		return modeCurItem;
	}

	public void setModeCurItem(int modeCurItem) {
		this.modeCurItem = modeCurItem;
	}

	public void setCurrentDayplanTotalItems(int currentDayplanTotalItems) {
		this.currentDayplanTotalItems = currentDayplanTotalItems;
	}
	public void setInvalidGreenTimeByPhasesGB2017(JSONObject params) throws Exception {
		schemeInvalidGreentimeInfo.setDataPhaseGreenLosingGB2017(params);
	}
	public void setInvalidGreenTimeByChannelsGB2017(JSONObject params) throws Exception{
		schemeInvalidGreentimeInfo.setDataChannelGreenLosingGB2017(params);
	}
	public void setInvalidGreenTimeByPhases(JSONObject params) throws Exception {
		schemeInvalidGreentimeInfo.setData5U(params, this.currentPhaseTotalItems);
	}
	public void setInvalidGreenTimeByChannels(JSONObject params) throws Exception{
		schemeInvalidGreentimeInfo.setChannelData5U(params, this.currentPhaseTotalItems);
	}
	public void resetCurrentPhaseInfo() {
		if(phases.size()==64) return;
		synchronized(_sync) {
			phases.clear();
			phases.setSize(64);
		}
	}
	public void addPhase(int index, int color) {
		if(index<=0 || index>64) return;
		synchronized(_sync) {
			PhaseItem item = new PhaseItem();
			item.channelNum=index;
			item.color=color;
			item.lastcolor = color;
			phases.set(index-1, item);
		}
	}
	protected int JariFlashStatus(int last_color, int current_color) {
		int color=0;	// 灭灯
		if(last_color==6) color=current_color;
		else if(current_color==6) color=last_color;
		if(color==3) return 5;	// 黄闪
		if(color==2) return 4;  // 绿闪
		if(color==1) return 7;	// 红闪
		return color;
	}
	protected int FlashStatus2(int current_realcolor, int current_color) {		
		if(current_realcolor==5 && current_color==3) return current_realcolor;
		if(current_realcolor==4 && current_color==2) return current_realcolor;
		if(current_realcolor==7 && current_color==1) return current_realcolor;
//		if(current_realcolor==6) {
//			if(current_color==3) return 5;
//			if(current_color==2) return 4;
//			if(current_color==1) return 7;
//		}
		return current_color;
	}
	protected int getRealLightStatus(int last_color, int current_color) {
		if(last_color!=current_color) {
			if(last_color==6 || current_color==6) {	// 返回的是灭灯
				return JariFlashStatus(last_color, current_color);
			}
		}
		return current_color;
	}
	protected int getRealLightStatus2(int last_color, int current_color, int last_realcolor) {
		if(last_color!=current_color) {
			if(current_color==6) {//last_color==6 || 返回的是灭灯
				// 如果上一个灯色是闪烁，此处应该返回灭灯，避免灭灯导致一直错误的显示闪烁
				if(last_color == 4 || last_color == 5 || last_color == 7) return 6;
			//if(last_color==6) {
				return JariFlashStatus(last_color, current_color);
			}
			return FlashStatus2(last_realcolor, current_color);
		}
		return current_color;
	}
	public void addPhaseJari(int index, int color) {
		if(index<=0 || index>64) return;
		PhaseItem lastitem = phases.get(index-1);
		if(lastitem==null) {
			PhaseItem item = new PhaseItem();
			item.channelNum=index;
			item.color=color;
			item.lastcolor = color;
			phases.set(index-1, item);
		}else {
			PhaseItem item = new PhaseItem();
			item.channelNum=index;
			item.color=getRealLightStatus(lastitem.lastcolor, color);
			item.lastcolor = color;
			phases.set(index-1, item);
		}
	}
	protected int getGuardDirColor(int color, int currentcolor, String guardstr) {
		//if("Red".equals(guardstr)) return 1;
		if("Off".equals(guardstr)) return currentcolor;
		//if("YF".equals(guardstr)) return 4;
		return color;
	}
	protected int getGuardDirColor(int color, String guardstr) {
		if("Red".equals(guardstr)) return 1;
		if("Off".equals(guardstr)) return 6;
		if("YF".equals(guardstr)) return 4;
		return color;
	}
	public void addPhaseFlashLogic3(int index, int color, String guardstr) {
		if(index<=0 || index>64) return;
		PhaseItem lastitem = phases.get(index-1);
		if(lastitem==null) {
			PhaseItem item = new PhaseItem();
			item.channelNum=index;
			item.color=getGuardDirColor(color, color, guardstr);
			item.lastcolor = color;
			phases.set(index-1, item);
		}else {
			PhaseItem item = new PhaseItem();
			item.channelNum=index;
			item.color=getRealLightStatus2(lastitem.lastcolor, color, lastitem.color);
			item.color=getGuardDirColor(item.color, color, guardstr);
			item.lastcolor = color;
			phases.set(index-1, item);
		}
	}
	// 当当前灭时检查是不是闪，当前是亮，不设定为闪
	public void addPhaseFalshLogic2(int index, int color) {
		if(index<=0 || index>64) return;
		PhaseItem lastitem = phases.get(index-1);
		if(lastitem==null) {
			PhaseItem item = new PhaseItem();
			item.channelNum=index;
			item.color=color;
			item.lastcolor = color;
			phases.set(index-1, item);
		}else {
			PhaseItem item = new PhaseItem();
			item.channelNum=index;
			item.color=getRealLightStatus2(lastitem.lastcolor, color, lastitem.color);
			item.lastcolor = color;
			phases.set(index-1, item);
		}
	}
	
	public void addPhaseFlashLogicHX(int index, int color) {
		if(index<=0 || index>64) return;
		PhaseItem lastitem = phases.get(index-1);
		if(lastitem==null) {
			PhaseItem item = new PhaseItem();
			item.channelNum=index;
			item.color=color;
			item.lastcolor = color;
			item.lasttime = new Date();
			phases.set(index-1, item);
		}else {
			Date now = new Date();
			long diff = now.getTime()-lastitem.lasttime.getTime();
			if(diff>0 && diff<600) {
				PhaseItem item = new PhaseItem();
				item.channelNum=index;
				item.color=FlashStatus(lastitem.lastcolor, color);
				item.lastcolor = color;
				item.lasttime = new Date();
				phases.set(index-1, item);	
			}else {
				PhaseItem item = new PhaseItem();
				item.channelNum=index;
				item.color=color;
				item.lastcolor = color;
				item.lasttime = new Date();
				phases.set(index-1, item);				
			}
		}
	}
	
	protected int FlashStatus(int color1, int color2) {
		//if(color1!=6 && color2!=6) return color2;
		if(color1==6) {
			if(color2==3) return 5;
			if(color2==2) return 4;
			if(color2==1) return 7;
		}else if(color2==6) {
			if(color1==3) return 5;
			if(color1==2) return 4;
			if(color1==1) return 7;
		}
		return color2;
	}

	public int getCurrentStageTableNoGB2007() {
		return currentStageTableNoGB2007;
	}

	public void setCurrentStageTableNoGB2007(int currentStageTableNoGB2007) {
		this.currentStageTableNoGB2007 = currentStageTableNoGB2007;
	}
	
	private int currentStageTableNoGB2007;
	private int currentPhase;
	private ArrayList<Integer> currentPhaseArr = new ArrayList<Integer>();
	private int currentPhaseTime;
	private int currentPhaseTotalItems;
	private int currentScheme;
	private int currentStrategyNo;
	private int currentDayplan;
	private int currentDayplanTotalItems;
	private int currentDayplanItem;
	private int currentScheduleMode;
	private int normalModeType;	// Timer, Greenband, Sensor
	private int modeCurItem;
	private int controlModeType;
	private int countdown;
	private int countup=-1;
	private int currentcolor;
	private int currentCycle;
	private int remainsCycle;
	
	private int timediff;
	private Date countdownDate;
	private Date countupDate;
	private Vector<PhaseItem> phases=new Vector<PhaseItem>();
	public SchemeInvalidGreenTimeInfo schemeInvalidGreentimeInfo = new SchemeInvalidGreenTimeInfo();
	private int yellowtime;
	private int allredtime;
	// 3U-4U spec
	private String U3U4ControlMode="";
	private int U3U4ControlModeValue=-1;
	private int U3U4DataSource=1;
	public int getU3U4DataSource() {
		return U3U4DataSource;
	}

	public void setU3U4DataSource(int u3u4DataSource) {
		U3U4DataSource = u3u4DataSource;
	}

	public int getU3U4ControlModeValue() {
		return U3U4ControlModeValue;
	}

	public int getCurrentPhaseTime() {
		return currentPhaseTime;
	}

	public void setCurrentPhaseTime(int currentPhaseTime) {
		this.currentPhaseTime = currentPhaseTime;
	}

	// GB2017 spec
	private String gb2017_runMode="";
	private int gb2017_runMode_org = 0;
	private int countDown_period=0;
	private int curScheduleNo=0;
	private int remoteControlAddr = 0;// 遥控器地址
	private int controlPanelNo = 0;	  // 控制面板号
	private int basePeriodCount = 0;  // 基准周期计数器
	private int flag_IsAdjusting = 0;
	
	public boolean getGB2017RunModeOrg(int mode) {
		switch(mode) {
		case 1:	// 黄闪
			if(gb2017_runMode_org==0x026 || gb2017_runMode_org==0x042 || gb2017_runMode_org==0x017 || gb2017_runMode_org==0x031) return true;
			break;
		case 2: // 全红
			if(gb2017_runMode_org==0x027 || gb2017_runMode_org==0x041 || gb2017_runMode_org==0x016 || gb2017_runMode_org==0x032) return true;
			break;
		case 3: // 灭灯
			if(gb2017_runMode_org==0x01A || gb2017_runMode_org==0x033) return true;
			break;
		}
		return false;
	}
	public String getRemoteControlInfo() {
		switch(this.controlPanelNo) {
		case 1: return "东西左转";
		case 2: return "东西直行";
		case 3: return "东西右转";
		case 4: return "东西直右";
		case 5: return "南北左转";
		case 6: return "南北直行";
		case 7: return "南北右转";
		case 8: return "南北直右";
		case 9: return "东向全放";
		case 10: return "西向全放";
		case 11: return "南向全放";
		case 12: return "北向全放";
		default: return "";
		}
	}
	public void setFlagIsAdjusting(int flag) {
		this.flag_IsAdjusting = flag;
	}
	public void setBasePeriodCount(int period) {
		this.basePeriodCount = period;
	}
	public void setRemoteControlAddr(int addr) {
		this.remoteControlAddr = addr;
	}
	public void setCountDownPeriod(int countdown) {
		this.countDown_period = countdown;
	}
	public void setControlPanelNo(int controlNo) {
		this.controlPanelNo = controlNo;
	}
	public void setCurScheduleNo(int scheduleno) {
		this.curScheduleNo = scheduleno;
	}
	public String getCurScheduleNo() {
		return String.valueOf(this.curScheduleNo);
	}
	public int setGB2017RunMode(int runmode) {
		int ret = 1;
		gb2017_runMode_org = runmode;
		switch(runmode) {
		case 0x026: gb2017_runMode="本地黄闪"; ret = 3; break;
		case 0x027: gb2017_runMode="本地全红"; ret = 3; break;
		case 0x028: gb2017_runMode="本地步进"; ret = 3; break;
		case 0x029: gb2017_runMode="本地驻相"; ret = 3; break;
		case 0x02A: gb2017_runMode="本地协调感应"; break;
		case 0x040: gb2017_runMode="遥控控制"; ret = 3;break;
		case 0x041: gb2017_runMode="遥控全红"; ret = 3;break;
		case 0x042: gb2017_runMode="遥控黄闪"; ret = 3;break;
		case 0x043: gb2017_runMode="遥控步进"; ret = 3;break;
		case 0x016: gb2017_runMode="中心全红"; ret = 4;break;
		case 0x017: gb2017_runMode="中心黄闪"; ret = 4;break;
		case 0x018: gb2017_runMode="中心步进"; ret = 4;break;
		case 0x019: gb2017_runMode="中心驻相"; ret = 4;break;
		case 0x01A: gb2017_runMode="中心关灯"; ret = 4;break;
		case 0x01B: gb2017_runMode="指定阶段"; ret = 4;break;
		case 0x01C: gb2017_runMode="单灯测试"; break;
		case 0x010: gb2017_runMode="中心控制"; break;
		case 0x011: gb2017_runMode="中心控制日计划"; break;
		case 0x012: gb2017_runMode="中心优化控制"; break;
		case 0x013: gb2017_runMode="中心协调控制"; break;
		case 0x014: gb2017_runMode="中心自适应控制"; break;
		case 0x015: gb2017_runMode="中心手动控制"; ret = 4;break;
		case 0x020: gb2017_runMode="本地控制"; break;
		case 0x021: gb2017_runMode="本地定周期控制"; break;
		case 0x022: gb2017_runMode="本地感应控制"; break;
		case 0x023: gb2017_runMode="本地协调控制"; break;
		case 0x024: gb2017_runMode="本地自适应控制"; break;
		case 0x025: gb2017_runMode="本地手动控制"; ret = 3;break;
		case 0x030: gb2017_runMode="特殊控制"; break;
		case 0x031: gb2017_runMode="黄闪控制"; break;
		case 0x032: gb2017_runMode="全红控制"; break;
		case 0x033: gb2017_runMode="关灯控制"; break;
		default: gb2017_runMode="未知控制"; break;
		}
		return ret;
	}
	// HK spec
	private String hkControlMode="";
	private String hkControlType="";
	private String hkCurrentSchemeName="";
	private int hkCurrentCycle=0;
	private int hkCurrentGreenTime=0;
	// interface
	public void setHKGreenInfo(JSONArray phaseArray, int currentPhase) {
		hkCurrentCycle = 0;
		for(int i=0;i<phaseArray.size();i++) {
			hkCurrentCycle += phaseArray.getJSONObject(i).getIntValue("Time");
			if(i+1 == currentPhase) {
				hkCurrentGreenTime = phaseArray.getJSONObject(i).getIntValue("Time");
			}
		}
	}
	
	public void set3U4UControlMode(int mode) {
		U3U4ControlModeValue = mode;
		if(mode == 16)U3U4ControlMode="强制状态";
		else if(mode == 1)U3U4ControlMode="行人单时段";
		else if(mode == 2)U3U4ControlMode="行人多时段";
		else if(mode == 3)U3U4ControlMode="半感应";
		else if(mode == 4)U3U4ControlMode="全感应";
		else if(mode == 5)U3U4ControlMode="单时段两相位";
		else if(mode == 6)U3U4ControlMode="单时段多相位";
		else if(mode == 7)U3U4ControlMode="多时段两相位";
		else if(mode == 8)U3U4ControlMode="多时段多相位";
		else if(mode == 9)U3U4ControlMode="区域协调控制";
		else if(mode == 10)U3U4ControlMode="无线缆协调";
		else if(mode == 11)U3U4ControlMode="线协调";
		else if(mode == 12)U3U4ControlMode="自适应";
		else if(mode == 13)U3U4ControlMode="火车轻轨";
		else if(mode == 14)U3U4ControlMode="BRT优先";
		else if(mode == 15)U3U4ControlMode="行人请求";
		else if(mode == 39)U3U4ControlMode="黄闪";
		else if(mode == 40)U3U4ControlMode="灭灯";
		else if(mode == -1) {
			U3U4ControlModeValue=8;
			U3U4ControlMode="[定时]";
		}
		else U3U4ControlMode="";
		//else if(mode == 7)U3U4ControlMode="多时段两相位";
	}
	public void set3U4UControlMode(int mode, int guardtype) {
		U3U4ControlModeValue = mode;
		if(mode == 16) {
			String guardstr="";
			switch(guardtype) {
//			case 1: guardstr = "-东西直"; break;
//			case 2: guardstr = "南北直"; break;
//			case 3: guardstr = "东西左"; break;
//			case 4: guardstr = "南北左"; break;
//			case 5: guardstr = "东全放"; break;
//			case 6: guardstr = "西全放"; break;
//			case 7: guardstr = "南全放"; break;
//			case 8: guardstr = "北全放"; break;
//			case 9: guardstr = "东西右"; break;
//			case 10: guardstr = "东西直右"; break;
//			case 11: guardstr = "南北右"; break;
//			case 12: guardstr = "南北直右";break;
//			case 13: guardstr = "东西直左";break;
//			case 14: guardstr = "南北直左"; break;
			case 51: guardstr = "[黄闪]"; break;
			case 52: guardstr = "[全红]"; break;
			case 53: guardstr = "[关灯]"; break;
			case 54: guardstr = "[步进]"; break;
			case 55: guardstr = "[步进-自动退出]"; break;
			case 56: 
			case 61:
				guardstr = "[驻相]";
				break;
			}
			U3U4ControlMode="强制状态"+guardstr;
		}
		else if(mode == 1)U3U4ControlMode="行人单时段";
		else if(mode == 2)U3U4ControlMode="行人多时段";
		else if(mode == 3)U3U4ControlMode="半感应";
		else if(mode == 4)U3U4ControlMode="全感应";
		else if(mode == 5)U3U4ControlMode="单时段两相位";
		else if(mode == 6)U3U4ControlMode="单时段多相位";
		else if(mode == 7)U3U4ControlMode="多时段两相位";
		else if(mode == 8)U3U4ControlMode="多时段多相位";
		else if(mode == 9)U3U4ControlMode="区域协调控制";
		else if(mode == 10)U3U4ControlMode="无线缆协调";
		else if(mode == 11)U3U4ControlMode="线协调";
		else if(mode == 12)U3U4ControlMode="自适应";
		else if(mode == 13)U3U4ControlMode="火车轻轨";
		else if(mode == 14)U3U4ControlMode="BRT优先";
		else if(mode == 15)U3U4ControlMode="行人请求";
		else if(mode == 39)U3U4ControlMode="黄闪";
		else if(mode == 40)U3U4ControlMode="灭灯";
		else if(mode == -1) {
			U3U4ControlModeValue=8;
			U3U4ControlMode="[定时]";
		}
		else U3U4ControlMode="";
		//else if(mode == 7)U3U4ControlMode="多时段两相位";
	}
	public void setHKControlMode(String hkmode) {
		hkControlMode = hkmode;
	}
	public void setHK2020ControlMode(JSONObject hkmode) {
		if(hkmode==null) return;
		hkControlMode = getHK2020ControlMode(hkmode.getIntValue("ctrlMode"));
		hkControlType = getHK2020ControlType(hkmode.getIntValue("ctrlType"));
	}
	
	protected String getHK2020ControlMode(int mode) {
		String ret = "";
		if(mode == 0) ret = "本地时段控制";
		else if(mode == 1) ret = "关灯控制";
		else if(mode == 2) ret = "黄闪控制";
		else if(mode == 3) ret = "全红控制";
		else if(mode == 4) ret = "定周期控制";
		else if(mode == 5) ret = "协调绿波控制";
		//else if(mode == 6) ret = "关灯控制";
		else if(mode == 7) ret = "全感应控制";
		else if(mode == 8) ret = "半感应控制";
		else if(mode == 9) ret = "协调绿波全感应控制";
		else if(mode == 10) ret = "步进控制";
		else if(mode == 11) ret = "取消步进";
		else if(mode == 12) ret = "路段行人过街控制";
		else if(mode == 13) ret = "单点自适应控制";
		//else if(mode == 14) ret = "关灯控制";
		else if(mode == 15) ret = "平台动态绿波控制";
		else if(mode == 16) ret = "平台区域优化控制";
		else if(mode == 17) ret = "单点优化控制";
		return ret;
	}
	protected String getHK2020ControlType(int type) {
		String ret = "";
		if(type == 0) ret = "本地控制";
		else if(type == 1) ret = "上位机控制";
		else if(type == 2) ret = "平台控制";
		else if(type == 3) ret = "高级控制";
		else if(type == 4) ret = "按键控制";
		else if(type == 5) ret = "故障控制";
		return ret;
	}
	
	public void setHKCurrentSchemeName(String hkschname) {
		hkCurrentSchemeName = hkschname;
	}
	
	
	public int getCurrentCycle() {
		return currentCycle;
	}

	public void setCurrentCycle(int currentCycle) {
		this.currentCycle = currentCycle;
	}

	public int getRemainsCycle() {
		return remainsCycle;
	}

	public void setRemainsCycle(int remainsCycle) {
		this.remainsCycle = remainsCycle;
		this.countdownDate = new Date();
	}

	public boolean checkOvertime() {
		boolean ret = false;
		try {
			// 这里不准确，去掉这个判断，将来将严格按照信号机服务程序推送的在线离线来判断信号机在线离线
			Date now = new Date();
			if(this.countdownDate==null) return ret;
//			long diff = (now.getTime()-this.countdownDate.getTime())/1000;
//			if((int)diff < 600) ret = false;
		}catch(Exception e) {
			e.printStackTrace();
		}
		return ret;
	}
	public int getYellowtime() {
		return yellowtime;
	}

	public void setYellowtime(int yellowtime) {
		this.yellowtime = yellowtime;
	}

	public int getAllredtime() {
		return allredtime;
	}

	public void setAllredtime(int allredtime) {
		this.allredtime = allredtime;
	}

	protected int getCountDown() {
		int ret = 0;
		try {
			if(this.countdown==-1) return ret;
			Date now = new Date();
			if(this.countdownDate==null) return 0;
			long diff = (now.getTime()-this.countdownDate.getTime())/1000;
			if((int)diff > this.countdown) ret = 0;
			else ret = this.countdown - (int)diff;
		}catch(Exception e) {
			e.printStackTrace();
		}
		return ret;
	}
	
	protected int getCountUp() {
		int ret = -1;
		try {
			if(this.countup==-1) return ret;
			Date now = new Date();
			if(this.countupDate==null) return ret;
			long diff = (now.getTime()-this.countupDate.getTime())/1000;
			if((int)diff < 0) ret = 0;
			else ret = (int)diff;
		}catch(Exception e) {
			e.printStackTrace();
		}
		return ret;
	}
	
	public String getCountDownUpdateDate() {
		if(this.countdownDate==null) return "-";
		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		String ret = formatter.format(this.countdownDate);
		ret += "---";
		ret += formatter.format(new Date());
		return ret;
	}
	protected String getLightColor(int color) {
		String ret = "OFF";
		if(color==1) ret="R"; else if(color==7) ret="RF";
		else if(color==2) ret="Y"; else if(color==4) ret="YF";
		else if(color==3) ret="G"; else if(color==5) ret="GF";
		return ret;
	}
	protected String getCountDownColor() {
		if(this.currentcolor==1 || this.currentcolor==4) return "G";
		if(this.currentcolor==2 || this.currentcolor==5) return "Y";
		if(this.currentcolor==3 || this.currentcolor==6) return "R";
		return "OFF";
	}
	public void setHisenseCurrentPhase(JSONArray phaseArray) {
		if(phaseArray==null) return;
		synchronized(_sync2_hx) {
			this.currentPhaseArr.clear();
			for(int i=0;i<phaseArray.size();i++) {
				JSONObject obj = phaseArray.getJSONObject(i);
				if(obj.getInteger("IsPass")==1) {
					if(obj.getInteger("RingNo")==1) {
						setCountdown(obj.getIntValue("CountDown"));
						setCurrentcolor(obj.getString("CountDown_Color"));
						setCurrentPhase(obj.getIntValue("PhaseNo"));
						setCurrentPhaseTime(obj.getIntValue("PhaseTime"));
					}
					addCurrentPhase(obj.getIntValue("PhaseNo"));
					//break;
				}
			}
		}
	}
	public void setGB2017CurrentPhase(ArrayList<Integer> currentPhaseArr) {
		this.currentPhaseArr = currentPhaseArr;
	}
	public void setHisenseMode(String mode, String subfun) {	
		this.normalModeType = 1;
		if("其它控制".equals(mode)) this.normalModeType=51;
		else if("中心优化".equals(mode)) this.normalModeType=52;
		else if("中心手动".equals(mode)) {this.normalModeType=53;}//this.normalModeType = 2;
		else if("降级控制".equals(mode)) {this.normalModeType=54;}
		else if("手动控制".equals(mode)) {this.normalModeType=55;}//this.normalModeType = 2;
		else if("本地控制".equals(mode)) this.normalModeType=56;
		else this.normalModeType=50;
		
		if("黄闪".equals(subfun)) this.modeCurItem=1;
		else if("定周期".equals(subfun)) this.modeCurItem=2;
		else if("感应".equals(subfun)) this.modeCurItem=3;
		else if("关灯".equals(subfun)) this.modeCurItem=6;
		else if("全红".equals(subfun)) this.modeCurItem=7;
		else if("步进".equals(subfun)) this.modeCurItem=8;
		else if("系统指定方案".equals(subfun)) this.modeCurItem=0x16;
		else if("驻相".equals(subfun)) this.modeCurItem=0x27;
		else if("未知-38".equals(subfun)) {this.modeCurItem=4;}
		else this.modeCurItem=0;
	}
	
	protected HashMap<String, String> getHisenseMode(int mode, int subfun){
		HashMap<String, String> ret = new HashMap<>();
		switch(mode) {
		case 51: ret.put("mode", "其它控制"); break;
		case 52: ret.put("mode", "中心优化"); break;
		case 53: ret.put("mode", "中心手动"); break;
		case 54: ret.put("mode", "降级控制"); break;
		case 55: ret.put("mode", "手动控制"); break;
		case 56: ret.put("mode", "本地控制"); break;
		default: ret.put("mode", "未知"); break;
		}
		switch(subfun) {
		case 1: ret.put("subfun", "黄闪"); break;
		case 2: ret.put("subfun", "定周期"); break;
		case 3: ret.put("subfun", "感应"); break;
		case 4: ret.put("subfun", "指定通道控制"); break;
		case 6: ret.put("subfun", "关灯"); break;
		case 7: ret.put("subfun", "全红"); break;
		case 8: ret.put("subfun", "步进"); break;
		case 0x16: ret.put("subfun", "系统指定方案"); break;
		case 0x27: ret.put("subfun", "驻相"); break;
		default: ret.put("subfun", "未知"); break;
		}
		return ret;
	}
	protected JSONObject getModeJSONObjectDef() {
		JSONObject jsondata = new JSONObject();
		String mainFun="离线", subFun="离线";
		jsondata.put("modeCur", mainFun);
		jsondata.put("submodeCur", subFun);
		jsondata.put("modeCurEn", "offline");
		jsondata.put("submodeCur2", "offline");
		return jsondata;
	}
	public boolean isFixedCycleMode() {
		if(this.normalModeType==1 && this.modeCurItem==1) return true;
		if(this.normalModeType==1 && this.modeCurItem==3) return true;
		return false;
	}
	protected JSONObject getModeJSONObject() {
		JSONObject jsondata = new JSONObject();
		String mainFun="未知", subFun="未知";
		String mainFun2="Unknown", subFun2="Unknown";
		switch(this.normalModeType) {
        case 1:
            mainFun="自动控制"; mainFun2="AutoControl";
            if(this.modeCurItem==1) {subFun="定时";subFun2="FixTimeMode";}
            else if(this.modeCurItem==2) {subFun="感应";subFun2="SensorMode";}
            else if(this.modeCurItem==3) {subFun="绿波带";subFun2="LineCoordMode";}
            else if(this.modeCurItem==4) {subFun="区域协调";subFun2="FieldCoordMode";}
            else if(this.modeCurItem==5) {subFun="自适应";subFun2="AdapterMode";}
            else if(this.modeCurItem==6) {subFun="熄灯";subFun2="OffLightMode";}
            else if(this.modeCurItem==7) {subFun="黄闪";subFun2="YellowFlashMode";}
            else if(this.modeCurItem==8) {subFun="全红";subFun2="AllRedMode";}
            else if(this.modeCurItem==9) {subFun="线协调感应";subFun2="SensorLineCoordMode";}
            else if(this.modeCurItem==10) {subFun="行人过街";subFun2="Pedestrain";}
            break;
        case 2:
            mainFun="中心控制"; mainFun2="CenterControl";
            if(this.modeCurItem==1) {subFun="相邻满溢控制";subFun2="NearOverflowMode";}
            else if(this.modeCurItem==2) {subFun="自动特勤";subFun2="AutoGuardMode";}
            else if(this.modeCurItem==3) {subFun="手动特勤";subFun2="ManualGuardMode";}
            else if(this.modeCurItem==4) {subFun="中心手动";subFun2="CenterManulMode";}
            else if(this.modeCurItem==5) {subFun="中心驻相";subFun2="CenterStopPhaseMode";}
            break;
        case 3:
            mainFun="优先控制"; mainFun2="PriorityControl";
            if(this.modeCurItem==1) {subFun="公交优先";subFun2="BRTMode";}
            else if(this.modeCurItem==2) {subFun="火车优先";subFun2="TrainMode";}
            else if(this.modeCurItem<=16) {subFun="手持遥控";subFun2="RemoteGuardMode";}
            break;
        case 4:
            mainFun="本地手动"; mainFun2="LocalManual";
            if(this.modeCurItem==1) {subFun="指定方案控制";subFun2="FixedSchemeMode";}
            else if(this.modeCurItem==2) {subFun="指定相位控制";subFun2="FixedPhaseMode";}
            else if(this.modeCurItem==3) {subFun="触摸屏手动控制";subFun2="ScreenManualMode";}
            else if(this.modeCurItem==4) {subFun="手动控制";subFun2="ManualControlMode";}
            else if(this.modeCurItem==5) {subFun="驻相控制";subFun2="StopPhaseMode";}
            else if(this.modeCurItem==6) {subFun="单灯调试控制";subFun2="LightDebugMode";}
            break;
        case 51:
        case 52:
        case 53:
        case 54:
        case 55:
        case 56:
        	HashMap<String, String> datamap = getHisenseMode(this.normalModeType, this.modeCurItem);
        	mainFun=datamap.get("mode");
        	subFun = datamap.get("subfun");
        	break;
        }
		jsondata.put("modeCur", mainFun);
		jsondata.put("modeCurEn", mainFun2);
		jsondata.put("submodeCur", subFun);
		jsondata.put("submodeCur2", subFun2);
		return jsondata;
	}
	protected String getModeType() {
		String ret="未知";
		if(this.controlModeType==1) ret="临时调度";
		else if(this.controlModeType==2) ret="特殊时段";
		else if(this.controlModeType==3) ret="假日调度";
		else if(this.controlModeType==4) ret="周调度";
		return ret;
	}
	protected String getModeTypeEN() {
		String ret="UNKNOWN";
		if(this.controlModeType==1) ret="TempSchedule";
		else if(this.controlModeType==2) ret="SpecialSchedule";
		else if(this.controlModeType==3) ret="HolidaySchedule";
		else if(this.controlModeType==4) ret="WeekSchedule";
		return ret;
	}
	protected JSONObject getColor4DirectionDefJSONObject() {
		JSONObject jsondata = new JSONObject();
		jsondata.put("go", "");
		jsondata.put("left", "");
		jsondata.put("right", "");
		jsondata.put("person1", "");
		jsondata.put("bicycle", "");
		jsondata.put("turnback", "");
		jsondata.put("person2", "");
		jsondata.put("extend", "");
		return jsondata;
	}
	protected JSONObject getColor4DirectionJSONObject(int idx) {
		JSONObject jsondata = new JSONObject();
		//System.out.println("index="+idx+"phase size="+phases.size());
		Date now = new Date();
		if(this.countdownDate==null) {
			return getColor4DirectionDefJSONObject();
		}
		long diff = (this.countdownDate.getTime()-now.getTime())/1000;
		if((int)diff > 600) {	// 超过120s数据没有更新，返回默认状态
			return getColor4DirectionDefJSONObject();
		}
		if(phases.size()!=64) {
			return getColor4DirectionDefJSONObject();
			//return jsondata;
		}
		if(phases.get(idx-1)!=null)jsondata.put("go", getLightColor(phases.get(idx-1).color));else jsondata.put("go", "");
		if(phases.get(idx)!=null)jsondata.put("left", getLightColor(phases.get(idx).color));else jsondata.put("left", "");
		if(phases.get(idx+1)!=null)jsondata.put("right", getLightColor(phases.get(idx+1).color));else jsondata.put("right", "");
		if(phases.get(idx+2)!=null)jsondata.put("person1", getLightColor(phases.get(idx+2).color));else jsondata.put("person1", "");
		if(phases.get(idx+3)!=null)jsondata.put("bicycle", getLightColor(phases.get(idx+3).color));else jsondata.put("bicycle", "");
		if(phases.get(idx+4)!=null)jsondata.put("turnback", getLightColor(phases.get(idx+4).color));else jsondata.put("turnback", "");
		if(phases.get(idx+5)!=null)jsondata.put("person2", getLightColor(phases.get(idx+5).color));else jsondata.put("person2", "");
		if(phases.get(idx+6)!=null)jsondata.put("extend", getLightColor(phases.get(idx+6).color));else jsondata.put("extend", "");
		return jsondata;
	}
	protected JSONObject getRealtimeJSONObject() {
		JSONObject jsondata = new JSONObject();
		synchronized(_sync) {
			jsondata.put("north", getColor4DirectionJSONObject(1));
			jsondata.put("east", getColor4DirectionJSONObject(9));
			jsondata.put("south", getColor4DirectionJSONObject(17));
			jsondata.put("west", getColor4DirectionJSONObject(25));
		}
		return jsondata;
	}
	protected JSONObject getRealtimeJSONObjectDef() {
		JSONObject jsondata = new JSONObject();
		synchronized(_sync) {
			jsondata.put("north", getColor4DirectionDefJSONObject());
			jsondata.put("east", getColor4DirectionDefJSONObject());
			jsondata.put("south", getColor4DirectionDefJSONObject());
			jsondata.put("west", getColor4DirectionDefJSONObject());
		}
		return jsondata;
	}
	public JSONObject info2JSONObject() {
		JSONObject jsondata = new JSONObject();
		jsondata.put("phaseCur", currentPhase);
		synchronized(_sync2_hx) {
			jsondata.put("phaseCurArray", currentPhaseArr);
		}
		try {		
			jsondata.put("phaseTotal", currentPhaseTotalItems);
			jsondata.put("schemeCur", currentScheme);
			jsondata.put("dayplanCur", currentDayplan);
			jsondata.put("dayplanItemsCur", currentDayplanTotalItems);
			jsondata.put("dayplanItemCur", currentDayplanItem);
			jsondata.put("stageTableNo2007", getCurrentStageTableNoGB2007());
			jsondata.put("remoteControl", getRemoteControlInfo());
			jsondata.put("StrategyNoCur", getCurrentStrategyNo());
			jsondata.put("U4ControlMode", U3U4ControlMode);
			jsondata.put("U4Version", U3U4DataSource==1?"4UNew":"Old");
			jsondata.put("hkControlMode", hkControlMode);
			jsondata.put("hkControlType", hkControlType);
			jsondata.put("hkCurrentSchemeName", hkCurrentSchemeName);
			jsondata.put("hkCycle", hkCurrentCycle);
			jsondata.put("cycle", currentCycle);
			jsondata.put("hkGreenTime", hkCurrentGreenTime);
			jsondata.put("currentPhaseTimeJari", getCountdown());
			jsondata.put("currentPhaseTime", currentPhaseTime);
			jsondata.put("countdown", getCountDown());
			jsondata.put("countup", getCountUp());
			jsondata.put("countdownColor", getCountDownColor());
			jsondata.put("countdown_period", this.countDown_period);
			jsondata.put("countdownUpdateTime", getCountDownUpdateDate());
			jsondata.put("mode", getModeJSONObject());
			jsondata.put("gb2017mode", gb2017_runMode);
			jsondata.put("gb2017ScheduleNo", this.curScheduleNo);
			jsondata.put("ctrlType", getModeType());
			jsondata.put("ctrlTypeEN", getModeTypeEN());
			jsondata.put("realtime", getRealtimeJSONObject());

			jsondata.put("invalidGreenTime", schemeInvalidGreentimeInfo.info2JSONObject());
			jsondata.put("invalidGreenTimePlatform", schemeInvalidGreentimeInfo.info2JSONObject4platform(currentPhase));
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return jsondata;
	}
	public JSONObject info2JSONObjectDef() {
		JSONObject jsondata = new JSONObject();
		jsondata.put("phaseCur", 0);
		jsondata.put("phaseTotal", 0);
		jsondata.put("schemeCur", 0);
		jsondata.put("dayplanCur", 0);
		jsondata.put("dayplanItemsCur", 0);
		jsondata.put("dayplanItemCur", 0);
		jsondata.put("stageTableNo2007", 0);
		jsondata.put("U4ControlMode", "离线");
		jsondata.put("hkControlMode", "离线");
		jsondata.put("hkCurrentSchemeName", "");
		jsondata.put("hkCycle", 0);
		jsondata.put("hkGreenTime", 0);
		jsondata.put("currentPhaseTimeJari", 0);
		jsondata.put("countdown", 0);
		jsondata.put("countup", 0);
		jsondata.put("countdownColor", "");
		jsondata.put("mode", getModeJSONObjectDef());
		jsondata.put("ctrlType", "");
		jsondata.put("realtime", getRealtimeJSONObjectDef());
		try {
			jsondata.put("invalidGreenTime", "");
			jsondata.put("invalidGreenTimePlatform", schemeInvalidGreentimeInfo.info2JSONObject4platform(currentPhase));
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return jsondata;
	}
}
