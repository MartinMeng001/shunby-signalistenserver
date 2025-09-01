package com.smp2.annuniatorService.toolsZX._5U;

import com.alibaba.fastjson.JSONObject;

import communicate.ownCommand.ownAdjacentOverflowControlAnswer;
import communicate.ownCommand.ownAdjacentOverflowControlEntry;
import communicate.ownCommand.ownCommandAnswerBase;
import communicate.ownCommand.ownCommandBase;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_5U_036_AdjacentOverflowControl_set extends RequestCmdOperationObject {
	public CMD_5U_036_AdjacentOverflowControl_set(ownAdjacentOverflowControlEntry entry) {
		super("SetAdjacentOverflowControl", (byte) ownCommandBase.ownCommandType.SetUpAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.AdjacentOverflowControl.getIndex());
		StopAdjacentOverflowControl = entry.StopAdjacentOverflowControl ? 1 : 0;
		Congestion.North = entry.Congestion.getNorth() ? 1 : 0;
		Congestion.East = entry.Congestion.getEast() ? 1 : 0;
		Congestion.South = entry.Congestion.getSouth() ? 1 : 0;
		Congestion.West = entry.Congestion.getWest() ? 1 : 0;
	}

	public int StopAdjacentOverflowControl;// 0：不结束，表示继续相邻满溢控制；1：结束相邻满溢控制
	public Congestion_5U Congestion = new Congestion_5U();

	public class Congestion_5U {
		public Congestion_5U() {// 均为0时，信号机自动退出相邻满溢控制
			North = 0;
			East = 0;
			South = 0;
			West = 0;
		}

		public int North;// 1为拥堵，0为不拥堵
		public int East;// 1为拥堵，0为不拥堵
		public int South;// 1为拥堵，0为不拥堵
		public int West;// 1为拥堵，0为不拥堵
	}

	public ownCommandAnswerBase Parse_set(JSONObject param) throws Exception {
		// byte [] deviceResultBuffer = new byte[]{CommandType, OperationObject, 0, 0,
		// 0,0,0,0,0,0,0,0,0,0,0};
		int len = param.getJSONArray("Bytes").size();
		byte[] deviceResultBuffer = new byte[len];
		for (int i = 0; i < len; i++)
			deviceResultBuffer[i] = param.getJSONArray("Bytes").getByte(i);
		return new ownAdjacentOverflowControlAnswer(deviceResultBuffer);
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
	public CMD_5U_036_AdjacentOverflowControl_set() {
		super("SetAdjacentOverflowControl", (byte) ownCommandBase.ownCommandType.SetUpAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.AdjacentOverflowControl.getIndex());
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
		StopAdjacentOverflowControl = param.getIntValue("stopFullControl");//entry.StopAdjacentOverflowControl ? 1 : 0;
		Congestion.North = param.getIntValue("isNorthFull");//entry.Congestion.getNorth() ? 1 : 0;
		Congestion.East = param.getIntValue("isEastFull");//entry.Congestion.getEast() ? 1 : 0;
		Congestion.South = param.getIntValue("isSouthFull");//entry.Congestion.getSouth() ? 1 : 0;
		Congestion.West = param.getIntValue("isWestFull");//entry.Congestion.getWest() ? 1 : 0;
	}
}
