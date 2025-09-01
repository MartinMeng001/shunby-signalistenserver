package communicate.ownCommand;

public class ownCrossingInformationEntry extends ownCommandEntry
{
  public String CrossingName;
  public ownStructuredLongitude Longitude;
  public ownStructuredLatitude Latitude;
  public int EastStartAngle;
  public int EastEndAngle;
  public int SouthStartAngle;
  public int SouthEndAngle;
  public int WesternStartAngle;
  public int WesternEndAngle;
  public int NorthStartAngle;
  public int NorthEndAngle;

  public ownCrossingInformationEntry(byte[] deviceResultBuffer)
  {
    super(ownCommandBase.ownCommandType.IndexOf(deviceResultBuffer[0]), ownCommandBase.ownOperationObject.CrossingInformation, deviceResultBuffer);
  }

  public ownCrossingInformationEntry() {
    this(new byte[] { (byte)ownCommandBase.ownCommandType.SetUpRequest.getIndex() });
  }
  public int getNumPosition(String data)
  {
	  for(int i=0;i<data.length();i++)
	  {
		  if(data.charAt(i)>='0'&&data.charAt(i)<='9') return i;
	  }
	  return -1;
  }
	public void SetLongitude(String data)
	{
		int index=0;
		float v;
		if(data.startsWith("E"))index=1;
		else index=2;
		int pos=getNumPosition(data);
		if(pos==-1)return;
		v=Float.valueOf( data.substring(pos) );
		System.out.printf("Longitude %f:%d\r\n", v, index);
		this.Longitude=new ownStructuredLongitude();
		this.Longitude.setLongitudeType(index);System.out.println("Type1");
		this.Longitude.setLongitudeValue(v);System.out.println("value1");
		this.Longitude.Conv2ByteArray();System.out.println("Conv1");
	}
	public void SetLatitude(String data)
	{
		int index=0;
		float v;
		if(data.startsWith("S"))index=1;
		else index=2;		
		int pos=getNumPosition(data);
		if(pos==-1)return;
		v=Float.valueOf( data.substring(pos) );
		System.out.printf("Latitude %f:%d", v, index);
		this.Latitude=new ownStructuredLatitude();
		this.Latitude.setLatitudeType(index);System.out.println("Type2");
		this.Latitude.setLatitudeValue(v);System.out.println("Value2");
		this.Latitude.Conv2ByteArray();System.out.println("Conv2");
	}
  public String getErrorMessage()
  {
    if (this.objType == ownCommandBase.ownCommandType.InquireErrorAnswer)
    {
      switch (this.devBuffer[2]) {
      case 0: return "";
      case 1: return "消息长度错误。";
      default: return "未知错误。";
      }
    }
    else
    	return "";
  }
}
