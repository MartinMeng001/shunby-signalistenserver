package communicate.ntcipCommand;

public class ntcipBitColumn {
	
	public int value = 0;
	
	public ntcipBitColumn ( int Value )
	{
		this.value = Value;
	}
	
	public ntcipBitColumn ()
	{
		
	}
	
	protected boolean BitValue( int BitIndex )
	{
		long target = Math.round( Math.pow(2, BitIndex - 1) );
		return ( ( this.value & target ) == target );
	}
}
