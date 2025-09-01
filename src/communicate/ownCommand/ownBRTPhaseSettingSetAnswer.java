package communicate.ownCommand;

public class ownBRTPhaseSettingSetAnswer extends ownCommandAnswerBase
{
	public ownBRTPhaseSettingSetAnswer(byte[] deviceResultBuffer)
	{
		super(ownCommandBase.ownCommandType.IndexOf(deviceResultBuffer[0]), ownCommandBase.ownOperationObject.BRTPhaseSetting, deviceResultBuffer);
	}
	  
	public String getErrorMessage() 
	{
		if (this.objType == ownCommandBase.ownCommandType.SetUpAnswer)
		{
			switch (this.devBuffer[2]) 
			{
	       	case 0: return "";
	       	case 1: return "设置失败。";
			}
			return "未知错误。";
		}
		if (this.objType == ownCommandBase.ownCommandType.DeleteOperation)
		{
			switch (this.devBuffer[2]) 
			{
				case 0: return "";
			   	//case 1: return "消息长度错误。";
			   	//case 2: return "超出范围。";
			   	//case 3: return "控制模式错误。";
			}
			return "未知错误。";
		}
		return "";
	}
}
