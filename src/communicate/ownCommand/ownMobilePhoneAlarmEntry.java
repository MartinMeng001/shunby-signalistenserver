 package communicate.ownCommand;
 
 import java.util.Vector;
 
 public class ownMobilePhoneAlarmEntry extends ownCommandEntry
 {
   public Vector<MobilePhoneItemEntry> MobilePhoneItems = new Vector();
 
   public ownMobilePhoneAlarmEntry(byte[] deviceResultBuffer)
   {
     super(ownCommandBase.ownCommandType.IndexOf(deviceResultBuffer[0]), ownCommandBase.ownOperationObject.MobilePhoneAlarm, deviceResultBuffer);
   }
 
   public ownMobilePhoneAlarmEntry() {
     this(new byte[] { (byte)ownCommandBase.ownCommandType.SetUpRequest.getIndex() });
   }
 
   public MobilePhoneItemEntry NewItem()
   {
     return new MobilePhoneItemEntry();
   }
   public int MobilePhoneItemsCount() {
     return this.MobilePhoneItems.size();
   }
 
   public String getErrorMessage()
   {
     if (this.objType == ownCommandBase.ownCommandType.InquireErrorAnswer)
     {
       switch (this.devBuffer[2]) {
       case 0:
         return "";
       case 1:
         return "消息长度错误。";
       case 2:
         return "手机编号不存在。";
       }return "未知错误。";
     }
 
     return "";
   }
 
   public class MobilePhoneItemEntry
   {
     public int MobilePhoneNo;
     public String MobilePhoneNumber;
 
     public MobilePhoneItemEntry()
     {
     }
   }
 }
