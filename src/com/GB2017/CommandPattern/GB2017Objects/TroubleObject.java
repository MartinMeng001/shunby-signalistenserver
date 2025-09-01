package com.GB2017.CommandPattern.GB2017Objects;

import java.util.ArrayList;
import java.util.List;

import com.GB2017.CommandPattern.BaseClass.GB2017Object;
import com.GB2017.CommandPattern.BaseClass.GB2017Object.ObjectBasicItem;
import com.GB2017.CommandPattern.BaseClass.GB2017Object.ObjectStringItem;
import com.alibaba.fastjson.JSONObject;

public class TroubleObject extends GB2017Object {

	public TroubleObject() {
		super("16.2.", "TroubleObject");
		// TODO Auto-generated constructor stub
	}

	@Override
	public void receive(int type, byte[] value, String name) {
		// TODO Auto-generated method stub
		System.out.println("[GB2017]TroubleObject - "+name+" type="+type);
		
		switch(type) {
		case 5: tempItem.details = value; if(beValid==false)beValid=true; break;	
		}
	}
	@Override
	public void receive(int type, int value, String name) {
		// TODO Auto-generated method stub
		System.out.println("[GB2017]TroubleObject - "+name+" type="+type+" value="+value);
		
		switch(type) {
		case 1: tempItem.index = new ObjectBasicItem(name, value); if(beValid==false)beValid=true; break;	
		case 4: tempItem.action = new ObjectBasicItem(name, value); if(beValid==false)beValid=true; break;
		}
	}
	@Override
	public void receive(int type, int orgvalue, String value, String name) {
		// TODO Auto-generated method stub
		System.out.println("[GB2017]TroubleObject 2- "+name+" type="+type);
		switch(type) {
		case 2: tempItem.type = new ObjectStringItem(name, value, orgvalue); if(beValid==false)beValid=true; break;
		case 3: tempItem.time = new ObjectStringItem(name, value, orgvalue); if(beValid==false)beValid=true; break;
		}
	}
	@Override
	public JSONObject getResult() {
		// TODO Auto-generated method stub
		String info = getTroubleDetails(tempItem.type.orgValue, tempItem.action.value, tempItem.details);
		if(info==null) return null;
		System.out.println("TroubleInfo:"+info);
		if("".equals(info))return null;
		if(tempItem.time==null) return null;
		if(tempItem.time.name==null || tempItem.time.value==null) return null;
		if(tempItem.type.name==null || tempItem.type.value==null) {
			if(tempItem.type.name==null)System.out.println("tempItem.type.name==null");else System.out.println("tempItem.type.name=="+tempItem.type.name);
			if(tempItem.type.name==null)System.out.println("tempItem.type.name==null");
			return null;
		}
		JSONObject ret = new JSONObject();
		ret.put(tempItem.index.name, tempItem.index.value);
		ret.put(tempItem.type.name, tempItem.type.value);
		ret.put(tempItem.action.name, info);
		ret.put(tempItem.time.name, tempItem.time.value);
		System.out.println(ret.toJSONString());
		return super.getResult();
	}
	public String getTroubleValue() {
		return getTroubleDetails(tempItem.type.orgValue, tempItem.action.value, tempItem.details);
	}
	public String getSmsTroubleType() {
		return getSmsTroubleType(tempItem.type.orgValue, tempItem.action.value, tempItem.details);
	}
	protected String getTroubleDetails(int type, int action, byte[] details) {
		if(details==null || details.length!=8) return "";
    	switch(type) {
			case 0x10: return getGreenConfictLightGroups("绿冲突-灯组:", details)+" "+getTroubleActionInfo(action);
			case 0x11: return getGreenConfictLightGroups("红绿冲突-灯组:", details)+" "+getTroubleActionInfo(action);
			case 0x12: return "绿冲突故障恢复";
			case 0x13: return "红绿同亮故障恢复";
			case 0x20: return getGreenConfictLightGroups("红灯熄灭-灯组:", details)+" "+getTroubleActionInfo(action);
			case 0x21: return getGreenConfictLightGroups("黄灯熄灭-灯组:", details)+" "+getTroubleActionInfo(action);
			case 0x22: return getGreenConfictLightGroups("绿灯熄灭-灯组:", details)+" "+getTroubleActionInfo(action);
			case 0x23: return "红灯熄灭恢复";
			case 0x24: return "黄灯熄灭恢复";
			case 0x25: return "绿灯熄灭恢复";
			case 0x30: return getOutputBoardLightGroups(details)+"-"+getTroubleActionInfo(action);
			case 0x31: return "通讯故障恢复";
			case 0x40: return "Type_Fault_Self";
			case 0x41: return "Type_Fault_Detector";
			case 0x42: return "Type_Fault_Relay";
			case 0x43: return "Type_Fault_Memory";
			case 0x44: return "Type_Fault_Clock";
			case 0x45: return "Type_Fault_MotherBoard";
			case 0x46: return "Type_Fault_PhaseBoard";
			case 0x47: return getDetectorTrouble(details)+"-"+getTroubleActionInfo(action);
			case 0x50: return getConfigTrouble(details)+"-"+getTroubleActionInfo(action);
			case 0x70: return "Type_Fault_Response";
			case 0x80: return "电源板灯具火线故障";
			case 0x81: return "电源板灯具火线故障恢复";
			case 0x82: return "外部硬黄闪故障";
			case 0x83: return "外部硬黄闪恢复";
			default: return "TroubleType2_Unknown:"+type;
		}
	}
	protected String getSmsTroubleType(int type, int action, byte[] details) {
		String ret = "";
		if(details==null || details.length!=8) return ret;
    	switch(type) {
			case 0x10: ret = "1007"; break;
			case 0x11: ret = "1007"; break;
			case 0x12: ret = "1007"; break;
			case 0x13: ret = "1008"; break;
			case 0x20: ret = "1004"; break;
			case 0x21: ret = "1005"; break;
			case 0x22: ret = "1006"; break;
			case 0x23: ret = "1004"; break;
			case 0x24: ret = "1005"; break;
			case 0x25: ret = "1006"; break;
			case 0x30: break;
			case 0x31: break;
			case 0x40: break;
			case 0x41: break;
			case 0x42: break;
			case 0x43: break;
			case 0x44: break;
			case 0x45: break;
			case 0x46: break;
			case 0x47: break;
			case 0x50: break;
			case 0x70: break;
			case 0x80: ret = "1002"; break;
			case 0x81: ret = "1002"; break;
			case 0x82: ret = "1003"; break;
			case 0x83: ret = "1003"; break;
			default: break;
		}
    	return ret;
	}
    protected String getTroubleActionInfo(int action) {
    	switch(action) {
	    	case 0x00: return "无故障动作";
	    	case 0x10: return "切换到黄闪";
	    	case 0x11: return "切换到特殊黄闪";
	    	case 0x12: return "切换到硬黄闪";
	    	case 0x20: return "切换到灭灯";
	    	case 0x30: return "切换到全红";
	    	case 0x40: return "切换到本地定周期";
	    	case 0x50: return "切换到本地协调";
	    	default: return "无故障动作";
    	}
    }
    protected String getDetectorTrouble(byte[] details) {
    	String ret = "";
    	if(details==null || details.length!=8) return ret;
    	ret += "检测器"+details[0]+":";
    	switch(details[1]) {
    	case 0x01: ret+="无响应警告"; break;
    	case 0x02: ret+="最大存在告警"; break;
    	case 0x04: ret+="异常计数告警"; break;
    	default: ret+="未知检测器告警"; break;
    	}
    	return ret;
    }
    protected String getConfigTrouble(byte[] details) {
    	if(details==null || details.length!=8) return "";
    	switch(details[0]) {
    	case 0x01: return "运行模式故障";
    	case 0x02: return "方案数据故障";
    	case 0x04: return "屏障数据故障";
    	case 0x08: return "相位配置故障";
    	case 0x10: return "绿信比配置故障";
    	default: return "未知配置故障";
    	}
    }
    protected String getOutputBoardLightGroups(byte[] details) {
    	if(details==null || details.length!=8) return "";
    	String ret = "驱动板冲突:";
    	for(int i=0;i<8;i++) {
    		if(details[i]==0)break;
    		if(i==0)ret+=details[i];
    		else ret+=","+details[i];
    	}
    	return ret;
    }
    protected String getGreenConfictLightGroups(String name, byte[] details) {
    	if(details==null || details.length!=8) return "";
    	String ret = name; //"存在绿冲突的灯组编号:";
    	List<Integer> result = new ArrayList<>();
    	for(int i=0;i<8;i++) {
    		getBitList(i*8+1, details[i], result);
    	}
    	for(int i=0;i<result.size();i++) {
    		if(i==(result.size()-1)) ret+=result.get(i);
    		else ret+=result.get(i)+"-";
    	}
    	return ret;
    }
    protected void getBitList(int beginidx, Byte ch, List<Integer> result) {
    	if(result==null) return;
    	for(int i=0;i<8;i++) {
    		if((ch&(1<<i))!=0) {
    			result.add(i+beginidx);
    		}
    	}
    }
	private TroubleItem tempItem = new TroubleItem();
	public class TroubleItem{
		ObjectBasicItem index;
		ObjectStringItem type;
		ObjectBasicItem action;
		byte[] details;
		ObjectStringItem time;
	}
}
