package communicate.ownCommand;

import communicate.ownCommand.ownCommandBase.ownCommandType;
import communicate.ownCommand.ownCommandBase.ownOperationObject;

public class ownCenterManualSecretControlAnswer extends ownCommandAnswerBase{

	public ownCenterManualSecretControlAnswer( byte[] deviceResultBuffer) {
		super( ownCommandType.IndexOf(deviceResultBuffer[0] ), ownOperationObject.CenterManualSecretControl, deviceResultBuffer);

	}

	
	public String getErrorMessage() {

		if ( this.objType == ownCommandType.SetUpAnswer )
		{
			switch ( this.devBuffer[2] )
			{
				case 0 : return "";				
				case 1 : return "不允许执行。";			
				case 2 : return "设置特勤线路不在预设特勤线路中。";	
				case 3 : return "长度错误。";	
				default : return "未知错误。";
			}
		}
		else { return ""; }

	}

	
	
}

