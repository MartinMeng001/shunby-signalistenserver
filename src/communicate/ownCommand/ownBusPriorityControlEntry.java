 package communicate.ownCommand;
 
 import java.util.Vector;
 
 public class ownBusPriorityControlEntry extends ownCommandEntry
 {
   public Vector<ownBusPriorityControlItemEntry> BusLines = new Vector();
 
   public ownBusPriorityControlEntry(byte[] deviceResultBuffer)
   {
     super(ownCommandBase.ownCommandType.IndexOf(deviceResultBuffer[0]), ownCommandBase.ownOperationObject.BusPriorityControl, deviceResultBuffer);
   }
 
   public ownBusPriorityControlEntry() {
     this(new byte[] { (byte)ownCommandBase.ownCommandType.SetUpRequest.getIndex() });
   }
 
   public ownBusPriorityControlItemEntry NewItem()
   {
     return new ownBusPriorityControlItemEntry();
   }
   public int BusLineCount() {
     return this.BusLines.size();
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
       case 2:
         return "公交路线ID不存在。";
       }return "未知错误。";
     }
 
     return "";
   }
 
   public class ownBusPriorityControlItemEntry
   {
     public int BusLineID;
     public int Priority;
     public boolean Enabled;
     public ownBusPriorityControlEntry.ownCrossingReleaseDirection UpstreamDirection;
     public ownBusPriorityControlEntry.ownCrossingReleaseDirection DownsttreamDirection;
     public int Step;
     public int Frequency;
     public int Speed;
     public int SwitchingDistance;
     public int UpDistanceFromUpSite;
     public int DownDistanceFromUpSite;
     public int ReturnPhaseMinGreenTime;
     public boolean DeductionSamePassageWithPriorityPassage;
     public int tyPhase;
     public int zyPhase;
     public int crPhase;
     public int zdPhase;
 
     public int getzyPhaseData()
     {
    	 int ret=0;
    	 if(zyPhase>128) ret=zyPhase-128;
    	 return ret;
     }
     public int getcrPhaseData()
     {
    	 int ret=0;
    	 if(crPhase>128) ret=crPhase-128;
    	 return ret;
     }
     public int getzdPhaseData()
     {
    	 int ret=0;
    	 if(zdPhase>128) ret=zdPhase-128;
    	 return ret;
     }
     public ownBusPriorityControlItemEntry()
     {
     }
   }
 
   public static enum ownCrossingReleaseDirection
   {
     NorthStraight(1, "北直行"), 
     NorthTurnLeft(2, "北左转"), 
     NorthTurnRight(3, "北右转"), 
     NorthTurnRound(4, "北调头"), 
     EastStraight(5, "东直行"), 
     EastTurnLeft(6, "东左转"), 
     EastTurnRight(7, "东右转"), 
     EastTurnRound(8, "东调头"), 
     SouthStraight(9, "南直行"), 
     SouthTurnLeft(10, "南左转"), 
     SouthTurnRight(11, "南右转"), 
     SouthTurnRound(12, "南调头"), 
     WestStraight(13, "西直行"), 
     WestTurnLeft(14, "西左转"), 
     WestTurnRight(15, "西右转"), 
     WestTurnRound(16, "西调头"), 
     Cancel(0, "");
 
     private int idx;
     private String name;
 
     private ownCrossingReleaseDirection(int Index, String Name) { this.idx = Index;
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
 
     public static ownCrossingReleaseDirection IndexOf(int Index) {
       switch (Index) {
       case 1:
         return NorthStraight;
       case 2:
         return NorthTurnLeft;
       case 3:
         return NorthTurnRight;
       case 4:
         return NorthTurnRound;
       case 5:
         return EastStraight;
       case 6:
         return EastTurnLeft;
       case 7:
         return EastTurnRight;
       case 8:
         return EastTurnRound;
       case 9:
         return SouthStraight;
       case 10:
         return SouthTurnLeft;
       case 11:
         return SouthTurnRight;
       case 12:
         return SouthTurnRound;
       case 13:
         return WestStraight;
       case 14:
         return WestTurnLeft;
       case 15:
         return WestTurnRight;
       case 16:
         return WestTurnRound;
       }
       return Cancel;
     }
   }
 }
