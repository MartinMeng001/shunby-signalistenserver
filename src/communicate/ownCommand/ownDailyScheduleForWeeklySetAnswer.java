package communicate.ownCommand;

import communicate.ownCommand.ownCommandBase.ownCommandType;
import communicate.ownCommand.ownCommandBase.ownOperationObject;

public class ownDailyScheduleForWeeklySetAnswer extends ownCommandAnswerBase {

	public ownDailyScheduleForWeeklySetAnswer( byte[] deviceResultBuffer) 
	{
		super( ownCommandType.IndexOf(deviceResultBuffer[0]), ownOperationObject.DailyScheduleForWeekly, deviceResultBuffer);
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
						case 1 : return "消息长度错误。";
						case 2 : return "设置的周日调度不存在。";
						case 3 : return "周日调度已达最大值，不允许新增。 ";
						default :  return "相位编号不存在。";
					}
			}
		}
		else
		{
			return "";
		}
	}

	
}
