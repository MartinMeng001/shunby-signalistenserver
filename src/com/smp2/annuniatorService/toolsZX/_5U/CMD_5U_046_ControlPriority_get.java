package com.smp2.annuniatorService.toolsZX._5U;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.alibaba.fastjson.JSONObject;
import com.smp.sysSet.domain.Signalcontrolseq;
import com.smp.sysSet.serviceImpl.SignalControlSeqService;

import communicate.ownCommand.ownCommandBase;
import communicate.ownCommand.ownControlPriorityEntry;

import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_5U_046_ControlPriority_get extends RequestCmdOperationObject {
	public CMD_5U_046_ControlPriority_get() {
		super("GetControlPriority", (byte) ownCommandBase.ownCommandType.InquireSucceedAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.ControlPriority.getIndex());
	}

	public ownControlPriorityEntry Parse_get(JSONObject param) throws Exception {
		byte[] deviceResultBuffer = new byte[] { 4, OperationObject, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 };
		ownControlPriorityEntry ret = new ownControlPriorityEntry(deviceResultBuffer);
		if (param != null && param.getJSONArray("Bytes") != null) {
			byte[] tmp = GetResultData(param.getJSONArray("Bytes"));
			ret = new ownControlPriorityEntry(tmp);
			if (ret.getSucceed()) {
				int v = tmp[2] & 0xFF;

				ret.ConfigurationHRCD = BitValue(v, 1);
				ret.EnabledHRCD = BitValue(v, 2);

				ret.Role1 = (tmp[3] & 0xFF);
				ret.Role2 = (tmp[4] & 0xFF);
				ret.Role3 = (tmp[5] & 0xFF);
				ret.Role4 = (tmp[6] & 0xFF);
				ret.Role5 = (tmp[7] & 0xFF);
				ret.Role6 = (tmp[8] & 0xFF);
				ret.Role7 = (tmp[9] & 0xFF);
				ret.Role8 = (tmp[10] & 0xFF);
				ret.Role9 = (tmp[11] & 0xFF);
				ret.Role10 = (tmp[12] & 0xFF);
				ret.Role11 = (tmp[13] & 0xFF);
				ret.Role12 = (tmp[14] & 0xFF);
				ret.Role13 = (tmp[15] & 0xFF);
				ret.Role14 = (tmp[16] & 0xFF);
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
		ownControlPriorityEntry rtn = (ownControlPriorityEntry) wsClient.getCmdAnswer_5U(this, signalIP, 1, CMD5U_SingletonSetting.getTimeoutMs());
		if(rtn==null) return null;
		JSONObject rtnmap = this.entry2JsonObj(rtn, sigid);
		return rtnmap;
	}

	public JSONObject entry2JsonObj(ownControlPriorityEntry rtn, int id) throws Exception {
		JSONObject rtnmap = new JSONObject();

		if (rtn.getSucceed()) {
			List<Signalcontrolseq> arrlist = new SignalControlSeqService().FindBySingalId(Integer.valueOf(id));
			ArrayList<Object> al = new ArrayList<>();
			for (int i = 0; i < arrlist.size(); i++) {
				Map<String, Object> item = new HashMap<>();
				switch (i + 1) {
					case 1:
						((Signalcontrolseq) arrlist.get(i)).setAvailable(rtn.Role1 > 0 ? "1" : "0");
						((Signalcontrolseq) arrlist.get(i)).setSeq(Integer.valueOf(rtn.Role1));
						item.put("index", i+1);
						item.put("available", rtn.Role1 > 0 ? "1" : "0");
						item.put("seq", rtn.Role1);
						break;
					case 2:
						((Signalcontrolseq) arrlist.get(i)).setAvailable(rtn.Role2 > 0 ? "1" : "0");
						((Signalcontrolseq) arrlist.get(i)).setSeq(Integer.valueOf(rtn.Role2));
						item.put("index", i+1);
						item.put("available", rtn.Role2 > 0 ? "1" : "0");
						item.put("seq", rtn.Role2);
						break;
					case 3:
						((Signalcontrolseq) arrlist.get(i)).setAvailable(rtn.Role3 > 0 ? "1" : "0");
						((Signalcontrolseq) arrlist.get(i)).setSeq(Integer.valueOf(rtn.Role3));
						item.put("index", i+1);
						item.put("available", rtn.Role3 > 0 ? "1" : "0");
						item.put("seq", rtn.Role3);
						break;
					case 4:
						((Signalcontrolseq) arrlist.get(i)).setAvailable(rtn.Role4 > 0 ? "1" : "0");
						((Signalcontrolseq) arrlist.get(i)).setSeq(Integer.valueOf(rtn.Role4));
						item.put("index", i+1);
						item.put("available", rtn.Role4 > 0 ? "1" : "0");
						item.put("seq", rtn.Role4);
						break;
					case 5:
						((Signalcontrolseq) arrlist.get(i)).setAvailable(rtn.Role5 > 0 ? "1" : "0");
						((Signalcontrolseq) arrlist.get(i)).setSeq(Integer.valueOf(rtn.Role5));
						item.put("index", i+1);
						item.put("available", rtn.Role5 > 0 ? "1" : "0");
						item.put("seq", rtn.Role5);
						break;
					case 6:
						((Signalcontrolseq) arrlist.get(i)).setAvailable(rtn.Role6 > 0 ? "1" : "0");
						((Signalcontrolseq) arrlist.get(i)).setSeq(Integer.valueOf(rtn.Role6));
						item.put("index", i+1);
						item.put("available", rtn.Role6 > 0 ? "1" : "0");
						item.put("seq", rtn.Role6);
						break;
					case 7:
						((Signalcontrolseq) arrlist.get(i)).setAvailable(rtn.Role7 > 0 ? "1" : "0");
						((Signalcontrolseq) arrlist.get(i)).setSeq(Integer.valueOf(rtn.Role7));
						item.put("index", i+1);
						item.put("available", rtn.Role7 > 0 ? "1" : "0");
						item.put("seq", rtn.Role7);
						break;
					case 8:
						((Signalcontrolseq) arrlist.get(i)).setAvailable(rtn.Role8 > 0 ? "1" : "0");
						((Signalcontrolseq) arrlist.get(i)).setSeq(Integer.valueOf(rtn.Role8));
						item.put("index", i+1);
						item.put("available", rtn.Role8 > 0 ? "1" : "0");
						item.put("seq", rtn.Role8);
						break;
					case 9:
						((Signalcontrolseq) arrlist.get(i)).setAvailable(rtn.Role9 > 0 ? "1" : "0");
						((Signalcontrolseq) arrlist.get(i)).setSeq(Integer.valueOf(rtn.Role9));
						item.put("index", i+1);
						item.put("available", rtn.Role9 > 0 ? "1" : "0");
						item.put("seq", rtn.Role9);
						break;
					case 10:
						((Signalcontrolseq) arrlist.get(i)).setAvailable(rtn.Role10 > 0 ? "1" : "0");
						((Signalcontrolseq) arrlist.get(i)).setSeq(Integer.valueOf(rtn.Role10));
						item.put("index", i+1);
						item.put("available", rtn.Role10 > 0 ? "1" : "0");
						item.put("seq", rtn.Role10);
						break;
					case 11:
						((Signalcontrolseq) arrlist.get(i)).setAvailable(rtn.Role11 > 0 ? "1" : "0");
						((Signalcontrolseq) arrlist.get(i)).setSeq(Integer.valueOf(rtn.Role11));
						item.put("index", i+1);
						item.put("available", rtn.Role11 > 0 ? "1" : "0");
						item.put("seq", rtn.Role11);
						break;
					case 12:
						((Signalcontrolseq) arrlist.get(i)).setAvailable(rtn.Role12 > 0 ? "1" : "0");
						((Signalcontrolseq) arrlist.get(i)).setSeq(Integer.valueOf(rtn.Role12));
						item.put("index", i+1);
						item.put("available", rtn.Role12 > 0 ? "1" : "0");
						item.put("seq", rtn.Role12);
						break;
					case 13:
						((Signalcontrolseq) arrlist.get(i)).setAvailable(rtn.Role13 > 0 ? "1" : "0");
						((Signalcontrolseq) arrlist.get(i)).setSeq(Integer.valueOf(rtn.Role13));
						item.put("index", i+1);
						item.put("available", rtn.Role13 > 0 ? "1" : "0");
						item.put("seq", rtn.Role13);
						break;
					case 14:
						((Signalcontrolseq) arrlist.get(i)).setAvailable(rtn.Role14 > 0 ? "1" : "0");
						((Signalcontrolseq) arrlist.get(i)).setSeq(Integer.valueOf(rtn.Role14));
						item.put("index", i+1);
						item.put("available", rtn.Role14 > 0 ? "1" : "0");
						item.put("seq", rtn.Role14);
						break;
					case 17:
						((Signalcontrolseq) arrlist.get(i)).setAvailable((rtn.ConfigurationHRCD) && (rtn.EnabledHRCD) ? "1" : "0");
						
					case 15:
					case 16:
				}
				new SignalControlSeqService().Update(arrlist);
				al.add(item);
			}
			rtnmap.put("isConfigured", rtn.ConfigurationHRCD ? "1" : "0");
			rtnmap.put("enabled", rtn.EnabledHRCD ? "1" : "0");
			rtnmap.put("rows", al.toArray());
			rtnmap.put("success", "ok");
		} else {
			rtnmap.put("success", "");
		}
		return rtnmap;
	}
}
