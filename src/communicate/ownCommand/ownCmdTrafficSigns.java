package communicate.ownCommand;

import java.net.DatagramPacket;
import java.util.Vector;
import communicate.ownCommand.ownTrafficSignsEntry.ownTrafficSigns;
import communicate.smpCommunicate.ownSignal;

public class ownCmdTrafficSigns extends ownCommandBase {
	
	public int queryCount;
	public int[] querySignNo;
	public int deleteNo;
	
	private ownCmdTrafficSigns(ownCommandType CommandType, ownOperationObject OperationObject) 
	{
		super( CommandType, ownOperationObject.TrafficSigns );
	}
	public ownCmdTrafficSigns( ownCommandType CommandType ) 
	{
		super( CommandType, ownOperationObject.TrafficSigns );
	}
	
	// ����
	public ownTrafficSignsEntry getValue( ownCommunicateCore core, ownSignal signal, int QueryCount, int[] SignNo ) throws Exception
	{
		queryCount = QueryCount;
		querySignNo = SignNo;
		return (ownTrafficSignsEntry)super.getValue(core, signal);
	}
	
	public ownTrafficSignsAnswer setValue( ownCommunicateCore core, ownSignal signal, ownTrafficSignsEntry Entry ) throws Exception 
	{
		return (ownTrafficSignsAnswer)super.setValue(core, signal, Entry);
	}

	public ownTrafficSignsAnswer deleteValue( ownCommunicateCore core, ownSignal signal, int DeleteNo ) throws Exception
	{
		this.deleteNo = DeleteNo;
		return (ownTrafficSignsAnswer)super.deleteValue(core, signal);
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
				for ( int i = 0; i < querySignNo.length; i++ )
				{
					buffer.add( querySignNo[i] );
				}
				
				return ConvertToByteArray( buffer );
			}
		}
		else if ( this.cmdType == ownCommandType.SetUpRequest )
		{
			ownTrafficSignsEntry entry = (ownTrafficSignsEntry) this.downloadEntry;
			Vector<Integer> buffer = new Vector<Integer>();
			buffer.add( ownCommandType.SetUpRequest.getIndex() );
			buffer.add( this.getOperationObject().getIndex() );
			buffer.add( entry.PhaseCount() );
			for ( int p = 0; p < entry.PhaseCount(); p++ )
			{
				ownTrafficSigns item = entry.TrafficSigns.elementAt(p);
				buffer.add( item.Number );
				buffer.add( item.Type );
				buffer.add( item.IOGroupNumber );
				buffer.add( item.IONumber );
				buffer.add( item.DayplanNo );
			}

			byte[] ret = new byte[buffer.size()];
			for ( int i = 0; i < buffer.size(); i++ )
			{
				ret[i] = (byte)((int)buffer.elementAt(i) & 0xFF);
			}
			return ret;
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
			ownTrafficSignsEntry ret = new ownTrafficSignsEntry( tmp );
			
			if ( ret.objType == ownCommandType.InquireSucceedAnswer )
			{
//				ret.PhaseCount = ( (int)tmp[2] & 0xFF );
				int i = 3;
				while ( i < tmp.length )
				{
					ownTrafficSigns p = ret.NewTrafficSigns();
					
					p.Number = ( (int) tmp[i] & 0xFF );
					p.Type = ( (int) tmp[i+1] & 0xFF );
					p.IOGroupNumber = ( (int) tmp[i+2] & 0xFF );
					p.IONumber = ( (int) tmp[i+3] & 0xFF );
					p.DayplanNo = ( (int) tmp[i+4] & 0xFF );
					ret.TrafficSigns.add( p );
					i = i + 5;
				}
				
				return ret;
			}
			
			return ret;
		}
		else if ( ( this.cmdType == ownCommandType.SetUpRequest ) || ( this.cmdType == ownCommandType.DeleteOperation ) )
		{
			return new ownTrafficSignsAnswer( this.GetResultData(receivePacket));
		}
		else
		{
			return super.BuildResult( receivePacket );
		}
	}
	
}

