package com.smp2.annuniatorService.toolsZX._5U;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

import communicate.ownCommand.ownCommandAnswerBase;
import communicate.ownCommand.ownCommandBase;
import communicate.ownCommand.ownDailySchedule;
import communicate.ownCommand.ownDailyScheduleForWeeklySetAnswer;

public class CMD_5U_013_DailyScheduleForWeekly_set extends RequestCmdOperationObject {
    public CMD_5U_013_DailyScheduleForWeekly_set(ownDailySchedule DailySchedule)
    {
    	super("SetDailyScheduleForWeekly",(byte)ownCommandBase.ownCommandType.SetUpAnswer.getIndex(),
    			(byte)ownCommandBase.ownOperationObject.DailyScheduleForWeekly.getIndex());
    	this.ScheduleNo = DailySchedule.ScheduleNo;
    	this.DailyPlanNo = DailySchedule.DailyPlanNo;
    }
    public CMD_5U_013_DailyScheduleForWeekly_set() {
    	super("SetDailyScheduleForWeekly",(byte)ownCommandBase.ownCommandType.SetUpAnswer.getIndex(),
    			(byte)ownCommandBase.ownOperationObject.DailyScheduleForWeekly.getIndex());
    }

    public int ScheduleNo; //=0 表示新增,-- 修改0，表示无效，
    public int DailyPlanNo;
    public int WeekDay;	// 周1（1）到周日（7）
    
    protected String getWeekInfo(int index) {
    	if(index==1) return "Mon";
    	if(index==2) return "Tue";
    	if(index==3) return "Wed";
    	if(index==4) return "Thur";
    	if(index==5) return "Fri";
    	if(index==6) return "Sat";
    	if(index==7) return "Sun";
    	return "Err";
    }
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		if(param==null) return null;
		JSONObject rtnmap = new JSONObject();
		JSONArray items = param.getJSONArray("schedules");
		int result = 0;
		for(int i=0;i<items.size();i++) {
			if(i>=7) break;
			String title = getWeekInfo(i+1);
			JSONObject item = items.getJSONObject(i);
			jsonObj2params(item);
			if(this.ScheduleNo==0) continue;
			JSONObject rtnmap2 = wsClient.setCmdAnswer1_5U(this, signalIP, 1, CMD5U_SingletonSetting.getTimeoutMs());//CMD5U_SingletonSetting.getTimeoutMs()
			if(rtnmap2==null)rtnmap2 = wsClient.setCmdAnswer1_5U(this, signalIP, 1, CMD5U_SingletonSetting.getTimeoutMs());
			if(rtnmap2==null) continue;
			if(rtnmap2.getString("success").equals("ok_new")) {
				toNewParams();
				rtnmap2 = wsClient.setCmdAnswer1_5U(this, signalIP, 1, CMD5U_SingletonSetting.getTimeoutMs());
			}
			rtnmap.put(title, rtnmap2.getString("success"));
			if(result==0) {
				if(rtnmap2.getString("success").equals("ok")) result = 1;
			}
		}
		if(result==1)rtnmap.put("success", "ok");
		else rtnmap.put("success", "");
		
		//JSONObject rtnmap = this.entry2JsonObj(rtn);
		return rtnmap;
	}
	public void jsonObj2params(JSONObject param) throws Exception {
    	this.ScheduleNo = param.getIntValue("ScheduleNo");
    	this.DailyPlanNo = param.getIntValue("DailyPlanNo");
    	this.WeekDay = param.getIntValue("WeekDay");
	}
	protected void toNewParams() {
		this.ScheduleNo = 0;
	}
    public ownCommandAnswerBase Parse_set(JSONObject param)  throws Exception
	{
    	System.out.println("[DEBUG5U]WEEK-SCHEDULE data2 = "+param.toJSONString());
    	//byte [] deviceResultBuffer = new byte[]{CommandType, OperationObject, 0, 0, 0,0,0,0,0,0,0,0,0,0,0};
    	int len = param.getJSONArray("Bytes").size();
    	byte [] deviceResultBuffer = new byte[len];
		for (int i = 0; i < len; i++)
			deviceResultBuffer[i] = param.getJSONArray("Bytes").getByte(i);
    	return new ownDailyScheduleForWeeklySetAnswer(deviceResultBuffer);
	}
	public JSONObject Parse_set1(JSONObject params) throws Exception{
		System.out.println("[DEBUG5U]WEEK-SCHEDULE data = "+params.toJSONString());
		ownCommandAnswerBase ret = Parse_set(params);
		JSONObject retobj=new JSONObject();
		if(ret==null) {
			System.out.println("ParseSet1 return null ");
			return retobj;
		}
		if(ret.getSucceed()) {
			retobj.put("success", "ok");
		}else if(ret.getSucceedResult()==2){
			retobj.put("success", "ok_new");
			//retobj.put("", retobj)
		}else {
			retobj.put("success", "");
		}
		System.out.println("ParseSet1 return : "+retobj.toJSONString());
		return retobj;
	}
}
