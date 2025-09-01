package communicate.ownCommand;

import communicate.ownCommand.ownCommandBase.ownCommandType;
import communicate.ownCommand.ownCommandBase.ownOperationObject;

public class ownRestartNewsSetAnswer extends ownCommandAnswerBase {

	public ownRestartNewsSetAnswer(  byte[] deviceResultBuffer) {
		super( ownCommandType.IndexOf(deviceResultBuffer[0] ), ownOperationObject.RestartNews, deviceResultBuffer); 
	}
	public String getErrorMessage() {

		if ( this.objType == ownCommandType.SetUpAnswer )
		{
			switch ( this.devBuffer[2] )
			{
				case 0 : return "";
				case 1 : return "长度有误。";
				case 2 : return "重启类型有误。";
				default : return "未知错误。";
			}
		} 
		else 
		{
			return "";
		}

	}
}
