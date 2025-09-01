/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package communicate.sbCommand;

/**
 *
 * @author Wanghb
 */
public class sbFaultAutoUploadEntry extends sbCommandEntry {

    public sbFaultAutoUploadEntry(sbCommandBase.sbOperationObject Command, byte[] deviceResultBuffer) {
        super(Command, deviceResultBuffer);
    }

    public sbFaultAutoUploadEntry() {
        this(sbCommandBase.sbOperationObject.FailureAutomaticallyUploaded, null);
    }
    private int MaxFaultNo;
    private FaultType _FaultType;

    public int getMaxFaultNo() {
        return MaxFaultNo;
    }

    public void setMaxFaultNo(int MaxFaultNo) {
        this.MaxFaultNo = MaxFaultNo;
    }

    public FaultType getFaultType() {
        return _FaultType;
    }

    public void setFaultType(FaultType FaultType) {
        this._FaultType = FaultType;
    }

    @Override
    public boolean getSucceed() {
        return (devBuffer != null);
    }
    private String getDirectionA4GreenCrash(byte info) {
    	String ret="";
    	switch(info&0xC0) {
    	case 0x00: ret="东"; break;
    	case 0x40: ret="南"; break;
    	case 0x80: ret="东西"; break;
    	}
    	return ret;
    }
    private String getDirectionB4GreenCrash(byte info) {
    	String ret="";
    	switch(info&0xC0) {
    	case 0x00: ret="西"; break;
    	case 0x40: ret="北"; break;
    	case 0x80: ret="南北"; break;
    	}
    	return ret;
    }
    private String getChannel4GreenCrash(byte info) {
    	String ret="";
    	switch(info&0x07) {
    	case 0x00: ret="已修复"; break;
    	case 0x01: ret="左转"; break;
    	case 0x02: ret="直行"; break;
    	case 0x03: ret="右转"; break;
    	case 0x04: ret="非机动"; break;
    	case 0x05: ret="备用"; break;
    	case 0x06: ret="人行1"; break;
    	case 0x07: ret="人行2"; break;
    	}
    	return ret;
    }
    private String getDirection4Output(byte info) {
    	String ret="";
    	switch((byte)(info/7/3)) {
    	case 0x00: ret="东"; break;
    	case 0x01: ret="西"; break;
    	case 0x02: ret="南"; break;
    	case 0x03: ret="北"; break;
    	}
    	return ret;
    }
    private String getChannel4Output(byte info) {
    	String ret="";
    	switch((byte)(info%7)) {
    	case 0x00: ret="左转"; break;
    	case 0x01: ret="直行"; break;
    	case 0x02: ret="右转"; break;
    	case 0x03: ret="非机动"; break;
    	case 0x04: ret="备用"; break;
    	case 0x05: ret="人行1"; break;
    	case 0x06: ret="人行2"; break;
    	}
    	return ret;
    }
    private String getColor4Output(byte info) {
    	String ret="";
    	switch((byte)(info%3)) {
    	case 0x00: ret="红"; break;
    	case 0x01: ret="黄"; break;
    	case 0x02: ret="绿"; break;
    	}
    	return ret;
    }
    private String getTrouble4Output(byte info) {
    	String ret="";
    	switch((byte)info) {
    	case 0x01: ret="断路"; break;
    	case 0x02: ret="红绿同亮"; break;
    	case 0x03: ret="输出绿冲突为外部绿冲突"; break;
    	}
    	return ret;
    }
    private String getDirection4Person(byte info) {
    	String ret="";
    	switch(info) {
    	case 0x01: ret="东"; break;
    	case 0x02: ret="西"; break;
    	case 0x03: ret="南"; break;
    	case 0x04: ret="北"; break;
    	}
    	return ret;
    }
    
    public String GetFaultInfo(byte dataA, byte dataB, int type) {
    	String ret="";
    	switch(type) {
    	case 1:
    		ret="绿冲突:";
    		ret+=getDirectionA4GreenCrash(dataA);
    		ret+=getChannel4GreenCrash(dataA);
    		ret+="<-->";
    		ret+=getDirectionB4GreenCrash(dataB);
    		ret+=getChannel4GreenCrash(dataB);
    		break;
    	case 2:
    		ret="灯组故障:";
    		ret+=getDirection4Output(dataA);
    		ret+=getChannel4Output(dataA);
    		ret+=getColor4Output(dataA);
    		ret+=":";
    		ret+=getTrouble4Output(dataB);
    		break;
    	case 3:
    		ret="行人断线故障:";
    		ret+=getDirection4Person(dataA);
    		break;
    	//case 4:
    	//	ret
    	}
    	return ret;
    }
    
    public enum FaultType {

        CoilDisconnected(1, "线圈断线"),
        LightNotWorking(2, "灯坏"),
        InternalGreenConflict(3, "内部绿冲突"),
        ExternalGreenConflict(4, "外部绿冲突"),
        PedestrianRequestDisconnection(5, "行人请求断线");
        // Private
        private int idx;
        private String name;

        private FaultType(int Index, String Name) {
            this.idx = Index;
            this.name = Name;
        }

        public void setIndex(int Index) {
            this.idx = Index;
        }

        public int getIndex() {
            return this.idx;
        }

        public void setName(String Name) {
            this.name = Name;
        }

        public String getName() {
            return this.name;
        }

        public static FaultType IndexOf(int Index) {
            switch (Index) {
                case 1:
                    return CoilDisconnected;
                case 2:
                    return LightNotWorking;
                case 3:
                    return InternalGreenConflict;
                case 4:
                    return ExternalGreenConflict;
                case 5:
                    return PedestrianRequestDisconnection;
                default:
                    return CoilDisconnected;
            }
        }
    }
}
