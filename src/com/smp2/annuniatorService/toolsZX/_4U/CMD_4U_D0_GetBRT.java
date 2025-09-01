package com.smp2.annuniatorService.toolsZX._4U;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Vector;

import com.alibaba.fastjson.JSONObject;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

import communicate.sbCommand.sbCmdBRTEntry;
import communicate.sbCommand.sbCommandBase.sbOperationObject;
import net.sf.cglib.core.Converter;

public class CMD_4U_D0_GetBRT extends RequestCmdOperationObject {
	public CMD_4U_D0_GetBRT() {
		super("GetBrtConfig");
	}
	
	public Vector<sbCmdBRTEntry> BRTEntryList = new Vector<sbCmdBRTEntry>();
	
	public sbCmdBRTEntry Parse_4U(JSONObject param) throws Exception
	{
		sbCmdBRTEntry ret = new sbCmdBRTEntry(sbOperationObject.Known, null);
		if (param != null && param.getJSONArray("Bytes") != null) {
			byte[] bytes = GetResultData_4U(param.getJSONArray("Bytes"));
			int len = param.getIntValue("BytesLenPerUnit");
			if (len>1)
			{
				if(param.getJSONArray("Bytes").size() == 0) {
					ret = new sbCmdBRTEntry(sbOperationObject.QueryBRT, new byte[] {0});
				}
				for (int i=0; i < (bytes.length / len); i++)
				{
					if(i>=9) break;
					byte[] tmp = new byte[len];
					for (int sz=0;sz<len;sz++)
					{
						tmp[sz] = bytes[i*len+sz];
					}
					ret = new sbCmdBRTEntry(sbOperationObject.QueryBRT, tmp);
					ret.init();
					if (ret.getSucceed()) {
						int startbyte=4;
						int beEnd=(int)(ret.getDevBuffer()[startbyte + 0] & 0xFF);
						ret.params1[i].setPriority(beEnd);
						byte[] nameitem=(byte[])Arrays.copyOfRange(ret.getDevBuffer(), startbyte+1, 17);
						String strname=new String(nameitem);
						//String nn = String.format("BRT %02d  0000", i);// --zx JAVA平台实际命名规则
						ret.params1[i].setName(checkNameFormat(strname));
						ret.params1[i].setDirectionFrom((int)(ret.getDevBuffer()[startbyte + 13] & 0xFF));//System.out.printf("dirfrom %02X-", ret.getDevBuffer()[startbyte + 13]);
						ret.params1[i].setDirectionTo((int)(ret.getDevBuffer()[startbyte + 14] & 0xFF));//System.out.printf("dirto %02X-", ret.getDevBuffer()[startbyte + 13]);
						ret.params1[i].setAnthority((int)(ret.getDevBuffer()[startbyte + 15] & 0xFF));
						ret.params1[i].setSwitching(((int)(ret.getDevBuffer()[startbyte + 16] & 0xFF))==1);
						
						ret.params2[i].setCheckRadius(byte2int(ret.getDevBuffer()[startbyte + 19], ret.getDevBuffer()[startbyte + 20]));
						ret.params2[i].setStep(byte2int(ret.getDevBuffer()[startbyte + 21], ret.getDevBuffer()[startbyte + 22]));
						ret.params2[i].setMinGreen(byte2int(ret.getDevBuffer()[startbyte + 23], ret.getDevBuffer()[startbyte + 24]));
						ret.params2[i].setMaxGreen(byte2int(ret.getDevBuffer()[startbyte + 25], ret.getDevBuffer()[startbyte + 26]));
						ret.params2[i].setSpeed(byte2int(ret.getDevBuffer()[startbyte + 27], ret.getDevBuffer()[startbyte + 28]));
						ret.params2[i].setPosXdir((int)(ret.getDevBuffer()[startbyte + 29] & 0xFF));
						ret.params2[i].setPosXv1((int)(ret.getDevBuffer()[startbyte + 30] & 0xFF));
						ret.params2[i].setPosXv2((int)(ret.getDevBuffer()[startbyte + 31] & 0xFF));
						ret.params2[i].setPosXv3((int)(ret.getDevBuffer()[startbyte + 32] & 0xFF));
						ret.params2[i].setPosYdir((int)(ret.getDevBuffer()[startbyte + 33] & 0xFF));
						ret.params2[i].setPosYv1((int)(ret.getDevBuffer()[startbyte + 34] & 0xFF));
						ret.params2[i].setPosYv2((int)(ret.getDevBuffer()[startbyte + 35] & 0xFF));
						ret.params2[i].setPosYv3((int)(ret.getDevBuffer()[startbyte + 36] & 0xFF));
						
						BRTEntryList.add(ret);
					}
				}
				return ret;
			}
		}

		return ret;
	}
	protected String checkNameFormat(String name) {
		String ret="";
		// check blank position
		//System.out.println("checkNameFormat name="+name);
		if(name.length()>12) ret = name.substring(0, 12);
		else ret = name; //System.out.println("checkNameFormat ret="+ret);
		if(ret.length()<12) {
			for(int i=ret.length();i<12;i++) {
				ret+=" ";
			}
		}
		//System.out.println("checkNameFormat ret="+ret);
		String ret1 = ret.substring(0, 8);
		String ret2 = ret.substring(8, 12);
		try {
			Integer.parseInt(ret2);
			//System.out.println("checkNameFormat ret2="+ret2);
			return ret;
		}catch(Exception e) {
			String ret3 = ret.substring(0,6);
			//System.out.println("checkNameFormat ret3="+ret3);
			return ret3+"      ";
		}
	}
	public int byte2int(byte b1, byte b2)
	{
		return ((b1&0xff)<<8)|(b2&0xff);
	}
	
	public JSONObject entry2JsonObj(Vector<sbCmdBRTEntry> rtnlist) throws Exception {
		JSONObject rtnmap = new JSONObject();
		if (rtnlist != null) {
			ArrayList<Map<String, Object>> al = new ArrayList<Map<String, Object>>();
			int i=0;
			for (Iterator iter = rtnlist.iterator(); iter.hasNext();) {
				sbCmdBRTEntry jsonObject = (sbCmdBRTEntry) iter.next();
				Map<String, Object> m = new HashMap<>();
                m.put("priority", jsonObject.params1[i].getPriority());
                m.put("name", jsonObject.params1[i].getName());
                if(jsonObject.params1[i].getName().length()>6)
                	m.put("seq", jsonObject.params1[i].getName().substring(4, 6));
                else 
                	m.put("seq", "  ");
                m.put("dirFrom", jsonObject.params1[i].getDirectionFrom());
                m.put("dirTo", jsonObject.params1[i].getDirectionTo());
                m.put("anthority", jsonObject.params1[i].getAnthority());
                m.put("switching", jsonObject.params1[i].getSwitching()?1:0);
                m.put("radius", jsonObject.params2[i].getCheckRadius());
                m.put("step", jsonObject.params2[i].getStep());
                m.put("mingreen", jsonObject.params2[i].getMinGreen());
                m.put("maxgreen", jsonObject.params2[i].getMaxGreen());
                m.put("speed", jsonObject.params2[i].getSpeed());
                m.put("posXdir", jsonObject.params2[i].getposXdir());
                m.put("posXv1", jsonObject.params2[i].getposXv1());
                m.put("posXv2", jsonObject.params2[i].getposXv2());
                m.put("posXv3", jsonObject.params2[i].getposXv3());
                m.put("posYdir", jsonObject.params2[i].getposYdir());
                m.put("posYv1", jsonObject.params2[i].getposYv1());
                m.put("posYv2", jsonObject.params2[i].getposYv2());
                m.put("posYv3", jsonObject.params2[i].getposYv3());

				al.add(m);
				i++;
			}
			rtnmap.put("success", "ok");
			rtnmap.put("total", al.size());
			rtnmap.put("rows", al);
		} else {
			rtnmap.put("success", "");
		}
		return rtnmap;
	}

	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		//if(param==null) return null;
		//ProjectID = param.getIntValue("SchemeNo");
		sbCmdBRTEntry rtn = (sbCmdBRTEntry)wsClient.getCmdAnswer_4U(this, signalIP, 0, CMD4U_SingletonSetting.getTimeoutMs());
		if(rtn==null) return null;
		JSONObject rtnmap = this.entry2JsonObj(BRTEntryList);
		return rtnmap;
	}
}
