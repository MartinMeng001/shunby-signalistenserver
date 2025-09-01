package com.smp2.annuniatorService.toolsZX._5U;

import com.alibaba.fastjson.JSONObject;

import communicate.ownCommand.ownCommandBase;
import communicate.ownCommand.ownExtensionConfigAEntry;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_5U_070_ConfigExtensionA_get extends RequestCmdOperationObject {
	public CMD_5U_070_ConfigExtensionA_get() {
		super("GetConfigExtensionA", (byte) ownCommandBase.ownCommandType.InquireSucceedAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.ConfigExtensionA.getIndex());
	}

	public ownExtensionConfigAEntry Parse_get(JSONObject param) throws Exception {
		byte[] deviceResultBuffer = new byte[] { 4, OperationObject, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 };
		ownExtensionConfigAEntry ret = new ownExtensionConfigAEntry(deviceResultBuffer);
		if (param != null && param.getJSONArray("Bytes") != null) {
			byte[] tmp = GetResultData(param.getJSONArray("Bytes"));
			ret = new ownExtensionConfigAEntry(tmp);
			if (ret.getSucceed()) {
				int quitTime = byteArrayToInt(new byte[] { (byte) (tmp[2] & 0xFF), (byte) (tmp[3] & 0xFF) });
				int personReq = byteArrayToInt(new byte[] { (byte) (tmp[4] & 0xFF), (byte) (tmp[5] & 0xFF) });
				ret.setQuitTime4Remote(quitTime);
				ret.setIntervalTime4PersonReq(personReq);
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
		ownExtensionConfigAEntry rtn = (ownExtensionConfigAEntry) wsClient.getCmdAnswer_5U(this,
				signalIP, 1, CMD5U_SingletonSetting.getTimeoutMs());
		if(rtn==null) return null;
		JSONObject rtnmap = this.entry2JsonObj(rtn);
		return rtnmap;
	}

	public JSONObject entry2JsonObj(ownExtensionConfigAEntry rtn) throws Exception {
		JSONObject rtnmap = new JSONObject();

		if (rtn.getSucceed()) {
			rtnmap.put("QuitTime4Remote", rtn.getQuitTime4Remote());
			rtnmap.put("timeInterval4PersonReq", rtn.getIntervalTime4PersonReq());
			
			rtnmap.put("success", "ok");
		} else {
			rtnmap.put("success", "");
		}
		return rtnmap;
	}
}
