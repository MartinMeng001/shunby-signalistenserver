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
public class sbCmdQueryAFault extends sbCommandBase {

    private int FaultNo;

    public sbCmdQueryAFault() {
        super(sbOperationObject.QueryAFault);
    }

    public sbCmdQueryAFault(int _FaultNo) {
        super(sbOperationObject.QueryAFault);
        this.FaultNo = _FaultNo;
    }

    @Override
    protected byte[] BuildCommandPackage() throws Exception {

        // Default 4 byte package, DeviceAddress [0x00] + Command + Value [0x00] + VerifyCode
        byte[] ret = new byte[5];
        ret[0] = 0x00;
        ret[1] = (byte) this.getOperationObject().getIndex();
        ret[2] = intToByteArray(FaultNo, 2)[1];
        ret[3] = intToByteArray(FaultNo, 2)[0];
        ret[4] = getVerifyCode(ret);

        return ret;
    }

    @Override
    protected sbCommandEntry BuildResult(byte[] receivePacket) throws Exception {
        sbQueryAFaultEntry ret = new sbQueryAFaultEntry(sbCommandBase.sbOperationObject.QueryAFault, receivePacket);
   
        if (ret.IsHasFaultCommand()) {
        	ret.setFaultNo(FaultNo); 
            ret.setFaultType(sbQueryAFaultEntry.FaultType.IndexOf((ret.getDevBuffer()[4]&0xff))); 
            try
            {
            Calendar cal = Calendar.getInstance();
            cal.set(
                    Integer.parseInt("20" + sbCommunicateCore.GetHexString(ret.getDevBuffer()[5]).trim()),
                    Integer.parseInt(sbCommunicateCore.GetHexString((byte) (ret.getDevBuffer()[6] - 1)).trim()),
                    Integer.parseInt(sbCommunicateCore.GetHexString(ret.getDevBuffer()[7]).trim()),
                    Integer.parseInt(sbCommunicateCore.GetHexString(ret.getDevBuffer()[8]).trim()),
                    Integer.parseInt(sbCommunicateCore.GetHexString(ret.getDevBuffer()[9]).trim()),
                    Integer.parseInt(sbCommunicateCore.GetHexString(ret.getDevBuffer()[10]).trim()));

            ret.setFaultDateTime(cal.getTime());
            }catch(Exception ex)
            {
            	Calendar cal = Calendar.getInstance();
            	cal.set(1999, 10, 30, 0, 0, 0);
            	ret.setFaultDateTime(cal.getTime());
            }
            ret.setFaultInfo(sbQueryAFaultEntry.FaultInfo.IndexOf( sbCommandBase.byteArrayToInt(new byte[]{ret.getDevBuffer()[11],ret.getDevBuffer()[12]})));
            sbQueryAFaultEntry.FaultInfo2 info2=ret.getFaultInfo2(ret.getDevBuffer()[11], ret.getDevBuffer()[12], ret.getFaultType().getIndex());
            ret.setFaultInfo2(info2);
            try
            {
                Calendar cal = Calendar.getInstance();
            cal.set(
                    Integer.parseInt("20" + sbCommunicateCore.GetHexString(ret.getDevBuffer()[13]).trim()),
                    Integer.parseInt(sbCommunicateCore.GetHexString((byte) (ret.getDevBuffer()[14] - 1)).trim()),
                    Integer.parseInt(sbCommunicateCore.GetHexString(ret.getDevBuffer()[15]).trim()),
                    Integer.parseInt(sbCommunicateCore.GetHexString(ret.getDevBuffer()[16]).trim()),
                    Integer.parseInt(sbCommunicateCore.GetHexString(ret.getDevBuffer()[17]).trim()),
                    Integer.parseInt(sbCommunicateCore.GetHexString(ret.getDevBuffer()[18]).trim()));
            ret.setFaultSolveDateTime(cal.getTime()); 
            }catch(Exception ex)
            {
            	Calendar cal = Calendar.getInstance();
            	cal.set(1999, 10, 30, 0, 0, 0);
            	ret.setFaultDateTime(cal.getTime());
            }
        }  
        return ret;
    }

    @Override
    public sbQueryAFaultEntry getValue(sbSignal signal) throws Exception {
        return (sbQueryAFaultEntry) super.getValue(signal);
    }
}
