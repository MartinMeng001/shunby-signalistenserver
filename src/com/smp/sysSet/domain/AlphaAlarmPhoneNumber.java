package com.smp.sysSet.domain;

import java.io.Serializable;

public class AlphaAlarmPhoneNumber implements Serializable {
	private long id;
	private int numberId;
	private String phoneNumber;
	private String enable;
	private String allowTypeList;
	private String allowRegionList;
	private String allowCrossList;
	public AlphaAlarmPhoneNumber(int _id, int numberid, String phonenumber, String _enable, String allowtypelist, String allowregionlist, String allowcrosslist) {
		this.id = _id;
		this.numberId = numberid;
		this.phoneNumber = phonenumber;
		this.enable = _enable;
		this.allowCrossList = allowcrosslist;
		this.allowRegionList = allowregionlist;
		this.allowTypeList = allowtypelist;
	}
	public AlphaAlarmPhoneNumber() {
		
	}
	
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public int getNumberId() {
		return numberId;
	}
	public void setNumberId(int numberId) {
		this.numberId = numberId;
	}
	public String getPhoneNumber() {
		return phoneNumber;
	}
	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}
	public String getEnable() {
		return enable;
	}
	public boolean getEnableSetting() {
		return "1".equals(enable);
	}
	public boolean checkValidType(String alarmType) {
		if(this.allowTypeList==null) return false;
		String[] typelist = this.allowTypeList.split(";");
		String type = alarmType;
		if(typelist==null) return false;
		for(int i=0;i<typelist.length;i++) {
			if(type.equals(typelist[i])) return true;
		}
		return false;
	}
	public boolean checkValidCrossid(int crossid) {
		if(this.allowCrossList==null) {
			//System.out.println("[DEBUG]allowCrossList IS NULL");
			return false;
		}
		//System.out.println("[DEBUG]allowCrossList:"+this.allowCrossList);
		String[] typelist = this.allowCrossList.split(";");
		if(typelist==null) {
			//System.out.println("[DEBUG]SPLIT CROSSES IS NULL");
			return false;
		}
		String type = String.valueOf(crossid);
		for(int i=0;i<typelist.length;i++) {
			//System.out.println("[DEBUG]cross="+typelist[i]+" vs type="+type);
			if(type.equals(typelist[i])) return true;
		}
		//System.out.println("[DEBUG]NoFoundValid Cross");
		return false;
	}
	public void setEnable(String enable) {
		this.enable = enable;
	}
	public String getAllowTypeList() {
		return allowTypeList;
	}
	public void setAllowTypeList(String allowTypeList) {
		this.allowTypeList = allowTypeList;
	}
	public String getAllowRegionList() {
		return allowRegionList;
	}
	public void setAllowRegionList(String allowRegionList) {
		this.allowRegionList = allowRegionList;
	}
	public String getAllowCrossList() {
		return allowCrossList;
	}
	public void setAllowCrossList(String allowCrossList) {
		this.allowCrossList = allowCrossList;
	}
}
