package com.smp2.annuniatorService.toolsZX._5U;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

import communicate.ownCommand.ownLanePassage;
import communicate.ownCommand.ownBRTPhaseSettingEntry;
import communicate.ownCommand.ownCommandBase;


public class CMD_5U_251_BRTPhaseSetting_get extends RequestCmdOperationObject {
	public CMD_5U_251_BRTPhaseSetting_get(int phaseNo) {
		super("GetBRTPhaseSetting", (byte) ownCommandBase.ownCommandType.InquireSucceedAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.BRTPhaseSetting.getIndex());
		PhaseNo = phaseNo;
	}
	public CMD_5U_251_BRTPhaseSetting_get() {
		super("GetBRTPhaseSetting", (byte) ownCommandBase.ownCommandType.InquireSucceedAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.BRTPhaseSetting.getIndex());
	}
	public int PhaseNo;
	
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		int sigid = param.getIntValue("SIGID");
		int phaseid = param.getIntValue("PHASEID");
		PhaseNo=phaseid;
		ownBRTPhaseSettingEntry rtn = (ownBRTPhaseSettingEntry)wsClient.getCmdAnswer_5U(this, signalIP, 1, CMD5U_SingletonSetting.getTimeoutMs());
		if(rtn==null) return null;
		JSONObject rtnmap = this.entry2JsonObj(rtn, sigid, phaseid);
		return rtnmap;
	}
	public JSONObject entry2JsonObj(ownBRTPhaseSettingEntry rtn, int sigid, int phaseid) throws Exception{
		   Map<String, Object> map = new HashMap<>();
		   ArrayList<Object> al = new ArrayList<>();
		   if (rtn.getSucceed()) 
		   {
			   //System.out.println("ReadBrtPhaseSetting:2:"+rtn.PhaseConfigurations.size());
			   ownBRTPhaseSettingEntry.ownPhaseConfiguration p = (ownBRTPhaseSettingEntry.ownPhaseConfiguration)rtn.PhaseConfigurations.get(0);
			   //System.out.println("ReadBrtPhaseSetting:3");
		       map.put("phaseid", phaseid);
		       map.put("signalcode", "");
		       map.put("name", "");
		       map.put("writecode", "");
		       map.put("signalid", sigid);
		       
		       Map<String, Object> m = new HashMap<>();
		       m.put("phaseid", phaseid);
		       m.put("phasename", "");
		       m.put("phaseno", phaseid);
		       String nlight = "";
		       nlight = nlight + (p.NorthLightGroup.getPassageStatus(1) ? "1" : "0");
		       nlight = nlight + (p.NorthLightGroup.getPassageStatus(2) ? "1" : "0");
		       nlight = nlight + (p.NorthLightGroup.getPassageStatus(3) ? "1" : "0");
		       nlight = nlight + (p.NorthLightGroup.getPassageStatus(4) ? "1" : "0");
		       nlight = nlight + (p.NorthLightGroup.getPassageStatus(5) ? "1" : "0");
		       nlight = nlight + (p.NorthLightGroup.getPassageStatus(6) ? "1" : "0");
		       nlight = nlight + (p.NorthLightGroup.getPassageStatus(7) ? "1" : "0");
		       nlight = nlight + (p.NorthLightGroup.getPassageStatus(8) ? "1" : "0");
	         
		       nlight = nlight + (p.NorthLightGroup2.getPassageStatus(1) ? "1" : "0");
		       nlight = nlight + (p.NorthLightGroup2.getPassageStatus(2) ? "1" : "0");
		       nlight = nlight + (p.NorthLightGroup2.getPassageStatus(3) ? "1" : "0");
		       nlight = nlight + (p.NorthLightGroup2.getPassageStatus(4) ? "1" : "0");
		       nlight = nlight + (p.NorthLightGroup2.getPassageStatus(5) ? "1" : "0");
		       nlight = nlight + (p.NorthLightGroup2.getPassageStatus(6) ? "1" : "0");
		       nlight = nlight + (p.NorthLightGroup2.getPassageStatus(7) ? "1" : "0");
		       nlight = nlight + (p.NorthLightGroup2.getPassageStatus(8) ? "1" : "0");
		       m.put("nlight", nlight);
		       String elight = "";
		       elight = elight + (p.EastLightGroup.getPassageStatus(1) ? "1" : "0");
		       elight = elight + (p.EastLightGroup.getPassageStatus(2) ? "1" : "0");
		       elight = elight + (p.EastLightGroup.getPassageStatus(3) ? "1" : "0");
		       elight = elight + (p.EastLightGroup.getPassageStatus(4) ? "1" : "0");
		       elight = elight + (p.EastLightGroup.getPassageStatus(5) ? "1" : "0");
		       elight = elight + (p.EastLightGroup.getPassageStatus(6) ? "1" : "0");
		       elight = elight + (p.EastLightGroup.getPassageStatus(7) ? "1" : "0");
		       elight = elight + (p.EastLightGroup.getPassageStatus(8) ? "1" : "0");
	         
		       elight = elight + (p.EastLightGroup2.getPassageStatus(1) ? "1" : "0");
		       elight = elight + (p.EastLightGroup2.getPassageStatus(2) ? "1" : "0");
		       elight = elight + (p.EastLightGroup2.getPassageStatus(3) ? "1" : "0");
		       elight = elight + (p.EastLightGroup2.getPassageStatus(4) ? "1" : "0");
		       elight = elight + (p.EastLightGroup2.getPassageStatus(5) ? "1" : "0");
		       elight = elight + (p.EastLightGroup2.getPassageStatus(6) ? "1" : "0");
		       elight = elight + (p.EastLightGroup2.getPassageStatus(7) ? "1" : "0");
		       elight = elight + (p.EastLightGroup2.getPassageStatus(8) ? "1" : "0");
		       m.put("elight", elight);
		       String slight = "";
		       slight = slight + (p.SouthLightGroup.getPassageStatus(1) ? "1" : "0");
		       slight = slight + (p.SouthLightGroup.getPassageStatus(2) ? "1" : "0");
		       slight = slight + (p.SouthLightGroup.getPassageStatus(3) ? "1" : "0");
		       slight = slight + (p.SouthLightGroup.getPassageStatus(4) ? "1" : "0");
		       slight = slight + (p.SouthLightGroup.getPassageStatus(5) ? "1" : "0");
		       slight = slight + (p.SouthLightGroup.getPassageStatus(6) ? "1" : "0");
		       slight = slight + (p.SouthLightGroup.getPassageStatus(7) ? "1" : "0");
		       slight = slight + (p.SouthLightGroup.getPassageStatus(8) ? "1" : "0");
	         
		       slight = slight + (p.SouthLightGroup2.getPassageStatus(1) ? "1" : "0");
		       slight = slight + (p.SouthLightGroup2.getPassageStatus(2) ? "1" : "0");
		       slight = slight + (p.SouthLightGroup2.getPassageStatus(3) ? "1" : "0");
		       slight = slight + (p.SouthLightGroup2.getPassageStatus(4) ? "1" : "0");
		       slight = slight + (p.SouthLightGroup2.getPassageStatus(5) ? "1" : "0");
		       slight = slight + (p.SouthLightGroup2.getPassageStatus(6) ? "1" : "0");
		       slight = slight + (p.SouthLightGroup2.getPassageStatus(7) ? "1" : "0");
		       slight = slight + (p.SouthLightGroup2.getPassageStatus(8) ? "1" : "0");
		       m.put("slight", slight);
		       String wlight = "";
		       wlight = wlight + (p.WestLightGroup.getPassageStatus(1) ? "1" : "0");
		       wlight = wlight + (p.WestLightGroup.getPassageStatus(2) ? "1" : "0");
		       wlight = wlight + (p.WestLightGroup.getPassageStatus(3) ? "1" : "0");
		       wlight = wlight + (p.WestLightGroup.getPassageStatus(4) ? "1" : "0");
		       wlight = wlight + (p.WestLightGroup.getPassageStatus(5) ? "1" : "0");
		       wlight = wlight + (p.WestLightGroup.getPassageStatus(6) ? "1" : "0");
		       wlight = wlight + (p.WestLightGroup.getPassageStatus(7) ? "1" : "0");
		       wlight = wlight + (p.WestLightGroup.getPassageStatus(8) ? "1" : "0");
	         
		       wlight = wlight + (p.WestLightGroup2.getPassageStatus(1) ? "1" : "0");
		       wlight = wlight + (p.WestLightGroup2.getPassageStatus(2) ? "1" : "0");
		       wlight = wlight + (p.WestLightGroup2.getPassageStatus(3) ? "1" : "0");
		       wlight = wlight + (p.WestLightGroup2.getPassageStatus(4) ? "1" : "0");
		       wlight = wlight + (p.WestLightGroup2.getPassageStatus(5) ? "1" : "0");
		       wlight = wlight + (p.WestLightGroup2.getPassageStatus(6) ? "1" : "0");
		       wlight = wlight + (p.WestLightGroup2.getPassageStatus(7) ? "1" : "0");
		       wlight = wlight + (p.WestLightGroup2.getPassageStatus(8) ? "1" : "0");	       
		       m.put("wlight", wlight);
		       m.put("pedearlyend", p.PersonEarlyOffTime);
		       m.put("pedgreenflash", p.PersonGreenFlashTime);
		       m.put("pedgreen", p.PersonGreenTime);
		       m.put("peddalay", p.PersonSlowOnTime);
		       m.put("allredtime", p.AllredTime);
		       m.put("yellowtime", p.YellowTime);
		       m.put("greenflashtime", p.GreenFlashTime);
		       m.put("greentime", p.PhaseGreenTime);
		       m.put("yellowFlashTime", p.YellowFlashTime);
		       m.put("redyellowHintTime", p.YellowHintAfterRedTime); 
		       al.add(m);
		       map.put("total", al.size());
		       map.put("rows", al);
		       map.put("success", "ok");
		   }
		   else {map.put("success", "");}
		   return JSONObject.parseObject(JSON.toJSONString(map)); 
	}
	public ownBRTPhaseSettingEntry Parse_get(JSONObject param) throws Exception {
		byte[] deviceResultBuffer = new byte[] { 4, OperationObject, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 };
		ownBRTPhaseSettingEntry ret = new ownBRTPhaseSettingEntry(deviceResultBuffer);
		if (param != null && param.getJSONArray("Bytes") != null) {
			byte[] tmp = GetResultData(param.getJSONArray("Bytes"));
			ret = new ownBRTPhaseSettingEntry(tmp);
			if (ret.getSucceed()) {
				ownBRTPhaseSettingEntry.ownPhaseConfiguration phasedata = ret.NewPhaseConfiguration();
				ret.phaseNo = (tmp[2] & 0xFF);
				phasedata.PhaseGreenTime = (tmp[3] & 0xFF);// System.out.println("PhaseGreenTime:"+ret.PhaseConfiguration.PhaseGreenTime);
				phasedata.GreenFlashTime = (tmp[4] & 0xFF);
				phasedata.YellowTime = (tmp[5] & 0xFF);
				phasedata.YellowFlashTime = (tmp[6] & 0xFF);
				phasedata.YellowHintAfterRedTime = (tmp[7] & 0xFF);
				phasedata.AllredTime = (tmp[8] & 0xFF);
				phasedata.PersonSlowOnTime = (tmp[9] & 0xFF);
				phasedata.PersonEarlyOffTime = (tmp[10] & 0xFF);
				phasedata.PersonGreenTime = (tmp[11] & 0xFF);// System.out.println("PersonGreenTime:"+ret.PhaseConfiguration.PersonGreenTime);
				phasedata.PersonGreenFlashTime = (tmp[12] & 0xFF);
				phasedata.NorthLightGroup = new ownLanePassage(tmp[13] & 0xFF);// System.out.println("BuildResult:1:"+tmp.length);
				phasedata.EastLightGroup = new ownLanePassage(tmp[14] & 0xFF);// System.out.println("BuildResult:2");
				phasedata.SouthLightGroup = new ownLanePassage(tmp[15] & 0xFF);// System.out.println("BuildResult:3");
				phasedata.WestLightGroup = new ownLanePassage(tmp[16] & 0xFF);// System.out.println("BuildResult:4");
				phasedata.NorthLightGroup2 = new ownLanePassage(tmp[17] & 0xFF);// System.out.println("BuildResult:5");
				phasedata.EastLightGroup2 = new ownLanePassage(tmp[18] & 0xFF);// System.out.println("BuildResult:6");
				phasedata.SouthLightGroup2 = new ownLanePassage(tmp[19] & 0xFF);// System.out.println("BuildResult:7");
				phasedata.WestLightGroup2 = new ownLanePassage(tmp[20] & 0xFF);// System.out.println("BuildResult:8");
				ret.PhaseConfigurations.clear();// System.out.println("BuildResult:9");
				ret.PhaseConfigurations.add(phasedata);
			}
			return ret;
		}
		return ret;
	}
}
