package com.smp2.annuniatorService.toolsZX._5U;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import com.alibaba.fastjson.JSONObject;

import communicate.ownCommand.ownCommandBase;
import communicate.ownCommand.ownMobilePhoneAlarmEntry;

import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_5U_055_MobilePhoneAlarm_get extends RequestCmdOperationObject {
	public CMD_5U_055_MobilePhoneAlarm_get(int mobilePhoneNo) {
		super("GetMobilePhoneAlarm", (byte) ownCommandBase.ownCommandType.InquireSucceedAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.MobilePhoneAlarm.getIndex());
		MobilePhoneNo = mobilePhoneNo;
	}
	public CMD_5U_055_MobilePhoneAlarm_get() {
		super("GetMobilePhoneAlarm", (byte) ownCommandBase.ownCommandType.InquireSucceedAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.MobilePhoneAlarm.getIndex());
	}

	public int MobilePhoneNo;

	public ownMobilePhoneAlarmEntry Parse_get(JSONObject param) throws Exception {
		byte[] deviceResultBuffer = new byte[] { 4, OperationObject, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 };
		ownMobilePhoneAlarmEntry ret = new ownMobilePhoneAlarmEntry(deviceResultBuffer);
		if (param != null && param.getJSONArray("Bytes") != null) {
			byte[] tmp = GetResultData(param.getJSONArray("Bytes"));
			ret = new ownMobilePhoneAlarmEntry(tmp);
			if (ret.getSucceed()) {
				for (int i = 3; i < tmp.length; i++) {
					ownMobilePhoneAlarmEntry.MobilePhoneItemEntry e = ret.NewItem();
					e.MobilePhoneNo = tmp[i] & 0xFF;
					String tmpMobilePhoneNumber = "";
					for (int j = 0; j < 11; j++) {
						tmpMobilePhoneNumber = tmpMobilePhoneNumber + String.valueOf((tmp[i + j + 1] & 0xFF));
					}
					e.MobilePhoneNumber = tmpMobilePhoneNumber;
					ret.MobilePhoneItems.add(e);
					i = i + 11;
				}
			}
			return ret;
		}
		return ret;
	}
	
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception {
		if (wsClient == null)
			return null;
		if (param == null)
			return null;
		MobilePhoneNo = param.getIntValue("phoneno");
//		int sigid = param.getIntValue("SIGID");
		ownMobilePhoneAlarmEntry rtn = (ownMobilePhoneAlarmEntry) wsClient.getCmdAnswer_5U(this, signalIP, 1, CMD5U_SingletonSetting.getTimeoutMs());
		if(rtn==null) return null;
		JSONObject rtnmap = this.entry2JsonObj(rtn);
		return rtnmap;
	}

	public JSONObject entry2JsonObj(ownMobilePhoneAlarmEntry rtn) throws Exception {
		JSONObject rtnmap = new JSONObject();

		if (rtn.getSucceed()) {
			ArrayList<Map<String, Object>> al = new ArrayList<>();
			try {
				for (int i = 0; i < rtn.MobilePhoneItems.size(); i++) {
					Map<String, Object> m = new HashMap<>();
					m.put("MobilePhoneNo",rtn.MobilePhoneItems.get(i).MobilePhoneNo);
					m.put("phaseno",rtn.MobilePhoneItems.get(i).MobilePhoneNumber);
					al.add(m);
				}
				rtnmap.put("success", "ok");
				rtnmap.put("total", al.size());
				rtnmap.put("rows", al);
			} catch (Exception e) {
				rtnmap.put("success", "");
			}
		} else {
			rtnmap.put("success", "");
		}
		return rtnmap;
	}
}
