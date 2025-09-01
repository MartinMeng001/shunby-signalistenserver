 package com.smp.sysSet.action;
 
 import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.opensymphony.xwork2.ModelDriven;
 import com.smp.base.BaseAction;
 import com.smp.common.ClearChild;
 import com.smp.common.Common;
 import com.smp.sysSet.domain.BasCross;
 import com.smp.sysSet.domain.Signal;
 import com.smp.sysSet.domain.Signalscheme;
 import com.smp.sysSet.domain.SignalschemeTrain;
 import com.smp.sysSet.domain.Signalstagetable;
 import com.smp.sysSet.domain.SignalstagetableTrain;
 import com.smp.sysSet.serviceImpl.CommonService;
 import com.smp.sysSet.serviceImpl.SignalService;
 import com.smp.sysSet.serviceImpl.SignalschemeService;
 import java.io.PrintStream;
 import java.text.SimpleDateFormat;
 import java.util.ArrayList;
 import java.util.Date;
 import java.util.HashMap;
 import java.util.HashSet;
 import java.util.Iterator;
 import java.util.List;
 import java.util.Map;
 import java.util.Set;
 import java.util.TimeZone;
 import javax.servlet.http.HttpServletRequest;
 import org.apache.struts2.ServletActionContext;
 import org.apache.struts2.interceptor.ServletRequestAware;
 
 public class SignalschemeAction extends BaseAction
   implements ModelDriven<Signalscheme>, ServletRequestAware
 {
   private static final long serialVersionUID = -2935007868903382201L;
   private String SignalID;
   private SignalschemeService signalschemeService = new SignalschemeService();
   private Signalscheme signalscheme = new Signalscheme();
 
   private SignalschemeTrain signalschemeTrain = new SignalschemeTrain();
 
   private SignalService signalService = new SignalService();
 
   public String getSignalID()
   {
     return this.SignalID;
   }
 
   public void setSignalID(String signalID) {
     this.SignalID = signalID;
   }
 
   public Signalscheme getModel()
   {
     return this.signalscheme;
   }
 
   public Signalscheme getSignalscheme() {
     return this.signalscheme;
   }
 
   public void setSignalscheme(Signalscheme stagetable) {
     this.signalscheme = stagetable;
   }
 
   protected void ListpageInAction()
     throws Exception
   {
   }
 
   protected void AddpageInAction()
     throws Exception
   {
   }
 
   protected void EditpageInAction() throws Exception
   {
   }
 
   public String chineseStr(String str)
   {
     if (str == null)
       str = "";
     else {
       try {
         str = new String(str.getBytes("ISO-8859-1"), "utf-8").trim();
       } catch (Exception e) {
         System.out.println(e.toString());
       }
     }
     return str;
   }
 
   public void PrepareCommitData() throws Exception {
     this.resultObj = JSONObject.parseObject(getJsonObjects());
     Map map = new HashMap();
     for (Iterator iter = this.resultObj.keySet().iterator(); iter.hasNext(); ) {
       String key = (String)iter.next();
       map.put(key, this.resultObj.get(key));
     }
 
     JSONArray array = JSONArray.parseArray(map.get("signalstagetable")
       .toString());
     List list = new ArrayList();
     for (Iterator iter = array.iterator(); iter.hasNext(); ) {
       JSONObject jsonObject = (JSONObject)iter.next();
       list.add(JSON.parseObject(jsonObject.toString(), Signalstagetable.class));
     }
 
     int id = Integer.valueOf(ServletActionContext.getRequest()
       .getParameter("SIGNALSCHEMEID")).intValue();
 
     this.signalscheme = this.signalschemeService.FindById(Integer.valueOf(id));
     if (!this.signalscheme.getavailable().equals("1")) {
       this.signalscheme.setHaswrite("2");
     }
     else {
       this.signalscheme.setHaswrite("1");
     }
     String name = map.get("name").toString();
   //  name = chineseStr(name);
     this.signalscheme.setName(name);
 
     this.signalscheme.setavailable(map.get("isavailable").toString());
     this.signalscheme.setPersonpassmode(map.get("personpassmode").toString());
 
     Set signalstagetables = new HashSet(0);
 
     for (int i = 0; i < list.size(); i++) {
       Signalstagetable signalTab = (Signalstagetable)list.get(i);
       signalTab.setSignalscheme(this.signalscheme);
       signalTab.setStageid(null);
       signalstagetables.add(signalTab);
     }
     this.signalscheme.setSignalstagetables(signalstagetables);
   }
 
   protected void AddInAction()
     throws Exception
   {
     PrepareCommitData();
     this.signalschemeService.Update(this.signalscheme);
   }
 
   protected void UpdateInAction() throws Exception
   {
     int id = Integer.valueOf(ServletActionContext.getRequest()
       .getParameter("SIGNALSCHEMEID")).intValue();
 
     String type = ServletActionContext.getRequest().getParameter("type");
     String controlmode = ServletActionContext.getRequest().getParameter(
       "controlmode");
     ClearDeleteedData();
     if (!type.equals("yellowOver")) {
       PrepareCommitData();
     } else {
       this.signalscheme = this.signalschemeService.FindById(Integer.valueOf(id));
       this.signalscheme.setStagetable(null);
       this.signalscheme.setSignalstagetables(null);
     }
 
     this.signalscheme.setControlmode(Short.valueOf(controlmode));
     String msg = this.signalschemeService.Insert(this.signalscheme);
     Map map = new HashMap();
     map.put("msg", msg);
     System.out.println(msg);
     Common.writeJson(map);
   }
 
   public String UpdateSchemeNo() throws Exception {
     return this.UPDATEMESSAGE;
   }
 
   protected void DelInAction() throws Exception
   {
     Signalscheme model = this.signalschemeService.FindById(this.signalscheme.getSchemeid());
     model.setIsactive("0");
     this.signalschemeService.Update(model);
     LoadJsonListInAction();
   }
 
   public String DelScheme() throws Exception {
     int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGNALSCHEMEID")).intValue();
     Signalscheme model = this.signalschemeService.FindById(Integer.valueOf(id));
     model.setIsactive("0");
     this.signalschemeService.Update(model);
     return this.DELETEEMESSAGE;
   }
 
   private void ClearDeleteedData() throws Exception {
     int id = Integer.valueOf(ServletActionContext.getRequest()
       .getParameter("SIGNALSCHEMEID")).intValue();
 
     ClearChild.execsql("delete  from signalstagetable where schemeid =" + 
       String.valueOf(id));
   }
 
   private void ClearTRainDeleteedData() throws Exception {
     int id = Integer.valueOf(ServletActionContext.getRequest()
       .getParameter("SIGNALSCHEMEID")).intValue();
 
     ClearChild.execsql("delete  from signalstagetable_train where schemeid =" + 
       String.valueOf(id));
   }
 
   public String CheckValidate() throws Exception {
     boolean isvalid = true;
     int schemeid = Integer.valueOf(ServletActionContext.getRequest()
       .getParameter("SIGNALSCHEMEID")).intValue();
 
     List params = new ArrayList();
     params.add(Integer.valueOf(schemeid));
     String sql = "select a.direction,a.lights,a.validdirection,a.validlights  from signallightsrule a join signalscheme b on a.sigid=b.sigid where b.schemeid=?";
 
     List validlist = new CommonService()
       .execSQLQuery(sql, params);
     this.resultObj = JSONObject.parseObject(getJsonObjects());
     Map map = new HashMap();
     for (Iterator iter = this.resultObj.keySet().iterator(); iter.hasNext(); ) {
       String key = (String)iter.next();
       map.put(key, this.resultObj.get(key));
     }
     String ErrorMsg = "";
     JSONArray array = JSONArray.parseArray(map.get("signalstagetable")
       .toString());
     for (Iterator iter = array.iterator(); iter.hasNext(); )
     {
       JSONObject jsonObject = (JSONObject)iter.next();
       ErrorMsg = Common.isvalid(jsonObject.getString("nlight"), 
         jsonObject.getString("elight"), jsonObject
         .getString("slight"), jsonObject
         .getString("wlight"), validlist);
       isvalid = ErrorMsg.equals("");
       if (!isvalid)
       {
         break;
       }
     }
     Map rtnmap = new HashMap();
     rtnmap.put("pass", isvalid ? "" : ErrorMsg);
 
     this.resultObj = new JSONObject(rtnmap);
     System.out.println(this.resultObj.toString());
     setResultObj(this.resultObj);
 
     return "ok";
   }
 
   public String CheckValidate1() throws Exception {
     boolean isvalid = true;
     List params = new ArrayList();
 
     int SIGID = Integer.valueOf(ServletActionContext.getRequest()
       .getParameter("SIGID")).intValue();
 
     params.add(Integer.valueOf(SIGID));
     String sql = "select direction,lights,validdirection,validlights  from signallightsrule where sigid=?";
 
     List validlist = new CommonService()
       .execSQLQuery(sql, params);
     String nlight = ServletActionContext.getRequest()
       .getParameter("nlight");
     String elight = ServletActionContext.getRequest()
       .getParameter("elight");
     String slight = ServletActionContext.getRequest()
       .getParameter("slight");
     String wlight = ServletActionContext.getRequest()
       .getParameter("wlight");
     String ErrorMsg = "";
     ErrorMsg = Common.isvalid(nlight, elight, slight, wlight, validlist);
     isvalid = ErrorMsg.equals("");
     Map rtnmap = new HashMap();
     rtnmap.put("pass", isvalid ? "" : ErrorMsg);
 
     this.resultObj = new JSONObject(rtnmap);
     System.out.println(this.resultObj.toString());
     setResultObj(this.resultObj);
 
     return "ok";
   }
 
   protected void LoadInAction() throws Exception
   {
   }
 
   public String LoadJsonListEx() throws Exception
   {
     int id = Integer.valueOf(ServletActionContext.getRequest()
       .getParameter("SIGID")).intValue();
 
     List arrlist = this.signalschemeService.FindBySingalIdEx(Integer.valueOf(id));
     ArrayList al = new ArrayList();
     Map map = new HashMap();
     for (int i = 0; i < arrlist.size(); i++) {
       Map m = new HashMap();
       m.put("schemeid", ((Signalscheme)arrlist.get(i)).getSchemeid());
       m.put("signalcode", 
         ((Signalscheme)arrlist.get(i)).getSignal().getCode() == null ? "" : 
         ((Signalscheme)arrlist
         .get(i)).getSignal().getCode());
       m.put("name", ((Signalscheme)arrlist.get(i)).getName());
       m.put("writecode", ((Signalscheme)arrlist.get(i)).getSchemeno() == null ? "" : 
         ((Signalscheme)arrlist.get(i)).getSchemeno());
       m.put("controlmodeid", ((Signalscheme)arrlist.get(i)).getControlmode());
       m.put("controlmode", turnControlText(((Signalscheme)arrlist.get(i))
         .getControlmode().shortValue()));
       m.put("personpassmode", 
         ((Signalscheme)arrlist.get(i)).getPersonpassmode() == null ? "" : 
         ((Signalscheme)arrlist
         .get(i)).getPersonpassmode());
       m.put("isAvailable", ((Signalscheme)arrlist.get(i)).getavailable());
       al.add(m);
     }
     map.put("total", Integer.valueOf(arrlist.size()));
     map.put("rows", al);
 
     this.resultObj = new JSONObject(map);
     System.out.println(this.resultObj.toString());
     setResultObj(this.resultObj);
     return this.JSONLOADLISTMESSAGE;
   }
 
   public String LoadJsonListEx1() throws Exception {
     int id = Integer.valueOf(ServletActionContext.getRequest()
       .getParameter("SIGID")).intValue();
 
     List arrlist = this.signalschemeService.FindBySingalIdEx(Integer.valueOf(id));
     ArrayList al = new ArrayList();
     Map map = new HashMap();
     for (int i = 0; i < arrlist.size(); i++) {
       Map m = new HashMap();
       m.put("schemeid", ((Signalscheme)arrlist.get(i)).getSchemeid());
       m.put("name", ((Signalscheme)arrlist.get(i)).getName());
       al.add(m);
     }
     map.put("total", Integer.valueOf(arrlist.size()));
     map.put("rows", al);
 
     this.resultObj = new JSONObject(map);
     System.out.println(this.resultObj.toString());
     setResultObj(this.resultObj);
     return "ok";
   }
 
   public String TimeAction() throws Exception {
     String timestring = ServletActionContext.getRequest().getParameter(
       "UTCTime");
     Date utilDate = new Date();
     SimpleDateFormat myFmt = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
     TimeZone timeZoneChina = TimeZone.getTimeZone(timestring);
     myFmt.setTimeZone(timeZoneChina);
     String worldtime = myFmt.format(utilDate);
     worldtime = worldtime.substring(11, 19);
     Map map = new HashMap();
     map.put("utctime", worldtime);
     this.resultObj = new JSONObject(map);
     System.out.println(this.resultObj.toString());
     setResultObj(this.resultObj);
     return "time";
   }
 
   public String LoadJsonListEx2() throws Exception {
     int id = Integer.valueOf(ServletActionContext.getRequest()
       .getParameter("schemeid")).intValue();
 
     Signalscheme scheme = this.signalschemeService.FindById(Integer.valueOf(id));
     ArrayList al = new ArrayList();
     if (scheme.getSignalstagetables().size() != 0) {
       Iterator iterator = scheme.getSignalstagetables()
         .iterator();
       while (iterator.hasNext()) {
         Signalstagetable temp = (Signalstagetable)iterator.next();
         Map m = new HashMap();
         m.put("phaseno", temp.getPhaseno());
         System.out.println(temp.getStageid());
         m.put("phasename", temp.getPhasename());
         System.out.println(temp.getPhasename());
         al.add(m);
       }
     }
 
     Map map = new HashMap();
     map.put("al", al);
     this.resultObj = new JSONObject(map);
     System.out.println(this.resultObj.toString());
     setResultObj(this.resultObj);
     return "ok";
   }
 
   public String GetJsonDataForCombox() throws Exception {
     int id = Integer.valueOf(ServletActionContext.getRequest()
       .getParameter("SIGID")).intValue();
 
     List arrlist = this.signalschemeService.FindBySingalIdEx(Integer.valueOf(id));
     ArrayList al = new ArrayList();
     for (int i = 0; i < arrlist.size(); i++) {
       Map m = new HashMap();
       m.put("id", ((Signalscheme)arrlist.get(i)).getSchemeid());
       m.put("name", ((Signalscheme)arrlist.get(i)).getName());
       al.add(m);
     }
     this.resultArray = new JSONArray(al);
     System.out.println(this.resultArray.toString());
     setResultArray(this.resultArray);
     return this.JSONARRAYSINESSMESSAGE;
   }
 
   public String GetJsonDataForCombox1() throws Exception {
     int id = Integer.valueOf(ServletActionContext.getRequest()
       .getParameter("SIGID")).intValue();
 
     short controlmode = Short.valueOf(ServletActionContext.getRequest()
       .getParameter("controlmode")).shortValue();
 
     List arrlist = this.signalschemeService.findByControlEX(id, 
       controlmode);
     ArrayList al = new ArrayList();
     for (int i = 0; i < arrlist.size(); i++) {
       Map m = new HashMap();
       m.put("id", ((Signalscheme)arrlist.get(i)).getSchemeid());
       m.put("name", ((Signalscheme)arrlist.get(i)).getName());
       al.add(m);
     }
     this.resultArray = new JSONArray(al);
     System.out.println(this.resultArray.toString());
     setResultArray(this.resultArray);
     return this.JSONARRAYSINESSMESSAGE;
   }
 
   public String GetJsonDataForRadio() throws Exception {
     int id = Integer.valueOf(ServletActionContext.getRequest()
       .getParameter("SIGID")).intValue();
 
     short secheme = Short.valueOf(ServletActionContext.getRequest()
       .getParameter("secheme")).shortValue();
 
     List arrlist = this.signalschemeService.findByControlEX(id, 
       secheme);
     ArrayList al = new ArrayList();
     for (int i = 0; i < arrlist.size(); i++) {
       Map m = new HashMap();
       m.put("id", ((Signalscheme)arrlist.get(i)).getSchemeid());
       m.put("name", ((Signalscheme)arrlist.get(i)).getName());
       al.add(m);
     }
     this.resultArray = new JSONArray(al);
     setResultArray(this.resultArray);
     return this.JSONARRAYSINESSMESSAGE;
   }
 
   protected void LoadJsonListInAction() throws Exception
   {
     int id = Integer.valueOf(ServletActionContext.getRequest()
       .getParameter("SIGID")).intValue();
 
     List arrlist = this.signalschemeService.FindBySingalId(Integer.valueOf(id));
     ArrayList al = new ArrayList();
     Map map = new HashMap();
     for (int i = 0; i < arrlist.size(); i++) {
       if (((Signalscheme)arrlist.get(i)).getavailable().equals("1")) {
         Map m = new HashMap();
         m.put("schemeid", ((Signalscheme)arrlist.get(i)).getSchemeid());
         m.put("signalcode", 
           ((Signalscheme)arrlist.get(i)).getSignal().getCode() == null ? "" : 
           ((Signalscheme)arrlist.get(i)).getSignal().getCode());
         m.put("name", ((Signalscheme)arrlist.get(i)).getName());
         m.put("writecode", 
           ((Signalscheme)arrlist.get(i)).getModeschemeno() == null ? "" : 
           ((Signalscheme)arrlist
           .get(i)).getModeschemeno());
         m.put("controlmodeid", ((Signalscheme)arrlist.get(i)).getControlmode());
         m.put("controlmode", turnControlText(((Signalscheme)arrlist.get(i))
           .getControlmode().shortValue()));
         m.put("personpassmode", 
           ((Signalscheme)arrlist.get(i)).getPersonpassmode() == null ? "" : 
           ((Signalscheme)arrlist.get(i)).getPersonpassmode());
         m.put("isAvailable", ((Signalscheme)arrlist.get(i)).getavailable());
         al.add(m);
       }
     }
     map.put("total", Integer.valueOf(al.size()));
     map.put("rows", al);
 
     this.resultObj = new JSONObject(map);
     System.out.println(this.resultObj.toString());
     setResultObj(this.resultObj);
   }
 
   public String selectschemeandmode() throws Exception
   {
     Integer id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID"));
     String mode = ServletActionContext.getRequest().getParameter("mode");
     String sql = "select a.schemeid, a.name,c.shape   from signalscheme  a  join signal b on a.sigid= b.sigid join bas_cross c  on c.crossid=b.crossid where a.isactive = 1 and a.available = 1   and a.sigid= " + 
       id.toString() + " and a.controlmode=" + 
       mode + "  order by schemeid asc";
 
     List arrlist = new CommonService().execSQLQuery(sql, null);
     ArrayList al = new ArrayList();
     Map map = new HashMap();
     for (int i = 0; i < arrlist.size(); i++) {
       Object[] o = (Object[])arrlist.get(i);
       Map m = new HashMap();
       m.put("id", String.valueOf(o[0]));
       m.put("name", o[1] == null ? "" : String.valueOf(o[1]));
       m.put("title", "本机方案");
       m.put("crossshape", String.valueOf(o[2]));
       al.add(m);
     }
 
     map.put("total", Integer.valueOf(al.size()));
     map.put("rows", al);
 
     this.resultObj = new JSONObject(map);
     System.out.println(this.resultObj.toString());
     setResultObj(this.resultObj);
     return "select";
   }
   
   protected String ControlModeFmtFromValue(int mode) {
	   String ret="";
	   switch(mode) {
	   case 1: ret="mode_time"; break;
	   case 2: ret="mode_sensor"; break;
	   case 3: ret="mode_greenband"; break;
	   case 4: ret="mode_regioncoor"; break;
	   case 5: ret="mode_adapterself"; break;
	   case 6: ret="mode_trainfirst"; break;
	   default: break;
	   }
	   return ret;
   }
   protected String getChannelColorByValue(char value) {
	   if(value == '1') return "绿灯;";
	   else if(value == '0') return "红灯;";
	   return "-;";
   }
   protected String getChannelTypeByValue(int index) {
	   String ret = "";
	   switch(index) {
	   case 0: ret="右转"; break;
	   case 1: ret="左转"; break;
	   case 2: ret="直行"; break;
	   case 3: ret="人行"; break;
	   case 4: ret="非机"; break;
	   case 5: ret="掉头"; break;
	   default: ret="通道"; break;
	   }
	   return ret;
   }
   protected String LightSettingFmtFromValue(String channelgroup) {
	   String ret="";
	   if(channelgroup.length()<6) {
		   return ret;
	   }
	   for(int i=0;i<channelgroup.length();i++) {
		   ret += (getChannelTypeByValue(i)+getChannelColorByValue(channelgroup.charAt(i)));
	   }
	   return ret;
   }
   
   public String selectschemeandmode2() throws Exception
   {
     Integer id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID"));
     String mode = ServletActionContext.getRequest().getParameter("mode");
     String sql1 = "select a.schemeid, a.name,c.shape   from signalscheme  a  join signal b on a.sigid= b.sigid join bas_cross c  on c.crossid=b.crossid where a.isactive = 1 and a.available = 1   and a.sigid= " + 
       id.toString() + " and a.controlmode=" + 
       mode + "  order by schemeid asc";
     String sql2 = "select a.schemeid, a.name,c.shape, a.writecode  from signalscheme  a  join signal b on a.sigid= b.sigid join bas_cross c  on c.crossid=b.crossid where a.isactive = 1 and a.available = 1   and a.sigid= " + 
    	       id.toString() + "  order by schemeid asc";
     String sql="";
     if(Integer.parseInt(mode)==0)sql=sql2;
     else sql=sql1;
     List arrlist = new CommonService().execSQLQuery(sql, null);
     ArrayList al = new ArrayList();
     Map map = new HashMap();
     for (int i = 0; i < arrlist.size(); i++) {
         Object[] o = (Object[])arrlist.get(i);
         Map m = new HashMap();
         m.put("id", String.valueOf(o[0]));
         m.put("name", o[1] == null ? "" : String.valueOf(o[1]));
         m.put("title", "本机方案");
         m.put("crossshape", String.valueOf(o[2]));
         Signalscheme mdl = this.signalschemeService.FindById(Integer.valueOf(String.valueOf(o[0])));
         Map map_scheme = new HashMap();
         ArrayList al_scheme = new ArrayList();
         if( mdl != null ){
             map_scheme.put("schemeid", mdl.getSchemeid());
             map_scheme.put("signalcode", mdl.getSignal().getCode() == null ? "" : mdl.getSignal().getCode());
             map_scheme.put("name", mdl.getName() == null ? "" : mdl.getName());
             map_scheme.put("writecode", mdl.getWritecode() == null ? "" : mdl.getWritecode());
             map_scheme.put("controlmode", mdl.getControlmode() == null ? "" : mdl.getControlmode());
             map_scheme.put("controlmode", mdl.getControlmode() == null ? "" : ControlModeFmtFromValue(mdl.getControlmode()));
             map_scheme.put("personpassmode", mdl.getPersonpassmode() == null ? "" : mdl.getPersonpassmode());
             map_scheme.put("available", mdl.getavailable() == null ? "" : mdl.getavailable());
             map_scheme.put("signalid", mdl.getSignal().getSigid());
             map_scheme.put("shape", mdl.getSignal().getBasCross().getShape());
             if (mdl.getSignalstagetables().size() != 0) {
                 Iterator iterator = mdl.getSignalstagetables().iterator();
                 while (iterator.hasNext()) {
                   Signalstagetable temp = (Signalstagetable)iterator.next();
                   Map m_scheme = new HashMap();
                   m_scheme.put("stageid", temp.getStageid());
                   m_scheme.put("name", mdl.getName() == null ? "" : mdl.getName());
                   m_scheme.put("phasename", temp.getPhasename());
                   m_scheme.put("phaseno", temp.getPhaseno());
                   //m_scheme.put("nlight", temp.getNlight() == null ? "" : temp.getNlight());
                   m_scheme.put("nlight", temp.getNlight() == null ? "" : LightSettingFmtFromValue(temp.getNlight()));
                   //m_scheme.put("elight", temp.getElight() == null ? "" : temp.getElight());
                   m_scheme.put("elight", temp.getElight() == null ? "" : LightSettingFmtFromValue(temp.getElight()));
                   //m_scheme.put("slight", temp.getSlight() == null ? "" : temp.getSlight());
                   m_scheme.put("slight", temp.getSlight() == null ? "" : LightSettingFmtFromValue(temp.getSlight()));
                   //m_scheme.put("wlight", temp.getWlight() == null ? "" : temp.getWlight());
                   m_scheme.put("wlight", temp.getWlight() == null ? "" : LightSettingFmtFromValue(temp.getWlight()));
                   m_scheme.put("seq", temp.getSeq());
                   m_scheme.put("iscoor", temp.getIscoor() == null ? "" : temp.getIscoor());
                   m_scheme.put("pedearlyend", temp.getPedearlyend() == null ? "" : temp.getPedearlyend());
                   m_scheme.put("pedgreenflash", temp.getPedgreenflash() == null ? "" : temp.getPedgreenflash());
                   m_scheme.put("pedgreen", temp.getPedgreen() == null ? "" : temp.getPedgreen());
                   m_scheme.put("peddalay", temp.getPeddalay() == null ? "" : temp.getPeddalay());
                   m_scheme.put("allredtime", temp.getAllredtime() == null ? "" : temp.getAllredtime());
                   m_scheme.put("yellowtime", temp.getYellowtime() == null ? "" : temp.getYellowtime());
                   m_scheme.put("senseinterval", temp.getSenseinterval() == null ? "" : temp.getSenseinterval());
                   m_scheme.put("maxgreen", temp.getMaxgreen() == null ? "" : temp.getMaxgreen());
                   m_scheme.put("mingreen", temp.getMingreen() == null ? "" : temp.getMingreen());
                   m_scheme.put("greenflashtime", temp.getGreenflashtime() == null ? "" : temp.getGreenflashtime());
                   m_scheme.put("greentime", temp.getGreentime() == null ? "" : temp.getGreentime());
                   m_scheme.put("phasediff", temp.getCoortime() == null ? "" : temp.getCoortime());	// 相位差
                   m_scheme.put("personbutton", temp.getPersonbutton() == null ? "" : temp.getPersonbutton());
                   m_scheme.put("yellowflashtime", temp.getYellowFlashTime() == null ? "" : temp.getYellowFlashTime());
                   m_scheme.put("redyellowHintTime", temp.getRedyellowHintTime() == null ? "" : temp.getRedyellowHintTime());
                   m_scheme.put("isMain", temp.getIsMain() == null ? "" : temp.getIsMain());
                   m_scheme.put("phaseAdjustStep", temp.getPhaseAdjustStep() == null ? "" : temp.getPhaseAdjustStep());
                   m_scheme.put("maxcount", temp.getMaxcount() == null ? "" : temp.getMaxcount());
         
                   al_scheme.add(m_scheme);
                 }
             }       
         }
         m.put("total", Integer.valueOf(mdl.getSignalstagetables().size()));
         m.put("rows", al_scheme);
         al.add(m);
     }
 
     map.put("total", Integer.valueOf(al.size()));
     map.put("rows", al);
 
     this.resultObj = new JSONObject(map);
     System.out.println(this.resultObj.toString());
     setResultObj(this.resultObj);
     return "select";
   }
 
   public String selectscheme()
     throws Exception
   {
     Integer id = Integer.valueOf(ServletActionContext.getRequest()
       .getParameter("SIGID"));
     String sql = "select a.schemeid, a.name,c.shape, a.writecode  from signalscheme  a  join signal b on a.sigid= b.sigid join bas_cross c  on c.crossid=b.crossid where a.isactive = 1 and a.available = 1   and a.sigid= " + 
       id.toString() + "  order by schemeid asc";
 
     List arrlist = new CommonService().execSQLQuery(sql, null);
     ArrayList al = new ArrayList();
     Map map = new HashMap();
     for (int i = 0; i < arrlist.size(); i++) {
       Object[] o = (Object[])arrlist.get(i);
       Map m = new HashMap();
       m.put("id", String.valueOf(o[0]));
       m.put("name", o[1] == null ? "" : String.valueOf(o[1]));
       m.put("title", "本机方案");
       m.put("code", String.valueOf(o[3]));
       m.put("crossshape", String.valueOf(o[2]));
       al.add(m);
     }
 
     map.put("total", Integer.valueOf(al.size()));
     map.put("rows", al);
 
     this.resultObj = new JSONObject(map);
     System.out.println(this.resultObj.toString());
     setResultObj(this.resultObj);
     return "select";
   }
 
   public String selectregioncoorscheme() throws Exception
   {
     int id = Integer.valueOf(ServletActionContext.getRequest()
       .getParameter("SIGID")).intValue();
 
     List arrlist = this.signalschemeService.FindBySingalId(Integer.valueOf(id));
     ArrayList al = new ArrayList();
     Map map = new HashMap();
     for (int i = 0; i < arrlist.size(); i++) {
       if ((((Signalscheme)arrlist.get(i)).getavailable().equals("1")) && 
         (((Signalscheme)arrlist.get(i)).getIsactive().equals("1")) && 
         (((Signalscheme)arrlist.get(i)).getControlmode().intValue() == 5)) {
         Map m = new HashMap();
         m.put("id", ((Signalscheme)arrlist.get(i)).getModeschemeno());
         m.put("name", ((Signalscheme)arrlist.get(i)).getModeschemeno());
 
         al.add(m);
       }
     }
     map.put("total", Integer.valueOf(al.size()));
     map.put("rows", al);
 
     this.resultObj = new JSONObject(map);
     System.out.println(this.resultObj.toString());
     setResultObj(this.resultObj);
     return "select";
   }
 
   public String selectAllregioncoorscheme() throws Exception
   {
     String sql = "select writecode,name from signalscheme where isactive = 1 and available = 1 and controlmode = 5";
 
     List arrlist = new CommonService().execSQLQuery(sql, null);
     ArrayList al = new ArrayList();
     Map map = new HashMap();
     for (int i = 0; i < arrlist.size(); i++) {
       Object[] o = (Object[])arrlist.get(i);
       Map m = new HashMap();
       m.put("id", String.valueOf(o[0]));
       m.put("name", String.valueOf(o[1]));
 
       al.add(m);
     }
 
     map.put("total", Integer.valueOf(al.size()));
     map.put("rows", al);
 
     this.resultObj = new JSONObject(map);
     System.out.println(this.resultObj.toString());
     setResultObj(this.resultObj);
     return "select";
   }
 
   public String selectOneregioncoorscheme() throws Exception
   {
     String selectsigid = ServletActionContext.getRequest().getParameter(
       "SignalID");
     String sql;
     if (selectsigid.equals("0")) {
       sql = "select writecode,name from signalscheme where isactive = 1 and available = 1and controlmode = 5 ";
     }
     else
     {
       sql = "select writecode,name from signalscheme where isactive = 1 and available = 1and controlmode = 5 and sigid= " + 
         this.SignalID ;
     }
     List arrlist = new CommonService().execSQLQuery(sql, null);
     ArrayList al = new ArrayList();
     Map map = new HashMap();
     for (int i = 0; i < arrlist.size(); i++) {
       Object[] o = (Object[])arrlist.get(i);
       Map m = new HashMap();
       m.put("id", String.valueOf(o[0]));
       m.put("name", String.valueOf(o[1]));
 
       al.add(m);
     }
 
     map.put("total", Integer.valueOf(al.size()));
     map.put("rows", al);
 
     this.resultObj = new JSONObject(map);
     System.out.println(this.resultObj.toString());
     setResultObj(this.resultObj);
     return "select";
   }
 
   public String selectschemeOther()
     throws Exception
   {
     int id = Integer.valueOf(ServletActionContext.getRequest()
       .getParameter("SIGID")).intValue();
 
     List arrlist = this.signalschemeService.FindByNoSingalId(Integer.valueOf(id));
     ArrayList al = new ArrayList();
     Map map = new HashMap();
     for (int i = 0; i < arrlist.size(); i++) {
       Map m = new HashMap();
       m.put("id", ((Signalscheme)arrlist.get(i)).getSchemeid().toString());
       m.put("name", ((Signalscheme)arrlist.get(i)).getName() == null ? "" : 
         ((Signalscheme)arrlist
         .get(i)).getName());
       m.put("title", "方案:" + 
         ((Signalscheme)arrlist.get(i)).getSignal().getBasCross().getName());
       m.put("crossshape", ((Signalscheme)arrlist.get(i)).getSignal().getBasCross()
         .getShape());
       al.add(m);
     }
     map.put("total", Integer.valueOf(arrlist.size()));
     map.put("rows", al);
 
     this.resultObj = new JSONObject(map);
     System.out.println(this.resultObj.toString());
     setResultObj(this.resultObj);
     return "select";
   }
 
   private String turnControlText(int contorlid)
   {
     String text = "";
     switch (contorlid) {
     case 1:
       text = "定时";
       break;
     case 2:
       text = "感应";
       break;
     case 3:
       text = "绿波带";
       break;
     case 4:
       text = "区域协调";
       break;
     case 5:
       text = "自适应";
       break;
     case 6:
       text = "线协调感应";
       break;
     case 7:
       text = "火车控制";
     }
 
     return text;
   }
 
   protected void LoadJsonInitInAction() throws Exception
   {
   }
 
   public String LoadLastedScheme() throws Exception
   {
     int SIGID = Integer.valueOf(ServletActionContext.getRequest()
       .getParameter("SIGID")).intValue();
 
     int controlmode = Integer.valueOf(ServletActionContext.getRequest()
       .getParameter("controlmode")).intValue();
 
     List params = new ArrayList();
     params.add(Integer.valueOf(SIGID));
     params.add(Integer.valueOf(controlmode));
     String newid = "0";
     String sql = "select sigid, min(schemeid) as schemeid from signalscheme  where sigid =? and controlmode=? and available = 0 and isactive = 1  group by sigid";
 
     List siglist = new CommonService().execSQLQuery(sql, params);
     for (int i = 0; i < siglist.size(); i++) {
       Object[] obj = (Object[])siglist.get(i);
       newid = String.valueOf(obj[1]);
     }
     Map map = new HashMap();
     map.put("newid", newid);
 
     this.resultObj = new JSONObject(map);
     System.out.println(this.resultObj.toString());
     setResultObj(this.resultObj);
 
     return "ok";
   }
 
   public String LoadLastedSchemeTrain() throws Exception {
     int SIGID = Integer.valueOf(ServletActionContext.getRequest()
       .getParameter("SIGID")).intValue();
 
     int controlmode = Integer.valueOf(ServletActionContext.getRequest()
       .getParameter("controlmode")).intValue();
 
     List params = new ArrayList();
     params.add(Integer.valueOf(SIGID));
     params.add(Integer.valueOf(controlmode));
     String newid = "0";
     String sql = "select sigid, min(schemeid) as schemeid from signalscheme_train  where sigid =? and controlmode=? and available = 0 and isactive = 1  group by sigid";
 
     List siglist = new CommonService().execSQLQuery(sql, params);
     for (int i = 0; i < siglist.size(); i++) {
       Object[] obj = (Object[])siglist.get(i);
       newid = String.valueOf(obj[1]);
     }
     Map map = new HashMap();
     map.put("newid", newid);
 
     this.resultObj = new JSONObject(map);
     System.out.println(this.resultObj.toString());
     setResultObj(this.resultObj);
 
     return "ok";
   }
 
   public String LoadJsonScheme() throws Exception {
     int SIGID = Integer.valueOf(ServletActionContext.getRequest()
       .getParameter("SIGID")).intValue();
 
     int ControlSchemeno = Integer.valueOf(ServletActionContext.getRequest()
       .getParameter("ControlSchemeno")).intValue();
 
     int controlmode = Integer.valueOf(ServletActionContext.getRequest()
       .getParameter("controlmode")).intValue();
 
     String shape = "1";
     List params = new ArrayList();
     params.add(Integer.valueOf(SIGID));
 
     String sql = "select b.shape, 1 as bb from signal a join bas_cross b  on a.crossid=b.crossid where a.sigid =?";
 
     List siglist = new CommonService().execSQLQuery(sql, params);
     for (int i = 0; i < siglist.size(); i++) {
       Object[] obj = (Object[])siglist.get(i);
       shape = String.valueOf(obj[0]);
     }
     ArrayList al = new ArrayList();
     Map map = new HashMap();
     map.put("shape", shape);
 
     List params2 = new ArrayList();
     params2.add(Integer.valueOf(SIGID));
     params2.add(Integer.valueOf(ControlSchemeno));
     params2.add(Integer.valueOf(controlmode));
 
     String sql2 = "select a.nlight,a.elight,a.slight,a.wlight ";
     sql2 = sql2 + " from signalstagetable a ";
     sql2 = sql2 + " join signalscheme b on a.schemeid = b.schemeid ";
     sql2 = sql2 + " where b.sigid=? and b.writecode=? and b.controlmode =? order by a.seq asc";
 
     List schemelist = new CommonService().execSQLQuery(sql2, 
       params2);
     for (int i = 0; i < schemelist.size(); i++) {
       Object[] obj = (Object[])schemelist.get(i);
       shape = String.valueOf(obj[0]);
       Map m = new HashMap();
       m.put("nlight", String.valueOf(obj[0]));
       m.put("elight", String.valueOf(obj[1]));
       m.put("slight", String.valueOf(obj[2]));
       m.put("wlight", String.valueOf(obj[3]));
 
       al.add(m);
     }
 
     map.put("rows", al);
     this.resultObj = new JSONObject(map);
     System.out.println(this.resultObj.toString());
     setResultObj(this.resultObj);
 
     return "ok";
   }
 
   protected void LoadJsonBusinessInAction() throws Exception
   {
     int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGNALSCHEMEID")).intValue();
 
     Map map = new HashMap();
     ArrayList al = new ArrayList();
     Signalscheme mdl = this.signalschemeService.FindById(Integer.valueOf(id));
     if (mdl != null) {
       map.put("schemeid", mdl.getSchemeid());
       map.put("signalcode", mdl.getSignal().getCode() == null ? "" : mdl.getSignal().getCode());
       map.put("name", mdl.getName() == null ? "" : mdl.getName());
       map.put("writecode", mdl.getWritecode() == null ? "" : mdl.getWritecode());
       map.put("controlmode", mdl.getControlmode() == null ? "" : mdl.getControlmode());
       map.put("personpassmode", mdl.getPersonpassmode() == null ? "" : mdl.getPersonpassmode());
       map.put("available", mdl.getavailable() == null ? "" : mdl.getavailable());
       map.put("signalid", mdl.getSignal().getSigid());System.out.println("Load scheme for signalid = "+mdl.getSignal().getSigid());	
       map.put("shape", mdl.getSignal().getBasCross().getShape());
       int[] basevalue=new int[64];
       if (mdl.getSignalstagetables().size() != 0) {
         Iterator iterator = mdl.getSignalstagetables().iterator();
         while (iterator.hasNext()) {
           Signalstagetable temp = (Signalstagetable)iterator.next();
           int phaseno = temp.getPhaseno();
			if(phaseno>63)break;
			if(basevalue[phaseno]==0)basevalue[phaseno]=1;
			else continue;
           Map m = new HashMap();
           m.put("stageid", temp.getStageid());
           m.put("phasename", temp.getPhasename());
           m.put("phaseno", temp.getPhaseno());
           m.put("nlight", temp.getNlight() == null ? "" : temp.getNlight());
           m.put("elight", temp.getElight() == null ? "" : temp.getElight());
           m.put("slight", temp.getSlight() == null ? "" : temp.getSlight());
           m.put("wlight", temp.getWlight() == null ? "" : temp.getWlight());
           m.put("seq", temp.getSeq());
           m.put("iscoor", temp.getIscoor() == null ? "" : temp.getIscoor());
           m.put("pedearlyend", temp.getPedearlyend() == null ? "" : temp.getPedearlyend());
           m.put("pedgreenflash", temp.getPedgreenflash() == null ? "" : temp.getPedgreenflash());
           m.put("pedgreen", temp.getPedgreen() == null ? "" : temp.getPedgreen());
           m.put("peddalay", temp.getPeddalay() == null ? "" : temp.getPeddalay());
           m.put("allredtime", temp.getAllredtime() == null ? "" : temp.getAllredtime());
           m.put("yellowtime", temp.getYellowtime() == null ? "" : temp.getYellowtime());
           m.put("senseinterval", temp.getSenseinterval() == null ? "" : temp.getSenseinterval());
           m.put("maxgreen", temp.getMaxgreen() == null ? "" : temp.getMaxgreen());
           m.put("mingreen", temp.getMingreen() == null ? "" : temp.getMingreen());
           m.put("greenflashtime", temp.getGreenflashtime() == null ? "" : temp.getGreenflashtime());
           m.put("greentime", temp.getGreentime() == null ? "" : temp.getGreentime());
           m.put("coortime", temp.getCoortime() == null ? "" : temp.getCoortime());
           m.put("personbutton", temp.getPersonbutton() == null ? "" : temp.getPersonbutton());
           m.put("yellowflashtime", temp.getYellowFlashTime() == null ? "" : temp.getYellowFlashTime());
           m.put("redyellowHintTime", temp.getRedyellowHintTime() == null ? "" : temp.getRedyellowHintTime());
           m.put("isMain", temp.getIsMain() == null ? "" : temp.getIsMain());
           m.put("phaseAdjustStep", temp.getPhaseAdjustStep() == null ? "" : temp.getPhaseAdjustStep());
           m.put("maxcount", temp.getMaxcount() == null ? "" : temp.getMaxcount());
 
           al.add(m);
         }
       }
       map.put("total", Integer.valueOf(mdl.getSignalstagetables().size()));
       map.put("rows", al);
       map.put("ok", "ok");
     } else {
       map.put("ok", "");
     }
     this.resultObj = new JSONObject(map);
     System.out.println(this.resultObj.toString());
     setResultObj(this.resultObj);
   }
 

   
   public String LoadJsonBusinessSelect() throws Exception
   {
     int id = Integer.valueOf(ServletActionContext.getRequest()
       .getParameter("SIGNALSCHEMEID")).intValue();
 
     Signalscheme mdl = this.signalschemeService.FindById(Integer.valueOf(id));
     ArrayList al = new ArrayList();
     Map map = new HashMap();
     if (mdl.getSignalstagetables().size() != 0) {
       Iterator iterator = mdl.getSignalstagetables()
         .iterator();
       while (iterator.hasNext()) {
         Signalstagetable temp = (Signalstagetable)iterator.next();
         Map m = new HashMap();
         m.put("phasename", temp.getPhasename());
         m.put("phaseno", temp.getPhaseno());
         m.put("nlight", temp.getNlight() == null ? "" : temp
           .getNlight());
         m.put("elight", temp.getElight() == null ? "" : temp
           .getElight());
         m.put("slight", temp.getSlight() == null ? "" : temp
           .getSlight());
         m.put("wlight", temp.getWlight() == null ? "" : temp
           .getWlight());
         m.put("seq", temp.getSeq());
         m.put("iscoor", temp.getIscoor() == null ? "" : temp
           .getIscoor());
         m.put("pedearlyend", temp.getPedearlyend() == null ? "" : temp
           .getPedearlyend());
         m.put("pedgreenflash", temp.getPedgreenflash() == null ? "" : 
           temp.getPedgreenflash());
         m.put("pedgreen", temp.getPedgreen() == null ? "" : temp
           .getPedgreen());
         m.put("peddalay", temp.getPeddalay() == null ? "" : temp
           .getPeddalay());
         m.put("allredtime", temp.getAllredtime() == null ? "" : temp
           .getAllredtime());
         m.put("yellowtime", temp.getYellowtime() == null ? "" : temp
           .getYellowtime());
         m.put("senseinterval", temp.getSenseinterval() == null ? "" : 
           temp.getSenseinterval());
         m.put("maxgreen", temp.getMaxgreen() == null ? "" : temp
           .getMaxgreen());
         m.put("mingreen", temp.getMingreen() == null ? "" : temp
           .getMingreen());
         m.put("greenflashtime", temp.getGreenflashtime() == null ? "" : 
           temp.getGreenflashtime());
         m.put("greentime", temp.getGreentime() == null ? "" : temp
           .getGreentime());
         m.put("coortime", temp.getCoortime() == null ? "" : temp
           .getCoortime());
         m.put("personbutton", temp.getPersonbutton() == null ? "" : 
           temp.getPersonbutton());
         m.put("yellowFlashTime", temp.getYellowFlashTime() == null ? "" : 
           temp.getYellowFlashTime());
         m.put("redyellowHintTime", 
           temp.getRedyellowHintTime() == null ? "" : temp
           .getRedyellowHintTime());
         m.put("isMain", temp.getIsMain() == null ? "" : temp
           .getIsMain());
         m.put("phaseAdjustStep", temp.getPhaseAdjustStep() == null ? "" : 
           temp.getPhaseAdjustStep());
         m.put("maxcount", temp.getMaxcount() == null ? "" : temp
           .getMaxcount());
         al.add(m);
       }
     }
 
     map.put("total", Integer.valueOf(mdl.getSignalstagetables().size()));
     map.put("rows", al);
 
     this.resultObj = new JSONObject(map);
     System.out.println(this.resultObj.toString());
     setResultObj(this.resultObj);
     return "select";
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
 
   public SignalschemeTrain getSignalschemeTrain()
   {
     return this.signalschemeTrain;
   }
 
   public void setSignalschemeTrain(SignalschemeTrain signalschemeTrain) {
     this.signalschemeTrain = signalschemeTrain;
   }
 
   public void PrepareTrainCommitData()
     throws Exception
   {
     this.resultObj = JSONObject.parseObject(getJsonObjects());
     Map map = new HashMap();
     for (Iterator iter = this.resultObj.keySet().iterator(); iter.hasNext(); ) {
       String key = (String)iter.next();
       map.put(key, this.resultObj.get(key));
     }
 
     JSONArray array = JSONArray.parseArray(map.get("signalstagetable").toString());
     List list = new ArrayList();
     for (Iterator iter = array.iterator(); iter.hasNext(); ) {
       JSONObject jsonObject = (JSONObject)iter.next();
       list.add(JSON.parseObject(jsonObject.toString(), SignalstagetableTrain.class));
     }
 
     int sigid = Integer.valueOf(ServletActionContext.getRequest()
       .getParameter("SIGID")).intValue();
 
     int id = Integer.valueOf(ServletActionContext.getRequest()
       .getParameter("SIGNALSCHEMEID")).intValue();
 
     this.signalschemeTrain = this.signalschemeService.FindTrainById(Integer.valueOf(id));
     if (this.signalschemeTrain != null) {
       if (!this.signalschemeTrain.getAvailable().equals("1")) {
         this.signalschemeTrain.setHaswrite("2");
       }
       else
         this.signalschemeTrain.setHaswrite("1");
     }
     else
     {
       this.signalschemeTrain = new SignalschemeTrain();
       this.signalschemeTrain.setIsactive("1");
       this.signalschemeTrain.setHaswrite("2");
     }
 
     this.signalschemeTrain.setName(map.get("name").toString());
     this.signalschemeTrain.setAvailable(map.get("isavailable").toString());
     this.signalschemeTrain.setPersonpassmode(map.get("personpassmode")
       .toString());
     String sql = "select count(a.schemeid)   from signalscheme_train  a  where a.isactive = 1 and a.available = 1  and a.sigid= " + 
       sigid;
 
     List arrlist = new CommonService().execSQLQuery(sql, null);
     short size = (short)(Short.parseShort(arrlist.get(0).toString()) + 1);
     this.signalschemeTrain.setSchemeno(Short.valueOf(size));
 
     Set signalstagetables = new HashSet(0);
 
     for (int i = 0; i < list.size(); i++) {
       SignalstagetableTrain signalTab = (SignalstagetableTrain)list.get(i);
       signalTab.setSignalscheme(this.signalschemeTrain);
       signalTab.setStageid(null);
       signalstagetables.add(signalTab);
     }
     this.signalschemeTrain.setSignalstagetables(signalstagetables);
   }
 
   public String UpdateSchemTrain() throws Exception
   {
     int sigid = Integer.valueOf(ServletActionContext.getRequest()
       .getParameter("SIGID")).intValue();
 
     String controlmode = ServletActionContext.getRequest().getParameter(
       "controlmode");
     ClearTRainDeleteedData();
     PrepareTrainCommitData();
     this.signalschemeTrain.setControlmode(Short.valueOf(controlmode));
     Signal tmpsignal = this.signalService.FindById(Integer.valueOf(sigid));
     this.signalschemeTrain.setSignal(tmpsignal);
     String msg = this.signalschemeService.InsertTrain(this.signalschemeTrain);
     Map map = new HashMap();
     map.put("msg", msg);
     System.out.println(msg);
     Common.writeJson(map);
     return "update";
   }
 
   public String selectschemeTrainandmode() throws Exception {
     Integer id = Integer.valueOf(ServletActionContext.getRequest()
       .getParameter("SIGID"));
     String mode = ServletActionContext.getRequest().getParameter("mode");
     String sql = "select a.schemeid, a.name,c.shape   from signalscheme_train  a  join signal b on a.sigid= b.sigid join bas_cross c  on c.crossid=b.crossid where a.isactive = 1 and a.available = 1   and a.sigid= " + 
       id.toString() + " and a.controlmode=" + 
       mode + "  order by schemeid asc";
 
     List arrlist = new CommonService().execSQLQuery(sql, null);
     ArrayList al = new ArrayList();
     Map map = new HashMap();
     for (int i = 0; i < arrlist.size(); i++) {
       Object[] o = (Object[])arrlist.get(i);
       Map m = new HashMap();
       m.put("id", String.valueOf(o[0]));
       m.put("name", o[1] == null ? "" : String.valueOf(o[1]));
       m.put("title", "本机方案");
       m.put("crossshape", String.valueOf(o[2]));
       al.add(m);
     }
 
     map.put("total", Integer.valueOf(al.size()));
     map.put("rows", al);
 
     this.resultObj = new JSONObject(map);
     System.out.println(this.resultObj.toString());
     setResultObj(this.resultObj);
     return "select";
   }
 
   public String LoadJsonBusinessTrain() throws Exception {
     int id = Integer.valueOf(ServletActionContext.getRequest()
       .getParameter("SIGNALSCHEMEID")).intValue();
 
     SignalschemeTrain mdl = this.signalschemeService.FindTrainById(Integer.valueOf(id));
     ArrayList al = new ArrayList();
     Map map = new HashMap();
     map.put("schemeid", mdl.getSchemeid());
     map.put("signalcode", mdl.getSignal().getCode() == null ? "" : mdl
       .getSignal().getCode());
     map.put("name", mdl.getName());
     map.put("writecode", mdl.getWritecode() == null ? "" : mdl
       .getWritecode());
     map.put("controlmode", mdl.getControlmode());
     map.put("personpassmode", mdl.getPersonpassmode() == null ? "" : mdl
       .getPersonpassmode());
     map.put("available", mdl.getAvailable() == null ? "" : mdl
       .getAvailable());
     map.put("signalid", mdl.getSignal().getSigid());
     map.put("shape", mdl.getSignal().getBasCross().getShape());
     if (mdl.getSignalstagetables().size() != 0) {
       Iterator iterator = mdl
         .getSignalstagetables().iterator();
       while (iterator.hasNext()) {
         SignalstagetableTrain temp = (SignalstagetableTrain)iterator.next();
         Map m = new HashMap();
         m.put("stageid", temp.getStageid());
         m.put("phasename", temp.getPhasename());
         m.put("phaseno", temp.getPhaseno());
         m.put("nlight", temp.getNlight() == null ? "" : temp
           .getNlight());
         m.put("elight", temp.getElight() == null ? "" : temp
           .getElight());
         m.put("slight", temp.getSlight() == null ? "" : temp
           .getSlight());
         m.put("wlight", temp.getWlight() == null ? "" : temp
           .getWlight());
         m.put("seq", temp.getSeq());
         m.put("iscoor", temp.getIscoor() == null ? "" : temp
           .getIscoor());
         m.put("pedearlyend", temp.getPedearlyend() == null ? "" : temp
           .getPedearlyend());
         m.put("pedgreenflash", temp.getPedgreenflash() == null ? "" : 
           temp.getPedgreenflash());
         m.put("pedgreen", temp.getPedgreen() == null ? "" : temp
           .getPedgreen());
         m.put("peddalay", temp.getPeddalay() == null ? "" : temp
           .getPeddalay());
         m.put("allredtime", temp.getAllredtime() == null ? "" : temp
           .getAllredtime());
         m.put("yellowtime", temp.getYellowtime() == null ? "" : temp
           .getYellowtime());
         m.put("senseinterval", temp.getSenseinterval() == null ? "" : 
           temp.getSenseinterval());
         m.put("maxgreen", temp.getMaxgreen() == null ? "" : temp
           .getMaxgreen());
         m.put("mingreen", temp.getMingreen() == null ? "" : temp
           .getMingreen());
         m.put("greenflashtime", temp.getGreenflashtime() == null ? "" : 
           temp.getGreenflashtime());
         m.put("greentime", temp.getGreentime() == null ? "" : temp
           .getGreentime());
         m.put("coortime", temp.getCoortime() == null ? "" : temp
           .getCoortime());
         m.put("personbutton", temp.getPersonbutton() == null ? "" : 
           temp.getPersonbutton());
 
         al.add(m);
       }
     }
 
     map.put("total", Integer.valueOf(mdl.getSignalstagetables().size()));
     map.put("rows", al);
     this.resultObj = new JSONObject(map);
     System.out.println(this.resultObj.toString());
     setResultObj(this.resultObj);
 
     return this.JSONLOADBUSINESSMESSAGE;
   }
 
   public String DelTrain() throws Exception {
     int id = Integer.valueOf(ServletActionContext.getRequest()
       .getParameter("SIGNALSCHEMEID")).intValue();
 
     SignalschemeTrain model = this.signalschemeService.FindTrainById(Integer.valueOf(id));
     model.setAvailable("0");
     this.signalschemeService.DeleteTrain(model);
     return "update";
   }
 
   public String GetJsonTrainDataForCombox() throws Exception {
     int id = Integer.valueOf(ServletActionContext.getRequest()
       .getParameter("SIGID")).intValue();
 
     List arrlist = this.signalschemeService
       .FindBySingalIdTrainEx(Integer.valueOf(id));
     ArrayList al = new ArrayList();
     for (int i = 0; i < arrlist.size(); i++) {
       Map m = new HashMap();
       m.put("id", ((SignalschemeTrain)arrlist.get(i)).getSchemeno());
       m.put("name", ((SignalschemeTrain)arrlist.get(i)).getName());
       al.add(m);
     }
     this.resultArray = new JSONArray(al);
     System.out.println(this.resultArray.toString());
     setResultArray(this.resultArray);
     return this.JSONARRAYSINESSMESSAGE;
   }
 
   public String getSchemeidBySchemeno() throws Exception {
     Integer schemeno = Integer.valueOf(ServletActionContext.getRequest()
       .getParameter("schemeno"));
     int id = Integer.valueOf(ServletActionContext.getRequest()
       .getParameter("SIGID")).intValue();
 
     int controlmode = Integer.valueOf(ServletActionContext.getRequest()
       .getParameter("controlmode")).intValue();
 
     Signalscheme signalscheme = this.signalschemeService.findBySchemeno(id, 
       (short)controlmode, schemeno.intValue());
     Map map = new HashMap(1);
     map.put("schemeid", signalscheme.getSchemeid());
     this.resultObj = new JSONObject(map);
     System.out.println(this.resultObj.toString());
     setResultObj(this.resultObj);
 
     return "ok";
   }
 }

