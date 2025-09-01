package communicate.ownCommand;

import java.net.DatagramPacket;
import java.util.Vector;

import communicate.ownCommand.OwnConventionalCountdownSetEntry.CountdownMode;
import communicate.ownCommand.OwnConventionalCountdownSetEntry.coutDown;
import communicate.ownCommand.OwnConventionalCountdownSetEntry.pulseWidth;
import communicate.ownCommand.ownCommandBase.ownCommandType;
import communicate.smpCommunicate.ownSignal;

public class OwnCmdConventionalCountdownSet  extends ownCommandBase{

	public OwnCmdConventionalCountdownSet(ownCommandType CommandType,
			ownOperationObject OperationObject) {
		super(CommandType,OperationObject );
	}
	public OwnCmdConventionalCountdownSet(ownCommandType CommandType) {
		super(CommandType, ownOperationObject.ConventionalCountdownSet);
	}

	// 方法
	public OwnConventionalCountdownSetEntry getValue(ownCommunicateCore core,ownSignal signal) throws Exception {
		return (OwnConventionalCountdownSetEntry) super.getValue(core, signal);
	}

	public OwnConventionalCountdownSetAnswer setValue(ownCommunicateCore core,ownSignal signal, OwnConventionalCountdownSetEntry Entry) throws Exception {
		return (OwnConventionalCountdownSetAnswer) super.setValue(core, signal, Entry);
	}
 
	protected byte[] BuildCommandPackage() throws Exception {
		if (this.cmdType == ownCommandType.InquireRequest) {
			return super.BuildCommandPackage();
		} else if (this.cmdType == ownCommandType.SetUpRequest) {
			OwnConventionalCountdownSetEntry entry = (OwnConventionalCountdownSetEntry) this.downloadEntry;
			/*byte pulseWidthBytes[] = ownCommandBase.intToByteArray(entry.pulseWidth, 2);
			return new byte[] {
					(byte) this.getCommandType().getIndex(),
					(byte) this.getOperationObject().getIndex(),
					(byte) entry.baudRate,
					(byte) entry._CountdownMode.getIndex(),
					
					(byte) entry.NorthStraightCode,
					(byte) entry.NorthLeftCode,
					(byte) entry.NorthPedestrianCode,
					
					(byte) entry.EastStraightCode,
					(byte) entry.EastLeftCode,
					(byte) entry.EastPedestrianCode,

					(byte) entry.SouthStraightCode,
					(byte) entry.SouthLeftCode,
					(byte) entry.SouthPedestrianCode,

					(byte) entry.WestStraightCode,
					(byte) entry.WestLeftCode,
					(byte) entry.WestPedestrianCode,
					
					(byte) entry.countdownSecondRed,
					(byte) entry.countdownSecondYellow,
					(byte) entry.countdownSecondGreen,
					pulseWidthBytes[0],
					pulseWidthBytes[1]
			}; */
			Vector<Integer> buffer = new Vector<Integer>();

			buffer.add(this.getCommandType().getIndex());
			buffer.add(this.getOperationObject().getIndex());
			buffer.add(entry.baudRate);
			buffer.add(entry._CountdownMode.getIndex());
			
			buffer.add(entry.NorthStraightCode);
			buffer.add(entry.NorthLeftCode);
			buffer.add(entry.NorthPedestrianCode);
			buffer.add(entry.NorthPedestrianCodeEx);
			
			buffer.add(entry.EastStraightCode);
			buffer.add(entry.EastLeftCode);
			buffer.add(entry.EastPedestrianCode);
			buffer.add(entry.EastPedestrianCodeEx);
			
			buffer.add(entry.SouthStraightCode);
			buffer.add(entry.SouthLeftCode);
			buffer.add(entry.SouthPedestrianCode);
			buffer.add(entry.SouthPedestrianCodeEx);
			
			buffer.add(entry.WestStraightCode);
			buffer.add(entry.WestLeftCode);
			buffer.add(entry.WestPedestrianCode);
			buffer.add(entry.WestPedestrianCodeEx);
			
			
			for(int i=0; i<entry.mycutdown.size();i++)
			{
				buffer.add(entry.mycutdown.elementAt(i).countdownSecondRed);
				buffer.add(entry.mycutdown.elementAt(i).countdownSecondGreen);
				buffer.add(entry.mycutdown.elementAt(i).countdownSecondYellow);
			//}
			//for(int i=0; i<entry.myplusWidth.size();i++)
			//{
				byte pulseWidthBytes1[] = ownCommandBase.intToByteArray(entry.myplusWidth.elementAt(i).pulseWidthRed, 2);
				buffer.add((int)pulseWidthBytes1[0]);
				buffer.add((int)pulseWidthBytes1[1]);
				byte pulseWidthBytes2[] = ownCommandBase.intToByteArray(entry.myplusWidth.elementAt(i).pulseWidthGreen, 2);
				buffer.add((int)pulseWidthBytes2[0]);
				buffer.add((int)pulseWidthBytes2[1]);
				byte pulseWidthBytes3[] = ownCommandBase.intToByteArray(entry.myplusWidth.elementAt(i).pulseWidthYellow, 2);
				buffer.add((int)pulseWidthBytes3[0]);
				buffer.add((int)pulseWidthBytes3[1]);
			}
			
			return ConvertToByteArray(buffer);
			
		} else {
			return super.BuildCommandPackage();
		}
	} 
	protected ownCommandEntry BuildResult(DatagramPacket receivePacket) throws Exception {
		
		if (this.cmdType == ownCommandType.InquireRequest) {
			byte[] tmp = this.GetResultData(receivePacket);

//			String dhs = "00" + Integer.toHexString(((int)tmp[0] & 0xFF));
//			System.out.print( dhs.substring(dhs.length() - 2, dhs.length()).toUpperCase() + " ");
//			String dhs1 = "00" + Integer.toHexString(((int)tmp[1] & 0xFF));
//			System.out.print( dhs1.substring(dhs1.length() - 2, dhs1.length()).toUpperCase() + " ");
//			System.out.println("analysis here");
			
			OwnConventionalCountdownSetEntry ret = new OwnConventionalCountdownSetEntry(tmp);
			ret.setBeSuccessed(false);
			if (ret.objType == ownCommandType.InquireSucceedAnswer) {
				ret.baudRate = (int)(tmp[2] & 0xFF);	
				ret._CountdownMode =   CountdownMode.IndexOf((int)(tmp[3] & 0xFF));
				ret.NorthStraightCode = (int)(tmp[4] & 0xFF);
				ret.NorthLeftCode = (int)(tmp[5] & 0xFF);	
				ret.NorthPedestrianCode = (int)(tmp[6] & 0xFF);
				ret.NorthPedestrianCodeEx = (int)(tmp[7] & 0xFF);

				ret.EastStraightCode = (int)(tmp[8] & 0xFF);
				ret.EastLeftCode = (int)(tmp[9] & 0xFF);	
				ret.EastPedestrianCode = (int)(tmp[10] & 0xFF);
				ret.EastPedestrianCodeEx = (int)(tmp[11] & 0xFF);


				ret.SouthStraightCode = (int)(tmp[12] & 0xFF);
				ret.SouthLeftCode = (int)(tmp[13] & 0xFF);	
				ret.SouthPedestrianCode = (int)(tmp[14] & 0xFF);
				ret.SouthPedestrianCodeEx = (int)(tmp[15] & 0xFF);

				ret.WestStraightCode = (int)(tmp[16] & 0xFF);
				ret.WestLeftCode = (int)(tmp[17] & 0xFF);	
				ret.WestPedestrianCode = (int)(tmp[18] & 0xFF);
				ret.WestPedestrianCodeEx = (int)(tmp[19] & 0xFF);

				for(int i=20;i<307;i+=9)
				{
					if(i+9 >= tmp.length) break;
					coutDown cd = ret.newcoutDown();	//System.out.println("0");
					cd.countdownSecondRed = (int)(tmp[i+0] & 0xFF);	//System.out.println("1");
					cd.countdownSecondGreen = (int)(tmp[i+1] & 0xFF);	//System.out.println("2");
					cd.countdownSecondYellow = (int)(tmp[i+2] & 0xFF);	//System.out.println("3");
					
					ret.mycutdown.add(cd);	//System.out.println("4");
					pulseWidth pl = ret.newpulseWidth();	//System.out.println("5");
					pl.pulseWidthRed = ownCommandBase.byteArrayToInt(new byte[]{  ((byte) (tmp[i+3] & 0xFF)), ((byte) (tmp[i+4] & 0xFF)) } );	//System.out.println("6");
					pl.pulseWidthGreen = ownCommandBase.byteArrayToInt(new byte[]{  ((byte) (tmp[i+5] & 0xFF)), ((byte) (tmp[i+6] & 0xFF)) } );	//System.out.println("7");
					pl.pulseWidthYellow = ownCommandBase.byteArrayToInt(new byte[]{  ((byte) (tmp[i+7] & 0xFF)), ((byte) (tmp[i+8] & 0xFF)) } );//System.out.println("8");
				    ret.myplusWidth.add(pl);
					  
				}
				//System.out.println("19");
				ret.setBeSuccessed(true);
				return ret;
			}
			//ret.setBeSuccessed(true);
			return ret;
		} else if (this.cmdType == ownCommandType.SetUpRequest) {
			return new OwnConventionalCountdownSetAnswer(this
					.GetResultData(receivePacket));
		} else {
			return super.BuildResult(receivePacket);
		}
	} 
}

//public class OwnCmdConventionalCountdownSet extends ownCommandBase
//{
//  public OwnCmdConventionalCountdownSet(ownCommandBase.ownCommandType CommandType, ownCommandBase.ownOperationObject OperationObject)
//  {
//    super(CommandType, OperationObject);
//  }
//  public OwnCmdConventionalCountdownSet(ownCommandBase.ownCommandType CommandType) {
//    super(CommandType, ownCommandBase.ownOperationObject.ConventionalCountdownSet);
//  }
//
//  public OwnConventionalCountdownSetEntry getValue(ownCommunicateCore core, ownSignal signal) throws Exception
//  {
//    return (OwnConventionalCountdownSetEntry)super.getValue(core, signal);
//  }
//
//  public OwnConventionalCountdownSetAnswer setValue(ownCommunicateCore core, ownSignal signal, OwnConventionalCountdownSetEntry Entry) throws Exception {
//    return (OwnConventionalCountdownSetAnswer)super.setValue(core, signal, Entry);
//  }
//
//  protected byte[] BuildCommandPackage() throws Exception {
//    if (this.cmdType == ownCommandBase.ownCommandType.InquireRequest)
//      return super.BuildCommandPackage();
//    if (this.cmdType == ownCommandBase.ownCommandType.SetUpRequest) {
//      OwnConventionalCountdownSetEntry entry = (OwnConventionalCountdownSetEntry)this.downloadEntry;
//      return new byte[] { 
//        (byte)getCommandType().getIndex(), 
//        (byte)getOperationObject().getIndex(), 
//        (byte)entry._CountdownMode.getIndex(), 
//        (byte)entry.NorthStraightCode, 
//        (byte)entry.NorthLeftCode, 
//        (byte)entry.NorthPedestrianCode, 
//        (byte)entry.EastStraightCode, 
//        (byte)entry.EastLeftCode, 
//        (byte)entry.EastPedestrianCode, 
//        (byte)entry.SouthStraightCode, 
//        (byte)entry.SouthLeftCode, 
//        (byte)entry.SouthPedestrianCode, 
//        (byte)entry.WestStraightCode, 
//        (byte)entry.WestLeftCode, 
//        (byte)entry.WestPedestrianCode };
//    }
//
//    return super.BuildCommandPackage();
//  }
//
//  protected ownCommandEntry BuildResult(DatagramPacket receivePacket) throws Exception
//  {
//    if (this.cmdType == ownCommandBase.ownCommandType.InquireRequest) {
//      byte[] tmp = GetResultData(receivePacket);
//
//      OwnConventionalCountdownSetEntry ret = new OwnConventionalCountdownSetEntry(tmp);
//
//      if (ret.objType == ownCommandBase.ownCommandType.InquireSucceedAnswer) {
//        ret._CountdownMode = OwnConventionalCountdownSetEntry.CountdownMode.IndexOf(tmp[2] & 0xFF);
//        ret.NorthPedestrianCode = (tmp[3] & 0xFF);
//        ret.NorthLeftCode = (tmp[4] & 0xFF);
//        ret.NorthPedestrianCode = (tmp[5] & 0xFF);
//
//        ret.EastPedestrianCode = (tmp[6] & 0xFF);
//        ret.EastLeftCode = (tmp[7] & 0xFF);
//        ret.EastPedestrianCode = (tmp[8] & 0xFF);
//
//        ret.SouthPedestrianCode = (tmp[9] & 0xFF);
//        ret.SouthLeftCode = (tmp[10] & 0xFF);
//        ret.SouthPedestrianCode = (tmp[11] & 0xFF);
//
//        ret.WestPedestrianCode = (tmp[12] & 0xFF);
//        ret.WestLeftCode = (tmp[13] & 0xFF);
//        ret.WestPedestrianCode = (tmp[14] & 0xFF);
//        return ret;
//      }
//
//      return ret;
//    }if (this.cmdType == ownCommandBase.ownCommandType.SetUpRequest) {
//      return new OwnConventionalCountdownSetAnswer(
//        GetResultData(receivePacket));
//    }
//    return super.BuildResult(receivePacket);
//  }
//}
