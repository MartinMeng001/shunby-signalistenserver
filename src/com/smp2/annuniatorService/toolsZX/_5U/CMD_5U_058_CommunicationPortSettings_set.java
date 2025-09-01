package com.smp2.annuniatorService.toolsZX._5U;

import java.util.Vector;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;

import communicate.ownCommand.ownCommandAnswerBase;
import communicate.ownCommand.ownCommandBase;
import communicate.ownCommand.ownCommunicationPortSettingsEntry;
import communicate.ownCommand.ownCommunicationPortSettingsSetAnswer;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_5U_058_CommunicationPortSettings_set extends RequestCmdOperationObject {
	public CMD_5U_058_CommunicationPortSettings_set(ownCommunicationPortSettingsEntry entry) {
		super("SetCommunicationPortSettings", (byte) ownCommandBase.ownCommandType.SetUpAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.CommunicationPortSettings.getIndex());

		for (int i = 0; i < 6; i++) {
			CommunicationPortSetting_5U item = new CommunicationPortSetting_5U();
			if (entry.SerialPortsSettings[i] != null) {
				item.BaudRate = entry.SerialPortsSettings[i].BaudRate;
				item.DataBits = entry.SerialPortsSettings[i].DataBits;
				item.ParityBits = entry.SerialPortsSettings[i].ParityBits;
				item.StopBits = entry.SerialPortsSettings[i].StopBits;
			}
			SerialPortSettings.add(item);
		}
	}

	public Vector<CommunicationPortSetting_5U> SerialPortSettings = new Vector<CommunicationPortSetting_5U>();

	public ownCommandAnswerBase Parse_set(JSONObject param) throws Exception {
		// byte [] deviceResultBuffer = new byte[]{CommandType, OperationObject, 0, 0,
		// 0,0,0,0,0,0,0,0,0,0,0};
		int len = param.getJSONArray("Bytes").size();
		byte[] deviceResultBuffer = new byte[len];
		for (int i = 0; i < len; i++)
			deviceResultBuffer[i] = param.getJSONArray("Bytes").getByte(i);
		return new ownCommunicationPortSettingsSetAnswer(deviceResultBuffer);
	}

	public class CommunicationPortSetting_5U {
		public CommunicationPortSetting_5U() {
			BaudRate = 0;
			DataBits = 0;
			ParityBits = 0;
			StopBits = 0;
		}

		public int BaudRate;// 波特率
		public int DataBits;// 数据位
		public int ParityBits;// 奇偶校验位 0：无校验，1：有校验
		public int StopBits;// 停止位 固定为1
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
	public CMD_5U_058_CommunicationPortSettings_set() {
		super("SetCommunicationPortSettings", (byte) ownCommandBase.ownCommandType.SetUpAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.CommunicationPortSettings.getIndex());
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
		JSONArray array = param.getJSONArray("rows");
		//for(Iterator<Object> iter = array.iterator(); iter.hasNext();) {
		//	JSONObject obj = (JSONObject)iter.next();
		for (int i = 0; i < 6; i++) {			
			CommunicationPortSetting_5U item = new CommunicationPortSetting_5U();
			if (i < array.size()) {
				JSONObject obj = array.getJSONObject(i);
				item.BaudRate = obj.getIntValue("baudrate");//entry.SerialPortsSettings[i].BaudRate;
				item.DataBits = obj.getIntValue("databit");//entry.SerialPortsSettings[i].DataBits;
				item.ParityBits = obj.getIntValue("paritybit");//entry.SerialPortsSettings[i].ParityBits;
				item.StopBits = obj.getIntValue("stopbit");//entry.SerialPortsSettings[i].StopBits;
			}
			SerialPortSettings.add(item);
		}
	}
}
