package com.smp.test.dbsaveSets;

import java.util.ArrayList;

public class GreenLosingPhaseInfo {
	public GreenLosingPhaseInfo() {
		
	}
	
	private static ArrayList<GreenLosingPhaseInfoItem> greenLosingPhaseList = new ArrayList<>();
	private static Object _sync = new Object();
	
	public static void addGreenLosingPhaseInfoItem(GreenLosingPhaseInfoItem item) {
		synchronized(_sync) {
			greenLosingPhaseList.add(item);
		}
	}
	
	public static GreenLosingPhaseInfoItem popGreenLosingPhaseInfoItem() {
		GreenLosingPhaseInfoItem item = null;
		synchronized(_sync) {
			if(greenLosingPhaseList.size()>0) {
				item = greenLosingPhaseList.remove(0);
			}
		}
		return item;
	}
	
	public static GreenLosingPhaseInfoItem createNewItem() {
		return new GreenLosingPhaseInfo().new GreenLosingPhaseInfoItem();
	}
	
	public class GreenLosingPhaseInfoItem{
		public GreenLosingPhaseInfoItem() {
			
		}
		public Integer crossid;
		public Integer ctrlmode;
		public Integer schemeid;
		public String phases;
	}
}
