package com.smp2.collections;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class FnSingleSubScription {
	private Map<String, SubScriptionItem> subScriptionMap = new HashMap<>();
		
	public FnSingleSubScription() {
		subScriptionMap.clear();
	}
	
	public void updateItem(String ip) {
		//if(subScriptionMap.containsKey(ip)==false) {
			SubScriptionItem item = new SubScriptionItem();
			item.setSignalIP(ip);
			subScriptionMap.put(ip, item);
//		}else {
//			subScriptionMap.get(ip).setSignalIP(ip);
//		}
	}
	public void updateItem(String ip, String type) {
		if(subScriptionMap.containsKey(ip)==false) {
			SubScriptionItem item = new SubScriptionItem();
			item.setSignalIP(ip, type);
			subScriptionMap.put(ip, item);
		}else {
			subScriptionMap.get(ip).setSignalIP(ip);
		}
	}
	
	public boolean getValidTypeItem(String ip, String type) {
		if(subScriptionMap.containsKey(ip)==false) return false;
		if(subScriptionMap.get(ip).checkTimeOvertime()==false) return false;
		if(type.equals(subScriptionMap.get(ip).getSubScriptionType())) return false;
		return true;
	}
	
	public ArrayList<String> getSubScriptionTitles(){
		ArrayList<String> ret = new ArrayList<>();
		for(Map.Entry<String, SubScriptionItem> item : subScriptionMap.entrySet()) {
			if("".equals(item.getValue().getSubScriptionTitle())==false) {
				if("".equals(item.getValue().getSubScriptionType()))
					ret.add(item.getValue().getSubScriptionTitle());
			}
		}
		return ret;
	}
}
