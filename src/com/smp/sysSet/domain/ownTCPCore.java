package com.smp.sysSet.domain;


import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.util.Vector;



public class ownTCPCore {

		public ownTCPCore( String name, String ip, int port ) {
				this.coreName = name;
				this.commIP = ip;
				this.commPort = port;
		}
		// Field ================================================================
		protected long ttlReceiveByteCount = 0;
		protected String coreName = "";
		protected String commIP = "127.0.0.1";
		protected int commPort = 9003;
		protected int commTimeOut = 3000;
		protected int rcvOnceBufferSize = 102400;
		protected int rcvPoolSize = 1024;
		protected Socket commSocket;
		protected DataInputStream inStream = null;
		protected DataOutputStream outStream = null;
		protected ReceiveBuffer rcvDataBuffer = null;
		protected dataReceiver rcvThread = null;

		// Protected method ========================================================
		protected static void putHEXString( byte v ) {
				String tmp = "00" + Integer.toHexString( v & 0xFF );
				System.out.print( tmp.substring( tmp.length() - 2, tmp.length() ).toUpperCase() + " " );
		}

		protected static void putHEXString( int v ) {
				putHEXString( ( byte ) v );
		}

		protected static byte getSum( byte[] buffer ) {
				int sum = 0;
				for ( int i = 0; i < buffer.length - 1; i++ ) {
						sum = sum + buffer[i];
				}
				return ( byte ) ( sum % 256 );
		}

		protected static byte[] buildSendPackage( byte[] buffer ) {
				ByteArrayOutputStream bs = new ByteArrayOutputStream();
				try {
						byte sum = getSum( buffer );
						bs.write( 0x7E );
						for ( int i = 0; i < buffer.length; i++ ) {
								if ( buffer[i] == 0x7E ) {
										bs.write( 0x7D );
										bs.write( 0x5E );
								} else if ( buffer[i] == 0x7D ) {
										bs.write( 0x7D );
										bs.write( 0x5D );
								} else {
										bs.write( buffer[i] );
								}
						}
						bs.write( sum );
						bs.write( 0x7E );

						return bs.toByteArray();
				} catch ( Exception ex ) {
						ex.printStackTrace();
						return null;
				}
		}

		// Public method ==========================================================
		public boolean Connection() {
				if ( this.IsConnecting() ) {
						return true;
				}

				try {
						// Create socket object
						this.commSocket = new Socket( this.commIP, this.commPort );
						// Set time out
						this.commSocket.setSoTimeout( this.commTimeOut );

						this.inStream = new DataInputStream( commSocket.getInputStream() );
						this.outStream = new DataOutputStream( this.commSocket.getOutputStream() );

						System.out.println( this.coreName + " connectioned." );

						return true;
				} catch ( Exception ex ) {
						ex.printStackTrace();
						return false;
				}
		}

		public boolean Disconnection() {
				if ( !this.IsConnecting() ) {
						return true;
				}

				if ( this.IsListening() && !this.StopListen() ) {
						return false;
				}

				try {
						this.inStream.close();
						this.outStream.close();
						this.commSocket.close();

						this.inStream = null;
						this.outStream = null;
						this.commSocket = null;

						System.out.println( "Total receive " + this.ttlReceiveByteCount + " bytes." );
						if ( this.rcvDataBuffer != null ) {
								System.out.println( rcvDataBuffer.buffer.size() );
						}

						if ( this.rcvDataBuffer != null ) {
								this.rcvDataBuffer = null;
						}

						System.out.println( this.coreName + " disconnectioned." );

						return true;
				} catch ( Exception ex ) {
						ex.printStackTrace();
						return false;
				}
		}

		public boolean IsConnecting() {
				return ( this.commSocket != null ) && ( this.commSocket.isConnected() );
		}

		public boolean StartListen() {
				// Check status
				if ( this.IsListening() ) {
						return true;
				}

				// Stop and clear
				if ( this.rcvThread != null ) {
						this.StopListen();
				}

				// Create listen thread and start listen
				try {
						this.rcvThread = new dataReceiver();
						this.rcvThread.start();

						return true;
				} catch ( Exception ex ) {
						ex.printStackTrace();
						return false;
				}

		}

		public boolean StopListen() {
				// Check status
				if ( !this.IsListening() ) {
						return true;
				}

				// Stop listen thread wait is stoped and clear it
				try {
						if ( this.rcvThread != null && this.rcvThread.isAlive() ) {
								this.rcvThread.interrupt();
								this.rcvThread.join();
						}
						this.rcvThread = null;

						return true;
				} catch ( Exception ex ) {
						ex.printStackTrace();
						return false;
				}
		}

		public boolean IsListening() {
				return ( this.rcvThread != null && this.rcvThread.isAlive() );
		}

		public void send( byte[] value ) {

				try {
						byte[] buffer = buildSendPackage( value );
						this.outStream.write( buffer );

						System.out.print( this.coreName + " send package : { " );
						for ( int i = 0; i < buffer.length; i++ ) {
								putHEXString( buffer[i] );
						}
						System.out.println( " } " );
				} catch ( Exception ex ) {
						ex.printStackTrace();
				}
		}

		// Sub class =============================================================
		public class dataReceiver extends Thread {

				@Override
				public void run() {
						System.out.println( coreName + " receiver thread started .........." );

						ttlReceiveByteCount = 0;
						rcvDataBuffer = new ReceiveBuffer();

						while ( !this.isInterrupted() && commSocket.isConnected() ) {
								try {
										byte[] buffer = new byte[ rcvOnceBufferSize ];
										int len = inStream.read( buffer );

										if ( len != -1 ) {
												ttlReceiveByteCount = ttlReceiveByteCount + len;
												rcvDataBuffer.setSignalUploadData( buffer, len );

												System.out.print( coreName + " receive data len: " + len + " : { " );
												for ( int s = 0; s < len; s++ ) {
														putHEXString( buffer[s] );
												}
												System.out.println( " } " );
										}

										buffer = null;
								} catch ( Exception ex ) {
										if ( this.isInterrupted() ) {
												break;
										}
								}
						}

						System.out.print( coreName + " receiver thread terminate. " );
//            try { WriteFile( "C:\\RCV.DAT", rcvDataBuffer ); }catch ( Exception ex ) { }
						rcvDataBuffer = null;
				}
		}

		public class ReceiveBuffer {

				protected Vector<byte[]> buffer = new Vector<byte[]>();
				protected int bufferSize = 100;

				public synchronized byte[] getSignalUploadData() {
						byte[] ret = null;
						if ( buffer.size() <= 0 ) {
//                try {
//                        wait();
//                } catch ( InterruptedException e ) {
//                        Thread.currentThread().interrupt();
//                }
						} else {
								ret = buffer.elementAt( 0 );
								buffer.remove( 0 );
						}

						return ret;
				}

				public synchronized void setSignalUploadData( byte[] item, int ValidLen ) {
						ByteArrayOutputStream bao = new ByteArrayOutputStream();
						for ( int i = 0; i < ValidLen; i++ ) {
								bao.write( item[i] );
						}

						buffer.add( bao.toByteArray() );

						if ( buffer.size() > rcvPoolSize ) {
								System.out.println( "====================================================================" );
								buffer.remove( 0 );
						}

						notify();
				}
		}
}
