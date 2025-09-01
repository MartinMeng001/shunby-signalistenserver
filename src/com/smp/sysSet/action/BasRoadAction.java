 package com.smp.sysSet.action;
 
 import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.opensymphony.xwork2.ModelDriven;
 import com.smp.base.BaseAction;
 import com.smp.common.Common;
 import com.smp.sysSet.domain.BasChannelization;
 import com.smp.sysSet.domain.BasCross;
 import com.smp.sysSet.domain.BasRoad;
 import com.smp.sysSet.domain.BasRoadcrossroute;
 import com.smp.sysSet.domain.BasRoadcrossrouteId;
 import com.smp.sysSet.domain.BasRoute;
 import com.smp.sysSet.domain.CrossAndRoute;
 import com.smp.sysSet.serviceImpl.BasCrossService;
 import com.smp.sysSet.serviceImpl.BasRoadService;
 import com.smp.sysSet.serviceImpl.BasRouteService;
 import com.smp.sysSet.serviceImpl.CommonService;
 import java.io.PrintStream;
 import java.util.ArrayList;
 import java.util.HashMap;
 import java.util.HashSet;
 import java.util.Iterator;
 import java.util.List;
 import java.util.Map;
 import java.util.Set;
 import javax.servlet.http.HttpServletRequest;
import org.apache.struts2.ServletActionContext;
 
 public class BasRoadAction extends BaseAction
   implements ModelDriven<BasRoad>
 {
   private BasRoad basRoad = new BasRoad();
 
   private BasRoadService basRoadService = new BasRoadService();
   private String objseq;
   private String objcrossID;
   private String objrouteID;
 
   public BasRoad getBasRoad()
   {
     return this.basRoad;
   }
 
   public void setBasRoad(BasRoad basRoad) {
     this.basRoad = basRoad;
   }
 
   public BasRoad getModel()
   {
     return this.basRoad;
   }
 
   protected void AddpageInAction() throws Exception
   {
     Map map = new HashMap();
     map.put("pass", "true");
     Common.writeJson(map);
   }
 
   protected void EditpageInAction() throws Exception
   {
     Map map = new HashMap();
     map.put("pass", "true");
     Common.writeJson(map);
   }
 
   public String PrepareCrossRoute() throws Exception
   {
     this.resultObj = JSONObject.parseObject(getJsonObjects());
     Map map = new HashMap();
     for (Iterator iter = this.resultObj.keySet().iterator(); iter.hasNext(); ) {
       String key = (String)iter.next();
       map.put(key, this.resultObj.get(key));
     }
 
     JSONArray array = JSONArray.parseArray(map.get("crossids").toString());
     String FirstCrossInDirection = map.get("indirection").toString();
     String LastCrossOutDirection = map.get("outdirection").toString();
     List<CrossAndRoute> list = new ArrayList<>();
     String ErrorMessage = "";
     if (array.size() < 3) {
       ErrorMessage = " 路口的数量不能少于3个。";
     } else {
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
             if ((chl.getDirection().equals(FirstCrossInDirection)) && (chl.getIsin().equals(Integer.valueOf(1))) && (chl.getIsused().equals("1"))) {
               route = chl.getBasRoute();
               list.add(new CrossAndRoute(
                 route.getRouteid(), 
                 null, 
                 null, 
                 null, 
                 "", 
                 route.getName()));
               findcount = 1;
               break;
             }
           }
           if (findcount == 0) {
             ErrorMessage = ErrorMessage + " 根据设定的第一个路口的驶入方向，找不到通往第一个路口的路段。";
             break;
           }
 
           seq = Integer.valueOf(seq.intValue() + 1);
           list.add(new CrossAndRoute(
             null, 
             cross.getCrossid(), 
             FirstCrossInDirection, 
             "1", 
             cross.getName(), ""));
         }
         else if (ErrorMessage.equals("")) {
           BasRoute route = new BasRoute();
           int findcount = 0;
           int lastindex = seq.intValue();
 
           Iterator initerator = cross.getBasChannelizations().iterator();
           BasCross precross = new BasCrossService().findById(((CrossAndRoute)list.get(lastindex)).getCrossid());
           Iterator preiniterator = precross.getBasChannelizations().iterator();
 
           while (initerator.hasNext()) {
             BasChannelization chl = (BasChannelization)initerator.next();
 
             if ((chl.getBasRoute() != null) && (chl.getIsin().equals(Integer.valueOf(1))) && (chl.getIsused().equals("1"))) {
               route = chl.getBasRoute();
 
               preiniterator = precross.getBasChannelizations().iterator();
               while (preiniterator.hasNext()) {
                 BasChannelization prechl = (BasChannelization)preiniterator.next();
                 if ((prechl.getBasRoute() != null) && (prechl.getBasRoute().getRouteid().equals(route.getRouteid())) && (prechl.getIsin().equals(Integer.valueOf(0))) && (prechl.getIsused().equals("1"))) {
                   findcount = 1;
 
                   ((CrossAndRoute)list.get(lastindex)).setOutdirection(prechl.getDirection());
 
                   seq = Integer.valueOf(seq.intValue() + 1);
                   list.add(new CrossAndRoute(
                     route.getRouteid(), 
                     null, 
                     null, 
                     null, 
                     "", 
                     route.getName()));
                   seq = Integer.valueOf(seq.intValue() + 1);
                   list.add(new CrossAndRoute(
                     null, 
                     cross.getCrossid(), 
                     chl.getDirection(), 
                     "1", 
                     cross.getName(), ""));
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
         while (initerator.hasNext()) {
           BasChannelization chl = (BasChannelization)initerator.next();
           if ((chl.getDirection().equals(LastCrossOutDirection)) && (chl.getIsin().equals(Integer.valueOf(0))) && (chl.getIsused().equals("1"))) {
             route = chl.getBasRoute();
             list.add(new CrossAndRoute(
               route.getRouteid(), 
               null, 
               null, 
               null, 
               "", 
               route.getName()));
             ((CrossAndRoute)list.get(list.size() - 2)).setOutdirection(chl.getDirection());
             findcount = 1;
             break;
           }
         }
         if (findcount == 0) {
           ErrorMessage = ErrorMessage + " 根据设定的最后一个路口的驶出方向，找不到驶离该路口的路段。";
         }
       }
     }
 
     ArrayList<Map> al = new ArrayList<>();
     Map mapr = new HashMap();
 
     if (ErrorMessage.equals("")) {
       for (int i = 0; i < list.size(); i++) {
         Map m = new HashMap();
         m.put("crossid", ((CrossAndRoute)list.get(i)).getCrossid() == null ? "" : ((CrossAndRoute)list.get(i)).getCrossid());
         m.put("crossname", ((CrossAndRoute)list.get(i)).getCrossname() == null ? "" : ((CrossAndRoute)list.get(i)).getCrossname());
         m.put("routeid", ((CrossAndRoute)list.get(i)).getRouteid() == null ? "" : ((CrossAndRoute)list.get(i)).getRouteid());
         m.put("routename", ((CrossAndRoute)list.get(i)).getRoutename() == null ? "" : ((CrossAndRoute)list.get(i)).getRoutename());
         m.put("indirection", ((CrossAndRoute)list.get(i)).getIndirection() == null ? "" : ((CrossAndRoute)list.get(i)).getIndirection());
         m.put("outdirection", ((CrossAndRoute)list.get(i)).getOutdirection() == null ? "" : ((CrossAndRoute)list.get(i)).getOutdirection());
         al.add(m);
       }
     }
 
     mapr.put("total", Integer.valueOf(al.size()));
     mapr.put("rows", al);
     mapr.put("message", ErrorMessage);
 
     this.resultObj = new JSONObject(mapr);
     System.out.println(this.resultObj.toString());
     setResultObj(this.resultObj);
 
     return "preparedata";
   }
 
   protected void AddInAction() throws Exception {
     this.basRoad.setIsactive("1");
     this.basRoad.setClass_(this.basRoad.getClass_());
     this.basRoad.setName(this.basRoad.getName());
     this.basRoad.setOrientation(this.basRoad.getOrientation());
     this.basRoad.setCodenumx(this.basRoad.getCodenumx());
     this.basRoad.setCodenumy(this.basRoad.getCodenumy());
     System.out.printf("name=%s, x=%d, y=%d\r\n", this.basRoad.getName(), this.basRoad.getCodenumx(), this.basRoad.getCodenumy());
     //this.resultObj = JSONObject.fromObject(getJsonObjects().toString());
     //System.out.println(this.resultObj);
//     Map map = new HashMap();
//     for (Iterator iter = this.resultObj.keys(); iter.hasNext(); ) {
//       String key = (String)iter.next();
//       map.put(key, this.resultObj.get(key));
//     }
//     this.basRoad.setClass_(map.get("class_").toString());
//     this.basRoad.setName(map.get("name").toString());
//     this.basRoad.setOrientation(map.get("orientation").toString());
//     this.basRoad.setCodenumx(Integer.parseInt(map.get("codeNumX").toString()));
//     this.basRoad.setCodenumy(Integer.parseInt(map.get("codeNumY").toString()));
     //System.out.printf("name=%s, x=%d, y=%d\r\n", this.basRoad.getName(), this.basRoad.getCodenumx(), this.basRoad.getCodenumy());
//     JSONObject.
//     JSONArray array = JSONArray.fromObject(map.get("rows").toString());
// 
//     List list = new ArrayList();
//     Integer seq = Integer.valueOf(0);
//     for (Iterator iter = array.iterator(); iter.hasNext(); ) {
//       JSONObject jsonObject = (JSONObject)iter.next();
// 
//       String outdirection = jsonObject.getString("outdirection");
//       String indirection = jsonObject.getString("indirection");
//       String routeid = jsonObject.getString("routeid");
//       String crossid = jsonObject.getString("crossid");
//       //String codenumx = jsonObject.getString("codeNumX");
//       //String codenumy = jsonObject.getString("codeNumY");
// 
//       seq = Integer.valueOf(seq.intValue() + 1);
//       BasCross cross = null;
//       if (!crossid.equals(""))
//         cross = new BasCrossService().findById(Integer.valueOf(Integer.parseInt(crossid)));
//       BasRoute route = null;
//       if (!routeid.equals(""))
//         route = new BasRouteService().findById(Integer.valueOf(Integer.parseInt(routeid)));
//       	 list.add(new BasRoadcrossroute(new BasRoadcrossrouteId(this.basRoad, seq), route, cross, indirection, 
//         outdirection));
//     }
//     Set basRoadcrossroutes = new HashSet(0);
//     for (int i = 0; i < list.size(); i++) {
//       basRoadcrossroutes.add(list.get(i));
//     }
 
     //this.basRoad.setBasRoadcrossroutes(basRoadcrossroutes);
     this.basRoadService.Insert(this.basRoad);
   }
   protected void UpdateInAction() throws Exception {
     BasRoad br = this.basRoadService.FindById(this.basRoad.getId());
     br.setClass_(this.basRoad.getClass_());
     br.setName(this.basRoad.getName());
     br.setCodenumx(this.basRoad.getCodenumx());System.out.println(this.basRoad.getCodenumx());
     br.setCodenumy(this.basRoad.getCodenumy());
 
          br.setIsactive("1");

     br.setOrientation(this.basRoad.getOrientation());

     this.basRoadService.Update(br);
   }
 
   public String getObjseq() {
     return this.objseq;
   }
 
   public void setObjseq(String objseq) {
     this.objseq = objseq;
   }
 
   public String getObjcrossID() {
     return this.objcrossID;
   }
 
   public void setObjcrossID(String objcrossID) {
     this.objcrossID = objcrossID;
   }
 
   public String getObjrouteID() {
     return this.objrouteID;
   }
 
   public void setObjrouteID(String objrouteID) {
     this.objrouteID = objrouteID;
   }
 
   protected void DelInAction() throws Exception {
     BasRoad model = this.basRoadService.FindById(this.basRoad.getId());
     model.setIsactive("0");
     this.basRoadService.Update(model);
   }
 
   protected void LoadInAction() throws Exception {
     this.basRoadService.FindAll();
   }
 
   public List<Object[]> GetList()throws Exception
   {
     String sql = "select id,name,class,ORIENTATION, codenumx, codenumy from BAS_ROAD where isactive = '1' ";
     List arrlist = new CommonService().execSQLQuery(sql, null);
     return arrlist;
   }
   public List<Object[]> GetList_ew()throws Exception
   {
     String sql = "select id,name,class,ORIENTATION, codenumx, codenumy from BAS_ROAD where isactive = '1' and codenumy = '0' order by codenumx asc ";
     List arrlist = new CommonService().execSQLQuery(sql, null);
     return arrlist;
   }
   public List<Object[]> GetList_sn()throws Exception
   {
     String sql = "select id,name,class,ORIENTATION, codenumx, codenumy from BAS_ROAD where isactive = '1' and codenumx = '0' order by codenumy asc ";
     List arrlist = new CommonService().execSQLQuery(sql, null);
     return arrlist;
   }
 
   protected void LoadJsonListInAction()throws Exception
   {
     List arrlist = GetList();
     ArrayList<Map> al = new ArrayList<>();
     Map map = new HashMap();
     for (int i = 0; i < arrlist.size(); i++) {
       Map m = new HashMap();
       Object[] obj = (Object[])arrlist.get(i);
 
       m.put("id", String.valueOf(obj[0]));
       m.put("name", String.valueOf(obj[1]));
       m.put("class_", String.valueOf(obj[2]));
       m.put("orientation", String.valueOf(obj[3]));
       m.put("codenumX", String.valueOf(obj[4]));
       m.put("codenumY", String.valueOf(obj[5]));
       al.add(m);
     }
     map.put("total", Integer.valueOf(arrlist.size()));
     map.put("rows", al);
 
     this.resultObj = new JSONObject(map);
     System.out.println(this.resultObj.toString());
     setResultObj(this.resultObj);
   }
   @SuppressWarnings("unchecked")
   public String LoadJsonListInActionEw()throws Exception
   {
	   //System.out.println("000000000000");
	   List arrlist = GetList_ew();
	   ArrayList<Map> al = new ArrayList<>();
	   Map map = new HashMap();
	   //System.out.println("111111111111");
	   for (int i = 0; i < arrlist.size(); i++) {
	     Map m = new HashMap();
	     Object[] obj = (Object[])arrlist.get(i);
	
	     m.put("id", String.valueOf(obj[0]));
	     m.put("name", String.valueOf(obj[1]));
	     m.put("class_", String.valueOf(obj[2]));
	     m.put("orientation", String.valueOf(obj[3]));
	     m.put("codenumX", String.valueOf(obj[4]));
	     m.put("codenumY", String.valueOf(obj[5]));
	     al.add(m);
	   }
	   map.put("total", Integer.valueOf(arrlist.size()));
	   map.put("rows", al);
	
	   //this.resultObj = JSONObject.fromObject(map);
	   //System.out.println(this.resultObj.toString());
	   //setResultObj(this.resultObj);
	     this.resultObj = new JSONObject(map);
	     System.out.println(this.resultObj.toString());
	     setResultObj(this.resultObj);
	     return "jsonloadlist";
	 }
   public String LoadJsonListInActionSn()throws Exception
   {
	   List arrlist = GetList_sn();
	   ArrayList<Map> al = new ArrayList<>();
	   Map map = new HashMap();
	
	   for (int i = 0; i < arrlist.size(); i++) {
	     Map m = new HashMap();
	     Object[] obj = (Object[])arrlist.get(i);
	
	     m.put("id", String.valueOf(obj[0]));
	     m.put("name", String.valueOf(obj[1]));
	     m.put("class_", String.valueOf(obj[2]));
	     m.put("orientation", String.valueOf(obj[3]));
	     m.put("codenumX", String.valueOf(obj[4]));
	     m.put("codenumY", String.valueOf(obj[5]));
	     al.add(m);
	   }
	   map.put("total", Integer.valueOf(arrlist.size()));
	   map.put("rows", al);
	
	   this.resultObj = new JSONObject(map);
	   System.out.println(this.resultObj.toString());
	   setResultObj(this.resultObj);
	   return "jsonloadlist";
	 }
 
   public String LoadJsonListInActionJL() throws Exception
   {
     List arrlist = this.basRoadService.FindAll();
     ArrayList<Map> al = new ArrayList<>();
     ArrayList a2 = new ArrayList();
     Map map = new HashMap();
     for (int i = 0; i < arrlist.size(); i++) {
       Map m = new HashMap();
       m.put("id", ((BasRoad)arrlist.get(i)).getId());
       m.put("name", ((BasRoad)arrlist.get(i)).getName());
       m.put("class_", ((BasRoad)arrlist.get(i)).getClass_());
       m.put("orientation", ((BasRoad)arrlist.get(i)).getOrientation());
       String orientationfrom = "";
       String orientationto = "";
       if (!((BasRoad)arrlist.get(i)).getBasRoadcrossroutes().isEmpty()) {
         Iterator iterator = ((BasRoad)arrlist.get(i)).getBasRoadcrossroutes().iterator();
         while (iterator.hasNext()) {
           BasRoadcrossroute temp = (BasRoadcrossroute)iterator.next();
           Map mp = new HashMap();
           mp.put("seq", temp.getId().getSeq());
           mp.put("crossname", temp.getBasCross() == null ? "" : temp.getBasCross().getName());
           mp.put("routename", temp.getBasRoute() == null ? "" : temp.getBasRoute().getName());
           mp.put("indirection", temp.getIndirection() == null ? "" : temp.getIndirection());
           mp.put("outdirection", temp.getOutdirection() == null ? "" : temp.getOutdirection());
           mp.put("crossid", temp.getBasCross() == null ? "" : temp.getBasCross().getCrossid());
           mp.put("routeid", temp.getBasRoute() == null ? "" : temp.getBasRoute().getRouteid());
           a2.add(mp);
           if (orientationfrom.equals("")) {
             orientationfrom = temp.getIndirection() == null ? "" : temp.getIndirection();
           }
           if (temp.getOutdirection() != null) {
             orientationto = temp.getOutdirection();
           }
         }
       }
       orientationfrom = GetDirectionName(orientationfrom);
       orientationfrom = orientationfrom + "->";
       orientationfrom = orientationfrom + GetDirectionName(orientationto);
       m.put("fangxiang", orientationfrom);
       m.put("crossAndRoute", a2);
       al.add(m);
     }
 
     map.put("total", Integer.valueOf(arrlist.size()));
     map.put("rows", al);
 
     this.resultObj = new JSONObject(map);
     System.out.println(this.resultObj.toString());
     setResultObj(this.resultObj);
     return "jsonloadlist";
   }
 
   private String GetDirectionName(String dir) throws Exception {
     String rtn = "";
     rtn = dir.equals("1") ? "北" : rtn;
     rtn = dir.equals("4") ? "东" : rtn;
     rtn = dir.equals("7") ? "南" : rtn;
     rtn = dir.equals("A") ? "西" : rtn;
     return rtn;
   }
 
   protected void LoadJsonBusinessInAction() throws Exception
   {
     Integer roadid = Integer.valueOf(ServletActionContext.getRequest().getParameter("ROADID"));
     BasRoad mdl = this.basRoadService.FindById(roadid);
 
     ArrayList al = new ArrayList();
     Map map = new HashMap();
     map.put("id", mdl.getId());
     map.put("name", mdl.getName());
     map.put("class_", mdl.getClass_());
     map.put("orientation", mdl.getOrientation());
 
     if (!mdl.getBasRoadcrossroutes().isEmpty()) {
       Iterator iterator = mdl.getBasRoadcrossroutes().iterator();
       while (iterator.hasNext()) {
         BasRoadcrossroute temp = (BasRoadcrossroute)iterator.next();
         Map m = new HashMap();
         m.put("seq", temp.getId().getSeq());
         m.put("crossname", temp.getBasCross() == null ? "" : temp.getBasCross().getName());
         m.put("routename", temp.getBasRoute() == null ? "" : temp.getBasRoute().getName());
         m.put("indirection", temp.getIndirection() == null ? "" : temp.getIndirection());
         m.put("outdirection", temp.getOutdirection() == null ? "" : temp.getOutdirection());
         m.put("crossid", temp.getBasCross() == null ? "" : temp.getBasCross().getCrossid());
         m.put("routeid", temp.getBasRoute() == null ? "" : temp.getBasRoute().getRouteid());
         al.add(m);
       }
       map.put("rows", al);
       map.put("total", Integer.valueOf(mdl.getBasRoadcrossroutes().size()));
     }
     this.resultObj = new JSONObject(map);
     System.out.println(this.resultObj.toString());
     setResultObj(this.resultObj);
   }
   protected void LoadBusinessInAction() throws Exception {
     String id = GetParameter("id");
     this.basRoad = this.basRoadService.FindById(Integer.valueOf(id));
   }
 
   public String IsUnique() throws Exception
   {
     String sql = "select * from BAS_Road where ID <>? and name=? and isactive = '1' ";
     List params = new ArrayList();
     params.add(Integer.valueOf(this.basRoad.getId() == null ? 0 : this.basRoad == null ? 0 : this.basRoad.getId().intValue()));
     params.add(this.basRoad.getName());
 
     String unique = new CommonService().isunique(sql, params) ? "1" : "0";
     Map map = new HashMap();
     map.put("unique", unique);
 
     this.resultObj = new JSONObject(map);
     setResultObj(this.resultObj);
     return "ok";
   }
 }
