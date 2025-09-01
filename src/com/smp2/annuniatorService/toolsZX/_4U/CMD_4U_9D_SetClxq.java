package com.smp2.annuniatorService.toolsZX._4U;

import com.alibaba.fastjson.JSONObject;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_4U_9D_SetClxq extends RequestCmdOperationObject {
	public CMD_4U_9D_SetClxq() {
		super("SetClxq");
	}

	public SwitchSetting East = new SwitchSetting();
	public SwitchSetting West = new SwitchSetting();
	public SwitchSetting South = new SwitchSetting();
	public SwitchSetting North = new SwitchSetting();

	public class SwitchSetting {
		public SwitchSetting() {
			Left_Before = 0;
			Left_After = 0;
			Go_Before = 0;
			Go_After = 0;
		}

		public int Left_Before; // 取值 0或1
		public int Left_After; // 取值 0或1
		public int Go_Before; // 取值 0或1
		public int Go_After; // 取值 0或1
	}
	protected void jsonobj2params(JSONObject param) {
		East.Left_Before = param.getJSONObject("East").getIntValue("LeftBefore");
		East.Left_After = param.getJSONObject("East").getIntValue("LeftAfter");
		East.Go_Before = param.getJSONObject("East").getIntValue("GoBefore");
		East.Go_After = param.getJSONObject("East").getIntValue("GoAfter");
		
		West.Left_Before = param.getJSONObject("West").getIntValue("LeftBefore");
		West.Left_After = param.getJSONObject("West").getIntValue("LeftAfter");
		West.Go_Before = param.getJSONObject("West").getIntValue("GoBefore");
		West.Go_After = param.getJSONObject("West").getIntValue("GoAfter");
		
		South.Left_Before = param.getJSONObject("South").getIntValue("LeftBefore");
		South.Left_After = param.getJSONObject("South").getIntValue("LeftAfter");
		South.Go_Before = param.getJSONObject("South").getIntValue("GoBefore");
		South.Go_After = param.getJSONObject("South").getIntValue("GoAfter");
		
		North.Left_Before = param.getJSONObject("North").getIntValue("LeftBefore");
		North.Left_After = param.getJSONObject("North").getIntValue("LeftAfter");
		North.Go_Before = param.getJSONObject("North").getIntValue("GoBefore");
		North.Go_After = param.getJSONObject("North").getIntValue("GoAfter");
	}
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		if(param==null) return null;
		jsonobj2params(param);
		JSONObject rtnmap = wsClient.send2SignalConnector(this, signalIP, 0, CMD4U_SingletonSetting.getTimeoutMs());
		//JSONObject rtnmap = this.entry2JsonObj(rtn);
		return rtnmap;
	}
}
