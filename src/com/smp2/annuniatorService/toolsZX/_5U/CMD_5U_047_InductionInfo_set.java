package com.smp2.annuniatorService.toolsZX._5U;



import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;

import communicate.ownCommand.ownCommandAnswerBase;
import communicate.ownCommand.ownCommandBase;
import communicate.ownCommand.ownInductionInfoAnswer;
import communicate.ownCommand.ownInductionInfoControlEntry;
import communicate.ownCommand.ownInductionInfoEntry;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_5U_047_InductionInfo_set extends RequestCmdOperationObject {
	public CMD_5U_047_InductionInfo_set(ownInductionInfoEntry entry)
    {
    	super("SetInductionInfo",(byte)ownCommandBase.ownCommandType.SetUpAnswer.getIndex(),
    			(byte)ownCommandBase.ownOperationObject.InductionInfo.getIndex());
    	if (entry.InductionInfoNo == 0) operationName = "AddInductionInfo";
    	
    	InductionInfoNo = entry.InductionInfoNo;
    	StrInfo = entry.strInfo;
    }

    public ownCommandAnswerBase Parse_set(JSONObject param)  throws Exception
	{
    	//byte [] deviceResultBuffer = new byte[]{CommandType, OperationObject, param.getJSONArray("Bytes").getByte(2), 0, 0,0,0,0,0,0,0,0,0,0,0};
    	int len = param.getJSONArray("Bytes").size();
    	byte [] deviceResultBuffer = new byte[len];
		for (int i = 0; i < len; i++)
			deviceResultBuffer[i] = param.getJSONArray("Bytes").getByte(i);
		
    	return new ownInductionInfoAnswer(deviceResultBuffer);
	}
    
    public int InductionInfoNo;//1-255 0表示新增
    public String StrInfo;//GBK编码
    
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
	public CMD_5U_047_InductionInfo_set() {
    	super("SetInductionInfo",(byte)ownCommandBase.ownCommandType.SetUpAnswer.getIndex(),
    			(byte)ownCommandBase.ownOperationObject.InductionInfo.getIndex());
	}
	

	
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		if(param==null) return null;
		JSONObject rtnmap = new JSONObject();
		JSONArray resultarr = new JSONArray();
		JSONArray items = param.getJSONArray("rows");
		int result = 0;
		for(int i=0;i<items.size();i++) {
			jsonobj2params(items.getJSONObject(i));
			JSONObject rtnmap2 = wsClient.setCmdAnswer1_5U(this, signalIP, 1, CMD5U_SingletonSetting.getTimeoutMs());
			//rtnmap.put(title, rtnmap2.getString("success"));
			if(rtnmap2.getString("success").equals("ok")) {
				resultarr.add(i+1);
				if(result == 0)result = 1;
			}			
		}
		rtnmap.put("result", resultarr);
		if(result==1)rtnmap.put("success", "ok");
		else rtnmap.put("success", "");
		
		//JSONObject rtnmap = this.entry2JsonObj(rtn);
		return rtnmap;
		
//		jsonobj2params(param);
//		JSONObject rtnmap = wsClient.setCmdAnswer1_5U(this, signalIP, 1, 5000);
//		//JSONObject rtnmap = this.entry2JsonObj(rtn);
//		return rtnmap;
	}
	protected void jsonobj2params(JSONObject param) {
    	InductionInfoNo = param.getIntValue("NUM");//entry.InductionInfoNo;
    	StrInfo = param.getString("INFO");
    	if (InductionInfoNo == 0) operationName = "AddInductionInfo";
	}
}
