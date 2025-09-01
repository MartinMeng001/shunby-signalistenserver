package communicate.ownCommand;

import java.net.DatagramPacket;

import communicate.ownCommand.ownDiagnosticDebugModeEntry.DebugMode; 
import communicate.smpCommunicate.ownSignal;

public class ownCmdDiagnosticDebugMode  extends ownCommandBase{ 
	public ownCmdDiagnosticDebugMode(ownCommandType CommandType,
			ownOperationObject OperationObject) {
		super(CommandType, ownOperationObject.DiagnosticDebugMode);
	}
	public ownCmdDiagnosticDebugMode(ownCommandType CommandType) {
		super(CommandType, ownOperationObject.DiagnosticDebugMode);
	}

	// 方法
	public ownDiagnosticDebugModeEntry getValue(ownCommunicateCore core,ownSignal signal) throws Exception {
		return (ownDiagnosticDebugModeEntry) super.getValue(core, signal);
	}

	public ownDiagnosticDebugModeSetAnswer setValue(ownCommunicateCore core,ownSignal signal, ownDiagnosticDebugModeEntry Entry) throws Exception {
		return (ownDiagnosticDebugModeSetAnswer) super.setValue(core, signal, Entry);
	}

	protected byte[] BuildCommandPackage() throws Exception {
		if (this.cmdType == ownCommandType.InquireRequest) {
			return new byte[] {
					(byte) ownCommandType.InquireRequest.getIndex(),
					(byte) this.getOperationObject().getIndex() };
		} else if (this.cmdType == ownCommandType.SetUpRequest) {
			ownDiagnosticDebugModeEntry entry = (ownDiagnosticDebugModeEntry) this.downloadEntry;
			return new byte[] {
					(byte) this.getCommandType().getIndex(),
					(byte) this.getOperationObject().getIndex(),
					(byte) entry.DiagnosticDebugMode.getIndex()
			}; 
		} else {
			return super.BuildCommandPackage();
		}
	}

	protected ownCommandEntry BuildResult(DatagramPacket receivePacket)
			throws Exception {
		if (this.cmdType == ownCommandType.InquireRequest) {
			byte[] tmp = this.GetResultData(receivePacket);

			ownDiagnosticDebugModeEntry ret = new ownDiagnosticDebugModeEntry(tmp);

			if (ret.objType == ownCommandType.InquireSucceedAnswer) {
				ret.DiagnosticDebugMode = DebugMode.IndexOf( ( (int)tmp[2] & 0xFF ));
				return ret;
			}

			return ret;
		} else if (this.cmdType == ownCommandType.SetUpRequest) {
			return new ownDiagnosticDebugModeSetAnswer(this
					.GetResultData(receivePacket));
		} else {
			return super.BuildResult(receivePacket);
		}
	}
}
