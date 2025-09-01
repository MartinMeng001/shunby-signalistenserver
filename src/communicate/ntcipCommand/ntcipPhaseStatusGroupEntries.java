package communicate.ntcipCommand;

import java.util.Vector;


import org.snmp4j.smi.OID;
import org.snmp4j.smi.UnsignedInteger32;
import org.snmp4j.smi.Variable;


public class ntcipPhaseStatusGroupEntries extends Vector<ntcipPhaseStatusGroupEntry>  {

	private static final long serialVersionUID = 1L;
	
	// 根据指定的设备号从列表里获取设备对象
	public ntcipPhaseStatusGroupEntry get( int StatusGroupNumber )
	{
		for ( int i = 0; i < this.size(); i++ )
		{
			ntcipPhaseStatusGroupEntry item = super.get(i);
			if ( item.phaseStatusGroupNumber == StatusGroupNumber )
			{
				return super.get(i);
			}
		}
		return null;
	}

	// 将从设备读取的数据转化为对象列表
	public static ntcipPhaseStatusGroupEntries convertTophaseEntries( ntcipVariables data) throws Exception
	{
		ntcipPhaseStatusGroupEntries ret = new ntcipPhaseStatusGroupEntries();
		ntcipPhaseConformanceGroup gg = ntcipPhaseConformanceGroup.get_ntcipPhaseConformanceGroup();
		ntcipVariables tmp = data;
		
		for ( int i = 0; i < tmp.getRowCount(); i++ )
		{
			ret.add(new ntcipPhaseStatusGroupEntry());
		}
		for ( int i = 0; i < tmp.size(); i++ )
		{
			String ttlOID = tmp.elementAt(i).getOID().toString();
			String tOID = ttlOID.substring(0, ttlOID.lastIndexOf("."));
			Integer tIdx = Integer.parseInt( ttlOID.substring(ttlOID.lastIndexOf(".") + 1) ) - 1;
			Variable tVar = tmp.elementAt(i).getValue();
			
			if ( tOID == gg.phaseStatusGroupEntry.phaseStatusGroupNumber.getOID().toString() ) { ret.elementAt(tIdx).phaseStatusGroupNumber = tVar.toInt(); }
			else if ( tOID == gg.phaseStatusGroupEntry.phaseStatusGroupReds.getOID().toString() ) { ret.elementAt(tIdx).phaseStatusGroupReds = tVar.toInt(); }
			else if ( tOID == gg.phaseStatusGroupEntry.phaseStatusGroupYellows.getOID().toString() ) { ret.elementAt(tIdx).phaseStatusGroupYellows = tVar.toInt(); }
			else if ( tOID == gg.phaseStatusGroupEntry.phaseStatusGroupGreens.getOID().toString() ) { ret.elementAt(tIdx).phaseStatusGroupGreens = tVar.toInt(); }
			else if ( tOID == gg.phaseStatusGroupEntry.phaseStatusGroupDontWalks.getOID().toString() ) { ret.elementAt(tIdx).phaseStatusGroupDontWalks = tVar.toInt(); }
			else if ( tOID == gg.phaseStatusGroupEntry.phaseStatusGroupPedClears.getOID().toString() ) { ret.elementAt(tIdx).phaseStatusGroupPedClears = tVar.toInt(); }
			else if ( tOID == gg.phaseStatusGroupEntry.phaseStatusGroupWalks.getOID().toString() ) { ret.elementAt(tIdx).phaseStatusGroupWalks = tVar.toInt(); }
			else if ( tOID == gg.phaseStatusGroupEntry.phaseStatusGroupVehCalls.getOID().toString() ) { ret.elementAt(tIdx).phaseStatusGroupVehCalls = tVar.toInt(); }
			else if ( tOID == gg.phaseStatusGroupEntry.phaseStatusGroupPedCalls.getOID().toString() ) { ret.elementAt(tIdx).phaseStatusGroupPedCalls = tVar.toInt(); }
			else if ( tOID == gg.phaseStatusGroupEntry.phaseStatusGroupPhaseOns.getOID().toString() ) { ret.elementAt(tIdx).phaseStatusGroupPhaseOns = tVar.toInt(); }
			else if ( tOID == gg.phaseStatusGroupEntry.phaseStatusGroupPhaseNexts.getOID().toString() ) { ret.elementAt(tIdx).phaseStatusGroupPhaseNexts = tVar.toInt(); }
		}
		
		return ret;
	}

	// 将对象列表转化为设备数据
	public static ntcipVariables convertToVariables ( ntcipPhaseStatusGroupEntries objs )
	{
		ntcipVariables ret = new ntcipVariables();
		ntcipPhaseConformanceGroup gg = ntcipPhaseConformanceGroup.get_ntcipPhaseConformanceGroup();
		
		if ( objs.size() > 0 )
		{
			// 按照属性排序进行数据组织
			// phaseStatusGroupNumber
			for ( int i = 0; i < objs.size(); i++ )
			{
				ret.add( new ntcipVariable( 
						new OID ( gg.phaseStatusGroupEntry.phaseStatusGroupNumber.getOID().toString() + "." + ((Integer)objs.elementAt(i).phaseStatusGroupNumber).toString() ), 
						new UnsignedInteger32 ( objs.elementAt(i).phaseStatusGroupNumber ) ) 
				);
			}
			// phaseStatusGroupReds
			for ( int i = 0; i < objs.size(); i++ )
			{
				ret.add( new ntcipVariable( 
						new OID ( gg.phaseStatusGroupEntry.phaseStatusGroupReds.getOID().toString() + "." + ((Integer)objs.elementAt(i).phaseStatusGroupNumber).toString() ), 
						new UnsignedInteger32 ( objs.elementAt(i).phaseStatusGroupReds ) ) 
				);
			}
			// phaseStatusGroupYellows
			for ( int i = 0; i < objs.size(); i++ )
			{
				ret.add( new ntcipVariable( 
						new OID ( gg.phaseStatusGroupEntry.phaseStatusGroupYellows.getOID().toString() + "." + ((Integer)objs.elementAt(i).phaseStatusGroupNumber).toString() ), 
						new UnsignedInteger32 ( objs.elementAt(i).phaseStatusGroupYellows ) ) 
				);
			}
			// phaseStatusGroupGreens
			for ( int i = 0; i < objs.size(); i++ )
			{
				ret.add( new ntcipVariable( 
						new OID ( gg.phaseStatusGroupEntry.phaseStatusGroupGreens.getOID().toString() + "." + ((Integer)objs.elementAt(i).phaseStatusGroupNumber).toString() ), 
						new UnsignedInteger32 ( objs.elementAt(i).phaseStatusGroupGreens ) ) 
				);
			}
			// phaseStatusGroupDontWalks
			for ( int i = 0; i < objs.size(); i++ )
			{
				ret.add( new ntcipVariable( 
						new OID ( gg.phaseStatusGroupEntry.phaseStatusGroupDontWalks.getOID().toString() + "." + ((Integer)objs.elementAt(i).phaseStatusGroupNumber).toString() ), 
						new UnsignedInteger32 ( objs.elementAt(i).phaseStatusGroupDontWalks ) ) 
				);
			}
			// phaseStatusGroupPedClears
			for ( int i = 0; i < objs.size(); i++ )
			{
				ret.add( new ntcipVariable( 
						new OID ( gg.phaseStatusGroupEntry.phaseStatusGroupPedClears.getOID().toString() + "." + ((Integer)objs.elementAt(i).phaseStatusGroupNumber).toString() ), 
						new UnsignedInteger32 ( objs.elementAt(i).phaseStatusGroupPedClears ) ) 
				);
			}
			// phaseStatusGroupWalks
			for ( int i = 0; i < objs.size(); i++ )
			{
				ret.add( new ntcipVariable( 
						new OID ( gg.phaseStatusGroupEntry.phaseStatusGroupWalks.getOID().toString() + "." + ((Integer)objs.elementAt(i).phaseStatusGroupNumber).toString() ), 
						new UnsignedInteger32 ( objs.elementAt(i).phaseStatusGroupWalks ) ) 
				);
			}
			// phaseStatusGroupVehCalls
			for ( int i = 0; i < objs.size(); i++ )
			{
				ret.add( new ntcipVariable( 
						new OID ( gg.phaseStatusGroupEntry.phaseStatusGroupVehCalls.getOID().toString() + "." + ((Integer)objs.elementAt(i).phaseStatusGroupNumber).toString() ), 
						new UnsignedInteger32 ( objs.elementAt(i).phaseStatusGroupVehCalls ) ) 
				);
			}
			// phaseStatusGroupPedCalls
			for ( int i = 0; i < objs.size(); i++ )
			{
				ret.add( new ntcipVariable( 
						new OID ( gg.phaseStatusGroupEntry.phaseStatusGroupPedCalls.getOID().toString() + "." + ((Integer)objs.elementAt(i).phaseStatusGroupNumber).toString() ), 
						new UnsignedInteger32 ( objs.elementAt(i).phaseStatusGroupPedCalls ) ) 
				);
			}
			// phaseStatusGroupPhaseOns
			for ( int i = 0; i < objs.size(); i++ )
			{
				ret.add( new ntcipVariable( 
						new OID ( gg.phaseStatusGroupEntry.phaseStatusGroupPhaseOns.getOID().toString() + "." + ((Integer)objs.elementAt(i).phaseStatusGroupNumber).toString() ), 
						new UnsignedInteger32 ( objs.elementAt(i).phaseStatusGroupPhaseOns ) ) 
				);
			}
			// phaseStatusGroupPhaseNexts
			for ( int i = 0; i < objs.size(); i++ )
			{
				ret.add( new ntcipVariable( 
						new OID ( gg.phaseStatusGroupEntry.phaseStatusGroupPhaseNexts.getOID().toString() + "." + ((Integer)objs.elementAt(i).phaseStatusGroupNumber).toString() ), 
						new UnsignedInteger32 ( objs.elementAt(i).phaseStatusGroupPhaseNexts ) ) 
				);
			}

			
		}
		
		return ret;
	}
			
	
	
}
