package communicate.ownCommand;

import communicate.smpCommunicate.ownSignal;

public class ownCmdDetectionData extends ownCommandBase {

	private ownCmdDetectionData(ownCommandType CommandType, ownOperationObject OperationObject) 
	{
		super( CommandType, ownOperationObject.DetectionData );
	}
	public ownCmdDetectionData( ownCommandType CommandType ) 
	{
		super( CommandType, ownOperationObject.DetectionData );
	}
	
	public void response( ownCommunicateCore core, ownSignal signal ) throws Exception
	{
		super.response(core, signal);
	}
}
