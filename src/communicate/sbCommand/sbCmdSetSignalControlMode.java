/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package communicate.sbCommand;

import communicate.smpCommunicate.sbSignal;

/**
 *
 * @author Wanghb
 */
public class sbCmdSetSignalControlMode extends sbCommandBase {

    private sbSignalControlModeEntry.ControlMode ControlMode;

    public sbCmdSetSignalControlMode(sbSignalControlModeEntry.ControlMode _ControlMode) {
        super(sbCommandBase.sbOperationObject.SetSignalControlMode);
        this.ControlMode = _ControlMode;
    }

    @Override
    protected byte[] BuildCommandPackage() throws Exception {
        // Default 4 byte package, DeviceAddress [0x00] + Command + Value [0x00] + VerifyCode
        byte[] ret = new byte[4];
        ret[0] = 0x00;
        ret[1] = (byte) this.getOperationObject().getIndex();
        ret[2] = (byte) ControlMode.getIndex();
        ret[3] = getVerifyCode(ret);

        return ret;
    }

    @Override
    protected sbCommandEntry BuildResult(byte[] receivePacket) throws Exception {
        return new sbStandardAnswer(sbOperationObject.SetSignalControlMode, receivePacket);
    }

    @Override
    public sbStandardAnswer getValue(sbSignal signal) throws Exception {
        return (sbStandardAnswer) super.getValue(signal);
    }
}
