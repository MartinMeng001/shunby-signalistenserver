package communicate.ownCommand;

import communicate.ownCommand.ownCommandBase.ownCommandType;
import communicate.ownCommand.ownCommandBase.ownOperationObject;

public class ownDailyPlanSetAnswer extends ownCommandAnswerBase{

	public ownDailyPlanSetAnswer( byte[] deviceResultBuffer) 
	{
		super( ownCommandType.IndexOf(deviceResultBuffer[0]), ownOperationObject.DailyPlan, deviceResultBuffer);
	}
	
	public String getErrorMessage() {

		if ( this.objType == ownCommandType.SetUpAnswer )
		{
			switch ( this.devBuffer[2] )
			{
				case 0 : return "";
				case 1 : return "消息长度错误。";
				case 2 : return "设置日计划不存在。";
				case 3 : return "收到新增日计划消息，但当前的日计划已达最大值。 ";
				case 4 : return "时段数不能为 0。";
				default :  return "未知错误。";
			}
		}
		else
		{
			return "";
		}
	}

	

}
