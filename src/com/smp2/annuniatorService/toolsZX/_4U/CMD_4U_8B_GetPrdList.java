package com.smp2.annuniatorService.toolsZX._4U;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.smp.common.TimeHelper;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;
import com.smp2.collections.StatusSetAllDevices;

import communicate.sbCommand.sbCommandBase.sbOperationObject;
import communicate.sbCommand.sbCommandEntry;
import communicate.sbCommand.sbPeriodEntry;
import communicate.sbCommand.sbPeriodListEntry;

public class CMD_4U_8B_GetPrdList extends RequestCmdOperationObject {
	public CMD_4U_8B_GetPrdList(int periodCode) {
		super("GetPrdList");
		PrdDateCode = periodCode;
	}
	
	public int PrdDateCode;
	public int version = 0;
	
	public sbCommandEntry Parse_4U(JSONObject param) throws Exception
    {
		sbPeriodListEntry ret = new sbPeriodListEntry(sbOperationObject.Known, null);
		version = 0;
		if(param.containsKey("Version")) {
			version = param.getIntValue("Version");
		}
		if (param != null && param.getJSONArray("Bytes") != null) {
			byte[] tmp = GetResultData_4U(param.getJSONArray("Bytes"));
			ret = new sbPeriodListEntry(sbOperationObject.GetSpecifiedPeriod, tmp);

			if (ret.getSucceed()) {

				for (int i = 0; i < tmp.length - 5; i++) {
					sbPeriodEntry _sbPeriodEntry = new sbPeriodEntry(sbOperationObject.GetCurrentPeriod, tmp);
					_sbPeriodEntry.setPeriodCode(ret.getDevBuffer()[i + 4] & 0xFF);
					int PeriodCount = ret.getDevBuffer()[i + 5] & 0xFF;
					_sbPeriodEntry.setRealPeriodCount(PeriodCount % 100);
					_sbPeriodEntry.setIsEnable(((PeriodCount / 100) == 1));
					_sbPeriodEntry.setSchemeNo(ret.getDevBuffer()[i + 6] & 0xFF);
					_sbPeriodEntry.setPeriodNo(ret.getDevBuffer()[i + 7] & 0xFF);
					_sbPeriodEntry.setStartTimeHour((int) (getFourByte(ret.getDevBuffer()[i + 8], 1) * 10
							+ getFourByte(ret.getDevBuffer()[i + 8], 0)));
					_sbPeriodEntry.setStartTimeMinute((int) (getFourByte(ret.getDevBuffer()[i + 9], 1) * 10
							+ getFourByte(ret.getDevBuffer()[i + 9], 0)));
					_sbPeriodEntry.setEndTimeHour((int) (getFourByte(ret.getDevBuffer()[i + 10], 1) * 10
							+ getFourByte(ret.getDevBuffer()[i + 10], 0)));
					_sbPeriodEntry.setMode((int) (getFourByte(ret.getDevBuffer()[i + 10], 1) * 16
							+ getFourByte(ret.getDevBuffer()[i + 10], 0)));
					_sbPeriodEntry.setEndTimeHourMinute((int) (getFourByte(ret.getDevBuffer()[i + 11], 1) * 10
							+ getFourByte(ret.getDevBuffer()[i + 11], 0)));
					_sbPeriodEntry.setPhasediff((int) (getFourByte(ret.getDevBuffer()[i + 11], 1) * 16
							+ getFourByte(ret.getDevBuffer()[i + 11], 0)));
					if (ret.getDevBuffer()[i + 12] == 0) {
						_sbPeriodEntry.setStartDateTime(null);
						_sbPeriodEntry.setEndDateTime(null);
					} else {
						try {
							Calendar cal = Calendar.getInstance();
							cal.set(cal.get(Calendar.YEAR),
									(int) (getFourByte(ret.getDevBuffer()[i + 12], 1) * 10
											+ getFourByte(ret.getDevBuffer()[i + 12], 0) - 1),
									// Integer.parseInt(sbCommunicateCore.GetHexString(ret.getDevBuffer()[i +
									// 15]).trim()),
									(int) (getFourByte(ret.getDevBuffer()[i + 13], 1) * 10
											+ getFourByte(ret.getDevBuffer()[i + 13], 0)),
									0, 0, 0);
							_sbPeriodEntry.setStartDateTime(cal.getTime());
						} catch (Exception ex) {
							System.out.println(ex.toString());
						}
						try {
							Calendar cal = Calendar.getInstance();
							cal.set(cal.get(Calendar.YEAR),
									// (int)(ConvertToHex((ret.getDevBuffer()[i + 14]
									// &0xFF)<10?("0"+String.valueOf(ret.getDevBuffer()[i + 14]
									// &0xFF)):(String.valueOf(ret.getDevBuffer()[i + 14] &0xFF)))-1),
									(int) (getFourByte(ret.getDevBuffer()[i + 14], 1) * 10
											+ getFourByte(ret.getDevBuffer()[i + 14], 0) - 1),
									// Integer.parseInt(sbCommunicateCore.GetHexString(ret.getDevBuffer()[i +
									// 15]).trim()),
									(int) (getFourByte(ret.getDevBuffer()[i + 15], 1) * 10
											+ getFourByte(ret.getDevBuffer()[i + 15], 0)),
									0, 0, 0);
							_sbPeriodEntry.setEndDateTime(cal.getTime());
							//System.out.println("month:" + sbCommunicateCore.GetHexString((byte) (ret.getDevBuffer()[i + 14] - 1)).trim());
						} catch (Exception ex) {
							System.out.println(ex.toString());
						}
					}

					ret.PeriodEntryList.add(_sbPeriodEntry);
					i = i + 13;
				}

			}

			return ret;
	    }
		return ret;
    }
	
	public CMD_4U_8B_GetPrdList() {
		super("GetPrdList");
	}
	
	protected String getModeByDayplanid(int dayplanid) {
		switch(dayplanid) {
		case 0: return "平时";
		case 1: //return "平时";
		case 2:
		case 3:
		case 4:
		case 5:
		case 6:
		case 7:	return "周计划";
		case 8: //return "周计划";
		case 9:
		case 10:
		case 11:
		case 12:
		case 13:
		case 14:
		case 15:
		case 16:
		case 17:
		case 18:
		case 19: return "特殊调度";
		case 20: return "行人请求";
		case 21: //return "行人请求";
		case 22:
		case 23:
		case 24:
		case 25:
		case 26:
		case 27:
		case 28:
		case 29: return "节假日调度";
		//case 30: return "节假日调度";
		}
		return "未知";
	}
	protected JSONObject getSchemeById(int schemeid, String controlmode, String signalIP, WebSocketClientStart wsClient) throws Exception{
		CMD_4U_C0_GetProject schemeGet = new CMD_4U_C0_GetProject();//(int schemeid, String modestr, boolean beGreen, int phasediff, String signalIP, WebSocketClientStart wsClient)
		JSONObject obj = schemeGet.getSchemeItem(schemeid, controlmode, false, 0, signalIP, wsClient);
		return obj;
	}
	protected String convModeToString(int mode) {
		String ret = "";
		switch(mode) {
		case 0: ret="多时段控制"; break;
		case 1: ret="感应控制"; break;
		case 2: ret="行人过街控制"; break;
		case 3: ret="无线缆控制"; break;
		case 4: ret="绿波带控制"; break;
		case 5: ret="半感应控制"; break;
		}
		return ret;
	}
	protected JSONObject schemeExportFmt1(sbPeriodListEntry rtn, int dayplanid, String signalIP, WebSocketClientStart wsClient) throws Exception {
		JSONObject rtnmap = new JSONObject();
		JSONArray al = new JSONArray();
		int maxstages = 0;
		if (rtn.getSucceed()){			
			int i=1;//标示，以便从第一条记录中提取主表记录
			for(Iterator iter = rtn.PeriodEntryList.iterator(); iter.hasNext();){ 
				sbPeriodEntry e = (sbPeriodEntry)iter.next();
				JSONObject m = new JSONObject();
				int schemeno = e.getSchemeNo();
				if(schemeno<1 || schemeno>180) continue;
				//m.put("timeSlice", String.format("%tR", e.getStartDateTime()));		
				m.put("timeSlice", String.format("%02d:%02d", e.getStartTimeHour(), e.getStartTimeMinute()));		
				m.put("schemeNo", String.format("方案%d", schemeno)); //System.out.println("schemeno = "+schemeno);
				if(schemeno==39) {
					m.put("mode", "黄闪");
					m.put("cycle", "0s");
					m.put("coordPhase", "0");
					m.put("phasediff", "0s");
					m.put("stages", new JSONArray());
				}else if(schemeno==40){
					m.put("mode", "灭灯");
					m.put("cycle", "0s");
					m.put("coordPhase", "0");
					m.put("phasediff", "0s");
					m.put("stages", new JSONArray());
				}else{
					if(version==1)m.put("mode", convModeToString(e.getMode()));
					else m.put("mode", getModeByDayplanid(dayplanid));
					JSONObject objitem = getSchemeById(schemeno, getModeByDayplanid(dayplanid), signalIP, wsClient);
					if("ok".equals(objitem.getString("success"))==false){
						m.put("cycle", "0s");
						m.put("coordPhase", "0");
						m.put("phasediff", "0s");
						m.put("stages", new JSONArray());
					}else {
						if(maxstages<objitem.getIntValue("stageNums")) {
							maxstages = objitem.getIntValue("stageNums");
						}
						m.put("cycle", objitem.getString("cycle"));
						m.put("coordPhase", objitem.getString("coordPhase"));
						if(version==1)m.put("phasediff", e.getPhasediff()+"s");
						else m.put("phasediff", objitem.getString("phasediff"));
						m.put("stages", objitem.getJSONArray("stages"));
					}					
				}

//				if (i==1){
//					rtnmap.put("code", e.getPeriodCode());
//					rtnmap.put("isenable", e.getIsEnable());
//					 
//					rtnmap.put("ddfrom", e.getStartDateTime()== null ? "": TimeHelper.format((java.util.Date) e.getStartDateTime()));
//					rtnmap.put("ddto", e.getEndDateTime()== null ? "": TimeHelper.format((java.util.Date) e.getEndDateTime()));
//					rtnmap.put("periodnum", e.getRealPeriodCount());
//				}	
//				Map<String, Object> m = new HashMap<String, Object>();
//				m.put("eventid", e.getPeriodNo());
//				m.put("starthour", e.getStartTimeHour());
//				m.put("startminute", e.getStartTimeMinute());
//				m.put("endhour", e.getEndTimeHour());
//				m.put("endminute", e.getEndTimeHourMinute());			
//				m.put("schemeno", e.getSchemeNo());
				al.add(m);
				
				i++;
			}		
			rtnmap.put("CrossName", StatusSetAllDevices.getCrossUnitByIP(signalIP)==null?"":StatusSetAllDevices.getCrossUnitByIP(signalIP).getCrossParam_name());
			rtnmap.put("MaxStageNums", maxstages);
			rtnmap.put("SchemeArray", al);		
	    	rtnmap.put("success", "ok");	 
	    }else{
	    	rtnmap.put("CrossName", StatusSetAllDevices.getCrossUnitByIP(signalIP)==null?"":StatusSetAllDevices.getCrossUnitByIP(signalIP).getCrossParam_name());
	    	rtnmap.put("SchemeArray", new JSONArray());	
	    	rtnmap.put("success", "");		
	    }
		return rtnmap;
	}
	public JSONObject entry2JsonObj(sbPeriodListEntry rtn) throws Exception {
		JSONObject rtnmap = new JSONObject();
		ArrayList<Map<String, Object>> al = new ArrayList<Map<String, Object>>();
		int currentPeriod=0;
		Date now = new Date();
		int currentHour = now.getHours();
		int currentMinute = now.getMinutes();
		if (rtn.getSucceed()){			
			int i=1;//标示，以便从第一条记录中提取主表记录
			for(Iterator iter = rtn.PeriodEntryList.iterator(); iter.hasNext();){ 
				sbPeriodEntry e = (sbPeriodEntry)iter.next();
				if (i==1){
					rtnmap.put("code", e.getPeriodCode());
					rtnmap.put("isenable", e.getIsEnable());
					 
					rtnmap.put("ddfrom", e.getStartDateTime()== null ? "": TimeHelper.format((java.util.Date) e.getStartDateTime()));
					rtnmap.put("ddto", e.getEndDateTime()== null ? "": TimeHelper.format((java.util.Date) e.getEndDateTime()));
					rtnmap.put("mode", e.getMode());
					rtnmap.put("phasediff", e.getPhasediff());
					rtnmap.put("periodnum", e.getRealPeriodCount());
				}	
//				if(currentHour>e.getStartTimeHour()) {
//					currentPeriod=i;
//				}else if(currentHour==e.getStartTimeHour()) {
//					if(currentMinute>e.getStartTimeMinute()) {
//						currentPeriod=i;
//					}
//				}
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
			
			rtnmap.put("rows", al);	    
	    }else{
	    	rtnmap.put("success", "");	
	    	
	    }
		return rtnmap;
	}
	public JSONObject entry2JsonObjV2(sbPeriodListEntry rtn, String signalIP, WebSocketClientStart wsClient) throws Exception {
		JSONObject rtnmap = new JSONObject();
		ArrayList<Map<String, Object>> al = new ArrayList<Map<String, Object>>();
		int currentPeriod=0;
		Date now = new Date();
		int currentHour = now.getHours();
		int currentMinute = now.getMinutes();
		if (rtn.getSucceed()){			
			int i=1;//标示，以便从第一条记录中提取主表记录
			for(Iterator iter = rtn.PeriodEntryList.iterator(); iter.hasNext();){ 
				sbPeriodEntry e = (sbPeriodEntry)iter.next();
				if (i==1){
					rtnmap.put("code", e.getPeriodCode());
					rtnmap.put("isenable", e.getIsEnable());
					 
					rtnmap.put("ddfrom", e.getStartDateTime()== null ? "": TimeHelper.format((java.util.Date) e.getStartDateTime()));
					rtnmap.put("ddto", e.getEndDateTime()== null ? "": TimeHelper.format((java.util.Date) e.getEndDateTime()));
					rtnmap.put("mode", e.getMode());
					rtnmap.put("phasediff", e.getPhasediff());
					rtnmap.put("periodnum", e.getRealPeriodCount());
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
				if(e.getSchemeNo()==39)m.put("cycle", 0);
				else if(e.getSchemeNo()==40)m.put("cycle", 0);
				else {
					try {
						JSONObject objitem = getSchemeById(e.getSchemeNo(), "", signalIP, wsClient);
						if("ok".equals(objitem.getString("success"))==false){
							m.put("cycle", 0);
						}else {
							m.put("cycle", objitem.getString("cycle"));
						}
					}catch(Exception ex) {
						ex.printStackTrace();
						m.put("cycle", 0);
					}
				}
				
				al.add(m);
				
				i++;
			}			
			rtnmap.put("success", "ok");
			rtnmap.put("total", al.size());
			
			rtnmap.put("rows", al);	    
	    }else{
	    	rtnmap.put("success", "");	
	    	
	    }
		return rtnmap;
	}
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		if(param==null) return null;
		PrdDateCode = param.getIntValue("DAYPLANNO");
		int hasCycle = param.getIntValue("hasCycle");
		if(PrdDateCode == -1) {
		    CMD_4U_8A_GetPrdListCur cmd = new CMD_4U_8A_GetPrdListCur();
		    JSONObject rtnmap = cmd.setData(null, signalIP, wsClient);
		    return rtnmap;
		}else if(PrdDateCode >= 100) {
			PrdDateCode -= 100;
			JSONObject rtnmap = new JSONObject();
			sbPeriodListEntry rtn = (sbPeriodListEntry)wsClient.getCmdAnswer_4U(this, signalIP, 0, CMD4U_SingletonSetting.getTimeoutMs());
			if(rtn==null) return null;
			JSONObject rtnmap1 = this.schemeExportFmt1(rtn, PrdDateCode, signalIP, wsClient);
			if(version==0) {
				CMD_4U_EF_GetGreenBand greenBand = new CMD_4U_EF_GetGreenBand();
				JSONObject rtnmap2 = greenBand.ExportDataFlow(new JSONObject(), signalIP, wsClient);
				rtnmap.put("Period", rtnmap1);
				rtnmap.put("Greenband", rtnmap2);
			}else {
				rtnmap.put("Period", rtnmap1);
				rtnmap.put("Greenband", new JSONObject());
			}
			return rtnmap;
		}else {
			sbPeriodListEntry rtn = (sbPeriodListEntry)wsClient.getCmdAnswer_4U(this, signalIP, 0, 5000);
			if(rtn==null) return null;
			if(hasCycle==1) {
				JSONObject rtnmap = this.entry2JsonObjV2(rtn, signalIP, wsClient);
				rtnmap.put("Version", version);
				return rtnmap;
			}else {
				JSONObject rtnmap = this.entry2JsonObj(rtn);
				rtnmap.put("Version", version);
				return rtnmap;
			}	
		}
	}
}
