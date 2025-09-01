package communicate.ownCommand;

import java.net.DatagramPacket;
import java.util.Vector;

import communicate.smpCommunicate.ownSignal;

public class ownCmdHandheldRemoteControl extends ownCommandBase {

	private ownCmdHandheldRemoteControl( ownCommandType CommandType, ownOperationObject OperationObject) 
	{
		super( CommandType, ownOperationObject.HandheldRemoteControl );
	}
	public ownCmdHandheldRemoteControl( ownCommandType CommandType ) 
	{
		super( CommandType, ownOperationObject.HandheldRemoteControl );
	}
	private ownHandheldRemoteControlEntry current;	
	public ownHandheldRemoteControlAnswer setValue( ownCommunicateCore core, ownSignal signal, ownHandheldRemoteControlEntry Entry ) throws Exception 
	{
		current=Entry;
		return (ownHandheldRemoteControlAnswer)super.setValue(core, signal, null);
	}
	
	
	protected byte[] BuildCommandPackage() throws Exception
	{
		if ( this.cmdType == ownCommandType.SetUpRequest )
		{
			ownHandheldRemoteControlEntry entry = (ownHandheldRemoteControlEntry)current;
			Vector<Integer> buffer = new Vector<Integer>();
			
			buffer.add(ownCommandType.SetUpRequest.getIndex());
			buffer.add(this.getOperationObject().getIndex());
			
			switch(entry.CrossingReleaseDirection)
			{
			case NorthStraight:	
				buffer.add(1);
				buffer.add(1);break;
			case NorthTurnLeft:	
				buffer.add(1);
				buffer.add(2);break;
			case NorthTurnRight:	
				buffer.add(1);
				buffer.add(3);break;
			case NorthTurnRound:	
				buffer.add(1);
				buffer.add(4);break;
			
			case EastStraight:	
				buffer.add(2);
				buffer.add(1);break;
			case EastTurnLeft:	
				buffer.add(2);
				buffer.add(2);break;
			case EastTurnRight:	
				buffer.add(2);
				buffer.add(3);break;
			case EastTurnRound:	
				buffer.add(2);
				buffer.add(4);break;
				
			case SouthStraight:	
				buffer.add(3);
				buffer.add(1);break;
			case SouthTurnLeft:	
				buffer.add(3);
				buffer.add(2);break;
			case SouthTurnRight:	
				buffer.add(3);
				buffer.add(3);break;
			case SouthTurnRound:	
				buffer.add(3);
				buffer.add(4& 0xFF);break;
				
			case WestStraight:	
				buffer.add(4);
				buffer.add(1);break;
			case WestTurnLeft:	
				buffer.add(4);
				buffer.add(2);break;
			case WestTurnRight:	
				buffer.add(4);
				buffer.add(3);break;
			case WestTurnRound:	
				buffer.add(4);
				buffer.add(4);break;
				
			default:
				buffer.add(0);
				buffer.add(0);break;
			}
			
			buffer.add(current.PriorityLevel);
			
			return ConvertToByteArray( buffer );
		}
		else
		{
			return super.BuildCommandPackage();
		}
	}
	
	protected ownCommandEntry BuildResult ( DatagramPacket receivePacket ) throws Exception
	{
		if ( this.cmdType == ownCommandType.SetUpRequest )
		{
			return new ownHandheldRemoteControlAnswer( this.GetResultData( receivePacket ) );
		}
		else
		{
			return super.BuildResult( receivePacket );
		}
	}
	
	
	
}



