 package communicate.ownCommand;
 
 import communicate.smpCommunicate.ownSignal;
 import java.net.DatagramPacket;
 import java.util.Vector;
 
 public class ownCmdPulseCountdownConfiguration extends ownCommandBase
 {
   public ownCmdPulseCountdownConfiguration(ownCommandBase.ownCommandType CommandType, ownCommandBase.ownOperationObject OperationObject)
   {
     super(CommandType, OperationObject);
   }
   public ownCmdPulseCountdownConfiguration(ownCommandBase.ownCommandType CommandType) {
     super(CommandType, ownCommandBase.ownOperationObject.PulseCountdownConfiguration);
   }
 
   public ownPulseCountdownConfigurationEntry getValue(ownCommunicateCore core, ownSignal signal) throws Exception
   {
     return (ownPulseCountdownConfigurationEntry)super.getValue(core, signal);
   }
 
   public ownPulseCountdownConfigurationSetAnswer setValue(ownCommunicateCore core, ownSignal signal, ownPulseCountdownConfigurationEntry Entry) throws Exception {
     return (ownPulseCountdownConfigurationSetAnswer)super.setValue(core, signal, Entry);
   }
 
   protected byte[] BuildCommandPackage() throws Exception {
     if (this.cmdType == ownCommandBase.ownCommandType.InquireRequest)
       return super.BuildCommandPackage();
     if (this.cmdType == ownCommandBase.ownCommandType.SetUpRequest) {
       ownPulseCountdownConfigurationEntry entry = (ownPulseCountdownConfigurationEntry)this.downloadEntry;
       Vector buffer = new Vector();
 
       buffer.add(Integer.valueOf(ownCommandBase.ownCommandType.SetUpRequest.getIndex()));
       buffer.add(Integer.valueOf(getOperationObject().getIndex()));
 
       buffer.add(Integer.valueOf(entry.enablePulseCountdown ? 1 : 0));
       buffer.add(Integer.valueOf(entry.CountdownSecond));
 
       byte[] tmp = ownCommandBase.intToByteArray(entry.PulseWidth, 2);
       buffer.add(Integer.valueOf(tmp[0] & 0xFF));
       buffer.add(Integer.valueOf(tmp[1] & 0xFF));
 
       buffer.add(Integer.valueOf(entry.CountdownItemsCount()));
       for (int i = 0; i < entry.CountdownItems.size(); i++)
       {
         buffer.add(Integer.valueOf(((ownPulseCountdownConfigurationEntry.PulseCountdownItemEntry)entry.CountdownItems.elementAt(i)).CountdownNo));
         buffer.add(Integer.valueOf(((ownPulseCountdownConfigurationEntry.PulseCountdownItemEntry)entry.CountdownItems.elementAt(i))._CrossDirection.getIndex()));
         buffer.add(Integer.valueOf(((ownPulseCountdownConfigurationEntry.PulseCountdownItemEntry)entry.CountdownItems.elementAt(i))._TravelDirection.getIndex()));
         buffer.add(Integer.valueOf(((ownPulseCountdownConfigurationEntry.PulseCountdownItemEntry)entry.CountdownItems.elementAt(i)).LightNo));
       }
 
       return ConvertToByteArray(buffer);
     }
     return super.BuildCommandPackage();
   }
 
   protected ownCommandEntry BuildResult(DatagramPacket receivePacket) throws Exception
   {
     if (this.cmdType == ownCommandBase.ownCommandType.InquireRequest) {
       byte[] tmp = GetResultData(receivePacket);
 
       ownPulseCountdownConfigurationEntry ret = new ownPulseCountdownConfigurationEntry(tmp);
 
       if (ret.objType == ownCommandBase.ownCommandType.InquireSucceedAnswer) {
         ret.enablePulseCountdown = ((tmp[2] & 0xFF) == 1);
         ret.CountdownSecond = (tmp[3] & 0xFF);
         ret.PulseWidth = ownCommandBase.byteArrayToInt(new byte[] { (byte)(tmp[4] & 0xFF), (byte)(tmp[5] & 0xFF) });
 
         int start = 6;
         for (int i = 0; i < tmp.length - 6; i++)
         {
           ownPulseCountdownConfigurationEntry.PulseCountdownItemEntry e = ret.NewItem();
           e.CountdownNo = (tmp[(start + i)] & 0xFF);
           e._CrossDirection = ownPulseCountdownConfigurationEntry.CrossDirection.IndexOf(tmp[(start + i + 1)] & 0xFF);
           e._TravelDirection = ownPulseCountdownConfigurationEntry.TravelDirection.IndexOf(tmp[(start + i + 2)] & 0xFF);
           e.LightNo = (tmp[(start + i + 3)] & 0xFF);
           ret.CountdownItems.add(e);
           i += 3;
         }
         return ret;
       }
 
       return ret;
     }if (this.cmdType == ownCommandBase.ownCommandType.SetUpRequest) {
       return new ownPulseCountdownConfigurationSetAnswer(
         GetResultData(receivePacket));
     }
     return super.BuildResult(receivePacket);
   }
 }
