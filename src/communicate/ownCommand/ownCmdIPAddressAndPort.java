package communicate.ownCommand;

import java.net.DatagramPacket;

import communicate.smpCommunicate.ownSignal;

public class ownCmdIPAddressAndPort  extends ownCommandBase{
	public ownCmdIPAddressAndPort(ownCommandType CommandType,
			ownOperationObject OperationObject) {
		super(CommandType, ownOperationObject.IPAndAddressAndPort);
	}
	public ownCmdIPAddressAndPort(ownCommandType CommandType) {
		super(CommandType, ownOperationObject.IPAndAddressAndPort);
	}

	// 方法
	public ownIPAddressAndPortEntry getValue(ownCommunicateCore core,ownSignal signal) throws Exception {
		return (ownIPAddressAndPortEntry) super.getValue(core, signal);
	}

	public ownIPAddressAndPortSetAnswer setValue(ownCommunicateCore core,ownSignal signal, ownIPAddressAndPortEntry Entry) throws Exception {
		return (ownIPAddressAndPortSetAnswer) super.setValue(core, signal, Entry);
	}

	protected byte[] BuildCommandPackage() throws Exception {
		if (this.cmdType == ownCommandType.InquireRequest) {
			return new byte[] {
					(byte) ownCommandType.InquireRequest.getIndex(),
					(byte) this.getOperationObject().getIndex() };
		} else if (this.cmdType == ownCommandType.SetUpRequest) {
			ownIPAddressAndPortEntry entry = (ownIPAddressAndPortEntry) this.downloadEntry;
			
			String[] SignalIPAddress=entry.SignalIPAddress.replace('.',':').split(":");
			String[] SignalSubnetMask=entry.SignalSubnetMask.replace('.',':').split(":");
			String[] SignalGateway=entry.SignalGateway.replace('.',':').split(":");
			int SignalPort=entry.SignalPort;
			String[] CenterIPAddress=entry.CenterIPAddress.replace('.',':').split(":");
			int CenterPort=entry.CenterPort;
			String[] EastIPAddress=entry.EastIPAddress.replace('.',':').split(":");
			String[] SorthIPAddress=entry.SorthIPAddress.replace('.',':').split(":");
			String[] WestIPAddress=entry.WestIPAddress.replace('.',':').split(":");
			String[] NorthIPAddress=entry.NorthIPAddress.replace('.',':').split(":");
 
			return new byte[] {
					(byte) this.getCommandType().getIndex(),
					(byte) this.getOperationObject().getIndex(),
					
					(byte)Integer.parseInt(SignalIPAddress[0]),   
					(byte)Integer.parseInt(SignalIPAddress[1]),   
					(byte)Integer.parseInt(SignalIPAddress[2]),   
					(byte)Integer.parseInt(SignalIPAddress[3]), 
					
					(byte)Integer.parseInt(SignalSubnetMask[0]),   
					(byte)Integer.parseInt(SignalSubnetMask[1]),   
					(byte)Integer.parseInt(SignalSubnetMask[2]),   
					(byte)Integer.parseInt(SignalSubnetMask[3]), 
					
					(byte)Integer.parseInt(SignalGateway[0]),   
					(byte)Integer.parseInt(SignalGateway[1]),   
					(byte)Integer.parseInt(SignalGateway[2]),   
					(byte)Integer.parseInt(SignalGateway[3]), 
					
					
					(ownCommandBase.intToByteArray(SignalPort, 2))[0],
					(ownCommandBase.intToByteArray(SignalPort, 2))[1],  

					(byte)Integer.parseInt(CenterIPAddress[0]),   
					(byte)Integer.parseInt(CenterIPAddress[1]),   
					(byte)Integer.parseInt(CenterIPAddress[2]),   
					(byte)Integer.parseInt(CenterIPAddress[3]),  
					
					(ownCommandBase.intToByteArray(CenterPort, 2))[0],
					(ownCommandBase.intToByteArray(CenterPort, 2))[1],   
					 
					(byte)Integer.parseInt(EastIPAddress[0]),   
					(byte)Integer.parseInt(EastIPAddress[1]),   
					(byte)Integer.parseInt(EastIPAddress[2]),   
					(byte)Integer.parseInt(EastIPAddress[3]), 

					(byte)Integer.parseInt(SorthIPAddress[0]),   
					(byte)Integer.parseInt(SorthIPAddress[1]),   
					(byte)Integer.parseInt(SorthIPAddress[2]),   
					(byte)Integer.parseInt(SorthIPAddress[3]), 

					(byte)Integer.parseInt(WestIPAddress[0]),   
					(byte)Integer.parseInt(WestIPAddress[1]),   
					(byte)Integer.parseInt(WestIPAddress[2]),   
					(byte)Integer.parseInt(WestIPAddress[3]), 

					(byte)Integer.parseInt(NorthIPAddress[0]),   
					(byte)Integer.parseInt(NorthIPAddress[1]),   
					(byte)Integer.parseInt(NorthIPAddress[2]),   
					(byte)Integer.parseInt(NorthIPAddress[3]) 
			}; 
		} else {
			return super.BuildCommandPackage();
		}
	}

	protected ownCommandEntry BuildResult(DatagramPacket receivePacket)
			throws Exception {
		if (this.cmdType == ownCommandType.InquireRequest) {
			byte[] tmp = this.GetResultData(receivePacket);

			ownIPAddressAndPortEntry ret = new ownIPAddressAndPortEntry(tmp);

			if (ret.objType == ownCommandType.InquireSucceedAnswer) {
				ret.SignalIPAddress ="";
				ret.SignalIPAddress = ((Integer)((int)tmp[2] & 0xFF)).toString() + ".";
				ret.SignalIPAddress = ret.SignalIPAddress + ((Integer)((int)tmp[3] & 0xFF)).toString() + ".";
				ret.SignalIPAddress = ret.SignalIPAddress + ((Integer)((int)tmp[4] & 0xFF)).toString() + ".";
				ret.SignalIPAddress = ret.SignalIPAddress + ((Integer)((int)tmp[5] & 0xFF)).toString();
				
				ret.SignalSubnetMask ="";
				ret.SignalSubnetMask = ((Integer)((int)tmp[6] & 0xFF)).toString() + ".";
				ret.SignalSubnetMask = ret.SignalSubnetMask + ((Integer)((int)tmp[7] & 0xFF)).toString() + ".";
				ret.SignalSubnetMask = ret.SignalSubnetMask + ((Integer)((int)tmp[8] & 0xFF)).toString() + ".";
				ret.SignalSubnetMask = ret.SignalSubnetMask + ((Integer)((int)tmp[9] & 0xFF)).toString();
				
				ret.SignalGateway ="";
				ret.SignalGateway = ((Integer)((int)tmp[10] & 0xFF)).toString() + ".";
				ret.SignalGateway = ret.SignalGateway + ((Integer)((int)tmp[11] & 0xFF)).toString() + ".";
				ret.SignalGateway = ret.SignalGateway + ((Integer)((int)tmp[12] & 0xFF)).toString() + ".";
				ret.SignalGateway = ret.SignalGateway + ((Integer)((int)tmp[13] & 0xFF)).toString();
				
				ret.SignalPort=ownCommandBase.byteArrayToInt(new byte[] { ((byte) (tmp[14] & 0xFF)),((byte) (tmp[15] & 0xFF)) } );				 
				
				ret.CenterIPAddress ="";
				ret.CenterIPAddress = ((Integer)((int)tmp[16] & 0xFF)).toString() + ".";
				ret.CenterIPAddress = ret.CenterIPAddress + ((Integer)((int)tmp[17] & 0xFF)).toString() + ".";
				ret.CenterIPAddress = ret.CenterIPAddress + ((Integer)((int)tmp[18] & 0xFF)).toString() + ".";
				ret.CenterIPAddress = ret.CenterIPAddress + ((Integer)((int)tmp[19] & 0xFF)).toString();

				ret.CenterPort=ownCommandBase.byteArrayToInt(new byte[] { ((byte) (tmp[20] & 0xFF)),((byte) (tmp[21] & 0xFF)) } );	
				
				ret.EastIPAddress ="";
				ret.EastIPAddress = ((Integer)((int)tmp[22] & 0xFF)).toString() + ".";
				ret.EastIPAddress = ret.EastIPAddress + ((Integer)((int)tmp[23] & 0xFF)).toString() + ".";
				ret.EastIPAddress = ret.EastIPAddress + ((Integer)((int)tmp[24] & 0xFF)).toString() + ".";
				ret.EastIPAddress = ret.EastIPAddress + ((Integer)((int)tmp[25] & 0xFF)).toString();
				
				ret.SorthIPAddress ="";
				ret.SorthIPAddress = ((Integer)((int)tmp[26] & 0xFF)).toString() + ".";
				ret.SorthIPAddress = ret.SorthIPAddress + ((Integer)((int)tmp[27] & 0xFF)).toString() + ".";
				ret.SorthIPAddress = ret.SorthIPAddress + ((Integer)((int)tmp[28] & 0xFF)).toString() + ".";
				ret.SorthIPAddress = ret.SorthIPAddress + ((Integer)((int)tmp[29] & 0xFF)).toString();
				
				ret.WestIPAddress ="";
				ret.WestIPAddress = ((Integer)((int)tmp[30] & 0xFF)).toString() + ".";
				ret.WestIPAddress = ret.WestIPAddress + ((Integer)((int)tmp[31] & 0xFF)).toString() + ".";
				ret.WestIPAddress = ret.WestIPAddress + ((Integer)((int)tmp[32] & 0xFF)).toString() + ".";
				ret.WestIPAddress = ret.WestIPAddress + ((Integer)((int)tmp[33] & 0xFF)).toString();
				
				ret.NorthIPAddress ="";
				ret.NorthIPAddress = ((Integer)((int)tmp[34] & 0xFF)).toString() + ".";
				ret.NorthIPAddress = ret.NorthIPAddress + ((Integer)((int)tmp[35] & 0xFF)).toString() + ".";
				ret.NorthIPAddress = ret.NorthIPAddress + ((Integer)((int)tmp[36] & 0xFF)).toString() + ".";
				ret.NorthIPAddress = ret.NorthIPAddress + ((Integer)((int)tmp[37] & 0xFF)).toString();
				
				return ret;
			}

			return ret;
		} else if (this.cmdType == ownCommandType.SetUpRequest) {
			return new ownIPAddressAndPortSetAnswer(this
					.GetResultData(receivePacket));
		} else {
			return super.BuildResult(receivePacket);
		}
	} 
		
}
