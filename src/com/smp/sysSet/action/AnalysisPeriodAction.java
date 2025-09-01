 package com.smp.sysSet.action;
 
 import com.alibaba.fastjson.JSONObject;
import com.smp.base.BaseAction;
 import com.smp.sysSet.domain.BasCross;
 import com.smp.sysSet.domain.BasRegion;
 import com.smp.sysSet.domain.BasRoad;
 import com.smp.sysSet.domain.Coordinationline;
 import com.smp.sysSet.domain.Coorregion;
 import com.smp.sysSet.serviceImpl.AnalysisService;
 import com.smp.sysSet.serviceImpl.BasCrossService;
 import com.smp.sysSet.serviceImpl.BasRegionService;
 import com.smp.sysSet.serviceImpl.BasRoadService;
 import com.smp.sysSet.serviceImpl.CommonService;
 import com.smp.sysSet.serviceImpl.CoordinationLineService;
 import com.smp.sysSet.serviceImpl.CoorregionService;
 import java.io.PrintStream;
 import java.util.ArrayList;
 import java.util.Collections;
 import java.util.Date;
 import java.util.HashMap;
 import java.util.List;
 import java.util.Map;
 import javax.servlet.http.HttpServletRequest;

import org.apache.struts2.ServletActionContext;
import org.apache.struts2.interceptor.ServletRequestAware;
 
 public class AnalysisPeriodAction extends BaseAction
   implements ServletRequestAware
 {
   private static final long serialVersionUID = -2935007868903382201L;
 
   protected void ListpageInAction()
     throws Exception
   {
   }
 
   protected void AddpageInAction()
     throws Exception
   {
   }
 
   public String GetAnalysisObject()
     throws Exception
   {
     this.resultObj = JSONObject.parseObject(getJsonObjects());
 
     String type = this.resultObj.getString("type");
 
     ArrayList<Map> al = new ArrayList<Map>();
     Map<String, Object> map = new HashMap<String, Object>();
     Integer size = Integer.valueOf(0);
     if (type.toString().equals("1")) {
       //List arrlist = new BasCrossService().findAll();
    	 String sql = "select distinct a.crossid, a.name, a.code, a.shape, a.longtitude,a.latitude,a.length,b.isown, a.ip, b.sigid, b.code, b.mac, b.ip as signalip from bas_cross a join signal b on a.crossid = b.crossid, pub_user u where a.isactive = 1 and b.isactive = 1 order by a.name";
		List<Object> arrlist = new CommonService().execSQLQuery(sql, null);       
       size = Integer.valueOf(arrlist.size());
       for (int i = 0; i < arrlist.size(); i++) {
         
         //m.put("itemid", ((BasCross)arrlist.get(i)).getCrossid());
         //m.put("name", ((BasCross)arrlist.get(i)).getName());
         Object[] obj = (Object[]) arrlist.get(i);
         if(obj[12]==null)continue;
         Map<String, Object> m = new HashMap<String, Object>();
         m.put("itemid", String.valueOf(obj[0]));
         m.put("name", String.valueOf(obj[1]));
         //m.put("id", String.valueOf(obj[9]));
         al.add(m);
       }
     }
     if (type.toString().equals("2")) {
       List<Coordinationline> arrlist = new CoordinationLineService().FindAll();
       size = Integer.valueOf(arrlist.size());
       for (int i = 0; i < arrlist.size(); i++) {
         Map<String, Object> m = new HashMap<String, Object>();
         m.put("itemid", ((Coordinationline)arrlist.get(i)).getCid());
         m.put("name", ((Coordinationline)arrlist.get(i)).getName());
         al.add(m);
       }
     }
     if (type.toString().equals("3")) {
       List<BasRoad> arrlist = new BasRoadService().FindAll();
       size = Integer.valueOf(arrlist.size());
       for (int i = 0; i < arrlist.size(); i++) {
         Map<String,Object> m = new HashMap<String, Object>();
         m.put("itemid", ((BasRoad)arrlist.get(i)).getId());
         m.put("name", ((BasRoad)arrlist.get(i)).getName());
         al.add(m);
       }
     }
     if (type.toString().equals("4")) {
       List<Coorregion> arrlist = new CoorregionService().FindAll();
       size = Integer.valueOf(arrlist.size());
       for (int i = 0; i < arrlist.size(); i++) {
         Map<String, Object> m = new HashMap<String, Object>();
         m.put("itemid", ((Coorregion)arrlist.get(i)).getRid());
         m.put("name", ((Coorregion)arrlist.get(i)).getName());
         al.add(m);
       }
     }
     if (type.toString().equals("5")) {
       List<BasRegion> arrlist = new BasRegionService().FindAll();
       size = Integer.valueOf(arrlist.size());
       for (int i = 0; i < arrlist.size(); i++) {
         Map<String, Object> m = new HashMap<String, Object>();
         m.put("itemid", ((BasRegion)arrlist.get(i)).getId());
         m.put("name", ((BasRegion)arrlist.get(i)).getName());
         al.add(m);
       }
     }
     if (type.toString().equals("6")) {
//       String sql = "select a.sigid, b.name  from Signal a join bas_cross b on a.crossid= b.crossid     where a.isactive = 1 order by b.name asc";
// 
//       List arrlist = new CommonService().execSQLQuery(sql, null);
//       size = Integer.valueOf(arrlist.size());
//       for (int i = 0; i < arrlist.size(); i++) {
//         Object[] obj = (Object[])arrlist.get(i);
//         Map m = new HashMap();
//         m.put("itemid", String.valueOf(obj[0]));
//         m.put("name", String.valueOf(obj[1]));
//         
//         al.add(m);
    	 String sql = "select distinct a.crossid, a.name, a.code, a.shape, a.longtitude,a.latitude,a.length,b.isown, a.ip, b.sigid, b.code, b.mac, b.ip as signalip from bas_cross a join signal b on a.crossid = b.crossid, pub_user u where a.isactive = 1 and b.isactive = 1 order by a.name";
 		List<Object> arrlist = new CommonService().execSQLQuery(sql, null);       
        size = Integer.valueOf(arrlist.size());
        for (int i = 0; i < arrlist.size(); i++) {
          
          //m.put("itemid", ((BasCross)arrlist.get(i)).getCrossid());
          //m.put("name", ((BasCross)arrlist.get(i)).getName());
          Object[] obj = (Object[]) arrlist.get(i);
          if(obj[12]==null)continue;
          Map<String, Object> m = new HashMap<String, Object>();
          m.put("itemid", String.valueOf(obj[0]));
          m.put("name", String.valueOf(obj[1]));
          //m.put("id", String.valueOf(obj[9]));
          al.add(m);
        }
     }
 
     map.put("total", size);
     //Collections.sort(al, new OrderByCrossName());
     Collections.sort(al, new OrderByCrossCode());
     map.put("rows", al);
     this.resultObj = new JSONObject(map);
     setResultObj(this.resultObj);
 
     return "analysisobject";
   }
 
   public String AnalysisPeriod() throws Exception
   {
     this.resultObj = JSONObject.parseObject(getJsonObjects());
 
     String type = this.resultObj.getString("type");
     String typeid = this.resultObj.getString("typeid");
     String grouptype = this.resultObj.getString("grouptype");
     String fromdate = this.resultObj.getString("fromdate");
     String todate = this.resultObj.getString("todate");
 
     Map map = new HashMap();
     ArrayList<Object> al = new ArrayList<>();
 
     String sql = "";
     if (type.equals("1"))
       sql = " select sigid ,crossid from signal where isactive='1' and crossid=? ";
     else if (type.equals("2")) {
       sql = " select c.sigid, c.ip from coordinationline a   join coordinationcorss b on a.cid=b.cid  join signal c on b.crossid=c.crossid and c.isactive='1' where a.isactive='1' and a.cid=? ";
     }
     else if (type.equals("3")) {
       sql = " select c.sigid, c.ip from bas_road a  join bas_roadcrossroute b on a.id=b.id join signal c on b.crossid=c.crossid and c.isactive='1'  where a.isactive='1' and a.id=? ";
     }
     else if (type.equals("4")) {
       sql = " select c.sigid, c.ip from coorregion a  join coordinationarea b on a.rid=b.rid join signal c on b.crossid=c.crossid and c.isactive='1' where a.isactive='1' and a.rid=? ";
     }
     else if (type.equals("5")) {
       sql = " select c.sigid, c.ip from bas_region a  join bas_regionandcross b on a.id=b.id join signal c on b.crossid=c.crossid and c.isactive='1' where a.isactive='1' and a.id=? ";
     }
 
     String sigids = "0";
     List<Object> params = new ArrayList<>();
     params.add(typeid);
     List siglist = new CommonService().execSQLQuery(sql, params);
 
     for (int i = 0; i < siglist.size(); i++) {
       Object[] obj = (Object[])siglist.get(i);
       sigids = sigids + "," + String.valueOf(obj[0]);
     }
 
     List queryresult = new AnalysisService().analysisperiod(sigids, grouptype, fromdate, todate);
 
     if (queryresult.size() > 0) {
       for (int i = 0; i < queryresult.size(); i++) {
         Map m = new HashMap();
         Map m2 = (Map)queryresult.get(i);
         Date pd = m2.get("fromdate") == null ? null : (Date)m2.get("fromdate");
         long ld = pd == null ? 0L : pd.getTime();
         float speedlist = m2.get("avg_flow") == null ? 0.0F : Float.parseFloat(m2.get("avg_flow").toString().trim());
         m.put("avgspeed", Float.valueOf(speedlist));
         m.put("period", Long.valueOf(ld));
         al.add(m);
       }
     }
 
     map.put("rows", al);
 
     this.resultObj = new JSONObject(map);
     setResultObj(this.resultObj);
     System.out.println(this.resultObj.toString());
     return "analysisperiod";
   }
 
   public void setServletRequest(HttpServletRequest arg0) {
     this.request = arg0;
   }
 }

