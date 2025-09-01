package com.smp2.annuniatorService.toolsZX._5U;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

import communicate.ownCommand.ownCommandBase;
import communicate.ownCommand.ownSignalOnlineStatusEntry;

public class CMD_5U_002_SignalOnlineStatus_get extends RequestCmdOperationObject {
	public CMD_5U_002_SignalOnlineStatus_get() {
		super("GetSignalOnlineStatus", (byte) ownCommandBase.ownCommandType.InquireSucceedAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.SignalOnlineStatus.getIndex());
	}
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		ownSignalOnlineStatusEntry rtn = (ownSignalOnlineStatusEntry)wsClient.getCmdAnswer_5U(this, signalIP, 1, CMD5U_SingletonSetting.getTimeoutMs());
		if(rtn==null) return null;
		JSONObject rtnmap = this.entry2JsonObj(rtn);
		return rtnmap;
	}
	public JSONObject entry2JsonObj(ownSignalOnlineStatusEntry rtn) throws Exception {
		Map<String, Object> m = new HashMap<String, Object>();
		if (rtn.getSucceed()) {
			String rtnstr = "";
			if ((rtn.Communicate) && (rtn.Detector) && (rtn.PowerSupply) && (rtn.PowerSupply) && (rtn.Signal)
					&& (rtn.ConfigurationFileErrors))
				rtnstr = "0";
			else {
				rtnstr = "2";
			}
			m.put("status", rtnstr);
			m.put("statusCommunicate", rtn.Communicate ? "" : "通信故障");
			m.put("statusDetector", rtn.Detector ? "" : "检测器故障");
			m.put("statusPowerSupply", rtn.PowerSupply ? "" : "电源故障");
			m.put("statusSignal", rtn.Signal ? "" : "信号故障");
			m.put("statusConfigurationFileErrors", rtn.ConfigurationFileErrors ? "" : "配置文件错误");

			m.put("statusCommV", rtn.Communicate ? "1" : "0");
			m.put("statusDetectorV", rtn.Detector ? "1" : "0");
			m.put("statusPowerSupplyV", rtn.PowerSupply ? "1" : "0");
			m.put("statusSignalV", rtn.Signal ? "1" : "0");
			m.put("statusConfigurationFileErrorsV", rtn.ConfigurationFileErrors ? "1" : "0");
			m.put("success", "ok");
		} else {
			m.put("status", "3");
			m.put("success", "");
		}
		return JSONObject.parseObject(JSON.toJSONString(m));
	}

	public ownSignalOnlineStatusEntry Parse_get(JSONObject param) throws Exception {
		byte[] deviceResultBuffer = new byte[] { 4, OperationObject, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 };
		ownSignalOnlineStatusEntry ret = new ownSignalOnlineStatusEntry(deviceResultBuffer);
		if (param != null && param.getJSONArray("Bytes") != null) {
			byte[] tmp = GetResultData(param.getJSONArray("Bytes"));
			ret = new ownSignalOnlineStatusEntry(tmp);
			if (ret.getSucceed()) {
				int v = tmp[2] & 0xFF;
				ret.Communicate = ((v & Math.round(Math.pow(2.0D, 0.0D))) != Math.round(Math.pow(2.0D, 0.0D)));
				ret.Signal = ((v & Math.round(Math.pow(2.0D, 1.0D))) != Math.round(Math.pow(2.0D, 1.0D)));
				ret.PowerSupply = ((v & Math.round(Math.pow(2.0D, 2.0D))) != Math.round(Math.pow(2.0D, 2.0D)));
				ret.Detector = ((v & Math.round(Math.pow(2.0D, 3.0D))) != Math.round(Math.pow(2.0D, 3.0D)));
				ret.ConfigurationFileErrors = ((v & Math.round(Math.pow(2.0D, 4.0D))) != Math
						.round(Math.pow(2.0D, 4.0D)));
			}
			return ret;
		}
		return ret;
	}
}
