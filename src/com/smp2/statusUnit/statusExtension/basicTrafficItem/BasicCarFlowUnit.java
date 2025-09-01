package com.smp2.statusUnit.statusExtension.basicTrafficItem;

import java.util.Date;

public class BasicCarFlowUnit {
	private int detectorNo;
	public int carflow;
	public Date datatime;
	public BasicCarFlowUnit(int no) {
		detectorNo = no;
		carflow = 0;
		datatime = null;
	}
	public int setCarFlowData(int no, int flow) {
		if(checkCarflowValid(flow)==false) return 0;
		if(detectorNo != no) return 0;
		carflow=flow;
		datatime = new Date();
		return 1;
	}
	protected boolean checkCarflowValid(int flow) {
		if(flow>2000) return false;
		if(flow<0) return false;
		return true;
	}
}
