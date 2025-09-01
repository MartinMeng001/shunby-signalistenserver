package com.smp2.annuniatorService.toolsZX._5U;

import com.alibaba.fastjson.JSONObject;

import communicate.ownCommand.ownCommandAnswerBase;
import communicate.ownCommand.ownCommandBase;
import communicate.ownCommand.ownTGuidanceRuleAnswer;
import communicate.ownCommand.ownTGuidanceRuleEntry;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_5U_066_TGuidanceRule_set extends RequestCmdOperationObject {
	public CMD_5U_066_TGuidanceRule_set(ownTGuidanceRuleEntry entry, String type)
    {
    	super("SetTGuidanceRule",(byte)ownCommandBase.ownCommandType.SetUpAnswer.getIndex(),
    			(byte)ownCommandBase.ownOperationObject.TGuidanceRule.getIndex());
    	TGRuleNo = entry.tgRuleNo;
    	TGInfoNo = entry.tgInfoNo;
    	TGTemplateNo = entry.tgTemplateNo;
    	FlowGreater = entry.flowGreater;
	   
		if(type.equals("phase"))
		{
			operationName = "SetTGuidancePhaseRule";
			if (entry.tgRuleNo ==0 )
	    		operationName = "AddTGuidancePhaseRule";
			NorthChannel = entry.nchancel;
			EastChannel = entry.echancel;
			SouthChannel = entry.schancel;
			WestChannel = entry.wchancel;
		}else
		{
			operationName = "SetTGuidanceFlowRule";
			if (entry.tgRuleNo ==0 )
	    		operationName = "AddTGuidanceFlowRule";
			FlowLessthan = entry.flowLessthan;
			OccupancyGreater = entry.occupancyGreater;
			OccupancyLessthan = entry.occupancyLessthan;
		}
		Direction = entry.direction;
		TGScreenNo = entry.tgScreenNo;
    }

    public ownCommandAnswerBase Parse_set(JSONObject param)  throws Exception
	{
    	//byte [] deviceResultBuffer = new byte[]{CommandType, OperationObject, 0, 0, 0,0,0,0,0,0,0,0,0,0,0};
    	int len = param.getJSONArray("Bytes").size();
    	byte [] deviceResultBuffer = new byte[len];
		for (int i = 0; i < len; i++)
			deviceResultBuffer[i] = param.getJSONArray("Bytes").getByte(i);
    	return new ownTGuidanceRuleAnswer(deviceResultBuffer);
	}
    
    public int TGRuleNo;//0代表新增
    public int TGInfoNo;
    public int TGTemplateNo;
    public int FlowGreater;
    //public string RuleType;//"PhaseRule"   "FlowRule"
    public int FlowLessthan;
    public int OccupancyGreater;
    public int OccupancyLessthan;
    public int Direction;
    public int TGScreenNo;
    public int NorthChannel;
    public int EastChannel;
    public int SouthChannel;
    public int WestChannel;
    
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
	public CMD_5U_066_TGuidanceRule_set() {
    	super("SetTGuidanceRule",(byte)ownCommandBase.ownCommandType.SetUpAnswer.getIndex(),
    			(byte)ownCommandBase.ownOperationObject.TGuidanceRule.getIndex());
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
		String type = param.getString("type");
    	TGRuleNo = param.getIntValue("tgRuleNo");//entry.tgRuleNo;
    	TGInfoNo = param.getIntValue("tgInfoNo");//entry.tgInfoNo;
    	TGTemplateNo = param.getIntValue("tgTemplateNo");//entry.tgTemplateNo;
    	FlowGreater = param.getIntValue("flowGreater");//entry.flowGreater;
	   
		if(type.equals("phase"))
		{
			operationName = "SetTGuidancePhaseRule";
			if (TGRuleNo ==0 )
	    		operationName = "AddTGuidancePhaseRule";
			NorthChannel = getIntvalueByStringArray4Guidance(param.getString("nchannel"));//entry.nchancel;
			EastChannel = getIntvalueByStringArray4Guidance(param.getString("echannel"));
			SouthChannel = getIntvalueByStringArray4Guidance(param.getString("schannel"));
			WestChannel = getIntvalueByStringArray4Guidance(param.getString("wchannel"));
		}else
		{
			operationName = "SetTGuidanceFlowRule";
			if (TGRuleNo ==0 )
	    		operationName = "AddTGuidanceFlowRule";
			FlowLessthan = param.getIntValue("flowLessthan");//entry.flowLessthan;
			OccupancyGreater = param.getIntValue("occupancyGreater");//entry.occupancyGreater;
			OccupancyLessthan = param.getIntValue("occupancyLessthan");//entry.occupancyLessthan;
		}
		Direction = param.getIntValue("direction");//entry.direction;
		TGScreenNo = param.getIntValue("tgScreenNo");//entry.tgScreenNo;
	}
    private int getIntvalueByStringArray4Guidance(String vals){
        int ret=0;
        if(vals.length()!=8) return ret;
        if(vals.charAt(0)=='1')ret|=0x1;
        if(vals.charAt(1)=='1')ret|=0x2;
        if(vals.charAt(2)=='1')ret|=0x4;
        if(vals.charAt(3)=='1')ret|=0x8;
        if(vals.charAt(4)=='1')ret|=0x10;
        if(vals.charAt(5)=='1')ret|=0x20;
        if(vals.charAt(6)=='1')ret|=0x40;
        if(vals.charAt(7)=='1')ret|=0x80;
        return ret;
    }
}
