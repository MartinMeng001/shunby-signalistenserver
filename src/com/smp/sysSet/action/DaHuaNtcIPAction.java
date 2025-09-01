package com.smp.sysSet.action;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Vector;
import java.util.stream.Collectors;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.smp.sysSet.domain.A1Ntciptable;
import com.smp.sysSet.domain.A1NtciptableTemp;
import com.smp.sysSet.domain.C1Oiddatatable;
import com.smp.sysSet.serviceImpl.A1NtciptableService;
import com.smp.sysSet.serviceImpl.A1NtciptableTempService;
import com.smp.sysSet.serviceImpl.C1OiddatatableService;
import com.smp2.annuniatorService.toolsZX.Ntcip.DaHuaOID;
import com.smp2.annuniatorService.toolsZX.Ntcip.DaHua_Receiver;
import com.smp2.annuniatorService.toolsZX.Ntcip._DataItem_DaHua;

public class DaHuaNtcIPAction {

	private A1NtciptableService a1ntcipService = new A1NtciptableService();
	private A1NtciptableTempService a1ntcipTempService = new A1NtciptableTempService();
	private C1OiddatatableService ntcipDataService = new C1OiddatatableService();
	private DaHua_Receiver dahuaProtocol = new DaHua_Receiver();
	
	public DaHuaNtcIPAction() {
		
	}
	// 设置oid数据到数据库，如果存在则更新，如果不存在则新建
	public int setAllDataBySigid(int sigid, JSONArray alldata) {				
		if(alldata==null) return 0;
		if(alldata.size()==0) return 1;
		for(int i=0;i<alldata.size();i++) {
			JSONObject item = alldata.getJSONObject(i);
			if(setDataItem(sigid, item)==0) {
				System.out.println("failed to save - " + item.toJSONString());
			}
			
		}
		return 1;
	}
	// 每次只传入一个对象的所有数据，查询到0，则停止
	public Vector<_DataItem_DaHua> getAllDataBySpecList(int sigid, Vector<_DataItem_DaHua> srclst, String guid){
		if(srclst == null) return null;
		if(guid == null) return null;
		if(guid.length() == 0) return null;
		if(srclst.size() == 0) return null;
		try {
			Map<String, _DataItem_DaHua> allSetItems = new HashMap<>();
			// make all basic data item
			for(int i=0;i<srclst.size();i++) {
				_DataItem_DaHua item = srclst.get(i);
				A1Ntciptable ntcipdata = a1ntcipService.findItem(sigid, item.OidName);
				if(ntcipdata!=null) {
					if(dahuaProtocol.checkIndexOidBeZero(item.OidName, ntcipdata.getValuejson())) break;
					if(ntcipdata.getValuejson()==null)item.OidValue="00";
					else item.OidValue = ntcipdata.getValuejson();
					allSetItems.put(item.OidName, item);
				}
			}
			// 从临时表里取出所有数据，更新allSetItems
//			List<A1NtciptableTemp> temps = a1ntcipTempService.findAll(guid);
//			for(A1NtciptableTemp item : temps) {
//				_DataItem_DaHua data = new _DataItem_DaHua();
//				data.OidName = item.getOid();
//				data.OidValue = item.getValuejson();
//				data.OidValueType = item.getValuetype();
//				allSetItems.put(data.OidName, data);
//			}
			if(allSetItems.size()==0) return null;
			return allSetItems.entrySet().stream().map(entry->entry.getValue()).collect(Collectors.toCollection(Vector::new));
		}catch(Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	public Vector<_DataItem_DaHua> getAllDataBySpecListWithTemp(int sigid, Vector<_DataItem_DaHua> srclst, String guid){
		if(srclst == null) return null;
		if(guid == null) return null;
		if(guid.length() == 0) return null;
		if(srclst.size() == 0) return null;
		try {
			Map<String, _DataItem_DaHua> allSetItems = new HashMap<>();
			// make all basic data item
			for(int i=0;i<srclst.size();i++) {
				_DataItem_DaHua item = srclst.get(i);
				A1Ntciptable ntcipdata = a1ntcipService.findItem(sigid, item.OidName);
				if(ntcipdata!=null) {
					if(dahuaProtocol.checkIndexOidBeZero(item.OidName, ntcipdata.getValuejson())) break;
					item.OidValue = ntcipdata.getValuejson();
					allSetItems.put(item.OidName, item);
				}
			}
			// 从临时表里取出所有数据，更新allSetItems
			List<A1NtciptableTemp> temps = a1ntcipTempService.findAll(guid);
			for(A1NtciptableTemp item : temps) {
				_DataItem_DaHua data = new _DataItem_DaHua();
				data.OidName = item.getOid();
				data.OidValue = item.getValuejson();
				data.OidValueType = item.getValuetype();
				allSetItems.put(data.OidName, data);
			}
			if(allSetItems.size()==0) return null;
			return allSetItems.entrySet().stream().map(entry->entry.getValue()).collect(Collectors.toCollection(Vector::new));
		}catch(Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	public String getDataItemByOID(int sigid, String item) {
		if(item==null) return null;
		try {
			A1Ntciptable ntcipdata = a1ntcipService.findItem(sigid, item);
			if(ntcipdata!=null) return ntcipdata.getValuejson();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	// 根据guid读取要下发的oid列表
	public List<A1NtciptableTemp> getAllDataByGuid(String guid){
		try {
			List<A1NtciptableTemp> ret = a1ntcipTempService.findAll(guid);
			return ret;
		}catch(Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	// 根据命令获取命令列表，一般不建议直接传输oid，除非特别简单的查询
	public List<C1Oiddatatable> getAllDataItemByCommand(int command){
		return null;
	}
	
	public JSONObject getScheduleObject(int sigid) {
		findSchedule(sigid);
		return null;
	}
	
	protected int setDataItem(int sigid, JSONObject item) {
		if(item == null) return 0;
		try {
			if(item.getString("OidName")==null) return 0;
			if(item.getString("OidValue")==null) return 0;
			String oiditem = item.getString("OidName");
			A1Ntciptable ntcipdata = a1ntcipService.findItem(sigid, oiditem);
			if(ntcipdata==null) {
				ntcipdata = new A1Ntciptable();
				ntcipdata.setOid(oiditem);
				ntcipdata.setSigid(sigid);
				ntcipdata.setValuejson(item.getString("OidValue"));
				a1ntcipService.save(ntcipdata);
			}else {
				ntcipdata.setOid(oiditem);
				ntcipdata.setSigid(sigid);
				ntcipdata.setValuejson(item.getString("OidValue"));
				a1ntcipService.Update(ntcipdata);
				//a1ntcipService.save(ntcipdata);
			}
			return 1;
		}catch(Exception e) {
			e.printStackTrace();
		}
		return 0;
	}
	// 共120
	/*
	 * 调度逻辑
	 * 如果Date=FE，则所有月为完整月
	 * 如果Date!=FE,检查
	 */
	protected JSONArray findSchedule(int sigid) {
		try {
			JSONArray array = new JSONArray();
			for(int i=0;i<120;i++) {
				String oid = DaHuaOID.getScheduleOID(i, 1);
				A1Ntciptable ntcipdata = a1ntcipService.findItem(sigid, oid);
				if(ntcipdata==null) continue;
				System.out.println("find schedule ["+i+"]="+ntcipdata.getValuejson());
				if("01".equals(ntcipdata.getValuejson())) {
					String month = DaHuaOID.getScheduleOID(i, 2);
					A1Ntciptable monthdata = a1ntcipService.findItem(sigid, month);
					String day = DaHuaOID.getScheduleOID(i, 3);
					A1Ntciptable daydata = a1ntcipService.findItem(sigid, day);
					String dayplan = DaHuaOID.getScheduleOID(i, 5);
					A1Ntciptable dayplandata = a1ntcipService.findItem(sigid, dayplan);
					
					JSONObject obj = new JSONObject();
					obj.put("beginDay", obj);
					obj.put("beginMonth", obj);
					obj.put("datePlanNumber", obj);
					obj.put("endDay", obj);
					obj.put("endMonth", obj);
					obj.put("weekPlanName", obj);
					obj.put("weekPlanNumber", obj);
				}
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return null;
	}
}
