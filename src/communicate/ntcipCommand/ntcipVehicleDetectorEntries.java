package communicate.ntcipCommand;

import java.util.Vector;


import org.snmp4j.smi.OID;
import org.snmp4j.smi.UnsignedInteger32;
import org.snmp4j.smi.Variable;


public class ntcipVehicleDetectorEntries extends Vector<ntcipVehicleDetectorEntry> {

	private static final long serialVersionUID = 1L;

	// 根据指定的设备号从列表里获取设备对象
	public ntcipVehicleDetectorEntry get( int DetectorNumber )
	{
		for ( int i = 0; i < this.size(); i++ )
		{
			ntcipVehicleDetectorEntry item = super.get(i); 
			if ( item.vehicleDetectorNumber == DetectorNumber )
			{
				return super.get(i);
			}
		}
		
		return null;
	}
	
	// 将从设备读取的数据转化为对象列表
	public static ntcipVehicleDetectorEntries convertTovehicleDetectorEntries( ntcipVariables data) throws Exception
	{
		ntcipVehicleDetectorEntries ret = new ntcipVehicleDetectorEntries();
		ntcipDetectorConformanceGroup gg = ntcipDetectorConformanceGroup.get_ntcipDetectorConformanceGroup();
		ntcipVariables tmp = data;
		
		for ( int i = 0; i < tmp.getRowCount(); i++ )
		{
			ret.add(new ntcipVehicleDetectorEntry());
		}
		for ( int i = 0; i < tmp.size(); i++ )
		{
			String ttlOID = tmp.elementAt(i).getOID().toString();
			String tOID = ttlOID.substring(0, ttlOID.lastIndexOf("."));
			Integer tIdx = Integer.parseInt( ttlOID.substring(ttlOID.lastIndexOf(".") + 1) ) - 1;
			Variable tVar = tmp.elementAt(i).getValue();
		
			if ( tOID.equals( gg.vehicleDetectorEntry.vehicleDetectorNumber.getOID().toString() ) ) { ret.elementAt(tIdx).vehicleDetectorNumber = tVar.toInt(); }
			else if ( tOID.equals( gg.vehicleDetectorEntry.vehicleDetectorOptions.getOID().toString() ) ) { ret.elementAt(tIdx).vehicleDetectorOptions.value = tVar.toInt(); }
			else if ( tOID.equals( gg.vehicleDetectorEntry.vehicleDetectorCallPhase.getOID().toString() ) ) { ret.elementAt(tIdx).vehicleDetectorCallPhase = tVar.toInt(); }
			else if ( tOID.equals( gg.vehicleDetectorEntry.vehicleDetectorSwitchPhase.getOID().toString() ) ) { ret.elementAt(tIdx).vehicleDetectorSwitchPhase = tVar.toInt(); }
			else if ( tOID.equals( gg.vehicleDetectorEntry.vehicleDetectorDelay.getOID().toString() ) ) { ret.elementAt(tIdx).vehicleDetectorDelay = tVar.toInt(); }
			else if ( tOID.equals( gg.vehicleDetectorEntry.vehicleDetectorExtend.getOID().toString() ) ) { ret.elementAt(tIdx).vehicleDetectorExtend = tVar.toInt(); }
			else if ( tOID.equals( gg.vehicleDetectorEntry.vehicleDetectorQueueLimit.getOID().toString() ) ) { ret.elementAt(tIdx).vehicleDetectorQueueLimit = tVar.toInt(); }
			else if ( tOID.equals( gg.vehicleDetectorEntry.vehicleDetectorNoActivity.getOID().toString() ) ) { ret.elementAt(tIdx).vehicleDetectorNoActivity = tVar.toInt(); }
			else if ( tOID.equals( gg.vehicleDetectorEntry.vehicleDetectorMaxPresence.getOID().toString() ) ) { ret.elementAt(tIdx).vehicleDetectorMaxPresence = tVar.toInt(); }
			else if ( tOID.equals( gg.vehicleDetectorEntry.vehicleDetectorErraticCounts.getOID().toString() ) ) { ret.elementAt(tIdx).vehicleDetectorErraticCounts = tVar.toInt(); }
			else if ( tOID.equals( gg.vehicleDetectorEntry.vehicleDetectorFailTime.getOID().toString() ) ) { ret.elementAt(tIdx).vehicleDetectorFailTime = tVar.toInt(); }
			else if ( tOID.equals( gg.vehicleDetectorEntry.vehicleDetectorAlarms.getOID().toString() ) ) { ret.elementAt(tIdx).vehicleDetectorAlarms = tVar.toInt(); }
			else if ( tOID.equals( gg.vehicleDetectorEntry.vehicleDetectorReportedAlarms.getOID().toString() ) ) { ret.elementAt(tIdx).vehicleDetectorReportedAlarms = tVar.toInt(); }
			else if ( tOID.equals( gg.vehicleDetectorEntry.vehicleDetectorReset.getOID().toString() ) ) { ret.elementAt(tIdx).vehicleDetectorReset = tVar.toInt(); }
		}
		
		return ret;
	}

	// 将对象列表转化为设备数据
	public static ntcipVariables convertToVariables ( ntcipVehicleDetectorEntries objs )
	{
		ntcipVariables ret = new ntcipVariables();
		ntcipDetectorConformanceGroup gg = ntcipDetectorConformanceGroup.get_ntcipDetectorConformanceGroup();

		if ( objs.size() > 0 )
		{
			// 按照属性排序进行数据组织
			// vehicleDetectorNumber
			for ( int i = 0; i < objs.size(); i++ )
			{
				ret.add( new ntcipVariable( 
						new OID ( gg.vehicleDetectorEntry.vehicleDetectorNumber.getOID().toString() + "." + ((Integer)objs.elementAt(i).vehicleDetectorNumber).toString() ), 
						new UnsignedInteger32 ( objs.elementAt(i).vehicleDetectorNumber ) ) 
				);
			}
			
			// vehicleDetectorOptions
			for ( int i = 0; i < objs.size(); i++ )
			{
				ret.add( new ntcipVariable( 
						new OID ( gg.vehicleDetectorEntry.vehicleDetectorOptions.getOID().toString() + "." + ((Integer)objs.elementAt(i).vehicleDetectorNumber).toString() ), 
						new UnsignedInteger32 ( objs.elementAt(i).vehicleDetectorOptions.value ) ) 
				);
			}
			// vehicleDetectorCallPhase 
			for ( int i = 0; i < objs.size(); i++ )
			{
				ret.add( new ntcipVariable( 
						new OID ( gg.vehicleDetectorEntry.vehicleDetectorCallPhase .getOID().toString() + "." + ((Integer)objs.elementAt(i).vehicleDetectorNumber).toString() ), 
						new UnsignedInteger32 ( objs.elementAt(i).vehicleDetectorCallPhase ) ) 
				);
			}
			// vehicleDetectorSwitchPhase 
			for ( int i = 0; i < objs.size(); i++ )
			{
				ret.add( new ntcipVariable( 
						new OID ( gg.vehicleDetectorEntry.vehicleDetectorSwitchPhase.getOID().toString() + "." + ((Integer)objs.elementAt(i).vehicleDetectorNumber).toString() ), 
						new UnsignedInteger32 ( objs.elementAt(i).vehicleDetectorSwitchPhase ) ) 
				);
			}
			// vehicleDetectorDelay
			for ( int i = 0; i < objs.size(); i++ )
			{
				ret.add( new ntcipVariable( 
						new OID ( gg.vehicleDetectorEntry.vehicleDetectorDelay.getOID().toString() + "." + ((Integer)objs.elementAt(i).vehicleDetectorNumber).toString() ), 
						new UnsignedInteger32 ( objs.elementAt(i).vehicleDetectorDelay ) ) 
				);
			}
			// vehicleDetectorExtend
			for ( int i = 0; i < objs.size(); i++ )
			{
				ret.add( new ntcipVariable( 
						new OID ( gg.vehicleDetectorEntry.vehicleDetectorExtend.getOID().toString() + "." + ((Integer)objs.elementAt(i).vehicleDetectorNumber).toString() ), 
						new UnsignedInteger32 ( objs.elementAt(i).vehicleDetectorExtend ) ) 
				);
			}
			// vehicleDetectorQueueLimit 
			for ( int i = 0; i < objs.size(); i++ )
			{
				ret.add( new ntcipVariable( 
						new OID ( gg.vehicleDetectorEntry.vehicleDetectorQueueLimit.getOID().toString() + "." + ((Integer)objs.elementAt(i).vehicleDetectorNumber).toString() ), 
						new UnsignedInteger32 ( objs.elementAt(i).vehicleDetectorQueueLimit ) ) 
				);
			}
			// vehicleDetectorNoActivity
			for ( int i = 0; i < objs.size(); i++ )
			{
				ret.add( new ntcipVariable( 
						new OID ( gg.vehicleDetectorEntry.vehicleDetectorNoActivity.getOID().toString() + "." + ((Integer)objs.elementAt(i).vehicleDetectorNumber).toString() ), 
						new UnsignedInteger32 ( objs.elementAt(i).vehicleDetectorNoActivity ) ) 
				);
			}
			// vehicleDetectorMaxPresence
			for ( int i = 0; i < objs.size(); i++ )
			{
				ret.add( new ntcipVariable( 
						new OID ( gg.vehicleDetectorEntry.vehicleDetectorMaxPresence.getOID().toString() + "." + ((Integer)objs.elementAt(i).vehicleDetectorNumber).toString() ), 
						new UnsignedInteger32 ( objs.elementAt(i).vehicleDetectorMaxPresence ) ) 
				);
			}
			// vehicleDetectorErraticCounts 
			for ( int i = 0; i < objs.size(); i++ )
			{
				ret.add( new ntcipVariable( 
						new OID ( gg.vehicleDetectorEntry.vehicleDetectorErraticCounts.getOID().toString() + "." + ((Integer)objs.elementAt(i).vehicleDetectorNumber).toString() ), 
						new UnsignedInteger32 ( objs.elementAt(i).vehicleDetectorErraticCounts ) ) 
				);
			}
			// vehicleDetectorFailTime
			for ( int i = 0; i < objs.size(); i++ )
			{
				ret.add( new ntcipVariable( 
						new OID ( gg.vehicleDetectorEntry.vehicleDetectorFailTime.getOID().toString() + "." + ((Integer)objs.elementAt(i).vehicleDetectorNumber).toString() ), 
						new UnsignedInteger32 ( objs.elementAt(i).vehicleDetectorFailTime ) ) 
				);
			}
			// vehicleDetectorAlarms
			for ( int i = 0; i < objs.size(); i++ )
			{
				ret.add( new ntcipVariable( 
						new OID ( gg.vehicleDetectorEntry.vehicleDetectorAlarms.getOID().toString() + "." + ((Integer)objs.elementAt(i).vehicleDetectorNumber).toString() ), 
						new UnsignedInteger32 ( objs.elementAt(i).vehicleDetectorAlarms ) ) 
				);
			}
			// vehicleDetectorReportedAlarms 
			for ( int i = 0; i < objs.size(); i++ )
			{
				ret.add( new ntcipVariable( 
						new OID ( gg.vehicleDetectorEntry.vehicleDetectorReportedAlarms.getOID().toString() + "." + ((Integer)objs.elementAt(i).vehicleDetectorNumber).toString() ), 
						new UnsignedInteger32 ( objs.elementAt(i).vehicleDetectorReportedAlarms ) ) 
				);
			}
			// vehicleDetectorReset
			for ( int i = 0; i < objs.size(); i++ )
			{
				ret.add( new ntcipVariable( 
						new OID ( gg.vehicleDetectorEntry.vehicleDetectorReset.getOID().toString() + "." + ((Integer)objs.elementAt(i).vehicleDetectorNumber).toString() ), 
						new UnsignedInteger32 ( objs.elementAt(i).vehicleDetectorReset ) ) 
				);
			}
		}
		
		return ret;
	}
}
