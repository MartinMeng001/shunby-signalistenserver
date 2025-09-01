package com.smp2.statusUnit;

import com.alibaba.fastjson.JSONObject;
import com.smp.test.LogTestServer;
import com.smp2.statusUnit.statusExtension.AnnuniatorBasicInfo;
import com.smp2.statusUnit.statusExtension.AnnuniatorKernelInfo;
import com.smp2.statusUnit.statusExtension.CrossStatusInfo;

import MartinClassLibrary.GB2017.hlYY.SignalStatusParser;
import communicate.ownCommand.ownOutputStatusEntry;

public class CrossStatusUnit {
	public CrossStatusUnit() {
		
	}
	public CrossStatusUnit(String crossip, String crossname, int sigid, String ip4G) {
		crossParam_name = crossname;
		crossParam_ip = crossip;
		initCrossStatusUnit(sigid, ip4G);
	}
	public CrossStatusUnit(int crossid, String crossip, String crossname, int sigid, String ip4G) {
		crossParam_name = crossname;
		crossParam_ip = crossip;
		crossId = crossid;
		initCrossStatusUnit(sigid, ip4G);
	}
	public CrossStatusUnit(String crossip, String crossname, int sigid, String ip4G, boolean is4G, int ntcip) {
		dataChanged = checkDataChanged(crossip, crossname, ip4G, is4G, ntcip);
		if(dataChanged) {
			crossParam_name = crossname;
			crossParam_ip = crossip;
			signalType=ntcip;
			initCrossStatusUnit(sigid, ip4G, is4G);
		}
	}
	public CrossStatusUnit(int crossid, String crossip, String crossname, int sigid, String ip4G, boolean is4G, int ntcip) {
		dataChanged = checkDataChanged(crossip, crossname, ip4G, is4G, ntcip);
		if(dataChanged) {
			crossParam_name = crossname;
			crossParam_ip = crossip;
			crossId = crossid;
			signalType=ntcip;
			initCrossStatusUnit(sigid, ip4G, is4G);
		}
	}
	public CrossStatusUnit(int crossid, String crossip, String crossname, int sigid, String ip4G, boolean is4G, int ntcip, float bdlongtitude, float bdlatitude) {
		dataChanged = checkDataChanged(crossip, crossname, ip4G, is4G, ntcip);
		if(dataChanged) {
			crossParam_name = crossname;
			crossParam_ip = crossip;
			crossId = crossid;
			signalType=ntcip;
			initCrossStatusUnit(sigid, ip4G, is4G, bdlongtitude, bdlatitude);
		}
	}
	
	public boolean be3U4UType() {
		if(signalType==3 || signalType==4) return true;
		return false;
	}
	private String crossParam_name;
	private String crossParam_ip;
	private int crossId;
	private String crossIdext="";	// 用于对接其它
	private String signalIdext="";	// 用于对接其它
	private int signalType=-1;	// 0-5U, 1-GuoBiao, 2-Ntcip, 3-3U, 4-4U, 5-Junma，6-杰瑞2007, 7-HK, 8-Hisense,9-HK2020, 100-GB2017
	private boolean dataChanged=false;
	public void setCrossIdExt(String crossidExt) {
		this.crossIdext = crossidExt;
	}
	public void setSignalIdExt(String signalidExt) {
		this.signalIdext = signalidExt;
	}
	protected void initCrossStatusUnit(int sigid, String ip4G) {
		annuniatorBasicInfo = new AnnuniatorBasicInfo();
		annuniatorBasicInfo.init(sigid, crossParam_ip, ip4G);
		annuniatorKernelInfo = new AnnuniatorKernelInfo();
		crossStatusInfo = new CrossStatusInfo();
	}
	protected void initCrossStatusUnit(int sigid, String ip4G, boolean is4G) {
		if(annuniatorBasicInfo==null)annuniatorBasicInfo = new AnnuniatorBasicInfo();
		annuniatorBasicInfo.init(sigid, crossParam_ip, ip4G, is4G);
		if(annuniatorKernelInfo==null)annuniatorKernelInfo = new AnnuniatorKernelInfo();
		if(crossStatusInfo==null)crossStatusInfo = new CrossStatusInfo();
	}
	protected void initCrossStatusUnit(int sigid, String ip4G, boolean is4G, float bdlongtitude, float bdlatitude) {
		if(annuniatorBasicInfo==null)annuniatorBasicInfo = new AnnuniatorBasicInfo();
		annuniatorBasicInfo.init(sigid, crossParam_ip, ip4G, is4G, bdlongtitude, bdlatitude);
		if(annuniatorKernelInfo==null)annuniatorKernelInfo = new AnnuniatorKernelInfo();
		if(crossStatusInfo==null)crossStatusInfo = new CrossStatusInfo();
	}
	protected boolean checkDataChanged(String crossip, String crossname, String ip4G, boolean is4G, int ntcip) {
		boolean ret = false;
		if(crossParam_ip==null)return true; if(crossParam_ip.equals(crossip)==false)return true;
		if(crossParam_name==null)return true; if(crossParam_name.equals(crossname)==false)return true;
		if(annuniatorBasicInfo==null)return true;
		if(annuniatorBasicInfo.getIs4G()!=is4G)return true;
		if(annuniatorBasicInfo.getIp4G().equals(ip4G)==false)return true;
		if(signalType!=ntcip)return true;
		return ret;
	}
	protected String getSignalTypeStr() {
		switch(signalType) {
		case 0:
		case 1:
		case 2:
			return "5U";
		case 3:
			return "3U";
		case 4:
			return "4U";
		case 5:
			return "Junma";
		case 6:
			return "Jari2007";
		case 7:
			return "HK";
		case 8:
			return "Hisense";
		case 9:
			return "HK2020";
		case 12:
			return "DaHua";
		case 102: return "HLYY";
		case 100:
			return "GB2017";
		}
		return "";
	}
	public int checkGuardStatus(int guarddir) {
		if(this.annuniatorKernelInfo==null) return -2;
		return this.annuniatorKernelInfo.checkGuardStatus(guarddir);
	}
	public String getCrossParam_name() {
		return crossParam_name;
	}
	public void setCrossParam_name(String crossParam_name) {
		this.crossParam_name = crossParam_name;
	}
	public String getCrossParam_ip() {
		return crossParam_ip;
	}
	public int getCrossId() {
		return this.crossId;
	}
	public void setCrossParam_ip(String crossParam_ip) {
		this.crossParam_ip = crossParam_ip;
	}
	
	public int getSignalType() {
		return signalType;
	}
	public void setSignalType(int signalType) {
		this.signalType = signalType;
	}
	
	public boolean isDataChanged() {
		return dataChanged;
	}
	public void setDataChanged(boolean dataChanged) {
		this.dataChanged = dataChanged;
	}
	public void setOnline() {
		if(this.annuniatorBasicInfo==null)return;
		if(annuniatorKernelInfo.getOnlineStatus()>0)
			this.annuniatorBasicInfo.setOnline(1);
		else this.annuniatorBasicInfo.setOnline(0);
	}
	public void setOffline(){
		this.annuniatorBasicInfo.setOnline(0);
		this.annuniatorKernelInfo.setOnlineStatus(0);
	}
	// About the extension Annuniator Basic info
	public void setAnnuniatorBasicInfo(AnnuniatorBasicInfo basicinfo) {
		this.annuniatorBasicInfo.setNewStatus(basicinfo);
	}
	public AnnuniatorBasicInfo getAnnuniatorBasicInfo() {
		return this.annuniatorBasicInfo;
	}
	public void setPhaseSessionCurrently(ownOutputStatusEntry rtn) {
		if(annuniatorKernelInfo==null)return;
		annuniatorKernelInfo.setPhaseSessionCurrently(rtn);
	}
	public void setPhaseSessionCurrently(JSONObject jsondata, String signalip) throws Exception {
		if(annuniatorKernelInfo==null)return;
		annuniatorKernelInfo.setPhaseSessionCurrentlyZXJson(jsondata, signalip);
		if(this.annuniatorBasicInfo==null)return;
		this.annuniatorBasicInfo.setCurrentPosition(jsondata);
		setOnline();
	}
	public void setPhaseSessionCurrently(JSONObject jsondata) throws Exception {
		if(annuniatorKernelInfo==null)return;
		annuniatorKernelInfo.setPhaseSessionCurrentlyZXJson(jsondata);
		if(this.annuniatorBasicInfo==null)return;
		this.annuniatorBasicInfo.setCurrentPosition(jsondata);
		setOnline();
	}
	public void setPhaseSessionCurrentlyHLYY(SignalStatusParser.SignalStatus status, String signalIP) throws Exception{
		
	}
	public void setPhaseSessionCurrentlyGB2017(JSONObject jsondata, String signalIP) throws Exception{
		if(annuniatorKernelInfo==null)return;
		if(this.annuniatorBasicInfo==null)return;
		annuniatorKernelInfo.setRealtimeInfoGB2017(jsondata, signalIP, annuniatorBasicInfo.getSigid());		
		this.annuniatorBasicInfo.setTimeInfoGB2017ZXJson(jsondata);
		setOnline();
	}
	public void setInvalidGreenTimeInfoByPhase(JSONObject jsondata) throws Exception{
		if(annuniatorKernelInfo==null)return;
		if(signalType==100)annuniatorKernelInfo.setInvalidGreenTimeInfoByPhaseGB2017(jsondata);
		else annuniatorKernelInfo.setInvalidGreenTimeInfoByPhase(jsondata);
		setOnline();
	}
	public void setInvalidGreenTimeInfoByChannels(JSONObject jsondata) throws Exception{
		if(annuniatorKernelInfo==null)return;
		if(signalType==100) {
			annuniatorKernelInfo.setInvalidGreenTimeInfoByChannelsGB2017(jsondata);
		}
		else annuniatorKernelInfo.setInvalidGreenTimeInfoByChannels(jsondata);
		setOnline();
	}
	public void setPhaseSessionCurrently4U(JSONObject jsondata) {
		if(annuniatorKernelInfo==null)return;
		//System.out.println("**** setPhaseSessionCurrently4U ");
		annuniatorKernelInfo.setPhaseSessionCurrently4UZXJson(jsondata);
		setOnline();
	}
	public void setPhaseSessionCurrently4U(JSONObject jsondata, String signalIP) {
		if(annuniatorKernelInfo==null)return;
		//System.out.println("**** setPhaseSessionCurrently4U ");
		annuniatorKernelInfo.setPhaseSessionCurrently4UZXJson(jsondata, signalIP);
		setOnline();
	}
	public void setPhaseTimeCurrentlyJari(JSONObject jsondata, String signalip) {
		if(annuniatorKernelInfo==null)return;
		annuniatorKernelInfo.setPhaseTimeCurrentlyJariZXJson(jsondata, signalip);
		setOnline();
	}
	public void setPhaseTimeCurrentlyHisense(JSONObject jsondata) {
		if(annuniatorKernelInfo==null)return;
		annuniatorKernelInfo.setPhaseTimeCurrentlyHisenseZXJson(jsondata);
		setOnline();
	}
	public void setPhaseTimeCurrentlyHK(JSONObject jsondata) {
		if(annuniatorKernelInfo==null)return;
		annuniatorKernelInfo.setPhaseTimeCurrentlyHKZXJson(jsondata);
		setOnline();
	}
	public void setPhaseTimeCurrentlyHK2020(JSONObject jsondata) {
		if(annuniatorKernelInfo==null)return;
		annuniatorKernelInfo.setPhaseTimeCurrentlyHK2020Json(jsondata);
		setOnline();
	}
	public void setPhaseColorCurrentlyJari(JSONObject jsondata) {
		if(annuniatorKernelInfo==null)return;
		annuniatorKernelInfo.setPhaseColorCurrentlyJariZXJson(jsondata);
		setOnline();
	}
	public void setCountDownCurrently(JSONObject jsondata) {
		if(annuniatorKernelInfo==null)return;
		annuniatorKernelInfo.setCountDownCurrentlyZXJson(jsondata);
		setOnline();
	}
	public void setCommonTrouble(JSONObject jsondata) {
		if(annuniatorKernelInfo==null)return;
		annuniatorKernelInfo.setCommonTroubleRunningModeZXJson(jsondata);
	}
	public boolean is4GType() {
		if(this.annuniatorBasicInfo==null)return false;
		return this.annuniatorBasicInfo.getIs4G();
	}
	public String getAnnuniator4GIP() {
		if(this.annuniatorBasicInfo==null) return "";
		return this.annuniatorBasicInfo.getIp4G();
	}
	//输入signalType - 0-5U, 1-GuoBiao, 2-Ntcip, 3-3U, 4-4U, 5-Junma，6-杰瑞2007, 7-HK, 8-Hisense, 9-HK2020, 10-DaHua, 100-GB2017
	public int getAnnuniatorType(){ //返回类型 0-3U4U, 1-5U, 2-3U4U.4G, 3-5U.4G, -1-unknown, 4 Jari, 5 Jari 4G, 6 Hk
		if(is4GType()) {
			if(signalType==0) return 3;
			if(signalType==3) return 2;
			if(signalType==4) return 2;
			if(signalType==6) return 5;
			if(signalType==7) return -1;	// 海康不支持4G
			if(signalType==8) return 9;
			if(signalType==9) return 11;
			if(signalType==12) return 13;
			if(signalType==102) return -1;	// 华录易云不支持4G
			if(signalType==100) return 101;
		}else {
			if(signalType==0) return 1;
			if(signalType==3) return 0;
			if(signalType==4) return 0;
			if(signalType==6) return 4;
			if(signalType==7) return 6;
			if(signalType==8) return 8;
			if(signalType==9) return 10;
			if(signalType==12) return 12;
			if(signalType==102) return 102;
			if(signalType==100) return 100;
		}
		return -1;
	}
	public String toDataFmt4AnnuniatorServerUtility() {
		if(this.annuniatorBasicInfo==null) return null;
		if(crossParam_ip==null)return null;
		//if(this.annuniatorBasicInfo.getIp4G()==null) return null;
		if(getAnnuniatorType()==-1) return null;
		String ret = null;
		if(is4GType()) {
			if(this.annuniatorBasicInfo.getIp4G()==null) return null;
			ret = String.format("%sWKOV%dWKOV%dWKOV%sWKOV%s", this.annuniatorBasicInfo.getIp4G(), getAnnuniatorType(), this.annuniatorBasicInfo.getSigid(), getCrossParam_name(), this.annuniatorBasicInfo.getVersion());
		}else {
			ret = String.format("%sWKOV%dWKOV%dWKOV%sWKOV%s", this.annuniatorBasicInfo.getIp(), getAnnuniatorType(), this.annuniatorBasicInfo.getSigid(), getCrossParam_name(), this.annuniatorBasicInfo.getVersion());
		}
		return ret;
	}
	// interface
	public JSONObject	info2JSONObject() {
		JSONObject jsondata=new JSONObject();
		jsondata.put("CrossName", crossParam_name);
		jsondata.put("crossid", this.crossId);
		jsondata.put("CrossIDExt", this.crossIdext);
		jsondata.put("SignalIDExt", this.signalIdext);
		jsondata.put("SignalType", getSignalTypeStr());
		jsondata.put("devBasicInfo", annuniatorBasicInfo.info2JSONObject());
		jsondata.put("devKernelInfo", annuniatorKernelInfo.info2JSONObject());
		jsondata.put("crossStatusInfo", crossStatusInfo.info2JSONObject());
		return jsondata;
	}
	public JSONObject info2JSONObjectBasic() {
		JSONObject jsondata=new JSONObject();
		jsondata.put("CrossName", crossParam_name);
		jsondata.put("crossid", this.crossId);
		jsondata.put("CrossIDExt", this.crossIdext);
		jsondata.put("SignalIDExt", this.signalIdext);
		jsondata.put("SignalType", getSignalTypeStr());
		jsondata.put("devBasicInfo", annuniatorBasicInfo.info2JSONObject());
		//jsondata.put("devKernelInfo", annuniatorKernelInfo.info2JSONObject());
		//jsondata.put("crossStatusInfo", crossStatusInfo.info2JSONObject());
		return jsondata;
	}
	// Status Extension
	public AnnuniatorBasicInfo	annuniatorBasicInfo=null;
	public AnnuniatorKernelInfo annuniatorKernelInfo=null;
	public CrossStatusInfo crossStatusInfo=null;
}
