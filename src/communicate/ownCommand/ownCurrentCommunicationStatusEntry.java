 package communicate.ownCommand;
 
 public class ownCurrentCommunicationStatusEntry extends ownCommandEntry
 {
   public CommunicateType _CommunicateType;
   public boolean NorthCommunicateError;
   public boolean EastCommunicateError;
   public boolean SouthCommunicateError;
   public boolean WestCommunicateError;
 
   public ownCurrentCommunicationStatusEntry(byte[] deviceResultBuffer)
   {
     super(ownCommandBase.ownCommandType.IndexOf(deviceResultBuffer[0]), ownCommandBase.ownOperationObject.CurrentCommunicationStatus, deviceResultBuffer);
   }
 
   public ownCurrentCommunicationStatusEntry() {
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
 
   public static enum CommunicateType
   {
     NetCommunicate(0, "网络通信"), 
     FourEightFiveCommunicate(1, "485通信");
 
     private int idx;
     private String name;
 
     private CommunicateType(int Index, String Name) { this.idx = Index;
       this.name = Name; }
 
     public void setIndex(int Index)
     {
       this.idx = Index;
     }
 
     public int getIndex() {
       return this.idx;
     }
 
     public void setName(String Name) {
       this.name = Name;
     }
 
     public String getName() {
       return this.name;
     }
 
     public static CommunicateType IndexOf(int Index) {
       switch (Index) {
       case 1:
         return FourEightFiveCommunicate;
       }
       return NetCommunicate;
     }
   }
 }
