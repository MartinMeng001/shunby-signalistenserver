package com.smp2.annuniatorService.toolsZX._5U;

import com.alibaba.fastjson.JSONObject;

import communicate.ownCommand.ownCommandBase;
import communicate.ownCommand.ownPedestrianLightsEntry;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_5U_026_PedestrianLights_get extends RequestCmdOperationObject {
	public CMD_5U_026_PedestrianLights_get() {
		super("GetPedestrianLights", (byte) ownCommandBase.ownCommandType.InquireSucceedAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.PedestrianLights.getIndex());
	}

	public ownPedestrianLightsEntry Parse_get(JSONObject param) throws Exception {
		byte[] deviceResultBuffer = new byte[] { 4, OperationObject, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 };
		ownPedestrianLightsEntry ret = new ownPedestrianLightsEntry(deviceResultBuffer);
		if (param != null && param.getJSONArray("Bytes") != null) {
			byte[] tmp = GetResultData(param.getJSONArray("Bytes"));
			ret = new ownPedestrianLightsEntry(tmp);
			if (ret.getSucceed()) {
				ret.DetecteChanel1 = ownPedestrianLightsEntry.DetectePedestrianDirection.IndexOf(tmp[2] & 0xFF);
				ret.DetecteChanel2 = ownPedestrianLightsEntry.DetectePedestrianDirection.IndexOf(tmp[3] & 0xFF);
				ret.DetecteChanel3 = ownPedestrianLightsEntry.DetectePedestrianDirection.IndexOf(tmp[4] & 0xFF);
				ret.DetecteChanel4 = ownPedestrianLightsEntry.DetectePedestrianDirection.IndexOf(tmp[5] & 0xFF);
			}

			return ret;
		}
		return ret;
	}
	
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		ownPedestrianLightsEntry rtn = (ownPedestrianLightsEntry)wsClient.getCmdAnswer_5U(this, signalIP, 1, CMD5U_SingletonSetting.getTimeoutMs());
		if(rtn==null) return null;
		JSONObject rtnmap = this.entry2JsonObj(rtn);
		return rtnmap;
	}
	public JSONObject entry2JsonObj(ownPedestrianLightsEntry rtn) throws Exception{
		JSONObject rtnmap = new JSONObject();
		
		if (rtn.getSucceed()) {
			rtnmap.put("detectChannel1", rtn.DetecteChanel1.toString());
			rtnmap.put("detectChannel2", rtn.DetecteChanel2.toString());
			rtnmap.put("detectChannel3", rtn.DetecteChanel3.toString());
			rtnmap.put("detectChannel4", rtn.DetecteChanel4.toString());
			rtnmap.put("success", "ok");
		}else {
			rtnmap.put("success", "");
		}
		return rtnmap;
	}
}
