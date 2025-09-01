package com.smp.sysSet.action;

import com.opensymphony.xwork2.ModelDriven;
import com.smp.base.BaseAction;
import com.smp.sysSet.domain.Signal;
import com.smp.sysSet.domain.Signaldayplan;
import com.smp.sysSet.domain.Signaldayschedule;
import com.smp.sysSet.serviceImpl.BasHolidayService;
import com.smp.sysSet.serviceImpl.SignalHolidayscheduleService;
import com.smp.sysSet.serviceImpl.SignaldayplanService;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.servlet.http.HttpServletRequest;
import org.apache.struts2.ServletActionContext;
import org.apache.struts2.interceptor.ServletRequestAware;

// Replace net.sf.json imports with FastJSON imports
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;

public class SignalHolidayscheduleAction extends BaseAction
  implements ModelDriven<Signaldayschedule>, ServletRequestAware
{
  private static final long serialVersionUID = -2935007868903382201L;
  private HttpServletRequest request;
  private SignalHolidayscheduleService signalHolidayscheduleService = new SignalHolidayscheduleService();
  private Signaldayschedule signaldayschedule = new Signaldayschedule();
  private String jsonObjects;
  public List<Signaldayschedule> signaldayschedules;

  public Signaldayschedule getModel()
  {
    return this.signaldayschedule;
  }

  public Signaldayschedule getSignaldayschedule() {
    return this.signaldayschedule;
  }

  public void setSignaldayschedule(Signaldayschedule stagetable) {
    this.signaldayschedule = stagetable;
  }

  public String getJsonObjects()
  {
    return this.jsonObjects;
  }
  public void setJsonObjects(String jsonObjects) {
    this.jsonObjects = jsonObjects;
  }

  public List<Signaldayschedule> getSignaldayschedules()
  {
    return this.signaldayschedules;
  }
  public void setSignaldayschedules(List<Signaldayschedule> signaldayschedules) {
    this.signaldayschedules = signaldayschedules;
  }

  private void PrepareCommitData() throws Exception {
    String planid = null; String name = null; String year = null; String month = null; String day = null; String tomonth = null; String today = null; String toyear = null;
    System.out.println(getJsonObjects());
    //System.out.println("============JSONObject parse");
    try
    {
      // Replace JSONObject.fromObject with FastJSON parsing
      this.resultObj = JSON.parseObject(getJsonObjects());
    }
    catch(Exception e)
    {
      System.out.println(e.toString());
    }
    //System.out.println("============JSONObject parse ok");
    Map<String, Object> map = new HashMap<String, Object>();
    for (String key : resultObj.keySet()) {
      map.put(key, this.resultObj.get(key));
    }
    //System.out.println("============JSONObject Conv ok");
    //System.out.println(map.get("path"));

    // Replace JSONArray.fromObject with FastJSON parsing
    JSONArray array = JSON.parseArray(map.get("schedule").toString());
    int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
    int isholiday = 1;
    this.signaldayschedules = this.signalHolidayscheduleService.FindBySingalId(Integer.valueOf(id), isholiday == 1);
    List<Signaldayplan> signaldayplans = new SignaldayplanService().FindBySingalId(Integer.valueOf(id));
    
    for (int i = 0; i < this.signaldayschedules.size(); i++) {
      if(i>=array.size())break;
      // Using FastJSON's getJSONObject and getString methods
      planid = array.getJSONObject(i).getString("planid");
      if ((planid.length() > 0) && (!planid.equals("none"))) {
        System.out.println("============setSignaldayplan");
        Signaldayplan signaldayplan = new Signaldayplan();
        try
        {
          for (int j = 0; j < signaldayplans.size(); j++)
          {
            if (Integer.valueOf(planid).intValue() == ((Signaldayplan)signaldayplans.get(j)).getSchemeno().intValue()) 
            {
              signaldayplan = (Signaldayplan)signaldayplans.get(j);
              ((Signaldayschedule)this.signaldayschedules.get(i)).setSignaldayplan(signaldayplan);		
              break;
            }
          }
        }
        catch(Exception e)
        {		   
          System.out.println(e.toString());
        }
        //((Signaldayschedule)this.signaldayschedules.get(i)).setSignaldayplan(new SignaldayplanService().FindById(Integer.valueOf(planid)));
        System.out.println("============setSourcetype");
        ((Signaldayschedule)this.signaldayschedules.get(i)).setSourcetype(planid);System.out.println("============setSourcetype ok");
        
        // Using FastJSON's getJSONObject and getString methods
        JSONObject scheduleItem = array.getJSONObject(i);
        name = scheduleItem.getString("name");
        year = scheduleItem.getString("year");
        month = scheduleItem.getString("month");
        day = scheduleItem.getString("day");
        tomonth = scheduleItem.getString("tomonth");
        today = scheduleItem.getString("today");
        toyear = scheduleItem.getString("toyear");
        
        int bevalid=1;
        if (name.equals("none")==false)((Signaldayschedule)this.signaldayschedules.get(i)).setName(name);
        else ((Signaldayschedule)this.signaldayschedules.get(i)).setName("");
        if (year.equals("none")==false)((Signaldayschedule)this.signaldayschedules.get(i)).setYear(Integer.valueOf(year));
        else ((Signaldayschedule)this.signaldayschedules.get(i)).setYear(Integer.valueOf(0));
        if (month.equals("none")==false)((Signaldayschedule)this.signaldayschedules.get(i)).setMonth(Integer.valueOf(month));
        else {
          ((Signaldayschedule)this.signaldayschedules.get(i)).setMonth(Integer.valueOf(0));
          bevalid=0;
        }
        if (day.equals("none")==false)((Signaldayschedule)this.signaldayschedules.get(i)).setDay(Integer.valueOf(day));
        else {
          ((Signaldayschedule)this.signaldayschedules.get(i)).setDay(Integer.valueOf(0));
          bevalid=0;
        }
        if (toyear.equals("none")==false)((Signaldayschedule)this.signaldayschedules.get(i)).setToyear(Integer.valueOf(toyear));
        else ((Signaldayschedule)this.signaldayschedules.get(i)).setToyear(Integer.valueOf(0));
        if (tomonth.equals("none")==false)((Signaldayschedule)this.signaldayschedules.get(i)).setTomonth(Integer.valueOf(tomonth));
        else {
          ((Signaldayschedule)this.signaldayschedules.get(i)).setTomonth(Integer.valueOf(0));
          bevalid=0;
        }
        if (today.equals("none")==false)((Signaldayschedule)this.signaldayschedules.get(i)).setToday(Integer.valueOf(today));
        else {
          ((Signaldayschedule)this.signaldayschedules.get(i)).setToday(Integer.valueOf(0));
          bevalid=0;
        }
        if(bevalid==0)((Signaldayschedule)this.signaldayschedules.get(i)).setAvailable("0");
        else ((Signaldayschedule)this.signaldayschedules.get(i)).setAvailable("1");
      } 
      else {
        ((Signaldayschedule)this.signaldayschedules.get(i)).setName("-");
        ((Signaldayschedule)this.signaldayschedules.get(i)).setYear(Integer.valueOf(0));
        ((Signaldayschedule)this.signaldayschedules.get(i)).setMonth(Integer.valueOf(0));
        ((Signaldayschedule)this.signaldayschedules.get(i)).setDay(Integer.valueOf(0));
        ((Signaldayschedule)this.signaldayschedules.get(i)).setToyear(Integer.valueOf(0));
        ((Signaldayschedule)this.signaldayschedules.get(i)).setTomonth(Integer.valueOf(0));
        ((Signaldayschedule)this.signaldayschedules.get(i)).setToday(Integer.valueOf(0));
        ((Signaldayschedule)this.signaldayschedules.get(i)).setSignaldayplan(null);
        ((Signaldayschedule)this.signaldayschedules.get(i)).setAvailable("0");
      }
    }
  }

  protected void ListpageInAction()
    throws Exception
  {
  }

  protected void AddpageInAction() throws Exception
  {
  }

  protected void EditpageInAction() throws Exception
  {
  }

  protected void AddInAction() throws Exception
  {
    PrepareCommitData();
    this.signalHolidayscheduleService.Update(this.signaldayschedules);
  }

  protected void UpdateInAction() throws Exception {
    try{
      PrepareCommitData();
      System.out.println("============PrepareCommitData ok");
      this.signalHolidayscheduleService.Update(this.signaldayschedules);
      System.out.println("============Update ok");
      //LoadJsonListInAction();
      Map<String, Object> map = new HashMap<String, Object>();
      map.put("success", "ok");
  
      // Replace JSONObject.fromObject with FastJSON conversion
      this.resultObj = (JSONObject) JSON.toJSON(map);
      setResultObj(this.resultObj);
    }
    catch(Exception e)
    {
      System.out.println(e.toString());
    }
  }

  protected void DelInAction() throws Exception
  {
  }

  protected void LoadInAction() throws Exception
  {
    SignaldayplanService signaldayplanService = new SignaldayplanService();
    int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
    int isholiday = 1;
    List<Signaldayschedule> arrlist = this.signalHolidayscheduleService.FindBySingalId(Integer.valueOf(id), isholiday == 1);
    this.request.setAttribute("holidayList", arrlist);
    List<Signaldayplan> planlist = signaldayplanService.findByPSignalAndAvailable(Integer.valueOf(id));
    this.request.setAttribute("dayPlanList", planlist);
    BasHolidayService basHolidayService = new BasHolidayService();
    List basholidayList = basHolidayService.FindAll();
    this.request.setAttribute("basHolidayList", basholidayList);
  }

  protected void LoadJsonListInAction() throws Exception
  {
    int id = Integer.valueOf(GetParameter("SIGID")).intValue();
    int isholiday = 1;

    try
    {
      List<Signaldayschedule> arrlist = this.signalHolidayscheduleService.FindBySingalId(Integer.valueOf(id), isholiday == 1);
      ArrayList<Object> al = new ArrayList<Object>();
      Map<String, Object> map = new HashMap<String, Object>();
      for (int i = 0; i < arrlist.size(); i++) {
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("itemid", Long.valueOf(((Signaldayschedule)arrlist.get(i)).getItemid()));
        m.put("signalcode", ((Signaldayschedule)arrlist.get(i)).getSignal().getCode()==null?"":((Signaldayschedule)arrlist.get(i)).getSignal().getCode());
        m.put("name", ((Signaldayschedule)arrlist.get(i)).getName() == null ? "" : ((Signaldayschedule)arrlist.get(i)).getName());
        if(((Signaldayschedule)arrlist.get(i)).getAvailable().equals("1")==false)
        {
          m.put("dayplanid", 0);
        }
        else
        {
          if(((Signaldayschedule)arrlist.get(i)).getSourcetype()==null)m.put("dayplanid", 0);
          else m.put("dayplanid", ((Signaldayschedule)arrlist.get(i)).getSourcetype().toString());
        }
        //m.put("dayplanid", ((Signaldayschedule)arrlist.get(i)).getSignaldayplan().getDayplanid()==null?0:((Signaldayschedule)arrlist.get(i)).getSignaldayplan().getDayplanid());
        m.put("type", ((Signaldayschedule)arrlist.get(i)).getType() == null ? "" : ((Signaldayschedule)arrlist.get(i)).getType());
        m.put("isAvailable", ((Signaldayschedule)arrlist.get(i)).getAvailable() == null ? "" : ((Signaldayschedule)arrlist.get(i)).getAvailable());
        m.put("year", ((Signaldayschedule)arrlist.get(i)).getYear() == null ? "" : ((Signaldayschedule)arrlist.get(i)).getYear());
        m.put("month", ((Signaldayschedule)arrlist.get(i)).getMonth() == null ? "" : ((Signaldayschedule)arrlist.get(i)).getMonth());
        m.put("day", ((Signaldayschedule)arrlist.get(i)).getDay() == null ? "" : ((Signaldayschedule)arrlist.get(i)).getDay());
        m.put("tomonth", ((Signaldayschedule)arrlist.get(i)).getTomonth() == null ? "" : ((Signaldayschedule)arrlist.get(i)).getTomonth());
        m.put("today", ((Signaldayschedule)arrlist.get(i)).getToday() == null ? "" : ((Signaldayschedule)arrlist.get(i)).getToday());
        m.put("toyear", ((Signaldayschedule)arrlist.get(i)).getToyear() == null ? "" : ((Signaldayschedule)arrlist.get(i)).getToyear());
        m.put("writetcode", ((Signaldayschedule)arrlist.get(i)).getWritetcode() == null ? "" : ((Signaldayschedule)arrlist.get(i)).getWritetcode());
        al.add(m);
      }
      map.put("success", "ok");
      map.put("total", Integer.valueOf(arrlist.size()));
      map.put("rows", al);
  
      // Replace JSONObject.fromObject with FastJSON conversion
      this.resultObj = (JSONObject) JSON.toJSON(map);
      System.out.println(this.resultObj.toString());
      setResultObj(this.resultObj);
    }
    catch(Exception e)
    {
      System.out.println(e.toString());
    }
  }

  protected void LoadJsonInitInAction() throws Exception
  {
  }

  protected void LoadJsonBusinessInAction() throws Exception
  {
  }

  protected void LoadListInAction() throws Exception
  {
  }

  protected void LoadInitInAction() throws Exception
  {
  }

  protected void LoadBusinessInAction() throws Exception
  {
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

  public void setServletRequest(HttpServletRequest arg0)
  {
    this.request = arg0;
  }
}