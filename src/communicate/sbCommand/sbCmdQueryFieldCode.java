/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package communicate.sbCommand;

import communicate.smpCommunicate.sbSignal;

/**
 *
 * @author Martin Meng <your.name at your.org>
 */
public class sbCmdQueryFieldCode extends sbCommandBase{
        
        public sbCmdQueryFieldCode() {
                super(sbCommandBase.sbOperationObject.QueryFieldCode);
        }


    @Override
    protected sbStandardAnswer BuildResult(byte[] receivePacket) throws Exception {
        return new sbStandardAnswer(sbCommandBase.sbOperationObject.QueryFieldCode, receivePacket);
    }

    @Override
    public sbStandardAnswer getValue(sbSignal signal) throws Exception {
        return (sbStandardAnswer) super.getValue(signal);
    } 
}
