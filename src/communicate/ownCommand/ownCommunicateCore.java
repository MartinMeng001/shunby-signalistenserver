package communicate.ownCommand;

import Monitor.signalstatus;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Vector;


import communicate.ownCommand.ownCommandBase.ownCommandType;
import communicate.smpCommunicate.ownSignal;
import communicate.smpCommunicate.smpPortBufferItem;
//import sun.util.calendar.BaseCalendar.Date;
import communicate.CommunicateListenAction;
import communicate.Remote4GItem;
import communicate.Remote4GManager;

import java.net.DatagramPacket;

import com.smp.common.TimeHelper;

public class ownCommunicateCore {
	
	private static boolean debugOutput = false;
	private static boolean busyflag=false;
	// Static pool method, for get, remove smpCommunicateCore object in pool ****************
	// Pool object
	private static List<ownCommunicateCore> coreList = new ArrayList<ownCommunicateCore>();
	
	// Get core
	public static ownCommunicateCore getCore( String IPAddress, int Port )
	{
		for ( int i = 0; i < coreList.size(); i++ )
		{
			if ( ( coreList.get(i).getListenAddress().trim().equals( IPAddress.trim()) ) && ( coreList.get(i).getListenPort() == Port ) )
			{
				return coreList.get(i);
			}
		}
		ownCommunicateCore ret = new ownCommunicateCore( IPAddress, Port );
		coreList.add( ret );

		return ret;
	}
	// Remove core
	public static void RemoveCore( String IPAddress, int Port )
	{
		for ( int i = 0; i < coreList.size(); i++ )
		{
			if ( ( coreList.get(i).getListenAddress().trim().equals(IPAddress.trim()) ) && ( coreList.get(i).getListenPort() == Port ) )
			{
				coreList.remove(i);
			}
		}
	}
	
	// Public property **********************************************************************
	private String listenAddress = "localhost";
	private int listenPort = 161;
	private int listenThreadCount = 1;
	private int portBufferSize = 1024;
	private int communicateTimeOut = 500;
	private int communicateRetry = 3;
	private Vector<ownSignal> signalList = new Vector<ownSignal>();
	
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
		return !core.isClosed();
	}
	public boolean isPortListening() {
		return listener != null;
	}
	public String getListenAddress() {
		return listenAddress;
	}
	public void setListenAddress(String Address) {
		if ( Address.trim() != listenAddress.trim() )
		{
			boolean listen = isPortListening();
			try
			{
				if ( listen ){ this.StopListen(); }
				this.listenAddress = Address;
			} 
			finally
			{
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
			boolean listen = isPortListening();
			try
			{
				if ( listen ){ this.StopListen(); }
				
				this.listenPort = Port;
			} 
			finally
			{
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
			boolean listen = isPortListening();
			try
			{
				if ( listen ){ this.StopListen(); }
				
				this.listenThreadCount = ThreadCount;
			} 
			finally
			{
				if ( listen ) { this.StartListen(); }
			}
		}
	}
	public void addSignal( ownSignal signal )
	{
		if ( signalList == null ) signalList = new Vector<ownSignal>();
		signalList.add( signal );
	}
	public void removeSignal( ownSignal signal )
	{
		if ( signalList != null )
		{
			signalList.remove( signal );
		}
	}
	
	// Private variable field define **********************************************************************
	protected DatagramSocket core = null;
	protected ownListenerResponder listener = null;
	
	// Constructor **********************************************************************
	public ownCommunicateCore( ) throws Exception
	{
		throw new Exception( "SMPCommunicateCore can't be create, please use smpCommunicateCore.getCore method." );
	}
	protected ownCommunicateCore( String Address, int Port )
	{
		listenAddress = Address;
		listenPort = Port;
	}

//	// Open port, can send
	public void Open()
	{
		Remote4GManager.init();
		if ( ( core != null ) && isPortOpening() ) { return ; }
		try
		{
			core = new DatagramSocket(listenPort);
			core.setSoTimeout(communicateTimeOut);

			System.out.println("Port [ " + ((Integer)listenPort).toString() + " ] opened ... ...");
		} catch ( Exception ex )
		{
			System.out.println("Listen Exception: "+ex.toString());
			ex.printStackTrace();
		}
	}
	// Close stop listen and port
	public void Close()
	{
		if ( !isPortOpening() ) { return ; }
		try
		{
			if ( this.isPortListening() ) { this.StopListen(); }
			
			core.close();
			core = null;
			
			if ( ownCommunicateCore.debugOutput ) System.out.println("Port " + ((Integer)listenPort).toString() + " closed ... ...");
		} catch ( Exception ex )
		{
			ex.printStackTrace();
		}
	}
	// Start listen port and receive packet
	public void StartListen()
	{
		if ( listener != null ) { return; }
		try
		{
			listener = new ownListenerResponder();
			listener.start();
		}catch ( Exception ex )
		{
			ex.printStackTrace();
		}
	}
	// Stop listen port
	public void StopListen()
	{
		if ( listener == null ) { return; }
		try
		{
			listener.interrupt();
			listener.join();
			listener = null;
		}catch ( Exception ex )
		{
			ex.printStackTrace();
		}
	}
	
	public DatagramPacket sendData2StatusServer ( byte[] Package, String Address, int Port )
	{
		if(busyflag==false) busyflag=true;
		else return null;
		sendS( Package, Address, Port, false );
		busyflag=false;
		return null;
	}
	public DatagramPacket sendS ( byte[] Package, String Address, int Port )
	{
		return sendS( Package, Address, Port, true );
	}
	public DatagramPacket sendS ( byte[] Package, String Address, int Port, boolean WaitAnswer ) 
	{
		try
		{
		//	if ( this.listener != null ) { this.listener.suspend(); }
			synchronized ( core )
			{
				DatagramPacket sndPkg = new DatagramPacket( Package, Package.length, InetAddress.getByName(Address), Port );
				core.send(sndPkg);
				if ( ownCommunicateCore.debugOutput ) 
				{
					System.out.print( "Send command: { " );
					for ( int i = 0 ; i < Package.length; i++ )
					{
						String dhs = "00" + Integer.toHexString(((int)Package[i] & 0xFF));
						System.out.print( dhs.substring(dhs.length() - 2, dhs.length()).toUpperCase() + " ");
					}
					System.out.println(" } ");
				}

				if ( WaitAnswer )
				{
					DatagramPacket rret = receiveS();
					if ( ownCommunicateCore.debugOutput ) { if ( rret != null ) System.out.println("From master"); };
					return rret;
				}
				else
					return null;
			}
		}
		catch ( Exception ex )
		{
			return null;
		}
		finally
		{
			if ( this.listener != null ) { this.listener.resume(); }
		}
	}
	
	public DatagramPacket receiveS()
	{
		try
		{
//			if ( this.listener != null ) { this.listener.suspend(); }
			synchronized ( core )
			{
				byte[] rcvBuffer = new byte[portBufferSize];
				DatagramPacket ret = new DatagramPacket( rcvBuffer, rcvBuffer.length );

				core.receive( ret );

				//if ( ownCommunicateCore.debugOutput ) 
				{
					if(ret.getAddress().getHostAddress().equals("37.91.14.106")||ret.getAddress().getHostAddress().equals("37.88.1.161")||ret.getAddress().getHostAddress().equals("192.168.0.7")) {
						System.out.print( "Receive Package: [ " + ret.getAddress().getHostAddress() + " ] [ " + ret.getPort() + " ] { " );
						for ( int i = 0 ; i < ret.getLength(); i++ )
						{
							String dhs = "00" + Integer.toHexString(((int)ret.getData()[i] & 0xFF));
							System.out.print( dhs.substring(dhs.length() - 2, dhs.length()).toUpperCase() + " ");
						}
						System.out.println(" } ");
					}
				}

				return ret;
			}
		}
		catch ( Exception ex )
		{
			return null;
		}
		finally
		{
			if ( this.listener != null ) { this.listener.resume(); }
		}
	}

	
	protected byte[] GetResultData ( DatagramPacket packet )
	{
		byte[] tmp = packet.getData();
		byte[] ret = new byte[packet.getLength()];
		for ( int i = 0; i < ret.length; i++ )
		{
			ret[i] = tmp[i];
		}
		return ret;
	}

	
	public class ownListenerResponder extends Thread {
		
		private int disableStatus=0;
		public ownListenerResponder()
		{
			
		}
		private String failedinfo="";
		private String successinfo="";
		private String repinfo4ip="";
		public String getTimeDataAsFmtSelf(String ip, String id, String data)
		{
			String header="###SHAMSG###\r\n001\r\n";
			System.out.println("IP="+ip+" id="+id);
			String body=ip+";"+id+";INFO-OK;TM"+data+";";
			return String.format("%s%05d\r\n%s;%s;%s;%s;", header, body.length(), body);
		}
		private int checkProbelmId(int id) {
			int ret=0;
			int[] findIds = {121, 126, 129, 130, 104, 105, 99, 138, 139, 141, 142, 148, 151, 189, 19, 2, 76, 3, 62, 14, 29, 8, 51, 87, 28, 34, 78, 24, 54, 43, 74};
			for(int i=0;i<findIds.length;i++) {
				if(id==findIds[i]) {
					ret=1;
					System.out.println("find id="+id);
					break;
				}
			}
			return ret;
		}

		// 处理接收到的包
		public void DisposeUpload( DatagramPacket data ) throws Exception{
			if(data!=null){
				if((data.getData()[0] & 0xFF ) == 0x06)	// 信号机自动上传
                {
					if ( ownCommunicateCore.debugOutput ) System.out.print("From port: [ " + ((Integer)listenPort).toString() + " ]  listen thread. Answer " );
                    // 获取上传的数据包
                    byte[] tmp = GetResultData( data );
                    String ip = data.getAddress().toString().substring(1);
                    int port = data.getPort(); 
                    ownCommandEntry packet = null;
                    // 发送响应信息
                    switch ( ( tmp[1] & 0xFF ) ){
                    case 0x06: { // 输出状态主动上传
                    	{
                    		ownCmdOutputStatus r = new ownCmdOutputStatus( ownCommandType.InitiativeUploadAnswer );
                    		ownOutputStatusEntry entry=new ownOutputStatusEntry( tmp );
                    		packet = entry;//new ownOutputStatusEntry( tmp );
                    		//r.response( ownCommunicateCore.this, ip, port );
                    		String id=CommunicateListenAction.GetIdByIp(ip);
                    		if(ip.length()>0){
                    			if(id.length()>0) {//; else id="0";// 没有正常id，不记录
	                    			String statusComm=entry.getDataAsFmtSelf(ip, id);
	                    			// 设置光纤在线离线状态
	                    			CommunicateListenAction.SetAnnuniatorStatus(Integer.parseInt(id), ip);
	                    			if(disableStatus==0){
	                    				ownCommunicateCore.this.sendData2StatusServer(statusComm.getBytes(), CommunicateListenAction.StatusServerIp, CommunicateListenAction.StatusServerPort);
	                                }else
	                                	disableStatus--;
                    			}
                    		}
                    		// 设置信号机的实时状态
                    		CommunicateListenAction.SetDataPacket(ip, tmp, 0x06);
                    	}
                    	break;
                    }
                    case 0x31:	// CountDown info
                    {
                    	CommunicateListenAction.SetDataPacket(ip, tmp, 0x31);
                    	if(tmp.length>4) {
                    		if((tmp[4]&0xFF) == 0x06) {
	                    		byte[] tmp2 = new byte[tmp.length-4];
	                   		 //byte[] orgdata=new byte[data.getLength()-10];
	                    		System.arraycopy(tmp, 4, tmp2, 0, tmp2.length);  
	                    		// 设置信号机的实时状态 -- 倒计时数据
	                    		CommunicateListenAction.SetDataPacket(ip, tmp2, 0x06);
                    		}
                    	}
                    	break;
                    }
                    case 0x12: { // 故障信息
                    	disableStatus=10;
                    	ownCmdFaultInfo r = new ownCmdFaultInfo( ownCommandType.InitiativeUploadAnswer );
                    	ownFaultInfoUploadEntry infoentry=new ownFaultInfoUploadEntry( tmp );
                    	packet = infoentry;//new ownFaultInfoUploadEntry( tmp );
                    	r.response( ownCommunicateCore.this, ip, port );
                    	String id=CommunicateListenAction.GetIdByIp(ip);
                    	if(id.length()>0){
                    		String statusComm2=infoentry.getDataAsFmtSelf(ip, id);
                    		if(statusComm2.length()>0)ownCommunicateCore.this.sendData2StatusServer(statusComm2.getBytes(), CommunicateListenAction.StatusServerIp, CommunicateListenAction.StatusServerPort);
                    		//CommunicateListenAction.SetAnnuniatorStatus(Integer.parseInt(id), ip);
                    		if(infoentry.isValidInfo()) {
                    			// 根据故障设置实时故障状态，用于mqtt上传，以及更新在线离线状态/光纤部分
                    			CommunicateListenAction.SetAnnuniatorTrouble(Integer.parseInt(id), ip, infoentry.GetFaultType(), infoentry.GetEventContent());
                    		}
                    	}
                    	// 保存故障状态到数据库
                    	if(infoentry.GetFlagType()==0)CommunicateListenAction.SetDataPacket(ip, tmp, 0x12);
                    	else {CommunicateListenAction.SetDataPacket(ip, tmp, 0x15);}
                    	break;
                    }
                    case 0x13: { // 检测数据
                    	ownCmdDetectionData r = new ownCmdDetectionData( ownCommandType.InitiativeUploadAnswer );
                    	packet = new ownDetectionDataUploadEntry( tmp );
                    	r.response( ownCommunicateCore.this, ip, port );
                    	String id=CommunicateListenAction.GetIdByIp(ip);
                    	if(id.length()>0){
                    		// 实时流量数据设置在线离线状态光纤部分
                    		CommunicateListenAction.SetAnnuniatorStatus(Integer.parseInt(id), ip);
                    	}
                    	// 保存流量数据到数据库
                    	CommunicateListenAction.SetDataPacket(ip, tmp, 0x13);
                    	break;
                    }
                    case 0x14: { // 排队长度
                    	ownCmdQueueLength r = new ownCmdQueueLength( ownCommandType.InitiativeUploadAnswer );
                    	packet = new ownQueueLengthUploadEntry( tmp );
                    	r.response( ownCommunicateCore.this, ip, port );
                    	String id=CommunicateListenAction.GetIdByIp(ip);
                    	if(id.length()>0){
                    		// 根据排队长度信息保存
                    		CommunicateListenAction.SetAnnuniatorStatus(Integer.parseInt(id), ip);
                    	}
                    	CommunicateListenAction.SetDataPacket(ip, tmp, 0x14);
                    	break;
                    }
                    case 0x47: {	// 自动上传手持遥控信息
            			ownHandControlInfo handControlInfo = new ownHandControlInfo(tmp);
            			CommunicateListenAction.saveRemoteControlInfo(ip, handControlInfo);
                    	break;
                    }
                    default: break;
                 }
                 if ( packet != null ){// Build packet
                	 smpPortBufferItem newPacket = new smpPortBufferItem();
                	 newPacket.SignalIPAddress = ip;
                	 newPacket.Port = port;
                	 newPacket.DataPacket = packet;
                	 // Put packcet to signal buffer 
                	 for ( int i = 0; i < signalList.size(); i++ ){
                		 if ( signalList.elementAt(i).getIP().equals(ip) ){
                			 signalList.elementAt(i).receiveBuffer.setSignalUploadData( newPacket );
                			 break;
            			 }
            		 }
            	 }
             }else if((data.getData()[0] & 0xFF ) == 0x05)	// Control//0x0A
        	 {
            	 String ip = data.getAddress().toString().substring(1);
            	 if(ip.equals(repinfo4ip)==true){
            		 byte[] tmp2 = data.getData();
            		 int status=(int)(tmp2[2] & 0xFF );
            		 switch ( ( tmp2[1] & 0xFF ) ){
            		 case 0x0A:	// Control
            			 if(status == 0x00)ownCommunicateCore.this.sendData2StatusServer(successinfo.getBytes(), CommunicateListenAction.StatusServerIp, CommunicateListenAction.StatusServerPort);
            			 else if(status == 0x01)ownCommunicateCore.this.sendData2StatusServer(failedinfo.getBytes(), CommunicateListenAction.StatusServerIp, CommunicateListenAction.StatusServerPort);
            			 else if(status == 0x02)ownCommunicateCore.this.sendData2StatusServer(failedinfo.getBytes(), CommunicateListenAction.StatusServerIp, CommunicateListenAction.StatusServerPort);
            			 else if(status == 0x03)ownCommunicateCore.this.sendData2StatusServer(failedinfo.getBytes(), CommunicateListenAction.StatusServerIp, CommunicateListenAction.StatusServerPort);
            			 break;
    				 case 34:	// PASS
    					 if(status == 0x00)ownCommunicateCore.this.sendData2StatusServer(successinfo.getBytes(), CommunicateListenAction.StatusServerIp, CommunicateListenAction.StatusServerPort);
    					 else if(status == 0x01)ownCommunicateCore.this.sendData2StatusServer(failedinfo.getBytes(), CommunicateListenAction.StatusServerIp, CommunicateListenAction.StatusServerPort);
    					 else if(status == 0x02)ownCommunicateCore.this.sendData2StatusServer(failedinfo.getBytes(), CommunicateListenAction.StatusServerIp, CommunicateListenAction.StatusServerPort);
    					 else if(status == 0x03)ownCommunicateCore.this.sendData2StatusServer(failedinfo.getBytes(), CommunicateListenAction.StatusServerIp, CommunicateListenAction.StatusServerPort);
    					 break;	
					 case 17:
						 int TimeIntervalInSeconds = ownCommandBase.byteArrayToInt( new byte[] {(byte)( tmp2[2]  ), (byte)( tmp2[3]  ), (byte)( tmp2[4]  ),(byte)( tmp2[5]  )});
						 SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
						 String str = format.format(TimeHelper.SignalDateEx(TimeIntervalInSeconds));
						 String id=CommunicateListenAction.GetIdByIp(ip);
						 String statusComm=getTimeDataAsFmtSelf(ip, id, str);
						 if(statusComm.length()>0)ownCommunicateCore.this.sendData2StatusServer(statusComm.getBytes(), CommunicateListenAction.StatusServerIp, CommunicateListenAction.StatusServerPort);
						 break;
					 }
        		 }
        	 }else if((data.getData()[0] & 0xFF ) == '#')	// Control protocol internal, #=0x23
    		 {
        		 byte[] tmp = data.getData();
        		 InternelControlProtoclData parseControl=new InternelControlProtoclData(tmp);
        		 if(parseControl.getStatus()==1){
        			 int Port=1111;
        			 String Address=parseControl.getSignalIp();
        			 failedinfo=parseControl.getNoDataAsFmtSelf();
        			 successinfo=parseControl.getOkDataAsFmtSelf();
        			 //repinfo4ip=//signalstatus.signalstatuslist
        			 byte[] Package=parseControl.getSignalPackage();
        			 if(parseControl.beServerInfo()==false)ownCommunicateCore.this.sendS(Package, Address, Port, false);
        			 else ownCommunicateCore.this.sendData2StatusServer(Package, CommunicateListenAction.StatusServerIp, CommunicateListenAction.StatusServerPort);
    			 }
    		 }else if((data.getData()[0]&0xFF)==0x21){       // for 4G
    			 int id=byteArrayToInt(new byte[]{data.getData()[4], data.getData()[3], data.getData()[2], data.getData()[1]});      // 4 bytes
    			 int port=1111;
    			 // get Remote IP 4 byte
    			 //Array<int> finddata=new Array<>(54,);
    			 //int ret = checkProbelmId(id);
    			 int besamed=0;
    			 //if(ret==1)System.out.println("sigid="+id+" b1="+data.getData()[1]+" b2="+data.getData()[2]+" b3="+data.getData()[3]+" b4="+data.getData()[4]);
    			 String remoteip=Integer.valueOf(data.getData()[5]&0x0FF).toString()+"."+
                                                Integer.valueOf(data.getData()[6]&0x0FF).toString()+"."+
                                                Integer.valueOf(data.getData()[7]&0x0FF).toString()+"."+
                                                Integer.valueOf(data.getData()[8]&0x0FF).toString();  //System.out.println("========4G flow remoteip=" + remoteip);
                 String sigidISlocalip=Integer.valueOf(data.getData()[1]&0x0FF).toString()+"."+
                                                Integer.valueOf(data.getData()[2]&0x0FF).toString()+"."+
                                                Integer.valueOf(data.getData()[3]&0x0FF).toString()+"."+
                                                Integer.valueOf(data.getData()[4]&0x0FF).toString();
                 // get ip by signal id
                 byte type=data.getData()[9];
                 String ip="";
                 if((type&0xE0)!=0) {
                	 if((type&0x80) != 0) {
                		 System.out.println("4G Alarm: All Powre Off restored, ip=" + remoteip);
                		 if((type&0x40) != 0) {
                			CommunicateListenAction.setPowerTrouble(remoteip, 3); 	// AC power restore
                		 }else if((type&0x20) != 0) {
                			 CommunicateListenAction.setPowerTrouble(remoteip, 2);	// power restore
                		 }	 
                	 }
                	 else if((type&0x40) != 0) {
                		 System.out.println("4G Alarm: AcPowreOff, ip=" + remoteip);
                		 CommunicateListenAction.setPowerTrouble(remoteip, 1);
                	 }else if((type&0x20) != 0) {
                		 System.out.println("4G Alarm: PowreOff, ip=" + remoteip);
                		 CommunicateListenAction.setPowerTrouble(remoteip, 0);
                	 }
                 }
                 else if((type&0xF0)==0x10){    // heart beat   	 XinZheng Scheme              	 
                	 System.out.println("4G heart beat, ip=" + remoteip);
                	 CommunicateListenAction.setAnnuniatorRemoteIp(remoteip, remoteip);

            	 }else if((type&0x0F)==1){      // 5U protocol data，XinZheng mode
            		 System.out.println("====****====4G ip (XinZheng)="+remoteip);
            		 if(data.getLength()<10) return;
            		 byte[] orgdata=new byte[data.getLength()-10];
            		 System.arraycopy(data.getData(), 10, orgdata, 0, orgdata.length);
            		 //System.out.println("========4G car data length="+orgdata.length);
            		 //ip=CommunicateListenAction.GetIpById(id);
            		 ip = remoteip;
            		 if(ip.equals(""))return;
            		 parse5UAutoUpload(orgdata, ip, port);
        		 }else if((type&0x0F)==2){      // 5U protocol data, sigid is localip
        			 //System.out.println("========4G id is localip="+sigidISlocalip);
        			 ip = sigidISlocalip;
        			 if(data.getLength()<28) return;
        			 byte[] orgdata=new byte[data.getLength()-10];
        			 System.arraycopy(data.getData(), 10, orgdata, 0, orgdata.length);
        			 if(sigidISlocalip.equals(""))return;
        			 // parse by 5U protocol
        			 parse5UAutoUpload(orgdata, sigidISlocalip, port);
    			 }
                 //if(ip!="" && besamed==0) {
	                 //System.out.println("set remote ip "+remoteip+" for "+ip);
	                 CommunicateListenAction.setAnnuniatorRemoteIp(ip, remoteip);
	                 //CommunicateListenAction.SetAnnuniatorStatusRemote(id, ip, remoteip);
                 //}
             }
		 }
	 }
                public int parse5UAutoUpload(byte[] dataarray, String ip, int port) throws Exception{
                        try{
                                ownCommandEntry packet = null;
                                switch ( ( dataarray[1] & 0xFF ) ){
                                case 0x06: { // 输出状态主动上传
                                        {
                                        ownCmdOutputStatus r = new ownCmdOutputStatus( ownCommandType.InitiativeUploadAnswer );
                                        ownOutputStatusEntry entry=new ownOutputStatusEntry( dataarray );
                                        packet = entry;//new ownOutputStatusEntry( tmp );
                                        //r.response( ownCommunicateCore.this, ip, port );
                                        String id=CommunicateListenAction.GetIdByIp(ip);
                                        if(ip.length()>0){
                                                if(id.length()>0); else id="0";
                                                String statusComm=entry.getDataAsFmtSelf(ip, id);
                                                //CommunicateListenAction.SetAnnuniatorStatus(Integer.parseInt(id), ip);
                                                if(disableStatus==0){
                                                        ownCommunicateCore.this.sendData2StatusServer(statusComm.getBytes(), CommunicateListenAction.StatusServerIp, CommunicateListenAction.StatusServerPort);
                                                }else
                                                        disableStatus--;

                                        }
                                        CommunicateListenAction.SetDataPacket(ip, dataarray, 0x06);
                                        }
                                        break;
                                }
                                case 0x31:	// CountDown info, don't use again
                                {
                                        CommunicateListenAction.SetDataPacket(ip, dataarray, 0x31);
                                    	if(dataarray.length>4) {
                                    		if((dataarray[4]&0xFF) == 0x06) {
                	                    		byte[] tmp2 = new byte[dataarray.length-4];
                	                   		 //byte[] orgdata=new byte[data.getLength()-10];
                	                    		System.arraycopy(dataarray, 4, tmp2, 0, tmp2.length);  
                	                    		CommunicateListenAction.SetDataPacket(ip, tmp2, 0x06);
                                    		}
                                    	}
                                        break;
                                }
                                case 0x12: { // 故障信息
                                        disableStatus=10;
                                        ownCmdFaultInfo r = new ownCmdFaultInfo( ownCommandType.InitiativeUploadAnswer );
                                        ownFaultInfoUploadEntry infoentry=new ownFaultInfoUploadEntry( dataarray );
                                        packet = infoentry;//new ownFaultInfoUploadEntry( tmp );
                                        //r.response( ownCommunicateCore.this, ip, port );
                                        String id=CommunicateListenAction.GetIdByIp(ip);
                                        if(id.length()>0){
                                                String statusComm2=infoentry.getDataAsFmtSelf(ip, id);
                                                if(statusComm2.length()>0)ownCommunicateCore.this.sendData2StatusServer(statusComm2.getBytes(), CommunicateListenAction.StatusServerIp, CommunicateListenAction.StatusServerPort);
                                                //CommunicateListenAction.SetAnnuniatorStatus(Integer.parseInt(id), ip);
                                                //CommunicateListenAction.SetAnnuniatorTrouble(Integer.parseInt(id), ip, infoentry.GetFaultType(), infoentry.GetEventContent());
                                        		if(infoentry.isValidInfo()) {
                                        			CommunicateListenAction.SetAnnuniatorTrouble(Integer.parseInt(id), ip, infoentry.GetFaultType(), infoentry.GetEventContent());
                                        		}
                                        }
                                        if(infoentry.GetFlagType()==0)CommunicateListenAction.SetDataPacket(ip, dataarray, 0x12);
                                        else {CommunicateListenAction.SetDataPacket(ip, dataarray, 0x15);}
                                        break;
                                }
                                case 0x13: { // 检测数据
                                        ownCmdDetectionData r = new ownCmdDetectionData( ownCommandType.InitiativeUploadAnswer ); //System.out.println("========car flow 01");
                                        packet = new ownDetectionDataUploadEntry( dataarray );//System.out.println("========car flow 02");
                                        //r.response( ownCommunicateCore.this, ip, port );
                                        CommunicateListenAction.SetDataPacket(ip, dataarray, 0x13);//System.out.println("========car flow 03");
                                        break;
                                }
                                case 0x14: { // 排队长度
                                        ownCmdQueueLength r = new ownCmdQueueLength( ownCommandType.InitiativeUploadAnswer );
                                        packet = new ownQueueLengthUploadEntry( dataarray );
                                        //r.response( ownCommunicateCore.this, ip, port );
                                        String id=CommunicateListenAction.GetIdByIp(ip);
                                        if(id.length()>0){
                                        	//CommunicateListenAction.SetAnnuniatorStatus(Integer.parseInt(id), ip);
                                        }
                                        CommunicateListenAction.SetDataPacket(ip, dataarray, 0x14);
                                        break;
                                    }
                                case 0x47:	{	// 自动上传手持遥控信息
                                	System.out.println("****#### receive Remote GuardInfo");
                        			ownHandControlInfo handControlInfo = new ownHandControlInfo(dataarray);
                        			CommunicateListenAction.saveRemoteControlInfo(ip, handControlInfo);
                                	break;
                                }
                                default: break;
                            }               
                        }catch(Exception e){
                                System.out.println(e.toString());
                        }
                        return 0;
                }
	// 将 byte 数组转化为 int 数据
	protected int byteArrayToInt( byte[] src ) 
	{
		int value= 0;
		byte[] b;
		b = new byte[src.length];
		for ( int i = 0 ; i < src.length; i++ )
		{
			b[src.length - i - 1] = src[i];
		}
		
		for ( int i = 0; i < b.length; i++ ) 
		{
			int shift = ( b.length - 1 - i ) * 8;
			value += ( b[i] & 0x000000FF ) << shift;
		}
		return value;
	}
                public void run() {
                        System.out.println("Port [ " + ((Integer)listenPort).toString() + " ] listen started");
                        //while ( !this.isInterrupted() ) {
                        while(true) {
                      //while ( !Thread.interrupted() ) {
                                try {
                                        // synchronized( ownCommunicateCore.this )
                                        {
                                                DisposeUpload( receiveS() ); 
                                        }
                                } catch (Exception e1) {
                                	System.out.println("Port [ " + ((Integer)listenPort).toString() + " ] listen Exception "+e1.toString());
                                    e1.printStackTrace();
                                }
                        }
                        //System.out.println("Port [ " + ((Integer)listenPort).toString() + " ] listen stoped");
                }
        }
}
