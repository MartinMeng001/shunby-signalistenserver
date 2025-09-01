package communicate.ownCommand;

import communicate.ownCommand.ownCommandBase.ownCommandType;
import communicate.ownCommand.ownCommandBase.ownOperationObject;

public class ownSignalTimeSetAnswerNew extends ownCommandAnswerBase {

	public ownSignalTimeSetAnswerNew( byte[] deviceResultBuffer ) 
	{
		super( ownCommandType.IndexOf(deviceResultBuffer[0]), ownOperationObject.SignalTimeNew, deviceResultBuffer);
	}
	
	public int DeviationSecond;
	
	public int year;
	public int month;
	public int day;
	public int hours;
	public int minutes;
	public int seconds;
	public int week;
	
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
