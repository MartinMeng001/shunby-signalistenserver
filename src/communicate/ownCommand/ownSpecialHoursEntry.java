 package communicate.ownCommand;
 
 public class ownSpecialHoursEntry extends ownCommandEntry
 {
   public boolean SpecialEnable;
   public int SpecialHoursNo;
   public int StartYear;
   public int StartMonth;
   public int StartDay;
   public int StartHour;
   public int StartMinute;
   public int EndYear;
   public int EndMonth;
   public int EndDay;
   public int EndHour;
   public int EndMinute;
   public ownHoursControlMode HoursControlMode;
   public int SchemeNo;
 
   public ownSpecialHoursEntry(byte[] deviceResultBuffer)
   {
     super(ownCommandBase.ownCommandType.IndexOf(deviceResultBuffer[0]), ownCommandBase.ownOperationObject.SpecialHours, deviceResultBuffer);
   }
 
   public ownSpecialHoursEntry() {
     this(new byte[] { (byte)ownCommandBase.ownCommandType.SetUpRequest.getIndex() });
   }
 
   public String getErrorMessage()
   {
     if (this.objType == ownCommandBase.ownCommandType.InquireErrorAnswer) {
       switch (this.devBuffer[2]) {
       case 0:
         return "";
       case 1:
         return "消息长度错误。";
       case 2:
         return "特殊时段不存在。";
       }
       return "未知错误。";
     }
 
     return "";
   }
 
   public static enum ownHoursControlMode
   {
     Timing(1), Sensing(2), LineCoordination(3), RegionalCoordination(4), AdaptiveControl(
       5),  Close(6), YellowFlash(7), LineCoordinationInduction(8);
 
     private int idx;
 
     private ownHoursControlMode(int Index) { this.idx = Index; }
 
     public void setIndex(int Index)
     {
       this.idx = Index;
     }
 
     public int getIndex() {
       return this.idx;
     }
 
     public static ownHoursControlMode IndexOf(int Index) throws Exception {
       switch (Index) {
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
       case 6:
         return Close;
       case 7:
         return YellowFlash;
       case 8:
         return LineCoordinationInduction;
       }
 
       return Timing;
     }
   }
 }

