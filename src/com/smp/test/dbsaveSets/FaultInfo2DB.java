package com.smp.test.dbsaveSets;

import java.util.ArrayList;

public class FaultInfo2DB {

	public FaultInfo2DB() {
		
	}
	
	private static ArrayList<FaultDBItem> faultDBList = new ArrayList<>();
	private static Object _sync = new Object();
	
	public static void addFaultDBItem(FaultDBItem item) {
		synchronized (_sync) {
			if(item.eventtime==0 && item.solvetime==0) return;
			faultDBList.add(item);
		}
	}
	public static FaultDBItem popFaultDBItem() {
		FaultDBItem item = null;
		synchronized(_sync) {
			if(faultDBList.size()>0) {
				item = faultDBList.remove(0);
			}
		}
		return item;
	}
	
	public static FaultDBItem CreateNewItem() {
		FaultDBItem item = new FaultInfo2DB().new FaultDBItem();
		return item;
	}
	
	public class FaultDBItem{
		public FaultDBItem() {
			
		}
		public int sigid;
		public String eventcode;
		public String eventno;
		public Integer eventtime;
		public String eventvalue;
		public Integer solvetime;
		public String eventchildno;
		public String eventcontent;	
	}
}
