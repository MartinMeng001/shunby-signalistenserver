package communicate.ownCommand;

import communicate.smpCommunicate.ownSignal;
import java.net.DatagramPacket;
import java.util.Vector;

public class ownCmdCommunicationPortSettings extends ownCommandBase
{
  private ownCmdCommunicationPortSettings(ownCommandBase.ownCommandType CommandType, ownCommandBase.ownOperationObject OperationObject)
  {
    super(CommandType, ownCommandBase.ownOperationObject.CommunicationPortSettings);
  }

  public ownCmdCommunicationPortSettings(ownCommandBase.ownCommandType CommandType) {
    super(CommandType, ownCommandBase.ownOperationObject.CommunicationPortSettings);
  }

  public ownCommunicationPortSettingsEntry getValue(ownCommunicateCore core, ownSignal signal) throws Exception
  {
    return (ownCommunicationPortSettingsEntry)super.getValue(core, signal);
  }

  public ownCommunicationPortSettingsSetAnswer setValue(ownCommunicateCore core, ownSignal signal, ownCommunicationPortSettingsEntry Entry) throws Exception {
    return (ownCommunicationPortSettingsSetAnswer)super.setValue(core, signal, Entry);
  }

  protected byte[] BuildCommandPackage() throws Exception {
    if (this.cmdType == ownCommandBase.ownCommandType.InquireRequest)
      return super.BuildCommandPackage();
    if (this.cmdType == ownCommandBase.ownCommandType.SetUpRequest) {
      ownCommunicationPortSettingsEntry entry = (ownCommunicationPortSettingsEntry)this.downloadEntry;
      Vector buffer = new Vector();

      buffer.add(Integer.valueOf(ownCommandBase.ownCommandType.SetUpRequest.getIndex()));
      buffer.add(Integer.valueOf(getOperationObject().getIndex()));
      for (int i = 0; i < 6; i++) {
        if (entry.SerialPortsSettings[i] == null) {
          for (int g = 0; g < 6; g++)
            buffer.add(Integer.valueOf(0));
        }
        else {
          byte[] ctmp = ownCommandBase.intToByteArray(entry.SerialPortsSettings[i].BaudRate, 3);
          buffer.add(Integer.valueOf(ctmp[0]));
          buffer.add(Integer.valueOf(ctmp[1]));
          buffer.add(Integer.valueOf(ctmp[2]));
          buffer.add(Integer.valueOf(entry.SerialPortsSettings[i].DataBits));
          buffer.add(Integer.valueOf(entry.SerialPortsSettings[i].ParityBits));
          buffer.add(Integer.valueOf(entry.SerialPortsSettings[i].StopBits));
        }
      }

      return ConvertToByteArray(buffer);
    }
    return super.BuildCommandPackage();
  }

  //protected int get
  
  protected ownCommandEntry BuildResult(DatagramPacket receivePacket)
    throws Exception
  {
    if (this.cmdType == ownCommandBase.ownCommandType.InquireRequest) {
      byte[] tmp = GetResultData(receivePacket);
      ownCommunicationPortSettingsEntry ret = new ownCommunicationPortSettingsEntry(tmp);

      if (ret.objType == ownCommandBase.ownCommandType.InquireSucceedAnswer)
      {
        int idx = 2;
        for (int i = 0; i < 6; i++) {
          ownCommunicationPortSettingsEntry.ownSerialPortSettings sp = ret.NewSerialPortSettings(i);
          if (sp == null)
          {
            break;
          }
          int baudrate = 0;
          baudrate |= (tmp[idx] & 0xFF);
          baudrate |= (tmp[idx+1] & 0xFF)<<8;
          baudrate |= (tmp[idx+2] & 0xFF)<<16;
          sp.BaudRate = baudrate;	//(tmp[idx] & 0xFF);
          sp.DataBits = (tmp[(idx + 3)] & 0xFF);
          sp.ParityBits = (tmp[(idx + 4)] & 0xFF);
          sp.StopBits = (tmp[(idx + 5)] & 0xFF);

          idx += 6;
        }

      }

      return ret;
    }if (this.cmdType == ownCommandBase.ownCommandType.SetUpRequest) {
      return new ownCommunicationPortSettingsSetAnswer(GetResultData(receivePacket));
    }
    return super.BuildResult(receivePacket);
  }
}

