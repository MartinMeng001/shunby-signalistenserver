package communicate.ownCommand;

import communicate.ownCommand.ownCommandBase.ownCommandType;
import communicate.ownCommand.ownCommandBase.ownOperationObject;

public class ownIPAddressAndPortSetAnswer extends ownCommandAnswerBase{

	public ownIPAddressAndPortSetAnswer(  byte[] deviceResultBuffer) {
		super( ownCommandType.IndexOf(deviceResultBuffer[0] ), ownOperationObject.IPAndAddressAndPort, deviceResultBuffer);

	}
	public String getErrorMessage() {

		if ( this.objType == ownCommandType.SetUpAnswer )
		{
			switch ( this.devBuffer[2] )
			{
				case 0 : return ""; 
				default : return "IP地址和端口号有误。";
			}
		} 
		else 
		{
			return "";
		}

	}


}
