package com.smp2.annuniatorService.toolsZX._5U;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;

import communicate.ownCommand.ownCommandAnswerBase;
import communicate.ownCommand.ownCommandBase;
import communicate.ownCommand.ownCrossingInformationEntry;
import communicate.ownCommand.ownCrossingInformationSetAnswer;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_5U_060_CrossingInformation_set extends RequestCmdOperationObject {
	public CMD_5U_060_CrossingInformation_set(ownCrossingInformationEntry entry) {
		super("SetCrossingInformation",(byte)ownCommandBase.ownCommandType.SetUpAnswer.getIndex(),
    			(byte)ownCommandBase.ownOperationObject.CrossingInformation.getIndex());
		
		CrossingName = entry.CrossingName;
		this.Longitude = String.format("%s%7.4f", entry.Longitude.Type.toString().substring(0,1),entry.Longitude.Value);
		this.Latitude = String.format("%s%7.4f", entry.Latitude.Type.toString().substring(0,1),entry.Latitude.Value);
		EastStartAngle = entry.EastStartAngle;
		EastEndAngle = entry.EastEndAngle;
		SouthStartAngle = entry.SouthStartAngle;
		SouthEndAngle = entry.SouthEndAngle;
		WesternStartAngle = entry.WesternStartAngle;
		WesternEndAngle = entry.WesternEndAngle;
		NorthStartAngle = entry.NorthStartAngle;
		NorthEndAngle = entry.NorthEndAngle;
	}
	
	public ownCommandAnswerBase Parse_set(JSONObject param)  throws Exception
	{
    	//byte [] deviceResultBuffer = new byte[]{CommandType, OperationObject, 0, 0, 0,0,0,0,0,0,0,0,0,0,0};
		int len = param.getJSONArray("Bytes").size();
    	byte [] deviceResultBuffer = new byte[len];
		for (int i = 0; i < len; i++)
			deviceResultBuffer[i] = param.getJSONArray("Bytes").getByte(i);
    	return new ownCrossingInformationSetAnswer(deviceResultBuffer);
	}
	
	public String CrossingName;
    public String Longitude;//W121.6041
    public String Latitude;//N37.3961
    public int EastStartAngle;
    public int EastEndAngle;
    public int SouthStartAngle;
    public int SouthEndAngle;
    public int WesternStartAngle;
    public int WesternEndAngle;
    public int NorthStartAngle;
    public int NorthEndAngle;
    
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
	public CMD_5U_060_CrossingInformation_set() {
		super("SetCrossingInformation",(byte)ownCommandBase.ownCommandType.SetUpAnswer.getIndex(),
    			(byte)ownCommandBase.ownOperationObject.CrossingInformation.getIndex());
	}
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		if(param==null) return null;
		jsonobj2params(param);
		JSONObject rtnmap = wsClient.setCmdAnswer1_5U(this, signalIP, 1, 20000);
		//JSONObject rtnmap = this.entry2JsonObj(rtn);
		return rtnmap;
	}

	protected void jsonobj2params(JSONObject param) {
		CrossingName = param.getJSONObject("systemComponents").getString("CrossingName");//entry.CrossingName;
		this.Longitude = param.getJSONObject("systemComponents").getString("Longitude");//String.format("%s%7.4f", entry.Longitude.Type.toString().substring(0,1),entry.Longitude.Value);
		this.Latitude = param.getJSONObject("systemComponents").getString("Latitude");//String.format("%s%7.4f", entry.Latitude.Type.toString().substring(0,1),entry.Latitude.Value);
		EastStartAngle = param.getJSONObject("systemComponents").getIntValue("EastStartAngle");//entry.EastStartAngle;
		EastEndAngle = param.getJSONObject("systemComponents").getIntValue("EastEndAngle");//entry.EastEndAngle;
		SouthStartAngle = param.getJSONObject("systemComponents").getIntValue("SouthStartAngle");//entry.SouthStartAngle;
		SouthEndAngle = param.getJSONObject("systemComponents").getIntValue("SouthEndAngle");//entry.SouthEndAngle;
		WesternStartAngle = param.getJSONObject("systemComponents").getIntValue("WesternStartAngle");//entry.WesternStartAngle;
		WesternEndAngle = param.getJSONObject("systemComponents").getIntValue("WesternEndAngle");//entry.WesternEndAngle;
		NorthStartAngle = param.getJSONObject("systemComponents").getIntValue("NorthStartAngle");//entry.NorthStartAngle;
		NorthEndAngle = param.getJSONObject("systemComponents").getIntValue("NorthEndAngle");//entry.NorthEndAngle;
	}
}
