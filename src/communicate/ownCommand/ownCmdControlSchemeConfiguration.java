package communicate.ownCommand;

import java.net.DatagramPacket;
import java.util.Vector;

import communicate.ownCommand.ownControlSchemeConfigurationEntry.ownControlSchemeControlMode;
import communicate.ownCommand.ownControlSchemeConfigurationEntry.ownPhaseConfiguration;
import communicate.smpCommunicate.ownSignal;

public class ownCmdControlSchemeConfiguration extends ownCommandBase {

	private ownCmdControlSchemeConfiguration(ownCommandType CommandType, ownOperationObject OperationObject) 
	{
		super( CommandType, ownOperationObject.ControlSchemeConfiguration );
	}
	public ownCmdControlSchemeConfiguration(ownCommandType CommandType ) 
	{
		super( CommandType, ownOperationObject.ControlSchemeConfiguration );
	}
	
	private ownControlSchemeControlMode queryMode;
	private int schemeNo;
	
	//方法
	public ownControlSchemeConfigurationEntry getValue( ownCommunicateCore core, ownSignal signal, 
			ownControlSchemeControlMode QueryMode, int SchemeNo ) throws Exception
	{
		queryMode = QueryMode;
		schemeNo = SchemeNo;
		return (ownControlSchemeConfigurationEntry)super.getValue(core, signal);
	}
	
	public ownControlSchemeConfigurationSetAnswer setValue( ownCommunicateCore core, ownSignal signal, ownControlSchemeConfigurationEntry Entry ) throws Exception 
	{
		return (ownControlSchemeConfigurationSetAnswer)super.setValue(core, signal, Entry);
	}

	public ownControlSchemeConfigurationSetAnswer deleteValue( ownCommunicateCore core, ownSignal signal, 
			ownControlSchemeControlMode ControlMode, int SchemeNo ) throws Exception
	{
		queryMode = ControlMode;
		schemeNo = SchemeNo;
		return (ownControlSchemeConfigurationSetAnswer)super.deleteValue(core, signal);
	}
	
	protected byte[] BuildCommandPackage() throws Exception
	{
		if ( this.cmdType == ownCommandType.InquireRequest )
		{
			return new byte[] {
					(byte)this.getCommandType().getIndex(),
					(byte)this.getOperationObject().getIndex(),
					(byte)queryMode.getIndex(),
					(byte)schemeNo };
			
		}
		else if ( this.cmdType == ownCommandType.SetUpRequest )
		{
			ownControlSchemeConfigurationEntry entry = (ownControlSchemeConfigurationEntry)this.downloadEntry;
			Vector<Integer> buffer = new Vector<Integer>();
			
			buffer.add( this.getCommandType().getIndex() );
			buffer.add( this.getOperationObject().getIndex() );
			buffer.add( entry.ControlMode.getIndex() );
			buffer.add( ((Integer)entry.SchemeNo) );
			buffer.add( entry.PhaseCount() );
			
			for ( int i = 0; i < entry.PhaseCount(); i++ )
			{
				ownPhaseConfiguration p = entry.PhaseConfigurations.elementAt(i);
				
				if(entry.ControlMode==ownControlSchemeControlMode.Timing||entry.ControlMode==ownControlSchemeControlMode.LineCoordination
						||entry.ControlMode==ownControlSchemeControlMode.RegionalCoordination)
				{
					buffer.add( p.PhaseGreenTime );
				}
				buffer.add( p.GreenFlashTime );
				if(entry.ControlMode==ownControlSchemeControlMode.Sensing||entry.ControlMode==ownControlSchemeControlMode.AdaptiveControl)
				{
					buffer.add(p.MinimumGreen);
					buffer.add(p.MaximumGreen);
					buffer.add(p.InductionInterval);
				}
				if(entry.ControlMode==ownControlSchemeControlMode.LineCoordination)
				{
					buffer.add(p.CoordinationPhase?1:0);
					buffer.add(p.PhaseDifference);
				}
				buffer.add( p.YellowTime );
				buffer.add( p.RedTime );
				buffer.add( p.PedestrianSlowTime );
				buffer.add( p.PedestrianEarlyTime );
				buffer.add( p.PedestrianGreenTime );
				buffer.add( p.PedestrianGreenFlashTime );
				buffer.add( p.NorthLightGroup.getValue() );
				buffer.add( p.EastLightGroup.getValue() );
				buffer.add( p.SouthLightGroup.getValue() );
				buffer.add( p.WestLightGroup.getValue() );
				buffer.add( p.PedestrianButtonActivated ? 1 : 0 );
			}
			
			return ConvertToByteArray( buffer );
		}
		else if ( this.cmdType == ownCommandType.DeleteOperation )
		{
			return new byte[] {
				(byte)this.cmdType.getIndex(),
				(byte)this.cmdOperationObject.getIndex(),
				(byte)this.queryMode.getIndex(),
				(byte)this.schemeNo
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
			ownControlSchemeConfigurationEntry ret = new ownControlSchemeConfigurationEntry( tmp  );
			
			if ( ret.objType == ownCommandType.InquireSucceedAnswer )
			{
				ret.ControlMode = ownControlSchemeControlMode.IndexOf(((int)tmp[2] & 0xFF));
				ret.SchemeNo = ((int)tmp[3] & 0xFF);
				int i = 5;
				int phase = 0;
				while ( phase < tmp[4] )
				{
					ownPhaseConfiguration p = ret.NewPhaseConfiguration();
					if(ret.ControlMode==ownControlSchemeControlMode.Timing||ret.ControlMode==ownControlSchemeControlMode.RegionalCoordination)
					{
						p.PhaseGreenTime = ((int)tmp[i] & 0xFF);					
						p.GreenFlashTime = ((int)tmp[i + 1] & 0xFF);
						p.YellowTime = ((int)tmp[i + 2] & 0xFF);
						p.RedTime = ((int)tmp[i + 3] & 0xFF);
						p.PedestrianSlowTime = ((int)tmp[i + 4] & 0xFF);
						p.PedestrianEarlyTime = ((int)tmp[i + 5] & 0xFF);
						p.PedestrianGreenTime = ((int)tmp[i + 6] & 0xFF);
						p.PedestrianGreenFlashTime = ((int)tmp[i + 7] & 0xFF);
						p.NorthLightGroup = new ownLanePassage( ((int)tmp[i + 8] & 0xFF) );
						p.EastLightGroup = new ownLanePassage( ((int)tmp[i + 9] & 0xFF) );
						p.SouthLightGroup = new ownLanePassage( ((int)tmp[i + 10] & 0xFF) );
						p.WestLightGroup = new ownLanePassage( ((int)tmp[i + 11] & 0xFF) );
						p.PedestrianButtonActivated = ((int)tmp[i + 12] & 0xFF) == 1;
						
						i = i + 13;
					}
					else if(ret.ControlMode==ownControlSchemeControlMode.Sensing||ret.ControlMode==ownControlSchemeControlMode.AdaptiveControl)
					{
								
						p.GreenFlashTime = ((int)tmp[i] & 0xFF);
						p.MinimumGreen=((int)tmp[i+1] & 0xFF);
						p.MaximumGreen=((int)tmp[i+2] & 0xFF);
						p.InductionInterval=((int)tmp[i+3] & 0xFF);						
						p.YellowTime = ((int)tmp[i + 4] & 0xFF);
						p.RedTime = ((int)tmp[i + 5] & 0xFF);
						p.PedestrianSlowTime = ((int)tmp[i + 6] & 0xFF);
						p.PedestrianEarlyTime = ((int)tmp[i + 7] & 0xFF);
						p.PedestrianGreenTime = ((int)tmp[i + 8] & 0xFF);
						p.PedestrianGreenFlashTime = ((int)tmp[i + 9] & 0xFF);
						p.NorthLightGroup = new ownLanePassage( ((int)tmp[i + 10] & 0xFF) );
						p.EastLightGroup = new ownLanePassage( ((int)tmp[i + 11] & 0xFF) );
						p.SouthLightGroup = new ownLanePassage( ((int)tmp[i + 12] & 0xFF) );
						p.WestLightGroup = new ownLanePassage( ((int)tmp[i + 13] & 0xFF) );
						p.PedestrianButtonActivated = ((int)tmp[i + 14] & 0xFF) == 1;
						
						i = i + 15;
					}
					else if(ret.ControlMode==ownControlSchemeControlMode.LineCoordination)
					{
						p.PhaseGreenTime = ((int)tmp[i] & 0xFF);					
						p.GreenFlashTime = ((int)tmp[i + 1] & 0xFF);
						p.CoordinationPhase=((int)tmp[i + 2] & 0xFF)==1?true:false;
						p.PhaseDifference=((int)tmp[i + 3] & 0xFF);
						p.YellowTime = ((int)tmp[i + 4] & 0xFF);
						p.RedTime = ((int)tmp[i + 5] & 0xFF);
						p.PedestrianSlowTime = ((int)tmp[i + 6] & 0xFF);
						p.PedestrianEarlyTime = ((int)tmp[i + 7] & 0xFF);
						p.PedestrianGreenTime = ((int)tmp[i + 8] & 0xFF);
						p.PedestrianGreenFlashTime = ((int)tmp[i + 9] & 0xFF);
						p.NorthLightGroup = new ownLanePassage( ((int)tmp[i + 10] & 0xFF) );
						p.EastLightGroup = new ownLanePassage( ((int)tmp[i + 11] & 0xFF) );
						p.SouthLightGroup = new ownLanePassage( ((int)tmp[i + 12] & 0xFF) );
						p.WestLightGroup = new ownLanePassage( ((int)tmp[i + 13] & 0xFF) );
						p.PedestrianButtonActivated = ((int)tmp[i + 14] & 0xFF) == 1;
						
						i = i + 15;
					}
					ret.PhaseConfigurations.add( p );
					phase++;
					
				}
			}
			
			return ret;
		}
		else if ( ( this.cmdType == ownCommandType.SetUpRequest ) || ( this.cmdType == ownCommandType.DeleteOperation ) )
		{
			return new ownControlSchemeConfigurationSetAnswer( this.GetResultData( receivePacket ) );
		}
		else
		{
			return super.BuildResult( receivePacket );
		}
	}


}
