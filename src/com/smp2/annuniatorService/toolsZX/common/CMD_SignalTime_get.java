package com.smp2.annuniatorService.toolsZX.common;

import java.text.SimpleDateFormat;
import java.util.Date;

import com.alibaba.fastjson.JSONObject;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;
import com.smp2.collections.StatusSetAllDevices;

public class CMD_SignalTime_get extends RequestCmdOperationObject {
	public CMD_SignalTime_get() {
		super("GetSignalTime");
	}
	
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		JSONObject rtnmap = wsClient.getCmdAnswer_common(this, signalIP, 1, 5000);
		int result = rtnmap.getIntValue("Success");
		if(result == 1) {
			rtnmap.put("success", "ok");
			rtnmap.put("systime", getSysDatetime());
			StatusSetAllDevices.ParseRealTimeInfo2_4U(rtnmap, signalIP);
		}else {
			rtnmap.put("success", "");
			rtnmap.put("systime", getSysDatetime());
		}
		return rtnmap;
	}
	
	protected String getSysDatetime() {
        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        return format.format(new Date());
	}
}
