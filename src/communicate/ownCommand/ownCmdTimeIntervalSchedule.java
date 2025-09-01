 package communicate.ownCommand;
 
 import communicate.smpCommunicate.ownSignal;
 import java.net.DatagramPacket;
 import java.util.Vector;
 
 public class ownCmdTimeIntervalSchedule extends ownCommandBase
 {
   private int scheduleNo;
   private ownTimeIntervalScheduleEntry.ownScheduleType scheduleType;
 
   private ownCmdTimeIntervalSchedule(ownCommandBase.ownCommandType CommandType, ownCommandBase.ownOperationObject OperationObject)
   {
     super(CommandType, ownCommandBase.ownOperationObject.TimeIntervalSchedule);
   }
 
   public ownCmdTimeIntervalSchedule(ownCommandBase.ownCommandType CommandType) {
     super(CommandType, ownCommandBase.ownOperationObject.TimeIntervalSchedule);
   }
 
   public ownTimeIntervalScheduleEntry getValue(ownCommunicateCore core, ownSignal signal, int ScheduleNo, ownTimeIntervalScheduleEntry.ownScheduleType ScheduleType)
     throws Exception
   {
     this.scheduleNo = ScheduleNo;
     this.scheduleType = ScheduleType;
     return (ownTimeIntervalScheduleEntry)super.getValue(core, signal);
   }
 
   public ownTimeIntervalScheduleSetAnswer setValue(ownCommunicateCore core, ownSignal signal, ownTimeIntervalScheduleEntry Entry) throws Exception {
     return (ownTimeIntervalScheduleSetAnswer)super.setValue(core, signal, Entry);
   }
 
   public ownTimeIntervalScheduleSetAnswer deleteValue(ownCommunicateCore core, ownSignal signal, int ScheduleNo) throws Exception {
     this.scheduleNo = ScheduleNo;
     return (ownTimeIntervalScheduleSetAnswer)super.deleteValue(core, signal);
   }
 
   protected byte[] BuildCommandPackage() throws Exception {
     if (this.cmdType == ownCommandBase.ownCommandType.InquireRequest) {
       int tmp = this.scheduleNo;
       if (this.scheduleType != ownTimeIntervalScheduleEntry.ownScheduleType.Holiday) {
         tmp |= 128;
       }
 
       return new byte[] { 
         (byte)ownCommandBase.ownCommandType.InquireRequest.getIndex(), 
         (byte)getOperationObject().getIndex(), 
         (byte)tmp };
     }
 
     if (this.cmdType == ownCommandBase.ownCommandType.SetUpRequest) {
       ownTimeIntervalScheduleEntry entry = (ownTimeIntervalScheduleEntry)this.downloadEntry;
       Vector buffer = new Vector();
 
       buffer.add(Integer.valueOf(ownCommandBase.ownCommandType.SetUpRequest.getIndex()));
       buffer.add(Integer.valueOf(getOperationObject().getIndex()));
 
       ownTimeIntervalScheduleEntry.ownTimeIntervalSchedule hs = (ownTimeIntervalScheduleEntry.ownTimeIntervalSchedule)entry.Schedules.elementAt(0);
 
       int tmp = hs.ScheduleNo;
       ownTimeIntervalScheduleEntry.ownScheduleType oST = entry.ScheduleType;
       if (oST != ownTimeIntervalScheduleEntry.ownScheduleType.Holiday) {
         tmp |= 128;
       }
       buffer.add(Integer.valueOf(tmp));
 
       buffer.add(Integer.valueOf(intToByteArray(hs.StartYear, 2)[0]));
       buffer.add(Integer.valueOf(intToByteArray(hs.StartYear, 2)[1]));
 
       buffer.add(Integer.valueOf(hs.StartMonth));
       buffer.add(Integer.valueOf(hs.StartDay));
       buffer.add(Integer.valueOf(intToByteArray(hs.EndYear, 2)[0]));
       buffer.add(Integer.valueOf(intToByteArray(hs.EndYear, 2)[1]));
       buffer.add(Integer.valueOf(hs.EndMonth));
       buffer.add(Integer.valueOf(hs.EndDay));
       buffer.add(Integer.valueOf(hs.DailyPlanNo));
 
       return ConvertToByteArray(buffer);
     }if (this.cmdType == ownCommandBase.ownCommandType.DeleteOperation) {
       return new byte[] { 
         (byte)ownCommandBase.ownCommandType.DeleteOperation.getIndex(), 
         (byte)getOperationObject().getIndex(), 
         (byte)this.scheduleNo };
     }
 
     return super.BuildCommandPackage();
   }
 
   protected ownCommandEntry BuildResult(DatagramPacket receivePacket) throws Exception
   {
     if (this.cmdType == ownCommandBase.ownCommandType.InquireRequest) {
       byte[] tmp = GetResultData(receivePacket);
       ownTimeIntervalScheduleEntry ret = new ownTimeIntervalScheduleEntry(tmp);
       ownTimeIntervalScheduleEntry.ownScheduleType tType = ownTimeIntervalScheduleEntry.ownScheduleType.IndexOf((tmp[2] & 0x80) >>> 7);
       ret.ScheduleType = tType;
       if (ret.objType == ownCommandBase.ownCommandType.InquireSucceedAnswer) {
         int i = 3;
         while (i < tmp.length) {
           ownTimeIntervalScheduleEntry.ownTimeIntervalSchedule p = ret.NewTimeIntervalSchedule();
 
           p.ScheduleNo = (tmp[i] & 0xFF);
           p.StartYear = byteArrayToInt(new byte[] { (byte)(tmp[(i + 1)] & 0xFF), (byte)(tmp[(i + 2)] & 0xFF) });
           p.StartMonth = (tmp[(i + 3)] & 0xFF);
           p.StartDay = (tmp[(i + 4)] & 0xFF);
           p.EndYear = byteArrayToInt(new byte[] { (byte)(tmp[(i + 5)] & 0xFF), (byte)(tmp[(i + 6)] & 0xFF) });
           p.EndMonth = (tmp[(i + 7)] & 0xFF);
           p.EndDay = (tmp[(i + 8)] & 0xFF);
           p.DailyPlanNo = (tmp[(i + 9)] & 0xFF);
 
           ret.Schedules.add(p);
           i += 10;
         }
 
         return ret;
       }
 
       return ret;
     }if ((this.cmdType == ownCommandBase.ownCommandType.SetUpRequest) || (this.cmdType == ownCommandBase.ownCommandType.DeleteOperation)) {
       return new ownTimeIntervalScheduleSetAnswer(GetResultData(receivePacket));
     }
     return super.BuildResult(receivePacket);
   }
 }
