/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package communicate.sbCommand;

/**
 *
 * @author Wanghb
 */
public class sbVehiclesCoilParametersEntry extends sbCommandEntry {

    public sbVehiclesCoilParametersEntry(sbCommandBase.sbOperationObject Command, byte[] deviceResultBuffer) {
        super(Command, deviceResultBuffer);
    }

    public sbVehiclesCoilParametersEntry() {
        this(sbCommandBase.sbOperationObject.SetVehicleParameters, null);
    }
    public DirectionEnable EastDirectionEnable = new DirectionEnable();
    public DirectionEnable WestDirectionEnable = new DirectionEnable();
    public DirectionEnable SouthDirectionEnable = new DirectionEnable();
    public DirectionEnable NorthDirectionEnable = new DirectionEnable();
    
    public DirectionEnable NewDirectionEnable()
    {
    	return new DirectionEnable();
    }  

    @Override
    public boolean getSucceed() {
        return (devBuffer != null);
    }

    // 方向使能
    public class DirectionEnable {

        private int _currStatus;
        private boolean BeforeTurnLeft;
        private boolean AfterTurnLeft;
        private boolean BeforeStraight;
        private boolean AfterStraight;

        protected boolean isBeforeTurnLeft() {
            return BeforeTurnLeft;
        }

        protected boolean isAfterTurnLeft() {
            return AfterTurnLeft;
        }

        protected boolean isBeforeStraight() {
            return BeforeStraight;
        }

        protected boolean isAfterStraight() {
            return AfterStraight;
        }

        public DirectionEnable(int currStatus) {
            _currStatus = currStatus;
        }

        public DirectionEnable() {
        }

        public boolean BeforeTurnLeft() {
            return BitValue(_currStatus, 1);
        }

        public void setBeforeTurnLeft(boolean BeforeTurnLeft) {
            this.BeforeTurnLeft = BeforeTurnLeft;
        }

        public boolean AfterTurnLeft() {
            return BitValue(_currStatus, 2);
        }

        public void setAfterTurnLeft(boolean AfterTurnLeft) {
            this.AfterTurnLeft = AfterTurnLeft;
        }

        public boolean BeforeStraight() {
            return BitValue(_currStatus, 3);
        }

        public void setBeforeStraight(boolean BeforeStraight) {
            this.BeforeStraight = BeforeStraight;
        }

        public boolean AfterStraight() {
            return BitValue(_currStatus, 4);
        }

        public void setAfterStraight(boolean AfterStraight) {
            this.AfterStraight = AfterStraight;
        }

        public int getCurrStatus() {
            return _currStatus;
        }

        public void setCurrStatus(int _currStatus) {
            this._currStatus = _currStatus;
        }
    }
}
