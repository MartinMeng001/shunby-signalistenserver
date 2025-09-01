package com.smp2.annuniatorService.toolsZX._5U;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import com.alibaba.fastjson.JSONObject;

import communicate.ownCommand.ownCommandBase;
import communicate.ownCommand.ownCommunicationPortSettingsEntry;

import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_5U_058_CommunicationPortSettings_get extends RequestCmdOperationObject {
	public CMD_5U_058_CommunicationPortSettings_get() {
		super("GetCommunicationPortSettings", (byte) ownCommandBase.ownCommandType.InquireSucceedAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.CommunicationPortSettings.getIndex());
	}

	public ownCommunicationPortSettingsEntry Parse_get(JSONObject param) throws Exception {
		byte[] deviceResultBuffer = new byte[] { 4, OperationObject, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 };
		ownCommunicationPortSettingsEntry ret = new ownCommunicationPortSettingsEntry(deviceResultBuffer);
		if (param != null && param.getJSONArray("Bytes") != null) {
			byte[] tmp = GetResultData(param.getJSONArray("Bytes"));
			ret = new ownCommunicationPortSettingsEntry(tmp);
			if (ret.getSucceed()) {
				int idx = 2;
				for (int i = 0; i < 6; i++) {
					ownCommunicationPortSettingsEntry.ownSerialPortSettings sp = ret.NewSerialPortSettings(i);
					if (sp == null) {
						break;
					}
					int baudrate = 0;
					baudrate |= (tmp[idx] & 0xFF);
					baudrate |= (tmp[idx + 1] & 0xFF) << 8;
					baudrate |= (tmp[idx + 2] & 0xFF) << 16;
					sp.BaudRate = baudrate; // (tmp[idx] & 0xFF);
					sp.DataBits = (tmp[(idx + 3)] & 0xFF);
					sp.ParityBits = (tmp[(idx + 4)] & 0xFF);
					sp.StopBits = (tmp[(idx + 5)] & 0xFF);

					idx += 6;
				}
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
		ownCommunicationPortSettingsEntry rtn = (ownCommunicationPortSettingsEntry) wsClient.getCmdAnswer_5U(this,
				signalIP, 1, CMD5U_SingletonSetting.getTimeoutMs());
		if(rtn==null) return null;
		JSONObject rtnmap = this.entry2JsonObj(rtn);
		return rtnmap;
	}

	public JSONObject entry2JsonObj(ownCommunicationPortSettingsEntry rtn) throws Exception {
		JSONObject rtnmap = new JSONObject();

		if (rtn.getSucceed()) {
			try {
				ArrayList<Map<String, Object>> al = new ArrayList<>();

				for (int i = 0; i < rtn.SerialPortsSettings.length; i++) {
					if (rtn.SerialPortsSettings[i] != null) {
						Map<String, Object> itemMap = new HashMap<>();
						itemMap.put("baudrate", rtn.SerialPortsSettings[i].BaudRate);
						itemMap.put("databit", rtn.SerialPortsSettings[i].DataBits);
						itemMap.put("stopbit", rtn.SerialPortsSettings[i].StopBits);
						itemMap.put("paritybit", rtn.SerialPortsSettings[i].ParityBits);
						al.add(itemMap);
					} else {
						Map<String, Object> itemMap = new HashMap<>();
						itemMap.put("baudrate", 0);
						itemMap.put("databit", 8);
						itemMap.put("stopbit", 1);
						itemMap.put("paritybit", 0);
						al.add(itemMap);
					}
				}
				rtnmap.put("rows", al);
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
