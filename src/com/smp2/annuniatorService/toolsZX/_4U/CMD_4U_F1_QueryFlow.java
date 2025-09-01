package com.smp2.annuniatorService.toolsZX._4U;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.annotation.JSONField;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

import communicate.sbCommand.sbCommandBase.sbOperationObject;
import communicate.sbCommand.sbGetFlowEntry;

public class CMD_4U_F1_QueryFlow extends RequestCmdOperationObject {
	public CMD_4U_F1_QueryFlow(String signalIp) {
		super("QueryFlow");
		SignalIp = signalIp;
	}

	@JSONField(serialize = false)
	public String SignalIp = "";

	public sbGetFlowEntry Parse_4U(JSONObject param) throws Exception {
		sbGetFlowEntry ret = new sbGetFlowEntry(sbOperationObject.Known, null);
		if (param != null && param.getJSONArray("Bytes") != null) {
			byte[] tmp = GetResultData_4U(param.getJSONArray("Bytes"));
			ret = new sbGetFlowEntry(sbOperationObject.QueryFlow, tmp);
			if (ret.getSucceed()) {
				if ((tmp[3] & 0xFF) == 0xF1) {
					if (tmp.length < 36) {
						// System.out.println("=========saveDetectionData analysis data enter ");
						int startbyte = 3; // 3
						int EastLeftFlow = ConvertOne((char) tmp[startbyte + 1]);
						ret.setFlowForEastLeft(EastLeftFlow);
						int EastGoFlow = ConvertOne((char) tmp[startbyte + 2]);
						ret.setFlowForEastGo(EastGoFlow);
						int EastRightFlow = ConvertOne((char) tmp[startbyte + 3]);
						ret.setFlowForEastRight(EastRightFlow);

						int WestLeftFlow = ConvertOne((char) tmp[startbyte + 4]);
						ret.setFlowForWestLeft(WestLeftFlow);
						int WestGoFlow = ConvertOne((char) tmp[startbyte + 5]);
						ret.setFlowForWestGo(WestGoFlow);
						int WestRightFlow = ConvertOne((char) tmp[startbyte + 6]);
						ret.setFlowForWestRight(WestRightFlow);

						int SouthLeftFlow = ConvertOne((char) tmp[startbyte + 7]);
						ret.setFlowForSouthLeft(SouthLeftFlow);
						int SouthGoFlow = ConvertOne((char) tmp[startbyte + 8]);
						ret.setFlowForSouthGo(SouthGoFlow);
						int SouthRightFlow = ConvertOne((char) tmp[startbyte + 9]);
						ret.setFlowForSouthRight(SouthRightFlow);

						int NorthLeftFlow = ConvertOne((char) tmp[startbyte + 10]);
						ret.setFlowForNorthLeft(NorthLeftFlow);
						int NorthGoFlow = ConvertOne((char) tmp[startbyte + 11]);
						ret.setFlowForNorthGo(NorthGoFlow);
						int NorthRightFlow = ConvertOne((char) tmp[startbyte + 12]);
						ret.setFlowForNorthRight(NorthRightFlow);// System.out.println("=========saveDetectionData
																	// analysis data enter 12");

						int year = 2000
								+ (getFourByte(tmp[startbyte + 13], 1) * 10 + getFourByte(tmp[startbyte + 13], 0));
						int month = getFourByte(tmp[startbyte + 14], 1) * 10 + getFourByte(tmp[startbyte + 14], 0);
						int day = getFourByte(tmp[startbyte + 15], 1) * 10 + getFourByte(tmp[startbyte + 15], 0);
						int hour = getFourByte(tmp[startbyte + 16], 1) * 10 + getFourByte(tmp[startbyte + 16], 0);
						int minute = getFourByte(tmp[startbyte + 17], 1) * 10 + getFourByte(tmp[startbyte + 17], 0);
						int second = getFourByte(tmp[startbyte + 18], 1) * 10 + getFourByte(tmp[startbyte + 18], 0);
						ret.setTimeForLastUpdating(year, month, day, hour, minute, second);
					} // 原始的F1格式
					else {
						if (tmp.length < 45) {
							return null;
						}
						// System.out.println("=========saveDetectionData analysis data enter ");
						int startbyte = 3; // 3
						int EastLeftFlow = ConvertOne((char) tmp[startbyte + 1]) * 100
								+ ConvertOne((char) tmp[startbyte + 2]) * 10 + ConvertOne((char) tmp[startbyte + 3]);
						ret.setFlowForEastLeft(EastLeftFlow);
						int EastGoFlow = ConvertOne((char) tmp[startbyte + 4]) * 100
								+ ConvertOne((char) tmp[startbyte + 5]) * 10 + ConvertOne((char) tmp[startbyte + 6]);
						ret.setFlowForEastGo(EastGoFlow);
						int EastRightFlow = ConvertOne((char) tmp[startbyte + 7]) * 100
								+ ConvertOne((char) tmp[startbyte + 8]) * 10
								+ ConvertOne((char) tmp[startbyte + 9]) * 1;
						ret.setFlowForEastRight(EastRightFlow);

						int WestLeftFlow = ConvertOne((char) tmp[startbyte + 10]) * 100
								+ ConvertOne((char) tmp[startbyte + 11]) * 10
								+ ConvertOne((char) tmp[startbyte + 12]) * 1;
						ret.setFlowForWestLeft(WestLeftFlow);
						int WestGoFlow = ConvertOne((char) tmp[startbyte + 13]) * 100
								+ ConvertOne((char) tmp[startbyte + 14]) * 10
								+ ConvertOne((char) tmp[startbyte + 15]) * 1;
						ret.setFlowForWestGo(WestGoFlow);
						int WestRightFlow = ConvertOne((char) tmp[startbyte + 16]) * 100
								+ ConvertOne((char) tmp[startbyte + 17]) * 10
								+ ConvertOne((char) tmp[startbyte + 18]) * 1;
						ret.setFlowForWestRight(WestRightFlow);

						int SouthLeftFlow = ConvertOne((char) tmp[startbyte + 19]) * 100
								+ ConvertOne((char) tmp[startbyte + 20]) * 10
								+ ConvertOne((char) tmp[startbyte + 21]) * 1;
						ret.setFlowForSouthLeft(SouthLeftFlow);
						int SouthGoFlow = ConvertOne((char) tmp[startbyte + 22]) * 100
								+ ConvertOne((char) tmp[startbyte + 23]) * 10
								+ ConvertOne((char) tmp[startbyte + 24]) * 1;
						ret.setFlowForSouthGo(SouthGoFlow);
						int SouthRightFlow = ConvertOne((char) tmp[startbyte + 25]) * 100
								+ ConvertOne((char) tmp[startbyte + 26]) * 10
								+ ConvertOne((char) tmp[startbyte + 27]) * 1;
						ret.setFlowForSouthRight(SouthRightFlow);

						int NorthLeftFlow = ConvertOne((char) tmp[startbyte + 28]) * 100
								+ ConvertOne((char) tmp[startbyte + 29]) * 10
								+ ConvertOne((char) tmp[startbyte + 30]) * 1;
						ret.setFlowForNorthLeft(NorthLeftFlow);
						int NorthGoFlow = ConvertOne((char) tmp[startbyte + 31]) * 100
								+ ConvertOne((char) tmp[startbyte + 32]) * 10
								+ ConvertOne((char) tmp[startbyte + 33]) * 1;
						ret.setFlowForNorthGo(NorthGoFlow);
						int NorthRightFlow = ConvertOne((char) tmp[startbyte + 34]) * 100
								+ ConvertOne((char) tmp[startbyte + 35]) * 10
								+ ConvertOne((char) tmp[startbyte + 36]) * 1;
						ret.setFlowForNorthRight(NorthRightFlow);// System.out.println("=========saveDetectionData
																	// analysis data enter 12");

						int year = 2000
								+ (getFourByte(tmp[startbyte + 37], 1) * 10 + getFourByte(tmp[startbyte + 37], 0));
						int month = getFourByte(tmp[startbyte + 38], 1) * 10 + getFourByte(tmp[startbyte + 38], 0);
						int day = getFourByte(tmp[startbyte + 39], 1) * 10 + getFourByte(tmp[startbyte + 39], 0);
						int hour = getFourByte(tmp[startbyte + 40], 1) * 10 + getFourByte(tmp[startbyte + 40], 0);
						int minute = getFourByte(tmp[startbyte + 41], 1) * 10 + getFourByte(tmp[startbyte + 41], 0);
						int second = getFourByte(tmp[startbyte + 42], 1) * 10 + getFourByte(tmp[startbyte + 42], 0);
						ret.setTimeForLastUpdating(year, month, day, hour, minute, second);
					}
					ret.saveDetectionData(SignalIp);
				}
			}
			return ret;
		}

		return ret;
	}
	public CMD_4U_F1_QueryFlow() {
		super("QueryFlow");
	}
	
	public JSONObject entry2JsonObj(sbGetFlowEntry entry) throws Exception {
		JSONObject rtnmap = new JSONObject();
        if(entry.getSucceed()){
            rtnmap.put("success", "ok");
            rtnmap.put("eastleft", entry.getFlowForEastLeft());
            rtnmap.put("eastgo", entry.getFlowForEastGo());
            rtnmap.put("eastright", entry.getFlowForEastRight());
            rtnmap.put("westleft", entry.getFlowForWestLeft());
            rtnmap.put("westgo", entry.getFlowForWestGo());
            rtnmap.put("westright", entry.getFlowForWestRight());
            rtnmap.put("southleft", entry.getFlowForSouthLeft());
            rtnmap.put("southgo", entry.getFlowForSouthGo());
            rtnmap.put("southright", entry.getFlowForSouthRight());
            rtnmap.put("northleft", entry.getFlowForNorthLeft());
            rtnmap.put("northgo", entry.getFlowForNorthGo());
            rtnmap.put("northright", entry.getFlowForNorthRight());
            rtnmap.put("lastupdatingtime", entry.getTimeForLastUpdating());
	    } else {
	            rtnmap.put("success", "");
	    }
		return rtnmap;
	}

	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		//if(param==null) return null;
		SignalIp = signalIP;
		sbGetFlowEntry rtn = (sbGetFlowEntry)wsClient.getCmdAnswer_4U(this, signalIP, 0, CMD4U_SingletonSetting.getTimeoutMs());
		if(rtn==null) return null;
		JSONObject rtnmap = this.entry2JsonObj(rtn);
		return rtnmap;
	}
}
