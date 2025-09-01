package communicate.ntcipCommand;

import org.snmp4j.smi.OID;

import communicate.smpCommunicate.ntcipSignal;

public class ntcipDetectorConformanceGroup  extends ntcipNodeBase {

	private static ntcipDetectorConformanceGroup obj_ntcipDetectorConformanceGroup = null;
	
	public static ntcipDetectorConformanceGroup get_ntcipDetectorConformanceGroup ()
	{
		if ( obj_ntcipDetectorConformanceGroup != null )
		{
			return obj_ntcipDetectorConformanceGroup;
		}
		else
		{
			return new ntcipDetectorConformanceGroup( true );
		}
	}
	

	// 构造器
	private ntcipDetectorConformanceGroup( OID nodeOID, objectStatus nodeStatus, objectType nodeType, objectSupport nodeSupport,
			objectAccess nodeAccess, objectSyntax nodeSyntax )  
	{
		super( new OID("1.3.6.1.4.1.1206.4.2.1.2" ), objectStatus.M, objectType.None, objectSupport.Yes, objectAccess.None, objectSyntax.None );
	}
	public ntcipDetectorConformanceGroup( ) throws Exception
	{
		super( new OID("1.3.6.1.4.1.1206.4.2.1.2" ), objectStatus.M, objectType.None, objectSupport.Yes, objectAccess.None, objectSyntax.None );
		throw new Exception("ntcipPhaseConformanceGroup can't be create, please use static method get_ntcipPhaseConformanceGroup get it object.");
	}
	private ntcipDetectorConformanceGroup( boolean Index )
	{
		super( new OID("1.3.6.1.4.1.1206.4.2.1.2" ), objectStatus.M, objectType.None, objectSupport.Yes, objectAccess.None, objectSyntax.None );
	}

	// 内容定义
	public final ntcipNodeBase	maxVehicleDetectors = 				new ntcipNodeBase( new OID("1.3.6.1.4.1.1206.4.2.1.2.1.0" ), objectStatus.M, objectType.S, objectSupport.Yes, objectAccess.RO, objectSyntax.Integer );
	public final ntcip_vehicleDetectorEntry vehicleDetectorEntry = 	new ntcip_vehicleDetectorEntry();
	public final ntcipNodeBase 	maxVehicleDetectorsStatusGroups = 	new ntcipNodeBase( new OID("1.3.6.1.4.1.1206.4.2.1.2.3.0" ), objectStatus.M, objectType.S, objectSupport.Yes, objectAccess.RO, objectSyntax.Integer );
	public final ntcip_vehicleDetectorStatusGroupEntry vehicleDetectorStatusGroupEntry = new ntcip_vehicleDetectorStatusGroupEntry();
	public final ntcipNodeBase	maxPedesrianDetectors = 			new ntcipNodeBase( new OID("1.3.6.1.4.1.1206.4.2.1.2.6.0" ), objectStatus.M, objectType.S, objectSupport.Yes, objectAccess.RO, objectSyntax.Integer );
	public final ntcip_pedestrianDetectorEntry pedestrianDetectorEntry = new ntcip_pedestrianDetectorEntry( );
	
	public class ntcip_vehicleDetectorEntry extends ntcipNodeBase {

		public final ntcipTableColumnNodeBase vehicleDetectorNumber = 			new ntcipTableColumnNodeBase( new OID("1.3.6.1.4.1.1206.4.2.1.2.2.1.1" ), objectStatus.M, objectType.S, objectSupport.Yes, objectAccess.RO, objectSyntax.Integer );
		public final ntcipTableColumnNodeBase vehicleDetectorOptions = 			new ntcipTableColumnNodeBase( new OID("1.3.6.1.4.1.1206.4.2.1.2.2.1.2" ), objectStatus.M, objectType.P, objectSupport.Yes, objectAccess.RW, objectSyntax.Integer );
		public final ntcipTableColumnNodeBase vehicleDetectorCallPhase = 		new ntcipTableColumnNodeBase( new OID("1.3.6.1.4.1.1206.4.2.1.2.2.1.4" ), objectStatus.M, objectType.P, objectSupport.Yes, objectAccess.RW, objectSyntax.Integer );
		public final ntcipTableColumnNodeBase vehicleDetectorSwitchPhase = 		new ntcipTableColumnNodeBase( new OID("1.3.6.1.4.1.1206.4.2.1.2.2.1.5" ), objectStatus.M, objectType.P, objectSupport.Yes, objectAccess.RW, objectSyntax.Integer );
		public final ntcipTableColumnNodeBase vehicleDetectorDelay = 			new ntcipTableColumnNodeBase( new OID("1.3.6.1.4.1.1206.4.2.1.2.2.1.6" ), objectStatus.M, objectType.P, objectSupport.Yes, objectAccess.RW, objectSyntax.Integer );
		public final ntcipTableColumnNodeBase vehicleDetectorExtend = 			new ntcipTableColumnNodeBase( new OID("1.3.6.1.4.1.1206.4.2.1.2.2.1.7" ), objectStatus.M, objectType.P, objectSupport.Yes, objectAccess.RW, objectSyntax.Integer );
		public final ntcipTableColumnNodeBase vehicleDetectorQueueLimit = 		new ntcipTableColumnNodeBase( new OID("1.3.6.1.4.1.1206.4.2.1.2.2.1.8" ), objectStatus.O, objectType.P, objectSupport.YesNo, objectAccess.RW, objectSyntax.Integer );
		public final ntcipTableColumnNodeBase vehicleDetectorNoActivity = 		new ntcipTableColumnNodeBase( new OID("1.3.6.1.4.1.1206.4.2.1.2.2.1.9" ), objectStatus.M, objectType.P, objectSupport.Yes, objectAccess.RW, objectSyntax.Integer );
		public final ntcipTableColumnNodeBase vehicleDetectorMaxPresence = 		new ntcipTableColumnNodeBase( new OID("1.3.6.1.4.1.1206.4.2.1.2.2.1.10" ), objectStatus.M, objectType.P, objectSupport.Yes, objectAccess.RW, objectSyntax.Integer );
		public final ntcipTableColumnNodeBase vehicleDetectorErraticCounts = 	new ntcipTableColumnNodeBase( new OID("1.3.6.1.4.1.1206.4.2.1.2.2.1.11" ), objectStatus.M, objectType.P, objectSupport.Yes, objectAccess.RW, objectSyntax.Integer );
		public final ntcipTableColumnNodeBase vehicleDetectorFailTime = 		new ntcipTableColumnNodeBase( new OID("1.3.6.1.4.1.1206.4.2.1.2.2.1.12" ), objectStatus.O, objectType.P, objectSupport.YesNo, objectAccess.RW, objectSyntax.Integer );
		public final ntcipTableColumnNodeBase vehicleDetectorAlarms = 			new ntcipTableColumnNodeBase( new OID("1.3.6.1.4.1.1206.4.2.1.2.2.1.13" ), objectStatus.M, objectType.S, objectSupport.Yes, objectAccess.RO, objectSyntax.Integer );
		public final ntcipTableColumnNodeBase vehicleDetectorReportedAlarms = 	new ntcipTableColumnNodeBase( new OID("1.3.6.1.4.1.1206.4.2.1.2.2.1.14" ), objectStatus.O, objectType.S, objectSupport.YesNo, objectAccess.RO, objectSyntax.Integer );
		public final ntcipTableColumnNodeBase vehicleDetectorReset = 			new ntcipTableColumnNodeBase( new OID("1.3.6.1.4.1.1206.4.2.1.2.2.1.15" ), objectStatus.M, objectType.C, objectSupport.Yes, objectAccess.RW, objectSyntax.Integer );		
		
		public ntcip_vehicleDetectorEntry(OID nodeOID, objectStatus nodeStatus, objectType nodeType, objectSupport nodeSupport,
				objectAccess nodeAccess, objectSyntax nodeSyntax) 
		{
			super( new OID("1.3.6.1.4.1.1206.4.2.1.2.2.1" ), objectStatus.M, objectType.None, objectSupport.Yes, objectAccess.NA, objectSyntax.Sequence );
			this.objIndex = vehicleDetectorNumber;
			this.objMaxCount = maxVehicleDetectors;
			this.objPropCount = 14;
		}
		public ntcip_vehicleDetectorEntry() 
		{
			super( new OID("1.3.6.1.4.1.1206.4.2.1.2.2.1" ), objectStatus.M, objectType.None, objectSupport.Yes, objectAccess.NA, objectSyntax.Sequence );
			this.objIndex = vehicleDetectorNumber;
			this.objMaxCount = maxVehicleDetectors;
			this.objPropCount = 14;
		}
		
		public void setValue ( ntcipCommunicateCore core, ntcipSignal signal, ntcipVariables data ) throws Exception
		{
			for ( int i = 0; i < data.size(); i++ )
			{
				if ( data.elementAt(i).getOID().toString().indexOf( vehicleDetectorNumber.getOID().toString() ) >= 0 ) { vehicleDetectorNumber.setValue(core, signal, data.elementAt(i).getValue(), data.elementAt(i).getOID() ); }
				else if ( data.elementAt(i).getOID().toString().indexOf( vehicleDetectorOptions.getOID().toString() ) >= 0 ) { vehicleDetectorOptions.setValue(core, signal, data.elementAt(i).getValue(), data.elementAt(i).getOID() ); }
				else if ( data.elementAt(i).getOID().toString().indexOf( vehicleDetectorCallPhase.getOID().toString() ) >= 0 ) { vehicleDetectorCallPhase.setValue(core, signal, data.elementAt(i).getValue(), data.elementAt(i).getOID() ); }
				else if ( data.elementAt(i).getOID().toString().indexOf( vehicleDetectorSwitchPhase.getOID().toString() ) >= 0 ) { vehicleDetectorSwitchPhase.setValue(core, signal, data.elementAt(i).getValue(), data.elementAt(i).getOID() ); }
				else if ( data.elementAt(i).getOID().toString().indexOf( vehicleDetectorDelay.getOID().toString() ) >= 0 ) { vehicleDetectorDelay.setValue(core, signal, data.elementAt(i).getValue(), data.elementAt(i).getOID() ); }
				else if ( data.elementAt(i).getOID().toString().indexOf( vehicleDetectorExtend.getOID().toString() ) >= 0 ) { vehicleDetectorExtend.setValue(core, signal, data.elementAt(i).getValue(), data.elementAt(i).getOID() ); }
				else if ( data.elementAt(i).getOID().toString().indexOf( vehicleDetectorQueueLimit.getOID().toString() ) >= 0 ) { vehicleDetectorQueueLimit.setValue(core, signal, data.elementAt(i).getValue(), data.elementAt(i).getOID() ); }
				else if ( data.elementAt(i).getOID().toString().indexOf( vehicleDetectorNoActivity.getOID().toString() ) >= 0 ) { vehicleDetectorNoActivity.setValue(core, signal, data.elementAt(i).getValue(), data.elementAt(i).getOID() ); }
				else if ( data.elementAt(i).getOID().toString().indexOf( vehicleDetectorMaxPresence.getOID().toString() ) >= 0 ) { vehicleDetectorMaxPresence.setValue(core, signal, data.elementAt(i).getValue(), data.elementAt(i).getOID() ); }
				else if ( data.elementAt(i).getOID().toString().indexOf( vehicleDetectorErraticCounts.getOID().toString() ) >= 0 ) { vehicleDetectorErraticCounts.setValue(core, signal, data.elementAt(i).getValue(), data.elementAt(i).getOID() ); }
				else if ( data.elementAt(i).getOID().toString().indexOf( vehicleDetectorFailTime.getOID().toString() ) >= 0 ) { vehicleDetectorFailTime.setValue(core, signal, data.elementAt(i).getValue(), data.elementAt(i).getOID() ); }
				else if ( data.elementAt(i).getOID().toString().indexOf( vehicleDetectorAlarms.getOID().toString() ) >= 0 ) { vehicleDetectorAlarms.setValue(core, signal, data.elementAt(i).getValue(), data.elementAt(i).getOID() ); }
				else if ( data.elementAt(i).getOID().toString().indexOf( vehicleDetectorReportedAlarms.getOID().toString() ) >= 0 ) { vehicleDetectorReportedAlarms.setValue(core, signal, data.elementAt(i).getValue(), data.elementAt(i).getOID() ); }
				else if ( data.elementAt(i).getOID().toString().indexOf( vehicleDetectorReset.getOID().toString() ) >= 0 ) { vehicleDetectorReset.setValue(core, signal, data.elementAt(i).getValue(), data.elementAt(i).getOID() ); }
			}
		}

	}
	
	public class ntcip_vehicleDetectorStatusGroupEntry extends ntcipNodeBase {

		public final ntcipTableColumnNodeBase vehicleDetectorStatusGroupNumber = new ntcipTableColumnNodeBase( new OID("1.3.6.1.4.1.1206.4.2.1.2.4.1.1" ), objectStatus.M, objectType.S, objectSupport.Yes, objectAccess.RO, objectSyntax.Integer );		
		public final ntcipTableColumnNodeBase vehicleDetectorStatusGroupActive = new ntcipTableColumnNodeBase( new OID("1.3.6.1.4.1.1206.4.2.1.2.4.1.2" ), objectStatus.M, objectType.S, objectSupport.Yes, objectAccess.RO, objectSyntax.Integer );		
		public final ntcipTableColumnNodeBase vehicleDetectorStatusGroupAlarms = new ntcipTableColumnNodeBase( new OID("1.3.6.1.4.1.1206.4.2.1.2.4.1.3" ), objectStatus.M, objectType.S, objectSupport.Yes, objectAccess.RO, objectSyntax.Integer );		
		
		public ntcip_vehicleDetectorStatusGroupEntry(OID nodeOID, objectStatus nodeStatus, objectType nodeType, objectSupport nodeSupport, 
				objectAccess nodeAccess, objectSyntax nodeSyntax) 
		{
			super( new OID("1.3.6.1.4.1.1206.4.2.1.2.4.1" ), objectStatus.M, objectType.None, objectSupport.Yes, objectAccess.NA, objectSyntax.Sequence );
			this.objIndex = vehicleDetectorStatusGroupNumber;
			this.objMaxCount = maxVehicleDetectorsStatusGroups;
			this.objPropCount = 3;
		}
		
		public ntcip_vehicleDetectorStatusGroupEntry( ) 
		{
			super( new OID("1.3.6.1.4.1.1206.4.2.1.2.4.1" ), objectStatus.M, objectType.None, objectSupport.Yes, objectAccess.NA, objectSyntax.Sequence );
			this.objIndex = vehicleDetectorStatusGroupNumber;
			this.objMaxCount = maxVehicleDetectorsStatusGroups;
			this.objPropCount = 3;
		}
		
		public void setValue ( ntcipCommunicateCore core, ntcipSignal signal, ntcipVariables data ) throws Exception
		{
			for ( int i = 0; i < data.size(); i++ )
			{
				if ( data.elementAt(i).getOID().toString().indexOf( vehicleDetectorStatusGroupNumber.getOID().toString() ) >= 0 ) { vehicleDetectorStatusGroupNumber.setValue(core, signal, data.elementAt(i).getValue(), data.elementAt(i).getOID() ); }
				else if ( data.elementAt(i).getOID().toString().indexOf( vehicleDetectorStatusGroupActive.getOID().toString() ) >= 0 ) { vehicleDetectorStatusGroupActive.setValue(core, signal, data.elementAt(i).getValue(), data.elementAt(i).getOID() ); }
				else if ( data.elementAt(i).getOID().toString().indexOf( vehicleDetectorStatusGroupAlarms.getOID().toString() ) >= 0 ) { vehicleDetectorStatusGroupAlarms.setValue(core, signal, data.elementAt(i).getValue(), data.elementAt(i).getOID() ); }
			}
		}
	}
	
	public class ntcip_pedestrianDetectorEntry extends ntcipNodeBase {

		public final ntcipTableColumnNodeBase pedestrianDetectorNumber = 		new ntcipTableColumnNodeBase( new OID("1.3.6.1.4.1.1206.4.2.1.2.7.1.1" ), objectStatus.M, objectType.S, objectSupport.Yes, objectAccess.RO, objectSyntax.Integer );
		public final ntcipTableColumnNodeBase pedestrianDetectorCallPhase = 	new ntcipTableColumnNodeBase( new OID("1.3.6.1.4.1.1206.4.2.1.2.7.1.2" ), objectStatus.M, objectType.P, objectSupport.Yes, objectAccess.RW, objectSyntax.Integer );
		public final ntcipTableColumnNodeBase pedestrianDetectorNoActivity = 	new ntcipTableColumnNodeBase( new OID("1.3.6.1.4.1.1206.4.2.1.2.7.1.3" ), objectStatus.M, objectType.P, objectSupport.Yes, objectAccess.RW, objectSyntax.Integer );
		public final ntcipTableColumnNodeBase pedestrianDetectorMaxPresence = 	new ntcipTableColumnNodeBase( new OID("1.3.6.1.4.1.1206.4.2.1.2.7.1.4" ), objectStatus.M, objectType.P, objectSupport.Yes, objectAccess.RW, objectSyntax.Integer );
		public final ntcipTableColumnNodeBase pedestrianDetectorErraticCounts = new ntcipTableColumnNodeBase( new OID("1.3.6.1.4.1.1206.4.2.1.2.7.1.5" ), objectStatus.M, objectType.P, objectSupport.Yes, objectAccess.RW, objectSyntax.Integer );
		public final ntcipTableColumnNodeBase pedestrianDetectorAlarms = 		new ntcipTableColumnNodeBase( new OID("1.3.6.1.4.1.1206.4.2.1.2.7.1.6" ), objectStatus.M, objectType.S, objectSupport.Yes, objectAccess.RO, objectSyntax.Integer );
		
		public ntcip_pedestrianDetectorEntry(OID nodeOID, objectStatus nodeStatus, objectType nodeType, objectSupport nodeSupport, 
				objectAccess nodeAccess, objectSyntax nodeSyntax) 
		{
			super( new OID("1.3.6.1.4.1.1206.4.2.1.2.7.1" ), objectStatus.M, objectType.None, objectSupport.Yes, objectAccess.NA, objectSyntax.Sequence );
			this.objIndex = pedestrianDetectorNumber;
			this.objMaxCount = maxPedesrianDetectors;
			this.objPropCount = 6;
		}
	
		public ntcip_pedestrianDetectorEntry( ) 
		{
			super( new OID("1.3.6.1.4.1.1206.4.2.1.2.7.1" ), objectStatus.M, objectType.None, objectSupport.Yes, objectAccess.NA, objectSyntax.Sequence );
			this.objIndex = pedestrianDetectorNumber;
			this.objMaxCount = maxPedesrianDetectors;
			this.objPropCount = 6;
		}
		
		public void setValue ( ntcipCommunicateCore core, ntcipSignal signal, ntcipVariables data ) throws Exception
		{
			for ( int i = 0; i < data.size(); i++ )
			{
				if ( data.elementAt(i).getOID().toString().indexOf( pedestrianDetectorNumber.getOID().toString() ) >= 0 ) { pedestrianDetectorNumber.setValue(core, signal, data.elementAt(i).getValue(), data.elementAt(i).getOID() ); }
				else if ( data.elementAt(i).getOID().toString().indexOf( pedestrianDetectorCallPhase.getOID().toString() ) >= 0 ) { pedestrianDetectorCallPhase.setValue(core, signal, data.elementAt(i).getValue(), data.elementAt(i).getOID() ); }
				else if ( data.elementAt(i).getOID().toString().indexOf( pedestrianDetectorNoActivity.getOID().toString() ) >= 0 ) { pedestrianDetectorNoActivity.setValue(core, signal, data.elementAt(i).getValue(), data.elementAt(i).getOID() ); }
				else if ( data.elementAt(i).getOID().toString().indexOf( pedestrianDetectorMaxPresence.getOID().toString() ) >= 0 ) { pedestrianDetectorMaxPresence.setValue(core, signal, data.elementAt(i).getValue(), data.elementAt(i).getOID() ); }
				else if ( data.elementAt(i).getOID().toString().indexOf( pedestrianDetectorErraticCounts.getOID().toString() ) >= 0 ) { pedestrianDetectorErraticCounts.setValue(core, signal, data.elementAt(i).getValue(), data.elementAt(i).getOID() ); }
				else if ( data.elementAt(i).getOID().toString().indexOf( pedestrianDetectorAlarms.getOID().toString() ) >= 0 ) { pedestrianDetectorAlarms.setValue(core, signal, data.elementAt(i).getValue(), data.elementAt(i).getOID() ); }
			}
		}
	}
}





























