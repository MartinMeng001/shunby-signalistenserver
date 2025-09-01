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
public class sbCmdGetSpecifiedPeriodList extends sbCommandBase {

    private int PeriodNo;

    public sbCmdGetSpecifiedPeriodList() {
        super(sbOperationObject.GetSpecifiedPeriod);
    }

    public sbCmdGetSpecifiedPeriodList(int _PeriodNo) {
        super(sbOperationObject.GetSpecifiedPeriod);
        this.PeriodNo = _PeriodNo;
    }

    @Override
    protected byte[] BuildCommandPackage() throws Exception {

        // Default 4 byte package, DeviceAddress [0x00] + Command + Value [0x00] + VerifyCode
        byte[] ret = new byte[4];
        ret[0] = 0x00;
        ret[1] = (byte) this.getOperationObject().getIndex();
        ret[2] = (byte) PeriodNo;
        ret[3] = getVerifyCode(ret);

        return ret;
    }

    @Override
    protected sbCommandEntry BuildResult(byte[] receivePacket) throws Exception {
        sbPeriodListEntry ret = new sbPeriodListEntry(sbOperationObject.GetSpecifiedPeriod, receivePacket);

        if (ret.getSucceed()) {

            for (int i = 0; i < ret.devBuffer.length - 5; i++) {
                sbPeriodEntry _sbPeriodEntry = new sbPeriodEntry(sbOperationObject.GetCurrentPeriod, receivePacket);
                _sbPeriodEntry.setPeriodCode(ret.getDevBuffer()[i + 4] & 0xFF);
                int PeriodCount = ret.getDevBuffer()[i + 5] & 0xFF;
                _sbPeriodEntry.setRealPeriodCount(PeriodCount % 100);
                _sbPeriodEntry.setIsEnable(((PeriodCount / 100) == 1));
                _sbPeriodEntry.setSchemeNo(ret.getDevBuffer()[i + 6] & 0xFF);
                _sbPeriodEntry.setPeriodNo(ret.getDevBuffer()[i + 7] & 0xFF);
                _sbPeriodEntry.setStartTimeHour((int)(getFourByte(ret.getDevBuffer()[i + 8], 1)*10+getFourByte(ret.getDevBuffer()[i + 8], 0)));
                _sbPeriodEntry.setStartTimeMinute((int)(getFourByte(ret.getDevBuffer()[i + 9], 1)*10+getFourByte(ret.getDevBuffer()[i + 9], 0)));
                _sbPeriodEntry.setEndTimeHour((int)(getFourByte(ret.getDevBuffer()[i + 10], 1)*10+getFourByte(ret.getDevBuffer()[i + 10], 0)));
                _sbPeriodEntry.setEndTimeHourMinute((int)(getFourByte(ret.getDevBuffer()[i + 11], 1)*10+getFourByte(ret.getDevBuffer()[i + 11], 0)));
                //                _sbPeriodEntry.StartDateMonth = Integer.parseInt(sbCommunicateCore.GetHexString((byte) (ret.getDevBuffer()[i + 12] - 1)).trim());
//                _sbPeriodEntry.StartDateDay = Integer.parseInt(sbCommunicateCore.GetHexString((byte) (ret.getDevBuffer()[i + 13])).trim());
//                _sbPeriodEntry.EndDateMonth = Integer.parseInt(sbCommunicateCore.GetHexString((byte) (ret.getDevBuffer()[i + 14] - 1)).trim());
//                _sbPeriodEntry.EndDateDay = Integer.parseInt(sbCommunicateCore.GetHexString((byte) (ret.getDevBuffer()[i + 15])).trim());
                if(ret.getDevBuffer()[i+12]==0){
                        _sbPeriodEntry.setStartDateTime(null);
                        _sbPeriodEntry.setEndDateTime(null);    
                }
                else {
                        try {
                            Calendar cal = Calendar.getInstance();
                            cal.set(
                                    cal.get(Calendar.YEAR),
                                (int)(getFourByte(ret.getDevBuffer()[i+12], 1)*10+getFourByte(ret.getDevBuffer()[i+12], 0)-1),
                                //Integer.parseInt(sbCommunicateCore.GetHexString(ret.getDevBuffer()[i + 15]).trim()),
                                (int)(getFourByte(ret.getDevBuffer()[i+13], 1)*10+getFourByte(ret.getDevBuffer()[i+13], 0)),
                                    0,
                                    0,
                                    0);
                            _sbPeriodEntry.setStartDateTime(cal.getTime());
                        } catch (Exception ex) {
                                System.out.println(ex.toString());
                        }
                        try {
                            Calendar cal = Calendar.getInstance();
                            cal.set(
                                    cal.get(Calendar.YEAR),
                                //(int)(ConvertToHex((ret.getDevBuffer()[i + 14] &0xFF)<10?("0"+String.valueOf(ret.getDevBuffer()[i + 14] &0xFF)):(String.valueOf(ret.getDevBuffer()[i + 14] &0xFF)))-1),
                                (int)(getFourByte(ret.getDevBuffer()[i+14], 1)*10+getFourByte(ret.getDevBuffer()[i+14], 0)-1),
                                //Integer.parseInt(sbCommunicateCore.GetHexString(ret.getDevBuffer()[i + 15]).trim()),
                                (int)(getFourByte(ret.getDevBuffer()[i+15], 1)*10+getFourByte(ret.getDevBuffer()[i+15], 0)),
                                    0,
                                    0,
                                    0);
                            _sbPeriodEntry.setEndDateTime(cal.getTime());
                            System.out.println("month:"+sbCommunicateCore.GetHexString((byte)(ret.getDevBuffer()[i + 14] - 1)).trim());
                        } catch (Exception ex) {
                                System.out.println(ex.toString());
                        }                        
                }

                ret.PeriodEntryList.add(_sbPeriodEntry);
                i = i + 13;
            }

        }
        return ret;
    }

    @Override
    public sbPeriodListEntry getValue(sbSignal signal) throws Exception {
        return (sbPeriodListEntry) super.getValue(signal);
    }
}
