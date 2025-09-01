package communicate.ownCommand;

import communicate.smpCommunicate.ownSignal;

public class ownCmdQueueLength  extends ownCommandBase {

	private ownCmdQueueLength(ownCommandType CommandType, ownOperationObject OperationObject) 
	{
		super( CommandType, ownOperationObject.QueueLength );
	}
	public ownCmdQueueLength( ownCommandType CommandType ) 
	{
		super( CommandType, ownOperationObject.QueueLength );
	}
	
	public void response( ownCommunicateCore core, ownSignal signal ) throws Exception
	{
		super.response(core, signal);
	}
}