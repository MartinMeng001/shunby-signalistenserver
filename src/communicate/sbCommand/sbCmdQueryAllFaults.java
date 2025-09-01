/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package communicate.sbCommand;

import communicate.smpCommunicate.sbSignal;
import java.util.Calendar;

/**
 *
 * @author Wanghb
 */
public class sbCmdQueryAllFaults extends sbCommandBase {

    private int FaultNo;

    public sbCmdQueryAllFaults() {
        super(sbOperationObject.FaultQuery);
    }

    public sbCmdQueryAllFaults(int _FaultNo) {
        super(sbOperationObject.FaultQuery);
        this.FaultNo = _FaultNo;
    }

    @Override
    protected byte[] BuildCommandPackage() throws Exception {

        // Default 4 byte package, DeviceAddress [0x00] + Command + Value [0x00] + VerifyCode
        byte[] ret = new byte[5];
        ret[0] = 0x00;
        ret[1] = (byte) this.getOperationObject().getIndex();
        ret[2] = 0x00;  
        ret[3] = 0x00; 
        ret[4] = getVerifyCode(ret);

        return ret;
    }

    @Override
    protected sbCommandEntry BuildResult(byte[] receivePacket) throws Exception {
        sbQueryAllFaultEntry _Entry = new sbQueryAllFaultEntry(sbCommandBase.sbOperationObject.FaultQuery, receivePacket);
        if (!_Entry.IsNoFaultCommand()) {
            int count=(_Entry.getDevBuffer().length-3-2-2)/17;
            for (int i = 3; i < count; i++) {
                sbQueryAFaultEntry ret = new sbQueryAFaultEntry(sbCommandBase.sbOperationObject.FaultQuery, receivePacket);

                ret.setFaultType(sbQueryAFaultEntry.FaultType.IndexOf(ret.getDevBuffer()[i+1] & 0xff));

                Calendar cal = Calendar.getInstance();
                cal.set(
                        Integer.parseInt("20" + sbCommunicateCore.GetHexString(ret.getDevBuffer()[i+2]).trim()),
                        Integer.parseInt(sbCommunicateCore.GetHexString((byte) (ret.getDevBuffer()[i+3] - 1)).trim()),
                        Integer.parseInt(sbCommunicateCore.GetHexString(ret.getDevBuffer()[i+4]).trim()),
                        Integer.parseInt(sbCommunicateCore.GetHexString(ret.getDevBuffer()[i+5]).trim()),
                        Integer.parseInt(sbCommunicateCore.GetHexString(ret.getDevBuffer()[i+6]).trim()),
                        Integer.parseInt(sbCommunicateCore.GetHexString(ret.getDevBuffer()[i+7]).trim()));

                ret.setFaultDateTime(cal.getTime());

                ret.setFaultInfo(sbQueryAFaultEntry.FaultInfo.IndexOf(ret.getDevBuffer()[i+8]& 0xff));

                cal.set(
                        Integer.parseInt("20" + sbCommunicateCore.GetHexString(ret.getDevBuffer()[i+9]).trim()),
                        Integer.parseInt(sbCommunicateCore.GetHexString((byte) (ret.getDevBuffer()[i+10] - 1)).trim()),
                        Integer.parseInt(sbCommunicateCore.GetHexString(ret.getDevBuffer()[i+11]).trim()),
                        Integer.parseInt(sbCommunicateCore.GetHexString(ret.getDevBuffer()[i+12]).trim()),
                        Integer.parseInt(sbCommunicateCore.GetHexString(ret.getDevBuffer()[i+13]).trim()),
                        Integer.parseInt(sbCommunicateCore.GetHexString(ret.getDevBuffer()[i+14]).trim()));
                ret.setFaultSolveDateTime(cal.getTime());

                _Entry.QueryAllFaultEntry.add(ret);
                
                i=i+15;
            }
        }
        return _Entry;
    }

    @Override
    public sbQueryAllFaultEntry getValue(sbSignal signal) throws Exception {
        return (sbQueryAllFaultEntry) super.getValue(signal);
    }
}
