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
public class sbCmdForceChangessignalState extends sbCommandBase {

    private CommandValue _CommandValue;

    public sbCmdForceChangessignalState() {
        super(sbCommandBase.sbOperationObject.ForceChangeSignalState);
    }

    public sbCmdForceChangessignalState(CommandValue commandValue) {
        super(sbCommandBase.sbOperationObject.ForceChangeSignalState);
        _CommandValue = commandValue;
    }

   @Override
    protected byte[] BuildCommandPackage() throws Exception { 
        // Default 4 byte package, DeviceAddress [0x00] + Command + Value [0x00] + VerifyCode
        byte[] ret = new byte[4];
        ret[0] = 0x00;
        ret[1] = (byte) this.getOperationObject().getIndex();
        ret[2] = (byte)_CommandValue.getIndex();      
        ret[3] = getVerifyCode(ret);

        return ret;
    }

    @Override
    protected sbCommandEntry BuildResult(byte[] receivePacket) throws Exception { 
          return new sbForceChangeSignalStateAnswer(receivePacket); 
    }

    @Override
    public sbForceChangeSignalStateAnswer getValue(sbSignal signal) throws Exception {
        return (sbForceChangeSignalStateAnswer) super.getValue(signal);
    }
}
