package com.smp2.annuniatorService.toolsZX;

public class CMD_SignalTimeCheck_set extends RequestCmdOperationObject {
	public CMD_SignalTimeCheck_set(boolean bAutoCheck, String checkMode, String signalIP, String gpsCheckServer) {
		super("SetSignalTimeCheck");
		AutoCheck = bAutoCheck ? 1 : 0;
		CheckMode = checkMode;
		SignalIP = signalIP;
		GPSCheckServer = gpsCheckServer;
	}

	public int AutoCheck = 0;
	public String CheckMode = ""; // "Server"   "GPS"
	public String SignalIP = "";
	public String GPSCheckServer = "";// "1"  "0"
}
