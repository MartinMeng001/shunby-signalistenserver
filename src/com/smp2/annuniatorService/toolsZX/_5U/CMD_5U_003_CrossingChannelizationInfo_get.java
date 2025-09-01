package com.smp2.annuniatorService.toolsZX._5U;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

import com.alibaba.fastjson.JSONObject;
import com.smp.sysSet.domain.BasChannelization;
import com.smp.sysSet.domain.BasCross;
import com.smp.sysSet.domain.Signal;
import com.smp.sysSet.serviceImpl.BasCrossService;
import com.smp.sysSet.serviceImpl.SignalService;

import communicate.ownCommand.ownCommandBase;
import communicate.ownCommand.ownCrossingChannelizationInfoEntry;

import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

import communicate.ownCommand.ownCrossingChannelizationInfoEntry.ownCrossingType;
import communicate.ownCommand.ownCrossingChannelizationInfoEntry.ownDirectionLanesInfo;
import communicate.ownCommand.ownLaneDirection;

public class CMD_5U_003_CrossingChannelizationInfo_get extends RequestCmdOperationObject {
	public CMD_5U_003_CrossingChannelizationInfo_get() {
		super("GetCrossingChannelizationInfo", (byte) ownCommandBase.ownCommandType.InquireSucceedAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.CrossingChannelizationInfo.getIndex());
	}

	private String GetChannels(ownDirectionLanesInfo n1) {

		String channel = "";
		for (int i = 0; i < n1.laneCount; i++) {
			String channelone = "";
//	    	channelone = n1.laneInfo.get(i).getStraight()==true?"1":channelone;
//	    	channelone = n1.laneInfo.get(i).getTurnLeft()==true?"2":channelone;
//	    	channelone = n1.laneInfo.get(i).getTurnRight()==true?"3":channelone;
//	    	channelone = n1.laneInfo.get(i).getSidewalk()==true?"4":channelone;
//	    	channelone = n1.laneInfo.get(i).getNonMotorized()==true?"5":channelone;
//	    	channelone = n1.laneInfo.get(i).getTurnRound()==true?"6":channelone;
//	    	channelone = n1.laneInfo.get(i).getExtend1()==true?"7":channelone;
//	    	channelone = n1.laneInfo.get(i).getExtend2()==true?"8":channelone;

			channelone = n1.laneInfo.get(i).getStraight() == true ? "go;" : channelone;
			channelone = n1.laneInfo.get(i).getTurnLeft() == true ? "left;" : channelone;
			channelone = n1.laneInfo.get(i).getTurnRight() == true ? "right;" : channelone;
			channelone = n1.laneInfo.get(i).getSidewalk() == true ? "person1;" : channelone;
			channelone = n1.laneInfo.get(i).getNonMotorized() == true ? "bicycle;" : channelone;
			channelone = n1.laneInfo.get(i).getTurnRound() == true ? "turnback;" : channelone;
			channelone = n1.laneInfo.get(i).getExtend1() == true ? "person2;" : channelone;
			channelone = n1.laneInfo.get(i).getExtend2() == true ? "extend;" : channelone;

			channel = channel + channelone;
		}

		return channel;
	}

	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception {
		if (wsClient == null)
			return null;
		ownCrossingChannelizationInfoEntry rtn = (ownCrossingChannelizationInfoEntry) wsClient.getCmdAnswer_5U(this,
				signalIP, 1, 5000);
		if(rtn==null) return null;
		JSONObject rtnmap = this.entry2JsonObj(rtn);
		return rtnmap;
	}

	public JSONObject setData2DB(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception {
		if(param == null) return null;
		if (wsClient == null) return null;
		int sigid = param.getIntValue("SIGID");
		ownCrossingChannelizationInfoEntry rtn = (ownCrossingChannelizationInfoEntry) wsClient.getCmdAnswer_5U(this, signalIP, 1, CMD5U_SingletonSetting.getTimeoutMs());
		JSONObject rtnmap = this.entry2DB(rtn, sigid);
		return rtnmap;
	}

	public JSONObject dataitem2obj(int entrancenums, String entranceChannel, int exitnums, String exitChannel) {
		JSONObject obj = new JSONObject();
		obj.put("Entrance", entrancenums);
		obj.put("EntranceChannel", entranceChannel);
		obj.put("Exit", exitnums);
		obj.put("ExitChannel", exitChannel);
		return obj;
	}

	public JSONObject entry2JsonObj(ownCrossingChannelizationInfoEntry rtn) throws Exception {
		JSONObject retobj = new JSONObject();
		if (rtn.getSucceed()) {
			ownCrossingType crosstype = rtn.crossingType;
			ownDirectionLanesInfo n1 = rtn.northEntrance;
			ownDirectionLanesInfo n2 = rtn.northExit;
			ownDirectionLanesInfo e1 = rtn.eastEntrance;
			ownDirectionLanesInfo e2 = rtn.eastExit;
			ownDirectionLanesInfo s1 = rtn.southEntrance;
			ownDirectionLanesInfo s2 = rtn.southExit;
			ownDirectionLanesInfo w1 = rtn.westEntrance;
			ownDirectionLanesInfo w2 = rtn.westExit;
			String shape = "";
			shape = String.valueOf(crosstype.getIndex());
			if (shape.equals("1")) {
				retobj.put("north", dataitem2obj(n1.laneCount, GetChannels(n1), n2.laneCount, GetChannels(n2)));
				retobj.put("east", dataitem2obj(e1.laneCount, GetChannels(e1), e2.laneCount, GetChannels(e2)));
				retobj.put("south", dataitem2obj(s1.laneCount, GetChannels(s1), s2.laneCount, GetChannels(s2)));
				retobj.put("west", dataitem2obj(w1.laneCount, GetChannels(w1), w2.laneCount, GetChannels(w2)));
			} else if (shape.equals("2")) {
				retobj.put("north", "");
				retobj.put("east", dataitem2obj(e1.laneCount, GetChannels(e1), e2.laneCount, GetChannels(e2)));
				retobj.put("south", dataitem2obj(s1.laneCount, GetChannels(s1), s2.laneCount, GetChannels(s2)));
				retobj.put("west", dataitem2obj(w1.laneCount, GetChannels(w1), w2.laneCount, GetChannels(w2)));
			} else if (shape.equals("3")) {
				retobj.put("north", dataitem2obj(n1.laneCount, GetChannels(n1), n2.laneCount, GetChannels(n2)));
				retobj.put("east", "");
				retobj.put("south", dataitem2obj(s1.laneCount, GetChannels(s1), s2.laneCount, GetChannels(s2)));
				retobj.put("west", dataitem2obj(w1.laneCount, GetChannels(w1), w2.laneCount, GetChannels(w2)));
			} else if (shape.equals("4")) {
				retobj.put("north", dataitem2obj(n1.laneCount, GetChannels(n1), n2.laneCount, GetChannels(n2)));
				retobj.put("east", dataitem2obj(e1.laneCount, GetChannels(e1), e2.laneCount, GetChannels(e2)));
				retobj.put("south", "");
				retobj.put("west", dataitem2obj(w1.laneCount, GetChannels(w1), w2.laneCount, GetChannels(w2)));
			} else if (shape.equals("5")) {
				retobj.put("north", dataitem2obj(n1.laneCount, GetChannels(n1), n2.laneCount, GetChannels(n2)));
				retobj.put("east", dataitem2obj(e1.laneCount, GetChannels(e1), e2.laneCount, GetChannels(e2)));
				retobj.put("south", dataitem2obj(s1.laneCount, GetChannels(s1), s2.laneCount, GetChannels(s2)));
				retobj.put("west", "");
			} else if (shape.equals("6")) {
				retobj.put("north", dataitem2obj(n1.laneCount, GetChannels(n1), n2.laneCount, GetChannels(n2)));
				retobj.put("east", "");
				retobj.put("south", dataitem2obj(s1.laneCount, GetChannels(s1), s2.laneCount, GetChannels(s2)));
				retobj.put("west", "");
			} else if (shape.equals("7")) {
				retobj.put("north", "");
				retobj.put("east", dataitem2obj(e1.laneCount, GetChannels(e1), e2.laneCount, GetChannels(e2)));
				retobj.put("south", "");
				retobj.put("west", dataitem2obj(w1.laneCount, GetChannels(w1), w2.laneCount, GetChannels(w2)));
			}
			retobj.put("shape", crosstype.toString());
			retobj.put("shapeCode", crosstype.getIndex());
			retobj.put("success", "ok");
		} else {
			retobj.put("success", "");
		}
		return retobj;
	}

	public JSONObject entry2DB(ownCrossingChannelizationInfoEntry rtn, int sigid) throws Exception {
		JSONObject retobj = new JSONObject();
		BasCrossService basCrossService = new BasCrossService();
		try {
			if (rtn.getSucceed()) { 
				ownCrossingChannelizationInfoEntry.ownCrossingType crosstype = rtn.crossingType;
				ownCrossingChannelizationInfoEntry.ownDirectionLanesInfo n1 = rtn.northEntrance;
				ownCrossingChannelizationInfoEntry.ownDirectionLanesInfo n2 = rtn.northExit;
				ownCrossingChannelizationInfoEntry.ownDirectionLanesInfo e1 = rtn.eastEntrance;
				ownCrossingChannelizationInfoEntry.ownDirectionLanesInfo e2 = rtn.eastExit;
				ownCrossingChannelizationInfoEntry.ownDirectionLanesInfo s1 = rtn.southEntrance;
				ownCrossingChannelizationInfoEntry.ownDirectionLanesInfo s2 = rtn.southExit;
				ownCrossingChannelizationInfoEntry.ownDirectionLanesInfo w1 = rtn.westEntrance;
				ownCrossingChannelizationInfoEntry.ownDirectionLanesInfo w2 = rtn.westExit;

				Signal sw = new SignalService().FindById(Integer.valueOf(sigid));
				BasCross cross = sw.getBasCross();
				System.out.println("crossid = "+cross.getCrossid()+" IP = "+cross.getIp());
				String shape = "";
				shape = String.valueOf(crosstype.getIndex());
				Set<BasChannelization> cset = new HashSet<>(0);
				if (shape.equals("1")) {
					cset.add(Getchannel(n1, "1", Integer.valueOf(1), cross));
					cset.add(Getchannel(n2, "1", Integer.valueOf(0), cross));
					cset.add(Getchannel(e1, "4", Integer.valueOf(1), cross));
					cset.add(Getchannel(e1, "4", Integer.valueOf(0), cross));
					cset.add(Getchannel(s1, "7", Integer.valueOf(1), cross));
					cset.add(Getchannel(s2, "7", Integer.valueOf(0), cross));
					cset.add(Getchannel(w1, "A", Integer.valueOf(1), cross));
					cset.add(Getchannel(w2, "A", Integer.valueOf(0), cross));
					cross.setShape("1");
					System.out.println("shape.equals(\"1\")");
				} else if (shape.equals("2")) {
					cset.add(Getchannel(e1, "4", Integer.valueOf(1), cross));
					cset.add(Getchannel(e2, "4", Integer.valueOf(0), cross));
					cset.add(Getchannel(s1, "7", Integer.valueOf(1), cross));
					cset.add(Getchannel(s2, "7", Integer.valueOf(0), cross));
					cset.add(Getchannel(w1, "A", Integer.valueOf(1), cross));
					cset.add(Getchannel(w2, "A", Integer.valueOf(0), cross));
					cross.setShape("2");
					System.out.println("shape.equals(\"2\")");
				} else if (shape.equals("3")) {
					cset.add(Getchannel(n1, "1", Integer.valueOf(1), cross));
					cset.add(Getchannel(n2, "1", Integer.valueOf(0), cross));

					cset.add(Getchannel(s1, "7", Integer.valueOf(1), cross));
					cset.add(Getchannel(s2, "7", Integer.valueOf(0), cross));
					cset.add(Getchannel(w1, "A", Integer.valueOf(1), cross));
					cset.add(Getchannel(w2, "A", Integer.valueOf(0), cross));
					cross.setShape("3");
					System.out.println("shape.equals(\"3\")");
				} else if (shape.equals("4")) {
					cset.add(Getchannel(n1, "1", Integer.valueOf(1), cross));
					cset.add(Getchannel(n2, "1", Integer.valueOf(0), cross));
					cset.add(Getchannel(e1, "4", Integer.valueOf(1), cross));
					cset.add(Getchannel(e2, "4", Integer.valueOf(0), cross));

					cset.add(Getchannel(w1, "A", Integer.valueOf(1), cross));
					cset.add(Getchannel(w2, "A", Integer.valueOf(0), cross));
					cross.setShape("4");
					System.out.println("shape.equals(\"4\")");
				} else if (shape.equals("5")) {
					cset.add(Getchannel(n1, "1", Integer.valueOf(1), cross));
					cset.add(Getchannel(n2, "1", Integer.valueOf(0), cross));
					cset.add(Getchannel(e1, "4", Integer.valueOf(1), cross));
					cset.add(Getchannel(e2, "4", Integer.valueOf(0), cross));
					cset.add(Getchannel(s1, "7", Integer.valueOf(1), cross));
					cset.add(Getchannel(s2, "7", Integer.valueOf(0), cross));
					cross.setShape("5");
					System.out.println("shape.equals(\"5\")");
				} else if (shape.equals("6")) {
					cset.add(Getchannel(e1, "4", Integer.valueOf(1), cross));
					cset.add(Getchannel(e2, "4", Integer.valueOf(0), cross));

					cset.add(Getchannel(w1, "A", Integer.valueOf(1), cross));
					cset.add(Getchannel(w2, "A", Integer.valueOf(0), cross));

					cross.setShape("6");
					System.out.println("shape.equals(\"6\")");
				} else if (shape.equals("7")) {
					cset.add(Getchannel(n1, "1", Integer.valueOf(1), cross));
					cset.add(Getchannel(n2, "1", Integer.valueOf(0), cross));
					cset.add(Getchannel(s1, "7", Integer.valueOf(1), cross));
					cset.add(Getchannel(s2, "7", Integer.valueOf(0), cross));

					cross.setShape("7");
					System.out.println("shape.equals(\"7\")");
				} else if (shape.equals("8")) {
					cset.add(Getchannel(n1, "1", Integer.valueOf(1), cross));
					cset.add(Getchannel(n2, "1", Integer.valueOf(0), cross));
					cset.add(Getchannel(e1, "4", Integer.valueOf(1), cross));
					cset.add(Getchannel(e2, "4", Integer.valueOf(0), cross));
					cset.add(Getchannel(s1, "7", Integer.valueOf(1), cross));
					cset.add(Getchannel(s2, "7", Integer.valueOf(0), cross));
					cset.add(Getchannel(w1, "A", Integer.valueOf(1), cross));
					cset.add(Getchannel(w2, "A", Integer.valueOf(0), cross));
					cross.setShape("1");
					System.out.println("shape.equals(\"8\")");
				}
				cross.setBasChannelizations(cset);
				basCrossService.deleteChannelizationByCrossid(cross.getCrossid().intValue());
				basCrossService.Update(cross);
				retobj.put("success", "ok");
			} else {
				retobj.put("errorMsg", "读取渠化信息失败！");
				retobj.put("success", "");
			}
		} catch (Exception e) {
			System.out.println(e.toString());
			retobj.put("errorMsg", "发生异常。");
			retobj.put("success", "");
		}

		return retobj;
	}

	public ownCrossingChannelizationInfoEntry Parse_get(JSONObject param) throws Exception {
		byte[] deviceResultBuffer = new byte[] { 4, OperationObject, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 };
		ownCrossingChannelizationInfoEntry ret = new ownCrossingChannelizationInfoEntry(deviceResultBuffer);
		if (param != null && param.getJSONArray("Bytes") != null) {
			byte[] tmp = GetResultData(param.getJSONArray("Bytes"));
			ret = new ownCrossingChannelizationInfoEntry(tmp);
			if (ret.getSucceed()) {
				ret.crossingType = ownCrossingType.IndexOf(((int) tmp[2] & 0xFF));
				int i = 3;
				int crossing = 0;
				ownDirectionLanesInfo _current;
				while (crossing < 8) {
					switch (crossing) {
					case 0:
						_current = ret.northEntrance;
						break;
					case 1:
						_current = ret.northExit;
						break;
					case 2:
						_current = ret.eastEntrance;
						break;
					case 3:
						_current = ret.eastExit;
						break;
					case 4:
						_current = ret.southEntrance;
						break;
					case 5:
						_current = ret.southExit;
						break;
					case 6:
						_current = ret.westEntrance;
						break;
					default:
						_current = ret.westExit;
						break;
					}

					_current.laneCount = ((int) tmp[i] & 0xFF);

					for (int j = 0; j < _current.laneCount; j++) {
						i++;
						_current.AddLane(((int) tmp[i] & 0xFF));
					}

					crossing++;
					i++;
				}
			}

			return ret;
		}
		return ret;
	}

	private BasChannelization Getchannel(ownCrossingChannelizationInfoEntry.ownDirectionLanesInfo n1, String direction, Integer isin, BasCross cross) throws Exception {
		BasChannelization channelization = new BasChannelization();

		Iterator iterator = cross.getBasChannelizations().iterator();
		while (iterator.hasNext()) {
			BasChannelization temp = (BasChannelization) iterator.next();
			if ((temp.getDirection().equals(direction)) && (temp.getIsin() == isin)) {
				channelization.setBasRoute(temp.getBasRoute());
				break;
			}
		}
		channelization.setBasCross(cross);

		channelization.setDirection(direction);
		channelization.setIsin(isin);

		channelization.setLanenum(Integer.valueOf(n1.laneCount));
		String channel = "";
		for (int i = 0; i < n1.laneCount; i++) {
			String channelone = "0";
			channelone = ((ownLaneDirection) n1.laneInfo.get(i)).getStraight() ? "1" : channelone;
			channelone = ((ownLaneDirection) n1.laneInfo.get(i)).getTurnLeft() ? "2" : channelone;
			channelone = ((ownLaneDirection) n1.laneInfo.get(i)).getTurnRight() ? "3" : channelone;
			channelone = ((ownLaneDirection) n1.laneInfo.get(i)).getSidewalk() ? "4" : channelone;
			channelone = ((ownLaneDirection) n1.laneInfo.get(i)).getNonMotorized() ? "5" : channelone;
			channelone = ((ownLaneDirection) n1.laneInfo.get(i)).getTurnRound() ? "6" : channelone;
			channelone = ((ownLaneDirection) n1.laneInfo.get(i)).getExtend1() ? "7" : channelone;
			channelone = ((ownLaneDirection) n1.laneInfo.get(i)).getExtend2() ? "8" : channelone;

			channel = channel + channelone;
		}

		channelization.setInchannel(channel);
		channelization.setLenthtocenter(Double.valueOf(30.0D));
		channelization.setIsused("1");

		return channelization;
	}
}
