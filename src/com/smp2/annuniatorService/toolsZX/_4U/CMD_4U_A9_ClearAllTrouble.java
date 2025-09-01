package com.smp2.annuniatorService.toolsZX._4U;

import org.springframework.context.ApplicationContext;

import com.alibaba.fastjson.JSONObject;
import com.smp.common.MyApplicationContextUtil;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

import communicate.sbCommand.sbCommandBase.sbOperationObject;
import communicate.sbCommand.sbStandardAnswer;

public class CMD_4U_A9_ClearAllTrouble extends RequestCmdOperationObject {
	public CMD_4U_A9_ClearAllTrouble() {
		super("ClearAllTrouble");
	}

	public sbStandardAnswer Parse_4U(JSONObject param) throws Exception
	{
		
		try {
			sbStandardAnswer ret = new sbStandardAnswer(sbOperationObject.Known, null);
			if (param != null && param.getJSONArray("Bytes") != null) {
				byte[] tmp = GetResultData_4U(param.getJSONArray("Bytes"));
				ret = new sbStandardAnswer(sbOperationObject.ClearAllFault, tmp);

				return ret;
			}
			return ret;
		}catch(Exception e) {
			//return ret;
		}
		return null;
	}
	
	public JSONObject Parse_4U1(JSONObject params) throws Exception{
		sbStandardAnswer ret = Parse_4U(params);
		JSONObject retobj=new JSONObject();
		if(ret==null) {
			retobj.put("success", "");
			return retobj;
		}
		if(ret.getSucceed()) {
			retobj.put("success", "ok");
		}else {
			retobj.put("success", "");
		}

		return retobj;
	}
	static protected WebSocketClientStart getWebSocket4AnnuniatorServer() {
		ApplicationContext context = MyApplicationContextUtil.getContext();
		WebSocketClientStart wsClient = (WebSocketClientStart) context.getBean("websocketclient");
		return wsClient;
	}
	public JSONObject clearTrouble(String signalIP, WebSocketClientStart wsClient) throws Exception{
		if (wsClient == null)
			wsClient = getWebSocket4AnnuniatorServer();
		JSONObject rtnmap =  wsClient.getCmdAnswer_4U1(this, signalIP, 0, CMD4U_SingletonSetting.getTimeoutMs());
		return rtnmap;
	}
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
//		if(param==null) return null;
//		jsonobj2params(param);
		JSONObject rtnmap = wsClient.getCmdAnswer_4U1(this, signalIP, 0, CMD4U_SingletonSetting.getTimeoutMs());
		//JSONObject rtnmap = this.entry2JsonObj(rtn);
		return rtnmap;
	}
}
