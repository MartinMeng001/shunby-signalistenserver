package com.smp2.annuniatorService.toolsZX.hikVision;

import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;

public class CMD_Hik_SignalTime_set extends RequestCmdOperationObject {
	public CMD_Hik_SignalTime_set(String signal_time) {//eg. 2021-11-15 15:30:08
		super("SetSignalTime");
		SignalTime = new String(signal_time);
	}
	
	public String SignalTime = "";
}
