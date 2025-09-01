package communicate.ownCommand;

import communicate.smpCommunicate.ownSignal;
import java.net.DatagramPacket;
import java.util.Vector;

public class ownCmdCrossingInformation extends ownCommandBase
{
  private ownCmdCrossingInformation(ownCommandBase.ownCommandType CommandType, ownCommandBase.ownOperationObject OperationObject)
  {
    super(CommandType, ownCommandBase.ownOperationObject.CrossingInformation);
  }

  public ownCmdCrossingInformation(ownCommandBase.ownCommandType CommandType) {
    super(CommandType, ownCommandBase.ownOperationObject.CrossingInformation);
  }

  public ownCrossingInformationEntry getValue(ownCommunicateCore core, ownSignal signal) throws Exception
  {
    return (ownCrossingInformationEntry)super.getValue(core, signal);
  }

  public ownCrossingInformationSetAnswer setValue(ownCommunicateCore core, ownSignal signal, ownCrossingInformationEntry Entry) throws Exception {
    return (ownCrossingInformationSetAnswer)super.setValue(core, signal, Entry);
  }

  protected byte[] BuildCommandPackage() throws Exception
  {
    if (this.cmdType == ownCommandBase.ownCommandType.InquireRequest)
      return super.BuildCommandPackage();
    if (this.cmdType == ownCommandBase.ownCommandType.SetUpRequest) {
      ownCrossingInformationEntry entry = (ownCrossingInformationEntry)this.downloadEntry;
      Vector<Integer> buffer = new Vector<Integer>();

      buffer.add(Integer.valueOf(ownCommandBase.ownCommandType.SetUpRequest.getIndex()));
      buffer.add(Integer.valueOf(getOperationObject().getIndex()));

      //byte[] tmp = entry.CrossingName.getBytes("GBK");
      byte[] tmp = entry.CrossingName.getBytes("utf-16");
      for (int i = 0; i < 40; i++) {
        if (i < tmp.length)
          buffer.add(Integer.valueOf(tmp[i]));
        else {
          buffer.add(Integer.valueOf(0));
        }
      }

//      for (int i = 0; i < 8; i++) {
//        buffer.add(Integer.valueOf(0));
//      }
		for ( int i = 0; i < 4; i++ ) {
			//if(i==2)buffer.add(0xFF&entry.Longitude.values[3]);
			//else if(i==3)buffer.add(0xFF&entry.Longitude.values[2]);
			//else 
			buffer.add(0xFF&entry.Longitude.values[i]);
		}
		for ( int i = 0; i < 4; i++ ) {
			//buffer.add(0xFF&entry.Latitude.values[i]);
			//if(i==2)buffer.add(0xFF&entry.Latitude.values[3]);
			//else if(i==3)buffer.add(0xFF&entry.Latitude.values[2]);
			//else 
			buffer.add(0xFF&entry.Latitude.values[i]);
		}

      //String[] sp = Float.toString(entry.EastStartAngle).replace(".", ":").split(":");
		int dataB=(entry.EastStartAngle&0xFF);
		int dataC=((entry.EastStartAngle>>8)&0xFF);
      buffer.add(Integer.valueOf(dataB));
      buffer.add(Integer.valueOf(dataC));
      //sp = Float.toString(entry.EastEndAngle).replace(".", ":").split(":");
		dataB=(entry.EastEndAngle&0xFF);
		dataC=((entry.EastEndAngle>>8)&0xFF);
      buffer.add(Integer.valueOf(dataB));
      buffer.add(Integer.valueOf(dataC));
      //sp = Float.toString(entry.SouthStartAngle).replace(".", ":").split(":");
		dataB=(entry.SouthStartAngle&0xFF);
		dataC=((entry.SouthStartAngle>>8)&0xFF);
      buffer.add(Integer.valueOf(dataB));
      buffer.add(Integer.valueOf(dataC));
      //sp = Float.toString(entry.SouthEndAngle).replace(".", ":").split(":");
		dataB=(entry.SouthEndAngle&0xFF);
		dataC=((entry.SouthEndAngle>>8)&0xFF);
      buffer.add(Integer.valueOf(dataB));
      buffer.add(Integer.valueOf(dataC));
      //sp = Float.toString(entry.WesternStartAngle).replace(".", ":").split(":");
		dataB=(entry.WesternStartAngle&0xFF);
		dataC=((entry.WesternStartAngle>>8)&0xFF);
      buffer.add(Integer.valueOf(dataB));
      buffer.add(Integer.valueOf(dataC));
      //sp = Float.toString(entry.WesternEndAngle).replace(".", ":").split(":");
		dataB=(entry.WesternEndAngle&0xFF);
		dataC=((entry.WesternEndAngle>>8)&0xFF);
      buffer.add(Integer.valueOf(dataB));
      buffer.add(Integer.valueOf(dataC));
      //sp = Float.toString(entry.NorthStartAngle).replace(".", ":").split(":");
		dataB=(entry.NorthStartAngle&0xFF);
		dataC=((entry.NorthStartAngle>>8)&0xFF);
      buffer.add(Integer.valueOf(dataB));
      buffer.add(Integer.valueOf(dataC));
      //sp = Float.toString(entry.NorthEndAngle).replace(".", ":").split(":");
		dataB=(entry.NorthEndAngle&0xFF);
		dataC=((entry.NorthEndAngle>>8)&0xFF);
      buffer.add(Integer.valueOf(dataB));
      buffer.add(Integer.valueOf(dataC));

      return ConvertToByteArray(buffer);
    }
    return super.BuildCommandPackage();
  }

  protected ownCommandEntry BuildResult(DatagramPacket receivePacket)
    throws Exception
  {
    if (this.cmdType == ownCommandBase.ownCommandType.InquireRequest) {
      byte[] tmp = GetResultData(receivePacket);
      ownCrossingInformationEntry ret = new ownCrossingInformationEntry(tmp);

      if (ret.objType == ownCommandBase.ownCommandType.InquireSucceedAnswer) {
        byte[] nameb = new byte[40];
        for (int i = 0; i < nameb.length; i++) {
          nameb[i] = tmp[(i + 2)];
        }
        ret.CrossingName = new String(nameb,"utf-16");
        ret.Longitude = new ownStructuredLongitude(new byte[] { tmp[42], tmp[43], tmp[45], tmp[44] });
        ret.Latitude = new ownStructuredLatitude(new byte[] { tmp[46], tmp[47], tmp[49], tmp[48] });
        ret.EastStartAngle = (int)(((int)(tmp[51]&0xFF)<<8) | (int)(tmp[50]&0xFF));//Float.parseFloat(Byte.toString(tmp[50]) + "." + Byte.toString(tmp[51]));
        ret.EastEndAngle = (int)(((int)(tmp[53]&0xFF)<<8) | (int)(tmp[52]&0xFF));//Float.parseFloat(Byte.toString(tmp[52]) + "." + Byte.toString(tmp[53]));
        ret.SouthStartAngle = (int)(((int)(tmp[55]&0xFF)<<8) | (int)(tmp[54]&0xFF));//Float.parseFloat(Byte.toString(tmp[54]) + "." + Byte.toString(tmp[55]));
        ret.SouthEndAngle = (int)(((int)(tmp[57]&0xFF)<<8) | (int)(tmp[56]&0xFF));//Float.parseFloat(Byte.toString(tmp[56]) + "." + Byte.toString(tmp[57]));
        ret.WesternStartAngle = (int)(((int)(tmp[59]&0xFF)<<8) | (int)(tmp[58]&0xFF));//Float.parseFloat(Byte.toString(tmp[58]) + "." + Byte.toString(tmp[59]));
        ret.WesternEndAngle = (int)(((int)(tmp[61]&0xFF)<<8) | (int)(tmp[60]&0xFF));//Float.parseFloat(Byte.toString(tmp[60]) + "." + Byte.toString(tmp[61]));
        ret.NorthStartAngle = (int)(((int)(tmp[63]&0xFF)<<8) | (int)(tmp[62]&0xFF));//Float.parseFloat(Byte.toString(tmp[62]) + "." + Byte.toString(tmp[63]));
        ret.NorthEndAngle = (int)(((int)(tmp[65]&0xFF)<<8) | (int)(tmp[64]&0xFF));//Float.parseFloat(Byte.toString(tmp[64]) + "." + Byte.toString(tmp[65]));
      }

      return ret;
    }if (this.cmdType == ownCommandBase.ownCommandType.SetUpRequest) {
      return new ownCrossingInformationSetAnswer(GetResultData(receivePacket));
    }
    return super.BuildResult(receivePacket);
  }
}
