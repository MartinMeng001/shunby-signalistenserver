package communicate.ownCommand;

import communicate.ownCommand.ownCommandBase.ownCommandType;
import communicate.ownCommand.ownCommandBase.ownOperationObject;

public class ownSignalTimeEntryNew extends ownCommandEntry {
	
	public ownSignalTimeEntryNew( byte[] deviceResultBuffer) 
	{
		super( ownCommandType.IndexOf(deviceResultBuffer[0]), ownOperationObject.SignalTimeNew, deviceResultBuffer);
	}
	public ownSignalTimeEntryNew() 
	{
		this( new byte[] { (byte)ownCommandType.SetUpRequest.getIndex() } );
	}
	
	public int TimeIntervalInSeconds;
	
	public int year;
	public int month;
	public int day;
	public int hours;
	public int minutes;
	public int seconds;
	public int week;
	
	public String getErrorMessage() {
		if ( this.objType == ownCommandType.InquireErrorAnswer )
		{
			switch ( this.devBuffer[2] )
			{
				case 0 : return "";
				case 1 : return "消息长度错误。";
				default : return "未知错误。";
			}
		}
		else
		{
			return "";
		}
	}


}
