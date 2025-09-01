 package communicate.ownCommand;
 
 import java.util.Vector;
 
 public class ownLightGroupBrightnessEntry extends ownCommandEntry
 {
   public Vector<LightGroupBrightnessEntry> LightGroupBrightnessEntryItems = new Vector();
 
   public ownLightGroupBrightnessEntry(byte[] deviceResultBuffer)
   {
     super(ownCommandBase.ownCommandType.IndexOf(deviceResultBuffer[0]), ownCommandBase.ownOperationObject.LightGroupBrightness, deviceResultBuffer);
   }
 
   public ownLightGroupBrightnessEntry() {
     this(new byte[] { (byte)ownCommandBase.ownCommandType.SetUpRequest.getIndex() });
   }
 
   public int LightGroupBrightnessEntryItemsCount()
   {
     return this.LightGroupBrightnessEntryItems.size();
   }
 
   public LightGroupBrightnessEntry NewItem()
   {
     return new LightGroupBrightnessEntry();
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
 
   public class LightGroupBrightnessEntry
   {
     public int LightGroupBrightnessNo;
     public int LightGroupBrightnessHour;
     public int LightGroupBrightnessMinute;
     public int LightGroupBrightnessSecond;
     public int LightGroupBrightnessLevel;
 
     public LightGroupBrightnessEntry()
     {
     }
   }
 }

