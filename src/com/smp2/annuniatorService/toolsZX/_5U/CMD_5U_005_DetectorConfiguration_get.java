package com.smp2.annuniatorService.toolsZX._5U;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.smp.sysSet.domain.Signaldetector;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

import communicate.ownCommand.ownCommandBase;
import communicate.ownCommand.ownDetectorEntry;

public class CMD_5U_005_DetectorConfiguration_get extends RequestCmdOperationObject {
	public CMD_5U_005_DetectorConfiguration_get() {
		super("GetDetectorConfiguration", (byte) ownCommandBase.ownCommandType.InquireSucceedAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.Detector.getIndex());
	}
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		ownDetectorEntry rtn = (ownDetectorEntry)wsClient.getCmdAnswer_5U(this, signalIP, 1, CMD5U_SingletonSetting.getTimeoutMs());
		if(rtn==null) return null;
		JSONObject rtnmap = this.entry2JsonObj(param, rtn);
		return rtnmap;
	}
	public JSONObject entry2JsonObj(JSONObject param, ownDetectorEntry rtn) throws Exception {
		JSONArray array = param.getJSONArray("detector");
		JSONObject retobj = new JSONObject();
		ArrayList<Object> al = new ArrayList<>();
		Map<String, Object> rtnmap = new HashMap<>();
		if (rtn.getSucceed()) {
			for (int i = 0; i < rtn.getDetectorCount(); i++) {
				JSONObject obj = (JSONObject)array.get(i);
				obj.put("type", String.valueOf(((ownDetectorEntry.ownDetector) rtn.detectors.get(i)).getDetectorType().getIndex()));
				String DetectorFunction = "";
				if (((ownDetectorEntry.ownDetector) rtn.detectors.get(i)).getDetectorFunction().getPhaseRequest())
					DetectorFunction += "1";
				if (((ownDetectorEntry.ownDetector) rtn.detectors.get(i)).getDetectorFunction().getSensingControl())
					DetectorFunction += "2";
				if (((ownDetectorEntry.ownDetector) rtn.detectors.get(i)).getDetectorFunction().getCollectionFlow())
					DetectorFunction += "3";
				if (((ownDetectorEntry.ownDetector) rtn.detectors.get(i)).getDetectorFunction().getCollectionQueueLength())
					DetectorFunction += "4";
				if (((ownDetectorEntry.ownDetector) rtn.detectors.get(i)).getDetectorFunction().getBuspriority())
					DetectorFunction += "5";
				if (((ownDetectorEntry.ownDetector) rtn.detectors.get(i)).getDetectorFunction().getSignalPriority())
					DetectorFunction += "6";

				obj.put("feature", DetectorFunction);

				obj.put("direction", ((ownDetectorEntry.ownDetector) rtn.detectors.get(i)).getDetectorPositionDirection().getIndex());

				obj.put("laneno", new BigDecimal(((ownDetectorEntry.ownDetector) rtn.detectors.get(i)).getDetectorPositionLaneNumber()));

				obj.put("seq", new BigDecimal(i + 1));

				obj.put("available", "1");

				obj.put("portno", ((ownDetectorEntry.ownDetector) rtn.detectors.get(i)).getDetectorPort());

				obj.put("ip", ((ownDetectorEntry.ownDetector) rtn.detectors.get(i)).getDetectorIP());

				obj.put("forstopdistance", ((ownDetectorEntry.ownDetector) rtn.detectors.get(i)).getDistanceFromStopLine());

				obj.put("stauratiorate", ((ownDetectorEntry.ownDetector) rtn.detectors.get(i)).getSaturatedShare());

				obj.put("staurationtime", ((ownDetectorEntry.ownDetector) rtn.detectors.get(i)).getSaturatedTime());

				obj.put("staurationcount", ((ownDetectorEntry.ownDetector) rtn.detectors.get(i)).getSaturatedCount());

				obj.put("phno", ((ownDetectorEntry.ownDetector) rtn.detectors.get(i)).getPhno());
				
				//obj.put("lanenoname", "");
			}

			for (int i = 0; i < array.size(); i++) {
				Map<String, Object> m = new HashMap<>();
				JSONObject obj = (JSONObject)array.get(i);
				m.put("itemid", obj.getIntValue("itemid"));
				m.put("code", obj.getString("code"));
				m.put("seq", obj.getBigDecimal("seq"));
				m.put("type", obj.getString("type"));
				m.put("feature", obj.getString("feature"));
				m.put("direction", obj.getString("direction"));
				m.put("laneno", "".equals(obj.getString("laneno"))?"": obj.getBigDecimal("laneno"));
				m.put("lengthtocross", obj.getIntValue("lengthtocross"));
				m.put("haswrite", obj.getString("haswrite"));
				m.put("available", obj.getString("available"));
				m.put("ip",obj.getString("ip"));
				m.put("portno", obj.getIntValue("portno"));
				m.put("forstopdistance", obj.getIntValue("forstopdistance"));
				m.put("stauratiorate", obj.getIntValue("stauratiorate"));
				m.put("staurationtime", obj.getIntValue("staurationtime"));
				m.put("staurationcount", obj.getIntValue("staurationcount"));
				m.put("phno", obj.getIntValue("phno"));

				al.add(m);
			}
			rtnmap.put("cycle", "");
			rtnmap.put("backlight", 0);
			rtnmap.put("success", "ok");
		    rtnmap.put("total", al.size());
		    rtnmap.put("rows", al);
		} else {
			rtnmap.put("cycle", "");
			rtnmap.put("backlight", 0);
			rtnmap.put("success", "");
		}
		retobj.putAll(rtnmap);
		return retobj;
	}

	public ownDetectorEntry Parse_get(JSONObject param) throws Exception {
		byte[] deviceResultBuffer = new byte[] { 4, OperationObject, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 };
		ownDetectorEntry ret = new ownDetectorEntry(deviceResultBuffer);
		if (param != null && param.getJSONArray("Bytes") != null) {
			byte[] tmp = GetResultData(param.getJSONArray("Bytes"));
			ret = new ownDetectorEntry(tmp);
			if (ret.getSucceed()) {
				// int DetectorNum = (int) (tmp[2] & 0xFF);
				for (int i = 3; i < tmp.length; i++) {
					if ((i - 3) % 18 == 0) {
						ownDetectorEntry.ownDetector det = ret.AddDetector();

						det.setDetectorNumber(tmp[i] & 0xFF);
						det.setDetectorType(ownDetectorEntry.ownDetectorType.IndexOf(tmp[(i + 1)] & 0xFF));
						det.setDetectorFunction(det.NewDetectorFunction(tmp[(i + 2)] & 0xFF));
						det.setDetectorPositionDirection(
								ownDetectorEntry.ownPositionDirection.IndexOf(tmp[(i + 3)] & 0xFF));
						det.setDetectorPositionLaneNumber(tmp[(i + 4)] & 0xFF);

						if (ownDetectorEntry.ownDetectorType
								.IndexOf(tmp[(i + 1)] & 0xFF) == ownDetectorEntry.ownDetectorType.Sensing
								|| ownDetectorEntry.ownDetectorType
										.IndexOf(tmp[(i + 1)] & 0xFF) == ownDetectorEntry.ownDetectorType.Geomagnetic) {
							det.setPhno(tmp[(i + 5)] & 0xFF);
							det.setDetectorIP("0:0:0:0");
						} else {
							String s = Integer.valueOf(tmp[(i + 5)] & 0xFF).toString() + ".";
							s = s + Integer.valueOf(tmp[(i + 6)] & 0xFF).toString() + ".";
							s = s + Integer.valueOf(tmp[(i + 7)] & 0xFF).toString() + ".";
							s = s + Integer.valueOf(tmp[(i + 8)] & 0xFF).toString();

							det.setDetectorIP(s);
						}

						det.setDetectorPort(byteArrayToInt(
								new byte[] { (byte) (tmp[(i + 9)] & 0xFF), (byte) (tmp[(i + 10)] & 0xFF) }));
						det.setDistanceFromStopLine(byteArrayToInt(
								new byte[] { (byte) (tmp[(i + 11)] & 0xFF), (byte) (tmp[(i + 12)] & 0xFF) }));
						det.setSaturatedShare(tmp[(i + 13)] & 0xFF);
						det.setSaturatedTime(byteArrayToInt(
								new byte[] { (byte) (tmp[(i + 14)] & 0xFF), (byte) (tmp[(i + 15)] & 0xFF) }));
						det.setSaturatedCount(tmp[(i + 16)] & 0xFF);
						det.setEnabled((tmp[(i + 17)] & 0xFF) == 1);

						ret.detectors.add(det);
					}
				}
			}

			return ret;
		}
		return ret;
	}
}
