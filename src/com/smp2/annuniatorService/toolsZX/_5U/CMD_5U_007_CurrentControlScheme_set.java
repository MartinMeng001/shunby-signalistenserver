package com.smp2.annuniatorService.toolsZX._5U;

import com.alibaba.fastjson.JSONObject;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

import communicate.ownCommand.ownCommandAnswerBase;
import communicate.ownCommand.ownCommandBase;
import communicate.ownCommand.ownCurrentControlSchemeEntry;
import communicate.ownCommand.ownCurrentControlSchemeSetAnswer;
import communicate.ownCommand.ownCurrentControlSchemeSetEntry;

public class CMD_5U_007_CurrentControlScheme_set extends RequestCmdOperationObject {
	public CMD_5U_007_CurrentControlScheme_set()
    {
    	super("SetCurrentControlScheme",(byte)ownCommandBase.ownCommandType.SetUpAnswer.getIndex(),
    			(byte)ownCommandBase.ownOperationObject.CurrentControlScheme.getIndex());
    }
	public String ControlSetMode = "";// "ExitSchemeControl"、 "Timing" "Sensing"、 "LineCoordination"、
	// "RegionalCoordination"、
	// "AdaptiveControl"、 "OffLightControl"、 "YellowFlashControl"、
	// "LineCoordinationInduction"
	public int ControlSchemeNo = 1;
	public ownCommandAnswerBase Parse_set(JSONObject param)  throws Exception
	{
    	//byte [] deviceResultBuffer = new byte[]{CommandType, OperationObject, 0, 0, 0,0,0,0,0,0,0,0,0,0,0};
		int len = param.getJSONArray("Bytes").size();
    	byte [] deviceResultBuffer = new byte[len];
		for (int i = 0; i < len; i++)
			deviceResultBuffer[i] = param.getJSONArray("Bytes").getByte(i);
    	return new ownCurrentControlSchemeSetAnswer(deviceResultBuffer);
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
	// 1：定时；2：感应；3：线协调（绿波带）；4：区域协调，5：自适应，6:线协调感应,7:火车优先
	protected void setModeByIndex(int index) {
		ControlSetMode = "";
		if(index == 1)ControlSetMode = "Timing";
		if(index == 2)ControlSetMode = "Sensing";
		if(index == 3)ControlSetMode = "LineCoordination";
		if(index == 4)ControlSetMode = "RegionalCoordination";
		if(index == 5)ControlSetMode = "AdaptiveControl";
		if(index == 6)ControlSetMode = "OffLightControl";
		if(index == 7)ControlSetMode = "YellowFlashControl";
	}
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception {
		if (wsClient == null)
			return null;
		int sigid = param.getIntValue("SIGID");
		ControlSetMode = param.getString("mode");
		ControlSchemeNo = param.getIntValue("SCHEMENO");
		JSONObject rtnmap = wsClient.getCmdAnswer1_5U(this, signalIP, 1, CMD5U_SingletonSetting.getTimeoutMs());
		return rtnmap;
	}
}
