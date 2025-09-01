package communicate;

import java.util.HashMap;
import java.util.Map;

public class Remote4GManager {
	private static Map<Integer, Remote4GItem> mapFor4G = new HashMap<Integer, Remote4GItem>();
	
	public static void init() {
		mapFor4G.clear();
	}
	
	public static int addItem(int sigid, String remoteip, String localip) {
		//System.out.println("****************************************************add Remote4GItem to map for id="+sigid);
		Remote4GItem item = new Remote4GItem();
		item.setLocalIP(localip);
		item.setRemoteIP(remoteip);
		mapFor4G.put(Integer.valueOf(sigid), item);
		return 1;
	}
	public static Remote4GItem findItem(int sigid) {
		Remote4GItem item = null;
		//if(mapFor4G.get(Integer.valueOf(sigid)) != null) {
		if(mapFor4G.containsKey(Integer.valueOf(sigid))) {
			//System.out.println("get Remote4GItem from map for id="+sigid);
			//System.out.println("get Remote4GItem from map for item="+mapFor4G.get(Integer.valueOf(sigid)).toString());
			item=mapFor4G.get(Integer.valueOf(sigid));
		}
		return item;
	}
	public static int getAllItems() {
		return mapFor4G.size();
	}
}
