package communicate.ownCommand;

import java.net.DatagramPacket;
import java.util.Vector;

import communicate.smpCommunicate.ownSignal;

public class ownCmdBRTPhaseSetting extends ownCommandBase
{
	private int phaseNo;
   private ownCmdBRTPhaseSetting(ownCommandBase.ownCommandType CommandType, ownCommandBase.ownOperationObject OperationObject)
   {
     super(CommandType, ownCommandBase.ownOperationObject.BRTPhaseSetting);
   }
   public ownCmdBRTPhaseSetting(ownCommandBase.ownCommandType CommandType) 
   {
     super(CommandType, ownCommandBase.ownOperationObject.BRTPhaseSetting);
   }
   
   public ownBRTPhaseSettingEntry getValue(ownCommunicateCore core, ownSignal signal, int phaseNo) throws Exception
   {
	   this.phaseNo = phaseNo;
	   System.out.println("getValue");
	   return (ownBRTPhaseSettingEntry)super.getValue(core, signal);
   }
   public ownBRTPhaseSettingSetAnswer setValue(ownCommunicateCore core, ownSignal signal, ownBRTPhaseSettingEntry Entry) throws Exception 
   {
	   this.phaseNo = Entry.phaseNo;
	   return (ownBRTPhaseSettingSetAnswer)super.setValue(core, signal, Entry);
   }
   public ownBRTPhaseSettingSetAnswer deleteValue(ownCommunicateCore core, ownSignal signal, int phaseNo) throws Exception
   {
     this.phaseNo = phaseNo;
     return (ownBRTPhaseSettingSetAnswer)super.deleteValue(core, signal);
   }
   
   protected byte[] BuildCommandPackage() throws Exception 
   {
	   if (this.cmdType == ownCommandBase.ownCommandType.InquireRequest) 
	   {
		   System.out.println("BuildCommandPackage:"+getOperationObject().getIndex());
	       return new byte[] { (byte)getCommandType().getIndex(), (byte)getOperationObject().getIndex(), (byte)this.phaseNo };
	   }
	   if (this.cmdType == ownCommandBase.ownCommandType.SetUpRequest) 
	   {
		   ownBRTPhaseSettingEntry entry = (ownBRTPhaseSettingEntry)this.downloadEntry;
	       Vector buffer = new Vector();
	       ownBRTPhaseSettingEntry.ownPhaseConfiguration p = (ownBRTPhaseSettingEntry.ownPhaseConfiguration)entry.PhaseConfigurations.elementAt(0);
	       buffer.add(Integer.valueOf(getCommandType().getIndex()));
	       buffer.add(Integer.valueOf(getOperationObject().getIndex()));	 
	       buffer.add(Integer.valueOf(this.phaseNo));
	       buffer.add(Integer.valueOf(p.PhaseGreenTime));
	       buffer.add(Integer.valueOf(p.GreenFlashTime));
	       buffer.add(Integer.valueOf(p.YellowTime));
	       buffer.add(Integer.valueOf(p.YellowFlashTime));
	       buffer.add(Integer.valueOf(p.YellowHintAfterRedTime));
	       buffer.add(Integer.valueOf(p.AllredTime));
	       buffer.add(Integer.valueOf(p.PersonSlowOnTime));
	       buffer.add(Integer.valueOf(p.PersonEarlyOffTime));
	       buffer.add(Integer.valueOf(p.PersonGreenTime));
	       buffer.add(Integer.valueOf(p.PersonGreenFlashTime));

	       buffer.add(Integer.valueOf(p.NorthLightGroup.getValue()));
	       buffer.add(Integer.valueOf(p.EastLightGroup.getValue()));
	       buffer.add(Integer.valueOf(p.SouthLightGroup.getValue()));
	       buffer.add(Integer.valueOf(p.WestLightGroup.getValue()));
	       buffer.add(Integer.valueOf(p.NorthLightGroup2.getValue()));
	       buffer.add(Integer.valueOf(p.EastLightGroup2.getValue()));
	       buffer.add(Integer.valueOf(p.SouthLightGroup2.getValue()));
	       buffer.add(Integer.valueOf(p.WestLightGroup2.getValue()));

	       return ConvertToByteArray(buffer);
	   }
	   if (this.cmdType == ownCommandBase.ownCommandType.DeleteOperation) 
	   {
	       return new byte[] { (byte)this.cmdType.getIndex(),  (byte)this.cmdOperationObject.getIndex(), (byte)this.phaseNo };
	   }
	 
	   return super.BuildCommandPackage();
   }
   protected ownCommandEntry BuildResult(DatagramPacket receivePacket) throws Exception
   {
	   if (this.cmdType == ownCommandBase.ownCommandType.InquireRequest) 
	   {		   
		   byte[] tmp = GetResultData(receivePacket);
		   ownBRTPhaseSettingEntry ret = new ownBRTPhaseSettingEntry(tmp);
		   ownBRTPhaseSettingEntry.ownPhaseConfiguration phasedata=ret.NewPhaseConfiguration();
		   //System.out.println("InquireRequest:"+ret.objType);
		   if (ret.objType == ownCommandBase.ownCommandType.InquireSucceedAnswer)
		   {
			   //System.out.println("InquireSucceedAnswer:"+ret.objType);
			   ret.phaseNo = (tmp[2] & 0xFF);
			   phasedata.PhaseGreenTime = (tmp[3] & 0xFF);//System.out.println("PhaseGreenTime:"+ret.PhaseConfiguration.PhaseGreenTime);
			   phasedata.GreenFlashTime = (tmp[4] & 0xFF);
			   phasedata.YellowTime = (tmp[5] & 0xFF);
			   phasedata.YellowFlashTime = (tmp[6] & 0xFF);
			   phasedata.YellowHintAfterRedTime = (tmp[7] & 0xFF);
			   phasedata.AllredTime = (tmp[8] & 0xFF);
			   phasedata.PersonSlowOnTime = (tmp[9] & 0xFF);
			   phasedata.PersonEarlyOffTime = (tmp[10] & 0xFF);
			   phasedata.PersonGreenTime = (tmp[11] & 0xFF);//System.out.println("PersonGreenTime:"+ret.PhaseConfiguration.PersonGreenTime);
			   phasedata.PersonGreenFlashTime = (tmp[12] & 0xFF);
			   phasedata.NorthLightGroup = new ownLanePassage(tmp[13] & 0xFF);//System.out.println("BuildResult:1:"+tmp.length);
			   phasedata.EastLightGroup = new ownLanePassage(tmp[14] & 0xFF);//System.out.println("BuildResult:2");
			   phasedata.SouthLightGroup = new ownLanePassage(tmp[15] & 0xFF);//System.out.println("BuildResult:3");
			   phasedata.WestLightGroup = new ownLanePassage(tmp[16] & 0xFF);//System.out.println("BuildResult:4");
			   phasedata.NorthLightGroup2 = new ownLanePassage(tmp[17] & 0xFF);//System.out.println("BuildResult:5");
			   phasedata.EastLightGroup2 = new ownLanePassage(tmp[18] & 0xFF);//System.out.println("BuildResult:6");
			   phasedata.SouthLightGroup2 = new ownLanePassage(tmp[19] & 0xFF);//System.out.println("BuildResult:7");
			   phasedata.WestLightGroup2 = new ownLanePassage(tmp[20] & 0xFF);//System.out.println("BuildResult:8");
			   ret.PhaseConfigurations.clear();//System.out.println("BuildResult:9");
			   ret.PhaseConfigurations.add(phasedata);
			   //System.out.println("BuildResult:"+ret.PhaseConfigurations.size());
		   }
		   return ret;
	   }
	   if ((this.cmdType == ownCommandBase.ownCommandType.SetUpRequest) || (this.cmdType == ownCommandBase.ownCommandType.DeleteOperation)) 
	   {
		   return new ownBRTPhaseSettingSetAnswer(GetResultData(receivePacket));
	   }
	   return super.BuildResult(receivePacket);
   	}
}
