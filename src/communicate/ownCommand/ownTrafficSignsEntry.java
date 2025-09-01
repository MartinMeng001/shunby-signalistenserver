 package communicate.ownCommand;
 
 import java.util.Vector;
 
 public class ownTrafficSignsEntry extends ownCommandEntry
 {
   public final Vector<ownTrafficSigns> TrafficSigns = new Vector();
 
   public ownTrafficSignsEntry(byte[] deviceResultBuffer)
   {
     super(ownCommandBase.ownCommandType.IndexOf(deviceResultBuffer[0]), ownCommandBase.ownOperationObject.TrafficSigns, deviceResultBuffer);
   }
 
   public ownTrafficSignsEntry() {
     this(new byte[] { (byte)ownCommandBase.ownCommandType.SetUpRequest.getIndex() });
   }
 
   public int PhaseCount()
   {
     return this.TrafficSigns.size();
   }
 
   public ownTrafficSigns NewTrafficSigns()
   {
     return new ownTrafficSigns();
   }
 
   public String getErrorMessage() {
     if (this.objType == ownCommandBase.ownCommandType.InquireErrorAnswer)
     {
       switch (this.devBuffer[2]) {
       case 0:
         return "";
       case 1:
         return "消息长度错误。";
       case 2:
         return "交通标志不存在。";
       case 3:
         return "超出范围。";
       }return "未知错误。";
     }
 
     return "";
   }
 
   public class ownTrafficSigns
   {
     public int Number;
     public int Type;
     public boolean Enabled;
     public int IOGroupNumber;
     public int IONumber;
     public int DayplanNo;
 
     public ownTrafficSigns()
     {
     }
   }
 }
