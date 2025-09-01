package com.smp2.annuniatorService.toolsZX._5U;

import com.alibaba.fastjson.JSONObject;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

import communicate.ownCommand.ownCommandAnswerBase;
import communicate.ownCommand.ownCommandBase;
import communicate.ownCommand.ownTimeIntervalScheduleSetAnswer;

public class CMD_5U_014_TimeIntervalSchedule_del extends RequestCmdOperationObject {
	public CMD_5U_014_TimeIntervalSchedule_del(int routeNo)
    {
    	super("DeleteTimeIntervalSchedule",(byte)ownCommandBase.ownCommandType.DeleteAnswer.getIndex(),
    			(byte)ownCommandBase.ownOperationObject.TimeIntervalSchedule.getIndex());
    	ScheduleNo = routeNo;
    }
	public CMD_5U_014_TimeIntervalSchedule_del() {
		super("DeleteTimeIntervalSchedule",(byte)ownCommandBase.ownCommandType.DeleteAnswer.getIndex(),
    			(byte)ownCommandBase.ownOperationObject.TimeIntervalSchedule.getIndex());
	}
	public int ScheduleNo;
    public int ScheduleType=0;//0 表示节假日   1 表示临时
    
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		if(param==null) return null;
		jsonObj2params(param);
		JSONObject rtnmap = wsClient.delCmdAnswer_5U1(this, signalIP, 1, CMD5U_SingletonSetting.getTimeoutMs());
		//JSONObject rtnmap = this.entry2JsonObj(rtn);
		return rtnmap;
	}
	public void jsonObj2params(JSONObject param) throws Exception {
    	this.ScheduleNo = param.getIntValue("ScheduleNo");
    	this.ScheduleType = param.getIntValue("ScheduleType");
	}
    public ownCommandAnswerBase Parse_del(JSONObject param)  throws Exception
	{
    	//byte [] deviceResultBuffer = new byte[]{CommandType, OperationObject, 0, 0, 0,0,0,0,0,0,0,0,0,0,0};
		int len = param.getJSONArray("Bytes").size();
    	byte [] deviceResultBuffer = new byte[len];
		for (int i = 0; i < len; i++)
			deviceResultBuffer[i] = param.getJSONArray("Bytes").getByte(i);
    	return new ownTimeIntervalScheduleSetAnswer(deviceResultBuffer);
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
