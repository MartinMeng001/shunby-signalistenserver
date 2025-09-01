package com.smp2.annuniatorService.toolsZX.Ntcip;

import com.alibaba.fastjson.JSONObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

// 连接数据库，WebService接口和张工信号机服务程序接口
public class NTCIPCommonAction {

	public NTCIPCommonAction() {
		
	}
	
	public static JSONObject queryNtcIP(JSONObject param, String signalIP, WebSocketClientStart wsClient) {
		// 可以查询全部
		// 可以自定义查询
		// 通过查询命令传入
		try {
			CMD_DaHua cmd_dahua = new CMD_DaHua();
			JSONObject ret = cmd_dahua.setData(param, signalIP, wsClient);
			return ret;
		}catch(Exception e) {
			e.printStackTrace();
		}
		
		return null;
	}
	
	public static JSONObject setNtcIP(JSONObject param, String signalIP, WebSocketClientStart wsClient) {
		try {
			CMD_DaHua cmd_dahua = new CMD_DaHua();
			JSONObject ret = cmd_dahua.setData(param, signalIP, wsClient);
			return ret;
		}catch(Exception e) {
			e.printStackTrace();
		}
		
		return null;
	}
}
