package com.smp2.annuniatorService.toolsZX._4U;

import java.util.Iterator;
import java.util.Vector;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

import communicate.sbCommand.sbCommandBase.sbOperationObject;
import communicate.sbCommand.sbSchemeEntry;
import communicate.sbCommand.sbSchemeListEntry;
import communicate.sbCommand.sbStandardAnswer;

public class CMD_4U_ED_SetProject extends RequestCmdOperationObject {
	public CMD_4U_ED_SetProject(sbSchemeListEntry entry) {
		super("SetProject");
		for (int i = 0; i < entry.SchemeListEntry.size(); i++) {
			Phrase_4U p = new Phrase_4U();
			PhraseList.add(p);
		}
		BuildCommandJson(entry);
	}

	public int ProjectID;

	public Vector<Phrase_4U> PhraseList = new Vector<Phrase_4U>();

	public sbStandardAnswer Parse_4U(JSONObject param) throws Exception {
		sbStandardAnswer ret = new sbStandardAnswer(sbOperationObject.Known, null);
		if (param != null && param.getJSONArray("Bytes") != null) {
			byte[] tmp = GetResultData_4U(param.getJSONArray("Bytes"));
			ret = new sbStandardAnswer(sbOperationObject.SetSpecifiedSchemeList, tmp);

			return ret;
		}

		return ret;
	}

	public void SetPhraseLedColor(int phaseId, String direction, String lane, String color) {
		if (phaseId > PhraseList.size() || phaseId < 1)
			return;
		Phrase_4U phase = PhraseList.get(phaseId - 1);
		phase.PhraseNo = phaseId;

		Phrase_Led_Color_4U Phrase_Led_Color = null;
		if ("East".equals(direction))
			Phrase_Led_Color = phase.Lane_LedColor.East;
		else if ("West".equals(direction))
			Phrase_Led_Color = phase.Lane_LedColor.West;
		else if ("South".equals(direction))
			Phrase_Led_Color = phase.Lane_LedColor.South;
		else if ("North".equals(direction))
			Phrase_Led_Color = phase.Lane_LedColor.North;
		else
			return;

		if ("Left".equals(lane))
			Phrase_Led_Color.Lane_Left = color;
		else if ("Go".equals(lane))
			Phrase_Led_Color.Lane_Go = color;
		else if ("Right".equals(lane))
			Phrase_Led_Color.Lane_Right = color;
		else if ("NonDrive".equals(lane))
			Phrase_Led_Color.Lane_NonDrive = color;
		else if ("Reserve".equals(lane))
			Phrase_Led_Color.Lane_Reserve = color;
		else if ("Foot1".equals(lane))
			Phrase_Led_Color.Lane_Foot1 = color;
		else if ("Foot2".equals(lane))
			Phrase_Led_Color.Lane_Foot2 = color;
	}

	public void SetPhraseTime(int phaseId, int GLedTime, int GsLedTime, int YsLedTime, int YLedTime, int RdYtTime,
			int AheadEndTime, int FootGsTime) {
		if (phaseId > PhraseList.size() || phaseId < 1)
			return;
		Phrase_4U phase = PhraseList.get(phaseId - 1);
		phase.GLedTime = GLedTime;
		phase.GsLedTime = GsLedTime;
		phase.YsLedTime = YsLedTime;
		phase.YLedTime = YLedTime;
		phase.RdYtTime = RdYtTime;
		phase.AheadEndTime = AheadEndTime;
		phase.FootGsTime = FootGsTime;
	}

	public void BuildCommandJson(sbSchemeListEntry _EntryList) {
		if (_EntryList.SchemeListEntry.size() > 0) {
			ProjectID = _EntryList.SchemeListEntry.get(0).getSchemeNo();// 方案号
			for (int ii = 0; ii < _EntryList.SchemeListEntry.size(); ii++) {
				sbSchemeEntry _Entry = _EntryList.SchemeListEntry.get(ii);

				SetPhraseTime(_Entry.getPhaseNumber(), _Entry.getGreenTime(), _Entry.getGreenFlash(),
						_Entry.getYellowFlash(), _Entry.getYellowTime(), _Entry.getRedToYellowTime(),
						_Entry.getBeforeEndTime(), _Entry.getPedestrianGreenFlashTime());

				for (int i = 0; i < 4; i++) {
					String direction = "";
					if (i == 0)
						direction = "East";
					else if (i == 1)
						direction = "West";
					else if (i == 2)
						direction = "South";
					else if (i == 3)
						direction = "North";

					for (int j = 0; j < 7; j++) {
						String lane = "";
						String v = "Red";
						if (j == 0) {
							lane = "Left";
							if (i == 0)
								v = ColorConvert(_Entry.getEastLeft2());
							else if (i == 1)
								v = ColorConvert(_Entry.getWestLeft2());
							else if (i == 2)
								v = ColorConvert(_Entry.getSouthLeft2());
							else if (i == 3)
								v = ColorConvert(_Entry.getNorthLeft2());
						} else if (j == 1) {
							lane = "Go";
							if (i == 0)
								v = ColorConvert(_Entry.getEastStraight2());
							else if (i == 1)
								v = ColorConvert(_Entry.getWestStraight2());
							else if (i == 2)
								v = ColorConvert(_Entry.getSouthStraight2());
							else if (i == 3)
								v = ColorConvert(_Entry.getNorthStraight2());
						} else if (j == 2) {
							lane = "Right";
							if (i == 0)
								v = ColorConvert(_Entry.getEastRight2());
							else if (i == 1)
								v = ColorConvert(_Entry.getWestRight2());
							else if (i == 2)
								v = ColorConvert(_Entry.getSouthRight2());
							else if (i == 3)
								v = ColorConvert(_Entry.getNorthRight2());
						} else if (j == 3) {
							lane = "NonDrive";
							if (i == 0)
								v = ColorConvert(_Entry.getEastNonMotor2());
							else if (i == 1)
								v = ColorConvert(_Entry.getWestNonMotor2());
							else if (i == 2)
								v = ColorConvert(_Entry.getSouthNonMotor2());
							else if (i == 3)
								v = ColorConvert(_Entry.getNorthNonMotor2());
						} else if (j == 4) {
							lane = "Reserve";
							if (i == 0)
								v = ColorConvert(_Entry.getEastAlternate2());
							else if (i == 1)
								v = ColorConvert(_Entry.getWestAlternate2());
							else if (i == 2)
								v = ColorConvert(_Entry.getSouthAlternate2());
							else if (i == 3)
								v = ColorConvert(_Entry.getNorthAlternate2());
						} else if (j == 5) {
							lane = "Foot1";
							if (i == 0)
								v = ColorConvert(_Entry.getEastSideWalk1_2());
							else if (i == 1)
								v = ColorConvert(_Entry.getWestSideWalk1_2());
							else if (i == 2)
								v = ColorConvert(_Entry.getSouthSideWalk1_2());
							else if (i == 3)
								v = ColorConvert(_Entry.getNorthSideWalk1_2());
						} else if (j == 6) {
							lane = "Foot2";
							if (i == 0)
								v = ColorConvert(_Entry.getEastSideWalk1_2());
							else if (i == 1)
								v = ColorConvert(_Entry.getWestSideWalk1_2());
							else if (i == 2)
								v = ColorConvert(_Entry.getSouthSideWalk1_2());
							else if (i == 3)
								v = ColorConvert(_Entry.getNorthSideWalk1_2());
						}

						SetPhraseLedColor(_Entry.getPhaseNumber(), direction, lane, v);
					}
				}
			}
		}
	}

	public String ColorConvert(int c) {
		String strC = "Red";
		switch (c) {
		case 0: {
			strC = "Red";
			break;
		}
		case 1: {
			strC = "Green";
			break;
		}
		case 2: {
			strC = "YellowFlash";
			break;
		}
		case 3: {
			strC = "RedFlash";
			break;
		}
		case 4: {
			strC = "GreenFlash";
			break;
		}
		case 5: {
			strC = "Yellow";
			break;
		}
		}

		return strC;
	}

	public class Phrase_4U// 相位
	{
		public Phrase_4U() {
			AheadEndTime = 0;
			FootGsTime = 0;
			GLedTime = 0;
			GsLedTime = 0;
			PhraseNo = 1;
			RdYtTime = 0;
			YLedTime = 0;
			YsLedTime = 0;
			Lane_LedColor = new Phrase_Lane_Led_Color_4U();
		}

		public int AheadEndTime;
		public int FootGsTime;
		public int GLedTime;
		public int GsLedTime;
		public int PhraseNo;
		public int RdYtTime;
		public int YLedTime;
		public int YsLedTime;
		public Phrase_Lane_Led_Color_4U Lane_LedColor;
	}

	public class Phrase_Lane_Led_Color_4U {
		public Phrase_Lane_Led_Color_4U() {
			East = new Phrase_Led_Color_4U();
			West = new Phrase_Led_Color_4U();
			South = new Phrase_Led_Color_4U();
			North = new Phrase_Led_Color_4U();
		}

		public Phrase_Led_Color_4U East;
		public Phrase_Led_Color_4U West;
		public Phrase_Led_Color_4U South;
		public Phrase_Led_Color_4U North;
	}

	public class Phrase_Led_Color_4U// 通道
	{
		public Phrase_Led_Color_4U() {
			Lane_Left = "RED";
			Lane_Go = "RED";
			Lane_Right = "RED";
			Lane_NonDrive = "RED";
			Lane_Reserve = "RED";
			Lane_Foot1 = "RED";
			Lane_Foot2 = "RED";
		}

		public String Lane_Left;
		public String Lane_Go;
		public String Lane_Right;
		public String Lane_NonDrive;
		public String Lane_Reserve;
		public String Lane_Foot1;
		public String Lane_Foot2;
	}

	public CMD_4U_ED_SetProject() {
		super("SetProject");
	}

	public JSONObject Parse_4U1(JSONObject params) throws Exception {
		sbStandardAnswer ret = Parse_4U(params);
		JSONObject retobj = new JSONObject();
		if (ret == null)
			return retobj;
		if (ret.getSucceed()) {
			retobj.put("success", "ok");
		} else {
			retobj.put("success", "");
		}
		return retobj;
	}

	protected void jsonobj2params(JSONObject param) {
		PhraseList.clear();
		sbSchemeListEntry List = new sbSchemeListEntry();
		JSONArray array = param.getJSONArray("SchemeList");
		for (Iterator<Object> iter = array.iterator(); iter.hasNext();) {
			JSONObject jsonObject = (JSONObject) iter.next();

			sbSchemeEntry e = new sbSchemeEntry();
			e.setSchemeNo(jsonObject.getIntValue("stageid"));
			e.setPhaseCount(array.size());
			e.setPhaseNumber(jsonObject.getIntValue("phaseno"));
			e.setGreenTime(jsonObject.getIntValue("greentime"));
			e.setGreenFlash(jsonObject.getIntValue("greenflashtime"));
			e.setYellowFlash(jsonObject.getIntValue("yellowflashtime"));
			e.setYellowTime(jsonObject.getIntValue("yellowtime"));
			e.setRedToYellowTime(jsonObject.getIntValue("redyellowHintTime"));
			e.setPedestrianGreenFlashTime(jsonObject.getIntValue("pedgreenflash"));
			e.setBeforeEndTime(jsonObject.getIntValue("pedearlyend"));
			String east = "", west = "", south = "", north = "";
			east = jsonObject.getString("elight");
			west = jsonObject.getString("wlight");
			south = jsonObject.getString("slight");
			north = jsonObject.getString("nlight");
			e.setWestStraight2(Integer.parseInt(east.substring(0, 1)));
			e.setWestLeft2(Integer.parseInt(east.substring(1, 2)));
			e.setWestRight2(Integer.parseInt(east.substring(2, 3)));
			e.setWestSideWalk1_2(Integer.parseInt(east.substring(3, 4)));
			e.setWestNonMotor2(Integer.parseInt(east.substring(4, 5)));
			e.setWestAlternate2(Integer.parseInt(east.substring(7, 8)));
			// e.setWe

			e.setEastStraight2(Integer.parseInt(west.substring(0, 1)));
			e.setEastLeft2(Integer.parseInt(west.substring(1, 2)));
			e.setEastRight2(Integer.parseInt(west.substring(2, 3)));
			e.setEastSideWalk1_2(Integer.parseInt(west.substring(3, 4)));
			e.setEastNonMotor2(Integer.parseInt(west.substring(4, 5)));
			e.setEastAlternate2(Integer.parseInt(west.substring(7, 8)));

			e.setNorthStraight2(Integer.parseInt(south.substring(0, 1)));
			e.setNorthLeft2(Integer.parseInt(south.substring(1, 2)));
			e.setNorthRight2(Integer.parseInt(south.substring(2, 3)));
			e.setNorthSideWalk1_2(Integer.parseInt(south.substring(3, 4)));
			e.setNorthNonMotor2(Integer.parseInt(south.substring(4, 5)));
			e.setNorthAlternate2(Integer.parseInt(south.substring(7, 8)));

			e.setSouthStraight2(Integer.parseInt(north.substring(0, 1)));
			e.setSouthLeft2(Integer.parseInt(north.substring(1, 2)));
			e.setSouthRight2(Integer.parseInt(north.substring(2, 3)));
			e.setSouthSideWalk1_2(Integer.parseInt(north.substring(3, 4)));
			e.setSouthNonMotor2(Integer.parseInt(north.substring(4, 5)));
			e.setSouthAlternate2(Integer.parseInt(north.substring(7, 8)));

			List.SchemeListEntry.add(e);
		}
		for (int i = 0; i < List.SchemeListEntry.size(); i++) {
			Phrase_4U p = new Phrase_4U();
			PhraseList.add(p);
		}

		BuildCommandJson(List);
	}
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		if(param==null) return null;
		JSONObject rtnmap = new JSONObject();
		JSONArray items = param.getJSONArray("SCHEMEIDARRAY");
		jsonobj2params(param);	
		if(items.size()>0) {	
			int result = 0;
			JSONArray resultarr = new JSONArray();
			for(int i=0;i<items.size();i++) {
				JSONObject item = items.getJSONObject(i);
				int schemeid = item.getIntValue("SCHEMEID");
				//int ctrlmode = item.getIntValue("CTRLMODE");
				ProjectID = schemeid;
				JSONObject rtnmap2 = wsClient.getCmdAnswer_4U1(this, signalIP, 1, 20000);
				//rtnmap.put(title, rtnmap2.getString("success"));
				if(rtnmap2.getString("success").equals("ok")) {
					if(result==0)result = 1;
					
				}
				resultarr.add(rtnmap2);
			}
			rtnmap.put("result", resultarr);
			if(result==1)rtnmap.put("success", "ok");
			else rtnmap.put("success", "");			
		}else {
			rtnmap = wsClient.getCmdAnswer_4U1(this, signalIP, 1, 20000);
		}
		//JSONObject rtnmap = this.entry2JsonObj(rtn);
		return rtnmap;
	}
	public JSONObject setData2(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception {
		if (wsClient == null)
			return null;
		if (param == null)
			return null;
		jsonobj2params(param);
		JSONObject rtnmap = wsClient.getCmdAnswer_4U1(this, signalIP, 0, 20000);
		// JSONObject rtnmap = this.entry2JsonObj(rtn);
		return rtnmap;
	}
}
