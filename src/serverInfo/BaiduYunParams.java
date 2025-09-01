package serverInfo;

public class BaiduYunParams {
	public int enable;
	public String testAk = null;
	public String ak = null;
	public String trafficLampUrl = null;
	public String mqttserver = null;
	public int allow2baidu;
	public int allow2Amap;
	public String amap_sourcename;
	public String amap_adcode;
	public String amap_datakey;
	public String amap_lampurl;
	public boolean getAllow2Baidu() {
		if(enable == 1) {
			if(allow2baidu==1)  return true;
		}
		return false;
	}
	public boolean getAllow2Amap() {
		if(enable == 1) {
			if(allow2Amap==1)  return true;
		}
		return false;
	}
}
