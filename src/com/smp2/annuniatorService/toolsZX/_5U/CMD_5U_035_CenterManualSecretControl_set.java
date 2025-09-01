package com.smp2.annuniatorService.toolsZX._5U;

import com.alibaba.fastjson.JSONObject;

import communicate.ownCommand.ownCenterManualSecretControlAnswer;
import communicate.ownCommand.ownCenterManualSecretControlEntry;
import communicate.ownCommand.ownCommandAnswerBase;
import communicate.ownCommand.ownCommandBase;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_5U_035_CenterManualSecretControl_set  extends RequestCmdOperationObject {
	public CMD_5U_035_CenterManualSecretControl_set(ownCenterManualSecretControlEntry entry)
    {
    	super("SetCenterManualSecretControl",(byte)ownCommandBase.ownCommandType.SetUpAnswer.getIndex(),
    			(byte)ownCommandBase.ownOperationObject.CenterManualSecretControl.getIndex());
    	StopCenterManualSecretControl = entry.StopCenterManualSecretControl ? 1 : 0;
    	SecretLineNo = entry.SecretLineNo;
    }

	 public int StopCenterManualSecretControl;//0：不结束，表示继续中心手动特勤控制；1：结束中心手动特勤控制
     public int SecretLineNo;
     
     public ownCommandAnswerBase Parse_set(JSONObject param)  throws Exception
 	{
     	//byte [] deviceResultBuffer = new byte[]{CommandType, OperationObject, 0, 0, 0,0,0,0,0,0,0,0,0,0,0};
     	int len = param.getJSONArray("Bytes").size();
     	byte [] deviceResultBuffer = new byte[len];
 		for (int i = 0; i < len; i++)
 			deviceResultBuffer[i] = param.getJSONArray("Bytes").getByte(i);
     	return new ownCenterManualSecretControlAnswer(deviceResultBuffer);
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
	public CMD_5U_035_CenterManualSecretControl_set() {
    	super("SetCenterManualSecretControl",(byte)ownCommandBase.ownCommandType.SetUpAnswer.getIndex(),
    			(byte)ownCommandBase.ownOperationObject.CenterManualSecretControl.getIndex());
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
    	StopCenterManualSecretControl = param.getIntValue("StopGuardControl");//entry.StopCenterManualSecretControl ? 1 : 0;
    	SecretLineNo = param.getIntValue("GuardLineNo");//entry.SecretLineNo;
	}
}
