 package communicate.ownCommand;
 
 import java.util.Vector;

import communicate.ownCommand.ownControlSchemeConfigurationEntry.ownControlSchemeControlMode;
 
 public class ownDailyPlanEntry extends ownCommandEntry
 {
   public int PlanNo;
   public Vector<ownTimeInterval> TimeIntervals = new Vector();
 
   public ownDailyPlanEntry(byte[] deviceResultBuffer)
   {
     super(ownCommandBase.ownCommandType.IndexOf(deviceResultBuffer[0]), ownCommandBase.ownOperationObject.DailyPlan, deviceResultBuffer);
   }
 
   public ownDailyPlanEntry() {
     this(new byte[] { (byte)ownCommandBase.ownCommandType.SetUpRequest.getIndex() });
   }
 
   public int TimeIntervalCount() {
     return this.TimeIntervals.size();
   }
 
   public ownTimeInterval NewTimeInterval()
   {
     return new ownTimeInterval();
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
         return "日计划不存在。";
       }return "未知错误。";
     }
 
     return "";
   }
 
   public static enum ownDailayControlSchemeControlMode
   {
     Timing(1), Sensing(2), LineCoordination(3), RegionalCoordination(4), AdaptiveControl(5), 
     Close(6), YellowFlash(7), None(0), LineCoordinationInduction(8);
 
     private int idx;
 
     private ownDailayControlSchemeControlMode(int Index) {
       this.idx = Index;
     }
 
     public void setIndex(int Index) {
       this.idx = Index;
     }
 
     public int getIndex() {
       return this.idx;
     }
 
     public static ownDailayControlSchemeControlMode IndexOf(int Index) throws Exception {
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
       return None;
     }
     public static int ControlMode2SchemeMode(int index) throws Exception {
    	 if(index==8) return 6;
    	 if(index==6 || index==7) return 0;
    	 return index;
     }
     public static String ControlModeString(int index) throws Exception{
         switch (index) {
         case 1:
           return "定时";
         case 2:
           return "感应";
         case 3:
           return "绿波带";
         case 4:
           return "区域协调";
         case 5:
           return "自适应控制";
         case 6:
           return "灭灯";
         case 7:
           return "黄闪";
         case 8:
           return "线协调感应";
         }
         return "未知";
     }
   }
 
   public class ownTimeInterval
   {
     public int StartHour;
     public int StartMinute;
     public ownDailyPlanEntry.ownDailayControlSchemeControlMode ControlMode;
     public int PlanNo;
 
     public ownTimeInterval()
     {
     }
   }
 }
