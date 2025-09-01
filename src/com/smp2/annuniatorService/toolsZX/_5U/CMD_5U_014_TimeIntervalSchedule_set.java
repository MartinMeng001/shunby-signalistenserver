package com.smp2.annuniatorService.toolsZX._5U;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

import communicate.ownCommand.ownCommandAnswerBase;
import communicate.ownCommand.ownCommandBase;
import communicate.ownCommand.ownTimeIntervalScheduleEntry;
import communicate.ownCommand.ownTimeIntervalScheduleSetAnswer;

public class CMD_5U_014_TimeIntervalSchedule_set extends RequestCmdOperationObject {
	public CMD_5U_014_TimeIntervalSchedule_set(ownTimeIntervalScheduleEntry entry)
    {
    	super("SetTimeIntervalSchedule",(byte)ownCommandBase.ownCommandType.SetUpAnswer.getIndex(),
    			(byte)ownCommandBase.ownOperationObject.TimeIntervalSchedule.getIndex());
    	ownTimeIntervalScheduleEntry.ownTimeIntervalSchedule hs = (ownTimeIntervalScheduleEntry.ownTimeIntervalSchedule)entry.Schedules.elementAt(0);
    	if(hs.ScheduleNo == 0) {
    		operationName = "AddTimeIntervalSchedule";
    	}
    	ScheduleNo = hs.ScheduleNo;
    	ownTimeIntervalScheduleEntry.ownScheduleType oST = entry.ScheduleType;
		ScheduleType = (oST == ownTimeIntervalScheduleEntry.ownScheduleType.Holiday) ? 0 : 1;
		StartTime = String.format("%04d-%02d-%02d", hs.StartYear, hs.StartMonth, hs.StartDay);
		EndTime = String.format("%04d-%02d-%02d", hs.EndYear, hs.EndMonth, hs.EndDay);
		DailyPlanNo = hs.DailyPlanNo;
    }
	public CMD_5U_014_TimeIntervalSchedule_set() {
    	super("SetTimeIntervalSchedule",(byte)ownCommandBase.ownCommandType.SetUpAnswer.getIndex(),
    			(byte)ownCommandBase.ownOperationObject.TimeIntervalSchedule.getIndex());
	}
	public int ScheduleNo;//=0 表示新增
    public int ScheduleType;//0 表示节假日   1 表示临时
    public String StartTime;//xxxx-xx-xx
    public String EndTime;//xxxx-xx-xx
    public int DailyPlanNo;
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		if(param==null) return null;
		JSONObject rtnmap = new JSONObject();
		//ownControlSchemeConfigurationEntry entry = jsonObj2Entry(param, signalIP, wsClient);
		JSONArray array = param.getJSONArray("schedules");
		int result = 0;
		JSONArray retArray = new JSONArray();
		for(int i=0;i<array.size();i++) {
			JSONObject item = array.getJSONObject(i);
			jsonObj2params(item);
			JSONObject rtnmap2 = wsClient.setCmdAnswer1_5U(this, signalIP, 1, CMD5U_SingletonSetting.getTimeoutMs());
			try {
				if(rtnmap2.getString("success").equals("ok")) {
					result = 1;
					retArray.add(ScheduleNo);
				}
			}catch(Exception e) {
				break;
			}
		}
		if(result==1)rtnmap.put("success", "ok");
		else rtnmap.put("success", "");
		rtnmap.put("result", retArray);
		
		//JSONObject rtnmap = this.entry2JsonObj(rtn);
		return rtnmap;
	}
	public void jsonObj2params(JSONObject param) throws Exception {
    	this.ScheduleNo = param.getIntValue("ScheduleNo");
    	this.DailyPlanNo = param.getIntValue("DailyPlanNo");
    	this.ScheduleType = param.getIntValue("ScheduleType");// (oST == ownTimeIntervalScheduleEntry.ownScheduleType.Holiday) ? 0 : 1;
    	this.StartTime = param.getString("StartTime");//String.format("%04d-%02d-%02d", hs.StartYear, hs.StartMonth, hs.StartDay);
    	this.EndTime = param.getString("EndTime");//String.format("%04d-%02d-%02d", hs.EndYear, hs.EndMonth, hs.EndDay);
    	if(this.ScheduleNo == 0) {
    		operationName = "AddTimeIntervalSchedule";
    	}
	}
    public ownCommandAnswerBase Parse_set(JSONObject param)  throws Exception
	{
    	//byte [] deviceResultBuffer = new byte[]{CommandType, OperationObject, 0, 0, 0,0,0,0,0,0,0,0,0,0,0};
    	int len = param.getJSONArray("Bytes").size();
    	byte [] deviceResultBuffer = new byte[len];
		for (int i = 0; i < len; i++)
			deviceResultBuffer[i] = param.getJSONArray("Bytes").getByte(i);
    	return new ownTimeIntervalScheduleSetAnswer(deviceResultBuffer);
	}
	public JSONObject Parse_set1(JSONObject params) throws Exception{
		ownCommandAnswerBase ret = Parse_set(params);
		JSONObject retobj=new JSONObject();
		if(ret==null) return retobj;
		if("设置失败".equals(params.getString("ErrorInfo"))) {
			retobj.put("success", "");
		}else {
			retobj.put("success", "ok");
		}
		return retobj;
	}
}
