package com.smp2.annuniatorService.toolsZX._5U;

import com.alibaba.fastjson.JSONObject;

import communicate.ownCommand.ownCommandBase;
import communicate.ownCommand.ownDeviceInformationEntry;

import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_5U_028_DeviceInformation_get extends RequestCmdOperationObject {
	public CMD_5U_028_DeviceInformation_get() {
		super("GetDeviceInformation", (byte) ownCommandBase.ownCommandType.InquireSucceedAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.DeviceInformation.getIndex());
	}

	public ownDeviceInformationEntry Parse_get(JSONObject param) throws Exception {
		byte[] deviceResultBuffer = new byte[] { 4, OperationObject, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 };
		ownDeviceInformationEntry ret = new ownDeviceInformationEntry(deviceResultBuffer);
		if (param != null && param.getJSONArray("Bytes") != null) {
			byte[] tmp = GetResultData(param.getJSONArray("Bytes"));
			ret = new ownDeviceInformationEntry(tmp);
			if (ret.getSucceed()) {
				ret.signalDeviceNumber = "";
				ret.signalDeviceNumber = (Integer.valueOf(tmp[2] & 0xFF).toString() + ".");
				ret.signalDeviceNumber = (ret.signalDeviceNumber + Integer.valueOf(tmp[3] & 0xFF).toString() + ".");
				ret.signalDeviceNumber = (ret.signalDeviceNumber + Integer.valueOf(tmp[4] & 0xFF).toString() + ".");
				ret.signalDeviceNumber += Integer.valueOf(tmp[5] & 0xFF).toString();
			}
			return ret;
		}
		return ret;
	}
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		ownDeviceInformationEntry rtn = (ownDeviceInformationEntry)wsClient.getCmdAnswer_5U(this, signalIP, 1, CMD5U_SingletonSetting.getTimeoutMs());
		if(rtn==null) return null;
		JSONObject rtnmap = this.entry2JsonObj(rtn);
		return rtnmap;
	}
	public JSONObject entry2JsonObj(ownDeviceInformationEntry rtn) throws Exception{
		JSONObject rtnmap = new JSONObject();
		
		if (rtn.getSucceed()) {
			     rtnmap.put("code", rtn.signalDeviceNumber);
			     rtnmap.put("mac", "");
			     rtnmap.put("portno", "");
			     rtnmap.put("success", "ok");
		}else {
			rtnmap.put("success", "");
		}

		return rtnmap;
	}
}
