package com.smp2.collections;

import java.text.SimpleDateFormat;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

import org.springframework.context.ApplicationContext;

import com.GB2017.CommandPattern.NtcIPCommandSet;
import com.GB2017.CommandPattern.GB2017Objects.AlarmObject;
import com.GB2017.CommandPattern.GB2017Objects.TrafficDataGreenLosingObject;
import com.GB2017.CommandPattern.GB2017Objects.TrafficDataSumObject;
import com.GB2017.CommandPattern.GB2017Objects.TroubleObject;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.smp.common.MyApplicationContextUtil;
import com.smp.sysSet.action.AdGreenlosingChanneltableAction;
import com.smp.sysSet.action.AdGreenlosingPhasetableAction;
import com.smp.sysSet.action.AlphaAlarmPhoneNumberAction;
import com.smp.sysSet.action.AlphaGuardLineCrossesAction;
import com.smp.sysSet.action.AlphaGuardLinesAction;
import com.smp.sysSet.action.AlphaRemoteGuardEventAction;
import com.smp.sysSet.action.BaiduYunMapCrossTableAction;
import com.smp.sysSet.action.BasCrossAction;
import com.smp.sysSet.action.GuardDevicestableAction;
import com.smp.sysSet.action.OrderByCrossCode;
import com.smp.sysSet.domain.AlphaAlarmPhoneNumber;
import com.smp.sysSet.domain.BaiduyunmapCrosstable;
import com.smp.sysSet.domain.BasCross;
import com.smp.sysSet.domain.BasRegion;
import com.smp.sysSet.domain.Detectiondata;
import com.smp.sysSet.domain.Signal;
import com.smp.sysSet.serviceImpl.CommonService;
import com.smp.sysSet.serviceImpl.SignalService;
import com.smp.test.LogTestServer;
import com.smp.test.SMSFunction;
import com.smp.test.SchemeReq.SchemeReqDataItem;
import com.smp.test.SchemeReq.SchemeReqFunction;
import com.smp.test.dbsaveSets.DetectorInfo2DB;
import com.smp.test.dbsaveSets.FaultInfo2DB;
import com.smp.test.dbsaveSets.GreenLosingChannelInfo;
import com.smp.test.dbsaveSets.GreenLosingChannelInfo.GreenLosingChannelItem;
import com.smp.test.dbsaveSets.GreenLosingPhaseInfo;
import com.smp.test.dbsaveSets.GreenLosingPhaseInfo.GreenLosingPhaseInfoItem;
import com.smp.test.dbsaveSets.RemoteInfo2DB;
import com.smp.test.dbsaveSets.DetectorInfo2DB.DetectorDBItem;
import com.smp.test.dbsaveSets.FaultInfo2DB.FaultDBItem;
import com.smp.test.dbsaveSets.RemoteInfo2DB.RemoteInfoItem;
import com.smp2.annuniatorService.toolsZX.DataPublishModeJsonStyleA;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;
import com.smp2.annuniatorService.toolsZX.Logic.LogicTimeMode;
import com.smp2.collections.AppInter.RealSchemeApp.SchemeDsnV1;
import com.smp2.collections.rsudevice.HKLadarVideoManager;
import com.smp2.statusUnit.CrossStatusUnit;
import com.smp2.statusUnit.statusExtension.extensionInfoNoAnnuniator.GuardCarInfo;

import Annuniator.SchemeSource.SchemeDataMgr;
import Annuniator.StandardModeA.SchemeManager;
import MartinClassLibrary.GB2017.communication.TrafficDataComm;
import MartinClassLibrary.GB2017.hlYY.SignalStatusParser;
import communicate.CommunicateListenAction;
import communicate.ownCommand.ownDetectionDataUploadEntry;
import communicate.ownCommand.ownFaultInfoUploadEntry;
import communicate.ownCommand.ownHandControlInfo;
import communicate.ownCommand.ownOutputStatusEntry;
import communicate.sbCommand.sbQueryAFaultEntry;
import serverInfo.BaiduYunParams;
import serverInfo.ServerInfo;

public class StatusSetAllDevices extends Thread {
	public StatusSetAllDevices() {
		
	}
	private static Object _sync = new Object();
	private static Object _sync2 = new Object();
	private static Object _sync_cross = new Object();
	private static Object _sync_subscribe = new Object();
	private static boolean beRequiredUpdateWithoutReload=false;
	private static boolean beRequiredUpdateWithReload=false;
	private static int MaxSupportedDeviceNums =  1000;
	private static Map<String, CrossStatusUnit> allCrosses= new HashMap<>();
	private static Date SignalServerTime = new Date();
	private static long SignalServerTimeDiff = 0;
	private static Map<String, SchemeDsnV1> appRealSchemes = new HashMap<>();
	private static GuardCarInfo guardCarInfo = new GuardCarInfo();	
	private static FnSingleSubScription fnSingleSubScription = new FnSingleSubScription();
	private static ArrayList<SubScriptionDataItem> allSubScriptions = new ArrayList<>();
	private static ArrayList<String> infoUnitList=new ArrayList<>();
	private static int TempPowerOFFAQ = 0;	// 安丘专用断电标志，离线超过4分钟的断电判断
	private static int VideoIn4GMode = 0;
	
	private static HKLadarVideoManager hkLadarManager = new HKLadarVideoManager();
	public static void addSubScriptionItem(String signalip, JSONObject data) throws Exception{
		synchronized(_sync_subscribe) {
			if(fnSingleSubScription.getValidTypeItem(signalip, "TYPE_LPI")) {
				SubScriptionDataItem item = new SubScriptionDataItem();
				item.signalIp = signalip;
				item.subScriptionType = "TYPE_LPI";
				item.data = data.toJSONString();
				allSubScriptions.add(item);
			}
		}
	}
	public static SubScriptionDataItem getSubScriptionItem() {
		synchronized(_sync_subscribe) {
			if(allSubScriptions.size()==0) return null;
			return allSubScriptions.remove(0);
		}
	}
	@Override
	public void run() {
		// TODO Auto-generated method stub
		//super.run();
		System.out.println("StatusSetAllDevices thread - running");
		int wait100s=100;
		try {
			TempPowerOFFAQ = ServerInfo.getSmsPowerOffTempAQ();
			VideoIn4GMode = ServerInfo.get4GInVideoMode();
			infoUnitList.clear();
			hkLadarManager.initAllDevice();
			if(StatusSetAllDevices.updateAllDevices(true)==false) {	// 如果读取数据库失败，需要重新读取数据库
				beRequiredUpdateWithReload = true;
			}
			if(VideoIn4GMode==1) {
				DataPublishModeJsonStyleA.getSignalList_4GInVideo("44.44.44.44").toJSONString();
			}
			while(true) {
				synchronized(_sync) {
					if(wait100s%10==0) {
						if(beRequiredUpdateWithReload) {
							if(updateAllDevices(true)) {
								beRequiredUpdateWithReload = false;
								beRequiredUpdateWithoutReload=false;
							}
						}else if(beRequiredUpdateWithoutReload) {	// 上传当前存在的信号机列表
							//System.out.println();
							beRequiredUpdateWithoutReload=false;
							updateAllDevices(false);
						}
						if(infoUnitList.size()>0) {
							if(infoUnitList.size()<=20) {
								updateDeviceList(infoUnitList);
								infoUnitList.clear();
							}else {
								updateDeviceList((ArrayList)infoUnitList.subList(0, 19));
								infoUnitList.subList(0, 19).clear();
							}
						}
					}
					if(wait100s==0) {
						LogicTimeMode.checkLogic();
						//updateAllDevices(false);
					}
					else wait100s--;
				}
				try {
					SMSFunction.sendSmsInfo();
					int nums = 10;
					do {
						SchemeReqDataItem item = SchemeReqFunction.getSchemeReqDataItem();
						if(item!=null) {
							if(item.type==1)reqCurrentScheme5U(item.dstIP);
							else if(item.type==2)reqCurrentScheme4U(item.dstIP);
						}else {
							break;
						}
						nums--;
					}while(nums>0);
				}catch(Exception e) {
					e.printStackTrace();
				}		
				sleep(1000);
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public static int checkGuardStatus(String signalip, int guarddir) throws Exception {
		if(checkExistedSignal(signalip)==false) return -3;
		return allCrosses.get(signalip).checkGuardStatus(guarddir);
	}
	public static void reqCurrentScheme5U(String signalip) throws Exception {
		if(checkExistedSignal(signalip)==false) return;
		int sigid = allCrosses.get(signalip).annuniatorBasicInfo.getSigid();
		if(allCrosses.get(signalip).annuniatorBasicInfo.getOnline()==0) return;
		JSONObject obj = new JSONObject();
		obj.put("sigid", sigid);
		obj.put("signalIP", signalip);
		obj.put("mode", 1);
		JSONObject ret = DataPublishModeJsonStyleA.Signal007Get(obj.toJSONString(), signalip);
		obj.put("result", ret);
		SchemeDataMgr.addSchemeDataItem(obj.toJSONString(), "5U");
		System.out.println("Simulator Get CurrentScheme 5U -- "+obj.toJSONString());
	}
	public static void reqCurrentScheme4U(String signalip) throws Exception {
		if(checkExistedSignal(signalip)==false) return;
		int sigid = allCrosses.get(signalip).annuniatorBasicInfo.getSigid();
		if(allCrosses.get(signalip).annuniatorBasicInfo.getOnline()==0) return;
		JSONObject obj = new JSONObject();
		obj.put("sigid", sigid);
		obj.put("signalIP", signalip);
		//obj.put("mode", 1);
		JSONObject ret = DataPublishModeJsonStyleA.GetPrjCur4U(obj.toJSONString(), signalip);
		obj.put("result", ret);
		SchemeDataMgr.addSchemeDataItem(obj.toJSONString(), "4U");
		//System.out.println("Get CurrentScheme 4U -- "+obj.toJSONString());
	}
	public static void setRequiredUpdateWithoutReload() {
		synchronized(_sync) {
			beRequiredUpdateWithoutReload = true;
		}
	}
	public static void setRequiredUpdateWithReload() {
		synchronized(_sync) {
			beRequiredUpdateWithReload = true;
		}
	}
	
	protected static BaiduYunMapCrossTableAction baiduYunAction = new BaiduYunMapCrossTableAction();
	protected static void initSimulatorData(String signalIP, int type, int crossid) throws Exception {
		//if(type==1||type==2) return;
		if(type!=1&&type!=2) return;
		BaiduyunmapCrosstable crosstable = baiduYunAction.getBDCrossByCrossid(crossid);
		if(crosstable==null) {
//			SchemeManager.addCrossUnit(signalIP, type, "", "", "", "", "");
//			SchemeManager.setAllowCross4BD(false, signalIP);
			return;
		}
		else {
			SchemeManager.addCrossUnit(signalIP, type, crosstable.getBdcityid(), crosstable.getBdregionid(), crosstable.getBdcrossid(), crosstable.getBdsource(), crosstable.getBdsourceid());
			if(crosstable.getUsed()==0)return;//SchemeManager.setAllowCross4BD(false, signalIP);
			else {
				SchemeManager.setAllowCross4BD(true, signalIP);
			}
		}
	}
	
	public static boolean initDeviceMap() throws Exception{
		try {
			ApplicationContext context = MyApplicationContextUtil.getContext();
			SignalService signalService = (SignalService)context.getBean("SignalService");
			List<Signal> signallist = signalService.getSignalDAO().findAll();
			if(signallist==null) return false;
			BaiduYunParams baiduYun = ServerInfo.getBaiduYunParams();
			synchronized(_sync_cross) {
				int validdevices = 0;
				for(int i=0;i<signallist.size();i++) {
					Signal sigObj = signallist.get(i);
					String ip = sigObj.getIp();
					if("".equals(ip)==false && ip!=null) {
						if(checkValidSignal(sigObj)) {
							if("0".equals(sigObj.getBasCross().getIsactive())) continue;
							String crossname = sigObj.getBasCross().getName();
							int crossid = sigObj.getBasCross().getCrossid();
							
							//CrossStatusUnit crossunit = new CrossStatusUnit(ip, crossname, sigObj.getSigid(), sigObj.getIp2());
							//System.out.println("add cross, crossname = "+crossname);	
							String ntcipstr = sigObj.getNtcip();
							if("G".equals(ntcipstr))ntcipstr="100";
							else if("F".equals(ntcipstr))ntcipstr="102";
							else if("A".equals(ntcipstr))ntcipstr="12";
							//CrossStatusUnit crossunit = new CrossStatusUnit(crossid, ip, crossname, sigObj.getSigid(), sigObj.getIp2(), sigObj.is4GType(), Integer.parseInt(ntcipstr));
							CrossStatusUnit crossunit = new CrossStatusUnit(crossid, ip, crossname, sigObj.getSigid(), sigObj.getIp2(), sigObj.is4GType(), Integer.parseInt(ntcipstr), sigObj.getBasCross().getLongtitudeF(), sigObj.getBasCross().getLatitudeF());
							crossunit.annuniatorBasicInfo.setVersion(sigObj.getVersion2());
							System.out.println("[DEBUG] VERSION:"+sigObj.getVersion2()+" ip="+ip);
							// AppRealtimeScheme
							if(Integer.parseInt(ntcipstr)==0 || Integer.parseInt(ntcipstr)==100) {	// 只有大数据类型支持这个特征
								SchemeDsnV1 schemeV1 = new SchemeDsnV1(crossid);
								appRealSchemes.put(ip, schemeV1);
							}
							BaiduyunmapCrosstable crosstable = baiduYunAction.getBDCrossByCrossid(crossid);
							if(crosstable!=null) {
								if(crosstable.getUsed()==1) {
									crossunit.setCrossIdExt(crosstable.getBdcrossid());
									crossunit.setSignalIdExt(crosstable.getBdregionid());
								}
							}
							allCrosses.put(ip, crossunit);
							validdevices++;
							if(baiduYun.enable==1) {
								int type =  Integer.parseInt(ntcipstr);
								if(type<3)initSimulatorData(ip, 1, crossid);
								else if(type==3||type==4)initSimulatorData(ip, 2, crossid);
							}
							if(validdevices>MaxSupportedDeviceNums) break;
						}
					}			
				}
			}
			return true;
		}catch(Exception e) {
			System.out.println("*SignalListenServer* StatusSetAllDevices init Exception "+e.toString());
		}
		return false;
	}
	protected static void checkNewCross(String signalIP) {
		try {
			ApplicationContext context = MyApplicationContextUtil.getContext();
			SignalService signalService = (SignalService)context.getBean("SignalService");
			List<Signal> signallist = signalService.getSignalDAO().findAll();	
			synchronized(_sync_cross) {
				for(int i=0;i<signallist.size();i++) {
					Signal sigObj = signallist.get(i);
					String ip = sigObj.getIp();
					if(signalIP.equals(ip)==false)continue;
					if("".equals(ip)==false && ip!=null) {
						if(checkValidSignal(sigObj)) {
							String crossname = sigObj.getBasCross().getName();
							int crossid = sigObj.getBasCross().getCrossid();
							String ntcipstr = sigObj.getNtcip();
							if("G".equals(ntcipstr))ntcipstr="100";
							//CrossStatusUnit crossunit = new CrossStatusUnit(crossid, ip, crossname, sigObj.getSigid(), sigObj.getIp2(), sigObj.is4GType(), Integer.parseInt(ntcipstr));
							CrossStatusUnit crossunit = new CrossStatusUnit(crossid, ip, crossname, sigObj.getSigid(), sigObj.getIp2(), sigObj.is4GType(), Integer.parseInt(ntcipstr), sigObj.getBasCross().getLongtitudeF(), sigObj.getBasCross().getLatitudeF());
							crossunit.annuniatorBasicInfo.setVersion(sigObj.getVersion2());
							System.out.println("[DEBUG] VERSION:"+sigObj.getVersion2()+" ip="+ip);
							BaiduyunmapCrosstable crosstable = baiduYunAction.getBDCrossByCrossid(crossid);
							if(crosstable!=null) {
								if(crosstable.getUsed()==1) {
									crossunit.setCrossIdExt(crosstable.getBdcrossid());
									crossunit.setSignalIdExt(crosstable.getBdregionid());
								}
							}
							
							allCrosses.put(ip, crossunit);
							break;
						}
					}			
				}
			}
			//debugInfo("test");
		}catch(Exception e) {
			System.out.println("*SignalListenServer* checkNewCross Exception "+e.toString());
		}
	}
	protected static void checkNewCross(int sigid) {
		try {
			ApplicationContext context = MyApplicationContextUtil.getContext();
			SignalService signalService = (SignalService)context.getBean("SignalService");
			List<Signal> signallist = signalService.getSignalDAO().findAll();	
			synchronized(_sync_cross) {
				for(int i=0;i<signallist.size();i++) {
					Signal sigObj = signallist.get(i);
					if(sigObj.getSigid()!=sigid)continue;
					//if(signalIP.equals(ip)==false)continue;
					String ip = sigObj.getIp();
					if("".equals(ip)==false && ip!=null) {
						if(checkValidSignal(sigObj)) {
							String crossname = sigObj.getBasCross().getName();
							int crossid = sigObj.getBasCross().getCrossid();
							String ntcipstr = sigObj.getNtcip();
							if("G".equals(ntcipstr))ntcipstr="100";
							CrossStatusUnit crossunit = new CrossStatusUnit(crossid, ip, crossname, sigObj.getSigid(), sigObj.getIp2(), sigObj.is4GType(), Integer.parseInt(ntcipstr));
							allCrosses.put(ip, crossunit);
							break;
						}
					}			
				}
			}
			//debugInfo("test");
		}catch(Exception e) {
			System.out.println("*SignalListenServer* checkNewCross Exception "+e.toString());
		}
	}
	// 方案3: 统一的设备同步方法
	protected static void syncCrossDevice(String signalIP) {
	    try {
	        ApplicationContext context = MyApplicationContextUtil.getContext();
	        SignalService signalService = (SignalService)context.getBean("SignalService");
	        List<Signal> signallist = signalService.getSignalDAO().findAll();	
	        synchronized(_sync_cross) {
	            boolean found = false;
	            for(int i=0;i<signallist.size();i++) {
	                Signal sigObj = signallist.get(i);
	                String ip = sigObj.getIp();
	                if(signalIP.equals(ip)==false)continue;
	                found = true;
	                
	                if("".equals(ip)==false && ip!=null) {
	                    if(checkValidSignal(sigObj) && "1".equals(sigObj.getBasCross().getIsactive())) {
	                        // 设备有效且启用
	                        String crossname = sigObj.getBasCross().getName();
	                        int crossid = sigObj.getBasCross().getCrossid();
	                        String ntcipstr = sigObj.getNtcip();
	                        if("G".equals(ntcipstr))ntcipstr="100";		// GB2017
	                        else if("F".equals(ntcipstr))ntcipstr="102";// 华录易云
	                        else if("A".equals(ntcipstr))ntcipstr="12";	// 大华
	                        
	                        CrossStatusUnit existingUnit = allCrosses.get(ip);
	                        CrossStatusUnit newUnit = new CrossStatusUnit(crossid, ip, crossname, sigObj.getSigid(), sigObj.getIp2(), sigObj.is4GType(), Integer.parseInt(ntcipstr), sigObj.getBasCross().getLongtitudeF(), sigObj.getBasCross().getLatitudeF());
	                        newUnit.annuniatorBasicInfo.setVersion(sigObj.getVersion2());
	                        
	                        // 处理百度云地图配置
	                        BaiduyunmapCrosstable crosstable = baiduYunAction.getBDCrossByCrossid(crossid);
	                        if(crosstable!=null && crosstable.getUsed()==1) {
	                            newUnit.setCrossIdExt(crosstable.getBdcrossid());
	                            newUnit.setSignalIdExt(crosstable.getBdregionid());
	                        }
	                        
	                        // 如果存在旧设备，保留运行时状态
	                        if(existingUnit != null) {
	                            preserveRuntimeState(existingUnit, newUnit);
	                            System.out.println("[SYNC] Updated device: " + ip);
	                        } else {
	                            System.out.println("[SYNC] Added new device: " + ip);
	                        }
	                        
	                        allCrosses.put(ip, newUnit);
	                        
	                        // 更新实时方案
	                        if(Integer.parseInt(ntcipstr)==0 || Integer.parseInt(ntcipstr)==100) {
	                            if(!appRealSchemes.containsKey(ip)) {
	                                SchemeDsnV1 schemeV1 = new SchemeDsnV1(crossid);
	                                appRealSchemes.put(ip, schemeV1);
	                            }
	                        }
	                    } else {
	                        // 设备无效或禁用，移除
	                        if(allCrosses.containsKey(ip)) {
	                            allCrosses.remove(ip);
	                            appRealSchemes.remove(ip);
	                            System.out.println("[SYNC] Removed device: " + ip);
	                        }
	                    }
	                }
	                break;
	            }
	            
	            // 如果数据库中找不到该IP，从内存中移除
	            if(!found && allCrosses.containsKey(signalIP)) {
	                allCrosses.remove(signalIP);
	                appRealSchemes.remove(signalIP);
	                System.out.println("[SYNC] Removed non-existent device: " + signalIP);
	            }
	        }
	    }catch(Exception e) {
	        System.out.println("*SignalListenServer* syncCrossDevice Exception "+e.toString());
	    }
	}

	// 辅助方法：保留运行时状态
	private static void preserveRuntimeState(CrossStatusUnit oldUnit, CrossStatusUnit newUnit) {
	    // 保留在线状态
	    newUnit.annuniatorBasicInfo.setOnline(oldUnit.annuniatorBasicInfo.getOnline());
	    // 保留电源状态
	    //newUnit.annuniatorBasicInfo.setPowerStatus(oldUnit.annuniatorBasicInfo.getPowerStatus());
	    // 保留内核信息状态
	    newUnit.annuniatorKernelInfo.setOnlineStatus(oldUnit.annuniatorKernelInfo.getOnlineStatus());
	    // 可以根据需要保留更多状态...
	}
	public static boolean updateAllDevices(boolean beReload){
		try {
			ArrayList<String> infoUnit=new ArrayList<>();		
			if(beReload) {
				if(initDeviceMap()==false) return false;
			}
			ApplicationContext context = MyApplicationContextUtil.getContext();
			WebSocketClientStart wsClient = (WebSocketClientStart)context.getBean("websocketclient");
			synchronized(_sync_cross) {
				for(String Key : allCrosses.keySet()) {
					String info = allCrosses.get(Key).toDataFmt4AnnuniatorServerUtility();
					if(info!=null) {
						infoUnit.add(info);
					}
					if(infoUnit.size()>=20) {
						wsClient.sendSignalInfo(infoUnit);
						//Thread.sleep(2000);
						infoUnit.clear();
					}
				}
				if(infoUnit.size()>0) {
					
					wsClient.sendSignalInfo(infoUnit);
				}
			}
			return true;
		}catch(Exception e) {
			System.out.println("updateAllDevices exception occurred:"+e.toString());
		}
		return false;
	}
	public static void setOfflineAll() {
		synchronized(_sync_cross) {
			for(String Key : allCrosses.keySet()) {
				allCrosses.get(Key).setOffline();
			}
		}
	}
	public static void updateDeviceList(ArrayList<String> infolist) {
		try {
			ApplicationContext context = MyApplicationContextUtil.getContext();
			WebSocketClientStart wsClient = (WebSocketClientStart)context.getBean("websocketclient");
			wsClient.sendSignalInfo(infolist);
		}catch(Exception e) {
			System.out.println("updateDeviceList exception occurred:"+e.toString());
		}
	}
	public static String checkNewDeviceByParam(String param) {
		JSONObject paramsobj = JSONObject.parseObject(param);
		checkNewCross(paramsobj.getIntValue("sigid"));
		return "";
	}
	public static String checkNewDevice(String signalIP) {
		try {
			JSONObject ret = new JSONObject();
			//checkNewCross(signalIP);
			syncCrossDevice(signalIP);
			resetAllChannels(signalIP);
			if(allCrosses.containsKey(signalIP)) {
				String info = allCrosses.get(signalIP).toDataFmt4AnnuniatorServerUtility();
				synchronized(_sync) {
					infoUnitList.add(info);
				}
				ret.put("success", "ok");
			}else {
				ret.put("success", "");
			}
			return ret.toJSONString();
		}catch(Exception e) {
			System.out.println("checkNewDevice exception occurred:"+e.toString());
		}
		return "";
	}
	protected static JSONObject info2JSONObject(int totals, int groups, int grpindex, JSONArray dataarray) {
		JSONObject jsondata = new JSONObject();
		jsondata.put("success", "ok");
		jsondata.put("total", totals);
		jsondata.put("groups", groups);
		jsondata.put("grpidx", grpindex);
		jsondata.put("rows", dataarray);
		jsondata.put("servertime", getServerTimeInfo());
		return jsondata;
	}
	protected static JSONObject info2JSONObject(JSONObject item) {
		item.put("servertime", getServerTimeInfo());
		item.put("success", "ok");
		return item;
	}
	public static JSONArray GetAllAnnuniatorStatus2Std(int maxsize) {
		JSONArray jsonarray = new JSONArray();
		int groups=0, grpidx=0;
		int totals = allCrosses.size();
		
		if(maxsize==0) {
			groups=1; 
			grpidx=1; 
		}
		else {
			if((totals%maxsize)!=0)
				groups = totals/maxsize+1;
			else groups = totals/maxsize;
			grpidx=1;
		}
		//System.out.println("totals="+totals+";groups="+groups+";grpidx="+grpidx);
		//synchronized(_sync2) {
			JSONArray[] objs = new JSONArray[groups];
			for(int i=0;i<objs.length;i++) {
				objs[i]=new JSONArray();
			}
			synchronized(_sync_cross) {
				int count=0;
				for(String Key : allCrosses.keySet()) {
					if(TempPowerOFFAQ==1) {
						int crossid = allCrosses.get(Key).getCrossId();
						String crossname = allCrosses.get(Key).getCrossParam_name();
						allCrosses.get(Key).annuniatorKernelInfo.tempAQ_sendSms(crossid, crossname);
					}
					JSONObject item = allCrosses.get(Key).info2JSONObject();
					// RealtimeSchemeApp begin
					if(appRealSchemes.containsKey(Key)) {
						SchemeDsnV1 scheme = appRealSchemes.get(Key);
						if("GB2017".equals(item.getString("SignalType"))) {
							scheme.setCurrentInfoGB2017(item.getJSONObject("devKernelInfo"));
						}else {
							scheme.setCurrentInfo(item.getJSONObject("devKernelInfo"));
						}
						appRealSchemes.put(Key, scheme);
					}
					// RealtimeSchemeApp end
					objs[grpidx-1].add(item); 
					count++;
					if(maxsize==0) {
						
					}else if(count>=maxsize) {
						count=0; 
						JSONObject jsondata = info2JSONObject(totals, groups, grpidx, objs[grpidx-1]);
						jsonarray.add(jsondata);
						grpidx++;
					}
				}
		
				//System.out.println("set jsonarray");
				if(maxsize==0) {	// 如果不分包，只有一组
					JSONObject jsondata = info2JSONObject(totals, groups, grpidx, objs[grpidx-1]);
					jsonarray.add(jsondata);
				}else if(count>0) { // 如果分包，保存最后一组数据
					JSONObject jsondata = info2JSONObject(totals, groups, grpidx, objs[grpidx-1]);
					jsonarray.add(jsondata);
				}
			}
		//}
		//System.out.println("return jsonarray");
		return jsonarray;
	}
	public static String getServerTimeInfo() {
		// ServerTime = ServerTimeDate-CurDate
		try {
			SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
			Date now = new Date();
			//now.setTime(now.getTime()+SignalServerTimeDiff); //
			return formatter.format(now);
		}catch(Exception e) {
			return "-";
		}
	}
	//public static void 
	public static void resetAllChannels(String ip) {
		if(checkExistedSignal(ip)) {
			allCrosses.get(ip).annuniatorKernelInfo.resetAllChannels();
		}
	}
	public static void clearSignalTime4New(String ip) {
		if(checkExistedSignal(ip)) {
			allCrosses.get(ip).annuniatorBasicInfo.clearTime4New();
		}
	}
	public static void setPhaseSessionCurrently(String ip, ownOutputStatusEntry rtn) {
		if(checkExistedSignal(ip)) {
			allCrosses.get(ip).setPhaseSessionCurrently(rtn);
		}
	}
	public static String getSignalIPByLadarIP(String lardarip) {
		int crossid = hkLadarManager.getCrossIdByLadarIP(lardarip);
		if(crossid==0) return null;
		CrossStatusUnit statusunit = getCrossUnitByCrossid(crossid);
		if(statusunit==null) return null;
		return statusunit.getCrossParam_ip();
	}
	public static CrossStatusUnit getCrossUnitByCrossid(int crossid) {
		for(String Key:allCrosses.keySet()) {
			if(allCrosses.get(Key).getCrossId()==crossid) return allCrosses.get(Key);
		}
		return null;
	}
	public static CrossStatusUnit getCrossUnitByIP(String ip) {
		CrossStatusUnit unit = null;
		if(checkExistedSignal(ip)) {
			unit = allCrosses.get(ip);
		}
		return unit;
	}
	public static int get3U4UDataSourceByIP(String ip) {
		if(checkExistedSignal(ip)) {
			return allCrosses.get(ip).annuniatorKernelInfo.get3U4UDataSource();
		}
		return 0;
	}
	public static boolean is3U4UType(String ip) {
		if(checkExistedSignal(ip)) {
			return allCrosses.get(ip).be3U4UType();
		}
		return false;
	}
	/// interface for single subscription begin
	public static void setSubscription(String ip) {
		fnSingleSubScription.updateItem(ip);
	}
	public static void setSubscription(String ip, String type) {
		fnSingleSubScription.updateItem(ip, type);
	}
	public static ArrayList<String> getSubscriptionItems(){
		return fnSingleSubScription.getSubScriptionTitles();
	}
	public static JSONObject getOneSubscription(String ip) {
		if(checkExistedSignal(ip)==false) return null;
		return info2JSONObject(allCrosses.get(ip).info2JSONObject());
	}
	public static JSONObject getAllBasicCurrentInfo() {
		JSONArray jsonarray = new JSONArray();
		for(String Key : allCrosses.keySet()) {
			JSONObject item = allCrosses.get(Key).info2JSONObjectBasic();
			jsonarray.add(item);
		}
		JSONObject ret = new JSONObject();
		ret.put("success", "ok");
		ret.put("rows", jsonarray);
		return ret;
	}
	public static JSONObject getAllBasicCurrentInfoWithGuardLine() {
		JSONArray jsonarray = new JSONArray();
		for(String Key : allCrosses.keySet()) {
			JSONObject item = allCrosses.get(Key).info2JSONObjectBasic();
			jsonarray.add(item);
		}
		
		AlphaGuardLineCrossesAction guardline = new AlphaGuardLineCrossesAction();
		JSONObject guardlineObj = guardline.findByGuardLineSeqId(1);
//		AlphaGuardLinesAction guradline = new AlphaGuardLinesAction();
//		JSONObject guardlineObj = guradline.queryGuardLinesByTime(null, null);
		JSONObject ret = new JSONObject();
		ret.put("success", "ok");
		ret.put("rows", jsonarray);
		if(guardlineObj!=null) {
			ret.put("guardlines", guardlineObj);
		}else {
			ret.put("guardlines", "");
		}
		return ret;
	}
	
	public static JSONObject getAllBasicCurrentInfoWithGuardLines(String params) throws Exception{
		if(params==null) {
			System.out.println("params is null, return default");
			return getAllBasicCurrentInfoWithGuardLines();
		}
		JSONObject paramobj = JSONObject.parseObject(params);
		if(paramobj==null) {
			System.out.println("params jsonobject is null, return default");
			return getAllBasicCurrentInfoWithGuardLines();
		}
		String deviceid = paramobj.getString("DeviceID");
		if(deviceid==null) {
			System.out.println("deviceid is null, return default");
			return getAllBasicCurrentInfoWithGuardLines();
		}
		System.out.println("endtimeA="+System.currentTimeMillis());
		// 通过设备id获取设定的警卫路线
		GuardDevicestableAction guardDevAction = new GuardDevicestableAction();
		String[] allowRegions = guardDevAction.getValidRegions(deviceid);
		if(allowRegions==null) {
			//System.out.println("allowRegions is null, return default");
			return getAllBasicCurrentInfoWithGuardLines();
		}
		allowRegions = removeDuplicatesUsingStream(allowRegions);
//		JSONArray jsonarray = new JSONArray();
//		for(String Key : allCrosses.keySet()) {
//			JSONObject item = allCrosses.get(Key).info2JSONObjectBasic();
//			jsonarray.add(item);
//		}
		
		
		JSONObject ret = new JSONObject();
		ret.put("success", "ok");
		//ret.put("rows", jsonarray);	
		BasCrossAction basCross = new BasCrossAction();
		JSONArray allrows = new JSONArray();
		// 获取所有辖区路口
		HashSet<Integer> allCrosses = new HashSet<>();
		for(int i=0;i<allowRegions.length;i++) {
			System.out.println("allowRegions="+allowRegions[i] + " time="+System.currentTimeMillis());
			try {
				if("".equals(allowRegions[i]))continue;
				if(Integer.parseInt(allowRegions[i])==0) continue;
				List arrlist = basCross.findCrossListByRegionID(Integer.parseInt(allowRegions[i]));
				//JSONObject obj = basCross.findByRegionID(Integer.parseInt(allowRegions[i]));
				if(arrlist==null) {
					continue;
				}else {
					JSONObject obj = findCrossInList(arrlist);
					if(obj==null) continue;
					allrows.addAll(obj.getJSONArray("rows"));
					HashSet<Integer> A = findCrossesInList2(arrlist);//basCross.findCrossesByRegionID(Integer.parseInt(allowRegions[i]));
					allCrosses.addAll(A);
					//System.out.println("Add Crosses:"+A);
				}
				
			}catch(Exception e) {
				continue;
			}
		}
		//
		ret.put("rows", allrows);
		System.out.println("endtimeB="+System.currentTimeMillis());
		AlphaGuardLinesAction guradline = new AlphaGuardLinesAction();
		
		JSONObject guardlineObj = guradline.queryGuardLinesByTimeWithRegionCrosses(null, null, allCrosses);
		if(guardlineObj!=null) {
			ret.put("guardlines", guardlineObj);
		}else {
			ret.put("guardlines", "");
		}
		System.out.println("endtimeC="+System.currentTimeMillis());
		return ret;
	}
	
	public static HashSet<Integer> findCrossesInList2(List arrlist) {
		HashSet<Integer> ret = new HashSet<>();
		try {
			if(arrlist==null) return ret;
			for (int i = 0; i < arrlist.size(); i++) {
				Object[] o = (Object[]) arrlist.get(i);
				ret.add(((BasCross) o[0]).getCrossid());
			}
			return ret;
		} catch (Exception e) {
			System.out.println(e.toString());
		}
		return ret;
	}
	
	public static JSONObject findCrossInList(List arrlist) {
		try {
			if(arrlist==null) return null;
			ArrayList<Map> al = new ArrayList<>();
			Map map = new HashMap();
			for (int i = 0; i < arrlist.size(); i++) {
				Object[] o = (Object[]) arrlist.get(i);

				Map m = new HashMap();
				m.put("crossid", ((BasCross) o[0]).getCrossid());
				m.put("name", ((BasCross) o[0]).getName());
				m.put("code", ((BasCross) o[0]).getCode());
				m.put("shap", ((BasCross) o[0]).getShape());
				m.put("longtitude", ((BasCross) o[0]).getLongtitude());
				m.put("latitude", ((BasCross) o[0]).getLatitude());
				m.put("length", ((BasCross) o[0]).getLength());

				m.put("id", ((BasRegion) o[1]).getId());// System.out.println("regionid="+String.valueOf(((BasRegion)
														// o[1]).getId()));
				m.put("rname", ((BasRegion) o[1]).getName());// System.out.println("regionname="+String.valueOf(((BasRegion)
																// o[1]).getName()));
				m.put("rremark", ((BasRegion) o[1]).getRemark() == null ? "" : ((BasRegion) o[1]).getRemark());

				al.add(m);

			}
			map.put("total", Integer.valueOf(arrlist.size()));
			// System.out.println("sort the data");
			Collections.sort(al, new OrderByCrossCode());
			// System.out.println("sort the data ok");
			map.put("rows", al);
			JSONObject ret = new JSONObject(map);
			return ret;
		} catch (Exception e) {
			System.out.println(e.toString());
		}
//    System.out.println(this.resultObj.toString());
//    setResultObj(this.resultObj);
		return null;
	}
	
	  public static String[] removeDuplicatesUsingStream(String[] arr) {
	        return Arrays.stream(arr)
	                    .distinct()
	                    .toArray(String[]::new);
	    }
	
	public static JSONObject getAllBasicCurrentInfoWithGuardLines() {
		JSONArray jsonarray = new JSONArray();
		for(String Key : allCrosses.keySet()) {
			JSONObject item = allCrosses.get(Key).info2JSONObjectBasic();
			jsonarray.add(item);
		}
		
//		AlphaGuardLineCrossesAction guardline = new AlphaGuardLineCrossesAction();
//		JSONObject guardlineObj = guardline.findByGuardLineSeqId(1);
		AlphaGuardLinesAction guradline = new AlphaGuardLinesAction();
		JSONObject guardlineObj = guradline.queryGuardLinesByTime(null, null);
		JSONObject ret = new JSONObject();
		ret.put("success", "ok");
		ret.put("rows", jsonarray);
//		BasCrossAction basCross = new BasCrossAction();
//		JSONObject obj = basCross.findByRegionID(315494);
//		if(obj==null) {
//			ret.put("allrows", "{}");
//		}else {
//			ret.put("allrows", obj.getJSONArray("rows"));
//		}
//		//ret.put("rows", jsonarray);
		if(guardlineObj!=null) {
			ret.put("guardlines", guardlineObj);
		}else {
			ret.put("guardlines", "");
		}
		return ret;
	}
	/// interface for single subscription end
	// 
	public static void UpdateTimeCheckMode(int mode) {
		//if(checkExistedSignal(signalip)==false) return;
		//synchronized(_sync2) {
			for(String Key : allCrosses.keySet()) {
				allCrosses.get(Key).annuniatorBasicInfo.setSignalTimeChkMode(mode);
			}
		//}
		//allCrosses.get(signalip).annuniatorBasicInfo.setSignalTimeChkMode(mode);
	}
	public static void ParseOfflineStatus(JSONObject params) {
		String ip = params.getString("signal_ip");
		if(ip==null || "".equals(ip))return;
		if(checkExistedSignal(ip)==false) return;
		//synchronized(_sync2) {
			allCrosses.get(ip).annuniatorBasicInfo.setOnline(0);
			allCrosses.get(ip).annuniatorKernelInfo.setOnlineStatus(0);
		//}
	}
	// Data from ZX Json interface
	public static void ParseRealTimeInfo_5U(JSONObject params, String signalip) throws Exception {
		if(checkExistedSignal(signalip)==false) return;
		if(params==null) return;
		allCrosses.get(signalip).setPhaseSessionCurrently(params, signalip);
		GuardCarInfo_5U(params);//System.out.println("setTimeInfo4UZXJson -- ");
		allCrosses.get(signalip).annuniatorBasicInfo.setTimeInfo4UZXJson(params);
	}
	public static void ParseRealTimeInfo_HLYY(JSONObject params, String signalip) throws Exception {
		if(checkExistedSignal(signalip)==false) return;
		if(params==null) return;
		SignalStatusParser.SignalStatus status = SignalStatusParser.parseJSONObject(params);
		if(status!=null) {
			//System.out.println(SignalStatusParser.formatRealTimeStatus(status));
			allCrosses.get(signalip).annuniatorKernelInfo.setRealtimeInfoHLYY(status, signalip, SignalStatusParser.getCountDownColor(status));
			allCrosses.get(signalip).annuniatorBasicInfo.setTimeInfoBasic(status.getTime().toInstant(ZoneOffset.ofHours(8)).toEpochMilli());
			allCrosses.get(signalip).annuniatorBasicInfo.setOnline(1);
		}
	}
	public static void ParseUploadInfo_2017(JSONObject params, String signalip) throws Exception {
		if(checkExistedSignal(signalip)==false) return;
		if(params==null) return;
		if(params.containsKey("Upload")==false) return;
		try {
			JSONArray dataArray = params.getJSONArray("Upload");
			NtcIPCommandSet ntcipCmd = new NtcIPCommandSet();
			AlarmObject alarmObj = new AlarmObject();
			ntcipCmd.parseJSONArray(dataArray, alarmObj);
			if(alarmObj.isBeValid()) {
				int sigid = allCrosses.get(signalip).annuniatorBasicInfo.getSigid();
				int crossid = allCrosses.get(signalip).getCrossId();
				String crossname = allCrosses.get(signalip).getCrossParam_name();
				//alarmObj.getResult();				
				saveFaultInfo2DBGB2017(crossid, sigid, crossname, signalip, alarmObj.getAlarmType(), alarmObj.getAlarmValue(), alarmObj.getSmsAlarmType());
				return;
			}
			TroubleObject troubleObj = new TroubleObject();
			ntcipCmd.parseJSONArray(dataArray, troubleObj, "Trouble");
			if(troubleObj.isBeValid()) {
				troubleObj.getResult();
				int sigid = allCrosses.get(signalip).annuniatorBasicInfo.getSigid();
				int crossid = allCrosses.get(signalip).getCrossId();
				String crossname = allCrosses.get(signalip).getCrossParam_name();
				//alarmObj.getResult();				
				saveFaultInfo2DBGB2017(crossid, sigid, crossname, signalip, 300, troubleObj.getTroubleValue(), troubleObj.getSmsTroubleType());
				return;
			}
			//System.out.println("[GB2017]UPLOAD-GREENLOSING SUM - " + params.toJSONString());
			TrafficDataSumObject dataSumObj = new TrafficDataSumObject();
			ntcipCmd.parseJSONArray(dataArray, dataSumObj, "TrafficDataSum");
			if(dataSumObj.isBeValid()) {
				//dataSumObj.getResult();
				saveDetectionDataGB2017(signalip, dataSumObj.getResult());
				return;
			}
			TrafficDataGreenLosingObject dataGreenLosingObj = new TrafficDataGreenLosingObject();
			ntcipCmd.parseJSONArray(dataArray, dataSumObj, "TrafficDataGreenLosing");
			if(dataGreenLosingObj.isBeValid()) {
				
			}
			
			for(int i=0;i<dataArray.size();i++) {
				JSONObject item = dataArray.getJSONObject(i);
				if("14.3.3.0".equals(item.getString("OID"))) {
					allCrosses.get(signalip).setInvalidGreenTimeInfoByChannels(item);
					
//					if(allCrosses.get(signalip).annuniatorKernelInfo.normalRunningMode.schemeInvalidGreentimeInfo.allphase==null)return;
//					if(allCrosses.get(signalip).annuniatorKernelInfo.normalRunningMode.schemeInvalidGreentimeInfo.allphase.size()==0) return;
//					if(appRealSchemes.containsKey(signalip)==false) return;
//					SchemeDsnV1 scheme = appRealSchemes.get(signalip);
//					for(int j=0;j<allCrosses.get(signalip).annuniatorKernelInfo.normalRunningMode.schemeInvalidGreentimeInfo.allphase.size();j++) {
//						String eastchans = allCrosses.get(signalip).annuniatorKernelInfo.normalRunningMode.schemeInvalidGreentimeInfo.allphase.get(j).eastInvalidInfo.infoStringMain();
//						String westchans = allCrosses.get(signalip).annuniatorKernelInfo.normalRunningMode.schemeInvalidGreentimeInfo.allphase.get(j).westInvalidInfo.infoStringMain();
//						String southchans = allCrosses.get(signalip).annuniatorKernelInfo.normalRunningMode.schemeInvalidGreentimeInfo.allphase.get(j).southInvalidInfo.infoStringMain();
//						String northchans = allCrosses.get(signalip).annuniatorKernelInfo.normalRunningMode.schemeInvalidGreentimeInfo.allphase.get(j).northInvalidInfo.infoStringMain();
//						int greentime = allCrosses.get(signalip).annuniatorKernelInfo.normalRunningMode.schemeInvalidGreentimeInfo.allphase.get(j).greentime;
//						int channelid = allCrosses.get(signalip).annuniatorKernelInfo.normalRunningMode.schemeInvalidGreentimeInfo.allphase.get(j).getPhaseNo();
//						
//						System.out.println("[GB2017]GreenLosing greentime="+greentime+" signalip="+signalip);
//						scheme.setCurrentLosingInfoGB2017(northchans, eastchans, southchans, westchans, greentime, channelid);		
//					}
				}
			}	
		}catch(Exception e) {
			e.printStackTrace();
		}
	}

	public static void ParseGreenLosingDirection_2017(JSONObject params, String signalip) throws Exception {
		if(checkExistedSignal(signalip)==false) return;
		if(params==null) return;

		addSubScriptionItem(signalip, params);
		allCrosses.get(signalip).setInvalidGreenTimeInfoByPhase(params);
		
		if(allCrosses.get(signalip).annuniatorKernelInfo.normalRunningMode.schemeInvalidGreentimeInfo.allphase==null)return;
		if(allCrosses.get(signalip).annuniatorKernelInfo.normalRunningMode.schemeInvalidGreentimeInfo.allphase.size()==0) return;
		if(appRealSchemes.containsKey(signalip)==false) return;
		SchemeDsnV1 scheme = appRealSchemes.get(signalip);
		for(int j=0;j<allCrosses.get(signalip).annuniatorKernelInfo.normalRunningMode.schemeInvalidGreentimeInfo.allphase.size();j++) {
			String eastchans = allCrosses.get(signalip).annuniatorKernelInfo.normalRunningMode.schemeInvalidGreentimeInfo.allphase.get(j).eastInvalidInfo.infoStringMain();
			String westchans = allCrosses.get(signalip).annuniatorKernelInfo.normalRunningMode.schemeInvalidGreentimeInfo.allphase.get(j).westInvalidInfo.infoStringMain();
			String southchans = allCrosses.get(signalip).annuniatorKernelInfo.normalRunningMode.schemeInvalidGreentimeInfo.allphase.get(j).southInvalidInfo.infoStringMain();
			String northchans = allCrosses.get(signalip).annuniatorKernelInfo.normalRunningMode.schemeInvalidGreentimeInfo.allphase.get(j).northInvalidInfo.infoStringMain();
			int greentime = allCrosses.get(signalip).annuniatorKernelInfo.normalRunningMode.schemeInvalidGreentimeInfo.allphase.get(j).greentime;
			int channelid = allCrosses.get(signalip).annuniatorKernelInfo.normalRunningMode.schemeInvalidGreentimeInfo.allphase.get(j).getPhaseNo();
			if(greentime==0) continue;
			int greenratio = allCrosses.get(signalip).annuniatorKernelInfo.normalRunningMode.schemeInvalidGreentimeInfo.allphase.get(j).greenratio;
			int period = allCrosses.get(signalip).annuniatorKernelInfo.normalRunningMode.schemeInvalidGreentimeInfo.allphase.get(j).period;
			//if(signalip.equals("192.168.5.67"))LogTestServer.WriteDebugLog("[GreenLosing]2017 - "+greentime+" :"+greentime+" channelid="+channelid);
			scheme.setCurrentLosingInfoGB2017(northchans, eastchans, southchans, westchans, greentime, channelid, greenratio, period);		
		}

	}
	public static void ParseRealTimeInfo_2017(JSONObject params, String signalip) throws Exception {
		if(checkExistedSignal(signalip)==false) return;
		if(params==null) return;

		//System.out.println(signalip+ " ParseRealTimeInfo_2017 = "+params.toJSONString());
		//
		allCrosses.get(signalip).setPhaseSessionCurrentlyGB2017(params, signalip);//.setPhaseSessionCurrently(params, signalip);//System.out.println("GuardCarInfo_5U -- ");
		//GuardCarInfo_5U(params);//System.out.println("setTimeInfo4UZXJson -- ");
		//allCrosses.get(signalip).annuniatorBasicInfo.setOnline(1);
		//allCrosses.get(signalip).annuniatorBasicInfo.setTimeInfo4UZXJson(params);
		
	}
	public static void ParseInvalidGreenTimeInfoByPhase(JSONObject params, String signalip) throws Exception {
		if(checkExistedSignal(signalip)==false) return;
		//synchronized(_sync2) {
			allCrosses.get(signalip).setInvalidGreenTimeInfoByPhase(params);

			int crossid = allCrosses.get(signalip).getCrossId();
			int ctrlmode = allCrosses.get(signalip).annuniatorKernelInfo.normalRunningMode.getNormalModeType();
			int subtype = allCrosses.get(signalip).annuniatorKernelInfo.normalRunningMode.getModeCurItem();
			if(ctrlmode!=1) subtype=0;
			int schemeid = allCrosses.get(signalip).annuniatorKernelInfo.normalRunningMode.schemeInvalidGreentimeInfo.schemeNo;

			String phases = allCrosses.get(signalip).annuniatorKernelInfo.normalRunningMode.schemeInvalidGreentimeInfo.getInfoStringMain();

			saveGreenLosingPhase(crossid, subtype, schemeid, phases);
		//}
	}
	public static void ParseInvalidGreenTimeInfoByChannels(JSONObject params, String signalip) throws Exception {
		if(checkExistedSignal(signalip)==false) return;
		//synchronized(_sync2) {_sync_subscribe
			allCrosses.get(signalip).setInvalidGreenTimeInfoByChannels(params);
			int crossid = allCrosses.get(signalip).getCrossId();
			int ctrlmode = allCrosses.get(signalip).annuniatorKernelInfo.normalRunningMode.getNormalModeType();
			int subtype = allCrosses.get(signalip).annuniatorKernelInfo.normalRunningMode.getModeCurItem();
			if(ctrlmode!=1) subtype=0;
			
			int schemeid = allCrosses.get(signalip).annuniatorKernelInfo.normalRunningMode.schemeInvalidGreentimeInfo.schemeNo;
			if(allCrosses.get(signalip).annuniatorKernelInfo.normalRunningMode.schemeInvalidGreentimeInfo.allphase==null)return;
			if(allCrosses.get(signalip).annuniatorKernelInfo.normalRunningMode.schemeInvalidGreentimeInfo.allphase.size()==0) return;
			int lastphase = allCrosses.get(signalip).annuniatorKernelInfo.normalRunningMode.schemeInvalidGreentimeInfo.lastphase;
			if(lastphase<=0) return;	
			if(allCrosses.get(signalip).annuniatorKernelInfo.normalRunningMode.schemeInvalidGreentimeInfo.allphase.size()<lastphase) return;
			String eastchans = allCrosses.get(signalip).annuniatorKernelInfo.normalRunningMode.schemeInvalidGreentimeInfo.allphase.get(lastphase-1).eastInvalidInfo.infoStringMain();
			String westchans = allCrosses.get(signalip).annuniatorKernelInfo.normalRunningMode.schemeInvalidGreentimeInfo.allphase.get(lastphase-1).westInvalidInfo.infoStringMain();
			String southchans = allCrosses.get(signalip).annuniatorKernelInfo.normalRunningMode.schemeInvalidGreentimeInfo.allphase.get(lastphase-1).southInvalidInfo.infoStringMain();
			String northchans = allCrosses.get(signalip).annuniatorKernelInfo.normalRunningMode.schemeInvalidGreentimeInfo.allphase.get(lastphase-1).northInvalidInfo.infoStringMain();
			
			if(appRealSchemes.containsKey(signalip)) {
				SchemeDsnV1 scheme = appRealSchemes.get(signalip);
				scheme.setCurrentLosingInfo(northchans, eastchans, southchans, westchans);
			}
			
			//saveGreenLosingChannel(crossid, subtype, schemeid, lastphase, eastchans, westchans, southchans, northchans);
		//}
	}
	//private static int count_test_217 = 0;
	public static void ParseRealTimeInfo_4U(JSONObject params, String signalip) {
		if(checkExistedSignal(signalip)==false) return;
//		if("192.168.0.204".equals(signalip)) {
//			System.out.println(params.toJSONString());
//			LogTestServer.WriteRunLog("[4URealtime] - "+signalip+"-"+params.toJSONString());
//		}
		//synchronized(_sync2) {
		allCrosses.get(signalip).setPhaseSessionCurrently4U(params, signalip);
		if(params.containsKey("SignalTime"))
			allCrosses.get(signalip).annuniatorBasicInfo.setTimeInfoHKZXJson(params);
		//}//getInfoStringMain
		
	}
	public static void ParseRealTimeInfo2_4U(JSONObject params, String signalip) {
		if(checkExistedSignal(signalip)==false) return;
		//synchronized(_sync2) {
			//allCrosses.get(signalip).setPhaseTimeCurrentlyHisense(params);
			allCrosses.get(signalip).annuniatorBasicInfo.setTimeInfoHKZXJson(params);
		//}
	}
	public static void ParseRealTimeInfo_Hisense(JSONObject params, String signalip) {
		if(checkExistedSignal(signalip)==false) return;
		//synchronized(_sync2) {
			allCrosses.get(signalip).setPhaseTimeCurrentlyHisense(params);
			allCrosses.get(signalip).annuniatorBasicInfo.setTimeInfoHKZXJson(params);
		//}
	}
	public static void ParseRealTimeInfo_HK(JSONObject params, String signalip) {
		if(checkExistedSignal(signalip)==false) return;
		//synchronized(_sync2) {
			allCrosses.get(signalip).setPhaseTimeCurrentlyHK(params);
			allCrosses.get(signalip).annuniatorBasicInfo.setTimeInfo4UZXJson(params);
		//}
	}
	public static void ParseRealTimeInfo_HK2020(JSONObject params, String signalip) {
		if(checkExistedSignal(signalip)==false) return;
		//synchronized(_sync2) {
			allCrosses.get(signalip).setPhaseTimeCurrentlyHK2020(params);
			allCrosses.get(signalip).annuniatorBasicInfo.setTimeInfoHK2020ZXJson(params);
		//}
	}
	public static void ParseRealTimeInfoTime_Jari(JSONObject params, String signalip) {
		if(checkExistedSignal(signalip)==false) return;
		//synchronized(_sync2) {
			allCrosses.get(signalip).setPhaseTimeCurrentlyJari(params, signalip);
			allCrosses.get(signalip).annuniatorBasicInfo.setTimeInfo4UZXJson(params);
		//}
	}
	public static void ParseRealTimeInfoColor_Jari(JSONObject params, String signalip) {
		if(checkExistedSignal(signalip)==false) return;
		//synchronized(_sync2) {
			allCrosses.get(signalip).setPhaseColorCurrentlyJari(params);
		//}
	}
	protected static void GuardCarInfo_5U(JSONObject params) {
		//synchronized(_sync2) {
			guardCarInfo.setNewGuardCarInfo(params);
		//}
	}
	public static void ParseCountDownInfo_5U(JSONObject params, String signalip) {
		if(checkExistedSignal(signalip)==false) return;
		//synchronized(_sync2) {
			allCrosses.get(signalip).setCountDownCurrently(params);
		//}
	}
	public static void ParseFaultInfo_5U(JSONObject params, String signalip) {
		if(checkExistedSignal(signalip)==false) return;
		//synchronized(_sync2) {
			allCrosses.get(signalip).setCommonTrouble(params);
			int sigid = allCrosses.get(signalip).annuniatorBasicInfo.getSigid();
			int crossid = allCrosses.get(signalip).getCrossId();
			String crossname = allCrosses.get(signalip).getCrossParam_name();
			saveFaultInfo2DB(crossid, sigid, crossname, params);
		//}
	}
	public static void ParseFaultInfo_4U(JSONObject params, String signalip) {
		if(checkExistedSignal(signalip)==false) return;
		//synchronized(_sync2) {
			int sigid = allCrosses.get(signalip).annuniatorBasicInfo.getSigid();
			int crossid = allCrosses.get(signalip).getCrossId();
			String crossname = allCrosses.get(signalip).getCrossParam_name();
			saveFaultInfo2DB4U(crossid, sigid, crossname, signalip, params);
		//}
	}
	public static void ParseCheckTimeFault(JSONObject params, String signalip) {
		if(checkExistedSignal(signalip)==false) return;
		//synchronized(_sync2) {
			int sigid = allCrosses.get(signalip).annuniatorBasicInfo.getSigid();
			String crossname = allCrosses.get(signalip).getCrossParam_name();
			saveCheckTimeFaultInfo2Realtime(sigid, crossname, signalip, params); // 校时错误不存入数据库
		//}
	}
	public static void ParseOfflineStatusCommon(String signalip) {
		if(checkExistedSignal(signalip)==false) return;
		//synchronized(_sync2) {
		int sigid = allCrosses.get(signalip).annuniatorBasicInfo.getSigid();
		int crossid = allCrosses.get(signalip).getCrossId();
		String crossname = allCrosses.get(signalip).getCrossParam_name();
			allCrosses.get(signalip).annuniatorBasicInfo.setOnline(0);
			allCrosses.get(signalip).annuniatorKernelInfo.setOnlineStatus(0);
			
			saveOfflineInfo2Realtime(crossid, sigid, crossname, signalip);
		//}
	}
	public static void ParseOnlineStatusCommon(String signalip) {
		if(checkExistedSignal(signalip)==false) return;
		//synchronized(_sync2) {
		int sigid = allCrosses.get(signalip).annuniatorBasicInfo.getSigid();
		int crossid = allCrosses.get(signalip).getCrossId();
		String crossname = allCrosses.get(signalip).getCrossParam_name();
			allCrosses.get(signalip).annuniatorBasicInfo.setOnline(1);
			allCrosses.get(signalip).annuniatorKernelInfo.setOnlineStatus(1);
			saveOnlineInfo2Realtime(crossid, sigid, crossname, signalip);
		//}
	}
	public static void ParseOnlineStatus_4U(JSONObject params, String signalip) {
		if(checkExistedSignal(signalip)==false) return;
		//synchronized(_sync2) {
			allCrosses.get(signalip).annuniatorBasicInfo.setOnline4UZXJson(params);
		//}
	}
	public static String getSignalServerTime() {
		return getServerTimeInfo();
	}
	public static void ParseSignalTimeCheck(JSONObject params, String signalip) {
		if(checkExistedSignal(signalip)==false) return;
		//synchronized(_sync2) {
			allCrosses.get(signalip).annuniatorBasicInfo.setTimeChk4UZXJson(params);
			//SignalServerTime = allCrosses.get(signalip).annuniatorBasicInfo.sigtimeInfo.getSignalServerTime();
			SignalServerTimeDiff = allCrosses.get(signalip).annuniatorBasicInfo.sigtimeInfo.getSignalServerTimeValue();
		//}
	}
	public static void ParseDetectionData_5U(JSONObject params, String signalip) {
		if(checkExistedSignal(signalip)==false) return;
		//synchronized(_sync2) {
			allCrosses.get(signalip).crossStatusInfo.setCarFlowDataZXJson(params);
			allCrosses.get(signalip).annuniatorBasicInfo.setOnline(1);
			long stime = System.currentTimeMillis();
			saveDetectorData2DB(signalip, params);
			long etime = System.currentTimeMillis();
			if(etime-stime>1000) {
				System.out.printf("ParseDetectionData_5U overtime %d", etime-stime);
			}
		//}
	}
	public static void ParseQueueLength_5U(JSONObject params, String signalip) {
		if(checkExistedSignal(signalip)==false) return;
		//synchronized(_sync2) {
			allCrosses.get(signalip).crossStatusInfo.setQueueLengthZXJson(params);
			allCrosses.get(signalip).annuniatorBasicInfo.setOnline(1);
			saveQueueLengthData2DB(signalip, params);	
		//}
	}
	public static void ParseHandControlInfo_5U(JSONObject params, String signalip) {
		if(checkExistedSignal(signalip)==false) return;
		//synchronized(_sync2) {
			//int sigid = allCrosses.get(signalip).annuniatorBasicInfo.getSigid();
			int crossid = allCrosses.get(signalip).getCrossId();
			String crossname = allCrosses.get(signalip).getCrossParam_name();
			allCrosses.get(signalip).annuniatorKernelInfo.setHandControlInfoZXJson(params, signalip);
			allCrosses.get(signalip).annuniatorBasicInfo.setOnline(1);
			saveHandRemoteData2DB(crossid, crossname, signalip, params);
			
		//}
	}
	public static void Parse4GHeartBeat(JSONObject params, String signalip) {
		if(checkExistedSignal(signalip)==false) return;
		//synchronized(_sync2) {
			int sigid = allCrosses.get(signalip).annuniatorBasicInfo.getSigid();
			int crossid = allCrosses.get(signalip).getCrossId();
			String crossname = allCrosses.get(signalip).getCrossParam_name();
			//saveFaultInfo2DB(crossid, sigid, crossname, params);
			//System.out.println("Parse4GHeartBeat Event - "+params.toJSONString());
			savePowerOffData2DB(crossid, sigid, crossname, signalip, params);
		//}
	}
	public static void setGuardStatusFromPlatform(int direction, boolean bequit, String signalip) {
		if(checkExistedSignal(signalip)==false) return;
		//synchronized(_sync2) {
		if(allCrosses.get(signalip).be3U4UType() && direction == 54) return;
			allCrosses.get(signalip).annuniatorKernelInfo.setPlatformGuardInfo(direction, bequit);
			int crossid = allCrosses.get(signalip).getCrossId();
			String crossname = allCrosses.get(signalip).getCrossParam_name();	
			savePlatformGuard2SMS(crossid, crossname, signalip);
			System.out.println("[GUARDPLATFOMR] crossid="+crossid+" crossname="+crossname);
		//}
	}
	public static void setGuardStatusFromPlatform(int direction, int stepPhase, boolean bequit, String signalip) {
		if(checkExistedSignal(signalip)==false) return;
		//synchronized(_sync2) {
		if(allCrosses.get(signalip).be3U4UType() && direction == 54) return;
			allCrosses.get(signalip).annuniatorKernelInfo.setPlatformGuardInfo(direction, stepPhase, bequit);
			int crossid = allCrosses.get(signalip).getCrossId();
			String crossname = allCrosses.get(signalip).getCrossParam_name();	
			savePlatformGuard2SMS(crossid, crossname, signalip);
			System.out.println("[GUARDPLATFOMR] crossid="+crossid+" crossname="+crossname);
		//}
	}
	public static void setGuardStatusFromPlatform(int direction, boolean bequit, String signalip, int period) {
		if(checkExistedSignal(signalip)==false) return;
		//synchronized(_sync2) {
		if(allCrosses.get(signalip).be3U4UType() && direction == 54) return;
			allCrosses.get(signalip).annuniatorKernelInfo.setPlatformGuardInfo(direction, bequit, period);
			int crossid = allCrosses.get(signalip).getCrossId();
			String crossname = allCrosses.get(signalip).getCrossParam_name();	
			savePlatformGuard2SMS(crossid, crossname, signalip);
		//}
	}
	public static void setGuardStatusFromPlatformHK(String direction, boolean bequit, String signalip) {
		if(checkExistedSignal(signalip)==false) return;
		//synchronized(_sync2) {
			allCrosses.get(signalip).annuniatorKernelInfo.setPlatformGuardInfoHK(direction, bequit);
			int crossid = allCrosses.get(signalip).getCrossId();
			String crossname = allCrosses.get(signalip).getCrossParam_name();	
			savePlatformGuard2SMS(crossid, crossname, signalip);
		//}
	}	
	public static int getGuardStatusFromPlatform(String signalip) {
		if(checkExistedSignal(signalip)==false) return 0;
		return allCrosses.get(signalip).annuniatorKernelInfo.getPlatformGuardInfo();
	}	
	public static int getSignalTypeByIP(String signalip) {
		if(checkExistedSignal(signalip)==false) return 0;
		return allCrosses.get(signalip).getSignalType();
	}
	public static int getSigidByIP(String signalip) {
		if(checkExistedSignal(signalip)==false) return 0;
		return allCrosses.get(signalip).annuniatorBasicInfo.getSigid();
	}
	// 获取实时在线离线状态接口
	public static JSONObject getOnlineStatus(String signalip) {
		JSONObject ret = new JSONObject();
		ret.put("ip", signalip);
		if(checkExistedSignal(signalip)==false) ret.put("result", 0);
		else ret.put("result", allCrosses.get(signalip).annuniatorBasicInfo.getOnline());
		return ret;
	}
	// 获取实时管控状态接口
	public static JSONObject getGuardStatus(String signalip) {
		JSONObject ret = new JSONObject();
		ret.put("ip", signalip);
		if(checkExistedSignal(signalip)==false) ret.put("result", 0);
		else ret.put("result", allCrosses.get(signalip).annuniatorKernelInfo.getCurrentRunningMode());
		return ret;
	}
	protected static boolean checkValidSignal(Signal sigobj) {
		if(sigobj.getNtcip()==null) return false;
		if(sigobj.getNtcip().equals("0")) return true;	// 5U
		if(sigobj.getNtcip().equals("1")) return true;	// 国标
		if(sigobj.getNtcip().equals("2")) return true;	// Ntcip
		if(sigobj.getNtcip().equals("3")) return true;	// 3U
		if(sigobj.getNtcip().equals("4")) return true;	// 4U
		if(sigobj.getNtcip().equals("5")) return true;	// 骏码
		if(sigobj.getNtcip().equals("6")) return true;	// 杰瑞2007
		if(sigobj.getNtcip().equals("7")) return true;	// 海康
		if(sigobj.getNtcip().equals("8")) return true;	// 海信
		if(sigobj.getNtcip().equals("9")) return true;	// 海康v2020
		if(sigobj.getNtcip().equals("A")) return true;	// 大华
		if(sigobj.getNtcip().equals("G")) return true;	//GB2017
		if(sigobj.getNtcip().equals("F")) return true;	//华路易云
		return false;
	}
	protected static boolean checkExistedSignal(String ip) {
		if(allCrosses==null) return false;
		if(allCrosses.isEmpty()) return false;
		return allCrosses.containsKey(ip);
	}
	protected static byte[] getOriginalByteData(JSONArray array) {
		if (array == null)
		{
			System.out.println("getOriginalByteData array == null");
			return null;
		}
		Object[] tmp = array.toArray();
		byte[] ret = new byte[tmp.length];
		//System.out.println("Data Length = "+tmp.length);
		for (int i = 0; i < tmp.length; i++) {
			ret[i] = (byte) Integer.parseInt(tmp[i].toString());
		}
		return ret;
	}
	protected static void saveDetectorData2DB(String signalip, JSONObject jsondata) {
		if(jsondata==null) return;
		//synchronized(_sync) {
			try {
//				byte[] oridata = getOriginalByteData(jsondata.getJSONArray("Bytes"));
//				if(oridata==null) return;
//				CommunicateListenAction.saveDetectionDataByOriginalData(oridata, signalip);
				CommunicateListenAction.saveDetectionData(signalip, jsondata.getJSONArray("DetectionData"));
			}catch(Exception e) {
				//System.out.println("saveDetectorData2DB Exception:"+e.toString());
				e.printStackTrace();
			}
		//}
	}
	protected static void saveDetectionDataGB2017(String ip, JSONObject dataobj) {
		if(dataobj == null) return;
		if(dataobj.containsKey("FlowArray")==false) return;
		JSONArray alldata = dataobj.getJSONArray("FlowArray");
		if(alldata==null || alldata.size()==0) return;
		for(int i=0;i<alldata.size();i++) {
			JSONObject item = alldata.getJSONObject(i);
			if(item==null)continue;
			int idx = item.getIntValue("idx");
			int value = item.getIntValue("value");
			if(value==0) continue;
			DetectorDBItem dataitem = DetectorInfo2DB.createNewItem();
			dataitem.sigip = ip;
			dataitem.time = (int)(new Date().getTime()/1000);
			dataitem.speed = 0;
			dataitem.flow = value;
			dataitem.occupancy = 0;
			dataitem.density = 0;
			dataitem.vehicleLength = 0;
			dataitem.vehicleBig = 0;
			dataitem.vehicleMiddle = 0;
			dataitem.vehicleSmall = 0;
			dataitem.detectorno = idx;
			dataitem.queueLength = 0;
			dataitem.vehicleTimespan = 0;
			dataitem.isQueueLength = 0;
			DetectorInfo2DB.addDetectorInfoDBItem(dataitem);
			//System.out.println("saveDetectionData for ip = "+ip);
		}
	}
	protected static void saveQueueLengthData2DB(String signalip, JSONObject jsondata) {		
		if(jsondata==null) return;
		//synchronized(_sync) {
			try {
				byte[] oridata = getOriginalByteData(jsondata.getJSONArray("Bytes"));
				if(oridata==null) return;
				CommunicateListenAction.saveQueueLengthDataByOriginalData(oridata, signalip);
			}catch(Exception e) {
				e.printStackTrace();
			}
		//}
	}
	protected static void saveGreenLosingChannel(int crossid, int ctrlmode, int schemeid, int phaseid, String eastchans, String westchans, String southchans, String northchans) {
		//synchronized(_sync) {
			try {
				try {
					//System.out.println("******saveGreenLosingChannel enter");
					
					GreenLosingChannelItem item = GreenLosingChannelInfo.createNewItem();
					item.crossid = crossid;
					item.ctrlmode = ctrlmode;
					item.schemeid = schemeid;
					item.phaseid = phaseid;
					item.eastchans = eastchans;
					item.westchans = westchans;
					item.southchans = southchans;
					item.northchans = northchans;
					GreenLosingChannelInfo.addGreenLosingInfoDBItem(item);
					
//					AdGreenlosingChanneltableAction channelGreenLosingAction = new AdGreenlosingChanneltableAction();
//					channelGreenLosingAction.AddGreenLosingItem(crossid, ctrlmode, schemeid, phaseid, eastchans, westchans, southchans, northchans);
					//System.out.println("******saveGreenLosingChannel ok");
				}catch(Exception e2) {
					System.out.println("saveRemoteControlInfo e2 exception="+e2.toString());
				}
			}catch(Exception e) {
				e.printStackTrace();
			}
		//}
	}
	protected static void saveGreenLosingPhase(int crossid, int ctrlmode, int schemeid, String phases) {
		//synchronized(_sync) {
			try {
				try {
					//System.out.println("******saveGreenLosingPhase enter");
					
					GreenLosingPhaseInfoItem item = GreenLosingPhaseInfo.createNewItem();
					item.crossid = crossid;
					item.ctrlmode = ctrlmode;
					item.schemeid = schemeid;
					item.phases = phases;
					
					GreenLosingPhaseInfo.addGreenLosingPhaseInfoItem(item);
					
//					AdGreenlosingPhasetableAction phaseGreenLosingAction = new AdGreenlosingPhasetableAction();
//					phaseGreenLosingAction.AddGreenLosingItem(crossid, ctrlmode, schemeid, phases);
	
					//System.out.println("******saveGreenLosingPhase ok");
				}catch(Exception e2) {
					System.out.println("saveRemoteControlInfo e2 exception="+e2.toString());
				}
			}catch(Exception e) {
				e.printStackTrace();
			}
		//}
	}
	protected static void saveHandRemoteData2DB(int crossid, String crossname, String signalip, JSONObject jsondata) {
		if(jsondata==null) {
			System.out.println("saveHandRemoteData2DB jsondata = null");
			return;
		}
		//synchronized(_sync) {
			try {
				byte[] oridata = getOriginalByteData(jsondata.getJSONArray("Bytes"));
				if(oridata==null) {
					System.out.println("saveHandRemoteData2DB jsondata.getJSONArray(Bytes) = null");
					return;
				}
				ownHandControlInfo handControlInfo = new ownHandControlInfo(oridata);
				//CommunicateListenAction.saveHandRemoteDataByOriginalData(oridata, signalip);
				
				try {
					AlphaRemoteGuardEventAction guardEventAction = new AlphaRemoteGuardEventAction();
					String fmtmsg=String.format("%s-%s:%s ", crossname, signalip, handControlInfo.getHandControlInfoMore());//System.out.println("saveRemoteControlInfo 002");
					System.out.println(fmtmsg);
					RemoteInfoItem item = RemoteInfo2DB.createNewItem();
					item.infotime = new Date();
					item.message = fmtmsg;
					item.remoteID = handControlInfo.getHandControlId();
					RemoteInfo2DB.addRemoteInfoDBItem(item);
					
					//guardEventAction.SaveGuardInfo2DB(new Date(), fmtmsg, handControlInfo.getHandControlId());//System.out.println("saveRemoteControlInfo 004");
					
					AlphaAlarmPhoneNumberAction phonenumber = new AlphaAlarmPhoneNumberAction();
					String faultType = "3001";//"HandRemote";
					List<String> validnumbers = phonenumber.getValidPhoneNumberListByCrossIdAndType(crossid, faultType);
					CommunicateListenAction.smsMessageBuffer.setSmsMessage(handControlInfo.getHandControlInfoMore(), crossname, validnumbers, 2);	
					if(validnumbers == null) return;
					if(validnumbers.size()==0) return;
									
				}catch(Exception e2) {
					System.out.println("saveRemoteControlInfo e2 exception="+e2.toString());
				}
			}catch(Exception e) {
				e.printStackTrace();
			}
		//}
	}
	protected static void savePlatformGuard2SMS(int crossid, String crossname, String signalip) {
		//synchronized(_sync) {
			try {
				if(checkExistedSignal(signalip)==false) return;
				String guardInfo = allCrosses.get(signalip).annuniatorKernelInfo.getPlatformGuardInfoSMS();
				if("".equals(guardInfo)) return;
				try {
					AlphaRemoteGuardEventAction guardEventAction = new AlphaRemoteGuardEventAction();
					String fmtmsg=String.format("%s-%s ", crossname, guardInfo);//System.out.println("saveRemoteControlInfo 002");
					
					AlphaAlarmPhoneNumberAction phonenumber = new AlphaAlarmPhoneNumberAction();
					String faultType = "3002";//"Platform";
					List<String> validnumbers = phonenumber.getValidPhoneNumberListByCrossIdAndType(crossid, faultType);
					CommunicateListenAction.smsMessageBuffer.setSmsMessage(guardInfo, crossname, validnumbers, 2);	
					if(validnumbers == null) return;
					if(validnumbers.size()==0) return;
									
				}catch(Exception e2) {
					e2.printStackTrace();
					//System.out.println("savePlatformGuard2SMS e2 exception="+e2.toString()+e2.);
				}
			}catch(Exception e) {
				e.printStackTrace();
			}
		//}
	}
	protected static void savePowerOffData2DB(int crossid, int sigid, String crossname, String signalip, JSONObject jsondata) {
		if(jsondata==null) return;
		//synchronized(_sync) {
			try {
				byte[] oridata = getOriginalByteData(jsondata.getJSONArray("Byte_10"));
				if(oridata==null) return;
				int ret = CommunicateListenAction.savePowerOffDataByOriginalData(oridata, signalip);
				String eventcontent="";
				String troubletime="";
				boolean resolved = false;
				Date now = new Date();
				SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
				if(ret==0) {
					eventcontent="信号机电源断开";
					//eventcontent="设备电源断开";
					troubletime=formatter.format(now);
					resolved = false;
				}else if(ret==1) {
					eventcontent="路口总电源断开";
					troubletime=formatter.format(now);
					resolved = false;
				}else if(ret==2) {
					eventcontent="信号机电源断电已恢复";
					//eventcontent="设备电源断电已恢复";
					troubletime=formatter.format(now);
					resolved = true;
				}else if(ret==3) {
					eventcontent="路口总电源断电已恢复";
					troubletime=formatter.format(now);
					resolved = true;
				}
				System.out.println("PowerOff Eventcontent="+eventcontent);
				if(resolved==false) {
					allCrosses.get(signalip).annuniatorBasicInfo.setOnline(0);
					allCrosses.get(signalip).annuniatorBasicInfo.setPowerStatus(0);
					allCrosses.get(signalip).annuniatorKernelInfo.setOnlineStatus(0);
				}else {
					allCrosses.get(signalip).annuniatorBasicInfo.setPowerStatus(1);
				}
				allCrosses.get(signalip).annuniatorKernelInfo.setPowerOffTrouble(9, eventcontent, troubletime, resolved);
				
				
				int childno = 3;
				int faulttype = 905;
				long solve = 0;
				long eventtime = 0;
				if(resolved) {
					solve = now.getTime()/1000 + 28800;
					eventtime = now.getTime()/1000 + 28800;
				}else {
					eventtime = now.getTime()/1000 + 28800;
				}
				String Eventcontent = eventcontent;
				
				FaultDBItem item = FaultInfo2DB.CreateNewItem();
				item.sigid = sigid; 
				item.eventcode = String.valueOf(faulttype);
				item.eventno = String.valueOf(faulttype);
				item.eventtime = Integer.valueOf((int) eventtime);
				item.eventvalue = "";
				item.solvetime = Integer.valueOf((int) solve);
				item.eventchildno = String.valueOf(childno);
				item.eventcontent = Eventcontent;
				FaultInfo2DB.addFaultDBItem(item);
				
				//CommonService commService = getCommonServiceFromBean();
				//commService.UpdateSignalEvent(sigid, String.valueOf(faulttype),String.valueOf(faulttype), Integer.valueOf((int) eventtime), "",Integer.valueOf((int) solve), String.valueOf(childno), Eventcontent);

				AlphaAlarmPhoneNumberAction phonenumber = new AlphaAlarmPhoneNumberAction();
				String faultType = "4002";//"Power";
				List<String> validnumbers = phonenumber.getValidPhoneNumberListByCrossIdAndType(crossid, faultType);
				System.out.println("PowerOff SMS ready "+validnumbers);
				CommunicateListenAction.smsMessageBuffer.setSmsMessage(Eventcontent, crossname, validnumbers, resolved?0:1);				
				if(validnumbers == null) {
					System.out.println("validnumbers == null");
					return;
				}
				if(validnumbers.size()==0) {
					System.out.println("validnumbers.size()==0");
					return;
				}

			}catch(Exception e) {
				e.printStackTrace();
			}
		//}
	}
	protected static int get5UFaultTypeByGB2017Type(int faultType) {
		if(faultType==0x10) return 36;	// 信号灯报警
		if(faultType==0x30) return 35;	// 检测器报警
		if(faultType==0x40) return 37;	// 设备故障报警
		if(faultType==0x60) return 38;	// 工作环境异常
		if(faultType==300) return 34;
		return 34;
	}
	protected static void saveFaultInfo2DBGB2017(int crossid, int sigid, String crossname, String signalip, int faultType2, String faultinfo, String smsAlarmType) {
		try {
			if(faultinfo==null)return;
			if(faultinfo.length()==0) return;

			int childno = 10;	// 后续根据实际调整
			int faulttype = get5UFaultTypeByGB2017Type(faultType2);
			boolean isResolved = false;
			Date now = new Date();
			long solve = 0;
			long eventtime = 0;
			if(isResolved) {
				solve = 8*60*60+now.getTime()/1000;
			}else {
				eventtime = 8*60*60+now.getTime()/1000;
			}
			String Eventcontent = faultinfo;
			
			FaultDBItem item = FaultInfo2DB.CreateNewItem();
			item.sigid = sigid; 
			item.eventcode = String.valueOf(faulttype);
			item.eventno = String.valueOf(faulttype);
			item.eventtime = Integer.valueOf((int) eventtime);
			item.eventvalue = "";
			item.solvetime = Integer.valueOf((int) solve);
			item.eventchildno = String.valueOf(childno);
			item.eventcontent = Eventcontent;
			FaultInfo2DB.addFaultDBItem(item);
			
			//CommonService commService = getCommonServiceFromBean();
			//commService.UpdateSignalEvent(sigid, String.valueOf(faulttype),String.valueOf(faulttype), Integer.valueOf((int) eventtime), "",Integer.valueOf((int) solve), String.valueOf(childno), Eventcontent);
			SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
			allCrosses.get(signalip).annuniatorKernelInfo.setCommonTrouble4URunningMode(childno, Eventcontent, formatter.format(now), isResolved);					
			
			AlphaAlarmPhoneNumberAction phonenumber = new AlphaAlarmPhoneNumberAction();
			String faultType = smsAlarmType;//"4U";
			List<String> validnumbers = phonenumber.getValidPhoneNumberListByCrossIdAndType(crossid, faultType);
			System.out.println("saveFaultInfo2DBGB2017 faultType - "+faultType+" Eventcontent="+Eventcontent+" phonenumbers:"+validnumbers);
			CommunicateListenAction.smsMessageBuffer.setSmsMessage(Eventcontent, crossname, validnumbers, isResolved?0:1);
			if(validnumbers == null) return;
			if(validnumbers.size()==0) return;
			
			
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	protected static String saveFaultInfo2DB(int crossid, int sigid, String crossname, JSONObject jsondata) {
		if(jsondata==null) return "";
		//synchronized(_sync) {
			try {
				//System.out.println("saveFaultInfo2DB - "+crossname);
				byte[] oridata = getOriginalByteData(jsondata.getJSONArray("Bytes"));
				if(oridata==null) return "";
				ownFaultInfoUploadEntry faultStatus2 = new ownFaultInfoUploadEntry(oridata);
				int childno = faultStatus2.GetChildNum();
				int faulttype = faultStatus2.GetFaultTypeDB(0);
				long solve = faultStatus2.GetEventResolveTime();
				long eventtime = faultStatus2.GetEventTime();
				String Eventcontent = faultStatus2.GetEventContent();
				//System.out.println("saveFaultInfo2DB - "+Eventcontent);
				if("".equals(Eventcontent)) return "";
				if("保留".equals(Eventcontent)) return "";
				
				FaultDBItem item = FaultInfo2DB.CreateNewItem();
				item.sigid = sigid; 
				item.eventcode = String.valueOf(faulttype);
				item.eventno = String.valueOf(faulttype);
				item.eventtime = Integer.valueOf((int) eventtime);
				item.eventvalue = "";
				item.solvetime = Integer.valueOf((int) solve);
				item.eventchildno = String.valueOf(childno);
				item.eventcontent = Eventcontent;
				FaultInfo2DB.addFaultDBItem(item);
				
				//CommonService commService = getCommonServiceFromBean();
				//commService.UpdateSignalEvent(sigid, String.valueOf(faulttype),String.valueOf(faulttype), Integer.valueOf((int) eventtime), "",Integer.valueOf((int) solve), String.valueOf(childno), Eventcontent);
				//if(faultStatus2.isSMSInfo()) {
				if(faultStatus2.getSmsAlarmType()!=null && faultStatus2.getSmsAlarmType().length()>0) {
					//System.out.println("saveFaultInfo2DB SMS - "+crossname);
					AlphaAlarmPhoneNumberAction phonenumber = new AlphaAlarmPhoneNumberAction();
					String faultType = faultStatus2.getSmsAlarmType();
					//if(faultStatus2.isBootInfo())faultType = "Reboot";
					
					List<String> validnumbers = phonenumber.getValidPhoneNumberListByCrossIdAndType(crossid, faultType);
					System.out.println("saveFaultInfo2DB faultType - "+faultType+" Eventcontent="+Eventcontent+" phonenumbers:"+validnumbers);
					CommunicateListenAction.smsMessageBuffer.setSmsMessage(Eventcontent, crossname, validnumbers, faultStatus2.isResotred()?0:1);
					if(validnumbers == null) {
						System.out.println("saveFaultInfo2DB validnumbers == null ");
						return Eventcontent;
					}
					if(validnumbers.size()==0) {
						System.out.println("saveFaultInfo2DB validnumbers.size()==0 ");
						return Eventcontent;
					}
					
				}
				return Eventcontent;
			}catch(Exception e) {
				e.printStackTrace();
			}
		//}
		return "";
	}
	protected static void saveFaultInfo2DB4U(int crossid, int sigid, String crossname, String signalip, JSONObject jsondata) {
		if(jsondata==null) return;
		//synchronized(_sync) {
			try {
				byte[] oridata = getOriginalByteData(jsondata.getJSONArray("Bytes"));
				if(oridata==null) return;
				sbQueryAFaultEntry entry = new sbQueryAFaultEntry(oridata);
				if(entry.IsValid()) {
					sbQueryAFaultEntry.FaultInfo2 faultinfo=entry.getFaultInfo2();
					int childno = faultinfo.getTypeTo5U();
					int faulttype = 912;
					boolean isResolved = entry.IsResolved();
					Date now = new Date();
					long solve = 0;
					long eventtime = 0;
					if(isResolved) {
						solve = 8*60*60+now.getTime()/1000;
					}else {
						eventtime = 8*60*60+now.getTime()/1000;
					}
					String Eventcontent = faultinfo.GetFaultInfo();
					if("".equals(Eventcontent)) return;
					
					FaultDBItem item = FaultInfo2DB.CreateNewItem();
					item.sigid = sigid; 
					item.eventcode = String.valueOf(faulttype);
					item.eventno = String.valueOf(faulttype);
					item.eventtime = Integer.valueOf((int) eventtime);
					item.eventvalue = "";
					item.solvetime = Integer.valueOf((int) solve);
					item.eventchildno = String.valueOf(childno);
					item.eventcontent = Eventcontent;
					FaultInfo2DB.addFaultDBItem(item);
					
					//CommonService commService = getCommonServiceFromBean();
					//commService.UpdateSignalEvent(sigid, String.valueOf(faulttype),String.valueOf(faulttype), Integer.valueOf((int) eventtime), "",Integer.valueOf((int) solve), String.valueOf(childno), Eventcontent);
					SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
					allCrosses.get(signalip).annuniatorKernelInfo.setCommonTrouble4URunningMode(childno, Eventcontent, formatter.format(now), isResolved);					
					
					AlphaAlarmPhoneNumberAction phonenumber = new AlphaAlarmPhoneNumberAction();
					//String faultType = "4U";
					//List<String> validnumbers = phonenumber.getValidPhoneNumberListByCrossIdAndType(crossid, faultType);
					List<String> validnumbers = phonenumber.getValidPhoneNumberListByCrossIdAndType(crossid, faultinfo.getSmsAlarmType());
					CommunicateListenAction.smsMessageBuffer.setSmsMessage(Eventcontent, crossname, validnumbers, isResolved?0:1);
					if(validnumbers == null) return;
					if(validnumbers.size()==0) return;
					
				}
			}catch(Exception e) {
				e.printStackTrace();
			}
		//}
	}
	protected static void saveCheckTimeFaultInfo2DB(int sigid, String crossname, String signalip, JSONObject jsondata) {
		if(jsondata==null) return;
		//synchronized(_sync) {
			try {
				int childno = 10;
				int faulttype = 903;
				boolean isResolved = false;
				Date now = new Date();
				long solve = 0;
				long eventtime = 0;
				if(isResolved) {
					solve = 8*60*60+now.getTime()/1000;
				}else {
					eventtime = 8*60*60+now.getTime()/1000;
				}
				String Eventcontent = "连续校时失败";
				CommonService commService = getCommonServiceFromBean();
				commService.UpdateSignalEvent(sigid, String.valueOf(faulttype),String.valueOf(faulttype), Integer.valueOf((int) eventtime), "",Integer.valueOf((int) solve), String.valueOf(childno), Eventcontent);
				SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
				allCrosses.get(signalip).annuniatorKernelInfo.setCorrectTimeTrouble(formatter.format(now));
			}catch(Exception e) {
				e.printStackTrace();
			}
		//}
	}
	// 					sigid	faulttype	eventtime	solvetime	childno	eventcontent
	// ChecktimeFault	--		903			--			--			10		连续校时故障
	// CommonFault		--		--			--			--			--		--
	// 4U				--		912			--			--			--		--
	// Power			--		905			--			--			3		--
	// HandControl		存单独数据库，不再存入故障数据库
//	protected static void SaveFaultInfo2DB() {
//		
//	}
	protected static void saveCheckTimeFaultInfo2Realtime(int sigid, String crossname, String signalip, JSONObject jsondata) {
		if(jsondata==null) return;
		//synchronized(_sync) {
			try {
				Date now = new Date();
				//String Eventcontent = "连续校时失败";
				//CommonService commService = getCommonServiceFromBean();
				//commService.UpdateSignalEvent(sigid, String.valueOf(faulttype),String.valueOf(faulttype), Integer.valueOf((int) eventtime), "",Integer.valueOf((int) solve), String.valueOf(childno), Eventcontent);
				SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
				allCrosses.get(signalip).annuniatorKernelInfo.setCorrectTimeTrouble(formatter.format(now));
			}catch(Exception e) {
				e.printStackTrace();
			}
		//}
	}
	protected static void saveOfflineInfo2Realtime(int crossid, int sigid, String crossname, String signalip) {
		try {
			Date now = new Date();
			SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
			allCrosses.get(signalip).annuniatorKernelInfo.setOfflineTrouble(formatter.format(now));
			// 保存数据库并发送短信
			long eventtime = 8*60*60+now.getTime()/1000;
			FaultDBItem item = FaultInfo2DB.CreateNewItem();
			item.sigid = sigid; 
			item.eventcode = "17";
			item.eventno = "17";
			item.eventtime = Integer.valueOf((int) eventtime);
			item.eventvalue = "";
			item.solvetime = 0;
			item.eventchildno = "1";
			item.eventcontent = crossname + "离线";
			FaultInfo2DB.addFaultDBItem(item);			
			
			AlphaAlarmPhoneNumberAction phonenumber = new AlphaAlarmPhoneNumberAction();
			String faultType = "1001";//"4U";
			List<String> validnumbers = phonenumber.getValidPhoneNumberListByCrossIdAndType(crossid, faultType);
			CommunicateListenAction.smsMessageBuffer.setSmsMessage("离线", crossname, validnumbers, 1);	
			if(validnumbers == null) return;
			if(validnumbers.size()==0) return;
					
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	protected static void saveOnlineInfo2Realtime(int crossid, int sigid, String crossname, String signalip) {
		try {
			Date now = new Date();
			SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
			allCrosses.get(signalip).annuniatorKernelInfo.setOnlineTrouble(formatter.format(now));
			// 保存数据库并发送短信
			long eventtime = 8*60*60+now.getTime()/1000;
			FaultDBItem item = FaultInfo2DB.CreateNewItem();
			item.sigid = sigid; 
			item.eventcode = "17";
			item.eventno = "17";
			item.eventtime = Integer.valueOf((int) eventtime);
			item.eventvalue = "";
			item.solvetime = Integer.valueOf((int) eventtime);
			item.eventchildno = "1";
			item.eventcontent = crossname + "上线";
			FaultInfo2DB.addFaultDBItem(item);			
			
			AlphaAlarmPhoneNumberAction phonenumber = new AlphaAlarmPhoneNumberAction();
			String faultType = "1001";//"4U";
			List<String> validnumbers = phonenumber.getValidPhoneNumberListByCrossIdAndType(crossid, faultType);
			CommunicateListenAction.smsMessageBuffer.setSmsMessage("上线", crossname, validnumbers, 0);	
			System.out.println("saveOnlineInfo2Realtime faultType - "+faultType+" phonenumbers:"+validnumbers);
			if(validnumbers == null) return;
			if(validnumbers.size()==0) return;
					
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	protected static void saveHandControl2DB(String ip) {
		
	}
	protected static void saveGuardInfo2Log(String ip) {
		
	}
	protected static void sendData2AnnuniatorServer(String data) {

	}
	protected static CommonService getCommonServiceFromBean() {
		ApplicationContext context = MyApplicationContextUtil.getContext();
		CommonService commService = (CommonService) context.getBean("CommonService");
		return commService;
	}
	protected static void debugInfo(String info) {
		System.out.printf("*SignalListenServer* StatusSetAllDevices deviceNums=%d\r\n", allCrosses.size());		
		for(String Key : allCrosses.keySet()) {
			System.out.println("Device ip="+allCrosses.get(Key).getCrossParam_ip());
			System.out.println("Device ip2="+allCrosses.get(Key).getAnnuniatorBasicInfo().getIp4G());
		}
	}
}
