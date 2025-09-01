package com.smp2.annuniatorService.toolsZX._5U;



import com.alibaba.fastjson.JSONObject;

import communicate.ownCommand.ownCommandAnswerBase;
import communicate.ownCommand.ownCommandBase;
import communicate.ownCommand.ownExtensionConfigAEntry;
import communicate.ownCommand.ownExtensionConfigAnswer;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_5U_070_ConfigExtensionA_set extends RequestCmdOperationObject {
	public CMD_5U_070_ConfigExtensionA_set(ownExtensionConfigAEntry entry)
    {
    	super("SetConfigExtensionA",(byte)ownCommandBase.ownCommandType.SetUpAnswer.getIndex(),
    			(byte)ownCommandBase.ownOperationObject.ConfigExtensionA.getIndex());
    	
    	QuitTime4Remote = entry.getQuitTime4Remote();
    	IntervalTime4PersonReq = entry.getIntervalTime4PersonReq();
    }
	
	public int QuitTime4Remote;
    public int IntervalTime4PersonReq;

    public ownCommandAnswerBase Parse_set(JSONObject param)  throws Exception
	{
    	//byte [] deviceResultBuffer = new byte[]{CommandType, OperationObject, 0, 0, 0,0,0,0,0,0,0,0,0,0,0};
    	int len = param.getJSONArray("Bytes").size();
    	byte [] deviceResultBuffer = new byte[len];
		for (int i = 0; i < len; i++)
			deviceResultBuffer[i] = param.getJSONArray("Bytes").getByte(i);
    	return new ownExtensionConfigAnswer(deviceResultBuffer);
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
	public CMD_5U_070_ConfigExtensionA_set() {
    	super("SetConfigExtensionA",(byte)ownCommandBase.ownCommandType.SetUpAnswer.getIndex(),
    			(byte)ownCommandBase.ownOperationObject.ConfigExtensionA.getIndex());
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
    	QuitTime4Remote = param.getIntValue("QuitTime4Remote");//entry.getQuitTime4Remote();
    	IntervalTime4PersonReq = param.getIntValue("timeInterval4PersonReq");//entry.getIntervalTime4PersonReq();
	}
}
