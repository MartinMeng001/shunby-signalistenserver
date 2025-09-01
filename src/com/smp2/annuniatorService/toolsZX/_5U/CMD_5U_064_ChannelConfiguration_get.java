package com.smp2.annuniatorService.toolsZX._5U;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.smp.sysSet.domain.Signallights;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

import communicate.ownCommand.ownChannelConfigurationEntry;
import communicate.ownCommand.ownChannelConfigurationEntry.ChannelConfiguration;
import communicate.ownCommand.ownCommandBase;
import communicate.ownCommand.ownLaneDirection;

public class CMD_5U_064_ChannelConfiguration_get extends RequestCmdOperationObject {
	public CMD_5U_064_ChannelConfiguration_get() {
		super("GetChannelConfiguration", (byte) ownCommandBase.ownCommandType.InquireSucceedAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.ChannelConfiguration.getIndex());
	}

	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		int sigid = param.getIntValue("SIGID");
		JSONArray array = param.getJSONArray("signallithts");
		if(array==null || array.size()==0) {
			return wsClient.getCmdAnswer1_5U(this, signalIP, 1, CMD5U_SingletonSetting.getTimeoutMs());
		}
		//ownSignalBaseInformationEntry rtn = (ownSignalBaseInformationEntry)wsClient.getCmdAnswer_5U(this, signalIP, 1, 5000);
		JSONObject rtnmap = this.entry2JsonObj(signalIP, sigid, array, wsClient);
		return rtnmap;
	}
	
	protected void resetlight2(Signallights model, String direction, String light, int code) {
		model.setDirection(light.equals("0") ? "" : direction);
		model.setLights(light.equals("0") ? "" : light);
		model.setAvailable(light.equals("0") ? "0" : "1");
		model.setCode(String.valueOf(code));
	}

	protected List<Signallights> GetLights2(List<Signallights> modellist, String signalIP,
			WebSocketClientStart wsClient) throws Exception {
		boolean flag_comm = true;
		CMD_5U_064_ChannelConfiguration_get cmd = new CMD_5U_064_ChannelConfiguration_get();
		ownChannelConfigurationEntry ret = (ownChannelConfigurationEntry) wsClient.getCmdAnswer_5U(cmd, signalIP, 1,
				5000);
		if (ret.getSucceed()) {
			for (int i = 0; i < 32; i++) {
				((Signallights) modellist.get(i)).setDirection("");
				((Signallights) modellist.get(i)).setLights("");
				((Signallights) modellist.get(i)).setAvailable("0");
				((Signallights) modellist.get(i)).setCode(String.valueOf(i + 1));
			}
			for (int i = 0; i < ret.GetChannelConfigurationVectorSize(); i++) {
				if (ret.channelConfigurationVector.get(i).northChanne.getLaneDirection().getValue() != 0) {
					resetlight2((Signallights) modellist.get(i), "1",
							String.valueOf(
									ret.channelConfigurationVector.get(i).northChanne.getLaneDirection().getValue2()),
							i + 1);
				} else if (ret.channelConfigurationVector.get(i).eastChanne.getLaneDirection().getValue() != 0) {
					resetlight2((Signallights) modellist.get(i), "4",
							String.valueOf(
									ret.channelConfigurationVector.get(i).eastChanne.getLaneDirection().getValue2()),
							i + 1);
				} else if (ret.channelConfigurationVector.get(i).southChanne.getLaneDirection().getValue() != 0) {
					resetlight2((Signallights) modellist.get(i), "7",
							String.valueOf(
									ret.channelConfigurationVector.get(i).southChanne.getLaneDirection().getValue2()),
							i + 1);
				} else if (ret.channelConfigurationVector.get(i).westChanne.getLaneDirection().getValue() != 0) {
					resetlight2((Signallights) modellist.get(i), "A",
							String.valueOf(
									ret.channelConfigurationVector.get(i).westChanne.getLaneDirection().getValue2()),
							i + 1);
				}
			}
		} else {
			flag_comm = false;
		}
		if (flag_comm == false)
			return null;
		return modellist;
	}

	public JSONObject entry2JsonObj(String signalIP, int sigid, JSONArray array, WebSocketClientStart wsClient)
			throws Exception {
		Map<String, Object> map = new HashMap<>();
		List<Signallights> list = new ArrayList<>();
		for (java.util.Iterator<Object> iter = array.iterator(); iter.hasNext();) {
			JSONObject jsonObject = (JSONObject) iter.next();
			list.add((Signallights) JSONObject.toJavaObject(jsonObject, Signallights.class));
		}
		list = GetLights2(list, signalIP, wsClient);
		Map<String, Object> rtnmap = new HashMap<>();
		if (list == null) {
			rtnmap.put("success", "");
		} else {
			ArrayList<Object> al = new ArrayList<>();

			for (int i = 0; i < list.size(); i++) {
				if (i >= 32)
					break;
				Map<String, Object> m = new HashMap<>();
				m.put("itemid", Long.valueOf(((Signallights) list.get(i)).getItemid()));
				m.put("code",
						((Signallights) list.get(i)).getCode() == null ? "" : ((Signallights) list.get(i)).getCode());
				m.put("seq",
						((Signallights) list.get(i)).getSeq() == null ? "" : ((Signallights) list.get(i)).getSeq());
				m.put("lights", ((Signallights) list.get(i)).getLights() == null ? ""
						: ((Signallights) list.get(i)).getLights());
				m.put("direction", ((Signallights) list.get(i)).getDirection() == null ? ""
						: ((Signallights) list.get(i)).getDirection());
				m.put("haswrite", ((Signallights) list.get(i)).getHaswrite() == null ? ""
						: ((Signallights) list.get(i)).getHaswrite());
				m.put("available", ((Signallights) list.get(i)).getAvailable() == null ? ""
						: ((Signallights) list.get(i)).getAvailable());
				al.add(m);
			}
			rtnmap.put("success", "ok");
			rtnmap.put("total", Integer.valueOf(al.size()));
			rtnmap.put("rows", al);
		}
		return JSONObject.parseObject(JSON.toJSONString(rtnmap));
	}

	public ownChannelConfigurationEntry Parse_get(JSONObject param) throws Exception {
		byte[] deviceResultBuffer = new byte[] { 4, OperationObject, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 };
		ownChannelConfigurationEntry ret = new ownChannelConfigurationEntry(deviceResultBuffer);
		if (param != null && param.getJSONArray("Bytes") != null) {
			byte[] tmp = GetResultData(param.getJSONArray("Bytes"));
			ret = new ownChannelConfigurationEntry(tmp);
			if (ret.getSucceed()) {
				int i = 2;
				while (i < tmp.length) {
					ChannelConfiguration p = ret.getChannelConfiguration();

					p.northChanne.setLaneDirection(new ownLaneDirection((int) tmp[i] & 0xFF));
					p.eastChanne.setLaneDirection(new ownLaneDirection((int) tmp[i + 1] & 0xFF));
					p.southChanne.setLaneDirection(new ownLaneDirection((int) tmp[i + 2] & 0xFF));
					p.westChanne.setLaneDirection(new ownLaneDirection((int) tmp[i + 3] & 0xFF));
					ret.channelConfigurationVector.add(p);
					i = i + 4;
					if (ret.channelConfigurationVector.size() == 32)
						break;
				}
			}
			return ret;
		}
		return ret;
	}
	public JSONObject Parse_get1(JSONObject param) throws Exception {
		JSONObject ret = new JSONObject();
		if (param != null && param.getJSONArray("Bytes") != null) {
			JSONArray array = data2StdFormat(param.getJSONArray("ChannelConfiguration"));
			ret.put("success", "ok");
			ret.put("rows", array);
			return ret;
		}
		ret.put("success", "");
		return null;
	}
	
	protected JSONArray data2StdFormat(JSONArray orgDataArray) {
		JSONArray retArray = new JSONArray();
		int channel = 1;
		for(Object item : orgDataArray) {
			JSONObject obj = getDataStdDataItem(channel, (JSONObject)item);
			retArray.add(obj);
			channel++;	
		}
		return retArray;
	}
	protected JSONObject getDataStdDataItem(int channel, JSONObject orgDataItem) {
		String light = getStdLight(orgDataItem.getJSONArray("East"));
		if("".equals(light)==false) return makeNewItem(channel, "east", light);
		light = getStdLight(orgDataItem.getJSONArray("West"));
		if("".equals(light)==false) return makeNewItem(channel, "west", light);
		light = getStdLight(orgDataItem.getJSONArray("South"));
		if("".equals(light)==false) return makeNewItem(channel, "south", light);
		light = getStdLight(orgDataItem.getJSONArray("North"));
		if("".equals(light)==false) return makeNewItem(channel, "north", light);
		return makeNewItem(channel, "", "");
	}
	protected String getStdLight(JSONArray lightArray) {
		String ret = "";
		if(lightArray==null) return ret;
		if(lightArray.getInteger(0)!=0) ret = "go";
		else if(lightArray.getInteger(1)!=0) ret = "left";
		else if(lightArray.getInteger(2)!=0) ret = "right";
		else if(lightArray.getInteger(3)!=0) ret = "person";
		else if(lightArray.getInteger(4)!=0) ret = "bicycle";
		else if(lightArray.getInteger(5)!=0) ret = "turnback";
		else if(lightArray.getInteger(6)!=0) ret = "ext1";
		else if(lightArray.getInteger(7)!=0) ret = "ext2";
		return ret;
	}
	protected JSONObject makeNewItem(int channel, String direction, String light) {
		JSONObject ret = new JSONObject();
		ret.put("channel", channel);
		ret.put("direction", direction);
		ret.put("light", light);
		return ret;
	}
}
