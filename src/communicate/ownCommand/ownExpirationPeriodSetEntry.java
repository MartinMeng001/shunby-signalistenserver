package communicate.ownCommand;

import communicate.ownCommand.ownCommandBase.ownCommandType;
import communicate.ownCommand.ownCommandBase.ownOperationObject;

public class ownExpirationPeriodSetEntry extends ownCommandEntry{

	
	public ownExpirationPeriodSetEntry( byte[] deviceResultBuffer) 
	{
		super( ownCommandType.IndexOf(deviceResultBuffer[0]), ownOperationObject.ExpirationPeriodSet, deviceResultBuffer);
	}
	public ownExpirationPeriodSetEntry( ) 
	{
		this( new byte[] { (byte)ownCommandType.SetUpRequest.getIndex() } );
	}

	public int DaysCount;
	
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
