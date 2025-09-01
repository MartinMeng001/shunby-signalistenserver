 package communicate.ownCommand;
 
 import communicate.smpCommunicate.ownSignal;
 import java.net.DatagramPacket;
 
 public class ownCmdChannelDetectionConfiguration extends ownCommandBase
 {
   private ownCmdChannelDetectionConfiguration(ownCommandBase.ownCommandType CommandType, ownCommandBase.ownOperationObject OperationObject)
   {
     super(CommandType, OperationObject);
   }
 
   public ownCmdChannelDetectionConfiguration(ownCommandBase.ownCommandType CommandType) {
     super(CommandType, ownCommandBase.ownOperationObject.ChannelDetectionConfiguration);
   }
 
   public ownChannelDetectionConfigurationEntry getValue(ownCommunicateCore core, ownSignal signal) throws Exception
   {
     return (ownChannelDetectionConfigurationEntry)super.getValue(core, signal);
   }
 
   public ownChannelDetectionConfigurationSetAnswer setValue(ownCommunicateCore core, ownSignal signal, ownChannelDetectionConfigurationEntry Entry) throws Exception {
     return (ownChannelDetectionConfigurationSetAnswer)super.setValue(core, signal, Entry);
   }
 
   protected byte[] BuildCommandPackage() throws Exception {
     if (this.cmdType == ownCommandBase.ownCommandType.InquireRequest)
       return super.BuildCommandPackage();
     if (this.cmdType == ownCommandBase.ownCommandType.SetUpRequest) {
       ownChannelDetectionConfigurationEntry entry = (ownChannelDetectionConfigurationEntry)this.downloadEntry;
       return new byte[] { 
         (byte)getCommandType().getIndex(), 
         (byte)getOperationObject().getIndex(), 
         (byte)entry.getNorthChanelConfig(), 
         (byte)entry.getEastChanelConfig(), 
         (byte)entry.getSouthChanelConfig(), 
         (byte)entry.getWestChanelConfig() };
     }
 
     return super.BuildCommandPackage();
   }
 
   protected ownCommandEntry BuildResult(DatagramPacket receivePacket)
     throws Exception
   {
     if (this.cmdType == ownCommandBase.ownCommandType.InquireRequest) {
       byte[] tmp = GetResultData(receivePacket);
 
       ownChannelDetectionConfigurationEntry ret = new ownChannelDetectionConfigurationEntry(tmp);
 
       if (ret.objType == ownCommandBase.ownCommandType.InquireSucceedAnswer) {
         ret.setNorthChanelConfig(tmp[2] & 0xFF);
         ret.setEastChanelConfig(tmp[3] & 0xFF);
         ret.setSouthChanelConfig(tmp[4] & 0xFF);
         ret.setWestChanelConfig(tmp[5] & 0xFF);
 
         return ret;
       }
 
       return ret;
     }if (this.cmdType == ownCommandBase.ownCommandType.SetUpRequest) {
       return new ownChannelDetectionConfigurationSetAnswer(
         GetResultData(receivePacket));
     }
     return super.BuildResult(receivePacket);
   }
 }
