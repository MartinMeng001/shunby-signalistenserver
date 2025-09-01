package com.smp2.annuniatorService.toolsZX._5U;

import com.alibaba.fastjson.JSONObject;

import communicate.ownCommand.ownCommandAnswerBase;
import communicate.ownCommand.ownCommandBase;
import communicate.ownCommand.ownTrafficGudiceScreenAnswer;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_5U_056_TrafficGudiceScreen_del extends RequestCmdOperationObject {
	public CMD_5U_056_TrafficGudiceScreen_del(int screenNo)
    {
    	super("DeleteTrafficGudiceScreen",(byte)ownCommandBase.ownCommandType.DeleteAnswer.getIndex(),
    			(byte)ownCommandBase.ownOperationObject.TrafficGudiceScreen.getIndex());
    	ScreenNo = screenNo;
    }
	public int ScreenNo;
	
	public ownCommandAnswerBase Parse_del(JSONObject param)  throws Exception
	{
    	//byte [] deviceResultBuffer = new byte[]{CommandType, OperationObject, 0, 0, 0,0,0,0,0,0,0,0,0,0,0};
		int len = param.getJSONArray("Bytes").size();
    	byte [] deviceResultBuffer = new byte[len];
		for (int i = 0; i < len; i++)
			deviceResultBuffer[i] = param.getJSONArray("Bytes").getByte(i);
    	return new ownTrafficGudiceScreenAnswer(deviceResultBuffer);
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
	public CMD_5U_056_TrafficGudiceScreen_del() {
    	super("DeleteTrafficGudiceScreen",(byte)ownCommandBase.ownCommandType.DeleteAnswer.getIndex(),
    			(byte)ownCommandBase.ownOperationObject.TrafficGudiceScreen.getIndex());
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
		ScreenNo = param.getIntValue("screenNO");
	}
}
