/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package communicate.sbCommand;

import communicate.sbCommand.sbGreenWaveEntry.sbRunningConfigurationEntry;
import communicate.smpCommunicate.sbSignal;
import java.text.SimpleDateFormat;

/**
 *
 * @author Wanghb
 */
public class sbCmdSetGreenWave extends sbCommandBase {

    public sbCmdSetGreenWave() {
        super(sbCommandBase.sbOperationObject.SetGreenWave);
    }

    @Override
    protected byte[] BuildCommandPackage() throws Exception {

        sbGreenWaveEntry _Entry = (sbGreenWaveEntry) this.downloadEntry;
		try
		{
	        int count = _Entry.RunningConfigurationList.size();
	        // Default 4 byte package, DeviceAddress [0x00] + Command + Value [0x00] + VerifyCode
	        byte[] ret = new byte[9 * count + 11];
	        ret[0] = 0x00;
	        ret[1] = (byte) this.getOperationObject().getIndex();
	        ret[2] = (byte) 0x00;//空
	        int startbyte = 3;
	        String tmp;
	        SimpleDateFormat sdf = new SimpleDateFormat("yyMMddHHmmss");
	        for (int i = 0; i < count; i++) {
	
	            sbRunningConfigurationEntry sb = _Entry.RunningConfigurationList.get(i);
	
	            ret[startbyte] = (byte)(sb.getDirectionA()&0xFF);//intToByteArray(sb.getTravelDirection(), 2)[0]; //行驶方向
	            ret[startbyte + 1] = (byte)(sb.getDirectionB()&0xFF);//intToByteArray(sb.getTravelDirection(), 2)[1];//行驶方向
	
	            // Get date
	            //ConvertToHex((sb.getStartHour()&0xFF)<10?("0"+String.valueOf(sb.getStartHour()&0xFF)):(String.valueOf(sb.getStartHour()&0xFF)));//
                                System.out.println("ConvTime:"+String.valueOf(sb.getEndHour()&0xFF));
	            ret[startbyte + 2] = ConvertToHex((sb.getStartHour()&0xFF)<10?("0"+String.valueOf(sb.getStartHour()&0xFF)):(String.valueOf(sb.getStartHour()&0xFF)));//(byte)(sb.getStartHour()&0xFF);//ConvertToHex(tmp.substring(6, 8));//开始时间（时分秒）
	            ret[startbyte + 3] = ConvertToHex((sb.getStartMinute()&0xFF)<10?("0"+String.valueOf(sb.getStartMinute()&0xFF)):(String.valueOf(sb.getStartMinute()&0xFF)));//(byte)(sb.getStartMinute()&0xFF);//ConvertToHex(tmp.substring(8, 10));//开始时间（时分秒）
	            ret[startbyte + 4] = 0;//开始时间（时分秒）
	
	            //tmp = sdf.format(sb.getEndTime());
	            ret[startbyte + 5] = ConvertToHex((sb.getEndHour()&0xFF)<10?("0"+String.valueOf(sb.getEndHour()&0xFF)):(String.valueOf(sb.getEndHour()&0xFF)));//(byte)(sb.getEndHour()&0xFF);//ConvertToHex(tmp.substring(6, 8));//结束时间（时分秒）
	            ret[startbyte + 6] = ConvertToHex((sb.getEndMinute()&0xFF)<10?("0"+String.valueOf(sb.getEndMinute()&0xFF)):(String.valueOf(sb.getEndMinute()&0xFF)));//(byte)(sb.getEndMinute()&0xFF);//ConvertToHex(tmp.substring(8, 10));//结束时间（时分秒）
	            ret[startbyte + 7] = 0;//结束时间（时分秒）
	            ret[startbyte + 8] = (byte) (sb.getSchemeNo()&0xFF);//方案号
	
	            startbyte = startbyte + 9;
	        }System.out.println("ConvSpeed");
	        if(count>6) {
	        	ret[startbyte] = getVerifyCode(ret);
	        }else {
		        ret[startbyte] = (byte) _Entry.getSpeed();System.out.println("ConvPositive");
		        ret[startbyte + 1] = (byte)(_Entry.getStartDistance()/256);//开始距离
		        ret[startbyte + 2] = (byte)(_Entry.getStartDistance()%256);//开始距离
		        ret[startbyte + 3] = (byte) 0x00;//本地位置
		        ret[startbyte + 4] = (byte) 0x00;//本地位置
		        ret[startbyte + 5] = (byte)(_Entry.getEndDistance()/256);//结束距离
		        ret[startbyte + 6] = (byte)(_Entry.getEndDistance()%256);//结束距离
		
		        ret[startbyte + 7] = getVerifyCode(ret);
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
    protected sbStandardAnswer BuildResult(byte[] receivePacket) throws Exception {
        return new sbStandardAnswer(sbCommandBase.sbOperationObject.SetGreenWave, receivePacket);
    }

    @Override
    public sbStandardAnswer setValue(sbSignal signal, sbCommandEntry Entry) throws Exception {
        return (sbStandardAnswer) super.setValue(signal, Entry);
    }
}
