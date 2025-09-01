package communicate.ownCommand;

import communicate.ownCommand.ownCommandBase.ownCommandType;
import communicate.ownCommand.ownCommandBase.ownOperationObject;

public class ownCheckTimeAnswer extends ownCommandAnswerBase {

	public ownCheckTimeAnswer( byte[] deviceResultBuffer) {
		super( ownCommandType.IndexOf(deviceResultBuffer[0] ), ownOperationObject.CheckTime, deviceResultBuffer);

	}
	
	public String getErrorMessage() {

		if ( this.objType == ownCommandType.SetUpAnswer )
		{
			switch ( this.devBuffer[2] )
			{
				case 0 : return "";
				case 1 : return "长度有误。";
				case 2 : return "对时模式有误。";
				case 3 : return "GPS对时间隔不能为0。";
				default : return "未知错误。";
			}
		}
		else { return ""; }

	}
}

