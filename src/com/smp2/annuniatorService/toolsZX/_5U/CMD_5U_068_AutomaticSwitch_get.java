package com.smp2.annuniatorService.toolsZX._5U;

import com.alibaba.fastjson.JSONObject;

import communicate.ownCommand.ownAutomaticSwitchEntry;
import communicate.ownCommand.ownCommandBase;

import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_5U_068_AutomaticSwitch_get extends RequestCmdOperationObject {
	public CMD_5U_068_AutomaticSwitch_get() {
		super("GetAutomaticSwitch", (byte) ownCommandBase.ownCommandType.InquireSucceedAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.AutomaticSwitch.getIndex());
	}
	
	public ownAutomaticSwitchEntry Parse_get(JSONObject param) throws Exception {
		byte[] deviceResultBuffer = new byte[] { 4, OperationObject, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 };
		ownAutomaticSwitchEntry ret = new ownAutomaticSwitchEntry(deviceResultBuffer);
		if (param != null && param.getJSONArray("Bytes") != null) {
			byte[] tmp = GetResultData(param.getJSONArray("Bytes"));
			ret = new ownAutomaticSwitchEntry(tmp);
			if (ret.getSucceed()) {
				ret.closeYear = byteArrayToInt(new byte[] { (byte)( tmp[2] & 0xFF ), (byte)( tmp[3] & 0xFF ) } );
				ret.closeMonth = ((int)tmp[4] & 0xFF);
				ret.closeDay = ((int)tmp[5] & 0xFF);
				ret.closeHour = ((int)tmp[6] & 0xFF);
				ret.closeMintute = ((int)tmp[7] & 0xFF);
				ret.closeSeconds = ((int)tmp[8] & 0xFF);
				
				ret.openYear = byteArrayToInt(new byte[] { (byte)( tmp[9] & 0xFF ), (byte)( tmp[10] & 0xFF ) } );
				ret.openMonth = ((int)tmp[11] & 0xFF);
				ret.openDay = ((int)tmp[12] & 0xFF);
				ret.openHour = ((int)tmp[13] & 0xFF);
				ret.openMintute = ((int)tmp[14] & 0xFF);
				ret.openSeconds = ((int)tmp[15] & 0xFF);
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
		ownAutomaticSwitchEntry rtn = (ownAutomaticSwitchEntry) wsClient.getCmdAnswer_5U(this,
				signalIP, 1, CMD5U_SingletonSetting.getTimeoutMs());
		if(rtn==null) return null;
		JSONObject rtnmap = this.entry2JsonObj(rtn);
		return rtnmap;
	}

	public JSONObject entry2JsonObj(ownAutomaticSwitchEntry rtn) throws Exception {
		JSONObject rtnmap = new JSONObject();

		if (rtn.getSucceed()) {
			rtnmap.put("closeYear", rtn.closeYear);
			rtnmap.put("closeMonth", rtn.closeMonth);
			rtnmap.put("closeDay", rtn.closeDay);
			rtnmap.put("closeHour", rtn.closeHour);
			rtnmap.put("closeMintute", rtn.closeMintute);
			rtnmap.put("closeSeconds", rtn.closeSeconds);
			
			rtnmap.put("openYear", rtn.openYear);
			rtnmap.put("openMonth", rtn.openMonth);
			rtnmap.put("openDay", rtn.openDay);
			rtnmap.put("openHour", rtn.openHour);
			rtnmap.put("openMintute", rtn.openMintute);
			rtnmap.put("openSeconds", rtn.openSeconds);
			
			rtnmap.put("success", "ok");
		} else {
			rtnmap.put("success", "");
		}
		return rtnmap;
	}
}
