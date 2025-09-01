package com.smp2.annuniatorService.toolsZX._5U;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;

import communicate.ownCommand.ownBRTPhaseSettingEntry;
import communicate.ownCommand.ownBRTPhaseSettingSetAnswer;
import communicate.ownCommand.ownCommandAnswerBase;
import communicate.ownCommand.ownCommandBase;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_5U_251_BRTPhaseSetting_set extends RequestCmdOperationObject {
	public CMD_5U_251_BRTPhaseSetting_set(ownBRTPhaseSettingEntry entry) {
		super("SetBRTPhaseSetting", (byte) ownCommandBase.ownCommandType.SetUpAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.BRTPhaseSetting.getIndex());
		if (entry.phaseNo == 0) {
			operationName = "AddBRTPhaseSetting";
		}
		PhaseNo = entry.phaseNo;
		ownBRTPhaseSettingEntry.ownPhaseConfiguration p = (ownBRTPhaseSettingEntry.ownPhaseConfiguration) entry.PhaseConfigurations
				.elementAt(0);

		PhaseGreenTime = p.PhaseGreenTime;
		GreenFlashTime = p.GreenFlashTime;
		YellowTime = p.YellowTime;
		YellowFlashTime = p.YellowFlashTime;
		YellowHintAfterRedTime = p.YellowHintAfterRedTime;
		AllRedTime = p.AllredTime;
		PersonSlowOnTime = p.PersonSlowOnTime;
		PersonEarlyOffTime = p.PersonEarlyOffTime;
		PersonGreenTime = p.PersonGreenTime;
		PersonGreenFlashTime = p.PersonGreenFlashTime;
		PhaseLightColor.North.SetColor(p.NorthLightGroup.getValue(), p.NorthLightGroup2.getValue());
		PhaseLightColor.East.SetColor(p.EastLightGroup.getValue(), p.EastLightGroup2.getValue());
		PhaseLightColor.South.SetColor(p.SouthLightGroup.getValue(), p.SouthLightGroup2.getValue());
		PhaseLightColor.West.SetColor(p.WestLightGroup.getValue(), p.WestLightGroup2.getValue());
	}

	public int PhaseNo;// 0表示新增
	public int PhaseGreenTime;
	public int GreenFlashTime;
	public int YellowTime;
	public int YellowFlashTime;
	public int YellowHintAfterRedTime;
	public int AllRedTime;
	public int PersonSlowOnTime;
	public int PersonEarlyOffTime;
	public int PersonGreenTime;
	public int PersonGreenFlashTime;
	public DirectionLane_5U PhaseLightColor = new DirectionLane_5U();

	public ownCommandAnswerBase Parse_set(JSONObject param) throws Exception {
		// byte [] deviceResultBuffer = new byte[]{CommandType, OperationObject, 0, 0,
		// 0,0,0,0,0,0,0,0,0,0,0};
		int len = param.getJSONArray("Bytes").size();
		byte[] deviceResultBuffer = new byte[len];
		for (int i = 0; i < len; i++)
			deviceResultBuffer[i] = param.getJSONArray("Bytes").getByte(i);
		return new ownBRTPhaseSettingSetAnswer(deviceResultBuffer);
	}

	public class DirectionLane_5U {
		public DirectionLane_5U() {
			North = new LaneLedColor_5U();
			East = new LaneLedColor_5U();
			South = new LaneLedColor_5U();
			West = new LaneLedColor_5U();
		}

		public LaneLedColor_5U North;
		public LaneLedColor_5U East;
		public LaneLedColor_5U South;
		public LaneLedColor_5U West;
	}

	public class LaneLedColor_5U {
		public LaneLedColor_5U() {
			Straight = "Red";
			TurnLeft = "Red";
			TurnRight = "Red";
			Sidewalk = "Red";
			NonMotorized = "Red";
			TurnRound = "Red";
			Extend1 = "Red";
			Extend2 = "Red";
		}

		public String Straight;
		public String TurnLeft;
		public String TurnRight;
		public String Sidewalk;
		public String NonMotorized;
		public String TurnRound;
		public String Extend1;
		public String Extend2;

		public void SetColor(int color1, int color2) {
			for (int i = 0; i < 8; i++) {
				byte c1 = (byte) ((byte) (color1 >> i) & 0x01);
				byte c2 = (byte) ((byte) (color2 >> i) & 0x01);
				String Color = "Red";
				if (c1 == 0 && c2 == 0)
					Color = "Red";
				else if (c1 == 0 && c2 == 1)
					Color = "Off";
				else if (c1 == 1 && c2 == 0)
					Color = "Green";
				else if (c1 == 1 && c2 == 1)
					Color = "YellowFlash";
				switch (i) {
				case 0:
					Straight = Color;
					break;
				case 1:
					TurnLeft = Color;
					break;
				case 2:
					TurnRight = Color;
					break;
				case 3:
					Sidewalk = Color;
					break;
				case 4:
					NonMotorized = Color;
					break;
				case 5:
					TurnRound = Color;
					break;
				case 6:
					Extend1 = Color;
					break;
				case 7:
					Extend2 = Color;
					break;
				}
			}
		}
	}

	public JSONObject Parse_set1(JSONObject params) throws Exception {
		ownCommandAnswerBase ret = Parse_set(params);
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

	public CMD_5U_251_BRTPhaseSetting_set() {
		super("SetBRTPhaseSetting", (byte) ownCommandBase.ownCommandType.SetUpAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.BRTPhaseSetting.getIndex());
	}

	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception {
		if (wsClient == null)
			return null;
		if (param == null)
			return null;
		jsonobj2params(param);
		JSONObject rtnmap = wsClient.setCmdAnswer1_5U(this, signalIP, 1, CMD5U_SingletonSetting.getTimeoutMs());
		// JSONObject rtnmap = this.entry2JsonObj(rtn);
		return rtnmap;
	}

	protected void jsonobj2params(JSONObject param) {
		JSONArray array = param.getJSONArray("signalscheme");// JSONArray.fromObject(this.resultObj.get("signalscheme").toString());
		PhaseNo = param.getIntValue("PHASEID");
		if (PhaseNo == 0) {
			operationName = "AddBRTPhaseSetting";
		}
		ownBRTPhaseSettingEntry BrtPhaseConfiguration = new ownBRTPhaseSettingEntry();
		ownBRTPhaseSettingEntry.ownPhaseConfiguration p = BrtPhaseConfiguration.NewPhaseConfiguration();
		JSONObject obj = array.getJSONObject(0);
		PhaseGreenTime = obj.getIntValue("greentime");// p.PhaseGreenTime;
		GreenFlashTime = obj.getIntValue("greenflashtime");// p.GreenFlashTime;
		YellowTime = obj.getIntValue("yellowtime");// p.YellowTime;
		YellowFlashTime = obj.getIntValue("yellowflashtime");// p.YellowFlashTime;
		YellowHintAfterRedTime = obj.getIntValue("redyellowHintTime");// p.YellowHintAfterRedTime;
		AllRedTime = obj.getIntValue("allredtime");// p.AllredTime;
		PersonSlowOnTime = obj.getIntValue("peddalay");// p.PersonSlowOnTime;
		PersonEarlyOffTime = obj.getIntValue("pedearlyend");// p.PersonEarlyOffTime;
		PersonGreenTime = obj.getIntValue("pedgreen");// p.PersonGreenTime;
		PersonGreenFlashTime = obj.getIntValue("pedgreenflash");// p.PersonGreenFlashTime;
		String light = obj.getString("nlight");
		if (light != null) {
			p.NorthLightGroup.setPassageStgatus(1, light.substring(0, 1).equals("1"));
			p.NorthLightGroup.setPassageStgatus(2, light.substring(1, 2).equals("1"));
			p.NorthLightGroup.setPassageStgatus(3, light.substring(2, 3).equals("1"));
			p.NorthLightGroup.setPassageStgatus(4, light.substring(3, 4).equals("1"));
			p.NorthLightGroup.setPassageStgatus(5, light.substring(4, 5).equals("1"));
			p.NorthLightGroup.setPassageStgatus(6, light.substring(5, 6).equals("1"));
			p.NorthLightGroup.setPassageStgatus(7, light.substring(6, 7).equals("1"));
			p.NorthLightGroup.setPassageStgatus(8, light.substring(7, 8).equals("1"));

			p.NorthLightGroup2.setPassageStgatus(1, light.substring(8, 9).equals("1"));
			p.NorthLightGroup2.setPassageStgatus(2, light.substring(9, 10).equals("1"));
			p.NorthLightGroup2.setPassageStgatus(3, light.substring(10, 11).equals("1"));
			p.NorthLightGroup2.setPassageStgatus(4, light.substring(11, 12).equals("1"));
			p.NorthLightGroup2.setPassageStgatus(5, light.substring(12, 13).equals("1"));
			p.NorthLightGroup2.setPassageStgatus(6, light.substring(13, 14).equals("1"));
			p.NorthLightGroup2.setPassageStgatus(7, light.substring(14, 15).equals("1"));
			p.NorthLightGroup2.setPassageStgatus(8, light.substring(15, 16).equals("1"));
		}
		light = obj.getString("elight");
		if (light != null) {
			p.EastLightGroup.setPassageStgatus(1, light.substring(0, 1).equals("1"));
			p.EastLightGroup.setPassageStgatus(2, light.substring(1, 2).equals("1"));
			p.EastLightGroup.setPassageStgatus(3, light.substring(2, 3).equals("1"));
			p.EastLightGroup.setPassageStgatus(4, light.substring(3, 4).equals("1"));
			p.EastLightGroup.setPassageStgatus(5, light.substring(4, 5).equals("1"));
			p.EastLightGroup.setPassageStgatus(6, light.substring(5, 6).equals("1"));
			p.EastLightGroup.setPassageStgatus(7, light.substring(6, 7).equals("1"));
			p.EastLightGroup.setPassageStgatus(8, light.substring(7, 8).equals("1"));

			p.EastLightGroup2.setPassageStgatus(1, light.substring(8, 9).equals("1"));
			p.EastLightGroup2.setPassageStgatus(2, light.substring(9, 10).equals("1"));
			p.EastLightGroup2.setPassageStgatus(3, light.substring(10, 11).equals("1"));
			p.EastLightGroup2.setPassageStgatus(4, light.substring(11, 12).equals("1"));
			p.EastLightGroup2.setPassageStgatus(5, light.substring(12, 13).equals("1"));
			p.EastLightGroup2.setPassageStgatus(6, light.substring(13, 14).equals("1"));
			p.EastLightGroup2.setPassageStgatus(7, light.substring(14, 15).equals("1"));
			p.EastLightGroup2.setPassageStgatus(8, light.substring(15, 16).equals("1"));
		}
		light = obj.getString("slight");
		if (light != null) {
			p.SouthLightGroup.setPassageStgatus(1, light.substring(0, 1).equals("1"));
			p.SouthLightGroup.setPassageStgatus(2, light.substring(1, 2).equals("1"));
			p.SouthLightGroup.setPassageStgatus(3, light.substring(2, 3).equals("1"));
			p.SouthLightGroup.setPassageStgatus(4, light.substring(3, 4).equals("1"));
			p.SouthLightGroup.setPassageStgatus(5, light.substring(4, 5).equals("1"));
			p.SouthLightGroup.setPassageStgatus(6, light.substring(5, 6).equals("1"));
			p.SouthLightGroup.setPassageStgatus(7, light.substring(6, 7).equals("1"));
			p.SouthLightGroup.setPassageStgatus(8, light.substring(7, 8).equals("1"));

			p.SouthLightGroup2.setPassageStgatus(1, light.substring(8, 9).equals("1"));
			p.SouthLightGroup2.setPassageStgatus(2, light.substring(9, 10).equals("1"));
			p.SouthLightGroup2.setPassageStgatus(3, light.substring(10, 11).equals("1"));
			p.SouthLightGroup2.setPassageStgatus(4, light.substring(11, 12).equals("1"));
			p.SouthLightGroup2.setPassageStgatus(5, light.substring(12, 13).equals("1"));
			p.SouthLightGroup2.setPassageStgatus(6, light.substring(13, 14).equals("1"));
			p.SouthLightGroup2.setPassageStgatus(7, light.substring(14, 15).equals("1"));
			p.SouthLightGroup2.setPassageStgatus(8, light.substring(15, 16).equals("1"));
		}
		light = obj.getString("wlight");
		if (light != null) {
			p.WestLightGroup.setPassageStgatus(1, light.substring(0, 1).equals("1"));
			p.WestLightGroup.setPassageStgatus(2, light.substring(1, 2).equals("1"));
			p.WestLightGroup.setPassageStgatus(3, light.substring(2, 3).equals("1"));
			p.WestLightGroup.setPassageStgatus(4, light.substring(3, 4).equals("1"));
			p.WestLightGroup.setPassageStgatus(5, light.substring(4, 5).equals("1"));
			p.WestLightGroup.setPassageStgatus(6, light.substring(5, 6).equals("1"));
			p.WestLightGroup.setPassageStgatus(7, light.substring(6, 7).equals("1"));
			p.WestLightGroup.setPassageStgatus(8, light.substring(7, 8).equals("1"));

			p.WestLightGroup2.setPassageStgatus(1, light.substring(8, 9).equals("1"));
			p.WestLightGroup2.setPassageStgatus(2, light.substring(9, 10).equals("1"));
			p.WestLightGroup2.setPassageStgatus(3, light.substring(10, 11).equals("1"));
			p.WestLightGroup2.setPassageStgatus(4, light.substring(11, 12).equals("1"));
			p.WestLightGroup2.setPassageStgatus(5, light.substring(12, 13).equals("1"));
			p.WestLightGroup2.setPassageStgatus(6, light.substring(13, 14).equals("1"));
			p.WestLightGroup2.setPassageStgatus(7, light.substring(14, 15).equals("1"));
			p.WestLightGroup2.setPassageStgatus(8, light.substring(15, 16).equals("1"));
		}

		PhaseLightColor.North.SetColor(p.NorthLightGroup.getValue(), p.NorthLightGroup2.getValue());
		PhaseLightColor.East.SetColor(p.EastLightGroup.getValue(), p.EastLightGroup2.getValue());
		PhaseLightColor.South.SetColor(p.SouthLightGroup.getValue(), p.SouthLightGroup2.getValue());
		PhaseLightColor.West.SetColor(p.WestLightGroup.getValue(), p.WestLightGroup2.getValue());
	}
}
