package com.smp2.annuniatorService.toolsZX.Jari2007;

import java.text.SimpleDateFormat;
import java.util.Date;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;
import com.smp2.annuniatorService.toolsZX.Jari2007.CMD_Jari_LaneParamTable_set.LaneParam;

public class CMD_Jari_SignalTime_set extends RequestCmdOperationObject {
	public CMD_Jari_SignalTime_set(String signal_time) {// 2021-11-15 15:30:08
		super("SetSignalTime", (byte) Jari2007_common.JariCommandType.SetUpAnswer.getIndex(),
				(byte) Jari2007_common.JariOperationObjectType.CommonTime.getIndex());
		SignalTime = new String(signal_time);
	}
	public CMD_Jari_SignalTime_set() {// 2021-11-15 15:30:08
		super("SetSignalTime", (byte) Jari2007_common.JariCommandType.SetUpAnswer.getIndex(),
				(byte) Jari2007_common.JariOperationObjectType.CommonTime.getIndex());
	}
	
	public String SignalTime = "";
	
	public JSONObject Parse_Jari2007(JSONObject param, String RspType) {
		try {
			/*
			 * System.out.println(param.toJSONString()); Jari2007_JsonBase obj = new
			 * Jari2007_JsonBase(); if("ERR".equals(RspType)) { obj.setSuccess(false);
			 * if(param.containsKey("ErrorInfo"))
			 * obj.setErrInfo(param.get("ErrorInfo").toString()); } return obj;
			 */
			if("ERR".equals(RspType)) {
				param.put("success", "");
			} else {
				param.put("success", "ok");
			}
		} catch (Exception e) {
			param.put("success", "");
			System.out.println("Parse_Jari2007 err : "+e.toString());
		}
		return param;
	}
	
	protected void jsonobj2params(JSONObject param) {
		SimpleDateFormat sdf = new SimpleDateFormat( "yyyy-MM-dd HH:mm:ss" );
		SignalTime = sdf.format( new Date() );
		//SignalTime = param.getString("SignalTime");
	}
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		jsonobj2params(param);
		JSONObject rtnmap = wsClient.getCmdAnswer_Jari2007(this, signalIP, 4, 5000);
		//JSONObject rtnmap = this.entry2JsonObj(rtn);
		return rtnmap;
	}
}
