package com.smp2.annuniatorService.toolsZX._5U;

import java.util.HashSet;
import java.util.Set;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.smp.sysSet.domain.Signalexoutput;
import com.smp.sysSet.domain.Signalexoutputtime;
import com.smp.sysSet.serviceImpl.SignalExoutputService;

import communicate.ownCommand.ownCommandBase;
import communicate.ownCommand.ownTrafficSignsDayplanEntry;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_5U_031_TrafficSignsDayplan_get extends RequestCmdOperationObject {
	public CMD_5U_031_TrafficSignsDayplan_get(int dayplanNo) {
		super("GetTrafficSignsDayplan", (byte) ownCommandBase.ownCommandType.InquireSucceedAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.TrafficSignsDayplan.getIndex());
		DayPlanNo = dayplanNo;
	}
	public CMD_5U_031_TrafficSignsDayplan_get() {
		super("GetTrafficSignsDayplan", (byte) ownCommandBase.ownCommandType.InquireSucceedAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.TrafficSignsDayplan.getIndex());
	}

	public int DayPlanNo = 0;

	public ownTrafficSignsDayplanEntry Parse_get(JSONObject param) throws Exception {
		byte[] deviceResultBuffer = new byte[] { 4, OperationObject, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 };
		ownTrafficSignsDayplanEntry ret = new ownTrafficSignsDayplanEntry(deviceResultBuffer);
		if (param != null && param.getJSONArray("Bytes") != null) {
			byte[] tmp = GetResultData(param.getJSONArray("Bytes"));
			ret = new ownTrafficSignsDayplanEntry(tmp);
			if (ret.getSucceed()) {
				ret.DayplanNo = (tmp[2] & 0xFF);
				int i = 4;
				int phase = 0;
				while (phase < tmp[3]) {
					ownTrafficSignsDayplanEntry.ownTrafficSignsDayplan p = ret.NewTrafficSignsDayplan();

					p.StartHour = (tmp[i] & 0xFF);
					p.StartMinute = (tmp[(i + 1)] & 0xFF);
					p.StartSecond = (tmp[(i + 2)] & 0xFF);
					p.EndHour = (tmp[(i + 3)] & 0xFF);
					p.EndMinute = (tmp[(i + 4)] & 0xFF);
					p.EndSecond = (tmp[(i + 5)] & 0xFF);

					ret.TrafficSignsDayplans.add(p);
					phase++;
					i += 6;
				}
			}

			return ret;
		}
		return ret;
	}
	
	public JSONObject setData(String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		ownTrafficSignsDayplanEntry rtn = (ownTrafficSignsDayplanEntry)wsClient.getCmdAnswer_5U(this, signalIP, 1, CMD5U_SingletonSetting.getTimeoutMs());
		if(rtn==null) return null;
		JSONObject rtnmap = this.entry2JsonObj(rtn);
		return rtnmap;
	}
	public JSONObject setData2(int dayplanno, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		DayPlanNo = dayplanno;
		ownTrafficSignsDayplanEntry rtn = (ownTrafficSignsDayplanEntry)wsClient.getCmdAnswer_5U(this, signalIP, 1, CMD5U_SingletonSetting.getTimeoutMs());
		JSONObject rtnmap = this.entry2JsonObj(rtn);
		return rtnmap;
	}
	public JSONObject setDataCommon(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		if(param==null) return null;
		DayPlanNo = param.getIntValue("DayPlanNo");
		ownTrafficSignsDayplanEntry rtn = (ownTrafficSignsDayplanEntry)wsClient.getCmdAnswer_5U(this, signalIP, 1, CMD5U_SingletonSetting.getTimeoutMs());
		JSONObject rtnmap = this.entry2JsonObj(rtn);
		return rtnmap;
	}
	public JSONObject entry2JsonObj(ownTrafficSignsDayplanEntry rtn, Signalexoutput signalexoutput) throws Exception{
		JSONObject rtnmap = new JSONObject();
		
		if (rtn.getSucceed()) {
			JSONArray array = new JSONArray();
			Set signalexoutputtimes = new HashSet();
	         for (int period = 0; period < rtn.DayplanCount(); period++) {
	        	 JSONObject objitem = new JSONObject();
	             Signalexoutputtime signalexoutputtime = new Signalexoutputtime();
	             ownTrafficSignsDayplanEntry.ownTrafficSignsDayplan oneperiod = (ownTrafficSignsDayplanEntry.ownTrafficSignsDayplan)rtn.TrafficSignsDayplans.get(period);
	   
	             signalexoutputtime.setSignalexoutput(signalexoutput);
	             signalexoutputtime.setStarthour(Integer.valueOf(oneperiod.StartHour));
	             signalexoutputtime.setStartminute(Integer.valueOf(oneperiod.StartMinute));
	             signalexoutputtime.setStartsecond(Integer.valueOf(oneperiod.StartSecond));
	             signalexoutputtime.setEndhour(Integer.valueOf(oneperiod.EndHour));
	             signalexoutputtime.setEndminute(Integer.valueOf(oneperiod.EndMinute));
	             signalexoutputtime.setEndsecond(Integer.valueOf(oneperiod.EndSecond));
	   
	             signalexoutputtimes.add(signalexoutputtime);
	             objitem.put("EndHour", oneperiod.EndHour);
	             objitem.put("EndMinute", oneperiod.EndMinute);
	             objitem.put("EndSecond", oneperiod.EndSecond);
	             objitem.put("StartHour", oneperiod.StartHour);
	             objitem.put("StartMinute", oneperiod.StartMinute);
	             objitem.put("StartSecond", oneperiod.StartSecond);
	             array.add(objitem);
	           }
	           signalexoutput.setSignalexoutputtimes(signalexoutputtimes);
	           signalexoutput.setAvailable("1");
	           new SignalExoutputService().UpdateOne(signalexoutput);
	           rtnmap.put("rows", array);
	           rtnmap.put("success", "ok");
		}else {
			rtnmap.put("success", "");
		}	
		return rtnmap;
	}
	public JSONObject entry2JsonObj(ownTrafficSignsDayplanEntry rtn) throws Exception{
		JSONObject rtnmap = new JSONObject();
		
		if (rtn.getSucceed()) {
			JSONArray array = new JSONArray();
	         for (int period = 0; period < rtn.DayplanCount(); period++) {
	        	 JSONObject objitem = new JSONObject();
	   
	             ownTrafficSignsDayplanEntry.ownTrafficSignsDayplan oneperiod = (ownTrafficSignsDayplanEntry.ownTrafficSignsDayplan)rtn.TrafficSignsDayplans.get(period);

	             objitem.put("EndHour", oneperiod.EndHour);
	             objitem.put("EndMinute", oneperiod.EndMinute);
	             objitem.put("EndSecond", oneperiod.EndSecond);
	             objitem.put("StartHour", oneperiod.StartHour);
	             objitem.put("StartMinute", oneperiod.StartMinute);
	             objitem.put("StartSecond", oneperiod.StartSecond);
	             array.add(objitem);
	           }

	           rtnmap.put("rows", array);
	           rtnmap.put("success", "ok");
		}else {
			rtnmap.put("success", "");
		}	
		return rtnmap;
	}
}
