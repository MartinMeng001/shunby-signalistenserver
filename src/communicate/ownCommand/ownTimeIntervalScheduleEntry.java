 package communicate.ownCommand;
 
 import java.util.Vector;
 
 public class ownTimeIntervalScheduleEntry extends ownCommandEntry
 {
   public ownScheduleType ScheduleType;
   public Vector<ownTimeIntervalSchedule> Schedules = new Vector();
 
   public ownTimeIntervalScheduleEntry(byte[] deviceResultBuffer)
   {
     super(ownCommandBase.ownCommandType.IndexOf(deviceResultBuffer[0]), ownCommandBase.ownOperationObject.TimeIntervalSchedule, deviceResultBuffer);
   }
 
   public ownTimeIntervalScheduleEntry() {
     this(new byte[] { (byte)ownCommandBase.ownCommandType.SetUpRequest.getIndex() });
   }
 
   public int ScheduleCount()
   {
     return this.Schedules.size();
   }
 
   public ownTimeIntervalSchedule NewTimeIntervalSchedule() {
     return new ownTimeIntervalSchedule();
   }
 
   public int getScheduleCount() {
	   return (int)(this.devBuffer[2]&0x7F);
   }
   public String getErrorMessage() {
     if (this.objType == ownCommandBase.ownCommandType.InquireErrorAnswer) {
       switch (this.devBuffer[2]) {
       case 0:
         return "";
       case 1:
         return "消息长度错误。";
       case 2:
         return "查询的日期段调度不存。";
       }
       return "未知错误。";
     }
 
     return "";
   }
 
   public static enum ownScheduleType
   {
     Holiday(-1), Template(1);
 
     private int idx;
 
     private ownScheduleType(int Index) { this.idx = Index; }
 
     public void setIndex(int Index)
     {
       this.idx = Index;
     }
 
     public int getIndex() {
       return this.idx;
     }
 
     public static ownScheduleType IndexOf(int Index) {
       switch (Index) {
       case 1:
         return Holiday;
       }
       return Template;
     }
   }
 
   public class ownTimeIntervalSchedule
   {
     public int ScheduleNo;
     public int StartYear;
     public int StartMonth;
     public int StartDay;
     public int EndYear;
     public int EndMonth;
     public int EndDay;
     public int DailyPlanNo;
 
     public ownTimeIntervalSchedule()
     {
     }
   }
 }
