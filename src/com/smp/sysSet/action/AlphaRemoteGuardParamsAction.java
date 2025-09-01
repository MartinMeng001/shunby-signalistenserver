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
import com.smp.sysSet.domain.AlphaRemoteGuardParams;
import com.smp.sysSet.serviceImpl.AlphaRemoteGuardParamsService;

public class AlphaRemoteGuardParamsAction {
	private static final long serialVersionUID = 1L;
	private AlphaRemoteGuardParamsService alphaRemoteGuardParamsService = new AlphaRemoteGuardParamsService();
	private AlphaRemoteGuardParams guardParams = new AlphaRemoteGuardParams();
	
	private long GuardId=0;
	private String DeviceId="";
	private String UnitInfo="";
	private String PersonInfo="";
	
	public AlphaRemoteGuardParamsAction(){
		
	}
	
	public String getDeviceId() {
		return DeviceId;
	}

	public void setDeviceId(String deviceId) {
		DeviceId = deviceId;
	}

	public String getUnitInfo() {
		return UnitInfo;
	}

	public void setUnitInfo(String unitInfo) {
		UnitInfo = unitInfo;
	}

	public String getPersonInfo() {
		return PersonInfo;
	}

	public void setPersonInfo(String personInfo) {
		PersonInfo = personInfo;
	}

	public long getGuardId() {
		return GuardId;
	}

	public void setGuardId(long guardId) {
		GuardId = guardId;
	}

	public String testAdd() throws Exception {
		AlphaRemoteGuardParams aresult = new AlphaRemoteGuardParams();
		//aresult.setResultId(1);
		aresult.setDeviceId("100LLL");
		aresult.setBelongUnit("A");
		aresult.setBelongPerson("A01");

		String sd = alphaRemoteGuardParamsService.save(aresult);
		//System.out.println("testAdd entered");
		Map map = new HashMap();
		map.put("result", "ok");//sd.toString()
		//resultObj = JSONObject.fromObject(map);
		return "success";
	}
	
	public String addRemoteGuardParams() throws Exception{
		AlphaRemoteGuardParams aresult = new AlphaRemoteGuardParams();
		
		aresult.setDeviceId(this.DeviceId);
		aresult.setBelongUnit(this.UnitInfo);
		aresult.setBelongPerson(this.PersonInfo);

		String sd = alphaRemoteGuardParamsService.save(aresult);
		//System.out.println("testAdd entered");
		Map map = new HashMap();
		map.put("result", "ok");//sd.toString()
		//resultObj = JSONObject.fromObject(map);
		return "success";
	}
	public String updateRemoteGuardParams() throws Exception{
		AlphaRemoteGuardParams aresult = new AlphaRemoteGuardParams();
		aresult.setGuardId(this.GuardId);
		aresult.setDeviceId(this.DeviceId);
		aresult.setBelongUnit(this.UnitInfo);
		aresult.setBelongPerson(this.PersonInfo);

		String sd = alphaRemoteGuardParamsService.Update(aresult);
		//System.out.println("testAdd entered");
		Map map = new HashMap();
		map.put("result", "ok");//sd.toString()
		//resultObj = JSONObject.fromObject(map);
		return "success";
	}
	public String deleteRemoteGuardParams() throws Exception{
		Integer guardindex = (int)this.GuardId;
		String sd = alphaRemoteGuardParamsService.delete(guardindex);
		//System.out.println("testAdd entered");
		Map map = new HashMap();
		map.put("result", "ok");//sd.toString()
		//resultObj = JSONObject.fromObject(map);
		return "success";
	}
	public String queryRemoteGuardParamsAll() throws Exception{
		List<AlphaRemoteGuardParams> resultlist=null;
		try {
			resultlist = alphaRemoteGuardParamsService.findAll();
		}catch(Exception e) {
			System.out.println("queryAnalysisResult exception "+e.toString());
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
					AlphaRemoteGuardParams data = (AlphaRemoteGuardParams)resultlist.get(i);
					Map<String, Object> item = new HashMap<>();
					item.put("id", data.getGuardId());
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
	
	// internal method
	public AlphaRemoteGuardParams queryRemoteGuardParamsByDeviceId(String deviceid) throws Exception{
		AlphaRemoteGuardParams item = null;
		try {
			if(deviceid.length()==5)item = alphaRemoteGuardParamsService.likeItemByDeviceId(deviceid);
			else item = alphaRemoteGuardParamsService.queryItemByDeviceId(deviceid);
		}catch(Exception e) {
			
		}
		if(item == null) {
			item = new AlphaRemoteGuardParams(0, deviceid, "未知", "未知");	// 如果该遥控未在数据库中注册，相关信息保存为未知
		}
		return item;
	}

}
