package com.smp2.annuniatorService.toolsZX._5U;

import com.alibaba.fastjson.JSONObject;

import communicate.ownCommand.ownAutomaticSwitchAnswer;
import communicate.ownCommand.ownAutomaticSwitchEntry;
import communicate.ownCommand.ownCommandAnswerBase;
import communicate.ownCommand.ownCommandBase;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_5U_068_AutomaticSwitch_set extends RequestCmdOperationObject {
	public CMD_5U_068_AutomaticSwitch_set(ownAutomaticSwitchEntry entry) {
		super("SetAutomaticSwitch", (byte) ownCommandBase.ownCommandType.SetUpAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.AutomaticSwitch.getIndex());
		//OpenTime = String.format("%04d-%02d-%02d %02d:%02d:%02d", entry.closeYear,entry.openMonth,entry.openDay,entry.openHour,entry.openMintute,entry.openSeconds);
		//CloseTime = String.format("%04d-%02d-%02d %02d:%02d:%02d", entry.closeYear,entry.closeMonth,entry.closeDay,entry.closeHour,entry.closeMintute,entry.closeSeconds);
		CloseYear = entry.closeYear;
		CloseMonth = entry.closeMonth;
		CloseDay = entry.closeDay;
		CloseHour = entry.closeHour;
		CloseMinute = entry.closeMintute;
		CloseSecond = entry.closeSeconds;
		
		OpenYear = entry.openYear;
		OpenMonth = entry.openMonth;
		OpenDay = entry.openDay;
		OpenHour = entry.openHour;
		OpenMinute = entry.openMintute;
		OpenSecond = entry.openSeconds;
	}
	
	//public String OpenTime = "";//eg. "2021-09-18 10:05:02"
	//public String CloseTime = "";//eg. "2021-09-18 10:05:02"
	public int CloseYear = 0;
	public int CloseMonth = 0;
	public int CloseDay = 0;
	public int CloseHour = 0;
	public int CloseMinute = 0;
	public int CloseSecond = 0;
	public int OpenYear = 0;
	public int OpenMonth = 0;
	public int OpenDay = 0;
	public int OpenHour = 0;
	public int OpenMinute = 0;
	public int OpenSecond = 0;
	
	public ownCommandAnswerBase Parse_set(JSONObject param)  throws Exception
	{
    	//byte [] deviceResultBuffer = new byte[]{CommandType, OperationObject, 0, 0, 0,0,0,0,0,0,0,0,0,0,0};
    	int len = param.getJSONArray("Bytes").size();
    	byte [] deviceResultBuffer = new byte[len];
		for (int i = 0; i < len; i++)
			deviceResultBuffer[i] = param.getJSONArray("Bytes").getByte(i);
    	return new ownAutomaticSwitchAnswer(deviceResultBuffer);
	}
	
 	public JSONObject Parse_set1(JSONObject params) throws Exception{
		ownCommandAnswerBase ret = Parse_set(params);
		JSONObject retobj=new JSONObject();
		if(ret==null) return retobj;
		if(ret.getSucceed()) {
			retobj.put("success", "ok");
		}else {
			retobj.put("success", "");
		}
		return retobj;
	}	
	public CMD_5U_068_AutomaticSwitch_set() {
		super("SetAutomaticSwitch", (byte) ownCommandBase.ownCommandType.SetUpAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.AutomaticSwitch.getIndex());
	}
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		if(param==null) return null;
		jsonobj2params(param);
		JSONObject rtnmap = wsClient.setCmdAnswer1_5U(this, signalIP, 1, CMD5U_SingletonSetting.getTimeoutMs());
		//JSONObject rtnmap = this.entry2JsonObj(rtn);
		return rtnmap;
	}

	protected void jsonobj2params(JSONObject param) {
		CloseYear = param.getIntValue("closeYear");//entry.closeYear;
		CloseMonth = param.getIntValue("closeMonth");//entry.closeMonth;
		CloseDay = param.getIntValue("closeDay");//entry.closeDay;
		CloseHour = param.getIntValue("closeHour");//entry.closeHour;
		CloseMinute = param.getIntValue("closeMintute");//entry.closeMintute;
		CloseSecond = param.getIntValue("closeSeconds");//entry.closeSeconds;
		
		OpenYear = param.getIntValue("openYear");//entry.openYear;
		OpenMonth = param.getIntValue("openMonth");//entry.openMonth;
		OpenDay = param.getIntValue("openDay");//entry.openDay;
		OpenHour = param.getIntValue("openHour");//entry.openHour;
		OpenMinute = param.getIntValue("openMintute");//entry.openMintute;
		OpenSecond = param.getIntValue("openSeconds");//entry.openSeconds;
	}
}
