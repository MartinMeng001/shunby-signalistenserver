package com.smp.sysSet.action;
 
 import com.alibaba.fastjson.JSONObject;
import com.smp.base.BaseAction;
 import com.smp.sysSet.serviceImpl.AnalysisService;
 import com.smp.sysSet.serviceImpl.CommonService;
 import java.io.PrintStream;
 import java.util.ArrayList;
 import java.util.HashMap;
 import java.util.List;
 import java.util.Map;
 import javax.servlet.http.HttpServletRequest;
 import org.apache.struts2.interceptor.ServletRequestAware;
 
 public class AnalysisAction extends BaseAction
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
 
   public String Analysis()
     throws Exception
   {
     this.resultObj = JSONObject.parseObject(getJsonObjects());
 
     String type = this.resultObj.getString("type");
     String typeid = this.resultObj.getString("typeid");
     String grouptype = this.resultObj.getString("grouptype");
     String fromdate = this.resultObj.getString("fromdate");
     String todate = this.resultObj.getString("todate");
     String disfromdate = this.resultObj.getString("disfromdate");
     String distodate = this.resultObj.getString("distodate");
 
     String sql = "";
     if (type.equals("1"))
       sql = " select sigid,crossid from signal where isactive='1' and crossid=? ";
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
 
     fromdate = fromdate + " 00:00:00";
     todate = todate + " 23:59:59";
     if(!disfromdate.equals("")){
        disfromdate = disfromdate + " 00:00:00";
     }
     if(!distodate.equals("")){
      distodate = distodate + " 23:59:59";
     }
     List queryresult = new AnalysisService().analysis(sigids, grouptype, fromdate, todate, disfromdate, distodate);
 
     Map map = new HashMap();
     ArrayList<Object> al = new ArrayList<>();
     if (queryresult.size() > 0) {
       if ("1".equals(grouptype))
         for (int i = 0; i < queryresult.size(); i += 100) {
           Map m = new HashMap();
           String speedlist = "";
           String periodlist = "";
           for (int j = i; j < i + 100; j++) {
             if (j < queryresult.size()) {
               Map m2 = (Map)queryresult.get(j);
               if ((m2.get("sum_flow") != null) && (m2.get("avg_flow") != null) && 
                 (!"".equals(m2.get("sum_flow").toString().trim())) && (!"".equals(m2.get("avg_flow").toString().trim()))) {
                 if (periodlist.equals("")) {
                   speedlist = m2.get("sum_flow").toString();
                   periodlist = m2.get("time") == null ? "" : m2.get("time").toString();
                 } else {
                   speedlist = speedlist + "," + m2.get("sum_flow").toString();
                   periodlist = periodlist + "," + m2.get("time").toString();
                 }
               }
             }
           }
           if ((!"".endsWith(speedlist)) && (!"".endsWith(periodlist)))
           {
             m.put("avgspeed", speedlist);
             m.put("period", periodlist);
             al.add(m);
           }
         }
       else for (int i = 0; i < queryresult.size(); i += 100) {
           Map m = new HashMap();
           String speedlist = "";
           String periodlist = "";
           for (int j = i; j < i + 100; j++) {
             if (j < queryresult.size()) {
               Map m2 = (Map)queryresult.get(j);
               if ((m2.get("sum_flow") != null) && (m2.get("avg_flow") != null) && 
                 (!"".equals(m2.get("sum_flow").toString().trim())) && (!"".equals(m2.get("avg_flow").toString().trim()))) {
                 if (periodlist.equals("")) {
                   speedlist = m2.get("avg_flow").toString();
                   periodlist = m2.get("time") == null ? "" : m2.get("time").toString();
                 } else {
                   speedlist = speedlist + "," + m2.get("avg_flow").toString();
                   periodlist = periodlist + "," + m2.get("time").toString();
                 }
               }
               else System.out.println("平均或者周出现一次空值");
             }
           }
 
           if ((!"".endsWith(speedlist)) && (!"".endsWith(periodlist)))
           {
             m.put("avgspeed", speedlist);
             m.put("period", periodlist);
             al.add(m);
           }
         }
     }
 
     map.put("rows", al);
 
     this.resultObj = new JSONObject(map);
     setResultObj(this.resultObj);
 
     return "analysis";
   }
 
   public void setServletRequest(HttpServletRequest arg0)
   {
     this.request = arg0;
   }
 }
