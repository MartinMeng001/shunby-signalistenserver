package com.smp2.annuniatorService.toolsZX._5U;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

import communicate.ownCommand.ownBusPriorityControlEntry;
import communicate.ownCommand.ownCommandBase;

public class CMD_5U_038_BusPriorityControl_get extends RequestCmdOperationObject {
	public CMD_5U_038_BusPriorityControl_get(int busLineID) {
		super("GetBusPriorityControl", (byte) ownCommandBase.ownCommandType.InquireSucceedAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.BusPriorityControl.getIndex());
		BusLineID = busLineID;
	}
	public CMD_5U_038_BusPriorityControl_get() {
		super("GetBusPriorityControl", (byte) ownCommandBase.ownCommandType.InquireSucceedAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.BusPriorityControl.getIndex());
	}
	public int BusLineID;
	
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		if(param==null) return null;
		BusLineID = param.getIntValue("lineid");
		ownBusPriorityControlEntry rtn = (ownBusPriorityControlEntry)wsClient.getCmdAnswer_5U(this, signalIP, 1, CMD5U_SingletonSetting.getTimeoutMs());
		if(rtn==null) return null;
		JSONObject rtnmap = this.entry2JsonObj(rtn);
		return rtnmap;
	}
	public JSONObject entry2JsonObj(ownBusPriorityControlEntry rtn) throws Exception{
		ArrayList<Object> al = new ArrayList<>();
		Map<String, Object> rtnmap = new HashMap<>();
		if (rtn.getSucceed()) {
			for (int i = 0; i < rtn.BusLineCount(); i++) {
				Map<String, Object> m = new HashMap<>();
				m.put("brtline", Integer.valueOf(((ownBusPriorityControlEntry.ownBusPriorityControlItemEntry) rtn.BusLines.get(i)).BusLineID));
				m.put("downdirection", ((ownBusPriorityControlEntry.ownBusPriorityControlItemEntry) rtn.BusLines
						.get(i)).DownsttreamDirection.getIndex() < 10
								? "0" + ((ownBusPriorityControlEntry.ownBusPriorityControlItemEntry) rtn.BusLines
										.get(i)).DownsttreamDirection.getIndex()
								: String.valueOf(
										((ownBusPriorityControlEntry.ownBusPriorityControlItemEntry) rtn.BusLines
												.get(i)).DownsttreamDirection.getIndex()));
				m.put("downdistance",Integer.valueOf(((ownBusPriorityControlEntry.ownBusPriorityControlItemEntry) rtn.BusLines
								.get(i)).DownDistanceFromUpSite));
				m.put("isuse",!((ownBusPriorityControlEntry.ownBusPriorityControlItemEntry) rtn.BusLines.get(i)).Enabled ? "0": "1");
				m.put("mingreensecond",Integer.valueOf(((ownBusPriorityControlEntry.ownBusPriorityControlItemEntry) rtn.BusLines
								.get(i)).ReturnPhaseMinGreenTime));
				m.put("priority", Integer.valueOf(((ownBusPriorityControlEntry.ownBusPriorityControlItemEntry) rtn.BusLines.get(i)).Priority));
				m.put("reps", Integer.valueOf(((ownBusPriorityControlEntry.ownBusPriorityControlItemEntry) rtn.BusLines.get(i)).Frequency));
				m.put("samephasededuct",String.valueOf(((ownBusPriorityControlEntry.ownBusPriorityControlItemEntry) rtn.BusLines
								.get(i)).DeductionSamePassageWithPriorityPassage ? "1" : "0"));
				m.put("speed", Double.valueOf(((ownBusPriorityControlEntry.ownBusPriorityControlItemEntry) rtn.BusLines.get(i)).Speed));
				m.put("step", Integer.valueOf(((ownBusPriorityControlEntry.ownBusPriorityControlItemEntry) rtn.BusLines.get(i)).Step));
				m.put("switchdistance",Integer.valueOf(((ownBusPriorityControlEntry.ownBusPriorityControlItemEntry) rtn.BusLines
								.get(i)).SwitchingDistance));
				m.put("updirection", ((ownBusPriorityControlEntry.ownBusPriorityControlItemEntry) rtn.BusLines
						.get(i)).UpstreamDirection.getIndex() < 9
								? "0" + ((ownBusPriorityControlEntry.ownBusPriorityControlItemEntry) rtn.BusLines
										.get(i)).UpstreamDirection.getIndex()
								: String.valueOf(
										((ownBusPriorityControlEntry.ownBusPriorityControlItemEntry) rtn.BusLines
												.get(i)).UpstreamDirection.getIndex()));
				m.put("updistance",Integer.valueOf(((ownBusPriorityControlEntry.ownBusPriorityControlItemEntry) rtn.BusLines.get(i)).UpDistanceFromUpSite));
				m.put("zyPhase", Integer.valueOf(((ownBusPriorityControlEntry.ownBusPriorityControlItemEntry) rtn.BusLines.get(i)).zyPhase));
				m.put("crPhase", Integer.valueOf(((ownBusPriorityControlEntry.ownBusPriorityControlItemEntry) rtn.BusLines.get(i)).crPhase));
				m.put("zdPhase", Integer.valueOf(((ownBusPriorityControlEntry.ownBusPriorityControlItemEntry) rtn.BusLines.get(i)).zdPhase));
				m.put("tyPhase", Integer.valueOf(((ownBusPriorityControlEntry.ownBusPriorityControlItemEntry) rtn.BusLines.get(i)).tyPhase));

				m.put("zyPhasedata",Integer.valueOf(((ownBusPriorityControlEntry.ownBusPriorityControlItemEntry) rtn.BusLines.get(i)).getzyPhaseData()));
				m.put("crPhasedata",Integer.valueOf(((ownBusPriorityControlEntry.ownBusPriorityControlItemEntry) rtn.BusLines.get(i)).getcrPhaseData()));
				m.put("zdPhasedata",Integer.valueOf(((ownBusPriorityControlEntry.ownBusPriorityControlItemEntry) rtn.BusLines.get(i)).getzdPhaseData()));

				al.add(m);
			}
			rtnmap.put("success", "ok");
			rtnmap.put("total", Integer.valueOf(al.size()));
			rtnmap.put("rows", al);
		} else {
			rtnmap.put("success", "");
		}
		return JSONObject.parseObject(JSON.toJSONString(rtnmap)); 
	}
	public ownBusPriorityControlEntry Parse_get(JSONObject param) throws Exception {
		byte[] deviceResultBuffer = new byte[] { 4, OperationObject, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 };
		ownBusPriorityControlEntry ret = new ownBusPriorityControlEntry(deviceResultBuffer);
		if (param != null && param.getJSONArray("Bytes") != null) {
			byte[] tmp = GetResultData(param.getJSONArray("Bytes"));
			ret = new ownBusPriorityControlEntry(tmp);
			if (ret.getSucceed()) {
				int idx = 3;

				while (idx < tmp.length) {
					ownBusPriorityControlEntry.ownBusPriorityControlItemEntry item = ret.NewItem();
					item.BusLineID = byteArrayToInt(
							new byte[] { (byte) (tmp[idx] & 0xFF), (byte) (tmp[(idx + 1)] & 0xFF) });
					item.Priority = (tmp[(idx + 2)] & 0xFF);
					item.Enabled = ((tmp[(idx + 3)] & 0xFF) == 1);
					item.UpstreamDirection = ownBusPriorityControlEntry.ownCrossingReleaseDirection
							.IndexOf(tmp[(idx + 4)] & 0xFF);
					item.DownsttreamDirection = ownBusPriorityControlEntry.ownCrossingReleaseDirection
							.IndexOf(tmp[(idx + 5)] & 0xFF);
					item.Step = (tmp[(idx + 6)] & 0xFF);
					item.Frequency = (tmp[(idx + 7)] & 0xFF);
					item.Speed = (tmp[(idx + 8)] & 0xFF);
					item.SwitchingDistance = byteArrayToInt(
							new byte[] { (byte) (tmp[(idx + 9)] & 0xFF), (byte) (tmp[(idx + 10)] & 0xFF) });
					item.UpDistanceFromUpSite = byteArrayToInt(
							new byte[] { (byte) (tmp[(idx + 11)] & 0xFF), (byte) (tmp[(idx + 12)] & 0xFF) });
					item.DownDistanceFromUpSite = byteArrayToInt(
							new byte[] { (byte) (tmp[(idx + 13)] & 0xFF), (byte) (tmp[(idx + 14)] & 0xFF) });
					item.ReturnPhaseMinGreenTime = (tmp[(idx + 15)] & 0xFF);

					item.DeductionSamePassageWithPriorityPassage = BitValue(tmp[(idx + 16)] & 0xFF, 1);
					item.tyPhase = (BitValue(tmp[(idx + 16)] & 0xFF, 5) ? 1 : 0);
					item.zyPhase = (tmp[(idx + 17)] & 0xFF);
					item.crPhase = (tmp[(idx + 18)] & 0xFF);
					item.zdPhase = (tmp[(idx + 19)] & 0xFF);

					ret.BusLines.add(item);
					idx += 20;
				}
			}
			return ret;
		}
		return ret;
	}
}
