package com.smp2.annuniatorService.toolsZX._5U;

import com.alibaba.fastjson.JSONObject;

import communicate.ownCommand.ownCommandAnswerBase;
import communicate.ownCommand.ownCommandBase;
import communicate.ownCommand.ownFaultInfoSetAnswer;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_5U_018_FaultInfo_del  extends RequestCmdOperationObject {
	public CMD_5U_018_FaultInfo_del(int deleteIndex, int deleteCount) {
		super("DeleteFaultInfo",(byte)ownCommandBase.ownCommandType.DeleteAnswer.getIndex(),
    			(byte)ownCommandBase.ownOperationObject.FaultInfo.getIndex());
		StartIndex = deleteIndex;
		DeleteCount = deleteCount;
	}
	public CMD_5U_018_FaultInfo_del() {
		super("DeleteFaultInfo",(byte)ownCommandBase.ownCommandType.DeleteAnswer.getIndex(),
    			(byte)ownCommandBase.ownOperationObject.FaultInfo.getIndex());
	}

	 public int StartIndex;//从哪一条故障信息开始（包含这一条故障信息，取值范围：1-3000）
     public int DeleteCount;//故障数（1-3000）
     protected void jsonobj2param(JSONObject param) {
    	 StartIndex = param.getIntValue("DeleteIndex");
    	 DeleteCount = param.getIntValue("DeleteCount");
     }
 	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		if(param==null) return null;
		jsonobj2param(param);
		JSONObject rtnmap = wsClient.delCmdAnswer_5U1(this, signalIP, 1, CMD5U_SingletonSetting.getTimeoutMs());
		//JSONObject rtnmap = this.entry2JsonObj(rtn);
		return rtnmap;
	}
    public ownCommandAnswerBase Parse_del(JSONObject param)  throws Exception
 	{
     	//byte [] deviceResultBuffer = new byte[]{CommandType, OperationObject, 0, 0, 0,0,0,0,0,0,0,0,0,0,0};
 		int len = param.getJSONArray("Bytes").size();
     	byte [] deviceResultBuffer = new byte[len];
 		for (int i = 0; i < len; i++)
 			deviceResultBuffer[i] = param.getJSONArray("Bytes").getByte(i);
     	return new ownFaultInfoSetAnswer(deviceResultBuffer);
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
}
