package com.smp.base;

import org.apache.struts2.ServletActionContext;

import com.smp.sysSet.domain.Signal;
import com.smp.sysSet.serviceImpl.SignalService;

import communicate.ownCommand.ownCommunicateCore;
import communicate.smpCommunicate.ownSignal;

public class SignalBaseAction extends BaseAction{
	private static final long serialVersionUID = 1L;
	

	protected String OKMESSAGE = "ok";    //������������
	
	protected  static ownCommunicateCore core = ownCommunicateCore.getCore("192.168.0.28", 161);	
	protected ownSignal ownsignal ;
	
	
	//�����źŻ�
	private void ConnectSignal(String ip, Integer port) throws Exception {
		core.Open();
		
		// �����źŻ����ʹ��Զ���źŻ��ַ����ָ���˿��Լ�ͨ���ں�
		ownsignal = ownSignal.getSignal(ip, port, core );
	}
	
	protected void Connect() throws Exception{
		int id= Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID"));
		String ip="";
		Integer port= 1111;
		
		Signal signal = new SignalService().FindById(id);
		ip = signal.getIp();
		
		ConnectSignal(ip, port);
	}
	
	public String signalread() throws Exception {
		Connect();
		if (getJsonObjects() == null){			
			signalreadtoDB();
		}else{	
			signalreadtoView();		
		}
		return OKMESSAGE;
	}

	protected void signalreadtoDB() throws Exception {
		
	}
	protected void signalreadtoView() throws Exception {
		
	}
	
	public String signalwrite() throws Exception {
		Connect();
		if (getJsonObjects() == null){			
			signalwritefromDB();
		}else{	
			signalwritefromView();		
		}
		return OKMESSAGE;
	}

	protected void signalwritefromDB() throws Exception {
		
	}
	protected void signalwritefromView() throws Exception {
		
	}
	
	
	protected void ListpageInAction() throws Exception {
		
	}

	protected void AddpageInAction() throws Exception {
		
	}
	
	protected void EditpageInAction() throws Exception {
		
	}

	protected void AddInAction() throws Exception {		
		
	}

	protected void UpdateInAction() throws Exception {
		
	}
	
	protected void DelInAction() throws Exception {
		
	}
	
	protected void LoadInAction() throws Exception {
		
	}
	
	protected void LoadJsonListInAction() throws Exception {
		
	}
	
	protected void LoadJsonInitInAction() throws Exception {
		
	}
	
	protected void LoadJsonBusinessInAction() throws Exception {
		
	}
	
	protected void LoadListInAction() throws Exception {
		
	}
	
	protected void LoadInitInAction() throws Exception {
		
	}
	
	protected void LoadBusinessInAction() throws Exception {
		
	}

	protected void LoadGisInAction() throws Exception {
		
	}

	protected void LoadGisbackInAction() throws Exception {
		
	}

	protected void LoadGisleftInAction() throws Exception {
		
	}
	
	protected void LoadGisrightInAction() throws Exception {
		
	}

	protected void LoadGislistInAction() throws Exception {
		
	}

}
