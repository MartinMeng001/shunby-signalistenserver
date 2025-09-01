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
public class sbCmdGetGreenConflictParameters extends sbCommandBase {

    public sbCmdGetGreenConflictParameters() {
        super(sbOperationObject.GetGreenConflictParameters);
    }

    @Override
    protected sbCommandEntry BuildResult(byte[] receivePacket) throws Exception {
        sbGetGreenConflictParametersEntry ret = new sbGetGreenConflictParametersEntry(sbCommandBase.sbOperationObject.GetGreenConflictParameters, receivePacket);
        if (ret.getSucceed()) {
            ret.ConflicTable.setConflicTable(ret.getDevBuffer()[4] & 0xFF);
            ret.SynchronizationStraightDetectionType.setTypeValue(ret.getDevBuffer()[5] & 0xFF);
        }
        return ret;
    }

    @Override
    public sbGetGreenConflictParametersEntry getValue(sbSignal signal) throws Exception {
        return (sbGetGreenConflictParametersEntry) super.getValue(signal);
    }
}