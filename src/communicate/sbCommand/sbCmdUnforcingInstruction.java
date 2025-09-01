/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package communicate.sbCommand;

import communicate.sbCommand.sbForcingInstructionEntry.CommandValue; 
import communicate.smpCommunicate.sbSignal;

/**
 *
 * @author Wanghb
 */
public class sbCmdUnforcingInstruction  extends sbCommandBase{
    private CommandValue CommandValue;

    public sbCmdUnforcingInstruction() {
        super(sbCommandBase.sbOperationObject.UnforcingInstruction);
    }

    public sbCmdUnforcingInstruction(CommandValue _CommandValue) {
        super(sbCommandBase.sbOperationObject.UnforcingInstruction);
        this.CommandValue = _CommandValue;
    }

    @Override
    protected byte[] BuildCommandPackage() throws Exception { 
        // Default 4 byte package, DeviceAddress [0x00] + Command + Value [0x00] + VerifyCode
        byte[] ret = new byte[4];
        ret[0] = 0x00;
        ret[1] = (byte) this.getOperationObject().getIndex();
        ret[2] = 0x00; //     (byte)CommandValue.getIndex()
        ret[3] = getVerifyCode(ret);

        return ret;
    }

    @Override
    protected sbCommandEntry BuildResult(byte[] receivePacket) throws Exception { 
          return new sbUnforcingInstructionAnswer(receivePacket); 
    }

    @Override
    public sbUnforcingInstructionAnswer getValue(sbSignal signal) throws Exception {
        return (sbUnforcingInstructionAnswer) super.getValue(signal);
    }
}
