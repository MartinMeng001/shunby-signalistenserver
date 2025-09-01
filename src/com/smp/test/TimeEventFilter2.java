package com.smp.test;

import java.util.Iterator;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

// 对事件进行统计，如果同样事件已经存在，且时间没有超过阈值，则不允许该事件录入，给出禁止信号
// 对现有事件进行检查，如果事件超过阈值时间，清空该事件

public class TimeEventFilter2 {
	private List<MsgMessage> eventItems = null;
	private int timeIntervalThreshold = 300;	// 1800s， 30minutes
	
	public TimeEventFilter2(){
		eventItems = new ArrayList<MsgMessage>();
		eventItems.clear();
	}
	
	public void setTimeIntervalThreshold(int minutes) {// 最多禁止24小时内不重复发送
		if(minutes>0 && minutes<1440)
			this.timeIntervalThreshold = minutes * 60;
	}
	
	public boolean setNewEventItem(MsgMessage item) {
		removeOvertimeItem();
		if(findItem(item)) return false;	// 相同项已经存在，不允许再录入
		eventItems.add(item);
		return true;
	}
	
	public void removeEventItem(MsgMessage item) {
		for(Iterator<MsgMessage> iter=eventItems.iterator(); iter.hasNext();) {
			if(iter.next().equals(item)) {
				iter.remove();
				break;
			}
		}
	}
	
	protected boolean findItem(MsgMessage item) {
		for(int i=0;i<eventItems.size();i++) {
			MsgMessage itemA = eventItems.get(i);
			if(item.equals(itemA)) return true;
		}
		return false;
	}
	protected void removeOvertimeItem() {
		try {
			for(Iterator<MsgMessage> iter=eventItems.iterator(); iter.hasNext();) {
				Date timenow = new Date();
				Date time4item = iter.next().contenttime;
				int diff = getTimeDiff(timenow, time4item);
				if(diff<0) iter.remove();
				if(diff>timeIntervalThreshold)iter.remove();
			}
		}catch(Exception e) {
			return;
		}
	}
	
	protected int getTimeDiff(Date timenow, Date timelast) {
		int diff = (int)(long)((timenow.getTime() - timelast.getTime()) / 1000);
		return diff;
	}
}
