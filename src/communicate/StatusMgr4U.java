package communicate;

import java.util.List;

import com.smp.common.UtilTool;
import com.smp.sysSet.domain.Signal;
import com.smp.test.SMSFunction;

public class StatusMgr4U extends Thread{
	public void run()
	{
		super.run();
		try
		{
			System.out.println("4U Status Monitor thread");
			CommunicateListenAction cla = new CommunicateListenAction();
			List<Signal> allsignal=cla.getSignallist();
			int sleeponce=0;
			while(true)
			{
				if(allsignal.size()==0)allsignal=cla.getSignallist();
				else
				{
					for(int i=0;i<allsignal.size();i++)
					{
						if(allsignal.get(i).getNtcip()==null)continue;
						if(allsignal.get(i).getNtcip().equals("3")==true || allsignal.get(i).getNtcip().equals("4")==true)
						{
							String ip=allsignal.get(i).getIp();
							if(ip==null)continue;
							int id=allsignal.get(i).getSigid();
							if(id<=0)continue;
							//allsignal.get(i).
							//CommunicateListenAction.setStatus_3_4U(allsignal.get(i).getSigid(), 1);
							boolean ret=false;
							System.out.println("*******************ping "+ip+" "+i+"/"+allsignal.size());
							if(ip.indexOf("0.0.")==0) {
								CommunicateListenAction.setStatus_3_4U(allsignal.get(i).getSigid(), 0);
								continue;
							}
							for(int j=0;j<3;j++) {
								ret = UtilTool.pingServer(ip == null ? "" : ip, 10);
								if(ret)break;
							}
							if(ret==true)
							{
								CommunicateListenAction.SetAnnuniatorStatus(id, ip);	
								CommunicateListenAction.setStatus_3_4U(allsignal.get(i).getSigid(), 1);//zx--20210227 添加
							}
							else {
//								if(ip.equals("192.168.0.81"))CommunicateListenAction.setStatus_3_4U(allsignal.get(i).getSigid(), 0);
//								else if(ip.equals("192.168.0.79"))CommunicateListenAction.setStatus_3_4U(allsignal.get(i).getSigid(), 0);
//								else if(ip.equals("192.168.0.80"))CommunicateListenAction.setStatus_3_4U(allsignal.get(i).getSigid(), 0);
//								else if(ip.equals("192.168.1.75"))CommunicateListenAction.setStatus_3_4U(allsignal.get(i).getSigid(), 0);
//								else if(ip.equals("192.168.0.60"))CommunicateListenAction.setStatus_3_4U(allsignal.get(i).getSigid(), 0);
//								else if(ip.equals("192.168.0.61"))CommunicateListenAction.setStatus_3_4U(allsignal.get(i).getSigid(), 0);
//								else if(ip.equals("192.168.0.62"))CommunicateListenAction.setStatus_3_4U(allsignal.get(i).getSigid(), 0);
//								else if(ip.equals("192.168.0.63"))CommunicateListenAction.setStatus_3_4U(allsignal.get(i).getSigid(), 0);
//								else if(ip.equals("192.168.0.64"))CommunicateListenAction.setStatus_3_4U(allsignal.get(i).getSigid(), 0);
//								else 
									CommunicateListenAction.setStatus_3_4U(allsignal.get(i).getSigid(), 0);//zx--20210227 添加
							}
							Thread.sleep(1000);
							sleeponce=1;
						}
						try {
							SMSFunction.sendSmsInfo();
							//SMSFunction.try2sendOneSms();
							//SMSFunction.try2sendOneSmsByMqtt();
						}catch(Exception e) {
							System.out.println("try2sendOneSms Exception: "+e.toString());
						}
						if(sleeponce==0)Thread.sleep(10);
						sleeponce=0;
					}
				}
				Thread.sleep(5000);
			}
		}
		catch(InterruptedException e)
		{
			e.printStackTrace();
		}		
	}

}
