package com.smp2.annuniatorService.toolsZX._5U;

import java.util.HashMap;
import java.util.Map;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

import communicate.ownCommand.ownCommandAnswerBase;
import communicate.ownCommand.ownCommandBase;
import communicate.ownCommand.ownDailyPlanSetAnswer;

public class CMD_5U_015_DailyPlan_del extends RequestCmdOperationObject {
	public CMD_5U_015_DailyPlan_del(int planNo)
    {
    	super("DeleteDailyPlan",(byte)ownCommandBase.ownCommandType.DeleteAnswer.getIndex(),
    			(byte)ownCommandBase.ownOperationObject.DailyPlan.getIndex());
    	PlanNo = planNo;
    }
	public CMD_5U_015_DailyPlan_del() {
    	super("DeleteDailyPlan",(byte)ownCommandBase.ownCommandType.DeleteAnswer.getIndex(),
    			(byte)ownCommandBase.ownOperationObject.DailyPlan.getIndex());
	}
	public int PlanNo;
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		if(param==null) return null;
		PlanNo = param.getIntValue("DAYPLANID");
		JSONObject rtnmap = wsClient.delCmdAnswer_5U1(this, signalIP, 1, CMD5U_SingletonSetting.getTimeoutMs());
		//System.out.println("CMD_5U_015_DailyPlan_del ret = "+rtnmap.toJSONString());
		return rtnmap;
	}
	public JSONObject entry2JsonObj(ownDailyPlanSetAnswer rtn) throws Exception{
		Map<String, Object> rtnmap = new HashMap<>();
        if (rtn.getSucceed())
        {
                rtnmap.put("success", "ok");
        }
        else rtnmap.put("success", "");
        return JSONObject.parseObject(JSON.toJSONString(rtnmap));
	}
	public ownCommandAnswerBase Parse_del(JSONObject param)  throws Exception
	{
    	//byte [] deviceResultBuffer = new byte[]{CommandType, OperationObject, 0, 0, 0,0,0,0,0,0,0,0,0,0,0};
		int len = param.getJSONArray("Bytes").size();
    	byte [] deviceResultBuffer = new byte[len];
		for (int i = 0; i < len; i++)
			deviceResultBuffer[i] = param.getJSONArray("Bytes").getByte(i);
    	return new ownDailyPlanSetAnswer(deviceResultBuffer);
	}
	public JSONObject Parse_del1(JSONObject params) throws Exception{
		//if(params==null)System.out.println("CMD_5U_015_DailyPlan_del Parse_del1 = null");
		//else System.out.println("CMD_5U_015_DailyPlan_del Parse_del1 = "+params.toJSONString());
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
