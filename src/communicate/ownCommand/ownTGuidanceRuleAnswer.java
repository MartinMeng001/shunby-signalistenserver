package communicate.ownCommand;

import communicate.ownCommand.ownCommandBase.ownCommandType;
import communicate.ownCommand.ownCommandBase.ownOperationObject;


public class ownTGuidanceRuleAnswer  extends ownCommandAnswerBase {

	public ownTGuidanceRuleAnswer( byte[] deviceResultBuffer ) {
		super( ownCommandType.IndexOf(deviceResultBuffer[0]), ownOperationObject.TGuidanceRule, deviceResultBuffer);
	}

	public String getErrorMessage() {

		if ( this.objType == ownCommandType.SetUpAnswer )
		{
			switch ( this.devBuffer[2] )
			{
				case 0 : return "";
				case 1 : return "消息长度错误。";
				case 2 : return "编号不存在。";
				case 3 : return "规则已满，不能新增。 ";
				case 4 : return "诱导信息编号不存在。 ";
				case 5 : return "诱导模板不存在。 ";
				case 6 : return "诱导屏编号不存在。 ";
				default :  return "未知错误。";
			}
		}
		else if ( this.objType == ownCommandType.DeleteAnswer )
		{
			switch ( this.devBuffer[2] )
			{
				case 0 : return "";
				case 1 : return "消息长度错误。";
				case 2 : return "诱导规则不存在。";
				default : return "未知错误。";
			}
		}
		else
		{
			return "";
		}
	}
}