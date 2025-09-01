package com.smp.test.dbsaveSets;

import java.util.ArrayList;
import java.util.Date;

public class RemoteInfo2DB {
	public RemoteInfo2DB() {
		
	}
	
	public static ArrayList<RemoteInfoItem> remoteInfoList = new ArrayList<>();
	private static Object _sync = new Object();
	
	public static void addRemoteInfoDBItem(RemoteInfoItem item) {
		synchronized(_sync) {
			remoteInfoList.add(item);
		}
	}
	
	public static RemoteInfoItem popRemoteInfoDBItem() {
		RemoteInfoItem item = null;
		synchronized(_sync) {
			if(remoteInfoList.size()>0) {
				item = remoteInfoList.remove(0);
			}
		}
		return item;
	}
	
	public static RemoteInfoItem createNewItem() {
		return new RemoteInfo2DB().new RemoteInfoItem();
	}
	
	public class RemoteInfoItem{
		public RemoteInfoItem() {
			
		}
		public Date infotime;
		public String message;
		public String remoteID;
	}
}
