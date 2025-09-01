package serverInfo;

import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

import javax.servlet.http.HttpServletRequest;
import org.apache.struts2.interceptor.ServletRequestAware;
import org.dom4j.DocumentException;
import org.dom4j.io.SAXReader;
import org.jdom2.Document;
import org.jdom2.Element;
import org.jdom2.JDOMException;
import org.jdom2.input.SAXBuilder;

import com.smp.base.BaseAction;

public class ServerInfo extends BaseAction implements ServletRequestAware {
	private static final long serialVersionUID = -2935007868903382201L;
	private HttpServletRequest request;
//	public static String FilePath = System.getProperty("user.dir")
//			+ "/../webapps/SignalListenServer/Resources/ServerInfo/ServerInfo.xml";	// Windows环境使用该定义
//	public static String FilePath = System.getProperty("user.dir")
//			+ "/webapps/SignalListenServer/Resources/ServerInfo/ServerInfo.xml";	// Linux 环境使用该定义
	public static String FilePath = Paths.get(
		    System.getProperty("catalina.home"),
		    //"..",
		    "webapps",
		    "SignalListenServer",
		    "Resources",
		    "ServerInfo",
		    "ServerInfo.xml"
		).normalize().toString();
//	public static String FilePath = System.getProperty("user.dir")
	//		+ "/../webapps/SignalListenServer/Resources/ServerInfo/ServerInfo.xml";
	public ServerInfo() {
		// this.getServletContext().
		// application.getRealPath("/");
		// this.request = arg0;
		// String root = System.getProperty("search.root");
		// System.out.println(root);
		// FilePath =root+"Resources/ServerInfo/ServerInfo.xml";
	}

	// BaiduYun Function Field Start
	public static BaiduYunParams getBaiduYunParams() {
		try {
			SAXBuilder sb = new SAXBuilder();
			Document doc = sb.build(FilePath);
			Element root = doc.getRootElement().getChild("BaiduYun");
			if(root == null) return null;
			BaiduYunParams param = new BaiduYunParams();
			param.enable = Integer.parseInt(root.getChildText("Enable"));
			param.allow2baidu = Integer.parseInt(root.getChildText("AllowBaidu"));
			param.allow2Amap = Integer.parseInt(root.getChildText("AllowAMap"));
			param.ak = root.getChildText("AccessKey");
			param.testAk = root.getChildText("TestAccessKey");
			param.trafficLampUrl = root.getChildText("TrafficLampUrl");
			param.mqttserver = root.getChildText("CloudMqttServerIP");
			param.amap_sourcename = root.getChildText("SourceName");
			param.amap_adcode = root.getChildText("DataADCode");
			param.amap_datakey = root.getChildText("DataKey");
			param.amap_lampurl = root.getChildText("TrafficLampUrlAmap");
			return param;
		} catch (Exception e) {
			System.out.println("BaiduYunParams Exception:" + e.toString());
		}
		return null;
	}
	// BaiduYun Function Field End
	
	// 4G in Video 模式
	public static int get4GInVideoMode() {
		int ret = 0;
		try {
			SAXBuilder sb = new SAXBuilder();
			Document doc = sb.build(FilePath);
			Element root = doc.getRootElement();
			ret = Integer.parseInt(root.getChildText("Mode4GVideo"));
		} catch (Exception e) {
			System.out.println("getSmsMode Exception:" + e.toString());
		}
		return ret;
	}
	
	// SMS FUNCTION FIELD START
	public static int getSmsMode() {
		int ret = 0;
		try {
			SAXBuilder sb = new SAXBuilder();
			Document doc = sb.build(FilePath);
			Element root = doc.getRootElement();
			ret = Integer.parseInt(root.getChildText("SmsMode"));
		} catch (Exception e) {
			System.out.println("getSmsMode Exception:" + e.toString());
		}
		return ret;
	}

	public static String getSmsServerIP() {
		String smsServerIP = new String();
		try {
			SAXBuilder sb = new SAXBuilder();
			Document doc = sb.build(FilePath);
			Element root = doc.getRootElement();
			smsServerIP = root.getChildText("SmsServerIP");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return smsServerIP;
	}

	public static String getSameSmsInterval() {// zx--20210219 添加函数
		String sameSmsInterval = new String();
		try {
			SAXBuilder sb = new SAXBuilder();
			Document doc = sb.build(FilePath);
			Element root = doc.getRootElement();
			sameSmsInterval = root.getChildText("SameSmsInterval");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return sameSmsInterval;
	}
	
	public static int getSmsIntervalFilter() {
		int ret = 0;
		try {
			SAXBuilder sb = new SAXBuilder();
			Document doc = sb.build(FilePath);
			Element root = doc.getRootElement();
			ret = Integer.parseInt(root.getChildText("SmsIntervalFilter"));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return ret;
	}
	public static int getSmsPowerOffTempAQ() {
		int ret = 0;
		try {
			SAXBuilder sb = new SAXBuilder();
			Document doc = sb.build(FilePath);
			Element root = doc.getRootElement();
			ret = Integer.parseInt(root.getChildText("SmsAqTempPowerOff"));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return ret;
	}
	public static String getSmsAccountName() {
		String smsAccountName = new String();
		try {
			SAXBuilder sb = new SAXBuilder();
			Document doc = sb.build(FilePath);
			Element root = doc.getRootElement();
			smsAccountName = root.getChildText("SmsAccountName");
		} catch (Exception e) {
			System.out.println("get SMS AccountName Exception:" + e.toString());
		}
		return smsAccountName;
	}

	public static String getSmsAccountPassword() {
		String smsAccountPassword = new String();
		try {
			SAXBuilder sb = new SAXBuilder();
			Document doc = sb.build(FilePath);
			Element root = doc.getRootElement();
			smsAccountPassword = root.getChildText("SmsAccountPassword");
		} catch (Exception e) {
			System.out.println("get SMS AccountPassword Exception:" + e.toString());
		}
		return smsAccountPassword;
	}

	public static String[] getSmsReceiverList() {
		String[] smsReceiverList = null;
		String smsReceivers = new String();
		try {
			SAXBuilder sb = new SAXBuilder();
			Document doc = sb.build(FilePath);
			Element root = doc.getRootElement();
			smsReceivers = root.getChildText("SmsReceiversList");
			smsReceiverList = smsReceivers.split(";");
		} catch (Exception e) {
			System.out.println("get SMS ReceiverList Exception:" + e.toString());
		}
		return smsReceiverList;
	}
	public static boolean getSMSTimeValidCheck() {
		
		try {
			SAXBuilder sb = new SAXBuilder();
			Document doc = sb.build(FilePath);
			Element root = doc.getRootElement();
			int disable = Integer.parseInt(root.getChildText("SmsDisableTime"));
			if(disable == 0) return true;
			else {
				Element child = root.getChild("SmsDisableTime");
				// 获取时间段
				String begin = child.getAttributeValue("begin");
				String end = child.getAttributeValue("end");
				
				if(timeInField(begin, end)) return false;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return true;
	}
	protected static boolean timeInField(String begin, String end) {
		if(begin==null || end == null) return false;
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");
		LocalTime startTime = LocalTime.parse(begin, formatter);
		LocalTime endTime = LocalTime.parse(end, formatter);
		// 获取当前时间
		LocalTime currentTime = LocalTime.now();
		// 检查当前时间是否在规定的时间段之内
        if (currentTime.isAfter(startTime) && currentTime.isBefore(endTime)) {
            System.out.println("当前时间在规定的时间段之内。");
            return true;
        } else {
            System.out.println("当前时间不在规定的时间段之内。");
            return false;
        }
	}
	// SMS FUNCTION FIELD END
	// 读取服务器IP
	public static String getServerIP() {
		String serverIP = new String();
		try {
			// 读取XML
			SAXBuilder sb = new SAXBuilder();
			Document doc = sb.build(FilePath);
			Element root = doc.getRootElement();
			serverIP = root.getChildText("ServerIP");
		} catch (Exception e) {

		}
		return serverIP;
	}

	// 读取服务器端口
	public static int getServerPort() {
		int serverPort = 0;
		try {
			// 读取XML
			SAXBuilder sb = new SAXBuilder();
			Document doc = sb.build(FilePath);
			Element root = doc.getRootElement();
			serverPort = Integer.parseInt(root.getChildText("ServerPort"));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return serverPort;
	}

	// 读取服务器监听端口
	public static int getServerListenPort() {
		int serverListenPort = 0;
		try {
			// 读取XML
			SAXBuilder sb = new SAXBuilder();
			Document doc = sb.build(FilePath);
			Element root = doc.getRootElement();
			serverListenPort = Integer.parseInt(root.getChildText("ServerListenPort"));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return serverListenPort;
	}

	public static int getServerBsatchPortMin() {
		int serverListenPort = 0;
		try {
			// 读取XML
			SAXBuilder sb = new SAXBuilder();
			Document doc = sb.build(FilePath);
			Element root = doc.getRootElement();
			serverListenPort = Integer.parseInt(root.getChildText("ServerBsatchPortMin"));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return serverListenPort;
	}

	public static int getServerBsatchPortMax() {
		int serverListenPort = 0;
		try {
			// 读取XML
			SAXBuilder sb = new SAXBuilder();
			Document doc = sb.build(FilePath);
			Element root = doc.getRootElement();
			serverListenPort = Integer.parseInt(root.getChildText("ServerBsatchPortMax"));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return serverListenPort;
	}

	// 读取信号机端口
	public static int getSignalPort() {
		int signalPort = 0;
		try {
			// 读取XML
			SAXBuilder sb = new SAXBuilder();
			Document doc = sb.build(FilePath);
			Element root = doc.getRootElement();
			signalPort = Integer.parseInt(root.getChildText("SignalPort"));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return signalPort;
	}

	public static String getStatusServerIP() {
		String serverIP = new String();
		try {
			// 读取XML
			SAXBuilder sb = new SAXBuilder();
			Document doc = sb.build(FilePath);
			Element root = doc.getRootElement();
			serverIP = root.getChildText("StatusServerIP");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return serverIP;
	}

	// 读取状态服务器端口
	public static int getStatusServerPort() {
		int statusServerPort = 0;
		try {
			// 读取XML
			SAXBuilder sb = new SAXBuilder();
			Document doc = sb.build(FilePath);
			Element root = doc.getRootElement();
			statusServerPort = Integer.parseInt(root.getChildText("StatusServerPort"));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return statusServerPort;
	}

	// 读取信号机NTCIP端口
	public static int getSignalNTCIPPort() {
		int signalPort = 0;
		try {
			// 读取XML
			SAXBuilder sb = new SAXBuilder();
			Document doc = sb.build(FilePath);
			Element root = doc.getRootElement();
			signalPort = Integer.parseInt(root.getChildText("SignalNTCIPPort"));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return signalPort;
	}

	// 读取本机NTCIP端口
	public static int getServerNTCIPPort() {
		int signalPort = 0;
		try {
			// 读取XML
			SAXBuilder sb = new SAXBuilder();
			Document doc = sb.build(FilePath);
			Element root = doc.getRootElement();
			signalPort = Integer.parseInt(root.getChildText("ServerNTCIPPort"));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return signalPort;
	}

	public static int getServerChkTime() {
		int ret = 0;
		try {
			SAXBuilder sb = new SAXBuilder();
			Document doc = sb.build(FilePath);
			Element root = doc.getRootElement();
			ret = Integer.parseInt(root.getChildText("ServerChkTime"));
		} catch (Exception e) {
			System.out.println("getServerChkTime4U - " + e.toString());
		}
		return ret;
	}

	public static String getMqttServerIP() {
		String ret = new String();
		try {
			SAXBuilder sb = new SAXBuilder();
			Document doc = sb.build(FilePath);
			Element root = doc.getRootElement();
			ret = root.getChildText("MqttServerIP");
		} catch (Exception e) {
			System.out.println("MqttServerIP - " + e.toString());
		}
		return ret;
	}

	public static String getMqttServerIP2() {
		String ret = new String();
		try {
			SAXBuilder sb = new SAXBuilder();
			Document doc = sb.build(FilePath);
			Element root = doc.getRootElement();
			ret = root.getChildText("MqttServerIP2");
		} catch (Exception e) {
			System.out.println("MqttServerIP2 - " + e.toString());
		}
		return ret;
	}

	public static String getWebSocketServerIP() {
		String ret = new String();
		try {
			SAXBuilder sb = new SAXBuilder();
			Document doc = sb.build(FilePath);
			Element root = doc.getRootElement();
			ret = root.getChildText("WebSocketServerAddressEx");
		}catch(Exception e) {
			System.out.println("getWebSocketServerIP Exception - "+e.toString());
		}
		return ret;
	}
	public static int getWebSocketServerPort() {
		int ret = 0;
		try {
			SAXBuilder sb = new SAXBuilder();
			Document doc = sb.build(FilePath);
			Element root = doc.getRootElement();
			ret = Integer.parseInt(root.getChildText("WebSocketServerPortEx"));
		}catch(Exception e) {
			System.out.println("getWebSocketServerPort Exception - "+e.toString());
		}
		return ret;
	}
	public static int getWebSocketListenPort() {
		int ret = 0;
		try {
			SAXBuilder sb = new SAXBuilder();
			Document doc = sb.build(FilePath);
			Element root = doc.getRootElement();
			ret = Integer.parseInt(root.getChildText("WebSocketListenPort"));
		}catch(Exception e) {
			System.out.println("getWebSocketListenPort Exception - "+e.toString());
		}
		return ret;
	}
	public static int getAnnuniatorUDPListenPort() {
		int ret = 0;
		try {
			SAXBuilder sb = new SAXBuilder();
			Document doc = sb.build(FilePath);
			Element root = doc.getRootElement();
			ret = Integer.parseInt(root.getChildText("AnnuniatorUDPListenPort"));
		}catch(Exception e) {
			System.out.println("getAnnuniatorUDPListenPort Exception - "+e.toString());
		}
		return ret;
	}
	public static int getTimeoutMS() {
		int ret = 0;
		try {
			SAXBuilder sb = new SAXBuilder();
			Document doc = sb.build(FilePath);
			Element root = doc.getRootElement();
			ret = Integer.parseInt(root.getChildText("TimeoutMs"));
		}catch(Exception e) {
			System.out.println("getTimeoutMS Exception - "+e.toString());
		}
		return ret;
	}
	public void setServletRequest(HttpServletRequest arg0) {
		// this.request = arg0;
		// FilePath =request.getRealPath("Resources//ServerInfo//ServerInfo.xml");
	}

}
