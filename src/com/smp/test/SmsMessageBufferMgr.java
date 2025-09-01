/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.smp.test;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import serverInfo.ServerInfo;
import communicate.CommunicateListenAction;
/**
 *
 * @author Martin Meng
 */
public class SmsMessageBufferMgr {
    private List<MsgMessage> buffer = new ArrayList<MsgMessage>();
    private List<MsgMessage> buffer_history = new ArrayList<MsgMessage>();//zx--20210219
    private TimeEventFilter offlineEventFilter = null;
    private TimeEventFilter2 filterMethod=null;
    private MsgMessage latestMsg=new MsgMessage();
    private int allowFilter = 1;
    
    public SmsMessageBufferMgr() {
    	offlineEventFilter = new TimeEventFilter("信号机大面积离线");
    	filterMethod = new TimeEventFilter2();
    	try {
    		allowFilter = ServerInfo.getSmsIntervalFilter();
    		String delay = ServerInfo.getSameSmsInterval();
    		filterMethod.setTimeIntervalThreshold(Integer.parseInt(delay));
    	}catch(Exception e) {
    		e.printStackTrace();
    	}
    }
    
    public void setSmsMessage2(String msg){
        //if(ignoredMsg(msg)) return;
    	
        MsgMessage msgitem=new MsgMessage();
        msgitem.content=msg;
        msgitem.contenttime=new Date();
        if(filterMethod.setNewEventItem(msgitem)==false && allowFilter==1) {
        	System.out.println("在规定时间间隔内不重复发送相同短信");
        	return;
        }
        buffer.add(msgitem);
        latestMsg.content=msg;
        latestMsg.contenttime=new Date();
    }
    public void setSmsMessage4(String msg, List<String> phonenumbers) {
        MsgMessage msgitem=new MsgMessage();
        msgitem.content=msg;
        msgitem.setPhoneNumberList(phonenumbers);
        msgitem.contenttime=new Date();
        if(filterMethod.setNewEventItem(msgitem)==false && allowFilter==1) {
        	System.out.println("在规定时间间隔内不重复发送相同短信");
        	return;
        }
        buffer.add(msgitem);
        latestMsg.content=msg;
        latestMsg.contenttime=new Date();
    }
    public void setSmsMessage3(String msg, String restoremsg,  String crossname, String info) {
        MsgMessage msgitem=new MsgMessage();
        msgitem.content=msg;
        msgitem.contenttime=new Date();
        msgitem.crossname=crossname;
        msgitem.troubleinfo=msg;
        msgitem.restoreinfo=restoremsg;
        msgitem.infoID = info;
        if(filterMethod.setNewEventItem(msgitem)==false && allowFilter==1) {
        	System.out.println("在规定时间间隔内不重复发送相同短信");
        	return;
        }
        buffer.add(msgitem);
        latestMsg.content=msg;
        latestMsg.contenttime=new Date();
    }
    public void setSmsMessage5(String msg, String restoremsg,  String troublemsg, String crossname, String info, List<String> phonenumbers, String templateCode) {
        MsgMessage msgitem=new MsgMessage();
        msgitem.content=msg;
        msgitem.setPhoneNumberList(phonenumbers);
        msgitem.contenttime=new Date();
        msgitem.crossname=crossname;
        msgitem.troubleinfo=troublemsg;
        msgitem.restoreinfo=restoremsg;
        msgitem.infoID = info;
        msgitem.templateCode = templateCode;
        if(filterMethod.setNewEventItem(msgitem)==false && allowFilter==1) {
        	System.out.println("在规定时间间隔内不重复发送相同短信");
        	return;
        }
        buffer.add(msgitem);
        latestMsg.content=msg;
        latestMsg.contenttime=new Date();
    }
    public void setSmsMessage(String msg, String crossname){
    	String fmtmsg = "";
    	if(msg.trim().isEmpty()) return;	// 
    	if(crossname == "")
    		fmtmsg=String.format(" %s ", msg);
    	else
    		fmtmsg=String.format("%s:%s ", crossname, msg);
        
        setSmsMessage2(fmtmsg);
    }
    public void setSmsMessage(String msg, String crossname, List<String> phonenumbers, int type) {	// type=0 恢复，type=1 故障，type=2管控
    	String fmtmsg = "";
    	if(msg.trim().isEmpty()) return;	// 
    	if(crossname == "")
    		fmtmsg=String.format(" %s ", msg);
    	else
    		fmtmsg=String.format("%s:%s ", crossname, msg);
        
        //setSmsMessage4(fmtmsg, phonenumbers);
    	switch(type) {
    	case 0: setSmsMessage5(fmtmsg, msg, null, crossname, null, phonenumbers, "2"); break;
    	case 1: setSmsMessage5(fmtmsg, null, msg, crossname, null, phonenumbers, "1"); break;
    	case 2: setSmsMessage5(fmtmsg, null, msg, crossname, null, phonenumbers, "3"); break;
    	}
    }
    public void setSmsOfflineMessage(String msg, String crossname) {
    	String fmtmsg = "";
    	if(msg.trim().isEmpty()) return;	// 
    	if(crossname == "")
    		fmtmsg=String.format(" %s ", msg);
    	else
    		fmtmsg=String.format("%s:%s ", crossname, msg);
        
        MsgMessage msgitem=new MsgMessage();
        msgitem.content=fmtmsg;
        msgitem.contenttime=new Date();
        //buffer.add(msgitem);
        
    	offlineEventFilter.setNewEventItem(msgitem);
    }
    public MsgMessage getSmsMessage(){//zx--20210219  �޸ĺ���
    	List<MsgMessage> offlineevent = offlineEventFilter.getEventList(new Date());
    	if(offlineevent != null) {
    		for(int i=0;i<offlineevent.size();i++) {
    			buffer.add(offlineevent.get(i));
    		}
    		offlineevent.clear();
    	}
        if(buffer.size()>0){
        	//buffer_history.add(buffer.get(0));//zx-- ��Ӹ���
        	System.out.println("SmsMessageBufferMgr buffer.size() = "+ buffer.size());
            return buffer.remove(0);
        }
        return null;
    }
    
    protected boolean ignoredMsg(String msg){//zx--20210219  �޸ĺ���
        if(latestMsg.contenttime==null) return false;
        Date now=new Date();
        /*long diff=(now.getTime()-latestMsg.contenttime.getTime())/1000;
        if(diff>120) return false;
        if(latestMsg.content.equals(msg)) return true;
        return false;*/
        int interval_min = Integer.parseInt(ServerInfo.getSameSmsInterval());
        boolean bIgnore = false;
        for(int i = 0; i < buffer_history.size(); i++) {
        	MsgMessage msgitem = buffer_history.get(i);
        	long diff=(now.getTime()-msgitem.contenttime.getTime())/1000;
        	if(msgitem.content.equals(msg) && diff<=interval_min*60) {
        		bIgnore = true;
        		break;
        	}
        }
        if(buffer_history.size() > 0) {
        	MsgMessage msgitem = buffer_history.get(0);
        	long diff=(now.getTime()-msgitem.contenttime.getTime())/1000;
        	if(diff>interval_min*60) {
        		buffer_history.remove(0);
        	}
        }
        return bIgnore;
    }
}
