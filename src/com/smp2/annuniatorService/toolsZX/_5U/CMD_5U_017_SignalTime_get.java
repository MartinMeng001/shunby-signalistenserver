package com.smp2.annuniatorService.toolsZX._5U;

import java.text.SimpleDateFormat;

import com.alibaba.fastjson.JSONObject;
import com.smp.common.TimeHelper;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

import communicate.ownCommand.ownCommandBase;
import communicate.ownCommand.ownSignalTimeEntry;

public class CMD_5U_017_SignalTime_get extends RequestCmdOperationObject {
	public CMD_5U_017_SignalTime_get() {
		super("GetSignalTime", (byte) ownCommandBase.ownCommandType.InquireSucceedAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.SignalTime.getIndex());
	}
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		ownSignalTimeEntry rtn = (ownSignalTimeEntry)wsClient.getCmdAnswer_5U(this, signalIP, 1, CMD5U_SingletonSetting.getTimeoutMs());
		if(rtn==null) return null;
		JSONObject rtnmap = this.entry2JsonObj(rtn);
		return rtnmap;
	}
	public JSONObject entry2JsonObj(ownSignalTimeEntry rtn) throws Exception{
		JSONObject rtnmap = new JSONObject();
		
		if (rtn.getSucceed()) {
	         SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	         String str = format.format(TimeHelper.SignalDateEx(rtn.TimeIntervalInSeconds));
	         rtnmap.put("time", str);
	         
	         rtnmap.put("success", "ok");
		}else {
			rtnmap.put("success", "");
		}
		return rtnmap;
	}
	public ownSignalTimeEntry Parse_get(JSONObject param) throws Exception {
		byte[] deviceResultBuffer = new byte[] { 4, OperationObject, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 };
		ownSignalTimeEntry ret = new ownSignalTimeEntry(deviceResultBuffer);
		if (param != null && param.getJSONArray("Bytes") != null) {
			byte[] tmp = GetResultData(param.getJSONArray("Bytes"));
			ret = new ownSignalTimeEntry(tmp);
			if (ret.getSucceed()) {
				ret.TimeIntervalInSeconds = byteArrayToInt(new byte[] { tmp[2], tmp[3], tmp[4], tmp[5] });
			}
			return ret;
		}
		return ret;
	}
}
