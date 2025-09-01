package com.smp2.annuniatorService.toolsZX._5U;

import java.util.Iterator;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

import communicate.ownCommand.ownCommandAnswerBase;
import communicate.ownCommand.ownCommandBase;
import communicate.ownCommand.ownOutputConfigurationEntry;
import communicate.ownCommand.ownOutputConfigurationSetAnswer;

public class CMD_5U_004_OutputConfiguration_set extends RequestCmdOperationObject {
	public CMD_5U_004_OutputConfiguration_set(ownOutputConfigurationEntry entry) {
		super("SetOutputConfiguration", (byte) ownCommandBase.ownCommandType.SetUpAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.OutputConfiguration.getIndex());

		OutputConfiguration.North.Lane1 = entry.NorthPassage1.toString();
		OutputConfiguration.North.Lane2 = entry.NorthPassage2.toString();
		OutputConfiguration.North.Lane3 = entry.NorthPassage3.toString();
		OutputConfiguration.North.Lane4 = entry.NorthPassage4.toString();
		OutputConfiguration.North.Lane5 = entry.NorthPassage5.toString();
		OutputConfiguration.North.Lane6 = entry.NorthPassage6.toString();
		OutputConfiguration.North.Lane7 = entry.NorthPassage7.toString();
		OutputConfiguration.North.Lane8 = entry.NorthPassage8.toString();

		OutputConfiguration.East.Lane1 = entry.EastPassage1.toString();
		OutputConfiguration.East.Lane2 = entry.EastPassage2.toString();
		OutputConfiguration.East.Lane3 = entry.EastPassage3.toString();
		OutputConfiguration.East.Lane4 = entry.EastPassage4.toString();
		OutputConfiguration.East.Lane5 = entry.EastPassage5.toString();
		OutputConfiguration.East.Lane6 = entry.EastPassage6.toString();
		OutputConfiguration.East.Lane7 = entry.EastPassage7.toString();
		OutputConfiguration.East.Lane8 = entry.EastPassage8.toString();

		OutputConfiguration.South.Lane1 = entry.SouthPassage1.toString();
		OutputConfiguration.South.Lane2 = entry.SouthPassage2.toString();
		OutputConfiguration.South.Lane3 = entry.SouthPassage3.toString();
		OutputConfiguration.South.Lane4 = entry.SouthPassage4.toString();
		OutputConfiguration.South.Lane5 = entry.SouthPassage5.toString();
		OutputConfiguration.South.Lane6 = entry.SouthPassage6.toString();
		OutputConfiguration.South.Lane7 = entry.SouthPassage7.toString();
		OutputConfiguration.South.Lane8 = entry.SouthPassage8.toString();

		OutputConfiguration.West.Lane1 = entry.WestPassage1.toString();
		OutputConfiguration.West.Lane2 = entry.WestPassage2.toString();
		OutputConfiguration.West.Lane3 = entry.WestPassage3.toString();
		OutputConfiguration.West.Lane4 = entry.WestPassage4.toString();
		OutputConfiguration.West.Lane5 = entry.WestPassage5.toString();
		OutputConfiguration.West.Lane6 = entry.WestPassage6.toString();
		OutputConfiguration.West.Lane7 = entry.WestPassage7.toString();
		OutputConfiguration.West.Lane8 = entry.WestPassage8.toString();
	}
	public CMD_5U_004_OutputConfiguration_set() {
		super("SetOutputConfiguration", (byte) ownCommandBase.ownCommandType.SetUpAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.OutputConfiguration.getIndex());
	}
	public OutputConfiguration_5U OutputConfiguration = new OutputConfiguration_5U();

	public ownOutputConfigurationEntry jsonObj2Entry(JSONObject param) throws Exception {
		int sigid = param.getIntValue("SIGID");
		ownOutputConfigurationEntry entry = new ownOutputConfigurationEntry(new byte[] { 4 });
		JSONArray array = param.getJSONArray("signallithts");

		entry.EastPassage1 = ownOutputConfigurationEntry.ownDirectionMode.None;
		entry.EastPassage2 = ownOutputConfigurationEntry.ownDirectionMode.None;
		entry.EastPassage3 = ownOutputConfigurationEntry.ownDirectionMode.None;
		entry.EastPassage4 = ownOutputConfigurationEntry.ownDirectionMode.None;
		entry.EastPassage5 = ownOutputConfigurationEntry.ownDirectionMode.None;
		entry.EastPassage6 = ownOutputConfigurationEntry.ownDirectionMode.None;
		entry.EastPassage7 = ownOutputConfigurationEntry.ownDirectionMode.None;
		entry.EastPassage8 = ownOutputConfigurationEntry.ownDirectionMode.None;

		entry.NorthPassage1 = ownOutputConfigurationEntry.ownDirectionMode.None;
		entry.NorthPassage2 = ownOutputConfigurationEntry.ownDirectionMode.None;
		entry.NorthPassage3 = ownOutputConfigurationEntry.ownDirectionMode.None;
		entry.NorthPassage4 = ownOutputConfigurationEntry.ownDirectionMode.None;
		entry.NorthPassage5 = ownOutputConfigurationEntry.ownDirectionMode.None;
		entry.NorthPassage6 = ownOutputConfigurationEntry.ownDirectionMode.None;
		entry.NorthPassage7 = ownOutputConfigurationEntry.ownDirectionMode.None;
		entry.NorthPassage8 = ownOutputConfigurationEntry.ownDirectionMode.None;

		entry.SouthPassage1 = ownOutputConfigurationEntry.ownDirectionMode.None;
		entry.SouthPassage2 = ownOutputConfigurationEntry.ownDirectionMode.None;
		entry.SouthPassage3 = ownOutputConfigurationEntry.ownDirectionMode.None;
		entry.SouthPassage4 = ownOutputConfigurationEntry.ownDirectionMode.None;
		entry.SouthPassage5 = ownOutputConfigurationEntry.ownDirectionMode.None;
		entry.SouthPassage6 = ownOutputConfigurationEntry.ownDirectionMode.None;
		entry.SouthPassage7 = ownOutputConfigurationEntry.ownDirectionMode.None;
		entry.SouthPassage8 = ownOutputConfigurationEntry.ownDirectionMode.None;

		entry.WestPassage1 = ownOutputConfigurationEntry.ownDirectionMode.None;
		entry.WestPassage2 = ownOutputConfigurationEntry.ownDirectionMode.None;
		entry.WestPassage3 = ownOutputConfigurationEntry.ownDirectionMode.None;
		entry.WestPassage4 = ownOutputConfigurationEntry.ownDirectionMode.None;
		entry.WestPassage5 = ownOutputConfigurationEntry.ownDirectionMode.None;
		entry.WestPassage6 = ownOutputConfigurationEntry.ownDirectionMode.None;
		entry.WestPassage7 = ownOutputConfigurationEntry.ownDirectionMode.None;
		entry.WestPassage8 = ownOutputConfigurationEntry.ownDirectionMode.None;

		int iNorth = 1, iEast = 1, iSouth = 1, iWest = 1;
		for (Iterator iter = array.iterator(); iter.hasNext();) {
			JSONObject jsonObject = (JSONObject) iter.next();

			if (jsonObject.getString("direction").equals("1"))// (jsonObject.getString("lights").equals("1")) &&
			{
				iNorth = Integer.parseInt(jsonObject.getString("code"));
				if (jsonObject.getString("available").equals("1")) {
					if (iNorth == 1)
						entry.NorthPassage1 = ownOutputConfigurationEntry.ownDirectionMode
								.IndexOf(jsonObject.getIntValue("lights"));
					if (iNorth == 2)
						entry.NorthPassage2 = ownOutputConfigurationEntry.ownDirectionMode
								.IndexOf(jsonObject.getIntValue("lights"));
					if (iNorth == 3)
						entry.NorthPassage3 = ownOutputConfigurationEntry.ownDirectionMode
								.IndexOf(jsonObject.getIntValue("lights"));
					if (iNorth == 4)
						entry.NorthPassage4 = ownOutputConfigurationEntry.ownDirectionMode
								.IndexOf(jsonObject.getIntValue("lights"));
					if (iNorth == 5)
						entry.NorthPassage5 = ownOutputConfigurationEntry.ownDirectionMode
								.IndexOf(jsonObject.getIntValue("lights"));
					if (iNorth == 6)
						entry.NorthPassage6 = ownOutputConfigurationEntry.ownDirectionMode
								.IndexOf(jsonObject.getIntValue("lights"));
					if (iNorth == 7)
						entry.NorthPassage7 = ownOutputConfigurationEntry.ownDirectionMode
								.IndexOf(jsonObject.getIntValue("lights"));
					if (iNorth == 8)
						entry.NorthPassage8 = ownOutputConfigurationEntry.ownDirectionMode
								.IndexOf(jsonObject.getIntValue("lights"));
				}
			}
			if (jsonObject.getString("direction").equals("4")) {
				iEast = Integer.parseInt(jsonObject.getString("code"));
				if (jsonObject.getString("available").equals("1")) {
					if (iEast == 9)
						entry.EastPassage1 = ownOutputConfigurationEntry.ownDirectionMode
								.IndexOf(jsonObject.getIntValue("lights"));
					if (iEast == 10)
						entry.EastPassage2 = ownOutputConfigurationEntry.ownDirectionMode
								.IndexOf(jsonObject.getIntValue("lights"));
					if (iEast == 11)
						entry.EastPassage3 = ownOutputConfigurationEntry.ownDirectionMode
								.IndexOf(jsonObject.getIntValue("lights"));
					if (iEast == 12)
						entry.EastPassage4 = ownOutputConfigurationEntry.ownDirectionMode
								.IndexOf(jsonObject.getIntValue("lights"));
					if (iEast == 13)
						entry.EastPassage5 = ownOutputConfigurationEntry.ownDirectionMode
								.IndexOf(jsonObject.getIntValue("lights"));
					if (iEast == 14)
						entry.EastPassage6 = ownOutputConfigurationEntry.ownDirectionMode
								.IndexOf(jsonObject.getIntValue("lights"));
					if (iEast == 15)
						entry.EastPassage7 = ownOutputConfigurationEntry.ownDirectionMode
								.IndexOf(jsonObject.getIntValue("lights"));
					if (iEast == 16)
						entry.EastPassage8 = ownOutputConfigurationEntry.ownDirectionMode
								.IndexOf(jsonObject.getIntValue("lights"));
				}
				// iEast++;
			}
			if (jsonObject.getString("direction").equals("7")) {
				iSouth = Integer.parseInt(jsonObject.getString("code"));
				if (jsonObject.getString("available").equals("1")) {
					if (iSouth == 17)
						entry.SouthPassage1 = ownOutputConfigurationEntry.ownDirectionMode
								.IndexOf(jsonObject.getIntValue("lights"));
					if (iSouth == 18)
						entry.SouthPassage2 = ownOutputConfigurationEntry.ownDirectionMode
								.IndexOf(jsonObject.getIntValue("lights"));
					if (iSouth == 19)
						entry.SouthPassage3 = ownOutputConfigurationEntry.ownDirectionMode
								.IndexOf(jsonObject.getIntValue("lights"));
					if (iSouth == 20)
						entry.SouthPassage4 = ownOutputConfigurationEntry.ownDirectionMode
								.IndexOf(jsonObject.getIntValue("lights"));
					if (iSouth == 21)
						entry.SouthPassage5 = ownOutputConfigurationEntry.ownDirectionMode
								.IndexOf(jsonObject.getIntValue("lights"));
					if (iSouth == 22)
						entry.SouthPassage6 = ownOutputConfigurationEntry.ownDirectionMode
								.IndexOf(jsonObject.getIntValue("lights"));
					if (iSouth == 23)
						entry.SouthPassage7 = ownOutputConfigurationEntry.ownDirectionMode
								.IndexOf(jsonObject.getIntValue("lights"));
					if (iSouth == 24)
						entry.SouthPassage8 = ownOutputConfigurationEntry.ownDirectionMode
								.IndexOf(jsonObject.getIntValue("lights"));
				}
				// iSouth++;
			}
			if (jsonObject.getString("direction").equals("A"))// (jsonObject.getString("lights").equals("1")) &&
			{
				iWest = Integer.parseInt(jsonObject.getString("code"));
				if (jsonObject.getString("available").equals("1")) {
					if (iWest == 25)
						entry.WestPassage1 = ownOutputConfigurationEntry.ownDirectionMode
								.IndexOf(jsonObject.getIntValue("lights"));
					if (iWest == 26)
						entry.WestPassage2 = ownOutputConfigurationEntry.ownDirectionMode
								.IndexOf(jsonObject.getIntValue("lights"));
					if (iWest == 27)
						entry.WestPassage3 = ownOutputConfigurationEntry.ownDirectionMode
								.IndexOf(jsonObject.getIntValue("lights"));
					if (iWest == 28)
						entry.WestPassage4 = ownOutputConfigurationEntry.ownDirectionMode
								.IndexOf(jsonObject.getIntValue("lights"));
					if (iWest == 29)
						entry.WestPassage5 = ownOutputConfigurationEntry.ownDirectionMode
								.IndexOf(jsonObject.getIntValue("lights"));
					if (iWest == 30)
						entry.WestPassage6 = ownOutputConfigurationEntry.ownDirectionMode
								.IndexOf(jsonObject.getIntValue("lights"));
					if (iWest == 31)
						entry.WestPassage7 = ownOutputConfigurationEntry.ownDirectionMode
								.IndexOf(jsonObject.getIntValue("lights"));
					if (iWest == 32)
						entry.WestPassage8 = ownOutputConfigurationEntry.ownDirectionMode
								.IndexOf(jsonObject.getIntValue("lights"));
				}
				// iWest++;
			}
		}
		return entry;
	}
	protected void entry2params(ownOutputConfigurationEntry entry) {
		OutputConfiguration.North.Lane1 = entry.NorthPassage1.toString();
		OutputConfiguration.North.Lane2 = entry.NorthPassage2.toString();
		OutputConfiguration.North.Lane3 = entry.NorthPassage3.toString();
		OutputConfiguration.North.Lane4 = entry.NorthPassage4.toString();
		OutputConfiguration.North.Lane5 = entry.NorthPassage5.toString();
		OutputConfiguration.North.Lane6 = entry.NorthPassage6.toString();
		OutputConfiguration.North.Lane7 = entry.NorthPassage7.toString();
		OutputConfiguration.North.Lane8 = entry.NorthPassage8.toString();

		OutputConfiguration.East.Lane1 = entry.EastPassage1.toString();
		OutputConfiguration.East.Lane2 = entry.EastPassage2.toString();
		OutputConfiguration.East.Lane3 = entry.EastPassage3.toString();
		OutputConfiguration.East.Lane4 = entry.EastPassage4.toString();
		OutputConfiguration.East.Lane5 = entry.EastPassage5.toString();
		OutputConfiguration.East.Lane6 = entry.EastPassage6.toString();
		OutputConfiguration.East.Lane7 = entry.EastPassage7.toString();
		OutputConfiguration.East.Lane8 = entry.EastPassage8.toString();

		OutputConfiguration.South.Lane1 = entry.SouthPassage1.toString();
		OutputConfiguration.South.Lane2 = entry.SouthPassage2.toString();
		OutputConfiguration.South.Lane3 = entry.SouthPassage3.toString();
		OutputConfiguration.South.Lane4 = entry.SouthPassage4.toString();
		OutputConfiguration.South.Lane5 = entry.SouthPassage5.toString();
		OutputConfiguration.South.Lane6 = entry.SouthPassage6.toString();
		OutputConfiguration.South.Lane7 = entry.SouthPassage7.toString();
		OutputConfiguration.South.Lane8 = entry.SouthPassage8.toString();

		OutputConfiguration.West.Lane1 = entry.WestPassage1.toString();
		OutputConfiguration.West.Lane2 = entry.WestPassage2.toString();
		OutputConfiguration.West.Lane3 = entry.WestPassage3.toString();
		OutputConfiguration.West.Lane4 = entry.WestPassage4.toString();
		OutputConfiguration.West.Lane5 = entry.WestPassage5.toString();
		OutputConfiguration.West.Lane6 = entry.WestPassage6.toString();
		OutputConfiguration.West.Lane7 = entry.WestPassage7.toString();
		OutputConfiguration.West.Lane8 = entry.WestPassage8.toString();
	}
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		if(param==null) return null;
		ownOutputConfigurationEntry entry = jsonObj2Entry(param);
		entry2params(entry);
		JSONObject rtnmap = wsClient.setCmdAnswer1_5U(this, signalIP, 1, CMD5U_SingletonSetting.getTimeoutMs());
		return rtnmap;
	}
	public ownOutputConfigurationSetAnswer Parse_set(JSONObject param) throws Exception {
		int len = param.getJSONArray("Bytes").size();
		byte[] deviceResultBuffer = new byte[len];
		for (int i = 0; i < len; i++)
			deviceResultBuffer[i] = param.getJSONArray("Bytes").getByte(i);
		return new ownOutputConfigurationSetAnswer(deviceResultBuffer);
	}
	public JSONObject Parse_set1(JSONObject params) throws Exception{
		ownOutputConfigurationSetAnswer ret = Parse_set(params);
		JSONObject retobj=new JSONObject();
		if(ret==null) return retobj;
		if(ret.getSucceed()) {
			retobj.put("success", "ok");
		}else {
			retobj.put("success", "");
		}
		return retobj;
	}
	public class OutputConfiguration_5U {
		public OutputConfiguration_5U() {
			North = new OutputLane_5U();
			East = new OutputLane_5U();
			South = new OutputLane_5U();
			West = new OutputLane_5U();
		}

		public OutputLane_5U North;
		public OutputLane_5U East;
		public OutputLane_5U South;
		public OutputLane_5U West;
	}

	public class OutputLane_5U {
		public OutputLane_5U() {// "None", "Straight", "TurnLeft", "TurnRight", "Sidewalk", "NonMotorized",
								// "TurnRound", "Extend1", "Extend2"
			Lane1 = "Straight";
			Lane2 = "TurnLeft";
			Lane3 = "TurnRight";
			Lane4 = "Sidewalk";
			Lane5 = "NonMotorized";
			Lane6 = "TurnRound";
			Lane7 = "Extend1";
			Lane8 = "Extend2";
		}

		public String Lane1;
		public String Lane2;
		public String Lane3;
		public String Lane4;
		public String Lane5;
		public String Lane6;
		public String Lane7;
		public String Lane8;
	}
}
