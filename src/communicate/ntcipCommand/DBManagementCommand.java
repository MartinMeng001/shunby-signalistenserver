package communicate.ntcipCommand;

import java.util.Vector;

import org.snmp4j.PDU;
import org.snmp4j.event.ResponseEvent;
import org.snmp4j.smi.Integer32;
import org.snmp4j.smi.OID;
import org.snmp4j.smi.OctetString;
import org.snmp4j.smi.VariableBinding;


public class DBManagementCommand {

//	public final ntcipNodeBase	dbCreateTransaction = 			new ntcipNodeBase( new OID("1.3.6.1.4.1.1206.4.2.6.2.1.0" ), objectStatus.M, objectType.C, objectSupport.Yes, objectAccess.RW, objectSyntax.Integer );
//	public final ntcipNodeBase	dbVerifyStatus = 				new ntcipNodeBase( new OID("1.3.6.1.4.1.1206.4.2.6.2.6.0" ), objectStatus.M, objectType.S, objectSupport.Yes, objectAccess.RO, objectSyntax.Integer );
//	public final ntcipNodeBase	dbVerifyError = 				new ntcipNodeBase( new OID("1.3.6.1.4.1.1206.4.2.6.2.7.0" ), objectStatus.M, objectType.S, objectSupport.Yes, objectAccess.RO, objectSyntax.Integer );

	public int dbCreateTransaction,dbVerifyStatus;
	String dbVerifyError;
	
	public OID dbCreateTransactionOID, dbVerifyStatusOID, dbVerifyErrorOID;
	
	public DBManagementCommand()
	{
		dbCreateTransactionOID = new OID("1.3.6.1.4.1.1206.4.2.6.2.1.0" );
		dbVerifyStatusOID = new OID("1.3.6.1.4.1.1206.4.2.6.2.6.0" );
		dbVerifyErrorOID = new OID("1.3.6.1.4.1.1206.4.2.6.2.7.0" );
	}
	
	public void setDbCreateTransaction(int val)
	{
		PDU pdu = new PDU();
		OID t_oid;
		try {
			pdu.add(new VariableBinding(dbCreateTransactionOID,new Integer32(val)));
			
			pdu.setType(PDU.SET);
			ResponseEvent ret = NtcipComm.core.sendPDUS(pdu, NtcipComm.controller.getIP(),NtcipComm.controller.getPort());
		} catch (Exception e)
		{
			e.printStackTrace();
		}
	}
	
	public void getDbCreateTransaction()
	{
		PDU pdu = new PDU();
		OID t_oid;
		try {
			pdu.add(new VariableBinding(dbCreateTransactionOID));
			pdu.add(new VariableBinding(dbVerifyStatusOID));
			pdu.add(new VariableBinding(dbVerifyErrorOID));
			
			pdu.setType(PDU.GET);
			ResponseEvent ret = NtcipComm.core.sendPDUS(pdu, NtcipComm.controller.getIP(),NtcipComm.controller.getPort());
			
			if ( ret != null && ret.getResponse() != null )
			{
				Vector<VariableBinding> bindings = (Vector<VariableBinding>) ret.getResponse().getVariableBindings();
				if ( bindings.size() != 3)
				{
					System.out.println("Get dbCreateTransaction error, return size error, size="+bindings.size());
					//return bindings.elementAt(0);
				}else
				{
					dbCreateTransaction = bindings.elementAt(0).getVariable().toInt();
					dbVerifyStatus = bindings.elementAt(1).getVariable().toInt();
					dbVerifyError = bindings.elementAt(1).getVariable().toString();
				}
			}
			
		} catch (Exception e)
		{
			e.printStackTrace();
		}
	}
	
	public boolean dbOperation()
	{
		setDbCreateTransaction(3); //verify
		getDbCreateTransaction();
		if (dbCreateTransaction!=6) // 6 is done
			System.out.println("Get DbcreateTransaction is no Done\n!");
		setDbCreateTransaction(1); //normal
		
		if (dbVerifyStatus==3){
			System.out.println("DB operation success!");
			return true;
		}
		else {
			System.out.println("DB operation false! error info:"+dbVerifyError);
			return false;
		}
	}
}
