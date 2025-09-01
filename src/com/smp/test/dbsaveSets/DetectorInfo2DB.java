package com.smp.test.dbsaveSets;

import java.util.ArrayList;

public class DetectorInfo2DB {
	public DetectorInfo2DB() {
		
	}
	
	private static ArrayList<DetectorDBItem> detectorDBList = new ArrayList<>();
	private static Object _sync = new Object();
	
	public static void addDetectorInfoDBItem(DetectorDBItem item) {
		synchronized(_sync) {
			detectorDBList.add(item);
		}
	}
	public static DetectorDBItem popDetectorInfoDBItem() {
		DetectorDBItem item = null;
		synchronized(_sync) {
			if(detectorDBList.size()>0)
				item = detectorDBList.remove(0);
		}
		return item;
	}
	public static DetectorDBItem createNewItem() {
		return new DetectorInfo2DB().new DetectorDBItem();
	}
	
	public class DetectorDBItem{
		public DetectorDBItem() {
			
		}
		public String sigip;
		public Integer time;
		public Integer speed;
		public Integer flow;
		public Integer occupancy;
		public Integer density;
		public Integer vehicleLength;
		public Integer vehicleTimespan;
		public Integer vehicleBig;
		public Integer vehicleMiddle;
		public Integer vehicleSmall;
		public Integer detectorno;
		public Integer queueLength;
		public Integer isQueueLength;
	}
}
