package com.smp2.annuniatorService.toolsZX._4U;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import com.alibaba.fastjson.JSONObject;
import com.smp.common.TimeHelper;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

import communicate.sbCommand.sbCommandBase.sbOperationObject;
import communicate.sbCommand.sbCommandEntry;
import communicate.sbCommand.sbPeriodEntry;
import communicate.sbCommand.sbPeriodListEntry;

public class CMD_4U_8A_GetPrdListCur extends RequestCmdOperationObject {
	public CMD_4U_8A_GetPrdListCur() {
		super("GetPrdListCur");
	}
	public int Version = 0;
	public sbCommandEntry Parse_4U(JSONObject param) throws Exception {
		sbPeriodListEntry ret = new sbPeriodListEntry(sbOperationObject.Known, null);
		Version = 0;
		if(param.containsKey("Version")) {
			Version = param.getIntValue("Version");
		}
		if (param != null && param.getJSONArray("Bytes") != null) {
			byte[] tmp = GetResultData_4U(param.getJSONArray("Bytes"));
			ret = new sbPeriodListEntry(sbOperationObject.GetCurrentPeriod, tmp);

			if (ret.getSucceed()) {
				for (int i = 0; i < tmp.length - 5; i++) {

					sbPeriodEntry _sbCurrentPeriodEntry = new sbPeriodEntry(sbOperationObject.GetCurrentPeriod, tmp);

					_sbCurrentPeriodEntry.setPeriodCode(ret.getDevBuffer()[i + 4] & 0xFF);
					int PeriodCount = ret.getDevBuffer()[i + 5] & 0xFF;
					_sbCurrentPeriodEntry.setRealPeriodCount(PeriodCount % 100);
					_sbCurrentPeriodEntry.setIsEnable(((PeriodCount / 100) == 1));
					_sbCurrentPeriodEntry.setSchemeNo(ret.getDevBuffer()[i + 6] & 0xFF);
					_sbCurrentPeriodEntry.setPeriodNo(ret.getDevBuffer()[i + 7] & 0xFF);
					_sbCurrentPeriodEntry.setStartTimeHour((int) (getFourByte(ret.getDevBuffer()[i + 8], 1) * 10
							+ getFourByte(ret.getDevBuffer()[i + 8], 0)));
					_sbCurrentPeriodEntry.setStartTimeMinute((int) (getFourByte(ret.getDevBuffer()[i + 9], 1) * 10
							+ getFourByte(ret.getDevBuffer()[i + 9], 0)));
					_sbCurrentPeriodEntry.setEndTimeHour((int) (getFourByte(ret.getDevBuffer()[i + 10], 1) * 10
							+ getFourByte(ret.getDevBuffer()[i + 10], 0)));				
					_sbCurrentPeriodEntry.setMode((int) (getFourByte(ret.getDevBuffer()[i + 10], 1) * 16
							+ getFourByte(ret.getDevBuffer()[i + 10], 0)));
					_sbCurrentPeriodEntry.setEndTimeHourMinute((int) (getFourByte(ret.getDevBuffer()[i + 11], 1) * 10
							+ getFourByte(ret.getDevBuffer()[i + 11], 0)));
					_sbCurrentPeriodEntry.setPhasediff((int) (getFourByte(ret.getDevBuffer()[i + 11], 1) * 16
							+ getFourByte(ret.getDevBuffer()[i + 11], 0)));
					if (ret.getDevBuffer()[i + 12] == 0) {
						_sbCurrentPeriodEntry.setStartDateTime(null);
						_sbCurrentPeriodEntry.setEndDateTime(null);
					} 
					else {
						Calendar cal = Calendar.getInstance();
						cal.set(cal.get(Calendar.YEAR),
								(int) (getFourByte(ret.getDevBuffer()[i + 12], 1) * 10
										+ getFourByte(ret.getDevBuffer()[i + 12], 0) - 1),
								(int) (getFourByte(ret.getDevBuffer()[i + 13], 1) * 10
										+ getFourByte(ret.getDevBuffer()[i + 13], 0)),
								0, 0, 0);
						_sbCurrentPeriodEntry.setStartDateTime(cal.getTime());
						cal = Calendar.getInstance();
						cal.set(cal.get(Calendar.YEAR),
								(int) (getFourByte(ret.getDevBuffer()[i + 14], 1) * 10
										+ getFourByte(ret.getDevBuffer()[i + 14], 0) - 1),
								(int) (getFourByte(ret.getDevBuffer()[i + 15], 1) * 10
										+ getFourByte(ret.getDevBuffer()[i + 15], 0)),
								0, 0, 0);
						_sbCurrentPeriodEntry.setEndDateTime(cal.getTime());
					}

					ret.PeriodEntryList.add(_sbCurrentPeriodEntry);
					i = i + 13;
				}

			}

			return ret;
		}
		return ret;
	}
	
	public JSONObject entry2JsonObj(sbPeriodListEntry rtn) throws Exception {
		JSONObject rtnmap = new JSONObject();
		ArrayList<Map<String, Object>> al = new ArrayList<Map<String, Object>>();
		if (rtn.getSucceed()){			
			int i=1;//标示，以便从第一条记录中提取主表记录
			int currentPeriod=0;
			Date now = new Date();
			int currentHour = now.getHours();
			int currentMinute = now.getMinutes();
			for(Iterator iter = rtn.PeriodEntryList.iterator(); iter.hasNext();){ 
				sbPeriodEntry e = (sbPeriodEntry)iter.next();
				if (i==1){
					rtnmap.put("code", e.getPeriodCode());
					rtnmap.put("isenable", e.getIsEnable());
					 
					rtnmap.put("ddfrom", e.getStartDateTime()== null ? "": TimeHelper.format((java.util.Date) e.getStartDateTime()));
					rtnmap.put("ddto", e.getEndDateTime()== null ? "": TimeHelper.format((java.util.Date) e.getEndDateTime()));
					rtnmap.put("periodnum", e.getRealPeriodCount());
				}	
				if(currentHour>e.getStartTimeHour()) {
					currentPeriod=i;
				}else if(currentHour==e.getStartTimeHour()) {
					if(currentMinute>e.getStartTimeMinute()) {
						currentPeriod=i;
					}
				}
				Map<String, Object> m = new HashMap<String, Object>();
				m.put("eventid", e.getPeriodNo());
				m.put("starthour", e.getStartTimeHour());
				m.put("startminute", e.getStartTimeMinute());
				m.put("endhour", e.getEndTimeHour());
				m.put("endminute", e.getEndTimeHourMinute());	
				m.put("mode", e.getMode());
				m.put("phasediff", e.getPhasediff());
				m.put("schemeno", e.getSchemeNo());
				al.add(m);
				
				i++;
			}			
			rtnmap.put("success", "ok");
			rtnmap.put("total", al.size());
			rtnmap.put("currentItem", currentPeriod);
			rtnmap.put("rows", al);	    
	    }else{
	    	rtnmap.put("success", "");	
	    	
	    }
		return rtnmap;
	}
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		sbPeriodListEntry rtn = (sbPeriodListEntry)wsClient.getCmdAnswer_4U(this, signalIP, 0, CMD4U_SingletonSetting.getTimeoutMs());
		if(rtn==null) return null;
		JSONObject rtnmap = this.entry2JsonObj(rtn);
		rtnmap.put("Version", Version);
		return rtnmap;
	}
}
