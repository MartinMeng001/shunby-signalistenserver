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
public class sbCmdSetSignalStatus extends sbCommandBase {

    public sbCmdSetSignalStatus() {
        super(sbCommandBase.sbOperationObject.SetSignalStatus);
    }

    @Override
    protected byte[] BuildCommandPackage() throws Exception {

        sbSignalStatusEntry _Entry = (sbSignalStatusEntry) this.downloadEntry;

        // Default 4 byte package, DeviceAddress [0x00] + Command + Value [0x00] + VerifyCode
      
        byte[] ret = new byte[17];
        ret[0] = 0x00;
        ret[1] = (byte) this.getOperationObject().getIndex();
        ret[2] = intToByteArray(_Entry.ControlTime, 2)[1];
        ret[3] = intToByteArray(_Entry.ControlTime, 2)[0];

        ret[4] = (byte) _Entry.East.RedLight.getCurrentStatus();
        ret[5] = (byte) _Entry.East.YellowLight.getCurrentStatus();
        ret[6] = (byte) _Entry.East.GreenLight.getCurrentStatus();

        ret[7] = (byte) _Entry.West.RedLight.getCurrentStatus();
        ret[8] = (byte) _Entry.West.YellowLight.getCurrentStatus();
        ret[9] = (byte) _Entry.West.GreenLight.getCurrentStatus();

        ret[10] = (byte) _Entry.South.RedLight.getCurrentStatus();
        ret[11] = (byte) _Entry.South.YellowLight.getCurrentStatus();
        ret[12] = (byte) _Entry.South.GreenLight.getCurrentStatus();

        ret[13] = (byte) _Entry.North.RedLight.getCurrentStatus();
        ret[14] = (byte) _Entry.North.YellowLight.getCurrentStatus();
        ret[15] = (byte) _Entry.North.GreenLight.getCurrentStatus();

        ret[16] = getVerifyCode(ret);

        return ret;
    }

    @Override
    protected sbCommandEntry BuildResult(byte[] receivePacket) throws Exception {
        return new sbSetSignalStatusAnswer(receivePacket);
    }

    @Override
    public sbSetSignalStatusAnswer setValue(sbSignal signal, sbCommandEntry Entry) throws Exception {
        return (sbSetSignalStatusAnswer) super.setValue(signal, Entry);
    }
}
