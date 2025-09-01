package com.smp2.annuniatorService.toolsZX._5U;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Vector;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.smp.sysSet.domain.Signallights;
import com.smp.sysSet.domain.Signalphase;
import com.smp.sysSet.serviceImpl.SignallightsService;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

import communicate.ownCommand.ownCommandAnswerBase;
import communicate.ownCommand.ownCommandBase;
import communicate.ownCommand.ownLanePassage;
import communicate.ownCommand.ownPresetGreenLightPhaseEntry;

public class CMD_5U_011_PresetGreenLightPhase_get extends RequestCmdOperationObject {
	public CMD_5U_011_PresetGreenLightPhase_get(int QueryCount, int[] PhaseNo) {
		super("GetPresetGreenLightPhase", (byte) ownCommandBase.ownCommandType.InquireSucceedAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.PresetGreenLigthPhase.getIndex());
		for (int i = 0; i < QueryCount; i++) {
			PhaseNoArray.add(PhaseNo[i]);
		}
	}
	public CMD_5U_011_PresetGreenLightPhase_get() {
		super("GetPresetGreenLightPhase", (byte) ownCommandBase.ownCommandType.InquireSucceedAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.PresetGreenLigthPhase.getIndex());
	}
	public Vector<Integer> PhaseNoArray = new Vector<Integer>();// 链表长度=0 表示查询所有

	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception {
		if (wsClient == null)return null;
		if(param==null) return null;
//		JSONArray array = param.getJSONArray("signallithts");
//		for(int i=0;i<array.size();i++) {
//			JSONObject obj = array.getJSONObject(i);
//			PhaseNoArray.add(obj.getInteger("phaseno"));
//		}
		ownPresetGreenLightPhaseEntry rtn = (ownPresetGreenLightPhaseEntry) wsClient.getCmdAnswer_5U(this, signalIP, 1,
				CMD5U_SingletonSetting.getTimeoutMs());
		if(rtn==null) return null;
		JSONObject rtnmap = this.entry2JsonObj(param, rtn);
		return rtnmap;
	}
	public JSONObject setData1(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception {
		if(wsClient == null) return null;
		//if(param==null) return null;
		System.out.println("CMD_5U_011_PresetGreenLightPhase_get");
		PhaseNoArray.clear();
		JSONObject rtnmap = wsClient.getCmdAnswer1_5U(this, signalIP, 1, CMD5U_SingletonSetting.getTimeoutMs());
		System.out.println(rtnmap);
		return rtnmap;
	}


	protected List<Signalphase> getSignalPhaseList(JSONObject param) {
		JSONArray array = param.getJSONArray("PhaseList");
		if(array==null) {
			return null;
		}
		List<Signalphase> list = new ArrayList<>();
		for (int i = 0; i < array.size(); i++) {
			Signalphase item = array.getObject(i, Signalphase.class);
			list.add(item);
		}
		return list;
	}

	public JSONObject entry2JsonObj(JSONObject param, ownPresetGreenLightPhaseEntry rtn) throws Exception {
		JSONObject rtnmap = new JSONObject();
		if (param == null)
			return null;
		int id = param.getIntValue("SIGID");
		List<Signalphase> list = getSignalPhaseList(param);
		List lightlist = new SignallightsService().FindBySingalId(Integer.valueOf(id));
		if (rtn.getSucceed()) {
			System.out.println("ReadPrephases read ok ");
			for (int i = 0; i < rtn.PhaseCount(); i++) {
//				if(i < lightlist.size()) {
//					((Signalphase) lightlist.get(i)).reset();
//				}
				if(list==null) continue;
				if (i < list.size()) {
					((Signalphase) list.get(i)).setPhaseno(Short.valueOf(
							String.valueOf(((ownPresetGreenLightPhaseEntry.ownPresetGreenLightPhase) rtn.PresetPhase
									.get(i)).PhaseNo)));
					((Signalphase) list.get(i)).setAvailable("1");
					String nlight = "";
					nlight = nlight + (((ownPresetGreenLightPhaseEntry.ownPresetGreenLightPhase) rtn.PresetPhase
							.get(i)).NorthOutputStatus.getPassageStatus(1) ? "1" : "0");
					nlight = nlight + (((ownPresetGreenLightPhaseEntry.ownPresetGreenLightPhase) rtn.PresetPhase
							.get(i)).NorthOutputStatus.getPassageStatus(2) ? "1" : "0");
					nlight = nlight + (((ownPresetGreenLightPhaseEntry.ownPresetGreenLightPhase) rtn.PresetPhase
							.get(i)).NorthOutputStatus.getPassageStatus(3) ? "1" : "0");
					nlight = nlight + (((ownPresetGreenLightPhaseEntry.ownPresetGreenLightPhase) rtn.PresetPhase
							.get(i)).NorthOutputStatus.getPassageStatus(4) ? "1" : "0");
					nlight = nlight + (((ownPresetGreenLightPhaseEntry.ownPresetGreenLightPhase) rtn.PresetPhase
							.get(i)).NorthOutputStatus.getPassageStatus(5) ? "1" : "0");
					nlight = nlight + (((ownPresetGreenLightPhaseEntry.ownPresetGreenLightPhase) rtn.PresetPhase
							.get(i)).NorthOutputStatus.getPassageStatus(6) ? "1" : "0");

					((Signalphase) list.get(i)).setNlight(Formtstr(TranslatorSignalToDB(nlight, lightlist, "1")));
					String elight = "";
					elight = elight + (((ownPresetGreenLightPhaseEntry.ownPresetGreenLightPhase) rtn.PresetPhase
							.get(i)).EastOutputStatus.getPassageStatus(1) ? "1" : "0");
					elight = elight + (((ownPresetGreenLightPhaseEntry.ownPresetGreenLightPhase) rtn.PresetPhase
							.get(i)).EastOutputStatus.getPassageStatus(2) ? "1" : "0");
					elight = elight + (((ownPresetGreenLightPhaseEntry.ownPresetGreenLightPhase) rtn.PresetPhase
							.get(i)).EastOutputStatus.getPassageStatus(3) ? "1" : "0");
					elight = elight + (((ownPresetGreenLightPhaseEntry.ownPresetGreenLightPhase) rtn.PresetPhase
							.get(i)).EastOutputStatus.getPassageStatus(4) ? "1" : "0");
					elight = elight + (((ownPresetGreenLightPhaseEntry.ownPresetGreenLightPhase) rtn.PresetPhase
							.get(i)).EastOutputStatus.getPassageStatus(5) ? "1" : "0");
					elight = elight + (((ownPresetGreenLightPhaseEntry.ownPresetGreenLightPhase) rtn.PresetPhase
							.get(i)).EastOutputStatus.getPassageStatus(6) ? "1" : "0");

					((Signalphase) list.get(i)).setElight(Formtstr(TranslatorSignalToDB(elight, lightlist, "4")));
					String slight = "";
					slight = slight + (((ownPresetGreenLightPhaseEntry.ownPresetGreenLightPhase) rtn.PresetPhase
							.get(i)).SouthOutputStatus.getPassageStatus(1) ? "1" : "0");
					slight = slight + (((ownPresetGreenLightPhaseEntry.ownPresetGreenLightPhase) rtn.PresetPhase
							.get(i)).SouthOutputStatus.getPassageStatus(2) ? "1" : "0");
					slight = slight + (((ownPresetGreenLightPhaseEntry.ownPresetGreenLightPhase) rtn.PresetPhase
							.get(i)).SouthOutputStatus.getPassageStatus(3) ? "1" : "0");
					slight = slight + (((ownPresetGreenLightPhaseEntry.ownPresetGreenLightPhase) rtn.PresetPhase
							.get(i)).SouthOutputStatus.getPassageStatus(4) ? "1" : "0");
					slight = slight + (((ownPresetGreenLightPhaseEntry.ownPresetGreenLightPhase) rtn.PresetPhase
							.get(i)).SouthOutputStatus.getPassageStatus(5) ? "1" : "0");
					slight = slight + (((ownPresetGreenLightPhaseEntry.ownPresetGreenLightPhase) rtn.PresetPhase
							.get(i)).SouthOutputStatus.getPassageStatus(6) ? "1" : "0");
					((Signalphase) list.get(i)).setSlight(Formtstr(TranslatorSignalToDB(slight, lightlist, "7")));

					String wlight = "";
					wlight = wlight + (((ownPresetGreenLightPhaseEntry.ownPresetGreenLightPhase) rtn.PresetPhase
							.get(i)).WestOutputStatus.getPassageStatus(1) ? "1" : "0");
					wlight = wlight + (((ownPresetGreenLightPhaseEntry.ownPresetGreenLightPhase) rtn.PresetPhase
							.get(i)).WestOutputStatus.getPassageStatus(2) ? "1" : "0");
					wlight = wlight + (((ownPresetGreenLightPhaseEntry.ownPresetGreenLightPhase) rtn.PresetPhase
							.get(i)).WestOutputStatus.getPassageStatus(3) ? "1" : "0");
					wlight = wlight + (((ownPresetGreenLightPhaseEntry.ownPresetGreenLightPhase) rtn.PresetPhase
							.get(i)).WestOutputStatus.getPassageStatus(4) ? "1" : "0");
					wlight = wlight + (((ownPresetGreenLightPhaseEntry.ownPresetGreenLightPhase) rtn.PresetPhase
							.get(i)).WestOutputStatus.getPassageStatus(5) ? "1" : "0");
					wlight = wlight + (((ownPresetGreenLightPhaseEntry.ownPresetGreenLightPhase) rtn.PresetPhase
							.get(i)).WestOutputStatus.getPassageStatus(6) ? "1" : "0");
					((Signalphase) list.get(i)).setWlight(Formtstr(TranslatorSignalToDB(wlight, lightlist, "A")));
				}
			}
			rtnmap.put("success", "ok");
		} else {
			rtnmap.put("success", "");
		}
		if(list!=null) {
			ArrayList<Object> al = new ArrayList<>();
			for (int i = 0; i < list.size(); i++) {
				Map<String, Object> m = new HashMap<>();
				m.put("itemid", Long.valueOf(((Signalphase) list.get(i)).getItemid()));
				m.put("phaseno",
						((Signalphase) list.get(i)).getPhaseno() == null ? "" : ((Signalphase) list.get(i)).getPhaseno());
				m.put("phasename", ((Signalphase) list.get(i)).getPhasename() == null ? ""
						: ((Signalphase) list.get(i)).getPhasename());
				m.put("nlight",
						((Signalphase) list.get(i)).getNlight() == null ? "" : ((Signalphase) list.get(i)).getNlight());
				m.put("elight",
						((Signalphase) list.get(i)).getElight() == null ? "" : ((Signalphase) list.get(i)).getElight());
				m.put("slight",
						((Signalphase) list.get(i)).getSlight() == null ? "" : ((Signalphase) list.get(i)).getSlight());
				m.put("wlight",
						((Signalphase) list.get(i)).getWlight() == null ? "" : ((Signalphase) list.get(i)).getWlight());
				m.put("haswrite",
						((Signalphase) list.get(i)).getHaswrite() == null ? "" : ((Signalphase) list.get(i)).getHaswrite());
				m.put("available", ((Signalphase) list.get(i)).getAvailable() == null ? ""
						: ((Signalphase) list.get(i)).getAvailable());
				al.add(m);
			}
			rtnmap.put("total", list.size());
			rtnmap.put("rows", al);
		}else {
			rtnmap.put("total", 0);
			rtnmap.put("rows", "[]");
		}
		return rtnmap;
	}
    public JSONObject Parse_get1(JSONObject params)  throws Exception{
    	System.out.println("CMD_5U_011_PresetGreenLightPhase_get Parse_set1");
		//JSONObject retobj=new JSONObject();
		//if(ret==null) return retobj;
		params.put("success", "ok");
//		if(ret.getSucceed()) {
//			retobj.put("success", "ok");
//		}else {
//			retobj.put("success", "");
//		}
		return params;
    }
	public ownPresetGreenLightPhaseEntry Parse_get(JSONObject param) throws Exception {
		byte[] deviceResultBuffer = new byte[] { 4, OperationObject, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 };
		ownPresetGreenLightPhaseEntry ret = new ownPresetGreenLightPhaseEntry(deviceResultBuffer);
		if (param != null && param.getJSONArray("Bytes") != null) {
			byte[] tmp = GetResultData(param.getJSONArray("Bytes"));
			ret = new ownPresetGreenLightPhaseEntry(tmp);
			if (ret.getSucceed()) {
				int i = 3;
				while (i < tmp.length) {
					ownPresetGreenLightPhaseEntry.ownPresetGreenLightPhase p = ret.NewPhase();

					p.PhaseNo = (tmp[i] & 0xFF);
					p.NorthOutputStatus = new ownLanePassage(tmp[(i + 1)] & 0xFF);
					p.EastOutputStatus = new ownLanePassage(tmp[(i + 2)] & 0xFF);
					p.SouthOutputStatus = new ownLanePassage(tmp[(i + 3)] & 0xFF);
					p.WestOutputStatus = new ownLanePassage(tmp[(i + 4)] & 0xFF);
					p.NorthOutputStatus2 = new ownLanePassage(tmp[(i + 5)] & 0xFF);
					p.EastOutputStatus2 = new ownLanePassage(tmp[(i + 6)] & 0xFF);
					p.SouthOutputStatus2 = new ownLanePassage(tmp[(i + 7)] & 0xFF);
					p.WestOutputStatus2 = new ownLanePassage(tmp[(i + 8)] & 0xFF);

					ret.PresetPhase.add(p);
					i += 9;
				}
			}

			return ret;
		}
		return ret;
	}

	private String Formtstr(String str) {
		String fstr = "000000000000";
		fstr = str + fstr.substring(6, fstr.length());
		return fstr;
	}

	private String TranslatorSignalToDB(String lights, List<Signallights> lightlist, String Direction)
			throws Exception {
		String Schemelight = "";
		String[] lightary = new String[6];
		for (int i = 0; i < lightary.length; i++) {
			lightary[i] = "0";
		}

		if (Direction.equals("1")) {
			int appendlight = 0;
			for (int index = 0; index < lights.length(); index++) {
				if (lights.charAt(index) == '1') {
					String lighthere = ((Signallights) lightlist.get(index + appendlight)).getLights();
					lighthere = lighthere == null ? "" : lighthere;
					if (lighthere.equals("1")) {
						lightary[2] = "1";
					}
					if (lighthere.equals("2")) {
						lightary[1] = "1";
					}
					if (lighthere.equals("3")) {
						lightary[5] = "1";
					}
					if (lighthere.equals("4")) {
						lightary[3] = "1";
					}
					if (lighthere.equals("5")) {
						lightary[4] = "1";
					}
					if (lighthere.equals("6")) {
						lightary[0] = "1";
					}
				}
			}
		}

		if (Direction.equals("4")) {
			int appendlight = 8;
			for (int index = 0; index < lights.length(); index++) {
				if (lights.charAt(index) == '1') {
					String lighthere = ((Signallights) lightlist.get(index + appendlight)).getLights();
					lighthere = lighthere == null ? "" : lighthere;
					if (lighthere.equals("1")) {
						lightary[2] = "1";
					}
					if (lighthere.equals("2")) {
						lightary[1] = "1";
					}
					if (lighthere.equals("3")) {
						lightary[5] = "1";
					}
					if (lighthere.equals("4")) {
						lightary[3] = "1";
					}
					if (lighthere.equals("5")) {
						lightary[4] = "1";
					}
					if (lighthere.equals("6")) {
						lightary[0] = "1";
					}
				}
			}
		}
		if (Direction.equals("7")) {
			int appendlight = 16;
			for (int index = 0; index < lights.length(); index++) {
				if (lights.charAt(index) == '1') {
					String lighthere = ((Signallights) lightlist.get(index + appendlight)).getLights();
					lighthere = lighthere == null ? "" : lighthere;
					if (lighthere.equals("1")) {
						lightary[2] = "1";
					}
					if (lighthere.equals("2")) {
						lightary[1] = "1";
					}
					if (lighthere.equals("3")) {
						lightary[5] = "1";
					}
					if (lighthere.equals("4")) {
						lightary[3] = "1";
					}
					if (lighthere.equals("5")) {
						lightary[4] = "1";
					}
					if (lighthere.equals("6")) {
						lightary[0] = "1";
					}
				}
			}
		}

		if (Direction.equals("A")) {
			int appendlight = 24;
			for (int index = 0; index < lights.length(); index++) {
				if (lights.charAt(index) == '1') {
					String lighthere = ((Signallights) lightlist.get(index + appendlight)).getLights();
					lighthere = lighthere == null ? "" : lighthere;
					if (lighthere.equals("1")) {
						lightary[2] = "1";
					}
					if (lighthere.equals("2")) {
						lightary[1] = "1";
					}
					if (lighthere.equals("3")) {
						lightary[5] = "1";
					}
					if (lighthere.equals("4")) {
						lightary[3] = "1";
					}
					if (lighthere.equals("5")) {
						lightary[4] = "1";
					}
					if (lighthere.equals("6")) {
						lightary[0] = "1";
					}
				}
			}
		}
		for (int i = 0; i < lightary.length; i++) {
			Schemelight = Schemelight + lightary[i];
		}
		Schemelight = Schemelight + "000000";
		return Schemelight;
	}
}
