package communicate.ownCommand;

public class ownAssignationPhaseControlEntry
{
  public boolean StopAssignationPhaseControl;
  public int PresetPhaseNo;
  public ownLanePassage EastLightGroup = new ownLanePassage(0);
  public ownLanePassage WestLightGroup = new ownLanePassage(0);
  public ownLanePassage SouthLightGroup = new ownLanePassage(0);
  public ownLanePassage NorthLightGroup = new ownLanePassage(0);
  public int PhaseMaxExecutionTime;
  public ownLanePassage EastLightGroup2 = new ownLanePassage(0);
  public ownLanePassage WestLightGroup2 = new ownLanePassage(0);
  public ownLanePassage SouthLightGroup2 = new ownLanePassage(0);
  public ownLanePassage NorthLightGroup2 = new ownLanePassage(0);
}
