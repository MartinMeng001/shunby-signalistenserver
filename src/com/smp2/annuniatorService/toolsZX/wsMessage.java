package com.smp2.annuniatorService.toolsZX;

import com.alibaba.fastjson.JSONObject;
import com.smp.test.LogTestServer;

public class wsMessage {
	public wsMessage(String seq) {
		_eventObject = new String(seq);
	}
	private Object _eventObject = null;
	private String strJsonString = "";
	public String errMessage = "";
	public String getStrJsonString() {
		return strJsonString;
	}
	public void setStrJsonString(String strJsonString) {
		this.strJsonString = strJsonString;
	}
	public JSONObject jsonObject = null;
	
	public boolean waitForResult(int millisec) {
		try {
			synchronized(_eventObject)
			{
				this.strJsonString = "";
				//System.out.println("waitForResult millisec ="+millisec);
				_eventObject.wait(millisec);
				if (strJsonString.length() > 0) {
					//LogTestServer.WriteDebugLog("[SignalConnect] - receive:="+strJsonString);
					jsonObject = (JSONObject) JSONObject.parse(strJsonString);
					String Type = jsonObject.getJSONObject("Message").get("Type").toString();
					if ("RESPONSE".equals(Type)) {
						return true;
					}
					else if ("ERR".equals(Type)) {
						if (jsonObject.getJSONObject("Message").getJSONObject("Body").getJSONObject("Param") != null && jsonObject.getJSONObject("Message").getJSONObject("Body").getJSONObject("Param").containsKey("ErrorInfo")) {
							errMessage = jsonObject.getJSONObject("Message").getJSONObject("Body").getJSONObject("Param").get("ErrorInfo").toString();
							System.out.println("[SIGCONNECT]ERR:"+errMessage);
						}
						//return false;
						return true;
					}
				}
				else {
					errMessage = "服务端返回超时";
					return false;
				}
			}
			
		} catch (Exception e) {
			jsonObject = null;
			e.printStackTrace();
			errMessage = e.toString();
			//return false;
		}
		return false;
	}	
	public void notifyForResult() {
		synchronized(_eventObject) {
			_eventObject.notify();
		}
	}	
}
