package com.smp2.annuniatorService.toolsZX.Ntcip;

public class DaHuaOID {
	static public String getIOMapControlMaxinumOID() {
		String ret = "1.3.6.1.4.1.1206.4.2.1.13.1.0";
		return ret;
	}
	static public String getIOMapControlOID(int idx, int type, int dir) {
		String ret = String.format("1.3.6.1.4.1.1206.4.2.1.13.3.1.%d.%d.%d", type, idx, dir);
		return ret;
	}
	static public String getChannelMaxinumOID() {
		String ret = "1.3.6.1.4.1.1206.4.2.1.8.1.0";
		return ret;
	}
	
	static public String getChannelOID(int idx, int type) {
		String ret = String.format("1.3.6.1.4.1.1206.4.2.1.8.2.1.%d.%d", type, idx);
		return ret;
	}
	static public String getPatternMaxinumOID() {
		String ret = "1.3.6.1.4.1.1206.4.2.1.4.5.0";
		return ret;
	}
	static public String getPatternOID(int idx, int type) {
		String ret = String.format("1.3.6.1.4.1.1206.4.2.1.4.7.1.%d.%d", type, idx);
		return ret;
	}
	static public String getSequenceMaxinumOID() {
		String ret = "1.3.6.1.4.1.1206.4.2.1.7.2.0";
		return ret;
	}
	// type:[2,3,6,103,104,105,106,107,108,109,110,111,112,113,114,115,116,118][1,102,117]
	static public String getSequenceOID(int idx, int type, int ringid) {
		String ret = String.format("1.3.6.1.4.1.1206.4.2.1.7.3.1.%d.%d.%d", type, idx, ringid);
		return ret;
	}
	//
	static public String getOverlapOID(int idx, int type, int opt) {
		String ret = String.format("1.3.6.1.4.1.1206.4.2.1.9.5.1.%d.%d.%d", type, idx, opt);
		return ret;
	}
	static public String getPhaselistMaxinumOID() {
		String ret = "1.3.6.1.4.1.1206.4.2.1.4.8.0";
		return ret;
	}
	static public String getPhaseListOID(int idx, int type, int ringid) {
		String ret = String.format("1.3.6.1.4.1.1206.4.2.1.4.9.1.%d.%d.%d", type, idx, ringid);
		return ret;
	}
	static public String getDayplanMaxinumOID() {	// 224
		String ret = "1.3.6.1.4.1.1206.4.2.6.3.3.3.0";
		return ret;
	}
	static public String getDayplanOID(int idx, int type, int ringid) {
		String ret = String.format("1.3.6.1.4.1.1206.4.2.6.3.3.5.1.%d.%d.%d", type, idx, ringid);
		return ret;
	}
	static public String getDayplanTableMaxinumOID() {	// 40
		String ret = "1.3.6.1.4.1.1206.4.2.6.3.3.50.0";
		return ret;
	}
	static public String getDayplanTableOID(int idx, int type) {
		String ret = String.format("1.3.6.1.4.1.1206.4.2.6.3.3.51.%d.%d.0", type, idx);
		return ret;
	}
	/*
	 * 
	 */
	static public String getScheduleMaxinumOID() {	// 120
		String ret = "1.3.6.1.4.1.1206.4.2.6.3.3.1.0";
		return ret;
	}
	/*
	 * type: 1-scheduleNum,2-Month,3-Day,4-Date,5-DayPlan,[6--,7--,101--]
	 */
	static public String getScheduleOID(int idx, int type) {
		String ret = String.format("1.3.6.1.4.1.1206.4.2.6.3.3.2.1.%d.%d", type, idx);
		return ret;
	}
	static public String getTimebaseMaxinumOID() {	// 448字节，2字节1组，共224组
		String ret = "1.3.6.1.4.1.1206.4.2.1.5.3.1.126.0";
		return ret;
	}
	static public String getTimebaseOID(int idx, int type) {
		String ret = String.format("1.3.6.1.4.1.1206.4.2.1.5.3.1.%d.%d", type, idx);
		return ret;
	}
}
