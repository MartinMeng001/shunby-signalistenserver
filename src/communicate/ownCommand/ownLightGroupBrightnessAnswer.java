package communicate.ownCommand;

import communicate.ownCommand.ownCommandBase.ownCommandType;
import communicate.ownCommand.ownCommandBase.ownOperationObject;

public class ownLightGroupBrightnessAnswer extends ownCommandAnswerBase {

	public ownLightGroupBrightnessAnswer( byte[] deviceResultBuffer) {
		super( ownCommandType.IndexOf(deviceResultBuffer[0] ), ownOperationObject.LightGroupBrightness, deviceResultBuffer);

	}
	
	public String getErrorMessage() {

		if ( this.objType == ownCommandType.SetUpAnswer )
		{
			switch ( this.devBuffer[2] )
			{
				case 0 : return "";
				case 1 : return "长度有误。";
				case 2 : return "亮度等级有误。";
				default : return "未知错误。";
			}
		}
		else { return ""; }

	}
}
