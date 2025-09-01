package communicate.ownCommand;

import java.net.DatagramPacket;
import communicate.smpCommunicate.ownSignal;

public class ownCmdCountdown extends ownCommandBase {

	private ownCmdCountdown(ownCommandType CommandType, ownOperationObject OperationObject) 
	{
		super(CommandType, ownOperationObject.Countdown );
	}
	public ownCmdCountdown( ownCommandType CommandType ) 
	{
		super(CommandType, ownOperationObject.Countdown );
	}

	// 方法	
	public ownCountdownEntry getValue( ownCommunicateCore core, ownSignal signal) throws Exception
	{
		return (ownCountdownEntry)super.getValue(core, signal);
	}
	
	protected byte[] BuildCommandPackage() throws Exception
	{
		if ( this.cmdType == ownCommandType.InquireRequest )
		{
			return new byte[] {
					(byte)this.getCommandType().getIndex(),
					(byte)this.getOperationObject().getIndex()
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
			ownCountdownEntry ret = new ownCountdownEntry( tmp  );
		
			if ( ret.objType == ownCommandType.InquireSucceedAnswer )
			{
				ret.CountdownNumber = ownCommandBase.byteArrayToInt(new byte[]{  ((byte) (tmp[2] & 0xFF)), ((byte) (tmp[3] & 0xFF)) } ); 				
			}
			
			return ret;
		}
		else
		{
			return super.BuildResult( receivePacket );
		}
	}


	
}
