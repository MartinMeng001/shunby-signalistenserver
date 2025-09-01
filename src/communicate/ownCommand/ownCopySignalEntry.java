 package communicate.ownCommand;
 
 public class ownCopySignalEntry extends ownCommandEntry
 {
   public OperationType _OperationType;
 
   public ownCopySignalEntry(byte[] deviceResultBuffer)
   {
     super(ownCommandBase.ownCommandType.IndexOf(deviceResultBuffer[0]), ownCommandBase.ownOperationObject.CopySignal, deviceResultBuffer);
   }
 
   public ownCopySignalEntry() {
     this(new byte[] { (byte)ownCommandBase.ownCommandType.SetUpRequest.getIndex() });
   }
 
   public static enum OperationType
   {
     WaitFtp(1, "通知信号机准备好拷贝文件，等待ftp获取"), 
     UpdateData(2, "通知信号机利用下载的拷贝文件，更新配置");
 
     private int idx;
     private String name;
 
     private OperationType(int Index, String Name) { this.idx = Index;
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
 
     public static OperationType IndexOf(int Index) {
       switch (Index) {
       case 1:
         return WaitFtp;
       case 2:
         return UpdateData;
       }
       return WaitFtp;
     }
   }
 }
