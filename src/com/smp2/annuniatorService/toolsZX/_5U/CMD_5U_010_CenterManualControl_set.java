package com.smp2.annuniatorService.toolsZX._5U;

import com.alibaba.fastjson.JSONObject;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

import communicate.ownCommand.ownCommandBase;
import communicate.ownCommand.ownCenterManualControlSetAnswer;
import communicate.ownCommand.ownCenterManualControlSetEntry;
import communicate.ownCommand.ownCommandAnswerBase;

public class CMD_5U_010_CenterManualControl_set extends RequestCmdOperationObject {
	public CMD_5U_010_CenterManualControl_set(ownCenterManualControlSetEntry entry)
    {
    	super("SetCenterManualControl",(byte)ownCommandBase.ownCommandType.SetUpAnswer.getIndex(),
    			(byte)ownCommandBase.ownOperationObject.CenterManualControl.getIndex());
    	StopCenterManualControl = entry.StopCenterManualControl ? 1 : 0;
    	//Red(1), YellowFlash(2), Manual(4), Step(8), TrueStep(12), Close(16);
        //buffer.add(Integer.valueOf(entry.Instruction.getIndex()));
    	Instruction = entry.Instruction.toString();
    }
	public CMD_5U_010_CenterManualControl_set() {
    	super("SetCenterManualControl",(byte)ownCommandBase.ownCommandType.SetUpAnswer.getIndex(),
    			(byte)ownCommandBase.ownOperationObject.CenterManualControl.getIndex());
	}
	
	public int StopCenterManualControl;
    public String Instruction;//"Red"  "YellowFlash"  "Step"  "Close"
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		ownCenterManualControlSetEntry entry = jsonObj2Entry(param);
		entry2params(entry);
		JSONObject rtnmap = wsClient.setCmdAnswer1_5U(this, signalIP, 1, CMD5U_SingletonSetting.getTimeoutMs());
		//JSONObject rtnmap = this.entry2JsonObj(rtn);
		return rtnmap;
	}
	public ownCenterManualControlSetEntry jsonObj2Entry(JSONObject param) throws Exception {
	       //int id = param.getIntValue("SIGID");
	       int mode = param.getIntValue("controlmode");
	       int closemode = param.getIntValue("close");
	       ownCenterManualControlSetEntry CenterManualControl = new ownCenterManualControlSetEntry();
	       
	       ownCenterManualControlSetEntry.ownCenterManualControlInstruction controlmode = mode == 1 ? ownCenterManualControlSetEntry.ownCenterManualControlInstruction.Red : ownCenterManualControlSetEntry.ownCenterManualControlInstruction.Close;
	       controlmode = mode == 2 ? ownCenterManualControlSetEntry.ownCenterManualControlInstruction.YellowFlash : controlmode;
	       controlmode = mode == 4 ? ownCenterManualControlSetEntry.ownCenterManualControlInstruction.Manual : controlmode;
	       controlmode = mode == 8 ? ownCenterManualControlSetEntry.ownCenterManualControlInstruction.Step : controlmode;
	       controlmode = mode == 12 ? ownCenterManualControlSetEntry.ownCenterManualControlInstruction.TrueStep : controlmode;
	       controlmode = mode == 16 ? ownCenterManualControlSetEntry.ownCenterManualControlInstruction.Close : controlmode;
	       CenterManualControl.Instruction = controlmode;
	       CenterManualControl.StopCenterManualControl = (closemode == 1);
	       return CenterManualControl;
	}
	protected void entry2params(ownCenterManualControlSetEntry entry) {
    	StopCenterManualControl = entry.StopCenterManualControl ? 1 : 0;
    	//Red(1), YellowFlash(2), Manual(4), Step(8), TrueStep(12), Close(16);
        //buffer.add(Integer.valueOf(entry.Instruction.getIndex()));
    	Instruction = entry.Instruction.toString();
	}
    public ownCommandAnswerBase Parse_set(JSONObject param)  throws Exception
	{
    	//byte [] deviceResultBuffer = new byte[]{CommandType, OperationObject, 0, 0, 0,0,0,0,0,0,0,0,0,0,0};
    	int len = param.getJSONArray("Bytes").size();
    	byte [] deviceResultBuffer = new byte[len];
		for (int i = 0; i < len; i++)
			deviceResultBuffer[i] = param.getJSONArray("Bytes").getByte(i);
    	return new ownCenterManualControlSetAnswer(deviceResultBuffer);
	}
    public JSONObject Parse_set1(JSONObject params)  throws Exception{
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
}
