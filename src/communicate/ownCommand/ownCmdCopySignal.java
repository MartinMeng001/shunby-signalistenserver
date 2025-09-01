 package communicate.ownCommand;
 
 import communicate.smpCommunicate.ownSignal;
 import java.net.DatagramPacket;
 import java.util.Vector;
 
 public class ownCmdCopySignal extends ownCommandBase
 {
   private ownCmdCopySignal(ownCommandBase.ownCommandType CommandType, ownCommandBase.ownOperationObject OperationObject)
   {
     super(CommandType, OperationObject);
   }
 
   public ownCmdCopySignal(ownCommandBase.ownCommandType CommandType) {
     super(CommandType, ownCommandBase.ownOperationObject.CopySignal);
   }
 
   public ownCopySignalSetAnswer setValue(ownCommunicateCore core, ownSignal signal, ownCopySignalEntry Entry) throws Exception
   {
     return (ownCopySignalSetAnswer)super.setValue(core, signal, Entry);
   }
 
   protected byte[] BuildCommandPackage() throws Exception
   {
     if (this.cmdType == ownCommandBase.ownCommandType.SetUpRequest)
     {
       ownCopySignalEntry entry = (ownCopySignalEntry)this.downloadEntry;
       Vector buffer = new Vector();
       buffer.add(Integer.valueOf(ownCommandBase.ownCommandType.SetUpRequest.getIndex()));
       buffer.add(Integer.valueOf(getOperationObject().getIndex()));
       buffer.add(Integer.valueOf(entry._OperationType.getIndex()));
 
       return ConvertToByteArray(buffer);
     }
 
     return super.BuildCommandPackage();
   }
 
   protected ownCommandEntry BuildResult(DatagramPacket receivePacket)
     throws Exception
   {
     if (this.cmdType == ownCommandBase.ownCommandType.SetUpRequest)
     {
       return new ownCopySignalSetAnswer(GetResultData(receivePacket));
     }
 
     return super.BuildResult(receivePacket);
   }
 }
