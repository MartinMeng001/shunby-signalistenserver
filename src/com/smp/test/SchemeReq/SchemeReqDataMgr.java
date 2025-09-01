package com.smp.test.SchemeReq;

import java.util.ArrayList;
import java.util.List;

public class SchemeReqDataMgr {
	private List<SchemeReqDataItem> buffer = new ArrayList<>();
	
	public SchemeReqDataMgr() {
		buffer.clear();
	}
	public void addSchemeReqItem(String ip, String type) {
		SchemeReqDataItem item = new SchemeReqDataItem();
		item.dstIP = ip;
		item.mode = "";
		item.type=0;
		if("5U".equals(type))item.type = 1;
		else if("4U".equals(type))item.type=2;
		buffer.add(item);
		if(buffer.size()>1000) {
			System.out.println("ALARM::::::SchemeReqDataMgr size is over 1000");
		}
	}
	public void addSchemeReqItem(SchemeReqDataItem item) {
		buffer.add(item);
		if(buffer.size()>1000) {
			System.out.println("ALARM::::::SchemeReqDataMgr size is over 1000");
		}
	}
	public SchemeReqDataItem getSchemeReqItem() {
		if(buffer.size()==0) return null;
		return buffer.remove(0);
	}
}
