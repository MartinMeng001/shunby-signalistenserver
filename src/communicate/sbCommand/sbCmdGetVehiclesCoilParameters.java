/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package communicate.sbCommand;

import communicate.sbCommand.sbVehiclesCoilParametersEntry.DirectionEnable;
import communicate.smpCommunicate.sbSignal;

/**
 *
 * @author Wanghb
 */
public class sbCmdGetVehiclesCoilParameters extends sbCommandBase {

    public sbCmdGetVehiclesCoilParameters() {
        super(sbOperationObject.QueryVehicleParameters);
    }

    @Override
    protected sbCommandEntry BuildResult(byte[] receivePacket) throws Exception {
        sbVehiclesCoilParametersEntry ret = new sbVehiclesCoilParametersEntry(sbOperationObject.QueryVehicleParameters, receivePacket);

        DirectionEnable EastDirectionEnable = ret.NewDirectionEnable();
        EastDirectionEnable.setCurrStatus(ret.getDevBuffer()[4] & 0xff);
        ret.EastDirectionEnable = EastDirectionEnable;

        DirectionEnable WestDirectionEnable = ret.NewDirectionEnable();
        WestDirectionEnable.setCurrStatus(ret.getDevBuffer()[5] & 0xff);
        ret.WestDirectionEnable = WestDirectionEnable;

        DirectionEnable SouthDirectionEnable = ret.NewDirectionEnable();
        SouthDirectionEnable.setCurrStatus(ret.getDevBuffer()[6] & 0xff);
        ret.SouthDirectionEnable = SouthDirectionEnable;

        DirectionEnable NorthDirectionEnable = ret.NewDirectionEnable();
        NorthDirectionEnable.setCurrStatus(ret.getDevBuffer()[7] & 0xff);
        ret.NorthDirectionEnable = NorthDirectionEnable;

        return ret;
    }

    @Override
    public sbVehiclesCoilParametersEntry getValue(sbSignal signal) throws Exception {
        return (sbVehiclesCoilParametersEntry) super.getValue(signal);
    }
}
