package communicate.ntcipCommand;
import communicate.smpCommunicate.ntcipSignal;


public class NtcipComm {
	
	static public ntcipCommunicateCore core;
	static public ntcipSignal controller;
	
	
	public NtcipComm() {}
	
	public boolean init(String ownIP, int ownPort, String signalIP, int signalPort)
	{
		try {
		core = ntcipCommunicateCore.getCore(ownIP, ownPort);
		if(!core.isPortOpening()){
			core.Open();
		}
		//if(!core.isPortListening()){
		//	core.StartListen();
		//}
		controller = new ntcipSignal(signalIP, signalPort, core);
		} catch (Exception ex){
			System.out.println("Error in init NtcipComm:"+ex.getMessage());
			return false;
		}
		
		
		return true;
	}
	
	
}
