package communicate.ownCommand;

import java.util.Vector;

import communicate.ownCommand.ownCommandBase.ownCommandType;
import communicate.ownCommand.ownCommandBase.ownOperationObject;

public class ownDetectionDataUploadEntry extends ownCommandEntry {

	public ownDetectionDataUploadEntry( byte[] deviceResultBuffer ) 
	{
		super( ownCommandType.IndexOf(deviceResultBuffer[0]), ownOperationObject.DetectionData, deviceResultBuffer);
		
		this.DetectionTime = ownCommandBase.byteArrayToInt( new byte[] {
				(byte)( this.devBuffer[2] & 0xFF ),
				(byte)( this.devBuffer[3] & 0xFF ),
				(byte)( this.devBuffer[4] & 0xFF ),
				(byte)( this.devBuffer[5] & 0xFF )
		});
		int i = 7; //System.out.println("upload Entry length="+devBuffer.length);
		long stime = System.currentTimeMillis();
		while ( i < devBuffer.length )
		{
			int len = i+11;
			if(len> devBuffer.length)break;
			ownDetectionData tmp = new ownDetectionData();
			
			tmp.DetecotrNo = ( (int)this.devBuffer[i] & 0xFF ); //System.out.println("upload Entry detectno="+tmp.DetecotrNo);
			if(tmp.DetecotrNo<1 || tmp.DetecotrNo>32) return;
			tmp.AvgSpeed = ( (int)this.devBuffer[i + 1] & 0xFF ); //System.out.println("upload Entry speed="+tmp.AvgSpeed);
			tmp.AvgFlow = ownCommandBase.byteArrayToInt( new byte[] {
				(byte)( this.devBuffer[i + 2] & 0xFF ), (byte)( this.devBuffer[i + 3] & 0xFF )
			} ); //System.out.println("upload Entry flow="+tmp.AvgFlow);
			//tmp.AvgFlow=tmp.AvgFlow/2;
			tmp.Occupancy = (int)( this.devBuffer[i + 4] & 0xFF ); if(tmp.Occupancy>100)tmp.Occupancy=0; //System.out.println("upload Entry Occupancy="+tmp.Occupancy);
			tmp.Density = (int)( this.devBuffer[i + 5] & 0xFF );if(tmp.Density>100)tmp.Density=0; //System.out.println("upload Entry Density="+tmp.Density);
			tmp.AvgVehicleLength = (int)( this.devBuffer[i + 6] & 0xFF ); //System.out.println("upload Entry AvgVehicleLength="+tmp.AvgVehicleLength);
			tmp.AvgTimeInterval = (int)( this.devBuffer[i + 7] & 0xFF ); //System.out.println("upload Entry AvgTimeInterval="+tmp.AvgTimeInterval);
			tmp.BigVehicleRatio = (int)( this.devBuffer[i + 8] & 0xFF ); //System.out.println("upload Entry BigVehicleRatio="+tmp.BigVehicleRatio);
			tmp.MediumVehicleRatio = (int)( this.devBuffer[i + 9] & 0xFF ); //System.out.println("upload Entry MediumVehicleRatio="+tmp.MediumVehicleRatio);
			tmp.MiniVehicleRatio = (int)( this.devBuffer[i + 10] & 0xFF ); //System.out.println("upload Entry MiniVehicleRatio="+tmp.MiniVehicleRatio);
			
			this.DetectionData.add( tmp );
			i = i + 11;
		}
		long etime = System.currentTimeMillis();
		if(etime-stime>1000)
			System.out.printf("ownDetectionDataUploadEntry overtime:%d, length=%d", etime-stime, devBuffer.length);
	}

	public int DetectionTime;
	public int DetectionCount() { return this.DetectionData.size(); };
	public Vector<ownDetectionData>DetectionData = new Vector<ownDetectionData>();
	
	public class ownDetectionData
	{
		public int DetecotrNo;
		public int AvgSpeed;
		public int AvgFlow;
		public int Occupancy;
		public int Density;
		public int AvgVehicleLength;
		public int AvgTimeInterval;
		public int BigVehicleRatio;
		public int MediumVehicleRatio;
		public int MiniVehicleRatio;
		
	}
}
