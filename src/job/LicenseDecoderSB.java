/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package job;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.NetworkInterface;
import java.util.Enumeration;

/**
 *
 * @author Martin Meng <your.name at your.org>
 */
public class LicenseDecoderSB {
     private byte[] szKey = {'s', 'h', 'x', 'x','a', 'l', 't', 'd'};
    private String LICENSE_FILE_PATH = "./licence";
    // basic element 
    //初始置换表IP  
    int[] IP_Table = {57,49,41,33,25,17, 9,1,  //[64]
                59,51,43,35,27,19,11,3,  
                61,53,45,37,29,21,13,5,  
                63,55,47,39,31,23,15,7,  
                56,48,40,32,24,16, 8,0,  
                58,50,42,34,26,18,10,2,  
                60,52,44,36,28,20,12,4,  
                62,54,46,38,30,22,14,6};   
    //逆初始置换表IP^-1  
    int[] IP_1_Table = {39,7,47,15,55,23,63,31,  // [64]
            38,6,46,14,54,22,62,30,  
            37,5,45,13,53,21,61,29,  
            36,4,44,12,52,20,60,28,  
            35,3,43,11,51,19,59,27,  
            34,2,42,10,50,18,58,26,  
            33,1,41,9,49,17,57,25,  
            32,0,40,8,48,16,56,24};  

    //扩充置换表E  
    int[] E_Table = {31, 0, 1, 2, 3, 4,  //[48]
               3,  4, 5, 6, 7, 8,  
               7,  8,9,10,11,12,  
               11,12,13,14,15,16,  
               15,16,17,18,19,20,  
               19,20,21,22,23,24,  
               23,24,25,26,27,28,  
               27,28,29,30,31, 0};          
    //置换函数P  
    int[] P_Table = {15,6,19,20,28,11,27,16,  //[32]
               0,14,22,25,4,17,30,9,  
               1,7,23,13,31,26,2,8,  
               18,12,29,5,21,10,3,24};  
    //S盒  
    int[][][] S =//S1 [8][4][16] 
        {{{14,4,13,1,2,15,11,8,3,10,6,12,5,9,0,7},  
          {0,15,7,4,14,2,13,1,10,6,12,11,9,5,3,8},  
            {4,1,14,8,13,6,2,11,15,12,9,7,3,10,5,0},  
            {15,12,8,2,4,9,1,7,5,11,3,14,10,0,6,13}},  
            //S2  
          {{15,1,8,14,6,11,3,4,9,7,2,13,12,0,5,10},  
          {3,13,4,7,15,2,8,14,12,0,1,10,6,9,11,5},  
          {0,14,7,11,10,4,13,1,5,8,12,6,9,3,2,15},  
          {13,8,10,1,3,15,4,2,11,6,7,12,0,5,14,9}},  
          //S3  
          {{10,0,9,14,6,3,15,5,1,13,12,7,11,4,2,8},  
          {13,7,0,9,3,4,6,10,2,8,5,14,12,11,15,1},  
            {13,6,4,9,8,15,3,0,11,1,2,12,5,10,14,7},  
          {1,10,13,0,6,9,8,7,4,15,14,3,11,5,2,12}},  
          //S4  
          {{7,13,14,3,0,6,9,10,1,2,8,5,11,12,4,15},  
          {13,8,11,5,6,15,0,3,4,7,2,12,1,10,14,9},  
          {10,6,9,0,12,11,7,13,15,1,3,14,5,2,8,4},  
          {3,15,0,6,10,1,13,8,9,4,5,11,12,7,2,14}},  
          //S5  
          {{2,12,4,1,7,10,11,6,8,5,3,15,13,0,14,9},  
          {14,11,2,12,4,7,13,1,5,0,15,10,3,9,8,6},  
          {4,2,1,11,10,13,7,8,15,9,12,5,6,3,0,14},  
          {11,8,12,7,1,14,2,13,6,15,0,9,10,4,5,3}},  
          //S6  
          {{12,1,10,15,9,2,6,8,0,13,3,4,14,7,5,11},  
          {10,15,4,2,7,12,9,5,6,1,13,14,0,11,3,8},  
          {9,14,15,5,2,8,12,3,7,0,4,10,1,13,11,6},  
          {4,3,2,12,9,5,15,10,11,14,1,7,6,0,8,13}},  
          //S7  
          {{4,11,2,14,15,0,8,13,3,12,9,7,5,10,6,1},  
          {13,0,11,7,4,9,1,10,14,3,5,12,2,15,8,6},  
          {1,4,11,13,12,3,7,14,10,15,6,8,0,5,9,2},  
          {6,11,13,8,1,4,10,7,9,5,0,15,14,2,3,12}},  
          //S8  
          {{13,2,8,4,6,15,11,1,10,9,3,14,5,0,12,7},  
          {1,15,13,8,10,3,7,4,12,5,6,11,0,14,9,2},  
          {7,11,4,1,9,12,14,2,0,6,10,13,15,3,5,8},  
          {2,1,14,7,4,10,8,13,15,12,9,0,3,5,6,11}}};          
    int[] MOVE_TIMES={1,1,2,2,2,2,2,2,1,2,2,2,2,2,2,1};
    int[] PC_1= {56,48,40,32,24,16,8,       //56
                         0,  57,49,41,33,25,17,  
                         9,  1,  58,50,42,34,26,  
                        18,10,2,59,51,43,35,  
                        62,54,46,38,30,22,14,  
                        6,  61,53,45,37,29,21,  
                        13,5,  60,52,44,36,28,  
                       20,12, 4,  27,19,11,3};  
    int[] PC_2={13,16,10,23,0,  4,  2,  27,         //48
                        14,5,  20,9,  22,18,11,3,  
                        25,7,  15,6,  26,19,12,1,  
                        40,51,30,36,46,54,29,39,  
                        50,44,32,46,43,48,38,55,  
                        33,52,45,41,49,35,28,31};
    // 获取文件
    public boolean getFile() throws Exception{
            File licenseFile = new File(LICENSE_FILE_PATH);
            InputStream licenseIn = null;
            try {
                    licenseIn = new FileInputStream(licenseFile);
            } catch (FileNotFoundException e) {
                    System.out.println("getFile "+LICENSE_FILE_PATH+" "+e.toString());
                    if (licenseIn != null) {
                            try {
                                    licenseIn.close();
                            } catch (IOException e1) {
                            }
                    }
                    throw new FileNotFoundException();
            }
            try {
                    //File dir = new File(request.getServletContext().getRealPath(path));
                    return recognize(licenseIn, szKey);
                    //licenseIn.close();
            } finally {
                    try {
                            licenseIn.close();
                    } catch (IOException e) {
                    }
                    //return false;
            }            
            //return false;
    }

    public void debugoutput(byte[] data, String title) {
    	System.out.println("Debuginfo - "+title);
    	for(int i=0;i<data.length;i++) {
    		System.out.printf("%02X-", data[i]);
    	}
    	System.out.println("");
    }
    public void checkStringByte(byte[] str) {
    	for(int i=0;i<str.length;i++) {
    		if(str[i]==0) {
    			for(int j=i;j<str.length;j++)str[j]=0;
    			break;
    		}
    	}
    }
    public boolean recognize(InputStream encodedStream, byte[] key) {
            // 读取注册文件
            ByteArrayOutputStream out = new ByteArrayOutputStream(1024);
            byte[] licenseEncodedBytes = null;
            try {
                    int length = 0;
                    byte[] b = new byte[1024];
                    while ((length = encodedStream.read(b)) != -1) {
                            out.write(b, 0, length);
                    }
                    licenseEncodedBytes = out.toByteArray();
            } catch (FileNotFoundException e) {
                    e.printStackTrace();
            } catch (IOException e) {
                    e.printStackTrace();
            } finally {
                    try {
                            out.close();
                    } catch (IOException e) {
                    }
            }
            //debugoutput(licenseEncodedBytes, "data in file");
            // 解密
            byte[] plainBlock=new byte[8];
            byte[] keyBlock = new byte[8];
            byte[] bKey = new byte[64];
            byte[][] subKeys = new byte[16][48];
            //设置密钥  
            for(int i=0;i<key.length;i++)keyBlock[i]=key[i];
            //将密钥转换为二进制流
            bKey=Char8ToBit64(keyBlock,bKey);  
            //debugoutput(bKey, "key convert step 1");
            //生成子密钥  
            subKeys=DES_MakeSubKeys(bKey,subKeys); 

            String result="";
            for(int i=0;i<licenseEncodedBytes.length;i+=8){
                   // licenseEncodedBytes.
                    DES_DecryptBlock2(licenseEncodedBytes, i, subKeys, plainBlock);
                    try {
                    	checkStringByte(plainBlock);
                    	result+=new String(plainBlock, "US-ASCII");                       
                    } catch(Exception e) {
                        	
                    }
                    
            }
            System.out.println("decry: "+result);
            return getMacAddress(result);
            //return false;
    }        
    //生成子密钥  
    byte[][] DES_MakeSubKeys(byte[] key, byte[][] subkeys){
            byte[] temp=new byte[56];
            temp=DES_PC1_Transform(key, temp);
            for(int i=0;i<16;i++){
            	temp=DES_ROL(temp, MOVE_TIMES[i]);
            	subkeys[i]=DES_PC2_Transform(temp, subkeys[i]);
            }
            return subkeys;
    }
    //密钥置换1  
    byte[] DES_PC1_Transform(byte[] key, byte[] tempbts){
            for(int i=0;i<tempbts.length;i++){
                    tempbts[i]=key[PC_1[i]];
            }
            return tempbts;
    }
    //密钥置换2  
    byte[] DES_PC2_Transform(byte[] key, byte[] tempbts){
            for(int i=0;i<tempbts.length;i++){
                    tempbts[i]=key[PC_2[i]];
            }
            return tempbts;
    }
    //循环左移  
    byte[] DES_ROL(byte[] data, int time){
            byte[] temp=new byte[56];
            for(int i=0;i<28;i++) {
            	if(i<time)temp[28-time+i]=data[i];
            	else {
            		temp[i-time]=data[i];
            	}
            }
            for(int i=28;i<56;i++) {
            	if((i-28)<time)temp[56-time+(i-28)]=data[i];
            	else {
            		temp[i-time]=data[i];
            	}
            }
            return temp;
    }
    //IP置换  
    byte[] DES_IP_Transform(byte[] data){
            byte[] temp=new byte[64];
            for(int i=0;i<temp.length;i++){
                    temp[i]=data[IP_Table[i]];
            }
            for(int i=0;i<temp.length;i++){
                    data[i]=temp[i];
            }
            return data;
    }
    //IP逆置换  
    byte[] DES_IP_1_Transform(byte[] data){
            byte[] temp=new byte[64];
            for(int i=0;i<temp.length;i++){
                    temp[i]=data[IP_1_Table[i]];
            }
            for(int i=0;i<temp.length;i++){
                    data[i]=temp[i];
            }
            return data;
    }
    //扩展置换  
    byte[] DES_E_Transform(byte[] data){
            byte[] temp=new byte[48];
            for(int i=0;i<temp.length;i++){
                    temp[i]=data[E_Table[i]];
            }
            for(int i=0;i<temp.length;i++){
                    data[i]=temp[i];
            }
            return data;
    }
    //P置换  
    byte[] DES_P_Transform(byte[] data){
            byte[] temp=new byte[32];
            for(int i=0;i<temp.length;i++){
                    temp[i]=data[P_Table[i]];
            }
            for(int i=0;i<temp.length;i++){
                    data[i]=temp[i];
            }
            return data;
    }
    // basic function
    //字节转换成二进制 
    byte[] ByteToBit(byte ch, byte[] bit, int index){
    	byte[] tmp=new byte[8];
            for(int i=0;i<8;i++){
                    tmp[i]=(byte)((ch>>i)&0x1);
            }
            return tmp;
    }
    //异或  
    byte[] DES_XOR(byte[] R, byte[] L, int count){
            for(int i=0;i<count;i++){
                    R[i]^=L[i];
            }
            return R;
    }
    //S盒置换  
    byte[] DES_SBOX(byte[] data){
            int line, row, output;
            int cur1, cur2;
            for(int i=0;i<8;i++){
                    cur1=i*6;
                    cur2=i<<2;
                    //计算在S盒中的行与列  
                    line=(data[cur1]<<1)+data[cur1+5];
                    row=(data[cur1+1]<<3)+(data[cur1+2]<<2)+(data[cur1+3]<<1)+data[cur1+4];
                    output=S[i][line][row];
                    //化为2进制  
                    data[cur2]=(byte)(((output&0x08)>>3)&0xFF);
                    data[cur2+1]=(byte)(((output&0x04)>>2)&0xFF);
                    data[cur2+2]=(byte)(((output&0x02)>>1)&0xFF);
                    data[cur2+3]=(byte)((output&0x01)&0xFF);
            }
            return data;
    }
    //交换  
    byte[] DES_Swap(byte[] left, int offset){
            byte[] temp=new byte[32];
            for(int i=0;i<temp.length;i++){
                    temp[i]=left[i];
            }
            for(int i=0;i<temp.length;i++){
                    left[i]=left[offset+i];
            }
            for(int i=0;i<temp.length;i++){
                    left[offset+i]=temp[i];
            }
            return left;
    }
    //加密单个分组  
    int DES_EncryptBlock(byte[] plainBlock, byte[][] subKeys, byte[] cipherBlock){
            byte[] plainBits=new byte[64];
            byte[] copyRight=new byte[48];
            Char8ToBit64(plainBlock, plainBits);
            //初始置换（IP置换）  
            DES_IP_Transform(plainBits);  
            //16轮迭代  
            for(int i = 0; i < 16; i++){         
                    for(int j=0;j<32;j++){
                            copyRight[j]=plainBits[32+j];
                    }
                    //将右半部分进行扩展置换，从32位扩展到48位  
                    DES_E_Transform(copyRight);  
                    //将右半部分与子密钥进行异或操作  
                    DES_XOR(copyRight,subKeys[i],48);   
                    //异或结果进入S盒，输出32位结果  
                    DES_SBOX(copyRight);  
                    //P置换  
                    DES_P_Transform(copyRight);  
                    //将明文左半部分与右半部分进行异或  
                    DES_XOR(plainBits,copyRight,32);  
                    if(i != 15){  
                            //最终完成左右部的交换  
                            DES_Swap(plainBits,32);  
                    }  
            } 
            //逆初始置换（IP^1置换）
            DES_IP_1_Transform(plainBits);  
            Bit64ToChar8(plainBits,cipherBlock);  
            return 0;
    }
    //解密单个分组  
    int DES_DecryptBlock2(byte[] cipherBlock, int offset, byte[][] subKeys, byte[] plainBlock){
            byte[] cipherBits=new byte[64];
            byte[] copyRight=new byte[48];
            
            byte[] subArray=new byte[8];
            for(int i=0;i<8;i++){
                    subArray[i]=cipherBlock[offset+i];
            }
            //debugoutput(subArray, "Decrypt step 1");
            Char8ToBit64(subArray, cipherBits);
            //debugoutput(cipherBits, "Decrypt step 2");
            //初始置换（IP置换） 
            cipherBits=DES_IP_Transform(cipherBits);  
            //debugoutput(cipherBits, "Decrypt step 3");
            //16轮迭代  
            for(int i=15;i>=0;i--){
                    for(int j=0;j<32;j++){
                            copyRight[j]=cipherBits[32+j];
                    }
                    //将右半部分进行扩展置换，从32位扩展到48位 
                    copyRight = DES_E_Transform(copyRight);  
                    //debugoutput(copyRight, "Decrypt step 4.1-"+i);
                    //将右半部分与子密钥进行异或操作  
                    copyRight=DES_XOR(copyRight,subKeys[i],48);
                    //debugoutput(copyRight, "Decrypt step 4.2-"+i);
                    //异或结果进入S盒，输出32位结果  
                    copyRight=DES_SBOX(copyRight);  
                    //debugoutput(copyRight, "Decrypt step 4.3-"+i);
                    //P置换  
                    copyRight=DES_P_Transform(copyRight);  
                    //debugoutput(copyRight, "Decrypt step 4.4-"+i);
                    //将明文左半部分与右半部分进行异或  
                    cipherBits=DES_XOR(cipherBits,copyRight,32);  
                    //debugoutput(cipherBits, "Decrypt step 4.5-"+i);
                    if(i!=0){
                            //最终完成左右部的交换  
                    	cipherBits = DES_Swap(cipherBits,32);  
                    	//debugoutput(cipherBits, "Decrypt step 4.6-"+i);
                    }
            }
            //逆初始置换（IP^1置换）  
            cipherBits=DES_IP_1_Transform(cipherBits); 
            //debugoutput(cipherBits, "Decrypt step 5");
            plainBlock=Bit64ToChar8(cipherBits,plainBlock);  
            //debugoutput(plainBlock, "Decrypt step 6");

            return 0;       
    }
    int DES_DecryptBlock(byte[] cipherBlock, byte[][] subKeys, byte[] plainBlock){
            byte[] cipherBits=new byte[64];
            byte[] copyRight=new byte[48];
            
            Char8ToBit64(cipherBlock, cipherBits);
            //初始置换（IP置换） 
            DES_IP_Transform(cipherBits);  
            //16轮迭代  
            for(int i=15;i>=0;i--){
                    for(int j=0;j<32;j++){
                            copyRight[j]=cipherBits[32+j];
                    }
                    //将右半部分进行扩展置换，从32位扩展到48位 
                    DES_E_Transform(copyRight);  
                    //将右半部分与子密钥进行异或操作  
                    DES_XOR(copyRight,subKeys[i],48);    
                    //异或结果进入S盒，输出32位结果  
                    DES_SBOX(copyRight);  
                    //P置换  
                    DES_P_Transform(copyRight);  
                    //将明文左半部分与右半部分进行异或  
                    DES_XOR(cipherBits,copyRight,32);  
                    if(i!=0){
                            //最终完成左右部的交换  
                            DES_Swap(cipherBits,32);  
                    }
            }
            //逆初始置换（IP^1置换）  
            DES_IP_1_Transform(cipherBits);  
            Bit64ToChar8(cipherBits,plainBlock);  
            return 0;
    }
    //二进制转换成字节  
    byte BitToByte(byte[] bit, int bitindex, byte[] ch, int chindex){
            for(int i=0;i<8;i++){
                    ch[chindex]|=(byte)((bit[i+bitindex]<<i)&0xFF);
            }
            return ch[chindex];
    }
    //将长度为8的字符串转为二进制位串  
    byte[] Char8ToBit64(byte[] ch, byte[] bit){
            for(int i=0;i<ch.length;i++){
            	byte[] tmp=ByteToBit(ch[i], bit, i*8);
                for(int j=0;j<8;j++) {
                	bit[i*8+j]=tmp[j];
                }
            }
            return bit;
    }
    //将二进制位串转为长度为8的字符串  
    byte[] Bit64ToChar8(byte[] bit, byte[] ch){
            for(int i=0;i<ch.length;i++)ch[i]=0;
            for(int i=0;i<ch.length;i++){
                    ch[i]=BitToByte(bit, i*8, ch, i);
            }
            return ch;
    }
    
    public static boolean getMacAddress(String chkMac) {
    	try {
    		Enumeration<NetworkInterface> allNetInterfaces=NetworkInterface.getNetworkInterfaces();
    		byte[] mac=null;
    		while(allNetInterfaces.hasMoreElements()) {
    			NetworkInterface netInterface=(NetworkInterface)allNetInterfaces.nextElement();
    			if(netInterface.isLoopback()||netInterface.isVirtual()||netInterface.isPointToPoint()) {
    				continue;
    			} else {
    				mac=netInterface.getHardwareAddress();
    				if(mac!=null) {
    					StringBuilder sb=new StringBuilder();
    					for(int i=0;i<mac.length;i++) {
    						sb.append(String.format("%02X%s", mac[i],(i<mac.length-1)?"-":""));
    					}
                                        //System.out.println(sb.toString()+ " vs " +chkMac);
                                        if(chkMac.contains(sb.toString()))return true;
    					//if(sb.toString().equalsIgnoreCase(chkMac))return true;
    				}
    			}
    		}
    	} catch(Exception e) {
    		System.out.println(e.toString());
    	}
    	return false;
    }      
}
