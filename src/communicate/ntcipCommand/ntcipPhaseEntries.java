package communicate.ntcipCommand;

import java.util.Vector;

import communicate.ntcipCommand.ntcipPhaseEntry.smp_phaseStartUp;

import org.snmp4j.smi.OID;
import org.snmp4j.smi.OctetString;
import org.snmp4j.smi.UnsignedInteger32;
import org.snmp4j.smi.Variable;


public class ntcipPhaseEntries extends Vector<ntcipPhaseEntry> {
	
	private static final long serialVersionUID = 1L;

	// 根据指定的设备号从列表里获取设备对象
	public ntcipPhaseEntry get( int EntryNumber )
	{
		for ( int i = 0; i < this.size(); i++ )
		{
			ntcipPhaseEntry item = super.get(i); 
			if ( item.phaseNumber == EntryNumber )
			{
				return super.get(i);
			}
		}
		
		return null;
	}
	
	// 将从设备读取的数据转化为对象列表
	public static ntcipPhaseEntries convertTophaseEntries( ntcipVariables data) throws Exception
	{
		ntcipPhaseEntries ret = new ntcipPhaseEntries();
		ntcipPhaseConformanceGroup gg = ntcipPhaseConformanceGroup.get_ntcipPhaseConformanceGroup();
		ntcipVariables tmp = data;
		
		for ( int i = 0; i < tmp.getRowCount(); i++ )
		{
			ret.add(new ntcipPhaseEntry());
		}
		for ( int i = 0; i < tmp.size(); i++ )
		{
			String ttlOID = tmp.elementAt(i).getOID().toString();
			String tOID = ttlOID.substring(0, ttlOID.lastIndexOf("."));
			Integer tIdx = Integer.parseInt( ttlOID.substring(ttlOID.lastIndexOf(".") + 1) ) - 1;
			Variable tVar = tmp.elementAt(i).getValue();
			
			if ( tOID == gg.phaseEntry.phaseNumber.getOID().toString() ) { ret.elementAt(tIdx).phaseNumber = tVar.toInt(); }
			else if ( tOID.equals( gg.phaseEntry.phaseWalk.getOID().toString() ) ) { ret.elementAt(tIdx).phaseWalk = tVar.toInt(); }
			else if ( tOID.equals( gg.phaseEntry.phasePedestrianClear.getOID().toString() ) ) { ret.elementAt(tIdx).phasePedestrianClear = tVar.toInt(); }
			else if ( tOID.equals( gg.phaseEntry.phaseMinimumGreen.getOID().toString() ) ) { ret.elementAt(tIdx).phaseMinimumGreen = tVar.toInt(); }
			else if ( tOID.equals( gg.phaseEntry.phasePassage.getOID().toString() ) ) { ret.elementAt(tIdx).phasePassage = tVar.toInt(); }
			else if ( tOID.equals( gg.phaseEntry.phaseMaximum1.getOID().toString() ) ) { ret.elementAt(tIdx).phaseMaximum1 = tVar.toInt(); }
			else if ( tOID.equals( gg.phaseEntry.phaseMaximum2.getOID().toString() ) ) { ret.elementAt(tIdx).phaseMaximum2 = tVar.toInt(); }
			else if ( tOID.equals( gg.phaseEntry.phaseYellowChange.getOID().toString() ) ) { ret.elementAt(tIdx).phaseYellowChange = tVar.toInt(); }
			else if ( tOID.equals( gg.phaseEntry.phaseRedClear.getOID().toString() ) ) { ret.elementAt(tIdx).phaseRedClear = tVar.toInt(); }
			else if ( tOID.equals( gg.phaseEntry.phaseRedRevert.getOID().toString() ) ) { ret.elementAt(tIdx).phaseRedRevert = tVar.toInt(); }
			else if ( tOID.equals( gg.phaseEntry.phaseAddedInitial.getOID().toString() ) ) { ret.elementAt(tIdx).phaseAddedInitial = tVar.toInt(); }
			else if ( tOID.equals( gg.phaseEntry.phaseMaximumInitial.getOID().toString() ) ) { ret.elementAt(tIdx).phaseMaximumInitial = tVar.toInt(); }
			else if ( tOID.equals( gg.phaseEntry.phaseTimeBeforeReduction.getOID().toString() ) ) { ret.elementAt(tIdx).phaseTimeBeforeReduction = tVar.toInt(); }
			else if ( tOID.equals( gg.phaseEntry.phaseCarsBeforeReduction.getOID().toString() ) ) { ret.elementAt(tIdx).phaseCarsBeforeReduction = tVar.toInt(); }
			else if ( tOID.equals( gg.phaseEntry.phaseTimeToReduce.getOID().toString() ) ) { ret.elementAt(tIdx).phaseTimeToReduce = tVar.toInt(); }
			else if ( tOID.equals( gg.phaseEntry.phaseReduceBy.getOID().toString() ) ) { ret.elementAt(tIdx).phaseReduceBy = tVar.toInt(); }
			else if ( tOID.equals( gg.phaseEntry.phaseMinimumGap.getOID().toString() ) ) { ret.elementAt(tIdx).phaseMiniumGap = tVar.toInt(); }
			else if ( tOID.equals( gg.phaseEntry.phaseDynamicMaxLimit.getOID().toString() ) ) { ret.elementAt(tIdx).phaseDynamicMaxLimit = tVar.toInt(); }
			else if ( tOID.equals( gg.phaseEntry.phaseDynamicMaxStep.getOID().toString() ) ) { ret.elementAt(tIdx).phaseDynamicMaxStep = tVar.toInt(); }
			else if ( tOID.equals( gg.phaseEntry.phaseStartup.getOID().toString() ) ) { ret.elementAt(tIdx).phaseStartup = smp_phaseStartUp.IndexOf( tVar.toInt() ); }
			else if ( tOID.equals( gg.phaseEntry.phaseOptions.getOID().toString() ) ) { ret.elementAt(tIdx).phaseOptions.value = tVar.toInt(); }
			else if ( tOID.equals( gg.phaseEntry.phaseRing.getOID().toString() ) ) { ret.elementAt(tIdx).phaseRing = tVar.toInt(); }
			else if ( tOID.equals( gg.phaseEntry.phaseConcurrency.getOID().toString() ) ) { ret.elementAt(tIdx).phaseConcurrency = tVar.toString(); }
		}
		
		return ret;
	}
	
	// 将对象列表转化为设备数据
	public static ntcipVariables convertToVariables ( ntcipPhaseEntries objs )
	{
		ntcipVariables ret = new ntcipVariables();
		ntcipPhaseConformanceGroup gg = ntcipPhaseConformanceGroup.get_ntcipPhaseConformanceGroup();
		
		if ( objs.size() > 0 )
		{
			// 按照属性排序进行数据组织
			// phaseNumber
			for ( int i = 0; i < objs.size(); i++ )
			{
				ret.add( new ntcipVariable( 
						new OID ( gg.phaseEntry.phaseNumber.getOID().toString() + "." + ((Integer)objs.elementAt(i).phaseNumber).toString() ), 
						new UnsignedInteger32 ( objs.elementAt(i).phaseNumber ) ) 
				);
			}
			// phaseWalk
			for ( int i = 0; i < objs.size(); i++ )
			{
				ret.add( new ntcipVariable( 
						new OID ( gg.phaseEntry.phaseWalk.getOID().toString() + "." + ((Integer)objs.elementAt(i).phaseNumber).toString() ), 
						new UnsignedInteger32 ( objs.elementAt(i).phaseWalk ) ) 
				);
			}
			// phasePedestrianClear
			for ( int i = 0; i < objs.size(); i++ )
			{
				ret.add( new ntcipVariable( 
						new OID ( gg.phaseEntry.phasePedestrianClear.getOID().toString() + "." + ((Integer)objs.elementAt(i).phaseNumber).toString() ), 
						new UnsignedInteger32 ( objs.elementAt(i).phasePedestrianClear ) ) 
				);
			}
			// phaseMinimumGreen
			for ( int i = 0; i < objs.size(); i++ )
			{
				ret.add( new ntcipVariable( 
						new OID ( gg.phaseEntry.phaseMinimumGreen.getOID().toString() + "." + ((Integer)objs.elementAt(i).phaseNumber).toString() ), 
						new UnsignedInteger32 ( objs.elementAt(i).phaseMinimumGreen ) ) 
				);
			}
			// phasePassage
			for ( int i = 0; i < objs.size(); i++ )
			{
				ret.add( new ntcipVariable( 
						new OID ( gg.phaseEntry.phasePassage.getOID().toString() + "." + ((Integer)objs.elementAt(i).phaseNumber).toString() ), 
						new UnsignedInteger32 ( objs.elementAt(i).phasePassage ) ) 
				);
			}
			// phaseMaximum1
			for ( int i = 0; i < objs.size(); i++ )
			{
				ret.add( new ntcipVariable( 
						new OID ( gg.phaseEntry.phaseMaximum1.getOID().toString() + "." + ((Integer)objs.elementAt(i).phaseNumber).toString() ), 
						new UnsignedInteger32 ( objs.elementAt(i).phaseMaximum1 ) ) 
				);
			}
			// phaseMaximum2
			for ( int i = 0; i < objs.size(); i++ )
			{
				ret.add( new ntcipVariable( 
						new OID ( gg.phaseEntry.phaseMaximum2.getOID().toString() + "." + ((Integer)objs.elementAt(i).phaseNumber).toString() ), 
						new UnsignedInteger32 ( objs.elementAt(i).phaseMaximum2 ) ) 
				);
			}
			// phaseYellowChange
			for ( int i = 0; i < objs.size(); i++ )
			{
				ret.add( new ntcipVariable( 
						new OID ( gg.phaseEntry.phaseYellowChange.getOID().toString() + "." + ((Integer)objs.elementAt(i).phaseNumber).toString() ), 
						new UnsignedInteger32 ( objs.elementAt(i).phaseYellowChange ) ) 
				);
			}
			// phaseRedClear
			for ( int i = 0; i < objs.size(); i++ )
			{
				ret.add( new ntcipVariable( 
						new OID ( gg.phaseEntry.phaseRedClear.getOID().toString() + "." + ((Integer)objs.elementAt(i).phaseNumber).toString() ), 
						new UnsignedInteger32 ( objs.elementAt(i).phaseRedClear ) ) 
				);
			}
			// phaseRedRevert
			for ( int i = 0; i < objs.size(); i++ )
			{
				ret.add( new ntcipVariable( 
						new OID ( gg.phaseEntry.phaseRedRevert.getOID().toString() + "." + ((Integer)objs.elementAt(i).phaseNumber).toString() ), 
						new UnsignedInteger32 ( objs.elementAt(i).phaseRedRevert ) ) 
				);
			}
			// phaseAddedInitial
			for ( int i = 0; i < objs.size(); i++ )
			{
				ret.add( new ntcipVariable( 
						new OID ( gg.phaseEntry.phaseAddedInitial.getOID().toString() + "." + ((Integer)objs.elementAt(i).phaseNumber).toString() ), 
						new UnsignedInteger32 ( objs.elementAt(i).phaseAddedInitial ) ) 
				);
			}
			// phaseMaximumInitial
			for ( int i = 0; i < objs.size(); i++ )
			{
				ret.add( new ntcipVariable( 
						new OID ( gg.phaseEntry.phaseMaximumInitial.getOID().toString() + "." + ((Integer)objs.elementAt(i).phaseNumber).toString() ), 
						new UnsignedInteger32 ( objs.elementAt(i).phaseMaximumInitial ) ) 
				);
			}
			// phaseTimeBeforeReduction
			for ( int i = 0; i < objs.size(); i++ )
			{
				ret.add( new ntcipVariable( 
						new OID ( gg.phaseEntry.phaseTimeBeforeReduction.getOID().toString() + "." + ((Integer)objs.elementAt(i).phaseNumber).toString() ), 
						new UnsignedInteger32 ( objs.elementAt(i).phaseTimeBeforeReduction ) ) 
				);
			}
			// phaseCarsBeforeReduction
			for ( int i = 0; i < objs.size(); i++ )
			{
				ret.add( new ntcipVariable( 
						new OID ( gg.phaseEntry.phaseCarsBeforeReduction.getOID().toString() + "." + ((Integer)objs.elementAt(i).phaseNumber).toString() ), 
						new UnsignedInteger32 ( objs.elementAt(i).phaseCarsBeforeReduction ) ) 
				);
			}
			// phaseTimeToReduce
			for ( int i = 0; i < objs.size(); i++ )
			{
				ret.add( new ntcipVariable( 
						new OID ( gg.phaseEntry.phaseTimeToReduce.getOID().toString() + "." + ((Integer)objs.elementAt(i).phaseNumber).toString() ), 
						new UnsignedInteger32 ( objs.elementAt(i).phaseTimeToReduce ) ) 
				);
			}
			// phaseReduceBy
			for ( int i = 0; i < objs.size(); i++ )
			{
				ret.add( new ntcipVariable( 
						new OID ( gg.phaseEntry.phaseReduceBy.getOID().toString() + "." + ((Integer)objs.elementAt(i).phaseNumber).toString() ), 
						new UnsignedInteger32 ( objs.elementAt(i).phaseReduceBy ) ) 
				);
			}
			// phaseNumberphaseMiniumGap
			for ( int i = 0; i < objs.size(); i++ )
			{
				ret.add( new ntcipVariable( 
						new OID ( gg.phaseEntry.phaseMinimumGap.getOID().toString() + "." + ((Integer)objs.elementAt(i).phaseNumber).toString() ), 
						new UnsignedInteger32 ( objs.elementAt(i).phaseMiniumGap ) ) 
				);
			}
			// phaseDynamicMaxLimit
			for ( int i = 0; i < objs.size(); i++ )
			{
				ret.add( new ntcipVariable( 
						new OID ( gg.phaseEntry.phaseDynamicMaxLimit.getOID().toString() + "." + ((Integer)objs.elementAt(i).phaseNumber).toString() ), 
						new UnsignedInteger32 ( objs.elementAt(i).phaseDynamicMaxLimit ) ) 
				);
			}
			// phaseDynamicMaxStep
			for ( int i = 0; i < objs.size(); i++ )
			{
				ret.add( new ntcipVariable( 
						new OID ( gg.phaseEntry.phaseDynamicMaxStep.getOID().toString() + "." + ((Integer)objs.elementAt(i).phaseNumber).toString() ), 
						new UnsignedInteger32 ( objs.elementAt(i).phaseDynamicMaxStep ) ) 
				);
			}
			// phaseStartup
			for ( int i = 0; i < objs.size(); i++ )
			{
				ret.add( new ntcipVariable( 
						new OID ( gg.phaseEntry.phaseStartup.getOID().toString() + "." + ((Integer)objs.elementAt(i).phaseNumber).toString() ), 
						new UnsignedInteger32 ( objs.elementAt(i).phaseStartup.getIndex() ) ) 
				);
			}
			// phaseOptions
			for ( int i = 0; i < objs.size(); i++ )
			{
				ret.add( new ntcipVariable( 
						new OID ( gg.phaseEntry.phaseOptions.getOID().toString() + "." + ((Integer)objs.elementAt(i).phaseNumber).toString() ), 
						new UnsignedInteger32 ( objs.elementAt(i).phaseOptions.value ) ) 
				);
			}
			// phaseRing
			for ( int i = 0; i < objs.size(); i++ )
			{
				ret.add( new ntcipVariable( 
						new OID ( gg.phaseEntry.phaseRing.getOID().toString() + "." + ((Integer)objs.elementAt(i).phaseNumber).toString() ), 
						new UnsignedInteger32 ( objs.elementAt(i).phaseRing ) ) 
				);
			}
			// phaseConcurrency
			for ( int i = 0; i < objs.size(); i++ )
			{
				ret.add( new ntcipVariable( 
						new OID ( gg.phaseEntry.phaseNumber.getOID().toString() + "." + ((Integer)objs.elementAt(i).phaseNumber).toString() ), 
						new OctetString( objs.elementAt(i).phaseConcurrency ) )  
				);
			}
		}
		
		return ret;
	}
	
}



