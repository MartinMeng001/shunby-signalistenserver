package com.smp2.annuniatorService.toolsZX._5U;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import com.alibaba.fastjson.JSONObject;

import communicate.ownCommand.ownCommandBase;
import communicate.ownCommand.ownLightGroupBrightnessEntry;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_5U_044_LightGroupBrightness_get extends RequestCmdOperationObject {
	public CMD_5U_044_LightGroupBrightness_get() {
		super("GetLightGroupBrightness", (byte) ownCommandBase.ownCommandType.InquireSucceedAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.LightGroupBrightness.getIndex());
	}

	public ownLightGroupBrightnessEntry Parse_get(JSONObject param) throws Exception {
		byte[] deviceResultBuffer = new byte[] { 4, OperationObject, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 };
		ownLightGroupBrightnessEntry ret = new ownLightGroupBrightnessEntry(deviceResultBuffer);
		if (param != null && param.getJSONArray("Bytes") != null) {
			byte[] tmp = GetResultData(param.getJSONArray("Bytes"));
			ret = new ownLightGroupBrightnessEntry(tmp);
			if (ret.getSucceed()) {
				ret.LightGroupBrightnessEntryItems.clear();
				for (int i = 3; i < tmp.length; i++) {
					ownLightGroupBrightnessEntry.LightGroupBrightnessEntry e = ret.NewItem();
					e.LightGroupBrightnessNo = (tmp[i] & 0xFF);
					e.LightGroupBrightnessHour = (tmp[(i + 1)] & 0xFF);
					e.LightGroupBrightnessMinute = (tmp[(i + 2)] & 0xFF);
					e.LightGroupBrightnessSecond = (tmp[(i + 3)] & 0xFF);
					e.LightGroupBrightnessLevel = (tmp[(i + 4)] & 0xFF);
					ret.LightGroupBrightnessEntryItems.add(e);
					i += 4;
				}
			}

			return ret;
		}
		return ret;
	}
	
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception {
		if (wsClient == null)
			return null;
//		if (param == null)
//			return null;
//		int sigid = param.getIntValue("SIGID");
		ownLightGroupBrightnessEntry rtn = (ownLightGroupBrightnessEntry) wsClient.getCmdAnswer_5U(this, signalIP, 1, CMD5U_SingletonSetting.getTimeoutMs());
		if(rtn==null) return null;
		JSONObject rtnmap = this.entry2JsonObj(rtn);
		return rtnmap;
	}

	public JSONObject entry2JsonObj(ownLightGroupBrightnessEntry rtn) throws Exception {
		JSONObject rtnmap = new JSONObject();

		if (rtn.getSucceed()) {
	         rtnmap.put("success", "ok");
	         ArrayList<Map<String, String>> al = new ArrayList<>();
	         for(int i=0;i<rtn.LightGroupBrightnessEntryItems.size();i++) {
	        	 Map<String, String> m = new HashMap<>();
	        	 m.put("BrightnessNo", String.valueOf(rtn.LightGroupBrightnessEntryItems.get(i).LightGroupBrightnessNo));
	        	 m.put("BrightnessHour", String.valueOf(rtn.LightGroupBrightnessEntryItems.get(i).LightGroupBrightnessHour));
	        	 m.put("BrightnessMinute", String.valueOf(rtn.LightGroupBrightnessEntryItems.get(i).LightGroupBrightnessMinute));
	        	 m.put("BrightnessSecond", String.valueOf(rtn.LightGroupBrightnessEntryItems.get(i).LightGroupBrightnessSecond));
	        	 m.put("BrightnessLevel", String.valueOf(rtn.LightGroupBrightnessEntryItems.get(i).LightGroupBrightnessLevel));
	        	 al.add(m);
	         }
	         rtnmap.put("totals", al.size());
	         rtnmap.put("rows", al);
		} else {
			rtnmap.put("success", "");
		}
		return rtnmap;
	}
}
