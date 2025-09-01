 package communicate.ownCommand;
 
 import communicate.smpCommunicate.ownSignal;
 import java.net.DatagramPacket;
 
 public class ownCmdSerialNumber extends ownCommandBase
 {
   private ownCmdSerialNumber(ownCommandBase.ownCommandType CommandType, ownCommandBase.ownOperationObject OperationObject)
   {
     super(CommandType, ownCommandBase.ownOperationObject.SerialNumber);
   }
 
   public ownCmdSerialNumber(ownCommandBase.ownCommandType CommandType) {
     super(CommandType, ownCommandBase.ownOperationObject.SerialNumber);
   }
 
   public ownSerialNumberEntry getValue(ownCommunicateCore core, ownSignal signal) throws Exception
   {
     return (ownSerialNumberEntry)super.getValue(core, signal);
   }
 
   protected byte[] BuildCommandPackage()
     throws Exception
   {
     if (this.cmdType == ownCommandBase.ownCommandType.InquireRequest)
     {
       return super.BuildCommandPackage();
     }
 
     return super.BuildCommandPackage();
   }
 
   protected ownCommandEntry BuildResult(DatagramPacket receivePacket)
     throws Exception
   {
	   System.out.println("*****BuildResult01");
     if (this.cmdType == ownCommandBase.ownCommandType.InquireRequest)
     {
       byte[] tmp = GetResultData(receivePacket);
       ownSerialNumberEntry ret = new ownSerialNumberEntry(tmp);
       System.out.println("*****BuildResult02");
       ret.masterControlBoradNO = 
         ((tmp[2] & 0xFF) + "-" + (tmp[3] & 0xFF) + 
         "-" + (tmp[4] & 0xFF) + "-" + (tmp[5] & 0xFF) + 
         "-" + (tmp[6] & 0xFF) + "-" + (tmp[7] & 0xFF) + 
         "-" + (tmp[8] & 0xFF) + "-" + (tmp[9] & 0xFF));
       ret.outputBoradNO1 = 
         ((tmp[10] & 0xFF) + "-" + (tmp[11] & 0xFF) + 
         "-" + (tmp[12] & 0xFF) + "-" + (tmp[13] & 0xFF) + 
         "-" + (tmp[14] & 0xFF) + "-" + (tmp[15] & 0xFF));
       ret.outputBoradNO2 = 
         ((tmp[16] & 0xFF) + "-" + (tmp[17] & 0xFF) + 
         "-" + (tmp[18] & 0xFF) + "-" + (tmp[19] & 0xFF) + 
         "-" + (tmp[20] & 0xFF) + "-" + (tmp[21] & 0xFF));
       ret.outputBoradNO3 = 
         ((tmp[22] & 0xFF) + "-" + (tmp[23] & 0xFF) + 
         "-" + (tmp[24] & 0xFF) + "-" + (tmp[25] & 0xFF) + 
         "-" + (tmp[26] & 0xFF) + "-" + (tmp[27] & 0xFF));
       ret.outputBoradNO4 = 
         ((tmp[28] & 0xFF) + "-" + (tmp[29] & 0xFF) + 
         "-" + (tmp[30] & 0xFF) + "-" + (tmp[31] & 0xFF) + 
         "-" + (tmp[32] & 0xFF) + "-" + (tmp[33] & 0xFF));
       ret.faultDetectionNO = 
         ((tmp[34] & 0xFF) + "-" + (tmp[35] & 0xFF) + 
         "-" + (tmp[36] & 0xFF) + "-" + (tmp[37] & 0xFF) + 
         "-" + (tmp[38] & 0xFF) + "-" + (tmp[39] & 0xFF));
       ret.collectionBoardNO = 
         ((tmp[40] & 0xFF) + "-" + (tmp[41] & 0xFF) + 
         "-" + (tmp[42] & 0xFF) + "-" + (tmp[43] & 0xFF) + 
         "-" + (tmp[44] & 0xFF) + "-" + (tmp[45] & 0xFF));
 
       return ret;
     }
 
     return super.BuildResult(receivePacket);
   }
 }
