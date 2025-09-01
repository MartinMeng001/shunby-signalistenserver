package com.smp2.annuniatorService.toolsZX._5U;


import com.alibaba.fastjson.JSONObject;

import communicate.ownCommand.ownCommandAnswerBase;
import communicate.ownCommand.ownCommandBase;
import communicate.ownCommand.ownControlPriorityAnswer;
import communicate.ownCommand.ownControlPriorityEntry;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_5U_046_ControlPriority_set extends RequestCmdOperationObject {
	public CMD_5U_046_ControlPriority_set(ownControlPriorityEntry entry)
    {
    	super("SetControlPriority",(byte)ownCommandBase.ownCommandType.SetUpAnswer.getIndex(),
    			(byte)ownCommandBase.ownOperationObject.ControlPriority.getIndex());

    	IsConfigurationHRCD = entry.ConfigurationHRCD?1:0;
    	EnabledHRCD = entry.EnabledHRCD?1:0;
    	RolePriority1 = entry.Role1;
    	RolePriority2 = entry.Role2;
    	RolePriority3 = entry.Role3;
    	RolePriority4 = entry.Role4;
    	RolePriority5 = entry.Role5;
    	RolePriority6 = entry.Role6;
    	RolePriority7 = entry.Role7;
    	RolePriority8 = entry.Role8;
    	RolePriority9 = entry.Role9;
    	RolePriority10 = entry.Role10;
    	RolePriority11 = entry.Role11;
    	RolePriority12 = entry.Role12;
    	RolePriority13 = entry.Role13;
    	RolePriority14 = entry.Role14;
    }

    public ownCommandAnswerBase Parse_set(JSONObject param)  throws Exception
	{
    	//byte [] deviceResultBuffer = new byte[]{CommandType, OperationObject, 0, 0, 0,0,0,0,0,0,0,0,0,0,0};
    	int len = param.getJSONArray("Bytes").size();
    	byte [] deviceResultBuffer = new byte[len];
		for (int i = 0; i < len; i++)
			deviceResultBuffer[i] = param.getJSONArray("Bytes").getByte(i);
    	return new ownControlPriorityAnswer(deviceResultBuffer);
	}
    
    public int IsConfigurationHRCD = 1;
    public int EnabledHRCD = 0;
    public int RolePriority1 = 0;//1-14（数字越大，优先级越高，为0时表示表示不启用该角色）
    public int RolePriority2 = 0;
    public int RolePriority3 = 0;
    public int RolePriority4 = 0;
    public int RolePriority5 = 0;
    public int RolePriority6 = 0;
    public int RolePriority7 = 0;
    public int RolePriority8 = 0;
    public int RolePriority9 = 0;
    public int RolePriority10 = 0;
    public int RolePriority11 = 0;
    public int RolePriority12 = 0;
    public int RolePriority13 = 0;
    public int RolePriority14 = 0;
    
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
	public CMD_5U_046_ControlPriority_set() {
    	super("SetControlPriority",(byte)ownCommandBase.ownCommandType.SetUpAnswer.getIndex(),
    			(byte)ownCommandBase.ownOperationObject.ControlPriority.getIndex());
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
    	IsConfigurationHRCD = param.getIntValue("isConfigured");//entry.ConfigurationHRCD?1:0;
    	EnabledHRCD = param.getIntValue("enabled");//entry.EnabledHRCD?1:0;
    	RolePriority1 = param.getIntValue("priority4role01");//entry.Role1;
    	RolePriority2 = param.getIntValue("priority4role02");
    	RolePriority3 = param.getIntValue("priority4role03");
    	RolePriority4 = param.getIntValue("priority4role04");
    	RolePriority5 = param.getIntValue("priority4role05");
    	RolePriority6 = param.getIntValue("priority4role06");
    	RolePriority7 = param.getIntValue("priority4role07");
    	RolePriority8 = param.getIntValue("priority4role08");
    	RolePriority9 = param.getIntValue("priority4role09");
    	RolePriority10 = param.getIntValue("priority4role10");
    	RolePriority11 = param.getIntValue("priority4role11");
    	RolePriority12 = param.getIntValue("priority4role12");
    	RolePriority13 = param.getIntValue("priority4role13");
    	RolePriority14 = param.getIntValue("priority4role14");
	}
}
