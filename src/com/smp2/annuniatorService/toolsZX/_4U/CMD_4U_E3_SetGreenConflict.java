package com.smp2.annuniatorService.toolsZX._4U;

import com.alibaba.fastjson.JSONObject;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

import communicate.sbCommand.sbCommandBase.sbOperationObject;
import communicate.sbCommand.sbGetGreenConflictParametersEntry;
import communicate.sbCommand.sbStandardAnswer;

public class CMD_4U_E3_SetGreenConflict extends RequestCmdOperationObject {
	public CMD_4U_E3_SetGreenConflict(sbGetGreenConflictParametersEntry entry) {
		super("SetGreenConflict");
		BuildCommandJson(entry);
	}

	public int EastWestLeft_NorthSouthLeft;
	public int EastWestLeft_NorthSouthGo;
	public int EastWestGo_NorthSouthLeft;
	public int EastLeft_WestGo;
	public int EastGo_EastLeft;
	public int SouthLeft_NorthGo;
	public int SouthGo_NorthLeft;
	public int NonCarSyncGo;
	public int ReserveSyncGo;
	public int FootSyncGo;

	public void BuildCommandJson(sbGetGreenConflictParametersEntry _Entry) 
	{
		EastWestLeft_NorthSouthLeft = _Entry.ConflicTable.isEastWestLeftToSouthNorthLeft() ? 1 : 0;
		EastWestLeft_NorthSouthGo = _Entry.ConflicTable.isEastWestLeftToSouthNorthStraight() ? 1 : 0;
		EastWestGo_NorthSouthLeft = _Entry.ConflicTable.isEastWestStraightToSouthNorthLeft() ? 1 : 0;
		EastLeft_WestGo = _Entry.ConflicTable.isEastLeftToWestStraight() ? 1 : 0;
		EastGo_EastLeft = _Entry.ConflicTable.isEastStraightToEastLeft() ? 1 : 0;
		SouthLeft_NorthGo = _Entry.ConflicTable.isSouthLeftToNorthStraight() ? 1 : 0;
		SouthGo_NorthLeft = _Entry.ConflicTable.isSouthStraightToNorthLeft() ? 1 : 0;
		NonCarSyncGo = _Entry.SynchronizationStraightDetectionType.isNonmotorVehicle() ? 1 : 0;
		ReserveSyncGo = _Entry.SynchronizationStraightDetectionType.isAlternate() ? 1 : 0;
		FootSyncGo = _Entry.SynchronizationStraightDetectionType.isPedestrian() ? 1 : 0;
	}

	public sbStandardAnswer Parse_4U(JSONObject param) throws Exception {
		sbStandardAnswer ret = new sbStandardAnswer(sbOperationObject.Known, null);
		if (param != null && param.getJSONArray("Bytes") != null) {
			byte[] tmp = GetResultData_4U(param.getJSONArray("Bytes"));
			ret = new sbStandardAnswer(sbOperationObject.SetGreenConflictParameters, tmp);

			return ret;
		}

		return ret;
	}
	
	public CMD_4U_E3_SetGreenConflict() {
		super("SetGreenConflict");
	}
	public JSONObject Parse_4U1(JSONObject params) throws Exception{
		sbStandardAnswer ret = Parse_4U(params);
		JSONObject retobj=new JSONObject();
		if(ret==null) return retobj;
		if(ret.getSucceed()) {
			retobj.put("success", "ok");
		}else {
			retobj.put("success", "");
		}
		return retobj;
	}
	protected void jsonobj2params(JSONObject param) {
		System.out.println("CMD_4U_E3_SetGreenConflict "+param.toJSONString());
		EastWestLeft_NorthSouthLeft = param.getIntValue("rd1");
		EastWestLeft_NorthSouthGo = param.getIntValue("rd2");
		EastWestGo_NorthSouthLeft = param.getIntValue("rd3");
		EastLeft_WestGo = param.getIntValue("rd4");
		EastGo_EastLeft = param.getIntValue("rd5");
		SouthLeft_NorthGo = param.getIntValue("rd6");
		SouthGo_NorthLeft = param.getIntValue("rd7");
		NonCarSyncGo = param.getIntValue("rd8");
		ReserveSyncGo = param.getIntValue("rd9");
		FootSyncGo = param.getIntValue("rd10");
	}
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		if(param==null) return null;
		jsonobj2params(param);
		JSONObject rtnmap = wsClient.getCmdAnswer_4U1(this, signalIP, 0, CMD4U_SingletonSetting.getTimeoutMs());
		//JSONObject rtnmap = this.entry2JsonObj(rtn);
		return rtnmap;
	}
}
