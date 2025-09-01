package com.smp2.annuniatorService.toolsZX._5U;

import java.util.Vector;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;

import communicate.ownCommand.ownCommandAnswerBase;
import communicate.ownCommand.ownCommandBase;
import communicate.ownCommand.ownTrainPriorityControlAnswer;
import communicate.ownCommand.ownTrainPriorityControlEntry;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_5U_037_TrainPriorityControl_set extends RequestCmdOperationObject {
	public CMD_5U_037_TrainPriorityControl_set(ownTrainPriorityControlEntry entry)
    {
    	super("SetTrainPriorityControl",(byte)ownCommandBase.ownCommandType.SetUpAnswer.getIndex(),
    			(byte)ownCommandBase.ownOperationObject.TrainPriorityControl.getIndex());
    	TrainSchemes = new Vector<TrainScheme>();
        for (int i = 0; i < 18; i++)
        {
            TrainScheme s = new TrainScheme();
            TrainSchemes.add(s);
        }
        
        TrainPriorityConfigurationed = entry.TrainPriorityConfigurationed?1:0;
        TrainPriorityEnabled = entry.TrainPriorityEnabled?1:0;
        
        for (int i = 0; i < entry.trainSchemes.size(); i++)
        {
        	ownTrainPriorityControlEntry.trainScheme t = entry.trainSchemes.elementAt(i);
        	SetTrainScheme(i,t.trainschemeBefore,t.trainschemeIng,t.trainschemeAfter);
        }
    }

    public ownCommandAnswerBase Parse_set(JSONObject param)  throws Exception
	{
    	//byte [] deviceResultBuffer = new byte[]{CommandType, OperationObject, 0, 0, 0,0,0,0,0,0,0,0,0,0,0};
    	int len = param.getJSONArray("Bytes").size();
    	byte [] deviceResultBuffer = new byte[len];
		for (int i = 0; i < len; i++)
			deviceResultBuffer[i] = param.getJSONArray("Bytes").getByte(i);
    	return new ownTrainPriorityControlAnswer(deviceResultBuffer);
	}
    
    public int TrainPriorityConfigurationed;
    public int TrainPriorityEnabled;
    public Vector<TrainScheme> TrainSchemes;
    public void SetTrainScheme(int SchemeNo, int trainschemeBefore, int trainschemeIng, int trainschemeAfter)
    {
        if (SchemeNo < 0 || SchemeNo >= 18) return;
        TrainSchemes.get(SchemeNo).TrainSchemeBefore = trainschemeBefore;
        TrainSchemes.get(SchemeNo).TrainSchemeIng = trainschemeIng;
        TrainSchemes.get(SchemeNo).TrainSchemeAfter = trainschemeAfter;
    }
    
    public class TrainScheme
    {
        public TrainScheme()
        {
            TrainSchemeBefore = 0;
            TrainSchemeIng = 0;
            TrainSchemeAfter = 0;
        }
        public int TrainSchemeBefore;
        public int TrainSchemeIng;
        public int TrainSchemeAfter;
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
	public CMD_5U_037_TrainPriorityControl_set() {
    	super("SetTrainPriorityControl",(byte)ownCommandBase.ownCommandType.SetUpAnswer.getIndex(),
    			(byte)ownCommandBase.ownOperationObject.TrainPriorityControl.getIndex());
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
    	TrainSchemes = new Vector<TrainScheme>();
        for (int i = 0; i < 18; i++)
        {
            TrainScheme s = new TrainScheme();
            TrainSchemes.add(s);
        }
        
        TrainPriorityConfigurationed = param.getIntValue("isConfigured");//entry.TrainPriorityConfigurationed?1:0;
        TrainPriorityEnabled = param.getIntValue("isEnabled");//entry.TrainPriorityEnabled?1:0;
        JSONArray array = param.getJSONArray("rows");
        for (int i = 0; i < array.size(); i++)
        {
        	JSONObject t = array.getJSONObject(i); 
        	SetTrainScheme(i,t.getIntValue("trainschemeBefore"),t.getIntValue("trainschemeIn"),t.getIntValue("trainschemeAfter"));
        }
	}
}
