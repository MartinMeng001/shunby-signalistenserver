 package communicate.ownCommand;
 
 import communicate.smpCommunicate.ownSignal;
 import java.net.DatagramPacket;
 import java.util.Vector;
 
 public class ownCmdSpecialHours extends ownCommandBase
 {
   private int specialHoursNo;
 
   private ownCmdSpecialHours(ownCommandBase.ownCommandType CommandType, ownCommandBase.ownOperationObject OperationObject)
   {
     super(CommandType, ownCommandBase.ownOperationObject.SpecialHours);
   }
 
   public ownCmdSpecialHours(ownCommandBase.ownCommandType CommandType) {
     super(CommandType, ownCommandBase.ownOperationObject.SpecialHours);
   }
 
   public ownSpecialHoursEntry getValue(ownCommunicateCore core, ownSignal signal, int SpecialHoursNo)
     throws Exception
   {
     this.specialHoursNo = SpecialHoursNo;
     return (ownSpecialHoursEntry)super.getValue(core, signal);
   }
 
   public ownSpecialHoursAnswer setValue(ownCommunicateCore core, ownSignal signal, ownSpecialHoursEntry Entry) throws Exception {
     return (ownSpecialHoursAnswer)super.setValue(core, signal, Entry);
   }
 
   public ownSpecialHoursAnswer deleteValue(ownCommunicateCore core, ownSignal signal, int SpecialHoursNo)
     throws Exception
   {
     this.specialHoursNo = SpecialHoursNo;
     return (ownSpecialHoursAnswer)super.deleteValue(core, signal);
   }
 
   protected byte[] BuildCommandPackage() throws Exception {
     if (this.cmdType == ownCommandBase.ownCommandType.InquireRequest) {
       return new byte[] { 
         (byte)getCommandType().getIndex(), 
         (byte)getOperationObject().getIndex(), 
         (byte)this.specialHoursNo };
     }
     if (this.cmdType == ownCommandBase.ownCommandType.SetUpRequest) {
       ownSpecialHoursEntry entry = (ownSpecialHoursEntry)this.downloadEntry;
       Vector buffer = new Vector();
 
       buffer.add(Integer.valueOf(getCommandType().getIndex()));
       buffer.add(Integer.valueOf(getOperationObject().getIndex()));
 
       buffer.add(Integer.valueOf(entry.SpecialEnable ? 1 : 0));
       buffer.add(Integer.valueOf(entry.SpecialHoursNo));
 
       buffer.add(Integer.valueOf(intToByteArray(entry.StartYear, 2)[0]));
       buffer.add(Integer.valueOf(intToByteArray(entry.StartYear, 2)[1]));
 
       buffer.add(Integer.valueOf(entry.StartMonth));
       buffer.add(Integer.valueOf(entry.StartDay));
       buffer.add(Integer.valueOf(entry.StartHour));
       buffer.add(Integer.valueOf(entry.StartMinute));
 
       buffer.add(Integer.valueOf(intToByteArray(entry.EndYear, 2)[0]));
       buffer.add(Integer.valueOf(intToByteArray(entry.EndYear, 2)[1]));
 
       buffer.add(Integer.valueOf(entry.EndMonth));
       buffer.add(Integer.valueOf(entry.EndDay));
       buffer.add(Integer.valueOf(entry.EndHour));
       buffer.add(Integer.valueOf(entry.EndMinute));
       buffer.add(Integer.valueOf(entry.HoursControlMode.getIndex()));
       buffer.add(Integer.valueOf(entry.SchemeNo));
 
       return ConvertToByteArray(buffer);
     }if (this.cmdType == ownCommandBase.ownCommandType.DeleteOperation) {
       return new byte[] { 
         (byte)this.cmdType.getIndex(), 
         (byte)this.cmdOperationObject.getIndex(), 
         (byte)this.specialHoursNo };
     }
 
     return super.BuildCommandPackage();
   }
 
   protected ownCommandEntry BuildResult(DatagramPacket receivePacket) throws Exception
   {
     if (this.cmdType == ownCommandBase.ownCommandType.InquireRequest) {
       byte[] tmp = GetResultData(receivePacket);
       ownSpecialHoursEntry ret = new ownSpecialHoursEntry(tmp);
 
       if (ret.objType == ownCommandBase.ownCommandType.InquireSucceedAnswer)
       {
         ret.SpecialEnable = ((tmp[2] & 0xFF) == 1);
 
         ret.SpecialHoursNo = (tmp[3] & 0xFF);
         ret.StartYear = byteArrayToInt(new byte[] { (byte)(tmp[4] & 0xFF), (byte)(tmp[5] & 0xFF) });
         ret.StartMonth = (tmp[6] & 0xFF);
         ret.StartDay = (tmp[7] & 0xFF);
         ret.StartHour = (tmp[8] & 0xFF);
         ret.StartMinute = (tmp[9] & 0xFF);
         ret.EndYear = byteArrayToInt(new byte[] { (byte)(tmp[10] & 0xFF), (byte)(tmp[11] & 0xFF) });
         ret.EndMonth = (tmp[12] & 0xFF);
         ret.EndDay = (tmp[13] & 0xFF);
         ret.EndHour = (tmp[14] & 0xFF);
         ret.EndMinute = (tmp[15] & 0xFF);
         ret.HoursControlMode = ownSpecialHoursEntry.ownHoursControlMode.IndexOf(tmp[16] & 0xFF);
         ret.SchemeNo = (tmp[17] & 0xFF);
       }
 
       return ret;
     }if ((this.cmdType == ownCommandBase.ownCommandType.SetUpRequest) || (this.cmdType == ownCommandBase.ownCommandType.DeleteOperation)) {
       return new ownSpecialHoursAnswer(GetResultData(receivePacket));
     }
     return super.BuildResult(receivePacket);
   }
 }
