package communicate.ownCommand;

import communicate.ownCommand.ownCommandBase.ownCommandType;
import communicate.ownCommand.ownCommandBase.ownOperationObject;

public class ownTimeIntervalScheduleSetAnswer extends ownCommandAnswerBase {

	public ownTimeIntervalScheduleSetAnswer( byte[] deviceResultBuffer ) {
		super( ownCommandType.IndexOf(deviceResultBuffer[0]), ownOperationObject.TimeIntervalSchedule, deviceResultBuffer);
	}

	public String getErrorMessage() {

		if ( this.objType == ownCommandType.SetUpAnswer )
		{
			switch ( this.devBuffer[2] )
			{
				case 0 : return "";
				case 1 : return "消息长度错误。";
				case 2 : return "设置的日期段调度不存在。";
				case 3 : return "收到新增日期段调度消息，但日期段调度已达最大值。 ";
				default :  return "未知错误。";
			}
		}
		else if ( this.objType == ownCommandType.DeleteAnswer )
		{
			switch ( this.devBuffer[2] )
			{
				case 0 : return "";
				case 1 : return "消息长度错误。";
				case 2 : return "超出范围。";
				default : return "未知错误。";
			}
		}
		else
		{
			return "";
		}
	}
}
