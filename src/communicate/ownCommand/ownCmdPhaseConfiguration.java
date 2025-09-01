package communicate.ownCommand;

import java.net.DatagramPacket;
import java.util.Vector;

import communicate.ownCommand.ownControlSchemeConfigurationEntry.ownControlSchemeControlMode;
import communicate.smpCommunicate.ownSignal;

public class ownCmdPhaseConfiguration extends ownCommandBase {

	private ownCmdPhaseConfiguration(ownCommandType CommandType, ownOperationObject OperationObject) 
	{
		super( CommandType, ownOperationObject.PhaseConfiguration );
	}
	public ownCmdPhaseConfiguration(ownCommandType CommandType) 
	{
		super( CommandType, ownOperationObject.PhaseConfiguration );
	}

	private ownControlSchemeControlMode queryMode;
	private int schemeNo;
	private int phaseNo;
	
	// 方法
	public ownPhaseConfigurationEntry getValue( ownCommunicateCore core, ownSignal signal, 
			ownControlSchemeControlMode QueryMode, int SchemeNo, int PhaseNo ) throws Exception
	{
		queryMode = QueryMode;
		schemeNo = SchemeNo;
		phaseNo = PhaseNo;
		return (ownPhaseConfigurationEntry)super.getValue(core, signal);
	}
	
	public ownPhaseConfigurationSetAnswer setValue( ownCommunicateCore core, ownSignal signal, ownPhaseConfigurationEntry Entry ) throws Exception 
	{
		return (ownPhaseConfigurationSetAnswer)super.setValue(core, signal, Entry);
	}

	public ownPhaseConfigurationSetAnswer deleteValue( ownCommunicateCore core, ownSignal signal, 
			ownControlSchemeControlMode ControlMode, int SchemeNo, int PhaseNo ) throws Exception
	{
		queryMode = ControlMode;
		schemeNo = SchemeNo;
		phaseNo = PhaseNo;
		return (ownPhaseConfigurationSetAnswer)super.deleteValue(core, signal);
	}

	
	protected byte[] BuildCommandPackage() throws Exception
	{
		if ( this.cmdType == ownCommandType.InquireRequest )
		{
			return new byte[] {
					(byte)this.getCommandType().getIndex(),
					(byte)this.getOperationObject().getIndex(),
					(byte)queryMode.getIndex(),
					(byte)schemeNo,
					(byte)phaseNo };
			
		}
		else if ( this.cmdType == ownCommandType.SetUpRequest )
		{
			ownPhaseConfigurationEntry entry = (ownPhaseConfigurationEntry)this.downloadEntry;
			Vector<Integer> buffer = new Vector<Integer>();
			
			buffer.add( this.getCommandType().getIndex() );
			buffer.add( this.getOperationObject().getIndex() );
			buffer.add( entry.ControlMode.getIndex() );
			buffer.add( ((Integer)entry.SchemeNo) );
			if ( entry.PedestrianButtonActivated )
			{
				buffer.add( entry.PhaseNo | 0x80 );
			}
			else
			{
				buffer.add( entry.PhaseNo & 0x7F );
			}
			
			if(entry.ControlMode==ownControlSchemeControlMode.Timing||entry.ControlMode==ownControlSchemeControlMode.LineCoordination
					||entry.ControlMode==ownControlSchemeControlMode.RegionalCoordination)
			{
				buffer.add( entry.PhaseGreenTime );
			}
			buffer.add( entry.GreenFlashTime );
			if(entry.ControlMode==ownControlSchemeControlMode.Sensing||entry.ControlMode==ownControlSchemeControlMode.AdaptiveControl)
			{
				buffer.add(entry.MinimumGreen);
				buffer.add(entry.MaximumGreen);
				buffer.add(entry.InductionInterval);
			}
			if(entry.ControlMode==ownControlSchemeControlMode.LineCoordination)
			{
				buffer.add(entry.CoordinationPhase?1:0);
				buffer.add(entry.PhaseDifference);
			}

			buffer.add( entry.YellowTime );
			buffer.add( entry.RedTime );
			buffer.add( entry.PedestrianSlowTime );
			buffer.add( entry.PedestrianEarlyTime );
			buffer.add( entry.PedestrianGreenTime );
			buffer.add( entry.PedestrianGreenFlashTime );
			buffer.add( entry.EastLightGroup.getValue() );
			buffer.add( entry.WestLightGroup.getValue() );
			buffer.add( entry.SouthLightGroup.getValue() );
			buffer.add( entry.NorthLightGroup.getValue() );
			
			return ConvertToByteArray( buffer );
		}
		else if ( this.cmdType == ownCommandType.DeleteOperation )
		{
			return new byte[] {
				(byte)this.cmdType.getIndex(),
				(byte)this.cmdOperationObject.getIndex(),
				(byte)this.queryMode.getIndex(),
				(byte)this.schemeNo,
				(byte)this.phaseNo
			};
		}
		else
		{
			return super.BuildCommandPackage();
		}
	}
	
	protected ownCommandEntry BuildResult ( DatagramPacket receivePacket ) throws Exception
	{
		if ( this.cmdType == ownCommandType.InquireRequest )
		{
			byte[] tmp = this.GetResultData( receivePacket );
			ownPhaseConfigurationEntry ret = new ownPhaseConfigurationEntry( tmp  );
			
			if ( ret.objType == ownCommandType.InquireSucceedAnswer )
			{
				ret.ControlMode = ownControlSchemeControlMode.IndexOf(((int)tmp[2] & 0xFF));
				ret.SchemeNo = ((int)tmp[3] & 0xFF);
				ret.PhaseNo = ((int)tmp[4] & 0xFF) & 0x7F;
				ret.PedestrianButtonActivated = ( ((int)tmp[4] & 0xFF) & 0x80 ) == 0x80;

				if(ret.ControlMode==ownControlSchemeControlMode.Timing||ret.ControlMode==ownControlSchemeControlMode.RegionalCoordination)
				{
					ret.PhaseGreenTime = ((int)tmp[5] & 0xFF);
					ret.GreenFlashTime = ((int)tmp[6] & 0xFF);
					ret.YellowTime = ((int)tmp[7] & 0xFF);
					ret.RedTime = ((int)tmp[8] & 0xFF);
					ret.PedestrianSlowTime = ((int)tmp[9] & 0xFF);
					ret.PedestrianEarlyTime = ((int)tmp[10] & 0xFF);
					ret.PedestrianGreenTime = ((int)tmp[11] & 0xFF);
					ret.PedestrianGreenFlashTime = ((int)tmp[12] & 0xFF);
					ret.EastLightGroup = new ownLanePassage( ((int)tmp[13] & 0xFF) );
					ret.WestLightGroup = new ownLanePassage( ((int)tmp[14] & 0xFF) );
					ret.SouthLightGroup = new ownLanePassage( ((int)tmp[15] & 0xFF) );
					ret.NorthLightGroup = new ownLanePassage( ((int)tmp[16] & 0xFF) );
				}
				else if(ret.ControlMode==ownControlSchemeControlMode.Sensing||ret.ControlMode==ownControlSchemeControlMode.AdaptiveControl)
				{
							
					ret.GreenFlashTime = ((int)tmp[5] & 0xFF);
					ret.MinimumGreen=((int)tmp[6] & 0xFF);
					ret.MaximumGreen=((int)tmp[7] & 0xFF);
					ret.InductionInterval=((int)tmp[8] & 0xFF);						
					ret.YellowTime = ((int)tmp[9] & 0xFF);
					ret.RedTime = ((int)tmp[10] & 0xFF);
					ret.PedestrianSlowTime = ((int)tmp[11] & 0xFF);
					ret.PedestrianEarlyTime = ((int)tmp[12] & 0xFF);
					ret.PedestrianGreenTime = ((int)tmp[13] & 0xFF);
					ret.PedestrianGreenFlashTime = ((int)tmp[14] & 0xFF);
					ret.EastLightGroup = new ownLanePassage( ((int)tmp[15] & 0xFF) );
					ret.WestLightGroup = new ownLanePassage( ((int)tmp[16] & 0xFF) );
					ret.SouthLightGroup = new ownLanePassage( ((int)tmp[17] & 0xFF) );
					ret.NorthLightGroup = new ownLanePassage( ((int)tmp[18] & 0xFF) );

				}
				else if(ret.ControlMode==ownControlSchemeControlMode.LineCoordination)
				{
					ret.PhaseGreenTime = ((int)tmp[5] & 0xFF);					
					ret.GreenFlashTime = ((int)tmp[6] & 0xFF);
					ret.CoordinationPhase=((int)tmp[7] & 0xFF)==1?true:false;
					ret.PhaseDifference=((int)tmp[8] & 0xFF);
					ret.YellowTime = ((int)tmp[9] & 0xFF);
					ret.RedTime = ((int)tmp[10] & 0xFF);
					ret.PedestrianSlowTime = ((int)tmp[11] & 0xFF);
					ret.PedestrianEarlyTime = ((int)tmp[12] & 0xFF);
					ret.PedestrianGreenTime = ((int)tmp[13] & 0xFF);
					ret.PedestrianGreenFlashTime = ((int)tmp[14] & 0xFF);
					ret.EastLightGroup = new ownLanePassage( ((int)tmp[15] & 0xFF) );
					ret.WestLightGroup = new ownLanePassage( ((int)tmp[16] & 0xFF) );
					ret.SouthLightGroup = new ownLanePassage( ((int)tmp[17] & 0xFF) );
					ret.NorthLightGroup = new ownLanePassage( ((int)tmp[18] & 0xFF) );
				}
			}
			
			return ret;
		}
		else if ( ( this.cmdType == ownCommandType.SetUpRequest ) || ( this.cmdType == ownCommandType.DeleteOperation ) )
		{
			return new ownPhaseConfigurationSetAnswer( this.GetResultData( receivePacket ) );
		}
		else
		{
			return super.BuildResult( receivePacket );
		}
	}


}
