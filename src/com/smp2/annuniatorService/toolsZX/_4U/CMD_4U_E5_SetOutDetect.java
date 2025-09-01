package com.smp2.annuniatorService.toolsZX._4U;

import com.alibaba.fastjson.JSONObject;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

import communicate.sbCommand.sbCommandBase.sbOperationObject;
import communicate.sbCommand.sbOutputDetectionEntry;
import communicate.sbCommand.sbStandardAnswer;

public class CMD_4U_E5_SetOutDetect extends RequestCmdOperationObject {
	public CMD_4U_E5_SetOutDetect(sbOutputDetectionEntry entry) {
		super("SetOutDetect");
		BuildCommandJson(entry);
	}
	
	public sbStandardAnswer Parse_4U(JSONObject param) throws Exception
	{
		sbStandardAnswer ret = new sbStandardAnswer(sbOperationObject.Known, null);
		if (param != null && param.getJSONArray("Bytes") != null) {
			byte[] tmp = GetResultData_4U(param.getJSONArray("Bytes"));
			ret = new sbStandardAnswer(sbOperationObject.SetOutputDetection, tmp);

			

			return ret;
		}

		return ret;
	}
	
	public OutDetect_Direction_4U OutDetect = new OutDetect_Direction_4U();
	
    public void SetOutDetect(String direction, String lane, String color, boolean detect)
    {
        OutDetect_Lane_4U d = null;
        if ("East".equals(direction)) d = OutDetect.East;
        else if ("West".equals(direction)) d = OutDetect.West;
        else if ("South".equals(direction)) d = OutDetect.South;
        else if ("North".equals(direction)) d = OutDetect.North;
        else return;

        OutDetect_LedColor_4U l = null;
        if ("Left".equals(lane)) l = d.Left;
        else if ("Go".equals(lane)) l = d.Go;
        else if ("Right".equals(lane)) l = d.Right;
        else if ("NonDrive".equals(lane)) l = d.NonDrive;
        else if ("Reserve".equals(lane)) l = d.Reserve;
        else if ("Foot1".equals(lane)) l = d.Foot1;
        else if ("Foot2".equals(lane)) l = d.Foot2;
        else return;

        if ("RED".equals(color)) l.RED = detect ? 1 : 0;
        else if ("YELLOW".equals(color)) l.YELLOW = detect ? 1 : 0;
        else if ("GREEN".equals(color)) l.GREEN = detect ? 1 : 0;
    }
    
    public void BuildCommandJson(sbOutputDetectionEntry _Entry)
    {
    	SetOutDetect("East", "Left", "RED", ((_Entry.East.RedLight.getCurrentStatus() >> 1) & 0x01) == 0x01);
		SetOutDetect("East", "Go", "RED", ((_Entry.East.RedLight.getCurrentStatus() >> 2) & 0x01) == 0x01);
		SetOutDetect("East", "Right", "RED", ((_Entry.East.RedLight.getCurrentStatus() >> 3) & 0x01) == 0x01);
		SetOutDetect("East", "NonDrive", "RED", ((_Entry.East.RedLight.getCurrentStatus() >> 4) & 0x01) == 0x01);
		SetOutDetect("East", "Reserve", "RED", ((_Entry.East.RedLight.getCurrentStatus() >> 5) & 0x01) == 0x01);
		SetOutDetect("East", "Foot1", "RED", ((_Entry.East.RedLight.getCurrentStatus() >> 6) & 0x01) == 0x01);
		SetOutDetect("East", "Foot2", "RED", ((_Entry.East.RedLight.getCurrentStatus()) & 0x01) == 0x01);
		
		SetOutDetect("East", "Left", "YELLOW", ((_Entry.East.YellowLight.getCurrentStatus() >> 1) & 0x01) == 0x01);
		SetOutDetect("East", "Go", "YELLOW", ((_Entry.East.YellowLight.getCurrentStatus() >> 2) & 0x01) == 0x01);
		SetOutDetect("East", "Right", "YELLOW", ((_Entry.East.YellowLight.getCurrentStatus() >> 3) & 0x01) == 0x01);
		SetOutDetect("East", "NonDrive", "YELLOW", ((_Entry.East.YellowLight.getCurrentStatus() >> 4) & 0x01) == 0x01);
		SetOutDetect("East", "Reserve", "YELLOW", ((_Entry.East.YellowLight.getCurrentStatus() >> 5) & 0x01) == 0x01);
		SetOutDetect("East", "Foot1", "YELLOW", ((_Entry.East.YellowLight.getCurrentStatus() >> 6) & 0x01) == 0x01);
		SetOutDetect("East", "Foot2", "YELLOW", ((_Entry.East.YellowLight.getCurrentStatus()) & 0x01) == 0x01);
		
		SetOutDetect("East", "Left", "GREEN", ((_Entry.East.GreenLight.getCurrentStatus() >> 1) & 0x01) == 0x01);
		SetOutDetect("East", "Go", "GREEN", ((_Entry.East.GreenLight.getCurrentStatus() >> 2) & 0x01) == 0x01);
		SetOutDetect("East", "Right", "GREEN", ((_Entry.East.GreenLight.getCurrentStatus() >> 3) & 0x01) == 0x01);
		SetOutDetect("East", "NonDrive", "GREEN", ((_Entry.East.GreenLight.getCurrentStatus() >> 4) & 0x01) == 0x01);
		SetOutDetect("East", "Reserve", "GREEN", ((_Entry.East.GreenLight.getCurrentStatus() >> 5) & 0x01) == 0x01);
		SetOutDetect("East", "Foot1", "GREEN", ((_Entry.East.GreenLight.getCurrentStatus() >> 6) & 0x01) == 0x01);
		SetOutDetect("East", "Foot2", "GREEN", ((_Entry.East.GreenLight.getCurrentStatus()) & 0x01) == 0x01);
        ////////////////////////////////////////////////////////////////////////////////////////////////////////////////
		SetOutDetect("West", "Left", "RED", ((_Entry.West.RedLight.getCurrentStatus() >> 1) & 0x01) == 0x01);
		SetOutDetect("West", "Go", "RED", ((_Entry.West.RedLight.getCurrentStatus() >> 2) & 0x01) == 0x01);
		SetOutDetect("West", "Right", "RED", ((_Entry.West.RedLight.getCurrentStatus() >> 3) & 0x01) == 0x01);
		SetOutDetect("West", "NonDrive", "RED", ((_Entry.West.RedLight.getCurrentStatus() >> 4) & 0x01) == 0x01);
		SetOutDetect("West", "Reserve", "RED", ((_Entry.West.RedLight.getCurrentStatus() >> 5) & 0x01) == 0x01);
		SetOutDetect("West", "Foot1", "RED", ((_Entry.West.RedLight.getCurrentStatus() >> 6) & 0x01) == 0x01);
		SetOutDetect("West", "Foot2", "RED", ((_Entry.West.RedLight.getCurrentStatus()) & 0x01) == 0x01);
		
		SetOutDetect("West", "Left", "YELLOW", ((_Entry.West.YellowLight.getCurrentStatus() >> 1) & 0x01) == 0x01);
		SetOutDetect("West", "Go", "YELLOW", ((_Entry.West.YellowLight.getCurrentStatus() >> 2) & 0x01) == 0x01);
		SetOutDetect("West", "Right", "YELLOW", ((_Entry.West.YellowLight.getCurrentStatus() >> 3) & 0x01) == 0x01);
		SetOutDetect("West", "NonDrive", "YELLOW", ((_Entry.West.YellowLight.getCurrentStatus() >> 4) & 0x01) == 0x01);
		SetOutDetect("West", "Reserve", "YELLOW", ((_Entry.West.YellowLight.getCurrentStatus() >> 5) & 0x01) == 0x01);
		SetOutDetect("West", "Foot1", "YELLOW", ((_Entry.West.YellowLight.getCurrentStatus() >> 6) & 0x01) == 0x01);
		SetOutDetect("West", "Foot2", "YELLOW", ((_Entry.West.YellowLight.getCurrentStatus()) & 0x01) == 0x01);
		
		SetOutDetect("West", "Left", "GREEN", ((_Entry.West.GreenLight.getCurrentStatus() >> 1) & 0x01) == 0x01);
		SetOutDetect("West", "Go", "GREEN", ((_Entry.West.GreenLight.getCurrentStatus() >> 2) & 0x01) == 0x01);
		SetOutDetect("West", "Right", "GREEN", ((_Entry.West.GreenLight.getCurrentStatus() >> 3) & 0x01) == 0x01);
		SetOutDetect("West", "NonDrive", "GREEN", ((_Entry.West.GreenLight.getCurrentStatus() >> 4) & 0x01) == 0x01);
		SetOutDetect("West", "Reserve", "GREEN", ((_Entry.West.GreenLight.getCurrentStatus() >> 5) & 0x01) == 0x01);
		SetOutDetect("West", "Foot1", "GREEN", ((_Entry.West.GreenLight.getCurrentStatus() >> 6) & 0x01) == 0x01);
		SetOutDetect("West", "Foot2", "GREEN", ((_Entry.West.GreenLight.getCurrentStatus()) & 0x01) == 0x01);
        ////////////////////////////////////////////////////////////////////////////////////////////////////////////////
		SetOutDetect("South", "Left", "RED", ((_Entry.South.RedLight.getCurrentStatus() >> 1) & 0x01) == 0x01);
		SetOutDetect("South", "Go", "RED", ((_Entry.South.RedLight.getCurrentStatus() >> 2) & 0x01) == 0x01);
		SetOutDetect("South", "Right", "RED", ((_Entry.South.RedLight.getCurrentStatus() >> 3) & 0x01) == 0x01);
		SetOutDetect("South", "NonDrive", "RED", ((_Entry.South.RedLight.getCurrentStatus() >> 4) & 0x01) == 0x01);
		SetOutDetect("South", "Reserve", "RED", ((_Entry.South.RedLight.getCurrentStatus() >> 5) & 0x01) == 0x01);
		SetOutDetect("South", "Foot1", "RED", ((_Entry.South.RedLight.getCurrentStatus() >> 6) & 0x01) == 0x01);
		SetOutDetect("South", "Foot2", "RED", ((_Entry.South.RedLight.getCurrentStatus()) & 0x01) == 0x01);
		
		SetOutDetect("South", "Left", "YELLOW", ((_Entry.South.YellowLight.getCurrentStatus() >> 1) & 0x01) == 0x01);
		SetOutDetect("South", "Go", "YELLOW", ((_Entry.South.YellowLight.getCurrentStatus() >> 2) & 0x01) == 0x01);
		SetOutDetect("South", "Right", "YELLOW", ((_Entry.South.YellowLight.getCurrentStatus() >> 3) & 0x01) == 0x01);
		SetOutDetect("South", "NonDrive", "YELLOW", ((_Entry.South.YellowLight.getCurrentStatus() >> 4) & 0x01) == 0x01);
		SetOutDetect("South", "Reserve", "YELLOW", ((_Entry.South.YellowLight.getCurrentStatus() >> 5) & 0x01) == 0x01);
		SetOutDetect("South", "Foot1", "YELLOW", ((_Entry.South.YellowLight.getCurrentStatus() >> 6) & 0x01) == 0x01);
		SetOutDetect("South", "Foot2", "YELLOW", ((_Entry.South.YellowLight.getCurrentStatus()) & 0x01) == 0x01);
		
		SetOutDetect("South", "Left", "GREEN", ((_Entry.South.GreenLight.getCurrentStatus() >> 1) & 0x01) == 0x01);
		SetOutDetect("South", "Go", "GREEN", ((_Entry.South.GreenLight.getCurrentStatus() >> 2) & 0x01) == 0x01);
		SetOutDetect("South", "Right", "GREEN", ((_Entry.South.GreenLight.getCurrentStatus() >> 3) & 0x01) == 0x01);
		SetOutDetect("South", "NonDrive", "GREEN", ((_Entry.South.GreenLight.getCurrentStatus() >> 4) & 0x01) == 0x01);
		SetOutDetect("South", "Reserve", "GREEN", ((_Entry.South.GreenLight.getCurrentStatus() >> 5) & 0x01) == 0x01);
		SetOutDetect("South", "Foot1", "GREEN", ((_Entry.South.GreenLight.getCurrentStatus() >> 6) & 0x01) == 0x01);
		SetOutDetect("South", "Foot2", "GREEN", ((_Entry.South.GreenLight.getCurrentStatus()) & 0x01) == 0x01);
        ////////////////////////////////////////////////////////////////////////////////////////////////////////////////
		SetOutDetect("North", "Left", "RED", ((_Entry.North.RedLight.getCurrentStatus() >> 1) & 0x01) == 0x01);
		SetOutDetect("North", "Go", "RED", ((_Entry.North.RedLight.getCurrentStatus() >> 2) & 0x01) == 0x01);
		SetOutDetect("North", "Right", "RED", ((_Entry.North.RedLight.getCurrentStatus() >> 3) & 0x01) == 0x01);
		SetOutDetect("North", "NonDrive", "RED", ((_Entry.North.RedLight.getCurrentStatus() >> 4) & 0x01) == 0x01);
		SetOutDetect("North", "Reserve", "RED", ((_Entry.North.RedLight.getCurrentStatus() >> 5) & 0x01) == 0x01);
		SetOutDetect("North", "Foot1", "RED", ((_Entry.North.RedLight.getCurrentStatus() >> 6) & 0x01) == 0x01);
		SetOutDetect("North", "Foot2", "RED", ((_Entry.North.RedLight.getCurrentStatus()) & 0x01) == 0x01);
		
		SetOutDetect("North", "Left", "YELLOW", ((_Entry.North.YellowLight.getCurrentStatus() >> 1) & 0x01) == 0x01);
		SetOutDetect("North", "Go", "YELLOW", ((_Entry.North.YellowLight.getCurrentStatus() >> 2) & 0x01) == 0x01);
		SetOutDetect("North", "Right", "YELLOW", ((_Entry.North.YellowLight.getCurrentStatus() >> 3) & 0x01) == 0x01);
		SetOutDetect("North", "NonDrive", "YELLOW", ((_Entry.North.YellowLight.getCurrentStatus() >> 4) & 0x01) == 0x01);
		SetOutDetect("North", "Reserve", "YELLOW", ((_Entry.North.YellowLight.getCurrentStatus() >> 5) & 0x01) == 0x01);
		SetOutDetect("North", "Foot1", "YELLOW", ((_Entry.North.YellowLight.getCurrentStatus() >> 6) & 0x01) == 0x01);
		SetOutDetect("North", "Foot2", "YELLOW", ((_Entry.North.YellowLight.getCurrentStatus()) & 0x01) == 0x01);
		
		SetOutDetect("North", "Left", "GREEN", ((_Entry.North.GreenLight.getCurrentStatus() >> 1) & 0x01) == 0x01);
		SetOutDetect("North", "Go", "GREEN", ((_Entry.North.GreenLight.getCurrentStatus() >> 2) & 0x01) == 0x01);
		SetOutDetect("North", "Right", "GREEN", ((_Entry.North.GreenLight.getCurrentStatus() >> 3) & 0x01) == 0x01);
		SetOutDetect("North", "NonDrive", "GREEN", ((_Entry.North.GreenLight.getCurrentStatus() >> 4) & 0x01) == 0x01);
		SetOutDetect("North", "Reserve", "GREEN", ((_Entry.North.GreenLight.getCurrentStatus() >> 5) & 0x01) == 0x01);
		SetOutDetect("North", "Foot1", "GREEN", ((_Entry.North.GreenLight.getCurrentStatus() >> 6) & 0x01) == 0x01);
		SetOutDetect("North", "Foot2", "GREEN", ((_Entry.North.GreenLight.getCurrentStatus()) & 0x01) == 0x01);
    }
    
    public class OutDetect_Direction_4U//输出检测方向
    {
        public OutDetect_Direction_4U()
        {
            East = new OutDetect_Lane_4U();
            West = new OutDetect_Lane_4U();
            South = new OutDetect_Lane_4U();
            North = new OutDetect_Lane_4U();
        }
        public OutDetect_Lane_4U East;
        public OutDetect_Lane_4U West;
        public OutDetect_Lane_4U South;
        public OutDetect_Lane_4U North;
    }
    
    public class OutDetect_Lane_4U//输出检测通道
    {
        public OutDetect_Lane_4U()
        {
            Left = new OutDetect_LedColor_4U();
            Go = new OutDetect_LedColor_4U();
            Right = new OutDetect_LedColor_4U();
            NonDrive = new OutDetect_LedColor_4U();
            Reserve = new OutDetect_LedColor_4U();
            Foot1 = new OutDetect_LedColor_4U();
            Foot2 = new OutDetect_LedColor_4U();
        }
        public OutDetect_LedColor_4U Left;
        public OutDetect_LedColor_4U Go;
        public OutDetect_LedColor_4U Right;
        public OutDetect_LedColor_4U NonDrive;
        public OutDetect_LedColor_4U Reserve;
        public OutDetect_LedColor_4U Foot1;
        public OutDetect_LedColor_4U Foot2;
    }
    
    public class OutDetect_LedColor_4U//输出检测灯色
    {
        public OutDetect_LedColor_4U()
        {
            RED = 0; YELLOW = 0; GREEN = 0;
        }
        public int RED;
        public int YELLOW;
        public int GREEN;
    }
    
	public CMD_4U_E5_SetOutDetect() {
		super("SetOutDetect");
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
	protected void jsonobj2params(JSONObject param) {
	    sbOutputDetectionEntry e= new sbOutputDetectionEntry();
		e.East.RedLight.setLeft(param.getIntValue("erd11")==1?true:false);
		e.East.RedLight.setStraight(param.getIntValue("erd21")==1?true:false);
		e.East.RedLight.setRight(param.getIntValue("erd31")==1?true:false);
		e.East.RedLight.setNonMotorized(param.getIntValue("erd41")==1?true:false);
		e.East.RedLight.setAlternate(param.getIntValue("erd51")==1?true:false);
		e.East.RedLight.setSideWalk1(param.getIntValue("erd61")==1?true:false);
		e.East.RedLight.setSideWalk2(param.getIntValue("erd71")==1?true:false);
		
		e.East.YellowLight.setLeft(param.getIntValue("erd12")==1?true:false);
		e.East.YellowLight.setStraight(param.getIntValue("erd22")==1?true:false);
		e.East.YellowLight.setRight(param.getIntValue("erd32")==1?true:false);
		e.East.YellowLight.setNonMotorized(param.getIntValue("erd42")==1?true:false);
		e.East.YellowLight.setAlternate(param.getIntValue("erd52")==1?true:false);
		e.East.YellowLight.setSideWalk1(param.getIntValue("erd62")==1?true:false);
		e.East.YellowLight.setSideWalk2(param.getIntValue("erd72")==1?true:false);
		
		e.East.GreenLight.setLeft(param.getIntValue("erd13")==1?true:false);
		e.East.GreenLight.setStraight(param.getIntValue("erd23")==1?true:false);
		e.East.GreenLight.setRight(param.getIntValue("erd33")==1?true:false);
		e.East.GreenLight.setNonMotorized(param.getIntValue("erd43")==1?true:false);
		e.East.GreenLight.setAlternate(param.getIntValue("erd53")==1?true:false);
		e.East.GreenLight.setSideWalk1(param.getIntValue("erd63")==1?true:false);
		e.East.GreenLight.setSideWalk2(param.getIntValue("erd73")==1?true:false);
		
		e.West.RedLight.setLeft(param.getIntValue("wrd11")==1?true:false);
		e.West.RedLight.setStraight(param.getIntValue("wrd21")==1?true:false);
		e.West.RedLight.setRight(param.getIntValue("wrd31")==1?true:false);
		e.West.RedLight.setNonMotorized(param.getIntValue("wrd41")==1?true:false);
		e.West.RedLight.setAlternate(param.getIntValue("wrd51")==1?true:false);
		e.West.RedLight.setSideWalk1(param.getIntValue("wrd61")==1?true:false);
		e.West.RedLight.setSideWalk2(param.getIntValue("wrd71")==1?true:false);
		
		e.West.YellowLight.setLeft(param.getIntValue("wrd12")==1?true:false);
		e.West.YellowLight.setStraight(param.getIntValue("wrd22")==1?true:false);
		e.West.YellowLight.setRight(param.getIntValue("wrd32")==1?true:false);
		e.West.YellowLight.setNonMotorized(param.getIntValue("wrd42")==1?true:false);
		e.West.YellowLight.setAlternate(param.getIntValue("wrd52")==1?true:false);
		e.West.YellowLight.setSideWalk1(param.getIntValue("wrd62")==1?true:false);
		e.West.YellowLight.setSideWalk2(param.getIntValue("wrd72")==1?true:false);
		
		e.West.GreenLight.setLeft(param.getIntValue("wrd13")==1?true:false);
		e.West.GreenLight.setStraight(param.getIntValue("wrd23")==1?true:false);
		e.West.GreenLight.setRight(param.getIntValue("wrd33")==1?true:false);
		e.West.GreenLight.setNonMotorized(param.getIntValue("wrd43")==1?true:false);
		e.West.GreenLight.setAlternate(param.getIntValue("wrd53")==1?true:false);
		e.West.GreenLight.setSideWalk1(param.getIntValue("wrd63")==1?true:false);
		e.West.GreenLight.setSideWalk2(param.getIntValue("wrd73")==1?true:false);
		
		e.South.RedLight.setLeft(param.getIntValue("srd11")==1?true:false);
		e.South.RedLight.setStraight(param.getIntValue("srd21")==1?true:false);
		e.South.RedLight.setRight(param.getIntValue("srd31")==1?true:false);
		e.South.RedLight.setNonMotorized(param.getIntValue("srd41")==1?true:false);
		e.South.RedLight.setAlternate(param.getIntValue("srd51")==1?true:false);
		e.South.RedLight.setSideWalk1(param.getIntValue("srd61")==1?true:false);
		e.South.RedLight.setSideWalk2(param.getIntValue("srd71")==1?true:false);
		
		e.South.YellowLight.setLeft(param.getIntValue("srd12")==1?true:false);
		e.South.YellowLight.setStraight(param.getIntValue("srd22")==1?true:false);
		e.South.YellowLight.setRight(param.getIntValue("srd32")==1?true:false);
		e.South.YellowLight.setNonMotorized(param.getIntValue("srd42")==1?true:false);
		e.South.YellowLight.setAlternate(param.getIntValue("srd52")==1?true:false);
		e.South.YellowLight.setSideWalk1(param.getIntValue("srd62")==1?true:false);
		e.South.YellowLight.setSideWalk2(param.getIntValue("srd72")==1?true:false);
		
		e.South.GreenLight.setLeft(param.getIntValue("srd13")==1?true:false);
		e.South.GreenLight.setStraight(param.getIntValue("srd23")==1?true:false);
		e.South.GreenLight.setRight(param.getIntValue("srd33")==1?true:false);
		e.South.GreenLight.setNonMotorized(param.getIntValue("srd43")==1?true:false);
		e.South.GreenLight.setAlternate(param.getIntValue("srd53")==1?true:false);
		e.South.GreenLight.setSideWalk1(param.getIntValue("srd63")==1?true:false);
		e.South.GreenLight.setSideWalk2(param.getIntValue("srd73")==1?true:false);
		
		e.North.RedLight.setLeft(param.getIntValue("nrd11")==1?true:false);
		e.North.RedLight.setStraight(param.getIntValue("nrd21")==1?true:false);
		e.North.RedLight.setRight(param.getIntValue("nrd31")==1?true:false);
		e.North.RedLight.setNonMotorized(param.getIntValue("nrd41")==1?true:false);
		e.North.RedLight.setAlternate(param.getIntValue("nrd51")==1?true:false);
		e.North.RedLight.setSideWalk1(param.getIntValue("nrd61")==1?true:false);
		e.North.RedLight.setSideWalk2(param.getIntValue("nrd71")==1?true:false);
		
		e.North.YellowLight.setLeft(param.getIntValue("nrd12")==1?true:false);
		e.North.YellowLight.setStraight(param.getIntValue("nrd22")==1?true:false);
		e.North.YellowLight.setRight(param.getIntValue("nrd32")==1?true:false);
		e.North.YellowLight.setNonMotorized(param.getIntValue("nrd42")==1?true:false);
		e.North.YellowLight.setAlternate(param.getIntValue("nrd52")==1?true:false);
		e.North.YellowLight.setSideWalk1(param.getIntValue("nrd62")==1?true:false);
		e.North.YellowLight.setSideWalk2(param.getIntValue("nrd72")==1?true:false);
		
		e.North.GreenLight.setLeft(param.getIntValue("nrd13")==1?true:false);
		e.North.GreenLight.setStraight(param.getIntValue("nrd23")==1?true:false);
		e.North.GreenLight.setRight(param.getIntValue("nrd33")==1?true:false);
		e.North.GreenLight.setNonMotorized(param.getIntValue("nrd43")==1?true:false);
		e.North.GreenLight.setAlternate(param.getIntValue("nrd53")==1?true:false);
		e.North.GreenLight.setSideWalk1(param.getIntValue("nrd63")==1?true:false);
		e.North.GreenLight.setSideWalk2(param.getIntValue("nrd73")==1?true:false);	
		BuildCommandJson(e);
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
