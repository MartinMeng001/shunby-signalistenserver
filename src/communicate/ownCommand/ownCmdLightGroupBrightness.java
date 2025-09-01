 package communicate.ownCommand;
 
 import communicate.smpCommunicate.ownSignal;
 import java.net.DatagramPacket;
 import java.util.Vector;
 
 public class ownCmdLightGroupBrightness extends ownCommandBase
 {
   private ownCmdLightGroupBrightness(ownCommandBase.ownCommandType CommandType, ownCommandBase.ownOperationObject OperationObject)
   {
     super(CommandType, ownCommandBase.ownOperationObject.LightGroupBrightness);
   }
 
   public ownCmdLightGroupBrightness(ownCommandBase.ownCommandType CommandType) {
     super(CommandType, ownCommandBase.ownOperationObject.LightGroupBrightness);
   }
 
   public ownLightGroupBrightnessEntry getValue(ownCommunicateCore core, ownSignal signal)
     throws Exception
   {
     return (ownLightGroupBrightnessEntry)super.getValue(core, signal);
   }
 
   public ownLightGroupBrightnessAnswer setValue(ownCommunicateCore core, ownSignal signal, ownLightGroupBrightnessEntry Entry) throws Exception
   {
     return (ownLightGroupBrightnessAnswer)super.setValue(core, signal, Entry);
   }
 
   protected byte[] BuildCommandPackage() throws Exception
   {
     if (this.cmdType == ownCommandBase.ownCommandType.InquireRequest)
     {
       return new byte[] { 
         (byte)getCommandType().getIndex(), 
         (byte)getOperationObject().getIndex() };
     }
 
     if (this.cmdType == ownCommandBase.ownCommandType.SetUpRequest)
     {
       ownLightGroupBrightnessEntry entry = (ownLightGroupBrightnessEntry)this.downloadEntry;
       Vector buffer = new Vector();
 
       buffer.add(Integer.valueOf(getCommandType().getIndex()));
       buffer.add(Integer.valueOf(getOperationObject().getIndex()));
       buffer.add(Integer.valueOf(entry.LightGroupBrightnessEntryItemsCount()));
 
       for (int i = 0; i < entry.LightGroupBrightnessEntryItemsCount(); i++)
       {
         buffer.add(Integer.valueOf(((ownLightGroupBrightnessEntry.LightGroupBrightnessEntry)entry.LightGroupBrightnessEntryItems.elementAt(i)).LightGroupBrightnessHour));
         buffer.add(Integer.valueOf(((ownLightGroupBrightnessEntry.LightGroupBrightnessEntry)entry.LightGroupBrightnessEntryItems.elementAt(i)).LightGroupBrightnessMinute));
         buffer.add(Integer.valueOf(((ownLightGroupBrightnessEntry.LightGroupBrightnessEntry)entry.LightGroupBrightnessEntryItems.elementAt(i)).LightGroupBrightnessSecond));
         buffer.add(Integer.valueOf(((ownLightGroupBrightnessEntry.LightGroupBrightnessEntry)entry.LightGroupBrightnessEntryItems.elementAt(i)).LightGroupBrightnessLevel));
       }
 
       return ConvertToByteArray(buffer);
     }
 
     return super.BuildCommandPackage();
   }
 
   protected ownCommandEntry BuildResult(DatagramPacket receivePacket)
     throws Exception
   {
     if (this.cmdType == ownCommandBase.ownCommandType.InquireRequest)
     {
       byte[] tmp = GetResultData(receivePacket);
       ownLightGroupBrightnessEntry ret = new ownLightGroupBrightnessEntry(tmp);
 
       if (ret.objType == ownCommandBase.ownCommandType.InquireSucceedAnswer)
       {
    	   ret.LightGroupBrightnessEntryItems.clear();
         for (int i = 3; i < tmp.length; i++)
         {
           ownLightGroupBrightnessEntry.LightGroupBrightnessEntry e = ret.NewItem();
           e.LightGroupBrightnessNo = (tmp[i] & 0xFF);
           e.LightGroupBrightnessHour = (tmp[(i + 1)] & 0xFF);
           e.LightGroupBrightnessMinute = (tmp[(i + 2)] & 0xFF);
           e.LightGroupBrightnessSecond = (tmp[(i + 3)] & 0xFF);
           e.LightGroupBrightnessLevel = (tmp[(i + 4)] & 0xFF);
           ret.LightGroupBrightnessEntryItems.add(e);
           i += 4;
         }
 
       }
 
       return ret;
     }
     if (this.cmdType == ownCommandBase.ownCommandType.SetUpRequest)
     {
       return new ownLightGroupBrightnessAnswer(GetResultData(receivePacket));
     }
 
     return super.BuildResult(receivePacket);
   }
 }
