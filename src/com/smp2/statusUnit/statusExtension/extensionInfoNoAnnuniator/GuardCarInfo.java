package com.smp2.statusUnit.statusExtension.extensionInfoNoAnnuniator;

import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import com.alibaba.fastjson.JSONObject;

public class GuardCarInfo {
	private List<GuardCarInfoItem> guardCarList = new ArrayList<>();
	private Object _sync = new Object();
	public GuardCarInfo() {
		guardCarList.clear();
	}
	public void setNewGuardCarInfoItem(GuardCarInfoItem item) {
		checkInValidData();
		guardCarList.add(item);
	}
	public void setNewGuardCarInfo(JSONObject jsondata) {
		if(jsondata==null) return;
		synchronized(_sync) {
			GuardCarInfoItem item = new GuardCarInfoItem();
			if(jsondata.getIntValue("GuardCarId")==0) {
				item.guardCarLongtitude = jsondata.getFloatValue("GuardCarLongtitude");
				item.guardCarLantitude = jsondata.getFloatValue("GuardCarLantitude");
				item.guardCarSpeed = jsondata.getFloatValue("GuardCarSpeed");
				item.guardCarAngle = jsondata.getFloatValue("GuardCarAngle");
				item.guardCarInfo = "";
				item.datatime = new Date();
				setNewGuardCarInfoItem(item);
			}
		}
	}
	public String getGuardCarInfoByFmt() {
		checkInValidData();
		return "";
	}
	protected void checkInValidData() {
		synchronized(_sync) {
			Iterator<GuardCarInfoItem> iter = guardCarList.iterator();
			Date now = new Date();
			while(iter.hasNext()) {
				GuardCarInfoItem item = iter.next();
				if(item.datatime==null) {
					iter.remove();
					continue;
				}
				long timeout = (now.getTime()-item.datatime.getTime())/1000;
				if(timeout > 300) {
					iter.remove();
				}
			}
		}
	}
	public class GuardCarInfoItem{
		public int guardCarId;
		public float guardCarLantitude;
		public float guardCarLongtitude;
		public float guardCarSpeed;
		public float guardCarAngle;
		public String guardCarInfo=null;
		public Date datatime=null;
		
	}
}
