 package communicate.ownCommand;
 
 public class ownSystemComponentsEntry extends ownCommandEntry
 {
   public boolean[] DriverBoards = new boolean[4];
   public boolean[] GeomagnetismDetectionBoards = new boolean[6];
   public boolean[] CoilDetectionBoards = new boolean[6];
   public boolean[] VideoDetectionBoards = new boolean[6];
   public boolean[] ExpandedOutputBoards = new boolean[5];
   public int FaultDetectionBoardCount;
   public int AcquisitionInterfaceBoardCount;
 
   public ownSystemComponentsEntry(byte[] deviceResultBuffer)
   {
     super(ownCommandBase.ownCommandType.IndexOf(deviceResultBuffer[0]), ownCommandBase.ownOperationObject.SystemComponents, deviceResultBuffer);
   }
 
   public ownSystemComponentsEntry() {
     this(new byte[] { (byte)ownCommandBase.ownCommandType.SetUpRequest.getIndex() });
   }
 
   public String getErrorMessage()
   {
     if (this.objType == ownCommandBase.ownCommandType.InquireErrorAnswer) {
       switch (this.devBuffer[2]) {
       case 0:
         return "";
       case 1:
         return "消息长度错误。";
       }
       return "未知错误。";
     }
 
     return "";
   }
 }
