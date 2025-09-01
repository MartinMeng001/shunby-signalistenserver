 package communicate.ownCommand;
 
 public class ownSystemComponentsSetAnswer extends ownCommandAnswerBase
 {
   public ownSystemComponentsSetAnswer(byte[] deviceResultBuffer)
   {
     super(ownCommandBase.ownCommandType.IndexOf(deviceResultBuffer[0]), ownCommandBase.ownOperationObject.SystemComponents, deviceResultBuffer);
   }
 
   public String getErrorMessage()
   {
     if (this.objType == ownCommandBase.ownCommandType.SetUpAnswer) {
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
