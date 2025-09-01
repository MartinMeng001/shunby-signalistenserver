package com.smp2.annuniatorService.toolsZX._5U;


import com.alibaba.fastjson.JSONObject;

import communicate.ownCommand.ownBasicParameterSettingsEntry;
import communicate.ownCommand.ownBasicParameterSettingsSetAnswer;
import communicate.ownCommand.ownCommandAnswerBase;
import communicate.ownCommand.ownCommandBase;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_5U_029_BasicParameterSettings_set extends RequestCmdOperationObject {
	public CMD_5U_029_BasicParameterSettings_set(ownBasicParameterSettingsEntry entry)
    {
		super("SetBasicParameterSettings", (byte) ownCommandBase.ownCommandType.SetUpAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.BasicParameterSettings.getIndex());
		FanStartLowerLimit = entry.FanStartLowerLimit;
		FanStartUpperLimit = entry.FanStartUpperLimit;
		HeaterStartLowerLimit = entry.HeaterStartLowerLimit;
		HeaterStartUpperLimit = entry.HeaterStartUpperLimit;
		EnableGPS = entry.EnableGPS ? 1 : 0;
		StartYellowFlashTime = entry.StartYellowFlashTime;
		StartFullRedTime = entry.StartFullRedTime;
		ClearWaittingTime = entry.ClearWaittingTime;
		ClearWaittingMaxDuration = entry.ClearWaittingMaxDuration;
		PedestrianCrossingButtonResponseFreq = entry.PedestrianCrossingButtonResponseFreq;
		PedestrianTwiceCrossingTimeDiff = entry.PedestrianTwiceCrossingTimeDiff;
		BlinkingFreq = entry.BlinkingFreq;
		DutyCycle = String.format("%d:%d", entry.DutyCycle.First, entry.DutyCycle.Last);
		if (entry.RemoteControlId <= 255)
			RemoteControlId = entry.RemoteControlId; // some protocol don't support the data
		if (entry.Fieldcode != 255)
			FieldCode = entry.Fieldcode; // some protocol don't support the data
    }

	public int FanStartLowerLimit;//-128~+127（摄氏度）
    public int FanStartUpperLimit;//-128~+127（摄氏度）
    public int HeaterStartLowerLimit;//-128~+127（摄氏度）
    public int HeaterStartUpperLimit;//-128~+127（摄氏度）
    public int EnableGPS;//1：开，0：关
    public int StartYellowFlashTime;//10-255秒
    public int StartFullRedTime;//5-255秒
    public int ClearWaittingTime;//0-255秒
    public int ClearWaittingMaxDuration;//0-255秒
    public int PedestrianCrossingButtonResponseFreq;//0-255HZ（次/秒）
    public int PedestrianTwiceCrossingTimeDiff;//秒
    public int BlinkingFreq;//次/分
    public String DutyCycle;//如1:1
    public int RemoteControlId = 255;//1-255
    public int FieldCode = 255;//1-255
    
    public ownCommandAnswerBase Parse_set(JSONObject param)  throws Exception
	{
    	//byte [] deviceResultBuffer = new byte[]{CommandType, OperationObject, 0, 0, 0,0,0,0,0,0,0,0,0,0,0};
    	int len = param.getJSONArray("Bytes").size();
    	byte [] deviceResultBuffer = new byte[len];
		for (int i = 0; i < len; i++)
			deviceResultBuffer[i] = param.getJSONArray("Bytes").getByte(i);
    	return new ownBasicParameterSettingsSetAnswer(deviceResultBuffer);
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
	public CMD_5U_029_BasicParameterSettings_set() {
		super("SetBasicParameterSettings", (byte) ownCommandBase.ownCommandType.SetUpAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.BasicParameterSettings.getIndex());
	}
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		if(param==null) return null;
		jsonobj2params(param);
		JSONObject rtnmap = wsClient.setCmdAnswer1_5U(this, signalIP, 1, 5000);
		//JSONObject rtnmap = this.entry2JsonObj(rtn);
		return rtnmap;
	}
	protected void jsonobj2params(JSONObject param) {
		FanStartLowerLimit = param.getIntValue("FanStartLowerLimit");
		FanStartUpperLimit = param.getIntValue("FanStartUpperLimit");
		HeaterStartLowerLimit = param.getIntValue("HeaterStartLowerLimit");
		HeaterStartUpperLimit = param.getIntValue("HeaterStartUpperLimit");
		EnableGPS = param.getIntValue("EnableGPS");
		StartYellowFlashTime = param.getIntValue("StartYellowFlashTime");
		StartFullRedTime = param.getIntValue("StartFullRedTime");
		ClearWaittingTime = param.getIntValue("ClearWaittingTime");
		ClearWaittingMaxDuration = param.getIntValue("ClearWaittingMaxDuration");
		PedestrianCrossingButtonResponseFreq = param.getIntValue("PedestrianCrossingButtonResponseFreq");
		PedestrianTwiceCrossingTimeDiff = param.getIntValue("PedestrianTwiceCrossingTimeDiff");
		BlinkingFreq = param.getIntValue("BlinkingFreq");
		DutyCycle = String.format("%d:%d", param.getIntValue("First"), param.getIntValue("Last"));
		//if (entry.RemoteControlId != 255)
			RemoteControlId = param.getIntValue("RemoteControlID"); // some protocol don't support the data
		//if (entry.Fieldcode != 255)
			FieldCode = param.getIntValue("FieldID"); // some protocol don't support the data
	}
}
