package com.smp2.annuniatorService.toolsZX._5U;

import com.alibaba.fastjson.JSONObject;

import communicate.ownCommand.ownCommandBase;
import communicate.ownCommand.ownDiagnosticDebugModeEntry;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_5U_027_DiagnosticDebugMode_get extends RequestCmdOperationObject {
	public CMD_5U_027_DiagnosticDebugMode_get() {
		super("GetDiagnosticDebugMode", (byte) ownCommandBase.ownCommandType.InquireSucceedAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.DiagnosticDebugMode.getIndex());
	}

	public ownDiagnosticDebugModeEntry Parse_get(JSONObject param) throws Exception {
		byte[] deviceResultBuffer = new byte[] { 4, OperationObject, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 };
		ownDiagnosticDebugModeEntry ret = new ownDiagnosticDebugModeEntry(deviceResultBuffer);
		if (param != null && param.getJSONArray("Bytes") != null) {
			byte[] tmp = GetResultData(param.getJSONArray("Bytes"));
			ret = new ownDiagnosticDebugModeEntry(tmp);
			if (ret.getSucceed()) {
				ret.DiagnosticDebugMode = ownDiagnosticDebugModeEntry.DebugMode.IndexOf(tmp[2] & 0xFF);
				if ((tmp[2] & 0x01) != 0)
					ret.lightTroubleDet = 1;
				if ((tmp[2] & 0x02) != 0)
					ret.greenCrashDet = 1;
				if ((tmp[2] & 0x04) != 0)
					ret.redOffDet = 1;
				if ((tmp[2] & 0x08) != 0)
					ret.redGreenSametimeDet = 1;
			}

			return ret;
		}
		return ret;
	}
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		ownDiagnosticDebugModeEntry rtn = (ownDiagnosticDebugModeEntry)wsClient.getCmdAnswer_5U(this, signalIP, 1, CMD5U_SingletonSetting.getTimeoutMs());
		if(rtn==null) return null;
		JSONObject rtnmap = this.entry2JsonObj(rtn);
		return rtnmap;
	}
	public JSONObject entry2JsonObj(ownDiagnosticDebugModeEntry rtn) throws Exception{
		JSONObject rtnmap = new JSONObject();
		
		if (rtn.getSucceed()) {
	         String debugmode = rtn.DiagnosticDebugMode == ownDiagnosticDebugModeEntry.DebugMode.Close ? "0" : "1";
	         debugmode = rtn.DiagnosticDebugMode == ownDiagnosticDebugModeEntry.DebugMode.Open ? "1" : debugmode;
	         debugmode = rtn.DiagnosticDebugMode == ownDiagnosticDebugModeEntry.DebugMode.Debug ? "2" : debugmode;
	         rtnmap.put("debugmode", debugmode);
	         rtnmap.put("lightTroubleDetect", rtn.lightTroubleDet==1?"on":"off");
	         rtnmap.put("greenCrashDetect", rtn.greenCrashDet==1?"on":"off");
	         rtnmap.put("redOffDetect", rtn.redOffDet==1?"on":"off");
	         rtnmap.put("redGreenSametimeDetect", rtn.redGreenSametimeDet==1?"on":"off");
	         rtnmap.put("success", "ok");
		}else {
			rtnmap.put("success", "");
		}
		return rtnmap;
	}
}
