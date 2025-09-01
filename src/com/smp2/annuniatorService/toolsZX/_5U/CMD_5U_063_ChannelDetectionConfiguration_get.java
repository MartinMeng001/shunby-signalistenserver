package com.smp2.annuniatorService.toolsZX._5U;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import com.alibaba.fastjson.JSONObject;

import communicate.ownCommand.ownChannelDetectionConfigurationEntry;
import communicate.ownCommand.ownCommandBase;

import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_5U_063_ChannelDetectionConfiguration_get extends RequestCmdOperationObject {
	public CMD_5U_063_ChannelDetectionConfiguration_get() {
		super("GetChannelDetectionConfiguration", (byte) ownCommandBase.ownCommandType.InquireSucceedAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.ChannelDetectionConfiguration.getIndex());

	}

	public ownChannelDetectionConfigurationEntry Parse_get(JSONObject param) throws Exception {
		byte[] deviceResultBuffer = new byte[] { 4, OperationObject, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 };
		ownChannelDetectionConfigurationEntry ret = new ownChannelDetectionConfigurationEntry(deviceResultBuffer);
		if (param != null && param.getJSONArray("Bytes") != null) {
			byte[] tmp = GetResultData(param.getJSONArray("Bytes"));
			ret = new ownChannelDetectionConfigurationEntry(tmp);
			if (ret.getSucceed()) {
				ret.setNorthChanelConfig(tmp[2] & 0xFF);
				ret.setEastChanelConfig(tmp[3] & 0xFF);
				ret.setSouthChanelConfig(tmp[4] & 0xFF);
				ret.setWestChanelConfig(tmp[5] & 0xFF);
			}
			return ret;
		}
		return ret;
	}
	
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception {
		if (wsClient == null)
			return null;
		if (param == null)
			return null;
		int sigid = param.getIntValue("SIGID");
		ownChannelDetectionConfigurationEntry rtn = (ownChannelDetectionConfigurationEntry) wsClient.getCmdAnswer_5U(this,
				signalIP, 1, CMD5U_SingletonSetting.getTimeoutMs());
		if(rtn==null) return null;
		JSONObject rtnmap = this.entry2JsonObj(rtn, sigid);
		return rtnmap;
	}

	public JSONObject entry2JsonObj(ownChannelDetectionConfigurationEntry rtn, int id) throws Exception {
		JSONObject rtnmap = new JSONObject();
		ArrayList<Object> al = new ArrayList<>();
		if (rtn.getSucceed()) {
			al.add(GetChannelMap("1",rtn.getNorthChanel1(),1));
			al.add(GetChannelMap("1",rtn.getNorthChanel2(),2));
			al.add(GetChannelMap("1",rtn.getNorthChanel3(),3));
			al.add(GetChannelMap("1",rtn.getNorthChanel4(),4));
			al.add(GetChannelMap("1",rtn.getNorthChanel5(),5));
			al.add(GetChannelMap("1",rtn.getNorthChanel6(),6));
			al.add(GetChannelMap("1",rtn.getNorthChanel7(),7));
			al.add(GetChannelMap("1",rtn.getNorthChanel8(),8));
			
			al.add(GetChannelMap("4",rtn.getEastChanel1(),1));
			al.add(GetChannelMap("4",rtn.getEastChanel2(),2));
			al.add(GetChannelMap("4",rtn.getEastChanel3(),3));
			al.add(GetChannelMap("4",rtn.getEastChanel4(),4));
			al.add(GetChannelMap("4",rtn.getEastChanel5(),5));
			al.add(GetChannelMap("4",rtn.getEastChanel6(),6));
			al.add(GetChannelMap("4",rtn.getEastChanel7(),7));
			al.add(GetChannelMap("4",rtn.getEastChanel8(),8));
			
			al.add(GetChannelMap("7",rtn.getSouthChanel1(),1));
			al.add(GetChannelMap("7",rtn.getSouthChanel2(),2));
			al.add(GetChannelMap("7",rtn.getSouthChanel3(),3));
			al.add(GetChannelMap("7",rtn.getSouthChanel4(),4));
			al.add(GetChannelMap("7",rtn.getSouthChanel5(),5));
			al.add(GetChannelMap("7",rtn.getSouthChanel6(),6));
			al.add(GetChannelMap("7",rtn.getSouthChanel7(),7));
			al.add(GetChannelMap("7",rtn.getSouthChanel8(),8));
			
			al.add(GetChannelMap("A",rtn.getWestChanel1(),1));
			al.add(GetChannelMap("A",rtn.getWestChanel2(),2));
			al.add(GetChannelMap("A",rtn.getWestChanel3(),3));
			al.add(GetChannelMap("A",rtn.getWestChanel4(),4));
			al.add(GetChannelMap("A",rtn.getWestChanel5(),5));
			al.add(GetChannelMap("A",rtn.getWestChanel6(),6));
			al.add(GetChannelMap("A",rtn.getWestChanel7(),7));
			al.add(GetChannelMap("A",rtn.getWestChanel8(),8));
			rtnmap.put("total", al.size());
			rtnmap.put("rows", al);
			rtnmap.put("success", "ok");
		} else {
			rtnmap.put("success", "");
		}
		return rtnmap;
	}
	
	@SuppressWarnings("unchecked")
	private Map<String, Object> GetChannelMap(String direction,boolean light,int index)
	{
		Map<String, Object> m = new HashMap<>();
		m.put("direction", direction);
		m.put("channelIndex", String.valueOf(index));
		m.put("light",light==true? "1":"0");
		return m;
	}
}
