 package communicate.ownCommand;
 
 import communicate.smpCommunicate.ownSignal;
 import java.net.DatagramPacket;
 
 public class ownCmdCurrentCommunicationStatus extends ownCommandBase
 {
   private ownCmdCurrentCommunicationStatus(ownCommandBase.ownCommandType CommandType, ownCommandBase.ownOperationObject OperationObject)
   {
     super(CommandType, OperationObject);
   }
 
   public ownCmdCurrentCommunicationStatus(ownCommandBase.ownCommandType CommandType)
   {
     super(CommandType, ownCommandBase.ownOperationObject.CurrentCommunicationStatus);
   }
 
   public ownCurrentCommunicationStatusEntry getValue(ownCommunicateCore core, ownSignal signal)
     throws Exception
   {
     return (ownCurrentCommunicationStatusEntry)super.getValue(core, signal);
   }
 
   protected ownCommandEntry BuildResult(DatagramPacket receivePacket) throws Exception
   {
     byte[] tmp = GetResultData(receivePacket);
     ownCurrentCommunicationStatusEntry ret = new ownCurrentCommunicationStatusEntry(tmp);
     if (ret.objType == ownCommandBase.ownCommandType.InquireSucceedAnswer)
     {
       int v = tmp[2] & 0xFF;
       ret._CommunicateType = ownCurrentCommunicationStatusEntry.CommunicateType.IndexOf(ret.BitValue(v, 5) ? 1 : 0);
       ret.NorthCommunicateError = ret.BitValue(v, 1);
       ret.EastCommunicateError = ret.BitValue(v, 2);
       ret.SouthCommunicateError = ret.BitValue(v, 3);
       ret.WestCommunicateError = ret.BitValue(v, 4);
     }
     return ret;
   }
 }
