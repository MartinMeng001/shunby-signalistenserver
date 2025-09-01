package communicate.ownCommand;

import java.net.DatagramPacket;
import java.util.Vector;
import communicate.ownCommand.ownTrafficSignsDayplanEntry.ownTrafficSignsDayplan;
import communicate.smpCommunicate.ownSignal;

public class ownCmdTrafficSignsDayplan extends ownCommandBase{

	private ownCmdTrafficSignsDayplan(ownCommandType CommandType, ownOperationObject OperationObject) 
	{
		super( CommandType, ownOperationObject.TrafficSignsDayplan );
	}
	public ownCmdTrafficSignsDayplan(ownCommandType CommandType ) 
	{
		super( CommandType, ownOperationObject.TrafficSignsDayplan );
	}
	
	
	private int dayplanNo;
	
	// 方法
	public ownTrafficSignsDayplanEntry getValue( ownCommunicateCore core, ownSignal signal, 
			 int DayplanNo ) throws Exception
	{
		
		dayplanNo = DayplanNo;
		return (ownTrafficSignsDayplanEntry)super.getValue(core, signal);
	}
	
	public ownTrafficSignsDayplanAnswer setValue( ownCommunicateCore core, ownSignal signal, ownTrafficSignsDayplanEntry Entry ) throws Exception 
	{
		return (ownTrafficSignsDayplanAnswer)super.setValue(core, signal, Entry);
	}

	public ownTrafficSignsDayplanAnswer deleteValue( ownCommunicateCore core, ownSignal signal, 
			 int DayplanNo ) throws Exception
	{
		
		dayplanNo = DayplanNo;
		return (ownTrafficSignsDayplanAnswer)super.deleteValue(core, signal);
	}
	
	protected byte[] BuildCommandPackage() throws Exception
	{
		if ( this.cmdType == ownCommandType.InquireRequest )
		{
			return new byte[] {
					(byte)this.getCommandType().getIndex(),
					(byte)this.getOperationObject().getIndex(),
					(byte)dayplanNo };
			
		}
		else if ( this.cmdType == ownCommandType.SetUpRequest )
		{
			ownTrafficSignsDayplanEntry entry = (ownTrafficSignsDayplanEntry)this.downloadEntry;
			Vector<Integer> buffer = new Vector<Integer>();
			
			buffer.add( this.getCommandType().getIndex() );
			buffer.add( this.getOperationObject().getIndex() );
			buffer.add( ((Integer)entry.DayplanNo) );
			buffer.add( entry.DayplanCount() );
			
			for ( int i = 0; i < entry.DayplanCount(); i++ )
			{
				ownTrafficSignsDayplan p = entry.TrafficSignsDayplans.elementAt(i);
				
				buffer.add( p.StartHour );
				buffer.add( p.StartMinute );
				buffer.add( p.StartSecond );
				buffer.add( p.EndHour );
				buffer.add( p.EndMinute );
				buffer.add( p.EndSecond );
			}
			
			return ConvertToByteArray( buffer );
		}
		else if ( this.cmdType == ownCommandType.DeleteOperation )
		{
			return new byte[] {
				(byte)this.cmdType.getIndex(),
				(byte)this.cmdOperationObject.getIndex(),				
				(byte)this.dayplanNo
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
			ownTrafficSignsDayplanEntry ret = new ownTrafficSignsDayplanEntry( tmp  );
			
			if ( ret.objType == ownCommandType.InquireSucceedAnswer )
			{
				ret.DayplanNo = ((int)tmp[2] & 0xFF);
				int i = 4;
				int phase = 0;
				while ( phase < tmp[3] )
				{
					ownTrafficSignsDayplan p = ret.NewTrafficSignsDayplan();
					
					p.StartHour = ((int)tmp[i] & 0xFF);
					p.StartMinute = ((int)tmp[i + 1] & 0xFF);
					p.StartSecond = ((int)tmp[i + 2] & 0xFF);
					p.EndHour = ((int)tmp[i + 3] & 0xFF);
					p.EndMinute = ((int)tmp[i + 4] & 0xFF);
					p.EndSecond = ((int)tmp[i + 5] & 0xFF);
				
					ret.TrafficSignsDayplans.add( p );
					phase++;
					i = i + 6;
				}
			}
			
			return ret;
		}
		else if ( ( this.cmdType == ownCommandType.SetUpRequest ) || ( this.cmdType == ownCommandType.DeleteOperation ) )
		{
			return new ownTrafficSignsDayplanAnswer( this.GetResultData( receivePacket ) );
		}
		else
		{
			return super.BuildResult( receivePacket );
		}
	}


	
}
