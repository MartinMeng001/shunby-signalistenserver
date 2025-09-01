package communicate.ownCommand;

public class ownExtensionConfigAEntry extends ownCommandEntry {
	private int quitTime4Remote;
	private int intervalTime4PersonReq;
	public int getQuitTime4Remote() {
		return quitTime4Remote;
	}

	public void setQuitTime4Remote(int quitTime4Remote) {
		this.quitTime4Remote = quitTime4Remote;
	}

	public int getIntervalTime4PersonReq() {
		return intervalTime4PersonReq;
	}

	public void setIntervalTime4PersonReq(int intervalTime4PersonReq) {
		this.intervalTime4PersonReq = intervalTime4PersonReq;
	}

	
	
	public ownExtensionConfigAEntry(byte[] deviceResultBuffer) {
		super(ownCommandBase.ownCommandType.IndexOf(deviceResultBuffer[0]), ownCommandBase.ownOperationObject.ConfigExtensionA, deviceResultBuffer);
	}
   public ownExtensionConfigAEntry() {
     this(new byte[] { (byte)ownCommandBase.ownCommandType.SetUpRequest.getIndex() });
   }
}
