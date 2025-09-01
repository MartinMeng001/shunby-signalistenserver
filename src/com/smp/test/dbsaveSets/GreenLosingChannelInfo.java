package com.smp.test.dbsaveSets;

import java.util.ArrayList;
import java.util.Date;

public class GreenLosingChannelInfo {
	public GreenLosingChannelInfo() {
		
	}
	private static ArrayList<GreenLosingChannelItem> greenChannelList = new ArrayList<>();
	private static ArrayList<GreenLosingChannelItemBasicV2> greenChannelListV2 = new ArrayList<>();
	private static Object _sync = new Object();
	
	public static void addGreenLosingInfoDBItem(GreenLosingChannelItem item) {
		synchronized(_sync) {
			greenChannelList.add(item);
		}
	}
	public static void addGreenLosingInfoDBItemV2(GreenLosingChannelItemBasicV2 item) {
		synchronized(_sync) {
			greenChannelListV2.add(item);
		}
	}
	
	public static GreenLosingChannelItem popGreenLosingInfoDBItem() {
		GreenLosingChannelItem item = null;
		synchronized(_sync) {
			if(greenChannelList.size()>0) {
				item = greenChannelList.remove(0);
			}
		}
		return item;
	}
	public static GreenLosingChannelItemBasicV2 popGreenLosingInfoDBItemV2() {
		GreenLosingChannelItemBasicV2 item = null;
		synchronized(_sync) {
			if(greenChannelListV2.size()>0) {
				item = greenChannelListV2.remove(0);
			}
		}
		return item;
	}
	
	public static GreenLosingChannelItem createNewItem() {
		return new GreenLosingChannelInfo().new GreenLosingChannelItem();
	}
	public static GreenLosingChannelItemBasicV2 createNewItemV2() {
		return new GreenLosingChannelInfo().new GreenLosingChannelItemBasicV2();
	}
	
	public class GreenLosingChannelItem{
		public GreenLosingChannelItem() {
			
		}
		public Integer crossid;
		public Integer ctrlmode;
		public Integer schemeid;
		public Integer phaseid;
		public String eastchans;
		public String westchans;
		public String southchans;
		public String northchans;
	}
	public class GreenLosingChannelItemBasicV2{
		public Integer crossid;
		public Integer greentime;
		public Integer greenlosingtime;
		public Integer greenratio;
		public Integer period;
		public String channel;
		public Date greenlosingOntime;
		public GreenLosingChannelItemExtendV2 extendV2 = new GreenLosingChannelItemExtendV2();
	}
	public class GreenLosingChannelItemExtendV2{
		public String schedule;
		public Integer dayplan;
		public String controlmode;
		public Integer scheme;
		public Integer stage;
	}
}
