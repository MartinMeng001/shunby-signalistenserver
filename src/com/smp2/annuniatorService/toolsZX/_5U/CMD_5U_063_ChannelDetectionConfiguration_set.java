package com.smp2.annuniatorService.toolsZX._5U;

import java.util.Iterator;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;

import communicate.ownCommand.ownChannelDetectionConfigurationEntry;
import communicate.ownCommand.ownChannelDetectionConfigurationSetAnswer;
import communicate.ownCommand.ownCommandAnswerBase;
import communicate.ownCommand.ownCommandBase;

import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_5U_063_ChannelDetectionConfiguration_set extends RequestCmdOperationObject {
	public CMD_5U_063_ChannelDetectionConfiguration_set(ownChannelDetectionConfigurationEntry entry) {
		super("SetChannelDetectionConfiguration", (byte) ownCommandBase.ownCommandType.SetUpAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.ChannelDetectionConfiguration.getIndex());
		North = new ChannelDetectionConfiguration_5U((byte) entry.getNorthChanelConfig());
		East = new ChannelDetectionConfiguration_5U((byte) entry.getEastChanelConfig());
		South = new ChannelDetectionConfiguration_5U((byte) entry.getSouthChanelConfig());
		West = new ChannelDetectionConfiguration_5U((byte) entry.getWestChanelConfig());
	}

	public ownCommandAnswerBase Parse_set(JSONObject param) throws Exception {
		// byte [] deviceResultBuffer = new byte[]{CommandType, OperationObject, 0, 0,
		// 0,0,0,0,0,0,0,0,0,0,0};
		int len = param.getJSONArray("Bytes").size();
		byte[] deviceResultBuffer = new byte[len];
		for (int i = 0; i < len; i++)
			deviceResultBuffer[i] = param.getJSONArray("Bytes").getByte(i);
		return new ownChannelDetectionConfigurationSetAnswer(deviceResultBuffer);
	}

	public ChannelDetectionConfiguration_5U North;
	public ChannelDetectionConfiguration_5U East;
	public ChannelDetectionConfiguration_5U South;
	public ChannelDetectionConfiguration_5U West;

	public class ChannelDetectionConfiguration_5U {
		public ChannelDetectionConfiguration_5U(byte config) {
			Lane1 = (config & 0x01);
			Lane2 = (config & 0x02) >> 1;
			Lane3 = (config & 0x04) >> 2;
			Lane4 = (config & 0x08) >> 3;
			Lane5 = (config & 0x10) >> 4;
			Lane6 = (config & 0x20) >> 5;
			Lane7 = (config & 0x40) >> 6;
			Lane8 = (config & 0x80) >> 7;
		}

		public int Lane1;
		public int Lane2;
		public int Lane3;
		public int Lane4;
		public int Lane5;
		public int Lane6;
		public int Lane7;
		public int Lane8;
	}

	public JSONObject Parse_set1(JSONObject params) throws Exception {
		ownCommandAnswerBase ret = Parse_set(params);
		JSONObject retobj = new JSONObject();
		if (ret == null)
			return retobj;
		if (ret.getSucceed()) {
			retobj.put("success", "ok");
		} else {
			retobj.put("success", "");
		}
		return retobj;
	}

	public CMD_5U_063_ChannelDetectionConfiguration_set() {
		super("SetChannelDetectionConfiguration", (byte) ownCommandBase.ownCommandType.SetUpAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.ChannelDetectionConfiguration.getIndex());
	}

	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception {
		if (wsClient == null)
			return null;
		if (param == null)
			return null;
		// jsonobj2params(param);
		ownChannelDetectionConfigurationEntry entry = jsonObj2Entry(param);
		entry2params(entry);
		JSONObject rtnmap = wsClient.setCmdAnswer1_5U(this, signalIP, 1, CMD5U_SingletonSetting.getTimeoutMs());
		// JSONObject rtnmap = this.entry2JsonObj(rtn);
		return rtnmap;
	}

//	protected void jsonobj2params(JSONObject param) {
//    	North = new ChannelDetectionConfiguration_5U((byte)entry.getNorthChanelConfig());
//        East = new ChannelDetectionConfiguration_5U((byte)entry.getEastChanelConfig());
//        South = new ChannelDetectionConfiguration_5U((byte)entry.getSouthChanelConfig());
//        West = new ChannelDetectionConfiguration_5U((byte)entry.getWestChanelConfig());
//	}
	public ownChannelDetectionConfigurationEntry jsonObj2Entry(JSONObject param) throws Exception {
		JSONArray array = param.getJSONArray("signallithts");// JSONArray.fromObject(map.get("signallithts").toString());
		ownChannelDetectionConfigurationEntry OutputConfiguration = new ownChannelDetectionConfigurationEntry();

		OutputConfiguration.setNorthChanel1(false);
		OutputConfiguration.setNorthChanel2(false);
		OutputConfiguration.setNorthChanel3(false);
		OutputConfiguration.setNorthChanel4(false);
		OutputConfiguration.setNorthChanel5(false);
		OutputConfiguration.setNorthChanel6(false);
		OutputConfiguration.setNorthChanel7(false);
		OutputConfiguration.setNorthChanel8(false);

		OutputConfiguration.setEastChanel1(false);
		OutputConfiguration.setEastChanel2(false);
		OutputConfiguration.setEastChanel3(false);
		OutputConfiguration.setEastChanel4(false);
		OutputConfiguration.setEastChanel5(false);
		OutputConfiguration.setEastChanel6(false);
		OutputConfiguration.setEastChanel7(false);
		OutputConfiguration.setEastChanel8(false);

		OutputConfiguration.setSouthChanel1(false);
		OutputConfiguration.setSouthChanel2(false);
		OutputConfiguration.setSouthChanel3(false);
		OutputConfiguration.setSouthChanel4(false);
		OutputConfiguration.setSouthChanel5(false);
		OutputConfiguration.setSouthChanel6(false);
		OutputConfiguration.setSouthChanel7(false);
		OutputConfiguration.setSouthChanel8(false);

		OutputConfiguration.setWestChanel1(false);
		OutputConfiguration.setWestChanel2(false);
		OutputConfiguration.setWestChanel3(false);
		OutputConfiguration.setWestChanel4(false);
		OutputConfiguration.setWestChanel5(false);
		OutputConfiguration.setWestChanel6(false);
		OutputConfiguration.setWestChanel7(false);
		OutputConfiguration.setWestChanel8(false);

		for (Iterator<Object> iter = array.iterator(); iter.hasNext();) {
			JSONObject jsonObject = (JSONObject) iter.next();
			if ((jsonObject.getString("lights").equals("1")) && (jsonObject.getString("direction").equals("1"))) {
				OutputConfiguration.setNorthChanel1(true);
			}
			if ((jsonObject.getString("lights").equals("2")) && (jsonObject.getString("direction").equals("1"))) {
				OutputConfiguration.setNorthChanel2(true);
			}
			if ((jsonObject.getString("lights").equals("3")) && (jsonObject.getString("direction").equals("1"))) {
				OutputConfiguration.setNorthChanel3(true);
			}
			if ((jsonObject.getString("lights").equals("4")) && (jsonObject.getString("direction").equals("1"))) {
				OutputConfiguration.setNorthChanel4(true);
			}
			if ((jsonObject.getString("lights").equals("5")) && (jsonObject.getString("direction").equals("1"))) {
				OutputConfiguration.setNorthChanel5(true);
			}
			if ((jsonObject.getString("lights").equals("6")) && (jsonObject.getString("direction").equals("1"))) {
				OutputConfiguration.setNorthChanel6(true);
			}
			if ((jsonObject.getString("lights").equals("7")) && (jsonObject.getString("direction").equals("1"))) {
				OutputConfiguration.setNorthChanel7(true);
			}
			if ((jsonObject.getString("lights").equals("8")) && (jsonObject.getString("direction").equals("1"))) {
				OutputConfiguration.setNorthChanel8(true);
			}

			if ((jsonObject.getString("lights").equals("1")) && (jsonObject.getString("direction").equals("4"))) {
				OutputConfiguration.setEastChanel1(true);
			}
			if ((jsonObject.getString("lights").equals("2")) && (jsonObject.getString("direction").equals("4"))) {
				OutputConfiguration.setEastChanel2(true);
			}
			if ((jsonObject.getString("lights").equals("3")) && (jsonObject.getString("direction").equals("4"))) {
				OutputConfiguration.setEastChanel3(true);
			}
			if ((jsonObject.getString("lights").equals("4")) && (jsonObject.getString("direction").equals("4"))) {
				OutputConfiguration.setEastChanel4(true);
			}
			if ((jsonObject.getString("lights").equals("5")) && (jsonObject.getString("direction").equals("4"))) {
				OutputConfiguration.setEastChanel5(true);
			}
			if ((jsonObject.getString("lights").equals("6")) && (jsonObject.getString("direction").equals("4"))) {
				OutputConfiguration.setEastChanel6(true);
			}
			if ((jsonObject.getString("lights").equals("7")) && (jsonObject.getString("direction").equals("4"))) {
				OutputConfiguration.setEastChanel7(true);
			}
			if ((jsonObject.getString("lights").equals("8")) && (jsonObject.getString("direction").equals("4"))) {
				OutputConfiguration.setEastChanel8(true);
			}

			if ((jsonObject.getString("lights").equals("1")) && (jsonObject.getString("direction").equals("7"))) {
				OutputConfiguration.setSouthChanel1(true);
			}
			if ((jsonObject.getString("lights").equals("2")) && (jsonObject.getString("direction").equals("7"))) {
				OutputConfiguration.setSouthChanel2(true);
			}
			if ((jsonObject.getString("lights").equals("3")) && (jsonObject.getString("direction").equals("7"))) {
				OutputConfiguration.setSouthChanel3(true);
			}
			if ((jsonObject.getString("lights").equals("4")) && (jsonObject.getString("direction").equals("7"))) {
				OutputConfiguration.setSouthChanel4(true);
			}
			if ((jsonObject.getString("lights").equals("5")) && (jsonObject.getString("direction").equals("7"))) {
				OutputConfiguration.setSouthChanel5(true);
			}
			if ((jsonObject.getString("lights").equals("6")) && (jsonObject.getString("direction").equals("7"))) {
				OutputConfiguration.setSouthChanel6(true);
			}
			if ((jsonObject.getString("lights").equals("7")) && (jsonObject.getString("direction").equals("7"))) {
				OutputConfiguration.setSouthChanel7(true);
			}
			if ((jsonObject.getString("lights").equals("8")) && (jsonObject.getString("direction").equals("7"))) {
				OutputConfiguration.setSouthChanel8(true);
			}

			if ((jsonObject.getString("lights").equals("1")) && (jsonObject.getString("direction").equals("A"))) {
				OutputConfiguration.setWestChanel1(true);
			}
			if ((jsonObject.getString("lights").equals("2")) && (jsonObject.getString("direction").equals("A"))) {
				OutputConfiguration.setWestChanel2(true);
			}
			if ((jsonObject.getString("lights").equals("3")) && (jsonObject.getString("direction").equals("A"))) {
				OutputConfiguration.setWestChanel3(true);
			}
			if ((jsonObject.getString("lights").equals("4")) && (jsonObject.getString("direction").equals("A"))) {
				OutputConfiguration.setWestChanel4(true);
			}
			if ((jsonObject.getString("lights").equals("5")) && (jsonObject.getString("direction").equals("A"))) {
				OutputConfiguration.setWestChanel5(true);
			}
			if ((jsonObject.getString("lights").equals("6")) && (jsonObject.getString("direction").equals("A"))) {
				OutputConfiguration.setWestChanel6(true);
			}
			if ((jsonObject.getString("lights").equals("7")) && (jsonObject.getString("direction").equals("A"))) {
				OutputConfiguration.setWestChanel7(true);
			}
			if ((jsonObject.getString("lights").equals("8")) && (jsonObject.getString("direction").equals("A"))) {
				OutputConfiguration.setWestChanel8(true);
			}
		}
		return OutputConfiguration;
	}

	protected void entry2params(ownChannelDetectionConfigurationEntry entry) {
		North = new ChannelDetectionConfiguration_5U((byte) entry.getNorthChanelConfig());
		East = new ChannelDetectionConfiguration_5U((byte) entry.getEastChanelConfig());
		South = new ChannelDetectionConfiguration_5U((byte) entry.getSouthChanelConfig());
		West = new ChannelDetectionConfiguration_5U((byte) entry.getWestChanelConfig());
	}
}
