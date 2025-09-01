package com.smp2.annuniatorService.toolsZX._4U;

import com.alibaba.fastjson.JSONObject;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

import communicate.sbCommand.sbCommandBase.sbOperationObject;
import communicate.sbCommand.sbSchemeEntry;

public class CMD_4U_BF_GetGLedTimeCurPhrase extends RequestCmdOperationObject {
	public CMD_4U_BF_GetGLedTimeCurPhrase() {
		super("GetGLedTimeCurPhrase");
	}

	public sbSchemeEntry Parse_4U(JSONObject param) throws Exception {
		sbSchemeEntry ret = new sbSchemeEntry(sbOperationObject.Known, null);
		if (param != null && param.getJSONArray("Bytes") != null) {
			byte[] tmp = GetResultData_4U(param.getJSONArray("Bytes"));
			ret = new sbSchemeEntry(sbOperationObject.GetCurrentPhaseGreenLightRuntime, tmp);
			sbSchemeEntry _sbSchemeEntry = ret;

			if (_sbSchemeEntry.getSucceed()) {
				_sbSchemeEntry.setPhaseNumber(_sbSchemeEntry.getDevBuffer()[4] & 0xFF);
				_sbSchemeEntry.setGreenTime(_sbSchemeEntry.getDevBuffer()[5] & 0xFF);
				_sbSchemeEntry.setGreenFlash(getFourByte(_sbSchemeEntry.getDevBuffer()[6], 1));
				_sbSchemeEntry.setYellowFlash(getFourByte(_sbSchemeEntry.getDevBuffer()[6], 0));
				_sbSchemeEntry.setYellowTime(getFourByte(_sbSchemeEntry.getDevBuffer()[7], 1));
				_sbSchemeEntry.setGreenTimeLeft(_sbSchemeEntry.getDevBuffer()[8] & 0xFF);
				// 信号机状态
				int[] tmpEast = convertHexToSix(_sbSchemeEntry.getDevBuffer()[9], _sbSchemeEntry.getDevBuffer()[10]);
				int[] tmpWest = convertHexToSix(_sbSchemeEntry.getDevBuffer()[11], _sbSchemeEntry.getDevBuffer()[12]);
				int[] tmpSouth = convertHexToSix(_sbSchemeEntry.getDevBuffer()[13], _sbSchemeEntry.getDevBuffer()[14]);
				int[] tmpNorth = convertHexToSix(_sbSchemeEntry.getDevBuffer()[15], _sbSchemeEntry.getDevBuffer()[16]);
				int EastLeft = getFourByte(_sbSchemeEntry.getDevBuffer()[16], 0);
				int WestLeft = getFourByte(_sbSchemeEntry.getDevBuffer()[16], 1);
				int SouthLeft = getFourByte(_sbSchemeEntry.getDevBuffer()[15], 0);
				int NorthLeft = getFourByte(_sbSchemeEntry.getDevBuffer()[15], 1);

				_sbSchemeEntry.setEastStraight(IsPass(tmpEast[5]));
				_sbSchemeEntry.setEastRight(IsPass(tmpEast[4]));
				_sbSchemeEntry.setEastNonMotor(IsPass(tmpEast[3]));
				_sbSchemeEntry.setEastAlternate(IsPass(tmpEast[2]));
				_sbSchemeEntry.setEastSideWalk1(IsPass(tmpEast[1]));
				_sbSchemeEntry.setEastSideWalk2(IsPass(tmpEast[0]));
				_sbSchemeEntry.setEastLeft(IsPass(EastLeft));
				_sbSchemeEntry.setEastStraight2(tmpEast[5]);
				_sbSchemeEntry.setEastRight2(tmpEast[4]);
				_sbSchemeEntry.setEastNonMotor2(tmpEast[3]);
				_sbSchemeEntry.setEastAlternate2(tmpEast[2]);
				_sbSchemeEntry.setEastSideWalk1_2(tmpEast[1]);
				_sbSchemeEntry.setEastSideWalk2_2(tmpEast[0]);
				_sbSchemeEntry.setEastLeft2(EastLeft);

				_sbSchemeEntry.setWestStraight(IsPass(tmpWest[5]));
				_sbSchemeEntry.setWestRight(IsPass(tmpWest[4]));
				_sbSchemeEntry.setWestNonMotor(IsPass(tmpWest[3]));
				_sbSchemeEntry.setWestAlternate(IsPass(tmpWest[2]));
				_sbSchemeEntry.setWestSideWalk1(IsPass(tmpWest[1]));
				_sbSchemeEntry.setWestSideWalk2(IsPass(tmpWest[0]));
				_sbSchemeEntry.setWestLeft(IsPass(WestLeft));
				_sbSchemeEntry.setWestStraight2(tmpWest[5]);
				_sbSchemeEntry.setWestRight2(tmpWest[4]);
				_sbSchemeEntry.setWestNonMotor2(tmpWest[3]);
				_sbSchemeEntry.setWestAlternate2(tmpWest[2]);
				_sbSchemeEntry.setWestSideWalk1_2(tmpWest[1]);
				_sbSchemeEntry.setWestSideWalk2_2(tmpWest[0]);
				_sbSchemeEntry.setWestLeft2(WestLeft);

				_sbSchemeEntry.setSouthStraight(IsPass(tmpSouth[5]));
				_sbSchemeEntry.setSouthRight(IsPass(tmpSouth[4]));
				_sbSchemeEntry.setSouthNonMotor(IsPass(tmpSouth[3]));
				_sbSchemeEntry.setSouthAlternate(IsPass(tmpSouth[2]));
				_sbSchemeEntry.setSouthSideWalk1(IsPass(tmpSouth[1]));
				_sbSchemeEntry.setSouthSideWalk2(IsPass(tmpSouth[0]));
				_sbSchemeEntry.setSouthLeft(IsPass(SouthLeft));
				_sbSchemeEntry.setSouthStraight2(tmpSouth[5]);
				_sbSchemeEntry.setSouthRight2(tmpSouth[4]);
				_sbSchemeEntry.setSouthNonMotor2(tmpSouth[3]);
				_sbSchemeEntry.setSouthAlternate2(tmpSouth[2]);
				_sbSchemeEntry.setSouthSideWalk1_2(tmpSouth[1]);
				_sbSchemeEntry.setSouthSideWalk2_2(tmpSouth[0]);
				_sbSchemeEntry.setSouthLeft2(SouthLeft);

				_sbSchemeEntry.setNorthStraight(IsPass(tmpNorth[5]));
				_sbSchemeEntry.setNorthRight(IsPass(tmpNorth[4]));
				_sbSchemeEntry.setNorthNonMotor(IsPass(tmpNorth[3]));
				_sbSchemeEntry.setNorthAlternate(IsPass(tmpNorth[2]));
				_sbSchemeEntry.setNorthSideWalk1(IsPass(tmpNorth[1]));
				_sbSchemeEntry.setNorthSideWalk2(IsPass(tmpNorth[0]));
				_sbSchemeEntry.setNorthLeft(IsPass(NorthLeft));
				_sbSchemeEntry.setNorthStraight2(tmpNorth[5]);
				_sbSchemeEntry.setNorthRight2(tmpNorth[4]);
				_sbSchemeEntry.setNorthNonMotor2(tmpNorth[3]);
				_sbSchemeEntry.setNorthAlternate2(tmpNorth[2]);
				_sbSchemeEntry.setNorthSideWalk1_2(tmpNorth[1]);
				_sbSchemeEntry.setNorthSideWalk2_2(tmpNorth[0]);
				_sbSchemeEntry.setNorthLeft2(NorthLeft);

			}

			return ret;
		}
		return ret;
	}
	
	public JSONObject entry2JsonObj(sbSchemeEntry rtn) throws Exception {
		JSONObject rtnmap = new JSONObject();
    	if(rtn.getSucceed()) {
    		rtnmap.put("curPhaseOK", "Y");	// Y/N
	    	rtnmap.put("Phaseno",  rtn.getPhaseNumber());
	    	rtnmap.put("Green",  rtn.getGreenTime());
	    	rtnmap.put("Greenflash", rtn.getGreenFlash());
	    	rtnmap.put("Yellow", rtn.getYellowTime());
	    	rtnmap.put("Yellowflash", rtn.getYellowFlash());
	    	rtnmap.put("Yellowred", rtn.getRedToYellowTime());
	    	rtnmap.put("Manstop", rtn.getBeforeEndTime());
	    	rtnmap.put("Manflash", rtn.getPedestrianGreenFlashTime());
	    	//System.out.println("QueryRealtimeInfo 04");
	    	rtnmap.put("leavegreensecond", rtn.getGreenTimeLeft());			    		
    	}else {
    		rtnmap.put("curPhaseOK", "N");	// Y/N
	    	rtnmap.put("Phaseno",  "");
	    	rtnmap.put("Green",  "");
	    	rtnmap.put("Greenflash", "");
	    	rtnmap.put("Yellow", "");
	    	rtnmap.put("Yellowflash", "");
	    	rtnmap.put("Yellowred", "");
	    	rtnmap.put("Manstop", "");
	    	rtnmap.put("Manflash", "");
	    	//System.out.println("QueryRealtimeInfo 04");
	    	rtnmap.put("leavegreensecond", "");
    	}
		return rtnmap;
	}
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		sbSchemeEntry rtn = (sbSchemeEntry)wsClient.getCmdAnswer_4U(this, signalIP, 0, CMD4U_SingletonSetting.getTimeoutMs());
		if(rtn==null) return null;
		JSONObject rtnmap = this.entry2JsonObj(rtn);
		return rtnmap;
	}
}
