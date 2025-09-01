package com.smp2.annuniatorService.toolsZX._5U;

import java.util.Iterator;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;

import communicate.ownCommand.ownBusPriorityControlAnswer;
import communicate.ownCommand.ownBusPriorityControlEntry;
import communicate.ownCommand.ownCommandAnswerBase;
import communicate.ownCommand.ownCommandBase;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_5U_038_BusPriorityControl_set extends RequestCmdOperationObject {
	public CMD_5U_038_BusPriorityControl_set(ownBusPriorityControlEntry entry)
    {
    	super("SetBusPriorityControl",(byte)ownCommandBase.ownCommandType.SetUpAnswer.getIndex(),
    			(byte)ownCommandBase.ownOperationObject.BusPriorityControl.getIndex());
    	
		if (entry.BusLines.size() <= 0) {
			operationName = "_INVALID_";
		} else {
			BusLineID = entry.BusLines.elementAt(0).BusLineID;
			Priority = entry.BusLines.elementAt(0).Priority;
			Enabled = entry.BusLines.elementAt(0).Enabled ? 1 : 0;
			UpstreamDirection = entry.BusLines.elementAt(0).UpstreamDirection.getIndex();
			DownsttreamDirection = entry.BusLines.elementAt(0).DownsttreamDirection.getIndex();
			Step = entry.BusLines.elementAt(0).Step;
			Frequency = entry.BusLines.elementAt(0).Frequency;
			Speed = entry.BusLines.elementAt(0).Speed;
			SwitchingDistance = entry.BusLines.elementAt(0).SwitchingDistance;
			UpDistanceFromUpSite = entry.BusLines.elementAt(0).UpDistanceFromUpSite;
			DownDistanceFromUpSite = entry.BusLines.elementAt(0).DownDistanceFromUpSite;
			ReturnPhaseMinGreenTime = entry.BusLines.elementAt(0).ReturnPhaseMinGreenTime;
			DeductionSamePassageWithPriorityPassage = entry.BusLines
					.elementAt(0).DeductionSamePassageWithPriorityPassage ? 1 : 0;
			PhasePriority = entry.BusLines.elementAt(0).tyPhase == 1 ? 1 : 0;
			byte bb = (byte) entry.BusLines.elementAt(0).zyPhase;
			zyPhaseEnabled = (bb >> 7) & 0x01;
			zyPhase = bb & 0x7F;
			bb = (byte) entry.BusLines.elementAt(0).crPhase;
			crPhaseEnabled = (bb >> 7) & 0x01;
			crPhase = bb & 0x7F;
			bb = (byte) entry.BusLines.elementAt(0).zdPhase;
			zdPhaseEnabled = (bb >> 7) & 0x01;
			zdPhase = bb & 0x7F;
		}
    }
	
	 public int BusLineID;
     public int Priority;
     public int Enabled;
     public int UpstreamDirection;//0"该公交线路上行不经过该路口", 1"北直行", 2"北左转", 3"北右转", 4"北调头", 5"东直行", 6"东左转", 7"东右转", 8"东调头", 9"南直行", 10"南左转", 11"南右转", 12"南调头", 13"西直行", 14"西左转", 15"西右转", 16"西调头"
     public int DownsttreamDirection;
     public int Step;
     public int Frequency;
     public int Speed;
     public int SwitchingDistance;
     public int UpDistanceFromUpSite;
     public int DownDistanceFromUpSite;
     public int ReturnPhaseMinGreenTime;
     public int DeductionSamePassageWithPriorityPassage;//1：是，0：否
     public int PhasePriority;//0:跳跃  1:递进
     public int zyPhaseEnabled;
     public int zyPhase;
     public int crPhaseEnabled;
     public int crPhase;
     public int zdPhaseEnabled;
     public int zdPhase;

    public ownCommandAnswerBase Parse_set(JSONObject param)  throws Exception
	{
    	//byte [] deviceResultBuffer = new byte[]{CommandType, OperationObject, 0, 0, 0,0,0,0,0,0,0,0,0,0,0};
    	int len = param.getJSONArray("Bytes").size();
    	byte [] deviceResultBuffer = new byte[len];
		for (int i = 0; i < len; i++)
			deviceResultBuffer[i] = param.getJSONArray("Bytes").getByte(i);
    	return new ownBusPriorityControlAnswer(deviceResultBuffer);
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
	public CMD_5U_038_BusPriorityControl_set() {
    	super("SetBusPriorityControl",(byte)ownCommandBase.ownCommandType.SetUpAnswer.getIndex(),
    			(byte)ownCommandBase.ownOperationObject.BusPriorityControl.getIndex());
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
		JSONArray array = param.getJSONArray("brtPriority");
		if (array.size() <= 0) {
			operationName = "_INVALID_";
			retobj.put("success", "");
		} else {
			JSONArray rows = new JSONArray();
			int index = 0;
			for (Iterator<Object> iter = array.iterator(); iter.hasNext(); ) {
				JSONObject jsonObject = (JSONObject)iter.next();
				System.out.println("CMD_5U_038_BusPriorityControl_set - "+jsonObject.toJSONString());
				BusLineID = jsonObject.getIntValue("BusLineID");//entry.BusLines.elementAt(0).;
				Priority = jsonObject.getIntValue("Priority");//entry.BusLines.elementAt(0).;
				Enabled = jsonObject.getIntValue("Enabled");//entry.BusLines.elementAt(0).Enabled ? 1 : 0;
				UpstreamDirection = jsonObject.getIntValue("UpstreamDirection");
				DownsttreamDirection = jsonObject.getIntValue("DownsttreamDirection");
				Step = jsonObject.getIntValue("Step");
				Frequency = jsonObject.getIntValue("Frequency");
				Speed = jsonObject.getIntValue("Speed");
				SwitchingDistance = jsonObject.getIntValue("SwitchingDistance");
				UpDistanceFromUpSite = jsonObject.getIntValue("UpDistanceFromUpSite");
				DownDistanceFromUpSite = jsonObject.getIntValue("DownDistanceFromUpSite");
				ReturnPhaseMinGreenTime = jsonObject.getIntValue("ReturnPhaseMinGreenTime");
				DeductionSamePassageWithPriorityPassage = jsonObject.getIntValue("DeductionSamePassageWithPriorityPassage");
				PhasePriority = jsonObject.getIntValue("tyPhase");
				byte bb = (byte) jsonObject.getIntValue("zyPhase");
				zyPhaseEnabled = (bb >> 7) & 0x01;
				zyPhase = bb & 0x7F;
				bb = (byte) jsonObject.getIntValue("crPhase");
				crPhaseEnabled = (bb >> 7) & 0x01;
				crPhase = bb & 0x7F;
				bb = (byte) jsonObject.getIntValue("zdPhase");
				zdPhaseEnabled = (bb >> 7) & 0x01;
				zdPhase = bb & 0x7F;
				JSONObject rtnmap = wsClient.setCmdAnswer1_5U(this, signalIP, 1, CMD5U_SingletonSetting.getTimeoutMs());
				if("ok".equals(rtnmap.getString("success")))
					rows.add(index);
				index++;
			}
			retobj.put("resultrows", rows);
			retobj.put("success", "ok");
		}
		return retobj;
	}
}
