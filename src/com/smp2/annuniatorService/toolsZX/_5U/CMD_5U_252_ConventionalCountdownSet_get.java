package com.smp2.annuniatorService.toolsZX._5U;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import com.alibaba.fastjson.JSONObject;

import communicate.ownCommand.OwnConventionalCountdownSetEntry;
import communicate.ownCommand.ownCommandBase;
import communicate.ownCommand.OwnConventionalCountdownSetEntry.CountdownMode;
import communicate.ownCommand.OwnConventionalCountdownSetEntry.coutDown;
import communicate.ownCommand.OwnConventionalCountdownSetEntry.pulseWidth;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_5U_252_ConventionalCountdownSet_get extends RequestCmdOperationObject {
	public CMD_5U_252_ConventionalCountdownSet_get() {
		super("GetConventionalCountdownSet", (byte) ownCommandBase.ownCommandType.InquireSucceedAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.ConventionalCountdownSet.getIndex());
	}

	public OwnConventionalCountdownSetEntry Parse_get(JSONObject param) throws Exception {
		byte[] deviceResultBuffer = new byte[] { 4, OperationObject, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 };
		OwnConventionalCountdownSetEntry ret = new OwnConventionalCountdownSetEntry(deviceResultBuffer);
		ret.setBeSuccessed(false);
		if (param != null && param.getJSONArray("Bytes") != null) {
			byte[] tmp = GetResultData(param.getJSONArray("Bytes"));
			ret = new OwnConventionalCountdownSetEntry(tmp);
			//if (ret.getSucceed()) {
				ret.baudRate = (int) (tmp[2] & 0xFF);
				ret._CountdownMode = CountdownMode.IndexOf((int) (tmp[3] & 0xFF));
				ret.NorthStraightCode = (int) (tmp[4] & 0xFF);
				ret.NorthLeftCode = (int) (tmp[5] & 0xFF);
				ret.NorthPedestrianCode = (int) (tmp[6] & 0xFF);
				ret.NorthPedestrianCodeEx = (int) (tmp[7] & 0xFF);

				ret.EastStraightCode = (int) (tmp[8] & 0xFF);
				ret.EastLeftCode = (int) (tmp[9] & 0xFF);
				ret.EastPedestrianCode = (int) (tmp[10] & 0xFF);
				ret.EastPedestrianCodeEx = (int) (tmp[11] & 0xFF);

				ret.SouthStraightCode = (int) (tmp[12] & 0xFF);
				ret.SouthLeftCode = (int) (tmp[13] & 0xFF);
				ret.SouthPedestrianCode = (int) (tmp[14] & 0xFF);
				ret.SouthPedestrianCodeEx = (int) (tmp[15] & 0xFF);

				ret.WestStraightCode = (int) (tmp[16] & 0xFF);
				ret.WestLeftCode = (int) (tmp[17] & 0xFF);
				ret.WestPedestrianCode = (int) (tmp[18] & 0xFF);
				ret.WestPedestrianCodeEx = (int) (tmp[19] & 0xFF);

				for (int i = 20; i < 307; i += 9) {
					if (i + 9 >= tmp.length)
						break;
					coutDown cd = ret.newcoutDown(); // System.out.println("0");
					cd.countdownSecondRed = (int) (tmp[i + 0] & 0xFF); // System.out.println("1");
					cd.countdownSecondGreen = (int) (tmp[i + 1] & 0xFF); // System.out.println("2");
					cd.countdownSecondYellow = (int) (tmp[i + 2] & 0xFF); // System.out.println("3");

					ret.mycutdown.add(cd); // System.out.println("4");
					pulseWidth pl = ret.newpulseWidth(); // System.out.println("5");
					pl.pulseWidthRed = byteArrayToInt(
							new byte[] { ((byte) (tmp[i + 3] & 0xFF)), ((byte) (tmp[i + 4] & 0xFF)) }); // System.out.println("6");
					pl.pulseWidthGreen = byteArrayToInt(
							new byte[] { ((byte) (tmp[i + 5] & 0xFF)), ((byte) (tmp[i + 6] & 0xFF)) }); // System.out.println("7");
					pl.pulseWidthYellow = byteArrayToInt(
							new byte[] { ((byte) (tmp[i + 7] & 0xFF)), ((byte) (tmp[i + 8] & 0xFF)) });// System.out.println("8");
					ret.myplusWidth.add(pl);

				}
				// System.out.println("19");
				ret.setBeSuccessed(true);
			//}
			return ret;
		}
		return ret;
	}
	
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception {
		if (wsClient == null)
			return null;
//		if (param == null)
//			return null;
		// int sigid = param.getIntValue("SIGID");
		// String type = param.getString("type");
		OwnConventionalCountdownSetEntry rtn = (OwnConventionalCountdownSetEntry) wsClient.getCmdAnswer_5U(this, signalIP, 1,
				CMD5U_SingletonSetting.getTimeoutMs());
		if(rtn==null) return null;
		JSONObject rtnmap = this.entry2JsonObj(rtn);
		return rtnmap;
	}

	public JSONObject entry2JsonObj(OwnConventionalCountdownSetEntry rtn) throws Exception {
		JSONObject rtnmap = new JSONObject();

		if (rtn.getSucceed()) {
			ArrayList<Map<String, Object>> al = new ArrayList<>();
			rtnmap.put("baudRate", rtn.baudRate);
			rtnmap.put("CountdownMode", rtn._CountdownMode.getIndex());
			
			/*rtnmap.put("countdownSecondRed", rtn.countdownSecondRed);
			rtnmap.put("countdownSecondGreen", rtn.countdownSecondGreen);
			rtnmap.put("pulseWidth", rtn.pulseWidth);*/
			
			rtnmap.put("NorthStraightCode", rtn.NorthStraightCode);
			rtnmap.put("NorthLeftCode", rtn.NorthLeftCode);
			rtnmap.put("NorthPedestrianCode", rtn.NorthPedestrianCode);
			rtnmap.put("NorthPedestrianCodeEx", rtn.NorthPedestrianCodeEx);
			
			rtnmap.put("EastStraightCode", rtn.EastStraightCode);
			rtnmap.put("EastLeftCode", rtn.EastLeftCode);
			rtnmap.put("EastPedestrianCode", rtn.EastPedestrianCode);
			rtnmap.put("EastPedestrianCodeEx", rtn.EastPedestrianCodeEx);
			
			rtnmap.put("SouthStraightCode", rtn.SouthStraightCode);
			rtnmap.put("SouthLeftCode", rtn.SouthLeftCode);
			rtnmap.put("SouthPedestrianCode", rtn.SouthPedestrianCode);
			rtnmap.put("SouthPedestrianCodeEx", rtn.SouthPedestrianCodeEx);
			
			rtnmap.put("WestStraightCode", rtn.WestStraightCode);
			rtnmap.put("WestLeftCode", rtn.WestLeftCode);
			rtnmap.put("WestPedestrianCode", rtn.WestPedestrianCode);
			rtnmap.put("WestPedestrianCodeEx", rtn.WestPedestrianCodeEx);
			
			for (int i = 0; i < rtn.mycutdown.size(); i++) {
				Map<String, Object> m = new HashMap<>();
				m.put("countdownSecondRed", rtn.mycutdown.elementAt(i).countdownSecondRed);
				m.put("countdownSecondGreen", rtn.mycutdown.elementAt(i).countdownSecondGreen);
				m.put("countdownSecondYellow", rtn.mycutdown.elementAt(i).countdownSecondYellow);
				m.put("pulseWidthRed", rtn.myplusWidth.elementAt(i).pulseWidthRed);
				m.put("pulseWidthGreen", rtn.myplusWidth.elementAt(i).pulseWidthGreen);
				m.put("pulseWidthYellow", rtn.myplusWidth.elementAt(i).pulseWidthYellow);
				al.add(m);
				
			}
			
			rtnmap.put("rows", al); 
			rtnmap.put("success", "ok");
		} else {
			rtnmap.put("success", "");
		}
		return rtnmap;
	}
}
