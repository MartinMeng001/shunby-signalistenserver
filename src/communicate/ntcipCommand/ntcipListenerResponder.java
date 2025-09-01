package communicate.ntcipCommand;

import org.snmp4j.CommandResponder;
import org.snmp4j.CommandResponderEvent;


public class ntcipListenerResponder implements CommandResponder {
	
	private ntcipCommunicateCore smpCore = null;
	private Integer receiveCount = 0;
	
	public ntcipListenerResponder(ntcipCommunicateCore core)
	{
		smpCore = core;
	}
	
	public  void processPdu(CommandResponderEvent e) {

		if ( e != null && e.getPDU() != null )
		{
			// Do something at here !!!!!!!!!!!!
			// { Do it }
			
			// Debug output pdu information
			System.out.println("Port " + ((Integer)smpCore.getListenPort()).toString() + " receive " + receiveCount.toString());
			System.out.println("     IP: " + e.getPeerAddress().toString() );
			System.out.println("     " + ntcipCommunicateCore.AnalysisPDU(e.getPDU()));
			System.out.println("========================================================="); 
			
			// Debug sleep test
//			try { Thread.sleep(1000); } 
//			catch (InterruptedException e1) { e1.printStackTrace(); }

			// Send response
			smpCore.SendResponse(e);

		}
	}
}
