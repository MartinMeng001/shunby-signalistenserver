 package communicate.ownCommand;
 
 import communicate.smpCommunicate.ownSignal;
 import java.net.DatagramPacket;
 import java.util.Vector;
 
 public class ownCmdTrainPriorityControl extends ownCommandBase
 {
   private ownCmdTrainPriorityControl(ownCommandBase.ownCommandType CommandType, ownCommandBase.ownOperationObject OperationObject)
   {
     super(CommandType, ownCommandBase.ownOperationObject.TrainPriorityControl);
   }
 
   public ownCmdTrainPriorityControl(ownCommandBase.ownCommandType CommandType) {
     super(CommandType, ownCommandBase.ownOperationObject.TrainPriorityControl);
   }
 
   public ownTrainPriorityControlEntry getValue(ownCommunicateCore core, ownSignal signal)
     throws Exception
   {
     return (ownTrainPriorityControlEntry)super.getValue(core, signal);
   }
 
   public ownTrainPriorityControlAnswer setValue(ownCommunicateCore core, ownSignal signal, ownTrainPriorityControlEntry Entry) throws Exception {
     return (ownTrainPriorityControlAnswer)super.setValue(core, signal, Entry);
   }
 
   protected byte[] BuildCommandPackage() throws Exception {
     if (this.cmdType == ownCommandBase.ownCommandType.SetUpRequest) {
       ownTrainPriorityControlEntry entry = (ownTrainPriorityControlEntry)this.downloadEntry;
       Vector buffer = new Vector();
 
       buffer.add(Integer.valueOf(ownCommandBase.ownCommandType.SetUpRequest.getIndex()));
       buffer.add(Integer.valueOf(getOperationObject().getIndex()));
 
       long tmp = 0L;
       if (entry.TrainPriorityConfigurationed) {
         tmp |= Math.round(Math.pow(2.0D, 0.0D));
       }
       if (entry.TrainPriorityEnabled) {
         tmp |= Math.round(Math.pow(2.0D, 1.0D));
       }
       buffer.add(Integer.valueOf((int)tmp));
 
       for (int i = 0; i < 18; i++)
       {
         buffer.add(((ownTrainPriorityControlEntry.trainScheme)entry.trainSchemes.elementAt(i)).trainschemeBefore);
         buffer.add(((ownTrainPriorityControlEntry.trainScheme)entry.trainSchemes.elementAt(i)).trainschemeIng);
         buffer.add(((ownTrainPriorityControlEntry.trainScheme)entry.trainSchemes.elementAt(i)).trainschemeAfter);
       }
 
       return ConvertToByteArray(buffer);
     }
     return super.BuildCommandPackage();
   }
 
   protected ownCommandEntry BuildResult(DatagramPacket receivePacket)
     throws Exception
   {
     if (this.cmdType == ownCommandBase.ownCommandType.InquireRequest) {
       byte[] tmp = GetResultData(receivePacket);
       ownTrainPriorityControlEntry ret = new ownTrainPriorityControlEntry(tmp);
 
       if (ret.objType == ownCommandBase.ownCommandType.InquireSucceedAnswer)
       {
         ret.TrainPriorityConfigurationed = ret.BitValue(tmp[2] & 0xFF, 1);
         ret.TrainPriorityEnabled = ret.BitValue(tmp[2] & 0xFF, 2);
 
         int i = 3;
         while (i < 57)
         {
           ownTrainPriorityControlEntry.trainScheme s = ret.newtrainScheme();
           s.trainschemeBefore = Integer.valueOf(tmp[i] & 0xFF);
           s.trainschemeIng = Integer.valueOf(tmp[(i + 1)] & 0xFF);
           s.trainschemeAfter = Integer.valueOf(tmp[(i + 2)] & 0xFF);
           ret.trainSchemes.add(s);
           i += 3;
         }
 
       }
 
       return ret;
     }
 
     if (this.cmdType == ownCommandBase.ownCommandType.SetUpRequest) {
       return new ownTrainPriorityControlAnswer(GetResultData(receivePacket));
     }
     return super.BuildResult(receivePacket);
   }
 }
