package communicate.ownCommand;

import communicate.ownCommand.ownCommandBase.ownCommandType;
import communicate.ownCommand.ownCommandBase.ownOperationObject;

public class ownSignalTimeSetAnswer extends ownCommandAnswerBase {

	public ownSignalTimeSetAnswer( byte[] deviceResultBuffer ) 
	{
		super( ownCommandType.IndexOf(deviceResultBuffer[0]), ownOperationObject.SignalTime, deviceResultBuffer);
	}
	
	public int DeviationSecond;
	
	public String getErrorMessage() {

		if ( this.objType == ownCommandType.SetUpAnswer )
		{
			return "未知错误。";
		}
		else
		{
			return "";
		}
	}
	
	public boolean getSucceed() {
		return ( ( devBuffer[1] & 0xFF ) == objOperationObject.getIndex()  );
	}



}
