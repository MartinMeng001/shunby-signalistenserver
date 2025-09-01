package com.smp2.annuniatorService.toolsZX._5U;

import java.util.Iterator;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;

import communicate.ownCommand.ownCommandAnswerBase;
import communicate.ownCommand.ownCommandBase;
import communicate.ownCommand.ownSpecialHoursAnswer;
import communicate.ownCommand.ownSpecialHoursEntry;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_5U_041_SpecialHours_set extends RequestCmdOperationObject {
	public CMD_5U_041_SpecialHours_set(ownSpecialHoursEntry entry) {
		super("SetSpecialHours",(byte)ownCommandBase.ownCommandType.SetUpAnswer.getIndex(),
    			(byte)ownCommandBase.ownOperationObject.SpecialHours.getIndex());
		if(entry.SpecialHoursNo == 0) {
			operationName = "AddSpecialHours";
		}
		SpecialEnable = entry.SpecialEnable ? 1 : 0;
		SpecialHoursNo = entry.SpecialHoursNo;
		StartTime = String.format("%04d-%02d-%02d %02d:%02d:00", entry.StartYear, entry.StartMonth, entry.StartDay,
				entry.StartHour, entry.StartMinute);
		EndTime = String.format("%04d-%02d-%02d %02d:%02d:00", entry.EndYear, entry.EndMonth, entry.EndDay,
				entry.EndHour, entry.EndMinute);
		HoursControlMode = entry.HoursControlMode.toString();
		SchemeNo = entry.SchemeNo;
	}
	
	public int SpecialEnable;
    public int SpecialHoursNo;//0表示新增
    public String StartTime;//eg. 2021-01-01 10:30:00
    public String EndTime;
    public String HoursControlMode;//"Timing","Sensing" ,"LineCoordination","RegionalCoordination","AdaptiveControl" ,"Close", "YellowFlash", "LineCoordinationInduction"
    public int SchemeNo;
	
	public ownCommandAnswerBase Parse_set(JSONObject param)  throws Exception
	{
    	//byte [] deviceResultBuffer = new byte[]{CommandType, OperationObject, 0, 0, 0,0,0,0,0,0,0,0,0,0,0};
    	int len = param.getJSONArray("Bytes").size();
    	byte [] deviceResultBuffer = new byte[len];
		for (int i = 0; i < len; i++)
			deviceResultBuffer[i] = param.getJSONArray("Bytes").getByte(i);
    	return new ownSpecialHoursAnswer(deviceResultBuffer);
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
	public CMD_5U_041_SpecialHours_set() {
		super("SetSpecialHours",(byte)ownCommandBase.ownCommandType.SetUpAnswer.getIndex(),
    			(byte)ownCommandBase.ownOperationObject.SpecialHours.getIndex());
	}
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		if(param==null) return null;
		JSONObject rtnmap = jsonobj2params(param, signalIP, wsClient);
		//JSONObject rtnmap = wsClient.setCmdAnswer1_5U(this, signalIP, 1, 5000);
		//JSONObject rtnmap = this.entry2JsonObj(rtn);
		return rtnmap;
	}
	protected JSONObject jsonobj2params(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception {
		JSONObject retobj=new JSONObject();
		
		JSONArray array = param.getJSONArray("rows");
		if (array.size() <= 0) {
			operationName = "_INVALID_";
			retobj.put("success", "");
		} else {
			JSONArray rows = new JSONArray();
			for (Iterator<Object> iter = array.iterator(); iter.hasNext(); ) {
				JSONObject jsonObject = (JSONObject)iter.next();
				SpecialHoursNo = jsonObject.getIntValue("specialNO");
				if(SpecialHoursNo == 0) {
					operationName = "AddSpecialHours";
				}
				SpecialEnable = jsonObject.getIntValue("enable");//entry.SpecialEnable ? 1 : 0;
				//jsonObject.getIntValue("enable");
				StartTime = jsonObject.getString("StartTime");
				EndTime = jsonObject.getString("EndTime");
				HoursControlMode = getModeStringByIndex(jsonObject.getIntValue("mode"));//entry.HoursControlMode.toString();
				SchemeNo = jsonObject.getIntValue("schemeno");//entry.SchemeNo;
				JSONObject rtnmap = wsClient.setCmdAnswer1_5U(this, signalIP, 1, CMD5U_SingletonSetting.getTimeoutMs());
				if(rtnmap==null) continue;
				if(rtnmap.getString("success").equals("ok")) {
					rows.add(SpecialHoursNo);
				}
			}
			retobj.put("result", rows);
			if(rows.size()==0) {
				retobj.put("success", "");
			}else {
				retobj.put("success", "ok");
			}
		}
		return retobj;
	}
	protected String getModeStringByIndex(int index) {
	       switch (index) {
	       case 1:
	         return "Timing";
	       case 2:
	         return "Sensing";
	       case 3:
	         return "LineCoordination";
	       case 4:
	         return "RegionalCoordination";
	       case 5:
	         return "AdaptiveControl";
	       case 6:
	         return "Close";
	       case 7:
	         return "YellowFlash";
	       case 8:
	         return "LineCoordinationInduction";
	       }
	 
	       return "Timing";
	}
//	public ownSpecialHoursEntry jsonObj2Entry(JSONObject param) throws Exception {
//	}
//	protected void entry2params(ownSpecialHoursEntry entry) {
//	}
}
