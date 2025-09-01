package communicate.ownCommand;

import communicate.ownCommand.ownCommandBase.ownCommandType;
import communicate.ownCommand.ownCommandBase.ownOperationObject;

public class ownRestartNewsEntry extends ownCommandEntry{

	public ownRestartNewsEntry(  byte[] deviceResultBuffer) 
	{
		super( ownCommandType.IndexOf(deviceResultBuffer[0]), ownOperationObject.ControlSchemeList, deviceResultBuffer);
	}
	public ownRestartNewsEntry( ) 
	{
		this( new byte[] { (byte)ownCommandType.SetUpRequest.getIndex() } );
	}

	public RestartMode RestartNewsMode; 
	     
	public enum RestartMode
	{
		SoftReboot(1),HardReboot(2);
		
		private int idx;
		
		private RestartMode( int Index )
		{
			this.idx = Index;
		}
		
		public void setIndex( int Index ) { this.idx = Index; }
		public int getIndex( ) { return this.idx; }
		
		public static RestartMode IndexOf( int Index ) throws Exception
		{
			switch ( Index )
			{
				case 1 : return RestartMode.SoftReboot;
				case 2 : return RestartMode.HardReboot;  
				default : return RestartMode.SoftReboot;
			}
		}
	}
}
