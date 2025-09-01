 package communicate.ownCommand;
 
 public class ownInductionInfoControlAnswer extends ownCommandAnswerBase
 {
   public ownInductionInfoControlAnswer(byte[] deviceResultBuffer)
   {
     super(ownCommandBase.ownCommandType.IndexOf(deviceResultBuffer[0]), ownCommandBase.ownOperationObject.InductionInfoControl, deviceResultBuffer);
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
         return "诱导信息不存在。";
       }return "未知错误。";
     }
 
     return "";
   }
 }
