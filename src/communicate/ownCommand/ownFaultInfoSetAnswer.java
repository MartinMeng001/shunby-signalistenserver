package communicate.ownCommand;

import communicate.ownCommand.ownCommandBase.ownCommandType;
import communicate.ownCommand.ownCommandBase.ownOperationObject;

public class ownFaultInfoSetAnswer extends ownCommandAnswerBase {

	public ownFaultInfoSetAnswer( byte[] deviceResultBuffer ) 
	{
		super( ownCommandType.IndexOf(deviceResultBuffer[0]), ownOperationObject.FaultInfo, deviceResultBuffer);
	}

	public String getErrorMessage() {

		if ( this.objType == ownCommandType.DeleteAnswer )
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
