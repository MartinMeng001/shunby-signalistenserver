 package communicate.ownCommand;
 
 import communicate.smpCommunicate.ownSignal;
 import java.net.DatagramPacket;
import java.util.Vector;
 
 public class ownCmdBasicParameterSettings extends ownCommandBase
 {
   private ownCmdBasicParameterSettings(ownCommandBase.ownCommandType CommandType, ownCommandBase.ownOperationObject OperationObject)
   {
     super(CommandType, ownCommandBase.ownOperationObject.BasicParameterSettings);
   }
 
   public ownCmdBasicParameterSettings(ownCommandBase.ownCommandType CommandType) {
     super(CommandType, ownCommandBase.ownOperationObject.BasicParameterSettings);
   }
 
   public ownBasicParameterSettingsEntry getValue(ownCommunicateCore core, ownSignal signal) throws Exception
   {
     return (ownBasicParameterSettingsEntry)super.getValue(core, signal);
   }
 
   public ownBasicParameterSettingsSetAnswer setValue(ownCommunicateCore core, ownSignal signal, ownBasicParameterSettingsEntry Entry) throws Exception {
     return (ownBasicParameterSettingsSetAnswer)super.setValue(core, signal, Entry);
   }
 
   protected byte[] BuildCommandPackage() throws Exception {
	   try
	   {
		   if (this.cmdType == ownCommandBase.ownCommandType.InquireRequest)return super.BuildCommandPackage();
		   if (this.cmdType == ownCommandBase.ownCommandType.SetUpRequest) {
			   ownBasicParameterSettingsEntry entry = (ownBasicParameterSettingsEntry)this.downloadEntry;
			   Vector<Integer> buffer = new Vector<Integer>();
 
			   buffer.add(Integer.valueOf(getCommandType().getIndex()));
			   buffer.add(Integer.valueOf(getOperationObject().getIndex()));
 
		       buffer.add(Integer.valueOf(entry.FanStartLowerLimit));
		       buffer.add(Integer.valueOf(entry.FanStartUpperLimit));
		       buffer.add(Integer.valueOf(entry.HeaterStartLowerLimit));
		       buffer.add(Integer.valueOf(entry.HeaterStartUpperLimit));
		       buffer.add(Integer.valueOf(entry.EnableGPS ? 1 : 0));
		       buffer.add(Integer.valueOf(entry.StartYellowFlashTime));
		       buffer.add(Integer.valueOf(entry.StartFullRedTime));
		       buffer.add(Integer.valueOf(entry.ClearWaittingTime));
		       buffer.add(Integer.valueOf(entry.ClearWaittingMaxDuration));
		       buffer.add(Integer.valueOf(entry.PedestrianCrossingButtonResponseFreq));
		       buffer.add(Integer.valueOf(entry.PedestrianTwiceCrossingTimeDiff));
		       buffer.add(Integer.valueOf(entry.BlinkingFreq));
		       buffer.add(Integer.valueOf(entry.DutyCycle.First));
		       buffer.add(Integer.valueOf(entry.DutyCycle.Last));
		       if(entry.RemoteControlId!=255)buffer.add(Integer.valueOf(entry.RemoteControlId));	// some protocol don't support the data
		       if(entry.Fieldcode!=255)buffer.add(Integer.valueOf(entry.Fieldcode));				// some protocol don't support the data
		       return ConvertToByteArray(buffer);
		     }	     
	   }
	   catch(Exception e)
	   {
		   System.out.println(e.toString());
	   }
	   return super.BuildCommandPackage();
   }
 
   protected ownCommandEntry BuildResult(DatagramPacket receivePacket) throws Exception
   {
     if (this.cmdType == ownCommandBase.ownCommandType.InquireRequest) {
       byte[] tmp = GetResultData(receivePacket);
       ownBasicParameterSettingsEntry ret = new ownBasicParameterSettingsEntry(tmp);
 
       if (ret.objType == ownCommandBase.ownCommandType.InquireSucceedAnswer)
       {
    	   //if(tmp.length==16)
         ret.FanStartLowerLimit = tmp[2];
         ret.FanStartUpperLimit = tmp[3];
         ret.HeaterStartLowerLimit = tmp[4];
         ret.HeaterStartUpperLimit = tmp[5];
         ret.EnableGPS = ((tmp[6] & 0xFF) == 1);
         ret.StartYellowFlashTime = (tmp[7] & 0xFF);
         ret.StartFullRedTime = (tmp[8] & 0xFF);
         ret.ClearWaittingTime = (tmp[9] & 0xFF);
         ret.ClearWaittingMaxDuration = (tmp[10] & 0xFF);
         ret.PedestrianCrossingButtonResponseFreq = (tmp[11] & 0xFF);
         ret.PedestrianTwiceCrossingTimeDiff = (tmp[12] & 0xFF);
         ret.BlinkingFreq = (tmp[13] & 0xFF);
         ret.DutyCycle = new ownProportion(new byte[] { (byte)(tmp[14] & 0xFF), (byte)(tmp[15] & 0xFF) });
         if(tmp.length>16)ret.RemoteControlId=(tmp[16]&0xFF);else ret.RemoteControlId=255;
         if(tmp.length>17)ret.Fieldcode=(tmp[17]&0xFF);else ret.Fieldcode=255;
       }
 
       return ret;
     }if (this.cmdType == ownCommandBase.ownCommandType.SetUpRequest) {
       return new ownBasicParameterSettingsSetAnswer(GetResultData(receivePacket));
     }
     return super.BuildResult(receivePacket);
   }
 }
