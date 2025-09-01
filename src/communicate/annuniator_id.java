package communicate;

import java.util.Date;
import java.util.List;
import java.util.Map;

import com.smp.sysSet.domain.Signal;

public class annuniator_id {
	public annuniator_id()
	{
		online=new Annuniator_status_online();
		trouble=new Annuniator_status_trouble();
		Date date_init = new Date(1970-1900, 1, 1);//zx-- 
		rcvTime=date_init;//zx-- 在构造函数中初始化
	}
	public Annuniator_status_online online;
	public Annuniator_status_trouble trouble;
	public int id;
//	public int sigid;
//	public int getSigid() {
//		return sigid;
//	}
//	public void setSigid(int sigid) {
//		this.sigid = sigid;
//	}
	private String ntcip;//zx--20210227 添加变量
	public String ip;
	public String ip4G;
	public String getIp4G() {
		if(ip4G==null) return "";
		return ip4G;
	}
	public void setIp4G(String ip4g) {
		ip4G = ip4g;
	}
	public String remoteIp="";
	//public Date troubleTime;
	protected Date rcvTime;
	protected Date rcvTime4G;
	//public int OnlineTestTimes=0;//zx--
	protected EventTrigger event_onoff=new EventTrigger();	//0=init, 1=on event, 2=off event
	protected EventTrigger event_onoff_4G=new EventTrigger();	//0=init, 1=on event, 2=off event    //zx--20210227 添加变量
	
	public void setId(int _id){//zx--20210227 修改函数
		if(_id<=0) return;
		id=_id;
		List<Signal> allsignal = CommunicateListenAction.getSignallist();
		for (int i = 0; i < allsignal.size(); i++) {
			if(allsignal.get(i).getSigid() == _id) {
				ntcip = allsignal.get(i).getNtcip();
				break;
			}
		}
	}
	public int getId(){return id;}
	public String getNtcip(){return ntcip;}//zx--20210227 添加函数
	public void setIp(String _ip){ip=_ip;event_onoff.ip = _ip;event_onoff_4G.ip = _ip;}//zx--20210227 修改函数
	public String getIp(){return ip;}
	public void setRemoteIp(String remip){
		remoteIp=remip;
		if(remoteIp!=null) {
			if(remoteIp.length()>4) {
				Date timenow=new Date();
				setRcvTime4G(timenow);
				online.set4GOnline(true);
			}
		}
	}
	public String getRemoteIp(){
		getStatus4G(new Date());
		return this.remoteIp;
//		if(getStatus4G(new Date())) return this.remoteIp;
//		return "";
	}
	public int getOfflineStatusEvent() {
		return event_onoff.getEvent();
	}
	public int getOfflineStatusEvent_4G() {//zx--20210227 添加函数
		return event_onoff_4G.getEvent();
	}
	
	public void setRcvTime(Date rcvtm){rcvTime=rcvtm;}
	public void setRcvTime4G(Date rcvtm) {rcvTime4G=rcvtm;}
	public boolean getStatus4G(Date curtime) {//zx--20210227 修改函数
		if(rcvTime4G==null) return false;
		long diff=(curtime.getTime()-rcvTime4G.getTime())/1000;
		//System.out.println("Diff time-- "+diff);
		if(diff>=0 && diff<60*2)//2分钟之内有过记录，则报告信号机4G在线
		{
			event_onoff_4G.setCurrentStatus(1,"4G");
			return online.get4GOnline();
		}
		else
		{
			event_onoff_4G.setCurrentStatus(0,"4G");
			online.set4GOnline(false);
			return false;
		}
	}
	/*void setTriggerEvent() {
		if(is4Gonline==false&&online==false) {
			event_onoff.setCurrentStatus(0,"光纤");
		}
		else {
			event_onoff.setCurrentStatus(1,"光纤");
		}
	}*/
	public boolean getStatus(Date curtime){//zx--20210227 修改函数
		//System.out.println("Curtime-- "+curtime.getTime());
		//System.out.println("Lasttime-- "+rcvTime.getTime());
		if("3".equals(getNtcip()) || "4".equals(getNtcip())) {
			return online.getOnline();
		}
		else {
			long diff=(curtime.getTime()-rcvTime.getTime())/1000;
			//System.out.println("Diff time-- "+diff);
			if(diff>=0 && diff<60*2)//2分钟之内有过记录，则报告信号机在线
			{
				event_onoff.setCurrentStatus(1,"光纤");
				return online.getOnline();
			}
			else
			{
				event_onoff.setCurrentStatus(0,"光纤");
				online.setOnline(false);
				return false;
			}
		}
	}
	
	public void setStatus_3_4U(int status) {//zx--20210227 添加函数
		if(status == 1) {
			event_onoff.setCurrentStatus(1,"光纤");
			online.setOnline(true);
		}
		else{
			event_onoff.setCurrentStatus(0,"光纤");
			online.setOnline(false);
		}
	}
	public String getTroubleStringCommon() {
		return trouble.getTroubleInfo();
	}
	public String getTroubleString(){
		return trouble.getTroubleInfoWithTime();
	}
	public Map getTroubleStringStd(){
		return trouble.getTroubleInfoWithTimeStd();
	}
	public boolean isNewTrouble() {
		Date curtime = new Date();
		Date rcvTime = trouble.getTroubleTime();
		if(curtime==null || rcvTime==null) return false;
		long diff=(curtime.getTime()-rcvTime.getTime())/1000;
		if(diff>=0 && diff<60*5)//5分钟之内有过故障
		{
			return true;
		}
		else
		{
			return false;
		}
    }
}
