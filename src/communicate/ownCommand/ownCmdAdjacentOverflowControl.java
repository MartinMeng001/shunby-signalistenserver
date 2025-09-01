package communicate.ownCommand;

import java.net.DatagramPacket;
import java.util.Vector;
import communicate.smpCommunicate.ownSignal;

public class ownCmdAdjacentOverflowControl extends ownCommandBase {

	private ownCmdAdjacentOverflowControl(ownCommandType CommandType, ownOperationObject OperationObject) 
	{
		super(CommandType, ownOperationObject.AdjacentOverflowControl );
	}
	public ownCmdAdjacentOverflowControl( ownCommandType CommandType ) 
	{
		super(CommandType, ownOperationObject.AdjacentOverflowControl );
	}

	// 方法
	
	public ownAdjacentOverflowControlAnswer setValue( ownCommunicateCore core, ownSignal signal, ownAdjacentOverflowControlEntry Entry ) throws Exception 
	{
		return (ownAdjacentOverflowControlAnswer)super.setValue(core, signal, Entry);
	}
	
	protected byte[] BuildCommandPackage() throws Exception
	{
		if ( this.cmdType == ownCommandType.SetUpRequest )
		{
			ownAdjacentOverflowControlEntry entry = (ownAdjacentOverflowControlEntry)this.downloadEntry;
			Vector<Integer> buffer = new Vector<Integer>();
			
			buffer.add(this.getCommandType().getIndex());
			buffer.add(this.getOperationObject().getIndex());
			buffer.add( entry.StopAdjacentOverflowControl ? 1 : 0 );
			
			
						
			int cng = 0;
			if ( entry.Congestion.getNorth() )  cng = (int) (cng | Math.round( Math.pow(2, 0) ));;
			if ( entry.Congestion.getEast() )  cng = (int) (cng | Math.round( Math.pow(2, 1) ));;
			if ( entry.Congestion.getSouth() )  cng = (int) (cng | Math.round( Math.pow(2, 2) ));;
			if ( entry.Congestion.getWest() )  cng = (int) (cng | Math.round( Math.pow(2, 3) ));;
			buffer.add( cng );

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
			return new ownAdjacentOverflowControlAnswer( this.GetResultData( receivePacket ) );
		}
		else
		{
			return super.BuildResult( receivePacket );
		}
	}
}

