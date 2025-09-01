package com.GB2017.CommandPattern.GB2017Objects;

import com.GB2017.CommandPattern.BaseClass.GB2017Object;
import com.alibaba.fastjson.JSONObject;

public class AlarmObject extends GB2017Object {

	public AlarmObject() {
		super("15.2.", "AlarmObject");
	}
	
	@Override
	public void receive(int type, int value, String name) {
		// TODO Auto-generated method stub
		//System.out.println("[GB2017]AlarmObject - "+name+" type="+type);
		
		switch(type) {
		case 0: Counts = value; break;
		case 1: tempItem.index = new ObjectBasicItem(name, value); if(beValid==false)beValid=true; break;	
		case 3: tempItem.value = new ObjectBasicItem(name, value); if(beValid==false)beValid=true; break;
		}
	}
	@Override
	public void receive(int type, int orgvalue, String value, String name) {
		// TODO Auto-generated method stub
		//System.out.println("[GB2017]AlarmObject 2- "+name+" type="+type);
		switch(type) {
		case 2: tempItem.type = new ObjectStringItem(name, value, orgvalue); if(beValid==false)beValid=true; break;
		case 4: tempItem.time = new ObjectStringItem(name, value, orgvalue); if(beValid==false)beValid=true; break;
		}
	}
	@Override
	public void parse() {
		// TODO Auto-generated method stub
		super.parse();
	}
	@Override
	public JSONObject getResult() {
		// TODO Auto-generated method stub
		String info = getAlarmResult(tempItem.type.orgValue, tempItem.value.value);
		if(info==null) return null;
		JSONObject ret = new JSONObject();
		ret.put(tempItem.index.name, tempItem.index.value);
		ret.put(tempItem.type.name, tempItem.type.value);
		ret.put(tempItem.value.name, info);
		ret.put(tempItem.time.name, tempItem.time.value);
		System.out.println(ret.toJSONString());
		return ret;
	}
	public int getAlarmType() {
		return tempItem.type.orgValue;
	}
    public String getAlarmValue() {
    	return getAlarmResult(tempItem.type.orgValue, tempItem.value.value);
    }
	protected String getAlarmEnvironmentInfo(int alarmValue){
        if(alarmValue==0x10) return "电压异常";
        if(alarmValue==0x11) return "电压过高";
        if(alarmValue==0x12) return "电压过低";
        if(alarmValue==0x13) return "断电";
        if(alarmValue==0x20) return "温度异常";
        if(alarmValue==0x21) return "温度过高";
        if(alarmValue==0x22) return "温度过低";
        if(alarmValue==0x30) return "湿度异常";
        if(alarmValue==0x31) return "湿度过高";
        if(alarmValue==0x32) return "湿度过低";
        if(alarmValue==0x40) return "烟雾报警";
        if(alarmValue==0x50) return "震动报警";
        if(alarmValue==0x60) return "水浸报警";
        if(alarmValue==0x70) return "开关门报警";
        if(alarmValue==0x71) return "前门打开报警";
        if(alarmValue==0x72) return "后门打开报警";
        if(alarmValue==0x74) return "左侧门打开报警";
        if(alarmValue==0x78) return "右侧门打开报警";
        if(alarmValue==0x79) return "前门关闭报警";
        if(alarmValue==0x7A) return "后门关闭报警";
        if(alarmValue==0x7B) return "左侧门关闭报警";
        if(alarmValue==0x7C) return "右侧门关闭报警";
        if(alarmValue==255) return "黄闪报警";
        return "";
    }
	public String getSmsAlarmType(){
		int alarmValue = tempItem.value.value;
		String ret = "";
        if(alarmValue==0x10);
        else if(alarmValue==0x11);
        else if(alarmValue==0x12);
        else if(alarmValue==0x13);
        else if(alarmValue==0x20);
        else if(alarmValue==0x21);
        else if(alarmValue==0x22);
        else if(alarmValue==0x30);
        else if(alarmValue==0x31);
        else if(alarmValue==0x32);
        else if(alarmValue==0x40);
        else if(alarmValue==0x50);
        else if(alarmValue==0x60);
        else if(alarmValue==0x70);
        else if(alarmValue==0x71)ret = "2001";
        else if(alarmValue==0x72)ret = "2001";
        else if(alarmValue==0x74)ret = "2002";
        else if(alarmValue==0x78)ret = "2002";
        else if(alarmValue==0x79)ret = "2001";
        else if(alarmValue==0x7A)ret = "2001";
        else if(alarmValue==0x7B)ret = "2002";
        else if(alarmValue==0x7C)ret = "2002";
        else if(alarmValue==255);
        return ret;
    }
    protected String getColorByValue(int value){
        if(value==1) return "red";
        if(value==2) return "yellow";
        if(value==0) return "green";
        return "";
    }
    protected String getAlarmDeviceInfo(int alarmType, int alarmValue) {
        if (alarmValue >= 1 && alarmValue <= 10) return "AlarmByControlBoard";
        if (alarmValue >= 11 && alarmValue <= 40) {
            String ret = String.format("AlarmByPhaseBoard:%d", alarmValue - 10);
            return ret;
        }
        if (alarmValue >= 41 && alarmValue <= 60) {
            String ret = String.format("AlarmByDetectBoard:%d", alarmValue - 40);
            return ret;
        }
        return "";
    }
    protected String getAlarmLightInfo(int alarmType, int alarmValue){
        int lightGroup = (alarmValue/3)+1;
        int lightColor = alarmValue%3;
        String ret = String.format("灯组%d %s报警", lightGroup, getColorByValue(lightColor));
        return ret;
    }
    protected String getAlarmResult(int alarmType, int alarmValue) {
        switch (alarmType){
	        case 0x10:
	            return getAlarmLightInfo(alarmType, alarmValue);
	        case 0x30:
	        	String ret = String.format("检测器%d报警", alarmValue);
	            return ret;
	        case 0x40:
	            return getAlarmDeviceInfo(alarmType, alarmValue);
	        case 0x60:
	            return getAlarmEnvironmentInfo(alarmValue);
	    }
        return null;
    }

	private AlarmItem tempItem = new AlarmItem();
	private int Counts;

	public class AlarmItem{
		ObjectBasicItem index;
		ObjectStringItem type;
		ObjectBasicItem value;
		ObjectBasicItem counts;
		ObjectStringItem time;
	}
}
