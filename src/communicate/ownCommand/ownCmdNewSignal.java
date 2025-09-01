package communicate.ownCommand;

import java.net.DatagramPacket;

import communicate.smpCommunicate.ownSignal;

public class ownCmdNewSignal extends ownCommandBase {

	private ownCmdNewSignal( ownCommandType CommandType, ownOperationObject OperationObject) 
	{
		super( CommandType, ownOperationObject.NewSignal );
	}
	public ownCmdNewSignal( ownCommandType CommandType ) 
	{
		super( CommandType, ownOperationObject.NewSignal );
	}
  
	public ownNewSignalAnswer setValue( ownCommunicateCore core, ownSignal signal ) throws Exception 
	{ 
		return (ownNewSignalAnswer)super.setValue(core, signal, null);
	}
	
	protected byte[] BuildCommandPackage() throws Exception
	{	 
	    if ( this.cmdType == ownCommandType.SetUpRequest )
		{
	    	return new byte[] {
				(byte)ownCommandType.SetUpRequest.getIndex(),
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
		if ( this.cmdType == ownCommandType.SetUpRequest )
		{
			return new ownNewSignalAnswer( this.GetResultData( receivePacket ) );
		}
		else
		{
			return super.BuildResult( receivePacket );
		}
	}
	
	
}

