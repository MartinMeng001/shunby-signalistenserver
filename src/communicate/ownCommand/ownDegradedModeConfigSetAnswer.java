 package communicate.ownCommand;
 
 public class ownDegradedModeConfigSetAnswer extends ownCommandAnswerBase
 {
   public ownDegradedModeConfigSetAnswer(byte[] deviceResultBuffer)
   {
     super(ownCommandBase.ownCommandType.IndexOf(deviceResultBuffer[0]), ownCommandBase.ownOperationObject.DegradedModeConfig, deviceResultBuffer);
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
