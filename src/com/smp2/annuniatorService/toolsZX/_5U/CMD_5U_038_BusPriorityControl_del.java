package com.smp2.annuniatorService.toolsZX._5U;

import com.alibaba.fastjson.JSONObject;

import communicate.ownCommand.ownBusPriorityControlAnswer;
import communicate.ownCommand.ownCommandAnswerBase;
import communicate.ownCommand.ownCommandBase;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_5U_038_BusPriorityControl_del extends RequestCmdOperationObject {
	public CMD_5U_038_BusPriorityControl_del(int busLineID)
	{
		super("DeleteBusPriorityControl",(byte)ownCommandBase.ownCommandType.DeleteAnswer.getIndex(),
				(byte)ownCommandBase.ownOperationObject.BusPriorityControl.getIndex());
		BusLineID = busLineID;
	}
	
	public int BusLineID;
	
	public ownCommandAnswerBase Parse_del(JSONObject param)  throws Exception
	{
    	//byte [] deviceResultBuffer = new byte[]{CommandType, OperationObject, 0, 0, 0,0,0,0,0,0,0,0,0,0,0};
		int len = param.getJSONArray("Bytes").size();
    	byte [] deviceResultBuffer = new byte[len];
		for (int i = 0; i < len; i++)
			deviceResultBuffer[i] = param.getJSONArray("Bytes").getByte(i);
    	return new ownBusPriorityControlAnswer(deviceResultBuffer);
	}
	
	public JSONObject Parse_del1(JSONObject params) throws Exception{
		ownCommandAnswerBase ret = Parse_del(params);
		JSONObject retobj=new JSONObject();
		if(ret==null) return retobj;
		if(ret.getSucceed()) {
			retobj.put("success", "ok");
		}else {
			retobj.put("success", "");
		}
		return retobj;
	}
	public CMD_5U_038_BusPriorityControl_del() {
		super("DeleteBusPriorityControl",(byte)ownCommandBase.ownCommandType.DeleteAnswer.getIndex(),
				(byte)ownCommandBase.ownOperationObject.BusPriorityControl.getIndex());
	}
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		if(param==null) return null;
		jsonobj2params(param);
		JSONObject rtnmap = wsClient.delCmdAnswer_5U1(this, signalIP, 1, CMD5U_SingletonSetting.getTimeoutMs());
		//JSONObject rtnmap = this.entry2JsonObj(rtn);
		return rtnmap;
	}
	protected void jsonobj2params(JSONObject param) {
		BusLineID = param.getIntValue("BusLineID");
	}
}
