package communicate.ownCommand;

import communicate.smpCommunicate.ownSignal;
import java.net.DatagramPacket;
import java.util.Vector;

public class ownExtensionConfigA extends ownCommandBase {
	public ownExtensionConfigA(ownCommandBase.ownCommandType CommandType) {
		super(CommandType, ownCommandBase.ownOperationObject.ConfigExtensionA);
	}
	
	public ownExtensionConfigAnswer setValue(ownCommunicateCore core, ownSignal signal, ownExtensionConfigAEntry Entry) throws Exception{
		return  (ownExtensionConfigAnswer)super.setValue(core, signal, Entry);
	}
	public ownExtensionConfigAEntry getValue(ownCommunicateCore core, ownSignal signal) throws Exception{
		return (ownExtensionConfigAEntry) super.getValue(core, signal);
	}
	
	protected byte[] BuildCommandPackage() throws Exception{
		//System.out.println("???");
		if(this.cmdType == ownCommandBase.ownCommandType.SetUpRequest) {
			ownExtensionConfigAEntry entry = (ownExtensionConfigAEntry) this.downloadEntry;
			Vector<Integer> buffer = new Vector<Integer>();
			buffer.add(ownCommandType.SetUpRequest.getIndex());
			buffer.add(this.getOperationObject().getIndex());
			buffer.add((int)intToByteArray(entry.getQuitTime4Remote(), 2)[0]);
			buffer.add((int)intToByteArray(entry.getQuitTime4Remote(), 2)[1]);
			buffer.add((int)intToByteArray(entry.getIntervalTime4PersonReq(), 2)[0]);
			buffer.add((int)intToByteArray(entry.getIntervalTime4PersonReq(), 2)[1]);
			for(int i=6;i<50;i++)buffer.add(0);
			byte[] ret = new byte[buffer.size()];
			for(int i=0;i<buffer.size();i++) {
				ret[i]=(byte)((int)buffer.elementAt(i)&0xFF);
			}
			return ret;
		}else {
			return super.BuildCommandPackage();
		}
	}
	protected ownCommandEntry BuildResult(DatagramPacket receivePacket) throws Exception{
		if(this.cmdType == ownCommandType.InquireRequest) {
			byte[] tmp = this.GetResultData(receivePacket);
			int quitTime = byteArrayToInt(new byte[] {(byte)(tmp[2]&0xFF), (byte)(tmp[3]&0xFF)});
			int personReq = byteArrayToInt(new byte[] {(byte)(tmp[4]&0xFF), (byte)(tmp[5]&0xFF)});
			ownExtensionConfigAEntry ret = new ownExtensionConfigAEntry(tmp);
			ret.setQuitTime4Remote(quitTime);
			ret.setIntervalTime4PersonReq(personReq);
			return ret;
		}else {
			byte[] tmp = this.GetResultData(receivePacket);
			//ownExtensionConfigAEntry ret = new ownExtensionConfigAEntry(tmp);
			//return ret;
			if (((tmp[0] & 0xFF) != 4) && ((tmp[1] & 0xFF) == ownCommandBase.ownOperationObject.ConfigExtensionA.getIndex())){
				if((tmp[2]&0xFF)==0) return null;
			};
			//return new ownCommandEntry(ownCommandType.IndexOf(tmp[0]), ownOperationObject.ConfigExtensionA, tmp);//GetResultData(receivePacket)
			return super.BuildResult(receivePacket);
		}
	}
}
