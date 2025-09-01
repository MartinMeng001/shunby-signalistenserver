 package com.smp.sysSet.action;
 
 import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.opensymphony.xwork2.ModelDriven;
 import com.smp.base.BaseAction;
import com.smp.common.ApplicationContextFactory;
import com.smp.common.Common;
import com.smp.sysSet.dalImpl.CommonDAO;
import com.smp.sysSet.domain.BasSpecialperiod;
 import com.smp.sysSet.serviceImpl.BasSpecialPeriodService;
 import com.smp.sysSet.serviceImpl.CommonService;
 import java.io.PrintStream;
 import java.util.ArrayList;
 import java.util.HashMap;
 import java.util.List;
 import java.util.Map;
 import javax.servlet.http.HttpServletRequest;
 import org.apache.struts2.ServletActionContext;
 import org.apache.struts2.interceptor.ServletRequestAware;
 
 public class BasSpecialperiodAction extends BaseAction
   implements ModelDriven<BasSpecialperiod>, ServletRequestAware
 {
   private static final long serialVersionUID = -2935007868903382201L;
   private BasSpecialPeriodService basSpeialService = new BasSpecialPeriodService();
   private BasSpecialperiod basSpeial = new BasSpecialperiod();
 
   public BasSpecialperiod getBasSpeial() { return this.basSpeial; }
 
   public void setBasSpeial(BasSpecialperiod basSpeial) {
     this.basSpeial = basSpeial;
   }
 
   public BasSpecialperiod getModel() {
     return this.basSpeial;
   }
 
   protected void ListpageInAction() throws Exception
   {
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
 
   protected void AddInAction() throws Exception {
     this.basSpeialService.Insert(this.basSpeial);
   }
 
   protected void UpdateInAction() throws Exception
   {
     this.basSpeialService.Update(this.basSpeial);
   }
 
   protected void DelInAction() throws Exception
   {
     int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("id")).intValue();
     this.basSpeial = this.basSpeialService.FindById(Integer.valueOf(id));
     this.basSpeial.setIsactive("0");
     this.basSpeialService.Update(this.basSpeial);
   }
 
   protected void LoadInAction() throws Exception {
     this.basSpeialService.FindAll();
   }
 
   protected void LoadJsonListInAction() throws Exception {
	    List<BasSpecialperiod> arrlist = this.basSpeialService.FindAll();
	    JSONArray al = new JSONArray();

	    for (BasSpecialperiod period : arrlist) {
	        JSONObject m = new JSONObject();
	        m.put("specialperiodid", period.getSpecialperiodid());
	        m.put("specialperiodtitle", period.getSpecialperiodtitle());
	        m.put("year", period.getYear() == null ? "" : period.getYear().toString());
	        m.put("month", period.getMonth() == null ? "" : period.getMonth().toString());
	        m.put("day", period.getDay() == null ? "" : period.getDay().toString());
	        m.put("timefrom", period.getStarthour() + ":" + period.getStartminute() + ":" + period.getStartsecond());
	        m.put("timeto", period.getEndhour() + ":" + period.getEndminute() + ":" + period.getEndsecond());
	        m.put("isactive", period.getIsactive());
	        al.add(m);
	    }

	    JSONObject map = new JSONObject();
	    map.put("total", arrlist.size());
	    map.put("rows", al);

	    this.resultObj = map;
	    System.out.println(this.resultObj.toJSONString());
	    setResultObj(this.resultObj);
	}
 

   
   protected void LoadInitInAction() throws Exception
   {
   }
 
   public String IsUnique() throws Exception
   {
     String sql = "select * from BAS_SpecialPeriod where Specialperiodid <>? and SpecialPeriodTitle=? and isactive = '1' ";
     List params = new ArrayList();
     params.add(Integer.valueOf(this.basSpeial.getSpecialperiodid() == null ? 0 : this.basSpeial == null ? 0 : this.basSpeial.getSpecialperiodid().intValue()));
     params.add(this.basSpeial.getSpecialperiodtitle());
 
     String unique = new CommonService().isunique(sql, params) ? "1" : "0";
     Map map = new HashMap();
     map.put("unique", unique);
 
     this.resultObj = new JSONObject(map);
     setResultObj(this.resultObj);
     return "ok";
   }
 
   protected void LoadBusinessInAction() throws Exception {
     String id = GetParameter("id");
     this.basSpeial = this.basSpeialService.FindById(Integer.valueOf(id));
   }
 
   public void setServletRequest(HttpServletRequest arg0) {
     this.request = arg0;
   }
 }

