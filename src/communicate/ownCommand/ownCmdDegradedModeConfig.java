 package communicate.ownCommand;
 
 import communicate.smpCommunicate.ownSignal;
 import java.net.DatagramPacket;
 
 public class ownCmdDegradedModeConfig extends ownCommandBase
 {
   public ownCmdDegradedModeConfig(ownCommandBase.ownCommandType CommandType, ownCommandBase.ownOperationObject OperationObject)
   {
     super(CommandType, OperationObject);
   }
   public ownCmdDegradedModeConfig(ownCommandBase.ownCommandType CommandType) {
     super(CommandType, ownCommandBase.ownOperationObject.DegradedModeConfig);
   }
 
   public ownDegradedModeConfigEntry getValue(ownCommunicateCore core, ownSignal signal) throws Exception
   {
     return (ownDegradedModeConfigEntry)super.getValue(core, signal);
   }
 
   public ownDegradedModeConfigSetAnswer setValue(ownCommunicateCore core, ownSignal signal, ownDegradedModeConfigEntry Entry) throws Exception {
     return (ownDegradedModeConfigSetAnswer)super.setValue(core, signal, Entry);
   }
 
   protected byte[] BuildCommandPackage() throws Exception
   {
     if (this.cmdType == ownCommandBase.ownCommandType.InquireRequest)
       return super.BuildCommandPackage();
     if (this.cmdType == ownCommandBase.ownCommandType.SetUpRequest) {
       ownDegradedModeConfigEntry entry = (ownDegradedModeConfigEntry)this.downloadEntry;
       return new byte[] { 
         (byte)getCommandType().getIndex(), 
         (byte)getOperationObject().getIndex(), 
         (byte)entry._DegradedMode.getIndex() };
     }
 
     return super.BuildCommandPackage();
   }
 
   protected ownCommandEntry BuildResult(DatagramPacket receivePacket)
     throws Exception
   {
     if (this.cmdType == ownCommandBase.ownCommandType.InquireRequest) {
       byte[] tmp = GetResultData(receivePacket);
 
       ownDegradedModeConfigEntry ret = new ownDegradedModeConfigEntry(tmp);
 
       if (ret.objType == ownCommandBase.ownCommandType.InquireSucceedAnswer) {
         ret._DegradedMode = ownDegradedModeConfigEntry.DegradedMode.IndexOf(tmp[2] & 0xFF);
         return ret;
       }
 
       return ret;
     }if (this.cmdType == ownCommandBase.ownCommandType.SetUpRequest) {
       return new ownDegradedModeConfigSetAnswer(
         GetResultData(receivePacket));
     }
     return super.BuildResult(receivePacket);
   }
 }
