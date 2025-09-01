package communicate.smpCommunicate;

import communicate.ownCommand.ownCommandBase;
import communicate.ownCommand.ownSignalTimeEntry;
import communicate.sbCommand.sbCmdCommunicateStart;
import communicate.sbCommand.sbCmdCommunicateStop;
import communicate.sbCommand.sbCmdGetSignalTime;
import communicate.sbCommand.sbCmdSetSignalTime;
import communicate.sbCommand.sbCmdSystemInitialization;
import communicate.sbCommand.sbCommandBase;
import communicate.sbCommand.sbCommandBase.sbOperationObject;
import communicate.sbCommand.sbCommunicateCore;
import communicate.sbCommand.sbSignalTimeEntry;
import communicate.sbCommand.sbStandardAnswer;

public class sbSignal extends smpSignal {

		public static boolean debugOutput = false;
		// Signal properties
		protected String localAddress = "";
		protected int localPort = 4001;
		protected sbCommunicateCore corePort = null;

		public String getLocalIP() {
				return localAddress;
		}

		public int getLocalPort() {
				return localPort;
		}

		public sbSignal( String SignalAddress, int SignalPort, String LocalAddress, int LocalPort ) throws Exception {
				super( SignalAddress, SignalPort );
				this.localAddress = LocalAddress.trim();
				this.localPort = LocalPort;

//				corePort = new sbCommunicateCore( this.localAddress, this.localPort, this.ipAddress, this.signalPort );
//				corePort.addSignal( this );
//				corePort.Open();
		}

		public sbCommunicateCore getListenPort() {
				return this.corePort;
		}

		public void Close() {
				if ( corePort != null ) {
						corePort.Close();
				}
		}

		// Communicate command  ================
		// 1、0x80 通讯开始
		public sbStandardAnswer CommunicateStart() {
				try {
						sbCmdCommunicateStart cmdObj = new sbCmdCommunicateStart();
						return cmdObj.getValue( this );
				} catch ( Exception ex ) {
						return new sbStandardAnswer( sbOperationObject.CommunicateStart, null );
				}
		}

		// 2、0x81 通讯结束
		public sbStandardAnswer CommunicateStop() {
				try {
						sbCmdCommunicateStop cmdObj = new sbCmdCommunicateStop();
						return cmdObj.getValue( this );
				} catch ( Exception ex ) {
						return new sbStandardAnswer( sbOperationObject.CommunicateStop, null );
				}
		}

		// 3、 0x82 系统初始化
		public sbStandardAnswer SystemInitialization() {
				try {
						sbCmdSystemInitialization cmdObj = new sbCmdSystemInitialization();
						return cmdObj.getValue( this );
				} catch ( Exception ex ) {
						return new sbStandardAnswer( sbOperationObject.SystemInitialization, null );
				}
		}

		// 4、 0x87 修改时间
		public sbStandardAnswer SetSignalDateTime( int TimeInterval ) {
				try {
						// Param is a UTC time
						// Convert UTC time to Zone time and Set to signal
						sbSignalTimeEntry value = new sbSignalTimeEntry( sbOperationObject.SetSignalTime, null );
						value.setSignalDateTime( sbCommandBase.ConvertMSToDate( sbCommandBase.ConvertUTCToZone( ( (long )TimeInterval ) * 1000 ) ) );

						sbCmdSetSignalTime cmdObj = new sbCmdSetSignalTime();
						return cmdObj.setValue( this, value );
				} catch ( Exception ex ) {
						return new sbStandardAnswer( sbOperationObject.SystemInitialization, null );
				}
		}

		// 5、 0x88 获取时间
		public ownSignalTimeEntry GetSignalDateTime() {
				try {
						// Get signal date
						sbCmdGetSignalTime cmdObj = new sbCmdGetSignalTime();
						sbSignalTimeEntry ret = cmdObj.getValue( this );
						// Convert signal date to UTC
						ret.setSignalDateTime( sbCommandBase.ConvertZoneToUTC( ret.getSignalDateTime() ) );
						// Convert to ownSignalTimeEntry for platform
						ownSignalTimeEntry rr = new ownSignalTimeEntry( new byte[] { 
								(byte)ownCommandBase.ownCommandType.InquireSucceedAnswer.getIndex(), 
								(byte)ownCommandBase.ownOperationObject.SignalTime.getIndex(), 
								0
						} );
						rr.TimeIntervalInSeconds = ( int ) ( sbCommandBase.ConvertDateToMS( ret.getSignalDateTime() ) / 1000 );
						
						return rr;
				} catch ( Exception ex ) {
						return new ownSignalTimeEntry( new byte[] { (byte)ownCommandBase.ownCommandType.InquireErrorAnswer.getIndex(), 
								(byte)ownCommandBase.ownOperationObject.SignalTime.getIndex(), -1 } );
				}
		}
}
