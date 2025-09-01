 package communicate.ownCommand;
 
 import java.util.Vector;
 
 public class ownTrafficGudiceScreenEntry extends ownCommandEntry
 {
   public Vector<ownTrafficGudiceScreen> screens = new Vector();
 
   public ownTrafficGudiceScreenEntry(byte[] deviceResultBuffer)
   {
     super(ownCommandBase.ownCommandType.IndexOf(deviceResultBuffer[0]), ownCommandBase.ownOperationObject.TrafficGudiceScreen, deviceResultBuffer);
   }
 
   public ownTrafficGudiceScreenEntry() {
     this(new byte[] { (byte)ownCommandBase.ownCommandType.SetUpRequest.getIndex() });
   }
 
   public int screensCount()
   {
     return this.screens.size();
   }
   public ownTrafficGudiceScreen NewownTrafficGudiceScreen() {
     return new ownTrafficGudiceScreen();
   }
   public String getErrorMessage() {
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
 
   public class ownTrafficGudiceScreen
   {
     public int screenNo;
     public String screenIP;
     public String screenPort;
 
     public ownTrafficGudiceScreen()
     {
     }
   }
 }
