package com.smp2.annuniatorService.toolsZX;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.annotation.JSONField;

import communicate.ownCommand.ownCommandAnswerBase;
import communicate.ownCommand.ownCommandEntry;
import communicate.sbCommand.sbCommandEntry;
import communicate.sbCommand.sbCommunicateCore;

public class RequestCmdOperationObject {
	public RequestCmdOperationObject(String operationName, byte commandType, byte operationObject) {
		this.operationName = operationName;
		this.CommandType = commandType;
		this.OperationObject = operationObject;
	}

	public RequestCmdOperationObject(String operationName) {
		this.operationName = operationName;
		this.CommandType = 0;
		this.OperationObject = 0;
	}

	@JSONField(serialize = false)
	public String operationName = "";
	@JSONField(serialize = false)
	public byte OperationObject;
	@JSONField(serialize = false)
	public byte CommandType;

	public String getOperationName() {
		return operationName;
	}
	
	public boolean BitValue(int Values, int BitIndex)
	   {
	     long target = Math.round(Math.pow(2.0D, BitIndex - 1));
	     return (Values & target) == target;
	   }

	public int byteArrayToInt(byte[] src) {
		int value = 0;

		byte[] b = new byte[src.length];
		for (int i = 0; i < src.length; i++) {
			b[(src.length - i - 1)] = src[i];
		}

		for (int i = 0; i < b.length; i++) {
			int shift = (b.length - 1 - i) * 8;
			value += ((b[i] & 0xFF) << shift);
		}
		return value;
	}
	
	public byte[] intToByteArray(int integer, int byteCount)
	   {
	     int count = byteCount > 4 ? 4 : byteCount;
	     byte[] byteArray = new byte[count];
	     for (int i = 0; i < count; i++) {
	       byteArray[i] = (byte)(integer >> 8 * i);
	     }
	 
	     return byteArray;
	   }

	public byte[] GetResultData(JSONArray array) {
		if (array == null)
			return null;
		Object[] tmp = array.toArray();
		byte[] ret = new byte[tmp.length];
		for (int i = 0; i < tmp.length; i++) {
			ret[i] = (byte) Integer.parseInt(tmp[i].toString());
		}
		return ret;
	}
	
	public byte[] GetResultData_4U(JSONArray array) {
		if (array == null)
			return null;
		Object[] tmp = array.toArray();
		byte[] ret = new byte[tmp.length+3];
		ret[0] = (byte) 0xFA;
		ret[1] = (byte) 0x01;
		ret[2] = (byte) 0x01;
		for (int i = 0; i < tmp.length; i++) {
			ret[i+3] = (byte) Integer.parseInt(tmp[i].toString());
		}
		return ret;
	}
	
	public int getFourByte(byte data, int flag) {
        int tmp = 0;
        if (flag == 0) {
            tmp = (data & 0xFF) & 0xF;
        } else {
            tmp = (data & 0xFF) >> 4;
        }
        return tmp;
    }
	
	public byte ConvertOne(char src) {
        switch (src) {
            case '1':
                return 0x01;
            case '2':
                return 0x02;
            case '3':
                return 0x03;
            case '4':
                return 0x04;
            case '5':
                return 0x05;
            case '6':
                return 0x06;
            case '7':
                return 0x07;
            case '8':
                return 0x08;
            case '9':
                return 0x09;
            case '0':
                return 0x00;
            case 'A':
            case 'a':
                return 0x0A;
            case 'B':
            case 'b':
                return 0x0B;
            case 'C':
            case 'c':
                return 0x0C;
            case 'D':
            case 'd':
                return 0x0D;
            case 'E':
            case 'e':
                return 0x0E;
            case 'F':
            case 'f':
                return 0x0F;
            default:
                return 0x00;
        }
    }
	
	public int[] convertHexToSix(byte A, byte B) {

        int[] ret = new int[6];
        //第一步 将 A,B拼成字符串,将这个方法移过来，不直接用其它包内对象的方法
        String tmpData = sbCommunicateCore.GetHexString(A).trim() + sbCommunicateCore.GetHexString(B).trim();
        //第二步 将十六进制转换为十进制
        int DecimalData = Integer.parseInt(tmpData, 16);
        //第三步 将十进制转换成六进制
        ret[0] = DecimalData % 6;
        ret[1] = DecimalData % 36 / 6;
        ret[2] = DecimalData % 216 / 36;
        ret[3] = DecimalData % 1296 / 216;
        ret[4] = DecimalData % 7776 / 1296;
        ret[5] = DecimalData % 46656 / 7776;

        return ret;
    }
	
	public boolean IsPass(int value) {
        return value == 1 ? true : false;
    }

	public ownCommandEntry Parse_get(JSONObject param) throws Exception {
		return null;
	}
	public JSONObject Parse_get1(JSONObject param) throws Exception {
		return null;
	}
	public ownCommandAnswerBase Parse_set(JSONObject param) throws Exception {
		return null;
	}

	public JSONObject Parse_set1(JSONObject param) throws Exception {
		return null;
	}
	public ownCommandAnswerBase Parse_del(JSONObject param) throws Exception {
		return null;
	}
	public JSONObject Parse_del1(JSONObject param) throws Exception{
		return null;
	}
	
	public sbCommandEntry Parse_4U(JSONObject param) throws Exception {
		return null;
	}
	public JSONObject Parse_4U1(JSONObject param) throws Exception {
		return null;
	}
	public JSONObject Parse_Jari2007(JSONObject param, String RspType) {
		return null;
	}
	public JSONObject Parse_Hisense(JSONObject param, String RspType) {
		try {
			if("ERR".equals(RspType)) {
				param.put("success", "");
			} else {
				param.put("success", "ok");
			}
		} catch (Exception e) {
			System.out.println("Parse_Hisense err : " + e.toString());
		}
		return param;
	}
	public JSONObject Parse_Hik(JSONObject param, String RspType) {
		try {
			if("ERR".equals(RspType)) {
				param.put("Success", 0);
			} else {
				param.put("Success", 1);
			}
		} catch (Exception e) {
			System.out.println("Parse_Hik err : " + e.toString());
		}
		return param;
	}
	public JSONObject Parse_Hik2020(JSONObject param, String RspType) {
		try {
			if("ERR".equals(RspType)) {
				param.put("Success", 0);
			} else {
				param.put("Success", 1);
			}
		} catch (Exception e) {
			System.out.println("Parse_Hik2020 err : " + e.toString());
		}
		return param;
	}
	public JSONObject Parse_DaHua(JSONObject param, String RspType) {
		try {
			if("ERR".equals(RspType)) {
				param.put("Success", 0);
			} else {
				param.put("Success", 1);
			}
		} catch (Exception e) {
			System.out.println("Parse_DaHua err : " + e.toString());
		}
		return param;
	}
}
