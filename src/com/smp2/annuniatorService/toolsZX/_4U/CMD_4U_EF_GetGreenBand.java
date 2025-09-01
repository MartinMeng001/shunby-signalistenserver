package com.smp2.annuniatorService.toolsZX._4U;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;
import com.smp2.collections.StatusSetAllDevices;

import communicate.sbCommand.sbCommandBase.sbOperationObject;
import communicate.sbCommand.sbGreenWaveEntry;
import communicate.sbCommand.sbGreenWaveEntry.sbRunningConfigurationEntry;

public class CMD_4U_EF_GetGreenBand extends RequestCmdOperationObject {
	public CMD_4U_EF_GetGreenBand() {
		super("GetGreenBand");
	}

	public sbGreenWaveEntry Parse_4U(JSONObject param) throws Exception {
		sbGreenWaveEntry ret = new sbGreenWaveEntry(sbOperationObject.Known, null);
		if (param != null && param.getJSONArray("Bytes") != null) {
			byte[] tmp = GetResultData_4U(param.getJSONArray("Bytes"));
			ret = new sbGreenWaveEntry(sbOperationObject.QueryGreenWave, tmp);

			if (ret.getSucceed()) {
				int count = 0;
				// 新的协议
				if (ret.getDevBuffer().length > 85) {
					count = (ret.getDevBuffer().length - 3 - 4) / 9;
				} else {
					count = (ret.getDevBuffer().length - 3 - 11) / 9;
				}

				int startbyte = 4;
				for (int i = 0; i < count; i++) {
					sbRunningConfigurationEntry _Entry = ret.NewRunningConfigurationEntry();

					_Entry.setTravelDirection(ret.getDevBuffer()[startbyte], ret.getDevBuffer()[startbyte + 1]);
					Calendar cal = Calendar.getInstance();
					cal.set(cal.get(Calendar.YEAR), cal.get(Calendar.MONTH) + 1, cal.get(Calendar.DATE),
							(int) (getFourByte(ret.getDevBuffer()[startbyte + 2], 1) * 10
									+ getFourByte(ret.getDevBuffer()[startbyte + 2], 0)),
							(int) (getFourByte(ret.getDevBuffer()[startbyte + 3], 1) * 10
									+ getFourByte(ret.getDevBuffer()[startbyte + 3], 0)),
							(int) (getFourByte(ret.getDevBuffer()[startbyte + 4], 1) * 10
									+ getFourByte(ret.getDevBuffer()[startbyte + 4], 0)));
					_Entry.setStartTime(
							(int) (getFourByte(ret.getDevBuffer()[startbyte + 2], 1) * 10
									+ getFourByte(ret.getDevBuffer()[startbyte + 2], 0)),
							(int) (getFourByte(ret.getDevBuffer()[startbyte + 3], 1) * 10
									+ getFourByte(ret.getDevBuffer()[startbyte + 3], 0)));
					_Entry.setStartTime(cal.getTime());

					cal = Calendar.getInstance();
					int phase100 = 0, phase10 = 0, phase = 0;
					phase100 = getFourByte(ret.getDevBuffer()[startbyte + 5], 0);
					phase10 = getFourByte(ret.getDevBuffer()[startbyte + 6], 1);
					phase = getFourByte(ret.getDevBuffer()[startbyte + 6], 0);
					_Entry.setPhaseDiff(phase100, phase10, phase);
					cal.set(cal.get(Calendar.YEAR), cal.get(Calendar.MONTH) + 1, cal.get(Calendar.DATE),
							(int) (getFourByte(ret.getDevBuffer()[startbyte + 5], 1) * 10
									+ getFourByte(ret.getDevBuffer()[startbyte + 5], 0)), // (ret.getDevBuffer()[startbyte
																							// + 5] & 0xFF),
							(int) (getFourByte(ret.getDevBuffer()[startbyte + 6], 1) * 10
									+ getFourByte(ret.getDevBuffer()[startbyte + 6], 0)), // (ret.getDevBuffer()[startbyte
																							// + 6] & 0xFF),
							(int) (getFourByte(ret.getDevBuffer()[startbyte + 7], 1) * 10
									+ getFourByte(ret.getDevBuffer()[startbyte + 7], 0)));// (ret.getDevBuffer()[startbyte
																							// + 7] & 0xFF));
					_Entry.setEndTime(
							(int) (getFourByte(ret.getDevBuffer()[startbyte + 5], 1) * 10
									+ getFourByte(ret.getDevBuffer()[startbyte + 5], 0)),
							(int) (getFourByte(ret.getDevBuffer()[startbyte + 6], 1) * 10
									+ getFourByte(ret.getDevBuffer()[startbyte + 6], 0)));
					_Entry.setEndTime(cal.getTime());
					_Entry.setSchemeNo(ret.getDevBuffer()[startbyte + 8] & 0xFF);

					ret.RunningConfigurationList.add(_Entry);

					startbyte = startbyte + 9;
				}
				if (count < 9) {
					ret.setSpeed(ret.getDevBuffer()[startbyte] & 0xFF);

					ret.setStartDistance((ret.getDevBuffer()[startbyte + 1] & 0xFF) * 256
							+ (ret.getDevBuffer()[startbyte + 2] & 0xFF));
					ret.setEndDistance((ret.getDevBuffer()[startbyte + 5] & 0xFF) * 256
							+ (ret.getDevBuffer()[startbyte + 6] & 0xFF));
				}

			}

			return ret;
		}
		return ret;
	}
	protected JSONObject getSchemeById(int schemeid, String controlmode, int phasediff, String signalIP, WebSocketClientStart wsClient) throws Exception{
		CMD_4U_C0_GetProject schemeGet = new CMD_4U_C0_GetProject();//(int schemeid, String modestr, boolean beGreen, int phasediff, String signalIP, WebSocketClientStart wsClient)
		JSONObject obj = schemeGet.getSchemeItem(schemeid, controlmode, true, phasediff, signalIP, wsClient);
		return obj;
	}
	protected JSONObject schemeExportFmt1(sbGreenWaveEntry rtn, String signalIP, WebSocketClientStart wsClient) throws Exception {
		JSONArray al = new JSONArray();
		JSONObject rtnmap = new JSONObject();
		rtnmap.put("dayplanid", 0);
		rtnmap.put("CrossName", StatusSetAllDevices.getCrossUnitByIP(signalIP)==null?"":StatusSetAllDevices.getCrossUnitByIP(signalIP).getCrossParam_name());
		int maxstages = 0;
		for(int i=0;i<rtn.RunningConfigurationList.size();i++)
		{
			JSONObject item = new JSONObject();
			item.put("timeSlice", String.format("%02d:%02d", rtn.RunningConfigurationList.get(i).getStartHour(),rtn.RunningConfigurationList.get(i).getStartMinute()));
			item.put("mode", "绿波带");
			int schemeno = rtn.RunningConfigurationList.get(i).getSchemeNo();
			if(schemeno<1 || schemeno>180) continue;
			item.put("schemeNo", String.format("方案%d", schemeno));
//			item.put("directionA", rtn.RunningConfigurationList.get(i).getDirectionA());
//			item.put("directionB", rtn.RunningConfigurationList.get(i).getDirectionB());
//			item.put("starthour", rtn.RunningConfigurationList.get(i).getStartHour());
//			item.put("startminute", rtn.RunningConfigurationList.get(i).getStartMinute());
//			item.put("endhour", rtn.RunningConfigurationList.get(i).getEndHour());
//			item.put("endminute", rtn.RunningConfigurationList.get(i).getEndMinute());
//			item.put("phasediff", rtn.RunningConfigurationList.get(i).getPhaseDiff());
//			item.put("schemeno", rtn.RunningConfigurationList.get(i).getSchemeNo());
			JSONObject objitem = getSchemeById(schemeno, "绿波带", rtn.RunningConfigurationList.get(i).getPhaseDiff(), signalIP, wsClient);
			if("ok".equals(objitem.getString("success"))==false){
				item.put("cycle", "0s");
				item.put("coordPhase", "0s");
				item.put("phasediff", "0s");
				item.put("stages", new JSONArray());
			}else {
				if(maxstages<objitem.getIntValue("stageNums")) {
					maxstages = objitem.getIntValue("stageNums");
				}
				item.put("cycle", objitem.getString("cycle"));
				item.put("coordPhase", objitem.getString("coordPhase"));
				item.put("phasediff", objitem.getString("phasediff"));
				item.put("stages", objitem.getJSONArray("stages"));
			}
			
			al.add(item);
		}
		if(rtn.getSucceed()){ 
			rtnmap.put("MaxStageNums", maxstages);
			rtnmap.put("GreenbandSchemeArray", al);		
	    	rtnmap.put("success", "ok");	
    	}else {
	    	rtnmap.put("GreenbandSchemeArray", new JSONArray());	
	    	rtnmap.put("success", "");		
    	}
		return rtnmap;
	}
	
	public JSONObject entry2JsonObj(sbGreenWaveEntry rtn) throws Exception {
		JSONObject rtnmap = new JSONObject();
	    rtnmap.put("speed", rtn.getSpeed());
		rtnmap.put("positive", rtn.getStartDistance());
		rtnmap.put("negative", rtn.getEndDistance());
		ArrayList<Map<String, Object>> items=new ArrayList<Map<String, Object>>();
		for(int i=0;i<rtn.RunningConfigurationList.size();i++)
		{
			Map<String, Object> item=new HashMap<String, Object>();
			item.put("directionA", rtn.RunningConfigurationList.get(i).getDirectionA());
			item.put("directionB", rtn.RunningConfigurationList.get(i).getDirectionB());
			item.put("starthour", rtn.RunningConfigurationList.get(i).getStartHour());
			item.put("startminute", rtn.RunningConfigurationList.get(i).getStartMinute());
			item.put("endhour", rtn.RunningConfigurationList.get(i).getEndHour());
			item.put("endminute", rtn.RunningConfigurationList.get(i).getEndMinute());
			item.put("phasediff", rtn.RunningConfigurationList.get(i).getPhaseDiff());
			item.put("schemeno", rtn.RunningConfigurationList.get(i).getSchemeNo());
			
			items.add(item);
		}
		rtnmap.put("rows", items);
		if(items.size()==6) {
			if(StatusSetAllDevices.get3U4UDataSourceByIP(signalip)==1) {
				rtnmap.put("ver", "1");
			}else {
				rtnmap.put("ver", "0");
			}
		}else {
			rtnmap.put("ver", "1");
		}
		//rtnmap.put("ver", items.size()==6?"0":"1");
	    if(rtn.getSucceed()){ 
	    	rtnmap.put("success", "ok"); 
	    	//WriteCommunicationLog(ip + "查询绿波带参数");  
    	}
		return rtnmap;
	}
	public JSONObject ExportDataFlow(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		signalip = signalIP;
		//if(param==null) return null;
		//ProjectID = param.getIntValue("SchemeNo");
		sbGreenWaveEntry rtn = (sbGreenWaveEntry)wsClient.getCmdAnswer_4U(this, signalIP, 0, CMD4U_SingletonSetting.getTimeoutMs());
		if(rtn==null) return null;
		JSONObject rtnmap = this.schemeExportFmt1(rtn, signalIP, wsClient);
		return rtnmap;
	}
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		signalip = signalIP;
		//if(param==null) return null;
		//ProjectID = param.getIntValue("SchemeNo");
		sbGreenWaveEntry rtn = (sbGreenWaveEntry)wsClient.getCmdAnswer_4U(this, signalIP, 0, CMD4U_SingletonSetting.getTimeoutMs());
		if(rtn==null) return null;
		JSONObject rtnmap = this.entry2JsonObj(rtn);
		return rtnmap;
	}
	private String signalip;
}
