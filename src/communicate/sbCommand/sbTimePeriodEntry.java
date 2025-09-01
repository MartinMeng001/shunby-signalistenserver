/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package communicate.sbCommand;

import java.util.Date;
import java.util.Vector;

/**
 *
 * @author Wanghb
 */
public class sbTimePeriodEntry extends sbCommandEntry {

    public sbTimePeriodEntry(sbCommandBase.sbOperationObject Command, byte[] deviceResultBuffer) {
        super(Command, deviceResultBuffer);
    }

    public sbTimePeriodEntry() {
        this(sbCommandBase.sbOperationObject.SetTimePeriod, null);
    }
    private int Mark;
    private int DateCount;
    private int TimePeriodCount;

    public int getMark() {
        return Mark;
    }

    public void setMark(int Mark) {
        this.Mark = Mark;
    }

    public int getDateCount() {
        return DateCount;
    }

    public void setDateCount(int DateCount) {
        this.DateCount = DateCount;
    }

    public int getTimePeriodCount() {
        return TimePeriodCount;
    }

    public void setTimePeriodCount(int TimePeriodCount) {
        this.TimePeriodCount = TimePeriodCount;
    }
    public Vector<sbStartEndDate> StartEndDateList = new Vector<sbStartEndDate>();
    public Vector<sbTimePeriod> TimePeriodList = new Vector<sbTimePeriod>();

    public sbStartEndDate NewStartEndDate() {
        return new sbStartEndDate();
    }

    public sbTimePeriod NewTimePeriod() {
        return new sbTimePeriod();

    }

    public class sbStartEndDate {

        private Date StartDate;
        private Date EndDate;

        public Date getStartDate() {
            return StartDate;
        }

        public void setStartDate(Date StartDate) {
            this.StartDate = StartDate;
        }

        public Date getEndDate() {
            return EndDate;
        }

        public void setEndDate(Date EndDate) {
            this.EndDate = EndDate;
        }
    }

    public class sbTimePeriod {

        private int SchemeNo;
        private int TimePeriodNo;
        private int StartHour;
        private int StartMinute;
        private int EndHour;
        private int EndMinute;

        public int getSchemeNo() {
            return SchemeNo;
        }

        public void setSchemeNo(int SchemeNo) {
            this.SchemeNo = SchemeNo;
        }

        public int getTimePeriodNo() {
            return TimePeriodNo;
        }

        public void setTimePeriodNo(int TimePeriodNo) {
            this.TimePeriodNo = TimePeriodNo;
        }

        public int getStartHour() {
            return StartHour;
        }

        public void setStartHour(int StartHour) {
            this.StartHour = StartHour;
        }

        public int getStartMinute() {
            return StartMinute;
        }

        public void setStartMinute(int StartMinute) {
            this.StartMinute = StartMinute;
        }

        public int getEndHour() {
            return EndHour;
        }

        public void setEndHour(int EndHour) {
            this.EndHour = EndHour;
        }

        public int getEndMinute() {
            return EndMinute;
        }

        public void setEndMinute(int EndMinute) {
            this.EndMinute = EndMinute;
        }
    }
}
