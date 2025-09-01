/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package communicate.sbCommand;

import communicate.smpCommunicate.sbSignal;
import java.text.SimpleDateFormat;

/**
 *
 * @author Wanghb
 */
public class sbCmdSetTimePeriod extends sbCommandBase {

    public sbCmdSetTimePeriod() {
        super(sbOperationObject.SetTimePeriod);
    }

    @Override
    protected byte[] BuildCommandPackage() throws Exception {

        sbTimePeriodEntry _Entry = (sbTimePeriodEntry) this.downloadEntry;
        SimpleDateFormat sdf = new SimpleDateFormat("yyMMddHHmmss");
        // Default 4 byte package, DeviceAddress [0x00] + Command + Value [0x00] + VerifyCode

        int DateCount = _Entry.getDateCount();
        int GetTimePeriodCount = _Entry.getDateCount();
        int SumCount = 3 + DateCount * 4 + 1 + GetTimePeriodCount * 6 + 1;
        byte[] ret = new byte[SumCount];
        ret[0] = 0x00;
        ret[1] = (byte) this.getOperationObject().getIndex();
        ret[2] = MergerDecimalToByte(_Entry.getMark(), _Entry.getDateCount());
        String tmp = "";
        int startbyte = 3;
        for (int i = 0; i < DateCount; i++) {
            tmp = sdf.format(_Entry.StartEndDateList.get(i).getStartDate());
            ret[startbyte] = ConvertToHex(tmp.substring(2, 4));
            ret[startbyte + 1] = ConvertToHex(tmp.substring(4, 6));

            tmp = sdf.format(_Entry.StartEndDateList.get(i).getEndDate());
            ret[startbyte + 2] = ConvertToHex(tmp.substring(2, 4));
            ret[startbyte + 3] = ConvertToHex(tmp.substring(4, 6));
            startbyte = startbyte + 4;
        }
        ret[startbyte] = (byte) _Entry.getTimePeriodCount();
        startbyte = startbyte + 1;
        for (int i = 0; i < GetTimePeriodCount; i++) {
            ret[startbyte] = (byte) _Entry.TimePeriodList.get(i).getSchemeNo();
            ret[startbyte + 1] = (byte) _Entry.TimePeriodList.get(i).getTimePeriodNo();
            String StartHour = String.valueOf(_Entry.TimePeriodList.get(i).getStartHour());
            if (StartHour.length() == 1) {
                StartHour = "0" + StartHour;
            }
            ret[startbyte + 2] = ConvertToHex(StartHour);
            String StartMinute = String.valueOf(_Entry.TimePeriodList.get(i).getStartMinute());
            if (StartMinute.length() == 1) {
                StartMinute = "0" + StartMinute;
            }
            ret[startbyte + 3] = ConvertToHex(StartMinute);
            String EndHour = String.valueOf(_Entry.TimePeriodList.get(i).getEndHour());
            if (EndHour.length() == 1) {
                EndHour = "0" + EndHour;
            }
            ret[startbyte + 4] = ConvertToHex(EndHour);
            String EndMinute = String.valueOf(_Entry.TimePeriodList.get(i).getEndMinute());
            if (EndMinute.length() == 1) {
                EndMinute = "0" + EndMinute;
            }
            ret[startbyte + 5] = ConvertToHex(EndMinute);
            startbyte = startbyte + 6;
        }

        ret[startbyte] = getVerifyCode(ret);

        return ret;
    }

    @Override
    protected sbCommandEntry BuildResult(byte[] receivePacket) throws Exception {
        return new sbSetTimePeriodAnswer(receivePacket);
    }

    @Override
    public sbSetTimePeriodAnswer setValue(sbSignal signal, sbCommandEntry Entry) throws Exception {
        return (sbSetTimePeriodAnswer) super.setValue(signal, Entry);
    }
}
