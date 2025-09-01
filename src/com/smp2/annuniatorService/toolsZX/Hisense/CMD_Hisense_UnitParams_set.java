package com.smp2.annuniatorService.toolsZX.Hisense;

import com.alibaba.fastjson.JSONObject;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_Hisense_UnitParams_set extends RequestCmdOperationObject {
	public CMD_Hisense_UnitParams_set() {
		super("SetUnitParams");
	}
//	public String RecoverStopMode = ""; // 恢复驻留模式: "从周期起点"、"从下一阶段"
//	public int EnableCoordadJust = 0;// 是否启用自动平滑过度: 0、1
//	public int CoordadJustCycleNum = 0;// 平滑过度周期: 0~5
	public int RecoverStopMode = 0; // 恢复驻留模式: 0：从周期起点 1：从下一阶段
	public int EnableCoordadJust = 0;// 是否启用自动平滑过度: 0、1
	public int CoordadJustCycleNum = 0;// 平滑过度周期: 0~5
	
	protected void jsonobj2params(JSONObject param) {
		RecoverStopMode = param.getIntValue("RecoverStopMode");
		EnableCoordadJust = param.getIntValue("EnableCoordadJust");
		CoordadJustCycleNum = param.getIntValue("CoordadJustCycleNum");
	}
	
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		if(param==null) return null;
		//System.out.println(param);
		jsonobj2params(param);
		JSONObject rtnmap = wsClient.getCmdAnswer_Hisense(this, signalIP, 0, 4000);
		return rtnmap;
	}
}
