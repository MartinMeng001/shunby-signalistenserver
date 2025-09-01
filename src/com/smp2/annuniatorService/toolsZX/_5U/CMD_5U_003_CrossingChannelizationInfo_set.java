package com.smp2.annuniatorService.toolsZX._5U;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Vector;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.smp.sysSet.domain.BasChannelization;
import com.smp.sysSet.domain.BasCross;
import com.smp.sysSet.domain.Signal;
import com.smp.sysSet.serviceImpl.BasCrossService;
import com.smp.sysSet.serviceImpl.SignalService;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

import communicate.ownCommand.ownCommandAnswerBase;
import communicate.ownCommand.ownCommandBase;
import communicate.ownCommand.ownCrossingChannelizationInfoEntry;
import communicate.ownCommand.ownCrossingChannelizationInfoEntry.ownDirectionLanesInfo;
import communicate.ownCommand.ownCrossingChannelizationInfoSetAnswer;

public class CMD_5U_003_CrossingChannelizationInfo_set extends RequestCmdOperationObject {
	public CMD_5U_003_CrossingChannelizationInfo_set(JSONObject params) throws Exception{
		super("SetCrossingChannelizationInfo", (byte) ownCommandBase.ownCommandType.SetUpAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.CrossingChannelizationInfo.getIndex());
		ownCrossingChannelizationInfoEntry entry = jsonObj2Entry(params);
		if(entry!=null) {
			entry2params(entry);
		}
	}
	public CMD_5U_003_CrossingChannelizationInfo_set() {
		super("SetCrossingChannelizationInfo", (byte) ownCommandBase.ownCommandType.SetUpAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.CrossingChannelizationInfo.getIndex());
	}
	public CMD_5U_003_CrossingChannelizationInfo_set(ownCrossingChannelizationInfoEntry entry) {
		super("SetCrossingChannelizationInfo", (byte) ownCommandBase.ownCommandType.SetUpAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.CrossingChannelizationInfo.getIndex());
		CrossingType = entry.crossingType.toString();

		int crossing = 0;
		ownDirectionLanesInfo _current;
		while (crossing < 8) {
			switch (crossing) {
			case 0:
				_current = entry.northEntrance;
				break;
			case 1:
				_current = entry.northExit;
				break;
			case 2:
				_current = entry.eastEntrance;
				break;
			case 3:
				_current = entry.eastExit;
				break;
			case 4:
				_current = entry.southEntrance;
				break;
			case 5:
				_current = entry.southExit;
				break;
			case 6:
				_current = entry.westEntrance;
				break;
			default:
				_current = entry.westExit;
				break;
			}

			for (int i = 0; i < _current.laneCount; i++) {
				AddChannelizationLane(crossing, _current.laneInfo.elementAt(i).getStraight(),
						_current.laneInfo.elementAt(i).getTurnLeft(), _current.laneInfo.elementAt(i).getTurnRight(),
						_current.laneInfo.elementAt(i).getSidewalk(), _current.laneInfo.elementAt(i).getNonMotorized(),
						_current.laneInfo.elementAt(i).getTurnRound(), _current.laneInfo.elementAt(i).getExtend1(),
						_current.laneInfo.elementAt(i).getExtend2());
			}

			crossing++;
		}

	}

	private void GetchannelLaneInfo(String lanes, ownCrossingChannelizationInfoEntry.ownDirectionLanesInfo rtn) throws Exception {
		for (int i = 0; i < lanes.length(); i++) {
			String lane = lanes.substring(i, i + 1);
			Integer lanetype = Integer.valueOf(0);
			lanetype = Integer.valueOf(lane.equals("1") ? 1 : lanetype.intValue());
			lanetype = Integer.valueOf(lane.equals("2") ? 2 : lanetype.intValue());
			lanetype = Integer.valueOf(lane.equals("3") ? 4 : lanetype.intValue());
			lanetype = Integer.valueOf(lane.equals("4") ? 8 : lanetype.intValue());
			lanetype = Integer.valueOf(lane.equals("5") ? 16 : lanetype.intValue());
			lanetype = Integer.valueOf(lane.equals("6") ? 32 : lanetype.intValue());
			lanetype = Integer.valueOf(lane.equals("7") ? 64 : lanetype.intValue());
			lanetype = Integer.valueOf(lane.equals("8") ? 128 : lanetype.intValue());

			rtn.AddLane(lanetype.intValue());
		}
	}
	public boolean jsonobj2params(JSONObject params) {
		CrossingType = params.getString("crossType");
		JSONArray array = params.getJSONArray("rows");
		if(array.size()>8) return false;
		for(int i=0;i<array.size();i++) {
			JSONObject objitem = array.getJSONObject(i);
			AddChannelizationLane(i, objitem.getIntValue("chanGo")>0?true:false,
					objitem.getIntValue("chanLeft")>0?true:false, objitem.getIntValue("chanRight")>0?true:false,
							objitem.getIntValue("chanPerson")>0?true:false, objitem.getIntValue("chanBicycle")>0?true:false,
							objitem.getIntValue("chanTurnback")>0?true:false, objitem.getIntValue("chanExt1")>0?true:false,
							objitem.getIntValue("chanExt2")>0?true:false);
		}
		return true;
	}
	protected void entry2params(ownCrossingChannelizationInfoEntry entry) {
		CrossingType = entry.crossingType.toString();

		int crossing = 0;
		ownDirectionLanesInfo _current;
		while (crossing < 8) {
			switch (crossing) {
			case 0:
				_current = entry.northEntrance;
				break;
			case 1:
				_current = entry.northExit;
				break;
			case 2:
				_current = entry.eastEntrance;
				break;
			case 3:
				_current = entry.eastExit;
				break;
			case 4:
				_current = entry.southEntrance;
				break;
			case 5:
				_current = entry.southExit;
				break;
			case 6:
				_current = entry.westEntrance;
				break;
			default:
				_current = entry.westExit;
				break;
			}

			for (int i = 0; i < _current.laneCount; i++) {
				AddChannelizationLane(crossing, _current.laneInfo.elementAt(i).getStraight(),
						_current.laneInfo.elementAt(i).getTurnLeft(), _current.laneInfo.elementAt(i).getTurnRight(),
						_current.laneInfo.elementAt(i).getSidewalk(), _current.laneInfo.elementAt(i).getNonMotorized(),
						_current.laneInfo.elementAt(i).getTurnRound(), _current.laneInfo.elementAt(i).getExtend1(),
						_current.laneInfo.elementAt(i).getExtend2());
			}

			crossing++;
		}
	}
	public ownCrossingChannelizationInfoEntry jsonObj2Entry(JSONObject param) throws Exception {
		int sigid = param.getIntValue("SIGID");
		ownCrossingChannelizationInfoEntry entry = new ownCrossingChannelizationInfoEntry();
		BasCrossService basCrossService = new BasCrossService();
		Signal sw = new SignalService().FindById(Integer.valueOf(sigid));
		BasCross cross = sw.getBasCross();
		if (cross.getShape().equals("1"))
			entry.crossingType = ownCrossingChannelizationInfoEntry.ownCrossingType.FourDirection;
		else if (cross.getShape().equals("3"))
			entry.crossingType = ownCrossingChannelizationInfoEntry.ownCrossingType.NorthThreeDirection;
		else if (cross.getShape().equals("4"))
			entry.crossingType = ownCrossingChannelizationInfoEntry.ownCrossingType.EastThreeDirection;
		else if (cross.getShape().equals("2"))
			entry.crossingType = ownCrossingChannelizationInfoEntry.ownCrossingType.SouthThreeDirection;
		else if (cross.getShape().equals("5"))
			entry.crossingType = ownCrossingChannelizationInfoEntry.ownCrossingType.WestThreeDirection;
		else if (cross.getShape().equals("6"))
			entry.crossingType = ownCrossingChannelizationInfoEntry.ownCrossingType.EastWestSidewalk;
		else if (cross.getShape().equals("7"))
			entry.crossingType = ownCrossingChannelizationInfoEntry.ownCrossingType.NorthSouthSidewalk;
		for (Iterator iter = cross.getBasChannelizations().iterator(); iter.hasNext();) {
			BasChannelization model = (BasChannelization) iter.next();
			if ((model.getDirection().equals("1")) && (model.getIsin().intValue() == 1)) {
				GetchannelLaneInfo(model.getInchannel(), entry.northEntrance);
				entry.northEntrance.laneCount = model.getLanenum().intValue();
			} else if ((model.getDirection().equals("1")) && (model.getIsin().intValue() == 0)) {
				GetchannelLaneInfo(model.getInchannel(), entry.northExit);
				entry.northExit.laneCount = model.getLanenum().intValue();
			} else if ((model.getDirection().equals("4")) && (model.getIsin().intValue() == 1)) {
				GetchannelLaneInfo(model.getInchannel(), entry.eastEntrance);
				entry.eastEntrance.laneCount = model.getLanenum().intValue();
			} else if ((model.getDirection().equals("4")) && (model.getIsin().intValue() == 0)) {
				GetchannelLaneInfo(model.getInchannel(), entry.eastExit);
				entry.eastExit.laneCount = model.getLanenum().intValue();
			} else if ((model.getDirection().equals("7")) && (model.getIsin().intValue() == 1)) {
				GetchannelLaneInfo(model.getInchannel(), entry.southEntrance);
				entry.southEntrance.laneCount = model.getLanenum().intValue();
			} else if ((model.getDirection().equals("7")) && (model.getIsin().intValue() == 0)) {
				GetchannelLaneInfo(model.getInchannel(), entry.southExit);
				entry.southExit.laneCount = model.getLanenum().intValue();
			} else if ((model.getDirection().equals("A")) && (model.getIsin().intValue() == 1)) {
				GetchannelLaneInfo(model.getInchannel(), entry.westEntrance);
				entry.westEntrance.laneCount = model.getLanenum().intValue();
			} else if ((model.getDirection().equals("A")) && (model.getIsin().intValue() == 0)) {
				GetchannelLaneInfo(model.getInchannel(), entry.westExit);
				entry.westExit.laneCount = model.getLanenum().intValue();
			}

		}
		return entry;
	}
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		JSONObject rtnmap = wsClient.setCmdAnswer1_5U(this, signalIP, 1, CMD5U_SingletonSetting.getTimeoutMs());
		//JSONObject rtnmap = this.entry2JsonObj(rtn);
		return rtnmap;
	}
	public ownCommandAnswerBase Parse_set(JSONObject param) throws Exception {
		// byte [] deviceResultBuffer = new byte[]{CommandType, OperationObject, 0, 0,
		// 0,0,0,0,0,0,0,0,0,0,0};
		int len = param.getJSONArray("Bytes").size();
		byte[] deviceResultBuffer = new byte[len];
		for (int i = 0; i < len; i++)
			deviceResultBuffer[i] = param.getJSONArray("Bytes").getByte(i);
		return new ownCrossingChannelizationInfoSetAnswer(deviceResultBuffer);
	}
	public JSONObject Parse_set1(JSONObject params) throws Exception{
		ownCommandAnswerBase ret = Parse_set(params);
		JSONObject retobj=new JSONObject();
		if(ret==null) return retobj;
		if(ret.getSucceed()) {
			retobj.put("success", "ok");
		}else {
			retobj.put("success", "");
		}
		return retobj;
	}

	public String CrossingType;// FourDirection NorthThreeDirection EastThreeDirection SouthThreeDirection
								// WestThreeDirection NorthSouthSidewalk EastWestSidewalk
	public ChannelizationInfo_5U1 ChannelizationInfo = new ChannelizationInfo_5U1();

	public class ChannelizationInfo_5U1 extends Object {
		public ChannelizationInfo_5U1() {
			NorthEntrance = new ChannelizationDirecton_5U();
			NorthExit = new ChannelizationDirecton_5U();
			EastEntrance = new ChannelizationDirecton_5U();
			EastExit = new ChannelizationDirecton_5U();
			SouthEntrance = new ChannelizationDirecton_5U();
			SouthExit = new ChannelizationDirecton_5U();
			WestEntrance = new ChannelizationDirecton_5U();
			WestExit = new ChannelizationDirecton_5U();
		}

		public ChannelizationDirecton_5U NorthEntrance;
		public ChannelizationDirecton_5U NorthExit;
		public ChannelizationDirecton_5U EastEntrance;
		public ChannelizationDirecton_5U EastExit;
		public ChannelizationDirecton_5U SouthEntrance;
		public ChannelizationDirecton_5U SouthExit;
		public ChannelizationDirecton_5U WestEntrance;
		public ChannelizationDirecton_5U WestExit;
	}

	public void AddChannelizationLane(int directon, boolean IsChannelized_Straight, boolean IsChannelized_TurnLeft,
			boolean IsChannelized_TurnRight, boolean IsChannelized_Sidewalk, boolean IsChannelized_NonMotorized,
			boolean IsChannelized_TurnRound, boolean IsChannelized_Extend1, boolean IsChannelized_Extend2) {
		ChannelizationDirecton_5U dir = null;
		if (directon == 0)
			dir = ChannelizationInfo.NorthEntrance;
		else if (directon == 1)
			dir = ChannelizationInfo.NorthExit;
		else if (directon == 2)
			dir = ChannelizationInfo.EastEntrance;
		else if (directon == 3)
			dir = ChannelizationInfo.EastExit;
		else if (directon == 4)
			dir = ChannelizationInfo.SouthEntrance;
		else if (directon == 5)
			dir = ChannelizationInfo.SouthExit;
		else if (directon == 6)
			dir = ChannelizationInfo.WestEntrance;
		else if (directon == 7)
			dir = ChannelizationInfo.WestExit;
		if (dir == null)
			return;
		ChannelizationLane_5U NewLane = new ChannelizationLane_5U();
		NewLane.Straight = IsChannelized_Straight ? 1 : 0;
		NewLane.TurnLeft = IsChannelized_TurnLeft ? 1 : 0;
		NewLane.TurnRight = IsChannelized_TurnRight ? 1 : 0;
		NewLane.Sidewalk = IsChannelized_Sidewalk ? 1 : 0;
		NewLane.NonMotorized = IsChannelized_NonMotorized ? 1 : 0;
		NewLane.TurnRound = IsChannelized_TurnRound ? 1 : 0;
		NewLane.Extend1 = IsChannelized_Extend1 ? 1 : 0;
		NewLane.Extend2 = IsChannelized_Extend2 ? 1 : 0;
		dir.Lanes.add(NewLane);
	}

	public class ChannelizationDirecton_5U {
		public ChannelizationDirecton_5U() {
			Lanes = new Vector<ChannelizationLane_5U>();
		}

		public Vector<ChannelizationLane_5U> Lanes;
	}

	public class ChannelizationLane_5U {
		public ChannelizationLane_5U() {
			Straight = 0;
			TurnLeft = 0;
			TurnRight = 0;
			Sidewalk = 0;
			NonMotorized = 0;
			TurnRound = 0;
			Extend1 = 0;
			Extend2 = 0;
		}

		public int Straight;
		public int TurnLeft;
		public int TurnRight;
		public int Sidewalk;
		public int NonMotorized;
		public int TurnRound;
		public int Extend1;
		public int Extend2;
	}
}
