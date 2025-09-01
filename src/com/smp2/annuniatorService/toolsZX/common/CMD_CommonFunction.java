package com.smp2.annuniatorService.toolsZX.common;

import com.alibaba.fastjson.JSONObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;
import com.smp2.annuniatorService.toolsZX.Hisense.CMD_Hisense_RestoreLastConfig;
import com.smp2.annuniatorService.toolsZX.Hisense.CMD_Hisense_StoreCurrentConfig;

public class CMD_CommonFunction {
	public CMD_CommonFunction() {
		
	}
	
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		if(param==null) return null;
		System.out.println("setCommonControlData ip="+signalIP);
		System.out.println("setCommonControlData param="+param.toJSONString());

		JSONObject rtnmap = null;
		String cmd = param.getString("command");
		if("backupHis".equals(cmd)) {
			rtnmap = hisenseStoreCurrentConfig(param, signalIP, wsClient);
		}else if("restoreHis".equals(cmd)) {
			rtnmap = hisenseRestoreLastConfig(param, signalIP, wsClient);
		}
		return rtnmap;
	}
	
	protected JSONObject hisenseStoreCurrentConfig(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception {
		CMD_Hisense_StoreCurrentConfig hisenseconfig = new CMD_Hisense_StoreCurrentConfig();
		return hisenseconfig.setData(param, signalIP, wsClient);
	}
	
	protected JSONObject hisenseRestoreLastConfig(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception {
		CMD_Hisense_RestoreLastConfig hisenseconfig = new CMD_Hisense_RestoreLastConfig();
		return hisenseconfig.setData(param, signalIP, wsClient);
	}
}
