/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package communicate.sbCommand;

/**
 *
 * @author Wanghb
 */
public class sbForceChangeSignalStateAnswer extends sbStandardAnswer {

    public sbForceChangeSignalStateAnswer(byte[] deviceResultBuffer) {
        super(sbCommandBase.sbOperationObject.ForceChangeSignalState, deviceResultBuffer);
    }

    //已经设置过
    public boolean IsSeted() {
        return ((devBuffer != null) && ((devBuffer[4] & 0xFF) == 0x02) && ((devBuffer[3] & 0xFF) == objOperationObject.getIndex()));
    }

    @Override
    public boolean getSucceed() {
        //第4个字节 返回 0x00 设置成功，返回0x02表示 已经是同样的模式 又设置了一遍，并且 返回 强制全黄 状态
    	if((devBuffer != null)  && ((devBuffer[3] & 0xFF) == objOperationObject.getIndex()))
    	{
    		if((devBuffer[4] & 0xFF) == 0x00) return true;
    		if((devBuffer[4] & 0xFF) == 0xC2) return true;
    		if((devBuffer[4] & 0xFF) == 0x02) return true;
    	}
    	return false;
        //return ((devBuffer != null) && ((devBuffer[4] & 0xFF) == 0x00) && ((devBuffer[3] & 0xFF) == objOperationObject.getIndex()));
    }
}
