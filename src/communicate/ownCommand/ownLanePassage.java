package communicate.ownCommand;

public class ownLanePassage {

	private int laneData;
	
	
	protected boolean BitValue( int Values, int BitIndex )
	{
		long target = Math.round( Math.pow(2, BitIndex - 1) );
		return ( ( Values & target ) == target );
	}
	
	public ownLanePassage( int LaneData )
	{
		this.laneData = LaneData;
	}
	
	public boolean getPassageStatus( int PassageNo )
	{
		if ( ( PassageNo > 8 ) | ( PassageNo < 1 ) ) {
			return false;
		}
		else {
			return BitValue( this.laneData, PassageNo ); 
		}
	}
	
	public void setPassageStgatus ( int PassageNo, boolean Status )
	{
		if ( Status )
		{
			laneData = laneData | (int) Math.round( Math.pow(2, PassageNo - 1) );
		}
		else
		{
			laneData = laneData & ( 255 - (int) Math.round( Math.pow(2, PassageNo - 1) ) );
		}
	}
	
	public int getValue()
	{
		return laneData;
	}
	
}
