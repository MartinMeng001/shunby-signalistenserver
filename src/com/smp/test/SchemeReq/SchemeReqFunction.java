package com.smp.test.SchemeReq;

public class SchemeReqFunction {
	private static Object _sync = new Object();
	private static SchemeReqDataMgr schemeDataMgr = new SchemeReqDataMgr();
	
	public static void addSchemeReqDataItem(String ip, String type) {
		synchronized(_sync) {
			schemeDataMgr.addSchemeReqItem(ip, type);
		}
	}
	public static SchemeReqDataItem getSchemeReqDataItem() {
		synchronized(_sync) {
			return schemeDataMgr.getSchemeReqItem();
		}
	}
}
