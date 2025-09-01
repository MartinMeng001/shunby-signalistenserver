package communicate.ownCommand;

import communicate.ownCommand.ownCommandBase.ownCommandType;
import communicate.ownCommand.ownCommandBase.ownOperationObject;

public class ownAssignationPhaseControlAnswer extends ownCommandAnswerBase{

	public ownAssignationPhaseControlAnswer( byte[] deviceResultBuffer) {
		super( ownCommandType.IndexOf(deviceResultBuffer[0] ), ownOperationObject.AssignationPhaseControl, deviceResultBuffer);

	}

	
	public String getErrorMessage() {

		if ( this.objType == ownCommandType.SetUpAnswer )
		{
			switch ( this.devBuffer[2] )
			{
				case 0 : return "";				
				case 1 : return "不允许执行。";			
				case 2 : return "长度错误。";	
				case 3 : return "设置相位不在预设放行相位中。";
				default : return "未知错误。";
			}
		}
		else { return ""; }

	}

	
	
}
