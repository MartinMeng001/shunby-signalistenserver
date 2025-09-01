package com.smp2.annuniatorService.toolsZX._5U;

import com.alibaba.fastjson.JSONObject;

import communicate.ownCommand.ownCommandBase;
import communicate.ownCommand.ownSerialNumberEntry;

import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_5U_039_SerialNumber_get extends RequestCmdOperationObject {
	public CMD_5U_039_SerialNumber_get() {
		super("GetSerialNumber", (byte) ownCommandBase.ownCommandType.InquireSucceedAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.SerialNumber.getIndex());
	}

	public ownSerialNumberEntry Parse_get(JSONObject param) throws Exception {
		byte[] deviceResultBuffer = new byte[] { 4, OperationObject, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 };
		ownSerialNumberEntry ret = new ownSerialNumberEntry(deviceResultBuffer);
		if (param != null && param.getJSONArray("Bytes") != null) {
			byte[] tmp = GetResultData(param.getJSONArray("Bytes"));
			ret = new ownSerialNumberEntry(tmp);
			if (ret.getSucceed()) {
//				ret.masterControlBoradNO = ((tmp[2] & 0xFF) + "-" + (tmp[3] & 0xFF) + "-" + (tmp[4] & 0xFF) + "-"
//						+ (tmp[5] & 0xFF) + "-" + (tmp[6] & 0xFF) + "-" + (tmp[7] & 0xFF) + "-" + (tmp[8] & 0xFF) + "-"
//						+ (tmp[9] & 0xFF));
				ret.setMasterControlBoardNO((byte)(tmp[2] & 0xFF),(byte)(tmp[3] & 0xFF),(byte)(tmp[4] & 0xFF),(byte)(tmp[5] & 0xFF),
						(byte)(tmp[6] & 0xFF),(byte)(tmp[7] & 0xFF),(byte)(tmp[8] & 0xFF),(byte)(tmp[9] & 0xFF));
//				ret.outputBoradNO1 = ((tmp[10] & 0xFF) + "-" + (tmp[11] & 0xFF) + "-" + (tmp[12] & 0xFF) + "-"
//						+ (tmp[13] & 0xFF) + "-" + (tmp[14] & 0xFF) + "-" + (tmp[15] & 0xFF));
				ret.setOutputBoardNO1((byte)(tmp[10] & 0xFF),(byte)(tmp[11] & 0xFF),(byte)(tmp[12] & 0xFF),(byte)(tmp[13] & 0xFF),(byte)(tmp[14] & 0xFF),(byte)(tmp[15] & 0xFF));
//				ret.outputBoradNO2 = ((tmp[16] & 0xFF) + "-" + (tmp[17] & 0xFF) + "-" + (tmp[18] & 0xFF) + "-"
//						+ (tmp[19] & 0xFF) + "-" + (tmp[20] & 0xFF) + "-" + (tmp[21] & 0xFF));
				ret.setOutputBoardNO2((byte)(tmp[16] & 0xFF),(byte)(tmp[17] & 0xFF),(byte)(tmp[18] & 0xFF),(byte)(tmp[19] & 0xFF),(byte)(tmp[20] & 0xFF),(byte)(tmp[21] & 0xFF));
//				ret.outputBoradNO3 = ((tmp[22] & 0xFF) + "-" + (tmp[23] & 0xFF) + "-" + (tmp[24] & 0xFF) + "-"
//						+ (tmp[25] & 0xFF) + "-" + (tmp[26] & 0xFF) + "-" + (tmp[27] & 0xFF));
				ret.setOutputBoardNO3((byte)(tmp[22] & 0xFF),(byte)(tmp[23] & 0xFF),(byte)(tmp[24] & 0xFF),(byte)(tmp[25] & 0xFF),(byte)(tmp[26] & 0xFF),(byte)(tmp[27] & 0xFF));
//				ret.outputBoradNO4 = ((tmp[28] & 0xFF) + "-" + (tmp[29] & 0xFF) + "-" + (tmp[30] & 0xFF) + "-"
//						+ (tmp[31] & 0xFF) + "-" + (tmp[32] & 0xFF) + "-" + (tmp[33] & 0xFF));
				ret.setOutputBoardNO4((byte)(tmp[28] & 0xFF),(byte)(tmp[29] & 0xFF),(byte)(tmp[30] & 0xFF),(byte)(tmp[31] & 0xFF),(byte)(tmp[32] & 0xFF),(byte)(tmp[33] & 0xFF));
//				ret.faultDetectionNO = ((tmp[34] & 0xFF) + "-" + (tmp[35] & 0xFF) + "-" + (tmp[36] & 0xFF) + "-"
//						+ (tmp[37] & 0xFF) + "-" + (tmp[38] & 0xFF) + "-" + (tmp[39] & 0xFF));
				ret.setFaultDetectionBoard((byte)(tmp[34] & 0xFF),(byte)(tmp[35] & 0xFF),(byte)(tmp[36] & 0xFF),(byte)(tmp[37] & 0xFF),(byte)(tmp[38] & 0xFF),(byte)(tmp[39] & 0xFF));
//				ret.collectionBoardNO = ((tmp[40] & 0xFF) + "-" + (tmp[41] & 0xFF) + "-" + (tmp[42] & 0xFF) + "-"
//						+ (tmp[43] & 0xFF) + "-" + (tmp[44] & 0xFF) + "-" + (tmp[45] & 0xFF));
				ret.setCollectionBoard((byte)(tmp[40] & 0xFF),(byte)(tmp[41] & 0xFF),(byte)(tmp[42] & 0xFF),(byte)(tmp[43] & 0xFF),(byte)(tmp[44] & 0xFF),(byte)(tmp[45] & 0xFF));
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
		ownSerialNumberEntry rtn = (ownSerialNumberEntry) wsClient.getCmdAnswer_5U(this, signalIP, 1, CMD5U_SingletonSetting.getTimeoutMs());
		if(rtn==null) return null;
		JSONObject rtnmap = this.entry2JsonObj(rtn);
		return rtnmap;
	}

	public JSONObject entry2JsonObj(ownSerialNumberEntry rtn) throws Exception {
		JSONObject rtnmap = new JSONObject();

		if (rtn.getSucceed()) {
			rtnmap.put("masterControlBoradNO", rtn.masterControlBoradNO);
			rtnmap.put("outputBoradNO1", rtn.outputBoradNO1);
			rtnmap.put("outputBoradNO2", rtn.outputBoradNO2);
			rtnmap.put("outputBoradNO3", rtn.outputBoradNO3);
			rtnmap.put("outputBoradNO4", rtn.outputBoradNO4);
			rtnmap.put("faultDetectionNO", rtn.faultDetectionNO);
			rtnmap.put("collectionBoardNO", rtn.collectionBoardNO);

			rtnmap.put("success", "ok");
		} else {
			rtnmap.put("success", "");
		}
		return rtnmap;
	}
}
