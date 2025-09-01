 package communicate.ownCommand;
 
 public class ownControlPriorityEntry extends ownCommandEntry
 {
   public boolean ConfigurationHRCD;
   public boolean EnabledHRCD;
   public int Role1;
   public int Role2;
   public int Role3;
   public int Role4;
   public int Role5;
   public int Role6;
   public int Role7;
   public int Role8;
   public int Role9;
   public int Role10;
   public int Role11;
   public int Role12;
   public int Role13;
   public int Role14;
 
   public ownControlPriorityEntry(byte[] deviceResultBuffer)
   {
     super(ownCommandBase.ownCommandType.IndexOf(deviceResultBuffer[0]), ownCommandBase.ownOperationObject.ControlPriority, deviceResultBuffer);
   }
 
   public ownControlPriorityEntry() {
     this(new byte[] { (byte)ownCommandBase.ownCommandType.SetUpRequest.getIndex() });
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
 
   public static enum ownControlPriorityMode
   {
     ConfigurationTrain(1), 
     ActivationTrain(2), 
     ConfigurationBus(4), 
     ActivationBus(8), 
     ConfigurationHandheldRemote(16), 
     ActivationHandheldRemote(32), 
     None(0);
 
     private int idx;
 
     private ownControlPriorityMode(int Index)
     {
       this.idx = Index;
     }
     public void setIndex(int Index) {
       this.idx = Index; } 
     public int getIndex() { return this.idx; }
 
     public static ownControlPriorityMode IndexOf(int Index)
     {
       switch (Index) {
       case 1:
         return ConfigurationTrain;
       case 2:
         return ActivationTrain;
       case 4:
         return ConfigurationBus;
       case 8:
         return ActivationBus;
       case 16:
         return ConfigurationHandheldRemote;
       case 32:
         return ActivationHandheldRemote;
       }return ConfigurationTrain;
     }
   }
 }
