package communicate.sbCommand;
import communicate.smpCommunicate.sbSignal;
import java.text.SimpleDateFormat;
import java.util.Arrays;

public class sbCmdSetBrt extends sbCommandBase {
    public sbCmdSetBrt(int index) 
    {
        super(sbCommandBase.sbOperationObject.SetBRT);
        this.indexitem=index;
    }
    public int indexitem=0;
    
    @Override
    protected byte[] BuildCommandPackage() throws Exception {

    	sbCmdBRTEntry _Entry = (sbCmdBRTEntry) this.downloadEntry;
		try
		{
	        // Default 4 byte package, DeviceAddress [0x00] + Command + Value [0x00] + VerifyCode
	        byte[] ret;
	        if(this.indexitem==1)
	        {
	        	ret = new byte[9 * 17 + 4];
		        ret[0] = 0x00;
		        ret[1] = (byte) this.getOperationObject().getIndex();
		        ret[2] = (byte) (this.indexitem&0xff);//空
		        int startbyte = 3;
		        for(int i=0;i<9;i++)
		        {
		        	ret[startbyte]=(byte) (_Entry.params1[i].getPriority()&0xff);
		        	System.arraycopy((byte[])Arrays.copyOf(_Entry.params1[i].getName().getBytes(), 12), 0, ret, startbyte+1, 12);
		        	ret[startbyte+13]=(byte) (_Entry.params1[i].getDirectionFrom()&0xff);
		        	ret[startbyte+14]=(byte) (_Entry.params1[i].getDirectionTo()&0xff);
		        	ret[startbyte+15]=(byte) (_Entry.params1[i].getAnthority()&0xff);
		        	ret[startbyte+16]=(byte) (_Entry.params1[i].getSwitching()?1:0);
		        	startbyte+=17;
		        }
		        ret[startbyte] = getVerifyCode(ret);
	        }
	        else 
	        {
	        	ret = new byte[9 * 24 + 4];
		        ret[0] = 0x00;
		        ret[1] = (byte) this.getOperationObject().getIndex();
		        ret[2] = (byte) (this.indexitem&0xff);//空
		        int startbyte = 3;
		        for(int i=0;i<9;i++)
		        {
			        ret[startbyte + 0] = (byte)((_Entry.params2[i].getCheckRadius()/256)&0xFF);//intToByteArray(_Entry.params2[i].getCheckRadius(), 2)[1];
			        ret[startbyte + 1] = (byte)((_Entry.params2[i].getCheckRadius()%256)&0xFF);//intToByteArray(_Entry.params2[i].getCheckRadius(), 2)[0];
			        
			        ret[startbyte + 2] = (byte)((_Entry.params2[i].getStep()/256)&0xFF);//intToByteArray(_Entry.params2[i].getStep(), 2)[1];
			        ret[startbyte + 3] = (byte)((_Entry.params2[i].getStep()%256)&0xFF);//intToByteArray(_Entry.params2[i].getStep(), 2)[0];
	
			        ret[startbyte + 4] = (byte)((_Entry.params2[i].getMinGreen()/256)&0xFF);//intToByteArray(_Entry.params2[i].getMinGreen(), 2)[1];
			        ret[startbyte + 5] = (byte)((_Entry.params2[i].getMinGreen()%256)&0xFF);//intToByteArray(_Entry.params2[i].getMinGreen(), 2)[0];
			        
			        ret[startbyte + 6] = (byte)((_Entry.params2[i].getMaxGreen()/256)&0xFF);//intToByteArray(_Entry.params2[i].getMaxGreen(), 2)[1];
			        ret[startbyte + 7] = (byte)((_Entry.params2[i].getMaxGreen()%256)&0xFF);//intToByteArray(_Entry.params2[i].getMaxGreen(), 2)[0];
			        
			        ret[startbyte + 8] = (byte)((_Entry.params2[i].getSpeed()/256)&0xFF);//intToByteArray(_Entry.params2[i].getSpeed(), 2)[1];
			        ret[startbyte + 9] = (byte)((_Entry.params2[i].getSpeed()%256)&0xFF);//intToByteArray(_Entry.params2[i].getSpeed(), 2)[0];
			        
			        ret[startbyte + 10] = (byte) (_Entry.params2[i].getposXdir()&0xff);
			        ret[startbyte + 11] = (byte) (_Entry.params2[i].getposXv1()&0xff);
			        ret[startbyte + 12] = (byte) (_Entry.params2[i].getposXv2()&0xff);
			        ret[startbyte + 13] = (byte) (_Entry.params2[i].getposXv3()&0xff);
			        
			        ret[startbyte + 14] = (byte) (_Entry.params2[i].getposYdir()&0xff);
			        ret[startbyte + 15] = (byte) (_Entry.params2[i].getposYv1()&0xff);
			        ret[startbyte + 16] = (byte) (_Entry.params2[i].getposYv2()&0xff);
			        ret[startbyte + 17] = (byte) (_Entry.params2[i].getposYv3()&0xff);
			        ret[startbyte + 18] = (byte) 0x00;ret[startbyte + 19] = (byte) 0x00;ret[startbyte + 20] = (byte) 0x00;ret[startbyte + 21] = (byte) 0x00;ret[startbyte + 22] = (byte) 0x00;ret[startbyte + 23] = (byte) 0x00;
		        	startbyte+=24;
		        }
		        ret[startbyte] = getVerifyCode(ret);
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
        return new sbStandardAnswer(sbCommandBase.sbOperationObject.SetBRT, receivePacket);
    }

    @Override
    public sbStandardAnswer setValue(sbSignal signal, sbCommandEntry Entry) throws Exception {
        return (sbStandardAnswer) super.setValue(signal, Entry);
    }
}
