package communicate.ntcipCommand;

import org.snmp4j.smi.OID;


public class ntcipSNMPGroup extends ntcipNodeBase {

	private static ntcipSNMPGroup obj_ntcipSNMPGroup = null;
	
	public static ntcipSNMPGroup get_ntcipSNMPGroup ()
	{
		if ( obj_ntcipSNMPGroup != null )
		{
			return obj_ntcipSNMPGroup;
		}
		else
		{
			return new ntcipSNMPGroup( true );
		}
	}
	

	private ntcipSNMPGroup( OID nodeOID, objectStatus nodeStatus, objectType nodeType, objectSupport nodeSupport,
			objectAccess nodeAccess, objectSyntax nodeSyntax )  
	{
		super( new OID("1.3.6.1.2.1.11" ), objectStatus.M, objectType.None, objectSupport.Yes, objectAccess.None, objectSyntax.None );
	}
	public ntcipSNMPGroup( ) throws Exception
	{
		super( new OID("1.3.6.1.2.1.11" ), objectStatus.M, objectType.None, objectSupport.Yes, objectAccess.None, objectSyntax.None );
		throw new Exception("ntcipSNMPGroup can't be create, please use static method get_ntcipPhaseConformanceGroup get it object.");
	}
	private ntcipSNMPGroup( boolean Index )
	{
		super( new OID("1.3.6.1.2.1.11" ), objectStatus.M, objectType.None, objectSupport.Yes, objectAccess.None, objectSyntax.None );
	}
	
	public final ntcipNodeBase	snmpInPkts = 				new ntcipNodeBase( new OID("1.3.6.1.2.1.11.1.0" ), objectStatus.M, objectType.S, objectSupport.Yes, objectAccess.RO, objectSyntax.Integer );
	public final ntcipNodeBase	snmpOutPkts = 				new ntcipNodeBase( new OID("1.3.6.1.2.1.11.2.0" ), objectStatus.M, objectType.S, objectSupport.Yes, objectAccess.RO, objectSyntax.Integer );
	public final ntcipNodeBase	snmpInBadVersions = 		new ntcipNodeBase( new OID("1.3.6.1.2.1.11.3.0" ), objectStatus.M, objectType.S, objectSupport.Yes, objectAccess.RO, objectSyntax.Integer );
	public final ntcipNodeBase	snmpInBadCommunityNames = 	new ntcipNodeBase( new OID("1.3.6.1.2.1.11.4.0" ), objectStatus.M, objectType.S, objectSupport.Yes, objectAccess.RO, objectSyntax.Integer );
	public final ntcipNodeBase	snmpInBadCommunityUses = 	new ntcipNodeBase( new OID("1.3.6.1.2.1.11.5.0" ), objectStatus.M, objectType.S, objectSupport.Yes, objectAccess.RO, objectSyntax.Integer );
	public final ntcipNodeBase	snmpInASNParseErrs = 		new ntcipNodeBase( new OID("1.3.6.1.2.1.11.6.0" ), objectStatus.M, objectType.S, objectSupport.Yes, objectAccess.RO, objectSyntax.Integer );
	public final ntcipNodeBase	snmpInTooBigs = 			new ntcipNodeBase( new OID("1.3.6.1.2.1.11.8.0" ), objectStatus.M, objectType.S, objectSupport.Yes, objectAccess.RO, objectSyntax.Integer );
	public final ntcipNodeBase	snmpInNoSuchNames = 		new ntcipNodeBase( new OID("1.3.6.1.2.1.11.9.0" ), objectStatus.M, objectType.S, objectSupport.Yes, objectAccess.RO, objectSyntax.Integer );
	public final ntcipNodeBase	snmpInBadValues = 			new ntcipNodeBase( new OID("1.3.6.1.2.1.11.10.0" ), objectStatus.M, objectType.S, objectSupport.Yes, objectAccess.RO, objectSyntax.Integer );
	public final ntcipNodeBase	snmpInReadOnlys = 			new ntcipNodeBase( new OID("1.3.6.1.2.1.11.11.0" ), objectStatus.M, objectType.S, objectSupport.Yes, objectAccess.RO, objectSyntax.Integer );
	public final ntcipNodeBase	snmpInGenErrs = 			new ntcipNodeBase( new OID("1.3.6.1.2.1.11.12.0" ), objectStatus.M, objectType.S, objectSupport.Yes, objectAccess.RO, objectSyntax.Integer );
	public final ntcipNodeBase	snmpInTotalReqVars = 		new ntcipNodeBase( new OID("1.3.6.1.2.1.11.13.0" ), objectStatus.O, objectType.S, objectSupport.YesNo, objectAccess.RO, objectSyntax.Integer );
	public final ntcipNodeBase	snmpInTotalSetVars = 		new ntcipNodeBase( new OID("1.3.6.1.2.1.11.14.0" ), objectStatus.O, objectType.S, objectSupport.YesNo, objectAccess.RO, objectSyntax.Integer );
	public final ntcipNodeBase	snmpInGetRequests = 		new ntcipNodeBase( new OID("1.3.6.1.2.1.11.15.0" ), objectStatus.M, objectType.S, objectSupport.Yes, objectAccess.RO, objectSyntax.Integer );
	public final ntcipNodeBase	snmpInGetNexts = 			new ntcipNodeBase( new OID("1.3.6.1.2.1.11.16.0" ), objectStatus.M, objectType.S, objectSupport.Yes, objectAccess.RO, objectSyntax.Integer );
	public final ntcipNodeBase	snmpInSetRequests = 		new ntcipNodeBase( new OID("1.3.6.1.2.1.11.17.0" ), objectStatus.M, objectType.S, objectSupport.Yes, objectAccess.RO, objectSyntax.Integer );
	public final ntcipNodeBase	snmpInGetResponses = 		new ntcipNodeBase( new OID("1.3.6.1.2.1.11.18.0" ), objectStatus.M, objectType.S, objectSupport.Yes, objectAccess.RO, objectSyntax.Integer );
	public final ntcipNodeBase	snmpInTraps = 				new ntcipNodeBase( new OID("1.3.6.1.2.1.11.19.0" ), objectStatus.M, objectType.S, objectSupport.Yes, objectAccess.RO, objectSyntax.Integer );
	public final ntcipNodeBase	snmpOutTooBigs = 			new ntcipNodeBase( new OID("1.3.6.1.2.1.11.20.0" ), objectStatus.M, objectType.S, objectSupport.Yes, objectAccess.RO, objectSyntax.Integer );
	public final ntcipNodeBase	snmpOutNoSuchNames = 		new ntcipNodeBase( new OID("1.3.6.1.2.1.11.21.0" ), objectStatus.M, objectType.S, objectSupport.Yes, objectAccess.RO, objectSyntax.Integer );
	public final ntcipNodeBase	snmpOutBadValues = 			new ntcipNodeBase( new OID("1.3.6.1.2.1.11.22.0" ), objectStatus.M, objectType.S, objectSupport.Yes, objectAccess.RO, objectSyntax.Integer );
	public final ntcipNodeBase	snmpOutGenErrs = 			new ntcipNodeBase( new OID("1.3.6.1.2.1.11.24.0" ), objectStatus.M, objectType.S, objectSupport.Yes, objectAccess.RO, objectSyntax.Integer );
	public final ntcipNodeBase	snmpOutGetRequests = 		new ntcipNodeBase( new OID("1.3.6.1.2.1.11.25.0" ), objectStatus.M, objectType.S, objectSupport.Yes, objectAccess.RO, objectSyntax.Integer );
	public final ntcipNodeBase	snmpOutGetNexts = 			new ntcipNodeBase( new OID("1.3.6.1.2.1.11.26.0" ), objectStatus.M, objectType.S, objectSupport.Yes, objectAccess.RO, objectSyntax.Integer );
	public final ntcipNodeBase	snmpOutSetRequests = 		new ntcipNodeBase( new OID("1.3.6.1.2.1.11.27.0" ), objectStatus.M, objectType.S, objectSupport.Yes, objectAccess.RO, objectSyntax.Integer );
	public final ntcipNodeBase	snmpOutGetResponses = 		new ntcipNodeBase( new OID("1.3.6.1.2.1.11.28.0" ), objectStatus.M, objectType.S, objectSupport.Yes, objectAccess.RO, objectSyntax.Integer );
	public final ntcipNodeBase	snmpOutTraps = 				new ntcipNodeBase( new OID("1.3.6.1.2.1.11.29.0" ), objectStatus.O, objectType.S, objectSupport.YesNo, objectAccess.RO, objectSyntax.Integer );
	public final ntcipNodeBase	snmpEnableAuthenTraps = 	new ntcipNodeBase( new OID("1.3.6.1.2.1.11.30.0" ), objectStatus.O, objectType.P, objectSupport.YesNo, objectAccess.RW, objectSyntax.Integer );

	
}

