package communicate.ntcipCommand;

import java.util.Vector;


import org.snmp4j.smi.OID;
import org.snmp4j.smi.OctetString;
import org.snmp4j.smi.Variable;
import org.snmp4j.smi.UnsignedInteger32;

public class ntcipCommunityNameTableEntries extends Vector<ntcipCommunityNameTableEntry> {

	private static final long serialVersionUID = 1L;

	// 根据指定的索引从列表里获取设备对象
	public ntcipCommunityNameTableEntry get( int EntryIndex )
	{
		for ( int i = 0; i < this.size(); i++ )
		{
			ntcipCommunityNameTableEntry item = super.get(i); 
			if ( item.communityNameIndex == EntryIndex )
			{
				return super.get(i);
			}
		}
		
		return null;
	}
	
	public static ntcipCommunityNameTableEntries get_communityNameTableEnties( ntcipVariables data ) throws Exception 
	{
		ntcipCommunityNameTableEntries ret = new ntcipCommunityNameTableEntries();
		ntcipVariables tmp = data;
		ntcipPhaseConformanceGroup gg = ntcipPhaseConformanceGroup.get_ntcipPhaseConformanceGroup();
		
		for ( int i = 0; i < tmp.getRowCount(); i++ )
		{
			ret.add(new ntcipCommunityNameTableEntry());
		}
		for ( int i = 0; i < tmp.size(); i++ )
		{
			String ttlOID = tmp.elementAt(i).getOID().toString();
			String tOID = ttlOID.substring(0, ttlOID.lastIndexOf("."));
			Integer tIdx = Integer.parseInt( ttlOID.substring(ttlOID.lastIndexOf(".") + 1) ) - 1;
			Variable tVar = tmp.elementAt(i).getValue();

			if ( tOID.equals(gg.communityNameTableEntry.communityNameIndex.getOID().toString() ) ) { ret.elementAt(tIdx).communityNameIndex = tVar.toInt(); }
			else if ( tOID.equals( gg.communityNameTableEntry.communityNameUser.getOID().toString() ) )  { ret.elementAt(tIdx).communityNameUser = tVar.toString(); }
			else if ( tOID.equals( gg.communityNameTableEntry.communityNameAccessMask.getOID().toString() ) )  { ret.elementAt(tIdx).communityNameAccessMask = tVar.toInt(); }
		}
		
		return ret;
	}

	public static ntcipVariables convertToVariables ( ntcipCommunityNameTableEntries objs )
	{
		ntcipVariables ret = new ntcipVariables();
		ntcipPhaseConformanceGroup gg = ntcipPhaseConformanceGroup.get_ntcipPhaseConformanceGroup();

		if ( objs.size() > 0 )
		{
			// 按照属性排序进行数据组织
			// communityNameIndex
			for ( int i = 0; i < objs.size(); i++ )
			{
				ret.add( new ntcipVariable (
						new OID ( gg.communityNameTableEntry.communityNameIndex.getOID().toString() + "." + ((Integer)objs.elementAt(i).communityNameIndex).toString()),
						new UnsignedInteger32( objs.elementAt(i).communityNameIndex ))
				);
			}
			// communityNameUser
			for ( int i = 0; i < objs.size(); i++ )
			{
				ret.add( new ntcipVariable (
						new OID ( gg.communityNameTableEntry.communityNameUser.getOID().toString() + "." + ((Integer)objs.elementAt(i).communityNameIndex).toString()),
						new OctetString( objs.elementAt(i).communityNameUser) )
				);
			}
			// communityNameAccessMask
			for ( int i = 0; i < objs.size(); i++ )
			{
				ret.add( new ntcipVariable (
						new OID ( gg.communityNameTableEntry.communityNameAccessMask.getOID().toString() + "." + ((Integer)objs.elementAt(i).communityNameIndex).toString()),
						new UnsignedInteger32( objs.elementAt(i).communityNameAccessMask ))
				);
			}
		}
		
		return ret;
	}
	
}
