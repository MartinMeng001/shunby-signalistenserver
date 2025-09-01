package communicate.ntcipCommand;

import org.snmp4j.smi.OID;

import communicate.smpCommunicate.ntcipSignal;


public class ntcipConfigurationConformanceGroup extends ntcipNodeBase {

	private static ntcipConfigurationConformanceGroup obj_ntcipConfigurationConformanceGroup = null;
	
	public static ntcipConfigurationConformanceGroup get_ntcipConfigurationConformanceGroup ()
	{
		if ( obj_ntcipConfigurationConformanceGroup != null )
		{
			return obj_ntcipConfigurationConformanceGroup;
		}
		else
		{
			return new ntcipConfigurationConformanceGroup( true );
		}
	}
	

	// 构造器
	private ntcipConfigurationConformanceGroup( OID nodeOID, objectStatus nodeStatus, objectType nodeType, objectSupport nodeSupport,
			objectAccess nodeAccess, objectSyntax nodeSyntax )  
	{
		super( new OID("1.3.6.1.4.1.1206.4.2.6.1" ), objectStatus.M, objectType.None, objectSupport.Yes, objectAccess.None, objectSyntax.None );
	}
	public ntcipConfigurationConformanceGroup( ) throws Exception
	{
		super( new OID("1.3.6.1.4.1.1206.4.2.6.1" ), objectStatus.M, objectType.None, objectSupport.Yes, objectAccess.None, objectSyntax.None );
		throw new Exception("ntcipConfigurationConformanceGroup can't be create, please use static method get_ntcipPhaseConformanceGroup get it object.");
	}
	private ntcipConfigurationConformanceGroup( boolean Index )
	{
		super( new OID("1.3.6.1.4.1.1206.4.2.6.1" ), objectStatus.M, objectType.None, objectSupport.Yes, objectAccess.None, objectSyntax.None );
	}
	
	// 内容定义
	public final ntcipNodeBase	globalSetIDParmeter = 	new ntcipNodeBase( new OID("1.3.6.1.4.1.1206.4.2.6.1.1.0" ), objectStatus.O, objectType.S, objectSupport.YesNo, objectAccess.RO, objectSyntax.Integer );
	public final ntcipNodeBase	globalMaxModules = 		new ntcipNodeBase( new OID("1.3.6.1.4.1.1206.4.2.6.1.2.0" ), objectStatus.M, objectType.S, objectSupport.YesNo, objectAccess.RO, objectSyntax.Integer );
	public final ntcip_moduleTableEntry	moduleTableEntry = 	new ntcip_moduleTableEntry( );
	public final ntcipNodeBase	controllerBaseStandards = new ntcipNodeBase( new OID("1.3.6.1.4.1.1206.4.2.6.1.4.0" ), objectStatus.O, objectType.S, objectSupport.YesNo, objectAccess.RO, objectSyntax.OctetString );

	public class ntcip_moduleTableEntry extends ntcipNodeBase {

		public final ntcipTableColumnNodeBase moduleNumber = 		new ntcipTableColumnNodeBase( new OID("1.3.6.1.4.1.1206.4.2.6.1.3.1.1" ), objectStatus.M, objectType.S, objectSupport.Yes, objectAccess.RO, objectSyntax.Integer );
		public final ntcipTableColumnNodeBase moduleDeviceNode = 	new ntcipTableColumnNodeBase( new OID("1.3.6.1.4.1.1206.4.2.6.1.3.1.2" ), objectStatus.M, objectType.S, objectSupport.Yes, objectAccess.RO, objectSyntax.Integer );
		public final ntcipTableColumnNodeBase moduleMake = 			new ntcipTableColumnNodeBase( new OID("1.3.6.1.4.1.1206.4.2.6.1.3.1.3" ), objectStatus.M, objectType.S, objectSupport.Yes, objectAccess.RO, objectSyntax.OctetString );
		public final ntcipTableColumnNodeBase moduleModel = 		new ntcipTableColumnNodeBase( new OID("1.3.6.1.4.1.1206.4.2.6.1.3.1.4" ), objectStatus.M, objectType.S, objectSupport.Yes, objectAccess.RO, objectSyntax.OctetString );
		public final ntcipTableColumnNodeBase moduleVersion = 		new ntcipTableColumnNodeBase( new OID("1.3.6.1.4.1.1206.4.2.6.1.3.1.5" ), objectStatus.M, objectType.S, objectSupport.Yes, objectAccess.RO, objectSyntax.OctetString );
		public final ntcipTableColumnNodeBase moduleType = 			new ntcipTableColumnNodeBase( new OID("1.3.6.1.4.1.1206.4.2.6.1.3.1.6" ), objectStatus.M, objectType.S, objectSupport.Yes, objectAccess.RO, objectSyntax.Integer );
		
		public ntcip_moduleTableEntry(OID nodeOID, objectStatus nodeStatus, objectType nodeType, objectSupport nodeSupport,
				objectAccess nodeAccess, objectSyntax nodeSyntax) 
		{
			super( new OID("1.3.6.1.4.1.1206.4.2.6.1.3.1" ), objectStatus.M, objectType.None, objectSupport.Yes, objectAccess.NA, objectSyntax.Sequence );
			this.objIndex = moduleNumber;
			this.objMaxCount = globalMaxModules;
			this.objPropCount = 6;
		}
		public ntcip_moduleTableEntry() 
		{
			super( new OID("1.3.6.1.4.1.1206.4.2.6.1.3.1" ), objectStatus.M, objectType.None, objectSupport.Yes, objectAccess.NA, objectSyntax.Sequence );
			this.objIndex = moduleNumber;
			this.objMaxCount = globalMaxModules;
			this.objPropCount = 6;
		}
		
		public void setValue ( ntcipCommunicateCore core, ntcipSignal signal, ntcipVariables data ) throws Exception
		{
			for ( int i = 0; i < data.size(); i++ )
			{
				if ( data.elementAt(i).getOID().toString().indexOf( moduleNumber.getOID().toString() ) >= 0 ) { moduleNumber.setValue(core, signal, data.elementAt(i).getValue(), data.elementAt(i).getOID() ); }
				else if ( data.elementAt(i).getOID().toString().indexOf( moduleDeviceNode.getOID().toString() ) >= 0 ) { moduleDeviceNode.setValue(core, signal, data.elementAt(i).getValue(), data.elementAt(i).getOID() ); }
				else if ( data.elementAt(i).getOID().toString().indexOf( moduleMake.getOID().toString() ) >= 0 ) { moduleMake.setValue(core, signal, data.elementAt(i).getValue(), data.elementAt(i).getOID() ); }
				else if ( data.elementAt(i).getOID().toString().indexOf( moduleModel.getOID().toString() ) >= 0 ) { moduleModel.setValue(core, signal, data.elementAt(i).getValue(), data.elementAt(i).getOID() ); }
				else if ( data.elementAt(i).getOID().toString().indexOf( moduleVersion.getOID().toString() ) >= 0 ) { moduleVersion.setValue(core, signal, data.elementAt(i).getValue(), data.elementAt(i).getOID() ); }
				else if ( data.elementAt(i).getOID().toString().indexOf( moduleType.getOID().toString() ) >= 0 ) { moduleType.setValue(core, signal, data.elementAt(i).getValue(), data.elementAt(i).getOID() ); }
			}
		}

	}
}
