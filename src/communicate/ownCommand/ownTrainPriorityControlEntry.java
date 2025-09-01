 package communicate.ownCommand;
 
 import java.util.Vector;
 
 public class ownTrainPriorityControlEntry extends ownCommandEntry
 {
   public boolean TrainPriorityConfigurationed;
   public boolean TrainPriorityEnabled;
   public int[] DetectionChannel = new int[4];
   public Vector<trainScheme> trainSchemes = new Vector();
 
   public ownTrainPriorityControlEntry(byte[] deviceResultBuffer)
   {
     super(ownCommandBase.ownCommandType.IndexOf(deviceResultBuffer[0]), ownCommandBase.ownOperationObject.TrainPriorityControl, deviceResultBuffer);
   }
 
   public ownTrainPriorityControlEntry() {
     this(new byte[] { (byte)ownCommandBase.ownCommandType.SetUpRequest.getIndex() });
   }
 
   public trainScheme newtrainScheme()
   {
     return new trainScheme();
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
 
   public class trainScheme
   {
     public Integer trainschemeBefore;
     public Integer trainschemeIng;
     public Integer trainschemeAfter;
 
     public trainScheme()
     {
     }
   }
 }
