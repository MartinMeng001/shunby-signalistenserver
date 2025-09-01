/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package communicate.sbCommand;

import communicate.sbCommand.sbPeriodEntry;
import communicate.smpCommunicate.sbSignal;
import java.util.Calendar;

/**
 *
 * @author Wanghb
 */
public class sbCmdGetCurrentPeriodList extends sbCommandBase {

    public sbCmdGetCurrentPeriodList() {
        super(sbOperationObject.GetCurrentPeriod);
    }

    @Override
    protected sbCommandEntry BuildResult(byte[] receivePacket) throws Exception {
        sbPeriodListEntry ret = new sbPeriodListEntry(sbOperationObject.GetCurrentPeriod, receivePacket);

        if (ret.getSucceed()) {
            for (int i = 0; i < ret.devBuffer.length - 5; i++) {

                sbPeriodEntry _sbCurrentPeriodEntry = new sbPeriodEntry(sbOperationObject.GetCurrentPeriod, receivePacket);

                _sbCurrentPeriodEntry.setPeriodCode(ret.getDevBuffer()[i + 4] & 0xFF);
                int PeriodCount = ret.getDevBuffer()[i + 5] & 0xFF;
                _sbCurrentPeriodEntry.setRealPeriodCount(PeriodCount % 100);
                _sbCurrentPeriodEntry.setIsEnable(((PeriodCount / 100) == 1));
                _sbCurrentPeriodEntry.setSchemeNo(ret.getDevBuffer()[i + 6] & 0xFF);
                _sbCurrentPeriodEntry.setPeriodNo(ret.getDevBuffer()[i + 7] & 0xFF);        
                _sbCurrentPeriodEntry.setStartTimeHour((int)(getFourByte(ret.getDevBuffer()[i + 8], 1)*10+getFourByte(ret.getDevBuffer()[i + 8], 0)));
                _sbCurrentPeriodEntry.setStartTimeMinute((int)(getFourByte(ret.getDevBuffer()[i + 9], 1)*10+getFourByte(ret.getDevBuffer()[i + 9], 0)));
                _sbCurrentPeriodEntry.setEndTimeHour((int)(getFourByte(ret.getDevBuffer()[i + 10], 1)*10+getFourByte(ret.getDevBuffer()[i + 10], 0)));
                _sbCurrentPeriodEntry.setEndTimeHourMinute((int)(getFourByte(ret.getDevBuffer()[i + 11], 1)*10+getFourByte(ret.getDevBuffer()[i + 11], 0)));
//                _sbCurrentPeriodEntry.StartDateMonth = Integer.parseInt(sbCommunicateCore.GetHexString((byte) (ret.getDevBuffer()[i + 12] - 1)).trim());
//                _sbCurrentPeriodEntry.StartDateDay = Integer.parseInt(sbCommunicateCore.GetHexString((byte) (ret.getDevBuffer()[i + 13])).trim());
//                _sbCurrentPeriodEntry.EndDateMonth = Integer.parseInt(sbCommunicateCore.GetHexString((byte) (ret.getDevBuffer()[i + 14] - 1)).trim());
//                _sbCurrentPeriodEntry.EndDateDay = Integer.parseInt(sbCommunicateCore.GetHexString((byte) (ret.getDevBuffer()[i + 15])).trim());
                if(ret.getDevBuffer()[i+12]==0){
                        _sbCurrentPeriodEntry.setStartDateTime(null);
                        _sbCurrentPeriodEntry.setEndDateTime(null);    
                }
                else {
                        Calendar cal = Calendar.getInstance();
                        cal.set(
                                cal.get(Calendar.YEAR),
                                //Integer.parseInt(sbCommunicateCore.GetHexString((byte) (ret.getDevBuffer()[i + 12] - 1)).trim()),
                                (int)(getFourByte(ret.getDevBuffer()[i+12], 1)*10+getFourByte(ret.getDevBuffer()[i+12], 0)-1),
                                //Integer.parseInt(sbCommunicateCore.GetHexString(ret.getDevBuffer()[i + 15]).trim()),
                                (int)(getFourByte(ret.getDevBuffer()[i+13], 1)*10+getFourByte(ret.getDevBuffer()[i+13], 0)),
                                0,
                                0,
                                //                        Integer.parseInt(sbCommunicateCore.GetHexString(ret.getDevBuffer()[i + 8]).trim()),
                                //                        Integer.parseInt(sbCommunicateCore.GetHexString(ret.getDevBuffer()[i + 9]).trim()),
                                0);
                        _sbCurrentPeriodEntry.setStartDateTime(cal.getTime());
                        cal = Calendar.getInstance();
                        cal.set(
                                cal.get(Calendar.YEAR),
                                //Integer.parseInt(sbCommunicateCore.GetHexString((byte) (ret.getDevBuffer()[i + 14] - 1)).trim()),
                                (int)(getFourByte(ret.getDevBuffer()[i+14], 1)*10+getFourByte(ret.getDevBuffer()[i+14], 0)-1),
                                //Integer.parseInt(sbCommunicateCore.GetHexString(ret.getDevBuffer()[i + 15]).trim()),
                                (int)(getFourByte(ret.getDevBuffer()[i+15], 1)*10+getFourByte(ret.getDevBuffer()[i+15], 0)),
                                0,
                                0,
                                //                        Integer.parseInt(sbCommunicateCore.GetHexString(ret.getDevBuffer()[i + 10]).trim()),
                                //                        Integer.parseInt(sbCommunicateCore.GetHexString(ret.getDevBuffer()[i + 11]).trim()),
                                0);
                        _sbCurrentPeriodEntry.setEndDateTime(cal.getTime());                        
                }


                ret.PeriodEntryList.add(_sbCurrentPeriodEntry);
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
