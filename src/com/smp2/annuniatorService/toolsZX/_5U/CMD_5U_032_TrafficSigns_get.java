package com.smp2.annuniatorService.toolsZX._5U;

import java.util.Vector;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import communicate.ownCommand.ownCommandBase;
import communicate.ownCommand.ownTrafficSignsEntry;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_5U_032_TrafficSigns_get extends RequestCmdOperationObject {
	public CMD_5U_032_TrafficSigns_get(int QueryCount, int[] SignNo) {
		super("GetTrafficSigns", (byte) ownCommandBase.ownCommandType.InquireSucceedAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.TrafficSigns.getIndex());
		for (int i = 0; i < SignNo.length; i++) {
			Signs.add(Integer.valueOf(SignNo[i]));
		}
	}
	public CMD_5U_032_TrafficSigns_get() {
		super("GetTrafficSigns", (byte) ownCommandBase.ownCommandType.InquireSucceedAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.TrafficSigns.getIndex());
	}

	public Vector<Integer> Signs = new Vector<Integer>();

	public ownTrafficSignsEntry Parse_get(JSONObject param) throws Exception {
		byte[] deviceResultBuffer = new byte[] { 4, OperationObject, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 };
		ownTrafficSignsEntry ret = new ownTrafficSignsEntry(deviceResultBuffer);
		if (param != null && param.getJSONArray("Bytes") != null) {
			byte[] tmp = GetResultData(param.getJSONArray("Bytes"));
			ret = new ownTrafficSignsEntry(tmp);
			if (ret.getSucceed()) {
				int i = 3;
				while (i < tmp.length) {
					ownTrafficSignsEntry.ownTrafficSigns p = ret.NewTrafficSigns();

					p.Number = (tmp[i] & 0xFF);
					p.Type = (tmp[(i + 1)] & 0xFF);

					p.Enabled = ((tmp[(i + 2)] & 0xFF) == 1);

					p.IOGroupNumber = (tmp[(i + 3)] & 0xFF);
					p.IONumber = (tmp[(i + 4)] & 0xFF);
					p.DayplanNo = (tmp[(i + 5)] & 0xFF);
					ret.TrafficSigns.add(p);
					i += 6;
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
		//JSONArray array = param.getJSONArray("SignNo");
//		for (int i = 0; i < 32; i++) {
//			Signs.add(i+1);
//		}
		int sigid = param.getIntValue("SIGID");
		ownTrafficSignsEntry rtn = (ownTrafficSignsEntry) wsClient.getCmdAnswer_5U(this, signalIP, 1, CMD5U_SingletonSetting.getTimeoutMs());
		if(rtn==null) return null;
		JSONObject rtnmap = this.entry2JsonObj(rtn, sigid, signalIP, wsClient);
		return rtnmap;
	}

	protected JSONObject entry2item(ownTrafficSignsEntry.ownTrafficSigns ots, JSONObject obj) {
		JSONObject ret = new JSONObject();
		ret.put("Number", ots.Number);
		ret.put("DayplanNo", ots.DayplanNo);
		ret.put("Enabled", ots.Enabled?1:0);
		ret.put("IOGroupNumber", ots.IOGroupNumber);
		ret.put("IONumber", ots.IONumber);
		ret.put("Type", ots.Type);
		ret.put("Dayplan", obj);
		return ret;
	}
	public JSONObject entry2JsonObj(ownTrafficSignsEntry rtn, int id, String signalIP, WebSocketClientStart wsClient)
			throws Exception {
		JSONObject rtnmap = new JSONObject();
		JSONArray array = new JSONArray();
		if (rtn.getSucceed()) {
			//List<Signalexoutput> arrlist = new SignalExoutputService().FindBySingalId(Integer.valueOf(id));
			//List<Integer> arrId = new ArrayList<>();
			for (int i = 0; i < rtn.PhaseCount(); i++) {
				JSONObject objitem = null;			
				ownTrafficSignsEntry.ownTrafficSigns ots = (ownTrafficSignsEntry.ownTrafficSigns) rtn.TrafficSigns.get(i);
				CMD_5U_031_TrafficSignsDayplan_get item = new CMD_5U_031_TrafficSignsDayplan_get(ots.DayplanNo);
				//int index = (ots.IOGroupNumber - 1) * 8 + ots.IONumber - 1;
				//Signalexoutput signalexoutput = (Signalexoutput) arrlist.get(index);
				//Signalexoutput signalexoutput = (Signalexoutput) arrlist.get(0);
				JSONObject dataitem = item.setData(signalIP, wsClient);
				//arrId.add(Integer.valueOf(index));
				objitem = entry2item(ots, dataitem);
				array.add(objitem);
			}
//			for (int i = 0; i < arrlist.size(); i++) {
//				Signalexoutput signalexoutput = (Signalexoutput) arrlist.get(i);
//				boolean isExists = false;
//				for (int j = 0; j < arrId.size(); j++) {
//					if (i == ((Integer) arrId.get(j)).intValue()) {
//						isExists = true;
//					}
//				}
//				if (!isExists) {
//					Set signalexoutputtimes = new HashSet();
//					signalexoutput.setSignalexoutputtimes(signalexoutputtimes);
//					signalexoutput.setAvailable("0");
//					new SignalExoutputService().UpdateOne(signalexoutput);
//				}
//			}
			rtnmap.put("rows", array);
			rtnmap.put("success", "ok");
		} else {
			rtnmap.put("success", "");
		}
		return rtnmap;
	}
}
