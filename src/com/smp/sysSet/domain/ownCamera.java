package com.smp.sysSet.domain;

import java.awt.Graphics;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Vector;
import javax.imageio.ImageIO;
import javax.imageio.stream.MemoryCacheImageInputStream;

public class ownCamera {

		protected static boolean debugMode = false;
		
		protected imageBuffer imageFile = null;
		protected ownTCPCore commPort;
		protected long lastHeartBeat;
		//protected ownCameraImage imgBuffer;
		protected int ttlReceivePackageCount;
		protected DataPackageBuilder builder = null;

		// Calcuation buffer check sum 
		public static byte getSum( byte[] buffer ) {

				// Init
				int sum = 0;

				// Get sum
				for ( int i = 0; i < buffer.length - 1; i++ ) {
						sum = sum + buffer[i];
				}

				// Calc check sum
				return ( byte ) ( sum % 256 );
		}

		// Constractor ===========================================================
		public ownCamera( String CameraAddress, int CameraPort ) {
				this( CameraAddress, CameraPort, 500 );
		}

		public ownCamera( String CameraAddress, int CameraPort, int TimeOut ) {
				this.commPort = new ownTCPCore( "Comm port", CameraAddress, CameraPort );
		}

		// Private method ========================================================
		// Use system output HEX string
		protected static void putHEXString( byte v ) {
				String tmp = "00" + Integer.toHexString( v & 0xFF );
				if ( debugMode ) { System.out.println( tmp.substring( tmp.length() - 2, tmp.length() ).toUpperCase() + " " ); }
		}

		protected static void putHEXString( int v ) {
				putHEXString( ( byte ) v );
		}

		// Convert data from vector to byte array
		protected static byte[] ConvertVectorToArray( Vector<byte[]> buffer ) {

				// Check buffer is null
				if ( ( buffer == null ) || ( buffer.isEmpty() ) ) {
						return new byte[ 0 ];
				}

				// Get buffer total length
				int len = 0;
				for ( int i = 0; i < buffer.size(); i++ ) {
						len = len + buffer.elementAt( i ).length;
				}
				if ( len == 0 ) {
						return new byte[ 0 ];
				}

				// Write value
				byte[] ret = new byte[ len ];
				int idx = 0;
				for ( int i = 0; i < buffer.size(); i++ ) {
						for ( int j = 0; j < buffer.elementAt( i ).length; j++ ) {
								ret[idx] = buffer.elementAt( i )[j];
								idx++;
						}
				}

				// return;
				return ret;
		}

		protected static byte[] ConvertVectorIntToArray( Vector<Integer> buffer ) {
				if ( ( buffer == null ) || ( buffer.isEmpty() ) ) {
						return new byte[ 0 ];
				}
				byte[] ret = new byte[ buffer.size() ];
				for ( int i = 0; i < buffer.size(); i++ ) {
						ret[i] = ( byte ) ( ( int ) buffer.elementAt( i ) );
				}
				return ret;
		}

		// Start receive camera data
		protected boolean StartListen() {
				// Begin listen
				try {
						imageFile = new imageBuffer();
						this.builder = new DataPackageBuilder();
						builder.start();
						return this.commPort.StartListen();
				} catch ( Exception ex ) {
						if ( ( builder != null ) && ( builder.isAlive() ) ) {
								builder.interrupt();
						}
						builder = null;
						if ( this.commPort.IsListening() ) {
								this.commPort.StopListen();
						}
						return false;
				}
		}

		// Stop listen thread
		protected boolean StopListen() {
				// Begin stop listen 
				try {
						if ( ( builder != null ) && ( builder.isAlive() ) ) {
								builder.interrupt();
						}
						builder = null;
						imageFile = null;
						return this.commPort.StopListen();
				} catch ( Exception ex ) {
						ex.printStackTrace();
						return false;
				}
		}

		// Send get video data handshake package
		protected boolean VideoHandshake() {
				if ( !this.commPort.IsConnecting() ) {
						return false;
				}

				try {
						byte[] handShakePackage = new byte[]{
								0x02, 0x01, 0x01,
								0x00, 0x00, 0x00
						};
						commPort.send( handShakePackage );

						return true;
				} catch ( Exception ex ) {
						return false;
				}
		}

		// Public method ================================================
		// Connect to camera
		public void Connect() {
				if ( commPort != null && commPort.IsConnecting() ) {
						commPort.Disconnection();
				}

				// Connect
				try {
						if ( !commPort.IsConnecting() && commPort.Connection() ) {
								this.VideoHandshake();
								StartListen();
						}
				} catch ( Exception ex ) {
						ex.printStackTrace();
				}
		}

		// Disconnect from camera
		public void Disconnect() {
				try {
						if ( commPort.IsConnecting() ) {

								//if ( imageFile != null ) { WriteFile( imageFile ); }

								StopListen();
								commPort.Disconnection();
						}
				} catch ( Exception ex ) {
						ex.printStackTrace();
				}
		}

		// Get current communicate port
		public int getCommPort() {
				return this.commPort.commPort;
		}

		// Get current communicate IP address
		public String getIP() {
				return commPort.commIP;
		}

		// Check current connection status
		public boolean IsConnected() {
				return ( this.commPort.IsConnecting() );
		}

		// Check current listen status
		public boolean IsListening() {
				return ( this.commPort.IsListening() );
		}

		// Get last heartbeat from page
		public long getLastHeartBeat() {
				return this.lastHeartBeat;
		}

		// Get a current frame image data
		public synchronized byte[] getImage( boolean AutoConnection ) {

				lastHeartBeat = System.currentTimeMillis();

				if ( !this.commPort.IsConnecting() && AutoConnection ) {
						try {
								this.Connect();

								// Wait
								long st = System.currentTimeMillis();
								while ( true ) {
										if ( this.commPort.IsConnecting() && ( this.imageFile != null ) && ( this.imageFile.buffer.size() > 0 ) ) {
												break;
										}

										// Check timeout
										if ( ( ( System.currentTimeMillis() - st ) > commPort.commTimeOut ) || ( !this.commPort.IsConnecting() ) ) {
												throw new Exception();
										}
								}

						} catch ( Exception ex ) {
								return new byte[ 0 ];
						}
				}

				if ( this.commPort.IsConnecting() && ( this.imageFile != null ) ) {
						return this.imageFile.getSignalUploadData();
				} else {
						return new byte[ 0 ];
				}
		}

		public synchronized byte[] getImage() {
				return this.getImage( false );
		}

		protected static void WriteFile( byte[] value, int idx ) throws IOException {
				String tmps = ( ( Integer ) idx ).toString();
				tmps = "000" + tmps;
				tmps = tmps.substring( tmps.length() - 3 );
				FileOutputStream f = new FileOutputStream( new File( "C:\\G\\" + tmps + ".264" ) );
				f.write( value );
				f.close();
		}

		// Thread class ======================================================================
		public class DataPackageBuilder extends Thread {

				protected synchronized void WriteImageBuffer( int VideoCardNo, int CameraNo, byte[] buffer ) {

						if ( imageFile == null ) {
								imageFile = new imageBuffer();
						}

						imageFile.setSignalUploadData( buffer, buffer.length );
//                imageFile.buffer.remove(0);
//                
//                if (imgBuffer == null) { 
//                    imgBuffer = new ownCameraImage(); 
//                    imgBuffer.VideoCardNo = VideoCardNo;
//                    imgBuffer.CameraNo = CameraNo;
//                }
//                
//                imgBuffer.ImageData = null;
//                imgBuffer.ImageData = ConvertImageFrame();
				}

				@Override
				public void run() {
						if ( debugMode ) { System.out.println( "Builder thread started .........." ); }

						ttlReceivePackageCount = 0;
//            imgBuffer = new ownCameraImage();

						Vector<Byte> outBuffer = null;
						byte prev = 0;

						while ( true ) {
								try {
										// Get a new receive buffer
										byte[] tmpBuffer = null;

										if ( commPort.rcvDataBuffer != null ) {
												tmpBuffer = commPort.rcvDataBuffer.getSignalUploadData();
										}

										if ( !commPort.IsConnecting() ) {
												break;
										}

										if ( this.isInterrupted() && ( tmpBuffer == null ) ) {
												break;
										}

										if ( tmpBuffer == null ) {
												continue;
										}

										int i = 0;
										while ( i < tmpBuffer.length ) {
												byte tmp = tmpBuffer[i];
												if ( tmp == 0x7E ) {

														// Package start end flage
														if ( outBuffer == null ) {
																// Start build package
																outBuffer = new Vector<Byte>();
														} else {
																// Finish package
																if ( ( outBuffer.elementAt( 0 ) == 0x01 ) && ( outBuffer.elementAt( 1 ) == 0x02 ) && ( outBuffer.elementAt( 2 ) == 0x02 ) ) {

																		long sc = 0;
																		// Add to image buffer
																		byte[] data = new byte[ outBuffer.size() - 7 ];
																		try {
																				for ( int idx = 0; idx < outBuffer.size() - 1; idx++ ) {
																						if ( idx < data.length ) {
																								data[idx] = outBuffer.elementAt( idx + 6 );
																						}
																						sc = sc + ( outBuffer.elementAt( idx ) & 0xFF );
																				}

																				if ( ( sc % 256 ) == ( outBuffer.elementAt( outBuffer.size() - 1 ) & 0xFF ) ) {
																						//WriteFile( data, ttlReceivePackageCount );
																						this.WriteImageBuffer( outBuffer.elementAt( 3 ), outBuffer.elementAt( 4 ), data );
																				} else {
																						if ( debugMode ) { System.out.println( "Check sum error " + " SumTotal " + sc + " : SumCheck " + sc % 256 + " : rcvSumCheck " + outBuffer.elementAt( outBuffer.size() - 1 ) + " : Package Len " + outBuffer.size() ); }
																				}
																		} catch ( Exception ex ) {
																				if ( debugMode ) { System.out.println( "Error" ); }
																		}

																		ttlReceivePackageCount++;
																		if ( debugMode ) { System.out.println( "Package " + ttlReceivePackageCount + " len :" + data.length ); }
																}
																outBuffer.clear();
																outBuffer = null;
														}
												} else if ( outBuffer != null ) {
														// Wrtite to buffer
														if ( tmp == 0x7D ) {
																if ( ( i + 1 ) >= tmpBuffer.length ) {
																		prev = 0x7D;
																} else {
																		byte ntmp = tmpBuffer[i + 1];
																		if ( ntmp == 0x7E ) {
																				outBuffer.add( tmp );
																		} else if ( ntmp == 0x5D ) {
																				// 0x7D + 0x5D -> 0x7D
																				outBuffer.add( ( byte ) 0x7D );
																				i++;
																		} else if ( ntmp == 0x5E ) {
																				// 0x7D + 0x5E -> 0x7E
																				outBuffer.add( ( byte ) 0x7E );
																				i++;
																		} else {
																				// Write tmp & ntmp
																				outBuffer.add( ( byte ) 0x7D );
																				outBuffer.add( ( byte ) ntmp );
																				i++;
																		}
																}
														} else if ( ( ( tmp == 0x5E ) || ( tmp == 0x5D ) ) && ( prev != 0 ) ) {
																if ( tmp == 0x5E ) {
																		outBuffer.add( ( byte ) 0x7E );
																		prev = 0;
																} else {
																		outBuffer.add( ( byte ) 0x7D );
																		prev = 0;
																}
														} else {
																if ( prev != 0 ) {
																		outBuffer.add( prev );
																}
																outBuffer.add( tmp );
														}
												}

												i++;
										}
								} catch ( Exception ex ) {
										if ( this.isInterrupted() ) {
												break;
										}
								}
						}
//            imgBuffer = null;
						if ( debugMode ) { System.out.println( "Builder thread terminate Total receive " + ttlReceivePackageCount + " packages." ); }
				}
		}

		public class imageBuffer {

				protected Vector<byte[]> buffer = new Vector<byte[]>();
				protected byte[] imgData = null;
				protected int outputWidth = 1280;
				protected int outputHeight = 720;
				private int _count = 0;

				public synchronized byte[] getSignalUploadData() {
						return ( imgData == null ? new byte[ 0 ] : imgData );
				}

				private void WriteFile( byte[] data ) throws FileNotFoundException, IOException {
						File ff = new File( "C:\\G\\" + ( ( Long ) System.currentTimeMillis() ).toString() + ".jpg" );
						FileOutputStream fs = new FileOutputStream( ff );
						fs.write( data );
						fs.close();
				}

				protected byte[] DecodeH264( byte[] data ) throws IOException {

						//JPTTest.UserByteArray.ByReference ss = new JPTTest.UserByteArray.ByReference();
						try {
							/*
							 * ss.dataPointer = null; JPTTest.instance.ConvertH264( data, data.length, ss );
							 * if ( ss.data() == null ) { ss = null; return null; } else { // Generate image
							 * InputStream iss = new ByteArrayInputStream( ss.data() );
							 * MemoryCacheImageInputStream mciis = new MemoryCacheImageInputStream( iss );
							 * Image img = ImageIO.read( mciis ); BufferedImage bimg = new BufferedImage(
							 * outputWidth, outputHeight, BufferedImage.TYPE_INT_RGB );
							 * bimg.getGraphics().drawImage( img.getScaledInstance( outputWidth,
							 * outputHeight, Image.SCALE_SMOOTH ), 0, 0, null ); // Convert to JPEG
							 * ByteArrayOutputStream bss = new ByteArrayOutputStream(); ImageIO.write(bimg,
							 * "jpg", bss);
							 * 
							 * ss.freePoint( ss.dataPointer ); ss = null;
							 * 
							 * return bss.toByteArray(); }
							 */
							return null;
						} catch ( Exception ex ) {
								//ss = null;
								return null;
						}

				}

				private byte[] ConvertVectorToArray( Vector<byte[]> buffer ) {
						ByteArrayOutputStream bao = new ByteArrayOutputStream();
						for ( int i = 0; i < buffer.size(); i++ ) {
								byte[] tmp = buffer.elementAt( i );
								for ( int j = 0; j < tmp.length; j++ ) {
										bao.write( tmp[j] );
								}
						}
						return bao.toByteArray();
				}

				public synchronized void setSignalUploadData( byte[] item, int ValidLen ) {


						try {
								buffer.add( item );
								if ( buffer.size() > 25 ) {
										imgData = DecodeH264( ConvertVectorToArray( buffer ) );
										if ( imgData != null ) {
												WriteFile( imgData );
												while ( buffer.size() > 25 ) {
														buffer.remove( 0 );
												}
										}
								}
						} catch ( Exception ex ) {
								imgData = null;
						} finally {
						}

						notify();
				}
		}

		// JNA object object
		public interface JPTTest {

				// Instance
				JPTTest instance = null;//( JPTTest ) Native.loadLibrary(  "libJNAParamTest" , JPTTest.class  );

				// Method
				//public void TestByte( byte[] Param, int len, JPTTest.UserByteArray.ByReference ba );

				//public void ConvertH264( byte[] Param, int len, JPTTest.UserByteArray.ByReference ba );

				// Param structure
				public static class UserByteArray {

						public int len;
						//public Pointer dataPointer = null;
						public int width;
						public int height;

						public byte[] data() {
							return null;
								//return dataPointer.getByteArray( 0, this.len );
						}

						//public void freePoint( Pointer p ) {
							//	Native.free( p.nativeValue( p ) );
						//}

						//public static class ByReference extends JPTTest.UserByteArray implements Structure.ByReference {
						//}

						//public static class ByValue extends JPTTest.UserByteArray implements Structure.ByValue {
						//}
				}
		}
}
//    protected byte[] ConvertImageFrame()
//    {
//        try
//        {
//            long ds = System.currentTimeMillis();
//            String f264 = frameConvertTempPath + this.commPort.commIP.replace('.', '_') + "_" + Integer.toString( this.commPort.commPort ) + "_image.264";
//            String fjpg = frameConvertTempPath + this.commPort.commIP.replace('.', '_') + "_" + Integer.toString( this.commPort.commPort ) + "_image.jpg";
//
//            // Save
//            FileOutputStream f = new FileOutputStream( f264 );
//            for ( int i = 0; i < imageFile.buffer.size(); i++ )
//            {
//                f.write( imageFile.buffer.elementAt(i) );
//            }
//            f.close();
//            
//            
//            // Convert
//            ProcessBuilder bb = new ProcessBuilder();
//            Vector<String> command = new Vector<String>();
//            command.add(ffmpegExecutePath);
//            command.add( "-i" );
//            command.add( f264 );
//            command.add( "-y" );
//            command.add( "-f" );
//            command.add( "image2" );
//            command.add( "-ss" );
//            command.add( "00:00:00.01" );
//            command.add( "-s" );
//            command.add( frameOutputSize );
//            command.add( fjpg );
//            bb.command(command);
//            Process p = bb.start();
//            this.doWaitFor( p );
//            
//            // Read
//            File tar = new File( fjpg );
//            FileInputStream fi = new FileInputStream( tar );
//            byte[] ret = new byte[(int) tar.length() ];
//            fi.read( ret );
//            fi.close();
//            
//            System.out.print( System.currentTimeMillis() - ds );
//            
//            return ret;
//            
//        } catch ( Exception ex ) 
//        {
//            return new byte[0];
//        }
//    }
//    public int doWaitFor(Process p) 
//    { 
//      InputStream in = null; 
//      InputStream err=null; 
//      int exitValue = -1; // returned to caller when p is finished 
//      try { 
//       System.out.println("comeing"); 
//       in = p.getInputStream(); 
//       err = p.getErrorStream(); 
//       boolean finished = false; // Set to true when p is finished 
//
//       while (!finished) { 
//        try { 
//         while (in.available() > 0) { 
//          // Print the output of our system call 
//          Character c = new Character((char) in.read()); 
//          //System.out.print(c); 
//         } 
//         while (err.available() > 0) { 
//          // Print the output of our system call 
//          Character c = new Character((char) err.read()); 
//          //System.out.print(c); 
//         } 
//
//         // Ask the process for its exitValue. If the process 
//         // is not finished, an IllegalThreadStateException 
//         // is thrown. If it is finished, we fall through and 
//         // the variable finished is set to true. 
//         exitValue = p.exitValue(); 
//         finished = true; 
//
//        } catch (IllegalThreadStateException e) { 
//         // Process is not finished yet; 
//         // Sleep a little to save on CPU cycles 
//         Thread.currentThread().sleep(500); 
//        } 
//       } 
//      } catch (Exception e) { 
//       // unexpected exception! print it out for debugging... 
//       System.err.println("doWaitFor();: unexpected exception - " 
//         + e.getMessage()); 
//      } finally { 
//       try { 
//        if(in!=null) 
//        { 
//        in.close(); 
//        } 
//
//       } catch (IOException e) { 
//        //System.out.println(e.getMessage()); 
//       } 
//       if(err!=null) 
//       { 
//        try { 
//         err.close(); 
//        } catch (IOException e) { 
//         //System.out.println(e.getMessage()); 
//        } 
//       } 
//      } 
//      // return completion status to caller 
//      return exitValue; 
//    } 

