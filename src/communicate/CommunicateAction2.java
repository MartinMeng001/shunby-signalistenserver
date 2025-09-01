package communicate;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Vector;

import javax.servlet.http.HttpServletRequest;

//import net.sf.json.JSONObject;

import org.apache.struts2.ServletActionContext;
import org.apache.struts2.interceptor.ServletRequestAware;

import serverInfo.ServerInfo;

import com.alibaba.fastjson.JSONObject;
import com.smp.base.BaseAction;
import com.smp.sysSet.domain.Signal;
import com.smp.sysSet.domain.Signallights;
import com.smp.sysSet.domain.Signalscheme;
import com.smp.sysSet.domain.Signalstagetable;

import com.smp.sysSet.serviceImpl.CommonService;

import com.smp.sysSet.domain.Signalvmscontent;
import com.smp.sysSet.serviceImpl.CommonService;
import com.smp.sysSet.serviceImpl.SignalExoutputService;
import com.smp.sysSet.serviceImpl.SignalService;
import com.smp.sysSet.serviceImpl.SignallightsService;
import com.smp.sysSet.serviceImpl.SignalschemeService;
import communicate.ntcipCommand.ntcipControlSchemeConfigurationSetAnswer;
import communicate.ownCommand.ownCommunicateCore;
import communicate.ownCommand.ownControlSchemeConfigurationEntry;
import communicate.ownCommand.ownControlSchemeConfigurationSetAnswer;
import communicate.ownCommand.ownLanePassage;
import communicate.ownCommand.ownOutputConfigurationEntry;
import communicate.ownCommand.ownSignalBaseInformationEntry;
import communicate.ownCommand.ownCmdSignalBaseInformation.ownSignalBaseInformationCommand;
import communicate.ownCommand.ownCommandBase.ownOperationObject;
import communicate.ownCommand.ownControlSchemeConfigurationEntry.ownControlSchemeControlMode;
import communicate.ownCommand.ownControlSchemeConfigurationEntry.ownPhaseConfiguration;
import communicate.smpCommunicate.ntcipSignal;
import communicate.smpCommunicate.ownSignal;
import AcutatedForitop.acuted;
import AcutatedForitop.start;

public class CommunicateAction2 extends BaseAction implements ServletRequestAware {

	private static final long serialVersionUID = -2935007868903382201L;

	
	private boolean res;
	private ControlPlanTransform planTransform;
	
	private static String ownIP=ServerInfo.getServerIP();
	private static Integer ownPort=ServerInfo.getServerPort();
	private static Integer ownNtcipPort=ServerInfo.getServerNTCIPPort();
	private static Integer SignalNtcipPort = ServerInfo.getSignalNTCIPPort();
	private static Integer SignalownPort ;
	private String SignalIP;

	public  static ownCommunicateCore owncore = ownCommunicateCore.getCore(ServerInfo.getServerIP(), ServerInfo.getServerPort());	

	private void setOutputConfiguration(ControlPlanTransform planTransform, ownOutputConfigurationEntry OutputConfiguration )
	{
		try
		{
			planTransform.output_map[0][0]=(byte)OutputConfiguration.NorthPassage1.getIndex();
			planTransform.output_map[0][1]=(byte)OutputConfiguration.NorthPassage2.getIndex();
			planTransform.output_map[0][2]=(byte)OutputConfiguration.NorthPassage3.getIndex();
			planTransform.output_map[0][3]=(byte)OutputConfiguration.NorthPassage4.getIndex();
			planTransform.output_map[0][4]=(byte)OutputConfiguration.NorthPassage5.getIndex();
			planTransform.output_map[0][5]=(byte)OutputConfiguration.NorthPassage6.getIndex();
			planTransform.output_map[0][6]=(byte)OutputConfiguration.NorthPassage7.getIndex();
			planTransform.output_map[0][7]=(byte)OutputConfiguration.NorthPassage8.getIndex();
			
			planTransform.output_map[1][0]=(byte)OutputConfiguration.EastPassage1.getIndex();
			planTransform.output_map[1][1]=(byte)OutputConfiguration.EastPassage2.getIndex();
			planTransform.output_map[1][2]=(byte)OutputConfiguration.EastPassage3.getIndex();
			planTransform.output_map[1][3]=(byte)OutputConfiguration.EastPassage4.getIndex();
			planTransform.output_map[1][4]=(byte)OutputConfiguration.EastPassage5.getIndex();
			planTransform.output_map[1][5]=(byte)OutputConfiguration.EastPassage6.getIndex();
			planTransform.output_map[1][6]=(byte)OutputConfiguration.EastPassage7.getIndex();
			planTransform.output_map[1][7]=(byte)OutputConfiguration.EastPassage8.getIndex();
			
			planTransform.output_map[2][0]=(byte)OutputConfiguration.SouthPassage1.getIndex();
			planTransform.output_map[2][1]=(byte)OutputConfiguration.SouthPassage2.getIndex();
			planTransform.output_map[2][2]=(byte)OutputConfiguration.SouthPassage3.getIndex();
			planTransform.output_map[2][3]=(byte)OutputConfiguration.SouthPassage4.getIndex();
			planTransform.output_map[2][4]=(byte)OutputConfiguration.SouthPassage5.getIndex();
			planTransform.output_map[2][5]=(byte)OutputConfiguration.SouthPassage6.getIndex();
			planTransform.output_map[2][6]=(byte)OutputConfiguration.SouthPassage7.getIndex();
			planTransform.output_map[2][7]=(byte)OutputConfiguration.SouthPassage8.getIndex();
			
			planTransform.output_map[3][0]=(byte)OutputConfiguration.WestPassage1.getIndex();
			planTransform.output_map[3][1]=(byte)OutputConfiguration.WestPassage2.getIndex();
			planTransform.output_map[3][2]=(byte)OutputConfiguration.WestPassage3.getIndex();
			planTransform.output_map[3][3]=(byte)OutputConfiguration.WestPassage4.getIndex();
			planTransform.output_map[3][4]=(byte)OutputConfiguration.WestPassage5.getIndex();
			planTransform.output_map[3][5]=(byte)OutputConfiguration.WestPassage6.getIndex();
			planTransform.output_map[3][6]=(byte)OutputConfiguration.WestPassage7.getIndex();
			planTransform.output_map[3][7]=(byte)OutputConfiguration.WestPassage8.getIndex();
			
		}
		catch ( Exception ex )
		{
		}
	}
	
	// 2.8
	private ownControlSchemeConfigurationEntry getControlSchemeConfiguration( ownControlSchemeControlMode QueryMode, int SchemeNo )
	{
		try
		{
			owncore.Open();
			ownSignal signal  = ownSignal.getSignal(SignalIP, SignalownPort, owncore ) ;//new ownSignal( SignalIP, SignalownPort, owncore );	
			ownOutputConfigurationEntry op=signal.getOutputConfiguration();
			communicate.ntcipCommand.NtcipComm ntcipComm = new communicate.ntcipCommand.NtcipComm();
			ntcipComm.init(ownIP,ownNtcipPort,SignalIP,SignalNtcipPort);
			planTransform= new ControlPlanTransform();
			
			if(op.getSucceed()){
				setOutputConfiguration(planTransform,op);
			}
			else{
				for (int i=0;i<4;i++)
				{
					planTransform.output_map[i][0]=1;
					planTransform.output_map[i][1]=2;
					planTransform.output_map[i][2]=3;
					planTransform.output_map[i][3]=4;
					planTransform.output_map[i][4]=5;
				}
			}
			planTransform.ntcipInitOutputConfig();
			ownControlSchemeConfigurationEntry ret=new ownControlSchemeConfigurationEntry(new byte[]{3,8});
			ret.ControlMode=QueryMode;
			ret.SchemeNo=SchemeNo;
			if(QueryMode==ownControlSchemeControlMode.Timing){
				res=planTransform.ntcipGetFixedTimePlan(SchemeNo);
				if(res){
					Vector<communicate.ControlPlanTransform.OwnFixedTimePhaseConfig> PhaseConfigurations= planTransform.fixedTimePlan.phaseInfo;
					for(int i=0;i<PhaseConfigurations.size();i++){
						ControlPlanTransform.OwnFixedTimePhaseConfig phConfig =  PhaseConfigurations.get(i);
						ownPhaseConfiguration p=ret.NewPhaseConfiguration();
				
						p.PhaseGreenTime = phConfig.PhaseGreenTime;					
						p.GreenFlashTime = phConfig.GreenFlashTime;
						p.YellowTime = phConfig.YellowTime;
						p.RedTime = phConfig.RedTime;
						p.PedestrianSlowTime = phConfig.PedestrianSlowTime;
						p.PedestrianEarlyTime = phConfig.PedestrianEarlyTime;
						p.PedestrianGreenTime = phConfig.PedestrianGreenTime;
						p.PedestrianGreenFlashTime = phConfig.PedestrianGreenFlashTime;
						p.NorthLightGroup = new ownLanePassage( ((int)phConfig.output[0] & 0xFF) );
						p.EastLightGroup = new ownLanePassage( ((int)phConfig.output[1] & 0xFF) );
						p.SouthLightGroup = new ownLanePassage( ((int)phConfig.output[2] & 0xFF) );
						p.WestLightGroup = new ownLanePassage( ((int)phConfig.output[3] & 0xFF) );
						
						
						p.PedestrianButtonActivated = phConfig.PedestrianButtonActivated ;
						ret.PhaseConfigurations.add( p );
						}
					}
			}
			else if(QueryMode==ownControlSchemeControlMode.Sensing){
				res=planTransform.ntcipGetActuatedPlan(SchemeNo);
				if(res){
					Vector<communicate.ControlPlanTransform.OwnActuatedPhaseConfig> PhaseConfigurations= planTransform.actuatedPlan.phaseInfo;
					for(int i=0;i<PhaseConfigurations.size();i++){
						ControlPlanTransform.OwnActuatedPhaseConfig phConfig =  PhaseConfigurations.get(i);
						ownPhaseConfiguration p=ret.NewPhaseConfiguration();
						
					    p.MinimumGreen=phConfig.MinimumGreen;
					    p.MaximumGreen=phConfig.MaximumGreen;
					    p.InductionInterval=phConfig.InductionInterval;
						p.GreenFlashTime = phConfig.GreenFlashTime;
						p.YellowTime = phConfig.YellowTime;
						p.RedTime = phConfig.RedTime;
						p.PedestrianSlowTime = phConfig.PedestrianSlowTime;
						p.PedestrianEarlyTime = phConfig.PedestrianEarlyTime;
						p.PedestrianGreenTime = phConfig.PedestrianGreenTime;
						p.PedestrianGreenFlashTime = phConfig.PedestrianGreenFlashTime;
						p.NorthLightGroup = new ownLanePassage( ((int)phConfig.output[0] & 0xFF) );
						p.EastLightGroup = new ownLanePassage( ((int)phConfig.output[1] & 0xFF) );
						p.SouthLightGroup = new ownLanePassage( ((int)phConfig.output[2] & 0xFF) );
						p.WestLightGroup = new ownLanePassage( ((int)phConfig.output[3] & 0xFF) );
						
						
						p.PedestrianButtonActivated = phConfig.PedestrianButtonActivated ;
						ret.PhaseConfigurations.add( p );
						}
					}
			}
			else if(QueryMode==ownControlSchemeControlMode.LineCoordination){
				res=planTransform.ntcipGetLineCoordinatePlan(SchemeNo);
				if(res){
					Vector<communicate.ControlPlanTransform.OwnLineCoordinatePhaseConfig> PhaseConfigurations= planTransform.lineCoordinatePlan.phaseInfo;
					for(int i=0;i<PhaseConfigurations.size();i++){
						ControlPlanTransform.OwnLineCoordinatePhaseConfig phConfig =  PhaseConfigurations.get(i);
						ownPhaseConfiguration p=ret.NewPhaseConfiguration();
						
						p.PhaseGreenTime = phConfig.PhaseGreenTime;	
						p.GreenFlashTime = phConfig.GreenFlashTime;
					    p.CoordinationPhase=phConfig.CoordinationPhase;
					    p.PhaseDifference=phConfig.PhaseDifference;			
						p.YellowTime = phConfig.YellowTime;
						p.RedTime = phConfig.RedTime;
						p.PedestrianSlowTime = phConfig.PedestrianSlowTime;
						p.PedestrianEarlyTime = phConfig.PedestrianEarlyTime;
						p.PedestrianGreenTime = phConfig.PedestrianGreenTime;
						p.PedestrianGreenFlashTime = phConfig.PedestrianGreenFlashTime;
						p.NorthLightGroup = new ownLanePassage( ((int)phConfig.output[0] & 0xFF) );
						p.EastLightGroup = new ownLanePassage( ((int)phConfig.output[1] & 0xFF) );
						p.SouthLightGroup = new ownLanePassage( ((int)phConfig.output[2] & 0xFF) );
						p.WestLightGroup = new ownLanePassage( ((int)phConfig.output[3] & 0xFF) );
						
						
						p.PedestrianButtonActivated = phConfig.PedestrianButtonActivated ;
						ret.PhaseConfigurations.add( p );
						}
					}
			}

			return ret;
		}
		catch ( Exception ex )
		{
			return new ownControlSchemeConfigurationEntry( new byte[] { 4, (byte)ownOperationObject.ControlSchemeConfiguration.getIndex(), -1 } );
		}
	}

	private ownControlSchemeConfigurationSetAnswer setControlSchemeConfiguration( ownControlSchemeConfigurationEntry ControlScheme )
	{
		try
		{
			owncore.Open();
			ownSignal signal  =ownSignal.getSignal(SignalIP, SignalownPort, owncore);//new ownSignal( SignalIP, SignalownPort, owncore );	
			ownOutputConfigurationEntry op=signal.getOutputConfiguration();
			communicate.ntcipCommand.NtcipComm ntcipComm = new communicate.ntcipCommand.NtcipComm();
			ntcipComm.init(ownIP,ownNtcipPort,SignalIP,SignalNtcipPort);
			planTransform = new ControlPlanTransform();

			if(op.getSucceed())
			{
				setOutputConfiguration(planTransform,op);
			}
			else{
				for (int i=0;i<4;i++)
				{
					planTransform.output_map[i][0]=1;
					planTransform.output_map[i][1]=2;
					planTransform.output_map[i][2]=3;
					planTransform.output_map[i][3]=4;
					planTransform.output_map[i][4]=5;
				}	
			}

			planTransform.ntcipSetOutputConfig();
			
//			testNtcipSetFixedTimePlan(planTransform);

			
			if(ControlScheme.ControlMode==ownControlSchemeControlMode.Timing){
				planTransform.planNumber = ControlScheme.SchemeNo;
				planTransform.fixedTimePlan.phaseNumber = ControlScheme.PhaseCount();
				planTransform.fixedTimePlan.phaseInfo = new Vector<ControlPlanTransform.OwnFixedTimePhaseConfig>();
				for(int i=0;i<ControlScheme.PhaseCount();i++){
					ownPhaseConfiguration p=ControlScheme.PhaseConfigurations.get(i);
					ControlPlanTransform.OwnFixedTimePhaseConfig phConfig =  planTransform.new OwnFixedTimePhaseConfig();
					phConfig.PhaseGreenTime = p.PhaseGreenTime;
					phConfig.GreenFlashTime = p.GreenFlashTime;
					phConfig.YellowTime = p.YellowTime;
					phConfig.RedTime = p.RedTime;
					phConfig.PedestrianSlowTime = p.PedestrianSlowTime;
					phConfig.PedestrianEarlyTime = p.PedestrianEarlyTime;
					phConfig.PedestrianGreenTime = p.PedestrianGreenTime;
					phConfig.PedestrianGreenFlashTime = p.PedestrianGreenFlashTime;
					phConfig.PedestrianButtonActivated = p.PedestrianButtonActivated;
					phConfig.output = new byte[4];				
					phConfig.output[0] = (byte)(p.NorthLightGroup.getValue()& 0xff);
					phConfig.output[1] = (byte)(p.EastLightGroup.getValue()& 0xff);
					phConfig.output[2] = (byte)(p.SouthLightGroup.getValue()& 0xff);
					phConfig.output[3] = (byte)(p.WestLightGroup.getValue()& 0xff);

					planTransform.fixedTimePlan.phaseInfo.add(phConfig);
				}
				res=planTransform.ntcipSetFixedTimePlan();	
			}
			else if(ControlScheme.ControlMode==ownControlSchemeControlMode.Sensing){
				planTransform.planNumber = ControlScheme.SchemeNo;
				planTransform.actuatedPlan.phaseNumber = ControlScheme.PhaseCount();
				planTransform.actuatedPlan.phaseInfo = new Vector<ControlPlanTransform.OwnActuatedPhaseConfig>();
				for(int i=0;i<ControlScheme.PhaseCount();i++){
					ownPhaseConfiguration p=ControlScheme.PhaseConfigurations.get(i);
					ControlPlanTransform.OwnActuatedPhaseConfig phConfig =  planTransform.new OwnActuatedPhaseConfig();
					
					phConfig.MinimumGreen = p.MinimumGreen;
					phConfig.MaximumGreen = p.MaximumGreen;
					phConfig.InductionInterval=p.InductionInterval;
					phConfig.GreenFlashTime = p.GreenFlashTime;
					phConfig.YellowTime = p.YellowTime;
					phConfig.RedTime = p.RedTime;
					phConfig.PedestrianSlowTime = p.PedestrianSlowTime;
					phConfig.PedestrianEarlyTime = p.PedestrianEarlyTime;
					phConfig.PedestrianGreenTime = p.PedestrianGreenTime;
					phConfig.PedestrianGreenFlashTime = p.PedestrianGreenFlashTime;
					phConfig.PedestrianButtonActivated = p.PedestrianButtonActivated;
					phConfig.output = new byte[4];				
					phConfig.output[0] = (byte)(p.NorthLightGroup.getValue()& 0xff);
					phConfig.output[1] = (byte)(p.EastLightGroup.getValue()& 0xff);
					phConfig.output[2] = (byte)(p.SouthLightGroup.getValue()& 0xff);
					phConfig.output[3] = (byte)(p.WestLightGroup.getValue()& 0xff);
					planTransform.actuatedPlan.phaseInfo.add(phConfig);
					
				}
				res=planTransform.ntcipSetActuatedPlan();	
			}
			else if(ControlScheme.ControlMode==ownControlSchemeControlMode.LineCoordination){
				planTransform.planNumber = ControlScheme.SchemeNo;
				planTransform.lineCoordinatePlan.phaseNumber = ControlScheme.PhaseCount();
				planTransform.lineCoordinatePlan.phaseInfo = new Vector<ControlPlanTransform.OwnLineCoordinatePhaseConfig>();
				for(int i=0;i<ControlScheme.PhaseCount();i++){
					ownPhaseConfiguration p=ControlScheme.PhaseConfigurations.get(i);
					ControlPlanTransform.OwnLineCoordinatePhaseConfig phConfig =  planTransform.new OwnLineCoordinatePhaseConfig();
			
					phConfig.PhaseGreenTime = p.PhaseGreenTime;
					phConfig.GreenFlashTime = p.GreenFlashTime;
					phConfig.CoordinationPhase = p.CoordinationPhase;
					phConfig.PhaseDifference=p.PhaseDifference;
					phConfig.YellowTime = p.YellowTime;
					phConfig.RedTime = p.RedTime;
					phConfig.PedestrianSlowTime = p.PedestrianSlowTime;
					phConfig.PedestrianEarlyTime = p.PedestrianEarlyTime;
					phConfig.PedestrianGreenTime = p.PedestrianGreenTime;
					phConfig.PedestrianGreenFlashTime = p.PedestrianGreenFlashTime;
					phConfig.PedestrianButtonActivated = p.PedestrianButtonActivated;
					phConfig.output = new byte[4];				
					phConfig.output[0] = (byte)(p.NorthLightGroup.getValue()& 0xff);
					phConfig.output[1] = (byte)(p.EastLightGroup.getValue()& 0xff);
					phConfig.output[2] = (byte)(p.SouthLightGroup.getValue()& 0xff);
					phConfig.output[3] = (byte)(p.WestLightGroup.getValue()& 0xff);
					planTransform.lineCoordinatePlan.phaseInfo.add(phConfig);
					
				}
				res=planTransform.ntcipSetLineCoordinatedPlan();	
			}
			
			return new ntcipControlSchemeConfigurationSetAnswer(res);
		}
		catch ( Exception ex )
		{
			return new ownControlSchemeConfigurationSetAnswer( new byte[] { 5, (byte)ownOperationObject.ControlSchemeConfiguration.getIndex(), -1, 0 } );
		}
	}
	
	private void ConnectSignal(String ownIP,int ownPort, String SignalIP,int SignalNtcipPort) throws Exception {
		
		// �����źŻ����ʹ��Զ���źŻ��ַ����ָ���˿��Լ�ͨ���ں�
//		signal = new ntcipSignal(ownIP,ownPort,SignalIP,SignalNtcipPort);
//		ntcipComm.init(ownIP,ownPort,SignalIP,SignalNtcipPort);
		
		// 建立信号机对象，使用远程信号机地址，需指定端口以及通信内核
//		core.Open();
//		signal = new ownSignal( SignalIP, 1111, core );		
	}

	private void Connect(Integer SIGID) throws Exception {
		

		Signal dbsignal = new SignalService().FindById(SIGID);
		SignalIP = dbsignal.getIp();
		SignalownPort =  dbsignal.getPort()==null?1111:dbsignal.getPort();		
//		ConnectSignal(ownIP,ownPort,SignalIP,SignalNtcipPort);
	}

	private void ConnectByIP(String IP) throws Exception{
		ConnectSignal(ownIP,ownPort,IP, SignalNtcipPort);
	}
	


	//10.1获取方案; 直接写到数据库中，如果需要，则调取扩展输出加载action显示到页面
	public String ReadScheme() throws Exception {
		int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID"));
		int schemeid = Integer.valueOf(ServletActionContext.getRequest().getParameter("SCHEMEID"));
		Connect(id);
		
		List<Signallights> lightlist = new SignallightsService().FindBySingalId(id);
  
		Signalscheme signalscheme = new SignalschemeService().FindById(schemeid);
		Integer inumber = 0;
		int dbcontrolmode=signalscheme.getControlmode().intValue();					
		ownControlSchemeControlMode QueryMode = ownControlSchemeControlMode.IndexOf(0);
		if (dbcontrolmode==1){
			QueryMode = ownControlSchemeControlMode.Timing;
		}else if (dbcontrolmode==2){
			QueryMode = ownControlSchemeControlMode.Sensing;
		}else if (dbcontrolmode==3){
			QueryMode = ownControlSchemeControlMode.AdaptiveControl;
		}else if (dbcontrolmode==4){
			QueryMode = ownControlSchemeControlMode.LineCoordination;
		}else if (dbcontrolmode==5){
			QueryMode = ownControlSchemeControlMode.RegionalCoordination;
		}else if (dbcontrolmode==6){
			QueryMode = ownControlSchemeControlMode.None;
		}else if (dbcontrolmode==7){
			QueryMode = ownControlSchemeControlMode.None;
		}

		Integer SchemeNo = signalscheme.getSchemeno();

		Map rtnmap = new HashMap();
		Set signalstagetables = new HashSet(0);
		ownControlSchemeConfigurationEntry rtn = getControlSchemeConfiguration(QueryMode, SchemeNo);
		
        if (rtn.getSucceed()) {
			
			for (int i = 0; i < rtn.PhaseConfigurations.size(); i++) {
				Signalstagetable signalTab = new Signalstagetable();
				inumber = inumber + 1;
				ownPhaseConfiguration model = rtn.PhaseConfigurations.get(i);
				// todo

				if (QueryMode == ownControlSchemeControlMode.Timing|| QueryMode == ownControlSchemeControlMode.LineCoordination|| QueryMode == ownControlSchemeControlMode.RegionalCoordination) {
					signalTab.setGreentime(model.PhaseGreenTime);
				} 
				else if (QueryMode == ownControlSchemeControlMode.Sensing|| QueryMode == ownControlSchemeControlMode.AdaptiveControl) {
					signalTab.setMingreen(model.MinimumGreen);
					signalTab.setMaxgreen(model.MaximumGreen);
					signalTab.setSenseinterval(model.InductionInterval);
				} 
				if (QueryMode == ownControlSchemeControlMode.LineCoordination) {
					signalTab.setIscoor(model.CoordinationPhase ? "1" : "0");
					signalTab.setCoortime((short)model.PhaseDifference);
				}


				signalTab.setGreenflashtime(model.GreenFlashTime);
				signalTab.setYellowtime(model.YellowTime);
				signalTab.setAllredtime(model.RedTime);
				signalTab.setPedgreen(model.PedestrianGreenTime);
				signalTab.setPedgreenflash(model.PedestrianGreenFlashTime);
				signalTab.setPeddalay(model.PedestrianEarlyTime);
				signalTab.setPedearlyend(model.PedestrianSlowTime);
				signalTab.setPersonbutton(model.PedestrianButtonActivated==true?"1":"0");

				String nlight = "";
				nlight += model.NorthLightGroup.getPassageStatus(1) == true ? "1": "0";
				nlight += model.NorthLightGroup.getPassageStatus(2) == true ? "1": "0";
				nlight += model.NorthLightGroup.getPassageStatus(3) == true ? "1": "0";
				nlight += model.NorthLightGroup.getPassageStatus(4) == true ? "1": "0";
				nlight += model.NorthLightGroup.getPassageStatus(5) == true ? "1": "0";
				nlight += model.NorthLightGroup.getPassageStatus(6) == true ? "1": "0";
				nlight += model.NorthLightGroup.getPassageStatus(7) == true ? "1": "0";
				nlight += model.NorthLightGroup.getPassageStatus(8) == true ? "1": "0";

				signalTab.setNlight(TranslatorSignalToDB(nlight,lightlist,"1"));

				String elight = "";
				elight += model.EastLightGroup.getPassageStatus(1) == true ? "1": "0";
				elight += model.EastLightGroup.getPassageStatus(2) == true ? "1": "0";
				elight += model.EastLightGroup.getPassageStatus(3) == true ? "1": "0";
				elight += model.EastLightGroup.getPassageStatus(4) == true ? "1": "0";
				elight += model.EastLightGroup.getPassageStatus(5) == true ? "1": "0";
				elight += model.EastLightGroup.getPassageStatus(6) == true ? "1": "0";
				elight += model.EastLightGroup.getPassageStatus(7) == true ? "1": "0";
				elight += model.EastLightGroup.getPassageStatus(8) == true ? "1": "0";

				signalTab.setElight(TranslatorSignalToDB(elight,lightlist,"4"));

				String slight = "";
				slight += model.SouthLightGroup.getPassageStatus(1) == true ? "1": "0";
				slight += model.SouthLightGroup.getPassageStatus(2) == true ? "1": "0";
				slight += model.SouthLightGroup.getPassageStatus(3) == true ? "1": "0";
				slight += model.SouthLightGroup.getPassageStatus(4) == true ? "1": "0";
				slight += model.SouthLightGroup.getPassageStatus(5) == true ? "1": "0";
				slight += model.SouthLightGroup.getPassageStatus(6) == true ? "1": "0";
				slight += model.SouthLightGroup.getPassageStatus(7) == true ? "1": "0";
				slight += model.SouthLightGroup.getPassageStatus(8) == true ? "1": "0";

				signalTab.setSlight(TranslatorSignalToDB(slight,lightlist,"7"));

				String wlight = "";
				wlight += model.WestLightGroup.getPassageStatus(1) == true ? "1": "0";
				wlight += model.WestLightGroup.getPassageStatus(2) == true ? "1": "0";
				wlight += model.WestLightGroup.getPassageStatus(3) == true ? "1": "0";
				wlight += model.WestLightGroup.getPassageStatus(4) == true ? "1": "0";
				wlight += model.WestLightGroup.getPassageStatus(5) == true ? "1": "0";
				wlight += model.WestLightGroup.getPassageStatus(6) == true ? "1": "0";
				wlight += model.WestLightGroup.getPassageStatus(7) == true ? "1": "0";
				wlight += model.WestLightGroup.getPassageStatus(8) == true ? "1": "0";

				signalTab.setWlight(TranslatorSignalToDB(wlight,lightlist,"A"));

				signalTab.setSeq(inumber);
				signalTab.setPhasename(String.valueOf(inumber));
				signalTab.setPhaseno(inumber);
				signalTab.setSignalscheme(signalscheme);
				signalstagetables.add(signalTab);
			}
			signalscheme.setSignalstagetables(signalstagetables);
			signalscheme.setavailable("1");
			signalscheme.setHaswrite("0");
			new SignalschemeService().Update(signalscheme);
			rtnmap.put("success", "ok");
		} else {
			rtnmap.put("success", "");
		}

		resultObj = new JSONObject(rtnmap);
		setResultObj(resultObj);

		return "connect";
	}

	//10.2 从数据库中读取一个方案写入到信号机
	public String WriteScheme() throws Exception {

		int schemeid = Integer.valueOf(ServletActionContext.getRequest().getParameter("SCHEMEID"));
		int id= Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID"));
		
		String IP= "";
		if (ServletActionContext.getRequest().getParameter("IP")!=null)
			IP = ServletActionContext.getRequest().getParameter("IP").toString();
		
		if (IP.equals("")){
			Connect(id);
		} else{
			ConnectByIP(IP);
		}

		List<Signallights> lightlist = new SignallightsService().FindBySingalId(id);
		Signalscheme signalscheme = new SignalschemeService().FindById(schemeid);
		Integer inumber = 0;
		
		
		int[] schemecount = {0,0,0,0,0};
		owncore.Open();
		ownSignal signal  = ownSignal.getSignal(SignalIP, SignalownPort, owncore);//new ownSignal( SignalIP, SignalownPort, owncore );	
		ownSignalBaseInformationEntry prtn = signal.getSignalBaseInformation( new ownSignalBaseInformationCommand[] {
				ownSignalBaseInformationCommand.configuredTimingSchemeCount,
				ownSignalBaseInformationCommand.configuredInductionSchemeCount,
				ownSignalBaseInformationCommand.configuredCoordinationSchemeCount,
				ownSignalBaseInformationCommand.configuredAreaCoordinationSchemeCount
				} );
		if (prtn.getSucceed()){
			schemecount[0]= prtn.configuredTimingSchemeCount;
			schemecount[1]= prtn.configuredInductionSchemeCount;
			schemecount[2]= 0;
			schemecount[3]= prtn.configuredCoordinationSchemeCount;
			schemecount[4]= prtn.configuredAreaCoordinationSchemeCount;
		}

		Integer SchemeNo = signalscheme.getSchemeno()==null?0:signalscheme.getSchemeno();
		if (signalscheme.getHaswrite().equals("2")){
			SchemeNo = 0;
		}
		int dbcontrolmode=signalscheme.getControlmode().intValue();					
		ownControlSchemeConfigurationEntry ControlSchemeConfiguration = new ownControlSchemeConfigurationEntry();
		int mode = signalscheme.getControlmode().intValue();
		ownControlSchemeControlMode QueryMode = ownControlSchemeControlMode.IndexOf(0);
		if (mode==4){
			QueryMode = ownControlSchemeControlMode.LineCoordination;
			ControlSchemeConfiguration.SchemeNo =SchemeNo> schemecount[3]?0:SchemeNo;
		}else if (mode==5){
			QueryMode = ownControlSchemeControlMode.RegionalCoordination;
			ControlSchemeConfiguration.SchemeNo =SchemeNo> schemecount[4]?0:SchemeNo;
		}else if (mode==1){
			QueryMode = ownControlSchemeControlMode.Timing;
			ControlSchemeConfiguration.SchemeNo =SchemeNo> schemecount[0]?0:SchemeNo;
		}else if (mode==2){
			QueryMode = ownControlSchemeControlMode.Sensing;
			ControlSchemeConfiguration.SchemeNo =SchemeNo> schemecount[1]?0:SchemeNo;
		}else{
			QueryMode = ownControlSchemeControlMode.AdaptiveControl;
			ControlSchemeConfiguration.SchemeNo =signalscheme.getHaswrite().equals("2")?0:SchemeNo;
		}

		ControlSchemeConfiguration.ControlMode = QueryMode;
		// signalscheme.get
		if (signalscheme.getavailable().equals("1")) {
			if (!signalscheme.getSignalstagetables().isEmpty()) {
				for (Iterator iter = signalscheme.getSignalstagetables().iterator(); iter.hasNext();) {
					Signalstagetable jsonObject = (Signalstagetable) iter.next();
					ownPhaseConfiguration e = ControlSchemeConfiguration.NewPhaseConfiguration();
					if (QueryMode == ownControlSchemeControlMode.Timing|| QueryMode == ownControlSchemeControlMode.LineCoordination
							|| QueryMode == ownControlSchemeControlMode.RegionalCoordination) {
						if (jsonObject.getGreentime() != null) {
							e.PhaseGreenTime = jsonObject.getGreentime();
						}
					} else if (QueryMode == ownControlSchemeControlMode.Sensing
							|| QueryMode == ownControlSchemeControlMode.AdaptiveControl) {
						if (jsonObject.getMingreen() != null) {
							e.MinimumGreen = jsonObject.getMingreen();
						}
						if (jsonObject.getMaxgreen() != null) {
							e.MaximumGreen = jsonObject.getMaxgreen();
						}
						if (jsonObject.getSenseinterval() != null) {
							e.InductionInterval = jsonObject.getSenseinterval();
						}
					} 
					if (QueryMode == ownControlSchemeControlMode.LineCoordination) {
						if(jsonObject.getIscoor()!=null){
							e.CoordinationPhase = jsonObject.getIscoor().equals("1");
							e.PhaseDifference = jsonObject.getCoortime()==null?0:jsonObject.getCoortime().intValue();
						}
					}

					if (jsonObject.getYellowtime() != null) {
						e.YellowTime = jsonObject.getYellowtime();
					}
					if (jsonObject.getGreenflashtime() != null) {
						e.GreenFlashTime = jsonObject.getGreenflashtime();
					}
					if (jsonObject.getAllredtime() != null) {
						e.RedTime = jsonObject.getAllredtime();
					}
					if (jsonObject.getPedgreen() != null) {
						e.PedestrianGreenTime = jsonObject.getPedgreen();
					}
					if (jsonObject.getPedgreenflash() != null) {
						e.PedestrianGreenFlashTime = jsonObject.getPedgreenflash();
					}
					if (jsonObject.getPeddalay() != null) {
						e.PedestrianEarlyTime = jsonObject.getPeddalay();
					}
					if (jsonObject.getPedearlyend() != null) {
						e.PedestrianSlowTime = jsonObject.getPedearlyend();
					}
					if (jsonObject.getPersonbutton() != null) {
						e.PedestrianButtonActivated = jsonObject.getPersonbutton().equals("1")?true:false;
					}else{
						e.PedestrianButtonActivated = false;
					}

					String light = TranslatorDBToSignal(jsonObject.getNlight(), lightlist, "1");
					if(jsonObject.getNlight()!=null)
					{
						e.NorthLightGroup.setPassageStgatus(1, light.substring(0, 1).equals("1"));
						e.NorthLightGroup.setPassageStgatus(2, light.substring(1, 2).equals("1"));
						e.NorthLightGroup.setPassageStgatus(3, light.substring(2, 3).equals("1"));
						e.NorthLightGroup.setPassageStgatus(4, light.substring(3, 4).equals("1"));
						e.NorthLightGroup.setPassageStgatus(5, light.substring(4, 5).equals("1"));
						e.NorthLightGroup.setPassageStgatus(6, light.substring(5, 6).equals("1"));
//						e.NorthLightGroup.setPassageStgatus(1, light.substring(6, 7).equals("1"));
//						e.NorthLightGroup.setPassageStgatus(1, light.substring(7, 8).equals("1"));
					}
					light = TranslatorDBToSignal(jsonObject.getElight(), lightlist, "4");
					if(jsonObject.getElight()!=null)
					{
						e.EastLightGroup.setPassageStgatus(1, light.substring(0, 1).equals("1"));
						e.EastLightGroup.setPassageStgatus(2, light.substring(1, 2).equals("1"));
						e.EastLightGroup.setPassageStgatus(3, light.substring(2, 3).equals("1"));
						e.EastLightGroup.setPassageStgatus(4, light.substring(3, 4).equals("1"));
						e.EastLightGroup.setPassageStgatus(5, light.substring(4, 5).equals("1"));
						e.EastLightGroup.setPassageStgatus(6, light.substring(5, 6).equals("1"));
//						e.EastLightGroup.setPassageStgatus(1, light.substring(6, 7).equals("1"));
//						e.EastLightGroup.setPassageStgatus(1, light.substring(7, 8).equals("1"));
					}
					light =TranslatorDBToSignal(jsonObject.getSlight(), lightlist, "7");
					if(jsonObject.getSlight()!=null)
					{
						e.SouthLightGroup.setPassageStgatus(1, light.substring(0, 1).equals("1"));
						e.SouthLightGroup.setPassageStgatus(2, light.substring(1, 2).equals("1"));
						e.SouthLightGroup.setPassageStgatus(3, light.substring(2, 3).equals("1"));
						e.SouthLightGroup.setPassageStgatus(4, light.substring(3, 4).equals("1"));
						e.SouthLightGroup.setPassageStgatus(5, light.substring(4, 5).equals("1"));
						e.SouthLightGroup.setPassageStgatus(6, light.substring(5, 6).equals("1"));
//						e.SouthLightGroup.setPassageStgatus(1, light.substring(6, 7).equals("1"));
//						e.SouthLightGroup.setPassageStgatus(1, light.substring(7, 8).equals("1"));
					}

					light = TranslatorDBToSignal(jsonObject.getWlight(), lightlist, "A");
					if(jsonObject.getWlight()!=null)
					{
						e.WestLightGroup.setPassageStgatus(1, light.substring(0, 1).equals("1"));
						e.WestLightGroup.setPassageStgatus(2, light.substring(1, 2).equals("1"));
						e.WestLightGroup.setPassageStgatus(3, light.substring(2, 3).equals("1"));
						e.WestLightGroup.setPassageStgatus(4, light.substring(3, 4).equals("1"));
						e.WestLightGroup.setPassageStgatus(5, light.substring(4, 5).equals("1"));
						e.WestLightGroup.setPassageStgatus(6, light.substring(5, 6).equals("1"));
//						e.WestLightGroup.setPassageStgatus(1, light.substring(6, 7).equals("1"));
//						e.WestLightGroup.setPassageStgatus(1, light.substring(7, 8).equals("1"));
					}
					
					e.PedestrianButtonActivated=jsonObject.getPersonbutton()=="1";
					
					ControlSchemeConfiguration.PhaseConfigurations.add(e);

				}
			}
		} else {
			//signal.deleteControlSchemeConfiguration(QueryMode, SchemeNo);
		}
   
		Map rtnmap = new HashMap();
		ownControlSchemeConfigurationSetAnswer rtn = setControlSchemeConfiguration(ControlSchemeConfiguration);
		if (rtn.getSucceed()) {
			rtnmap.put("success", "ok");
			clearsignalschemeflag(schemeid);
		} else {
			rtnmap.put("success", "");
		}
		resultObj = new JSONObject(rtnmap);
		setResultObj(resultObj);

		return "connect";
		
		      
	}
	
	private String TranslatorDBToSignal(String Schemelight,List<Signallights> lightlist, String Direction) throws Exception{
    	String light="";
    	String[] lightary = new String[8];
    	for (int i=0;i<lightary.length;i++){
    		lightary[i] = "0";
    	}
    	if (Direction.equals("1")){
    		
    			if (Schemelight.charAt(0)=='1'){
    				for (int i=0;i< lightlist.size();i++){
    					if (Direction.equals(lightlist.get(i).getDirection())&&lightlist.get(i).getLights().equals("6")){
    						
    						//1-6 
    						//1到8位分别对应1：直行；2：左转；3：右转；4：行人；5：非机动车；6：掉头；7：扩展1；8：扩展2
    						lightary[Integer.valueOf(lightlist.get(i).getCode())-1] = "1";
    						break;
    					}
    				}
    			}
    			if (Schemelight.charAt(1)=='1'){
    				for (int i=0;i< lightlist.size();i++){
    					if (Direction.equals(lightlist.get(i).getDirection())&&lightlist.get(i).getLights().equals("2")){
    						
    						//1-6 
    						//1到8位分别对应1：直行；2：左转；3：右转；4：行人；5：非机动车；6：掉头；7：扩展1；8：扩展2
    						lightary[Integer.valueOf(lightlist.get(i).getCode())-1] = "1";
    						break;
    					}
    				}
    			}
    			if (Schemelight.charAt(2)=='1'){
    				for (int i=0;i< lightlist.size();i++){
    					if (Direction.equals(lightlist.get(i).getDirection())&&lightlist.get(i).getLights().equals("1")){
    						
    						//1-6 
    						//1到8位分别对应1：直行；2：左转；3：右转；4：行人；5：非机动车；6：掉头；7：扩展1；8：扩展2
    						lightary[Integer.valueOf(lightlist.get(i).getCode())-1] = "1";
    						break;
    					}
    				}
    			}
    			if (Schemelight.charAt(3)=='1'){
    				for (int i=0;i< lightlist.size();i++){
    					if (Direction.equals(lightlist.get(i).getDirection())&&lightlist.get(i).getLights().equals("4")){
    						
    						//1-6 
    						//1到8位分别对应1：直行；2：左转；3：右转；4：行人；5：非机动车；6：掉头；7：扩展1；8：扩展2
    						lightary[Integer.valueOf(lightlist.get(i).getCode())-1] = "1";
    						break;
    					}
    				}
    			}
    			if (Schemelight.charAt(4)=='1'){
    				for (int i=0;i< lightlist.size();i++){
    					if (Direction.equals(lightlist.get(i).getDirection())&&lightlist.get(i).getLights().equals("5")){
    						
    						//1-6 掉头 左转 直行 行人 非机动车 右转
    						//1到8位分别对应1：直行；2：左转；3：右转；4：行人；5：非机动车；6：掉头；7：扩展1；8：扩展2
    						lightary[Integer.valueOf(lightlist.get(i).getCode())-1] = "1";
    						break;
    					}
    				}
    			}
    			if (Schemelight.charAt(5)=='1'){
    				for (int i=0;i< lightlist.size();i++){
    					if (Direction.equals(lightlist.get(i).getDirection())&&lightlist.get(i).getLights().equals("3")){
    						
    						//1-6 
    						//1到8位分别对应1：直行；2：左转；3：右转；4：行人；5：非机动车；6：掉头；7：扩展1；8：扩展2
    						lightary[Integer.valueOf(lightlist.get(i).getCode())-1] = "1";
    						break;
    					}
    				}
    			}
    		
    	}
    	
       	if (Direction.equals("4")){
    		int deletecodenum= 8;
			if (Schemelight.charAt(0)=='1'){
				for (int i=0;i< lightlist.size();i++){
					if (Direction.equals(lightlist.get(i).getDirection())&&lightlist.get(i).getLights().equals("6")){
						
						//1-6 
						//1到8位分别对应1：直行；2：左转；3：右转；4：行人；5：非机动车；6：掉头；7：扩展1；8：扩展2
						lightary[Integer.valueOf(lightlist.get(i).getCode())-deletecodenum-1] = "1";
						break;
					}
				}
			}
			if (Schemelight.charAt(1)=='1'){
				for (int i=0;i< lightlist.size();i++){
					if (Direction.equals(lightlist.get(i).getDirection())&&lightlist.get(i).getLights().equals("2")){
						
						//1-6 
						//1到8位分别对应1：直行；2：左转；3：右转；4：行人；5：非机动车；6：掉头；7：扩展1；8：扩展2
						lightary[Integer.valueOf(lightlist.get(i).getCode())-deletecodenum-1] = "1";
						break;
					}
				}
			}
			if (Schemelight.charAt(2)=='1'){
				for (int i=0;i< lightlist.size();i++){
					if (Direction.equals(lightlist.get(i).getDirection())&&lightlist.get(i).getLights().equals("1")){
						
						//1-6 
						//1到8位分别对应1：直行；2：左转；3：右转；4：行人；5：非机动车；6：掉头；7：扩展1；8：扩展2
						lightary[Integer.valueOf(lightlist.get(i).getCode())-deletecodenum-1] = "1";
						break;
					}
				}
			}
			if (Schemelight.charAt(3)=='1'){
				for (int i=0;i< lightlist.size();i++){
					if (Direction.equals(lightlist.get(i).getDirection())&&lightlist.get(i).getLights().equals("4")){
						
						//1-6 
						//1到8位分别对应1：直行；2：左转；3：右转；4：行人；5：非机动车；6：掉头；7：扩展1；8：扩展2
						lightary[Integer.valueOf(lightlist.get(i).getCode())-deletecodenum-1] = "1";
						break;
					}
				}
			}
			if (Schemelight.charAt(4)=='1'){
				for (int i=0;i< lightlist.size();i++){
					if (Direction.equals(lightlist.get(i).getDirection())&&lightlist.get(i).getLights().equals("5")){
						
						//1-6 
						//1到8位分别对应1：直行；2：左转；3：右转；4：行人；5：非机动车；6：掉头；7：扩展1；8：扩展2
						lightary[Integer.valueOf(lightlist.get(i).getCode())-deletecodenum-1] = "1";
						break;
					}
				}
			}
			if (Schemelight.charAt(5)=='1'){
				for (int i=0;i< lightlist.size();i++){
					if (Direction.equals(lightlist.get(i).getDirection())&&lightlist.get(i).getLights().equals("3")){
						
						//1-6 
						//1到8位分别对应1：直行；2：左转；3：右转；4：行人；5：非机动车；6：掉头；7：扩展1；8：扩展2
						lightary[Integer.valueOf(lightlist.get(i).getCode())-deletecodenum-1] = "1";
						break;
					}
				}
			}
       	}
			
      	if (Direction.equals("7")){
    		int deletecodenum= 16;
			if (Schemelight.charAt(0)=='1'){
				for (int i=0;i< lightlist.size();i++){
					if (Direction.equals(lightlist.get(i).getDirection())&&lightlist.get(i).getLights().equals("6")){
						
						//1-6 
						//1到8位分别对应1：直行；2：左转；3：右转；4：行人；5：非机动车；6：掉头；7：扩展1；8：扩展2
						lightary[Integer.valueOf(lightlist.get(i).getCode())-deletecodenum-1] = "1";
						break;
					}
				}
			}
			if (Schemelight.charAt(1)=='1'){
				for (int i=0;i< lightlist.size();i++){
					if (Direction.equals(lightlist.get(i).getDirection())&&lightlist.get(i).getLights().equals("2")){
						
						//1-6 
						//1到8位分别对应1：直行；2：左转；3：右转；4：行人；5：非机动车；6：掉头；7：扩展1；8：扩展2
						lightary[Integer.valueOf(lightlist.get(i).getCode())-deletecodenum-1] = "1";
						break;
					}
				}
			}
			if (Schemelight.charAt(2)=='1'){
				for (int i=0;i< lightlist.size();i++){
					if (Direction.equals(lightlist.get(i).getDirection())&&lightlist.get(i).getLights().equals("1")){
						
						//1-6 
						//1到8位分别对应1：直行；2：左转；3：右转；4：行人；5：非机动车；6：掉头；7：扩展1；8：扩展2
						lightary[Integer.valueOf(lightlist.get(i).getCode())-deletecodenum-1] = "1";
						break;
					}
				}
			}
			if (Schemelight.charAt(3)=='1'){
				for (int i=0;i< lightlist.size();i++){
					if (Direction.equals(lightlist.get(i).getDirection())&&lightlist.get(i).getLights().equals("4")){
						
						//1-6 
						//1到8位分别对应1：直行；2：左转；3：右转；4：行人；5：非机动车；6：掉头；7：扩展1；8：扩展2
						lightary[Integer.valueOf(lightlist.get(i).getCode())-deletecodenum-1] = "1";
						break;
					}
				}
			}
			if (Schemelight.charAt(4)=='1'){
				for (int i=0;i< lightlist.size();i++){
					if (Direction.equals(lightlist.get(i).getDirection())&&lightlist.get(i).getLights().equals("5")){
						
						//1-6 
						//1到8位分别对应1：直行；2：左转；3：右转；4：行人；5：非机动车；6：掉头；7：扩展1；8：扩展2
						lightary[Integer.valueOf(lightlist.get(i).getCode())-deletecodenum-1] = "1";
						break;
					}
				}
			}
			if (Schemelight.charAt(5)=='1'){
				for (int i=0;i< lightlist.size();i++){
					if (Direction.equals(lightlist.get(i).getDirection())&&lightlist.get(i).getLights().equals("3")){
						
						//1-6 
						//1到8位分别对应1：直行；2：左转；3：右转；4：行人；5：非机动车；6：掉头；7：扩展1；8：扩展2
						lightary[Integer.valueOf(lightlist.get(i).getCode())-deletecodenum-1] = "1";
						break;
					}
				}
			}
       	}
      	if (Direction.equals("A")){
    		int deletecodenum= 24;
			if (Schemelight.charAt(0)=='1'){
				for (int i=0;i< lightlist.size();i++){
					if (Direction.equals(lightlist.get(i).getDirection())&&lightlist.get(i).getLights().equals("6")){
						
						//1-6 
						//1到8位分别对应1：直行；2：左转；3：右转；4：行人；5：非机动车；6：掉头；7：扩展1；8：扩展2
						lightary[Integer.valueOf(lightlist.get(i).getCode())-deletecodenum-1] = "1";
						break;
					}
				}
			}
			if (Schemelight.charAt(1)=='1'){
				for (int i=0;i< lightlist.size();i++){
					if (Direction.equals(lightlist.get(i).getDirection())&&lightlist.get(i).getLights().equals("2")){
						
						//1-6 
						//1到8位分别对应1：直行；2：左转；3：右转；4：行人；5：非机动车；6：掉头；7：扩展1；8：扩展2
						lightary[Integer.valueOf(lightlist.get(i).getCode())-deletecodenum-1] = "1";
						break;
					}
				}
			}
			if (Schemelight.charAt(2)=='1'){
				for (int i=0;i< lightlist.size();i++){
					if (Direction.equals(lightlist.get(i).getDirection())&&lightlist.get(i).getLights().equals("1")){
						
						//1-6 
						//1到8位分别对应1：直行；2：左转；3：右转；4：行人；5：非机动车；6：掉头；7：扩展1；8：扩展2
						lightary[Integer.valueOf(lightlist.get(i).getCode())-deletecodenum-1] = "1";
						break;
					}
				}
			}
			if (Schemelight.charAt(3)=='1'){
				for (int i=0;i< lightlist.size();i++){
					if (Direction.equals(lightlist.get(i).getDirection())&&lightlist.get(i).getLights().equals("4")){
						
						//1-6 
						//1到8位分别对应1：直行；2：左转；3：右转；4：行人；5：非机动车；6：掉头；7：扩展1；8：扩展2
						lightary[Integer.valueOf(lightlist.get(i).getCode())-deletecodenum-1] = "1";
						break;
					}
				}
			}
			if (Schemelight.charAt(4)=='1'){
				for (int i=0;i< lightlist.size();i++){
					if (Direction.equals(lightlist.get(i).getDirection())&&lightlist.get(i).getLights().equals("5")){
						
						//1-6 
						//1到8位分别对应1：直行；2：左转；3：右转；4：行人；5：非机动车；6：掉头；7：扩展1；8：扩展2
						lightary[Integer.valueOf(lightlist.get(i).getCode())-deletecodenum-1] = "1";
						break;
					}
				}
			}
			if (Schemelight.charAt(5)=='1'){
				for (int i=0;i< lightlist.size();i++){
					if (Direction.equals(lightlist.get(i).getDirection())&&lightlist.get(i).getLights().equals("3")){
						
						//1-6 
						//1到8位分别对应1：直行；2：左转；3：右转；4：行人；5：非机动车；6：掉头；7：扩展1；8：扩展2
						lightary[Integer.valueOf(lightlist.get(i).getCode())-deletecodenum-1] = "1";
						break;
					}
				}
			}
       	}		
		
      	for (int i=0;i<lightary.length;i++){
      		light =light + lightary[i];
    	}
    	return light;    	
    }

	 private String TranslatorSignalToDB(String lights,List<Signallights> lightlist, String Direction) throws Exception{
	    	String Schemelight="";
	    	String[] lightary = new String[6];
	    	for (int i=0;i<lightary.length;i++){
	    		lightary[i] = "0";
	    	}
	    	
	    	if (Direction.equals("1")){
	    		int appendlight = 0;
	    		for (int index =0;index<lights.length();index++){
	    			if (lights.charAt(index)=='1'){
	    				String lighthere = lightlist.get(index+appendlight).getLights();
	    				lighthere = lighthere==null?"":lighthere;
	    				if (lighthere.equals("1")){
	    					lightary[2] = "1";
	    				}
	    				if (lighthere.equals("2")){
	    					lightary[1] = "1";
	    				}
	    				if (lighthere.equals("3")){
	    					lightary[5] = "1";
	    				}
	    				if (lighthere.equals("4")){
	    					lightary[3] = "1";
	    				}
	    				if (lighthere.equals("5")){
	    					lightary[4] = "1";
	    				}
	    				if (lighthere.equals("6")){
	    					lightary[0] = "1";
	    				}
	    			}
	    		}
	    	}	
		
	    	if (Direction.equals("4")){
	    		int appendlight = 8;
	    		for (int index =0;index<lights.length();index++){
	    			if (lights.charAt(index)=='1'){
	    				String lighthere = lightlist.get(index+appendlight).getLights();
	    				lighthere = lighthere==null?"":lighthere;
	    				if (lighthere.equals("1")){
	    					lightary[2] = "1";
	    				}
	    				if (lighthere.equals("2")){
	    					lightary[1] = "1";
	    				}
	    				if (lighthere.equals("3")){
	    					lightary[5] = "1";
	    				}
	    				if (lighthere.equals("4")){
	    					lightary[3] = "1";
	    				}
	    				if (lighthere.equals("5")){
	    					lightary[4] = "1";
	    				}
	    				if (lighthere.equals("6")){
	    					lightary[0] = "1";
	    				}
	    			}
	    		}
	    	}	
	    	if (Direction.equals("7")){
	    		int appendlight = 16;
	    		for (int index =0;index<lights.length();index++){
	    			if (lights.charAt(index)=='1'){
	    				String lighthere = lightlist.get(index+appendlight).getLights();
	    				lighthere = lighthere==null?"":lighthere;
	    				if (lighthere.equals("1")){
	    					lightary[2] = "1";
	    				}
	    				if (lighthere.equals("2")){
	    					lightary[1] = "1";
	    				}
	    				if (lighthere.equals("3")){
	    					lightary[5] = "1";
	    				}
	    				if (lighthere.equals("4")){
	    					lightary[3] = "1";
	    				}
	    				if (lighthere.equals("5")){
	    					lightary[4] = "1";
	    				}
	    				if (lighthere.equals("6")){
	    					lightary[0] = "1";
	    				}
	    			}
	    		}
	    	}	
	    	
	    	if (Direction.equals("A")){
	    		int appendlight = 24;
	    		for (int index =0;index<lights.length();index++){
	    			if (lights.charAt(index)=='1'){
	    				String lighthere = lightlist.get(index+appendlight).getLights();
	    				lighthere = lighthere==null?"":lighthere;
	    				if (lighthere.equals("1")){
	    					lightary[2] = "1";
	    				}
	    				if (lighthere.equals("2")){
	    					lightary[1] = "1";
	    				}
	    				if (lighthere.equals("3")){
	    					lightary[5] = "1";
	    				}
	    				if (lighthere.equals("4")){
	    					lightary[3] = "1";
	    				}
	    				if (lighthere.equals("5")){
	    					lightary[4] = "1";
	    				}
	    				if (lighthere.equals("6")){
	    					lightary[0] = "1";
	    				}
	    			}
	    		}
	    	}	
	    	for (int i=0;i<lightary.length;i++){
	    		Schemelight = Schemelight + lightary[i];
	    	}
	    	Schemelight=Schemelight + "000000";
	    	return Schemelight;
	    }
		

	private void clearsignalschemeflag(int id) throws Exception {
			String sql="update signalscheme set haswrite = 0 where schemeid = "+ String.valueOf(id);
			new CommonService().execSQL(sql);
	}
	private void clearsignalschemeflagbysig(int id) throws Exception {
		String sql="update signalscheme set haswrite = 0 where sigid = "+ String.valueOf(id);
		new CommonService().execSQL(sql);
	}
	private void clearsignaldayplanflagbysig(int id) throws Exception {
		String sql="update signaldayplan set haswrite = 0 where sigid = "+ String.valueOf(id);
		new CommonService().execSQL(sql);
	}
	private void clearsignalperiodflagbysig(int id) throws Exception {
		String sql="update signalperiodschedule set haswrite = 0 where sigid = "+ String.valueOf(id);
		new CommonService().execSQL(sql);
	}
	
	


	public void setServletRequest(HttpServletRequest arg0) {
		// TODO Auto-generated method stub
		
	}

}
