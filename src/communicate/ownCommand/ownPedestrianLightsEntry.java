package communicate.ownCommand;

public class ownPedestrianLightsEntry extends ownCommandEntry
{
  public DetectePedestrianDirection DetecteChanel1;
  public DetectePedestrianDirection DetecteChanel2;
  public DetectePedestrianDirection DetecteChanel3;
  public DetectePedestrianDirection DetecteChanel4;

  public ownPedestrianLightsEntry(byte[] deviceResultBuffer)
  {
    super(ownCommandBase.ownCommandType.IndexOf(deviceResultBuffer[0]), ownCommandBase.ownOperationObject.PedestrianLights, deviceResultBuffer);
  }

  public ownPedestrianLightsEntry() {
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

  public static enum DetectePedestrianDirection {
    DetecteNorthPedestrian(1, "检测北行人"), 
    DetecteEastPedestrian(2, "检测东行人"), 
    DetecteSouthPedestrian(3, "检测东行人"), 
    DetecteWestPedestrian(4, "检测西行人"), 
    Cancel(0, "");

    private int idx;
    private String name;

    private DetectePedestrianDirection(int Index, String Name) { this.idx = Index;
      this.name = Name; }

    public void setIndex(int Index)
    {
      this.idx = Index;
    }

    public int getIndex() {
      return this.idx;
    }

    public void setName(String Name) {
      this.name = Name;
    }

    public String getName() {
      return this.name;
    }

    public static DetectePedestrianDirection IndexOf(int Index) {
      switch (Index) {
      case 1:
        return DetecteNorthPedestrian;
      case 2:
        return DetecteWestPedestrian;
      case 3:
        return DetecteSouthPedestrian;
      case 4:
        return DetecteWestPedestrian;
      }
      return Cancel;
    }
  }
}

