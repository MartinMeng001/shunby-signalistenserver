 package communicate.ownCommand;
 
 import java.util.Vector;
 
 public class ownPresetGreenLightPhaseEntry extends ownCommandEntry
 {
   public Vector<ownPresetGreenLightPhase> PresetPhase = new Vector();
 
   public ownPresetGreenLightPhaseEntry(byte[] deviceResultBuffer)
   {
     super(ownCommandBase.ownCommandType.IndexOf(deviceResultBuffer[0]), ownCommandBase.ownOperationObject.PresetGreenLigthPhase, deviceResultBuffer);
   }
 
   public ownPresetGreenLightPhaseEntry() {
     this(new byte[] { (byte)ownCommandBase.ownCommandType.SetUpRequest.getIndex() });
   }
 
   public int PhaseCount() {
     return this.PresetPhase.size();
   }
 
   public ownPresetGreenLightPhase NewPhase()
   {
     return new ownPresetGreenLightPhase();
   }
 
   public String getErrorMessage() {
     if (this.objType == ownCommandBase.ownCommandType.InquireErrorAnswer)
     {
       switch (this.devBuffer[2]) {
       case 0:
         return "";
       case 1:
         return "消息长度错误。";
       case 2:
         return "预设相位不存在。";
       case 3:
         return "超出范围。";
       }return "未知错误。";
     }
 
     return "";
   }
 
   public class ownPresetGreenLightPhase
   {
     public int PhaseNo;
     public ownLanePassage NorthOutputStatus = new ownLanePassage(0);
     public ownLanePassage EastOutputStatus = new ownLanePassage(0);
     public ownLanePassage SouthOutputStatus = new ownLanePassage(0);
     public ownLanePassage WestOutputStatus = new ownLanePassage(0);
     public ownLanePassage NorthOutputStatus2 = new ownLanePassage(0);
     public ownLanePassage EastOutputStatus2 = new ownLanePassage(0);
     public ownLanePassage SouthOutputStatus2 = new ownLanePassage(0);
     public ownLanePassage WestOutputStatus2 = new ownLanePassage(0);
 
     public ownPresetGreenLightPhase()
     {
     }
   }
 }
