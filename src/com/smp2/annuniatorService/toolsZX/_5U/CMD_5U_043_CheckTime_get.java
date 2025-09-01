package com.smp2.annuniatorService.toolsZX._5U;

import com.alibaba.fastjson.JSONObject;

import communicate.ownCommand.ownCheckTimeEntry;
import communicate.ownCommand.ownCommandBase;

import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_5U_043_CheckTime_get extends RequestCmdOperationObject {
	public CMD_5U_043_CheckTime_get() {
		super("GetCheckTime", (byte) ownCommandBase.ownCommandType.InquireSucceedAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.CheckTime.getIndex());
	}

	public ownCheckTimeEntry Parse_get(JSONObject param) throws Exception {
		byte[] deviceResultBuffer = new byte[] { 4, OperationObject, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 };
		ownCheckTimeEntry ret = new ownCheckTimeEntry(deviceResultBuffer);
		if (param != null && param.getJSONArray("Bytes") != null) {
			byte[] tmp = GetResultData(param.getJSONArray("Bytes"));
			ret = new ownCheckTimeEntry(tmp);
			if (ret.getSucceed()) {
				ret.CheckTimeType = ownCheckTimeEntry.ownCheckTimeType.IndexOf(tmp[2] & 0xFF);
				ret.Interval = byteArrayToInt(new byte[] { (byte) (tmp[3] & 0xFF), (byte) (tmp[4] & 0xFF),
						(byte) (tmp[5] & 0xFF), (byte) (tmp[6] & 0xFF) });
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
		ownCheckTimeEntry rtn = (ownCheckTimeEntry) wsClient.getCmdAnswer_5U(this, signalIP, 1, CMD5U_SingletonSetting.getTimeoutMs());
		if(rtn==null) return null;
		JSONObject rtnmap = this.entry2JsonObj(rtn);
		return rtnmap;
	}

	public JSONObject entry2JsonObj(ownCheckTimeEntry rtn) throws Exception {
		JSONObject rtnmap = new JSONObject();

		if (rtn.getSucceed()) {
			rtnmap.put("Interval", Integer.valueOf(rtn.Interval));
			rtnmap.put("timetype", rtn.CheckTimeType == ownCheckTimeEntry.ownCheckTimeType.GPS ? "gps" : "server");
			rtnmap.put("success", "ok");
		} else {
			rtnmap.put("success", "");
		}
		return rtnmap;
	}
}
