package communicate.ownCommand;

import communicate.ownCommand.ownCommandBase.ownCommandType;
import communicate.ownCommand.ownCommandBase.ownOperationObject;

public class ownInPhaseControlAnswer extends ownCommandAnswerBase{

	public ownInPhaseControlAnswer( byte[] deviceResultBuffer) {
		super( ownCommandType.IndexOf(deviceResultBuffer[0] ), ownOperationObject.InPhaseControl, deviceResultBuffer);

	}

	
	public String getErrorMessage() {

		if ( this.objType == ownCommandType.SetUpAnswer )
		{
			switch ( this.devBuffer[2] )
			{
				case 0 : return "";				
				case 1 : return "不允许执行。";			
				case 2 : return "长度错误。";			
				default : return "未知错误。";
			}
		}
		else { return ""; }

	}

	
	
}
