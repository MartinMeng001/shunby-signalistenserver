package communicate.ownCommand;

import java.util.Vector;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;

public class ownControlSchemeConfigurationEntry extends ownCommandEntry {
	public ownControlSchemeControlMode ControlMode;
	public int SchemeNo;
	public final Vector<ownPhaseConfiguration> PhaseConfigurations = new Vector<ownPhaseConfiguration>();

	public ownControlSchemeConfigurationEntry(byte[] deviceResultBuffer) {
		super(ownCommandBase.ownCommandType.IndexOf(deviceResultBuffer[0]),
				ownCommandBase.ownOperationObject.ControlSchemeConfiguration, deviceResultBuffer);
	}

	public ownControlSchemeConfigurationEntry() {
		this(new byte[] { (byte) ownCommandBase.ownCommandType.SetUpRequest.getIndex() });
	}

	public int PhaseCount() {
		return this.PhaseConfigurations.size();
	}

	public int[] getCycletimeAll() {
		if(this.PhaseConfigurations.size()==0) return null;
		int[] timearray = new int[3];
		for (int i = 0; i < this.PhaseConfigurations.size(); i++) {
			ownPhaseConfiguration item = this.PhaseConfigurations.get(i);
			timearray[0] += item.getGreentimeAll();
			timearray[1] += item.getMinGreentimeAll();
			timearray[2] += item.getMaxGreentimeAll();
		}
		return timearray;
	}

	public int[] getPhaseDiffTimeArray() {
		int[] timearray = new int[this.PhaseConfigurations.size()];
		for (int i = 0; i < this.PhaseConfigurations.size(); i++) {
			timearray[i] = this.PhaseConfigurations.get(i).PhaseDifference;
		}
		return timearray;
	}

	public int[] getYellowFlashTimeArray() {
		int[] timearray = new int[this.PhaseConfigurations.size()];
		for (int i = 0; i < this.PhaseConfigurations.size(); i++) {
			timearray[i] = this.PhaseConfigurations.get(i).YellowFlashTime;
		}
		return timearray;
	}

	public int[] getYellowTimeArray() {
		int[] timearray = new int[this.PhaseConfigurations.size()];
		for (int i = 0; i < this.PhaseConfigurations.size(); i++) {
			timearray[i] = this.PhaseConfigurations.get(i).YellowTime;
		}
		return timearray;
	}

	public int[] getGreenTimeArray() {
		int[] timearray = new int[this.PhaseConfigurations.size()];
		for (int i = 0; i < this.PhaseConfigurations.size(); i++) {
			timearray[i] = this.PhaseConfigurations.get(i).PhaseGreenTime;
		}
		return timearray;
	}

	public int[] getGreenFlashTimeArray() {
		int[] timearray = new int[this.PhaseConfigurations.size()];
		for (int i = 0; i < this.PhaseConfigurations.size(); i++) {
			timearray[i] = this.PhaseConfigurations.get(i).GreenFlashTime;
		}
		return timearray;
	}

	public ownPhaseConfiguration NewPhaseConfiguration() {
		return new ownPhaseConfiguration();
	}

	public String GetLightArray() {
		if (PhaseConfigurations == null)
			return "";
		String data = "[";
		for (int i = 0; i < PhaseConfigurations.size(); i++) {
			if (i == 0)
				data += ("\"" + String.valueOf(PhaseConfigurations.get(i).getLightSettingItem()) + "\"");
			else
				data += (",\"" + String.valueOf(PhaseConfigurations.get(i).getLightSettingItem()) + "\"");
		}
		data += "]";
		return data;
	}

	public String getErrorMessage() {
		if (this.objType == ownCommandBase.ownCommandType.InquireErrorAnswer) {
			switch (this.devBuffer[2]) {
			case 0:
				return "";
			case 1:
				return "方案不存在。";
			}
			return "未知错误。";
		}
		return "";
	}

	public static enum ownControlSchemeControlMode {
		Timing(1), Sensing(2), LineCoordination(3), RegionalCoordination(4), AdaptiveControl(5), None(0),
		LineCoordinationInduction(6), TrainPriority(7);

		private int idx;

		private ownControlSchemeControlMode(int Index) {
			this.idx = Index;
		}

		public void setIndex(int Index) {
			this.idx = Index;
		}

		public int getIndex() {
			return this.idx;
		}

		public static ownControlSchemeControlMode IndexOf(int Index) throws Exception {
			switch (Index) {
			case 1:
				return Timing;
			case 2:
				return Sensing;
			case 3:
				return LineCoordination;
			case 4:
				return RegionalCoordination;
			case 5:
				return AdaptiveControl;
			case 6:
				return LineCoordinationInduction;
			case 7:
				return TrainPriority;
			}

			return None;
		}
	}

	public class ownPhaseConfiguration {
		public int PhaseGreenTime;
		public int GreenFlashTime;
		public int YellowTime;
		public int YellowFlashTime;
		public int ExtinguishedYellow;
		public boolean IsMainPhase;
		public int StepPhaseAdjustment;
		public int AccumulatedMaxFrequency;
		public int RedTime;
		public int PedestrianSlowTime;
		public int PedestrianEarlyTime;
		public int PedestrianGreenTime;
		public int PedestrianGreenFlashTime;
		public int MinimumGreen;
		public int MaximumGreen;
		public int InductionInterval;
		public boolean CoordinationPhase;
		public int PhaseDifference;
		public ownLanePassage EastLightGroup = new ownLanePassage(0);
		public ownLanePassage WestLightGroup = new ownLanePassage(0);
		public ownLanePassage SouthLightGroup = new ownLanePassage(0);
		public ownLanePassage NorthLightGroup = new ownLanePassage(0);
		public ownLanePassage EastLightGroup2 = new ownLanePassage(0);
		public ownLanePassage WestLightGroup2 = new ownLanePassage(0);
		public ownLanePassage SouthLightGroup2 = new ownLanePassage(0);
		public ownLanePassage NorthLightGroup2 = new ownLanePassage(0);
		public boolean PedestrianButtonActivated;

		public ownPhaseConfiguration() {
		}

		public int getLightSetting(boolean statusA, boolean statusB) {
			if (statusA == true && statusB == false)	// 绿灯
				return 1;
			else if (statusA == false && statusB == false) // 红灯
				return 0;
			else if (statusA == true && statusB == true) // 黄闪
				return 3;
			else if (statusA == false && statusB == true) // 灭灯
				return 2;
			return -1;
		}
		protected boolean getStatusA(int num) {
			if(num==1) return true;
			if(num==0) return false;
			if(num==3) return true;
			if(num==2) return false;
			return false;
		}
		protected boolean getStatusB(int num) {
			if(num==1) return false;
			if(num==0) return false;
			if(num==3) return true;
			if(num==2) return true;
			return false;
		}

		public int getGreentimeAll() {
			if(this.YellowTime != 0 && this.YellowFlashTime!=0)
				return this.PhaseGreenTime + this.GreenFlashTime + this.YellowTime + this.RedTime
					+ this.ExtinguishedYellow%10;
			else if(this.YellowTime != 0)
				return this.PhaseGreenTime + this.GreenFlashTime + this.YellowTime + this.RedTime
						+ this.ExtinguishedYellow%10;
			else {
				return this.PhaseGreenTime + this.GreenFlashTime + this.YellowFlashTime + this.RedTime
						+ this.ExtinguishedYellow%10;
			}
		}

		public int getMinGreentimeAll() {
			if (this.MinimumGreen == 0)
				return 0;
			if(this.YellowTime != 0 && this.YellowFlashTime!=0)
				return this.MinimumGreen + this.GreenFlashTime + this.YellowTime + this.RedTime
					+ this.ExtinguishedYellow%10;
			else if(this.YellowTime != 0)
				return this.MinimumGreen + this.GreenFlashTime + this.YellowTime + this.RedTime
						+ this.ExtinguishedYellow%10;
			else {
				return this.MinimumGreen + this.GreenFlashTime + this.YellowFlashTime + this.RedTime
						+ this.ExtinguishedYellow%10;
			}
		}

		public int getMaxGreentimeAll() {
			if (this.MaximumGreen == 0)
				return 0;
			if(this.YellowTime != 0 && this.YellowFlashTime!=0)
				return this.MaximumGreen + this.GreenFlashTime + this.YellowTime + this.RedTime
					+ this.ExtinguishedYellow%10;
			else if(this.YellowTime != 0)
				return this.MaximumGreen + this.GreenFlashTime + this.YellowTime + this.RedTime
						+ this.ExtinguishedYellow%10;
			else {
				return this.MaximumGreen + this.GreenFlashTime + this.YellowFlashTime + this.RedTime
						+ this.ExtinguishedYellow%10;
			}
		}
		
		protected JSONObject getNorthLightStatusAsFmt() {
			JSONObject objitem = new JSONObject();
			objitem.put("go", getLightSetting(NorthLightGroup.getPassageStatus(1), NorthLightGroup2.getPassageStatus(1)));
			objitem.put("left", getLightSetting(NorthLightGroup.getPassageStatus(2), NorthLightGroup2.getPassageStatus(2)));
			objitem.put("right", getLightSetting(NorthLightGroup.getPassageStatus(3), NorthLightGroup2.getPassageStatus(3)));
			objitem.put("person1", getLightSetting(NorthLightGroup.getPassageStatus(4), NorthLightGroup2.getPassageStatus(4)));
			objitem.put("bicycle", getLightSetting(NorthLightGroup.getPassageStatus(5), NorthLightGroup2.getPassageStatus(5)));
			objitem.put("turnback", getLightSetting(NorthLightGroup.getPassageStatus(6), NorthLightGroup2.getPassageStatus(6)));
			objitem.put("person2", getLightSetting(NorthLightGroup.getPassageStatus(7), NorthLightGroup2.getPassageStatus(7)));
			objitem.put("extend", getLightSetting(NorthLightGroup.getPassageStatus(8), NorthLightGroup2.getPassageStatus(8)));
			return objitem;
		}
		protected JSONObject getEastLightStatusAsFmt() {
			JSONObject objitem = new JSONObject();
			objitem.put("go", getLightSetting(EastLightGroup.getPassageStatus(1), EastLightGroup2.getPassageStatus(1)));
			objitem.put("left", getLightSetting(EastLightGroup.getPassageStatus(2), EastLightGroup2.getPassageStatus(2)));
			objitem.put("right", getLightSetting(EastLightGroup.getPassageStatus(3), EastLightGroup2.getPassageStatus(3)));
			objitem.put("person1", getLightSetting(EastLightGroup.getPassageStatus(4), EastLightGroup2.getPassageStatus(4)));
			objitem.put("bicycle", getLightSetting(EastLightGroup.getPassageStatus(5), EastLightGroup2.getPassageStatus(5)));
			objitem.put("turnback", getLightSetting(EastLightGroup.getPassageStatus(6), EastLightGroup2.getPassageStatus(6)));
			objitem.put("person2", getLightSetting(EastLightGroup.getPassageStatus(7), EastLightGroup2.getPassageStatus(7)));
			objitem.put("extend", getLightSetting(EastLightGroup.getPassageStatus(8), EastLightGroup2.getPassageStatus(8)));
			return objitem;
		}
		protected JSONObject getSouthLightStatusAsFmt() {
			JSONObject objitem = new JSONObject();
			objitem.put("go", getLightSetting(SouthLightGroup.getPassageStatus(1), SouthLightGroup2.getPassageStatus(1)));
			objitem.put("left", getLightSetting(SouthLightGroup.getPassageStatus(2), SouthLightGroup2.getPassageStatus(2)));
			objitem.put("right", getLightSetting(SouthLightGroup.getPassageStatus(3), SouthLightGroup2.getPassageStatus(3)));
			objitem.put("person1", getLightSetting(SouthLightGroup.getPassageStatus(4), SouthLightGroup2.getPassageStatus(4)));
			objitem.put("bicycle", getLightSetting(SouthLightGroup.getPassageStatus(5), SouthLightGroup2.getPassageStatus(5)));
			objitem.put("turnback", getLightSetting(SouthLightGroup.getPassageStatus(6), SouthLightGroup2.getPassageStatus(6)));
			objitem.put("person2", getLightSetting(SouthLightGroup.getPassageStatus(7), SouthLightGroup2.getPassageStatus(7)));
			objitem.put("extend", getLightSetting(SouthLightGroup.getPassageStatus(8), SouthLightGroup2.getPassageStatus(8)));
			return objitem;
		}
		protected JSONObject getWestLightStatusAsFmt() {
			JSONObject objitem = new JSONObject();
			objitem.put("go", getLightSetting(WestLightGroup.getPassageStatus(1), WestLightGroup2.getPassageStatus(1)));
			objitem.put("left", getLightSetting(WestLightGroup.getPassageStatus(2), WestLightGroup2.getPassageStatus(2)));
			objitem.put("right", getLightSetting(WestLightGroup.getPassageStatus(3), WestLightGroup2.getPassageStatus(3)));
			objitem.put("person1", getLightSetting(WestLightGroup.getPassageStatus(4), WestLightGroup2.getPassageStatus(4)));
			objitem.put("bicycle", getLightSetting(WestLightGroup.getPassageStatus(5), WestLightGroup2.getPassageStatus(5)));
			objitem.put("turnback", getLightSetting(WestLightGroup.getPassageStatus(6), WestLightGroup2.getPassageStatus(6)));
			objitem.put("person2", getLightSetting(WestLightGroup.getPassageStatus(7), WestLightGroup2.getPassageStatus(7)));
			objitem.put("extend", getLightSetting(WestLightGroup.getPassageStatus(8), WestLightGroup2.getPassageStatus(8)));
			return objitem;
		}
		
		protected void setNorthLightStatusAsFmt(JSONObject item) {
			boolean statusA, statusB;
			statusA = getStatusA(item.getIntValue("go")); statusB = getStatusB(item.getIntValue("go"));
			NorthLightGroup.setPassageStgatus(1, statusA); NorthLightGroup2.setPassageStgatus(1, statusB);
			statusA = getStatusA(item.getIntValue("left")); statusB = getStatusB(item.getIntValue("left"));
			NorthLightGroup.setPassageStgatus(2, statusA); NorthLightGroup2.setPassageStgatus(2, statusB);
			statusA = getStatusA(item.getIntValue("right")); statusB = getStatusB(item.getIntValue("right"));
			NorthLightGroup.setPassageStgatus(3, statusA); NorthLightGroup2.setPassageStgatus(3, statusB);
			statusA = getStatusA(item.getIntValue("person1")); statusB = getStatusB(item.getIntValue("person1"));
			NorthLightGroup.setPassageStgatus(4, statusA); NorthLightGroup2.setPassageStgatus(4, statusB);
			statusA = getStatusA(item.getIntValue("bicycle")); statusB = getStatusB(item.getIntValue("bicycle"));
			NorthLightGroup.setPassageStgatus(5, statusA); NorthLightGroup2.setPassageStgatus(5, statusB);
			statusA = getStatusA(item.getIntValue("turnback")); statusB = getStatusB(item.getIntValue("turnback"));
			NorthLightGroup.setPassageStgatus(6, statusA); NorthLightGroup2.setPassageStgatus(6, statusB);
			statusA = getStatusA(item.getIntValue("person2")); statusB = getStatusB(item.getIntValue("person2"));
			NorthLightGroup.setPassageStgatus(7, statusA); NorthLightGroup2.setPassageStgatus(7, statusB);
			statusA = getStatusA(item.getIntValue("extend")); statusB = getStatusB(item.getIntValue("extend"));
			NorthLightGroup.setPassageStgatus(8, statusA); NorthLightGroup2.setPassageStgatus(8, statusB);
		}
		protected void setEastLightStatusAsFmt(JSONObject item) {
			boolean statusA, statusB;
			statusA = getStatusA(item.getIntValue("go")); statusB = getStatusB(item.getIntValue("go"));
			EastLightGroup.setPassageStgatus(1, statusA); EastLightGroup2.setPassageStgatus(1, statusB);
			statusA = getStatusA(item.getIntValue("left")); statusB = getStatusB(item.getIntValue("left"));
			EastLightGroup.setPassageStgatus(2, statusA); EastLightGroup2.setPassageStgatus(2, statusB);
			statusA = getStatusA(item.getIntValue("right")); statusB = getStatusB(item.getIntValue("right"));
			EastLightGroup.setPassageStgatus(3, statusA); EastLightGroup2.setPassageStgatus(3, statusB);
			statusA = getStatusA(item.getIntValue("person1")); statusB = getStatusB(item.getIntValue("person1"));
			EastLightGroup.setPassageStgatus(4, statusA); EastLightGroup2.setPassageStgatus(4, statusB);
			statusA = getStatusA(item.getIntValue("bicycle")); statusB = getStatusB(item.getIntValue("bicycle"));
			EastLightGroup.setPassageStgatus(5, statusA); EastLightGroup2.setPassageStgatus(5, statusB);
			statusA = getStatusA(item.getIntValue("turnback")); statusB = getStatusB(item.getIntValue("turnback"));
			EastLightGroup.setPassageStgatus(6, statusA); EastLightGroup2.setPassageStgatus(6, statusB);
			statusA = getStatusA(item.getIntValue("person2")); statusB = getStatusB(item.getIntValue("person2"));
			EastLightGroup.setPassageStgatus(7, statusA); EastLightGroup2.setPassageStgatus(7, statusB);
			statusA = getStatusA(item.getIntValue("extend")); statusB = getStatusB(item.getIntValue("extend"));
			EastLightGroup.setPassageStgatus(8, statusA); EastLightGroup2.setPassageStgatus(8, statusB);
		}
		protected void setSouthLightStatusAsFmt(JSONObject item) {
			boolean statusA, statusB;
			statusA = getStatusA(item.getIntValue("go")); statusB = getStatusB(item.getIntValue("go"));
			SouthLightGroup.setPassageStgatus(1, statusA); SouthLightGroup2.setPassageStgatus(1, statusB);
			statusA = getStatusA(item.getIntValue("left")); statusB = getStatusB(item.getIntValue("left"));
			SouthLightGroup.setPassageStgatus(2, statusA); SouthLightGroup2.setPassageStgatus(2, statusB);
			statusA = getStatusA(item.getIntValue("right")); statusB = getStatusB(item.getIntValue("right"));
			SouthLightGroup.setPassageStgatus(3, statusA); SouthLightGroup2.setPassageStgatus(3, statusB);
			statusA = getStatusA(item.getIntValue("person1")); statusB = getStatusB(item.getIntValue("person1"));
			SouthLightGroup.setPassageStgatus(4, statusA); SouthLightGroup2.setPassageStgatus(4, statusB);
			statusA = getStatusA(item.getIntValue("bicycle")); statusB = getStatusB(item.getIntValue("bicycle"));
			SouthLightGroup.setPassageStgatus(5, statusA); SouthLightGroup2.setPassageStgatus(5, statusB);
			statusA = getStatusA(item.getIntValue("turnback")); statusB = getStatusB(item.getIntValue("turnback"));
			SouthLightGroup.setPassageStgatus(6, statusA); SouthLightGroup2.setPassageStgatus(6, statusB);
			statusA = getStatusA(item.getIntValue("person2")); statusB = getStatusB(item.getIntValue("person2"));
			SouthLightGroup.setPassageStgatus(7, statusA); SouthLightGroup2.setPassageStgatus(7, statusB);
			statusA = getStatusA(item.getIntValue("extend")); statusB = getStatusB(item.getIntValue("extend"));
			SouthLightGroup.setPassageStgatus(8, statusA); SouthLightGroup2.setPassageStgatus(8, statusB);
		}
		protected void setWestLightStatusAsFmt(JSONObject item) {
			boolean statusA, statusB;
			statusA = getStatusA(item.getIntValue("go")); statusB = getStatusB(item.getIntValue("go"));
			WestLightGroup.setPassageStgatus(1, statusA); WestLightGroup2.setPassageStgatus(1, statusB);
			statusA = getStatusA(item.getIntValue("left")); statusB = getStatusB(item.getIntValue("left"));
			WestLightGroup.setPassageStgatus(2, statusA); WestLightGroup2.setPassageStgatus(2, statusB);
			statusA = getStatusA(item.getIntValue("right")); statusB = getStatusB(item.getIntValue("right"));
			WestLightGroup.setPassageStgatus(3, statusA); WestLightGroup2.setPassageStgatus(3, statusB);
			statusA = getStatusA(item.getIntValue("person1")); statusB = getStatusB(item.getIntValue("person1"));
			WestLightGroup.setPassageStgatus(4, statusA); WestLightGroup2.setPassageStgatus(4, statusB);
			statusA = getStatusA(item.getIntValue("bicycle")); statusB = getStatusB(item.getIntValue("bicycle"));
			WestLightGroup.setPassageStgatus(5, statusA); WestLightGroup2.setPassageStgatus(5, statusB);
			statusA = getStatusA(item.getIntValue("turnback")); statusB = getStatusB(item.getIntValue("turnback"));
			WestLightGroup.setPassageStgatus(6, statusA); WestLightGroup2.setPassageStgatus(6, statusB);
			statusA = getStatusA(item.getIntValue("person2")); statusB = getStatusB(item.getIntValue("person2"));
			WestLightGroup.setPassageStgatus(7, statusA); WestLightGroup2.setPassageStgatus(7, statusB);
			statusA = getStatusA(item.getIntValue("extend")); statusB = getStatusB(item.getIntValue("extend"));
			WestLightGroup.setPassageStgatus(8, statusA); WestLightGroup2.setPassageStgatus(8, statusB);
		}
		public  JSONObject getLightSettingItemAsFmt() {
			JSONObject itemObj = new JSONObject();
			itemObj.put("north", getNorthLightStatusAsFmt());
			itemObj.put("east", getEastLightStatusAsFmt());
			itemObj.put("south", getSouthLightStatusAsFmt());
			itemObj.put("west", getWestLightStatusAsFmt());
			return itemObj;
		}
		public void setLightSettingItemAsFmt(JSONObject itemObj) {
			setNorthLightStatusAsFmt(itemObj.getJSONObject("north"));
			setEastLightStatusAsFmt(itemObj.getJSONObject("east"));
			setSouthLightStatusAsFmt(itemObj.getJSONObject("south"));
			setWestLightStatusAsFmt(itemObj.getJSONObject("west"));
		}
		public String getLightSettingItem() {
			String data = "N";
			if (getLightSetting(NorthLightGroup.getPassageStatus(1), NorthLightGroup2.getPassageStatus(1)) == 1)
				data += "1";
			else
				data += "0";
			if (getLightSetting(NorthLightGroup.getPassageStatus(2), NorthLightGroup2.getPassageStatus(2)) == 1)
				data += "1";
			else
				data += "0";
			if (getLightSetting(NorthLightGroup.getPassageStatus(3), NorthLightGroup2.getPassageStatus(3)) == 1)
				data += "1";
			else
				data += "0";
			data += "E";
			if (getLightSetting(EastLightGroup.getPassageStatus(1), EastLightGroup2.getPassageStatus(1)) == 1)
				data += "1";
			else
				data += "0";
			if (getLightSetting(EastLightGroup.getPassageStatus(2), EastLightGroup2.getPassageStatus(2)) == 1)
				data += "1";
			else
				data += "0";
			if (getLightSetting(EastLightGroup.getPassageStatus(3), EastLightGroup2.getPassageStatus(3)) == 1)
				data += "1";
			else
				data += "0";
			data += "S";
			if (getLightSetting(SouthLightGroup.getPassageStatus(1), SouthLightGroup2.getPassageStatus(1)) == 1)
				data += "1";
			else
				data += "0";
			if (getLightSetting(SouthLightGroup.getPassageStatus(2), SouthLightGroup2.getPassageStatus(2)) == 1)
				data += "1";
			else
				data += "0";
			if (getLightSetting(SouthLightGroup.getPassageStatus(3), SouthLightGroup2.getPassageStatus(3)) == 1)
				data += "1";
			else
				data += "0";
			data += "W";
			if (getLightSetting(WestLightGroup.getPassageStatus(1), WestLightGroup2.getPassageStatus(1)) == 1)
				data += "1";
			else
				data += "0";
			if (getLightSetting(WestLightGroup.getPassageStatus(2), WestLightGroup2.getPassageStatus(2)) == 1)
				data += "1";
			else
				data += "0";
			if (getLightSetting(WestLightGroup.getPassageStatus(3), WestLightGroup2.getPassageStatus(3)) == 1)
				data += "1";
			else
				data += "0";
			return data;
		}
	}
}
