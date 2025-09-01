package com.smp.test;

import static java.lang.Thread.sleep;
import org.springframework.context.ApplicationContext;

import com.smp.common.MyApplicationContextUtil;
import com.smp.sysSet.action.AdGreenlosingChanneltableAction;
import com.smp.sysSet.action.AdGreenlosingPhasetableAction;
import com.smp.sysSet.action.AlphaRemoteGuardEventAction;
import com.smp.sysSet.serviceImpl.CommonService;
import com.smp.test.dbsaveSets.DetectorInfo2DB;
import com.smp.test.dbsaveSets.DetectorInfo2DB.DetectorDBItem;
import com.smp.test.dbsaveSets.FaultInfo2DB;
import com.smp.test.dbsaveSets.RemoteInfo2DB;
import com.smp.test.dbsaveSets.FaultInfo2DB.FaultDBItem;
import com.smp.test.dbsaveSets.GreenLosingChannelInfo;
import com.smp.test.dbsaveSets.GreenLosingPhaseInfo;
import com.smp.test.dbsaveSets.GreenLosingChannelInfo.GreenLosingChannelItem;
import com.smp.test.dbsaveSets.GreenLosingChannelInfo.GreenLosingChannelItemBasicV2;
import com.smp.test.dbsaveSets.GreenLosingPhaseInfo.GreenLosingPhaseInfoItem;
import com.smp.test.dbsaveSets.RemoteInfo2DB.RemoteInfoItem;

public class DBSaveThread implements Runnable {

	@Override
	public void run() {
		// TODO Auto-generated method stub
		while(true) {
			try {
				FaultDBItem faultitem = FaultInfo2DB.popFaultDBItem();
				if(faultitem!=null) {
					saveFaultInfo2DB(faultitem);
					sleep(100);
				}
				
				DetectorDBItem detectoritem = DetectorInfo2DB.popDetectorInfoDBItem();
				if(detectoritem!=null) {
					saveDetectorData2DB(detectoritem);
					sleep(100);
				}
				
				RemoteInfoItem remoteinfoitem = RemoteInfo2DB.popRemoteInfoDBItem();
				if(remoteinfoitem!=null) {
					saveHandRemoteData2DB(remoteinfoitem);
					sleep(100);
				}
				
//				GreenLosingChannelItem glchannelitem = GreenLosingChannelInfo.popGreenLosingInfoDBItem();
//				if(glchannelitem!=null) {
//					saveGreenLosingChannelData2DB(glchannelitem);
//					sleep(100);
//				}
				
				GreenLosingChannelItemBasicV2 glchannelitem = GreenLosingChannelInfo.popGreenLosingInfoDBItemV2();
				if(glchannelitem!=null) {
					saveGreenLosingChannelData2DBV2(glchannelitem);
					sleep(100);
				}
				
				GreenLosingPhaseInfoItem glphaseitem = GreenLosingPhaseInfo.popGreenLosingPhaseInfoItem();
				if(glphaseitem!=null) {
					saveGreenLosingPhaseData2DB(glphaseitem);
					sleep(100);
				}
				
				//sleep(1000);
			}catch(InterruptedException e) {
				System.out.println("DBSaveThread run InterruptedException "+e.toString());
			}catch(Exception e) {
				System.out.println("DBSaveThread run Exception "+e.toString());
				e.printStackTrace();
			}
		}
	}

	protected void saveGreenLosingPhaseData2DB(GreenLosingPhaseInfoItem item) {
		try {
			AdGreenlosingPhasetableAction phaseGreenLosingAction = new AdGreenlosingPhasetableAction();
			phaseGreenLosingAction.AddGreenLosingItem(item.crossid, item.ctrlmode, item.schemeid, item.phases);
		}catch(Exception e) {
			System.out.println("DBSaveThread saveGreenLosingChannelData2DB Exception");
		}
	}
	
	protected void saveGreenLosingChannelData2DBV2(GreenLosingChannelItemBasicV2 item) {
		try {
			AdGreenlosingChanneltableAction channelGreenLosingAction = new AdGreenlosingChanneltableAction();
			channelGreenLosingAction.AddGreenLosingBasicV2Item(item);
			//channelGreenLosingAction.AddGreenLosingItem(item.crossid, item.ctrlmode, item.schemeid, item.phaseid, item.eastchans, item.westchans, item.southchans, item.northchans);
		}catch(Exception e) {
			System.out.println("DBSaveThread saveGreenLosingChannelData2DB Exception");
		}
	}
	
	protected void saveHandRemoteData2DB(RemoteInfoItem item) {
		try {
			AlphaRemoteGuardEventAction guardEventAction = new AlphaRemoteGuardEventAction();
			guardEventAction.SaveGuardInfo2DB(item.infotime, item.message, item.remoteID);
		}catch(Exception e) {
			System.out.println("DBSaveThread saveHandRemoteData2DB Exception");
		}
	}
	protected void saveFaultInfo2DB(FaultDBItem item) {
		// fault type,sigid,eventtime
		try {
			if(item.eventcontent.length()==0) return;
			CommonService commService = getCommonServiceFromBean();
			commService.UpdateSignalEvent(item.sigid, item.eventcode,item.eventno, item.eventtime, 
					item.eventvalue,item.solvetime, item.eventchildno, item.eventcontent);
		} catch(Exception e) {
			System.out.println("DBSaveThread saveFaultInfo2DB Exception");
		}
	}
	protected void saveDetectorData2DB(DetectorDBItem item) {
		try {
			_CommonService.getCommonDAO().UpdateDetectionData(item.sigip,
					item.time, // Double.valueOf(needUpdate.get(i).getSecond()),
					Double.valueOf(item.speed),
					Double.valueOf(item.flow),
					Double.valueOf(item.occupancy),
					Double.valueOf(item.density),
					Double.valueOf(item.vehicleLength),
					Double.valueOf(item.vehicleTimespan),
					Double.valueOf(item.vehicleBig),
					Double.valueOf(item.vehicleMiddle),
					Double.valueOf(item.vehicleSmall),
					item.detectorno, item.queueLength, item.isQueueLength);
		}catch(Exception e) {
			//System.out.println("DBSaveThread saveDetectorData2DB Exception");
			e.printStackTrace();
		}
	}
	

	
	protected static CommonService getCommonServiceFromBean() {
		ApplicationContext context = MyApplicationContextUtil.getContext();
		CommonService commService = (CommonService) context.getBean("CommonService");
		return commService;
	}
	private static ApplicationContext context = MyApplicationContextUtil.getContext();
	private static CommonService _CommonService = (CommonService) context.getBean("CommonService");
}
