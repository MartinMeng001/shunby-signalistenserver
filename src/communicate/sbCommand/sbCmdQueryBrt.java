package communicate.sbCommand;
import communicate.smpCommunicate.sbSignal;
import java.text.SimpleDateFormat;
import java.util.Arrays;
public class sbCmdQueryBrt extends sbCommandBase{
	public sbCmdQueryBrt(int index)
	{
		super(sbCommandBase.sbOperationObject.QueryBRT);
		this.currentitem=index;
	}
	public int readComplete=0;
	public int currentitem=0;
	public sbCmdBRTEntry dataEntry=null;
	public void setCurrentItem(int num){this.currentitem=num;}
	public int byte2int(byte b1, byte b2)
	{
		return ((b1&0xff)<<8)|(b2&0xff);
	}
    @Override
    protected byte[] BuildCommandPackage() throws Exception {

        // Default 4 byte package, DeviceAddress [0x00] + Command + Value [0x00] + VerifyCode
        byte[] ret = new byte[4];
        ret[0] = 0x00;
        ret[1] = (byte) this.getOperationObject().getIndex();
        ret[2] = (byte) currentitem;
        ret[3] = getVerifyCode(ret);

        return ret;
    }
	@Override
	protected sbCommandEntry BuildResult(byte[] receivePacket) throws Exception
	{
		try
		{
			if(dataEntry==null)
			{
				dataEntry=new sbCmdBRTEntry(sbCommandBase.sbOperationObject.QueryBRT, receivePacket);
			}
			sbCmdBRTEntry ret=new sbCmdBRTEntry(sbCommandBase.sbOperationObject.QueryBRT, receivePacket);
			ret.init();
			if(ret.getSucceed())
			{
				int startbyte=4;
				int beEnd=(int)(ret.getDevBuffer()[startbyte + 0] & 0xFF);
				if(beEnd==0)
				{
					readComplete=1;
					return null;
				}
				if(this.currentitem<=0) return null;
				ret.params1[this.currentitem-1].setPriority(beEnd); System.out.println(beEnd);
				byte[] nameitem=(byte[])Arrays.copyOfRange(ret.getDevBuffer(), startbyte+1, 17);
				String strname=new String(nameitem);
				ret.params1[this.currentitem-1].setName(strname);
				ret.params1[this.currentitem-1].setDirectionFrom((int)(ret.getDevBuffer()[startbyte + 13] & 0xFF));//System.out.printf("dirfrom %02X-", ret.getDevBuffer()[startbyte + 13]);
				ret.params1[this.currentitem-1].setDirectionTo((int)(ret.getDevBuffer()[startbyte + 14] & 0xFF));//System.out.printf("dirto %02X-", ret.getDevBuffer()[startbyte + 13]);
				ret.params1[this.currentitem-1].setAnthority((int)(ret.getDevBuffer()[startbyte + 15] & 0xFF));
				ret.params1[this.currentitem-1].setSwitching(((int)(ret.getDevBuffer()[startbyte + 16] & 0xFF))==1);
				
				ret.params2[this.currentitem-1].setCheckRadius(byte2int(ret.getDevBuffer()[startbyte + 19], ret.getDevBuffer()[startbyte + 20]));
				ret.params2[this.currentitem-1].setStep(byte2int(ret.getDevBuffer()[startbyte + 21], ret.getDevBuffer()[startbyte + 22]));
				ret.params2[this.currentitem-1].setMinGreen(byte2int(ret.getDevBuffer()[startbyte + 23], ret.getDevBuffer()[startbyte + 24]));
				ret.params2[this.currentitem-1].setMaxGreen(byte2int(ret.getDevBuffer()[startbyte + 25], ret.getDevBuffer()[startbyte + 26]));
				ret.params2[this.currentitem-1].setSpeed(byte2int(ret.getDevBuffer()[startbyte + 27], ret.getDevBuffer()[startbyte + 28]));
				ret.params2[this.currentitem-1].setPosXdir((int)(ret.getDevBuffer()[startbyte + 29] & 0xFF));
				ret.params2[this.currentitem-1].setPosXv1((int)(ret.getDevBuffer()[startbyte + 30] & 0xFF));
				ret.params2[this.currentitem-1].setPosXv2((int)(ret.getDevBuffer()[startbyte + 31] & 0xFF));
				ret.params2[this.currentitem-1].setPosXv3((int)(ret.getDevBuffer()[startbyte + 32] & 0xFF));
				ret.params2[this.currentitem-1].setPosYdir((int)(ret.getDevBuffer()[startbyte + 33] & 0xFF));
				ret.params2[this.currentitem-1].setPosYv1((int)(ret.getDevBuffer()[startbyte + 34] & 0xFF));
				ret.params2[this.currentitem-1].setPosYv2((int)(ret.getDevBuffer()[startbyte + 35] & 0xFF));
				ret.params2[this.currentitem-1].setPosYv3((int)(ret.getDevBuffer()[startbyte + 36] & 0xFF));
				
				dataEntry.params1[this.currentitem-1]=ret.params1[this.currentitem-1];
				dataEntry.params2[this.currentitem-1]=ret.params2[this.currentitem-1];
//				dataEntry.params1[this.currentitem-1].setPriority(beEnd);
//				dataEntry.params1[this.currentitem-1].setName(strname);
//				dataEntry.params1[this.currentitem-1].setDirectionFrom((int)(ret.getDevBuffer()[startbyte + 13] & 0xFF));
//				dataEntry.params1[this.currentitem-1].setDirectionTo((int)(ret.getDevBuffer()[startbyte + 14] & 0xFF));
//				dataEntry.params1[this.currentitem-1].setAnthority((int)(ret.getDevBuffer()[startbyte + 15] & 0xFF));
//				dataEntry.params1[this.currentitem-1].setSwitching(((int)(ret.getDevBuffer()[startbyte + 16] & 0xFF))==1);
//				
//				dataEntry.params2[this.currentitem-1].setCheckRadius(byte2int(ret.getDevBuffer()[startbyte + 19], ret.getDevBuffer()[startbyte + 20]));
//				dataEntry.params2[this.currentitem-1].setStep(byte2int(ret.getDevBuffer()[startbyte + 21], ret.getDevBuffer()[startbyte + 22]));
//				dataEntry.params2[this.currentitem-1].setMinGreen(byte2int(ret.getDevBuffer()[startbyte + 23], ret.getDevBuffer()[startbyte + 24]));
//				dataEntry.params2[this.currentitem-1].setMaxGreen(byte2int(ret.getDevBuffer()[startbyte + 25], ret.getDevBuffer()[startbyte + 26]));
//				dataEntry.params2[this.currentitem-1].setSpeed(byte2int(ret.getDevBuffer()[startbyte + 27], ret.getDevBuffer()[startbyte + 28]));
//				dataEntry.params2[this.currentitem-1].setPosXdir((int)(ret.getDevBuffer()[startbyte + 29] & 0xFF));
//				dataEntry.params2[this.currentitem-1].setPosXv1((int)(ret.getDevBuffer()[startbyte + 30] & 0xFF));
//				dataEntry.params2[this.currentitem-1].setPosXv2((int)(ret.getDevBuffer()[startbyte + 31] & 0xFF));
//				dataEntry.params2[this.currentitem-1].setPosXv3((int)(ret.getDevBuffer()[startbyte + 32] & 0xFF));
//				dataEntry.params2[this.currentitem-1].setPosYdir((int)(ret.getDevBuffer()[startbyte + 33] & 0xFF));
//				dataEntry.params2[this.currentitem-1].setPosYv1((int)(ret.getDevBuffer()[startbyte + 34] & 0xFF));
//				dataEntry.params2[this.currentitem-1].setPosYv2((int)(ret.getDevBuffer()[startbyte + 35] & 0xFF));
//				dataEntry.params2[this.currentitem-1].setPosYv3((int)(ret.getDevBuffer()[startbyte + 36] & 0xFF));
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
    public sbCmdBRTEntry getValue(sbSignal signal) throws Exception {
        return (sbCmdBRTEntry) super.getValue(signal);
    }
}
