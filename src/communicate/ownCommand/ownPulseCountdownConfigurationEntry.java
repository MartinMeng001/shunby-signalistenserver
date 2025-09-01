 package communicate.ownCommand;
 
 import java.util.Vector;
 
 public class ownPulseCountdownConfigurationEntry extends ownCommandEntry
 {
   public boolean enablePulseCountdown;
   public int CountdownSecond;
   public int PulseWidth;
   public Vector<PulseCountdownItemEntry> CountdownItems = new Vector();
 
   public ownPulseCountdownConfigurationEntry(byte[] deviceResultBuffer)
   {
     super(ownCommandBase.ownCommandType.IndexOf(deviceResultBuffer[0]), ownCommandBase.ownOperationObject.PulseCountdownConfiguration, deviceResultBuffer);
   }
 
   public ownPulseCountdownConfigurationEntry() {
     this(new byte[] { (byte)ownCommandBase.ownCommandType.SetUpRequest.getIndex() });
   }
 
   public PulseCountdownItemEntry NewItem()
   {
     return new PulseCountdownItemEntry();
   }
   public int CountdownItemsCount() {
     return this.CountdownItems.size();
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
 
   public static enum CrossDirection {
     North(1, "北"), 
     East(2, "东"), 
     South(3, "南"), 
     West(4, "西");
 
     private int idx;
     private String name;
 
     private CrossDirection(int Index, String Name) { this.idx = Index;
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
 
     public static CrossDirection IndexOf(int Index) {
       switch (Index) {
       case 1:
         return North;
       case 2:
         return East;
       case 3:
         return South;
       case 4:
         return West;
       }
       return North; }  } 
   public class PulseCountdownItemEntry { public int CountdownNo;
     public ownPulseCountdownConfigurationEntry.CrossDirection _CrossDirection;
     public ownPulseCountdownConfigurationEntry.TravelDirection _TravelDirection;
     public int LightNo;
 
     public PulseCountdownItemEntry() {  }  } 
   public static enum TravelDirection { Straight(1, "直行"), 
     Left(2, "左转"), 
     Pedestrian(3, "行人");
 
     private int idx;
     private String name;
 
     private TravelDirection(int Index, String Name) { this.idx = Index;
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
 
     public static TravelDirection IndexOf(int Index) {
       switch (Index) {
       case 1:
         return Straight;
       case 2:
         return Left;
       case 3:
         return Pedestrian;
       }
       return Straight;
     }
   }
 }
