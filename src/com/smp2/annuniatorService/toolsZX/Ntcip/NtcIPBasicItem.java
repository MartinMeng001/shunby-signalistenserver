package com.smp2.annuniatorService.toolsZX.Ntcip;

import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.StandardCharsets;

public class NtcIPBasicItem {
	public String oid;
    private String value;
    private int OidValueType;	// 0x02=Integer 0x04=String 0x05=NULL 0x06=OID 0x30=Sequence 0x40=IP 0x41=Counter 0x42=Gauge 0x43=TimeTicks 0x44=Opaque

    public String getValue(){
        return value;
    }
    public void toValue(byte[] data, int type){
        StringBuilder sb = new StringBuilder();
        for(byte b : data){
            sb.append(String.format("%02X ", b));
        }
        value = sb.toString().trim();
        OidValueType = type;
    }
    public void toValue(int data){
        byte[] bytes = ByteBuffer.allocate(4).putInt(data).array();
        toValue(bytes, 0x02);
    }
    public void toValue(int data, int size){
        byte[] bytes = new byte[size];
        ByteBuffer buffer = ByteBuffer.allocate(4).putInt(data);
        buffer.position(3-size);
        buffer.get(bytes);
        //ByteBuffer.allocate(4).putInt(data).get(bytes, 3-size, size);
        toValue(bytes, 0x02);
    }
    public void toStringValue(String data){
        try {
            Charset gb2312 = Charset.forName("GB2312");

            CharsetEncoder gb2312Encoder = gb2312.newEncoder();
            CharsetDecoder utf8Decoder = StandardCharsets.UTF_8.newDecoder();

            // 将utf8转为unicode字符串
            ByteBuffer utf8Bytes = StandardCharsets.UTF_8.encode(data);
            CharBuffer unicodeChars = utf8Decoder.decode(utf8Bytes);
            // 使用GB2312重新对unicode字符编码
            ByteBuffer gb2312Bytes = gb2312Encoder.encode(unicodeChars);
            // 获取编码后的字符数组
            byte[] gbBytes = new byte[gb2312Bytes.limit()];
            gb2312Bytes.get(gbBytes);

            toValue(gbBytes, 0x04);
        }catch (Exception e){
            e.printStackTrace();
        }
    }
    public void toStringValueUtf8(String data){
        try{
            byte[] gbBytes = data.getBytes(StandardCharsets.UTF_8);
            toValue(gbBytes, 0x04);
        }catch (Exception e){
            e.printStackTrace();
        }
    }
    public void toStringOrgValue(String data){
        value = data;
        OidValueType = 0x04;
    }
    public void toValueLittleEndian(int data){
        byte[] bytes = ByteBuffer.allocate(4).putInt(data).array();

        for(int i=0;i<bytes.length/2;i++){
            byte temp = bytes[i];
            bytes[i] = bytes[bytes.length-i-1];
            bytes[bytes.length-i-1] = bytes[i];
        }

        toValue(bytes, 0x02);
    }
    public void toValueLittleEndian(int data, int size){
        byte[] bytes = ByteBuffer.allocate(4).putInt(data).array();

        for(int i=0;i<bytes.length/2;i++){
            byte temp = bytes[i];
            bytes[i] = bytes[bytes.length-i-1];
            bytes[bytes.length-i-1] = bytes[i];
        }

        toValue(bytes, 0x02);
    }
}
