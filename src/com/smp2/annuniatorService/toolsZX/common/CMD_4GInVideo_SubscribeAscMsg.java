package com.smp2.annuniatorService.toolsZX.common;

import java.text.SimpleDateFormat;
import java.util.Date;

import com.alibaba.fastjson.JSONObject;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_4GInVideo_SubscribeAscMsg extends RequestCmdOperationObject{
	public CMD_4GInVideo_SubscribeAscMsg() {
		super("SubscribeAscMsg");
	}
	
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		//JSONObject rtnmap = wsClient.getCmdAnswer_common(this, signalIP, 1, 5000);
		JSONObject rtnmap = wsClient.send2SignalConnector(this, signalIP, 5000);
		System.out.println("[CMD_4GInVideo_SubscribeAscMsg]rtnmap="+rtnmap.toJSONString());
		return rtnmap;
	}
	
	protected String getSysDatetime() {
        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        return format.format(new Date());
	}
}
