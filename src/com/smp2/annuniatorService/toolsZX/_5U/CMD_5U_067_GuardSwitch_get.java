package com.smp2.annuniatorService.toolsZX._5U;

import com.alibaba.fastjson.JSONObject;

import communicate.ownCommand.ownCommandBase;
import communicate.ownCommand.ownGuardSwitchEntry;

import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_5U_067_GuardSwitch_get extends RequestCmdOperationObject {
	public CMD_5U_067_GuardSwitch_get() {
		super("GetGuardSwitch", (byte) ownCommandBase.ownCommandType.InquireSucceedAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.GuardSwitch.getIndex());
	}
	
	public ownGuardSwitchEntry Parse_get(JSONObject param) throws Exception {
		byte[] deviceResultBuffer = new byte[] { 4, OperationObject, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 };
		ownGuardSwitchEntry ret = new ownGuardSwitchEntry(deviceResultBuffer);
		if (param != null && param.getJSONArray("Bytes") != null) {
			byte[] tmp = GetResultData(param.getJSONArray("Bytes"));
			ret = new ownGuardSwitchEntry(tmp);
			if (ret.getSucceed()) {
				ret.guardSwitch = ((int)tmp[2] & 0xFF);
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
		//int sigid = param.getIntValue("SIGID");
		//String type = param.getString("type");
		ownGuardSwitchEntry rtn = (ownGuardSwitchEntry) wsClient.getCmdAnswer_5U(this,
				signalIP, 1, CMD5U_SingletonSetting.getTimeoutMs());
		if(rtn==null) return null;
		JSONObject rtnmap = this.entry2JsonObj(rtn);
		return rtnmap;
	}

	public JSONObject entry2JsonObj(ownGuardSwitchEntry rtn) throws Exception {
		JSONObject rtnmap = new JSONObject();

		if (rtn.getSucceed()) {
			   rtnmap.put("success", "ok");
			   rtnmap.put("guardswitch", rtn.guardSwitch);
		} else {
			rtnmap.put("success", "");
		}
		return rtnmap;
	}
}
