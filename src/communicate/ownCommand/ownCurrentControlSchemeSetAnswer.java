package communicate.ownCommand;

import communicate.ownCommand.ownCommandBase.ownCommandType;
import communicate.ownCommand.ownCommandBase.ownOperationObject;

public class ownCurrentControlSchemeSetAnswer extends ownCommandAnswerBase {

	public ownCurrentControlSchemeSetAnswer( byte[] deviceResultBuffer) {
		super( ownCommandType.IndexOf(deviceResultBuffer[0] ), ownOperationObject.CurrentControlScheme, deviceResultBuffer);

	}
	
	public String getErrorMessage() {

		if ( this.objType == ownCommandType.SetUpAnswer )
		{
			switch ( this.devBuffer[2] )
			{
				case 0 : return "";
				case 1 : return "消息长度错误。";
				case 2 : return "设置的控制模式不支持。";
				case 3 : return "设置的控制方案不支持。";
				case 4 : return "不允许执行。";
				default : return "未知错误。";
			}
		}
		else { return ""; }

	}
}
