package com.smp2.annuniatorService.toolsZX._5U;

import com.alibaba.fastjson.JSONObject;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

import communicate.ownCommand.ownCommandAnswerBase;
import communicate.ownCommand.ownCommandBase;
import communicate.ownCommand.ownControlSchemeConfigurationEntry.ownControlSchemeControlMode;
import communicate.ownCommand.ownControlSchemeConfigurationSetAnswer;

public class CMD_5U_008_ControlSchemeConfiguration_del extends RequestCmdOperationObject {
	public CMD_5U_008_ControlSchemeConfiguration_del(ownControlSchemeControlMode QueryMode, int schemeNo)
    {
    	super("DeleteControlSchemeConfiguration",(byte)ownCommandBase.ownCommandType.DeleteAnswer.getIndex(),
    			(byte)ownCommandBase.ownOperationObject.ControlSchemeConfiguration.getIndex());
    	ControlMode = QueryMode.getIndex();
    	SchemeNo = schemeNo;
    }
	public CMD_5U_008_ControlSchemeConfiguration_del(JSONObject params) throws Exception {
    	super("DeleteControlSchemeConfiguration",(byte)ownCommandBase.ownCommandType.DeleteAnswer.getIndex(),
    			(byte)ownCommandBase.ownOperationObject.ControlSchemeConfiguration.getIndex());
    	int schemeNo = params.getIntValue("SCHEMENO");
    	int mode = params.getIntValue("MODE");
    	ControlMode = mode;	//ownControlSchemeControlMode.IndexOf(mode).getIndex();
    	SchemeNo = schemeNo;
	}

	public int ControlMode;//  1：定时；2：感应；3：线协调（绿波带）；4：区域协调，5：自适应，6:线协调感应,7:火车优先
    public int SchemeNo;// 方案号	1~255
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		try {
			JSONObject rtnmap = wsClient.delCmdAnswer_5U1(this, signalIP, 1, CMD5U_SingletonSetting.getTimeoutMs());
			//JSONObject rtnmap = this.entry2JsonObj(rtn);
			return rtnmap;
		}catch(Exception e) {
			return null;
		}
	}
	public ownCommandAnswerBase Parse_del(JSONObject param)  throws Exception
	{
    	//byte [] deviceResultBuffer = new byte[]{CommandType, OperationObject, 0, 0, 0,0,0,0,0,0,0,0,0,0,0};
    	int len = param.getJSONArray("Bytes").size();
    	byte [] deviceResultBuffer = new byte[len];
		for (int i = 0; i < len; i++)
			deviceResultBuffer[i] = param.getJSONArray("Bytes").getByte(i);
    	return new ownControlSchemeConfigurationSetAnswer(deviceResultBuffer);
	}
	public JSONObject Parse_del1(JSONObject params) throws Exception{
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
