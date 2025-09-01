package communicate.ownCommand;

import java.net.DatagramPacket;
import java.util.Vector;
import communicate.ownCommand.ownPresetGreenLightPhaseEntry.ownPresetGreenLightPhase;
import communicate.smpCommunicate.ownSignal;

public class ownCmdPresetGreenLightPhase extends ownCommandBase {
	
	public int queryCount;
	public int[] queryPhaseNo;
	public int deleteNo;
	
	private ownCmdPresetGreenLightPhase(ownCommandType CommandType, ownOperationObject OperationObject) 
	{
		super( CommandType, ownOperationObject.PresetGreenLigthPhase );
	}
	public ownCmdPresetGreenLightPhase( ownCommandType CommandType ) 
	{
		super( CommandType, ownOperationObject.PresetGreenLigthPhase );
	}
	
	// 方法
	public ownPresetGreenLightPhaseEntry getValue( ownCommunicateCore core, ownSignal signal, int QueryCount, int[] PhaseNo ) throws Exception
	{
		queryCount = QueryCount;
		queryPhaseNo = PhaseNo;
		return (ownPresetGreenLightPhaseEntry)super.getValue(core, signal);
	}
	
	public ownPresetGreenLightPhaseSetAnswer setValue( ownCommunicateCore core, ownSignal signal, ownPresetGreenLightPhaseEntry Entry ) throws Exception 
	{
		return (ownPresetGreenLightPhaseSetAnswer)super.setValue(core, signal, Entry);
	}

	public ownPresetGreenLightPhaseSetAnswer deleteValue( ownCommunicateCore core, ownSignal signal, int DeleteNo ) throws Exception
	{
		this.deleteNo = DeleteNo;
		return (ownPresetGreenLightPhaseSetAnswer)super.deleteValue(core, signal);
	}
	
	protected byte[] BuildCommandPackage() throws Exception
	{
		if ( this.cmdType == ownCommandType.InquireRequest )
		{
			if ( queryCount == 0 )
			{
				return new byte[] {
					(byte)ownCommandType.InquireRequest.getIndex(),
					(byte)this.getOperationObject().getIndex(),
					(byte)queryCount
				};
			}
			else
			{
				Vector<Integer> buffer = new Vector<Integer>();
				buffer.add(ownCommandType.InquireRequest.getIndex());
				buffer.add(this.getOperationObject().getIndex());
				buffer.add( queryCount );
				for ( int i = 0; i < queryPhaseNo.length; i++ )
				{
					buffer.add( queryPhaseNo[i] );
				}
				return ConvertToByteArray( buffer );
			}
		}
		else if ( this.cmdType == ownCommandType.SetUpRequest )
		{
			ownPresetGreenLightPhaseEntry entry = (ownPresetGreenLightPhaseEntry) this.downloadEntry;
			Vector<Integer> buffer = new Vector<Integer>();
			buffer.add( ownCommandType.SetUpRequest.getIndex() );
			buffer.add( this.getOperationObject().getIndex() );
			buffer.add( entry.PhaseCount() );
			for ( int p = 0; p < entry.PhaseCount(); p++ )
			{
				ownPresetGreenLightPhase item = entry.PresetPhase.elementAt(p);
				buffer.add( item.PhaseNo );
				buffer.add( item.NorthOutputStatus.getValue() );
				buffer.add( item.EastOutputStatus.getValue() );
				buffer.add( item.SouthOutputStatus.getValue() );
				buffer.add( item.WestOutputStatus.getValue() );
			}

			return ConvertToByteArray( buffer );
		}
		else if ( this.cmdType == ownCommandType.DeleteOperation )
		{
			return new byte[] {
					(byte)ownCommandType.DeleteOperation.getIndex(),
					(byte)this.getOperationObject().getIndex(),
					(byte)deleteNo
				};
		}
		else
		{
			return super.BuildCommandPackage();
		}
	}

	protected ownCommandEntry BuildResult ( DatagramPacket receivePacket ) throws Exception
	{
		if ( this.cmdType == ownCommandType.InquireRequest )
		{
			byte[] tmp = this.GetResultData( receivePacket );
			ownPresetGreenLightPhaseEntry ret = new ownPresetGreenLightPhaseEntry( tmp );
			
			if ( ret.objType == ownCommandType.InquireSucceedAnswer )
			{
//				ret.PhaseCount = ( (int)tmp[2] & 0xFF );
				int i = 3;
				while ( i < tmp.length )
				{
					ownPresetGreenLightPhase p = ret.NewPhase();
					
					p.PhaseNo = ( (int) tmp[i] & 0xFF );
					p.NorthOutputStatus = new ownLanePassage( ( (int) tmp[i + 1] & 0xFF ) );
					p.EastOutputStatus = new ownLanePassage( ( (int) tmp[i + 2] & 0xFF ) );
					p.SouthOutputStatus = new ownLanePassage( ( (int) tmp[i + 3] & 0xFF ) );
					p.WestOutputStatus = new ownLanePassage( ( (int) tmp[i + 4] & 0xFF ) );
					
					ret.PresetPhase.add( p );
					i = i + 5;
				}
				
				return ret;
			}
			
			return ret;
		}
		else if ( ( this.cmdType == ownCommandType.SetUpRequest ) || ( this.cmdType == ownCommandType.DeleteOperation ) )
		{
			return new ownPresetGreenLightPhaseSetAnswer( this.GetResultData(receivePacket));
		}
		else
		{
			return super.BuildResult( receivePacket );
		}
	}
	
}
