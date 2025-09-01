package com.GB2017.CommandPattern.BaseClass;

import com.alibaba.fastjson.JSONObject;

public class GB2017Object {
	public GB2017Object(String oidObj, String name) {
		this.oidObject = oidObj;
		this.name = name;
	}
	public void receive(int type, byte[] value, String name) {
		
	}
	public void receive(int type, int value, String name) {
		
	}
	public void receive(int type, int orgvalue, String value, String name) {
		
	}
	public void receive(int type, int index, int value) {
		
	}
	public void parse() {
		
	}
	public JSONObject getResult() {
		return null;
	}
	public boolean isValid(String oid) {
		if(oid == null) return false;
		if(oid.contains(this.oidObject)) return true;
		return false;
	}
	
	public boolean isBeValid() {
		return beValid;
	}

	private String oidObject = null;
	private String name = null;
	protected boolean beValid = false;
	public class ObjectBasicItem{
		public int value;
		public String name;
		public ObjectBasicItem(String name, int value) {
			this.name = name;
			this.value = value;
		}
	}
	public class ObjectStringItem{
		public String value;
		public int orgValue;
		public String name;
		public ObjectStringItem(String name, String value, int orgValue) {
			this.name = name;
			this.value = value;
			this.orgValue = orgValue;
		}
	}
	public class ObjectArrayItem{
		public int value;
		public int idx;
		public ObjectArrayItem(int index, int value) {
			this.idx = index;
			this.value = value;
		}
	}
}
