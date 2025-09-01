 package communicate.ownCommand;
 
 import communicate.smpCommunicate.ownSignal;
 import java.net.DatagramPacket;
 import java.util.Vector;
 
 public class ownCmdBusPriorityControl extends ownCommandBase
 {
   public int busLineID;
 
   private ownCmdBusPriorityControl(ownCommandBase.ownCommandType CommandType, ownCommandBase.ownOperationObject OperationObject)
   {
     super(CommandType, ownCommandBase.ownOperationObject.BusPriorityControl);
   }
 
   public ownCmdBusPriorityControl(ownCommandBase.ownCommandType CommandType) {
     super(CommandType, ownCommandBase.ownOperationObject.BusPriorityControl);
   }
 
   public ownBusPriorityControlEntry getValue(ownCommunicateCore core, ownSignal signal, int BusLineID) throws Exception
   {
     this.busLineID = BusLineID;
     return (ownBusPriorityControlEntry)super.getValue(core, signal);
   }
 
   public ownBusPriorityControlAnswer setValue(ownCommunicateCore core, ownSignal signal, ownBusPriorityControlEntry Entry) throws Exception {
     return (ownBusPriorityControlAnswer)super.setValue(core, signal, Entry);
   }
 
   public ownBusPriorityControlAnswer deleteValue(ownCommunicateCore core, ownSignal signal, int BusLineID)
     throws Exception
   {
     this.busLineID = BusLineID;
     return (ownBusPriorityControlAnswer)super.deleteValue(core, signal);
   }
 
   protected byte[] BuildCommandPackage() throws Exception
   {
     if ((this.cmdType == ownCommandBase.ownCommandType.InquireRequest) || (this.cmdType == ownCommandBase.ownCommandType.ExInquireRequest)) {
       byte[] tmp = ownCommandBase.intToByteArray(this.busLineID, 2);
       return new byte[] { 
         (byte)ownCommandBase.ownCommandType.InquireRequest.getIndex(), 
         (byte)getOperationObject().getIndex(), 
         tmp[0], 
         tmp[1] };
     }
     if (this.cmdType == ownCommandBase.ownCommandType.SetUpRequest) {
       ownBusPriorityControlEntry entry = (ownBusPriorityControlEntry)this.downloadEntry;
 
       if (entry.BusLines.size() <= 0) {
         throw new Exception("No item to set");
       }
 
       Vector buffer = new Vector();
       buffer.add(Integer.valueOf(ownCommandBase.ownCommandType.SetUpRequest.getIndex()));
       buffer.add(Integer.valueOf(getOperationObject().getIndex()));
 
       byte[] tmp = ownCommandBase.intToByteArray(((ownBusPriorityControlEntry.ownBusPriorityControlItemEntry)entry.BusLines.elementAt(0)).BusLineID, 2);
       buffer.add(Integer.valueOf(tmp[0]));
       buffer.add(Integer.valueOf(tmp[1]));
 
       buffer.add(Integer.valueOf(((ownBusPriorityControlEntry.ownBusPriorityControlItemEntry)entry.BusLines.elementAt(0)).Priority));
       buffer.add(Integer.valueOf(((ownBusPriorityControlEntry.ownBusPriorityControlItemEntry)entry.BusLines.elementAt(0)).Enabled ? 1 : 0));
       buffer.add(Integer.valueOf(((ownBusPriorityControlEntry.ownBusPriorityControlItemEntry)entry.BusLines.elementAt(0)).UpstreamDirection.getIndex()));
       buffer.add(Integer.valueOf(((ownBusPriorityControlEntry.ownBusPriorityControlItemEntry)entry.BusLines.elementAt(0)).DownsttreamDirection.getIndex()));
       buffer.add(Integer.valueOf(((ownBusPriorityControlEntry.ownBusPriorityControlItemEntry)entry.BusLines.elementAt(0)).Step));
       buffer.add(Integer.valueOf(((ownBusPriorityControlEntry.ownBusPriorityControlItemEntry)entry.BusLines.elementAt(0)).Frequency));
       buffer.add(Integer.valueOf(((ownBusPriorityControlEntry.ownBusPriorityControlItemEntry)entry.BusLines.elementAt(0)).Speed));
       tmp = ownCommandBase.intToByteArray(((ownBusPriorityControlEntry.ownBusPriorityControlItemEntry)entry.BusLines.elementAt(0)).SwitchingDistance, 2);
       buffer.add(Integer.valueOf(tmp[0]));
       buffer.add(Integer.valueOf(tmp[1]));
       tmp = ownCommandBase.intToByteArray(((ownBusPriorityControlEntry.ownBusPriorityControlItemEntry)entry.BusLines.elementAt(0)).UpDistanceFromUpSite, 2);
       buffer.add(Integer.valueOf(tmp[0]));
       buffer.add(Integer.valueOf(tmp[1]));
       tmp = ownCommandBase.intToByteArray(((ownBusPriorityControlEntry.ownBusPriorityControlItemEntry)entry.BusLines.elementAt(0)).DownDistanceFromUpSite, 2);
       buffer.add(Integer.valueOf(tmp[0]));
       buffer.add(Integer.valueOf(tmp[1]));
       buffer.add(Integer.valueOf(((ownBusPriorityControlEntry.ownBusPriorityControlItemEntry)entry.BusLines.elementAt(0)).ReturnPhaseMinGreenTime));
       int dp = ((ownBusPriorityControlEntry.ownBusPriorityControlItemEntry)entry.BusLines.elementAt(0)).DeductionSamePassageWithPriorityPassage ? 15 : 0;
       int ty = ((ownBusPriorityControlEntry.ownBusPriorityControlItemEntry)entry.BusLines.elementAt(0)).tyPhase == 1 ? 240 : 0;
       buffer.add(Integer.valueOf(dp | ty));
       buffer.add(Integer.valueOf(((ownBusPriorityControlEntry.ownBusPriorityControlItemEntry)entry.BusLines.elementAt(0)).zyPhase));
       buffer.add(Integer.valueOf(((ownBusPriorityControlEntry.ownBusPriorityControlItemEntry)entry.BusLines.elementAt(0)).crPhase));
       buffer.add(Integer.valueOf(((ownBusPriorityControlEntry.ownBusPriorityControlItemEntry)entry.BusLines.elementAt(0)).zdPhase));
 
       return ConvertToByteArray(buffer);
     }if (this.cmdType == ownCommandBase.ownCommandType.DeleteOperation) {
       byte[] tmp = ownCommandBase.intToByteArray(this.busLineID, 2);
       return new byte[] { 
         (byte)this.cmdType.getIndex(), 
         (byte)this.cmdOperationObject.getIndex(), 
         tmp[0], 
         tmp[1] };
     }
 
     return super.BuildCommandPackage();
   }
 
   protected ownCommandEntry BuildResult(DatagramPacket receivePacket) throws Exception
   {
     if ((this.cmdType == ownCommandBase.ownCommandType.InquireRequest) || (this.cmdType == ownCommandBase.ownCommandType.ExInquireRequest))
     {
       byte[] tmp = GetResultData(receivePacket);
       ownBusPriorityControlEntry ret = new ownBusPriorityControlEntry(tmp);
 
       if (ret.objType == ownCommandBase.ownCommandType.InquireSucceedAnswer)
       {
         int idx = 3;
 
         while (idx < tmp.length)
         {
           ownBusPriorityControlEntry.ownBusPriorityControlItemEntry item = ret.NewItem();
           item.BusLineID = ownCommandBase.byteArrayToInt(new byte[] { (byte)(tmp[idx] & 0xFF), (byte)(tmp[(idx + 1)] & 0xFF) });
           item.Priority = (tmp[(idx + 2)] & 0xFF);
           item.Enabled = ((tmp[(idx + 3)] & 0xFF) == 1);
           item.UpstreamDirection = ownBusPriorityControlEntry.ownCrossingReleaseDirection.IndexOf(tmp[(idx + 4)] & 0xFF);
           item.DownsttreamDirection = ownBusPriorityControlEntry.ownCrossingReleaseDirection.IndexOf(tmp[(idx + 5)] & 0xFF);
           item.Step = (tmp[(idx + 6)] & 0xFF);
           item.Frequency = (tmp[(idx + 7)] & 0xFF);
           item.Speed = (tmp[(idx + 8)] & 0xFF);
           item.SwitchingDistance = ownCommandBase.byteArrayToInt(new byte[] { (byte)(tmp[(idx + 9)] & 0xFF), (byte)(tmp[(idx + 10)] & 0xFF) });
           item.UpDistanceFromUpSite = ownCommandBase.byteArrayToInt(new byte[] { (byte)(tmp[(idx + 11)] & 0xFF), (byte)(tmp[(idx + 12)] & 0xFF) });
           item.DownDistanceFromUpSite = ownCommandBase.byteArrayToInt(new byte[] { (byte)(tmp[(idx + 13)] & 0xFF), (byte)(tmp[(idx + 14)] & 0xFF) });
           item.ReturnPhaseMinGreenTime = (tmp[(idx + 15)] & 0xFF);
 
           item.DeductionSamePassageWithPriorityPassage = ret.BitValue(tmp[(idx + 16)] & 0xFF, 1);
           item.tyPhase = (ret.BitValue(tmp[(idx + 16)] & 0xFF, 5) ? 1 : 0);
           item.zyPhase = (tmp[(idx + 17)] & 0xFF);
           item.crPhase = (tmp[(idx + 18)] & 0xFF);
           item.zdPhase = (tmp[(idx + 19)] & 0xFF);
 
           ret.BusLines.add(item);
           idx += 20;
         }
 
       }
 
       return ret;
     }
     if ((this.cmdType == ownCommandBase.ownCommandType.SetUpRequest) || (this.cmdType == ownCommandBase.ownCommandType.DeleteOperation)) {
       return new ownBusPriorityControlAnswer(GetResultData(receivePacket));
     }
 
     return super.BuildResult(receivePacket);
   }
 }

