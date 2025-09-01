package communicate.ownCommand;

import communicate.ownCommand.ownCommandBase.ownCommandType;
import communicate.smpCommunicate.ownSignal;
import java.net.DatagramPacket;

public class ownCmdInductionInfoControl extends ownCommandBase
{
	private int screenID;
  private ownCmdInductionInfoControl(ownCommandBase.ownCommandType CommandType, ownCommandBase.ownOperationObject OperationObject)
  {
    super(CommandType, ownCommandBase.ownOperationObject.InductionInfoControl);
  }

  public ownCmdInductionInfoControl(ownCommandBase.ownCommandType CommandType) {
    super(CommandType, ownCommandBase.ownOperationObject.InductionInfoControl);
  }

	public ownInductionInfoControlEntry getValue(ownCommunicateCore core,ownSignal signal,int screenID ) throws Exception { 
		this.screenID = screenID;
		return (ownInductionInfoControlEntry) super.getValue(core, signal);
	}

  public ownInductionInfoControlAnswer setValue(ownCommunicateCore core, ownSignal signal, ownInductionInfoControlEntry Entry) throws Exception {
    return (ownInductionInfoControlAnswer)super.setValue(core, signal, Entry);
  }

  
	protected byte[] BuildCommandPackage() throws Exception {
		if (this.cmdType == ownCommandType.InquireRequest) {
			int tmp = screenID;
			return new byte[]{
							( byte ) ownCommandType.InquireRequest.getIndex(),
							( byte ) this.getOperationObject().getIndex(),
							( byte ) tmp
					};
		} else if (this.cmdType == ownCommandType.SetUpRequest) { 
			ownInductionInfoControlEntry entry = (ownInductionInfoControlEntry) this.downloadEntry;
			return new byte[] {
					(byte) this.getCommandType().getIndex(),
					(byte) this.getOperationObject().getIndex(), 
					(byte) entry.tguidanceScreenNO,
					(byte) entry.InductionInfoNO,
					(byte) entry.tguidanceTemplateNO
					
			}; 
		} else {
			return super.BuildCommandPackage();
		}
	}


	protected ownCommandEntry BuildResult(DatagramPacket receivePacket)
		throws Exception {
		if (this.cmdType == ownCommandType.InquireRequest) {
			byte[] tmp = this.GetResultData(receivePacket);
		
			ownInductionInfoControlEntry ret = new ownInductionInfoControlEntry(tmp);
		
			if (ret.objType == ownCommandType.InquireSucceedAnswer) {
				
				//ret.tguidanceScreenNO=( int ) tmp[2] & 0xFF;
				ret.InductionInfoNO=( int ) tmp[2] & 0xFF;
				ret.tguidanceTemplateNO=( int ) tmp[3] & 0xFF;
		
				return ret;
			}
			return ret;
		} 
		 else if (this.cmdType == ownCommandType.SetUpRequest) {
			return new ownInductionInfoControlAnswer(this
					.GetResultData(receivePacket));
		} else {
			return super.BuildResult(receivePacket);
		}	
	}
}
