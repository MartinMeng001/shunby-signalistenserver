package communicate.sbCommand;


import communicate.sbCommand.sbCommandBase.sbOperationObject;
import java.util.Date;

public class sbSignalTimeEntry extends sbCommandEntry {

		protected Date signalDateTime;
		
		public sbSignalTimeEntry( sbOperationObject Command, byte[] deviceResultBuffer ) {
				super( Command, deviceResultBuffer );
		}
		
		public Date getSignalDateTime() {
				return this.signalDateTime;
		}
		
		public void setSignalDateTime( Date SignalDateTime ) {
				this.signalDateTime = SignalDateTime;
		}
		
		@Override
		public boolean getSucceed() {
				return ( devBuffer != null );
		}

}
