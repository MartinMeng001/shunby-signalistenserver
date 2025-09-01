 package communicate.ownCommand;
 
 import communicate.smpCommunicate.ownSignal;
 import java.net.DatagramPacket;
 
 public class ownCmdPedestrianLights extends ownCommandBase
 {
   public ownCmdPedestrianLights(ownCommandBase.ownCommandType CommandType, ownCommandBase.ownOperationObject OperationObject)
   {
     super(CommandType, ownCommandBase.ownOperationObject.PedestrianLights);
   }
   public ownCmdPedestrianLights(ownCommandBase.ownCommandType CommandType) {
     super(CommandType, ownCommandBase.ownOperationObject.PedestrianLights);
   }
 
   public ownPedestrianLightsEntry getValue(ownCommunicateCore core, ownSignal signal) throws Exception
   {
     return (ownPedestrianLightsEntry)super.getValue(core, signal);
   }
 
   public ownPedestrianLightsSetAnswer setValue(ownCommunicateCore core, ownSignal signal, ownPedestrianLightsEntry Entry) throws Exception {
     return (ownPedestrianLightsSetAnswer)super.setValue(core, signal, Entry);
   }
 
   protected byte[] BuildCommandPackage()
     throws Exception
   {
     if (this.cmdType == ownCommandBase.ownCommandType.InquireRequest)
       return super.BuildCommandPackage();
     if (this.cmdType == ownCommandBase.ownCommandType.SetUpRequest) {
       ownPedestrianLightsEntry entry = (ownPedestrianLightsEntry)this.downloadEntry;
       return new byte[] { 
         (byte)getCommandType().getIndex(), 
         (byte)getOperationObject().getIndex(), 
         (byte)entry.DetecteChanel1.getIndex(), 
         (byte)entry.DetecteChanel2.getIndex(), 
         (byte)entry.DetecteChanel3.getIndex(), 
         (byte)entry.DetecteChanel4.getIndex() };
     }
 
     return super.BuildCommandPackage();
   }
 
   protected ownCommandEntry BuildResult(DatagramPacket receivePacket)
     throws Exception
   {
     if (this.cmdType == ownCommandBase.ownCommandType.InquireRequest) {
       byte[] tmp = GetResultData(receivePacket);
 
       ownPedestrianLightsEntry ret = new ownPedestrianLightsEntry(tmp);
 
       if (ret.objType == ownCommandBase.ownCommandType.InquireSucceedAnswer) {
         ret.DetecteChanel1 = ownPedestrianLightsEntry.DetectePedestrianDirection.IndexOf(tmp[2] & 0xFF);
         ret.DetecteChanel2 = ownPedestrianLightsEntry.DetectePedestrianDirection.IndexOf(tmp[3] & 0xFF);
         ret.DetecteChanel3 = ownPedestrianLightsEntry.DetectePedestrianDirection.IndexOf(tmp[4] & 0xFF);
         ret.DetecteChanel4 = ownPedestrianLightsEntry.DetectePedestrianDirection.IndexOf(tmp[5] & 0xFF);
         return ret;
       }
 
       return ret;
     }if (this.cmdType == ownCommandBase.ownCommandType.SetUpRequest) {
       return new ownPedestrianLightsSetAnswer(
         GetResultData(receivePacket));
     }
     return super.BuildResult(receivePacket);
   }
 }
