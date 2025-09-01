package communicate.ownCommand;

import java.net.DatagramPacket;
import java.util.Vector;
import communicate.smpCommunicate.ownSignal;

public class ownCmdAssignationPhaseControl extends ownCommandBase {

	private ownCmdAssignationPhaseControl( ownCommandType CommandType, ownOperationObject OperationObject) 
	{
		super( CommandType, ownOperationObject.AssignationPhaseControl );
	}
	public ownCmdAssignationPhaseControl( ownCommandType CommandType ) 
	{
		super( CommandType, ownOperationObject.AssignationPhaseControl );
	}

	private ownAssignationPhaseControlEntry current;
	
	public ownAssignationPhaseControlAnswer setValue( ownCommunicateCore core, ownSignal signal, ownAssignationPhaseControlEntry Entry ) throws Exception 
	{
		current=Entry;
		return (ownAssignationPhaseControlAnswer)super.setValue(core, signal, null);
	}
	
	protected byte[] BuildCommandPackage() throws Exception
	{
		if ( this.cmdType == ownCommandType.SetUpRequest )
		{
			ownAssignationPhaseControlEntry entry = (ownAssignationPhaseControlEntry)current;
			Vector<Integer> buffer = new Vector<Integer>();
			
			buffer.add(ownCommandType.SetUpRequest.getIndex());
			buffer.add(this.getOperationObject().getIndex());
			
			buffer.add(entry.StopAssignationPhaseControl ? 1 : 0);
			buffer.add(entry.PresetPhaseNo);
			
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
			return new ownAssignationPhaseControlAnswer( this.GetResultData( receivePacket ) );
		}
		else
		{
			return super.BuildResult( receivePacket );
		}
	}
	
	
	
}

