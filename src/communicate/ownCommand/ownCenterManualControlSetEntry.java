package communicate.ownCommand;

public class ownCenterManualControlSetEntry extends ownCommandEntry
{
  public boolean StopCenterManualControl;
  public ownCenterManualControlInstruction Instruction;

  public ownCenterManualControlSetEntry()
  {
    super(ownCommandBase.ownCommandType.SetUpRequest, ownCommandBase.ownOperationObject.CenterManualControl, new byte[0]);
  }

  public static enum ownCenterManualControlInstruction
  {
    Red(1), YellowFlash(2), Manual(4), Step(8), TrueStep(12), Close(16);

    private int idx;

    private ownCenterManualControlInstruction(int Index)
    {
      this.idx = Index;
    }
    public void setIndex(int Index) {
      this.idx = Index; } 
    public int getIndex() { return this.idx; }

    public static ownCenterManualControlInstruction IndexOf(int Index)
    {
      switch (Index) {
      case 1:
        return Red;
      case 2:
        return YellowFlash;
      case 4:
        return Manual;
      case 8:
        return Step;
      case 12:
        return TrueStep;
      case 3:
      case 5:
      case 6:
      case 7:
      case 9:
      case 10:
      case 11: } return Close;
    }
  }
}

