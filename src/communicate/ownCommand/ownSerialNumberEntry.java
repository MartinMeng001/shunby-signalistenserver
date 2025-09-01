 package communicate.ownCommand;
 
 public class ownSerialNumberEntry extends ownCommandEntry
 {
   public String masterControlBoradNO;
   public String outputBoradNO1;
   public String outputBoradNO2;
   public String outputBoradNO3;
   public String outputBoradNO4;
   public String faultDetectionNO;
   public String collectionBoardNO;
 
   public ownSerialNumberEntry(byte[] deviceResultBuffer)
   {
     super(ownCommandBase.ownCommandType.IndexOf(deviceResultBuffer[0]), ownCommandBase.ownOperationObject.SerialNumber, deviceResultBuffer);
   }
 
   public void setMasterControlBoardNO(byte b1, byte b2, byte b3, byte b4, byte b5, byte b6, byte b7, byte b8) {
	   masterControlBoradNO = String.format("设备号:[%02X-%02X-%02X-%02X-%02X-%02X-%02X-%02X]", b1, b2, b3, b4, b5, b6, b7, b8);
   }
   public void setOutputBoardNO1(byte b1, byte b2, byte b3, byte b4, byte b5, byte b6) {
	   outputBoradNO1 = String.format(" 输出板1:[%02d%02d-%02d-%02d %02d:%02d]", b1, b2, b3, b4, b5, b6);
   }
   public void setOutputBoardNO2(byte b1, byte b2, byte b3, byte b4, byte b5, byte b6) {
	   outputBoradNO2 = String.format(" 输出板2:[%02d%02d-%02d-%02d %02d:%02d]", b1, b2, b3, b4, b5, b6);
   }
   public void setOutputBoardNO3(byte b1, byte b2, byte b3, byte b4, byte b5, byte b6) {
	   outputBoradNO3 = String.format(" 输出板3:[%02d%02d-%02d-%02d %02d:%02d]", b1, b2, b3, b4, b5, b6);
   }
   public void setOutputBoardNO4(byte b1, byte b2, byte b3, byte b4, byte b5, byte b6) {
	   outputBoradNO4 = String.format(" 输出板4:[%02d%02d-%02d-%02d %02d:%02d]", b1, b2, b3, b4, b5, b6);
   }
   public void setFaultDetectionBoard(byte b1, byte b2, byte b3, byte b4, byte b5, byte b6) {
	   outputBoradNO4 = String.format(" 故障检测板:[%02d%02d-%02d-%02d %02d:%02d]", b1, b2, b3, b4, b5, b6);
   }
   public void setCollectionBoard(byte b1, byte b2, byte b3, byte b4, byte b5, byte b6) {
	   collectionBoardNO = String.format("车检板:[%02d%02d-%02d-%02d %02d:%02d]", b1, b2, b3, b4, b5, b6);
   }
   
   public String getErrorMessage()
   {
     if (this.objType == ownCommandBase.ownCommandType.InquireErrorAnswer) {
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
