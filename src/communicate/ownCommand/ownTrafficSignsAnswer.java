package communicate.ownCommand;

import communicate.ownCommand.ownCommandBase.ownCommandType;
import communicate.ownCommand.ownCommandBase.ownOperationObject;

public class ownTrafficSignsAnswer extends ownCommandAnswerBase {

	public ownTrafficSignsAnswer( byte[] deviceResultBuffer) {
		super( ownCommandType.IndexOf(deviceResultBuffer[0] ), ownOperationObject.TrafficSigns, deviceResultBuffer);
	}

	public String getErrorMessage() {

		if ( this.objType == ownCommandType.SetUpAnswer )
		{
			switch ( this.devBuffer[2] )
			{
				case 0 : return "";
				case 1 : return "长度不对。";
				case 2 : return "修改的交通标志不存在。";
				default : return "未知错误。";
			}
		}
		else if ( this.objType == ownCommandType.DeleteAnswer )
		{
			return "未知错误。";
		}
		else
		{
			return "";
		}
	}

}
