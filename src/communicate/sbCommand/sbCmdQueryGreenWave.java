/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package communicate.sbCommand;

import communicate.sbCommand.sbGreenWaveEntry.sbRunningConfigurationEntry;
import communicate.smpCommunicate.sbSignal;
import java.util.Calendar;

/**
 *
 * @author Wanghb
 */
public class sbCmdQueryGreenWave extends sbCommandBase {

    public sbCmdQueryGreenWave() {
        super(sbOperationObject.QueryGreenWave);
    }

    @Override
    protected sbCommandEntry BuildResult(byte[] receivePacket) throws Exception {
    	try
    	{
	        sbGreenWaveEntry ret = new sbGreenWaveEntry(sbCommandBase.sbOperationObject.QueryGreenWave, receivePacket);
	        if (ret.getSucceed()) {
	        	int count = 0;
	        	// 新的协议
	        	if(ret.getDevBuffer().length  > 85) {
	        		count = (ret.getDevBuffer().length - 3 - 4) / 9;
	        	}else {
	        		count = (ret.getDevBuffer().length - 3 - 11) / 9;
	        	}
	            //int 
	            //int 
	            int startbyte = 4;
	            for (int i = 0; i < count; i++) {
	                sbRunningConfigurationEntry _Entry = ret.NewRunningConfigurationEntry();
	                //_Entry.setTravelDirection(byteArrayToInt(new byte[]{(byte) (ret.getDevBuffer()[startbyte] & 0xFF), (byte) (ret.getDevBuffer()[startbyte + 1] & 0xFF)}));
	                _Entry.setTravelDirection(ret.getDevBuffer()[startbyte], ret.getDevBuffer()[startbyte+1]);
	                Calendar cal = Calendar.getInstance();
	                cal.set(
	                        cal.get(Calendar.YEAR),
	                        cal.get(Calendar.MONTH) + 1,
	                        cal.get(Calendar.DATE),
	                        (int)(getFourByte(ret.getDevBuffer()[startbyte + 2], 1)*10+getFourByte(ret.getDevBuffer()[startbyte + 2], 0)),
	                        (int)(getFourByte(ret.getDevBuffer()[startbyte + 3], 1)*10+getFourByte(ret.getDevBuffer()[startbyte + 3], 0)),
	                        (int)(getFourByte(ret.getDevBuffer()[startbyte + 4], 1)*10+getFourByte(ret.getDevBuffer()[startbyte + 4], 0)));
	                _Entry.setStartTime((int)(getFourByte(ret.getDevBuffer()[startbyte + 2], 1)*10+getFourByte(ret.getDevBuffer()[startbyte + 2], 0)), 
                                (int)(getFourByte(ret.getDevBuffer()[startbyte + 3], 1)*10+getFourByte(ret.getDevBuffer()[startbyte + 3], 0)));
	                _Entry.setStartTime(cal.getTime());
	
	                cal = Calendar.getInstance();
                        int phase100=0, phase10=0, phase=0;
                        phase100=getFourByte(ret.getDevBuffer()[startbyte + 5], 0);
                        phase10=getFourByte(ret.getDevBuffer()[startbyte + 6], 1);
                        phase=getFourByte(ret.getDevBuffer()[startbyte + 6], 0);
                        _Entry.setPhaseDiff(phase100, phase10, phase);
	                cal.set(
	                        cal.get(Calendar.YEAR),
	                        cal.get(Calendar.MONTH) + 1,
	                        cal.get(Calendar.DATE),
	                        (int)(getFourByte(ret.getDevBuffer()[startbyte + 5], 1)*10+getFourByte(ret.getDevBuffer()[startbyte + 5], 0)),//(ret.getDevBuffer()[startbyte + 5] & 0xFF),
	                        (int)(getFourByte(ret.getDevBuffer()[startbyte + 6], 1)*10+getFourByte(ret.getDevBuffer()[startbyte + 6], 0)),//(ret.getDevBuffer()[startbyte + 6] & 0xFF),
	                        (int)(getFourByte(ret.getDevBuffer()[startbyte + 7], 1)*10+getFourByte(ret.getDevBuffer()[startbyte + 7], 0)));//(ret.getDevBuffer()[startbyte + 7] & 0xFF));
	                _Entry.setEndTime((int)(getFourByte(ret.getDevBuffer()[startbyte + 5], 1)*10+getFourByte(ret.getDevBuffer()[startbyte + 5], 0)), 
                                (int)(getFourByte(ret.getDevBuffer()[startbyte + 6], 1)*10+getFourByte(ret.getDevBuffer()[startbyte + 6], 0)));
	                _Entry.setEndTime(cal.getTime());
	                _Entry.setSchemeNo(ret.getDevBuffer()[startbyte + 8] & 0xFF);
	
	                ret.RunningConfigurationList.add(_Entry);
	
	                startbyte = startbyte + 9;
	            }
	            if(count<9) {
		            ret.setSpeed(ret.getDevBuffer()[startbyte] & 0xFF);
		             
		            ret.setStartDistance((ret.getDevBuffer()[startbyte + 1]&0xFF)*256+(ret.getDevBuffer()[startbyte + 2]&0xFF));
	                                ret.setEndDistance((ret.getDevBuffer()[startbyte + 5]&0xFF)*256+(ret.getDevBuffer()[startbyte + 6]&0xFF));
	            }
	            //ret.setEndDistance(byteArrayToInt(new byte[ ]{ret.getDevBuffer()[startbyte + 5],ret.getDevBuffer()[startbyte + 6]}));
	        }
	        return ret;
    	}
    	catch(Exception e)
    	{
    		System.out.println(e.toString());
    	}
    	return null;
    }

    @Override
    public sbGreenWaveEntry getValue(sbSignal signal) throws Exception {
        return (sbGreenWaveEntry) super.getValue(signal);
    }
}
