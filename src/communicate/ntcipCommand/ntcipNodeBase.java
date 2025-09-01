
// NodeBase ���ʾһ�� NTCIP �������ϵĽڵ㣬����Ψһ OID ��ʶ
// ���װ�� NTCIP ����ݻ�ȡ�������������� UDP ͨ�ź� SNMP �����
// �ṩ�� getValue �������������豸��ȡ Variable ��ݣ���Ҫ�ṩ CommunicateCore ��������ͨ�ź� Signal �����ȡ�豸��ַ��
//     �����ʽ���ƣ�  deviceValue dv = NodeBaseClass.getValue ( CommunicateCoreObject, SignalObject )
// Ҳ���� ʹ�á�ָ���� NTCIP �������  �� ��ָ����ͨ�Ŷ��� �� ��ָ�����豸�����ϻ�ȡ�����ֵ 
// Type��Status��Support ������ʱ���ã���������¼ NTCIP �?�ϱ�����״̬������Ҫ�ɽ��в�ѯ

package communicate.ntcipCommand;

import java.util.Vector;

import org.snmp4j.smi.OID;
import org.snmp4j.smi.OctetString;
import org.snmp4j.smi.Variable;
import org.snmp4j.smi.VariableBinding;
import org.snmp4j.smi.UnsignedInteger32;
import org.snmp4j.smi.Integer32;

import communicate.smpCommunicate.ntcipSignal;
import communicate.smpCommunicate.ntcipSignal.dbCreateTransaction;


public class ntcipNodeBase {
	
	public enum objectStatus { 
		N ( "None" ), M ( "Mandatory" ), O ( "Optional" ), C ( "Conditional" ), X ( "ExcludedOrProhibited" );
		private String name;
		private objectStatus ( String Name ) { name = Name; }
		public String getName() { return name; }
		public void setName( String value ) { name = value; }
	}
	public enum objectType { None, C, P, P2, S; }
	public enum objectSupport { None, Yes, YesNo }
	public enum objectAccess { RW, RO, NA, None }
	public enum objectSyntax { Integer, OctetString, Sequence, None }
	
	
	protected OID objOID;
	protected objectType objType;
	protected objectStatus objStatus;
	protected objectSupport objSupport;
	protected objectAccess objAccess;
	protected objectSyntax objSyntax;
	protected ntcipNodeBase objIndex = null;
	protected ntcipNodeBase objMaxCount = null;
	protected int objPropCount = 0;
	
	public OID getOID() { return objOID; }
	public objectType getType() { return objType; }
	public objectStatus getStatus() { return objStatus; }
	public objectSupport getSupport() { return objSupport; }
	public objectAccess getAccess() { return objAccess; }
	public objectSyntax getSyntax() { return objSyntax; }
	public ntcipNodeBase getIndex() { return objIndex; }
	public ntcipNodeBase getMaxCount() { return objMaxCount; }

	// ������
	public ntcipNodeBase( OID nodeOID, objectStatus nodeStatus, objectType nodeType, objectSupport nodeSupport,
			objectAccess nodeAccess, objectSyntax nodeSyntax ) 
	{
		objOID = nodeOID;
		objType = nodeType;
		objStatus = nodeStatus;
		objSupport = nodeSupport;
		objAccess = nodeAccess;
		objSyntax = nodeSyntax;
	}
	
	// �ڲ�������������� ***************************************************************************
	
	// ��ȡ�豸���
	protected ntcipVariables getValue( ntcipCommunicateCore core, ntcipSignal signal, OID oid ) throws Exception
	{
		ntcipVariables ret = new ntcipVariables();
		
		if ( this.objSyntax == objectSyntax.Sequence )
		{
			// �����
			if ( this.objMaxCount != null )
			{
				// ��ȷ������¼��Ķ��󣬿���������ȡ
				int rowCount = 0;	// ��¼�������
				String tOID = "";	// ȷ����¼��� OID ��ʶ
				int maxCount = ntcipVariables.getFirst( objMaxCount.getValue(core, signal) ).toInt( ); // ȡ��������¼��
				Vector<VariableBinding> tmp = null;	// ��ʱ��ȡ���
				
				// ��ȡ
				tmp = core.getBULKValue( oid, signal, maxCount * objPropCount );
				
				// ����
				if ( ( tmp != null ) && ( tmp.size() > 0 ) )
				{
					for ( int i = 0; i < tmp.size(); i++ )
					{
						if ( tmp.elementAt(i).getOid().toString().indexOf(oid.toString()) >= 0 )
						{
							// ȷ���� OID ���ж���¼��
							if ( tOID == "" )
							{
								rowCount++;
								String s = tmp.elementAt(i).getOid().toString();
								tOID = s.substring(0, s.lastIndexOf("."));
							}
							else
							{
								if ( tmp.elementAt(i).getOid().toString().indexOf(tOID) >= 0 ) rowCount++;
							}
							
							// ���Ӽ�¼
							ret.add( new ntcipVariable( tmp.elementAt(i).getOid(), tmp.elementAt(i).getVariable() ) );
						}
						else
						{
							break;
						}
					}
				}
				ret.setRowCount(rowCount);
			}
			else if ( this.objIndex != null )
			{
				// ������ȷ������¼��Ķ��󣬵�����������󣬿���ͨ�� GetNext ����ȡ
				int rowCount = 0;
				String tOID = "";
				VariableBinding tmp = null;
				
				// ��ȡ��һ��
				tmp = core.getNextValue(oid, signal);
				while ( (tmp != null) && (tmp.getOid().toString().indexOf( this.objOID.toString().trim() ) >= 0 ) )
				{
					if ( tOID == "" )
					{
						rowCount++;
						String s = tmp.getOid().toString();
						tOID = s.substring(0, s.lastIndexOf("."));
					}
					else
					{
						if (tmp.getOid().toString().indexOf( tOID ) >= 0 ) rowCount++;
					}
					
					ret.add( new ntcipVariable( tmp.getOid(), tmp.getVariable() ) );
					
					// 2 ��ͨ�ż��
					Thread.sleep(400);
					
					// ��ȡ��һ��
					tmp = core.getNextValue(tmp.getOid(), signal);
				}
				
				ret.setRowCount(rowCount);
			}
		}
		else
		{
			// �ֶ���
			VariableBinding tmp = core.getValue(oid, signal);
			if ( tmp != null )
			{
				ret.add( new ntcipVariable( tmp.getOid(), tmp.getVariable() ) );
			}
		}
		
		return ret;
	}

//	// �趨�豸��ݣ�һ�飩
//	protected void setValue ( ntcipCommunicateCore core, smpSignal signal, ntcipVariables data ) throws Exception
//	{
//		for ( int i = 0; i < data.size(); i++ )
//		{
//			core.setValue(data.elementAt(i).getOID(), signal, data.elementAt(i).getValue());
//		}
//	}

	// �趨�豸��ݣ�һ����
	protected void setValue ( ntcipCommunicateCore core, ntcipSignal signal, Variable data ) throws Exception
	{
		if ( this.objAccess == objectAccess.RW )
		{
			if ( this.objType != objectType.P2 )
			{
				core.setValue(this.getOID(), signal, data );
			}
			else
			{
				// Step 1
				dbCreateTransaction ret = signal.get_dbCreateTransaction();
				while ( ( ret != null ) && ( ret != dbCreateTransaction.verify ) )
				{
					ret = signal.get_dbCreateTransaction();
				}
				if ( ( ret != dbCreateTransaction.normal ) && ( ret != dbCreateTransaction.done ) )
				{
					throw new Exception("Device not ready for transaction.");
				}
				
				// Step 2
				signal.set_dbCreateTransaction( dbCreateTransaction.transaction );
				
				// Step 3
				core.setValue(this.getOID(), signal, data );
				
				// Step 4
				signal.set_dbCreateTransaction( dbCreateTransaction.verify );
				
				// Step 5
				ret = signal.get_dbCreateTransaction();
				while ( ( ret != null ) && ( ret != dbCreateTransaction.verify ) )
				{
					ret = signal.get_dbCreateTransaction();
				}
				if ( ret != dbCreateTransaction.done )
				{
					throw new Exception("Transaction error.");
				}
				
			}
		}
	}
	
	// �趨�豸��ݣ�һ����ʹ��ָ���� OID��
	protected void setValue ( ntcipCommunicateCore core, ntcipSignal signal, Variable data, OID oid ) throws Exception
	{
		if ( this.objAccess == objectAccess.RW )
		{
			if ( this.objType != objectType.P2 )
			{
				core.setValue(this.getOID(), signal, data );
			}
			else
			{
				// Step 1
				dbCreateTransaction ret = signal.get_dbCreateTransaction();
				while ( ( ret != null ) && ( ret != dbCreateTransaction.verify ) )
				{
					ret = signal.get_dbCreateTransaction();
				}
				if ( ( ret != dbCreateTransaction.normal ) && ( ret != dbCreateTransaction.done ) )
				{
					throw new Exception("Device not ready for transaction.");
				}
				
				// Step 2
				signal.set_dbCreateTransaction( dbCreateTransaction.transaction );
				
				// Step 3
				core.setValue(oid, signal, data );
				
				// Step 4
				signal.set_dbCreateTransaction( dbCreateTransaction.verify );
				
				// Step 5
				ret = signal.get_dbCreateTransaction();
				while ( ( ret != null ) && ( ret != dbCreateTransaction.verify ) )
				{
					ret = signal.get_dbCreateTransaction();
				}
				if ( ret != dbCreateTransaction.done )
				{
					throw new Exception("Transaction error.");
				}
				
			}

		}
	}

	
	
	// �����ķ��� ********************************************************************************************
	
	// ��ȡ�豸���
	public ntcipVariables getValue( ntcipCommunicateCore core, ntcipSignal signal ) throws Exception
	{
		return getValue( core, signal, this.getOID() );
	}
	
	// �趨�豸��ݣ�int�ͣ�
	public void setUnsignedIntegerValue ( ntcipCommunicateCore core, ntcipSignal signal, int data ) throws Exception
	{
		if ( this.objAccess == objectAccess.RW )
		{
			this.setValue( core , signal, new UnsignedInteger32( data ) );
		}
	}
	public void setIntegerValue ( ntcipCommunicateCore core, ntcipSignal signal, int data ) throws Exception
	{
		if ( this.objAccess == objectAccess.RW )
		{
			this.setValue( core, signal, new Integer32( data ) );
		}
	}
	
	// �趨�豸��ݣ�String�ͣ�
	public void setValue ( ntcipCommunicateCore core, ntcipSignal signal, String data ) throws Exception
	{
		if ( this.objAccess == objectAccess.RW )
		{
			this.setValue( core, signal, new OctetString( data ) );
		}
	}
	
}






















