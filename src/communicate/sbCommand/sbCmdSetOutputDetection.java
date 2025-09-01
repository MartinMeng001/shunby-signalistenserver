/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package communicate.sbCommand;

import communicate.smpCommunicate.sbSignal;

/**
 *
 * @author Administrator
 */
public class sbCmdSetOutputDetection extends sbCommandBase {

    public sbCmdSetOutputDetection() {
        super(sbCommandBase.sbOperationObject.SetOutputDetection);
    }

    @Override
    protected byte[] BuildCommandPackage() throws Exception {

        sbOutputDetectionEntry _Entry = (sbOutputDetectionEntry) this.downloadEntry;

        // Default 4 byte package, DeviceAddress [0x00] + Command + Value [0x00] + VerifyCode
        byte[] ret = new byte[15];
        ret[0] = 0x00;
        ret[1] = (byte) this.getOperationObject().getIndex();

        ret[2] = (byte) _Entry.East.RedLight.getCurrentStatus();
        ret[3] = (byte) _Entry.East.YellowLight.getCurrentStatus();
        ret[4] = (byte) _Entry.East.GreenLight.getCurrentStatus();

        ret[5] = (byte) _Entry.West.RedLight.getCurrentStatus();
        ret[6] = (byte) _Entry.West.YellowLight.getCurrentStatus();
        ret[7] = (byte) _Entry.West.GreenLight.getCurrentStatus();

        ret[8] = (byte) _Entry.South.RedLight.getCurrentStatus();
        ret[9] = (byte) _Entry.South.YellowLight.getCurrentStatus();
        ret[10] = (byte) _Entry.South.GreenLight.getCurrentStatus();

        ret[11] = (byte) _Entry.North.RedLight.getCurrentStatus();
        ret[12] = (byte) _Entry.North.YellowLight.getCurrentStatus();
        ret[13] = (byte) _Entry.North.GreenLight.getCurrentStatus();

        ret[14] = getVerifyCode(ret);

        return ret;
    }

    @Override
    protected sbStandardAnswer BuildResult(byte[] receivePacket) throws Exception {
        return new sbStandardAnswer(sbCommandBase.sbOperationObject.SetOutputDetection, receivePacket);
    }

    @Override
    public sbStandardAnswer setValue(sbSignal signal, sbCommandEntry Entry) throws Exception {
        return (sbStandardAnswer) super.setValue(signal, Entry);
    }
}
