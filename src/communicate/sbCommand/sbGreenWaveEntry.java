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
public class sbGreenWaveEntry extends sbCommandEntry {

    public sbGreenWaveEntry(sbCommandBase.sbOperationObject Command, byte[] deviceResultBuffer) {
        super(Command, deviceResultBuffer);
    }

    public sbGreenWaveEntry() {
        this(sbCommandBase.sbOperationObject.SetGreenWave, null);
    }
    private int Speed;
    private int StartDistance;
    private int EndDistance;

    public int getSpeed() {
        return Speed;
    }

    public void setSpeed(int Speed) {
        this.Speed = Speed;
    }

    public int getStartDistance() {
        return StartDistance;
    }

    public void setStartDistance(int StartDistance) {
        this.StartDistance = StartDistance;
    }

    public int getEndDistance() {
        return EndDistance;
    }

    public void setEndDistance(int EndDistance) {
        this.EndDistance = EndDistance;
    }
    public Vector<sbRunningConfigurationEntry> RunningConfigurationList = new Vector<sbRunningConfigurationEntry>();

    public sbRunningConfigurationEntry NewRunningConfigurationEntry() {
        return new sbRunningConfigurationEntry();
    }

    public class sbRunningConfigurationEntry {

        private int TravelDirection;
        private int DirectionA;
        private int DirectionB;
        private Date StartTime;
        private int StartHour, StartMinute;
        private int EndHour, EndMinute;
        private Date EndTime;
        private int PhaseDiff;
        private int SchemeNo;

        public int getTravelDirection() {
            return TravelDirection;
        }

        public void setTravelDirection(int TravelDirection) {
            this.TravelDirection = TravelDirection;
        }
        public void setTravelDirection(byte dirA, byte dirB) {
            this.DirectionA = (int)(dirA&0xFF);
            this.DirectionB = (int)(dirB&0xFF);
            this.TravelDirection=this.DirectionB*0x10+this.DirectionA;
        }
        public int getDirectionA(){return this.DirectionA;}
        public int getDirectionB(){return this.DirectionB;}
        public Date getStartTime() {
            return StartTime;
        }

        public void setStartTime(Date StartTime) {
            this.StartTime = StartTime;
        }

        public Date getEndTime() {
            return EndTime;
        }
        public void setStartTime(int hour, int minute)
        {
                if(hour<0 || hour>23){
                        this.StartHour=0;
                        this.StartMinute=0;
                        return;
                }
                if(minute<0 || minute>59){
                        this.StartHour=0;
                        this.StartMinute=0;
                        return;
                }
        	this.StartHour=hour;
        	this.StartMinute=minute;
        }
        public void setEndTime(int hour, int minute)
        {
                if(hour<0 || hour>23){
                        this.EndHour=0;
                        this.EndMinute=0;
                        return;
                }
                if(minute<0 || minute>59){
                        this.EndHour=0;
                        this.EndMinute=0;
                        return;
                }                
        	this.EndHour=hour;
        	this.EndMinute=minute;
        }
        public void setPhaseDiff2(int hour, int minute){
                if(minute>99||hour>99){
                        this.EndHour=0;
                        this.EndMinute=0;
                }
                this.EndHour=hour;
                this.EndMinute=minute;
        }
        public void setPhaseDiff(int dataH, int dataM, int dataL){
                if(dataH<0 || dataH>=10){this.PhaseDiff=0;return;}
                if(dataM<0|| dataM>=10){this.PhaseDiff=0;return;}
                if(dataL<0||dataL>=10){this.PhaseDiff=0;return;}
                this.PhaseDiff=dataH*100+dataM*10+dataL;
        }
        public int getPhaseDiff(){return this.PhaseDiff;}
        public int getStartHour(){return this.StartHour;}
        public int getStartMinute(){return this.StartMinute;}
        public int getEndHour(){return this.EndHour;}
        public int getEndMinute(){return this.EndMinute;}
        public void setEndTime(Date EndTime) {
            this.EndTime = EndTime;
        }

        public int getSchemeNo() {
            return SchemeNo;
        }

        public void setSchemeNo(int SchemeNo) {
            this.SchemeNo = SchemeNo;
        }
    }

    @Override
    public boolean getSucceed() {
        if (objOperationObject == sbCommandBase.sbOperationObject.SetGreenWave) {
            return ((devBuffer != null) && ((devBuffer[4] & 0xFF) == 0xC2) && ((devBuffer[3] & 0xFF) == objOperationObject.getIndex()));
        } else {
            return (devBuffer != null);
        }
    }
}
