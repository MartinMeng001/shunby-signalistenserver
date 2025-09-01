
package communicate.ntcipCommand;

import java.util.ArrayList;
import java.util.List;
import java.util.Vector;

import org.snmp4j.CommandResponderEvent;
import org.snmp4j.CommunityTarget;
import org.snmp4j.MessageDispatcherImpl;
import org.snmp4j.PDU;
import org.snmp4j.Snmp;
import org.snmp4j.Target;
import org.snmp4j.TransportMapping;
import org.snmp4j.event.ResponseEvent;
import org.snmp4j.mp.MPv2c;
import org.snmp4j.mp.SnmpConstants;
import org.snmp4j.smi.Address;
import org.snmp4j.smi.GenericAddress;
import org.snmp4j.smi.OID;
import org.snmp4j.smi.OctetString;
import org.snmp4j.smi.UdpAddress;
import org.snmp4j.smi.Variable;
import org.snmp4j.smi.VariableBinding;
import org.snmp4j.transport.DefaultUdpTransportMapping;
import org.snmp4j.util.MultiThreadedMessageDispatcher;
import org.snmp4j.util.ThreadPool;

import communicate.smpCommunicate.smpSignal;


public class ntcipCommunicateCore {
	
	// Static pool method, for get, remove smpCommunicateCore object in pool ****************
	// Pool object
	private static List<ntcipCommunicateCore> coreList = new ArrayList<ntcipCommunicateCore>();
	
	// Get core
	public static ntcipCommunicateCore getCore( String IPAddress, int Port )
	{
		for ( int i = 0; i < coreList.size(); i++ )
		{
			if ( ( coreList.get(i).getListenAddress().trim() == IPAddress.trim() ) && ( coreList.get(i).getListenPort() == Port ) )
			{
				return coreList.get(i);
			}
		}
		ntcipCommunicateCore ret = new ntcipCommunicateCore( IPAddress, Port );
		coreList.add( ret );

		return ret;
	}
	// Remove core
	public static void RemoveCore( String IPAddress, int Port )
	{
		for ( int i = 0; i < coreList.size(); i++ )
		{
			if ( ( coreList.get(i).getListenAddress().trim() == IPAddress.trim() ) && ( coreList.get(i).getListenPort() == Port ) )
			{
				coreList.remove(i);
			}
		}
	}
	
	// Public property **********************************************************************
	private String listenAddress = "localhost";
	private int listenPort = 161;
	private int listenThreadCount = 1;
	private boolean portOpening = false;
	private boolean portListening = false;
	private int communicateTimeOut = 800;
	private int communicateRetry = 3;

	public int getCommunicateRetry() {
		return communicateRetry;
	}
	public void setCommunicateRetry(int communicateRetry) {
		this.communicateRetry = communicateRetry;
	}
	public int getCommunicateTimeOut() {
		return communicateTimeOut;
	}
	public void setCommunicateTimeOut(int communicateTimeOut) {
		this.communicateTimeOut = communicateTimeOut;
	}
	public boolean isPortOpening() {
		return portOpening;
	}
	public boolean isPortListening() {
		return portListening;
	}
	public String getListenAddress() {
		return listenAddress;
	}
	public void setListenAddress(String Address) {
		if ( Address.trim() != listenAddress.trim() )
		{
			boolean state = portOpening;
			boolean listen = portListening;
			try
			{
				if ( portOpening ) { this.Close(); }
				else if ( portListening ){ this.StopListen(); }
				
				this.listenAddress = Address;
			} 
			finally
			{
				if ( state ) { this.Open(); }
				if ( listen ) { this.StartListen(); }
			}
		}
	}
	public int getListenPort() {
		return listenPort;
	}
	public void setListenPort(int Port) {
		if ( Port != listenPort )
		{
			boolean state = portOpening;
			boolean listen = portListening;
			try
			{
				if ( portOpening ) { this.Close(); }
				else if ( portListening ){ this.StopListen(); }
				
				this.listenPort = Port;
			} 
			finally
			{
				if ( state ) { this.Open(); }
				if ( listen ) { this.StartListen(); }
			}
		}
	}
	public int getListenThreadCount() {
		return listenThreadCount;
	}
	public void setListenThreadCount(int ThreadCount) {
		if ( ThreadCount != listenThreadCount )
		{
			boolean state = portOpening;
			boolean listen = portListening;
			try
			{
				if ( portOpening ) { this.Close(); }
				else if ( portListening ){ this.StopListen(); }
				
				this.listenThreadCount = ThreadCount;
			} 
			finally
			{
				if ( state ) { this.Open(); }
				if ( listen ) { this.StartListen(); }
			}
		}
	}
	
	
	// Private variable field define **********************************************************************
	private Snmp core = null;
	private TransportMapping transport = null;
	private ntcipListenerResponder listener = null;
	private ThreadPool trdPool = null;
	private MultiThreadedMessageDispatcher disp = null;
	
	
	// Constructor **********************************************************************
	public ntcipCommunicateCore( ) throws Exception
	{
		throw new Exception( "SMPCommunicateCore can't be create, please use smpCommunicateCore.getCore method." );
	}
	private ntcipCommunicateCore( String Address, int Port )
	{
		listenAddress = Address;
		listenPort = Port;
	}

	
	// Private method **********************************************************************	

	// Build one target object by specify address, default: Version:2c; Retry:3; TimeOut:1s
	private Target getTarget ( String addr, int Port )
	{
		try
		{
			Target ret = new CommunityTarget();
			ret.setVersion(SnmpConstants.version2c);
			((CommunityTarget)ret).setCommunity(new OctetString("public"));
			ret.setAddress(GenericAddress.parse("udp:" + addr.trim() + "/" + ((Integer)Port).toString()));
			ret.setRetries(communicateRetry);
			ret.setTimeout(communicateTimeOut);
			
			return ret;
		} catch ( Exception ex )
		{
			ex.printStackTrace();
			return null;
		}
	}
	private Target getTarget ( Address addr )
	{
		try
		{
			Target ret = new CommunityTarget();
			ret.setVersion(SnmpConstants.version2c);
			((CommunityTarget)ret).setCommunity(new OctetString("public"));
			ret.setAddress(addr);
			ret.setRetries(communicateRetry);
			ret.setTimeout(communicateTimeOut);
			
			return ret;
		} catch ( Exception ex )
		{
			ex.printStackTrace();
			return null;
		}
	}

	private PDU getPDU ( int PDUType, OID oid, Variable Packet )
	{
		PDU ret = new PDU();
		if ( Packet != null ) 
		{
			ret.add(new VariableBinding(oid, Packet));
		}
		else
		{
			ret.add(new VariableBinding(oid));
		}
		ret.setType(PDUType);
		return ret;
	}
	private PDU getPDU ( PDU src, int PDUType, OID oid, Variable Packet )
	{
		PDU ret = new PDU(  );
		ret.setType(PDUType);
		ret.setRequestID(src.getRequestID());
		if ( Packet != null ) 
		{
			ret.add(new VariableBinding(oid, Packet));
		}
		else
		{
			ret.add(new VariableBinding(oid));
		}
		return ret;		
	}
	
	// Public method **********************************************************************
	
	// Open port, can send
	public void Open()
	{
		try
		{
			trdPool = ThreadPool.create("SMP_LISTEN", listenThreadCount);
			disp = new MultiThreadedMessageDispatcher( trdPool, new MessageDispatcherImpl());
			transport = new DefaultUdpTransportMapping( (UdpAddress) GenericAddress.parse("udp:" + listenAddress.trim() + "/" + ((Integer)listenPort).toString()));
			
			core = new Snmp(disp, transport);
			core.getMessageDispatcher().addMessageProcessingModel(new MPv2c());

			transport.listen();
			portOpening = true;
			System.out.println("Port " + ((Integer)listenPort).toString() + " opened ... ...");
		} catch ( Exception ex )
		{
			ex.printStackTrace();
		}
	}
	// Close stop listen and port
	public void Close()
	{
		try
		{
			if ( this.isPortListening() ) { this.StopListen(); }
			transport.close();
			core.close();
			trdPool.cancel();
			
			transport = null;
			core = null;
			trdPool = null;
			disp = null;
			
			portOpening = false;
			System.out.println("Port " + ((Integer)listenPort).toString() + " closed ... ...");
		} catch ( Exception ex )
		{
			ex.printStackTrace();
		}
	}
	// Start listen port and receive packet
	public void StartListen()
	{
		try
		{
			if ( listener == null ) { listener = new ntcipListenerResponder(this); };
			core.addCommandResponder(listener);
			portListening = true;
			System.out.println("Port " + ((Integer)listenPort).toString() + " start listen ... ...");
		}catch ( Exception ex )
		{
			ex.printStackTrace();
		}
	}
	// Stop listen port
	public void StopListen()
	{
		try
		{
			core.removeCommandResponder(listener);
			listener = null;
			portListening = true;
			System.out.println("Port " + ((Integer)listenPort).toString() + " stoped listen");
		}catch ( Exception ex )
		{
			ex.printStackTrace();
		}
	}

	// Send one specify PDU packet to client prot
	public void sendA ( PDU packet, String addr, int Port )
	{
		try
		{
			Target tar = getTarget(addr, Port);
			if ( tar != null && packet != null )
			{
				System.out.println("Port " + ((Integer)listenPort).toString() + " send PDU to " + addr + "/" + ((Integer)Port).toString());
				core.send(packet, tar, null, null);
			}
		}catch ( Exception ex )
		{
			ex.printStackTrace();
		}
	}
	public void sendA ( PDU packet, Address addr )
	{
		try
		{
			Target tar = getTarget(addr);
			if ( tar != null && packet != null )
			{
				System.out.println("Port " + ((Integer)listenPort).toString() + " send PDU to " + addr.toString());
				core.send(packet, tar, null, null);
			}
		}catch ( Exception ex )
		{
			ex.printStackTrace();
		}
	}
	public ResponseEvent sendS ( PDU packet, String addr, int Port )
	{
		try
		{
			ResponseEvent ret = null;
			Target tar = getTarget(addr, Port);
			if ( tar != null && packet != null )
			{
				ret = core.send(packet, tar);
				System.out.println(ntcipCommunicateCore.AnalysisPDU(ret.getRequest()));
				System.out.println(ntcipCommunicateCore.AnalysisPDU(ret.getResponse()));
				System.out.println("=========================================================");
				return ret;
			}
			return null;
		}catch ( Exception ex )
		{
			ex.printStackTrace();
			return null;
		}
	}
	public ResponseEvent sendS ( PDU packet, Address addr )
	{
		try
		{
			ResponseEvent ret = null;
			
			Target tar = getTarget(addr);
			if ( tar != null && packet != null )
			{
				ret = core.send(packet, tar);
				System.out.println(ntcipCommunicateCore.AnalysisPDU(ret.getRequest()));
				System.out.println(ntcipCommunicateCore.AnalysisPDU(ret.getResponse()));
				return ret;
			}
			return null;
		}catch ( Exception ex )
		{
			ex.printStackTrace();
			return null;
		}
	}

	public void sendPDUA ( PDU packet, String addr, int Port )
	{
		try
		{
			Target tar = getTarget(addr, Port);
			if ( tar != null && packet != null )
			{
				System.out.println("Port " + ((Integer)listenPort).toString() + " send PDU to " + addr + "/" + ((Integer)Port).toString());
				core.send(packet, tar, null, null);
			}
		}catch ( Exception ex )
		{
			ex.printStackTrace();
		}
	}
	public void sendPDUA ( PDU packet, Address addr )
	{
		try
		{
			Target tar = getTarget(addr);
			if ( tar != null && packet != null )
			{
				System.out.println("Port " + ((Integer)listenPort).toString() + " send PDU to " + addr.toString());
				core.send(packet, tar, null, null);
			}
		}catch ( Exception ex )
		{
			ex.printStackTrace();
		}
	}
	public ResponseEvent sendPDUS ( PDU packet, String addr, int Port )
	{
		try
		{
			ResponseEvent ret = null;
			Target tar = getTarget(addr, Port);
			if ( tar != null && packet != null )
			{
				ret = core.send(packet, tar);
				System.out.println(ntcipCommunicateCore.AnalysisPDU(ret.getRequest()));
				System.out.println(ntcipCommunicateCore.AnalysisPDU(ret.getResponse()));
				System.out.println("=========================================================");
				return ret;
			}
			return null;
		}catch ( Exception ex )
		{
			ex.printStackTrace();
			return null;
		}
	}
	public ResponseEvent sendPDUS ( PDU packet, Address addr )
	{
		try
		{
			ResponseEvent ret = null;
			
			Target tar = getTarget(addr);
			if ( tar != null && packet != null )
			{
				ret = core.send(packet, tar);
				System.out.println(ntcipCommunicateCore.AnalysisPDU(ret.getRequest()));
				System.out.println(ntcipCommunicateCore.AnalysisPDU(ret.getResponse()));
				return ret;
			}
			return null;
		}catch ( Exception ex )
		{
			ex.printStackTrace();
			return null;
		}
	}
	
	
	
	public VariableBinding getValue( OID oid, smpSignal signal )
	{
		try
		{
			PDU pdu = getPDU( PDU.GET, oid, null );
			pdu.setMaxRepetitions(1);
			ResponseEvent ret = this.sendS(pdu, signal.getIP(), signal.getPort() );
			if ( ret != null && ret.getResponse() != null )
			{
				Vector<VariableBinding> bindings = (Vector<VariableBinding>) ret.getResponse().getVariableBindings();
				if ( bindings.size() > 0 )
				{
					return bindings.elementAt(0);
				}
			}
			return null;
		} catch ( Exception ex )
		{
			return null;
		}
	}
	
	public VariableBinding getNextValue( OID oid, smpSignal signal )
	{
		try
		{
			PDU pdu = getPDU( PDU.GETNEXT, oid, null );
			pdu.setMaxRepetitions(1);
			ResponseEvent ret = this.sendS(pdu, signal.getIP(), signal.getPort() );
			if ( ret != null && ret.getResponse() != null )
			{
				Vector<VariableBinding> bindings = (Vector<VariableBinding>) ret.getResponse().getVariableBindings();
				if ( bindings.size() > 0 )
				{
					return bindings.elementAt(0);
				}
			}
			return null;
		} catch ( Exception ex )
		{
			return null;
		}
	}
	
	public Vector<VariableBinding> getBULKValue ( OID oid, smpSignal signal, int MaxRepetitions )
	{
		try
		{
			PDU pdu = getPDU( PDU.GETBULK, oid, null );
			pdu.setMaxRepetitions(MaxRepetitions);
			ResponseEvent ret = this.sendS(pdu, signal.getIP(), signal.getPort() );
			if ( ret != null && ret.getResponse() != null )
			{
				return ((Vector<VariableBinding>) ret.getResponse().getVariableBindings());
			}
			return null;
		} catch ( Exception ex )
		{
			return null;
		}
	}
	

	public void setValue( OID oid, smpSignal signal, Variable data )
	{
		try
		{
			PDU pdu = getPDU( PDU.SET, oid, data );
			pdu.setMaxRepetitions(1);
			ResponseEvent ret = this.sendS(pdu, signal.getIP(), signal.getPort() );
			if ( ret != null && ret.getResponse() != null )
			{
				
			}
		} catch ( Exception ex )
		{
			
		}
	}

	public void SendResponse ( CommandResponderEvent e )
	{
		byte[] data = new byte[5];
		data[0] = (byte)0x01;
		data[1] = (byte)0x02;
		data[2] = (byte)0x03;
		data[3] = (byte)0x04;
		data[4] = (byte)0x05;
		
		try
		{
			Target tar = getTarget(e.getPeerAddress());
			core.send(getPDU(e.getPDU(), PDU.RESPONSE, new OID("1.1.1.1"), new OctetString( data ) ), tar);
			System.out.println("Responsed call, Request ID " + e.getPDU().getRequestID().toString() );
		}catch ( Exception ex )
		{
			ex.printStackTrace();
		}
	}
	

	public static String AnalysisPDU( PDU src ) 
	{
		if ( src != null )
		{
			try
			{
				String ret = "PDU : TYPE { " + src.getTypeString(src.getType()) + " } ";
				ret = ret + "ERROR { " + src.getErrorStatusText() + " } ";
				
				Vector<VariableBinding> bindings = (Vector<VariableBinding>) src.getVariableBindings();
				ret = ret + "BINDINGS { " + ((Integer)bindings.size()).toString() + " } Request ID { " + src.getRequestID().toString() + " } ";
				for ( int i = 0; i < bindings.size(); i++ )
				{
					ret = ret + '\n' + "    BINDING " + ((Integer)i).toString() + " : ";
					VariableBinding value = bindings.elementAt(i);
					ret = ret + "OID { " + value.getOid() + " } Value { " + value.getVariable() + " }";
				}
				
				return ret;
			}
			catch ( Exception ex )
			{
				ex.printStackTrace();
				return null;
			}
		}
		else
		{
			return "PDU is null";
		}
	}
	
	public void SendTestA(String ClientAddress, int Port ) throws InterruptedException
	{
		//byte a[] = new byte[] { 1,3,6,1,4,1,4,4,2,1,1,1,0 };

		PDU ret;
		ret = new PDU();
		ret.setType(PDU.GETBULK);
		ret.setMaxRepetitions(12);
		ret.add(new VariableBinding(new OID("1.3.6.1.4.1.1206.4.2.6.5.3.1"))); //".1.3.6.1.4.1.1206.4.2.1.1.1.0"
		
		while ( true )
		{
			Thread.sleep(200);
			ResponseEvent e = sendS(ret, ClientAddress, Port);
			
			if ( e != null && e.getResponse() != null )
			{
				Vector<VariableBinding> bindings = (Vector<VariableBinding>) e.getResponse().getVariableBindings();
				if ( bindings.size() > 0 )
				{
					VariableBinding value = bindings.elementAt(0);
					ret = new PDU();
					ret.setType(PDU.GETNEXT);
					ret.setMaxRepetitions(50);
					ret.add(new VariableBinding(value.getOid())); //".1.3.6.1.4.1.1206.4.2.1.1.1.0"
				}
				else
					break;

			}
			else
				break;
		}
	}
	
	
	
}

