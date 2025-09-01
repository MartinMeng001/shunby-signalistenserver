 package communicate.ownCommand;
 
 import communicate.smpCommunicate.ownSignal;
 import java.net.DatagramPacket;
import java.util.Vector;
 
 public class ownCmdDailyPlan extends ownCommandBase
 {
   private int queryPlanNo;
   private int delIndex;
 
   private ownCmdDailyPlan(ownCommandBase.ownCommandType CommandType, ownCommandBase.ownOperationObject OperationObject)
   {
     super(CommandType, ownCommandBase.ownOperationObject.DailyPlan);
   }
 
   public ownCmdDailyPlan(ownCommandBase.ownCommandType CommandType) {
     super(CommandType, ownCommandBase.ownOperationObject.DailyPlan);
   }
 
   public ownDailyPlanEntry getValue(ownCommunicateCore core, ownSignal signal, int PlanNo)
     throws Exception
   {
     this.queryPlanNo = PlanNo;
     return (ownDailyPlanEntry)super.getValue(core, signal);
   }
 
   public ownDailyPlanSetAnswer setValue(ownCommunicateCore core, ownSignal signal, ownDailyPlanEntry Entry) throws Exception
   {
     return (ownDailyPlanSetAnswer)super.setValue(core, signal, Entry);
   }
   
   public ownDailyPlanSetAnswer deleteValue(ownCommunicateCore core, ownSignal signal, int Index) throws Exception
   {
     this.delIndex = Index;
     return (ownDailyPlanSetAnswer)super.deleteValue(core, signal);
   }
 
   protected byte[] BuildCommandPackage() throws Exception
   {
     if (this.cmdType == ownCommandBase.ownCommandType.InquireRequest)
     {
       return new byte[] { 
         (byte)getCommandType().getIndex(), 
         (byte)getOperationObject().getIndex(), 
         (byte)this.queryPlanNo };
     }
 
     if (this.cmdType == ownCommandBase.ownCommandType.SetUpRequest)
     {
       ownDailyPlanEntry entry = (ownDailyPlanEntry)this.downloadEntry;
       Vector<Integer> buffer = new Vector<Integer>();
 
       buffer.add(Integer.valueOf(getCommandType().getIndex()));
       buffer.add(Integer.valueOf(getOperationObject().getIndex()));
       buffer.add(Integer.valueOf(entry.PlanNo));
       buffer.add(Integer.valueOf(entry.TimeIntervalCount()));
       for (int t = 0; t < entry.TimeIntervalCount(); t++)
       {
         ownDailyPlanEntry.ownTimeInterval item = (ownDailyPlanEntry.ownTimeInterval)entry.TimeIntervals.elementAt(t);
 
         buffer.add(Integer.valueOf(item.StartHour));
         buffer.add(Integer.valueOf(item.StartMinute));
         buffer.add(Integer.valueOf(item.ControlMode.getIndex()));
         buffer.add(Integer.valueOf(item.PlanNo));
       }
 
       return ConvertToByteArray(buffer);
     }
     
     if (this.cmdType == ownCommandBase.ownCommandType.DeleteOperation)
     {
       byte[] idx = ownCommandBase.intToByteArray(this.delIndex, 1);
       //byte[] cnt = ownCommandBase.intToByteArray(this.queryCount, 2);
       return new byte[] { 
         (byte)getCommandType().getIndex(), 
         (byte)getOperationObject().getIndex(), 
         idx[0] };
     }
 
     return super.BuildCommandPackage();
   }
 
   protected ownCommandEntry BuildResult(DatagramPacket receivePacket)
     throws Exception
   {
     if (this.cmdType == ownCommandBase.ownCommandType.InquireRequest)
     {
       byte[] tmp = GetResultData(receivePacket);
       ownDailyPlanEntry ret = new ownDailyPlanEntry(tmp);
 
       if (ret.objType == ownCommandBase.ownCommandType.InquireSucceedAnswer)
       {
         ret.PlanNo = (tmp[2] & 0xFF);
         int i = 4;
         while (i < tmp.length)
         {
           ownDailyPlanEntry.ownTimeInterval t = ret.NewTimeInterval();
 
           t.StartHour = (tmp[i] & 0xFF);
           t.StartMinute = (tmp[(i + 1)] & 0xFF);
           t.ControlMode = ownDailyPlanEntry.ownDailayControlSchemeControlMode.IndexOf(tmp[(i + 2)] & 0xFF);
           t.PlanNo = (tmp[(i + 3)] & 0xFF);
 
           ret.TimeIntervals.add(t);
           i += 4;
         }
 
         return ret;
       }
 
       return ret;
     }
     if (this.cmdType == ownCommandBase.ownCommandType.SetUpRequest)
     {
       return new ownDailyPlanSetAnswer(GetResultData(receivePacket));
     }
     if (this.cmdType == ownCommandBase.ownCommandType.DeleteOperation) {
         return new ownDailyPlanSetAnswer(GetResultData(receivePacket));
       }
     return super.BuildResult(receivePacket);
   }
 }

