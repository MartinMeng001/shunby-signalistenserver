package communicate.ownCommand;
import communicate.ownCommand.ownCommandBase.ownCommandType;
import communicate.ownCommand.ownCommandBase.ownOperationObject;


public class ownSignalOnlineStatusEntry extends ownCommandEntry{

	public ownSignalOnlineStatusEntry( byte[] deviceResultBuffer ) {
		super( ownCommandType.IndexOf(deviceResultBuffer[0]), ownOperationObject.SignalOnlineStatus, deviceResultBuffer);

	}

//	public ownSignalOnlineStatus signalStatus;
	
	public boolean Communicate;	
	public boolean Signal;
	public boolean PowerSupply;
	public boolean Detector; 
	public boolean ConfigurationFileErrors;

    public ownSignalOnlineStatus NewSignalOnlineStatus()
    {
    	return new ownSignalOnlineStatus();
    }
	
	public class ownSignalOnlineStatus
	{
		private boolean Communicate;	
		private boolean Signal;
		private boolean PowerSupply;
		private boolean Detector;
		private boolean ConfigurationFileErrors;
		
		public boolean isConfigurationFileErrors() {
			return ConfigurationFileErrors;
		}

		public void setConfigurationFileErrors(boolean configurationFileErrors) {
			ConfigurationFileErrors = configurationFileErrors;
		}

		public boolean isCommunicate() {
			return Communicate;
		}

		public void setCommunicate(boolean communicate) {
			Communicate = communicate;
		}

		public boolean isSignal() {
			return Signal;
		}

		public void setSignal(boolean signal) {
			Signal = signal;
		}

		public boolean isPowerSupply() {
			return PowerSupply;
		}

		public void setPowerSupply(boolean powerSupply) {
			PowerSupply = powerSupply;
		}

		public boolean isDetector() {
			return Detector;
		}

		public void setDetector(boolean detector) {
			Detector = detector;
		}

		public ownSignalOnlineStatus( int SignalOnlineStatus )
		{
			Communicate = BitValue( SignalOnlineStatus, 1 );
			Signal = BitValue( SignalOnlineStatus, 2 );
			PowerSupply = BitValue( SignalOnlineStatus, 3 );			
			Detector = BitValue( SignalOnlineStatus, 4 );
			ConfigurationFileErrors= BitValue( SignalOnlineStatus, 5 );
		}
		
		public ownSignalOnlineStatus(  )
		{
		
		}
	}
	
//	public enum ownSignalOnlineStatus
//	{
//		Normal( 0 ), Alert( 1 ), Fault( 2 ), Reserve( -1 );
//		
//		private int idx;
//		
//		private ownSignalOnlineStatus( int Index )
//		{
//			this.idx = Index;
//		}
//		
//		public void setIndex( int Index ) { this.idx = Index; }
//		public int getIndex( ) { return this.idx; }
//		
//		public static ownSignalOnlineStatus IndexOf( int Index ) throws Exception
//		{
//			switch ( Index )
//			{
//			case 0 : return ownSignalOnlineStatus.Normal;
//			case 1 : return ownSignalOnlineStatus.Alert;
//			case 2 : return ownSignalOnlineStatus.Fault;
//			default: return ownSignalOnlineStatus.Reserve;
//			}
//		}
//	}
//	
	
	
	
	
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
		else
		{
			return "";
		}
	}

}
