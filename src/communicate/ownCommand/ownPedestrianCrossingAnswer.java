package communicate.ownCommand;

import communicate.ownCommand.ownCommandBase.ownCommandType;
import communicate.ownCommand.ownCommandBase.ownOperationObject;

public class ownPedestrianCrossingAnswer extends ownCommandAnswerBase {

	public ownPedestrianCrossingAnswer( byte[] deviceResultBuffer) {
		super( ownCommandType.IndexOf(deviceResultBuffer[0] ), ownOperationObject.PedestrianCrossing, deviceResultBuffer);

	}
	
	public String getErrorMessage() {

		if ( this.objType == ownCommandType.SetUpAnswer )
		{
			switch ( this.devBuffer[2] )
			{
				case 0 : return "";
				case 1 : return "长度有误。";
				case 2 : return "状态设置有误。";
				default : return "未知错误。";
			}
		}
		else { return ""; }

	}
}
