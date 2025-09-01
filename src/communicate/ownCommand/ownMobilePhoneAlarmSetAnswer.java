package communicate.ownCommand;

public class ownMobilePhoneAlarmSetAnswer extends ownCommandAnswerBase
{
  public ownMobilePhoneAlarmSetAnswer(byte[] deviceResultBuffer)
  {
    super(ownCommandBase.ownCommandType.IndexOf(deviceResultBuffer[0]), ownCommandBase.ownOperationObject.MobilePhoneAlarm, deviceResultBuffer);
  }

  public String getErrorMessage()
  {
    if (this.objType == ownCommandBase.ownCommandType.SetUpAnswer)
    {
      switch (this.devBuffer[2]) {
      case 0:
        return "";
      case 1:
        return "长度有误。";
      case 2:
        return "超过已配置的最大编号。";
      case 3:
        return "增加时超过最大值。";
      }return "未知错误。";
    }

    if (this.objType == ownCommandBase.ownCommandType.DeleteOperation)
    {
      switch (this.devBuffer[2]) {
      case 0:
        return "";
      case 1:
        return "消息长度错误。";
      case 2:
        return "编号不存在。";
      }return "未知错误。";
    }

    return "";
  }
}
