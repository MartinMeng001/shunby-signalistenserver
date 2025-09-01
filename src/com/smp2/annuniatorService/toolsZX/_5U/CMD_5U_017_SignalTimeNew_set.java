package com.smp2.annuniatorService.toolsZX._5U;

import java.util.Calendar;
import java.util.Date;

import com.alibaba.fastjson.JSONObject;
import com.smp.common.TimeHelper;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

import communicate.ownCommand.ownCommandAnswerBase;
import communicate.ownCommand.ownCommandBase;
import communicate.ownCommand.ownSignalTimeEntryNew;
import communicate.ownCommand.ownSignalTimeSetAnswerNew;

public class CMD_5U_017_SignalTimeNew_set extends RequestCmdOperationObject {
	public CMD_5U_017_SignalTimeNew_set(ownSignalTimeEntryNew entry)
    {
    	super("SetSignalTimeNew",(byte)ownCommandBase.ownCommandType.SetUpAnswer.getIndex(),
    			(byte)ownCommandBase.ownOperationObject.SignalTimeNew.getIndex());
    	SignalTime = String.format("%04d-%02d-%02d %02d:%02d:%02d", 1900+entry.year,entry.month+1,entry.day,entry.hours,
    			entry.minutes,entry.seconds);
    }
	public CMD_5U_017_SignalTimeNew_set() {
		super("SetSignalTimeNew",(byte)ownCommandBase.ownCommandType.SetUpAnswer.getIndex(),
    			(byte)ownCommandBase.ownOperationObject.SignalTimeNew.getIndex());
	}
	public String SignalTime;
	protected void jsonobj2params(JSONObject param) throws Exception{
		String timeval = param.getString("Interval");
		Date dt = TimeHelper.stringToDate(timeval);  
		Calendar dar = Calendar.getInstance();
		dar.setTime(dt);
		SignalTime = String.format("%04d-%02d-%02d %02d:%02d:%02d", dar.get(Calendar.YEAR),dar.get(Calendar.MONTH)+1,dar.get(Calendar.DAY_OF_MONTH),dar.get(Calendar.HOUR_OF_DAY),
				dar.get(Calendar.MINUTE),dar.get(Calendar.SECOND));
	}
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		jsonobj2params(param);
		JSONObject rtnmap = wsClient.setCmdAnswer1_5U(this, signalIP, 1, CMD5U_SingletonSetting.getTimeoutMs());
		return rtnmap;
	}
    public ownCommandAnswerBase Parse_set(JSONObject param)  throws Exception
	{
    	//byte [] deviceResultBuffer = new byte[]{CommandType, OperationObject, 0, 0, 0,0,0,0,0,0,0,0,0,0,0};
    	int len = param.getJSONArray("Bytes").size();
    	byte [] deviceResultBuffer = new byte[len];
		for (int i = 0; i < len; i++)
			deviceResultBuffer[i] = param.getJSONArray("Bytes").getByte(i);
    	return new ownSignalTimeSetAnswerNew(deviceResultBuffer);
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
}
