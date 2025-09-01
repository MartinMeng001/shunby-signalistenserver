package com.smp2.annuniatorService.toolsZX._5U;

import com.alibaba.fastjson.JSONObject;

import communicate.ownCommand.ownCommandBase;
import communicate.ownCommand.ownDetectionPeriodEntry;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_5U_021_DetectionPeriod_get extends RequestCmdOperationObject {
	public CMD_5U_021_DetectionPeriod_get() {
		super("GetDetectionPeriod", (byte) ownCommandBase.ownCommandType.InquireSucceedAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.DetectionPeriod.getIndex());
	}

	public ownDetectionPeriodEntry Parse_get(JSONObject param) throws Exception {
		byte[] deviceResultBuffer = new byte[] { 4, OperationObject, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 };
		ownDetectionPeriodEntry ret = new ownDetectionPeriodEntry(deviceResultBuffer);
		if (param != null && param.getJSONArray("Bytes") != null) {
			byte[] tmp = GetResultData(param.getJSONArray("Bytes"));
			ret = new ownDetectionPeriodEntry(tmp);
			if (ret.getSucceed()) {
				ret.Period = byteArrayToInt(new byte[] { (byte) (tmp[2] & 0xFF), (byte) (tmp[3] & 0xFF) });
				if (ret.version == 2)
					ret.Sec4Backlight = (int) (tmp[4] & 0xFF);
			}
			return ret;
		}
		return ret;
	}
	
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		ownDetectionPeriodEntry rtn = (ownDetectionPeriodEntry)wsClient.getCmdAnswer_5U(this, signalIP, 1, CMD5U_SingletonSetting.getTimeoutMs());
		if(rtn==null) return null;
		JSONObject rtnmap = this.entry2JsonObj(rtn);
		return rtnmap;
	}
	public JSONObject entry2JsonObj(ownDetectionPeriodEntry rtn) throws Exception{
		JSONObject rtnmap = new JSONObject();
		
		if (rtn.getSucceed()) {
		       Integer cycle = rtn.Period;
		       rtnmap.put("cycle", cycle);
		       rtnmap.put("backlight", rtn.Sec4Backlight);
		       rtnmap.put("success", "ok");
		}else {
		       rtnmap.put("cycle", "");
		       rtnmap.put("backlight", 0);
		       rtnmap.put("success",  "" );
		}
		return rtnmap;
	}
}
