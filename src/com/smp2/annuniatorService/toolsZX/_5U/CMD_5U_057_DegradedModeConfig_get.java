package com.smp2.annuniatorService.toolsZX._5U;


import com.alibaba.fastjson.JSONObject;

import communicate.ownCommand.ownCommandBase;
import communicate.ownCommand.ownDegradedModeConfigEntry;

import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_5U_057_DegradedModeConfig_get extends RequestCmdOperationObject {
	public CMD_5U_057_DegradedModeConfig_get() {
		super("GetDegradedModeConfig", (byte) ownCommandBase.ownCommandType.InquireSucceedAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.DegradedModeConfig.getIndex());
	}

	public ownDegradedModeConfigEntry Parse_get(JSONObject param) throws Exception {
		byte[] deviceResultBuffer = new byte[] { 4, OperationObject, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 };
		ownDegradedModeConfigEntry ret = new ownDegradedModeConfigEntry(deviceResultBuffer);
		if (param != null && param.getJSONArray("Bytes") != null) {
			byte[] tmp = GetResultData(param.getJSONArray("Bytes"));
			ret = new ownDegradedModeConfigEntry(tmp);
			if (ret.getSucceed()) {
				ret._DegradedMode = ownDegradedModeConfigEntry.DegradedMode.IndexOf(tmp[2] & 0xFF);
			}
			return ret;
		}
		return ret;
	}
	
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception {
		if (wsClient == null)
			return null;
//		if (param == null)
//			return null;
//		int sigid = param.getIntValue("SIGID");
		ownDegradedModeConfigEntry rtn = (ownDegradedModeConfigEntry) wsClient.getCmdAnswer_5U(this, signalIP, 1, CMD5U_SingletonSetting.getTimeoutMs());
		if(rtn==null) return null;
		JSONObject rtnmap = this.entry2JsonObj(rtn);
		return rtnmap;
	}

	public JSONObject entry2JsonObj(ownDegradedModeConfigEntry rtn) throws Exception {
		JSONObject rtnmap = new JSONObject();

		if (rtn.getSucceed()) {
			try {
			       rtnmap.put("mode", rtn._DegradedMode.getIndex());
			       //rtnmap.put("timetype", rtn.CheckTimeType == ownCheckTimeEntry.ownCheckTimeType.GPS ? "gps" : "server");
			       rtnmap.put("success", "ok");
			} catch (Exception e) {
				rtnmap.put("success", "");
			}
		} else {
			rtnmap.put("success", "");
		}
		return rtnmap;
	}
}
