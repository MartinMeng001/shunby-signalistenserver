/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package communicate.sbCommand;

import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.util.Vector;

/**
 *
 * @author Martin Meng
 */
public class sbCommunicateCoreWithServer {
    public static boolean debugOutput = true;
    public static int justAllowOneConnection=0;
    
    public static void DebugOutput( String msg ) {
            if ( sbCommunicateCoreWithServer.debugOutput ) {
                    System.out.println( msg );
            }
    }
    // Convert a byte data to HEX display format string
    public static String GetHexString( byte Src ) {
            String dhs = "00" + Integer.toHexString( ( Src & 0xFF ) );
            return dhs.substring( dhs.length() - 2, dhs.length() ).toUpperCase() + " ";
    }

    public static String GetHexString( byte[] buffer, int len ) {
            String ret = "";
            for ( int i = 0; i < len; i++ ) {
                    ret = ret + GetHexString( buffer[i] );
            }
            return ret;
    }    
    // Output a buffer data to system console
    public static void PrintHex( byte[] buffer, int len ) {
            for ( int i = 0; i < len; i++ ) {
                    System.out.print( GetHexString( buffer[i] ) );
            }
            System.out.println();
    }
    // Insert specify length byte data to Vector buffer
    public static void InsertBuffer( Vector<Byte> target, byte[] src, int len ) {
            if ( src.length >= len ) {
                    for ( int i = 0; i < len; i++ ) {
                            target.add( src[i] );
                    }
            }
    }    
    // Public property **********************************************************************
    public static Socket core = null;
    protected static DataInputStream dis = null;
    protected static DataOutputStream dos = null;
    protected static InetSocketAddress localAddress = null;
    protected static InetSocketAddress remoteAddress = null;
    protected static ReceiveBuffer rcvBuffer = null; //new sbCommunicateCoreWithServer.ReceiveBuffer();
    protected static int rcvScanInterval = 100;
    public static sbDataReceiver sbReceiver = null;
    protected static int listenThreadCount = 1;
    protected static int portBufferSize = 1024;
    protected static int communicateTimeOut = 2000;
    protected static int connectionTimeOut = 2000;
    protected static int communicateRetry = 0;
    protected static int communicateRcvRetry = 3;
    protected static String localAddressStr="";
    public sbCommunicateCoreWithServer( String LocalAddress, int LocalPort, String RemoteAddress, int RemotePort ) {
        if(LocalAddress.length()==0)localAddressStr="127.0.0.1";
        else localAddressStr=LocalAddress;
            localAddress = new InetSocketAddress( LocalAddress, LocalPort );
            remoteAddress = new InetSocketAddress( RemoteAddress, RemotePort );
            rcvBuffer = new ReceiveBuffer();
            ConnectionSignal(this);
    }
    public void initDataReceiver(){
        if(sbReceiver==null){
            sbReceiver=new sbDataReceiver();
        }
    }
    //public synchronized void ConnectionSignal() {
    public static void ConnectionSignal(sbCommunicateCoreWithServer objserver) {
//            if ( this.core != null ) {
//                    System.out.println("server existed, don't rebuild");
//                    return;
//            }
            objserver.initDataReceiver();
            if ( justAllowOneConnection == 1 ) {
                    System.out.println("server existed, don't rebuild");
                    return;
            }
            try {
                System.out.println("build SErver");
                    core = new Socket();
                    core.connect( remoteAddress, connectionTimeOut );						
                    dis = new DataInputStream( core.getInputStream() );
                    dos = new DataOutputStream( core.getOutputStream() );
                    DebugOutput( "4G Server connected ... " );
                    Open();
            } catch ( Exception ex ) {
                    DebugOutput( "Exception:"+ex.getMessage() );
                    //throws ex;
            }
    }
    // Create socket but don't connect, call by external
    public static void Open() {
            // Only start thread
            if ( sbReceiver != null ) {
                    try {
                            StartListen();
                            justAllowOneConnection=1;
                    } catch ( Exception ex ) {
                            DebugOutput( ex.getMessage() );
                    }
            }
    }

    // Close stop listen and port
    public static void Close() {
            // Stop thread
            if ( sbReceiver != null ) {
                    try {
                            StopListen();
                            DisconnectionSignal();
                            justAllowOneConnection=0;
                    } catch ( Exception ex ) {
                            ex.printStackTrace();
                    }
            }
    }
    // Start listen port and receive packet
    public static void StartListen() {
            if ( sbReceiver == null ) {
                    return;
            }
            try {
                    //sbReceiver = new sbDataReceiver();
                    sbReceiver.start();
            } catch ( Exception ex ) {
                    ex.printStackTrace();
            }
    }
    // Stop listen port
    public static void StopListen() {
            if ( sbReceiver == null ) {
                    return;
            }
            try {
                    sbReceiver.interrupt();//System.out.println("--------------Close - 12---------------");
                    sbReceiver = null;//System.out.println("--------------Close - 14---------------");
            } catch ( Exception ex ) {
                //System.out.println("--------------Close - 15---------------");
                
            }
    }

    // Send command and wait answer
    public static byte[] sendS( byte[] Package ) {
            return sendS( Package, true );
    }

    // Send command 
    public static synchronized byte[] sendS( byte[] Package, boolean WaitAnswer ) {
            try {
                    // Clear
                    if ( WaitAnswer ) {
                            rcvBuffer.Clear();
                    }
                    // Send
                    if ( ( isPortConnecting() ) && ( dos != null ) ) {
                            dos.write( Package );
                            System.out.print( "[ S ] " );
                            sbCommunicateCoreWithServer.PrintHex( Package, Package.length );
                    }
                    else {
                            System.out.println("4U connection is invalid");
                            return null;
                    }
                    // Receive
                    if ( WaitAnswer ) {
                            long beginWait = System.currentTimeMillis();
                            byte[] ret=null;
                            while ( true ) {
                                    if(beginWait+communicateTimeOut < 0) return null;
                                    if (  System.currentTimeMillis() > (communicateTimeOut+beginWait) ) {
                                            return ret;
                                    }
                                    ret = rcvBuffer.getResultData();
                                    if(ret[0]!=-10){
                                        return ret;
                                    }
//                                    if ( ret != null ) {
//                                            return ret;
//                                    }
                                    Thread.sleep( 10 );
                            }
                    } else {
                            return null;
                    }
                    } catch ( InterruptedException iex ) {
                            Thread.currentThread().interrupt();
                            return null;
                    } catch ( Exception ex ) {
                            return null;
                    }
    }

    //private Logger debugLog = Logger.getLogger("debugLog");
    public static synchronized void DisconnectionSignal(){
            if ( ( core == null ) || ( core.isClosed() ) ) {
                    return;
            }
            try {
                    DebugOutput("DisconnectionSignal : ");
                    if ( dis != null ) {
                            dis.close();//System.out.println("--------------Close - 24---------------");
                            dis = null;
                    }
                    if ( dos != null ) {
                            dos.close();//System.out.println("--------------Close - 25---------------");
                            dos = null;
                    }
                    if ( core != null && !core.isClosed() ) {
                            core.close();//System.out.println("--------------Close - 26---------------");
                    }
                    if ( core != null ) {
                            core = null;
                    }			
                    //debugLog.debug("断开操作后：dis="+dis+";dos="+dos+";core="+core+";");
                    DebugOutput( "Signal disconnected.");
            } catch ( Exception ex ) {
                    System.out.println("Disconnect Exception:"+ex.toString());
            }
    }
    public static int getCommunicateRetry() {
            return communicateRetry;
    }

    public static void setCommunicateRetry( int communicateRetry ) {
            communicateRetry = communicateRetry;
    }

    public static int getCommunicateTimeOut() {
            return communicateTimeOut;
    }

    public static void setCommunicateTimeOut( int communicateTimeOut ) {
            communicateTimeOut = communicateTimeOut;
    }

    public static String getLocalAddress() {
            return localAddress.getHostName();
    }
    public static void setLocalAddress(InetSocketAddress localAddress) {
            localAddress = localAddress;
    }
    public static int getLocalPort() {
            return localAddress.getPort();
    }

    public static String getRemoteAddress() {
            return remoteAddress.getHostName();
    }

    public static int getRemotePort() {
            return remoteAddress.getPort();
    }

    public static boolean isPortOpening() { //synchronized
            return sbReceiver != null;
    }

    public static boolean isPortConnecting() { //synchronized
            return ( core != null ) && core.isConnected();
    }
    public static void tryParse(byte[] recvdata){
        System.out.println("*********tryParse ");
        if(recvdata.length>4){
            if(recvdata[0]=='*'&&recvdata[1]=='#'&&recvdata[2]=='H'&&recvdata[3]=='>'){
                tryParseHex(recvdata);
            }else if(recvdata[0]=='*'&&recvdata[1]=='#'&&recvdata[2]=='A'&&recvdata[3]=='>'){
                System.out.println("*********tryParseAscii ");
                tryParseAscii(recvdata);
            }
        }
    }
    public static void tryParseHex(byte[] recvdata){

    }
    public static void tryParseAscii(byte[] recvdata){
        if(recvdata.length>=8){
            if(recvdata[4]=='I' && recvdata[5]=='P' &&recvdata[6]=='\r' &&recvdata[7]=='\n' ){
                System.out.println("*********get IP req, and try to send IP "+localAddressStr);
                String retdata=String.format("*#A>ip=%s\r\n", localAddressStr);
                sendS(retdata.getBytes(), false);
            }
        }
    }
    // Scan thread, check connection status && receive data package to rcvbuffer
    public class sbDataReceiver extends Thread {
        public sbDataReceiver() {
            //this.setDaemon( true );
        }
        @Override
        public void run() {
                DebugOutput( "Port receive thread started ... ..." );
                Vector<Byte> buffer = new Vector<>();
                byte[] rbuffer;
                while ( !Thread.currentThread().isInterrupted() ) {
                        try {
                                // Read data from port receive buffer
                                if ( isPortConnecting() && ( dis != null ) ) {
                                        rbuffer = new byte[ 1024 ];
                                        int len = dis.read( rbuffer );
                                        if ( len == -1 ) {
                                                // Remote disconnection, try to reconnection
                                                DebugOutput( "Remote disconnection" );
                                                throw new ConnectionException();
                                        } else if ( len != 0 ) {
                                                DebugOutput( "" );
                                                DebugOutput( "[ R ] " + GetHexString( rbuffer, len ) );
                                                
                                                // Received data
                                                //InsertBuffer( buffer, rbuffer, len );
                                                tryParse(rbuffer);
                                                rcvBuffer.setData2Buffer(rbuffer, len);
                                                // Debug                                           
                                        }
                                } else {
                                        throw new ConnectionException();
                                }
                                rbuffer = null;
                                // Sleep
                                Thread.sleep( rcvScanInterval );
                        } catch ( ConnectionException cex ) {
                                //try {
                                        // Connection exception
                                        if ( Thread.currentThread().isInterrupted() ) {
                                                break;
                                        }
                                        DisconnectionSignal();
//                                        DebugOutput("Disconnect, retry");
//                                        buffer.clear();
//                                        buffer = null;
//                                        buffer = new Vector<Byte>();
//                                        Thread.sleep(1000);
//                                        ConnectionSignal(this);
                                //} 
//                                catch (InterruptedException ex) {
//                                        rbuffer = null;
//                                        Thread.currentThread().interrupt();
//                                }
                        } catch ( InterruptedException ipEx ) {
                                // Thread terminated
                                rbuffer = null;
                                Thread.currentThread().interrupt();
                        } catch ( SocketTimeoutException te ) {
                                // Read data time out
                                rbuffer = null;
                        } catch ( SocketException se ) {
                                // Manual disconnection
                                DisconnectionSignal();
                        } catch ( Exception ex ) {
                                // Onknown exception
                                rbuffer = null;
                                DebugOutput( ex.getMessage() );
                        }
                }
                DebugOutput( "Port receive thread stoped." );
        }
    }
    // Received data package struct
    public class RecievePackage {
        public long rcvTime;
        public byte[] rcvData;
    }
    public class ReceiveBuffer {
            protected Vector<RecievePackage> buffer = new Vector<RecievePackage>();
            protected int bufferSize = 100;

            public synchronized byte[] getResultData(){
                ClearTimeOutPackage();
                //System.out.println("*^*^*^*^getResultDataSize="+buffer.size());
                byte[] ret={-10};
                int result=-10;
                if(buffer.size()>0){
                        for(int i=0;i<buffer.size();i++){
                                result = try2parseResult(buffer.elementAt( i ).rcvData);
                                if(result==-10)continue;
                                result-=0x30;
                                break;
                        }
                }
                ret[0]=(byte)result;
                return ret;
            }
            public synchronized void setData2Buffer(byte[] item, int validLen){
//                ByteArrayOutputStream bao = new ByteArrayOutputStream();
//                for ( int i = 0; i < validLen; i++ ) {
//                        bao.write( item[i] );
//                }
                RecievePackage pkg=new RecievePackage();
                pkg.rcvData=new byte[validLen];
                pkg.rcvTime = System.currentTimeMillis();
                System.arraycopy(item, 0, pkg.rcvData, 0, validLen);
                //pkg.rcvData = item;//bao.toByteArray();
                buffer.add( pkg );
                notify();

                ClearTimeOutPackage();
            }
            // ret=-10, error data item, ret=-2 no responce, ret=-1, no send command to signal, ret=0, send to signal without reply, ret=1 successful
            protected int try2parseResult(byte[] dataitem){
                    int ret=-10;
                    //System.out.println("*^*^*^*^try2parseResult="+dataitem);
                    if(dataitem.length>=10){
                            if(dataitem[0]=='*'&&dataitem[1]=='#'&&dataitem[2]=='A'&&dataitem[3]=='>'){
                                    if(dataitem[4]=='I'&&dataitem[5]=='S'){
                                            //System.out.println("*^*^*^*^found result="+dataitem);
                                            ret = dataitem[7];
                                    }
                            }
                    }
                    return ret;
            }
            
            public synchronized void Clear() {
                    buffer.clear();
            }

            protected synchronized void ClearTimeOutPackage() {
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
    public class ConnectionException extends Exception {
    }
}
