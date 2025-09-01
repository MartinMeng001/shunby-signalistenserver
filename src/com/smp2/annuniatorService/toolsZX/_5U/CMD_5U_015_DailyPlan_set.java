package com.smp2.annuniatorService.toolsZX._5U;

import java.util.Vector;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

import communicate.ownCommand.ownCommandAnswerBase;
import communicate.ownCommand.ownCommandBase;
import communicate.ownCommand.ownDailyPlanEntry;
//import communicate.ownCommand.ownDailyPlanEntry.ownDailayControlSchemeControlMode;
import communicate.ownCommand.ownDailyPlanSetAnswer;

public class CMD_5U_015_DailyPlan_set extends RequestCmdOperationObject {
	public CMD_5U_015_DailyPlan_set(ownDailyPlanEntry dailyPlanEntry)
    {
    	super("SetDailyPlan",(byte)ownCommandBase.ownCommandType.SetUpAnswer.getIndex(),
    			(byte)ownCommandBase.ownOperationObject.DailyPlan.getIndex());
    	if (dailyPlanEntry.PlanNo == 0) {
    		operationName = "AddDailyPlan";
		}
    	PlanNo = dailyPlanEntry.PlanNo;
    	TimeIntervalCount = dailyPlanEntry.TimeIntervalCount();
    	
        for (int t = 0; t < dailyPlanEntry.TimeIntervalCount(); t++)
        {
          ownDailyPlanEntry.ownTimeInterval item = (ownDailyPlanEntry.ownTimeInterval)dailyPlanEntry.TimeIntervals.elementAt(t);
  
          DailyPlan dPlan = new DailyPlan();
          dPlan.ControlMode = item.ControlMode.getIndex();
          dPlan.SchemeNo = item.PlanNo;
          dPlan.StartTime = String.format("%02d:%02d", item.StartHour,item.StartMinute);
          TimeIntervalList.add(dPlan);
        }
    }
	public CMD_5U_015_DailyPlan_set() {
    	super("SetDailyPlan",(byte)ownCommandBase.ownCommandType.SetUpAnswer.getIndex(),
    			(byte)ownCommandBase.ownOperationObject.DailyPlan.getIndex());
	}
	public int PlanNo;//0表示新增
    public int TimeIntervalCount;
    public Vector<DailyPlan> TimeIntervalList = new Vector<DailyPlan>();

    protected void jsonobj2params(JSONObject param, int totals) {
    	if(param==null) return;
    	PlanNo = param.getIntValue("DAYPLANID");
    	if(PlanNo==0 || PlanNo > totals) {
    		PlanNo=0;
    		operationName = "AddDailyPlan";
    	}

    	JSONArray array = param.getJSONArray("periods");
    	TimeIntervalCount = array.size();
    	for(int i=0;i<TimeIntervalCount;i++) {
    		//if(i>(TimeIntervalCount-1))break;
            DailyPlan dPlan = new DailyPlan();
            dPlan.ControlMode = ((JSONObject)array.get(i)).getIntValue("ControlMode");
            dPlan.SchemeNo = ((JSONObject)array.get(i)).getIntValue("schemeno");
            dPlan.StartTime = String.format("%02d:%02d", ((JSONObject)array.get(i)).getIntValue("StartHour"),((JSONObject)array.get(i)).getIntValue("StartMinute"));
            TimeIntervalList.add(dPlan);
    	}
    }
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
	    CMD_5U_001_SignalBaseInformation_get prtn = new CMD_5U_001_SignalBaseInformation_get();
	    JSONObject jsonobj = prtn.setData(param, signalIP, wsClient);
	    int totals = jsonobj.getIntValue("configuredDailyPlanCount");
		jsonobj2params(param, totals);
		JSONObject rtnmap = wsClient.setCmdAnswer1_5U(this, signalIP, 1, CMD5U_SingletonSetting.getTimeoutMs());
		//JSONObject rtnmap = this.entry2JsonObj(rtn);
		return rtnmap;
	}
    public ownCommandAnswerBase Parse_set(JSONObject param)  throws Exception
	{
    	//byte [] deviceResultBuffer = new byte[]{CommandType, OperationObject, 0, 0, 0,0,0,0,0,0,0,0,0,0,0};
    	int len = param.getJSONArray("Bytes").size();
    	byte [] deviceResultBuffer = new byte[len];
		for (int i = 0; i < len; i++)
			deviceResultBuffer[i] = param.getJSONArray("Bytes").getByte(i);
    	return new ownDailyPlanSetAnswer(deviceResultBuffer);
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
    public class DailyPlan
    {
        public DailyPlan()
        {
            StartTime = "";
            ControlMode = 0;
            SchemeNo = 0;
        }
        public String StartTime;// 12:00
        public int ControlMode;
        public int SchemeNo;
    }
}
