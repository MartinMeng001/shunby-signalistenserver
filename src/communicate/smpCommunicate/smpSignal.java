
// Signal 类表示一个设备，具有通信 IP 地址和 端口号
// 其封装了一系列获取设备信息的方法，与  NTCIP 类不同，其封装的类方法倾向于应用层，而 NTCIP 类封装的方法针对于协议 


package communicate.smpCommunicate;



public class smpSignal {

	protected String ipAddress = "";
	protected int signalPort = 161;

	public String getIP() {
		return ipAddress;
	}
	public int getPort() {
		return signalPort;
	}

	protected smpSignal ( String IPAddress, int Port ) throws Exception
	{
		if ( IPAddress.trim() == "" )
		{
			throw new Exception("Signal must be have a IP address.");
		}
		else
		{
			signalPort = Port;
			ipAddress = IPAddress.trim();
		}
	}
	

	
}


