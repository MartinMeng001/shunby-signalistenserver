package com.smp2.annuniatorService.toolsZX._4U;

import serverInfo.ServerInfo;

public class CMD4U_SingletonSetting {
	static private int timeoutMS = ServerInfo.getTimeoutMS();
	static public int getTimeoutMs() {
		if(timeoutMS == 0) return 5000;
		return timeoutMS;
	}
}
