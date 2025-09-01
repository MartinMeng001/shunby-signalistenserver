package webservice;

import java.util.ArrayList;
import java.util.List;

import communicate.CommunicateListenAction;
import communicate.SingleStatusModel;

public class SignalListen {
	/* SMP2 WEB SERVICE INTERFACE*/
	
	public String SayHello(String name){
		   //return "hello  "+name;
		 String strstatus="OK";
		 boolean online=false;
		try {
			online = CommunicateListenAction.GetAnnuniatorStatus(name);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		 if(online) strstatus="OK";
		 else strstatus="NO";

		 return strstatus;
	  }
	/*
	 * 根据IP获取信号机状态，返回值是32长度的字符串数组
	 */
	public String[] GetStatusByIP(String ip) {
		String[] rtn = new String[33];
		SingleStatusModel model = CommunicateListenAction.GetSingleStatusModel(ip);
		if (model != null) {
			rtn = model.getStatus();
			rtn[32] = model.getCountDownStr();
		} else {
			for (int i = 0; i < rtn.length; i++) {
				if (i == 32)
					rtn[i] = "0:0";
				else
					rtn[i] = "0";
			}
		}
		return rtn;
	}

	/*
	 * 根据多个IP(中间用逗号隔开)获取信号机的状态，返回值是个32*信号机个数长度的字符 传数组，其中每32位表示一个信号机的状态信息
	 * 加入了一个功能，可以上传警卫车辆的gps信息，实时的方案和调度信息，实时的控制状态信息
	 */
	public String[] GetStatusByIPs(String ips) {
		if (ips.charAt(0) == 'A') { // A;ip;
			String[] ipArr = ips.split(";");
			SingleStatusModel model = CommunicateListenAction.GetSingleStatusModel(ipArr[1]);
			// if(ipArr[1].trim().equals("192.168.2.201"))System.out.println("=======GetStatusByIPs"+ipArr[1]);
			// if(model==null) return null;
			if (model == null) {
				String signaltime = "";
				String signalrealtimeinfo = "";// System.out.println("signalrealtimeinfo="+signalrealtimeinfo);
				String guardcarInfo = "";// System.out.println("guardcarInfo="+guardcarInfo);
				String countdownInfo = "";// System.out.println("countdownInfo="+countdownInfo);
				String troubleInfo = CommunicateListenAction.GetAnnuniatorTrouble(ipArr[1]);
				String remoteip = CommunicateListenAction.GetAnnuniatorRemoteIP(ipArr[1]);
				// if(ipArr[1].trim().equals("192.168.2.201"))System.out.println("************####################remote
				// ip set to service:"+remoteip+" for "+ipArr[1]);
				String[] returnStatus = { signaltime, signalrealtimeinfo, guardcarInfo, countdownInfo, troubleInfo,
						remoteip };
				return returnStatus;
			} else {
				String signaltime = model.getSignalTime();
				String signalrealtimeinfo = model.getRealTimeInfo();// System.out.println("signalrealtimeinfo="+signalrealtimeinfo);
				String guardcarInfo = model.getGuardCarInfo();// System.out.println("guardcarInfo="+guardcarInfo);
				String countdownInfo = model.getCountDownInfo();// System.out.println("countdownInfo="+countdownInfo);
				String troubleInfo = CommunicateListenAction.GetAnnuniatorTrouble(ipArr[1]);
				String remoteip = CommunicateListenAction.GetAnnuniatorRemoteIP(ipArr[1]);
				// if(ipArr[1].trim().equals("192.168.2.201"))System.out.println("************####################remote
				// ip set to service:"+remoteip+" for "+ipArr[1]);
				String[] returnStatus = { signaltime, signalrealtimeinfo, guardcarInfo, countdownInfo, troubleInfo,
						remoteip };
				return returnStatus;
			}
		} else {
			String[] ipArr = ips.split(",");
			List<String> statusList = new ArrayList();
			for (int i = 0; i < ipArr.length; i++) {
				String[] temp = new String[32];
				for (int k = 0; k < temp.length; k++) {
					temp[k] = "0";
				}
				SingleStatusModel model = CommunicateListenAction.GetSingleStatusModel(ipArr[i]);
				if (model != null) {
					temp = model.getStatus();

					for (int k = 0; k < temp.length; k++) {
						System.out.println(temp[k]);
					}
				}

				for (int j = 0; j < temp.length; j++) {
					statusList.add(temp[j]);
				}
			}
			String[] returnStatus = new String[statusList.size()];

			return statusList.toArray(returnStatus);
		}
	}
}
