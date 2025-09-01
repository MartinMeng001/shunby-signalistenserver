package com.smp2.annuniatorService.toolsZX._5U;

import com.alibaba.fastjson.JSONObject;

import communicate.ownCommand.ownBasicParameterSettingsEntry;
import communicate.ownCommand.ownCommandBase;
import communicate.ownCommand.ownProportion;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_5U_029_BasicParameterSettings_get extends RequestCmdOperationObject {
	public CMD_5U_029_BasicParameterSettings_get() {
		super("GetBasicParameterSettings", (byte) ownCommandBase.ownCommandType.InquireSucceedAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.BasicParameterSettings.getIndex());
	}

	public ownBasicParameterSettingsEntry Parse_get(JSONObject param) throws Exception {
		byte[] deviceResultBuffer = new byte[] { 4, OperationObject, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 };
		ownBasicParameterSettingsEntry ret = new ownBasicParameterSettingsEntry(deviceResultBuffer);
		if (param != null && param.getJSONArray("Bytes") != null) {
			byte[] tmp = GetResultData(param.getJSONArray("Bytes"));
			ret = new ownBasicParameterSettingsEntry(tmp);
			if (ret.getSucceed()) {
				ret.FanStartLowerLimit = tmp[2];
				ret.FanStartUpperLimit = tmp[3];
				ret.HeaterStartLowerLimit = tmp[4];
				ret.HeaterStartUpperLimit = tmp[5];
				ret.EnableGPS = ((tmp[6] & 0xFF) == 1);
				ret.StartYellowFlashTime = (tmp[7] & 0xFF);
				ret.StartFullRedTime = (tmp[8] & 0xFF);
				ret.ClearWaittingTime = (tmp[9] & 0xFF);
				ret.ClearWaittingMaxDuration = (tmp[10] & 0xFF);
				ret.PedestrianCrossingButtonResponseFreq = (tmp[11] & 0xFF);
				ret.PedestrianTwiceCrossingTimeDiff = (tmp[12] & 0xFF);
				ret.BlinkingFreq = (tmp[13] & 0xFF);
				ret.DutyCycle = new ownProportion(new byte[] { (byte) (tmp[14] & 0xFF), (byte) (tmp[15] & 0xFF) });
				if (tmp.length > 16)
					ret.RemoteControlId = (tmp[16] & 0xFF);
				else
					ret.RemoteControlId = 255;
				if (tmp.length > 17)
					ret.Fieldcode = (tmp[17] & 0xFF);
				else
					ret.Fieldcode = 255;
			}
			return ret;
		}
		return ret;
	}
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		ownBasicParameterSettingsEntry rtn = (ownBasicParameterSettingsEntry)wsClient.getCmdAnswer_5U(this, signalIP, 1, CMD5U_SingletonSetting.getTimeoutMs());
		if(rtn==null) return null;
		JSONObject rtnmap = this.entry2JsonObj(rtn);
		return rtnmap;
	}
	public JSONObject entry2JsonObj(ownBasicParameterSettingsEntry rtn) throws Exception{
		JSONObject rtnmap = new JSONObject();
		
		if (rtn.getSucceed()) {
		       rtnmap.put("FanStartLowerLimit", Integer.valueOf(rtn.FanStartLowerLimit));
		       rtnmap.put("FanStartUpperLimit", Integer.valueOf(rtn.FanStartUpperLimit));
		       rtnmap.put("HeaterStartLowerLimit", Integer.valueOf(rtn.HeaterStartLowerLimit));
		       rtnmap.put("HeaterStartUpperLimit", Integer.valueOf(rtn.HeaterStartUpperLimit));
		 
		       rtnmap.put("EnableGPS", rtn.EnableGPS ? "1" : "0");
		       rtnmap.put("StartYellowFlashTime", Integer.valueOf(rtn.StartYellowFlashTime));
		       rtnmap.put("StartFullRedTime", Integer.valueOf(rtn.StartFullRedTime));
		       rtnmap.put("ClearWaittingTime", Integer.valueOf(rtn.ClearWaittingTime));
		       rtnmap.put("ClearWaittingMaxDuration", Integer.valueOf(rtn.ClearWaittingMaxDuration));
		       rtnmap.put("PedestrianCrossingButtonResponseFreq", Integer.valueOf(rtn.PedestrianCrossingButtonResponseFreq));
		 
		       rtnmap.put("PedestrianTwiceCrossingTimeDiff", Integer.valueOf(rtn.PedestrianTwiceCrossingTimeDiff));
		       rtnmap.put("BlinkingFreq", Integer.valueOf(rtn.BlinkingFreq));
		       rtnmap.put("First", Integer.valueOf(rtn.DutyCycle.First));
		       rtnmap.put("Last", Integer.valueOf(rtn.DutyCycle.Last));
		       rtnmap.put("RemoteControlID", Integer.valueOf(rtn.RemoteControlId));
		       rtnmap.put("FieldID", Integer.valueOf(rtn.Fieldcode));
		 
		       rtnmap.put("success", "ok");
		}else {
			rtnmap.put("success", "");
		}
		return rtnmap;
	}
}
