 package communicate.ownCommand;
 
 public class ownSecretDetectionConfigurationSetAnswer extends ownCommandAnswerBase
 {
   public ownSecretDetectionConfigurationSetAnswer(byte[] deviceResultBuffer)
   {
     super(ownCommandBase.ownCommandType.IndexOf(deviceResultBuffer[0]), ownCommandBase.ownOperationObject.SecretDetectionConfiguration, deviceResultBuffer);
   }
 
   public String getErrorMessage()
   {
     if (this.objType == ownCommandBase.ownCommandType.SetUpAnswer)
     {
       switch (this.devBuffer[2]) {
       case 0:
         return "";
       }return "未知错误。";
     }
 
     return "";
   }
 }
