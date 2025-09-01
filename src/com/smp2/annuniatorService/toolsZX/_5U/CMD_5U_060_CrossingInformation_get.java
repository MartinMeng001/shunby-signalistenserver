package com.smp2.annuniatorService.toolsZX._5U;

import com.alibaba.fastjson.JSONObject;

import communicate.ownCommand.ownCommandBase;
import communicate.ownCommand.ownCrossingInformationEntry;
import communicate.ownCommand.ownStructuredLatitude;
import communicate.ownCommand.ownStructuredLongitude;
import communicate.ownCommand.ownSystemComponentsEntry;

import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_5U_060_CrossingInformation_get extends RequestCmdOperationObject {
	public CMD_5U_060_CrossingInformation_get() {
		super("GetCrossingInformation", (byte) ownCommandBase.ownCommandType.InquireSucceedAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.CrossingInformation.getIndex());
	}

	public JSONObject Parse_get1(JSONObject param) throws Exception{
		ownCrossingInformationEntry rtn = Parse_get(param);
		if (rtn.getSucceed()) {
			param.put("success", "ok");
		}else {
			param.put("success", "");
		}
		return param;
	}
	public ownCrossingInformationEntry Parse_get(JSONObject param) throws Exception {
		byte[] deviceResultBuffer = new byte[] { 4, OperationObject, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 };
		ownCrossingInformationEntry ret = new ownCrossingInformationEntry(deviceResultBuffer);
		if (param != null && param.getJSONArray("Bytes") != null) {
			byte[] tmp = GetResultData(param.getJSONArray("Bytes"));
			ret = new ownCrossingInformationEntry(tmp);
			if (ret.getSucceed()) {
				byte[] nameb = new byte[40];
				for (int i = 0; i < nameb.length; i++) {
					nameb[i] = tmp[(i + 2)];
				}
				ret.CrossingName = new String(nameb, "utf-16");
				ret.Longitude = new ownStructuredLongitude(new byte[] { tmp[42], tmp[43], tmp[45], tmp[44] });
				ret.Latitude = new ownStructuredLatitude(new byte[] { tmp[46], tmp[47], tmp[49], tmp[48] });
				ret.EastStartAngle = (int) (((int) (tmp[51] & 0xFF) << 8) | (int) (tmp[50] & 0xFF));// Float.parseFloat(Byte.toString(tmp[50])
																									// + "." +
																									// Byte.toString(tmp[51]));
				ret.EastEndAngle = (int) (((int) (tmp[53] & 0xFF) << 8) | (int) (tmp[52] & 0xFF));// Float.parseFloat(Byte.toString(tmp[52])
																									// + "." +
																									// Byte.toString(tmp[53]));
				ret.SouthStartAngle = (int) (((int) (tmp[55] & 0xFF) << 8) | (int) (tmp[54] & 0xFF));// Float.parseFloat(Byte.toString(tmp[54])
																										// + "." +
																										// Byte.toString(tmp[55]));
				ret.SouthEndAngle = (int) (((int) (tmp[57] & 0xFF) << 8) | (int) (tmp[56] & 0xFF));// Float.parseFloat(Byte.toString(tmp[56])
																									// + "." +
																									// Byte.toString(tmp[57]));
				ret.WesternStartAngle = (int) (((int) (tmp[59] & 0xFF) << 8) | (int) (tmp[58] & 0xFF));// Float.parseFloat(Byte.toString(tmp[58])
																										// + "." +
																										// Byte.toString(tmp[59]));
				ret.WesternEndAngle = (int) (((int) (tmp[61] & 0xFF) << 8) | (int) (tmp[60] & 0xFF));// Float.parseFloat(Byte.toString(tmp[60])
																										// + "." +
																										// Byte.toString(tmp[61]));
				ret.NorthStartAngle = (int) (((int) (tmp[63] & 0xFF) << 8) | (int) (tmp[62] & 0xFF));// Float.parseFloat(Byte.toString(tmp[62])
																										// + "." +
																										// Byte.toString(tmp[63]));
				ret.NorthEndAngle = (int) (((int) (tmp[65] & 0xFF) << 8) | (int) (tmp[64] & 0xFF));// Float.parseFloat(Byte.toString(tmp[64])
																									// + "." +
																									// Byte.toString(tmp[65]));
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
		//ownCrossingInformationEntry rtn = (ownCrossingInformationEntry) wsClient.getCmdAnswer_5U(this,
		//		signalIP, 1, 5000);
		JSONObject rtnmap =  wsClient.getCmdAnswer1_5U(this, signalIP, 1, CMD5U_SingletonSetting.getTimeoutMs());
		//JSONObject rtnmap = this.entry2JsonObj(rtn);
		return rtnmap;
	}

	public JSONObject entry2JsonObj(ownCrossingInformationEntry rtn) throws Exception {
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
