package communicate.ownCommand;

import java.net.DatagramPacket;
import java.util.Vector;


import communicate.smpCommunicate.ownSignal;

public class ownCmdCenterManualControlSet extends ownCommandBase {

	private ownCmdCenterManualControlSet(ownCommandType CommandType, ownOperationObject OperationObject) 
	{
		super(CommandType, ownOperationObject.CenterManualControl );
	}
	public ownCmdCenterManualControlSet( ownCommandType CommandType ) 
	{
		super(CommandType, ownOperationObject.CenterManualControl );
	}

	// 方法
	
	public ownCenterManualControlSetAnswer setValue( ownCommunicateCore core, ownSignal signal, ownCenterManualControlSetEntry Entry ) throws Exception 
	{
		return (ownCenterManualControlSetAnswer)super.setValue(core, signal, Entry);
	}
	
	protected byte[] BuildCommandPackage() throws Exception
	{
		if ( this.cmdType == ownCommandType.SetUpRequest )
		{
			ownCenterManualControlSetEntry entry = (ownCenterManualControlSetEntry)this.downloadEntry;
			Vector<Integer> buffer = new Vector<Integer>();
			
			buffer.add(this.getCommandType().getIndex());
			buffer.add(this.getOperationObject().getIndex());
			buffer.add( entry.StopCenterManualControl ? 1 : 0 );
			buffer.add(entry.Instruction.getIndex());
			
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
			return new ownCenterManualControlSetAnswer( this.GetResultData( receivePacket ) );
		}
		else
		{
			return super.BuildResult( receivePacket );
		}
	}
}
