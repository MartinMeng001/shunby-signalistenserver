package communicate.ownCommand;

import java.net.DatagramPacket;

import communicate.smpCommunicate.ownSignal;

public class ownCmdDeviceInformation extends ownCommandBase{
	public ownCmdDeviceInformation(ownCommandType CommandType,
			ownOperationObject OperationObject) {
		super(CommandType, ownOperationObject.DeviceInformation);
	}
	public ownCmdDeviceInformation(ownCommandType CommandType) {
		super(CommandType, ownOperationObject.DeviceInformation);
	}

	// 方法
	public ownDeviceInformationEntry getValue(ownCommunicateCore core,ownSignal signal) throws Exception {
		return (ownDeviceInformationEntry) super.getValue(core, signal);
	}

	public ownDeviceInformationSetAnswer setValue(ownCommunicateCore core,ownSignal signal, ownDeviceInformationEntry Entry) throws Exception {
		return (ownDeviceInformationSetAnswer) super.setValue(core, signal, Entry);
	}

	protected byte[] BuildCommandPackage() throws Exception {
		if (this.cmdType == ownCommandType.InquireRequest) {
			return new byte[] {
					(byte) ownCommandType.InquireRequest.getIndex(),
					(byte) this.getOperationObject().getIndex() };
		} else if (this.cmdType == ownCommandType.SetUpRequest) {
			ownDeviceInformationEntry entry = (ownDeviceInformationEntry) this.downloadEntry;
			String[] devicenumbers=entry.signalDeviceNumber.replace('.',':').split(":");
			String[] macs=entry.signalMACAddress.split(":");
			return new byte[] {
					(byte) this.getCommandType().getIndex(),
					(byte) this.getOperationObject().getIndex(),  
					(byte)Integer.parseInt(devicenumbers[0]),   
					(byte)Integer.parseInt(devicenumbers[1]),   
					(byte)Integer.parseInt(devicenumbers[2]),   
					(byte)Integer.parseInt(devicenumbers[3]),  
					(byte)Integer.parseInt(macs[0],16),   
					(byte)Integer.parseInt(macs[1],16),   
					(byte)Integer.parseInt(macs[2],16),   
					(byte)Integer.parseInt(macs[3],16),   
					(byte)Integer.parseInt(macs[4],16),   
					(byte)Integer.parseInt(macs[5],16)     
			}; 
		} else {
			return super.BuildCommandPackage();
		}
	}

	protected ownCommandEntry BuildResult(DatagramPacket receivePacket)
			throws Exception {
		if (this.cmdType == ownCommandType.InquireRequest) {
			byte[] tmp = this.GetResultData(receivePacket);

			ownDeviceInformationEntry ret = new ownDeviceInformationEntry(tmp);

			if (ret.objType == ownCommandType.InquireSucceedAnswer) {
				ret.signalDeviceNumber ="";
				ret.signalDeviceNumber = ((Integer)((int)tmp[2] & 0xFF)).toString() + ".";
				ret.signalDeviceNumber = ret.signalDeviceNumber + ((Integer)((int)tmp[3] & 0xFF)).toString() + ".";
				ret.signalDeviceNumber = ret.signalDeviceNumber + ((Integer)((int)tmp[4] & 0xFF)).toString() + ".";
				ret.signalDeviceNumber = ret.signalDeviceNumber + ((Integer)((int)tmp[5] & 0xFF)).toString();
				
				ret.signalMACAddress = "";				 
				for ( int j = 6; j < 12; j++ )
				{
					String dhs = "00" + Integer.toHexString(((int)tmp[j] & 0xFF));
					dhs = dhs.substring(dhs.length() - 2, dhs.length()).toUpperCase();
					if ( ret.signalMACAddress != "" ) ret.signalMACAddress = ret.signalMACAddress + ":";
					ret.signalMACAddress = ret.signalMACAddress + dhs;					 
				}
				return ret;
			}

			return ret;
		} else if (this.cmdType == ownCommandType.SetUpRequest) {
			return new ownDeviceInformationSetAnswer(this
					.GetResultData(receivePacket));
		} else {
			return super.BuildResult(receivePacket);
		}
	} 
		

}
