package communicate.ntcipCommand;

public class ntcipPhaseEntry {
	public int phaseNumber;
	public int phaseWalk;
	public int phasePedestrianClear;
	public int phaseMinimumGreen;
	public int phasePassage;
	public int phaseMaximum1;
	public int phaseMaximum2;
	public int phaseYellowChange;
	public int phaseRedClear;
	public int phaseRedRevert;
	public int phaseAddedInitial;
	public int phaseMaximumInitial;
	public int phaseTimeBeforeReduction;
	public int phaseCarsBeforeReduction;
	public int phaseTimeToReduce;
	public int phaseReduceBy;
	public int phaseMiniumGap;
	public int phaseDynamicMaxLimit;
	public int phaseDynamicMaxStep;
	public smp_phaseStartUp phaseStartup;
	public smp_phaseOptions phaseOptions = new smp_phaseOptions();
	public int phaseRing;
	public String phaseConcurrency;

	public class smp_phaseOptions extends ntcipBitColumn
	{
		public smp_phaseOptions(int Value) { super(Value); }
		public smp_phaseOptions( ) { super( ); }

		public boolean EnabledPhase() 				{ return this.BitValue(0); }
		public boolean AutomaticFlashEntryPhase() 	{ return this.BitValue(1); }
		public boolean AutomaticFlashExitPhase() 	{ return this.BitValue(2); }
		public boolean NonActuated1() 				{ return this.BitValue(3); }
		public boolean NonActuated2() 				{ return this.BitValue(4); }
		public boolean NonLockingDetectorMemory() 	{ return this.BitValue(5); }
		public boolean MinVehicleRecall() 			{ return this.BitValue(6); }
		public boolean MaxVehicleRecall() 			{ return this.BitValue(7); }
		public boolean PedRecall() 					{ return this.BitValue(8); }
		public boolean SoftVehicleRecall() 			{ return this.BitValue(9); }
		public boolean DualEntryPhase() 			{ return this.BitValue(10); }
		public boolean SimultaneousGapDisable() 	{ return this.BitValue(11); }
		public boolean GuaaneedPassage() 			{ return this.BitValue(12); }
		public boolean AcuatedRestInWalk() 			{ return this.BitValue(13); }
		public boolean ConditionalServiceEnable() 	{ return this.BitValue(14); }
		public boolean AddedInitialCalculation() 	{ return this.BitValue(15); }
	}
	

	public enum smp_phaseStartUp
	{
		other( 1 ), phaseNotOn( 2 ), greenWalk( 3 ), greenNoWalk( 4 ), yellowChange( 5 ), redClear( 6 );
		
		private int idx;
		private smp_phaseStartUp( int Index )
		{
			this.idx = Index;
		}
		
		public void setIndex( int index )
		{
			this.idx = index;
		}
		
		public int getIndex ( )
		{
			return this.idx;
		}
		
		public static  smp_phaseStartUp IndexOf( int Index )
		{
			switch ( Index )
			{
				case 2 : return smp_phaseStartUp.phaseNotOn;
				case 3 : return smp_phaseStartUp.greenWalk;
				case 4 : return smp_phaseStartUp.greenNoWalk;
				case 5 : return smp_phaseStartUp.yellowChange;
				case 6 : return smp_phaseStartUp.redClear;
				default : return smp_phaseStartUp.other;
			}
		}
	}
}
