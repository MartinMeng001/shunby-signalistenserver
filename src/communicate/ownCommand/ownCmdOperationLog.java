/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package communicate.ownCommand;

import communicate.smpCommunicate.ownSignal;
import java.net.DatagramPacket;

/**
 *
 * @author Martin
 */
public class ownCmdOperationLog extends ownCommandBase{
    
    private int endIndex;
    private int startIndex;
   
    public ownCmdOperationLog(ownCommandType CommandType)
    {
        super(CommandType, ownOperationObject.OperationalRecords);
    }
    public ownOperatorLogEntry getValue(ownCommunicateCore core, ownSignal signal, int StartIndex, int EndIndex) throws Exception
   {
        this.startIndex=StartIndex;
        this.endIndex=EndIndex;
        return (ownOperatorLogEntry)super.getValue(core, signal);
    }

    /**
     *
     * @param core
     * @param signal
     * @return
     * @throws Exception
     */
    @Override
    public ownOperationLogDeleteAnswer deleteValue(ownCommunicateCore core, ownSignal signal) throws Exception
    {
        return (ownOperationLogDeleteAnswer)super.deleteValue(core, signal);
    }
    @Override
    public void response(ownCommunicateCore core, ownSignal signal) throws Exception
    {
        super.response(core, signal);
    }

    /**
     *
     * @return
     * @throws Exception
     */
    @Override
    protected byte[] BuildCommandPackage() throws Exception
    {
        if (this.cmdType == ownCommandBase.ownCommandType.InquireRequest)
        {
            System.out.println("BuildCommandPackage for log");
            byte[] idx = ownCommandBase.intToByteArray(this.startIndex, 2);
            byte[] cnt = ownCommandBase.intToByteArray(this.endIndex, 2);
            return new byte[] { 
                (byte)getCommandType().getIndex(), 
                (byte)getOperationObject().getIndex(), 
                (byte)0,(byte)0,(byte)0,(byte)0,    // starttime
                (byte)0,(byte)0,(byte)0,(byte)0,    // endtime
                idx[0], 
                idx[1], 
                cnt[0], 
                cnt[1] 
            };
        } 
        if (this.cmdType == ownCommandBase.ownCommandType.DeleteOperation)
        {
            return new byte[] { 
                (byte)getCommandType().getIndex(), 
                (byte)getOperationObject().getIndex(), 
            };
        } 
        return super.BuildCommandPackage();
    }

    /**
     *
     * @param receivePacket
     * @return
     * @throws Exception
     */
    @Override
    protected ownCommandEntry BuildResult(DatagramPacket receivePacket) throws Exception
    {
        if (this.cmdType == ownCommandBase.ownCommandType.InquireRequest)
        {
            byte[] tmp = GetResultData(receivePacket);
            ownOperatorLogEntry ret = new ownOperatorLogEntry(tmp);
 
            if (ret.objType == ownCommandBase.ownCommandType.InquireSucceedAnswer)
            {
                int i = 4;
                while (i < tmp.length)
                {
                    ownOperatorLogEntry.ownOperationLogItem m = ret.NewOperatorMessage();
                    m.MessageNo = ownCommandBase.byteArrayToInt(new byte[] { 
                        (byte)(tmp[i] & 0xFF), 
                        (byte)(tmp[(i + 1)] & 0xFF) });
                    m.MessageTime=ownCommandBase.byteArrayToInt(new byte[]{
                        (byte)(tmp[i+2]&0xFF), (byte)(tmp[i+3]&0xFF), (byte)(tmp[i+4]&0xFF), (byte)(tmp[i+5]&0xFF)
                    });
                    m.MessageType=(tmp[i+6]&0xFF);    
                    m.MessageCode1 = (tmp[(i + 7)] & 0xFF);
                    m.MessageCode2 = (tmp[(i + 8)] & 0xFF);
 
                    ret.OperatorMessages.add(m);
                    i += 9;
                }
                return ret;
            }
            return ret;
        }
 
        if (this.cmdType == ownCommandBase.ownCommandType.DeleteOperation) {
            return new ownOperationLogDeleteAnswer(GetResultData(receivePacket));
        }
        return super.BuildResult(receivePacket);
    }
}
