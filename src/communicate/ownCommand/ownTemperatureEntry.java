package communicate.ownCommand;

public class ownTemperatureEntry extends ownCommandEntry
{
  public double TemperatureValue;
  public double HumidityValue;
  public double OutTemperatureValue;

  public ownTemperatureEntry(byte[] deviceResultBuffer)
  {
    super(ownCommandBase.ownCommandType.IndexOf(deviceResultBuffer[0]), ownCommandBase.ownOperationObject.Temperature, deviceResultBuffer);
  }

  public String getErrorMessage()
  {
    if (this.objType == ownCommandBase.ownCommandType.InquireErrorAnswer) {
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
