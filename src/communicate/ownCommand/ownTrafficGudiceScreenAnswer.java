 package communicate.ownCommand;
 
 public class ownTrafficGudiceScreenAnswer extends ownCommandAnswerBase
 {
   public ownTrafficGudiceScreenAnswer(byte[] deviceResultBuffer)
   {
     super(ownCommandBase.ownCommandType.IndexOf(deviceResultBuffer[0]), ownCommandBase.ownOperationObject.TrafficGudiceScreen, deviceResultBuffer);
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
         return "超出最大数。";
       }
       return "未知错误。";
     }
 
     if (this.objType == ownCommandBase.ownCommandType.DeleteAnswer)
     {
       switch (this.devBuffer[2]) {
       case 0:
         return "";
       case 1:
         return "消息长度错误。";
       case 2:
         return "编号不存在。";
       }return "未知错误。";
     }
 
     return "";
   }
 }
