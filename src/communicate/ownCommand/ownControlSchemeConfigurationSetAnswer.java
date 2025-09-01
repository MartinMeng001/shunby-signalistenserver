package communicate.ownCommand;

import communicate.ownCommand.ownCommandBase.ownCommandType;
import communicate.ownCommand.ownCommandBase.ownOperationObject;

public class ownControlSchemeConfigurationSetAnswer extends ownCommandAnswerBase {

	public ownControlSchemeConfigurationSetAnswer( byte[] deviceResultBuffer) {
		super( ownCommandType.IndexOf( deviceResultBuffer[0] ), ownOperationObject.ControlSchemeConfiguration, deviceResultBuffer);

	}

	public int NewSchemeNo() { return (int)this.getDevBuffer()[3]; }
	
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
		else if ( this.objType == ownCommandType.DeleteOperation )
		{
			switch ( this.devBuffer[2] )
			{
				case 0 : return "";
				case 1 : return "消息长度错误。";
				case 2 : return "超出范围。";
				case 3 : return "控制模式错误。";
				default : return "未知错误。";
			}
		}
		else 
		{
			return "";
		}
	}
}
