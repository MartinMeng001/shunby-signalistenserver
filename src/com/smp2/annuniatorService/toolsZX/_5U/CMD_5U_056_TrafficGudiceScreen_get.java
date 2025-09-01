package com.smp2.annuniatorService.toolsZX._5U;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import com.alibaba.fastjson.JSONObject;

import communicate.ownCommand.ownCommandBase;
import communicate.ownCommand.ownTrafficGudiceScreenEntry;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_5U_056_TrafficGudiceScreen_get extends RequestCmdOperationObject {
	public CMD_5U_056_TrafficGudiceScreen_get(int screenNo) {
		super("GetTrafficGudiceScreen", (byte) ownCommandBase.ownCommandType.InquireSucceedAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.TrafficGudiceScreen.getIndex());
		ScreenNo = screenNo;
	}
	public CMD_5U_056_TrafficGudiceScreen_get() {
		super("GetTrafficGudiceScreen", (byte) ownCommandBase.ownCommandType.InquireSucceedAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.TrafficGudiceScreen.getIndex());
	}

	public int ScreenNo;

	public ownTrafficGudiceScreenEntry Parse_get(JSONObject param) throws Exception {
		byte[] deviceResultBuffer = new byte[] { 4, OperationObject, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 };
		ownTrafficGudiceScreenEntry ret = new ownTrafficGudiceScreenEntry(deviceResultBuffer);
		if (param != null && param.getJSONArray("Bytes") != null) {
			byte[] tmp = GetResultData(param.getJSONArray("Bytes"));
			ret = new ownTrafficGudiceScreenEntry(tmp);
			if (ret.getSucceed()) {
				int i = 3;
				while (i < tmp.length) {
					ownTrafficGudiceScreenEntry.ownTrafficGudiceScreen p = ret.NewownTrafficGudiceScreen();
					p.screenNo = (tmp[i] & 0xFF);
					p.screenIP = ((tmp[(i + 1)] & 0xFF) + "." + (tmp[(i + 2)] & 0xFF) + "." + (tmp[(i + 3)] & 0xFF)
							+ "." + (tmp[(i + 4)] & 0xFF));
					p.screenPort = String.valueOf(
							byteArrayToInt(new byte[] { (byte) (tmp[(i + 5)] & 0xFF), (byte) (tmp[(i + 6)] & 0xFF) }));
					ret.screens.add(p);
					i += 7;
				}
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
		ScreenNo = param.getIntValue("screenNo");
//		int sigid = param.getIntValue("SIGID");
		ownTrafficGudiceScreenEntry rtn = (ownTrafficGudiceScreenEntry) wsClient.getCmdAnswer_5U(this, signalIP, 1, CMD5U_SingletonSetting.getTimeoutMs());
		if(rtn==null) return null;
		JSONObject rtnmap = this.entry2JsonObj(rtn);
		return rtnmap;
	}

	public JSONObject entry2JsonObj(ownTrafficGudiceScreenEntry rtn) throws Exception {
		JSONObject rtnmap = new JSONObject();

		if (rtn.getSucceed()) {
			ArrayList<Map<String, Object>> al = new ArrayList<>();
			try {
				for(int i =0; i<rtn.screensCount();i++)
				{
					Map<String, Object> m = new HashMap<>();		
					m.put("screenNO", rtn.screens.elementAt(i).screenNo);
					m.put("screenIP", rtn.screens.elementAt(i).screenIP);
					m.put("screenPort", rtn.screens.elementAt(i).screenPort);
					al.add(m);
				}
				rtnmap.put("total", al.size());
				rtnmap.put("rows", al);
				rtnmap.put("success", "ok");
			} catch (Exception e) {
				rtnmap.put("success", "");
			}
		} else {
			rtnmap.put("success", "");
		}
		return rtnmap;
	}
}
