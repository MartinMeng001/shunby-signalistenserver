package communicate.ownCommand;

import communicate.ownCommand.ownCommandBase.ownCommandType;
import communicate.ownCommand.ownCommandBase.ownOperationObject;

public class ownFanAndHeaterQueryAndConfigSetAnswer extends ownCommandAnswerBase{

	public ownFanAndHeaterQueryAndConfigSetAnswer( byte[] deviceResultBuffer) {
		super( ownCommandType.IndexOf(deviceResultBuffer[0] ), ownOperationObject.FanAndHeaterQueryAndConfig, deviceResultBuffer);

	}
	public String getErrorMessage() {

		if ( this.objType == ownCommandType.SetUpAnswer )
		{
			switch ( this.devBuffer[2] )
			{
				case 0 : return ""; 
				default : return "未知错误。";
			}
		} 
		else 
		{
			return "";
		}

	}

}
