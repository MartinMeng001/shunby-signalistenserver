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
public class sbCmdSetGreenConflictParameters extends sbCommandBase {

    public sbCmdSetGreenConflictParameters() {
        super(sbOperationObject.SetGreenConflictParameters);
    }

    @Override
    protected byte[] BuildCommandPackage() throws Exception {

        sbGetGreenConflictParametersEntry _Entry = (sbGetGreenConflictParametersEntry) this.downloadEntry;
        // Default 4 byte package, DeviceAddress [0x00] + Command + Value [0x00] + VerifyCode
        byte[] ret = new byte[7];
        ret[0] = 0x00;
        ret[1] = (byte) this.getOperationObject().getIndex();
        int tmp = 0;
        if (_Entry.ConflicTable.isEastWestLeftToSouthNorthLeft()) {
            tmp = (int) (tmp | Math.round(Math.pow(2, 0)));
        }
        if (_Entry.ConflicTable.isEastWestLeftToSouthNorthStraight()) {
            tmp = (int) (tmp | Math.round(Math.pow(2, 1)));
        }
        if (_Entry.ConflicTable.isEastWestStraightToSouthNorthLeft()) {
            tmp = (int) (tmp | Math.round(Math.pow(2, 2)));
        }
        if (_Entry.ConflicTable.isEastLeftToWestStraight()) {
            tmp = (int) (tmp | Math.round(Math.pow(2, 3)));
        }
        if (_Entry.ConflicTable.isEastStraightToEastLeft()) {
            tmp = (int) (tmp | Math.round(Math.pow(2, 4)));
        }
        if (_Entry.ConflicTable.isSouthLeftToNorthStraight()) {
            tmp = (int) (tmp | Math.round(Math.pow(2, 5)));
        }
        if (_Entry.ConflicTable.isSouthStraightToNorthLeft()) {
            tmp = (int) (tmp | Math.round(Math.pow(2, 6)));
        }
        tmp = (int) (tmp | Math.round(Math.pow(2, 7)));
        ret[2] = (byte) tmp;
        tmp = 0;
        if (_Entry.SynchronizationStraightDetectionType.isNonmotorVehicle()) {
            tmp = (int) (tmp | Math.round(Math.pow(2, 0)));
        }
        if (_Entry.SynchronizationStraightDetectionType.isAlternate()) {
            tmp = (int) (tmp | Math.round(Math.pow(2, 1)));
        }
        if (_Entry.SynchronizationStraightDetectionType.isPedestrian()) {
            tmp = (int) (tmp | Math.round(Math.pow(2, 2)));
        }
        ret[3] = (byte) tmp;
        ret[4] = 0x00;
        ret[5] = 0x00;
        ret[6] = getVerifyCode(ret);

        return ret;
    }

    @Override
    protected sbStandardAnswer BuildResult(byte[] receivePacket) throws Exception {
        return new sbStandardAnswer(sbOperationObject.SetGreenConflictParameters, receivePacket);
    }

    @Override
    public sbStandardAnswer setValue(sbSignal signal, sbCommandEntry Entry) throws Exception {
        return (sbStandardAnswer) super.setValue(signal, Entry);
    }
}
