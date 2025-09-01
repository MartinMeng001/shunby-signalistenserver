package communicate.ownCommand;

import java.net.DatagramPacket;
import java.util.Vector;

import communicate.ownCommand.ownCrossingChannelizationInfoEntry.ownCrossingType;
import communicate.ownCommand.ownCrossingChannelizationInfoEntry.ownDirectionLanesInfo;
import communicate.smpCommunicate.ownSignal;



public class ownCmdCrossingChannelizationInfo extends ownCommandBase {

	// 构造器
	private ownCmdCrossingChannelizationInfo(ownCommandType CommandType, ownOperationObject OperationObject) 
	{
		super( CommandType, ownOperationObject.CrossingChannelizationInfo );
	}
	public ownCmdCrossingChannelizationInfo( ownCommandType CommandType )
	{
		super( CommandType, ownOperationObject.CrossingChannelizationInfo );
	}

	// 方法
	public ownCrossingChannelizationInfoEntry getValue( ownCommunicateCore core, ownSignal signal ) throws Exception
	{
		return (ownCrossingChannelizationInfoEntry)super.getValue(core, signal);
	}
	
	public ownCrossingChannelizationInfoSetAnswer setValue( ownCommunicateCore core, ownSignal signal, ownCrossingChannelizationInfoEntry Entry ) throws Exception 
	{
		return (ownCrossingChannelizationInfoSetAnswer)super.setValue(core, signal, Entry);
	}

	protected byte[] BuildCommandPackage() throws Exception
	{
		if ( this.cmdType == ownCommandType.SetUpRequest )
		{
			ownCrossingChannelizationInfoEntry entry = (ownCrossingChannelizationInfoEntry)this.downloadEntry;
			Vector<Integer> buffer = new Vector<Integer>();
			
			buffer.add(this.getCommandType().getIndex());
			buffer.add(this.getOperationObject().getIndex());
			buffer.add(entry.crossingType.getIndex());
			
			int crossing = 0;
			ownDirectionLanesInfo _current;
			while ( crossing < 8 )
			{
				switch ( crossing )
				{
					case 0 : _current = entry.northEntrance; break;
					case 1 : _current = entry.northExit; break;
					case 2 : _current = entry.eastEntrance; break;
					case 3 : _current = entry.eastExit; break;
					case 4 : _current = entry.southEntrance; break;
					case 5 : _current = entry.southExit; break;
					case 6 : _current = entry.westEntrance; break;
					default : _current = entry.westExit; break;
				}
				
				buffer.add(_current.laneCount);
				for ( int i = 0; i < _current.laneCount; i++ )
				{
					int tmp = 0;
					if ( _current.laneInfo.elementAt(i).getStraight() ) { tmp = (int) (tmp | Math.round( Math.pow(2, 0) )); }
					if ( _current.laneInfo.elementAt(i).getTurnLeft() ) { tmp = (int) (tmp | Math.round( Math.pow(2, 1) )); }
					if ( _current.laneInfo.elementAt(i).getTurnRight() ) { tmp = (int) (tmp | Math.round( Math.pow(2, 2) )); }
					if ( _current.laneInfo.elementAt(i).getSidewalk() ) { tmp = (int) (tmp | Math.round( Math.pow(2, 3) )); }
					if ( _current.laneInfo.elementAt(i).getNonMotorized() ) { tmp = (int) (tmp | Math.round( Math.pow(2, 4) )); }
					if ( _current.laneInfo.elementAt(i).getTurnRound() ) { tmp = (int) (tmp | Math.round( Math.pow(2, 5) )); }
					if ( _current.laneInfo.elementAt(i).getExtend1() ) { tmp = (int) (tmp | Math.round( Math.pow(2, 6) )); }
					if ( _current.laneInfo.elementAt(i).getExtend2() ) { tmp = (int) (tmp | Math.round( Math.pow(2, 7) )); }
					buffer.add(tmp);
				}
				
				crossing++;
			}
			
			return ConvertToByteArray( buffer );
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
			ownCrossingChannelizationInfoEntry ret = new ownCrossingChannelizationInfoEntry( tmp  );
			
			if ( ret.objType == ownCommandType.InquireSucceedAnswer )
			{
				ret.crossingType = ownCrossingType.IndexOf(((int)tmp[2] & 0xFF));
				int i = 3;
				int crossing = 0;
				ownDirectionLanesInfo _current;
				while ( crossing < 8 )
				{
					switch ( crossing )
					{
						case 0 : _current = ret.northEntrance; break;
						case 1 : _current = ret.northExit; break;
						case 2 : _current = ret.eastEntrance; break;
						case 3 : _current = ret.eastExit; break;
						case 4 : _current = ret.southEntrance; break;
						case 5 : _current = ret.southExit; break;
						case 6 : _current = ret.westEntrance; break;
						default : _current = ret.westExit; break;
					}
					
					_current.laneCount = ( (int)tmp[i] & 0xFF );
					
					for ( int j = 0; j < _current.laneCount; j++ )
					{
						i++;
						_current.AddLane( ( (int)tmp[i] & 0xFF ) );
					}
	
					crossing++;
					i++;
				}
			}
			
			return ret;
		}
		else if ( this.cmdType == ownCommandType.SetUpRequest )
		{
			return new ownCrossingChannelizationInfoSetAnswer( this.GetResultData( receivePacket ) );
		}
		else
		{
			return super.BuildResult( receivePacket );
		}
	}


}
