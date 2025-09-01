package communicate.ntcipCommand;

import java.util.Vector;

import communicate.ntcipCommand.ntcipModuleTableEntry.smp_moduleType;

import org.snmp4j.smi.OID;
import org.snmp4j.smi.UnsignedInteger32;
import org.snmp4j.smi.Variable;


public class ntcipModuleTableEntries  extends Vector<ntcipModuleTableEntry> {

	private static final long serialVersionUID = 1L;

	// 根据指定的设备号从列表里获取设备对象
	public ntcipModuleTableEntry get( int moduleNumber )
	{
		for ( int i = 0; i < this.size(); i++ )
		{
			ntcipModuleTableEntry item = super.get(i); 
			if ( item.moduleNumber == moduleNumber )
			{
				return super.get(i);
			}
		}
		
		return null;
	}
	
	// 将从设备读取的数据转化为对象列表
	public static ntcipModuleTableEntries convertTophaseEntries( ntcipVariables data) throws Exception
	{
		ntcipModuleTableEntries ret = new ntcipModuleTableEntries();
		ntcipConfigurationConformanceGroup gg = ntcipConfigurationConformanceGroup.get_ntcipConfigurationConformanceGroup();
		ntcipVariables tmp = data;
		
		for ( int i = 0; i < tmp.getRowCount(); i++ )
		{
			ret.add(new ntcipModuleTableEntry());
		}
		for ( int i = 0; i < tmp.size(); i++ )
		{
			String ttlOID = tmp.elementAt(i).getOID().toString();
			String tOID = ttlOID.substring(0, ttlOID.lastIndexOf("."));
			Integer tIdx = Integer.parseInt( ttlOID.substring(ttlOID.lastIndexOf(".") + 1) ) - 1;
			Variable tVar = tmp.elementAt(i).getValue();
			
			if ( tOID == gg.moduleTableEntry.moduleNumber.getOID().toString() ) { ret.elementAt(tIdx).moduleNumber = tVar.toInt(); }
			else if ( tOID == gg.moduleTableEntry.moduleDeviceNode.getOID().toString() ) { ret.elementAt(tIdx).moduleDeviceNode = tVar.toInt(); }
			else if ( tOID == gg.moduleTableEntry.moduleMake.getOID().toString() ) { ret.elementAt(tIdx).moduleMake = tVar.toInt(); }
			else if ( tOID == gg.moduleTableEntry.moduleModel.getOID().toString() ) { ret.elementAt(tIdx).moduleModel = tVar.toInt(); }
			else if ( tOID == gg.moduleTableEntry.moduleVersion.getOID().toString() ) { ret.elementAt(tIdx).moduleVersion = tVar.toInt(); }
			else if ( tOID == gg.moduleTableEntry.moduleType.getOID().toString() ) { ret.elementAt(tIdx).moduleType = smp_moduleType.IndexOf(tVar.toInt()); }
		}
		
		return ret;
	}
	
	// 将对象列表转化为设备数据
	public static ntcipVariables convertToVariables ( ntcipModuleTableEntries objs )
	{
		ntcipVariables ret = new ntcipVariables();
		ntcipConfigurationConformanceGroup gg = ntcipConfigurationConformanceGroup.get_ntcipConfigurationConformanceGroup();
		
		if ( objs.size() > 0 )
		{
			// 按照属性排序进行数据组织
			// moduleNumber
			for ( int i = 0; i < objs.size(); i++ )
			{
				ret.add( new ntcipVariable( 
						new OID ( gg.moduleTableEntry.moduleNumber.getOID().toString() + "." + ((Integer)objs.elementAt(i).moduleNumber).toString() ), 
						new UnsignedInteger32 ( objs.elementAt(i).moduleNumber ) ) 
				);
			}
			// moduleDeviceNode
			for ( int i = 0; i < objs.size(); i++ )
			{
				ret.add( new ntcipVariable( 
						new OID ( gg.moduleTableEntry.moduleDeviceNode.getOID().toString() + "." + ((Integer)objs.elementAt(i).moduleNumber).toString() ), 
						new UnsignedInteger32 ( objs.elementAt(i).moduleDeviceNode ) ) 
				);
			}
			// moduleMake
			for ( int i = 0; i < objs.size(); i++ )
			{
				ret.add( new ntcipVariable( 
						new OID ( gg.moduleTableEntry.moduleMake.getOID().toString() + "." + ((Integer)objs.elementAt(i).moduleNumber).toString() ), 
						new UnsignedInteger32 ( objs.elementAt(i).moduleMake ) ) 
				);
			}
			// moduleModel
			for ( int i = 0; i < objs.size(); i++ )
			{
				ret.add( new ntcipVariable( 
						new OID ( gg.moduleTableEntry.moduleModel.getOID().toString() + "." + ((Integer)objs.elementAt(i).moduleNumber).toString() ), 
						new UnsignedInteger32 ( objs.elementAt(i).moduleModel ) ) 
				);
			}
			// moduleVersion
			for ( int i = 0; i < objs.size(); i++ )
			{
				ret.add( new ntcipVariable( 
						new OID ( gg.moduleTableEntry.moduleVersion.getOID().toString() + "." + ((Integer)objs.elementAt(i).moduleNumber).toString() ), 
						new UnsignedInteger32 ( objs.elementAt(i).moduleVersion ) ) 
				);
			}
			// moduleType
			for ( int i = 0; i < objs.size(); i++ )
			{
				ret.add( new ntcipVariable( 
						new OID ( gg.moduleTableEntry.moduleType.getOID().toString() + "." + ((Integer)objs.elementAt(i).moduleNumber).toString() ), 
						new UnsignedInteger32 ( objs.elementAt(i).moduleType.getIndex() ) ) 
				);
			}
		}		
		return ret;
	}

	
}
