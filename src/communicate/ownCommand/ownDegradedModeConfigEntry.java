 package communicate.ownCommand;
 
 public class ownDegradedModeConfigEntry extends ownCommandEntry
 {
   public DegradedMode _DegradedMode;
 
   public ownDegradedModeConfigEntry(byte[] deviceResultBuffer)
   {
     super(ownCommandBase.ownCommandType.IndexOf(deviceResultBuffer[0]), ownCommandBase.ownOperationObject.DegradedModeConfig, deviceResultBuffer);
   }
 
   public ownDegradedModeConfigEntry() {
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
 
   public static enum DegradedMode {
     YellowFlash(1, "黄闪模式"), 
     Close(0, "关灯模式");
 
     private int idx;
     private String name;
 
     private DegradedMode(int Index, String Name) { this.idx = Index;
       this.name = Name; }
 
     public void setIndex(int Index)
     {
       this.idx = Index;
     }
 
     public int getIndex() {
       return this.idx;
     }
 
     public void setName(String Name) {
       this.name = Name;
     }
 
     public String getName() {
       return this.name;
     }
 
     public static DegradedMode IndexOf(int Index) {
       switch (Index) {
       case 1:
         return YellowFlash;
       }
       return Close;
     }
   }
 }
