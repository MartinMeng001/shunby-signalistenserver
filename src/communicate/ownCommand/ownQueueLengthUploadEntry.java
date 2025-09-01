package communicate.ownCommand;

import java.util.Vector;

import communicate.ownCommand.ownCommandBase.ownCommandType;
import communicate.ownCommand.ownCommandBase.ownOperationObject;

public class ownQueueLengthUploadEntry extends ownCommandEntry {

	public ownQueueLengthUploadEntry( byte[] deviceResultBuffer) 
	{
		super( ownCommandType.IndexOf(deviceResultBuffer[0]), ownOperationObject.QueueLength, deviceResultBuffer);

		this.DetectionTime = ownCommandBase.byteArrayToInt( new byte[] {
				(byte)( this.devBuffer[2] & 0xFF ),
				(byte)( this.devBuffer[3] & 0xFF ),
				(byte)( this.devBuffer[4] & 0xFF ),
				(byte)( this.devBuffer[5] & 0xFF )
		});
		int i = 7;
		while ( i < devBuffer.length )
		{
			ownDetectionData tmp = new ownDetectionData();
			
			tmp.DetecotrNo = ( (int)this.devBuffer[i] & 0xFF );
			tmp.QueueLength = ( (int)this.devBuffer[i + 1] & 0xFF );
			
			this.DetectionData.add( tmp );
			i = i + 2;
		}
	}
	
	public int DetectionTime;
	public int DetectionCount() { return this.DetectionData.size(); };
	public Vector<ownDetectionData>DetectionData = new Vector<ownDetectionData>();
	
	public class ownDetectionData
	{
		public int DetecotrNo;
		public int QueueLength;
	}

}
