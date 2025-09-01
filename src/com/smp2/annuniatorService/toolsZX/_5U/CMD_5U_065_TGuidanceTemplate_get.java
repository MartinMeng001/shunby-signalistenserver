package com.smp2.annuniatorService.toolsZX._5U;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;

import communicate.ownCommand.ownCommandBase;
import communicate.ownCommand.ownTGuidanceTemplateEntry;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_5U_065_TGuidanceTemplate_get extends RequestCmdOperationObject {
	public CMD_5U_065_TGuidanceTemplate_get(int tgno) {
		super("GetTGuidanceTemplate", (byte) ownCommandBase.ownCommandType.InquireSucceedAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.TGuidanceTemplate.getIndex());
		TGuidanceNo = tgno;
	}
	public CMD_5U_065_TGuidanceTemplate_get() {
		super("GetTGuidanceTemplate", (byte) ownCommandBase.ownCommandType.InquireSucceedAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.TGuidanceTemplate.getIndex());
	}

	public int TGuidanceNo;

	public ownTGuidanceTemplateEntry Parse_get(JSONObject param) throws Exception {
		byte[] deviceResultBuffer = new byte[] { 4, OperationObject, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 };
		ownTGuidanceTemplateEntry ret = new ownTGuidanceTemplateEntry(deviceResultBuffer);
		if (param != null && param.getJSONArray("Bytes") != null) {
			byte[] tmp = GetResultData(param.getJSONArray("Bytes"));
			ret = new ownTGuidanceTemplateEntry(tmp);
			if (ret.getSucceed()) {
				ret.tguidanceNo = ((int) tmp[2] & 0xFF);
				ret.outputHeight = byteArrayToInt(new byte[] { (byte) (tmp[3] & 0xFF), (byte) (tmp[4] & 0xFF) });
				ret.outputWidth = byteArrayToInt(new byte[] { (byte) (tmp[5] & 0xFF), (byte) (tmp[6] & 0xFF) });
				ret.upLeftCornerLeft = byteArrayToInt(new byte[] { (byte) (tmp[7] & 0xFF), (byte) (tmp[8] & 0xFF) });
				ret.upLeftCornerUp = byteArrayToInt(new byte[] { (byte) (tmp[9] & 0xFF), (byte) (tmp[10] & 0xFF) });
				ret.fontColor = byteArrayToInt(new byte[] { (byte) (tmp[11] & 0xFF), (byte) (tmp[12] & 0xFF),
						(byte) (tmp[13] & 0xFF), (byte) (tmp[14] & 0xFF) });
				ret.chineseCharacter = ((int) tmp[15] & 0xFF);
				ret.westernCharacter = ((int) tmp[16] & 0xFF);
				ret.backgroundColor = byteArrayToInt(new byte[] { (byte) (tmp[17] & 0xFF), (byte) (tmp[18] & 0xFF),
						(byte) (tmp[19] & 0xFF), (byte) (tmp[20] & 0xFF) });
				ret.wordsOutputDirection = ((int) tmp[21] & 0xFF);
				ret.wordsOutputModel = ((int) tmp[22] & 0xFF);
				ret.leftCornerX = byteArrayToInt(new byte[] { (byte) (tmp[23] & 0xFF), (byte) (tmp[24] & 0xFF) });
				ret.leftCornerY = byteArrayToInt(new byte[] { (byte) (tmp[25] & 0xFF), (byte) (tmp[26] & 0xFF) });
				ret.rightCornerX = byteArrayToInt(new byte[] { (byte) (tmp[27] & 0xFF), (byte) (tmp[28] & 0xFF) });
				ret.rightCornerY = byteArrayToInt(new byte[] { (byte) (tmp[29] & 0xFF), (byte) (tmp[30] & 0xFF) });
				ret.outputWordsStartX = byteArrayToInt(new byte[] { (byte) (tmp[31] & 0xFF), (byte) (tmp[32] & 0xFF) });
				ret.outputWordsStartY = byteArrayToInt(new byte[] { (byte) (tmp[33] & 0xFF), (byte) (tmp[34] & 0xFF) });
			}
			return ret;
		}
		return ret;
	}
	
	protected JSONObject readAll(JSONObject param, String signalIP, WebSocketClientStart wsClient)throws Exception {
		if (wsClient == null) return null;
		if (param == null) return null;
		int tGuidanceNo = param.getIntValue("tgno");
		CMD_5U_001_SignalBaseInformation_get tgsCountrtn = new CMD_5U_001_SignalBaseInformation_get();
		JSONObject faultjson = tgsCountrtn.setData(null, signalIP, wsClient);
		JSONObject rtnmap_total = new JSONObject();
		if("ok".equals(faultjson.getString("success"))) {
			int count = faultjson.getIntValue("configuredTGTemplatgeCount");
			JSONArray array = new JSONArray();
			for(int i=0;i<count;i++) {
				if(tGuidanceNo == 0) {// read all
					TGuidanceNo = i+1;
					ownTGuidanceTemplateEntry rtn = (ownTGuidanceTemplateEntry) wsClient.getCmdAnswer_5U(this,signalIP, 1, CMD5U_SingletonSetting.getTimeoutMs());
					if(rtn==null) return null;
					JSONObject rtnmap = this.entry2JsonObj(rtn);
					array.add(rtnmap);
				}else if(tGuidanceNo==(i+1)) { // read one item
					TGuidanceNo = i+1;
					ownTGuidanceTemplateEntry rtn = (ownTGuidanceTemplateEntry) wsClient.getCmdAnswer_5U(this,signalIP, 1, CMD5U_SingletonSetting.getTimeoutMs());
					if(rtn==null) return null;
					JSONObject rtnmap = this.entry2JsonObj(rtn);
					array.add(rtnmap);
				}
			}
			rtnmap_total.put("success", "ok");
			if(tGuidanceNo==0)rtnmap_total.put("total", count);			
			rtnmap_total.put("rows", array);
		}else {
			rtnmap_total.put("success", "");
		}
		return rtnmap_total;
	}
	
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception {
		if (wsClient == null)
			return null;
		if (param == null)
			return null;
//		int sigid = param.getIntValue("SIGID");
//		TGuidanceNo = param.getIntValue("tgno");
//		ownTGuidanceTemplateEntry rtn = (ownTGuidanceTemplateEntry) wsClient.getCmdAnswer_5U(this,
//				signalIP, 1, 5000);
		JSONObject rtnmap = readAll(param, signalIP, wsClient);
		return rtnmap;
	}

	public JSONObject entry2JsonObj(ownTGuidanceTemplateEntry rtn) throws Exception {
		JSONObject rtnmap = new JSONObject();

		if (rtn.getSucceed()) {
			rtnmap.put("tguidanceNo", TGuidanceNo);
			rtnmap.put("outputHeight", rtn.outputHeight);
			rtnmap.put("outputWidth", rtn.outputWidth);
			rtnmap.put("upLeftCornerLeft", rtn.upLeftCornerLeft);
			rtnmap.put("upLeftCornerUp", rtn.upLeftCornerUp);
			rtnmap.put("fontColor", rtn.fontColor);
			rtnmap.put("chineseCharacter", rtn.chineseCharacter);
			rtnmap.put("westernCharacter", rtn.westernCharacter);
			rtnmap.put("backgroundColor", rtn.backgroundColor);
			rtnmap.put("wordsOutputDirection", rtn.wordsOutputDirection);
			rtnmap.put("wordsOutputModel", rtn.wordsOutputModel);
			rtnmap.put("leftCornerX", rtn.leftCornerX);
			rtnmap.put("leftCornerY", rtn.leftCornerY);
			rtnmap.put("rightCornerX", rtn.rightCornerX);
			rtnmap.put("rightCornerY", rtn.rightCornerY);
			rtnmap.put("outputWordsStartX", rtn.outputWordsStartX);
			rtnmap.put("outputWordsStartY", rtn.outputWordsStartY);

			rtnmap.put("success", "ok");
		} else {
			rtnmap.put("success", "");
		}
		return rtnmap;
	}
}
