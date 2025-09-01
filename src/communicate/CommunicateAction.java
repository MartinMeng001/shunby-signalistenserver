 package communicate;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.smp.base.BaseAction;
 import com.smp.common.CommPermmision;
 import com.smp.common.Common;
 import com.smp.common.TimeHelper;
 import com.smp.log.domain.PubLog;
 import com.smp.log.serviceImpl.LogServiceImpl;
 import com.smp.sysSet.domain.BasChannelization;
 import com.smp.sysSet.domain.BasCross;
 import com.smp.sysSet.domain.Eventtype;
 import com.smp.sysSet.domain.Signal;
 import com.smp.sysSet.domain.Signalcontrolseq;
 import com.smp.sysSet.domain.Signaldayplan;
 import com.smp.sysSet.domain.Signaldayplanperiod;
 import com.smp.sysSet.domain.Signaldayschedule;
 import com.smp.sysSet.domain.Signaldetector;
 import com.smp.sysSet.domain.Signalexoutput;
 import com.smp.sysSet.domain.Signalexoutputtime;
 import com.smp.sysSet.domain.Signallights;
 import com.smp.sysSet.domain.Signallightsrule;
 import com.smp.sysSet.domain.Signalperiodschedule;
 import com.smp.sysSet.domain.Signalphase;
 import com.smp.sysSet.domain.Signalscheme;
 import com.smp.sysSet.domain.SignalschemeTrain;
 import com.smp.sysSet.domain.Signalstagetable;
 import com.smp.sysSet.domain.SignalstagetableTrain;
 import com.smp.sysSet.domain.Signalvmscontent;
 import com.smp.sysSet.domain.Specialline;
 import com.smp.sysSet.domain.Specialservicecontrol;
 import com.smp.sysSet.domain.SpecialservicecontrolId;
 import com.smp.sysSet.serviceImpl.BasCrossService;
 import com.smp.sysSet.serviceImpl.CommonService;
 import com.smp.sysSet.serviceImpl.CoordinationLineService;
 import com.smp.sysSet.serviceImpl.CoorregionService;
 import com.smp.sysSet.serviceImpl.EventtypeService;
 import com.smp.sysSet.serviceImpl.SignalControlSeqService;
 import com.smp.sysSet.serviceImpl.SignalExoutputService;
 import com.smp.sysSet.serviceImpl.SignalHolidayscheduleService;
 import com.smp.sysSet.serviceImpl.SignalService;
 import com.smp.sysSet.serviceImpl.SignalWeekscheduleService;
 import com.smp.sysSet.serviceImpl.SignaldayplanService;
 import com.smp.sysSet.serviceImpl.SignallightsService;
 import com.smp.sysSet.serviceImpl.SignallightsruleService;
 import com.smp.sysSet.serviceImpl.SignalperiodscheduleService;
 import com.smp.sysSet.serviceImpl.SignalschemeService;
 import com.smp.sysSet.serviceImpl.SpecialLineService;

import communicate.ownCommand.*;
import communicate.ownCommand.OwnConventionalCountdownSetEntry.CountdownMode;
import communicate.ownCommand.OwnConventionalCountdownSetEntry.coutDown;
import communicate.ownCommand.OwnConventionalCountdownSetEntry.pulseWidth;
 import communicate.ownCommand.ownBusPriorityControlEntry.ownBusPriorityControlItemEntry;
 import communicate.ownCommand.ownBusPriorityControlEntry.ownCrossingReleaseDirection;
import communicate.ownCommand.ownCenterManualControlSetEntry.ownCenterManualControlInstruction;
import communicate.ownCommand.ownCenterSecretControlEntry.ownSecretRoute;
import communicate.ownCommand.ownCheckTimeEntry.ownCheckTimeType;
 import communicate.ownCommand.ownCmdCurrentConfiguration.ownCurrentConfigurationCommand;
 import communicate.ownCommand.ownCmdSignalBaseInformation.ownSignalBaseInformationCommand;
import communicate.ownCommand.ownConflictRulesEntry.ConflicRule;
 import communicate.ownCommand.ownConflictRulesEntry.Direction;
 import communicate.ownCommand.ownConflictRulesEntry.Lanes;
import communicate.ownCommand.ownControlSchemeConfigurationEntry.ownControlSchemeControlMode;
 import communicate.ownCommand.ownControlSchemeConfigurationEntry.ownPhaseConfiguration;
import communicate.ownCommand.ownControlSchemeListEntry.ownScheme;
import communicate.ownCommand.ownCrossingChannelizationInfoEntry.ownCrossingType;
 import communicate.ownCommand.ownCrossingChannelizationInfoEntry.ownDirectionLanesInfo;
import communicate.ownCommand.ownCurrentControlSchemeEntry.ownControlMode;
import communicate.ownCommand.ownCurrentControlSchemeSetEntry.ownControlSetMode;
import communicate.ownCommand.ownDailyPlanEntry.ownDailayControlSchemeControlMode;
 import communicate.ownCommand.ownDailyPlanEntry.ownTimeInterval;
import communicate.ownCommand.ownDailySchedule.WeekDay;
import communicate.ownCommand.ownDetectorEntry.ownDetector;
 import communicate.ownCommand.ownDetectorEntry.ownDetector.ownDetectorFunction;
 import communicate.ownCommand.ownDetectorEntry.ownDetectorType;
 import communicate.ownCommand.ownDetectorEntry.ownPositionDirection;
import communicate.ownCommand.ownDiagnosticDebugModeEntry.DebugMode;
import communicate.ownCommand.ownFanAndHeaterQueryAndConfigEntry.OutputBoardType;
import communicate.ownCommand.ownFaultInfoEntry.ownFaultMessage;
import communicate.ownCommand.ownOutputConfigurationEntry.ownDirectionMode;
import communicate.ownCommand.ownOutputStatusEntry.ownLightGroupStatus;
import communicate.ownCommand.ownPresetGreenLightPhaseEntry.ownPresetGreenLightPhase;
import communicate.ownCommand.ownRestartNewsEntry.RestartMode;
import communicate.ownCommand.ownSpecialHoursEntry.ownHoursControlMode;
import communicate.ownCommand.ownTimeIntervalScheduleEntry.ownScheduleType;
 import communicate.ownCommand.ownTimeIntervalScheduleEntry.ownTimeIntervalSchedule;
import communicate.ownCommand.ownTrafficGudiceScreenEntry.ownTrafficGudiceScreen;
import communicate.ownCommand.ownTrafficSignsDayplanEntry.ownTrafficSignsDayplan;
import communicate.ownCommand.ownTrafficSignsEntry.ownTrafficSigns;
import communicate.ownCommand.ownTrainPriorityControlEntry.trainScheme;
import communicate.smpCommunicate.ownSignal;
 import communicate.smpCommunicate.sbSignal;
import communicate.ownCommand.ownChannelConfigurationEntry.ChannelConfiguration;
import edu.emory.mathcs.backport.java.util.Collections;
import java.io.File;
import java.io.IOException;

 import java.io.PrintStream;
 import java.math.BigDecimal;
 import java.net.InetAddress;
import java.net.URLEncoder;
import java.nio.file.Files;
import java.nio.file.Paths;
 import java.text.ParseException;
 import java.text.SimpleDateFormat;
 import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
 import java.util.Date;
import java.util.Enumeration;
 import java.util.HashMap;
 import java.util.HashSet;
 import java.util.Iterator;
 import java.util.List;
 import java.util.Map;
 import java.util.Set;
 import java.util.Vector;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.servlet.ServletOutputStream;
 import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
 import javax.servlet.http.HttpSession;
import org.apache.commons.fileupload.FileItem;
import org.apache.commons.fileupload.FileItemFactory;
import org.apache.commons.fileupload.disk.DiskFileItemFactory;
import org.apache.commons.fileupload.servlet.ServletFileUpload;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.FilenameUtils;
 import org.apache.struts2.ServletActionContext;
import org.apache.struts2.dispatcher.multipart.MultiPartRequestWrapper;
 import org.apache.struts2.interceptor.ServletRequestAware;
import serverInfo.ServerInfo;

 public class CommunicateAction extends BaseAction
   implements ServletRequestAware
 {
   private static final long serialVersionUID = -2935007868903382201L;
   private HttpServletRequest request;
   private Integer port = 1111;
 
   public static ownCommunicateCore core = ownCommunicateCore.getCore(ServerInfo.getServerIP(), ServerInfo.getServerPort());

   private ownSignal signal;
   //private sbSignal sbsignal;
   private Integer maxPhase = Integer.valueOf(0);
   private Integer maxPrePassPhase = Integer.valueOf(0);
   private Integer maxTimingSchemeCount = Integer.valueOf(0);
   private Integer maxInductionSchemeCount = Integer.valueOf(0);
   private Integer maxCoordinationSchemeCount = Integer.valueOf(0);
   private Integer maxAreaCoordinationSchemeCount = Integer.valueOf(0);
   private Integer maxDailyPlanCount = Integer.valueOf(0);
   private Integer maxNumberOfWeekSchedule = Integer.valueOf(0);
   private Integer maxNumberOfHolidaySchedule = Integer.valueOf(0);
   private Integer maxDetectorCount = Integer.valueOf(0);
   private String softVersion = "";
   private Integer configuredPerPassPhaseCount = Integer.valueOf(0);
   private Integer configuredTimingSchemeCount = Integer.valueOf(0);
   private Integer configuredInductionSchemeCount = Integer.valueOf(0);
   private Integer configuredCoordinationSchemeCount = Integer.valueOf(0);
   private Integer configuredAreaCoordinationSchemeCount = Integer.valueOf(0);
   private Integer configuredDailyPlanCount = Integer.valueOf(0);
   private Integer configuredNumberOfWeekSchedule = Integer.valueOf(0);
   private Integer configuredNumberOfHolidaySchedule = Integer.valueOf(0);
   private Integer configuredDetectorCount = Integer.valueOf(0);
   private Integer faultCount = Integer.valueOf(0);
   private String signalDeviceNumber = "";
   private String signalMACAddress = "";
   private Integer configuredMaxSecretPhaseCount = Integer.valueOf(0);
   private Integer configuredMaxTrafficSignsDailyPlanNumber = Integer.valueOf(0);
   private Integer configuredMaxTrafficSignsNumber = Integer.valueOf(0);
   private Integer trainSignalPriorityNumber = Integer.valueOf(0);
   private Integer currentControlPriority = Integer.valueOf(0);
 
   private String signalInternalVersion = "";
   private Integer configuredCoordinationInductionSchemeCount = Integer.valueOf(0);
   private Integer configuredSpecialHoursCount = Integer.valueOf(0);
   private Integer maxAdaptiveSchemeCount = Integer.valueOf(0);
   private Integer configuredAdaptiveSchemeCount = Integer.valueOf(0);
   private Integer maxMobileNumberCount = Integer.valueOf(0);
   private Integer configuredMobileNumberCount = Integer.valueOf(0);
   private Integer currentLightGroupBrightness = Integer.valueOf(0);
   private Integer configuredTrainSchemeCount = Integer.valueOf(0);
   private Integer configuredInducedInfoCount = Integer.valueOf(0);
   private Integer configuredTGScreenCount=Integer.valueOf(0);
   private Integer configuredTGTemplatgeCount=Integer.valueOf(0);
 
   private Integer configuredBusPhaseCount = Integer.valueOf(0);
 

   public Integer getConfiguredBusPhaseCount()
   {
     return this.configuredBusPhaseCount;
   }
 
   public void setConfiguredBusPhaseCount(Integer configuredBusPhaseCount) {
     this.configuredBusPhaseCount = configuredBusPhaseCount;
   }
 
   public Integer getMaxPhase() {
     return this.maxPhase;
   }
 
   public void setMaxPhase(Integer maxPhase) {
     this.maxPhase = maxPhase;
   }
 
   public Integer getMaxPrePassPhase() {
     return this.maxPrePassPhase;
   }
 
   public void setMaxPrePassPhase(Integer maxPrePassPhase) {
     this.maxPrePassPhase = maxPrePassPhase;
   }
 
   public Integer getMaxTimingSchemeCount() {
     return this.maxTimingSchemeCount;
   }
 
   public void setMaxTimingSchemeCount(Integer maxTimingSchemeCount) {
     this.maxTimingSchemeCount = maxTimingSchemeCount;
   }
 
   public Integer getMaxInductionSchemeCount() {
     return this.maxInductionSchemeCount;
   }
 
   public void setMaxInductionSchemeCount(Integer maxInductionSchemeCount) {
     this.maxInductionSchemeCount = maxInductionSchemeCount;
   }
 
   public Integer getMaxCoordinationSchemeCount() {
     return this.maxCoordinationSchemeCount;
   }
 
   public void setMaxCoordinationSchemeCount(Integer maxCoordinationSchemeCount) {
     this.maxCoordinationSchemeCount = maxCoordinationSchemeCount;
   }
 
   public Integer getMaxAreaCoordinationSchemeCount() {
     return this.maxAreaCoordinationSchemeCount;
   }
 
   public void setMaxAreaCoordinationSchemeCount(Integer maxAreaCoordinationSchemeCount)
   {
     this.maxAreaCoordinationSchemeCount = maxAreaCoordinationSchemeCount;
   }
 
   public Integer getMaxDailyPlanCount() {
     return this.maxDailyPlanCount;
   }
 
   public void setMaxDailyPlanCount(Integer maxDailyPlanCount) {
     this.maxDailyPlanCount = maxDailyPlanCount;
   }
 
   public Integer getMaxNumberOfWeekSchedule() {
     return this.maxNumberOfWeekSchedule;
   }
 
   public void setMaxNumberOfWeekSchedule(Integer maxNumberOfWeekSchedule) {
     this.maxNumberOfWeekSchedule = maxNumberOfWeekSchedule;
   }
 
   public Integer getMaxNumberOfHolidaySchedule() {
     return this.maxNumberOfHolidaySchedule;
   }
 
   public void setMaxNumberOfHolidaySchedule(Integer maxNumberOfHolidaySchedule) {
     this.maxNumberOfHolidaySchedule = maxNumberOfHolidaySchedule;
   }
 
   public Integer getMaxDetectorCount() {
     return this.maxDetectorCount;
   }
 
   public void setMaxDetectorCount(Integer maxDetectorCount) {
     this.maxDetectorCount = maxDetectorCount;
   }
 
   public String getSoftVersion() {
     return this.softVersion;
   }
 
   public void setSoftVersion(String softVersion) {
     this.softVersion = softVersion;
   }
 
   public Integer getConfiguredPerPassPhaseCount() {
     return this.configuredPerPassPhaseCount;
   }
 
   public void setConfiguredPerPassPhaseCount(Integer configuredPerPassPhaseCount) {
     this.configuredPerPassPhaseCount = configuredPerPassPhaseCount;
   }
 
   public Integer getConfiguredTimingSchemeCount() {
     return this.configuredTimingSchemeCount;
   }
 
   public void setConfiguredTimingSchemeCount(Integer configuredTimingSchemeCount) {
     this.configuredTimingSchemeCount = configuredTimingSchemeCount;
   }
 
   public Integer getConfiguredInductionSchemeCount() {
     return this.configuredInductionSchemeCount;
   }
 
   public void setConfiguredInductionSchemeCount(Integer configuredInductionSchemeCount)
   {
     this.configuredInductionSchemeCount = configuredInductionSchemeCount;
   }
 
   public Integer getConfiguredCoordinationSchemeCount() {
     return this.configuredCoordinationSchemeCount;
   }
 
   public void setConfiguredCoordinationSchemeCount(Integer configuredCoordinationSchemeCount)
   {
     this.configuredCoordinationSchemeCount = configuredCoordinationSchemeCount;
   }
 
   public Integer getConfiguredAreaCoordinationSchemeCount() {
     return this.configuredAreaCoordinationSchemeCount;
   }
 
   public void setConfiguredAreaCoordinationSchemeCount(Integer configuredAreaCoordinationSchemeCount)
   {
     this.configuredAreaCoordinationSchemeCount = configuredAreaCoordinationSchemeCount;
   }
 
   public Integer getConfiguredDailyPlanCount() {
     return this.configuredDailyPlanCount;
   }
 
   public void setConfiguredDailyPlanCount(Integer configuredDailyPlanCount) {
     this.configuredDailyPlanCount = configuredDailyPlanCount;
   }
 
   public Integer getConfiguredNumberOfWeekSchedule() {
     return this.configuredNumberOfWeekSchedule;
   }
 
   public void setConfiguredNumberOfWeekSchedule(Integer configuredNumberOfWeekSchedule)
   {
     this.configuredNumberOfWeekSchedule = configuredNumberOfWeekSchedule;
   }
 
   public Integer getConfiguredNumberOfHolidaySchedule() {
     return this.configuredNumberOfHolidaySchedule;
   }
 
   public void setConfiguredNumberOfHolidaySchedule(Integer configuredNumberOfHolidaySchedule)
   {
     this.configuredNumberOfHolidaySchedule = configuredNumberOfHolidaySchedule;
   }
 
   public Integer getConfiguredDetectorCount() {
     return this.configuredDetectorCount;
   }
 
   public void setConfiguredDetectorCount(Integer configuredDetectorCount) {
     this.configuredDetectorCount = configuredDetectorCount;
   }
 
   public Integer getFaultCount() {
     return this.faultCount;
   }
 
   public void setFaultCount(Integer faultCount) {
     this.faultCount = faultCount;
   }
 
   public String getSignalDeviceNumber() {
     return this.signalDeviceNumber;
   }
 
   public void setSignalDeviceNumber(String signalDeviceNumber) {
     this.signalDeviceNumber = signalDeviceNumber;
   }
 
   public String getSignalMACAddress() {
     return this.signalMACAddress;
   }
 
   public void setSignalMACAddress(String signalMACAddress) {
     this.signalMACAddress = signalMACAddress;
   }
 
   public Integer getConfiguredMaxSecretPhaseCount() {
     return this.configuredMaxSecretPhaseCount;
   }
 
   public void setConfiguredMaxSecretPhaseCount(Integer configuredMaxSecretPhaseCount)
   {
     this.configuredMaxSecretPhaseCount = configuredMaxSecretPhaseCount;
   }
 
   public Integer getConfiguredMaxTrafficSignsDailyPlanNumber() {
     return this.configuredMaxTrafficSignsDailyPlanNumber;
   }
 
   public void setConfiguredMaxTrafficSignsDailyPlanNumber(Integer configuredMaxTrafficSignsDailyPlanNumber)
   {
     this.configuredMaxTrafficSignsDailyPlanNumber = configuredMaxTrafficSignsDailyPlanNumber;
   }
 
   public Integer getConfiguredMaxTrafficSignsNumber() {
     return this.configuredMaxTrafficSignsNumber;
   }
 
   public void setConfiguredMaxTrafficSignsNumber(Integer configuredMaxTrafficSignsNumber)
   {
     this.configuredMaxTrafficSignsNumber = configuredMaxTrafficSignsNumber;
   }
 
   public Integer getTrainSignalPriorityNumber() {
     return this.trainSignalPriorityNumber;
   }
 
   public void setTrainSignalPriorityNumber(Integer trainSignalPriorityNumber) {
     this.trainSignalPriorityNumber = trainSignalPriorityNumber;
   }
 
   public Integer getCurrentControlPriority() {
     return this.currentControlPriority;
   }
 
   public void setCurrentControlPriority(Integer currentControlPriority) {
     this.currentControlPriority = currentControlPriority;
   }
 
   public static long getSerialversionuid() {
     return -2935007868903382201L;
   }
 
   public String getSignalInternalVersion() {
     return this.signalInternalVersion;
   }
 
   public void setSignalInternalVersion(String signalInternalVersion) {
     this.signalInternalVersion = signalInternalVersion;
   }
 
   public Integer getConfiguredCoordinationInductionSchemeCount() {
     return this.configuredCoordinationInductionSchemeCount;
   }
 
   public void setConfiguredCoordinationInductionSchemeCount(Integer configuredCoordinationInductionSchemeCount)
   {
     this.configuredCoordinationInductionSchemeCount = configuredCoordinationInductionSchemeCount;
   }
 
   public Integer getConfiguredSpecialHoursCount() {
     return this.configuredSpecialHoursCount;
   }
 
   public void setConfiguredSpecialHoursCount(Integer configuredSpecialHoursCount) {
     this.configuredSpecialHoursCount = configuredSpecialHoursCount;
   }
 
   public Integer getMaxAdaptiveSchemeCount() {
     return this.maxAdaptiveSchemeCount;
   }
 
   public void setMaxAdaptiveSchemeCount(Integer maxAdaptiveSchemeCount) {
     this.maxAdaptiveSchemeCount = maxAdaptiveSchemeCount;
   }
 
   public Integer getConfiguredAdaptiveSchemeCount() {
     return this.configuredAdaptiveSchemeCount;
   }
 
   public void setConfiguredAdaptiveSchemeCount(Integer configuredAdaptiveSchemeCount)
   {
     this.configuredAdaptiveSchemeCount = configuredAdaptiveSchemeCount;
   }
 
   public Integer getMaxMobileNumberCount() {
     return this.maxMobileNumberCount;
   }
 
   public void setMaxMobileNumberCount(Integer maxMobileNumberCount) {
     this.maxMobileNumberCount = maxMobileNumberCount;
   }
 
   public Integer getConfiguredMobileNumberCount() {
     return this.configuredMobileNumberCount;
   }
 
   public void setConfiguredMobileNumberCount(Integer configuredMobileNumberCount) {
     this.configuredMobileNumberCount = configuredMobileNumberCount;
   }
 
   public Integer getCurrentLightGroupBrightness() {
     return this.currentLightGroupBrightness;
   }
 
   public void setCurrentLightGroupBrightness(Integer currentLightGroupBrightness) {
     this.currentLightGroupBrightness = currentLightGroupBrightness;
   }
 
   public Integer getConfiguredTrainSchemeCount() {
     return this.configuredTrainSchemeCount;
   }
 
   public void setConfiguredTrainSchemeCount(Integer configuredTrainSchemeCount) {
     this.configuredTrainSchemeCount = configuredTrainSchemeCount;
   }
 
   public Integer getConfiguredInducedInfoCount() {
     return this.configuredInducedInfoCount;
   }
 
   public void setConfiguredInducedInfoCount(Integer configuredInducedInfoCount) {
     this.configuredInducedInfoCount = configuredInducedInfoCount;
   }
 
   protected void ListpageInAction()
     throws Exception
   {
   }
 
   private void ConnectSignal(String ip, Integer port) throws Exception
   {
     core.Open();
     if(port==1111)this.signal = ownSignal.getSignal(ip, 1111, core);
     else {
    	 this.signal = ownSignal.getSignal(ip, port, core);
    	 //this.signal.setP
     }
   }
 
   private void ConnectBy4G(String ip) throws Exception {
	   ConnectSignal(ip, 8126);
   }
   
   private void ConnectByLan(String ip) throws Exception {
	   ConnectSignal(ip, 1111);
   }
   
   private String Connect(Integer SIGID, int type) throws Exception {
	     String ip = "", ip4G = "";
	     Signal signal = new SignalService().FindById(SIGID);
	     ip = signal.getIp();
	     ip4G = signal.getIp2();
	     if(type==1) {	// 4G mode
	    	 if(ip4G.equals(""))ConnectBy4G(ip);
	    	 else ConnectBy4G(ip4G);
	    	 return ip;
	     }else if(type==2){	// lan mode
	    	 ConnectByLan(ip);
	    	 return ip;
	     }else {	// run by setting
	    	 boolean is4G = signal.is4GType();
	    	 if(is4G) {
	    		 //System.out.println("$$$$$$$$$$$$$$ Connect By 4G(5U)");
	    		 if(ip4G==null) {
	    			 //System.out.println("$$$$$$$$$$$$$$ is4G is null, Connect By 4G(5U)");
	    			 ConnectBy4G(ip);
	    		 }
	    		 else if(ip4G.equals("")) {
	    			 //System.out.println("$$$$$$$$$$$$$$ is4G is blank, Connect By 4G(5U)");
		    		 ConnectBy4G(ip);
		    	 }
		    	 else ConnectBy4G(ip4G);
	    	 } else {
	    		 //System.out.println("$$$$$$$$$$$$$$ Connect By LAN(5U)");
	    		 ConnectByLan(ip);
	    	 }
	    	 return ip;
	     }
	     //return "";
   }
   private String Connect(Integer SIGID) throws Exception
   {
	   int type = 0;
	   if(ServletActionContext.getRequest().getParameter("conntype")!=null) {
		   type = Integer.valueOf(ServletActionContext.getRequest().getParameter("conntype"));
	   } else {
		   System.out.println("Don't indicate the connect type(5U), Connected as original mode");
	   }
	   return Connect(SIGID, type);
   }

   private void ConnectByIP(String IP) throws Exception {
	   String remoteip="";
	   if(remoteip.equals("")) {
	    	 //System.out.println("****local mode, connect by 1111");
	    	 ConnectSignal(IP, 1111);
	     }
	     else {
	         Pattern p= Pattern.compile("([0-9]|[0-9]\\d|1\\d{2}|2[0-1]\\d|25[0-5])(\\.(\\d|[0-9]\\d|1\\d{2}|2[0-4]\\d|25[0-5])){3}");          
	         Matcher m = p.matcher(remoteip);  
	         
	         boolean match = m.matches();  
	         if(match) {
	        	 //System.out.println("****4G mode, from remoteip="+remoteip);
	        	 ConnectSignal(IP, 8126);	// 本地服务端口
	         }else {
	        	 //System.out.println("****remote ip don't match, connect by local mode, ip="+IP);
	        	 ConnectSignal(IP, 1111);
	         }	 
	     }
     //ConnectSignal(IP, this.port);
   }


   
   // other start
   public String LoadSignalBaseInfo() throws Exception {
	   System.out.println("**********************LoadSignalBaseInfo");
	   int id=Integer.parseInt(ServletActionContext.getRequest().getParameter("SIGNALID"));
	   SignalService signalService = new SignalService();
	   Signal tmpsignal = signalService.FindById(id);System.out.println("**********************LoadSignalBaseInfo = "+id);
	   Map<String, Object> map = new HashMap<>();
	   map.put("NtcIP", tmpsignal.getNtcip());
	   map.put("type", tmpsignal.getConnectioType());
	   this.resultObj = new JSONObject(map);
	   System.out.println(this.resultObj.toString());
	   setResultObj(this.resultObj);
	   return "connect";
   }
   // other end
   
   protected int getPages(int totals, int rows) {
	   int pages = totals/rows;
	   int b = totals%rows;
	   if(b>0) {
		   pages++;
	   }
	   return pages;
   }
   
   public String GetSignalConnectorLog() throws Exception {
       Map rtnmap = new HashMap();
       ArrayList<Map<String, String>> al = new ArrayList();
       String path = System.getProperty("catalina.home") + "\\webapps\\SignalConnector\\log";
       System.out.println(path);

       File file = new File(path);
       File[] fs = file.listFiles();
       for (File f : fs) {
               if (!f.isDirectory() && f.getName().endsWith(".txt")) {
                       Map m = new HashMap();
                       m.put("filename", f.getName());
                       m.put("filepath", "/../SignalConnector/log/" + f.getName());
                       al.add(m);
                       System.out.println("==" + f.getAbsolutePath());
               }
       }
       rtnmap.put("total", al.size());
       rtnmap.put("rows", al);

       resultObj = new JSONObject(rtnmap);
       setResultObj(resultObj);
       System.out.println(resultObj);
       return "connect";
   }
   public void GetSignalParameter() throws Exception
   {System.out.println("***************************GetSignalParameter ");
     int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();System.out.println("***************************GetSignalParameter id1= "+id);
     Connect(Integer.valueOf(id));System.out.println("***************************GetSignalParameter id= "+id);
 
     ownSignalBaseInformationEntry rtn = this.signal.getSignalBaseInformation(new ownCmdSignalBaseInformation.ownSignalBaseInformationCommand[] { 
       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.maxPhase, 
       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.maxPrePassPhase, 
       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.maxTimingSchemeCount, 
       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.maxInductionSchemeCount, 
       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.maxCoordinationSchemeCount, 
       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.maxAreaCoordinationSchemeCount, 
       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.maxDailyPlanCount, 
       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.maxNumberOfWeekSchedule, 
       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.maxNumberOfHolidaySchedule, 
       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.maxDetectorCount, 
       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.softVersion, 
       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.configuredPerPassPhaseCount, 
       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.configuredTimingSchemeCount, 
       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.configuredInductionSchemeCount, 
       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.configuredCoordinationSchemeCount, 
       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.configuredAreaCoordinationSchemeCount, 
       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.configuredDailyPlanCount, 
       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.configuredNumberOfWeekSchedule, 
       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.configuredNumberOfHolidaySchedule, 
       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.configuredDetectorCount, 
       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.faultCount, 
       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.signalDeviceNumber, 
       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.signalInternalVersion, 
       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.configuredMaxSecretPhaseCount, 
       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.configuredMaxTrafficSignsDailyPlanNumber, 
       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.configuredMaxTrafficSignsNumber, 
       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.configuredCoordinationInductionSchemeCount, 
       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.currentControlPriority, 
       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.configuredSpecialHoursCount, 
       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.maxAdaptiveSchemeCount, 
       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.configuredAdaptiveSchemeCount, 
       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.maxMobileNumberCount, 
       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.configuredMobileNumberCount, 
       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.currentLightGroupBrightness, 
       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.configuredTrainSchemeCount, 
       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.configuredInducedInfoCount, 
       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.configuredTGScreenCount,
       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.configuredTGTemplatgeCount,
       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.operationRecordCount, 
       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.configuredBusPhaseCount });
 
     if (rtn.getSucceed()) {
       this.maxPhase = Integer.valueOf(rtn.maxPhase);
       this.maxPrePassPhase = Integer.valueOf(rtn.maxPrePassPhase);
       this.maxTimingSchemeCount = Integer.valueOf(rtn.maxTimingSchemeCount);
       this.maxInductionSchemeCount = Integer.valueOf(rtn.maxInductionSchemeCount);
       this.maxCoordinationSchemeCount = Integer.valueOf(rtn.maxCoordinationSchemeCount);
       this.maxAreaCoordinationSchemeCount = Integer.valueOf(rtn.maxAreaCoordinationSchemeCount);
       this.maxDailyPlanCount = Integer.valueOf(rtn.maxDailyPlanCount);
       this.maxNumberOfWeekSchedule = Integer.valueOf(rtn.maxNumberOfWeekSchedule);
       this.maxNumberOfHolidaySchedule = Integer.valueOf(rtn.maxNumberOfHolidaySchedule);
       this.maxDetectorCount = Integer.valueOf(rtn.maxDetectorCount);
       this.softVersion = rtn.softVersion;
       this.configuredPerPassPhaseCount = Integer.valueOf(rtn.configuredPerPassPhaseCount);
       this.configuredTimingSchemeCount = Integer.valueOf(rtn.configuredTimingSchemeCount);
       this.configuredInductionSchemeCount = Integer.valueOf(rtn.configuredInductionSchemeCount);
       this.configuredCoordinationSchemeCount = Integer.valueOf(rtn.configuredCoordinationSchemeCount);
       this.configuredAreaCoordinationSchemeCount = Integer.valueOf(rtn.configuredAreaCoordinationSchemeCount);
       this.configuredDailyPlanCount = Integer.valueOf(rtn.configuredDailyPlanCount);
       this.configuredNumberOfWeekSchedule = Integer.valueOf(rtn.configuredNumberOfWeekSchedule);
       this.configuredNumberOfHolidaySchedule = Integer.valueOf(rtn.configuredNumberOfHolidaySchedule);
       this.configuredDetectorCount = Integer.valueOf(rtn.configuredDetectorCount);
       this.faultCount = Integer.valueOf(rtn.faultCount);
       this.signalDeviceNumber = rtn.signalDeviceNumber;
 
       this.signalInternalVersion = rtn.signalInternalVersion;
       this.configuredMaxSecretPhaseCount = Integer.valueOf(rtn.configuredMaxSecretPhaseCount);
       this.configuredMaxTrafficSignsDailyPlanNumber = Integer.valueOf(rtn.configuredMaxTrafficSignsDailyPlanNumber);
       this.configuredMaxTrafficSignsNumber = Integer.valueOf(rtn.configuredMaxTrafficSignsNumber);
       this.configuredCoordinationInductionSchemeCount = Integer.valueOf(rtn.configuredCoordinationInductionSchemeCount);
       this.currentControlPriority = Integer.valueOf(rtn.currentControlPriority);
 
       this.configuredSpecialHoursCount = Integer.valueOf(rtn.configuredSpecialHoursCount);
       this.maxAdaptiveSchemeCount = Integer.valueOf(rtn.maxAdaptiveSchemeCount);
       this.configuredAdaptiveSchemeCount = Integer.valueOf(rtn.configuredAdaptiveSchemeCount);
       this.maxMobileNumberCount = Integer.valueOf(rtn.maxMobileNumberCount);
       this.configuredMobileNumberCount = Integer.valueOf(rtn.configuredMobileNumberCount);
       this.currentLightGroupBrightness = Integer.valueOf(rtn.currentLightGroupBrightness);
       this.configuredTrainSchemeCount = Integer.valueOf(rtn.configuredTrainSchemeCount);
       this.configuredInducedInfoCount = Integer.valueOf(rtn.configuredInducedInfoCount);
       this.configuredTGScreenCount=Integer.valueOf(rtn.configuredTGScreenCount);
       this.configuredTGTemplatgeCount=Integer.valueOf(rtn.configuredTGTemplatgeCount);
       this.configuredBusPhaseCount = Integer.valueOf(rtn.configuredBusPhaseCount);
     }
   }
 
   public void GetSignalParameterEx()
     throws Exception
   {
     ownSignalBaseInformationEntry rtn = this.signal.getSignalBaseInformation(new ownCmdSignalBaseInformation.ownSignalBaseInformationCommand[] { 
       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.maxPhase, 
       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.maxPrePassPhase, 
       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.maxTimingSchemeCount, 
       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.maxInductionSchemeCount, 
       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.maxCoordinationSchemeCount, 
       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.maxAreaCoordinationSchemeCount, 
       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.maxDailyPlanCount, 
       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.maxNumberOfWeekSchedule, 
       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.maxNumberOfHolidaySchedule, 
       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.maxDetectorCount, 
       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.softVersion, 
       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.configuredPerPassPhaseCount, 
       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.configuredTimingSchemeCount, 
       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.configuredInductionSchemeCount, 
       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.configuredCoordinationSchemeCount, 
       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.configuredAreaCoordinationSchemeCount, 
       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.configuredDailyPlanCount, 
       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.configuredNumberOfWeekSchedule, 
       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.configuredNumberOfHolidaySchedule, 
       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.configuredDetectorCount, 
       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.faultCount, 
       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.signalDeviceNumber });
 
     if (rtn.getSucceed()) {
       this.maxPhase = Integer.valueOf(rtn.maxPhase);
       this.maxPrePassPhase = Integer.valueOf(rtn.maxPrePassPhase);
       this.maxTimingSchemeCount = Integer.valueOf(rtn.maxTimingSchemeCount);
       this.maxInductionSchemeCount = Integer.valueOf(rtn.maxInductionSchemeCount);
       this.maxCoordinationSchemeCount = Integer.valueOf(rtn.maxCoordinationSchemeCount);
       this.maxAreaCoordinationSchemeCount = Integer.valueOf(rtn.maxAreaCoordinationSchemeCount);
       this.maxDailyPlanCount = Integer.valueOf(rtn.maxDailyPlanCount);
       this.maxNumberOfWeekSchedule = Integer.valueOf(rtn.maxNumberOfWeekSchedule);
       this.maxNumberOfHolidaySchedule = Integer.valueOf(rtn.maxNumberOfHolidaySchedule);
       this.maxDetectorCount = Integer.valueOf(rtn.maxDetectorCount);
       this.softVersion = rtn.softVersion;
       this.configuredPerPassPhaseCount = Integer.valueOf(rtn.configuredPerPassPhaseCount);
       this.configuredTimingSchemeCount = Integer.valueOf(rtn.configuredTimingSchemeCount);
       this.configuredInductionSchemeCount = Integer.valueOf(rtn.configuredInductionSchemeCount);
       this.configuredCoordinationSchemeCount = Integer.valueOf(rtn.configuredCoordinationSchemeCount);
       this.configuredAreaCoordinationSchemeCount = Integer.valueOf(rtn.configuredAreaCoordinationSchemeCount);
       this.configuredDailyPlanCount = Integer.valueOf(rtn.configuredDailyPlanCount);
       this.configuredNumberOfWeekSchedule = Integer.valueOf(rtn.configuredNumberOfWeekSchedule);
       this.configuredNumberOfHolidaySchedule = Integer.valueOf(rtn.configuredNumberOfHolidaySchedule);
       this.configuredDetectorCount = Integer.valueOf(rtn.configuredDetectorCount);
       this.faultCount = Integer.valueOf(rtn.faultCount);
       this.signalDeviceNumber = rtn.signalDeviceNumber;
 
       this.configuredMaxSecretPhaseCount = Integer.valueOf(rtn.configuredMaxSecretPhaseCount);
       this.configuredMaxTrafficSignsDailyPlanNumber = Integer.valueOf(rtn.configuredMaxTrafficSignsDailyPlanNumber);
       this.configuredMaxTrafficSignsNumber = Integer.valueOf(rtn.configuredMaxTrafficSignsNumber);
 
       this.currentControlPriority = Integer.valueOf(rtn.currentControlPriority);
     }
   }
 
   public String GetSingleConfigInfoByJson()
     throws Exception
   {
     GetSignalParameter();
 
     ArrayList<Object> al = new ArrayList<Object>();
     Map<String, Object> m = new HashMap<String, Object>();
     m.put("maxPhase", this.maxPhase);
     m.put("maxPrePassPhase", this.maxPrePassPhase);
     m.put("maxTimingSchemeCount", this.maxTimingSchemeCount);
     m.put("maxInductionSchemeCount", this.maxInductionSchemeCount);
     m.put("maxCoordinationSchemeCount", this.maxCoordinationSchemeCount);
     m.put("maxAreaCoordinationSchemeCount", this.maxAreaCoordinationSchemeCount);
     m.put("maxDailyPlanCount", this.maxDailyPlanCount);
     m.put("maxNumberOfWeekSchedule", this.maxNumberOfWeekSchedule);
     m.put("maxNumberOfHolidaySchedule", this.maxNumberOfHolidaySchedule);
     m.put("maxDetectorCount", this.maxDetectorCount);
 
     m.put("softVersion", this.softVersion);
     m.put("configuredPerPassPhaseCount", this.configuredPerPassPhaseCount);
     m.put("configuredTimingSchemeCount", this.configuredTimingSchemeCount);
     m.put("configuredInductionSchemeCount", this.configuredInductionSchemeCount);
     m.put("configuredCoordinationSchemeCount", this.configuredCoordinationSchemeCount);
     m.put("configuredAreaCoordinationSchemeCount", this.configuredAreaCoordinationSchemeCount);
     m.put("configuredDailyPlanCount", this.configuredDailyPlanCount);
     m.put("configuredNumberOfWeekSchedule", this.configuredNumberOfWeekSchedule);
     m.put("configuredNumberOfHolidaySchedule", this.configuredNumberOfHolidaySchedule);
     m.put("configuredDetectorCount", this.configuredDetectorCount);
 
     m.put("faultCount", this.faultCount);
     m.put("signalDeviceNumber", this.signalDeviceNumber);
     m.put("signalMACAddress", this.signalMACAddress);
     m.put("configuredMaxSecretPhaseCount", this.configuredMaxSecretPhaseCount);
     m.put("configuredMaxTrafficSignsDailyPlanNumber", this.configuredMaxTrafficSignsDailyPlanNumber);
     m.put("configuredMaxTrafficSignsNumber", this.configuredMaxTrafficSignsNumber);
     m.put("trainSignalPriorityNumber", this.trainSignalPriorityNumber);
     m.put("currentControlPriority", this.currentControlPriority);
 
     m.put("signalInternalVersion", this.signalInternalVersion);
     m.put("configuredCoordinationInductionSchemeCount", this.configuredCoordinationInductionSchemeCount);
     m.put("configuredSpecialHoursCount", this.configuredSpecialHoursCount);
     m.put("maxAdaptiveSchemeCount", this.maxAdaptiveSchemeCount);
     m.put("configuredAdaptiveSchemeCount", this.configuredAdaptiveSchemeCount);
     m.put("maxMobileNumberCount", this.maxMobileNumberCount);
     m.put("configuredMobileNumberCount", this.configuredMobileNumberCount);
     m.put("currentLightGroupBrightness", this.currentLightGroupBrightness);
     m.put("configuredTrainSchemeCount", this.configuredTrainSchemeCount);
     m.put("configuredInducedInfoCount", this.configuredInducedInfoCount);
     m.put("configuredTGScreenCount", this.configuredTGScreenCount);
     m.put("configuredTGTemplatgeCount", this.configuredTGTemplatgeCount);
     m.put("configuredBusPhaseCount", this.configuredBusPhaseCount);
     m.put("success", "ok");
     al.add(m);
     
     this.resultArray = new JSONArray(al);
     System.out.println(this.resultArray.toString());
     setResultArray(this.resultArray);
     return this.JSONARRAYSINESSMESSAGE;
   }
	private String GetChannels(ownDirectionLanesInfo n1){
		
		String channel="";
	    for (int i=0;i<n1.laneCount;i++){
	    	String channelone="";
	    	channelone = n1.laneInfo.get(i).getStraight()==true?"1":channelone;
	    	channelone = n1.laneInfo.get(i).getTurnLeft()==true?"2":channelone;
	    	channelone = n1.laneInfo.get(i).getTurnRight()==true?"3":channelone;
	    	channelone = n1.laneInfo.get(i).getSidewalk()==true?"4":channelone;
	    	channelone = n1.laneInfo.get(i).getNonMotorized()==true?"5":channelone;
	    	channelone = n1.laneInfo.get(i).getTurnRound()==true?"6":channelone;
	    	channelone = n1.laneInfo.get(i).getExtend1()==true?"7":channelone;
	    	channelone = n1.laneInfo.get(i).getExtend2()==true?"8":channelone;
	    	
	    	channel = channel + channelone;
	    }
	    
	    return channel;
	}
	@SuppressWarnings("unchecked")
	private Map GetChannelMap(String direction,boolean light,int index)
	{
		Map m = new HashMap();
		m.put("direction", direction);
		m.put("channelIndex", String.valueOf(index));
		m.put("light",light==true? "1":"0");
		return m;
	}
	@SuppressWarnings("unchecked")
	public String ReadChannelDetectionConfiguration() throws Exception {
	     int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();	     
	     Connect(Integer.valueOf(id));
		Map rtnmap = new HashMap();
		ownChannelDetectionConfigurationEntry rtn = signal.getChannelDetectionConfiguration();
		ArrayList<Map<String, String>> al = new ArrayList();
		if (rtn.getSucceed()){
			al.add(GetChannelMap("1",rtn.getNorthChanel1(),1));
			al.add(GetChannelMap("1",rtn.getNorthChanel2(),2));
			al.add(GetChannelMap("1",rtn.getNorthChanel3(),3));
			al.add(GetChannelMap("1",rtn.getNorthChanel4(),4));
			al.add(GetChannelMap("1",rtn.getNorthChanel5(),5));
			al.add(GetChannelMap("1",rtn.getNorthChanel6(),6));
			al.add(GetChannelMap("1",rtn.getNorthChanel7(),7));
			al.add(GetChannelMap("1",rtn.getNorthChanel8(),8));
			
			al.add(GetChannelMap("4",rtn.getEastChanel1(),1));
			al.add(GetChannelMap("4",rtn.getEastChanel2(),2));
			al.add(GetChannelMap("4",rtn.getEastChanel3(),3));
			al.add(GetChannelMap("4",rtn.getEastChanel4(),4));
			al.add(GetChannelMap("4",rtn.getEastChanel5(),5));
			al.add(GetChannelMap("4",rtn.getEastChanel6(),6));
			al.add(GetChannelMap("4",rtn.getEastChanel7(),7));
			al.add(GetChannelMap("4",rtn.getEastChanel8(),8));
			
			al.add(GetChannelMap("7",rtn.getSouthChanel1(),1));
			al.add(GetChannelMap("7",rtn.getSouthChanel2(),2));
			al.add(GetChannelMap("7",rtn.getSouthChanel3(),3));
			al.add(GetChannelMap("7",rtn.getSouthChanel4(),4));
			al.add(GetChannelMap("7",rtn.getSouthChanel5(),5));
			al.add(GetChannelMap("7",rtn.getSouthChanel6(),6));
			al.add(GetChannelMap("7",rtn.getSouthChanel7(),7));
			al.add(GetChannelMap("7",rtn.getSouthChanel8(),8));
			
			al.add(GetChannelMap("A",rtn.getWestChanel1(),1));
			al.add(GetChannelMap("A",rtn.getWestChanel2(),2));
			al.add(GetChannelMap("A",rtn.getWestChanel3(),3));
			al.add(GetChannelMap("A",rtn.getWestChanel4(),4));
			al.add(GetChannelMap("A",rtn.getWestChanel5(),5));
			al.add(GetChannelMap("A",rtn.getWestChanel6(),6));
			al.add(GetChannelMap("A",rtn.getWestChanel7(),7));
			al.add(GetChannelMap("A",rtn.getWestChanel8(),8));
			rtnmap.put("success", "ok");
		}else
		{
			rtnmap.put("success", "");
		}

		rtnmap.put("total", al.size());
		rtnmap.put("rows", al);
			
		resultObj=new JSONObject(rtnmap); 
		System.out.println(resultObj);
		setResultObj(resultObj);
		
		return "connect";
	}
	/*
	 * 2.63.4.	设置通道
	 */
	public String WriteChannelDetectionConfiguration() throws Exception {
	     int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();	     
	     Connect(Integer.valueOf(id));
		
		resultObj = JSONObject.parseObject(getJsonObjects());
	    Map map = new HashMap(); 
	    for(Iterator iter = resultObj.keySet().iterator(); iter.hasNext();){ 
	        String key = (String)iter.next(); 
	        map.put(key, resultObj.get(key)); 
	    } 
	  
	    
	    ownChannelDetectionConfigurationEntry OutputConfiguration = new ownChannelDetectionConfigurationEntry();
	    
	    JSONArray array = JSONArray.parseArray(map.get("signallithts").toString()); 	 
	    List<Signallights> list = new ArrayList(); 	
	    
	    OutputConfiguration.setNorthChanel1(false);
	    OutputConfiguration.setNorthChanel2(false);
	    OutputConfiguration.setNorthChanel3(false);
	    OutputConfiguration.setNorthChanel4(false);
	    OutputConfiguration.setNorthChanel5(false);
	    OutputConfiguration.setNorthChanel6(false);
	    OutputConfiguration.setNorthChanel7(false);
	    OutputConfiguration.setNorthChanel8(false);
	    
	    OutputConfiguration.setEastChanel1(false);
	    OutputConfiguration.setEastChanel2(false);
	    OutputConfiguration.setEastChanel3(false);
	    OutputConfiguration.setEastChanel4(false);
	    OutputConfiguration.setEastChanel5(false);
	    OutputConfiguration.setEastChanel6(false);
	    OutputConfiguration.setEastChanel7(false);
	    OutputConfiguration.setEastChanel8(false);
	    
	    OutputConfiguration.setSouthChanel1(false);
	    OutputConfiguration.setSouthChanel2(false);
	    OutputConfiguration.setSouthChanel3(false);
	    OutputConfiguration.setSouthChanel4(false);
	    OutputConfiguration.setSouthChanel5(false);
	    OutputConfiguration.setSouthChanel6(false);
	    OutputConfiguration.setSouthChanel7(false);
	    OutputConfiguration.setSouthChanel8(false);
	    
	    OutputConfiguration.setWestChanel1(false);
	    OutputConfiguration.setWestChanel2(false);
	    OutputConfiguration.setWestChanel3(false);
	    OutputConfiguration.setWestChanel4(false);
	    OutputConfiguration.setWestChanel5(false);
	    OutputConfiguration.setWestChanel6(false);
	    OutputConfiguration.setWestChanel7(false);
	    OutputConfiguration.setWestChanel8(false);
		
		 for(Iterator iter = array.iterator(); iter.hasNext();){ 
			   JSONObject jsonObject = (JSONObject)iter.next();
			   if ((jsonObject.getString("lights").equals("1"))&&(jsonObject.getString("direction").equals("1")))
			   {
				   OutputConfiguration.setNorthChanel1(true);			   
			   }
			   if ((jsonObject.getString("lights").equals("2"))&&(jsonObject.getString("direction").equals("1")))
			   {
				   OutputConfiguration.setNorthChanel2(true);				   
			   }
			   if ((jsonObject.getString("lights").equals("3")) &&(jsonObject.getString("direction").equals("1")))
			   {
				   OutputConfiguration.setNorthChanel3(true);			   
			   }
			   if ((jsonObject.getString("lights").equals("4"))&&(jsonObject.getString("direction").equals("1")))
			   {
				   OutputConfiguration.setNorthChanel4(true);				   
			   }
			   if ((jsonObject.getString("lights").equals("5"))&&(jsonObject.getString("direction").equals("1")))
			   {
				   OutputConfiguration.setNorthChanel5(true);					   
			   }
			   if ((jsonObject.getString("lights").equals("6"))&&(jsonObject.getString("direction").equals("1")))
			   {
				   OutputConfiguration.setNorthChanel6(true);				   
			   }
			   if ((jsonObject.getString("lights").equals("7"))&&(jsonObject.getString("direction").equals("1")))
			   {
				   OutputConfiguration.setNorthChanel7(true);			   
			   }
			   if ((jsonObject.getString("lights").equals("8")) &&(jsonObject.getString("direction").equals("1")))
			   {
				   OutputConfiguration.setNorthChanel8(true);				   
			   }
			   
			   
			   if ((jsonObject.getString("lights").equals("1"))&&(jsonObject.getString("direction").equals("4")))
			   {
				    OutputConfiguration.setEastChanel1(true);			   
			   }
			   if ((jsonObject.getString("lights").equals("2"))&&(jsonObject.getString("direction").equals("4")))
			   {
				   OutputConfiguration.setEastChanel2(true);			   
			   }
			   if ((jsonObject.getString("lights").equals("3")) &&(jsonObject.getString("direction").equals("4")))
			   {
				   OutputConfiguration.setEastChanel3(true);				   
			   }
			   if ((jsonObject.getString("lights").equals("4")) &&(jsonObject.getString("direction").equals("4")))
			   {
				   OutputConfiguration.setEastChanel4(true);				   
			   }
			   if ((jsonObject.getString("lights").equals("5"))&&(jsonObject.getString("direction").equals("4")))
			   {
				   OutputConfiguration.setEastChanel5(true);				   
			   }
			   if ((jsonObject.getString("lights").equals("6"))&&(jsonObject.getString("direction").equals("4")))
			   {
				   OutputConfiguration.setEastChanel6(true);				   
			   }
			   if ((jsonObject.getString("lights").equals("7"))&&(jsonObject.getString("direction").equals("4")))
			   {
				   OutputConfiguration.setEastChanel7(true);				   
			   }
			   if ((jsonObject.getString("lights").equals("8"))&&(jsonObject.getString("direction").equals("4")))
			   {
				   OutputConfiguration.setEastChanel8(true);				   
			   }
			   
			   if ((jsonObject.getString("lights").equals("1")) &&(jsonObject.getString("direction").equals("7")))
			   {
				   OutputConfiguration.setSouthChanel1(true);   
			   }
			   if ((jsonObject.getString("lights").equals("2")) &&(jsonObject.getString("direction").equals("7")))
			   {
				   OutputConfiguration.setSouthChanel2(true);   		   
			   }
			   if ((jsonObject.getString("lights").equals("3"))&&(jsonObject.getString("direction").equals("7")))
			   {
				   OutputConfiguration.setSouthChanel3(true);   		   
			   }
			   if ((jsonObject.getString("lights").equals("4"))&&(jsonObject.getString("direction").equals("7")))
			   {
				   OutputConfiguration.setSouthChanel4(true);   			   
			   }
			   if ((jsonObject.getString("lights").equals("5")) &&(jsonObject.getString("direction").equals("7")))
			   {
				   OutputConfiguration.setSouthChanel5(true);   		   
			   }
			   if ((jsonObject.getString("lights").equals("6")) &&(jsonObject.getString("direction").equals("7")))
			   {
				   OutputConfiguration.setSouthChanel6(true);   		   
			   }
			   if ((jsonObject.getString("lights").equals("7")) &&(jsonObject.getString("direction").equals("7")))
			   {
				   OutputConfiguration.setSouthChanel7(true);   			   
			   }
			   if ((jsonObject.getString("lights").equals("8")) &&(jsonObject.getString("direction").equals("7")))
			   {
				   OutputConfiguration.setSouthChanel8(true);   			   
			   }
			   
			   if ((jsonObject.getString("lights").equals("1")) &&(jsonObject.getString("direction").equals("A")))
			   {
				   OutputConfiguration.setWestChanel1(true);
			   }
			   if ((jsonObject.getString("lights").equals("2")) &&(jsonObject.getString("direction").equals("A")))
			   {
				   OutputConfiguration.setWestChanel2(true);			   
			   }
			   if ((jsonObject.getString("lights").equals("3")) &&(jsonObject.getString("direction").equals("A")))
			   {
				   OutputConfiguration.setWestChanel3(true);	   
			   }
			   if ((jsonObject.getString("lights").equals("4")) &&(jsonObject.getString("direction").equals("A")))
			   {
				   OutputConfiguration.setWestChanel4(true);		   
			   }
			   if ((jsonObject.getString("lights").equals("5")) &&(jsonObject.getString("direction").equals("A")))
			   {
				   OutputConfiguration.setWestChanel5(true);			   
			   }
			   if ((jsonObject.getString("lights").equals("6"))&&(jsonObject.getString("direction").equals("A")))
			   {
				   OutputConfiguration.setWestChanel6(true);	   
			   }
			   if ((jsonObject.getString("lights").equals("7"))&&(jsonObject.getString("direction").equals("A")))
			   {
				   OutputConfiguration.setWestChanel7(true);		   
			   }
			   if ((jsonObject.getString("lights").equals("8")) &&(jsonObject.getString("direction").equals("A")))
			   {
				   OutputConfiguration.setWestChanel8(true);			   
			   }
			   
		 }
		    Map rtnmap = new HashMap();
		    ownChannelDetectionConfigurationSetAnswer rtn = signal.setChannelDetectionConfiguration(OutputConfiguration);
		    if (rtn.getSucceed()){
		    	rtnmap.put("success", "ok");
		    }else{
		    	rtnmap.put("success", "");
		    }
		      
			resultObj=new JSONObject(rtnmap); 
			setResultObj(resultObj); 
			return "connect";
	}
	/*e
	 * 2.3.1.	查询路口渠化
	 */
	@SuppressWarnings("unchecked")
	public String ReadCrossingChannelizationInfo() throws Exception {
	     int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();	     
	     Connect(Integer.valueOf(id));
		Map rtnmap = new HashMap();
		ownCrossingChannelizationInfoEntry rtn = signal.getCrossingChannelizationInfo();
		if (rtn.getSucceed()){
			ownCrossingType crosstype  = rtn.crossingType;
			ownDirectionLanesInfo n1 = rtn.northEntrance;
			ownDirectionLanesInfo n2 = rtn.northExit;
			ownDirectionLanesInfo e1 = rtn.eastEntrance;
			ownDirectionLanesInfo e2 = rtn.eastExit;
			ownDirectionLanesInfo s1 = rtn.southEntrance;
			ownDirectionLanesInfo s2 = rtn.southExit;
			ownDirectionLanesInfo w1 = rtn.westEntrance;
			ownDirectionLanesInfo w2 = rtn.westExit;
			String shape = "";
			shape = String.valueOf(crosstype.getIndex());
		    if (shape.equals("1")){
		    	rtnmap.put("northEntrance", n1.laneCount);
		    	rtnmap.put("northEntranceChannel", GetChannels(n1));
		    	
		    	rtnmap.put("northExit",     n2.laneCount);
		    	rtnmap.put("northExitChannel", GetChannels(n2));
		    	
		    	rtnmap.put("eastEntrance",  e1.laneCount);
		    	rtnmap.put("eastEntranceChannel", GetChannels(e1));
		    	
		    	rtnmap.put("eastExit",      e2.laneCount);
		    	rtnmap.put("eastExitChannel", GetChannels(e2));
		    	
		    	rtnmap.put("southEntrance", s1.laneCount);
		    	rtnmap.put("southEntranceChannel", GetChannels(s1));
		    	
		    	rtnmap.put("southExit",     s2.laneCount);
		    	rtnmap.put("southExitChannel", GetChannels(s2));
		    	
		    	rtnmap.put("westEntrance",  w1.laneCount);
		    	rtnmap.put("westEntranceChannel", GetChannels(w1));
		    	
		    	rtnmap.put("westExit", w2.laneCount);
		    	rtnmap.put("westExitChannel", GetChannels(w2));
			  
		    }else if (shape.equals("2")){
		    	
		    	rtnmap.put("eastEntrance",  e1.laneCount);
		    	rtnmap.put("eastEntranceChannel", GetChannels(e1));
		    	
		    	rtnmap.put("eastExit",      e2.laneCount);
		    	rtnmap.put("eastExitChannel", GetChannels(e2));
		    	
		    	rtnmap.put("southEntrance", s1.laneCount);
		    	rtnmap.put("southEntranceChannel", GetChannels(s1));
		    	
		    	rtnmap.put("southExit",     s2.laneCount);
		    	rtnmap.put("southExitChannel", GetChannels(s2));
		    	
		    	rtnmap.put("westEntrance",  w1.laneCount);
		    	rtnmap.put("westEntranceChannel", GetChannels(w1));
		    	
		    	rtnmap.put("westExit", w2.laneCount);
		    	rtnmap.put("westExitChannel", GetChannels(w2));
			   
		    }else if (shape.equals("3")){
		    	rtnmap.put("northEntrance", n1.laneCount);
		    	rtnmap.put("northEntranceChannel", GetChannels(n1));
		    	
		    	rtnmap.put("northExit",     n2.laneCount);
		    	rtnmap.put("northExitChannel", GetChannels(n2));
		    	
		    	rtnmap.put("southEntrance", s1.laneCount);
		    	rtnmap.put("southEntranceChannel", GetChannels(s1));
		    	
		    	rtnmap.put("southExit",     s2.laneCount);
		    	rtnmap.put("southExitChannel", GetChannels(s2));
		    	
		    	rtnmap.put("westEntrance",  w1.laneCount);
		    	rtnmap.put("westEntranceChannel", GetChannels(w1));
		    	
		    	rtnmap.put("westExit", w2.laneCount);
		    	rtnmap.put("westExitChannel", GetChannels(w2));
		    	
		    }else if (shape.equals("4")){
		    	rtnmap.put("northEntrance", n1.laneCount);
		    	rtnmap.put("northEntranceChannel", GetChannels(n1));
		    	
		    	rtnmap.put("northExit",     n2.laneCount);
		    	rtnmap.put("northExitChannel", GetChannels(n2));
		    	
		    	rtnmap.put("eastEntrance",  e1.laneCount);
		    	rtnmap.put("eastEntranceChannel", GetChannels(e1));
		    	
		    	rtnmap.put("eastExit",      e2.laneCount);
		    	rtnmap.put("eastExitChannel", GetChannels(e2));
		    	
		    	rtnmap.put("westEntrance",  w1.laneCount);
		    	rtnmap.put("westEntranceChannel", GetChannels(w1));
		    	
		    	rtnmap.put("westExit", w2.laneCount);
		    	rtnmap.put("westExitChannel", GetChannels(w2));
		    
		    }else if (shape.equals("5")){
		    	rtnmap.put("northEntrance", n1.laneCount);
		    	rtnmap.put("northEntranceChannel", GetChannels(n1));
		    	
		    	rtnmap.put("northExit",     n2.laneCount);
		    	rtnmap.put("northExitChannel", GetChannels(n2));
		    	
		    	rtnmap.put("eastEntrance",  e1.laneCount);
		    	rtnmap.put("eastEntranceChannel", GetChannels(e1));
		    	
		    	rtnmap.put("eastExit",      e2.laneCount);
		    	rtnmap.put("eastExitChannel", GetChannels(e2));
		    	
		    	rtnmap.put("southEntrance", s1.laneCount);
		    	rtnmap.put("southEntranceChannel", GetChannels(s1));
		    	
		    	rtnmap.put("southExit",     s2.laneCount);
		    	rtnmap.put("southExitChannel", GetChannels(s2));
		    	
		    }else if(shape.equals("6")){
		    	
		    	rtnmap.put("northEntrance", n1.laneCount);
		    	rtnmap.put("northEntranceChannel", GetChannels(n1));
		    	
		    	rtnmap.put("northExit",     n2.laneCount);
		    	rtnmap.put("northExitChannel", GetChannels(n2));
		    	
		    	rtnmap.put("southEntrance", s1.laneCount);
		    	rtnmap.put("southEntranceChannel", GetChannels(s1));
		    	
		    	rtnmap.put("southExit",     s2.laneCount);
		    	rtnmap.put("southExitChannel", GetChannels(s2));
			   
		    }else if(shape.equals("7")){
		    	
		    	rtnmap.put("eastEntrance",  e1.laneCount);
		    	rtnmap.put("eastEntranceChannel", GetChannels(e1));
		    	
		    	rtnmap.put("eastExit",      e2.laneCount);
		    	rtnmap.put("eastExitChannel", GetChannels(e2));
		    	
		    	rtnmap.put("westEntrance",  w1.laneCount);
		    	rtnmap.put("westEntranceChannel", GetChannels(w1));
		    	
		    	rtnmap.put("westExit", w2.laneCount);
		    	rtnmap.put("westExitChannel", GetChannels(w2));
		    }
		    rtnmap.put("shape", shape);
			rtnmap.put("success", "ok");
		}else{
			rtnmap.put("success", "");
		}				
		resultObj=new JSONObject(rtnmap); 
		System.out.println(resultObj);
		setResultObj(resultObj); 
		
		return "connect";
	}
   public String ReadCrossChannel()
     throws Exception
   {
     int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
 
     Connect(Integer.valueOf(id));
     Map rtnmap = new HashMap();
     BasCrossService basCrossService = new BasCrossService();
     ownCrossingChannelizationInfoEntry rtn = this.signal.getCrossingChannelizationInfo();
     if (rtn.getSucceed()) {
       ownCrossingChannelizationInfoEntry.ownCrossingType crosstype = rtn.crossingType;
       ownCrossingChannelizationInfoEntry.ownDirectionLanesInfo n1 = rtn.northEntrance;
       ownCrossingChannelizationInfoEntry.ownDirectionLanesInfo n2 = rtn.northExit;
       ownCrossingChannelizationInfoEntry.ownDirectionLanesInfo e1 = rtn.eastEntrance;
       ownCrossingChannelizationInfoEntry.ownDirectionLanesInfo e2 = rtn.eastExit;
       ownCrossingChannelizationInfoEntry.ownDirectionLanesInfo s1 = rtn.southEntrance;
       ownCrossingChannelizationInfoEntry.ownDirectionLanesInfo s2 = rtn.southExit;
       ownCrossingChannelizationInfoEntry.ownDirectionLanesInfo w1 = rtn.westEntrance;
       ownCrossingChannelizationInfoEntry.ownDirectionLanesInfo w2 = rtn.westExit;
 
       Signal sw = new SignalService().FindById(Integer.valueOf(id));
       BasCross cross = sw.getBasCross();
 
       String shape = "";
 
       shape = String.valueOf(crosstype.getIndex());
 
       Set cset = new HashSet(0);
       if (shape.equals("1")) {
         cset.add(Getchannel(n1, "1", Integer.valueOf(1), cross));
         cset.add(Getchannel(n2, "1", Integer.valueOf(0), cross));
         cset.add(Getchannel(e1, "4", Integer.valueOf(1), cross));
         cset.add(Getchannel(e2, "4", Integer.valueOf(0), cross));
         cset.add(Getchannel(s1, "7", Integer.valueOf(1), cross));
         cset.add(Getchannel(s2, "7", Integer.valueOf(0), cross));
         cset.add(Getchannel(w1, "A", Integer.valueOf(1), cross));
         cset.add(Getchannel(w2, "A", Integer.valueOf(0), cross));
 
         cross.setShape("1");
       } else if (shape.equals("2"))
       {
         cset.add(Getchannel(e1, "4", Integer.valueOf(1), cross));
         cset.add(Getchannel(e2, "4", Integer.valueOf(0), cross));
         cset.add(Getchannel(s1, "7", Integer.valueOf(1), cross));
         cset.add(Getchannel(s2, "7", Integer.valueOf(0), cross));
         cset.add(Getchannel(w1, "A", Integer.valueOf(1), cross));
         cset.add(Getchannel(w2, "A", Integer.valueOf(0), cross));
         cross.setShape("3");
       } else if (shape.equals("3")) {
         cset.add(Getchannel(n1, "1", Integer.valueOf(1), cross));
         cset.add(Getchannel(n2, "1", Integer.valueOf(0), cross));
 
         cset.add(Getchannel(s1, "7", Integer.valueOf(1), cross));
         cset.add(Getchannel(s2, "7", Integer.valueOf(0), cross));
         cset.add(Getchannel(w1, "A", Integer.valueOf(1), cross));
         cset.add(Getchannel(w2, "A", Integer.valueOf(0), cross));
 
         cross.setShape("4");
       } else if (shape.equals("4")) {
         cset.add(Getchannel(n1, "1", Integer.valueOf(1), cross));
         cset.add(Getchannel(n2, "1", Integer.valueOf(0), cross));
         cset.add(Getchannel(e1, "4", Integer.valueOf(1), cross));
         cset.add(Getchannel(e2, "4", Integer.valueOf(0), cross));
 
         cset.add(Getchannel(w1, "A", Integer.valueOf(1), cross));
         cset.add(Getchannel(w2, "A", Integer.valueOf(0), cross));
 
         cross.setShape("2");
       } else if (shape.equals("5")) {
         cset.add(Getchannel(n1, "1", Integer.valueOf(1), cross));
         cset.add(Getchannel(n2, "1", Integer.valueOf(0), cross));
         cset.add(Getchannel(e1, "4", Integer.valueOf(1), cross));
         cset.add(Getchannel(e2, "4", Integer.valueOf(0), cross));
         cset.add(Getchannel(s1, "7", Integer.valueOf(1), cross));
         cset.add(Getchannel(s2, "7", Integer.valueOf(0), cross));
 
         cross.setShape("5");
       }
       else if (shape.equals("7"))
       {
         cset.add(Getchannel(n1, "1", Integer.valueOf(1), cross));
         cset.add(Getchannel(n2, "1", Integer.valueOf(0), cross));
 
         cset.add(Getchannel(s1, "7", Integer.valueOf(1), cross));
         cset.add(Getchannel(s2, "7", Integer.valueOf(0), cross));
 
         cross.setShape("6");
       }
       else if (shape.equals("6"))
       {
         cset.add(Getchannel(e1, "4", Integer.valueOf(1), cross));
         cset.add(Getchannel(e2, "4", Integer.valueOf(0), cross));
 
         cset.add(Getchannel(w1, "A", Integer.valueOf(1), cross));
         cset.add(Getchannel(w2, "A", Integer.valueOf(0), cross));
         cross.setShape("7");
       }
       else if (shape.equals("8")) {
         cset.add(Getchannel(n1, "1", Integer.valueOf(1), cross));
         cset.add(Getchannel(n2, "1", Integer.valueOf(0), cross));
         cset.add(Getchannel(e1, "4", Integer.valueOf(1), cross));
         cset.add(Getchannel(e2, "4", Integer.valueOf(0), cross));
         cset.add(Getchannel(s1, "7", Integer.valueOf(1), cross));
         cset.add(Getchannel(s2, "7", Integer.valueOf(0), cross));
         cset.add(Getchannel(w1, "A", Integer.valueOf(1), cross));
         cset.add(Getchannel(w2, "A", Integer.valueOf(0), cross));
 
         cross.setShape("1");
       }
 
       cross.setBasChannelizations(cset);
       basCrossService.deleteChannel(cross.getCrossid());
       basCrossService.Update(cross);
 
       rtnmap.put("success", "ok");
     } else {
       rtnmap.put("success", "");
     }
 
     this.resultObj = new JSONObject(rtnmap);
     setResultObj(this.resultObj);
 
     return "connect";
   }
   
//	private List<Signallights> GetLights(){
//		List<Signallights> modellist = new ArrayList<Signallights>();
//		
//		String direction;//
//		//分别对应标识1,2,3,4,5,6,7,8,9，A，B, C
//        //1：直行；2：左转；3：右转；4：行人；5：非机动车；6：掉头；7：扩展ꀩS：扩展通道
//        String light1="1";
//        String light2="2";
//        String light3="3";
//        String light4="4";
//        String light5="5";
//        String light6="6";
//
//        
//		ownOutputConfigurationEntry ret = signal.getOutputConfiguration();
//		if (ret.getSucceed()){
//			for (int i=0; i< 32;i++)
//			{
//				Signallights signallights = new Signallights();
//				signallights.setDirection("");
//				signallights.setLights("");
//				signallights.setAvailable("0");
//				
//				modellist.add(signallights);
//			}
//			
//			LightsChannelService lightsChannelService = new LightsChannelService();
//			
//			//约定32路输出固定为北东南西4块板子的吿位＿ 8位的顺序固定丿：直行；2：左转；3：右转；4：行人；5：非机动车；6：掉头；7：扩展ꀩ
//			direction = "1";
//			
//
//			lightsChannelService.resetlight(modellist.get(0),direction, String.valueOf(ret.NorthPassage1.getIndex()),1);				
//
//			lightsChannelService.resetlight(modellist.get(1),direction, String.valueOf(ret.NorthPassage2.getIndex()),2);
//
//			lightsChannelService.resetlight(modellist.get(2),direction, String.valueOf(ret.NorthPassage3.getIndex()),3);
//
//			lightsChannelService.resetlight(modellist.get(3),direction, String.valueOf(ret.NorthPassage4.getIndex()),4);
//
//			lightsChannelService.resetlight(modellist.get(4),direction, String.valueOf(ret.NorthPassage5.getIndex()),5);
//
//			lightsChannelService.resetlight(modellist.get(5),direction, String.valueOf(ret.NorthPassage6.getIndex()),6);
//			
//			lightsChannelService.resetlight(modellist.get(6),direction, String.valueOf(ret.NorthPassage7.getIndex()),7);
//
//			lightsChannelService.resetlight(modellist.get(7),direction, String.valueOf(ret.NorthPassage8.getIndex()),8);
//	
//
//			direction = "4";
//			
//			lightsChannelService.resetlight(modellist.get(8),direction, String.valueOf(ret.EastPassage1.getIndex()),9);				
//
//			lightsChannelService.resetlight(modellist.get(9),direction, String.valueOf(ret.EastPassage2.getIndex()),10);
//
//			lightsChannelService.resetlight(modellist.get(10),direction, String.valueOf(ret.EastPassage3.getIndex()),11);
//
//			lightsChannelService.resetlight(modellist.get(11),direction, String.valueOf(ret.EastPassage4.getIndex()),12);
//
//			lightsChannelService.resetlight(modellist.get(12),direction, String.valueOf(ret.EastPassage5.getIndex()),13);
//
//			lightsChannelService.resetlight(modellist.get(13),direction, String.valueOf(ret.EastPassage6.getIndex()),14);
//			
//			lightsChannelService.resetlight(modellist.get(14),direction, String.valueOf(ret.EastPassage7.getIndex()),15);
//
//			lightsChannelService.resetlight(modellist.get(15),direction, String.valueOf(ret.EastPassage8.getIndex()),16);
//			
//			direction = "7";
//			
//			lightsChannelService.resetlight(modellist.get(16),direction, String.valueOf(ret.SouthPassage1.getIndex()),17);
//
//			lightsChannelService.resetlight(modellist.get(17),direction, String.valueOf(ret.SouthPassage2.getIndex()),18);
//
//			lightsChannelService.resetlight(modellist.get(18),direction, String.valueOf(ret.SouthPassage3.getIndex()),19);
//
//			lightsChannelService.resetlight(modellist.get(19),direction, String.valueOf(ret.SouthPassage4.getIndex()),20);
//
//			lightsChannelService.resetlight(modellist.get(20),direction, String.valueOf(ret.SouthPassage5.getIndex()),21);
//
//			lightsChannelService.resetlight(modellist.get(21),direction, String.valueOf(ret.SouthPassage6.getIndex()),22);
//			
//			lightsChannelService.resetlight(modellist.get(22),direction, String.valueOf(ret.SouthPassage7.getIndex()),23);
//
//			lightsChannelService.resetlight(modellist.get(23),direction, String.valueOf(ret.SouthPassage8.getIndex()),24);
//			
//			direction = "A";
//			
//			lightsChannelService.resetlight(modellist.get(24),direction, String.valueOf(ret.WestPassage1.getIndex()),25);				
//
//			lightsChannelService.resetlight(modellist.get(25),direction, String.valueOf(ret.WestPassage2.getIndex()),26);
//
//			lightsChannelService.resetlight(modellist.get(26),direction, String.valueOf(ret.WestPassage3.getIndex()),27);
//
//			lightsChannelService.resetlight(modellist.get(27),direction, String.valueOf(ret.WestPassage4.getIndex()),28);
//
//			lightsChannelService.resetlight(modellist.get(28),direction, String.valueOf(ret.WestPassage5.getIndex()),29);
//
//			lightsChannelService.resetlight(modellist.get(29),direction, String.valueOf(ret.WestPassage6.getIndex()),30);
//			
//			lightsChannelService.resetlight(modellist.get(30),direction, String.valueOf(ret.WestPassage7.getIndex()),31);
//			
//			lightsChannelService.resetlight(modellist.get(31),direction, String.valueOf(ret.WestPassage8.getIndex()),32);
//		
//		}
//		return modellist;
//	}
	/*f
	 * 2.4.1.	查询通道配置
	 */
	@SuppressWarnings("unchecked")	
        public String ReadOutputConfiguration() throws Exception {		
                try{
                        int id = Integer.parseInt(ServletActionContext.getRequest().getParameter("SIGID")); 
                        Connect(id);
                        List<Signallights> list = new SignallightsService().FindBySingalId(id);
 
                        list = GetLights(list);
                        ArrayList<Map<String, String>> al = new ArrayList();
                        Map rtnmap = new HashMap();
                        String nlight="";
                        String elight="";
                        String slight="";
                        String wlight="";
                        String nl="0";
                        String el="0";
                        String sl="0";
                        String wl="0";
                        String ns="0";
                        String es="0";
                        String ss="0";
                        String ws="0";
                        for (int i = 0; i < list.size(); i++) {
                                Map m = new HashMap();
                                m.put("itemid", list.get(i).getItemid());
                                m.put("code", list.get(i).getCode()== null ? "": list.get(i).getCode());
                                m.put("seq", list.get(i).getSeq()== null ? "": list.get(i).getSeq());
                                m.put("lights", list.get(i).getLights()== null ? "": list.get(i).getLights());
                                m.put("direction", list.get(i).getDirection()== null ? "": list.get(i).getDirection());
                                m.put("haswrite", list.get(i).getHaswrite()== null ? "": list.get(i).getHaswrite());
                                m.put("available", list.get(i).getAvailable()== null ? "": list.get(i).getAvailable());
                                al.add(m);
                                String direction = list.get(i).getDirection()== null ? "": list.get(i).getDirection();
                                String lights = list.get(i).getLights()== null ? "": list.get(i).getLights();
                                String available = list.get(i).getAvailable()== null ? "": list.get(i).getAvailable();
                                //冲突规则使用
                                if (available.equals("1")){
                                        if (direction.equals("1")||direction.equals("2")){
                                                nlight = nlight + lights;
                                                ns= lights.endsWith("1")?"1":ns;
                                                nl= lights.endsWith("2")?"1":nl;
                                        }
                                        if (direction.equals("4")||direction.equals("5")){
                                                elight = elight + lights;
                                                es= lights.endsWith("1")?"1":es;
                                                el= lights.endsWith("2")?"1":el;
                                        }
                                        if (direction.equals("7")||direction.equals("8")){
                                                slight = nlight + lights;
                                                ss= lights.endsWith("1")?"1":ss;
                                                sl= lights.endsWith("2")?"1":sl;
                                        }
                                        if (direction.equals("A")||direction.equals("B")){
                                                wlight = wlight + lights;
                                                ws= lights.endsWith("1")?"1":ws;
                                                wl= lights.endsWith("2")?"1":wl;
                                        }
                                }
                        }
                        rtnmap.put("total", al.size());
                        rtnmap.put("rows", al);
                        rtnmap.put("nlight", nlight);
                        rtnmap.put("elight", elight);
                        rtnmap.put("slight", slight);
                        rtnmap.put("wlight", wlight);
                        rtnmap.put("nl", nl);
                        rtnmap.put("el", el);
                        rtnmap.put("sl", sl);
                        rtnmap.put("wl", wl);
                        rtnmap.put("ns", ns);
                        rtnmap.put("es", es);
                        rtnmap.put("ss", ss);
                        rtnmap.put("ws", ws);
                        resultObj=new JSONObject(rtnmap);                        
                } catch(Exception e) {
                        System.out.println(e.toString());
                }
                setResultObj(resultObj); 
                System.out.println(resultObj);
                return "connect";
        }
   private BasChannelization Getchannel(ownCrossingChannelizationInfoEntry.ownDirectionLanesInfo n1, String direction, Integer isin, BasCross cross) throws Exception {
     BasChannelization channelization = new BasChannelization();
 
     Iterator iterator = cross.getBasChannelizations().iterator();
     while (iterator.hasNext())
     {
       BasChannelization temp = (BasChannelization)iterator.next();
       if ((temp.getDirection().equals(direction)) && (temp.getIsin() == isin)) {
         channelization.setBasRoute(temp.getBasRoute());
         break;
       }
     }
     channelization.setBasCross(cross);
 
     channelization.setDirection(direction);
     channelization.setIsin(isin);
 
     channelization.setLanenum(Integer.valueOf(n1.laneCount));
     String channel = "";
     for (int i = 0; i < n1.laneCount; i++) {
       String channelone = "0";
       channelone = ((ownLaneDirection)n1.laneInfo.get(i)).getStraight() ? "1" : channelone;
       channelone = ((ownLaneDirection)n1.laneInfo.get(i)).getTurnLeft() ? "2" : channelone;
       channelone = ((ownLaneDirection)n1.laneInfo.get(i)).getTurnRight() ? "3" : channelone;
       channelone = ((ownLaneDirection)n1.laneInfo.get(i)).getSidewalk() ? "4" : channelone;
       channelone = ((ownLaneDirection)n1.laneInfo.get(i)).getNonMotorized() ? "5" : channelone;
       channelone = ((ownLaneDirection)n1.laneInfo.get(i)).getTurnRound() ? "6" : channelone;
       channelone = ((ownLaneDirection)n1.laneInfo.get(i)).getExtend1() ? "7" : channelone;
       channelone = ((ownLaneDirection)n1.laneInfo.get(i)).getExtend2() ? "8" : channelone;
 
       channel = channel + channelone;
     }
 
     channelization.setInchannel(channel);
     channelization.setLenthtocenter(Double.valueOf(30.0D));
     channelization.setIsused("1");
 
     return channelization;
   }
 
   public String WriteCrossChannel()
     throws Exception
   {
     int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
 
     Connect(Integer.valueOf(id));
     Map rtnmap = new HashMap();
     BasCrossService basCrossService = new BasCrossService();
     ownCrossingChannelizationInfoEntry channelizationInfo = new ownCrossingChannelizationInfoEntry();
 
     Signal sw = new SignalService().FindById(Integer.valueOf(id));
     BasCross cross = sw.getBasCross();
 
     if (cross.getShape().equals("1")) channelizationInfo.crossingType = ownCrossingChannelizationInfoEntry.ownCrossingType.FourDirection;
     else if (cross.getShape().equals("3")) channelizationInfo.crossingType = ownCrossingChannelizationInfoEntry.ownCrossingType.NorthThreeDirection;
     else if (cross.getShape().equals("4")) channelizationInfo.crossingType = ownCrossingChannelizationInfoEntry.ownCrossingType.EastThreeDirection;
     else if (cross.getShape().equals("2")) channelizationInfo.crossingType = ownCrossingChannelizationInfoEntry.ownCrossingType.SouthThreeDirection;
     else if (cross.getShape().equals("5")) channelizationInfo.crossingType = ownCrossingChannelizationInfoEntry.ownCrossingType.WestThreeDirection;
     else if (cross.getShape().equals("6")) channelizationInfo.crossingType = ownCrossingChannelizationInfoEntry.ownCrossingType.EastWestSidewalk;
     else if (cross.getShape().equals("7")) channelizationInfo.crossingType = ownCrossingChannelizationInfoEntry.ownCrossingType.NorthSouthSidewalk;
 
     for (Iterator iter = cross.getBasChannelizations().iterator(); iter.hasNext(); ) {
       BasChannelization model = (BasChannelization)iter.next();
       if ((model.getDirection().equals("1")) && (model.getIsin().intValue() == 1)) {
         GetchannelLaneInfo(model.getInchannel(), channelizationInfo.northEntrance);
         channelizationInfo.northEntrance.laneCount = model.getLanenum().intValue();
       }
       else if ((model.getDirection().equals("1")) && (model.getIsin().intValue() == 0)) {
         GetchannelLaneInfo(model.getInchannel(), channelizationInfo.northExit);
         channelizationInfo.northExit.laneCount = model.getLanenum().intValue();
       }
       else if ((model.getDirection().equals("4")) && (model.getIsin().intValue() == 1)) {
         GetchannelLaneInfo(model.getInchannel(), channelizationInfo.eastEntrance);
         channelizationInfo.eastEntrance.laneCount = model.getLanenum().intValue();
       }
       else if ((model.getDirection().equals("4")) && (model.getIsin().intValue() == 0)) {
         GetchannelLaneInfo(model.getInchannel(), channelizationInfo.eastExit);
         channelizationInfo.eastExit.laneCount = model.getLanenum().intValue();
       }
       else if ((model.getDirection().equals("7")) && (model.getIsin().intValue() == 1)) {
         GetchannelLaneInfo(model.getInchannel(), channelizationInfo.southEntrance);
         channelizationInfo.southEntrance.laneCount = model.getLanenum().intValue();
       }
       else if ((model.getDirection().equals("7")) && (model.getIsin().intValue() == 0)) {
         GetchannelLaneInfo(model.getInchannel(), channelizationInfo.southExit);
         channelizationInfo.southExit.laneCount = model.getLanenum().intValue();
       }
       else if ((model.getDirection().equals("A")) && (model.getIsin().intValue() == 1)) {
         GetchannelLaneInfo(model.getInchannel(), channelizationInfo.westEntrance);
         channelizationInfo.westEntrance.laneCount = model.getLanenum().intValue();
       }
       else if ((model.getDirection().equals("A")) && (model.getIsin().intValue() == 0)) {
         GetchannelLaneInfo(model.getInchannel(), channelizationInfo.westExit);
         channelizationInfo.westExit.laneCount = model.getLanenum().intValue();
       }
 
     }
 
     ownCrossingChannelizationInfoSetAnswer rtn = this.signal.setCrossingChannelizationInfo(channelizationInfo);
     if (rtn.getSucceed()) {
       rtnmap.put("success", "ok");
       WriteCommunicationLog(this.signal.getIP() + "渠化设置");
     } else {
       rtnmap.put("success", "");
     }
 
     this.resultObj = new JSONObject(rtnmap);
     setResultObj(this.resultObj);
 
     return "connect";
   }
 
   public String NewSignalWriteCrossChannel(int id)
     throws Exception
   {
     BasCrossService basCrossService = new BasCrossService();
     ownCrossingChannelizationInfoEntry channelizationInfo = new ownCrossingChannelizationInfoEntry();
 
     Signal sw = new SignalService().FindById(Integer.valueOf(id));
     BasCross cross = sw.getBasCross();
 
     if (cross.getShape().equals("1")) channelizationInfo.crossingType = ownCrossingChannelizationInfoEntry.ownCrossingType.FourDirection;
     else if (cross.getShape().equals("3")) channelizationInfo.crossingType = ownCrossingChannelizationInfoEntry.ownCrossingType.NorthThreeDirection;
     else if (cross.getShape().equals("4")) channelizationInfo.crossingType = ownCrossingChannelizationInfoEntry.ownCrossingType.EastThreeDirection;
     else if (cross.getShape().equals("2")) channelizationInfo.crossingType = ownCrossingChannelizationInfoEntry.ownCrossingType.SouthThreeDirection;
     else if (cross.getShape().equals("5")) channelizationInfo.crossingType = ownCrossingChannelizationInfoEntry.ownCrossingType.WestThreeDirection;
     else if (cross.getShape().equals("6")) channelizationInfo.crossingType = ownCrossingChannelizationInfoEntry.ownCrossingType.EastWestSidewalk;
     else if (cross.getShape().equals("7")) channelizationInfo.crossingType = ownCrossingChannelizationInfoEntry.ownCrossingType.NorthSouthSidewalk;
 
     for (Iterator iter = cross.getBasChannelizations().iterator(); iter.hasNext(); ) {
       BasChannelization model = (BasChannelization)iter.next();
       if ((model.getDirection().equals("1")) && (model.getIsin().intValue() == 1)) {
         GetchannelLaneInfo(model.getInchannel(), channelizationInfo.northEntrance);
         channelizationInfo.northEntrance.laneCount = model.getLanenum().intValue();
       }
       else if ((model.getDirection().equals("1")) && (model.getIsin().intValue() == 0)) {
         GetchannelLaneInfo(model.getInchannel(), channelizationInfo.northExit);
         channelizationInfo.northExit.laneCount = model.getLanenum().intValue();
       }
       else if ((model.getDirection().equals("4")) && (model.getIsin().intValue() == 1)) {
         GetchannelLaneInfo(model.getInchannel(), channelizationInfo.eastEntrance);
         channelizationInfo.eastEntrance.laneCount = model.getLanenum().intValue();
       }
       else if ((model.getDirection().equals("4")) && (model.getIsin().intValue() == 0)) {
         GetchannelLaneInfo(model.getInchannel(), channelizationInfo.eastExit);
         channelizationInfo.eastExit.laneCount = model.getLanenum().intValue();
       }
       else if ((model.getDirection().equals("7")) && (model.getIsin().intValue() == 1)) {
         GetchannelLaneInfo(model.getInchannel(), channelizationInfo.southEntrance);
         channelizationInfo.southEntrance.laneCount = model.getLanenum().intValue();
       }
       else if ((model.getDirection().equals("7")) && (model.getIsin().intValue() == 0)) {
         GetchannelLaneInfo(model.getInchannel(), channelizationInfo.southExit);
         channelizationInfo.southExit.laneCount = model.getLanenum().intValue();
       }
       else if ((model.getDirection().equals("A")) && (model.getIsin().intValue() == 1)) {
         GetchannelLaneInfo(model.getInchannel(), channelizationInfo.westEntrance);
         channelizationInfo.westEntrance.laneCount = model.getLanenum().intValue();
       }
       else if ((model.getDirection().equals("A")) && (model.getIsin().intValue() == 0)) {
         GetchannelLaneInfo(model.getInchannel(), channelizationInfo.westExit);
         channelizationInfo.westExit.laneCount = model.getLanenum().intValue();
       }
 
     }
 
     ownCrossingChannelizationInfoSetAnswer rtn = this.signal.setCrossingChannelizationInfo(channelizationInfo);
     if (rtn.getSucceed()) {
       WriteCommunicationLog(this.signal.getIP() + "渠化设置");
       return "";
     }
     return " 下发渠化信息失败！" + rtn.getErrorMessage();
   }
 
   public String ReadSignalReadCrossChannel(int id)
     throws Exception
   {
     String ErrorMsg = "";
     BasCrossService basCrossService = new BasCrossService();
     try {//System.out.println("******0");
     //if(this.signal==null)//System.out.println("******00");
       ownCrossingChannelizationInfoEntry rtn = this.signal.getCrossingChannelizationInfo(); //System.out.println("******1");
       if (rtn.getSucceed()) {
         ownCrossingChannelizationInfoEntry.ownCrossingType crosstype = rtn.crossingType;//System.out.println("******2");
         ownCrossingChannelizationInfoEntry.ownDirectionLanesInfo n1 = rtn.northEntrance;//System.out.println("******3");
         ownCrossingChannelizationInfoEntry.ownDirectionLanesInfo n2 = rtn.northExit;//System.out.println("******4");
         ownCrossingChannelizationInfoEntry.ownDirectionLanesInfo e1 = rtn.eastEntrance;//System.out.println("******5");
         ownCrossingChannelizationInfoEntry.ownDirectionLanesInfo e2 = rtn.eastExit;//System.out.println("******6");
         ownCrossingChannelizationInfoEntry.ownDirectionLanesInfo s1 = rtn.southEntrance;//System.out.println("******7");
         ownCrossingChannelizationInfoEntry.ownDirectionLanesInfo s2 = rtn.southExit;//System.out.println("******8");
         ownCrossingChannelizationInfoEntry.ownDirectionLanesInfo w1 = rtn.westEntrance;//System.out.println("******9");
         ownCrossingChannelizationInfoEntry.ownDirectionLanesInfo w2 = rtn.westExit;//System.out.println("******10");
 //System.out.println("******111");
         Signal sw = new SignalService().FindById(Integer.valueOf(id));
         BasCross cross = sw.getBasCross();
 
         String shape = "";
  //System.out.println("******222");
         shape = String.valueOf(crosstype.getIndex());
 
         Set cset = new HashSet(0);
         if (shape.equals("1")) {
           cset.add(Getchannel(n1, "1", Integer.valueOf(1), cross));
           cset.add(Getchannel(n2, "1", Integer.valueOf(0), cross));
           cset.add(Getchannel(e1, "4", Integer.valueOf(1), cross));
           cset.add(Getchannel(e1, "4", Integer.valueOf(0), cross));
           cset.add(Getchannel(s1, "7", Integer.valueOf(1), cross));
           cset.add(Getchannel(s2, "7", Integer.valueOf(0), cross));
           cset.add(Getchannel(w1, "A", Integer.valueOf(1), cross));
           cset.add(Getchannel(w2, "A", Integer.valueOf(0), cross));
           cross.setShape("1");
         } else if (shape.equals("2"))
         {
           cset.add(Getchannel(e1, "4", Integer.valueOf(1), cross));
           cset.add(Getchannel(e2, "4", Integer.valueOf(0), cross));
           cset.add(Getchannel(s1, "7", Integer.valueOf(1), cross));
           cset.add(Getchannel(s2, "7", Integer.valueOf(0), cross));
           cset.add(Getchannel(w1, "A", Integer.valueOf(1), cross));
           cset.add(Getchannel(w2, "A", Integer.valueOf(0), cross));
           cross.setShape("2");
         } else if (shape.equals("3")) {
           cset.add(Getchannel(n1, "1", Integer.valueOf(1), cross));
           cset.add(Getchannel(n2, "1", Integer.valueOf(0), cross));
 
           cset.add(Getchannel(s1, "7", Integer.valueOf(1), cross));
           cset.add(Getchannel(s2, "7", Integer.valueOf(0), cross));
           cset.add(Getchannel(w1, "A", Integer.valueOf(1), cross));
           cset.add(Getchannel(w2, "A", Integer.valueOf(0), cross));
           cross.setShape("3");
         } else if (shape.equals("4")) {
           cset.add(Getchannel(n1, "1", Integer.valueOf(1), cross));
           cset.add(Getchannel(n2, "1", Integer.valueOf(0), cross));
           cset.add(Getchannel(e1, "4", Integer.valueOf(1), cross));
           cset.add(Getchannel(e2, "4", Integer.valueOf(0), cross));
 
           cset.add(Getchannel(w1, "A", Integer.valueOf(1), cross));
           cset.add(Getchannel(w2, "A", Integer.valueOf(0), cross));
           cross.setShape("4");
         } else if (shape.equals("5")) {
           cset.add(Getchannel(n1, "1", Integer.valueOf(1), cross));
           cset.add(Getchannel(n2, "1", Integer.valueOf(0), cross));
           cset.add(Getchannel(e1, "4", Integer.valueOf(1), cross));
           cset.add(Getchannel(e2, "4", Integer.valueOf(0), cross));
           cset.add(Getchannel(s1, "7", Integer.valueOf(1), cross));
           cset.add(Getchannel(s2, "7", Integer.valueOf(0), cross));
           cross.setShape("5");
         }
         else if (shape.equals("6"))
         {
           cset.add(Getchannel(e1, "4", Integer.valueOf(1), cross));
           cset.add(Getchannel(e2, "4", Integer.valueOf(0), cross));
 
           cset.add(Getchannel(w1, "A", Integer.valueOf(1), cross));
           cset.add(Getchannel(w2, "A", Integer.valueOf(0), cross));
 
           cross.setShape("6");
         }
         else if (shape.equals("7")) {
           cset.add(Getchannel(n1, "1", Integer.valueOf(1), cross));
           cset.add(Getchannel(n2, "1", Integer.valueOf(0), cross));
           cset.add(Getchannel(s1, "7", Integer.valueOf(1), cross));
           cset.add(Getchannel(s2, "7", Integer.valueOf(0), cross));
 
           cross.setShape("7");
         }
         else if (shape.equals("8")) {
           cset.add(Getchannel(n1, "1", Integer.valueOf(1), cross));
           cset.add(Getchannel(n2, "1", Integer.valueOf(0), cross));
           cset.add(Getchannel(e1, "4", Integer.valueOf(1), cross));
           cset.add(Getchannel(e2, "4", Integer.valueOf(0), cross));
           cset.add(Getchannel(s1, "7", Integer.valueOf(1), cross));
           cset.add(Getchannel(s2, "7", Integer.valueOf(0), cross));
           cset.add(Getchannel(w1, "A", Integer.valueOf(1), cross));
           cset.add(Getchannel(w2, "A", Integer.valueOf(0), cross));
           cross.setShape("1");
         }
          //System.out.println("******333");
         cross.setBasChannelizations(cset);
  //System.out.println("******444");
         basCrossService.deleteChannelizationByCrossid(cross.getCrossid().intValue());
  //System.out.println("******555");
         basCrossService.Update(cross);
       } else {
         ErrorMsg = "读取渠化信息失败！" + rtn.getErrorMessage();
       }
     } catch (Exception e) {
         System.out.println(e.toString());
       ErrorMsg = "发生异常。";
     }
 
     return ErrorMsg;
   }
 
   public String WriteSignalChannel()
     throws Exception
   {
     String corssid = ServletActionContext.getRequest().getParameter("corssid");
     String shap = ServletActionContext.getRequest().getParameter("shap");
 
     BasCrossService basCrossService = new BasCrossService();
     String sigid = basCrossService.getSignalIpByCrossid(Integer.parseInt(corssid));
     if ((sigid != null) && (!sigid.equals(""))) {
       Connect(Integer.valueOf(Integer.parseInt(sigid)));
     }
 
     Map rtnmap = new HashMap();
     ownCrossingChannelizationInfoEntry channelizationInfo = new ownCrossingChannelizationInfoEntry();
     this.resultObj = JSONObject.parseObject(getJsonObjects());
     System.out.println(this.resultObj.toString());
 
     Map map = new HashMap();
     for (Iterator iter = this.resultObj.keySet().iterator(); iter.hasNext(); ) {
       String key = (String)iter.next();
       map.put(key, this.resultObj.get(key));
     }
 
     JSONArray array = JSONArray.parseArray(map.get("channelization").toString());
 
     channelizationInfo.crossingType = ownCrossingChannelizationInfoEntry.ownCrossingType.IndexOf(Integer.valueOf(shap).intValue());
 
     for (Iterator iter = array.iterator(); iter.hasNext(); ) {
       JSONObject jsonObject = (JSONObject)iter.next();
 
       String direction = jsonObject.getString("direction");
       Integer isin = Integer.valueOf(jsonObject.getInteger("isin"));
       String inchannel = jsonObject.getString("inchannel");
       Integer lanenum = Integer.valueOf(jsonObject.getInteger("lanenum"));
 
       if ((direction.equals("1")) && (isin.intValue() == 1)) {
         GetchannelLaneInfo(inchannel, channelizationInfo.northEntrance);
         channelizationInfo.northEntrance.laneCount = lanenum.intValue();
       }
       else if ((direction.equals("1")) && (isin.intValue() == 0)) {
         GetchannelLaneInfo(inchannel, channelizationInfo.northExit);
         channelizationInfo.northExit.laneCount = lanenum.intValue();
       }
       else if ((direction.equals("4")) && (isin.intValue() == 1)) {
         GetchannelLaneInfo(inchannel, channelizationInfo.eastEntrance);
         channelizationInfo.eastEntrance.laneCount = lanenum.intValue();
       }
       else if ((direction.equals("4")) && (isin.intValue() == 0)) {
         GetchannelLaneInfo(inchannel, channelizationInfo.eastExit);
         channelizationInfo.eastExit.laneCount = lanenum.intValue();
       }
       else if ((direction.equals("7")) && (isin.intValue() == 1)) {
         GetchannelLaneInfo(inchannel, channelizationInfo.southEntrance);
         channelizationInfo.southEntrance.laneCount = lanenum.intValue();
       }
       else if ((direction.equals("7")) && (isin.intValue() == 0)) {
         GetchannelLaneInfo(inchannel, channelizationInfo.southExit);
         channelizationInfo.southExit.laneCount = lanenum.intValue();
       }
       else if ((direction.equals("A")) && (isin.intValue() == 1)) {
         GetchannelLaneInfo(inchannel, channelizationInfo.westEntrance);
         channelizationInfo.westEntrance.laneCount = lanenum.intValue();
       }
       else if ((direction.equals("A")) && (isin.intValue() == 0)) {
         GetchannelLaneInfo(inchannel, channelizationInfo.westExit);
         channelizationInfo.westExit.laneCount = lanenum.intValue();
       }
     }
 
     ownCrossingChannelizationInfoSetAnswer rtn = this.signal.setCrossingChannelizationInfo(channelizationInfo);
     if (rtn.getSucceed())
       rtnmap.put("success", "ok");
     else {
       rtnmap.put("success", "");
     }
     this.resultObj = new JSONObject(rtnmap);
     setResultObj(this.resultObj);
     return "connect";
   }
 
   public String ReadSignalChannel()
     throws Exception
   {
     String corssid = ServletActionContext.getRequest().getParameter("corssid");
 
     BasCrossService basCrossService = new BasCrossService();
 
     String sigid = basCrossService.getSignalIpByCrossid(Integer.parseInt(corssid));
 
     if ((sigid != null) && (!sigid.equals(""))) {
       Connect(Integer.valueOf(Integer.parseInt(sigid)));
     }
     String ErrorMsg = ReadSignalReadCrossChannel(Integer.parseInt(sigid));
 
     Map map = new HashMap();
     if (ErrorMsg.equals(""))
       map.put("success", "ok");
     else {
       map.put("success", "");
     }
 
     this.resultObj = new JSONObject(map);
     System.out.println(this.resultObj.toString());
     setResultObj(this.resultObj);
     return "connect";
   }
 
   private void GetchannelLaneInfo(String lanes, ownCrossingChannelizationInfoEntry.ownDirectionLanesInfo rtn)
     throws Exception
   {
     for (int i = 0; i < lanes.length(); i++) {
       String lane = lanes.substring(i, i + 1);
       Integer lanetype = Integer.valueOf(0);
       lanetype = Integer.valueOf(lane.equals("1") ? 1 : lanetype.intValue());
       lanetype = Integer.valueOf(lane.equals("2") ? 2 : lanetype.intValue());
       lanetype = Integer.valueOf(lane.equals("3") ? 4 : lanetype.intValue());
       lanetype = Integer.valueOf(lane.equals("4") ? 8 : lanetype.intValue());
       lanetype = Integer.valueOf(lane.equals("5") ? 16 : lanetype.intValue());
       lanetype = Integer.valueOf(lane.equals("6") ? 32 : lanetype.intValue());
       lanetype = Integer.valueOf(lane.equals("7") ? 64 : lanetype.intValue());
       lanetype = Integer.valueOf(lane.equals("8") ? 128 : lanetype.intValue());
 
       rtn.AddLane(lanetype.intValue());
     }
   }
 
   public String LoadLights()
     throws Exception
   {
     int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
     Connect(Integer.valueOf(id));
 
     this.resultObj = JSONObject.parseObject(getJsonObjects());
     Map map = new HashMap();
     for (Iterator iter = this.resultObj.keySet().iterator(); iter.hasNext(); ) {
       String key = (String)iter.next();
       map.put(key, this.resultObj.get(key));
     }
 
     JSONArray array = JSONArray.parseArray(map.get("signallithts").toString());
 
     List list = new ArrayList();
     for (Iterator iter = array.iterator(); iter.hasNext(); ) {
       JSONObject jsonObject = (JSONObject)iter.next();
       list.add(JSON.parseObject(jsonObject.toString(), Signallights.class));
     }
 
     list = GetLights(list);
     ArrayList al = new ArrayList();
     Map rtnmap = new HashMap();
     for (int i = 0; i < list.size(); i++) {
       Map m = new HashMap();
       m.put("itemid", Long.valueOf(((Signallights)list.get(i)).getItemid()));
       m.put("code", ((Signallights)list.get(i)).getCode() == null ? "" : ((Signallights)list.get(i)).getCode());
       m.put("seq", ((Signallights)list.get(i)).getSeq() == null ? "" : ((Signallights)list.get(i)).getSeq());
       m.put("lights", ((Signallights)list.get(i)).getLights() == null ? "" : ((Signallights)list.get(i)).getLights());
       m.put("direction", ((Signallights)list.get(i)).getDirection() == null ? "" : ((Signallights)list.get(i)).getDirection());
       m.put("haswrite", ((Signallights)list.get(i)).getHaswrite() == null ? "" : ((Signallights)list.get(i)).getHaswrite());
       m.put("available", ((Signallights)list.get(i)).getAvailable() == null ? "" : ((Signallights)list.get(i)).getAvailable());
 
       al.add(m);
     }
     rtnmap.put("total", Integer.valueOf(al.size()));
     rtnmap.put("rows", al);
 
     this.resultObj = new JSONObject(rtnmap);
     setResultObj(this.resultObj);
 
     return "connect";
   }
 
   private void resetlight(Signallights model, String direction, String light)
   {
     model.setDirection(light.equals("0") ? "" : direction);
     model.setLights(light.equals("0") ? "" : light);
     model.setAvailable(light.equals("0") ? "0" : "1");
   }
   private void resetlight2(Signallights model, String direction, String light, int code)
   {
     model.setDirection(light.equals("0") ? "" : direction);
     model.setLights(light.equals("0") ? "" : light);
     model.setAvailable(light.equals("0") ? "0" : "1");
     model.setCode(String.valueOf(code));
   }

   private List<Signallights> GetLights(List<Signallights> modellist)
   {
     String light1 = "1";
     String light2 = "2";
     String light3 = "3";
     String light4 = "4";
     String light5 = "5";
     String light6 = "6";
     String light7 = "7";
     String light8 = "8";
 
     ownOutputConfigurationEntry ret = this.signal.getOutputConfiguration();
     if (ret.getSucceed()) {
             System.out.println("GetLights ok");
       for (int i = 0; i < 32; i++)
       {
         ((Signallights)modellist.get(i)).setDirection("");
         ((Signallights)modellist.get(i)).setLights("");
         ((Signallights)modellist.get(i)).setAvailable("0");
       }
 
       String direction = "1";
 
       resetlight((Signallights)modellist.get(0), direction, String.valueOf(ret.NorthPassage1.getIndex()));
 
       resetlight((Signallights)modellist.get(1), direction, String.valueOf(ret.NorthPassage2.getIndex()));
 
       resetlight((Signallights)modellist.get(2), direction, String.valueOf(ret.NorthPassage3.getIndex()));
 
       resetlight((Signallights)modellist.get(3), direction, String.valueOf(ret.NorthPassage4.getIndex()));
 
       resetlight((Signallights)modellist.get(4), direction, String.valueOf(ret.NorthPassage5.getIndex()));
 
       resetlight((Signallights)modellist.get(5), direction, String.valueOf(ret.NorthPassage6.getIndex()));
 
       resetlight((Signallights)modellist.get(6), direction, String.valueOf(ret.NorthPassage7.getIndex()));
 
       resetlight((Signallights)modellist.get(7), direction, String.valueOf(ret.NorthPassage8.getIndex()));
 
       direction = "4";
 
       resetlight((Signallights)modellist.get(8), direction, String.valueOf(ret.EastPassage1.getIndex()));
 
       resetlight((Signallights)modellist.get(9), direction, String.valueOf(ret.EastPassage2.getIndex()));
 
       resetlight((Signallights)modellist.get(10), direction, String.valueOf(ret.EastPassage3.getIndex()));
 
       resetlight((Signallights)modellist.get(11), direction, String.valueOf(ret.EastPassage4.getIndex()));
 
       resetlight((Signallights)modellist.get(12), direction, String.valueOf(ret.EastPassage5.getIndex()));
 
       resetlight((Signallights)modellist.get(13), direction, String.valueOf(ret.EastPassage6.getIndex()));
 
       resetlight((Signallights)modellist.get(14), direction, String.valueOf(ret.EastPassage7.getIndex()));
 
       resetlight((Signallights)modellist.get(15), direction, String.valueOf(ret.EastPassage8.getIndex()));
 
       direction = "7";
 
       resetlight((Signallights)modellist.get(16), direction, String.valueOf(ret.SouthPassage1.getIndex()));
 
       resetlight((Signallights)modellist.get(17), direction, String.valueOf(ret.SouthPassage2.getIndex()));
 
       resetlight((Signallights)modellist.get(18), direction, String.valueOf(ret.SouthPassage3.getIndex()));
 
       resetlight((Signallights)modellist.get(19), direction, String.valueOf(ret.SouthPassage4.getIndex()));
 
       resetlight((Signallights)modellist.get(20), direction, String.valueOf(ret.SouthPassage5.getIndex()));
 
       resetlight((Signallights)modellist.get(21), direction, String.valueOf(ret.SouthPassage6.getIndex()));
 
       resetlight((Signallights)modellist.get(22), direction, String.valueOf(ret.SouthPassage7.getIndex()));
 
       resetlight((Signallights)modellist.get(23), direction, String.valueOf(ret.SouthPassage8.getIndex()));
 
       direction = "A";
 
       resetlight((Signallights)modellist.get(24), direction, String.valueOf(ret.WestPassage1.getIndex()));
 
       resetlight((Signallights)modellist.get(25), direction, String.valueOf(ret.WestPassage2.getIndex()));
 
       resetlight((Signallights)modellist.get(26), direction, String.valueOf(ret.WestPassage3.getIndex()));
 
       resetlight((Signallights)modellist.get(27), direction, String.valueOf(ret.WestPassage4.getIndex()));
 
       resetlight((Signallights)modellist.get(28), direction, String.valueOf(ret.WestPassage5.getIndex()));
 
       resetlight((Signallights)modellist.get(29), direction, String.valueOf(ret.WestPassage6.getIndex()));
 
       resetlight((Signallights)modellist.get(30), direction, String.valueOf(ret.WestPassage7.getIndex()));
 
       resetlight((Signallights)modellist.get(31), direction, String.valueOf(ret.WestPassage8.getIndex()));
     }
 
     return modellist;
   }
 
   public String WriteLights() throws Exception
   {
     int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
     Connect(Integer.valueOf(id));
 
     this.resultObj = JSONObject.parseObject(getJsonObjects());
     Map map = new HashMap();
     for (Iterator iter = this.resultObj.keySet().iterator(); iter.hasNext(); ) {
       String key = (String)iter.next();
       map.put(key, this.resultObj.get(key));
     }
 
     ownOutputConfigurationEntry OutputConfiguration = new ownOutputConfigurationEntry(new byte[] { 4 });
 
     JSONArray array = JSONArray.parseArray(map.get("signallithts").toString());
     List list = new ArrayList();
 
     OutputConfiguration.EastPassage1 = ownOutputConfigurationEntry.ownDirectionMode.None;
     OutputConfiguration.EastPassage2 = ownOutputConfigurationEntry.ownDirectionMode.None;
     OutputConfiguration.EastPassage3 = ownOutputConfigurationEntry.ownDirectionMode.None;
     OutputConfiguration.EastPassage4 = ownOutputConfigurationEntry.ownDirectionMode.None;
     OutputConfiguration.EastPassage5 = ownOutputConfigurationEntry.ownDirectionMode.None;
     OutputConfiguration.EastPassage6 = ownOutputConfigurationEntry.ownDirectionMode.None;
     OutputConfiguration.EastPassage7 = ownOutputConfigurationEntry.ownDirectionMode.None;
     OutputConfiguration.EastPassage8 = ownOutputConfigurationEntry.ownDirectionMode.None;
 
     OutputConfiguration.NorthPassage1 = ownOutputConfigurationEntry.ownDirectionMode.None;
     OutputConfiguration.NorthPassage2 = ownOutputConfigurationEntry.ownDirectionMode.None;
     OutputConfiguration.NorthPassage3 = ownOutputConfigurationEntry.ownDirectionMode.None;
     OutputConfiguration.NorthPassage4 = ownOutputConfigurationEntry.ownDirectionMode.None;
     OutputConfiguration.NorthPassage5 = ownOutputConfigurationEntry.ownDirectionMode.None;
     OutputConfiguration.NorthPassage6 = ownOutputConfigurationEntry.ownDirectionMode.None;
     OutputConfiguration.NorthPassage7 = ownOutputConfigurationEntry.ownDirectionMode.None;
     OutputConfiguration.NorthPassage8 = ownOutputConfigurationEntry.ownDirectionMode.None;
 
     OutputConfiguration.SouthPassage1 = ownOutputConfigurationEntry.ownDirectionMode.None;
     OutputConfiguration.SouthPassage2 = ownOutputConfigurationEntry.ownDirectionMode.None;
     OutputConfiguration.SouthPassage3 = ownOutputConfigurationEntry.ownDirectionMode.None;
     OutputConfiguration.SouthPassage4 = ownOutputConfigurationEntry.ownDirectionMode.None;
     OutputConfiguration.SouthPassage5 = ownOutputConfigurationEntry.ownDirectionMode.None;
     OutputConfiguration.SouthPassage6 = ownOutputConfigurationEntry.ownDirectionMode.None;
     OutputConfiguration.SouthPassage7 = ownOutputConfigurationEntry.ownDirectionMode.None;
     OutputConfiguration.SouthPassage8 = ownOutputConfigurationEntry.ownDirectionMode.None;
 
     OutputConfiguration.WestPassage1 = ownOutputConfigurationEntry.ownDirectionMode.None;
     OutputConfiguration.WestPassage2 = ownOutputConfigurationEntry.ownDirectionMode.None;
     OutputConfiguration.WestPassage3 = ownOutputConfigurationEntry.ownDirectionMode.None;
     OutputConfiguration.WestPassage4 = ownOutputConfigurationEntry.ownDirectionMode.None;
     OutputConfiguration.WestPassage5 = ownOutputConfigurationEntry.ownDirectionMode.None;
     OutputConfiguration.WestPassage6 = ownOutputConfigurationEntry.ownDirectionMode.None;
     OutputConfiguration.WestPassage7 = ownOutputConfigurationEntry.ownDirectionMode.None;
     OutputConfiguration.WestPassage8 = ownOutputConfigurationEntry.ownDirectionMode.None;
 
     int iNorth=1,iEast=1,iSouth=1,iWest=1;
     for (Iterator iter = array.iterator(); iter.hasNext(); ) {
       JSONObject jsonObject = (JSONObject)iter.next();
 
       if (jsonObject.getString("direction").equals("1"))//(jsonObject.getString("lights").equals("1")) && 
       {
    	   iNorth=Integer.parseInt(jsonObject.getString("code"));
    	   if(jsonObject.getString("available").equals("1"))
    	   {
	         if(iNorth==1)OutputConfiguration.NorthPassage1 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(jsonObject.getInteger("lights"));
	         if(iNorth==2)OutputConfiguration.NorthPassage2 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(jsonObject.getInteger("lights"));
	         if(iNorth==3)OutputConfiguration.NorthPassage3 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(jsonObject.getInteger("lights"));
	         if(iNorth==4)OutputConfiguration.NorthPassage4 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(jsonObject.getInteger("lights"));
	         if(iNorth==5)OutputConfiguration.NorthPassage5 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(jsonObject.getInteger("lights"));
	         if(iNorth==6)OutputConfiguration.NorthPassage6 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(jsonObject.getInteger("lights"));
	         if(iNorth==7)OutputConfiguration.NorthPassage7 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(jsonObject.getInteger("lights"));
	         if(iNorth==8)OutputConfiguration.NorthPassage8 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(jsonObject.getInteger("lights"));
    	   }
    	   //iNorth++;
       }
       if (jsonObject.getString("direction").equals("4"))//(jsonObject.getString("lights").equals("1")) && 
       {
    	   iEast=Integer.parseInt(jsonObject.getString("code"));
    	   if(jsonObject.getString("available").equals("1"))
    	   {
	         if(iEast==9)OutputConfiguration.EastPassage1 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(jsonObject.getInteger("lights"));
	         if(iEast==10)OutputConfiguration.EastPassage2 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(jsonObject.getInteger("lights"));
	         if(iEast==11)OutputConfiguration.EastPassage3 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(jsonObject.getInteger("lights"));
	         if(iEast==12)OutputConfiguration.EastPassage4 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(jsonObject.getInteger("lights"));
	         if(iEast==13)OutputConfiguration.EastPassage5 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(jsonObject.getInteger("lights"));
	         if(iEast==14)OutputConfiguration.EastPassage6 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(jsonObject.getInteger("lights"));
	         if(iEast==15)OutputConfiguration.EastPassage7 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(jsonObject.getInteger("lights"));
	         if(iEast==16)OutputConfiguration.EastPassage8 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(jsonObject.getInteger("lights"));
    	   }
    	   //iEast++;
       }
       if (jsonObject.getString("direction").equals("7"))//(jsonObject.getString("lights").equals("1")) && 
       {
    	   iSouth=Integer.parseInt(jsonObject.getString("code"));
    	   if(jsonObject.getString("available").equals("1"))
    	   {
	         if(iSouth==17)OutputConfiguration.SouthPassage1 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(jsonObject.getInteger("lights"));
	         if(iSouth==18)OutputConfiguration.SouthPassage2 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(jsonObject.getInteger("lights"));
	         if(iSouth==19)OutputConfiguration.SouthPassage3 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(jsonObject.getInteger("lights"));
	         if(iSouth==20)OutputConfiguration.SouthPassage4 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(jsonObject.getInteger("lights"));
	         if(iSouth==21)OutputConfiguration.SouthPassage5 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(jsonObject.getInteger("lights"));
	         if(iSouth==22)OutputConfiguration.SouthPassage6 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(jsonObject.getInteger("lights"));
	         if(iSouth==23)OutputConfiguration.SouthPassage7 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(jsonObject.getInteger("lights"));
	         if(iSouth==24)OutputConfiguration.SouthPassage8 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(jsonObject.getInteger("lights"));
    	   }
    	   //iSouth++;
       }
       if (jsonObject.getString("direction").equals("A"))//(jsonObject.getString("lights").equals("1")) && 
       {
    	   iWest=Integer.parseInt(jsonObject.getString("code"));
    	   if(jsonObject.getString("available").equals("1"))
    	   {
	         if(iWest==25)OutputConfiguration.WestPassage1 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(jsonObject.getInteger("lights"));
	         if(iWest==26)OutputConfiguration.WestPassage2 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(jsonObject.getInteger("lights"));
	         if(iWest==27)OutputConfiguration.WestPassage3 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(jsonObject.getInteger("lights"));
	         if(iWest==28)OutputConfiguration.WestPassage4 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(jsonObject.getInteger("lights"));
	         if(iWest==29)OutputConfiguration.WestPassage5 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(jsonObject.getInteger("lights"));
	         if(iWest==30)OutputConfiguration.WestPassage6 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(jsonObject.getInteger("lights"));
	         if(iWest==31)OutputConfiguration.WestPassage7 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(jsonObject.getInteger("lights"));
	         if(iWest==32)OutputConfiguration.WestPassage8 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(jsonObject.getInteger("lights"));
    	   }
    	   //iWest++;
       }
//       if ((jsonObject.getString("available").equals("1")) && (jsonObject.getString("lights").equals("2")) && (jsonObject.getString("direction").equals("1")))
//       {
//         OutputConfiguration.NorthPassage2 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(jsonObject.getInteger("lights"));
//       }
//       if ((jsonObject.getString("available").equals("1")) && (jsonObject.getString("lights").equals("3")) && (jsonObject.getString("direction").equals("1")))
//       {
//         OutputConfiguration.NorthPassage3 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(jsonObject.getInteger("lights"));
//       }
//       if ((jsonObject.getString("available").equals("1")) && (jsonObject.getString("lights").equals("4")) && (jsonObject.getString("direction").equals("1")))
//       {
//         OutputConfiguration.NorthPassage4 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(jsonObject.getInteger("lights"));
//       }
//       if ((jsonObject.getString("available").equals("1")) && (jsonObject.getString("lights").equals("5")) && (jsonObject.getString("direction").equals("1")))
//       {
//         OutputConfiguration.NorthPassage5 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(jsonObject.getInteger("lights"));
//       }
//       if ((jsonObject.getString("available").equals("1")) && (jsonObject.getString("lights").equals("6")) && (jsonObject.getString("direction").equals("1")))
//       {
//         OutputConfiguration.NorthPassage6 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(jsonObject.getInteger("lights"));
//       }
//       if ((jsonObject.getString("available").equals("1")) && (jsonObject.getString("lights").equals("7")) && (jsonObject.getString("direction").equals("1")))
//       {
//         OutputConfiguration.NorthPassage7 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(jsonObject.getInteger("lights"));
//       }
//       if ((jsonObject.getString("available").equals("1")) && (jsonObject.getString("lights").equals("8")) && (jsonObject.getString("direction").equals("1")))
//       {
//         OutputConfiguration.NorthPassage8 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(jsonObject.getInteger("lights"));
//       }
// 
//       if ((jsonObject.getString("available").equals("1")) && (jsonObject.getString("lights").equals("1")) && (jsonObject.getString("direction").equals("4")))
//       {
//         OutputConfiguration.EastPassage1 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(jsonObject.getInteger("lights"));
//       }
//       if ((jsonObject.getString("available").equals("1")) && (jsonObject.getString("lights").equals("2")) && (jsonObject.getString("direction").equals("4")))
//       {
//         OutputConfiguration.EastPassage2 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(jsonObject.getInteger("lights"));
//       }
//       if ((jsonObject.getString("available").equals("1")) && (jsonObject.getString("lights").equals("3")) && (jsonObject.getString("direction").equals("4")))
//       {
//         OutputConfiguration.EastPassage3 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(jsonObject.getInteger("lights"));
//       }
//       if ((jsonObject.getString("available").equals("1")) && (jsonObject.getString("lights").equals("4")) && (jsonObject.getString("direction").equals("4")))
//       {
//         OutputConfiguration.EastPassage4 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(jsonObject.getInteger("lights"));
//       }
//       if ((jsonObject.getString("available").equals("1")) && (jsonObject.getString("lights").equals("5")) && (jsonObject.getString("direction").equals("4")))
//       {
//         OutputConfiguration.EastPassage5 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(jsonObject.getInteger("lights"));
//       }
//       if ((jsonObject.getString("available").equals("1")) && (jsonObject.getString("lights").equals("6")) && (jsonObject.getString("direction").equals("4")))
//       {
//         OutputConfiguration.EastPassage6 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(jsonObject.getInteger("lights"));
//       }
//       if ((jsonObject.getString("available").equals("1")) && (jsonObject.getString("lights").equals("7")) && (jsonObject.getString("direction").equals("4")))
//       {
//         OutputConfiguration.EastPassage7 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(jsonObject.getInteger("lights"));
//       }
//       if ((jsonObject.getString("available").equals("1")) && (jsonObject.getString("lights").equals("8")) && (jsonObject.getString("direction").equals("4")))
//       {
//         OutputConfiguration.EastPassage8 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(jsonObject.getInteger("lights"));
//       }
// 
//       if ((jsonObject.getString("available").equals("1")) && (jsonObject.getString("lights").equals("1")) && (jsonObject.getString("direction").equals("7")))
//       {
//         OutputConfiguration.SouthPassage1 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(jsonObject.getInteger("lights"));
//       }
//       if ((jsonObject.getString("available").equals("1")) && (jsonObject.getString("lights").equals("2")) && (jsonObject.getString("direction").equals("7")))
//       {
//         OutputConfiguration.SouthPassage2 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(jsonObject.getInteger("lights"));
//       }
//       if ((jsonObject.getString("available").equals("1")) && (jsonObject.getString("lights").equals("3")) && (jsonObject.getString("direction").equals("7")))
//       {
//         OutputConfiguration.SouthPassage3 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(jsonObject.getInteger("lights"));
//       }
//       if ((jsonObject.getString("available").equals("1")) && (jsonObject.getString("lights").equals("4")) && (jsonObject.getString("direction").equals("7")))
//       {
//         OutputConfiguration.SouthPassage4 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(jsonObject.getInteger("lights"));
//       }
//       if ((jsonObject.getString("available").equals("1")) && (jsonObject.getString("lights").equals("5")) && (jsonObject.getString("direction").equals("7")))
//       {
//         OutputConfiguration.SouthPassage5 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(jsonObject.getInteger("lights"));
//       }
//       if ((jsonObject.getString("available").equals("1")) && (jsonObject.getString("lights").equals("6")) && (jsonObject.getString("direction").equals("7")))
//       {
//         OutputConfiguration.SouthPassage6 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(jsonObject.getInteger("lights"));
//       }
//       if ((jsonObject.getString("available").equals("1")) && (jsonObject.getString("lights").equals("7")) && (jsonObject.getString("direction").equals("7")))
//       {
//         OutputConfiguration.SouthPassage7 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(jsonObject.getInteger("lights"));
//       }
//       if ((jsonObject.getString("available").equals("1")) && (jsonObject.getString("lights").equals("8")) && (jsonObject.getString("direction").equals("7")))
//       {
//         OutputConfiguration.SouthPassage8 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(jsonObject.getInteger("lights"));
//       }
// 
//       if ((jsonObject.getString("available").equals("1")) && (jsonObject.getString("lights").equals("1")) && (jsonObject.getString("direction").equals("A")))
//       {
//         OutputConfiguration.WestPassage1 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(jsonObject.getInteger("lights"));
//       }
//       if ((jsonObject.getString("available").equals("1")) && (jsonObject.getString("lights").equals("2")) && (jsonObject.getString("direction").equals("A")))
//       {
//         OutputConfiguration.WestPassage2 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(jsonObject.getInteger("lights"));
//       }
//       if ((jsonObject.getString("available").equals("1")) && (jsonObject.getString("lights").equals("3")) && (jsonObject.getString("direction").equals("A")))
//       {
//         OutputConfiguration.WestPassage3 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(jsonObject.getInteger("lights"));
//       }
//       if ((jsonObject.getString("available").equals("1")) && (jsonObject.getString("lights").equals("4")) && (jsonObject.getString("direction").equals("A")))
//       {
//         OutputConfiguration.WestPassage4 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(jsonObject.getInteger("lights"));
//       }
//       if ((jsonObject.getString("available").equals("1")) && (jsonObject.getString("lights").equals("5")) && (jsonObject.getString("direction").equals("A")))
//       {
//         OutputConfiguration.WestPassage5 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(jsonObject.getInteger("lights"));
//       }
//       if ((jsonObject.getString("available").equals("1")) && (jsonObject.getString("lights").equals("6")) && (jsonObject.getString("direction").equals("A")))
//       {
//         OutputConfiguration.WestPassage6 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(jsonObject.getInteger("lights"));
//       }
//       if ((jsonObject.getString("available").equals("1")) && (jsonObject.getString("lights").equals("7")) && (jsonObject.getString("direction").equals("A")))
//       {
//         OutputConfiguration.WestPassage7 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(jsonObject.getInteger("lights"));
//       }
//       if ((jsonObject.getString("available").equals("1")) && (jsonObject.getString("lights").equals("8")) && (jsonObject.getString("direction").equals("A")))
//       {
//         OutputConfiguration.WestPassage8 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(jsonObject.getInteger("lights"));
//       }
     }
 
     Map rtnmap = new HashMap();
     ownOutputConfigurationSetAnswer rtn = this.signal.setOutputConfiguration(OutputConfiguration);
     if (rtn.getSucceed()) {
    	 System.out.println("########################################通道设置 " + this.signal.getIP()+ "################################" );
       WriteCommunicationLog(this.signal.getIP() + "通道设置");
       rtnmap.put("success", "ok");
     } else {
       rtnmap.put("success", "");
     }
 
     this.resultObj = new JSONObject(rtnmap);
     setResultObj(this.resultObj);
     return "connect";
   }
 
   public String NewSignalWriteLights(int id)
     throws Exception
   {
     ownOutputConfigurationEntry OutputConfiguration = new ownOutputConfigurationEntry(new byte[] { 4 });
 
     List list = new SignallightsService().FindBySingalId(Integer.valueOf(id));
 
     OutputConfiguration.EastPassage1 = ownOutputConfigurationEntry.ownDirectionMode.None;
     OutputConfiguration.EastPassage2 = ownOutputConfigurationEntry.ownDirectionMode.None;
     OutputConfiguration.EastPassage3 = ownOutputConfigurationEntry.ownDirectionMode.None;
     OutputConfiguration.EastPassage4 = ownOutputConfigurationEntry.ownDirectionMode.None;
     OutputConfiguration.EastPassage5 = ownOutputConfigurationEntry.ownDirectionMode.None;
     OutputConfiguration.EastPassage6 = ownOutputConfigurationEntry.ownDirectionMode.None;
     OutputConfiguration.EastPassage7 = ownOutputConfigurationEntry.ownDirectionMode.None;
     OutputConfiguration.EastPassage8 = ownOutputConfigurationEntry.ownDirectionMode.None;
 
     OutputConfiguration.NorthPassage1 = ownOutputConfigurationEntry.ownDirectionMode.None;
     OutputConfiguration.NorthPassage2 = ownOutputConfigurationEntry.ownDirectionMode.None;
     OutputConfiguration.NorthPassage3 = ownOutputConfigurationEntry.ownDirectionMode.None;
     OutputConfiguration.NorthPassage4 = ownOutputConfigurationEntry.ownDirectionMode.None;
     OutputConfiguration.NorthPassage5 = ownOutputConfigurationEntry.ownDirectionMode.None;
     OutputConfiguration.NorthPassage6 = ownOutputConfigurationEntry.ownDirectionMode.None;
     OutputConfiguration.NorthPassage7 = ownOutputConfigurationEntry.ownDirectionMode.None;
     OutputConfiguration.NorthPassage8 = ownOutputConfigurationEntry.ownDirectionMode.None;
 
     OutputConfiguration.SouthPassage1 = ownOutputConfigurationEntry.ownDirectionMode.None;
     OutputConfiguration.SouthPassage2 = ownOutputConfigurationEntry.ownDirectionMode.None;
     OutputConfiguration.SouthPassage3 = ownOutputConfigurationEntry.ownDirectionMode.None;
     OutputConfiguration.SouthPassage4 = ownOutputConfigurationEntry.ownDirectionMode.None;
     OutputConfiguration.SouthPassage5 = ownOutputConfigurationEntry.ownDirectionMode.None;
     OutputConfiguration.SouthPassage6 = ownOutputConfigurationEntry.ownDirectionMode.None;
     OutputConfiguration.SouthPassage7 = ownOutputConfigurationEntry.ownDirectionMode.None;
     OutputConfiguration.SouthPassage8 = ownOutputConfigurationEntry.ownDirectionMode.None;
 
     OutputConfiguration.WestPassage1 = ownOutputConfigurationEntry.ownDirectionMode.None;
     OutputConfiguration.WestPassage2 = ownOutputConfigurationEntry.ownDirectionMode.None;
     OutputConfiguration.WestPassage3 = ownOutputConfigurationEntry.ownDirectionMode.None;
     OutputConfiguration.WestPassage4 = ownOutputConfigurationEntry.ownDirectionMode.None;
     OutputConfiguration.WestPassage5 = ownOutputConfigurationEntry.ownDirectionMode.None;
     OutputConfiguration.WestPassage6 = ownOutputConfigurationEntry.ownDirectionMode.None;
     OutputConfiguration.WestPassage7 = ownOutputConfigurationEntry.ownDirectionMode.None;
     OutputConfiguration.WestPassage8 = ownOutputConfigurationEntry.ownDirectionMode.None;
 
     for (Iterator iter = list.iterator(); iter.hasNext(); ) {
       Signallights jsonObject = (Signallights)iter.next();
 
       if ((jsonObject.getAvailable().equals("1")) && (jsonObject.getLights().equals("1")) && 
         (jsonObject.getDirection().equals("1")))
       {
         OutputConfiguration.NorthPassage1 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(Integer.valueOf(jsonObject.getLights()).intValue());
       }
       if ((jsonObject.getAvailable().equals("1")) && (jsonObject.getLights().equals("2")) && 
         (jsonObject.getDirection().equals("1")))
       {
         OutputConfiguration.NorthPassage2 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(Integer.valueOf(jsonObject.getLights()).intValue());
       }
       if ((jsonObject.getAvailable().equals("1")) && (jsonObject.getLights().equals("3")) && 
         (jsonObject.getDirection().equals("1")))
       {
         OutputConfiguration.NorthPassage3 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(Integer.valueOf(jsonObject.getLights()).intValue());
       }
       if ((jsonObject.getAvailable().equals("1")) && (jsonObject.getLights().equals("4")) && 
         (jsonObject.getDirection().equals("1")))
       {
         OutputConfiguration.NorthPassage4 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(Integer.valueOf(jsonObject.getLights()).intValue());
       }
       if ((jsonObject.getAvailable().equals("1")) && (jsonObject.getLights().equals("5")) && 
         (jsonObject.getDirection().equals("1")))
       {
         OutputConfiguration.NorthPassage5 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(Integer.valueOf(jsonObject.getLights()).intValue());
       }
       if ((jsonObject.getAvailable().equals("1")) && (jsonObject.getLights().equals("6")) && 
         (jsonObject.getDirection().equals("1")))
       {
         OutputConfiguration.NorthPassage6 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(Integer.valueOf(jsonObject.getLights()).intValue());
       }
       if ((jsonObject.getAvailable().equals("1")) && (jsonObject.getLights().equals("7")) && 
         (jsonObject.getDirection().equals("1")))
       {
         OutputConfiguration.NorthPassage7 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(Integer.valueOf(jsonObject.getLights()).intValue());
       }
       if ((jsonObject.getAvailable().equals("1")) && (jsonObject.getLights().equals("8")) && 
         (jsonObject.getDirection().equals("1")))
       {
         OutputConfiguration.NorthPassage8 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(Integer.valueOf(jsonObject.getLights()).intValue());
       }
 
       if ((jsonObject.getAvailable().equals("1")) && (jsonObject.getLights().equals("1")) && 
         (jsonObject.getDirection().equals("4")))
       {
         OutputConfiguration.EastPassage1 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(Integer.valueOf(jsonObject.getLights()).intValue());
       }
       if ((jsonObject.getAvailable().equals("1")) && (jsonObject.getLights().equals("2")) && 
         (jsonObject.getDirection().equals("4")))
       {
         OutputConfiguration.EastPassage2 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(Integer.valueOf(jsonObject.getLights()).intValue());
       }
       if ((jsonObject.getAvailable().equals("1")) && (jsonObject.getLights().equals("3")) && 
         (jsonObject.getDirection().equals("4")))
       {
         OutputConfiguration.EastPassage3 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(Integer.valueOf(jsonObject.getLights()).intValue());
       }
       if ((jsonObject.getAvailable().equals("1")) && (jsonObject.getLights().equals("4")) && 
         (jsonObject.getDirection().equals("4")))
       {
         OutputConfiguration.EastPassage4 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(Integer.valueOf(jsonObject.getLights()).intValue());
       }
       if ((jsonObject.getAvailable().equals("1")) && (jsonObject.getLights().equals("5")) && 
         (jsonObject.getDirection().equals("4")))
       {
         OutputConfiguration.EastPassage5 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(Integer.valueOf(jsonObject.getLights()).intValue());
       }
       if ((jsonObject.getAvailable().equals("1")) && (jsonObject.getLights().equals("6")) && 
         (jsonObject.getDirection().equals("4")))
       {
         OutputConfiguration.EastPassage6 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(Integer.valueOf(jsonObject.getLights()).intValue());
       }
       if ((jsonObject.getAvailable().equals("1")) && (jsonObject.getLights().equals("7")) && 
         (jsonObject.getDirection().equals("4")))
       {
         OutputConfiguration.EastPassage7 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(Integer.valueOf(jsonObject.getLights()).intValue());
       }
       if ((jsonObject.getAvailable().equals("1")) && (jsonObject.getLights().equals("8")) && 
         (jsonObject.getDirection().equals("4")))
       {
         OutputConfiguration.EastPassage8 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(Integer.valueOf(jsonObject.getLights()).intValue());
       }
 
       if ((jsonObject.getAvailable().equals("1")) && (jsonObject.getLights().equals("1")) && 
         (jsonObject.getDirection().equals("7")))
       {
         OutputConfiguration.SouthPassage1 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(Integer.valueOf(jsonObject.getLights()).intValue());
       }
       if ((jsonObject.getAvailable().equals("1")) && (jsonObject.getLights().equals("2")) && 
         (jsonObject.getDirection().equals("7")))
       {
         OutputConfiguration.SouthPassage2 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(Integer.valueOf(jsonObject.getLights()).intValue());
       }
       if ((jsonObject.getAvailable().equals("1")) && (jsonObject.getLights().equals("3")) && 
         (jsonObject.getDirection().equals("7")))
       {
         OutputConfiguration.SouthPassage3 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(Integer.valueOf(jsonObject.getLights()).intValue());
       }
       if ((jsonObject.getAvailable().equals("1")) && (jsonObject.getLights().equals("4")) && 
         (jsonObject.getDirection().equals("7")))
       {
         OutputConfiguration.SouthPassage4 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(Integer.valueOf(jsonObject.getLights()).intValue());
       }
       if ((jsonObject.getAvailable().equals("1")) && (jsonObject.getLights().equals("5")) && 
         (jsonObject.getDirection().equals("7")))
       {
         OutputConfiguration.SouthPassage5 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(Integer.valueOf(jsonObject.getLights()).intValue());
       }
       if ((jsonObject.getAvailable().equals("1")) && (jsonObject.getLights().equals("6")) && 
         (jsonObject.getDirection().equals("7")))
       {
         OutputConfiguration.SouthPassage6 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(Integer.valueOf(jsonObject.getLights()).intValue());
       }
       if ((jsonObject.getAvailable().equals("1")) && (jsonObject.getLights().equals("7")) && 
         (jsonObject.getDirection().equals("7")))
       {
         OutputConfiguration.SouthPassage7 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(Integer.valueOf(jsonObject.getLights()).intValue());
       }
       if ((jsonObject.getAvailable().equals("1")) && (jsonObject.getLights().equals("8")) && 
         (jsonObject.getDirection().equals("7")))
       {
         OutputConfiguration.SouthPassage8 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(Integer.valueOf(jsonObject.getLights()).intValue());
       }
 
       if ((jsonObject.getAvailable().equals("1")) && (jsonObject.getLights().equals("1")) && 
         (jsonObject.getDirection().equals("A")))
       {
         OutputConfiguration.WestPassage1 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(Integer.valueOf(jsonObject.getLights()).intValue());
       }
       if ((jsonObject.getAvailable().equals("1")) && (jsonObject.getLights().equals("2")) && 
         (jsonObject.getDirection().equals("A")))
       {
         OutputConfiguration.WestPassage2 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(Integer.valueOf(jsonObject.getLights()).intValue());
       }
       if ((jsonObject.getAvailable().equals("1")) && (jsonObject.getLights().equals("3")) && 
         (jsonObject.getDirection().equals("A")))
       {
         OutputConfiguration.WestPassage3 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(Integer.valueOf(jsonObject.getLights()).intValue());
       }
       if ((jsonObject.getAvailable().equals("1")) && (jsonObject.getLights().equals("4")) && 
         (jsonObject.getDirection().equals("A")))
       {
         OutputConfiguration.WestPassage4 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(Integer.valueOf(jsonObject.getLights()).intValue());
       }
       if ((jsonObject.getAvailable().equals("1")) && (jsonObject.getLights().equals("5")) && 
         (jsonObject.getDirection().equals("A")))
       {
         OutputConfiguration.WestPassage5 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(Integer.valueOf(jsonObject.getLights()).intValue());
       }
       if ((jsonObject.getAvailable().equals("1")) && (jsonObject.getLights().equals("6")) && 
         (jsonObject.getDirection().equals("A")))
       {
         OutputConfiguration.WestPassage6 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(Integer.valueOf(jsonObject.getLights()).intValue());
       }
       if ((jsonObject.getAvailable().equals("1")) && (jsonObject.getLights().equals("7")) && 
         (jsonObject.getDirection().equals("A")))
       {
         OutputConfiguration.WestPassage7 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(Integer.valueOf(jsonObject.getLights()).intValue());
       }
       if ((jsonObject.getAvailable().equals("1")) && (jsonObject.getLights().equals("8")) && 
         (jsonObject.getDirection().equals("A")))
       {
         OutputConfiguration.WestPassage8 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(Integer.valueOf(jsonObject.getLights()).intValue());
       }
     }
 
     ownOutputConfigurationSetAnswer rtn = this.signal.setOutputConfiguration(OutputConfiguration);
     if (rtn.getSucceed()) {
       WriteCommunicationLog(this.signal.getIP() + "通道设置");
       return "";
     }
     return "下发通道失败！" + rtn.getErrorMessage();
   }
 
   public String ReadSignalLoadLights(int id)
     throws Exception
   {
     String ErrorMsg = "";
     try {
       List list = new SignallightsService().FindBySingalId(Integer.valueOf(id));
       System.out.println("GetLights numbers(org)="+list.size());
       list = GetLights(list);
       System.out.println("GetLights numbers="+list.size());
       new SignallightsService().Update(list);
     } catch (Exception re) {
       ErrorMsg = "读取通道配置失败！" + re.getMessage();
       System.out.println(ErrorMsg);
       throw re;
     }
 
     return ErrorMsg;
   }
 
   public String ReadExtensionParamsB() throws Exception{
	   int id = Integer.parseInt(ServletActionContext.getRequest().getParameter("SIGID"));
	   Connect(id);
	   Map rtnmap = new HashMap();
	   ownDetectionPeriodEntry rtn = this.signal.getDetectionPeriod();
	     if (rtn.getSucceed()) {System.out.println("ReadDetectors 005");
	       Integer cycle = rtn.Period;
	       rtnmap.put("cycle", cycle);
	       rtnmap.put("backlight", rtn.Sec4Backlight);
	       rtnmap.put("success", "ok");
	     }
	     else
	     {
	       rtnmap.put("cycle", "");
	       rtnmap.put("backlight", 0);
	       rtnmap.put("success",  "" );
	     }
	     this.resultObj = new JSONObject(rtnmap);
	     setResultObj(this.resultObj);
	 
	     return "connect";
   }
   public String WriteExtensionParamsB() throws Exception{
	   int id = Integer.parseInt(ServletActionContext.getRequest().getParameter("SIGID")); System.out.println("WriteExtensionParamsB id="+id);
	   int backlight = Integer.parseInt(ServletActionContext.getRequest().getParameter("backlight")); System.out.println("WriteExtensionParamsB backlight="+backlight);
	   int cycle = Integer.parseInt(ServletActionContext.getRequest().getParameter("cycle")); System.out.println("WriteExtensionParamsB cycle="+cycle);
	   Connect(id);
	   ownDetectionPeriodEntry DetectionPeriodEntry;
	   if(backlight==0)DetectionPeriodEntry = new ownDetectionPeriodEntry(new byte[] { 5 }, 4);
	   else DetectionPeriodEntry = new ownDetectionPeriodEntry(new byte[] { 5 }, 5);
	   System.out.println("DetectionPeriodEntry version="+DetectionPeriodEntry.version);
	   DetectionPeriodEntry.Period = cycle;
	   DetectionPeriodEntry.Sec4Backlight=backlight;
	   Map rtnmap = new HashMap();
	   ownDetectionPeriodSetAnswer ret = this.signal.setDetectionPeriod(DetectionPeriodEntry);
	   if(ret.getSucceed()) {
	       rtnmap.put("success", "ok");
	       WriteCommunicationLog(this.signal.getIP() + "背光时间设置");
       } else {
	       rtnmap.put("success", "");
	   }
	   this.resultObj = new JSONObject(rtnmap);
	   setResultObj(this.resultObj);
	   return "connect";
   }
   public String ReadDetectors() throws Exception
   {
     int id = Integer.parseInt(ServletActionContext.getRequest().getParameter("SIGID"));
     
     System.out.println("ReadDetectors 001 id=" + id);
     this.resultObj = JSONObject.parseObject(getJsonObjects());
     System.out.println(this.resultObj);
     Map map = new HashMap();
     int length=0;
     for (Iterator iter = this.resultObj.keySet().iterator(); iter.hasNext(); ) {
       String key = (String)iter.next();
       map.put(key, this.resultObj.get(key));
       //length++;
     }
     
     JSONArray array = JSONArray.parseArray(map.get("detector").toString());
     List list = new ArrayList();
     for (Iterator iter = array.iterator(); iter.hasNext(); ) {
       JSONObject jsonObject = (JSONObject)iter.next();
       list.add(JSON.parseObject(jsonObject.toString(), Signaldetector.class));
       length++;
     }
     System.out.println("ReadDetectors 002 length="+length);
     Connect(id);
     list = GetDetectors(list);
     System.out.println("ReadDetectors 003");
     ArrayList al = new ArrayList();
     Map rtnmap = new HashMap();    
     if(list!=null) {
	      for (int i = 0; i < list.size(); i++) {
	       Map m = new HashMap();
	       m.put("itemid", Long.valueOf(((Signaldetector)list.get(i)).getItemid()));
	       m.put("code", ((Signaldetector)list.get(i)).getCode() == null ? "" : ((Signaldetector)list.get(i)).getCode());
	       m.put("seq", ((Signaldetector)list.get(i)).getSeq() == null ? "" : ((Signaldetector)list.get(i)).getSeq());
	       m.put("type", ((Signaldetector)list.get(i)).getType() == null ? "" : ((Signaldetector)list.get(i)).getType());
	       m.put("feature", ((Signaldetector)list.get(i)).getFeature() == null ? "" : ((Signaldetector)list.get(i)).getFeature());
	       m.put("direction", ((Signaldetector)list.get(i)).getDirection() == null ? "" : ((Signaldetector)list.get(i)).getDirection());
	       m.put("laneno", ((Signaldetector)list.get(i)).getLaneno() == null ? "" : ((Signaldetector)list.get(i)).getLaneno());
	       m.put("lengthtocross", ((Signaldetector)list.get(i)).getLengthtocross() == null ? "" : ((Signaldetector)list.get(i)).getLengthtocross());
	       m.put("haswrite", ((Signaldetector)list.get(i)).getHaswrite() == null ? "" : ((Signaldetector)list.get(i)).getHaswrite());
	       m.put("available", ((Signaldetector)list.get(i)).getAvailable());
	       m.put("ip", ((Signaldetector)list.get(i)).getIp() == null ? "" : ((Signaldetector)list.get(i)).getIp());
	       m.put("portno", ((Signaldetector)list.get(i)).getPortno() == null ? "0" : ((Signaldetector)list.get(i)).getPortno());
	       m.put("forstopdistance", ((Signaldetector)list.get(i)).getLengthtostop() == null ? "" : ((Signaldetector)list.get(i)).getLengthtostop());
	       m.put("stauratiorate", ((Signaldetector)list.get(i)).getSaturationrate() == null ? "" : ((Signaldetector)list.get(i)).getSaturationrate());
	       m.put("staurationtime", ((Signaldetector)list.get(i)).getSaturationsecond() == null ? "" : ((Signaldetector)list.get(i)).getSaturationsecond());
	       m.put("staurationcount", ((Signaldetector)list.get(i)).getSaturationnum() == null ? "" : ((Signaldetector)list.get(i)).getSaturationnum());
	       m.put("phno", ((Signaldetector)list.get(i)).getPhno() == null ? "" : ((Signaldetector)list.get(i)).getPhno());
	 
	       al.add(m);
	     } 
	     rtnmap.put("cycle", "");
	     rtnmap.put("backlight", 0);
	     rtnmap.put("success",  "ok" );	      
     }else {
         rtnmap.put("cycle", "");
         rtnmap.put("backlight", 0);
         rtnmap.put("success",  "" );
     }


     rtnmap.put("total", al.size());
     rtnmap.put("rows", al);
     System.out.println("ReadDetectors 004");
//     ownDetectionPeriodEntry rtn = this.signal.getDetectionPeriod();
//     if (rtn.getSucceed()) {System.out.println("ReadDetectors 005");
//       Integer cycle = rtn.Period;
//       rtnmap.put("cycle", cycle);
//       rtnmap.put("backlight", rtn.Sec4Backlight);
//       rtnmap.put("success", "ok");
//     }
//     else
//     {System.out.println("ReadDetectors 006");
//
//     }
//     Integer cycle = GetDetectorCycle();
//     rtnmap.put("cycle", cycle == null ? "" : cycle);
//     rtnmap.put("success", cycle == null ? "" : "ok");
 
     this.resultObj = new JSONObject(rtnmap);
     setResultObj(this.resultObj);
 
     return "connect";
   }
 
   private List<Signaldetector> GetDetectors(List<Signaldetector> modellist)
   {
     int[] Detectors = new int[32];System.out.println("GetDetectors 001");
     ownDetectorEntry rtn = this.signal.getDetector(Detectors);System.out.println("GetDetectors 002");
     boolean beOk=false;
     if (rtn.getSucceed()) {System.out.println("GetDetectors 003");
     	beOk=true;
       for (int i = 0; i < modellist.size(); i++) {
         ((Signaldetector)modellist.get(i)).setDirection("");
         ((Signaldetector)modellist.get(i)).setFeature("");
         ((Signaldetector)modellist.get(i)).setLaneno(null);
         ((Signaldetector)modellist.get(i)).setLengthtocross(Double.valueOf(0.0D));
         ((Signaldetector)modellist.get(i)).setType("");
       //  ((Signaldetector)modellist.get(i)).setSeq(new BigDecimal(32));
         ((Signaldetector)modellist.get(i)).setAvailable("0");
       }
       System.out.println("GetDetectors 004");
       for (int i = 0; i < rtn.getDetectorCount(); i++) {
         ((Signaldetector)modellist.get(i)).setType(String.valueOf(((ownDetectorEntry.ownDetector)rtn.detectors.get(i)).getDetectorType().getIndex()));
         String DetectorFunction = "";
         if (((ownDetectorEntry.ownDetector)rtn.detectors.get(i)).getDetectorFunction().getPhaseRequest()) DetectorFunction += "1";
         if (((ownDetectorEntry.ownDetector)rtn.detectors.get(i)).getDetectorFunction().getSensingControl()) DetectorFunction += "2";
         if (((ownDetectorEntry.ownDetector)rtn.detectors.get(i)).getDetectorFunction().getCollectionFlow()) DetectorFunction += "3";
         if (((ownDetectorEntry.ownDetector)rtn.detectors.get(i)).getDetectorFunction().getCollectionQueueLength()) DetectorFunction += "4";
         if (((ownDetectorEntry.ownDetector)rtn.detectors.get(i)).getDetectorFunction().getBuspriority()) DetectorFunction += "5";
         if (((ownDetectorEntry.ownDetector)rtn.detectors.get(i)).getDetectorFunction().getSignalPriority()) DetectorFunction += "6";
         ((Signaldetector)modellist.get(i)).setFeature(DetectorFunction);
 
         ((Signaldetector)modellist.get(i)).setDirection(String.valueOf(((ownDetectorEntry.ownDetector)rtn.detectors.get(i)).getDetectorPositionDirection().getIndex()));
         ((Signaldetector)modellist.get(i)).setLaneno(new BigDecimal(((ownDetectorEntry.ownDetector)rtn.detectors.get(i)).getDetectorPositionLaneNumber()));
         ((Signaldetector)modellist.get(i)).setSeq(new BigDecimal(i+1));
         ((Signaldetector)modellist.get(i)).setAvailable("1");
         ((Signaldetector)modellist.get(i)).setPortno(Integer.valueOf(((ownDetectorEntry.ownDetector)rtn.detectors.get(i)).getDetectorPort()));
         ((Signaldetector)modellist.get(i)).setIp(((ownDetectorEntry.ownDetector)rtn.detectors.get(i)).getDetectorIP());
         ((Signaldetector)modellist.get(i)).setLengthtostop(Integer.valueOf(((ownDetectorEntry.ownDetector)rtn.detectors.get(i)).getDistanceFromStopLine()));
         ((Signaldetector)modellist.get(i)).setSaturationrate(Integer.valueOf(((ownDetectorEntry.ownDetector)rtn.detectors.get(i)).getSaturatedShare()));
         ((Signaldetector)modellist.get(i)).setSaturationsecond(Integer.valueOf(((ownDetectorEntry.ownDetector)rtn.detectors.get(i)).getSaturatedTime()));
         ((Signaldetector)modellist.get(i)).setSaturationnum(Integer.valueOf(((ownDetectorEntry.ownDetector)rtn.detectors.get(i)).getSaturatedCount()));
         ((Signaldetector)modellist.get(i)).setPhno(Integer.valueOf(((ownDetectorEntry.ownDetector)rtn.detectors.get(i)).getPhno()));
       }
 
     }
     if(beOk) {
	     System.out.println("GetDetectors 005");
	     return modellist;
     }else {
    	 return null;
     }
   }
 
   private Integer GetDetectorCycle()
   {
     ownDetectionPeriodEntry rtn = this.signal.getDetectionPeriod();
     if (rtn.getSucceed()) {
       return rtn.Period;
     }
 
     return null;
   }
 
   public String WriteDetectors() throws Exception
   {
     int id = Integer.parseInt(ServletActionContext.getRequest().getParameter("SIGID"));
     Connect(id);
 
     this.resultObj = JSONObject.parseObject(getJsonObjects());
     System.out.println(this.resultObj);
     Map map = new HashMap();
     for (Iterator iter = this.resultObj.keySet().iterator(); iter.hasNext(); ) {
       String key = (String)iter.next();
       map.put(key, this.resultObj.get(key));
     }
 
     JSONArray array = JSONArray.parseArray(map.get("detector").toString());
     Map rtnmap = new HashMap();
     ownDetectorEntry Detector = new ownDetectorEntry(new byte[] { 4 });
     Integer detectorNumber = 1;
     for (Iterator iter = array.iterator(); iter.hasNext(); ) {
       JSONObject jsonObject = (JSONObject)iter.next();
       if (jsonObject.getString("available").equals("1"))
       {
         ownDetectorEntry.ownDetector e = Detector.AddDetector();
 
         ownDetectorEntry.ownDetector.ownDetectorFunction detectorFunction = e.NewDetectorFunction();
         detectorFunction.setPhaseRequest(jsonObject.getString("feature").contains("1"));
         detectorFunction.setSensingControl(jsonObject.getString("feature").contains("2"));
         detectorFunction.setCollectionFlow(jsonObject.getString("feature").contains("3"));
         detectorFunction.setCollectionQueueLength(jsonObject.getString("feature").contains("4"));
         detectorFunction.setBuspriority(jsonObject.getString("feature").contains("5"));
         detectorFunction.setSignalPriority(jsonObject.getString("feature").contains("6"));
         e.setDetectorFunction(detectorFunction);
 
         ownDetectorEntry.ownPositionDirection detectorPositionDirection = ownDetectorEntry.ownPositionDirection.WestEntrance;
         detectorPositionDirection = jsonObject.getString("direction").equals("1") ? ownDetectorEntry.ownPositionDirection.NorthEntrance : detectorPositionDirection;
         detectorPositionDirection = jsonObject.getString("direction").equals("2") ? ownDetectorEntry.ownPositionDirection.NorthExit : detectorPositionDirection;
         detectorPositionDirection = jsonObject.getString("direction").equals("3") ? ownDetectorEntry.ownPositionDirection.EastEntrance : detectorPositionDirection;
         detectorPositionDirection = jsonObject.getString("direction").equals("4") ? ownDetectorEntry.ownPositionDirection.EastExit : detectorPositionDirection;
         detectorPositionDirection = jsonObject.getString("direction").equals("5") ? ownDetectorEntry.ownPositionDirection.SouthEntrance : detectorPositionDirection;
         detectorPositionDirection = jsonObject.getString("direction").equals("6") ? ownDetectorEntry.ownPositionDirection.SouthExit : detectorPositionDirection;
         detectorPositionDirection = jsonObject.getString("direction").equals("7") ? ownDetectorEntry.ownPositionDirection.WestEntrance : detectorPositionDirection;
         detectorPositionDirection = jsonObject.getString("direction").equals("8") ? ownDetectorEntry.ownPositionDirection.WestExit : detectorPositionDirection;
         e.setDetectorPositionDirection(detectorPositionDirection);
 
         String type = jsonObject.getString("type").equals("") ? "1" : jsonObject.getString("type");
         e.setDetectorType(ownDetectorEntry.ownDetectorType.IndexOf(Integer.parseInt(type)));
 
         e.setDetectorPositionLaneNumber(jsonObject.getInteger("laneno"));
         e.setDetectorNumber(detectorNumber);
         e.setDetectorIP(jsonObject.getString("ip").equals("") ? "192.168.0.200" : jsonObject.getString("ip"));
         e.setDetectorPort(jsonObject.getString("portno").equals("") ? 1 : Integer.parseInt(jsonObject.getString("portno")));
         e.setDistanceFromStopLine(jsonObject.getString("forstopdistance").equals("") ? 1 : Integer.parseInt(jsonObject.getString("forstopdistance")));
         e.setSaturatedShare(jsonObject.getString("stauratiorate").equals("") ? 1 : Integer.parseInt(jsonObject.getString("stauratiorate")));
         e.setSaturatedTime(jsonObject.getString("staurationtime").equals("") ? 1 : Integer.parseInt(jsonObject.getString("staurationtime")));
         e.setSaturatedCount(jsonObject.getString("staurationcount").equals("") ? 1 : Integer.parseInt(jsonObject.getString("staurationcount")));
         e.setEnabled(true);
         e.setPhno(jsonObject.getString("phno").equals("") ? 0 : Integer.valueOf(jsonObject.getString("phno")));
         Detector.detectors.add(e);
 
         detectorNumber = detectorNumber + 1;
       }
 
     }
 
     ownDetectorSetAnswer rtn = this.signal.setDetector(Detector);
     if (rtn.getSucceed()) {
         //int backlight=Integer.parseInt(map.get("backlight").toString());
       //ownDetectionPeriodEntry DetectionPeriodEntry;
       //if(backlight==0)DetectionPeriodEntry = new ownDetectionPeriodEntry(new byte[] { 5 }, 4);
       //else DetectionPeriodEntry = new ownDetectionPeriodEntry(new byte[] { 5 }, 5);
       //System.out.println("DetectionPeriodEntry version="+DetectionPeriodEntry.version);
       //DetectionPeriodEntry.Period = Integer.parseInt(map.get("cycle").toString());
       //DetectionPeriodEntry.Sec4Backlight=Integer.parseInt(map.get("backlight").toString());
       //this.signal.setDetectionPeriod(DetectionPeriodEntry);
       rtnmap.put("success", "ok");
       WriteCommunicationLog(this.signal.getIP() + "检测器设置");
     } else {
       rtnmap.put("success", "");
     }
 
     this.resultObj = new JSONObject(rtnmap);
     setResultObj(this.resultObj);
 
     return "connect";
   }
 
   public String ReadTemperature()
     throws Exception
   {
     int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
     Connect(Integer.valueOf(id));
 
     Map rtnmap = new HashMap();
     int[] ret = new int[2];
     String ntype = "0";
     String etype = "0";
     String stype = "0";
     String wtype = "0";
 
     String ntypetemp = "";
     String etypetemp = "";
     String stypetemp = "";
     String wtypetemp = "";
 
     rtnmap.put("hightemperature", Integer.valueOf(ret[0]));
     rtnmap.put("lowtemperature", Integer.valueOf(ret[1]));
     rtnmap.put("ntype", ntype);
     rtnmap.put("etype", etype);
     rtnmap.put("stype", stype);
     rtnmap.put("wtype", wtype);
     rtnmap.put("ntypetemp", ntypetemp);
     rtnmap.put("etypetemp", etypetemp);
     rtnmap.put("stypetemp", stypetemp);
     rtnmap.put("wtypetemp", wtypetemp);
 
     rtnmap.put("success", "ok");
     this.resultObj = new JSONObject(rtnmap);
     setResultObj(this.resultObj);
 
     return "connect";
   }
 
   public String WriteTemperature()
     throws Exception
   {
			/* 2557 */int id = Integer.valueOf(ServletActionContext.getRequest()
					.getParameter("SIGID"));
			Connect(id);
	
			resultObj = JSONObject.parseObject(getJsonObjects());
			Map map = new HashMap();
			for (Iterator iter = resultObj.keySet().iterator(); iter.hasNext();) {
				String key = (String) iter.next();
				map.put(key, resultObj.get(key));
			}
			// Integer FanTemperature =
			// Integer.valueOf((map.get("hightemperature").toString().equals("")?"0":map.get("hightemperature").toString()));
			// Integer HeaterTemperature =
			// Integer.valueOf((map.get("lowtemperature").toString().equals("")?"0":map.get("lowtemperature").toString()));
			Integer ntypetemp = Integer.valueOf((map.get("ntypetemp").toString()
					.equals("") ? "0" : map.get("ntypetemp").toString()));
			Integer etypetemp = Integer.valueOf((map.get("etypetemp").toString()
					.equals("") ? "0" : map.get("etypetemp").toString()));
			Integer stypetemp = Integer.valueOf((map.get("stypetemp").toString()
					.equals("") ? "0" : map.get("stypetemp").toString()));
			Integer wtypetemp = Integer.valueOf((map.get("wtypetemp").toString()
					.equals("") ? "0" : map.get("wtypetemp").toString()));
			int ntype = Integer.valueOf(map.get("ntype").toString());
			int etype = Integer.valueOf(map.get("etype").toString());
			int stype = Integer.valueOf(map.get("stype").toString());
			int wtype = Integer.valueOf(map.get("wtype").toString());
	
			Map rtnmap = new HashMap();
	
			ownFanAndHeaterQueryAndConfigEntry Entry = new ownFanAndHeaterQueryAndConfigEntry();
			Entry.OutputBoardNorth = OutputBoardType.IndexOf(ntype);
			Entry.OutputBoardEast = OutputBoardType.IndexOf(etype);
			Entry.OutputBoardSouth = OutputBoardType.IndexOf(stype);
			Entry.OutputBoardWest = OutputBoardType.IndexOf(wtype);
			switch (Entry.OutputBoardNorth) {
			case NoEquipment:
				Entry.OutputBoardTemperatureNorth = 0;
				break;
			case Fan:
				Entry.OutputBoardTemperatureNorth = ntypetemp;
				break;
			case Heater:
				Entry.OutputBoardTemperatureNorth = ntypetemp;
				break;
			}
			switch (Entry.OutputBoardEast) {
			case NoEquipment:
				Entry.OutputBoardTemperatureEast = 0;
				break;
			case Fan:
				Entry.OutputBoardTemperatureEast = etypetemp;
				break;
			case Heater:
				Entry.OutputBoardTemperatureEast = etypetemp;
				break;
			}
			switch (Entry.OutputBoardSouth) {
			case NoEquipment:
				Entry.OutputBoardTemperatureSouth = 0;
				break;
			case Fan:
				Entry.OutputBoardTemperatureSouth = stypetemp;
				break;
			case Heater:
				Entry.OutputBoardTemperatureSouth = stypetemp;
				break;
			}
			switch (Entry.OutputBoardWest) {
			case NoEquipment:
				Entry.OutputBoardTemperatureWest = 0;
				break;
			case Fan:
				Entry.OutputBoardTemperatureWest = wtypetemp;
				break;
			case Heater:
				Entry.OutputBoardTemperatureWest = wtypetemp;
				break;
			}
	
			/*
			 * ownFanAndHeaterQueryAndConfigSetAnswer rtn =
			 * signal.setFanAndHeaterQueryAndConfigSetAnswer(Entry);
			 * 
			 * //ownFanAndHeaterQueryAndConfigSetAnswer rtn =
			 * signal.setFanAndHeaterQueryAndConfigSetAnswer(FanTemperature,
			 * HeaterTemperature); if (rtn.getSucceed()){ rtnmap.put("success",
			 * "ok"); WriteCommunicationLog(signal.getIP() + "温控设置" ); }else{
			 * rtnmap.put("success", ""); }
			 */
			resultObj = new JSONObject(rtnmap);
			setResultObj(resultObj);
	
			return "connect";
   }
	/*
	 * 2.55.1.	查询手机报警设置
	 */
   @SuppressWarnings("unchecked")
	public String ReadMobilePhoneAlarm() throws Exception {
		//int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID"));
		//Connect(id);
	     int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
	     Connect(Integer.valueOf(id));
		int mobilePhoneNo = Integer.valueOf(ServletActionContext.getRequest().getParameter("MobilePhoneNo"));	
		//Connect(ip);
		Map rtnmap = new HashMap();
		ownMobilePhoneAlarmEntry  rtn = signal.getMobilePhoneAlarm(mobilePhoneNo);
		ArrayList<Map<String, String>> al = new ArrayList();
		if (rtn.getSucceed()){
			try {
				for (int i = 0; i < rtn.MobilePhoneItems.size(); i++) {
					Map m = new HashMap();
					m.put("MobilePhoneNo",rtn.MobilePhoneItems.get(i).MobilePhoneNo);
					m.put("phaseno",rtn.MobilePhoneItems.get(i).MobilePhoneNumber);
					al.add(m);
				}
				rtnmap.put("success", "ok");
			} catch (Exception e) {
				rtnmap.put("success", "");
			}
		}else{
			rtnmap.put("success", "");
		}	
		rtnmap.put("total", al.size());
		rtnmap.put("rows", al);
	
		
		resultObj=new JSONObject(rtnmap); 
		System.out.println(resultObj);
		setResultObj(resultObj);
		
		return "connect";
	}
	
	/***
	 * 2.55.4.设置手机报警
     * @return 
     * @throws java.lang.Exception 
	 */
	@SuppressWarnings("unchecked")
	public String WriteMobilePhoneAlarm() throws Exception {
		//int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID"));
		//Connect(id);
	     int id = Integer.parseInt(ServletActionContext.getRequest().getParameter("SIGID"));
	     Connect(id);
		String phoneNo = ServletActionContext.getRequest().getParameter("phoneNo");
		String phoneNumber = ServletActionContext.getRequest().getParameter("phoneNumber");
		ownMobilePhoneAlarmEntry entry=new ownMobilePhoneAlarmEntry();
                ownMobilePhoneAlarmEntry.MobilePhoneItemEntry item=entry.NewItem();
                item.MobilePhoneNo=Integer.valueOf(phoneNo);
                item.MobilePhoneNumber=phoneNumber;
                entry.MobilePhoneItems.add(item);
                ownMobilePhoneAlarmSetAnswer rtn=signal.setMobilePhoneAlarm(entry);
                Map rtnmap = new HashMap();
                int rst=rtn.getSucceedResult();
                if(rtn.getSucceed() && rst==0){
                        rtnmap.put("success", "ok");
                } else {
                        if(rst==2){
                                ownMobilePhoneAlarmEntry.MobilePhoneItemEntry item2=entry.NewItem();
                                item2.MobilePhoneNo=0;
                                item2.MobilePhoneNumber=phoneNumber;
                                entry.MobilePhoneItems.set(0, item2);
                                ownMobilePhoneAlarmSetAnswer rtn2=signal.setMobilePhoneAlarm(entry);
                                rst=rtn2.getSucceedResult();
                                if(rtn.getSucceed() && rst==0){
                                        rtnmap.put("success", "ok");
                                }
                                else rtnmap.put("success", "");
                        } 
                        else rtnmap.put("success", "");
                        if(rst==0);
                        else if(rst==1){
                                rtnmap.put("error", "长度有误");
                        } else if(rst==2) {
                                rtnmap.put("error", "编号错误");
                        } else if(rst==3) {
                                rtnmap.put("error", "超过最大编号");
                        } else {
                                rtnmap.put("error", "未知错误");
                        }
                }

//		Map rtnmap = new HashMap();
//		ownMobilePhoneAlarmEntry  rtns = signal.getMobilePhoneAlarm(0);
//		if (rtns.getSucceed()) {
//			ownMobilePhoneAlarmEntry entry = new ownMobilePhoneAlarmEntry();
//			ownMobilePhoneAlarmEntry.MobilePhoneItemEntry item = entry.NewItem();
//			if(rtns.MobilePhoneItems.size()>=Integer.valueOf(phoneNo)){item.MobilePhoneNo = Integer.valueOf(phoneNo);}
//			else
//			{
//				item.MobilePhoneNo = 0;
//			}
//			item.MobilePhoneNumber = phoneNumber;
//			entry.MobilePhoneItems.add(item);
//			ownMobilePhoneAlarmSetAnswer rtn = signal.setMobilePhoneAlarm(entry);
//			if (rtn.getSucceed()) {
//				rtnmap.put("success", "ok");
//			} else {
//				rtnmap.put("success", "");
//			}
//		}else
//		{
//			rtnmap.put("success", "");
//		}
		resultObj=new JSONObject(rtnmap); 
		System.out.println(resultObj);
		setResultObj(resultObj);
		
		return "connect";
	}
	
	/***
	 * 2.55.6.删除手机报警
     * @return 
     * @throws java.lang.Exception
	 */
	@SuppressWarnings("unchecked")
	public String DeleteMobilePhoneAlarm() throws Exception {
		//int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID"));
		//Connect(id);
	     int id = Integer.parseInt(ServletActionContext.getRequest().getParameter("SIGID"));
	     Connect(id);
		int phoneNo = Integer.valueOf(ServletActionContext.getRequest().getParameter("phoneNo"));
		//System.out.println(ip+":"+phoneNo);
		//Connect(ip);
		Map rtnmap = new HashMap();
		//ownMobilePhoneAlarmEntry  rtns = signal.getMobilePhoneAlarm(0);
		ownMobilePhoneAlarmSetAnswer rtn = signal.deleteMobilePhoneAlarm(phoneNo);
		if (rtn.getSucceed()){				
			rtnmap.put("success", "ok");
		}else{
			rtnmap.put("success", "");
		}	

		resultObj=new JSONObject(rtnmap); 
		System.out.println(resultObj);
		setResultObj(resultObj);
		
		return "connect";
	} 
   public String ReadVMS()
     throws Exception
   {
     int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
     Connect(Integer.valueOf(id));
     this.resultObj = JSONObject.parseObject(getJsonObjects());
     Map map = new HashMap();
     for (Iterator iter = this.resultObj.keySet().iterator(); iter.hasNext(); ) {
       String key = (String)iter.next();
       map.put(key, this.resultObj.get(key));
     }
 
     JSONArray array = JSONArray.parseArray(map.get("vms").toString());
     List list = new ArrayList();
     for (Iterator iter = array.iterator(); iter.hasNext(); ) {
       JSONObject jsonObject = (JSONObject)iter.next();
       list.add(JSON.parseObject(jsonObject.toString(), Signalvmscontent.class));
     }
 
     ArrayList al = new ArrayList();
     Map rtnmap = new HashMap();
     for (int i = 0; i < list.size(); i++) {
       Map m = new HashMap();
       String vmsinfo = GetVMS(i + 1);
       if (vmsinfo.equals("")) {
         m.put("itemid", Long.valueOf(((Signalvmscontent)list.get(i)).getItemid()));
         m.put("code", ((Signalvmscontent)list.get(i)).getCode() == null ? "" : ((Signalvmscontent)list.get(i)).getCode());
         m.put("content", "");
         m.put("available", "");
       }
       else {
         m.put("itemid", Long.valueOf(((Signalvmscontent)list.get(i)).getItemid()));
         m.put("code", ((Signalvmscontent)list.get(i)).getCode() == null ? "" : ((Signalvmscontent)list.get(i)).getCode());
         m.put("content", vmsinfo);
         m.put("available", "1");
       }
       al.add(m);
     }
 
     rtnmap.put("total", Integer.valueOf(al.size()));
     rtnmap.put("rows", al);
 
     rtnmap.put("success", "ok");
 
     this.resultObj = new JSONObject(rtnmap);
     setResultObj(this.resultObj);
 
     return "connect";
   }
 
   private String GetVMS(int no)
   {
     ownInductionInfoEntry rtn = this.signal.getInductionInfo(no);
     if (rtn.getSucceed()) {
             if(rtn.InductionInfoNo==no)
                return rtn.strInfo;
             //return "";
     } else if(rtn.getSucceedResult()==2){
             return "nodata";
     }
     return "false";
   }
 
   public String WriteVMS() throws Exception
   {
     int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
     Connect(Integer.valueOf(id));
     this.resultObj = JSONObject.parseObject(getJsonObjects());
     System.out.println(this.resultObj);
     Map map = new HashMap();
     for (Iterator iter = this.resultObj.keySet().iterator(); iter.hasNext(); ) {
       String key = (String)iter.next();
       map.put(key, this.resultObj.get(key));
     }
 
     JSONArray array = JSONArray.parseArray(map.get("vms").toString());
     List list = new ArrayList();
     Integer no = Integer.valueOf(1);
     for (Iterator iter = array.iterator(); iter.hasNext(); ) {
       JSONObject jsonObject = (JSONObject)iter.next();
       if ((!jsonObject.getString("content").equals("")) && 
         (jsonObject.getString("available").equals("1"))) {
         ownInductionInfoEntry InductionInfo = new ownInductionInfoEntry(new byte[] { 4 });
         if ((GetVMS(no.intValue()) == null) || (GetVMS(no.intValue()).equals("")))
           InductionInfo.InductionInfoNo = 0;
         else {
           InductionInfo.InductionInfoNo = no.intValue();
         }
         InductionInfo.strInfo = jsonObject.getString("content");
         InductionInfo.InductionInfoLength = jsonObject.getString("content").toString().length();
 
         this.signal.setInductionInfo(InductionInfo);
       }
       else {
         this.signal.deleteInductionInfo(no.intValue());
       }
       no = Integer.valueOf(no.intValue() + 1);
     }
 
     Map rtnmap = new HashMap();
     rtnmap.put("success", "ok");
 
     this.resultObj = new JSONObject(rtnmap);
     setResultObj(this.resultObj);
 
     return "connect";
   }
 
   public String ReadSignal() throws Exception
   {
     this.resultObj = JSONObject.parseObject(getJsonObjects());
     Map map = new HashMap();
     for (Iterator iter = this.resultObj.keySet().iterator(); iter.hasNext(); ) {
       String key = (String)iter.next();
       map.put(key, this.resultObj.get(key));
     }
     Map rtnmap = new HashMap();
     if(map.get("port")!=null) {
    	 
    	 int port = Integer.parseInt(map.get("port").toString());
    	 if(port == 8126)ConnectSignal(map.get("ip").toString(), port);
    	 else ConnectSignal(map.get("ip").toString(), this.port);
    	 System.out.println("********************get Port="+port);
     }else {
    	 ConnectSignal(map.get("ip").toString(), this.port);
     }
     
     ownDeviceInformationEntry rtn = this.signal.getDeviceInformationEntry();
     String code = "";
     String mac = "";
     if (rtn.getSucceed()) {
       code = rtn.signalDeviceNumber;

       rtnmap.put("success", "ok");
     } else {
       rtnmap.put("success", "");
     }
 
     rtnmap.put("code", code);
     rtnmap.put("mac", mac);
     rtnmap.put("portno", port);
     this.resultObj = new JSONObject(rtnmap);
     setResultObj(this.resultObj);
     System.out.println(this.resultObj);
     return "connect";
   }
 
   public String WriteSignal() throws Exception
   {
     int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
     Connect(Integer.valueOf(id));
     Map map = new HashMap();
 
     Map rtnmap = new HashMap();
 
     ownDeviceInformationEntry DeviceInformationEntry = new ownDeviceInformationEntry();
     DeviceInformationEntry.signalDeviceNumber = ServletActionContext.getRequest().getParameter("code");
     
     ownDeviceInformationSetAnswer rtn = this.signal.setDeviceInformationSetAnswer(DeviceInformationEntry);
     if (rtn.getSucceed()) {
       WriteCommunicationLog(this.signal.getIP() + "信号机MAC设置");
       rtnmap.put("success", "ok");
     } else {
       rtnmap.put("success", "");
     }
 
     this.resultObj = new JSONObject(rtnmap);
     setResultObj(this.resultObj);
 
     return "connect";
   }
 
   public String ReadConflictRules()
     throws Exception
   {
     int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
     Connect(Integer.valueOf(id));
 
     Map rtnmap = new HashMap();
     ArrayList al = new ArrayList();
     ownConflictRulesEntry rtn = this.signal.getConflictRules();
     if (rtn.getSucceed())
     {
       List arrlist = new SignallightsService().FindBySingalId(Integer.valueOf(id));
 
       for (int i = 0; i < rtn.ConflicRules.size(); i++)
       {
         String mDirection = "1";
         mDirection = ((ownConflictRulesEntry.ConflicRule)rtn.ConflicRules.get(i)).MasterDirection == ownConflictRulesEntry.Direction.North ? "1" : mDirection;
         mDirection = ((ownConflictRulesEntry.ConflicRule)rtn.ConflicRules.get(i)).MasterDirection == ownConflictRulesEntry.Direction.East ? "4" : mDirection;
         mDirection = ((ownConflictRulesEntry.ConflicRule)rtn.ConflicRules.get(i)).MasterDirection == ownConflictRulesEntry.Direction.South ? "7" : mDirection;
         mDirection = ((ownConflictRulesEntry.ConflicRule)rtn.ConflicRules.get(i)).MasterDirection == ownConflictRulesEntry.Direction.West ? "A" : mDirection;
 
         String vDirection = "1";
         vDirection = ((ownConflictRulesEntry.ConflicRule)rtn.ConflicRules.get(i)).ValidDirection == ownConflictRulesEntry.Direction.North ? "1" : vDirection;
         vDirection = ((ownConflictRulesEntry.ConflicRule)rtn.ConflicRules.get(i)).ValidDirection == ownConflictRulesEntry.Direction.East ? "4" : vDirection;
         vDirection = ((ownConflictRulesEntry.ConflicRule)rtn.ConflicRules.get(i)).ValidDirection == ownConflictRulesEntry.Direction.South ? "7" : vDirection;
         vDirection = ((ownConflictRulesEntry.ConflicRule)rtn.ConflicRules.get(i)).ValidDirection == ownConflictRulesEntry.Direction.West ? "A" : vDirection;
 
         Integer mlane = Integer.valueOf(((ownConflictRulesEntry.ConflicRule)rtn.ConflicRules.get(i)).MasterLight.getIndex());
         Integer vlane = Integer.valueOf(((ownConflictRulesEntry.ConflicRule)rtn.ConflicRules.get(i)).ValidLight.getIndex());
         String mlaneno = "";
         String vlaneno = "";
 
         mlaneno = mDirection.equals("1") ? String.valueOf(mlane.intValue()+1) : mlaneno;//((Signallights)arrlist.get(mlane.intValue())).getLights()
         mlaneno = mDirection.equals("4") ? String.valueOf(mlane.intValue()+9) : mlaneno;//((Signallights)arrlist.get(mlane.intValue() + 8)).getLights()
         mlaneno = mDirection.equals("7") ? String.valueOf(mlane.intValue()+17) : mlaneno;//((Signallights)arrlist.get(mlane.intValue() + 16)).getLights()
         mlaneno = mDirection.equals("A") ? String.valueOf(mlane.intValue()+25) : mlaneno;//((Signallights)arrlist.get(mlane.intValue() + 24)).getLights()
 
         vlaneno = vDirection.equals("1") ? String.valueOf(vlane.intValue()+1) : vlaneno;//((Signallights)arrlist.get(vlane.intValue())).getLights()
         vlaneno = vDirection.equals("4") ? String.valueOf(vlane.intValue()+9) : vlaneno;//((Signallights)arrlist.get(vlane.intValue() + 8)).getLights()
         vlaneno = vDirection.equals("7") ? String.valueOf(vlane.intValue()+17) : vlaneno;//((Signallights)arrlist.get(vlane.intValue() + 16)).getLights()
         vlaneno = vDirection.equals("A") ? String.valueOf(vlane.intValue()+25) : vlaneno;//((Signallights)arrlist.get(vlane.intValue() + 24)).getLights()
 
         Map m = new HashMap();
         m.put("itemid", "''");
         m.put("lights", mlaneno == null ? "" : mlaneno);
         m.put("direction", mDirection == null ? "" : mDirection);
         m.put("validlights", vlaneno == null ? "" : vlaneno);
         m.put("validdirection", vDirection == null ? "" : vDirection);
 
         m.put("haswrite", "1");
 
         al.add(m);
       }
 
       rtnmap.put("success", "ok");
     }
     else {
       rtnmap.put("success", "");
     }
 
     rtnmap.put("total", Integer.valueOf(rtn.ConflicRules.size()));
     rtnmap.put("rows", al);
 
     this.resultObj = new JSONObject(rtnmap);
     setResultObj(this.resultObj);
 
     return "connect";
   }
 
   public String WriteConflictRules()
     throws Exception
   {
     int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
     Connect(Integer.valueOf(id));
 
     Map rtnmap = new HashMap();
     ownConflictRulesEntry ConflictRulesEntry = new ownConflictRulesEntry(new byte[] { 4 });
     this.resultObj = JSONObject.parseObject(getJsonObjects());
     Map map = new HashMap();
     for (Iterator iter = this.resultObj.keySet().iterator(); iter.hasNext(); ) {
       String key = (String)iter.next();
       map.put(key, this.resultObj.get(key));
     }
 
     JSONArray array = JSONArray.parseArray(map.get("signallithts").toString());
 
     List list = new ArrayList();
     for (Iterator iter = array.iterator(); iter.hasNext(); ) {
       JSONObject jsonObject = (JSONObject)iter.next();
 
       ownConflictRulesEntry.ConflicRule e = ConflictRulesEntry.NewConflicRule();
 
       ownConflictRulesEntry.Direction mdirection = ownConflictRulesEntry.Direction.North;
       mdirection = jsonObject.getString("direction").equals("1") ? ownConflictRulesEntry.Direction.North : mdirection;
       mdirection = jsonObject.getString("direction").equals("4") ? ownConflictRulesEntry.Direction.East : mdirection;
       mdirection = jsonObject.getString("direction").equals("7") ? ownConflictRulesEntry.Direction.South : mdirection;
       mdirection = jsonObject.getString("direction").equals("A") ? ownConflictRulesEntry.Direction.West : mdirection;
 
       ownConflictRulesEntry.Direction vdirection = ownConflictRulesEntry.Direction.North;
       vdirection = jsonObject.getString("validdirection").equals("1") ? ownConflictRulesEntry.Direction.North : vdirection;
       vdirection = jsonObject.getString("validdirection").equals("4") ? ownConflictRulesEntry.Direction.East : vdirection;
       vdirection = jsonObject.getString("validdirection").equals("7") ? ownConflictRulesEntry.Direction.South : vdirection;
       vdirection = jsonObject.getString("validdirection").equals("A") ? ownConflictRulesEntry.Direction.West : vdirection;
 
       ownConflictRulesEntry.Lanes mlane = ownConflictRulesEntry.Lanes.LaneOne;
       mlane = mdirection == ownConflictRulesEntry.Direction.North ? ownConflictRulesEntry.Lanes.IndexOf(jsonObject.getInteger("lightno") - 1) : mlane;
       mlane = mdirection == ownConflictRulesEntry.Direction.East ? ownConflictRulesEntry.Lanes.IndexOf(jsonObject.getInteger("lightno") - 9) : mlane;
       mlane = mdirection == ownConflictRulesEntry.Direction.South ? ownConflictRulesEntry.Lanes.IndexOf(jsonObject.getInteger("lightno") - 17) : mlane;
       mlane = mdirection == ownConflictRulesEntry.Direction.West ? ownConflictRulesEntry.Lanes.IndexOf(jsonObject.getInteger("lightno") - 25) : mlane;
 
       ownConflictRulesEntry.Lanes vlane = ownConflictRulesEntry.Lanes.LaneOne;
       vlane = vdirection == ownConflictRulesEntry.Direction.North ? ownConflictRulesEntry.Lanes.IndexOf(jsonObject.getInteger("vlightno") - 1) : vlane;
       vlane = vdirection == ownConflictRulesEntry.Direction.East ? ownConflictRulesEntry.Lanes.IndexOf(jsonObject.getInteger("vlightno") - 9) : vlane;
       vlane = vdirection == ownConflictRulesEntry.Direction.South ? ownConflictRulesEntry.Lanes.IndexOf(jsonObject.getInteger("vlightno") - 17) : vlane;
       vlane = vdirection == ownConflictRulesEntry.Direction.West ? ownConflictRulesEntry.Lanes.IndexOf(jsonObject.getInteger("vlightno") - 25) : vlane;
 
       e.MasterDirection = mdirection;
       e.ValidDirection = vdirection;
       e.MasterLight = mlane;
       e.ValidLight = vlane;
 
       ConflictRulesEntry.ConflicRules.add(e);
     }
 
     ownConflictRulesSetAnswer rtn = this.signal.setConflictRules(ConflictRulesEntry);
     if (rtn.getSucceed()) {
       rtnmap.put("success", "ok");
       WriteCommunicationLog(this.signal.getIP() + "信号机绿冲突设置");
     } else {
       rtnmap.put("success", "");
     }
 
     this.resultObj = new JSONObject(rtnmap);
     setResultObj(this.resultObj);
 
     return "connect";
   }
 
   public String NewSignalWriteConflictRules(int id)
     throws Exception
   {
     String ErrorMsg = "";
     ownConflictRulesEntry ConflictRulesEntry = new ownConflictRulesEntry(new byte[] { 4 });
 
     List list = new SignallightsruleService().FindBySingalId(Integer.valueOf(id));
     for (Iterator iter = list.iterator(); iter.hasNext(); ) {
       Signallightsrule jsonObject = (Signallightsrule)iter.next();
 
       ownConflictRulesEntry.ConflicRule e = ConflictRulesEntry.NewConflicRule();
 
       ownConflictRulesEntry.Direction mdirection = ownConflictRulesEntry.Direction.North;
       mdirection = jsonObject.getDirection().equals("1") ? ownConflictRulesEntry.Direction.North : mdirection;
       mdirection = jsonObject.getDirection().equals("4") ? ownConflictRulesEntry.Direction.East : mdirection;
       mdirection = jsonObject.getDirection().equals("7") ? ownConflictRulesEntry.Direction.South : mdirection;
       mdirection = jsonObject.getDirection().equals("A") ? ownConflictRulesEntry.Direction.West : mdirection;
 
       ownConflictRulesEntry.Direction vdirection = ownConflictRulesEntry.Direction.North;
       vdirection = jsonObject.getValiddirection().equals("1") ? ownConflictRulesEntry.Direction.North : vdirection;
       vdirection = jsonObject.getValiddirection().equals("4") ? ownConflictRulesEntry.Direction.East : vdirection;
       vdirection = jsonObject.getValiddirection().equals("7") ? ownConflictRulesEntry.Direction.South : vdirection;
       vdirection = jsonObject.getValiddirection().equals("A") ? ownConflictRulesEntry.Direction.West : vdirection;
 
       ownConflictRulesEntry.Lanes mlane = ownConflictRulesEntry.Lanes.LaneOne;
       mlane = mdirection == ownConflictRulesEntry.Direction.North ? ownConflictRulesEntry.Lanes.IndexOf(jsonObject.getLightno().intValue() - 1) : mlane;
       mlane = mdirection == ownConflictRulesEntry.Direction.East ? ownConflictRulesEntry.Lanes.IndexOf(jsonObject.getLightno().intValue() - 9) : mlane;
       mlane = mdirection == ownConflictRulesEntry.Direction.South ? ownConflictRulesEntry.Lanes.IndexOf(jsonObject.getLightno().intValue() - 17) : mlane;
       mlane = mdirection == ownConflictRulesEntry.Direction.West ? ownConflictRulesEntry.Lanes.IndexOf(jsonObject.getLightno().intValue() - 25) : mlane;
 
       ownConflictRulesEntry.Lanes vlane = ownConflictRulesEntry.Lanes.LaneOne;
       vlane = vdirection == ownConflictRulesEntry.Direction.North ? ownConflictRulesEntry.Lanes.IndexOf(jsonObject.getVlightno().intValue() - 1) : vlane;
       vlane = vdirection == ownConflictRulesEntry.Direction.East ? ownConflictRulesEntry.Lanes.IndexOf(jsonObject.getVlightno().intValue() - 9) : vlane;
       vlane = vdirection == ownConflictRulesEntry.Direction.South ? ownConflictRulesEntry.Lanes.IndexOf(jsonObject.getVlightno().intValue() - 17) : vlane;
       vlane = vdirection == ownConflictRulesEntry.Direction.West ? ownConflictRulesEntry.Lanes.IndexOf(jsonObject.getVlightno().intValue() - 25) : vlane;
 
       e.MasterDirection = mdirection;
       e.ValidDirection = vdirection;
       e.MasterLight = mlane;
       e.ValidLight = vlane;
 
       ConflictRulesEntry.ConflicRules.add(e);
     }
 
     ownConflictRulesSetAnswer rtn = this.signal.setConflictRules(ConflictRulesEntry);
     if (!rtn.getSucceed())
     {
       ErrorMsg = "新建信号机下发冲突规则失败！";
     }
 
     return ErrorMsg;
   }
 
   public String ReadSignalReadConflictRules(int id)
     throws Exception
   {
     String ErrorMsg = "";
     try {
       List al = new ArrayList();
       ownConflictRulesEntry rtn = this.signal.getConflictRules();
       if (rtn.getSucceed()) {
         List arrlist = new SignallightsService().FindBySingalId(Integer.valueOf(id));
 
         for (int i = 0; i < rtn.ConflicRules.size(); i++)
         {
           String mDirection = "1";
           mDirection = ((ownConflictRulesEntry.ConflicRule)rtn.ConflicRules.get(i)).MasterDirection == ownConflictRulesEntry.Direction.North ? "1" : mDirection;
           mDirection = ((ownConflictRulesEntry.ConflicRule)rtn.ConflicRules.get(i)).MasterDirection == ownConflictRulesEntry.Direction.East ? "4" : mDirection;
           mDirection = ((ownConflictRulesEntry.ConflicRule)rtn.ConflicRules.get(i)).MasterDirection == ownConflictRulesEntry.Direction.South ? "7" : mDirection;
           mDirection = ((ownConflictRulesEntry.ConflicRule)rtn.ConflicRules.get(i)).MasterDirection == ownConflictRulesEntry.Direction.West ? "A" : mDirection;
 
           String vDirection = "1";
           vDirection = ((ownConflictRulesEntry.ConflicRule)rtn.ConflicRules.get(i)).ValidDirection == ownConflictRulesEntry.Direction.North ? "1" : vDirection;
           vDirection = ((ownConflictRulesEntry.ConflicRule)rtn.ConflicRules.get(i)).ValidDirection == ownConflictRulesEntry.Direction.East ? "4" : vDirection;
           vDirection = ((ownConflictRulesEntry.ConflicRule)rtn.ConflicRules.get(i)).ValidDirection == ownConflictRulesEntry.Direction.South ? "7" : vDirection;
           vDirection = ((ownConflictRulesEntry.ConflicRule)rtn.ConflicRules.get(i)).ValidDirection == ownConflictRulesEntry.Direction.West ? "A" : vDirection;
 
           Integer mlane = Integer.valueOf(((ownConflictRulesEntry.ConflicRule)rtn.ConflicRules.get(i)).MasterLight.getIndex());
           Integer vlane = Integer.valueOf(((ownConflictRulesEntry.ConflicRule)rtn.ConflicRules.get(i)).ValidLight.getIndex());
           String mlaneno = "";
           String vlaneno = "";
 
           mlaneno = mDirection.equals("1") ? ((Signallights)arrlist.get(mlane.intValue())).getLights() : mlaneno;
           mlaneno = mDirection.equals("4") ? ((Signallights)arrlist.get(mlane.intValue() + 8)).getLights() : mlaneno;
           mlaneno = mDirection.equals("7") ? ((Signallights)arrlist.get(mlane.intValue() + 16)).getLights() : mlaneno;
           mlaneno = mDirection.equals("A") ? ((Signallights)arrlist.get(mlane.intValue() + 24)).getLights() : mlaneno;
 
           vlaneno = vDirection.equals("1") ? ((Signallights)arrlist.get(vlane.intValue())).getLights() : vlaneno;
           vlaneno = vDirection.equals("4") ? ((Signallights)arrlist.get(vlane.intValue() + 8)).getLights() : vlaneno;
           vlaneno = vDirection.equals("7") ? ((Signallights)arrlist.get(vlane.intValue() + 16)).getLights() : vlaneno;
           vlaneno = vDirection.equals("A") ? ((Signallights)arrlist.get(vlane.intValue() + 24)).getLights() : vlaneno;
 
           mlane = Integer.valueOf(vDirection.equals("1") ? mlane.intValue() + 1 : mlane.intValue());
           mlane = Integer.valueOf(vDirection.equals("4") ? mlane.intValue() + 8 + 1 : mlane.intValue());
           mlane = Integer.valueOf(vDirection.equals("7") ? mlane.intValue() + 16 + 1 : mlane.intValue());
           mlane = Integer.valueOf(vDirection.equals("A") ? mlane.intValue() + 24 + 1 : mlane.intValue());
 
           vlane = Integer.valueOf(vDirection.equals("1") ? vlane.intValue() + 1 : vlane.intValue());
           vlane = Integer.valueOf(vDirection.equals("4") ? vlane.intValue() + 8 + 1 : vlane.intValue());
           vlane = Integer.valueOf(vDirection.equals("7") ? vlane.intValue() + 16 + 1 : vlane.intValue());
           vlane = Integer.valueOf(vDirection.equals("A") ? vlane.intValue() + 24 + 1 : vlane.intValue());
 
           Signallightsrule m = new Signallightsrule();
           m.setSignal(((Signallights)arrlist.get(0)).getSignal());
           m.setHaswrite("0");
           m.setDirection(mDirection);
           m.setLights(mlaneno);
           m.setLightno(mlane);
           m.setValiddirection(vDirection);
           m.setValidlights(vlaneno);
           m.setVlightno(vlane);
           al.add(m);
         }
 
         new SignallightsruleService().Clear(Integer.valueOf(id));
         new SignallightsruleService().Set(al);
       }
       else {
         ErrorMsg = "读取冲突规则表失败！";
       }
     } catch (Exception re) {
       ErrorMsg = "读取冲突规则表失败！" + re.getMessage();
       throw re;
     }
 
     return ErrorMsg;
   }
 
   public String ReadPrephases() throws Exception
   {
     int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
     Connect(Integer.valueOf(id));
     System.out.println("ReadPrephases from sigid = "+id);
     this.resultObj = JSONObject.parseObject(getJsonObjects());
     Map map = new HashMap();
     for (Iterator iter = this.resultObj.keySet().iterator(); iter.hasNext(); ) {
       String key = (String)iter.next();
       map.put(key, this.resultObj.get(key));
       System.out.println("ReadPrephases key = "+key+" value = "+this.resultObj.get(key));
     }
 
     JSONArray array = JSONArray.parseArray(map.get("signallithts").toString());
     List list = new ArrayList();
     for (Iterator iter = array.iterator(); iter.hasNext(); ) {
       JSONObject jsonObject = (JSONObject)iter.next();
       list.add(JSON.parseObject(jsonObject.toString(), Signalphase.class));
     }

     List lightlist = new SignallightsService().FindBySingalId(Integer.valueOf(id));
     Map rtnmap = new HashMap();
     System.out.println("ReadPrephases ready read ");
     ownPresetGreenLightPhaseEntry rtn = this.signal.getPresetGreenLightPhase(0, new int[0]);
     System.out.printf("ReadPrephases result = %02X \r\n", rtn.getSucceedResult());
     if (rtn.getSucceed()) {
    	 System.out.println("ReadPrephases read ok ");
       for (int i = 0; i < rtn.PhaseCount(); i++) {
         if (i < list.size()) {
           ((Signalphase)list.get(i)).setPhaseno(Short.valueOf(String.valueOf(((ownPresetGreenLightPhaseEntry.ownPresetGreenLightPhase)rtn.PresetPhase.get(i)).PhaseNo)));
           ((Signalphase)list.get(i)).setAvailable("1");
           String nlight = "";
           nlight = nlight + (((ownPresetGreenLightPhaseEntry.ownPresetGreenLightPhase)rtn.PresetPhase.get(i)).NorthOutputStatus.getPassageStatus(1) ? "1" : "0");
           nlight = nlight + (((ownPresetGreenLightPhaseEntry.ownPresetGreenLightPhase)rtn.PresetPhase.get(i)).NorthOutputStatus.getPassageStatus(2) ? "1" : "0");
           nlight = nlight + (((ownPresetGreenLightPhaseEntry.ownPresetGreenLightPhase)rtn.PresetPhase.get(i)).NorthOutputStatus.getPassageStatus(3) ? "1" : "0");
           nlight = nlight + (((ownPresetGreenLightPhaseEntry.ownPresetGreenLightPhase)rtn.PresetPhase.get(i)).NorthOutputStatus.getPassageStatus(4) ? "1" : "0");
           nlight = nlight + (((ownPresetGreenLightPhaseEntry.ownPresetGreenLightPhase)rtn.PresetPhase.get(i)).NorthOutputStatus.getPassageStatus(5) ? "1" : "0");
           nlight = nlight + (((ownPresetGreenLightPhaseEntry.ownPresetGreenLightPhase)rtn.PresetPhase.get(i)).NorthOutputStatus.getPassageStatus(6) ? "1" : "0");
 
           ((Signalphase)list.get(i)).setNlight(Formtstr(TranslatorSignalToDB(nlight, lightlist, "1")));
           String elight = "";
           elight = elight + (((ownPresetGreenLightPhaseEntry.ownPresetGreenLightPhase)rtn.PresetPhase.get(i)).EastOutputStatus.getPassageStatus(1) ? "1" : "0");
           elight = elight + (((ownPresetGreenLightPhaseEntry.ownPresetGreenLightPhase)rtn.PresetPhase.get(i)).EastOutputStatus.getPassageStatus(2) ? "1" : "0");
           elight = elight + (((ownPresetGreenLightPhaseEntry.ownPresetGreenLightPhase)rtn.PresetPhase.get(i)).EastOutputStatus.getPassageStatus(3) ? "1" : "0");
           elight = elight + (((ownPresetGreenLightPhaseEntry.ownPresetGreenLightPhase)rtn.PresetPhase.get(i)).EastOutputStatus.getPassageStatus(4) ? "1" : "0");
           elight = elight + (((ownPresetGreenLightPhaseEntry.ownPresetGreenLightPhase)rtn.PresetPhase.get(i)).EastOutputStatus.getPassageStatus(5) ? "1" : "0");
           elight = elight + (((ownPresetGreenLightPhaseEntry.ownPresetGreenLightPhase)rtn.PresetPhase.get(i)).EastOutputStatus.getPassageStatus(6) ? "1" : "0");
 
           ((Signalphase)list.get(i)).setElight(Formtstr(TranslatorSignalToDB(elight, lightlist, "4")));
           String slight = "";
           slight = slight + (((ownPresetGreenLightPhaseEntry.ownPresetGreenLightPhase)rtn.PresetPhase.get(i)).SouthOutputStatus.getPassageStatus(1) ? "1" : "0");
           slight = slight + (((ownPresetGreenLightPhaseEntry.ownPresetGreenLightPhase)rtn.PresetPhase.get(i)).SouthOutputStatus.getPassageStatus(2) ? "1" : "0");
           slight = slight + (((ownPresetGreenLightPhaseEntry.ownPresetGreenLightPhase)rtn.PresetPhase.get(i)).SouthOutputStatus.getPassageStatus(3) ? "1" : "0");
           slight = slight + (((ownPresetGreenLightPhaseEntry.ownPresetGreenLightPhase)rtn.PresetPhase.get(i)).SouthOutputStatus.getPassageStatus(4) ? "1" : "0");
           slight = slight + (((ownPresetGreenLightPhaseEntry.ownPresetGreenLightPhase)rtn.PresetPhase.get(i)).SouthOutputStatus.getPassageStatus(5) ? "1" : "0");
           slight = slight + (((ownPresetGreenLightPhaseEntry.ownPresetGreenLightPhase)rtn.PresetPhase.get(i)).SouthOutputStatus.getPassageStatus(6) ? "1" : "0");
           ((Signalphase)list.get(i)).setSlight(Formtstr(TranslatorSignalToDB(slight, lightlist, "7")));
 
           String wlight = "";
           wlight = wlight + (((ownPresetGreenLightPhaseEntry.ownPresetGreenLightPhase)rtn.PresetPhase.get(i)).WestOutputStatus.getPassageStatus(1) ? "1" : "0");
           wlight = wlight + (((ownPresetGreenLightPhaseEntry.ownPresetGreenLightPhase)rtn.PresetPhase.get(i)).WestOutputStatus.getPassageStatus(2) ? "1" : "0");
           wlight = wlight + (((ownPresetGreenLightPhaseEntry.ownPresetGreenLightPhase)rtn.PresetPhase.get(i)).WestOutputStatus.getPassageStatus(3) ? "1" : "0");
           wlight = wlight + (((ownPresetGreenLightPhaseEntry.ownPresetGreenLightPhase)rtn.PresetPhase.get(i)).WestOutputStatus.getPassageStatus(4) ? "1" : "0");
           wlight = wlight + (((ownPresetGreenLightPhaseEntry.ownPresetGreenLightPhase)rtn.PresetPhase.get(i)).WestOutputStatus.getPassageStatus(5) ? "1" : "0");
           wlight = wlight + (((ownPresetGreenLightPhaseEntry.ownPresetGreenLightPhase)rtn.PresetPhase.get(i)).WestOutputStatus.getPassageStatus(6) ? "1" : "0");
           ((Signalphase)list.get(i)).setWlight(Formtstr(TranslatorSignalToDB(wlight, lightlist, "A")));
         }
       }
       rtnmap.put("success", "ok");
     } else {
       rtnmap.put("success", "");
     }
 
     ArrayList al = new ArrayList();
     for (int i = 0; i < list.size(); i++) {
       Map m = new HashMap();
       m.put("itemid", Long.valueOf(((Signalphase)list.get(i)).getItemid()));
       m.put("phaseno", ((Signalphase)list.get(i)).getPhaseno() == null ? "" : ((Signalphase)list.get(i)).getPhaseno());
       m.put("phasename", ((Signalphase)list.get(i)).getPhasename() == null ? "" : ((Signalphase)list.get(i)).getPhasename());
       m.put("nlight", ((Signalphase)list.get(i)).getNlight() == null ? "" : ((Signalphase)list.get(i)).getNlight());
       m.put("elight", ((Signalphase)list.get(i)).getElight() == null ? "" : ((Signalphase)list.get(i)).getElight());
       m.put("slight", ((Signalphase)list.get(i)).getSlight() == null ? "" : ((Signalphase)list.get(i)).getSlight());
       m.put("wlight", ((Signalphase)list.get(i)).getWlight() == null ? "" : ((Signalphase)list.get(i)).getWlight());
       m.put("haswrite", ((Signalphase)list.get(i)).getHaswrite() == null ? "" : ((Signalphase)list.get(i)).getHaswrite());
       m.put("available", ((Signalphase)list.get(i)).getAvailable() == null ? "" : ((Signalphase)list.get(i)).getAvailable());
       al.add(m);
     }
     rtnmap.put("total", Integer.valueOf(list.size()));
     rtnmap.put("rows", al);
 
     this.resultObj = new JSONObject(rtnmap);
     System.out.println(this.resultObj);
     setResultObj(this.resultObj);
 
     return "connect";
   }
 
   private String Formtstr(String str)
   {
     String fstr = "000000000000";
     fstr = str + fstr.substring(6, fstr.length());
     return fstr;
   }
 
   public String WritePrephases() throws Exception {
     int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
     Connect(Integer.valueOf(id));
 
     this.resultObj = JSONObject.parseObject(getJsonObjects());
     Map map = new HashMap();
     for (Iterator iter = this.resultObj.keySet().iterator(); iter.hasNext(); ) {
       String key = (String)iter.next();
       map.put(key, this.resultObj.get(key));
     }
 
     JSONArray array = JSONArray.parseArray(map.get("signallithts").toString());
     Integer index = Integer.valueOf(1);
     List lightlist = new SignallightsService().FindBySingalId(Integer.valueOf(id));
     ownPresetGreenLightPhaseEntry PresetGreenLigthPhase = new ownPresetGreenLightPhaseEntry();
 
     ownPresetGreenLightPhaseEntry _CurrentPhase = this.signal.getPresetGreenLightPhase(0, new int[0]);
     for (Iterator iter = array.iterator(); iter.hasNext(); ) {
       JSONObject jsonObject = (JSONObject)iter.next();
       if (jsonObject.getString("available").equals("1")) {
         ownPresetGreenLightPhaseEntry.ownPresetGreenLightPhase e = PresetGreenLigthPhase.NewPhase();
         if (index.intValue() > _CurrentPhase.PhaseCount())
         {
           e.PhaseNo = 0;
         }
         else {
           e.PhaseNo = index.intValue();
         }
 
         String light = TranslatorDBToSignal(jsonObject.getString("nlight"), lightlist, "1");
         if (light != null)
         {
           e.NorthOutputStatus.setPassageStgatus(1, light.substring(0, 1).equals("1"));
           e.NorthOutputStatus.setPassageStgatus(2, light.substring(1, 2).equals("1"));
           e.NorthOutputStatus.setPassageStgatus(3, light.substring(2, 3).equals("1"));
           e.NorthOutputStatus.setPassageStgatus(4, light.substring(3, 4).equals("1"));
           e.NorthOutputStatus.setPassageStgatus(5, light.substring(4, 5).equals("1"));
           e.NorthOutputStatus.setPassageStgatus(6, light.substring(5, 6).equals("1"));
         }
 
         light = TranslatorDBToSignal(jsonObject.getString("elight"), lightlist, "4");
         if (light != null)
         {
           e.EastOutputStatus.setPassageStgatus(1, light.substring(0, 1).equals("1"));
           e.EastOutputStatus.setPassageStgatus(2, light.substring(1, 2).equals("1"));
           e.EastOutputStatus.setPassageStgatus(3, light.substring(2, 3).equals("1"));
           e.EastOutputStatus.setPassageStgatus(4, light.substring(3, 4).equals("1"));
           e.EastOutputStatus.setPassageStgatus(5, light.substring(4, 5).equals("1"));
           e.EastOutputStatus.setPassageStgatus(6, light.substring(5, 6).equals("1"));
         }
 
         light = TranslatorDBToSignal(jsonObject.getString("slight"), lightlist, "7");
         if (light != null)
         {
           e.SouthOutputStatus.setPassageStgatus(1, light.substring(0, 1).equals("1"));
           e.SouthOutputStatus.setPassageStgatus(2, light.substring(1, 2).equals("1"));
           e.SouthOutputStatus.setPassageStgatus(3, light.substring(2, 3).equals("1"));
           e.SouthOutputStatus.setPassageStgatus(4, light.substring(3, 4).equals("1"));
           e.SouthOutputStatus.setPassageStgatus(5, light.substring(4, 5).equals("1"));
           e.SouthOutputStatus.setPassageStgatus(6, light.substring(5, 6).equals("1"));
         }
 
         light = TranslatorDBToSignal(jsonObject.getString("wlight"), lightlist, "A");
         if (light != null)
         {
           e.WestOutputStatus.setPassageStgatus(1, light.substring(0, 1).equals("1"));
           e.WestOutputStatus.setPassageStgatus(2, light.substring(1, 2).equals("1"));
           e.WestOutputStatus.setPassageStgatus(3, light.substring(2, 3).equals("1"));
           e.WestOutputStatus.setPassageStgatus(4, light.substring(3, 4).equals("1"));
           e.WestOutputStatus.setPassageStgatus(5, light.substring(4, 5).equals("1"));
           e.WestOutputStatus.setPassageStgatus(6, light.substring(5, 6).equals("1"));
         }
         e.NorthOutputStatus2.setPassageStgatus(1, false);
         e.NorthOutputStatus2.setPassageStgatus(2, false);
         e.NorthOutputStatus2.setPassageStgatus(3, false);
         e.NorthOutputStatus2.setPassageStgatus(4, false);
         e.NorthOutputStatus2.setPassageStgatus(5, false);
         e.NorthOutputStatus2.setPassageStgatus(6, false);
         
         e.EastOutputStatus2.setPassageStgatus(1, false);
         e.EastOutputStatus2.setPassageStgatus(2, false);
         e.EastOutputStatus2.setPassageStgatus(3, false);
         e.EastOutputStatus2.setPassageStgatus(4, false);
         e.EastOutputStatus2.setPassageStgatus(5, false);
         e.EastOutputStatus2.setPassageStgatus(6, false);
         
         e.SouthOutputStatus2.setPassageStgatus(1, false);
         e.SouthOutputStatus2.setPassageStgatus(2, false);
         e.SouthOutputStatus2.setPassageStgatus(3, false);
         e.SouthOutputStatus2.setPassageStgatus(4, false);
         e.SouthOutputStatus2.setPassageStgatus(5, false);
         e.SouthOutputStatus2.setPassageStgatus(6, false);
         
         e.WestOutputStatus2.setPassageStgatus(1, false);
         e.WestOutputStatus2.setPassageStgatus(2, false);
         e.WestOutputStatus2.setPassageStgatus(3, false);
         e.WestOutputStatus2.setPassageStgatus(4, false);
         e.WestOutputStatus2.setPassageStgatus(5, false);
         e.WestOutputStatus2.setPassageStgatus(6, false);
         PresetGreenLigthPhase.PresetPhase.add(e);
         index = Integer.valueOf(index.intValue() + 1);
       }
 
     }
 
     index = Integer.valueOf(index.intValue() - 1);
     if (_CurrentPhase.PhaseCount() > index.intValue())
     {
       for (int i = 0; i < _CurrentPhase.PhaseCount(); i++)
       {
         if (i >= index.intValue()) {
           this.signal.deletePresetGreenLigthPhase(i + 1);
         }
       }
 
     }
 
     Map rtnmap = new HashMap();
     ownPresetGreenLightPhaseSetAnswer rtn = this.signal.setPresetGreenLigthPhase(PresetGreenLigthPhase);
     System.out.println(rtn.getErrorMessage());
     if (rtn.getSucceed()) {
       rtnmap.put("success", "ok");
       WriteCommunicationLog(this.signal.getIP() + "预设相位下发设置");
     } else {
       rtnmap.put("success", "");
     }
 
     this.resultObj = new JSONObject(rtnmap);
     setResultObj(this.resultObj);
 
     return "connect";
   }
 
   public String ReadExpand()
     throws Exception
   {
     int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
     Connect(Integer.valueOf(id));
     GetSignalParameterEx();
 
     Map rtnmap = new HashMap();
 
     List arrlist = new SignalExoutputService().FindBySingalId(Integer.valueOf(id));
     ownTrafficSignsEntry expand = this.signal.getTrafficSigns(0, new int[0]);
 
     List arrId = new ArrayList();
 
     for (int i = 0; i < expand.PhaseCount(); i++)
     {
       ownTrafficSignsEntry.ownTrafficSigns ots = (ownTrafficSignsEntry.ownTrafficSigns)expand.TrafficSigns.get(i);
       int index = (ots.IOGroupNumber - 1) * 8 + ots.IONumber - 1;
       Signalexoutput signalexoutput = (Signalexoutput)arrlist.get(index);
       arrId.add(Integer.valueOf(index));
       Set signalexoutputtimes = new HashSet();
       ownTrafficSignsDayplanEntry rtn = this.signal.getTrafficSignsDayplan(ots.DayplanNo);
       if (rtn.getSucceed()) {
         for (int period = 0; period < rtn.DayplanCount(); period++) {
           Signalexoutputtime signalexoutputtime = new Signalexoutputtime();
           ownTrafficSignsDayplanEntry.ownTrafficSignsDayplan oneperiod = (ownTrafficSignsDayplanEntry.ownTrafficSignsDayplan)rtn.TrafficSignsDayplans.get(period);
 
           signalexoutputtime.setSignalexoutput(signalexoutput);
           signalexoutputtime.setStarthour(Integer.valueOf(oneperiod.StartHour));
           signalexoutputtime.setStartminute(Integer.valueOf(oneperiod.StartMinute));
           signalexoutputtime.setStartsecond(Integer.valueOf(oneperiod.StartSecond));
           signalexoutputtime.setEndhour(Integer.valueOf(oneperiod.EndHour));
           signalexoutputtime.setEndminute(Integer.valueOf(oneperiod.EndMinute));
           signalexoutputtime.setEndsecond(Integer.valueOf(oneperiod.EndSecond));
 
           signalexoutputtimes.add(signalexoutputtime);
         }
         signalexoutput.setSignalexoutputtimes(signalexoutputtimes);
         signalexoutput.setAvailable("1");
         new SignalExoutputService().UpdateOne(signalexoutput);
       }
     }
 
     for (int i = 0; i < arrlist.size(); i++)
     {
       Signalexoutput signalexoutput = (Signalexoutput)arrlist.get(i);
       boolean isExists = false;
       for (int j = 0; j < arrId.size(); j++)
       {
         if (i == ((Integer)arrId.get(j)).intValue()) {
           isExists = true;
         }
       }
       if (!isExists)
       {
         Set signalexoutputtimes = new HashSet();
         signalexoutput.setSignalexoutputtimes(signalexoutputtimes);
         signalexoutput.setAvailable("0");
         new SignalExoutputService().UpdateOne(signalexoutput);
       }
     }
 
     rtnmap.put("success", "ok");
     this.resultObj = new JSONObject(rtnmap);
     setResultObj(this.resultObj);
 
     return "connect";
   }
 
   public String WriteExpand()
     throws Exception
   {
     int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
     Connect(Integer.valueOf(id));
     List arrlist = new SignalExoutputService().FindBySingalId(Integer.valueOf(id));
     ownTrafficSignsEntry TrafficSigns = new ownTrafficSignsEntry();
 
     Map rtnmap = new HashMap();
 
     ownTrafficSignsEntry expand = this.signal.getTrafficSigns(0, new int[0]);
     if (expand.getSucceed())
     {
       for (int i = 0; i < expand.PhaseCount(); i++)
       {
         ownTrafficSignsEntry.ownTrafficSigns ots = (ownTrafficSignsEntry.ownTrafficSigns)expand.TrafficSigns.get(i);
         this.signal.deleteTrafficSigns(ots.Number);
         this.signal.deleteTrafficSignsDayplan(ots.DayplanNo);
       }
 
       int Number = 1;
       for (int i = 0; i < arrlist.size(); i++) {
         if ((((Signalexoutput)arrlist.get(i)).getAvailable().equals("1")) && 
           (((Signalexoutput)arrlist.get(i)).getSignalexoutputtimes().size() > 0))
         {
           ownTrafficSignsDayplanEntry TrafficSignsDayplan = new ownTrafficSignsDayplanEntry();
           TrafficSignsDayplan.DayplanNo = 0;
           Set signalexoutputtimes = ((Signalexoutput)arrlist.get(i)).getSignalexoutputtimes();
           for (Iterator iter = signalexoutputtimes.iterator(); iter.hasNext(); ) {
             Signalexoutputtime signalexoutputtime = (Signalexoutputtime)iter.next();
             ownTrafficSignsDayplanEntry.ownTrafficSignsDayplan dayplan = TrafficSignsDayplan.NewTrafficSignsDayplan();
 
             dayplan.StartHour = signalexoutputtime.getStarthour().intValue();
             dayplan.StartMinute = signalexoutputtime.getStartminute().intValue();
             dayplan.StartSecond = signalexoutputtime.getStartsecond().intValue();
             dayplan.EndHour = signalexoutputtime.getEndhour().intValue();
             dayplan.EndMinute = signalexoutputtime.getEndminute().intValue();
             dayplan.EndSecond = signalexoutputtime.getEndsecond().intValue();
 
             TrafficSignsDayplan.TrafficSignsDayplans.add(dayplan);
           }
           ownTrafficSignsDayplanAnswer otsd = this.signal.setTrafficSignsDayplan(TrafficSignsDayplan);
           if (otsd.getSucceed())
           {
             ownTrafficSignsEntry.ownTrafficSigns expandone = TrafficSigns.NewTrafficSigns();
             expandone.Number = 0;
             expandone.Type = Integer.valueOf(((Signalexoutput)arrlist.get(i)).getIsvms()).intValue();
             expandone.IOGroupNumber = ((int)Math.floor(((Signalexoutput)arrlist.get(i)).getSeq().intValue() / 8) + 1);
             expandone.IONumber = (((Signalexoutput)arrlist.get(i)).getSeq().intValue() % 8);
             expandone.DayplanNo = otsd.DayplanNo();
             TrafficSigns.TrafficSigns.add(expandone);
             Number++;
           }
         }
 
       }
 
       ownTrafficSignsAnswer oa = this.signal.setTrafficSigns(TrafficSigns);
       if (oa.getSucceed()) {
         rtnmap.put("success", "ok");
         WriteCommunicationLog(this.signal.getIP() + "扩展输出下发设置");
       } else {
         rtnmap.put("success", "");
       }
     } else {
       rtnmap.put("success", "");
     }
     this.resultObj = new JSONObject(rtnmap);
     setResultObj(this.resultObj);
 
     return "connect";
   }
 
   private String TranslatorSignalToDB(String lights, List<Signallights> lightlist, String Direction)
     throws Exception
   {
     String Schemelight = "";
     String[] lightary = new String[6];
     for (int i = 0; i < lightary.length; i++) {
       lightary[i] = "0";
     }
 
     if (Direction.equals("1")) {
       int appendlight = 0;
       for (int index = 0; index < lights.length(); index++) {
         if (lights.charAt(index) == '1') {
           String lighthere = ((Signallights)lightlist.get(index + appendlight)).getLights();
           lighthere = lighthere == null ? "" : lighthere;
           if (lighthere.equals("1")) {
             lightary[2] = "1";
           }
           if (lighthere.equals("2")) {
             lightary[1] = "1";
           }
           if (lighthere.equals("3")) {
             lightary[5] = "1";
           }
           if (lighthere.equals("4")) {
             lightary[3] = "1";
           }
           if (lighthere.equals("5")) {
             lightary[4] = "1";
           }
           if (lighthere.equals("6")) {
             lightary[0] = "1";
           }
         }
       }
     }
 
     if (Direction.equals("4")) {
       int appendlight = 8;
       for (int index = 0; index < lights.length(); index++) {
         if (lights.charAt(index) == '1') {
           String lighthere = ((Signallights)lightlist.get(index + appendlight)).getLights();
           lighthere = lighthere == null ? "" : lighthere;
           if (lighthere.equals("1")) {
             lightary[2] = "1";
           }
           if (lighthere.equals("2")) {
             lightary[1] = "1";
           }
           if (lighthere.equals("3")) {
             lightary[5] = "1";
           }
           if (lighthere.equals("4")) {
             lightary[3] = "1";
           }
           if (lighthere.equals("5")) {
             lightary[4] = "1";
           }
           if (lighthere.equals("6")) {
             lightary[0] = "1";
           }
         }
       }
     }
     if (Direction.equals("7")) {
       int appendlight = 16;
       for (int index = 0; index < lights.length(); index++) {
         if (lights.charAt(index) == '1') {
           String lighthere = ((Signallights)lightlist.get(index + appendlight)).getLights();
           lighthere = lighthere == null ? "" : lighthere;
           if (lighthere.equals("1")) {
             lightary[2] = "1";
           }
           if (lighthere.equals("2")) {
             lightary[1] = "1";
           }
           if (lighthere.equals("3")) {
             lightary[5] = "1";
           }
           if (lighthere.equals("4")) {
             lightary[3] = "1";
           }
           if (lighthere.equals("5")) {
             lightary[4] = "1";
           }
           if (lighthere.equals("6")) {
             lightary[0] = "1";
           }
         }
       }
     }
 
     if (Direction.equals("A")) {
       int appendlight = 24;
       for (int index = 0; index < lights.length(); index++) {
         if (lights.charAt(index) == '1') {
           String lighthere = ((Signallights)lightlist.get(index + appendlight)).getLights();
           lighthere = lighthere == null ? "" : lighthere;
           if (lighthere.equals("1")) {
             lightary[2] = "1";
           }
           if (lighthere.equals("2")) {
             lightary[1] = "1";
           }
           if (lighthere.equals("3")) {
             lightary[5] = "1";
           }
           if (lighthere.equals("4")) {
             lightary[3] = "1";
           }
           if (lighthere.equals("5")) {
             lightary[4] = "1";
           }
           if (lighthere.equals("6")) {
             lightary[0] = "1";
           }
         }
       }
     }
     for (int i = 0; i < lightary.length; i++) {
       Schemelight = Schemelight + lightary[i];
     }
     Schemelight = Schemelight + "000000";
     return Schemelight;
   }
 
   private String TranslatorFmtToSignal(String Schemelight, String Direction) throws Exception {
	     String light = "";
	     String[] lightary = new String[8];
	     for (int i = 0; i < lightary.length; i++) {
	       lightary[i] = "0";
	     }
	     if (Direction.equals("1"))
	     {
	       if (Schemelight.charAt(0) == '1') lightary[2] = "1";	//right
	       if (Schemelight.charAt(1) == '1') lightary[1] = "1";	//left
	       if (Schemelight.charAt(2) == '1') lightary[0] = "1";	//go
	       if (Schemelight.charAt(3) == '1') lightary[3] = "1";	//person
	       if (Schemelight.charAt(4) == '1') lightary[4] = "1";	//bicycle
	       if (Schemelight.charAt(5) == '1') lightary[5] = "1";	//turnback
	     }
	     if (Direction.equals("4")) {
	       if (Schemelight.charAt(0) == '1') lightary[2] = "1";	//right
	       if (Schemelight.charAt(1) == '1') lightary[1] = "1";	//left
	       if (Schemelight.charAt(2) == '1') lightary[0] = "1";	//go
	       if (Schemelight.charAt(3) == '1') lightary[3] = "1";	//person
	       if (Schemelight.charAt(4) == '1') lightary[4] = "1";	//bicycle
	       if (Schemelight.charAt(5) == '1') lightary[5] = "1";	//turnback
	     }
	 
	     if (Direction.equals("7")) {
	       if (Schemelight.charAt(0) == '1') lightary[2] = "1";	//right
	       if (Schemelight.charAt(1) == '1') lightary[1] = "1";	//left
	       if (Schemelight.charAt(2) == '1') lightary[0] = "1";	//go
	       if (Schemelight.charAt(3) == '1') lightary[3] = "1";	//person
	       if (Schemelight.charAt(4) == '1') lightary[4] = "1";	//bicycle
	       if (Schemelight.charAt(5) == '1') lightary[5] = "1";	//turnback
	     }
	     if (Direction.equals("A")) {
	       if (Schemelight.charAt(0) == '1') lightary[2] = "1";	//right
	       if (Schemelight.charAt(1) == '1') lightary[1] = "1";	//left
	       if (Schemelight.charAt(2) == '1') lightary[0] = "1";	//go
	       if (Schemelight.charAt(3) == '1') lightary[3] = "1";	//person
	       if (Schemelight.charAt(4) == '1') lightary[4] = "1";	//bicycle
	       if (Schemelight.charAt(5) == '1') lightary[5] = "1";	//turnback
	     }
	 
	     for (int i = 0; i < lightary.length; i++) {
	       light = light + lightary[i];
	     }
	     return light;
	   }
   
   private String TranslatorDBToSignal(String Schemelight, List<Signallights> lightlist, String Direction) throws Exception {
     String light = "";
     String[] lightary = new String[8];
     for (int i = 0; i < lightary.length; i++) {
       lightary[i] = "0";
     }
     if (Direction.equals("1"))
     {
       if (Schemelight.charAt(0) == '1') {
         for (int i = 0; i < lightlist.size(); i++) {
           if ((Direction.equals(((Signallights)lightlist.get(i)).getDirection())) && (((Signallights)lightlist.get(i)).getLights().equals("6")))
           {
             lightary[(Integer.valueOf(((Signallights)lightlist.get(i)).getCode()).intValue() - 1)] = "1";
             break;
           }
         }
       }
       if (Schemelight.charAt(1) == '1') {
         for (int i = 0; i < lightlist.size(); i++) {
           if ((Direction.equals(((Signallights)lightlist.get(i)).getDirection())) && (((Signallights)lightlist.get(i)).getLights().equals("2")))
           {
             lightary[(Integer.valueOf(((Signallights)lightlist.get(i)).getCode()).intValue() - 1)] = "1";
             break;
           }
         }
       }
       if (Schemelight.charAt(2) == '1') {
         for (int i = 0; i < lightlist.size(); i++) {
           if ((Direction.equals(((Signallights)lightlist.get(i)).getDirection())) && (((Signallights)lightlist.get(i)).getLights().equals("1")))
           {
             lightary[(Integer.valueOf(((Signallights)lightlist.get(i)).getCode()).intValue() - 1)] = "1";
             break;
           }
         }
       }
       if (Schemelight.charAt(3) == '1') {
         for (int i = 0; i < lightlist.size(); i++) {
           if ((Direction.equals(((Signallights)lightlist.get(i)).getDirection())) && (((Signallights)lightlist.get(i)).getLights().equals("4")))
           {
             lightary[(Integer.valueOf(((Signallights)lightlist.get(i)).getCode()).intValue() - 1)] = "1";
             break;
           }
         }
       }
       if (Schemelight.charAt(4) == '1') {
         for (int i = 0; i < lightlist.size(); i++) {
           if ((Direction.equals(((Signallights)lightlist.get(i)).getDirection())) && (((Signallights)lightlist.get(i)).getLights().equals("5")))
           {
             lightary[(Integer.valueOf(((Signallights)lightlist.get(i)).getCode()).intValue() - 1)] = "1";
             break;
           }
         }
       }
       if (Schemelight.charAt(5) == '1') {
         for (int i = 0; i < lightlist.size(); i++) {
           if ((Direction.equals(((Signallights)lightlist.get(i)).getDirection())) && (((Signallights)lightlist.get(i)).getLights().equals("3")))
           {
             lightary[(Integer.valueOf(((Signallights)lightlist.get(i)).getCode()).intValue() - 1)] = "1";
             break;
           }
         }
       }
 
     }
 
     if (Direction.equals("4")) {
       int deletecodenum = 8;
       if (Schemelight.charAt(0) == '1') {
         for (int i = 0; i < lightlist.size(); i++) {
           if ((Direction.equals(((Signallights)lightlist.get(i)).getDirection())) && (((Signallights)lightlist.get(i)).getLights().equals("6")))
           {
             lightary[(Integer.valueOf(((Signallights)lightlist.get(i)).getCode()).intValue() - deletecodenum - 1)] = "1";
             break;
           }
         }
       }
       if (Schemelight.charAt(1) == '1') {
         for (int i = 0; i < lightlist.size(); i++) {
           if ((Direction.equals(((Signallights)lightlist.get(i)).getDirection())) && (((Signallights)lightlist.get(i)).getLights().equals("2")))
           {
             lightary[(Integer.valueOf(((Signallights)lightlist.get(i)).getCode()).intValue() - deletecodenum - 1)] = "1";
             break;
           }
         }
       }
       if (Schemelight.charAt(2) == '1') {
         for (int i = 0; i < lightlist.size(); i++) {
           if ((Direction.equals(((Signallights)lightlist.get(i)).getDirection())) && (((Signallights)lightlist.get(i)).getLights().equals("1")))
           {
             lightary[(Integer.valueOf(((Signallights)lightlist.get(i)).getCode()).intValue() - deletecodenum - 1)] = "1";
             break;
           }
         }
       }
       if (Schemelight.charAt(3) == '1') {
         for (int i = 0; i < lightlist.size(); i++) {
           if ((Direction.equals(((Signallights)lightlist.get(i)).getDirection())) && (((Signallights)lightlist.get(i)).getLights().equals("4")))
           {
             lightary[(Integer.valueOf(((Signallights)lightlist.get(i)).getCode()).intValue() - deletecodenum - 1)] = "1";
             break;
           }
         }
       }
       if (Schemelight.charAt(4) == '1') {
         for (int i = 0; i < lightlist.size(); i++) {
           if ((Direction.equals(((Signallights)lightlist.get(i)).getDirection())) && (((Signallights)lightlist.get(i)).getLights().equals("5")))
           {
             lightary[(Integer.valueOf(((Signallights)lightlist.get(i)).getCode()).intValue() - deletecodenum - 1)] = "1";
             break;
           }
         }
       }
       if (Schemelight.charAt(5) == '1') {
         for (int i = 0; i < lightlist.size(); i++) {
           if ((Direction.equals(((Signallights)lightlist.get(i)).getDirection())) && (((Signallights)lightlist.get(i)).getLights().equals("3")))
           {
             lightary[(Integer.valueOf(((Signallights)lightlist.get(i)).getCode()).intValue() - deletecodenum - 1)] = "1";
             break;
           }
         }
       }
     }
 
     if (Direction.equals("7")) {
       int deletecodenum = 16;
       if (Schemelight.charAt(0) == '1') {
         for (int i = 0; i < lightlist.size(); i++) {
           if ((Direction.equals(((Signallights)lightlist.get(i)).getDirection())) && (((Signallights)lightlist.get(i)).getLights().equals("6")))
           {
             lightary[(Integer.valueOf(((Signallights)lightlist.get(i)).getCode()).intValue() - deletecodenum - 1)] = "1";
             break;
           }
         }
       }
       if (Schemelight.charAt(1) == '1') {
         for (int i = 0; i < lightlist.size(); i++) {
           if ((Direction.equals(((Signallights)lightlist.get(i)).getDirection())) && (((Signallights)lightlist.get(i)).getLights().equals("2")))
           {
             lightary[(Integer.valueOf(((Signallights)lightlist.get(i)).getCode()).intValue() - deletecodenum - 1)] = "1";
             break;
           }
         }
       }
       if (Schemelight.charAt(2) == '1') {
         for (int i = 0; i < lightlist.size(); i++) {
           if ((Direction.equals(((Signallights)lightlist.get(i)).getDirection())) && (((Signallights)lightlist.get(i)).getLights().equals("1")))
           {
             lightary[(Integer.valueOf(((Signallights)lightlist.get(i)).getCode()).intValue() - deletecodenum - 1)] = "1";
             break;
           }
         }
       }
       if (Schemelight.charAt(3) == '1') {
         for (int i = 0; i < lightlist.size(); i++) {
           if ((Direction.equals(((Signallights)lightlist.get(i)).getDirection())) && (((Signallights)lightlist.get(i)).getLights().equals("4")))
           {
             lightary[(Integer.valueOf(((Signallights)lightlist.get(i)).getCode()).intValue() - deletecodenum - 1)] = "1";
             break;
           }
         }
       }
       if (Schemelight.charAt(4) == '1') {
         for (int i = 0; i < lightlist.size(); i++) {
           if ((Direction.equals(((Signallights)lightlist.get(i)).getDirection())) && (((Signallights)lightlist.get(i)).getLights().equals("5")))
           {
             lightary[(Integer.valueOf(((Signallights)lightlist.get(i)).getCode()).intValue() - deletecodenum - 1)] = "1";
             break;
           }
         }
       }
       if (Schemelight.charAt(5) == '1') {
         for (int i = 0; i < lightlist.size(); i++) {
           if ((Direction.equals(((Signallights)lightlist.get(i)).getDirection())) && (((Signallights)lightlist.get(i)).getLights().equals("3")))
           {
             lightary[(Integer.valueOf(((Signallights)lightlist.get(i)).getCode()).intValue() - deletecodenum - 1)] = "1";
             break;
           }
         }
       }
     }
     if (Direction.equals("A")) {
       int deletecodenum = 24;
       if (Schemelight.charAt(0) == '1') {
         for (int i = 0; i < lightlist.size(); i++) {
           if ((Direction.equals(((Signallights)lightlist.get(i)).getDirection())) && (((Signallights)lightlist.get(i)).getLights().equals("6")))
           {
             lightary[(Integer.valueOf(((Signallights)lightlist.get(i)).getCode()).intValue() - deletecodenum - 1)] = "1";
             break;
           }
         }
       }
       if (Schemelight.charAt(1) == '1') {
         for (int i = 0; i < lightlist.size(); i++) {
           if ((Direction.equals(((Signallights)lightlist.get(i)).getDirection())) && (((Signallights)lightlist.get(i)).getLights().equals("2")))
           {
             lightary[(Integer.valueOf(((Signallights)lightlist.get(i)).getCode()).intValue() - deletecodenum - 1)] = "1";
             break;
           }
         }
       }
       if (Schemelight.charAt(2) == '1') {
         for (int i = 0; i < lightlist.size(); i++) {
           if ((Direction.equals(((Signallights)lightlist.get(i)).getDirection())) && (((Signallights)lightlist.get(i)).getLights().equals("1")))
           {
             lightary[(Integer.valueOf(((Signallights)lightlist.get(i)).getCode()).intValue() - deletecodenum - 1)] = "1";
             break;
           }
         }
       }
       if (Schemelight.charAt(3) == '1') {
         for (int i = 0; i < lightlist.size(); i++) {
           if ((Direction.equals(((Signallights)lightlist.get(i)).getDirection())) && (((Signallights)lightlist.get(i)).getLights().equals("4")))
           {
             lightary[(Integer.valueOf(((Signallights)lightlist.get(i)).getCode()).intValue() - deletecodenum - 1)] = "1";
             break;
           }
         }
       }
       if (Schemelight.charAt(4) == '1') {
         for (int i = 0; i < lightlist.size(); i++) {
           if ((Direction.equals(((Signallights)lightlist.get(i)).getDirection())) && (((Signallights)lightlist.get(i)).getLights().equals("5")))
           {
             lightary[(Integer.valueOf(((Signallights)lightlist.get(i)).getCode()).intValue() - deletecodenum - 1)] = "1";
             break;
           }
         }
       }
       if (Schemelight.charAt(5) == '1') {
         for (int i = 0; i < lightlist.size(); i++) {
           if ((Direction.equals(((Signallights)lightlist.get(i)).getDirection())) && (((Signallights)lightlist.get(i)).getLights().equals("3")))
           {
             lightary[(Integer.valueOf(((Signallights)lightlist.get(i)).getCode()).intValue() - deletecodenum - 1)] = "1";
             break;
           }
         }
       }
     }
 
     for (int i = 0; i < lightary.length; i++) {
       light = light + lightary[i];
     }
     return light;
   }
 
   private String[] PersonlightDBtoSignalchange(String[] lights)
     throws Exception
   {
     String[] aa = new String[4];
     lights[0].charAt(3);
 
     return aa;
   }
 
   private String[] PersonlightSignaltoDBchange(String[] lights) throws Exception {
     String[] aa = new String[4];
     return aa;
   }
   @SuppressWarnings("unchecked")
   public String deleteBRTPhaseSetting() throws Exception {
	   try
	   {
		   //System.out.println("deleteBRTPhaseSetting");
		   int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
		   int phaseid = Integer.valueOf(ServletActionContext.getRequest().getParameter("PHASEID")).intValue();
		   Connect(Integer.valueOf(id));
		   //System.out.println("sigid="+String.valueOf(id));
		   //System.out.println("phaseid="+String.valueOf(phaseid));
		   Map rtnmap = new HashMap();
		   ownBRTPhaseSettingSetAnswer rtn = this.signal.deleteBRTPhaseSetting(phaseid);
		   if (rtn.getSucceed())
		   {
			   rtnmap.put("success", "ok");
		   }
		   else rtnmap.put("success", "");
		 
		   this.resultObj = new JSONObject(rtnmap);
		   setResultObj(this.resultObj);
	   }
	   catch(Exception e)
	   {
		   System.out.println(e.toString());
	   }
	   return "connect";
   }
   @SuppressWarnings("unchecked")
   public String ReadBrtPhaseSetting() throws Exception
   {
	   //System.out.println("ReadBrtPhaseSetting");
	   int id=Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
	   int phaseid=Integer.valueOf(ServletActionContext.getRequest().getParameter("PHASEID"));
	   Connect(Integer.valueOf(id));
	   //System.out.println("getBRTPhaseSetting");
	   ownBRTPhaseSettingEntry rtn = this.signal.getBRTPhaseSetting(phaseid);
	   //System.out.println("ReadBrtPhaseSetting:1");
	   Map map = new HashMap();
	   ArrayList al = new ArrayList();

	   if (rtn.getSucceed()) 
	   {
		   //System.out.println("ReadBrtPhaseSetting:2:"+rtn.PhaseConfigurations.size());
		   ownBRTPhaseSettingEntry.ownPhaseConfiguration p = (ownBRTPhaseSettingEntry.ownPhaseConfiguration)rtn.PhaseConfigurations.get(0);
		   //System.out.println("ReadBrtPhaseSetting:3");
	       map.put("phaseid", phaseid);
	       map.put("signalcode", "");
	       map.put("name", "");
	       map.put("writecode", "");
	       map.put("signalid", id);
	       
	       Map m = new HashMap();
	       m.put("phaseid", phaseid);
	       m.put("phasename", "");
	       m.put("phaseno", phaseid);
	       String nlight = "";
	       nlight = nlight + (p.NorthLightGroup.getPassageStatus(1) ? "1" : "0");
	       nlight = nlight + (p.NorthLightGroup.getPassageStatus(2) ? "1" : "0");
	       nlight = nlight + (p.NorthLightGroup.getPassageStatus(3) ? "1" : "0");
	       nlight = nlight + (p.NorthLightGroup.getPassageStatus(4) ? "1" : "0");
	       nlight = nlight + (p.NorthLightGroup.getPassageStatus(5) ? "1" : "0");
	       nlight = nlight + (p.NorthLightGroup.getPassageStatus(6) ? "1" : "0");
	       nlight = nlight + (p.NorthLightGroup.getPassageStatus(7) ? "1" : "0");
	       nlight = nlight + (p.NorthLightGroup.getPassageStatus(8) ? "1" : "0");
         
	       nlight = nlight + (p.NorthLightGroup2.getPassageStatus(1) ? "1" : "0");
	       nlight = nlight + (p.NorthLightGroup2.getPassageStatus(2) ? "1" : "0");
	       nlight = nlight + (p.NorthLightGroup2.getPassageStatus(3) ? "1" : "0");
	       nlight = nlight + (p.NorthLightGroup2.getPassageStatus(4) ? "1" : "0");
	       nlight = nlight + (p.NorthLightGroup2.getPassageStatus(5) ? "1" : "0");
	       nlight = nlight + (p.NorthLightGroup2.getPassageStatus(6) ? "1" : "0");
	       nlight = nlight + (p.NorthLightGroup2.getPassageStatus(7) ? "1" : "0");
	       nlight = nlight + (p.NorthLightGroup2.getPassageStatus(8) ? "1" : "0");
	       m.put("nlight", nlight);
	       String elight = "";
	       elight = elight + (p.EastLightGroup.getPassageStatus(1) ? "1" : "0");
	       elight = elight + (p.EastLightGroup.getPassageStatus(2) ? "1" : "0");
	       elight = elight + (p.EastLightGroup.getPassageStatus(3) ? "1" : "0");
	       elight = elight + (p.EastLightGroup.getPassageStatus(4) ? "1" : "0");
	       elight = elight + (p.EastLightGroup.getPassageStatus(5) ? "1" : "0");
	       elight = elight + (p.EastLightGroup.getPassageStatus(6) ? "1" : "0");
	       elight = elight + (p.EastLightGroup.getPassageStatus(7) ? "1" : "0");
	       elight = elight + (p.EastLightGroup.getPassageStatus(8) ? "1" : "0");
         
	       elight = elight + (p.EastLightGroup2.getPassageStatus(1) ? "1" : "0");
	       elight = elight + (p.EastLightGroup2.getPassageStatus(2) ? "1" : "0");
	       elight = elight + (p.EastLightGroup2.getPassageStatus(3) ? "1" : "0");
	       elight = elight + (p.EastLightGroup2.getPassageStatus(4) ? "1" : "0");
	       elight = elight + (p.EastLightGroup2.getPassageStatus(5) ? "1" : "0");
	       elight = elight + (p.EastLightGroup2.getPassageStatus(6) ? "1" : "0");
	       elight = elight + (p.EastLightGroup2.getPassageStatus(7) ? "1" : "0");
	       elight = elight + (p.EastLightGroup2.getPassageStatus(8) ? "1" : "0");
	       m.put("elight", elight);
	       String slight = "";
	       slight = slight + (p.SouthLightGroup.getPassageStatus(1) ? "1" : "0");
	       slight = slight + (p.SouthLightGroup.getPassageStatus(2) ? "1" : "0");
	       slight = slight + (p.SouthLightGroup.getPassageStatus(3) ? "1" : "0");
	       slight = slight + (p.SouthLightGroup.getPassageStatus(4) ? "1" : "0");
	       slight = slight + (p.SouthLightGroup.getPassageStatus(5) ? "1" : "0");
	       slight = slight + (p.SouthLightGroup.getPassageStatus(6) ? "1" : "0");
	       slight = slight + (p.SouthLightGroup.getPassageStatus(7) ? "1" : "0");
	       slight = slight + (p.SouthLightGroup.getPassageStatus(8) ? "1" : "0");
         
	       slight = slight + (p.SouthLightGroup2.getPassageStatus(1) ? "1" : "0");
	       slight = slight + (p.SouthLightGroup2.getPassageStatus(2) ? "1" : "0");
	       slight = slight + (p.SouthLightGroup2.getPassageStatus(3) ? "1" : "0");
	       slight = slight + (p.SouthLightGroup2.getPassageStatus(4) ? "1" : "0");
	       slight = slight + (p.SouthLightGroup2.getPassageStatus(5) ? "1" : "0");
	       slight = slight + (p.SouthLightGroup2.getPassageStatus(6) ? "1" : "0");
	       slight = slight + (p.SouthLightGroup2.getPassageStatus(7) ? "1" : "0");
	       slight = slight + (p.SouthLightGroup2.getPassageStatus(8) ? "1" : "0");
	       m.put("slight", slight);
	       String wlight = "";
	       wlight = wlight + (p.WestLightGroup.getPassageStatus(1) ? "1" : "0");
	       wlight = wlight + (p.WestLightGroup.getPassageStatus(2) ? "1" : "0");
	       wlight = wlight + (p.WestLightGroup.getPassageStatus(3) ? "1" : "0");
	       wlight = wlight + (p.WestLightGroup.getPassageStatus(4) ? "1" : "0");
	       wlight = wlight + (p.WestLightGroup.getPassageStatus(5) ? "1" : "0");
	       wlight = wlight + (p.WestLightGroup.getPassageStatus(6) ? "1" : "0");
	       wlight = wlight + (p.WestLightGroup.getPassageStatus(7) ? "1" : "0");
	       wlight = wlight + (p.WestLightGroup.getPassageStatus(8) ? "1" : "0");
         
	       wlight = wlight + (p.WestLightGroup2.getPassageStatus(1) ? "1" : "0");
	       wlight = wlight + (p.WestLightGroup2.getPassageStatus(2) ? "1" : "0");
	       wlight = wlight + (p.WestLightGroup2.getPassageStatus(3) ? "1" : "0");
	       wlight = wlight + (p.WestLightGroup2.getPassageStatus(4) ? "1" : "0");
	       wlight = wlight + (p.WestLightGroup2.getPassageStatus(5) ? "1" : "0");
	       wlight = wlight + (p.WestLightGroup2.getPassageStatus(6) ? "1" : "0");
	       wlight = wlight + (p.WestLightGroup2.getPassageStatus(7) ? "1" : "0");
	       wlight = wlight + (p.WestLightGroup2.getPassageStatus(8) ? "1" : "0");	       
	       m.put("wlight", wlight);
	       m.put("pedearlyend", p.PersonEarlyOffTime);
	       m.put("pedgreenflash", p.PersonGreenFlashTime);
	       m.put("pedgreen", p.PersonGreenTime);
	       m.put("peddalay", p.PersonSlowOnTime);
	       m.put("allredtime", p.AllredTime);
	       m.put("yellowtime", p.YellowTime);
	       m.put("greenflashtime", p.GreenFlashTime);
	       m.put("greentime", p.PhaseGreenTime);
	       m.put("yellowFlashTime", p.YellowFlashTime);
	       m.put("redyellowHintTime", p.YellowHintAfterRedTime); 
	       al.add(m);
	       map.put("total", al.size());
	       map.put("rows", al);
	       map.put("success", "ok");
	   }
	   else {map.put("success", "");}
	   this.resultObj = new JSONObject(map);
	   System.out.println(this.resultObj.toString());
	   setResultObj(this.resultObj);
	   return "connect";
   }
   public String DeleteSignalScheme() throws Exception
   {
	   Map rtnmap = new HashMap();
	   try {
	     int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
	     int index = Integer.valueOf(ServletActionContext.getRequest().getParameter("MODE")).intValue();
	     int num = Integer.valueOf(ServletActionContext.getRequest().getParameter("SCHEMENO")).intValue();
	     System.out.println("sigid="+id+" mode="+index+" num="+num);
	     Connect(Integer.valueOf(id));
	     ownControlSchemeControlMode mode=ownControlSchemeControlMode.IndexOf(index);
	     System.out.println(" modeName="+mode.name());
	     ownControlSchemeConfigurationSetAnswer rtn = this.signal.deleteControlSchemeConfiguration(mode, num);
	     if (rtn.getSucceed())
	       rtnmap.put("success", "ok");
	     else
	       rtnmap.put("success", "");
	   }
	   catch (Exception e) {
	     rtnmap.put("success", "");
	   }
	
	   this.resultObj = new JSONObject(rtnmap);
	   setResultObj(this.resultObj);
	   return "connect";
   }
   public String AdjustPhaseDiff() throws Exception
   {
     int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
     int schemeid = Integer.valueOf(ServletActionContext.getRequest().getParameter("SCHEMEID")).intValue();
        int phasediff = Integer.valueOf(ServletActionContext.getRequest().getParameter("PHASEDIFF"));
     int dbcontrolmode=-1;
     if(ServletActionContext.getRequest().getParameter("CTRLMODE")!=null)dbcontrolmode = Integer.valueOf(ServletActionContext.getRequest().getParameter("CTRLMODE")).intValue();
     Connect(Integer.valueOf(id));

     ownControlSchemeConfigurationEntry.ownControlSchemeControlMode QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.IndexOf(0);
     if (dbcontrolmode == 1) QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.Timing;
     else if (dbcontrolmode == 2) QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.Sensing;
     else if (dbcontrolmode == 3) QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.LineCoordination;
     else if (dbcontrolmode == 4) QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.RegionalCoordination;
     else if (dbcontrolmode == 5) QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.AdaptiveControl;
     else if (dbcontrolmode == 6) QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.LineCoordinationInduction;
     else if (dbcontrolmode == 7) {
       QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.TrainPriority;
     }

     Map rtnmap = new HashMap();
     ownControlSchemeConfigurationEntry rtn = this.signal.getControlSchemeConfiguration(QueryMode, schemeid);
 
     if (rtn.getSucceed())
     {
             int isFind=0;
             for (int i = 0; i < rtn.PhaseConfigurations.size(); i++) {
                     if(rtn.PhaseConfigurations.get(i).CoordinationPhase){
                          rtn.PhaseConfigurations.get(i).PhaseDifference=phasediff;   
                          isFind=1;
                          break;
                     }
             }
             if(isFind==1){
                ownControlSchemeConfigurationSetAnswer rtn2 = this.signal.setControlSchemeConfiguration(rtn);
                if (rtn2.getSucceed()) {
                        rtnmap.put("success", "ok");
                        //clearsignalschemeflag(schemeid);
                        WriteCommunicationLog(this.signal.getIP() + "信号机方案下发设置");
                } else {
                        rtnmap.put("success", "");
                }
             }
             else{
                    rtnmap.put("success", "noFound"); 
             }
     } else {
       rtnmap.put("success", "");
     }
 
     this.resultObj = new JSONObject(rtnmap);
     setResultObj(this.resultObj);
 
     return "connect";
   }   
   protected int getSchemeIdStartIndex(int mode) {
	   int ret = 0;
	   switch(mode) {
	   case 1:	// 定时
		   ret = 1;
		   break;
	   case 2:	// 感应
		   ret = 65;
		   break;
	   case 3:	// 绿波带
		   ret = 129;
		   break;
	   case 4:	// 区域协调
		   ret = 193;
		   break;
	   case 5: // 自适应
		   ret = 257;
		   break;
	   case 6: // 线协调感应
		   ret = 321;
		   break;
	   case 7:	// 火车优先
		   ret = 385;
		   break;
	   case 8:	// 灭灯
		   ret = 449;
		   break;
	   case 9:	// 黄闪
		   ret = 450;
		   break;
	   }
	   return ret;
   }
   
   protected int getSchemeIdStartIndex2(int sigid, int mode) {
	   int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
	   if(mode==8) return 449;
	   if(mode==9) return 450;	   
	   try {
		   List<Signalscheme> schemes = new SignalschemeService().findModeHeaderIndex(id);
		   
		   if(schemes!=null) {
			   for(int i=0;i<schemes.size();i++) {
				   Signalscheme signalscheme = schemes.get(i);
				   if(mode == signalscheme.getControlmode()) return signalscheme.getSchemeid();
			   }

		   }
	   }catch(Exception e) {
		   System.out.println("getSchemeIdStartIndex2 exception:"+e.toString());
	   }

	   return 0;
   }
   
   public String ReadSchemeIndexList() {
	   Map rtnmap = new HashMap();
	   rtnmap.put("timeSchemeIdFrom", getSchemeIdStartIndex(1));
	   rtnmap.put("sensorSchemeIdFrom", getSchemeIdStartIndex(2));
	   rtnmap.put("greenbaudSchemeIdFrom", getSchemeIdStartIndex(3));
	   rtnmap.put("regionSchemeIdFrom", getSchemeIdStartIndex(4));
	   rtnmap.put("adapterSchemeIdFrom", getSchemeIdStartIndex(5));
	   rtnmap.put("lineAdapterSchemeIdFrom", getSchemeIdStartIndex(6));
	   rtnmap.put("trainFirstSchemeIdFrom", getSchemeIdStartIndex(7));
	   rtnmap.put("offLightSchemeId", getSchemeIdStartIndex(8));
	   rtnmap.put("yellowFlashSchemeId", getSchemeIdStartIndex(9));
	   
	   rtnmap.put("success", "ok");
	   
	   this.resultObj = new JSONObject(rtnmap);
	   setResultObj(this.resultObj);

	   return "connect";
   }

   public String ReadSchemeIndexList2() {
	   int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
	   Map rtnmap = new HashMap();
	   try {
		   List<Signalscheme> schemes = new SignalschemeService().findModeHeaderIndex(id);
		   
		   if(schemes!=null) {
			   for(int i=0;i<schemes.size();i++) {
				   Signalscheme signalscheme = schemes.get(i);
				   switch(signalscheme.getControlmode()) {
				   case 1:	// timer
					   rtnmap.put("timeSchemeIdFrom", signalscheme.getSchemeid().toString());
					   break;
				   case 2:
					   rtnmap.put("sensorSchemeIdFrom", signalscheme.getSchemeid().toString());
					   break;
				   case 3:
					   rtnmap.put("greenbaudSchemeIdFrom", signalscheme.getSchemeid().toString());
					   break;
				   case 4:
					   rtnmap.put("regionSchemeIdFrom", signalscheme.getSchemeid().toString());
					   break;
				   case 5:
					   rtnmap.put("adapterSchemeIdFrom", signalscheme.getSchemeid().toString());
					   break;
				   case 6:
					   rtnmap.put("lineAdapterSchemeIdFrom", signalscheme.getSchemeid().toString());
					   break;
				   case 7:
					   rtnmap.put("trainFirstSchemeIdFrom", signalscheme.getSchemeid().toString());
					   break;
				   default:
					   break;
				   }
			   }
			   rtnmap.put("success", "ok");
		   }else {
			   rtnmap.put("success", "");
		   }
	   }catch(Exception e) {
		   System.out.println("ReadSchemeIndexList2 exception:"+e.toString());
	   }
	   this.resultObj = new JSONObject(rtnmap);
	   setResultObj(this.resultObj);
	   return "connect";
   }
   
   public String ReadScheme() throws Exception
   {
	   System.out.println("ReadScheme 000");
     int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();//System.out.println("SIGID="+id);
     int schemeid = Integer.valueOf(ServletActionContext.getRequest().getParameter("SCHEMEID")).intValue();//System.out.println("SCHEMEID="+schemeid);
     int dbcontrolmode=-1;
     if(ServletActionContext.getRequest().getParameter("CTRLMODE")!=null)dbcontrolmode = Integer.valueOf(ServletActionContext.getRequest().getParameter("CTRLMODE")).intValue();
     //System.out.println("dbcontrolmode="+dbcontrolmode);
     Connect(Integer.valueOf(id));

     List lightlist = new SignallightsService().FindBySingalId(Integer.valueOf(id));
 
     Signalscheme signalscheme = new SignalschemeService().FindById(Integer.valueOf(schemeid));
     //if(signalscheme == null) System.out.println("*****####**** signalscheme is null");
     //else System.out.println("*****####**** signalscheme ok");
     Integer inumber = Integer.valueOf(0);
     if(dbcontrolmode<0)dbcontrolmode = signalscheme.getControlmode().intValue();
     //System.out.println("scheme name is "+signalscheme.getName());
     ownControlSchemeConfigurationEntry.ownControlSchemeControlMode QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.IndexOf(0);
     if (dbcontrolmode == 1)
       QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.Timing;
     else if (dbcontrolmode == 2)
       QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.Sensing;
     else if (dbcontrolmode == 3)
       QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.LineCoordination;
     else if (dbcontrolmode == 4)
       QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.RegionalCoordination;
     else if (dbcontrolmode == 5)
       QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.AdaptiveControl;
     else if (dbcontrolmode == 6)
       QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.LineCoordinationInduction;
     else if (dbcontrolmode == 7) {
       QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.TrainPriority;
     }
     Integer SchemeNo = signalscheme.getSchemeno();
     //System.out.println("ReadScheme 002 -- "+ SchemeNo);
     Map rtnmap = new HashMap();
     Set signalstagetables = new HashSet(0);
     ownControlSchemeConfigurationEntry rtn = this.signal.getControlSchemeConfiguration(QueryMode, SchemeNo.intValue());
 
     if (rtn.getSucceed())
     {
       for (int i = 0; i < rtn.PhaseConfigurations.size(); i++) {
         Signalstagetable signalTab = new Signalstagetable();
         inumber = Integer.valueOf(inumber.intValue() + 1);
         ownControlSchemeConfigurationEntry.ownPhaseConfiguration model = (ownControlSchemeConfigurationEntry.ownPhaseConfiguration)rtn.PhaseConfigurations.get(i);
 
         if (QueryMode == ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.Timing) {
           signalTab.setGreentime(Integer.valueOf(model.PhaseGreenTime));
           signalTab.setGreenflashtime(Integer.valueOf(model.GreenFlashTime));
           signalTab.setYellowtime(Integer.valueOf(model.YellowTime));
           signalTab.setYellowFlashTime(Integer.valueOf(model.YellowFlashTime));
           signalTab.setRedyellowHintTime(Integer.valueOf(model.ExtinguishedYellow));
           signalTab.setAllredtime(Integer.valueOf(model.RedTime));
           signalTab.setPedgreen(Integer.valueOf(model.PedestrianGreenTime));
           signalTab.setPedgreenflash(Integer.valueOf(model.PedestrianGreenFlashTime));
           signalTab.setPeddalay(Integer.valueOf(model.PedestrianSlowTime));
           signalTab.setPedearlyend(Integer.valueOf(model.PedestrianEarlyTime));
           signalTab.setPersonbutton(model.PedestrianButtonActivated ? "1" : "0");
         }
         else if (QueryMode == ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.Sensing) {
           signalTab.setGreentime(Integer.valueOf(model.PhaseGreenTime));
           signalTab.setGreenflashtime(Integer.valueOf(model.GreenFlashTime));
           signalTab.setMingreen(Integer.valueOf(model.MinimumGreen));
           signalTab.setMaxgreen(Integer.valueOf(model.MaximumGreen));
           signalTab.setSenseinterval(Integer.valueOf(model.InductionInterval));
           signalTab.setYellowtime(Integer.valueOf(model.YellowTime));
           signalTab.setYellowFlashTime(Integer.valueOf(model.YellowFlashTime));
           signalTab.setRedyellowHintTime(Integer.valueOf(model.ExtinguishedYellow));
           signalTab.setAllredtime(Integer.valueOf(model.RedTime));
           signalTab.setIsMain(model.IsMainPhase ? "1" : "0");
           signalTab.setPhaseAdjustStep(Integer.valueOf(model.StepPhaseAdjustment));
           signalTab.setMaxcount(Integer.valueOf(model.AccumulatedMaxFrequency));
           signalTab.setPedgreen(Integer.valueOf(model.PedestrianGreenTime));
           signalTab.setPedgreenflash(Integer.valueOf(model.PedestrianGreenFlashTime));
           signalTab.setPeddalay(Integer.valueOf(model.PedestrianSlowTime));
           signalTab.setPedearlyend(Integer.valueOf(model.PedestrianEarlyTime));
           //signalTab.setPersonbutton(model.PedestrianButtonActivated ? "1" : "0");
           signalTab.setPersonbutton("0");
         }
 
         else if (QueryMode == ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.LineCoordination) {
           signalTab.setIscoor(model.CoordinationPhase ? "1" : "0");
           signalTab.setCoortime(Short.valueOf((short)model.PhaseDifference));
           signalTab.setGreentime(Integer.valueOf(model.PhaseGreenTime));
           signalTab.setGreenflashtime(Integer.valueOf(model.GreenFlashTime));
           signalTab.setYellowtime(Integer.valueOf(model.YellowTime));
           signalTab.setYellowFlashTime(Integer.valueOf(model.YellowFlashTime));
           signalTab.setRedyellowHintTime(Integer.valueOf(model.ExtinguishedYellow));
           signalTab.setAllredtime(Integer.valueOf(model.RedTime));
           signalTab.setPedgreen(Integer.valueOf(model.PedestrianGreenTime));
           signalTab.setPedgreenflash(Integer.valueOf(model.PedestrianGreenFlashTime));
           signalTab.setPeddalay(Integer.valueOf(model.PedestrianSlowTime));
           signalTab.setPedearlyend(Integer.valueOf(model.PedestrianEarlyTime));
           //signalTab.setPersonbutton(model.PedestrianButtonActivated ? "1" : "0");
           signalTab.setPersonbutton("0");
         }
 
         else if (QueryMode == ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.RegionalCoordination) {
           signalTab.setGreentime(Integer.valueOf(model.PhaseGreenTime));
           signalTab.setGreenflashtime(Integer.valueOf(model.GreenFlashTime));
           signalTab.setYellowtime(Integer.valueOf(model.YellowTime));
           signalTab.setYellowFlashTime(Integer.valueOf(model.YellowFlashTime));
           signalTab.setRedyellowHintTime(Integer.valueOf(model.ExtinguishedYellow));
           signalTab.setAllredtime(Integer.valueOf(model.RedTime));
           signalTab.setPedgreen(Integer.valueOf(model.PedestrianGreenTime));
           signalTab.setPedgreenflash(Integer.valueOf(model.PedestrianGreenFlashTime));
           signalTab.setPeddalay(Integer.valueOf(model.PedestrianSlowTime));
           signalTab.setPedearlyend(Integer.valueOf(model.PedestrianEarlyTime));
           //signalTab.setPersonbutton(model.PedestrianButtonActivated ? "1" : "0");
           signalTab.setPersonbutton("0");
         }
 
         else if (QueryMode == ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.AdaptiveControl) {
           signalTab.setGreentime(Integer.valueOf(model.PhaseGreenTime));
           signalTab.setGreenflashtime(Integer.valueOf(model.GreenFlashTime));
           signalTab.setMingreen(Integer.valueOf(model.MinimumGreen));
           signalTab.setMaxgreen(Integer.valueOf(model.MaximumGreen));
           signalTab.setSenseinterval(Integer.valueOf(model.InductionInterval));
           signalTab.setYellowtime(Integer.valueOf(model.YellowTime));
           signalTab.setYellowFlashTime(Integer.valueOf(model.YellowFlashTime));
           signalTab.setRedyellowHintTime(Integer.valueOf(model.ExtinguishedYellow));
           signalTab.setAllredtime(Integer.valueOf(model.RedTime));
           signalTab.setIsMain(model.IsMainPhase ? "1" : "0");
           signalTab.setPhaseAdjustStep(Integer.valueOf(model.StepPhaseAdjustment));
           signalTab.setMaxcount(Integer.valueOf(model.AccumulatedMaxFrequency));
           signalTab.setPedgreen(Integer.valueOf(model.PedestrianGreenTime));
           signalTab.setPedgreenflash(Integer.valueOf(model.PedestrianGreenFlashTime));
           signalTab.setPeddalay(Integer.valueOf(model.PedestrianSlowTime));
           signalTab.setPedearlyend(Integer.valueOf(model.PedestrianEarlyTime));
           //signalTab.setPersonbutton(model.PedestrianButtonActivated ? "1" : "0");
           signalTab.setPersonbutton("0");
         }
 
         else if (QueryMode == ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.LineCoordinationInduction)
         {
           signalTab.setGreenflashtime(Integer.valueOf(model.GreenFlashTime));
           signalTab.setYellowtime(Integer.valueOf(model.YellowTime));
           signalTab.setAllredtime(Integer.valueOf(model.RedTime));
           signalTab.setPedgreen(Integer.valueOf(model.PedestrianGreenTime));
           signalTab.setPedgreenflash(Integer.valueOf(model.PedestrianGreenFlashTime));
           signalTab.setPeddalay(Integer.valueOf(model.PedestrianSlowTime));
           signalTab.setPedearlyend(Integer.valueOf(model.PedestrianEarlyTime));
           //signalTab.setPersonbutton(model.PedestrianButtonActivated ? "1" : "0");
           signalTab.setPersonbutton("0");
 
           signalTab.setGreentime(Integer.valueOf(model.PhaseGreenTime));
           signalTab.setMingreen(Integer.valueOf(model.MinimumGreen));
           signalTab.setMaxgreen(Integer.valueOf(model.MaximumGreen));
           signalTab.setSenseinterval(Integer.valueOf(model.InductionInterval));
           signalTab.setYellowFlashTime(Integer.valueOf(model.YellowFlashTime));
           signalTab.setIscoor(model.CoordinationPhase ? "1" : "0");
           signalTab.setCoortime(Short.valueOf((short)model.PhaseDifference));
           signalTab.setIsMain(model.IsMainPhase ? "1" : "0");
           signalTab.setPhaseAdjustStep(Integer.valueOf(model.StepPhaseAdjustment));
           signalTab.setMaxcount(Integer.valueOf(model.AccumulatedMaxFrequency));
         }
         
         else if (QueryMode == ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.TrainPriority)
         {
        	 //System.out.println("火车优先方案存入数据库");
           signalTab.setGreenflashtime(Integer.valueOf(model.GreenFlashTime));
           signalTab.setYellowtime(Integer.valueOf(model.YellowTime));
           signalTab.setAllredtime(Integer.valueOf(model.RedTime));
           signalTab.setPedgreen(Integer.valueOf(model.PedestrianGreenTime));
           signalTab.setPedgreenflash(Integer.valueOf(model.PedestrianGreenFlashTime));
           signalTab.setPeddalay(Integer.valueOf(model.PedestrianSlowTime));
           signalTab.setPedearlyend(Integer.valueOf(model.PedestrianEarlyTime));
           //signalTab.setPersonbutton(model.PedestrianButtonActivated ? "1" : "0");
           signalTab.setPersonbutton("0");
 
           signalTab.setGreentime(Integer.valueOf(model.PhaseGreenTime));
           //signalTab.setMingreen(Integer.valueOf(model.MinimumGreen));
           //signalTab.setMaxgreen(Integer.valueOf(model.MaximumGreen));
           //signalTab.setSenseinterval(Integer.valueOf(model.InductionInterval));
           signalTab.setYellowFlashTime(Integer.valueOf(model.YellowFlashTime)); 
           signalTab.setRedyellowHintTime(Integer.valueOf(model.ExtinguishedYellow));
         }
 
         String nlight = "";
         nlight = nlight + (model.NorthLightGroup.getPassageStatus(1) ? "1" : "0");
         nlight = nlight + (model.NorthLightGroup.getPassageStatus(2) ? "1" : "0");
         nlight = nlight + (model.NorthLightGroup.getPassageStatus(3) ? "1" : "0");
         nlight = nlight + (model.NorthLightGroup.getPassageStatus(4) ? "1" : "0");
         nlight = nlight + (model.NorthLightGroup.getPassageStatus(5) ? "1" : "0");
         nlight = nlight + (model.NorthLightGroup.getPassageStatus(6) ? "1" : "0");
         nlight = nlight + (model.NorthLightGroup.getPassageStatus(7) ? "1" : "0");
         nlight = nlight + (model.NorthLightGroup.getPassageStatus(8) ? "1" : "0");
         
         nlight = nlight + (model.NorthLightGroup2.getPassageStatus(1) ? "1" : "0");
         nlight = nlight + (model.NorthLightGroup2.getPassageStatus(2) ? "1" : "0");
         nlight = nlight + (model.NorthLightGroup2.getPassageStatus(3) ? "1" : "0");
         nlight = nlight + (model.NorthLightGroup2.getPassageStatus(4) ? "1" : "0");
         nlight = nlight + (model.NorthLightGroup2.getPassageStatus(5) ? "1" : "0");
         nlight = nlight + (model.NorthLightGroup2.getPassageStatus(6) ? "1" : "0");
         nlight = nlight + (model.NorthLightGroup2.getPassageStatus(7) ? "1" : "0");
         nlight = nlight + (model.NorthLightGroup2.getPassageStatus(8) ? "1" : "0");
 
         //signalTab.setNlight(TranslatorSignalToDB(nlight, lightlist, "1"));
         signalTab.setNlight(nlight);
 
         String elight = "";
         elight = elight + (model.EastLightGroup.getPassageStatus(1) ? "1" : "0");
         elight = elight + (model.EastLightGroup.getPassageStatus(2) ? "1" : "0");
         elight = elight + (model.EastLightGroup.getPassageStatus(3) ? "1" : "0");
         elight = elight + (model.EastLightGroup.getPassageStatus(4) ? "1" : "0");
         elight = elight + (model.EastLightGroup.getPassageStatus(5) ? "1" : "0");
         elight = elight + (model.EastLightGroup.getPassageStatus(6) ? "1" : "0");
         elight = elight + (model.EastLightGroup.getPassageStatus(7) ? "1" : "0");
         elight = elight + (model.EastLightGroup.getPassageStatus(8) ? "1" : "0");
         
         elight = elight + (model.EastLightGroup2.getPassageStatus(1) ? "1" : "0");
         elight = elight + (model.EastLightGroup2.getPassageStatus(2) ? "1" : "0");
         elight = elight + (model.EastLightGroup2.getPassageStatus(3) ? "1" : "0");
         elight = elight + (model.EastLightGroup2.getPassageStatus(4) ? "1" : "0");
         elight = elight + (model.EastLightGroup2.getPassageStatus(5) ? "1" : "0");
         elight = elight + (model.EastLightGroup2.getPassageStatus(6) ? "1" : "0");
         elight = elight + (model.EastLightGroup2.getPassageStatus(7) ? "1" : "0");
         elight = elight + (model.EastLightGroup2.getPassageStatus(8) ? "1" : "0");
 
         //signalTab.setElight(TranslatorSignalToDB(elight, lightlist, "4"));
         signalTab.setElight(elight);
 
         String slight = "";
         slight = slight + (model.SouthLightGroup.getPassageStatus(1) ? "1" : "0");
         slight = slight + (model.SouthLightGroup.getPassageStatus(2) ? "1" : "0");
         slight = slight + (model.SouthLightGroup.getPassageStatus(3) ? "1" : "0");
         slight = slight + (model.SouthLightGroup.getPassageStatus(4) ? "1" : "0");
         slight = slight + (model.SouthLightGroup.getPassageStatus(5) ? "1" : "0");
         slight = slight + (model.SouthLightGroup.getPassageStatus(6) ? "1" : "0");
         slight = slight + (model.SouthLightGroup.getPassageStatus(7) ? "1" : "0");
         slight = slight + (model.SouthLightGroup.getPassageStatus(8) ? "1" : "0");
         
         slight = slight + (model.SouthLightGroup2.getPassageStatus(1) ? "1" : "0");
         slight = slight + (model.SouthLightGroup2.getPassageStatus(2) ? "1" : "0");
         slight = slight + (model.SouthLightGroup2.getPassageStatus(3) ? "1" : "0");
         slight = slight + (model.SouthLightGroup2.getPassageStatus(4) ? "1" : "0");
         slight = slight + (model.SouthLightGroup2.getPassageStatus(5) ? "1" : "0");
         slight = slight + (model.SouthLightGroup2.getPassageStatus(6) ? "1" : "0");
         slight = slight + (model.SouthLightGroup2.getPassageStatus(7) ? "1" : "0");
         slight = slight + (model.SouthLightGroup2.getPassageStatus(8) ? "1" : "0");
 
         //signalTab.setSlight(TranslatorSignalToDB(slight, lightlist, "7"));
         signalTab.setSlight(slight);
         
         String wlight = "";
         wlight = wlight + (model.WestLightGroup.getPassageStatus(1) ? "1" : "0");
         wlight = wlight + (model.WestLightGroup.getPassageStatus(2) ? "1" : "0");
         wlight = wlight + (model.WestLightGroup.getPassageStatus(3) ? "1" : "0");
         wlight = wlight + (model.WestLightGroup.getPassageStatus(4) ? "1" : "0");
         wlight = wlight + (model.WestLightGroup.getPassageStatus(5) ? "1" : "0");
         wlight = wlight + (model.WestLightGroup.getPassageStatus(6) ? "1" : "0");
         wlight = wlight + (model.WestLightGroup.getPassageStatus(7) ? "1" : "0");
         wlight = wlight + (model.WestLightGroup.getPassageStatus(8) ? "1" : "0");
         
         wlight = wlight + (model.WestLightGroup2.getPassageStatus(1) ? "1" : "0");
         wlight = wlight + (model.WestLightGroup2.getPassageStatus(2) ? "1" : "0");
         wlight = wlight + (model.WestLightGroup2.getPassageStatus(3) ? "1" : "0");
         wlight = wlight + (model.WestLightGroup2.getPassageStatus(4) ? "1" : "0");
         wlight = wlight + (model.WestLightGroup2.getPassageStatus(5) ? "1" : "0");
         wlight = wlight + (model.WestLightGroup2.getPassageStatus(6) ? "1" : "0");
         wlight = wlight + (model.WestLightGroup2.getPassageStatus(7) ? "1" : "0");
         wlight = wlight + (model.WestLightGroup2.getPassageStatus(8) ? "1" : "0");
 
         //signalTab.setWlight(TranslatorSignalToDB(wlight, lightlist, "A"));
         signalTab.setWlight(wlight);
         
         signalTab.setSeq(inumber);
         signalTab.setPhasename(String.valueOf(inumber));
         signalTab.setPhaseno(inumber);
         signalTab.setSignalscheme(signalscheme);
         signalstagetables.add(signalTab);
       }
       signalscheme.setSignalstagetables(signalstagetables);
       signalscheme.setavailable("1");
 
       signalscheme.setHaswrite("0");
       //System.out.println("*****####**** signalscheme update ready");
       new SignalschemeService().Update(signalscheme);
       //System.out.println("*****####**** signalscheme update complete");
       rtnmap.put("success", "ok");//System.out.println("ReadScheme 003");
     } else {
       rtnmap.put("success", "");//System.out.println("ReadScheme 004");
     }
 
     this.resultObj = new JSONObject(rtnmap);
     setResultObj(this.resultObj);
     //System.out.println("ReadScheme 005");
     return "connect";
   }
 
   private void clearsignalschemeflag(int id)
     throws Exception
   {
     String sql = "update signalscheme set haswrite = 0 where schemeid = " + String.valueOf(id);
     new CommonService().execSQL(sql);
   }
   private void clearsignalschemeflagbysig(int id) throws Exception {
     String sql = "update signalscheme set haswrite = 0 where sigid = " + String.valueOf(id);
     new CommonService().execSQL(sql);
   }
   private void clearsignaldayplanflagbysig(int id) throws Exception {
     String sql = "update signaldayplan set haswrite = 0 where sigid = " + String.valueOf(id);
     new CommonService().execSQL(sql);
   }
   private void clearsignalperiodflagbysig(int id) throws Exception {
     String sql = "update signalperiodschedule set haswrite = 0 where sigid = " + String.valueOf(id);
     new CommonService().execSQL(sql);
   }
   @SuppressWarnings("unchecked")
   public String WriteBrtPhaseSetting() throws Exception
   {
	   //System.out.println("WriteBrtPhaseSetting1");
	   int phase = Integer.valueOf(ServletActionContext.getRequest().getParameter("PHASEID")).intValue();
	   int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
	   String IP = "";
	   //System.out.println("WriteBrtPhaseSetting2");
	   if (ServletActionContext.getRequest().getParameter("IP") != null) 
	   {
		   IP = ServletActionContext.getRequest().getParameter("IP").toString();
	   }
	   if (IP.equals(""))Connect(Integer.valueOf(id));
	   else { ConnectByIP(IP);}
	   //System.out.println("WriteBrtPhaseSetting3");
	   Map map = new HashMap();
	   this.resultObj = JSONObject.parseObject(getJsonObjects());//System.out.println("WriteBrtPhaseSetting4");
	   JSONArray array = JSONArray.parseArray(this.resultObj.get("signalscheme").toString());
	   //System.out.println("WriteBrtPhaseSetting");
	   ownBRTPhaseSettingEntry BrtPhaseConfiguration = new ownBRTPhaseSettingEntry();
	   {
		   BrtPhaseConfiguration.phaseNo=phase;
		   for (Iterator iter = array.iterator(); iter.hasNext(); ) 
		   {
			   JSONObject jsonObject = (JSONObject)iter.next();
			   ownBRTPhaseSettingEntry.ownPhaseConfiguration e = BrtPhaseConfiguration.NewPhaseConfiguration();
 
			   e.PhaseGreenTime = Integer.parseInt(jsonObject.getString("greentime"));
			   e.YellowTime = Integer.parseInt(jsonObject.getString("yellowtime"));
			   e.GreenFlashTime = Integer.parseInt(jsonObject.getString("greenflashtime"));
			   e.YellowFlashTime = Integer.parseInt(jsonObject.getString("yellowflashtime"));
			   e.YellowHintAfterRedTime = Integer.parseInt(jsonObject.getString("redyellowHintTime"));
			   e.AllredTime = Integer.parseInt(jsonObject.getString("allredtime"));
			   e.PersonGreenTime = Integer.parseInt(jsonObject.getString("pedgreen"));
			   e.PersonGreenFlashTime = Integer.parseInt(jsonObject.getString("pedgreenflash"));
			   e.PersonEarlyOffTime = Integer.parseInt(jsonObject.getString("pedearlyend"));
			   e.PersonSlowOnTime = Integer.parseInt(jsonObject.getString("peddalay"));

			   String light = jsonObject.getString("nlight");
			   if (light != null)
			   {
				   e.NorthLightGroup.setPassageStgatus(1, light.substring(0, 1).equals("1"));
				   e.NorthLightGroup.setPassageStgatus(2, light.substring(1, 2).equals("1"));
				   e.NorthLightGroup.setPassageStgatus(3, light.substring(2, 3).equals("1"));
				   e.NorthLightGroup.setPassageStgatus(4, light.substring(3, 4).equals("1"));
				   e.NorthLightGroup.setPassageStgatus(5, light.substring(4, 5).equals("1"));
				   e.NorthLightGroup.setPassageStgatus(6, light.substring(5, 6).equals("1"));
				   e.NorthLightGroup.setPassageStgatus(7, light.substring(6, 7).equals("1"));
				   e.NorthLightGroup.setPassageStgatus(8, light.substring(7, 8).equals("1"));
				   
				   e.NorthLightGroup2.setPassageStgatus(1, light.substring(8, 9).equals("1"));
				   e.NorthLightGroup2.setPassageStgatus(2, light.substring(9, 10).equals("1"));
				   e.NorthLightGroup2.setPassageStgatus(3, light.substring(10, 11).equals("1"));
				   e.NorthLightGroup2.setPassageStgatus(4, light.substring(11, 12).equals("1"));
				   e.NorthLightGroup2.setPassageStgatus(5, light.substring(12, 13).equals("1"));
				   e.NorthLightGroup2.setPassageStgatus(6, light.substring(13, 14).equals("1"));
				   e.NorthLightGroup2.setPassageStgatus(7, light.substring(14, 15).equals("1"));
				   e.NorthLightGroup2.setPassageStgatus(8, light.substring(15, 16).equals("1"));
			   }
			   light = jsonObject.getString("elight");
			   if (light != null)
			   {
				   e.EastLightGroup.setPassageStgatus(1, light.substring(0, 1).equals("1"));
				   e.EastLightGroup.setPassageStgatus(2, light.substring(1, 2).equals("1"));
				   e.EastLightGroup.setPassageStgatus(3, light.substring(2, 3).equals("1"));
				   e.EastLightGroup.setPassageStgatus(4, light.substring(3, 4).equals("1"));
				   e.EastLightGroup.setPassageStgatus(5, light.substring(4, 5).equals("1"));
				   e.EastLightGroup.setPassageStgatus(6, light.substring(5, 6).equals("1"));
				   e.EastLightGroup.setPassageStgatus(7, light.substring(6, 7).equals("1"));
				   e.EastLightGroup.setPassageStgatus(8, light.substring(7, 8).equals("1"));
				   
				   e.EastLightGroup2.setPassageStgatus(1, light.substring(8, 9).equals("1"));
				   e.EastLightGroup2.setPassageStgatus(2, light.substring(9, 10).equals("1"));
				   e.EastLightGroup2.setPassageStgatus(3, light.substring(10, 11).equals("1"));
				   e.EastLightGroup2.setPassageStgatus(4, light.substring(11, 12).equals("1"));
				   e.EastLightGroup2.setPassageStgatus(5, light.substring(12, 13).equals("1"));
				   e.EastLightGroup2.setPassageStgatus(6, light.substring(13, 14).equals("1"));
				   e.EastLightGroup2.setPassageStgatus(7, light.substring(14, 15).equals("1"));
				   e.EastLightGroup2.setPassageStgatus(8, light.substring(15, 16).equals("1"));
			   }
			   light = jsonObject.getString("slight");
			   if (light != null)
			   {
				   e.SouthLightGroup.setPassageStgatus(1, light.substring(0, 1).equals("1"));
				   e.SouthLightGroup.setPassageStgatus(2, light.substring(1, 2).equals("1"));
				   e.SouthLightGroup.setPassageStgatus(3, light.substring(2, 3).equals("1"));
				   e.SouthLightGroup.setPassageStgatus(4, light.substring(3, 4).equals("1"));
				   e.SouthLightGroup.setPassageStgatus(5, light.substring(4, 5).equals("1"));
				   e.SouthLightGroup.setPassageStgatus(6, light.substring(5, 6).equals("1"));
				   e.SouthLightGroup.setPassageStgatus(7, light.substring(6, 7).equals("1"));
				   e.SouthLightGroup.setPassageStgatus(8, light.substring(7, 8).equals("1"));
				   
				   e.SouthLightGroup2.setPassageStgatus(1, light.substring(8, 9).equals("1"));
				   e.SouthLightGroup2.setPassageStgatus(2, light.substring(9, 10).equals("1"));
				   e.SouthLightGroup2.setPassageStgatus(3, light.substring(10, 11).equals("1"));
				   e.SouthLightGroup2.setPassageStgatus(4, light.substring(11, 12).equals("1"));
				   e.SouthLightGroup2.setPassageStgatus(5, light.substring(12, 13).equals("1"));
				   e.SouthLightGroup2.setPassageStgatus(6, light.substring(13, 14).equals("1"));
				   e.SouthLightGroup2.setPassageStgatus(7, light.substring(14, 15).equals("1"));
				   e.SouthLightGroup2.setPassageStgatus(8, light.substring(15, 16).equals("1"));
			   }
			   light = jsonObject.getString("wlight");
			   if (light != null)
			   {
				   e.WestLightGroup.setPassageStgatus(1, light.substring(0, 1).equals("1"));
				   e.WestLightGroup.setPassageStgatus(2, light.substring(1, 2).equals("1"));
				   e.WestLightGroup.setPassageStgatus(3, light.substring(2, 3).equals("1"));
				   e.WestLightGroup.setPassageStgatus(4, light.substring(3, 4).equals("1"));
				   e.WestLightGroup.setPassageStgatus(5, light.substring(4, 5).equals("1"));
				   e.WestLightGroup.setPassageStgatus(6, light.substring(5, 6).equals("1"));
				   e.WestLightGroup.setPassageStgatus(7, light.substring(6, 7).equals("1"));
				   e.WestLightGroup.setPassageStgatus(8, light.substring(7, 8).equals("1"));
				   
				   e.WestLightGroup2.setPassageStgatus(1, light.substring(8, 9).equals("1"));
				   e.WestLightGroup2.setPassageStgatus(2, light.substring(9, 10).equals("1"));
				   e.WestLightGroup2.setPassageStgatus(3, light.substring(10, 11).equals("1"));
				   e.WestLightGroup2.setPassageStgatus(4, light.substring(11, 12).equals("1"));
				   e.WestLightGroup2.setPassageStgatus(5, light.substring(12, 13).equals("1"));
				   e.WestLightGroup2.setPassageStgatus(6, light.substring(13, 14).equals("1"));
				   e.WestLightGroup2.setPassageStgatus(7, light.substring(14, 15).equals("1"));
				   e.WestLightGroup2.setPassageStgatus(8, light.substring(15, 16).equals("1"));
			   }
 
			   BrtPhaseConfiguration.PhaseConfigurations.add(e);
		   }
	   }
	   Thread.sleep(300L);
	   Map rtnmap = new HashMap();
	   System.out.println("setBRTPhaseSetting");
	   ownBRTPhaseSettingSetAnswer rtn = this.signal.setBRTPhaseSetting(BrtPhaseConfiguration);
	   System.out.println("setBRTPhaseSetting ret");
	   if (rtn.getSucceed()) 
	   {
		   rtnmap.put("success", "ok");
		   //clearsignalschemeflag(schemeid);
		   WriteCommunicationLog(this.signal.getIP() + "信号机BRT相位下发设置");
	   } 
	   else 
	   {
		   rtnmap.put("success", "");
	   }
 
	   this.resultObj = new JSONObject(rtnmap);
	   setResultObj(this.resultObj);
	   return "connect";

   }
   public String WriteScheme2() throws Exception
   {
	   int schemeid = Integer.valueOf(ServletActionContext.getRequest().getParameter("SCHEMEID")).intValue();
	   int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
	   int controlmode=Integer.valueOf(ServletActionContext.getRequest().getParameter("CTRLMODE")).intValue();

	   String IP = "";
	   if (ServletActionContext.getRequest().getParameter("IP") != null) 
	   {
		   IP = ServletActionContext.getRequest().getParameter("IP").toString();
	   }
	   if (IP.equals(""))Connect(Integer.valueOf(id));
	   else { ConnectByIP(IP);}
	   this.resultObj = JSONObject.parseObject(getJsonObjects());
	   Map map = new HashMap();
	   for (Iterator iter = this.resultObj.keySet().iterator(); iter.hasNext(); ) 
	   {
	       String key = (String)iter.next();
	       map.put(key, this.resultObj.get(key));
	   }

	   JSONArray array = JSONArray.parseArray(map.get("signalscheme").toString());
	   ownControlSchemeConfigurationEntry ControlSchemeConfiguration = new ownControlSchemeConfigurationEntry();
	   int mode = controlmode;
	   ownControlSchemeConfigurationEntry.ownControlSchemeControlMode QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.IndexOf(0);

	   Signalscheme signalscheme = new SignalschemeService().FindById(Integer.valueOf(schemeid));
	   
	   if (mode == 1) 
	   {
		   QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.Timing;
	   } 
	   else if (mode == 2) 
	   {
		   QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.Sensing;
		   //ControlSchemeConfiguration.SchemeNo = signalscheme.getSchemeno(); //schemeid;
	   } 
	   else if (mode == 3) 
	   {
		   QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.LineCoordination;
		   //ControlSchemeConfiguration.SchemeNo = signalscheme.getSchemeno(); //schemeid;
	   } 
	   else if (mode == 4) 
	   {
		   QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.RegionalCoordination;
		   //ControlSchemeConfiguration.SchemeNo = signalscheme.getSchemeno(); //schemeid;
	   } 
	   else if (mode == 5) 
	   {
		   QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.AdaptiveControl;
		   //ControlSchemeConfiguration.SchemeNo = signalscheme.getSchemeno(); //schemeid;
	   } 
	   else if (mode == 6) 
	   {
		   QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.LineCoordinationInduction;
		   //ControlSchemeConfiguration.SchemeNo = signalscheme.getSchemeno(); //schemeid;
	   }
	   else if (mode == 7) 
	   {
		   QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.TrainPriority;
		   //ControlSchemeConfiguration.SchemeNo = signalscheme.getSchemeno(); //schemeid;
	   }
	   if(schemeid == 0)ControlSchemeConfiguration.SchemeNo = 0;
	   else ControlSchemeConfiguration.SchemeNo = signalscheme.getSchemeno(); //schemeid;
	   int ischemeId = ControlSchemeConfiguration.SchemeNo;
	   ControlSchemeConfiguration.ControlMode = QueryMode;
	   //if ((signalscheme.getavailable().equals("1")) && (!signalscheme.getSignalstagetables().isEmpty())) 
	   {
		   for (Iterator iter = array.iterator(); iter.hasNext(); ) 
		   {
			   JSONObject jsonObject = (JSONObject)iter.next();
			   ownControlSchemeConfigurationEntry.ownPhaseConfiguration e = ControlSchemeConfiguration.NewPhaseConfiguration();
 
			   e.PhaseGreenTime = Integer.parseInt(jsonObject.getString("greentime"));
			   e.MinimumGreen = Integer.parseInt(jsonObject.getString("mingreen"));
			   e.MaximumGreen = Integer.parseInt(jsonObject.getString("maxgreen"));
			   e.InductionInterval=Integer.parseInt(jsonObject.getString("senseinterval"));
			   e.CoordinationPhase = Integer.parseInt(jsonObject.getString("iscoor"))==1?true:false;
			   e.PhaseDifference = Integer.parseInt(jsonObject.getString("coortime"));
			   e.YellowTime = Integer.parseInt(jsonObject.getString("yellowtime"));
			   e.GreenFlashTime = Integer.parseInt(jsonObject.getString("greenflashtime"));
			   e.YellowFlashTime = Integer.parseInt(jsonObject.getString("yellowflashtime"));
			   e.ExtinguishedYellow = Integer.parseInt(jsonObject.getString("redyellowHintTime"));
			   e.RedTime = Integer.parseInt(jsonObject.getString("allredtime"));
			   e.PedestrianGreenTime = Integer.parseInt(jsonObject.getString("pedgreen"));
			   e.PedestrianGreenFlashTime = Integer.parseInt(jsonObject.getString("pedgreenflash"));
			   e.PedestrianEarlyTime = Integer.parseInt(jsonObject.getString("pedearlyend"));
			   e.PedestrianSlowTime = Integer.parseInt(jsonObject.getString("peddalay"));
			   e.PedestrianButtonActivated = jsonObject.getString("personbutton").equals("1");
			   e.IsMainPhase = jsonObject.getString("isMain").equals("1");
			   e.StepPhaseAdjustment = Integer.parseInt(jsonObject.getString("phaseAdjustStep"));
			   e.AccumulatedMaxFrequency = Integer.parseInt(jsonObject.getString("maxcount"));

			   String light = jsonObject.getString("nlight");
			   if (light != null)
			   {
				   e.NorthLightGroup.setPassageStgatus(1, light.substring(0, 1).equals("1"));
				   e.NorthLightGroup.setPassageStgatus(2, light.substring(1, 2).equals("1"));
				   e.NorthLightGroup.setPassageStgatus(3, light.substring(2, 3).equals("1"));
				   e.NorthLightGroup.setPassageStgatus(4, light.substring(3, 4).equals("1"));
				   e.NorthLightGroup.setPassageStgatus(5, light.substring(4, 5).equals("1"));
				   e.NorthLightGroup.setPassageStgatus(6, light.substring(5, 6).equals("1"));
				   e.NorthLightGroup.setPassageStgatus(7, light.substring(6, 7).equals("1"));
				   e.NorthLightGroup.setPassageStgatus(8, light.substring(7, 8).equals("1"));
				   
				   e.NorthLightGroup2.setPassageStgatus(1, light.substring(8, 9).equals("1"));
				   e.NorthLightGroup2.setPassageStgatus(2, light.substring(9, 10).equals("1"));
				   e.NorthLightGroup2.setPassageStgatus(3, light.substring(10, 11).equals("1"));
				   e.NorthLightGroup2.setPassageStgatus(4, light.substring(11, 12).equals("1"));
				   e.NorthLightGroup2.setPassageStgatus(5, light.substring(12, 13).equals("1"));
				   e.NorthLightGroup2.setPassageStgatus(6, light.substring(13, 14).equals("1"));
				   e.NorthLightGroup2.setPassageStgatus(7, light.substring(14, 15).equals("1"));
				   e.NorthLightGroup2.setPassageStgatus(8, light.substring(15, 16).equals("1"));
			   }
			   light = jsonObject.getString("elight");
			   if (light != null)
			   {
				   e.EastLightGroup.setPassageStgatus(1, light.substring(0, 1).equals("1"));
				   e.EastLightGroup.setPassageStgatus(2, light.substring(1, 2).equals("1"));
				   e.EastLightGroup.setPassageStgatus(3, light.substring(2, 3).equals("1"));
				   e.EastLightGroup.setPassageStgatus(4, light.substring(3, 4).equals("1"));
				   e.EastLightGroup.setPassageStgatus(5, light.substring(4, 5).equals("1"));
				   e.EastLightGroup.setPassageStgatus(6, light.substring(5, 6).equals("1"));
				   e.EastLightGroup.setPassageStgatus(7, light.substring(6, 7).equals("1"));
				   e.EastLightGroup.setPassageStgatus(8, light.substring(7, 8).equals("1"));
				   
				   e.EastLightGroup2.setPassageStgatus(1, light.substring(8, 9).equals("1"));
				   e.EastLightGroup2.setPassageStgatus(2, light.substring(9, 10).equals("1"));
				   e.EastLightGroup2.setPassageStgatus(3, light.substring(10, 11).equals("1"));
				   e.EastLightGroup2.setPassageStgatus(4, light.substring(11, 12).equals("1"));
				   e.EastLightGroup2.setPassageStgatus(5, light.substring(12, 13).equals("1"));
				   e.EastLightGroup2.setPassageStgatus(6, light.substring(13, 14).equals("1"));
				   e.EastLightGroup2.setPassageStgatus(7, light.substring(14, 15).equals("1"));
				   e.EastLightGroup2.setPassageStgatus(8, light.substring(15, 16).equals("1"));
			   }
			   light = jsonObject.getString("slight");
			   if (light != null)
			   {
				   e.SouthLightGroup.setPassageStgatus(1, light.substring(0, 1).equals("1"));
				   e.SouthLightGroup.setPassageStgatus(2, light.substring(1, 2).equals("1"));
				   e.SouthLightGroup.setPassageStgatus(3, light.substring(2, 3).equals("1"));
				   e.SouthLightGroup.setPassageStgatus(4, light.substring(3, 4).equals("1"));
				   e.SouthLightGroup.setPassageStgatus(5, light.substring(4, 5).equals("1"));
				   e.SouthLightGroup.setPassageStgatus(6, light.substring(5, 6).equals("1"));
				   e.SouthLightGroup.setPassageStgatus(7, light.substring(6, 7).equals("1"));
				   e.SouthLightGroup.setPassageStgatus(8, light.substring(7, 8).equals("1"));
				   
				   e.SouthLightGroup2.setPassageStgatus(1, light.substring(8, 9).equals("1"));
				   e.SouthLightGroup2.setPassageStgatus(2, light.substring(9, 10).equals("1"));
				   e.SouthLightGroup2.setPassageStgatus(3, light.substring(10, 11).equals("1"));
				   e.SouthLightGroup2.setPassageStgatus(4, light.substring(11, 12).equals("1"));
				   e.SouthLightGroup2.setPassageStgatus(5, light.substring(12, 13).equals("1"));
				   e.SouthLightGroup2.setPassageStgatus(6, light.substring(13, 14).equals("1"));
				   e.SouthLightGroup2.setPassageStgatus(7, light.substring(14, 15).equals("1"));
				   e.SouthLightGroup2.setPassageStgatus(8, light.substring(15, 16).equals("1"));
			   }
			   light = jsonObject.getString("wlight");
			   if (light != null)
			   {
				   e.WestLightGroup.setPassageStgatus(1, light.substring(0, 1).equals("1"));
				   e.WestLightGroup.setPassageStgatus(2, light.substring(1, 2).equals("1"));
				   e.WestLightGroup.setPassageStgatus(3, light.substring(2, 3).equals("1"));
				   e.WestLightGroup.setPassageStgatus(4, light.substring(3, 4).equals("1"));
				   e.WestLightGroup.setPassageStgatus(5, light.substring(4, 5).equals("1"));
				   e.WestLightGroup.setPassageStgatus(6, light.substring(5, 6).equals("1"));
				   e.WestLightGroup.setPassageStgatus(7, light.substring(6, 7).equals("1"));
				   e.WestLightGroup.setPassageStgatus(8, light.substring(7, 8).equals("1"));
				   
				   e.WestLightGroup2.setPassageStgatus(1, light.substring(8, 9).equals("1"));
				   e.WestLightGroup2.setPassageStgatus(2, light.substring(9, 10).equals("1"));
				   e.WestLightGroup2.setPassageStgatus(3, light.substring(10, 11).equals("1"));
				   e.WestLightGroup2.setPassageStgatus(4, light.substring(11, 12).equals("1"));
				   e.WestLightGroup2.setPassageStgatus(5, light.substring(12, 13).equals("1"));
				   e.WestLightGroup2.setPassageStgatus(6, light.substring(13, 14).equals("1"));
				   e.WestLightGroup2.setPassageStgatus(7, light.substring(14, 15).equals("1"));
				   e.WestLightGroup2.setPassageStgatus(8, light.substring(15, 16).equals("1"));
			   }
 
			   ControlSchemeConfiguration.PhaseConfigurations.add(e);
		   }
	   }
	   Thread.sleep(300L);
	   Map rtnmap = new HashMap();
	   ownControlSchemeConfigurationSetAnswer rtn = this.signal.setControlSchemeConfiguration(ControlSchemeConfiguration);
	   // if (rtn.getSucceed())
                       if(rtn.getSucceedWithIndex(ischemeId))
	   {
		   rtnmap.put("success", "ok");
		   //rtnmap.put("success", "");
		   //clearsignalschemeflag(schemeid);
		   WriteCommunicationLog(this.signal.getIP() + "信号机方案下发设置");
	   } 
	   else 
	   {
		   rtnmap.put("success", "");
	   }
 
	   this.resultObj = new JSONObject(rtnmap);
	   setResultObj(this.resultObj);
	   return "connect";
   }
   public String WriteScheme3() throws Exception
   {
	   int schemeid = Integer.valueOf(ServletActionContext.getRequest().getParameter("SCHEMEID")).intValue();
	   int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
	   int controlmode=Integer.valueOf(ServletActionContext.getRequest().getParameter("CTRLMODE")).intValue();

	   String IP = "";
	   if (ServletActionContext.getRequest().getParameter("IP") != null) 
	   {
		   IP = ServletActionContext.getRequest().getParameter("IP").toString();
	   }
	   if (IP.equals(""))Connect(Integer.valueOf(id));
	   else { ConnectByIP(IP);}
	   this.resultObj = JSONObject.parseObject(getJsonObjects());
	   Map map = new HashMap();
	   for (Iterator iter = this.resultObj.keySet().iterator(); iter.hasNext(); ) 
	   {
	       String key = (String)iter.next();
	       map.put(key, this.resultObj.get(key));
	   }

	   JSONArray array = JSONArray.parseArray(map.get("signalscheme").toString());
	   ownControlSchemeConfigurationEntry ControlSchemeConfiguration = new ownControlSchemeConfigurationEntry();
	   int mode = controlmode;
	   ownControlSchemeConfigurationEntry.ownControlSchemeControlMode QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.IndexOf(0);

	   Signalscheme signalscheme = new SignalschemeService().FindById(Integer.valueOf(schemeid));
	   int startIndex=getSchemeIdStartIndex(mode);
	   if (mode == 1) 
	   {
		   QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.Timing;
	   } 
	   else if (mode == 2) 
	   {
		   QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.Sensing;
		   //ControlSchemeConfiguration.SchemeNo = signalscheme.getSchemeno(); //schemeid;
	   } 
	   else if (mode == 3) 
	   {
		   QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.LineCoordination;
		   //ControlSchemeConfiguration.SchemeNo = signalscheme.getSchemeno(); //schemeid;
	   } 
	   else if (mode == 4) 
	   {
		   QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.RegionalCoordination;
		   //ControlSchemeConfiguration.SchemeNo = signalscheme.getSchemeno(); //schemeid;
	   } 
	   else if (mode == 5) 
	   {
		   QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.AdaptiveControl;
		   //ControlSchemeConfiguration.SchemeNo = signalscheme.getSchemeno(); //schemeid;
	   } 
	   else if (mode == 6) 
	   {
		   QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.LineCoordinationInduction;
		   //ControlSchemeConfiguration.SchemeNo = signalscheme.getSchemeno(); //schemeid;
	   }
	   else if (mode == 7) 
	   {
		   QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.TrainPriority;
		   //ControlSchemeConfiguration.SchemeNo = signalscheme.getSchemeno(); //schemeid;
	   }
	   if(schemeid == 0)ControlSchemeConfiguration.SchemeNo = 0;
	   else ControlSchemeConfiguration.SchemeNo = signalscheme.getSchemeno(); //schemeid;
	   int ischemeId = ControlSchemeConfiguration.SchemeNo;
	   ischemeId = ischemeId - startIndex + 1;
	   ControlSchemeConfiguration.ControlMode = QueryMode;
	   //if ((signalscheme.getavailable().equals("1")) && (!signalscheme.getSignalstagetables().isEmpty())) 
	   {
		   for (Iterator iter = array.iterator(); iter.hasNext(); ) 
		   {
			   JSONObject jsonObject = (JSONObject)iter.next();
			   ownControlSchemeConfigurationEntry.ownPhaseConfiguration e = ControlSchemeConfiguration.NewPhaseConfiguration();
 
			   e.PhaseGreenTime = Integer.parseInt(jsonObject.getString("greentime"));
			   e.MinimumGreen = Integer.parseInt(jsonObject.getString("mingreen"));
			   e.MaximumGreen = Integer.parseInt(jsonObject.getString("maxgreen"));
			   e.InductionInterval=Integer.parseInt(jsonObject.getString("senseinterval"));
			   e.CoordinationPhase = Integer.parseInt(jsonObject.getString("iscoor"))==1?true:false;
			   e.PhaseDifference = Integer.parseInt(jsonObject.getString("coortime"));
			   e.YellowTime = Integer.parseInt(jsonObject.getString("yellowtime"));
			   e.GreenFlashTime = Integer.parseInt(jsonObject.getString("greenflashtime"));
			   e.YellowFlashTime = Integer.parseInt(jsonObject.getString("yellowflashtime"));
			   e.ExtinguishedYellow = Integer.parseInt(jsonObject.getString("redyellowHintTime"));
			   e.RedTime = Integer.parseInt(jsonObject.getString("allredtime"));
			   e.PedestrianGreenTime = Integer.parseInt(jsonObject.getString("pedgreen"));
			   e.PedestrianGreenFlashTime = Integer.parseInt(jsonObject.getString("pedgreenflash"));
			   e.PedestrianEarlyTime = Integer.parseInt(jsonObject.getString("pedearlyend"));
			   e.PedestrianSlowTime = Integer.parseInt(jsonObject.getString("peddalay"));
			   e.PedestrianButtonActivated = jsonObject.getString("personbutton").equals("1");
			   e.IsMainPhase = jsonObject.getString("isMain").equals("1");
			   e.StepPhaseAdjustment = Integer.parseInt(jsonObject.getString("phaseAdjustStep"));
			   e.AccumulatedMaxFrequency = Integer.parseInt(jsonObject.getString("maxcount"));

			   String light = jsonObject.getString("nlight");
			   if (light != null)
			   {
				   e.NorthLightGroup.setPassageStgatus(1, light.substring(0, 1).equals("1"));
				   e.NorthLightGroup.setPassageStgatus(2, light.substring(1, 2).equals("1"));
				   e.NorthLightGroup.setPassageStgatus(3, light.substring(2, 3).equals("1"));
				   e.NorthLightGroup.setPassageStgatus(4, light.substring(3, 4).equals("1"));
				   e.NorthLightGroup.setPassageStgatus(5, light.substring(4, 5).equals("1"));
				   e.NorthLightGroup.setPassageStgatus(6, light.substring(5, 6).equals("1"));
				   e.NorthLightGroup.setPassageStgatus(7, light.substring(6, 7).equals("1"));
				   e.NorthLightGroup.setPassageStgatus(8, light.substring(7, 8).equals("1"));
				   
				   e.NorthLightGroup2.setPassageStgatus(1, light.substring(8, 9).equals("1"));
				   e.NorthLightGroup2.setPassageStgatus(2, light.substring(9, 10).equals("1"));
				   e.NorthLightGroup2.setPassageStgatus(3, light.substring(10, 11).equals("1"));
				   e.NorthLightGroup2.setPassageStgatus(4, light.substring(11, 12).equals("1"));
				   e.NorthLightGroup2.setPassageStgatus(5, light.substring(12, 13).equals("1"));
				   e.NorthLightGroup2.setPassageStgatus(6, light.substring(13, 14).equals("1"));
				   e.NorthLightGroup2.setPassageStgatus(7, light.substring(14, 15).equals("1"));
				   e.NorthLightGroup2.setPassageStgatus(8, light.substring(15, 16).equals("1"));
			   }
			   light = jsonObject.getString("elight");
			   if (light != null)
			   {
				   e.EastLightGroup.setPassageStgatus(1, light.substring(0, 1).equals("1"));
				   e.EastLightGroup.setPassageStgatus(2, light.substring(1, 2).equals("1"));
				   e.EastLightGroup.setPassageStgatus(3, light.substring(2, 3).equals("1"));
				   e.EastLightGroup.setPassageStgatus(4, light.substring(3, 4).equals("1"));
				   e.EastLightGroup.setPassageStgatus(5, light.substring(4, 5).equals("1"));
				   e.EastLightGroup.setPassageStgatus(6, light.substring(5, 6).equals("1"));
				   e.EastLightGroup.setPassageStgatus(7, light.substring(6, 7).equals("1"));
				   e.EastLightGroup.setPassageStgatus(8, light.substring(7, 8).equals("1"));
				   
				   e.EastLightGroup2.setPassageStgatus(1, light.substring(8, 9).equals("1"));
				   e.EastLightGroup2.setPassageStgatus(2, light.substring(9, 10).equals("1"));
				   e.EastLightGroup2.setPassageStgatus(3, light.substring(10, 11).equals("1"));
				   e.EastLightGroup2.setPassageStgatus(4, light.substring(11, 12).equals("1"));
				   e.EastLightGroup2.setPassageStgatus(5, light.substring(12, 13).equals("1"));
				   e.EastLightGroup2.setPassageStgatus(6, light.substring(13, 14).equals("1"));
				   e.EastLightGroup2.setPassageStgatus(7, light.substring(14, 15).equals("1"));
				   e.EastLightGroup2.setPassageStgatus(8, light.substring(15, 16).equals("1"));
			   }
			   light = jsonObject.getString("slight");
			   if (light != null)
			   {
				   e.SouthLightGroup.setPassageStgatus(1, light.substring(0, 1).equals("1"));
				   e.SouthLightGroup.setPassageStgatus(2, light.substring(1, 2).equals("1"));
				   e.SouthLightGroup.setPassageStgatus(3, light.substring(2, 3).equals("1"));
				   e.SouthLightGroup.setPassageStgatus(4, light.substring(3, 4).equals("1"));
				   e.SouthLightGroup.setPassageStgatus(5, light.substring(4, 5).equals("1"));
				   e.SouthLightGroup.setPassageStgatus(6, light.substring(5, 6).equals("1"));
				   e.SouthLightGroup.setPassageStgatus(7, light.substring(6, 7).equals("1"));
				   e.SouthLightGroup.setPassageStgatus(8, light.substring(7, 8).equals("1"));
				   
				   e.SouthLightGroup2.setPassageStgatus(1, light.substring(8, 9).equals("1"));
				   e.SouthLightGroup2.setPassageStgatus(2, light.substring(9, 10).equals("1"));
				   e.SouthLightGroup2.setPassageStgatus(3, light.substring(10, 11).equals("1"));
				   e.SouthLightGroup2.setPassageStgatus(4, light.substring(11, 12).equals("1"));
				   e.SouthLightGroup2.setPassageStgatus(5, light.substring(12, 13).equals("1"));
				   e.SouthLightGroup2.setPassageStgatus(6, light.substring(13, 14).equals("1"));
				   e.SouthLightGroup2.setPassageStgatus(7, light.substring(14, 15).equals("1"));
				   e.SouthLightGroup2.setPassageStgatus(8, light.substring(15, 16).equals("1"));
			   }
			   light = jsonObject.getString("wlight");
			   if (light != null)
			   {
				   e.WestLightGroup.setPassageStgatus(1, light.substring(0, 1).equals("1"));
				   e.WestLightGroup.setPassageStgatus(2, light.substring(1, 2).equals("1"));
				   e.WestLightGroup.setPassageStgatus(3, light.substring(2, 3).equals("1"));
				   e.WestLightGroup.setPassageStgatus(4, light.substring(3, 4).equals("1"));
				   e.WestLightGroup.setPassageStgatus(5, light.substring(4, 5).equals("1"));
				   e.WestLightGroup.setPassageStgatus(6, light.substring(5, 6).equals("1"));
				   e.WestLightGroup.setPassageStgatus(7, light.substring(6, 7).equals("1"));
				   e.WestLightGroup.setPassageStgatus(8, light.substring(7, 8).equals("1"));
				   
				   e.WestLightGroup2.setPassageStgatus(1, light.substring(8, 9).equals("1"));
				   e.WestLightGroup2.setPassageStgatus(2, light.substring(9, 10).equals("1"));
				   e.WestLightGroup2.setPassageStgatus(3, light.substring(10, 11).equals("1"));
				   e.WestLightGroup2.setPassageStgatus(4, light.substring(11, 12).equals("1"));
				   e.WestLightGroup2.setPassageStgatus(5, light.substring(12, 13).equals("1"));
				   e.WestLightGroup2.setPassageStgatus(6, light.substring(13, 14).equals("1"));
				   e.WestLightGroup2.setPassageStgatus(7, light.substring(14, 15).equals("1"));
				   e.WestLightGroup2.setPassageStgatus(8, light.substring(15, 16).equals("1"));
			   }
 
			   ControlSchemeConfiguration.PhaseConfigurations.add(e);
		   }
	   }
	   Thread.sleep(300L);
	   Map rtnmap = new HashMap();
	   ownControlSchemeConfigurationSetAnswer rtn = this.signal.setControlSchemeConfiguration(ControlSchemeConfiguration);
	   // if (rtn.getSucceed())
                       if(rtn.getSucceedWithIndex(ischemeId))
	   {
		   rtnmap.put("success", "ok");
		   //rtnmap.put("success", "");
		   //clearsignalschemeflag(schemeid);
		   WriteCommunicationLog(this.signal.getIP() + "信号机方案下发设置");
	   } 
	   else 
	   {
		   rtnmap.put("success", "");
	   }
 
	   this.resultObj = new JSONObject(rtnmap);
	   setResultObj(this.resultObj);
	   return "connect";
   }
   public String WriteScheme() throws Exception
   {
	   int schemeid = Integer.valueOf(ServletActionContext.getRequest().getParameter("SCHEMEID")).intValue();
	   int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
 
	   String IP = "";
	   if (ServletActionContext.getRequest().getParameter("IP") != null) 
	   {
		   IP = ServletActionContext.getRequest().getParameter("IP").toString();
	   }
	   if (IP.equals(""))Connect(Integer.valueOf(id));
	   else { ConnectByIP(IP);}
 
	   List lightlist = new SignallightsService().FindBySingalId(Integer.valueOf(id));
	   Signalscheme signalscheme = new SignalschemeService().FindById(Integer.valueOf(schemeid));
	   Integer inumber = Integer.valueOf(0);
 
	   int[] schemecount = new int[6];
 
	   ownSignalBaseInformationEntry prtn = this.signal.getSignalBaseInformation(new ownCmdSignalBaseInformation.ownSignalBaseInformationCommand[] { 
       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.configuredTimingSchemeCount, 
       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.configuredInductionSchemeCount, 
       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.configuredCoordinationSchemeCount, 
       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.configuredAreaCoordinationSchemeCount, 
       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.configuredAdaptiveSchemeCount, 
       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.configuredCoordinationInductionSchemeCount });
 
	   if (prtn.getSucceed()) 
	   {
		   schemecount[0] = prtn.configuredTimingSchemeCount;
		   schemecount[1] = prtn.configuredInductionSchemeCount;
		   schemecount[2] = prtn.configuredCoordinationSchemeCount;
		   schemecount[3] = prtn.configuredAreaCoordinationSchemeCount;
		   schemecount[4] = prtn.configuredAdaptiveSchemeCount;
		   schemecount[5] = prtn.configuredCoordinationInductionSchemeCount;
	   }
 
	   Integer SchemeNo = Integer.valueOf(signalscheme.getSchemeno() == null ? 0 : signalscheme.getSchemeno().intValue());
	   if (signalscheme.getHaswrite().equals("2")) 
	   {
		   SchemeNo = Integer.valueOf(0);
	   }
	   ownControlSchemeConfigurationEntry ControlSchemeConfiguration = new ownControlSchemeConfigurationEntry();
	   int mode = signalscheme.getControlmode().intValue();
	   ownControlSchemeConfigurationEntry.ownControlSchemeControlMode QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.IndexOf(0);
	   if (mode == 1) 
	   {
		   QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.Timing;
		   ControlSchemeConfiguration.SchemeNo = (SchemeNo.intValue() > schemecount[0] ? 0 : SchemeNo.intValue());
	   } 
	   else if (mode == 2) 
	   {
		   QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.Sensing;
		   ControlSchemeConfiguration.SchemeNo = (SchemeNo.intValue() > schemecount[1] ? 0 : SchemeNo.intValue());
	   } 
	   else if (mode == 3) 
	   {
		   QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.LineCoordination;
		   ControlSchemeConfiguration.SchemeNo = (SchemeNo.intValue() > schemecount[2] ? 0 : SchemeNo.intValue());
	   } 
	   else if (mode == 4) 
	   {
		   QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.RegionalCoordination;
		   ControlSchemeConfiguration.SchemeNo = (SchemeNo.intValue() > schemecount[3] ? 0 : SchemeNo.intValue());
	   } 
	   else if (mode == 5) 
	   {
		   QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.AdaptiveControl;
		   ControlSchemeConfiguration.SchemeNo = (SchemeNo.intValue() > schemecount[4] ? 0 : SchemeNo.intValue());
	   } 
	   else if (mode == 6) 
	   {
		   QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.LineCoordinationInduction;
		   ControlSchemeConfiguration.SchemeNo = (SchemeNo.intValue() > schemecount[5] ? 0 : SchemeNo.intValue());
	   }
	   ControlSchemeConfiguration.ControlMode = QueryMode;
 
	   if ((signalscheme.getavailable().equals("1")) && (!signalscheme.getSignalstagetables().isEmpty())) 
	   {
		   for (Iterator iter = signalscheme.getSignalstagetables().iterator(); iter.hasNext(); ) 
		   {
			   Signalstagetable jsonObject = (Signalstagetable)iter.next();
			   ownControlSchemeConfigurationEntry.ownPhaseConfiguration e = ControlSchemeConfiguration.NewPhaseConfiguration();
 
			   if (jsonObject.getGreentime() != null) 
			   {
				   e.PhaseGreenTime = jsonObject.getGreentime().intValue();
			   }
 
			   if (jsonObject.getMingreen() != null) 
			   {
				   e.MinimumGreen = jsonObject.getMingreen().intValue();
			   }
			   if (jsonObject.getMaxgreen() != null) 
			   {
				   e.MaximumGreen = jsonObject.getMaxgreen().intValue();
			   }
			   if (jsonObject.getSenseinterval() != null) 
			   {
				   e.InductionInterval = jsonObject.getSenseinterval().intValue();
			   }
 
			   if (jsonObject.getIscoor() != null) 
			   {
				   e.CoordinationPhase = jsonObject.getIscoor().equals("1");
				   e.PhaseDifference = (jsonObject.getCoortime() == null ? 0 : jsonObject.getCoortime().intValue());
			   }
 
			   if (jsonObject.getYellowtime() != null) 
			   {
				   e.YellowTime = jsonObject.getYellowtime().intValue();
			   }
			   if (jsonObject.getGreenflashtime() != null) 
			   {
				   e.GreenFlashTime = jsonObject.getGreenflashtime().intValue();
			   }
			   if (jsonObject.getYellowFlashTime() != null) 
			   {
				   e.YellowFlashTime = jsonObject.getYellowFlashTime().intValue();
			   }
			   if (jsonObject.getRedyellowHintTime() != null) 
			   {
				   e.ExtinguishedYellow = jsonObject.getGreenflashtime().intValue();
			   }
			   if (jsonObject.getAllredtime() != null) 
			   {
				   e.RedTime = jsonObject.getAllredtime().intValue();
			   }
			   if (jsonObject.getPedgreen() != null) 
			   {
				   e.PedestrianGreenTime = jsonObject.getPedgreen().intValue();
			   }
			   if (jsonObject.getPedgreenflash() != null) 
			   {
				   e.PedestrianGreenFlashTime = jsonObject.getPedgreenflash().intValue();
			   }
			   if (jsonObject.getPeddalay() != null) 
			   {
				   e.PedestrianEarlyTime = jsonObject.getPeddalay().intValue();
			   }
			   if (jsonObject.getPedearlyend() != null) 
			   {
				   e.PedestrianSlowTime = jsonObject.getPedearlyend().intValue();
			   }
			   if (jsonObject.getPersonbutton() != null) e.PedestrianButtonActivated = (jsonObject.getPersonbutton().equals("1"));
			   else { e.PedestrianButtonActivated = false;}
			   if (jsonObject.getRedyellowHintTime() != null) {e.ExtinguishedYellow = jsonObject.getRedyellowHintTime().intValue();}
			   if (jsonObject.getIsMain() != null) e.IsMainPhase = (jsonObject.getIsMain().equals("1"));
			   else {e.IsMainPhase = false;}
			   if (jsonObject.getPhaseAdjustStep() != null) 
			   {
				   e.StepPhaseAdjustment = jsonObject.getPhaseAdjustStep().intValue();
			   }
			   if (jsonObject.getMaxcount() != null) 
			   {
				   e.AccumulatedMaxFrequency = jsonObject.getMaxcount().intValue();
			   }
 
			   String light = TranslatorDBToSignal(jsonObject.getNlight(), lightlist, "1");
			   if (jsonObject.getNlight() != null)
			   {
				   e.NorthLightGroup.setPassageStgatus(1, light.substring(0, 1).equals("1"));
				   e.NorthLightGroup.setPassageStgatus(2, light.substring(1, 2).equals("1"));
				   e.NorthLightGroup.setPassageStgatus(3, light.substring(2, 3).equals("1"));
				   e.NorthLightGroup.setPassageStgatus(4, light.substring(3, 4).equals("1"));
				   e.NorthLightGroup.setPassageStgatus(5, light.substring(4, 5).equals("1"));
				   e.NorthLightGroup.setPassageStgatus(6, light.substring(5, 6).equals("1"));
				   e.NorthLightGroup.setPassageStgatus(7, light.substring(6, 7).equals("1"));
				   e.NorthLightGroup.setPassageStgatus(8, light.substring(7, 8).equals("1"));
				   
				   e.NorthLightGroup2.setPassageStgatus(1, light.substring(8, 9).equals("1"));
				   e.NorthLightGroup2.setPassageStgatus(2, light.substring(9, 10).equals("1"));
				   e.NorthLightGroup2.setPassageStgatus(3, light.substring(10, 11).equals("1"));
				   e.NorthLightGroup2.setPassageStgatus(4, light.substring(11, 12).equals("1"));
				   e.NorthLightGroup2.setPassageStgatus(5, light.substring(12, 13).equals("1"));
				   e.NorthLightGroup2.setPassageStgatus(6, light.substring(13, 14).equals("1"));
				   e.NorthLightGroup2.setPassageStgatus(7, light.substring(14, 15).equals("1"));
				   e.NorthLightGroup2.setPassageStgatus(8, light.substring(15, 16).equals("1"));
			   }
 
			   light = TranslatorDBToSignal(jsonObject.getElight(), lightlist, "4");
			   if (jsonObject.getElight() != null)
			   {
				   e.EastLightGroup.setPassageStgatus(1, light.substring(0, 1).equals("1"));
				   e.EastLightGroup.setPassageStgatus(2, light.substring(1, 2).equals("1"));
				   e.EastLightGroup.setPassageStgatus(3, light.substring(2, 3).equals("1"));
				   e.EastLightGroup.setPassageStgatus(4, light.substring(3, 4).equals("1"));
				   e.EastLightGroup.setPassageStgatus(5, light.substring(4, 5).equals("1"));
				   e.EastLightGroup.setPassageStgatus(6, light.substring(5, 6).equals("1"));
				   e.EastLightGroup.setPassageStgatus(7, light.substring(6, 7).equals("1"));
				   e.EastLightGroup.setPassageStgatus(8, light.substring(7, 8).equals("1"));
				   
				   e.EastLightGroup2.setPassageStgatus(1, light.substring(8, 9).equals("1"));
				   e.EastLightGroup2.setPassageStgatus(2, light.substring(9, 10).equals("1"));
				   e.EastLightGroup2.setPassageStgatus(3, light.substring(10, 11).equals("1"));
				   e.EastLightGroup2.setPassageStgatus(4, light.substring(11, 12).equals("1"));
				   e.EastLightGroup2.setPassageStgatus(5, light.substring(12, 13).equals("1"));
				   e.EastLightGroup2.setPassageStgatus(6, light.substring(13, 14).equals("1"));
				   e.EastLightGroup2.setPassageStgatus(7, light.substring(14, 15).equals("1"));
				   e.EastLightGroup2.setPassageStgatus(8, light.substring(15, 16).equals("1"));
			   }
 
			   light = TranslatorDBToSignal(jsonObject.getSlight(), lightlist, "7");
			   if (jsonObject.getSlight() != null)
			   {
				   e.SouthLightGroup.setPassageStgatus(1, light.substring(0, 1).equals("1"));
				   e.SouthLightGroup.setPassageStgatus(2, light.substring(1, 2).equals("1"));
				   e.SouthLightGroup.setPassageStgatus(3, light.substring(2, 3).equals("1"));
				   e.SouthLightGroup.setPassageStgatus(4, light.substring(3, 4).equals("1"));
				   e.SouthLightGroup.setPassageStgatus(5, light.substring(4, 5).equals("1"));
				   e.SouthLightGroup.setPassageStgatus(6, light.substring(5, 6).equals("1"));
				   e.SouthLightGroup.setPassageStgatus(7, light.substring(6, 7).equals("1"));
				   e.SouthLightGroup.setPassageStgatus(8, light.substring(7, 8).equals("1"));
				   
				   e.SouthLightGroup2.setPassageStgatus(1, light.substring(8, 9).equals("1"));
				   e.SouthLightGroup2.setPassageStgatus(2, light.substring(9, 10).equals("1"));
				   e.SouthLightGroup2.setPassageStgatus(3, light.substring(10, 11).equals("1"));
				   e.SouthLightGroup2.setPassageStgatus(4, light.substring(11, 12).equals("1"));
				   e.SouthLightGroup2.setPassageStgatus(5, light.substring(12, 13).equals("1"));
				   e.SouthLightGroup2.setPassageStgatus(6, light.substring(13, 14).equals("1"));
				   e.SouthLightGroup2.setPassageStgatus(7, light.substring(14, 15).equals("1"));
				   e.SouthLightGroup2.setPassageStgatus(8, light.substring(15, 16).equals("1"));
			   }
 
			   light = TranslatorDBToSignal(jsonObject.getWlight(), lightlist, "A");
			   if (jsonObject.getWlight() != null)
			   {
				   e.WestLightGroup.setPassageStgatus(1, light.substring(0, 1).equals("1"));
				   e.WestLightGroup.setPassageStgatus(2, light.substring(1, 2).equals("1"));
				   e.WestLightGroup.setPassageStgatus(3, light.substring(2, 3).equals("1"));
				   e.WestLightGroup.setPassageStgatus(4, light.substring(3, 4).equals("1"));
				   e.WestLightGroup.setPassageStgatus(5, light.substring(4, 5).equals("1"));
				   e.WestLightGroup.setPassageStgatus(6, light.substring(5, 6).equals("1"));
				   e.WestLightGroup.setPassageStgatus(7, light.substring(6, 7).equals("1"));
				   e.WestLightGroup.setPassageStgatus(8, light.substring(7, 8).equals("1"));
				   
				   e.WestLightGroup2.setPassageStgatus(1, light.substring(8, 9).equals("1"));
				   e.WestLightGroup2.setPassageStgatus(2, light.substring(9, 10).equals("1"));
				   e.WestLightGroup2.setPassageStgatus(3, light.substring(10, 11).equals("1"));
				   e.WestLightGroup2.setPassageStgatus(4, light.substring(11, 12).equals("1"));
				   e.WestLightGroup2.setPassageStgatus(5, light.substring(12, 13).equals("1"));
				   e.WestLightGroup2.setPassageStgatus(6, light.substring(13, 14).equals("1"));
				   e.WestLightGroup2.setPassageStgatus(7, light.substring(14, 15).equals("1"));
				   e.WestLightGroup2.setPassageStgatus(8, light.substring(15, 16).equals("1"));
			   }
 
			   e.PedestrianButtonActivated = (jsonObject.getPersonbutton() != null);
 
			   ControlSchemeConfiguration.PhaseConfigurations.add(e);
		   }
	   }
 
	   Thread.sleep(300L);
	   Map rtnmap = new HashMap();
	   ownControlSchemeConfigurationSetAnswer rtn = this.signal.setControlSchemeConfiguration(ControlSchemeConfiguration);
	   if (rtn.getSucceed()) 
	   {
		   rtnmap.put("success", "ok");
		   clearsignalschemeflag(schemeid);
		   WriteCommunicationLog(this.signal.getIP() + "信号机方案下发设置");
	   } 
	   else 
	   {
		   rtnmap.put("success", "");
	   }
 
	   this.resultObj = new JSONObject(rtnmap);
	   setResultObj(this.resultObj);
 
	   return "connect";
}
   
	/***
	 * 2.60.1.查询路口信息
     * @return 
     * @throws java.lang.Exception
	 */
	public String ReadCrossingInformation() throws Exception {
	     int id = Integer.parseInt(ServletActionContext.getRequest().getParameter("SIGID"));
	     
	     String IP = "";
	     if (ServletActionContext.getRequest().getParameter("IP") != null) {
	       IP = ServletActionContext.getRequest().getParameter("IP");
	     }
	     if (IP.equals(""))
	       Connect(id);
	     else {
	       ConnectByIP(IP);
	     }
		Map rtnmap = new HashMap();
		Common comm = new Common();
		ownCrossingInformationEntry  rtn = signal.getCrossingInformation();
		if (rtn.getSucceed()){
			rtn.CrossingName = rtn.CrossingName.replaceAll("[^\u4e00-\u9fa5a-zA-Z0-9]", "");
			rtnmap.put("CrossingName",rtn.CrossingName);
			rtnmap.put("Longitude", rtn.Longitude.Type.getName2()+" "+ rtn.Longitude.Value);
			rtnmap.put("Latitude",  rtn.Latitude.Type.getName2()+" "+ rtn.Latitude.Value);
			rtnmap.put("EastStartAngle", rtn.EastStartAngle);
			rtnmap.put("EastEndAngle", rtn.EastEndAngle);
			rtnmap.put("SouthStartAngle", rtn.SouthStartAngle);
			rtnmap.put("SouthEndAngle", rtn.SouthEndAngle);
			rtnmap.put("WesternStartAngle", rtn.WesternStartAngle);
			rtnmap.put("WesternEndAngle", rtn.WesternEndAngle);
			rtnmap.put("NorthStartAngle", rtn.NorthStartAngle);
			rtnmap.put("NorthEndAngle", rtn.NorthEndAngle);
			
			rtnmap.put("success", "ok");
		}else{
			rtnmap.put("success", "");
		}	
	
		resultObj=new JSONObject(rtnmap); 
		System.out.println(resultObj);
		setResultObj(resultObj);
		
		return "connect";
	}
	/***
	 * 2.60.4.设置路口信息
     * @return 
     * @throws java.lang.Exception
	 */
	public String WriteCrossingInformation() throws Exception {
	     int id = Integer.parseInt(ServletActionContext.getRequest().getParameter("SIGID"));
	     
	     String IP = "";
	     if (ServletActionContext.getRequest().getParameter("IP") != null) {
	       IP = ServletActionContext.getRequest().getParameter("IP");
	     }
	     if (IP.equals(""))
	       Connect(id);
	     else {
	       ConnectByIP(IP);
	     }
		
		resultObj = JSONObject.parseObject(getJsonObjects());
	    Map map = new HashMap();
	    for(Iterator iter = resultObj.keySet().iterator(); iter.hasNext();){ 
	        String key = (String)iter.next(); 
	        map.put(key, resultObj.get(key)); 
	    }
	    
	    
	    
	    JSONArray array = JSONArray.parseArray(map.get("systemComponents").toString());    
  
	     ownCrossingInformationEntry entry=new ownCrossingInformationEntry();
		 for(Iterator iter = array.iterator(); iter.hasNext();){ 
		    	
			    JSONObject jsonObject = (JSONObject)iter.next(); 
		    	entry.CrossingName = jsonObject.getString("CrossingName");
				entry.SetLongitude(jsonObject.getString("Longitude"));
				entry.SetLatitude(jsonObject.getString("Latitude"));
		    	entry.EastStartAngle = (int) jsonObject.getLongValue("EastStartAngle");
		    	entry.EastEndAngle = (int) jsonObject.getLongValue("EastEndAngle");
		    	entry.SouthStartAngle = (int) jsonObject.getLongValue("SouthStartAngle");
		    	entry.SouthEndAngle = (int) jsonObject.getLongValue("SouthEndAngle");
		    	entry.WesternStartAngle = (int) jsonObject.getLongValue("WesternStartAngle");
		    	entry.WesternEndAngle = (int) jsonObject.getLongValue("WesternEndAngle");
		    	entry.NorthStartAngle = (int) jsonObject.getLongValue("NorthStartAngle");
		    	entry.NorthEndAngle = (int) jsonObject.getLongValue("NorthEndAngle");
	
		 }
		   Map rtnmap = new HashMap();
		   ownCrossingInformationSetAnswer rtn =signal.setCrossingInformation(entry);	  
		    if (rtn.getSucceed()){	    	
		    	rtnmap.put("success", "ok");
		    }else{
		    	rtnmap.put("success", "");
		    }
					
		      
			resultObj=new JSONObject(rtnmap); 
			setResultObj(resultObj); 
			
			return "connect";
	}
	
	/*
	 * 2.252.1.	查询倒计时
	 */
	@SuppressWarnings("unchecked")
	public String ReadConventionalCountdownSet() throws Exception {
	     int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
	     
	     String IP = "";
	     if (ServletActionContext.getRequest().getParameter("IP") != null) {
	       IP = ServletActionContext.getRequest().getParameter("IP").toString();
	     }
	     if (IP.equals(""))
	       Connect(Integer.valueOf(id));
	     else {
	       ConnectByIP(IP);
	     }
		Map rtnmap = new HashMap();
		OwnConventionalCountdownSetEntry rtn = signal.getConventionalCountdownSet();
		ArrayList<Map<String, String>> al = new ArrayList();
		if(rtn.getSucceed())
		{
			rtnmap.put("baudRate", rtn.baudRate);
			rtnmap.put("CountdownMode", rtn._CountdownMode.getIndex());
			
			/*rtnmap.put("countdownSecondRed", rtn.countdownSecondRed);
			rtnmap.put("countdownSecondGreen", rtn.countdownSecondGreen);
			rtnmap.put("pulseWidth", rtn.pulseWidth);*/
			
			rtnmap.put("NorthStraightCode", rtn.NorthStraightCode);
			rtnmap.put("NorthLeftCode", rtn.NorthLeftCode);
			rtnmap.put("NorthPedestrianCode", rtn.NorthPedestrianCode);
			rtnmap.put("NorthPedestrianCodeEx", rtn.NorthPedestrianCodeEx);
			
			rtnmap.put("EastStraightCode", rtn.EastStraightCode);
			rtnmap.put("EastLeftCode", rtn.EastLeftCode);
			rtnmap.put("EastPedestrianCode", rtn.EastPedestrianCode);
			rtnmap.put("EastPedestrianCodeEx", rtn.EastPedestrianCodeEx);
			
			rtnmap.put("SouthStraightCode", rtn.SouthStraightCode);
			rtnmap.put("SouthLeftCode", rtn.SouthLeftCode);
			rtnmap.put("SouthPedestrianCode", rtn.SouthPedestrianCode);
			rtnmap.put("SouthPedestrianCodeEx", rtn.SouthPedestrianCodeEx);
			
			rtnmap.put("WestStraightCode", rtn.WestStraightCode);
			rtnmap.put("WestLeftCode", rtn.WestLeftCode);
			rtnmap.put("WestPedestrianCode", rtn.WestPedestrianCode);
			rtnmap.put("WestPedestrianCodeEx", rtn.WestPedestrianCodeEx);
			
			for (int i = 0; i < rtn.mycutdown.size(); i++) {
				Map m = new HashMap();
				m.put("countdownSecondRed", rtn.mycutdown.elementAt(i).countdownSecondRed);
				m.put("countdownSecondGreen", rtn.mycutdown.elementAt(i).countdownSecondGreen);
				m.put("countdownSecondYellow", rtn.mycutdown.elementAt(i).countdownSecondYellow);
				m.put("pulseWidthRed", rtn.myplusWidth.elementAt(i).pulseWidthRed);
				m.put("pulseWidthGreen", rtn.myplusWidth.elementAt(i).pulseWidthGreen);
				m.put("pulseWidthYellow", rtn.myplusWidth.elementAt(i).pulseWidthYellow);
				al.add(m);
				
			}
			
			rtnmap.put("rows", al); 
			rtnmap.put("success", "ok");
			
		}else
		{
			rtnmap.put("success", "");
		}
		
		resultObj=new JSONObject(rtnmap); 
		System.out.println(resultObj);
		setResultObj(resultObj);
		
		return "connect";
	}
	
	/*
	 * 2.252.4.	倒计时设置
	 */
	@SuppressWarnings("unchecked")
	public String WriteConventionalCountdownSet() throws Exception {
	     int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
	     
	     String IP = "";
	     if (ServletActionContext.getRequest().getParameter("IP") != null) {
	       IP = ServletActionContext.getRequest().getParameter("IP").toString();
	     }
	     if (IP.equals(""))
	       Connect(Integer.valueOf(id));
	     else {
	       ConnectByIP(IP);
	     }
		resultObj = JSONObject.parseObject(getJsonObjects());
	    Map map = new HashMap();
	    for(Iterator iter = resultObj.keySet().iterator(); iter.hasNext();){ 
	        String key = (String)iter.next(); 
	        map.put(key, resultObj.get(key)); 
	    }
	    ownOutputConfigurationEntry OutputConfiguration = new ownOutputConfigurationEntry(new byte[]{4});
	    
	    JSONArray array = JSONArray.parseArray(map.get("Countdown").toString());    
   
	    OwnConventionalCountdownSetEntry enty=new OwnConventionalCountdownSetEntry();
	     for(Iterator iter = array.iterator(); iter.hasNext();){ 
			 JSONObject jsonObject = (JSONObject)iter.next();
			 enty.baudRate = jsonObject.getInteger("baudRate");
			 enty._CountdownMode = CountdownMode.IndexOf(jsonObject.getInteger("CountdownMode"));
			 
			/* enty.countdownSecondRed = jsonObject.getInteger("countdownSecondRed");
			 enty.countdownSecondYellow = 0;
			 enty.countdownSecondGreen = jsonObject.getInteger("countdownSecondGreen");
			 enty.pulseWidth = jsonObject.getInteger("pulseWidth");*/
			 
			 enty.NorthStraightCode = jsonObject.getInteger("NorthStraightCode");
			 enty.NorthLeftCode = jsonObject.getInteger("NorthLeftCode");
			 enty.NorthPedestrianCode = jsonObject.getInteger("NorthPedestrianCode");
			 enty.NorthPedestrianCodeEx = jsonObject.getInteger("NorthPedestrianCodeEx");
			 
			 enty.EastStraightCode = jsonObject.getInteger("EastStraightCode");
			 enty.EastLeftCode = jsonObject.getInteger("EastLeftCode");
			 enty.EastPedestrianCode = jsonObject.getInteger("EastPedestrianCode");
			 enty.EastPedestrianCodeEx = jsonObject.getInteger("EastPedestrianCodeEx");
			 
			 enty.SouthStraightCode = jsonObject.getInteger("SouthStraightCode");
			 enty.SouthLeftCode = jsonObject.getInteger("SouthLeftCode");
			 enty.SouthPedestrianCode = jsonObject.getInteger("SouthPedestrianCode");
			 enty.SouthPedestrianCodeEx = jsonObject.getInteger("SouthPedestrianCodeEx");
			 
			 enty.WestStraightCode = jsonObject.getInteger("WestStraightCode");
			 enty.WestLeftCode = jsonObject.getInteger("WestLeftCode");
			 enty.WestPedestrianCode = jsonObject.getInteger("WestPedestrianCode");
			 enty.WestPedestrianCodeEx = jsonObject.getInteger("WestPedestrianCodeEx");
			 for(int i=0;i<32;i++)
			 {
				 coutDown cd = enty.newcoutDown();
					cd.countdownSecondRed = jsonObject.getInteger("countdownSecondRed"+i);
					cd.countdownSecondGreen = jsonObject.getInteger("countdownSecondGreen"+i);
					cd.countdownSecondYellow = jsonObject.getInteger("countdownSecondYellow"+i);
					
					enty.mycutdown.add(cd);
					pulseWidth pl = enty.newpulseWidth();
					pl.pulseWidthRed = jsonObject.getInteger("pulseWidthRed"+i);
					pl.pulseWidthGreen = jsonObject.getInteger("pulseWidthGreen"+i);
					pl.pulseWidthYellow =jsonObject.getInteger("pulseWidthYellow"+i);
					enty.myplusWidth.add(pl);
			 }
			 
		 }
		
		Map rtnmap = new HashMap();
		OwnConventionalCountdownSetAnswer rtn = signal.setConventionalCountdownSet(enty);
		if(rtn.getSucceed())
		{
			rtnmap.put("success", "ok");
		}else
		{
			rtnmap.put("success", "");
		}
		
	
		resultObj=new JSONObject(rtnmap); 
		System.out.println(resultObj);
		setResultObj(resultObj);
		
		return "connect";
	}
	
   public String WriteSchemeTrain() throws Exception {
     int schemeid = Integer.valueOf(ServletActionContext.getRequest().getParameter("SCHEMEID")).intValue();
     int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
 
     String IP = "";
     if (ServletActionContext.getRequest().getParameter("IP") != null) {
       IP = ServletActionContext.getRequest().getParameter("IP").toString();
     }
     if (IP.equals(""))
       Connect(Integer.valueOf(id));
     else {
       ConnectByIP(IP);
     }
 
     List lightlist = new SignallightsService().FindBySingalId(Integer.valueOf(id));
     SignalschemeTrain signalscheme = new SignalschemeService().FindTrainById(Integer.valueOf(schemeid));
     Integer inumber = Integer.valueOf(0);
 
     int[] schemecount = new int[1];
 
     ownSignalBaseInformationEntry prtn = this.signal.getSignalBaseInformation(new ownCmdSignalBaseInformation.ownSignalBaseInformationCommand[] { 
       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.configuredTrainSchemeCount });
 
     if (prtn.getSucceed()) {
       schemecount[0] = prtn.configuredTrainSchemeCount;
     }
 
     short SchemeNo = signalscheme.getSchemeno() == null ? 0 : signalscheme.getSchemeno().shortValue();
     if (signalscheme.getHaswrite().equals("2")) {
       SchemeNo = 0;
     }
 
     ownControlSchemeConfigurationEntry ControlSchemeConfiguration = new ownControlSchemeConfigurationEntry();
     int mode = signalscheme.getControlmode().intValue();
     ownControlSchemeConfigurationEntry.ownControlSchemeControlMode QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.IndexOf(0);
     QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.TrainPriority;
 
     ControlSchemeConfiguration.SchemeNo = (SchemeNo > schemecount[0] ? 0 : SchemeNo);
 
     ControlSchemeConfiguration.ControlMode = QueryMode;
 
     if ((signalscheme.getAvailable().equals("1")) && 
       (!signalscheme.getSignalstagetables().isEmpty())) {
       for (Iterator iter = signalscheme.getSignalstagetables().iterator(); iter.hasNext(); ) {
         SignalstagetableTrain jsonObject = (SignalstagetableTrain)iter.next();
         ownControlSchemeConfigurationEntry.ownPhaseConfiguration e = ControlSchemeConfiguration.NewPhaseConfiguration();
 
         if (jsonObject.getGreentime() != null) {
           e.PhaseGreenTime = jsonObject.getGreentime().shortValue();
         }
 
         if (jsonObject.getMingreen() != null) {
           e.MinimumGreen = jsonObject.getMingreen().shortValue();
         }
         if (jsonObject.getMaxgreen() != null) {
           e.MaximumGreen = jsonObject.getMaxgreen().shortValue();
         }
         if (jsonObject.getSenseinterval() != null) {
           e.InductionInterval = jsonObject.getSenseinterval().shortValue();
         }
 
         if (jsonObject.getIscoor() != null) {
           e.CoordinationPhase = jsonObject.getIscoor().equals("1");
           e.PhaseDifference = (jsonObject.getCoortime() == null ? 0 : jsonObject.getCoortime().intValue());
         }
 
         if (jsonObject.getYellowtime() != null) {
           e.YellowTime = jsonObject.getYellowtime().shortValue();
         }
         if (jsonObject.getGreenflashtime() != null) {
           e.GreenFlashTime = jsonObject.getGreenflashtime().shortValue();
         }
         if (jsonObject.getYellowFlashTime() != null) {
           e.YellowFlashTime = jsonObject.getYellowFlashTime().intValue();
         }
         if (jsonObject.getRedyellowHintTime() != null) {
           e.ExtinguishedYellow = jsonObject.getGreenflashtime().shortValue();
         }
         if (jsonObject.getAllredtime() != null) {
           e.RedTime = jsonObject.getAllredtime().shortValue();
         }
         if (jsonObject.getPedgreen() != null) {
           e.PedestrianGreenTime = jsonObject.getPedgreen().shortValue();
         }
         if (jsonObject.getPedgreenflash() != null) {
           e.PedestrianGreenFlashTime = jsonObject.getPedgreenflash().shortValue();
         }
         if (jsonObject.getPeddalay() != null) {
           e.PedestrianEarlyTime = jsonObject.getPeddalay().shortValue();
         }
         if (jsonObject.getPedearlyend() != null) {
           e.PedestrianSlowTime = jsonObject.getPedearlyend().shortValue();
         }
         if (jsonObject.getPersonbutton() != null)
           e.PedestrianButtonActivated = (jsonObject.getPersonbutton().equals("1"));
         else {
           e.PedestrianButtonActivated = false;
         }
         if (jsonObject.getRedyellowHintTime() != null) {
           e.ExtinguishedYellow = jsonObject.getRedyellowHintTime().intValue();
         }
         if (jsonObject.getIsMain() != null)
           e.IsMainPhase = (jsonObject.getIsMain().equals("1"));
         else {
           e.IsMainPhase = false;
         }
         if (jsonObject.getPhaseAdjustStep() != null) {
           e.StepPhaseAdjustment = jsonObject.getPhaseAdjustStep().intValue();
         }
         if (jsonObject.getMaxcount() != null) {
           e.AccumulatedMaxFrequency = jsonObject.getMaxcount().intValue();
         }
 
         String light = TranslatorDBToSignal(jsonObject.getNlight(), lightlist, "1");
         if (jsonObject.getNlight() != null)
         {
           e.NorthLightGroup.setPassageStgatus(1, light.substring(0, 1).equals("1"));
           e.NorthLightGroup.setPassageStgatus(2, light.substring(1, 2).equals("1"));
           e.NorthLightGroup.setPassageStgatus(3, light.substring(2, 3).equals("1"));
           e.NorthLightGroup.setPassageStgatus(4, light.substring(3, 4).equals("1"));
           e.NorthLightGroup.setPassageStgatus(5, light.substring(4, 5).equals("1"));
           e.NorthLightGroup.setPassageStgatus(6, light.substring(5, 6).equals("1"));
         }
 
         light = TranslatorDBToSignal(jsonObject.getElight(), lightlist, "4");
         if (jsonObject.getElight() != null)
         {
           e.EastLightGroup.setPassageStgatus(1, light.substring(0, 1).equals("1"));
           e.EastLightGroup.setPassageStgatus(2, light.substring(1, 2).equals("1"));
           e.EastLightGroup.setPassageStgatus(3, light.substring(2, 3).equals("1"));
           e.EastLightGroup.setPassageStgatus(4, light.substring(3, 4).equals("1"));
           e.EastLightGroup.setPassageStgatus(5, light.substring(4, 5).equals("1"));
           e.EastLightGroup.setPassageStgatus(6, light.substring(5, 6).equals("1"));
         }
 
         light = TranslatorDBToSignal(jsonObject.getSlight(), lightlist, "7");
         if (jsonObject.getSlight() != null)
         {
           e.SouthLightGroup.setPassageStgatus(1, light.substring(0, 1).equals("1"));
           e.SouthLightGroup.setPassageStgatus(2, light.substring(1, 2).equals("1"));
           e.SouthLightGroup.setPassageStgatus(3, light.substring(2, 3).equals("1"));
           e.SouthLightGroup.setPassageStgatus(4, light.substring(3, 4).equals("1"));
           e.SouthLightGroup.setPassageStgatus(5, light.substring(4, 5).equals("1"));
           e.SouthLightGroup.setPassageStgatus(6, light.substring(5, 6).equals("1"));
         }
 
         light = TranslatorDBToSignal(jsonObject.getWlight(), lightlist, "A");
         if (jsonObject.getWlight() != null)
         {
           e.WestLightGroup.setPassageStgatus(1, light.substring(0, 1).equals("1"));
           e.WestLightGroup.setPassageStgatus(2, light.substring(1, 2).equals("1"));
           e.WestLightGroup.setPassageStgatus(3, light.substring(2, 3).equals("1"));
           e.WestLightGroup.setPassageStgatus(4, light.substring(3, 4).equals("1"));
           e.WestLightGroup.setPassageStgatus(5, light.substring(4, 5).equals("1"));
           e.WestLightGroup.setPassageStgatus(6, light.substring(5, 6).equals("1"));
         }
 
         e.PedestrianButtonActivated = (jsonObject.getPersonbutton() == "1");
 
         ControlSchemeConfiguration.PhaseConfigurations.add(e);
       }
 
     }
 
     Thread.sleep(300L);
     Map rtnmap = new HashMap();
     ownControlSchemeConfigurationSetAnswer rtn = this.signal.setControlSchemeConfiguration(ControlSchemeConfiguration);
     if (rtn.getSucceed()) {
       rtnmap.put("success", "ok");
       clearsignalschemeflag(schemeid);
       WriteCommunicationLog(this.signal.getIP() + "信号机方案下发设置");
     } else {
       rtnmap.put("success", "");
     }
 
     this.resultObj = new JSONObject(rtnmap);
     setResultObj(this.resultObj);
 
     return "connect";
   }
   private Signalscheme GetSchemeByNo(Integer sigid, Integer schemeno) throws Exception {
     Signalscheme scheme = new Signalscheme();
     List signalschemelist = new SignalschemeService().FindBySingalId(sigid);
     for (int i = 0; i < signalschemelist.size(); i++) {
       if (((Signalscheme)signalschemelist.get(i)).getWritecode() == schemeno) {
         scheme = (Signalscheme)signalschemelist.get(i);
         break;
       }
     }
     return scheme;
   }
 
   private Signalscheme GetSchemeByNoAndSource(Integer schemeno, List<Signalscheme> signalschemelist) throws Exception {
     Signalscheme scheme = new Signalscheme();
     for (int i = 0; i < signalschemelist.size(); i++) {
       if (((Signalscheme)signalschemelist.get(i)).getWritecode() == schemeno) {
         scheme = (Signalscheme)signalschemelist.get(i);
         break;
       }
     }
     return scheme;
   }
 
   private Integer GetSchemeIndexByNoAndSource(Integer schemeno, ownControlSchemeConfigurationEntry.ownControlSchemeControlMode Mode, List<Signalscheme> signalschemelist) throws Exception
   {
     Integer index = Integer.valueOf(0);
     for (int i = 0; i < signalschemelist.size(); i++) {
       if (((Signalscheme)signalschemelist.get(i)).getSchemeno() == schemeno) {
         int WriteCode = ((Signalscheme)signalschemelist.get(i)).getWritecode().intValue();
         ownControlSchemeConfigurationEntry.ownControlSchemeControlMode controlmode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.None;
         new Common(); controlmode = WriteCode <= Common.TimingEndNO ? ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.Timing : controlmode;
         new Common(); if (WriteCode >= Common.SensingStartNO) new Common(); controlmode = WriteCode <= Common.SensingEndNO ? ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.Sensing : controlmode;
         new Common(); if (WriteCode >= Common.LineCoordinationStartNO) new Common(); controlmode = WriteCode <= Common.LineCoordinationEndNO ? ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.LineCoordination : controlmode;
         new Common(); if (WriteCode >= Common.RegionalCoordinationStartNO) new Common(); controlmode = WriteCode <= Common.RegionalCoordinationEndNO ? ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.RegionalCoordination : controlmode;
         new Common(); if (WriteCode >= Common.AdaptiveControlStartNO) new Common(); controlmode = WriteCode <= Common.AdaptiveControlEndNO ? ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.AdaptiveControl : controlmode;
         new Common(); if (WriteCode >= Common.LineCoordinationInductionStartNO) new Common(); controlmode = WriteCode <= Common.LineCoordinationInductionEndNO ? ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.LineCoordinationInduction : controlmode;
 
         if (Mode == controlmode)
         {
           index = Integer.valueOf(i);
           break;
         }
       }
     }
     return index;
   }
 
   private List<Signalscheme> ResetSchemeAvailable(List<Signalscheme> signalschemelist)
     throws Exception
   {
     for (int i = 0; i < signalschemelist.size(); i++) {
       ((Signalscheme)signalschemelist.get(i)).setavailable("0");
     }
     return signalschemelist;
   }
 
   public String ReadAllScheme() throws Exception
   {
     int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
     Connect(Integer.valueOf(id));
     List lightlist = new SignallightsService().FindBySingalId(Integer.valueOf(id));
     List signalschemelist = ResetSchemeAvailable(new SignalschemeService().FindBySingalId(Integer.valueOf(id)));
 
     ownControlSchemeListEntry rtn1 = this.signal.getControlSchemeList(ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.None);
     Map rtnmap = new HashMap();
 
     if (rtn1.getSucceed()) {
       for (int index = 0; index < rtn1.SchemeCount; index++)
       {
         ownControlSchemeListEntry.ownScheme scheme = (ownControlSchemeListEntry.ownScheme)rtn1.Schemes.get(index);
 
         Integer schemeindex = GetSchemeIndexByNoAndSource(Integer.valueOf(scheme.SchemeNo), scheme.SchemeControlMode, signalschemelist);
 
         Set signalstagetables = new HashSet(0);
         ownControlSchemeConfigurationEntry.ownControlSchemeControlMode QueryMode = scheme.SchemeControlMode;
         Integer SchemeNo = Integer.valueOf(scheme.SchemeNo);
         Integer inumber = Integer.valueOf(0);
         ownControlSchemeConfigurationEntry rtn = this.signal.getControlSchemeConfiguration(QueryMode, SchemeNo.intValue());
         if (rtn.getSucceed())
         {
           for (int i = 0; i < rtn.PhaseConfigurations.size(); i++) {
             Signalstagetable signalTab = new Signalstagetable();
             inumber = Integer.valueOf(inumber.intValue() + 1);
             ownControlSchemeConfigurationEntry.ownPhaseConfiguration model = (ownControlSchemeConfigurationEntry.ownPhaseConfiguration)rtn.PhaseConfigurations.get(i);
             signalTab.setAllredtime(Integer.valueOf(model.RedTime));
 
             if (QueryMode == ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.Timing) {
               signalTab.setGreentime(Integer.valueOf(model.PhaseGreenTime));
               signalTab.setGreenflashtime(Integer.valueOf(model.GreenFlashTime));
               signalTab.setYellowtime(Integer.valueOf(model.YellowTime));
               signalTab.setYellowFlashTime(Integer.valueOf(model.YellowFlashTime));
               signalTab.setRedyellowHintTime(Integer.valueOf(model.ExtinguishedYellow));
               signalTab.setAllredtime(Integer.valueOf(model.RedTime));
               signalTab.setPedgreen(Integer.valueOf(model.PedestrianGreenTime));
               signalTab.setPedgreenflash(Integer.valueOf(model.PedestrianGreenFlashTime));
               signalTab.setPeddalay(Integer.valueOf(model.PedestrianEarlyTime));
               signalTab.setPedearlyend(Integer.valueOf(model.PedestrianSlowTime));
               signalTab.setPersonbutton(model.PedestrianButtonActivated ? "1" : "0");
             }
             else if (QueryMode == ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.Sensing) {
               signalTab.setGreentime(Integer.valueOf(model.PhaseGreenTime));
               signalTab.setGreenflashtime(Integer.valueOf(model.GreenFlashTime));
               signalTab.setMingreen(Integer.valueOf(model.MinimumGreen));
               signalTab.setMaxgreen(Integer.valueOf(model.MaximumGreen));
               signalTab.setSenseinterval(Integer.valueOf(model.InductionInterval));
               signalTab.setYellowtime(Integer.valueOf(model.YellowTime));
               signalTab.setYellowFlashTime(Integer.valueOf(model.YellowFlashTime));
               signalTab.setRedyellowHintTime(Integer.valueOf(model.ExtinguishedYellow));
               signalTab.setAllredtime(Integer.valueOf(model.RedTime));
               signalTab.setIsMain(model.IsMainPhase ? "1" : "0");
               signalTab.setPhaseAdjustStep(Integer.valueOf(model.StepPhaseAdjustment));
               signalTab.setMaxcount(Integer.valueOf(model.AccumulatedMaxFrequency));
               signalTab.setPedgreen(Integer.valueOf(model.PedestrianGreenTime));
               signalTab.setPedgreenflash(Integer.valueOf(model.PedestrianGreenFlashTime));
               signalTab.setPeddalay(Integer.valueOf(model.PedestrianEarlyTime));
               signalTab.setPedearlyend(Integer.valueOf(model.PedestrianSlowTime));
               signalTab.setPersonbutton(model.PedestrianButtonActivated ? "1" : "0");
             }
 
             if (QueryMode == ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.LineCoordination) {
               signalTab.setGreentime(Integer.valueOf(model.PhaseGreenTime));
               signalTab.setGreenflashtime(Integer.valueOf(model.GreenFlashTime));
               signalTab.setIscoor(model.CoordinationPhase ? "1" : "0");
               signalTab.setCoortime(Short.valueOf((short)model.PhaseDifference));
               signalTab.setYellowtime(Integer.valueOf(model.YellowTime));
               signalTab.setYellowFlashTime(Integer.valueOf(model.YellowFlashTime));
               signalTab.setRedyellowHintTime(Integer.valueOf(model.ExtinguishedYellow));
               signalTab.setAllredtime(Integer.valueOf(model.RedTime));
             }
 
             if (QueryMode == ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.RegionalCoordination) {
               signalTab.setGreentime(Integer.valueOf(model.PhaseGreenTime));
               signalTab.setGreenflashtime(Integer.valueOf(model.GreenFlashTime));
               signalTab.setYellowtime(Integer.valueOf(model.YellowTime));
               signalTab.setYellowFlashTime(Integer.valueOf(model.YellowFlashTime));
               signalTab.setRedyellowHintTime(Integer.valueOf(model.ExtinguishedYellow));
               signalTab.setAllredtime(Integer.valueOf(model.RedTime));
               signalTab.setPedgreen(Integer.valueOf(model.PedestrianGreenTime));
               signalTab.setPedgreenflash(Integer.valueOf(model.PedestrianGreenFlashTime));
               signalTab.setPeddalay(Integer.valueOf(model.PedestrianEarlyTime));
               signalTab.setPedearlyend(Integer.valueOf(model.PedestrianSlowTime));
               signalTab.setPersonbutton(model.PedestrianButtonActivated ? "1" : "0");
             }
 
             if (QueryMode == ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.AdaptiveControl) {
               signalTab.setGreentime(Integer.valueOf(model.PhaseGreenTime));
               signalTab.setGreenflashtime(Integer.valueOf(model.GreenFlashTime));
               signalTab.setMingreen(Integer.valueOf(model.MinimumGreen));
               signalTab.setMaxgreen(Integer.valueOf(model.MaximumGreen));
               signalTab.setSenseinterval(Integer.valueOf(model.InductionInterval));
               signalTab.setYellowtime(Integer.valueOf(model.YellowTime));
               signalTab.setYellowFlashTime(Integer.valueOf(model.YellowFlashTime));
               signalTab.setRedyellowHintTime(Integer.valueOf(model.ExtinguishedYellow));
               signalTab.setAllredtime(Integer.valueOf(model.RedTime));
               signalTab.setIsMain(model.IsMainPhase ? "1" : "0");
               signalTab.setPhaseAdjustStep(Integer.valueOf(model.StepPhaseAdjustment));
               signalTab.setMaxcount(Integer.valueOf(model.AccumulatedMaxFrequency));
               signalTab.setPedgreen(Integer.valueOf(model.PedestrianGreenTime));
               signalTab.setPedgreenflash(Integer.valueOf(model.PedestrianGreenFlashTime));
               signalTab.setPeddalay(Integer.valueOf(model.PedestrianEarlyTime));
               signalTab.setPedearlyend(Integer.valueOf(model.PedestrianSlowTime));
               signalTab.setPersonbutton(model.PedestrianButtonActivated ? "1" : "0");
             }
 
             if (QueryMode == ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.LineCoordinationInduction)
             {
               signalTab.setGreenflashtime(Integer.valueOf(model.GreenFlashTime));
               signalTab.setYellowtime(Integer.valueOf(model.YellowTime));
               signalTab.setAllredtime(Integer.valueOf(model.RedTime));
               signalTab.setPedgreen(Integer.valueOf(model.PedestrianGreenTime));
               signalTab.setPedgreenflash(Integer.valueOf(model.PedestrianGreenFlashTime));
               signalTab.setPeddalay(Integer.valueOf(model.PedestrianEarlyTime));
               signalTab.setPedearlyend(Integer.valueOf(model.PedestrianSlowTime));
               signalTab.setPersonbutton(model.PedestrianButtonActivated ? "1" : "0");
 
               signalTab.setGreentime(Integer.valueOf(model.PhaseGreenTime));
               signalTab.setMingreen(Integer.valueOf(model.MinimumGreen));
               signalTab.setMaxgreen(Integer.valueOf(model.MaximumGreen));
               signalTab.setSenseinterval(Integer.valueOf(model.InductionInterval));
               signalTab.setYellowFlashTime(Integer.valueOf(model.YellowFlashTime));
               signalTab.setIscoor(model.CoordinationPhase ? "1" : "0");
               signalTab.setCoortime(Short.valueOf((short)model.PhaseDifference));
               signalTab.setIsMain(model.IsMainPhase ? "1" : "0");
               signalTab.setPhaseAdjustStep(Integer.valueOf(model.StepPhaseAdjustment));
               signalTab.setMaxcount(Integer.valueOf(model.AccumulatedMaxFrequency));
             }
 
             String nlight = "";
             nlight = nlight + (model.NorthLightGroup.getPassageStatus(1) ? "1" : "0");
             nlight = nlight + (model.NorthLightGroup.getPassageStatus(2) ? "1" : "0");
             nlight = nlight + (model.NorthLightGroup.getPassageStatus(3) ? "1" : "0");
             nlight = nlight + (model.NorthLightGroup.getPassageStatus(4) ? "1" : "0");
             nlight = nlight + (model.NorthLightGroup.getPassageStatus(5) ? "1" : "0");
             nlight = nlight + (model.NorthLightGroup.getPassageStatus(6) ? "1" : "0");
 
             signalTab.setNlight(TranslatorSignalToDB(nlight, lightlist, "1"));
 
             String elight = "";
             elight = elight + (model.EastLightGroup.getPassageStatus(1) ? "1" : "0");
             elight = elight + (model.EastLightGroup.getPassageStatus(2) ? "1" : "0");
             elight = elight + (model.EastLightGroup.getPassageStatus(3) ? "1" : "0");
             elight = elight + (model.EastLightGroup.getPassageStatus(4) ? "1" : "0");
             elight = elight + (model.EastLightGroup.getPassageStatus(5) ? "1" : "0");
             elight = elight + (model.EastLightGroup.getPassageStatus(6) ? "1" : "0");
 
             signalTab.setElight(TranslatorSignalToDB(elight, lightlist, "4"));
 
             String slight = "";
             slight = slight + (model.SouthLightGroup.getPassageStatus(1) ? "1" : "0");
             slight = slight + (model.SouthLightGroup.getPassageStatus(2) ? "1" : "0");
             slight = slight + (model.SouthLightGroup.getPassageStatus(3) ? "1" : "0");
             slight = slight + (model.SouthLightGroup.getPassageStatus(4) ? "1" : "0");
             slight = slight + (model.SouthLightGroup.getPassageStatus(5) ? "1" : "0");
             slight = slight + (model.SouthLightGroup.getPassageStatus(6) ? "1" : "0");
 
             signalTab.setSlight(TranslatorSignalToDB(slight, lightlist, "7"));
 
             String wlight = "";
             wlight = wlight + (model.WestLightGroup.getPassageStatus(1) ? "1" : "0");
             wlight = wlight + (model.WestLightGroup.getPassageStatus(2) ? "1" : "0");
             wlight = wlight + (model.WestLightGroup.getPassageStatus(3) ? "1" : "0");
             wlight = wlight + (model.WestLightGroup.getPassageStatus(4) ? "1" : "0");
             wlight = wlight + (model.WestLightGroup.getPassageStatus(5) ? "1" : "0");
             wlight = wlight + (model.WestLightGroup.getPassageStatus(6) ? "1" : "0");
 
             signalTab.setWlight(TranslatorSignalToDB(wlight, lightlist, "A"));
 
             signalTab.setSeq(inumber);
             signalTab.setPhasename(String.valueOf(inumber));
             signalTab.setPhaseno(inumber);
             signalTab.setSignalscheme((Signalscheme)signalschemelist.get(schemeindex.intValue()));
             signalstagetables.add(signalTab);
           }
           ((Signalscheme)signalschemelist.get(schemeindex.intValue())).setSignalstagetables(signalstagetables);
         }
       }
     }
 
     for (int i = 0; i < signalschemelist.size(); i++) {
       new SignalschemeService().Update((Signalscheme)signalschemelist.get(i));
     }
 
     rtnmap.put("success", "ok");
     this.resultObj = new JSONObject(rtnmap);
     setResultObj(this.resultObj);
 
     return "connect";
   }
 
   public String WriteAllScheme() throws Exception
   {
     int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
     Connect(Integer.valueOf(id));
 
     List lightlist = new SignallightsService().FindBySingalId(Integer.valueOf(id));
     Boolean success = Boolean.valueOf(true);
     List signalschemelist = new SignalschemeService().FindBySingalId(Integer.valueOf(id));
     for (int aa = 0; aa < signalschemelist.size(); aa++)
     {
       Signalscheme signalscheme = (Signalscheme)signalschemelist.get(aa);
       Integer inumber = Integer.valueOf(0);
       int dbcontrolmode = signalscheme.getControlmode().intValue();
       ownControlSchemeConfigurationEntry.ownControlSchemeControlMode QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.IndexOf(0);
       if (dbcontrolmode == 1)
         QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.Timing;
       else if (dbcontrolmode == 2)
         QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.Sensing;
       else if (dbcontrolmode == 3)
         QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.AdaptiveControl;
       else if (dbcontrolmode == 4)
         QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.LineCoordination;
       else if (dbcontrolmode == 5)
         QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.RegionalCoordination;
       else if (dbcontrolmode == 6)
         QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.LineCoordinationInduction;
       else if (dbcontrolmode == 7) {
         QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.TrainPriority;
       }
       Integer SchemeNo = signalscheme.getSchemeno();
 
       ownControlSchemeConfigurationEntry ControlSchemeConfiguration = new ownControlSchemeConfigurationEntry();
 
       ControlSchemeConfiguration.ControlMode = QueryMode;
       ControlSchemeConfiguration.SchemeNo = SchemeNo.intValue();
 
       if (signalscheme.getavailable().equals("1"))
       {
         for (Iterator iter = signalscheme.getSignalstagetables().iterator(); iter.hasNext(); ) {
           Signalstagetable jsonObject = (Signalstagetable)iter.next();
           ownControlSchemeConfigurationEntry.ownPhaseConfiguration e = ControlSchemeConfiguration.NewPhaseConfiguration();
           if ((QueryMode == ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.Timing) || (QueryMode == ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.LineCoordination) || 
             (QueryMode == ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.RegionalCoordination)) {
             if (jsonObject.getGreentime() != null)
               e.PhaseGreenTime = jsonObject.getGreentime().intValue();
           }
           else if ((QueryMode == ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.Sensing) || 
             (QueryMode == ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.AdaptiveControl)) {
             if (jsonObject.getMingreen() != null) {
               e.MinimumGreen = jsonObject.getMingreen().intValue();
             }
             if (jsonObject.getMaxgreen() != null) {
               e.MaximumGreen = jsonObject.getMaxgreen().intValue();
             }
             if (jsonObject.getSenseinterval() != null) {
               e.InductionInterval = jsonObject.getSenseinterval().intValue();
             }
           }
           if ((QueryMode == ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.LineCoordination) && 
             (jsonObject.getIscoor() != null)) {
             e.CoordinationPhase = jsonObject.getIscoor().equals("1");
             e.PhaseDifference = (jsonObject.getCoortime() == null ? 0 : jsonObject.getCoortime().intValue());
           }
 
           if (jsonObject.getYellowtime() != null) {
             e.YellowTime = jsonObject.getYellowtime().intValue();
           }
           if (jsonObject.getGreenflashtime() != null) {
             e.GreenFlashTime = jsonObject.getGreenflashtime().intValue();
           }
           if (jsonObject.getAllredtime() != null) {
             e.RedTime = jsonObject.getAllredtime().intValue();
           }
           if (jsonObject.getPedgreen() != null) {
             e.PedestrianGreenTime = jsonObject.getPedgreen().intValue();
           }
           if (jsonObject.getPedgreenflash() != null) {
             e.PedestrianGreenFlashTime = jsonObject.getPedgreenflash().intValue();
           }
           if (jsonObject.getPeddalay() != null) {
             e.PedestrianEarlyTime = jsonObject.getPeddalay().intValue();
           }
           if (jsonObject.getPedearlyend() != null) {
             e.PedestrianSlowTime = jsonObject.getPedearlyend().intValue();
           }
           if (jsonObject.getRedyellowHintTime() != null) {
             e.ExtinguishedYellow = jsonObject.getRedyellowHintTime().intValue();
           }
           if (jsonObject.getIsMain() != null)
             e.IsMainPhase = (jsonObject.getIsMain().equals("1"));
           else {
             e.IsMainPhase = false;
           }
           if (jsonObject.getPhaseAdjustStep() != null) {
             e.StepPhaseAdjustment = jsonObject.getPhaseAdjustStep().intValue();
           }
           if (jsonObject.getMaxcount() != null) {
             e.AccumulatedMaxFrequency = jsonObject.getMaxcount().intValue();
           }
 
           String light = jsonObject.getNlight();
           if (jsonObject.getNlight() != null)
           {
             e.NorthLightGroup.setPassageStgatus(1, light.substring(0, 1).equals("1"));
             e.NorthLightGroup.setPassageStgatus(2, light.substring(1, 2).equals("1"));
             e.NorthLightGroup.setPassageStgatus(3, light.substring(2, 3).equals("1"));
             e.NorthLightGroup.setPassageStgatus(4, light.substring(3, 4).equals("1"));
             e.NorthLightGroup.setPassageStgatus(5, light.substring(4, 5).equals("1"));
             e.NorthLightGroup.setPassageStgatus(6, light.substring(5, 6).equals("1"));
           }
 
           light = jsonObject.getElight();
           if (jsonObject.getElight() != null)
           {
             e.EastLightGroup.setPassageStgatus(1, light.substring(0, 1).equals("1"));
             e.EastLightGroup.setPassageStgatus(2, light.substring(1, 2).equals("1"));
             e.EastLightGroup.setPassageStgatus(3, light.substring(2, 3).equals("1"));
             e.EastLightGroup.setPassageStgatus(4, light.substring(3, 4).equals("1"));
             e.EastLightGroup.setPassageStgatus(5, light.substring(4, 5).equals("1"));
             e.EastLightGroup.setPassageStgatus(6, light.substring(5, 6).equals("1"));
           }
 
           light = jsonObject.getSlight();
           if (jsonObject.getSlight() != null)
           {
             e.SouthLightGroup.setPassageStgatus(1, light.substring(0, 1).equals("1"));
             e.SouthLightGroup.setPassageStgatus(2, light.substring(1, 2).equals("1"));
             e.SouthLightGroup.setPassageStgatus(3, light.substring(2, 3).equals("1"));
             e.SouthLightGroup.setPassageStgatus(4, light.substring(3, 4).equals("1"));
             e.SouthLightGroup.setPassageStgatus(5, light.substring(4, 5).equals("1"));
             e.SouthLightGroup.setPassageStgatus(6, light.substring(5, 6).equals("1"));
           }
 
           light = jsonObject.getWlight();
           if (jsonObject.getWlight() != null)
           {
             e.WestLightGroup.setPassageStgatus(1, light.substring(0, 1).equals("1"));
             e.WestLightGroup.setPassageStgatus(2, light.substring(1, 2).equals("1"));
             e.WestLightGroup.setPassageStgatus(3, light.substring(2, 3).equals("1"));
             e.WestLightGroup.setPassageStgatus(4, light.substring(3, 4).equals("1"));
             e.WestLightGroup.setPassageStgatus(5, light.substring(4, 5).equals("1"));
             e.WestLightGroup.setPassageStgatus(6, light.substring(5, 6).equals("1"));
           }
 
           e.PedestrianButtonActivated = (jsonObject.getPersonbutton() == "1");
 
           ControlSchemeConfiguration.PhaseConfigurations.add(e);
         }
 
       }
 
       Map rtnmap = new HashMap();
       ownControlSchemeConfigurationSetAnswer rtn = this.signal.setControlSchemeConfiguration(ControlSchemeConfiguration);
       if (rtn.getSucceed()) {
         rtnmap.put("success", "ok");
         WriteCommunicationLog(this.signal.getIP() + "信号机方案批量下发设置");
       } else {
         rtnmap.put("success", "");
       }
 
     }
 
     Map rtnmap = new HashMap();
     rtnmap.put("success", success.booleanValue() ? "ok" : "");
     this.resultObj = new JSONObject(rtnmap);
     setResultObj(this.resultObj);
 
     return "connect";
   }
 
   public String NewSignalWriteAllScheme(int id)
     throws Exception
   {
     String rtnmsg = "";
     int writenum = 0;
     List lightlist = new SignallightsService().FindBySingalId(Integer.valueOf(id));
     List signalschemelist = new SignalschemeService().FindBySingalId(Integer.valueOf(id));
     for (int aa = 0; aa < signalschemelist.size(); aa++) {
       if (((Signalscheme)signalschemelist.get(aa)).getavailable().equals("1")) {
         Signalscheme signalscheme = (Signalscheme)signalschemelist.get(aa);
         Integer inumber = Integer.valueOf(0);
 
         int dbcontrolmode = signalscheme.getControlmode().intValue();
         ownControlSchemeConfigurationEntry.ownControlSchemeControlMode QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.IndexOf(0);
         if (dbcontrolmode == 1)
           QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.Timing;
         else if (dbcontrolmode == 2)
           QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.Sensing;
         else if (dbcontrolmode == 3)
           QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.AdaptiveControl;
         else if (dbcontrolmode == 4)
           QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.LineCoordination;
         else if (dbcontrolmode == 5)
           QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.RegionalCoordination;
         else if (dbcontrolmode == 6)
           QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.LineCoordinationInduction;
         else if (dbcontrolmode == 7) {
           QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.TrainPriority;
         }
 
         ownControlSchemeConfigurationEntry ControlSchemeConfiguration = new ownControlSchemeConfigurationEntry();
 
         ControlSchemeConfiguration.ControlMode = QueryMode;
         ControlSchemeConfiguration.SchemeNo = 0;
 
         if (signalscheme.getavailable().equals("1"))
         {
           for (Iterator iter = signalscheme.getSignalstagetables().iterator(); iter.hasNext(); ) {
             Signalstagetable jsonObject = (Signalstagetable)iter.next();
             ownControlSchemeConfigurationEntry.ownPhaseConfiguration e = ControlSchemeConfiguration.NewPhaseConfiguration();
             if ((QueryMode == ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.Timing) || (QueryMode == ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.LineCoordination) || 
               (QueryMode == ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.RegionalCoordination)) {
               if (jsonObject.getGreentime() != null)
                 e.PhaseGreenTime = jsonObject.getGreentime().intValue();
             }
             else if ((QueryMode == ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.Sensing) || 
               (QueryMode == ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.AdaptiveControl)) {
               if (jsonObject.getMingreen() != null) {
                 e.MinimumGreen = jsonObject.getMingreen().intValue();
               }
               if (jsonObject.getMaxgreen() != null) {
                 e.MaximumGreen = jsonObject.getMaxgreen().intValue();
               }
               if (jsonObject.getSenseinterval() != null) {
                 e.InductionInterval = jsonObject.getSenseinterval().intValue();
               }
             }
             if ((QueryMode == ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.LineCoordination) && 
               (jsonObject.getIscoor() != null)) {
               e.CoordinationPhase = jsonObject.getIscoor().equals("1");
               e.PhaseDifference = (jsonObject.getCoortime() == null ? 0 : jsonObject.getCoortime().intValue());
             }
 
             if (jsonObject.getYellowtime() != null) {
               e.YellowTime = jsonObject.getYellowtime().intValue();
             }
             if (jsonObject.getGreenflashtime() != null) {
               e.GreenFlashTime = jsonObject.getGreenflashtime().intValue();
             }
             if (jsonObject.getAllredtime() != null) {
               e.RedTime = jsonObject.getAllredtime().intValue();
             }
             if (jsonObject.getPedgreen() != null) {
               e.PedestrianGreenTime = jsonObject.getPedgreen().intValue();
             }
             if (jsonObject.getPedgreenflash() != null) {
               e.PedestrianGreenFlashTime = jsonObject.getPedgreenflash().intValue();
             }
             if (jsonObject.getPeddalay() != null) {
               e.PedestrianEarlyTime = jsonObject.getPeddalay().intValue();
             }
             if (jsonObject.getPedearlyend() != null) {
               e.PedestrianSlowTime = jsonObject.getPedearlyend().intValue();
             }
             if (jsonObject.getPersonbutton() != null)
               e.PedestrianButtonActivated = (jsonObject.getPersonbutton().equals("1"));
             else {
               e.PedestrianButtonActivated = false;
             }
             if (jsonObject.getRedyellowHintTime() != null) {
               e.ExtinguishedYellow = jsonObject.getRedyellowHintTime().intValue();
             }
             if (jsonObject.getIsMain() != null)
               e.IsMainPhase = (jsonObject.getIsMain().equals("1"));
             else {
               e.IsMainPhase = false;
             }
             if (jsonObject.getPhaseAdjustStep() != null) {
               e.StepPhaseAdjustment = jsonObject.getPhaseAdjustStep().intValue();
             }
             if (jsonObject.getMaxcount() != null) {
               e.AccumulatedMaxFrequency = jsonObject.getMaxcount().intValue();
             }
 
             String light = TranslatorDBToSignal(jsonObject.getNlight(), lightlist, "1");
             if (jsonObject.getNlight() != null)
             {
               e.NorthLightGroup.setPassageStgatus(1, light.substring(0, 1).equals("1"));
               e.NorthLightGroup.setPassageStgatus(2, light.substring(1, 2).equals("1"));
               e.NorthLightGroup.setPassageStgatus(3, light.substring(2, 3).equals("1"));
               e.NorthLightGroup.setPassageStgatus(4, light.substring(3, 4).equals("1"));
               e.NorthLightGroup.setPassageStgatus(5, light.substring(4, 5).equals("1"));
               e.NorthLightGroup.setPassageStgatus(6, light.substring(5, 6).equals("1"));
             }
 
             light = TranslatorDBToSignal(jsonObject.getElight(), lightlist, "4");
             if (jsonObject.getElight() != null)
             {
               e.EastLightGroup.setPassageStgatus(1, light.substring(0, 1).equals("1"));
               e.EastLightGroup.setPassageStgatus(2, light.substring(1, 2).equals("1"));
               e.EastLightGroup.setPassageStgatus(3, light.substring(2, 3).equals("1"));
               e.EastLightGroup.setPassageStgatus(4, light.substring(3, 4).equals("1"));
               e.EastLightGroup.setPassageStgatus(5, light.substring(4, 5).equals("1"));
               e.EastLightGroup.setPassageStgatus(6, light.substring(5, 6).equals("1"));
             }
 
             light = TranslatorDBToSignal(jsonObject.getSlight(), lightlist, "7");
             if (jsonObject.getSlight() != null)
             {
               e.SouthLightGroup.setPassageStgatus(1, light.substring(0, 1).equals("1"));
               e.SouthLightGroup.setPassageStgatus(2, light.substring(1, 2).equals("1"));
               e.SouthLightGroup.setPassageStgatus(3, light.substring(2, 3).equals("1"));
               e.SouthLightGroup.setPassageStgatus(4, light.substring(3, 4).equals("1"));
               e.SouthLightGroup.setPassageStgatus(5, light.substring(4, 5).equals("1"));
               e.SouthLightGroup.setPassageStgatus(6, light.substring(5, 6).equals("1"));
             }
 
             light = TranslatorDBToSignal(jsonObject.getWlight(), lightlist, "A");
             if (jsonObject.getWlight() != null)
             {
               e.WestLightGroup.setPassageStgatus(1, light.substring(0, 1).equals("1"));
               e.WestLightGroup.setPassageStgatus(2, light.substring(1, 2).equals("1"));
               e.WestLightGroup.setPassageStgatus(3, light.substring(2, 3).equals("1"));
               e.WestLightGroup.setPassageStgatus(4, light.substring(3, 4).equals("1"));
               e.WestLightGroup.setPassageStgatus(5, light.substring(4, 5).equals("1"));
               e.WestLightGroup.setPassageStgatus(6, light.substring(5, 6).equals("1"));
             }
 
             e.PedestrianButtonActivated = (jsonObject.getPersonbutton() == "1");
 
             ControlSchemeConfiguration.PhaseConfigurations.add(e);
           }
 
         }
 
         ownControlSchemeConfigurationSetAnswer rtn = this.signal.setControlSchemeConfiguration(ControlSchemeConfiguration);
         if (rtn.getSucceed()) {
           rtnmsg = "";
           writenum++;
           WriteCommunicationLog(this.signal.getIP() + "新建信号机方案下发");
         } else {
           rtnmsg = rtnmsg + rtn.getErrorMessage();
         }
       }
 
     }
 
     if (!rtnmsg.equals(""))
       rtnmsg = "下发信号机方案失败！" + rtnmsg;
     else if (writenum == 0) {
       rtnmsg = "没有信号机方案下发成功！";
     }
     return rtnmsg;
   }
 
   public String RefreshWriteAllScheme(int id) throws Exception
   {
     String rtnmsg = "";
     String ErrorMsg = "";
     int writenum = 0;
 
     int[] schemecount = new int[7];
     ownSignalBaseInformationEntry prtn = this.signal.getSignalBaseInformation(new ownCmdSignalBaseInformation.ownSignalBaseInformationCommand[] { 
       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.configuredTimingSchemeCount, 
       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.configuredInductionSchemeCount, 
       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.configuredCoordinationSchemeCount, 
       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.configuredCoordinationInductionSchemeCount,
       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.configuredAdaptiveSchemeCount,
       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.configuredAreaCoordinationSchemeCount });
 
     if (prtn.getSucceed()) {
       schemecount[0] = prtn.configuredTimingSchemeCount;
       schemecount[1] = prtn.configuredInductionSchemeCount;
       schemecount[2] = 0;
       schemecount[3] = prtn.configuredCoordinationSchemeCount;
       schemecount[4] = prtn.configuredAreaCoordinationSchemeCount;
       schemecount[5] = prtn.configuredAdaptiveSchemeCount;
       schemecount[6] = prtn.configuredCoordinationInductionSchemeCount;
     }
 //System.out.println("***************************************");
     List lightlist = new SignallightsService().FindBySingalId(Integer.valueOf(id));
     List signalschemelist = new SignalschemeService().FindBySingalId(Integer.valueOf(id));
     for (int aa = 0; aa < signalschemelist.size(); aa++) {
       Signalscheme signalscheme = (Signalscheme)signalschemelist.get(aa);
       //System.out.println("11111111111111111111111111111111111");
       if ((signalscheme.getavailable().equals("1")) && (signalscheme.getSignalstagetables().size() > 0)) {
         Integer inumber = Integer.valueOf(0);
         int SchemeNo = signalscheme.getSchemeno() == null ? 0 : signalscheme.getSchemeno().intValue();
         //System.out.println("22222222222222222222222222222222");
         ownControlSchemeConfigurationEntry ControlSchemeConfiguration = new ownControlSchemeConfigurationEntry();
         int mode = signalscheme.getControlmode().intValue();
         if(mode==7 ||mode==8||mode==9)
         {
        	 continue;
         }
         ownControlSchemeConfigurationEntry.ownControlSchemeControlMode QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.IndexOf(0);
         if (mode == 3) {
           QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.LineCoordination;
           ControlSchemeConfiguration.SchemeNo = (SchemeNo > schemecount[3] ? 0 : SchemeNo);
         } else if (mode == 4) {
           QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.RegionalCoordination;
           ControlSchemeConfiguration.SchemeNo = (SchemeNo > schemecount[4] ? 0 : SchemeNo);
         } else if (mode == 1) {
           QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.Timing;
           ControlSchemeConfiguration.SchemeNo = (SchemeNo > schemecount[0] ? 0 : SchemeNo);
         } else if (mode == 2) {
           QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.Sensing;
           ControlSchemeConfiguration.SchemeNo = (SchemeNo > schemecount[1] ? 0 : SchemeNo);
         }if (mode == 5) {
           QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.AdaptiveControl;
           ControlSchemeConfiguration.SchemeNo = (SchemeNo > schemecount[5] ? 0 : SchemeNo);
         }if (mode == 6) {
             QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.LineCoordinationInduction;
             ControlSchemeConfiguration.SchemeNo = (SchemeNo > schemecount[6] ? 0 : SchemeNo);
           }
         //System.out.println("333333333333333333333333333333333333");
         ControlSchemeConfiguration.ControlMode = QueryMode;
 
         if (signalscheme.getavailable().equals("1") ) {
           for (Iterator iter = signalscheme.getSignalstagetables().iterator(); iter.hasNext(); ) {
             Signalstagetable jsonObject = (Signalstagetable)iter.next();
             ownControlSchemeConfigurationEntry.ownPhaseConfiguration e = ControlSchemeConfiguration.NewPhaseConfiguration();
            if ((QueryMode == ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.Sensing) || 
               (QueryMode == ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.AdaptiveControl)||
               (QueryMode == ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.LineCoordinationInduction)) {
               if (jsonObject.getMingreen() != null) {
                 e.MinimumGreen = jsonObject.getMingreen().intValue();
               }
               if (jsonObject.getMaxgreen() != null) {
                 e.MaximumGreen = jsonObject.getMaxgreen().intValue();
               }
               if (jsonObject.getSenseinterval() != null) {
                 e.InductionInterval = jsonObject.getSenseinterval().intValue();
               }
               
               if (jsonObject.getIsMain() != null) {
                   e.IsMainPhase = jsonObject.getIsMain()== "1"?true:false;
                 }
               if (jsonObject.getPhaseAdjustStep() != null) {
                   e.StepPhaseAdjustment = jsonObject.getPhaseAdjustStep().intValue();
                 }
               if (jsonObject.getMaxcount() != null) {
                   e.AccumulatedMaxFrequency = jsonObject.getMaxcount().intValue();
                 }
             }
             if ((QueryMode == ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.LineCoordination)|| 
            		 (QueryMode == ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.LineCoordinationInduction)) {
            	 if (jsonObject.getIscoor() != null) {
	               e.CoordinationPhase = jsonObject.getIscoor().equals("1");
	               e.PhaseDifference = (jsonObject.getCoortime() == null ? 0 : jsonObject.getCoortime().intValue());
            	 }
             }
             if (jsonObject.getGreentime() != null){
                 e.PhaseGreenTime = jsonObject.getGreentime().intValue();
             }
             if (jsonObject.getYellowtime() != null) {
               e.YellowTime = jsonObject.getYellowtime().intValue();
             }
             if (jsonObject.getGreenflashtime() != null) {
               e.GreenFlashTime = jsonObject.getGreenflashtime().intValue();
             }
             if (jsonObject.getRedyellowHintTime() != null){
                 e.ExtinguishedYellow = jsonObject.getRedyellowHintTime().intValue();
             }
             if (jsonObject.getYellowFlashTime() != null){
                 e.YellowFlashTime = jsonObject.getYellowFlashTime().intValue();
             }
             if (jsonObject.getAllredtime() != null) {
               e.RedTime = jsonObject.getAllredtime().intValue();
             }
             if (jsonObject.getPedgreen() != null) {
               e.PedestrianGreenTime = jsonObject.getPedgreen().intValue();
             }
             if (jsonObject.getPedgreenflash() != null) {
               e.PedestrianGreenFlashTime = jsonObject.getPedgreenflash().intValue();
             }
             if (jsonObject.getPeddalay() != null) {
               e.PedestrianEarlyTime = jsonObject.getPeddalay().intValue();
             }
             
             if (jsonObject.getPedearlyend() != null) {
               e.PedestrianSlowTime = jsonObject.getPedearlyend().intValue();
             }
             if (jsonObject.getPersonbutton() != null)
               e.PedestrianButtonActivated = (jsonObject.getPersonbutton().equals("1"));
             else {
               e.PedestrianButtonActivated = false;
             }
             //System.out.println("333333333333333331111111111111111111111111111");
             String light = TranslatorDBToSignal(jsonObject.getNlight(), lightlist, "1");
             if (jsonObject.getNlight() != null)
             {
               e.NorthLightGroup.setPassageStgatus(1, light.substring(0, 1).equals("1"));
               e.NorthLightGroup.setPassageStgatus(2, light.substring(1, 2).equals("1"));
               e.NorthLightGroup.setPassageStgatus(3, light.substring(2, 3).equals("1"));
               e.NorthLightGroup.setPassageStgatus(4, light.substring(3, 4).equals("1"));
               e.NorthLightGroup.setPassageStgatus(5, light.substring(4, 5).equals("1"));
               e.NorthLightGroup.setPassageStgatus(6, light.substring(5, 6).equals("1"));
               
               e.NorthLightGroup.setPassageStgatus(7, false);
			   e.NorthLightGroup.setPassageStgatus(8, false);
               
               e.NorthLightGroup2.setPassageStgatus(1, false);
			   e.NorthLightGroup2.setPassageStgatus(2, false);
			   e.NorthLightGroup2.setPassageStgatus(3, false);
			   e.NorthLightGroup2.setPassageStgatus(4, false);
			   e.NorthLightGroup2.setPassageStgatus(5, false);
			   e.NorthLightGroup2.setPassageStgatus(6, false);
			   e.NorthLightGroup2.setPassageStgatus(7, false);
			   e.NorthLightGroup2.setPassageStgatus(8, false);
             }
             //System.out.println("33333333333333333222222222222222222222");
             light = TranslatorDBToSignal(jsonObject.getElight(), lightlist, "4");
             if (jsonObject.getElight() != null)
             {
               e.EastLightGroup.setPassageStgatus(1, light.substring(0, 1).equals("1"));
               e.EastLightGroup.setPassageStgatus(2, light.substring(1, 2).equals("1"));
               e.EastLightGroup.setPassageStgatus(3, light.substring(2, 3).equals("1"));
               e.EastLightGroup.setPassageStgatus(4, light.substring(3, 4).equals("1"));
               e.EastLightGroup.setPassageStgatus(5, light.substring(4, 5).equals("1"));
               e.EastLightGroup.setPassageStgatus(6, light.substring(5, 6).equals("1"));
               
               e.EastLightGroup.setPassageStgatus(7, false);
			   e.EastLightGroup.setPassageStgatus(8, false);
			   
			   e.EastLightGroup2.setPassageStgatus(1, false);
			   e.EastLightGroup2.setPassageStgatus(2, false);
			   e.EastLightGroup2.setPassageStgatus(3, false);
			   e.EastLightGroup2.setPassageStgatus(4, false);
			   e.EastLightGroup2.setPassageStgatus(5, false);
			   e.EastLightGroup2.setPassageStgatus(6, false);
			   e.EastLightGroup2.setPassageStgatus(7, false);
			   e.EastLightGroup2.setPassageStgatus(8, false);
             }
             //System.out.println("3333333333333333344444444444444444444444444444444");
             light = TranslatorDBToSignal(jsonObject.getSlight(), lightlist, "7");
             if (jsonObject.getSlight() != null)
             {
               e.SouthLightGroup.setPassageStgatus(1, light.substring(0, 1).equals("1"));
               e.SouthLightGroup.setPassageStgatus(2, light.substring(1, 2).equals("1"));
               e.SouthLightGroup.setPassageStgatus(3, light.substring(2, 3).equals("1"));
               e.SouthLightGroup.setPassageStgatus(4, light.substring(3, 4).equals("1"));
               e.SouthLightGroup.setPassageStgatus(5, light.substring(4, 5).equals("1"));
               e.SouthLightGroup.setPassageStgatus(6, light.substring(5, 6).equals("1"));
               
               e.SouthLightGroup.setPassageStgatus(7, false);
			   e.SouthLightGroup.setPassageStgatus(8, false);
			   
			   e.SouthLightGroup2.setPassageStgatus(1, false);
			   e.SouthLightGroup2.setPassageStgatus(2, false);
			   e.SouthLightGroup2.setPassageStgatus(3, false);
			   e.SouthLightGroup2.setPassageStgatus(4, false);
			   e.SouthLightGroup2.setPassageStgatus(5, false);
			   e.SouthLightGroup2.setPassageStgatus(6, false);
			   e.SouthLightGroup2.setPassageStgatus(7, false);
			   e.SouthLightGroup2.setPassageStgatus(8, false);
             }
             //System.out.println("33333333333333333555555555555555555555555555");
             light = TranslatorDBToSignal(jsonObject.getWlight(), lightlist, "A");
             if (jsonObject.getWlight() != null)
             {
               e.WestLightGroup.setPassageStgatus(1, light.substring(0, 1).equals("1"));
               e.WestLightGroup.setPassageStgatus(2, light.substring(1, 2).equals("1"));
               e.WestLightGroup.setPassageStgatus(3, light.substring(2, 3).equals("1"));
               e.WestLightGroup.setPassageStgatus(4, light.substring(3, 4).equals("1"));
               e.WestLightGroup.setPassageStgatus(5, light.substring(4, 5).equals("1"));
               e.WestLightGroup.setPassageStgatus(6, light.substring(5, 6).equals("1"));
               
               e.WestLightGroup.setPassageStgatus(7, false);
			   e.WestLightGroup.setPassageStgatus(8, false);
			   
			   e.WestLightGroup2.setPassageStgatus(1, false);
			   e.WestLightGroup2.setPassageStgatus(2, false);
			   e.WestLightGroup2.setPassageStgatus(3, false);
			   e.WestLightGroup2.setPassageStgatus(4, false);
			   e.WestLightGroup2.setPassageStgatus(5, false);
			   e.WestLightGroup2.setPassageStgatus(6, false);
			   e.WestLightGroup2.setPassageStgatus(7, false);
			   e.WestLightGroup2.setPassageStgatus(8, false);
             }
 
             e.PedestrianButtonActivated = (jsonObject.getPersonbutton() == "1");
 
             ControlSchemeConfiguration.PhaseConfigurations.add(e);
           }
 
         }
         //System.out.println("444444444444444444444444444444");
         ownControlSchemeConfigurationSetAnswer rtn = this.signal.setControlSchemeConfiguration(ControlSchemeConfiguration);
         if (rtn.getSucceed()) {
           rtnmsg = "";
           writenum++;
           WriteCommunicationLog(this.signal.getIP() + "协调方案下发");
         } else {
           ErrorMsg = ErrorMsg + "方案" + String.valueOf(signalscheme.getWritecode()) + " " + rtn.getErrorMessage();
         }
       }
 
     }
 
     if (!ErrorMsg.equals("")) {
       rtnmsg = this.signal.getIP() + "下发信号机方案失败！" + ErrorMsg;
     } else {
       rtnmsg = "";
       clearsignalschemeflagbysig(id);
     }
 
     return rtnmsg;
   }
 
   public String ReadSignalReadAllScheme(int id)
     throws Exception
   {
     String ErrorMsg = "";
     try {
       List signalschemelist = ResetSchemeAvailable(new SignalschemeService().FindBySingalId(Integer.valueOf(id)));
       List signalschemelistnew = new ArrayList();
       for (int i = 0; i < signalschemelist.size(); i++) {
         if ((((Signalscheme)signalschemelist.get(i)).getControlmode().shortValue() == 8) || (((Signalscheme)signalschemelist.get(i)).getControlmode().shortValue() == 9))
         {
           ((Signalscheme)signalschemelist.get(i)).setavailable("1");
         } else {
           ((Signalscheme)signalschemelist.get(i)).setavailable("0");
           ((Signalscheme)signalschemelist.get(i)).setHaswrite("0");
           ((Signalscheme)signalschemelist.get(i)).setSignalstagetables(null);
         }
 
         new SignalschemeService().Update((Signalscheme)signalschemelist.get(i));
       }
       List lightlist = new SignallightsService().FindBySingalId(Integer.valueOf(id));
 
       ownControlSchemeListEntry rtn1 = this.signal.getControlSchemeList(ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.None);
       Map rtnmap = new HashMap();
 
       if (rtn1.getSucceed())
         for (int index = 0; index < rtn1.SchemeCount; index++)
         {
           ownControlSchemeListEntry.ownScheme scheme = (ownControlSchemeListEntry.ownScheme)rtn1.Schemes.get(index);
 
           int appednnum = 0;
           if (scheme.SchemeControlMode == ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.Sensing) {
             new Common(); appednnum = Common.TimingEndNO;
           }
           if (scheme.SchemeControlMode == ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.LineCoordination) {
             new Common(); appednnum = Common.SensingEndNO;
           }
           if (scheme.SchemeControlMode == ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.RegionalCoordination) {
             new Common(); appednnum = Common.LineCoordinationEndNO;
           }
           if (scheme.SchemeControlMode == ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.AdaptiveControl) {
             new Common(); appednnum = Common.RegionalCoordinationEndNO;
           }
           if (scheme.SchemeControlMode == ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.LineCoordinationInduction) {
             new Common(); appednnum = Common.AdaptiveControlEndNO;
           }
 
           Integer schemeindex = Integer.valueOf(appednnum + scheme.SchemeNo - 1);
 
           Set signalstagetables = new HashSet(0);
           ownControlSchemeConfigurationEntry.ownControlSchemeControlMode QueryMode = scheme.SchemeControlMode;
           Integer SchemeNo = Integer.valueOf(scheme.SchemeNo);
           Integer inumber = Integer.valueOf(0);
           ownControlSchemeConfigurationEntry rtn = this.signal.getControlSchemeConfiguration(QueryMode, SchemeNo.intValue());
           if ((rtn.getSucceed()) && (controlSchemeControlMode(QueryMode)))
           {
             for (int i = 0; i < rtn.PhaseConfigurations.size(); i++) {
               Signalstagetable signalTab = new Signalstagetable();
               inumber = Integer.valueOf(inumber.intValue() + 1);
               ownControlSchemeConfigurationEntry.ownPhaseConfiguration model = (ownControlSchemeConfigurationEntry.ownPhaseConfiguration)rtn.PhaseConfigurations.get(i);
               signalTab.setAllredtime(Integer.valueOf(model.RedTime));
 
               if (QueryMode == ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.Timing) {
                 signalTab.setGreentime(Integer.valueOf(model.PhaseGreenTime));
                 signalTab.setGreenflashtime(Integer.valueOf(model.GreenFlashTime));
                 signalTab.setYellowtime(Integer.valueOf(model.YellowTime));
                 signalTab.setYellowFlashTime(Integer.valueOf(model.YellowFlashTime));
                 signalTab.setRedyellowHintTime(Integer.valueOf(model.ExtinguishedYellow));
                 signalTab.setAllredtime(Integer.valueOf(model.RedTime));
                 signalTab.setPedgreen(Integer.valueOf(model.PedestrianGreenTime));
                 signalTab.setPedgreenflash(Integer.valueOf(model.PedestrianGreenFlashTime));
                 signalTab.setPeddalay(Integer.valueOf(model.PedestrianEarlyTime));
                 signalTab.setPedearlyend(Integer.valueOf(model.PedestrianSlowTime));
                 signalTab.setPersonbutton(model.PedestrianButtonActivated ? "1" : "0");
               }
               else if (QueryMode == ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.Sensing) {
                 signalTab.setGreentime(Integer.valueOf(model.PhaseGreenTime));
                 signalTab.setGreenflashtime(Integer.valueOf(model.GreenFlashTime));
                 signalTab.setMingreen(Integer.valueOf(model.MinimumGreen));
                 signalTab.setMaxgreen(Integer.valueOf(model.MaximumGreen));
                 signalTab.setSenseinterval(Integer.valueOf(model.InductionInterval));
                 signalTab.setYellowtime(Integer.valueOf(model.YellowTime));
                 signalTab.setYellowFlashTime(Integer.valueOf(model.YellowFlashTime));
                 signalTab.setRedyellowHintTime(Integer.valueOf(model.ExtinguishedYellow));
                 signalTab.setAllredtime(Integer.valueOf(model.RedTime));
                 signalTab.setIsMain(model.IsMainPhase ? "1" : "0");
                 signalTab.setPhaseAdjustStep(Integer.valueOf(model.StepPhaseAdjustment));
                 signalTab.setMaxcount(Integer.valueOf(model.AccumulatedMaxFrequency));
                 signalTab.setPedgreen(Integer.valueOf(model.PedestrianGreenTime));
                 signalTab.setPedgreenflash(Integer.valueOf(model.PedestrianGreenFlashTime));
                 signalTab.setPeddalay(Integer.valueOf(model.PedestrianEarlyTime));
                 signalTab.setPedearlyend(Integer.valueOf(model.PedestrianSlowTime));
                 signalTab.setPersonbutton(model.PedestrianButtonActivated ? "1" : "0");
               }
 
               if (QueryMode == ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.LineCoordination) {
                 signalTab.setGreentime(Integer.valueOf(model.PhaseGreenTime));
                 signalTab.setGreenflashtime(Integer.valueOf(model.GreenFlashTime));
                 signalTab.setIscoor(model.CoordinationPhase ? "1" : "0");
                 signalTab.setCoortime(Short.valueOf((short)model.PhaseDifference));
                 signalTab.setYellowtime(Integer.valueOf(model.YellowTime));
                 signalTab.setYellowFlashTime(Integer.valueOf(model.YellowFlashTime));
                 signalTab.setRedyellowHintTime(Integer.valueOf(model.ExtinguishedYellow));
                 signalTab.setAllredtime(Integer.valueOf(model.RedTime));
               }
 
               if (QueryMode == ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.RegionalCoordination) {
                 signalTab.setGreentime(Integer.valueOf(model.PhaseGreenTime));
                 signalTab.setGreenflashtime(Integer.valueOf(model.GreenFlashTime));
                 signalTab.setYellowtime(Integer.valueOf(model.YellowTime));
                 signalTab.setYellowFlashTime(Integer.valueOf(model.YellowFlashTime));
                 signalTab.setRedyellowHintTime(Integer.valueOf(model.ExtinguishedYellow));
                 signalTab.setAllredtime(Integer.valueOf(model.RedTime));
                 signalTab.setPedgreen(Integer.valueOf(model.PedestrianGreenTime));
                 signalTab.setPedgreenflash(Integer.valueOf(model.PedestrianGreenFlashTime));
                 signalTab.setPeddalay(Integer.valueOf(model.PedestrianEarlyTime));
                 signalTab.setPedearlyend(Integer.valueOf(model.PedestrianSlowTime));
                 signalTab.setPersonbutton(model.PedestrianButtonActivated ? "1" : "0");
               }
 
               if (QueryMode == ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.AdaptiveControl) {
                 signalTab.setGreentime(Integer.valueOf(model.PhaseGreenTime));
                 signalTab.setGreenflashtime(Integer.valueOf(model.GreenFlashTime));
                 signalTab.setMingreen(Integer.valueOf(model.MinimumGreen));
                 signalTab.setMaxgreen(Integer.valueOf(model.MaximumGreen));
                 signalTab.setSenseinterval(Integer.valueOf(model.InductionInterval));
                 signalTab.setYellowtime(Integer.valueOf(model.YellowTime));
                 signalTab.setYellowFlashTime(Integer.valueOf(model.YellowFlashTime));
                 signalTab.setRedyellowHintTime(Integer.valueOf(model.ExtinguishedYellow));
                 signalTab.setAllredtime(Integer.valueOf(model.RedTime));
                 signalTab.setIsMain(model.IsMainPhase ? "1" : "0");
                 signalTab.setPhaseAdjustStep(Integer.valueOf(model.StepPhaseAdjustment));
                 signalTab.setMaxcount(Integer.valueOf(model.AccumulatedMaxFrequency));
                 signalTab.setPedgreen(Integer.valueOf(model.PedestrianGreenTime));
                 signalTab.setPedgreenflash(Integer.valueOf(model.PedestrianGreenFlashTime));
                 signalTab.setPeddalay(Integer.valueOf(model.PedestrianEarlyTime));
                 signalTab.setPedearlyend(Integer.valueOf(model.PedestrianSlowTime));
                 signalTab.setPersonbutton(model.PedestrianButtonActivated ? "1" : "0");
               }
 
               if (QueryMode == ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.LineCoordinationInduction)
               {
                 signalTab.setGreenflashtime(Integer.valueOf(model.GreenFlashTime));
                 signalTab.setYellowtime(Integer.valueOf(model.YellowTime));
                 signalTab.setAllredtime(Integer.valueOf(model.RedTime));
                 signalTab.setPedgreen(Integer.valueOf(model.PedestrianGreenTime));
                 signalTab.setPedgreenflash(Integer.valueOf(model.PedestrianGreenFlashTime));
                 signalTab.setPeddalay(Integer.valueOf(model.PedestrianEarlyTime));
                 signalTab.setPedearlyend(Integer.valueOf(model.PedestrianSlowTime));
                 signalTab.setPersonbutton(model.PedestrianButtonActivated ? "1" : "0");
 
                 signalTab.setGreentime(Integer.valueOf(model.PhaseGreenTime));
                 signalTab.setMingreen(Integer.valueOf(model.MinimumGreen));
                 signalTab.setMaxgreen(Integer.valueOf(model.MaximumGreen));
                 signalTab.setSenseinterval(Integer.valueOf(model.InductionInterval));
                 signalTab.setYellowFlashTime(Integer.valueOf(model.YellowFlashTime));
                 signalTab.setIscoor(model.CoordinationPhase ? "1" : "0");
                 signalTab.setCoortime(Short.valueOf((short)model.PhaseDifference));
                 signalTab.setIsMain(model.IsMainPhase ? "1" : "0");
                 signalTab.setPhaseAdjustStep(Integer.valueOf(model.StepPhaseAdjustment));
                 signalTab.setMaxcount(Integer.valueOf(model.AccumulatedMaxFrequency));
               }
 
               String nlight = "";
               nlight = nlight + (model.NorthLightGroup.getPassageStatus(1) ? "1" : "0");
               nlight = nlight + (model.NorthLightGroup.getPassageStatus(2) ? "1" : "0");
               nlight = nlight + (model.NorthLightGroup.getPassageStatus(3) ? "1" : "0");
               nlight = nlight + (model.NorthLightGroup.getPassageStatus(4) ? "1" : "0");
               nlight = nlight + (model.NorthLightGroup.getPassageStatus(5) ? "1" : "0");
               nlight = nlight + (model.NorthLightGroup.getPassageStatus(6) ? "1" : "0");
 
               signalTab.setNlight(TranslatorSignalToDB(nlight, lightlist, "1"));
 
               String elight = "";
               elight = elight + (model.EastLightGroup.getPassageStatus(1) ? "1" : "0");
               elight = elight + (model.EastLightGroup.getPassageStatus(2) ? "1" : "0");
               elight = elight + (model.EastLightGroup.getPassageStatus(3) ? "1" : "0");
               elight = elight + (model.EastLightGroup.getPassageStatus(4) ? "1" : "0");
               elight = elight + (model.EastLightGroup.getPassageStatus(5) ? "1" : "0");
               elight = elight + (model.EastLightGroup.getPassageStatus(6) ? "1" : "0");
 
               signalTab.setElight(TranslatorSignalToDB(elight, lightlist, "4"));
 
               String slight = "";
               slight = slight + (model.SouthLightGroup.getPassageStatus(1) ? "1" : "0");
               slight = slight + (model.SouthLightGroup.getPassageStatus(2) ? "1" : "0");
               slight = slight + (model.SouthLightGroup.getPassageStatus(3) ? "1" : "0");
               slight = slight + (model.SouthLightGroup.getPassageStatus(4) ? "1" : "0");
               slight = slight + (model.SouthLightGroup.getPassageStatus(5) ? "1" : "0");
               slight = slight + (model.SouthLightGroup.getPassageStatus(6) ? "1" : "0");
 
               signalTab.setSlight(TranslatorSignalToDB(slight, lightlist, "7"));
 
               String wlight = "";
               wlight = wlight + (model.WestLightGroup.getPassageStatus(1) ? "1" : "0");
               wlight = wlight + (model.WestLightGroup.getPassageStatus(2) ? "1" : "0");
               wlight = wlight + (model.WestLightGroup.getPassageStatus(3) ? "1" : "0");
               wlight = wlight + (model.WestLightGroup.getPassageStatus(4) ? "1" : "0");
               wlight = wlight + (model.WestLightGroup.getPassageStatus(5) ? "1" : "0");
               wlight = wlight + (model.WestLightGroup.getPassageStatus(6) ? "1" : "0");
 
               signalTab.setWlight(TranslatorSignalToDB(wlight, lightlist, "A"));
 
               signalTab.setSeq(inumber);
               signalTab.setPhasename(String.valueOf(inumber));
               signalTab.setPhaseno(inumber);
               signalTab.setSignalscheme((Signalscheme)signalschemelist.get(schemeindex.intValue()));
               signalstagetables.add(signalTab);
             }
 
             if ((signalstagetables != null) && (signalstagetables.size() > 0))
             {
               for (Iterator iter = signalstagetables.iterator(); iter.hasNext(); ) {
                 Signalstagetable signalTab2 = (Signalstagetable)iter.next();
                 if (signalTab2 != null) {
                   System.out.println(signalTab2.getGreentime() + "    " + signalTab2.getGreenflashtime() + "    " + signalTab2.getYellowtime() + "    " + signalTab2.getYellowFlashTime());
                   System.out.println("name:::" + QueryMode.name());
                   System.out.println("scid:::" + ((Signalscheme)signalschemelist.get(schemeindex.intValue())).getSchemeid());
                   System.out.println("********************************");
                 }
               }
             }
 
             ((Signalscheme)signalschemelist.get(schemeindex.intValue())).setSignalstagetables(signalstagetables);
             ((Signalscheme)signalschemelist.get(schemeindex.intValue())).setavailable("1");
 
             ((Signalscheme)signalschemelist.get(schemeindex.intValue())).setHaswrite("0");
             ((Signalscheme)signalschemelist.get(schemeindex.intValue())).setSchemeno(Integer.valueOf(scheme.SchemeNo));
             new SignalschemeService().Update((Signalscheme)signalschemelist.get(schemeindex.intValue()));
           }
         }
       else
         ErrorMsg = "读取信号机方案失败！" + rtn1.getErrorMessage();
     }
     catch (Exception e)
     {
       ErrorMsg = "读取信号机方案失败" + e.getMessage();
     }
 
     return ErrorMsg;
   }
 
   public String ReadSignalReadTrainScheme(int id) throws Exception
   {
     String ErrorMsg = "";
     try {
       List signalschemelist = new SignalschemeService().FindTrainBySingalId(Integer.valueOf(id));
       for (int i = 0; i < signalschemelist.size(); i++) {
         ((SignalschemeTrain)signalschemelist.get(i)).setAvailable("0");
         ((SignalschemeTrain)signalschemelist.get(i)).setHaswrite("0");
       }
       List lightlist = new SignallightsService().FindBySingalId(Integer.valueOf(id));
 
       ownControlSchemeListEntry rtn1 = this.signal.getControlSchemeList(ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.TrainPriority);
       Map rtnmap = new HashMap();
 
       if (rtn1.getSucceed())
         for (int index = 0; index < rtn1.SchemeCount; index++)
         {
           ownControlSchemeListEntry.ownScheme scheme = (ownControlSchemeListEntry.ownScheme)rtn1.Schemes.get(index);
 
           int appednnum = 0;
 
           Integer schemeindex = Integer.valueOf(appednnum + scheme.SchemeNo - 1);
 
           Set signalstagetables = new HashSet(0);
           ownControlSchemeConfigurationEntry.ownControlSchemeControlMode QueryMode = scheme.SchemeControlMode;
           Integer SchemeNo = Integer.valueOf(scheme.SchemeNo);
           Integer inumber = Integer.valueOf(0);
           ownControlSchemeConfigurationEntry rtn = this.signal.getControlSchemeConfiguration(QueryMode, SchemeNo.intValue());
           if ((rtn.getSucceed()) && (QueryMode == ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.TrainPriority))
           {
             for (int i = 0; i < rtn.PhaseConfigurations.size(); i++) {
               SignalstagetableTrain signalTab = new SignalstagetableTrain();
               inumber = Integer.valueOf(inumber.intValue() + 1);
               ownControlSchemeConfigurationEntry.ownPhaseConfiguration model = (ownControlSchemeConfigurationEntry.ownPhaseConfiguration)rtn.PhaseConfigurations.get(i);
 
               signalTab.setGreentime(Short.valueOf((short)model.PhaseGreenTime));
               signalTab.setMingreen(Short.valueOf((short)model.MinimumGreen));
               signalTab.setMaxgreen(Short.valueOf((short)model.MaximumGreen));
               signalTab.setSenseinterval(Short.valueOf((short)model.InductionInterval));
               signalTab.setYellowFlashTime(Integer.valueOf(model.YellowFlashTime));
               signalTab.setIscoor(model.CoordinationPhase ? "1" : "0");
               signalTab.setCoortime(Short.valueOf((short)model.PhaseDifference));
               signalTab.setIsMain(model.IsMainPhase ? "1" : "0");
               signalTab.setPhaseAdjustStep(Integer.valueOf(model.StepPhaseAdjustment));
               signalTab.setMaxcount(Integer.valueOf(model.AccumulatedMaxFrequency));
 
               signalTab.setGreenflashtime(Short.valueOf((short)model.GreenFlashTime));
               signalTab.setYellowtime(Short.valueOf((short)model.YellowTime));
               signalTab.setAllredtime(Short.valueOf((short)model.RedTime));
               signalTab.setPedgreen(Short.valueOf((short)model.PedestrianGreenTime));
               signalTab.setPedgreenflash(Short.valueOf((short)model.PedestrianGreenFlashTime));
               signalTab.setPeddalay(Short.valueOf((short)model.PedestrianEarlyTime));
               signalTab.setPedearlyend(Short.valueOf((short)model.PedestrianSlowTime));
               signalTab.setPersonbutton(model.PedestrianButtonActivated ? "1" : "0");
 
               String nlight = "";
               nlight = nlight + (model.NorthLightGroup.getPassageStatus(1) ? "1" : "0");
               nlight = nlight + (model.NorthLightGroup.getPassageStatus(2) ? "1" : "0");
               nlight = nlight + (model.NorthLightGroup.getPassageStatus(3) ? "1" : "0");
               nlight = nlight + (model.NorthLightGroup.getPassageStatus(4) ? "1" : "0");
               nlight = nlight + (model.NorthLightGroup.getPassageStatus(5) ? "1" : "0");
               nlight = nlight + (model.NorthLightGroup.getPassageStatus(6) ? "1" : "0");
 
               signalTab.setNlight(TranslatorSignalToDB(nlight, lightlist, "1"));
 
               String elight = "";
               elight = elight + (model.EastLightGroup.getPassageStatus(1) ? "1" : "0");
               elight = elight + (model.EastLightGroup.getPassageStatus(2) ? "1" : "0");
               elight = elight + (model.EastLightGroup.getPassageStatus(3) ? "1" : "0");
               elight = elight + (model.EastLightGroup.getPassageStatus(4) ? "1" : "0");
               elight = elight + (model.EastLightGroup.getPassageStatus(5) ? "1" : "0");
               elight = elight + (model.EastLightGroup.getPassageStatus(6) ? "1" : "0");
 
               signalTab.setElight(TranslatorSignalToDB(elight, lightlist, "4"));
 
               String slight = "";
               slight = slight + (model.SouthLightGroup.getPassageStatus(1) ? "1" : "0");
               slight = slight + (model.SouthLightGroup.getPassageStatus(2) ? "1" : "0");
               slight = slight + (model.SouthLightGroup.getPassageStatus(3) ? "1" : "0");
               slight = slight + (model.SouthLightGroup.getPassageStatus(4) ? "1" : "0");
               slight = slight + (model.SouthLightGroup.getPassageStatus(5) ? "1" : "0");
               slight = slight + (model.SouthLightGroup.getPassageStatus(6) ? "1" : "0");
 
               signalTab.setSlight(TranslatorSignalToDB(slight, lightlist, "7"));
 
               String wlight = "";
               wlight = wlight + (model.WestLightGroup.getPassageStatus(1) ? "1" : "0");
               wlight = wlight + (model.WestLightGroup.getPassageStatus(2) ? "1" : "0");
               wlight = wlight + (model.WestLightGroup.getPassageStatus(3) ? "1" : "0");
               wlight = wlight + (model.WestLightGroup.getPassageStatus(4) ? "1" : "0");
               wlight = wlight + (model.WestLightGroup.getPassageStatus(5) ? "1" : "0");
               wlight = wlight + (model.WestLightGroup.getPassageStatus(6) ? "1" : "0");
 
               signalTab.setWlight(TranslatorSignalToDB(wlight, lightlist, "A"));
 
               signalTab.setSeq(new BigDecimal(inumber.intValue()));
               signalTab.setPhasename(String.valueOf(inumber));
               signalTab.setPhaseno(Short.valueOf(inumber.shortValue()));
               signalTab.setSignalscheme((SignalschemeTrain)signalschemelist.get(schemeindex.intValue()));
               signalstagetables.add(signalTab);
             }
 
             if ((signalstagetables != null) && (signalstagetables.size() > 0))
             {
               for (Iterator iter = signalstagetables.iterator(); iter.hasNext(); ) {
                 SignalstagetableTrain signalTab2 = (SignalstagetableTrain)iter.next();
                 if (signalTab2 != null) {
                   System.out.println(signalTab2.getGreentime() + "    " + signalTab2.getGreenflashtime() + "    " + signalTab2.getYellowtime() + "    " + signalTab2.getYellowFlashTime());
                   System.out.println("name:::" + QueryMode.name());
                   System.out.println("scid:::" + ((SignalschemeTrain)signalschemelist.get(schemeindex.intValue())).getSchemeid());
                   System.out.println("********************************");
                 }
               }
             }
 
             ((SignalschemeTrain)signalschemelist.get(schemeindex.intValue())).setSignalstagetables(signalstagetables);
             ((SignalschemeTrain)signalschemelist.get(schemeindex.intValue())).setAvailable("1");
 
             ((SignalschemeTrain)signalschemelist.get(schemeindex.intValue())).setHaswrite("0");
             ((SignalschemeTrain)signalschemelist.get(schemeindex.intValue())).setSchemeno(Short.valueOf((short)scheme.SchemeNo));
             new SignalschemeService().UpdateTrain((SignalschemeTrain)signalschemelist.get(schemeindex.intValue()));
           }
         }
       else
         ErrorMsg = "读取信号机火车方案失败！" + rtn1.getErrorMessage();
     }
     catch (Exception e)
     {
       ErrorMsg = "读取信号机火车方案失败" + e.getMessage();
     }
 
     return ErrorMsg;
   }
 
   private boolean controlSchemeControlMode(ownControlSchemeConfigurationEntry.ownControlSchemeControlMode ControlMode) {
     boolean flag = false;
     if (ControlMode == ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.Timing)
       flag = true;
     else if (ControlMode == ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.Sensing)
       flag = true;
     else if (ControlMode == ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.AdaptiveControl)
       flag = true;
     else if (ControlMode == ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.LineCoordination)
       flag = true;
     else if (ControlMode == ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.RegionalCoordination)
       flag = true;
     else if (ControlMode == ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.LineCoordinationInduction) {
       flag = true;
     }
 
     return flag;
   }
 
   public String ReadSignalPhase() throws Exception
   {
     int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
     Connect(Integer.valueOf(id));
     List lightlist = new SignallightsService().FindBySingalId(Integer.valueOf(id));
 
     int _schemeid = Integer.valueOf(ServletActionContext.getRequest().getParameter("schemeid")).intValue();
     Signalscheme signalscheme = new SignalschemeService().FindById(Integer.valueOf(_schemeid));
 
     int schemeno = signalscheme.getWritecode().intValue();
     int phaseNo = Integer.valueOf(ServletActionContext.getRequest().getParameter("phaseNo")).intValue();
 
     Map rtnmap = new HashMap();
     ownControlSchemeConfigurationEntry.ownControlSchemeControlMode controlmode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.None;
 
     int dbcontrolmode = signalscheme.getControlmode().intValue();
     if (dbcontrolmode == 1)
       controlmode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.Timing;
     else if (dbcontrolmode == 2)
       controlmode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.Sensing;
     else if (dbcontrolmode == 3)
       controlmode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.AdaptiveControl;
     else if (dbcontrolmode == 4)
       controlmode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.LineCoordination;
     else if (dbcontrolmode == 5)
       controlmode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.RegionalCoordination;
     else if (dbcontrolmode == 6)
       controlmode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.LineCoordinationInduction;
     else if (dbcontrolmode == 7) {
       controlmode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.TrainPriority;
     }
 
     ownPhaseConfigurationEntry model = this.signal.getPhaseConfigurationEntry(controlmode, signalscheme.getSchemeno().intValue(), phaseNo);
     if (model.getSucceed())
     {
       Signalstagetable signalTab = new Signalstagetable();
 
       if ((controlmode == ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.Timing) || (controlmode == ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.LineCoordination) || 
         (controlmode == ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.RegionalCoordination))
       {
         signalTab.setGreentime(Integer.valueOf(model.PhaseGreenTime));
       }
       else if ((controlmode == ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.Sensing) || (controlmode == ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.AdaptiveControl))
       {
         signalTab.setMingreen(Integer.valueOf(model.MinimumGreen));
         signalTab.setMaxgreen(Integer.valueOf(model.MaximumGreen));
         signalTab.setSenseinterval(Integer.valueOf(model.InductionInterval));
       }
       if (controlmode == ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.LineCoordination)
       {
         signalTab.setIscoor(model.CoordinationPhase ? "1" : "0");
         signalTab.setCoortime(Short.valueOf(Short.parseShort(Integer.toString(model.PhaseDifference))));
       }
 
       signalTab.setGreenflashtime(Integer.valueOf(model.GreenFlashTime));
       signalTab.setYellowtime(Integer.valueOf(model.YellowTime));
       signalTab.setAllredtime(Integer.valueOf(model.RedTime));
       signalTab.setPedgreen(Integer.valueOf(model.PedestrianGreenTime));
       signalTab.setPedgreenflash(Integer.valueOf(model.PedestrianGreenFlashTime));
       signalTab.setPeddalay(Integer.valueOf(model.PedestrianEarlyTime));
       signalTab.setPedearlyend(Integer.valueOf(model.PedestrianSlowTime));
 
       String nlight = "";
       nlight = nlight + (model.NorthLightGroup.getPassageStatus(1) ? "1" : "0");
       nlight = nlight + (model.NorthLightGroup.getPassageStatus(2) ? "1" : "0");
       nlight = nlight + (model.NorthLightGroup.getPassageStatus(3) ? "1" : "0");
       nlight = nlight + (model.NorthLightGroup.getPassageStatus(4) ? "1" : "0");
       nlight = nlight + (model.NorthLightGroup.getPassageStatus(5) ? "1" : "0");
       nlight = nlight + (model.NorthLightGroup.getPassageStatus(6) ? "1" : "0");
 
       signalTab.setNlight(nlight);
 
       String elight = "";
       elight = elight + (model.EastLightGroup.getPassageStatus(1) ? "1" : "0");
       elight = elight + (model.EastLightGroup.getPassageStatus(2) ? "1" : "0");
       elight = elight + (model.EastLightGroup.getPassageStatus(3) ? "1" : "0");
       elight = elight + (model.EastLightGroup.getPassageStatus(4) ? "1" : "0");
       elight = elight + (model.EastLightGroup.getPassageStatus(5) ? "1" : "0");
       elight = elight + (model.EastLightGroup.getPassageStatus(6) ? "1" : "0");
 
       signalTab.setElight(elight);
 
       String slight = "";
       slight = slight + (model.SouthLightGroup.getPassageStatus(1) ? "1" : "0");
       slight = slight + (model.SouthLightGroup.getPassageStatus(2) ? "1" : "0");
       slight = slight + (model.SouthLightGroup.getPassageStatus(3) ? "1" : "0");
       slight = slight + (model.SouthLightGroup.getPassageStatus(4) ? "1" : "0");
       slight = slight + (model.SouthLightGroup.getPassageStatus(5) ? "1" : "0");
       slight = slight + (model.SouthLightGroup.getPassageStatus(6) ? "1" : "0");
 
       signalTab.setSlight(slight);
 
       String wlight = "";
       wlight = wlight + (model.WestLightGroup.getPassageStatus(1) ? "1" : "0");
       wlight = wlight + (model.WestLightGroup.getPassageStatus(2) ? "1" : "0");
       wlight = wlight + (model.WestLightGroup.getPassageStatus(3) ? "1" : "0");
       wlight = wlight + (model.WestLightGroup.getPassageStatus(4) ? "1" : "0");
       wlight = wlight + (model.WestLightGroup.getPassageStatus(5) ? "1" : "0");
       wlight = wlight + (model.WestLightGroup.getPassageStatus(6) ? "1" : "0");
 
       signalTab.setWlight(wlight);
 
       signalTab.setSeq(Integer.valueOf(model.PhaseNo));
       signalTab.setPhasename(String.valueOf(model.PhaseNo));
       signalTab.setPhaseno(Integer.valueOf(model.PhaseNo));
 
       rtnmap.put("nlight", signalTab.getNlight());
       rtnmap.put("elight", signalTab.getElight());
       rtnmap.put("slight", signalTab.getSlight());
       rtnmap.put("wlight", signalTab.getWlight());
 
       rtnmap.put("success", "ok");
     } else {
       rtnmap.put("success", "");
     }
 
     this.resultObj = new JSONObject(rtnmap);
     setResultObj(this.resultObj);
 
     return "connect";
   }
 
   public String DeleteSignalPhase()
     throws Exception
   {
     int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
     Connect(Integer.valueOf(id));
 
     int _schemeid = Integer.valueOf(ServletActionContext.getRequest().getParameter("schemeid")).intValue();
     Signalscheme signalscheme = new SignalschemeService().FindById(Integer.valueOf(_schemeid));
 
     int schemeno = signalscheme.getWritecode().intValue();
     int phaseNo = Integer.valueOf(ServletActionContext.getRequest().getParameter("phaseNo")).intValue();
 
     Map rtnmap = new HashMap();
 
     int dbcontrolmode = signalscheme.getControlmode().intValue();
     ownControlSchemeConfigurationEntry.ownControlSchemeControlMode controlmode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.None;
     if (dbcontrolmode == 1)
       controlmode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.Timing;
     else if (dbcontrolmode == 2)
       controlmode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.Sensing;
     else if (dbcontrolmode == 3)
       controlmode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.AdaptiveControl;
     else if (dbcontrolmode == 4)
       controlmode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.LineCoordination;
     else if (dbcontrolmode == 5)
       controlmode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.RegionalCoordination;
     else if (dbcontrolmode == 6)
       controlmode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.LineCoordinationInduction;
     else if (dbcontrolmode == 7) {
       controlmode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.TrainPriority;
     }
 
     ownPhaseConfigurationSetAnswer model = this.signal.deletePhaseConfigurationEntry(controlmode, signalscheme.getSchemeno().intValue(), phaseNo);
     if (model.getSucceed())
       rtnmap.put("success", "ok");
     else {
       rtnmap.put("success", "");
     }
 
     this.resultObj = new JSONObject(rtnmap);
     setResultObj(this.resultObj);
 
     return "connect";
   }
   public String DelDailyPlan() throws Exception {
        try
        {
                int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID"));
                int dayplanid = Integer.valueOf(ServletActionContext.getRequest().getParameter("DAYPLANID"));
                Connect(id);
                System.out.println("DelDailyPlan id="+dayplanid);
                Map rtnmap = new HashMap();
                ownDailyPlanSetAnswer rtn = this.signal.deleteDailyPlan(dayplanid);
                if (rtn.getSucceed())
                {
                        rtnmap.put("success", "ok");
                }
                else rtnmap.put("success", "");
	 
                this.resultObj = new JSONObject(rtnmap);
                setResultObj(this.resultObj);
         }
         catch(Exception e)
         {
                System.out.println(e.toString());
         }
         return "connect";
   }
	/*e
	 * 2.15.1.	查询日计划 不经过数据库
	 */
	public String ReadDailyPlan() throws Exception {
	     int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
	     
	     int dayplanid = Integer.valueOf(ServletActionContext.getRequest().getParameter("DAYPLANID")).intValue();
	     Connect(Integer.valueOf(id));
		
		ArrayList<Map<String, String>> al = new ArrayList();
		Map rtnmap = new HashMap();

		ownDailyPlanEntry rtn = signal.getDailyPlan(dayplanid);
		rtnmap.put("dayplanid", rtn.PlanNo);
		rtnmap.put("TimeIntervalCount", rtn.TimeIntervalCount());
		if (rtn.getSucceed()){
			
			for (int i=0;i<rtn.TimeIntervalCount();i++){
					ownTimeInterval model = rtn.TimeIntervals.get(i);
					Map m = new HashMap();
					m.put("StartHour", model.StartHour);
					m.put("StartMinute", model.StartMinute);
					m.put("ControlMode", model.ControlMode.getIndex());
					m.put("schemeNo", model.PlanNo);
					al.add(m);
				}
					
	    	rtnmap.put("success", "ok");	
	    	
	    }else{
	    	rtnmap.put("success", "");	
	    	
	    }	
		rtnmap.put("total", al.size());
		rtnmap.put("rows", al);
		 
		resultObj=new JSONObject(rtnmap); 
		setResultObj(resultObj); 
		System.out.println(resultObj);
		return "connect";
	}
	
	/*
	 * 2.15.4.	设置日计划 不经过数据库
	 */
	@SuppressWarnings("unchecked")
	public String WriteDailyPlan() throws Exception {
	     int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
	     int dayplanid = Integer.valueOf(ServletActionContext.getRequest().getParameter("DAYPLANID")).intValue();
	     Connect(Integer.valueOf(id));
		Map rtnmap = new HashMap();
		ownSignalBaseInformationEntry rtnConfig = signal.getSignalBaseInformation(new ownSignalBaseInformationCommand[] { ownSignalBaseInformationCommand.configuredDailyPlanCount });
		if (rtnConfig.getSucceed()) {
			if (dayplanid > rtnConfig.configuredDailyPlanCount) {
				dayplanid = 0;
			}
			resultObj = JSONObject.parseObject(getJsonObjects());
			System.out.println(resultObj);
			Map map = new HashMap();
			for (Iterator iter = resultObj.keySet().iterator(); iter.hasNext();) {
				String key = (String) iter.next();
				map.put(key, resultObj.get(key));
			}

			JSONArray array = JSONArray.parseArray(map.get("periods")
					.toString());
			
			ownDailyPlanEntry DailyPlanEntry = new ownDailyPlanEntry();
			//kangyf update 6 24
			DailyPlanEntry.PlanNo = dayplanid;
			for (Iterator iter = array.iterator(); iter.hasNext();) {
				JSONObject jsonObject = (JSONObject) iter.next();
				ownTimeInterval e = DailyPlanEntry.NewTimeInterval();
				e.StartHour = jsonObject.getInteger("StartHour");
				e.StartMinute = jsonObject.getInteger("StartMinute");
				e.ControlMode = ownDailayControlSchemeControlMode.IndexOf(jsonObject.getInteger("ControlMode"));
				e.PlanNo = jsonObject.getInteger("schemeno");
				DailyPlanEntry.TimeIntervals.add(e);

			}
			ownDailyPlanSetAnswer rtn = signal.setDailyPlan(DailyPlanEntry);
			if (rtn.getSucceed()) {
				rtnmap.put("success", "ok");
                                                                    WriteCommunicationLog(this.signal.getIP() + "日计划下发设置");
			} else {
				rtnmap.put("success", "");
			}
		} else {
			rtnmap.put("success", "");
		}
		resultObj = new JSONObject(rtnmap);
		setResultObj(resultObj);
		System.out.println(resultObj);
		return "connect";
				  
	}
   
   public String ReadDayplan()
     throws Exception
   {
     int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
 
     int dayplanid = Integer.valueOf(ServletActionContext.getRequest().getParameter("DAYPLANID")).intValue();
     Connect(Integer.valueOf(id));
     Signaldayplan signaldayplan = new SignaldayplanService().FindById(Integer.valueOf(dayplanid));
     Set signaldayplanperiods = new HashSet(0);
 
     Map rtnmap = new HashMap();
 
     ownDailyPlanEntry rtn = this.signal.getDailyPlan(signaldayplan.getWritecode().intValue());
     if (rtn.getSucceed())
     {
       List arrlist = new SignalschemeService().FindBySingalId(Integer.valueOf(id));
 
       for (int i = 0; i < rtn.TimeIntervalCount(); i++) {
         ownDailyPlanEntry.ownTimeInterval model = (ownDailyPlanEntry.ownTimeInterval)rtn.TimeIntervals.get(i);
         Signaldayplanperiod planperiod = new Signaldayplanperiod();
 
         if (i < rtn.TimeIntervalCount()) {
           ownDailyPlanEntry.ownTimeInterval modelnext = (ownDailyPlanEntry.ownTimeInterval)rtn.TimeIntervals.get(i);
           planperiod.setStarthour(Integer.valueOf(modelnext.StartHour));
           planperiod.setStartminute(Integer.valueOf(modelnext.StartMinute));
           System.out.println(modelnext.StartHour);
           System.out.println(modelnext.StartMinute);
           planperiod.setStartsecond(Integer.valueOf(0));
         }
         planperiod.setSignaldayplan(signaldayplan);
 
         int mode = model.ControlMode.getIndex();
         int schememode = 1;
         if (model.ControlMode == ownDailyPlanEntry.ownDailayControlSchemeControlMode.Timing)
           schememode = 1;
         else if (model.ControlMode == ownDailyPlanEntry.ownDailayControlSchemeControlMode.Sensing)
           schememode = 2;
         else if (model.ControlMode == ownDailyPlanEntry.ownDailayControlSchemeControlMode.LineCoordination)
           schememode = 3;
         else if (model.ControlMode == ownDailyPlanEntry.ownDailayControlSchemeControlMode.RegionalCoordination)
           schememode = 4;
         else if (model.ControlMode == ownDailyPlanEntry.ownDailayControlSchemeControlMode.AdaptiveControl)
           schememode = 5;
         else if (model.ControlMode == ownDailyPlanEntry.ownDailayControlSchemeControlMode.LineCoordinationInduction)
           schememode = 6;
         else if (model.ControlMode == ownDailyPlanEntry.ownDailayControlSchemeControlMode.Close) {
           schememode = 8;
         }
         else if (model.ControlMode == ownDailyPlanEntry.ownDailayControlSchemeControlMode.YellowFlash) {
           schememode = 9;
         }
         planperiod.setControlmode(Integer.valueOf(schememode));
         Signalscheme signalscheme = new Signalscheme();
         for (int j = 0; j < arrlist.size(); j++) {
           int useschemeno = ((Signalscheme)arrlist.get(j)).getSchemeno() == null ? 0 : ((Signalscheme)arrlist.get(j)).getSchemeno().intValue();
           if ((model.PlanNo == useschemeno) && (schememode == ((Signalscheme)arrlist.get(j)).getControlmode().intValue())) {
             signalscheme = (Signalscheme)arrlist.get(j);
             break;
           }
         }
         planperiod.setSignalscheme(signalscheme);
 
         signaldayplanperiods.add(planperiod);
       }
       signaldayplan.setSignaldayplanperiods(signaldayplanperiods);
       signaldayplan.setAvailable("1");
 
       signaldayplan.setHaswrite("0");
       signaldayplan.setSchemeno(Integer.valueOf(rtn.PlanNo));
       new SignaldayplanService().Update(signaldayplan);
 
       rtnmap.put("success", "ok");
     }
     else {
       rtnmap.put("success", "");
     }
 
     this.resultObj = new JSONObject(rtnmap);
     setResultObj(this.resultObj);
 
     return "connect";
   }
 
   public String WriteDayplan()
     throws Exception
   {
     int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
     int dayplanid = Integer.valueOf(ServletActionContext.getRequest().getParameter("DAYPLANID")).intValue();
     Connect(Integer.valueOf(id));
 
     Map rtnmap = new HashMap();
 
     int dayplancount = 0;
     ownSignalBaseInformationEntry prtn = this.signal.getSignalBaseInformation(new ownCmdSignalBaseInformation.ownSignalBaseInformationCommand[] { 
       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.configuredDailyPlanCount });
 
     if (prtn.getSucceed()) {
       dayplancount = prtn.configuredDailyPlanCount;
     }
 
     Signaldayplan signaldayplan = new SignaldayplanService().FindById(Integer.valueOf(dayplanid));
     if (signaldayplan.getSignaldayplanperiods().size() > 0) {
       ownDailyPlanEntry DailyPlanEntry = new ownDailyPlanEntry();
 
       if (signaldayplan.getWritecode().intValue() > dayplancount)
         DailyPlanEntry.PlanNo = 0;
       else {
         DailyPlanEntry.PlanNo = (signaldayplan.getSchemeno() == null ? 0 : signaldayplan.getSchemeno().intValue());
       }
 
       for (Iterator iter = signaldayplan.getSignaldayplanperiods().iterator(); iter.hasNext(); ) {
         Signaldayplanperiod model = (Signaldayplanperiod)iter.next();
         ownDailyPlanEntry.ownTimeInterval e = DailyPlanEntry.NewTimeInterval();
         e.StartHour = model.getStarthour().intValue();
         e.StartMinute = model.getStartminute().intValue();
 
         int dbcontrolmode = model.getSignalscheme().getControlmode().intValue();
         ownDailyPlanEntry.ownDailayControlSchemeControlMode QueryMode = ownDailyPlanEntry.ownDailayControlSchemeControlMode.IndexOf(0);
         if (dbcontrolmode == 1)
           QueryMode = ownDailyPlanEntry.ownDailayControlSchemeControlMode.Timing;
         else if (dbcontrolmode == 2)
           QueryMode = ownDailyPlanEntry.ownDailayControlSchemeControlMode.Sensing;
         else if (dbcontrolmode == 3)
           QueryMode = ownDailyPlanEntry.ownDailayControlSchemeControlMode.LineCoordination;
         else if (dbcontrolmode == 4)
           QueryMode = ownDailyPlanEntry.ownDailayControlSchemeControlMode.RegionalCoordination;
         else if (dbcontrolmode == 5)
           QueryMode = ownDailyPlanEntry.ownDailayControlSchemeControlMode.AdaptiveControl;
         else if (dbcontrolmode == 6)
           QueryMode = ownDailyPlanEntry.ownDailayControlSchemeControlMode.LineCoordinationInduction;
         else if (dbcontrolmode == 8)
           QueryMode = ownDailyPlanEntry.ownDailayControlSchemeControlMode.Close;
         else if (dbcontrolmode == 9) {
           QueryMode = ownDailyPlanEntry.ownDailayControlSchemeControlMode.YellowFlash;
         }
 
         e.PlanNo = model.getSignalscheme().getSchemeno().intValue();
         e.ControlMode = QueryMode;
         DailyPlanEntry.TimeIntervals.add(e);
       }
 
       ownDailyPlanSetAnswer rtn = this.signal.setDailyPlan(DailyPlanEntry);
       if (rtn.getSucceed()) {
         rtnmap.put("success", "ok");
         RefreshDayPlanSchemeno(dayplanid);
         WriteCommunicationLog(this.signal.getIP() + "日计划下发设置");
       } else {
         rtnmap.put("success", "");
       }
     } else {
       rtnmap.put("success", "");
     }
 
     this.resultObj = new JSONObject(rtnmap);
     setResultObj(this.resultObj);
 
     return "connect";
   }
 
   public String WriteDayplanEx()
     throws Exception
   {
     int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
     int dayplanid = Integer.valueOf(ServletActionContext.getRequest().getParameter("DAYPLANID")).intValue();
     Connect(Integer.valueOf(id));
 
     Map rtnmap = new HashMap();
 
     int dayplancount = 0;
     ownSignalBaseInformationEntry prtn = this.signal.getSignalBaseInformation(new ownCmdSignalBaseInformation.ownSignalBaseInformationCommand[] { 
       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.configuredDailyPlanCount });
 
     if (prtn.getSucceed()) {
       dayplancount = prtn.configuredDailyPlanCount;
     }
 
     Signaldayplan signaldayplan = new SignaldayplanService().FindById(Integer.valueOf(dayplanid));
     if (signaldayplan.getSignaldayplanperiods().size() > 0) {
       ownDailyPlanEntry DailyPlanEntry = new ownDailyPlanEntry();
 
       if (signaldayplan.getWritecode().intValue() > dayplancount)
         DailyPlanEntry.PlanNo = 0;
       else {
         DailyPlanEntry.PlanNo = (signaldayplan.getSchemeno() == null ? 0 : signaldayplan.getSchemeno().intValue());
       }
 
       for (Iterator iter = signaldayplan.getSignaldayplanperiods().iterator(); iter.hasNext(); ) {
         Signaldayplanperiod model = (Signaldayplanperiod)iter.next();
         ownDailyPlanEntry.ownTimeInterval e = DailyPlanEntry.NewTimeInterval();
         e.StartHour = model.getStarthour().intValue();
         e.StartMinute = model.getStartminute().intValue();
         int dbcontrolmode = model.getSignalscheme().getControlmode().intValue();
         ownDailyPlanEntry.ownDailayControlSchemeControlMode QueryMode = ownDailyPlanEntry.ownDailayControlSchemeControlMode.IndexOf(0);
         if (dbcontrolmode == 1)
           QueryMode = ownDailyPlanEntry.ownDailayControlSchemeControlMode.Timing;
         else if (dbcontrolmode == 2)
           QueryMode = ownDailyPlanEntry.ownDailayControlSchemeControlMode.Sensing;
         else if (dbcontrolmode == 3)
           QueryMode = ownDailyPlanEntry.ownDailayControlSchemeControlMode.LineCoordination;
         else if (dbcontrolmode == 4)
           QueryMode = ownDailyPlanEntry.ownDailayControlSchemeControlMode.RegionalCoordination;
         else if (dbcontrolmode == 5)
           QueryMode = ownDailyPlanEntry.ownDailayControlSchemeControlMode.AdaptiveControl;
         else if (dbcontrolmode == 6)
           QueryMode = ownDailyPlanEntry.ownDailayControlSchemeControlMode.LineCoordinationInduction;
         else if (dbcontrolmode == 8)
           QueryMode = ownDailyPlanEntry.ownDailayControlSchemeControlMode.Close;
         else if (dbcontrolmode == 9) {
           QueryMode = ownDailyPlanEntry.ownDailayControlSchemeControlMode.YellowFlash;
         }
         e.PlanNo = model.getSignalscheme().getSchemeno().intValue();
         e.ControlMode = QueryMode;
         DailyPlanEntry.TimeIntervals.add(e);
       }
 
       ownDailyPlanSetAnswer rtn = this.signal.setDailyPlan(DailyPlanEntry);
       if (rtn.getSucceed()) {
         rtnmap.put("success", "ok");
         RefreshDayPlanSchemeno(dayplanid);
         WriteCommunicationLog(this.signal.getIP() + "日计划下发设置");
       } else {
         rtnmap.put("success", "");
       }
     } else {
       rtnmap.put("success", "");
     }
 
     this.resultObj = new JSONObject(rtnmap);
     setResultObj(this.resultObj);
 
     return "connect";
   }
 
   public String NewSignalWriteDayplan(int id)
     throws Exception
   {
     List signaldayplanlist = new SignaldayplanService().FindBySingalId(Integer.valueOf(id));
     int writenum = 0;
     String ErrorMsg = "";
    
     for (int i = 0; i < signaldayplanlist.size(); i++)
     {
       Signaldayplan signaldayplan = (Signaldayplan)signaldayplanlist.get(i);
       if ((signaldayplan.getAvailable().equals("1")) && (signaldayplan.getSignaldayplanperiods().size() > 0))
       {
         ownDailyPlanEntry DailyPlanEntry = new ownDailyPlanEntry();
 
         DailyPlanEntry.PlanNo = 0;
         for (Iterator iter = signaldayplan.getSignaldayplanperiods().iterator(); iter.hasNext(); )
         {
           Signaldayplanperiod model = (Signaldayplanperiod)iter.next();
           ownDailyPlanEntry.ownTimeInterval e = DailyPlanEntry.NewTimeInterval();
           e.StartHour = model.getStarthour().intValue();
           e.StartMinute = model.getStartminute().intValue();
 
           int dbcontrolmode = model.getSignalscheme().getControlmode().intValue();
           ownControlSchemeConfigurationEntry.ownControlSchemeControlMode controlmode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.IndexOf(0);
           if (dbcontrolmode == 1)
             controlmode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.Timing;
           else if (dbcontrolmode == 2)
             controlmode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.Sensing;
           else if (dbcontrolmode == 3)
             controlmode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.AdaptiveControl;
           else if (dbcontrolmode == 4)
             controlmode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.LineCoordination;
           else if (dbcontrolmode == 5)
             controlmode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.RegionalCoordination;
           else if (dbcontrolmode == 6)
             controlmode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.LineCoordinationInduction;
           else if (dbcontrolmode == 7) {
             controlmode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.TrainPriority;
           }
 
           e.PlanNo = model.getSignalscheme().getSchemeno().intValue();
           DailyPlanEntry.TimeIntervals.add(e);
         }
 
         ownDailyPlanSetAnswer rtn = this.signal.setDailyPlan(DailyPlanEntry);
         if (rtn.getSucceed()) {
           writenum++;
           WriteCommunicationLog(this.signal.getIP() + "新建信号机日计划下发");
         } else {
           ErrorMsg = ErrorMsg + rtn.getErrorMessage();
         }
       }
 
     }
 
     if (!ErrorMsg.equals(""))
       ErrorMsg = "下发信号机日计划失败！" + ErrorMsg;
     else if (writenum == 0) {
       ErrorMsg = "没有信号机日计划下发成功！";
     }
     return ErrorMsg;
   }
 
   public String RefreshWriteDayplan(int id) throws Exception
   {
     List signaldayplanlist = new SignaldayplanService().FindBySingalId(Integer.valueOf(id));
     int writenum = 0;
     String ErrorMsg = "";
     int dayplancount = 0;
     ownSignalBaseInformationEntry prtn = this.signal.getSignalBaseInformation(new ownCmdSignalBaseInformation.ownSignalBaseInformationCommand[] { 
       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.configuredDailyPlanCount });
 
     if (prtn.getSucceed()) {
       dayplancount = prtn.configuredDailyPlanCount;
     }
 
     for (int i = 0; i < signaldayplanlist.size(); i++)
     {
       Signaldayplan signaldayplan = (Signaldayplan)signaldayplanlist.get(i);
 
       if ((signaldayplan.getAvailable().equals("1")) && (signaldayplan.getSignaldayplanperiods().size() > 0))
       {
         ownDailyPlanEntry DailyPlanEntry = new ownDailyPlanEntry();
 
         if (signaldayplan.getWritecode().intValue() > dayplancount)
           DailyPlanEntry.PlanNo = 0;
         else {
           DailyPlanEntry.PlanNo = (signaldayplan.getWritecode() == null ? 0 : signaldayplan.getWritecode().intValue());
         }
 
         for (Iterator iter = signaldayplan.getSignaldayplanperiods().iterator(); iter.hasNext(); )
         {
           Signaldayplanperiod model = (Signaldayplanperiod)iter.next();
           ownDailyPlanEntry.ownTimeInterval e = DailyPlanEntry.NewTimeInterval();
           e.StartHour = model.getStarthour().intValue();
           e.StartMinute = model.getStartminute().intValue();
           int dbcontrolmode = model.getSignalscheme().getControlmode().intValue();
           ownDailyPlanEntry.ownDailayControlSchemeControlMode QueryMode = ownDailyPlanEntry.ownDailayControlSchemeControlMode.IndexOf(0);
           if (dbcontrolmode == 1)
             QueryMode = ownDailyPlanEntry.ownDailayControlSchemeControlMode.Timing;
           else if (dbcontrolmode == 2)
             QueryMode = ownDailyPlanEntry.ownDailayControlSchemeControlMode.Sensing;
           else if (dbcontrolmode == 3)
             QueryMode = ownDailyPlanEntry.ownDailayControlSchemeControlMode.LineCoordination;
           else if (dbcontrolmode == 4)
             QueryMode = ownDailyPlanEntry.ownDailayControlSchemeControlMode.RegionalCoordination;
           else if (dbcontrolmode == 5)
             QueryMode = ownDailyPlanEntry.ownDailayControlSchemeControlMode.AdaptiveControl;
           else if (dbcontrolmode == 6)
             QueryMode = ownDailyPlanEntry.ownDailayControlSchemeControlMode.LineCoordinationInduction;
           else if (dbcontrolmode == 8)
             QueryMode = ownDailyPlanEntry.ownDailayControlSchemeControlMode.Close;
           else if (dbcontrolmode == 9) {
             QueryMode = ownDailyPlanEntry.ownDailayControlSchemeControlMode.YellowFlash;
           }
 
           e.PlanNo = model.getSignalscheme().getSchemeno().intValue();
           e.ControlMode = QueryMode;
           DailyPlanEntry.TimeIntervals.add(e);
         }
 
         ownDailyPlanSetAnswer rtn = this.signal.setDailyPlan(DailyPlanEntry);
         if (rtn.getSucceed()) {
           writenum++;
           WriteCommunicationLog(this.signal.getIP() + "干线区域协调日计划下发");
         } else {
           ErrorMsg = ErrorMsg + rtn.getErrorMessage();
         }
       }
 
     }
 
     if (!ErrorMsg.equals(""))
       ErrorMsg = "下发信号机日计划失败！" + ErrorMsg;
     else {
       clearsignaldayplanflagbysig(id);
     }
 
     return ErrorMsg;
   }
 
   public String ReadSignalReadDayplan(int id)
     throws Exception
   {
     String ErrorMsg = "";
     try {
       List signaldayplanlist = new SignaldayplanService().FindBySingalId(Integer.valueOf(id));
       Set signaldayplanperiods = new HashSet(0);
       List arrlist = new SignalschemeService().FindBySingalId(Integer.valueOf(id));
       for (int d = 0; d < signaldayplanlist.size(); d++) {
         Signaldayplan signaldayplan = (Signaldayplan)signaldayplanlist.get(d);
         ownDailyPlanEntry rtn = this.signal.getDailyPlan(signaldayplan.getWritecode().intValue());
         if (rtn.getSucceed())
         {
           for (int i = 0; i < rtn.TimeIntervalCount(); i++) {
             ownDailyPlanEntry.ownTimeInterval model = (ownDailyPlanEntry.ownTimeInterval)rtn.TimeIntervals.get(i);
             Signaldayplanperiod planperiod = new Signaldayplanperiod();
 
             planperiod.setStarthour(Integer.valueOf(model.StartHour));
             planperiod.setStartminute(Integer.valueOf(model.StartMinute));
             planperiod.setStartsecond(Integer.valueOf(0));
             if (i < rtn.TimeIntervalCount() - 1) {
               ownDailyPlanEntry.ownTimeInterval modelnext = (ownDailyPlanEntry.ownTimeInterval)rtn.TimeIntervals.get(i + 1);
               planperiod.setEndhour(Integer.valueOf(modelnext.StartHour));
               planperiod.setEndminute(Integer.valueOf(modelnext.StartMinute));
               planperiod.setEndsecond(Integer.valueOf(0));
             } else {
               planperiod.setEndhour(Integer.valueOf(23));
               planperiod.setEndminute(Integer.valueOf(59));
               planperiod.setEndsecond(Integer.valueOf(0));
             }
 
             planperiod.setSignaldayplan(signaldayplan);
 
             int mode = model.ControlMode.getIndex();
             int schememode = 1;
 
             if (model.ControlMode == ownDailyPlanEntry.ownDailayControlSchemeControlMode.Timing)
               schememode = 1;
             else if (model.ControlMode == ownDailyPlanEntry.ownDailayControlSchemeControlMode.Sensing)
               schememode = 2;
             else if (model.ControlMode == ownDailyPlanEntry.ownDailayControlSchemeControlMode.AdaptiveControl)
               schememode = 3;
             else if (model.ControlMode == ownDailyPlanEntry.ownDailayControlSchemeControlMode.LineCoordination)
               schememode = 4;
             else if (model.ControlMode == ownDailyPlanEntry.ownDailayControlSchemeControlMode.RegionalCoordination)
               schememode = 5;
             else if (model.ControlMode == ownDailyPlanEntry.ownDailayControlSchemeControlMode.LineCoordinationInduction)
               schememode = 6;
             else if (model.ControlMode == ownDailyPlanEntry.ownDailayControlSchemeControlMode.Close) {
               schememode = 6;
             }
             else if (model.ControlMode == ownDailyPlanEntry.ownDailayControlSchemeControlMode.YellowFlash) {
               schememode = 7;
             }
             planperiod.setControlmode(Integer.valueOf(schememode));
             Signalscheme signalscheme = null;
             for (int j = 0; j < arrlist.size(); j++) {
               int useschemeno = ((Signalscheme)arrlist.get(j)).getSchemeno() == null ? 0 : ((Signalscheme)arrlist.get(j)).getSchemeno().intValue();
               if ((model.PlanNo == useschemeno) && (schememode == ((Signalscheme)arrlist.get(j)).getControlmode().intValue())) {
                 signalscheme = (Signalscheme)arrlist.get(j);
                 break;
               }
             }
             if (signalscheme != null) {
               planperiod.setSignalscheme(signalscheme);
               signaldayplanperiods.add(planperiod);
             }
 
           }
 
           signaldayplan.setHaswrite("0");
           signaldayplan.setAvailable("1");
           signaldayplan.setSchemeno(Integer.valueOf(d + 1));
           signaldayplan.setSignaldayplanperiods(signaldayplanperiods);
           new SignaldayplanService().Update(signaldayplan);
         }
         else
         {
           signaldayplan.setHaswrite("0");
           signaldayplan.setAvailable("0");
           RefreshDayPlanNotInSignal(signaldayplan.getDayplanid().intValue(), signaldayplan.getSignal().getSigid().intValue());
           break;
         }
       }
 
     }
     catch (Exception e)
     {
       ErrorMsg = "读取信号机日计划失败！" + e.getMessage();
     }
 
     return ErrorMsg;
   }
 
   public String ReadWeekSchdule() throws Exception
   {
     int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
     Connect(Integer.valueOf(id));
     List signaldayschedules;
     try
     {
    	 signaldayschedules = new SignalWeekscheduleService().FindBySingalId(Integer.valueOf(id));
         Map rtnmap = new HashMap();
         ownDailyScheduleForWeeklyEntry rtn = this.signal.getDailyScheduleForWeekly(0);
         ArrayList<Object> al = new ArrayList<Object>();
         int found=1, MonOk=0, TueOk=0, WedOk=0, ThuOk=0, FriOk=0, SatOk=0, SunOk=0;
         if (rtn.getSucceed()) {
           List signaldayplans = new SignaldayplanService().FindBySingalId(Integer.valueOf(id));
           for (int i = 0; i < rtn.ScheduleCount; i++) 
           {
             ownDailySchedule model = (ownDailySchedule)rtn.Schedules.get(i);
             int i2=0;
             if(model.WeekdayOk())
             {    	 
            	 System.out.println("found Monday");
    	         if(model.MondayOk())
    	         {
    	        	 ((Signaldayschedule)signaldayschedules.get(i2)).setAvailable("1");
    	        	 ((Signaldayschedule)signaldayschedules.get(i2)).setSchemeno(Integer.valueOf(i+1));
    	        	 ((Signaldayschedule)signaldayschedules.get(i2)).setSourcetype(String.valueOf(model.DailyPlanNo));
    	             Signaldayplan signaldayplan = new Signaldayplan();
    	             found=0;
    	             for (int j = 0; j < signaldayplans.size(); j++)
    	             {              
    	            	 if (1 == ((Signaldayplan)signaldayplans.get(j)).getWritecode().intValue()) 
    	            	 //if (1 == ((Signaldayplan)signaldayplans.get(j)).getSchemeno().intValue()) 	 
    	            	 {
    	            		 signaldayplan = (Signaldayplan)signaldayplans.get(j);
    	            		 found=1;
    	            		 break;
    	            	 }
    	             }
    	             //if(found==0)signaldayplan.setDayplanid(null);
    	             signaldayplan.setSchemeno(model.DailyPlanNo);//signaldayplan.setSchemeno(model.ScheduleNo);
    	             signaldayplan.setWritecode(1);
		             if(found==0 && MonOk==0)
		             {
		            	 System.out.println("found Monday Invalid");
		            	 ((Signaldayschedule)signaldayschedules.get(i2)).setAvailable("0");
		            	 ((Signaldayschedule)signaldayschedules.get(i2)).setSignaldayplan(null);
		             }
		             else {
		            	 ((Signaldayschedule)signaldayschedules.get(i2)).setSignaldayplan(signaldayplan);
		            	 ((Signaldayschedule)signaldayschedules.get(i2)).setAvailable("1");
		            	 MonOk=1;
		             }
    	        	 Map<String, Object> m = new HashMap<String, Object>();m.put("scheduleid", model.ScheduleNo);m.put("dayplan", model.DailyPlanNo);m.put("dayweek", 1);al.add(m);	        	 
    	         }
    	         else
    	         {
    	        	 if(MonOk==0)
    	        	 {
		            	 ((Signaldayschedule)signaldayschedules.get(i2)).setAvailable("0");
		            	 ((Signaldayschedule)signaldayschedules.get(i2)).setSignaldayplan(null);
    	        	 }
    	         }
    	         i2++;
    	         if(model.TuesdayOk())
    	         {
    	             ((Signaldayschedule)signaldayschedules.get(i2)).setAvailable("1");
    	             ((Signaldayschedule)signaldayschedules.get(i2)).setSchemeno(Integer.valueOf(i+1));
    	             ((Signaldayschedule)signaldayschedules.get(i2)).setSourcetype(String.valueOf(model.DailyPlanNo));
    	             Signaldayplan signaldayplan = new Signaldayplan();
    	             //if(found==0)((Signaldayschedule)signaldayschedules.get(i2)).setSignaldayplan(null);
    	             //else
    	             {
    		             found=0;
    		             for (int j = 0; j < signaldayplans.size(); j++)
    		             {              
    		            	 if (2 == ((Signaldayplan)signaldayplans.get(j)).getWritecode().intValue()) 
    		            	 //if (2 == ((Signaldayplan)signaldayplans.get(j)).getSchemeno().intValue()) 	 
    		            	 {
    		            		 signaldayplan = (Signaldayplan)signaldayplans.get(j);
    		            		 found=1;
    		            		 break;
    		            	 }
    		             }
    		             //if(found==0)signaldayplan.setDayplanid(null);
    		             signaldayplan.setSchemeno(model.DailyPlanNo);//signaldayplan.setSchemeno(model.ScheduleNo);
    		             signaldayplan.setWritecode(2);
    		             if(found==0 && TueOk==0)
    		             {
    		            	 ((Signaldayschedule)signaldayschedules.get(i2)).setAvailable("0");
    		            	 ((Signaldayschedule)signaldayschedules.get(i2)).setSignaldayplan(null);
    		             }
    		             else 
    		            {
    		            	 ((Signaldayschedule)signaldayschedules.get(i2)).setSignaldayplan(signaldayplan);
    		            	 TueOk=1;
    		            }
    	             }
    	        	 Map<String, Object> m = new HashMap<String, Object>();m.put("scheduleid", model.ScheduleNo);m.put("dayplan", model.DailyPlanNo);m.put("dayweek", 2);al.add(m);
    	        }
       	         else
    	         {
       	        	 if(TueOk==0)
       	        	 {
		            	 ((Signaldayschedule)signaldayschedules.get(i2)).setAvailable("0");
		            	 ((Signaldayschedule)signaldayschedules.get(i2)).setSignaldayplan(null);
       	        	 }
    	         }
    	         i2++;
    	         if(model.WednesdayOk())
    	         {
    	             ((Signaldayschedule)signaldayschedules.get(i2)).setAvailable("1");
    	             ((Signaldayschedule)signaldayschedules.get(i2)).setSchemeno(Integer.valueOf(i+1));
    	             ((Signaldayschedule)signaldayschedules.get(i2)).setSourcetype(String.valueOf(model.DailyPlanNo));
    	             Signaldayplan signaldayplan = new Signaldayplan();
    	             //if(found==0)((Signaldayschedule)signaldayschedules.get(i2)).setSignaldayplan(null);
    	             //else
    	             {
    		             found=0;
    		             for (int j = 0; j < signaldayplans.size(); j++)
    		             {              
    		            	 if (3 == ((Signaldayplan)signaldayplans.get(j)).getWritecode().intValue()) 
    		            	 //if (model.DailyPlanNo == ((Signaldayplan)signaldayplans.get(j)).getSchemeno().intValue()) 	 
    		            	 {
    		            		 signaldayplan = (Signaldayplan)signaldayplans.get(j);
    		            		 found=1;
    		            		 break;
    		            	 }
    		             }
    		             //if(found==0)signaldayplan.setDayplanid(null);
    		             signaldayplan.setSchemeno(model.DailyPlanNo);//signaldayplan.setSchemeno(model.ScheduleNo);
    		             signaldayplan.setWritecode(3);
    		             if(found==0 && WedOk==0)
    		             {
    		            	 ((Signaldayschedule)signaldayschedules.get(i2)).setAvailable("0");
    		            	 ((Signaldayschedule)signaldayschedules.get(i2)).setSignaldayplan(null);
    		             }
    		             else {
    		            	 ((Signaldayschedule)signaldayschedules.get(i2)).setSignaldayplan(signaldayplan);
    		            	 WedOk=1;
    		             }
    	             }
    	        	 Map<String, Object> m = new HashMap<String, Object>();m.put("scheduleid", model.ScheduleNo);m.put("dayplan", model.DailyPlanNo);m.put("dayweek", 3);al.add(m);
    	        	 
    	         }
       	         else
    	         {
       	        	 if(WedOk==0)
       	        	 {
		            	 ((Signaldayschedule)signaldayschedules.get(i2)).setAvailable("0");
		            	 ((Signaldayschedule)signaldayschedules.get(i2)).setSignaldayplan(null);
       	        	 }
    	         }
    	         i2++;
    	         if(model.ThursdayOk())
    	         {
    	             ((Signaldayschedule)signaldayschedules.get(i2)).setAvailable("1");
    	             ((Signaldayschedule)signaldayschedules.get(i2)).setSchemeno(Integer.valueOf(i+1));
    	             ((Signaldayschedule)signaldayschedules.get(i2)).setSourcetype(String.valueOf(model.DailyPlanNo));
    	             Signaldayplan signaldayplan = new Signaldayplan();
    	             //if(found==0)((Signaldayschedule)signaldayschedules.get(i2)).setSignaldayplan(null);
    	             //else
    	             {
    		             found=0;
    		             for (int j = 0; j < signaldayplans.size(); j++)
    		             {              
    		            	 if (4 == ((Signaldayplan)signaldayplans.get(j)).getWritecode().intValue()) 
    		            	 //if (model.DailyPlanNo == ((Signaldayplan)signaldayplans.get(j)).getSchemeno().intValue()) 	 
    		            	 {
    		            		 signaldayplan = (Signaldayplan)signaldayplans.get(j);
    		            		 found=1;
    		            		 break;
    		            	 }
    		             }
    		             //if(found==0)signaldayplan.setDayplanid(null);
    		             signaldayplan.setSchemeno(model.DailyPlanNo);//signaldayplan.setSchemeno(model.ScheduleNo);
    		             signaldayplan.setWritecode(4);
    		             if(found==0 && ThuOk==0)
    		             {
    		            	 ((Signaldayschedule)signaldayschedules.get(i2)).setAvailable("0");
    		            	 ((Signaldayschedule)signaldayschedules.get(i2)).setSignaldayplan(null);
    		             }
    		             else {
    		            	 ((Signaldayschedule)signaldayschedules.get(i2)).setSignaldayplan(signaldayplan);
    		            	 ThuOk=1;
    		             }
    	             }
    	        	 Map<String, Object> m = new HashMap<String, Object>();m.put("scheduleid", model.ScheduleNo);m.put("dayplan", model.DailyPlanNo);m.put("dayweek", 4);al.add(m);	        	 
    	         }
       	         else
    	         {
       	        	 if(ThuOk==0)
       	        	 {
		            	 ((Signaldayschedule)signaldayschedules.get(i2)).setAvailable("0");
		            	 ((Signaldayschedule)signaldayschedules.get(i2)).setSignaldayplan(null);
       	        	 }
    	         }
    	         i2++;
    	         if(model.FridayOk())
    	         {
    	             ((Signaldayschedule)signaldayschedules.get(i2)).setAvailable("1");
    	             ((Signaldayschedule)signaldayschedules.get(i2)).setSchemeno(Integer.valueOf(i+1));
    	             ((Signaldayschedule)signaldayschedules.get(i2)).setSourcetype(String.valueOf(model.DailyPlanNo));
    	             Signaldayplan signaldayplan = new Signaldayplan();
    	             {
    		             found=0;
    		             for (int j = 0; j < signaldayplans.size(); j++)
    		             {              
    		            	 if (5 == ((Signaldayplan)signaldayplans.get(j)).getWritecode().intValue()) 
    		            	 //if (model.DailyPlanNo == ((Signaldayplan)signaldayplans.get(j)).getSchemeno().intValue()) 	 
    		            	 {
    		            		 signaldayplan = (Signaldayplan)signaldayplans.get(j);
    		            		 found=1;
    		            		 break;
    		            	 }
    		             }
    		             //if(found==0)signaldayplan.setDayplanid(null);
    		             signaldayplan.setSchemeno(model.DailyPlanNo);//signaldayplan.setSchemeno(model.ScheduleNo);
    		             signaldayplan.setWritecode(5);
    		             if(found==0 && FriOk==0)
    		             {
    		            	 ((Signaldayschedule)signaldayschedules.get(i2)).setAvailable("0");
    		            	 ((Signaldayschedule)signaldayschedules.get(i2)).setSignaldayplan(null);
    		             }
    		             else {
    		            	 ((Signaldayschedule)signaldayschedules.get(i2)).setSignaldayplan(signaldayplan);
    		            	 FriOk=1;
    		             }
    	             }
    	        	 Map<String, Object> m = new HashMap<String, Object>();m.put("scheduleid", model.ScheduleNo);m.put("dayplan", model.DailyPlanNo);m.put("dayweek", 5);al.add(m);
    	        }
       	         else
    	         {
       	        	 if(FriOk==0)
       	        	 {
		            	 ((Signaldayschedule)signaldayschedules.get(i2)).setAvailable("0");
		            	 ((Signaldayschedule)signaldayschedules.get(i2)).setSignaldayplan(null);
       	        	 }
    	         }
    	         i2++;
    	         if(model.SaturdayOk())
    	         {
    	             ((Signaldayschedule)signaldayschedules.get(i2)).setAvailable("1");
    	             ((Signaldayschedule)signaldayschedules.get(i2)).setSchemeno(Integer.valueOf(i+1));
    	             ((Signaldayschedule)signaldayschedules.get(i2)).setSourcetype(String.valueOf(model.DailyPlanNo));
    	             Signaldayplan signaldayplan = new Signaldayplan();
    	             //if(found==0)((Signaldayschedule)signaldayschedules.get(i2)).setSignaldayplan(null);
    	             //else
    	             {
    		             found=0;
    		             for (int j = 0; j < signaldayplans.size(); j++)
    		             {              
    		            	 if (6 == ((Signaldayplan)signaldayplans.get(j)).getWritecode().intValue()) 
    		            	 //if (model.DailyPlanNo == ((Signaldayplan)signaldayplans.get(j)).getSchemeno().intValue()) 	 
    		            	 {
    		            		 signaldayplan = (Signaldayplan)signaldayplans.get(j);
    		            		 found=1;
    		            		 break;
    		            	 }
    		             }
    		             //if(found==0)signaldayplan.setDayplanid(null);
    		             signaldayplan.setSchemeno(model.DailyPlanNo);//signaldayplan.setSchemeno(model.ScheduleNo);
    		             signaldayplan.setWritecode(6);
    		             if(found==0 && SatOk==0)
    		             {
    		            	 ((Signaldayschedule)signaldayschedules.get(i2)).setAvailable("0");
    		            	 ((Signaldayschedule)signaldayschedules.get(i2)).setSignaldayplan(null);
    		             }
    		             else {
    		            	 ((Signaldayschedule)signaldayschedules.get(i2)).setSignaldayplan(signaldayplan);
    		            	 SatOk=1;
    		             }
    	             }
    	        	 Map<String, Object> m = new HashMap<String, Object>();m.put("scheduleid", model.ScheduleNo);m.put("dayplan", model.DailyPlanNo);m.put("dayweek", 6);al.add(m);
    	        }
       	         else
    	         {
       	        	 if(SatOk==0)
       	        	 {
		            	 ((Signaldayschedule)signaldayschedules.get(i2)).setAvailable("0");
		            	 ((Signaldayschedule)signaldayschedules.get(i2)).setSignaldayplan(null);
       	        	 }
    	         }
    	         i2++;
    	         if(model.SundayOk())
    	         {
    	             ((Signaldayschedule)signaldayschedules.get(i2)).setAvailable("1");
    	             ((Signaldayschedule)signaldayschedules.get(i2)).setSchemeno(Integer.valueOf(i+1));
    	             ((Signaldayschedule)signaldayschedules.get(i2)).setSourcetype(String.valueOf(model.DailyPlanNo));
    	             Signaldayplan signaldayplan = new Signaldayplan();
    	             //if(found==0)((Signaldayschedule)signaldayschedules.get(i2)).setSignaldayplan(null);
    	             //else
    	             {
    		             found=0;
    		             for (int j = 0; j < signaldayplans.size(); j++)
    		             {              
    		            	 if (7 == ((Signaldayplan)signaldayplans.get(j)).getWritecode().intValue()) 
    		            	 //if (model.DailyPlanNo == ((Signaldayplan)signaldayplans.get(j)).getSchemeno().intValue()) 	 
    		            	 {
    		            		 signaldayplan = (Signaldayplan)signaldayplans.get(j);
    		            		 found=1;
    		            		 break;
    		            	 }
    		             }
    		            // if(found==0)signaldayplan.setDayplanid(null);
    		             signaldayplan.setSchemeno(model.DailyPlanNo);//signaldayplan.setSchemeno(model.ScheduleNo);
    		             signaldayplan.setWritecode(7);
    		             if(found==0 && SunOk==0)
    		             {
    		            	 ((Signaldayschedule)signaldayschedules.get(i2)).setAvailable("0");
    		            	 ((Signaldayschedule)signaldayschedules.get(i2)).setSignaldayplan(null);
    		             }
    		             else {
    		            	 ((Signaldayschedule)signaldayschedules.get(i2)).setSignaldayplan(signaldayplan);
    		            	 SunOk=1;
    		             }
    	             }
    	        	 Map<String, Object> m = new HashMap<String, Object>();m.put("scheduleid", model.ScheduleNo);m.put("dayplan", model.DailyPlanNo);m.put("dayweek", 7);al.add(m);
    	         }
       	         else
    	         {
       	        	 if(SunOk==0)
       	        	 {
		            	 ((Signaldayschedule)signaldayschedules.get(i2)).setAvailable("0");
		            	 ((Signaldayschedule)signaldayschedules.get(i2)).setSignaldayplan(null);
       	        	 }
    	         }
             }
           }
           new SignalWeekscheduleService().Update(signaldayschedules);
           rtnmap.put("success", "ok");
           rtnmap.put("total", Integer.valueOf(al.size()));
           rtnmap.put("rows", al);
         }
         else {
           rtnmap.put("success", "");
         }
         this.resultObj = new JSONObject(rtnmap);
         setResultObj(this.resultObj);
     }
     catch(Exception e)
     {
    	 System.out.println(e.toString());
     }

 
     return "connect";
   }
 
   public String WriteWeekSchdule() throws Exception
   {
           try{
                int id = Integer.parseInt(ServletActionContext.getRequest().getParameter("SIGID"));
                Connect(id);
                boolean hasfail = false;
                Map rtnmap = new HashMap();
                List signaldayschedules = new SignalWeekscheduleService().FindBySingalId(id);
                if (signaldayschedules.size() > 0) {
                        ownDailySchedule DailySchedule = new ownDailySchedule();
                        for (int i = 0; i < signaldayschedules.size(); i++) {
                                hasfail = false;
                                int retry=3;
                                int benewinfo=0;
                                do
                                {
                                        if (!hasfail) {
                                                Integer week = ((Signaldayschedule)signaldayschedules.get(i)).getDayweek();
                                                ownDailySchedule.WeekDay weekday = ownDailySchedule.WeekDay.IndexOf(1);
                                                weekday = week == 1 ? ownDailySchedule.WeekDay.IndexOf(1) : weekday;
                                                weekday = week == 2 ? ownDailySchedule.WeekDay.IndexOf(2) : weekday;
                                                weekday = week == 3 ? ownDailySchedule.WeekDay.IndexOf(3) : weekday;
                                                weekday = week == 4 ? ownDailySchedule.WeekDay.IndexOf(4) : weekday;
                                                weekday = week == 5 ? ownDailySchedule.WeekDay.IndexOf(5) : weekday;
                                                weekday = week == 6 ? ownDailySchedule.WeekDay.IndexOf(6) : weekday;
                                                weekday = week == 7 ? ownDailySchedule.WeekDay.IndexOf(7) : weekday;
	 
                                                if(benewinfo==0)DailySchedule.ScheduleNo = week;//(((Signaldayschedule)signaldayschedules.get(i)).getSchemeno() == null ? 0 : ((Signaldayschedule)signaldayschedules.get(i)).getSchemeno().intValue());
                                                else DailySchedule.ScheduleNo = 0;
                                                DailySchedule.ScheduleWeekDay = weekday;
                                                if(((Signaldayschedule)signaldayschedules.get(i)).getAvailable().equals("0"))DailySchedule.DailyPlanNo =0;
                                                else DailySchedule.DailyPlanNo = Integer.valueOf(((Signaldayschedule)signaldayschedules.get(i)).getSourcetype().trim());
	 
                                                ownDailyScheduleForWeeklySetAnswer rtn = this.signal.setDailyScheduleForWeekly(DailySchedule);
                                                hasfail = rtn.getSucceed();
                                                if(!hasfail){
                                                        if(rtn.getSucceedResult()==2) benewinfo=1;
                                                }
                                        }
                                        if(!hasfail){
                                                retry--;
                                        }
                                        else break;
                                }while(retry>0);
                        }
                        if (hasfail) {
                                RefreshDayScheduleSchemeno(id);
                                rtnmap.put("success", "ok");
                                WriteCommunicationLog(this.signal.getIP() + "周日调度下发设置");
                        } else {
                                rtnmap.put("success", "");
                        }
                } else { rtnmap.put("success", ""); }
 
                this.resultObj = new JSONObject(rtnmap);
           } catch (Exception e) {
                   System.out.println(e.toString());
           }
           setResultObj(this.resultObj);
 
           return "connect";
   }
 
   public String NewSignalWriteWeekSchdule(int id)
     throws Exception
   {
     String ErrorMsg = "";
     int writenum = 0;
     List signaldayschedules = new SignalWeekscheduleService().FindBySingalId(Integer.valueOf(id));
     if (signaldayschedules.size() > 0) {
       ownDailySchedule DailySchedule = new ownDailySchedule();
 
       for (int i = 0; i < signaldayschedules.size(); i++) {
         Integer week = ((Signaldayschedule)signaldayschedules.get(i)).getDayweek();
         ownDailySchedule.WeekDay weekday = ownDailySchedule.WeekDay.IndexOf(1);
         weekday = week.intValue() == 1 ? ownDailySchedule.WeekDay.IndexOf(1) : weekday;
         weekday = week.intValue() == 2 ? ownDailySchedule.WeekDay.IndexOf(2) : weekday;
         weekday = week.intValue() == 3 ? ownDailySchedule.WeekDay.IndexOf(3) : weekday;
         weekday = week.intValue() == 4 ? ownDailySchedule.WeekDay.IndexOf(4) : weekday;
         weekday = week.intValue() == 5 ? ownDailySchedule.WeekDay.IndexOf(5) : weekday;
         weekday = week.intValue() == 6 ? ownDailySchedule.WeekDay.IndexOf(6) : weekday;
         weekday = week.intValue() == 7 ? ownDailySchedule.WeekDay.IndexOf(7) : weekday;
 
         DailySchedule.ScheduleNo = 0;
         DailySchedule.ScheduleWeekDay = weekday;
         DailySchedule.DailyPlanNo = ((Signaldayschedule)signaldayschedules.get(i)).getSignaldayplan().getSchemeno().intValue();
 
         ownDailyScheduleForWeeklySetAnswer rtn = this.signal.setDailyScheduleForWeekly(DailySchedule);
         if (rtn.getSucceed()) {
           writenum++;
           WriteCommunicationLog(this.signal.getIP() + "新建信号机周日调度下发");
         } else {
           ErrorMsg = ErrorMsg + rtn.getErrorMessage();
         }
       }
     }
 
     if (!ErrorMsg.equals(""))
       ErrorMsg = "下发信号机周日调度失败！" + ErrorMsg;
     else if (writenum == 0) {
       ErrorMsg = "没有信号机周日调度下发成功！";
     }
     return ErrorMsg;
   }
 
   public String ReadSignalReadWeekSchdule(int id)
     throws Exception
   {
     String Errormsg = "";
     try {
       List signaldayschedules = new SignalWeekscheduleService().FindBySingalId(Integer.valueOf(id));
       System.out.println("****SignalWeekscheduleService*** find signaldayschedules size = " + signaldayschedules.size());
       ownDailyScheduleForWeeklyEntry rtn = this.signal.getDailyScheduleForWeekly(0);
       if (rtn.getSucceed()) {
         List signaldayplans = new SignaldayplanService().FindBySingalId(Integer.valueOf(id));
         System.out.println("****SignaldayplanService*** find signaldayplans size = " + signaldayplans.size());
         for (int i = 0; i < rtn.ScheduleCount; i++) {
           ownDailySchedule model = (ownDailySchedule)rtn.Schedules.get(i);
 
           ((Signaldayschedule)signaldayschedules.get(i)).setAvailable("1");
           ((Signaldayschedule)signaldayschedules.get(i)).setSchemeno(Integer.valueOf(i + 1));
           Signaldayplan signaldayplan = new Signaldayplan();
           for (int j = 0; j < signaldayplans.size(); j++)
           {
             if (model.DailyPlanNo == ((Signaldayplan)signaldayplans.get(j)).getSchemeno().intValue()) {
               signaldayplan = (Signaldayplan)signaldayplans.get(j);
               break;
             }
           }
           ((Signaldayschedule)signaldayschedules.get(i)).setSignaldayplan(signaldayplan);
         }
         System.out.println("****SignalWeekscheduleService*** Update ");
         new SignalWeekscheduleService().Update(signaldayschedules);
       }
       else {
         Errormsg = "读取信号机周日调度失败！";
       }
     }
     catch (Exception e)
     {
       Errormsg = "读取信号机周日调度失败！" + e.getMessage();
     }
 
     return Errormsg;
   }
 
   public String ReadHolidaySchdule() throws Exception
   {
	   try
	   {
		   int existed=0;
		   int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
		   Connect(Integer.valueOf(id));
		   List signaldayschedules = new SignalHolidayscheduleService().FindBySingalId(Integer.valueOf(id), true);
		   Map rtnmap = new HashMap();
		   ArrayList<Object> al = new ArrayList<Object>();
		   List signaldayplans = new SignaldayplanService().FindBySingalId(Integer.valueOf(id));
		   int scheduleType = Integer.valueOf(ServletActionContext.getRequest().getParameter("ScheduleType")).intValue();
		   ownTimeIntervalScheduleEntry rtn = this.signal.getTimeIntervalSchedule(0, ownTimeIntervalScheduleEntry.ownScheduleType.IndexOf(scheduleType));//1=holiday, else temp
		   if (rtn.getSucceed()) {
			   for (int i = 0; i < rtn.ScheduleCount(); i++) {
				   ownTimeIntervalScheduleEntry.ownTimeIntervalSchedule model = (ownTimeIntervalScheduleEntry.ownTimeIntervalSchedule)rtn.Schedules.get(i);
				  // if (1 == ((Signaldayplan)signaldayplans.get(j)).getWritecode().intValue()) 
				   Signaldayplan signaldayplan = new Signaldayplan();
				   existed=0;
				   for (int j = 0; j < signaldayplans.size(); j++)
				   {
					   if (model.DailyPlanNo == ((Signaldayplan)signaldayplans.get(j)).getSchemeno().intValue()) {
					   //if ((i+8) == ((Signaldayplan)signaldayplans.get(j)).getWritecode().intValue()) {
						   //System.out.println("model.DailyPlanNo:"+model.DailyPlanNo);
						   existed=1;
						   signaldayplan = (Signaldayplan)signaldayplans.get(j);
						   break;
					   }
				   }
	
		           ((Signaldayschedule)signaldayschedules.get(i)).setAvailable("1");
		           ((Signaldayschedule)signaldayschedules.get(i)).setSchemeno(Integer.valueOf(model.ScheduleNo));
		           ((Signaldayschedule)signaldayschedules.get(i)).setDay(Integer.valueOf(model.StartDay));
		           ((Signaldayschedule)signaldayschedules.get(i)).setMonth(Integer.valueOf(model.StartMonth));
		           ((Signaldayschedule)signaldayschedules.get(i)).setYear(Integer.valueOf(model.StartYear));
		           ((Signaldayschedule)signaldayschedules.get(i)).setTomonth(Integer.valueOf(model.EndMonth));
		           ((Signaldayschedule)signaldayschedules.get(i)).setToday(Integer.valueOf(model.EndDay));
		           ((Signaldayschedule)signaldayschedules.get(i)).setToyear(Integer.valueOf(model.EndYear));
		           ((Signaldayschedule)signaldayschedules.get(i)).setSourcetype(String.valueOf(model.DailyPlanNo));

		           if(existed==0)
		           {
		        	   ((Signaldayschedule)signaldayschedules.get(i)).setAvailable("0");
		        	   ((Signaldayschedule)signaldayschedules.get(i)).setSignaldayplan(null);
		           }
		           else 
		           {
			           signaldayplan.setSchemeno(Integer.valueOf(model.ScheduleNo));
			           signaldayplan.setWritecode(Integer.valueOf(i + 8));
		        	   ((Signaldayschedule)signaldayschedules.get(i)).setSignaldayplan(signaldayplan);
		           }
				   Map<String, Object> m = new HashMap<String, Object>();
				   m.put("scheduleid", model.ScheduleNo);
				   m.put("dayplan", model.DailyPlanNo);
				   m.put("Syear", model.StartYear);m.put("Smonth", model.StartMonth);m.put("SDay", model.StartDay);
				   m.put("Eyear", model.EndYear);m.put("Emonth", model.EndMonth);m.put("EDay", model.EndDay);
				   al.add(m);
			   }
	 
			   for (int i = rtn.ScheduleCount(); i < signaldayschedules.size(); i++) {
				   ((Signaldayschedule)signaldayschedules.get(i)).setSignaldayplan(null);
				   ((Signaldayschedule)signaldayschedules.get(i)).setAvailable("0");
				   ((Signaldayschedule)signaldayschedules.get(i)).setDay(null);
				   ((Signaldayschedule)signaldayschedules.get(i)).setMonth(null);
				   ((Signaldayschedule)signaldayschedules.get(i)).setTomonth(null);
				   ((Signaldayschedule)signaldayschedules.get(i)).setToday(null);
				   ((Signaldayschedule)signaldayschedules.get(i)).setSchemeno(Integer.valueOf(0));
			   }
			   new SignalHolidayscheduleService().Update(signaldayschedules);
			   rtnmap.put("success", "ok");
		       rtnmap.put("total", Integer.valueOf(al.size()));
		       rtnmap.put("rows", al);
	     }
	     else {
	       rtnmap.put("success", "");
	     }
	 
	     this.resultObj = new JSONObject(rtnmap);
	     setResultObj(this.resultObj);
	   }
	   catch (Exception e)
	   {
	      System.out.println(e.toString());
	   }
     return "connect";
   }
 
   public String WriteHolidaySchdule() throws Exception
   {
	   try
	   {
	     int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
	     int scheduleType = Integer.valueOf(ServletActionContext.getRequest().getParameter("ScheduleType")).intValue();
	     int retry=3;
	     Connect(Integer.valueOf(id));
	     boolean hasfail = false;
	     Map rtnmap = new HashMap();
	     List signaldayschedules = new SignalHolidayscheduleService().FindBySingalId(Integer.valueOf(id), true);
	     String ErrorMsg = "";
	     //System.out.println("========signaldayschedules OK");
	     ownSignalBaseInformationEntry rtnConfig = this.signal.getSignalBaseInformation(new ownCmdSignalBaseInformation.ownSignalBaseInformationCommand[] { ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.configuredNumberOfHolidaySchedule });
	     //System.out.println("========rtnConfig OK");
	     if (rtnConfig.getSucceed()) {
	       if (signaldayschedules.size() > 0) {
	         for (int i = 0; i < signaldayschedules.size(); i++) {
	           if ((((Signaldayschedule)signaldayschedules.get(i)).getAvailable().equals("1")) && (!hasfail)) {//&& (HolidaySchdule_isNull((Signaldayschedule)signaldayschedules.get(i)))
	             ownTimeIntervalScheduleEntry TimeIntervalScheduleEntry = new ownTimeIntervalScheduleEntry();
	 
	             ownTimeIntervalScheduleEntry.ownTimeIntervalSchedule e = TimeIntervalScheduleEntry.NewTimeIntervalSchedule();
	 
	             TimeIntervalScheduleEntry.ScheduleType = ownTimeIntervalScheduleEntry.ownScheduleType.IndexOf(scheduleType);
	             int scheduleNo = ((Signaldayschedule)signaldayschedules.get(i)).getSchemeno() == null ? 0 : ((Signaldayschedule)signaldayschedules.get(i)).getSchemeno().intValue();
	             if(scheduleNo>7)scheduleNo=scheduleNo-7;
	             if (scheduleNo > rtnConfig.configuredNumberOfHolidaySchedule) {
	               scheduleNo = 0;
	             }
	             //System.out.println("========scheduleNo OK");
	             e.ScheduleNo = scheduleNo;
	 
	             e.StartYear = ((Signaldayschedule)signaldayschedules.get(i)).getYear().intValue();
	             e.StartMonth = ((Signaldayschedule)signaldayschedules.get(i)).getMonth().intValue();
	             e.StartDay = ((Signaldayschedule)signaldayschedules.get(i)).getDay().intValue();
	             e.EndYear = ((Signaldayschedule)signaldayschedules.get(i)).getToyear().intValue();
	             e.EndMonth = ((Signaldayschedule)signaldayschedules.get(i)).getTomonth().intValue();
	             e.EndDay = ((Signaldayschedule)signaldayschedules.get(i)).getToday().intValue();
	             //e.DailyPlanNo = ((Signaldayschedule)signaldayschedules.get(i)).getSignaldayplan().getSchemeno().intValue();
	             //e.DailyPlanNo = ((Signaldayschedule)signaldayschedules.get(i)).getSignaldayplan().getDayplanid().intValue();
	             //e.DailyPlanNo = Integer.valueOf(((Signaldayschedule)signaldayschedules.get(i)).getSourcetype());
	             e.DailyPlanNo = Integer.valueOf(((Signaldayschedule)signaldayschedules.get(i)).getSourcetype().trim());
	             TimeIntervalScheduleEntry.Schedules.add(e);
	             //System.out.println("========ready to write OK");
	             retry=3;
	             do
	             {
		             ownTimeIntervalScheduleSetAnswer rtn = this.signal.setTimeIntervalSchedule(TimeIntervalScheduleEntry);
		             //System.out.println("========writed");
		             hasfail = !rtn.getSucceed();
		             if(hasfail==false) break;
		             retry--;
	             }while(retry>0);
//	             if (rtn.getSucceed()) {
//	               WriteCommunicationLog(this.signal.getIP() + "节日调度下发设置");
//	             }
//	             else if (ErrorMsg == "") {
//	               ErrorMsg = ErrorMsg + rtn.getErrorMessage();
//	             }
	           }
	         }
	 
	         //if (!hasfail)
	         //  RefreshHiolidayScheduleSchemeno(id);
	       }
	     }
	     else {
	       hasfail = true;
	     }
	 
	     rtnmap.put("success", (hasfail==false) ? "ok" : "");
	     //rtnmap.put("errorMsg", ErrorMsg != "" ? ErrorMsg : "");
	     this.resultObj = new JSONObject(rtnmap);
	     setResultObj(this.resultObj);
	   }
	   catch(Exception e)
	   {
		   System.out.println(e.toString());
	   }
     return "connect";
   }
 
   private boolean HolidaySchdule_isNull(Signaldayschedule signaldayschedule)
   {
     boolean flag = false;
     if ((signaldayschedule.getSignaldayplan().getDayplanid() != null) && 
       (signaldayschedule.getYear() != null) && (signaldayschedule.getMonth() != null) && 
       (signaldayschedule.getDay() != null) && (signaldayschedule.getToyear() != null) && 
       (signaldayschedule.getTomonth() != null) && (signaldayschedule.getToday() != null)) {
       flag = true;
     }
     return flag;
   }
 
   public String NewSignalWriteHolidaySchdule(int id) throws Exception
   {
     String ErrorMsg = "";
     List signaldayschedules = new SignalHolidayscheduleService().FindBySingalId(Integer.valueOf(id), true);
     if (signaldayschedules.size() > 0)
     {
       for (int i = 0; i < signaldayschedules.size(); i++) {
         if (((Signaldayschedule)signaldayschedules.get(i)).getAvailable().equals("1")) {
           ownTimeIntervalScheduleEntry TimeIntervalScheduleEntry = new ownTimeIntervalScheduleEntry();
           ownTimeIntervalScheduleEntry.ownTimeIntervalSchedule e = TimeIntervalScheduleEntry.NewTimeIntervalSchedule();
           e.ScheduleNo = 0;
           e.StartMonth = ((Signaldayschedule)signaldayschedules.get(i)).getMonth().intValue();
           e.StartDay = ((Signaldayschedule)signaldayschedules.get(i)).getDay().intValue();
           e.EndMonth = ((Signaldayschedule)signaldayschedules.get(i)).getTomonth().intValue();
           e.EndDay = ((Signaldayschedule)signaldayschedules.get(i)).getToday().intValue();
           e.DailyPlanNo = ((Signaldayschedule)signaldayschedules.get(i)).getSignaldayplan().getSchemeno().intValue();
           TimeIntervalScheduleEntry.Schedules.add(e);
           ownTimeIntervalScheduleSetAnswer rtn = this.signal.setTimeIntervalSchedule(TimeIntervalScheduleEntry);
           if (rtn.getSucceed()) {
             WriteCommunicationLog(this.signal.getIP() + "新建信号机下发节日调度下发设置");
           }
           else {
             ErrorMsg = ErrorMsg + rtn.getErrorMessage();
           }
 
         }
 
       }
 
     }
 
     if (!ErrorMsg.equals("")) {
       ErrorMsg = "下发信号机节假日调度失败！" + ErrorMsg;
     }
     return ErrorMsg;
   }
 
   public String ReadSignalReadHolidaySchdule(int id) throws Exception
   {
     String ErrorMsg = "";

     try {
       List signaldayschedules = new SignalHolidayscheduleService().FindBySingalId(Integer.valueOf(id), true);
 
       List signaldayplans = new SignaldayplanService().FindBySingalId(Integer.valueOf(id));
       ownTimeIntervalScheduleEntry rtn = this.signal.getTimeIntervalSchedule(0, ownTimeIntervalScheduleEntry.ownScheduleType.IndexOf(1));
       if (rtn.getSucceed()) {
         for (int i = 0; i < rtn.ScheduleCount(); i++) {
           ownTimeIntervalScheduleEntry.ownTimeIntervalSchedule model = (ownTimeIntervalScheduleEntry.ownTimeIntervalSchedule)rtn.Schedules.get(i);
 
           Signaldayplan signaldayplan = new Signaldayplan();
           for (int j = 0; j < signaldayplans.size(); j++)
           {
             if (model.DailyPlanNo == ((Signaldayplan)signaldayplans.get(j)).getSchemeno().intValue()) {
               signaldayplan = (Signaldayplan)signaldayplans.get(j);
               break;
             }
           }
           ((Signaldayschedule)signaldayschedules.get(i)).setSignaldayplan(signaldayplan);
           ((Signaldayschedule)signaldayschedules.get(i)).setAvailable("1");
           ((Signaldayschedule)signaldayschedules.get(i)).setYear(Integer.valueOf(model.StartYear));
           ((Signaldayschedule)signaldayschedules.get(i)).setDay(Integer.valueOf(model.StartDay));
           ((Signaldayschedule)signaldayschedules.get(i)).setToyear(Integer.valueOf(model.EndYear));
           ((Signaldayschedule)signaldayschedules.get(i)).setMonth(Integer.valueOf(model.StartMonth));
           ((Signaldayschedule)signaldayschedules.get(i)).setTomonth(Integer.valueOf(model.EndMonth));
           ((Signaldayschedule)signaldayschedules.get(i)).setToday(Integer.valueOf(model.EndDay));
           ((Signaldayschedule)signaldayschedules.get(i)).setSchemeno(Integer.valueOf(i + 1));
         }
 
         for (int i = rtn.ScheduleCount(); i < signaldayschedules.size(); i++) {
           ((Signaldayschedule)signaldayschedules.get(i)).setSignaldayplan(null);
           ((Signaldayschedule)signaldayschedules.get(i)).setAvailable("0");
           ((Signaldayschedule)signaldayschedules.get(i)).setDay(null);
           ((Signaldayschedule)signaldayschedules.get(i)).setMonth(null);
           ((Signaldayschedule)signaldayschedules.get(i)).setTomonth(null);
           ((Signaldayschedule)signaldayschedules.get(i)).setToday(null);
           ((Signaldayschedule)signaldayschedules.get(i)).setSchemeno(Integer.valueOf(0));
         }
         new SignalHolidayscheduleService().Update(signaldayschedules);
       }
       else
       {
         ErrorMsg = "读取信号机节假日调度失败！";
       }
     }
     catch (Exception e)
     {
       ErrorMsg = "读取信号机节假日调度失败！" + e.getMessage();
     }
     return ErrorMsg;
   }
   
   public String deleteHolidaySchdule() throws Exception {
	     int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
	     int holidayNO = Integer.valueOf(ServletActionContext.getRequest().getParameter("holidayNO")).intValue();
	     Connect(Integer.valueOf(id));
	 
	     Map rtnmap = new HashMap();
	     ownTimeIntervalScheduleSetAnswer rtn = this.signal.deleteTimeIntervalSchedule(holidayNO);
	     if (rtn.getSucceed())
	     {
	       rtnmap.put("success", "ok");
	     }
	     else rtnmap.put("success", "");
	 
	     this.resultObj = new JSONObject(rtnmap);
	     setResultObj(this.resultObj);
	 
	     return "connect";
	   }
   
   public String deleteSpecialSchdule() throws Exception {
	     int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
	     int specialNO = Integer.valueOf(ServletActionContext.getRequest().getParameter("specialNO")).intValue();
	     Connect(Integer.valueOf(id));
	 
	     Map rtnmap = new HashMap();
	     ownSpecialHoursAnswer rtn = this.signal.deleteSpecialHours(specialNO);
	     if (rtn.getSucceed())
	     {
	       rtnmap.put("success", "ok");
	     }
	     else rtnmap.put("success", "");
	 
	     this.resultObj = new JSONObject(rtnmap);
	     setResultObj(this.resultObj);
	 
	     return "connect";
	   }
   public String ReadSpecialSchdule() throws Exception
   {
	   try
	   {
	     int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
	 
	     Connect(Integer.valueOf(id));
	 
	     List signalperiodschedules = new SignalperiodscheduleService().FindBySingalId(Integer.valueOf(id));
	     Map rtnmap = new HashMap();
	     ArrayList<Object> al = new ArrayList<Object>();
	     List signalschemes = new SignalschemeService().FindBySingalId(Integer.valueOf(id));
	 
	     for (int index = 0; index < signalperiodschedules.size(); index++) {
	       Integer code = Integer.valueOf(index + 1);
	       ownSpecialHoursEntry rtn = this.signal.getSpecialHours(code.intValue());
	       if (rtn.getSucceed()) {
	         ((Signalperiodschedule)signalperiodschedules.get(index)).setAvailable("1");
	         ((Signalperiodschedule)signalperiodschedules.get(index)).setMonth(Integer.valueOf(rtn.StartMonth));
	         ((Signalperiodschedule)signalperiodschedules.get(index)).setDay(Integer.valueOf(rtn.StartDay));
	         ((Signalperiodschedule)signalperiodschedules.get(index)).setStarthour(Integer.valueOf(rtn.StartHour));
	         ((Signalperiodschedule)signalperiodschedules.get(index)).setStartminute(Integer.valueOf(rtn.StartMinute));
	         ((Signalperiodschedule)signalperiodschedules.get(index)).setStartsecond(Integer.valueOf(rtn.SchemeNo));
	         ((Signalperiodschedule)signalperiodschedules.get(index)).setEndmonth(Integer.valueOf(rtn.EndMonth));
	         ((Signalperiodschedule)signalperiodschedules.get(index)).setEndday(Integer.valueOf(rtn.EndDay));
	         ((Signalperiodschedule)signalperiodschedules.get(index)).setEndhour(Integer.valueOf(rtn.EndHour));
	         ((Signalperiodschedule)signalperiodschedules.get(index)).setEndsecond(Integer.valueOf(rtn.HoursControlMode.getIndex()));
	         ((Signalperiodschedule)signalperiodschedules.get(index)).setEndminute(Integer.valueOf(rtn.EndMinute));
	         ((Signalperiodschedule)signalperiodschedules.get(index)).setYear(Integer.valueOf(rtn.StartYear));
	         ((Signalperiodschedule)signalperiodschedules.get(index)).setEndyear(Integer.valueOf(rtn.EndYear));
	         System.out.println("get data");
	         Signalscheme signalscheme=null;// = new Signalscheme();
	         for (int j = 0; j < signalschemes.size(); j++)
	         {
	        	 int itemid=0;
	        	 if(rtn.HoursControlMode == ownSpecialHoursEntry.ownHoursControlMode.Timing)itemid=rtn.SchemeNo;
	        	 else if(rtn.HoursControlMode == ownSpecialHoursEntry.ownHoursControlMode.Sensing)itemid=64+rtn.SchemeNo;
	        	 else if(rtn.HoursControlMode == ownSpecialHoursEntry.ownHoursControlMode.LineCoordination)itemid=64*2+rtn.SchemeNo;
	        	 else if(rtn.HoursControlMode == ownSpecialHoursEntry.ownHoursControlMode.RegionalCoordination)itemid=64*3+rtn.SchemeNo;
	        	 else if(rtn.HoursControlMode == ownSpecialHoursEntry.ownHoursControlMode.AdaptiveControl)itemid=64*4+rtn.SchemeNo;
	        	 else if(rtn.HoursControlMode == ownSpecialHoursEntry.ownHoursControlMode.LineCoordinationInduction)itemid=64*5+rtn.SchemeNo;
	        	 else if(rtn.HoursControlMode == ownSpecialHoursEntry.ownHoursControlMode.Close)itemid=449;
	        	 else if(rtn.HoursControlMode == ownSpecialHoursEntry.ownHoursControlMode.YellowFlash)itemid=450;
	        	 
//	           if ((rtn.SchemeNo == ((Signalscheme)signalschemes.get(j)).getSchemeno().intValue()) && (
//	        	   ((rtn.HoursControlMode == ownSpecialHoursEntry.ownHoursControlMode.Timing) && (((Signalscheme)signalschemes.get(j)).getControlmode().intValue() == 1)) || 
//	               ((rtn.HoursControlMode == ownSpecialHoursEntry.ownHoursControlMode.Sensing) && (((Signalscheme)signalschemes.get(j)).getControlmode().intValue() == 2)) || 
//	               ((rtn.HoursControlMode == ownSpecialHoursEntry.ownHoursControlMode.AdaptiveControl) && (((Signalscheme)signalschemes.get(j)).getControlmode().intValue() == 5)) || 
//	               ((rtn.HoursControlMode == ownSpecialHoursEntry.ownHoursControlMode.LineCoordination) && (((Signalscheme)signalschemes.get(j)).getControlmode().intValue() == 3)) ||
//	               ((rtn.HoursControlMode == ownSpecialHoursEntry.ownHoursControlMode.RegionalCoordination) && (((Signalscheme)signalschemes.get(j)).getControlmode().intValue() == 4))||
//	               ((rtn.HoursControlMode == ownSpecialHoursEntry.ownHoursControlMode.Close) && (((Signalscheme)signalschemes.get(j)).getControlmode().intValue() == 8))||
//	               ((rtn.HoursControlMode == ownSpecialHoursEntry.ownHoursControlMode.YellowFlash) && (((Signalscheme)signalschemes.get(j)).getControlmode().intValue() == 9))||
//	               ((rtn.HoursControlMode == ownSpecialHoursEntry.ownHoursControlMode.LineCoordinationInduction) && (((Signalscheme)signalschemes.get(j)).getControlmode().intValue() == 6))
//	
//	           ))
	        	if(itemid == ((Signalscheme)signalschemes.get(j)).getWritecode().intValue())   
	           {
	        		signalscheme=new Signalscheme();
	             signalscheme = (Signalscheme)signalschemes.get(j);
	             break;
	           }
	         }
	         System.out.println("set scheme");
	         ((Signalperiodschedule)signalperiodschedules.get(index)).setSignalscheme(signalscheme);
	 
	         ((Signalperiodschedule)signalperiodschedules.get(index)).setHaswrite("1");
	         ((Signalperiodschedule)signalperiodschedules.get(index)).setSchemeno(Integer.valueOf(rtn.SchemeNo));
	         System.out.println("set ret data");
			   Map<String, Object> m = new HashMap<String, Object>();
			   m.put("enable", rtn.SpecialEnable?1:0);
			   m.put("scheme", rtn.SchemeNo);
			   m.put("mode", rtn.HoursControlMode);
			   m.put("id", rtn.SpecialHoursNo);
			   m.put("syear", rtn.StartYear);m.put("smonth", rtn.StartMonth);m.put("sday", rtn.StartDay);m.put("shour", rtn.StartHour);m.put("sminute", rtn.StartMinute);
			   m.put("Eyear", rtn.EndYear);m.put("Emonth", rtn.EndMonth);m.put("Eday", rtn.EndDay);m.put("Ehour", rtn.EndHour);m.put("Eminute", rtn.EndMinute);
			   //m.put("Eyear", model.EndYear);m.put("Emonth", model.EndMonth);m.put("EDay", model.EndDay);
			   al.add(m);
	       }
	       else {
	         ((Signalperiodschedule)signalperiodschedules.get(index)).setAvailable("0");
	         ((Signalperiodschedule)signalperiodschedules.get(index)).setMonth(null);
	         ((Signalperiodschedule)signalperiodschedules.get(index)).setDay(null);
	         ((Signalperiodschedule)signalperiodschedules.get(index)).setStarthour(null);
	         ((Signalperiodschedule)signalperiodschedules.get(index)).setStartminute(null);
	         ((Signalperiodschedule)signalperiodschedules.get(index)).setEndmonth(null);
	         ((Signalperiodschedule)signalperiodschedules.get(index)).setEndday(null);
	         ((Signalperiodschedule)signalperiodschedules.get(index)).setEndhour(null);
	         ((Signalperiodschedule)signalperiodschedules.get(index)).setEndminute(null);
	         ((Signalperiodschedule)signalperiodschedules.get(index)).setSignalscheme(null);
	         ((Signalperiodschedule)signalperiodschedules.get(index)).setHaswrite("0");
	         ((Signalperiodschedule)signalperiodschedules.get(index)).setSchemeno(Integer.valueOf(0));
	         ((Signalperiodschedule)signalperiodschedules.get(index)).setYear(null);
	         ((Signalperiodschedule)signalperiodschedules.get(index)).setEndyear(null);
	         ((Signalperiodschedule)signalperiodschedules.get(index)).setName(Integer.toString(code.intValue()));
	       }
	 
	     }
	 
	     rtnmap.put("success", "ok");
	     rtnmap.put("total", Integer.valueOf(al.size()));
	     rtnmap.put("rows", al);
	     new SignalperiodscheduleService().Update(signalperiodschedules);
	 
	     this.resultObj = new JSONObject(rtnmap);
	     setResultObj(this.resultObj);
	   }
	   catch(Exception e)
	   {
		   System.out.println(e.toString());
	   }
 
     return "connect";
   }
 
   public String WriteSpecialSchdule() throws Exception
   {
	   try
	   {
		   int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
		   int idnum=1;
		   Connect(Integer.valueOf(id));
		   Boolean success = Boolean.valueOf(true);
		   Map rtnmap = new HashMap();
		   ownSignalBaseInformationEntry rtnConfig = this.signal.getSignalBaseInformation(new ownCmdSignalBaseInformation.ownSignalBaseInformationCommand[] { ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.configuredSpecialHoursCount });
     
			List signalperiodschedules = new SignalperiodscheduleService().FindBySingalId(Integer.valueOf(id));
			if (signalperiodschedules.size() > 0){
				for (int i = 0; i < signalperiodschedules.size(); i++) {
					if (((Signalperiodschedule)signalperiodschedules.get(i)).getAvailable().equals("1")) {
						ownSpecialHoursEntry e = new ownSpecialHoursEntry();
						e.SpecialEnable = true;
						e.StartMonth = ((Signalperiodschedule)signalperiodschedules.get(i)).getMonth().intValue();
						e.StartDay = ((Signalperiodschedule)signalperiodschedules.get(i)).getDay().intValue();
						e.StartHour = ((Signalperiodschedule)signalperiodschedules.get(i)).getStarthour().intValue();
						e.StartMinute = ((Signalperiodschedule)signalperiodschedules.get(i)).getStartminute().intValue();
						e.EndMonth = ((Signalperiodschedule)signalperiodschedules.get(i)).getEndmonth().intValue();
						e.EndDay = ((Signalperiodschedule)signalperiodschedules.get(i)).getEndday().intValue();
						e.EndHour = ((Signalperiodschedule)signalperiodschedules.get(i)).getEndhour().intValue();
						e.EndMinute = ((Signalperiodschedule)signalperiodschedules.get(i)).getEndminute().intValue();
 
						//e.SpecialHoursNo = (((Signalperiodschedule)signalperiodschedules.get(i)).getHaswrite().equals("0") ? 0 : idnum);
						if (idnum > rtnConfig.configuredSpecialHoursCount) {//e.SpecialHoursNo
							e.SpecialHoursNo = 0;
							//idnum++;
						}else{
							e.SpecialHoursNo = idnum;
							idnum++;
						}
						e.SchemeNo = ((Signalperiodschedule)signalperiodschedules.get(i)).getSignalscheme().getSchemeno().intValue();
						e.StartYear = ((Signalperiodschedule)signalperiodschedules.get(i)).getYear().intValue();
						e.EndYear = ((Signalperiodschedule)signalperiodschedules.get(i)).getEndyear().intValue();
						//int SchemeNo = ((Signalperiodschedule)signalperiodschedules.get(i)).getSignalscheme().getWritecode().intValue();
						int SchemeNo = ((Signalperiodschedule)signalperiodschedules.get(i)).getStartsecond();
						//int dbcontrolmode = ((Signalperiodschedule)signalperiodschedules.get(i)).getSignalscheme().getControlmode().intValue();
						int dbcontrolmode = ((Signalperiodschedule)signalperiodschedules.get(i)).getEndsecond();
						ownSpecialHoursEntry.ownHoursControlMode controlmode = ownSpecialHoursEntry.ownHoursControlMode.IndexOf(0);
						if (dbcontrolmode == 1)controlmode = ownSpecialHoursEntry.ownHoursControlMode.IndexOf(1);
						else if (dbcontrolmode == 2)controlmode = ownSpecialHoursEntry.ownHoursControlMode.IndexOf(2);
						else if (dbcontrolmode == 3)controlmode = ownSpecialHoursEntry.ownHoursControlMode.IndexOf(3);
						else if (dbcontrolmode == 4)controlmode = ownSpecialHoursEntry.ownHoursControlMode.IndexOf(4);
						else if (dbcontrolmode == 5)controlmode = ownSpecialHoursEntry.ownHoursControlMode.IndexOf(5);
						else if (dbcontrolmode == 6)controlmode = ownSpecialHoursEntry.ownHoursControlMode.IndexOf(8);
						else if (dbcontrolmode == 8) {
							controlmode = ownSpecialHoursEntry.ownHoursControlMode.IndexOf(6);
						}else if (dbcontrolmode == 9) {
							controlmode = ownSpecialHoursEntry.ownHoursControlMode.IndexOf(7);
						}
						e.HoursControlMode = controlmode;
						ownSpecialHoursAnswer rtn = this.signal.setSpecialHours(e);
						if (!rtn.getSucceed())success = Boolean.valueOf(false);
						else {
							success = Boolean.valueOf(true);
							WriteCommunicationLog(this.signal.getIP() + "特殊调度下发设置");
						}
					}
				}
			RefreshPeriodScheduleSchemeno(id);
		} else {
		success = Boolean.valueOf(false);
     }
 
     rtnmap.put("success", success.booleanValue() ? "ok" : "");
     this.resultObj = new JSONObject(rtnmap);
     setResultObj(this.resultObj);
	   }
	   catch(Exception e)
	   {
		   System.out.println(e.toString());
	   }
     return "connect";
   }
 
   public String NewSignalWriteSpecialSchdule(int id)
     throws Exception
   {
     String ErrorMsg = "";
 
     List signalperiodschedules = new SignalperiodscheduleService().FindBySingalId(Integer.valueOf(id));
     if (signalperiodschedules.size() > 0) {
       for (int i = 0; i < signalperiodschedules.size(); i++) {
         if (((Signalperiodschedule)signalperiodschedules.get(i)).getAvailable().equals("1")) {
           ownSpecialHoursEntry e = new ownSpecialHoursEntry();
 
           e.StartMonth = ((Signalperiodschedule)signalperiodschedules.get(i)).getMonth().intValue();
           e.StartDay = ((Signalperiodschedule)signalperiodschedules.get(i)).getDay().intValue();
           e.StartHour = ((Signalperiodschedule)signalperiodschedules.get(i)).getStarthour().intValue();
           e.StartMinute = ((Signalperiodschedule)signalperiodschedules.get(i)).getStartminute().intValue();
           e.EndMonth = ((Signalperiodschedule)signalperiodschedules.get(i)).getEndmonth().intValue();
           e.EndDay = ((Signalperiodschedule)signalperiodschedules.get(i)).getEndday().intValue();
           e.EndHour = ((Signalperiodschedule)signalperiodschedules.get(i)).getEndhour().intValue();
           e.EndMinute = ((Signalperiodschedule)signalperiodschedules.get(i)).getEndminute().intValue();
           e.SpecialHoursNo = 0;
           e.SchemeNo = ((Signalperiodschedule)signalperiodschedules.get(i)).getSignalscheme().getSchemeno().intValue();
 
           int dbcontrolmode = ((Signalperiodschedule)signalperiodschedules.get(i)).getSignalscheme().getControlmode().intValue();
           ownSpecialHoursEntry.ownHoursControlMode controlmode = ownSpecialHoursEntry.ownHoursControlMode.IndexOf(0);
           if (dbcontrolmode == 1)
             controlmode = ownSpecialHoursEntry.ownHoursControlMode.IndexOf(1);
           else if (dbcontrolmode == 2)
             controlmode = ownSpecialHoursEntry.ownHoursControlMode.IndexOf(2);
           else if (dbcontrolmode == 3)
             controlmode = ownSpecialHoursEntry.ownHoursControlMode.IndexOf(5);
           else if (dbcontrolmode == 4)
             controlmode = ownSpecialHoursEntry.ownHoursControlMode.IndexOf(3);
           else if (dbcontrolmode == 5)
             controlmode = ownSpecialHoursEntry.ownHoursControlMode.IndexOf(4);
           else if (dbcontrolmode == 6)
             controlmode = ownSpecialHoursEntry.ownHoursControlMode.IndexOf(6);
           else if (dbcontrolmode == 7) {
             controlmode = ownSpecialHoursEntry.ownHoursControlMode.IndexOf(7);
           }
           e.HoursControlMode = controlmode;
 
           ownSpecialHoursAnswer rtn = this.signal.setSpecialHours(e);
           if (rtn.getSucceed()) {
             WriteCommunicationLog(this.signal.getIP() + "新建信号机特殊调度下发设置");
           }
           else
           {
             ErrorMsg = ErrorMsg + rtn.getErrorMessage();
           }
         }
 
       }
 
     }
 
     if (!ErrorMsg.equals(""))
       ErrorMsg = "下发信号机日期段调度失败！" + ErrorMsg;
     else {
       RefreshPeriodScheduleSchemeno(id);
     }
     return ErrorMsg;
   }
 
   public String RefreshWriteSpecialSchdule(int id)
     throws Exception
   {
     String ErrorMsg = "";
 
     List signalperiodschedules = new SignalperiodscheduleService().FindBySingalId(Integer.valueOf(id));
     if (signalperiodschedules.size() > 0) {
       for (int i = 0; i < signalperiodschedules.size(); i++) {
         Signalperiodschedule model = (Signalperiodschedule)signalperiodschedules.get(i);
 
         if (model.getAvailable().equals("1")) {
           ownSpecialHoursEntry e = new ownSpecialHoursEntry();
 
           e.StartYear = model.getYear().intValue();
           e.StartMonth = model.getMonth().intValue();
           e.StartDay = model.getDay().intValue();
           e.StartHour = model.getStarthour().intValue();
           e.StartMinute = model.getStartminute().intValue();
           e.EndMonth = model.getEndmonth().intValue();
 
           e.EndYear = model.getEndyear().intValue();
           e.EndDay = model.getEndday().intValue();
           e.EndHour = model.getEndhour().intValue();
           e.EndMinute = model.getEndminute().intValue();
           e.SchemeNo = model.getSignalscheme().getSchemeno().intValue();
           e.SpecialHoursNo = (model.getHaswrite().equals("2") ? 0 : model.getSchemeno().intValue());
 
           int mode = model.getSignalscheme().getControlmode().intValue();
           ownSpecialHoursEntry.ownHoursControlMode controlmode = ownSpecialHoursEntry.ownHoursControlMode.IndexOf(0);
           if (mode == 3)
             controlmode = ownSpecialHoursEntry.ownHoursControlMode.LineCoordination;
           else if (mode == 4)
             controlmode = ownSpecialHoursEntry.ownHoursControlMode.RegionalCoordination;
           else if (mode == 1)
             controlmode = ownSpecialHoursEntry.ownHoursControlMode.Timing;
           else if (mode == 2)
             controlmode = ownSpecialHoursEntry.ownHoursControlMode.Sensing;
           else if (mode == 5) {
             controlmode = ownSpecialHoursEntry.ownHoursControlMode.AdaptiveControl;
           }
           e.HoursControlMode = controlmode;
           e.SpecialEnable = true;
 
           ownSpecialHoursAnswer rtn = this.signal.setSpecialHours(e);
           if (rtn.getSucceed()) {
             WriteCommunicationLog(this.signal.getIP() + "区域干线协调信号机特殊调度下发设置");
           }
           else {
             ErrorMsg = ErrorMsg + rtn.getErrorMessage();
           }
         }
       }
 
     }
 
     if (!ErrorMsg.equals(""))
       ErrorMsg = "下发信号机日期段调度失败！" + ErrorMsg;
     else {
       clearsignalperiodflagbysig(id);
     }
     return ErrorMsg;
   }
 
   public String ReadSignalReadSpecialSchdule(int id)
     throws Exception
   {
     String ErrorMsg = "";
     try {
       Map rtnmap = new HashMap();
 
       if (this.signal.getSpecialHours(1).getSucceed()) {
         List signalperiodschedules = new SignalperiodscheduleService().FindBySingalId(Integer.valueOf(id));
         List signalschemes = new SignalschemeService().FindBySingalId(Integer.valueOf(id));
 
         for (int index = 0; index < signalperiodschedules.size(); index++) {
           ((Signalperiodschedule)signalperiodschedules.get(index)).setAvailable("0");
           ((Signalperiodschedule)signalperiodschedules.get(index)).setMonth(null);
           ((Signalperiodschedule)signalperiodschedules.get(index)).setDay(null);
           ((Signalperiodschedule)signalperiodschedules.get(index)).setStarthour(null);
           ((Signalperiodschedule)signalperiodschedules.get(index)).setStartminute(null);
           ((Signalperiodschedule)signalperiodschedules.get(index)).setEndmonth(null);
           ((Signalperiodschedule)signalperiodschedules.get(index)).setEndday(null);
           ((Signalperiodschedule)signalperiodschedules.get(index)).setEndhour(null);
           ((Signalperiodschedule)signalperiodschedules.get(index)).setEndminute(null);
           ((Signalperiodschedule)signalperiodschedules.get(index)).setSignalscheme(null);
 
           ((Signalperiodschedule)signalperiodschedules.get(index)).setHaswrite("0");
           ((Signalperiodschedule)signalperiodschedules.get(index)).setSchemeno(Integer.valueOf(0));
         }
 
         for (int index = 0; index < signalperiodschedules.size(); index++) {
           Integer code = Integer.valueOf(index + 1);
           ownSpecialHoursEntry rtn = this.signal.getSpecialHours(code.intValue());
           if (!rtn.getSucceed()) break;
           ((Signalperiodschedule)signalperiodschedules.get(index)).setAvailable("1");
           ((Signalperiodschedule)signalperiodschedules.get(index)).setYear(Integer.valueOf(rtn.StartYear));
           ((Signalperiodschedule)signalperiodschedules.get(index)).setMonth(Integer.valueOf(rtn.StartMonth));
           ((Signalperiodschedule)signalperiodschedules.get(index)).setDay(Integer.valueOf(rtn.StartDay));
           ((Signalperiodschedule)signalperiodschedules.get(index)).setStarthour(Integer.valueOf(rtn.StartHour));
           ((Signalperiodschedule)signalperiodschedules.get(index)).setStartminute(Integer.valueOf(rtn.StartMinute));
           ((Signalperiodschedule)signalperiodschedules.get(index)).setEndyear(Integer.valueOf(rtn.EndMonth));
           ((Signalperiodschedule)signalperiodschedules.get(index)).setEndmonth(Integer.valueOf(rtn.EndMonth));
           ((Signalperiodschedule)signalperiodschedules.get(index)).setEndday(Integer.valueOf(rtn.EndDay));
           ((Signalperiodschedule)signalperiodschedules.get(index)).setEndhour(Integer.valueOf(rtn.EndHour));
           ((Signalperiodschedule)signalperiodschedules.get(index)).setEndminute(Integer.valueOf(rtn.EndMinute));
 
           Signalscheme signalscheme = new Signalscheme();
           for (int j = 0; j < signalschemes.size(); j++)
           {
             if ((rtn.SchemeNo == ((Signalscheme)signalschemes.get(j)).getSchemeno().intValue()) && (
               ((rtn.HoursControlMode == ownSpecialHoursEntry.ownHoursControlMode.Timing) && (((Signalscheme)signalschemes.get(j)).getControlmode().intValue() == 1)) || 
               ((rtn.HoursControlMode == ownSpecialHoursEntry.ownHoursControlMode.Sensing) && (((Signalscheme)signalschemes.get(j)).getControlmode().intValue() == 2)) || 
               ((rtn.HoursControlMode == ownSpecialHoursEntry.ownHoursControlMode.AdaptiveControl) && (((Signalscheme)signalschemes.get(j)).getControlmode().intValue() == 5)) || 
               ((rtn.HoursControlMode == ownSpecialHoursEntry.ownHoursControlMode.LineCoordination) && (((Signalscheme)signalschemes.get(j)).getControlmode().intValue() == 3)) || 
               ((rtn.HoursControlMode == ownSpecialHoursEntry.ownHoursControlMode.LineCoordinationInduction) && (((Signalscheme)signalschemes.get(j)).getControlmode().intValue() == 8)) || (
               (rtn.HoursControlMode == ownSpecialHoursEntry.ownHoursControlMode.RegionalCoordination) && (((Signalscheme)signalschemes.get(j)).getControlmode().intValue() == 4))))
             {
               signalscheme = (Signalscheme)signalschemes.get(j);
               break;
             }
 
           }
 
           ((Signalperiodschedule)signalperiodschedules.get(index)).setSignalscheme(signalscheme);
           ((Signalperiodschedule)signalperiodschedules.get(index)).setHaswrite("0");
           ((Signalperiodschedule)signalperiodschedules.get(index)).setSchemeno(Integer.valueOf(rtn.SchemeNo));
         }
 
         new SignalperiodscheduleService().Update(signalperiodschedules);
       }
     } catch (Exception e) {
       ErrorMsg = "读取特殊时段调度失败！";
     }
     return ErrorMsg;
   }
	/*
	 * 2.12.1.	查询特勤路线
	 */
	public String ReadCenterSecretControl() throws Exception 
	{
	    int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();     
	    Connect(Integer.valueOf(id));
		String serarchType= ServletActionContext.getRequest().getParameter("SearchType");
        ownCenterSecretControlEntry rtn;
		if(serarchType.equals("ALL")){ rtn = signal.getCenterSecretControl(0,new int[0]);}
		else
		{
			String Arraylineid= ServletActionContext.getRequest().getParameter("lineid");
			String sarray[]=Arraylineid.split(",");
			int routeNo[]= new int[sarray.length];
	        for(int i=0;i<sarray.length;i++)
	        {
	        	routeNo[i]= Integer.valueOf(sarray[i]);
	        }
			 rtn = signal.getCenterSecretControl(routeNo.length,routeNo);
		}
		Map rtnmap = new HashMap();
		ArrayList<Map<String, String>> al = new ArrayList();
		SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		if(rtn.getSucceed())
		{
			for (int i = 0; i < rtn.RouteCount; i++) 
			{
					Map m = new HashMap();
					m.put("routeNo", rtn.Routes.get(i).routeNo);
					m.put("routePhaseNo", rtn.Routes.get(i).routePhaseNo);
					m.put("routeBeginTime", format.format(TimeHelper.SignalDateEx(rtn.Routes.get(i).routeBeginTime)));
					m.put("routeEndTime", format.format(TimeHelper.SignalDateEx(rtn.Routes.get(i).routeEndTime)));
					al.add(m);
			}
			rtnmap.put("success", "ok");
		}else{
			rtnmap.put("success", "");
		}
		rtnmap.put("total", al.size());
		rtnmap.put("rows", al);
	      
		resultObj=new JSONObject(rtnmap); 
		setResultObj(resultObj); 
		System.out.println(resultObj);
		return "connect";
	}
   
   public String WriteSpecialline() throws Exception
   {
     SpecialLineService SpeciallineService = new SpecialLineService();
     int lineid = Integer.valueOf(ServletActionContext.getRequest().getParameter("lineid")).intValue();
 
     Boolean success = Boolean.valueOf(true);
     Specialline line = SpeciallineService.FindById(Integer.valueOf(lineid));
     List lists = SpeciallineService.FindAllControl(Integer.valueOf(lineid));
 
     for (int i = 0; i < lists.size(); i++) 
     {
       String ip = ((Specialservicecontrol)lists.get(i)).getId().getSignal().getIp();
       ConnectSignal(ip, this.port);
 
       int[] qnos = new int[0];
       ownCenterSecretControlEntry gtn = this.signal.getCenterSecretControl(0, qnos);
 
       GetSignalParameterEx();
 
       ownCenterSecretControlEntry CenterSecretControl = new ownCenterSecretControlEntry();
 
       ownCenterSecretControlEntry.ownSecretRoute route = CenterSecretControl.NewRoute();
 
       if ((gtn.RouteCount == this.configuredMaxSecretPhaseCount.intValue()) && (this.configuredMaxSecretPhaseCount.intValue() != 0)) {
         this.signal.deleteCenterSecretControl(((ownCenterSecretControlEntry.ownSecretRoute)gtn.Routes.get(0)).routeNo);
       }
 
       route.routeNo = 0;
       route.routePhaseNo = ((Specialservicecontrol)lists.get(i)).getPrephaseno().shortValue();
       route.routeBeginTime = (int)TimeHelper.SignalDateInterval(((Specialservicecontrol)lists.get(i)).getPrephasetime());
       route.routeEndTime = (int)TimeHelper.SignalDateInterval(((Specialservicecontrol)lists.get(i)).getPrephaseclosetime());
 
       CenterSecretControl.Routes.add(route);
       CenterSecretControl.RouteCount = 1;
       ownCenterSecretControlSetAnswer rtn = this.signal.setCenterSecretControl(CenterSecretControl);
       if (!rtn.getSucceed())
         success = Boolean.valueOf(false);
       else {
         WriteCommunicationLog(this.signal.getIP() + "特勤线路下发设置");
       }
     }
 
     Map rtnmap = new HashMap();
     rtnmap.put("success", success.booleanValue() ? "ok" : "");
 
     this.resultObj = new JSONObject(rtnmap);
     setResultObj(this.resultObj);
 
     return "connect";
   }
 
   public String WriteAllSignal()
     throws Exception
   {
     int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
     Connect(Integer.valueOf(id));
     String ErrorMsg = "";
     String SuccessMsg = "";
     Boolean success = Boolean.valueOf(false);
     ownNewSignalAnswer gtn = this.signal.setNewSignal();
     if (gtn.getSucceed())
     {
       ErrorMsg = NewSignalWriteLights(id);
 
       if (ErrorMsg.equals("")) {
         ErrorMsg = NewSignalWriteConflictRules(id);
       }
 
       if (ErrorMsg.equals("")) {
         ErrorMsg = NewSignalWriteAllScheme(id);
       }
 
       if (ErrorMsg.equals("")) {
         ErrorMsg = NewSignalWriteDayplan(id);
       }
 
       if (ErrorMsg.equals("")) {
         ErrorMsg = NewSignalWriteWeekSchdule(id);
       }
       if (ErrorMsg.equals("")) {
         ErrorMsg = NewSignalWriteHolidaySchdule(id);
       }
       if (ErrorMsg.equals("")) {
         ErrorMsg = NewSignalWriteSpecialSchdule(id);
       }
       if (ErrorMsg.equals("")) {
         SuccessMsg = "新建信号机成功！";
         success = Boolean.valueOf(true);
 
         clearSignalHaswriteflag();
         WriteCommunicationLog(this.signal.getIP() + "新建信号机");
       }
     }
     else
     {
       ErrorMsg = ErrorMsg + "新建信号机失败！";
       success = Boolean.valueOf(false);
     }
 
     Map rtnmap = new HashMap();
     rtnmap.put("success", success.booleanValue() ? "ok" : "");
     rtnmap.put("errormsg", ErrorMsg);
     rtnmap.put("successmsg", SuccessMsg);
     this.resultObj = new JSONObject(rtnmap);
     setResultObj(this.resultObj);
 
     return "connect";
   }
   public String ReadAllSignal() throws Exception
   {
     int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
     //System.out.println("**** ReadAllSignal id="+id);
     Connect(Integer.valueOf(id));
     String ErrorMsg = "";
     String SuccessMsg = "";
     String ErrorMsgDetails="";
     Boolean success = Boolean.valueOf(false);
 
     int errorCount = 0;
     ErrorMsg = ReadSignalReadCrossChannel(id);
     if (ErrorMsg.equals("")) {
    	 
     }else {
    	 ErrorMsgDetails+=ErrorMsg;
    	 errorCount++;     
     }
     ErrorMsg = ReadSignalLoadLights(id); System.out.println("ReadSignalLoadLights -"+ErrorMsg);
     if (ErrorMsg.equals("")) { 
     }else {
    	 ErrorMsgDetails+=ErrorMsg;
    	 errorCount++;     
     }
     ErrorMsg = ReadSignalReadConflictRules(id); System.out.println("ReadSignalReadConflictRules -"+ErrorMsg);
     if (ErrorMsg.equals("")) {   
     }else {
    	 ErrorMsgDetails+=ErrorMsg;
    	 errorCount++;     
     }
     ErrorMsg = ReadSignalReadAllScheme(id); System.out.println("ReadSignalReadAllScheme -"+ErrorMsg);
     if (ErrorMsg.equals("")) {   
     }else {
    	 ErrorMsgDetails+=ErrorMsg;
    	 errorCount++;     
     }
     ErrorMsg = ReadSignalReadDayplan(id);
     if (ErrorMsg.equals("")) {   
     }else {
    	 ErrorMsgDetails+=ErrorMsg;
    	 errorCount++;     
     }
     ErrorMsg = ReadSignalReadWeekSchdule(id);
     if (ErrorMsg.equals("")) { 
     }else {
    	 ErrorMsgDetails+=ErrorMsg;
    	 errorCount++;     
     }
     ErrorMsg = ReadSignalReadHolidaySchdule(id);
     //if (ErrorMsg.equals("")) {
     if(errorCount<6) {
       SuccessMsg = "读取信号机成功！";
       success = Boolean.valueOf(true);
     }
 
     Map rtnmap = new HashMap();
     rtnmap.put("success", success.booleanValue() ? "ok" : "");
     rtnmap.put("errormsg", ErrorMsgDetails);//ErrorMsg
     rtnmap.put("successmsg", SuccessMsg);
     this.resultObj = new JSONObject(rtnmap);
     setResultObj(this.resultObj);
 
     return "connect";
   }
//   public String ReadAllSignal() throws Exception
//   {
//     int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
//     //System.out.println("**** ReadAllSignal id="+id);
//     Connect(Integer.valueOf(id));
//     String ErrorMsg = "";
//     String SuccessMsg = "";
//     Boolean success = Boolean.valueOf(false);
// 
//     ErrorMsg = ReadSignalReadCrossChannel(id);
//     System.out.println("ReadSignalReadCrossChannel -"+ErrorMsg);
//     if (ErrorMsg.equals("")) {
//       ErrorMsg = ReadSignalLoadLights(id); System.out.println("ReadSignalLoadLights -"+ErrorMsg);
//     }
//     if (ErrorMsg.equals("")) {
//       ErrorMsg = ReadSignalReadConflictRules(id); System.out.println("ReadSignalReadConflictRules -"+ErrorMsg);
//     }
// 
//     if (ErrorMsg.equals("")) {
//       ErrorMsg = ReadSignalReadAllScheme(id); System.out.println("ReadSignalReadAllScheme -"+ErrorMsg);
//     }
// 
//     if (ErrorMsg.equals("")) {
//       ErrorMsg = ReadSignalReadDayplan(id);
//     }
// 
//     if (ErrorMsg.equals("")) {
//       ErrorMsg = ReadSignalReadWeekSchdule(id);
//     }
//     if (ErrorMsg.equals("")) {
//       ErrorMsg = ReadSignalReadHolidaySchdule(id);
//     }
// 
//     if (ErrorMsg.equals("")) {
//       SuccessMsg = "读取信号机成功！";
//       success = Boolean.valueOf(true);
//     }
// 
//     Map rtnmap = new HashMap();
//     rtnmap.put("success", success.booleanValue() ? "ok" : "");
//     rtnmap.put("errormsg", ErrorMsg);
//     rtnmap.put("successmsg", SuccessMsg);
//     this.resultObj = new JSONObject(rtnmap);
//     setResultObj(this.resultObj);
// 
//     return "connect";
//   }
 
   public String WriteLineAllSignal()
     throws Exception
   {
     String ErrorMsg = "";
     String SuccessMsg = "";
     Boolean success = Boolean.valueOf(true);
 
     int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("lineid")).intValue();
     List signallist = new CoordinationLineService().FindByLineId(Integer.valueOf(id));
     for (int i = 0; i < signallist.size(); i++)
     {
       if (ErrorMsg.equals("")) {
         int sigid = ((Signal)signallist.get(i)).getSigid().intValue();
         ConnectByIP(((Signal)signallist.get(i)).getIp());
 
         ErrorMsg = RefreshWriteAllScheme(sigid);
 
         if (ErrorMsg.equals(""))
           ErrorMsg = RefreshWriteDayplan(sigid);
         else {
           success = Boolean.valueOf(false);
         }
 
         if (ErrorMsg.equals(""))
           ErrorMsg = RefreshWriteSpecialSchdule(sigid);
         else {
           success = Boolean.valueOf(false);
         }
 
         ErrorMsg.equals("");
       }
 
     }
 
     if (ErrorMsg.equals("")) {
       clearSignalHaswriteflag();
       WriteCommunicationLog(this.signal.getIP() + "下发干线方案");
     }
 
     Map rtnmap = new HashMap();
     rtnmap.put("success", success.booleanValue() ? "ok" : "");
     rtnmap.put("errormsg", ErrorMsg);
     rtnmap.put("successmsg", SuccessMsg);
     this.resultObj = new JSONObject(rtnmap);
     setResultObj(this.resultObj);
 
     return "connect";
   }
 
   public String WriteAreaAllSignal()
     throws Exception
   {
     String ErrorMsg = "";
     String SuccessMsg = "";
     Boolean success = Boolean.valueOf(true);
 
     int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("areaid")).intValue();
     List signallist = new CoorregionService().FindSingnalById(Integer.valueOf(id));
     for (int i = 0; i < signallist.size(); i++)
     {
       if (ErrorMsg.equals("")) {
         int sigid = ((Signal)signallist.get(i)).getSigid().intValue();
         ConnectByIP(((Signal)signallist.get(i)).getIp());
 
         ErrorMsg = RefreshWriteAllScheme(sigid);
 
         if (ErrorMsg.equals(""))
           ErrorMsg = RefreshWriteDayplan(sigid);
         else {
           success = Boolean.valueOf(false);
         }
 
      /*   if (ErrorMsg.equals(""))
           ErrorMsg = RefreshWriteSpecialSchdule(sigid);
         else {
           success = Boolean.valueOf(false);
         }*/
 
       }
 
     }
 
     if (ErrorMsg.equals("")) {
       clearSignalHaswriteflag(); WriteCommunicationLog(this.signal.getIP() + "下发区域方案");
     }
 
     Map rtnmap = new HashMap();
     rtnmap.put("success", success.booleanValue() ? "ok" : "");
     rtnmap.put("errormsg", ErrorMsg);
     rtnmap.put("successmsg", SuccessMsg);
     this.resultObj = new JSONObject(rtnmap);
     setResultObj(this.resultObj);
 
     return "connect";
   }
 
   public String WriteLineAndAreaAllSignal()
     throws Exception
   {
     String ErrorMsg = "";
     String SuccessMsg = "";
     Boolean success = Boolean.valueOf(true);
     List signallist = new SignalService().FindAll();
     for (int i = 0; i < signallist.size(); i++)
     {
       if (ErrorMsg.equals("")) {
         int sigid = ((Signal)signallist.get(i)).getSigid().intValue();
         ConnectByIP(((Signal)signallist.get(i)).getIp());
 
         if (ErrorMsg.equals(""))
           ErrorMsg = RefreshWriteAllScheme(sigid);
         else {
           success = Boolean.valueOf(false);
         }
 
         if (ErrorMsg.equals(""))
           ErrorMsg = RefreshWriteDayplan(sigid);
         else {
           success = Boolean.valueOf(false);
         }
 
         if (ErrorMsg.equals(""))
           ErrorMsg = RefreshWriteSpecialSchdule(sigid);
         else {
           success = Boolean.valueOf(false);
         }
       }
 
     }
 
     if (ErrorMsg.equals("")) {
       clearSignalHaswriteflag();
       WriteCommunicationLog(this.signal.getIP() + "下发所有线协调、区域协调方案");
     }
 
     Map rtnmap = new HashMap();
     rtnmap.put("success", success.booleanValue() ? "ok" : "");
     rtnmap.put("errormsg", ErrorMsg);
     rtnmap.put("successmsg", SuccessMsg);
     this.resultObj = new JSONObject(rtnmap);
     setResultObj(this.resultObj);
 
     return "connect";
   }
   private void clearSignalHaswriteflag() throws Exception {
     String sql = "update signalscheme set haswrite = 0";
     new CommonService().execSQL(sql);
     sql = "update signaldayplan  set haswrite = 0";
     new CommonService().execSQL(sql);
     sql = "update signalperiodschedule  set haswrite = 0";
     new CommonService().execSQL(sql);
   }
 
   private void RefreshDayPlanSchemeno(int dayplanid) throws Exception {
     String sql = "update signaldayplan set haswrite = 0 , schemeno= writecode where dayplanid=" + String.valueOf(dayplanid);
     new CommonService().execSQL(sql);
   }
 
   private void RefreshDayPlanNotInSignal(int dayplanid, int sigid) throws Exception {
     String sql = "update signaldayplan set haswrite = 0 , available= 0 where dayplanid>=" + String.valueOf(dayplanid) + " and sigid=" + String.valueOf(sigid);
     new CommonService().execSQL(sql);
   }
 
   private void RefreshDayScheduleSchemeno(int sigid) throws Exception {
     String sql = "update SIGNALDAYSCHEDULE set haswrite = 0 , schemeno= writetcode where available = 1 and type=0 and sigid=" + String.valueOf(sigid);
     new CommonService().execSQL(sql);
   }
 
   private void RefreshHiolidayScheduleSchemeno(int sigid) throws Exception {
     String sql = "update SIGNALDAYSCHEDULE set haswrite = 0 , schemeno= writetcode, available = 1  where type=1 and sigid=" + String.valueOf(sigid);
     new CommonService().execSQL(sql);
   }
 
   private void RefreshPeriodScheduleSchemeno(int sigid) throws Exception {
     String sql = "update signalperiodschedule set haswrite = 1, schemeno= writetcode  where available = 1 and sigid=" + String.valueOf(sigid);
     new CommonService().execSQL(sql);
   }
 
   private void RefreshPeriodScheduleNotinSignal(int itemid, int sigid) throws Exception {
     String sql = "update signalperiodschedule set haswrite = 0, available= 0  where itemid>=" + String.valueOf(itemid) + " sigid=" + String.valueOf(sigid);
     new CommonService().execSQL(sql);
   }
 
   public String ReadSignalTemperature()
     throws Exception
   {
     int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
     String IP = "";
     if (ServletActionContext.getRequest().getParameter("IP") != null) {
       IP = ServletActionContext.getRequest().getParameter("IP").toString();
     }
     if (IP.equals(""))
       Connect(Integer.valueOf(id));
     else {
       ConnectByIP(IP);
     }
 
     Map rtnmap = new HashMap();
 
     ownTemperatureEntry rtn = this.signal.getTemperatureEntry();
 
     //Double temperature = null;
 
     if (rtn.getSucceed()) {
       //temperature = Double.valueOf(rtn.TemperatureValue);
       rtnmap.put("temperature", rtn.TemperatureValue);
       rtnmap.put("humidity", rtn.HumidityValue);
       rtnmap.put("outdoorTemperature", rtn.OutTemperatureValue);
     }else {
         rtnmap.put("temperature", "--");
         rtnmap.put("humidity", "--");
         rtnmap.put("outdoorTemperature", "--"); 
     }
 
//     if(temperature==null)rtnmap.put("temperature",  "" );
//     else if(temperature<-99) rtnmap.put("temperature",  "--" );
//     else rtnmap.put("temperature", temperature);
//     //rtnmap.put("temperature", temperature == null ? "" : temperature);
     rtnmap.put("success", "ok");
     this.resultObj = new JSONObject(rtnmap);
     setResultObj(this.resultObj);
 
     return "connect";
   }
 
   public String ReadSignalLightlevel()
     throws Exception
   {
     Map rtnmap = new HashMap();
     try {
       int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
 
       String IP = "";
       if (ServletActionContext.getRequest().getParameter("IP") != null) {
         IP = ServletActionContext.getRequest().getParameter("IP").toString();
       }
       if (IP.equals(""))
         Connect(Integer.valueOf(id));
       else {
         ConnectByIP(IP);
       }
       ownLightGroupBrightnessEntry rtn = this.signal.getLightGroupBrightness();
       if (rtn.getSucceed())
       {
         rtnmap.put("success", "ok");
         ArrayList<Map<String, String>> al = new ArrayList();
         for(int i=0;i<rtn.LightGroupBrightnessEntryItems.size();i++) {
        	 Map<String, String> m = new HashMap();
        	 m.put("BrightnessNo", String.valueOf(rtn.LightGroupBrightnessEntryItems.get(i).LightGroupBrightnessNo));
        	 m.put("BrightnessHour", String.valueOf(rtn.LightGroupBrightnessEntryItems.get(i).LightGroupBrightnessHour));
        	 m.put("BrightnessMinute", String.valueOf(rtn.LightGroupBrightnessEntryItems.get(i).LightGroupBrightnessMinute));
        	 m.put("BrightnessSecond", String.valueOf(rtn.LightGroupBrightnessEntryItems.get(i).LightGroupBrightnessSecond));
        	 m.put("BrightnessLevel", String.valueOf(rtn.LightGroupBrightnessEntryItems.get(i).LightGroupBrightnessLevel));
        	 al.add(m);
         }
         rtnmap.put("totals", al.size());
         rtnmap.put("rows", al);
       }
       else rtnmap.put("success", ""); 
     }
     catch (Exception e)
     {
       rtnmap.put("success", "");
     }
 
     this.resultObj = new JSONObject(rtnmap);
     setResultObj(this.resultObj);
 
     return "connect";
   }
 
   protected int parseIntTry(String value) {
	   int ret=0;
	   try {
		   ret = Integer.parseInt(value);
		   return ret;
	   }catch(NumberFormatException e) {
		   return ret;
	   }
   }
   public String WriteSignalLightlevel() throws Exception
   {
     Map rtnmap = new HashMap();
     try {
       int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
       //int level = Integer.valueOf(ServletActionContext.getRequest().getParameter("level")).intValue();
 
       String IP = "";
       if (ServletActionContext.getRequest().getParameter("IP") != null) {
         IP = ServletActionContext.getRequest().getParameter("IP").toString();
       }
       if (IP.equals(""))
         Connect(Integer.valueOf(id));
       else {
         ConnectByIP(IP);
       }
 
       ownLightGroupBrightnessEntry LightGroupBrightness = new ownLightGroupBrightnessEntry();
       
       // 获取数据
       this.resultObj = JSONObject.parseObject(getJsonObjects());
       System.out.println("WriteSignalLightlevel data 1 ="+this.resultObj.toString());
       // 解析数据
       Map map = new HashMap();
       for(Iterator iter=this.resultObj.keySet().iterator(); iter.hasNext();) {
    	   String key = (String)iter.next();
    	   map.put(key, this.resultObj.get(key));
       }
       // 取出亮度设置的数组
       JSONArray array = JSONArray.parseArray(map.get("birghtnessArray").toString());
       System.out.println("WriteSignalLightlevel data length = "+array.size());
       // 设置ownLightGroupBrightnessEntry
       for(Iterator iter=array.iterator(); iter.hasNext();) {
    	   JSONObject jsonObject = (JSONObject)iter.next();
    	   ownLightGroupBrightnessEntry.LightGroupBrightnessEntry item = LightGroupBrightness.NewItem();
    	   item.LightGroupBrightnessNo = parseIntTry(jsonObject.getString("BrightnessNo"));
    	   item.LightGroupBrightnessHour = parseIntTry(jsonObject.getString("BrightnessHour"));
    	   item.LightGroupBrightnessMinute = parseIntTry(jsonObject.getString("BrightnessMinute"));
    	   item.LightGroupBrightnessSecond = parseIntTry(jsonObject.getString("BrightnessSecond"));
    	   item.LightGroupBrightnessLevel = parseIntTry(jsonObject.getString("BrightnessLevel"));
    	   System.out.println("WriteSignalLightlevel itemdata ["+item.LightGroupBrightnessNo+
    			   ","+item.LightGroupBrightnessHour+
    			   ","+item.LightGroupBrightnessMinute+
    			   ","+item.LightGroupBrightnessSecond+
    			   ","+item.LightGroupBrightnessLevel+"]");
    	   LightGroupBrightness.LightGroupBrightnessEntryItems.add(item);
       }
       
       //LightGroupBrightness.NewItem().LightGroupBrightnessLevel = level;
       ownLightGroupBrightnessAnswer rtn = this.signal.setLightGroupBrightness(LightGroupBrightness);
       if (rtn.getSucceed())
         rtnmap.put("success", "ok");
       else
         rtnmap.put("success", "");
     }
     catch (Exception e) {
       rtnmap.put("success", "");
     }
 
     this.resultObj = new JSONObject(rtnmap);
     setResultObj(this.resultObj);
 
     return "connect";
   }
 
   public String ReadSignalPersonmode()
     throws Exception
   {
     Map rtnmap = new HashMap();
     try {
       int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
       Connect(Integer.valueOf(id));
       ownPedestrianCrossingEntry rtn = this.signal.getPedestrianCrossing();
       if (rtn.getSucceed())
       {
         rtnmap.put("personpassmode", rtn.IsActivate ? "1" : "0");
         rtnmap.put("success", "ok");
       } else {
         rtnmap.put("success", "");
       }
     } catch (Exception e) {
       rtnmap.put("success", "");
     }
 
     this.resultObj = new JSONObject(rtnmap);
     setResultObj(this.resultObj);
 
     return "connect";
   }
 
   public String WriteSignalPersonmode() throws Exception
   {
     Map rtnmap = new HashMap();
     try {
       int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
       String mode = ServletActionContext.getRequest().getParameter("mode");
       Connect(Integer.valueOf(id));
 
       ownPedestrianCrossingEntry PedestrianCrossing = new ownPedestrianCrossingEntry();
       PedestrianCrossing.IsActivate = (!mode.equals("0"));
       ownPedestrianCrossingAnswer rtn = this.signal.setPedestrianCrossing(PedestrianCrossing);
       if (rtn.getSucceed()) {
         rtnmap.put("success", "ok");
         WriteCommunicationLog(this.signal.getIP() + "设置信号机行人过街模块");
       }
       else {
         rtnmap.put("success", "");
       }
     } catch (Exception e) {
       rtnmap.put("success", "");
     }
 
     this.resultObj = new JSONObject(rtnmap);
     setResultObj(this.resultObj);
 
     return "connect";
   }
   @SuppressWarnings("unchecked")
   public String ReadVoltageCurrent() throws Exception
   {
	   Map rtnmaptotal = new HashMap();
	   try
	   {
		   //System.out.println("ReadVoltageCurrent 1111111111");
		   int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
		   String IP = "";
		   if (ServletActionContext.getRequest().getParameter("IP") != null) {IP = ServletActionContext.getRequest().getParameter("IP").toString();}
		   if (IP.equals(""))Connect(Integer.valueOf(id));
		   else {ConnectByIP(IP);}
		   //System.out.println("ReadVoltageCurrent 2222222222");
		   OwnVoltageCurrentMonitorEntry rtn = this.signal.getVoltageCurrentData();
		   ArrayList<Map<String, String>> altotal = new ArrayList();
		   //System.out.println("ReadVoltageCurrent 333333333333");
		   //if(rtn.getSucceed())
		   if(rtn.isSuccessful())
		   {
			   for(int i=0;i<4;i++)
			   {
				   //System.out.println("ReadVoltageCurrent -------------");
				   Map rtnmap = new HashMap();
				   ArrayList<Map<String, String>> al = new ArrayList();
				   for (int j = 0; j < 9; j++) // red vol, red cur, red power, yellow vol, yellow cur, yellow power, green vol, green cur, green power
				   {
					   Map m=new HashMap();
					   m.put("name", j+1);
					   m.put("chan01", rtn.getParamsStr(i, j, 0));  
					   m.put("chan02", rtn.getParamsStr(i, j, 1));  
					   m.put("chan03", rtn.getParamsStr(i, j, 2));  
					   m.put("chan04", rtn.getParamsStr(i, j, 3));  
					   m.put("chan05", rtn.getParamsStr(i, j, 4));  
					   m.put("chan06", rtn.getParamsStr(i, j, 5));  
					   m.put("chan07", rtn.getParamsStr(i, j, 6));  
					   m.put("chan08", rtn.getParamsStr(i, j, 7));
					   al.add(m);
				   }
				   rtnmap.put("total", al.size());
				   rtnmap.put("rows", al);
				   altotal.add(rtnmap);
				   //System.out.println("ReadVoltageCurrent =================");
			   }
			   rtnmaptotal.put("volAC", rtn.getVoltageAc());
			   rtnmaptotal.put("curAC", rtn.getCurrentAc());
			   rtnmaptotal.put("total", altotal.size());
			   rtnmaptotal.put("rows", altotal);
			   rtnmaptotal.put("success", "ok");
		   }
	   }
	   catch (Exception e) {
		   rtnmaptotal.put("success", "");
		   System.out.println("ReadVoltageCurrent Exception = "+e.toString());
	   }
	   this.resultObj = new JSONObject(rtnmaptotal);
	   setResultObj(this.resultObj);
	   return "connect";
   }
   public String ReadSignalCountdown() throws Exception
   {
	   Map rtnmap = new HashMap();
	   try 
	   {
		   int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
		   String IP = "";
		   if (ServletActionContext.getRequest().getParameter("IP") != null) {IP = ServletActionContext.getRequest().getParameter("IP").toString();}
		   if (IP.equals(""))Connect(Integer.valueOf(id));
		   else {ConnectByIP(IP);}
		   ownCountdownEntry rtn = this.signal.getCountdown();
		   if (rtn.getSucceed())
		   {
			   rtnmap.put("countdown", Integer.valueOf(rtn.CountdownNumber));
			   rtnmap.put("success", "ok");
		   } 
		   else 
		   {
			   rtnmap.put("success", "");
		   }
	   } 
	   catch (Exception e) {rtnmap.put("success", "");}
	   this.resultObj = new JSONObject(rtnmap);
	   setResultObj(this.resultObj);
	   return "connect";
   }
 
   public String ReadSignalVoltage() throws Exception
   {
     Map rtnmap = new HashMap();
     try {
       int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
       String IP = "";
       if (ServletActionContext.getRequest().getParameter("IP") != null) {
         IP = ServletActionContext.getRequest().getParameter("IP").toString();
       }
       if (IP.equals(""))
         Connect(Integer.valueOf(id));
       else {
         ConnectByIP(IP);
       }
       ownVoltageDetectionThresholdEntry rtn = this.signal.getVoltageDetectionThreshold();
       if (rtn.getSucceed())
       {
         rtnmap.put("value", Integer.valueOf(rtn.VoltageValue));
         rtnmap.put("success", "ok");
       } else {
         rtnmap.put("success", "");
       }
     } catch (Exception e) {
       rtnmap.put("success", "");
     }
 
     this.resultObj = new JSONObject(rtnmap);
     setResultObj(this.resultObj);
 
     return "connect";
   }
 
   public String WriteSignalVoltage() throws Exception
   {
     Map rtnmap = new HashMap();
     try {
       int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
       int value = Integer.valueOf(ServletActionContext.getRequest().getParameter("value")).intValue();
       Connect(Integer.valueOf(id));
 
       ownVoltageDetectionThresholdEntry VoltageDetectionThreshold = new ownVoltageDetectionThresholdEntry();
       VoltageDetectionThreshold.VoltageValue = value;
       ownVoltageDetectionThresholdAnswer rtn = this.signal.setVoltageDetectionThreshold(VoltageDetectionThreshold);
       if (rtn.getSucceed()) {
         rtnmap.put("success", "ok");
         WriteCommunicationLog(this.signal.getIP() + "设置电压检测阀值");
       }
       else {
         rtnmap.put("success", "");
       }
     } catch (Exception e) {
       rtnmap.put("success", "");
     }
 
     this.resultObj = new JSONObject(rtnmap);
     setResultObj(this.resultObj);
 
     return "connect";
   }
 
   public String degradeChkRead() throws Exception
   {
	   System.out.println("degradeChkRead");
     int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
     Connect(Integer.valueOf(id));
 
     Map rtnmap = new HashMap();
     ownDegradedModeConfigEntry rtn = this.signal.getDegradedModeConfig();
     if (rtn.getSucceed()) {
       rtnmap.put("mode", rtn._DegradedMode.getIndex());
       //rtnmap.put("timetype", rtn.CheckTimeType == ownCheckTimeEntry.ownCheckTimeType.GPS ? "gps" : "server");
       rtnmap.put("success", "ok");
     } else {
       rtnmap.put("success", "");
     }
 
     this.resultObj = new JSONObject(rtnmap);
     setResultObj(this.resultObj);
 
     return "connect";
   }
   public String WriteDegrade() throws Exception
   {
	   try
	   {
	     int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
	     int mode = Integer.valueOf(ServletActionContext.getRequest().getParameter("MODE")).intValue();
	     System.out.println("WriteDegrade");
	     Connect(Integer.valueOf(id));
	 
	     Map rtnmap = new HashMap();
	     ownDegradedModeConfigEntry rtnmode = new ownDegradedModeConfigEntry();
	     rtnmode._DegradedMode=ownDegradedModeConfigEntry.DegradedMode.IndexOf(mode);
	     ownDegradedModeConfigSetAnswer rtn = this.signal.setDegradedModeConfig(rtnmode);
	
	     if (rtn.getSucceed()) {
	       rtnmap.put("success", "ok");
	       WriteCommunicationLog(this.signal.getIP() + "设置信号机降级模式");
	     }
	     else {
	       rtnmap.put("success", "");
	     }
	 
	     this.resultObj = new JSONObject(rtnmap);
	     setResultObj(this.resultObj);
	   }
	   catch(Exception e)
	   {
		   System.out.println(e.toString());
	   }
     return "connect";
   }
   public String ReadSignalTime() throws Exception
   {
     int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
     Connect(Integer.valueOf(id));
 
     Map rtnmap = new HashMap();
     ownCheckTimeEntry rtn = this.signal.getCheckTime();
     if (rtn.getSucceed()) {
       rtnmap.put("Interval", Integer.valueOf(rtn.Interval));
       rtnmap.put("timetype", rtn.CheckTimeType == ownCheckTimeEntry.ownCheckTimeType.GPS ? "gps" : "server");
       rtnmap.put("success", "ok");
     } else {
       rtnmap.put("success", "");
     }
 
     this.resultObj = new JSONObject(rtnmap);
     setResultObj(this.resultObj);
 
     return "connect";
   }
   
   @SuppressWarnings("unchecked")
	public String ReadSignalTimeNew() throws Exception {
		
		Map rtnmap = new HashMap();	
		try{
			 int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
		     Connect(Integer.valueOf(id));
			
		     ownSignalTimeEntryNew rtn = signal.getSignalTimeNew();
			if (rtn.getSucceed()){	
				int month =rtn.month+1;
				String str = rtn.year+1900+"-"+month
				+"-"+rtn.day
				+" "+(rtn.hours<10?"0"+rtn.hours:rtn.hours)
				+":"+(rtn.minutes<10?"0"+rtn.minutes:rtn.minutes)
				+":"+(rtn.seconds<10?"0"+rtn.seconds:rtn.seconds);
				rtnmap.put("time",str);
				rtnmap.put("success", "ok");
			}else{
				rtnmap.put("success", "");
			}
		}catch(Exception e)
		{
			rtnmap.put("success", "");
		}						
	      
		resultObj=new JSONObject(rtnmap); 
		setResultObj(resultObj);
		System.out.println(resultObj);
		return "connect";
	}
 
   public String WriteSignalTime() throws Exception
   {
     int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
     int Interval = Integer.valueOf(ServletActionContext.getRequest().getParameter("Interval")).intValue();
     String Intervaltype = ServletActionContext.getRequest().getParameter("Intervaltype");
     Connect(Integer.valueOf(id));
 
     Map rtnmap = new HashMap();
 
     ownCheckTimeEntry CheckTime = new ownCheckTimeEntry();
     CheckTime.Interval = Interval;
     CheckTime.CheckTimeType = (Intervaltype.equals("gps") ? ownCheckTimeEntry.ownCheckTimeType.GPS : ownCheckTimeEntry.ownCheckTimeType.Server);
     ownCheckTimeAnswer rtn = this.signal.setCheckTime(CheckTime);
     if (rtn.getSucceed()) {
       rtnmap.put("success", "ok");
       WriteCommunicationLog(this.signal.getIP() + "设置信号机对时模式");
     }
     else {
       rtnmap.put("success", "");
     }
 
     this.resultObj = new JSONObject(rtnmap);
     setResultObj(this.resultObj);
 
     return "connect";
   }
   
   @SuppressWarnings("unchecked")
	public String WriteSignalTimeNew() throws Exception {
		
		Map rtnmap = new HashMap();
	    int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
		String timeval = ServletActionContext.getRequest().getParameter("Interval");
		Date dt = TimeHelper.stringToDate(timeval);  
		Calendar dar = Calendar.getInstance();
		dar.setTime(dt);
	    Connect(Integer.valueOf(id));
		
		ownSignalTimeEntryNew entry = new ownSignalTimeEntryNew();
		entry.year = dar.get(Calendar.YEAR)-1900;
		entry.month = dar.get(Calendar.MONTH);
		entry.day = dar.get(Calendar.DAY_OF_MONTH);
		entry.hours = dar.get(Calendar.HOUR_OF_DAY);
		entry.minutes = dar.get(Calendar.MINUTE);
		entry.seconds = dar.get(Calendar.SECOND);
		
		ownSignalTimeSetAnswerNew rtn = signal.setSignalTimeNew(entry);
		if (rtn.getSucceed()){		
			rtnmap.put("success", "ok");
		}else{
			rtnmap.put("success", "");
		}
		resultObj=new JSONObject(rtnmap); 
		setResultObj(resultObj); 
		return "connect";			     
	}
 
   public String WriteSignalCurrentTimeNew() throws Exception
   {
//	     Map rtnmap = new HashMap();
//	    int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
//
//                int diff=signalstatus.GetValidTimeDiff()*1000;
//                System.out.println("diff="+diff);
//		Date dt = new Date();  
//                long signaltime=dt.getTime()+diff;
//                dt.setTime(signaltime);
//		Calendar dar = Calendar.getInstance();
//		dar.setTime(dt);
//	    Connect(Integer.valueOf(id));
//		
//		ownSignalTimeEntryNew entry = new ownSignalTimeEntryNew();
//		entry.year = dar.get(Calendar.YEAR)-1900;
//		entry.month = dar.get(Calendar.MONTH);
//		entry.day = dar.get(Calendar.DAY_OF_MONTH);
//		entry.hours = dar.get(Calendar.HOUR_OF_DAY);
//		entry.minutes = dar.get(Calendar.MINUTE);
//		entry.seconds = dar.get(Calendar.SECOND);
//		
//		ownSignalTimeSetAnswerNew rtn = signal.setSignalTimeNew(entry);
//		if (rtn.getSucceed()){		
//			rtnmap.put("success", "ok");
//		}else{
//			rtnmap.put("success", "");
//		}
//		resultObj=new JSONObject(rtnmap); 
//		setResultObj(resultObj); 
		return "connect";	
   }
   
   public String GetGuardSwitch() throws Exception{
	   Map rtnmap = new HashMap();
	   int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
	   Connect(Integer.valueOf(id));
	   try {
		   ownGuardSwitchEntry entry = signal.getGuardSwitch();
		   if (entry.getSucceed()){
			   rtnmap.put("success", "ok");
			   rtnmap.put("guardswitch", entry.guardSwitch);
		   }
	   }catch(Exception e) {
		   rtnmap.put("success", "");
	   }
		resultObj=new JSONObject(rtnmap); 
		setResultObj(resultObj); 
		return "connect";		   
   }
   
   public String SetGuardSwitch() throws Exception{
	   Map rtnmap = new HashMap();
	   int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
	   int guardswitch = Integer.valueOf(ServletActionContext.getRequest().getParameter("guardswitch")).intValue();
	   ownGuardSwitchEntry entry = new ownGuardSwitchEntry();
	   entry.guardSwitch = guardswitch;
	   Connect(Integer.valueOf(id));
	   try {
		   ownGuardSwitchAnswer rtn = signal.setGuardSwitch(entry);
		   if (rtn.getSucceed()){
			   rtnmap.put("success", "ok");
			   //rtnmap.put("guardswitch", entry.guardSwitch);
		   }
	   }catch(Exception e) {
		   rtnmap.put("success", "");
	   }
		resultObj=new JSONObject(rtnmap); 
		setResultObj(resultObj); 
		return "connect";		   
   }
   
   public String WriteSignalPhase() throws Exception
   {
     Map rtnmap = new HashMap();
     try {
       int phaseno = Integer.valueOf(ServletActionContext.getRequest().getParameter("phaseno")).intValue();
 
       int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
 
       String IP = "";
       if (ServletActionContext.getRequest().getParameter("IP") != null) {
         IP = ServletActionContext.getRequest().getParameter("IP").toString();
       }
       if (IP.equals(""))
         Connect(Integer.valueOf(id));
       else {
         ConnectByIP(IP);
       }
 
       ownAssignationPhaseControlEntry e = new ownAssignationPhaseControlEntry();
       e.PresetPhaseNo = phaseno;
       e.StopAssignationPhaseControl = false;
 
       String light = "00000000";
 
       e.NorthLightGroup.setPassageStgatus(1, light.substring(0, 1).equals("1"));
       e.NorthLightGroup.setPassageStgatus(2, light.substring(1, 2).equals("1"));
       e.NorthLightGroup.setPassageStgatus(3, light.substring(2, 3).equals("1"));
       e.NorthLightGroup.setPassageStgatus(4, light.substring(3, 4).equals("1"));
       e.NorthLightGroup.setPassageStgatus(5, light.substring(4, 5).equals("1"));
       e.NorthLightGroup.setPassageStgatus(6, light.substring(5, 6).equals("1"));
 
       e.EastLightGroup.setPassageStgatus(1, light.substring(0, 1).equals("1"));
       e.EastLightGroup.setPassageStgatus(2, light.substring(1, 2).equals("1"));
       e.EastLightGroup.setPassageStgatus(3, light.substring(2, 3).equals("1"));
       e.EastLightGroup.setPassageStgatus(4, light.substring(3, 4).equals("1"));
       e.EastLightGroup.setPassageStgatus(5, light.substring(4, 5).equals("1"));
       e.EastLightGroup.setPassageStgatus(6, light.substring(5, 6).equals("1"));
 
       e.SouthLightGroup.setPassageStgatus(1, light.substring(0, 1).equals("1"));
       e.SouthLightGroup.setPassageStgatus(2, light.substring(1, 2).equals("1"));
       e.SouthLightGroup.setPassageStgatus(3, light.substring(2, 3).equals("1"));
       e.SouthLightGroup.setPassageStgatus(4, light.substring(3, 4).equals("1"));
       e.SouthLightGroup.setPassageStgatus(5, light.substring(4, 5).equals("1"));
       e.SouthLightGroup.setPassageStgatus(6, light.substring(5, 6).equals("1"));
 
       e.WestLightGroup.setPassageStgatus(1, light.substring(0, 1).equals("1"));
       e.WestLightGroup.setPassageStgatus(2, light.substring(1, 2).equals("1"));
       e.WestLightGroup.setPassageStgatus(3, light.substring(2, 3).equals("1"));
       e.WestLightGroup.setPassageStgatus(4, light.substring(3, 4).equals("1"));
       e.WestLightGroup.setPassageStgatus(5, light.substring(4, 5).equals("1"));
       e.WestLightGroup.setPassageStgatus(6, light.substring(5, 6).equals("1"));
 
       e.PhaseMaxExecutionTime = 0;
 
       ownAssignationPhaseControlAnswer rtn = this.signal.setAssignationPhaseControl(e);
       if (rtn.getSucceed()) {
         rtnmap.put("success", "ok");
         WriteCommunicationLog(this.signal.getIP() + "强制当前信号机执行相位" + String.valueOf(phaseno));
       } else {
         rtnmap.put("success", "");
       }
     } catch (Exception e) {
       rtnmap.put("success", "");
     }
 
     this.resultObj = new JSONObject(rtnmap);
     setResultObj(this.resultObj);
 
     return "connect";
   }
 
   public ownAssignationPhaseControlEntry getGuardDirection(int dir) {
	   ownAssignationPhaseControlEntry e = new ownAssignationPhaseControlEntry();
	   e.PresetPhaseNo = 0;
	   e.StopAssignationPhaseControl = false;
	   
       e.NorthLightGroup.setPassageStgatus(1, false);
       e.NorthLightGroup.setPassageStgatus(2, false);
       e.NorthLightGroup.setPassageStgatus(3, false);
       e.NorthLightGroup.setPassageStgatus(4, false);
       e.NorthLightGroup.setPassageStgatus(5, false);
       e.NorthLightGroup.setPassageStgatus(6, false);
       
       e.EastLightGroup.setPassageStgatus(1, false);
       e.EastLightGroup.setPassageStgatus(2, false);
       e.EastLightGroup.setPassageStgatus(3, false);
       e.EastLightGroup.setPassageStgatus(4, false);
       e.EastLightGroup.setPassageStgatus(5, false);
       e.EastLightGroup.setPassageStgatus(6, false);
       
       e.SouthLightGroup.setPassageStgatus(1, false);
       e.SouthLightGroup.setPassageStgatus(2, false);
       e.SouthLightGroup.setPassageStgatus(3, false);
       e.SouthLightGroup.setPassageStgatus(4, false);
       e.SouthLightGroup.setPassageStgatus(5, false);
       e.SouthLightGroup.setPassageStgatus(6, false);
       
       e.WestLightGroup.setPassageStgatus(1, false);
       e.WestLightGroup.setPassageStgatus(2, false);
       e.WestLightGroup.setPassageStgatus(3, false);
       e.WestLightGroup.setPassageStgatus(4, false);
       e.WestLightGroup.setPassageStgatus(5, false);
       e.WestLightGroup.setPassageStgatus(6, false);
       
       e.NorthLightGroup2.setPassageStgatus(1, false);
       e.NorthLightGroup2.setPassageStgatus(2, false);
       e.NorthLightGroup2.setPassageStgatus(3, false);
       e.NorthLightGroup2.setPassageStgatus(4, false);
       e.NorthLightGroup2.setPassageStgatus(5, false);
       e.NorthLightGroup2.setPassageStgatus(6, false);
       
       e.EastLightGroup2.setPassageStgatus(1, false);
       e.EastLightGroup2.setPassageStgatus(2, false);
       e.EastLightGroup2.setPassageStgatus(3, false);
       e.EastLightGroup2.setPassageStgatus(4, false);
       e.EastLightGroup2.setPassageStgatus(5, false);
       e.EastLightGroup2.setPassageStgatus(6, false);
       
       e.SouthLightGroup2.setPassageStgatus(1, false);
       e.SouthLightGroup2.setPassageStgatus(2, false);
       e.SouthLightGroup2.setPassageStgatus(3, false);
       e.SouthLightGroup2.setPassageStgatus(4, false);
       e.SouthLightGroup2.setPassageStgatus(5, false);
       e.SouthLightGroup2.setPassageStgatus(6, false);
       
       e.WestLightGroup2.setPassageStgatus(1, false);
       e.WestLightGroup2.setPassageStgatus(2, false);
       e.WestLightGroup2.setPassageStgatus(3, false);
       e.WestLightGroup2.setPassageStgatus(4, false);
       e.WestLightGroup2.setPassageStgatus(5, false);
       e.WestLightGroup2.setPassageStgatus(6, false);
       
       e.PhaseMaxExecutionTime = 0;
	   
       if(dir == 1) {
           e.NorthLightGroup.setPassageStgatus(1, true);	// go
           e.NorthLightGroup.setPassageStgatus(2, true);	// left
           e.NorthLightGroup.setPassageStgatus(3, true);	// right
           //e.NorthLightGroup.setPassageStgatus(4, false);	// person
           //e.NorthLightGroup.setPassageStgatus(5, false);	// bicycle
           //e.NorthLightGroup.setPassageStgatus(6, false);	// turnback
       }else if(dir == 4) {
           e.EastLightGroup.setPassageStgatus(1, true);	// go
           e.EastLightGroup.setPassageStgatus(2, true);	// left
           e.EastLightGroup.setPassageStgatus(3, true);	// right
           //e.NorthLightGroup.setPassageStgatus(4, false);	// person
           //e.NorthLightGroup.setPassageStgatus(5, false);	// bicycle
           //e.NorthLightGroup.setPassageStgatus(6, false);	// turnback
       }else if(dir == 7) {
           e.SouthLightGroup.setPassageStgatus(1, true);	// go
           e.SouthLightGroup.setPassageStgatus(2, true);	// left
           e.SouthLightGroup.setPassageStgatus(3, true);	// right
           //e.NorthLightGroup.setPassageStgatus(4, false);	// person
           //e.NorthLightGroup.setPassageStgatus(5, false);	// bicycle
           //e.NorthLightGroup.setPassageStgatus(6, false);	// turnback
       }else if(dir == 0x0A) {
           e.WestLightGroup.setPassageStgatus(1, true);	// go
           e.WestLightGroup.setPassageStgatus(2, true);	// left
           e.WestLightGroup.setPassageStgatus(3, true);	// right
           //e.NorthLightGroup.setPassageStgatus(4, false);	// person
           //e.NorthLightGroup.setPassageStgatus(5, false);	// bicycle
           //e.NorthLightGroup.setPassageStgatus(6, false);	// turnback
       }
       
       return e;
   }
   
   public String SetGuardByType(int type, int dir, int sigid) throws Exception{
//	   try {
//		   Connect(sigid);	   
//		   ownAssignationPhaseControlEntry e = null;
//		   String elight, wlight, slight, nlight;
//		   elight = "000000";
//		   wlight = "000000";
//		   slight = "000000";
//		   nlight = "000000";	   
//		   if(type == 1) {
//			   e = getGuardDirection(dir);
//			   if(dir==1) {
//				   nlight = "111000";
//			   }else if(dir==4) {
//				   elight = "111000";
//			   }else if(dir==7) {
//				   slight = "111000";
//			   }else if(dir==0x0A) {
//				   wlight = "111000";
//			   }
//		   }
//		   
//		   if(e == null) return "";
//		   ownAssignationPhaseControlAnswer rtn = this.signal.setAssignationPhaseControl(e);
//		   
//	       if (rtn.getSucceed()) {
//	    	   if(rtn.getSucceedResult()==1){
//	    		   //System.out.println();
//	           } else {
//	               //     rtnmap.put("success", "ok");
//	               signalstatus.setGuardStatusByIP(this.signal.getIP(), elight, wlight, slight, nlight, 0);
//	               WriteCommunicationLog(this.signal.getIP() + "强制当前信号机执行管制,通道配置如下" + nlight + elight + slight + wlight);
//	           }
//	       } else {
//	    	   System.out.println("Guard failed");
//	    	   //rtnmap.put("success", "");
//	       }
//	   }catch(Exception e) {
//		   System.out.println("SetGuardByType ,"+ e.toString());
//	   }
//   
	   return "";
   }
   
   public String WriteSignalPhaseChannel() throws Exception
   {
     Map rtnmap = new HashMap();
     try
     {
       int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
       //System.out.println("Guard Enter "+System.currentTimeMillis());
       String IP = "";
       if (ServletActionContext.getRequest().getParameter("IP") != null) 
       {
         IP = ServletActionContext.getRequest().getParameter("IP").toString();
       }
       if (IP.equals("")) Connect(Integer.valueOf(id));
       else 
       {
         ConnectByIP(IP);
       }
       //System.out.println("Guard Connect "+System.currentTimeMillis());
       String nlight = ServletActionContext.getRequest().getParameter("nlight").toString();
       String elight = ServletActionContext.getRequest().getParameter("elight").toString();
       String slight = ServletActionContext.getRequest().getParameter("slight").toString();
       String wlight = ServletActionContext.getRequest().getParameter("wlight").toString();
       int passcount = Integer.valueOf(ServletActionContext.getRequest().getParameter("passcount")).intValue();
 
       ownAssignationPhaseControlEntry e = new ownAssignationPhaseControlEntry();
       e.PresetPhaseNo = 0;
       e.StopAssignationPhaseControl = false;
 
       //List lightlist = new SignallightsService().FindBySingalId(Integer.valueOf(id));
       //String light = TranslatorDBToSignal(nlight, lightlist, "1");
       String light = TranslatorFmtToSignal(nlight, "1");
 
       e.NorthLightGroup.setPassageStgatus(1, light.substring(0, 1).equals("1"));
       e.NorthLightGroup.setPassageStgatus(2, light.substring(1, 2).equals("1"));
       e.NorthLightGroup.setPassageStgatus(3, light.substring(2, 3).equals("1"));
       e.NorthLightGroup.setPassageStgatus(4, light.substring(3, 4).equals("1"));
       e.NorthLightGroup.setPassageStgatus(5, light.substring(4, 5).equals("1"));
       e.NorthLightGroup.setPassageStgatus(6, light.substring(5, 6).equals("1"));
 
       //light = TranslatorDBToSignal(elight, lightlist, "4");
       light = TranslatorFmtToSignal(elight, "4");
 
       e.EastLightGroup.setPassageStgatus(1, light.substring(0, 1).equals("1"));
       e.EastLightGroup.setPassageStgatus(2, light.substring(1, 2).equals("1"));
       e.EastLightGroup.setPassageStgatus(3, light.substring(2, 3).equals("1"));
       e.EastLightGroup.setPassageStgatus(4, light.substring(3, 4).equals("1"));
       e.EastLightGroup.setPassageStgatus(5, light.substring(4, 5).equals("1"));
       e.EastLightGroup.setPassageStgatus(6, light.substring(5, 6).equals("1"));
 
       //light = TranslatorDBToSignal(slight, lightlist, "7");
       light = TranslatorFmtToSignal(slight, "7");
 
       e.SouthLightGroup.setPassageStgatus(1, light.substring(0, 1).equals("1"));
       e.SouthLightGroup.setPassageStgatus(2, light.substring(1, 2).equals("1"));
       e.SouthLightGroup.setPassageStgatus(3, light.substring(2, 3).equals("1"));
       e.SouthLightGroup.setPassageStgatus(4, light.substring(3, 4).equals("1"));
       e.SouthLightGroup.setPassageStgatus(5, light.substring(4, 5).equals("1"));
       e.SouthLightGroup.setPassageStgatus(6, light.substring(5, 6).equals("1"));
 
       //light = TranslatorDBToSignal(wlight, lightlist, "A");
       light = TranslatorFmtToSignal(wlight, "A");
 
       e.WestLightGroup.setPassageStgatus(1, light.substring(0, 1).equals("1"));
       e.WestLightGroup.setPassageStgatus(2, light.substring(1, 2).equals("1"));
       e.WestLightGroup.setPassageStgatus(3, light.substring(2, 3).equals("1"));
       e.WestLightGroup.setPassageStgatus(4, light.substring(3, 4).equals("1"));
       e.WestLightGroup.setPassageStgatus(5, light.substring(4, 5).equals("1"));
       e.WestLightGroup.setPassageStgatus(6, light.substring(5, 6).equals("1"));
       e.PhaseMaxExecutionTime = passcount;
       
       e.NorthLightGroup2.setPassageStgatus(1, false);
       e.NorthLightGroup2.setPassageStgatus(2, false);
       e.NorthLightGroup2.setPassageStgatus(3, false);
       e.NorthLightGroup2.setPassageStgatus(4, false);
       e.NorthLightGroup2.setPassageStgatus(5, false);
       e.NorthLightGroup2.setPassageStgatus(6, false);
       
       e.EastLightGroup2.setPassageStgatus(1, false);
       e.EastLightGroup2.setPassageStgatus(2, false);
       e.EastLightGroup2.setPassageStgatus(3, false);
       e.EastLightGroup2.setPassageStgatus(4, false);
       e.EastLightGroup2.setPassageStgatus(5, false);
       e.EastLightGroup2.setPassageStgatus(6, false);
       
       e.SouthLightGroup2.setPassageStgatus(1, false);
       e.SouthLightGroup2.setPassageStgatus(2, false);
       e.SouthLightGroup2.setPassageStgatus(3, false);
       e.SouthLightGroup2.setPassageStgatus(4, false);
       e.SouthLightGroup2.setPassageStgatus(5, false);
       e.SouthLightGroup2.setPassageStgatus(6, false);
       
       e.WestLightGroup2.setPassageStgatus(1, false);
       e.WestLightGroup2.setPassageStgatus(2, false);
       e.WestLightGroup2.setPassageStgatus(3, false);
       e.WestLightGroup2.setPassageStgatus(4, false);
       e.WestLightGroup2.setPassageStgatus(5, false);
       e.WestLightGroup2.setPassageStgatus(6, false);
       //System.out.println("Guard DataConv "+System.currentTimeMillis());
       ownAssignationPhaseControlAnswer rtn = this.signal.setAssignationPhaseControl(e);
       //System.out.println("Guard Exec "+System.currentTimeMillis());
       if (rtn.getSucceed()) {
               if(rtn.getSucceedResult()==1){
                       rtnmap.put("success", "no");
               } else {
                        rtnmap.put("success", "ok");
                        //signalstatus.setGuardStatusByIP(this.signal.getIP(), elight, wlight, slight, nlight, passcount);
                        WriteCommunicationLog(this.signal.getIP() + "强制当前信号机执行管制,通道配置如下" + nlight + elight + slight + wlight);
               }
       } else {
    	   System.out.println("Guard failed");
         rtnmap.put("success", "");
       }
     } catch (Exception e) {
    	 System.out.println("Guard Exception");
       rtnmap.put("success", "");
     }
 
     this.resultObj = new JSONObject(rtnmap);
     setResultObj(this.resultObj);
 
     return "connect";
   }
 
   public String CancelSignalPhase() throws Exception
   {
     Map rtnmap = new HashMap();
     try {
       int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
       String IP = "";
       if (ServletActionContext.getRequest().getParameter("IP") != null) {
         IP = ServletActionContext.getRequest().getParameter("IP").toString();
       }
       if (IP.equals(""))
         IP=Connect(Integer.valueOf(id));
       else {
         ConnectByIP(IP);
       }
 
       ownAssignationPhaseControlEntry AssignationPhaseControl = new ownAssignationPhaseControlEntry();
       AssignationPhaseControl.PresetPhaseNo = 0;
       AssignationPhaseControl.StopAssignationPhaseControl = true;
       ownAssignationPhaseControlAnswer rtn = this.signal.setAssignationPhaseControl(AssignationPhaseControl);
       if (rtn.getSucceed()) {

               //signalstatus.clearGuardStatusByIP(IP);
         rtnmap.put("success", "ok");
         WriteCommunicationLog(this.signal.getIP() + "将控制权交还给信号机");
       } else {
         rtnmap.put("success", "");
       }
     } catch (Exception e) {
       rtnmap.put("success", "");
     }
 
     this.resultObj = new JSONObject(rtnmap);
     setResultObj(this.resultObj);
 
     return "connect";
   }
 
   public String WriteSignalPhasechangetype() throws Exception
   {
     Map rtnmap = new HashMap();
     try {
       int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
       int keep = Integer.valueOf(ServletActionContext.getRequest().getParameter("keep")).intValue();
 
       String IP = "";
       if (ServletActionContext.getRequest().getParameter("IP") != null) {
         IP = ServletActionContext.getRequest().getParameter("IP").toString();
       }
       if (IP.equals(""))
         Connect(Integer.valueOf(id));
       else {
         ConnectByIP(IP);
       }
       ownInPhaseControlEntry InPhaseControl = new ownInPhaseControlEntry();
       InPhaseControl.StopInPhaseControl = (keep != 1);
 
       ownInPhaseControlAnswer rtn = this.signal.setInPhaseControl(InPhaseControl);
       if (rtn.getSucceed()) {
         rtnmap.put("success", "ok");
         WriteCommunicationLog(this.signal.getIP() + "中心控制，锁定当前相位");
//         if(keep==1)signalstatus.setCenterControlByIP(this.signal.getIP(), 4);
//         else signalstatus.setCenterControlByIP(this.signal.getIP(), 0);
       } else {
         rtnmap.put("success", "");
       }
     } catch (Exception e) {
       rtnmap.put("success", "");
     }
 
     this.resultObj = new JSONObject(rtnmap);
     setResultObj(this.resultObj);
 
     return "connect";
   }
 
   public String ReadSignalExpireday()
     throws Exception
   {
     int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
     Connect(Integer.valueOf(id));
 
     Map rtnmap = new HashMap();
     ownExpirationPeriodSetEntry rtn = this.signal.getExpirationPeriodSet();
     if (rtn.getSucceed()) {
       rtnmap.put("expireday", Integer.valueOf(rtn.DaysCount));
       rtnmap.put("success", "ok");
     } else {
       rtnmap.put("success", "");
     }
 
     this.resultObj = new JSONObject(rtnmap);
     setResultObj(this.resultObj);
 
     return "connect";
   }
 
   public String WriteSignalExpireday() throws Exception {
     int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
     int expireday = Integer.valueOf(ServletActionContext.getRequest().getParameter("expireday")).intValue();
     Connect(Integer.valueOf(id));
 
     Map rtnmap = new HashMap();
 
     ownExpirationPeriodSetEntry ExpirationPeriodSet = new ownExpirationPeriodSetEntry();
     ExpirationPeriodSet.DaysCount = expireday;
 
     ownExpirationPeriodSetAnswer rtn = this.signal.setExpirationPeriodSet(ExpirationPeriodSet);
     if (rtn.getSucceed())
       rtnmap.put("success", "ok");
     else {
       rtnmap.put("success", "");
     }
 
     this.resultObj = new JSONObject(rtnmap);
     setResultObj(this.resultObj);
 
     return "connect";
   }
 
   public String ReadSignalDebugMode() throws Exception
   {
     Map rtnmap = new HashMap();
     try {
       int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
       Connect(Integer.valueOf(id));
       ownDiagnosticDebugModeEntry rtn = this.signal.getDiagnosticDebugModeEntry();
       if (rtn.getSucceed())
       {
         String debugmode = rtn.DiagnosticDebugMode == ownDiagnosticDebugModeEntry.DebugMode.Close ? "0" : "1";
         debugmode = rtn.DiagnosticDebugMode == ownDiagnosticDebugModeEntry.DebugMode.Open ? "1" : debugmode;
         debugmode = rtn.DiagnosticDebugMode == ownDiagnosticDebugModeEntry.DebugMode.Debug ? "2" : debugmode;
         rtnmap.put("debugmode", debugmode);
         rtnmap.put("lightTroubleDetect", rtn.lightTroubleDet==1?"on":"off");
         rtnmap.put("greenCrashDetect", rtn.greenCrashDet==1?"on":"off");
         rtnmap.put("redOffDetect", rtn.redOffDet==1?"on":"off");
         rtnmap.put("redGreenSametimeDetect", rtn.redGreenSametimeDet==1?"on":"off");
         rtnmap.put("success", "ok");
       } else {
         rtnmap.put("success", "");
       }
     } catch (Exception e) {
       rtnmap.put("success", "");
     }
     this.resultObj = new JSONObject(rtnmap);
     setResultObj(this.resultObj);
 
     return "connect";
   }
 
   public String WriteSignalDebugMode() throws Exception {
     Map rtnmap = new HashMap();
     try {
       int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
       String mode = ServletActionContext.getRequest().getParameter("debugmode");
       String lightTroubleDetect = ServletActionContext.getRequest().getParameter("lightTroubleDetect");
       String greenCrashDetect = ServletActionContext.getRequest().getParameter("greenCrashDetect");
       String redOffDetect = ServletActionContext.getRequest().getParameter("redOffDetect");
       String redGreenSametimeDetect = ServletActionContext.getRequest().getParameter("redGreenSametimeDetect");
       Connect(Integer.valueOf(id));
 
       ownDiagnosticDebugModeEntry DiagnosticDebugModeEntry = new ownDiagnosticDebugModeEntry();
       byte mode_set = 0x00;
       if(lightTroubleDetect.equals("0")==false)mode_set |= 0x01;
       if(greenCrashDetect.equals("0")==false)mode_set |= 0x02;
       if(redOffDetect.equals("0")==false)mode_set |= 0x04;
       if(redGreenSametimeDetect.equals("0")==false)mode_set |= 0x08;
       DiagnosticDebugModeEntry.detbyte = mode_set;	//(byte)Integer.parseInt(mode);
       ownDiagnosticDebugModeEntry.DebugMode debugmode = mode.equals("0") ? ownDiagnosticDebugModeEntry.DebugMode.Close : ownDiagnosticDebugModeEntry.DebugMode.Close;
       debugmode = mode.equals("1") ? ownDiagnosticDebugModeEntry.DebugMode.Open : debugmode;
       debugmode = mode.equals("2") ? ownDiagnosticDebugModeEntry.DebugMode.Debug : debugmode;
       DiagnosticDebugModeEntry.DiagnosticDebugMode = debugmode;
 
       ownDiagnosticDebugModeSetAnswer rtn = this.signal.setDiagnosticDebugModeSetAnswer(DiagnosticDebugModeEntry);
       if (rtn.getSucceed())
         rtnmap.put("success", "ok");
       else
         rtnmap.put("success", "");
     }
     catch (Exception e) {
       rtnmap.put("success", "");
     }
     this.resultObj = new JSONObject(rtnmap);
     setResultObj(this.resultObj);
 
     return "connect";
   }
 
   public String ReadSignalPersonLightCheck() throws Exception
   {
     Map rtnmap = new HashMap();
     try {
       int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
       Connect(Integer.valueOf(id));
       ownPedestrianLightsEntry rtn = this.signal.getPedestrianLights();
       if (rtn.getSucceed())
       {
         rtnmap.put("success", "ok");
       }
       else rtnmap.put("success", ""); 
     }
     catch (Exception e)
     {
       rtnmap.put("success", "");
     }
     this.resultObj = new JSONObject(rtnmap);
     setResultObj(this.resultObj);
 
     return "connect";
   }
 
   public String WriteSignalPersonLightCheck() throws Exception {
     Map rtnmap = new HashMap();
     try {
       int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
       String mode = ServletActionContext.getRequest().getParameter("checkmode");
       Connect(Integer.valueOf(id));
 
       ownPedestrianLightsEntry PedestrianLightsEntry = new ownPedestrianLightsEntry();
 
       ownPedestrianLightsSetAnswer rtn = this.signal.setPedestrianLights(PedestrianLightsEntry);
       if (rtn.getSucceed())
         rtnmap.put("success", "ok");
       else
         rtnmap.put("success", "");
     }
     catch (Exception e) {
       rtnmap.put("success", "");
     }
 
     this.resultObj = new JSONObject(rtnmap);
     setResultObj(this.resultObj);
 
     return "connect";
   }
 
   public String ReadSignalIPandPort() throws Exception
   {
     Map rtnmap = new HashMap();
     try {
       String IP = "";
       int port = 0;
       if(ServletActionContext.getRequest().getParameter("port")!=null) {
    	   port = Integer.parseInt(ServletActionContext.getRequest().getParameter("port").toString());
       }
       if (ServletActionContext.getRequest().getParameter("IP") != null)
         IP = ServletActionContext.getRequest().getParameter("IP").toString();
       int id = 0;
       if (ServletActionContext.getRequest().getParameter("SIGID") != null) {
         id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
       }

       if (IP.equals(""))
         Connect(Integer.valueOf(id));
       else {
           if(port == 8126) {
        	   ConnectSignal(IP, port);
           }else {
        	   ConnectByIP(IP);
           }
       }
       
       ownIPAddressAndPortEntry rtn = this.signal.getIPAddressAndPort();
       if (rtn.getSucceed()) {
         rtnmap.put("ip1", rtn.SignalIPAddress);
         rtnmap.put("mac1", rtn.SignalMACAddress);
         rtnmap.put("ip2", rtn.SignalIPAddress2);
         rtnmap.put("mac2", rtn.SignalMACAddress2);
         rtnmap.put("mask", rtn.SignalSubnetMask);
         rtnmap.put("gateway", rtn.SignalGateway);
         rtnmap.put("portno", Integer.valueOf(rtn.SignalPort));
 
         rtnmap.put("serverip", rtn.CenterIPAddress);
         rtnmap.put("serverportno", Integer.valueOf(rtn.CenterPort));
 
         rtnmap.put("nip", rtn.NorthIPAddress);
         rtnmap.put("eip", rtn.EastIPAddress);
         rtnmap.put("sip", rtn.SorthIPAddress);
         rtnmap.put("wip", rtn.WestIPAddress);
 
         rtnmap.put("success", "ok");
       } else {
         rtnmap.put("success", "");
       }
     } catch (Exception e) {
       rtnmap.put("success", "");
     }
 
     this.resultObj = new JSONObject(rtnmap);
     setResultObj(this.resultObj);
 
     return "connect";
   }
 
   public String WriteSignalIPandPort()
     throws Exception
   {
     Map rtnmap = new HashMap();
     try {
       int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
 
       Connect(Integer.valueOf(id));
 
       this.resultObj = JSONObject.parseObject(getJsonObjects());
       Map map = new HashMap();
       for (Iterator iter = this.resultObj.keySet().iterator(); iter.hasNext(); ) {
         String key = (String)iter.next();
         map.put(key, this.resultObj.get(key));
       }
 
       ownIPAddressAndPortEntry IPAddressAndPortEntry = this.signal.getIPAddressAndPort();
       if (IPAddressAndPortEntry.getSucceed())
       {
         IPAddressAndPortEntry.SignalIPAddress = map.get("ip").toString();
         IPAddressAndPortEntry.SignalPort = Integer.valueOf(map.get("portno").toString()).intValue();
         IPAddressAndPortEntry.SignalMACAddress=map.get("mac").toString();
         IPAddressAndPortEntry.CenterIPAddress = map.get("serverip").toString();
         IPAddressAndPortEntry.CenterPort = Integer.valueOf(map.get("serverportno").toString()).intValue();
         Thread.sleep(100L);
         ownIPAddressAndPortSetAnswer rtn = this.signal.setIPAddressAndPort(IPAddressAndPortEntry);
         if (rtn.getSucceed()) {
           rtnmap.put("success", "ok");
           WriteCommunicationLog(this.signal.getIP() + "设置路口信号机的IP及与中心通讯设置");
         } else {
           rtnmap.put("success", "");
         }
       } else {
         rtnmap.put("success", "");
       }
     }
     catch (Exception e) {
       rtnmap.put("success", "");
     }
 
     this.resultObj = new JSONObject(rtnmap);
     setResultObj(this.resultObj);
 
     return "connect";
   }
 
   public String WriteSignalIPPort() throws Exception
   {
     Map rtnmap = new HashMap();
     try {
       String IP = "";
       int port = 0;
       if(ServletActionContext.getRequest().getParameter("port")!=null) {
    	   port = Integer.parseInt(ServletActionContext.getRequest().getParameter("port").toString());
       }
       if (ServletActionContext.getRequest().getParameter("IP") != null)
         IP = ServletActionContext.getRequest().getParameter("IP").toString();
       int id = 0;
       if (ServletActionContext.getRequest().getParameter("SIGID") != null) {
         id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
       }

       if (IP.equals(""))
           Connect(Integer.valueOf(id));
       else {
         if(port == 8126) {
      	   ConnectSignal(IP, port);
         }else {
      	   ConnectByIP(IP);
         }
       }
       this.resultObj = JSONObject.parseObject(getJsonObjects());
       Map map = new HashMap();
       for (Iterator iter = this.resultObj.keySet().iterator(); iter.hasNext(); ) {
         String key = (String)iter.next();
         map.put(key, this.resultObj.get(key));
       }
 
       ownIPAddressAndPortEntry IPAddressAndPortEntry = new ownIPAddressAndPortEntry();
 
       IPAddressAndPortEntry.SignalIPAddress = map.get("ip").toString();
       IPAddressAndPortEntry.SignalSubnetMask = map.get("mask").toString();
       IPAddressAndPortEntry.SignalGateway = map.get("gateway").toString();
       if(port == 8126) {
    	   IPAddressAndPortEntry.SignalPort = 1111;
       }else {
    	   IPAddressAndPortEntry.SignalPort = Integer.valueOf(map.get("portno").toString()).intValue();
       }
 
       IPAddressAndPortEntry.CenterIPAddress = map.get("serverip").toString();
       IPAddressAndPortEntry.CenterPort = Integer.valueOf(map.get("serverportno").toString()).intValue();
 
       IPAddressAndPortEntry.NorthIPAddress = map.get("nip").toString();
       IPAddressAndPortEntry.EastIPAddress = map.get("eip").toString();
       IPAddressAndPortEntry.SorthIPAddress = map.get("sip").toString();
       IPAddressAndPortEntry.WestIPAddress = map.get("wip").toString();
 
       ownIPAddressAndPortSetAnswer rtn = this.signal.setIPAddressAndPort(IPAddressAndPortEntry);
       if (rtn.getSucceed()) {
         rtnmap.put("success", "ok");
         WriteCommunicationLog(this.signal.getIP() + "设置路口信号机的IP");
       } else {
         rtnmap.put("success", "");
       }
     }
     catch (Exception e) {
       rtnmap.put("success", "");
     }
 
     this.resultObj = new JSONObject(rtnmap);
     setResultObj(this.resultObj);
 
     return "connect";
   }
 
   public String WriteSignalResetmode()
     throws Exception
   {
     Map rtnmap = new HashMap();
     try {
       int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
       String mode = ServletActionContext.getRequest().getParameter("resetmode");
       Connect(Integer.valueOf(id));
 
       ownRestartNewsEntry RestartNewsEntry = new ownRestartNewsEntry();
       RestartNewsEntry.RestartNewsMode = (mode.equals("1") ? ownRestartNewsEntry.RestartMode.SoftReboot : ownRestartNewsEntry.RestartMode.HardReboot);
 
       ownRestartNewsSetAnswer rtn = this.signal.setRestartNews(RestartNewsEntry);
       if (rtn.getSucceed()) {
         rtnmap.put("success", "ok");
         WriteCommunicationLog(this.signal.getIP() + "远程重启信号机");
         //signalstatus.setCenterControlByIP(this.signal.getIP(), 0);
       } else {
         rtnmap.put("success", "");
       }
     }
     catch (Exception e) {
       rtnmap.put("success", "");
     }
 
     this.resultObj = new JSONObject(rtnmap);
     setResultObj(this.resultObj);
 
     return "connect";
   }
 
   public String ReadSignalCurrentTime()
     throws Exception
   {
     Map rtnmap = new HashMap();
     try {
       int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
 
       String IP = "";
       if (ServletActionContext.getRequest().getParameter("IP") != null) {
         IP = ServletActionContext.getRequest().getParameter("IP").toString();
       }
       if (IP.equals(""))
         Connect(Integer.valueOf(id));
       else {
         ConnectByIP(IP);
       }
       ownSignalTimeEntry rtn = this.signal.getSignalTime();
 
       if (rtn.getSucceed())
       {
         SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
         String str = format.format(TimeHelper.SignalDateEx(rtn.TimeIntervalInSeconds));
 
         rtnmap.put("time", str);
 
         rtnmap.put("success", "ok");
       } else {
         rtnmap.put("success", "");
       }
     }
     catch (Exception e) {
       rtnmap.put("success", "");
     }
 
     this.resultObj = new JSONObject(rtnmap);
     setResultObj(this.resultObj);
 
     return "connect";
   }
 
   public String WriteSignalCurrentTime() throws Exception
   {
     Map rtnmap = new HashMap();
     try {
       int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
 
       Date date = new Date();
       int Interval = (int)TimeHelper.SignalDateInterval(date);
 
       String IP = "";
       if (ServletActionContext.getRequest().getParameter("IP") != null) {
         IP = ServletActionContext.getRequest().getParameter("IP").toString();
       }
       if (IP.equals(""))
         Connect(Integer.valueOf(id));
       else {
         ConnectByIP(IP);
       }
       ownSignalTimeSetAnswer rtn = this.signal.setSignalTime(Interval);
       if (rtn.getSucceed()) {
         rtnmap.put("success", "ok");
         WriteCommunicationLog(this.signal.getIP() + "中心对时");
       } else {
         rtnmap.put("success", "");
       }
     }
     catch (Exception e) {
       rtnmap.put("success", "");
     }
 
     this.resultObj = new JSONObject(rtnmap);
     setResultObj(this.resultObj);
 
     return "connect";
   }
 
   // 读通讯端口
   public String readCommunicationPort() throws Exception{
	   Map rtnmap = new HashMap();
	   try {
		   int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
		   
		   String IP="";
		   if(ServletActionContext.getRequest().getParameter("IP")!=null) {
			   IP = ServletActionContext.getRequest().getParameter("IP").toString();
		   }
		   if(IP.equals("")) Connect(Integer.valueOf(id));
		   else ConnectByIP(IP);
		   
		   ownCommunicationPortSettingsEntry rtn = this.signal.getCommunicationPortSettings();
		   
		   ArrayList<Map<String, Object>> al = new ArrayList<>();
		   
		   for(int i=0;i<rtn.SerialPortsSettings.length;i++) {
			   if(rtn.SerialPortsSettings[i]!=null) {
				   Map itemMap = new HashMap();
				   itemMap.put("baudrate",rtn.SerialPortsSettings[i].BaudRate);
				   itemMap.put("databit", rtn.SerialPortsSettings[i].DataBits);
				   itemMap.put("stopbit", rtn.SerialPortsSettings[i].StopBits);
				   itemMap.put("paritybit", rtn.SerialPortsSettings[i].ParityBits);
				   al.add(itemMap);
			   }else {
				   Map itemMap = new HashMap();
				   itemMap.put("baudrate",0);
				   itemMap.put("databit", 8);
				   itemMap.put("stopbit", 1);
				   itemMap.put("paritybit", 0);
				   al.add(itemMap);
			   }
		   }
		   rtnmap.put("rows", al);
		   
		   if(rtn.getSucceed()) {
			   rtnmap.put("success", "ok");
		   }else {
			   rtnmap.put("success", "");
		   }
	   }catch(Exception e) {
		   rtnmap.put("success", "");
	   }
	   this.resultObj = new JSONObject(rtnmap);
	   setResultObj(this.resultObj);
	 
	   return "connect";
   }
   // 写通讯端口
   public String writeCommunicationPort() throws Exception{
	   int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
	   Connect(Integer.valueOf(id));
	   Map rtnmap = new HashMap();
	   try {
		   this.resultObj = JSONObject.parseObject(getJsonObjects());
		   Map<String, Object> map = new HashMap();
		   for(Iterator iter = this.resultObj.keySet().iterator(); iter.hasNext();) {
			   String key = (String)iter.next();
			   map.put(key, this.resultObj.get(key));
		   }
		   
		   JSONArray array = JSONArray.parseArray(map.get("rows").toString());
		   ownCommunicationPortSettingsEntry entry = new ownCommunicationPortSettingsEntry();
		   
		   for(Iterator iter = array.iterator(); iter.hasNext();) {
			   JSONObject jsonObject = (JSONObject)iter.next();
			   int index = jsonObject.getInteger("index");
			   int baudrate = jsonObject.getInteger("baudrate");
			   int databit = jsonObject.getInteger("databit");
			   int stopbit = jsonObject.getInteger("stopbit");
			   int paritybit = jsonObject.getInteger("paritybit");
			   if(index>=0 && index<6) {
				   entry.NewSerialPortSettings(index);
				   entry.SerialPortsSettings[index].BaudRate = baudrate;
				   entry.SerialPortsSettings[index].DataBits = databit;
				   entry.SerialPortsSettings[index].StopBits = stopbit;
				   entry.SerialPortsSettings[index].ParityBits = paritybit;
			   }
		   }
		   ownCommunicationPortSettingsSetAnswer rtn = this.signal.setCommunicationPortSettings(entry);
		   if(rtn.getSucceed()) {
			   rtnmap.put("success", "ok");
		   }else {
			   rtnmap.put("success", "");
		   }
	   }catch(Exception e) {
		   rtnmap.put("success", "");
	   }
	   this.resultObj = new JSONObject(rtnmap);
	   setResultObj(this.resultObj);
	   return "connect";
   }
   
   
   public String ReadSignalSchemeSet()
     throws Exception
   {
			/* 8943 */Map rtnmap = new HashMap();
			try {
				int id = Integer.valueOf(ServletActionContext.getRequest()
						.getParameter("SIGID"));
				Connect(id);
				ownCurrentConfigurationCommand[] QueryCommand = new ownCurrentConfigurationCommand[] {
						ownCurrentConfigurationCommand.TimingSchemeCount,
						ownCurrentConfigurationCommand.SensingSchemeCount,
						ownCurrentConfigurationCommand.LineCoordinationSchemeCount,
						ownCurrentConfigurationCommand.RegionalCoordinationSchemeCount,
						ownCurrentConfigurationCommand.PresetGreenLigthPhaseSchemeCount };
	
				ownCurrentConfigurationEntry rtn = signal
						.getCurrentConfiguration(QueryCommand);
				if (rtn.getSucceed()) {
	
					rtnmap.put("TimingSchemeCount", rtn.TimingSchemeCount);
					rtnmap.put("SensingSchemeCount", rtn.SensingSchemeCount);
					rtnmap.put("LineCoordinationSchemeCount",
							rtn.LineCoordinationSchemeCount);
					rtnmap.put("RegionalCoordinationSchemeCount",
							rtn.RegionalCoordinationSchemeCount);
					rtnmap.put("PresetGreenLigthPhaseSchemeCount",
							rtn.PresetGreenLigthPhaseSchemeCount);
	
					rtnmap.put("success", "ok");
				} else {
					rtnmap.put("success", "");
				}
			} catch (Exception e) {
				rtnmap.put("success", "");
			}
	
			resultObj = new JSONObject(rtnmap);
			setResultObj(resultObj);
	
			// core.Close();
			return "connect";
   }
 
   public String WriteSignalHandcontrol() throws Exception
   {
     Map rtnmap = new HashMap();
     try {
       int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
       int mode = Integer.valueOf(ServletActionContext.getRequest().getParameter("controlmode")).intValue();
       int closemode = Integer.valueOf(ServletActionContext.getRequest().getParameter("close")).intValue();
 
       String IP = "";
       if (ServletActionContext.getRequest().getParameter("IP") != null) {
         IP = ServletActionContext.getRequest().getParameter("IP").toString();
       }
       if (IP.equals(""))
         Connect(Integer.valueOf(id));
       else {
         ConnectByIP(IP);
       }
       ownCenterManualControlSetEntry CenterManualControl = new ownCenterManualControlSetEntry();
 
       ownCenterManualControlSetEntry.ownCenterManualControlInstruction controlmode = mode == 1 ? ownCenterManualControlSetEntry.ownCenterManualControlInstruction.Red : ownCenterManualControlSetEntry.ownCenterManualControlInstruction.Close;
       controlmode = mode == 2 ? ownCenterManualControlSetEntry.ownCenterManualControlInstruction.YellowFlash : controlmode;
       controlmode = mode == 4 ? ownCenterManualControlSetEntry.ownCenterManualControlInstruction.Manual : controlmode;
       controlmode = mode == 8 ? ownCenterManualControlSetEntry.ownCenterManualControlInstruction.Step : controlmode;
       controlmode = mode == 12 ? ownCenterManualControlSetEntry.ownCenterManualControlInstruction.TrueStep : controlmode;
       controlmode = mode == 16 ? ownCenterManualControlSetEntry.ownCenterManualControlInstruction.Close : controlmode;
       CenterManualControl.Instruction = controlmode;
       CenterManualControl.StopCenterManualControl = (closemode == 1);
       System.out.println("准备控制");
       ownCenterManualControlSetAnswer rtn = this.signal.setCenterManualControlSet(CenterManualControl);
       System.out.println("获得结果");
       if (rtn.getSucceed()) {
    	   System.out.println("处理结果-成功");
               if(rtn.getSucceedResult()==1){
                       rtnmap.put("success", "no");
                      // if(closemode==1)signalstatus.setCenterControlByIP(this.signal.getIP(), 0);
               }else{
                rtnmap.put("success", "ok");
                if (mode == 1)
                  WriteCommunicationLog(this.signal.getIP() + "中心远程控制信号机，全红控制");
                else if (mode == 2)
                  WriteCommunicationLog(this.signal.getIP() + "中心远程控制信号机，黄闪控制");
                else if (mode == 4)
                  WriteCommunicationLog(this.signal.getIP() + "中心远程控制信号机");
                else if (mode == 8)
                  WriteCommunicationLog(this.signal.getIP() + "中心远程控制信号机");
                else if (mode == 12)
                  WriteCommunicationLog(this.signal.getIP() + "中心远程控制信号机");
                else if (mode == 16){
                        if(closemode==1)WriteCommunicationLog(this.signal.getIP() + "退出中心远程控制");
                        else WriteCommunicationLog(this.signal.getIP() + "中心远程控制信号机，灭灯控制");
                }
                  
                if(mode==16&&closemode==1) {
                	mode=0;
                	//signalstatus.clearGuardStatusByIP(this.signal.getIP());
                }
              //  signalstatus.setCenterControlByIP(this.signal.getIP(), mode);
                
                //signalstatus.setCenterControlByIP(IP, 0);
               }
       }
       else {
    	   System.out.println("处理结果-失败");
         rtnmap.put("success", "");
       }
     } catch (Exception e) {
    	 System.out.println("处理结果-异常");
       rtnmap.put("success", "");
     }
 
     this.resultObj = new JSONObject(rtnmap);
     setResultObj(this.resultObj);
 
     return "connect";
   }
   public String ReadSignalCurrentInfo() throws Exception
   {
     Map rtnmap = new HashMap();
     try {
       int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
       int mode = Integer.valueOf(ServletActionContext.getRequest().getParameter("mode")).intValue();
       String IP = "";
       //if (ServletActionContext.getRequest().getParameter("IP") != null) {
       //  IP = ServletActionContext.getRequest().getParameter("IP").toString();
       //}
       //System.out.printf("IP:%s\r\n", IP);
       if (IP.equals(""))
         Connect(Integer.valueOf(id));
       else {
    	 //System.out.printf("IP2:%s\r\n", IP);
         ConnectByIP(IP);
       }
       ownCurrentControlSchemeEntry rtn = this.signal.getCurrentControlScheme();
       if (rtn.getSucceed()) {
    	//System.out.printf("Daily:%d\r\n", rtn.DailyPlanNo);
    	if(Integer.valueOf(rtn.DailyPlanNo)==0)
    	{	
    		 rtnmap.put("dayplanno", "--");
             rtnmap.put("schemeno","--");
             rtnmap.put("phaseno", "--");
             rtnmap.put("modeno", "--");
             rtnmap.put("phasenums", "--");
             rtnmap.put("dayplannums", "--");
             rtnmap.put("schedulemode", "--");
             rtnmap.put("dayplancur", "--");
             rtnmap.put("prior", "--");
    	}else
    	{
    		 rtnmap.put("dayplanno", Integer.valueOf(rtn.DailyPlanNo));
             rtnmap.put("schemeno", Integer.valueOf(rtn.CurrentSchemeNo));
             rtnmap.put("phaseno", Integer.valueOf(rtn.CurrentPhaseNo));
             rtnmap.put("modeno", Integer.valueOf(rtn.CurrentControlMode.getIndex()));	
             rtnmap.put("phasenums", Integer.valueOf(rtn.PhaseNums));
             rtnmap.put("dayplannums", Integer.valueOf(rtn.DayPlanNums));
             rtnmap.put("schedulemode", Integer.valueOf(rtn.SchemduleMode));
             rtnmap.put("dayplancur", Integer.valueOf(rtn.DayPlanCur));
             rtnmap.put("prior", Integer.valueOf(rtn.CurrentControlPrioity.getIndex()));
    	}
     	 //System.out.printf("Priority:%d\r\n", rtn.CurrentControlMode.getPriority());
         if (rtn.CurrentControlMode.getPriority() == 1)
         {
        	 int curMode = rtn.CurrentControlMode.getIndex();
        	 int schemeidBeginIndex = 0;
        	 if(curMode == 6) schemeidBeginIndex = getSchemeIdStartIndex2(id, 8);		// 灭灯
        	 else if(curMode == 7) schemeidBeginIndex = getSchemeIdStartIndex2(id, 9);	// 黄闪
        	 else if(curMode == 8) schemeidBeginIndex = getSchemeIdStartIndex2(id, 0);	// 全红
        	 else if(curMode == 9) schemeidBeginIndex = getSchemeIdStartIndex2(id, 6);	// 区域协调
        	 else schemeidBeginIndex = getSchemeIdStartIndex2(id, curMode);
        	 rtnmap.put("schemeidFrom", schemeidBeginIndex);
           switch (rtn.CurrentControlMode.getIndex()) { case 0:
             rtnmap.put("mode", "退出"); break;
           case 1:
             rtnmap.put("mode", "定时"); break;
           case 2:
             rtnmap.put("mode", "感应"); break;
           case 3:
             rtnmap.put("mode", "绿波带"); break;
           case 4:
             rtnmap.put("mode", "区域协调"); break;
           case 5:
             rtnmap.put("mode", "自适应"); break;
           case 6:
             rtnmap.put("mode", "灭灯"); break;
           case 7:
             rtnmap.put("mode", "黄闪控制"); break;
           case 8:
             rtnmap.put("mode", "全红控制"); break;
           case 9:
             rtnmap.put("mode", "线协调感应"); break;
           default:
             rtnmap.put("mode", ""); break; }
         }
         else if (rtn.CurrentControlMode.getPriority() == 2)
           rtnmap.put("mode", "本地控制");
         else if (rtn.CurrentControlMode.getPriority() == 3)
           rtnmap.put("mode", "中心控制");
         else if (rtn.CurrentControlMode.getPriority() == 4) 
         {
           rtnmap.put("mode", "优先信号");
         }

         ownControlSchemeConfigurationEntry.ownControlSchemeControlMode QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.IndexOf(0);
         //System.out.printf("QueryMode:%d\r\n", rtn.CurrentControlMode.getIndex());
         switch (rtn.CurrentControlMode.getIndex()) { 
         case 1:
           QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.IndexOf(1); break;
         case 2:
           QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.IndexOf(2); break;
         case 3:
           QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.IndexOf(3); break;
         case 4:
           QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.IndexOf(4); break;
         case 5:
           QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.IndexOf(5); break;
         case 9:
           QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.IndexOf(6);
         case 6:
         case 7:
         case 8: 
        	 } 
         if(mode==1)
         {
	         ownControlSchemeConfigurationEntry rtn2 = this.signal.getControlSchemeConfiguration(QueryMode, rtn.CurrentSchemeNo);
	         Map mp = new HashMap();
	         if (rtn2.getSucceed()) 
	         {
	           //ownControlSchemeConfigurationEntry.ownPhaseConfiguration model = (ownControlSchemeConfigurationEntry.ownPhaseConfiguration)rtn2.PhaseConfigurations.get(rtn.CurrentPhaseNo - 1);
	           mp.put("PhaseGreenTime", JSONArray.parseArray(JSON.toJSONString(rtn2.getGreenTimeArray())).toString());
	           mp.put("GreenFlashTime", JSONArray.parseArray(JSON.toJSONString(rtn2.getGreenFlashTimeArray())).toString());//Integer.valueOf(model.GreenFlashTime)
	           mp.put("YellowTime", JSONArray.parseArray(JSON.toJSONString(rtn2.getYellowTimeArray())).toString());
	           mp.put("YellowFlashTime", JSONArray.parseArray(JSON.toJSONString(rtn2.getYellowFlashTimeArray())).toString());
	           mp.put("PhaseDifference", JSONArray.parseArray(JSON.toJSONString(rtn2.getPhaseDiffTimeArray())).toString());
	           mp.put("lightarray", rtn2.GetLightArray());
//	           mp.put("PhaseGreenTime", Integer.valueOf(model.PhaseGreenTime));
//	           mp.put("GreenFlashTime", Integer.valueOf(model.GreenFlashTime));
//	           mp.put("YellowTime", Integer.valueOf(model.YellowTime));
//	           mp.put("YellowFlashTime", Integer.valueOf(model.YellowFlashTime));
//	           mp.put("ExtinguishedYellow", Integer.valueOf(model.ExtinguishedYellow));
//	           mp.put("PedestrianGreenFlashTime", Integer.valueOf(model.PedestrianGreenFlashTime));
//	           mp.put("PedestrianEarlyTime", Integer.valueOf(model.PedestrianEarlyTime));
//	           mp.put("PedestrianSlowTime", Integer.valueOf(model.PedestrianSlowTime));
//	           mp.put("PedestrianGreenTime", Integer.valueOf(model.PedestrianGreenTime));
//	           mp.put("PhaseDifference", Integer.valueOf(model.PhaseDifference));
	         } 
	         else 
	         {
	           mp.put("PhaseGreenTime", "");
	           mp.put("GreenFlashTime", "");
	           mp.put("YellowTime", "");
	           mp.put("YellowFlashTime", "");
	           mp.put("ExtinguishedYellow", "");
	           mp.put("PedestrianGreenFlashTime", "");
	           mp.put("PedestrianEarlyTime", "");
	           mp.put("PedestrianSlowTime", "");
	           mp.put("PedestrianGreenTime", "");
	           mp.put("PhaseDifference", "");
	         }
	         rtnmap.put("mp", mp);
         }
         else
         {
        	 Map mp = new HashMap();
        	 mp.put("PhaseGreenTime", "");
        	 mp.put("GreenFlashTime", "");
        	 mp.put("YellowTime", "");
        	 mp.put("YellowFlashTime", "");
        	 mp.put("ExtinguishedYellow", "");
        	 mp.put("PedestrianGreenFlashTime", "");
        	 mp.put("PedestrianEarlyTime", "");
        	 mp.put("PedestrianSlowTime", "");
        	 mp.put("PedestrianGreenTime", "");
        	 mp.put("PhaseDifference", "");
        	 rtnmap.put("mp", mp);
         }
         rtnmap.put("success", "ok");
       } else {
         rtnmap.put("success", "");
       }
     } catch (Exception e) {
       rtnmap.put("success", "");
       System.out.println(e.toString());
     }
 
     this.resultObj = new JSONObject(rtnmap);
     setResultObj(this.resultObj);
 
     return "connect";
   }
   public String ReadSignalPhaseDifference() throws Exception
   {
		Map rtnmap = new HashMap();
		ArrayList<Map<String, String>> al = new ArrayList();
		String IPs = "";
		if (ServletActionContext.getRequest().getParameter("IPArray") != null) {
			IPs = ServletActionContext.getRequest().getParameter("IPArray").toString();
		}
		String[] iparray = IPs.split(",");
		for (int i = 0; i < iparray.length; i++) {
			Map mp = new HashMap();
			mp.put("phaseDifference", getPhaseDifferent(iparray[i]));
			al.add(mp);
		}
		rtnmap.put("rows", al);
		this.resultObj = new JSONObject(rtnmap);
		setResultObj(this.resultObj);
		return "connect";
	     
   }
   private int getPhaseDifferent(String ip)
   {
	    try {
	    	ConnectByIP(ip);
	        ownCurrentControlSchemeEntry rtn = this.signal.getCurrentControlScheme();
	        if (rtn.getSucceed()) {
	          ownControlSchemeConfigurationEntry.ownControlSchemeControlMode QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.IndexOf(0);
	          switch (rtn.CurrentControlMode.getIndex()) { 
	          case 1:
	            QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.IndexOf(1); break;
	          case 2:
	            QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.IndexOf(2); break;
	          case 3:
	            QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.IndexOf(3); break;
	          case 4:
	            QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.IndexOf(4); break;
	          case 5:
	            QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.IndexOf(5); break;
	          case 9:
	            QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.IndexOf(6);
	          case 6:
	          case 7:
	          case 8: 
	         	 } 
	          ownControlSchemeConfigurationEntry rtn2 = this.signal.getControlSchemeConfiguration(QueryMode, rtn.CurrentSchemeNo);
	          if (rtn2.getSucceed()) {
	                 int greenDifferenceTime =0;
	                 for(ownPhaseConfiguration item :rtn2.PhaseConfigurations)
	                 {
	                 	greenDifferenceTime += Integer.valueOf(item.PhaseDifference);
	                 }
	               return greenDifferenceTime;
	          }
	      
	        } else {
	           return 0;
	        }
		} catch (Exception e) {
			 return 0;
		}
		return 0;
   }
   public String ReadSignalCurrentInfo1()
     throws Exception
   {
     Map rtnmap = new HashMap();
     try {
       int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
       String IP = "";
       if (ServletActionContext.getRequest().getParameter("IP") != null) {
         IP = ServletActionContext.getRequest().getParameter("IP").toString();
       }
       if (!IP.equals(""))
         Connect(Integer.valueOf(id));
       else {
         ConnectByIP(IP);
       }
       ownCurrentControlSchemeEntry rtn = this.signal.getCurrentControlScheme();
       if (rtn.getSucceed()) {
         SignalschemeService signalschemeServices = new SignalschemeService();
         Signalscheme signalscheme = signalschemeServices.findBySchemeno(id, (short)rtn.CurrentSchemeNo, rtn.CurrentPhaseNo);
         List arrlist = signalschemeServices.FindBySingalIdEx(Integer.valueOf(id));
         ArrayList al1 = new ArrayList();
         for (int i = 0; i < arrlist.size(); i++) {
           Map m = new HashMap();
           m.put("schemeid", ((Signalscheme)arrlist.get(i)).getSchemeid());
           m.put("name", ((Signalscheme)arrlist.get(i)).getName());
           al1.add(m);
         }
         rtnmap.put("total", Integer.valueOf(arrlist.size()));
         rtnmap.put("rows", al1);
         if (signalscheme != null) {
           ArrayList al = new ArrayList();
           rtnmap.put("schemeid", signalscheme.getSchemeid());
           if (signalscheme.getSignalstagetables().size() != 0) {
             Iterator iterator = signalscheme.getSignalstagetables()
               .iterator();
             while (iterator.hasNext()) {
               Signalstagetable temp = (Signalstagetable)iterator.next();
               Map m = new HashMap();
               m.put("phaseno", temp.getPhaseno());
               m.put("phasename", temp.getPhasename());
               al.add(m);
             }
           }
           rtnmap.put("al", al);
         } else {
           rtnmap.put("success", "");
         }
         rtnmap.put("success", "ok");
       } else {
         rtnmap.put("success", "");
       }
     } catch (Exception e) {
       rtnmap.put("success", "");
     }
     this.resultObj = new JSONObject(rtnmap);
     setResultObj(this.resultObj);
     return "connect";
   }
 
   public String ReadLightcolors() throws Exception
   {
     int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
     Connect(Integer.valueOf(id));
 
     Map rtnmap = new HashMap();
 
     ownOutputStatusEntry rtn = this.signal.getOutputStatus();
 
     if (rtn.getSucceed())
     {
       if (rtn.NorthStraight.getGreenStatus())
         rtnmap.put("NorthStraight3", Integer.valueOf(2));
       else if (rtn.NorthStraight.getGreenStatus())
         rtnmap.put("NorthStraight3", Integer.valueOf(1));
       else {
         rtnmap.put("NorthStraight3", Integer.valueOf(0));
       }
       if (rtn.NorthStraight.getYellowFlashStatus())
         rtnmap.put("NorthStraight2", Integer.valueOf(2));
       else if (rtn.NorthStraight.getYellowStatus())
         rtnmap.put("NorthStraight2", Integer.valueOf(1));
       else {
         rtnmap.put("NorthStraight2", Integer.valueOf(0));
       }
       if (rtn.NorthStraight.getRedFlashStatus())
         rtnmap.put("NorthStraight1", Integer.valueOf(2));
       else if (rtn.NorthStraight.getRedStatus())
         rtnmap.put("NorthStraight1", Integer.valueOf(1));
       else {
         rtnmap.put("NorthStraight1", Integer.valueOf(0));
       }
 
       if (rtn.NorthTurnLeft.getGreenStatus())
         rtnmap.put("NorthTurnLeft3", Integer.valueOf(2));
       else if (rtn.NorthTurnLeft.getGreenStatus())
         rtnmap.put("NorthTurnLeft3", Integer.valueOf(1));
       else {
         rtnmap.put("NorthTurnLeft3", Integer.valueOf(0));
       }
       if (rtn.NorthTurnLeft.getYellowFlashStatus())
         rtnmap.put("NorthTurnLeft2", Integer.valueOf(2));
       else if (rtn.NorthTurnLeft.getYellowStatus())
         rtnmap.put("NorthTurnLeft2", Integer.valueOf(1));
       else {
         rtnmap.put("NorthTurnLeft2", Integer.valueOf(0));
       }
       if (rtn.NorthTurnLeft.getRedFlashStatus())
         rtnmap.put("NorthTurnLeft1", Integer.valueOf(2));
       else if (rtn.NorthTurnLeft.getRedStatus())
         rtnmap.put("NorthTurnLeft1", Integer.valueOf(1));
       else {
         rtnmap.put("NorthTurnLeft1", Integer.valueOf(0));
       }
 
       if (rtn.NorthTurnRight.getGreenStatus())
         rtnmap.put("NorthTurnRight3", Integer.valueOf(2));
       else if (rtn.NorthTurnRight.getGreenStatus())
         rtnmap.put("NorthTurnRight3", Integer.valueOf(1));
       else {
         rtnmap.put("NorthTurnRight3", Integer.valueOf(0));
       }
       if (rtn.NorthTurnRight.getYellowFlashStatus())
         rtnmap.put("NorthTurnRight2", Integer.valueOf(2));
       else if (rtn.NorthTurnRight.getYellowStatus())
         rtnmap.put("NorthTurnRight2", Integer.valueOf(1));
       else {
         rtnmap.put("NorthTurnRight2", Integer.valueOf(0));
       }
       if (rtn.NorthTurnRight.getRedFlashStatus())
         rtnmap.put("NorthTurnRight1", Integer.valueOf(2));
       else if (rtn.NorthTurnRight.getRedStatus())
         rtnmap.put("NorthTurnRight1", Integer.valueOf(1));
       else {
         rtnmap.put("NorthTurnRight1", Integer.valueOf(0));
       }
 
       if (rtn.NorthSidewalk.getGreenStatus())
         rtnmap.put("NorthSidewalk3", Integer.valueOf(2));
       else if (rtn.NorthSidewalk.getGreenStatus())
         rtnmap.put("NorthSidewalk3", Integer.valueOf(1));
       else {
         rtnmap.put("NorthSidewalk3", Integer.valueOf(0));
       }
       if (rtn.NorthSidewalk.getYellowFlashStatus())
         rtnmap.put("NorthSidewalk2", Integer.valueOf(2));
       else if (rtn.NorthSidewalk.getYellowStatus())
         rtnmap.put("NorthSidewalk2", Integer.valueOf(1));
       else {
         rtnmap.put("NorthSidewalk2", Integer.valueOf(0));
       }
       if (rtn.NorthSidewalk.getRedFlashStatus())
         rtnmap.put("NorthSidewalk1", Integer.valueOf(2));
       else if (rtn.NorthSidewalk.getRedStatus())
         rtnmap.put("NorthSidewalk1", Integer.valueOf(1));
       else {
         rtnmap.put("NorthSidewalk1", Integer.valueOf(0));
       }
 
       if (rtn.NorthNonMotorized.getGreenStatus())
         rtnmap.put("NorthNonMotorized3", Integer.valueOf(2));
       else if (rtn.NorthNonMotorized.getGreenStatus())
         rtnmap.put("NorthNonMotorized3", Integer.valueOf(1));
       else {
         rtnmap.put("NorthNonMotorized3", Integer.valueOf(0));
       }
       if (rtn.NorthNonMotorized.getYellowFlashStatus())
         rtnmap.put("NorthNonMotorized2", Integer.valueOf(2));
       else if (rtn.NorthNonMotorized.getYellowStatus())
         rtnmap.put("NorthNonMotorized2", Integer.valueOf(1));
       else {
         rtnmap.put("NorthNonMotorized2", Integer.valueOf(0));
       }
       if (rtn.NorthNonMotorized.getRedFlashStatus())
         rtnmap.put("NorthNonMotorized1", Integer.valueOf(2));
       else if (rtn.NorthNonMotorized.getRedStatus())
         rtnmap.put("NorthNonMotorized1", Integer.valueOf(1));
       else {
         rtnmap.put("NorthNonMotorized1", Integer.valueOf(0));
       }
 
       if (rtn.NorthTurnRound.getGreenStatus())
         rtnmap.put("NorthTurnRound3", Integer.valueOf(2));
       else if (rtn.NorthTurnRound.getGreenStatus())
         rtnmap.put("NorthTurnRound3", Integer.valueOf(1));
       else {
         rtnmap.put("NorthTurnRound3", Integer.valueOf(0));
       }
       if (rtn.NorthTurnRound.getYellowFlashStatus())
         rtnmap.put("NorthTurnRound2", Integer.valueOf(2));
       else if (rtn.NorthTurnRound.getYellowStatus())
         rtnmap.put("NorthTurnRound2", Integer.valueOf(1));
       else {
         rtnmap.put("NorthTurnRound2", Integer.valueOf(0));
       }
       if (rtn.NorthTurnRound.getRedFlashStatus())
         rtnmap.put("NorthTurnRound1", Integer.valueOf(2));
       else if (rtn.NorthTurnRound.getRedStatus())
         rtnmap.put("NorthTurnRound1", Integer.valueOf(1));
       else {
         rtnmap.put("NorthTurnRound1", Integer.valueOf(0));
       }
 
       if (rtn.NorthExtend1.getGreenStatus())
         rtnmap.put("NorthExtend13", Integer.valueOf(2));
       else if (rtn.NorthExtend1.getGreenStatus())
         rtnmap.put("NorthExtend13", Integer.valueOf(1));
       else {
         rtnmap.put("NorthExtend13", Integer.valueOf(0));
       }
       if (rtn.NorthExtend1.getYellowFlashStatus())
         rtnmap.put("NorthExtend12", Integer.valueOf(2));
       else if (rtn.NorthExtend1.getYellowStatus())
         rtnmap.put("NorthExtend12", Integer.valueOf(1));
       else {
         rtnmap.put("NorthExtend12", Integer.valueOf(0));
       }
       if (rtn.NorthExtend1.getRedFlashStatus())
         rtnmap.put("NorthExtend11", Integer.valueOf(2));
       else if (rtn.NorthExtend1.getRedStatus())
         rtnmap.put("NorthExtend11", Integer.valueOf(1));
       else {
         rtnmap.put("NorthExtend11", Integer.valueOf(0));
       }
 
       if (rtn.NorthExtend2.getGreenStatus())
         rtnmap.put("NorthExtend23", Integer.valueOf(2));
       else if (rtn.NorthExtend2.getGreenStatus())
         rtnmap.put("NorthExtend23", Integer.valueOf(1));
       else {
         rtnmap.put("NorthExtend23", Integer.valueOf(0));
       }
       if (rtn.NorthExtend2.getYellowFlashStatus())
         rtnmap.put("NorthExtend22", Integer.valueOf(2));
       else if (rtn.NorthExtend2.getYellowStatus())
         rtnmap.put("NorthExtend22", Integer.valueOf(1));
       else {
         rtnmap.put("NorthExtend22", Integer.valueOf(0));
       }
       if (rtn.NorthExtend2.getRedFlashStatus())
         rtnmap.put("NorthExtend21", Integer.valueOf(2));
       else if (rtn.NorthExtend2.getRedStatus())
         rtnmap.put("NorthExtend21", Integer.valueOf(1));
       else {
         rtnmap.put("NorthExtend21", Integer.valueOf(0));
       }
 
       if (rtn.EastStraight.getGreenStatus())
         rtnmap.put("EastStraight3", Integer.valueOf(2));
       else if (rtn.EastStraight.getGreenStatus())
         rtnmap.put("EastStraight3", Integer.valueOf(1));
       else {
         rtnmap.put("EastStraight3", Integer.valueOf(0));
       }
       if (rtn.EastStraight.getYellowFlashStatus())
         rtnmap.put("EastStraight2", Integer.valueOf(2));
       else if (rtn.EastStraight.getYellowStatus())
         rtnmap.put("EastStraight2", Integer.valueOf(1));
       else {
         rtnmap.put("EastStraight2", Integer.valueOf(0));
       }
       if (rtn.EastStraight.getRedFlashStatus())
         rtnmap.put("EastStraight1", Integer.valueOf(2));
       else if (rtn.EastStraight.getRedStatus())
         rtnmap.put("EastStraight1", Integer.valueOf(1));
       else {
         rtnmap.put("EastStraight1", Integer.valueOf(0));
       }
 
       if (rtn.EastTurnLeft.getGreenStatus())
         rtnmap.put("EastTurnLeft3", Integer.valueOf(2));
       else if (rtn.EastTurnLeft.getGreenStatus())
         rtnmap.put("EastTurnLeft3", Integer.valueOf(1));
       else {
         rtnmap.put("EastTurnLeft3", Integer.valueOf(0));
       }
       if (rtn.EastTurnLeft.getYellowFlashStatus())
         rtnmap.put("EastTurnLeft2", Integer.valueOf(2));
       else if (rtn.EastTurnLeft.getYellowStatus())
         rtnmap.put("EastTurnLeft2", Integer.valueOf(1));
       else {
         rtnmap.put("EastTurnLeft2", Integer.valueOf(0));
       }
       if (rtn.EastTurnLeft.getRedFlashStatus())
         rtnmap.put("EastTurnLeft1", Integer.valueOf(2));
       else if (rtn.EastTurnLeft.getRedStatus())
         rtnmap.put("EastTurnLeft1", Integer.valueOf(1));
       else {
         rtnmap.put("EastTurnLeft1", Integer.valueOf(0));
       }
 
       if (rtn.EastTurnRight.getGreenStatus())
         rtnmap.put("EastTurnRight3", Integer.valueOf(2));
       else if (rtn.EastTurnRight.getGreenStatus())
         rtnmap.put("EastTurnRight3", Integer.valueOf(1));
       else {
         rtnmap.put("EastTurnRight3", Integer.valueOf(0));
       }
       if (rtn.EastTurnRight.getYellowFlashStatus())
         rtnmap.put("EastTurnRight2", Integer.valueOf(2));
       else if (rtn.EastTurnRight.getYellowStatus())
         rtnmap.put("EastTurnRight2", Integer.valueOf(1));
       else {
         rtnmap.put("EastTurnRight2", Integer.valueOf(0));
       }
       if (rtn.EastTurnRight.getRedFlashStatus())
         rtnmap.put("EastTurnRight1", Integer.valueOf(2));
       else if (rtn.EastTurnRight.getRedStatus())
         rtnmap.put("EastTurnRight1", Integer.valueOf(1));
       else {
         rtnmap.put("EastTurnRight1", Integer.valueOf(0));
       }
 
       if (rtn.EastSidewalk.getGreenStatus())
         rtnmap.put("EastSidewalk3", Integer.valueOf(2));
       else if (rtn.EastSidewalk.getGreenStatus())
         rtnmap.put("EastSidewalk3", Integer.valueOf(1));
       else {
         rtnmap.put("EastSidewalk3", Integer.valueOf(0));
       }
       if (rtn.EastSidewalk.getYellowFlashStatus())
         rtnmap.put("EastSidewalk2", Integer.valueOf(2));
       else if (rtn.EastSidewalk.getYellowStatus())
         rtnmap.put("EastSidewalk2", Integer.valueOf(1));
       else {
         rtnmap.put("EastSidewalk2", Integer.valueOf(0));
       }
       if (rtn.EastSidewalk.getRedFlashStatus())
         rtnmap.put("EastSidewalk1", Integer.valueOf(2));
       else if (rtn.EastSidewalk.getRedStatus())
         rtnmap.put("EastSidewalk1", Integer.valueOf(1));
       else {
         rtnmap.put("EastSidewalk1", Integer.valueOf(0));
       }
 
       if (rtn.EastNonMotorized.getGreenStatus())
         rtnmap.put("EastNonMotorized3", Integer.valueOf(2));
       else if (rtn.EastNonMotorized.getGreenStatus())
         rtnmap.put("EastNonMotorized3", Integer.valueOf(1));
       else {
         rtnmap.put("EastNonMotorized3", Integer.valueOf(0));
       }
       if (rtn.EastNonMotorized.getYellowFlashStatus())
         rtnmap.put("EastNonMotorized2", Integer.valueOf(2));
       else if (rtn.EastNonMotorized.getYellowStatus())
         rtnmap.put("EastNonMotorized2", Integer.valueOf(1));
       else {
         rtnmap.put("EastNonMotorized2", Integer.valueOf(0));
       }
       if (rtn.EastNonMotorized.getRedFlashStatus())
         rtnmap.put("EastNonMotorized1", Integer.valueOf(2));
       else if (rtn.EastNonMotorized.getRedStatus())
         rtnmap.put("EastNonMotorized1", Integer.valueOf(1));
       else {
         rtnmap.put("EastNonMotorized1", Integer.valueOf(0));
       }
 
       if (rtn.EastTurnRound.getGreenStatus())
         rtnmap.put("EastTurnRound3", Integer.valueOf(2));
       else if (rtn.EastTurnRound.getGreenStatus())
         rtnmap.put("EastTurnRound3", Integer.valueOf(1));
       else {
         rtnmap.put("EastTurnRound3", Integer.valueOf(0));
       }
       if (rtn.EastTurnRound.getYellowFlashStatus())
         rtnmap.put("EastTurnRound2", Integer.valueOf(2));
       else if (rtn.EastTurnRound.getYellowStatus())
         rtnmap.put("EastTurnRound2", Integer.valueOf(1));
       else {
         rtnmap.put("EastTurnRound2", Integer.valueOf(0));
       }
       if (rtn.EastTurnRound.getRedFlashStatus())
         rtnmap.put("EastTurnRound1", Integer.valueOf(2));
       else if (rtn.EastTurnRound.getRedStatus())
         rtnmap.put("EastTurnRound1", Integer.valueOf(1));
       else {
         rtnmap.put("EastTurnRound1", Integer.valueOf(0));
       }
 
       if (rtn.EastExtend1.getGreenStatus())
         rtnmap.put("EastExtend13", Integer.valueOf(2));
       else if (rtn.EastExtend1.getGreenStatus())
         rtnmap.put("EastExtend13", Integer.valueOf(1));
       else {
         rtnmap.put("EastExtend13", Integer.valueOf(0));
       }
       if (rtn.EastExtend1.getYellowFlashStatus())
         rtnmap.put("EastExtend12", Integer.valueOf(2));
       else if (rtn.EastExtend1.getYellowStatus())
         rtnmap.put("EastExtend12", Integer.valueOf(1));
       else {
         rtnmap.put("EastExtend12", Integer.valueOf(0));
       }
       if (rtn.EastExtend1.getRedFlashStatus())
         rtnmap.put("EastExtend11", Integer.valueOf(2));
       else if (rtn.EastExtend1.getRedStatus())
         rtnmap.put("EastExtend11", Integer.valueOf(1));
       else {
         rtnmap.put("EastExtend11", Integer.valueOf(0));
       }
 
       if (rtn.EastExtend2.getGreenStatus())
         rtnmap.put("EastExtend23", Integer.valueOf(2));
       else if (rtn.EastExtend2.getGreenStatus())
         rtnmap.put("EastExtend23", Integer.valueOf(1));
       else {
         rtnmap.put("EastExtend23", Integer.valueOf(0));
       }
       if (rtn.EastExtend2.getYellowFlashStatus())
         rtnmap.put("EastExtend22", Integer.valueOf(2));
       else if (rtn.EastExtend2.getYellowStatus())
         rtnmap.put("EastExtend22", Integer.valueOf(1));
       else {
         rtnmap.put("EastExtend22", Integer.valueOf(0));
       }
       if (rtn.EastExtend2.getRedFlashStatus())
         rtnmap.put("EastExtend21", Integer.valueOf(2));
       else if (rtn.EastExtend2.getRedStatus())
         rtnmap.put("EastExtend21", Integer.valueOf(1));
       else {
         rtnmap.put("EastExtend21", Integer.valueOf(0));
       }
 
       if (rtn.SouthStraight.getGreenStatus())
         rtnmap.put("SouthStraight3", Integer.valueOf(2));
       else if (rtn.SouthStraight.getGreenStatus())
         rtnmap.put("SouthStraight3", Integer.valueOf(1));
       else {
         rtnmap.put("SouthStraight3", Integer.valueOf(0));
       }
       if (rtn.SouthStraight.getYellowFlashStatus())
         rtnmap.put("SouthStraight2", Integer.valueOf(2));
       else if (rtn.SouthStraight.getYellowStatus())
         rtnmap.put("SouthStraight2", Integer.valueOf(1));
       else {
         rtnmap.put("SouthStraight2", Integer.valueOf(0));
       }
       if (rtn.SouthStraight.getRedFlashStatus())
         rtnmap.put("SouthStraight1", Integer.valueOf(2));
       else if (rtn.SouthStraight.getRedStatus())
         rtnmap.put("SouthStraight1", Integer.valueOf(1));
       else {
         rtnmap.put("SouthStraight1", Integer.valueOf(0));
       }
 
       if (rtn.SouthTurnLeft.getGreenStatus())
         rtnmap.put("SouthTurnLeft3", Integer.valueOf(2));
       else if (rtn.SouthTurnLeft.getGreenStatus())
         rtnmap.put("SouthTurnLeft3", Integer.valueOf(1));
       else {
         rtnmap.put("SouthTurnLeft3", Integer.valueOf(0));
       }
       if (rtn.SouthTurnLeft.getYellowFlashStatus())
         rtnmap.put("SouthTurnLeft2", Integer.valueOf(2));
       else if (rtn.SouthTurnLeft.getYellowStatus())
         rtnmap.put("SouthTurnLeft2", Integer.valueOf(1));
       else {
         rtnmap.put("SouthTurnLeft2", Integer.valueOf(0));
       }
       if (rtn.SouthTurnLeft.getRedFlashStatus())
         rtnmap.put("SouthTurnLeft1", Integer.valueOf(2));
       else if (rtn.SouthTurnLeft.getRedStatus())
         rtnmap.put("SouthTurnLeft1", Integer.valueOf(1));
       else {
         rtnmap.put("SouthTurnLeft1", Integer.valueOf(0));
       }
 
       if (rtn.SouthTurnRight.getGreenStatus())
         rtnmap.put("SouthTurnRight3", Integer.valueOf(2));
       else if (rtn.SouthTurnRight.getGreenStatus())
         rtnmap.put("SouthTurnRight3", Integer.valueOf(1));
       else {
         rtnmap.put("SouthTurnRight3", Integer.valueOf(0));
       }
       if (rtn.SouthTurnRight.getYellowFlashStatus())
         rtnmap.put("SouthTurnRight2", Integer.valueOf(2));
       else if (rtn.SouthTurnRight.getYellowStatus())
         rtnmap.put("SouthTurnRight2", Integer.valueOf(1));
       else {
         rtnmap.put("SouthTurnRight2", Integer.valueOf(0));
       }
       if (rtn.SouthTurnRight.getRedFlashStatus())
         rtnmap.put("SouthTurnRight1", Integer.valueOf(2));
       else if (rtn.SouthTurnRight.getRedStatus())
         rtnmap.put("SouthTurnRight1", Integer.valueOf(1));
       else {
         rtnmap.put("SouthTurnRight1", Integer.valueOf(0));
       }
 
       if (rtn.SouthSidewalk.getGreenStatus())
         rtnmap.put("SouthSidewalk3", Integer.valueOf(2));
       else if (rtn.SouthSidewalk.getGreenStatus())
         rtnmap.put("SouthSidewalk3", Integer.valueOf(1));
       else {
         rtnmap.put("SouthSidewalk3", Integer.valueOf(0));
       }
       if (rtn.SouthSidewalk.getYellowFlashStatus())
         rtnmap.put("SouthSidewalk2", Integer.valueOf(2));
       else if (rtn.SouthSidewalk.getYellowStatus())
         rtnmap.put("SouthSidewalk2", Integer.valueOf(1));
       else {
         rtnmap.put("SouthSidewalk2", Integer.valueOf(0));
       }
       if (rtn.SouthSidewalk.getRedFlashStatus())
         rtnmap.put("SouthSidewalk1", Integer.valueOf(2));
       else if (rtn.SouthSidewalk.getRedStatus())
         rtnmap.put("SouthSidewalk1", Integer.valueOf(1));
       else {
         rtnmap.put("SouthSidewalk1", Integer.valueOf(0));
       }
 
       if (rtn.SouthNonMotorized.getGreenStatus())
         rtnmap.put("SouthNonMotorized3", Integer.valueOf(2));
       else if (rtn.SouthNonMotorized.getGreenStatus())
         rtnmap.put("SouthNonMotorized3", Integer.valueOf(1));
       else {
         rtnmap.put("SouthNonMotorized3", Integer.valueOf(0));
       }
       if (rtn.SouthNonMotorized.getYellowFlashStatus())
         rtnmap.put("SouthNonMotorized2", Integer.valueOf(2));
       else if (rtn.SouthNonMotorized.getYellowStatus())
         rtnmap.put("SouthNonMotorized2", Integer.valueOf(1));
       else {
         rtnmap.put("SouthNonMotorized2", Integer.valueOf(0));
       }
       if (rtn.SouthNonMotorized.getRedFlashStatus())
         rtnmap.put("SouthNonMotorized1", Integer.valueOf(2));
       else if (rtn.SouthNonMotorized.getRedStatus())
         rtnmap.put("SouthNonMotorized1", Integer.valueOf(1));
       else {
         rtnmap.put("SouthNonMotorized1", Integer.valueOf(0));
       }
 
       if (rtn.SouthTurnRound.getGreenStatus())
         rtnmap.put("SouthTurnRound3", Integer.valueOf(2));
       else if (rtn.SouthTurnRound.getGreenStatus())
         rtnmap.put("SouthTurnRound3", Integer.valueOf(1));
       else {
         rtnmap.put("SouthTurnRound3", Integer.valueOf(0));
       }
       if (rtn.SouthTurnRound.getYellowFlashStatus())
         rtnmap.put("SouthTurnRound2", Integer.valueOf(2));
       else if (rtn.SouthTurnRound.getYellowStatus())
         rtnmap.put("SouthTurnRound2", Integer.valueOf(1));
       else {
         rtnmap.put("SouthTurnRound2", Integer.valueOf(0));
       }
       if (rtn.SouthTurnRound.getRedFlashStatus())
         rtnmap.put("SouthTurnRound1", Integer.valueOf(2));
       else if (rtn.SouthTurnRound.getRedStatus())
         rtnmap.put("SouthTurnRound1", Integer.valueOf(1));
       else {
         rtnmap.put("SouthTurnRound1", Integer.valueOf(0));
       }
 
       if (rtn.SouthExtend1.getGreenStatus())
         rtnmap.put("SouthExtend13", Integer.valueOf(2));
       else if (rtn.SouthExtend1.getGreenStatus())
         rtnmap.put("SouthExtend13", Integer.valueOf(1));
       else {
         rtnmap.put("SouthExtend13", Integer.valueOf(0));
       }
       if (rtn.SouthExtend1.getYellowFlashStatus())
         rtnmap.put("SouthExtend12", Integer.valueOf(2));
       else if (rtn.SouthExtend1.getYellowStatus())
         rtnmap.put("SouthExtend12", Integer.valueOf(1));
       else {
         rtnmap.put("SouthExtend12", Integer.valueOf(0));
       }
       if (rtn.SouthExtend1.getRedFlashStatus())
         rtnmap.put("SouthExtend11", Integer.valueOf(2));
       else if (rtn.SouthExtend1.getRedStatus())
         rtnmap.put("SouthExtend11", Integer.valueOf(1));
       else {
         rtnmap.put("SouthExtend11", Integer.valueOf(0));
       }
 
       if (rtn.SouthExtend2.getGreenStatus())
         rtnmap.put("SouthExtend23", Integer.valueOf(2));
       else if (rtn.SouthExtend2.getGreenStatus())
         rtnmap.put("SouthExtend23", Integer.valueOf(1));
       else {
         rtnmap.put("SouthExtend23", Integer.valueOf(0));
       }
       if (rtn.SouthExtend2.getYellowFlashStatus())
         rtnmap.put("SouthExtend22", Integer.valueOf(2));
       else if (rtn.SouthExtend2.getYellowStatus())
         rtnmap.put("SouthExtend22", Integer.valueOf(1));
       else {
         rtnmap.put("SouthExtend22", Integer.valueOf(0));
       }
       if (rtn.SouthExtend2.getRedFlashStatus())
         rtnmap.put("SouthExtend21", Integer.valueOf(2));
       else if (rtn.SouthExtend2.getRedStatus())
         rtnmap.put("SouthExtend21", Integer.valueOf(1));
       else {
         rtnmap.put("SouthExtend21", Integer.valueOf(0));
       }
 
       if (rtn.WesternStraight.getGreenStatus())
         rtnmap.put("WesternStraight3", Integer.valueOf(2));
       else if (rtn.WesternStraight.getGreenStatus())
         rtnmap.put("WesternStraight3", Integer.valueOf(1));
       else {
         rtnmap.put("WesternStraight3", Integer.valueOf(0));
       }
       if (rtn.WesternStraight.getYellowFlashStatus())
         rtnmap.put("WesternStraight2", Integer.valueOf(2));
       else if (rtn.WesternStraight.getYellowStatus())
         rtnmap.put("WesternStraight2", Integer.valueOf(1));
       else {
         rtnmap.put("WesternStraight2", Integer.valueOf(0));
       }
       if (rtn.WesternStraight.getRedFlashStatus())
         rtnmap.put("WesternStraight1", Integer.valueOf(2));
       else if (rtn.WesternStraight.getRedStatus())
         rtnmap.put("WesternStraight1", Integer.valueOf(1));
       else {
         rtnmap.put("WesternStraight1", Integer.valueOf(0));
       }
 
       if (rtn.WesternTurnLeft.getGreenStatus())
         rtnmap.put("WesternTurnLeft3", Integer.valueOf(2));
       else if (rtn.WesternTurnLeft.getGreenStatus())
         rtnmap.put("WesternTurnLeft3", Integer.valueOf(1));
       else {
         rtnmap.put("WesternTurnLeft3", Integer.valueOf(0));
       }
       if (rtn.WesternTurnLeft.getYellowFlashStatus())
         rtnmap.put("WesternTurnLeft2", Integer.valueOf(2));
       else if (rtn.WesternTurnLeft.getYellowStatus())
         rtnmap.put("WesternTurnLeft2", Integer.valueOf(1));
       else {
         rtnmap.put("WesternTurnLeft2", Integer.valueOf(0));
       }
       if (rtn.WesternTurnLeft.getRedFlashStatus())
         rtnmap.put("WesternTurnLeft1", Integer.valueOf(2));
       else if (rtn.WesternTurnLeft.getRedStatus())
         rtnmap.put("WesternTurnLeft1", Integer.valueOf(1));
       else {
         rtnmap.put("WesternTurnLeft1", Integer.valueOf(0));
       }
 
       if (rtn.WesternTurnRight.getGreenStatus())
         rtnmap.put("WesternTurnRight3", Integer.valueOf(2));
       else if (rtn.WesternTurnRight.getGreenStatus())
         rtnmap.put("WesternTurnRight3", Integer.valueOf(1));
       else {
         rtnmap.put("WesternTurnRight3", Integer.valueOf(0));
       }
       if (rtn.WesternTurnRight.getYellowFlashStatus())
         rtnmap.put("WesternTurnRight2", Integer.valueOf(2));
       else if (rtn.WesternTurnRight.getYellowStatus())
         rtnmap.put("WesternTurnRight2", Integer.valueOf(1));
       else {
         rtnmap.put("WesternTurnRight2", Integer.valueOf(0));
       }
       if (rtn.WesternTurnRight.getRedFlashStatus())
         rtnmap.put("WesternTurnRight1", Integer.valueOf(2));
       else if (rtn.WesternTurnRight.getRedStatus())
         rtnmap.put("WesternTurnRight1", Integer.valueOf(1));
       else {
         rtnmap.put("WesternTurnRight1", Integer.valueOf(0));
       }
 
       if (rtn.WesternSidewalk.getGreenStatus())
         rtnmap.put("WesternSidewalk3", Integer.valueOf(2));
       else if (rtn.WesternSidewalk.getGreenStatus())
         rtnmap.put("WesternSidewalk3", Integer.valueOf(1));
       else {
         rtnmap.put("WesternSidewalk3", Integer.valueOf(0));
       }
       if (rtn.WesternSidewalk.getYellowFlashStatus())
         rtnmap.put("WesternSidewalk2", Integer.valueOf(2));
       else if (rtn.WesternSidewalk.getYellowStatus())
         rtnmap.put("WesternSidewalk2", Integer.valueOf(1));
       else {
         rtnmap.put("WesternSidewalk2", Integer.valueOf(0));
       }
       if (rtn.WesternSidewalk.getRedFlashStatus())
         rtnmap.put("WesternSidewalk1", Integer.valueOf(2));
       else if (rtn.WesternSidewalk.getRedStatus())
         rtnmap.put("WesternSidewalk1", Integer.valueOf(1));
       else {
         rtnmap.put("WesternSidewalk1", Integer.valueOf(0));
       }
 
       if (rtn.WesternNonMotorized.getGreenStatus())
         rtnmap.put("WesternNonMotorized3", Integer.valueOf(2));
       else if (rtn.WesternNonMotorized.getGreenStatus())
         rtnmap.put("WesternNonMotorized3", Integer.valueOf(1));
       else {
         rtnmap.put("WesternNonMotorized3", Integer.valueOf(0));
       }
       if (rtn.WesternNonMotorized.getYellowFlashStatus())
         rtnmap.put("WesternNonMotorized2", Integer.valueOf(2));
       else if (rtn.WesternNonMotorized.getYellowStatus())
         rtnmap.put("WesternNonMotorized2", Integer.valueOf(1));
       else {
         rtnmap.put("WesternNonMotorized2", Integer.valueOf(0));
       }
       if (rtn.WesternNonMotorized.getRedFlashStatus())
         rtnmap.put("WesternNonMotorized1", Integer.valueOf(2));
       else if (rtn.WesternNonMotorized.getRedStatus())
         rtnmap.put("WesternNonMotorized1", Integer.valueOf(1));
       else {
         rtnmap.put("WesternNonMotorized1", Integer.valueOf(0));
       }
 
       if (rtn.WesternTurnRound.getGreenStatus())
         rtnmap.put("WesternTurnRound3", Integer.valueOf(2));
       else if (rtn.WesternTurnRound.getGreenStatus())
         rtnmap.put("WesternTurnRound3", Integer.valueOf(1));
       else {
         rtnmap.put("WesternTurnRound3", Integer.valueOf(0));
       }
       if (rtn.WesternTurnRound.getYellowFlashStatus())
         rtnmap.put("WesternTurnRound2", Integer.valueOf(2));
       else if (rtn.WesternTurnRound.getYellowStatus())
         rtnmap.put("WesternTurnRound2", Integer.valueOf(1));
       else {
         rtnmap.put("WesternTurnRound2", Integer.valueOf(0));
       }
       if (rtn.WesternTurnRound.getRedFlashStatus())
         rtnmap.put("WesternTurnRound1", Integer.valueOf(2));
       else if (rtn.WesternTurnRound.getRedStatus())
         rtnmap.put("WesternTurnRound1", Integer.valueOf(1));
       else {
         rtnmap.put("WesternTurnRound1", Integer.valueOf(0));
       }
 
       if (rtn.WesternExtend1.getGreenStatus())
         rtnmap.put("WesternExtend13", Integer.valueOf(2));
       else if (rtn.WesternExtend1.getGreenStatus())
         rtnmap.put("WesternExtend13", Integer.valueOf(1));
       else {
         rtnmap.put("WesternExtend13", Integer.valueOf(0));
       }
       if (rtn.WesternExtend1.getYellowFlashStatus())
         rtnmap.put("WesternExtend12", Integer.valueOf(2));
       else if (rtn.WesternExtend1.getYellowStatus())
         rtnmap.put("WesternExtend12", Integer.valueOf(1));
       else {
         rtnmap.put("WesternExtend12", Integer.valueOf(0));
       }
       if (rtn.WesternExtend1.getRedFlashStatus())
         rtnmap.put("WesternExtend11", Integer.valueOf(2));
       else if (rtn.WesternExtend1.getRedStatus())
         rtnmap.put("WesternExtend11", Integer.valueOf(1));
       else {
         rtnmap.put("WesternExtend11", Integer.valueOf(0));
       }
 
       if (rtn.WesternExtend2.getGreenStatus())
         rtnmap.put("WesternExtend23", Integer.valueOf(2));
       else if (rtn.WesternExtend2.getGreenStatus())
         rtnmap.put("WesternExtend23", Integer.valueOf(1));
       else {
         rtnmap.put("WesternExtend23", Integer.valueOf(0));
       }
       if (rtn.WesternExtend2.getYellowFlashStatus())
         rtnmap.put("WesternExtend22", Integer.valueOf(2));
       else if (rtn.WesternExtend2.getYellowStatus())
         rtnmap.put("WesternExtend22", Integer.valueOf(1));
       else {
         rtnmap.put("WesternExtend22", Integer.valueOf(0));
       }
       if (rtn.WesternExtend2.getRedFlashStatus())
         rtnmap.put("WesternExtend21", Integer.valueOf(2));
       else if (rtn.WesternExtend2.getRedStatus())
         rtnmap.put("WesternExtend21", Integer.valueOf(1));
       else {
         rtnmap.put("WesternExtend21", Integer.valueOf(0));
       }
 
       rtnmap.put("success", "ok");
     } else {
       rtnmap.put("success", "");
     }
     this.resultObj = new JSONObject(rtnmap);
     setResultObj(this.resultObj);
     return "connect";
   }
 
   public String ReadSignalStatus() throws Exception
   {
     Map rtnmap = new HashMap();
     try {
       int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
 
       String IP = "";
       if (ServletActionContext.getRequest().getParameter("IP") != null) {
         IP = ServletActionContext.getRequest().getParameter("IP").toString();
       }
       if (IP.equals(""))
         Connect(Integer.valueOf(id));
       else {
         ConnectByIP(IP);
       }
       ownSignalOnlineStatusEntry rtn = this.signal.getSignalOnlineStatus();
       if (rtn.getSucceed())
       {
         String rtnstr = "";
         if ((rtn.Communicate) && (rtn.Detector) && (rtn.PowerSupply) && (rtn.PowerSupply) && (rtn.Signal) && (rtn.ConfigurationFileErrors))
           rtnstr = "0";
         else {
           rtnstr = "2";
         }
         rtnmap.put("status", rtnstr);
         rtnmap.put("statusCommunicate", rtn.Communicate ? "" : "通信故障");
         rtnmap.put("statusDetector", rtn.Detector ? "" : "检测器故障");
         rtnmap.put("statusPowerSupply", rtn.PowerSupply ? "" : "电源故障");
         rtnmap.put("statusSignal", rtn.Signal ? "" : "信号故障");
         rtnmap.put("statusConfigurationFileErrors", rtn.ConfigurationFileErrors ? "" : "配置文件错误");

         rtnmap.put("statusCommV", rtn.Communicate ? "1" : "0");
         rtnmap.put("statusDetectorV", rtn.Detector ? "1" : "0");
         rtnmap.put("statusPowerSupplyV", rtn.PowerSupply ? "1" : "0");
         rtnmap.put("statusSignalV", rtn.Signal ? "1" : "0");
         rtnmap.put("statusConfigurationFileErrorsV", rtn.ConfigurationFileErrors ? "1" : "0");
         rtnmap.put("success", "ok");
       } else {
         rtnmap.put("status", "3");
         rtnmap.put("success", "");
       }
     } catch (Exception e) {
       rtnmap.put("status", "3");
       rtnmap.put("success", "");
     }
 
     this.resultObj = new JSONObject(rtnmap);
     setResultObj(this.resultObj);
 
     return "connect";
   }
 
   public String ReadSignalStatusByIP(String IP) throws Exception
   {
     String rtnstr = "";
     try {
       ConnectByIP(IP);
       ownSignalOnlineStatusEntry rtn = this.signal.getSignalOnlineStatus();
       if (rtn.getSucceed())
       {
         if ((rtn.Communicate) && (rtn.Detector) && (rtn.PowerSupply) && (rtn.PowerSupply) && (rtn.Signal) && (rtn.ConfigurationFileErrors)) {
           rtnstr = "0";
         } else {
           rtnstr = !rtn.Communicate ? "通信故障" : "";
           rtnstr = rtnstr + (!rtn.Detector ? "检测器故障" : "");
           rtnstr = rtnstr + (!rtn.PowerSupply ? "电源故障" : "");
           rtnstr = rtnstr + (!rtn.Signal ? "信号故障" : "");
           rtnstr = rtnstr + (!rtn.ConfigurationFileErrors ? "配置文件错误" : "");
         }
       }
       else
       {
         rtnstr = "信号机无连接";
       }
     } catch (Exception e) {
       rtnstr = "信号机无连接";
     }
     return rtnstr;
   }
 
   public String SetSignalCurrentInfo() throws Exception
   {
     Map rtnmap = new HashMap();
     try {
       int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
       int schemeno = Integer.valueOf(ServletActionContext.getRequest().getParameter("SCHEMENO")).intValue();
       int mode = Integer.valueOf(ServletActionContext.getRequest().getParameter("mode")).intValue();
 
       String IP = "";
       if (ServletActionContext.getRequest().getParameter("IP") != null) {
         IP = ServletActionContext.getRequest().getParameter("IP").toString();
       }
       if (IP.equals(""))
         Connect(Integer.valueOf(id));
       else {
         ConnectByIP(IP);
       }
       ownCurrentControlSchemeSetEntry ControlScheme = new ownCurrentControlSchemeSetEntry();
       ControlScheme.ControlSchemeNo = schemeno;
       ownCurrentControlSchemeSetEntry.ownControlSetMode controlmode = ownCurrentControlSchemeSetEntry.ownControlSetMode.IndexOf(0);
       switch (mode) { case 1:
         controlmode = ownCurrentControlSchemeSetEntry.ownControlSetMode.Timing; break;
       case 2:
         controlmode = ownCurrentControlSchemeSetEntry.ownControlSetMode.Sensing; break;
       case 3:
         controlmode = ownCurrentControlSchemeSetEntry.ownControlSetMode.AdaptiveControl; break;
       case 4:
         controlmode = ownCurrentControlSchemeSetEntry.ownControlSetMode.LineCoordination; break;
       case 5:
         controlmode = ownCurrentControlSchemeSetEntry.ownControlSetMode.RegionalCoordination;
       }
 
       ControlScheme.ControlSetMode = controlmode;
       ownCurrentControlSchemeSetAnswer rtn = this.signal.setCurrentControlScheme(ControlScheme);
       if (rtn.getSucceed())
         rtnmap.put("success", "ok");
       else
         rtnmap.put("success", "");
     }
     catch (Exception e) {
       rtnmap.put("success", "");
     }
     this.resultObj = new JSONObject(rtnmap);
     setResultObj(this.resultObj);
 
     return "connect";
   }
 
   public String SetSignalCurrentInfo1() throws Exception {
     Map rtnmap = new HashMap();
     try {
       int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
       int schemeid = Integer.valueOf(ServletActionContext.getRequest().getParameter("schemeid")).intValue();
       SignalschemeService signalschemeService = new SignalschemeService();
       Signalscheme scheme = signalschemeService.FindById(Integer.valueOf(schemeid));
       if (scheme != null) {
         String IP = "";
         if (ServletActionContext.getRequest().getParameter("IP") != null) {
           IP = ServletActionContext.getRequest().getParameter("IP").toString();
         }
         if (IP.equals(""))
           Connect(Integer.valueOf(id));
         else {
           ConnectByIP(IP);
         }
         ownCurrentControlSchemeSetEntry ControlScheme = new ownCurrentControlSchemeSetEntry();
         ControlScheme.ControlSchemeNo = scheme.getSchemeno().intValue();
         ownCurrentControlSchemeSetEntry.ownControlSetMode controlmode = ownCurrentControlSchemeSetEntry.ownControlSetMode.IndexOf(0);
         int mode = scheme.getControlmode().shortValue();
         switch (mode) { case 1:
           controlmode = ownCurrentControlSchemeSetEntry.ownControlSetMode.Timing; break;
         case 2:
           controlmode = ownCurrentControlSchemeSetEntry.ownControlSetMode.Sensing; break;
         case 3:
           controlmode = ownCurrentControlSchemeSetEntry.ownControlSetMode.LineCoordination; break;
         case 4:
           controlmode = ownCurrentControlSchemeSetEntry.ownControlSetMode.RegionalCoordination; break;
         case 5:
           controlmode = ownCurrentControlSchemeSetEntry.ownControlSetMode.AdaptiveControl; break;
         case 6:
           controlmode = ownCurrentControlSchemeSetEntry.ownControlSetMode.LineCoordinationInduction;
         }
         ControlScheme.ControlSetMode = controlmode;
         ownCurrentControlSchemeSetAnswer rtn = this.signal.setCurrentControlScheme(ControlScheme);
         if (rtn.getSucceed())
           rtnmap.put("success", "ok");
         else
           rtnmap.put("success", "");
       }
       else {
         rtnmap.put("success", "");
       }
     } catch (Exception e) {
       rtnmap.put("success", "");
     }
     this.resultObj = new JSONObject(rtnmap);
     setResultObj(this.resultObj);
     return "connect";
   }
 
   private Map getdirlight(String direction, String light)
   {
     Map m = new HashMap();
 
     m.put("direction", direction);
     m.put("light", light);
     return m;
   }
 
   public String ReadSignalPhaseStatus() throws Exception {
     Map rtnmap = new HashMap();
     try {
       int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
       Connect(Integer.valueOf(id));
 
       this.resultObj = JSONObject.parseObject(getJsonObjects());
       Map map = new HashMap();
       for (Iterator iter = this.resultObj.keySet().iterator(); iter.hasNext(); ) {
         String key = (String)iter.next();
         map.put(key, this.resultObj.get(key));
       }
 
       ownControlSchemeConfigurationEntry.ownControlSchemeControlMode QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.None;
       String mode = map.get("controlmode").toString();
       QueryMode = mode.equals("1") ? ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.Timing : QueryMode;
       QueryMode = mode.equals("2") ? ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.Sensing : QueryMode;
       QueryMode = mode.equals("3") ? ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.LineCoordination : QueryMode;
       QueryMode = mode.equals("4") ? ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.RegionalCoordination : QueryMode;
       QueryMode = mode.equals("5") ? ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.AdaptiveControl : QueryMode;
       QueryMode = mode.equals("6") ? ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.LineCoordinationInduction : QueryMode;
       int SchemeNo = Integer.valueOf(map.get("schemeno").toString()).intValue();
       int PhaseNo = Integer.valueOf(map.get("phaseno").toString()).intValue();
       ArrayList al = new ArrayList();
       ownPhaseConfigurationEntry rtn = this.signal.getPhaseConfigurationEntry(QueryMode, SchemeNo, PhaseNo);
       if (rtn.getSucceed())
       {
         String light = "";
         light = rtn.NorthLightGroup.getPassageStatus(1) ? "1" : "0";
         if (light.equals("0")) {
           al.add(getdirlight("1", light));
         }
         light = rtn.NorthLightGroup.getPassageStatus(2) ? "1" : "0";
         if (light.equals("0")) {
           al.add(getdirlight("1", light));
         }
         light = rtn.NorthLightGroup.getPassageStatus(3) ? "1" : "0";
         if (light.equals("0")) {
           al.add(getdirlight("1", light));
         }
         light = rtn.NorthLightGroup.getPassageStatus(4) ? "1" : "0";
         if (light.equals("0")) {
           al.add(getdirlight("1", light));
         }
         light = rtn.NorthLightGroup.getPassageStatus(5) ? "1" : "0";
         if (light.equals("0")) {
           al.add(getdirlight("1", light));
         }
         light = rtn.NorthLightGroup.getPassageStatus(6) ? "1" : "0";
         if (light.equals("0")) {
           al.add(getdirlight("1", light));
         }
 
         light = rtn.EastLightGroup.getPassageStatus(1) ? "1" : "0";
         if (light.equals("0")) {
           al.add(getdirlight("4", light));
         }
         light = rtn.EastLightGroup.getPassageStatus(2) ? "1" : "0";
         if (light.equals("0")) {
           al.add(getdirlight("4", light));
         }
         light = rtn.EastLightGroup.getPassageStatus(3) ? "1" : "0";
         if (light.equals("0")) {
           al.add(getdirlight("4", light));
         }
         light = rtn.EastLightGroup.getPassageStatus(4) ? "1" : "0";
         if (light.equals("0")) {
           al.add(getdirlight("4", light));
         }
         light = rtn.EastLightGroup.getPassageStatus(5) ? "1" : "0";
         if (light.equals("0")) {
           al.add(getdirlight("4", light));
         }
         light = rtn.EastLightGroup.getPassageStatus(6) ? "1" : "0";
         if (light.equals("0")) {
           al.add(getdirlight("4", light));
         }
 
         light = rtn.SouthLightGroup.getPassageStatus(2) ? "1" : "0";
         if (light.equals("0")) {
           al.add(getdirlight("7", light));
         }
         light = rtn.SouthLightGroup.getPassageStatus(3) ? "1" : "0";
         if (light.equals("0")) {
           al.add(getdirlight("7", light));
         }
         light = rtn.SouthLightGroup.getPassageStatus(4) ? "1" : "0";
         if (light.equals("0")) {
           al.add(getdirlight("7", light));
         }
         light = rtn.SouthLightGroup.getPassageStatus(5) ? "1" : "0";
         if (light.equals("0")) {
           al.add(getdirlight("7", light));
         }
         light = rtn.SouthLightGroup.getPassageStatus(6) ? "1" : "0";
         if (light.equals("0")) {
           al.add(getdirlight("7", light));
         }
 
         light = rtn.WestLightGroup.getPassageStatus(1) ? "1" : "0";
         if (light.equals("0")) {
           al.add(getdirlight("A", light));
         }
         light = rtn.WestLightGroup.getPassageStatus(2) ? "1" : "0";
         if (light.equals("0")) {
           al.add(getdirlight("A", light));
         }
         light = rtn.WestLightGroup.getPassageStatus(3) ? "1" : "0";
         if (light.equals("0")) {
           al.add(getdirlight("A", light));
         }
         light = rtn.WestLightGroup.getPassageStatus(4) ? "1" : "0";
         if (light.equals("0")) {
           al.add(getdirlight("A", light));
         }
         light = rtn.WestLightGroup.getPassageStatus(5) ? "1" : "0";
         if (light.equals("0")) {
           al.add(getdirlight("A", light));
         }
         light = rtn.WestLightGroup.getPassageStatus(6) ? "1" : "0";
         if (light.equals("0")) {
           al.add(getdirlight("A", light));
         }
 
         rtnmap.put("iscoor", Boolean.valueOf(rtn.CoordinationPhase));
         rtnmap.put("rows", al);
         rtnmap.put("success", "ok");
       } else {
         rtnmap.put("status", "3");
         rtnmap.put("success", "");
       }
     } catch (Exception e) {
       rtnmap.put("status", "3");
       rtnmap.put("success", "");
     }
 
     this.resultObj = new JSONObject(rtnmap);
     setResultObj(this.resultObj);
 
     return "connect";
   }
 
   public String WriteSignalPriorityControl() throws Exception
   {
     Boolean issuccess = Boolean.valueOf(false);
     try {
       int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
       Connect(Integer.valueOf(id));
 
       List arrlist = new SignalControlSeqService().FindBySingalId(Integer.valueOf(id));
       ownControlPriorityEntry ControlPriority = new ownControlPriorityEntry();
       ControlPriority.ConfigurationHRCD = ((Signalcontrolseq)arrlist.get(16)).getAvailable().equals("1");
       ControlPriority.EnabledHRCD = ((Signalcontrolseq)arrlist.get(16)).getAvailable().equals("1");
       if ((ControlPriority.ConfigurationHRCD) && (ControlPriority.EnabledHRCD)) {
         for (int i = 0; i < arrlist.size(); i++) {
           Signalcontrolseq model = (Signalcontrolseq)arrlist.get(i);
           switch (i + 1) { case 1:
             ControlPriority.Role1 = (model.getAvailable().equals("1") ? model.getSeq().intValue() : 0); break;
           case 2:
             ControlPriority.Role2 = (model.getAvailable().equals("1") ? model.getSeq().intValue() : 0); break;
           case 3:
             ControlPriority.Role3 = (model.getAvailable().equals("1") ? model.getSeq().intValue() : 0); break;
           case 4:
             ControlPriority.Role4 = (model.getAvailable().equals("1") ? model.getSeq().intValue() : 0); break;
           case 5:
             ControlPriority.Role5 = (model.getAvailable().equals("1") ? model.getSeq().intValue() : 0); break;
           case 6:
             ControlPriority.Role6 = (model.getAvailable().equals("1") ? model.getSeq().intValue() : 0); break;
           case 7:
             ControlPriority.Role7 = (model.getAvailable().equals("1") ? model.getSeq().intValue() : 0); break;
           case 8:
             ControlPriority.Role8 = (model.getAvailable().equals("1") ? model.getSeq().intValue() : 0); break;
           case 9:
             ControlPriority.Role9 = (model.getAvailable().equals("1") ? model.getSeq().intValue() : 0); break;
           case 10:
             ControlPriority.Role10 = (model.getAvailable().equals("1") ? model.getSeq().intValue() : 0); break;
           case 11:
             ControlPriority.Role11 = (model.getAvailable().equals("1") ? model.getSeq().intValue() : 0); break;
           case 12:
             ControlPriority.Role12 = (model.getAvailable().equals("1") ? model.getSeq().intValue() : 0); break;
           case 13:
             ControlPriority.Role13 = (model.getAvailable().equals("1") ? model.getSeq().intValue() : 0); break;
           case 14:
             ControlPriority.Role14 = (model.getAvailable().equals("1") ? model.getSeq().intValue() : 0); }
         }
       }
       else {
         ControlPriority.Role1 = 0;
         ControlPriority.Role2 = 0;
         ControlPriority.Role3 = 0;
         ControlPriority.Role4 = 0;
         ControlPriority.Role5 = 0;
         ControlPriority.Role6 = 0;
         ControlPriority.Role7 = 0;
         ControlPriority.Role8 = 0;
         ControlPriority.Role9 = 0;
         ControlPriority.Role10 = 0;
         ControlPriority.Role11 = 0;
         ControlPriority.Role12 = 0;
         ControlPriority.Role13 = 0;
         ControlPriority.Role14 = 0;
       }
 
       ownControlPriorityAnswer rtn = this.signal.setControlPriority(ControlPriority);
       if (rtn.getSucceed())
         issuccess = Boolean.valueOf(true);
     }
     catch (Exception e) {
       issuccess = Boolean.valueOf(false);
     }
 
     Map rtnmap = new HashMap();
     rtnmap.put("success", issuccess.booleanValue() ? "ok" : "");
 
     this.resultObj = new JSONObject(rtnmap);
     setResultObj(this.resultObj);
 
     return "connect";
   }
 
   public String ReadSignalPriorityControl() throws Exception {
     Boolean issuccess = Boolean.valueOf(false);
     try {
       int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
       Connect(Integer.valueOf(id));
 
       List arrlist = new SignalControlSeqService().FindBySingalId(Integer.valueOf(id));
       ownControlPriorityEntry rtn = this.signal.getControlPriority();
       issuccess = Boolean.valueOf(rtn.getSucceed());
       for (int i = 0; i < arrlist.size(); i++)
         switch (i + 1) { case 1:
           ((Signalcontrolseq)arrlist.get(i)).setAvailable(rtn.Role1 > 0 ? "1" : "0");
           ((Signalcontrolseq)arrlist.get(i)).setSeq(Integer.valueOf(rtn.Role1));
           break;
         case 2:
           ((Signalcontrolseq)arrlist.get(i)).setAvailable(rtn.Role2 > 0 ? "1" : "0");
           ((Signalcontrolseq)arrlist.get(i)).setSeq(Integer.valueOf(rtn.Role2));
           break;
         case 3:
           ((Signalcontrolseq)arrlist.get(i)).setAvailable(rtn.Role3 > 0 ? "1" : "0");
           ((Signalcontrolseq)arrlist.get(i)).setSeq(Integer.valueOf(rtn.Role3));
           break;
         case 4:
           ((Signalcontrolseq)arrlist.get(i)).setAvailable(rtn.Role4 > 0 ? "1" : "0");
           ((Signalcontrolseq)arrlist.get(i)).setSeq(Integer.valueOf(rtn.Role4));
           break;
         case 5:
           ((Signalcontrolseq)arrlist.get(i)).setAvailable(rtn.Role5 > 0 ? "1" : "0");
           ((Signalcontrolseq)arrlist.get(i)).setSeq(Integer.valueOf(rtn.Role5));
           break;
         case 6:
           ((Signalcontrolseq)arrlist.get(i)).setAvailable(rtn.Role6 > 0 ? "1" : "0");
           ((Signalcontrolseq)arrlist.get(i)).setSeq(Integer.valueOf(rtn.Role6));
           break;
         case 7:
           ((Signalcontrolseq)arrlist.get(i)).setAvailable(rtn.Role7 > 0 ? "1" : "0");
           ((Signalcontrolseq)arrlist.get(i)).setSeq(Integer.valueOf(rtn.Role7));
           break;
         case 8:
           ((Signalcontrolseq)arrlist.get(i)).setAvailable(rtn.Role8 > 0 ? "1" : "0");
           ((Signalcontrolseq)arrlist.get(i)).setSeq(Integer.valueOf(rtn.Role8));
           break;
         case 9:
           ((Signalcontrolseq)arrlist.get(i)).setAvailable(rtn.Role9 > 0 ? "1" : "0");
           ((Signalcontrolseq)arrlist.get(i)).setSeq(Integer.valueOf(rtn.Role9));
           break;
         case 10:
           ((Signalcontrolseq)arrlist.get(i)).setAvailable(rtn.Role10 > 0 ? "1" : "0");
           ((Signalcontrolseq)arrlist.get(i)).setSeq(Integer.valueOf(rtn.Role10));
           break;
         case 11:
           ((Signalcontrolseq)arrlist.get(i)).setAvailable(rtn.Role11 > 0 ? "1" : "0");
           ((Signalcontrolseq)arrlist.get(i)).setSeq(Integer.valueOf(rtn.Role11));
           break;
         case 12:
           ((Signalcontrolseq)arrlist.get(i)).setAvailable(rtn.Role12 > 0 ? "1" : "0");
           ((Signalcontrolseq)arrlist.get(i)).setSeq(Integer.valueOf(rtn.Role12));
           break;
         case 13:
           ((Signalcontrolseq)arrlist.get(i)).setAvailable(rtn.Role13 > 0 ? "1" : "0");
           ((Signalcontrolseq)arrlist.get(i)).setSeq(Integer.valueOf(rtn.Role13));
           break;
         case 14:
           ((Signalcontrolseq)arrlist.get(i)).setAvailable(rtn.Role14 > 0 ? "1" : "0");
           ((Signalcontrolseq)arrlist.get(i)).setSeq(Integer.valueOf(rtn.Role14));
           break;
         case 17:
           ((Signalcontrolseq)arrlist.get(i)).setAvailable((rtn.ConfigurationHRCD) && (rtn.EnabledHRCD) ? "1" : "0");
         case 15:
         case 16:
         }
       new SignalControlSeqService().Update(arrlist);
     } catch (Exception e) {
       issuccess = Boolean.valueOf(false);
     }
 
     Map rtnmap = new HashMap();
     rtnmap.put("success", issuccess.booleanValue() ? "ok" : "");
 
     this.resultObj = new JSONObject(rtnmap);
     setResultObj(this.resultObj);
 
     return "connect";
   }
 
   public String ReadControlSchemeList() throws Exception {
     int mode = Integer.valueOf(ServletActionContext.getRequest().getParameter("MODE")).intValue();
     int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
 
     Connect(Integer.valueOf(id));
     ownControlSchemeListEntry rtn = this.signal.getControlSchemeList(ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.IndexOf(mode));
     ArrayList al = new ArrayList();
     Map rtnmap = new HashMap();
     for (int i = 0; i < rtn.SchemeCount; i++) {
       Map m = new HashMap();
       m.put("SchemeNo", Integer.valueOf(((ownControlSchemeListEntry.ownScheme)rtn.Schemes.get(i)).SchemeNo));
       m.put("SchemeControlMode", Integer.valueOf(((ownControlSchemeListEntry.ownScheme)rtn.Schemes.get(i)).SchemeControlMode.getIndex()));
       al.add(m);
     }
     rtnmap.put("total", Integer.valueOf(al.size()));
     rtnmap.put("rows", al);
 
     this.resultObj = new JSONObject(rtnmap);
     setResultObj(this.resultObj);
     System.out.println(this.resultObj);
     return "connect";
   }
 
   public String ReadTrainPriorityControl() throws Exception {
     boolean isSuccess = true;
     Map data = new HashMap();
     int id = Integer.valueOf(ServletActionContext.getRequest()
       .getParameter("SIGID")).intValue();
 
     Connect(Integer.valueOf(id));
     Map rtnmap = new HashMap();
     ArrayList al = new ArrayList();
     ownTrainPriorityControlEntry rtn = this.signal.getTrainPriorityControl();
     if (rtn.getSucceed())
     {
       rtnmap.put("trainPriorityConfigurationed", Boolean.valueOf(rtn.TrainPriorityConfigurationed));
       rtnmap.put("TrainPriorityEnabled", Boolean.valueOf(rtn.TrainPriorityEnabled));
 
       for (int i = 0; i < rtn.trainSchemes.size(); i++) {
         Map m = new HashMap();
         m.put("trainschemeBefore", ((ownTrainPriorityControlEntry.trainScheme)rtn.trainSchemes.elementAt(i)).trainschemeBefore);
         m.put("trainschemeIng", ((ownTrainPriorityControlEntry.trainScheme)rtn.trainSchemes.elementAt(i)).trainschemeIng);
         m.put("trainschemeAfter", ((ownTrainPriorityControlEntry.trainScheme)rtn.trainSchemes.elementAt(i)).trainschemeAfter);
         al.add(m);
       }
 
       rtnmap.put("rows", al);
 
       rtnmap.put("success", "ok");
     }
     else
     {
       rtnmap.put("success", "");
     }
 
     this.resultObj = new JSONObject(rtnmap);
     System.out.println(this.resultObj);
     setResultObj(this.resultObj);
 
     return "connect";
   }
 
   public String WriteTrainPriorityControlSb()
     throws Exception
   {

		Boolean issuccess = true;
		try {
			int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID"));
			Connect(id);
			resultObj = JSONObject.parseObject(getJsonObjects());
			Map map = new HashMap();
			for (Iterator iter = resultObj.keySet().iterator(); iter.hasNext();) {
				String key = (String) iter.next();
				map.put(key, resultObj.get(key));
			}
			JSONArray array = JSONArray.parseArray(map.get("scheme").toString());
			ownTrainPriorityControlEntry TrainPriorityControl = new ownTrainPriorityControlEntry();
			if(map.get("trainconfigured").toString().equals("1"))TrainPriorityControl.TrainPriorityConfigurationed = true; else TrainPriorityControl.TrainPriorityConfigurationed = false;
			if(map.get("trainenabled").toString().equals("1"))TrainPriorityControl.TrainPriorityEnabled = true; else TrainPriorityControl.TrainPriorityEnabled = false;
			//TrainPriorityControl.TrainPriorityEnabled = true;
			for (Iterator iter = array.iterator(); iter.hasNext();) {
				JSONObject jsonObject = (JSONObject) iter.next();
				for (int i = 1; i < 19; i++) {
					trainScheme s = TrainPriorityControl.newtrainScheme();
					s.trainschemeBefore = jsonObject.getInteger("schemeb" + i);
					;
					s.trainschemeIng = jsonObject.getInteger("schemei" + i);
					;
					s.trainschemeAfter = jsonObject.getInteger("schemea" + i);
					;
					TrainPriorityControl.trainSchemes.add(s);
				}

			}

			/*
			 * int[] DetectionChannel = new int[4] ; DetectionChannel[0] =
			 * detectionChannel; DetectionChannel[1] = detectionChanne2;
			 * DetectionChannel[2] = detectionChanne3; DetectionChannel[3] =
			 * detectionChanne4;
			 * TrainPriorityControl.DetectionChannel=DetectionChannel;
			 */
			if (signal.setTrainPriorityControl(TrainPriorityControl)
					.getSucceed() == false) {
				issuccess = false;
			}
			;
		} catch (Exception e) {
			issuccess = false;
		}
		Map rtnmap = new HashMap();
		rtnmap.put("success", issuccess == true ? "ok" : "");

		resultObj = new JSONObject(rtnmap);
		setResultObj(resultObj);

		return "connect";
   }
 
   public String WriteBusPriorityControl()
     throws Exception
   {
		/* 10591 */Boolean issuccess = true;
		try {
			int id = Integer.valueOf(ServletActionContext.getRequest()
					.getParameter("SIGID"));
			int controlmode = Integer.valueOf(ServletActionContext.getRequest()
					.getParameter("controlmode"));

			Connect(id);

			ownBusPriorityControlEntry BusPriorityControl = new ownBusPriorityControlEntry();
			ownCrossingReleaseDirection control = ownCrossingReleaseDirection.Cancel;

			control = controlmode == 1 ? ownCrossingReleaseDirection.NorthStraight
					: control;
			control = controlmode == 1 ? ownCrossingReleaseDirection.NorthTurnLeft
					: control;
			control = controlmode == 1 ? ownCrossingReleaseDirection.NorthTurnRight
					: control;
			control = controlmode == 1 ? ownCrossingReleaseDirection.NorthTurnRound
					: control;

			control = controlmode == 1 ? ownCrossingReleaseDirection.EastStraight
					: control;
			control = controlmode == 1 ? ownCrossingReleaseDirection.EastTurnLeft
					: control;
			control = controlmode == 1 ? ownCrossingReleaseDirection.EastTurnRight
					: control;
			control = controlmode == 1 ? ownCrossingReleaseDirection.EastTurnRound
					: control;

			control = controlmode == 1 ? ownCrossingReleaseDirection.SouthStraight
					: control;
			control = controlmode == 1 ? ownCrossingReleaseDirection.WestTurnLeft
					: control;
			control = controlmode == 1 ? ownCrossingReleaseDirection.SouthTurnRight
					: control;
			control = controlmode == 1 ? ownCrossingReleaseDirection.SouthTurnRound
					: control;

			control = controlmode == 1 ? ownCrossingReleaseDirection.WestStraight
					: control;
			control = controlmode == 1 ? ownCrossingReleaseDirection.WestTurnLeft
					: control;
			control = controlmode == 1 ? ownCrossingReleaseDirection.WestTurnRight
					: control;
			control = controlmode == 1 ? ownCrossingReleaseDirection.WestTurnRound
					: control;

			// BusPriorityControl.CrossingReleaseDirection = control;

			if (signal.setBusPriorityControl(BusPriorityControl).getSucceed() == false) {
				issuccess = false;
			}
			;
		} catch (Exception e) {
			issuccess = false;
		}
		Map rtnmap = new HashMap();
		rtnmap.put("success", issuccess == true ? "ok" : "");

		resultObj = new JSONObject(rtnmap);
		setResultObj(resultObj);

		// core.Close();
		return "connect";
   }
 
   public String WriteHandPriorityControl()
     throws Exception
   {
     Boolean issuccess = Boolean.valueOf(true);
     try {
       int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
       int controlmode = Integer.valueOf(ServletActionContext.getRequest().getParameter("controlmode")).intValue();
       int level = Integer.valueOf(ServletActionContext.getRequest().getParameter("prioritylevel")).intValue();
 
       Connect(Integer.valueOf(id));
 
       ownHandheldRemoteControlEntry HandheldRemoteControl = new ownHandheldRemoteControlEntry();
       ownBusPriorityControlEntry.ownCrossingReleaseDirection control = ownBusPriorityControlEntry.ownCrossingReleaseDirection.Cancel;
 
       control = controlmode == 1 ? ownBusPriorityControlEntry.ownCrossingReleaseDirection.NorthStraight : control;
       control = controlmode == 1 ? ownBusPriorityControlEntry.ownCrossingReleaseDirection.NorthTurnLeft : control;
       control = controlmode == 1 ? ownBusPriorityControlEntry.ownCrossingReleaseDirection.NorthTurnRight : control;
       control = controlmode == 1 ? ownBusPriorityControlEntry.ownCrossingReleaseDirection.NorthTurnRound : control;
 
       control = controlmode == 1 ? ownBusPriorityControlEntry.ownCrossingReleaseDirection.EastStraight : control;
       control = controlmode == 1 ? ownBusPriorityControlEntry.ownCrossingReleaseDirection.EastTurnLeft : control;
       control = controlmode == 1 ? ownBusPriorityControlEntry.ownCrossingReleaseDirection.EastTurnRight : control;
       control = controlmode == 1 ? ownBusPriorityControlEntry.ownCrossingReleaseDirection.EastTurnRound : control;
 
       control = controlmode == 1 ? ownBusPriorityControlEntry.ownCrossingReleaseDirection.SouthStraight : control;
       control = controlmode == 1 ? ownBusPriorityControlEntry.ownCrossingReleaseDirection.WestTurnLeft : control;
       control = controlmode == 1 ? ownBusPriorityControlEntry.ownCrossingReleaseDirection.SouthTurnRight : control;
       control = controlmode == 1 ? ownBusPriorityControlEntry.ownCrossingReleaseDirection.SouthTurnRound : control;
 
       control = controlmode == 1 ? ownBusPriorityControlEntry.ownCrossingReleaseDirection.WestStraight : control;
       control = controlmode == 1 ? ownBusPriorityControlEntry.ownCrossingReleaseDirection.WestTurnLeft : control;
       control = controlmode == 1 ? ownBusPriorityControlEntry.ownCrossingReleaseDirection.WestTurnRight : control;
       control = controlmode == 1 ? ownBusPriorityControlEntry.ownCrossingReleaseDirection.WestTurnRound : control;
 
       HandheldRemoteControl.CrossingReleaseDirection = control;
       HandheldRemoteControl.PriorityLevel = level;
 
       if (!this.signal.setHandheldRemoteControl(HandheldRemoteControl).getSucceed())
         issuccess = Boolean.valueOf(false);
     }
     catch (Exception e) {
       issuccess = Boolean.valueOf(false);
     }
 
     Map rtnmap = new HashMap();
     rtnmap.put("success", issuccess.booleanValue() ? "ok" : "");
 
     this.resultObj = new JSONObject(rtnmap);
     setResultObj(this.resultObj);
 
     return "connect";
   }
 
   public String ReadSerialNumber()
     throws Exception
   {
     int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
     String IP = "";
     if (ServletActionContext.getRequest().getParameter("IP") != null) {
       IP = ServletActionContext.getRequest().getParameter("IP").toString();
     }
     if (IP.equals(""))
       Connect(Integer.valueOf(id));
     else {
       ConnectByIP(IP);
     }
     System.out.println("ReadSerialNumber sigid = "+id);
     Map rtnmap = new HashMap();
     ownSerialNumberEntry rtn = this.signal.getSerialNum();
     if (rtn.getSucceed()) {
       rtnmap.put("masterControlBoradNO", rtn.masterControlBoradNO);
       rtnmap.put("outputBoradNO1", rtn.outputBoradNO1);
       rtnmap.put("outputBoradNO2", rtn.outputBoradNO2);
       rtnmap.put("outputBoradNO3", rtn.outputBoradNO3);
       rtnmap.put("outputBoradNO4", rtn.outputBoradNO4);
       rtnmap.put("faultDetectionNO", rtn.faultDetectionNO);
       rtnmap.put("collectionBoardNO", rtn.collectionBoardNO);
 
       rtnmap.put("success", "ok");
     } else {
       rtnmap.put("success", "");
     }
 
     this.resultObj = new JSONObject(rtnmap);
     setResultObj(this.resultObj);
 
     return "connect";
   }
 
   public String ReadLightChannel() throws Exception
   {
     int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
     String IP = "";
     if (ServletActionContext.getRequest().getParameter("IP") != null) {
       IP = ServletActionContext.getRequest().getParameter("IP").toString();
     }
     if (IP.equals(""))
       Connect(Integer.valueOf(id));
     else {
       ConnectByIP(IP);
     }
 
     Map rtnmap = new HashMap();
 
     ownOutputStatusEntry rtn = this.signal.getOutputStatus();
 
     if (rtn.getSucceed())
     {
       ArrayList al = new ArrayList();
 
       Map m1 = new HashMap();
       Integer lightstatus = Integer.valueOf(6);
       if (rtn.NorthStraight.getGreenStatus())
         lightstatus = Integer.valueOf(3);
       else if (rtn.NorthStraight.getGreenFlashStatus()) {
         lightstatus = Integer.valueOf(5);
       }
 
       if (rtn.NorthStraight.getYellowFlashStatus())
         lightstatus = Integer.valueOf(4);
       else if (rtn.NorthStraight.getYellowStatus()) {
         lightstatus = Integer.valueOf(2);
       }
 
       if (rtn.NorthStraight.getRedFlashStatus())
         lightstatus = Integer.valueOf(7);
       else if (rtn.NorthStraight.getRedStatus()) {
         lightstatus = Integer.valueOf(1);
       }
 
       m1.put("light", Integer.valueOf(1));
       m1.put("lightstatus", lightstatus);
       al.add(m1);
 
       Map m2 = new HashMap();
       lightstatus = Integer.valueOf(6);
       if (rtn.NorthTurnLeft.getGreenStatus())
         lightstatus = Integer.valueOf(3);
       else if (rtn.NorthTurnLeft.getGreenFlashStatus()) {
         lightstatus = Integer.valueOf(5);
       }
 
       if (rtn.NorthTurnLeft.getYellowFlashStatus())
         lightstatus = Integer.valueOf(4);
       else if (rtn.NorthTurnLeft.getYellowStatus()) {
         lightstatus = Integer.valueOf(2);
       }
 
       if (rtn.NorthTurnLeft.getRedFlashStatus())
         lightstatus = Integer.valueOf(7);
       else if (rtn.NorthTurnLeft.getRedStatus()) {
         lightstatus = Integer.valueOf(1);
       }
 
       m2.put("light", Integer.valueOf(2));
       m2.put("lightstatus", lightstatus);
       al.add(m2);
 
       Map m3 = new HashMap();
       lightstatus = Integer.valueOf(6);
       if (rtn.NorthTurnRight.getGreenStatus())
         lightstatus = Integer.valueOf(3);
       else if (rtn.NorthTurnRight.getGreenFlashStatus()) {
         lightstatus = Integer.valueOf(5);
       }
 
       if (rtn.NorthTurnRight.getYellowFlashStatus())
         lightstatus = Integer.valueOf(4);
       else if (rtn.NorthTurnRight.getYellowStatus()) {
         lightstatus = Integer.valueOf(2);
       }
 
       if (rtn.NorthTurnRight.getRedFlashStatus())
         lightstatus = Integer.valueOf(7);
       else if (rtn.NorthTurnRight.getRedStatus()) {
         lightstatus = Integer.valueOf(1);
       }
 
       m3.put("light", Integer.valueOf(3));
       m3.put("lightstatus", lightstatus);
       al.add(m3);
 
       Map m4 = new HashMap();
       lightstatus = Integer.valueOf(6);
       if (rtn.NorthSidewalk.getGreenStatus())
         lightstatus = Integer.valueOf(3);
       else if (rtn.NorthSidewalk.getGreenFlashStatus()) {
         lightstatus = Integer.valueOf(5);
       }
 
       if (rtn.NorthSidewalk.getYellowFlashStatus())
         lightstatus = Integer.valueOf(4);
       else if (rtn.NorthSidewalk.getYellowStatus()) {
         lightstatus = Integer.valueOf(2);
       }
 
       if (rtn.NorthSidewalk.getRedFlashStatus())
         lightstatus = Integer.valueOf(7);
       else if (rtn.NorthSidewalk.getRedStatus()) {
         lightstatus = Integer.valueOf(1);
       }
 
       m4.put("light", Integer.valueOf(4));
       m4.put("lightstatus", lightstatus);
       al.add(m4);
 
       Map m5 = new HashMap();
       lightstatus = Integer.valueOf(6);
       if (rtn.NorthNonMotorized.getGreenStatus())
         lightstatus = Integer.valueOf(3);
       else if (rtn.NorthNonMotorized.getGreenFlashStatus()) {
         lightstatus = Integer.valueOf(5);
       }
 
       if (rtn.NorthNonMotorized.getYellowFlashStatus())
         lightstatus = Integer.valueOf(4);
       else if (rtn.NorthNonMotorized.getYellowStatus()) {
         lightstatus = Integer.valueOf(2);
       }
 
       if (rtn.NorthNonMotorized.getRedFlashStatus())
         lightstatus = Integer.valueOf(7);
       else if (rtn.NorthNonMotorized.getRedStatus()) {
         lightstatus = Integer.valueOf(1);
       }
 
       m5.put("light", Integer.valueOf(5));
       m5.put("lightstatus", lightstatus);
       al.add(m5);
 
       Map m6 = new HashMap();
       lightstatus = Integer.valueOf(6);
       if (rtn.NorthTurnRound.getGreenStatus())
         lightstatus = Integer.valueOf(3);
       else if (rtn.NorthTurnRound.getGreenFlashStatus()) {
         lightstatus = Integer.valueOf(5);
       }
 
       if (rtn.NorthTurnRound.getYellowFlashStatus())
         lightstatus = Integer.valueOf(4);
       else if (rtn.NorthTurnRound.getYellowStatus()) {
         lightstatus = Integer.valueOf(2);
       }
 
       if (rtn.NorthTurnRound.getRedFlashStatus())
         lightstatus = Integer.valueOf(7);
       else if (rtn.NorthTurnRound.getRedStatus()) {
         lightstatus = Integer.valueOf(1);
       }
 
       m6.put("light", Integer.valueOf(6));
       m6.put("lightstatus", lightstatus);
       al.add(m6);
 
       Map m7 = new HashMap();
       lightstatus = Integer.valueOf(6);
       if (rtn.NorthExtend1.getGreenStatus())
         lightstatus = Integer.valueOf(3);
       else if (rtn.NorthExtend1.getGreenFlashStatus()) {
         lightstatus = Integer.valueOf(5);
       }
 
       if (rtn.NorthExtend1.getYellowFlashStatus())
         lightstatus = Integer.valueOf(4);
       else if (rtn.NorthExtend1.getYellowStatus()) {
         lightstatus = Integer.valueOf(2);
       }
 
       if (rtn.NorthExtend1.getRedFlashStatus())
         lightstatus = Integer.valueOf(7);
       else if (rtn.NorthExtend1.getRedStatus()) {
         lightstatus = Integer.valueOf(1);
       }
 
       m7.put("light", Integer.valueOf(7));
       m7.put("lightstatus", lightstatus);
       al.add(m7);
 
       Map m8 = new HashMap();
       lightstatus = Integer.valueOf(6);
       if (rtn.NorthExtend2.getGreenStatus())
         lightstatus = Integer.valueOf(3);
       else if (rtn.NorthExtend2.getGreenFlashStatus()) {
         lightstatus = Integer.valueOf(5);
       }
 
       if (rtn.NorthExtend2.getYellowFlashStatus())
         lightstatus = Integer.valueOf(4);
       else if (rtn.NorthExtend2.getYellowStatus()) {
         lightstatus = Integer.valueOf(2);
       }
 
       if (rtn.NorthExtend2.getRedFlashStatus())
         lightstatus = Integer.valueOf(7);
       else if (rtn.NorthExtend2.getRedStatus()) {
         lightstatus = Integer.valueOf(1);
       }
 
       m8.put("light", Integer.valueOf(8));
       m8.put("lightstatus", lightstatus);
       al.add(m8);
 
       Map m9 = new HashMap();
       lightstatus = Integer.valueOf(6);
       if (rtn.EastStraight.getGreenStatus())
         lightstatus = Integer.valueOf(3);
       else if (rtn.EastStraight.getGreenFlashStatus()) {
         lightstatus = Integer.valueOf(5);
       }
 
       if (rtn.EastStraight.getYellowFlashStatus())
         lightstatus = Integer.valueOf(4);
       else if (rtn.EastStraight.getYellowStatus()) {
         lightstatus = Integer.valueOf(2);
       }
 
       if (rtn.EastStraight.getRedFlashStatus())
         lightstatus = Integer.valueOf(7);
       else if (rtn.EastStraight.getRedStatus()) {
         lightstatus = Integer.valueOf(1);
       }
 
       m9.put("light", Integer.valueOf(9));
       m9.put("lightstatus", lightstatus);
       al.add(m9);
 
       Map m10 = new HashMap();
       lightstatus = Integer.valueOf(6);
       if (rtn.EastTurnLeft.getGreenStatus())
         lightstatus = Integer.valueOf(3);
       else if (rtn.EastTurnLeft.getGreenFlashStatus()) {
         lightstatus = Integer.valueOf(5);
       }
 
       if (rtn.EastTurnLeft.getYellowFlashStatus())
         lightstatus = Integer.valueOf(4);
       else if (rtn.EastTurnLeft.getYellowStatus()) {
         lightstatus = Integer.valueOf(2);
       }
 
       if (rtn.EastTurnLeft.getRedFlashStatus())
         lightstatus = Integer.valueOf(7);
       else if (rtn.EastTurnLeft.getRedStatus()) {
         lightstatus = Integer.valueOf(1);
       }
 
       m10.put("light", Integer.valueOf(10));
       m10.put("lightstatus", lightstatus);
       al.add(m10);
 
       Map m11 = new HashMap();
       lightstatus = Integer.valueOf(6);
       if (rtn.EastTurnRight.getGreenStatus())
         lightstatus = Integer.valueOf(3);
       else if (rtn.EastTurnRight.getGreenFlashStatus()) {
         lightstatus = Integer.valueOf(5);
       }
 
       if (rtn.EastTurnRight.getYellowFlashStatus())
         lightstatus = Integer.valueOf(4);
       else if (rtn.EastTurnRight.getYellowStatus()) {
         lightstatus = Integer.valueOf(2);
       }
 
       if (rtn.EastTurnRight.getRedFlashStatus())
         lightstatus = Integer.valueOf(7);
       else if (rtn.EastTurnRight.getRedStatus()) {
         lightstatus = Integer.valueOf(1);
       }
 
       m11.put("light", Integer.valueOf(11));
       m11.put("lightstatus", lightstatus);
       al.add(m11);
 
       Map m12 = new HashMap();
       lightstatus = Integer.valueOf(6);
       if (rtn.EastSidewalk.getGreenStatus())
         lightstatus = Integer.valueOf(3);
       else if (rtn.EastSidewalk.getGreenFlashStatus()) {
         lightstatus = Integer.valueOf(5);
       }
 
       if (rtn.EastSidewalk.getYellowFlashStatus())
         lightstatus = Integer.valueOf(4);
       else if (rtn.EastSidewalk.getYellowStatus()) {
         lightstatus = Integer.valueOf(2);
       }
 
       if (rtn.EastSidewalk.getRedFlashStatus())
         lightstatus = Integer.valueOf(7);
       else if (rtn.EastSidewalk.getRedStatus()) {
         lightstatus = Integer.valueOf(1);
       }
 
       m12.put("light", Integer.valueOf(12));
       m12.put("lightstatus", lightstatus);
       al.add(m12);
 
       Map m13 = new HashMap();
       lightstatus = Integer.valueOf(6);
       if (rtn.EastNonMotorized.getGreenStatus())
         lightstatus = Integer.valueOf(3);
       else if (rtn.EastNonMotorized.getGreenFlashStatus()) {
         lightstatus = Integer.valueOf(5);
       }
 
       if (rtn.EastNonMotorized.getYellowFlashStatus())
         lightstatus = Integer.valueOf(4);
       else if (rtn.EastNonMotorized.getYellowStatus()) {
         lightstatus = Integer.valueOf(2);
       }
 
       if (rtn.EastNonMotorized.getRedFlashStatus())
         lightstatus = Integer.valueOf(7);
       else if (rtn.EastNonMotorized.getRedStatus()) {
         lightstatus = Integer.valueOf(1);
       }
 
       m13.put("light", Integer.valueOf(13));
       m13.put("lightstatus", lightstatus);
       al.add(m13);
 
       Map m14 = new HashMap();
       lightstatus = Integer.valueOf(6);
       if (rtn.EastTurnRound.getGreenStatus())
         lightstatus = Integer.valueOf(3);
       else if (rtn.EastTurnRound.getGreenFlashStatus()) {
         lightstatus = Integer.valueOf(5);
       }
 
       if (rtn.EastTurnRound.getYellowFlashStatus())
         lightstatus = Integer.valueOf(4);
       else if (rtn.EastTurnRound.getYellowStatus()) {
         lightstatus = Integer.valueOf(2);
       }
 
       if (rtn.EastTurnRound.getRedFlashStatus())
         lightstatus = Integer.valueOf(7);
       else if (rtn.EastTurnRound.getRedStatus()) {
         lightstatus = Integer.valueOf(1);
       }
 
       m14.put("light", Integer.valueOf(14));
       m14.put("lightstatus", lightstatus);
       al.add(m14);
 
       Map m15 = new HashMap();
       lightstatus = Integer.valueOf(6);
       if (rtn.EastExtend1.getGreenStatus())
         lightstatus = Integer.valueOf(3);
       else if (rtn.EastExtend1.getGreenFlashStatus()) {
         lightstatus = Integer.valueOf(5);
       }
 
       if (rtn.EastExtend1.getYellowFlashStatus())
         lightstatus = Integer.valueOf(4);
       else if (rtn.EastExtend1.getYellowStatus()) {
         lightstatus = Integer.valueOf(2);
       }
 
       if (rtn.EastExtend1.getRedFlashStatus())
         lightstatus = Integer.valueOf(7);
       else if (rtn.EastExtend1.getRedStatus()) {
         lightstatus = Integer.valueOf(1);
       }
 
       m15.put("light", Integer.valueOf(15));
       m15.put("lightstatus", lightstatus);
       al.add(m15);
 
       Map m16 = new HashMap();
       lightstatus = Integer.valueOf(6);
       if (rtn.EastExtend2.getGreenStatus())
         lightstatus = Integer.valueOf(3);
       else if (rtn.EastExtend2.getGreenFlashStatus()) {
         lightstatus = Integer.valueOf(5);
       }
 
       if (rtn.EastExtend2.getYellowFlashStatus())
         lightstatus = Integer.valueOf(4);
       else if (rtn.EastExtend2.getYellowStatus()) {
         lightstatus = Integer.valueOf(2);
       }
 
       if (rtn.EastExtend2.getRedFlashStatus())
         lightstatus = Integer.valueOf(7);
       else if (rtn.EastExtend2.getRedStatus()) {
         lightstatus = Integer.valueOf(1);
       }
 
       m16.put("light", Integer.valueOf(16));
       m16.put("lightstatus", lightstatus);
       al.add(m16);
 
       Map m17 = new HashMap();
       lightstatus = Integer.valueOf(6);
       if (rtn.SouthStraight.getGreenStatus())
         lightstatus = Integer.valueOf(3);
       else if (rtn.SouthStraight.getGreenFlashStatus()) {
         lightstatus = Integer.valueOf(5);
       }
 
       if (rtn.SouthStraight.getYellowFlashStatus())
         lightstatus = Integer.valueOf(4);
       else if (rtn.SouthStraight.getYellowStatus()) {
         lightstatus = Integer.valueOf(2);
       }
 
       if (rtn.SouthStraight.getRedFlashStatus())
         lightstatus = Integer.valueOf(7);
       else if (rtn.SouthStraight.getRedStatus()) {
         lightstatus = Integer.valueOf(1);
       }
 
       m17.put("light", Integer.valueOf(17));
       m17.put("lightstatus", lightstatus);
       al.add(m17);
 
       Map m18 = new HashMap();
       lightstatus = Integer.valueOf(6);
       if (rtn.SouthTurnLeft.getGreenStatus())
         lightstatus = Integer.valueOf(3);
       else if (rtn.SouthTurnLeft.getGreenFlashStatus()) {
         lightstatus = Integer.valueOf(5);
       }
 
       if (rtn.SouthTurnLeft.getYellowFlashStatus())
         lightstatus = Integer.valueOf(4);
       else if (rtn.SouthTurnLeft.getYellowStatus()) {
         lightstatus = Integer.valueOf(2);
       }
 
       if (rtn.SouthTurnLeft.getRedFlashStatus())
         lightstatus = Integer.valueOf(7);
       else if (rtn.SouthTurnLeft.getRedStatus()) {
         lightstatus = Integer.valueOf(1);
       }
 
       m18.put("light", Integer.valueOf(18));
       m18.put("lightstatus", lightstatus);
       al.add(m18);
 
       Map m19 = new HashMap();
       lightstatus = Integer.valueOf(6);
       if (rtn.SouthTurnRight.getGreenStatus())
         lightstatus = Integer.valueOf(3);
       else if (rtn.SouthTurnRight.getGreenFlashStatus()) {
         lightstatus = Integer.valueOf(5);
       }
 
       if (rtn.SouthTurnRight.getYellowFlashStatus())
         lightstatus = Integer.valueOf(4);
       else if (rtn.SouthTurnRight.getYellowStatus()) {
         lightstatus = Integer.valueOf(2);
       }
 
       if (rtn.SouthTurnRight.getRedFlashStatus())
         lightstatus = Integer.valueOf(7);
       else if (rtn.SouthTurnRight.getRedStatus()) {
         lightstatus = Integer.valueOf(1);
       }
 
       m19.put("light", Integer.valueOf(19));
       m19.put("lightstatus", lightstatus);
       al.add(m19);
 
       Map m20 = new HashMap();
       lightstatus = Integer.valueOf(6);
       if (rtn.SouthSidewalk.getGreenStatus())
         lightstatus = Integer.valueOf(3);
       else if (rtn.SouthSidewalk.getGreenFlashStatus()) {
         lightstatus = Integer.valueOf(5);
       }
 
       if (rtn.SouthSidewalk.getYellowFlashStatus())
         lightstatus = Integer.valueOf(4);
       else if (rtn.SouthSidewalk.getYellowStatus()) {
         lightstatus = Integer.valueOf(2);
       }
 
       if (rtn.SouthSidewalk.getRedFlashStatus())
         lightstatus = Integer.valueOf(7);
       else if (rtn.SouthSidewalk.getRedStatus()) {
         lightstatus = Integer.valueOf(1);
       }
 
       m20.put("light", Integer.valueOf(20));
       m20.put("lightstatus", lightstatus);
       al.add(m20);
 
       Map m21 = new HashMap();
       lightstatus = Integer.valueOf(6);
       if (rtn.SouthNonMotorized.getGreenStatus())
         lightstatus = Integer.valueOf(3);
       else if (rtn.SouthNonMotorized.getGreenFlashStatus()) {
         lightstatus = Integer.valueOf(5);
       }
 
       if (rtn.SouthNonMotorized.getYellowFlashStatus())
         lightstatus = Integer.valueOf(4);
       else if (rtn.SouthNonMotorized.getYellowStatus()) {
         lightstatus = Integer.valueOf(2);
       }
 
       if (rtn.SouthNonMotorized.getRedFlashStatus())
         lightstatus = Integer.valueOf(7);
       else if (rtn.SouthNonMotorized.getRedStatus()) {
         lightstatus = Integer.valueOf(1);
       }
 
       m21.put("light", Integer.valueOf(21));
       m21.put("lightstatus", lightstatus);
       al.add(m21);
 
       Map m22 = new HashMap();
       lightstatus = Integer.valueOf(6);
       if (rtn.SouthTurnRound.getGreenStatus())
         lightstatus = Integer.valueOf(3);
       else if (rtn.SouthTurnRound.getGreenFlashStatus()) {
         lightstatus = Integer.valueOf(5);
       }
 
       if (rtn.SouthTurnRound.getYellowFlashStatus())
         lightstatus = Integer.valueOf(4);
       else if (rtn.SouthTurnRound.getYellowStatus()) {
         lightstatus = Integer.valueOf(2);
       }
 
       if (rtn.SouthTurnRound.getRedFlashStatus())
         lightstatus = Integer.valueOf(7);
       else if (rtn.SouthTurnRound.getRedStatus()) {
         lightstatus = Integer.valueOf(1);
       }
 
       m22.put("light", Integer.valueOf(22));
       m22.put("lightstatus", lightstatus);
       al.add(m22);
 
       Map m23 = new HashMap();
       lightstatus = Integer.valueOf(6);
       if (rtn.SouthExtend1.getGreenStatus())
         lightstatus = Integer.valueOf(3);
       else if (rtn.SouthExtend1.getGreenFlashStatus()) {
         lightstatus = Integer.valueOf(5);
       }
 
       if (rtn.SouthExtend1.getYellowFlashStatus())
         lightstatus = Integer.valueOf(4);
       else if (rtn.SouthExtend1.getYellowStatus()) {
         lightstatus = Integer.valueOf(2);
       }
 
       if (rtn.SouthExtend1.getRedFlashStatus())
         lightstatus = Integer.valueOf(7);
       else if (rtn.SouthExtend1.getRedStatus()) {
         lightstatus = Integer.valueOf(1);
       }
 
       m23.put("light", Integer.valueOf(23));
       m23.put("lightstatus", lightstatus);
       al.add(m23);
 
       Map m24 = new HashMap();
       lightstatus = Integer.valueOf(6);
       if (rtn.SouthExtend2.getGreenStatus())
         lightstatus = Integer.valueOf(3);
       else if (rtn.SouthExtend2.getGreenFlashStatus()) {
         lightstatus = Integer.valueOf(5);
       }
 
       if (rtn.SouthExtend2.getYellowFlashStatus())
         lightstatus = Integer.valueOf(4);
       else if (rtn.SouthExtend2.getYellowStatus()) {
         lightstatus = Integer.valueOf(2);
       }
 
       if (rtn.SouthExtend2.getRedFlashStatus())
         lightstatus = Integer.valueOf(7);
       else if (rtn.SouthExtend2.getRedStatus()) {
         lightstatus = Integer.valueOf(1);
       }
 
       m24.put("light", Integer.valueOf(24));
       m24.put("lightstatus", lightstatus);
       al.add(m24);
 
       Map m25 = new HashMap();
       lightstatus = Integer.valueOf(6);
       if (rtn.WesternStraight.getGreenStatus())
         lightstatus = Integer.valueOf(3);
       else if (rtn.WesternStraight.getGreenFlashStatus()) {
         lightstatus = Integer.valueOf(5);
       }
 
       if (rtn.WesternStraight.getYellowFlashStatus())
         lightstatus = Integer.valueOf(4);
       else if (rtn.WesternStraight.getYellowStatus()) {
         lightstatus = Integer.valueOf(2);
       }
 
       if (rtn.WesternStraight.getRedFlashStatus())
         lightstatus = Integer.valueOf(7);
       else if (rtn.WesternStraight.getRedStatus()) {
         lightstatus = Integer.valueOf(1);
       }
 
       m25.put("light", Integer.valueOf(25));
       m25.put("lightstatus", lightstatus);
       al.add(m25);
 
       Map m26 = new HashMap();
       lightstatus = Integer.valueOf(6);
       if (rtn.WesternTurnLeft.getGreenStatus())
         lightstatus = Integer.valueOf(3);
       else if (rtn.WesternTurnLeft.getGreenFlashStatus()) {
         lightstatus = Integer.valueOf(5);
       }
 
       if (rtn.WesternTurnLeft.getYellowFlashStatus())
         lightstatus = Integer.valueOf(4);
       else if (rtn.WesternTurnLeft.getYellowStatus()) {
         lightstatus = Integer.valueOf(2);
       }
 
       if (rtn.WesternTurnLeft.getRedFlashStatus())
         lightstatus = Integer.valueOf(7);
       else if (rtn.WesternTurnLeft.getRedStatus()) {
         lightstatus = Integer.valueOf(1);
       }
 
       m26.put("light", Integer.valueOf(26));
       m26.put("lightstatus", lightstatus);
       al.add(m26);
 
       Map m27 = new HashMap();
       lightstatus = Integer.valueOf(6);
       if (rtn.WesternTurnRight.getGreenStatus())
         lightstatus = Integer.valueOf(3);
       else if (rtn.WesternTurnRight.getGreenFlashStatus()) {
         lightstatus = Integer.valueOf(5);
       }
 
       if (rtn.WesternTurnRight.getYellowFlashStatus())
         lightstatus = Integer.valueOf(4);
       else if (rtn.WesternTurnRight.getYellowStatus()) {
         lightstatus = Integer.valueOf(2);
       }
 
       if (rtn.WesternTurnRight.getRedFlashStatus())
         lightstatus = Integer.valueOf(7);
       else if (rtn.WesternTurnRight.getRedStatus()) {
         lightstatus = Integer.valueOf(1);
       }
 
       m27.put("light", Integer.valueOf(27));
       m27.put("lightstatus", lightstatus);
       al.add(m27);
 
       Map m28 = new HashMap();
       lightstatus = Integer.valueOf(6);
       if (rtn.WesternSidewalk.getGreenStatus())
         lightstatus = Integer.valueOf(3);
       else if (rtn.WesternSidewalk.getGreenFlashStatus()) {
         lightstatus = Integer.valueOf(5);
       }
 
       if (rtn.WesternSidewalk.getYellowFlashStatus())
         lightstatus = Integer.valueOf(4);
       else if (rtn.WesternSidewalk.getYellowStatus()) {
         lightstatus = Integer.valueOf(2);
       }
 
       if (rtn.WesternSidewalk.getRedFlashStatus())
         lightstatus = Integer.valueOf(7);
       else if (rtn.WesternSidewalk.getRedStatus()) {
         lightstatus = Integer.valueOf(1);
       }
 
       m28.put("light", Integer.valueOf(28));
       m28.put("lightstatus", lightstatus);
       al.add(m28);
 
       Map m29 = new HashMap();
       lightstatus = Integer.valueOf(6);
       if (rtn.WesternNonMotorized.getGreenStatus())
         lightstatus = Integer.valueOf(3);
       else if (rtn.WesternNonMotorized.getGreenFlashStatus()) {
         lightstatus = Integer.valueOf(5);
       }
 
       if (rtn.WesternNonMotorized.getYellowFlashStatus())
         lightstatus = Integer.valueOf(4);
       else if (rtn.WesternNonMotorized.getYellowStatus()) {
         lightstatus = Integer.valueOf(2);
       }
 
       if (rtn.WesternNonMotorized.getRedFlashStatus())
         lightstatus = Integer.valueOf(7);
       else if (rtn.WesternNonMotorized.getRedStatus()) {
         lightstatus = Integer.valueOf(1);
       }
 
       m29.put("light", Integer.valueOf(29));
       m29.put("lightstatus", lightstatus);
       al.add(m29);
 
       Map m30 = new HashMap();
       lightstatus = Integer.valueOf(6);
       if (rtn.WesternTurnRound.getGreenStatus())
         lightstatus = Integer.valueOf(3);
       else if (rtn.WesternTurnRound.getGreenFlashStatus()) {
         lightstatus = Integer.valueOf(5);
       }
 
       if (rtn.WesternTurnRound.getYellowFlashStatus())
         lightstatus = Integer.valueOf(4);
       else if (rtn.WesternTurnRound.getYellowStatus()) {
         lightstatus = Integer.valueOf(2);
       }
 
       if (rtn.WesternTurnRound.getRedFlashStatus())
         lightstatus = Integer.valueOf(7);
       else if (rtn.WesternTurnRound.getRedStatus()) {
         lightstatus = Integer.valueOf(1);
       }
 
       m30.put("light", Integer.valueOf(30));
       m30.put("lightstatus", lightstatus);
       al.add(m30);
 
       Map m31 = new HashMap();
       lightstatus = Integer.valueOf(6);
       if (rtn.WesternExtend1.getGreenStatus())
         lightstatus = Integer.valueOf(3);
       else if (rtn.WesternExtend1.getGreenFlashStatus()) {
         lightstatus = Integer.valueOf(5);
       }
 
       if (rtn.WesternExtend1.getYellowFlashStatus())
         lightstatus = Integer.valueOf(4);
       else if (rtn.WesternExtend1.getYellowStatus()) {
         lightstatus = Integer.valueOf(2);
       }
 
       if (rtn.WesternExtend1.getRedFlashStatus())
         lightstatus = Integer.valueOf(7);
       else if (rtn.WesternExtend1.getRedStatus()) {
         lightstatus = Integer.valueOf(1);
       }
 
       m31.put("light", Integer.valueOf(31));
       m31.put("lightstatus", lightstatus);
       al.add(m31);
 
       Map m32 = new HashMap();
       lightstatus = Integer.valueOf(6);
       if (rtn.WesternExtend2.getGreenStatus())
         lightstatus = Integer.valueOf(3);
       else if (rtn.WesternExtend2.getGreenFlashStatus()) {
         lightstatus = Integer.valueOf(5);
       }
 
       if (rtn.WesternExtend2.getYellowFlashStatus())
         lightstatus = Integer.valueOf(4);
       else if (rtn.WesternExtend2.getYellowStatus()) {
         lightstatus = Integer.valueOf(2);
       }
 
       if (rtn.WesternExtend2.getRedFlashStatus())
         lightstatus = Integer.valueOf(7);
       else if (rtn.WesternExtend2.getRedStatus()) {
         lightstatus = Integer.valueOf(1);
       }
 
       m32.put("light", Integer.valueOf(32));
       m32.put("lightstatus", lightstatus);
       al.add(m32);
 
       rtnmap.put("rows", al);
 
       rtnmap.put("success", "ok");
       System.out.println("##################################################读取ReadLightChannel OK");
     } else {
       rtnmap.put("success", "");
     }
     this.resultObj = new JSONObject(rtnmap);
     System.out.println(this.resultObj.toString());
     setResultObj(this.resultObj);
     return "connect";
   }
 
   private String GetFormat(String str) throws ParseException
   {
     return str.equals("0") ? "00" : str;
   }
   public Vector<OperatorLogInfo> ConvertingOperatorLogInfo(ownOperatorLogEntry rtn) throws ParseException{
       Vector<OperatorLogInfo> arrays=new Vector<OperatorLogInfo>();
       //SimpleDateFormat formatDate=new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
       for(int i=0;i<rtn.OperatorLogCount();i++)
       {
           OperatorLogInfo li=new OperatorLogInfo();
           ownOperatorLogEntry.ownOperationLogItem item=rtn.OperatorMessages.elementAt(i);
           li.logNo=item.MessageNo;
            SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            //if(item.MessageTime>28800) item.MessageTime += 28800;
            li.logTime = format.format(TimeHelper.SignalDateEx(item.MessageTime));
            String strtype="", strremark="";
            if(item.MessageType==1) {
                strtype="异常电压值";
                strremark=String.valueOf(item.MessageCode2*256+item.MessageCode1);
            }
            if(item.MessageType==2){
                strtype="开关门";
                strremark="";
//                int status = item.MessageCode1&0xFF;
//                if(status==0)strremark="前门关闭;后门关闭";
//                else if(status==1)strremark=
                if((item.MessageCode1&0x01)==0)strremark+="前门关闭;";else strremark+="前门开启;";
                if((item.MessageCode1&0x02)==0)strremark+="后门关闭;";else strremark+="后门开启;";  
            }
            if(item.MessageType==3){
                strtype="方案下载";
                if(item.MessageCode1==1)strremark="定时";
                if(item.MessageCode1==2)strremark="感应";
                if(item.MessageCode1==3)strremark="绿波带";
                if(item.MessageCode1==4)strremark="区域协调";
                if(item.MessageCode1==5)strremark="自适应控制";
                if(item.MessageCode1==6)strremark="线协调感应";
                if(item.MessageCode1==7)strremark="火车优先";
                strremark+="方案号:"+String.valueOf(item.MessageCode2);
            }
            if(item.MessageType==4){
                strtype="手动控制";
                strremark="--";
                if(item.MessageCode1==1)strremark="侧面板手动控制";
                if(item.MessageCode1==2)strremark="触摸屏手动控制";
                if(item.MessageCode1==3)strremark="中心手动控制";
                if(item.MessageCode1==4)strremark="键盘手动控制";
                if(item.MessageCode1==5)strremark="指定相位控制";
                if(item.MessageCode1==6)strremark="指定方案控制";
            }
            if(item.MessageType==5){
                strtype="停送电";
                strremark="--";
            }   
            if(item.MessageType==6){
                strtype="登陆记录";
                strremark="";//"用户名编号:"+String.valueOf(item.MessageCode2);
                if(item.MessageCode1==0)strremark="未登录";
                if(item.MessageCode1==1)strremark="管理员登陆";
                if(item.MessageCode1==2)strremark="厂商登陆";
                if(item.MessageCode1==3)strremark="工程人员A登陆";
                if(item.MessageCode1==4)strremark="工程人员B登陆";
                if(item.MessageCode1==5)strremark="工程人员C登陆";
            }            
            if(item.MessageType==7){
                strtype="倒计时设置";
                strremark="--";
                if(item.MessageCode1==1)strremark="学习型倒计时";
                else if(item.MessageCode1==2)strremark="相位切换倒计时";
                else if(item.MessageCode1==3)strremark="每秒通讯倒计时";
                else if(item.MessageCode1==4)strremark="脉冲倒计时";
            }  
            if(item.MessageType==8){
                strtype="通道设置";
                strremark="--";
            } 
            if(item.MessageType==9){
                strtype="信号优先设置";
                if(item.MessageCode1==1)strremark="火车优先";
                if(item.MessageCode1==2)strremark="公交优先";
                if(item.MessageCode1==3) {
                	strremark="手持设备 进入";
                	strremark+=String.valueOf(item.MessageCode2);
                }
            } 
            if(item.MessageType==10){
                strtype="端口设置";
                strremark="端口号:"+String.valueOf(item.MessageCode1);
            } 
            if(item.MessageType==11) {
            	strtype="手持退出";
            	strremark="退出手持优先";
            }
            li.logtype=strtype;
            li.Remark=strremark;
            arrays.add(li);
       }
       return arrays;
   }
   public Vector<FaultInfo> ConvertingFaultInfo(ownFaultInfoEntry rtn) throws ParseException {
	   Vector<FaultInfo> arrays=new Vector<>();
		SimpleDateFormat formatDate = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		
		for(int i=0;i<rtn.FaultInfoCount();i++){
			FaultInfo fi=new FaultInfo();
			ownFaultMessage ofm=rtn.FaultMessages.elementAt(i);
			fi.FaultNo = ofm.MessageNo;
			fi.Type=ofm.MessageCode1;
			fi.ChildType=ofm.MessageCode2;
			//java.util.Date EventTime=null;
			try {
				fi.EventTime=formatDate.parse("20"+GetFormat(String.valueOf(ofm.MessageCode7))+"-"+GetFormat(String.valueOf(ofm.MessageCode8))+"-"
					+GetFormat(String.valueOf(ofm.MessageCode9))+" "+GetFormat(String.valueOf(ofm.MessageCode10))+":"
					+GetFormat(String.valueOf(ofm.MessageCode11))+":00");
			} catch(Exception ex) {
				fi.EventTime=formatDate.parse("1999-11-30 00:00:00");
			}
			try {
				fi.SolveTime=formatDate.parse("20"+GetFormat(String.valueOf(ofm.MessageCode12))+"-"+GetFormat(String.valueOf(ofm.MessageCode13))+"-"
                   +GetFormat(String.valueOf(ofm.MessageCode14))+" "+GetFormat(String.valueOf(ofm.MessageCode15))+":"
                   +GetFormat(String.valueOf(ofm.MessageCode16))+":00");
			}catch(Exception ex) {
				fi.SolveTime=formatDate.parse("1999-11-30 00:00:00");
			}
			
			if(fi.Type==1){
				if(fi.ChildType==1 || fi.ChildType==2){
					if(( ( ofm.MessageCode3 & Math.round( Math.pow(2, 1 - 1)) ) == Math.round( Math.pow(2, 1 - 1)) )){
						fi.Remark+="输出板1(北向)有通信故障；";
					}
					if(( ( ofm.MessageCode3 & Math.round( Math.pow(2, 2 - 1)) ) == Math.round( Math.pow(2, 2 - 1)) )){
						fi.Remark+="输出板2(东向)有通信故障；";
					}
					if(( ( ofm.MessageCode3 & Math.round( Math.pow(2, 3 - 1)) ) == Math.round( Math.pow(2, 3 - 1)) )){
						fi.Remark+="输出板3(南向)有通信故障；";
					}
					if(( ( ofm.MessageCode3 & Math.round( Math.pow(2, 4 - 1)) ) == Math.round( Math.pow(2, 4 - 1)) )){
						fi.Remark+="输出板4(西向)有通信故障；";
					}
				}
				if(fi.ChildType==3 || fi.ChildType==4){
					if(ofm.MessageCode3==1){
						fi.Remark+="主控主动判断；";
					}else
					{
						fi.Remark+="被动告知";
					}
					
				}
			}else if (fi.Type==2){
				if(fi.ChildType==1){
					fi.Remark="远程进入重启";
				}
				else if(fi.ChildType==2){
					fi.Remark="从触摸屏进入重启";
				}
			}
			else if (fi.Type==3){
				if(fi.ChildType==1){
					fi.Remark="输出板"+String.valueOf(ofm.MessageCode3)+",通道"+String.valueOf(ofm.MessageCode4)+":"
					+"设置的灯色为"+(ofm.MessageCode5==0?"熄灭":ofm.MessageCode5==1?"红":ofm.MessageCode5==2?"黄":"绿")+";"
					+"检测回来的灯色为"+(ofm.MessageCode6==0?"熄灭":ofm.MessageCode6==1?"红":ofm.MessageCode6==2?"黄":"绿");
				}
				else if(fi.ChildType==2){
					fi.Remark="输出板"+String.valueOf(ofm.MessageCode3)+",灯号"+String.valueOf(ofm.MessageCode4)+"的"
					+"电压检测值为:"+String.valueOf(ofm.MessageCode5)+",电流检测值："+(ofm.MessageCode6==0?"无电流":"有电流");
				}
			}
			else if(fi.Type==4){
				if(fi.ChildType==1){
					fi.Remark="输出板"+String.valueOf(ofm.MessageCode3)+",方向"
					+(ofm.MessageCode4==1?"直行":ofm.MessageCode4==2?"左转":ofm.MessageCode4==3?"右转":
					  ofm.MessageCode4==4?"行人":ofm.MessageCode4==5?"非机动车":ofm.MessageCode4==6?"掉头":
				      ofm.MessageCode4==7?"扩展1":"扩展2")+";"
					+"冲突的输出板"+String.valueOf(ofm.MessageCode5)+",冲突的方向"
					+(ofm.MessageCode6==1?"直行":ofm.MessageCode6==2?"左转":ofm.MessageCode6==3?"右转":
						  ofm.MessageCode6==4?"行人":ofm.MessageCode6==5?"非机动车":ofm.MessageCode6==6?"掉头":
					      ofm.MessageCode6==7?"扩展1":"扩展2");
				}
				else if(fi.ChildType==2){
					fi.Remark="输出板"+String.valueOf(ofm.MessageCode3)+",通道"+String.valueOf(ofm.MessageCode4)+"红灯熄灭";
				}
				else if(fi.ChildType==3){
					fi.Remark="输出板"+String.valueOf(ofm.MessageCode3)+",通道"+String.valueOf(ofm.MessageCode4)+"红绿同亮";
				}
			}
			else if(fi.Type==5){
				fi.Remark="检测器"+String.valueOf(ofm.MessageCode3)+"发生故障";
			}
			else if(fi.Type==6){
				if(ofm.MessageCode3==6){
					fi.Remark="阶段数太多;阶段数："+String.valueOf(ofm.MessageCode4)+";"
					+"保留"+String.valueOf(ofm.MessageCode5)+"保留"+String.valueOf(ofm.MessageCode6);
				}
				else if(ofm.MessageCode3==7){
					fi.Remark="相位同步有误;环1相位:"+String.valueOf(ofm.MessageCode4)+"环2相位"+String.valueOf(ofm.MessageCode5)+
					"保留"+String.valueOf(ofm.MessageCode6);					
				}
				else if(ofm.MessageCode3==11){
					fi.Remark="行人绿闪为0;信号机控制类型："+(ofm.MessageCode4==1?"定时":ofm.MessageCode4==2?"感应"
							:ofm.MessageCode4==3?"线协调":ofm.MessageCode4==4?"区域协调":"自适应")+"方案号:"+String.valueOf(ofm.MessageCode5)
							+",相位号："+String.valueOf(ofm.MessageCode6);
				}
				else if(ofm.MessageCode3==12){
					fi.Remark="行人迟起+行人绿灯+行人绿闪+行人早断>机动车绿灯+机动车绿闪+机动车黄灯+机动车红灯;信号机控制类型："+
					(ofm.MessageCode4==1?"定时":ofm.MessageCode4==2?"感应":ofm.MessageCode4==3?"线协调":ofm.MessageCode4==4?"区域协调":"自适应")+"方案号:"
					+String.valueOf(ofm.MessageCode5)+",相位号："+String.valueOf(ofm.MessageCode6);
				}
			}else if(fi.Type==7){
				if(fi.ChildType==1){
					fi.Remark="手动控制板进入手动控制";
				}
				else if(fi.ChildType==2){
					fi.Remark= "触摸屏进入手动控制";
				}
				else if(fi.ChildType==2){
					fi.Remark= "中心进入手动控制";
				}
			}else if(fi.Type==8){
				
				fi.Remark="时钟错误";
			
			}else if(fi.Type==9){
				
				if(fi.ChildType==0){
					fi.Remark="灯具电源故障";
				}
				else if(fi.ChildType==1){
					fi.Remark="低压故障   "+"电压:"+ofm.MessageCode3 +"V";
				}
				else if(fi.ChildType==2){
					fi.Remark="漏电故障   "+"电流:"+ofm.MessageCode3 +"mA";
				}
			
				
			}else if(fi.Type==10){
				
				fi.Remark="配时方案转换";
			}else if(fi.Type==11){
				
				fi.Remark="在线、离线";
			}else if(fi.Type==12){
                                                                    fi.Remark="机柜门";
                                                                    if((ofm.MessageCode3&0x01)==0)fi.Remark+="前门关闭;";else fi.Remark+="前门开启;";
                                                                    if((ofm.MessageCode3&0x02)==0)fi.Remark+="后门关闭;";else fi.Remark+="后门开启;";                                            
                                                //FaultNo4StatusMgr=1;		
				//fi.Remark="机柜门开启";
			}else if(fi.Type==13){
				
				fi.Remark="信号电源错误";
			}else if(fi.Type==14){
				
				fi.Remark="配时方案过渡";
			}else if(fi.Type==15){
				
				fi.Remark="信号机待命";
			}else if(fi.Type==16){
				
				fi.Remark="编码格式错误";
			}
			else if(fi.Type==19){
				if(( ( ofm.MessageCode3 & Math.round( Math.pow(2, 1 - 1)) ) == Math.round( Math.pow(2, 1 - 1)) )){
					fi.Remark+="输出板1(北向)有硬黄闪故障；";
				}
				if(( ( ofm.MessageCode3 & Math.round( Math.pow(2, 2 - 1)) ) == Math.round( Math.pow(2, 2 - 1)) )){
					fi.Remark+="输出板2(东向)有硬黄闪故障；";
				}
				if(( ( ofm.MessageCode3 & Math.round( Math.pow(2, 3 - 1)) ) == Math.round( Math.pow(2, 3 - 1)) )){
					fi.Remark+="输出板3(南向)有硬黄闪故障；";
				}
				if(( ( ofm.MessageCode3 & Math.round( Math.pow(2, 4 - 1)) ) == Math.round( Math.pow(2, 4 - 1)) )){
					fi.Remark+="输出板4(西向)有硬黄闪故障；";
				}
			}
			else if(fi.Type==255){
				if(fi.ChildType==1){
					fi.Remark="网络输出灯色，未收到回复";
				}
				else if(fi.ChildType==2){
					fi.Remark="网络检查灯色，未收到回复 ";
				}
				else if(fi.ChildType==3){
					fi.Remark="有效期截止";
				}
				else if(fi.ChildType==4){
					fi.Remark="网络通信切换为485";
				}
				else if(fi.ChildType==5){
					fi.Remark="信号机主控启动";
				}
				else if(fi.ChildType==6){
					fi.Remark="ouputnet发送不出去 ";
				}
				else if(fi.ChildType==7){
					fi.Remark="输出板硬黄闪 ";
				}
				else if(fi.ChildType==8){
					fi.Remark="485切换为网络通信";
				}
				else if(fi.ChildType==9){
					fi.Remark="故障文件写入非法字符 ";
				}
				else if(fi.ChildType==10){
					fi.Remark="尝试恢复网络通信";
				}
				else if(fi.ChildType==11){
					fi.Remark="保留";
				}
				else if(fi.ChildType==12){
					fi.Remark="485输出灯色未收到回复";
				}
				else if(fi.ChildType==13){
					fi.Remark="485查询灯色未收到回复";
				}
				else if(fi.ChildType==14){
					fi.Remark="485校验和错误";
				}
				else if(fi.ChildType==15){
					fi.Remark="485地址错误";
				}
				else if(fi.ChildType==16){
					fi.Remark="485长度错误";
				}
				else if(fi.ChildType==17){
					fi.Remark="485版本错误";
				}
				else if(fi.ChildType==18){
					fi.Remark="485设备号错误";
				}
				else if(fi.ChildType==19){
					fi.Remark="Linux系统启动";
				}	
			}
			
			arrays.add(fi);
				
		}
		return arrays;
   }
   public String GetOperatorLogCount() throws Exception
   {
       Map rtnmap=new HashMap();
       try
       {
           String IP="";
           if(ServletActionContext.getRequest().getParameter("IP")!=null)
           {
               IP=ServletActionContext.getRequest().getParameter("IP");
           }
           else
           {
               System.out.println("IP is null");
           }
           int id=0;
           if(ServletActionContext.getRequest().getParameter("SIGID")!=null){
               id=Integer.parseInt(ServletActionContext.getRequest().getParameter("SIGID"));
           } else {
               System.out.println("sigid is null");
           }
           if(IP.equals("")) Connect(id); 
           else ConnectByIP(IP);
           ownSignalBaseInformationEntry operatorlogCountrtn = this.signal.getSignalBaseInformation(
                   new ownCmdSignalBaseInformation.ownSignalBaseInformationCommand[] { 
                    ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.operationRecordCount });
 
            if (operatorlogCountrtn.getSucceed()) {
                rtnmap.put("operatorCount", String.valueOf(operatorlogCountrtn.operationRecordCount));
                rtnmap.put("success", "ok");
            } else {
                rtnmap.put("success", "");
            }
        }
        catch(Exception e)
        {
            System.out.println("GetOperatorLogCount --" + e.toString());
        }
     this.resultObj = new JSONObject(rtnmap);
     System.out.println(this.resultObj.toString());
     setResultObj(this.resultObj);
     return "connect";
   }
   public String GetFaultCount() throws Exception
   {
     Map rtnmap = new HashMap();
     try {
       String IP = "";
       if (ServletActionContext.getRequest().getParameter("IP") != null)
         IP = ServletActionContext.getRequest().getParameter("IP");
       int id = 0;
       if (ServletActionContext.getRequest().getParameter("SIGID") != null) {
         id = Integer.parseInt(ServletActionContext.getRequest().getParameter("SIGID"));
       }
       if (IP.equals(""))
         Connect(id);
       else {
         ConnectByIP(IP);
       }
 
       ownSignalBaseInformationEntry faultCountrtn = this.signal.getSignalBaseInformation(new ownCmdSignalBaseInformation.ownSignalBaseInformationCommand[] { 
         ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.faultCount });
 
       if (faultCountrtn.getSucceed()) {
         rtnmap.put("faultCount", String.valueOf(faultCountrtn.faultCount));
         rtnmap.put("success", "ok");
       } else {
         rtnmap.put("success", "");
       }
     } catch (Exception e) {
       rtnmap.put("success", "");
     }
 
     this.resultObj = new JSONObject(rtnmap);
     System.out.println(this.resultObj.toString());
     setResultObj(this.resultObj);
     return "connect";
   }
    public String GetOperatorLogInfo() throws Exception
   {
       Map rtnmap = new HashMap();
       int packsize=40;
       try {
                String IP = "";
                if (ServletActionContext.getRequest().getParameter("IP") != null) IP = ServletActionContext.getRequest().getParameter("IP");
                int id = 0;
                if (ServletActionContext.getRequest().getParameter("SIGID") != null) 
                {
                    id = Integer.parseInt(ServletActionContext.getRequest().getParameter("SIGID"));
                }
                if (IP.equals("")) Connect(id);
                else { ConnectByIP(IP); }
 
                 int StartIndex = Integer.parseInt(ServletActionContext.getRequest().getParameter("StartIndex"));
                 int QueryCount = Integer.parseInt(ServletActionContext.getRequest().getParameter("QueryCount"));
                 int EndIndex=StartIndex+QueryCount-1;
                 String seterror = "";
                 ownSignalBaseInformationEntry operatorCountrtn = this.signal.getSignalBaseInformation(new ownCmdSignalBaseInformation.ownSignalBaseInformationCommand[] { ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.operationRecordCount });
                 if ((operatorCountrtn.getSucceed()) && (StartIndex + QueryCount - 1 > operatorCountrtn.operationRecordCount)) 
                 {
                     seterror = "信号机最大操作记录数为" + String.valueOf(operatorCountrtn.operationRecordCount);//System.out.println(seterror);
                     EndIndex=operatorCountrtn.operationRecordCount;
                     QueryCount=EndIndex-StartIndex+1;
                  }
                 ArrayList al = new ArrayList();
                 int maxsize=0;
                 int beEnd=0;
                 while (QueryCount > 0) 
                  {
                       StartIndex+=maxsize;
                       if(QueryCount>packsize)
                       {
                            maxsize=packsize;
                            QueryCount=QueryCount-packsize;
                       }
                       else
                       {
                             maxsize=QueryCount;
                             QueryCount=0;
                             beEnd=1;
                       }
                       ownOperatorLogEntry rtn;
                       rtn = this.signal.getOperatorLog(StartIndex, StartIndex+maxsize-1);
                       if (rtn.getSucceed()) 
                       {
                               Vector<OperatorLogInfo> list = ConvertingOperatorLogInfo(rtn);
                               for (int i = list.size() - 1; i >= 0; i--)
                               {
                                    OperatorLogInfo item=list.elementAt(i);
                                    Map m = new HashMap();
                                    m.put("sigid", id);
                                    m.put("logNo", item.logNo);
                                    m.put("logtime", item.logTime);
                                    m.put("logtype", item.logtype);
                                    m.put("remark", item.Remark);
                                    al.add(m);
                               }        
                       } 
                       else { rtnmap.put("success", ""); beEnd=0; }
                  } 
                  if(beEnd==1)
                  {
                        rtnmap.put("success", "ok");
                        rtnmap.put("seterror", seterror);
                        rtnmap.put("total", al.size());
                        rtnmap.put("rows", al);
                  }
                  else { rtnmap.put("success", ""); }
             }
             catch (Exception e) { 
                rtnmap.put("success", "");
                System.out.println(e.toString());
            }
 
            this.resultObj = new JSONObject(rtnmap);
            setResultObj(this.resultObj);
 
            return "connect";
   }
   public String GetFaultInfo2() throws Exception
   {
	   Map rtnmap = new HashMap();
	   int packsize=40;
	   try {
		   String IP = "";
		   if (ServletActionContext.getRequest().getParameter("IP") != null) IP = ServletActionContext.getRequest().getParameter("IP");
		   int id = 0;
		   if (ServletActionContext.getRequest().getParameter("SIGID") != null) 
		   {
			   id = Integer.parseInt(ServletActionContext.getRequest().getParameter("SIGID"));
		   }
		   if (IP.equals("")) Connect(id);
		   else { ConnectByIP(IP); }
 
		   int StartIndex = Integer.parseInt(ServletActionContext.getRequest().getParameter("StartIndex"));
		   int QueryCount = Integer.parseInt(ServletActionContext.getRequest().getParameter("QueryCount"));
		   String seterror = "";
//		   ownSignalBaseInformationEntry faultCountrtn = this.signal.getSignalBaseInformation(new ownCmdSignalBaseInformation.ownSignalBaseInformationCommand[] { ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.faultCount });
// 
//		   if ((faultCountrtn.getSucceed()) && (StartIndex + QueryCount - 1 > faultCountrtn.faultCount)) 
//		   {
//			   QueryCount = 0;
//			   seterror = "信号机最大故障数为" + String.valueOf(faultCountrtn.faultCount);
//		   }
 
		   ArrayList al = new ArrayList();
		   int maxsize=0;
		   int beEnd=0;
		   while (QueryCount > 0) 
		   {
			   StartIndex+=maxsize;
			   if(QueryCount>packsize)
			   {
				   maxsize=packsize;
				   QueryCount=QueryCount-packsize;
			   }
			   else
			   {
				   maxsize=QueryCount;
				   QueryCount=0;
				   beEnd=1;
			   }
			   ownFaultInfoEntry rtn = this.signal.getFaultInfo(StartIndex, maxsize);
			   if (rtn.getSucceed()) 
			   {
				   System.out.println("*****GetFaultInfo2() succeed");
				   rtn.FaultInfoCount();
				   Vector<FaultInfo> list = ConvertingFaultInfo(rtn);
				   //Collections.sort(list);
				   for (int i = list.size() - 1; i >= 0; i--)
				   //for(FaultInfo item :list)
				   {
					   FaultInfo item=list.elementAt(i);
					   Map m = new HashMap();
					   m.put("sigid", Integer.valueOf(id));	
					   m.put("FaultNo", item.FaultNo);		
					   m.put("Type", GetEventType(item.Type));	
					   m.put("ChildType", item.ChildType);	
					   m.put("Remark", item.Remark);	
					   m.put("EventTime", TimeHelper.format(item.EventTime).equals("1999-11-30 00:00:00") ? "" : TimeHelper.format(item.EventTime));
					   m.put("SolveTime", TimeHelper.format(item.SolveTime).equals("1999-11-30 00:00:00") ? "" : TimeHelper.format(item.SolveTime));
					   al.add(m);
				   }        
			   } 
			   else { rtnmap.put("success", ""); beEnd=0; }
		   } 
		   if(beEnd==1)
		   {
			   rtnmap.put("success", "ok");
			   rtnmap.put("seterror", seterror);
			   rtnmap.put("total", al.size());
			   rtnmap.put("rows", al);
		   }
		   else { rtnmap.put("success", "InvalidCount"); }
	   }
	   catch (Exception e) {
		   System.out.println("*****GetFaultInfo2() Exception: "+ e.toString());
		   rtnmap.put("success", "Err"); 
	   }
 
	   this.resultObj = new JSONObject(rtnmap);
	   setResultObj(this.resultObj);
 
	   return "connect";
   }
   public String GetFaultInfo() throws Exception
   {
	   Map rtnmap = new HashMap();
	   try {
		   String IP = "";
		   if (ServletActionContext.getRequest().getParameter("IP") != null) IP = ServletActionContext.getRequest().getParameter("IP").toString();
		   int id = 0;
		   if (ServletActionContext.getRequest().getParameter("SIGID") != null) 
		   {
			   id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
		   }
		   if (IP.equals("")) Connect(Integer.valueOf(id));
		   else { ConnectByIP(IP); }
 
		   int StartIndex = Integer.valueOf(ServletActionContext.getRequest().getParameter("StartIndex")).intValue();
		   int QueryCount = Integer.valueOf(ServletActionContext.getRequest().getParameter("QueryCount")).intValue();
		   String seterror = "";
		   ownSignalBaseInformationEntry faultCountrtn = this.signal.getSignalBaseInformation(new ownCmdSignalBaseInformation.ownSignalBaseInformationCommand[] { ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.faultCount });
 
		   if ((faultCountrtn.getSucceed()) && (StartIndex + QueryCount - 1 > faultCountrtn.faultCount)) 
		   {
			   QueryCount = 0;
			   seterror = "信号机最大故障数为" + String.valueOf(faultCountrtn.faultCount);
		   }
 
		   ArrayList al = new ArrayList();
		   if (QueryCount > 0) 
		   {
			   ownFaultInfoEntry rtn = this.signal.getFaultInfo(StartIndex, QueryCount);
			   if (rtn.getSucceed()) 
			   {
				   rtn.FaultInfoCount();
				   Vector<FaultInfo> list = ConvertingFaultInfo(rtn);
				   for(FaultInfo item :list)
				   {
					   Map m = new HashMap();
					   m.put("sigid", Integer.valueOf(id));
					   m.put("FaultNo", item.FaultNo);
					   m.put("Type", GetEventType(item.Type));
					   m.put("ChildType", item.ChildType);
					   m.put("Remark", item.Remark);
					   m.put("EventTime", TimeHelper.format(item.EventTime).equals("1999-11-30 00:00:00") ? "" : TimeHelper.format(item.EventTime));
					   m.put("SolveTime", TimeHelper.format(item.SolveTime).equals("1999-11-30 00:00:00") ? "" : TimeHelper.format(item.SolveTime));
					   al.add(m);
				   }        
				   rtnmap.put("success", "ok");
				   rtnmap.put("seterror", seterror);
				   rtnmap.put("total", Integer.valueOf(al.size()));
				   rtnmap.put("rows", al);
			   } 
			   else { rtnmap.put("success", ""); }
		   } 
		   else { rtnmap.put("success", ""); }
	   }
	   catch (Exception e) { rtnmap.put("success", ""); }
 
	   this.resultObj = new JSONObject(rtnmap);
	   setResultObj(this.resultObj);
 
	   return "connect";
   }
 
   public String GetLastedFaultInfo(String IP) throws Exception {
     String rtnstr = "";
 
     ConnectByIP(IP);
 
     int StartIndex = 0;
     int QueryCount = 0;
 
     ownSignalBaseInformationEntry faultCountrtn = this.signal.getSignalBaseInformation(new ownCmdSignalBaseInformation.ownSignalBaseInformationCommand[] { 
       ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.faultCount });
 
     if ((faultCountrtn.getSucceed()) && 
       (faultCountrtn.faultCount > 0)) {
       StartIndex = faultCountrtn.faultCount;
       QueryCount = 1;
     }
 
     Map rtnmap = new HashMap();
     ownFaultInfoEntry rtn = this.signal.getFaultInfo(StartIndex, QueryCount);
     if (rtn.getSucceed()) {
       ownFaultInfoEntry.ownFaultMessage msg = (ownFaultInfoEntry.ownFaultMessage)rtn.FaultMessages.get(rtn.FaultInfoCount() - 1);
       rtnstr = String.valueOf(msg.MessageNo);
     }
     else {
       rtnstr = "未知错误";
     }
 
     return rtnstr;
   }
   public String deleteFaultInfo() throws Exception {
     Map rtnmap = new HashMap();
     try {
       String IP = "";
       if (ServletActionContext.getRequest().getParameter("IP") != null)
         IP = ServletActionContext.getRequest().getParameter("IP").toString();
       int id = 0;
       if (ServletActionContext.getRequest().getParameter("SIGID") != null) {
         id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
       }
       if (IP.equals(""))
         Connect(Integer.valueOf(id));
       else {
         ConnectByIP(IP);
       }
 
       int DeleteIndex = Integer.valueOf(ServletActionContext.getRequest().getParameter("DeleteIndex")).intValue();
       int DeleteCount = Integer.valueOf(ServletActionContext.getRequest().getParameter("DeleteCount")).intValue();
 
       String seterror = "";
       ownSignalBaseInformationEntry faultCountrtn = this.signal.getSignalBaseInformation(new ownCmdSignalBaseInformation.ownSignalBaseInformationCommand[] { 
         ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.faultCount });
 
       if (faultCountrtn.getSucceed()) {
         if (DeleteIndex + DeleteCount - 1 > faultCountrtn.faultCount) {
           seterror = "信号机最大故障数为" + String.valueOf(faultCountrtn.faultCount);
           rtnmap.put("success", "");
         } else {
           ownFaultInfoSetAnswer rtn = this.signal.deleteFaultInfo(DeleteIndex, DeleteCount);
           if (rtn.getSucceed()) {
             rtnmap.put("success", "ok");
             WriteCommunicationLog(this.signal.getIP() + "清除信号机故障");
           } else {
             rtnmap.put("success", "");
           }
         }
 
       }
 
       rtnmap.put("seterror", seterror);
     }
     catch (Exception e)
     {
       rtnmap.put("success", "");
     }
 
     this.resultObj = new JSONObject(rtnmap);
     setResultObj(this.resultObj);
 
     return "connect";
   }
   public String deleteOperatorLog() throws Exception {
        Map rtnmap = new HashMap();
        try {
                String IP = "";
                if (ServletActionContext.getRequest().getParameter("IP") != null)
                        IP = ServletActionContext.getRequest().getParameter("IP");
                int id = 0;
                if (ServletActionContext.getRequest().getParameter("SIGID") != null) {
                        id = Integer.parseInt(ServletActionContext.getRequest().getParameter("SIGID"));
                }
                if (IP.equals(""))
                        Connect(id);
                else {
                        ConnectByIP(IP);
                }
 
                ownOperationLogDeleteAnswer rtn;
                rtn = this.signal.deleteOperatorLog();
                if (rtn.getSucceed()) {
                        rtnmap.put("success", "ok");
                        WriteCommunicationLog(this.signal.getIP() + "清除信号机操作记录");
                } else {
                        rtnmap.put("success", "");
                }
        }
        catch (Exception e)
        {
                rtnmap.put("success", "");
        }
 
        this.resultObj = new JSONObject(rtnmap);
        setResultObj(this.resultObj);
        return "connect";
   }
 
   public String ReadRealtimeInfoByListen() throws Exception{
//       String IP="";
//       int id=0;
//       //System.out.println("ReadRealtimeInfoByListen=====0001");
//       if(ServletActionContext.getRequest().getParameter("IP")!=null){
//           IP=ServletActionContext.getRequest().getParameter("IP");
//       }else if(ServletActionContext.getRequest().getParameter("SIGID")!=null){
//           id=Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID"));
//           Signal signal=new SignalService().FindById(id);
//           IP=signal.getIp();
//       }
//       Map rtnmap=new HashMap();
//       ArrayList al=new ArrayList();
//       try{
//           System.out.println("ReadRealtimeInfoByListen=====0002=="+IP);
//           String[] realStatusArray=MainServerListen.GetSignalStatusByIPs("A;"+IP+";");
//           String signaltime="";
//           String realtimeInfo="";
//           String guardInfo="";
//           String countdownInfo="";
//           Map m1=new HashMap();
//           if(realStatusArray==null){
//                   m1.put("signaltime", "");
//                   m1.put("realtime", "");
//                   m1.put("carguardinfo", "");
//                   m1.put("countdown", "");
//                   m1.put("guardstatus","");
//                   m1.put("guardinfo","");
//           }else{
//               if(realStatusArray.length>3){
//                   signaltime = realStatusArray[0];
//                   realtimeInfo = realStatusArray[1];
//                   guardInfo = realStatusArray[2];
//                   countdownInfo = realStatusArray[3];
//                   if(realStatusArray.length>4){
//                       //signalstatuslist.get(index).setRemoteIP(realStatusArray[5]);
//                   }
//                   //Map m1=new HashMap();
//                   m1.put("signaltime", signaltime);
//                   m1.put("realtime", realtimeInfo);
//                   m1.put("carguardinfo", guardInfo);
//                   m1.put("countdown", countdownInfo);
//                   statusmgr = new signalstatus(); 
//                   int index=signalstatus.getStatusByIP(IP);
//                   if(index>=0){
//                       signalstatusmodel model= signalstatus.signalstatuslist.get(index);
//                        //rtnmap.put("ip", model.getIP());
//                        //rtnmap.put("sigid", model.getSigid());
//                        //rtnmap.put("online", model.getStatus());
//                        //rtnmap.put("offlinetype", model.getOfflineStatusType());
//                        m1.put("guardstatus",model.getGuardStatus()==null?"0":model.getGuardStatus());
//                        m1.put("guardinfo",model.getGuardRemark()==null?"":model.getGuardRemark());
//                        //rtnmap.put("signaltime", model.getSignalTimeString()==null?"":model.getSignalTimeString());
//                        //rtnmap.put("realtimeinfo", model.getRealTimeInfoString()==null?"":model.getRealTimeInfoString());
//                        //rtnmap.put("carguardinfo", model.getGuardInfoString()==null?"":model.getGuardInfoString());
//                        //rtnmap.put("coutdowninfo", model.getCountDownString()==null?"":model.getCountDownString());
//                   }
//               }          
//
//           }
//           al.add(m1);
//           rtnmap.put("rows", al);
//           rtnmap.put("success", "ok");
//       }catch(Exception e){
//           System.out.println(e.toString());
//           rtnmap.put("success", "");
//       }
//       this.resultObj = new JSONObject(rtnmap);
//        //System.out.println(this.resultObj.toString());
//        setResultObj(this.resultObj);
        return "connect";
   }
   public String ReadLightChannelByListen() throws Exception
   {
//     String IP = "";
//     if (ServletActionContext.getRequest().getParameter("IP") != null)
//       IP = ServletActionContext.getRequest().getParameter("IP").toString();
//     int id = 0;
//     if (ServletActionContext.getRequest().getParameter("SIGID") != null)
//       id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
//     Signal signal = new SignalService().FindById(Integer.valueOf(id));
//     if (IP.equals("")) {
//       IP = signal.getIp();
//     }
// 
//     Map rtnmap = new HashMap();
//     ArrayList al = new ArrayList();
//     String[] lightstatus = MainServerListen.GetSignalStatusByIP(IP);
//     if(lightstatus!=null)
//     {
//       for (int i = 0; i < lightstatus.length; i++) {
//    	   if(i>32)break;
//    	   
//         Map m1 = new HashMap();
//         if(i==32)
//         {
//        	 m1.put("countdown", lightstatus[i]);
//         }
//         else
//         {
//	         m1.put("light", Integer.valueOf(i + 1));
//	         m1.put("lightstatus", lightstatus[i]);
//         }
//         al.add(m1);
//       }
//       rtnmap.put("rows", al);
//       rtnmap.put("success", "ok");
//       System.out.println("##################################################读取ReadLightChannelByListen OK");
//     } else {
//       rtnmap.put("success", "");
//     }
//
//     this.resultObj = new JSONObject(rtnmap);
//     //System.out.println(this.resultObj.toString());
//     setResultObj(this.resultObj);
     return "connect";
   }
 
   public String WriteSignalBrt()
     throws Exception
   {
     Map rtnmap = new HashMap();
     boolean issuccess = true;
     String error = "";
     try
     {
       int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
 
       String IP = "";
       if (ServletActionContext.getRequest().getParameter("IP") != null) {
         IP = ServletActionContext.getRequest().getParameter("IP").toString();
       }
       if (IP.equals(""))
         Connect(Integer.valueOf(id));
       else {
         ConnectByIP(IP);
       }
       this.resultObj = JSONObject.parseObject(getJsonObjects());
 
       Map map = new HashMap();
       for (Iterator iter = this.resultObj.keySet().iterator(); iter.hasNext(); ) {
         String key = (String)iter.next();
         map.put(key, this.resultObj.get(key));
       }
 
       JSONArray array = JSONArray.parseArray(map.get("brtPriority").toString());
       for (Iterator iter = array.iterator(); iter.hasNext(); ) {
         JSONObject jsonObject = (JSONObject)iter.next();
         ownBusPriorityControlEntry em = new ownBusPriorityControlEntry();
         ownBusPriorityControlEntry.ownBusPriorityControlItemEntry item = em.NewItem();
         item.BusLineID = jsonObject.getInteger("BusLineID");
         item.Priority = jsonObject.getInteger("Priority");
         item.UpstreamDirection = ownBusPriorityControlEntry.ownCrossingReleaseDirection.IndexOf(jsonObject.getInteger("UpstreamDirection"));
         item.DownsttreamDirection = ownBusPriorityControlEntry.ownCrossingReleaseDirection.IndexOf(jsonObject.getInteger("DownsttreamDirection"));
         item.UpDistanceFromUpSite = jsonObject.getInteger("UpDistanceFromUpSite");
         item.DownDistanceFromUpSite = jsonObject.getInteger("DownDistanceFromUpSite");
 
         item.SwitchingDistance = jsonObject.getInteger("SwitchingDistance");
         item.Speed = jsonObject.getInteger("Speed");
         item.Step = jsonObject.getInteger("Step");
         item.Frequency = jsonObject.getInteger("Frequency");
         item.ReturnPhaseMinGreenTime = jsonObject.getInteger("ReturnPhaseMinGreenTime");
         item.Enabled = (jsonObject.getInteger("Enabled") == 1);
         item.DeductionSamePassageWithPriorityPassage = (jsonObject.getInteger("DeductionSamePassageWithPriorityPassage") == 1);
         item.zyPhase = jsonObject.getInteger("zyPhase");
         item.crPhase = jsonObject.getInteger("crPhase");
         item.zdPhase = jsonObject.getInteger("zdPhase");
         item.tyPhase = jsonObject.getInteger("tyPhase");
 
         em.BusLines.add(item);
         ownBusPriorityControlAnswer rtn = this.signal.setBusPriorityControl(em);
 
         if (rtn.getSucceed())
           issuccess = true;
       }
     }
     catch (Exception e) {
       issuccess = false;
     }
 
     rtnmap.put("success", issuccess ? "ok" : "");
 
     this.resultObj = new JSONObject(rtnmap);
     System.out.println(this.resultObj);
     setResultObj(this.resultObj);
 
     return "connect";
   }
 
   public String ReadSignalBrt() throws Exception
   {
     Map rtnmap = new HashMap();
     try {
       int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
       Signal sig = new SignalService().FindById(Integer.valueOf(id));
       int brtline = 0;
       String IP = "";
       if (ServletActionContext.getRequest().getParameter("IP") != null) {
         IP = ServletActionContext.getRequest().getParameter("IP").toString();
       }
       if (IP.equals(""))
         Connect(Integer.valueOf(id));
       else {
         ConnectByIP(IP);
       }
 
       ArrayList al = new ArrayList();
       ownBusPriorityControlEntry rtn = this.signal.getBusPriorityControl(0);
       if (rtn.getSucceed())
       {
         for (int i = 0; i < rtn.BusLineCount(); i++)
         {
           Map m = new HashMap();
           m.put("brtline", Integer.valueOf(((ownBusPriorityControlEntry.ownBusPriorityControlItemEntry)rtn.BusLines.get(i)).BusLineID));
           m.put("downdirection", ((ownBusPriorityControlEntry.ownBusPriorityControlItemEntry)rtn.BusLines.get(i)).DownsttreamDirection.getIndex() < 10 ? "0" + ((ownBusPriorityControlEntry.ownBusPriorityControlItemEntry)rtn.BusLines.get(i)).DownsttreamDirection.getIndex() : String.valueOf(((ownBusPriorityControlEntry.ownBusPriorityControlItemEntry)rtn.BusLines.get(i)).DownsttreamDirection.getIndex()));
           m.put("downdistance", Integer.valueOf(((ownBusPriorityControlEntry.ownBusPriorityControlItemEntry)rtn.BusLines.get(i)).DownDistanceFromUpSite));
           m.put("isuse", !((ownBusPriorityControlEntry.ownBusPriorityControlItemEntry)rtn.BusLines.get(i)).Enabled ? "0" : "1");
           m.put("mingreensecond", Integer.valueOf(((ownBusPriorityControlEntry.ownBusPriorityControlItemEntry)rtn.BusLines.get(i)).ReturnPhaseMinGreenTime));
           m.put("priority", Integer.valueOf(((ownBusPriorityControlEntry.ownBusPriorityControlItemEntry)rtn.BusLines.get(i)).Priority));
           m.put("reps", Integer.valueOf(((ownBusPriorityControlEntry.ownBusPriorityControlItemEntry)rtn.BusLines.get(i)).Frequency));
           m.put("samephasededuct", String.valueOf(((ownBusPriorityControlEntry.ownBusPriorityControlItemEntry)rtn.BusLines.get(i)).DeductionSamePassageWithPriorityPassage ? "1" : "0"));
           m.put("speed", Double.valueOf(((ownBusPriorityControlEntry.ownBusPriorityControlItemEntry)rtn.BusLines.get(i)).Speed));
           m.put("step", Integer.valueOf(((ownBusPriorityControlEntry.ownBusPriorityControlItemEntry)rtn.BusLines.get(i)).Step));
           m.put("switchdistance", Integer.valueOf(((ownBusPriorityControlEntry.ownBusPriorityControlItemEntry)rtn.BusLines.get(i)).SwitchingDistance));
           m.put("updirection", ((ownBusPriorityControlEntry.ownBusPriorityControlItemEntry)rtn.BusLines.get(i)).UpstreamDirection.getIndex() < 9 ? "0" + ((ownBusPriorityControlEntry.ownBusPriorityControlItemEntry)rtn.BusLines.get(i)).UpstreamDirection.getIndex() : String.valueOf(((ownBusPriorityControlEntry.ownBusPriorityControlItemEntry)rtn.BusLines.get(i)).UpstreamDirection.getIndex()));
           m.put("updistance", Integer.valueOf(((ownBusPriorityControlEntry.ownBusPriorityControlItemEntry)rtn.BusLines.get(i)).UpDistanceFromUpSite));
           m.put("zyPhase", Integer.valueOf(((ownBusPriorityControlEntry.ownBusPriorityControlItemEntry)rtn.BusLines.get(i)).zyPhase));
           m.put("crPhase", Integer.valueOf(((ownBusPriorityControlEntry.ownBusPriorityControlItemEntry)rtn.BusLines.get(i)).crPhase));
           m.put("zdPhase", Integer.valueOf(((ownBusPriorityControlEntry.ownBusPriorityControlItemEntry)rtn.BusLines.get(i)).zdPhase));
           m.put("tyPhase", Integer.valueOf(((ownBusPriorityControlEntry.ownBusPriorityControlItemEntry)rtn.BusLines.get(i)).tyPhase));
           
           m.put("zyPhasedata", Integer.valueOf(((ownBusPriorityControlEntry.ownBusPriorityControlItemEntry)rtn.BusLines.get(i)).getzyPhaseData()));
           m.put("crPhasedata", Integer.valueOf(((ownBusPriorityControlEntry.ownBusPriorityControlItemEntry)rtn.BusLines.get(i)).getcrPhaseData()));
           m.put("zdPhasedata", Integer.valueOf(((ownBusPriorityControlEntry.ownBusPriorityControlItemEntry)rtn.BusLines.get(i)).getzdPhaseData()));
 
           al.add(m);
         }
         rtnmap.put("success", "ok");
         rtnmap.put("total", Integer.valueOf(al.size()));
         rtnmap.put("rows", al);
       } else {
         rtnmap.put("success", "");
       }
     } catch (Exception e) {
       rtnmap.put("success", "");
     }
 
     this.resultObj = new JSONObject(rtnmap);
     setResultObj(this.resultObj);
     System.out.println(this.resultObj);
     return "connect";
   }
 
   public String DeleteSignalBrt()
     throws Exception
   {
     Map rtnmap = new HashMap();
     try {
       int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
       int brtline = Integer.valueOf(ServletActionContext.getRequest().getParameter("brtline")).intValue();
       String IP = "";
       if (ServletActionContext.getRequest().getParameter("IP") != null) {
         IP = ServletActionContext.getRequest().getParameter("IP").toString();
       }
       if (IP.equals(""))
         Connect(Integer.valueOf(id));
       else {
         ConnectByIP(IP);
       }
 
       ownBusPriorityControlAnswer rtn = this.signal.deleteBusPriorityControl(brtline);
       if (rtn.getSucceed())
         rtnmap.put("success", "ok");
       else
         rtnmap.put("success", "");
     }
     catch (Exception e) {
       rtnmap.put("success", "");
     }
 
     this.resultObj = new JSONObject(rtnmap);
     setResultObj(this.resultObj);
     return "connect";
   }
 
   public boolean ReadRegionSchemeByNo(int id, int SchemeNo, String IP)
     throws Exception
   {
     ConnectByIP(IP);
 
     List lightlist = new SignallightsService().FindBySingalId(Integer.valueOf(id));
     String sql = "select schemeid from signalscheme where sigid=? and controlmode = 5 order by writecode asc";
     List params = new ArrayList();
     params.add(Integer.valueOf(id));
     List scmlist = new CommonService().execSQLQuery(sql, params);
     Object[] o = (Object[])scmlist.get(SchemeNo - 1);
 
     Signalscheme signalscheme = new SignalschemeService().FindById(Integer.valueOf(String.valueOf(o[0])));
     Integer inumber = Integer.valueOf(0);
 
     ownControlSchemeConfigurationEntry.ownControlSchemeControlMode QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.RegionalCoordination;
 
     Set signalstagetables = new HashSet(0);
     ownControlSchemeConfigurationEntry rtn = this.signal.getControlSchemeConfiguration(QueryMode, SchemeNo);
 
     if (rtn.getSucceed())
     {
       for (int i = 0; i < rtn.PhaseConfigurations.size(); i++) {
         Signalstagetable signalTab = new Signalstagetable();
         inumber = Integer.valueOf(inumber.intValue() + 1);
         ownControlSchemeConfigurationEntry.ownPhaseConfiguration model = (ownControlSchemeConfigurationEntry.ownPhaseConfiguration)rtn.PhaseConfigurations.get(i);
 
         if ((QueryMode == ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.Timing) || (QueryMode == ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.LineCoordination) || (QueryMode == ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.RegionalCoordination)) {
           signalTab.setGreentime(Integer.valueOf(model.PhaseGreenTime));
         }
         else if ((QueryMode == ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.Sensing) || (QueryMode == ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.AdaptiveControl)) {
           signalTab.setMingreen(Integer.valueOf(model.MinimumGreen));
           signalTab.setMaxgreen(Integer.valueOf(model.MaximumGreen));
           signalTab.setSenseinterval(Integer.valueOf(model.InductionInterval));
         }
         if (QueryMode == ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.LineCoordination) {
           signalTab.setIscoor(model.CoordinationPhase ? "1" : "0");
         }
 
         signalTab.setGreenflashtime(Integer.valueOf(model.GreenFlashTime));
         signalTab.setYellowtime(Integer.valueOf(model.YellowTime));
         signalTab.setAllredtime(Integer.valueOf(model.RedTime));
         signalTab.setPedgreen(Integer.valueOf(model.PedestrianGreenTime));
         signalTab.setPedgreenflash(Integer.valueOf(model.PedestrianGreenFlashTime));
         signalTab.setPeddalay(Integer.valueOf(model.PedestrianEarlyTime));
         signalTab.setPedearlyend(Integer.valueOf(model.PedestrianSlowTime));
 
         String nlight = "";
         nlight = nlight + (model.NorthLightGroup.getPassageStatus(1) ? "1" : "0");
         nlight = nlight + (model.NorthLightGroup.getPassageStatus(2) ? "1" : "0");
         nlight = nlight + (model.NorthLightGroup.getPassageStatus(3) ? "1" : "0");
         nlight = nlight + (model.NorthLightGroup.getPassageStatus(4) ? "1" : "0");
         nlight = nlight + (model.NorthLightGroup.getPassageStatus(5) ? "1" : "0");
         nlight = nlight + (model.NorthLightGroup.getPassageStatus(6) ? "1" : "0");
         nlight = nlight + (model.NorthLightGroup.getPassageStatus(7) ? "1" : "0");
         nlight = nlight + (model.NorthLightGroup.getPassageStatus(8) ? "1" : "0");
 
         signalTab.setNlight(TranslatorSignalToDB(nlight, lightlist, "1"));
 
         String elight = "";
         elight = elight + (model.EastLightGroup.getPassageStatus(1) ? "1" : "0");
         elight = elight + (model.EastLightGroup.getPassageStatus(2) ? "1" : "0");
         elight = elight + (model.EastLightGroup.getPassageStatus(3) ? "1" : "0");
         elight = elight + (model.EastLightGroup.getPassageStatus(4) ? "1" : "0");
         elight = elight + (model.EastLightGroup.getPassageStatus(5) ? "1" : "0");
         elight = elight + (model.EastLightGroup.getPassageStatus(6) ? "1" : "0");
         elight = elight + (model.EastLightGroup.getPassageStatus(7) ? "1" : "0");
         elight = elight + (model.EastLightGroup.getPassageStatus(8) ? "1" : "0");
 
         signalTab.setElight(TranslatorSignalToDB(elight, lightlist, "4"));
 
         String slight = "";
         slight = slight + (model.SouthLightGroup.getPassageStatus(1) ? "1" : "0");
         slight = slight + (model.SouthLightGroup.getPassageStatus(2) ? "1" : "0");
         slight = slight + (model.SouthLightGroup.getPassageStatus(3) ? "1" : "0");
         slight = slight + (model.SouthLightGroup.getPassageStatus(4) ? "1" : "0");
         slight = slight + (model.SouthLightGroup.getPassageStatus(5) ? "1" : "0");
         slight = slight + (model.SouthLightGroup.getPassageStatus(6) ? "1" : "0");
         slight = slight + (model.SouthLightGroup.getPassageStatus(7) ? "1" : "0");
         slight = slight + (model.SouthLightGroup.getPassageStatus(8) ? "1" : "0");
 
         signalTab.setSlight(TranslatorSignalToDB(slight, lightlist, "7"));
 
         String wlight = "";
         wlight = wlight + (model.WestLightGroup.getPassageStatus(1) ? "1" : "0");
         wlight = wlight + (model.WestLightGroup.getPassageStatus(2) ? "1" : "0");
         wlight = wlight + (model.WestLightGroup.getPassageStatus(3) ? "1" : "0");
         wlight = wlight + (model.WestLightGroup.getPassageStatus(4) ? "1" : "0");
         wlight = wlight + (model.WestLightGroup.getPassageStatus(5) ? "1" : "0");
         wlight = wlight + (model.WestLightGroup.getPassageStatus(6) ? "1" : "0");
         wlight = wlight + (model.WestLightGroup.getPassageStatus(7) ? "1" : "0");
         wlight = wlight + (model.WestLightGroup.getPassageStatus(8) ? "1" : "0");
 
         signalTab.setWlight(TranslatorSignalToDB(wlight, lightlist, "A"));
 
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
       return true;
     }
     return false;
   }
 
   public String GetSignalCurrentInfo(String IP)
     throws Exception
   {
     ConnectByIP(IP);
     ownCurrentControlSchemeEntry rtn = this.signal.getCurrentControlScheme();
     if (rtn.getSucceed())
     {
       if (rtn.CurrentControlMode.getPriority() != 1);
     }
 
     return "connect";
   }
 
   public String ReadBaseParams() throws Exception
   {
     int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
     Connect(Integer.valueOf(id));
 
     Map rtnmap = new HashMap();
     int[] ret = new int[2];
     String ntype = "0";
     String etype = "0";
     String stype = "0";
     String wtype = "0";
 
     String ntypetemp = "";
     String etypetemp = "";
     String stypetemp = "";
     String wtypetemp = "";
     ownBasicParameterSettingsEntry rtn = this.signal.getBasicParameterSettings();
     if (rtn.getSucceed()) {
       rtnmap.put("FanStartLowerLimit", Integer.valueOf(rtn.FanStartLowerLimit));
       rtnmap.put("FanStartUpperLimit", Integer.valueOf(rtn.FanStartUpperLimit));
       rtnmap.put("HeaterStartLowerLimit", Integer.valueOf(rtn.HeaterStartLowerLimit));
       rtnmap.put("HeaterStartUpperLimit", Integer.valueOf(rtn.HeaterStartUpperLimit));
 
       rtnmap.put("EnableGPS", rtn.EnableGPS ? "1" : "0");
       rtnmap.put("StartYellowFlashTime", Integer.valueOf(rtn.StartYellowFlashTime));
       rtnmap.put("StartFullRedTime", Integer.valueOf(rtn.StartFullRedTime));
       rtnmap.put("ClearWaittingTime", Integer.valueOf(rtn.ClearWaittingTime));
       rtnmap.put("ClearWaittingMaxDuration", Integer.valueOf(rtn.ClearWaittingMaxDuration));
       rtnmap.put("PedestrianCrossingButtonResponseFreq", Integer.valueOf(rtn.PedestrianCrossingButtonResponseFreq));
 
       rtnmap.put("PedestrianTwiceCrossingTimeDiff", Integer.valueOf(rtn.PedestrianTwiceCrossingTimeDiff));
       rtnmap.put("BlinkingFreq", Integer.valueOf(rtn.BlinkingFreq));
       rtnmap.put("First", Integer.valueOf(rtn.DutyCycle.First));
       rtnmap.put("Last", Integer.valueOf(rtn.DutyCycle.Last));
       rtnmap.put("RemoteControlID", Integer.valueOf(rtn.RemoteControlId));
       rtnmap.put("FieldID", Integer.valueOf(rtn.Fieldcode));
 
       rtnmap.put("success", "ok");
     } else {
       rtnmap.put("success", "");
     }
 
     this.resultObj = new JSONObject(rtnmap);
     setResultObj(this.resultObj);
 
     return "connect";
   }
 
   public String WriteBaseParams()
     throws Exception
   {
     int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
     Connect(Integer.valueOf(id));
 
     this.resultObj = JSONObject.parseObject(getJsonObjects());
     Map map = new HashMap();
     for (Iterator iter = this.resultObj.keySet().iterator(); iter.hasNext(); ) {
       String key = (String)iter.next();
       map.put(key, this.resultObj.get(key));
     }
     Integer FanStartLowerLimit = Integer.valueOf(map.get("FanStartLowerLimit").toString().equals("") ? "0" : map.get("FanStartLowerLimit").toString());
     Integer FanStartUpperLimit = Integer.valueOf(map.get("FanStartUpperLimit").toString().equals("") ? "0" : map.get("FanStartUpperLimit").toString());
     Integer HeaterStartLowerLimit = Integer.valueOf(map.get("HeaterStartLowerLimit").toString().equals("") ? "0" : map.get("HeaterStartLowerLimit").toString());
     Integer HeaterStartUpperLimit = Integer.valueOf(map.get("HeaterStartUpperLimit").toString().equals("") ? "0" : map.get("HeaterStartUpperLimit").toString());

     int EnableGPS = Integer.valueOf(map.get("EnableGPS").toString()).intValue();
     int StartYellowFlashTime = Integer.valueOf(map.get("StartYellowFlashTime").toString()).intValue();
     int StartFullRedTime = Integer.valueOf(map.get("StartFullRedTime").toString()).intValue();
     int ClearWaittingTime = Integer.valueOf(map.get("ClearWaittingTime").toString()).intValue();
     int ClearWaittingMaxDuration = Integer.valueOf(map.get("ClearWaittingMaxDuration").toString()).intValue();
     int PedestrianCrossingButtonResponseFreq = Integer.valueOf(map.get("PedestrianCrossingButtonResponseFreq").toString()).intValue();
     int PedestrianTwiceCrossingTimeDiff = Integer.valueOf(map.get("PedestrianTwiceCrossingTimeDiff").toString()).intValue();
     int BlinkingFreq = Integer.valueOf(map.get("BlinkingFreq").toString()).intValue();
     int First = Integer.valueOf(map.get("First").toString()).intValue();
     int Last = Integer.valueOf(map.get("Last").toString()).intValue();
     int RemCtrlId=Integer.valueOf(map.get("RemoteControlID").toString()).intValue();
     int FieldId=Integer.valueOf(map.get("FieldID").toString()).intValue();
     Map rtnmap = new HashMap();
     ownBasicParameterSettingsEntry Entry = new ownBasicParameterSettingsEntry();
     Entry.FanStartLowerLimit = FanStartLowerLimit.intValue();
     Entry.FanStartUpperLimit = FanStartUpperLimit.intValue();
     Entry.HeaterStartLowerLimit = HeaterStartLowerLimit.intValue();
     Entry.HeaterStartUpperLimit = HeaterStartUpperLimit.intValue();
 
     Entry.StartYellowFlashTime = StartYellowFlashTime;
     Entry.StartFullRedTime = StartFullRedTime;
     Entry.ClearWaittingTime = ClearWaittingTime;
     Entry.ClearWaittingMaxDuration = ClearWaittingMaxDuration;
     Entry.PedestrianCrossingButtonResponseFreq = PedestrianCrossingButtonResponseFreq;
 
     Entry.PedestrianTwiceCrossingTimeDiff = PedestrianTwiceCrossingTimeDiff;
     Entry.BlinkingFreq = BlinkingFreq;
     Entry.DutyCycle = new ownProportion();
     Entry.DutyCycle.First = First;
     Entry.DutyCycle.Last = Last;
     Entry.RemoteControlId=RemCtrlId;
     Entry.Fieldcode=FieldId;
     if (EnableGPS == 1)
       Entry.EnableGPS = true;
     else Entry.EnableGPS = false;
     ownBasicParameterSettingsSetAnswer rtn = this.signal.setBasicParameterSettings(Entry);
     if (rtn.getSucceed())
       rtnmap.put("success", "ok");
     else {
       rtnmap.put("success", "");
     }
 
     this.resultObj = new JSONObject(rtnmap);
     setResultObj(this.resultObj);
 
     return "connect";
   }
 
   public void setServletRequest(HttpServletRequest arg0)
   {
     this.request = arg0;
   }
 
   public void WriteCommunicationLog(String detail) throws Exception
   {
	   HttpSession session = this.request.getSession(true);
	   CommPermmision permmsion = new CommPermmision();
	   int userid = 0;
	   String islog = "";
	   if (session.getAttribute("islog") != null) {
		   islog = (String)session.getAttribute("islog");
	   }
	   String eventType = "E";
	   String username = (String)session.getAttribute("username");
	   if ((username != null) && (!"".equals(username))){
		   userid = permmsion.GetUserID(username);
	   }
	   InetAddress addr = InetAddress.getLocalHost();
	   String ip = addr.getHostAddress();
	   if (userid != 0) {
		   //PubLog log = new PubLog(eventType, 0, new Date(), userid, ip, detail);
//		   LogServiceImpl logservice = new LogServiceImpl();
//		   logservice.saveLog(log);
	   }
   }
 
   public String GetDataByIP() {
//	   String ip = ServletActionContext.getRequest().getParameter("SignalIP");
//	   try{
//		   String[] lightstatus = MainServerListen.GetSignalStatusByIP(ip);
//		   Map rtnmap = new HashMap();
//		   String lig = "";
//		   for (int i = 0; i < lightstatus.length; i++) {
//			   lig = lig + lightstatus[i];
//		   }
//		   rtnmap.put("sdata", lig);
//		   this.resultObj = new JSONObject(rtnmap);
//		   System.out.println(this.resultObj.toString());
//		   setResultObj(this.resultObj);
//	   }catch (Exception ex) {
//		   System.out.println(ex.toString());
//	   }
	   return "connect";
   }
   public String GetEventType(int eventcode) {
	   String value = null;
	   try {
		   value = EventType.valueOf("eventType" + eventcode).value;
	   } catch (RuntimeException e) {
		   value = "";
	   }
	   return value;
   }
 
   public String Readfault() throws Exception
   {
	   Map rtnmap = new HashMap();
	   try {
		   String IP = "";
		   if (ServletActionContext.getRequest().getParameter("IP") != null)
			   IP = ServletActionContext.getRequest().getParameter("IP").toString();
		   int id = 0;
		   if (ServletActionContext.getRequest().getParameter("SIGID") != null) {
			   id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
		   }
		   if (IP.equals(""))
			   Connect(Integer.valueOf(id));
		   else {
			   ConnectByIP(IP);
		   }
		   String seterror = "";
		   ownSignalBaseInformationEntry faultCountrtn = this.signal.getSignalBaseInformation(new ownCmdSignalBaseInformation.ownSignalBaseInformationCommand[] { 
				   ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.faultCount });
		   ownFaultInfoEntry rtn = null;
		   int QueryCount = 0;
		   if (faultCountrtn.getSucceed()) {
			   if (faultCountrtn.faultCount > 10)
				   rtn = this.signal.getFaultInfo(1, 10);
			   else if (faultCountrtn.faultCount == 1)
				   rtn = this.signal.getFaultInfo(faultCountrtn.faultCount, 1);
			   else if ((faultCountrtn.faultCount < 10) && (faultCountrtn.faultCount != 0)) {
				   rtn = this.signal.getFaultInfo(1, faultCountrtn.faultCount);
			   }
			   QueryCount = 1;
		   }
		   ArrayList al = new ArrayList();
		   if ((QueryCount > 0) && (rtn != null)) {
			   if (rtn.getSucceed()) {
				   rtn.FaultInfoCount();
				   Vector list = ConvertingFaultInfo(rtn);
				   for (int i = 0; i < list.size(); i++) {
					   Map m = new HashMap();
					   m.put("eventid", Integer.valueOf(i));
					   Eventtype eventtype = new EventtypeService().FindByChildNo(((FaultInfo)list.get(i)).Type, ((FaultInfo)list.get(i)).ChildType);
					   m.put("eventtime", TimeHelper.format(((FaultInfo)list.get(i)).EventTime).equals("1999-11-30 00:00:00") ? "" : TimeHelper.format(((FaultInfo)list.get(i)).EventTime));
					   m.put("solvetime", TimeHelper.format(((FaultInfo)list.get(i)).SolveTime).equals("1999-11-30 00:00:00") ? "" : TimeHelper.format(((FaultInfo)list.get(i)).SolveTime));
					   m.put("eventcontent", ((FaultInfo)list.get(i)).Remark);
					   m.put("eventchildnocontent", eventtype == null ? "" : eventtype.getName());
					   al.add(m);
				   }
				   for (int i = 0; i < al.size() - 1; i++) {
					   for (int j = 1; j < al.size() - i; j++) {
						   if (((String)((Map)al.get(j - 1)).get("eventtime")).compareTo((String)((Map)al.get(j)).get("eventtime")) < 0) {
							   Map a = new HashMap();
							   a = (Map)al.get(j - 1);
							   al.set(j - 1, (Map)al.get(j));
							   al.set(j, a);
						   }
					   }
				   }
				   rtnmap.put("success", "ok");
				   rtnmap.put("total", Integer.valueOf(al.size()));
				   rtnmap.put("rows", al);
			   } else {
				   rtnmap.put("success", "");
			   }
		   }
		   else rtnmap.put("success", "");
	   } catch (Exception e) {
		   rtnmap.put("success", "");
	   }
	   this.resultObj = new JSONObject(rtnmap);
	   setResultObj(this.resultObj);
 
	   return "connect";
   }
	/**
	 * 3.64.1.查询通道配置
     * @return 
     * @throws java.lang.Exception
	 */
	public String ReadChannelConfiguration() throws Exception 
	{
	     int id = Integer.parseInt(ServletActionContext.getRequest().getParameter("SIGID"));
	     Connect(id);
		Map rtnmap = new HashMap();
		ArrayList<Map<String, String>> al = new ArrayList();
		ownChannelConfigurationEntry rtn = signal.getChannelConfiguration();
		if (rtn.getSucceed()) {
			for (int i=0;i<rtn.GetChannelConfigurationVectorSize();i++){
				Map m = new HashMap();
				m.put("itemid", i);
				m.put("nlight", rtn.channelConfigurationVector.get(i).northChanne.getLaneDirection().getValue());
				m.put("elight", rtn.channelConfigurationVector.get(i).eastChanne.getLaneDirection().getValue());
				m.put("slight", rtn.channelConfigurationVector.get(i).southChanne.getLaneDirection().getValue());				
				m.put("wlight", rtn.channelConfigurationVector.get(i).westChanne.getLaneDirection().getValue());
				al.add(m);
			}
			rtnmap.put("success", "ok");

		} else {
			rtnmap.put("success", "");
		}

		rtnmap.put("total", al.size());
		rtnmap.put("rows", al);
			
		resultObj=new JSONObject(rtnmap); 
		System.out.println(resultObj);
		setResultObj(resultObj);

		return "connect";
	}
	   private List<Signallights> GetLights2(List<Signallights> modellist)
	   {
                   boolean flag_comm=true;
		     String light1 = "1";
		     String light2 = "2";
		     String light3 = "3";
		     String light4 = "4";
		     String light5 = "5";
		     String light6 = "6";
		     String light7 = "7";
		     String light8 = "8";
		 
		     ownChannelConfigurationEntry ret = signal.getChannelConfiguration();
		     if (ret.getSucceed()) {
		       for (int i = 0; i < 32; i++)
		       {
		         ((Signallights)modellist.get(i)).setDirection("");
		         ((Signallights)modellist.get(i)).setLights("");
		         ((Signallights)modellist.get(i)).setAvailable("0");
		         ((Signallights)modellist.get(i)).setCode(String.valueOf(i+1));
		       }
				for (int i=0;i<ret.GetChannelConfigurationVectorSize();i++){
					if(ret.channelConfigurationVector.get(i).northChanne.getLaneDirection().getValue()!=0){
						resetlight2((Signallights)modellist.get(i), "1", String.valueOf(ret.channelConfigurationVector.get(i).northChanne.getLaneDirection().getValue2()), i+1);
					}
					else if(ret.channelConfigurationVector.get(i).eastChanne.getLaneDirection().getValue()!=0){
						resetlight2((Signallights)modellist.get(i), "4", String.valueOf(ret.channelConfigurationVector.get(i).eastChanne.getLaneDirection().getValue2()), i+1);
					}
					else if(ret.channelConfigurationVector.get(i).southChanne.getLaneDirection().getValue()!=0){
						resetlight2((Signallights)modellist.get(i), "7", String.valueOf(ret.channelConfigurationVector.get(i).southChanne.getLaneDirection().getValue2()), i+1);
					}
					else if(ret.channelConfigurationVector.get(i).westChanne.getLaneDirection().getValue()!=0){
						resetlight2((Signallights)modellist.get(i), "A", String.valueOf(ret.channelConfigurationVector.get(i).westChanne.getLaneDirection().getValue2()), i+1);
					}
				}	
		     } else {
                             flag_comm=false;
                     }
		if(flag_comm==false)return null; 
		     return modellist;
	   }
	   public String LoadLights2()throws Exception
	   {
	     int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
	     Connect(Integer.valueOf(id));
	 
	     this.resultObj = JSONObject.parseObject(getJsonObjects());
	     Map map = new HashMap();
	     for (Iterator iter = this.resultObj.keySet().iterator(); iter.hasNext(); ) {
	       String key = (String)iter.next();
	       map.put(key, this.resultObj.get(key));
	     }
	 
	     JSONArray array = JSONArray.parseArray(map.get("signallithts").toString());
	 
	     List list = new ArrayList();
	     for (Iterator iter = array.iterator(); iter.hasNext(); ) {
	       JSONObject jsonObject = (JSONObject)iter.next();
	       list.add(JSON.parseObject(jsonObject.toString(), Signallights.class));
	     }
	 
	     list = GetLights2(list);
                        Map rtnmap = new HashMap();
                        if(list==null){
                                rtnmap.put("success", "");
                        } else {
	     ArrayList al = new ArrayList();
	     
	     for (int i = 0; i < list.size(); i++) {
	    	 if(i>=32)break;
	       Map m = new HashMap();
	       m.put("itemid", Long.valueOf(((Signallights)list.get(i)).getItemid()));
	       m.put("code", ((Signallights)list.get(i)).getCode() == null ? "" : ((Signallights)list.get(i)).getCode());
	       m.put("seq", ((Signallights)list.get(i)).getSeq() == null ? "" : ((Signallights)list.get(i)).getSeq());
	       m.put("lights", ((Signallights)list.get(i)).getLights() == null ? "" : ((Signallights)list.get(i)).getLights());
	       m.put("direction", ((Signallights)list.get(i)).getDirection() == null ? "" : ((Signallights)list.get(i)).getDirection());
	       m.put("haswrite", ((Signallights)list.get(i)).getHaswrite() == null ? "" : ((Signallights)list.get(i)).getHaswrite());
	       m.put("available", ((Signallights)list.get(i)).getAvailable() == null ? "" : ((Signallights)list.get(i)).getAvailable());
	       
	       al.add(m);
	     }
                          rtnmap.put("success", "ok");
	     rtnmap.put("total", Integer.valueOf(al.size()));
	     rtnmap.put("rows", al);
                        }
	     this.resultObj = new JSONObject(rtnmap);
	     setResultObj(this.resultObj);
	 
	     return "connect";
	   }
	   public int ChannelNumByStr(String numstr)
	   {
		   if(numstr.equals("1")) return 0x1;
		   if(numstr.equals("2")) return 0x2;
		   if(numstr.equals("3")) return 0x4;
		   if(numstr.equals("4")) return 0x8;
		   if(numstr.equals("5")) return 0x10;
		   if(numstr.equals("6")) return 0x20;
		   if(numstr.equals("7")) return 0x40;
		   if(numstr.equals("8")) return 0x80;
		   return 0;
	   }
	   public ChannelConfiguration getChannelItem(String direct, String lightstr, ownChannelConfigurationEntry enty)
	   {
		   ChannelConfiguration item  = enty.getChannelConfiguration();
		   int light=ChannelNumByStr(lightstr);
		   item.northChanne.setLaneDirection(new ownLaneDirection(0));item.eastChanne.setLaneDirection(new ownLaneDirection(0));
		   item.southChanne.setLaneDirection(new ownLaneDirection(0));item.westChanne.setLaneDirection(new ownLaneDirection(0));
		   if(direct.equals("1")){item.northChanne.setLaneDirection(new ownLaneDirection(light));}
		   if(direct.equals("4")){item.eastChanne.setLaneDirection(new ownLaneDirection(light));}
		   if(direct.equals("7")){item.southChanne.setLaneDirection(new ownLaneDirection(light));}
		   if(direct.equals("A")){item.westChanne.setLaneDirection(new ownLaneDirection(light));}
		   return item;
	   }
	   public String WriteLights2() throws Exception
	   {
	     int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
	     Connect(Integer.valueOf(id));
	 
	     this.resultObj = JSONObject.parseObject(getJsonObjects());
	     Map map = new HashMap();
	     for (Iterator iter = this.resultObj.keySet().iterator(); iter.hasNext(); ) {
	       String key = (String)iter.next();
	       map.put(key, this.resultObj.get(key));
	     }
	     ownChannelConfigurationEntry enty = new ownChannelConfigurationEntry();
	     ownOutputConfigurationEntry OutputConfiguration = new ownOutputConfigurationEntry(new byte[] { 4 });
	 
	     JSONArray array = JSONArray.parseArray(map.get("signallithts").toString());
	     List list = new ArrayList();
	     
	     int iNorth=1,iEast=1,iSouth=1,iWest=1;
	     for (Iterator iter = array.iterator(); iter.hasNext(); ) {
	       JSONObject jsonObject = (JSONObject)iter.next();
	       if((jsonObject.getString("available").equals("1")))
	       {
	    	   enty.channelConfigurationVector.add(getChannelItem(jsonObject.getString("direction"), jsonObject.getString("lights"), enty));
	       }
	       else
	       {
	    	   enty.channelConfigurationVector.add(getChannelItem("", "", enty));
	       }
//	       if ((jsonObject.getString("available").equals("1")) && (jsonObject.getString("lights").equals("1")) && (jsonObject.getString("direction").equals("1")))
//	       {
//	    	   enty.channelConfigurationVector.add(getChannelItem("1", 0x1, enty));
//	       }
//	       if ((jsonObject.getString("available").equals("1")) && (jsonObject.getString("lights").equals("2")) && (jsonObject.getString("direction").equals("1")))
//	       {
//	    	   enty.channelConfigurationVector.add(getChannelItem("1", 0x2, enty));
//	       }
//	       if ((jsonObject.getString("available").equals("1")) && (jsonObject.getString("lights").equals("3")) && (jsonObject.getString("direction").equals("1")))
//	       {
//	    	   enty.channelConfigurationVector.add(getChannelItem("1", 0x4, enty));
//	       }
//	       if ((jsonObject.getString("available").equals("1")) && (jsonObject.getString("lights").equals("4")) && (jsonObject.getString("direction").equals("1")))
//	       {
//	         OutputConfiguration.NorthPassage4 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(jsonObject.getInteger("lights"));
//	       }
//	       if ((jsonObject.getString("available").equals("1")) && (jsonObject.getString("lights").equals("5")) && (jsonObject.getString("direction").equals("1")))
//	       {
//	         OutputConfiguration.NorthPassage5 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(jsonObject.getInteger("lights"));
//	       }
//	       if ((jsonObject.getString("available").equals("1")) && (jsonObject.getString("lights").equals("6")) && (jsonObject.getString("direction").equals("1")))
//	       {
//	         OutputConfiguration.NorthPassage6 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(jsonObject.getInteger("lights"));
//	       }
//	       if ((jsonObject.getString("available").equals("1")) && (jsonObject.getString("lights").equals("7")) && (jsonObject.getString("direction").equals("1")))
//	       {
//	         OutputConfiguration.NorthPassage7 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(jsonObject.getInteger("lights"));
//	       }
//	       if ((jsonObject.getString("available").equals("1")) && (jsonObject.getString("lights").equals("8")) && (jsonObject.getString("direction").equals("1")))
//	       {
//	         OutputConfiguration.NorthPassage8 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(jsonObject.getInteger("lights"));
//	       }
	// 
//	       if ((jsonObject.getString("available").equals("1")) && (jsonObject.getString("lights").equals("1")) && (jsonObject.getString("direction").equals("4")))
//	       {
//	         OutputConfiguration.EastPassage1 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(jsonObject.getInteger("lights"));
//	       }
//	       if ((jsonObject.getString("available").equals("1")) && (jsonObject.getString("lights").equals("2")) && (jsonObject.getString("direction").equals("4")))
//	       {
//	         OutputConfiguration.EastPassage2 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(jsonObject.getInteger("lights"));
//	       }
//	       if ((jsonObject.getString("available").equals("1")) && (jsonObject.getString("lights").equals("3")) && (jsonObject.getString("direction").equals("4")))
//	       {
//	         OutputConfiguration.EastPassage3 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(jsonObject.getInteger("lights"));
//	       }
//	       if ((jsonObject.getString("available").equals("1")) && (jsonObject.getString("lights").equals("4")) && (jsonObject.getString("direction").equals("4")))
//	       {
//	         OutputConfiguration.EastPassage4 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(jsonObject.getInteger("lights"));
//	       }
//	       if ((jsonObject.getString("available").equals("1")) && (jsonObject.getString("lights").equals("5")) && (jsonObject.getString("direction").equals("4")))
//	       {
//	         OutputConfiguration.EastPassage5 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(jsonObject.getInteger("lights"));
//	       }
//	       if ((jsonObject.getString("available").equals("1")) && (jsonObject.getString("lights").equals("6")) && (jsonObject.getString("direction").equals("4")))
//	       {
//	         OutputConfiguration.EastPassage6 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(jsonObject.getInteger("lights"));
//	       }
//	       if ((jsonObject.getString("available").equals("1")) && (jsonObject.getString("lights").equals("7")) && (jsonObject.getString("direction").equals("4")))
//	       {
//	         OutputConfiguration.EastPassage7 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(jsonObject.getInteger("lights"));
//	       }
//	       if ((jsonObject.getString("available").equals("1")) && (jsonObject.getString("lights").equals("8")) && (jsonObject.getString("direction").equals("4")))
//	       {
//	         OutputConfiguration.EastPassage8 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(jsonObject.getInteger("lights"));
//	       }
	// 
//	       if ((jsonObject.getString("available").equals("1")) && (jsonObject.getString("lights").equals("1")) && (jsonObject.getString("direction").equals("7")))
//	       {
//	         OutputConfiguration.SouthPassage1 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(jsonObject.getInteger("lights"));
//	       }
//	       if ((jsonObject.getString("available").equals("1")) && (jsonObject.getString("lights").equals("2")) && (jsonObject.getString("direction").equals("7")))
//	       {
//	         OutputConfiguration.SouthPassage2 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(jsonObject.getInteger("lights"));
//	       }
//	       if ((jsonObject.getString("available").equals("1")) && (jsonObject.getString("lights").equals("3")) && (jsonObject.getString("direction").equals("7")))
//	       {
//	         OutputConfiguration.SouthPassage3 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(jsonObject.getInteger("lights"));
//	       }
//	       if ((jsonObject.getString("available").equals("1")) && (jsonObject.getString("lights").equals("4")) && (jsonObject.getString("direction").equals("7")))
//	       {
//	         OutputConfiguration.SouthPassage4 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(jsonObject.getInteger("lights"));
//	       }
//	       if ((jsonObject.getString("available").equals("1")) && (jsonObject.getString("lights").equals("5")) && (jsonObject.getString("direction").equals("7")))
//	       {
//	         OutputConfiguration.SouthPassage5 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(jsonObject.getInteger("lights"));
//	       }
//	       if ((jsonObject.getString("available").equals("1")) && (jsonObject.getString("lights").equals("6")) && (jsonObject.getString("direction").equals("7")))
//	       {
//	         OutputConfiguration.SouthPassage6 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(jsonObject.getInteger("lights"));
//	       }
//	       if ((jsonObject.getString("available").equals("1")) && (jsonObject.getString("lights").equals("7")) && (jsonObject.getString("direction").equals("7")))
//	       {
//	         OutputConfiguration.SouthPassage7 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(jsonObject.getInteger("lights"));
//	       }
//	       if ((jsonObject.getString("available").equals("1")) && (jsonObject.getString("lights").equals("8")) && (jsonObject.getString("direction").equals("7")))
//	       {
//	         OutputConfiguration.SouthPassage8 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(jsonObject.getInteger("lights"));
//	       }
	// 
//	       if ((jsonObject.getString("available").equals("1")) && (jsonObject.getString("lights").equals("1")) && (jsonObject.getString("direction").equals("A")))
//	       {
//	         OutputConfiguration.WestPassage1 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(jsonObject.getInteger("lights"));
//	       }
//	       if ((jsonObject.getString("available").equals("1")) && (jsonObject.getString("lights").equals("2")) && (jsonObject.getString("direction").equals("A")))
//	       {
//	         OutputConfiguration.WestPassage2 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(jsonObject.getInteger("lights"));
//	       }
//	       if ((jsonObject.getString("available").equals("1")) && (jsonObject.getString("lights").equals("3")) && (jsonObject.getString("direction").equals("A")))
//	       {
//	         OutputConfiguration.WestPassage3 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(jsonObject.getInteger("lights"));
//	       }
//	       if ((jsonObject.getString("available").equals("1")) && (jsonObject.getString("lights").equals("4")) && (jsonObject.getString("direction").equals("A")))
//	       {
//	         OutputConfiguration.WestPassage4 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(jsonObject.getInteger("lights"));
//	       }
//	       if ((jsonObject.getString("available").equals("1")) && (jsonObject.getString("lights").equals("5")) && (jsonObject.getString("direction").equals("A")))
//	       {
//	         OutputConfiguration.WestPassage5 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(jsonObject.getInteger("lights"));
//	       }
//	       if ((jsonObject.getString("available").equals("1")) && (jsonObject.getString("lights").equals("6")) && (jsonObject.getString("direction").equals("A")))
//	       {
//	         OutputConfiguration.WestPassage6 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(jsonObject.getInteger("lights"));
//	       }
//	       if ((jsonObject.getString("available").equals("1")) && (jsonObject.getString("lights").equals("7")) && (jsonObject.getString("direction").equals("A")))
//	       {
//	         OutputConfiguration.WestPassage7 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(jsonObject.getInteger("lights"));
//	       }
//	       if ((jsonObject.getString("available").equals("1")) && (jsonObject.getString("lights").equals("8")) && (jsonObject.getString("direction").equals("A")))
//	       {
//	         OutputConfiguration.WestPassage8 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(jsonObject.getInteger("lights"));
//	       }
	     }
	 
	     Map rtnmap = new HashMap();
	     //ownChannelConfigurationAnswer rtn = signal.setChannelConfiguration(enty);
	     //if (rtn.getSucceed()) {
	     if (true) {
	    	 System.out.println("########################################通道设置2 " + this.signal.getIP()+ "################################" );
	       WriteCommunicationLog(this.signal.getIP() + "通道设置");
	       rtnmap.put("success", "ok");
	     } else {
	       rtnmap.put("success", "");
	     }
	 
	     this.resultObj = new JSONObject(rtnmap);
	     setResultObj(this.resultObj);
	     return "connect";
	   }
	/**
	 * 3.64.4.设置通道配置
     * @return 
     * @throws java.lang.Exception
	 */
	public String WriteChannelConfiguration() throws Exception {
		Map rtnmap = new HashMap();
		/*String data = "{'channelConfiguration':[" +
				"{'northChanne':2,'eastChanne':2,'southChanne':2,'westChanne':1}," +
				"{'northChanne':1,'eastChanne':1,'southChanne':1,'westChanne':1}," +
				"{'northChanne':1,'eastChanne':1,'southChanne':1,'westChanne':1}," +
				"{'northChanne':1,'eastChanne':1,'southChanne':1,'westChanne':1}," +
				"{'northChanne':1,'eastChanne':1,'southChanne':1,'westChanne':1}," +
				"{'northChanne':1,'eastChanne':1,'southChanne':1,'westChanne':1}," +
				"{'northChanne':1,'eastChanne':1,'southChanne':1,'westChanne':1}," +
				"{'northChanne':1,'eastChanne':1,'southChanne':1,'westChanne':1}," +
				"{'northChanne':1,'eastChanne':1,'southChanne':1,'westChanne':1}," +
				"{'northChanne':1,'eastChanne':1,'southChanne':1,'westChanne':1}," +
				"{'northChanne':1,'eastChanne':1,'southChanne':1,'westChanne':1}," +
				"{'northChanne':1,'eastChanne':1,'southChanne':1,'westChanne':1}," +
				"{'northChanne':1,'eastChanne':1,'southChanne':1,'westChanne':1}," +
				"{'northChanne':1,'eastChanne':1,'southChanne':1,'westChanne':1}," +
				"{'northChanne':1,'eastChanne':1,'southChanne':1,'westChanne':1}," +
				"{'northChanne':1,'eastChanne':1,'southChanne':1,'westChanne':1}," +
				"{'northChanne':1,'eastChanne':1,'southChanne':1,'westChanne':1}," +
				"{'northChanne':1,'eastChanne':1,'southChanne':1,'westChanne':1}," +
				"{'northChanne':1,'eastChanne':1,'southChanne':1,'westChanne':1}," +
				"{'northChanne':1,'eastChanne':1,'southChanne':1,'westChanne':1}," +
				"{'northChanne':1,'eastChanne':1,'southChanne':1,'westChanne':1}," +
				"{'northChanne':1,'eastChanne':1,'southChanne':1,'westChanne':1}," +
				"{'northChanne':1,'eastChanne':1,'southChanne':1,'westChanne':1}," +
				"{'northChanne':1,'eastChanne':1,'southChanne':1,'westChanne':1}," +
				"{'northChanne':1,'eastChanne':1,'southChanne':1,'westChanne':1}," +
				"{'northChanne':1,'eastChanne':1,'southChanne':1,'westChanne':1}," +
				"{'northChanne':1,'eastChanne':1,'southChanne':1,'westChanne':1}," +
				"{'northChanne':1,'eastChanne':1,'southChanne':1,'westChanne':1}," +
				"{'northChanne':1,'eastChanne':1,'southChanne':1,'westChanne':1}," +
				"{'northChanne':1,'eastChanne':1,'southChanne':1,'westChanne':1}," +
				"{'northChanne':1,'eastChanne':1,'southChanne':1,'westChanne':1}," +
				"{'northChanne':1,'eastChanne':1,'southChanne':1,'westChanne':1}" +
				"]}";
		setJsonObjects(data);*/
		resultObj = JSONObject.parseObject(getJsonObjects());
	    Map map = new HashMap(); 
	    for(Iterator iter = resultObj.keySet().iterator(); iter.hasNext();){ 
	        String key = (String)iter.next(); 
	        map.put(key, resultObj.get(key)); 
	    } 
	    JSONArray array = JSONArray.parseArray(map.get("channelConfiguration").toString()); 	 
		try {
		     int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
		     Connect(Integer.valueOf(id));
			ownChannelConfigurationEntry enty = new ownChannelConfigurationEntry();
			 for(Iterator iter = array.iterator(); iter.hasNext();){ 
				 JSONObject jsonObject = (JSONObject)iter.next();
				 ChannelConfiguration item  = enty.getChannelConfiguration(); 
				 item.northChanne.setLaneDirection(new ownLaneDirection(jsonObject.getInteger("northChanne")));
				 item.eastChanne.setLaneDirection(new ownLaneDirection(jsonObject.getInteger("eastChanne")));
				 item.southChanne.setLaneDirection(new ownLaneDirection(jsonObject.getInteger("southChanne")));
				 item.westChanne.setLaneDirection(new ownLaneDirection(jsonObject.getInteger("westChanne")));
				 enty.channelConfigurationVector.add(item);
			 }
			ownChannelConfigurationAnswer rtn = signal.setChannelConfiguration(enty);
			if (rtn.getSucceed()) {
				rtnmap.put("success", "ok");
			} else {
				rtnmap.put("success", "");
			}
		} catch (Exception e) {
			rtnmap.put("success", "");
		}
		resultObj = new JSONObject(rtnmap);
		System.out.println(resultObj);
		setResultObj(resultObj);
		return "connect";
	}
	/***
	 * 2.62.1.通知信号
     * @return 
     * @throws java.lang.Exception
	 */
	public String CopySignal() throws Exception {
		String ip = ServletActionContext.getRequest().getParameter("IPSTR");	
		int operationType = Integer.valueOf(ServletActionContext.getRequest().getParameter("OperationType"));
		
		ConnectByIP(ip);
		
		Map rtnmap = new HashMap();
		
		ownCopySignalEntry enty = new ownCopySignalEntry();
		enty._OperationType = ownCopySignalEntry.OperationType.IndexOf(operationType);
		
		ownCopySignalSetAnswer  rtn = signal.setNoticeToSignal(enty);
		
		if (rtn.getSucceed()){
			rtnmap.put("success", "ok");
		}else{
			rtnmap.put("success", "");
		}	
	
		resultObj=new JSONObject(rtnmap); 
		System.out.println(resultObj);
		setResultObj(resultObj);
		
		return "connect";
	}
//   public String readTrafficGudiceScreen() throws Exception {
//     int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
//     int screenNO = Integer.valueOf(ServletActionContext.getRequest().getParameter("screenNO")).intValue();
//     String IP = "";
//     if (ServletActionContext.getRequest().getParameter("IP") != null) {
//       IP = ServletActionContext.getRequest().getParameter("IP").toString();
//     }
//     if (IP.equals(""))
//       Connect(Integer.valueOf(id));
//     else {
//       ConnectByIP(IP);
//     }
// 
//     Map rtnmap = new HashMap();
//     ArrayList al = new ArrayList();
//     ownTrafficGudiceScreenEntry rtn = this.signal.getTrafficGudiceScreen(screenNO);
//     if (rtn.getSucceed()) {
//       for (int i = 0; i < rtn.screensCount(); i++)
//       {
//         Map m = new HashMap();
//         m.put("screenNO", Integer.valueOf(((ownTrafficGudiceScreenEntry.ownTrafficGudiceScreen)rtn.screens.elementAt(i)).screenNo));
//         m.put("screenIP", ((ownTrafficGudiceScreenEntry.ownTrafficGudiceScreen)rtn.screens.elementAt(i)).screenIP);
//         m.put("screenPort", ((ownTrafficGudiceScreenEntry.ownTrafficGudiceScreen)rtn.screens.elementAt(i)).screenPort);
//         al.add(m);
//       }
//       rtnmap.put("total", Integer.valueOf(al.size()));
//       rtnmap.put("rows", al);
//       rtnmap.put("success", "ok");
//     } else {
//       rtnmap.put("success", "");
//     }
// 
//     this.resultObj = new JSONObject(rtnmap);
//     setResultObj(this.resultObj);
// 
//     return "connect";
//   }
//   public String writeTrafficGudiceScreen() throws Exception {
//     int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
//     int screenNO = Integer.valueOf(ServletActionContext.getRequest().getParameter("screenNO")).intValue();
//     String screenIP = ServletActionContext.getRequest().getParameter("screenIP");
//     String screenPort = ServletActionContext.getRequest().getParameter("screenPort");
//     String IP = "";
//     if (ServletActionContext.getRequest().getParameter("IP") != null) {
//       IP = ServletActionContext.getRequest().getParameter("IP").toString();
//     }
//     if (IP.equals(""))
//       Connect(Integer.valueOf(id));
//     else {
//       ConnectByIP(IP);
//     }
//     ownTrafficGudiceScreenEntry entry = new ownTrafficGudiceScreenEntry();
//     ownTrafficGudiceScreenEntry.ownTrafficGudiceScreen en = entry.NewownTrafficGudiceScreen();
//     en.screenNo = screenNO;
//     en.screenPort = screenPort;
//     en.screenIP = screenIP;
// 
//     entry.screens.add(en);
// 
//     Map rtnmap = new HashMap();
//     ownTrafficGudiceScreenAnswer rtn = this.signal.setTrafficGudiceScreen(entry);
//     if (rtn.getSucceed())
//     {
//       rtnmap.put("success", "ok");
//     }
//     else rtnmap.put("success", "");
// 
//     this.resultObj = new JSONObject(rtnmap);
//     setResultObj(this.resultObj);
// 
//     return "connect";
//   }
   
   //诱导屏设置-励研控制板
	/*
	 * 2.47.1.	读诱导屏设置
	 */
        public String ReadInductionInfo() throws Exception {
                int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
                Connect(Integer.valueOf(id));
                ArrayList<Map<String, String>> al = new ArrayList();
                Map rtnmap = new HashMap();
                int ret=0;      
                int thelast=0;
                for (int i = 0; i < 8; i++) {
                        int retry=3;
                        if(thelast==1)retry=0;
                        Map m = new HashMap();
                        String vmsinfo = "";
                        System.out.println("retry="+retry);
                        while(retry>0){
                                vmsinfo = GetVMS(i+1);
                                if(vmsinfo.equals("false")==false){     // get data
                                        if(vmsinfo.equals("nodata")){
                                                thelast=1;
                                                System.out.println("thelast="+thelast);
                                                break;
                                        }
                                        ret++;
                                        System.out.println("ret++="+ret);
                                        break;
                                } 
                                System.out.println("vmsinfo="+ret);
                                System.out.println("retry="+retry);
                                retry--;
                        }
                        if(retry>0){
                                if(thelast==0){
                                        //if(vsminfo.)
                                        m.put("code", i);	
                                       System.out.println("gb:"+vmsinfo);
                                       m.put("content", vmsinfo);
                                       System.out.println("gb2utf:"+vmsinfo);
                                       m.put("available", "1");    
                                       System.out.println("ret="+ret);
                                } else if(thelast==1){
                                        if(i==0)ret=1;
                                        m.put("code", i);	
                                        System.out.println("gb:"+vmsinfo);
                                        m.put("content", "");
                                        System.out.println("gb2utf:"+vmsinfo);
                                        m.put("available", "0");
                                }
                        } else {
                                m.put("code", i);	
                                m.put("content", "");
                                m.put("available", "0");
                                thelast=1;
                        }
                        al.add(m);
                }
                rtnmap.put("total", al.size());
                rtnmap.put("rows", al);  
                if(ret==0)rtnmap.put("success", "");
                else rtnmap.put("success", "ok");
                resultObj=new JSONObject(rtnmap); 
                setResultObj(resultObj); 
                System.out.println(resultObj);
                return "connect";
        }
	/*
	 * 2.47.4.	设置诱导屏信息
	 */
        public String WriteInductionInfo2() throws Exception {
                int id = Integer.parseInt(ServletActionContext.getRequest().getParameter("SIGID"));
                Connect(id);
                resultObj = JSONObject.parseObject(getJsonObjects());
                Map map = new HashMap();
                for(Iterator iter = resultObj.keySet().iterator(); iter.hasNext();){ 
                        String key = (String)iter.next(); 
                        map.put(key, resultObj.get(key)); 
                } 
                JSONArray array = JSONArray.parseArray(map.get("vms").toString()); 	
                List<Signalvmscontent> list = new ArrayList(); 
                Integer no = 1;
                int ret=0;
                int bnew=0;
                for(Iterator iter = array.iterator(); iter.hasNext();){ 
                        JSONObject jsonObject = (JSONObject)iter.next(); 
                        if(jsonObject.getString("available").equals("0")==false){
                                ownInductionInfoEntry InductionInfo = new ownInductionInfoEntry(new byte[]{4});
                                if(bnew==0)InductionInfo.InductionInfoNo = no;
                                else InductionInfo.InductionInfoNo = 0;
                                String contentinfo=jsonObject.getString("content");
                                InductionInfo.strInfo= contentinfo;
                                InductionInfo.InductionInfoLength = contentinfo.length();
                                ownInductionInfoAnswer rtn=signal.setInductionInfo(InductionInfo);
                                if(rtn.getSucceed()){
                                } else {
                                        int result=rtn.getSucceedResult();
                                        if(result==2){
                                                bnew=1;
                                                InductionInfo.InductionInfoNo = 0;
                                                rtn=signal.setInductionInfo(InductionInfo);
                                        } else {
                                                ret++;
                                        }
                                }
                        } else {
                                break;
                        }
                        no = no + 1;
                }
                no=1;
                for(Iterator iter = array.iterator(); iter.hasNext();){ 
                        JSONObject jsonObject = (JSONObject)iter.next(); 
                        if(jsonObject.getString("available").equals("0")){
                                signal.deleteInductionInfo(no);
                        }
                        no = no + 1;
                }
                Map rtnmap = new HashMap();
                if(ret>0)rtnmap.put("success", "");
                else rtnmap.put("success", "ok");
                resultObj=new JSONObject(rtnmap); 
                setResultObj(resultObj); 
                return "connect";
        }
        // 配置单个信息项，功能有效
        public String WriteInductionInfoByNo() throws Exception {
                int id=Integer.parseInt(ServletActionContext.getRequest().getParameter("SIGID"));
                int no=0;//Integer.parseInt(ServletActionContext.getRequest().getParameter("NUM"));
                String info="NULL";//ServletActionContext.getRequest().getParameter("INFO");
                
                resultObj = JSONObject.parseObject(getJsonObjects());
                Map map=new HashMap();
                for(Iterator iter = resultObj.keySet().iterator(); iter.hasNext();){
                        String key=(String)iter.next();
                        map.put(key, resultObj.get(key));
                }
                JSONArray array=JSONArray.parseArray(map.get("systemComponents").toString());
                for(Iterator iter=array.iterator();iter.hasNext();){
                        JSONObject jsonObject=(JSONObject)iter.next();
                        no=(int)jsonObject.getLongValue("NUM");
                        info=jsonObject.getString("INFO");
                }
                if(info.equals("NULL"))info=" ";
                int ret=0;
                try{
                        Connect(id);
                        ownInductionInfoEntry InductionInfo=new ownInductionInfoEntry(new byte[]{4});
                        System.out.println("诱导信息:"+info);
                        InductionInfo.InductionInfoNo=no;
                        InductionInfo.strInfo=info;   
                        InductionInfo.InductionInfoLength=info.length();
                        ownInductionInfoAnswer rtn=signal.setInductionInfo(InductionInfo);
                        if(rtn.getSucceed()){
                                System.out.println("set success="+no);
                                ret=1;
                        }else {
                                int result=rtn.getSucceedResult();
                                if(result==2){
                                        InductionInfo.InductionInfoNo=0;
                                        rtn=signal.setInductionInfo(InductionInfo);   
                                        if(rtn.getSucceed()){
                                                ret=1;
                                        }
                                }
                        }
                }catch(Exception e){
                        System.out.println(e.toString());
                }
                Map rtnmap=new HashMap();
                if(ret==1){
                        rtnmap.put("success", "ok");
                } else {
                        System.out.println("Set failed");
                        rtnmap.put("success", "");
                }
                resultObj=new JSONObject(rtnmap); 
                setResultObj(resultObj); 
                return "connect";
        }
        // 一次写入全部诱导屏信息，功能不稳定
        public String WriteInductionInfo() throws Exception {
	int id=Integer.parseInt(ServletActionContext.getRequest().getParameter("SIGID"));
	Connect(id);
	resultObj = JSONObject.parseObject(getJsonObjects());
	Map map=new HashMap();
	// get params
	for(Iterator iter=resultObj.keySet().iterator();iter.hasNext();){
		String key=(String)iter.next();
		map.put(key, resultObj.get(key));
	}
//	// remove all from signal
//        System.out.println("remove all induction info");
//	for(int i=0;i<8;i++){
//                        if(signal.deleteInductionInfo(i+1).getErrorMessage().equals("")==false){
//                                        System.out.println("remove false, quit "+i);
//			break;
//                                        }
//	}
	int valid=0;	// check if all data are zero
	int bnew=0;		// check if new data begin
	int count=0;	// check valid data count
                     int no=0;
	JSONArray array=JSONArray.parseArray(map.get("vms").toString());
	for(Iterator iter=array.iterator();iter.hasNext();){
		JSONObject jsonObject=(JSONObject)iter.next();
                no++;
		//if(jsonObject.getString("available").equals("0")){
		//	break;
		//}else
                                        {
			if(valid==0)valid=1;
			ownInductionInfoEntry InductionInfo=new ownInductionInfoEntry(new byte[]{4});
			if(bnew==0)InductionInfo.InductionInfoNo=no;
			else InductionInfo.InductionInfoNo=0;
			String contentinfo=jsonObject.getString("content");
                                                               if(jsonObject.getString("available").equals("0"))contentinfo="";
			InductionInfo.strInfo=contentinfo;                                                             
			InductionInfo.InductionInfoLength=contentinfo.length();
			ownInductionInfoAnswer rtn=signal.setInductionInfo(InductionInfo);
			if(rtn.getSucceed()){
                                                                        System.out.println("set success="+no);
			} else {
				int result=rtn.getSucceedResult();
				if(result==2){
					bnew=1;
					InductionInfo.InductionInfoNo=0;
					rtn=signal.setInductionInfo(InductionInfo);
                                                                                        System.out.println("set new="+no);
				}else{
                                                                                        System.out.println("set failed="+no);
					break;
				}
			}
			count++;
		}
	}
	// result
	Map rtnmap=new HashMap();
	if(valid==0){
                        System.out.println("No valid data set");
		rtnmap.put("success", "ok");
	} else if(count>0){
		rtnmap.put("success", "ok");
	} else {
                System.out.println("Set failed");
		rtnmap.put("success", "");
	}
	resultObj=new JSONObject(rtnmap); 
	setResultObj(resultObj); 
	return "connect";
        }
	/*
	 * 2.47.6.	删除诱导屏信息
	 */
        public String DeleteInductionInfo() throws Exception {
                int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
                int inductionInfoNo = Integer.valueOf(ServletActionContext.getRequest().getParameter("InductionInfoNo"));
                Connect(Integer.valueOf(id));
                Map rtnmap = new HashMap();
                ownInductionInfoAnswer rtn = signal.deleteInductionInfo(inductionInfoNo);
                if (rtn.getSucceed()){	
                        rtnmap.put("success", "ok");
                }else{
                        rtnmap.put("success", "");
                }	
                resultObj=new JSONObject(rtnmap); 
                System.out.println(resultObj);
                setResultObj(resultObj);
                return "connect";
        }	
	/*
	 * 2.50.1.	读诱导屏信息控制
	 */
	public String ReadInductionInfoControl() throws Exception {
		
		int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
		Connect(Integer.valueOf(id));
		
		ArrayList<Map<String, String>> al = new ArrayList();
		Map rtnmap = new HashMap();
		ownSignalBaseInformationEntry rtnConfig = signal.getSignalBaseInformation(new ownSignalBaseInformationCommand[] { ownSignalBaseInformationCommand.configuredTGScreenCount });
		if (rtnConfig.getSucceed()) {
			for (int i = 0; i < rtnConfig.configuredTGScreenCount; i++) { 
				ownInductionInfoControlEntry rtn = signal.getInductionInfoControl(i+1);
			    if (rtn.getSucceed()) {
					Map m = new HashMap();
					m.put("InductionInfoNO",rtn.InductionInfoNO);	
					m.put("tguidanceScreenNO",i+1);	
					m.put("tguidanceTemplateNO",rtn.tguidanceTemplateNO);

					al.add(m);
				}else
				{
					rtnmap.put("success", "");
					break;
				}
			} 
                                                rtnmap.put("success", "ok");
		}else
		{
			rtnmap.put("success", "");
		}
		rtnmap.put("total", al.size());
		rtnmap.put("rows", al);
		 
		resultObj=new JSONObject(rtnmap); 
		setResultObj(resultObj); 
		System.out.println(resultObj);
		return "connect";
	}	
	/*
	 * 2.50.4.	写诱导屏信息控制
	 * inductionInfoNO = 0 means stop
	 */
	public String WriteInductionInfoControl() throws Exception {
		Map rtnmap = new HashMap();
		try{
			
			int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
			int inductionInfoNO= Integer.valueOf(ServletActionContext.getRequest().getParameter("inductionInfoNO"));
			int tguidanceScreenNO= Integer.valueOf(ServletActionContext.getRequest().getParameter("tguidanceScreenNO"));
			int tguidanceTemplateNO= Integer.valueOf(ServletActionContext.getRequest().getParameter("tguidanceTemplateNO"));
           
			Connect(Integer.valueOf(id));
			
			ownInductionInfoControlEntry inductionInfoControlEntry = new ownInductionInfoControlEntry();
			
			inductionInfoControlEntry.InductionInfoNO = inductionInfoNO;
			inductionInfoControlEntry.tguidanceScreenNO = tguidanceScreenNO;
			inductionInfoControlEntry.tguidanceTemplateNO = tguidanceTemplateNO;
			ownInductionInfoControlAnswer rtn = signal.setInductionInfoControl(inductionInfoControlEntry);
			if (rtn.getSucceed()){		
				rtnmap.put("success", "ok");
			}else{
				rtnmap.put("success", "");
			}				
		} catch(Exception e){
			rtnmap.put("success", "");
		}
		
		resultObj=new JSONObject(rtnmap); 
		setResultObj(resultObj); 
		
		return "connect";
	}	
	/***
	 * 2.56.读交通诱导屏
     * @return 
     * @throws java.lang.Exception
	 */
	public String readTrafficGudiceScreen() throws Exception {
		int id = Integer.parseInt(ServletActionContext.getRequest().getParameter("SIGID"));
		int screenNO= Integer.valueOf(ServletActionContext.getRequest().getParameter("screenNO"));
		Connect(id);
		
		Map rtnmap = new HashMap();
		ArrayList<Map<String, String>> al = new ArrayList();
		ownTrafficGudiceScreenEntry rtn = signal.getTrafficGudiceScreen(screenNO);
		if (rtn.getSucceed()){	
			for(int i =0; i<rtn.screensCount();i++)
			{
				Map m = new HashMap();		
				m.put("screenNO", rtn.screens.elementAt(i).screenNo);
				m.put("screenIP", rtn.screens.elementAt(i).screenIP);
				m.put("screenPort", rtn.screens.elementAt(i).screenPort);
				al.add(m);
			}
			rtnmap.put("total", al.size());
			rtnmap.put("rows", al);
			rtnmap.put("success", "ok");
		}else{			
			rtnmap.put("success", "");  
		}
		  
		resultObj=new JSONObject(rtnmap); 
		setResultObj(resultObj); 
		
		return "connect";
	}
	public String writeTrafficGudiceScreen() throws Exception {
		int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
		int screenNO= Integer.valueOf(ServletActionContext.getRequest().getParameter("screenNO"));
		String screenIP = ServletActionContext.getRequest().getParameter("screenIP");
		String screenPort = ServletActionContext.getRequest().getParameter("screenPort");
		Connect(Integer.valueOf(id));
		ownTrafficGudiceScreenEntry entry  = new ownTrafficGudiceScreenEntry();
		ownTrafficGudiceScreen en = entry.NewownTrafficGudiceScreen();
		en.screenNo = screenNO ;
		en.screenPort = screenPort;
		en.screenIP = screenIP;
		
		entry.screens.add(en);
		
		Map rtnmap = new HashMap();
		ownTrafficGudiceScreenAnswer rtn = signal.setTrafficGudiceScreen(entry);
	    if (rtn.getSucceed()){	
			
			rtnmap.put("success", "ok");
		}else{			
			rtnmap.put("success", "");  
		}
		  
		resultObj=new JSONObject(rtnmap); 
		setResultObj(resultObj); 
		
		return "connect";
	}
   public String deleteTrafficGudiceScreen() throws Exception {
     int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
     int screenNO = Integer.valueOf(ServletActionContext.getRequest().getParameter("screenNO")).intValue();
     String IP = "";
     if (ServletActionContext.getRequest().getParameter("IP") != null) {
       IP = ServletActionContext.getRequest().getParameter("IP").toString();
     }
     if (IP.equals(""))
       Connect(Integer.valueOf(id));
     else {
       ConnectByIP(IP);
     }
 
     Map rtnmap = new HashMap();
     ownTrafficGudiceScreenAnswer rtn = this.signal.deleteTrafficGudiceScreen(screenNO);
     if (rtn.getSucceed())
     {
       rtnmap.put("success", "ok");
     }
     else rtnmap.put("success", "");
 
     this.resultObj = new JSONObject(rtnmap);
     setResultObj(this.resultObj);
 
     return "connect";
   }
	/*
	 * 	2.65.1.	获取诱导屏模板信息
	 */
	@SuppressWarnings("unchecked")
	public String ReadTGuidanceTemplate() throws Exception {
                try{
		int id = Integer.parseInt(ServletActionContext.getRequest().getParameter("SIGID")); 
		Connect(id);
		
		ArrayList<Map<String, String>> al = new ArrayList();
		Map rtnmap = new HashMap();
		ownSignalBaseInformationEntry rtnConfig = signal.getSignalBaseInformation(new ownSignalBaseInformationCommand[] { ownSignalBaseInformationCommand.configuredTGTemplatgeCount });

                if (rtnConfig.getSucceed()) {
			if(rtnConfig.configuredTGTemplatgeCount==0)
			{
				rtnmap.put("success", "ok");
			}else
			{
			for (int i = 0; i < rtnConfig.configuredTGTemplatgeCount; i++) { 
			ownTGuidanceTemplateEntry rtn = signal.getTGuidanceTemplate(i+1);
			    if (rtn.getSucceed()) {
					Map m = new HashMap();
					m.put("tguidanceNo", (i+1));
					m.put("outputHeight", rtn.outputHeight);
					m.put("outputWidth", rtn.outputWidth);
					m.put("upLeftCornerLeft", rtn.upLeftCornerLeft);
					m.put("upLeftCornerUp", rtn.upLeftCornerUp);
					m.put("fontColor", rtn.fontColor);
					m.put("chineseCharacter", rtn.chineseCharacter);
					m.put("westernCharacter", rtn.westernCharacter);
					m.put("backgroundColor", rtn.backgroundColor);
					m.put("wordsOutputDirection", rtn.wordsOutputDirection);
					m.put("wordsOutputModel", rtn.wordsOutputModel);
					m.put("leftCornerX", rtn.leftCornerX);
					m.put("leftCornerY", rtn.leftCornerY);
					m.put("rightCornerX", rtn.rightCornerX);
					m.put("rightCornerY", rtn.rightCornerY);
					m.put("outputWordsStartX", rtn.outputWordsStartX);
					m.put("outputWordsStartY", rtn.outputWordsStartY);

					al.add(m);
				}else
				{
					rtnmap.put("success", "");
					break;
				}

				rtnmap.put("success", "ok");
			}

			} 
		}else
		{
			rtnmap.put("success", "");
		}
		
		rtnmap.put("total", al.size());
		rtnmap.put("rows", al);
		 
		resultObj=new JSONObject(rtnmap); 
                } catch(Exception e) {
                        System.out.println(e.toString());
                }
		setResultObj(resultObj); 
		System.out.println(resultObj);
		return "connect";
	}
	/*
	 *2.65.4.	设置诱导屏模板数据
	 */
	@SuppressWarnings("unchecked")
	public String WriteTGuidanceTemplate() throws Exception {
		int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
		Connect(Integer.valueOf(id));
		Map rtnmap = new HashMap();
		ownTGuidanceTemplateEntry entry = new ownTGuidanceTemplateEntry();
		entry.tguidanceNo = Integer.valueOf(ServletActionContext.getRequest().getParameter("tgNo"));
		entry.outputHeight = Integer.valueOf(ServletActionContext.getRequest().getParameter("outputHeight"));
		entry.outputWidth = Integer.valueOf(ServletActionContext.getRequest().getParameter("outputWidth"));
		entry.upLeftCornerLeft = Integer.valueOf(ServletActionContext.getRequest().getParameter("upLeftCornerLeft"));
		entry.upLeftCornerUp = Integer.valueOf(ServletActionContext.getRequest().getParameter("upLeftCornerUp"));
		entry.fontColor = Integer.valueOf(ServletActionContext.getRequest().getParameter("fontColor"));
		entry.chineseCharacter = Integer.valueOf(ServletActionContext.getRequest().getParameter("chineseCharacter"));
		entry.westernCharacter = Integer.valueOf(ServletActionContext.getRequest().getParameter("westernCharacter"));
		entry.backgroundColor = Integer.valueOf(ServletActionContext.getRequest().getParameter("backgroundColor"));
		entry.wordsOutputDirection = Integer.valueOf(ServletActionContext.getRequest().getParameter("wordsOutputDirection"));
		entry.wordsOutputModel = Integer.valueOf(ServletActionContext.getRequest().getParameter("wordsOutputModel"));
		entry.leftCornerX = Integer.valueOf(ServletActionContext.getRequest().getParameter("leftCornerX"));
		entry.leftCornerY = Integer.valueOf(ServletActionContext.getRequest().getParameter("leftCornerY"));
		entry.rightCornerX = Integer.valueOf(ServletActionContext.getRequest().getParameter("rightCornerX"));
		entry.rightCornerY = Integer.valueOf(ServletActionContext.getRequest().getParameter("rightCornerY"));
		entry.outputWordsStartX = Integer.valueOf(ServletActionContext.getRequest().getParameter("outputWordsStartX"));
		entry.outputWordsStartY = Integer.valueOf(ServletActionContext.getRequest().getParameter("outputWordsStartY"));
		
		ownTGuidanceTemplateAnswer rtn = signal.setTGuidanceTemplate(entry);
		if (rtn.getSucceed()) {
			rtnmap.put("success", "ok");
		} else {
			rtnmap.put("success", "");
		}
		resultObj = new JSONObject(rtnmap);
		setResultObj(resultObj);
		System.out.println(resultObj);
		return "connect";
	}
	
	/*
	 * 2.65.6.	删除诱导屏模板
	 */
	@SuppressWarnings("unchecked")
	public String DeleteTGuidanceTemplate() throws Exception {
		int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();		
		int tgNo= Integer.valueOf(ServletActionContext.getRequest().getParameter("tgNo"));	
		Connect(Integer.valueOf(id));
		Map rtnmap = new HashMap();	
			
		ownTGuidanceTemplateAnswer rtn = signal.deleteTGuidanceTemplate(tgNo);
		if (rtn.getSucceed()){		
			rtnmap.put("success", "ok");
		}else{
			rtnmap.put("success", "");
		}	
		resultObj=new JSONObject(rtnmap); 
		System.out.println(resultObj);
		setResultObj(resultObj);
		return "connect";
	}
	/*
	 * 2.70 扩展配置数据 A，总共50byte
	 */
	public String readExtensionConfigA() throws Exception{
		int id = Integer.parseInt(ServletActionContext.getRequest().getParameter("SIGID"));
		Connect(id);
		Map rtnmap = new HashMap();
		ArrayList<Map<String, String>> al = new ArrayList();
		ownExtensionConfigAEntry rtn = signal.getExtensionConfigA();
		if(rtn.getSucceed()) {
			rtnmap.put("success", "ok");
			rtnmap.put("QuitTime4Remote", rtn.getQuitTime4Remote());
			rtnmap.put("timeInterval4PersonReq", rtn.getIntervalTime4PersonReq());
		}else {
			rtnmap.put("success", "");
		}
		resultObj = new JSONObject(rtnmap);
		System.out.println(resultObj);
		setResultObj(resultObj);
		return "connect";
	}
	public String writeExtensionConfigA() throws Exception{
		int id = Integer.parseInt(ServletActionContext.getRequest().getParameter("SIGID"));System.out.println("writeExtensionConfigA id="+id);
		int quittime = Integer.parseInt(ServletActionContext.getRequest().getParameter("QuitTime4Remote"));System.out.println("writeExtensionConfigA 001="+quittime);
		int personinterval = Integer.parseInt(ServletActionContext.getRequest().getParameter("timeInterval4PersonReq"));System.out.println("writeExtensionConfigA personinterval="+personinterval);
		Connect(id);
		ownExtensionConfigAEntry entry = new ownExtensionConfigAEntry();
		entry.setIntervalTime4PersonReq(personinterval);System.out.println("writeExtensionConfigA 001");
		entry.setQuitTime4Remote(quittime);System.out.println("writeExtensionConfigA 002");
		Map rtnmap = new HashMap();
		ownCommandEntry rtn = signal.setExtensionConfigA(entry);
		if(rtn==null) {// 这里特殊处理
			rtnmap.put("success", "ok");
		}
		else if (rtn.getSucceed()){		
			rtnmap.put("success", "ok");
		}else{
			rtnmap.put("success", "");
		}	//System.out.println("writeExtensionConfigA 003");
		resultObj=new JSONObject(rtnmap); 
		System.out.println(resultObj);
		setResultObj(resultObj);
		return "connect";
		
	}
	
	@SuppressWarnings("unchecked")
	private String  getFarmat(String str)
	{
		String i = "0";
		if(str.equals("1")){i= "1";}
		if(str.equals("10")){i="2";}
		if(str.equals( "100")){i="3";}
		if(str.equals( "1000")){i="4";}
		if(str.equals( "10000")){i="5";}
		if(str.equals( "100000")){i="6";}
		if(str.equals("1000000")){i="7";}
		if(str.equals("10000000")){i= "8";}
		return i;
	}
        private String getFormatWith8(String str){
                String ret="";
                int loss0=8-str.length();
                if(loss0>0){
                        for(int i=0;i<loss0;i++)ret+="0";
                }
                ret+=str;
                String ss= new StringBuilder(ret).reverse().toString();
                return ss;
        }

	/*
	 * 	2.66.1.	读诱导屏规则信息
	 */
	public String ReadTGuidanceRule() throws Exception {
		int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();	
		//int tgNo= Integer.valueOf(ServletActionContext.getRequest().getParameter("tgNo"));
		String  type = ServletActionContext.getRequest().getParameter("type");
		Connect(Integer.valueOf(id));
		
		ArrayList<Map<String, String>> al = new ArrayList();
		Map rtnmap = new HashMap();
		ownSignalBaseInformationEntry rtnConfig = signal
		.getSignalBaseInformation(new ownSignalBaseInformationCommand[] { ownSignalBaseInformationCommand.configuredTGRulesCount });
		if (rtnConfig.getSucceed()) {
				for (int i = 0; i < rtnConfig.configuredTGRulesCount; i++) {
					
					ownTGuidanceRuleEntry rtn = signal.getTGuidanceRule((i+1));
					if (rtn.getSucceed()) {
						Map m = new HashMap();
	
						m.put("tgRuleNo", (i+1));
						m.put("tgInfoNo", rtn.tgInfoNo);
						m.put("tgTemplateNo", rtn.tgTemplateNo);
						if(type.equals("phase"))
						{
							if(rtn.flowGreater==65535)
							{
								m.put("nchanel",getFormatWith8(Integer.toBinaryString(rtn.nchancel)));
								m.put("echanel", getFormatWith8(Integer.toBinaryString(rtn.echancel)));
								m.put("schanel",getFormatWith8(Integer.toBinaryString(rtn.schancel)));
								m.put("wchanel", getFormatWith8(Integer.toBinaryString(rtn.wchancel)));
								m.put("tgScreenNo", rtn.tgScreenNo);
								al.add(m);
							}
						}
						else
						{
							if(rtn.flowGreater!=65535)
							{
								m.put("flowGreater", rtn.flowGreater);
								m.put("flowLessthan", rtn.flowLessthan);
								m.put("occupancyGreater", rtn.occupancyGreater);
								m.put("occupancyLessthan", rtn.occupancyLessthan);
								m.put("direction", rtn.direction);
								m.put("tgScreenNo", rtn.tgScreenNo);
								al.add(m);
								
							}
						}
						
					}else
					{
						rtnmap.put("success", "");
						break;
					}
				}

				rtnmap.put("success", "ok");

			} else {
				rtnmap.put("success", "");

			}
		
		rtnmap.put("total", al.size());
		rtnmap.put("rows", al);
		 
		resultObj=new JSONObject(rtnmap); 
		setResultObj(resultObj); 
		System.out.println(resultObj);
		return "connect";
	}
	
	/*
	 *2.66.4.	设置诱导屏规则
	 */
        public int getIntvalueByStringArray4Guidance(String vals){
                int ret=0;
                if(vals.length()!=8) return ret;
                if(vals.charAt(0)=='1')ret|=0x1;
                if(vals.charAt(1)=='1')ret|=0x2;
                if(vals.charAt(2)=='1')ret|=0x4;
                if(vals.charAt(3)=='1')ret|=0x8;
                if(vals.charAt(4)=='1')ret|=0x10;
                if(vals.charAt(5)=='1')ret|=0x20;
                if(vals.charAt(6)=='1')ret|=0x40;
                if(vals.charAt(7)=='1')ret|=0x80;
                return ret;
        }
        @SuppressWarnings("unchecked")
        public String WriteTGuidanceRule() throws Exception {
                try{
                        int id = Integer.parseInt(ServletActionContext.getRequest().getParameter("SIGID"));
                        Connect(id);
                        Map rtnmap = new HashMap();
                        ownTGuidanceRuleEntry entry = new ownTGuidanceRuleEntry();
                        String  type = ServletActionContext.getRequest().getParameter("type");//System.out.println("============111");
                        String nchannelArray=ServletActionContext.getRequest().getParameter("nchannel");//System.out.println("============222"+nchannelArray);
                        String echannelArray=ServletActionContext.getRequest().getParameter("echannel");//System.out.println("============333");
                        String schannelArray=ServletActionContext.getRequest().getParameter("schannel");//System.out.println("============444");
                        String wchannelArray=ServletActionContext.getRequest().getParameter("wchannel");//System.out.println("============555");
                        if(type.equals("phase"))
                        {//System.out.println("============666");
                                entry.tgRuleNo= Integer.valueOf(ServletActionContext.getRequest().getParameter("tgRuleNo"));
                                entry.tgInfoNo= Integer.valueOf(ServletActionContext.getRequest().getParameter("tgInfoNo"));
                                entry.tgTemplateNo= Integer.valueOf(ServletActionContext.getRequest().getParameter("tgTemplateNo"));
                                entry.flowGreater= 65535;
                                entry.nchancel= Integer.valueOf(getIntvalueByStringArray4Guidance(nchannelArray));
                                entry.echancel= Integer.valueOf(getIntvalueByStringArray4Guidance(echannelArray));
                                entry.schancel= Integer.valueOf(getIntvalueByStringArray4Guidance(schannelArray));
                                entry.wchancel= Integer.valueOf(getIntvalueByStringArray4Guidance(wchannelArray));
                                entry.direction= 0;
                                entry.tgScreenNo= Integer.valueOf(ServletActionContext.getRequest().getParameter("tgScreenNo"));//System.out.println("============000");
                        }else{
                                entry.tgRuleNo= Integer.valueOf(ServletActionContext.getRequest().getParameter("tgRuleNo"));
                                entry.tgInfoNo= Integer.valueOf(ServletActionContext.getRequest().getParameter("tgInfoNo"));
                                entry.flowGreater= Integer.valueOf(ServletActionContext.getRequest().getParameter("flowGreater"));
                                entry.flowLessthan= Integer.valueOf(ServletActionContext.getRequest().getParameter("flowLessthan"));
                                entry.occupancyGreater= Integer.valueOf(ServletActionContext.getRequest().getParameter("occupancyGreater"));
                                entry.occupancyLessthan= Integer.valueOf(ServletActionContext.getRequest().getParameter("occupancyLessthan"));
                                entry.direction= Integer.valueOf(ServletActionContext.getRequest().getParameter("direction"));
                                entry.tgScreenNo= Integer.valueOf(ServletActionContext.getRequest().getParameter("tgScreenNo"));
                        }
                        ownTGuidanceRuleAnswer rtn = signal.setTGuidanceRule(entry,type);
                        if (rtn.getSucceed()) {
                                rtnmap.put("success", "ok");
                        } else {
                                rtnmap.put("success", "");
                        }
                        resultObj = new JSONObject(rtnmap);   
                }catch(Exception e){
                        System.out.println(e.toString());
                }
                setResultObj(resultObj);
                System.out.println(resultObj);
                return "connect";
        }
	
	/*
	 * 	2.66.6.	删除诱导屏规则
	 */
	@SuppressWarnings("unchecked")
	public String DeleteTGuidanceRule() throws Exception {
		int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
		int tgNo= Integer.valueOf(ServletActionContext.getRequest().getParameter("tgNo"));	
		Connect(Integer.valueOf(id));
		Map rtnmap = new HashMap();	
			
		ownTGuidanceRuleAnswer rtn = signal.deleteTGuidanceRule(tgNo);
		if (rtn.getSucceed()){		
			rtnmap.put("success", "ok");
		}else{
			rtnmap.put("success", "");
		}	
		resultObj=new JSONObject(rtnmap); 
		System.out.println(resultObj);
		setResultObj(resultObj);
		return "connect";
	}
	
	/*
	 * 2.68.1.	查询自动
	 */
	@SuppressWarnings("unchecked")
	public String ReadAutomaticSwitch() throws Exception {
		
		Map rtnmap = new HashMap();	
		try{
			//String ip = ServletActionContext.getRequest().getParameter("IPSTR");	
			int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
			//Connect(ip);
			Connect(Integer.valueOf(id));
			ownAutomaticSwitchEntry rtn = signal.getAutomaticSwitch();
			if (rtn.getSucceed()){	
				rtnmap.put("closeYear", rtn.closeYear);
				rtnmap.put("closeMonth", rtn.closeMonth);
				rtnmap.put("closeDay", rtn.closeDay);
				rtnmap.put("closeHour", rtn.closeHour);
				rtnmap.put("closeMintute", rtn.closeMintute);
				rtnmap.put("closeSeconds", rtn.closeSeconds);
				
				rtnmap.put("openYear", rtn.openYear);
				rtnmap.put("openMonth", rtn.openMonth);
				rtnmap.put("openDay", rtn.openDay);
				rtnmap.put("openHour", rtn.openHour);
				rtnmap.put("openMintute", rtn.openMintute);
				rtnmap.put("openSeconds", rtn.openSeconds);
				
				rtnmap.put("success", "ok");
			}else{
				rtnmap.put("success", "");
			}
		}catch(Exception e)
		{
			rtnmap.put("success", "");
		}						
	      
		resultObj=new JSONObject(rtnmap); 
		setResultObj(resultObj);
		System.out.println(resultObj);
		return "connect";
	}
	/*
	 * 2.68.4.	设置自动
	 */
	@SuppressWarnings("unchecked")
	public String WriteAutomaticSwitch() throws Exception {
		
		//String ip = ServletActionContext.getRequest().getParameter("IPSTR");	
		//Connect(ip);
		int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
		Connect(Integer.valueOf(id));
		
		ownAutomaticSwitchEntry entry  =  new ownAutomaticSwitchEntry(); 
		entry.closeYear = Integer.valueOf(ServletActionContext.getRequest().getParameter("closeYear"));
		entry.closeMonth = Integer.valueOf(ServletActionContext.getRequest().getParameter("closeMonth"));
		entry.closeDay = Integer.valueOf(ServletActionContext.getRequest().getParameter("closeDay"));
		entry.closeHour = Integer.valueOf(ServletActionContext.getRequest().getParameter("closeHour"));
		entry.closeMintute = Integer.valueOf(ServletActionContext.getRequest().getParameter("closeMintute"));
		entry.closeSeconds = Integer.valueOf(ServletActionContext.getRequest().getParameter("closeSeconds"));
        
		entry.openYear = Integer.valueOf(ServletActionContext.getRequest().getParameter("openYear"));
		entry.openMonth = Integer.valueOf(ServletActionContext.getRequest().getParameter("openMonth"));
		entry.openDay = Integer.valueOf(ServletActionContext.getRequest().getParameter("openDay"));
		entry.openHour = Integer.valueOf(ServletActionContext.getRequest().getParameter("openHour"));
		entry.openMintute = Integer.valueOf(ServletActionContext.getRequest().getParameter("openMintute"));
		entry.openSeconds =Integer.valueOf(ServletActionContext.getRequest().getParameter("openSeconds"));
        
		Map rtnmap = new HashMap();
	
		ownAutomaticSwitchAnswer rtn = signal.setAutomaticSwitch(entry);
		if (rtn.getSucceed()){		
			rtnmap.put("success", "ok");
		}else{
			rtnmap.put("success", "");
		}				
	      
		resultObj=new JSONObject(rtnmap); 
		setResultObj(resultObj); 
		return "connect";			     
	}	
   public String Clearalldata() throws Exception
   {
     Map rtnmap = new HashMap();
     try {
       String IP = "";
       if (ServletActionContext.getRequest().getParameter("IP") != null)
         IP = ServletActionContext.getRequest().getParameter("IP").toString();
       int id = 0;
       if (ServletActionContext.getRequest().getParameter("SIGID") != null) {
         id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
       }
       if (IP.equals(""))
         Connect(Integer.valueOf(id));
       else {
         ConnectByIP(IP);
       }
       ownSignalBaseInformationEntry faultCountrtn = this.signal.getSignalBaseInformation(new ownCmdSignalBaseInformation.ownSignalBaseInformationCommand[] { 
         ownCmdSignalBaseInformation.ownSignalBaseInformationCommand.faultCount });
 
       if (faultCountrtn.getSucceed()) {
         ownFaultInfoSetAnswer rtn = this.signal.deleteFaultInfo(0, faultCountrtn.faultCount);
         if (rtn.getSucceed()) {
           rtnmap.put("success", "ok");
           rtnmap.put("count", Integer.valueOf(faultCountrtn.faultCount));
           WriteCommunicationLog(this.signal.getIP() + "清除信号机故障");
         } else {
           rtnmap.put("success", "");
         }
       } else {
         rtnmap.put("success", "");
       }
     }
     catch (Exception e) {
       rtnmap.put("success", "");
     }
 
     this.resultObj = new JSONObject(rtnmap);
     setResultObj(this.resultObj);
     return "connect";
   }
   public String getOfflineStatusInfo() throws Exception{
//         try{
//                 Map rtnmap=new HashMap();
//                 rtnmap.put("offlinestatus", offlineStatus);
//                 rtnmap.put("success", "ok");
//                 this.resultObj=new JSONObject(rtnmap);
//         } catch(Exception e) {
//                 System.out.println(e.toString());
//         }
//         setResultObj(this.resultObj);
         return "connect";
 }

   public String getFTPInfo() throws Exception
   {
           try{
                   Map rtnmap=new HashMap();
                   rtnmap.put("name", "plg");// username
                   rtnmap.put("password", "plg");// password
                   rtnmap.put("port", "21");    // port
                   rtnmap.put("code", "UTF-8");// code
                   rtnmap.put("directory", "/home/plg");// directory
                   rtnmap.put("filename_configure", "configure.xml");
                   rtnmap.put("filename_conflict", "conflict.xml");
                   rtnmap.put("filename_guobiao", "guobiao.xml");
                   rtnmap.put("filename_ntcip", "ntcip.xml");
                   rtnmap.put("success", "ok");
                   this.resultObj = new JSONObject(rtnmap);
           } catch(Exception e) {
                   System.out.println(e.toString());
           }
           setResultObj(this.resultObj);
           return "connect";
   }
   public String DownloadFileByFTP() throws Exception
   {
//           Map rtnmap = new HashMap();
//           try{
//                   int id = Integer.parseInt(ServletActionContext.getRequest().getParameter("SIGID"));
//                   int chk1 = Integer.parseInt(ServletActionContext.getRequest().getParameter("ck1"));
//                   int chk2 = Integer.parseInt(ServletActionContext.getRequest().getParameter("ck2"));
//                   int chk3 = Integer.parseInt(ServletActionContext.getRequest().getParameter("ck3"));
//                   int chk4 = Integer.parseInt(ServletActionContext.getRequest().getParameter("ck4"));
//                   String path = "/upload/user";
//                   Date now = new Date();
//                   path += "/" + now.getTime();
//                   File dir = new File(request.getServletContext().getRealPath(path));
//                   if (!dir.exists()) {
//                           dir.mkdirs();
//                   }
//                   rtnmap.put("directory", request.getServletContext().getRealPath(path));  
//                   Signal signal_loc = new SignalService().FindById(id);
//                   String ip = signal_loc.getIp();
//                   FtpUtils ftputil=new FtpUtils();
//                   ftputil.hostname=ip;
//                   System.out.println("=============ftp enter");
//                   int ret=ftputil.downloadFile4Annuniator(chk1, chk2, chk3, chk4, request.getServletContext().getRealPath(path));
//                   System.out.println("=============ftp ret="+String.valueOf(ret));
//                   if(ret>0){
//                           rtnmap.put("rep", ret);
//                           rtnmap.put("directory", path);
//                           rtnmap.put("success", "ok");
//                   } else {
//                           rtnmap.put("success", "");
//                   }
//           } catch (Exception e) {
//                   System.out.println(e.toString());
//           }
//           this.resultObj = new JSONObject(rtnmap);
//           System.out.println(resultObj);
//           setResultObj(this.resultObj);
           return "connect";
   }
   public String DownloadFileService() throws IOException{       
           // 设置响应数据的mime类型
           Map rtnmap = new HashMap();
           ServletActionContext.getResponse().setContentType("application/x-msdownload");
           // 获取文件名称
           String fileName=ServletActionContext.getRequest().getParameter("filename");
           String directory=ServletActionContext.getRequest().getParameter("directory");
           // 
           ServletActionContext.getResponse().setHeader("Content-Disposition", "attachment; fileName="+URLEncoder.encode(fileName, "UTF-8"));
           // 获取文件所在路径
           // String path = req.getServletContext().getRealPath("/WEB-INF/download");
           // 获取指定文件对象
           directory = "C:\\Tomcat8\\webapps\\SMP\\upload\\images\\user\\1573263898431";
           fileName="1.png";
           File localFile = new File(directory, fileName); 
           // 将文件复制到输出流中，相应给浏览器
           try (ServletOutputStream out = ServletActionContext.getResponse().getOutputStream()) {
                   // 将文件复制到输出流中，相应给浏览器
                   Files.copy(Paths.get(localFile.getAbsolutePath()), out);
                   out.close();
                   rtnmap.put("success", "ok");
           } catch (Exception e) {
                   System.out.println(e.toString());
                   rtnmap.put("success", "");
           }
           this.resultObj = new JSONObject(rtnmap);
           setResultObj(this.resultObj);
           return "connect";
   }
   public String UploadFileService() throws IOException {
           HttpServletRequest req=ServletActionContext.getRequest();
           HttpServletResponse resp=ServletActionContext.getResponse();
           // 验证是否满足要求（post 请求 / enctype 是否以multipart打头
           Map rtnmap = new HashMap();
           boolean isMultipart=ServletFileUpload.isMultipartContent(req); System.out.println("isMultipart="+String.valueOf(isMultipart));
           if(!isMultipart) {
                   rtnmap.put("success", "");
                   this.resultObj = new JSONObject(rtnmap);
                   setResultObj(this.resultObj);
                   return "connect";
           }
           try {
                   boolean flag=true;
                   MultiPartRequestWrapper wrapper = (MultiPartRequestWrapper)request;
                   Enumeration fileParameterNames=wrapper.getFileParameterNames();
                   String path = "/upload/user";
                   Date now = new Date();
                   path += "/" + now.getTime();
                   File dir = new File(request.getServletContext().getRealPath(path));
                   if (!dir.exists()) {
                           dir.mkdirs();
                   }
                   rtnmap.put("directory", path);
                   //rtnmap.put("directory", dir.getAbsolutePath());
                   int uploadnums=0;
                   while(fileParameterNames != null && fileParameterNames.hasMoreElements() && flag){
                           //得到下一个文件域的name属性值
                           String inputName=(String)fileParameterNames.nextElement(); System.out.println("inputName="+inputName);
                           String[] contentType=wrapper.getContentTypes(inputName);
                           if(contentType!=null && contentType.length!=0){
                                   String[] fileNames=wrapper.getFileNames(inputName);
                                   if(fileNames != null && fileNames.length !=0){
                                           File[] files=wrapper.getFiles(inputName);
                                           for(int i=0;i<files.length;i++){
                                                   String fileName=fileNames[i]; System.out.println("fileName="+fileName);
                                                   String fileExt=fileName.substring(fileName.lastIndexOf(".")+1).toLowerCase(); 
                                                   File file=files[i];
                                                   
                                                   File uploadFile = new File(dir, fileName);
                                                   if(!uploadFile.isFile()){
                                                           uploadFile.createNewFile();
                                                   }
                                                   System.out.println(file);
                                                   System.out.println(dir);
                                                   
//                                                   File uploadFile = new File("C:/" + "/" + fileName); //new File("C:/",filename); 
//                                                   if(!uploadFile.isFile()){
//                                                           uploadFile.createNewFile();
//                                                   }
                                                   try {
                                                        FileUtils.copyFile(file, uploadFile);
                                                        
                                                        rtnmap.put(fileName, "ok");
                                                        System.out.println("file "+fileName+" upload successful");
                                                        uploadnums++;
                                                } catch (IOException e) {
                                                        e.printStackTrace();
                                                }
                                           }
                                   }
                           }
                   }
                   if(uploadnums>0)rtnmap.put("success", "ok");
                   else rtnmap.put("success", "");
//                   // 创建一个FileItem的工厂类
//                   FileItemFactory factory = new DiskFileItemFactory();
//                   // 创建一个文件上传处理器（装饰设计模式）
//                   ServletFileUpload upload = new ServletFileUpload(factory);
                   /* Test */
//                   String upfilename=req.getParameter("TESTIMG"); System.out.println("filename="+upfilename);
//                   File[] pics=((MultiPartRequestWrapper)req).getFiles("TESTIMG");
//                   if(pics.length>0){
//                           File file=pics[0]; System.out.println("parse request="+String.valueOf(pics.length));
//                           //file.
//                           String filename=FilenameUtils.getExtension(file.getName());
//                           File uploadFile = new File("C:/" + "/" + filename); //new File("C:/",filename); 
//                           try {
//                                FileUtils.copyFile(file, uploadFile);
//                                System.out.println("file "+filename+" upload successful");
//                           } catch (IOException e) {
//                                e.printStackTrace();
//                           }
//                   }
                   // 解析请求
                   
//                   List<FileItem> items = upload.parseRequest(((MultiPartRequestWrapper)req).getRequest());System.out.println("parse request="+String.valueOf(items.size()));
//                   for(FileItem fileItem : items){
//                           // 判断控件是否是普通控件
//                           if(fileItem.isFormField()){
//                                   System.out.println("form field");//普通控件
//                           } else {
//                                   //上传控件
//                                   String contentType=fileItem.getContentType();
//                                   String filename=FilenameUtils.getExtension(fileItem.getName());
//                                   fileItem.write(new File("C:/", filename));
//                                   System.out.println("file "+filename+" upload successful");
//                                   //return;
//                           }
//                   }
           } catch(Exception e) {
                   System.out.println(e.toString());
           }
           this.resultObj = new JSONObject(rtnmap);
           System.out.println(resultObj);
           setResultObj(this.resultObj);
           return "connect";
   }
   public String send2annuniatorByFTP() throws Exception
   {
//	   int id = Integer.parseInt(ServletActionContext.getRequest().getParameter("SIGID"));
//	   int chk1 = Integer.parseInt(ServletActionContext.getRequest().getParameter("ck1"));
//	   int chk2 = Integer.parseInt(ServletActionContext.getRequest().getParameter("ck2"));
//	   int chk3 = Integer.parseInt(ServletActionContext.getRequest().getParameter("ck3"));
//	   int chk4 = Integer.parseInt(ServletActionContext.getRequest().getParameter("ck4"));
//	   String directory=ServletActionContext.getRequest().getParameter("directory");
//	   Signal signal = new SignalService().FindById(id);
//	   String ip = signal.getIp();
//	   Map rtnmap = new HashMap();
//	   FtpUtils ftputil=new FtpUtils();
//	   ftputil.hostname=ip;
//           File dir = new File(request.getServletContext().getRealPath(directory));
//	   int ret=ftputil.uploadFile2Annuniator(chk1, chk2, chk3, chk4, dir.getAbsolutePath());
//	   if(ret>0)
//	   {
//		   rtnmap.put("rep", ret);
//		   rtnmap.put("success", "ok");
//	   }
//	   else
//	   {
//		   rtnmap.put("success", "");
//	   }
//	   this.resultObj = new JSONObject(rtnmap);
//	   setResultObj(this.resultObj);
	   return "connect";
   }
   public static enum EventType {
	   eventType1("通信故障"),
       eventType2("重启故障"),	//
       eventType3("灯具故障"),
       eventType4("红灯熄灭"),
       eventType5("检测器故障"),
       eventType6("配置方案错误"),
       eventType7("手动控制"),
       eventType8("时钟错误"),
       eventType9("电源异常"),
       eventType10("配时方案转换"),
       eventType11("在线、离线"),
       eventType12("机柜门开启"),
       eventType13("信号电源错误"),
       eventType14("配时方案过渡"),
       eventType15("信号机待命"),
       eventType16("编码格式错误"),
     
       eventType19("输出板硬黄闪"),
       eventType255("异常信息");
 
     private final String value;
 
     private EventType(String value) { this.value = value; }
 
     public String value() {
       return this.value;
     }
   }
   public class OperatorLogInfo
   {
       public int logNo;
       public String logTime;
       public String logtype="";
       public String Remark="";
   }
   public class FaultInfo
   {
     public int Type;
     public int ChildType;
     public String Remark = "";
     public Date EventTime;
     public Date SolveTime;
     public int FaultNo; 
     public FaultInfo()
     {
     }
   }
 }
