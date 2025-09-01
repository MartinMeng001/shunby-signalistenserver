 package communicate.ownCommand;
 
 import communicate.smpCommunicate.ownSignal;
 import java.net.DatagramPacket;
 
 public class ownCmdSecretDetectionConfiguration extends ownCommandBase
 {
   private ownCmdSecretDetectionConfiguration(ownCommandBase.ownCommandType CommandType, ownCommandBase.ownOperationObject OperationObject)
   {
     super(CommandType, OperationObject);
   }
 
   public ownCmdSecretDetectionConfiguration(ownCommandBase.ownCommandType CommandType) {
     super(CommandType, ownCommandBase.ownOperationObject.SecretDetectionConfiguration);
   }
 
   public ownSecretDetectionConfigurationEntry getValue(ownCommunicateCore core, ownSignal signal) throws Exception
   {
     return (ownSecretDetectionConfigurationEntry)super.getValue(core, signal);
   }
 
   public ownSecretDetectionConfigurationSetAnswer setValue(ownCommunicateCore core, ownSignal signal, ownSecretDetectionConfigurationEntry Entry) throws Exception {
     return (ownSecretDetectionConfigurationSetAnswer)super.setValue(core, signal, Entry);
   }
 
   protected byte[] BuildCommandPackage() throws Exception {
     if (this.cmdType == ownCommandBase.ownCommandType.InquireRequest)
       return super.BuildCommandPackage();
     if (this.cmdType == ownCommandBase.ownCommandType.SetUpRequest) {
       ownSecretDetectionConfigurationEntry entry = (ownSecretDetectionConfigurationEntry)this.downloadEntry;
       return new byte[] { 
         (byte)getCommandType().getIndex(), 
         (byte)getOperationObject().getIndex(), 
         (byte)(entry.DetectionChanel1 ? 1 : 0), 
         (byte)(entry.DetectionChanel2 ? 1 : 0), 
         (byte)(entry.DetectionChanel3 ? 1 : 0), 
         (byte)(entry.DetectionChanel4 ? 1 : 0) };
     }
 
     return super.BuildCommandPackage();
   }
 
   protected ownCommandEntry BuildResult(DatagramPacket receivePacket)
     throws Exception
   {
     if (this.cmdType == ownCommandBase.ownCommandType.InquireRequest) {
       byte[] tmp = GetResultData(receivePacket);
 
       ownSecretDetectionConfigurationEntry ret = new ownSecretDetectionConfigurationEntry(tmp);
 
       if (ret.objType == ownCommandBase.ownCommandType.InquireSucceedAnswer) {
         ret.DetectionChanel1 = ((tmp[2] & 0xFF) == 1);
         ret.DetectionChanel2 = ((tmp[3] & 0xFF) == 1);
         ret.DetectionChanel3 = ((tmp[4] & 0xFF) == 1);
         ret.DetectionChanel4 = ((tmp[5] & 0xFF) == 1);
 
         return ret;
       }
 
       return ret;
     }if (this.cmdType == ownCommandBase.ownCommandType.SetUpRequest) {
       return new ownSecretDetectionConfigurationSetAnswer(
         GetResultData(receivePacket));
     }
     return super.BuildResult(receivePacket);
   }
 }
