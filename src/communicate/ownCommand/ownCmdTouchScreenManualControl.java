package communicate.ownCommand;

import java.net.DatagramPacket;
import java.util.Vector;


import communicate.smpCommunicate.ownSignal;

public class ownCmdTouchScreenManualControl extends ownCommandBase {

	private ownCmdTouchScreenManualControl(ownCommandType CommandType, ownOperationObject OperationObject) 
	{
		super(CommandType, ownOperationObject.TouchScreenManualControl );
	}
	public ownCmdTouchScreenManualControl( ownCommandType CommandType ) 
	{
		super(CommandType, ownOperationObject.TouchScreenManualControl );
	}

	// 方法
	
	public ownTouchScreenManualControlAnswer setValue( ownCommunicateCore core, ownSignal signal, ownTouchScreenManualControlEntry Entry ) throws Exception 
	{
		return (ownTouchScreenManualControlAnswer)super.setValue(core, signal, Entry);
	}
	
	protected byte[] BuildCommandPackage() throws Exception
	{
		if ( this.cmdType == ownCommandType.SetUpRequest )
		{
			ownTouchScreenManualControlEntry entry = (ownTouchScreenManualControlEntry)this.downloadEntry;
			Vector<Integer> buffer = new Vector<Integer>();
			
			buffer.add(this.getCommandType().getIndex());
			buffer.add(this.getOperationObject().getIndex());
			buffer.add(entry.StopTouchScreenManualControl ? 1 : 0 );
			buffer.add(entry.TouchScreenManualControl.getIndex());
			
			return ConvertToByteArray( buffer );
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
			return new ownTouchScreenManualControlAnswer( this.GetResultData( receivePacket ) );
		}
		else
		{
			return super.BuildResult( receivePacket );
		}
	}
}

