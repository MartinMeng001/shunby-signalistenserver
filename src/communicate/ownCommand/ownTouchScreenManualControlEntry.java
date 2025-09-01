package communicate.ownCommand;


import communicate.ownCommand.ownCommandBase.ownCommandType;
import communicate.ownCommand.ownCommandBase.ownOperationObject;

public class ownTouchScreenManualControlEntry extends ownCommandEntry {

	public ownTouchScreenManualControlEntry( ) 
	{
		super( ownCommandType.SetUpRequest, ownOperationObject.TouchScreenManualControl, new byte[] { (byte)ownCommandType.SetUpRequest.getIndex() } );
	}


	public boolean StopTouchScreenManualControl;
	public ownTouchScreenManualControl TouchScreenManualControl;
	
	public enum ownTouchScreenManualControl
	{
		Red( 1 ), YellowFlash( 2 ), Manual( 4 ), Step( 8 );
		
		private int idx;
		
		private ownTouchScreenManualControl( int Index )
		{
			this.idx = Index;
		}
		
		public void setIndex( int Index ) { this.idx = Index; }
		public int getIndex( ) { return this.idx; }
		
		public static ownTouchScreenManualControl IndexOf( int Index )
		{
			switch ( Index )
			{
				case 1 : return ownTouchScreenManualControl.Red;
				case 2 : return ownTouchScreenManualControl.YellowFlash;
				case 4 : return ownTouchScreenManualControl.Manual;
				case 8 : return ownTouchScreenManualControl.Step;
				default : return ownTouchScreenManualControl.Red;
			}
		}
	}

}

