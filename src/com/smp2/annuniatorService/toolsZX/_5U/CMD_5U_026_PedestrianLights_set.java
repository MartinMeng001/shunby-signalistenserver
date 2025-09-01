package com.smp2.annuniatorService.toolsZX._5U;

import com.alibaba.fastjson.JSONObject;

import communicate.ownCommand.ownCommandAnswerBase;
import communicate.ownCommand.ownCommandBase;
import communicate.ownCommand.ownPedestrianLightsEntry;
import communicate.ownCommand.ownPedestrianLightsSetAnswer;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_5U_026_PedestrianLights_set extends RequestCmdOperationObject {
	public CMD_5U_026_PedestrianLights_set(ownPedestrianLightsEntry entry) {
		super("SetPedestrianLights", (byte) ownCommandBase.ownCommandType.SetUpAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.PedestrianLights.getIndex());
		DetecteChanel1 = entry.DetecteChanel1.toString();
		DetecteChanel2 = entry.DetecteChanel2.toString();
		DetecteChanel3 = entry.DetecteChanel3.toString();
		DetecteChanel4 = entry.DetecteChanel4.toString();
	}
	public CMD_5U_026_PedestrianLights_set() {
		super("SetPedestrianLights", (byte) ownCommandBase.ownCommandType.SetUpAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.PedestrianLights.getIndex());
	}

	public String DetecteChanel1 = "";
	public String DetecteChanel2 = "";
	public String DetecteChanel3 = "";
	public String DetecteChanel4 = "";
	
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		if(param==null) return null;
		jsonobj2params(param);
		JSONObject rtnmap = wsClient.setCmdAnswer1_5U(this, signalIP, 1, CMD5U_SingletonSetting.getTimeoutMs());
		//JSONObject rtnmap = this.entry2JsonObj(rtn);
		return rtnmap;
	}
	protected void jsonobj2params(JSONObject param) {
		//String mode = param.getString("checkmode");
		DetecteChanel1 = param.getString("DetChannel1");
		DetecteChanel2 = param.getString("DetChannel2");
		DetecteChanel3 = param.getString("DetChannel3");
		DetecteChanel4 = param.getString("DetChannel4");
	}
	public ownCommandAnswerBase Parse_set(JSONObject param)  throws Exception
	{
    	//byte [] deviceResultBuffer = new byte[]{CommandType, OperationObject, 0, 0, 0,0,0,0,0,0,0,0,0,0,0};
    	int len = param.getJSONArray("Bytes").size();
    	byte [] deviceResultBuffer = new byte[len];
		for (int i = 0; i < len; i++)
			deviceResultBuffer[i] = param.getJSONArray("Bytes").getByte(i);
    	return new ownPedestrianLightsSetAnswer(deviceResultBuffer);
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
}
