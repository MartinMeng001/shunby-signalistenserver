package communicate.ntcipCommand;

import java.util.Vector;


import org.snmp4j.smi.OID;
import org.snmp4j.smi.UnsignedInteger32;
import org.snmp4j.smi.Variable;

public class ntcipPhaseControlGroupEntries extends Vector<ntcipPhaseControlGroupEntry> {

	private static final long serialVersionUID = 1L;
	
	// 根据指定的索引从列表里获取设备对象
	public ntcipPhaseControlGroupEntry get( int ControlGroupNumber )
	{
		for ( int i = 0; i < this.size(); i++ )
		{
			ntcipPhaseControlGroupEntry item = super.get(i); 
			if ( item.phaseControlGroupNumber == ControlGroupNumber )
			{
				return super.get(i);
			}
		}
		
		return null;
	}
	
	public static ntcipPhaseControlGroupEntries convertToControlGroupEnties( ntcipVariables data ) throws Exception 
	{
		ntcipPhaseControlGroupEntries ret = new ntcipPhaseControlGroupEntries();
		ntcipVariables tmp = data;
		ntcipPhaseConformanceGroup gg = ntcipPhaseConformanceGroup.get_ntcipPhaseConformanceGroup();
		
		for ( int i = 0; i < tmp.getRowCount(); i++ )
		{
			ret.add(new ntcipPhaseControlGroupEntry());
		}
		for ( int i = 0; i < tmp.size(); i++ )
		{
			String ttlOID = tmp.elementAt(i).getOID().toString();
			String tOID = ttlOID.substring(0, ttlOID.lastIndexOf("."));
			Integer tIdx = Integer.parseInt( ttlOID.substring(ttlOID.lastIndexOf(".") + 1) ) - 1;
			Variable tVar = tmp.elementAt(i).getValue();

			if ( tOID.equals(gg.phaseControlGroupEntry.phaseControlGroupNumber.getOID().toString() ) ) { ret.elementAt(tIdx).phaseControlGroupNumber = tVar.toInt(); }
			else if ( tOID.equals( gg.phaseControlGroupEntry.phaseControlGroupPhaseOmit.getOID().toString() ) )  { ret.elementAt(tIdx).phaseControlGroupPhaseOmit = tVar.toInt(); }
			else if ( tOID.equals( gg.phaseControlGroupEntry.phaseControlGroupPedOmit.getOID().toString() ) )  { ret.elementAt(tIdx).phaseControlGroupPedOmit = tVar.toInt(); }
			else if ( tOID.equals( gg.phaseControlGroupEntry.phaseControlGroupHold.getOID().toString() ) )  { ret.elementAt(tIdx).phaseControlGroupHold = tVar.toInt(); }
			else if ( tOID.equals( gg.phaseControlGroupEntry.phaseControlGroupForceOff.getOID().toString() ) )  { ret.elementAt(tIdx).phaseControlGroupForceOff = tVar.toInt(); }
			else if ( tOID.equals( gg.phaseControlGroupEntry.phaseControlGroupVehCall.getOID().toString() ) )  { ret.elementAt(tIdx).phaseControlGroupVehCall = tVar.toInt(); }
			else if ( tOID.equals( gg.phaseControlGroupEntry.phaseControlGroupPedCall.getOID().toString() ) )  { ret.elementAt(tIdx).phaseControlGroupPedCall = tVar.toInt(); }
		}
		
		return ret;
	}

	public static ntcipVariables convertToVariables ( ntcipPhaseControlGroupEntries objs )
	{
		ntcipVariables ret = new ntcipVariables();
		ntcipPhaseConformanceGroup gg = ntcipPhaseConformanceGroup.get_ntcipPhaseConformanceGroup();

		if ( objs.size() > 0 )
		{
			// 按照属性排序进行数据组织
			// phaseControlGroupNumber
			for ( int i = 0; i < objs.size(); i++ )
			{
				ret.add( new ntcipVariable (
						new OID ( gg.phaseControlGroupEntry.phaseControlGroupNumber.getOID().toString() + "." + ((Integer)objs.elementAt(i).phaseControlGroupNumber).toString()),
						new UnsignedInteger32 (  objs.elementAt(i).phaseControlGroupNumber ))
				);
			}
			// phaseControlGroupPhaseOmit
			for ( int i = 0; i < objs.size(); i++ )
			{
				ret.add( new ntcipVariable (
						new OID ( gg.phaseControlGroupEntry.phaseControlGroupPhaseOmit.getOID().toString() + "." + ((Integer)objs.elementAt(i).phaseControlGroupNumber).toString()),
						new UnsignedInteger32 (  objs.elementAt(i).phaseControlGroupPhaseOmit ))
				);
			}
			// phaseControlGroupPedOmit
			for ( int i = 0; i < objs.size(); i++ )
			{
				ret.add( new ntcipVariable (
						new OID ( gg.phaseControlGroupEntry.phaseControlGroupPedOmit.getOID().toString() + "." + ((Integer)objs.elementAt(i).phaseControlGroupNumber).toString()),
						new UnsignedInteger32 (  objs.elementAt(i).phaseControlGroupPedOmit ))
				);
			}
			// phaseControlGroupHold
			for ( int i = 0; i < objs.size(); i++ )
			{
				ret.add( new ntcipVariable (
						new OID ( gg.phaseControlGroupEntry.phaseControlGroupHold.getOID().toString() + "." + ((Integer)objs.elementAt(i).phaseControlGroupNumber).toString()),
						new UnsignedInteger32 (  objs.elementAt(i).phaseControlGroupHold ))
				);
			}
			// phaseControlGroupForceOff
			for ( int i = 0; i < objs.size(); i++ )
			{
				ret.add( new ntcipVariable (
						new OID ( gg.phaseControlGroupEntry.phaseControlGroupForceOff.getOID().toString() + "." + ((Integer)objs.elementAt(i).phaseControlGroupNumber).toString()),
						new UnsignedInteger32 (  objs.elementAt(i).phaseControlGroupForceOff ))
				);
			}
			// phaseControlGroupVehCall
			for ( int i = 0; i < objs.size(); i++ )
			{
				ret.add( new ntcipVariable (
						new OID ( gg.phaseControlGroupEntry.phaseControlGroupVehCall.getOID().toString() + "." + ((Integer)objs.elementAt(i).phaseControlGroupNumber).toString()),
						new UnsignedInteger32 (  objs.elementAt(i).phaseControlGroupVehCall ))
				);
			}
			// phaseControlGroupPedCall
			for ( int i = 0; i < objs.size(); i++ )
			{
				ret.add( new ntcipVariable (
						new OID ( gg.phaseControlGroupEntry.phaseControlGroupPedCall.getOID().toString() + "." + ((Integer)objs.elementAt(i).phaseControlGroupNumber).toString()),
						new UnsignedInteger32 (  objs.elementAt(i).phaseControlGroupPedCall ))
				);
			}

		}
		return ret;
	}
}
