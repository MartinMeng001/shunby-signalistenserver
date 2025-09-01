 package communicate.ownCommand;
 
 import communicate.smpCommunicate.ownSignal;
 import java.net.DatagramPacket;
 import java.util.Vector;
 
 public class ownCmdControlPriority extends ownCommandBase
 {
   private ownCmdControlPriority(ownCommandBase.ownCommandType CommandType, ownCommandBase.ownOperationObject OperationObject)
   {
     super(CommandType, ownCommandBase.ownOperationObject.ControlPriority);
   }
 
   public ownCmdControlPriority(ownCommandBase.ownCommandType CommandType) {
     super(CommandType, ownCommandBase.ownOperationObject.ControlPriority);
   }
 
   public ownControlPriorityEntry getValue(ownCommunicateCore core, ownSignal signal)
     throws Exception
   {
     return (ownControlPriorityEntry)super.getValue(core, signal);
   }
 
   public ownControlPriorityAnswer setValue(ownCommunicateCore core, ownSignal signal, ownControlPriorityEntry Entry)
     throws Exception
   {
     return (ownControlPriorityAnswer)super.setValue(core, signal, Entry);
   }
 
   protected byte[] BuildCommandPackage() throws Exception
   {
     if (this.cmdType == ownCommandBase.ownCommandType.InquireRequest)
     {
       return new byte[] { 
         (byte)getCommandType().getIndex(), 
         (byte)getOperationObject().getIndex() };
     }
 
     if (this.cmdType == ownCommandBase.ownCommandType.SetUpRequest)
     {
       ownControlPriorityEntry entry = (ownControlPriorityEntry)this.downloadEntry;
       Vector buffer = new Vector();
       long tmp = 0L;
 
       buffer.add(Integer.valueOf(getCommandType().getIndex()));
       buffer.add(Integer.valueOf(getOperationObject().getIndex()));
 
       if (entry.ConfigurationHRCD) tmp |= Math.round(Math.pow(2.0D, 0.0D));
       if (entry.EnabledHRCD) tmp |= Math.round(Math.pow(2.0D, 1.0D));
 
       buffer.add(Integer.valueOf((int)tmp));
 
       buffer.add(Integer.valueOf(entry.Role1));
       buffer.add(Integer.valueOf(entry.Role2));
       buffer.add(Integer.valueOf(entry.Role3));
       buffer.add(Integer.valueOf(entry.Role4));
       buffer.add(Integer.valueOf(entry.Role5));
       buffer.add(Integer.valueOf(entry.Role6));
       buffer.add(Integer.valueOf(entry.Role7));
       buffer.add(Integer.valueOf(entry.Role8));
       buffer.add(Integer.valueOf(entry.Role9));
       buffer.add(Integer.valueOf(entry.Role10));
       buffer.add(Integer.valueOf(entry.Role11));
       buffer.add(Integer.valueOf(entry.Role12));
       buffer.add(Integer.valueOf(entry.Role13));
       buffer.add(Integer.valueOf(entry.Role14));
 
       return ConvertToByteArray(buffer);
     }
 
     return super.BuildCommandPackage();
   }
 
   protected ownCommandEntry BuildResult(DatagramPacket receivePacket)
     throws Exception
   {
     if (this.cmdType == ownCommandBase.ownCommandType.InquireRequest)
     {
       byte[] tmp = GetResultData(receivePacket);
       ownControlPriorityEntry ret = new ownControlPriorityEntry(tmp);
 
       if (ret.objType == ownCommandBase.ownCommandType.InquireSucceedAnswer)
       {
         int v = tmp[2] & 0xFF;
 
         ret.ConfigurationHRCD = ret.BitValue(v, 1);
         ret.EnabledHRCD = ret.BitValue(v, 2);
 
         ret.Role1 = (tmp[3] & 0xFF);
         ret.Role2 = (tmp[4] & 0xFF);
         ret.Role3 = (tmp[5] & 0xFF);
         ret.Role4 = (tmp[6] & 0xFF);
         ret.Role5 = (tmp[7] & 0xFF);
         ret.Role6 = (tmp[8] & 0xFF);
         ret.Role7 = (tmp[9] & 0xFF);
         ret.Role8 = (tmp[10] & 0xFF);
         ret.Role9 = (tmp[11] & 0xFF);
         ret.Role10 = (tmp[12] & 0xFF);
         ret.Role11 = (tmp[13] & 0xFF);
         ret.Role12 = (tmp[14] & 0xFF);
         ret.Role13 = (tmp[15] & 0xFF);
         ret.Role14 = (tmp[16] & 0xFF);
       }
 
       return ret;
     }
     if (this.cmdType == ownCommandBase.ownCommandType.SetUpRequest)
     {
       return new ownControlPriorityAnswer(GetResultData(receivePacket));
     }
 
     return super.BuildResult(receivePacket);
   }
 }
