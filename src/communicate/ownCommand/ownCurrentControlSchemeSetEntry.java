 package communicate.ownCommand;
 
 public class ownCurrentControlSchemeSetEntry extends ownCommandEntry
 {
   public ownControlSetMode ControlSetMode;
   public int ControlSchemeNo;
 
   public ownCurrentControlSchemeSetEntry(byte[] deviceResultBuffer)
   {
     super(ownCommandBase.ownCommandType.SetUpRequestNoAnswer, ownCommandBase.ownOperationObject.CurrentControlScheme, deviceResultBuffer);
   }
 
   public ownCurrentControlSchemeSetEntry()
   {
     this(new byte[] { (byte)ownCommandBase.ownCommandType.SetUpRequest.getIndex() });
   }
 
   public static enum ownControlSetMode
   {
     ExitScheme(0), 
     Timing(1), 
     Sensing(2), 
     LineCoordination(3), 
     RegionalCoordination(4), 
     AdaptiveControl(5), 
     BlackOutControl(6), 
     YellowFlashControl(7), 
 
     LineCoordinationInduction(8);
 
     public int _index;
 
     public int getIndex() { return this._index; } 
     public void setIndex(int index) { this._index = index; }
 
     private ownControlSetMode(int Index)
     {
       this._index = Index;
     }
 
     public static ownControlSetMode IndexOf(int Index)
     {
       switch (Index) {
       case 0:
         return ExitScheme;
       case 1:
         return Timing;
       case 2:
         return Sensing;
       case 3:
         return LineCoordination;
       case 4:
         return RegionalCoordination;
       case 5:
         return AdaptiveControl;
       case 8:
         return LineCoordinationInduction;
       case 6:
         return BlackOutControl;
       case 7: } return YellowFlashControl;
     }
   }
 }
