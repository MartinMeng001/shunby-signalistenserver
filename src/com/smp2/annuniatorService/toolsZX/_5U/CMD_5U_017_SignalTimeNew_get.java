package com.smp2.annuniatorService.toolsZX._5U;

import com.alibaba.fastjson.JSONObject;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

import communicate.ownCommand.ownCommandBase;
import communicate.ownCommand.ownSignalTimeEntryNew;

public class CMD_5U_017_SignalTimeNew_get extends RequestCmdOperationObject {
	public CMD_5U_017_SignalTimeNew_get() {
		super("GetSignalTimeNew", (byte) ownCommandBase.ownCommandType.InquireSucceedAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.SignalTimeNew.getIndex());
	}
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		ownSignalTimeEntryNew rtn = (ownSignalTimeEntryNew)wsClient.getCmdAnswer_5U(this, signalIP, 1, CMD5U_SingletonSetting.getTimeoutMs());
		if(rtn==null) return null;
		JSONObject rtnmap = this.entry2JsonObj(rtn);
		return rtnmap;
	}
	public JSONObject entry2JsonObj(ownSignalTimeEntryNew rtn) throws Exception{
		JSONObject rtnmap = new JSONObject();
		
		if (rtn.getSucceed()) {
			int month =rtn.month+1;
			String str = rtn.year+1900+"-"+month
			+"-"+rtn.day
			+" "+(rtn.hours<10?"0"+rtn.hours:rtn.hours)
			+":"+(rtn.minutes<10?"0"+rtn.minutes:rtn.minutes)
			+":"+(rtn.seconds<10?"0"+rtn.seconds:rtn.seconds);
			rtnmap.put("time",str);
			rtnmap.put("success", "ok");
		}else {
			rtnmap.put("success", "");
		}
		return rtnmap;
	}
	public ownSignalTimeEntryNew Parse_get(JSONObject param) throws Exception {
		byte[] deviceResultBuffer = new byte[] { 4, OperationObject, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 };
		ownSignalTimeEntryNew ret = new ownSignalTimeEntryNew(deviceResultBuffer);
		if (param != null && param.getJSONArray("Bytes") != null) {
			byte[] tmp = GetResultData(param.getJSONArray("Bytes"));
			ret = new ownSignalTimeEntryNew(tmp);
			if (ret.getSucceed()) {
				ret.year = tmp[2] & 0xFF;
				ret.month = tmp[3] & 0xFF;
				ret.day = tmp[4] & 0xFF;
				ret.hours = tmp[5] & 0xFF;
				ret.minutes = tmp[6] & 0xFF;
				ret.seconds = tmp[7] & 0xFF;
				ret.week = tmp[8] & 0xFF;
			}
			return ret;
		}
		return ret;
	}
}
