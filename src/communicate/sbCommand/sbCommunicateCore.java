package communicate.sbCommand;

import communicate.smpCommunicate.sbSignal;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.util.Vector;
import java.util.logging.Level;
import java.util.logging.Logger;

import serverInfo.ServerInfo;

public class sbCommunicateCore {

		public static boolean debugOutput = true;
		protected static byte[] packagePrefix = new byte[]{ ( byte ) 0xFA, ( byte ) 0x01, ( byte ) 0x01 };
		protected static byte[] packageSuffix = new byte[]{ ( byte ) 0xAA, ( byte ) 0x55 };

		public static void DebugOutput( String msg ) {
				if ( sbCommunicateCore.debugOutput ) {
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

		public static void PrintHex( byte[] buffer ) {
				for ( int i = 0; i < buffer.length; i++ ) {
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

		// Convert data from list to array
		public static byte[] VectorByteToByteArray( Vector<Byte> buffer ) {
				byte[] ret = null;
				if ( buffer != null ) {
						ret = new byte[ buffer.size() ];
						for ( int i = 0; i < buffer.size(); i++ ) {
								ret[i] = ( byte ) buffer.elementAt( i ).intValue();
						}
				}
				return ret;
		}

		// Compare specify flage from start index on buffer( List )
		public static boolean CompareByte( byte[] Flage, Vector<Byte> src, int startIndex ) {
				if ( ( src.size() - startIndex ) < Flage.length ) {
						return false;
				}

				for ( int i = 0; i < Flage.length; i++ ) {
						if ( Flage[i] != ( byte ) src.elementAt( startIndex + i ).intValue() ) {
								return false;
						}
				}
				return true;
		}

		// Split data packet from receive buffer
		public static void AnalysisResult( Vector<Byte> buffer, ReceiveBuffer rcvBuffer ) {
			//if(buffer.elementAt(0)==0xF0)AnalysisResult( buffer, packagePrefix, packageSuffix, rcvBuffer );
			//else 
			AnalysisResult( buffer, null, packageSuffix, rcvBuffer );
		}

		public static void AnalysisResult( Vector<Byte> buffer, byte[] cmdPrefix, byte[] cmdSuffix, ReceiveBuffer rcvBuffer ) {

				// Check src buffer is empty
				// 检查传入的数据缓存区是不是空的，是则直接退出
				if ( ( buffer == null ) || ( buffer.isEmpty() ) ) {
						return;
				}

				// Check package prefix and suffix
				// 检查是否指定了包头包尾，最少指定一个，可以2个都指定，
				// 都不指定则认为无法分割数据，清空缓存区并退出，此功能用于在最开始连接时清缓存区
				if ( ( cmdPrefix == null ) && ( cmdSuffix == null ) ) {
						// Have data and havn't prefix and suffix flage, clear
						buffer.clear();
						return;
				}

				// Init
				int idx = 0; // 游标指针
				int splitIdx = 0;  // 记录最后一个分割点
				int buffSize = buffer.size(); // 缓冲区大小
				int prefixIdx = ( cmdPrefix == null ? 0 : -1 );  // 记录包头的开始位置， 如果指定了包头，默认 -1 等待匹配，否则从第 0 个字节开始记录 Locate prefix start index, havn't prefix default 0 ( first byte )
				Vector<Byte> ret = new Vector<Byte>(); // 临时缓冲区，存放分析出来的数据包

				// Scan buffer
				while ( true ) {
						// Check length
						// 如果当前游标指针大于缓冲区长度，认为扫描完毕，退出扫描
						if ( idx >= buffer.size() ) {
								break;
						}

						// 判断剩余的数据是否够分析
						if ( prefixIdx == -1 ) { // current not found hard
								// 如果当前尚未匹配到包头，并且剩余的数据长度不够包头的长度，则认为无法分析出有效数据，退出
								// -1 表示肯定指定了包头，并且肯定没有匹配到第一个包头数据
								if ( ( buffSize - idx ) < cmdPrefix.length ) {
										break;  // Not found hard, and buffer len less than hard flage lenth
								}
						} else {// current already found hard
								// 如果当前已经找到包头或者说没有包头，而且剩余的数据长度不够包尾的长度，则认为无法分析出有效数据，退出
								// 注意加判包尾是否为空
								if ( ( cmdSuffix != null ) && ( ( buffSize - idx ) < cmdSuffix.length ) ) {
										break;  // Specify end, but buffer len less than end length
								}
						}

						// 检查完毕， 开始使用 包头 和包尾 对数据进行拆分
						// 包头和包尾独立进行
						// 这里有 种方法
						// 

						// Check cmdPrefix
						// 指定了包头的情况下检查包头
						if ( cmdPrefix != null ) {

								// 使用当前的游标索引值，在缓冲区中匹配包头数据
								if ( CompareByte( cmdPrefix, buffer, idx ) ) {

										// 如果找到了包头，开始以下工作

										if ( prefixIdx != -1 ) {
												// prefixIdx != -1 的情况表示：1、指定了包头，而且之前已经找到了；2、没指定包头（默认是 0 或者上次拆分点）
												if ( cmdSuffix == null ) {
														// Current already found prefix and Not suffix, data available
														// 如果没指定包尾，则表示是 单标志 拆分，已经拆出一个数据包

														// 添加一个数据包
														rcvBuffer.setSignalUploadData( VectorByteToByteArray( ret ), ret.size() );
														// 记录最后一个拆分点，注意这里因为是通过包头作为单节点拆分，所以拆分点记录开始位置，保持“包头 ..... .....” 的数据包格式
														splitIdx = idx;
												}
										}

										// 找到包头， 则建立（或者重新建立）数据包缓冲区
										ret = new Vector<Byte>();

										// 记录包头开始的位置，添加包头数据
										prefixIdx = idx;
										for ( int i = 0; i < cmdPrefix.length; i++ ) {
												ret.add( cmdPrefix[i] );
										}

										// 移动游标索引到下一个字节
										idx = idx + cmdPrefix.length;

										continue;
								}
						}

						// Check cmdSuffix
						// 指定了包尾的情况下检测包尾
						if ( cmdSuffix != null ) {

								// 使用当前的游标索引值，在缓冲区中匹配包头数据
								if ( CompareByte( cmdSuffix, buffer, idx ) ) {

										// 如果找到了包尾，开始以下工作

										if ( prefixIdx != -1 ) {
												// Current already found prefix and suffix, data available
												// prefixIdx != -1 的情况表示：1、指定了包头，而且之前已经找到了；2、没指定包头（默认是 0 或者上次拆分点）

												// 将包尾数据添加到数据包，保持 “..... ..... 包尾”的数据包格式
												for ( int i = 0; i < cmdSuffix.length; i++ ) {
														ret.add( cmdSuffix[i] );
												}

												// 添加一个数据包
												rcvBuffer.setSignalUploadData( VectorByteToByteArray( ret ), ret.size() );

												// 错误有可能在这里 *************************************************************************************************************************
												// 移动游标索引到下一个字节
												//idx = idx + cmdSuffix.length;
												// 原因：我想可能是因为这句话放到条件里边，当不满足条件时（首先匹配到了包尾，尚未找到包头，他们数据里根本就没有包头），  -- |
												// 则没有进入这个环节，所以 idx 始终不变。可以说原因是代码里约定的数据包格式和实际的数据包格式不符（咱们按照包头包尾的        |
												// 格式分析，实际数据没有包头，仅依靠 AA 55 的单标志进行分割）                                                                                           |
												// *********************************************************************************************************************************************   |
												//    |
												// 记录最后一个拆分点，注意这里因为是通过包尾作为单节点拆分，所以拆分点记录结束位置，保持“ ..... .....包尾” 的数据包格式   //    |
												//splitIdx = idx;                                                                                                                                                            //    |
										} 
										idx = idx + cmdSuffix.length;
										splitIdx = idx;                                                                                                                                                                                     //    |
										//    |
										// 找到包尾， 结束了当前的数据包缓冲区，开始新的数据包缓冲区                                                                                            //    |
										ret = new Vector<Byte>();                                                                                                                                              //    |
										// < ----
										// 重置包头开始位置，注意这里如果没有包头的情况设置成 -1 不会影响数据的采集，近作为一个识别标志使用
										prefixIdx = ( cmdPrefix != null ? -1 : idx );

										continue;
								}
						}

						ret.add( buffer.elementAt( idx ) );
						idx++;
				}

				for ( int i = 0; i < splitIdx; i++ ) {
						buffer.remove( 0 );
				}
		}
		// Public property **********************************************************************
		public Socket core = null;
		protected DataInputStream dis = null;
		protected DataOutputStream dos = null;
		protected InetSocketAddress localAddress = null;
		protected InetSocketAddress remoteAddress = null;
		protected ReceiveBuffer rcvBuffer = new ReceiveBuffer();
		protected int rcvScanInterval = 100;
		public sbDataReceiver sbReceiver = null;
		protected int listenThreadCount = 1;
		protected int portBufferSize = 1024;
		protected int communicateTimeOut = 2000;
		protected int connectionTimeOut = 2000;
		protected int communicateRetry = 0;
		protected int communicateRcvRetry = 3;
		//protected Vector<sbSignal> signalList = new Vector<sbSignal>();

		public int getCommunicateRetry() {
				return communicateRetry;
		}

		public void setCommunicateRetry( int communicateRetry ) {
				this.communicateRetry = communicateRetry;
		}

		public int getCommunicateTimeOut() {
				return communicateTimeOut;
		}

		public void setCommunicateTimeOut( int communicateTimeOut ) {
				this.communicateTimeOut = communicateTimeOut;
		}

		public String getLocalAddress() {
				return this.localAddress.getHostName();
		}
		public void setLocalAddress(InetSocketAddress localAddress) {
			this.localAddress = localAddress;
		}
		public int getLocalPort() {
				return this.localAddress.getPort();
		}
      
		public String getRemoteAddress() {
				return this.remoteAddress.getHostName();
		}

		public int getRemotePort() {
				return this.remoteAddress.getPort();
		}

		public boolean isPortOpening() { //synchronized
				return this.sbReceiver != null;
		}

		public boolean isPortConnecting() { //synchronized
				return ( core != null ) && core.isConnected();
		}

//		public  synchronized void addSignal( sbSignal signal ) {
//				if ( signalList == null ) {
//						signalList = new Vector<sbSignal>();
//				}
//				signalList.add( signal );
//		}
//
//		public synchronized void removeSignal( sbSignal signal ) {
//				if ( signalList != null ) {
//						signalList.remove( signal );
//				}
//		}

		// Constructor **********************************************************************
		public sbCommunicateCore() throws Exception {
				throw new Exception( "SBCommunicateCore can't be create, please use smpCommunicateCore.getCore method." );
		}

		public sbCommunicateCore( String LocalAddress, int LocalPort, String RemoteAddress, int RemotePort ) {
				this.localAddress = new InetSocketAddress( LocalAddress, LocalPort );
				this.remoteAddress = new InetSocketAddress( RemoteAddress, RemotePort );
                                                this.ConnectionSignal();
		}

		// Create socket but don't connect
		public void Open() {
				// Only start thread
				if ( this.sbReceiver == null ) {
						try {
								this.StartListen();
								//if ( ownCommunicateCore.debugOutput ) System.out.println("Port [ " + ((Integer)listenPort).toString() + " ] opened ... ...");
						} catch ( Exception ex ) {
								DebugOutput( ex.getMessage() );
						}
				}
		}

		// Close stop listen and port
		public void Close() {

				// Stop thread
				if ( this.sbReceiver != null ) {
						try {
                                                        //System.out.println("--------------Close - 11---------------");
								this.StopListen();
			//System.out.println("--------------Close - 22---------------");
										this.DisconnectionSignal();
			//System.out.println("--------------Close - 33---------------");
								//if ( ownCommunicateCore.debugOutput ) System.out.println("Port " + ((Integer)listenPort).toString() + " closed ... ...");
						} catch ( Exception ex ) {
								ex.printStackTrace();
						}
				}
		}

        public synchronized void ConnectionSignal() {
                if ( core != null ) {
                        DisconnectionSignal();
                }
                try {
                        core = new Socket();
                        core.connect( this.remoteAddress, connectionTimeOut );						
                        dis = new DataInputStream( core.getInputStream() );
                        dos = new DataOutputStream( core.getOutputStream() );
                        DebugOutput( "Signal connected ... " );
                } catch ( Exception ex ) {
                        DebugOutput( "Exception:"+ex.getMessage() );
                        //throws ex;
                }
        }
		//private Logger debugLog = Logger.getLogger("debugLog");
		public synchronized void DisconnectionSignal(){
				if ( ( core == null ) || ( core.isClosed() ) ) {
						return;
				}
                                                                                //System.out.println("--------------Close - 23---------------");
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

		// Start listen port and receive packet
		public void StartListen() {
				if ( this.sbReceiver != null ) {
						return;
				}
				try {
						this.sbReceiver = new sbDataReceiver();
						this.sbReceiver.start();
				} catch ( Exception ex ) {
						ex.printStackTrace();
				}
		}

		// Stop listen port
		public void StopListen() {
				if ( this.sbReceiver == null ) {
						return;
				}
				try {
						this.sbReceiver.interrupt();//System.out.println("--------------Close - 12---------------");
						//this.sbReceiver.join();System.out.println("--------------Close - 13---------------");
						this.sbReceiver = null;//System.out.println("--------------Close - 14---------------");
				} catch ( Exception ex ) {
						ex.printStackTrace();//System.out.println("--------------Close - 15---------------");
				}
		}

		// Send command and wait answer
		public byte[] sendS( byte[] Package ) {
				return sendS( Package, true );
		}

        // Send command 
        public synchronized byte[] sendS( byte[] Package, boolean WaitAnswer ) {
                try {
                        // Clear
                        if ( WaitAnswer ) {
                                this.rcvBuffer.Clear();
                        }
                        // Send
                        if ( ( isPortConnecting() ) && ( dos != null ) ) {
                                dos.write( Package );
                                System.out.print( "[ S ] " );
                                sbCommunicateCore.PrintHex( Package, Package.length );
                        }
                        else {
                                System.out.println("4U connection is invalid");
                                return null;
                        }
                        // Receive
                        if ( WaitAnswer ) {
                            long beginWait = System.currentTimeMillis();

                            while ( true ) {
                                if(beginWait+communicateTimeOut < 0) return null;
                                if (  System.currentTimeMillis() > (communicateTimeOut+beginWait) ) {
                                        return null;
                                }

                                byte[] ret = rcvBuffer.getSignalUploadData( Package[5] );
                                if ( ret != null ) {
                                    System.out.print( "[ R ] " );
                                    sbCommunicateCore.PrintHex( ret, ret.length );
                                        return ret;
                                }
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

        // Scan thread, check connection status && receive data package to rcvbuffer
        public class sbDataReceiver extends Thread {
            public sbDataReceiver() {
                    //this.setDaemon( true );
            }
            @Override
            public void run() {
            	DebugOutput( "Port receive thread started ... ..." );
            	Vector<Byte> buffer = new Vector<Byte>();
            	byte[] rbuffer;
            	//while ( !Thread.currentThread().isInterrupted() ) {
            	while(true) {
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
            					//DebugOutput( "" );
            					//DebugOutput( "[ R ] " + GetHexString( rbuffer, len ) );
            					// Received data
            					InsertBuffer( buffer, rbuffer, len );
            					// Debug
//            					DebugOutput( "[ Receive Buffer _____________________________________________]" );
//            					String tmp = "";
//            					for ( int i = 0; i < buffer.size(); i++ ) {
//            						tmp = tmp + GetHexString( buffer.elementAt( i ) );
//            					}
//            					DebugOutput( "    [ " + tmp + " ]" );
            					// Analysis
//            					if(((byte)(rbuffer[0]&0xFF)==(byte)0xF0) || ((byte)(rbuffer[0]&0xFF)==(byte)0xF1) || ((byte)(rbuffer[0]&0xFF)==(byte)0x9E)) {
//            						System.out.print("- ");
//            					}
//            					else 
            					AnalysisResult( buffer, rcvBuffer );
            					DebugOutput( "[ Package Buffer _____________________________________________]" );
            					for ( int i = 0; i < rcvBuffer.buffer.size(); i++ ) {
            						DebugOutput( "    [ P" + i + " ] " + GetHexString( rcvBuffer.buffer.elementAt( i ).rcvData, rcvBuffer.buffer.elementAt( i ).rcvData.length ) );
            					}			
            				}
            			} else {
            				throw new ConnectionException();
            			}
            			rbuffer = null;
            			// Sleep
            			Thread.sleep( rcvScanInterval );
            		} catch ( ConnectionException cex ) {
            			try {
            				// Connection exception
            				if ( Thread.currentThread().isInterrupted() ) {
            					break;
            				}
            				DisconnectionSignal();
            				DebugOutput("Disconnect, retry");
            				buffer.clear();
            				buffer = null;
            				buffer = new Vector<Byte>();
            				Thread.sleep(1000);
            				ConnectionSignal();
            			} catch (InterruptedException ex) {
            				rbuffer = null;
            				Thread.currentThread().interrupt();
            			}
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

		public void OnReceiveNewPacket( byte[] retBuffer ) {
		}
		// Receive buffer class

		public class ReceiveBuffer {

				protected Vector<RecievePackage> buffer = new Vector<RecievePackage>();
				protected int bufferSize = 100;

				public synchronized byte[] getSignalUploadData( Byte Command ) {
						ClearTimeOutPackage();
						//System.out.printf("try to find Command : %02X\r\n", Command);
						byte[] ret = null;
						if ( buffer.size() > 0 ) {

								if ( Command == null ) {
										ret = buffer.elementAt( 0 ).rcvData;
										buffer.remove( 0 );
								} else {
										for ( int i = 0; i < buffer.size(); i++ ) {
//											if ( buffer.elementAt( i ).rcvData[3] == Command ) 
//											{
//												ret = buffer.elementAt( i ).rcvData;
//												buffer.remove( i );
//												break;
//											}
		                                    System.out.print( "[ R-org ] " );
		                                    sbCommunicateCore.PrintHex( buffer.elementAt( i ).rcvData, buffer.elementAt( i ).rcvData.length );
											if ( buffer.elementAt( i ).rcvData[0] == Command ) 
											{
												ret=new byte[buffer.elementAt( i ).rcvData.length+3];
												ret[0]=(byte)0xFA; ret[1]=(byte)0x01; ret[2]=(byte)0x01;
												for(int j=0;j<buffer.elementAt( i ).rcvData.length;j++)ret[j+3]=buffer.elementAt( i ).rcvData[j];
												//ret = buffer.elementAt( i ).rcvData;
												buffer.remove( i );
												break;
											}
										}
								}
						}

						return ret;
				}
				
				public synchronized byte[] getSignalUploadData2(Byte Command){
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
							Vector<RecievePackage> datavalid = checkValidDataPacket(Command);
							if(datavalid.size()>0) {
								ret = convertDataPacket(datavalid);
							}
						}
					}
					return ret;
				}
				protected Vector<RecievePackage> checkValidDataPacket(Byte Command){
					Vector<RecievePackage> ret = new Vector<RecievePackage>();
					boolean beResult = false;

					for(int i=0;i<buffer.size();i++){
						if(buffer.get(i).rcvData[0]==Command){
//							ReceivePackage item = new ReceivePackage();
//							item.iprem = buffer.get(i).iprem;
//							item.rcvTime = buffer.get(i).rcvTime;
//							item.rcvData = new byte[buffer.get(i).rcvData.length];
//							System.arraycopy(buffer.get(i).rcvData, 0, item.rcvData, 0, item.rcvData.length);
							RecievePackage item = buffer.get(i);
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
				protected synchronized byte[] convertDataPacket(Vector<RecievePackage> datavalid) {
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

				public synchronized void setSignalUploadData( byte[] item, int ValidLen ) {
//					System.out.printf("%02X-%02X-%02X-%02X\r\n", item[0], item[1], item[2], item[3]);
						if ( ( ( item[0] & 0xFF ) == 0xA0 ) || ( ( item[0] & 0xFF ) == 0x9E ) || ( ( item[0] & 0xFF ) == 0xF1 ) || ( ( item[0] & 0xFF ) == 0xF0 ) ) {
								//故障上传 或者  //流量上传
								System.out.println("Auto upload data, ignore for now");
//								byte[] tempitem=new byte[item.length+3];
//								System.arraycopy(item, 0, tempitem, 3, item.length);
//								OnReceiveNewPacket( tempitem );
						} else {
								ByteArrayOutputStream bao = new ByteArrayOutputStream();
								for ( int i = 0; i < ValidLen; i++ ) {
										bao.write( item[i] );
								}
								RecievePackage pkg = new RecievePackage();
								pkg.rcvTime = System.currentTimeMillis();
								pkg.rcvData = bao.toByteArray();
								buffer.add( pkg );
								notify();

								ClearTimeOutPackage();
						}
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
		public static void main(String[] args) {
			byte Src = ((byte) ( 16 - 1 ));
			System.out.println(GetHexString(Src));
	         
		}
// Signal connection exception
		public class ConnectionException extends Exception {
		}
}
