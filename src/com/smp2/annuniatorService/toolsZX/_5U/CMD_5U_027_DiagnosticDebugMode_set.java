package com.smp2.annuniatorService.toolsZX._5U;

import com.alibaba.fastjson.JSONObject;

import communicate.ownCommand.ownCommandAnswerBase;
import communicate.ownCommand.ownCommandBase;
import communicate.ownCommand.ownDiagnosticDebugModeEntry;
import communicate.ownCommand.ownDiagnosticDebugModeSetAnswer;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_5U_027_DiagnosticDebugMode_set extends RequestCmdOperationObject {
	public CMD_5U_027_DiagnosticDebugMode_set(ownDiagnosticDebugModeEntry entry) {
		super("SetDiagnosticDebugMode", (byte) ownCommandBase.ownCommandType.SetUpAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.DiagnosticDebugMode.getIndex());
	}
	
	public ownCommandAnswerBase Parse_set(JSONObject param)  throws Exception
	{
    	//byte [] deviceResultBuffer = new byte[]{CommandType, OperationObject, 0, 0, 0,0,0,0,0,0,0,0,0,0,0};
    	int len = param.getJSONArray("Bytes").size();
    	byte [] deviceResultBuffer = new byte[len];
		for (int i = 0; i < len; i++)
			deviceResultBuffer[i] = param.getJSONArray("Bytes").getByte(i);
    	return new ownDiagnosticDebugModeSetAnswer(deviceResultBuffer);
	}
	public JSONObject Parse_set1(JSONObject params) throws Exception{
		ownCommandAnswerBase ret = Parse_set(params);
		JSONObject retobj=new JSONObject();
		if(ret==null) return retobj;
		if(ret.getSucceed()) {
			retobj.put("success", "ok");
		}else {
			retobj.put("success", "");
		}
		return retobj;
	}	
	public CMD_5U_027_DiagnosticDebugMode_set() {
		super("SetDiagnosticDebugMode", (byte) ownCommandBase.ownCommandType.SetUpAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.DiagnosticDebugMode.getIndex());
	}
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
//		if(param==null) return null;
		jsonobj2params(param);
		JSONObject rtnmap = wsClient.setCmdAnswer1_5U(this, signalIP, 1, CMD5U_SingletonSetting.getTimeoutMs());
		//JSONObject rtnmap = this.entry2JsonObj(rtn);
		return rtnmap;
	}
	protected void jsonobj2params(JSONObject param) {
		//String mode = param.getString("checkmode");
		//DiagnosticDebugMode.CloseAll = 0;	//param.getIntValue("CloseAll");
		DiagnosticDebugMode.OpenLightsDebug = param.getIntValue("debugmode");
		DiagnosticDebugMode.OpenLightsFaultRecord = param.getIntValue("lightTroubleDetect");
		DiagnosticDebugMode.OpenGreenConflictDetect = param.getIntValue("greenCrashDetect");
		DiagnosticDebugMode.OpenRedOffDetect = param.getIntValue("redOffDetect");
		DiagnosticDebugMode.OpenRedGreenDetect = param.getIntValue("redGreenSametimeDetect");
		DiagnosticDebugMode.setCloseAll();
	}
	public DebugMode DiagnosticDebugMode = new DebugMode();
	public class DebugMode{
		public int CloseAll = 1;
		public int OpenLightsDebug = 0;//=1时，以下字段无意义
		public int OpenLightsFaultRecord = 0;
		public int OpenGreenConflictDetect = 0;
		public int OpenRedOffDetect = 0;
		public int OpenRedGreenDetect = 0;
		public void setCloseAll() {
			CloseAll = 1;
			int val = OpenLightsFaultRecord+OpenGreenConflictDetect+OpenRedOffDetect+OpenRedGreenDetect;
			if(val!=0)CloseAll=0;
		}
	}	
}
