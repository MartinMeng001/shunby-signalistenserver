package com.smp2.annuniatorService.toolsZX._5U;

import com.alibaba.fastjson.JSONObject;
import communicate.ownCommand.ownCommandAnswerBase;
import communicate.ownCommand.ownCommandBase;
import communicate.ownCommand.ownMobilePhoneAlarmEntry;
import communicate.ownCommand.ownMobilePhoneAlarmSetAnswer;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_5U_055_MobilePhoneAlarm_set extends RequestCmdOperationObject {
	public CMD_5U_055_MobilePhoneAlarm_set(ownMobilePhoneAlarmEntry entry) {
		super("SetMobilePhoneAlarm", (byte) ownCommandBase.ownCommandType.SetUpAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.MobilePhoneAlarm.getIndex());

		if (entry.MobilePhoneItems.size() > 0) {
			ownMobilePhoneAlarmEntry.MobilePhoneItemEntry e = entry.MobilePhoneItems.elementAt(0);
			if (e.MobilePhoneNo == 0)
				operationName = "AddMobilePhoneAlarm";
			MobilePhoneNo = e.MobilePhoneNo;
			MobilePhoneNumber = e.MobilePhoneNumber;
		}
	}

	public int MobilePhoneNo;// 1-255,0表示新增
	public String MobilePhoneNumber;// 11位手机号码

	public ownCommandAnswerBase Parse_set(JSONObject param) throws Exception {
		// byte [] deviceResultBuffer = new byte[]{CommandType, OperationObject, 0, 0,
		// 0,0,0,0,0,0,0,0,0,0,0};
		int len = param.getJSONArray("Bytes").size();
		byte[] deviceResultBuffer = new byte[len];
		for (int i = 0; i < len; i++)
			deviceResultBuffer[i] = param.getJSONArray("Bytes").getByte(i);
		return new ownMobilePhoneAlarmSetAnswer(deviceResultBuffer);
	}

	public JSONObject Parse_set1(JSONObject params) throws Exception {
		ownCommandAnswerBase ret = Parse_set(params);
		JSONObject retobj = new JSONObject();
		if (ret == null)
			return retobj;

		if (ret.getSucceed()) {
			retobj.put("success", "ok");
		} else {
			int rst = ret.getSucceedResult();
			if (rst == 1)
				retobj.put("error", "长度有误");
			else if (rst == 2)
				retobj.put("error", "编号错误");
			else if (rst == 3)
				retobj.put("error", "超过最大编号");
			retobj.put("success", "");
		}
		return retobj;
	}

	public CMD_5U_055_MobilePhoneAlarm_set() {
		super("SetMobilePhoneAlarm", (byte) ownCommandBase.ownCommandType.SetUpAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.MobilePhoneAlarm.getIndex());
	}

	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception {
		if (wsClient == null)
			return null;
		if (param == null)
			return null;
		jsonobj2params(param);
		JSONObject rtnmap = wsClient.setCmdAnswer1_5U(this, signalIP, 1, CMD5U_SingletonSetting.getTimeoutMs());
		// JSONObject rtnmap = this.entry2JsonObj(rtn);
		return rtnmap;
	}

	protected void jsonobj2params(JSONObject param) {
		MobilePhoneNo = param.getIntValue("phoneNo");
		MobilePhoneNumber = param.getString("phoneNumber");
		if (MobilePhoneNo == 0)
			operationName = "AddMobilePhoneAlarm";
	}
}
