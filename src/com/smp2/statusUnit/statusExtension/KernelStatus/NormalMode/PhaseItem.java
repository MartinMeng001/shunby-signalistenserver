package com.smp2.statusUnit.statusExtension.KernelStatus.NormalMode;

import java.util.Date;

// default channel defination, it can be other options
// -- 1 go, 2 left, 3 turnRight, 4 person, 5 bicycle, 6 turnback, 7 extend1, 8 extend2
// -- 1~8 north, 9~16 east, 17~24 south, 25~32 west
public class PhaseItem {
	public int channelNum;
	public int color;	// 1-red, 2-yellow, 3-green, 4-yellowflash, 5-greenflash, 6-off, 7-redflash, exchange 6 and 7
	public int lastcolor;
	public Date lasttime;
}
