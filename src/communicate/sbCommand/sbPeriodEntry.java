/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package communicate.sbCommand;

import java.util.Date;

/**
 *
 * @author Wanghb
 */
public class sbPeriodEntry extends sbCommandEntry {

    public sbPeriodEntry(sbCommandBase.sbOperationObject Command, byte[] deviceResultBuffer) {
        super(Command, deviceResultBuffer);
    }

    public sbPeriodEntry() {
        this(sbCommandBase.sbOperationObject.SetSpecifiedPeriod, null);
    }
    private int PeriodCode;  //时段代码
    private int RealPeriodCount;//时段总数
    private Date StartDateTime;//开始日期
    private Date EndDateTime;//结束日期
    private boolean IsEnable;//是否启动
    // private int PeriodCount;
    private int SchemeNo;//方案号
    private int PeriodNo;//时段编号
    private int StartTimeHour;//开始时间-小时
    private int StartTimeMinute;//开始时间-分钟
    private int EndTimeHour;//结束时间-小时
    private int EndTimeHourMinute;//结束时间-分钟
    private int mode;
    private int phasediff;
//    private int StartDateMonth;
//    private int StartDateDay;
//    private int EndDateMonth;
//    private int EndDateDay;

    public int getRealPeriodCount() {
        return RealPeriodCount;
    }

    public int getMode() {
		return mode;
	}

	public void setMode(int mode) {
		this.mode = mode;
	}

	public int getPhasediff() {
		return phasediff;
	}

	public void setPhasediff(int phasediff) {
		this.phasediff = phasediff;
	}

	public void setRealPeriodCount(int RealPeriodCount) {
        this.RealPeriodCount = RealPeriodCount;
    }

    public boolean getIsEnable() {
        return IsEnable;
    }
 
    public int getPeriodCode() {
        return PeriodCode;
    }

//    public int getPeriodCount() {
//        return PeriodCount;
//    }
    public int getSchemeNo() {
        return SchemeNo;
    }

    public int getPeriodNo() {
        return PeriodNo;
    }

    public Date getStartDateTime() {
        return StartDateTime;
    }

    public Date getEndDateTime() {
        return EndDateTime;
    }

    public int getStartTimeHour() {
        return StartTimeHour;
    }

    public int getStartTimeMinute() {
        return StartTimeMinute;
    }

    public int getEndTimeHour() {
        return EndTimeHour;
    }

    public int getEndTimeHourMinute() {
        return EndTimeHourMinute;
    }
//
//    public int getStartDateMonth() {
//        return StartDateMonth;
//    }
//
//    public int getStartDateDay() {
//        return StartDateDay;
//    }
//
//    public int getEndDateMonth() {
//        return EndDateMonth;
//    }
//
//    public int getEndDateDay() {
//        return EndDateDay;
//    }
    public void setPeriodCode(int PeriodCode) {
        this.PeriodCode = PeriodCode;
    }
//
//    public void setPeriodCount(int PeriodCount) {
//        this.PeriodCount = PeriodCount;
//    }

    public void setIsEnable(boolean IsEnable) {
        this.IsEnable = IsEnable;
    }
    
    public void setSchemeNo(int SchemeNo) {
        this.SchemeNo = SchemeNo;
    }

    public void setPeriodNo(int PeriodNo) {
        this.PeriodNo = PeriodNo;
    }

    public void setStartDateTime(Date StartDateTime) {
        this.StartDateTime = StartDateTime;
    }

    public void setEndDateTime(Date EndDateTime) {
        this.EndDateTime = EndDateTime;
    }
    
    public void setStartTimeHour(int StartTimeHour) {
        this.StartTimeHour = StartTimeHour;
    }

    public void setStartTimeMinute(int StartTimeMinute) {
        this.StartTimeMinute = StartTimeMinute;
    }

    public void setEndTimeHour(int EndTimeHour) {
        this.EndTimeHour = EndTimeHour;
    }

    public void setEndTimeHourMinute(int EndTimeHourMinute) {
        this.EndTimeHourMinute = EndTimeHourMinute;
    }
//
//    public void setStartDateMonth(int StartDateMonth) {
//        this.StartDateMonth = StartDateMonth;
//    }
//
//    public void setStartDateDay(int StartDateDay) {
//        this.StartDateDay = StartDateDay;
//    }
//
//    public void setEndDateMonth(int EndDateMonth) {
//        this.EndDateMonth = EndDateMonth;
//    }
//
//    public void setEndDateDay(int EndDateDay) {
//        this.EndDateDay = EndDateDay;
//    }
}
