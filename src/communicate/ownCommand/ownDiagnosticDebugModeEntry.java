 package communicate.ownCommand;
 
 public class ownDiagnosticDebugModeEntry extends ownCommandEntry
 {
   public DebugMode DiagnosticDebugMode;
   public int lightTroubleDet=0;
   public int greenCrashDet=0;
   public int redOffDet=0;
   public int redGreenSametimeDet=0;
   public byte detbyte=0;
 
   public ownDiagnosticDebugModeEntry(byte[] deviceResultBuffer)
   {
     super(ownCommandBase.ownCommandType.IndexOf(deviceResultBuffer[0]), ownCommandBase.ownOperationObject.DiagnosticDebugMode, deviceResultBuffer);
   }
 
   public ownDiagnosticDebugModeEntry() {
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
 
   public static enum DebugMode
   {
     Close(0), Open(1), Debug(2);
 
     private int idx;
 
     private DebugMode(int Index)
     {
       this.idx = Index;
     }
     public void setIndex(int Index) {
       this.idx = Index; } 
     public int getIndex() { return this.idx; }
 
     public static DebugMode IndexOf(int Index) throws Exception
     {
       switch (Index) {
       case 0:
         return Close;
       case 1:
         return Open;
       case 2:
         return Debug;
       }return Close;
     }
   }
 }
