package com.smp2.annuniatorService.toolsZX._5U;

import java.util.Iterator;
import java.util.List;
import java.util.Vector;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.smp.sysSet.domain.Signallights;
import com.smp.sysSet.domain.Signalscheme;
import com.smp.sysSet.domain.Signalstagetable;
import com.smp.sysSet.serviceImpl.SignallightsService;
import com.smp.sysSet.serviceImpl.SignalschemeService;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

import communicate.ownCommand.ownControlSchemeConfigurationEntry;
import communicate.ownCommand.ownControlSchemeConfigurationSetAnswer;
import communicate.ownCommand.ownSignalBaseInformationEntry;
import communicate.ownCommand.ownCmdSignalBaseInformation;
import communicate.ownCommand.ownCommandAnswerBase;
import communicate.ownCommand.ownCommandBase;

public class CMD_5U_008_ControlSchemeConfiguration_set extends RequestCmdOperationObject {
	public CMD_5U_008_ControlSchemeConfiguration_set(ownControlSchemeConfigurationEntry controlScheme)
    {
    	super("SetControlSchemeConfiguration",(byte)ownCommandBase.ownCommandType.SetUpAnswer.getIndex(),
    			(byte)ownCommandBase.ownOperationObject.ControlSchemeConfiguration.getIndex());
    	if (controlScheme.SchemeNo == 0) {
    		operationName = "AddControlSchemeConfiguration";
		}
    	ControlMode = controlScheme.ControlMode.getIndex() - (controlScheme.ControlMode.getIndex() > 7 ? 2 : 0);
    	SchemeNo = controlScheme.SchemeNo;
    	PhaseCount = controlScheme.PhaseCount();
    	
    	for (int i = 0; i < controlScheme.PhaseCount(); i++) {
            ownControlSchemeConfigurationEntry.ownPhaseConfiguration p = (ownControlSchemeConfigurationEntry.ownPhaseConfiguration)controlScheme.PhaseConfigurations.elementAt(i);
    
            PhaseItem_5U phaseItem = new PhaseItem_5U();
            
            phaseItem.GreenTime = p.PhaseGreenTime;//buffer.add(Integer.valueOf(p.PhaseGreenTime));
            phaseItem.GreenFlashTime = p.GreenFlashTime;//buffer.add(Integer.valueOf(p.GreenFlashTime));
    
            if ((controlScheme.ControlMode == ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.Sensing) 
            		|| (controlScheme.ControlMode == ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.AdaptiveControl) || 
            		(controlScheme.ControlMode == ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.LineCoordinationInduction)) {
            	phaseItem.MinimumGreen = p.MinimumGreen;//buffer.add(Integer.valueOf(p.MinimumGreen));
            	phaseItem.MaximumGreen = p.MaximumGreen;//buffer.add(Integer.valueOf(p.MaximumGreen));
            	phaseItem.InductionInterval = p.InductionInterval;//buffer.add(Integer.valueOf(p.InductionInterval));
            } else if (controlScheme.ControlMode == ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.LineCoordination) {
            	phaseItem.CoordinationPhase = p.CoordinationPhase ? 1 : 0;//buffer.add(Integer.valueOf(p.CoordinationPhase ? 1 : 0));
            	phaseItem.PhaseDifference = p.PhaseDifference;//buffer.add(Integer.valueOf(p.PhaseDifference));
            }
    
            phaseItem.YellowTime = p.YellowTime;//buffer.add(Integer.valueOf(p.YellowTime));
            phaseItem.YellowFlashTime = p.YellowFlashTime;//buffer.add(Integer.valueOf(p.YellowFlashTime));
            phaseItem.ExtinguishedYellow = p.ExtinguishedYellow;//buffer.add(Integer.valueOf(p.ExtinguishedYellow));
            phaseItem.RedTime = p.RedTime;//buffer.add(Integer.valueOf(p.RedTime));
    
            if (controlScheme.ControlMode == ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.LineCoordinationInduction) {
            	phaseItem.CoordinationPhase = p.CoordinationPhase ? 1 : 0;//buffer.add(Integer.valueOf(p.CoordinationPhase ? 1 : 0));
            	phaseItem.PhaseDifference = p.PhaseDifference;//buffer.add(Integer.valueOf(p.PhaseDifference));
            }
            if ((controlScheme.ControlMode == ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.Sensing)
            		|| (controlScheme.ControlMode == ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.AdaptiveControl) 
            		|| (controlScheme.ControlMode == ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.LineCoordinationInduction)) {
            	phaseItem.IsMainPhase = p.IsMainPhase ? 1 : 0;//buffer.add(Integer.valueOf(p.IsMainPhase ? 1 : 0));
            	phaseItem.StepPhaseAdjustment = p.StepPhaseAdjustment;//buffer.add(Integer.valueOf(p.StepPhaseAdjustment));
            	phaseItem.AccumulatedMaxFrequency = p.AccumulatedMaxFrequency;//buffer.add(Integer.valueOf(p.AccumulatedMaxFrequency));
            }
            phaseItem.PedestrianSlowTime = p.PedestrianSlowTime;//buffer.add(Integer.valueOf(p.PedestrianSlowTime));
            phaseItem.PedestrianEarlyTime = p.PedestrianEarlyTime;//buffer.add(Integer.valueOf(p.PedestrianEarlyTime));
            phaseItem.PedestrianGreenTime = p.PedestrianGreenTime;//buffer.add(Integer.valueOf(p.PedestrianGreenTime));
            phaseItem.PedestrianGreenFlashTime = p.PedestrianGreenFlashTime;//buffer.add(Integer.valueOf(p.PedestrianGreenFlashTime));
            //buffer.add(Integer.valueOf(p.NorthLightGroup.getValue()));
            //buffer.add(Integer.valueOf(p.EastLightGroup.getValue()));
            //buffer.add(Integer.valueOf(p.SouthLightGroup.getValue()));
            //buffer.add(Integer.valueOf(p.WestLightGroup.getValue()));
            phaseItem.PedestrianButtonActivated = p.PedestrianButtonActivated ? 1 : 0;//buffer.add(Integer.valueOf(p.PedestrianButtonActivated ? 1 : 0));
            //buffer.add(Integer.valueOf(p.NorthLightGroup2.getValue()));
            //buffer.add(Integer.valueOf(p.EastLightGroup2.getValue()));
            //buffer.add(Integer.valueOf(p.SouthLightGroup2.getValue()));
            //buffer.add(Integer.valueOf(p.WestLightGroup2.getValue()));
            
            for (int c=1;c<=8;c++)
            {
            	String color = "Red";
            	boolean ps1 = p.NorthLightGroup.getPassageStatus(c);
            	boolean ps2 = p.NorthLightGroup2.getPassageStatus(c);
            	if (!ps1 && !ps2) color = "Red";
                else if (!ps1 && ps2) color = "Off";
                else if (ps1 && !ps2) color = "Green";
                else if (ps1 && ps2) color = "YellowFlash";
            	switch (c) {
				case 1:{ phaseItem.LanePassage.North.Straight = color; break; }
				case 2:{ phaseItem.LanePassage.North.TurnLeft = color; break; }
				case 3:{ phaseItem.LanePassage.North.TurnRight = color; break; }
				case 4:{ phaseItem.LanePassage.North.Sidewalk = color; break; }
				case 5:{ phaseItem.LanePassage.North.NonMotorized = color; break; }
				case 6:{ phaseItem.LanePassage.North.TurnRound = color; break; }
				case 7:{ phaseItem.LanePassage.North.Extend1 = color; break; }
				case 8:{ phaseItem.LanePassage.North.Extend2 = color; break; }
				}
            }
            for (int c=1;c<=8;c++)
            {
            	String color = "Red";
            	boolean ps1 = p.EastLightGroup.getPassageStatus(c);
            	boolean ps2 = p.EastLightGroup2.getPassageStatus(c);
            	if (!ps1 && !ps2) color = "Red";
                else if (!ps1 && ps2) color = "Off";
                else if (ps1 && !ps2) color = "Green";
                else if (ps1 && ps2) color = "YellowFlash";
            	switch (c) {
				case 1:{ phaseItem.LanePassage.East.Straight = color; break; }
				case 2:{ phaseItem.LanePassage.East.TurnLeft = color; break; }
				case 3:{ phaseItem.LanePassage.East.TurnRight = color; break; }
				case 4:{ phaseItem.LanePassage.East.Sidewalk = color; break; }
				case 5:{ phaseItem.LanePassage.East.NonMotorized = color; break; }
				case 6:{ phaseItem.LanePassage.East.TurnRound = color; break; }
				case 7:{ phaseItem.LanePassage.East.Extend1 = color; break; }
				case 8:{ phaseItem.LanePassage.East.Extend2 = color; break; }
				}
            }
            for (int c=1;c<=8;c++)
            {
            	String color = "Red";
            	boolean ps1 = p.SouthLightGroup.getPassageStatus(c);
            	boolean ps2 = p.SouthLightGroup2.getPassageStatus(c);
            	if (!ps1 && !ps2) color = "Red";
                else if (!ps1 && ps2) color = "Off";
                else if (ps1 && !ps2) color = "Green";
                else if (ps1 && ps2) color = "YellowFlash";
            	switch (c) {
				case 1:{ phaseItem.LanePassage.South.Straight = color; break; }
				case 2:{ phaseItem.LanePassage.South.TurnLeft = color; break; }
				case 3:{ phaseItem.LanePassage.South.TurnRight = color; break; }
				case 4:{ phaseItem.LanePassage.South.Sidewalk = color; break; }
				case 5:{ phaseItem.LanePassage.South.NonMotorized = color; break; }
				case 6:{ phaseItem.LanePassage.South.TurnRound = color; break; }
				case 7:{ phaseItem.LanePassage.South.Extend1 = color; break; }
				case 8:{ phaseItem.LanePassage.South.Extend2 = color; break; }
				}
            }
            for (int c=1;c<=8;c++)
            {
            	String color = "Red";
            	boolean ps1 = p.WestLightGroup.getPassageStatus(c);
            	boolean ps2 = p.WestLightGroup2.getPassageStatus(c);
            	if (!ps1 && !ps2) color = "Red";
                else if (!ps1 && ps2) color = "Off";
                else if (ps1 && !ps2) color = "Green";
                else if (ps1 && ps2) color = "YellowFlash";
            	switch (c) {
				case 1:{ phaseItem.LanePassage.West.Straight = color; break; }
				case 2:{ phaseItem.LanePassage.West.TurnLeft = color; break; }
				case 3:{ phaseItem.LanePassage.West.TurnRight = color; break; }
				case 4:{ phaseItem.LanePassage.West.Sidewalk = color; break; }
				case 5:{ phaseItem.LanePassage.West.NonMotorized = color; break; }
				case 6:{ phaseItem.LanePassage.West.TurnRound = color; break; }
				case 7:{ phaseItem.LanePassage.West.Extend1 = color; break; }
				case 8:{ phaseItem.LanePassage.West.Extend2 = color; break; }
				}
            }
            PhaseList.add(phaseItem);
          }
    }
	public CMD_5U_008_ControlSchemeConfiguration_set(JSONObject params) {
    	super("SetControlSchemeConfiguration",(byte)ownCommandBase.ownCommandType.SetUpAnswer.getIndex(),
    			(byte)ownCommandBase.ownOperationObject.ControlSchemeConfiguration.getIndex());
	}
	
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		if(param==null) return null;
		JSONObject rtnmap = new JSONObject();
		JSONArray items = param.getJSONArray("SCHEMEIDARRAY");
		jsonobj2params(param);
		
		if(SchemeNo==-1) {	
			int result = 0;
			JSONArray resultarr = new JSONArray();
			for(int i=0;i<items.size();i++) {
				JSONObject item = items.getJSONObject(i);
				int schemeid = item.getIntValue("SCHEMEID");
				int ctrlmode = item.getIntValue("CTRLMODE");
				if(schemeid == 0) {
					operationName = "AddControlSchemeConfiguration";
				}
				ControlMode = ctrlmode;
				SchemeNo = schemeid;

				JSONObject rtnmap2 = wsClient.setCmdAnswer1_5U(this, signalIP, 1, 20000);
				//rtnmap.put(title, rtnmap2.getString("success"));
				if(rtnmap2.getString("success").equals("ok")) {
					if(result==0)result = 1;
					
				}
				resultarr.add(rtnmap2);
			}
			rtnmap.put("result", resultarr);
			if(result==1)rtnmap.put("success", "ok");
			else rtnmap.put("success", "");			
		}else {
			
			rtnmap = wsClient.setCmdAnswer1_5U(this, signalIP, 1, 20000);
		}
		//JSONObject rtnmap = this.entry2JsonObj(rtn);
		return rtnmap;
	}
	
	public JSONObject setDataNew(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		if(param==null) return null;
		JSONObject rtnmap = new JSONObject();
		JSONArray items = param.getJSONArray("SCHEMEIDARRAY");
		jsonobj2params_new(param);
		
		if(SchemeNo==-1) {	
			int result = 0;
			JSONArray resultarr = new JSONArray();
			for(int i=0;i<items.size();i++) {
				JSONObject item = items.getJSONObject(i);
				int schemeid = item.getIntValue("SCHEMEID");
				int ctrlmode = item.getIntValue("CTRLMODE");
				if(schemeid == 0) {
					operationName = "AddControlSchemeConfiguration";
				}
				ControlMode = ctrlmode;
				SchemeNo = schemeid;

				JSONObject rtnmap2 = wsClient.setCmdAnswer1_5U(this, signalIP, 1, 20000);
				//rtnmap.put(title, rtnmap2.getString("success"));
				if(rtnmap2.getString("success").equals("ok")) {
					if(result==0)result = 1;
					
				}
				resultarr.add(rtnmap2);
			}
			if(result==1)rtnmap.put("success", "ok");
			else rtnmap.put("success", "");			
		}else {
			JSONObject rtnmap2 = wsClient.setCmdAnswer1_5U(this, signalIP, 1, 20000);
			System.out.println(rtnmap2.toJSONString());
			if(rtnmap2.getString("success").equals("ok")) {
				rtnmap.put("success", "ok");
			}else {
				rtnmap.put("success", "");	
			}
			//rtnmap = wsClient.setCmdAnswer1_5U(this, signalIP, 1, 20000);
		}
		//JSONObject rtnmap = this.entry2JsonObj(rtn);
		return rtnmap;
	}
	
	public JSONObject setData2(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		if(param == null) return null;
		jsonobj2params(param);
		//ownControlSchemeConfigurationEntry entry = jsonObj2Entry(param, signalIP, wsClient);
		//entry2params(entry);
		JSONObject rtnmap = wsClient.setCmdAnswer1_5U(this, signalIP, 1, 20000);
		//JSONObject rtnmap = this.entry2JsonObj(rtn);
		return rtnmap;
	}
	protected boolean getLightStatus(String status, int index) {
		return status.substring(index, index+1).equals("1");
	}
	protected String getLightStatusStr(int num) {
		if(num == 0) return "Red";
		if(num == 1) return "Green";
		if(num == 2) return "Off";
		if(num == 3) return "YellowFlash";
		return "Red";
	}
	protected void setNorthLightStatus(JSONObject item, PhaseItem_5U phaseItem) {
		phaseItem.LanePassage.North.Straight = getLightStatusStr(item.getIntValue("go"));
		phaseItem.LanePassage.North.TurnLeft = getLightStatusStr(item.getIntValue("left"));
		phaseItem.LanePassage.North.TurnRight = getLightStatusStr(item.getIntValue("right"));
		phaseItem.LanePassage.North.Sidewalk = getLightStatusStr(item.getIntValue("person1"));
		phaseItem.LanePassage.North.NonMotorized = getLightStatusStr(item.getIntValue("bicycle"));
		phaseItem.LanePassage.North.TurnRound = getLightStatusStr(item.getIntValue("turnback"));
		phaseItem.LanePassage.North.Extend1 = getLightStatusStr(item.getIntValue("person2"));
		phaseItem.LanePassage.North.Extend2 = getLightStatusStr(item.getIntValue("extend"));
	}
	protected void setEastLightStatus(JSONObject item, PhaseItem_5U phaseItem) {
		phaseItem.LanePassage.East.Straight = getLightStatusStr(item.getIntValue("go"));
		phaseItem.LanePassage.East.TurnLeft = getLightStatusStr(item.getIntValue("left"));
		phaseItem.LanePassage.East.TurnRight = getLightStatusStr(item.getIntValue("right"));
		phaseItem.LanePassage.East.Sidewalk = getLightStatusStr(item.getIntValue("person1"));
		phaseItem.LanePassage.East.NonMotorized = getLightStatusStr(item.getIntValue("bicycle"));
		phaseItem.LanePassage.East.TurnRound = getLightStatusStr(item.getIntValue("turnback"));
		phaseItem.LanePassage.East.Extend1 = getLightStatusStr(item.getIntValue("person2"));
		phaseItem.LanePassage.East.Extend2 = getLightStatusStr(item.getIntValue("extend"));
	}
	protected void setSouthLightStatus(JSONObject item, PhaseItem_5U phaseItem) {
		phaseItem.LanePassage.South.Straight = getLightStatusStr(item.getIntValue("go"));
		phaseItem.LanePassage.South.TurnLeft = getLightStatusStr(item.getIntValue("left"));
		phaseItem.LanePassage.South.TurnRight = getLightStatusStr(item.getIntValue("right"));
		phaseItem.LanePassage.South.Sidewalk = getLightStatusStr(item.getIntValue("person1"));
		phaseItem.LanePassage.South.NonMotorized = getLightStatusStr(item.getIntValue("bicycle"));
		phaseItem.LanePassage.South.TurnRound = getLightStatusStr(item.getIntValue("turnback"));
		phaseItem.LanePassage.South.Extend1 = getLightStatusStr(item.getIntValue("person2"));
		phaseItem.LanePassage.South.Extend2 = getLightStatusStr(item.getIntValue("extend"));
	}
	protected void setWestLightStatus(JSONObject item, PhaseItem_5U phaseItem) {
		phaseItem.LanePassage.West.Straight = getLightStatusStr(item.getIntValue("go"));
		phaseItem.LanePassage.West.TurnLeft = getLightStatusStr(item.getIntValue("left"));
		phaseItem.LanePassage.West.TurnRight = getLightStatusStr(item.getIntValue("right"));
		phaseItem.LanePassage.West.Sidewalk = getLightStatusStr(item.getIntValue("person1"));
		phaseItem.LanePassage.West.NonMotorized = getLightStatusStr(item.getIntValue("bicycle"));
		phaseItem.LanePassage.West.TurnRound = getLightStatusStr(item.getIntValue("turnback"));
		phaseItem.LanePassage.West.Extend1 = getLightStatusStr(item.getIntValue("person2"));
		phaseItem.LanePassage.West.Extend2 = getLightStatusStr(item.getIntValue("extend"));
	}
	protected void setNorthLightStatus2(JSONObject item, PhaseItem_5U phaseItem) {
		phaseItem.LanePassage.North.Straight = item.getString("go");
		phaseItem.LanePassage.North.TurnLeft = item.getString("left");
		phaseItem.LanePassage.North.TurnRight = item.getString("right");
		phaseItem.LanePassage.North.Sidewalk = item.getString("person1");
		phaseItem.LanePassage.North.NonMotorized = item.getString("bicycle");
		phaseItem.LanePassage.North.TurnRound = item.getString("turnback");
		phaseItem.LanePassage.North.Extend1 = item.getString("person2");
		phaseItem.LanePassage.North.Extend2 = item.getString("extend");
	}
	protected void setEastLightStatus2(JSONObject item, PhaseItem_5U phaseItem) {
		phaseItem.LanePassage.East.Straight = item.getString("go");
		phaseItem.LanePassage.East.TurnLeft = item.getString("left");
		phaseItem.LanePassage.East.TurnRight = item.getString("right");
		phaseItem.LanePassage.East.Sidewalk = item.getString("person1");
		phaseItem.LanePassage.East.NonMotorized = item.getString("bicycle");
		phaseItem.LanePassage.East.TurnRound = item.getString("turnback");
		phaseItem.LanePassage.East.Extend1 = item.getString("person2");
		phaseItem.LanePassage.East.Extend2 = item.getString("extend");
	}
	protected void setSouthLightStatus2(JSONObject item, PhaseItem_5U phaseItem) {
		phaseItem.LanePassage.South.Straight = item.getString("go");
		phaseItem.LanePassage.South.TurnLeft = item.getString("left");
		phaseItem.LanePassage.South.TurnRight = item.getString("right");
		phaseItem.LanePassage.South.Sidewalk = item.getString("person1");
		phaseItem.LanePassage.South.NonMotorized = item.getString("bicycle");
		phaseItem.LanePassage.South.TurnRound = item.getString("turnback");
		phaseItem.LanePassage.South.Extend1 = item.getString("person2");
		phaseItem.LanePassage.South.Extend2 = item.getString("extend");
	}
	protected void setWestLightStatus2(JSONObject item, PhaseItem_5U phaseItem) {
		phaseItem.LanePassage.West.Straight = item.getString("go");
		phaseItem.LanePassage.West.TurnLeft = item.getString("left");
		phaseItem.LanePassage.West.TurnRight = item.getString("right");
		phaseItem.LanePassage.West.Sidewalk = item.getString("person1");
		phaseItem.LanePassage.West.NonMotorized = item.getString("bicycle");
		phaseItem.LanePassage.West.TurnRound = item.getString("turnback");
		phaseItem.LanePassage.West.Extend1 = item.getString("person2");
		phaseItem.LanePassage.West.Extend2 = item.getString("extend");
	}	
	protected void jsonobj2params_new(JSONObject param) {
		int schemeid = param.getIntValue("SCHEMEID");
		int ctrlmode = param.getIntValue("CTRLMODE");
		if(schemeid == 0) {
			operationName = "AddControlSchemeConfiguration";
		}
		PhaseList.clear();
		JSONArray array = param.getJSONArray("signalscheme");
		ControlMode = ctrlmode;
		SchemeNo = schemeid;
		PhaseCount = array.size();
		for(int i=0;i<array.size();i++) {
			JSONObject obj = array.getJSONObject(i);
			PhaseItem_5U phaseItem = new PhaseItem_5U();
            phaseItem.GreenTime = obj.getIntValue("greentime");
            phaseItem.GreenFlashTime = obj.getIntValue("greenflashtime");
        	phaseItem.MinimumGreen = obj.getIntValue("mingreen");
        	phaseItem.MaximumGreen = obj.getIntValue("maxgreen");
        	phaseItem.InductionInterval = obj.getIntValue("senseinterval");
        	phaseItem.CoordinationPhase = obj.getIntValue("iscoor");
        	phaseItem.PhaseDifference = obj.getIntValue("coortime");
        	
            phaseItem.YellowTime = obj.getIntValue("yellowtime");
            phaseItem.YellowFlashTime = obj.getIntValue("yellowflashtime");
            phaseItem.ExtinguishedYellow = obj.getIntValue("redyellowHintTime");
            phaseItem.NoCar_TimeInterval = obj.getIntValue("noCarTimeInterval");
            phaseItem.RedTime = obj.getIntValue("allredtime");
            
        	phaseItem.IsMainPhase = obj.getIntValue("isMain");
        	phaseItem.StepPhaseAdjustment = obj.getIntValue("phaseAdjustStep");
        	phaseItem.AccumulatedMaxFrequency = obj.getIntValue("maxcount");
        	
            phaseItem.PedestrianSlowTime = obj.getIntValue("peddalay");
            phaseItem.PedestrianEarlyTime = obj.getIntValue("pedearlyend");
            phaseItem.PedestrianGreenTime = obj.getIntValue("pedgreen");
            phaseItem.PedestrianGreenFlashTime = obj.getIntValue("pedgreenflash");
            phaseItem.PedestrianButtonActivated = obj.getIntValue("personbutton");
            
            setNorthLightStatus2(obj.getJSONObject("lightstatus").getJSONObject("north"), phaseItem);
            setEastLightStatus2(obj.getJSONObject("lightstatus").getJSONObject("east"), phaseItem);
            setSouthLightStatus2(obj.getJSONObject("lightstatus").getJSONObject("south"), phaseItem);
            setWestLightStatus2(obj.getJSONObject("lightstatus").getJSONObject("west"), phaseItem);
            PhaseList.add(phaseItem);
		}
	}
	protected void jsonobj2params(JSONObject param) {
		int schemeid = param.getIntValue("SCHEMEID");
		int ctrlmode = param.getIntValue("CTRLMODE");
		if(schemeid == 0) {
			operationName = "AddControlSchemeConfiguration";
		}
		PhaseList.clear();
		JSONArray array = param.getJSONArray("signalscheme");
		ControlMode = ctrlmode;
		SchemeNo = schemeid;
		PhaseCount = array.size();
		for(int i=0;i<array.size();i++) {
			JSONObject obj = array.getJSONObject(i);
			PhaseItem_5U phaseItem = new PhaseItem_5U();
            phaseItem.GreenTime = obj.getIntValue("greentime");
            phaseItem.GreenFlashTime = obj.getIntValue("greenflashtime");
        	phaseItem.MinimumGreen = obj.getIntValue("mingreen");
        	phaseItem.MaximumGreen = obj.getIntValue("maxgreen");
        	phaseItem.InductionInterval = obj.getIntValue("senseinterval");
        	phaseItem.CoordinationPhase = obj.getIntValue("iscoor");
        	phaseItem.PhaseDifference = obj.getIntValue("coortime");
        	
            phaseItem.YellowTime = obj.getIntValue("yellowtime");
            phaseItem.YellowFlashTime = obj.getIntValue("yellowflashtime");
            phaseItem.ExtinguishedYellow = obj.getIntValue("redyellowHintTime");
            phaseItem.NoCar_TimeInterval = obj.getIntValue("noCarTimeInterval");
            phaseItem.RedTime = obj.getIntValue("allredtime");
            
        	phaseItem.IsMainPhase = obj.getIntValue("isMain");
        	phaseItem.StepPhaseAdjustment = obj.getIntValue("phaseAdjustStep");
        	phaseItem.AccumulatedMaxFrequency = obj.getIntValue("maxcount");
        	
            phaseItem.PedestrianSlowTime = obj.getIntValue("peddalay");
            phaseItem.PedestrianEarlyTime = obj.getIntValue("pedearlyend");
            phaseItem.PedestrianGreenTime = obj.getIntValue("pedgreen");
            phaseItem.PedestrianGreenFlashTime = obj.getIntValue("pedgreenflash");
            phaseItem.PedestrianButtonActivated = obj.getIntValue("personbutton");
            
            String nlight = obj.getString("nlight");
            for (int c=1;c<=8;c++)
            {
            	String color = "Red";
            	boolean ps1 = getLightStatus(nlight, c-1);
            	boolean ps2 = getLightStatus(nlight, c-1+8);
            	if (!ps1 && !ps2) color = "Red";
                else if (!ps1 && ps2) color = "Off";
                else if (ps1 && !ps2) color = "Green";
                else if (ps1 && ps2) color = "YellowFlash";
            	switch (c) {
				case 1:{ phaseItem.LanePassage.North.Straight = color; break; }
				case 2:{ phaseItem.LanePassage.North.TurnLeft = color; break; }
				case 3:{ phaseItem.LanePassage.North.TurnRight = color; break; }
				case 4:{ phaseItem.LanePassage.North.Sidewalk = color; break; }
				case 5:{ phaseItem.LanePassage.North.NonMotorized = color; break; }
				case 6:{ phaseItem.LanePassage.North.TurnRound = color; break; }
				case 7:{ phaseItem.LanePassage.North.Extend1 = color; break; }
				case 8:{ phaseItem.LanePassage.North.Extend2 = color; break; }
				}
            }
            String elight = obj.getString("elight");
            for (int c=1;c<=8;c++)
            {
            	String color = "Red";
            	boolean ps1 = getLightStatus(elight, c-1);
            	boolean ps2 = getLightStatus(elight, c-1+8);
            	if (!ps1 && !ps2) color = "Red";
                else if (!ps1 && ps2) color = "Off";
                else if (ps1 && !ps2) color = "Green";
                else if (ps1 && ps2) color = "YellowFlash";
            	switch (c) {
				case 1:{ phaseItem.LanePassage.East.Straight = color; break; }
				case 2:{ phaseItem.LanePassage.East.TurnLeft = color; break; }
				case 3:{ phaseItem.LanePassage.East.TurnRight = color; break; }
				case 4:{ phaseItem.LanePassage.East.Sidewalk = color; break; }
				case 5:{ phaseItem.LanePassage.East.NonMotorized = color; break; }
				case 6:{ phaseItem.LanePassage.East.TurnRound = color; break; }
				case 7:{ phaseItem.LanePassage.East.Extend1 = color; break; }
				case 8:{ phaseItem.LanePassage.East.Extend2 = color; break; }
				}
            }
            String slight = obj.getString("slight");
            for (int c=1;c<=8;c++)
            {
            	String color = "Red";
            	boolean ps1 = getLightStatus(slight, c-1);
            	boolean ps2 = getLightStatus(slight, c-1+8);
            	if (!ps1 && !ps2) color = "Red";
                else if (!ps1 && ps2) color = "Off";
                else if (ps1 && !ps2) color = "Green";
                else if (ps1 && ps2) color = "YellowFlash";
            	switch (c) {
				case 1:{ phaseItem.LanePassage.South.Straight = color; break; }
				case 2:{ phaseItem.LanePassage.South.TurnLeft = color; break; }
				case 3:{ phaseItem.LanePassage.South.TurnRight = color; break; }
				case 4:{ phaseItem.LanePassage.South.Sidewalk = color; break; }
				case 5:{ phaseItem.LanePassage.South.NonMotorized = color; break; }
				case 6:{ phaseItem.LanePassage.South.TurnRound = color; break; }
				case 7:{ phaseItem.LanePassage.South.Extend1 = color; break; }
				case 8:{ phaseItem.LanePassage.South.Extend2 = color; break; }
				}
            }
            String wlight = obj.getString("wlight");
            for (int c=1;c<=8;c++)
            {
            	String color = "Red";
            	boolean ps1 = getLightStatus(wlight, c-1);
            	boolean ps2 = getLightStatus(wlight, c-1+8);
            	if (!ps1 && !ps2) color = "Red";
                else if (!ps1 && ps2) color = "Off";
                else if (ps1 && !ps2) color = "Green";
                else if (ps1 && ps2) color = "YellowFlash";
            	switch (c) {
				case 1:{ phaseItem.LanePassage.West.Straight = color; break; }
				case 2:{ phaseItem.LanePassage.West.TurnLeft = color; break; }
				case 3:{ phaseItem.LanePassage.West.TurnRight = color; break; }
				case 4:{ phaseItem.LanePassage.West.Sidewalk = color; break; }
				case 5:{ phaseItem.LanePassage.West.NonMotorized = color; break; }
				case 6:{ phaseItem.LanePassage.West.TurnRound = color; break; }
				case 7:{ phaseItem.LanePassage.West.Extend1 = color; break; }
				case 8:{ phaseItem.LanePassage.West.Extend2 = color; break; }
				}
            }
            PhaseList.add(phaseItem);
		}
	}
	protected void entry2params(ownControlSchemeConfigurationEntry controlScheme) {
    	if (controlScheme.SchemeNo == 0) {
    		operationName = "AddControlSchemeConfiguration";
		}
    	ControlMode = controlScheme.ControlMode.getIndex() - (controlScheme.ControlMode.getIndex() > 7 ? 2 : 0);
    	SchemeNo = controlScheme.SchemeNo;
    	PhaseCount = controlScheme.PhaseCount();
    	
    	for (int i = 0; i < controlScheme.PhaseCount(); i++) {
            ownControlSchemeConfigurationEntry.ownPhaseConfiguration p = (ownControlSchemeConfigurationEntry.ownPhaseConfiguration)controlScheme.PhaseConfigurations.elementAt(i);
    
            PhaseItem_5U phaseItem = new PhaseItem_5U();
            
            phaseItem.GreenTime = p.PhaseGreenTime;//buffer.add(Integer.valueOf(p.PhaseGreenTime));
            phaseItem.GreenFlashTime = p.GreenFlashTime;//buffer.add(Integer.valueOf(p.GreenFlashTime));
    
            if ((controlScheme.ControlMode == ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.Sensing) 
            		|| (controlScheme.ControlMode == ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.AdaptiveControl) || 
            		(controlScheme.ControlMode == ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.LineCoordinationInduction)) {
            	phaseItem.MinimumGreen = p.MinimumGreen;//buffer.add(Integer.valueOf(p.MinimumGreen));
            	phaseItem.MaximumGreen = p.MaximumGreen;//buffer.add(Integer.valueOf(p.MaximumGreen));
            	phaseItem.InductionInterval = p.InductionInterval;//buffer.add(Integer.valueOf(p.InductionInterval));
            } else if (controlScheme.ControlMode == ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.LineCoordination) {
            	phaseItem.CoordinationPhase = p.CoordinationPhase ? 1 : 0;//buffer.add(Integer.valueOf(p.CoordinationPhase ? 1 : 0));
            	phaseItem.PhaseDifference = p.PhaseDifference;//buffer.add(Integer.valueOf(p.PhaseDifference));
            }
    
            phaseItem.YellowTime = p.YellowTime;//buffer.add(Integer.valueOf(p.YellowTime));
            phaseItem.YellowFlashTime = p.YellowFlashTime;//buffer.add(Integer.valueOf(p.YellowFlashTime));
            phaseItem.ExtinguishedYellow = p.ExtinguishedYellow;//buffer.add(Integer.valueOf(p.ExtinguishedYellow));
            phaseItem.RedTime = p.RedTime;//buffer.add(Integer.valueOf(p.RedTime));
    
            if (controlScheme.ControlMode == ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.LineCoordinationInduction) {
            	phaseItem.CoordinationPhase = p.CoordinationPhase ? 1 : 0;//buffer.add(Integer.valueOf(p.CoordinationPhase ? 1 : 0));
            	phaseItem.PhaseDifference = p.PhaseDifference;//buffer.add(Integer.valueOf(p.PhaseDifference));
            }
            if ((controlScheme.ControlMode == ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.Sensing)
            		|| (controlScheme.ControlMode == ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.AdaptiveControl) 
            		|| (controlScheme.ControlMode == ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.LineCoordinationInduction)) {
            	phaseItem.IsMainPhase = p.IsMainPhase ? 1 : 0;//buffer.add(Integer.valueOf(p.IsMainPhase ? 1 : 0));
            	phaseItem.StepPhaseAdjustment = p.StepPhaseAdjustment;//buffer.add(Integer.valueOf(p.StepPhaseAdjustment));
            	phaseItem.AccumulatedMaxFrequency = p.AccumulatedMaxFrequency;//buffer.add(Integer.valueOf(p.AccumulatedMaxFrequency));
            }
            phaseItem.PedestrianSlowTime = p.PedestrianSlowTime;//buffer.add(Integer.valueOf(p.PedestrianSlowTime));
            phaseItem.PedestrianEarlyTime = p.PedestrianEarlyTime;//buffer.add(Integer.valueOf(p.PedestrianEarlyTime));
            phaseItem.PedestrianGreenTime = p.PedestrianGreenTime;//buffer.add(Integer.valueOf(p.PedestrianGreenTime));
            phaseItem.PedestrianGreenFlashTime = p.PedestrianGreenFlashTime;//buffer.add(Integer.valueOf(p.PedestrianGreenFlashTime));
            //buffer.add(Integer.valueOf(p.NorthLightGroup.getValue()));
            //buffer.add(Integer.valueOf(p.EastLightGroup.getValue()));
            //buffer.add(Integer.valueOf(p.SouthLightGroup.getValue()));
            //buffer.add(Integer.valueOf(p.WestLightGroup.getValue()));
            phaseItem.PedestrianButtonActivated = p.PedestrianButtonActivated ? 1 : 0;//buffer.add(Integer.valueOf(p.PedestrianButtonActivated ? 1 : 0));
            //buffer.add(Integer.valueOf(p.NorthLightGroup2.getValue()));
            //buffer.add(Integer.valueOf(p.EastLightGroup2.getValue()));
            //buffer.add(Integer.valueOf(p.SouthLightGroup2.getValue()));
            //buffer.add(Integer.valueOf(p.WestLightGroup2.getValue()));
            
            for (int c=1;c<=8;c++)
            {
            	String color = "Red";
            	boolean ps1 = p.NorthLightGroup.getPassageStatus(c);
            	boolean ps2 = p.NorthLightGroup2.getPassageStatus(c);
            	if (!ps1 && !ps2) color = "Red";
                else if (!ps1 && ps2) color = "Off";
                else if (ps1 && !ps2) color = "Green";
                else if (ps1 && ps2) color = "YellowFlash";
            	switch (c) {
				case 1:{ phaseItem.LanePassage.North.Straight = color; break; }
				case 2:{ phaseItem.LanePassage.North.TurnLeft = color; break; }
				case 3:{ phaseItem.LanePassage.North.TurnRight = color; break; }
				case 4:{ phaseItem.LanePassage.North.Sidewalk = color; break; }
				case 5:{ phaseItem.LanePassage.North.NonMotorized = color; break; }
				case 6:{ phaseItem.LanePassage.North.TurnRound = color; break; }
				case 7:{ phaseItem.LanePassage.North.Extend1 = color; break; }
				case 8:{ phaseItem.LanePassage.North.Extend2 = color; break; }
				}
            }
            for (int c=1;c<=8;c++)
            {
            	String color = "Red";
            	boolean ps1 = p.EastLightGroup.getPassageStatus(c);
            	boolean ps2 = p.EastLightGroup2.getPassageStatus(c);
            	if (!ps1 && !ps2) color = "Red";
                else if (!ps1 && ps2) color = "Off";
                else if (ps1 && !ps2) color = "Green";
                else if (ps1 && ps2) color = "YellowFlash";
            	switch (c) {
				case 1:{ phaseItem.LanePassage.East.Straight = color; break; }
				case 2:{ phaseItem.LanePassage.East.TurnLeft = color; break; }
				case 3:{ phaseItem.LanePassage.East.TurnRight = color; break; }
				case 4:{ phaseItem.LanePassage.East.Sidewalk = color; break; }
				case 5:{ phaseItem.LanePassage.East.NonMotorized = color; break; }
				case 6:{ phaseItem.LanePassage.East.TurnRound = color; break; }
				case 7:{ phaseItem.LanePassage.East.Extend1 = color; break; }
				case 8:{ phaseItem.LanePassage.East.Extend2 = color; break; }
				}
            }
            for (int c=1;c<=8;c++)
            {
            	String color = "Red";
            	boolean ps1 = p.SouthLightGroup.getPassageStatus(c);
            	boolean ps2 = p.SouthLightGroup2.getPassageStatus(c);
            	if (!ps1 && !ps2) color = "Red";
                else if (!ps1 && ps2) color = "Off";
                else if (ps1 && !ps2) color = "Green";
                else if (ps1 && ps2) color = "YellowFlash";
            	switch (c) {
				case 1:{ phaseItem.LanePassage.South.Straight = color; break; }
				case 2:{ phaseItem.LanePassage.South.TurnLeft = color; break; }
				case 3:{ phaseItem.LanePassage.South.TurnRight = color; break; }
				case 4:{ phaseItem.LanePassage.South.Sidewalk = color; break; }
				case 5:{ phaseItem.LanePassage.South.NonMotorized = color; break; }
				case 6:{ phaseItem.LanePassage.South.TurnRound = color; break; }
				case 7:{ phaseItem.LanePassage.South.Extend1 = color; break; }
				case 8:{ phaseItem.LanePassage.South.Extend2 = color; break; }
				}
            }
            for (int c=1;c<=8;c++)
            {
            	String color = "Red";
            	boolean ps1 = p.WestLightGroup.getPassageStatus(c);
            	boolean ps2 = p.WestLightGroup2.getPassageStatus(c);
            	if (!ps1 && !ps2) color = "Red";
                else if (!ps1 && ps2) color = "Off";
                else if (ps1 && !ps2) color = "Green";
                else if (ps1 && ps2) color = "YellowFlash";
            	switch (c) {
				case 1:{ phaseItem.LanePassage.West.Straight = color; break; }
				case 2:{ phaseItem.LanePassage.West.TurnLeft = color; break; }
				case 3:{ phaseItem.LanePassage.West.TurnRight = color; break; }
				case 4:{ phaseItem.LanePassage.West.Sidewalk = color; break; }
				case 5:{ phaseItem.LanePassage.West.NonMotorized = color; break; }
				case 6:{ phaseItem.LanePassage.West.TurnRound = color; break; }
				case 7:{ phaseItem.LanePassage.West.Extend1 = color; break; }
				case 8:{ phaseItem.LanePassage.West.Extend2 = color; break; }
				}
            }
            PhaseList.add(phaseItem);
          }
	}
	public ownControlSchemeConfigurationEntry jsonObj2Entry(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception {	
		   int schemeid = param.getIntValue("SCHEMEID");
		   int id = param.getIntValue("SIGID");
	 
		   List lightlist = new SignallightsService().FindBySingalId(Integer.valueOf(id));
		   Signalscheme signalscheme = new SignalschemeService().FindById(Integer.valueOf(schemeid));
		   Integer inumber = Integer.valueOf(0);
	 
		   int[] schemecount = new int[6];
	 
		   CMD_5U_001_SignalBaseInformation_get prtn = new CMD_5U_001_SignalBaseInformation_get();
		   JSONObject jsonobj = prtn.setData(null, signalIP, wsClient);
		   if (prtn!=null) 
		   {
			   schemecount[0] = jsonobj.getIntValue("configuredTimingSchemeCount");
			   schemecount[1] = jsonobj.getIntValue("configuredInductionSchemeCount");
			   schemecount[2] = jsonobj.getIntValue("configuredCoordinationSchemeCount");
			   schemecount[3] = jsonobj.getIntValue("configuredAreaCoordinationSchemeCount");
			   schemecount[4] = jsonobj.getIntValue("configuredAdaptiveSchemeCount");
			   schemecount[5] = jsonobj.getIntValue("configuredCoordinationInductionSchemeCount");
		   }
	 
		   Integer SchemeNo = Integer.valueOf(signalscheme.getSchemeno() == null ? 0 : signalscheme.getSchemeno().intValue());
		   if (signalscheme.getHaswrite().equals("2")) 
		   {
			   SchemeNo = Integer.valueOf(0);
		   }
		   ownControlSchemeConfigurationEntry ControlSchemeConfiguration = new ownControlSchemeConfigurationEntry();
		   int mode = signalscheme.getControlmode().intValue();
		   ownControlSchemeConfigurationEntry.ownControlSchemeControlMode QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.IndexOf(0);
		   if (mode == 1) 
		   {
			   QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.Timing;
			   ControlSchemeConfiguration.SchemeNo = (SchemeNo.intValue() > schemecount[0] ? 0 : SchemeNo.intValue());
		   } 
		   else if (mode == 2) 
		   {
			   QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.Sensing;
			   ControlSchemeConfiguration.SchemeNo = (SchemeNo.intValue() > schemecount[1] ? 0 : SchemeNo.intValue());
		   } 
		   else if (mode == 3) 
		   {
			   QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.LineCoordination;
			   ControlSchemeConfiguration.SchemeNo = (SchemeNo.intValue() > schemecount[2] ? 0 : SchemeNo.intValue());
		   } 
		   else if (mode == 4) 
		   {
			   QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.RegionalCoordination;
			   ControlSchemeConfiguration.SchemeNo = (SchemeNo.intValue() > schemecount[3] ? 0 : SchemeNo.intValue());
		   } 
		   else if (mode == 5) 
		   {
			   QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.AdaptiveControl;
			   ControlSchemeConfiguration.SchemeNo = (SchemeNo.intValue() > schemecount[4] ? 0 : SchemeNo.intValue());
		   } 
		   else if (mode == 6) 
		   {
			   QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.LineCoordinationInduction;
			   ControlSchemeConfiguration.SchemeNo = (SchemeNo.intValue() > schemecount[5] ? 0 : SchemeNo.intValue());
		   }
		   ControlSchemeConfiguration.ControlMode = QueryMode;
	 
		   if ((signalscheme.getavailable().equals("1")) && (!signalscheme.getSignalstagetables().isEmpty())) 
		   {
			   for (Iterator iter = signalscheme.getSignalstagetables().iterator(); iter.hasNext(); ) 
			   {
				   Signalstagetable jsonObject = (Signalstagetable)iter.next();
				   ownControlSchemeConfigurationEntry.ownPhaseConfiguration e = ControlSchemeConfiguration.NewPhaseConfiguration();
	 
				   if (jsonObject.getGreentime() != null) 
				   {
					   e.PhaseGreenTime = jsonObject.getGreentime().intValue();
				   }
	 
				   if (jsonObject.getMingreen() != null) 
				   {
					   e.MinimumGreen = jsonObject.getMingreen().intValue();
				   }
				   if (jsonObject.getMaxgreen() != null) 
				   {
					   e.MaximumGreen = jsonObject.getMaxgreen().intValue();
				   }
				   if (jsonObject.getSenseinterval() != null) 
				   {
					   e.InductionInterval = jsonObject.getSenseinterval().intValue();
				   }
	 
				   if (jsonObject.getIscoor() != null) 
				   {
					   e.CoordinationPhase = jsonObject.getIscoor().equals("1");
					   e.PhaseDifference = (jsonObject.getCoortime() == null ? 0 : jsonObject.getCoortime().intValue());
				   }
	 
				   if (jsonObject.getYellowtime() != null) 
				   {
					   e.YellowTime = jsonObject.getYellowtime().intValue();
				   }
				   if (jsonObject.getGreenflashtime() != null) 
				   {
					   e.GreenFlashTime = jsonObject.getGreenflashtime().intValue();
				   }
				   if (jsonObject.getYellowFlashTime() != null) 
				   {
					   e.YellowFlashTime = jsonObject.getYellowFlashTime().intValue();
				   }
				   if (jsonObject.getRedyellowHintTime() != null) 
				   {
					   e.ExtinguishedYellow = jsonObject.getGreenflashtime().intValue();
				   }
				   if (jsonObject.getAllredtime() != null) 
				   {
					   e.RedTime = jsonObject.getAllredtime().intValue();
				   }
				   if (jsonObject.getPedgreen() != null) 
				   {
					   e.PedestrianGreenTime = jsonObject.getPedgreen().intValue();
				   }
				   if (jsonObject.getPedgreenflash() != null) 
				   {
					   e.PedestrianGreenFlashTime = jsonObject.getPedgreenflash().intValue();
				   }
				   if (jsonObject.getPeddalay() != null) 
				   {
					   e.PedestrianEarlyTime = jsonObject.getPeddalay().intValue();
				   }
				   if (jsonObject.getPedearlyend() != null) 
				   {
					   e.PedestrianSlowTime = jsonObject.getPedearlyend().intValue();
				   }
				   if (jsonObject.getPersonbutton() != null) e.PedestrianButtonActivated = (jsonObject.getPersonbutton().equals("1"));
				   else { e.PedestrianButtonActivated = false;}
				   if (jsonObject.getRedyellowHintTime() != null) {e.ExtinguishedYellow = jsonObject.getRedyellowHintTime().intValue();}
				   if (jsonObject.getIsMain() != null) e.IsMainPhase = (jsonObject.getIsMain().equals("1"));
				   else {e.IsMainPhase = false;}
				   if (jsonObject.getPhaseAdjustStep() != null) 
				   {
					   e.StepPhaseAdjustment = jsonObject.getPhaseAdjustStep().intValue();
				   }
				   if (jsonObject.getMaxcount() != null) 
				   {
					   e.AccumulatedMaxFrequency = jsonObject.getMaxcount().intValue();
				   }
	 
				   String light = TranslatorDBToSignal(jsonObject.getNlight(), lightlist, "1");
				   if (jsonObject.getNlight() != null)
				   {
					   e.NorthLightGroup.setPassageStgatus(1, light.substring(0, 1).equals("1"));
					   e.NorthLightGroup.setPassageStgatus(2, light.substring(1, 2).equals("1"));
					   e.NorthLightGroup.setPassageStgatus(3, light.substring(2, 3).equals("1"));
					   e.NorthLightGroup.setPassageStgatus(4, light.substring(3, 4).equals("1"));
					   e.NorthLightGroup.setPassageStgatus(5, light.substring(4, 5).equals("1"));
					   e.NorthLightGroup.setPassageStgatus(6, light.substring(5, 6).equals("1"));
					   e.NorthLightGroup.setPassageStgatus(7, light.substring(6, 7).equals("1"));
					   e.NorthLightGroup.setPassageStgatus(8, light.substring(7, 8).equals("1"));
					   
					   e.NorthLightGroup2.setPassageStgatus(1, light.substring(8, 9).equals("1"));
					   e.NorthLightGroup2.setPassageStgatus(2, light.substring(9, 10).equals("1"));
					   e.NorthLightGroup2.setPassageStgatus(3, light.substring(10, 11).equals("1"));
					   e.NorthLightGroup2.setPassageStgatus(4, light.substring(11, 12).equals("1"));
					   e.NorthLightGroup2.setPassageStgatus(5, light.substring(12, 13).equals("1"));
					   e.NorthLightGroup2.setPassageStgatus(6, light.substring(13, 14).equals("1"));
					   e.NorthLightGroup2.setPassageStgatus(7, light.substring(14, 15).equals("1"));
					   e.NorthLightGroup2.setPassageStgatus(8, light.substring(15, 16).equals("1"));
				   }
	 
				   light = TranslatorDBToSignal(jsonObject.getElight(), lightlist, "4");
				   if (jsonObject.getElight() != null)
				   {
					   e.EastLightGroup.setPassageStgatus(1, light.substring(0, 1).equals("1"));
					   e.EastLightGroup.setPassageStgatus(2, light.substring(1, 2).equals("1"));
					   e.EastLightGroup.setPassageStgatus(3, light.substring(2, 3).equals("1"));
					   e.EastLightGroup.setPassageStgatus(4, light.substring(3, 4).equals("1"));
					   e.EastLightGroup.setPassageStgatus(5, light.substring(4, 5).equals("1"));
					   e.EastLightGroup.setPassageStgatus(6, light.substring(5, 6).equals("1"));
					   e.EastLightGroup.setPassageStgatus(7, light.substring(6, 7).equals("1"));
					   e.EastLightGroup.setPassageStgatus(8, light.substring(7, 8).equals("1"));
					   
					   e.EastLightGroup2.setPassageStgatus(1, light.substring(8, 9).equals("1"));
					   e.EastLightGroup2.setPassageStgatus(2, light.substring(9, 10).equals("1"));
					   e.EastLightGroup2.setPassageStgatus(3, light.substring(10, 11).equals("1"));
					   e.EastLightGroup2.setPassageStgatus(4, light.substring(11, 12).equals("1"));
					   e.EastLightGroup2.setPassageStgatus(5, light.substring(12, 13).equals("1"));
					   e.EastLightGroup2.setPassageStgatus(6, light.substring(13, 14).equals("1"));
					   e.EastLightGroup2.setPassageStgatus(7, light.substring(14, 15).equals("1"));
					   e.EastLightGroup2.setPassageStgatus(8, light.substring(15, 16).equals("1"));
				   }
	 
				   light = TranslatorDBToSignal(jsonObject.getSlight(), lightlist, "7");
				   if (jsonObject.getSlight() != null)
				   {
					   e.SouthLightGroup.setPassageStgatus(1, light.substring(0, 1).equals("1"));
					   e.SouthLightGroup.setPassageStgatus(2, light.substring(1, 2).equals("1"));
					   e.SouthLightGroup.setPassageStgatus(3, light.substring(2, 3).equals("1"));
					   e.SouthLightGroup.setPassageStgatus(4, light.substring(3, 4).equals("1"));
					   e.SouthLightGroup.setPassageStgatus(5, light.substring(4, 5).equals("1"));
					   e.SouthLightGroup.setPassageStgatus(6, light.substring(5, 6).equals("1"));
					   e.SouthLightGroup.setPassageStgatus(7, light.substring(6, 7).equals("1"));
					   e.SouthLightGroup.setPassageStgatus(8, light.substring(7, 8).equals("1"));
					   
					   e.SouthLightGroup2.setPassageStgatus(1, light.substring(8, 9).equals("1"));
					   e.SouthLightGroup2.setPassageStgatus(2, light.substring(9, 10).equals("1"));
					   e.SouthLightGroup2.setPassageStgatus(3, light.substring(10, 11).equals("1"));
					   e.SouthLightGroup2.setPassageStgatus(4, light.substring(11, 12).equals("1"));
					   e.SouthLightGroup2.setPassageStgatus(5, light.substring(12, 13).equals("1"));
					   e.SouthLightGroup2.setPassageStgatus(6, light.substring(13, 14).equals("1"));
					   e.SouthLightGroup2.setPassageStgatus(7, light.substring(14, 15).equals("1"));
					   e.SouthLightGroup2.setPassageStgatus(8, light.substring(15, 16).equals("1"));
				   }
	 
				   light = TranslatorDBToSignal(jsonObject.getWlight(), lightlist, "A");
				   if (jsonObject.getWlight() != null)
				   {
					   e.WestLightGroup.setPassageStgatus(1, light.substring(0, 1).equals("1"));
					   e.WestLightGroup.setPassageStgatus(2, light.substring(1, 2).equals("1"));
					   e.WestLightGroup.setPassageStgatus(3, light.substring(2, 3).equals("1"));
					   e.WestLightGroup.setPassageStgatus(4, light.substring(3, 4).equals("1"));
					   e.WestLightGroup.setPassageStgatus(5, light.substring(4, 5).equals("1"));
					   e.WestLightGroup.setPassageStgatus(6, light.substring(5, 6).equals("1"));
					   e.WestLightGroup.setPassageStgatus(7, light.substring(6, 7).equals("1"));
					   e.WestLightGroup.setPassageStgatus(8, light.substring(7, 8).equals("1"));
					   
					   e.WestLightGroup2.setPassageStgatus(1, light.substring(8, 9).equals("1"));
					   e.WestLightGroup2.setPassageStgatus(2, light.substring(9, 10).equals("1"));
					   e.WestLightGroup2.setPassageStgatus(3, light.substring(10, 11).equals("1"));
					   e.WestLightGroup2.setPassageStgatus(4, light.substring(11, 12).equals("1"));
					   e.WestLightGroup2.setPassageStgatus(5, light.substring(12, 13).equals("1"));
					   e.WestLightGroup2.setPassageStgatus(6, light.substring(13, 14).equals("1"));
					   e.WestLightGroup2.setPassageStgatus(7, light.substring(14, 15).equals("1"));
					   e.WestLightGroup2.setPassageStgatus(8, light.substring(15, 16).equals("1"));
				   }
	 
				   e.PedestrianButtonActivated = (jsonObject.getPersonbutton() != null);
	 
				   ControlSchemeConfiguration.PhaseConfigurations.add(e);
			   }
		   }
		   return ControlSchemeConfiguration;
	}
	public int ControlMode;//  1：定时；2：感应；3：线协调（绿波带）；4：区域协调，5：自适应，6:线协调感应,7:火车优先
    public int SchemeNo;// 方案号	1~255 0新增
    public int PhaseCount;
    public Vector<PhaseItem_5U> PhaseList = new Vector<PhaseItem_5U>();

    public ownControlSchemeConfigurationSetAnswer Parse_set(JSONObject param)  throws Exception
	{
    	//byte [] deviceResultBuffer = new byte[]{CommandType, OperationObject, 0, 0, 0,0,0,0,0,0,0,0,0,0,0};
    	int len = param.getJSONArray("Bytes").size();
    	byte [] deviceResultBuffer = new byte[len];
		for (int i = 0; i < len; i++)
			deviceResultBuffer[i] = param.getJSONArray("Bytes").getByte(i);
    	return new ownControlSchemeConfigurationSetAnswer(deviceResultBuffer);//ownControlSchemeConfigurationSetAnswer
	}
	public JSONObject Parse_set1(JSONObject params) throws Exception{

		ownControlSchemeConfigurationSetAnswer ret = Parse_set(params);
		JSONObject retobj=new JSONObject();
		if(ret==null) return retobj;
		if("设置失败".equals(params.getString("ErrorInfo"))) {
			retobj.put("success", "");
		}else {
			retobj.put("success", "ok");
		}
//		if(ret.getSucceedWithIndex(this.SchemeNo)) {
//			retobj.put("success", "ok");
//		}else {
//			retobj.put("success", "");
//		}
		return retobj;
	}
    public class PhaseItem_5U
    {
        public PhaseItem_5U()
        {
            GreenTime = 0;
            GreenFlashTime = 0;
            YellowTime = 0;
            YellowFlashTime = 0;
            ExtinguishedYellow = 0;
            NoCar_TimeInterval = 0;
            RedTime = 0;
            PedestrianSlowTime = 0;
            PedestrianEarlyTime = 0;
            PedestrianGreenTime = 0;
            PedestrianGreenFlashTime = 0;
            MinimumGreen = 0;
            MaximumGreen = 0;
            InductionInterval = 0;
            IsMainPhase = 0;
            StepPhaseAdjustment = 0;
            AccumulatedMaxFrequency = 0;
            CoordinationPhase = 0;
            PhaseDifference = 0;
            PedestrianButtonActivated = 0;
            LanePassage = new DirectionLane_5U();
        }
        public int GreenTime;
        public int GreenFlashTime;
        public int YellowTime;
        public int YellowFlashTime;
        public int ExtinguishedYellow;
        public int RedTime;
        public int PedestrianSlowTime;
        public int PedestrianEarlyTime;
        public int PedestrianGreenTime;
        public int PedestrianGreenFlashTime;
        public int MinimumGreen;
        public int MaximumGreen;
        public int InductionInterval;
        public int IsMainPhase;
        public int StepPhaseAdjustment;
        public int AccumulatedMaxFrequency;
        public int CoordinationPhase;
        public int PhaseDifference;
        public int PedestrianButtonActivated;
        public int NoCar_TimeInterval;
        public DirectionLane_5U LanePassage;
    }
    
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
              if ((Direction.equals(((Signallights)lightlist.get(i)).getDirection())) && (((Signallights)lightlist.get(i)).getLights().equals("6")))
              {
                lightary[(Integer.valueOf(((Signallights)lightlist.get(i)).getCode()).intValue() - 1)] = "1";
                break;
              }
            }
          }
          if (Schemelight.charAt(1) == '1') {
            for (int i = 0; i < lightlist.size(); i++) {
              if ((Direction.equals(((Signallights)lightlist.get(i)).getDirection())) && (((Signallights)lightlist.get(i)).getLights().equals("2")))
              {
                lightary[(Integer.valueOf(((Signallights)lightlist.get(i)).getCode()).intValue() - 1)] = "1";
                break;
              }
            }
          }
          if (Schemelight.charAt(2) == '1') {
            for (int i = 0; i < lightlist.size(); i++) {
              if ((Direction.equals(((Signallights)lightlist.get(i)).getDirection())) && (((Signallights)lightlist.get(i)).getLights().equals("1")))
              {
                lightary[(Integer.valueOf(((Signallights)lightlist.get(i)).getCode()).intValue() - 1)] = "1";
                break;
              }
            }
          }
          if (Schemelight.charAt(3) == '1') {
            for (int i = 0; i < lightlist.size(); i++) {
              if ((Direction.equals(((Signallights)lightlist.get(i)).getDirection())) && (((Signallights)lightlist.get(i)).getLights().equals("4")))
              {
                lightary[(Integer.valueOf(((Signallights)lightlist.get(i)).getCode()).intValue() - 1)] = "1";
                break;
              }
            }
          }
          if (Schemelight.charAt(4) == '1') {
            for (int i = 0; i < lightlist.size(); i++) {
              if ((Direction.equals(((Signallights)lightlist.get(i)).getDirection())) && (((Signallights)lightlist.get(i)).getLights().equals("5")))
              {
                lightary[(Integer.valueOf(((Signallights)lightlist.get(i)).getCode()).intValue() - 1)] = "1";
                break;
              }
            }
          }
          if (Schemelight.charAt(5) == '1') {
            for (int i = 0; i < lightlist.size(); i++) {
              if ((Direction.equals(((Signallights)lightlist.get(i)).getDirection())) && (((Signallights)lightlist.get(i)).getLights().equals("3")))
              {
                lightary[(Integer.valueOf(((Signallights)lightlist.get(i)).getCode()).intValue() - 1)] = "1";
                break;
              }
            }
          }
    
        }
    
        if (Direction.equals("4")) {
          int deletecodenum = 8;
          if (Schemelight.charAt(0) == '1') {
            for (int i = 0; i < lightlist.size(); i++) {
              if ((Direction.equals(((Signallights)lightlist.get(i)).getDirection())) && (((Signallights)lightlist.get(i)).getLights().equals("6")))
              {
                lightary[(Integer.valueOf(((Signallights)lightlist.get(i)).getCode()).intValue() - deletecodenum - 1)] = "1";
                break;
              }
            }
          }
          if (Schemelight.charAt(1) == '1') {
            for (int i = 0; i < lightlist.size(); i++) {
              if ((Direction.equals(((Signallights)lightlist.get(i)).getDirection())) && (((Signallights)lightlist.get(i)).getLights().equals("2")))
              {
                lightary[(Integer.valueOf(((Signallights)lightlist.get(i)).getCode()).intValue() - deletecodenum - 1)] = "1";
                break;
              }
            }
          }
          if (Schemelight.charAt(2) == '1') {
            for (int i = 0; i < lightlist.size(); i++) {
              if ((Direction.equals(((Signallights)lightlist.get(i)).getDirection())) && (((Signallights)lightlist.get(i)).getLights().equals("1")))
              {
                lightary[(Integer.valueOf(((Signallights)lightlist.get(i)).getCode()).intValue() - deletecodenum - 1)] = "1";
                break;
              }
            }
          }
          if (Schemelight.charAt(3) == '1') {
            for (int i = 0; i < lightlist.size(); i++) {
              if ((Direction.equals(((Signallights)lightlist.get(i)).getDirection())) && (((Signallights)lightlist.get(i)).getLights().equals("4")))
              {
                lightary[(Integer.valueOf(((Signallights)lightlist.get(i)).getCode()).intValue() - deletecodenum - 1)] = "1";
                break;
              }
            }
          }
          if (Schemelight.charAt(4) == '1') {
            for (int i = 0; i < lightlist.size(); i++) {
              if ((Direction.equals(((Signallights)lightlist.get(i)).getDirection())) && (((Signallights)lightlist.get(i)).getLights().equals("5")))
              {
                lightary[(Integer.valueOf(((Signallights)lightlist.get(i)).getCode()).intValue() - deletecodenum - 1)] = "1";
                break;
              }
            }
          }
          if (Schemelight.charAt(5) == '1') {
            for (int i = 0; i < lightlist.size(); i++) {
              if ((Direction.equals(((Signallights)lightlist.get(i)).getDirection())) && (((Signallights)lightlist.get(i)).getLights().equals("3")))
              {
                lightary[(Integer.valueOf(((Signallights)lightlist.get(i)).getCode()).intValue() - deletecodenum - 1)] = "1";
                break;
              }
            }
          }
        }
    
        if (Direction.equals("7")) {
          int deletecodenum = 16;
          if (Schemelight.charAt(0) == '1') {
            for (int i = 0; i < lightlist.size(); i++) {
              if ((Direction.equals(((Signallights)lightlist.get(i)).getDirection())) && (((Signallights)lightlist.get(i)).getLights().equals("6")))
              {
                lightary[(Integer.valueOf(((Signallights)lightlist.get(i)).getCode()).intValue() - deletecodenum - 1)] = "1";
                break;
              }
            }
          }
          if (Schemelight.charAt(1) == '1') {
            for (int i = 0; i < lightlist.size(); i++) {
              if ((Direction.equals(((Signallights)lightlist.get(i)).getDirection())) && (((Signallights)lightlist.get(i)).getLights().equals("2")))
              {
                lightary[(Integer.valueOf(((Signallights)lightlist.get(i)).getCode()).intValue() - deletecodenum - 1)] = "1";
                break;
              }
            }
          }
          if (Schemelight.charAt(2) == '1') {
            for (int i = 0; i < lightlist.size(); i++) {
              if ((Direction.equals(((Signallights)lightlist.get(i)).getDirection())) && (((Signallights)lightlist.get(i)).getLights().equals("1")))
              {
                lightary[(Integer.valueOf(((Signallights)lightlist.get(i)).getCode()).intValue() - deletecodenum - 1)] = "1";
                break;
              }
            }
          }
          if (Schemelight.charAt(3) == '1') {
            for (int i = 0; i < lightlist.size(); i++) {
              if ((Direction.equals(((Signallights)lightlist.get(i)).getDirection())) && (((Signallights)lightlist.get(i)).getLights().equals("4")))
              {
                lightary[(Integer.valueOf(((Signallights)lightlist.get(i)).getCode()).intValue() - deletecodenum - 1)] = "1";
                break;
              }
            }
          }
          if (Schemelight.charAt(4) == '1') {
            for (int i = 0; i < lightlist.size(); i++) {
              if ((Direction.equals(((Signallights)lightlist.get(i)).getDirection())) && (((Signallights)lightlist.get(i)).getLights().equals("5")))
              {
                lightary[(Integer.valueOf(((Signallights)lightlist.get(i)).getCode()).intValue() - deletecodenum - 1)] = "1";
                break;
              }
            }
          }
          if (Schemelight.charAt(5) == '1') {
            for (int i = 0; i < lightlist.size(); i++) {
              if ((Direction.equals(((Signallights)lightlist.get(i)).getDirection())) && (((Signallights)lightlist.get(i)).getLights().equals("3")))
              {
                lightary[(Integer.valueOf(((Signallights)lightlist.get(i)).getCode()).intValue() - deletecodenum - 1)] = "1";
                break;
              }
            }
          }
        }
        if (Direction.equals("A")) {
          int deletecodenum = 24;
          if (Schemelight.charAt(0) == '1') {
            for (int i = 0; i < lightlist.size(); i++) {
              if ((Direction.equals(((Signallights)lightlist.get(i)).getDirection())) && (((Signallights)lightlist.get(i)).getLights().equals("6")))
              {
                lightary[(Integer.valueOf(((Signallights)lightlist.get(i)).getCode()).intValue() - deletecodenum - 1)] = "1";
                break;
              }
            }
          }
          if (Schemelight.charAt(1) == '1') {
            for (int i = 0; i < lightlist.size(); i++) {
              if ((Direction.equals(((Signallights)lightlist.get(i)).getDirection())) && (((Signallights)lightlist.get(i)).getLights().equals("2")))
              {
                lightary[(Integer.valueOf(((Signallights)lightlist.get(i)).getCode()).intValue() - deletecodenum - 1)] = "1";
                break;
              }
            }
          }
          if (Schemelight.charAt(2) == '1') {
            for (int i = 0; i < lightlist.size(); i++) {
              if ((Direction.equals(((Signallights)lightlist.get(i)).getDirection())) && (((Signallights)lightlist.get(i)).getLights().equals("1")))
              {
                lightary[(Integer.valueOf(((Signallights)lightlist.get(i)).getCode()).intValue() - deletecodenum - 1)] = "1";
                break;
              }
            }
          }
          if (Schemelight.charAt(3) == '1') {
            for (int i = 0; i < lightlist.size(); i++) {
              if ((Direction.equals(((Signallights)lightlist.get(i)).getDirection())) && (((Signallights)lightlist.get(i)).getLights().equals("4")))
              {
                lightary[(Integer.valueOf(((Signallights)lightlist.get(i)).getCode()).intValue() - deletecodenum - 1)] = "1";
                break;
              }
            }
          }
          if (Schemelight.charAt(4) == '1') {
            for (int i = 0; i < lightlist.size(); i++) {
              if ((Direction.equals(((Signallights)lightlist.get(i)).getDirection())) && (((Signallights)lightlist.get(i)).getLights().equals("5")))
              {
                lightary[(Integer.valueOf(((Signallights)lightlist.get(i)).getCode()).intValue() - deletecodenum - 1)] = "1";
                break;
              }
            }
          }
          if (Schemelight.charAt(5) == '1') {
            for (int i = 0; i < lightlist.size(); i++) {
              if ((Direction.equals(((Signallights)lightlist.get(i)).getDirection())) && (((Signallights)lightlist.get(i)).getLights().equals("3")))
              {
                lightary[(Integer.valueOf(((Signallights)lightlist.get(i)).getCode()).intValue() - deletecodenum - 1)] = "1";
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
