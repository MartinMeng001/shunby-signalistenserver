package communicate.ownCommand;

import java.util.Vector;

import communicate.ownCommand.ownControlSchemeConfigurationEntry.ownPhaseConfiguration;

public class ownBRTPhaseSettingEntry extends ownCommandEntry
{
   public ownBRTPhaseSettingEntry(byte[] deviceResultBuffer)
   {
     super(ownCommandBase.ownCommandType.IndexOf(deviceResultBuffer[0]), ownCommandBase.ownOperationObject.BRTPhaseSetting, deviceResultBuffer);
   }
   public ownBRTPhaseSettingEntry()
   {
     this(new byte[] { (byte)ownCommandBase.ownCommandType.SetUpRequest.getIndex() });
   }
   //public ownPhaseConfiguration PhaseConfiguration=new ownPhaseConfiguration();
   public final Vector<ownPhaseConfiguration> PhaseConfigurations = new Vector();
   public int phaseNo;
   public ownPhaseConfiguration NewPhaseConfiguration()
   {
	   return new ownPhaseConfiguration();
   }
   public class ownPhaseConfiguration
   {
     public int PhaseGreenTime;
     public int GreenFlashTime;
     public int YellowTime;
     public int YellowFlashTime;
     public int YellowHintAfterRedTime;
     public int AllredTime;

     public int PersonSlowOnTime;
     public int PersonEarlyOffTime;
     public int PersonGreenTime;
     public int PersonGreenFlashTime;

     public ownLanePassage EastLightGroup = new ownLanePassage(0);
     public ownLanePassage WestLightGroup = new ownLanePassage(0);
     public ownLanePassage SouthLightGroup = new ownLanePassage(0);
     public ownLanePassage NorthLightGroup = new ownLanePassage(0);
     public ownLanePassage EastLightGroup2 = new ownLanePassage(0);
     public ownLanePassage WestLightGroup2 = new ownLanePassage(0);
     public ownLanePassage SouthLightGroup2 = new ownLanePassage(0);
     public ownLanePassage NorthLightGroup2 = new ownLanePassage(0);
 
     public ownPhaseConfiguration()
     {
     }
   }
}
