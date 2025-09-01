package com.smp2.annuniatorService.toolsZX._5U;

import java.util.Iterator;
import java.util.Vector;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;

import communicate.ownCommand.ownCommandAnswerBase;
import communicate.ownCommand.ownCommandBase;
import communicate.ownCommand.ownLightGroupBrightnessAnswer;
import communicate.ownCommand.ownLightGroupBrightnessEntry;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_5U_044_LightGroupBrightness_set extends RequestCmdOperationObject {
	public CMD_5U_044_LightGroupBrightness_set(ownLightGroupBrightnessEntry entry) {
		super("SetLightGroupBrightness", (byte) ownCommandBase.ownCommandType.SetUpAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.LightGroupBrightness.getIndex());
		for (int i = 0; i < entry.LightGroupBrightnessEntryItemsCount(); i++) {
			ownLightGroupBrightnessEntry.LightGroupBrightnessEntry b = (ownLightGroupBrightnessEntry.LightGroupBrightnessEntry) entry.LightGroupBrightnessEntryItems
					.elementAt(i);
			LightGroupBrightness_5U item = new LightGroupBrightness_5U();
			item.LightGroupBrightnessLevel = b.LightGroupBrightnessLevel;
			item.LightGroupBrightnessTime = String.format("%02d:%02d:%02d", b.LightGroupBrightnessHour,b.LightGroupBrightnessMinute,b.LightGroupBrightnessSecond);
			
			LightGroupBrightnessEntryItems.add(item);
		}
	}

	public Vector<LightGroupBrightness_5U> LightGroupBrightnessEntryItems = new Vector<LightGroupBrightness_5U>();
	
	public ownCommandAnswerBase Parse_set(JSONObject param)  throws Exception
	{
    	//byte [] deviceResultBuffer = new byte[]{CommandType, OperationObject, 0, 0, 0,0,0,0,0,0,0,0,0,0,0};
    	int len = param.getJSONArray("Bytes").size();
    	byte [] deviceResultBuffer = new byte[len];
		for (int i = 0; i < len; i++)
			deviceResultBuffer[i] = param.getJSONArray("Bytes").getByte(i);
    	return new ownLightGroupBrightnessAnswer(deviceResultBuffer);
	}

	public class LightGroupBrightness_5U {
		public int LightGroupBrightnessLevel;// 1~48
		public String LightGroupBrightnessTime;// 时分秒 eg. 18:00:00
	}
	
 	public JSONObject Parse_set1(JSONObject params) throws Exception{
		ownCommandAnswerBase ret = Parse_set(params);
		JSONObject retobj=new JSONObject();
		if(ret==null) return retobj;
		if(ret.getSucceed()) {
			retobj.put("success", "ok");
		}else {
			retobj.put("success", "");
		}
		return retobj;
	}	
	public CMD_5U_044_LightGroupBrightness_set() {
		super("SetLightGroupBrightness", (byte) ownCommandBase.ownCommandType.SetUpAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.LightGroupBrightness.getIndex());
	}
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		if(param==null) return null;
		jsonobj2params(param);
		JSONObject rtnmap = wsClient.setCmdAnswer1_5U(this, signalIP, 1, CMD5U_SingletonSetting.getTimeoutMs());
		//JSONObject rtnmap = this.entry2JsonObj(rtn);
		return rtnmap;
	}
	protected void jsonobj2params(JSONObject param) {
		JSONArray array = param.getJSONArray("birghtnessArray");//JSONArray.fromObject(map.get("birghtnessArray").toString());
		for(Iterator<Object> iter=array.iterator(); iter.hasNext();) {
			JSONObject b = (JSONObject)iter.next();
			LightGroupBrightness_5U item = new LightGroupBrightness_5U();
			item.LightGroupBrightnessLevel = b.getIntValue("BrightnessLevel");//b.LightGroupBrightnessLevel;
			item.LightGroupBrightnessTime = String.format("%02d:%02d:%02d", b.getIntValue("BrightnessHour"),b.getIntValue("BrightnessMinute"),b.getIntValue("BrightnessSecond"));
			
			LightGroupBrightnessEntryItems.add(item);
		}
	}
}
