package communicate.ntcipCommand;

import communicate.ownCommand.ownOutputConfigurationSetAnswer;
import communicate.ownCommand.ownCommandBase.ownCommandType;
import communicate.ownCommand.ownCommandBase.ownOperationObject;

public class ntcipOutputConfigurationSetAnswer extends ownOutputConfigurationSetAnswer{
	

	public ntcipOutputConfigurationSetAnswer(boolean res) {
		super(new byte[]{ 0 });				
		this.devBuffer = new byte[] { 5, (byte)this.objOperationObject.getIndex(), (byte)(res?0x00:0x01) };
	}
	

	public String getErrorMessage() {
	
		return "";
	}
}
