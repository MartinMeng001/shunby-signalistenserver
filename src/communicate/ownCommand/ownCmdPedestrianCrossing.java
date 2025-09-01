package communicate.ownCommand;

import java.net.DatagramPacket;
import java.util.Vector;
import communicate.smpCommunicate.ownSignal;

public class ownCmdPedestrianCrossing extends ownCommandBase {

	private ownCmdPedestrianCrossing(ownCommandType CommandType, ownOperationObject OperationObject) 
	{
		super( CommandType, ownOperationObject.PedestrianCrossing );
	}
	public ownCmdPedestrianCrossing(ownCommandType CommandType ) 
	{
		super( CommandType, ownOperationObject.PedestrianCrossing );
	}
	
	// 方法
	public ownPedestrianCrossingEntry getValue( ownCommunicateCore core, ownSignal signal) throws Exception
	{
		return (ownPedestrianCrossingEntry)super.getValue(core, signal);
	}
	
	public ownPedestrianCrossingAnswer setValue( ownCommunicateCore core, ownSignal signal, ownPedestrianCrossingEntry Entry ) throws Exception 
	{
		return (ownPedestrianCrossingAnswer)super.setValue(core, signal, Entry);
	}

	protected byte[] BuildCommandPackage() throws Exception
	{
		if ( this.cmdType == ownCommandType.InquireRequest )
		{
			return new byte[] {
					(byte)this.getCommandType().getIndex(),
					(byte)this.getOperationObject().getIndex()};
			
		}
		else if ( this.cmdType == ownCommandType.SetUpRequest )
		{
			ownPedestrianCrossingEntry entry = (ownPedestrianCrossingEntry)this.downloadEntry;
			Vector<Integer> buffer = new Vector<Integer>();
			
			buffer.add( this.getCommandType().getIndex() );
			buffer.add( this.getOperationObject().getIndex() );
			buffer.add( entry.IsActivate?1:0 );
			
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
			ownPedestrianCrossingEntry ret = new ownPedestrianCrossingEntry( tmp  );
			
			if ( ret.objType == ownCommandType.InquireSucceedAnswer )
			{
				ret.IsActivate = ((int)tmp[2] & 0xFF)==1?true:false;	
			}
			
			return ret;
		}
		else if ( ( this.cmdType == ownCommandType.SetUpRequest )  )
		{
			return new ownPedestrianCrossingAnswer( this.GetResultData( receivePacket ) );
		}
		else
		{
			return super.BuildResult( receivePacket );
		}
	}


}



