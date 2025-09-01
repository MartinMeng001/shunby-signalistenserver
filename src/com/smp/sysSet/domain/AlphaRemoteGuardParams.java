package com.smp.sysSet.domain;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

public class AlphaRemoteGuardParams implements Serializable {
	private long guardId;
	private String deviceId;
	private String belongUnit;
	private String belongPerson;
	private Set RemoteGuardParamsItems = new HashSet(0);

	public AlphaRemoteGuardParams() {
		
	}
	public AlphaRemoteGuardParams(long id, String deviceId, String belongUnit, String belongPerson) {
		this.guardId = id;
		this.deviceId = deviceId;
		this.belongUnit = belongUnit;
		this.belongPerson = belongPerson;
	}
	public long getGuardId() {
		return guardId;
	}
	public void setGuardId(long guardId) {
		this.guardId = guardId;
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
	public Set getRemoteGuardParamsItems() {
		return RemoteGuardParamsItems;
	}
	public void setRemoteGuardParamsItems(Set remoteGuardParamsItems) {
		RemoteGuardParamsItems = remoteGuardParamsItems;
	}
	
}
