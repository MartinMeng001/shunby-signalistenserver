package communicate.ownCommand;

import communicate.ownCommand.ownCommandBase.ownCommandType;
import communicate.ownCommand.ownCommandBase.ownOperationObject;

public class ownDeviceInformationSetAnswer extends ownCommandAnswerBase{

	public ownDeviceInformationSetAnswer(  byte[] deviceResultBuffer) {
		super( ownCommandType.IndexOf(deviceResultBuffer[0] ), ownOperationObject.DeviceInformation, deviceResultBuffer);

	}
	public String getErrorMessage() {

		if ( this.objType == ownCommandType.SetUpAnswer )
		{
			switch ( this.devBuffer[2] )
			{
				case 0 : return ""; 
				default : return "设置有误。";
			}
		} 
		else 
		{
			return "";
		}

	}

}
