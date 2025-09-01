package com.smp2.annuniatorService.toolsZX._5U;


import com.alibaba.fastjson.JSONObject;

import communicate.ownCommand.ownCommandAnswerBase;
import communicate.ownCommand.ownCommandBase;
import communicate.ownCommand.ownTouchScreenManualControlAnswer;
import communicate.ownCommand.ownTouchScreenManualControlEntry;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_5U_040_TouchScreenManualControl_set extends RequestCmdOperationObject {
	public CMD_5U_040_TouchScreenManualControl_set(ownTouchScreenManualControlEntry entry) {
		super("SetTouchScreenManualControl",(byte)ownCommandBase.ownCommandType.SetUpAnswer.getIndex(),
    			(byte)ownCommandBase.ownOperationObject.TouchScreenManualControl.getIndex());
		StopTouchScreenManualControl = entry.StopTouchScreenManualControl ? 1 : 0;
		TouchScreenManualControl = entry.TouchScreenManualControl.toString();
	}
	
	public int StopTouchScreenManualControl = 0;//0：不结束，表示继续触摸屏手动；1：结束触摸屏手动控制
    public String TouchScreenManualControl = "";//Red , YellowFlash , Manual , Step 
    
    public ownCommandAnswerBase Parse_set(JSONObject param)  throws Exception
	{
    	//byte [] deviceResultBuffer = new byte[]{CommandType, OperationObject, 0, 0, 0,0,0,0,0,0,0,0,0,0,0};
		int len = param.getJSONArray("Bytes").size();
    	byte [] deviceResultBuffer = new byte[len];
		for (int i = 0; i < len; i++)
			deviceResultBuffer[i] = param.getJSONArray("Bytes").getByte(i);
    	return new ownTouchScreenManualControlAnswer(deviceResultBuffer);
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
	public CMD_5U_040_TouchScreenManualControl_set() {
		super("SetTouchScreenManualControl",(byte)ownCommandBase.ownCommandType.SetUpAnswer.getIndex(),
    			(byte)ownCommandBase.ownOperationObject.TouchScreenManualControl.getIndex());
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
		StopTouchScreenManualControl = param.getIntValue("stopTouchControl");//entry.StopTouchScreenManualControl ? 1 : 0;
		TouchScreenManualControl = param.getString("controlMode");//entry.TouchScreenManualControl.toString();
	}
}
