package communicate.ntcipCommand;


import org.snmp4j.smi.OID;

import communicate.smpCommunicate.ntcipSignal;

public class ntcipPhaseConformanceGroup extends ntcipNodeBase {
	
	private static ntcipPhaseConformanceGroup obj_ntcipPhaseConformanceGroup = null;
	
	public static ntcipPhaseConformanceGroup get_ntcipPhaseConformanceGroup ()
	{
		if ( obj_ntcipPhaseConformanceGroup != null )
		{
			return obj_ntcipPhaseConformanceGroup;
		}
		else
		{
			return new ntcipPhaseConformanceGroup( true );
		}
	}
	

	private ntcipPhaseConformanceGroup( OID nodeOID, objectStatus nodeStatus, objectType nodeType, objectSupport nodeSupport,
			objectAccess nodeAccess, objectSyntax nodeSyntax )  
	{
		super( new OID("1.3.6.1.4.1.1206.4.2.1.1" ), objectStatus.M, objectType.None, objectSupport.Yes, objectAccess.None, objectSyntax.None );
	}

	public ntcipPhaseConformanceGroup( ) throws Exception
	{
		super( new OID("1.3.6.1.4.1.1206.4.2.1.1" ), objectStatus.M, objectType.None, objectSupport.Yes, objectAccess.None, objectSyntax.None );
		throw new Exception("ntcipPhaseConformanceGroup can't be create, please use static method get_ntcipPhaseConformanceGroup get it object.");
	}
	
	private ntcipPhaseConformanceGroup( boolean Index )
	{
		super( new OID("1.3.6.1.4.1.1206.4.2.1.1" ), objectStatus.M, objectType.None, objectSupport.Yes, objectAccess.None, objectSyntax.None );
	}

	
	
	// 内容定义
	public final ntcipNodeBase 		maxPhases = 						new ntcipNodeBase( new OID("1.3.6.1.4.1.1206.4.2.1.1.1.0" ), objectStatus.M, objectType.S, objectSupport.Yes, objectAccess.RO, objectSyntax.Integer );
	public final ntcip_phaseEntry 	phaseEntry = 						new ntcip_phaseEntry( ); 
	public final ntcipNodeBase 		maxPhaseGroups = 					new ntcipNodeBase( new OID("1.3.6.1.4.1.1206.4.2.1.1.3.0" ), objectStatus.M, objectType.S, objectSupport.Yes, objectAccess.RO, objectSyntax.Integer );
	public final ntcip_phaseStatusGroupEntry phaseStatusGroupEntry = 	new ntcip_phaseStatusGroupEntry();
	public final ntcip_phaseControlGroupEntry phaseControlGroupEntry = 	new ntcip_phaseControlGroupEntry();
	
	
	public final ntcipNodeBase 		communityNamesMax = 	new ntcipNodeBase( new OID("1.3.6.1.4.1.1206.4.2.6.5.2.0" ), objectStatus.M, objectType.S, objectSupport.Yes, objectAccess.RO, objectSyntax.Integer );
	public final ntcip_communityNameTableEntry 	communityNameTableEntry = 		new ntcip_communityNameTableEntry( ); 

	
	// 内容类定义
	
	public class ntcip_phaseEntry extends ntcipNodeBase  {

		public final ntcipTableColumnNodeBase phaseNumber = 				new ntcipTableColumnNodeBase( new OID("1.3.6.1.4.1.1206.4.2.1.1.2.1.1" ), objectStatus.M, objectType.S, objectSupport.Yes, objectAccess.RO, objectSyntax.Integer );;
		public final ntcipTableColumnNodeBase phaseWalk = 					new ntcipTableColumnNodeBase( new OID("1.3.6.1.4.1.1206.4.2.1.1.2.1.2" ), objectStatus.M, objectType.P, objectSupport.Yes, objectAccess.RW, objectSyntax.Integer );;
		public final ntcipTableColumnNodeBase phasePedestrianClear = 		new ntcipTableColumnNodeBase( new OID("1.3.6.1.4.1.1206.4.2.1.1.2.1.3" ), objectStatus.M, objectType.P, objectSupport.Yes, objectAccess.RW, objectSyntax.Integer );;
		public final ntcipTableColumnNodeBase phaseMinimumGreen = 			new ntcipTableColumnNodeBase( new OID("1.3.6.1.4.1.1206.4.2.1.1.2.1.4" ), objectStatus.M, objectType.P, objectSupport.Yes, objectAccess.RW, objectSyntax.Integer );;
		public final ntcipTableColumnNodeBase phasePassage = 				new ntcipTableColumnNodeBase( new OID("1.3.6.1.4.1.1206.4.2.1.1.2.1.5" ), objectStatus.M, objectType.P, objectSupport.Yes, objectAccess.RW, objectSyntax.Integer );;
		public final ntcipTableColumnNodeBase phaseMaximum1 = 				new ntcipTableColumnNodeBase( new OID("1.3.6.1.4.1.1206.4.2.1.1.2.1.6" ), objectStatus.M, objectType.P, objectSupport.Yes, objectAccess.RW, objectSyntax.Integer );;
		public final ntcipTableColumnNodeBase phaseMaximum2 = 				new ntcipTableColumnNodeBase( new OID("1.3.6.1.4.1.1206.4.2.1.1.2.1.7" ), objectStatus.M, objectType.P, objectSupport.Yes, objectAccess.RW, objectSyntax.Integer );;
		public final ntcipTableColumnNodeBase phaseYellowChange = 			new ntcipTableColumnNodeBase( new OID("1.3.6.1.4.1.1206.4.2.1.1.2.1.8" ), objectStatus.M, objectType.P, objectSupport.Yes, objectAccess.RW, objectSyntax.Integer );;
		public final ntcipTableColumnNodeBase phaseRedClear = 				new ntcipTableColumnNodeBase( new OID("1.3.6.1.4.1.1206.4.2.1.1.2.1.9" ), objectStatus.M, objectType.P, objectSupport.Yes, objectAccess.RW, objectSyntax.Integer );;
		public final ntcipTableColumnNodeBase phaseRedRevert = 				new ntcipTableColumnNodeBase( new OID("1.3.6.1.4.1.1206.4.2.1.1.2.1.10" ), objectStatus.O, objectType.P, objectSupport.YesNo, objectAccess.RW, objectSyntax.Integer );;
		public final ntcipTableColumnNodeBase phaseAddedInitial = 			new ntcipTableColumnNodeBase( new OID("1.3.6.1.4.1.1206.4.2.1.1.2.1.11" ), objectStatus.M, objectType.P, objectSupport.Yes, objectAccess.RW, objectSyntax.Integer );;
		public final ntcipTableColumnNodeBase phaseMaximumInitial = 		new ntcipTableColumnNodeBase( new OID("1.3.6.1.4.1.1206.4.2.1.1.2.1.12" ), objectStatus.M, objectType.P, objectSupport.Yes, objectAccess.RW, objectSyntax.Integer );;
		public final ntcipTableColumnNodeBase phaseTimeBeforeReduction = 	new ntcipTableColumnNodeBase( new OID("1.3.6.1.4.1.1206.4.2.1.1.2.1.13" ), objectStatus.M, objectType.P, objectSupport.Yes, objectAccess.RW, objectSyntax.Integer );;
		public final ntcipTableColumnNodeBase phaseCarsBeforeReduction = 	new ntcipTableColumnNodeBase( new OID("1.3.6.1.4.1.1206.4.2.1.1.2.1.14" ), objectStatus.O, objectType.P, objectSupport.YesNo, objectAccess.RW, objectSyntax.Integer );;
		public final ntcipTableColumnNodeBase phaseTimeToReduce = 			new ntcipTableColumnNodeBase( new OID("1.3.6.1.4.1.1206.4.2.1.1.2.1.15" ), objectStatus.M, objectType.P, objectSupport.Yes, objectAccess.RW, objectSyntax.Integer );;
		public final ntcipTableColumnNodeBase phaseReduceBy = 				new ntcipTableColumnNodeBase( new OID("1.3.6.1.4.1.1206.4.2.1.1.2.1.16" ), objectStatus.O, objectType.P, objectSupport.YesNo, objectAccess.RW, objectSyntax.Integer );;
		public final ntcipTableColumnNodeBase phaseMinimumGap = 			new ntcipTableColumnNodeBase( new OID("1.3.6.1.4.1.1206.4.2.1.1.2.1.17" ), objectStatus.M, objectType.P, objectSupport.Yes, objectAccess.RW, objectSyntax.Integer );;
		public final ntcipTableColumnNodeBase phaseDynamicMaxLimit = 		new ntcipTableColumnNodeBase( new OID("1.3.6.1.4.1.1206.4.2.1.1.2.1.18" ), objectStatus.O, objectType.P, objectSupport.YesNo, objectAccess.RW, objectSyntax.Integer );;
		public final ntcipTableColumnNodeBase phaseDynamicMaxStep = 		new ntcipTableColumnNodeBase( new OID("1.3.6.1.4.1.1206.4.2.1.1.2.1.19" ), objectStatus.O, objectType.P, objectSupport.YesNo, objectAccess.RW, objectSyntax.Integer );;
		public final ntcipTableColumnNodeBase phaseStartup = 				new ntcipTableColumnNodeBase( new OID("1.3.6.1.4.1.1206.4.2.1.1.2.1.20" ), objectStatus.M, objectType.P2, objectSupport.Yes, objectAccess.RW, objectSyntax.Integer );;
		public final ntcipTableColumnNodeBase phaseOptions = 				new ntcipTableColumnNodeBase( new OID("1.3.6.1.4.1.1206.4.2.1.1.2.1.21" ), objectStatus.M, objectType.P2, objectSupport.Yes, objectAccess.RW, objectSyntax.Integer );;
		public final ntcipTableColumnNodeBase phaseRing = 					new ntcipTableColumnNodeBase( new OID("1.3.6.1.4.1.1206.4.2.1.1.2.1.22" ), objectStatus.M, objectType.P2, objectSupport.Yes, objectAccess.RW, objectSyntax.Integer );;
		public final ntcipTableColumnNodeBase phaseConcurrency = 			new ntcipTableColumnNodeBase( new OID("1.3.6.1.4.1.1206.4.2.1.1.2.1.23" ), objectStatus.M, objectType.P2, objectSupport.Yes, objectAccess.RW, objectSyntax.OctetString );;
		
		private ntcip_phaseEntry( OID nodeOID, objectStatus nodeStatus, objectType nodeType, objectSupport nodeSupport,
				objectAccess nodeAccess, objectSyntax nodeSyntax )
		{
			super( new OID("1.3.6.1.4.1.1206.4.2.1.1.2.1" ), objectStatus.M, objectType.None, objectSupport.Yes, objectAccess.NA, objectSyntax.Sequence );
			this.objIndex = phaseNumber;
			this.objMaxCount = maxPhases;
			this.objPropCount = 23;
		}
		
		public ntcip_phaseEntry( )
		{
			super( new OID("1.3.6.1.4.1.1206.4.2.1.1.2.1" ), objectStatus.M, objectType.None, objectSupport.Yes, objectAccess.NA, objectSyntax.Sequence );
			this.objIndex = phaseNumber;
			this.objMaxCount = maxPhases;
			this.objPropCount = 23;
		}
		
		public void setValue ( ntcipCommunicateCore core, ntcipSignal signal, ntcipVariables data ) throws Exception
		{
			for ( int i = 0; i < data.size(); i++ )
			{
				if ( data.elementAt(i).getOID().toString().indexOf( phaseNumber.getOID().toString() ) >= 0 ) { phaseNumber.setValue(core, signal, data.elementAt(i).getValue(), data.elementAt(i).getOID() ); }
				else if ( data.elementAt(i).getOID().toString().indexOf( phaseWalk.getOID().toString() ) >= 0 ) { phaseWalk.setValue(core, signal, data.elementAt(i).getValue(), data.elementAt(i).getOID() ); }
				else if ( data.elementAt(i).getOID().toString().indexOf( phasePedestrianClear.getOID().toString() ) >= 0 ) { phasePedestrianClear.setValue(core, signal, data.elementAt(i).getValue(), data.elementAt(i).getOID() ); }
				else if ( data.elementAt(i).getOID().toString().indexOf( phaseMinimumGreen.getOID().toString() ) >= 0 ) { phaseMinimumGreen.setValue(core, signal, data.elementAt(i).getValue(), data.elementAt(i).getOID() ); }
				else if ( data.elementAt(i).getOID().toString().indexOf( phasePassage.getOID().toString() ) >= 0 ) { phasePassage.setValue(core, signal, data.elementAt(i).getValue(), data.elementAt(i).getOID() ); }
				else if ( data.elementAt(i).getOID().toString().indexOf( phaseMaximum1.getOID().toString() ) >= 0 ) { phaseMaximum1.setValue(core, signal, data.elementAt(i).getValue(), data.elementAt(i).getOID() ); }
				else if ( data.elementAt(i).getOID().toString().indexOf( phaseMaximum2.getOID().toString() ) >= 0 ) { phaseMaximum2.setValue(core, signal, data.elementAt(i).getValue(), data.elementAt(i).getOID() ); }
				else if ( data.elementAt(i).getOID().toString().indexOf( phaseYellowChange.getOID().toString() ) >= 0 ) { phaseYellowChange.setValue(core, signal, data.elementAt(i).getValue(), data.elementAt(i).getOID() ); }
				else if ( data.elementAt(i).getOID().toString().indexOf( phaseRedClear.getOID().toString() ) >= 0 ) { phaseRedClear.setValue(core, signal, data.elementAt(i).getValue(), data.elementAt(i).getOID() ); }
				else if ( data.elementAt(i).getOID().toString().indexOf( phaseRedRevert.getOID().toString() ) >= 0 ) { phaseRedRevert.setValue(core, signal, data.elementAt(i).getValue(), data.elementAt(i).getOID() ); }
				else if ( data.elementAt(i).getOID().toString().indexOf( phaseAddedInitial.getOID().toString() ) >= 0 ) { phaseAddedInitial.setValue(core, signal, data.elementAt(i).getValue(), data.elementAt(i).getOID() ); }
				else if ( data.elementAt(i).getOID().toString().indexOf( phaseMaximumInitial.getOID().toString() ) >= 0 ) { phaseMaximumInitial.setValue(core, signal, data.elementAt(i).getValue(), data.elementAt(i).getOID() ); }
				else if ( data.elementAt(i).getOID().toString().indexOf( phaseTimeBeforeReduction.getOID().toString() ) >= 0 ) { phaseTimeBeforeReduction.setValue(core, signal, data.elementAt(i).getValue(), data.elementAt(i).getOID() ); }
				else if ( data.elementAt(i).getOID().toString().indexOf( phaseCarsBeforeReduction.getOID().toString() ) >= 0 ) { phaseCarsBeforeReduction.setValue(core, signal, data.elementAt(i).getValue(), data.elementAt(i).getOID() ); }
				else if ( data.elementAt(i).getOID().toString().indexOf( phaseTimeToReduce.getOID().toString() ) >= 0 ) { phaseTimeToReduce.setValue(core, signal, data.elementAt(i).getValue(), data.elementAt(i).getOID() ); }
				else if ( data.elementAt(i).getOID().toString().indexOf( phaseReduceBy.getOID().toString() ) >= 0 ) { phaseReduceBy.setValue(core, signal, data.elementAt(i).getValue(), data.elementAt(i).getOID() ); }
				else if ( data.elementAt(i).getOID().toString().indexOf( phaseMinimumGap.getOID().toString() ) >= 0 ) { phaseMinimumGap.setValue(core, signal, data.elementAt(i).getValue(), data.elementAt(i).getOID() ); }
				else if ( data.elementAt(i).getOID().toString().indexOf( phaseDynamicMaxLimit.getOID().toString() ) >= 0 ) { phaseDynamicMaxLimit.setValue(core, signal, data.elementAt(i).getValue(), data.elementAt(i).getOID() ); }
				else if ( data.elementAt(i).getOID().toString().indexOf( phaseDynamicMaxStep.getOID().toString() ) >= 0 ) { phaseDynamicMaxStep.setValue(core, signal, data.elementAt(i).getValue(), data.elementAt(i).getOID() ); }
				else if ( data.elementAt(i).getOID().toString().indexOf( phaseStartup.getOID().toString() ) >= 0 ) { phaseStartup.setValue(core, signal, data.elementAt(i).getValue(), data.elementAt(i).getOID() ); }
				else if ( data.elementAt(i).getOID().toString().indexOf( phaseOptions.getOID().toString() ) >= 0 ) { phaseOptions.setValue(core, signal, data.elementAt(i).getValue(), data.elementAt(i).getOID() ); }
				else if ( data.elementAt(i).getOID().toString().indexOf( phaseRing.getOID().toString() ) >= 0 ) { phaseRing.setValue(core, signal, data.elementAt(i).getValue(), data.elementAt(i).getOID() ); }
				else if ( data.elementAt(i).getOID().toString().indexOf( phaseConcurrency.getOID().toString() ) >= 0 ) { phaseConcurrency.setValue(core, signal, data.elementAt(i).getValue(), data.elementAt(i).getOID() ); }			}
		}

	}
	
	public class ntcip_phaseStatusGroupEntry extends ntcipNodeBase {

		public final ntcipTableColumnNodeBase phaseStatusGroupNumber = 	new ntcipTableColumnNodeBase( new OID("1.3.6.1.4.1.1206.4.2.1.1.4.1.1" ), objectStatus.M, objectType.S, objectSupport.Yes, objectAccess.RO, objectSyntax.Integer );
		public final ntcipTableColumnNodeBase phaseStatusGroupReds = 		new ntcipTableColumnNodeBase( new OID("1.3.6.1.4.1.1206.4.2.1.1.4.1.2" ), objectStatus.M, objectType.S, objectSupport.Yes, objectAccess.RO, objectSyntax.Integer );
		public final ntcipTableColumnNodeBase phaseStatusGroupYellows = 	new ntcipTableColumnNodeBase( new OID("1.3.6.1.4.1.1206.4.2.1.1.4.1.3" ), objectStatus.M, objectType.S, objectSupport.Yes, objectAccess.RO, objectSyntax.Integer );
		public final ntcipTableColumnNodeBase phaseStatusGroupGreens = 	new ntcipTableColumnNodeBase( new OID("1.3.6.1.4.1.1206.4.2.1.1.4.1.4" ), objectStatus.M, objectType.S, objectSupport.Yes, objectAccess.RO, objectSyntax.Integer );
		public final ntcipTableColumnNodeBase phaseStatusGroupDontWalks = 	new ntcipTableColumnNodeBase( new OID("1.3.6.1.4.1.1206.4.2.1.1.4.1.5" ), objectStatus.M, objectType.S, objectSupport.Yes, objectAccess.RO, objectSyntax.Integer );
		public final ntcipTableColumnNodeBase phaseStatusGroupPedClears = 	new ntcipTableColumnNodeBase( new OID("1.3.6.1.4.1.1206.4.2.1.1.4.1.6" ), objectStatus.M, objectType.S, objectSupport.Yes, objectAccess.RO, objectSyntax.Integer );
		public final ntcipTableColumnNodeBase phaseStatusGroupWalks = 		new ntcipTableColumnNodeBase( new OID("1.3.6.1.4.1.1206.4.2.1.1.4.1.7" ), objectStatus.M, objectType.S, objectSupport.Yes, objectAccess.RO, objectSyntax.Integer );
		public final ntcipTableColumnNodeBase phaseStatusGroupVehCalls = 	new ntcipTableColumnNodeBase( new OID("1.3.6.1.4.1.1206.4.2.1.1.4.1.8" ), objectStatus.M, objectType.S, objectSupport.Yes, objectAccess.RO, objectSyntax.Integer );
		public final ntcipTableColumnNodeBase phaseStatusGroupPedCalls = 	new ntcipTableColumnNodeBase( new OID("1.3.6.1.4.1.1206.4.2.1.1.4.1.9" ), objectStatus.M, objectType.S, objectSupport.Yes, objectAccess.RO, objectSyntax.Integer );
		public final ntcipTableColumnNodeBase phaseStatusGroupPhaseOns = 	new ntcipTableColumnNodeBase( new OID("1.3.6.1.4.1.1206.4.2.1.1.4.1.10" ), objectStatus.M, objectType.S, objectSupport.Yes, objectAccess.RO, objectSyntax.Integer );
		public final ntcipTableColumnNodeBase phaseStatusGroupPhaseNexts = new ntcipTableColumnNodeBase( new OID("1.3.6.1.4.1.1206.4.2.1.1.4.1.11" ), objectStatus.M, objectType.S, objectSupport.Yes, objectAccess.RO, objectSyntax.Integer );		

		public ntcip_phaseStatusGroupEntry(OID nodeOID, objectStatus nodeStatus, objectType nodeType, objectSupport nodeSupport, 
				objectAccess nodeAccess, objectSyntax nodeSyntax) 
		{
			super( new OID("1.3.6.1.4.1.1206.4.2.1.1.4.1" ), objectStatus.M, objectType.None, objectSupport.Yes, objectAccess.NA, objectSyntax.Sequence );
			this.objIndex = phaseStatusGroupNumber;
			this.objMaxCount = maxPhaseGroups;
			this.objPropCount = 11;
		}

		public ntcip_phaseStatusGroupEntry() 
		{
			super( new OID("1.3.6.1.4.1.1206.4.2.1.1.4.1" ), objectStatus.M, objectType.None, objectSupport.Yes, objectAccess.NA, objectSyntax.Sequence );
			this.objIndex = phaseStatusGroupNumber;
			this.objMaxCount = maxPhaseGroups;
			this.objPropCount = 11;
		}

		public void setValue ( ntcipCommunicateCore core, ntcipSignal signal, ntcipVariables data ) throws Exception
		{
			for ( int i = 0; i < data.size(); i++ )
			{
				if ( data.elementAt(i).getOID().toString().indexOf(phaseStatusGroupNumber.getOID().toString() ) >= 0 ) { phaseStatusGroupNumber.setValue(core, signal, data.elementAt(i).getValue(), data.elementAt(i).getOID() ); }
				else if ( data.elementAt(i).getOID().toString().indexOf(phaseStatusGroupReds.getOID().toString() ) >= 0 ) { phaseStatusGroupReds.setValue(core, signal, data.elementAt(i).getValue(), data.elementAt(i).getOID() ); }
				else if ( data.elementAt(i).getOID().toString().indexOf(phaseStatusGroupYellows.getOID().toString() ) >= 0 ) { phaseStatusGroupYellows.setValue(core, signal, data.elementAt(i).getValue(), data.elementAt(i).getOID() ); }
				else if ( data.elementAt(i).getOID().toString().indexOf(phaseStatusGroupGreens.getOID().toString() ) >= 0 ) { phaseStatusGroupGreens.setValue(core, signal, data.elementAt(i).getValue(), data.elementAt(i).getOID() ); }
				else if ( data.elementAt(i).getOID().toString().indexOf(phaseStatusGroupDontWalks.getOID().toString() ) >= 0 ) { phaseStatusGroupDontWalks.setValue(core, signal, data.elementAt(i).getValue(), data.elementAt(i).getOID() ); }
				else if ( data.elementAt(i).getOID().toString().indexOf(phaseStatusGroupPedClears.getOID().toString() ) >= 0 ) { phaseStatusGroupPedClears.setValue(core, signal, data.elementAt(i).getValue(), data.elementAt(i).getOID() ); }
				else if ( data.elementAt(i).getOID().toString().indexOf(phaseStatusGroupWalks.getOID().toString() ) >= 0 ) { phaseStatusGroupWalks.setValue(core, signal, data.elementAt(i).getValue(), data.elementAt(i).getOID() ); }
				else if ( data.elementAt(i).getOID().toString().indexOf(phaseStatusGroupVehCalls.getOID().toString() ) >= 0 ) { phaseStatusGroupVehCalls.setValue(core, signal, data.elementAt(i).getValue(), data.elementAt(i).getOID() ); }
				else if ( data.elementAt(i).getOID().toString().indexOf(phaseStatusGroupPedCalls.getOID().toString() ) >= 0 ) { phaseStatusGroupPedCalls.setValue(core, signal, data.elementAt(i).getValue(), data.elementAt(i).getOID() ); }
				else if ( data.elementAt(i).getOID().toString().indexOf(phaseStatusGroupPhaseOns.getOID().toString() ) >= 0 ) { phaseStatusGroupPhaseOns.setValue(core, signal, data.elementAt(i).getValue(), data.elementAt(i).getOID() ); }
				else if ( data.elementAt(i).getOID().toString().indexOf(phaseStatusGroupPhaseNexts.getOID().toString() ) >= 0 ) { phaseStatusGroupPhaseNexts.setValue(core, signal, data.elementAt(i).getValue(), data.elementAt(i).getOID() ); }
			}
		}

	}
	
	public class ntcip_phaseControlGroupEntry extends ntcipNodeBase {

		public final ntcipTableColumnNodeBase phaseControlGroupNumber = 	new ntcipTableColumnNodeBase( new OID("1.3.6.1.4.1.1206.4.2.1.1.5.1.1" ), objectStatus.M, objectType.S, objectSupport.Yes, objectAccess.RO, objectSyntax.Integer );
		public final ntcipTableColumnNodeBase phaseControlGroupPhaseOmit = 	new ntcipTableColumnNodeBase( new OID("1.3.6.1.4.1.1206.4.2.1.1.5.1.2" ), objectStatus.M, objectType.C, objectSupport.Yes, objectAccess.RW, objectSyntax.Integer );
		public final ntcipTableColumnNodeBase phaseControlGroupPedOmit = 	new ntcipTableColumnNodeBase( new OID("1.3.6.1.4.1.1206.4.2.1.1.5.1.3" ), objectStatus.M, objectType.C, objectSupport.Yes, objectAccess.RW, objectSyntax.Integer );
		public final ntcipTableColumnNodeBase phaseControlGroupHold = 		new ntcipTableColumnNodeBase( new OID("1.3.6.1.4.1.1206.4.2.1.1.5.1.4" ), objectStatus.M, objectType.C, objectSupport.Yes, objectAccess.RW, objectSyntax.Integer );
		public final ntcipTableColumnNodeBase phaseControlGroupForceOff =	new ntcipTableColumnNodeBase( new OID("1.3.6.1.4.1.1206.4.2.1.1.5.1.5" ), objectStatus.O, objectType.C, objectSupport.YesNo, objectAccess.RW, objectSyntax.Integer );
		public final ntcipTableColumnNodeBase phaseControlGroupVehCall = 	new ntcipTableColumnNodeBase( new OID("1.3.6.1.4.1.1206.4.2.1.1.5.1.6" ), objectStatus.M, objectType.C, objectSupport.Yes, objectAccess.RW, objectSyntax.Integer );
		public final ntcipTableColumnNodeBase phaseControlGroupPedCall = 	new ntcipTableColumnNodeBase( new OID("1.3.6.1.4.1.1206.4.2.1.1.5.1.7" ), objectStatus.M, objectType.C, objectSupport.Yes, objectAccess.RW, objectSyntax.Integer );
		
		public ntcip_phaseControlGroupEntry(OID nodeOID, objectStatus nodeStatus, objectType nodeType, objectSupport nodeSupport, 
				objectAccess nodeAccess, objectSyntax nodeSyntax) 
		{
			super( new OID("1.3.6.1.4.1.1206.4.2.1.1.5.1" ), objectStatus.M, objectType.None, objectSupport.Yes, objectAccess.NA, objectSyntax.Sequence );
			this.objIndex = phaseControlGroupNumber;
			this.objMaxCount = maxPhaseGroups;
			this.objPropCount = 7;
		}
		
		public ntcip_phaseControlGroupEntry() 
		{
			super( new OID("1.3.6.1.4.1.1206.4.2.1.1.5.1" ), objectStatus.M, objectType.None, objectSupport.Yes, objectAccess.NA, objectSyntax.Sequence );
			this.objIndex = phaseControlGroupNumber;
			this.objMaxCount = maxPhaseGroups;
			this.objPropCount = 7;
		}
		
		public void setValue ( ntcipCommunicateCore core, ntcipSignal signal, ntcipVariables data ) throws Exception
		{
			for ( int i = 0; i < data.size(); i++ )
			{
				if ( data.elementAt(i).getOID().toString().indexOf(phaseControlGroupNumber.getOID().toString() ) >= 0 ) 
					{ phaseControlGroupNumber.setValue(core, signal, data.elementAt(i).getValue(), data.elementAt(i).getOID() ); }
				else if ( data.elementAt(i).getOID().toString().indexOf(phaseControlGroupPhaseOmit.getOID().toString() )  >= 0 ) 
					{ phaseControlGroupPhaseOmit.setValue(core, signal, data.elementAt(i).getValue(), data.elementAt(i).getOID() ); }
				else if ( data.elementAt(i).getOID().toString().indexOf(phaseControlGroupPedOmit.getOID().toString() ) >= 0 ) 
					{ phaseControlGroupPedOmit.setValue(core, signal, data.elementAt(i).getValue(), data.elementAt(i).getOID() ); }
				else if ( data.elementAt(i).getOID().toString().indexOf(phaseControlGroupHold.getOID().toString() ) >= 0 ) 
					{ phaseControlGroupHold.setValue(core, signal, data.elementAt(i).getValue(), data.elementAt(i).getOID() ); }
				else if ( data.elementAt(i).getOID().toString().indexOf(phaseControlGroupForceOff.getOID().toString() ) >= 0 ) 
					{ phaseControlGroupForceOff.setValue(core, signal, data.elementAt(i).getValue(), data.elementAt(i).getOID() ); }
				else if ( data.elementAt(i).getOID().toString().indexOf(phaseControlGroupVehCall.getOID().toString() ) >= 0 ) 
					{ phaseControlGroupVehCall.setValue(core, signal, data.elementAt(i).getValue(), data.elementAt(i).getOID() ); }
				else if ( data.elementAt(i).getOID().toString().indexOf(phaseControlGroupPedCall.getOID().toString() ) >= 0 ) 
					{ phaseControlGroupPedCall.setValue(core, signal, data.elementAt(i).getValue(), data.elementAt(i).getOID() ); }
			}
		}

	}
	
	
	public class ntcip_communityNameTableEntry  extends ntcipNodeBase {

		public final ntcipTableColumnNodeBase communityNameIndex = new ntcipTableColumnNodeBase( new OID("1.3.6.1.4.1.1206.4.2.6.5.3.1.1" ), objectStatus.M, objectType.P2, objectSupport.Yes, objectAccess.RO, objectSyntax.Integer );
		public final ntcipTableColumnNodeBase communityNameUser = new ntcipTableColumnNodeBase( new OID("1.3.6.1.4.1.1206.4.2.6.5.3.1.2" ), objectStatus.M, objectType.P2, objectSupport.Yes, objectAccess.RW, objectSyntax.OctetString );
		public final ntcipTableColumnNodeBase communityNameAccessMask = new ntcipTableColumnNodeBase( new OID("1.3.6.1.4.1.1206.4.2.6.5.3.1.3" ), objectStatus.M, objectType.P2, objectSupport.Yes, objectAccess.RW, objectSyntax.Integer );
		
		public ntcip_communityNameTableEntry(OID nodeOID,
				objectStatus nodeStatus, objectType nodeType,
				objectSupport nodeSupport, objectAccess nodeAccess,
				objectSyntax nodeSyntax) {
			super( new OID("1.3.6.1.4.1.1206.4.2.6.5.3.1" ), objectStatus.M, objectType.None, objectSupport.Yes, objectAccess.NA, objectSyntax.Sequence );
			this.objIndex = communityNameIndex;
			this.objMaxCount = communityNamesMax; 
			this.objPropCount = 3;
		}
		
		public ntcip_communityNameTableEntry()
		{
			super( new OID("1.3.6.1.4.1.1206.4.2.6.5.3.1" ), objectStatus.M, objectType.None, objectSupport.Yes, objectAccess.NA, objectSyntax.Sequence );
			this.objIndex = communityNameIndex;
			this.objMaxCount = communityNamesMax; 
			this.objPropCount = 3;
		}
		
		public void setValue ( ntcipCommunicateCore core, ntcipSignal signal, ntcipVariables data ) throws Exception
		{
			for ( int i = 0; i < data.size(); i++ )
			{
				if ( data.elementAt(i).getOID().toString().indexOf(communityNameIndex.getOID().toString() ) >= 0 ) 
					{ communityNameIndex.setValue(core, signal, data.elementAt(i).getValue(), data.elementAt(i).getOID() ); }
				else if ( data.elementAt(i).getOID().toString().indexOf(communityNameUser.getOID().toString() )  >= 0 ) 
					{ communityNameUser.setValue(core, signal, data.elementAt(i).getValue(), data.elementAt(i).getOID() ); }
				else if ( data.elementAt(i).getOID().toString().indexOf(communityNameAccessMask.getOID().toString() ) >= 0 ) 
					{ communityNameAccessMask.setValue(core, signal, data.elementAt(i).getValue(), data.elementAt(i).getOID() ); }
			}
		}
		
	}
	
	
}
