package communicate.ownCommand;

import communicate.ownCommand.ownCommandBase.ownCommandType;
import communicate.ownCommand.ownCommandBase.ownOperationObject;


public class ownTGuidanceTemplateAnswer  extends ownCommandAnswerBase {

	public ownTGuidanceTemplateAnswer( byte[] deviceResultBuffer ) {
		super( ownCommandType.IndexOf(deviceResultBuffer[0]), ownOperationObject.TGuidanceTemplate, deviceResultBuffer);
	}

	public String getErrorMessage() {

		if ( this.objType == ownCommandType.SetUpAnswer )
		{
			switch ( this.devBuffer[2] )
			{
				case 0 : return "";
				case 1 : return "消息长度错误。";
				case 2 : return "编号不存在。";
				case 3 : return "模板已满，不能新增。 ";
				default :  return "未知错误。";
			}
		}
		else if ( this.objType == ownCommandType.DeleteAnswer )
		{
			switch ( this.devBuffer[2] )
			{
				case 0 : return "";
				case 1 : return "消息长度错误。";
				case 2 : return "诱导信息不存在。";
				default : return "未知错误。";
			}
		}
		else
		{
			return "";
		}
	}
}