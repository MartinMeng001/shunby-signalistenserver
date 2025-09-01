package com.smp2.collections;

import java.util.Date;

public class SubScriptionItem {
	private String signalIp = "";
	private String subScriptionTitle = "";
	private String subScriptionType = "";
	private Date lastUpdatingTime = null;
	
	public SubScriptionItem() {
		
	}
	public void setSignalIP(String ip) {
		if(ip.equals(this.signalIp)==false) {
			this.signalIp = ip;
			this.subScriptionTitle = ip;
		}
		this.lastUpdatingTime = new Date();
	}
	public void setSignalIP(String ip, String type) {
		if(ip.equals(this.signalIp)==false) {
			this.signalIp = ip;
			this.subScriptionTitle = ip;
			this.subScriptionType = type;
		}
		this.lastUpdatingTime = new Date();
	}
	public String getSubScriptionTitle() {
		if(checkTimeOvertime()==false) return "";
		return this.subScriptionTitle;
	}
	public String getSubScriptionType() {
		return this.subScriptionType;
	}
	
	protected boolean checkTimeOvertime() {
		if(this.lastUpdatingTime==null) return false;
		Date now = new Date();
		long last = this.lastUpdatingTime.getTime()/1000;
		long current = now.getTime()/1000;
		if(current - last>300) {
			this.lastUpdatingTime = null;
			return false;
		}
		return true;
	}
}
