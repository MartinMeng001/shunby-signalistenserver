package com.smp2.annuniatorService.toolsZX.common;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;
import com.smp2.annuniatorService.toolsZX.GB2017.CMD_GB2017_Action;
import com.smp2.annuniatorService.toolsZX.HLYY2017.CMD_HLYY2017_Action;
import com.smp2.collections.StatusSetAllDevices;

public class CMD_SignalTime_set extends RequestCmdOperationObject {
	public CMD_SignalTime_set(String signalTime) {
		super("SetSignalTime");
		SignalTime = signalTime;
	}	
	public CMD_SignalTime_set() {
		super("SetSignalTime");
	}
	
	public String SignalTime = "";//格式："2021-04-15 11:03:56"
	
	protected void SetTimeStr(String timedata) {
		if("".equals(timedata)) {
	         //SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	         SignalTime = StatusSetAllDevices.getServerTimeInfo();//format.format();//new Date()
		}else {
			SignalTime = timedata;
		}
	}
	protected void clearSignalTimeStatus4New(String signalIP) {
		StatusSetAllDevices.clearSignalTime4New(signalIP);
	}
	protected JSONObject makeGB2017TimeObject(String time) {
		JSONObject ret = new JSONObject();
		try {
			ret.put("index", 101);
			ret.put("CrossIdx", 1);
			ret.put("LocalTime_Status", time);
		}catch(Exception e) {
			e.printStackTrace();
		}
		return ret;
	}
	
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		if(param==null) return null;
		String timedata = param.getString("SignalTime");
		SetTimeStr(timedata);
		
		int type = StatusSetAllDevices.getSignalTypeByIP(signalIP);
		if(type==100) {	// GB2017类型
			JSONObject obj = makeGB2017TimeObject(SignalTime);
			JSONObject ret = CMD_GB2017_Action.getRunningStatusObject(obj, signalIP, wsClient);
			//System.out.println("[GB2017]SetTime "+ret.toJSONString());
			JSONArray errarray = ret.getJSONObject("DataItem").getJSONArray("Error");
			if(errarray.size()>0) {
				ret.put("success", "");
			}else {
				ret.put("success", "ok");
			}			
			return ret;
		}else if(type==102) {
			JSONObject obj = makeGB2017TimeObject(SignalTime);
			JSONObject ret = CMD_HLYY2017_Action.getRunningStatusObject(obj, signalIP, wsClient);
			//System.out.println("[GB2017]SetTime "+ret.toJSONString());
			JSONArray errarray = ret.getJSONObject("DataItem").getJSONArray("Error");
			if(errarray.size()>0) {
				ret.put("success", "");
			}else {
				ret.put("success", "ok");
			}			
			return ret;
		}
		
		JSONObject rtnmap = wsClient.getCmdAnswer_common(this, signalIP, 1, 5000);
		int result = rtnmap.getIntValue("Success");
		if(result == 1) {
			clearSignalTimeStatus4New(signalIP);
			rtnmap.put("success", "ok");
		}else {
			rtnmap.put("success", "");
		}
		//System.out.println("[SignalTimeCommon]SetTime "+rtnmap.toJSONString());
		return rtnmap;
	}
}
