package communicate.sbCommand;

import communicate.sbCommand.sbCommandBase.sbOperationObject;
import communicate.smpCommunicate.smpDataPacket;

public class sbCommandEntry extends smpDataPacket {

    protected byte[] devBuffer;
    protected String reserveErrorMessage;
    //protected sbCommandType objType;
    protected sbOperationObject objOperationObject;

    protected boolean BitValue(int Values, int BitIndex) {
        long target = Math.round(Math.pow(2, BitIndex - 1));
        return ((Values & target) == target);
    }

    public byte[] getDevBuffer() {
        return devBuffer;
    }

    public boolean getSucceed() {
    	if((devBuffer != null) && ((devBuffer[3] & 0xFF) == objOperationObject.getIndex()))
    	{
    		if((devBuffer[4] & 0xFF) == 0xC2) return true;
    		if((devBuffer[4] & 0xFF) == 0x01) return true;
    		if((devBuffer[4] & 0xFF) == 0x02) return true;
    	}
        return false;
    }
    public int getResult(){
            if((devBuffer == null)) return 0;
            //System.out.println("result length="+devBuffer.length);
            return (int)(devBuffer[4]&0xFF);
    }
    public String getErrorMessage() {
        return "";
    }

    public sbCommandEntry(sbOperationObject OperationObject, byte[] deviceResultBuffer) { //sbCommandType ObjectType, 
        //objType = ObjectType;
        objOperationObject = OperationObject;
        devBuffer = deviceResultBuffer;
    }
}
