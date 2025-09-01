package communicate.ownCommand;

import communicate.ownCommand.ownCommandBase.ownCommandType;
import communicate.ownCommand.ownCommandBase.ownOperationObject;

public class ownVoltageDetectionThresholdAnswer extends ownCommandAnswerBase {

	public ownVoltageDetectionThresholdAnswer( byte[] deviceResultBuffer) {
		super( ownCommandType.IndexOf( deviceResultBuffer[0] ), ownOperationObject.VoltageDetectionThreshold, deviceResultBuffer);
	}
	
	public String getErrorMessage() {

		if ( this.objType == ownCommandType.SetUpAnswer )
		{
			switch ( this.devBuffer[2] )
			{
				case 0 : return "";
				
				default : return "未知错误。";
			}
		}
		else 
		{
			return "";
		}
	}
}
