package com.smp2.annuniatorService.toolsZX.Jari2007;

import com.alibaba.fastjson.JSONObject;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_Jari_CommonParamTable_set extends RequestCmdOperationObject {
	public CMD_Jari_CommonParamTable_set() {
		super("SetCommonParam", (byte) Jari2007_common.JariCommandType.SetUpAnswer.getIndex(),
				(byte) Jari2007_common.JariOperationObjectType.CommonParam.getIndex());
	}
	public int RecoverTime;	// 实时控制恢复时间：0~9999，单位s
	public int YellowFlashTime;	// 实时控制黄灯时间：0~20，单位s
	public int CountdownStartTime;	// 半程倒计时开始时间：0~255，单位s
	public int CountdownMode;	// 实时倒计时模式：方向统计(0),相位统计(1),黄灯触发(2),灭灯触发(3)
	public int SyncTimeWithServer;	// 自动与时间服务器同步 否(0), 是(1)
	public String TimeServerIP="";		// 时间服务器IP
	public int GPSCheckTime;	// 是否启用GPS校时 否(0), 是(1)
	protected void jsonobj2params(JSONObject param) {
		RecoverTime = param.getIntValue("RecoverTime");
		YellowFlashTime = param.getIntValue("YellowFlashTime");
		CountdownStartTime = param.getIntValue("CountdownStartTime");
		CountdownMode = param.getIntValue("CountdownMode");
		SyncTimeWithServer = param.getIntValue("SyncTimeWithServer");
		TimeServerIP = param.getString("TimeServerIP");
		GPSCheckTime = param.getIntValue("GPSCheckTime");
	}
	public JSONObject Parse_Jari2007(JSONObject param, String RspType) {
		try {
			if("ERR".equals(RspType)) {
				param.put("success", "");
			} else {
				param.put("success", "ok");
			}
		} catch (Exception e) {
			param.put("success", "");
			System.out.println("Parse_Jari2007 err : " + e.toString());
		}
		return param;
	}
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		System.out.println(param);
		jsonobj2params(param);
		JSONObject rtnmap = wsClient.getCmdAnswer_Jari2007(this, signalIP, 4, 5000);
		//JSONObject rtnmap = this.entry2JsonObj(rtn);
		return rtnmap;
	}
}
