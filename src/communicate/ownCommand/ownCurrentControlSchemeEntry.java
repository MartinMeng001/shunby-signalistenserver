package communicate.ownCommand;

public class ownCurrentControlSchemeEntry extends ownCommandEntry {
	public int DailyPlanNo;
	public ownControlPriority CurrentControlPrioity;
	public ownControlMode CurrentControlMode;
	public int CurrentSchemeNo;
	public int CurrentPhaseNo;
	public int DayPlanNums;
	public int PhaseNums;
	public int DayPlanCur;
	public int SchemduleMode;
	public int retry = 0;

	public ownCurrentControlSchemeEntry(byte[] deviceResultBuffer) {
		super(ownCommandBase.ownCommandType.IndexOf(deviceResultBuffer[0]),
				ownCommandBase.ownOperationObject.CurrentControlScheme, deviceResultBuffer);
	}

	public String getErrorMessage() {
		if (this.objType == ownCommandBase.ownCommandType.InquireErrorAnswer) {
			switch (this.devBuffer[2]) {
			case 0:
				return "";
			}
			return "未知错误。";
		}

		return "";
	}

	public static enum ownControlMode {
		Unknown(0, 0),
		ExitScheme(1, 0), Timing(1, 1), Sensing(1, 2), LineCoordination(1, 3), RegionalCoordination(1, 4),
		AdaptiveControl(1, 5), BlackOutControl(1, 6), YellowFlashControl(1, 7), AllRedControl(1, 8),

		LineCoordinationInduction(1, 9),

		ManualControl(4, 4), TouchScreenControl(4, 3), SpecifiedPhaseControl(4, 2), InPhaseControl(4, 5), SpecifiedSchemeControl(4, 1), AKeyResetControl(4, 6), 
		
		ManualSecretService(2, 3), AutomaticSecretService(2, 2), AdjacentOverflowControl(2, 1), CenterManual(2, 4), CenterInPhase(2, 5), SpecialPhase_Timer(2, 6), 
		SpecialPhase_Sensor(2, 7), SpecialPhase_LineCoordination(2, 8), SpecialPhase_ReginalCoordination(2, 9), SpecialPhase_Adaptive(2, 10),SpecialPhase_LineCoordinationInduction(2, 11),    
		
		BusPriority(3, 1), TrainPriority(3, 2),
		HandRemoteControl1(3, 3), HandRemoteControl2(3, 3), HandRemoteControl3(3, 3), HandRemoteControl4(3, 3),
		HandRemoteControl5(3, 3), HandRemoteControl6(3, 3), HandRemoteControl7(3, 3), HandRemoteControl8(3, 3),
		HandRemoteControl9(3, 3), HandRemoteControl10(3, 3), HandRemoteControl11(3, 3), HandRemoteControl12(3, 3),
		HandRemoteControl13(3, 3), HandRemoteControl14(3, 3);

		public int _priority;
		public int _index;

		public int getPriority() {
			return this._priority;
		}

		public void setPriority(int priority) {
			this._priority = priority;
		}

		public int getIndex() {
			return this._index;
		}

		public void setIndex(int index) {
			this._index = index;
		}

		private ownControlMode(int Priority, int Index) {
			this._priority = Priority;
			this._index = Index;
		}

		public static ownControlMode IndexOf(int Priority, int Index) {
			System.out.println("ControlMode Priority="+Priority+ " index="+Index);
			switch (Priority) {
			case 1:
				switch (Index) {
				case 0:
					return ExitScheme;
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
					return BlackOutControl;
				case 7:
					return YellowFlashControl;
				case 8:
					return AllRedControl;
				case 9:
					return LineCoordinationInduction;
				}
				break;
			case 4:
				switch (Index) {
				case 1:
					return SpecifiedSchemeControl;
				case 2:
					return SpecifiedPhaseControl;
				case 3:
					return TouchScreenControl;
				case 4:
					return ManualControl;
				case 5:
					return InPhaseControl;
				}
				return AKeyResetControl;
			case 2:
				switch (Index) {
				case 3: return ManualSecretService;
				case 2: return AutomaticSecretService;
				case 1: return AdjacentOverflowControl;
				case 4: return CenterManual;
				case 5: return CenterInPhase;
				case 6: return SpecialPhase_Timer;
				case 7: return SpecialPhase_Sensor;
				case 8: return SpecialPhase_LineCoordination;
				case 9: return SpecialPhase_ReginalCoordination;
				case 10: return SpecialPhase_Adaptive;
				case 11: return SpecialPhase_LineCoordinationInduction;
				}
				break;
			case 3:
				switch (Index) {
				case 1:
					return BusPriority;
				case 2:
					return TrainPriority;
				case 3:
					return HandRemoteControl1;
				case 4:
					return HandRemoteControl2;
				case 5:
					return HandRemoteControl3;
				case 6:
					return HandRemoteControl4;
				case 7:
					return HandRemoteControl5;
				case 8:
					return HandRemoteControl6;
				case 9:
					return HandRemoteControl7;
				case 10:
					return HandRemoteControl8;
				case 11:
					return HandRemoteControl9;
				case 12:
					return HandRemoteControl10;
				case 13:
					return HandRemoteControl11;
				case 14:
					return HandRemoteControl12;
				case 15:
					return HandRemoteControl13;
				}
				return HandRemoteControl14;
			}
			return Unknown;
		}
	}

	public static enum ownControlPriority {
		AutoControl(1), CenterControl(2), SignalPriority(3), LocalManual(4);

		private int idx;

		private ownControlPriority(int Index) {
			this.idx = Index;
		}

		public void setIndex(int Index) {
			this.idx = Index;
		}

		public int getIndex() {
			return this.idx;
		}

		public static ownControlPriority IndexOf(int Index) {
			switch (Index) {
			case 1:
				return AutoControl;
			case 2:
				return CenterControl;
			case 3:
				return SignalPriority;
			}
			return LocalManual;
		}
	}
}
