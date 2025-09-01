 package communicate.ownCommand;
 
 public class ownChannelDetectionConfigurationSetAnswer extends ownCommandAnswerBase
 {
   public ownChannelDetectionConfigurationSetAnswer(byte[] deviceResultBuffer)
   {
     super(ownCommandBase.ownCommandType.IndexOf(deviceResultBuffer[0]), ownCommandBase.ownOperationObject.ChannelDetectionConfiguration, deviceResultBuffer);
   }
 
   public String getErrorMessage()
   {
     if (this.objType == ownCommandBase.ownCommandType.SetUpAnswer)
     {
       switch (this.devBuffer[2]) {
       case 0:
         return "";
       case 1:
         return "设置失败。";
       }return "未知错误。";
     }
 
     return "";
   }
 }
