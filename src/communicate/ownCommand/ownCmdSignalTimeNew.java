package communicate.ownCommand;

import java.net.DatagramPacket;
import communicate.smpCommunicate.ownSignal;
public class ownCmdSignalTimeNew extends ownCommandBase {
	private ownCmdSignalTimeNew(ownCommandType CommandType, ownOperationObject OperationObject) 
	{
		super( CommandType, ownOperationObject.SignalTimeNew );
	}
	public ownCmdSignalTimeNew( ownCommandType CommandType ) 
	{
		super( CommandType, ownOperationObject.SignalTimeNew );
	}
	
	public ownSignalTimeEntryNew getValue( ownCommunicateCore core, ownSignal signal ) throws Exception
	{
		return ( ownSignalTimeEntryNew )super.getValue(core, signal);
	}

	public ownSignalTimeSetAnswerNew setValue( ownCommunicateCore core, ownSignal signal, ownSignalTimeEntryNew entry ) throws Exception 
	{
	
		return (ownSignalTimeSetAnswerNew)super.setValue(core, signal, entry);
	}

	protected byte[] BuildCommandPackage() throws Exception
	{
		if ( this.cmdType == ownCommandType.InquireRequest )
		{
			return super.BuildCommandPackage();
		}
		else if ( this.cmdType == ownCommandType.SetUpRequest )
		{
			ownSignalTimeEntryNew entry = ( ownSignalTimeEntryNew ) this.downloadEntry;
			return new byte[] {
				(byte)this.getCommandType().getIndex(),
				(byte)this.getOperationObject().getIndex(),
				(byte)( entry.year ),
				(byte)( entry.month ),
				(byte)( entry.day ),
				(byte)( entry.hours ),
				(byte)( entry.minutes ),
				(byte)( entry.seconds )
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
			ownSignalTimeEntryNew ret = new ownSignalTimeEntryNew( tmp );
			
			if ( ret.objType == ownCommandType.InquireSucceedAnswer )
			{
				ret.year = tmp[2] & 0xFF;
				ret.month = tmp[3] & 0xFF;
				ret.day =  tmp[4] & 0xFF;
				ret.hours =  tmp[5] & 0xFF;
				ret.minutes = tmp[6] & 0xFF;
				ret.seconds = tmp[7] & 0xFF;
				ret.week = tmp[8] & 0xFF;
				return ret;
			}
			
			return ret;
		}
		else if ( this.cmdType == ownCommandType.SetUpRequest )
		{
			return new ownSignalTimeSetAnswerNew( this
					.GetResultData( receivePacket ) );			
		}
		else
		{
			return super.BuildResult( receivePacket );
		}
	}
}
