package communicate.ownCommand;

public class ownBasicParameterSettingsEntry extends ownCommandEntry
{
  public int FanStartLowerLimit;
  public int FanStartUpperLimit;
  public int HeaterStartLowerLimit;
  public int HeaterStartUpperLimit;
  public boolean EnableGPS;
  public int StartYellowFlashTime;
  public int StartFullRedTime;
  public int ClearWaittingTime;
  public int ClearWaittingMaxDuration;
  public int PedestrianCrossingButtonResponseFreq;
  public int PedestrianTwiceCrossingTimeDiff;
  public int BlinkingFreq;
  public int RemoteControlId;
  public int Fieldcode;
  public ownProportion DutyCycle;

  public ownBasicParameterSettingsEntry(byte[] deviceResultBuffer)
  {
    super(ownCommandBase.ownCommandType.IndexOf(deviceResultBuffer[0]), ownCommandBase.ownOperationObject.BasicParameterSettings, deviceResultBuffer);
  }

  public ownBasicParameterSettingsEntry() {
    this(new byte[] { (byte)ownCommandBase.ownCommandType.SetUpRequest.getIndex() });
  }
}

