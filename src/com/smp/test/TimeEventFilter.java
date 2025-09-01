package com.smp.test;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

//对事件间隔进行统计
//对事件数量进行统计
//当时间间隔超出范围时
//判断事件数量
//-- 如果数量超过阈值，返回默认信息，清空链表
//-- 如果数量不超过阈值，返回所有信息，清空链表
public class TimeEventFilter {
	public TimeEventFilter(String definfo) {
		eventItems = new ArrayList<MsgMessage>();
		defaultInfo = definfo;
		eventItems.clear();
		System.out.println("TimeEventFilter 初始化");
	}
	
	public void setNewEventItem(MsgMessage item) {
		//System.out.println("setNewEventItem: "+item.content);
		eventItems.add(item);
		//System.out.println("Offline Devices Nums:"+eventItems.size());
	}
	
	public List<MsgMessage> getEventList(Date timenow){
		List<MsgMessage> retlist = null;
		//System.out.println("Offline Devices Nums:"+eventItems.size());
		if(checkEventInterval(timenow) ==  false) {	// 时间超过阈值
			if(eventItems.size() > eventNumsThreshold) {	// 数量超过阈值
				System.out.println("TimeEventFilter 数量超过阈值");
				retlist = getReturnList(0);
			} else {
				System.out.println("TimeEventFilter 数量少于4");
				retlist = getReturnList(1);
			}
			eventItems.clear();
		}else if(eventItems.size() > eventNumsMaxValue) {	// 缓存中的数量超过限制
			System.out.println("TimeEventFilter 缓存中的数量超过限制");
			retlist = getReturnList(0);
			eventItems.clear();
		}
		return retlist;
	}
	
	protected boolean checkEventInterval(Date timenow) {
		boolean ret = true;
		int size = eventItems.size();
		if(size == 0) return ret;
		Date timelast = (Date) eventItems.get(size - 1).contenttime;
		int diff = getTimeDiff(timenow, timelast);
		if(diff>timeIntervalThreshold) ret = false;
		return ret;
	}
	
	protected List<MsgMessage> getReturnList(int type){
		List<MsgMessage> retmsg = new ArrayList<MsgMessage>();
		if(type == 0) {	// 使用默认
			MsgMessage item = new MsgMessage();
			item.content = String.format("%s,数量:%d", defaultInfo, eventItems.size());
			item.contenttime = new Date();
			retmsg.add(item);
		} else {	// 返回全部
			for(int i=0;i<eventItems.size();i++) {
				retmsg.add(eventItems.get(i));
			}
			//retmsg = eventItems;
		}
		return retmsg;
	}
	
	protected int getTimeDiff(Date timenow, Date timelast) {
		int diff = (int)(long)((timenow.getTime() - timelast.getTime()) / 1000);
		return diff;
	}
	
	private String defaultInfo;
	private List<MsgMessage> eventItems = null;
	
	private int timeIntervalThreshold = 10;	// 5s
	private int eventNumsThreshold = 5;		// numbers
	private int eventNumsMaxValue = 100;
	
//	public static void main(String[] args) throws Exception
//	{
//		TimeEventFilter eventFilter = new TimeEventFilter("大面积离线");
//		List<MsgMessage> retdata = null;
//		System.out.println("add to test data");
//		for(int i=0;i<10;i++) {
//			MsgMessage testitem = new MsgMessage();
//			testitem.content = "test";
//			testitem.contenttime = new Date();
//			eventFilter.setNewEventItem(testitem);
//			System.out.println("count for adding : " + (i+1));
//			
//			retdata = eventFilter.getEventList(new Date());
//			if(retdata!=null) {
//				if(retdata.size()>0) {
//					System.out.println("retdata = "+ retdata.get(0).content);System.out.println("retdata = "+ retdata.get(0).content);
//				}
//			}
//			Thread.sleep(1000);
//		}
//
//		System.out.println("No data, wait for data return");
//		
//		
//		for(int i=0;i<10;i++) {
//			System.out.println("time count(s): "+ (i+1));
//			retdata = eventFilter.getEventList(new Date());
//			if(retdata!=null) break;
//			Thread.sleep(1000);
//		}
//		
//		if(retdata == null)System.out.println("No data return, failed to test");
//		System.out.println("Get Data, print:");
//
//		for(int i=0;i<retdata.size();i++) {
//			System.out.println("retdata = "+ retdata.get(i).content);
//		}
//	}
}
