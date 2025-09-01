 package communicate.ownCommand;
 
 public class ownDetectionPeriodEntry extends ownCommandEntry
 {
   public int Period;
   public int Sec4Backlight;
   public int version=1;    // default, 2 or higher is latest
 
   
   public final void setPorotocolVersion(int bufferlength)
   {
       System.out.println("buffer length="+bufferlength);
       switch(bufferlength)
       {
           case 4:
               version=1;
               break;
           case 5:
               version=2;
               break;
           default:
               version=1;
               break;
       }
   }
   public ownDetectionPeriodEntry(byte[] deviceResultBuffer)
   {    
        super(ownCommandBase.ownCommandType.IndexOf(deviceResultBuffer[0]), ownCommandBase.ownOperationObject.DetectionPeriod, deviceResultBuffer);
        setPorotocolVersion(this.devBuffer.length);
   }
   public ownDetectionPeriodEntry(byte[] deviceResultBuffer, int length)
   {
            super(ownCommandBase.ownCommandType.IndexOf(deviceResultBuffer[0]), ownCommandBase.ownOperationObject.DetectionPeriod, deviceResultBuffer);
            setPorotocolVersion(length);
   }
 
   public ownDetectionPeriodEntry()
   {
     this(new byte[] { (byte)ownCommandBase.ownCommandType.SetUpRequest.getIndex() });
   }
 
   @Override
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
 }
