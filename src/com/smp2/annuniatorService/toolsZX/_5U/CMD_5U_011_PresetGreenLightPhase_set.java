package com.smp2.annuniatorService.toolsZX._5U;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Vector;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.smp.sysSet.domain.Signallights;
import com.smp.sysSet.domain.Signalphase;
import com.smp.sysSet.serviceImpl.SignallightsService;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

import communicate.ownCommand.ownCommandAnswerBase;
import communicate.ownCommand.ownCommandBase;
import communicate.ownCommand.ownPresetGreenLightPhaseEntry;
import communicate.ownCommand.ownPresetGreenLightPhaseSetAnswer;

public class CMD_5U_011_PresetGreenLightPhase_set extends RequestCmdOperationObject {
	public CMD_5U_011_PresetGreenLightPhase_set(ownPresetGreenLightPhaseEntry entry)
    {
    	super("SetPresetGreenLightPhase",(byte)ownCommandBase.ownCommandType.SetUpAnswer.getIndex(),
    			(byte)ownCommandBase.ownOperationObject.PresetGreenLigthPhase.getIndex());
    	for (int p = 0; p < entry.PhaseCount(); p++)
        {
          ownPresetGreenLightPhaseEntry.ownPresetGreenLightPhase item = (ownPresetGreenLightPhaseEntry.ownPresetGreenLightPhase)entry.PresetPhase.elementAt(p);
          DirectionLane_5U lane = new DirectionLane_5U();
          lane.PhaseNo = item.PhaseNo;
          lane.North.SetColor(item.NorthOutputStatus.getValue(), item.NorthOutputStatus2.getValue());
          lane.East.SetColor(item.EastOutputStatus.getValue(), item.EastOutputStatus2.getValue());
          lane.South.SetColor(item.SouthOutputStatus.getValue(), item.SouthOutputStatus2.getValue());
          lane.West.SetColor(item.WestOutputStatus.getValue(), item.WestOutputStatus2.getValue());
          PhaseList.add(lane);
        }
    }
	public CMD_5U_011_PresetGreenLightPhase_set() {
    	super("SetPresetGreenLightPhase",(byte)ownCommandBase.ownCommandType.SetUpAnswer.getIndex(),
    			(byte)ownCommandBase.ownOperationObject.PresetGreenLigthPhase.getIndex());
	}
	
	public Vector<DirectionLane_5U> PhaseList = new Vector<DirectionLane_5U>();
	protected List<Signalphase> getSignalPhaseList(JSONObject param) {
		JSONArray array = param.getJSONArray("signallithts");
		List<Signalphase> list = new ArrayList<>();
		for (int i = 0; i < array.size(); i++) {
			Signalphase item = array.getObject(i, Signalphase.class);
			list.add(item);
		}
		return list;
	}
	protected void jsonObj2params(JSONObject param) {
		if(param==null) return;
		PhaseList.clear();
		//int count = param.getIntValue("PhaseCount");
		int basecount = param.getIntValue("PhaseCount");
		JSONArray array = param.getJSONArray("PhaseList");
		for(int i=0;i<array.size();i++) {
	          DirectionLane_5U lane = new DirectionLane_5U();
	          JSONObject item = array.getJSONObject(i);
	          if(i>=basecount)lane.PhaseNo = 0;
	          else lane.PhaseNo = item.getIntValue("PhaseNo");
	          lane.North.SetColor(item.getJSONObject("LanePassage").getJSONObject("North"));
	          lane.East.SetColor(item.getJSONObject("LanePassage").getJSONObject("East"));
	          lane.South.SetColor(item.getJSONObject("LanePassage").getJSONObject("South"));
	          lane.West.SetColor(item.getJSONObject("LanePassage").getJSONObject("West"));
	          PhaseList.add(lane);
		}
	}
	protected void entry2params(ownPresetGreenLightPhaseEntry entry) {
    	for (int p = 0; p < entry.PhaseCount(); p++)
        {
          ownPresetGreenLightPhaseEntry.ownPresetGreenLightPhase item = (ownPresetGreenLightPhaseEntry.ownPresetGreenLightPhase)entry.PresetPhase.elementAt(p);
          DirectionLane_5U lane = new DirectionLane_5U();
          lane.PhaseNo = item.PhaseNo;
          lane.North.SetColor(item.NorthOutputStatus.getValue(), item.NorthOutputStatus2.getValue());
          lane.East.SetColor(item.EastOutputStatus.getValue(), item.EastOutputStatus2.getValue());
          lane.South.SetColor(item.SouthOutputStatus.getValue(), item.SouthOutputStatus2.getValue());
          lane.West.SetColor(item.WestOutputStatus.getValue(), item.WestOutputStatus2.getValue());
          PhaseList.add(lane);
        }
	}
	public ownPresetGreenLightPhaseEntry jsonObj2Entry(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception {
		if(param==null) return null;
		int id = param.getIntValue("SIGID");
		JSONArray array = param.getJSONArray("signallithts");
	     List lightlist = new SignallightsService().FindBySingalId(Integer.valueOf(id));
	     ownPresetGreenLightPhaseEntry PresetGreenLigthPhase = new ownPresetGreenLightPhaseEntry();
	 
	     CMD_5U_011_PresetGreenLightPhase_get cmd = new CMD_5U_011_PresetGreenLightPhase_get(0, new int[0]);
	     JSONObject _CurrentPhase = cmd.setData(param, signalIP, wsClient);
	     if(_CurrentPhase==null) return null;
	     Integer index = Integer.valueOf(1);
	     
	     for (Iterator iter = array.iterator(); iter.hasNext(); ) {
	       JSONObject jsonObject = (JSONObject)iter.next();
	       if (jsonObject.getString("available").equals("1")) {
	         ownPresetGreenLightPhaseEntry.ownPresetGreenLightPhase e = PresetGreenLigthPhase.NewPhase();
	         if (index.intValue() > _CurrentPhase.getIntValue("total"))
	         {
	           e.PhaseNo = 0;
	         }
	         else {
	           e.PhaseNo = index.intValue();
	         }
	 
	         String light = TranslatorDBToSignal(jsonObject.getString("nlight"), lightlist, "1");
	         if (light != null)
	         {
	           e.NorthOutputStatus.setPassageStgatus(1, light.substring(0, 1).equals("1"));
	           e.NorthOutputStatus.setPassageStgatus(2, light.substring(1, 2).equals("1"));
	           e.NorthOutputStatus.setPassageStgatus(3, light.substring(2, 3).equals("1"));
	           e.NorthOutputStatus.setPassageStgatus(4, light.substring(3, 4).equals("1"));
	           e.NorthOutputStatus.setPassageStgatus(5, light.substring(4, 5).equals("1"));
	           e.NorthOutputStatus.setPassageStgatus(6, light.substring(5, 6).equals("1"));
	         }
	 
	         light = TranslatorDBToSignal(jsonObject.getString("elight"), lightlist, "4");
	         if (light != null)
	         {
	           e.EastOutputStatus.setPassageStgatus(1, light.substring(0, 1).equals("1"));
	           e.EastOutputStatus.setPassageStgatus(2, light.substring(1, 2).equals("1"));
	           e.EastOutputStatus.setPassageStgatus(3, light.substring(2, 3).equals("1"));
	           e.EastOutputStatus.setPassageStgatus(4, light.substring(3, 4).equals("1"));
	           e.EastOutputStatus.setPassageStgatus(5, light.substring(4, 5).equals("1"));
	           e.EastOutputStatus.setPassageStgatus(6, light.substring(5, 6).equals("1"));
	         }
	 
	         light = TranslatorDBToSignal(jsonObject.getString("slight"), lightlist, "7");
	         if (light != null)
	         {
	           e.SouthOutputStatus.setPassageStgatus(1, light.substring(0, 1).equals("1"));
	           e.SouthOutputStatus.setPassageStgatus(2, light.substring(1, 2).equals("1"));
	           e.SouthOutputStatus.setPassageStgatus(3, light.substring(2, 3).equals("1"));
	           e.SouthOutputStatus.setPassageStgatus(4, light.substring(3, 4).equals("1"));
	           e.SouthOutputStatus.setPassageStgatus(5, light.substring(4, 5).equals("1"));
	           e.SouthOutputStatus.setPassageStgatus(6, light.substring(5, 6).equals("1"));
	         }
	 
	         light = TranslatorDBToSignal(jsonObject.getString("wlight"), lightlist, "A");
	         if (light != null)
	         {
	           e.WestOutputStatus.setPassageStgatus(1, light.substring(0, 1).equals("1"));
	           e.WestOutputStatus.setPassageStgatus(2, light.substring(1, 2).equals("1"));
	           e.WestOutputStatus.setPassageStgatus(3, light.substring(2, 3).equals("1"));
	           e.WestOutputStatus.setPassageStgatus(4, light.substring(3, 4).equals("1"));
	           e.WestOutputStatus.setPassageStgatus(5, light.substring(4, 5).equals("1"));
	           e.WestOutputStatus.setPassageStgatus(6, light.substring(5, 6).equals("1"));
	         }
	         e.NorthOutputStatus2.setPassageStgatus(1, false);
	         e.NorthOutputStatus2.setPassageStgatus(2, false);
	         e.NorthOutputStatus2.setPassageStgatus(3, false);
	         e.NorthOutputStatus2.setPassageStgatus(4, false);
	         e.NorthOutputStatus2.setPassageStgatus(5, false);
	         e.NorthOutputStatus2.setPassageStgatus(6, false);
	         
	         e.EastOutputStatus2.setPassageStgatus(1, false);
	         e.EastOutputStatus2.setPassageStgatus(2, false);
	         e.EastOutputStatus2.setPassageStgatus(3, false);
	         e.EastOutputStatus2.setPassageStgatus(4, false);
	         e.EastOutputStatus2.setPassageStgatus(5, false);
	         e.EastOutputStatus2.setPassageStgatus(6, false);
	         
	         e.SouthOutputStatus2.setPassageStgatus(1, false);
	         e.SouthOutputStatus2.setPassageStgatus(2, false);
	         e.SouthOutputStatus2.setPassageStgatus(3, false);
	         e.SouthOutputStatus2.setPassageStgatus(4, false);
	         e.SouthOutputStatus2.setPassageStgatus(5, false);
	         e.SouthOutputStatus2.setPassageStgatus(6, false);
	         
	         e.WestOutputStatus2.setPassageStgatus(1, false);
	         e.WestOutputStatus2.setPassageStgatus(2, false);
	         e.WestOutputStatus2.setPassageStgatus(3, false);
	         e.WestOutputStatus2.setPassageStgatus(4, false);
	         e.WestOutputStatus2.setPassageStgatus(5, false);
	         e.WestOutputStatus2.setPassageStgatus(6, false);
	         PresetGreenLigthPhase.PresetPhase.add(e);
	         index = Integer.valueOf(index.intValue() + 1);
	       }
	 
	     }
	     return PresetGreenLigthPhase;
	}
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		if(param==null)return null;
		ownPresetGreenLightPhaseEntry entry = jsonObj2Entry(param, signalIP, wsClient);
		if(entry==null)return null;
		entry2params(entry);
		JSONObject rtnmap = wsClient.setCmdAnswer1_5U(this, signalIP, 1, CMD5U_SingletonSetting.getTimeoutMs());
		//JSONObject rtnmap = this.entry2JsonObj(rtn);
		return rtnmap;
	}
	public JSONObject setData1(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		if(param==null) return null;
		jsonObj2params(param);
		JSONObject rtnmap = wsClient.setCmdAnswer1_5U(this, signalIP, 1, CMD5U_SingletonSetting.getTimeoutMs());
		return rtnmap;
	}
	
    public ownCommandAnswerBase Parse_set(JSONObject param)  throws Exception
	{
    	//byte [] deviceResultBuffer = new byte[]{CommandType, OperationObject, 0, 0, 0,0,0,0,0,0,0,0,0,0,0};
    	int len = param.getJSONArray("Bytes").size();
    	byte [] deviceResultBuffer = new byte[len];
		for (int i = 0; i < len; i++)
			deviceResultBuffer[i] = param.getJSONArray("Bytes").getByte(i);
    	return new ownPresetGreenLightPhaseSetAnswer(deviceResultBuffer);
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
    
    public class DirectionLane_5U
    {
        public DirectionLane_5U()
        {
            PhaseNo = 0;
            North = new LaneLedColor_5U();
            East = new LaneLedColor_5U();
            South = new LaneLedColor_5U();
            West = new LaneLedColor_5U();
        }
        public int PhaseNo;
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
	    public void SetColor(JSONObject coloritem) {
	    	Straight = coloritem.getString("Straight");
	    	TurnLeft = coloritem.getString("TurnLeft");
	    	TurnRight = coloritem.getString("TurnRight");
	    	Sidewalk = coloritem.getString("Sidewalk");
	    	NonMotorized = coloritem.getString("NonMotorized");
	    	TurnRound = coloritem.getString("TurnRound");
	    	Extend1 = coloritem.getString("Extend1");
	    	Extend2 = coloritem.getString("Extend2");
	    }       
    }

	private String Formtstr(String str) {
		String fstr = "000000000000";
		fstr = str + fstr.substring(6, fstr.length());
		return fstr;
	}

	public int validIndex(int current, int possible) {
		if(current<1||current>8) return possible;
		return current;
	}
	   private String TranslatorDBToSignal(String Schemelight, List<Signallights> lightlist, String Direction) throws Exception {
		     String light = "";
		     String[] lightary = new String[8];
		     for (int i = 0; i < lightary.length; i++) {
		       lightary[i] = "0";
		     }
		     if (Direction.equals("1"))
		     {
		       if (Schemelight.charAt(0) == '1') {
		         for (int i = 0; i < lightlist.size(); i++) {
		        	 if(i>=8)break;
		           if ((Direction.equals(((Signallights)lightlist.get(i)).getDirection())) && (((Signallights)lightlist.get(i)).getLights().equals("6")))
		           {
		             lightary[validIndex((Integer.valueOf(((Signallights)lightlist.get(i)).getCode()).intValue() - 1), i+1)] = "1";
		             break;
		           }
		         }
		       }
		       if (Schemelight.charAt(1) == '1') {
		         for (int i = 0; i < lightlist.size(); i++) {
		        	 if(i>=8)break;
		           if ((Direction.equals(((Signallights)lightlist.get(i)).getDirection())) && (((Signallights)lightlist.get(i)).getLights().equals("2")))
		           {
		             lightary[validIndex((Integer.valueOf(((Signallights)lightlist.get(i)).getCode()).intValue() - 1), i+1)] = "1";
		             break;
		           }
		         }
		       }
		       if (Schemelight.charAt(2) == '1') {
		         for (int i = 0; i < lightlist.size(); i++) {
		        	 if(i>=8)break;
		           if ((Direction.equals(((Signallights)lightlist.get(i)).getDirection())) && (((Signallights)lightlist.get(i)).getLights().equals("1")))
		           {
		             lightary[validIndex((Integer.valueOf(((Signallights)lightlist.get(i)).getCode()).intValue() - 1), i+1)] = "1";
		             break;
		           }
		         }
		       }
		       if (Schemelight.charAt(3) == '1') {
		         for (int i = 0; i < lightlist.size(); i++) {
		        	 if(i>=8)break;
		           if ((Direction.equals(((Signallights)lightlist.get(i)).getDirection())) && (((Signallights)lightlist.get(i)).getLights().equals("4")))
		           {
		             lightary[validIndex((Integer.valueOf(((Signallights)lightlist.get(i)).getCode()).intValue() - 1), i+1)] = "1";
		             break;
		           }
		         }
		       }
		       if (Schemelight.charAt(4) == '1') {
		         for (int i = 0; i < lightlist.size(); i++) {
		        	 if(i>=8)break;
		           if ((Direction.equals(((Signallights)lightlist.get(i)).getDirection())) && (((Signallights)lightlist.get(i)).getLights().equals("5")))
		           {
		             lightary[validIndex((Integer.valueOf(((Signallights)lightlist.get(i)).getCode()).intValue() - 1), i+1)] = "1";
		             break;
		           }
		         }
		       }
		       if (Schemelight.charAt(5) == '1') {
		         for (int i = 0; i < lightlist.size(); i++) {
		        	 if(i>=8)break;
		           if ((Direction.equals(((Signallights)lightlist.get(i)).getDirection())) && (((Signallights)lightlist.get(i)).getLights().equals("3")))
		           {
		             lightary[validIndex((Integer.valueOf(((Signallights)lightlist.get(i)).getCode()).intValue() - 1), i+1)] = "1";
		             break;
		           }
		         }
		       }
		 
		     }
		 
		     if (Direction.equals("4")) {
		       int deletecodenum = 8;
		       if (Schemelight.charAt(0) == '1') {	    	   
		         for (int i = 0; i < lightlist.size(); i++) {
		        	 if(i>=8)break;
		           if ((Direction.equals(((Signallights)lightlist.get(i)).getDirection())) && (((Signallights)lightlist.get(i)).getLights().equals("6")))
		           {
		        	   
		             lightary[validIndex((Integer.valueOf(((Signallights)lightlist.get(i)).getCode()).intValue() - deletecodenum - 1), i+1)] = "1";
		             break;
		           }
		         }
		       }
		       if (Schemelight.charAt(1) == '1') {
		         for (int i = 0; i < lightlist.size(); i++) {
		        	 if(i>=8)break;
		           if ((Direction.equals(((Signallights)lightlist.get(i)).getDirection())) && (((Signallights)lightlist.get(i)).getLights().equals("2")))
		           {
		             lightary[validIndex((Integer.valueOf(((Signallights)lightlist.get(i)).getCode()).intValue() - deletecodenum - 1), i+1)] = "1";
		             break;
		           }
		         }
		       }
		       if (Schemelight.charAt(2) == '1') {
		         for (int i = 0; i < lightlist.size(); i++) {
		        	 if(i>=8)break;
		           if ((Direction.equals(((Signallights)lightlist.get(i)).getDirection())) && (((Signallights)lightlist.get(i)).getLights().equals("1")))
		           {
		             lightary[validIndex((Integer.valueOf(((Signallights)lightlist.get(i)).getCode()).intValue() - deletecodenum - 1), i+1)] = "1";
		             break;
		           }
		         }
		       }
		       if (Schemelight.charAt(3) == '1') {
		         for (int i = 0; i < lightlist.size(); i++) {
		        	 if(i>=8)break;
		           if ((Direction.equals(((Signallights)lightlist.get(i)).getDirection())) && (((Signallights)lightlist.get(i)).getLights().equals("4")))
		           {
		             lightary[validIndex((Integer.valueOf(((Signallights)lightlist.get(i)).getCode()).intValue() - deletecodenum - 1), i+1)] = "1";
		             break;
		           }
		         }
		       }
		       if (Schemelight.charAt(4) == '1') {
		         for (int i = 0; i < lightlist.size(); i++) {
		        	 if(i>=8)break;
		           if ((Direction.equals(((Signallights)lightlist.get(i)).getDirection())) && (((Signallights)lightlist.get(i)).getLights().equals("5")))
		           {
		             lightary[validIndex((Integer.valueOf(((Signallights)lightlist.get(i)).getCode()).intValue() - deletecodenum - 1), i+1)] = "1";
		             break;
		           }
		         }
		       }
		       if (Schemelight.charAt(5) == '1') {
		         for (int i = 0; i < lightlist.size(); i++) {
		        	 if(i>=8)break;
		           if ((Direction.equals(((Signallights)lightlist.get(i)).getDirection())) && (((Signallights)lightlist.get(i)).getLights().equals("3")))
		           {
		             lightary[validIndex((Integer.valueOf(((Signallights)lightlist.get(i)).getCode()).intValue() - deletecodenum - 1), i+1)] = "1";
		             break;
		           }
		         }
		       }
		     }
		 
		     if (Direction.equals("7")) {
		       int deletecodenum = 16;
		       if (Schemelight.charAt(0) == '1') {
		         for (int i = 0; i < lightlist.size(); i++) {
		        	 if(i>=8)break;
		           if ((Direction.equals(((Signallights)lightlist.get(i)).getDirection())) && (((Signallights)lightlist.get(i)).getLights().equals("6")))
		           {
		             lightary[validIndex((Integer.valueOf(((Signallights)lightlist.get(i)).getCode()).intValue() - deletecodenum - 1), i+1)] = "1";
		             break;
		           }
		         }
		       }
		       if (Schemelight.charAt(1) == '1') {
		         for (int i = 0; i < lightlist.size(); i++) {
		        	 if(i>=8)break;
		           if ((Direction.equals(((Signallights)lightlist.get(i)).getDirection())) && (((Signallights)lightlist.get(i)).getLights().equals("2")))
		           {
		             lightary[validIndex((Integer.valueOf(((Signallights)lightlist.get(i)).getCode()).intValue() - deletecodenum - 1), i+1)] = "1";
		             break;
		           }
		         }
		       }
		       if (Schemelight.charAt(2) == '1') {
		         for (int i = 0; i < lightlist.size(); i++) {
		        	 if(i>=8)break;
		           if ((Direction.equals(((Signallights)lightlist.get(i)).getDirection())) && (((Signallights)lightlist.get(i)).getLights().equals("1")))
		           {
		             lightary[validIndex((Integer.valueOf(((Signallights)lightlist.get(i)).getCode()).intValue() - deletecodenum - 1), i+1)] = "1";
		             break;
		           }
		         }
		       }
		       if (Schemelight.charAt(3) == '1') {
		         for (int i = 0; i < lightlist.size(); i++) {
		        	 if(i>=8)break;
		           if ((Direction.equals(((Signallights)lightlist.get(i)).getDirection())) && (((Signallights)lightlist.get(i)).getLights().equals("4")))
		           {
		             lightary[validIndex((Integer.valueOf(((Signallights)lightlist.get(i)).getCode()).intValue() - deletecodenum - 1), i+1)] = "1";
		             break;
		           }
		         }
		       }
		       if (Schemelight.charAt(4) == '1') {
		         for (int i = 0; i < lightlist.size(); i++) {
		        	 if(i>=8)break;
		           if ((Direction.equals(((Signallights)lightlist.get(i)).getDirection())) && (((Signallights)lightlist.get(i)).getLights().equals("5")))
		           {
		             lightary[validIndex((Integer.valueOf(((Signallights)lightlist.get(i)).getCode()).intValue() - deletecodenum - 1), i+1)] = "1";
		             break;
		           }
		         }
		       }
		       if (Schemelight.charAt(5) == '1') {
		         for (int i = 0; i < lightlist.size(); i++) {
		        	 if(i>=8)break;
		           if ((Direction.equals(((Signallights)lightlist.get(i)).getDirection())) && (((Signallights)lightlist.get(i)).getLights().equals("3")))
		           {
		             lightary[validIndex((Integer.valueOf(((Signallights)lightlist.get(i)).getCode()).intValue() - deletecodenum - 1), i+1)] = "1";
		             break;
		           }
		         }
		       }
		     }
		     if (Direction.equals("A")) {
		       int deletecodenum = 24;
		       if (Schemelight.charAt(0) == '1') {
		         for (int i = 0; i < lightlist.size(); i++) {
		        	 if(i>=8)break;
		           if ((Direction.equals(((Signallights)lightlist.get(i)).getDirection())) && (((Signallights)lightlist.get(i)).getLights().equals("6")))
		           {
		             lightary[validIndex((Integer.valueOf(((Signallights)lightlist.get(i)).getCode()).intValue() - deletecodenum - 1), i+1)] = "1";
		             break;
		           }
		         }
		       }
		       if (Schemelight.charAt(1) == '1') {
		         for (int i = 0; i < lightlist.size(); i++) {
		        	 if(i>=8)break;
		           if ((Direction.equals(((Signallights)lightlist.get(i)).getDirection())) && (((Signallights)lightlist.get(i)).getLights().equals("2")))
		           {
		             lightary[validIndex((Integer.valueOf(((Signallights)lightlist.get(i)).getCode()).intValue() - deletecodenum - 1), i+1)] = "1";
		             break;
		           }
		         }
		       }
		       if (Schemelight.charAt(2) == '1') {
		         for (int i = 0; i < lightlist.size(); i++) {
		        	 if(i>=8)break;
		           if ((Direction.equals(((Signallights)lightlist.get(i)).getDirection())) && (((Signallights)lightlist.get(i)).getLights().equals("1")))
		           {
		             lightary[validIndex((Integer.valueOf(((Signallights)lightlist.get(i)).getCode()).intValue() - deletecodenum - 1), i+1)] = "1";
		             break;
		           }
		         }
		       }
		       if (Schemelight.charAt(3) == '1') {
		         for (int i = 0; i < lightlist.size(); i++) {
		        	 if(i>=8)break;
		           if ((Direction.equals(((Signallights)lightlist.get(i)).getDirection())) && (((Signallights)lightlist.get(i)).getLights().equals("4")))
		           {
		             lightary[validIndex((Integer.valueOf(((Signallights)lightlist.get(i)).getCode()).intValue() - deletecodenum - 1), i+1)] = "1";
		             break;
		           }
		         }
		       }
		       if (Schemelight.charAt(4) == '1') {
		         for (int i = 0; i < lightlist.size(); i++) {
		        	 if(i>=8)break;
		           if ((Direction.equals(((Signallights)lightlist.get(i)).getDirection())) && (((Signallights)lightlist.get(i)).getLights().equals("5")))
		           {
		             lightary[validIndex((Integer.valueOf(((Signallights)lightlist.get(i)).getCode()).intValue() - deletecodenum - 1), i+1)] = "1";
		             break;
		           }
		         }
		       }
		       if (Schemelight.charAt(5) == '1') {
		         for (int i = 0; i < lightlist.size(); i++) {
		        	 if(i>=8)break;
		           if ((Direction.equals(((Signallights)lightlist.get(i)).getDirection())) && (((Signallights)lightlist.get(i)).getLights().equals("3")))
		           {
		             lightary[validIndex((Integer.valueOf(((Signallights)lightlist.get(i)).getCode()).intValue() - deletecodenum - 1), i+1)] = "1";
		             break;
		           }
		         }
		       }
		     }
		 
		     for (int i = 0; i < lightary.length; i++) {
		       light = light + lightary[i];
		     }
		     return light;
		   }
}
