package communicate.ntcipCommand;

import org.snmp4j.smi.OID;
import org.snmp4j.smi.Variable;

public class ntcipVariable {

//	public static byte[] intToByteArray(final int integer) 
//	{
//		int byteNum = ( 40 - Integer.numberOfLeadingZeros( integer < 0 ? ~ integer : integer ) ) / 8;
//		byte[] byteArray = new byte[2];
//
//		for ( int n = 0; n < byteNum; n++ )
//		{
//			byteArray[1 - n] = (byte)( integer >>> ( n * 8 ) );
//		}
//
//		return (byteArray);
//	}
//	
//	public static int byteArrayToInt( byte[] b, int offset ) 
//	{
//		int value= 0;
//		for ( int i = 0; i < 2; i++ ) 
//		{
//			int shift = ( 4 - 1 - i ) * 8;
//			value += ( b[i + offset] & 0x000000FF ) << shift;
//		}
//		return value;
//	}
	
	private OID oid;
	private Variable value;

	public OID getOID() {
		return oid;
	}
	public void setOID(OID oid) {
		this.oid = oid;
	}
	public Variable getValue() {
		return value;
	}
	public void setValue(Variable value) {
		this.value = value;
	}
	
	public ntcipVariable ( OID oid, Variable value )
	{
		this.oid = oid;
		this.value = value;
	}
	
}
