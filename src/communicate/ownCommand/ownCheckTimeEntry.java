package communicate.ownCommand;
import communicate.ownCommand.ownCommandBase.ownCommandType;
import communicate.ownCommand.ownCommandBase.ownOperationObject;

public class ownCheckTimeEntry extends ownCommandEntry {

	public ownCheckTimeEntry(byte[] deviceResultBuffer) {
		super( ownCommandType.IndexOf(deviceResultBuffer[0]), ownOperationObject.CheckTime, deviceResultBuffer);
	}
	public ownCheckTimeEntry( ) 
	{
		this( new byte[] { (byte)ownCommandType.SetUpRequest.getIndex() } );
	}

	public ownCheckTimeType CheckTimeType;
	public int Interval;
	
	
	public String getErrorMessage() {
		if ( this.objType == ownCommandType.InquireErrorAnswer )
		{
			switch ( this.devBuffer[2] )
			{
				case 0 : return "";
				case 1 : return "消息长度错误。";
				default : return "未知错误。";
			}
		}
		else { return ""; }
	}
	
	public enum ownCheckTimeType
	{
		Server( 1 ), GPS( 2 );
		
		private int idx;
		
		private ownCheckTimeType( int Index )
		{
			this.idx = Index;
		}
		
		public void setIndex( int Index ) { this.idx = Index; }
		public int getIndex( ) { return this.idx; }
		
		public static ownCheckTimeType IndexOf( int Index ) throws Exception
		{
			switch ( Index )
			{
				case 1 :return ownCheckTimeType.Server;
				case 2 :return ownCheckTimeType.GPS;
				default : return ownCheckTimeType.Server;
			}
		}

	}
	
	
}
