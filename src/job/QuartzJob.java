package job;

import java.util.List;

import com.smp.common.processtask.SignalBufferManager;
import com.smp.common.processtask.WebSignalBufferManager;
import com.smp.sysSet.domain.Signal;
import com.smp.test.DBSaveThread;
import com.smp.test.MqttV3Sender;
import com.smp2.annuniatorService.toolsZX.CommunicationManager;
import com.smp2.collections.StatusSetAllDevices;

import Annuniator.SchemeSource.MqttAction;
import Annuniator.SchemeSource.SimulatorSecurityWorker;
import Annuniator.StandardModeA.SchemeManager;
import MartinCloudLibrary.CloudsManager.AmapCloud.AmapCloudTrafficData_Basic;
import MartinCloudLibrary.CloudsManager.BaiduCloud.BaiduCloudTrafficData_Basic;
import communicate.CommunicateListenAction;
import communicate.SingleStatusModel;
import dataServer.mqtt.MqttExchangeSvr;
import serverInfo.BaiduYunParams;
import serverInfo.ServerInfo;
import template.threadMonitor.ThreadRebootable;
// Version k04.m02.s51r - 4U故障多于255条将清空
// Version k04.m02.s52r - 修复了5U信号机很多时，不能正常读取数据的问题，（暂时未使用）增加了一个Netty线程处理实时数据
// Version k04.m03.sxx - 增加与张玺信号机服务程序双端口通讯
// Version k04.m03.s06r - 修复一些异常报告问题，在张玺服务超时的情况下，不再频繁报异常
// Version k04.m03.s07r - 修复了流量数据秒级的时间精度问题，数据库需增加存储过程
// Version k04.m04.s23r - 修复了实时状态
// Version k04.m04.s25r - 增加了百度数据上传
// Version k04.m04.s80r - 使用nofify机制去处理与信号机服务程序交互的数据，增加了短信时段控制
// Version K04.m05.s01b - 增加ntcip支持架构
// Version K04.m05.s02b - 增加GB2017管控和实时支持
// Version k04.m07.s05 - 增加基础信息-车道表
// Version k04.m07.s06 - 增加警卫路线区域过滤
// Version k05.m01.s01 - 关键版本更新，修改基础网络实现的逻辑
// Version k05.m01.s02 - 短信分类功能，增加数据表
// Version k05.m01.s03 - 增加华路易云2017支持
// Version k05.m01.s04 - 删除所有冲突的库，json改用fastjson
// Version k05.m01.s05 - 支持视频网4G
public class QuartzJob {
	private static String versionInfoBeta = "k05.m02.s04.25.08.01 SignalListener Service - Customer Points Sequences";
	private static String rstartFlag = "unstarted";
	private static String rstartFlag4U = "unstarted";
	private static String mqttstartFlag4U = "unstarted";
	private static String websocketClientThreadStarted = "unstarted";
	private static String dbsaveThreadStarted = "unstarted";
	private static String simulatorFlag = "unstarted";
	private static String mqttWorkerFlag = "unstarted";
	private static boolean shutdownHookRegistered = false;

	private void decoderFunction() throws Exception {
		LicenseDecoderSB decoder = new LicenseDecoderSB();
		if (decoder.getFile()) {
			System.out.println("authority ok");
			// isRegistered=true;
		} else {
			System.out.println("authority failed");
			return;
		}
	}

	public void work() throws Exception {
		System.out.println(versionInfoBeta);

		Thread.sleep(5000);
		if("unstarted".equals(dbsaveThreadStarted)) {
			dbsaveThreadStarted = "started";
			try {
				// 第一次启动时注册关闭钩子（只注册一次）
	            if (!shutdownHookRegistered) {
	                Runtime.getRuntime().addShutdownHook(new Thread(() -> {
	                    System.out.println("应用关闭，停止信号机缓冲系统...");
	                    WebSignalBufferManager.stopSystem("应用关闭");
	                }));
	                shutdownHookRegistered = true;
	            }
	            
	            // 原来：SignalBufferManager.startSystem();
	            // 改为：
	            String result = WebSignalBufferManager.startSystem();
	            System.out.println("启动结果: " + result);
				System.out.println("DBSaveThread Work Start");
				DBSaveThread dbsaveThread = new DBSaveThread();
				Thread t2 = new Thread(dbsaveThread);
				t2.setDaemon(true);
				t2.start();
			}catch(Exception e) {
				dbsaveThreadStarted = "unstarted";
				e.printStackTrace();
			}
		}
		if ("unstarted".equals(websocketClientThreadStarted)) {
			websocketClientThreadStarted = "started";
			System.out.println("CommunicationManager Work Start");
			//WebSocketClientCommunicate wsClientCommu = new WebSocketClientCommunicate();
			//wsClientCommu.Start();
			CommunicationManager.currentUsedCommunicate.Start();
		}
		if (rstartFlag4U.equals("unstarted")) {
			try {
				System.out.println("StatusSetAllDevices Work Start");
				{
					rstartFlag4U = "started";
					StatusSetAllDevices allDev = new StatusSetAllDevices();
					// StatusSetAllDevices.updateAllDevices();
					allDev.start();
				}
			} catch (Exception e) {
				rstartFlag4U = "unstarted";
				e.printStackTrace();
			}
		}
		if (mqttstartFlag4U.equals("unstarted")) {
			mqttstartFlag4U = "started";
			//Mqtt4RealtimeStatusEvent mqttThread = new Mqtt4RealtimeStatusEvent();
			MqttV3Sender sender = new MqttV3Sender();
			//MqttV3Receiver receiver = new MqttV3Receiver();
			try {
				Thread t1 = new Thread(sender);
				t1.setDaemon(true);
				//Thread t2 = new Thread(receiver);
				t1.start();
				//t2.start();
			} catch (Exception e) {
				System.out.println("Thread(mqttThread) Exception : " + e.toString());
			}
		} else {

		}
//		if(mqttWorkerFlag.equals("unstarted")) {
//			mqttWorkerFlag = "started";
//			// Mqtt接收线程启动 MqttExchangeSvr
//			MqttExchangeSvr mqttWorker = new MqttExchangeSvr();
//			ThreadRebootable threadrebootable = new ThreadRebootable(mqttWorker);
//			Thread t = new Thread(threadrebootable);
//			t.setUncaughtExceptionHandler((_t, e) -> {
//				System.out.println("Mqtt接收线程发生未处理的异常，进行重启...");
//				e.printStackTrace();
//				threadrebootable.restartThread();
//			});
//			t.start();
//		}
		if(mqttWorkerFlag.equals("unstarted")) {
		    mqttWorkerFlag = "started";
		    // Mqtt接收线程启动 MqttExchangeSvr
		    MqttExchangeSvr mqttWorker = new MqttExchangeSvr();
		    
		    // 直接启动线程，不使用ThreadRebootable
		    Thread t = new Thread(() -> {
		        try {
		            System.out.println("MQTT工作线程启动");
		            mqttWorker.init();
		            
		            while(true) {
		                try {
		                    mqttWorker.run();
		                } catch(Exception e) {
		                    System.out.println("MQTT工作线程执行异常: " + e.getMessage());
		                    e.printStackTrace();
		                    // 出现异常后休眠一段时间再继续
		                    Thread.sleep(5000);
		                }
		            }
		        } catch(Exception e) {
		            System.out.println("MQTT工作线程初始化失败: " + e.getMessage());
		            e.printStackTrace();
		            
		            // 清理资源
		            try {
		                mqttWorker.close();
		            } catch(Exception ce) {
		                System.out.println("关闭MQTT资源时出错: " + ce.getMessage());
		            }
		        }
		    });
		    
		    t.setDaemon(true); // 设置为守护线程，主程序退出时自动结束
		    t.start();
		    System.out.println("MQTT工作线程已启动");
		}
		if("unstarted".equals(simulatorFlag)) {
			simulatorFlag = "started";		
			try {
				//SimulatorWorker simulatorWorker = new SimulatorWorker();
				BaiduYunParams baiduYun = ServerInfo.getBaiduYunParams();
				SimulatorSecurityWorker simulatorWorker = new SimulatorSecurityWorker();
				if(baiduYun!=null) {
					MqttAction.setBroker(baiduYun.mqttserver);
					BaiduCloudTrafficData_Basic.setBeAllowSend(baiduYun.getAllow2Baidu());
					BaiduCloudTrafficData_Basic.setTrafficLampUrl(baiduYun.trafficLampUrl);
					AmapCloudTrafficData_Basic.setBeAllowSend(baiduYun.getAllow2Amap(), baiduYun.amap_sourcename, baiduYun.amap_adcode, baiduYun.amap_datakey, baiduYun.amap_lampurl);
					SchemeManager.setAk(baiduYun.ak);
					//SchemeManager.setAk(baiduYun.testAk);
					System.out.println("~~~~~baiduYun.enable="+baiduYun.enable+" baiduYun.trafficLampUrl="+baiduYun.trafficLampUrl+ " baiduYun.ak"+baiduYun.ak);
				}
				simulatorWorker.start();
			}catch(Exception e) {
				//SimulatorWorker.interrupted();
				//simulatorFlag = "unstarted";
				e.printStackTrace();
			}	
		}
	}

	public int getValidTimeDiff(List<Signal> signallist) {
		for (int i = 0; i < signallist.size(); i++) {
			Signal o = signallist.get(i);
			if (o.getTimeAsBasicFlag() == 1) {
				SingleStatusModel model = CommunicateListenAction.GetSingleStatusModel(o.getIp());
				return model.getSignalTimeDiffCur();
			}
		}
		return 0;
	}

	public void WorkSetTime() throws Exception {
		LicenseDecoderSB decoder = new LicenseDecoderSB();
		if (decoder.getFile()) {
			System.out.println("authority ok");
			// isRegistered=true;
		} else {
			System.out.println("authority failed");
			return;
		}
	}
}