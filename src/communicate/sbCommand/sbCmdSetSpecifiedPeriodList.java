/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package communicate.sbCommand;

import communicate.sbCommand.sbPeriodEntry;
import communicate.smpCommunicate.sbSignal;
import java.text.SimpleDateFormat;

/**
 *
 * @author Wanghb
 */
public class sbCmdSetSpecifiedPeriodList extends sbCommandBase {

    public sbCmdSetSpecifiedPeriodList() {
        super(sbOperationObject.SetSpecifiedPeriod);
    }

    @Override
    protected byte[] BuildCommandPackage() throws Exception {

        sbPeriodEntry _sbPeriodEntry = (sbPeriodEntry) this.downloadEntry;
        byte[] ret = new byte[15];
        SimpleDateFormat sdf = new SimpleDateFormat("yyMMddHHmmss");
        // Get date
        String StartDateTime = sdf.format(_sbPeriodEntry.getStartDateTime());
        String EndDateTime = sdf.format(_sbPeriodEntry.getEndDateTime());

        // Default 4 byte package, DeviceAddress [0x00] + Command + Value [0x00] + VerifyCode
        ret[0] = 0x00;
        ret[1] = (byte) this.getOperationObject().getIndex();
        ret[2] = (byte) _sbPeriodEntry.getPeriodCode();//时段指令

        int realPeriodCount = _sbPeriodEntry.getRealPeriodCount() + 100 * (_sbPeriodEntry.getIsEnable() == true ? 1 : 0);
        ret[3] = (byte) realPeriodCount;//时段总数
        ret[4] = (byte) _sbPeriodEntry.getSchemeNo();//方案编号
        ret[5] = (byte) _sbPeriodEntry.getPeriodNo();//时段编号

        int starttimehour=_sbPeriodEntry.getStartTimeHour(); 
        int starttimeminute=_sbPeriodEntry.getStartTimeMinute(); 
        int endtimehour=_sbPeriodEntry.getEndTimeHour(); 
        int endtimeminute=_sbPeriodEntry.getEndTimeHourMinute(); 
        ret[6] = ConvertToHex(starttimehour<10?("0"+String.valueOf(starttimehour)):(String.valueOf(starttimehour)));//开始时间-小时
        ret[7] = ConvertToHex(starttimeminute<10?("0"+String.valueOf(starttimeminute)):(String.valueOf(starttimeminute)));//开始时间-分 
        ret[8] = ConvertToHex(endtimehour<10?("0"+String.valueOf(endtimehour)):(String.valueOf(endtimehour)));//结束时间 -小时
        ret[9] = ConvertToHex(endtimeminute<10?("0"+String.valueOf(endtimeminute)):(String.valueOf(endtimeminute)));//结束时间-分

//        ret[6] = ConvertToHex(StartDateTime.substring(6, 8));//开始时间-小时
//        ret[7] = ConvertToHex(StartDateTime.substring(8, 10));//开始时间-分 
//        ret[8] = ConvertToHex(EndDateTime.substring(6, 8));//结束时间 -小时
//        ret[9] = ConvertToHex(EndDateTime.substring(8, 10));//结束时间-分

        ret[10] = ConvertToHex(StartDateTime.substring(2, 4));//开始日期-月
        ret[11] = ConvertToHex(StartDateTime.substring(4, 6));//开始日期 -日
        ret[12] = ConvertToHex(EndDateTime.substring(2, 4));//结束日期 -月
        ret[13] = ConvertToHex(EndDateTime.substring(4, 6)); //结束日期 -日

//            ret[6] = (byte) _sbPeriodEntry.StartTimeHour;//开始时间-小时
//            ret[7] = (byte) _sbPeriodEntry.StartTimeMinute;//开始时间-分
//            ret[8] = (byte) _sbPeriodEntry.EndTimeHour;//结束时间 -小时
//            ret[9] = (byte) _sbPeriodEntry.EndTimeHourMinute;//结束时间-分
//            ret[10] = (byte) _sbPeriodEntry.StartDateMonth;//开始日期-月
//            ret[11] = (byte) _sbPeriodEntry.StartDateDay;//开始日期 -日
//            ret[12] = (byte) _sbPeriodEntry.EndDateMonth;//结束日期 -月
//            ret[13] = ConvertToHex(_sbPeriodEntry.EndDateDay);  //结束日期 -日
        ret[14] = getVerifyCode(ret);

        return ret;
    }

    @Override
    protected sbStandardAnswer BuildResult(byte[] receivePacket) throws Exception {
        return new sbStandardAnswer(sbOperationObject.SetSpecifiedPeriod, receivePacket);
    }

    @Override
    public sbStandardAnswer setValue(sbSignal signal, sbCommandEntry Entry) throws Exception {
        return (sbStandardAnswer) super.setValue(signal, Entry);
    }
}
