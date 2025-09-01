package com.smp2.annuniatorService.toolsZX._5U;

import com.alibaba.fastjson.JSONObject;

import communicate.ownCommand.ownCommandBase;
import communicate.ownCommand.ownSystemComponentsEntry;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_5U_059_SystemComponents_get extends RequestCmdOperationObject {
	public CMD_5U_059_SystemComponents_get() {
		super("GetSystemComponents", (byte) ownCommandBase.ownCommandType.InquireSucceedAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.SystemComponents.getIndex());
	}

	public JSONObject Parse_get1(JSONObject param) throws Exception {
		ownSystemComponentsEntry rtn = Parse_get(param);
		if (rtn.getSucceed()) {
			param.put("success", "ok");
		}else {
			param.put("success", "");
		}
		return param;
	}
	public ownSystemComponentsEntry Parse_get(JSONObject param) throws Exception {
		System.out.println("ownSystemComponentsEntry = "+param.toJSONString());
		byte[] deviceResultBuffer = new byte[] { 4, OperationObject, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 };
		ownSystemComponentsEntry ret = new ownSystemComponentsEntry(deviceResultBuffer);
		if (param != null && param.getJSONArray("Bytes") != null) {
			byte[] tmp = GetResultData(param.getJSONArray("Bytes"));
			ret = new ownSystemComponentsEntry(tmp);
			if (ret.getSucceed()) {
				for (int i = 0; i < ret.DriverBoards.length; i++) {
					ret.DriverBoards[i] = BitValue(((int) tmp[2] & 0xFF), i);
				}

				for (int i = 0; i < ret.GeomagnetismDetectionBoards.length; i++) {
					ret.GeomagnetismDetectionBoards[i] = BitValue(((int) tmp[3] & 0xFF), i);
				}

				for (int i = 0; i < ret.CoilDetectionBoards.length; i++) {
					ret.CoilDetectionBoards[i] = BitValue(((int) tmp[4] & 0xFF), i);
				}

				for (int i = 0; i < ret.VideoDetectionBoards.length; i++) {
					ret.VideoDetectionBoards[i] = BitValue(((int) tmp[5] & 0xFF), i);
				}

				for (int i = 0; i < ret.ExpandedOutputBoards.length; i++) {
					ret.ExpandedOutputBoards[i] = BitValue(((int) tmp[6] & 0xFF), i);
				}

				ret.FaultDetectionBoardCount = ((int) tmp[7] & 0xFF);
				ret.AcquisitionInterfaceBoardCount = ((int) tmp[8] & 0xFF);
			}

			return ret;
		}
		return ret;
	}
	
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception {
		if (wsClient == null)
			return null;
//		if (param == null)
//			return null;
//		int sigid = param.getIntValue("SIGID");
		ownSystemComponentsEntry rtn = (ownSystemComponentsEntry) wsClient.getCmdAnswer_5U(this,
				signalIP, 1, 5000);
		if(rtn==null) return null;
		JSONObject rtnmap = wsClient.getCmdAnswer1_5U(this, signalIP, 1, CMD5U_SingletonSetting.getTimeoutMs());
		//JSONObject rtnmap = this.entry2JsonObj(rtn);
		return rtnmap;
	}

	public JSONObject entry2JsonObj(ownSystemComponentsEntry rtn) throws Exception {
		JSONObject rtnmap = new JSONObject();

		if (rtn.getSucceed()) {
			try {
				rtnmap.put("success", "ok");
			} catch (Exception e) {
				rtnmap.put("success", "");
			}
		} else {
			rtnmap.put("success", "");
		}
		return rtnmap;
	}
}
