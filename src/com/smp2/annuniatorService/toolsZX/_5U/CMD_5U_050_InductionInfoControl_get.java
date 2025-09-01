package com.smp2.annuniatorService.toolsZX._5U;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;

import communicate.ownCommand.ownCommandBase;
import communicate.ownCommand.ownInductionInfoControlEntry;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_5U_050_InductionInfoControl_get extends RequestCmdOperationObject {
	public CMD_5U_050_InductionInfoControl_get(int screenID) {
		super("GetInductionInfoControl", (byte) ownCommandBase.ownCommandType.InquireSucceedAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.InductionInfoControl.getIndex());
		InductionScreenNo = screenID;
	}
	public CMD_5U_050_InductionInfoControl_get() {
		super("GetInductionInfoControl", (byte) ownCommandBase.ownCommandType.InquireSucceedAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.InductionInfoControl.getIndex());
	}

	public int InductionScreenNo;

	public ownInductionInfoControlEntry Parse_get(JSONObject param) throws Exception {
		byte[] deviceResultBuffer = new byte[] { 4, OperationObject, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 };
		ownInductionInfoControlEntry ret = new ownInductionInfoControlEntry(deviceResultBuffer);
		if (param != null && param.getJSONArray("Bytes") != null) {
			byte[] tmp = GetResultData(param.getJSONArray("Bytes"));
			ret = new ownInductionInfoControlEntry(tmp);
			if (ret.getSucceed()) {
				ret.InductionInfoNO = (int) tmp[2] & 0xFF;
				ret.tguidanceTemplateNO = (int) tmp[3] & 0xFF;
			}
			return ret;
		}
		return ret;
	}

	protected JSONObject readAll(JSONObject param, String signalIP, WebSocketClientStart wsClient)throws Exception {
		if (wsClient == null) return null;
		if (param == null) return null;
		int tguidanceScreenNO = param.getIntValue("screenid");
		CMD_5U_001_SignalBaseInformation_get tgsCountrtn = new CMD_5U_001_SignalBaseInformation_get();
		JSONObject faultjson = tgsCountrtn.setData(null, signalIP, wsClient);
		JSONObject rtnmap_total = new JSONObject();
		if("ok".equals(faultjson.getString("success"))) {
			int count = faultjson.getIntValue("configuredTGScreenCount");
			JSONArray array = new JSONArray();
			for(int i=0;i<count;i++) {
				if(tguidanceScreenNO == 0) {
					InductionScreenNo = i+1;
					ownInductionInfoControlEntry rtn = (ownInductionInfoControlEntry) wsClient.getCmdAnswer_5U(this,signalIP, 1, CMD5U_SingletonSetting.getTimeoutMs());
					if(rtn==null) return null;
					JSONObject rtnmap = this.entry2JsonObj(rtn);
					array.add(rtnmap);
				}else if(tguidanceScreenNO==(i+1)) {
					InductionScreenNo = i+1;
					ownInductionInfoControlEntry rtn = (ownInductionInfoControlEntry) wsClient.getCmdAnswer_5U(this,signalIP, 1, CMD5U_SingletonSetting.getTimeoutMs());
					if(rtn==null) return null;
					JSONObject rtnmap = this.entry2JsonObj(rtn);
					array.add(rtnmap);
				}
			}
			rtnmap_total.put("success", "ok");
			if(tguidanceScreenNO==0)rtnmap_total.put("total", count);			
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
		//InductionScreenNo = param.getIntValue("screenid");

		return rtnmap;
	}

	public JSONObject entry2JsonObj(ownInductionInfoControlEntry rtn) throws Exception {
		JSONObject rtnmap = new JSONObject();

		if (rtn.getSucceed()) {
			rtnmap.put("success", "ok");
			rtnmap.put("InductionInfoNO", rtn.InductionInfoNO);
			rtnmap.put("tguidanceScreenNO", InductionScreenNo + 1);
			rtnmap.put("tguidanceTemplateNO", rtn.tguidanceTemplateNO);

		} else {
			rtnmap.put("success", "");
		}
		return rtnmap;
	}
}
