package com.smp2.annuniatorService.toolsZX.Ntcip;

import java.util.HashSet;
import java.util.Set;
import java.util.Vector;

public class DaHua_Receiver {
	public DaHua_Receiver() {
		initIndexOidSet();
	}
	// Channel
	public void readChannel(int cmd, int idx, Vector<_DataItem_DaHua> OidEntry) {
		if(cmd == 0) makeChannelRead(0, 20, OidEntry);
		else if(cmd == 1) makeChannelRead(20, 40, OidEntry);
		else if(cmd == 2) makeChannelRead(40, 48, OidEntry);
		else if(cmd == 10) makeChannelItemRead(idx, OidEntry);
		// 
	}
	// IOMapControl
	public void readIOMapControl(int cmd, int type, int dir, Vector<_DataItem_DaHua> OidEntry) {
		if(cmd == 0);
		else if(cmd == 10) {
			makeIOMapControlRead(type, dir, OidEntry);
		}
	}
	// Pattern
	public void readPattern(int cmd, int idx, Vector<_DataItem_DaHua> OidEntry) {
		if(cmd == 0);
		else if(cmd == 10) {
			makePatternRead(idx, OidEntry);
		}	
	}
	// Sequence & Ring
	public void readSequence(int cmd, int idx, int ringid, Vector<_DataItem_DaHua> OidEntry) {
		if(cmd == 0);
		else if(cmd == 10) {
			makeSequenceRead(idx, ringid, OidEntry);
		}		
	}
	// Overlap 共108
	public void readOverlap(int cmd, int idx, Vector<_DataItem_DaHua> OidEntry) {
		if(cmd == 0);
		else if(cmd == 10) {
			makeOverlapRead(idx, OidEntry);
		}		
	}
	// Phaselist=Split
	public void readPhaselist(int cmd, int idx, Vector<_DataItem_DaHua> OidEntry) {		
		if(cmd == 0);
		else if(cmd == 10) {
			makePhaseListRead(idx, OidEntry);
		}	
	}
	// Dayplan
	public void readDayplan(int cmd, int idx, Vector<_DataItem_DaHua> OidEntry) {
		if(cmd == 0);
		else if(cmd == 10) {
			makeDayplanRead(idx, OidEntry);
		}	
	}
	public void readDayplan(int cmd, int idx, int nums, Vector<_DataItem_DaHua> OidEntry) {
		if(cmd == 0);
		else if(cmd == 10) {
			makeDayplanRead(idx, nums, OidEntry);
		}	
	}
	// DayplanTable 
	public void readDayplanTable(int cmd, int idx, Vector<_DataItem_DaHua> OidEntry) {
		if(cmd == 0);
		else if(cmd == 10) {
			makeDayplanTableRead(idx, OidEntry);
		}	
	}
	// Schedule
	public void readSchedule(int cmd, int idx, Vector<_DataItem_DaHua> OidEntry) {
		if(cmd == 0);
		else if(cmd == 10) {
			makeScheduleRead(idx, OidEntry);
		}
	}
	// Timebase 
	public void readTimebase(int cmd, int idx, Vector<_DataItem_DaHua> OidEntry) {
		if(cmd == 0) makeMaxTimebaseRead(OidEntry);
		else if(cmd == 10) {
			makeTimebaseRead(idx, OidEntry);
		}
	}
	protected _DataItem_DaHua setDataItem(String oid, String value, int type) {
		_DataItem_DaHua item = new _DataItem_DaHua();
		item.OidName = oid;
		item.OidValue=value;
		item.OidValueType=type;
		return item;
	}
	// 读IOMap 共16项
	protected void makeIOMapControlRead(int type, int dir, Vector<_DataItem_DaHua> OidEntry) {
		OidEntry.clear();	
		OidEntry.add(setDataItem(getIOMapControlMaxinumOID(), "00", 0));
		for(int i=0;i<16;i++) {
			OidEntry.add(setDataItem(getIOMapControlOID(i, type, dir), "00", 0));
		}
	}
	// 读通道的配置使能，总共48个通道
	protected void makeChannelRead(int begin, int end, Vector<_DataItem_DaHua> OidEntry) {
		OidEntry.clear();	
		OidEntry.add(setDataItem(getChannelMaxinumOID(), "00", 2));
		for(int i=begin;i<end;i++) {
			OidEntry.add(setDataItem(getChannelOID(i, 1), "00", 2));
		}
	}
	protected void makeChannelItemRead(int idx, Vector<_DataItem_DaHua> OidEntry) {
		OidEntry.clear();	
		OidEntry.add(setDataItem(getChannelMaxinumOID(), "00", 2));
		OidEntry.add(setDataItem(getChannelOID(idx, 1), "00", 2));
		OidEntry.add(setDataItem(getChannelOID(idx, 2), "00", 2));
		OidEntry.add(setDataItem(getChannelOID(idx, 3), "00", 2));
		OidEntry.add(setDataItem(getChannelOID(idx, 6), "00", 2));
		OidEntry.add(setDataItem(getChannelOID(idx, 7), "00", 2));
		OidEntry.add(setDataItem(getChannelOID(idx, 101), "00", 2));
		OidEntry.add(setDataItem(getChannelOID(idx, 102), "00", 2));
	}
	// 读Pattern，支持255，当前只使用0~127
	// 1,2,3,4,5,6,9,101,102,103,104,105,106,107
	protected void makePatternRead(int idx, Vector<_DataItem_DaHua> OidEntry) {
		OidEntry.clear();
		OidEntry.add(setDataItem(getPatternOID(idx, 1), "00", 2));
		OidEntry.add(setDataItem(getPatternOID(idx, 2), "00", 2));
		OidEntry.add(setDataItem(getPatternOID(idx, 3), "00", 2));
		OidEntry.add(setDataItem(getPatternOID(idx, 4), "00", 2));
		OidEntry.add(setDataItem(getPatternOID(idx, 5), "00", 2));
		OidEntry.add(setDataItem(getPatternOID(idx, 6), "00", 2));
//		OidEntry.add(setDataItem(getPatternOID(idx, 9), "00", 0));
		OidEntry.add(setDataItem(getPatternOID(idx, 101), "00", 4));
//		OidEntry.add(setDataItem(getPatternOID(idx, 102), "00", 0));
//		OidEntry.add(setDataItem(getPatternOID(idx, 103), "00", 0));
//		OidEntry.add(setDataItem(getPatternOID(idx, 104), "00", 0));
//		OidEntry.add(setDataItem(getPatternOID(idx, 105), "00", 0));
//		OidEntry.add(setDataItem(getPatternOID(idx, 106), "00", 0));
//		OidEntry.add(setDataItem(getPatternOID(idx, 107), "00", 0));
	}
	// 读Sequence 共108
	// type:[2,3,6,103,104,105,106,107,108,109,110,111,112,113,114,115,116,118][1,102,117]
	protected void makeSequenceRead(int idx, int ringid, Vector<_DataItem_DaHua> OidEntry) {
		OidEntry.clear();
		if(ringid == 0) {
			OidEntry.add(setDataItem(getSequenceOID(idx, 1, 1), "00", 2));
			OidEntry.add(setDataItem(getSequenceOID(idx, 102, 1), "00", 2));
			OidEntry.add(setDataItem(getSequenceOID(idx, 117, 1), "00", 2));
		}
		OidEntry.add(setDataItem(getSequenceOID(idx, 2, ringid), "00", 2));
		OidEntry.add(setDataItem(getSequenceOID(idx, 3, ringid), "00", 4));
		OidEntry.add(setDataItem(getSequenceOID(idx, 6, ringid), "00", 4));
		OidEntry.add(setDataItem(getSequenceOID(idx, 103, ringid), "00", 4));
		OidEntry.add(setDataItem(getSequenceOID(idx, 104, ringid), "00", 4));
		OidEntry.add(setDataItem(getSequenceOID(idx, 105, ringid), "00", 4));
		OidEntry.add(setDataItem(getSequenceOID(idx, 106, ringid), "00", 4));
		OidEntry.add(setDataItem(getSequenceOID(idx, 107, ringid), "00", 4));
		OidEntry.add(setDataItem(getSequenceOID(idx, 108, ringid), "00", 4));
		OidEntry.add(setDataItem(getSequenceOID(idx, 109, ringid), "00", 4));
		OidEntry.add(setDataItem(getSequenceOID(idx, 110, ringid), "00", 4));
		OidEntry.add(setDataItem(getSequenceOID(idx, 111, ringid), "00", 4));
		OidEntry.add(setDataItem(getSequenceOID(idx, 112, ringid), "00", 4));
		OidEntry.add(setDataItem(getSequenceOID(idx, 113, ringid), "00", 4));
		OidEntry.add(setDataItem(getSequenceOID(idx, 114, ringid), "00", 4));
		OidEntry.add(setDataItem(getSequenceOID(idx, 115, ringid), "00", 4));
		OidEntry.add(setDataItem(getSequenceOID(idx, 116, ringid), "00", 4));
		OidEntry.add(setDataItem(getSequenceOID(idx, 118, ringid), "00", 4));
	}
	// 读Overlap 共108
	protected void makeOverlapRead(int idx, Vector<_DataItem_DaHua> OidEntry) {
		OidEntry.clear();
		OidEntry.add(setDataItem(getOverlapOID(idx, 1, 1), "00", 2));
		for(int i=0;i<16;i++) {
			OidEntry.add(setDataItem(getOverlapOID(idx, 2, i), "00", 2));
			OidEntry.add(setDataItem(getOverlapOID(idx, 3, i), "00", 2));
			OidEntry.add(setDataItem(getOverlapOID(idx, 4, i), "00", 2));
		}
	}
	// 读PhaseList 共255
	protected void makePhaseListRead(int idx, Vector<_DataItem_DaHua> OidEntry) {
		OidEntry.clear();
		OidEntry.add(setDataItem(getPhaseListOID(idx, 1, 1), "00", 2));
		OidEntry.add(setDataItem(getPhaseListOID(idx, 102, 0), "00", 2));
		OidEntry.add(setDataItem(getPhaseListOID(idx, 103, 0), "00", 4));
		OidEntry.add(setDataItem(getPhaseListOID(idx, 102, 1), "00", 2));
		OidEntry.add(setDataItem(getPhaseListOID(idx, 103, 1), "00", 4));
		OidEntry.add(setDataItem(getPhaseListOID(idx, 102, 2), "00", 2));
		OidEntry.add(setDataItem(getPhaseListOID(idx, 103, 2), "00", 4));
		OidEntry.add(setDataItem(getPhaseListOID(idx, 102, 3), "00", 2));
		OidEntry.add(setDataItem(getPhaseListOID(idx, 103, 3), "00", 4));
//		OidEntry.add(setDataItem(getPhaseListOID(idx, 104, 1), "00", 2));
//		OidEntry.add(setDataItem(getPhaseListOID(idx, 105, 1), "00", 2));
//		OidEntry.add(setDataItem(getPhaseListOID(idx, 106, 1), "00", 2));
//		OidEntry.add(setDataItem(getPhaseListOID(idx, 107, 1), "00", 2));
	}
	// 读Dayplan, 共224
	protected void makeDayplanRead(int idx, Vector<_DataItem_DaHua> OidEntry) {
		OidEntry.clear();
		OidEntry.add(setDataItem(getDayplanOID(idx, 1, 1), "00", 2));
		OidEntry.add(setDataItem(getDayplanOID(idx, 2, 1), "00", 2));
		OidEntry.add(setDataItem(getDayplanOID(idx, 103, 1), "00", 4));
		for(int i=0;i<24;i++) {
			OidEntry.add(setDataItem(getDayplanOID(idx, 3, i), "00", 2));
			OidEntry.add(setDataItem(getDayplanOID(idx, 4, i), "00", 2));
			OidEntry.add(setDataItem(getDayplanOID(idx, 5, i), "00", 2));
			OidEntry.add(setDataItem(getDayplanOID(idx, 6, i), "00", 2));
			OidEntry.add(setDataItem(getDayplanOID(idx, 102, i), "00", 2));
			//OidEntry.add(setDataItem(getDayplanOID(idx, 103, i), "00", 4));
		}
	}
	protected void makeDayplanRead(int idx, int nums, Vector<_DataItem_DaHua> OidEntry) {
		OidEntry.clear();
		OidEntry.add(setDataItem(getDayplanOID(idx, 1, 1), "00", 2));
		OidEntry.add(setDataItem(getDayplanOID(idx, 2, 1), "00", 2));
		OidEntry.add(setDataItem(getDayplanOID(idx, 103, 1), "00", 4));
		for(int i=0;i<nums;i++) {
			OidEntry.add(setDataItem(getDayplanOID(idx, 3, i), "00", 2));
			OidEntry.add(setDataItem(getDayplanOID(idx, 4, i), "00", 2));
			OidEntry.add(setDataItem(getDayplanOID(idx, 5, i), "00", 2));
			OidEntry.add(setDataItem(getDayplanOID(idx, 6, i), "00", 2));
			OidEntry.add(setDataItem(getDayplanOID(idx, 102, i), "00", 2));
			//OidEntry.add(setDataItem(getDayplanOID(idx, 103, i), "00", 4));
		}
	}
	// 读DayplanTable，共40
	protected void makeDayplanTableRead(int idx, Vector<_DataItem_DaHua> OidEntry) {
		OidEntry.clear();
		OidEntry.add(setDataItem(getDayplanTableOID(idx, 1), "00", 2));
		OidEntry.add(setDataItem(getDayplanTableOID(idx, 2), "00", 4));
		OidEntry.add(setDataItem(getDayplanTableOID(idx, 3), "00", 4));
	}
	// 读Schedule，共120
	protected void makeScheduleRead(int idx, Vector<_DataItem_DaHua> OidEntry) {
		OidEntry.clear();
		OidEntry.add(setDataItem(getScheduleOID(idx, 1), "00", 2));
		OidEntry.add(setDataItem(getScheduleOID(idx, 2), "00", 2));
		OidEntry.add(setDataItem(getScheduleOID(idx, 3), "00", 2));
		OidEntry.add(setDataItem(getScheduleOID(idx, 4), "00", 2));
		OidEntry.add(setDataItem(getScheduleOID(idx, 5), "00", 2));
		//OidEntry.add(setDataItem(getScheduleOID(idx, 6), "00", 2));
		//OidEntry.add(setDataItem(getScheduleOID(idx, 7), "00", 2));
		OidEntry.add(setDataItem(getScheduleOID(idx, 8), "00", 2));
		OidEntry.add(setDataItem(getScheduleOID(idx, 101), "00", 2));
	}
	// 读TimeBase，共224
	protected void makeTimebaseRead(int idx, Vector<_DataItem_DaHua> OidEntry) {
		OidEntry.clear();
		OidEntry.add(setDataItem(getTimebaseOID(idx, 1), "00", 2));
		OidEntry.add(setDataItem(getTimebaseOID(idx, 2), "00", 2));
		OidEntry.add(setDataItem(getTimebaseOID(idx, 3), "00", 2));
		OidEntry.add(setDataItem(getTimebaseOID(idx, 4), "00", 2));
		OidEntry.add(setDataItem(getTimebaseOID(idx, 101), "00", 2));
	}
	protected void makeMaxTimebaseRead(Vector<_DataItem_DaHua> OidEntry) {
		OidEntry.clear();
		OidEntry.add(setDataItem(getTimebaseMaxinumOID(), "00", 2));
	}
	
	private static Set<String> IndexOidSet = new HashSet<>();
	protected void initIndexOidSet() {
		if(IndexOidSet.size()>0) return;
		// IOMapSet
		for(int i=0;i<16;i++)IndexOidSet.add(getIOMapControlOID(i, 1, 1));
		// Channel
		for(int i=0;i<48;i++)IndexOidSet.add(getChannelOID(i, 1));
		// Pattern
		for(int i=0;i<128;i++)IndexOidSet.add(getPatternOID(i, 1));
		//for(int i=0;i<127;i++) 现在不支持
		// Sequence
		for(int i=0;i<128;i++)IndexOidSet.add(getSequenceOID(i, 1, 1));
		// Overlap
		for(int i=0;i<108;i++)IndexOidSet.add(getOverlapOID(i, 1, 1));
		// SplitTable
		for(int i=0;i<128;i++)IndexOidSet.add(getPhaseListOID(i, 1, 1));
		// Dayplan
		for(int i=0;i<128;i++)IndexOidSet.add(getDayplanOID(i, 1, 1));
		// WeekSchdule
		for(int i=0;i<40;i++)IndexOidSet.add(getDayplanTableOID(i, 1));
		// Schedule
		for(int i=0;i<112;i++)IndexOidSet.add(getScheduleOID(i, 1));
		// timebase - 现在不支持
	}
	public boolean checkIndexOid(String oid) {
		if(IndexOidSet.contains(oid)) return true;
		return false;
	}
	public boolean checkIndexOidBeZero(String oid, String value) {
		if(checkIndexOid(oid)) {
			if("00".trim().equals(value)) return true;
		}
		return false;
	}
	
	protected String getIOMapControlMaxinumOID() {
		String ret = "1.3.6.1.4.1.1206.4.2.1.13.1.0";
		return ret;
	}
	protected String getIOMapControlOID(int idx, int type, int dir) {
		String ret = String.format("1.3.6.1.4.1.1206.4.2.1.13.3.1.%d.%d.%d", type, idx, dir);
		return ret;
	}
	protected String getChannelMaxinumOID() {
		String ret = "1.3.6.1.4.1.1206.4.2.1.8.1.0";
		return ret;
	}
	
	protected String getChannelOID(int idx, int type) {
		String ret = String.format("1.3.6.1.4.1.1206.4.2.1.8.2.1.%d.%d", type, idx);
		return ret;
	}
	protected String getPatternMaxinumOID() {
		String ret = "1.3.6.1.4.1.1206.4.2.1.4.5.0";
		return ret;
	}
	protected String getPatternOID(int idx, int type) {
		String ret = String.format("1.3.6.1.4.1.1206.4.2.1.4.7.1.%d.%d", type, idx);
		return ret;
	}
	protected String getSequenceMaxinumOID() {
		String ret = "1.3.6.1.4.1.1206.4.2.1.7.2.0";
		return ret;
	}
	// type:[2,3,6,103,104,105,106,107,108,109,110,111,112,113,114,115,116,118][1,102,117]
	protected String getSequenceOID(int idx, int type, int ringid) {
		String ret = String.format("1.3.6.1.4.1.1206.4.2.1.7.3.1.%d.%d.%d", type, idx, ringid);
		return ret;
	}
	//
	protected String getOverlapOID(int idx, int type, int opt) {
		String ret = String.format("1.3.6.1.4.1.1206.4.2.1.9.5.1.%d.%d.%d", type, idx, opt);
		return ret;
	}
	protected String getPhaselistMaxinumOID() {
		String ret = "1.3.6.1.4.1.1206.4.2.1.4.8.0";
		return ret;
	}
	protected String getPhaseListOID(int idx, int type, int ringid) {
		String ret = String.format("1.3.6.1.4.1.1206.4.2.1.4.9.1.%d.%d.%d", type, idx, ringid);
		return ret;
	}
	protected String getDayplanMaxinumOID() {	// 224
		String ret = "1.3.6.1.4.1.1206.4.2.6.3.3.3.0";
		return ret;
	}
	protected String getDayplanOID(int idx, int type, int ringid) {
		String ret = String.format("1.3.6.1.4.1.1206.4.2.6.3.3.5.1.%d.%d.%d", type, idx, ringid);
		return ret;
	}
	protected String getDayplanTableMaxinumOID() {	// 40
		String ret = "1.3.6.1.4.1.1206.4.2.6.3.3.50.0";
		return ret;
	}
	protected String getDayplanTableOID(int idx, int type) {
		String ret = String.format("1.3.6.1.4.1.1206.4.2.6.3.3.51.1.%d.%d", type, idx);
		return ret;
	}
	protected String getScheduleMaxinumOID() {	// 120
		String ret = "1.3.6.1.4.1.1206.4.2.6.3.3.1.0";
		return ret;
	}
	protected String getScheduleOID(int idx, int type) {
		String ret = String.format("1.3.6.1.4.1.1206.4.2.6.3.3.2.1.%d.%d", type, idx);
		return ret;
	}
	protected String getTimebaseMaxinumOID() {	// 448字节，2字节1组，共224组
		String ret = "1.3.6.1.4.1.1206.4.2.1.5.3.1.126.0";
		return ret;
	}
	protected String getTimebaseOID(int idx, int type) {
		String ret = String.format("1.3.6.1.4.1.1206.4.2.1.5.3.1.%d.%d", type, idx);
		return ret;
	}
}
