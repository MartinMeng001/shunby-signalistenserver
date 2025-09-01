package com.smp2.annuniatorService.toolsZX._5U;

import java.util.Vector;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;

import communicate.ownCommand.ownCommandAnswerBase;
import communicate.ownCommand.ownCommandBase;
import communicate.ownCommand.ownTrafficSignsAnswer;
import communicate.ownCommand.ownTrafficSignsEntry;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;
import com.smp2.annuniatorService.toolsZX._5U.CMD_5U_031_TrafficSignsDayplan_set.TrafficSignsDayplan_5U;

public class CMD_5U_032_TrafficSigns_set extends RequestCmdOperationObject {
	public CMD_5U_032_TrafficSigns_set(ownTrafficSignsEntry entry) {
		super("SetTrafficSigns", (byte) ownCommandBase.ownCommandType.SetUpAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.TrafficSigns.getIndex());

		for (int p = 0; p < entry.PhaseCount(); p++) {
			ownTrafficSignsEntry.ownTrafficSigns item = (ownTrafficSignsEntry.ownTrafficSigns) entry.TrafficSigns
					.elementAt(p);

			TrafficSigns_5U ts = new TrafficSigns_5U();
			ts.SignNo = item.Number;
			ts.Type = item.Type;
			ts.Enabled = item.Enabled ? 1 : 0;
			ts.IOGroupNumber = item.IOGroupNumber;
			ts.IONumber = item.IONumber;
			ts.DayplanNo = item.DayplanNo;

			TrafficSigns.add(ts);
		}
	}

	public Vector<TrafficSigns_5U> TrafficSigns = new Vector<TrafficSigns_5U>();
	
	public ownCommandAnswerBase Parse_set(JSONObject param)  throws Exception
	{
    	//byte [] deviceResultBuffer = new byte[]{CommandType, OperationObject, 0, 0, 0,0,0,0,0,0,0,0,0,0,0};
    	int len = param.getJSONArray("Bytes").size();
    	byte [] deviceResultBuffer = new byte[len];
		for (int i = 0; i < len; i++)
			deviceResultBuffer[i] = param.getJSONArray("Bytes").getByte(i);
    	return new ownTrafficSignsAnswer(deviceResultBuffer);
	}

	public class TrafficSigns_5U {
		public int SignNo;// 交通标志的序号 0~255，0表示新增
		public int Type;// 交通标志1的类型 1：VMS设备，2：非VMS设备
		public int Enabled;
		public int IOGroupNumber;// 交通标志的IO组号 1-8
		public int IONumber;// 交通标志1的IO序号 1-8
		public int DayplanNo;// 交通标志采用的日计划号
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
	public CMD_5U_032_TrafficSigns_set() {
		super("SetTrafficSigns", (byte) ownCommandBase.ownCommandType.SetUpAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.TrafficSigns.getIndex());
	}
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		if(param==null) return null;
		removeAllItem(param, signalIP, wsClient);
		jsonobj2params(param, signalIP, wsClient);
		JSONObject rtnmap = wsClient.setCmdAnswer1_5U(this, signalIP, 1, CMD5U_SingletonSetting.getTimeoutMs());
		//JSONObject rtnmap = this.entry2JsonObj(rtn);
		return rtnmap;
	}
	protected void jsonobj2params(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		operationName = "AddTrafficSigns";
		JSONArray array = param.getJSONArray("rows");
		for (int p = 0; p < array.size(); p++) {
			JSONObject item = array.getJSONObject(p);
			//setTrafficFlagDayplan(item, signalIP, wsClient);
			TrafficSigns_5U ts = new TrafficSigns_5U();
			ts.SignNo = 0;//item.getIntValue("Number");
			ts.Type = item.getIntValue("Type");
			ts.Enabled = item.getIntValue("Enabled");
			ts.IOGroupNumber = item.getIntValue("IOGroupNumber");
			ts.IONumber = item.getIntValue("IONumber");
			ts.DayplanNo = item.getIntValue("DayplanNo");

			TrafficSigns.add(ts);
		}
	}
	protected void removeAllItem(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if (wsClient == null) return;
		if (param == null) return;
		CMD_5U_001_SignalBaseInformation_get tgsCountrtn = new CMD_5U_001_SignalBaseInformation_get();
		JSONObject faultjson = tgsCountrtn.setData(null, signalIP, wsClient);
		//JSONObject rtnmap_total = new JSONObject();
		if("ok".equals(faultjson.getString("success"))) {
			int count = faultjson.getIntValue("configuredMaxTrafficSignsNumber");
			for(int i=count;i>0;i--) {
				try {
					CMD_5U_032_TrafficSigns_del trafficSignDel = new CMD_5U_032_TrafficSigns_del(i);
					trafficSignDel.setDataWithoutSetting(signalIP, wsClient);
				}catch(Exception e) {
					System.out.println("CMD_5U_001_SignalBaseInformation_get i="+i);
					break;
				}
			}
		}
	}
	protected void setTrafficFlagDayplan(JSONObject params, String signalIP, WebSocketClientStart wsClient) throws Exception {
		CMD_5U_031_TrafficSignsDayplan_set item = new CMD_5U_031_TrafficSignsDayplan_set();
		item.setData(params, signalIP, wsClient);
	}
}
