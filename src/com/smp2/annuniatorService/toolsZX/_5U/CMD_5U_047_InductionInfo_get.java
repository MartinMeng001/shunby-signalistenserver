package com.smp2.annuniatorService.toolsZX._5U;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;

import communicate.ownCommand.ownCommandBase;
import communicate.ownCommand.ownInductionInfoControlEntry;
import communicate.ownCommand.ownInductionInfoEntry;

import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_5U_047_InductionInfo_get extends RequestCmdOperationObject {
	public CMD_5U_047_InductionInfo_get(int inductionInfoNo) {
		super("GetInductionInfo", (byte) ownCommandBase.ownCommandType.InquireSucceedAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.InductionInfo.getIndex());
		InductionInfoNo = inductionInfoNo;
	}
	public CMD_5U_047_InductionInfo_get() {
		super("GetInductionInfo", (byte) ownCommandBase.ownCommandType.InquireSucceedAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.InductionInfo.getIndex());
	}
	public int InductionInfoNo;

	public ownInductionInfoEntry Parse_get(JSONObject param) throws Exception {
		byte[] deviceResultBuffer = new byte[] { 4, OperationObject, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 };
		ownInductionInfoEntry ret = new ownInductionInfoEntry(deviceResultBuffer);
		if (param != null && param.getJSONArray("Bytes") != null) {
			byte[] tmp = GetResultData(param.getJSONArray("Bytes"));
			ret = new ownInductionInfoEntry(tmp);
			if (ret.getSucceed()) {
				ret.InductionInfoNo = (tmp[2] & 0xFF);
				ret.InductionInfoLength = (tmp[3] & 0xFF);
				byte[] bInfo = new byte[tmp.length - 4];
				for (int i = 4; i < tmp.length; i++) {
					bInfo[(i - 4)] = tmp[i];
				}
				ret.strInfo = new String(bInfo);
			}
			return ret;
		}
		return ret;
	}

	protected JSONObject readAll(JSONObject param, String signalIP, WebSocketClientStart wsClient)throws Exception {
		if (wsClient == null) return null;
		if (param == null) return null;
		int inductionNo = param.getIntValue("inductionNo");
		CMD_5U_001_SignalBaseInformation_get tgsCountrtn = new CMD_5U_001_SignalBaseInformation_get();
		JSONObject faultjson = tgsCountrtn.setData(null, signalIP, wsClient);
		JSONObject rtnmap_total = new JSONObject();
		if("ok".equals(faultjson.getString("success"))) {
			int count = faultjson.getIntValue("configuredInducedInfoCount");
			JSONArray array = new JSONArray();
			for(int i=0;i<count;i++) {
				if(inductionNo == 0) {
					InductionInfoNo = i+1;
					ownInductionInfoEntry rtn = (ownInductionInfoEntry) wsClient.getCmdAnswer_5U(this,signalIP, 1, CMD5U_SingletonSetting.getTimeoutMs());
					if(rtn==null) return null;
					JSONObject rtnmap = this.entry2JsonObj(rtn);
					array.add(rtnmap);
				}else if(inductionNo==(i+1)) {
					InductionInfoNo = i+1;
					ownInductionInfoEntry rtn = (ownInductionInfoEntry) wsClient.getCmdAnswer_5U(this,signalIP, 1, CMD5U_SingletonSetting.getTimeoutMs());
					if(rtn==null) return null;
					JSONObject rtnmap = this.entry2JsonObj(rtn);
					array.add(rtnmap);
				}
			}
			rtnmap_total.put("success", "ok");
			if(inductionNo==0)rtnmap_total.put("total", count);			
			rtnmap_total.put("rows", array);
		}else {
			rtnmap_total.put("success", "");
		}
		return rtnmap_total;
	}
	
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception {
		if (wsClient == null)
			return null;
		if (param == null)
			return null;
		JSONObject rtnmap = readAll(param, signalIP, wsClient);
//		int sigid = param.getIntValue("SIGID");
//		InductionInfoNo = param.getIntValue("inductionNo");
//		ownInductionInfoEntry rtn = (ownInductionInfoEntry) wsClient.getCmdAnswer_5U(this, signalIP, 1, 5000);
//		JSONObject rtnmap = this.entry2JsonObj(rtn);
		return rtnmap;
	}

	public JSONObject entry2JsonObj(ownInductionInfoEntry rtn) throws Exception {
		JSONObject rtnmap = new JSONObject();

		if (rtn.getSucceed()) {
			rtnmap.put("code", InductionInfoNo);
			rtnmap.put("content", rtn.strInfo);
			rtnmap.put("success", "ok");
		} else {
			rtnmap.put("code", InductionInfoNo);
			rtnmap.put("success", "");
		}
		return rtnmap;
	}
}
