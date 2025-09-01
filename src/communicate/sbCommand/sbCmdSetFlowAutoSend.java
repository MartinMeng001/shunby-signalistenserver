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
public class sbCmdSetFlowAutoSend extends sbCommandBase {

    public sbCmdSetFlowAutoSend() {
        super(sbOperationObject.SetFlowAutoSend);
    }

    @Override
    protected byte[] BuildCommandPackage() throws Exception {

        sbSetFlowAutoSendEntry _Entry = (sbSetFlowAutoSendEntry) this.downloadEntry;
        // Default 4 byte package, DeviceAddress [0x00] + Command + Value [0x00] + VerifyCode
        byte[] ret = new byte[4];
        ret[0] = 0x00;
        ret[1] = (byte) this.getOperationObject().getIndex();
        ret[2] = (byte) _Entry.getOpenStatus().getIndex();
        ret[3] = getVerifyCode(ret);

        return ret;
    }

    @Override
    protected sbCommandEntry BuildResult(byte[] receivePacket) throws Exception {
        return new sbSetFlowAutoSendAnswer(receivePacket);
    }

    @Override
    public sbSetFlowAutoSendAnswer setValue(sbSignal signal, sbCommandEntry Entry) throws Exception {
        return (sbSetFlowAutoSendAnswer) super.setValue(signal, Entry);
    }
}
