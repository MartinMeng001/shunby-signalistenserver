package communicate.ownCommand;

import java.net.DatagramPacket;
import communicate.smpCommunicate.ownSignal;


public class ownCmdSignalTime extends ownCommandBase {

	private ownCmdSignalTime(ownCommandType CommandType, ownOperationObject OperationObject) 
	{
		super( CommandType, ownOperationObject.SignalTime );
	}
	public ownCmdSignalTime( ownCommandType CommandType ) 
	{
		super( CommandType, ownOperationObject.SignalTime );
	}
	
	public ownSignalTimeEntry getValue( ownCommunicateCore core, ownSignal signal ) throws Exception
	{
		return ( ownSignalTimeEntry )super.getValue(core, signal);
	}

	public ownSignalTimeSetAnswer setValue( ownCommunicateCore core, ownSignal signal, int TimeIntervalInSeconds ) throws Exception 
	{
		ownSignalTimeEntry set = new ownSignalTimeEntry( new byte[] { 0 } );
		set.TimeIntervalInSeconds = TimeIntervalInSeconds;
		return (ownSignalTimeSetAnswer)super.setValue(core, signal, set);
	}

	protected byte[] BuildCommandPackage() throws Exception
	{
		if ( this.cmdType == ownCommandType.InquireRequest )
		{
			return super.BuildCommandPackage();
		}
		else if ( this.cmdType == ownCommandType.SetUpRequest )
		{
			byte[] t = ownCommandBase.intToByteArray( ((ownSignalTimeEntry)this.downloadEntry).TimeIntervalInSeconds, 4 );
			return new byte[] {
				(byte)this.getCommandType().getIndex(),
				(byte)this.getOperationObject().getIndex(),
				(byte)( t[0] ),
				(byte)( t[1] ),
				(byte)( t[2] ),
				(byte)( t[3] )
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
			ownSignalTimeEntry ret = new ownSignalTimeEntry( tmp );
			
			if ( ret.objType == ownCommandType.InquireSucceedAnswer )
			{
				ret.TimeIntervalInSeconds = ownCommandBase.byteArrayToInt( new byte[] {
					(byte)( tmp[2]  ), 
					(byte)( tmp[3]  ), 
					(byte)( tmp[4]  ), 
					(byte)( tmp[5]  )
				});
				return ret;
			}
			
			return ret;
		}
		else if ( this.cmdType == ownCommandType.SetUpRequest )
		{
			ownSignalTimeSetAnswer ret = new ownSignalTimeSetAnswer( this.GetResultData(receivePacket));
			if ( ret.getSucceed() )
			{
				ret.DeviationSecond = ownCommandBase.byteArrayToInt( new byte[] {
						(byte)( ret.devBuffer[2] & 0xFF ), 
						(byte)( ret.devBuffer[3] & 0xFF ), 
						(byte)( ret.devBuffer[4] & 0xFF ), 
						(byte)( ret.devBuffer[5] & 0xFF )
					});
			}
			return ret;
		}
		else
		{
			return super.BuildResult( receivePacket );
		}
	}

}
