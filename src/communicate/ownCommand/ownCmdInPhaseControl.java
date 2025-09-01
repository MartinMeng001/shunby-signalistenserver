package communicate.ownCommand;

import java.net.DatagramPacket;
import java.util.Vector;
import communicate.smpCommunicate.ownSignal;

public class ownCmdInPhaseControl extends ownCommandBase {

	private ownCmdInPhaseControl( ownCommandType CommandType, ownOperationObject OperationObject) 
	{
		super( CommandType, ownOperationObject.InPhaseControl );
	}
	public ownCmdInPhaseControl( ownCommandType CommandType ) 
	{
		super( CommandType, ownOperationObject.InPhaseControl );
	}

	private ownInPhaseControlEntry current;
	
	public ownInPhaseControlAnswer setValue( ownCommunicateCore core, ownSignal signal, ownInPhaseControlEntry Entry ) throws Exception 
	{
		current=Entry;
		return (ownInPhaseControlAnswer)super.setValue(core, signal, null);
	}
	
	protected byte[] BuildCommandPackage() throws Exception
	{
		if ( this.cmdType == ownCommandType.SetUpRequest )
		{
			ownInPhaseControlEntry entry = (ownInPhaseControlEntry)current;
			Vector<Integer> buffer = new Vector<Integer>();
			
			buffer.add(ownCommandType.SetUpRequest.getIndex());
			buffer.add(this.getOperationObject().getIndex());
			
			buffer.add(entry.StopInPhaseControl ? 1 : 0);
			
			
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
			return new ownInPhaseControlAnswer( this.GetResultData( receivePacket ) );
		}
		else
		{
			return super.BuildResult( receivePacket );
		}
	}
	
	
}
