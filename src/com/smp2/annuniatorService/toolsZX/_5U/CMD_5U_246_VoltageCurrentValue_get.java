package com.smp2.annuniatorService.toolsZX._5U;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import com.alibaba.fastjson.JSONObject;

import communicate.ownCommand.OwnVoltageCurrentMonitorEntry;
import communicate.ownCommand.ownCommandBase;

import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_5U_246_VoltageCurrentValue_get extends RequestCmdOperationObject {
	public CMD_5U_246_VoltageCurrentValue_get() {
		super("GetVoltageCurrentValue", (byte) ownCommandBase.ownCommandType.InquireSucceedAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.VoltageCurrentValue.getIndex());
	}

	public OwnVoltageCurrentMonitorEntry Parse_get(JSONObject param) throws Exception {
		byte[] deviceResultBuffer = new byte[] { 4, OperationObject, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 };
		OwnVoltageCurrentMonitorEntry ret = new OwnVoltageCurrentMonitorEntry(deviceResultBuffer);
		if (param != null && param.getJSONArray("Bytes") != null) {
			byte[] tmp = GetResultData(param.getJSONArray("Bytes"));
			ret = new OwnVoltageCurrentMonitorEntry(tmp);
			if (ret.getSucceed()) {
				for (int i = 0; i < 96; i++) {
					ret.voltageArray[i] = (tmp[i + 2] & 0xFF);
					ret.currentArray[i] = (tmp[i + 2 + 96] & 0xFF);
					// ret.LightEnableStatus[i]=tmp[i+2+96*2];
				}
				// System.out.println("ownCommandEntry
				// BuildResult**********InquireSucceedAnswer, length = " + tmp.length);
				ret.voltageAc = (float) (byteArrayToInt(
						new byte[] { (byte) (tmp[206] & 0xFF), (byte) (tmp[207] & 0xFF) }) * 60 * 2.1 * 2.5 / 4096);
				ret.currentAc = (float) (byteArrayToInt(
						new byte[] { (byte) (tmp[208] & 0xFF), (byte) (tmp[209] & 0xFF) }) * 20 * 2.5 / 4096);
				ret.setSuccessful(true);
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
		// int sigid = param.getIntValue("SIGID");
		// String type = param.getString("type");
		OwnVoltageCurrentMonitorEntry rtn = (OwnVoltageCurrentMonitorEntry) wsClient.getCmdAnswer_5U(this, signalIP, 1,
				CMD5U_SingletonSetting.getTimeoutMs());
		if(rtn==null) return null;
		JSONObject rtnmap = this.entry2JsonObj(rtn);
		return rtnmap;
	}

	public JSONObject entry2JsonObj(OwnVoltageCurrentMonitorEntry rtn) throws Exception {
		JSONObject rtnmap = new JSONObject();
		if(rtn==null) return rtnmap;
		if (rtn.getSucceed()) {
			ArrayList<Map<String, Object>> altotal = new ArrayList<>();
			for (int i = 0; i < 4; i++) {
				// System.out.println("ReadVoltageCurrent -------------");
				Map<String, Object> rtnmap1 = new HashMap<>();
				ArrayList<Map<String, Object>> al = new ArrayList<>();

				for (int j = 0; j < 9; j++) // red vol, red cur, red power, yellow vol, yellow cur, yellow power, green
											// vol, green cur, green power
				{
					Map<String, Object> m = new HashMap<>();
					m.put("name", j + 1);
					m.put("chan01", rtn.getParamsStr(i, j, 0));
					m.put("chan02", rtn.getParamsStr(i, j, 1));
					m.put("chan03", rtn.getParamsStr(i, j, 2));
					m.put("chan04", rtn.getParamsStr(i, j, 3));
					m.put("chan05", rtn.getParamsStr(i, j, 4));
					m.put("chan06", rtn.getParamsStr(i, j, 5));
					m.put("chan07", rtn.getParamsStr(i, j, 6));
					m.put("chan08", rtn.getParamsStr(i, j, 7));
					al.add(m);
				}
				rtnmap1.put("total", al.size());
				rtnmap1.put("rows", al);
				altotal.add(rtnmap1);
				// System.out.println("ReadVoltageCurrent =================");
			}
			rtnmap.put("volAC", rtn.getVoltageAc());
			rtnmap.put("curAC", rtn.getCurrentAc());
			rtnmap.put("total", altotal.size());
			rtnmap.put("rows", altotal);
			rtnmap.put("success", "ok");
		} else {
			rtnmap.put("success", "");
		}
		return rtnmap;
	}
}
