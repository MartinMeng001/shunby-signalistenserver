package com.smp2.annuniatorService.toolsZX._5U;

import java.text.DecimalFormat;

import com.alibaba.fastjson.JSONObject;

import communicate.ownCommand.ownCommandBase;
import communicate.ownCommand.ownTemperatureEntry;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_5U_048_Temperature_get extends RequestCmdOperationObject {
	public CMD_5U_048_Temperature_get() {
		super("GetTemperature", (byte) ownCommandBase.ownCommandType.InquireSucceedAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.Temperature.getIndex());
	}

	public ownTemperatureEntry Parse_get(JSONObject param) throws Exception {
		byte[] deviceResultBuffer = new byte[] { 4, OperationObject, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 };
		ownTemperatureEntry ret = new ownTemperatureEntry(deviceResultBuffer);
		if (param != null && param.getJSONArray("Bytes") != null) {
			byte[] tmp = GetResultData(param.getJSONArray("Bytes"));
			ret = new ownTemperatureEntry(tmp);
			if (ret.getSucceed()) {
				DecimalFormat df = new DecimalFormat("######0.00");

				int value = byteArrayToInt(new byte[] { (byte) (tmp[2] & 0xFF), (byte) (tmp[3] & 0xFF) });
				if (value > 4096) {
					ret.TemperatureValue = -100.0;
				} else {
					if (value > 0x800) {
						value = 4096 - value;
						value *= -1;
					}
					double temp = 2.5 * (((float) value / 10) + 109.3) - 273.15;
					ret.TemperatureValue = Double.parseDouble(df.format(temp));
				}
			}
			return ret;
		}
		return ret;
	}
	public JSONObject Parse_get1(JSONObject param) throws Exception{
		JSONObject rtnmap = new JSONObject();
	    rtnmap.put("temperature", param.getString("TemperatureValue"));
	    rtnmap.put("humidity", param.getString("HumidityValue"));
	    rtnmap.put("outdoorTemperature", param.getString("OutTemperatureValue"));
		rtnmap.put("success", "ok");
		return rtnmap;
	}
	
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception {
		if (wsClient == null)
			return null;
//		if (param == null)
//			return null;
//		int sigid = param.getIntValue("SIGID");
		//ownTemperatureEntry rtn = (ownTemperatureEntry) wsClient.getCmdAnswer1_5U(this, signalIP, 1, 5000);
		//JSONObject rtnmap = this.entry2JsonObj(rtn);
		JSONObject rtnmap = wsClient.getCmdAnswer1_5U(this, signalIP, 1, CMD5U_SingletonSetting.getTimeoutMs());
		return rtnmap;
	}

	public JSONObject entry2JsonObj(ownTemperatureEntry rtn) throws Exception {
		JSONObject rtnmap = new JSONObject();

		if (rtn.getSucceed()) {
		       rtnmap.put("temperature", rtn.TemperatureValue);
		       rtnmap.put("humidity", rtn.HumidityValue);
		       rtnmap.put("outdoorTemperature", rtn.OutTemperatureValue);
			rtnmap.put("success", "ok");
		} else {
			rtnmap.put("success", "");
		}
		return rtnmap;
	}
}
