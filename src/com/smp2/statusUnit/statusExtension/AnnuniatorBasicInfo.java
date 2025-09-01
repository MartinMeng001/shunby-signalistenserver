package com.smp2.statusUnit.statusExtension;

import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.util.Date;

import com.alibaba.fastjson.JSONObject;
import com.smp2.annuniatorService.toolsZX.common.video4g.Video4GManager;

public class AnnuniatorBasicInfo {
	private int sigid;
	private String ip;
	private String ip4G;
	private boolean is4G=false;
	private float longtitude;
	private float lantitude;
	private float bdLongtitude;
	private float bdLatitude;
	private int onlineStatus;
	private int powerStatus=-1;	// 1=PowerOn, 0=PowerOff, -1=unknownStatus
	private String version = "";
	public TimeInfo sigtimeInfo = new TimeInfo();
	
	// interface
	public JSONObject info2JSONObject() {
		JSONObject jsondata = new JSONObject();
		jsondata.put("ip", ip==null?"":ip);
		jsondata.put("sigid", sigid);
		jsondata.put("ip4G", ip4G==null?"":ip4G);
		jsondata.put("isMode4G", is4G?"1":"0");
		jsondata.put("longtitude", longtitude);
		jsondata.put("lantitude", lantitude);
		jsondata.put("bdLongtitude", bdLongtitude);
		jsondata.put("bdLatitude", bdLatitude);
		int online = Video4GManager.getSignalOnline(ip);
		if(online==-1) {
			jsondata.put("online", onlineStatus);
		}else jsondata.put("online", online);
		jsondata.put("powerStatus", this.powerStatus);	// 1=PowerOn, 0=PowerOff, -1=unknownStatus
		jsondata.put("time", sigtimeInfo.getTimeInfo());
		jsondata.put("timeMode", sigtimeInfo.getTimeCheckModeStr());
		jsondata.put("beAutoCheckTime", sigtimeInfo.getTimeCheckFlag());
		jsondata.put("timeDiff4Check", sigtimeInfo.getTimeDiff4Check());
		jsondata.put("lastUpdateTime4timechk", sigtimeInfo.getLastUpdateTime());
		return jsondata;
	}
	////////////////////
	public int getSigid() {
		return sigid;
	}
	public void setSigid(int sigid) {
		this.sigid = sigid;
	}
	public String getIp() {
		return ip;
	}
	public void setIp(String ip) {
		this.ip = ip;
	}
	public void setPowerStatus(int power) {
		this.powerStatus = power;
	}
	public void setVersion(String ver) {
		this.version = ver;
	}
	public String getVersion() {
		return this.version;
	}
	public float getBdLongtitude() {
		return bdLongtitude;
	}
	public void setBdLongtitude(float bdLongtitude) {
		this.bdLongtitude = bdLongtitude;
	}
	public float getBdLatitude() {
		return bdLatitude;
	}
	public void setBdLatitude(float bdLatitude) {
		this.bdLatitude = bdLatitude;
	}
	public String getIp4G() {
		if("".equals(ip4G))return ip;
		return ip4G;
	}
	public void setIp4G(String ip4g) {
		if(ip4g==null)ip4G="";
		ip4G = ip4g;
	}
	public float getLongtitude() {
		return longtitude;
	}
	public void setLongtitude(float longtitude) {
		this.longtitude = longtitude;
		//setOnline(1);
	}
	public float getLantitude() {
		return lantitude;
	}
	public void setLantitude(float lantitude) {
		this.lantitude = lantitude;
		//setOnline(1);
	}
	
	public boolean getIs4G() {
		return is4G;
	}
	public void setIs4G(boolean is4g) {
		is4G = is4g;
	}
	public void init(int sigid, String ip, String ip4G) {
		setSigid(sigid);
		setIp(ip);
		setIp4G(ip4G);
		onlineStatus=0;
	}
	public void init(int sigid, String ip, String ip4G, boolean is4G) {
		setSigid(sigid);
		setIp(ip);
		setIp4G(ip4G);
		setIs4G(is4G);
		onlineStatus=0;
	}
	public void init(int sigid, String ip, String ip4G, boolean is4G, float bdlongtitude, float bdlatitude) {
		setSigid(sigid);
		setIp(ip);
		setIp4G(ip4G);
		setIs4G(is4G);
		setBdLongtitude(bdlongtitude);
		setBdLatitude(bdlatitude);
		onlineStatus=0;
	}
	public void setOnline4UZXJson(JSONObject jsondata) {
		setOnline(jsondata.getIntValue("IsOnline"));
	}
	public void clearTime4New() {
		sigtimeInfo.clearTime4New();
	}
	public void setTimeInfo4UZXJson(JSONObject jsondata) {
		try {
			sigtimeInfo.setTimeInfo(jsondata.getString("SignalTime"), jsondata.getLongValue("TimeDiff"), jsondata.getIntValue("TimeAutoCheck"));
			//setOnline(1);
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	public void setTimeChk4UZXJson(JSONObject jsondata) {
		try {
			sigtimeInfo.setTimeInfo(jsondata.getString("SignalTime"), jsondata.getLongValue("TimeDiff"), jsondata.getIntValue("TimeAutoCheck"));
			sigtimeInfo.setLastUpdated();
			//setOnline(1);
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	public void setTimeInfoHKZXJson(JSONObject jsondata) {
		try {
			sigtimeInfo.setTimeInfo(jsondata.getString("SignalTime"));
			//setOnline(1);
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	public void setTimeInfoGB2017ZXJson(JSONObject jsondata) {
		try {
			sigtimeInfo.setTimeInfo(jsondata.getString("signalTime"));
			//setOnline(1);
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	public void setTimeInfoHK2020ZXJson(JSONObject jsondata) {
		try {
			sigtimeInfo.setTimeInfo(jsondata.getString("time"));
			//setOnline(1);
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	public void setTimeInfoBasic(Long timems) {	// YYYY-MM-DD hh:mm:ss
		try {
			sigtimeInfo.setTimeInfo(timems);
			//setOnline(1);
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	public void setOnline(int status) {
		if(onlineStatus!=status)onlineStatus = status;
		//if(onlineStatus==1)setPowerStatus(1);
		//sigtimeInfo.setLastUpdated();
	}
	public void setOffline() {
		onlineStatus = 0;
	}
	public int getOnlineWithTimeCheck() {
		if(sigtimeInfo.getTimeOverflow()==0) return 0;
		return onlineStatus;
	}
	public int getOnline() {
		return onlineStatus;
	}
	public void setSignalTimeChkMode(int mode) {
		sigtimeInfo.setTimeCheckMode(mode);
	}
	public int getSignalTimeChkMode() {
		return sigtimeInfo.getTimeCheckMode();
	}
	public void setCurrentPosition(JSONObject jsondata) {
		if(jsondata.getIntValue("GuardCarId")==0) {
			longtitude = jsondata.getFloatValue("GuardCarLongtitude");
			lantitude = jsondata.getFloatValue("GuardCarLantitude");
		}
	}
	public void setNewStatus(AnnuniatorBasicInfo basicinfo) {
		
	}
	
	public class TimeInfo{
		private int timeCheckFlag=0;		// 0=disable check time, 1=allow check time
		private int timeCheckMode;		// 0= unknown, 1=server, 2=gps
		private long diffWithServer;	// diff = now - sig, so sig = now - diff
		private long diffWithSignalServer;	// diff = sig - server
		private long diffWithSyncServer=0;
		private Date signalTime;
		private Date signalServerTime=new Date();
		private Date lastUpdatedTime=null;
		public TimeInfo() {
			timeCheckMode=0;
			diffWithServer=0;
			signalTime=null;
		}
		public Date getSignalServerTime() {
			return signalServerTime;
		}
		public long getSignalServerTimeValue() {
			return diffWithSyncServer;
		}
		public void setTimeCheckMode(int mode) { timeCheckMode = mode; }
		public int getTimeCheckMode() { return timeCheckMode; }
		public String getTimeCheckModeStr() {
			if(timeCheckMode==1) return "Server";
			if(timeCheckMode==2) return "GPS";
			return "Unknown";
		}
		public void setTimeCheckFlag(int flag) {
			timeCheckFlag = flag;
		}
		public int getTimeCheckFlag() {
			return timeCheckFlag;
		}
		public String getTimeDiff4Check() {
			String ret = "";
			if(diffWithSignalServer>=0) {
				ret = "快"+diffWithSignalServer+"秒";
			}else {
				ret = "慢"+Math.abs(diffWithSignalServer)+"秒";
			}
			return ret;
		}
		public String getLastUpdateTime() {
			try {
				if(lastUpdatedTime==null) return "尚未更新";
				SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
				return formatter.format(lastUpdatedTime);
			}catch(Exception e) {
				
			}
			return "未知";
		}
		public void setTimeInfo(String sigtime) throws Exception {
			if(sigtime==null||"".equals(sigtime))return;
			if(signalTime==null)signalTime=new Date();
			SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
			long timeA = formatter.parse(sigtime).getTime();
			Date now = new Date();
			diffWithServer = ((long)(now.getTime()-timeA))/1000;
			signalTime.setTime(timeA);
			//setLastUpdated();
		}
		public void setTimeInfo(Long sigtime) throws Exception{
			if(sigtime == null) return;
			if(signalTime==null)signalTime=new Date();
			long timeA = sigtime;
			Date now = new Date();
			diffWithServer = ((long)(now.getTime()-timeA))/1000;
			signalTime.setTime(timeA);
		}
		public void setTimeInfo(String sigtime, long diff, int flag) throws Exception {		
			if(sigtime==null||"".equals(sigtime))return;
			if(signalTime==null)signalTime=new Date();
			SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
			try {
				if(formatter.parse(sigtime)==null) return;
				long timeA = formatter.parse(sigtime).getTime();	// 信号机时间
				Date now = new Date();
				diffWithServer = ((long)(now.getTime()-timeA))/1000;	// 信号机时间与当前服务器时间差
				signalTime.setTime(timeA);
				diffWithSignalServer = diff;	// Signal-Server		// 信号机时间与对时服务器时间差
				long timeSigserver = (timeA - diff*1000);				// 对时服务器时间
				signalServerTime.setTime(timeSigserver);
				diffWithSyncServer = timeSigserver - now.getTime();
				setTimeCheckFlag(flag);
			}catch(Exception e) {
				System.out.println("[allowed exception]");
				e.printStackTrace();
			}
			//setLastUpdated();
		}
//		public void setTimeInfo(long diff) {
//			if(signalTime==null)signalTime=new Date();
//			Date now = new Date();
//			diffWithServer = diff * (-1);//((long)(now.getTime()-timeA))/1000;
//			long signaltime = now.getTime() - diffWithServer*1000;
//			signalTime.setTime(signaltime);
//			setLastUpdated();
//		}
		public String getTimeInfo() {
			if(signalTime==null) return "-";
			try {
				SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
				Date now = new Date();
				long signaltime = now.getTime() - diffWithServer*1000;
				now.setTime(signaltime);
				return formatter.format(now);
			}catch(Exception e) {
				return "-";
			}
		}
		public void clearTime4New() {
			signalTime = null;
		}
		public long getDiffWithServer() {
			return diffWithServer;
		}
		public void setLastUpdated() {
			lastUpdatedTime=new Date();
		}
		public Date getLastUpdated() {
			return lastUpdatedTime;
		}
		public int getTimeOverflow() {
//			Date now = new Date();
//			long timediff = (now.getTime() - lastUpdatedTime.getTime())/1000;
//			if(timediff/60 > 5) { // 如果5分钟没更新，报告时间溢出
//				return 0;
//			}
			return 1;
		}
	}
}
