package communicate.ntcipCommand;

import java.util.Vector;


import org.snmp4j.smi.OID;
import org.snmp4j.smi.UnsignedInteger32;
import org.snmp4j.smi.Variable;

public class ntcipVehicleDetectorStatusGroupEntries extends Vector<ntcipVehicleDetectorStatusGroupEntry> {

	private static final long serialVersionUID = 1L;
	
	public ntcipVehicleDetectorStatusGroupEntry get( int GroupNumber )
	{
		for ( int i = 0; i < this.size(); i++ )
		{
			ntcipVehicleDetectorStatusGroupEntry item = super.get(i);
			if ( item.vehicleDetectorStatusGroupNumber == GroupNumber )
			{
				return super.get(i);
			}
		}
		return null;
	}

	// 将从设备读取的数据转化为对象列表
	public static ntcipVehicleDetectorStatusGroupEntries convertTovehicleDetectorStatusGroupEntries( ntcipVariables data) throws Exception
	{
		ntcipVehicleDetectorStatusGroupEntries ret = new ntcipVehicleDetectorStatusGroupEntries();
		ntcipDetectorConformanceGroup gg = ntcipDetectorConformanceGroup.get_ntcipDetectorConformanceGroup();
		ntcipVariables tmp = data;
		
		for ( int i = 0; i < tmp.getRowCount(); i++ )
		{
			ret.add(new ntcipVehicleDetectorStatusGroupEntry());
		}
		for ( int i = 0; i < tmp.size(); i++ )
		{
			String ttlOID = tmp.elementAt(i).getOID().toString();
			String tOID = ttlOID.substring(0, ttlOID.lastIndexOf("."));
			Integer tIdx = Integer.parseInt( ttlOID.substring(ttlOID.lastIndexOf(".") + 1) ) - 1;
			Variable tVar = tmp.elementAt(i).getValue();
			
			if ( tOID == gg.vehicleDetectorStatusGroupEntry.vehicleDetectorStatusGroupNumber.getOID().toString() ) { ret.elementAt(tIdx).vehicleDetectorStatusGroupNumber = tVar.toInt(); }
			else if ( tOID.equals( gg.vehicleDetectorStatusGroupEntry.vehicleDetectorStatusGroupActive.getOID().toString() ) ) { ret.elementAt(tIdx).vehicleDetectorStatusGroupActive = tVar.toInt(); }
			else if ( tOID.equals( gg.vehicleDetectorStatusGroupEntry.vehicleDetectorStatusGroupAlarms.getOID().toString() ) ) { ret.elementAt(tIdx).vehicleDetectorStatusGroupAlarms = tVar.toInt(); }
		}
		
		return ret;
	}

	// 将对象列表转化为设备数据
	public static ntcipVariables convertToVariables ( ntcipVehicleDetectorStatusGroupEntries objs )
	{
		ntcipVariables ret = new ntcipVariables();
		ntcipDetectorConformanceGroup gg = ntcipDetectorConformanceGroup.get_ntcipDetectorConformanceGroup();
		
		if ( objs.size() > 0 )
		{
			// 按照属性排序进行数据组织
			// vehicleDetectorStatusGroupNumber
			for ( int i = 0; i < objs.size(); i++ )
			{
				ret.add( new ntcipVariable( 
						new OID ( gg.vehicleDetectorStatusGroupEntry.vehicleDetectorStatusGroupNumber.getOID().toString() + "." + ((Integer)objs.elementAt(i).vehicleDetectorStatusGroupNumber).toString() ), 
						new UnsignedInteger32 ( objs.elementAt(i).vehicleDetectorStatusGroupNumber ) ) 
				);
			}
			// vehicleDetectorStatusGroupActive
			for ( int i = 0; i < objs.size(); i++ )
			{
				ret.add( new ntcipVariable( 
						new OID ( gg.vehicleDetectorStatusGroupEntry.vehicleDetectorStatusGroupActive.getOID().toString() + "." + ((Integer)objs.elementAt(i).vehicleDetectorStatusGroupNumber).toString() ), 
						new UnsignedInteger32 ( objs.elementAt(i).vehicleDetectorStatusGroupActive ) ) 
				);
			}
			// vehicleDetectorStatusGroupAlarms
			for ( int i = 0; i < objs.size(); i++ )
			{
				ret.add( new ntcipVariable( 
						new OID ( gg.vehicleDetectorStatusGroupEntry.vehicleDetectorStatusGroupAlarms.getOID().toString() + "." + ((Integer)objs.elementAt(i).vehicleDetectorStatusGroupNumber).toString() ), 
						new UnsignedInteger32 ( objs.elementAt(i).vehicleDetectorStatusGroupAlarms ) ) 
				);
			}
		}
		
		return ret;
	}
	
}
