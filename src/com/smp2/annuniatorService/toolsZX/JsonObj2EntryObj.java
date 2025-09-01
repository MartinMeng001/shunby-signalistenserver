package com.smp2.annuniatorService.toolsZX;

import java.util.Iterator;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;

import communicate.ownCommand.ownControlSchemeConfigurationEntry;

// 用于接口兼容，将接口传入的jsonobj对象转为 与信号机交互对象的entry数据
public class JsonObj2EntryObj {
	
	static public ownControlSchemeConfigurationEntry jsonObj2SchemeEntry(JSONObject jsonobj) throws Exception {
		int schemeid = jsonobj.getIntValue("SCHEMEID");
		int controlmode = jsonobj.getIntValue("CTRLMODE");
		JSONArray array = jsonobj.getJSONArray("signalscheme");
		ownControlSchemeConfigurationEntry ControlSchemeConfiguration = new ownControlSchemeConfigurationEntry();
		switch(controlmode) {
		case 1: ControlSchemeConfiguration.ControlMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.Timing; break;
		case 2: ControlSchemeConfiguration.ControlMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.Sensing; break;
		case 3: ControlSchemeConfiguration.ControlMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.LineCoordination; break;
		case 4: ControlSchemeConfiguration.ControlMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.RegionalCoordination; break;
		case 5: ControlSchemeConfiguration.ControlMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.AdaptiveControl; break;
		case 6: ControlSchemeConfiguration.ControlMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.LineCoordinationInduction; break;
		case 7: ControlSchemeConfiguration.ControlMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.TrainPriority; break;
		default: return null;
		}
		
		ControlSchemeConfiguration.SchemeNo = schemeid; 
		for (Iterator iter = array.iterator(); iter.hasNext();) {
			JSONObject jsonObject = (JSONObject) iter.next();
			ownControlSchemeConfigurationEntry.ownPhaseConfiguration e = ControlSchemeConfiguration
					.NewPhaseConfiguration();

			e.PhaseGreenTime = Integer.parseInt(jsonObject.getString("greentime"));
			e.MinimumGreen = Integer.parseInt(jsonObject.getString("mingreen"));
			e.MaximumGreen = Integer.parseInt(jsonObject.getString("maxgreen"));
			e.InductionInterval = Integer.parseInt(jsonObject.getString("senseinterval"));
			e.CoordinationPhase = Integer.parseInt(jsonObject.getString("iscoor")) == 1 ? true : false;
			e.PhaseDifference = Integer.parseInt(jsonObject.getString("coortime"));
			e.YellowTime = Integer.parseInt(jsonObject.getString("yellowtime"));
			e.GreenFlashTime = Integer.parseInt(jsonObject.getString("greenflashtime"));
			e.YellowFlashTime = Integer.parseInt(jsonObject.getString("yellowflashtime"));
			e.ExtinguishedYellow = Integer.parseInt(jsonObject.getString("redyellowHintTime"));
			e.RedTime = Integer.parseInt(jsonObject.getString("allredtime"));
			e.PedestrianGreenTime = Integer.parseInt(jsonObject.getString("pedgreen"));
			e.PedestrianGreenFlashTime = Integer.parseInt(jsonObject.getString("pedgreenflash"));
			e.PedestrianEarlyTime = Integer.parseInt(jsonObject.getString("pedearlyend"));
			e.PedestrianSlowTime = Integer.parseInt(jsonObject.getString("peddalay"));
			e.PedestrianButtonActivated = jsonObject.getString("personbutton").equals("1");
			e.IsMainPhase = jsonObject.getString("isMain").equals("1");
			e.StepPhaseAdjustment = Integer.parseInt(jsonObject.getString("phaseAdjustStep"));
			e.AccumulatedMaxFrequency = Integer.parseInt(jsonObject.getString("maxcount"));

			String light = jsonObject.getString("nlight");
			if (light != null) {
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
			light = jsonObject.getString("elight");
			if (light != null) {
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
			light = jsonObject.getString("slight");
			if (light != null) {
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
			light = jsonObject.getString("wlight");
			if (light != null) {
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

			ControlSchemeConfiguration.PhaseConfigurations.add(e);
		}

		//Thread.sleep(300L);

		return ControlSchemeConfiguration;
	}
}
