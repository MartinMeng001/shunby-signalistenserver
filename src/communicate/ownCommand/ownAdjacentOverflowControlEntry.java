package communicate.ownCommand;

import communicate.ownCommand.ownCommandBase.ownCommandType;
import communicate.ownCommand.ownCommandBase.ownOperationObject;

public class ownAdjacentOverflowControlEntry extends ownCommandEntry {

	public ownAdjacentOverflowControlEntry( ) 
	{
		super(ownCommandType.SetUpRequest, ownOperationObject.AdjacentOverflowControl, new byte[] { (byte)ownCommandType.SetUpRequest.getIndex() } );
	}


	public boolean StopAdjacentOverflowControl;
	public ownExportRoadCongestion Congestion;
	
    public ownExportRoadCongestion NewExportRoadCongestion()
    {
    	return new ownExportRoadCongestion();
    }
	
	public class ownExportRoadCongestion
	{
		private boolean north;	
		private boolean south;
		private boolean west;
		private boolean east;
		
		public boolean getNorth() {
			return north;
		}
		public void setNorth(boolean north) {
			this.north = north;
		}		
		public boolean getEast() {
			return east;
		}
		public void setEast(boolean east) {
			this.east = east;
		}
		public boolean getSouth() {
			return south;
		}
		public void setSouth(boolean south) {
			this.south = south;
		}
		public boolean getWest() {
			return west;
		}
		public void setWest(boolean west) {
			this.west = west;
		}
		
		public ownExportRoadCongestion( int ExportRoadCongestion )
		{
			north = BitValue( ExportRoadCongestion, 1 );
			east = BitValue( ExportRoadCongestion, 2 );
			west = BitValue( ExportRoadCongestion, 3 );			
			south = BitValue( ExportRoadCongestion, 4 );
			
		}
		
		public ownExportRoadCongestion(  )
		{
		
		}
		
		
	}
}

