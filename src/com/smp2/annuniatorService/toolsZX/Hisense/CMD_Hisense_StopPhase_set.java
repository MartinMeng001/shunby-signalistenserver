package com.smp2.annuniatorService.toolsZX.Hisense;

import java.util.ArrayList;
import java.util.List;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_Hisense_StopPhase_set extends RequestCmdOperationObject {
	public CMD_Hisense_StopPhase_set() {
		super("StopPhase");
		Stop = 0;
	}

	public int Stop;// 0:驻相 1：取消驻相
	public List<Integer> Phases = new ArrayList<Integer>();// 驻相时的相位列表
	
	protected void jsonobj2params(JSONObject param) {
		Stop = param.getIntValue("Stop");
		Phases.clear();
		JSONArray array = param.getJSONArray("Phases");
		for(int i=0;i<array.size();i++) {
			Phases.add(array.getInteger(i));
		}
	}
	
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		if(param==null) return null;
		jsonobj2params(param);
		JSONObject rtnmap = wsClient.getCmdAnswer_Hisense(this, signalIP, 0, 10000);
		return rtnmap;
	}
}
