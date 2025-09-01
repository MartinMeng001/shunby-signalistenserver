 package communicate.ownCommand;
 
 public class ownSecretDetectionConfigurationEntry extends ownCommandEntry
 {
   public boolean DetectionChanel1;
   public boolean DetectionChanel2;
   public boolean DetectionChanel3;
   public boolean DetectionChanel4;
 
   public ownSecretDetectionConfigurationEntry(byte[] deviceResultBuffer)
   {
     super(ownCommandBase.ownCommandType.IndexOf(deviceResultBuffer[0]), ownCommandBase.ownOperationObject.SecretDetectionConfiguration, deviceResultBuffer);
   }
 
   public ownSecretDetectionConfigurationEntry()
   {
     this(new byte[] { (byte)ownCommandBase.ownCommandType.SetUpRequest.getIndex() });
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
       }return "未知错误。";
     }
 
     return "";
   }
 }
