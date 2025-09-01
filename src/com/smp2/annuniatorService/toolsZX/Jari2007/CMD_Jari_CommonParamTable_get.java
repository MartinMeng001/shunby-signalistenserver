package com.smp2.annuniatorService.toolsZX.Jari2007;

import com.alibaba.fastjson.JSONObject;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_Jari_CommonParamTable_get extends RequestCmdOperationObject {
	public CMD_Jari_CommonParamTable_get() {
		super("GetCommonParam", (byte) Jari2007_common.JariCommandType.InquireAnswer.getIndex(),
				(byte) Jari2007_common.JariOperationObjectType.CommonParam.getIndex());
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
	
	public class CommonParam_Jari2007 extends Jari2007_JsonBase{
		private int RecoverTime;	// 实时控制恢复时间：0~9999，单位s
		private int YellowFlashTime;	// 实时控制黄灯时间：0~20，单位s
		private int CountdownStartTime;	// 半程倒计时开始时间：0~255，单位s
		private int CountdownMode;	// 实时倒计时模式：方向统计(0),相位统计(1),黄灯触发(2),灭灯触发(3)
		private int SyncTimeWithServer;	// 自动与时间服务器同步 否(0), 是(1)
		private String TimeServerIP="";		// 时间服务器IP
		private int GPSCheckTime;	// 是否启用GPS校时 否(0), 是(1)
		public int getRecoverTime() {
			return RecoverTime;
		}
		public void setRecoverTime(int recoverTime) {
			RecoverTime = recoverTime;
		}
		public int getYellowFlashTime() {
			return YellowFlashTime;
		}
		public void setYellowFlashTime(int yellowFlashTime) {
			YellowFlashTime = yellowFlashTime;
		}
		public int getCountdownStartTime() {
			return CountdownStartTime;
		}
		public void setCountdownStartTime(int countdownStartTime) {
			CountdownStartTime = countdownStartTime;
		}
		public int getCountdownMode() {
			return CountdownMode;
		}
		public void setCountdownMode(int countdownMode) {
			CountdownMode = countdownMode;
		}
		public int getSyncTimeWithServer() {
			return SyncTimeWithServer;
		}
		public void setSyncTimeWithServer(int syncTimeWithServer) {
			SyncTimeWithServer = syncTimeWithServer;
		}
		public String getTimeServerIP() {
			return TimeServerIP;
		}
		public void setTimeServerIP(String timeServerIP) {
			TimeServerIP = timeServerIP;
		}
		public int getGPSCheckTime() {
			return GPSCheckTime;
		}
		public void setGPSCheckTime(int gPSCheckTime) {
			GPSCheckTime = gPSCheckTime;
		}
	}
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		JSONObject rtnmap = wsClient.getCmdAnswer_Jari2007(this, signalIP, 4, 5000);
		return rtnmap;
	}


}
