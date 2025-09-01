package com.GB2017.MediatorPattern.BaseClass;

import java.util.HashMap;
import java.util.Map;

import com.GB2017.CommandPattern.BaseClass.GB2017Object;

public class GB2017Mediator {
	public Map<String, GB2017Object> gb2017Objects = new HashMap<>();
	public GB2017Mediator(String name) {
		this.nameMediator = name;
	}
	public void initMediator() {

	}
	public void sendMessage(String oidObj, int type, byte[] value, String name) {
		if(gb2017Objects.containsKey(oidObj)) {
			//System.out.println("[GB2017]found oid - "+oidObj);
			gb2017Objects.get(oidObj).receive(type, value, name);
		}
	}
	public void sendMessage(String oidObj, int type, int value, String name) {
		if(gb2017Objects.containsKey(oidObj)) {
			//System.out.println("[GB2017]found oid - "+oidObj);
			gb2017Objects.get(oidObj).receive(type, value, name);
		}
	}
	public void sendMessage(String oidObj, int type, int index, int value) {
		if(gb2017Objects.containsKey(oidObj)) {
			//System.out.println("[GB2017]found oid - "+oidObj);
			gb2017Objects.get(oidObj).receive(type, index, value);
		}
	}
	public void sendMessage(String oidObj, int type, String value, String name, int orgValue) {
		if(gb2017Objects.containsKey(oidObj)) {
			//System.out.println("[GB2017]found oid - "+oidObj);
			gb2017Objects.get(oidObj).receive(type, orgValue, value, name);
		}
	}
	private String nameMediator = null;
}
