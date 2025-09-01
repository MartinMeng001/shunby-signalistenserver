 package communicate.ownCommand;
 
 public class OwnConventionalCountdownSetAnswer extends ownCommandAnswerBase
 {
   public OwnConventionalCountdownSetAnswer(byte[] deviceResultBuffer)
   {
     super(ownCommandBase.ownCommandType.IndexOf(deviceResultBuffer[0]), ownCommandBase.ownOperationObject.ConventionalCountdownSet, deviceResultBuffer);
   }
 
   public String getErrorMessage()
   {
     if (this.objType == ownCommandBase.ownCommandType.SetUpAnswer)
     {
       switch (this.devBuffer[2]) {
       case 0:
         return "";
       case 1:
         return "长度有误。";
       case 2:
         return "波特率有误。";
       }return "未知错误。";
     }
 
     return "";
   }
 }
