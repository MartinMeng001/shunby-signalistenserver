package com.smp.sysSet.action;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.opensymphony.xwork2.ModelDriven;
import com.smp.base.BaseAction;
import com.smp.sysSet.domain.AlphaRemoteGuardEvent;
import com.smp.sysSet.domain.AlphaRemoteGuardParams;
import com.smp.sysSet.serviceImpl.AlphaRemoteGuardEventService;

public class AlphaRemoteGuardEventAction {
	private static final long serialVersionUID = 1L;
	private AlphaRemoteGuardEventService alphaRemoteGuardEventService = new AlphaRemoteGuardEventService();
	private AlphaRemoteGuardEvent guardEvent = new AlphaRemoteGuardEvent();
	
	// query params
	private long GuardEventId=0;
	private String fromdate;
	private String todate;
	
	public AlphaRemoteGuardEventAction(){
		
	}

	public String getFromdate() {
		return fromdate;
	}

	public void setFromdate(String fromdate) {
		this.fromdate = fromdate;
	}

	public String getTodate() {
		return todate;
	}

	public void setTodate(String todate) {
		this.todate = todate;
	}
	
	public long getGuardEventId() {
		return GuardEventId;
	}

	public void setGuardEventId(long guardEventId) {
		GuardEventId = guardEventId;
	}

	// internal method
	public int SaveGuardInfo2DB(Date guardtime, String guardinfo, String deviceid) throws Exception{
		System.out.println("SaveGuardInfo2DB guardinfo="+guardinfo+" deviceid="+deviceid);
		AlphaRemoteGuardParamsAction guardparamsAction = new AlphaRemoteGuardParamsAction();
		AlphaRemoteGuardParams guardparams = guardparamsAction.queryRemoteGuardParamsByDeviceId(deviceid); //System.out.println("guardparams is null?"+guardparams==null?"true":"false");
		AlphaRemoteGuardEvent aresult = new AlphaRemoteGuardEvent();
		aresult.setGuardTime(guardtime);	//System.out.println("guardparams 1");
		aresult.setGuardInfo(guardinfo);	//System.out.println("guardparams 2");
		aresult.setDeviceId(guardparams.getDeviceId());		//System.out.println("guardparams 3");
		aresult.setBelongUnit(guardparams.getBelongUnit());	//System.out.println("guardparams 4");
		aresult.setBelongPerson(guardparams.getBelongPerson());	//System.out.println("guardparams 5");
		alphaRemoteGuardEventService.save(aresult);	//System.out.println("guardparams 6");
		return 1;
	}
	// interface method
	public String testAdd() throws Exception {
		AlphaRemoteGuardEvent aresult = new AlphaRemoteGuardEvent();
		aresult.setGuardTime(new Date());
		aresult.setGuardInfo("INFO");
		aresult.setDeviceId("100LLL");
		aresult.setBelongUnit("A");
		aresult.setBelongPerson("A01");

		String sd = alphaRemoteGuardEventService.save(aresult);
		//System.out.println("testAdd entered");
		Map map = new HashMap();
		map.put("result", "ok");//sd.toString()
		//resultObj = JSONObject.fromObject(map);
		return sd;	//"success";
	}
	public String deleteRemoteGuardEvent() throws Exception{
		Integer guardindex = (int)this.GuardEventId;
		String sd = alphaRemoteGuardEventService.delete(guardindex);
		//System.out.println("testAdd entered");
		Map map = new HashMap();
		map.put("result", "ok");//sd.toString()
		//resultObj = JSONObject.fromObject(map);
		return "success";
	}
	public String queryRemoteGuardEventAll() throws Exception{
		List<AlphaRemoteGuardEvent> resultlist=null;
		try {
			resultlist = alphaRemoteGuardEventService.findAll();
		}catch(Exception e) {
			System.out.println("queryRemoteGuardParamsAll exception "+e.toString());
		}
		Map map = new HashMap();
		ArrayList<Object> temp = new ArrayList();
		if(resultlist == null) {
			map.put("result", "");
			map.put("rows", "[]");
		}else {
			try {
				map.put("result", "ok");//
				
				for(int i=0;i<resultlist.size();i++) {
					AlphaRemoteGuardEvent data = (AlphaRemoteGuardEvent)resultlist.get(i);
					Map<String, Object> item = new HashMap<>();
					item.put("id", data.getGuardId());
					item.put("GuardInfo", data.getGuardInfo());
					DateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss"); 
					String t1 = df.format(data.getGuardTime());
					item.put("guardTime", t1);
					item.put("DeviceId", data.getDeviceId());
					item.put("UnitInfo", data.getBelongUnit());
					item.put("PersonInfo", data.getBelongPerson());
					temp.add(item);
				}
				map.put("rows", temp);
			}catch(Exception e) {
				System.out.println("result exception "+e.toString());
			}
		}
		//resultObj = JSONObject.fromObject(map);
		return "success";
	}
	public String queryRemoteGuardEventByTime() throws Exception{
		System.out.println("this.fromDate"+this.fromdate);
		System.out.println("this.toDate="+this.todate);

		List<AlphaRemoteGuardEvent> resultlist=null;
		try {
			DateFormat df1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss"); 
			Date begindate = df1.parse(this.fromdate);
			Date enddate = df1.parse(this.todate);	
			resultlist = alphaRemoteGuardEventService.findBetween(begindate, enddate);
		}catch(Exception e) {
			System.out.println("queryRemoteGuardEventByTime exception "+e.toString());
		}
		Map map = new HashMap();
		ArrayList<Object> temp = new ArrayList();
		if(resultlist == null) {
			map.put("result", "");
			map.put("rows", "[]");
		}else {
			try {
				map.put("result", "ok");//
				
				for(int i=0;i<resultlist.size();i++) {
					AlphaRemoteGuardEvent data = (AlphaRemoteGuardEvent)resultlist.get(i);
					Map<String, Object> item = new HashMap<>();
					item.put("id", data.getGuardId());
					item.put("GuardInfo", data.getGuardInfo());
					DateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss"); 
					String t1 = df.format(data.getGuardTime());
					item.put("guardTime", t1);
					item.put("DeviceId", data.getDeviceId());
					item.put("UnitInfo", data.getBelongUnit());
					item.put("PersonInfo", data.getBelongPerson());
					temp.add(item);
				}
				map.put("rows", temp);
			}catch(Exception e) {
				System.out.println("queryRemoteGuardEventByTime exception "+e.toString());
			}
		}
		//resultObj = JSONObject.fromObject(map);
		return "success";
	}
}
