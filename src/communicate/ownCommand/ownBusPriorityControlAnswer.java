 package communicate.ownCommand;
 
 public class ownBusPriorityControlAnswer extends ownCommandAnswerBase
 {
   public ownBusPriorityControlAnswer(byte[] deviceResultBuffer)
   {
     super(ownCommandBase.ownCommandType.IndexOf(deviceResultBuffer[0]), ownCommandBase.ownOperationObject.BusPriorityControl, deviceResultBuffer);
   }
 
   public String getErrorMessage()
   {
     if (this.objType == ownCommandBase.ownCommandType.SetUpAnswer)
     {
       switch (this.devBuffer[2]) {
       case 0:
         return "";
       case 1:
         return "消息长度错误。";
       case 2:
         return "公交优先数已经达到最大值。";
       }return "未知错误。";
     }
 
     if (this.objType == ownCommandBase.ownCommandType.DeleteOperation)
     {
       switch (this.devBuffer[2]) {
       case 0:
         return "";
       case 1:
         return "消息长度错误。";
       case 2:
         return "公交路线ID不存在。";
       }return "未知错误。";
     }
 
     return "";
   }
 }
