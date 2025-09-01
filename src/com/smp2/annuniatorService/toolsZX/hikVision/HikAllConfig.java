package com.smp2.annuniatorService.toolsZX.hikVision;

import java.util.ArrayList;
import java.util.List;
import java.util.Vector;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;

public class HikAllConfig {
	private final int SCHEDULES_MAX =10;
	private final int DAYPLAN_MAX = 16;
	private final int CHANNELTABLE_MAX = 16;
	private final int PHASETABLE_MAX = 16;
	private final int SCHEME_MAX = 16;
	public List<ChannelNameItem> ChannelName = new ArrayList<ChannelNameItem>();// 最多32个通道
	//public Vector<ChannelNameItem> ChannelName = new Vector<ChannelNameItem>();// 最多32个通道

	public List<ChannelTableItem> ChannelTable = new ArrayList<ChannelTableItem>();// 最多16个通道表, 每个通道表最多32个通道

	public _CountdownParam CountdownParam = new _CountdownParam();// 倒计时参数

	public List<DayPlanItem> DayPlan = new ArrayList<DayPlanItem>();// 最多16个日计划

	public _DetectParam DetectParam = new _DetectParam();// 检测参数

	public List<FollowPhaseTableItem> FollowPhaseTable = new ArrayList<FollowPhaseTableItem>();// 最多16个跟随相位表

	public List<PhaseTableItem> PhaseTable = new ArrayList<PhaseTableItem>();// 最多16个相位表

	public List<ScheduleItem> Schedule = new ArrayList<ScheduleItem>();// 最多10个调度计划

	public List<SchemeItem> Scheme = new ArrayList<SchemeItem>();// 最多16个方案

	public _SystemParam SystemParam = new _SystemParam();// 系统参数

	public List<VehicleDetectorItem> VehicleDetector = new ArrayList<VehicleDetectorItem>();// 车辆检测器 最大48个

	/// ******************************************************************************************///
	public void getAllConfigFromJson(JSONObject json) {
		try {
			////////////////////////////////////////////////////////////////////////////
			this.ChannelName.clear();
			System.out.println("ChannelName org size = "+json.getJSONArray("ChannelName").size());
			for (int i = 0; i < json.getJSONArray("ChannelName").size(); i++) {
				JSONObject channelNameItem = json.getJSONArray("ChannelName").getJSONObject(i);
				ChannelNameItem item = new ChannelNameItem();
				item.ChannelID = channelNameItem.getIntValue("ChannelID");
				item.Name = channelNameItem.getString("Name");
				this.ChannelName.add(item);
			}
			System.out.println("this.ChannelName size = "+this.ChannelName.size());
			////////////////////////////////////////////////////////////////////////////
			System.out.println("ChannelTable org size = "+json.getJSONArray("ChannelTable").size());
			this.ChannelTable.clear();
			int channeltableSize = json.getJSONArray("ChannelTable").size();
			for(int i=0;i<CHANNELTABLE_MAX;i++) {
				if(i>=channeltableSize) {
					ChannelTableItem item = new ChannelTableItem();
					item.reset(i+1);
					this.ChannelTable.add(item);
				}else {
					JSONObject channelTableItem = json.getJSONArray("ChannelTable").getJSONObject(i);
					ChannelTableItem item = new ChannelTableItem();
					item.ChannelTableID = channelTableItem.getIntValue("ChannelTableID");
					for (int j = 0; j < channelTableItem.getJSONArray("ChannelList").size(); j++) {
						JSONObject paramItem = channelTableItem.getJSONArray("ChannelList").getJSONObject(j);
						ChannelTableItemParam p = new ChannelTableItemParam();
						p.ChannelID = paramItem.getIntValue("ChannelID");
						p.ControllerPhaseID = paramItem.getIntValue("ControllerPhaseID");
						p.ControlType = paramItem.getString("ControlType");
						item.ChannelList.add(p);
					}
					item.checkChannelTableID(i+1);
					this.ChannelTable.add(item);
				}
			}
			
//			for (int i = 0; i < json.getJSONArray("ChannelTable").size(); i++) {
//				JSONObject channelTableItem = json.getJSONArray("ChannelTable").getJSONObject(i);
//				ChannelTableItem item = new ChannelTableItem();
//				item.ChannelTableID = channelTableItem.getIntValue("ChannelTableID");
//				for (int j = 0; j < channelTableItem.getJSONArray("ChannelList").size(); j++) {
//					JSONObject paramItem = channelTableItem.getJSONArray("ChannelList").getJSONObject(j);
//					ChannelTableItemParam p = new ChannelTableItemParam();
//					p.ChannelID = paramItem.getIntValue("ChannelID");
//					p.ControllerPhaseID = paramItem.getIntValue("ControllerPhaseID");
//					p.ControlType = paramItem.getString("ControlType");
//					item.ChannelList.add(p);
//				}
//				this.ChannelTable.add(item);
//			}
			System.out.println("this.ChannelTable size = "+this.ChannelTable.size());
			////////////////////////////////////////////////////////////////////////////
			this.CountdownParam.CountDownMode = json.getJSONObject("CountdownParam").getString("CountDownMode");
			this.CountdownParam.FreeGreenTime = json.getJSONObject("CountdownParam").getIntValue("FreeGreenTime");
			this.CountdownParam.Option = json.getJSONObject("CountdownParam").getIntValue("Option");
			this.CountdownParam.PulseGreenTime = json.getJSONObject("CountdownParam").getIntValue("PulseGreenTime");
			this.CountdownParam.PulseRedTime = json.getJSONObject("CountdownParam").getIntValue("PulseRedTime");
			this.CountdownParam.RedFlashSec = json.getJSONObject("CountdownParam").getIntValue("RedFlashSec");

			System.out.println("CountdownParam.ChannelFlag org size = "+json.getJSONObject("CountdownParam").getJSONArray("ChannelFlag").size());
			this.CountdownParam.ChannelFlag.clear();
			for (int i = 0; i < json.getJSONObject("CountdownParam").getJSONArray("ChannelFlag").size(); i++) {
				int v = json.getJSONObject("CountdownParam").getJSONArray("ChannelFlag").getIntValue(i);
				this.CountdownParam.ChannelFlag.add(v);
			}
			System.out.println("CountdownParam.ChannelFlag size = "+this.CountdownParam.ChannelFlag.size());
			
			System.out.println("this.CountdownParam.CountdownCfg org size = "+json.getJSONObject("CountdownParam").getJSONArray("CountdownCfg").size());
			this.CountdownParam.CountdownCfg.clear();
			for (int i = 0; i < json.getJSONObject("CountdownParam").getJSONArray("CountdownCfg").size(); i++) {
				JSONObject item = json.getJSONObject("CountdownParam").getJSONArray("CountdownCfg").getJSONObject(i);
				CountdownCfgItem countdownCfgItem = new CountdownCfgItem();
				countdownCfgItem.DeviceId = item.getIntValue("DeviceId");
				countdownCfgItem.ControllerType = item.getString("ControllerType");
				for (int j = 0; j < item.getJSONArray("ControllerID").size(); j++) {
					int v = item.getJSONArray("ControllerID").getIntValue(j);
					countdownCfgItem.ControllerID.add(v);
				}
				this.CountdownParam.CountdownCfg.add(countdownCfgItem);
			}
			System.out.println("this.CountdownParam.CountdownCfg size = "+this.CountdownParam.CountdownCfg.size());
			////////////////////////////////////////////////////////////////////////////
			System.out.println("this.DayPlan org size = "+json.getJSONArray("DayPlan").size());
			this.DayPlan.clear();
			int dayplanSize = json.getJSONArray("DayPlan").size();
			for(int i=0;i<DAYPLAN_MAX;i++) {
				if(i>=dayplanSize) {
					DayPlanItem dayPlanItem = new DayPlanItem();
					dayPlanItem.reset(i+1);
					this.DayPlan.add(dayPlanItem);
				}else {
					JSONObject item = json.getJSONArray("DayPlan").getJSONObject(i);
					DayPlanItem dayPlanItem = new DayPlanItem();
					dayPlanItem.DayPlanID = item.getIntValue("DayPlanID");
					dayPlanItem.DayPlanName = item.getString("DayPlanName");
					for (int j = 0; j < item.getJSONArray("TimeInterval").size(); j++) {
						JSONObject item1 = item.getJSONArray("TimeInterval").getJSONObject(j);
						TimeIntervalItem timeIntervalItem = new TimeIntervalItem();
						timeIntervalItem.ControlType = item1.getString("ControlType");
						timeIntervalItem.SchemeID = item1.getIntValue("SchemeID");
						timeIntervalItem.TimeID = item1.getIntValue("TimeID");
						timeIntervalItem.StartTime = item1.getString("StartTime");
						dayPlanItem.TimeInterval.add(timeIntervalItem);
					}
					dayPlanItem.checkDayplanId(i+1);
					this.DayPlan.add(dayPlanItem);
				}
			}
			
			
//			System.out.println("this.DayPlan org size = "+json.getJSONArray("DayPlan").size());
//			this.DayPlan.clear();
//			for (int i = 0; i < json.getJSONArray("DayPlan").size(); i++) {
//				JSONObject item = json.getJSONArray("DayPlan").getJSONObject(i);
//				DayPlanItem dayPlanItem = new DayPlanItem();
//				dayPlanItem.DayPlanID = item.getIntValue("DayPlanID");
//				dayPlanItem.DayPlanName = item.getString("DayPlanName");
//				for (int j = 0; j < item.getJSONArray("TimeInterval").size(); j++) {
//					JSONObject item1 = item.getJSONArray("TimeInterval").getJSONObject(j);
//					TimeIntervalItem timeIntervalItem = new TimeIntervalItem();
//					timeIntervalItem.ControlType = item1.getString("ControlType");
//					timeIntervalItem.SchemeID = item1.getIntValue("SchemeID");
//					timeIntervalItem.TimeID = item1.getIntValue("TimeID");
//					timeIntervalItem.StartTime = item1.getString("StartTime");
//					dayPlanItem.TimeInterval.add(timeIntervalItem);
//				}
//				this.DayPlan.add(dayPlanItem);
//			}
			System.out.println("this.DayPlan size = "+this.DayPlan.size());
			////////////////////////////////////////////////////////////////////////////
			this.DetectParam.ErrorDetectSwitch = json.getJSONObject("DetectParam").getIntValue("FreeGreenTime");
			this.DetectParam.CurrentAlarmSwitch = json.getJSONObject("DetectParam").getIntValue("CurrentAlarmSwitch");
			this.DetectParam.VoltageAlarmSwitch = json.getJSONObject("DetectParam").getIntValue("VoltageAlarmSwitch");
			this.DetectParam.CurrentAlarmAndProcessSwitch = json.getJSONObject("DetectParam").getIntValue("CurrentAlarmAndProcessSwitch");
			this.DetectParam.VoltageAlarmAndProcessSwitch = json.getJSONObject("DetectParam").getIntValue("VoltageAlarmAndProcessSwitch");
			this.DetectParam.WatchdogSwitch = json.getJSONObject("DetectParam").getIntValue("WatchdogSwitch");
			this.DetectParam.GpsSwitch = json.getJSONObject("DetectParam").getIntValue("GpsSwitch");
			this.DetectParam.PhaseTakeOverSwtich = json.getJSONObject("DetectParam").getIntValue("PhaseTakeOverSwtich");

			////////////////////////////////////////////////////////////////////////////
			//System.out.println("this.FollowPhaseTable org size = "+json.getJSONArray("FollowPhaseTable").size());
			this.FollowPhaseTable.clear();
			for (int i = 0; i < json.getJSONArray("FollowPhaseTable").size(); i++) {
				JSONObject followPhaseTableItem = json.getJSONArray("FollowPhaseTable").getJSONObject(i);
				FollowPhaseTableItem item = new FollowPhaseTableItem();
				item.FollowPhaseTableID = followPhaseTableItem.getIntValue("FollowPhaseTableID");
				for (int j = 0; j < followPhaseTableItem.getJSONArray("FollowPhaseList").size(); j++) {
					JSONObject followPhaseItem = followPhaseTableItem.getJSONArray("FollowPhaseList").getJSONObject(j);
					FollowPhaseItem f = new FollowPhaseItem();
					f.FollowPhaseID = followPhaseItem.getIntValue("FollowPhaseID");
					for (int k = 0; k < followPhaseItem.getJSONArray("MotherPhase").size(); k++) {
						int v = followPhaseItem.getJSONArray("MotherPhase").getIntValue(k);
						f.MotherPhase.add(v);
					}
					item.FollowPhaseList.add(f);
				}
				this.FollowPhaseTable.add(item);
			}
			//System.out.println("this.FollowPhaseTable size = "+this.FollowPhaseTable.size());
			////////////////////////////////////////////////////////////////////////////
			//System.out.println("this.PhaseTable org size = "+json.getJSONArray("PhaseTable").size());
			this.PhaseTable.clear();		
			int phasetableSize = json.getJSONArray("PhaseTable").size();
			for(int i=0;i<PHASETABLE_MAX;i++) {
				if(i>=phasetableSize) {
					PhaseTableItem item = new PhaseTableItem();
					item.reset(i+1);
					this.PhaseTable.add(item);
				}else {
					JSONObject item = json.getJSONArray("PhaseTable").getJSONObject(i);
					PhaseTableItem phaseTableItem = new PhaseTableItem();
					phaseTableItem.PhaseTableID = item.getIntValue("PhaseTableID");
					for (int j = 0; j < item.getJSONArray("PhaseList").size(); j++) {
						JSONObject item1 = item.getJSONArray("PhaseList").getJSONObject(j);
						PhaseItem phaseItem = new PhaseItem();
						phaseItem.PhaseID = item1.getIntValue("PhaseID");
						phaseItem.PedestrianPassTime = item1.getIntValue("PedestrianPassTime");
						phaseItem.PedestrianClearTime = item1.getIntValue("PedestrianClearTime");
						phaseItem.MinGreen = item1.getIntValue("MinGreen");
						phaseItem.UnitExtendGreen = item1.getIntValue("UnitExtendGreen");
						phaseItem.MaxGreen_1 = item1.getIntValue("MaxGreen_1");
						phaseItem.MaxGreen_2 = item1.getIntValue("MaxGreen_2");
						phaseItem.YellowTime = item1.getIntValue("YellowTime");
						phaseItem.AllRedTime = item1.getIntValue("AllRedTime");
						phaseItem.CircleID = item1.getIntValue("CircleID");
						phaseItem.GreenLightTime = item1.getIntValue("GreenLightTime");
						phaseItem.AutoRequest_Vehicle = item1.getIntValue("AutoRequest_Vehicle");
						phaseItem.AutoRequest_Pedestrian = item1.getIntValue("AutoRequest_Pedestrian");
						phaseItem.Direction = item1.getString("Direction");
						for (int k = 0; k < item1.getJSONArray("PhaseConcurrency").size(); k++) {
							int v = item1.getJSONArray("PhaseConcurrency").getIntValue(k);
							phaseItem.PhaseConcurrency.add(v);
						}
						phaseTableItem.PhaseList.add(phaseItem);
					}
					this.PhaseTable.add(phaseTableItem);
				}
			}
			
//			for (int i = 0; i < json.getJSONArray("PhaseTable").size(); i++) {
//				JSONObject item = json.getJSONArray("PhaseTable").getJSONObject(i);
//				PhaseTableItem phaseTableItem = new PhaseTableItem();
//				phaseTableItem.PhaseTableID = item.getIntValue("PhaseTableID");
//				for (int j = 0; j < item.getJSONArray("PhaseList").size(); j++) {
//					JSONObject item1 = item.getJSONArray("PhaseList").getJSONObject(j);
//					PhaseItem phaseItem = new PhaseItem();
//					phaseItem.PhaseID = item1.getIntValue("PhaseID");
//					phaseItem.PedestrianPassTime = item1.getIntValue("PedestrianPassTime");
//					phaseItem.PedestrianClearTime = item1.getIntValue("PedestrianClearTime");
//					phaseItem.MinGreen = item1.getIntValue("MinGreen");
//					phaseItem.UnitExtendGreen = item1.getIntValue("UnitExtendGreen");
//					phaseItem.MaxGreen_1 = item1.getIntValue("MaxGreen_1");
//					phaseItem.MaxGreen_2 = item1.getIntValue("MaxGreen_2");
//					phaseItem.YellowTime = item1.getIntValue("YellowTime");
//					phaseItem.AllRedTime = item1.getIntValue("AllRedTime");
//					phaseItem.CircleID = item1.getIntValue("CircleID");
//					phaseItem.GreenLightTime = item1.getIntValue("GreenLightTime");
//					phaseItem.AutoRequest_Vehicle = item1.getIntValue("AutoRequest_Vehicle");
//					phaseItem.AutoRequest_Pedestrian = item1.getIntValue("AutoRequest_Pedestrian");
//					phaseItem.Direction = item1.getString("Direction");
//					for (int k = 0; k < item1.getJSONArray("PhaseConcurrency").size(); k++) {
//						int v = item1.getJSONArray("PhaseConcurrency").getIntValue(k);
//						phaseItem.PhaseConcurrency.add(v);
//					}
//					phaseTableItem.PhaseList.add(phaseItem);
//				}
//				this.PhaseTable.add(phaseTableItem);
//			}
			//System.out.println("this.FollowPhaseTable size = "+this.PhaseTable.size());
			////////////////////////////////////////////////////////////////////////////
			//System.out.println("this.Schedule org size = "+json.getJSONArray("Schedule").size());
			this.Schedule.clear();
			int scheduleSize = json.getJSONArray("Schedule").size();
			for(int i=0;i<SCHEDULES_MAX;i++) {
				if(i>=scheduleSize) {
					ScheduleItem scheduleItem = new ScheduleItem();
					scheduleItem.reset(i+1);
					this.Schedule.add(scheduleItem);
				}else {
					JSONObject item = json.getJSONArray("Schedule").getJSONObject(i);
					ScheduleItem scheduleItem = new ScheduleItem();
					scheduleItem.DayPlanID = item.getIntValue("DayPlanID");
					scheduleItem.ScheduleID = item.getIntValue("ScheduleID");
					scheduleItem.ScheduleName = item.getString("ScheduleName");
					scheduleItem.DateType = item.getString("DateType");
					for (int j = 0; j < item.getJSONArray("Day").size(); j++) {
						int v = item.getJSONArray("Day").getIntValue(j);
						scheduleItem.Day.add(v);
					}
					for (int j = 0; j < item.getJSONArray("Week").size(); j++) {
						int v = item.getJSONArray("Week").getIntValue(j);
						scheduleItem.Week.add(v);
					}
					for (int j = 0; j < item.getJSONArray("Month").size(); j++) {
						int v = item.getJSONArray("Month").getIntValue(j);
						scheduleItem.Month.add(v);
					}
					scheduleItem.checkScheduleId(i+1);
					this.Schedule.add(scheduleItem);
				}
			}
//			for(int i=0;i<scheduleSize;i++) {
//				if(i>=SCHEDULES_MAX)break;
//				JSONObject item = json.getJSONArray("Schedule").getJSONObject(i);
//				ScheduleItem scheduleItem = new ScheduleItem();
//				scheduleItem.DayPlanID = item.getIntValue("DayPlanID");
//				scheduleItem.ScheduleID = item.getIntValue("ScheduleID");
//				scheduleItem.ScheduleName = item.getString("ScheduleName");
//				scheduleItem.DateType = item.getString("DateType");
//				for (int j = 0; j < item.getJSONArray("Day").size(); j++) {
//					int v = item.getJSONArray("Day").getIntValue(j);
//					scheduleItem.Day.add(v);
//				}
//				for (int j = 0; j < item.getJSONArray("Week").size(); j++) {
//					int v = item.getJSONArray("Week").getIntValue(j);
//					scheduleItem.Week.add(v);
//				}
//				for (int j = 0; j < item.getJSONArray("Month").size(); j++) {
//					int v = item.getJSONArray("Month").getIntValue(j);
//					scheduleItem.Month.add(v);
//				}
//				this.Schedule.add(scheduleItem);
//			}
//			for (int i = 0; i < json.getJSONArray("Schedule").size(); i++) {
//				JSONObject item = json.getJSONArray("Schedule").getJSONObject(i);
//				ScheduleItem scheduleItem = new ScheduleItem();
//				scheduleItem.DayPlanID = item.getIntValue("DayPlanID");
//				scheduleItem.ScheduleID = item.getIntValue("ScheduleID");
//				scheduleItem.ScheduleName = item.getString("ScheduleName");
//				scheduleItem.DateType = item.getString("DateType");
//				for (int j = 0; j < item.getJSONArray("Day").size(); j++) {
//					int v = item.getJSONArray("Day").getIntValue(j);
//					scheduleItem.Day.add(v);
//				}
//				for (int j = 0; j < item.getJSONArray("Week").size(); j++) {
//					int v = item.getJSONArray("Week").getIntValue(j);
//					scheduleItem.Week.add(v);
//				}
//				for (int j = 0; j < item.getJSONArray("Month").size(); j++) {
//					int v = item.getJSONArray("Month").getIntValue(j);
//					scheduleItem.Month.add(v);
//				}
//				this.Schedule.add(scheduleItem);
//			}
			//System.out.println("this.Schedule size = "+this.Schedule.size());
			////////////////////////////////////////////////////////////////////////////
			//System.out.println("this.Scheme org size = "+json.getJSONArray("Scheme").size());
			this.Scheme.clear();
			int schemeSize = json.getJSONArray("Scheme").size();
			for(int i=0;i<SCHEME_MAX;i++) {
				if(i>=schemeSize) {
					SchemeItem item = new SchemeItem();
					item.reset(i+1);
					this.Scheme.add(item);
				}else {
					JSONObject item = json.getJSONArray("Scheme").getJSONObject(i);
					SchemeItem schemeItem = new SchemeItem();
					schemeItem.SchemeName = item.getString("SchemeName");
					schemeItem.SchemeID = item.getIntValue("SchemeID");
					schemeItem.PhaseDiff = item.getIntValue("PhaseDiff");
					schemeItem.PhaseTableID = item.getIntValue("PhaseTableID");
					schemeItem.ChannelTableID = item.getIntValue("ChannelTableID");
					schemeItem.CycleTime = item.getIntValue("CycleTime");
					for (int j = 0; j < item.getJSONArray("GreenSignalRatio").size(); j++) {
						JSONObject item1 = item.getJSONArray("GreenSignalRatio").getJSONObject(j);
						GreenSignalRatioItem greenSignalRatioItem = new GreenSignalRatioItem();
						greenSignalRatioItem.PhaseID = item1.getIntValue("PhaseID");
						greenSignalRatioItem.GreenSignalRationTime = item1.getIntValue("GreenSignalRationTime");
						greenSignalRatioItem.IsCoordinate = item1.getIntValue("IsCoordinate");
						schemeItem.GreenSignalRatio.add(greenSignalRatioItem);
					}
					for (int j = 0; j < item.getJSONArray("PhaseTurn").size(); j++) {
						JSONObject item1 = item.getJSONArray("PhaseTurn").getJSONObject(j);
						PhaseTurnItem phaseTurnItem = new PhaseTurnItem();
						phaseTurnItem.CircleID = item1.getIntValue("CircleID");
						for (int k = 0; k < item1.getJSONArray("TurnArray").size(); k++) {
							int v = item1.getJSONArray("TurnArray").getIntValue(k);
							phaseTurnItem.TurnArray.add(v);
						}
						schemeItem.PhaseTurn.add(phaseTurnItem);
					}
					this.Scheme.add(schemeItem);
				}
			}
			
//			for (int i = 0; i < json.getJSONArray("Scheme").size(); i++) {
//				JSONObject item = json.getJSONArray("Scheme").getJSONObject(i);
//				SchemeItem schemeItem = new SchemeItem();
//				schemeItem.SchemeName = item.getString("SchemeName");
//				schemeItem.SchemeID = item.getIntValue("SchemeID");
//				schemeItem.PhaseDiff = item.getIntValue("PhaseDiff");
//				schemeItem.PhaseTableID = item.getIntValue("PhaseTableID");
//				schemeItem.ChannelTableID = item.getIntValue("ChannelTableID");
//				schemeItem.CycleTime = item.getIntValue("CycleTime");
//				for (int j = 0; j < item.getJSONArray("GreenSignalRatio").size(); j++) {
//					JSONObject item1 = item.getJSONArray("GreenSignalRatio").getJSONObject(j);
//					GreenSignalRatioItem greenSignalRatioItem = new GreenSignalRatioItem();
//					greenSignalRatioItem.PhaseID = item1.getIntValue("PhaseID");
//					greenSignalRatioItem.GreenSignalRationTime = item1.getIntValue("GreenSignalRationTime");
//					greenSignalRatioItem.IsCoordinate = item1.getIntValue("IsCoordinate");
//					schemeItem.GreenSignalRatio.add(greenSignalRatioItem);
//				}
//				for (int j = 0; j < item.getJSONArray("PhaseTurn").size(); j++) {
//					JSONObject item1 = item.getJSONArray("PhaseTurn").getJSONObject(j);
//					PhaseTurnItem phaseTurnItem = new PhaseTurnItem();
//					phaseTurnItem.CircleID = item1.getIntValue("CircleID");
//					for (int k = 0; k < item1.getJSONArray("TurnArray").size(); k++) {
//						int v = item1.getJSONArray("TurnArray").getIntValue(k);
//						phaseTurnItem.TurnArray.add(v);
//					}
//					schemeItem.PhaseTurn.add(phaseTurnItem);
//				}
//				this.Scheme.add(schemeItem);
//			}
			//System.out.println("this.Scheme size = "+this.Scheme.size());
			////////////////////////////////////////////////////////////////////////////
			this.SystemParam.BootYellowLightTime = json.getJSONObject("SystemParam").getIntValue("BootYellowLightTime");
			this.SystemParam.BootAllRedTime = json.getJSONObject("SystemParam").getIntValue("BootAllRedTime");
			this.SystemParam.TransCycle = json.getJSONObject("SystemParam").getIntValue("TransCycle");
			this.SystemParam.FluxCollectCycle = json.getJSONObject("SystemParam").getIntValue("FluxCollectCycle");
			this.SystemParam.CollectCycleUnit = json.getJSONObject("SystemParam").getString("CollectCycleUnit");
			////////////////////////////////////////////////////////////////////////////
			//System.out.println("this.VehicleDetector org size = "+json.getJSONArray("VehicleDetector").size());
			this.VehicleDetector.clear();
			for (int i = 0; i < json.getJSONArray("VehicleDetector").size(); i++) {
				JSONObject item = json.getJSONArray("VehicleDetector").getJSONObject(i);
				VehicleDetectorItem vehicleDetectorItem = new VehicleDetectorItem();
				vehicleDetectorItem.VehicleDetectorNumber = item.getIntValue("VehicleDetectorNumber");
				vehicleDetectorItem.VehicleDetectorCallPhase = item.getIntValue("VehicleDetectorCallPhase");
				vehicleDetectorItem.VehicleDetectorNoActivity = item.getIntValue("VehicleDetectorNoActivity");
				vehicleDetectorItem.VehicleDetectorMaxPresence = item.getIntValue("VehicleDetectorMaxPresence");
				vehicleDetectorItem.VehicleDetectorErraticCounts = item.getIntValue("VehicleDetectorErraticCounts");
				vehicleDetectorItem.VehicleDetectorFailTime = item.getIntValue("VehicleDetectorFailTime");
				this.VehicleDetector.add(vehicleDetectorItem);
			}
			//System.out.println("this.VehicleDetector size = "+this.VehicleDetector.size());
			////////////////////////////////////////////////////////////////////////////

		} catch (Exception ex) {
			System.out.println("HikAllConfig fromJson err: " + ex.toString());
		}
	}
	////////////////////////////////////////////////////////////////////////////////////////////////

	public void resetAllItems() {
		ChannelName.clear();
		ChannelTable.clear();
		CountdownParam.reset();
		DayPlan.clear();
		DetectParam.reset();
		FollowPhaseTable.clear();
		PhaseTable.clear();
		Schedule.clear();
		Scheme.clear();
		SystemParam.reset();
		VehicleDetector.clear();
	}
	// ChannelName - 001
	// 清空重建，逻辑正确
	public JSONObject getChannelName() {
		JSONObject rtnobj = new JSONObject();
		JSONArray array = new JSONArray();
		for(int i=0;i<ChannelName.size();i++) {
			array.add(ChannelName.get(i)._getItem());
		}
		rtnobj.put("rows", array);
		rtnobj.put("success", "ok");
		return rtnobj;
	}
	public JSONObject setChannelName(JSONObject data) {
		JSONObject retobj = new JSONObject();
		if(data==null) {
			retobj.put("success", "");
			return retobj;
		}
		JSONArray array = data.getJSONArray("rows");
		ChannelName.clear();
		for(int i=0;i<array.size();i++) {
			ChannelNameItem item = new ChannelNameItem();
			item.setItem(array.getJSONObject(i));
			ChannelName.add(item);
		}
		retobj.put("success", "ok");
		return retobj;
	}
	// ChannelTable - 002
	public JSONObject getChannelTable() {
		JSONObject rtnobj = new JSONObject();
		JSONArray array = new JSONArray();
		for(int i=0;i<ChannelTable.size();i++) {
			array.add(ChannelTable.get(i)._getItem());
		}
		rtnobj.put("rows", array);
		rtnobj.put("success", "ok");
		return rtnobj;
	}
	
	public JSONObject setChannelTable(JSONObject data) {
		JSONObject retobj = new JSONObject();
		if(data==null) {
			retobj.put("success", "");
			return retobj;
		}
		int channeltableID = data.getIntValue("ChannelTableID");
		
		for(int i=0;i<CHANNELTABLE_MAX;i++) {
			if(channeltableID==(i+1)) {
				JSONArray array = data.getJSONArray("rows");
				if(array.size()==0) {
					ChannelTableItem item = ChannelTable.get(i);
					item.reset(i+1);
				}else {
					JSONObject obj = array.getJSONObject(0);
					ChannelTableItem item = ChannelTable.get(i);
					item.setItem(obj);
					item.checkChannelTableID(channeltableID);
				}
				break;
			}
//			else if(invalidScheduleID>0){
//				if(i+1 >= invalidScheduleID) {
//					ScheduleItem item = Schedule.get(i);
//					item.reset(i+1);
//				}
//			}
		}
		retobj.put("success", "ok");
		return retobj;
	}	
	public JSONObject setChannelTableOrg(JSONObject data) {
		JSONObject retobj = new JSONObject();
		if(data==null) {
			retobj.put("success", "");
			return retobj;
		}
		JSONArray array = data.getJSONArray("rows");
		//ChannelTable.clear();
		for(int i=0;i<array.size();i++) {
			ChannelTableItem item = new ChannelTableItem();
			item.setItem(array.getJSONObject(i));
			ChannelTable.add(item);
		}
		retobj.put("success", "ok");
		return retobj;
	}
	// CountdownParam - 003
	public JSONObject getCountdownParam() {
		JSONObject rtnobj = new JSONObject();
		rtnobj.put("CountdownParam", CountdownParam._getItem());
		rtnobj.put("success", "ok");
		return rtnobj;
	}
	public JSONObject setCountdownParam(JSONObject data) {
		JSONObject retobj = new JSONObject();
		if(data==null) {
			retobj.put("success", "");
			return retobj;
		}
		CountdownParam.setItem(data);
		retobj.put("success", "ok");
		return retobj;
	}
	// DayPlan - 004
	public JSONObject getDayPlan() {
		JSONObject rtnobj = new JSONObject();
		JSONArray array = new JSONArray();
		for(int i=0;i<DayPlan.size();i++) {
			array.add(DayPlan.get(i)._getItem());
		}
		rtnobj.put("rows", array);
		rtnobj.put("success", "ok");
		return rtnobj;
	}
	public JSONObject setDayPlan(JSONObject data) {
		JSONObject retobj = new JSONObject();
		if(data==null) {
			retobj.put("success", "");
			return retobj;
		}
		int dayplanID = data.getIntValue("DayPlanID");
		//int invalidScheduleID = data.getIntValue("InvalidID");

		// 仅仅更新修改的项
		for(int i=0;i<DAYPLAN_MAX;i++) {
			if(dayplanID==(i+1)) {
				JSONArray array = data.getJSONArray("rows");
				if(array.size()==0) {	// 清空
					DayPlanItem item = DayPlan.get(i);
					item.reset(i+1);
				}else {	// 修改
					JSONObject obj = array.getJSONObject(0);
					DayPlanItem item = DayPlan.get(i);
					item.setItem(obj);
					item.checkDayplanId(i+1);
				}
				break;
				//Schedule.set(i+1, item);
			}
//			else if(invalidScheduleID>0){
//				if(i+1 >= invalidScheduleID) {
//					ScheduleItem item = Schedule.get(i);
//					item.reset(i+1);
//				}
//			}
		}

		retobj.put("success", "ok");
		return retobj;
	}
	public JSONObject setDayPlanOrg(JSONObject data) {
		JSONObject retobj = new JSONObject();
		if(data==null) {
			retobj.put("success", "");
			return retobj;
		}
		JSONArray array = data.getJSONArray("rows");
		DayPlan.clear();
		for(int i=0;i<array.size();i++) {
			DayPlanItem item = new DayPlanItem();
			item.setItem(array.getJSONObject(i));
			DayPlan.add(item);
		}
		retobj.put("success", "ok");
		return retobj;
	}
	// DetectParam - 005
	public JSONObject getDetectParam() {
		JSONObject rtnobj = new JSONObject();		
		rtnobj.put("DetectParam", DetectParam._getItem());
		rtnobj.put("success", "ok");
		return rtnobj;
	}
	public JSONObject setDetectParam(JSONObject data) {
		JSONObject retobj = new JSONObject();
		if(data==null) {
			retobj.put("success", "");
			return retobj;
		}
		DetectParam.setItem(data);
		retobj.put("success", "ok");
		return retobj;
	}
	// FollowPhaseTable - 006
	public JSONObject getFollowPhaseTable() {
		JSONObject rtnobj = new JSONObject();
		JSONArray array = new JSONArray();
		for(int i=0;i<FollowPhaseTable.size();i++) {
			array.add(FollowPhaseTable.get(i)._getItem());
		}
		rtnobj.put("rows", array);
		rtnobj.put("success", "ok");
		return rtnobj;
	}
	public JSONObject setFollowPhaseTable(JSONObject data) {
		JSONObject retobj = new JSONObject();
		if(data==null) {
			retobj.put("success", "");
			return retobj;
		}
		JSONArray array = data.getJSONArray("rows");
		//ChannelName.clear();
		for(int i=0;i<array.size();i++) {
			FollowPhaseTableItem item = new FollowPhaseTableItem();
			item.setItem(array.getJSONObject(i));
			FollowPhaseTable.add(item);
		}
		retobj.put("success", "ok");
		return retobj;
	}
	// PhaseTable - 007
	public JSONObject getPhaseTable() {
		JSONObject rtnobj = new JSONObject();
		JSONArray array = new JSONArray();
		for(int i=0;i<PhaseTable.size();i++) {
			array.add(PhaseTable.get(i)._getItem());
		}
		rtnobj.put("rows", array);
		rtnobj.put("success", "ok");
		return rtnobj;
	}
	public JSONObject setPhaseTable(JSONObject data) {
		JSONObject retobj = new JSONObject();
		if(data==null) {
			retobj.put("success", "");
			return retobj;
		}
		int phasetableID = data.getIntValue("PhaseTableID");
		
		for(int i=0;i<PHASETABLE_MAX;i++) {
			if(phasetableID==(i+1)) {
				JSONArray array = data.getJSONArray("rows");
				if(array.size()==0) {
					PhaseTableItem item = PhaseTable.get(i);
					item.reset(i+1);
				}else {
					JSONObject obj = array.getJSONObject(0);
					PhaseTableItem item = PhaseTable.get(i);
					item.setItem(obj);
					item.checkPhaseTableId(phasetableID);
				}
				break;
			}
//			else if(invalidScheduleID>0){
//				if(i+1 >= invalidScheduleID) {
//					ScheduleItem item = Schedule.get(i);
//					item.reset(i+1);
//				}
//			}
		}
		retobj.put("success", "ok");
		return retobj;
	}	
	public JSONObject setPhaseTableOrg(JSONObject data) {
		JSONObject retobj = new JSONObject();
		if(data==null) {
			retobj.put("success", "");
			return retobj;
		}
		JSONArray array = data.getJSONArray("rows");
		PhaseTable.clear();
		for(int i=0;i<array.size();i++) {
			PhaseTableItem item = new PhaseTableItem();
			item.setItem(array.getJSONObject(i));
			PhaseTable.add(item);
		}
		retobj.put("success", "ok");
		return retobj;
	}
	// Schedule - 008
	public JSONObject getSchedule() {
		JSONObject rtnobj = new JSONObject();
		JSONArray array = new JSONArray();
		for(int i=0;i<Schedule.size();i++) {
			array.add(Schedule.get(i)._getItem());
		}
		rtnobj.put("rows", array);
		rtnobj.put("success", "ok");
		return rtnobj;
	}
	protected boolean checkExisted(List<Integer> items, int id) {
		if(items==null) return false;
		if(items.size()==0) return false;
		for(int i=0;i<items.size();i++) {
			if(id == items.get(i)) return true;
		}
		return false;
	}
	public JSONObject setSchedule(JSONObject data) {
		JSONObject retobj = new JSONObject();
		if(data==null) {
			retobj.put("success", "");
			return retobj;
		}
		//JSONArray array = data.getJSONArray("rows");
		int scheduleID = data.getIntValue("ScheduleID");
		int invalidScheduleID = data.getIntValue("InvalidID");

		
		for(int i=0;i<SCHEDULES_MAX;i++) {
			if(scheduleID==(i+1)) {
				JSONArray array = data.getJSONArray("rows");
				JSONObject obj = array.getJSONObject(0);
				ScheduleItem item = Schedule.get(i);
				item.setItem(obj);
				item.checkScheduleId(i+1);
				//Schedule.set(i+1, item);
			}else if(invalidScheduleID>0){
				if(i+1 >= invalidScheduleID) {
					ScheduleItem item = Schedule.get(i);
					item.reset(i+1);
				}
			}
		}
//		for(int i=0;i<array.size();i++) {
//			ScheduleItem item = new ScheduleItem();
//			JSONObject obj = array.getJSONObject(i);
//			item.setItem(obj);
//			if(Schedule.get(i)!=null) {
//				
//			}
//			Schedule.add(item);
//		}
		retobj.put("success", "ok");
		return retobj;
	}
	public JSONObject setScheduleOrg(JSONObject data) {
		JSONObject retobj = new JSONObject();
		if(data==null) {
			retobj.put("success", "");
			return retobj;
		}
		JSONArray array = data.getJSONArray("rows");
		Schedule.clear();
		for(int i=0;i<array.size();i++) {
			ScheduleItem item = new ScheduleItem();
			JSONObject obj = array.getJSONObject(i);
			item.setItem(obj);
			Schedule.add(item);
		}
		retobj.put("success", "ok");
		return retobj;
	}
	// Scheme - 009
	public JSONObject getScheme() {
		JSONObject rtnobj = new JSONObject();
		JSONArray array = new JSONArray();
		for(int i=0;i<Scheme.size();i++) {
			array.add(Scheme.get(i)._getItem());
		}
		rtnobj.put("rows", array);
		rtnobj.put("success", "ok");
		return rtnobj;
	}
	public JSONObject setScheme(JSONObject data) {
		JSONObject retobj = new JSONObject();
		if(data==null) {
			retobj.put("success", "");
			return retobj;
		}
		int schemeID = data.getIntValue("SchemeID");
		
		for(int i=0;i<SCHEME_MAX;i++) {
			if(schemeID==(i+1)) {
				JSONArray array = data.getJSONArray("rows");
				if(array.size()==0) {
					SchemeItem item = Scheme.get(i);
					item.reset(i+1);
				}else {
					JSONObject obj = array.getJSONObject(0);
					SchemeItem item = Scheme.get(i);
					item.setItem(obj);
					item.checkSchemeID(schemeID);
				}
				break;
			}
//			else if(invalidScheduleID>0){
//				if(i+1 >= invalidScheduleID) {
//					ScheduleItem item = Schedule.get(i);
//					item.reset(i+1);
//				}
//			}
		}
		retobj.put("success", "ok");
		return retobj;
	}
	public JSONObject setSchemeOrg(JSONObject data) {
		JSONObject retobj = new JSONObject();
		if(data==null) {
			retobj.put("success", "");
			return retobj;
		}
		JSONArray array = data.getJSONArray("rows");
		Scheme.clear();
		for(int i=0;i<array.size();i++) {
			SchemeItem item = new SchemeItem();
			item.setItem(array.getJSONObject(i));
			Scheme.add(item);
		}
		retobj.put("success", "ok");
		return retobj;
	}
	// SystemParam - 010
	public JSONObject getSystemParam() {
		JSONObject rtnobj = new JSONObject();
		rtnobj.put("SystemParam", SystemParam._getItem());
		rtnobj.put("success", "ok");
		return rtnobj;
	}
	public JSONObject setSystemParam(JSONObject data) {
		JSONObject retobj = new JSONObject();
		if(data==null) {
			retobj.put("success", "");
			return retobj;
		}
		SystemParam.setItem(data);
		retobj.put("success", "ok");
		return retobj;
	}
	// VehicleDetector - 011
	public JSONObject getVehicleDetector() {
		JSONObject rtnobj = new JSONObject();
		JSONArray array = new JSONArray();
		for(int i=0;i<VehicleDetector.size();i++) {
			array.add(VehicleDetector.get(i)._getItem());
		}
		rtnobj.put("rows", array);
		rtnobj.put("success", "ok");
		return rtnobj;
	}
	public JSONObject setVehicleDetector(JSONObject data) {
		JSONObject retobj = new JSONObject();
		if(data==null) {
			retobj.put("success", "");
			return retobj;
		}
		JSONArray array = data.getJSONArray("rows");
		VehicleDetector.clear();
		for(int i=0;i<array.size();i++) {
			VehicleDetectorItem item = new VehicleDetectorItem();
			item.setItem(array.getJSONObject(i));
			VehicleDetector.add(item);
		}
		retobj.put("success", "ok");
		return retobj;
	}
	
	public class ChannelNameItem {
		public ChannelNameItem() {
			ChannelID = 0;
			Name = "";
		}

		public int ChannelID;
		public String Name;
		public JSONObject _getItem() {
			JSONObject objitem = new JSONObject();
			objitem.put("ChannelID", ChannelID);
			objitem.put("Name", Name);
			return objitem;
		}
		public void setItem(JSONObject item) {
			if(item==null) return;
			ChannelID = item.getIntValue("ChannelID");
			Name = item.getString("Name");
		}
		public void reset() {
			ChannelID = 0;
			Name = "";
		}
	}

	public class ChannelTableItem {
		public ChannelTableItem() {
			ChannelTableID = 0;
		}

		public int ChannelTableID;
		public List<ChannelTableItemParam> ChannelList = new ArrayList<ChannelTableItemParam>();// 最多32项
		
		public JSONObject _getItem() {
			JSONObject objitem = new JSONObject();
			JSONArray array = new JSONArray();
			objitem.put("ChannelTableID", ChannelTableID);
			for(int i=0;i<ChannelList.size();i++) {
				JSONObject item = ChannelList.get(i)._getItem();
				array.add(item);
			}
			objitem.put("rows", array);
			return objitem;
		}
		public void setItem(JSONObject item) {
			if(item==null) return;
			ChannelTableID = item.getIntValue("ChannelTableID");
			JSONArray array = item.getJSONArray("rows");
			if(array == null) return;
			ChannelList.clear();
			for(int i=0;i<array.size();i++) {
				JSONObject subitem = array.getJSONObject(i);
				ChannelTableItemParam paramitem = new ChannelTableItemParam();
				paramitem.setItem(subitem);
				ChannelList.add(paramitem);
			}
		}
		public void reset() {
			ChannelTableID = 0;
			ChannelList.clear();
		}
		public void reset(int tableid) {
			ChannelTableID = tableid;
			ChannelList.clear();
		}
		public void checkChannelTableID(int tableid) {
			if(ChannelTableID!=tableid)ChannelTableID = tableid;
		}
	}

	public class ChannelTableItemParam {
		public ChannelTableItemParam() {
			ChannelID = 0;
			ControlType = "NO_USE";
			ControllerPhaseID = 0;
		}

		public int ChannelID;
		public String ControlType; // "VEHICLE" "PEDESTRIAN" "FOLLOW" "PEDESTRIAN_FOLLOW" "NO_USE"
		public int ControllerPhaseID;
		
		public JSONObject _getItem() {
			JSONObject objitem = new JSONObject();
			objitem.put("ChannelID", ChannelID);
			objitem.put("ControlType", ControlType);
			objitem.put("ControllerPhaseID", ControllerPhaseID);
			return objitem;
		}
		public void setItem(JSONObject item) {
			if(item==null) return;
			ChannelID = item.getIntValue("ChannelID");
			ControlType = item.getString("ControlType");
			ControllerPhaseID = item.getIntValue("ControllerPhaseID");
		}
		public void reset() {
			ChannelID = 0;
			ControlType = "NO_USE";
			ControllerPhaseID = 0;
		}
	}

	public class _CountdownParam {
		public _CountdownParam() {
			CountDownMode = "AUTO_LEARN";
			FreeGreenTime = 1;
			Option = 0;
			PulseGreenTime = 0;
			PulseRedTime = 0;
			RedFlashSec = 0;
		}

		public String CountDownMode; // AUTO_LEARN、PULSE_WHOLE、PULSE_HALF、GB_2014、LES、HISENSE、GB_2004
		public int FreeGreenTime;// 感应检测时间-秒
		public int Option;// 黄灯是否闪烁 0：否 1： 是
		public int PulseGreenTime;// 绿灯倒计时间-秒 **必须小于 FreeGreenTime
		public int PulseRedTime;// 红灯倒计时间-秒
		public int RedFlashSec;// 红灯倒数闪烁时间-秒
		public List<Integer> ChannelFlag = new ArrayList<Integer>();// 通道是否发送脉冲 0：不发送 1：发送
		public List<CountdownCfgItem> CountdownCfg = new ArrayList<CountdownCfgItem>();
		
		
//		public JSONObject getItem(List<ChannelNameItem> channelNamelist) {
//			if(channelNamelist==null) return getItem();
//			JSONObject objitem = new JSONObject();
//			JSONArray arrayFlag = new JSONArray();
//			JSONArray arrayCountdown = new JSONArray();
//			objitem.put("CountDownMode", CountDownMode);
//			objitem.put("FreeGreenTime", FreeGreenTime);
//			objitem.put("Option", Option);
//			objitem.put("PulseGreenTime", PulseGreenTime);
//			objitem.put("PulseRedTime", PulseRedTime);
//			objitem.put("RedFlashSec", RedFlashSec);
//			arrayFlag.add(ChannelFlag);
//			objitem.put("ChannelFlag", arrayFlag);
//			for(int i=0;i<CountdownCfg.size();i++) {
//				JSONObject item = CountdownCfg.get(i).getItem(channelNamelist);
//				arrayCountdown.add(item);
//			}
//			objitem.put("rowsCountdown", arrayCountdown);
//			return objitem;
//		}
		
		public JSONObject _getItem() {
			JSONObject objitem = new JSONObject();
			JSONArray arrayFlag = new JSONArray();
			JSONArray arrayCountdown = new JSONArray();
			objitem.put("CountDownMode", CountDownMode);
			objitem.put("FreeGreenTime", FreeGreenTime);
			objitem.put("Option", Option);
			objitem.put("PulseGreenTime", PulseGreenTime);
			objitem.put("PulseRedTime", PulseRedTime);
			objitem.put("RedFlashSec", RedFlashSec);
			arrayFlag.add(ChannelFlag);
			objitem.put("ChannelFlag", arrayFlag);
			for(int i=0;i<CountdownCfg.size();i++) {
				JSONObject item = CountdownCfg.get(i)._getItem();
				arrayCountdown.add(item);
			}
			objitem.put("rowsCountdown", arrayCountdown);
			return objitem;
		}

		public void setItem(JSONObject item) {
			if(item==null) return;
			CountDownMode = item.getString("CountDownMode");
			FreeGreenTime = item.getIntValue("FreeGreenTime");
			Option = item.getIntValue("Option");
			PulseGreenTime = item.getIntValue("PulseGreenTime");
			PulseRedTime = item.getIntValue("PulseRedTime");
			RedFlashSec = item.getIntValue("RedFlashSec");
			ChannelFlag.clear();
			ChannelFlag = item.getJSONArray("ChannelFlag").toJavaList(Integer.class);
			
			JSONArray array = item.getJSONArray("rowsCountdown");
			if(array == null) return;
			CountdownCfg.clear();
			for(int i=0;i<array.size();i++) {
				JSONObject subitem = array.getJSONObject(i);
				CountdownCfgItem paramitem = new CountdownCfgItem();
				paramitem.setItem(subitem);
				CountdownCfg.add(paramitem);
			}
		}
		public void reset() {
			CountDownMode = "AUTO_LEARN";
			FreeGreenTime = 1;
			Option = 0;
			PulseGreenTime = 0;
			PulseRedTime = 0;
			RedFlashSec = 0;
			ChannelFlag.clear();
			CountdownCfg.clear();
		}
	}

	public class CountdownCfgItem {
		public CountdownCfgItem() {
			DeviceId = 0;
			ControllerType = "NO_USE";
		}

		//private String DeviceName="";
		public int DeviceId;// 倒计时牌ID
		public String ControllerType;// "VEHICLE" "PEDESTRIAN" "FOLLOW" "PEDESTRIAN_FOLLOW" "NO_USE"
		public List<Integer> ControllerID = new ArrayList<Integer>();// 控制源ID
		
//		protected String getChannelNameByDeviceId(int devId, List<ChannelNameItem> channelNamelist) {
//			String ret = "";
//			if(channelNamelist==null)return ret;
//			for(int i=0;i<channelNamelist.size();i++) {
//				ChannelNameItem nameitem = channelNamelist.get(i);
//				if(nameitem.ChannelID==devId) {
//					ret = nameitem.Name;
//					break;
//				}
//			}
//			return ret;
//		}
		
//		public JSONObject getItem(List<ChannelNameItem> channelNamelist) {
//			if(channelNamelist==null)return getItem();
//			JSONObject objitem = new JSONObject();
//			objitem.put("DeviceId", DeviceId);
//			objitem.put("DeviceName", getChannelNameByDeviceId(DeviceId, channelNamelist));
//			objitem.put("ControllerType", ControllerType);
//			objitem.put("ControllerID", ControllerID);
//			return objitem;
//		}
		
		public JSONObject _getItem() {
			JSONObject objitem = new JSONObject();
			//JSONArray array = new JSONArray();
			objitem.put("DeviceId", DeviceId);
			//objitem.put("DeviceName", DeviceName);
			objitem.put("ControllerType", ControllerType);
			objitem.put("ControllerID", ControllerID);
			
			System.out.println("CountdownCfgItem - "+objitem.toJSONString());
			return objitem;
		}
		protected void setControllerIDByValidArray(List<Integer> validArray) {
			ControllerID.clear();
			for(int i=0;i<32;i++) ControllerID.add(0);
			for(int i=0;i<validArray.size();i++) {
				int index = validArray.get(i);
				ControllerID.set(index, 1);
			}
		}
		public void setItem(JSONObject item) {
			if(item==null) return;
			DeviceId = item.getIntValue("DeviceId");
			ControllerType = item.getString("ControllerType");
//			if(item.containsKey("ValidControllerID")) {
//				List<Integer> validArray = item.getJSONArray("ValidControllerID").toJavaList(Integer.class);
//				setControllerIDByValidArray(validArray);
//			}else{
			if(item.getJSONArray("ControllerID")==null)ControllerID.clear();
			else ControllerID = item.getJSONArray("ControllerID").toJavaList(Integer.class);

		}
		public void reset() {
			DeviceId = 0;
			ControllerType = "NO_USE";
			ControllerID.clear();
		}
	}

	public class DayPlanItem {
		public DayPlanItem() {
			DayPlanID = 0;
			DayPlanName = "";
		}

		public int DayPlanID;
		public String DayPlanName;// 日计划名称
		public List<TimeIntervalItem> TimeInterval = new ArrayList<TimeIntervalItem>();// 最多24个时段
		
		public JSONObject _getItem() {
			JSONObject objitem = new JSONObject();
			JSONArray array = new JSONArray();
			objitem.put("DayPlanID", DayPlanID);
			objitem.put("DayPlanName", DayPlanName);
			for(int i=0;i<TimeInterval.size();i++) {
				JSONObject item = TimeInterval.get(i)._getItem();
				array.add(item);
			}
			objitem.put("rows", array);
			return objitem;
		}
		public void setItem(JSONObject item) {
			if(item==null) return;
			DayPlanID = item.getIntValue("DayPlanID");
			DayPlanName = item.getString("DayPlanName");
			JSONArray array = item.getJSONArray("rows");
			if(array == null) return;
			TimeInterval.clear();
			for(int i=0;i<array.size();i++) {
				JSONObject subitem = array.getJSONObject(i);
				TimeIntervalItem paramitem = new TimeIntervalItem();
				paramitem.setItem(subitem);
				TimeInterval.add(paramitem);
			}
		}
		public void reset() {
			DayPlanID = 0;
			DayPlanName = "";
			TimeInterval.clear();
		}	
		public void reset(int dayplanid) {
			DayPlanID = dayplanid;
			DayPlanName = "";
			TimeInterval.clear();
		}
		public void checkDayplanId(int dayplanid) {
			if(DayPlanID!=dayplanid) DayPlanID = dayplanid;
		}
	}

	public class TimeIntervalItem {
		public TimeIntervalItem() {
			TimeID = 0;
			SchemeID = 0;
			ControlType = "SYSTEM_CONTROL";
			StartTime = "00:00";
		}

		public int TimeID;
		public int SchemeID;
		public String ControlType;// SYSTEM_CONTROL:系统控制 FIX_PERIOD_CONTROL:定周期控制 SENSE_CONTROL:感应控制
									// COORDINATE_CONTROL:协调感应控制 ADAPTIVE_CONTROL:自适应控制 YELLOW_FLASH_CONTROL:黄闪控制
									// ALL_RED_CONTROL:全红控制 OFF_CONTROL:关灯控制
		public String StartTime;// 第一个时段必须为"00:00"
		
		public JSONObject _getItem() {
			JSONObject objitem = new JSONObject();
			objitem.put("TimeID", TimeID);
			objitem.put("SchemeID", SchemeID);
			objitem.put("ControlType", ControlType);
			objitem.put("StartTime", StartTime);
			
			return objitem;
		}
		public void setItem(JSONObject item) {
			if(item==null) return;
			TimeID = item.getIntValue("TimeID");
			SchemeID = item.getIntValue("SchemeID");
			ControlType = item.getString("ControlType");
			StartTime = item.getString("StartTime");
		}
		public void reset() {
			TimeID = 0;
			SchemeID = 0;
			ControlType = "SYSTEM_CONTROL";
			StartTime = "00:00";
		}
	}

	public class _DetectParam {// 每项取值0或1
		public _DetectParam() {
			ErrorDetectSwitch = 0;
			CurrentAlarmSwitch = 0;
			VoltageAlarmSwitch = 0;
			CurrentAlarmAndProcessSwitch = 0;
			VoltageAlarmAndProcessSwitch = 0;
			WatchdogSwitch = 0;
			GpsSwitch = 0;
			PhaseTakeOverSwtich = 0;
		}

		public int ErrorDetectSwitch;// 故障检测总开关
		public int CurrentAlarmSwitch;// 电流故障报警
		public int VoltageAlarmSwitch;// 电压故障报警
		public int CurrentAlarmAndProcessSwitch;// 电流故障报警并处理
		public int VoltageAlarmAndProcessSwitch;// 电压故障报警并处理
		public int WatchdogSwitch;// WatchDog
		public int GpsSwitch;// GPS
		public int PhaseTakeOverSwtich;// 相位接管开关
		
		public JSONObject _getItem() {
			JSONObject objitem = new JSONObject();
			objitem.put("ErrorDetectSwitch", ErrorDetectSwitch);
			objitem.put("CurrentAlarmSwitch", CurrentAlarmSwitch);
			objitem.put("VoltageAlarmSwitch", VoltageAlarmSwitch);
			objitem.put("CurrentAlarmAndProcessSwitch", CurrentAlarmAndProcessSwitch);
			objitem.put("VoltageAlarmAndProcessSwitch", VoltageAlarmAndProcessSwitch);
			objitem.put("WatchdogSwitch", WatchdogSwitch);
			objitem.put("GpsSwitch", GpsSwitch);
			objitem.put("PhaseTakeOverSwtich", PhaseTakeOverSwtich);
			
			return objitem;
		}
		public void setItem(JSONObject item) {
			if(item==null) return;
			ErrorDetectSwitch = item.getIntValue("ErrorDetectSwitch");
			CurrentAlarmSwitch = item.getIntValue("CurrentAlarmSwitch");
			VoltageAlarmSwitch = item.getIntValue("VoltageAlarmSwitch");
			CurrentAlarmAndProcessSwitch = item.getIntValue("CurrentAlarmAndProcessSwitch");
			VoltageAlarmAndProcessSwitch = item.getIntValue("VoltageAlarmAndProcessSwitch");
			WatchdogSwitch = item.getIntValue("WatchdogSwitch");
			GpsSwitch = item.getIntValue("GpsSwitch");
			PhaseTakeOverSwtich = item.getIntValue("PhaseTakeOverSwtich");
		}
		public void reset() {
			ErrorDetectSwitch = 0;
			CurrentAlarmSwitch = 0;
			VoltageAlarmSwitch = 0;
			CurrentAlarmAndProcessSwitch = 0;
			VoltageAlarmAndProcessSwitch = 0;
			WatchdogSwitch = 0;
			GpsSwitch = 0;
			PhaseTakeOverSwtich = 0;
		}
	}

	public class FollowPhaseTableItem {
		public FollowPhaseTableItem() {
			FollowPhaseTableID = 0;
		}

		public int FollowPhaseTableID;// 跟随相位表号
		public List<FollowPhaseItem> FollowPhaseList = new ArrayList<FollowPhaseItem>();// 跟随相位，最多16个跟随相位
		
		public JSONObject _getItem() {
			JSONObject objitem = new JSONObject();
			JSONArray array = new JSONArray();
			objitem.put("FollowPhaseTableID", FollowPhaseTableID);
			for(int i=0;i<FollowPhaseList.size();i++) {
				JSONObject item = FollowPhaseList.get(i)._getItem();
				array.add(item);
			}
			objitem.put("rows", array);
			return objitem;
		}
		public void setItem(JSONObject item) {
			if(item==null) return;
			FollowPhaseTableID = item.getIntValue("FollowPhaseTableID");
			JSONArray array = item.getJSONArray("rows");
			if(array == null) return;
			FollowPhaseList.clear();
			for(int i=0;i<array.size();i++) {
				JSONObject subitem = array.getJSONObject(i);
				FollowPhaseItem paramitem = new FollowPhaseItem();
				paramitem.setItem(subitem);
				FollowPhaseList.add(paramitem);
			}
		}
		public void reset() {
			FollowPhaseTableID = 0;
			FollowPhaseList.clear();
		}
	}

	public class FollowPhaseItem {
		public FollowPhaseItem() {
			FollowPhaseID = 0;
		}

		public int FollowPhaseID;
		public List<Integer> MotherPhase = new ArrayList<Integer>();// 主相位
		
		public JSONObject _getItem() {
			JSONObject objitem = new JSONObject();
			objitem.put("FollowPhaseID", FollowPhaseID);
			objitem.put("MotherPhase", MotherPhase);
			return objitem;
		}
		public void setItem(JSONObject item) {
			if(item==null) return;
			FollowPhaseID = item.getIntValue("FollowPhaseID");
			MotherPhase = item.getJSONArray("MotherPhase").toJavaList(Integer.class);
		}
		public void reset() {
			FollowPhaseID = 0;
			MotherPhase.clear();
		}
	}

	public class PhaseTableItem {
		public PhaseTableItem() {
			PhaseTableID = 0;
		}

		public int PhaseTableID;// 相位表号
		public List<PhaseItem> PhaseList = new ArrayList<PhaseItem>();// 相位，最多16个相位
		
		public JSONObject _getItem() {
			JSONObject objitem = new JSONObject();
			JSONArray array = new JSONArray();
			objitem.put("PhaseTableID", PhaseTableID);
			for(int i=0;i<PhaseList.size();i++) {
				JSONObject item = PhaseList.get(i)._getItem();
				array.add(item);
			}
			objitem.put("rows", array);
			return objitem;
		}
		public void setItem(JSONObject item) {
			if(item==null) return;
			PhaseTableID = item.getIntValue("PhaseTableID");
			JSONArray array = item.getJSONArray("rows");
			if(array == null) return;
			PhaseList.clear();
			for(int i=0;i<array.size();i++) {
				JSONObject subitem = array.getJSONObject(i);
				PhaseItem paramitem = new PhaseItem();
				paramitem.setItem(subitem);
				PhaseList.add(paramitem);
			}
		}
		public void reset() {
			PhaseTableID = 0;
			PhaseList.clear();
		}
		public void reset(int phasetableid) {
			PhaseTableID = phasetableid;
			PhaseList.clear();
		}
		public void checkPhaseTableId(int phasetableid) {
			if(PhaseTableID != phasetableid) PhaseTableID = phasetableid;
		}
	}

	public class PhaseItem {
		public PhaseItem() {
			PhaseID = 0;
			PedestrianPassTime = 0;
			PedestrianClearTime = 0;
			MinGreen = 0;
			UnitExtendGreen = 0;
			MaxGreen_1 = 0;
			MaxGreen_2 = 0;
			YellowTime = 0;
			AllRedTime = 0;
			CircleID = 0;
			GreenLightTime = 0;
			AutoRequest_Vehicle = 0;
			AutoRequest_Pedestrian = 0;
			Direction = "";
		}

		public int PhaseID;
		public int PedestrianPassTime;// 行人放行时间
		public int PedestrianClearTime;// 行人清空时间
		public int MinGreen;// 最小绿灯时间
		public int UnitExtendGreen;// 延长绿
		public int MaxGreen_1;// 最大绿灯时间1
		public int MaxGreen_2;// 最大绿灯时间2
		public int YellowTime;// 黄灯时间
		public int AllRedTime;// 全红时间
		public int CircleID;// 环号
		public List<Integer> PhaseConcurrency = new ArrayList<Integer>();// 并发相位
		public int GreenLightTime;// 绿闪时间
		public int AutoRequest_Vehicle;// 自动请求 机动车
		public int AutoRequest_Pedestrian;// 自动请求 行人
		public String Direction;
		
		public JSONObject _getItem() {
			JSONObject objitem = new JSONObject();
			objitem.put("PhaseID", PhaseID);
			objitem.put("PedestrianPassTime", PedestrianPassTime);
			objitem.put("PedestrianClearTime", PedestrianClearTime);
			objitem.put("UnitExtendGreen", UnitExtendGreen);	// 步长
			objitem.put("MaxGreen_1", MaxGreen_1);
			objitem.put("MaxGreen_2", MaxGreen_2);
			objitem.put("YellowTime", YellowTime);
			objitem.put("AllRedTime", AllRedTime);
			objitem.put("MinGreen", MinGreen);
			objitem.put("CircleID", CircleID);
			objitem.put("PhaseConcurrency", PhaseConcurrency);
			objitem.put("GreenLightTime", GreenLightTime);
			objitem.put("AutoRequest_Vehicle", AutoRequest_Vehicle);
			objitem.put("AutoRequest_Pedestrian", AutoRequest_Pedestrian);
			objitem.put("Direction", Direction);
			return objitem;
		}
		public void setItem(JSONObject item) {
			if(item==null) return;
			PhaseID = item.getIntValue("PhaseID");
			PedestrianPassTime = item.getIntValue("PedestrianPassTime");
			PedestrianClearTime = item.getIntValue("PedestrianClearTime");
			UnitExtendGreen = item.getIntValue("UnitExtendGreen");
			MaxGreen_1 = item.getIntValue("MaxGreen_1");
			MaxGreen_2 = item.getIntValue("MaxGreen_2");
			MinGreen = item.getIntValue("MinGreen");
			YellowTime = item.getIntValue("YellowTime");
			AllRedTime = item.getIntValue("AllRedTime");
			CircleID = item.getIntValue("CircleID");
			PhaseConcurrency = item.getJSONArray("PhaseConcurrency").toJavaList(Integer.class);
			GreenLightTime = item.getIntValue("GreenLightTime");
			AutoRequest_Vehicle = item.getIntValue("AutoRequest_Vehicle");
			AutoRequest_Pedestrian = item.getIntValue("AutoRequest_Pedestrian");
			Direction = item.getString("Direction");
		}
		public void reset() {
			PhaseID = 0;
			PedestrianPassTime = 0;
			PedestrianClearTime = 0;
			MinGreen = 0;
			UnitExtendGreen = 0;
			MaxGreen_1 = 0;
			MaxGreen_2 = 0;
			YellowTime = 0;
			AllRedTime = 0;
			CircleID = 0;
			GreenLightTime = 0;
			AutoRequest_Vehicle = 0;
			AutoRequest_Pedestrian = 0;
			Direction = "";
			PhaseConcurrency.clear();
		}
	}

	public class ScheduleItem {
		public ScheduleItem() {
			DayPlanID = 0;
			ScheduleID = 0;
			ScheduleName = "";
			DateType = "";
		}

		public int DayPlanID;
		public int ScheduleID;
		public String ScheduleName;
		public String DateType;// "DATE_TYPE_DAY":按日 "DATE_TYPE_WEEK":按周
		public List<Integer> Day = new ArrayList<Integer>();// 长度必须为31
		public List<Integer> Month = new ArrayList<Integer>();// 长度必须为12
		public List<Integer> Week = new ArrayList<Integer>();// 长度必须为7
		
		
		public void checkScheduleId(int schedid) {
			if(schedid != ScheduleID) ScheduleID = schedid;
		}
		public void reset(int schedid) {
			DayPlanID = 0;
			ScheduleID = schedid;
			ScheduleName = "";
			DateType = "";
			Day.clear();
			Month.clear();
			Week.clear();
		}
		public JSONObject _getItem() {
			JSONObject objitem = new JSONObject();
			objitem.put("DayPlanID", DayPlanID);
			objitem.put("ScheduleID", ScheduleID);
			objitem.put("ScheduleName", ScheduleName);
			objitem.put("DateType", DateType);	// 步长
			objitem.put("Day", Day);
			objitem.put("Month", Month);
			objitem.put("Week", Week);
			return objitem;
		}
		public void setItem(JSONObject item) {
			if(item==null) return;
			DayPlanID = item.getIntValue("DayPlanID");
			ScheduleID = item.getIntValue("ScheduleID");
			ScheduleName = item.getString("ScheduleName");
			DateType = item.getString("DateType");
			Day = item.getJSONArray("Day").toJavaList(Integer.class);
			Month = item.getJSONArray("Month").toJavaList(Integer.class);
			Week = item.getJSONArray("Week").toJavaList(Integer.class);
		}
		public void reset() {
			DayPlanID = 0;
			ScheduleID = 0;
			ScheduleName = "";
			DateType = "";
			Day.clear();
			Month.clear();
			Week.clear();
		}
	}

	public class SchemeItem {
		public SchemeItem() {
			SchemeName = "";
			SchemeID = 0;
			PhaseDiff = 0;
			PhaseTableID = 0;
			ChannelTableID = 0;
			CycleTime = 0;
		}

		public String SchemeName;// 方案名称
		public int SchemeID;// 方案编号
		public int PhaseDiff;// 相位差
		public int PhaseTableID;// 相位表号
		public int ChannelTableID;// 通道表号
		public int CycleTime;// 周期时间
		public List<GreenSignalRatioItem> GreenSignalRatio = new ArrayList<GreenSignalRatioItem>();// 绿信比
		public List<PhaseTurnItem> PhaseTurn = new ArrayList<PhaseTurnItem>();// 放行顺序
		
		protected void updateCircle2SignalRatio() {
			for(int i=0;i<PhaseTurn.size();i++) {
				for(int j=0;j<GreenSignalRatio.size();j++) {
					GreenSignalRatio.get(j).setCircleId(PhaseTurn.get(i));
				}
			}
		}
		
		public JSONObject _getItem() {
			updateCircle2SignalRatio();
			JSONObject objitem = new JSONObject();
			JSONArray arrayGreenRatio = new JSONArray();
			JSONArray arrayPhaseSeq = new JSONArray();
			objitem.put("SchemeName", SchemeName);
			objitem.put("SchemeID", SchemeID);
			objitem.put("PhaseDiff", PhaseDiff);
			objitem.put("PhaseTableID", PhaseTableID);
			objitem.put("ChannelTableID", ChannelTableID);
			objitem.put("CycleTime", CycleTime);
			for(int i=0;i<GreenSignalRatio.size();i++) {
				JSONObject item = GreenSignalRatio.get(i)._getItem();
				arrayGreenRatio.add(item);
			}
			for(int i=0;i<PhaseTurn.size();i++) {
				JSONObject item = PhaseTurn.get(i).getItem();
				arrayPhaseSeq.add(item);
			}
			objitem.put("arrayGreenRatio", arrayGreenRatio);
			objitem.put("arrayPhaseSeq", arrayPhaseSeq);
			return objitem;
		}
		public void setItem(JSONObject item) {
			if(item==null) return;
			SchemeName = item.getString("SchemeName");
			SchemeID = item.getIntValue("SchemeID");
			PhaseDiff = item.getIntValue("PhaseDiff");
			PhaseTableID = item.getIntValue("PhaseTableID");
			ChannelTableID = item.getIntValue("ChannelTableID");
			CycleTime = item.getIntValue("CycleTime");
			JSONArray arrayGreenRatio = item.getJSONArray("arrayGreenRatio");
			if(arrayGreenRatio == null) return;
			GreenSignalRatio.clear();
			for(int i=0;i<arrayGreenRatio.size();i++) {
				JSONObject subitem = arrayGreenRatio.getJSONObject(i);
				GreenSignalRatioItem paramitem = new GreenSignalRatioItem();
				paramitem.setItem(subitem);
				GreenSignalRatio.add(paramitem);
			}
			JSONArray arrayPhaseSeq = item.getJSONArray("arrayPhaseSeq");
			if(arrayPhaseSeq == null) return;
			PhaseTurn.clear();
			for(int i=0;i<arrayPhaseSeq.size();i++) {
				JSONObject subitem = arrayPhaseSeq.getJSONObject(i);
				PhaseTurnItem paramitem = new PhaseTurnItem();
				paramitem.setItem(subitem);
				PhaseTurn.add(paramitem);
			}
		}
		public void reset() {
			SchemeName = "";
			SchemeID = 0;
			PhaseDiff = 0;
			PhaseTableID = 0;
			ChannelTableID = 0;
			CycleTime = 0;
			GreenSignalRatio.clear();
			PhaseTurn.clear();
		}
		public void reset(int schemeid) {
			SchemeName = "";
			SchemeID = schemeid;
			PhaseDiff = 0;
			PhaseTableID = 0;
			ChannelTableID = 0;
			CycleTime = 0;
			GreenSignalRatio.clear();
			PhaseTurn.clear();
		}
		public void checkSchemeID(int schemeid) {
			if(SchemeID != schemeid)SchemeID = schemeid;
		}
	}

	public class GreenSignalRatioItem {
		public GreenSignalRatioItem() {
			PhaseID = 0;
			GreenSignalRationTime = 0;
			IsCoordinate = 0;
		}

		public int PhaseID;// 相位号
		public int GreenSignalRationTime;// 绿信比时间
		public int IsCoordinate;// 是否是协调相位
		private int circleId;
		
		public void setCircleId(PhaseTurnItem phaseTurnItem) {
			if(phaseTurnItem.checkPhaseIncluded(PhaseID)) circleId = phaseTurnItem.CircleID;
		}
		
		public JSONObject _getItem() {
			JSONObject objitem = new JSONObject();
			objitem.put("PhaseID", PhaseID);
			objitem.put("GreenSignalRationTime", GreenSignalRationTime);
			objitem.put("IsCoordinate", IsCoordinate);
			objitem.put("CircleId", circleId);
			return objitem;
		}
		public void setItem(JSONObject item) {
			if(item==null) return;
			PhaseID = item.getIntValue("PhaseID");
			GreenSignalRationTime = item.getIntValue("GreenSignalRationTime");
			IsCoordinate = item.getIntValue("IsCoordinate");
		}
		public void reset() {
			PhaseID = 0;
			GreenSignalRationTime = 0;
			IsCoordinate = 0;
		}
	}

	public class PhaseTurnItem {
		public PhaseTurnItem() {
			CircleID = 0;
		}

		public int CircleID;// 环号
		public List<Integer> TurnArray = new ArrayList<Integer>();// 放行链表
		
		public boolean checkPhaseIncluded(int phaseid) {
			for(int i=0;i<TurnArray.size();i++) {
				if(phaseid == TurnArray.get(i)) return true;
			}
			return false;
		}
		public JSONObject getItem() {
			JSONObject objitem = new JSONObject();
			objitem.put("CircleID", CircleID);
			objitem.put("TurnArray", TurnArray);

			return objitem;
		}
		public void setItem(JSONObject item) {
			if(item==null) return;
			CircleID = item.getIntValue("CircleID");
			TurnArray = item.getJSONArray("TurnArray").toJavaList(Integer.class);
		}
		public void reset() {
			CircleID = 0;
			TurnArray.clear();
		}
	}

	public class _SystemParam {
		public _SystemParam() {
			BootYellowLightTime = 0;
			BootAllRedTime = 0;
			TransCycle = 0;
			FluxCollectCycle = 0;
			CollectCycleUnit = "SECOND";
		}

		public int BootYellowLightTime;// 启动黄闪时间
		public int BootAllRedTime;// 启动全红时间
		public int TransCycle;// 过渡周期
		public int FluxCollectCycle;// 采集周期
		public String CollectCycleUnit;// 采集周期单位 "SECOND":秒 "MINUTE":分
		
		public JSONObject _getItem() {
			JSONObject objitem = new JSONObject();
			objitem.put("BootYellowLightTime", BootYellowLightTime);
			objitem.put("BootAllRedTime", BootAllRedTime);
			objitem.put("TransCycle", TransCycle);
			objitem.put("FluxCollectCycle", FluxCollectCycle);
			objitem.put("CollectCycleUnit", CollectCycleUnit);

			return objitem;
		}
		public void setItem(JSONObject item) {
			if(item==null) return;
			BootYellowLightTime = item.getIntValue("BootYellowLightTime");
			BootAllRedTime = item.getIntValue("BootAllRedTime");
			TransCycle = item.getIntValue("TransCycle");
			FluxCollectCycle = item.getIntValue("FluxCollectCycle");
			CollectCycleUnit = item.getString("CollectCycleUnit");
		}
		public void reset() {
			BootYellowLightTime = 0;
			BootAllRedTime = 0;
			TransCycle = 0;
			FluxCollectCycle = 0;
			CollectCycleUnit = "SECOND";
		}
	}

	public class VehicleDetectorItem {
		public VehicleDetectorItem() {
			VehicleDetectorNumber = 0;
			VehicleDetectorCallPhase = 0;
			VehicleDetectorNoActivity = 0;
			VehicleDetectorMaxPresence = 0;
			VehicleDetectorErraticCounts = 0;
			VehicleDetectorFailTime = 0;
		}

		public int VehicleDetectorNumber;// 检测器号
		public int VehicleDetectorCallPhase;// 请求源
		public int VehicleDetectorNoActivity;// 无响应时间
		public int VehicleDetectorMaxPresence;// 最大持续时间
		public int VehicleDetectorErraticCounts;// 最大车辆数
		public int VehicleDetectorFailTime;// 失败时间
		
		public JSONObject _getItem() {
			JSONObject objitem = new JSONObject();
			objitem.put("VehicleDetectorNumber", VehicleDetectorNumber);
			objitem.put("VehicleDetectorCallPhase", VehicleDetectorCallPhase);
			objitem.put("VehicleDetectorNoActivity", VehicleDetectorNoActivity);
			objitem.put("VehicleDetectorMaxPresence", VehicleDetectorMaxPresence);
			objitem.put("VehicleDetectorErraticCounts", VehicleDetectorErraticCounts);
			objitem.put("VehicleDetectorFailTime", VehicleDetectorFailTime);
			return objitem;
		}
		public void setItem(JSONObject item) {
			if(item==null) return;
			VehicleDetectorNumber = item.getIntValue("VehicleDetectorNumber");
			VehicleDetectorCallPhase = item.getIntValue("VehicleDetectorCallPhase");
			VehicleDetectorNoActivity = item.getIntValue("VehicleDetectorNoActivity");
			VehicleDetectorMaxPresence = item.getIntValue("VehicleDetectorMaxPresence");
			VehicleDetectorErraticCounts = item.getIntValue("VehicleDetectorErraticCounts");
			VehicleDetectorFailTime = item.getIntValue("VehicleDetectorFailTime");
		}
		public void reset() {
			VehicleDetectorNumber = 0;
			VehicleDetectorCallPhase = 0;
			VehicleDetectorNoActivity = 0;
			VehicleDetectorMaxPresence = 0;
			VehicleDetectorErraticCounts = 0;
			VehicleDetectorFailTime = 0;
		}
	}
}
