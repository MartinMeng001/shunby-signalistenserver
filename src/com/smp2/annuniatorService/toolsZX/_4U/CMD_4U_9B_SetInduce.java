package com.smp2.annuniatorService.toolsZX._4U;

import java.util.Vector;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

import communicate.sbCommand.sbCommandBase.sbOperationObject;
import communicate.sbCommand.sbStandardAnswer;

public class CMD_4U_9B_SetInduce extends RequestCmdOperationObject {
	public CMD_4U_9B_SetInduce() {
		super("SetInduce");
	}
	
	public int StepTimes = 0;//0~255
	public int MainStep = 0;//0~255
	public int SecondStep = 0;//0~255
	public Vector<Induce_GLedTime_Item_4U> GLedTime = new Vector<Induce_GLedTime_Item_4U>();//长度必须为24
	
	public sbStandardAnswer Parse_4U(JSONObject param) throws Exception
    {
		sbStandardAnswer ret = new sbStandardAnswer(sbOperationObject.Known, null);
		if (param != null && param.getJSONArray("Bytes") != null) {
			byte[] tmp = GetResultData_4U(param.getJSONArray("Bytes"));
			ret = new sbStandardAnswer(sbOperationObject.SetSensingParameters, tmp);

			
			
			return ret;
	    }
		return ret;
    }
	public JSONObject Parse_4U1(JSONObject params) throws Exception{
		sbStandardAnswer ret = Parse_4U(params);
		JSONObject retobj=new JSONObject();
		if(ret==null) return retobj;
		if(ret.getSucceed()) {
			retobj.put("success", "ok");
		}else {
			retobj.put("success", "");
		}
		return retobj;
	}
	
	public class Induce_GLedTime_Item_4U//感应参数
    {
        public int GLedTimeMin = 0;//0~255
        public int GLedTimeMax = 0;//0~255
        public int PhaseNo = 0;//1~24
    }
	
	protected void jsonobj2params(JSONObject param) throws Exception {
		GLedTime.clear();
		MainStep = param.getIntValue("mphasestep");
		SecondStep = param.getIntValue("ophasestep");
		StepTimes = param.getIntValue("stepnum");
	    
	    JSONArray array = param.getJSONArray("parms"); 
	    GLedTime.clear();
	    for(int i=0; i< array.size(); i++){ 
			   JSONObject jsonObject = (JSONObject)array.get(i);
			   Induce_GLedTime_Item_4U item = new Induce_GLedTime_Item_4U();
			   item.GLedTimeMax = jsonObject.getIntValue("maxgreen");
			   item.GLedTimeMin = jsonObject.getIntValue("mingreen");
			   item.PhaseNo = i+1;		
			   GLedTime.add(item);
	    }
	}
	
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		if(param==null) return null;
		jsonobj2params(param);
		JSONObject rtnmap = wsClient.getCmdAnswer_4U1(this, signalIP, 0, CMD4U_SingletonSetting.getTimeoutMs());
		//JSONObject rtnmap = this.entry2JsonObj(rtn);
		return rtnmap;
	}
}
