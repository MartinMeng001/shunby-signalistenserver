package communicate.ownCommand;

import communicate.ownCommand.ownCommandBase.ownCommandType;
import communicate.ownCommand.ownCommandBase.ownOperationObject;

public class ownCenterSecretControlSetAnswer extends ownCommandAnswerBase {

	public ownCenterSecretControlSetAnswer( byte[] deviceResultBuffer ) 
	{
		super( ownCommandType.IndexOf(deviceResultBuffer[0]), ownOperationObject.CenterSecretControl, deviceResultBuffer);
	}

	public String getErrorMessage() {

		if ( this.objType == ownCommandType.SetUpAnswer )
		{
			switch ( this.devBuffer[2] )
			{
				case 0 : return "";
				default : 
					switch ( this.devBuffer[3] )
					{
						case 1 : return "长度不对。";
						case 2 : return "修改的特勤路线不存在。";
						case 3 : return "设置的特勤路线数超过最大值。 ";
						case 4 : return "结束时间早于开始时间。";
						default :  return "相位编号不存在。";
					}
			}
		}
		else if ( this.objType == ownCommandType.DeleteAnswer )
		{
			switch ( this.devBuffer[2] )
			{
				case 0 : return "";
				case 1 : return "消息长度错误。";
				case 2 : return "超出故障信息范围。";
				default : return "未知错误。";
			}
		}
		else
		{
			return "";
		}
	}

	
}
