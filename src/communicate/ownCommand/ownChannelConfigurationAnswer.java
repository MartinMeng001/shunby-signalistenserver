package communicate.ownCommand;

import communicate.ownCommand.ownCommandBase.ownCommandType;
import communicate.ownCommand.ownCommandBase.ownOperationObject;

public class ownChannelConfigurationAnswer extends ownCommandAnswerBase {

	public ownChannelConfigurationAnswer( byte[] deviceResultBuffer) {
		super( ownCommandType.IndexOf(deviceResultBuffer[0] ), ownOperationObject.ChannelConfiguration, deviceResultBuffer);

	}
	public String getErrorMessage() {

		if ( this.objType == ownCommandType.SetUpAnswer )
		{
			switch ( this.devBuffer[2] )
			{
				case 0 : return "";
				case 1 : return "设置失败。";
				default : return "未知错误。";
			}
		} 
		else 
		{
			return "";
		}

	}
}
