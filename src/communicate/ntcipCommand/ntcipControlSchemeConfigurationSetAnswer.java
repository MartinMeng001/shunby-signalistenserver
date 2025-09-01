package communicate.ntcipCommand;

import communicate.ownCommand.ownControlSchemeConfigurationSetAnswer;
import communicate.ownCommand.ownOutputConfigurationSetAnswer;

public class ntcipControlSchemeConfigurationSetAnswer extends ownControlSchemeConfigurationSetAnswer{
	

	public ntcipControlSchemeConfigurationSetAnswer(boolean res) {
		super(new byte[]{ 0 });				
		this.devBuffer = new byte[] { 5, (byte)this.objOperationObject.getIndex(), (byte)(res?0x00:0x01),0 };
	}
	

	public String getErrorMessage() {
	
		return "";
	}
}
