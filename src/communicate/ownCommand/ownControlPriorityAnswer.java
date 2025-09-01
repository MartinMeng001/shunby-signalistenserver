package communicate.ownCommand;

import communicate.ownCommand.ownCommandBase.ownCommandType;
import communicate.ownCommand.ownCommandBase.ownOperationObject;

public class ownControlPriorityAnswer extends ownCommandAnswerBase {

	public ownControlPriorityAnswer( byte[] deviceResultBuffer) {
		super( ownCommandType.IndexOf( deviceResultBuffer[0] ), ownOperationObject.ControlPriority, deviceResultBuffer);
	}
	
	public String getErrorMessage() {

		if ( this.objType == ownCommandType.SetUpAnswer )
		{
			switch ( this.devBuffer[2] )
			{
				case 0 : return "";
				case 1 : return "不允许执行。";
				case 2 : return "优先级设置有误。";
				default : return "未知错误。";
			}
		}
		else 
		{
			return "";
		}
	}
}