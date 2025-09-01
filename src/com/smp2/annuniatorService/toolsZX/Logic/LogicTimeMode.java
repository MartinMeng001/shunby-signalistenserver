package com.smp2.annuniatorService.toolsZX.Logic;

import java.util.Date;

import org.springframework.context.ApplicationContext;

import com.alibaba.fastjson.JSONObject;
import com.smp.common.MyApplicationContextUtil;
import com.smp2.annuniatorService.toolsZX.CMD_CheckTimeModeList_get;
import com.smp2.annuniatorService.toolsZX.CMD_SignalTimeCheck_get;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;
import com.smp2.collections.StatusSetAllDevices;

public class LogicTimeMode {
	public LogicTimeMode() {
		
	}
	
	private static Date lastcheck = null;
	public static void checkLogic() throws Exception {
		if(lastcheck==null) {
			lastcheck = new Date();
			if(checkServerTimeCorrect()==false) {
				//checkTimeModeList();
			}
		}else if(checkAllowCheckAgain()) {
			lastcheck = new Date();
			if(checkServerTimeCorrect()==false) {
				//checkTimeModeList();
			}
		}
	}
	protected static boolean checkAllowCheckAgain() {
		Date now = new Date();
		long diff = (now.getTime() - lastcheck.getTime())/1000;
		//System.out.println("checkAllowCheckAgain - diff="+diff);
		if(diff > 300) {
			//lastcheck = new Date();
			return true;
		}
		return false;
	}
	protected static boolean checkServerTimeCorrect() throws Exception {
		try {
			WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
			if(wsClient==null) return false;
			CMD_SignalTimeCheck_get cmd = new CMD_SignalTimeCheck_get();
			JSONObject rtnmap = wsClient.send2SignalConnector(cmd);
			int autocheck = rtnmap.getIntValue("AutoCheck");
			//System.out.println(rtnmap.toJSONString());
			//System.out.println("checkServerTimeCorrect autocheck="+autocheck);
			StatusSetAllDevices.UpdateTimeCheckMode(autocheck);
			
			return true;
		}catch(Exception e) {
			e.printStackTrace();
			return false;
		}
	}
	protected static boolean checkTimeModeList() throws Exception {
//		WebSocketClientStart wsClient = getWebSocket4AnnuniatorServer();
//		if(wsClient==null) return false;
//		CMD_CheckTimeModeList_get cmd = new CMD_CheckTimeModeList_get();
//		JSONObject rtnmap = wsClient.send2SiganlConnector(cmd);
		return true;
	}
	
	static protected WebSocketClientStart getWebSocket4AnnuniatorServer() {
		ApplicationContext context = MyApplicationContextUtil.getContext();
		WebSocketClientStart wsClient = (WebSocketClientStart) context.getBean("websocketclient");
		return wsClient;
	}
}
