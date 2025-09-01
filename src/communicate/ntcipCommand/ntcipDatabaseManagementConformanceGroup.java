package communicate.ntcipCommand;

import org.snmp4j.smi.OID;


public class ntcipDatabaseManagementConformanceGroup extends ntcipNodeBase {

	private static ntcipDatabaseManagementConformanceGroup obj_ntcipDatabaseManagementConformanceGroup = null;
	
	public static ntcipDatabaseManagementConformanceGroup get_ntcipDatabaseManagementConformanceGroup ()
	{
		if ( obj_ntcipDatabaseManagementConformanceGroup != null )
		{
			return obj_ntcipDatabaseManagementConformanceGroup;
		}
		else
		{
			return new ntcipDatabaseManagementConformanceGroup( true );
		}
	}
	
	private ntcipDatabaseManagementConformanceGroup( OID nodeOID, objectStatus nodeStatus, objectType nodeType, objectSupport nodeSupport,
			objectAccess nodeAccess, objectSyntax nodeSyntax )  
	{
		super( new OID("1.3.6.1.4.1.1206.4.2.6.2" ), objectStatus.M, objectType.None, objectSupport.Yes, objectAccess.None, objectSyntax.None );
	}
	public ntcipDatabaseManagementConformanceGroup( ) throws Exception
	{
		super( new OID("1.3.6.1.4.1.1206.4.2.6.2" ), objectStatus.M, objectType.None, objectSupport.Yes, objectAccess.None, objectSyntax.None );
		throw new Exception("ntcipDatabaseManagementConformanceGroup can't be create, please use static method get_ntcipPhaseConformanceGroup get it object.");
	}
	private ntcipDatabaseManagementConformanceGroup( boolean Index )
	{
		super( new OID("1.3.6.1.4.1.1206.4.2.6.2" ), objectStatus.M, objectType.None, objectSupport.Yes, objectAccess.None, objectSyntax.None );
	}
	
	public final ntcipNodeBase	dbCreateTransaction = 			new ntcipNodeBase( new OID("1.3.6.1.4.1.1206.4.2.6.2.1.0" ), objectStatus.M, objectType.C, objectSupport.Yes, objectAccess.RW, objectSyntax.Integer );
	public final ntcipNodeBase	dbVerifyStatus = 				new ntcipNodeBase( new OID("1.3.6.1.4.1.1206.4.2.6.2.6.0" ), objectStatus.M, objectType.S, objectSupport.Yes, objectAccess.RO, objectSyntax.Integer );
	public final ntcipNodeBase	dbVerifyError = 				new ntcipNodeBase( new OID("1.3.6.1.4.1.1206.4.2.6.2.7.0" ), objectStatus.M, objectType.S, objectSupport.Yes, objectAccess.RO, objectSyntax.Integer );

	
}

