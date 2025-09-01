package com.smp2.annuniatorService.toolsZX.Hisense;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;
import com.smp2.annuniatorService.toolsZX.Hisense.CMD_Hisense_StrategyConfig_set.StrategyTable_item;

public class CMD_Hisense_StrategyConfig_get extends RequestCmdOperationObject {
	public CMD_Hisense_StrategyConfig_get() {
		super("GetStrategyConfig");
	}
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		if(param==null) return null;
		//jsonobj2params(param);
		if(param.containsKey("StrategyTableNo")) {
			return getScheme(param, signalIP, wsClient);
		}else {
			JSONObject rtnmap = wsClient.getCmdAnswer_Hisense(this, signalIP, 0, 4000);
			
//			JSONObject obj = rtnmap.getJSONObject("Param").getJSONArray("StrategyTable").getJSONObject(0);
//			HisenseStageConv hisenseStageConv = new HisenseStageConv();
//			hisenseStageConv.addDataObject(obj, 1);
			
			return rtnmap;
		}
	}
	public JSONObject getScheme(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		if(param==null) return null;
		//jsonobj2params(param);
		JSONObject rtnmap = wsClient.getCmdAnswer_Hisense(this, signalIP, 0, 4000);
		int StrategyTableNo = param.getIntValue("StrategyTableNo");
		int SchemeNo = param.getIntValue("SchemeNo");
		JSONObject obj = rtnmap.getJSONArray("StrategyTable").getJSONObject(StrategyTableNo);
		HisenseStageConv hisenseStageConv = new HisenseStageConv();	
		JSONObject ret = hisenseStageConv.addDataObject(obj, SchemeNo);
		return ret;
	}
	public JSONObject setDataItem(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		if(param==null) return null;
		JSONObject rtnmap = wsClient.getCmdAnswer_Hisense(this, signalIP, 0, 4000);
		CMD_Hisense_StrategyConfig_set strategyset = new CMD_Hisense_StrategyConfig_set();
		if(strategyset.initObj2params(rtnmap)==false) return null;
		return strategyset.updateData(param, signalIP, wsClient);
	}
}
