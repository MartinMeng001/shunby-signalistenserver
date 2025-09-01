 package communicate.ownCommand;
 
 public class ownCopySignalSetAnswer extends ownCommandAnswerBase
 {
   public ownCopySignalSetAnswer(byte[] deviceResultBuffer)
   {
     super(ownCommandBase.ownCommandType.IndexOf(deviceResultBuffer[0]), ownCommandBase.ownOperationObject.CopySignal, deviceResultBuffer);
   }
 
   public String getErrorMessage() {
     if (this.objType == ownCommandBase.ownCommandType.SetUpAnswer)
     {
       switch (this.devBuffer[2]) {
       case 0:
         return "";
       case 1:
         return "长度有误。";
       case 2:
         return "操作值有误。";
       }return "未知错误。";
     }
 
     return "";
   }
 }
