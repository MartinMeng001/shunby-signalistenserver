package communicate.ownCommand;

import java.net.DatagramPacket;

import communicate.smpCommunicate.ownSignal;



public class ownCmdRestartNews extends ownCommandBase{

	public ownCmdRestartNews(ownCommandType CommandType,ownOperationObject OperationObject) {
		super(CommandType, ownOperationObject.RestartNews);
	}
	public ownCmdRestartNews(ownCommandType CommandType) {
		super(CommandType, ownOperationObject.RestartNews);
	}
	// 方法 
	public ownRestartNewsSetAnswer setValue(ownCommunicateCore core,ownSignal signal, ownRestartNewsEntry Entry) throws Exception {
		return (ownRestartNewsSetAnswer) super.setValue(core, signal, Entry);
	}

	protected byte[] BuildCommandPackage() throws Exception {
		  if (this.cmdType == ownCommandType.SetUpRequest) {
			ownRestartNewsEntry entry = (ownRestartNewsEntry) this.downloadEntry;
			return new byte[] {
					(byte) this.getCommandType().getIndex(),
					(byte) this.getOperationObject().getIndex(), 
					(byte) entry.RestartNewsMode.getIndex()
			}; 
		} else {
			return super.BuildCommandPackage();
		}
	}

	protected ownCommandEntry BuildResult(DatagramPacket receivePacket)
			throws Exception {
		if (this.cmdType == ownCommandType.SetUpRequest) {
			return new ownRestartNewsSetAnswer(this
					.GetResultData(receivePacket));
		} else {
			return super.BuildResult(receivePacket);
		}
	}
}
