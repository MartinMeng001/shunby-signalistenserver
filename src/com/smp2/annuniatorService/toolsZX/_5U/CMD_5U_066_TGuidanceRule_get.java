package com.smp2.annuniatorService.toolsZX._5U;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;

import communicate.ownCommand.ownCommandBase;
import communicate.ownCommand.ownTGuidanceRuleEntry;

import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_5U_066_TGuidanceRule_get extends RequestCmdOperationObject {
	public CMD_5U_066_TGuidanceRule_get(int tgno) {
		super("GetTGuidanceRule", (byte) ownCommandBase.ownCommandType.InquireSucceedAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.TGuidanceRule.getIndex());
		TGRuleNo = tgno;
	}
	public CMD_5U_066_TGuidanceRule_get() {
		super("GetTGuidanceRule", (byte) ownCommandBase.ownCommandType.InquireSucceedAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.TGuidanceRule.getIndex());
	}

	public int TGRuleNo;

	public ownTGuidanceRuleEntry Parse_get(JSONObject param) throws Exception {
		byte[] deviceResultBuffer = new byte[] { 4, OperationObject, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 };
		ownTGuidanceRuleEntry ret = new ownTGuidanceRuleEntry(deviceResultBuffer);
		if (param != null && param.getJSONArray("Bytes") != null) {
			byte[] tmp = GetResultData(param.getJSONArray("Bytes"));
			ret = new ownTGuidanceRuleEntry(tmp);
			if (ret.getSucceed()) {
				ret.tgRuleNo = ((int) tmp[2] & 0xFF);
				ret.tgInfoNo = ((int) tmp[3] & 0xFF);
				ret.tgTemplateNo = ((int) tmp[4] & 0xFF);
				ret.flowGreater = byteArrayToInt(new byte[] { (byte) (tmp[5] & 0xFF), (byte) (tmp[6] & 0xFF) });

				if (ret.flowGreater == 65535) {
					ret.nchancel = ((int) tmp[7] & 0xFF);
					ret.echancel = ((int) tmp[8] & 0xFF);
					ret.schancel = ((int) tmp[9] & 0xFF);
					ret.wchancel = ((int) tmp[10] & 0xFF);
					ret.direction = ((int) tmp[11] & 0xFF);
					ret.tgScreenNo = ((int) tmp[12] & 0xFF);
				} else {
					ret.flowLessthan = byteArrayToInt(new byte[] { (byte) (tmp[7] & 0xFF), (byte) (tmp[8] & 0xFF) });
					ret.occupancyGreater = ((int) tmp[9] & 0xFF);
					ret.occupancyLessthan = ((int) tmp[10] & 0xFF);
					ret.direction = ((int) tmp[11] & 0xFF);
					ret.tgScreenNo = ((int) tmp[12] & 0xFF);
				}
			}
			return ret;
		}
		return ret;
	}
	
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception {
		if (wsClient == null)
			return null;
		if (param == null)
			return null;
		JSONObject rtnmap = readAll(param, signalIP, wsClient);
		//int sigid = param.getIntValue("SIGID");
//		TGRuleNo = param.getIntValue("tgno");
//		String type = param.getString("type");
//		ownTGuidanceRuleEntry rtn = (ownTGuidanceRuleEntry) wsClient.getCmdAnswer_5U(this,
//				signalIP, 1, 5000);
//		JSONObject rtnmap = this.entry2JsonObj(rtn, type);
		return rtnmap;
	}

	protected JSONObject readAll(JSONObject param, String signalIP, WebSocketClientStart wsClient)throws Exception {
		if (wsClient == null) return null;
		if (param == null) return null;
		String type = param.getString("type");
		int tgno = param.getIntValue("tgno");
		CMD_5U_001_SignalBaseInformation_get faultCountrtn = new CMD_5U_001_SignalBaseInformation_get();
		JSONObject faultjson = faultCountrtn.setData(null, signalIP, wsClient);
		JSONObject rtnmap_total = new JSONObject();
		if("ok".equals(faultjson.getString("success"))) {
			int count = faultjson.getIntValue("configuredTGRulesCount");
			JSONArray array = new JSONArray();
			for(int i=0;i<count;i++) {
				if(tgno == 0) {
					TGRuleNo = i+1;
					ownTGuidanceRuleEntry rtn = (ownTGuidanceRuleEntry) wsClient.getCmdAnswer_5U(this,signalIP, 1, CMD5U_SingletonSetting.getTimeoutMs());
					if(rtn==null) return null;
					JSONObject rtnmap = this.entry2JsonObj(rtn, type);
					array.add(rtnmap);
				}else if(tgno==(i+1)) {
					TGRuleNo = i+1;
					ownTGuidanceRuleEntry rtn = (ownTGuidanceRuleEntry) wsClient.getCmdAnswer_5U(this,signalIP, 1, 5000);
					if(rtn==null) return null;
					JSONObject rtnmap = this.entry2JsonObj(rtn, type);
					array.add(rtnmap);
				}
			}
			rtnmap_total.put("success", "ok");
			if(tgno==0)rtnmap_total.put("total", count);			
			rtnmap_total.put("rows", array);
		}else {
			rtnmap_total.put("success", "");
		}
		return rtnmap_total;
	}
	
	public JSONObject entry2JsonObj(ownTGuidanceRuleEntry rtn, String type) throws Exception {
		JSONObject rtnmap = new JSONObject();

		if (rtn.getSucceed()) {
			rtnmap.put("tgRuleNo", TGRuleNo);
			rtnmap.put("tgInfoNo", rtn.tgInfoNo);
			rtnmap.put("tgTemplateNo", rtn.tgTemplateNo);
			
			if(rtn.flowGreater==65535)
			{
				rtnmap.put("type", "phase");
				rtnmap.put("nchanel",getFormatWith8(Integer.toBinaryString(rtn.nchancel)));
				rtnmap.put("echanel", getFormatWith8(Integer.toBinaryString(rtn.echancel)));
				rtnmap.put("schanel",getFormatWith8(Integer.toBinaryString(rtn.schancel)));
				rtnmap.put("wchanel", getFormatWith8(Integer.toBinaryString(rtn.wchancel)));
				rtnmap.put("tgScreenNo", rtn.tgScreenNo);
			}else {
				rtnmap.put("type", "flow");
				rtnmap.put("flowGreater", rtn.flowGreater);
				rtnmap.put("flowLessthan", rtn.flowLessthan);
				rtnmap.put("occupancyGreater", rtn.occupancyGreater);
				rtnmap.put("occupancyLessthan", rtn.occupancyLessthan);
				rtnmap.put("direction", rtn.direction);
				rtnmap.put("tgScreenNo", rtn.tgScreenNo);
			}
//			if(type.equals("phase"))
//			{
//				rtnmap.put("type", "phase");
//				if(rtn.flowGreater==65535)
//				{
//					rtnmap.put("nchanel",getFormatWith8(Integer.toBinaryString(rtn.nchancel)));
//					rtnmap.put("echanel", getFormatWith8(Integer.toBinaryString(rtn.echancel)));
//					rtnmap.put("schanel",getFormatWith8(Integer.toBinaryString(rtn.schancel)));
//					rtnmap.put("wchanel", getFormatWith8(Integer.toBinaryString(rtn.wchancel)));
//					rtnmap.put("tgScreenNo", rtn.tgScreenNo);
//				}else {
//					rtnmap.put("nchanel","");
//					rtnmap.put("echanel", "");
//					rtnmap.put("schanel","");
//					rtnmap.put("wchanel", "");
//					rtnmap.put("tgScreenNo", rtn.tgScreenNo);
//				}
//			}
//			else
//			{
//				rtnmap.put("type", "flow");
//				if(rtn.flowGreater!=65535)
//				{
//					rtnmap.put("flowGreater", rtn.flowGreater);
//					rtnmap.put("flowLessthan", rtn.flowLessthan);
//					rtnmap.put("occupancyGreater", rtn.occupancyGreater);
//					rtnmap.put("occupancyLessthan", rtn.occupancyLessthan);
//					rtnmap.put("direction", rtn.direction);
//					rtnmap.put("tgScreenNo", rtn.tgScreenNo);
//					
//				}
//			}
			rtnmap.put("success", "ok");
		} else {
			rtnmap.put("success", "");
		}
		return rtnmap;
	}
    private String getFormatWith8(String str){
        String ret="";
        int loss0=8-str.length();
        if(loss0>0){
                for(int i=0;i<loss0;i++)ret+="0";
        }
        ret+=str;
        String ss= new StringBuilder(ret).reverse().toString();
        return ss;     
    }
}
