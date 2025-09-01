package com.smp2.annuniatorService.toolsZX._5U;

import com.alibaba.fastjson.JSONObject;

import communicate.ownCommand.ownCommandBase;
import communicate.ownCommand.ownExpirationPeriodSetEntry;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_5U_030_ExpirationPeriodSet_get extends RequestCmdOperationObject {
	public CMD_5U_030_ExpirationPeriodSet_get() {
		super("GetExpirationPeriodSet", (byte) ownCommandBase.ownCommandType.InquireSucceedAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.ExpirationPeriodSet.getIndex());
	}
	
	public ownExpirationPeriodSetEntry Parse_get(JSONObject param) throws Exception {
		byte[] deviceResultBuffer = new byte[] { 4, OperationObject, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 };
		ownExpirationPeriodSetEntry ret = new ownExpirationPeriodSetEntry(deviceResultBuffer);
		if (param != null && param.getJSONArray("Bytes") != null) {
			byte[] tmp = GetResultData(param.getJSONArray("Bytes"));
			ret = new ownExpirationPeriodSetEntry(tmp);
			if (ret.getSucceed()) {
				ret.DaysCount = byteArrayToInt(new byte[] { tmp[2], tmp[3] });
			}

			return ret;
		}
		return ret;
	}
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		ownExpirationPeriodSetEntry rtn = (ownExpirationPeriodSetEntry)wsClient.getCmdAnswer_5U(this, signalIP, 1, CMD5U_SingletonSetting.getTimeoutMs());
		if(rtn==null) return null;
		JSONObject rtnmap = this.entry2JsonObj(rtn);
		return rtnmap;
	}
	public JSONObject entry2JsonObj(ownExpirationPeriodSetEntry rtn) throws Exception{
		JSONObject rtnmap = new JSONObject();
		
		if (rtn.getSucceed()) {
		       rtnmap.put("expireday", Integer.valueOf(rtn.DaysCount));
		       rtnmap.put("success", "ok");
		}else {
			rtnmap.put("success", "");
		}	
		return rtnmap;
	}
}
