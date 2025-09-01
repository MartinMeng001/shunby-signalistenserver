 package com.smp.sysSet.action;
 
 import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.opensymphony.xwork2.ModelDriven;
 import com.smp.base.BaseAction;
 import com.smp.common.TimeHelper;
 import com.smp.sysSet.domain.BasChannelization;
 import com.smp.sysSet.domain.BasCross;
 import com.smp.sysSet.domain.BasRoute;
 import com.smp.sysSet.domain.CrossAndRoute;
 import com.smp.sysSet.domain.Specialline;
 import com.smp.sysSet.domain.Specialservicecross;
 import com.smp.sysSet.domain.SpecialservicecrossId;
 import com.smp.sysSet.serviceImpl.BasCrossService;
 import com.smp.sysSet.serviceImpl.BasRouteService;
 import com.smp.sysSet.serviceImpl.CommonService;
 import com.smp.sysSet.serviceImpl.SpecialLineService;
 import java.io.PrintStream;
 import java.math.BigDecimal;
 import java.util.ArrayList;
 import java.util.Date;
 import java.util.HashMap;
 import java.util.HashSet;
 import java.util.Iterator;
 import java.util.List;
 import java.util.Map;
 import java.util.Set;
 import javax.servlet.http.HttpServletRequest;
 import org.apache.struts2.ServletActionContext;
 import org.apache.struts2.interceptor.ServletRequestAware;
 
 public class SpecialLineManageAction extends BaseAction
   implements ModelDriven<Specialline>, ServletRequestAware
 {
   private static final long serialVersionUID = -2935007868903382201L;
   private HttpServletRequest request;
   private SpecialLineService SpeciallineService = new SpecialLineService();
   private Specialline specialline = new Specialline();
 
   private List<Specialservicecross> specialservicecrosslist = null;
   private int sid;
   private String name;
   private String direction;
   private String remark;
   private short speed;
   private Integer passsecond;
   private Date starttime;
   private Date endtime;
   private String _starttime;
   private String _endtime;
   private List<Specialline> speciallinelist;
 
   public Specialline getModel()
   {
     return this.specialline;
   }
   public Specialline getSpecialline() {
     return this.specialline;
   }
   public void setSpecialline(Specialline Specialline) {
     this.specialline = Specialline;
   }
 
   public List<Specialservicecross> getSpecialservicecrosslist() {
     return this.specialservicecrosslist;
   }
 
   public void setSpecialservicecrosslist(List<Specialservicecross> specialservicecrosslist) {
     this.specialservicecrosslist = specialservicecrosslist;
   }
 
   public int getSid() {
     return this.sid;
   }
   public void setSid(int sid) {
     this.sid = sid;
   }
 
   public String get_starttime()
   {
     return this._starttime;
   }
   public void set_starttime(String starttime) {
     this._starttime = starttime;
   }
   public String get_endtime() {
     return this._endtime;
   }
   public void set_endtime(String endtime) {
     this._endtime = endtime;
   }
   public HttpServletRequest getRequest() {
     return this.request;
   }
   public void setRequest(HttpServletRequest request) {
     this.request = request;
   }
   public String getRemark() {
     return this.remark;
   }
   public void setRemark(String remark) {
     this.remark = remark;
   }
   public short getSpeed() {
     return this.speed;
   }
   public void setSpeed(short speed) {
     this.speed = speed;
   }
   public Integer getPasssecond() {
     return this.passsecond;
   }
   public void setPasssecond(Integer passsecond) {
     this.passsecond = passsecond;
   }
   public Date getStarttime() {
     return this.starttime;
   }
   public void setStarttime(Date starttime) {
     this.starttime = starttime;
   }
   public Date getEndtime() {
     return this.endtime;
   }
   public void setEndtime(Date endtime) {
     this.endtime = endtime;
   }
 
   public String getName() {
     return this.name;
   }
   public void setName(String name) {
     this.name = name;
   }
   public String getDirection() {
     return this.direction;
   }
   public void setDirection(String direction) {
     this.direction = direction;
   }
 
   public List<Specialline> getSpeciallinelist()
   {
     return this.speciallinelist;
   }
 
   public void setSpeciallinelist(List<Specialline> speciallinelist) {
     this.speciallinelist = speciallinelist;
   }
 
   protected void ListpageInAction() throws Exception
   {
   }
 
   protected void AddpageInAction() throws Exception
   {
   }
 
   protected void EditpageInAction() throws Exception
   {
   }
 
   private String PrepareCommitData() throws Exception
   {
           String ErrorMessage = "";
           try{
                Specialline mdl = new Specialline();
                mdl.setName(this.specialline.getName());
                mdl.setRemark(this.specialline.getRemark() == null ? "" : this.specialline.getRemark());
                mdl.setDirection(this.specialline.getDirection());
                mdl.setSpeed(this.specialline.getSpeed());
                mdl.setPasssecond(this.specialline.getPasssecond());
                mdl.setStarttime(TimeHelper.stringToDate(get_starttime()));
                mdl.setEndtime(TimeHelper.stringToDate(get_endtime()));
                mdl.setIsactive("1");
                mdl.setHaswrite("1");
   
                this.resultObj = JSONObject.parseObject(getJsonObjects().toString());
                Map map = new HashMap();

                for (Iterator iter = this.resultObj.keySet().iterator(); iter.hasNext(); ) {
                        String key = (String)iter.next();
                        map.put(key, this.resultObj.get(key));
                }

                JSONArray array = JSONArray.parseArray(map.get("rows").toString());

                List<Specialservicecross> list = new ArrayList<Specialservicecross>();
                Integer seq = Integer.valueOf(0);
                for (Iterator iter = array.iterator(); iter.hasNext(); ) {
                        JSONObject jsonObject = (JSONObject)iter.next();
                        String outdirection = jsonObject.getString("outdirection");
                        String indirection = jsonObject.getString("indirection");
                        String routeid = jsonObject.getString("routeid");
                        String crossid = jsonObject.getString("crossid");
                        seq = Integer.valueOf(seq.intValue() + 1);
                        BasCross cross = null;
                        if (!crossid.equals(""))
                                cross = new BasCrossService().findById(Integer.valueOf(Integer.parseInt(crossid)));
                        BasRoute route = null;
                        if (!routeid.equals(""))
                                route = new BasRouteService().findById(Integer.valueOf(Integer.parseInt(routeid)));
                        list.add(new Specialservicecross(new SpecialservicecrossId(mdl, new BigDecimal(seq.intValue())), route, cross, indirection, outdirection));
                }
                Set specialservicecrosses = new HashSet(0);
                for (int i = 0; i < list.size(); i++) 
                {
                        if(specialservicecrosses.add(list.get(i))==true)
                        {
                                System.out.println("new guardline cross");
                        }
                }
                this.specialline = mdl;
                mdl.setSpecialservicecrosses(specialservicecrosses);
           }
           catch(Exception e) {
                   System.out.println(e.toString());
           }

     //this.specialservicecrosslist=list;
     return ErrorMessage;
   }
 
   public String PrepareCrossRoute() throws Exception 
   {
     this.resultObj = JSONObject.parseObject(getJsonObjects());
     Map map = new HashMap();
     for (Iterator iter = this.resultObj.keySet().iterator(); iter.hasNext(); ) 
     {
       String key = (String)iter.next();
       map.put(key, this.resultObj.get(key));
     }
 
     JSONArray array = JSONArray.parseArray(map.get("coordinationcorss").toString());
     List list = new ArrayList();
     String ErrorMessage = "";
 
     String FirstCrossInDirection = map.get("indirection").toString();
     String LastCrossOutDirection = map.get("outdirection").toString();
     
     if (array.size() < 3) 
     {
       ErrorMessage = " 路口的数量不能少于3个。";
     } 
     else 
     {
       Integer seq = Integer.valueOf(0);
       for (Iterator iter = array.iterator(); iter.hasNext(); ) 
       {
         JSONObject jsonObject = (JSONObject)iter.next();
         BasCross cross = new BasCrossService().findById(Integer.valueOf(jsonObject.getInteger("crossid")));
         if (list.size() == 0) 
         {
           BasRoute route = new BasRoute();
           int findcount = 0;
           Iterator initerator = cross.getBasChannelizations().iterator();
           while (initerator.hasNext()) 
           {
             BasChannelization chl = (BasChannelization)initerator.next();
             if ((chl.getDirection().endsWith(FirstCrossInDirection)) && (chl.getIsin().equals(Integer.valueOf(1))) && (chl.getIsused().equals("1"))) 
             {
               route = chl.getBasRoute();
               list.add(new CrossAndRoute(route.getRouteid(), null, null, null, "", route.getName()));
               findcount = 1;
               break;
             }
           }
           if (findcount == 0) 
           {
             ErrorMessage = ErrorMessage + " 根据设定的第一个路口的驶入方向，找不到通往第一个路口的路段。";
             break;
           }
           seq = Integer.valueOf(seq.intValue() + 1);
           list.add(new CrossAndRoute(null, cross.getCrossid(), FirstCrossInDirection, "1", cross.getName(), ""));
         }
         else if (ErrorMessage.equals("")) 
         {
           BasRoute route = new BasRoute();
           int findcount = 0;
           int lastindex = seq.intValue();
           Iterator initerator = cross.getBasChannelizations().iterator();
           BasCross precross = new BasCrossService().findById(((CrossAndRoute)list.get(lastindex)).getCrossid());
           Iterator preiniterator = precross.getBasChannelizations().iterator();
           while (initerator.hasNext()) 
           {
             BasChannelization chl = (BasChannelization)initerator.next();
             if ((chl.getBasRoute() != null) && (chl.getIsin().equals(Integer.valueOf(1))) && (chl.getIsused().equals("1"))) 
             {
               route = chl.getBasRoute();
               preiniterator = precross.getBasChannelizations().iterator();
               while (preiniterator.hasNext()) 
               {
                 BasChannelization prechl = (BasChannelization)preiniterator.next();
                 if(prechl.getBasRoute()==null) continue;
                 if ((prechl.getBasRoute().getRouteid().equals(route.getRouteid())) && (prechl.getIsin().equals(Integer.valueOf(0))) && (prechl.getIsused().equals("1"))) 
                 {
                   findcount = 1;
                   ((CrossAndRoute)list.get(lastindex)).setOutdirection(prechl.getDirection());
                   seq = Integer.valueOf(seq.intValue() + 1);
                   list.add(new CrossAndRoute(route.getRouteid(), null, null, null, "", route.getName()));
                   seq = Integer.valueOf(seq.intValue() + 1);
                   list.add(new CrossAndRoute(null, cross.getCrossid(), chl.getDirection(), "1", cross.getName(), ""));
                   break;
                 }
               }
               if (findcount == 1) {
                 break;
               }
             }
           }
           if (findcount == 0) {
             ErrorMessage = ErrorMessage + " 请检查路口(" + ((CrossAndRoute)list.get(lastindex)).getCrossname() + ")及路口(" + cross.getName() + ")，确保他们之间的路段存在，并且路段与路口的设置没有冲突！";
             break;
           }
         }
 
       }
 
       if (ErrorMessage.equals("")) {
         BasRoute route = new BasRoute();
         BasCross lastcross = new BasCrossService().findById(((CrossAndRoute)list.get(list.size() - 1)).getCrossid());
         int findcount = 0;
         Iterator initerator = lastcross.getBasChannelizations().iterator();
         while (initerator.hasNext()) 
         {
           BasChannelization chl = (BasChannelization)initerator.next();
           if ((chl.getDirection().endsWith(LastCrossOutDirection)) && (chl.getIsin().equals(Integer.valueOf(0))) && (chl.getIsused().equals("1"))) 
           {
             route = chl.getBasRoute();
             list.add(new CrossAndRoute(route.getRouteid(), null, null, null, "", route.getName()));
             ((CrossAndRoute)list.get(list.size() - 2)).setOutdirection(chl.getDirection());
             findcount = 1;
             break;
           }
         }
         if (findcount == 0) 
         {
           ErrorMessage = ErrorMessage + " 根据设定的最后一个路口的驶出方向，找不到驶离该路口的路段。";
         }
       }
     }
 
     ArrayList al = new ArrayList();
     Map mapr = new HashMap();
     for (int i = 0; i < list.size(); i++) 
     {
       Map m = new HashMap();
       m.put("crossid", ((CrossAndRoute)list.get(i)).getCrossid() == null ? "" : ((CrossAndRoute)list.get(i)).getCrossid());
       m.put("crossname", ((CrossAndRoute)list.get(i)).getCrossname() == null ? "" : ((CrossAndRoute)list.get(i)).getCrossname());
       m.put("routeid", ((CrossAndRoute)list.get(i)).getRouteid() == null ? "" : ((CrossAndRoute)list.get(i)).getRouteid());
       m.put("routename", ((CrossAndRoute)list.get(i)).getRoutename() == null ? "" : ((CrossAndRoute)list.get(i)).getRoutename());
       m.put("indirection", ((CrossAndRoute)list.get(i)).getIndirection() == null ? "" : ((CrossAndRoute)list.get(i)).getIndirection());
       m.put("outdirection", ((CrossAndRoute)list.get(i)).getOutdirection() == null ? "" : ((CrossAndRoute)list.get(i)).getOutdirection());
       al.add(m);
     }
 
     mapr.put("total", Integer.valueOf(al.size()));
     mapr.put("rows", al);
     mapr.put("message", ErrorMessage);
 
     this.resultObj = new JSONObject(mapr);
     System.out.println(this.resultObj.toString());
     setResultObj(this.resultObj);
 
     return "preparedata";
   }
 
   protected void AddInAction() throws Exception
   {
     String message = "";
     message = PrepareCommitData();
     Map mapr = new HashMap();
     mapr.put("errormessage", message);
     if (message.equals("")) {
       message = this.SpeciallineService.Insert(this.specialline);
     }
 
     mapr.put("success","ok");
     this.resultObj = new JSONObject(mapr);
     System.out.println(this.resultObj.toString());
     setResultObj(this.resultObj);
   }
 
   protected void UpdateInAction() throws Exception {
     Integer lineid = Integer.valueOf(ServletActionContext.getRequest().getParameter("LINEID"));
     Specialline mdl = this.SpeciallineService.FindById(lineid);
     mdl.setName(this.specialline.getName());
     mdl.setSpeed(this.specialline.getSpeed());
     mdl.setPasssecond(this.specialline.getPasssecond());
     mdl.setStarttime(TimeHelper.stringToDate(get_starttime()));
     mdl.setEndtime(TimeHelper.stringToDate(get_endtime()));
     mdl.setRemark(this.specialline.getRemark());
     mdl.setDirection(this.specialline.getDirection());
     this.SpeciallineService.Update(mdl);
   }
 
   protected void DelInAction() throws Exception
   {
     Integer lineid = Integer.valueOf(ServletActionContext.getRequest().getParameter("LINEID"));
     Specialline mdl = this.SpeciallineService.FindById(lineid);
     mdl.setIsactive("0");
     mdl.setName("del"+lineid.toString());
 
     this.SpeciallineService.Update(mdl);
   }
   public String UpdateLine4CrossItemById() throws Exception {
           Integer lineid=Integer.valueOf(ServletActionContext.getRequest().getParameter("LINEID"));
           String outdirection = ServletActionContext.getRequest().getParameter("outdirection");
           String indirection = ServletActionContext.getRequest().getParameter("indirection");
           Integer crossid = Integer.valueOf(ServletActionContext.getRequest().getParameter("crossid"));
           //Specialline mdl = this.SpeciallineService.FindById(lineid);
           Map rtnmap=new HashMap();
           try{
                   Specialline mdl = this.SpeciallineService.FindById(lineid);
                   if(mdl==null){
                           rtnmap.put("success", "");
                   }else {
                           if(mdl.setCross2Crosslist(crossid, indirection, outdirection)==1){
                                   this.SpeciallineService.Update(mdl);
                                   rtnmap.put("success", "ok");
                           }else{
                                   rtnmap.put("success", "");
                           }
                   }
           }catch(Exception e){
                   System.out.println(e.toString());
                   rtnmap.put("success", "");
           }
           this.resultObj = new JSONObject(rtnmap);
           System.out.println(this.resultObj.toString());
           setResultObj(this.resultObj);             
           return "jsonloadlist";
   }
      public String AddLine() throws Exception
   {

           System.out.println("AddLine enter");
           Map rtnmap=new HashMap();
           try{
                   String message = "";
                   message = PrepareCommitData();
                   if (message.equals("")) {
                           message = this.SpeciallineService.Insert(this.specialline);
                           rtnmap.put("success", "ok");
                   } else{
                        rtnmap.put("success", "");
                   }
           }catch(Exception e){
                   System.out.println(e.toString());
                   rtnmap.put("success", "");
           }
           this.resultObj = new JSONObject(rtnmap);
           System.out.println(this.resultObj.toString());
           setResultObj(this.resultObj);        
           return "jsonloadlist";
   }
   public String UpdateLineById() throws Exception {
           System.out.println("UpdateLineById enter");
           Integer lineid=Integer.valueOf(ServletActionContext.getRequest().getParameter("LINEID"));
           System.out.println("UpdateLineById enter lineid="+lineid);
           Map rtnmap=new HashMap();
           try{
                   Specialline mdl = this.SpeciallineService.FindById(lineid);
                   String message = "";
                   message = PrepareCommitData();
                   if (message.equals("")) {
                           this.specialline.setSid(lineid);
                           this.SpeciallineService.DeleteItem(getSpecialServiceCrossList(mdl));
                           this.SpeciallineService.Update(this.specialline);
                           rtnmap.put("success", "ok");
                   } else{
                        rtnmap.put("success", "");
                   }
           }catch(Exception e){
                   System.out.println(e.toString());
                   rtnmap.put("success", "");
           }
           this.resultObj = new JSONObject(rtnmap);
           System.out.println(this.resultObj.toString());
           setResultObj(this.resultObj);        
           return "jsonloadlist";
   }
   public String DeleteLineById() throws Exception{
           Integer lineid=Integer.valueOf(ServletActionContext.getRequest().getParameter("LINEID"));
           Map rtnmap=new HashMap();
           try{
                   this.SpeciallineService.Delete(lineid);
                   rtnmap.put("success", "ok");
           }catch(Exception e){
                   System.out.println(e.toString());
                   rtnmap.put("success", "");
           }
           this.resultObj = new JSONObject(rtnmap);
           System.out.println(this.resultObj.toString());
           setResultObj(this.resultObj);
           return "jsonloadlist";
   }
 
   protected void LoadInAction() throws Exception
   {
   }
 
   public List<Object[]> GetList() throws Exception
   {
     String sql = "select sid,name,remark,direction,speed,passsecond,starttime,endtime,isactive,haswrite from SPECIALLINE where isactive = '1' ";
     List arrlist = new CommonService().execSQLQuery(sql, null);
     return arrlist;
   }
 
   protected void LoadJsonListInAction() throws Exception {
     List arrlist = GetList();
     ArrayList al = new ArrayList();
     Map map = new HashMap();
 
     for (int i = 0; i < arrlist.size(); i++) {
       Map m = new HashMap();
       Object[] obj = (Object[])arrlist.get(i);
       m.put("sid", obj[0] == null ? "" : String.valueOf(obj[0]));
       m.put("name", obj[1] == null ? "" : String.valueOf(obj[1]));
       m.put("remark", obj[2] == null ? "" : String.valueOf(obj[2]));
       m.put("direction", obj[3] == null ? "" : String.valueOf(obj[3]));
       m.put("speed", obj[4] == null ? "" : String.valueOf(obj[4]));
       m.put("passsecond", obj[5] == null ? "" : String.valueOf(obj[5]));
       m.put("starttime", obj[6] == null ? "" : String.valueOf(obj[6]));
       m.put("endtime", obj[7] == null ? "" : String.valueOf(obj[7]));
       m.put("isactive", obj[8] == null ? "" : String.valueOf(obj[8]));
       m.put("haswrite", obj[9] == null ? "" : String.valueOf(obj[9]));
       al.add(m);
     }
     map.put("total", Integer.valueOf(arrlist.size()));
     map.put("rows", al);
     map.put("success", "ok");
     this.resultObj = new JSONObject(map);
     System.out.println(this.resultObj.toString());
     setResultObj(this.resultObj);
   }
   public List<Specialservicecross> getSpecialServiceCrossList(Specialline line){
           List<Specialservicecross> retlist=new ArrayList<Specialservicecross>();
           Iterator iterator = line.getSpecialservicecrosses().iterator();
           while (iterator.hasNext()) {
                   Specialservicecross temp = (Specialservicecross)iterator.next();
                   retlist.add(temp);
           }
           return retlist;
   }
   public String LoadJsonListInActionJL() throws Exception {
     List arrlist = this.SpeciallineService.FindAll();
     ArrayList al = new ArrayList();
     ArrayList a2 = new ArrayList();
     Map map = new HashMap();
     for (int i = 0; i < arrlist.size(); i++) {
       Map m = new HashMap();
       m.put("sid", ((Specialline)arrlist.get(i)).getSid() == null ? "" : ((Specialline)arrlist.get(i)).getSid());
       m.put("name", ((Specialline)arrlist.get(i)).getName() == null ? "" : ((Specialline)arrlist.get(i)).getName());
       m.put("remark", ((Specialline)arrlist.get(i)).getRemark() == null ? "" : ((Specialline)arrlist.get(i)).getRemark());
       m.put("direction", ((Specialline)arrlist.get(i)).getDirection() == null ? "" : ((Specialline)arrlist.get(i)).getDirection());
       m.put("speed", ((Specialline)arrlist.get(i)).getSpeed() == null ? "" : ((Specialline)arrlist.get(i)).getSpeed());
       m.put("passsecond", ((Specialline)arrlist.get(i)).getPasssecond() == null ? "" : ((Specialline)arrlist.get(i)).getPasssecond());
       m.put("starttime", ((Specialline)arrlist.get(i)).getStarttime() == null ? "" : ((Specialline)arrlist.get(i)).getStarttime().toString());
       m.put("endtime", ((Specialline)arrlist.get(i)).getEndtime() == null ? "" : ((Specialline)arrlist.get(i)).getEndtime().toString());
       m.put("isactive", ((Specialline)arrlist.get(i)).getIsactive() == null ? "" : ((Specialline)arrlist.get(i)).getIsactive());
       m.put("haswrite", ((Specialline)arrlist.get(i)).getHaswrite() == null ? "" : ((Specialline)arrlist.get(i)).getHaswrite());
 
       if (!((Specialline)arrlist.get(i)).getSpecialservicecrosses().isEmpty()) {
         Iterator iterator = ((Specialline)arrlist.get(i)).getSpecialservicecrosses().iterator();
         while (iterator.hasNext()) {
           Specialservicecross temp = (Specialservicecross)iterator.next();
           Map mp = new HashMap();
           mp.put("seq", temp.getId().getSeq());
           mp.put("crossname", temp.getBasCross() == null ? "" : temp.getBasCross().getName());
           mp.put("routename", temp.getBasRoute() == null ? "" : temp.getBasRoute().getName());
           mp.put("indirection", temp.getIndirection() == null ? "" : temp.getIndirection());
           mp.put("outdirection", temp.getOutdirection() == null ? "" : temp.getOutdirection());
           mp.put("crossid", temp.getBasCross() == null ? "" : temp.getBasCross().getCrossid());
           mp.put("routeid", temp.getBasRoute() == null ? "" : temp.getBasRoute().getRouteid());
           a2.add(mp);
         }
       }
       m.put("crossAndRoute", a2);
       al.add(m);
     }
     map.put("total", arrlist.size());
     map.put("rows", al);
 
     this.resultObj = new JSONObject(map);
     System.out.println(this.resultObj.toString());
     setResultObj(this.resultObj);
     return "jsonloadlist";
   }
 
   protected void LoadJsonInitInAction() throws Exception
   {
   }
 
   protected void LoadJsonBusinessInAction() throws Exception
   {
     Integer lineid = Integer.valueOf(ServletActionContext.getRequest().getParameter("LINEID"));
     Specialline mdl = this.SpeciallineService.FindById(lineid);
 
     ArrayList al = new ArrayList();
     Map map = new HashMap();
     map.put("sid", mdl.getSid() == null ? "" : mdl.getSid());
     map.put("name", mdl.getName() == null ? "" : mdl.getName());
     map.put("remark", mdl.getRemark() == null ? "" : mdl.getRemark());
     map.put("direction", mdl.getDirection() == null ? "" : mdl.getDirection());
     map.put("speed", mdl.getSpeed() == null ? "" : mdl.getSpeed());
     map.put("passsecond", mdl.getPasssecond() == null ? "" : mdl.getPasssecond());
     map.put("starttime", mdl.getStarttime() == null ? "" : mdl.getStarttime().toString().substring(0, 19));
     map.put("endtime", mdl.getEndtime() == null ? "" : mdl.getEndtime().toString().substring(0, 19));
     map.put("isactive", mdl.getIsactive() == null ? "" : mdl.getIsactive());
     map.put("haswrite", mdl.getHaswrite() == null ? "" : mdl.getHaswrite());
     this.name = mdl.getName();
     this.sid = mdl.getSid().intValue();
     this.remark = mdl.getRemark();
     this.direction = mdl.getDirection();
     this.speed = mdl.getSpeed().shortValue();
     this.passsecond = Integer.valueOf(mdl.getPasssecond().intValue());
     this.starttime = mdl.getStarttime();
     this.endtime = mdl.getEndtime();
 
     String crossroute = "";
     if (!mdl.getSpecialservicecrosses().isEmpty()) {
       Iterator iterator = mdl.getSpecialservicecrosses().iterator();
       while (iterator.hasNext()) {
         Specialservicecross temp = (Specialservicecross)iterator.next();
         Map m = new HashMap();
         m.put("seq", temp.getId().getSeq());
         m.put("crossname", temp.getBasCross() == null ? "" : temp.getBasCross().getName());
         m.put("routename", temp.getBasRoute() == null ? "" : temp.getBasRoute().getName());
         m.put("indirection", temp.getIndirection() == null ? "" : temp.getIndirection());
         m.put("outdirection", temp.getOutdirection() == null ? "" : temp.getOutdirection());
         m.put("crossid", temp.getBasCross() == null ? "" : temp.getBasCross().getCrossid());
         m.put("routeid", temp.getBasRoute() == null ? "" : temp.getBasRoute().getRouteid());
         if (temp.getBasCross() != null)
           crossroute = crossroute + "(" + temp.getBasCross().getName() + ")";
         else {
           crossroute = crossroute + " 途经 ( " + temp.getBasRoute().getName() + ") ";
         }
         al.add(m);
       }
       map.put("rows", al);
     }
     map.put("total", al.size());
     map.put("crossroute", crossroute);
     map.put("success", "ok");
     this.resultObj = new JSONObject(map);
     System.out.println(this.resultObj.toString());
     setResultObj(this.resultObj);
   }
   public String HandEdit() throws Exception {
     return "handpage";
   }
 
   protected void LoadListInAction() throws Exception {
     this.speciallinelist = this.SpeciallineService.FindAll();
   }
 
   protected void LoadInitInAction() throws Exception
   {
   }
 
   protected void LoadBusinessInAction() throws Exception {
     Integer lineid = Integer.valueOf(ServletActionContext.getRequest().getParameter("LINEID"));
     this.specialline = this.SpeciallineService.FindById(lineid);
     this.name = this.specialline.getName();
     this.sid = this.specialline.getSid().intValue();
     this.remark = this.specialline.getRemark();
     this.direction = this.specialline.getDirection();
     this.speed = this.specialline.getSpeed().shortValue();
     this.passsecond = Integer.valueOf(this.specialline.getPasssecond().intValue());
     this.starttime = this.specialline.getStarttime();
     this.endtime = this.specialline.getEndtime();
 
     this.specialservicecrosslist = this.SpeciallineService.FindItemById(lineid);
     this.specialline.setSpecialservicecrosses((Set)this.specialservicecrosslist);
   }
 
   protected void LoadGisInAction() throws Exception
   {
   }
 
   protected void LoadGisbackInAction() throws Exception
   {
   }
 
   protected void LoadGisleftInAction() throws Exception
   {
   }
 
   protected void LoadGisrightInAction() throws Exception
   {
   }
 
   protected void LoadGislistInAction() throws Exception
   {
   }
 
   public void setServletRequest(HttpServletRequest arg0) {
     this.request = arg0;
   }
 }

