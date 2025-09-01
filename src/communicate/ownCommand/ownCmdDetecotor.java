package communicate.ownCommand;

import java.net.DatagramPacket;
import java.util.Vector;

import communicate.ownCommand.ownDetectorEntry.ownDetector;
import communicate.ownCommand.ownDetectorEntry.ownDetectorType;
import communicate.ownCommand.ownDetectorEntry.ownPositionDirection;
import communicate.smpCommunicate.ownSignal;

public class ownCmdDetecotor extends ownCommandBase {

	protected int[] _queryDetector;
	
	private ownCmdDetecotor(ownCommandType CommandType, ownOperationObject OperationObject) 
	{
		super( CommandType, ownOperationObject.Detector );
	}
	public ownCmdDetecotor( ownCommandType CommandType ) 
	{
		super( CommandType, ownOperationObject.Detector );
	}
	
	//方法
	public ownDetectorEntry getValue( ownCommunicateCore core, ownSignal signal, int[] DetectorNumbers ) throws Exception
	{
		_queryDetector = DetectorNumbers;
		return (ownDetectorEntry)super.getValue(core, signal);
	}
	
	public ownDetectorSetAnswer setValue( ownCommunicateCore core, ownSignal signal, ownDetectorEntry Entry ) throws Exception 
	{
		return (ownDetectorSetAnswer)super.setValue(core, signal, Entry);
	}
	
	protected byte[] BuildCommandPackage() throws Exception
	{
		if ( this.cmdType == ownCommandType.InquireRequest )
		{
			Vector<Integer> buffer = new Vector<Integer>();
			buffer.add(this.getCommandType().getIndex());
			buffer.add(this.getOperationObject().getIndex());
			buffer.add(0);
		/*	buffer.add(_queryDetector.length);

			for ( int i = 0; i < _queryDetector.length; i++ )
			{
				buffer.add( (int)_queryDetector[i] );
			}
			*/
			return ConvertToByteArray( buffer );
		}
		else if ( this.cmdType == ownCommandType.SetUpRequest )
		{
			ownDetectorEntry entry = (ownDetectorEntry)this.downloadEntry;
			Vector<Integer> buffer = new Vector<Integer>();
			
			buffer.add(ownCommandType.SetUpRequest.getIndex());
			buffer.add(this.getOperationObject().getIndex());
			buffer.add( entry.getDetectorCount() );
			
			for ( int i = 0; i < entry.detectors.size(); i++ )
			{
				ownDetector det = entry.detectors.elementAt(i);
				
				buffer.add(det.getDetectorNumber());
				buffer.add(det.getDetectorType().getIndex());
				int fun = 0;
				if ( det.getDetectorFunction().getPhaseRequest() )  fun = (int) (fun | Math.round( Math.pow(2, 0) ));;
				if ( det.getDetectorFunction().getSensingControl() )  fun = (int) (fun | Math.round( Math.pow(2, 1) ));;
				if ( det.getDetectorFunction().getCollectionFlow() )  fun = (int) (fun | Math.round( Math.pow(2, 2) ));;
				if ( det.getDetectorFunction().getCollectionQueueLength() )  fun = (int) (fun | Math.round( Math.pow(2, 3) ));;
				if ( det.getDetectorFunction().getBuspriority() )  fun = (int) (fun | Math.round( Math.pow(2, 4) ));;
				if ( det.getDetectorFunction().getSignalPriority() )  fun = (int) (fun | Math.round( Math.pow(2, 5) ));;
				if ( det.getDetectorFunction().getReserve1() )  fun = (int) (fun | Math.round( Math.pow(2, 6) ));;
				if ( det.getDetectorFunction().getReserve2() )  fun = (int) (fun | Math.round( Math.pow(2, 7) ));;
				buffer.add( fun );
				buffer.add(det.getDetectorPositionDirection().getIndex());
				buffer.add(det.getDetectorPositionLaneNumber());
				buffer.add(det.getIPPart( 1 ));
				buffer.add(det.getIPPart( 2 ));
				buffer.add(det.getIPPart( 3 ));
				buffer.add(det.getIPPart( 4 ));
				buffer.add( (int)intToByteArray( det.getDetectorPort(), 2)[0] );
				buffer.add( (int)intToByteArray( det.getDetectorPort(), 2)[1] );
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
			ownDetectorEntry ret = new ownDetectorEntry( tmp );
			
			if ( ret.objType == ownCommandType.InquireSucceedAnswer )
			{
				int DetectorNum =  ( (int)tmp[2] & 0xFF );
				for ( int i = 3; i < tmp.length; i++ )
				{
					if ((i-3)%11==0){
						ownDetector det = ret.AddDetector();
						
						det.setDetectorNumber( ( (int)tmp[i] & 0xFF ) );
						det.setDetectorType( ownDetectorType.IndexOf( ( (int)tmp[i + 1] & 0xFF )) );
						det.setDetectorFunction( det.NewDetectorFunction( ( (int)tmp[i + 2] & 0xFF ) ) );
						det.setDetectorPositionDirection( ownPositionDirection.IndexOf( ( (int)tmp[i + 3] & 0xFF ) ) );
						det.setDetectorPositionLaneNumber( ((int)tmp[i + 4] & 0xFF ) );
						String s = "00" + Integer.toHexString( ( (int)tmp[i + 5] & 0xFF ) );
						det.setDetectorIP( s.substring(s.length() - 2, s.length()).toUpperCase() + "." );
						s = "00" + Integer.toHexString( ( (int)tmp[i + 6] & 0xFF ) );
						det.setDetectorIP( det.getDetectorIP() + s.substring(s.length() - 2, s.length()).toUpperCase() + "." );
						s = "00" + Integer.toHexString( ( (int)tmp[i + 7] & 0xFF ) );
						det.setDetectorIP( det.getDetectorIP() + s.substring(s.length() - 2, s.length()).toUpperCase() + "." );
						s = "00" + Integer.toHexString( ( (int)tmp[i + 8] & 0xFF ) );
						det.setDetectorIP( det.getDetectorIP() + s.substring(s.length() - 2, s.length()).toUpperCase() + "." );
						det.setDetectorPort( byteArrayToInt( new byte[] { (byte)( tmp[i + 9] & 0xFF ), (byte)( tmp[i + 10] & 0xFF ) } ));

						ret.detectors.add( det );
						
					}
				}			
				
			}
			
			return ret;
		}
		else if ( this.cmdType == ownCommandType.SetUpRequest )
		{
			return new ownDetectorSetAnswer( this.GetResultData( receivePacket ) );
		}
		else
		{
			return super.BuildResult( receivePacket );
		}
	}
	

}
