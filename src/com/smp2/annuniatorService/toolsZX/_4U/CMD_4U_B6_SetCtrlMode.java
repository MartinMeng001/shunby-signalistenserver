package com.smp2.annuniatorService.toolsZX._4U;

import com.alibaba.fastjson.JSONObject;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

import communicate.sbCommand.sbCommandBase.sbOperationObject;
import communicate.sbCommand.sbSignalControlModeEntry;
import communicate.sbCommand.sbStandardAnswer;

public class CMD_4U_B6_SetCtrlMode extends RequestCmdOperationObject {
	public CMD_4U_B6_SetCtrlMode(sbSignalControlModeEntry.ControlMode controlMode) {
		super("SetCtrlMode");
		BuildCommandJson(controlMode);
	}

	public int CtrlMode;

	public sbStandardAnswer Parse_4U(JSONObject param) throws Exception {
		sbStandardAnswer ret = new sbStandardAnswer(sbOperationObject.Known, null);
		if (param != null && param.getJSONArray("Bytes") != null) {
			byte[] tmp = GetResultData_4U(param.getJSONArray("Bytes"));
			ret = new sbStandardAnswer(sbOperationObject.SetSignalControlMode, tmp);

			return ret;
		}

		return ret;
	}

	public void BuildCommandJson(sbSignalControlModeEntry.ControlMode controlMode) 
	{
		CtrlMode = controlMode.getIndex();
	}
	
	public CMD_4U_B6_SetCtrlMode() {
		super("SetCtrlMode");
	}
	public JSONObject Parse_4U1(JSONObject params) throws Exception{
		sbStandardAnswer ret = Parse_4U(params);
		JSONObject retobj=new JSONObject();
		if(ret==null) return retobj;
		if(ret.getSucceed()) {
			retobj.put("success", "ok");
		}else {
			retobj.put("success", "");
		}
		return retobj;
	}
	protected void jsonobj2params(JSONObject param) {
		CtrlMode = param.getIntValue("controlModel");
	}
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		if(param==null) return null;
		jsonobj2params(param);
		JSONObject rtnmap = wsClient.getCmdAnswer_4U1(this, signalIP, 0, CMD4U_SingletonSetting.getTimeoutMs());
		//JSONObject rtnmap = this.entry2JsonObj(rtn);
		return rtnmap;
	}
}
