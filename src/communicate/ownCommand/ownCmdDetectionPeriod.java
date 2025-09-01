package communicate.ownCommand;

import java.net.DatagramPacket;

import communicate.smpCommunicate.ownSignal;

public class ownCmdDetectionPeriod extends ownCommandBase {

	private ownCmdDetectionPeriod(ownCommandType CommandType,ownOperationObject OperationObject) {
		super(CommandType, ownOperationObject.DetectionPeriod);
	}

	public ownCmdDetectionPeriod(ownCommandType CommandType) {
		super(CommandType, ownOperationObject.DetectionPeriod);
	}

	// 方法
	public ownDetectionPeriodEntry getValue(ownCommunicateCore core,ownSignal signal) throws Exception {
		return (ownDetectionPeriodEntry) super.getValue(core, signal);
	}

	public ownDetectionPeriodSetAnswer setValue(ownCommunicateCore core,ownSignal signal, ownDetectionPeriodEntry Entry) throws Exception {
		return (ownDetectionPeriodSetAnswer) super.setValue(core, signal, Entry);
	}

	protected byte[] BuildCommandPackage() throws Exception {
		if (this.cmdType == ownCommandType.InquireRequest) {
			return new byte[] {
					(byte) ownCommandType.InquireRequest.getIndex(),
					(byte) this.getOperationObject().getIndex() };
		} else if (this.cmdType == ownCommandType.SetUpRequest) {
			ownDetectionPeriodEntry entry = (ownDetectionPeriodEntry) this.downloadEntry;
			return new byte[] {
					(byte) this.getCommandType().getIndex(),
					(byte) this.getOperationObject().getIndex(),
					ownCommandBase.intToByteArray(entry.Period,2)[0],
					ownCommandBase.intToByteArray(entry.Period,2)[1]
			}; 
		} else {
			return super.BuildCommandPackage();
		}
	}

	protected ownCommandEntry BuildResult(DatagramPacket receivePacket)
			throws Exception {
		if (this.cmdType == ownCommandType.InquireRequest) {
			byte[] tmp = this.GetResultData(receivePacket);

			ownDetectionPeriodEntry ret = new ownDetectionPeriodEntry(tmp);

			if (ret.objType == ownCommandType.InquireSucceedAnswer) {
				ret.Period = ownCommandBase.byteArrayToInt(new byte[] {((byte) (tmp[2] & 0xFF)),
						((byte) (tmp[3] & 0xFF)) } );

				return ret;
			}

			return ret;
		} else if (this.cmdType == ownCommandType.SetUpRequest) {
			return new ownDetectionPeriodSetAnswer(this
					.GetResultData(receivePacket));
		} else {
			return super.BuildResult(receivePacket);
		}
	}
}
