package communicate.ntcipCommand;

public class ntcipVehicleDetectorEntry {
	public int vehicleDetectorNumber;
	public smp_vehicleDetectorOptions vehicleDetectorOptions;
	public int vehicleDetectorCallPhase;
	public int vehicleDetectorSwitchPhase;
	public int vehicleDetectorDelay;
	public int vehicleDetectorExtend;
	public int vehicleDetectorQueueLimit;
	public int vehicleDetectorNoActivity;
	public int vehicleDetectorMaxPresence;
	public int vehicleDetectorErraticCounts;
	public int vehicleDetectorFailTime;
	public int vehicleDetectorAlarms;
	public int vehicleDetectorReportedAlarms;
	public int vehicleDetectorReset;
	
	public class smp_vehicleDetectorOptions extends ntcipBitColumn
	{
		public smp_vehicleDetectorOptions ( int Value ) { super( Value ); }
		public smp_vehicleDetectorOptions ( ) { super( ); }
		
		public boolean VolumeDetector() 	{ return this.BitValue(0); };
		public boolean OccupancyDetector() 	{ return this.BitValue(1); };
		public boolean YellowLockCall() 	{ return this.BitValue(2); };
		public boolean RedLockCall() 		{ return this.BitValue(3); };
		public boolean Passage() 			{ return this.BitValue(4); };
		public boolean AddedInitial() 		{ return this.BitValue(5); };
		public boolean Queue() 				{ return this.BitValue(6); };
		public boolean Call() 				{ return this.BitValue(7); };
	}
}
