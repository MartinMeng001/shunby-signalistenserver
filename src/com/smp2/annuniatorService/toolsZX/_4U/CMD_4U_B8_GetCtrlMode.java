package com.smp2.annuniatorService.toolsZX._4U;

import com.alibaba.fastjson.JSONObject;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

import communicate.sbCommand.sbCommandBase.sbOperationObject;
import communicate.sbCommand.sbSignalControlModeEntry;
import communicate.sbCommand.sbSignalControlModeEntry.ControlMode;

public class CMD_4U_B8_GetCtrlMode extends RequestCmdOperationObject {
	public CMD_4U_B8_GetCtrlMode() {
		super("GetCtrlMode");
	}

	public sbSignalControlModeEntry Parse_4U(JSONObject param) throws Exception {
		sbSignalControlModeEntry ret = new sbSignalControlModeEntry(sbOperationObject.Known, null);
		if (param != null && param.getJSONArray("Bytes") != null) {
			byte[] tmp = GetResultData_4U(param.getJSONArray("Bytes"));
			ret = new sbSignalControlModeEntry(sbOperationObject.GetSignalControlMode, tmp);
			
			if (ret.getSucceed()) {
	            ret.setControlMode(ControlMode.IndexOf(ret.getDevBuffer()[4] & 0xff));
	        }
			
			return ret;
		}

		return ret;
	}
	
	public JSONObject entry2JsonObj(sbSignalControlModeEntry rtn) throws Exception {
		JSONObject rtnmap = new JSONObject();
		if(rtn.getSucceed()){
			rtnmap.put("controlModeID", rtn.getControlMode().getIndex());
			rtnmap.put("controlModeName", rtn.getControlMode().getName());
			rtnmap.put("success", "ok");
		}else{
			rtnmap.put("success", "");
		}
		return rtnmap;
	}
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		sbSignalControlModeEntry rtn = (sbSignalControlModeEntry)wsClient.getCmdAnswer_4U(this, signalIP, 0, CMD4U_SingletonSetting.getTimeoutMs());
		if(rtn==null) return null;
		JSONObject rtnmap = this.entry2JsonObj(rtn);
		return rtnmap;
	}
}
