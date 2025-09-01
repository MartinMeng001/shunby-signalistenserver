package com.smp2.statusUnit.statusExtension.KernelStatus.NormalMode;

import java.text.SimpleDateFormat;
import java.util.Date;

import com.alibaba.fastjson.JSONObject;
import com.smp.test.LogTestServer;

import MartinClassLibrary.GB2017.dataObject.TrafficDataDO;

public class PhaseInvalidGreenTimeInfo {
	public PhaseInvalidGreenTimeInfo(int phaseno) {
		this.phaseNo = phaseno;
		this.reset();
	}
	
	private int phaseNo;
	private boolean beUpdated = false;
	public int invalidGreenTime;
	public int greentime;
	public int greenratio;
	public int period;
	private channelInvalidGreenTimeInfo defInvalidInfo = new channelInvalidGreenTimeInfo();
	public channelInvalidGreenTimeInfo eastInvalidInfo = new channelInvalidGreenTimeInfo();
	public channelInvalidGreenTimeInfo westInvalidInfo = new channelInvalidGreenTimeInfo();
	public channelInvalidGreenTimeInfo southInvalidInfo = new channelInvalidGreenTimeInfo();
	public channelInvalidGreenTimeInfo northInvalidInfo = new channelInvalidGreenTimeInfo();
	public Date time4GreenInfo;
	public void reset() {
		this.invalidGreenTime = 0;
		this.greenratio=0;
		this.period=0;
		this.time4GreenInfo = new Date();
		this.eastInvalidInfo.reset();
		this.westInvalidInfo.reset();
		this.southInvalidInfo.reset();
		this.northInvalidInfo.reset();
	}
	public int getPhaseNo() {
		return this.phaseNo;
	}
	public void setDataGB2017(int phase, TrafficDataDO trafficData) {
		if(this.phaseNo!=phase) return;
		beUpdated = true;
		this.eastInvalidInfo.invalidBicycle = 0;	
		this.eastInvalidInfo.invalidTurnback = 0;//subitem.getJSONObject("East").getIntValue("TurnRound");
		this.eastInvalidInfo.invalidTurnRight = trafficData.getGreenLosingByKey(String.format("%d.east.right", phaseNo));//subitem.getJSONObject("East").getIntValue("TurnRight");
		this.eastInvalidInfo.invalidPerson2 = 0;//subitem.getJSONObject("East").getIntValue("Extend1");
		this.eastInvalidInfo.invalidTurnLeft = trafficData.getGreenLosingByKey(String.format("%d.east.left", phaseNo));//subitem.getJSONObject("East").getIntValue("TurnLeft");
		this.eastInvalidInfo.invalidPerson1 = 0;//subitem.getJSONObject("East").getIntValue("Sidewalk");
		this.eastInvalidInfo.invalidExtend = 0;//subitem.getJSONObject("East").getIntValue("Extend2");
		this.eastInvalidInfo.invalidGo = trafficData.getGreenLosingByKey(String.format("%d.east.go", phaseNo));//subitem.getJSONObject("East").getIntValue("Straight");
//		LogTestServer.WriteRunLog("this.eastInvalidInfo.invalidTurnRight="+this.eastInvalidInfo.invalidTurnRight);
//		LogTestServer.WriteRunLog("this.eastInvalidInfo.invalidTurnLeft="+this.eastInvalidInfo.invalidTurnLeft);
//		LogTestServer.WriteRunLog("this.eastInvalidInfo.invalidGo="+this.eastInvalidInfo.invalidGo);
		
		this.westInvalidInfo.invalidBicycle = 0;//subitem.getJSONObject("West").getIntValue("NonMotorized");
		this.westInvalidInfo.invalidTurnback = 0;//subitem.getJSONObject("West").getIntValue("TurnRound");
		this.westInvalidInfo.invalidTurnRight = trafficData.getGreenLosingByKey(String.format("%d.west.right", phaseNo));//subitem.getJSONObject("West").getIntValue("TurnRight");
		this.westInvalidInfo.invalidPerson2 = 0;//subitem.getJSONObject("West").getIntValue("Extend1");
		this.westInvalidInfo.invalidTurnLeft = trafficData.getGreenLosingByKey(String.format("%d.west.left", phaseNo));//subitem.getJSONObject("West").getIntValue("TurnLeft");
		this.westInvalidInfo.invalidPerson1 = 0;//subitem.getJSONObject("West").getIntValue("Sidewalk");
		this.westInvalidInfo.invalidExtend = 0;//subitem.getJSONObject("West").getIntValue("Extend2");
		this.westInvalidInfo.invalidGo = trafficData.getGreenLosingByKey(String.format("%d.west.go", phaseNo));//subitem.getJSONObject("West").getIntValue("Straight");
//		LogTestServer.WriteRunLog("this.westInvalidInfo.invalidTurnRight="+this.westInvalidInfo.invalidTurnRight);
//		LogTestServer.WriteRunLog("this.westInvalidInfo.invalidTurnLeft="+this.westInvalidInfo.invalidTurnLeft);
//		LogTestServer.WriteRunLog("this.westInvalidInfo.invalidGo="+this.westInvalidInfo.invalidGo);
		
		this.southInvalidInfo.invalidBicycle = 0;//subitem.getJSONObject("South").getIntValue("NonMotorized");
		this.southInvalidInfo.invalidTurnback = 0;//subitem.getJSONObject("South").getIntValue("TurnRound");
		this.southInvalidInfo.invalidTurnRight = trafficData.getGreenLosingByKey(String.format("%d.south.right", phaseNo));//subitem.getJSONObject("South").getIntValue("TurnRight");
		this.southInvalidInfo.invalidPerson2 = 0;//subitem.getJSONObject("South").getIntValue("Extend1");
		this.southInvalidInfo.invalidTurnLeft = trafficData.getGreenLosingByKey(String.format("%d.south.left", phaseNo));//subitem.getJSONObject("South").getIntValue("TurnLeft");
		this.southInvalidInfo.invalidPerson1 = 0;//subitem.getJSONObject("South").getIntValue("Sidewalk");
		this.southInvalidInfo.invalidExtend = 0;//subitem.getJSONObject("South").getIntValue("Extend2");
		this.southInvalidInfo.invalidGo = trafficData.getGreenLosingByKey(String.format("%d.south.go", phaseNo));//subitem.getJSONObject("South").getIntValue("Straight");
//		LogTestServer.WriteRunLog("this.southInvalidInfo.invalidTurnRight="+this.southInvalidInfo.invalidTurnRight);
//		LogTestServer.WriteRunLog("this.southInvalidInfo.invalidTurnLeft="+this.southInvalidInfo.invalidTurnLeft);
//		LogTestServer.WriteRunLog("this.southInvalidInfo.invalidGo="+this.southInvalidInfo.invalidGo);
		
		this.northInvalidInfo.invalidBicycle = 0;//subitem.getJSONObject("North").getIntValue("NonMotorized");
		this.northInvalidInfo.invalidTurnback = 0;//subitem.getJSONObject("North").getIntValue("TurnRound");
		this.northInvalidInfo.invalidTurnRight = trafficData.getGreenLosingByKey(String.format("%d.north.right", phaseNo));//subitem.getJSONObject("North").getIntValue("TurnRight");
		this.northInvalidInfo.invalidPerson2 = 0;//subitem.getJSONObject("North").getIntValue("Extend1");
		this.northInvalidInfo.invalidTurnLeft = trafficData.getGreenLosingByKey(String.format("%d.north.left", phaseNo));//subitem.getJSONObject("North").getIntValue("TurnLeft");
		this.northInvalidInfo.invalidPerson1 = 0;//subitem.getJSONObject("North").getIntValue("Sidewalk");
		this.northInvalidInfo.invalidExtend = 0;//subitem.getJSONObject("North").getIntValue("Extend2");
		this.northInvalidInfo.invalidGo = trafficData.getGreenLosingByKey(String.format("%d.north.go", phaseNo));//subitem.getJSONObject("North").getIntValue("Straight");
//		LogTestServer.WriteRunLog("this.northInvalidInfo.invalidTurnRight="+this.northInvalidInfo.invalidTurnRight);
//		LogTestServer.WriteRunLog("this.northInvalidInfo.invalidTurnLeft="+this.northInvalidInfo.invalidTurnLeft);
//		LogTestServer.WriteRunLog("this.northInvalidInfo.invalidGo="+this.northInvalidInfo.invalidGo);
		time4GreenInfo = new Date();
	}
	public void setData5U(JSONObject params) throws Exception {
		if(this.phaseNo!=params.getIntValue("CurrentPhaseNo")) return;
		//System.out.println("Set Channel GreenInvalid: - phase="+this.phaseNo);
		beUpdated = true;
		JSONObject subitem = params.getJSONObject("InvalidGreenTimePerLane");
		this.eastInvalidInfo.invalidBicycle = subitem.getJSONObject("East").getIntValue("NonMotorized");
		this.eastInvalidInfo.invalidTurnback = subitem.getJSONObject("East").getIntValue("TurnRound");
		this.eastInvalidInfo.invalidTurnRight = subitem.getJSONObject("East").getIntValue("TurnRight");
		this.eastInvalidInfo.invalidPerson2 = subitem.getJSONObject("East").getIntValue("Extend1");
		this.eastInvalidInfo.invalidTurnLeft = subitem.getJSONObject("East").getIntValue("TurnLeft");
		this.eastInvalidInfo.invalidPerson1 = subitem.getJSONObject("East").getIntValue("Sidewalk");
		this.eastInvalidInfo.invalidExtend = subitem.getJSONObject("East").getIntValue("Extend2");
		this.eastInvalidInfo.invalidGo = subitem.getJSONObject("East").getIntValue("Straight");
		
		this.westInvalidInfo.invalidBicycle = subitem.getJSONObject("West").getIntValue("NonMotorized");
		this.westInvalidInfo.invalidTurnback = subitem.getJSONObject("West").getIntValue("TurnRound");
		this.westInvalidInfo.invalidTurnRight = subitem.getJSONObject("West").getIntValue("TurnRight");
		this.westInvalidInfo.invalidPerson2 = subitem.getJSONObject("West").getIntValue("Extend1");
		this.westInvalidInfo.invalidTurnLeft = subitem.getJSONObject("West").getIntValue("TurnLeft");
		this.westInvalidInfo.invalidPerson1 = subitem.getJSONObject("West").getIntValue("Sidewalk");
		this.westInvalidInfo.invalidExtend = subitem.getJSONObject("West").getIntValue("Extend2");
		this.westInvalidInfo.invalidGo = subitem.getJSONObject("West").getIntValue("Straight");
		
		this.southInvalidInfo.invalidBicycle = subitem.getJSONObject("South").getIntValue("NonMotorized");
		this.southInvalidInfo.invalidTurnback = subitem.getJSONObject("South").getIntValue("TurnRound");
		this.southInvalidInfo.invalidTurnRight = subitem.getJSONObject("South").getIntValue("TurnRight");
		this.southInvalidInfo.invalidPerson2 = subitem.getJSONObject("South").getIntValue("Extend1");
		this.southInvalidInfo.invalidTurnLeft = subitem.getJSONObject("South").getIntValue("TurnLeft");
		this.southInvalidInfo.invalidPerson1 = subitem.getJSONObject("South").getIntValue("Sidewalk");
		this.southInvalidInfo.invalidExtend = subitem.getJSONObject("South").getIntValue("Extend2");
		this.southInvalidInfo.invalidGo = subitem.getJSONObject("South").getIntValue("Straight");
		
		this.northInvalidInfo.invalidBicycle = subitem.getJSONObject("North").getIntValue("NonMotorized");
		this.northInvalidInfo.invalidTurnback = subitem.getJSONObject("North").getIntValue("TurnRound");
		this.northInvalidInfo.invalidTurnRight = subitem.getJSONObject("North").getIntValue("TurnRight");
		this.northInvalidInfo.invalidPerson2 = subitem.getJSONObject("North").getIntValue("Extend1");
		this.northInvalidInfo.invalidTurnLeft = subitem.getJSONObject("North").getIntValue("TurnLeft");
		this.northInvalidInfo.invalidPerson1 = subitem.getJSONObject("North").getIntValue("Sidewalk");
		this.northInvalidInfo.invalidExtend = subitem.getJSONObject("North").getIntValue("Extend2");
		this.northInvalidInfo.invalidGo = subitem.getJSONObject("North").getIntValue("Straight");
		//System.out.println("Set Channel GreenInvalid: - value end");
		this.setDatetime(params.getString("DateTime"));
		//System.out.println("Set Channel GreenInvalid: - Date end");
	}
	public JSONObject info2JSONObjectDef() {
		JSONObject item = new JSONObject();
		item.put("PhaseNo", 0);
		item.put("InvalidGreenTimePhase", "");
		item.put("updateTime", "");
		
		item.put("East", this.defInvalidInfo.info2JSONObjectDef());
		item.put("West", this.defInvalidInfo.info2JSONObjectDef());
		item.put("South", this.defInvalidInfo.info2JSONObjectDef());
		item.put("North", this.defInvalidInfo.info2JSONObjectDef());
		return item;
	}
	public JSONObject info2JSONObject() throws Exception {
		JSONObject item = new JSONObject();
		if(beUpdated) {
			item.put("updated", "ok");
			beUpdated = false;
		}else {
			item.put("updated", "");
		}
		item.put("PhaseNo", this.phaseNo);
		item.put("InvalidGreenTimePhase", this.invalidGreenTime);
		item.put("updateTime", this.getDatetime());
		item.put("East", this.eastInvalidInfo.info2JSONObject());
		item.put("West", this.westInvalidInfo.info2JSONObject());
		item.put("South", this.southInvalidInfo.info2JSONObject());
		item.put("North", this.northInvalidInfo.info2JSONObject());
		return item;
	}
	public JSONObject info2JSONObject4Platform() throws Exception {
		JSONObject item = new JSONObject();
		item.put("PhaseNo", this.phaseNo);
		item.put("InvalidGreenTimePhase", this.invalidGreenTime);
		item.put("updateTime", time4GreenInfo==null?"":this.getDatetime());
		item.put("East", this.eastInvalidInfo.info2JSONObject());
		item.put("West", this.westInvalidInfo.info2JSONObject());
		item.put("South", this.southInvalidInfo.info2JSONObject());
		item.put("North", this.northInvalidInfo.info2JSONObject());
		return item;
	}
	protected void setDatetime(String datestr) throws Exception {
		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		time4GreenInfo = formatter.parse(datestr);
	}
	protected String getDatetime() throws Exception{
		try {
			SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
			return formatter.format(time4GreenInfo);
		}catch(Exception e) {
			return "";
		}
	}
	
	public class channelInvalidGreenTimeInfo{
		public channelInvalidGreenTimeInfo() {
			reset();
		}
		public int invalidTurnback;
		public int invalidTurnRight;
		public int invalidExtend;
		public int invalidTurnLeft;
		public int invalidPerson1;
		public int invalidPerson2;
		public int invalidBicycle;
		public int invalidGo;
		public void reset() {
			this.invalidTurnback = 0;
			this.invalidTurnRight = 0;
			this.invalidExtend = 0;
			this.invalidBicycle = 0;
			this.invalidGo = 0;
			this.invalidPerson1 = 0;
			this.invalidPerson2 = 0;
			this.invalidTurnLeft = 0;
		}
		public String infoStringMain() {
			String ret;
			ret = String.format("%d-%d-%d", this.invalidTurnLeft, this.invalidGo, this.invalidTurnRight);
			return ret;
		}
		public JSONObject info2JSONObject() {
			JSONObject item = new JSONObject();
			item.put("invalidTurnback", this.invalidTurnback);
			item.put("invalidTurnRight", this.invalidTurnRight);
			item.put("invalidExtend", this.invalidExtend);
			item.put("invalidBicycle", this.invalidBicycle);
			item.put("invalidGo", this.invalidGo);
			item.put("invalidPerson1", this.invalidPerson1);
			item.put("invalidPerson2", this.invalidPerson2);
			item.put("invalidTurnLeft", this.invalidTurnLeft);
			return item;
		}
		public JSONObject info2JSONObjectDef() {
			JSONObject item = new JSONObject();
			item.put("invalidTurnback", 0);
			item.put("invalidTurnRight", 0);
			item.put("invalidExtend", 0);
			item.put("invalidBicycle", 0);
			item.put("invalidGo", 0);
			item.put("invalidPerson1", 0);
			item.put("invalidPerson2", 0);
			item.put("invalidTurnLeft", 0);
			return item;
		}
	}
}
