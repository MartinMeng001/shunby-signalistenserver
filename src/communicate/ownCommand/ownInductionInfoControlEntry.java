package communicate.ownCommand;

public class ownInductionInfoControlEntry extends ownCommandEntry
{
	public int InductionInfoNO;
	public int tguidanceTemplateNO;
	public int tguidanceScreenNO;

  public ownInductionInfoControlEntry(byte[] deviceResultBuffer)
  {
    super(ownCommandBase.ownCommandType.IndexOf(deviceResultBuffer[0]), ownCommandBase.ownOperationObject.InductionInfoControl, deviceResultBuffer);
  }

  public ownInductionInfoControlEntry() {
    this(new byte[] { (byte)ownCommandBase.ownCommandType.SetUpRequest.getIndex() });
  }

  public String getErrorMessage()
  {
    if (this.objType == ownCommandBase.ownCommandType.InquireErrorAnswer)
    {
      switch (this.devBuffer[2]) {
      case 0:
        return "";
      case 1:
        return "消息长度错误。";
      }return "未知错误。";
    }

    return "";
  }
}
