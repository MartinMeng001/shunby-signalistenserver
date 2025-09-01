 package communicate.ownCommand;
 
 import communicate.smpCommunicate.ownSignal;
 import java.net.DatagramPacket;
 import java.util.Vector;
 
 public class ownCmdTrafficGudiceScreen extends ownCommandBase
 {
   private int screenNo;
 
   private ownCmdTrafficGudiceScreen(ownCommandBase.ownCommandType CommandType, ownCommandBase.ownOperationObject OperationObject)
   {
     super(CommandType, ownCommandBase.ownOperationObject.TrafficGudiceScreen);
   }
 
   public ownCmdTrafficGudiceScreen(ownCommandBase.ownCommandType CommandType) {
     super(CommandType, ownCommandBase.ownOperationObject.TrafficGudiceScreen);
   }
 
   public ownTrafficGudiceScreenEntry getValue(ownCommunicateCore core, ownSignal signal, int screenNo) throws Exception {
     this.screenNo = screenNo;
     return (ownTrafficGudiceScreenEntry)super.getValue(core, signal);
   }
 
   public ownTrafficGudiceScreenAnswer setValue(ownCommunicateCore core, ownSignal signal, ownTrafficGudiceScreenEntry Entry) throws Exception {
     return (ownTrafficGudiceScreenAnswer)super.setValue(core, signal, Entry);
   }
 
   public ownTrafficGudiceScreenAnswer deleteValue(ownCommunicateCore core, ownSignal signal, int screenNo) throws Exception {
     this.screenNo = screenNo;
     return (ownTrafficGudiceScreenAnswer)super.deleteValue(core, signal);
   }
 
   protected byte[] BuildCommandPackage() throws Exception {
     if (this.cmdType == ownCommandBase.ownCommandType.InquireRequest) {
       int tmp = this.screenNo;
       return new byte[] { 
         (byte)ownCommandBase.ownCommandType.InquireRequest.getIndex(), 
         (byte)getOperationObject().getIndex(), 
         (byte)tmp };
     }
 
     if (this.cmdType == ownCommandBase.ownCommandType.SetUpRequest) {
       ownTrafficGudiceScreenEntry entry = (ownTrafficGudiceScreenEntry)this.downloadEntry;
       Vector buffer = new Vector();
 
       buffer.add(Integer.valueOf(ownCommandBase.ownCommandType.SetUpRequest.getIndex()));
       buffer.add(Integer.valueOf(getOperationObject().getIndex()));
       for (int i = 0; i < entry.screensCount(); i++)
       {
         ownTrafficGudiceScreenEntry.ownTrafficGudiceScreen s = (ownTrafficGudiceScreenEntry.ownTrafficGudiceScreen)entry.screens.elementAt(i);
         buffer.add(Integer.valueOf(s.screenNo));
         String[] ipAdress = s.screenIP.replace('.', ':').split(":");
         buffer.add(Integer.valueOf(Integer.parseInt(ipAdress[0])));
         buffer.add(Integer.valueOf(Integer.parseInt(ipAdress[1])));
         buffer.add(Integer.valueOf(Integer.parseInt(ipAdress[2])));
         buffer.add(Integer.valueOf(Integer.parseInt(ipAdress[3])));
         buffer.add(Integer.valueOf(intToByteArray(Integer.parseInt(s.screenPort), 2)[0]));
         buffer.add(Integer.valueOf(intToByteArray(Integer.parseInt(s.screenPort), 2)[1]));
       }
 
       return ConvertToByteArray(buffer);
     }if (this.cmdType == ownCommandBase.ownCommandType.DeleteOperation) {
       return new byte[] { 
         (byte)ownCommandBase.ownCommandType.DeleteOperation.getIndex(), 
         (byte)getOperationObject().getIndex(), 
         (byte)this.screenNo };
     }
 
     return super.BuildCommandPackage();
   }
 
   protected ownCommandEntry BuildResult(DatagramPacket receivePacket) throws Exception
   {
     if (this.cmdType == ownCommandBase.ownCommandType.InquireRequest) {
       byte[] tmp = GetResultData(receivePacket);
       ownTrafficGudiceScreenEntry ret = new ownTrafficGudiceScreenEntry(tmp);
 
       if (ret.objType == ownCommandBase.ownCommandType.InquireSucceedAnswer) {
         int i = 3;
         while (i < tmp.length) {
           ownTrafficGudiceScreenEntry.ownTrafficGudiceScreen p = ret.NewownTrafficGudiceScreen();
 
           p.screenNo = (tmp[i] & 0xFF);
           p.screenIP = 
             ((tmp[(i + 1)] & 0xFF) + "." + (tmp[(i + 2)] & 0xFF) + 
             "." + (tmp[(i + 3)] & 0xFF) + "." + (tmp[(i + 4)] & 0xFF));
           p.screenPort = String.valueOf(byteArrayToInt(new byte[] { (byte)(tmp[(i + 5)] & 0xFF), (byte)(tmp[(i + 6)] & 0xFF) }));
 
           ret.screens.add(p);
           i += 7;
         }
 
         return ret;
       }
 
       return ret;
     }if ((this.cmdType == ownCommandBase.ownCommandType.SetUpRequest) || (this.cmdType == ownCommandBase.ownCommandType.DeleteOperation)) {
       return new ownTrafficGudiceScreenAnswer(GetResultData(receivePacket));
     }
     return super.BuildResult(receivePacket);
   }
 }
