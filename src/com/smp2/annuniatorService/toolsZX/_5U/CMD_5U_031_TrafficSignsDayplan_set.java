package com.smp2.annuniatorService.toolsZX._5U;

import java.util.Vector;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;

import communicate.ownCommand.ownCommandAnswerBase;
import communicate.ownCommand.ownCommandBase;
import communicate.ownCommand.ownTrafficSignsDayplanAnswer;
import communicate.ownCommand.ownTrafficSignsDayplanEntry;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_5U_031_TrafficSignsDayplan_set extends RequestCmdOperationObject {
	public CMD_5U_031_TrafficSignsDayplan_set(ownTrafficSignsDayplanEntry entry) {
		super("SetTrafficSignsDayplan", (byte) ownCommandBase.ownCommandType.SetUpAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.TrafficSignsDayplan.getIndex());
		if (entry.DayplanNo == 0) {
			operationName = "AddTrafficSignsDayplan";
		}
		DayPlanNo = entry.DayplanNo;
		for (int i = 0; i < entry.DayplanCount(); i++) {
			ownTrafficSignsDayplanEntry.ownTrafficSignsDayplan p = (ownTrafficSignsDayplanEntry.ownTrafficSignsDayplan) entry.TrafficSignsDayplans
					.elementAt(i);

			TrafficSignsDayplan_5U dp = new TrafficSignsDayplan_5U();
			dp.StartTime = String.format("%02d:%02d:%02d", p.StartHour,p.StartMinute,p.StartSecond);
			dp.EndTime = String.format("%02d:%02d:%02d", p.EndHour,p.EndMinute,p.EndSecond);
			TrafficSignsDayplans.add(dp);
		}
	}

	public int DayPlanNo = 0;
	public Vector<TrafficSignsDayplan_5U> TrafficSignsDayplans = new Vector<TrafficSignsDayplan_5U>();
	
	public ownCommandAnswerBase Parse_set(JSONObject param)  throws Exception
	{
    	//byte [] deviceResultBuffer = new byte[]{CommandType, OperationObject, 0, 0, 0,0,0,0,0,0,0,0,0,0,0};
    	int len = param.getJSONArray("Bytes").size();
    	byte [] deviceResultBuffer = new byte[len];
		for (int i = 0; i < len; i++)
			deviceResultBuffer[i] = param.getJSONArray("Bytes").getByte(i);
    	return new ownTrafficSignsDayplanAnswer(deviceResultBuffer);
	}

	public class TrafficSignsDayplan_5U {
		public String StartTime;// eg. 10:30:00
		public String EndTime;// eg. 10:30:00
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
	public CMD_5U_031_TrafficSignsDayplan_set() {
		super("SetTrafficSignsDayplan", (byte) ownCommandBase.ownCommandType.SetUpAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.TrafficSignsDayplan.getIndex());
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
		DayPlanNo = param.getIntValue("DayPlanNo");
		JSONArray array = param.getJSONArray("rows");
		for (int i = 0; i < array.size(); i++) {
			JSONObject p = array.getJSONObject(i);

			TrafficSignsDayplan_5U dp = new TrafficSignsDayplan_5U();
			dp.StartTime = String.format("%02d:%02d:%02d", p.getIntValue("StartHour"),p.getIntValue("StartMinute"),p.getIntValue("StartSecond"));
			dp.EndTime = String.format("%02d:%02d:%02d", p.getIntValue("EndHour"),p.getIntValue("EndMinute"),p.getIntValue("EndSecond"));
			TrafficSignsDayplans.add(dp);
		}
		if (DayPlanNo == 0) {
			operationName = "AddTrafficSignsDayplan";
		}
	}
}
