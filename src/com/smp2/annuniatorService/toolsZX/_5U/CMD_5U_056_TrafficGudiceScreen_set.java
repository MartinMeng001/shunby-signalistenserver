package com.smp2.annuniatorService.toolsZX._5U;

import com.alibaba.fastjson.JSONObject;

import communicate.ownCommand.ownCommandAnswerBase;
import communicate.ownCommand.ownCommandBase;
import communicate.ownCommand.ownTrafficGudiceScreenAnswer;
import communicate.ownCommand.ownTrafficGudiceScreenEntry;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_5U_056_TrafficGudiceScreen_set extends RequestCmdOperationObject {
	public CMD_5U_056_TrafficGudiceScreen_set(ownTrafficGudiceScreenEntry entry)
    {
    	super("SetTrafficGudiceScreen",(byte)ownCommandBase.ownCommandType.SetUpAnswer.getIndex(),
    			(byte)ownCommandBase.ownOperationObject.TrafficGudiceScreen.getIndex());
		if (entry.screensCount() > 0) {
			ownTrafficGudiceScreenEntry.ownTrafficGudiceScreen s = (ownTrafficGudiceScreenEntry.ownTrafficGudiceScreen) entry.screens.elementAt(0);
			ScreenNo = s.screenNo;
			if (s.screenNo == 0)
				operationName = "AddTrafficGudiceScreen";
			ScreenIp = s.screenIP;
			ScreenPort = Integer.parseInt(s.screenPort);
		}
    }

    public ownCommandAnswerBase Parse_set(JSONObject param)  throws Exception
	{
    	//byte [] deviceResultBuffer = new byte[]{CommandType, OperationObject, 0, 0, 0,0,0,0,0,0,0,0,0,0,0};
    	int len = param.getJSONArray("Bytes").size();
    	byte [] deviceResultBuffer = new byte[len];
		for (int i = 0; i < len; i++)
			deviceResultBuffer[i] = param.getJSONArray("Bytes").getByte(i);
    	return new ownTrafficGudiceScreenAnswer(deviceResultBuffer);
	}
    
    public int ScreenNo = 0;//0表示新增
    public String ScreenIp = "";
    public int ScreenPort = 0;
    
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
	public CMD_5U_056_TrafficGudiceScreen_set() {
    	super("SetTrafficGudiceScreen",(byte)ownCommandBase.ownCommandType.SetUpAnswer.getIndex(),
    			(byte)ownCommandBase.ownOperationObject.TrafficGudiceScreen.getIndex());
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
		ScreenNo = param.getIntValue("screenNO");// s.screenNo;
		if (ScreenNo == 0)
			operationName = "AddTrafficGudiceScreen";
		ScreenIp = param.getString("screenIP");// s.screenIP;
		ScreenPort = param.getIntValue("screenPort");// Integer.parseInt(s.screenPort);
	}
}
