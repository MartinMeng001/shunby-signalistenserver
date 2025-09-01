package com.smp.sysSet.action;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.servlet.http.HttpServletRequest;
import org.apache.struts2.interceptor.ServletRequestAware;
import org.apache.struts2.ServletActionContext;

import serverInfo.ServerInfo;
import com.alibaba.fastjson.JSONObject;
import Monitor.signalstatusmodel;

import com.smp.base.BaseAction;
import com.smp.common.TimeHelper;
import com.smp.sysSet.domain.BasCross;
import com.smp.sysSet.domain.RoadRunLevel;
import com.smp.sysSet.domain.Signal;
import com.smp.sysSet.domain.Signaldayplanitem;
import com.smp.sysSet.domain.Signaldayschedule;
import com.smp.sysSet.domain.Signallights;
import com.smp.sysSet.serviceImpl.BasCrossService;
import com.smp.sysSet.serviceImpl.CommonService;
import com.smp.sysSet.serviceImpl.SignalHolidayscheduleService;
import com.smp.sysSet.serviceImpl.SignallightsService;
import com.smp.sysSet.domain.LevelClass;
import com.smp.sysSet.domain.routetraffic;

import communicate.CommunicateAction;
import communicate.CommunicateListenAction;
import communicate.ownCommand.ownCommandBase;
import communicate.ownCommand.ownCommunicateCore;
import communicate.ownCommand.ownSignalOnlineStatusEntry;
import communicate.ownCommand.ownCommandBase.ownOperationObject;
import communicate.smpCommunicate.ownBatchExecute;
import communicate.smpCommunicate.ownBatchTask;
import communicate.smpCommunicate.ownSignal;

public class MonitorAction extends BaseAction implements ServletRequestAware {
    private static final long serialVersionUID = -2935007868903382201L;
    private HttpServletRequest request;
    private BasCrossService basCrossservice = new BasCrossService();
    private String FilePath = "";
    private String reflesh = "1";
    private JSONObject resultObj;

    public String getReflesh() {
        return reflesh;
    }

    public void setReflesh(String reflesh) {
        this.reflesh = reflesh;
    }

    public static List<signalstatusmodel> signalstatuslist = new ArrayList<signalstatusmodel>();
    private SignalHolidayscheduleService signalHolidayscheduleService = new SignalHolidayscheduleService();
    private Signaldayschedule signaldayschedule = new Signaldayschedule();    
    
    public Signaldayschedule getModel() {
        return signaldayschedule;
    }

    public Signaldayschedule getSignaldayschedule() {
        return signaldayschedule;
    }        

    public void setSignaldayschedule(Signaldayschedule stagetable) {
        this.signaldayschedule = stagetable;
    }
    
    private String jsonObjects;
    
    public String getJsonObjects() {
        return jsonObjects;
    }

    public void setJsonObjects(String jsonObjects) {
        this.jsonObjects = jsonObjects;
    }

    public List<Signaldayschedule> signaldayschedules;
    
    public List<Signaldayschedule> getSignaldayschedules() {
        return signaldayschedules;
    }

    public void setSignaldayschedules(List<Signaldayschedule> signaldayschedules) {
        this.signaldayschedules = signaldayschedules;
    }

    public JSONObject getResultObj() {
        return resultObj;
    }

    public void setResultObj(JSONObject resultObj) {
        this.resultObj = resultObj;
    }

    private int getlevel(routetraffic model, List<LevelClass> levellist) throws Exception {
        int level = 0;
        Iterator<LevelClass> iterator = levellist.iterator();
        while (iterator.hasNext()) { 
            LevelClass temp = iterator.next();
            if ((model.getAvgspeed() >= temp.getMinimum()) && (model.getAvgspeed() < temp.getMaximum())) {
                level = temp.getRunLevel();
                break;
            }
        }
        return level;
    }

    private List<Object[]> GetAllTraffic() throws Exception {    
        String sql = "select c.routeid, case when c.direction='4' or c.direction='5' then '1'"
            + " when c.direction='A' or c.direction='B' then '0' "
            + " when c.direction='1' or c.direction='2' then '1' "
            + " when c.direction='7' or c.direction='8' then '0'  "
            + " else null end as direction,    "
            + " avg(a.speed) as avgspeed , min(nvl(e.class,2)) as roadclass, min(cc.length) as length "
            + " from detectiondata a "
            + " join signal b on a.sigid = b.sigid "
            + " join bas_channelization c  on b.crossid = c.crossid and c.isin = '1' and a.direction = c.direction "
            + " join bas_route cc  on  c.routeid = cc.routeid  "
            + " left join bas_roadcrossroute d  on c.routeid = d.routeid "
            + " left join bas_road e on d.id = e.id "
            + " where (a.isqueuelength =0) and (a.time between ? and ?) "
            + " group by c.routeid, c.direction ";
        
        List<Object> params = new ArrayList<>();            
        params.add(TimeHelper.getIntervalDate(-5));
        params.add(new Date());
        return new CommonService().execSQLQuery(sql, params);
    }

    public String Monitortrafficfollow() throws Exception {    
        ArrayList<Map<String, Object>> al = new ArrayList<>();
        ArrayList<Map<String, Object>> a2 = new ArrayList<>();
        ArrayList<Map<String, Object>> a3 = new ArrayList<>();
        int a21=0, a22=0, a23=0, a24=0, a25=0;
        int a31=0, a32=0, a33=0, a34=0, a35=0;
        Map<String, Object> map = new HashMap<>();
        
        List<RoadRunLevel> levellist = new TrafficLevelAction().getRoadRunLevelXml(FilePath);
        List<Object[]> trafficlist = GetAllTraffic();
        
        for (Object[] o : trafficlist) {
            routetraffic model = new routetraffic(
                Integer.valueOf(String.valueOf(o[0])),
                String.valueOf(o[1]),
                Double.valueOf(String.valueOf(o[2])),
                Integer.valueOf(String.valueOf(o[3]))
            );
            
            Map<String, Object> m = new HashMap<>();
            m.put("routeid", model.getRouteid());
            m.put("leftorrignt", model.getDirection());
            
            int level = 0;
            String rgbcolor = "";
            if (model.getRoadclass() == 0) {
                level = getlevel(model, levellist.get(0).getLevelClasses());
            } else if (model.getRoadclass() == 1) {
                level = getlevel(model, levellist.get(1).getLevelClasses());
            } else {
                level = getlevel(model, levellist.get(2).getLevelClasses());
            }
            
            switch (level) {
                case 1: 
                    rgbcolor = "#70ee07"; 
                    a21 += (model.getRoadclass() < 2 ? 1 : 0); 
                    a31 += (model.getRoadclass() >= 2 ? 1 : 0); 
                    break;
                case 2: 
                    rgbcolor = "#ffea00"; 
                    a22 += (model.getRoadclass() < 2 ? 1 : 0); 
                    a32 += (model.getRoadclass() >= 2 ? 1 : 0); 
                    break;
                case 3: 
                    rgbcolor = "#f5c04d"; 
                    a23 += (model.getRoadclass() < 2 ? 1 : 0); 
                    a33 += (model.getRoadclass() >= 2 ? 1 : 0); 
                    break;
                case 4: 
                    rgbcolor = "#ffaf09"; 
                    a24 += (model.getRoadclass() < 2 ? 1 : 0); 
                    a34 += (model.getRoadclass() >= 2 ? 1 : 0); 
                    break;
                case 5: 
                    rgbcolor = "#fe0000"; 
                    a25 += (model.getRoadclass() < 2 ? 1 : 0); 
                    a35 += (model.getRoadclass() >= 2 ? 1 : 0); 
                    break;
                default: 
                    break;
            }
            m.put("colorrgb", rgbcolor);
            al.add(m);
        }
        
        a2.addAll(createLevelMap(new int[]{a21, a22, a23, a24, a25}));
        a3.addAll(createLevelMap(new int[]{a31, a32, a33, a34, a35}));
        
        map.put("route", al);
        map.put("road1", a2);
        map.put("road2", a3);
        
        resultObj = JSONObject.parseObject(JSONObject.toJSONString(map));
        System.out.println(resultObj.toString());
        
        return "monitortrafficfollow";
    }

    private List<Map<String, Object>> createLevelMap(int[] levels) {
        List<Map<String, Object>> result = new ArrayList<>();
        for (int i = 0; i < levels.length; i++) {
            Map<String, Object> levelMap = new HashMap<>();
            levelMap.put("level", String.valueOf(i + 1));
            levelMap.put("num", levels[i]);
            result.add(levelMap);
        }
        return result;
    }

    public String Monitorlineprepare() throws Exception {    
        return "monitorlineprepare";
    }

    public String Monitorlinetraffictime() throws Exception {    
        ArrayList<Map<String, Object>> al = new ArrayList<>();
        String routeidArray = String.valueOf(ServletActionContext.getRequest().getParameter("routeids"));
        String[] sarray = routeidArray.split(","); 
        Map<String, Object> map = new HashMap<>();
        
        List<Object[]> trafficlist = GetAllTraffic();            
        
        for (int i = 0; i < sarray.length; i++) { 
            Map<String, Object> m = new HashMap<>();
            m.put("routeid", sarray[i]);
            
            String leftorrignt = "0";
            double travelsecond = 0;
            for (Object[] o : trafficlist) {    
                if (String.valueOf(o[0]).equals(sarray[i])) {
                    routetraffic model = new routetraffic(
                        Integer.valueOf(String.valueOf(o[0])),
                        String.valueOf(o[1]),
                        Double.valueOf(String.valueOf(o[2])),
                        Integer.valueOf(String.valueOf(o[3])),
                        Double.valueOf(String.valueOf(o[4]))
                    );
                    leftorrignt = model.getDirection();
                    if (model.getAvgspeed() > 0) {
                        travelsecond = Math.ceil(model.getLength() / ((model.getAvgspeed() * 1000) / 3600));
                    } else {
                        travelsecond = 0;
                    }
                    
                    break;
                }
            }
            m.put("leftorrignt", leftorrignt);
            m.put("traveltime", travelsecond);
            
            al.add(m);
        }
        map.put("route", al);
        
        resultObj = JSONObject.parseObject(JSONObject.toJSONString(map));
        System.out.println(resultObj.toString());
        
        return "monitorlinetraffictime";
    }

    private String GetSignalStatus(String IP) throws Exception {
        String result = "";
        for (int i = 0; i < signalstatuslist.size(); i++) {
            if (signalstatuslist.get(i).getIP().equals(IP)) {
                result = signalstatuslist.get(i).getStatus();
                break;
            }
        }
        return result;
    }

    public String Monitorsignalevent() throws Exception {
        Map<String, Object> map = new HashMap<>();
        ArrayList<Map<String, Object>> al = new ArrayList<>();
        
        try {
            List<Object[]> arrlist = GetCrossWithSignal();
            ownCommunicateCore[] corelist = new ownCommunicateCore[arrlist.size()];
            ownSignal[] signallist = new ownSignal[arrlist.size()];
            int batchport = ServerInfo.getServerBsatchPortMin();                
            for (int i = 0; i < arrlist.size(); i++) {
                Object[] o = arrlist.get(i);
                if (((Signal) o[1]).getIp() != null) {
                    corelist[i] = ownCommunicateCore.getCore(ServerInfo.getServerIP(), batchport + i);
                    corelist[i].Open();                        
                    signallist[i] = new ownSignal(((Signal) o[1]).getIp(), ((Signal) o[1]).getPort(), corelist[i]);    
                }                            
            }
            signalstatuslist.clear();
            final ownBatchExecute be = new ownBatchExecute() {
                @Override
                public void OnExecuteFinished() {
                    System.out.println("end" + System.currentTimeMillis());
                    for (int i = 0; i < this.getTasks().size(); i++) {   
                        ownBatchTask task = this.getTasks().get(i);
                        if (task.CommandOperation == ownOperationObject.SignalOnlineStatus) {
                            String rtnstr = "";
                            if (task.TaskResult.getSucceed()) {
                                ownSignalOnlineStatusEntry rtn = (ownSignalOnlineStatusEntry) task.TaskResult;
                                if (rtn.Communicate && rtn.Detector && rtn.PowerSupply && rtn.Signal && rtn.ConfigurationFileErrors) {
                                    rtnstr = "0";
                                } else {
                                    rtnstr = rtn.Communicate == false ? "通信故障" : "";
                                    rtnstr += rtn.Detector == false ? "检测器故障" : "";
                                    rtnstr += rtn.PowerSupply == false ? "电源故障" : "";
                                    rtnstr += rtn.Signal == false ? "信号故障" : "";
                                    rtnstr += rtn.ConfigurationFileErrors == false ? "配置文件错误" : "";
                                }
                            } else {
                                rtnstr = "无连接";
                            }
                            signalstatuslist.add(new signalstatusmodel(task.TaskSignal.getIP(), rtnstr));
                            System.out.println(rtnstr);
                        }
                    }
                    
                    System.out.println("Detected batch execute finished ========================");
                }
            };
            
            for (int i = 0; i < signallist.length; i++) {
                be.AddTask(new ownBatchTask(
                    signallist[i],                                                        
                    ownCommandBase.ownCommandType.InquireRequest,                
                    ownCommandBase.ownOperationObject.SignalOnlineStatus,    
                    null
                ));    
            }
            
            System.out.println("begin" + System.currentTimeMillis());
            
            be.StartExecute();
            
            for (int i = 0; i < arrlist.size(); i++) {
                Object[] o = arrlist.get(i);
                if (((Signal) o[1]).getIp() != null) {
                    Map<String, Object> m = new HashMap<>();
                    m.put("crossid", ((BasCross) o[0]).getCrossid());
                    m.put("crossname", ((BasCross) o[0]).getName());                        
                    String status = GetSignalStatus(((Signal) o[1]).getIp());
                    m.put("connectstatus", status);
                    m.put("eventno", status == "0" ? "" : status);
                    al.add(m);
                }
            }
        
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        map.put("cross1", al);            
        
        resultObj = JSONObject.parseObject(JSONObject.toJSONString(map));
        setResultObj(resultObj); 
        
        return "monitorsignalevent";
    }

    private String[] getSignalStatus(String ip) throws Exception {
        String[] rtn = new String[8];
        String[] lightstatus = new String[33];
        
        for (int j = 0; j < 33; j++) {
            lightstatus[j] = "0";
        }
        
        for (int j = 0; j < 8; j++) {
            rtn[j] = "0";
        }
        
        if (CommunicateListenAction.GetSingleStatusModel(ip) != null) {
            lightstatus = CommunicateListenAction.GetSingleStatusModel(ip).getStatus();
        }
        
        String[] light = (String[]) ServletActionContext.getRequest().getSession().getAttribute(ip + "light");
        
        if (lightstatus != null) {
            for (int i = 0; i < rtn.length; i++) {
                if (Integer.valueOf(light[i]) == 0) {
                    rtn[i] = "0";
                } else {
                    rtn[i] = lightstatus[Integer.valueOf(light[i]) - 1];
                }
            }
        }
        
        return rtn;
    }
    
    private void PrepareSignallight(String crossids, int crosslength) throws Exception {
        String[] iplist = new String[crosslength];
        String sql = "select a.sigid,a.ip,a.crossid"              
            + " from signal a "            
            + " where a.crossid in (" + crossids + ")";

        List<Object> params = new ArrayList<>();            
        params.add(crossids);
        List<Object[]> siglist = new CommonService().execSQLQuery(sql, null);
        
        for (int i = 0; i < siglist.size(); i++) {
            Object[] obj = siglist.get(i);
            int sigid = Integer.valueOf(String.valueOf(obj[0]));
            String ip = String.valueOf(obj[1]);
            int crossid = Integer.valueOf(String.valueOf(obj[2]));
            iplist[i] = ip;
            
            String[] light = new String[8];
            for (int j = 0; j < 8; j++) {
                light[j] = "0";
            }
            
            List<Signallights> arrlist = new SignallightsService().FindBySingalId(sigid);
            for (Signallights model : arrlist) {
                if (model.getDirection() != null) {
                    String code = model.getCode() == null ? "0" : model.getCode();
                    switch (model.getDirection() + model.getLights()) {
                        case "11": light[0] = code; break;
                        case "12": light[1] = code; break;
                        case "41": light[2] = code; break;
                        case "42": light[3] = code; break;
                        case "71": light[4] = code; break;
                        case "72": light[5] = code; break;
                        case "A1": light[6] = code; break;
                        case "A2": light[7] = code; break;
                    }
                }
            }
            
            ServletActionContext.getRequest().getSession().setAttribute(ip + "light", light);
        }
        
        ServletActionContext.getRequest().getSession().setAttribute("crossip", iplist);
    }

    private void PrepareSignaltime(int lineid, int crosslength, String[] crossips, String crossids) throws Exception {
        String[] Intervallist = new String[crosslength];
        
        String sql = "select a.sigid,a.prephasetime"              
            + " from specialservicecontrol a "            
            + " where a.sid = ?";

        List<Object> params = new ArrayList<>();            
        params.add(lineid);
        
        String sqlSignal = "select a.sigid,a.ip,a.crossid"              
            + " from signal a "            
            + " where a.crossid in (" + crossids + ")";

        List<Object[]> siglist = new CommonService().execSQLQuery(sql, params);
        List<Object[]> signal = new CommonService().execSQLQuery(sqlSignal, null);
        
        for (int index = 0; index < crossips.length; index++) {
            Intervallist[index] = "0";
            
            for (int i = 0; i < siglist.size(); i++) {
                Object[] obj = siglist.get(i);
                String sigid = String.valueOf(obj[0]);
                
                if (signal.get(index)[0].toString().equals(sigid)) {
                    int Interval = (int) TimeHelper.GetTwoDateInterval(new Date(), (Date) obj[1]);
                    Interval = Math.max(Interval, 0);
                    Intervallist[index] = String.valueOf(Interval);
                    break;
                }
            }
        }
        
        ServletActionContext.getRequest().getSession().setAttribute("Intervallist", Intervallist);
    }

    public String Monitorsignalphase() throws Exception {
        ArrayList<Map<String, Object>> al = new ArrayList<>();
        String crossidArrayOfStr = String.valueOf(ServletActionContext.getRequest().getParameter("corssids"));
        
        String[] sarray = crossidArrayOfStr.split(","); 
        String refresh = String.valueOf(ServletActionContext.getRequest().getParameter("refresh"));
        
        if (refresh.equals("1")) {
            PrepareSignallight(crossidArrayOfStr, sarray.length);
        }            
        
        String[] crossips = (String[]) ServletActionContext.getRequest().getSession().getAttribute("crossip");
        
        Map<String, Object> map = new HashMap<>();
        
        for (int i = 0; i < sarray.length; i++) {                
            Map<String, Object> m = new HashMap<>();
            m.put("crossid", sarray[i]);
        
            ArrayList<Map<String, String>> a2 = new ArrayList<>();
            
            String[] status = getSignalStatus(new SignalAction().GetSignalIPByCrossid(sarray[i]));
            
            for (int j = 0; j < status.length; j++) {
                Map<String, String> m2 = new HashMap<>();
                m2.put("direction", String.valueOf(j));            
                m2.put("directionpass", status[j]);
                a2.add(m2);
            }            
            
            m.put("direction", a2);
            al.add(m);
        }
        
        map.put("cross", al);
                                    
        resultObj = JSONObject.parseObject(JSONObject.toJSONString(map));
        System.out.println(resultObj.toString());
        setResultObj(resultObj); 
        
        return "monitorsignalphase";
    }

    public String Monitorlinesignalphase() throws Exception {    
        ArrayList<Map<String, Object>> al = new ArrayList<>();
        String crossidArrayOfStr = String.valueOf(ServletActionContext.getRequest().getParameter("corssids"));
        String[] sarray = crossidArrayOfStr.split(","); 
        
        String refresh = String.valueOf(ServletActionContext.getRequest().getParameter("refresh"));
        
        if (refresh.equals("1")) {
            PrepareSignallight(crossidArrayOfStr, sarray.length);
        }            
        
        String[] crossips = (String[]) ServletActionContext.getRequest().getSession().getAttribute("crossip");
        
        Map<String, Object> map = new HashMap<>();
        
        for (int i = 0; i < sarray.length; i++) {            
            Map<String, Object> m = new HashMap<>();
            m.put("crossid", sarray[i]);
            
            String[] status = getSignalStatus(new SignalAction().GetSignalIPByCrossid(sarray[i]));
            
            ArrayList<Map<String, String>> a2 = new ArrayList<>();
            
            for (int j = 0; j < status.length; j++) {
                Map<String, String> m2 = new HashMap<>();
                m2.put("direction", String.valueOf(j));            
                m2.put("directionpass", status[j]);
                a2.add(m2);
            }            
            
            m.put("direction", a2);
            al.add(m);
        }
        
        map.put("cross", al);
                                    
        resultObj = JSONObject.parseObject(JSONObject.toJSONString(map));
        System.out.println(resultObj.toString());
        setResultObj(resultObj); 
        
        return "monitorlinesignalphase";
    }    

    public String Monitorregionsignalphase() throws Exception {    
        ArrayList<Map<String, Object>> al = new ArrayList<>();
        String crossidArrayOfStr = String.valueOf(ServletActionContext.getRequest().getParameter("corssids"));
        String[] sarray = crossidArrayOfStr.split(","); 
        
        String refresh = String.valueOf(ServletActionContext.getRequest().getParameter("refresh"));
        
        if (refresh.equals("1")) {
            PrepareSignallight(crossidArrayOfStr, sarray.length);
        }            
        
        String[] crossips = (String[]) ServletActionContext.getRequest().getSession().getAttribute("crossip");

        Map<String, Object> map = new HashMap<>();
        
        for (int i = 0; i < sarray.length; i++) {
            BasCross cross = GetCrossByid(Integer.valueOf(sarray[i]));
            
            Map<String, Object> m = new HashMap<>();
            m.put("crossid", cross.getCrossid());
            m.put("crossname", cross.getName());
            
            String[] status = getSignalStatus(new SignalAction().GetSignalIPByCrossid(sarray[i]));
            
            ArrayList<Map<String, String>> a2 = new ArrayList<>();
            
            for (int j = 0; j < status.length; j++) {
                Map<String, String> m2 = new HashMap<>();
                m2.put("direction", String.valueOf(j));            
                m2.put("directionpass", status[j]);
                a2.add(m2);
            }            
            
            m.put("direction", a2);
            al.add(m);
        }
        
        map.put("cross", al);
                                    
        resultObj = JSONObject.parseObject(JSONObject.toJSONString(map));
        System.out.println(resultObj.toString());
        setResultObj(resultObj); 
        
        return "monitorregionsignalphase";
    }

    public String Monitorspecialline() throws Exception {    
        ArrayList<Map<String, Object>> al = new ArrayList<>();
        int lineid = Integer.valueOf(String.valueOf(ServletActionContext.getRequest().getParameter("lineid")));
        String crossidArrayOfStr = String.valueOf(ServletActionContext.getRequest().getParameter("corssids"));
        
        String[] sarray = crossidArrayOfStr.split(","); 
        
        String refresh = String.valueOf(ServletActionContext.getRequest().getParameter("refresh"));
        
        if (refresh.equals("1")) {
            PrepareSignallight(crossidArrayOfStr, sarray.length);
            PrepareSignaltime(lineid, sarray.length, sarray, crossidArrayOfStr);
        }
        
        String[] crossips = (String[]) ServletActionContext.getRequest().getSession().getAttribute("crossip");
        String[] intervallist = (String[]) ServletActionContext.getRequest().getSession().getAttribute("Intervallist");
       
        Map<String, Object> map = new HashMap<>();
        //ArrayList<Map<String, Object>> al = new ArrayList<>();
        for (int i = 0; i < sarray.length; i++) {                
        	
        	Map<String, Object> m = new HashMap<>();
        	m.put("crossid", sarray[i]);

        	ArrayList<Map<String, String>> a2 = new ArrayList<>();

        	String[] status = getSignalStatus(new SignalAction().GetSignalIPByCrossid(sarray[i]));

        	for (int j = 0; j < status.length; j++) {
        	    Map<String, String> m2 = new HashMap<>();
        	    m2.put("direction", String.valueOf(j));            
        	    m2.put("directionpass", status[j]);
        	    a2.add(m2);
        	}            

        	m.put("direction", a2);
        	m.put("interval", intervallist[i]);
        	al.add(m);
        }
        
        map.put("cross", al);
                                    
        resultObj = JSONObject.parseObject(JSONObject.toJSONString(map));
        System.out.println(resultObj.toString());
        setResultObj(resultObj); 

        return "monitorspecialline";
    }
   
    private List<Object[]> GetCrossWithSignal() throws Exception {
        List<Object[]> arrlist = basCrossservice.findAllWithSignal();
        return arrlist;
    }
    
    private BasCross GetCrossByid(int id) throws Exception {
        return basCrossservice.findById(Integer.valueOf(id));
    }

	@Override
	public void setServletRequest(HttpServletRequest arg0) {
		// TODO Auto-generated method stub
		
	}
}