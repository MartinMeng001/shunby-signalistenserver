package communicate.ownCommand;

import communicate.ownCommand.ownCommandBase.ownCommandType;
import communicate.ownCommand.ownCommandBase.ownOperationObject;

public class ownAutomaticSwitchAnswer extends ownCommandAnswerBase {
	public ownAutomaticSwitchAnswer( byte[] deviceResultBuffer) {
		super( ownCommandType.IndexOf(deviceResultBuffer[0] ), ownOperationObject.AutomaticSwitch, deviceResultBuffer);

	}
	
	public String getErrorMessage() {

		if ( this.objType == ownCommandType.SetUpAnswer )
		{
			switch ( this.devBuffer[2] )
			{
				case 0 : return "";
				case 1 : return "长度有误。";
				case 2 : return "超出范围。";
				default : return "未知错误。";
			}
		}
		else { return ""; }

	}
}
