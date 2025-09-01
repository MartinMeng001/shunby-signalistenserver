package communicate.smpCommunicate;

import java.util.Vector;


public class smpPortBuffer {

	public static boolean debugOutput = true;
	
	protected Vector<smpPortBufferItem> buffer = new Vector<smpPortBufferItem>();
	protected int bufferSize = 100;
	
	public synchronized smpPortBufferItem getSignalUploadData( smpSignal signal )
	{
		String ip = signal.getIP();
		smpPortBufferItem ret = null;
		
		int i = 0;
		while ( i < buffer.size() )
		{
			if ( buffer.elementAt(i).SignalIPAddress.equals(ip) ) {
				break;
			}
			else {
				i++;
			}
		}
		
		if ( i >= buffer.size() ) {
			try {
				wait();
			} catch ( InterruptedException e ) {
				Thread.currentThread().interrupt();
			}
		}
		else
		{
			ret = buffer.elementAt(i);
			if ( smpPortBuffer.debugOutput ) System.out.println( "Get [ " + signal.getIP() + " ] signal upload data packet { " + buffer.elementAt(i).getClass() + " }  | Count: " + buffer.size() );
			buffer.remove(i);
		}
		
		return ret;
	}
	
	public synchronized void setSignalUploadData( smpPortBufferItem item )
	{
		if ( buffer.size() >= bufferSize )
		{
			buffer.remove(0);
		}
		buffer.add( item );
		if ( smpPortBuffer.debugOutput ) System.out.println("Buffer add a new packet." + "  " + item.SignalIPAddress + " | Count: " + buffer.size() );
		notify();
	}
	
}
