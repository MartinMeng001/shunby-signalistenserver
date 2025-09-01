package com.smp2.annuniatorService.toolsZX._5U;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.smp.sysSet.domain.Signalscheme;
import com.smp.sysSet.domain.Signalstagetable;
import com.smp.sysSet.serviceImpl.SignallightsService;
import com.smp.sysSet.serviceImpl.SignalschemeService;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;
import com.smp2.simpleFunctions.Scheme;

import communicate.ownCommand.ownControlSchemeConfigurationEntry;
import communicate.ownCommand.ownControlSchemeConfigurationEntry.ownControlSchemeControlMode;
import communicate.ownCommand.ownLanePassage;
import communicate.ownCommand.ownCommandBase;

class SchemeConstantParams {
	public static final int bytesPerUnit_timer = 19; // org 10
	public static final int bytesPerUnit_sensor = 25;// org 16
	public static final int bytesPerUnit_green_sensor = 27;
	public static final int bytesPerUnit_green = 21;
}

public class CMD_5U_008_ControlSchemeConfiguration_get extends RequestCmdOperationObject {
	public CMD_5U_008_ControlSchemeConfiguration_get(ownControlSchemeControlMode queryMode, int schemeNo) {
		super("GetControlSchemeConfiguration", (byte) ownCommandBase.ownCommandType.InquireSucceedAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.ControlSchemeConfiguration.getIndex());
		SchemeNo = schemeNo;
		ControlMode = queryMode.getIndex() - (queryMode.getIndex() > 7 ? 2 : 0);
	}

	public CMD_5U_008_ControlSchemeConfiguration_get(int queryMode, int schemeNo) {
		super("GetControlSchemeConfiguration", (byte) ownCommandBase.ownCommandType.InquireSucceedAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.ControlSchemeConfiguration.getIndex());
		SchemeNo = schemeNo;
		ControlMode = queryMode;
	}
	public CMD_5U_008_ControlSchemeConfiguration_get() {
		super("GetControlSchemeConfiguration", (byte) ownCommandBase.ownCommandType.InquireSucceedAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.ControlSchemeConfiguration.getIndex());
		SchemeNo = 0;
		ControlMode = 0;
	}

	public int ControlMode;// 1：定时；2：感应；3：线协调（绿波带）；4：区域协调，5：自适应，6:线协调感应,7:火车优先
	public int SchemeNo;// 方案号 1~64
	private JSONObject schemeobj = null;
	//public int NoCar_TimeInterval;
//	protected int getCycle() {
//		
//	}
	protected ownControlSchemeConfigurationEntry.ownControlSchemeControlMode getQueryMode(int controlmode)
			throws Exception {
		ownControlSchemeConfigurationEntry.ownControlSchemeControlMode QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode
				.IndexOf(0);
		if (controlmode == 1)
			QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.Timing;
		else if (controlmode == 2)
			QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.Sensing;
		else if (controlmode == 3)
			QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.LineCoordination;
		else if (controlmode == 4)
			QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.RegionalCoordination;
		else if (controlmode == 5)
			QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.AdaptiveControl;
		else if (controlmode == 6)
			QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.LineCoordinationInduction;
		else if (controlmode == 7)
			QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.TrainPriority;
		return QueryMode;
	}

	protected void setControlMode(ownControlSchemeControlMode queryMode) {
		this.ControlMode = queryMode.getIndex() - (queryMode.getIndex() > 7 ? 2 : 0);
	}

	public JSONObject setData(String signalIP, WebSocketClientStart wsClient) throws Exception {
		if (wsClient == null)
			return null;
		//ownControlSchemeConfigurationEntry rtn = (ownControlSchemeConfigurationEntry) wsClient.getCmdAnswer_5U(this,
		//		signalIP, 1, 5000);
		JSONObject rtnmap1 = wsClient.getCmdAnswer1_5U(this, signalIP, 1, 5000);
		ownControlSchemeConfigurationEntry rtn = Parse_get(rtnmap1);
		if(rtn==null) return null;
		JSONObject rtnmap = this.entry2JsonObj(rtn);
		rtnmap.put("resultA", rtnmap1);
		//JSONObject rtnmap = this.entry2JsonObj(rtn);
		return rtnmap;
	}

	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception {
		if (wsClient == null)
			return null;
		int schemeid = param.getIntValue("SCHEMEID");//System.out.println("SCHEMEID :
		// "+schemeid);
		int schemeid4db = param.getIntValue("SCHEMEID4DB");// System.out.println("schemeid4db : "+schemeid4db);
		int sigid = param.getIntValue("SIGID");// System.out.println("sigid : "+sigid);
		int controlmode = param.getIntValue("CTRLMODE");// System.out.println("controlmode : "+controlmode);
			
		schemeobj = wsClient.getCmdAnswer1_5U(this, signalIP, 1, CMD5U_SingletonSetting.getTimeoutMs());
		ownControlSchemeConfigurationEntry rtn = Parse_get(schemeobj);
		JSONObject rtnmap = null;
		if(schemeid4db==0) {
			rtnmap = this.entry2JsonObj(rtn, schemeid);
		}else {
			rtnmap = this.entry2JsonObj(rtn, schemeid4db, sigid, getQueryMode(controlmode));
		}
		rtnmap.put("resultA", schemeobj);
		return rtnmap;
	}
	
	public JSONObject getSchemeItem(int schemeid, int mode, String signalIP, WebSocketClientStart wsClient) throws Exception {
		if (wsClient == null)
			return null;
		SchemeNo = schemeid;
		ControlMode = mode;
			
		schemeobj = wsClient.getCmdAnswer1_5U(this, signalIP, 1, 5000);
		ownControlSchemeConfigurationEntry rtn = Parse_get(schemeobj);
		JSONObject rtnmap = null;
		rtnmap = this.entry2JsonObjExportFmt1(rtn, schemeid);
		return rtnmap;
	}

	public JSONObject setData(int schemedbid, int sigid, String signalIP, WebSocketClientStart wsClient)
			throws Exception {
		if (wsClient == null)
			return null;
		// int schemeid = param.getIntValue("SCHEMEID");//System.out.println("SCHEMEID :
		// "+schemeid);
		int schemeid4db = schemedbid;// System.out.println("schemeid4db : "+schemeid4db);
		schemeobj = wsClient.getCmdAnswer1_5U(this, signalIP, 1, 5000);
		ownControlSchemeConfigurationEntry rtn = Parse_get(schemeobj);
		if(rtn==null) return null;
		JSONObject rtnmap = this.entry2JsonObj(rtn, schemeid4db, sigid, getQueryMode(ControlMode));
		return rtnmap;
	}

	public JSONObject entry2JsonObj(ownControlSchemeConfigurationEntry rtn) throws Exception {
		JSONObject rtnmap = new JSONObject();
		if(rtn==null) return null;
		if (rtn.getSucceed()) {
			rtnmap.put("PhaseGreenTime", rtn.getGreenTimeArray());
			rtnmap.put("GreenFlashTime", rtn.getGreenFlashTimeArray());// Integer.valueOf(model.GreenFlashTime)
			rtnmap.put("YellowTime", rtn.getYellowTimeArray());
			rtnmap.put("YellowFlashTime", rtn.getYellowFlashTimeArray());
			rtnmap.put("PhaseDifference", rtn.getPhaseDiffTimeArray());
			rtnmap.put("lightarray", rtn.GetLightArray());
			int[] cycleArr = rtn.getCycletimeAll(); 
			if(cycleArr==null)rtnmap.put("cycle", 0);
			else rtnmap.put("cycle", cycleArr[0]);
			rtnmap.put("mincycle", cycleArr[1]);
			rtnmap.put("maxcycle", cycleArr[2]);
		} else {
			rtnmap.put("PhaseGreenTime", "");
			rtnmap.put("GreenFlashTime", "");
			rtnmap.put("YellowTime", "");
			rtnmap.put("YellowFlashTime", "");
			rtnmap.put("ExtinguishedYellow", "");
			rtnmap.put("PedestrianGreenFlashTime", "");
			rtnmap.put("PedestrianEarlyTime", "");
			rtnmap.put("PedestrianSlowTime", "");
			rtnmap.put("PedestrianGreenTime", "");
			rtnmap.put("PhaseDifference", "");
			rtnmap.put("cycle", 0);
			rtnmap.put("mincycle", 0);
			rtnmap.put("maxcycle", 0);
		}
		return rtnmap;
	}

	public JSONObject entry2JsonObj_new(ownControlSchemeConfigurationEntry rtn, int schemeid) throws Exception {
		//Map<String, Object> rtnmap = new HashMap<>();
		JSONObject rtnmap = new JSONObject();
		//ArrayList<Object> al = new ArrayList<>();
		JSONArray al = new JSONArray();
		if (rtn.getSucceed()) {
			int[] greentimeArr = new int[rtn.PhaseConfigurations.size()];
			int[] mingreentimeArr = new int[rtn.PhaseConfigurations.size()];
			int[] maxgreentimeArr = new int[rtn.PhaseConfigurations.size()];
			for (int i = 0; i < rtn.PhaseConfigurations.size(); i++) {
				ownControlSchemeConfigurationEntry.ownPhaseConfiguration model = (ownControlSchemeConfigurationEntry.ownPhaseConfiguration) rtn.PhaseConfigurations
						.get(i);
				JSONObject m = new JSONObject();
				m.put("stageid", schemeid);
				m.put("phasename", i + 1);
				m.put("phaseno", i + 1);
				m.put("lightstatus", model.getLightSettingItemAsFmt());

				m.put("seq", i + 1);
				m.put("iscoor", model.CoordinationPhase ? "1" : "0");
				m.put("pedearlyend", model.PedestrianEarlyTime);
				m.put("pedgreenflash", model.PedestrianGreenFlashTime);
				m.put("pedgreen", model.PedestrianGreenTime);
				m.put("peddalay", model.PedestrianSlowTime);
				m.put("allredtime", model.RedTime);
				m.put("yellowtime", model.YellowTime);
				m.put("senseinterval", model.InductionInterval);
				m.put("maxgreen", model.MaximumGreen);
				m.put("mingreen", model.MinimumGreen);
				m.put("greenflashtime", model.GreenFlashTime);
				m.put("greentime", model.PhaseGreenTime);
				m.put("coortime", model.PhaseDifference);
				m.put("personbutton", model.PedestrianButtonActivated ? "1" : "0");
				m.put("yellowflashtime", model.YellowFlashTime);
				m.put("redyellowHintTime", model.ExtinguishedYellow);
				m.put("isMain", model.IsMainPhase ? "1" : "0");
				m.put("phaseAdjustStep", model.StepPhaseAdjustment);
				m.put("maxcount", model.AccumulatedMaxFrequency);

				greentimeArr[i]=model.getGreentimeAll();
				mingreentimeArr[i]=model.getMinGreentimeAll();
				maxgreentimeArr[i]=model.getMaxGreentimeAll();				
				al.add(m);
			}
			Scheme schemeFun = new Scheme();
			schemeFun.setGreentimeData(greentimeArr, mingreentimeArr, maxgreentimeArr);

			switch (rtn.ControlMode.getIndex()) {
			case 0:
				rtnmap.put("mode", "退出");
				break;
			case 1:
				rtnmap.put("mode", "定时");
				break;
			case 2:
				rtnmap.put("mode", "感应");
				break;
			case 3:
				rtnmap.put("mode", "绿波带");
				break;
			case 4:
				rtnmap.put("mode", "区域协调");
				break;
			case 5:
				rtnmap.put("mode", "自适应");
				break;
			case 6:
				rtnmap.put("mode", "灭灯");
				break;
			case 7:
				rtnmap.put("mode", "黄闪控制");
				break;
			case 8:
				rtnmap.put("mode", "全红控制");
				break;
			case 9:
				rtnmap.put("mode", "线协调感应");
				break;
			default:
				rtnmap.put("mode", "");
				break;
			}
			
			rtnmap.put("cycle", schemeFun.getCycleValue());
			rtnmap.put("mincycle", schemeFun.getMinCycleValue());
			rtnmap.put("maxcycle", schemeFun.getMaxCycleValue());
			rtnmap.put("total", al.size());
			rtnmap.put("rows", al);
			rtnmap.put("success", "ok");
		} else {
			rtnmap.put("success", "");
		}
		return rtnmap;
	}
	
	public JSONObject entry2JsonObj(ownControlSchemeConfigurationEntry rtn, int schemeid) throws Exception {
		//Map<String, Object> rtnmap = new HashMap<>();
		JSONObject rtnmap = new JSONObject();
		//ArrayList<Object> al = new ArrayList<>();
		JSONArray al = new JSONArray();
		if (rtn.getSucceed()) {
			int[] greentimeArr = new int[rtn.PhaseConfigurations.size()];
			int[] mingreentimeArr = new int[rtn.PhaseConfigurations.size()];
			int[] maxgreentimeArr = new int[rtn.PhaseConfigurations.size()];
			for (int i = 0; i < rtn.PhaseConfigurations.size(); i++) {
				ownControlSchemeConfigurationEntry.ownPhaseConfiguration model = (ownControlSchemeConfigurationEntry.ownPhaseConfiguration) rtn.PhaseConfigurations.get(i);
				JSONObject m = new JSONObject();
				m.put("stageid", schemeid);
				m.put("phasename", i + 1);
				m.put("phaseno", i + 1);
				//m.put("lightstatus", model.getLightSettingItemAsFmt());
				String nlight = "";
				nlight = nlight + (model.NorthLightGroup.getPassageStatus(1) ? "1" : "0");
				nlight = nlight + (model.NorthLightGroup.getPassageStatus(2) ? "1" : "0");
				nlight = nlight + (model.NorthLightGroup.getPassageStatus(3) ? "1" : "0");
				nlight = nlight + (model.NorthLightGroup.getPassageStatus(4) ? "1" : "0");
				nlight = nlight + (model.NorthLightGroup.getPassageStatus(5) ? "1" : "0");
				nlight = nlight + (model.NorthLightGroup.getPassageStatus(6) ? "1" : "0");
				nlight = nlight + (model.NorthLightGroup.getPassageStatus(7) ? "1" : "0");
				nlight = nlight + (model.NorthLightGroup.getPassageStatus(8) ? "1" : "0");

				nlight = nlight + (model.NorthLightGroup2.getPassageStatus(1) ? "1" : "0");
				nlight = nlight + (model.NorthLightGroup2.getPassageStatus(2) ? "1" : "0");
				nlight = nlight + (model.NorthLightGroup2.getPassageStatus(3) ? "1" : "0");
				nlight = nlight + (model.NorthLightGroup2.getPassageStatus(4) ? "1" : "0");
				nlight = nlight + (model.NorthLightGroup2.getPassageStatus(5) ? "1" : "0");
				nlight = nlight + (model.NorthLightGroup2.getPassageStatus(6) ? "1" : "0");
				nlight = nlight + (model.NorthLightGroup2.getPassageStatus(7) ? "1" : "0");
				nlight = nlight + (model.NorthLightGroup2.getPassageStatus(8) ? "1" : "0");
				m.put("nlight", nlight);
				
				String elight = "";
				elight = elight + (model.EastLightGroup.getPassageStatus(1) ? "1" : "0");
				elight = elight + (model.EastLightGroup.getPassageStatus(2) ? "1" : "0");
				elight = elight + (model.EastLightGroup.getPassageStatus(3) ? "1" : "0");
				elight = elight + (model.EastLightGroup.getPassageStatus(4) ? "1" : "0");
				elight = elight + (model.EastLightGroup.getPassageStatus(5) ? "1" : "0");
				elight = elight + (model.EastLightGroup.getPassageStatus(6) ? "1" : "0");
				elight = elight + (model.EastLightGroup.getPassageStatus(7) ? "1" : "0");
				elight = elight + (model.EastLightGroup.getPassageStatus(8) ? "1" : "0");

				elight = elight + (model.EastLightGroup2.getPassageStatus(1) ? "1" : "0");
				elight = elight + (model.EastLightGroup2.getPassageStatus(2) ? "1" : "0");
				elight = elight + (model.EastLightGroup2.getPassageStatus(3) ? "1" : "0");
				elight = elight + (model.EastLightGroup2.getPassageStatus(4) ? "1" : "0");
				elight = elight + (model.EastLightGroup2.getPassageStatus(5) ? "1" : "0");
				elight = elight + (model.EastLightGroup2.getPassageStatus(6) ? "1" : "0");
				elight = elight + (model.EastLightGroup2.getPassageStatus(7) ? "1" : "0");
				elight = elight + (model.EastLightGroup2.getPassageStatus(8) ? "1" : "0");

				m.put("elight", elight);

				String slight = "";
				slight = slight + (model.SouthLightGroup.getPassageStatus(1) ? "1" : "0");
				slight = slight + (model.SouthLightGroup.getPassageStatus(2) ? "1" : "0");
				slight = slight + (model.SouthLightGroup.getPassageStatus(3) ? "1" : "0");
				slight = slight + (model.SouthLightGroup.getPassageStatus(4) ? "1" : "0");
				slight = slight + (model.SouthLightGroup.getPassageStatus(5) ? "1" : "0");
				slight = slight + (model.SouthLightGroup.getPassageStatus(6) ? "1" : "0");
				slight = slight + (model.SouthLightGroup.getPassageStatus(7) ? "1" : "0");
				slight = slight + (model.SouthLightGroup.getPassageStatus(8) ? "1" : "0");

				slight = slight + (model.SouthLightGroup2.getPassageStatus(1) ? "1" : "0");
				slight = slight + (model.SouthLightGroup2.getPassageStatus(2) ? "1" : "0");
				slight = slight + (model.SouthLightGroup2.getPassageStatus(3) ? "1" : "0");
				slight = slight + (model.SouthLightGroup2.getPassageStatus(4) ? "1" : "0");
				slight = slight + (model.SouthLightGroup2.getPassageStatus(5) ? "1" : "0");
				slight = slight + (model.SouthLightGroup2.getPassageStatus(6) ? "1" : "0");
				slight = slight + (model.SouthLightGroup2.getPassageStatus(7) ? "1" : "0");
				slight = slight + (model.SouthLightGroup2.getPassageStatus(8) ? "1" : "0");

				m.put("slight", slight);

				String wlight = "";
				wlight = wlight + (model.WestLightGroup.getPassageStatus(1) ? "1" : "0");
				wlight = wlight + (model.WestLightGroup.getPassageStatus(2) ? "1" : "0");
				wlight = wlight + (model.WestLightGroup.getPassageStatus(3) ? "1" : "0");
				wlight = wlight + (model.WestLightGroup.getPassageStatus(4) ? "1" : "0");
				wlight = wlight + (model.WestLightGroup.getPassageStatus(5) ? "1" : "0");
				wlight = wlight + (model.WestLightGroup.getPassageStatus(6) ? "1" : "0");
				wlight = wlight + (model.WestLightGroup.getPassageStatus(7) ? "1" : "0");
				wlight = wlight + (model.WestLightGroup.getPassageStatus(8) ? "1" : "0");

				wlight = wlight + (model.WestLightGroup2.getPassageStatus(1) ? "1" : "0");
				wlight = wlight + (model.WestLightGroup2.getPassageStatus(2) ? "1" : "0");
				wlight = wlight + (model.WestLightGroup2.getPassageStatus(3) ? "1" : "0");
				wlight = wlight + (model.WestLightGroup2.getPassageStatus(4) ? "1" : "0");
				wlight = wlight + (model.WestLightGroup2.getPassageStatus(5) ? "1" : "0");
				wlight = wlight + (model.WestLightGroup2.getPassageStatus(6) ? "1" : "0");
				wlight = wlight + (model.WestLightGroup2.getPassageStatus(7) ? "1" : "0");
				wlight = wlight + (model.WestLightGroup2.getPassageStatus(8) ? "1" : "0");
				
				m.put("wlight", wlight);
				
				m.put("seq", i + 1);
				m.put("iscoor", model.CoordinationPhase ? "1" : "0");
				m.put("pedearlyend", model.PedestrianEarlyTime);
				m.put("pedgreenflash", model.PedestrianGreenFlashTime);
				m.put("pedgreen", model.PedestrianGreenTime);
				m.put("peddalay", model.PedestrianSlowTime);
				m.put("allredtime", model.RedTime);
				m.put("yellowtime", model.YellowTime);
				m.put("senseinterval", model.InductionInterval);
				m.put("maxgreen", model.MaximumGreen);
				m.put("mingreen", model.MinimumGreen);
				m.put("greenflashtime", model.GreenFlashTime);
				m.put("greentime", model.PhaseGreenTime);
				m.put("coortime", model.PhaseDifference);
				m.put("personbutton", model.PedestrianButtonActivated ? "1" : "0");
				m.put("yellowflashtime", model.YellowFlashTime);
				m.put("redyellowHintTime", "");
				m.put("noCarTimeInterval", "");
				if(schemeobj!=null) {
					if(schemeobj.containsKey("PhaseList")) {
						if(schemeobj.getJSONArray("PhaseList").size()>=(i+1)) {
							m.put("noCarTimeInterval", ((JSONObject)schemeobj.getJSONArray("PhaseList").get(i)).getString("NoCar_TimeInterval"));
							m.put("redyellowHintTime", ((JSONObject)schemeobj.getJSONArray("PhaseList").get(i)).getString("ExtinguishedYellow"));
						}
					}
				}
				m.put("isMain", model.IsMainPhase ? "1" : "0");
				m.put("phaseAdjustStep", model.StepPhaseAdjustment);
				m.put("maxcount", model.AccumulatedMaxFrequency);

				greentimeArr[i]=model.getGreentimeAll();
				mingreentimeArr[i]=model.getMinGreentimeAll();
				maxgreentimeArr[i]=model.getMaxGreentimeAll();				
				al.add(m);
			}
			Scheme schemeFun = new Scheme();
			schemeFun.setGreentimeData(greentimeArr, mingreentimeArr, maxgreentimeArr);

			switch (rtn.ControlMode.getIndex()) {
			case 0:
				rtnmap.put("mode", "退出");
				break;
			case 1:
				rtnmap.put("mode", "定时");
				break;
			case 2:
				rtnmap.put("mode", "感应");
				break;
			case 3:
				rtnmap.put("mode", "绿波带");
				break;
			case 4:
				rtnmap.put("mode", "区域协调");
				break;
			case 5:
				rtnmap.put("mode", "自适应");
				break;
			case 6:
				rtnmap.put("mode", "灭灯");
				break;
			case 7:
				rtnmap.put("mode", "黄闪控制");
				break;
			case 8:
				rtnmap.put("mode", "全红控制");
				break;
			case 9:
				rtnmap.put("mode", "线协调感应");
				break;
			default:
				rtnmap.put("mode", "");
				break;
			}
			
			rtnmap.put("cycle", schemeFun.getCycleValue());
			rtnmap.put("mincycle", schemeFun.getMinCycleValue());
			rtnmap.put("maxcycle", schemeFun.getMaxCycleValue());
			rtnmap.put("total", al.size());
			rtnmap.put("rows", al);
			rtnmap.put("success", "ok");
		} else {
			rtnmap.put("success", "");
		}
		return rtnmap;
	}

	public JSONObject entry2JsonObj(ownControlSchemeConfigurationEntry rtn, int schemeid4db, int sigid,
			ownControlSchemeControlMode QueryMode) throws Exception {
		System.out.println("entry2JsonObj schemeid4db=" + schemeid4db);
		System.out.println("entry2JsonObj sigid=" + sigid);
		List lightlist = new SignallightsService().FindBySingalId(Integer.valueOf(sigid));
		Signalscheme signalscheme = new SignalschemeService().FindById(Integer.valueOf(schemeid4db));
		Map<String, Object> rtnmap = new HashMap<>();
		Set signalstagetables = new HashSet(0);
		Integer inumber = Integer.valueOf(0);
		if (rtn.getSucceed()) {
			int[] greentimeArr = new int[rtn.PhaseConfigurations.size()];
			int[] mingreentimeArr = new int[rtn.PhaseConfigurations.size()];
			int[] maxgreentimeArr = new int[rtn.PhaseConfigurations.size()];
			for (int i = 0; i < rtn.PhaseConfigurations.size(); i++) {
				Signalstagetable signalTab = new Signalstagetable();
				inumber = Integer.valueOf(inumber.intValue() + 1);
				ownControlSchemeConfigurationEntry.ownPhaseConfiguration model = (ownControlSchemeConfigurationEntry.ownPhaseConfiguration) rtn.PhaseConfigurations
						.get(i);

				if (QueryMode == ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.Timing) {
					signalTab.setGreentime(Integer.valueOf(model.PhaseGreenTime));
					signalTab.setGreenflashtime(Integer.valueOf(model.GreenFlashTime));
					signalTab.setYellowtime(Integer.valueOf(model.YellowTime));
					signalTab.setYellowFlashTime(Integer.valueOf(model.YellowFlashTime));
					signalTab.setRedyellowHintTime(Integer.valueOf(model.ExtinguishedYellow%10));
					signalTab.setAllredtime(Integer.valueOf(model.RedTime));
					signalTab.setPedgreen(Integer.valueOf(model.PedestrianGreenTime));
					signalTab.setPedgreenflash(Integer.valueOf(model.PedestrianGreenFlashTime));
					signalTab.setPeddalay(Integer.valueOf(model.PedestrianSlowTime));
					signalTab.setPedearlyend(Integer.valueOf(model.PedestrianEarlyTime));
					signalTab.setPersonbutton(model.PedestrianButtonActivated ? "1" : "0");
				} else if (QueryMode == ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.Sensing) {
					signalTab.setGreentime(Integer.valueOf(model.PhaseGreenTime));
					signalTab.setGreenflashtime(Integer.valueOf(model.GreenFlashTime));
					signalTab.setMingreen(Integer.valueOf(model.MinimumGreen));
					signalTab.setMaxgreen(Integer.valueOf(model.MaximumGreen));
					signalTab.setSenseinterval(Integer.valueOf(model.InductionInterval));
					signalTab.setYellowtime(Integer.valueOf(model.YellowTime));
					signalTab.setYellowFlashTime(Integer.valueOf(model.YellowFlashTime));
					signalTab.setRedyellowHintTime(Integer.valueOf(model.ExtinguishedYellow%10));
					signalTab.setAllredtime(Integer.valueOf(model.RedTime));
					signalTab.setIsMain(model.IsMainPhase ? "1" : "0");
					signalTab.setPhaseAdjustStep(Integer.valueOf(model.StepPhaseAdjustment));
					signalTab.setMaxcount(Integer.valueOf(model.AccumulatedMaxFrequency));
					signalTab.setPedgreen(Integer.valueOf(model.PedestrianGreenTime));
					signalTab.setPedgreenflash(Integer.valueOf(model.PedestrianGreenFlashTime));
					signalTab.setPeddalay(Integer.valueOf(model.PedestrianSlowTime));
					signalTab.setPedearlyend(Integer.valueOf(model.PedestrianEarlyTime));
					// signalTab.setPersonbutton(model.PedestrianButtonActivated ? "1" : "0");
					signalTab.setPersonbutton("0");
				}

				else if (QueryMode == ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.LineCoordination) {
					signalTab.setIscoor(model.CoordinationPhase ? "1" : "0");
					signalTab.setCoortime(Short.valueOf((short) model.PhaseDifference));
					signalTab.setGreentime(Integer.valueOf(model.PhaseGreenTime));
					signalTab.setGreenflashtime(Integer.valueOf(model.GreenFlashTime));
					signalTab.setYellowtime(Integer.valueOf(model.YellowTime));
					signalTab.setYellowFlashTime(Integer.valueOf(model.YellowFlashTime));
					signalTab.setRedyellowHintTime(Integer.valueOf(model.ExtinguishedYellow%10));
					signalTab.setAllredtime(Integer.valueOf(model.RedTime));
					signalTab.setPedgreen(Integer.valueOf(model.PedestrianGreenTime));
					signalTab.setPedgreenflash(Integer.valueOf(model.PedestrianGreenFlashTime));
					signalTab.setPeddalay(Integer.valueOf(model.PedestrianSlowTime));
					signalTab.setPedearlyend(Integer.valueOf(model.PedestrianEarlyTime));
					// signalTab.setPersonbutton(model.PedestrianButtonActivated ? "1" : "0");
					signalTab.setPersonbutton("0");
				}

				else if (QueryMode == ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.RegionalCoordination) {
					signalTab.setGreentime(Integer.valueOf(model.PhaseGreenTime));
					signalTab.setGreenflashtime(Integer.valueOf(model.GreenFlashTime));
					signalTab.setYellowtime(Integer.valueOf(model.YellowTime));
					signalTab.setYellowFlashTime(Integer.valueOf(model.YellowFlashTime));
					signalTab.setRedyellowHintTime(Integer.valueOf(model.ExtinguishedYellow%10));
					signalTab.setAllredtime(Integer.valueOf(model.RedTime));
					signalTab.setPedgreen(Integer.valueOf(model.PedestrianGreenTime));
					signalTab.setPedgreenflash(Integer.valueOf(model.PedestrianGreenFlashTime));
					signalTab.setPeddalay(Integer.valueOf(model.PedestrianSlowTime));
					signalTab.setPedearlyend(Integer.valueOf(model.PedestrianEarlyTime));
					// signalTab.setPersonbutton(model.PedestrianButtonActivated ? "1" : "0");
					signalTab.setPersonbutton("0");
				}

				else if (QueryMode == ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.AdaptiveControl) {
					signalTab.setGreentime(Integer.valueOf(model.PhaseGreenTime));
					signalTab.setGreenflashtime(Integer.valueOf(model.GreenFlashTime));
					signalTab.setMingreen(Integer.valueOf(model.MinimumGreen));
					signalTab.setMaxgreen(Integer.valueOf(model.MaximumGreen));
					signalTab.setSenseinterval(Integer.valueOf(model.InductionInterval));
					signalTab.setYellowtime(Integer.valueOf(model.YellowTime));
					signalTab.setYellowFlashTime(Integer.valueOf(model.YellowFlashTime));
					signalTab.setRedyellowHintTime(Integer.valueOf(model.ExtinguishedYellow%10));
					signalTab.setAllredtime(Integer.valueOf(model.RedTime));
					signalTab.setIsMain(model.IsMainPhase ? "1" : "0");
					signalTab.setPhaseAdjustStep(Integer.valueOf(model.StepPhaseAdjustment));
					signalTab.setMaxcount(Integer.valueOf(model.AccumulatedMaxFrequency));
					signalTab.setPedgreen(Integer.valueOf(model.PedestrianGreenTime));
					signalTab.setPedgreenflash(Integer.valueOf(model.PedestrianGreenFlashTime));
					signalTab.setPeddalay(Integer.valueOf(model.PedestrianSlowTime));
					signalTab.setPedearlyend(Integer.valueOf(model.PedestrianEarlyTime));
					// signalTab.setPersonbutton(model.PedestrianButtonActivated ? "1" : "0");
					signalTab.setPersonbutton("0");
				}

				else if (QueryMode == ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.LineCoordinationInduction) {
					signalTab.setGreenflashtime(Integer.valueOf(model.GreenFlashTime));
					signalTab.setYellowtime(Integer.valueOf(model.YellowTime));
					signalTab.setAllredtime(Integer.valueOf(model.RedTime));
					signalTab.setPedgreen(Integer.valueOf(model.PedestrianGreenTime));
					signalTab.setPedgreenflash(Integer.valueOf(model.PedestrianGreenFlashTime));
					signalTab.setPeddalay(Integer.valueOf(model.PedestrianSlowTime));
					signalTab.setPedearlyend(Integer.valueOf(model.PedestrianEarlyTime));
					// signalTab.setPersonbutton(model.PedestrianButtonActivated ? "1" : "0");
					signalTab.setPersonbutton("0");

					signalTab.setGreentime(Integer.valueOf(model.PhaseGreenTime));
					signalTab.setMingreen(Integer.valueOf(model.MinimumGreen));
					signalTab.setMaxgreen(Integer.valueOf(model.MaximumGreen));
					signalTab.setSenseinterval(Integer.valueOf(model.InductionInterval));
					signalTab.setYellowFlashTime(Integer.valueOf(model.YellowFlashTime));
					signalTab.setIscoor(model.CoordinationPhase ? "1" : "0");
					signalTab.setCoortime(Short.valueOf((short) model.PhaseDifference));
					signalTab.setIsMain(model.IsMainPhase ? "1" : "0");
					signalTab.setPhaseAdjustStep(Integer.valueOf(model.StepPhaseAdjustment));
					signalTab.setMaxcount(Integer.valueOf(model.AccumulatedMaxFrequency));
				}

				else if (QueryMode == ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.TrainPriority) {
					// System.out.println("火车优先方案存入数据库");
					signalTab.setGreenflashtime(Integer.valueOf(model.GreenFlashTime));
					signalTab.setYellowtime(Integer.valueOf(model.YellowTime));
					signalTab.setAllredtime(Integer.valueOf(model.RedTime));
					signalTab.setPedgreen(Integer.valueOf(model.PedestrianGreenTime));
					signalTab.setPedgreenflash(Integer.valueOf(model.PedestrianGreenFlashTime));
					signalTab.setPeddalay(Integer.valueOf(model.PedestrianSlowTime));
					signalTab.setPedearlyend(Integer.valueOf(model.PedestrianEarlyTime));
					// signalTab.setPersonbutton(model.PedestrianButtonActivated ? "1" : "0");
					signalTab.setPersonbutton("0");

					signalTab.setGreentime(Integer.valueOf(model.PhaseGreenTime));
					// signalTab.setMingreen(Integer.valueOf(model.MinimumGreen));
					// signalTab.setMaxgreen(Integer.valueOf(model.MaximumGreen));
					// signalTab.setSenseinterval(Integer.valueOf(model.InductionInterval));
					signalTab.setYellowFlashTime(Integer.valueOf(model.YellowFlashTime));
					signalTab.setRedyellowHintTime(Integer.valueOf(model.ExtinguishedYellow%10));
				}
				greentimeArr[i]=signalTab.getGreentimeAll();
				mingreentimeArr[i]=signalTab.getMinGreentimeAll();
				maxgreentimeArr[i]=signalTab.getMaxGreentimeAll();
				String nlight = "";
				nlight = nlight + (model.NorthLightGroup.getPassageStatus(1) ? "1" : "0");
				nlight = nlight + (model.NorthLightGroup.getPassageStatus(2) ? "1" : "0");
				nlight = nlight + (model.NorthLightGroup.getPassageStatus(3) ? "1" : "0");
				nlight = nlight + (model.NorthLightGroup.getPassageStatus(4) ? "1" : "0");
				nlight = nlight + (model.NorthLightGroup.getPassageStatus(5) ? "1" : "0");
				nlight = nlight + (model.NorthLightGroup.getPassageStatus(6) ? "1" : "0");
				nlight = nlight + (model.NorthLightGroup.getPassageStatus(7) ? "1" : "0");
				nlight = nlight + (model.NorthLightGroup.getPassageStatus(8) ? "1" : "0");

				nlight = nlight + (model.NorthLightGroup2.getPassageStatus(1) ? "1" : "0");
				nlight = nlight + (model.NorthLightGroup2.getPassageStatus(2) ? "1" : "0");
				nlight = nlight + (model.NorthLightGroup2.getPassageStatus(3) ? "1" : "0");
				nlight = nlight + (model.NorthLightGroup2.getPassageStatus(4) ? "1" : "0");
				nlight = nlight + (model.NorthLightGroup2.getPassageStatus(5) ? "1" : "0");
				nlight = nlight + (model.NorthLightGroup2.getPassageStatus(6) ? "1" : "0");
				nlight = nlight + (model.NorthLightGroup2.getPassageStatus(7) ? "1" : "0");
				nlight = nlight + (model.NorthLightGroup2.getPassageStatus(8) ? "1" : "0");

				// signalTab.setNlight(TranslatorSignalToDB(nlight, lightlist, "1"));
				signalTab.setNlight(nlight);

				String elight = "";
				elight = elight + (model.EastLightGroup.getPassageStatus(1) ? "1" : "0");
				elight = elight + (model.EastLightGroup.getPassageStatus(2) ? "1" : "0");
				elight = elight + (model.EastLightGroup.getPassageStatus(3) ? "1" : "0");
				elight = elight + (model.EastLightGroup.getPassageStatus(4) ? "1" : "0");
				elight = elight + (model.EastLightGroup.getPassageStatus(5) ? "1" : "0");
				elight = elight + (model.EastLightGroup.getPassageStatus(6) ? "1" : "0");
				elight = elight + (model.EastLightGroup.getPassageStatus(7) ? "1" : "0");
				elight = elight + (model.EastLightGroup.getPassageStatus(8) ? "1" : "0");

				elight = elight + (model.EastLightGroup2.getPassageStatus(1) ? "1" : "0");
				elight = elight + (model.EastLightGroup2.getPassageStatus(2) ? "1" : "0");
				elight = elight + (model.EastLightGroup2.getPassageStatus(3) ? "1" : "0");
				elight = elight + (model.EastLightGroup2.getPassageStatus(4) ? "1" : "0");
				elight = elight + (model.EastLightGroup2.getPassageStatus(5) ? "1" : "0");
				elight = elight + (model.EastLightGroup2.getPassageStatus(6) ? "1" : "0");
				elight = elight + (model.EastLightGroup2.getPassageStatus(7) ? "1" : "0");
				elight = elight + (model.EastLightGroup2.getPassageStatus(8) ? "1" : "0");

				// signalTab.setElight(TranslatorSignalToDB(elight, lightlist, "4"));
				signalTab.setElight(elight);

				String slight = "";
				slight = slight + (model.SouthLightGroup.getPassageStatus(1) ? "1" : "0");
				slight = slight + (model.SouthLightGroup.getPassageStatus(2) ? "1" : "0");
				slight = slight + (model.SouthLightGroup.getPassageStatus(3) ? "1" : "0");
				slight = slight + (model.SouthLightGroup.getPassageStatus(4) ? "1" : "0");
				slight = slight + (model.SouthLightGroup.getPassageStatus(5) ? "1" : "0");
				slight = slight + (model.SouthLightGroup.getPassageStatus(6) ? "1" : "0");
				slight = slight + (model.SouthLightGroup.getPassageStatus(7) ? "1" : "0");
				slight = slight + (model.SouthLightGroup.getPassageStatus(8) ? "1" : "0");

				slight = slight + (model.SouthLightGroup2.getPassageStatus(1) ? "1" : "0");
				slight = slight + (model.SouthLightGroup2.getPassageStatus(2) ? "1" : "0");
				slight = slight + (model.SouthLightGroup2.getPassageStatus(3) ? "1" : "0");
				slight = slight + (model.SouthLightGroup2.getPassageStatus(4) ? "1" : "0");
				slight = slight + (model.SouthLightGroup2.getPassageStatus(5) ? "1" : "0");
				slight = slight + (model.SouthLightGroup2.getPassageStatus(6) ? "1" : "0");
				slight = slight + (model.SouthLightGroup2.getPassageStatus(7) ? "1" : "0");
				slight = slight + (model.SouthLightGroup2.getPassageStatus(8) ? "1" : "0");

				// signalTab.setSlight(TranslatorSignalToDB(slight, lightlist, "7"));
				signalTab.setSlight(slight);

				String wlight = "";
				wlight = wlight + (model.WestLightGroup.getPassageStatus(1) ? "1" : "0");
				wlight = wlight + (model.WestLightGroup.getPassageStatus(2) ? "1" : "0");
				wlight = wlight + (model.WestLightGroup.getPassageStatus(3) ? "1" : "0");
				wlight = wlight + (model.WestLightGroup.getPassageStatus(4) ? "1" : "0");
				wlight = wlight + (model.WestLightGroup.getPassageStatus(5) ? "1" : "0");
				wlight = wlight + (model.WestLightGroup.getPassageStatus(6) ? "1" : "0");
				wlight = wlight + (model.WestLightGroup.getPassageStatus(7) ? "1" : "0");
				wlight = wlight + (model.WestLightGroup.getPassageStatus(8) ? "1" : "0");

				wlight = wlight + (model.WestLightGroup2.getPassageStatus(1) ? "1" : "0");
				wlight = wlight + (model.WestLightGroup2.getPassageStatus(2) ? "1" : "0");
				wlight = wlight + (model.WestLightGroup2.getPassageStatus(3) ? "1" : "0");
				wlight = wlight + (model.WestLightGroup2.getPassageStatus(4) ? "1" : "0");
				wlight = wlight + (model.WestLightGroup2.getPassageStatus(5) ? "1" : "0");
				wlight = wlight + (model.WestLightGroup2.getPassageStatus(6) ? "1" : "0");
				wlight = wlight + (model.WestLightGroup2.getPassageStatus(7) ? "1" : "0");
				wlight = wlight + (model.WestLightGroup2.getPassageStatus(8) ? "1" : "0");

				// signalTab.setWlight(TranslatorSignalToDB(wlight, lightlist, "A"));
				signalTab.setWlight(wlight);

				signalTab.setSeq(inumber);
				signalTab.setPhasename(String.valueOf(inumber));
				signalTab.setPhaseno(inumber);
				signalTab.setSignalscheme(signalscheme);
				signalstagetables.add(signalTab);
			}

			
			signalscheme.setSignalstagetables(signalstagetables);
			signalscheme.setavailable("1");

			signalscheme.setHaswrite("0");
			// System.out.println("*****####**** signalscheme update ready");
			new SignalschemeService().Update(signalscheme);
			// System.out.println("*****####**** signalscheme update complete");
			Scheme schemeFun = new Scheme();
			schemeFun.setGreentimeData(greentimeArr, mingreentimeArr, maxgreentimeArr);
			rtnmap.put("cycle", schemeFun.getCycleValue());
			rtnmap.put("mincycle", schemeFun.getMinCycleValue());
			rtnmap.put("maxcycle", schemeFun.getMaxCycleValue());
			rtnmap.put("success", "ok");// System.out.println("ReadScheme 003");
		} else {
			rtnmap.put("success", "");// System.out.println("ReadScheme 004");
		}
		return JSONObject.parseObject(JSON.toJSONString(rtnmap));
		// return null;
	}

	protected String getChannelInfoFormat1(int index) {
		switch(index) {
		case 1: return "直";
		case 2: return "左";
		case 3: return "右";
		case 4: return "行人";
		case 5: return "非";
		case 6: return "调头";
		case 7: return "行人";
		case 8: return "扩展";
		}
		return "";
	}
	protected String getColorFormat1(String direction, boolean statusA, boolean statusB, int index) {
		String ret = "";
		if(statusA && !statusB) {
			ret = "| "+direction+" " +getChannelInfoFormat1(index);
		}
		return ret;
	}
	public JSONObject entry2JsonObjExportFmt1(ownControlSchemeConfigurationEntry rtn, int schemeid) throws Exception {
		JSONObject rtnmap = new JSONObject();
		//JSONArray al = new JSONArray();
		if (rtn.getSucceed()) {
			int[] greentimeArr = new int[rtn.PhaseConfigurations.size()];
			int[] mingreentimeArr = new int[rtn.PhaseConfigurations.size()];
			int[] maxgreentimeArr = new int[rtn.PhaseConfigurations.size()];
			JSONArray array = new JSONArray();
			rtnmap.put("coordPhase", "0");
			rtnmap.put("phasediff", "0s");
			rtnmap.put("stageNums", rtn.PhaseConfigurations.size());
			for (int i = 0; i < rtn.PhaseConfigurations.size(); i++) {
				ownControlSchemeConfigurationEntry.ownPhaseConfiguration model = (ownControlSchemeConfigurationEntry.ownPhaseConfiguration) rtn.PhaseConfigurations.get(i);
//				JSONObject m = new JSONObject();
//				m.put("stageid", schemeid);
//				m.put("phasename", i + 1);
//				m.put("phaseno", i + 1);
				//m.put("lightstatus", model.getLightSettingItemAsFmt());
				String light = ""+model.getGreentimeAll()+"s ";
				light += getColorFormat1("北", model.NorthLightGroup.getPassageStatus(1), model.NorthLightGroup2.getPassageStatus(1), 1);
				light += getColorFormat1("北", model.NorthLightGroup.getPassageStatus(2), model.NorthLightGroup2.getPassageStatus(2), 2);
				light += getColorFormat1("北", model.NorthLightGroup.getPassageStatus(3), model.NorthLightGroup2.getPassageStatus(3), 3);
				light += getColorFormat1("北", model.NorthLightGroup.getPassageStatus(4), model.NorthLightGroup2.getPassageStatus(4), 4);
				light += getColorFormat1("北", model.NorthLightGroup.getPassageStatus(5), model.NorthLightGroup2.getPassageStatus(5), 5);
				light += getColorFormat1("北", model.NorthLightGroup.getPassageStatus(6), model.NorthLightGroup2.getPassageStatus(6), 6);
				light += getColorFormat1("北", model.NorthLightGroup.getPassageStatus(7), model.NorthLightGroup2.getPassageStatus(7), 7);
				light += getColorFormat1("北", model.NorthLightGroup.getPassageStatus(8), model.NorthLightGroup2.getPassageStatus(8), 8);
				
				light += getColorFormat1("东", model.EastLightGroup.getPassageStatus(1), model.EastLightGroup2.getPassageStatus(1), 1);
				light += getColorFormat1("东", model.EastLightGroup.getPassageStatus(2), model.EastLightGroup2.getPassageStatus(2), 2);
				light += getColorFormat1("东", model.EastLightGroup.getPassageStatus(3), model.EastLightGroup2.getPassageStatus(3), 3);
				light += getColorFormat1("东", model.EastLightGroup.getPassageStatus(4), model.EastLightGroup2.getPassageStatus(4), 4);
				light += getColorFormat1("东", model.EastLightGroup.getPassageStatus(5), model.EastLightGroup2.getPassageStatus(5), 5);
				light += getColorFormat1("东", model.EastLightGroup.getPassageStatus(6), model.EastLightGroup2.getPassageStatus(6), 6);
				light += getColorFormat1("东", model.EastLightGroup.getPassageStatus(7), model.EastLightGroup2.getPassageStatus(7), 7);
				light += getColorFormat1("东", model.EastLightGroup.getPassageStatus(8), model.EastLightGroup2.getPassageStatus(8), 8);

				light += getColorFormat1("南", model.SouthLightGroup.getPassageStatus(1), model.SouthLightGroup2.getPassageStatus(1), 1);
				light += getColorFormat1("南", model.SouthLightGroup.getPassageStatus(2), model.SouthLightGroup2.getPassageStatus(2), 2);
				light += getColorFormat1("南", model.SouthLightGroup.getPassageStatus(3), model.SouthLightGroup2.getPassageStatus(3), 3);
				light += getColorFormat1("南", model.SouthLightGroup.getPassageStatus(4), model.SouthLightGroup2.getPassageStatus(4), 4);
				light += getColorFormat1("南", model.SouthLightGroup.getPassageStatus(5), model.SouthLightGroup2.getPassageStatus(5), 5);
				light += getColorFormat1("南", model.SouthLightGroup.getPassageStatus(6), model.SouthLightGroup2.getPassageStatus(6), 6);
				light += getColorFormat1("南", model.SouthLightGroup.getPassageStatus(7), model.SouthLightGroup2.getPassageStatus(7), 7);
				light += getColorFormat1("南", model.SouthLightGroup.getPassageStatus(8), model.SouthLightGroup2.getPassageStatus(8), 8);

				light += getColorFormat1("西", model.WestLightGroup.getPassageStatus(1), model.WestLightGroup2.getPassageStatus(1), 1);
				light += getColorFormat1("西", model.WestLightGroup.getPassageStatus(2), model.WestLightGroup2.getPassageStatus(2), 2);
				light += getColorFormat1("西", model.WestLightGroup.getPassageStatus(3), model.WestLightGroup2.getPassageStatus(3), 3);
				light += getColorFormat1("西", model.WestLightGroup.getPassageStatus(4), model.WestLightGroup2.getPassageStatus(4), 4);
				light += getColorFormat1("西", model.WestLightGroup.getPassageStatus(5), model.WestLightGroup2.getPassageStatus(5), 5);
				light += getColorFormat1("西", model.WestLightGroup.getPassageStatus(6), model.WestLightGroup2.getPassageStatus(6), 6);
				light += getColorFormat1("西", model.WestLightGroup.getPassageStatus(7), model.WestLightGroup2.getPassageStatus(7), 7);
				light += getColorFormat1("西", model.WestLightGroup.getPassageStatus(8), model.WestLightGroup2.getPassageStatus(8), 8);
				
				array.add(light);
				if(model.CoordinationPhase) {
					rtnmap.put("coordPhase", (i+1));
					rtnmap.put("phasediff", ""+model.PhaseDifference+"s");
				}
//				m.put("iscoor", model.CoordinationPhase ? "1" : "0");
//				m.put("pedearlyend", model.PedestrianEarlyTime);
//				m.put("pedgreenflash", model.PedestrianGreenFlashTime);
//				m.put("pedgreen", model.PedestrianGreenTime);
//				m.put("peddalay", model.PedestrianSlowTime);
//				m.put("allredtime", model.RedTime);
//				m.put("yellowtime", model.YellowTime);
//				m.put("senseinterval", model.InductionInterval);
//				m.put("maxgreen", model.MaximumGreen);
//				m.put("mingreen", model.MinimumGreen);
//				m.put("greenflashtime", model.GreenFlashTime);
//				m.put("greentime", model.PhaseGreenTime);
//				m.put("coortime", model.PhaseDifference);
//				m.put("personbutton", model.PedestrianButtonActivated ? "1" : "0");
//				m.put("yellowflashtime", model.YellowFlashTime);
//				m.put("redyellowHintTime", "");
//				m.put("noCarTimeInterval", "");
//				if(schemeobj!=null) {
//					if(schemeobj.containsKey("PhaseList")) {
//						if(schemeobj.getJSONArray("PhaseList").size()>=(i+1)) {
//							m.put("noCarTimeInterval", ((JSONObject)schemeobj.getJSONArray("PhaseList").get(i)).getString("NoCar_TimeInterval"));
//							m.put("redyellowHintTime", ((JSONObject)schemeobj.getJSONArray("PhaseList").get(i)).getString("ExtinguishedYellow"));
//						}
//					}
//				}
//				m.put("isMain", model.IsMainPhase ? "1" : "0");
//				m.put("phaseAdjustStep", model.StepPhaseAdjustment);
//				m.put("maxcount", model.AccumulatedMaxFrequency);

				greentimeArr[i]=model.getGreentimeAll();
				mingreentimeArr[i]=model.getMinGreentimeAll();
				maxgreentimeArr[i]=model.getMaxGreentimeAll();				
				//al.add(m);
			}
			Scheme schemeFun = new Scheme();
			schemeFun.setGreentimeData(greentimeArr, mingreentimeArr, maxgreentimeArr);

			switch (rtn.ControlMode.getIndex()) {
			case 0:
				rtnmap.put("mode", "退出");
				break;
			case 1:
				rtnmap.put("mode", "定时");
				break;
			case 2:
				rtnmap.put("mode", "感应");
				break;
			case 3:
				rtnmap.put("mode", "绿波带");
				break;
			case 4:
				rtnmap.put("mode", "区域协调");
				break;
			case 5:
				rtnmap.put("mode", "自适应");
				break;
			case 6:
				rtnmap.put("mode", "灭灯");
				break;
			case 7:
				rtnmap.put("mode", "黄闪控制");
				break;
			case 8:
				rtnmap.put("mode", "全红控制");
				break;
			case 9:
				rtnmap.put("mode", "线协调感应");
				break;
			default:
				rtnmap.put("mode", "");
				break;
			}
			rtnmap.put("cycle", schemeFun.getCycleValue());
			rtnmap.put("stages", array);
//			rtnmap.put("cycle", schemeFun.getCycleValue());
//			rtnmap.put("mincycle", schemeFun.getMinCycleValue());
//			rtnmap.put("maxcycle", schemeFun.getMaxCycleValue());
//			rtnmap.put("total", al.size());
//			rtnmap.put("rows", al);
			rtnmap.put("success", "ok");
		} else {
			rtnmap.put("success", "");
		}
		return rtnmap;
	}
	
	public JSONObject Parse_get1(JSONObject param) throws Exception{
		return param;
	}
	public ownControlSchemeConfigurationEntry Parse_get(JSONObject param) throws Exception {
		if(param==null) return null;
		//System.out.println("ownControlSchemeConfiguration JSONObject = "+param.toJSONString());
		byte[] deviceResultBuffer = new byte[] { 4, OperationObject, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 };
		ownControlSchemeConfigurationEntry ret = new ownControlSchemeConfigurationEntry(deviceResultBuffer);
		if (param != null && param.getJSONArray("Bytes") != null) {
			byte[] tmp = GetResultData(param.getJSONArray("Bytes"));
			ret = new ownControlSchemeConfigurationEntry(tmp);
			if (ret.getSucceed()) {
				ret.ControlMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.IndexOf(tmp[2] & 0xFF);
				ret.SchemeNo = (tmp[3] & 0xFF);
				int i = 5;
				int phase = 0;
				while (phase < tmp[4]) {
					ownControlSchemeConfigurationEntry.ownPhaseConfiguration p = ret.NewPhaseConfiguration();
					if ((ret.ControlMode == ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.Timing)
							|| (ret.ControlMode == ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.RegionalCoordination)
							|| (ret.ControlMode == ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.TrainPriority)) {
						p.PhaseGreenTime = (tmp[i] & 0xFF);
						p.GreenFlashTime = (tmp[(i + 1)] & 0xFF);
						p.YellowTime = (tmp[(i + 2)] & 0xFF);
						p.YellowFlashTime = (tmp[(i + 3)] & 0xFF);
						p.ExtinguishedYellow = (tmp[(i + 4)] & 0xFF);
						p.RedTime = (tmp[(i + 5)] & 0xFF);
						p.PedestrianSlowTime = (tmp[(i + 6)] & 0xFF);
						p.PedestrianEarlyTime = (tmp[(i + 7)] & 0xFF);
						p.PedestrianGreenTime = (tmp[(i + 8)] & 0xFF);
						p.PedestrianGreenFlashTime = (tmp[(i + 9)] & 0xFF);
						p.NorthLightGroup = new ownLanePassage(tmp[(i + 10)] & 0xFF);
						p.EastLightGroup = new ownLanePassage(tmp[(i + 11)] & 0xFF);
						p.SouthLightGroup = new ownLanePassage(tmp[(i + 12)] & 0xFF);
						p.WestLightGroup = new ownLanePassage(tmp[(i + 13)] & 0xFF);
						p.NorthLightGroup2 = new ownLanePassage(tmp[(i + 14)] & 0xFF);
						p.EastLightGroup2 = new ownLanePassage(tmp[(i + 15)] & 0xFF);
						p.SouthLightGroup2 = new ownLanePassage(tmp[(i + 16)] & 0xFF);
						p.WestLightGroup2 = new ownLanePassage(tmp[(i + 17)] & 0xFF);
						p.PedestrianButtonActivated = ((tmp[(i + 18)] & 0xFF) == 1);
						i += (SchemeConstantParams.bytesPerUnit_timer);// 5+
					} else if ((ret.ControlMode == ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.Sensing)
							|| (ret.ControlMode == ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.AdaptiveControl)) {
						p.PhaseGreenTime = (tmp[i] & 0xFF);
						p.GreenFlashTime = (tmp[(i + 1)] & 0xFF);
						p.MinimumGreen = (tmp[(i + 2)] & 0xFF);
						p.MaximumGreen = (tmp[(i + 3)] & 0xFF);
						p.InductionInterval = (tmp[(i + 4)] & 0xFF);
						p.YellowTime = (tmp[(i + 5)] & 0xFF);
						p.YellowFlashTime = (tmp[(i + 6)] & 0xFF);
						p.ExtinguishedYellow = (tmp[(i + 7)] & 0xFF);
						p.RedTime = (tmp[(i + 8)] & 0xFF);
						p.IsMainPhase = ((tmp[(i + 9)] & 0xFF) == 1);
						p.StepPhaseAdjustment = (tmp[(i + 10)] & 0xFF);
						p.AccumulatedMaxFrequency = (tmp[(i + 11)] & 0xFF);
						p.PedestrianSlowTime = (tmp[(i + 12)] & 0xFF);
						p.PedestrianEarlyTime = (tmp[(i + 13)] & 0xFF);
						p.PedestrianGreenTime = (tmp[(i + 14)] & 0xFF);
						p.PedestrianGreenFlashTime = (tmp[(i + 15)] & 0xFF);
						p.NorthLightGroup = new ownLanePassage(tmp[(i + 16)] & 0xFF);
						p.EastLightGroup = new ownLanePassage(tmp[(i + 17)] & 0xFF);
						p.SouthLightGroup = new ownLanePassage(tmp[(i + 18)] & 0xFF);
						p.WestLightGroup = new ownLanePassage(tmp[(i + 19)] & 0xFF);
						p.NorthLightGroup2 = new ownLanePassage(tmp[(i + 20)] & 0xFF);
						p.EastLightGroup2 = new ownLanePassage(tmp[(i + 21)] & 0xFF);
						p.SouthLightGroup2 = new ownLanePassage(tmp[(i + 22)] & 0xFF);
						p.WestLightGroup2 = new ownLanePassage(tmp[(i + 23)] & 0xFF);
						p.PedestrianButtonActivated = ((tmp[(i + 24)] & 0xFF) == 1);
						// i += 21;
						i += (SchemeConstantParams.bytesPerUnit_sensor);// 5+
					} else if (ret.ControlMode == ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.LineCoordinationInduction) {
						p.PhaseGreenTime = (tmp[i] & 0xFF);
						p.GreenFlashTime = (tmp[(i + 1)] & 0xFF);
						p.MinimumGreen = (tmp[(i + 2)] & 0xFF);
						p.MaximumGreen = (tmp[(i + 3)] & 0xFF);
						p.InductionInterval = (tmp[(i + 4)] & 0xFF);
						p.YellowTime = (tmp[(i + 5)] & 0xFF);
						p.YellowFlashTime = (tmp[(i + 6)] & 0xFF);
						p.ExtinguishedYellow = (tmp[(i + 7)] & 0xFF);
						p.RedTime = (tmp[(i + 8)] & 0xFF);
						p.CoordinationPhase = ((tmp[(i + 9)] & 0xFF) == 1);
						p.PhaseDifference = (tmp[(i + 10)] & 0xFF);
						p.IsMainPhase = ((tmp[(i + 11)] & 0xFF) == 1);
						p.StepPhaseAdjustment = (tmp[(i + 12)] & 0xFF);
						p.AccumulatedMaxFrequency = (tmp[(i + 13)] & 0xFF);
						p.PedestrianSlowTime = (tmp[(i + 14)] & 0xFF);
						p.PedestrianEarlyTime = (tmp[(i + 15)] & 0xFF);
						p.PedestrianGreenTime = (tmp[(i + 16)] & 0xFF);
						p.PedestrianGreenFlashTime = (tmp[(i + 17)] & 0xFF);
						p.NorthLightGroup = new ownLanePassage(tmp[(i + 18)] & 0xFF);
						p.EastLightGroup = new ownLanePassage(tmp[(i + 19)] & 0xFF);
						p.SouthLightGroup = new ownLanePassage(tmp[(i + 20)] & 0xFF);
						p.WestLightGroup = new ownLanePassage(tmp[(i + 21)] & 0xFF);
						p.NorthLightGroup2 = new ownLanePassage(tmp[(i + 22)] & 0xFF);
						p.EastLightGroup2 = new ownLanePassage(tmp[(i + 23)] & 0xFF);
						p.SouthLightGroup2 = new ownLanePassage(tmp[(i + 24)] & 0xFF);
						p.WestLightGroup2 = new ownLanePassage(tmp[(i + 25)] & 0xFF);
						p.PedestrianButtonActivated = ((tmp[(i + 26)] & 0xFF) == 1);
						// i += 23;
						i += (SchemeConstantParams.bytesPerUnit_green_sensor);// 5+
					} else if (ret.ControlMode == ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.LineCoordination) {
						p.PhaseGreenTime = (tmp[i] & 0xFF);
						p.GreenFlashTime = (tmp[(i + 1)] & 0xFF);
						p.CoordinationPhase = ((tmp[(i + 2)] & 0xFF) == 1);
						p.PhaseDifference = (tmp[(i + 3)] & 0xFF);
						p.YellowTime = (tmp[(i + 4)] & 0xFF);
						p.YellowFlashTime = (tmp[(i + 5)] & 0xFF);
						p.ExtinguishedYellow = (tmp[(i + 6)] & 0xFF);
						p.RedTime = (tmp[(i + 7)] & 0xFF);
						p.PedestrianSlowTime = (tmp[(i + 8)] & 0xFF);
						p.PedestrianEarlyTime = (tmp[(i + 9)] & 0xFF);
						p.PedestrianGreenTime = (tmp[(i + 10)] & 0xFF);
						p.PedestrianGreenFlashTime = (tmp[(i + 11)] & 0xFF);
						p.NorthLightGroup = new ownLanePassage(tmp[(i + 12)] & 0xFF);
						p.EastLightGroup = new ownLanePassage(tmp[(i + 13)] & 0xFF);
						p.SouthLightGroup = new ownLanePassage(tmp[(i + 14)] & 0xFF);
						p.WestLightGroup = new ownLanePassage(tmp[(i + 15)] & 0xFF);
						p.NorthLightGroup2 = new ownLanePassage(tmp[(i + 16)] & 0xFF);
						p.EastLightGroup2 = new ownLanePassage(tmp[(i + 17)] & 0xFF);
						p.SouthLightGroup2 = new ownLanePassage(tmp[(i + 18)] & 0xFF);
						p.WestLightGroup2 = new ownLanePassage(tmp[(i + 19)] & 0xFF);
						p.PedestrianButtonActivated = ((tmp[(i + 20)] & 0xFF) == 1);
						// i += 17;
						i += (SchemeConstantParams.bytesPerUnit_green);// 5+
					}
					ret.PhaseConfigurations.add(p);
					phase++;
				}
			}
			return ret;
		}
		return ret;
	}

}
