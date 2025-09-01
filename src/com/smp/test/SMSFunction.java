/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.smp.test;

import communicate.CommunicateListenAction;
import dataServer.mqtt.MqttDataPublisher;
import java.io.UnsupportedEncodingException;
import java.text.SimpleDateFormat;
import java.util.List;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;

import serverInfo.ServerInfo;
/**
 *
 * @author Martin Meng
 */
public class SMSFunction {
    private static int smsMode = ServerInfo.getSmsMode();
    public static void sendSmsInfo() throws Exception {
    	MsgMessage info = getSmsInfoItem();
    	if(info==null) return;	
    	if(ServerInfo.getSMSTimeValidCheck()==false) return;
     	if(info.hasRobotsNumber())	// 这句话可以设定机器人发送哪些短信，不加这句话，则可以把信息发给所有人;不需要进入短信发送流程，所以这里要放在前面
    		try2sendRobotInfoByMqtt(info);	// 放在这里会发送所有信息给机器人        	
    	switch(smsMode) {
    	case 1:
    		try2sendOneSms(info);
    		break;
    	case 2:
    		try2sendOneSmsByMqtt(info);
    		break;
    	default:
    		//CommunicateListenAction.smsMessageBuffer.getSmsMessage();
    		break;
    	}
   	
    }
	public static void try2sendOneSmsByMqtt() throws Exception {
        String[] phonenumlist=ServerInfo.getSmsReceiverList();
        if(phonenumlist==null)return;
        //String msginfo = getSmsInfoByJson(phonenumlist);
        String msginfo = getSmsInfoByString(phonenumlist);
        if(msginfo==null) return;
        MqttV3Sender.sendSmsInfoByMqtt(msginfo);
	}
	public static void try2sendOneSmsByMqtt(MsgMessage msgitem) throws Exception {
		if(msgitem==null) {
			System.out.println("[AliYun]msgitem==null");
			return;
		}
        List<String> phonenumlist=msgitem.phoneNumberList;
        if(phonenumlist==null) {
        	System.out.println("[AliYun]phonenumlist==null");
        	return;
        }
        //String msginfo = getSmsInfoByJson(phonenumlist);
        String msginfo = getSmsInfoByString(phonenumlist, msgitem);
        if(msginfo==null) {
        	System.out.println("[AliYun]msginfo==null");
        	return;
        }
        System.out.println("[AliYun]msginfo="+msginfo);
        //MqttV3Sender.sendSmsInfoByMqtt(msginfo);
        MqttDataPublisher.addAliYunSmsItem(msginfo, false);
	}
	public static void try2sendRobotInfoByMqtt(MsgMessage msgitem) throws Exception {
		if(msgitem==null) {
			System.out.println("[Robot]msgitem==null");
			return;
		}
        //String msginfo = getSmsInfoByJson(phonenumlist);
		
        String msginfo = formatMessageItem(msgitem);//getSmsInfoByString(phonenumlist, msgitem);
        if(msginfo==null) {
        	System.out.println("[Robot]msginfo==null");
        	return;
        }
        System.out.println("[Robot]msginfo="+msginfo+" to "+msgitem.titleSufix);
        //MqttV3Sender.sendSmsInfoByMqtt(msginfo);
        MqttDataPublisher.addRobotSmsItem(msginfo, msgitem.titleSufix,false);
	}
	
    public static void try2sendOneSms(){
        String msgready=getSmsInfo();
        if(msgready==null) return;
        String[] phonenumlist=ServerInfo.getSmsReceiverList();
        if(phonenumlist==null)return;
        String url=getServerUrl();
        if(url==null) return;        
        for(int i=0;i<phonenumlist.length;i++){
            String data=getSmsInfoUrl(msgready, phonenumlist[i]);
            if(data==null)return;
            HttpRequestTest.sendGet(url, data);
        }
    }
    public static void try2sendOneSms(MsgMessage msgitem) {
    	if(msgitem==null) return;
    	String msgready = formatMessageItem(msgitem);
    	List<String> phonenumberlist = msgitem.phoneNumberList;
        String url=getServerUrl();
        if(url==null) return;        
        for(int i=0;i<phonenumberlist.size();i++){
            String data=getSmsInfoUrl(msgready, phonenumberlist.get(i));
            if(data==null)return;
            HttpRequestTest.sendGet(url, data);
        }
    }
    protected static MsgMessage getSmsInfoItem() {
        MsgMessage msgitem = CommunicateListenAction.smsMessageBuffer.getSmsMessage();
        return msgitem;
//        if(msgitem!=null) return formatMessageItem(msgitem);
//        return null;
    }
    protected static String getSmsInfo(){
        MsgMessage msgitem = CommunicateListenAction.smsMessageBuffer.getSmsMessage();
        if(msgitem!=null) return formatMessageItem(msgitem);
        return null;
    }
    protected static String getSmsInfoByJson(String[] phonenumberlist) throws Exception {
    	MsgMessage msgitem = CommunicateListenAction.smsMessageBuffer.getSmsMessage();
    	if(msgitem!=null) return formatMessageItemJson(phonenumberlist, msgitem);
    	return null;
    }
    protected static String getSmsInfoByString(String[] phonenumberlist) throws Exception {
    	MsgMessage msgitem = CommunicateListenAction.smsMessageBuffer.getSmsMessage();
    	if(msgitem!=null) return formatMessageItemString(phonenumberlist, msgitem);
    	return null;
    }
    protected static String getSmsInfoByString(List<String> phonenumberlist) throws Exception {
    	MsgMessage msgitem = CommunicateListenAction.smsMessageBuffer.getSmsMessage();
    	if(msgitem!=null) return formatMessageItemString(phonenumberlist, msgitem);
    	return null;
    }
    protected static String getSmsInfoByString(List<String> phonenumberlist, MsgMessage msgitem) throws Exception {
    	//MsgMessage msgitem = CommunicateListenAction.smsMessageBuffer.getSmsMessage();
    	if(msgitem!=null) return formatMessageItemString(phonenumberlist, msgitem);
    	return null;
    }
    protected static String formatMessageItemJson(String[] phonenumberlist, MsgMessage item) throws Exception {
    	JSONObject jsonobj = new JSONObject();
    	// phone numbers
//    	JSONArray phoneArray = new JSONArray();
//    	for(String phone : phonenumberlist) {
//    		phoneArray.add(phone);
//    	}
    	String phonenums="";
    	for(int i=0;i<phonenumberlist.length;i++) {
    		if(i == (phonenumberlist.length-1)) phonenums += (phonenumberlist[i]);
    		else phonenums += (phonenumberlist[i]+",");
    	}
    	jsonobj.put("phonenumber", phonenums);
    	// content
    	JSONObject nameobj = new JSONObject(); nameobj.put("type", "01"); nameobj.put("content", item.crossname==null? "":item.crossname);
    	JSONObject troubleobj = new JSONObject(); troubleobj.put("type", "02"); troubleobj.put("content", item.troubleinfo==null?"":item.troubleinfo);
    	JSONObject restoreobj = new JSONObject(); restoreobj.put("type", "03"); restoreobj.put("content", item.restoreinfo==null?"":item.restoreinfo);
        SimpleDateFormat sdf=new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String timestr=sdf.format(item.contenttime);
    	JSONObject timeobj = new JSONObject(); timeobj.put("type", "04"); timeobj.put("content", timestr==null?"":timestr);
    	JSONObject infoIdobj = new JSONObject(); infoIdobj.put("type", "10"); infoIdobj.put("content", item.infoID==null?"":item.infoID);
    	JSONObject templateobj = new JSONObject(); infoIdobj.put("type", "12"); infoIdobj.put("content", item.templateCode==null?"":item.templateCode);
    	JSONArray contentArray = new JSONArray();
    	contentArray.add(nameobj); contentArray.add(troubleobj); contentArray.add(restoreobj); contentArray.add(timeobj); contentArray.add(infoIdobj);
    	contentArray.add(templateobj);
    	jsonobj.put("content", contentArray);
    	String ret = "\"json-UTF\":"+jsonobj.toString();
    	return ret;
    }
    protected static String formatMessageItemString(String[] phonenumberlist, MsgMessage item) throws Exception {
    	String ret = "\"string-UTF\":\r\n";
    	// phone numbers
    	ret += "00\t";
    	for(int i=0;i<phonenumberlist.length;i++) {
    		if(i == (phonenumberlist.length-1)) ret += (phonenumberlist[i]+"\r\n");
    		else ret += (phonenumberlist[i]+",");
    	}
    	ret += "01\t"; ret += item.crossname==null? "":item.crossname; ret += "\r\n";
    	ret += "02\t"; ret += item.troubleinfo==null? "":item.troubleinfo; ret += "\r\n";
    	ret += "03\t"; ret += item.restoreinfo==null? "":item.restoreinfo; ret += "\r\n";
        SimpleDateFormat sdf=new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String timestr=sdf.format(item.contenttime);
        ret += "04\t"; ret += timestr==null? "":timestr; ret += "\r\n";
        ret += "10\t"; ret += item.infoID==null? "INFOID":item.infoID; ret += "\r\n";
        ret += "12\t"; ret += item.templateCode==null? "":item.templateCode; 
        
    	return ret;
    }
    protected static String formatMessageItemString(List<String> phonenumberlist, MsgMessage item) throws Exception {
    	String ret = "\"string-UTF\":\r\n";
    	// phone numbers
    	ret += "00\t";
    	for(int i=0;i<phonenumberlist.size();i++) {
    		if(i == (phonenumberlist.size()-1)) ret += (phonenumberlist.get(i)+"\r\n");
    		else ret += (phonenumberlist.get(i)+",");
    	}
    	ret += "01\t"; ret += item.crossname==null? "":item.crossname; ret += "\r\n";
    	ret += "02\t"; ret += item.troubleinfo==null? "":item.troubleinfo; ret += "\r\n";
    	ret += "03\t"; ret += item.restoreinfo==null? "":item.restoreinfo; ret += "\r\n";
        SimpleDateFormat sdf=new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String timestr=sdf.format(item.contenttime);
        ret += "04\t"; ret += timestr==null? "":timestr; ret += "\r\n";
        ret += "10\t"; ret += item.infoID==null? "INFOID":item.infoID; ret += "\r\n";
        ret += "12\t"; ret += item.templateCode==null? "":item.templateCode; //ret += "\r\n";

    	return ret;
    }
    protected static String formatMessageItem(MsgMessage item){
        SimpleDateFormat sdf=new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String timestr=sdf.format(item.contenttime);
        return item.content + " "+ timestr;
    }
    protected static String getServerUrl(){
        String smsServer=ServerInfo.getSmsServerIP();
        if(smsServer=="") return null;
        String ret=String.format("http://%s:9618/sms_handler/", smsServer);
        return ret;
    }
    public static String Hex2String(byte[] data) {
            String ret="";
            for(int i=2;i<data.length;i++) {
                    ret+=String.format("%02X", data[i]);
            }
            return ret;
    }
    protected static String getSmsInfoUrl(String info, String Phonenumber){
        //String smsAccountName=ServerInfo.getSmsAccountName();
        //if(smsAccountName=="") return null;
        //String smsAccountPassword=ServerInfo.getSmsAccountPassword();
        //if(smsAccountPassword=="") return null;
        try{
            byte[] bs=info.getBytes("UTF16");
            String data=Hex2String(bs);
            //String data = URLEncoder.encode(info, "GBK");
            String ret=String.format("%s/%s", Phonenumber, data);
            return ret;
        }catch(UnsupportedEncodingException e){
            e.printStackTrace();
        }
        return null;
    }
}
