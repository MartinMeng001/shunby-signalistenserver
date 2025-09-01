package communicate.sbCommand;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Vector;

import serverInfo.ServerInfo;

public class sbCommunicateCore4G extends Thread implements Runnable {
	private final int MAX_LENGTH = 1024;
	private final int PORT = 165;
	private final int REMPORT = 0;//ServerInfo.getServerFor4GPort();	//8126;
	private final String REMIP = "127.0.0.1";//ServerInfo.getServerFor4GIP();
	//private final int REMPORT = 8127;
	protected static int communicateTimeOut = 2000;
	private DatagramSocket datagramSocket;
	private int threadStatus=0;
	public int getThreadStatus() {
		return threadStatus;
	}
	//protected ReceiveBuffer rcvBuffer = new ReceiveBuffer();
	protected ReceiveBufferList rcvBuffer = new ReceiveBufferList();
	// basic function
	public sbCommunicateCore4G(){
		init();
	}
	// About connection
	public void init() {
		try {
			if(threadStatus==0) {
				datagramSocket = new DatagramSocket(PORT);
				System.out.println("udp Server Started!!");
				threadStatus=1;
			}
		}catch(Exception e) {
			e.printStackTrace();
			System.out.println("udp init error:" + e.toString());
		}
	}
	// send 
	public void response(DatagramPacket packet) throws Exception{
		datagramSocket.send(packet);
	}
	// receive
	public void receive(DatagramPacket packet) throws Exception{
		datagramSocket.receive(packet);
	}
	public void run() {
		try {
			if(threadStatus<1) {
				System.out.println("SBCommunicateCore4G don't init, don't run");
				return;
			}
			if(threadStatus>1) {
				System.out.println("SBCommunicateCore4G is running, don't start again");
				return;
			}
			threadStatus=2;
			while(true) {
				try {
					byte[] buffer = new byte[MAX_LENGTH];
					DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
					receive(packet);
					System.out.println("received data");
					check4GPackage(packet);
				}catch(Exception e) {
					e.printStackTrace();
					System.out.println("udp thread error:" + e.toString());
				}
			}
		} catch(Exception e) {
			e.printStackTrace();
			System.out.println("udp thread error:" + e.toString());
		}
		System.out.println("SBCommunicateCore4G Quit!!!!!!!!");
		threadStatus = 1;
	}	
	
	// interface for other application
	// add header for sending
	public byte[] SendWithHeader(byte[] data, String Address) throws Exception {
		byte[] ipbytes = InetAddress.getByName(Address).getAddress();
		byte[] sndbytes = new byte[ipbytes.length+data.length];//+Package;
		System.arraycopy(ipbytes, 0, sndbytes, 0, ipbytes.length);
		System.arraycopy(data, 0, sndbytes, ipbytes.length, data.length);
		System.out.println("send data length="+sndbytes.length);
		DatagramPacket sndPkg = null;
		try {
			sndPkg = new DatagramPacket(sndbytes, sndbytes.length, InetAddress.getByName(REMIP), REMPORT);//"127.0.0.1"
			//sndPkg = new DatagramPacket(sndbytes, sndbytes.length, InetAddress.getByName("192.168.2.167"), REMPORT);
			//response(sndPkg);
		}catch(Exception e) {
			System.out.println("SendWithHeader DatagramPacket Build Exception: "+e.toString());
		}
		try {
			/////DatagramPacket sndPkg = new DatagramPacket(sndbytes, sndbytes.length, InetAddress.getByName("127.0.0.1"), REMPORT);
			if(sndPkg==null) return null;
			response(sndPkg);
		}catch(Exception e) {
			System.out.println("SendWithHeader DatagramPacket Send Exception: "+e.toString());
		}
		long beginWait = System.currentTimeMillis();
		int timeout = 5000;	// wait 5s
		while(true){
			if((beginWait+timeout)<0) return null;
			if(System.currentTimeMillis() > (beginWait+timeout)){
				return null;
			}
			byte[] ret = rcvBuffer.getSignalUploadData(data[5], Address);
			if(ret != null){
				//System.out.print("Get Data()");
//				System.out.printf("Get Data(%02X)", data[5]);
//				//System.out.print( "4G command convert: { " );
//				for ( int i = 0 ; i < ret.length; i++ )
//				{
//					String dhs = "00" + Integer.toHexString(((int)ret[i] & 0xFF));
//					System.out.print( dhs.substring(dhs.length() - 2, dhs.length()).toUpperCase() + " ");
//				}
//				System.out.println(" } ");
				return ret;
			}
			Thread.sleep(10);
		}
	}
	public void Action01() throws Exception {
        byte[] cmdBuffer = new byte[4 + 6];
        cmdBuffer[0] = (byte) 0x53;
        cmdBuffer[1] = (byte) 0x42;
        cmdBuffer[2] = (byte) 0x44;
        cmdBuffer[3] = (byte) 0x5A;

        cmdBuffer[4] = (byte) 0x00;
        cmdBuffer[5] = (byte) 0x81;
        cmdBuffer[6] = (byte) 0x00;
        cmdBuffer[7] = (byte) 0x81;
        
        cmdBuffer[8] = (byte) 0xAA;
        cmdBuffer[9] = (byte) 0x55;
        SendWithHeader(cmdBuffer, "192.168.3.102");
	}
	public void Action02() throws Exception {
        byte[] cmdBuffer = new byte[4 + 6];
        cmdBuffer[0] = (byte) 0x53;
        cmdBuffer[1] = (byte) 0x42;
        cmdBuffer[2] = (byte) 0x44;
        cmdBuffer[3] = (byte) 0x5A;

        cmdBuffer[4] = (byte) 0x00;
        cmdBuffer[5] = (byte) 0x88;
        cmdBuffer[6] = (byte) 0x00;
        cmdBuffer[7] = (byte) 0x88;
        
        cmdBuffer[8] = (byte) 0xAA;
        cmdBuffer[9] = (byte) 0x55;
        SendWithHeader(cmdBuffer, "192.168.3.102");
	}
	// remove header for receiving
	protected void ProcessingRcvData(byte[] data) {
		
	}
	private DatagramPacket check4GPackage(DatagramPacket origpacket) {
		DatagramPacket retdata=null;
		if(origpacket.getData()[0]==0x21) {
            // get Remote IP 4 byte
            String remoteip=Integer.valueOf(origpacket.getData()[5]&0x0FF).toString()+"."+
                    Integer.valueOf(origpacket.getData()[6]&0x0FF).toString()+"."+
                    Integer.valueOf(origpacket.getData()[7]&0x0FF).toString()+"."+
                    Integer.valueOf(origpacket.getData()[8]&0x0FF).toString();  
            //System.out.println("========4G flow remoteip platform=" + remoteip);
            String sigidISlocalip=Integer.valueOf(origpacket.getData()[1]&0x0FF).toString()+"."+
                    Integer.valueOf(origpacket.getData()[2]&0x0FF).toString()+"."+
                    Integer.valueOf(origpacket.getData()[3]&0x0FF).toString()+"."+
                    Integer.valueOf(origpacket.getData()[4]&0x0FF).toString();
            // get ip by signal id
            byte type=origpacket.getData()[9];
            String ip="";
            //System.out.println("========4G flow check type="+type);
            if(type==3){      // 5U protocol data, sigid is localip
            	byte[] datatemp = new byte[origpacket.getLength()-10];
            	System.arraycopy(origpacket.getData(), 10, datatemp, 0, datatemp.length);
				if(rcvBuffer.setSignlUploadData(datatemp, datatemp.length, sigidISlocalip)==1)
				{
					//if ( ownCommunicateCore.debugOutput ) 
//					{
//						System.out.print( "4G command convert: { " );
//						for ( int i = 0 ; i < datatemp.length; i++ )
//						{
//							String dhs = "00" + Integer.toHexString(((int)datatemp[i] & 0xFF));
//							System.out.print( dhs.substring(dhs.length() - 2, dhs.length()).toUpperCase() + " ");
//						}
//						System.out.println(" } ");
//						
//					}
					//SocketAddress sockAddress = new SocketAddress();
					
					retdata=new DatagramPacket(datatemp, datatemp.length, origpacket.getSocketAddress());
				}
            }
		}
		if(retdata==null)return origpacket;
		return retdata;
	}

	public class ReceivePackage{
		public long rcvTime;
		public String iprem;
		public byte[] rcvData;
	}
	public class ReceiveBufferList{
		protected ArrayList<ReceivePackage> buffer = new ArrayList<>();
		protected int bufferSize=1000;
		protected void DebugInfo(byte[] info, String title) {
			System.out.print( title + "4G Datapakcet: { " );
			for ( int i = 0 ; i < info.length; i++ )
			{
				String dhs = "00" + Integer.toHexString(((int)info[i] & 0xFF));
				System.out.print( dhs.substring(dhs.length() - 2, dhs.length()).toUpperCase() + " ");
			}
			System.out.println(" } ");
		}
		public synchronized byte[] getSignalUploadData(Byte Command, String ipreq){
			ClearTimeOutPackage();
			byte[] ret = null;
			if(buffer.size()>0){
				if(Command == null){
					System.out.println("##Error position");
					ret = new byte[buffer.get(0).rcvData.length];
					System.arraycopy(buffer.get(0).rcvData, 0, ret, 0, ret.length);
					//ret = buffer.elementAt(0).rcvData;
					buffer.remove(0);
				}else{
					Vector<ReceivePackage> datavalid = checkValidDataPacket(Command, ipreq);
					if(datavalid.size()>0) {
						ret = convertDataPacket(datavalid);
					}
				}
			}
			return ret;
		}
		protected Vector<ReceivePackage> checkValidDataPacket(Byte Command, String ipreq){
			Vector<ReceivePackage> ret = new Vector<ReceivePackage>();
			boolean beResult = false;

			for(int i=0;i<buffer.size();i++){
				if(buffer.get(i).rcvData[0]==Command && ipreq.equals(buffer.get(i).iprem)){
//					ReceivePackage item = new ReceivePackage();
//					item.iprem = buffer.get(i).iprem;
//					item.rcvTime = buffer.get(i).rcvTime;
//					item.rcvData = new byte[buffer.get(i).rcvData.length];
//					System.arraycopy(buffer.get(i).rcvData, 0, item.rcvData, 0, item.rcvData.length);
					ReceivePackage item = buffer.get(i);
					ret.add(item);
					int datasize = buffer.get(i).rcvData.length;
					//DebugInfo(buffer.get(i).rcvData, buffer.get(i).iprem);
					if(buffer.get(i).rcvData[datasize-2]==(byte)0xAA && buffer.get(i).rcvData[datasize-1]==(byte)0x55) {
						System.out.println("checkValidDataPacket successful");
						beResult = true;
						break;
					}
				}
			}
			if(beResult == false) ret.clear();
			return ret;
		}
		protected synchronized byte[] convertDataPacket(Vector<ReceivePackage> datavalid) {
			int totalsize=0;
			for(int i=0;i<datavalid.size();i++) {
				totalsize+=datavalid.get(i).rcvData.length;
			}
			byte[] ret = new byte[totalsize + 3];
			ret[0]=(byte)0xFA; ret[1]=(byte)0x01; ret[2]=(byte)0x01;
			int offset=0;
			for(int i=0;i<datavalid.size();i++) {
				int size = datavalid.get(i).rcvData.length;			
				for(int j=0;j<size;j++)ret[j+offset+3]=datavalid.get( i ).rcvData[j];
				offset+=size;
			}
			//DebugInfo(ret, "convertDataPacket ");
			//System.out.println("total buffer size="+buffer.size()+" removed items="+datavalid.size());
			for(int i=0;i<datavalid.size();i++) {
				buffer.remove(datavalid.get(i));
			}
			//System.out.println("total buffer size after removed="+buffer.size());
			return ret;
		}
		
		public synchronized int setSignlUploadData(byte[] item, int ValidLen, String remip){
			if ( ( ( item[0] & 0xFF ) == 0xA0 ) || ( ( item[0] & 0xFF ) == 0x9E ) || ( ( item[0] & 0xFF ) == 0xF1 ) ) {
				//故障上传 或者  //流量上传
				System.out.println("Trouble Occurred");
				byte[] tempitem=new byte[item.length+3];
				System.arraycopy(item, 0, tempitem, 3, item.length);
				//OnReceiveNewPacket( tempitem );
				return 0;
			} else {
				ByteArrayOutputStream bao = new ByteArrayOutputStream();
				for ( int i = 0; i < ValidLen; i++ ) {
					bao.write( item[i] );
				}
				ReceivePackage pkg = new ReceivePackage();
				pkg.rcvTime = System.currentTimeMillis();
				pkg.rcvData = bao.toByteArray();
				pkg.iprem = remip;
				buffer.add( pkg );
				notify();
				ClearTimeOutPackage();
			}
			return 1;
		}
		public synchronized void Clear(){
			buffer.clear();
		}
		
		
		protected synchronized void ClearTimeOutPackage(){
			long currTime = System.currentTimeMillis();
			int idx = 0;
			while ( idx < buffer.size() ) {
				if ( ( currTime - buffer.get( idx ).rcvTime ) > ( communicateTimeOut * 2 ) ) {
					buffer.remove( idx );
				} else {
					idx++;
				}
			}
		}
	}
	public class ReceiveBuffer{
		protected Vector<ReceivePackage> buffer = new Vector<ReceivePackage>();
		protected int bufferSize = 1000;
		protected void DebugInfo(byte[] info, String title) {
				System.out.print( title + "4G Datapakcet: { " );
				for ( int i = 0 ; i < info.length; i++ )
				{
					String dhs = "00" + Integer.toHexString(((int)info[i] & 0xFF));
					System.out.print( dhs.substring(dhs.length() - 2, dhs.length()).toUpperCase() + " ");
				}
				System.out.println(" } ");
		}
		public synchronized byte[] getSignalUploadData2(Byte Command, String ipreq){
			ClearTimeOutPackage();
			byte[] ret = null;
			if(buffer.size()>0){
				if(Command == null){
					ret = buffer.elementAt(0).rcvData;
					buffer.remove(0);
				}else{
					String dhs = "00" + Integer.toHexString(((int)Command & 0xFF));
					System.out.println("getSignalUploadData2 try to found command: " + dhs.toUpperCase());
					for(int i=0;i<buffer.size();i++){
						if(buffer.elementAt(i).rcvData[0]==Command && ipreq.equals(buffer.elementAt(i).iprem)){
							String dhs1 = "00" + Integer.toHexString(((int)buffer.elementAt(i).rcvData[0] & 0xFF));
							System.out.println("found command: " + dhs1.toUpperCase());
							ret=new byte[buffer.elementAt( i ).rcvData.length+3];
							ret[0]=(byte)0xFA; ret[1]=(byte)0x01; ret[2]=(byte)0x01;
							for(int j=0;j<buffer.elementAt( i ).rcvData.length;j++)ret[j+3]=buffer.elementAt( i ).rcvData[j];
							buffer.remove( i );
							break;
						}
					}
				}
			}
			return ret;
		}
		public synchronized byte[] getSignalUploadData(Byte Command, String ipreq){
			ClearTimeOutPackage();
			byte[] ret = null;
			if(buffer.size()>0){
				if(Command == null){
					ret = new byte[buffer.elementAt(0).rcvData.length];
					System.arraycopy(buffer.elementAt(0).rcvData, 0, ret, 0, ret.length);
					//ret = buffer.elementAt(0).rcvData;
					buffer.remove(0);
				}else{
					Vector<ReceivePackage> datavalid = checkValidDataPacket(Command, ipreq);
					if(datavalid.size()>0) {
						ret = convertDataPacket(datavalid);
					}
				}
			}
			return ret;
		}
		protected Vector<ReceivePackage> checkValidDataPacket(Byte Command, String ipreq){
			Vector<ReceivePackage> ret = new Vector<ReceivePackage>();
			boolean beResult = false;
			
			String dhs = "00" + Integer.toHexString(((int)Command & 0xFF));
			System.out.println("getSignalUploadData2 try to found command: " + dhs.toUpperCase());
			
			
			for(int i=0;i<buffer.size();i++){
				if(buffer.elementAt(i).rcvData[0]==Command && ipreq.equals(buffer.elementAt(i).iprem)){
					ret.add(buffer.get(i));
					int datasize = buffer.elementAt(i).rcvData.length;
					DebugInfo(buffer.elementAt(i).rcvData, buffer.elementAt(i).iprem);
					if(buffer.elementAt(i).rcvData[datasize-2]==(byte)0xAA && buffer.elementAt(i).rcvData[datasize-1]==(byte)0x55) {
						System.out.println("checkValidDataPacket successful");
						beResult = true;
						break;
					}
				}
			}
			if(beResult == false) ret.clear();
			return ret;
		}
		protected byte[] convertDataPacket(Vector<ReceivePackage> datavalid) {
			int totalsize=0;
			for(int i=0;i<datavalid.size();i++) {
				totalsize+=datavalid.get(i).rcvData.length;
			}
			byte[] ret = new byte[totalsize + 3];
			ret[0]=(byte)0xFA; ret[1]=(byte)0x01; ret[2]=(byte)0x01;
			int offset=0;
			for(int i=0;i<datavalid.size();i++) {
				int size = datavalid.get(i).rcvData.length;			
				for(int j=0;j<size;j++)ret[j+offset+3]=datavalid.elementAt( i ).rcvData[j];
				offset+=size;
			}
			System.out.println("total buffer size="+buffer.size()+" removed items="+datavalid.size());
			for(int i=0;i<datavalid.size();i++) {
				buffer.remove(datavalid.get(i));
			}
			System.out.println("total buffer size after removed="+buffer.size());
			return ret;
		}
		public synchronized int setSignlUploadData(byte[] item, int ValidLen, String remip){
			if ( ( ( item[0] & 0xFF ) == 0xA0 ) || ( ( item[0] & 0xFF ) == 0x9E ) || ( ( item[0] & 0xFF ) == 0xF1 ) ) {
				//故障上传 或者  //流量上传
				System.out.println("Trouble Occurred");
				byte[] tempitem=new byte[item.length+3];
				System.arraycopy(item, 0, tempitem, 3, item.length);
				//OnReceiveNewPacket( tempitem );
				return 0;
			} else {
				ByteArrayOutputStream bao = new ByteArrayOutputStream();
				for ( int i = 0; i < ValidLen; i++ ) {
					bao.write( item[i] );
				}
				ReceivePackage pkg = new ReceivePackage();
				pkg.rcvTime = System.currentTimeMillis();
				pkg.rcvData = bao.toByteArray();
				pkg.iprem = remip;
				buffer.add( pkg );
				notify();
				ClearTimeOutPackage();
			}
			return 1;
		}
		public synchronized void Clear(){
			buffer.clear();
		}
		protected synchronized void ClearTimeOutPackage(){
			long currTime = System.currentTimeMillis();
			int idx = 0;
			while ( idx < buffer.size() ) {
				if ( ( currTime - buffer.elementAt( idx ).rcvTime ) > ( communicateTimeOut * 2 ) ) {
					buffer.remove( idx );
				} else {
					idx++;
				}
			}
		}
	}
//	public static void main(String[] args) {
//		System.out.println("UDP Thread Testing V1 begin");
//		UdpTunnel4G udpTunnel4G=new UdpTunnel4G();
//		Thread udpthread = new Thread(udpTunnel4G);
//		
//		udpthread.start();
//		while(true) {
//			char i=0;
//			System.out.println("Input a number:");
//			try {
//				i = (char)System.in.read();
//			} catch (IOException e1) {
//				// TODO Auto-generated catch block
//				e1.printStackTrace();
//			}
//			System.out.println("get Input = "+i);
//			if(i=='1') {
//				try {
//					System.out.println("run Action 1 ");
//					udpTunnel4G.Action01();
//				} catch (Exception e) {
//					// TODO Auto-generated catch block
//					e.printStackTrace();
//				}
//			}
//			if(i=='2') {
//				try {
//					System.out.println("run Action 2 ");
//					udpTunnel4G.Action02();
//				} catch (Exception e) {
//					// TODO Auto-generated catch block
//					e.printStackTrace();
//				}
//			}
//		}
//	}
}
