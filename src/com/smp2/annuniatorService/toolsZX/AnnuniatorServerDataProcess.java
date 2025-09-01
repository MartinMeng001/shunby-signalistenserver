package com.smp2.annuniatorService.toolsZX;

import java.util.ArrayList;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.smp2.annuniatorService.toolsZX._4U.CMD_4U_A1_GetTrouble;
import com.smp2.annuniatorService.toolsZX._4U.CMD_4U_A9_ClearAllTrouble;
import com.smp2.collections.StatusSetAllDevices;

public class AnnuniatorServerDataProcess {
	private ArrayList<JSONObject> JsonObjBuffer = new ArrayList<>();
	private Object _sync = new Object();
	private boolean bThreadStarted = false;

	protected String checkSignalIP(String signalIP, JSONObject params) {
		if("44.44.44.44".equals(signalIP)) {
			return params.getString("signal_ip");
		}
		return signalIP;
	}
	// function
	protected void ParseJsonObj(JSONObject jsonRoot) {
		try {
			String operation = jsonRoot.getJSONObject("Message").getJSONObject("Body").get("Operation").toString();
			JSONObject param = jsonRoot.getJSONObject("Message").getJSONObject("Body").getJSONObject("Param");
			String signalIp = jsonRoot.getJSONObject("Message").getJSONObject("Body").getString("SignalIp");
			int signalType = jsonRoot.getJSONObject("Message").getJSONObject("Body").getIntValue("SignalType");		
			if(param == null) return;
			
			//SignalStatusModel s = null;
			if(signalType==2 || signalType==3) {	//4G
				//s = GetSignalStatusByRemoteIp(signalIp);
				//if(s!=null && s.getSignalType()!=signalType) return;
			}else if(signalType==0 || signalType==1) {
				//s = GetSignalStatusByIp(signalIp);
				//if(s!=null && s.getSignalType()!=signalType) return;
			}

			if ("UploadOutputStatus_5U".equals(operation)) {
				try {
					long stime = System.currentTimeMillis();
					StatusSetAllDevices.ParseRealTimeInfo_5U(param, signalIp);
					long etime = System.currentTimeMillis();
					if(etime-stime>1000) {
						System.out.printf("RealtimeStatus overtime: %d\r\n", etime-stime);
					}
				} catch (Exception ex) {
					System.out.println("ParseJsonObj UploadOutputStatus_5U error = " + ex.toString());
				}
			} else if ("UploadCountdownInfo_5U".equals(operation)) {
				try {
					StatusSetAllDevices.ParseCountDownInfo_5U(param, signalIp);
				} catch (Exception ex) {
					System.out.println("ParseJsonObj UploadCountdownInfo_5U error = " + ex.toString());
				}
			} else if ("UploadFaultInfo_5U".equals(operation)) {
				try {
					StatusSetAllDevices.ParseFaultInfo_5U(param, signalIp);
				} catch (Exception ex) {
					System.out.println("ParseJsonObj UploadFaultInfo_5U error = " + ex.toString());
				}
			} 
			else if ("UploadOnlineStatus_4U".equals(operation)) {
				//System.out.println("UploadOnlineStatus_4U ****** = "+jsonRoot.toJSONString());
				StatusSetAllDevices.ParseOnlineStatus_4U(param, signalIp);
			} else if ("UploadSignalTime_4U".equals(operation)) {
				//StatusSetAllDevices.ParseSignalTime_4U(param, signalIp);
			} else if ("UploadFaultInfo_4U".equals(operation)) {
				int troubleno = param.getIntValue("MaxFaultNo");
				if(troubleno<0||troubleno>255) {
					if(troubleno>255) {
						CMD_4U_A9_ClearAllTrouble clearTrouble = new CMD_4U_A9_ClearAllTrouble();
						clearTrouble.clearTrouble(signalIp, null);
					}
					return;
				}
				CMD_4U_A1_GetTrouble Trouble = new CMD_4U_A1_GetTrouble(troubleno);
				JSONObject data = Trouble.getLatestTrouble(signalIp, null);
				StatusSetAllDevices.ParseFaultInfo_4U(data, signalIp);
			} 
			else if ("UploadDetectionData_5U".equals(operation)) {
				try {
					StatusSetAllDevices.ParseDetectionData_5U(param, signalIp);
				} catch (Exception ex) {
					System.out.println("ParseJsonObj UploadDetectionData_5U error = " + ex.toString());
				}
			} else if ("UploadQueueLength_5U".equals(operation)) {
				try {
					StatusSetAllDevices.ParseQueueLength_5U(param,signalIp);
				} catch (Exception ex) {
					System.out.println("ParseJsonObj UploadQueueLength_5U error = " + ex.toString());
				}
			} else if ("UploadHandControlInfo_5U".equals(operation)) {// 手持遥控
				try {
					StatusSetAllDevices.ParseHandControlInfo_5U(param,signalIp);
				} catch (Exception ex) {
					System.out.println("ParseJsonObj UploadHandControlInfo_5U error = " + ex.toString());
				}
			} else if ("UploadCheckTimeFault".equals(operation)) {
				StatusSetAllDevices.ParseCheckTimeFault(param,signalIp);
			} else if("Server4GUpload".equals(operation)) {
				//System.out.println("Server4GUpload -- "+param.toJSONString());
				StatusSetAllDevices.Parse4GHeartBeat(param, signalIp);
			} else if("UploadFaultInfo_1_4U".equals(operation)) {	// 前端存储故障
				StatusSetAllDevices.ParseFaultInfo_5U(param, signalIp);
				//System.out.println("UploadFaultInfo_1_4U = "+jsonRoot.toJSONString());
			} else if("UploadDetectionData_1_4U".equals(operation)) {	// 前端存储流量
				StatusSetAllDevices.ParseDetectionData_5U(param, signalIp);
				//System.out.println("UploadDetectionData_1_4U = "+jsonRoot.toJSONString());
			} else if("UploadOutputStatus_Jari2007".equals(operation)) {	// 杰瑞灯色
				StatusSetAllDevices.ParseRealTimeInfoColor_Jari(param, signalIp);
//				if("192.168.2.33".equals(signalIp)) {
//					System.out.println(signalIp+" UploadOutputStatus_Jari2007 = "+jsonRoot.toJSONString());
//				}
			} else if("UploadCurrentStatus_Jari2007".equals(operation)) {	// 杰瑞当前状态
				StatusSetAllDevices.ParseRealTimeInfoTime_Jari(param, signalIp);
//				if("192.168.2.33".equals(signalIp)) {
//					System.out.println(signalIp+" UploadCurrentStatus_Jari2007 = "+jsonRoot.toJSONString());
//				}
			} else if("UploadInvalidGreenTime_Phase_5U".equals(operation)) {	// 绿损-相位
				StatusSetAllDevices.ParseInvalidGreenTimeInfoByPhase(param, signalIp);
			} else if("UploadInvalidGreenTime_Lane_5U".equals(operation)) {	// 绿损-车道
				StatusSetAllDevices.ParseInvalidGreenTimeInfoByChannels(param, signalIp);		
			} else if("UploadRealTimeStatus_Hik".equals(operation)) {
				StatusSetAllDevices.ParseRealTimeInfo_HK(param, signalIp);
			}
			
			if ("GetSignalTypeList".equals(operation)) {
				//System.out.println("ParseJsonObj operation=GetSignalTypeList");
				StatusSetAllDevices.setRequiredUpdateWithoutReload();
			} else if ("RealtimeStatus".equals(operation)) {
				/*
				 * String _time = new SimpleDateFormat("HH:mm:ss.SSS").format(new Date());
				 * String mmm = jsonRoot.toJSONString(); if (mmm.length() > 1024) { mmm =
				 * mmm.substring(0, 1024); } System.out.println(_time + " ==RealtimeStatus== " +
				 * mmm);
				 */
				long stime = System.currentTimeMillis();
				ParseRealTimeStatus(param);
				long etime = System.currentTimeMillis();
				if(etime-stime>1000) {
					System.out.printf("RealtimeStatus overtime: %d\r\n", etime-stime);
				}
				//System.out.println("RealtimeStatus ***** = "+jsonRoot.toJSONString());
			} else if("SignalOffline".equals(operation)) {
				signalIp = checkSignalIP(signalIp, param);
				//System.out.println("###########OFFLINE############--"+signalIp);
				StatusSetAllDevices.ParseOfflineStatusCommon(signalIp);
			}
			/*
			 * if(flag == 0) {//分包的最后一个包解析完毕后，
			 * 遍历SignalStatusMap生成json，推送到web前端(推送时注意：websocket包最大65535字节，超过需分包推送)
			 * Set<Entry<Integer, SignalStatusModel>> entrySet = SignalStatusMap.entrySet();
			 * for (Entry<Integer, SignalStatusModel> entry : entrySet) { SignalStatusModel
			 * item = entry.getValue(); // }
			 * //getWebSocketServer().PublishRealTimeInfo(msg);//推送到web前端
			 */
		}catch(Exception e) {
			
		}
	}
	
	public void ParseRealTimeStatus(JSONObject param) {
		try {
			JSONArray signallist = param.getJSONArray("SignalStatus");
			// System.out.println("**** ParseRealTimeStatus = " +
			// param.getIntValue("SignalCount"));
			for (int i = 0; i < param.getIntValue("SignalCount"); i++) {
				String signalIp = signallist.getJSONObject(i).getString("SignalIp");
				StatusSetAllDevices.ParseRealTimeInfo_4U(signallist.getJSONObject(i), signalIp);
			}
		} catch (Exception ex) {
			System.out.println("ParseRealTimeStatus err :" + ex.toString());
		}
	}
	public boolean checkValidJsonObj() {
		synchronized (_sync) {
			if(JsonObjBuffer.size()>1000) return false;
			return true;
		}
	}
	public void AddJsonObj(JSONObject obj) {
		syncCount++;
		synchronized (_sync) {
			//if(JsonObjBuffer.size()>10000)JsonObjBuffer.clear();
			JsonObjBuffer.add(obj);
			//if(JsonObjBuffer.size()>100)
			//	System.out.println("Data Added --- JsonObjBuffer.size() = "+JsonObjBuffer.size());
		}
	}
	private JSONObject PopJsonObj() {
		if(syncCount>0) {
			syncCount--;
		}
		JSONObject obj = null;
		synchronized (_sync) {			
			if (JsonObjBuffer.size() > 0)
				//System.out.println("DataProcess ---- JsonObjBuffer.size() = "+JsonObjBuffer.size());
				obj = JsonObjBuffer.remove(0);
		}
		return obj;
	}
	public void StartParseJsonThread() {
		if (!bThreadStarted) {
			bThreadStarted = true;
			try {
				for (int i = 0; i < 1; i++) {
					Thread.sleep(200);
					ParseJsonThread t = new ParseJsonThread(i + 1);
					t.start();
				}
			} catch (Exception ex) {
			}
		}
	}
	public void RestartParseJsonThread(int id) {
		ParseJsonThread t = new ParseJsonThread(id);
		t.start();
	}
	
	// Log function
//	protected void WriteRunLog(String content) {
//		Date now = new Date();
//		SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
//		BufferedWriter out = null;
//		try {
//			out = new BufferedWriter(new OutputStreamWriter(new FileOutputStream("c:/zx.txt", true)));
//			out.write(df.format(now)+"\t"+content+"\r\n");
//		}catch(Exception e) {
//			e.printStackTrace();
//		}finally {
//			try {
//				out.close();
//			}catch(IOException e) {
//				e.printStackTrace();
//			}
//		}
//	}
	public int getSyncCount() {
		return syncCount;
	}
	public boolean allow2Append() {
		if(forceWaiting==true) {
			if(syncCount<500) {
				forceWaiting = false;	
				System.out.println("allow2Append = disable forceWaiting");
			}
		}else {
			if(syncCount>1000) {
				forceWaiting = true;
				System.out.println("allow2Append = forceWaiting");
			}
		}
		return forceWaiting?false:true;
	}
	private boolean forceWaiting = false;
	private int syncCount=0;
	
	public class ParseJsonThread extends Thread {
		public ParseJsonThread(int id) {
			tid = id;
		}

		private int tid;

		public void run() {
			super.run();
			try {
				System.out.println("ParseJsonThread [" + tid + "] start...");
				int countdown = 20000;
				int countProcess = 0;
				while (true) {
					JSONObject obj;
					long stime = System.currentTimeMillis();
					if(countdown<=0) {
						countdown = 5000;
						//System.out.println("ParseJsonThread "+tid);
					}
					countdown--;
					//while ((obj = PopJsonObj()) != null) {
					if ((obj = PopJsonObj()) != null) {	
						//System.out.println("DataProcess[" + tid + "] ---- countProcess = "+countProcess++);
						try {
							ParseJsonObj(obj);
						}catch(Exception e) {
							System.out.println("ParseJsonThread [" + tid + "] parse error, errorInfo2:"+e.toString());
						}
					}
//					long etime = System.currentTimeMillis();
//					if(etime-stime>1000) {
//						System.out.printf("ParseJsonThread %d time over 1s = %d, data=%s\r\n", tid, (etime-stime), obj.toString());
//					}
					Thread.sleep(1);
				}
			} catch (Exception ex) {
				System.out.println("ParseJsonThread [" + tid + "] error, restart..., errorInfo:"+ex.toString());
				ex.printStackTrace();
				RestartParseJsonThread(tid);
			}
		}
	}
}
