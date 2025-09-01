 package communicate.ownCommand;
 
 import communicate.smpCommunicate.ownSignal;
 import java.net.DatagramPacket;
 import java.util.Vector;
 
 public class ownCmdMobilePhoneAlarm extends ownCommandBase
 {
   private int mobilePhoneNo;
 
   private ownCmdMobilePhoneAlarm(ownCommandBase.ownCommandType CommandType, ownCommandBase.ownOperationObject OperationObject)
   {
     super(CommandType, ownCommandBase.ownOperationObject.MobilePhoneAlarm);
   }
 
   public ownCmdMobilePhoneAlarm(ownCommandBase.ownCommandType CommandType) {
     super(CommandType, ownCommandBase.ownOperationObject.MobilePhoneAlarm);
   }
 
   public ownMobilePhoneAlarmEntry getValue(ownCommunicateCore core, ownSignal signal, int MobilePhoneNo)
     throws Exception
   {
     this.mobilePhoneNo = MobilePhoneNo;
     return (ownMobilePhoneAlarmEntry)super.getValue(core, signal);
   }
 
   public ownMobilePhoneAlarmSetAnswer setValue(ownCommunicateCore core, ownSignal signal, ownMobilePhoneAlarmEntry Entry) throws Exception {
     return (ownMobilePhoneAlarmSetAnswer)super.setValue(core, signal, Entry);
   }
 
   public ownMobilePhoneAlarmSetAnswer deleteValue(ownCommunicateCore core, ownSignal signal, int MobilePhoneNo) throws Exception {
     this.mobilePhoneNo = MobilePhoneNo;
     return (ownMobilePhoneAlarmSetAnswer)super.deleteValue(core, signal);
   }
 
//   protected byte[] BuildCommandPackage() throws Exception {
//     if (this.cmdType == ownCommandBase.ownCommandType.InquireRequest) {
//       return new byte[] { 
//         (byte)getCommandType().getIndex(), 
//         (byte)getOperationObject().getIndex(), 
//         (byte)this.mobilePhoneNo };
//     }
// 
//     if (this.cmdType == ownCommandBase.ownCommandType.SetUpRequest) {
//       ownMobilePhoneAlarmEntry entry = (ownMobilePhoneAlarmEntry)this.downloadEntry;
//       Vector buffer = new Vector();
// 
//       buffer.add(Integer.valueOf(getCommandType().getIndex()));
//       buffer.add(Integer.valueOf(getOperationObject().getIndex()));
//       if (entry.MobilePhoneItems.size() > 0)
//       {
//         ownMobilePhoneAlarmEntry.MobilePhoneItemEntry e = (ownMobilePhoneAlarmEntry.MobilePhoneItemEntry)entry.MobilePhoneItems.elementAt(0);
//         buffer.add(Integer.valueOf(e.MobilePhoneNo));
//         for (int i = 0; i < 11; i++)
//         {
//           buffer.add(Integer.valueOf(Integer.parseInt(e.MobilePhoneNumber.substring(i, i+1))));
//         }
//       }
//       return ConvertToByteArray(buffer);
//     }if (this.cmdType == ownCommandBase.ownCommandType.DeleteOperation) {
//       return new byte[] { 
//         (byte)this.cmdType.getIndex(), 
//         (byte)this.cmdOperationObject.getIndex(), 
//         (byte)this.mobilePhoneNo };
//     }
// 
//     return super.BuildCommandPackage();
//   }
// 
//   protected ownCommandEntry BuildResult(DatagramPacket receivePacket) throws Exception
//   {
//     if (this.cmdType == ownCommandBase.ownCommandType.InquireRequest) {
//       byte[] tmp = GetResultData(receivePacket);
//       ownMobilePhoneAlarmEntry ret = new ownMobilePhoneAlarmEntry(tmp);
// 
//       if (ret.objType == ownCommandBase.ownCommandType.InquireSucceedAnswer)
//       {
//         for (int i = 3; i < tmp.length; i++)
//         {
//           ownMobilePhoneAlarmEntry.MobilePhoneItemEntry e = ret.NewItem();
//           e.MobilePhoneNo = (tmp[i] & 0xFF);
//           String tmpMobilePhoneNumber = "";
//           for (int j = 0; j < 11; j++)
//           {
//             tmpMobilePhoneNumber = tmpMobilePhoneNumber + String.valueOf(tmp[(i + j + 1)] & 0xFF);
//           }
//           e.MobilePhoneNumber = tmpMobilePhoneNumber;
//           ret.MobilePhoneItems.add(e);
//           i += 12;
//         }
//       }
// 
//       return ret;
//     }if ((this.cmdType == ownCommandBase.ownCommandType.SetUpRequest) || (this.cmdType == ownCommandBase.ownCommandType.DeleteOperation)) {
//       return new ownMobilePhoneAlarmSetAnswer(GetResultData(receivePacket));
//     }
//     return super.BuildResult(receivePacket);
//   }
   
	protected byte[] BuildCommandPackage() throws Exception {
		if ( this.cmdType == ownCommandType.InquireRequest ) {
			return new byte[]{( byte ) this.getCommandType().getIndex(),( byte ) this.getOperationObject().getIndex(),( byte ) mobilePhoneNo};
		} 
		else if ( this.cmdType == ownCommandType.SetUpRequest ) {
			ownMobilePhoneAlarmEntry entry = ( ownMobilePhoneAlarmEntry ) this.downloadEntry;
			Vector<Integer> buffer = new Vector<Integer>();

			buffer.add( this.getCommandType().getIndex() );
			buffer.add( this.getOperationObject().getIndex() );
			if(entry.MobilePhoneItems.size()>0)
			{
				ownMobilePhoneAlarmEntry.MobilePhoneItemEntry e=entry.MobilePhoneItems.elementAt(0) ;
				buffer.add(e.MobilePhoneNo);
				for(int i=0;i<11;i++)
				{ 
					buffer.add(Integer.parseInt(e.MobilePhoneNumber.substring(i,i+1)));						 
				}
			}
			return ConvertToByteArray( buffer );
		} else if ( this.cmdType == ownCommandType.DeleteOperation ) {
				return new byte[]{( byte ) this.cmdType.getIndex(),( byte ) this.cmdOperationObject.getIndex(),( byte ) mobilePhoneNo};
		} else { return super.BuildCommandPackage();}
	}

	protected ownCommandEntry BuildResult( DatagramPacket receivePacket ) throws Exception {
		if ( this.cmdType == ownCommandType.InquireRequest ) {
				byte[] tmp = this.GetResultData( receivePacket );
				ownMobilePhoneAlarmEntry ret = new ownMobilePhoneAlarmEntry( tmp );

				if ( ret.objType == ownCommandType.InquireSucceedAnswer ) {					
					for(int i=3;i<tmp.length;i++)
					{
						ownMobilePhoneAlarmEntry.MobilePhoneItemEntry e=ret.NewItem();
						e.MobilePhoneNo=tmp[i]&0xFF;
						String tmpMobilePhoneNumber="";
						for(int j=0;j<11;j++)
						{
							tmpMobilePhoneNumber=tmpMobilePhoneNumber+String.valueOf((tmp[i+j+1]&0xFF));
						}
						e.MobilePhoneNumber=tmpMobilePhoneNumber;
						ret.MobilePhoneItems.add(e);
						i=i+11;
					}
				}
				return ret;
		} else if ( ( this.cmdType == ownCommandType.SetUpRequest ) || ( this.cmdType == ownCommandType.DeleteOperation ) ) {
				return new ownMobilePhoneAlarmSetAnswer( this.GetResultData( receivePacket ) );
		} else {
				return super.BuildResult( receivePacket );
		}
	}
}
 
