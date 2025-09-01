package com.smp2.annuniatorService.toolsZX.common;

import java.text.SimpleDateFormat;
import java.util.Date;

import com.alibaba.fastjson.JSONObject;
import com.smp.test.LogTestServer;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;
import com.smp2.collections.StatusSetAllDevices;

public class CMD_4GInVideo_GetSignalList extends RequestCmdOperationObject{
	public CMD_4GInVideo_GetSignalList() {
		super("GetSignalList");
	}
	
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		//JSONObject rtnmap = wsClient.send2SignalConnector(this, signalIP, 1, 5000);
		JSONObject rtnmap = wsClient.send2SignalConnector(this, signalIP, 5000);
		LogTestServer.WriteDebugLog(String.format("CMD_4GInVideo_GetSignalList: %s", rtnmap.toJSONString()));
		return rtnmap;
	}

}
