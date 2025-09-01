package com.smp2.annuniatorService.toolsZX._5U;

import com.alibaba.fastjson.JSONObject;

import communicate.ownCommand.ownCommandBase;
import communicate.ownCommand.ownVoltageDetectionThresholdEntry;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_5U_254_VoltageDetectionThreshold_get extends RequestCmdOperationObject {
	public CMD_5U_254_VoltageDetectionThreshold_get() {
		super("GetVoltageDetectionThreshold", (byte) ownCommandBase.ownCommandType.InquireSucceedAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.VoltageDetectionThreshold.getIndex());
	}

	public ownVoltageDetectionThresholdEntry Parse_get(JSONObject param) throws Exception {
		byte[] deviceResultBuffer = new byte[] { 4, OperationObject, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 };
		ownVoltageDetectionThresholdEntry ret = new ownVoltageDetectionThresholdEntry(deviceResultBuffer);
		if (param != null && param.getJSONArray("Bytes") != null) {
			byte[] tmp = GetResultData(param.getJSONArray("Bytes"));
			ret = new ownVoltageDetectionThresholdEntry(tmp);
			if (ret.getSucceed()) {
				ret.VoltageValue = (tmp[2] & 0xFF);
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
		// int sigid = param.getIntValue("SIGID");
		// String type = param.getString("type");
		ownVoltageDetectionThresholdEntry rtn = (ownVoltageDetectionThresholdEntry) wsClient.getCmdAnswer_5U(this, signalIP, 1,
				CMD5U_SingletonSetting.getTimeoutMs());
		if(rtn==null) return null;
		JSONObject rtnmap = this.entry2JsonObj(rtn);
		return rtnmap;
	}

	public JSONObject entry2JsonObj(ownVoltageDetectionThresholdEntry rtn) throws Exception {
		JSONObject rtnmap = new JSONObject();

		if (rtn.getSucceed()) {
			rtnmap.put("value", Integer.valueOf(rtn.VoltageValue));
			rtnmap.put("success", "ok");
		} else {
			rtnmap.put("success", "");
		}
		return rtnmap;
	}
}
