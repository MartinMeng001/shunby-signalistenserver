package communicate.ntcipCommand;

import java.util.Vector;


import org.snmp4j.smi.OID;
import org.snmp4j.smi.UnsignedInteger32;
import org.snmp4j.smi.Variable;

public class ntcipPedestrianDetectorEntries extends Vector<ntcipPedestrianDetectorEntry> {

	private static final long serialVersionUID = 1L;
	
	public ntcipPedestrianDetectorEntry get( int DetectorNumber )
	{
		for ( int i = 0; i < this.size(); i++ )
		{
			ntcipPedestrianDetectorEntry item = super.get(i);
			if ( item.pedestrianDetectorNumber == DetectorNumber )
			{
				return super.get(i);
			}
		}
		return null;
	}
	
	// 将从设备读取的数据转化为对象列表
	public static ntcipPedestrianDetectorEntries convertTopedestrianDetectorEntries( ntcipVariables data) throws Exception
	{
		ntcipPedestrianDetectorEntries ret = new ntcipPedestrianDetectorEntries();
		ntcipDetectorConformanceGroup gg = ntcipDetectorConformanceGroup.get_ntcipDetectorConformanceGroup();
		ntcipVariables tmp = data;
		
		for ( int i = 0; i < tmp.getRowCount(); i++ )
		{
			ret.add(new ntcipPedestrianDetectorEntry());
		}
		for ( int i = 0; i < tmp.size(); i++ )
		{
			String ttlOID = tmp.elementAt(i).getOID().toString();
			String tOID = ttlOID.substring(0, ttlOID.lastIndexOf("."));
			Integer tIdx = Integer.parseInt( ttlOID.substring(ttlOID.lastIndexOf(".") + 1) ) - 1;
			Variable tVar = tmp.elementAt(i).getValue();
			
			if ( tOID == gg.pedestrianDetectorEntry.pedestrianDetectorNumber.getOID().toString() ) { ret.elementAt(tIdx).pedestrianDetectorNumber = tVar.toInt(); }
			else if ( tOID == gg.pedestrianDetectorEntry.pedestrianDetectorCallPhase.getOID().toString() ) { ret.elementAt(tIdx).pedestrianDetectorCallPhase = tVar.toInt(); }
			else if ( tOID == gg.pedestrianDetectorEntry.pedestrianDetectorNoActivity.getOID().toString() ) { ret.elementAt(tIdx).pedestrianDetectorNoActivity = tVar.toInt(); }
			else if ( tOID == gg.pedestrianDetectorEntry.pedestrianDetectorMaxPresence.getOID().toString() ) { ret.elementAt(tIdx).pedestrianDetectorMaxPresence = tVar.toInt(); }
			else if ( tOID == gg.pedestrianDetectorEntry.pedestrianDetectorErraticCounts.getOID().toString() ) { ret.elementAt(tIdx).pedestrianDetectorErraticCounts = tVar.toInt(); }
			else if ( tOID == gg.pedestrianDetectorEntry.pedestrianDetectorAlarms.getOID().toString() ) { ret.elementAt(tIdx).pedestrianDetectorAlarms = tVar.toInt(); }
		}
		
		return ret;
	}

	// 将对象列表转化为设备数据
	public static ntcipVariables convertToVariables ( ntcipPedestrianDetectorEntries objs )
	{
		ntcipVariables ret = new ntcipVariables();
		ntcipDetectorConformanceGroup gg = ntcipDetectorConformanceGroup.get_ntcipDetectorConformanceGroup();
		
		if ( objs.size() > 0 )
		{
			// 按照属性排序进行数据组织
			// pedestrianDetectorNumber
			for ( int i = 0; i < objs.size(); i++ )
			{
				ret.add( new ntcipVariable( 
						new OID ( gg.pedestrianDetectorEntry.pedestrianDetectorNumber.getOID().toString() + "." + ((Integer)objs.elementAt(i).pedestrianDetectorNumber).toString() ), 
						new UnsignedInteger32 ( objs.elementAt(i).pedestrianDetectorNumber ) ) 
				);
			}
			// pedestrianDetectorCallPhase
			for ( int i = 0; i < objs.size(); i++ )
			{
				ret.add( new ntcipVariable( 
						new OID ( gg.pedestrianDetectorEntry.pedestrianDetectorCallPhase.getOID().toString() + "." + ((Integer)objs.elementAt(i).pedestrianDetectorNumber).toString() ), 
						new UnsignedInteger32 ( objs.elementAt(i).pedestrianDetectorCallPhase ) ) 
				);
			}
			// pedestrianDetectorNoActivity
			for ( int i = 0; i < objs.size(); i++ )
			{
				ret.add( new ntcipVariable( 
						new OID ( gg.pedestrianDetectorEntry.pedestrianDetectorNoActivity.getOID().toString() + "." + ((Integer)objs.elementAt(i).pedestrianDetectorNumber).toString() ), 
						new UnsignedInteger32 ( objs.elementAt(i).pedestrianDetectorNoActivity ) ) 
				);
			}
			// pedestrianDetectorMaxPresence
			for ( int i = 0; i < objs.size(); i++ )
			{
				ret.add( new ntcipVariable( 
						new OID ( gg.pedestrianDetectorEntry.pedestrianDetectorMaxPresence.getOID().toString() + "." + ((Integer)objs.elementAt(i).pedestrianDetectorNumber).toString() ), 
						new UnsignedInteger32 ( objs.elementAt(i).pedestrianDetectorMaxPresence ) ) 
				);
			}
			// pedestrianDetectorErraticCounts
			for ( int i = 0; i < objs.size(); i++ )
			{
				ret.add( new ntcipVariable( 
						new OID ( gg.pedestrianDetectorEntry.pedestrianDetectorErraticCounts.getOID().toString() + "." + ((Integer)objs.elementAt(i).pedestrianDetectorNumber).toString() ), 
						new UnsignedInteger32 ( objs.elementAt(i).pedestrianDetectorErraticCounts ) ) 
				);
			}
			// pedestrianDetectorAlarms
			for ( int i = 0; i < objs.size(); i++ )
			{
				ret.add( new ntcipVariable( 
						new OID ( gg.pedestrianDetectorEntry.pedestrianDetectorAlarms.getOID().toString() + "." + ((Integer)objs.elementAt(i).pedestrianDetectorNumber).toString() ), 
						new UnsignedInteger32 ( objs.elementAt(i).pedestrianDetectorAlarms ) ) 
				);
			}
		}
		
		return ret;
	}

}
