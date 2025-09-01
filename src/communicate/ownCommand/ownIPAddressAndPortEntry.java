 package communicate.ownCommand;
 
 public class ownIPAddressAndPortEntry extends ownCommandEntry
 {
   public String SignalIPAddress;
   public String SignalMACAddress;
   public String SignalIPAddress2;
   public String SignalMACAddress2;
   public String SignalSubnetMask;
   public String SignalGateway;
   public int SignalPort;
   public String CenterIPAddress;
   public int CenterPort;
   public String EastIPAddress;
   public String SorthIPAddress;
   public String WestIPAddress;
   public String NorthIPAddress;
   public String FaultDetectionBoardIPAddress;
   public String AcquisitionInterfaceBoardIPAddress;
 
   public ownIPAddressAndPortEntry(byte[] deviceResultBuffer)
   {
     super(ownCommandBase.ownCommandType.IndexOf(deviceResultBuffer[0]), ownCommandBase.ownOperationObject.IPAndAddressAndPort, deviceResultBuffer);
   }
 
   public ownIPAddressAndPortEntry() {
     this(new byte[] { (byte)ownCommandBase.ownCommandType.SetUpRequest.getIndex() });
   }
 
   public String getErrorMessage()
   {
     if (this.objType == ownCommandBase.ownCommandType.InquireErrorAnswer) {
       switch (this.devBuffer[2]) {
       case 0:
         return "";
       case 1:
         return "消息长度错误";
       }
       return "未知错误。";
     }
 
     return "";
   }
 }
