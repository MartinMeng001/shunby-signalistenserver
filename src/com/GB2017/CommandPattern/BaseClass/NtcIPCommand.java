package com.GB2017.CommandPattern.BaseClass;

import com.GB2017.MediatorPattern.BaseClass.GB2017Mediator;
import com.alibaba.fastjson.JSONObject;

import java.text.SimpleDateFormat;
import java.util.Base64;
import java.util.Calendar;
import java.util.Date;

public class NtcIPCommand {
    public NtcIPCommand(String oid, String name, GB2017Mediator mediator){
        this.oid = oid;
        this.name = name;
        this.gb2017Mediator = mediator;
        makebase();
    }
    public boolean parse(byte[] data){
        System.out.println("[NTCIPCOMMAND]parse in base");
        return false;
    }
    public boolean parse(String oid, String data) {
    	makeSubIndex(oid);
    	return parse(data);
    }
    public boolean parse(String data){
        try {
            if (data == null) return false;
            byte[] bytedata = base64TobyteArray(data);
            if (bytedata == null) return false;
            return this.parse(bytedata);
        }catch (Exception e){
            e.printStackTrace();
        }
        return false;
    }
    public boolean isValid(){
        if(this.oid==null) return false;
        if("".equals(this.oid)) return false;
        return true;
    }
    public JSONObject getResult(){
        return result;
    }
    public boolean getResult(JSONObject obj){
        return false;
    }
    public String getName(){
        return this.name;
    }
    public String getOid(){
        return this.oid;
    }
    public boolean equals(String oid){
        if(oid == null) return false;
        if(oid.equals(this.oid)) return true;
        if(oid.contains(this.oidbase)) return true;
        return false;
    }
    public int getSubIndex() {
    	return this.subIndex;
    }
    public boolean equals(NtcIPCommand command){
        if(command==null) return false;
        return this.equals(command.getOid());
    }
    protected void makebase() {
    	if(this.oid==null) this.oidbase=null;
    	else {
    		try {
	    		int index = this.oid.lastIndexOf('.');
	    		this.oidbase = this.oid.substring(0, index); 
	    		this.subIndex = Integer.parseInt(this.oid.substring(index+1));
	    		//System.out.println("this.oidbase="+this.oidbase+" this.subIndex="+this.subIndex);
    		}catch(Exception e) {
    			e.printStackTrace();
    		}
    	}
    }
    protected void makeSubIndex(String oid) {
    	if(oid==null) this.subIndex = 0;
    	else {
    		try {
	    		int index = oid.lastIndexOf('.');
	    		this.subIndex = Integer.parseInt(oid.substring(index+1));
	    		//System.out.println(" this.subIndex="+this.subIndex);
    		}catch(Exception e) {
    			e.printStackTrace();
    		}
    	}
    }
    private String oid = null;
    private String oidbase = null;
    private int subIndex = 0;
    private String name = null;
    private JSONObject result = null;
    public GB2017Mediator gb2017Mediator;
    // Global Method
    static public byte[] base64TobyteArray(String basestr) throws Exception{
        return Base64.getDecoder().decode(basestr);
    }
    static public String byte2base64(byte[] data) throws Exception{
        return Base64.getEncoder().encodeToString(data);
    }
    static public byte[] int2ByteArray(int value, int size) throws Exception{
        byte[] ret = null;
        if(size<1 || size>4) return ret;
        ret = new byte[size];
        if(size==1)ret[0] = (byte)(value&0xFF);
        else if(size==2) {
            ret[0] = (byte)((value>>8)&0xFF);
            ret[1] = (byte)(value&0xFF);
        }else if(size==4) {
            ret[0] = (byte)((value>>24)&0xFF);
            ret[1] = (byte)((value>>16)&0xFF);
            ret[2] = (byte)((value>>8)&0xFF);
            ret[3] = (byte)(value&0xFF);
        }
        return ret;
    }
    static public int byteArray2Int(byte[] data, int size) throws Exception{
        int ret = 0;
        if(size<1||size>4) return ret;
        for(int i=0;i<size;i++) {
            ret += (data[i]&0x0ff)<<(size-1-i)*8;
            //System.out.println("byteArray2Int - "+ret);
        }
        //int ret = ((data[0]&0xFF)<<8 + data[1]&0xFF)&0x00FFFF;
        return ret;
    }
    static public int doubleByte2Int(byte a, byte b) throws Exception{
        int ret = (((a&0x0ff)<<8) + (b&0x0ff));
        return ret;
    }

    // 时间格式是: "yyyy-MM-dd HH:mm:ss"
    static public String timeByte2String(byte[] timebyte, int type) throws Exception{
        String ret = "";
        switch(type) {
            case 7: ret = timeByte2String7BytesVer(timebyte); break;
            default: break;
        }
        return ret;
    }
    static public byte[] string2Timebyte(String timestr, int type) throws Exception{
        byte[] ret = null;
        switch(type) {
            case 7: ret = time2byteArray7BytesVer(timestr); break;
            default: break;
        }
        return ret;
    }
    static public String stringByte2String(byte[] strdata, String charset) throws Exception{
        return new String(strdata, charset);
    }
    static public byte[] string2StringByte(String data, String charset, int totalsize) throws Exception{
        byte[] dataorg = data.getBytes(charset);
        if(totalsize==0) return dataorg;
        if(dataorg.length>totalsize) {
            byte[] ret = new byte[totalsize];
            System.arraycopy(dataorg, 0, ret, 0, totalsize);
            return ret;
        }else {
            byte[] ret = new byte[totalsize];
            System.arraycopy(dataorg, 0, ret, 0, dataorg.length);
            return ret;
        }
    }
    static public String doublebyte2String(byte[] data, int radix) throws Exception{
        String ret = "";
        switch(radix) {
            case 10: ret = Twobyte2StringDec(data); break;
            //case 16: ret = byte2StringHex(data); break;
            default: break;
        }
        return ret;
    }
    static public String ascii2String(byte[] data) throws Exception{
        String ret="";
        StringBuffer sb = new StringBuffer();
        for(int i=0;i<data.length;i++) {
            sb.append(data[i]);
        }
        ret = sb.toString();
        return ret;
    }
    static public byte[] string2asciiByte(String data) throws Exception{
        byte[] ret=new byte[11];
        //byte[] ret = new byte[data.length()];
        char[] ch = data.toCharArray();
        for(int i=0;i<ch.length;i++) {
            ret[i]=(byte)ch[i];
        }
        return ret;
    }
    static public String byte2String(byte[] data, int radix) throws Exception{
        String ret = "";
        switch(radix) {
            case 10: ret = byte2StringDec(data); break;
            case 11: ret = byte2StringDec_DbMode(data); break;
            case 12: ret = byte2StringDec_NoReverse(data); break;
            case 16: ret = byte2StringHex(data); break;
            case 17: ret = byte2StringHexNoReverse(data); break;
            default: break;
        }
        return ret;
    }

    // totalsize 用于规定返回数组的最大长度，未使用部分补零，为0，则返回字符串实际长度
    static public byte[] string2Byte(String data, int radix, int totalsize) throws Exception{
        byte[] ret = null;
        switch(radix) {
            case 10: ret = string2ByteDec(data, totalsize); break;
            case 11: ret = string2ByteDec_DbMode(data, totalsize); break;
            case 12: ret = string2ByteDec_NoReverse(data, totalsize); break;
            case 16: ret = string2ByteHex(data, totalsize); break;
            case 17: ret = string2ByteHexNoReverse(data, totalsize); break;
            default: break;
        }
        return ret;
    }
    static public byte[] string2DoubleByte(String data, int radix, int totalsize) throws Exception{
        byte[] ret = null;
        switch(radix) {
            case 10: ret = string2DoubleByteDec(data, totalsize); break;
            //case 16: ret = string2ByteHex(data, totalsize); break;
            default: break;
        }
        return ret;
    }

    protected static String timeByte2String7BytesVer(byte[] timedata) throws Exception{
        int year = byteArray2Int(timedata, 2);
        int month = (int)(timedata[2]&0xFF);
        int day = (int)(timedata[3]&0xFF);
        int hour = (int)(timedata[4]&0xFF);
        int minute = (int)(timedata[5]&0xFF);
        int second = (int)(timedata[6]&0xFF);
        return String.format("%04d-%02d-%02d %02d:%02d:%02d", year, month, day, hour, minute, second);
    }
    protected static byte[] time2byteArray7BytesVer(String time) throws Exception{
        Date datetime = getDateFromString(time);
        Calendar cal = Calendar.getInstance();
        cal.setTime(datetime);
        int year = cal.get(Calendar.YEAR);
        int month = cal.get(Calendar.MONTH)+1;
        int day = cal.get(Calendar.DAY_OF_MONTH);
        int hour = cal.get(Calendar.HOUR_OF_DAY);
        int minute = cal.get(Calendar.MINUTE);
        int second = cal.get(Calendar.SECOND);
        System.out.println(time);
        System.out.println("Y"+year+"M"+month+"D"+day+"H"+hour+"m"+minute+"s"+second);
        byte[] ret = new byte[7];
        ret[0] = (byte)((year/256)&0xFF);
        ret[1] = (byte)((year%256)&0xFF);
        ret[2] = (byte)(month&0xFF);
        ret[3] = (byte)(day&0xFF);
        ret[4] = (byte)(hour&0xFF);
        ret[5] = (byte)(minute&0xFF);
        ret[6] = (byte)(second&0xFF);
        return ret;
    }
    protected static Date getDateFromString(String time) throws Exception{
        SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        return df.parse(time);
    }
    protected static String byte2StringHex(byte[] data) throws Exception{
        reverse(data);
        StringBuffer strbuffer = new StringBuffer();
        for(byte item: data) {
            if(strbuffer.length()>0)strbuffer.append(".");
            strbuffer.append(String.format("%02X", (0xFF&item)));
        }
        return strbuffer.toString();
    }
    protected static String byte2StringHexNoReverse(byte[] data) throws Exception{
        //reverse(data);
        StringBuffer strbuffer = new StringBuffer();
        for(byte item: data) {
            if(strbuffer.length()>0)strbuffer.append(".");
            strbuffer.append(String.format("%02X", (0xFF&item)));
        }
        return strbuffer.toString();
    }
    protected static String byte2StringDec(byte[] data) throws Exception{
        reverse(data);
        StringBuffer strbuffer = new StringBuffer();
        for(byte item: data) {
            if(strbuffer.length()>0)strbuffer.append(".");
            strbuffer.append(String.format("%d", (0xFF&item)));
        }
        return strbuffer.toString();
    }
    protected static String byte2StringDec_NoReverse(byte[] data) throws Exception{
        //reverse(data);
        StringBuffer strbuffer = new StringBuffer();
        for(byte item: data) {
            if(strbuffer.length()>0)strbuffer.append(".");
            strbuffer.append(String.format("%d", (0xFF&item)));
        }
        return strbuffer.toString();
    }
    protected static String byte2StringDec_DbMode(byte[] data) throws Exception{
        reverseDouble(data);
        StringBuffer strbuffer = new StringBuffer();
        for(byte item: data) {
            if(strbuffer.length()>0)strbuffer.append(".");
            strbuffer.append(String.format("%d", (0xFF&item)));
        }
        return strbuffer.toString();
    }
    protected static String Twobyte2StringDec(byte[] data) throws Exception{
        reverseDouble(data);
        StringBuffer strbuffer = new StringBuffer();
        for(int i=0;i<data.length;i+=2) {
            int value = doubleByte2Int(data[i], data[i+1]);
            if(strbuffer.length()>0)strbuffer.append(".");
            strbuffer.append(String.format("%d", (0xFFFF&value)));
        }
        return strbuffer.toString();
    }
    protected static byte[] string2ByteHex(String data, int totalsize) throws Exception{
        byte[] ret = null;
        String[] values = data.split("\\.");
        if(totalsize>values.length)ret = new byte[totalsize];
        else ret = new byte[values.length];
        for(int i=0;i<values.length;i++) {
            ret[i] = (byte)Integer.parseInt(values[i], 16);
        }
        reverse(ret);
        return ret;
    }
    protected static byte[] string2ByteHexNoReverse(String data, int totalsize) throws Exception{
        byte[] ret = null;
        String[] values = data.split("\\.");
        if(totalsize>values.length)ret = new byte[totalsize];
        else ret = new byte[values.length];
        for(int i=0;i<values.length;i++) {
            ret[i] = (byte)Integer.parseInt(values[i], 16);
        }
        //reverse(ret);
        return ret;
    }
    protected static byte[] string2ByteDec(String data, int totalsize) throws Exception{
        byte[] ret = null;
        String[] values = data.split("\\.");
        if(totalsize>values.length)ret = new byte[totalsize];
        else ret = new byte[values.length];
        for(int i=0;i<values.length;i++) {
            ret[i] = (byte)Integer.parseInt(values[i]);
        }
        reverse(ret);
        return ret;
    }
    protected static byte[] string2ByteDec_NoReverse(String data, int totalsize) throws Exception{
        byte[] ret = null;
        String[] values = data.split("\\.");
        if(totalsize>values.length)ret = new byte[totalsize];
        else ret = new byte[values.length];
        for(int i=0;i<values.length;i++) {
            ret[i] = (byte)Integer.parseInt(values[i]);
        }
        //reverse(ret);
        return ret;
    }
    protected static byte[] string2ByteDec_DbMode(String data, int totalsize) throws Exception{
        byte[] ret = null;
        String[] values = data.split("\\.");
        if(totalsize>values.length)ret = new byte[totalsize];
        else ret = new byte[values.length];
        for(int i=0;i<values.length;i++) {
            ret[i] = (byte)Integer.parseInt(values[i]);
        }
        reverseDouble(ret);
        return ret;
    }
    protected static byte[] string2DoubleByteDec(String data, int totalsize) throws Exception{
        byte[] ret = null;
        String[] values = data.split("\\.");
        if(totalsize>(values.length*2))ret = new byte[totalsize];
        else ret = new byte[values.length*2];
        for(int i=0;i<values.length;i++) {
            byte[] ab = int2ByteArray(Integer.parseInt(values[i]), 2);
            ret[2*i] = ab[0];
            ret[2*i+1] = ab[1];
        }
        reverseDouble(ret);
        return ret;
    }

    // 单字节数组反转
    protected static byte[] reverse(byte[] orgdata) {
        for(int iBegin=0, iEnd=orgdata.length-1;iBegin<=iEnd;iBegin++, iEnd--) {
            byte temp = orgdata[iBegin];
            orgdata[iBegin] = orgdata[iEnd];
            orgdata[iEnd] = temp;
        }
        return orgdata;
    }
    // 双字节数组反转
    protected static byte[] reverseDouble(byte[] orgdata) {
        for(int iBegin=0, iEnd=orgdata.length-2;iBegin<=iEnd;iBegin+=2, iEnd-=2) {
            byte tempH = orgdata[iBegin];
            byte tempL = orgdata[iBegin+1];
            orgdata[iBegin] = orgdata[iEnd];
            orgdata[iBegin+1] = orgdata[iEnd+1];
            orgdata[iEnd] = tempH;
            orgdata[iEnd+1] = tempL;
        }
        return orgdata;
    }

    public static void printArrays(byte[] arr) {
        for (int i = 0; i < arr.length; i++) {
            if (i == arr.length - 1) {
                System.out.println(arr[i] + "]");
            } else {
                System.out.print(arr[i] + ",");
            }
        }
    }
}
