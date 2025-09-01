package com.smp2.annuniatorService.toolsZX.GB2017;

import com.alibaba.fastjson.JSONObject;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_GB2017_DoorImage extends RequestCmdOperationObject {
	public CMD_GB2017_DoorImage() {
		super("GetDoorImage_2017");
	}
	protected int jsonObj2Param(JSONObject param) {
		if(param == null) return 0;
		ImageNo = param.getIntValue("AlarmIdx");		// 故障号
		DeviceNo = param.getIntValue("DoorNo");	// 1=前门，2=后门，目前只使用1
		CrossName = param.getString("CrossName");
		return 1;
	}
	public JSONObject Parse_result(JSONObject params) throws Exception{
		JSONObject retobj=new JSONObject();
		if(params==null) {
			retobj.put("success", "");
			return retobj;
		}
		if(params.getInteger("Success")==1) {
			retobj.put("success", "ok");
			retobj.put("result", params);
		}else {
			retobj.put("success", "");
		}
		return retobj;
	}
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		if(jsonObj2Param(param)==0) return null;
		JSONObject rtnmap = wsClient.getCmdAnswer_GB2017(this, signalIP, 1, 5000);
		if(rtnmap == null) {
			rtnmap = new JSONObject();
			rtnmap.put("success", "");
			return rtnmap;
		}else {
			return Parse_result(rtnmap);
		}
	}
	public int ImageNo;
	public int DeviceNo;
	public String CrossName;
}
