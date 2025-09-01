package communicate.smpCommunicate;

import java.util.Vector;

import communicate.ControlPlanTransform;
import communicate.ntcipCommand.ntcipCommunicateCore;
import communicate.ntcipCommand.ntcipCommunityNameTableEntries;
import communicate.ntcipCommand.ntcipConfigurationConformanceGroup;
import communicate.ntcipCommand.ntcipControlSchemeConfigurationSetAnswer;
import communicate.ntcipCommand.ntcipDatabaseManagementConformanceGroup;
import communicate.ntcipCommand.ntcipDetectorConformanceGroup;
import communicate.ntcipCommand.ntcipModuleTableEntries;
import communicate.ntcipCommand.ntcipOutputConfigurationSetAnswer;
import communicate.ntcipCommand.ntcipPedestrianDetectorEntries;
import communicate.ntcipCommand.ntcipPhaseConformanceGroup;
import communicate.ntcipCommand.ntcipPhaseControlGroupEntries;
import communicate.ntcipCommand.ntcipPhaseEntries;
import communicate.ntcipCommand.ntcipPhaseStatusGroupEntries;
import communicate.ntcipCommand.ntcipSNMPGroup;
import communicate.ntcipCommand.ntcipVariables;
import communicate.ntcipCommand.ntcipVehicleDetectorEntries;
import communicate.ntcipCommand.ntcipVehicleDetectorStatusGroupEntries;
import communicate.ownCommand.ownControlSchemeConfigurationEntry;
import communicate.ownCommand.ownControlSchemeConfigurationSetAnswer;
import communicate.ownCommand.ownLanePassage;
import communicate.ownCommand.ownOutputConfigurationEntry;
import communicate.ownCommand.ownOutputConfigurationSetAnswer;
import communicate.ownCommand.ownCommandBase.ownOperationObject;
import communicate.ownCommand.ownControlSchemeConfigurationEntry.ownControlSchemeControlMode;
import communicate.ownCommand.ownControlSchemeConfigurationEntry.ownPhaseConfiguration;

public class ntcipSignal extends smpSignal {

	private ntcipCommunicateCore core = null;

	private ntcipSignal ( String IPAddress, int Port ) throws Exception
	{
		super( IPAddress, Port );
	}
	
	public ntcipSignal(String IPAddress, int Port, ntcipCommunicateCore CommCore)
			throws Exception {
		super(IPAddress, Port );
		core = CommCore;
	}
	
	// NTCIP command set ============================================================
	
	
	

	// 1206.4.2.1.1.1.0
	public int get_maxPhases() throws Exception
	{
		ntcipPhaseConformanceGroup ntcipCmd = ntcipPhaseConformanceGroup.get_ntcipPhaseConformanceGroup();
		return ntcipVariables.getFirst( ntcipCmd.maxPhases.getValue(core, this) ).toInt();
	}
	
	// 1206.4.2.1.1.2.1
	public ntcipPhaseEntries get_phaseEntries() throws Exception
	{
		ntcipPhaseConformanceGroup ntcipCmd = ntcipPhaseConformanceGroup.get_ntcipPhaseConformanceGroup();
		return ntcipPhaseEntries.convertTophaseEntries( ntcipCmd.phaseEntry.getValue(core, this) );
	}
	
	public void set_phaseEntries( ntcipPhaseEntries objs ) throws Exception
	{
		ntcipPhaseConformanceGroup ntcipCmd = ntcipPhaseConformanceGroup.get_ntcipPhaseConformanceGroup();
		ntcipCmd.phaseEntry.setValue(core, this, ntcipPhaseEntries.convertToVariables(objs));
	}
		
	// 1206.4.2.1.1.3.0
	public int get_maxPhaseGroups() throws Exception
	{
		ntcipPhaseConformanceGroup ntcipCmd = ntcipPhaseConformanceGroup.get_ntcipPhaseConformanceGroup();
		return ntcipVariables.getFirst( ntcipCmd.maxPhaseGroups.getValue(core, this) ).toInt();
	}
	
	// 1206.4.2.1.1.4.1
	public ntcipPhaseStatusGroupEntries get_phaseStatusGroupEntries() throws Exception
	{
		ntcipPhaseConformanceGroup ntcipCmd = ntcipPhaseConformanceGroup.get_ntcipPhaseConformanceGroup();
		return ntcipPhaseStatusGroupEntries.convertTophaseEntries( ntcipCmd.phaseStatusGroupEntry.getValue(core, this) );
	}
	
	// 1206.4.2.11.5.1
	public ntcipPhaseControlGroupEntries get_phaseControlGroupEntries() throws Exception
	{
		ntcipPhaseConformanceGroup ntcipCmd = ntcipPhaseConformanceGroup.get_ntcipPhaseConformanceGroup();
		return ntcipPhaseControlGroupEntries.convertToControlGroupEnties( ntcipCmd.phaseControlGroupEntry.getValue(core, this) );
	}
	
	public void set_phaseControlGroupEntries ( ntcipPhaseControlGroupEntries objs ) throws Exception
	{
		ntcipPhaseConformanceGroup ntcipCmd = ntcipPhaseConformanceGroup.get_ntcipPhaseConformanceGroup();
		ntcipCmd.phaseControlGroupEntry.setValue(core, this, ntcipPhaseControlGroupEntries.convertToVariables(objs));
	}

	// 1206.4.2.1.2.1.0
	public int get_maxVehicleDetectors () throws Exception
	{
		ntcipDetectorConformanceGroup ntcipCmd = ntcipDetectorConformanceGroup.get_ntcipDetectorConformanceGroup();
		return ntcipVariables.getFirst( ntcipCmd.maxVehicleDetectors.getValue(core, this) ).toInt();
	}
	
	// 1206.4.2.1.2.2.1
	public ntcipVehicleDetectorEntries get_vehicleDetectorEntry() throws Exception
	{
		ntcipDetectorConformanceGroup ntcipCmd = ntcipDetectorConformanceGroup.get_ntcipDetectorConformanceGroup();
		return ntcipVehicleDetectorEntries.convertTovehicleDetectorEntries(ntcipCmd.vehicleDetectorEntry.getValue(core, this) );
	}
	
	public void set_vehicleDetectorEntries( ntcipVehicleDetectorEntries objs ) throws Exception
	{
		ntcipDetectorConformanceGroup ntcipCmd = ntcipDetectorConformanceGroup.get_ntcipDetectorConformanceGroup();
		ntcipCmd.vehicleDetectorEntry.setValue(core, this, ntcipVehicleDetectorEntries.convertToVariables(objs));
	}
	
	// 1206.4.2.1.2.3.0
	public int get_maxVehicleDetectorsStatusGroups () throws Exception
	{
		ntcipDetectorConformanceGroup ntcipCmd = ntcipDetectorConformanceGroup.get_ntcipDetectorConformanceGroup();
		return ntcipVariables.getFirst( ntcipCmd.maxVehicleDetectorsStatusGroups.getValue(core, this) ).toInt();
	}
	
	// 1206.4.2.1.2.4.1
	public ntcipVehicleDetectorStatusGroupEntries get_vehicleDetectorStatusGroupEntry() throws Exception
	{
		ntcipDetectorConformanceGroup ntcipCmd = ntcipDetectorConformanceGroup.get_ntcipDetectorConformanceGroup();
		return ntcipVehicleDetectorStatusGroupEntries.convertTovehicleDetectorStatusGroupEntries(ntcipCmd.vehicleDetectorEntry.getValue(core, this) );
	}
	
	// 1206.4.2.1.2.6.0
	public int get_maxPedesrianDetectors() throws Exception
	{
		ntcipDetectorConformanceGroup ntcipCmd = ntcipDetectorConformanceGroup.get_ntcipDetectorConformanceGroup();
		return ntcipVariables.getFirst( ntcipCmd.maxPedesrianDetectors.getValue(core, this) ).toInt();
	}
	
	// 1206.4.2.1.2.7.1
	public ntcipPedestrianDetectorEntries get_pedestrianDetectorEntries() throws Exception
	{
		ntcipDetectorConformanceGroup ntcipCmd = ntcipDetectorConformanceGroup.get_ntcipDetectorConformanceGroup();
		return ntcipPedestrianDetectorEntries.convertTopedestrianDetectorEntries(ntcipCmd.vehicleDetectorEntry.getValue(core, this) );
	}
	
	public void set_pedestrianDetectorEntries( ntcipPedestrianDetectorEntries objs ) throws Exception
	{
		ntcipDetectorConformanceGroup ntcipCmd = ntcipDetectorConformanceGroup.get_ntcipDetectorConformanceGroup();
		ntcipCmd.pedestrianDetectorEntry.setValue(core, this, ntcipPedestrianDetectorEntries.convertToVariables(objs));
	}

	// 1206.4.2.6.1.1.0
	public int get_globalSetIDParmeter() throws Exception
	{
		ntcipConfigurationConformanceGroup ntcipCmd = ntcipConfigurationConformanceGroup.get_ntcipConfigurationConformanceGroup();
		return ntcipVariables.getFirst( ntcipCmd.globalSetIDParmeter.getValue( core, this ) ).toInt( );
	}
	
	// 1206.4.2.6.1.2.0
	public int get_globalMaxModules() throws Exception
	{
		ntcipConfigurationConformanceGroup ntcipCmd = ntcipConfigurationConformanceGroup.get_ntcipConfigurationConformanceGroup();
		return ntcipVariables.getFirst( ntcipCmd.globalMaxModules.getValue( core, this ) ).toInt( );
	}
	
	// 1206.4.2.6.1.3.1
	public ntcipModuleTableEntries get_moduleTableEntries() throws Exception
	{
		ntcipConfigurationConformanceGroup ntcipCmd = ntcipConfigurationConformanceGroup.get_ntcipConfigurationConformanceGroup();
		return ntcipModuleTableEntries.convertTophaseEntries( ntcipCmd.moduleTableEntry.getValue(core, this) );
	}
	
	// 1206.4.2.6.1.4.0
	public String get_controllerBaseStandards() throws Exception
	{
		ntcipConfigurationConformanceGroup ntcipCmd = ntcipConfigurationConformanceGroup.get_ntcipConfigurationConformanceGroup();
		return ntcipCmd.controllerBaseStandards.getValue(core, this).toString( );
	}
	
	// 1206.4.2.6.2.1.0
	public dbCreateTransaction get_dbCreateTransaction() throws Exception
	{
		ntcipDatabaseManagementConformanceGroup ntcipCmd = ntcipDatabaseManagementConformanceGroup.get_ntcipDatabaseManagementConformanceGroup();
		return dbCreateTransaction.IndexOf( ntcipVariables.getFirst( ntcipCmd.dbCreateTransaction.getValue( core, this ) ).toInt( ) );
	}
	
	public void set_dbCreateTransaction( dbCreateTransaction values ) throws Exception
	{
		ntcipDatabaseManagementConformanceGroup ntcipCmd = ntcipDatabaseManagementConformanceGroup.get_ntcipDatabaseManagementConformanceGroup();
		ntcipCmd.dbCreateTransaction.setIntegerValue( core, this, values.getIndex());
	}
	
	public enum dbCreateTransaction
	{
		normal(1), transaction(2), verify(3), done(6);
		
		private int idx;
		private dbCreateTransaction( int Index )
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
		
		public static  dbCreateTransaction IndexOf( int Index )
		{
			switch ( Index )
			{
				case 2 : return dbCreateTransaction.transaction;
				case 3 : return dbCreateTransaction.verify;
				case 6 : return dbCreateTransaction.done;
				default : return dbCreateTransaction.normal; 
				
			}
		}

	}
	
	// 1206.4.2.6.2.6.0
	public dbVerifyStatus get_dbVerifyStatus () throws Exception
	{
		ntcipDatabaseManagementConformanceGroup ntcipCmd = ntcipDatabaseManagementConformanceGroup.get_ntcipDatabaseManagementConformanceGroup();
		return dbVerifyStatus.IndexOf( ntcipVariables.getFirst( ntcipCmd.dbVerifyStatus.getValue( core, this ) ).toInt( ) );
	}
	public enum dbVerifyStatus
	{
		notDone(1), doneWithError(2), doneWithNoError(3);
		
		private int idx;
		private dbVerifyStatus( int Index )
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
		
		public static  dbVerifyStatus IndexOf( int Index )
		{
			switch ( Index )
			{
				case 2 : return dbVerifyStatus.doneWithError;
				case 3 : return dbVerifyStatus.doneWithNoError;
				default : return dbVerifyStatus.notDone;
			}
		}

	}
	
	// 1206.4.2.6.2.7.0
	public String get_dbVerifyError() throws Exception
	{
		ntcipDatabaseManagementConformanceGroup ntcipCmd = ntcipDatabaseManagementConformanceGroup.get_ntcipDatabaseManagementConformanceGroup();
		return ntcipVariables.getFirst( ntcipCmd.dbVerifyError.getValue( core, this ) ).toString( );
	}
	
	// 1.3.6.1.2.1.11.1 
	public int get_snmpInPkts() throws Exception
	{
		ntcipSNMPGroup cc = ntcipSNMPGroup.get_ntcipSNMPGroup();
		return ntcipVariables.getFirst( cc.snmpInPkts.getValue( core, this ) ).toInt( );
	}

	// 1.3.6.1.2.1.11.2 
	public int get_snmpOutPkts() throws Exception
	{
		ntcipSNMPGroup cc = ntcipSNMPGroup.get_ntcipSNMPGroup();
		return ntcipVariables.getFirst( cc.snmpOutPkts.getValue( core, this ) ).toInt( );
	}

	// 1.3.6.1.2.1.11.3 
	public int get_snmpInBadVersions() throws Exception
	{
		ntcipSNMPGroup cc = ntcipSNMPGroup.get_ntcipSNMPGroup();
		return ntcipVariables.getFirst( cc.snmpInBadVersions.getValue( core, this ) ).toInt( );
	}

	// 1.3.6.1.2.1.11.4 
	public int get_snmpInBadCommunityNames() throws Exception
	{
		ntcipSNMPGroup cc = ntcipSNMPGroup.get_ntcipSNMPGroup();
		return ntcipVariables.getFirst( cc.snmpInBadCommunityNames.getValue( core, this ) ).toInt( );
	}

	// 1.3.6.1.2.1.11.5 
	public int get_snmpInBadCommunityUses() throws Exception
	{
		ntcipSNMPGroup cc = ntcipSNMPGroup.get_ntcipSNMPGroup();
		return ntcipVariables.getFirst( cc.snmpInBadCommunityUses.getValue( core, this ) ).toInt( );
	}

	// 1.3.6.1.2.1.11.6 
	public int get_snmpInASNParseErrs() throws Exception
	{
		ntcipSNMPGroup cc = ntcipSNMPGroup.get_ntcipSNMPGroup();
		return ntcipVariables.getFirst( cc.snmpInASNParseErrs.getValue( core, this ) ).toInt( );
	}

	// 1.3.6.1.2.1.11.8 
	public int get_snmpInTooBigs() throws Exception
	{
		ntcipSNMPGroup cc = ntcipSNMPGroup.get_ntcipSNMPGroup();
		return ntcipVariables.getFirst( cc.snmpInTooBigs.getValue( core, this ) ).toInt( );
	}

	// 1.3.6.1.2.1.11.9 
	public int get_snmpInNoSuchNames() throws Exception
	{
		ntcipSNMPGroup cc = ntcipSNMPGroup.get_ntcipSNMPGroup();
		return ntcipVariables.getFirst( cc.snmpInNoSuchNames.getValue( core, this ) ).toInt( );
	}

	// 1.3.6.1.2.1.11.10 
	public int get_snmpInBadValues() throws Exception
	{
		ntcipSNMPGroup cc = ntcipSNMPGroup.get_ntcipSNMPGroup();
		return ntcipVariables.getFirst( cc.snmpInBadValues.getValue( core, this ) ).toInt( );
	}

	// 1.3.6.1.2.1.11.11 
	public int get_snmpInReadOnlys() throws Exception
	{
		ntcipSNMPGroup cc = ntcipSNMPGroup.get_ntcipSNMPGroup();
		return ntcipVariables.getFirst( cc.snmpInReadOnlys.getValue( core, this ) ).toInt( );
	}

	// 1.3.6.1.2.1.11.12 
	public int get_snmpInGenErrs() throws Exception
	{
		ntcipSNMPGroup cc = ntcipSNMPGroup.get_ntcipSNMPGroup();
		return ntcipVariables.getFirst( cc.snmpInGenErrs.getValue( core, this ) ).toInt( );
	}

	// 1.3.6.1.2.1.11.13 
	public int get_snmpInTotalReqVars() throws Exception
	{
		ntcipSNMPGroup cc = ntcipSNMPGroup.get_ntcipSNMPGroup();
		return ntcipVariables.getFirst( cc.snmpInTotalReqVars.getValue( core, this ) ).toInt( );
	}

	// 1.3.6.1.2.1.11.14 
	public int get_snmpInTotalSetVars() throws Exception
	{
		ntcipSNMPGroup cc = ntcipSNMPGroup.get_ntcipSNMPGroup();
		return ntcipVariables.getFirst( cc.snmpInTotalSetVars.getValue( core, this ) ).toInt( );
	}

	// 1.3.6.1.2.1.11.15 
	public int get_snmpInGetRequests() throws Exception
	{
		ntcipSNMPGroup cc = ntcipSNMPGroup.get_ntcipSNMPGroup();
		return ntcipVariables.getFirst( cc.snmpInGetRequests.getValue( core, this ) ).toInt( );
	}

	// 1.3.6.1.2.1.11.16 
	public int get_snmpInGetNexts() throws Exception
	{
		ntcipSNMPGroup cc = ntcipSNMPGroup.get_ntcipSNMPGroup();
		return ntcipVariables.getFirst( cc.snmpInGetNexts.getValue( core, this ) ).toInt( );
	}

	// 1.3.6.1.2.1.11.17 
	public int get_snmpInSetRequests() throws Exception
	{
		ntcipSNMPGroup cc = ntcipSNMPGroup.get_ntcipSNMPGroup();
		return ntcipVariables.getFirst( cc.snmpInSetRequests.getValue( core, this ) ).toInt( );
	}

	// 1.3.6.1.2.1.11.18 
	public int get_snmpInGetResponses() throws Exception
	{
		ntcipSNMPGroup cc = ntcipSNMPGroup.get_ntcipSNMPGroup();
		return ntcipVariables.getFirst( cc.snmpInGetResponses.getValue( core, this ) ).toInt( );
	}

	// 1.3.6.1.2.1.11.19 
	public int get_snmpInTraps() throws Exception
	{
		ntcipSNMPGroup cc = ntcipSNMPGroup.get_ntcipSNMPGroup();
		return ntcipVariables.getFirst( cc.snmpInTraps.getValue( core, this ) ).toInt( );
	}

	// 1.3.6.1.2.1.11.20 
	public int get_snmpOutTooBigs() throws Exception
	{
		ntcipSNMPGroup cc = ntcipSNMPGroup.get_ntcipSNMPGroup();
		return ntcipVariables.getFirst( cc.snmpOutTooBigs.getValue( core, this ) ).toInt( );
	}

	// 1.3.6.1.2.1.11.21 
	public int get_snmpOutNoSuchNames() throws Exception
	{
		ntcipSNMPGroup cc = ntcipSNMPGroup.get_ntcipSNMPGroup();
		return ntcipVariables.getFirst( cc.snmpOutNoSuchNames.getValue( core, this ) ).toInt( );
	}

	// 1.3.6.1.2.1.11.22 
	public int get_snmpOutBadValues() throws Exception
	{
		ntcipSNMPGroup cc = ntcipSNMPGroup.get_ntcipSNMPGroup();
		return ntcipVariables.getFirst( cc.snmpOutBadValues.getValue( core, this ) ).toInt( );
	}

	// 1.3.6.1.2.1.11.24 
	public int get_snmpOutGenErrs() throws Exception
	{
		ntcipSNMPGroup cc = ntcipSNMPGroup.get_ntcipSNMPGroup();
		return ntcipVariables.getFirst( cc.snmpOutGenErrs.getValue( core, this ) ).toInt( );
	}

	// 1.3.6.1.2.1.11.25 
	public int get_snmpOutGetRequests() throws Exception
	{
		ntcipSNMPGroup cc = ntcipSNMPGroup.get_ntcipSNMPGroup();
		return ntcipVariables.getFirst( cc.snmpOutGetRequests.getValue( core, this ) ).toInt( );
	}

	// 1.3.6.1.2.1.11.26 
	public int get_snmpOutGetNexts() throws Exception
	{
		ntcipSNMPGroup ntcipCmd = ntcipSNMPGroup.get_ntcipSNMPGroup();
		return ntcipVariables.getFirst( ntcipCmd.snmpOutGetNexts.getValue( core, this ) ).toInt( );
	}

	// 1.3.6.1.2.1.11.27 
	public int get_snmpOutSetRequests() throws Exception
	{
		ntcipSNMPGroup ntcipCmd = ntcipSNMPGroup.get_ntcipSNMPGroup();
		return ntcipVariables.getFirst( ntcipCmd.snmpOutSetRequests.getValue( core, this ) ).toInt( );
	}

	// 1.3.6.1.2.1.11.28 
	public int get_snmpOutGetResponses() throws Exception
	{
		ntcipSNMPGroup ntcipCmd = ntcipSNMPGroup.get_ntcipSNMPGroup();
		return ntcipVariables.getFirst( ntcipCmd.snmpOutGetResponses.getValue( core, this ) ).toInt( );
	}

	// 1.3.6.1.2.1.11.29 
	public int get_snmpOutTraps() throws Exception
	{
		ntcipSNMPGroup ntcipCmd = ntcipSNMPGroup.get_ntcipSNMPGroup();
		return ntcipVariables.getFirst( ntcipCmd.snmpOutTraps.getValue( core, this ) ).toInt( );
	}

	// 1.3.6.1.2.1.11.30 
	public int get_snmpEnableAuthenTraps() throws Exception
	{
		ntcipSNMPGroup ntcipCmd = ntcipSNMPGroup.get_ntcipSNMPGroup();
		return ntcipVariables.getFirst( ntcipCmd.snmpEnableAuthenTraps.getValue( core, this ) ).toInt( );
	}
	
	public void set_snmpEnableAuthenTraps( int value ) throws Exception
	{
		ntcipSNMPGroup ntcipCmd = ntcipSNMPGroup.get_ntcipSNMPGroup();
		ntcipCmd.snmpEnableAuthenTraps.setIntegerValue( core, this, value );
	}

	
	
	
	
	
	
	
	
	
	
	
	public ntcipCommunityNameTableEntries get_communityNameTableEnties() throws Exception 
	{
		ntcipPhaseConformanceGroup gg = ntcipPhaseConformanceGroup.get_ntcipPhaseConformanceGroup();
		return ntcipCommunityNameTableEntries.get_communityNameTableEnties( gg.communityNameTableEntry.getValue(core, this) );
	}
	
	public void set_communityNameTableEnties( ntcipCommunityNameTableEntries objs ) throws Exception
	{
		ntcipPhaseConformanceGroup ntcipCmd = ntcipPhaseConformanceGroup.get_ntcipPhaseConformanceGroup();
		ntcipCmd.communityNameTableEntry.setValue(core, this, ntcipCommunityNameTableEntries.convertToVariables(objs) );
	}
	
}
