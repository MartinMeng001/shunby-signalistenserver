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
public class sbCmdSetVehiclesCoilParameters extends sbCommandBase {

    public sbCmdSetVehiclesCoilParameters() {
        super(sbCommandBase.sbOperationObject.SetVehicleParameters);
    }

    @Override
    protected byte[] BuildCommandPackage() throws Exception {

        sbVehiclesCoilParametersEntry _Entry = (sbVehiclesCoilParametersEntry) this.downloadEntry;

        // Default 4 byte package, DeviceAddress [0x00] + Command + Value [0x00] + VerifyCode
        byte[] ret = new byte[7];
        ret[0] = 0x00;
        ret[1] = (byte) this.getOperationObject().getIndex();
        int tmp = 0;
        if (_Entry.EastDirectionEnable.isBeforeTurnLeft()) {
            tmp = (int) (tmp | Math.round(Math.pow(2, 0)));
        }
        if (_Entry.EastDirectionEnable.isAfterTurnLeft()) {
            tmp = (int) (tmp | Math.round(Math.pow(2, 1)));
        }
        if (_Entry.EastDirectionEnable.isBeforeStraight()) {
            tmp = (int) (tmp | Math.round(Math.pow(2, 2)));
        }
        if (_Entry.EastDirectionEnable.isAfterStraight()) {
            tmp = (int) (tmp | Math.round(Math.pow(2, 3)));
        }
        ret[2] = (byte) tmp;
        tmp = 0;
        if (_Entry.WestDirectionEnable.isBeforeTurnLeft()) {
            tmp = (int) (tmp | Math.round(Math.pow(2, 0)));
        }
        if (_Entry.WestDirectionEnable.isAfterTurnLeft()) {
            tmp = (int) (tmp | Math.round(Math.pow(2, 1)));
        }
        if (_Entry.WestDirectionEnable.isBeforeStraight()) {
            tmp = (int) (tmp | Math.round(Math.pow(2, 2)));
        }
        if (_Entry.WestDirectionEnable.isAfterStraight()) {
            tmp = (int) (tmp | Math.round(Math.pow(2, 3)));
        }
        ret[3] = (byte) tmp;
        tmp = 0;
        if (_Entry.SouthDirectionEnable.isBeforeTurnLeft()) {
            tmp = (int) (tmp | Math.round(Math.pow(2, 0)));
        }
        if (_Entry.SouthDirectionEnable.isAfterTurnLeft()) {
            tmp = (int) (tmp | Math.round(Math.pow(2, 1)));
        }
        if (_Entry.SouthDirectionEnable.isBeforeStraight()) {
            tmp = (int) (tmp | Math.round(Math.pow(2, 2)));
        }
        if (_Entry.SouthDirectionEnable.isAfterStraight()) {
            tmp = (int) (tmp | Math.round(Math.pow(2, 3)));
        }
        ret[4] = (byte) tmp;
        tmp = 0;
        if (_Entry.NorthDirectionEnable.isBeforeTurnLeft()) {
            tmp = (int) (tmp | Math.round(Math.pow(2, 0)));
        }
        if (_Entry.NorthDirectionEnable.isAfterTurnLeft()) {
            tmp = (int) (tmp | Math.round(Math.pow(2, 1)));
        }
        if (_Entry.NorthDirectionEnable.isBeforeStraight()) {
            tmp = (int) (tmp | Math.round(Math.pow(2, 2)));
        }
        if (_Entry.NorthDirectionEnable.isAfterStraight()) {
            tmp = (int) (tmp | Math.round(Math.pow(2, 3)));
        }
        ret[5] = (byte) tmp;
        ret[6] = getVerifyCode(ret);

        return ret;
    }

    @Override
    protected sbStandardAnswer BuildResult(byte[] receivePacket) throws Exception {
        return new sbStandardAnswer(sbCommandBase.sbOperationObject.SetVehicleParameters, receivePacket);
    }

    @Override
    public sbStandardAnswer setValue(sbSignal signal, sbCommandEntry Entry) throws Exception {
        return (sbStandardAnswer) super.setValue(signal, Entry);
    }
}
