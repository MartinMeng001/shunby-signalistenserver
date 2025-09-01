package com.smp2.annuniatorService.toolsZX.hikVision;

import java.util.Date;
import java.util.Random;

public class AccessManager {
	private String accessKey = null;
	private boolean beInUsedNow = false;
	private Date lastUpdatingTime = null;
	private final int OVERTIME = 1800;
	
	public AccessManager() {
		resetParams();
	}
	public boolean checkAccessPriority() {
		if(checkInUsed()) {
			if(checkOvertime()==false) return false;
		}
		permitAccess();
		return true;
	}
	public boolean checkAccessKey(String key) {
		if(key==null)return false;
		if(checkInUsed()) {
			if(checkOvertime()==true) return false;
		}
		if(key.equals(accessKey))return true;
		return false;
	}
	// requied more time to modify the config
	public void update() {
		lastUpdatingTime = new Date();
	}
	public void stop() {
		resetParams();
	}
	public int getRemainsTime() {
		int diff = getTimeDiff();
		if(diff>OVERTIME || diff<0) return 0;
		return OVERTIME-diff;
	}
	public String getAccessKey() {
		return accessKey;
	}
	protected void resetParams() {
		accessKey = null;
		beInUsedNow = false;
		lastUpdatingTime = null;
	}
	protected void permitAccess() {
		accessKey = makeAccessKey();
		lastUpdatingTime = new Date();
		beInUsedNow = true;
	}
	protected String makeAccessKey() {
		Date now = new Date();
		Random rand = new Random(now.getTime());
		String ret = String.valueOf(rand.nextInt(9999)+1);
		return ret;
	}
	protected boolean checkInUsed() {
		return beInUsedNow;
	}
	protected boolean checkOvertime() {
		if(getRemainsTime()>0) return false;
		return true;
	}
	protected int getTimeDiff() {
		if(lastUpdatingTime==null) return 0;
		Date now = new Date();
		long diff = (now.getTime() - lastUpdatingTime.getTime())/1000;
		return (int)diff;
	}
}
