package com.smp2.annuniatorService.toolsZX._4U;

import com.alibaba.fastjson.JSONObject;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

import communicate.sbCommand.sbCommandBase.sbOperationObject;
import communicate.sbCommand.sbGetGreenConflictParametersEntry;
import communicate.sbCommand.sbStandardAnswer;

public class CMD_4U_E2_GetGreenConflict extends RequestCmdOperationObject {
	public CMD_4U_E2_GetGreenConflict() {
		super("GetGreenConflict");
	}
	
	public sbGetGreenConflictParametersEntry Parse_4U(JSONObject param) throws Exception {
		sbGetGreenConflictParametersEntry ret = new sbGetGreenConflictParametersEntry(sbOperationObject.Known, null);
		if (param != null && param.getJSONArray("Bytes") != null) {
			byte[] tmp = GetResultData_4U(param.getJSONArray("Bytes"));
			ret = new sbGetGreenConflictParametersEntry(sbOperationObject.GetGreenConflictParameters, tmp);

			if (ret.getSucceed()) {
//	            ret.ConflicTable.setConflicTable(ret.getDevBuffer()[4] & 0xFF);
//	            ret.SynchronizationStraightDetectionType.setTypeValue(ret.getDevBuffer()[5] & 0xFF);
	        }

			return ret;
		}
		return ret;
	}
	
	public JSONObject Parse_4U1(JSONObject params) throws Exception{
		//sbStandardAnswer ret = Parse_4U(params);
		JSONObject rtnmap = new JSONObject();
		rtnmap.put("success", "ok");
    	rtnmap.put("rd1", params.getInteger("EastWestLeft_NorthSouthLeft")==1);
    	rtnmap.put("rd2", params.getInteger("EastWestLeft_NorthSouthGo")==1);
    	rtnmap.put("rd3", params.getInteger("EastWestGo_NorthSouthLeft")==1);
    	rtnmap.put("rd4", params.getInteger("EastLeft_WestGo")==1);
    	rtnmap.put("rd5", params.getInteger("EastGo_EastLeft")==1);
    	rtnmap.put("rd6", params.getInteger("SouthLeft_NorthGo")==1);
    	rtnmap.put("rd7", params.getInteger("SouthGo_NorthLeft")==1);
    	rtnmap.put("rd8", params.getInteger("NonCarSyncGo")==1);
    	rtnmap.put("rd9", params.getInteger("ReserveSyncGo")==1);
    	rtnmap.put("rd10", params.getInteger("FootSyncGo")==1);	

		return rtnmap;
	}
	public JSONObject entry2JsonObj(sbGetGreenConflictParametersEntry rtn) throws Exception {
		JSONObject rtnmap = new JSONObject();
	    if(rtn.getSucceed()){
	    	rtnmap.put("success", "ok");		    	
	    	rtnmap.put("rd1", rtn.ConflicTable.isEastWestLeftToSouthNorthLeft());
	    	rtnmap.put("rd2", rtn.ConflicTable.isEastWestLeftToSouthNorthStraight());
	    	rtnmap.put("rd3", rtn.ConflicTable.isEastWestStraightToSouthNorthLeft());
	    	rtnmap.put("rd4", rtn.ConflicTable.isEastLeftToWestStraight());
	    	rtnmap.put("rd5", rtn.ConflicTable.isEastStraightToEastLeft());
	    	rtnmap.put("rd6", rtn.ConflicTable.isSouthLeftToNorthStraight());
	    	rtnmap.put("rd7", rtn.ConflicTable.isSouthStraightToNorthLeft());
	    	rtnmap.put("rd8", rtn.SynchronizationStraightDetectionType.isNonmotorVehicle());
	    	rtnmap.put("rd9", rtn.SynchronizationStraightDetectionType.isAlternate());
	    	rtnmap.put("rd10", rtn.SynchronizationStraightDetectionType.isPedestrian());	
	    }else{
	    	rtnmap.put("success", "");
	    }
		return rtnmap;
	}

	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		//if(param==null) return null;
		//ProjectID = param.getIntValue("SchemeNo");
		JSONObject rtnmap = wsClient.getCmdAnswer_4U1(this, signalIP, 0, CMD4U_SingletonSetting.getTimeoutMs());
		return rtnmap;
	}
}
