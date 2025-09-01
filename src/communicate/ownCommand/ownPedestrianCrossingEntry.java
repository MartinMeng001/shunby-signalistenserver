package communicate.ownCommand;

import communicate.ownCommand.ownCommandBase.ownCommandType;
import communicate.ownCommand.ownCommandBase.ownOperationObject;

public class ownPedestrianCrossingEntry extends ownCommandEntry {

	public ownPedestrianCrossingEntry(byte[] deviceResultBuffer) 
	{
		super( ownCommandType.IndexOf(deviceResultBuffer[0]), ownOperationObject.PedestrianCrossing, deviceResultBuffer);
	}
	public ownPedestrianCrossingEntry( ) 
	{
		this( new byte[] { (byte)ownCommandType.SetUpRequest.getIndex() } );
	}

	public boolean IsActivate;
	
	
	public String getErrorMessage() {
		if ( this.objType == ownCommandType.InquireErrorAnswer )
		{
			switch ( this.devBuffer[2] )
			{
				case 0 : return "";
				case 1 : return "��Ϣ���ȴ���";
				default : return "δ֪����";
			}
		}
		else { return ""; }
	}
	
	
	
}
