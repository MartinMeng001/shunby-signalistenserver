 package com.smp.sysSet.action;
 
 import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.opensymphony.xwork2.ModelDriven;
 import com.smp.base.BaseAction;
 import com.smp.common.TimeHelper;
 import com.smp.sysSet.domain.Eventtype;
 import com.smp.sysSet.domain.Signal;
 import com.smp.sysSet.domain.Signalevent;
 import com.smp.sysSet.serviceImpl.CommonService;
 import com.smp.sysSet.serviceImpl.EventtypeService;
 import com.smp.sysSet.serviceImpl.SignalService;
 import com.smp.sysSet.serviceImpl.SignaleventService;
 import communicate.CommunicateAction;
 import java.text.DateFormat;
 import java.text.SimpleDateFormat;
 import java.util.ArrayList;
 import java.util.Date;
 import java.util.HashMap;
 import java.util.Iterator;
 import java.util.List;
 import java.util.Map;
 import javax.servlet.http.HttpServletRequest;
 import org.apache.struts2.ServletActionContext;
import org.apache.struts2.interceptor.ServletRequestAware;
 
 public class signaleventAction extends BaseAction implements ModelDriven<Signalevent>, ServletRequestAware
 {
   private static final long serialVersionUID = -2935007868903382201L;
   private SignaleventService signaleventService = new SignaleventService();
   private Signalevent signalevent = new Signalevent();
   private Signal signal = new Signal();
   private String fromdate="";
   private List<Signalevent> signaleventlist;
 
   public Signal getSignal()
   {
     return this.signal;
   }
   public void setSignal(Signal signal) {
     this.signal = signal;
   }
   public Signalevent getModel() {
     return this.signalevent;
   }
   public Signalevent getSignalevent() {
     return this.signalevent;
   }
 
   public void setSignalevent(Signalevent Signalevent) {
     this.signalevent = Signalevent;
   }
 
   public List<Signalevent> getSignaleventlist()
   {
     return this.signaleventlist;
   }
 
   public void setSignaleventlist(List<Signalevent> signaleventlist) {
     this.signaleventlist = signaleventlist;
   }
 
   public String Alertpage() throws Exception
   {
     return "alertpage";
   }
 
   protected String Historypage() throws Exception {
     return "historypage";
   }
 
   public String Signalpage() throws Exception {
     return "signalpage";
   }
 
   protected void AddInAction() throws Exception
   {
   }
 
   public String AddSingleEvent() throws Exception
   {
     this.resultObj = JSONObject.parseObject(getJsonObjects());
     Map<String, Object> map = new HashMap<>();
     for (Iterator iter = this.resultObj.keySet().iterator(); iter.hasNext(); ) {
       String key = (String)iter.next();
       map.put(key, this.resultObj.get(key));
     }
     JSONArray array = JSONArray.parseArray(map.get("signalEvent").toString());
     for (Iterator iter = array.iterator(); iter.hasNext(); ) {
       JSONObject jsonObject = (JSONObject)iter.next();
       String eventTimeStr = jsonObject.getString("eventtime");
       Date eventTime = TimeHelper.stringToDate(eventTimeStr);
       if (this.signaleventService.IsCanInsert(jsonObject.getInteger("sigid"), jsonObject.getInteger("eventno"), jsonObject.getInteger("eventchildno"), jsonObject.getString("eventcontent"), eventTime) == 0) {
         Signalevent signalObj = new Signalevent();
         signalObj.setSignal(new SignalService().FindById(Integer.valueOf(jsonObject.getInteger("sigid"))));
         signalObj.setEventtype(null);
         signalObj.setEventcode(Short.valueOf("0"));
         signalObj.setEventno(Integer.valueOf(jsonObject.getInteger("eventno")));
         signalObj.setEventtime(TimeHelper.stringToDate(jsonObject.getString("eventtime")));
         signalObj.setEventvalue(null);
         if (jsonObject.getString("solvetime").equals(""))
           signalObj.setSolvetime(null);
         else {
           signalObj.setSolvetime(TimeHelper.stringToDate(jsonObject.getString("solvetime")));
         }
         signalObj.setEventchildno(Integer.valueOf(jsonObject.getInteger("eventchildno")));
         signalObj.setEventcontent(jsonObject.getString("eventcontent"));
         signalObj.setIslisten("");
         this.signaleventService.Insert(signalObj);
       }
     }
     return "ok";
   }
 
   protected void UpdateInAction()throws Exception{

   }
    public String UpdateSingleEvent() throws Exception
   {
       int ret=0;
       try{
            System.out.println("UpdateSingleEvent enter");
            this.resultObj = JSONObject.parseObject(getJsonObjects());
            Map<String, Object> map = new HashMap<>();
            for (Iterator iter = this.resultObj.keySet().iterator(); iter.hasNext(); ) {
                String key = (String)iter.next();
                map.put(key, this.resultObj.get(key));
            }
            //System.out.println("**********UpdateSingleEvent 01");
            JSONArray array = JSONArray.parseArray(map.get("signalEvent").toString());
            Signalevent signalEventObj=null;
            for (Iterator iter = array.iterator(); iter.hasNext(); ) {
                JSONObject jsonObject = (JSONObject)iter.next();
                Integer eventid=jsonObject.getInteger("eventid");//System.out.println("eventid="+eventid);
                signalEventObj=signaleventService.FindByEventId(eventid); //System.out.println("find by eventid="+signalEventObj);
                if (jsonObject.getString("solvetime").equals(""))signalEventObj.setSolvetime(null);
                else signalEventObj.setSolvetime(TimeHelper.stringToDate(jsonObject.getString("solvetime")));
                this.signaleventService.Update(signalEventObj);
                ret=1;
            }       
       }catch(Exception e){
           System.out.println(e.toString());
       }
       Map<String, Object> map=new HashMap<>();
       if(ret==1)map.put("success", "ok");
       else map.put("success", "");
       this.resultObj=new JSONObject(map);
       System.out.println(this.resultObj.toString());
       setResultObj(this.resultObj);
       return "dayjsonlist";
     //return "ok";
   }
   protected void DelInAction()
     throws Exception
   {
   }
 
   protected void LoadInAction() throws Exception
   {
   }
 
   public String LoadAllJsonList() throws Exception
   {
     List arrlist = this.signaleventService.FindAll();
     ArrayList al = new ArrayList();
     Map map = new HashMap();
     for (int i = 0; i < arrlist.size(); i++) {
       Map m = new HashMap();
       m.put("eventid", ((Signalevent)arrlist.get(i)).getEventid());
       m.put("eventcode", ((Signalevent)arrlist.get(i)).getEventcode());
       m.put("eventno", ((Signalevent)arrlist.get(i)).getEventno());
       m.put("eventtime", String.valueOf(((Signalevent)arrlist.get(i)).getEventtime()).substring(0, 19));
       m.put("eventvalue", ((Signalevent)arrlist.get(i)).getEventvalue());
       m.put("solvetime", String.valueOf(((Signalevent)arrlist.get(i)).getSolvetime()).substring(0, 19));
       m.put("eventchildno", ((Signalevent)arrlist.get(i)).getEventchildno() != null ? ((Signalevent)arrlist.get(i)).getEventchildno() : "");
       m.put("eventcontent", ((Signalevent)arrlist.get(i)).getEventcontent() != null ? ((Signalevent)arrlist.get(i)).getEventcontent() : "");
       al.add(m);
     }
     map.put("total", Integer.valueOf(arrlist.size()));
     map.put("rows", al);
     this.resultObj = new JSONObject(map);
     System.out.println(this.resultObj.toString());
     setResultObj(this.resultObj);
 
     return "alljsonlist";
   }
   // 故障次数按照路口排序 -- 过滤掉开关门和故障回复信息
   public String LoadTroubleOrderByRoadJsonList() throws Exception {
           String sql =   " select c.name,b.ip, count(*) as total  from signalevent a  join SIGNAL B ON  b.sigid=a.sigid join bas_cross c on " +
                   " b.crossid= c.crossid where a.eventcode!=910 and a.solvetime is null " +
                   " group by b.ip, c.name " +
                   " order by total desc";

           List arrlist = new CommonService().execSQLQuery(sql, null);
           ArrayList al = new ArrayList();
           Map map = new HashMap();
           for (int i = 0; i < arrlist.size(); i++) {
                   Map m = new HashMap();
                   Object[] obj = (Object[])arrlist.get(i);
                   m.put("signalcrossname", String.valueOf(obj[0]));
                   m.put("signalip", obj[1] == null ? "" : String.valueOf(obj[1]));
                   m.put("count", obj[2] == null ? "" : String.valueOf(obj[2]));
                   al.add(m);
           }
           map.put("total", Integer.valueOf(arrlist.size()));
           map.put("rows", al);
           this.resultObj = new JSONObject(map);
           System.out.println(this.resultObj.toString());
           setResultObj(this.resultObj);
           return "dayjsonlist";
   }   
   // 故障次数按照路口排序 -- 过滤掉开关门和故障修复信息
   public String LoadTroubleOrderByTypeJsonList() throws Exception {
           String sql =   " select a.eventcode, d.name, count(*) as total from signalevent a   " +
                   " join SIGNAL B ON  b.sigid=a.sigid join bas_cross c on b.crossid= c.crossid join EVENTTYPE d on d.code=a.eventcode " +
                   " where a.eventcode!=910 and a.solvetime is null " +
                   " group by a.eventcode, d.name order by total desc";

           List arrlist = new CommonService().execSQLQuery(sql, null);
           ArrayList al = new ArrayList();
           Map map = new HashMap();
           for (int i = 0; i < arrlist.size(); i++) {
                   Map m = new HashMap();
                   Object[] obj = (Object[])arrlist.get(i);
                   m.put("troublename", String.valueOf(obj[1]));
                   m.put("troubleid", obj[0] == null ? "" : String.valueOf(obj[0]));
                   m.put("count", obj[2] == null ? "" : String.valueOf(obj[2]));
                   al.add(m);
           }
           map.put("total", Integer.valueOf(arrlist.size()));
           map.put("rows", al);
           this.resultObj = new JSONObject(map);
           System.out.println(this.resultObj.toString());
           setResultObj(this.resultObj);
           return "dayjsonlist";
   }      
   // 加载故障根据日期 -- 一天数据
   public String LoadDayJsonList() throws Exception {
           SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
           String getdate = df.format(new Date());
           String alertdate = getdate.substring(0, 10);
           String sql =   " select * from (select a.eventid, a.eventcode, a.eventno, a.eventtime, a.solvetime, a.eventvalue, a.eventchildno," +
                   " a.eventcontent,c.name,b.ip  from signalevent a  join SIGNAL B ON  b.sigid=a.sigid join bas_cross c on " +
                   " b.crossid= c.crossid where to_char(a.eventtime, 'yyyy-mm-dd')= ?" +
                   " order by a.sigid desc,a.solvetime desc,a.eventtime desc) where rownum<=100";
           List params = new ArrayList();
           params.add(alertdate);
           List arrlist = new CommonService().execSQLQuery(sql, params);
           ArrayList al = new ArrayList();
           Map map = new HashMap();
           for (int i = 0; i < arrlist.size(); i++) {
                   Map m = new HashMap();
                   Object[] obj = (Object[])arrlist.get(i);
                   m.put("eventid", String.valueOf(obj[0]));
                   m.put("eventcode", obj[1] == null ? "" : String.valueOf(obj[1]));
                   m.put("eventno", String.valueOf(obj[2]));
                   m.put("eventnocontent", new CommunicateAction().GetEventType(Integer.valueOf(String.valueOf(obj[2])).intValue()));
                   m.put("eventtime", String.valueOf(obj[3]).substring(0, 19));
                   m.put("eventvalue", obj[5] == null ? "" : String.valueOf(obj[5]));
                   m.put("solvetime", obj[4] == null ? "" : String.valueOf(obj[4]).substring(0, 19));
                   m.put("eventchildno", obj[6] == null ? "0" : String.valueOf(obj[6]));
                   Eventtype eventtype = new EventtypeService().FindByChildNo(Integer.valueOf(String.valueOf(obj[2])).intValue(), obj[6] == null ? 0 : Integer.valueOf(String.valueOf(obj[6])).intValue());
                   m.put("eventchildnocontent", eventtype != null ? eventtype.getName() : "");
                   m.put("eventcontent", obj[7] == null ? "" : String.valueOf(obj[7]));
                   m.put("signalcrossname", String.valueOf(obj[8]));
                   m.put("signalip", obj[9] == null ? "" : String.valueOf(obj[9]));
                   al.add(m);
           }
           map.put("total", Integer.valueOf(arrlist.size()));
           map.put("rows", al);
           this.resultObj = new JSONObject(map);
           System.out.println(this.resultObj.toString());
           setResultObj(this.resultObj);
           return "dayjsonlist";
   }
   // 加载故障根据日期 -- 一天内某个时间段数据数据
   public String LoadMinuteInDayJsonList() throws Exception {
            //String test = ServletActionContext.getRequest().getParameter("CurrentDate");
           SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
           String getdate = df.format(new Date());
           String alertdate = ServletActionContext.getRequest().getParameter("CurrentDate"); //getdate.substring(0, 16);//yyyy-MM-dd HH:mm
           //System.out.println(alertdate);
           String sql =   " select * from (select a.eventid, a.eventcode, a.eventno, a.eventtime, a.solvetime, a.eventvalue, a.eventchildno," +
                   " a.eventcontent,c.name,b.ip  from signalevent a  join SIGNAL B ON  b.sigid=a.sigid join bas_cross c on " +
                   " b.crossid= c.crossid where (a.eventtime between to_date('%s', 'yyyy-MM-dd hh24:mi:ss') and to_date('%s', 'yyyy-MM-dd hh24:mi:ss')) " +
                   " order by a.sigid desc,a.solvetime desc,a.eventtime desc) where rownum<=100";//
           String sql2 = String.format(sql, alertdate, getdate);
           //List params = new ArrayList();
           //params.add(alertdate);
           //System.out.println("********sql2="+sql2);
           List arrlist = new CommonService().execSQLQuery(sql2, null);
           //System.out.println("********arrlist size="+arrlist.size());
           ArrayList al = new ArrayList();
           Map map = new HashMap();
           for (int i = 0; i < arrlist.size(); i++) {
                   Map m = new HashMap();
                   Object[] obj = (Object[])arrlist.get(i);
                   m.put("eventid", String.valueOf(obj[0]));
                   m.put("eventcode", obj[1] == null ? "" : String.valueOf(obj[1]));
                   m.put("eventno", String.valueOf(obj[2]));
                   m.put("eventnocontent", new CommunicateAction().GetEventType(Integer.valueOf(String.valueOf(obj[2])).intValue()));
                   m.put("eventtime", String.valueOf(obj[3]).substring(0, 19));
                   m.put("eventvalue", obj[5] == null ? "" : String.valueOf(obj[5]));
                   m.put("solvetime", obj[4] == null ? "" : String.valueOf(obj[4]).substring(0, 19));
                   m.put("eventchildno", obj[6] == null ? "0" : String.valueOf(obj[6]));
                   Eventtype eventtype = new EventtypeService().FindByChildNo(Integer.valueOf(String.valueOf(obj[2])).intValue(), obj[6] == null ? 0 : Integer.valueOf(String.valueOf(obj[6])).intValue());
                   m.put("eventchildnocontent", eventtype != null ? eventtype.getName() : "");
                   m.put("eventcontent", obj[7] == null ? "" : String.valueOf(obj[7]));
                   m.put("signalcrossname", String.valueOf(obj[8]));
                   m.put("signalip", obj[9] == null ? "" : String.valueOf(obj[9]));
                   al.add(m);
           }
           map.put("total", Integer.valueOf(arrlist.size()));
           map.put("rows", al);
           this.resultObj = new JSONObject(map);
           System.out.println(this.resultObj.toString());
           setResultObj(this.resultObj);
           return "dayjsonlist";
   }
   // Power trouble include 漏电-915，进线电压低-914，电源异常（断电预警使用这个故障）-905
   public String LoadPowerTroubleCurrentDay() throws Exception{
       SimpleDateFormat df =new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
       String currentdate = df.format(new Date());
       String alertdate=currentdate.substring(0, 10);
       String sql = "select * from (select a.eventid, a.eventcode, a.eventno, a.eventtime, a.solvetime, a.eventvalue, a.eventchildno, a.eventcontent,c.name,b.ip " +
           " from signalevent a  join SIGNAL B ON  b.sigid=a.sigid join bas_cross c on b.crossid= c.crossid" +
           " where to_char(a.eventtime, 'yyyy-mm-dd')= ? and a.eventcode in (915, 914, 905) and a.solvetime is null" +
           " order by a.eventtime desc, a.sigid desc) where rownum<=100";
       List<Object> params = new ArrayList();
       params.add(alertdate);
       List<Object> arrlist=new CommonService().execSQLQuery(sql, params);
       
       ArrayList<Map> al = new ArrayList();
       Map<String, Object> map = new HashMap();
       for(int i=0;i<arrlist.size();i++){
           Map<String, Object> m=new HashMap();
           Object[] obj=(Object[])arrlist.get(i);
           m.put("eventid", String.valueOf(obj[0]));
           m.put("eventcode", obj[1] == null ? "" : String.valueOf(obj[1]));
           m.put("eventno", String.valueOf(obj[2]));
           m.put("eventnocontent", new CommunicateAction().GetEventType(Integer.valueOf(String.valueOf(obj[2])).intValue()));
           m.put("eventtime", String.valueOf(obj[3]).substring(0, 19));
           m.put("eventvalue", obj[5] == null ? "" : String.valueOf(obj[5]));
           m.put("solvetime", obj[4] == null ? "" : String.valueOf(obj[4]).substring(0, 19));
           m.put("eventchildno", obj[6] == null ? "0" : String.valueOf(obj[6]));
           Eventtype eventtype = new EventtypeService().FindByChildNo(Integer.valueOf(String.valueOf(obj[2])).intValue(), obj[6] == null ? 0 : Integer.valueOf(String.valueOf(obj[6])).intValue());
           m.put("eventchildnocontent", eventtype != null ? eventtype.getName() : "");
           m.put("eventcontent", obj[7] == null ? "" : String.valueOf(obj[7]));
           m.put("signalcrossname", String.valueOf(obj[8]));
           m.put("signalip", obj[9] == null ? "" : String.valueOf(obj[9]));
           al.add(m);           
       }
       map.put("total", Integer.valueOf(arrlist.size()));
       map.put("rows", al);
       this.resultObj = new JSONObject(map);
       System.out.println(this.resultObj.toString());
       setResultObj(this.resultObj);
       return "dayjsonlist";
   }
   // Driver trouble include 灯组全灭-8，信号电源故障-913，输出板硬黄闪-904，信号驱动模块故障-907
   public String LoadDriverTroubleCurrentDay() throws Exception{
       SimpleDateFormat df=new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
       String currentdate = df.format(new Date());
       String alertdate=currentdate.substring(0, 10);
       
       String sql = "select * from (select a.eventid, a.eventcode, a.eventno, a.eventtime, a.solvetime, a.eventvalue, a.eventchildno, a.eventcontent,c.name,b.ip " +
           " from signalevent a  join SIGNAL B ON  b.sigid=a.sigid join bas_cross c on b.crossid= c.crossid" +
           " where to_char(a.eventtime, 'yyyy-mm-dd')= ? and a.eventcode in (8, 913, 904, 907) and a.solvetime is null" +
           " order by a.eventtime desc, a.sigid desc) where rownum<=100";
       List<Object> params=new ArrayList();
       params.add(alertdate);
       List<Object[]> arrlist = new CommonService().execSQLQuery(sql, params);
       ArrayList<Map> al=new ArrayList();
       Map<String, Object> map=new HashMap();
       for(int i=0;i<arrlist.size();i++){
           Map<String, Object> m= new HashMap();
           Object[] obj=arrlist.get(i);
            m.put("eventid", String.valueOf(obj[0]));
           m.put("eventcode", obj[1] == null ? "" : String.valueOf(obj[1]));
           m.put("eventno", String.valueOf(obj[2]));
           m.put("eventnocontent", new CommunicateAction().GetEventType(Integer.valueOf(String.valueOf(obj[2])).intValue()));
           m.put("eventtime", String.valueOf(obj[3]).substring(0, 19));
           m.put("eventvalue", obj[5] == null ? "" : String.valueOf(obj[5]));
           m.put("solvetime", obj[4] == null ? "" : String.valueOf(obj[4]).substring(0, 19));
           m.put("eventchildno", obj[6] == null ? "0" : String.valueOf(obj[6]));
           Eventtype eventtype = new EventtypeService().FindByChildNo(Integer.valueOf(String.valueOf(obj[2])).intValue(), obj[6] == null ? 0 : Integer.valueOf(String.valueOf(obj[6])).intValue());
           m.put("eventchildnocontent", eventtype != null ? eventtype.getName() : "");
           m.put("eventcontent", obj[7] == null ? "" : String.valueOf(obj[7]));
           m.put("signalcrossname", String.valueOf(obj[8]));
           m.put("signalip", obj[9] == null ? "" : String.valueOf(obj[9]));         
           al.add(m);
       }
       map.put("total", arrlist.size());
       map.put("rows", al);
       this.resultObj = new JSONObject(map);
       System.out.println(this.resultObj.toString());
       setResultObj(this.resultObj);
       return "dayjsonlist";
   }
   // Light Trouble include 灯色故障-5，红绿同亮-9，红灯熄灭故障-908
   public String LoadLightTroubleCurrentDay() throws Exception{
       SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
       String currentdate = df.format(new Date());
       String alertdate=currentdate.substring(0, 10);
       
       String sql = "select * from (select a.eventid, a.eventcode, a.eventno, a.eventtime, a.solvetime, a.eventvalue, a.eventchildno, a.eventcontent,c.name,b.ip " +
           " from signalevent a  join SIGNAL B ON  b.sigid=a.sigid join bas_cross c on b.crossid= c.crossid" +
           " where to_char(a.eventtime, 'yyyy-mm-dd')= ? and a.eventcode in (5, 9, 908) and a.solvetime is null" +
           " order by a.eventtime desc, a.sigid desc) where rownum<=100";
       List<Object> params=new ArrayList();
       params.add(alertdate);
       List<Object[]> arrlist=new CommonService().execSQLQuery(sql, params);
       
       ArrayList<Map> al=new ArrayList();
       Map<String, Object> map=new HashMap();
       for(int i=0;i<arrlist.size();i++){
           Map<String, Object> m=new HashMap();
           Object[] obj=arrlist.get(i);
            m.put("eventid", String.valueOf(obj[0]));
           m.put("eventcode", obj[1] == null ? "" : String.valueOf(obj[1]));
           m.put("eventno", String.valueOf(obj[2]));
           m.put("eventnocontent", new CommunicateAction().GetEventType(Integer.valueOf(String.valueOf(obj[2])).intValue()));
           m.put("eventtime", String.valueOf(obj[3]).substring(0, 19));
           m.put("eventvalue", obj[5] == null ? "" : String.valueOf(obj[5]));
           m.put("solvetime", obj[4] == null ? "" : String.valueOf(obj[4]).substring(0, 19));
           m.put("eventchildno", obj[6] == null ? "0" : String.valueOf(obj[6]));
           Eventtype eventtype = new EventtypeService().FindByChildNo(Integer.valueOf(String.valueOf(obj[2])).intValue(), obj[6] == null ? 0 : Integer.valueOf(String.valueOf(obj[6])).intValue());
           m.put("eventchildnocontent", eventtype != null ? eventtype.getName() : "");
           m.put("eventcontent", obj[7] == null ? "" : String.valueOf(obj[7]));
           m.put("signalcrossname", String.valueOf(obj[8]));
           m.put("signalip", obj[9] == null ? "" : String.valueOf(obj[9]));      
           al.add(m);
       }
       map.put("total", arrlist.size());
       map.put("row", al);
       this.resultObj=new JSONObject(map);
       System.out.println(this.resultObj.toString());
       setResultObj(this.resultObj);
       return "dayjsonlist";
   }
   // Crash Trouble include: 绿冲突-7，信号冲突-912
   public String LoadCrashTroubleCurrentDay() throws Exception{
       SimpleDateFormat df=new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
       String currentdate=df.format(new Date());
       String alertdate=currentdate.substring(0, 10);
       
       String sql = "select * from (select a.eventid, a.eventcode, a.eventno, a.eventtime, a.solvetime, a.eventvalue, a.eventchildno, a.eventcontent,c.name,b.ip " +
           " from signalevent a  join SIGNAL B ON  b.sigid=a.sigid join bas_cross c on b.crossid= c.crossid" +
           " where to_char(a.eventtime, 'yyyy-mm-dd')= ? and a.eventcode in (7, 912) and a.solvetime is null" +
           " order by a.eventtime desc, a.sigid desc) where rownum<=100";
       List<Object> params=new ArrayList();
       params.add(alertdate);
       List<Object[]> arrlist=new CommonService().execSQLQuery(sql, params);
       
       ArrayList<Map> al=new ArrayList();
       Map<String, Object> map=new HashMap();
       for(int i=0;i<arrlist.size();i++){
           Map<String, Object> m=new HashMap();
           Object[] obj=arrlist.get(i);
            m.put("eventid", String.valueOf(obj[0]));
           m.put("eventcode", obj[1] == null ? "" : String.valueOf(obj[1]));
           m.put("eventno", String.valueOf(obj[2]));
           m.put("eventnocontent", new CommunicateAction().GetEventType(Integer.valueOf(String.valueOf(obj[2])).intValue()));
           m.put("eventtime", String.valueOf(obj[3]).substring(0, 19));
           m.put("eventvalue", obj[5] == null ? "" : String.valueOf(obj[5]));
           m.put("solvetime", obj[4] == null ? "" : String.valueOf(obj[4]).substring(0, 19));
           m.put("eventchildno", obj[6] == null ? "0" : String.valueOf(obj[6]));
           Eventtype eventtype = new EventtypeService().FindByChildNo(Integer.valueOf(String.valueOf(obj[2])).intValue(), obj[6] == null ? 0 : Integer.valueOf(String.valueOf(obj[6])).intValue());
           m.put("eventchildnocontent", eventtype != null ? eventtype.getName() : "");
           m.put("eventcontent", obj[7] == null ? "" : String.valueOf(obj[7]));
           m.put("signalcrossname", String.valueOf(obj[8]));
           m.put("signalip", obj[9] == null ? "" : String.valueOf(obj[9]));          
           al.add(m);
       }
       map.put("total", arrlist.size());
       map.put("row", al);
       this.resultObj=new JSONObject(map);
       System.out.println(this.resultObj.toString());
       setResultObj(this.resultObj);
       return "dayjsonlist";
   }
   // network communication trouble include: 网络通信故障-1， 在线，离线-909
   public String LoadNetworkTroubleCurrentDay() throws Exception{
       SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
       String currentdate=df.format(new Date());
       String alertdate=currentdate.substring(0, 10);
       
       String sql = "select * from (select a.eventid, a.eventcode, a.eventno, a.eventtime, a.solvetime, a.eventvalue, a.eventchildno, a.eventcontent,c.name,b.ip " +
           " from signalevent a  join SIGNAL B ON  b.sigid=a.sigid join bas_cross c on b.crossid= c.crossid" +
           " where to_char(a.eventtime, 'yyyy-mm-dd')= ? and a.eventcode in (1, 909) and a.solvetime is null" +
           " order by a.eventtime desc, a.sigid desc) where rownum<=100";
       List<Object> params=new ArrayList();
       params.add(alertdate);
       List<Object[]> arrlist=new CommonService().execSQLQuery(sql, params);
       
       ArrayList<Map> al=new ArrayList();
       Map<String, Object> map=new HashMap();
       for(int i=0;i<arrlist.size();i++){
           Map<String, Object> m=new HashMap();
           Object[] obj=arrlist.get(i);
            m.put("eventid", String.valueOf(obj[0]));
           m.put("eventcode", obj[1] == null ? "" : String.valueOf(obj[1]));
           m.put("eventno", String.valueOf(obj[2]));
           m.put("eventnocontent", new CommunicateAction().GetEventType(Integer.valueOf(String.valueOf(obj[2])).intValue()));
           m.put("eventtime", String.valueOf(obj[3]).substring(0, 19));
           m.put("eventvalue", obj[5] == null ? "" : String.valueOf(obj[5]));
           m.put("solvetime", obj[4] == null ? "" : String.valueOf(obj[4]).substring(0, 19));
           m.put("eventchildno", obj[6] == null ? "0" : String.valueOf(obj[6]));
           Eventtype eventtype = new EventtypeService().FindByChildNo(Integer.valueOf(String.valueOf(obj[2])).intValue(), obj[6] == null ? 0 : Integer.valueOf(String.valueOf(obj[6])).intValue());
           m.put("eventchildnocontent", eventtype != null ? eventtype.getName() : "");
           m.put("eventcontent", obj[7] == null ? "" : String.valueOf(obj[7]));
           m.put("signalcrossname", String.valueOf(obj[8]));
           m.put("signalip", obj[9] == null ? "" : String.valueOf(obj[9]));        
           al.add(m);
       }
       map.put("total", arrlist.size());
       map.put("row", al);
       this.resultObj=new JSONObject(map);
       System.out.println(this.resultObj.toString());
       setResultObj(this.resultObj);
       return "dayjsonlist";
   }
   // Other trouble include: 485通信故障-2， 检测值故障-6，检测器通信故障-10，配置方案错误-911
   public String LoadOtherTroubleCurrentDay() throws Exception{
       SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
       String currentdate=df.format(new Date());
       String alertdate=currentdate.substring(0, 10);
       
       String sql = "select * from (select a.eventid, a.eventcode, a.eventno, a.eventtime, a.solvetime, a.eventvalue, a.eventchildno, a.eventcontent,c.name,b.ip " +
           " from signalevent a  join SIGNAL B ON  b.sigid=a.sigid join bas_cross c on b.crossid= c.crossid" +
           " where to_char(a.eventtime, 'yyyy-mm-dd')= ? and a.eventcode in (2, 6, 10, 911) and a.solvetime is null" +
           " order by a.eventtime desc, a.sigid desc) where rownum<=100";
       List<Object> params=new ArrayList();
       params.add(alertdate);
       List<Object[]> arrlist=new CommonService().execSQLQuery(sql, params);
       
       ArrayList<Map> al=new ArrayList();
       Map<String, Object> map=new HashMap();
       for(int i=0;i<arrlist.size();i++){
           Map<String, Object> m=new HashMap();
           Object[] obj=arrlist.get(i);
           m.put("eventid", String.valueOf(obj[0]));
           m.put("eventcode", obj[1] == null ? "" : String.valueOf(obj[1]));
           m.put("eventno", String.valueOf(obj[2]));
           m.put("eventnocontent", new CommunicateAction().GetEventType(Integer.valueOf(String.valueOf(obj[2])).intValue()));
           m.put("eventtime", String.valueOf(obj[3]).substring(0, 19));
           m.put("eventvalue", obj[5] == null ? "" : String.valueOf(obj[5]));
           m.put("solvetime", obj[4] == null ? "" : String.valueOf(obj[4]).substring(0, 19));
           m.put("eventchildno", obj[6] == null ? "0" : String.valueOf(obj[6]));
           Eventtype eventtype = new EventtypeService().FindByChildNo(Integer.valueOf(String.valueOf(obj[2])).intValue(), obj[6] == null ? 0 : Integer.valueOf(String.valueOf(obj[6])).intValue());
           m.put("eventchildnocontent", eventtype != null ? eventtype.getName() : "");
           m.put("eventcontent", obj[7] == null ? "" : String.valueOf(obj[7]));
           m.put("signalcrossname", String.valueOf(obj[8]));
           m.put("signalip", obj[9] == null ? "" : String.valueOf(obj[9]));       
           al.add(m);
       }
       map.put("total", arrlist.size());
       map.put("row", al);
       this.resultObj=new JSONObject(map);
       System.out.println(this.resultObj.toString());
       setResultObj(this.resultObj);
       return "dayjsonlist";
   }   
   // DoorAction, 910
   public String LoadDoorActionCurrentDay() throws Exception{
       SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
       String currentdate=df.format(new Date());
       String alertdate=currentdate.substring(0, 10);
       
       String sql = "select * from (select a.eventid, a.eventcode, a.eventno, a.eventtime, a.solvetime, a.eventvalue, a.eventchildno, a.eventcontent,c.name,b.ip " +
           " from signalevent a  join SIGNAL B ON  b.sigid=a.sigid join bas_cross c on b.crossid= c.crossid" +
           " where to_char(a.eventtime, 'yyyy-mm-dd')= ? and a.eventcode in (910) and a.solvetime is null" +
           " order by a.sigid desc, a.eventtime desc) where rownum<=100";
       List<Object> params=new ArrayList();
       params.add(alertdate);
       List<Object[]> arrlist=new CommonService().execSQLQuery(sql, params);
       
       ArrayList<Map> al=new ArrayList();
       Map<String, Object> map=new HashMap();
       for(int i=0;i<arrlist.size();i++){
           Map<String, Object> m=new HashMap();
           Object[] obj=arrlist.get(i);
           m.put("eventid", String.valueOf(obj[0]));
           m.put("eventcode", obj[1] == null ? "" : String.valueOf(obj[1]));
           m.put("eventno", String.valueOf(obj[2]));
           m.put("eventnocontent", new CommunicateAction().GetEventType(Integer.valueOf(String.valueOf(obj[2])).intValue()));
           m.put("eventtime", String.valueOf(obj[3]).substring(0, 19));
           m.put("eventvalue", obj[5] == null ? "" : String.valueOf(obj[5]));
           m.put("solvetime", obj[4] == null ? "" : String.valueOf(obj[4]).substring(0, 19));
           m.put("eventchildno", obj[6] == null ? "0" : String.valueOf(obj[6]));
           Eventtype eventtype = new EventtypeService().FindByChildNo(Integer.valueOf(String.valueOf(obj[2])).intValue(), obj[6] == null ? 0 : Integer.valueOf(String.valueOf(obj[6])).intValue());
           m.put("eventchildnocontent", eventtype != null ? eventtype.getName() : "");
           m.put("eventcontent", obj[7] == null ? "" : String.valueOf(obj[7]));
           m.put("signalcrossname", String.valueOf(obj[8]));
           m.put("signalip", obj[9] == null ? "" : String.valueOf(obj[9]));       
           al.add(m);
       }
       map.put("total", arrlist.size());
       map.put("row", al);
       this.resultObj=new JSONObject(map);
       System.out.println(this.resultObj.toString());
       setResultObj(this.resultObj);
       return "dayjsonlist";
   }  
   public String LoadConditionJsonList() throws Exception {
	   //System.out.println("LoadConditionJsonList");
	   try
	   {
	     DateFormat fmt = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	     Date fromD = fmt.parse(ServletActionContext.getRequest().getParameter("fromDate"));
	     Date toD = fmt.parse(ServletActionContext.getRequest().getParameter("toDate"));
	     int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
	
		  String sql = "select a.eventid, a.eventcode, a.eventno, a.eventtime, a.solvetime,  " +
		  		       "a.eventvalue, a.eventchildno,a.eventcontent,c.name,b.ip  from signalevent a   " +
		  		       "join SIGNAL b ON  b.sigid=a.sigid join bas_cross c on b.crossid= c.crossid where  " +
		  		       "b.isactive = 1 and a.eventtime between ? and ? and a.sigid=? order by a.sigid desc,a.solvetime  " +
		  		       "desc,a.eventtime desc ";
	 
	     List<Object> params = new ArrayList<Object>();
	     params.add(fromD);
	     params.add(toD);
	     params.add(id);
	     List arrlist = new CommonService().execSQLQuery(sql, params);
	     //System.out.println("LoadConditionJsonList sql OK");
	     ArrayList<Object> al = new ArrayList<Object>();
	     Map<String, Object> map = new HashMap<String, Object>();
	     for (int i = 0; i < arrlist.size(); i++) {
	       Map<String, Object> m = new HashMap<String, Object>();
	       Object[] obj = (Object[])arrlist.get(i);
	       m.put("eventid", String.valueOf(obj[0]));
	       m.put("eventcode", obj[1] == null ? "" : String.valueOf(obj[1]));
	       m.put("eventno", String.valueOf(obj[2]));
	       m.put("eventnocontent", new CommunicateAction().GetEventType(Integer.valueOf(String.valueOf(obj[2])).intValue()));
	       m.put("eventtime", String.valueOf(obj[3]).substring(0, 19));
	       m.put("eventvalue", obj[5] == null ? "" : String.valueOf(obj[5]));
	       m.put("solvetime", obj[4] == null ? "" : String.valueOf(obj[4]).substring(0, 19));
	       m.put("eventchildno", obj[6] == null ? "0" : String.valueOf(obj[6]));
	       Eventtype eventtype = new EventtypeService().FindByChildNo(Integer.valueOf(String.valueOf(obj[2])).intValue(), obj[6] == null ? 0 : Integer.valueOf(String.valueOf(obj[6])).intValue());
	       m.put("eventchildnocontent", eventtype != null ? eventtype.getName() : "");
	       m.put("eventcontent", obj[7] == null ? "" : String.valueOf(obj[7]));
	       m.put("signalcrossname", String.valueOf(obj[8]));
	       m.put("signalip", obj[9] == null ? "" : String.valueOf(obj[9]));
	       al.add(m);
	     }
	 
	     map.put("total", Integer.valueOf(arrlist.size()));
	     map.put("rows", al);
	     //System.out.println("LoadConditionJsonList convert OK");
	     this.resultObj = new JSONObject(map);
	     System.out.println(this.resultObj.toString());
	     setResultObj(this.resultObj);
	   }
	   catch(Exception e)
	   {
		   System.out.println(e.toString());
	   }
     return "conditionjsonlist";
   }
 
   protected String getBasicEventType(String type) {
	   String ret="";
	   if(type.equals("915") || type.equals("914") || type.equals("905")) ret="电源故障";
	   else if(type.equals("913") || type.equals("904") || type.equals("907") || type.equals("8")) ret="驱动故障";
	   else if(type.equals("5") || type.equals("9") || type.equals("908")) ret="信号灯故障";
	   else if(type.equals("7") || type.equals("912")) ret="信号冲突";
	   else if(type.equals("1") || type.equals("909")) ret="在线离线与网络故障";
	   else if(type.equals("911") || type.equals("2") || type.equals("6") || type.equals("10")) ret="其它故障";
	   return ret;
   }
   protected String getReportType4Sql(String typeinfo) {
	   if(typeinfo.length()<6) return "";
	   String ret="";
	   if(typeinfo.charAt(0)=='1') {// power type
		   ret+="915,914,905";
	   }
	   if(typeinfo.charAt(1)=='1') {// driver type
			if(ret!="")ret+=",8,913,904,907";
			else ret+="8,913,904,907";
	   }
	   if(typeinfo.charAt(2)=='1') {// light type
			if(ret!="")ret+=",5,9,908";
			else ret+="5,9,908";
	   }
	   if(typeinfo.charAt(3)=='1') {// crash type
			if(ret!="")ret+=",7,912";
			else ret+="7,912";
	   }
	   if(typeinfo.charAt(4)=='1') {// network type
			if(ret!="")ret+=",1,909";
			else ret+="1,909";
	   }
	   if(typeinfo.charAt(5)=='1') {// other type
			if(ret!="")ret+=",2,6,10,911";
			else ret+="2,6,10,911";
	   }
	   return ret;
   }
   protected String getReportResolved4Sql(String result) {
	   String sqlstring="";
	   if(result.charAt(0)=='1') sqlstring=" and a.solvetime is not null";
	   else if(result.charAt(0)=='2') sqlstring=" and a.solvetime is null";
	   return sqlstring;
   }
   protected String getReportSqlByFmt(String typesql, String resultsql) {
       String sql = "select * from (select a.eventid, a.eventcode, a.eventno, a.eventtime, a.solvetime, a.eventvalue, a.eventchildno, a.eventcontent,c.name,b.ip " +
               " from signalevent a  join SIGNAL B ON  b.sigid=a.sigid join bas_cross c on b.crossid= c.crossid" +
               " where a.eventtime between ? and ? and a.eventcode in ("+ typesql +") "+resultsql+
               " order by a.sigid desc, a.eventtime desc) where rownum<=2000";
       return sql;
   }
   public String LoadReportJsonListByParams() throws Exception{
	   try {
		   DateFormat fmt = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		   Date fromD = fmt.parse(ServletActionContext.getRequest().getParameter("fromDate"));
		   Date toD = fmt.parse(ServletActionContext.getRequest().getParameter("toDate"));
		   String typestr = ServletActionContext.getRequest().getParameter("type");
		   String resultstr = ServletActionContext.getRequest().getParameter("result");
		   //System.out.println("typestr="+typestr);
		   //System.out.println("resultstr="+resultstr);
		   
		   String sqltypeitem = getReportType4Sql(typestr);
		   String resultitem = getReportResolved4Sql(resultstr);
	
		   //System.out.println("typestr1="+sqltypeitem);
		   //System.out.println("resultstr1="+resultitem);
		   if(sqltypeitem=="") {// || resultitem==""
			   Map map=new HashMap();
			   map.put("result", "wrong params");
		       this.resultObj= new JSONObject(map);
		       System.out.println(this.resultObj.toString());
		       setResultObj(this.resultObj);
		   }else {
			   List<Object> params = new ArrayList<Object>();
			   params.add(fromD);
			   params.add(toD);
			   String sql=getReportSqlByFmt(sqltypeitem, resultitem);

		       List<Object[]> arrlist=new CommonService().execSQLQuery(sql, params);
		       
		       ArrayList<Map> al=new ArrayList();
		       Map<String, Object> map=new HashMap();
		       for(int i=0;i<arrlist.size();i++){
		           Map<String, Object> m=new HashMap();
		           Object[] obj=arrlist.get(i);
		           m.put("eventid", String.valueOf(obj[0]));
		           m.put("eventcode", obj[1] == null ? "" : String.valueOf(obj[1]));
		           m.put("eventno", String.valueOf(obj[2]));
		           m.put("eventnocontent", getBasicEventType(String.valueOf(obj[2])));//new CommunicateAction().GetEventType(Integer.valueOf(String.valueOf(obj[2])).intValue())
		           m.put("eventtime", String.valueOf(obj[3]).substring(0, 19));
		           m.put("eventvalue", obj[5] == null ? "" : String.valueOf(obj[5]));
		           m.put("solvetime", obj[4] == null ? "" : String.valueOf(obj[4]).substring(0, 19));
		           m.put("eventchildno", obj[6] == null ? "0" : String.valueOf(obj[6]));
		           Eventtype eventtype = new EventtypeService().FindByChildNo(Integer.valueOf(String.valueOf(obj[2])).intValue(), obj[6] == null ? 0 : Integer.valueOf(String.valueOf(obj[6])).intValue());
		           m.put("eventchildnocontent", eventtype != null ? eventtype.getName() : "");
		           m.put("eventcontent", obj[7] == null ? "" : String.valueOf(obj[7]));
		           m.put("signalcrossname", String.valueOf(obj[8]));
		           m.put("signalip", obj[9] == null ? "" : String.valueOf(obj[9]));       
		           al.add(m);
		       }
		       map.put("total", arrlist.size());
		       map.put("row", al);
		       this.resultObj= new JSONObject(map);
		       System.out.println(this.resultObj.toString());
		       setResultObj(this.resultObj);
		       //return "dayjsonlist";
		   }
	   }catch(Exception e) {
		   System.out.println(e.toString());
	   }
	   return "dayjsonlist";
   }
   public String LoadSigJsonList() throws Exception {
     int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
 
     String sql = "select a.eventid, a.eventcode, a.eventno, a.eventtime, a.solvetime, a.eventvalue, a.eventchildno,a.eventcontent,c.name,b.ip  from signalevent a  join SIGNAL b ON  b.sigid=a.sigid join bas_cross c on b.crossid= c.crossid where b.isactive = 1 and  a.sigid=? order by a.solvetime desc,a.eventtime desc";
 
     List params = new ArrayList();
     params.add(Integer.valueOf(id));
     List arrlist = new CommonService().execSQLQuery(sql, params);
 
     ArrayList al = new ArrayList();
     Map map = new HashMap();
     for (int i = 0; i < arrlist.size(); i++) {
       Map m = new HashMap();
       Object[] obj = (Object[])arrlist.get(i);
       m.put("eventid", String.valueOf(obj[0]));
       m.put("eventcode", obj[1] == null ? "" : String.valueOf(obj[1]));
       m.put("eventno", String.valueOf(obj[2]));
       m.put("eventnocontent", new CommunicateAction().GetEventType(Integer.valueOf(String.valueOf(obj[2])).intValue()));
       m.put("eventtime", String.valueOf(obj[3]).substring(0, 19));
       m.put("eventvalue", obj[5] == null ? "" : String.valueOf(obj[5]));
       m.put("solvetime", obj[4] == null ? "" : String.valueOf(obj[4]).substring(0, 19));
       m.put("eventchildno", obj[6] == null ? "0" : String.valueOf(obj[6]));
       Eventtype eventtype = new EventtypeService().FindByChildNo(Integer.valueOf(String.valueOf(obj[2])).intValue(), obj[6] == null ? 0 : Integer.valueOf(String.valueOf(obj[6])).intValue());
       m.put("eventchildnocontent", eventtype != null ? eventtype.getName() : "");
       m.put("eventcontent", obj[7] == null ? "" : String.valueOf(obj[7]));
       m.put("signalcrossname", String.valueOf(obj[8]));
       m.put("signalip", obj[9] == null ? "" : String.valueOf(obj[9]));
       al.add(m);
     }
 
     map.put("total", Integer.valueOf(arrlist.size()));
     map.put("rows", al);
 
     this.resultObj = new JSONObject(map);
     System.out.println(this.resultObj.toString());
     setResultObj(this.resultObj);
     return "sigjsonlist";
   }
 
   public String LoadTypeJsonList() throws Exception {
     int no = Short.valueOf(ServletActionContext.getRequest().getParameter("no")).shortValue();
     int childno = 0;
     if ((ServletActionContext.getRequest().getParameter("childno") != null) && (!ServletActionContext.getRequest().getParameter("childno").equals("null"))) {
       childno = Integer.valueOf(ServletActionContext.getRequest().getParameter("childno")).intValue();
     }
 
     List params = new ArrayList();
     String sql;
     if (childno == 0) {
        sql = "select a.eventid, a.eventcode, a.eventno, a.eventtime, a.solvetime, a.eventvalue, a.eventchildno,a.eventcontent,c.name,b.ip  from Signalevent a join SIGNAL b ON  b.sigid=a.sigid join bas_cross c on b.crossid= c.crossid where b.isactive = 1 and a.eventno= ? order by a.sigid desc,a.solvetime desc,a.eventtime desc";
 
       params.add(Integer.valueOf(no));
     } else {
       sql = "select a.eventid, a.eventcode, a.eventno, a.eventtime, a.solvetime, a.eventvalue, a.eventchildno,a.eventcontent,c.name,b.ip  from Signalevent a join SIGNAL b ON  b.sigid=a.sigid join bas_cross c on b.crossid= c.crossid where b.isactive = 1 and a.eventno= ? and a.eventchildno = ? order by a.sigid desc,a.solvetime desc,a.eventtime desc";
 
       params.add(Integer.valueOf(no));
       params.add(Integer.valueOf(childno));
     }
 
     List arrlist = new CommonService().execSQLQuery(sql, params);
 
     ArrayList al = new ArrayList();
     Map map = new HashMap();
     for (int i = 0; i < arrlist.size(); i++) {
       Map m = new HashMap();
       Object[] obj = (Object[])arrlist.get(i);
       m.put("eventid", String.valueOf(obj[0]));
       m.put("eventcode", obj[1] == null ? "" : String.valueOf(obj[1]));
       m.put("eventno", String.valueOf(obj[2]));
       m.put("eventnocontent", new CommunicateAction().GetEventType(Integer.valueOf(String.valueOf(obj[2])).intValue()));
       m.put("eventtime", String.valueOf(obj[3]).substring(0, 19));
       m.put("eventvalue", obj[5] == null ? "" : String.valueOf(obj[5]));
       m.put("solvetime", obj[4] == null ? "" : String.valueOf(obj[4]).substring(0, 19));
       m.put("eventchildno", obj[6] == null ? "0" : String.valueOf(obj[6]));
       Eventtype eventtype = new EventtypeService().FindByChildNo(Integer.valueOf(String.valueOf(obj[2])).intValue(), obj[6] == null ? 0 : Integer.valueOf(String.valueOf(obj[6])).intValue());
       m.put("eventchildnocontent", eventtype != null ? eventtype.getName() : "");
       m.put("eventcontent", obj[7] == null ? "" : String.valueOf(obj[7]));
       m.put("signalcrossname", String.valueOf(obj[8]));
       m.put("signalip", obj[9] == null ? "" : String.valueOf(obj[9]));
       al.add(m);
     }
 
     map.put("total", Integer.valueOf(arrlist.size()));
     map.put("rows", al);
 
     this.resultObj = new JSONObject(map);
     System.out.println(this.resultObj.toString());
     setResultObj(this.resultObj);
     return "typejsonlist";
   }
 
   public String LoadActualSigJsonList() throws Exception {
     int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
     List arrlist = this.signaleventService.FindBySingalId(Integer.valueOf(id));
     ArrayList al = new ArrayList();
     Map map = new HashMap();
     for (int i = 0; i < arrlist.size(); i++) {
       Map m = new HashMap();
       m.put("eventid", ((Signalevent)arrlist.get(i)).getEventid());
       m.put("eventcode", ((Signalevent)arrlist.get(i)).getEventcode());
       m.put("eventno", ((Signalevent)arrlist.get(i)).getEventno());
       m.put("eventnocontent", new CommunicateAction().GetEventType(((Signalevent)arrlist.get(i)).getEventno().intValue()));
       m.put("eventtime", String.valueOf(((Signalevent)arrlist.get(i)).getEventtime()).substring(0, 19));
       m.put("eventvalue", ((Signalevent)arrlist.get(i)).getEventvalue());
       m.put("solvetime", String.valueOf(((Signalevent)arrlist.get(i)).getSolvetime()).substring(0, 19));
       m.put("eventchildno", ((Signalevent)arrlist.get(i)).getEventchildno() != null ? ((Signalevent)arrlist.get(i)).getEventchildno() : "");
       Eventtype eventtype = new EventtypeService().FindByChildNo(((Signalevent)arrlist.get(i)).getEventno().intValue(), ((Signalevent)arrlist.get(i)).getEventchildno() != null ? ((Signalevent)arrlist.get(i)).getEventchildno().intValue() : 0);
       m.put("eventchildnocontent", eventtype != null ? eventtype.getName() : "");
       m.put("eventcontent", ((Signalevent)arrlist.get(i)).getEventcontent() != null ? ((Signalevent)arrlist.get(i)).getEventcontent() : "");
       al.add(m);
     }
     map.put("total", Integer.valueOf(arrlist.size()));
     map.put("rows", al);
 
     this.resultObj = new JSONObject(map);
     System.out.println(this.resultObj.toString());
     setResultObj(this.resultObj);
     return "actualsigjsonlist";
   }
 
   public String ClearActualSigEvent() throws Exception {
     int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
     List arrlist = this.signaleventService.FindBySingalId(Integer.valueOf(id));
     ArrayList al = new ArrayList();
     Map map = new HashMap();
     for (int i = 0; i < arrlist.size(); i++) {
       Map m = new HashMap();
       m.put("eventid", ((Signalevent)arrlist.get(i)).getEventid());
       m.put("eventcode", ((Signalevent)arrlist.get(i)).getEventcode());
       m.put("eventno", ((Signalevent)arrlist.get(i)).getEventno());
       m.put("eventnocontent", new CommunicateAction().GetEventType(((Signalevent)arrlist.get(i)).getEventno().intValue()));
       m.put("eventtime", String.valueOf(((Signalevent)arrlist.get(i)).getEventtime()).substring(0, 19));
       m.put("eventvalue", ((Signalevent)arrlist.get(i)).getEventvalue());
       m.put("solvetime", String.valueOf(((Signalevent)arrlist.get(i)).getSolvetime()).substring(0, 19));
       m.put("eventchildno", ((Signalevent)arrlist.get(i)).getEventchildno() != null ? ((Signalevent)arrlist.get(i)).getEventchildno() : "");
       Eventtype eventtype = new EventtypeService().FindByChildNo(((Signalevent)arrlist.get(i)).getEventno().intValue(), ((Signalevent)arrlist.get(i)).getEventchildno() != null ? ((Signalevent)arrlist.get(i)).getEventchildno().intValue() : 0);
       m.put("eventchildnocontent", eventtype != null ? eventtype.getName() : "");
       m.put("eventcontent", ((Signalevent)arrlist.get(i)).getEventcontent() != null ? ((Signalevent)arrlist.get(i)).getEventcontent() : "");
       al.add(m);
     }
     map.put("total", Integer.valueOf(arrlist.size()));
     map.put("rows", al);
 
     this.resultObj = new JSONObject(map);
     System.out.println(this.resultObj.toString());
     setResultObj(this.resultObj);
     return "actualsigclear";
   }
 
   public String LoadJsonEventType() throws Exception {
     String sql = "select t.id, t.name, t.code, t.childcode from EVENTTYPE t order by code asc ";
     List arrlist = new CommonService().execSQLQuery(sql, null);
 
     ArrayList al = new ArrayList();
     Map map = new HashMap();
     for (int i = 0; i < arrlist.size(); i++) {
       Map m = new HashMap();
 
       Object[] o = (Object[])arrlist.get(i);
       m.put("eventcode", String.valueOf(o[0]));
       m.put("eventname", String.valueOf(o[1]));
       m.put("no", String.valueOf(o[2]));
       m.put("childno", String.valueOf(o[3]) == null ? "" : String.valueOf(o[3]));
 
       al.add(m);
     }
     map.put("total", Integer.valueOf(arrlist.size()));
     map.put("rows", al);
 
     this.resultObj = new JSONObject(map);
     System.out.println(this.resultObj.toString());
     setResultObj(this.resultObj);
     return "jsonloadeventtype";
   }
 
   public String LoadJsonEventNo() throws Exception {
     String sql = "select distinct(t.code) as code from EVENTTYPE t order by code asc";
     List arrlist = new CommonService().execSQLQuery(sql, null);
 
     ArrayList al = new ArrayList();
     Map map = new HashMap();
     for (int i = 0; i < arrlist.size(); i++) {
       Map m = new HashMap();
       m.put("eventno", String.valueOf(arrlist.get(i)));
       al.add(m);
     }
     map.put("total", Integer.valueOf(arrlist.size()));
     map.put("rows", al);
 
     this.resultObj = new JSONObject(map);
     System.out.println(this.resultObj.toString());
     setResultObj(this.resultObj);
     return "jsonloadeventno";
   }
 
   public String LoadJsonSignal() throws Exception {
     //List arrlist = new SignalService().FindAll();
     ArrayList al = new ArrayList();
     Map map = new HashMap();
	 String sql = "select distinct a.crossid, a.name, a.code, a.shape, a.longtitude,a.latitude,a.length,b.isown, a.ip, b.sigid, b.code, b.mac, b.ip as signalip, b.ntcip from bas_cross a join signal b on a.crossid = b.crossid, pub_user u where a.isactive = 1 and b.isactive = 1 order by a.name";
	List arrlist = new CommonService().execSQLQuery(sql, null);   
     for (int i = 0; i < arrlist.size(); i++) {    
       Object[] obj = (Object[]) arrlist.get(i);
       if(obj[12] == null)continue;
		//if(String.valueOf(obj[13]).equals("3"))continue;
		//else if(String.valueOf(obj[13]).equals("4"))continue;
		//else m.put("own","大数据控制");
       Map m = new HashMap();
       m.put("sigid", String.valueOf(obj[9]));
       //m.put("isown", String.valueOf(obj[7]));
       String code = String.valueOf(obj[1]);
       code = code + (String.valueOf(obj[12]) == null ? "" : new StringBuilder("(").append(String.valueOf(obj[12])).append(")").toString());
       m.put("code", code);
 
       al.add(m);
     }
     map.put("total", Integer.valueOf(arrlist.size()));
     map.put("rows", al);
 
     this.resultObj = new JSONObject(map);
     System.out.println(this.resultObj.toString());
     setResultObj(this.resultObj);
     return "jsonloadsignal";
   }
 
   public String LoadJsonMonth()
     throws Exception
   {
     int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
     String sql = "select a.eventid, a.eventcode, a.eventno, a.eventtime, a.solvetime, a.eventvalue, a.eventchildno,a.eventcontent  from signalevent a where a.sigid=? and to_char(a.eventtime,'yyyymm')= to_char(Sysdate,'yyyymm') order by a.solvetime desc,a.eventtime desc";
 
     List params = new ArrayList();
     params.add(Integer.valueOf(id));
     List arrlist = new CommonService().execSQLQuery(sql, params);
     ArrayList al = new ArrayList();
     Map map = new HashMap();
     for (int i = 0; i < arrlist.size(); i++) {
       Map m = new HashMap();
       Object[] obj = (Object[])arrlist.get(i);
       m.put("eventid", String.valueOf(obj[0]));
       m.put("eventcode", obj[1] == null ? "" : String.valueOf(obj[1]));
       m.put("eventno", String.valueOf(obj[2]));
       m.put("eventnocontent", new CommunicateAction().GetEventType(Integer.valueOf(String.valueOf(obj[2])).intValue()));
       m.put("eventtime", String.valueOf(obj[3]).substring(0, 19));
       m.put("eventvalue", obj[5] == null ? "" : String.valueOf(obj[5]));
       m.put("solvetime", obj[4] == null ? "" : String.valueOf(obj[4]).substring(0, 19));
       m.put("eventchildno", obj[6] == null ? "0" : String.valueOf(obj[6]));
       Eventtype eventtype = new EventtypeService().FindByChildNo(Integer.valueOf(String.valueOf(obj[2])).intValue(), obj[6] == null ? 0 : Integer.valueOf(String.valueOf(obj[6])).intValue());
       m.put("eventchildnocontent", eventtype != null ? eventtype.getName() : "");
       m.put("eventcontent", obj[7] == null ? "" : String.valueOf(obj[7]));
       al.add(m);
     }
     map.put("total", Integer.valueOf(arrlist.size()));
     map.put("rows", al);
     this.resultObj = new JSONObject(map);
     System.out.println(this.resultObj.toString());
     setResultObj(this.resultObj);
     return "LoadJsonMonth";
   }
 
   public String LoadJsonWeek()
     throws Exception
   {
     int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
     String sql = "select a.eventid, a.eventcode, a.eventno, a.eventtime, a.solvetime, a.eventvalue, a.eventchildno,a.eventcontent  from signalevent a where a.sigid=? and trunc(a.eventtime)>=trunc(Sysdate，'d') and trunc(a.eventtime)<= Next_day(trunc(sysdate,'d'),7) order by a.solvetime desc,a.eventtime desc";
 
     List params = new ArrayList();
     params.add(Integer.valueOf(id));
     List arrlist = new CommonService().execSQLQuery(sql, params);
     ArrayList al = new ArrayList();
     Map map = new HashMap();
     for (int i = 0; i < arrlist.size(); i++) {
       Map m = new HashMap();
       Object[] obj = (Object[])arrlist.get(i);
       m.put("eventid", String.valueOf(obj[0]));
       m.put("eventcode", obj[1] == null ? "" : String.valueOf(obj[1]));
       m.put("eventno", String.valueOf(obj[2]));
       m.put("eventnocontent", new CommunicateAction().GetEventType(Integer.valueOf(String.valueOf(obj[2])).intValue()));
       m.put("eventtime", String.valueOf(obj[3]).substring(0, 19));
       m.put("eventvalue", obj[5] == null ? "" : String.valueOf(obj[5]));
       m.put("solvetime", obj[4] == null ? "" : String.valueOf(obj[4]).substring(0, 19));
       m.put("eventchildno", obj[6] == null ? "0" : String.valueOf(obj[6]));
       Eventtype eventtype = new EventtypeService().FindByChildNo(Integer.valueOf(String.valueOf(obj[2])).intValue(), obj[6] == null ? 0 : Integer.valueOf(String.valueOf(obj[6])).intValue());
       m.put("eventchildnocontent", eventtype != null ? eventtype.getName() : "");
       m.put("eventcontent", obj[7] == null ? "" : String.valueOf(obj[7]));
       al.add(m);
     }
     map.put("total", Integer.valueOf(arrlist.size()));
     map.put("rows", al);
     this.resultObj = new JSONObject(map);
     System.out.println(this.resultObj.toString());
     setResultObj(this.resultObj);
     return "LoadJsonWeek";
   }
 
   public String LoadJsonToday()
     throws Exception
   {
     int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
     String sql = "select a.eventid, a.eventcode, a.eventno, a.eventtime, a.solvetime, a.eventvalue, a.eventchildno,a.eventcontent  from signalevent a where a.sigid=? order by a.solvetime desc,a.eventtime desc";
 
     List params = new ArrayList();
     params.add(Integer.valueOf(id));
     List arrlist = new CommonService().execSQLQuery(sql, params);
     ArrayList al = new ArrayList();
     Map map = new HashMap();
     for (int i = 0; i < arrlist.size(); i++) {
       Map m = new HashMap();
       Object[] obj = (Object[])arrlist.get(i);
       m.put("eventid", String.valueOf(obj[0]));
       m.put("eventcode", obj[1] == null ? "" : String.valueOf(obj[1]));
       m.put("eventno", String.valueOf(obj[2]));
       m.put("eventnocontent", new CommunicateAction().GetEventType(Integer.valueOf(String.valueOf(obj[2])).intValue()));
       m.put("eventtime", String.valueOf(obj[3]).substring(0, 19));
       m.put("eventvalue", obj[5] == null ? "" : String.valueOf(obj[5]));
       m.put("solvetime", obj[4] == null ? "" : String.valueOf(obj[4]).substring(0, 19));
       m.put("eventchildno", obj[6] == null ? "0" : String.valueOf(obj[6]));
       Eventtype eventtype = new EventtypeService().FindByChildNo(Integer.valueOf(String.valueOf(obj[2])).intValue(), obj[6] == null ? 0 : Integer.valueOf(String.valueOf(obj[6])).intValue());
       m.put("eventchildnocontent", eventtype != null ? eventtype.getName() : "");
       m.put("eventcontent", obj[7] == null ? "" : String.valueOf(obj[7]));
       al.add(m);
     }
     map.put("total", Integer.valueOf(arrlist.size()));
     map.put("rows", al);
     this.resultObj = new JSONObject(map);
     System.out.println(this.resultObj.toString());
     setResultObj(this.resultObj);
     return "LoadJsonToday";
   }
 
   public String LoadJsonClear()
     throws Exception
   {
     int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
     String sql = "select a.eventid, a.eventcode, a.eventno, a.eventtime, a.solvetime, a.eventvalue, a.eventchildno,a.eventcontent  from signalevent a where a.sigid=? order by a.solvetime desc,a.eventtime desc";
 
     List params = new ArrayList();
     params.add(Integer.valueOf(id));
     List arrlist = new CommonService().execSQLQuery(sql, params);
     ArrayList al = new ArrayList();
     Map map = new HashMap();
     for (int i = 0; i < arrlist.size(); i++) {
       Map m = new HashMap();
       m.put("eventid", "");
       m.put("eventcode", "");
       m.put("eventno", "");
       m.put("eventnocontent", "");
       m.put("eventtime", "");
       m.put("eventvalue", "");
       m.put("solvetime", "");
       m.put("eventchildno", "");
       m.put("eventchildnocontent", "");
       m.put("eventcontent", "");
       al.add(m);
     }
     map.put("total", Integer.valueOf(arrlist.size()));
     map.put("rows", al);
     this.resultObj = new JSONObject(map);
     System.out.println(this.resultObj.toString());
     setResultObj(this.resultObj);
     return "LoadJsonClear";
   }
 
   protected void LoadListInAction()
     throws Exception
   {
   }
 
   protected void LoadInitInAction()
     throws Exception
   {
   }
 
   protected void LoadBusinessInAction()
     throws Exception
   {
   }
 
   protected void LoadGisInAction()
     throws Exception
   {
   }
 
   protected void LoadGisbackInAction()
     throws Exception
   {
   }
 
   protected void LoadGisleftInAction()
     throws Exception
   {
   }
 
   protected void LoadGisrightInAction()
     throws Exception
   {
   }
 
   protected void LoadGislistInAction() throws Exception
   {
   }
 
   public void setServletRequest(HttpServletRequest arg0)
   {
     this.request = arg0;
   }
 }

