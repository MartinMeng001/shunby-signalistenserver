package com.smp.test;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class MsgMessage {
    public String content;
    public Date contenttime;
    public String crossname;
    public String troubleinfo;
    public String restoreinfo;
    public String infoID;
    public String templateCode;
    public List<String> titleSufix = new ArrayList<>();
    public List<String> phoneNumberList;
    
    public String getDataAsJsonFmt() {
    	String ret="";
    	return ret;
    }
    
    public String getDataAsStringFmt() {
    	String ret="";
    	return ret;
    }
    public void setPhoneNumberList(List<String> phonenumbers) {
    	if(phoneNumberList==null) phoneNumberList= new ArrayList<String>();
    	phoneNumberList.clear();
    	if(phonenumbers == null) return;
    	for(int i=0;i<phonenumbers.size();i++) {
    		phoneNumberList.add(phonenumbers.get(i));
    	}
    }
//    public boolean hasRobotsNumber() {
//    	if(phoneNumberList==null) return false;
//    	// 检查是否包含"100"
//        boolean found = phoneNumberList.contains("100");
//        
//        // 删除所有"100"
//        phoneNumberList.removeIf(s -> "100".equals(s));
//        
//        return found;
//    }
    public boolean hasRobotsNumber() {
        if(phoneNumberList==null) return false;
        
        // 检查是否包含"100"到"120"之间的字符串
        boolean found = false;
        titleSufix.clear();
        for(String number : phoneNumberList) {
            try {
                int num = Integer.parseInt(number);
                if(num >= 100 && num <= 120) {
                	titleSufix.add(number);
                    found = true;
                    continue;
                }
            } catch(NumberFormatException e) {
                // 跳过非数字的字符串
                continue;
            }
        }
        
        // 删除所有"100"到"120"之间的字符串
        phoneNumberList.removeIf(s -> {
            try {
                int num = Integer.parseInt(s);
                return num >= 100 && num <= 120;
            } catch(NumberFormatException e) {
                return false;
            }
        });
        
        return found;
    }
    @Override
    public boolean equals(Object obj) {
    	if(obj==null) return false;
    	if(this == obj) return true;
    	if(obj instanceof MsgMessage) {
    		MsgMessage msg = (MsgMessage)obj;
    		if(this.content==null) {
    			if(msg.content!=null) return false;
    		}else if(this.content.equals(msg.content)==false)return false;
    		if(this.crossname==null) {
    			if(msg.crossname!=null) return false;
    		}else if(this.crossname.equals(msg.crossname)==false)return false;
    		if(this.troubleinfo==null) {
    			if(msg.troubleinfo!=null) return false;
    		}else if(this.troubleinfo.equals(msg.troubleinfo)==false)return false;
    		if(this.restoreinfo==null) {
    			if(msg.restoreinfo!=null) return false;
    		}else if(this.restoreinfo.equals(msg.restoreinfo)==false)return false;
    		if(this.infoID==null) {
    			if(msg.infoID!=null) return false;
    		}else if(this.infoID.equals(msg.infoID)==false)return false;
    		return true;
    	}
    	return false;
    }
}
