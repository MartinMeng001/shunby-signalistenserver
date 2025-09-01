package communicate.ownCommand;

import communicate.ownCommand.ownCommandBase.ownCommandType;
import communicate.ownCommand.ownCommandBase.ownOperationObject;

public class ownHandheldRemoteControlAnswer extends ownCommandAnswerBase{

	public ownHandheldRemoteControlAnswer( byte[] deviceResultBuffer) {
		super( ownCommandType.IndexOf(deviceResultBuffer[0] ), ownOperationObject.HandheldRemoteControl, deviceResultBuffer);

	}

	
	public String getErrorMessage() {

		if ( this.objType == ownCommandType.SetUpAnswer )
		{
			switch ( this.devBuffer[2] )
			{
				case 0 : return "";				
				case 1 : return "不允许执行。";			
				case 2 : return "长度错误。";	
				case 3 : return "出道口数据错误。";
				case 4 : return "请求放行方向有误。";
				case 5 : return "没有合适的相位。";
				case 6 : return "无需优先控制。";
				case 7 : return "优先级有误。";
				default : return "未知错误。";
			}
		}
		else { return ""; }

	}

	
	
}

