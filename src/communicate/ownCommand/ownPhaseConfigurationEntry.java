package communicate.ownCommand;

import communicate.ownCommand.ownCommandBase.ownCommandType;
import communicate.ownCommand.ownCommandBase.ownOperationObject;
import communicate.ownCommand.ownControlSchemeConfigurationEntry.ownControlSchemeControlMode;

public class ownPhaseConfigurationEntry extends ownCommandEntry {

	public ownPhaseConfigurationEntry( byte[] deviceResultBuffer) 
	{
		super(ownCommandType.IndexOf(deviceResultBuffer[0]), ownOperationObject.PhaseConfiguration, deviceResultBuffer);
	}
	public ownPhaseConfigurationEntry( ) 
	{
		this( new byte[] { (byte)ownCommandType.SetUpRequest.getIndex() } );
	}

	public ownControlSchemeControlMode ControlMode;
	public int SchemeNo;
	public int PhaseNo;
	public boolean PedestrianButtonActivated;
	public int PhaseGreenTime;
	public int GreenFlashTime;
	public int YellowTime;
	public int RedTime;
	public int PedestrianSlowTime;
	public int PedestrianEarlyTime;
	public int PedestrianGreenTime;
	public int PedestrianGreenFlashTime;
	public ownLanePassage EastLightGroup;
	public ownLanePassage WestLightGroup;
	public ownLanePassage SouthLightGroup;
	public ownLanePassage NorthLightGroup;
	
	public int MinimumGreen;
	public int MaximumGreen;
	public int InductionInterval;
	
	public boolean CoordinationPhase;
	public int PhaseDifference;
	
	public String getErrorMessage() {
		if ( this.objType == ownCommandType.InquireErrorAnswer )
		{
			switch ( this.devBuffer[2] )
			{
				case 0 : return "";
				case 1 : return "方案不存在。";
				case 2 : return "相位不存在。";
				default : return "未知错误。";
			}
		}
		else
		{
			return "";
		}
	}

}
