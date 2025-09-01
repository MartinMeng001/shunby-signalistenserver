package com.smp2.annuniatorService.toolsZX._4U;

import java.text.SimpleDateFormat;

import com.alibaba.fastjson.JSONObject;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

import communicate.sbCommand.sbCommandBase.sbOperationObject;
import communicate.sbCommand.sbSignalTimeEntry;
import communicate.sbCommand.sbStandardAnswer;

public class CMD_4U_87_SetSignalTime extends RequestCmdOperationObject {
	public CMD_4U_87_SetSignalTime(sbSignalTimeEntry value) {
		super("SetSignalTime");
		BuildCommandJson(value);
	}
	
	public String SignalTime;//格式："2021-04-15 11:03:56"
	
	public sbStandardAnswer Parse_4U(JSONObject param) throws Exception
	{
		sbStandardAnswer ret = new sbStandardAnswer(sbOperationObject.Known, null);
		if (param != null && param.getJSONArray("Bytes") != null) {
			byte[] tmp = GetResultData_4U(param.getJSONArray("Bytes"));
			ret = new sbStandardAnswer(sbOperationObject.SetSignalTime, tmp);
			return ret;
		}

		return ret;
	}
	public void BuildCommandJson(sbSignalTimeEntry st)
	{
		SimpleDateFormat sdf = new SimpleDateFormat( "yyyy-MM-dd HH:mm:ss" );
		SignalTime = sdf.format( st.getSignalDateTime() );
	}	
	
	public CMD_4U_87_SetSignalTime() {
		super("SetSignalTime");
	}
	public JSONObject Parse_4U1(JSONObject params) throws Exception{
		sbStandardAnswer ret = Parse_4U(params);
		JSONObject retobj=new JSONObject();
		if(ret==null) return retobj;
		if(ret.getSucceed()) {
			retobj.put("success", "ok");
		}else {
			retobj.put("success", "");
		}
		return retobj;
	}
	protected void jsonobj2params(JSONObject param) {
		SignalTime = param.getString("signaltime");
		//System.out.println(param.toJSONString());
		//System.out.println(time);
		//SimpleDateFormat sdf = new SimpleDateFormat( "yyyy-MM-dd HH:mm:ss" );
		//SignalTime = sdf.format( time );
	}
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		if(param==null) return null;
		jsonobj2params(param);
		JSONObject rtnmap = wsClient.getCmdAnswer_4U1(this, signalIP, 0, CMD4U_SingletonSetting.getTimeoutMs());
		//JSONObject rtnmap = this.entry2JsonObj(rtn);
		return rtnmap;
	}
}
