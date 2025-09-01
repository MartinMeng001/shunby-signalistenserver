package com.smp2.annuniatorService.toolsZX._5U;

import com.alibaba.fastjson.JSONObject;

import communicate.ownCommand.ownAssignationPhaseControlAnswer;
import communicate.ownCommand.ownAssignationPhaseControlEntry;
import communicate.ownCommand.ownCommandAnswerBase;
import communicate.ownCommand.ownCommandBase;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_5U_034_AssignationPhaseControl_set extends RequestCmdOperationObject {
	public CMD_5U_034_AssignationPhaseControl_set(ownAssignationPhaseControlEntry entry)
    {
    	super("SetAssignationPhaseControl",(byte)ownCommandBase.ownCommandType.SetUpAnswer.getIndex(),
    			(byte)ownCommandBase.ownOperationObject.AssignationPhaseControl.getIndex());
    	
    	StopAssignationPhaseControl = entry.StopAssignationPhaseControl ? 1 : 0;
    	PresetPhaseNo = entry.PresetPhaseNo;
        PhaseMaxExecutionTime = entry.PhaseMaxExecutionTime;
        
        LaneLedColor.North.SetColor(entry.NorthLightGroup.getValue(), entry.NorthLightGroup2.getValue());
        LaneLedColor.East.SetColor(entry.EastLightGroup.getValue(), entry.EastLightGroup2.getValue());
        LaneLedColor.South.SetColor(entry.SouthLightGroup.getValue(), entry.SouthLightGroup2.getValue());
        LaneLedColor.West.SetColor(entry.WestLightGroup.getValue(), entry.WestLightGroup2.getValue());
    }
	
    public ownCommandAnswerBase Parse_set(JSONObject param)  throws Exception
	{
    	//byte [] deviceResultBuffer = new byte[]{CommandType, OperationObject, 0, 0, 0,0,0,0,0,0,0,0,0,0,0};
    	int len = param.getJSONArray("Bytes").size();
    	byte [] deviceResultBuffer = new byte[len];
		for (int i = 0; i < len; i++)
			deviceResultBuffer[i] = param.getJSONArray("Bytes").getByte(i);
    	return new ownAssignationPhaseControlAnswer(deviceResultBuffer);
	}
    
    public int StopAssignationPhaseControl;//0：不结束，表示继续指定相位控制  1：结束指定相位控制，此时下个字节无意义
    public int PresetPhaseNo;//预设相位编号，为0时，表示自定义相位，此时5-8字节才有意义
    public int PhaseMaxExecutionTime;//0-255(秒)，为0时表示需要手动退出
    public DirectionLane_5U LaneLedColor = new DirectionLane_5U();
    
    public class DirectionLane_5U
    {
        public DirectionLane_5U()
        {
            North = new LaneLedColor_5U();
            East = new LaneLedColor_5U();
            South = new LaneLedColor_5U();
            West = new LaneLedColor_5U();
        }
        public LaneLedColor_5U North;
        public LaneLedColor_5U East;
        public LaneLedColor_5U South;
        public LaneLedColor_5U West;
    }
    
    public class LaneLedColor_5U
    {
        public LaneLedColor_5U()
        {
            Straight = "Red";
            TurnLeft = "Red";
            TurnRight = "Red";
            Sidewalk = "Red";
            NonMotorized = "Red";
            TurnRound = "Red";
            Extend1 = "Red";
            Extend2 = "Red";
        }
        public String Straight;
        public String TurnLeft;
        public String TurnRight;
        public String Sidewalk;
        public String NonMotorized;
        public String TurnRound;
        public String Extend1;
        public String Extend2;
        
        public void SetColor(int color1,int color2)
        {
        	for (int i=0;i<8;i++)
        	{
        		byte c1 = (byte) ((byte)(color1>>i) & 0x01);
        		byte c2 = (byte) ((byte)(color2>>i) & 0x01);
        		String Color = "Red";
        		if (c1==0 && c2==0) Color = "Red";
        		else if (c1==0 && c2==1) Color = "Off";
        		else if (c1==1 && c2==0) Color = "Green";
        		else if (c1==1 && c2==1) Color = "YellowFlash";
        		switch(i)
        		{
        		case 0:Straight = Color; break;
        		case 1:TurnLeft = Color; break;
        		case 2:TurnRight = Color; break;
        		case 3:Sidewalk = Color; break;
        		case 4:NonMotorized = Color; break;
        		case 5:TurnRound = Color; break;
        		case 6:Extend1 = Color; break;
        		case 7:Extend2 = Color; break;
        		}
        	}
        }
        protected String getColorByFmt(String color) {
        	if("R".equals(color))return "Red";
        	if("G".equals(color))return "Green";
        	if("YF".endsWith(color))return "YellowFlash";
        	return "Off";
        }
        public void SetColor(JSONObject param) {
        	if(param.containsKey("go")) {
        		Straight = getColorByFmt(param.getString("go"));
        	}
        	if(param.containsKey("left")) {
        		TurnLeft = getColorByFmt(param.getString("left"));
        	}
        	if(param.containsKey("right")) {
        		TurnRight = getColorByFmt(param.getString("right"));
        	}
        	if(param.containsKey("person")) {
        		Sidewalk = getColorByFmt(param.getString("person"));
        	}
        	if(param.containsKey("bicycle")) {
        		NonMotorized = getColorByFmt(param.getString("bicycle"));
        	}
        	if(param.containsKey("turnback")) {
        		TurnRound = getColorByFmt(param.getString("turnback"));
        	}
        	if(param.containsKey("extend1")) {
        		Extend1 = getColorByFmt(param.getString("extend1"));
        	}
        	if(param.containsKey("extend2")) {
        		Extend2 = getColorByFmt(param.getString("extend2"));
        	}
        }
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
	public CMD_5U_034_AssignationPhaseControl_set() {
		super("SetAssignationPhaseControl",(byte)ownCommandBase.ownCommandType.SetUpAnswer.getIndex(),
    			(byte)ownCommandBase.ownOperationObject.AssignationPhaseControl.getIndex());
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
    	StopAssignationPhaseControl = param.getIntValue("StopPhaseControl");//entry.StopAssignationPhaseControl ? 1 : 0;
    	PresetPhaseNo = param.getIntValue("PresetPhaseNo");//entry.PresetPhaseNo;
        PhaseMaxExecutionTime = param.getIntValue("GuardTime");//entry.PhaseMaxExecutionTime;
        
        LaneLedColor.North.SetColor(param.getJSONObject("north"));
        LaneLedColor.East.SetColor(param.getJSONObject("east"));
        LaneLedColor.South.SetColor(param.getJSONObject("south"));
        LaneLedColor.West.SetColor(param.getJSONObject("west"));
	}
}
