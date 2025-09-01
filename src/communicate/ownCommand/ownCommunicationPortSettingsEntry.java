 package communicate.ownCommand;
 
 public class ownCommunicationPortSettingsEntry extends ownCommandEntry
 {
   public ownSerialPortSettings[] SerialPortsSettings = new ownSerialPortSettings[6];
 
   public ownCommunicationPortSettingsEntry(byte[] deviceResultBuffer)
   {
     super(ownCommandBase.ownCommandType.IndexOf(deviceResultBuffer[0]), ownCommandBase.ownOperationObject.CommunicationPortSettings, deviceResultBuffer);
   }
 
   public ownCommunicationPortSettingsEntry() {
     this(new byte[] { (byte)ownCommandBase.ownCommandType.SetUpRequest.getIndex() });
   }
 
   public ownSerialPortSettings NewSerialPortSettings(int Index)
   {
     if ((Index >= 0) && (Index < 6)) {
       this.SerialPortsSettings[Index] = new ownSerialPortSettings();
       return this.SerialPortsSettings[Index];
     }
     return null;
   }
 
   public class ownSerialPortSettings
   {
     public int BaudRate;
     public int DataBits;
     public int ParityBits;
     public int StopBits;
 
     public ownSerialPortSettings()
     {
     }
   }
 }
