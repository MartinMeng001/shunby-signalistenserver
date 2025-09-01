package com.smp2.annuniatorService.toolsZX._4U;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

import communicate.sbCommand.sbCommandBase.sbOperationObject;
import communicate.sbCommand.sbSchemeEntry;
import communicate.sbCommand.sbSchemeListEntry;

public class CMD_4U_C0_GetProject extends RequestCmdOperationObject {
	public CMD_4U_C0_GetProject(int schemeNo) {
		super("GetProject");
		ProjectID = schemeNo;
	}
	
	public int ProjectID;
	private JSONObject result = null;
	
	public sbSchemeListEntry Parse_4U(JSONObject param) throws Exception
	{
		sbSchemeListEntry ret = new sbSchemeListEntry(sbOperationObject.Known, null);		
		if (param != null && param.getJSONArray("Bytes") != null) {
			result = param;
			byte[] tmp = GetResultData_4U(param.getJSONArray("Bytes"));
			ret = new sbSchemeListEntry(sbOperationObject.GetSpecifiedSchemeList, tmp);

			if (ret.getSucceed()) {
				int count = (ret.getDevBuffer().length - 3 - 2) / 19;
				int startbyte = 4;
				for (int i = 0; i < count; i++) {
					sbSchemeEntry _sbSchemeEntry = new sbSchemeEntry(sbOperationObject.GetCurrentSchemeList, tmp);
					_sbSchemeEntry.setSchemeNo(ret.getDevBuffer()[startbyte] & 0xFF);
					_sbSchemeEntry.setPhaseCount(ret.getDevBuffer()[startbyte + 1] & 0xFF);
					_sbSchemeEntry.setPhaseNumber(ret.getDevBuffer()[startbyte + 2] & 0xFF);
					_sbSchemeEntry.setGreenTime(ret.getDevBuffer()[startbyte + 3] & 0xFF);
					_sbSchemeEntry.setGreenFlash(getFourByte(ret.getDevBuffer()[startbyte + 4], 1));
					_sbSchemeEntry.setYellowFlash(getFourByte(ret.getDevBuffer()[startbyte + 4], 0));
					_sbSchemeEntry.setYellowTime(getFourByte(ret.getDevBuffer()[startbyte + 5], 1));
					_sbSchemeEntry.setRedToYellowTime(getFourByte(ret.getDevBuffer()[startbyte + 5], 0));
					_sbSchemeEntry.setPedestrianGreenFlashTime(getFourByte(ret.getDevBuffer()[startbyte + 6], 1));
					_sbSchemeEntry.setBeforeEndTime(getFourByte(ret.getDevBuffer()[startbyte + 6], 0));

					// 信号机状态
					int[] tmpEast = convertHexToSix(ret.getDevBuffer()[startbyte + 7],
							ret.getDevBuffer()[startbyte + 8]);
					int[] tmpWest = convertHexToSix(ret.getDevBuffer()[startbyte + 9],
							ret.getDevBuffer()[startbyte + 10]);
					int[] tmpSouth = convertHexToSix(ret.getDevBuffer()[startbyte + 11],
							ret.getDevBuffer()[startbyte + 12]);
					int[] tmpNorth = convertHexToSix(ret.getDevBuffer()[startbyte + 13],
							ret.getDevBuffer()[startbyte + 14]);
					int EastLeft = getFourByte(_sbSchemeEntry.getDevBuffer()[startbyte + 16], 0);
					int WestLeft = getFourByte(_sbSchemeEntry.getDevBuffer()[startbyte + 16], 1);
					int SouthLeft = getFourByte(_sbSchemeEntry.getDevBuffer()[startbyte + 15], 0);
					int NorthLeft = getFourByte(_sbSchemeEntry.getDevBuffer()[startbyte + 15], 1);

					_sbSchemeEntry.setEastStraight(IsPass(tmpEast[5]));
					_sbSchemeEntry.setEastRight(IsPass(tmpEast[4]));
					_sbSchemeEntry.setEastNonMotor(IsPass(tmpEast[3]));
					_sbSchemeEntry.setEastAlternate(IsPass(tmpEast[2]));
					_sbSchemeEntry.setEastSideWalk1(IsPass(tmpEast[1]));
					_sbSchemeEntry.setEastSideWalk2(IsPass(tmpEast[0]));
					_sbSchemeEntry.setEastLeft(IsPass(EastLeft));

					_sbSchemeEntry.setWestStraight(IsPass(tmpWest[5]));
					_sbSchemeEntry.setWestRight(IsPass(tmpWest[4]));
					_sbSchemeEntry.setWestNonMotor(IsPass(tmpWest[3]));
					_sbSchemeEntry.setWestAlternate(IsPass(tmpWest[2]));
					_sbSchemeEntry.setWestSideWalk1(IsPass(tmpWest[1]));
					_sbSchemeEntry.setWestSideWalk2(IsPass(tmpWest[0]));
					_sbSchemeEntry.setWestLeft(IsPass(WestLeft));

					_sbSchemeEntry.setSouthStraight(IsPass(tmpSouth[5]));
					_sbSchemeEntry.setSouthRight(IsPass(tmpSouth[4]));
					_sbSchemeEntry.setSouthNonMotor(IsPass(tmpSouth[3]));
					_sbSchemeEntry.setSouthAlternate(IsPass(tmpSouth[2]));
					_sbSchemeEntry.setSouthSideWalk1(IsPass(tmpSouth[1]));
					_sbSchemeEntry.setSouthSideWalk2(IsPass(tmpSouth[0]));
					_sbSchemeEntry.setSouthLeft(IsPass(SouthLeft));

					_sbSchemeEntry.setNorthStraight(IsPass(tmpNorth[5]));
					_sbSchemeEntry.setNorthRight(IsPass(tmpNorth[4]));
					_sbSchemeEntry.setNorthNonMotor(IsPass(tmpNorth[3]));
					_sbSchemeEntry.setNorthAlternate(IsPass(tmpNorth[2]));
					_sbSchemeEntry.setNorthSideWalk1(IsPass(tmpNorth[1]));
					_sbSchemeEntry.setNorthSideWalk2(IsPass(tmpNorth[0]));
					_sbSchemeEntry.setNorthLeft(IsPass(NorthLeft));

					_sbSchemeEntry.setEastStraight2(tmpEast[5] & 0xFF);
					_sbSchemeEntry.setEastRight2(tmpEast[4] & 0xFF);
					_sbSchemeEntry.setEastNonMotor2(tmpEast[3] & 0xFF);
					_sbSchemeEntry.setEastAlternate2(tmpEast[2] & 0xFF);
					_sbSchemeEntry.setEastSideWalk1_2(tmpEast[1] & 0xFF);
					_sbSchemeEntry.setEastSideWalk2_2(tmpEast[0] & 0xFF);
					_sbSchemeEntry.setEastLeft2(EastLeft & 0xFF);

					_sbSchemeEntry.setWestStraight2(tmpWest[5] & 0xFF);
					_sbSchemeEntry.setWestRight2(tmpWest[4] & 0xFF);
					_sbSchemeEntry.setWestNonMotor2(tmpWest[3] & 0xFF);
					_sbSchemeEntry.setWestAlternate2(tmpWest[2] & 0xFF);
					_sbSchemeEntry.setWestSideWalk1_2(tmpWest[1] & 0xFF);
					_sbSchemeEntry.setWestSideWalk2_2(tmpWest[0] & 0xFF);
					_sbSchemeEntry.setWestLeft2(WestLeft & 0xFF);

					_sbSchemeEntry.setSouthStraight2(tmpSouth[5] & 0xFF);
					_sbSchemeEntry.setSouthRight2(tmpSouth[4] & 0xFF);
					_sbSchemeEntry.setSouthNonMotor2(tmpSouth[3] & 0xFF);
					_sbSchemeEntry.setSouthAlternate2(tmpSouth[2] & 0xFF);
					_sbSchemeEntry.setSouthSideWalk1_2(tmpSouth[1] & 0xFF);
					_sbSchemeEntry.setSouthSideWalk2_2(tmpSouth[0] & 0xFF);
					_sbSchemeEntry.setSouthLeft2(SouthLeft & 0xFF);

					_sbSchemeEntry.setNorthStraight2(tmpNorth[5] & 0xFF);
					_sbSchemeEntry.setNorthRight2(tmpNorth[4] & 0xFF);
					_sbSchemeEntry.setNorthNonMotor2(tmpNorth[3] & 0xFF);
					_sbSchemeEntry.setNorthAlternate2(tmpNorth[2] & 0xFF);
					_sbSchemeEntry.setNorthSideWalk1_2(tmpNorth[1] & 0xFF);
					_sbSchemeEntry.setNorthSideWalk2_2(tmpNorth[0] & 0xFF);
					_sbSchemeEntry.setNorthLeft2(NorthLeft & 0xFF);

					ret.SchemeListEntry.add(_sbSchemeEntry);
					startbyte = startbyte + 19;
				}
			}

			return ret;
		}

		return ret;
	}
	
	public CMD_4U_C0_GetProject() {
		super("GetProject");
		//ProjectID = schemeNo;
	}
	public JSONObject entry2JsonObj(sbSchemeListEntry rtn) throws Exception {
		JSONObject rtnmap = new JSONObject();
		ArrayList<Map<String, Object>> al = new ArrayList<Map<String, Object>>();
		if(rtn.getSucceed()){
			int cycle = 0;
			for (Iterator iter = rtn.SchemeListEntry.iterator(); iter.hasNext();)
			{
				sbSchemeEntry mdl =(sbSchemeEntry)iter.next();
				Map<String, Object> m = new HashMap<String, Object>();
				m.put("schemeid", String.valueOf(mdl.getSchemeNo()));
				m.put("PhaseCount", String.valueOf(mdl.getPhaseCount()));
				m.put("phaseno", String.valueOf(mdl.getPhaseNumber()));
				m.put("greentime", String.valueOf(mdl.getGreenTime()));
				m.put("greenflashtime", String.valueOf(mdl.getGreenFlash()));
				m.put("yellowflashtime", String.valueOf(mdl.getYellowFlash()));
				m.put("yellowtime", String.valueOf(mdl.getYellowTime()));
				m.put("redyellowHintTime", String.valueOf(mdl.getRedToYellowTime()));
				m.put("pedgreenflash", String.valueOf(mdl.getPedestrianGreenFlashTime()));
				m.put("pedearlyend", String.valueOf(mdl.getBeforeEndTime()));
				m.put("SignalStatus", String.valueOf(mdl.getSignalStatus()));
				//m.put("GreenTimeLeft", mdl.getGreenTimeLeft());
				cycle += mdl.getGreentimeAll();  
				
				//3对应页面中的 绿，所以 状态时 0/3
				String east="", west="", south="", north="";
				east+=String.valueOf(mdl.getWestStraight2());
				east+=String.valueOf(mdl.getWestLeft2());
				east+=String.valueOf(mdl.getWestRight2());
				east+=String.valueOf(mdl.getWestSideWalk1_2());
				east+=String.valueOf(mdl.getWestNonMotor2());
				east+="00";
                                                                                   east+= String.valueOf(mdl.getWestAlternate2());
				west+=String.valueOf(mdl.getEastStraight2());
				west+=String.valueOf(mdl.getEastLeft2());
				west+=String.valueOf(mdl.getEastRight2());
				west+=String.valueOf(mdl.getEastSideWalk1_2());
				west+=String.valueOf(mdl.getEastNonMotor2());
				west+="00";
                                                                                   west+= String.valueOf(mdl.getEastAlternate2());
				south+=String.valueOf(mdl.getNorthStraight2());
				south+=String.valueOf(mdl.getNorthLeft2());
				south+=String.valueOf(mdl.getNorthRight2());
				south+=String.valueOf(mdl.getNorthSideWalk1_2());
				south+=String.valueOf(mdl.getNorthNonMotor2());
				south+="00";
                                                                                   south+=String.valueOf(mdl.getNorthAlternate2());
				north+=String.valueOf(mdl.getSouthStraight2());
				north+=String.valueOf(mdl.getSouthLeft2());
				north+=String.valueOf(mdl.getSouthRight2());
				north+=String.valueOf(mdl.getSouthSideWalk1_2());
				north+=String.valueOf(mdl.getSouthNonMotor2());
				north+="00";
                                                                                   north+=String.valueOf(mdl.getSouthAlternate2());
	           m.put("nlight", north);
	           m.put("elight", east);
	           m.put("slight", south);
	           m.put("wlight", west);
				
				al.add(m);
			}
	    	rtnmap.put("greenarray", rtn.GetGreenTimeArray());
	    	rtnmap.put("greenflasharray", rtn.GetGreenFlashTimeArray());
	    	rtnmap.put("yellowarray", rtn.GetYellowTimeArray());
	    	rtnmap.put("yellowflasharray", rtn.GetYellowFlashTimeArray());
	    	rtnmap.put("lightarray", rtn.GetLightArray());
			rtnmap.put("cycle", cycle);
			rtnmap.put("mincycle", 0);
			rtnmap.put("maxcycle", 0);
			rtnmap.put("total", rtn.SchemeListEntry.size());
			rtnmap.put("rows", al);
			rtnmap.put("success", "ok");
		}else
		{
			rtnmap.put("success", "");
		}
		return rtnmap;
	}

	protected String getColorFormat1(String direction, boolean statusA, String channelstr) {
		String ret = "";
		if(statusA) {
			ret = "| "+direction+" " +channelstr;
		}
		return ret;
	}
	public JSONObject entry2JsonObjExportFmt1(sbSchemeListEntry rtn, int schemeid, boolean beGreen, int phasediff, String modestr) throws Exception {
		JSONObject rtnmap = new JSONObject();
		//ArrayList<Map<String, Object>> al = new ArrayList<Map<String, Object>>();
		if(rtn.getSucceed()){
			int cycle = 0;
			JSONArray array = new JSONArray();
			if(beGreen==false) {
				rtnmap.put("coordPhase", "0");
				rtnmap.put("phasediff", "0s");
			}else {
				rtnmap.put("coordPhase", "1");
				rtnmap.put("phasediff", ""+phasediff+"s");
			}
			
			rtnmap.put("stageNums", rtn.SchemeListEntry.size());
			for (Iterator iter = rtn.SchemeListEntry.iterator(); iter.hasNext();)
			{
				sbSchemeEntry mdl =(sbSchemeEntry)iter.next();
				
				String light = ""+mdl.getGreenTime()+"s ";
				
//				Map<String, Object> m = new HashMap<String, Object>();
//				m.put("schemeid", String.valueOf(mdl.getSchemeNo()));
//				m.put("PhaseCount", String.valueOf(mdl.getPhaseCount()));
//				m.put("phaseno", String.valueOf(mdl.getPhaseNumber()));
//				m.put("greentime", String.valueOf(mdl.getGreenTime()));
//				m.put("greenflashtime", String.valueOf(mdl.getGreenFlash()));
//				m.put("yellowflashtime", String.valueOf(mdl.getYellowFlash()));
//				m.put("yellowtime", String.valueOf(mdl.getYellowTime()));
//				m.put("redyellowHintTime", String.valueOf(mdl.getRedToYellowTime()));
//				m.put("pedgreenflash", String.valueOf(mdl.getPedestrianGreenFlashTime()));
//				m.put("pedearlyend", String.valueOf(mdl.getBeforeEndTime()));
//				m.put("SignalStatus", String.valueOf(mdl.getSignalStatus()));
				//m.put("GreenTimeLeft", mdl.getGreenTimeLeft());
				cycle += mdl.getGreentimeAll();  
				
				//3对应页面中的 绿，所以 状态时 0/3
				light += getColorFormat1("东", mdl.getWestStraight2()==1, "直");
				light += getColorFormat1("东", mdl.getWestLeft2()==1, "左");
				light += getColorFormat1("东", mdl.getWestRight2()==1, "右");
				light += getColorFormat1("东", mdl.getWestSideWalk1_2()==1, "人行");
				light += getColorFormat1("东", mdl.getWestNonMotor2()==1, "非");
				light += getColorFormat1("东", mdl.getWestAlternate2()==1, "备");
				
				light += getColorFormat1("西", mdl.getEastStraight2()==1, "直");
				light += getColorFormat1("西", mdl.getEastLeft2()==1, "左");
				light += getColorFormat1("西", mdl.getEastRight2()==1, "右");
				light += getColorFormat1("西", mdl.getEastSideWalk1_2()==1, "人行");
				light += getColorFormat1("西", mdl.getEastNonMotor2()==1, "非");
				light += getColorFormat1("西", mdl.getEastAlternate2()==1, "备");

				light += getColorFormat1("南", mdl.getNorthStraight2()==1, "直");
				light += getColorFormat1("南", mdl.getNorthLeft2()==1, "左");
				light += getColorFormat1("南", mdl.getNorthRight2()==1, "右");
				light += getColorFormat1("南", mdl.getNorthSideWalk1_2()==1, "人行");
				light += getColorFormat1("南", mdl.getNorthNonMotor2()==1, "非");
				light += getColorFormat1("南", mdl.getNorthAlternate2()==1, "备");
                                                                         
				light += getColorFormat1("北", mdl.getSouthStraight2()==1, "直");
				light += getColorFormat1("北", mdl.getSouthLeft2()==1, "左");
				light += getColorFormat1("北", mdl.getSouthRight2()==1, "右");
				light += getColorFormat1("北", mdl.getSouthSideWalk1_2()==1, "人行");
				light += getColorFormat1("北", mdl.getSouthNonMotor2()==1, "非");
				light += getColorFormat1("北", mdl.getSouthAlternate2()==1, "备");
				
				array.add(light);
			}
			rtnmap.put("cycle", cycle);
			rtnmap.put("mode", modestr);
			rtnmap.put("stages", array);
			rtnmap.put("success", "ok");
		}else
		{
			rtnmap.put("success", "");
		}
		return rtnmap;
	}
	
	public JSONObject getSchemeItem(int schemeid, String modestr, boolean beGreen, int phasediff, String signalIP, WebSocketClientStart wsClient) throws Exception {
		if (wsClient == null)
			return null;
		ProjectID = schemeid;
		sbSchemeListEntry rtn = (sbSchemeListEntry)wsClient.getCmdAnswer_4U(this, signalIP, 0, CMD4U_SingletonSetting.getTimeoutMs());
		if(rtn==null) return null;
		JSONObject rtnmap = this.entry2JsonObjExportFmt1(rtn, schemeid, beGreen, phasediff, modestr);
		return rtnmap;
	}
	
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		if(param==null) return null;
		this.result = null;
		ProjectID = param.getIntValue("SchemeNo");
		sbSchemeListEntry rtn = (sbSchemeListEntry)wsClient.getCmdAnswer_4U(this, signalIP, 0, CMD4U_SingletonSetting.getTimeoutMs());
		if(rtn==null) return null;
		JSONObject rtnmap = this.entry2JsonObj(rtn);
		//rtnmap.put("param", rtn.param);
		if(this.result!=null)
			rtnmap.put("PhaseList", this.result.getJSONArray("PhaseList"));
		return rtnmap;
	}
}
