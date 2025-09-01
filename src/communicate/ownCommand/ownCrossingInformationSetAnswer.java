package communicate.ownCommand;

public class ownCrossingInformationSetAnswer extends ownCommandAnswerBase
{
  public ownCrossingInformationSetAnswer(byte[] deviceResultBuffer)
  {
    super(ownCommandBase.ownCommandType.IndexOf(deviceResultBuffer[0]), ownCommandBase.ownOperationObject.CrossingInformation, deviceResultBuffer);
  }

  public String getErrorMessage()
  {
    if (this.objType == ownCommandBase.ownCommandType.SetUpAnswer) {
      switch (this.devBuffer[2]) {
      case 0:
        return "";
      case 1:
        return "消息长度错误。";
      }
      return "未知错误。";
    }

    return "";
  }
}
