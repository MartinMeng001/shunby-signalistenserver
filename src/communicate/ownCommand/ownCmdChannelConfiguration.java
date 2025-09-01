package communicate.ownCommand;

import java.net.DatagramPacket;
import java.util.Vector;

import communicate.ownCommand.ownChannelConfigurationEntry.ChannelConfiguration;
import communicate.smpCommunicate.ownSignal;

public class ownCmdChannelConfiguration extends ownCommandBase {

	private ownCmdChannelConfiguration(ownCommandType CommandType,
			ownOperationObject OperationObject) {
		super(CommandType, ownOperationObject.ChannelConfiguration);
	}

	public ownCmdChannelConfiguration(ownCommandType CommandType) {
		super(CommandType, ownOperationObject.ChannelConfiguration);
	}

	// 方法
	public ownChannelConfigurationEntry getValue(ownCommunicateCore core,
			ownSignal signal) throws Exception {
		return (ownChannelConfigurationEntry) super.getValue(core, signal);
	}
   
	public ownChannelConfigurationAnswer setValue(ownCommunicateCore core,
			ownSignal signal, ownChannelConfigurationEntry Entry)
			throws Exception {
		return (ownChannelConfigurationAnswer) super.setValue(core, signal,
				Entry);
	}

	protected byte[] BuildCommandPackage() throws Exception {

		if (this.cmdType == ownCommandType.InquireRequest) {
			return super.BuildCommandPackage();
		} else if (this.cmdType == ownCommandType.SetUpRequest) {
			ownChannelConfigurationEntry entry = (ownChannelConfigurationEntry) this.downloadEntry;
			Vector<Integer> buffer = new Vector<Integer>();

			buffer.add(ownCommandType.SetUpRequest.getIndex());
			buffer.add(this.getOperationObject().getIndex());

			for (ChannelConfiguration item : entry.channelConfigurationVector) {

				buffer.add(item.northChanne.getLaneDirection().getValue());
				buffer.add(item.eastChanne.getLaneDirection().getValue());
				buffer.add(item.southChanne.getLaneDirection().getValue());
				buffer.add(item.westChanne.getLaneDirection().getValue());
			}

			return ConvertToByteArray(buffer);
		} else {
			return super.BuildCommandPackage();
		}
	}

	protected ownCommandEntry BuildResult(DatagramPacket receivePacket) throws Exception {
		if (this.cmdType == ownCommandType.InquireRequest) {
			byte[] tmp = this.GetResultData(receivePacket);
			ownChannelConfigurationEntry ret = new ownChannelConfigurationEntry(tmp);
			ret.channelConfigurationVector.clear();
			if (ret.objType == ownCommandType.InquireSucceedAnswer) {
				int i = 2;
				while (i < tmp.length) {
					ChannelConfiguration p = ret.getChannelConfiguration();

					p.northChanne.setLaneDirection(new ownLaneDirection((int) tmp[i] & 0xFF));
					p.eastChanne.setLaneDirection(new ownLaneDirection((int) tmp[i + 1] & 0xFF));
					p.southChanne.setLaneDirection(new ownLaneDirection((int) tmp[i + 2] & 0xFF));
					p.westChanne.setLaneDirection(new ownLaneDirection((int) tmp[i + 3] & 0xFF));
					ret.channelConfigurationVector.add(p);
					i = i + 4;
					if(ret.channelConfigurationVector.size()==32)break;
				}

				return ret;
			}

			return ret;
		} else if (this.cmdType == ownCommandType.SetUpRequest) {
			return new ownChannelConfigurationAnswer(this
					.GetResultData(receivePacket));
		} else {
			return super.BuildResult(receivePacket);
		}
	}
}
