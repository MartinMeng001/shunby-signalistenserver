package com.smp2.annuniatorService.toolsZX._5U;

import communicate.ownCommand.ownCommandAnswerBase;
import communicate.ownCommand.ownCommandBase;
import communicate.ownCommand.ownDetectorEntry;
import communicate.ownCommand.ownDetectorSetAnswer;

import java.util.Iterator;
import java.util.Vector;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_5U_005_DetectorConfiguration_set extends RequestCmdOperationObject {
	public CMD_5U_005_DetectorConfiguration_set(ownDetectorEntry entry) {
		super("SetDetectorConfiguration", (byte) ownCommandBase.ownCommandType.SetUpAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.Detector.getIndex());

		DetectorCount = entry.getDetectorCount();

		for (int i = 0; i < entry.detectors.size(); i++) {
			ownDetectorEntry.ownDetector det = (ownDetectorEntry.ownDetector) entry.detectors.elementAt(i);
			DetectorConfig_5U conf = new DetectorConfig_5U();
			conf.DetectorNo = det.getDetectorNumber();
			conf.DetectorType = det.getDetectorType().toString();
			conf.DetectorFunction.Buspriority = det.getDetectorFunction().getBuspriority() ? 1 : 0;
			conf.DetectorFunction.CollectionFlow = det.getDetectorFunction().getCollectionFlow() ? 1 : 0;
			conf.DetectorFunction.CollectionQueueLength = det.getDetectorFunction().getCollectionQueueLength() ? 1 : 0;
			conf.DetectorFunction.PhaseRequest = det.getDetectorFunction().getPhaseRequest() ? 1 : 0;
			conf.DetectorFunction.SensingControl = det.getDetectorFunction().getSensingControl() ? 1 : 0;
			conf.DetectorFunction.SignalPriority = det.getDetectorFunction().getSignalPriority() ? 1 : 0;
			conf.DetectorFunction.Reserve1 = det.getDetectorFunction().getReserve1() ? 1 : 0;
			conf.DetectorFunction.Reserve2 = det.getDetectorFunction().getReserve2() ? 1 : 0;
			conf.PositionDirection = det.getDetectorPositionDirection().toString();
			conf.PositionLaneNumber = det.getDetectorPositionLaneNumber();
			conf.PhNo = det.getPhno();
			conf.DetectorIP = String.format("%d.%d.%d.%d", det.getIPPart(1), det.getIPPart(2), det.getIPPart(3),
					det.getIPPart(4));
			conf.DetectorPort = det.getDetectorPort();
			conf.DistanceFromStopLine = det.getDistanceFromStopLine();
			conf.SaturatedShare = det.getSaturatedShare();
			conf.SaturatedTime = det.getSaturatedTime();
			conf.SaturatedCount = det.getSaturatedCount();
			conf.Enabled = det.isEnabled() ? 1 : 0;
			DetectorConfig.add(conf);
		}
	}
	public CMD_5U_005_DetectorConfiguration_set() {
		super("SetDetectorConfiguration", (byte) ownCommandBase.ownCommandType.SetUpAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.Detector.getIndex());
	}
	public CMD_5U_005_DetectorConfiguration_set(JSONObject param) throws Exception {
		super("SetDetectorConfiguration", (byte) ownCommandBase.ownCommandType.SetUpAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.Detector.getIndex());
		
		ownDetectorEntry entry = jsonObj2Entry(param);
		if(entry!=null) {
			entry2params(entry);
		}
	}
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		if(param==null) return null;
		ownDetectorEntry entry = jsonObj2Entry(param);
		entry2params(entry);
		JSONObject rtnmap = wsClient.setCmdAnswer1_5U(this, signalIP, 1, CMD5U_SingletonSetting.getTimeoutMs());
		//JSONObject rtnmap = this.entry2JsonObj(rtn);
		return rtnmap;
	}
	protected void entry2params(ownDetectorEntry entry) {
		DetectorCount = entry.getDetectorCount();

		for (int i = 0; i < entry.detectors.size(); i++) {
			ownDetectorEntry.ownDetector det = (ownDetectorEntry.ownDetector) entry.detectors.elementAt(i);
			DetectorConfig_5U conf = new DetectorConfig_5U();
			conf.DetectorNo = det.getDetectorNumber();
			conf.DetectorType = det.getDetectorType().toString();
			conf.DetectorFunction.Buspriority = det.getDetectorFunction().getBuspriority() ? 1 : 0;
			conf.DetectorFunction.CollectionFlow = det.getDetectorFunction().getCollectionFlow() ? 1 : 0;
			conf.DetectorFunction.CollectionQueueLength = det.getDetectorFunction().getCollectionQueueLength() ? 1 : 0;
			conf.DetectorFunction.PhaseRequest = det.getDetectorFunction().getPhaseRequest() ? 1 : 0;
			conf.DetectorFunction.SensingControl = det.getDetectorFunction().getSensingControl() ? 1 : 0;
			conf.DetectorFunction.SignalPriority = det.getDetectorFunction().getSignalPriority() ? 1 : 0;
			conf.DetectorFunction.Reserve1 = det.getDetectorFunction().getReserve1() ? 1 : 0;
			conf.DetectorFunction.Reserve2 = det.getDetectorFunction().getReserve2() ? 1 : 0;
			conf.PositionDirection = det.getDetectorPositionDirection().toString();
			conf.PositionLaneNumber = det.getDetectorPositionLaneNumber();
			conf.PhNo = det.getPhno();
			conf.DetectorIP = String.format("%d.%d.%d.%d", det.getIPPart(1), det.getIPPart(2), det.getIPPart(3),
					det.getIPPart(4));
			conf.DetectorPort = det.getDetectorPort();
			conf.DistanceFromStopLine = det.getDistanceFromStopLine();
			conf.SaturatedShare = det.getSaturatedShare();
			conf.SaturatedTime = det.getSaturatedTime();
			conf.SaturatedCount = det.getSaturatedCount();
			conf.Enabled = det.isEnabled() ? 1 : 0;
			DetectorConfig.add(conf);
		}
	}
	public ownDetectorEntry jsonObj2Entry(JSONObject param) {
		ownDetectorEntry entry = new ownDetectorEntry(new byte[] { 4 });
		JSONArray array = param.getJSONArray("detector");
		Integer detectorNumber = 1;
		try {
			for (Iterator iter = array.iterator(); iter.hasNext();) {
				JSONObject jsonObject = (JSONObject) iter.next();
				if (jsonObject.getString("available").equals("1")) {
					ownDetectorEntry.ownDetector e = entry.AddDetector();
					ownDetectorEntry.ownDetector.ownDetectorFunction detectorFunction = e.NewDetectorFunction();
					detectorFunction.setPhaseRequest(jsonObject.getString("feature").contains("1"));
					detectorFunction.setSensingControl(jsonObject.getString("feature").contains("2"));
					detectorFunction.setCollectionFlow(jsonObject.getString("feature").contains("3"));
					detectorFunction.setCollectionQueueLength(jsonObject.getString("feature").contains("4"));
					detectorFunction.setBuspriority(jsonObject.getString("feature").contains("5"));
					detectorFunction.setSignalPriority(jsonObject.getString("feature").contains("6"));
					e.setDetectorFunction(detectorFunction);
	
					ownDetectorEntry.ownPositionDirection detectorPositionDirection = ownDetectorEntry.ownPositionDirection.WestEntrance;
					detectorPositionDirection = jsonObject.getString("direction").equals("1")
							? ownDetectorEntry.ownPositionDirection.NorthEntrance
							: detectorPositionDirection;
					detectorPositionDirection = jsonObject.getString("direction").equals("2")
							? ownDetectorEntry.ownPositionDirection.NorthExit
							: detectorPositionDirection;
					detectorPositionDirection = jsonObject.getString("direction").equals("3")
							? ownDetectorEntry.ownPositionDirection.EastEntrance
							: detectorPositionDirection;
					detectorPositionDirection = jsonObject.getString("direction").equals("4")
							? ownDetectorEntry.ownPositionDirection.EastExit
							: detectorPositionDirection;
					detectorPositionDirection = jsonObject.getString("direction").equals("5")
							? ownDetectorEntry.ownPositionDirection.SouthEntrance
							: detectorPositionDirection;
					detectorPositionDirection = jsonObject.getString("direction").equals("6")
							? ownDetectorEntry.ownPositionDirection.SouthExit
							: detectorPositionDirection;
					detectorPositionDirection = jsonObject.getString("direction").equals("7")
							? ownDetectorEntry.ownPositionDirection.WestEntrance
							: detectorPositionDirection;
					detectorPositionDirection = jsonObject.getString("direction").equals("8")
							? ownDetectorEntry.ownPositionDirection.WestExit
							: detectorPositionDirection;
					e.setDetectorPositionDirection(detectorPositionDirection);
	
					String type = jsonObject.getString("type").equals("") ? "1" : jsonObject.getString("type");
					e.setDetectorType(ownDetectorEntry.ownDetectorType.IndexOf(Integer.parseInt(type)));
	
					e.setDetectorPositionLaneNumber(jsonObject.getIntValue("laneno"));
					e.setDetectorNumber(detectorNumber);
					e.setDetectorIP(jsonObject.getString("ip").equals("") ? "192.168.0.200" : jsonObject.getString("ip"));
					e.setDetectorPort(jsonObject.getString("portno").equals("") ? 1
							: Integer.parseInt(jsonObject.getString("portno")));
					e.setDistanceFromStopLine(jsonObject.getString("forstopdistance").equals("") ? 1
							: Integer.parseInt(jsonObject.getString("forstopdistance")));
					e.setSaturatedShare(jsonObject.getString("stauratiorate").equals("") ? 1
							: Integer.parseInt(jsonObject.getString("stauratiorate")));
					e.setSaturatedTime(jsonObject.getString("staurationtime").equals("") ? 1
							: Integer.parseInt(jsonObject.getString("staurationtime")));
					e.setSaturatedCount(jsonObject.getString("staurationcount").equals("") ? 1
							: Integer.parseInt(jsonObject.getString("staurationcount")));
					e.setEnabled(true);
					e.setPhno(jsonObject.getString("phno").equals("") ? 0 : Integer.valueOf(jsonObject.getString("phno")));
					entry.detectors.add(e);
					detectorNumber = detectorNumber + 1;
				}
			}
		} catch(Exception e) {
			e.printStackTrace();
		}
		return entry;
	}

	public ownCommandAnswerBase Parse_set(JSONObject param) throws Exception {
		// byte [] deviceResultBuffer = new byte[]{CommandType, OperationObject, 0, 0,
		// 0,0,0,0,0,0,0,0,0,0,0};
		int len = param.getJSONArray("Bytes").size();
		byte[] deviceResultBuffer = new byte[len];
		for (int i = 0; i < len; i++)
			deviceResultBuffer[i] = param.getJSONArray("Bytes").getByte(i);
		ownDetectorSetAnswer answer = new ownDetectorSetAnswer(deviceResultBuffer);
		errInfo = answer.getErrorMessage();
		return answer;
	}
	public JSONObject Parse_set1(JSONObject params) throws Exception{
		ownCommandAnswerBase ret = Parse_set(params);
		JSONObject retobj=new JSONObject();
		if(ret==null) return retobj;
		if(ret.getSucceed()) {
			retobj.put("success", "ok");
		}else {
			retobj.put("success", "");
			retobj.put("info", errInfo);
		}
		return retobj;
	}
	public int DetectorCount;
	public Vector<DetectorConfig_5U> DetectorConfig = new Vector<DetectorConfig_5U>();
	private String errInfo = "";
	public class DetectorConfig_5U {
		public DetectorConfig_5U() {
			DetectorNo = 0;
			DetectorType = "";
			DetectorIP = "0.0.0.0";
			DetectorPort = 0;
			DistanceFromStopLine = 0;
			PhNo = 0;
			Enabled = 0;
			PositionDirection = "";
			PositionLaneNumber = 0;
			SaturatedCount = 0;
			SaturatedShare = 0;
			SaturatedTime = 0;
			DetectorFunction = new DetectorFunction_5U();
		}

		public int DetectorNo;
		public String DetectorType;
		public String DetectorIP;
		public int DetectorPort;
		public int DistanceFromStopLine;
		public int PhNo;
		public int Enabled;
		public String PositionDirection;
		public int PositionLaneNumber;
		public int SaturatedCount;
		public int SaturatedShare;
		public int SaturatedTime;
		public DetectorFunction_5U DetectorFunction;
	}

	public class DetectorFunction_5U {
		public DetectorFunction_5U() {
			Buspriority = 0;
			CollectionFlow = 0;
			CollectionQueueLength = 0;
			PhaseRequest = 0;
			SensingControl = 0;
			SignalPriority = 0;
			Reserve1 = 0;
			Reserve2 = 0;
		}

		public int Buspriority;
		public int CollectionFlow;
		public int CollectionQueueLength;
		public int PhaseRequest;
		public int SensingControl;
		public int SignalPriority;
		public int Reserve1;
		public int Reserve2;
	}
}
