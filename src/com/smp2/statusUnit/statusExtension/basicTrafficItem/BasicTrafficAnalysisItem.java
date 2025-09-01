package com.smp2.statusUnit.statusExtension.basicTrafficItem;

import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

public class BasicTrafficAnalysisItem {
	public boolean beValid=false;
	private int detectorNo;
	private int queueLength;
	private Date queuetime=null;
	List<BasicCarFlowUnit> listAllCarFlowData = new ArrayList<>();
	public BasicTrafficAnalysisItem(int no) {
		detectorNo = no;
		beValid = false;
		listAllCarFlowData.clear();
		queueLength = 0;
	}
	public void setCarFlowItem(BasicCarFlowUnit item) {
		checkValidCarFlowData();
		if(item.datatime!=null)listAllCarFlowData.add(item);
		if(listAllCarFlowData.size()>0)beValid = true;
	}
	public void setQueueLength(int queuelen) {
		queueLength = queuelen;
		queuetime = new Date();
		beValid = true;
	}
	public int getCarFlowData() {
		return getValidCarFlow5min();
	}
	public int getQueueLength() {
		if(queuetime==null) return 0;
		Date now = new Date();
		long timeover = (now.getTime()-queuetime.getTime())/1000;
		if(timeover>300)queueLength=0;
		return queueLength;
	}
	protected void checkValidCarFlowData() {
		Date now = new Date();
		Iterator<BasicCarFlowUnit> iter = listAllCarFlowData.iterator();
		while(iter.hasNext()) {
			BasicCarFlowUnit item = iter.next();
			if(item.datatime==null) {
				iter.remove();
				continue;
			}
			long timeover = (now.getTime()-item.datatime.getTime())/1000;
			if(timeover>300) {
				iter.remove();
			}
		}
	}
	protected int getValidCarFlow5min() {
		int sum = 0;
		Date now = new Date();
		Iterator<BasicCarFlowUnit> iter = listAllCarFlowData.iterator();
		while(iter.hasNext()) {
			BasicCarFlowUnit item = iter.next();
			if(item.datatime==null) {
				iter.remove();
				continue;
			}
			long timeover = (now.getTime()-item.datatime.getTime())/1000;
			if(timeover>300) {
				iter.remove();
			}
			sum += item.carflow;
		}
		return sum;
	}
}
