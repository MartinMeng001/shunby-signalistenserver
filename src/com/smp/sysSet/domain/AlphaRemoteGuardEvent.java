package com.smp.sysSet.domain;

import java.io.Serializable;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;

public class AlphaRemoteGuardEvent implements Serializable {
	private long guardId;
	private String guardInfo;
	private String deviceId;
	private Date guardTime;
	private String belongUnit;
	private String belongPerson;
	private Set RemoteGuardEventItems = new HashSet(0);
	
	public AlphaRemoteGuardEvent() {
		
	}
	public AlphaRemoteGuardEvent(long guardid, String guardInfo, String deviceId, String belongUnit, String belongPerson, Date guardTime) {
		this.guardId = guardid;
		this.guardInfo = guardInfo;
		this.deviceId = deviceId;
		this.belongUnit = belongUnit;
		this.belongPerson = belongPerson;
		this.guardTime = guardTime;
	}
	public long getGuardId() {
		return guardId;
	}
	public void setGuardId(long guardId) {
		this.guardId = guardId;
	}
	public String getGuardInfo() {
		return guardInfo;
	}
	public void setGuardInfo(String guardInfo) {
		this.guardInfo = guardInfo;
	}
	public String getDeviceId() {
		return deviceId;
	}
	public void setDeviceId(String deviceId) {
		this.deviceId = deviceId;
	}
	public String getBelongUnit() {
		return belongUnit;
	}
	public void setBelongUnit(String belongUnit) {
		this.belongUnit = belongUnit;
	}
	public String getBelongPerson() {
		return belongPerson;
	}
	public void setBelongPerson(String belongPerson) {
		this.belongPerson = belongPerson;
	}
	public Set getRemoteGuardEventItems() {
		return RemoteGuardEventItems;
	}
	public void setRemoteGuardEventItems(Set remoteGuardEventItems) {
		RemoteGuardEventItems = remoteGuardEventItems;
	}
	public Date getGuardTime() {
		return guardTime;
	}
	public void setGuardTime(Date guardTime) {
		this.guardTime = guardTime;
	}
	
}
