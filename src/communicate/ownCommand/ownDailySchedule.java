 package communicate.ownCommand;
 
 public class ownDailySchedule extends ownCommandEntry
 {
   public int ScheduleNo;
   public WeekDay ScheduleWeekDay;
   public int WeekDayIndex;
   public int DailyPlanNo;
 
   private ownDailySchedule(byte[] deviceResultBuffer)
   {
     super(ownCommandBase.ownCommandType.IndexOf(deviceResultBuffer[0]), ownCommandBase.ownOperationObject.DailyScheduleForWeekly, deviceResultBuffer);
   }
   private boolean getBitValue(int Values, int BitIndex)
   {
  	 long target = Math.round(Math.pow(2.0D, BitIndex - 1));
  	 return (Values & target) == target;
   }
   public ownDailySchedule() {
     this(new byte[] { (byte)ownCommandBase.ownCommandType.SetUpRequest.getIndex() });
   }
   public boolean MondayOk(){return getBitValue(WeekDayIndex, 1);}
   public boolean TuesdayOk(){return getBitValue(WeekDayIndex, 2);}
   public boolean WednesdayOk(){return getBitValue(WeekDayIndex, 3);}
   public boolean ThursdayOk(){return getBitValue(WeekDayIndex, 4);}
   public boolean FridayOk(){return getBitValue(WeekDayIndex, 5);}
   public boolean SaturdayOk(){return getBitValue(WeekDayIndex, 6);}
   public boolean SundayOk(){return getBitValue(WeekDayIndex, 7);}
   public boolean WeekdayOk(){return this.WeekDayIndex>0?true:false;}
   public static enum WeekDay
   {
     Mon(1), Tues(2), Wed(4), Thur(8), Fri(16), Sat(32), Sun(64);
 
     private int idx;
 
     private WeekDay(int Index)
     {
       this.idx = Index;
     }

    

     public void setIndex(int Index) {
       this.idx = Index; } 
     public int getIndex() { return this.idx; }
 
     public static WeekDay IndexOf(int Index) throws Exception
     {
       switch (Index) {
       case 1:
         return Mon;
       case 2:
         return Tues;
       case 3:
         return Wed;
       case 4:
         return Thur;
       case 5:
         return Fri;
       case 6:
         return Sat;
       }return Sun;
     }
   }
 }
