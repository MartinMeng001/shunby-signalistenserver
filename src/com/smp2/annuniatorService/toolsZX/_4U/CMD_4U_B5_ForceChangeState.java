package com.smp2.annuniatorService.toolsZX._4U;

import com.alibaba.fastjson.JSONObject;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

import communicate.sbCommand.sbForceChangeSignalStateAnswer;
import communicate.sbCommand.sbForcingInstructionEntry;
import communicate.sbCommand.sbStandardAnswer;

public class CMD_4U_B5_ForceChangeState extends RequestCmdOperationObject {
	public CMD_4U_B5_ForceChangeState(sbForcingInstructionEntry.CommandValue commandValue) {
		super("ForceChangeState");
		ForceState = commandValue.getIndex();
	}
	
	public int ForceState;
	
	public sbStandardAnswer Parse_4U(JSONObject param) throws Exception {
		sbForceChangeSignalStateAnswer ret = new sbForceChangeSignalStateAnswer(null);
		if (param != null && param.getJSONArray("Bytes") != null) {
			byte[] tmp = GetResultData_4U(param.getJSONArray("Bytes"));
			ret = new sbForceChangeSignalStateAnswer(tmp);

			return ret;
		}

		return ret;
	}
	
	public CMD_4U_B5_ForceChangeState() {
		super("ForceChangeState");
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
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		if(param==null) return null;
		jsonobj2params(param);
		JSONObject rtnmap = wsClient.getCmdAnswer_4U1(this, signalIP, 0, CMD4U_SingletonSetting.getTimeoutMs());
		//JSONObject rtnmap = this.entry2JsonObj(rtn);
		return rtnmap;
	}
	protected void jsonobj2params(JSONObject param) {
		ForceState = param.getIntValue("type");
	}
}
