package communicate.ownCommand;

import communicate.ownCommand.ownCommandBase.ownCommandType;
import communicate.ownCommand.ownCommandBase.ownOperationObject;

public class ownSpecialHoursAnswer extends ownCommandAnswerBase {

	public ownSpecialHoursAnswer( byte[] deviceResultBuffer) {
		super( ownCommandType.IndexOf( deviceResultBuffer[0] ), ownOperationObject.SpecialHours, deviceResultBuffer);

	}

	public int NewSpecialHoursNo() { return (int)this.getDevBuffer()[2]; }
	
	public String getErrorMessage() {

		if ( this.objType == ownCommandType.SetUpAnswer )
		{
			switch ( this.devBuffer[2] )
			{
				case 0 : return "";
				case 1 : return "消息长度错误。";
				case 2 : return "设置特殊时段不存在。";
				case 3 : return "收到新增特殊是短消息，但当前的日计划已达最大值。";
				case 4 : return "特殊时段不能为0。";
				default : return "未知错误。";
			}
		}
		else if ( this.objType == ownCommandType.DeleteOperation )
		{
			switch ( this.devBuffer[2] )
			{
				case 0 : return "";
				case 1 : return "消息长度错误。";
				case 2 : return "特殊时段不存在。";				
				default : return "未知错误。";
			}
		}
		else 
		{
			return "";
		}
	}
}

