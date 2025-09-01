package com.smp.sysSet.action;
 
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.opensymphony.xwork2.ModelDriven;
import com.smp.base.BaseAction;
import com.smp.sysSet.domain.Signalperiodschedule;
import com.smp.sysSet.domain.Signalscheme;
import com.smp.sysSet.serviceImpl.BasSpecialPeriodService;
import com.smp.sysSet.serviceImpl.SignaldayplanService;
import com.smp.sysSet.serviceImpl.SignalperiodscheduleService;
import com.smp.sysSet.serviceImpl.SignalschemeService;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.servlet.http.HttpServletRequest;
import org.apache.struts2.ServletActionContext;
import org.apache.struts2.interceptor.ServletRequestAware;
 
public class SignalperiodscheduleAction extends BaseAction
  implements ModelDriven<Signalperiodschedule>, ServletRequestAware
{
  private static final long serialVersionUID = -2935007868903382201L;
  private SignalperiodscheduleService SignalperiodscheduleService = new SignalperiodscheduleService();
  private Signalperiodschedule signalperiodschedule = new Signalperiodschedule();
  public List<Signalperiodschedule> signalperiodschedules;

  public Signalperiodschedule getModel()
  {
    return this.signalperiodschedule;
  }

  public Signalperiodschedule getSignalperiodschedule() {
    return this.signalperiodschedule;
  }

  public void setSignalperiodschedule(Signalperiodschedule stagetable) {
    this.signalperiodschedule = stagetable;
  }

  public List<Signalperiodschedule> getSignalperiodschedules()
  {
    return this.signalperiodschedules;
  }

  public void setSignalperiodschedules(List<Signalperiodschedule> signalperiodschedules)
  {
    this.signalperiodschedules = signalperiodschedules;
  }

  protected void ListpageInAction()
    throws Exception
  {
  }

  protected void AddpageInAction()
    throws Exception
  {
  }

  protected void EditpageInAction()
    throws Exception
  {
  }

  public void PrepareCommitData() throws Exception
  {
    try
    {
      System.out.println(getJsonObjects());
      this.resultObj = JSON.parseObject(getJsonObjects().toString());
      Map<String, Object> map = new HashMap<String, Object>();
      for (String key : this.resultObj.keySet()) {
        map.put(key, this.resultObj.get(key));
      }
      //System.out.println(map.get("path"));
 
      JSONArray array = JSON.parseArray(map.get("schedule").toString());
 
      int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
 
      this.signalperiodschedules = this.SignalperiodscheduleService.FindBySingalId(Integer.valueOf(id));
      for (int i = 0; i < this.signalperiodschedules.size(); i++) {
        if(i>=array.size()) break;
        //String available = ((JSONObject)array.get(i)).getString("available");
        JSONObject jsonObj = array.getJSONObject(i);
        if (!jsonObj.getString("schemeid").equals("none")) {//if (available.equals("1"))
          if (jsonObj.getString("schemeid").equals("none"))
            ((Signalperiodschedule)this.signalperiodschedules.get(i)).setSignalscheme(null);
          else {
            ((Signalperiodschedule)this.signalperiodschedules.get(i)).setSignalscheme(new SignalschemeService().FindById(Integer.valueOf(jsonObj.getIntValue("schemeid"))));
          }

          ((Signalperiodschedule)this.signalperiodschedules.get(i)).setName(jsonObj.getString("name"));
          ((Signalperiodschedule)this.signalperiodschedules.get(i)).setAvailable("1");
 
          ((Signalperiodschedule)this.signalperiodschedules.get(i)).setYear(Integer.valueOf(jsonObj.getString("startyear")));
          ((Signalperiodschedule)this.signalperiodschedules.get(i)).setMonth(Integer.valueOf(jsonObj.getString("startmonth")));
          ((Signalperiodschedule)this.signalperiodschedules.get(i)).setDay(Integer.valueOf(jsonObj.getString("startday")));
          ((Signalperiodschedule)this.signalperiodschedules.get(i)).setStarthour(Integer.valueOf(jsonObj.getString("starthour")));
          ((Signalperiodschedule)this.signalperiodschedules.get(i)).setStartminute(Integer.valueOf(jsonObj.getString("startminute")));
          ((Signalperiodschedule)this.signalperiodschedules.get(i)).setStartsecond(Integer.valueOf(jsonObj.getString("schemenum")));
 
          ((Signalperiodschedule)this.signalperiodschedules.get(i)).setEndyear(Integer.valueOf(jsonObj.getString("endyear")));
          ((Signalperiodschedule)this.signalperiodschedules.get(i)).setEndmonth(Integer.valueOf(jsonObj.getString("endmonth")));
          ((Signalperiodschedule)this.signalperiodschedules.get(i)).setEndday(Integer.valueOf(jsonObj.getString("endday")));
          ((Signalperiodschedule)this.signalperiodschedules.get(i)).setEndhour(Integer.valueOf(jsonObj.getString("endhour")));
          ((Signalperiodschedule)this.signalperiodschedules.get(i)).setEndminute(Integer.valueOf(jsonObj.getString("endminute")));
          ((Signalperiodschedule)this.signalperiodschedules.get(i)).setEndsecond(Integer.valueOf(jsonObj.getString("schemetype")));
 
          if (((Signalperiodschedule)this.signalperiodschedules.get(i)).getAvailable().equals("0")) {
            ((Signalperiodschedule)this.signalperiodschedules.get(i)).setHaswrite("2");
            ((Signalperiodschedule)this.signalperiodschedules.get(i)).setSchemeno(Integer.valueOf(0));
          } else if ((((Signalperiodschedule)this.signalperiodschedules.get(i)).getSchemeno() != null) && 
            (((Signalperiodschedule)this.signalperiodschedules.get(i)).getSchemeno().intValue() > 0)) {
            ((Signalperiodschedule)this.signalperiodschedules.get(i)).setHaswrite("1");
          } else {
            ((Signalperiodschedule)this.signalperiodschedules.get(i)).setHaswrite("0");
          }
        } else {
          ((Signalperiodschedule)this.signalperiodschedules.get(i)).setSignalscheme(null);
          ((Signalperiodschedule)this.signalperiodschedules.get(i)).setName(new Integer(i + 1).toString());
          ((Signalperiodschedule)this.signalperiodschedules.get(i)).setAvailable("0");
 
          ((Signalperiodschedule)this.signalperiodschedules.get(i)).setYear(null);
          ((Signalperiodschedule)this.signalperiodschedules.get(i)).setMonth(null);
          ((Signalperiodschedule)this.signalperiodschedules.get(i)).setDay(null);
          ((Signalperiodschedule)this.signalperiodschedules.get(i)).setStarthour(null);
          ((Signalperiodschedule)this.signalperiodschedules.get(i)).setStartminute(null);
          ((Signalperiodschedule)this.signalperiodschedules.get(i)).setStartsecond(null);
 
          ((Signalperiodschedule)this.signalperiodschedules.get(i)).setEndyear(null);
          ((Signalperiodschedule)this.signalperiodschedules.get(i)).setEndmonth(null);
          ((Signalperiodschedule)this.signalperiodschedules.get(i)).setEndday(null);
          ((Signalperiodschedule)this.signalperiodschedules.get(i)).setEndhour(null);
          ((Signalperiodschedule)this.signalperiodschedules.get(i)).setEndminute(null);
          ((Signalperiodschedule)this.signalperiodschedules.get(i)).setEndsecond(null);
          ((Signalperiodschedule)this.signalperiodschedules.get(i)).setSchemeno(Integer.valueOf(0));
          ((Signalperiodschedule)this.signalperiodschedules.get(i)).setHaswrite("0");
        }
      }
    }
    catch(Exception e)
    {
      System.out.println(e.toString());
    }
  }

  protected void AddInAction() throws Exception
  {
    PrepareCommitData();
    this.SignalperiodscheduleService.Update(this.signalperiodschedules);
  }

  protected void UpdateInAction() throws Exception
  {
    PrepareCommitData();
    this.SignalperiodscheduleService.Update(this.signalperiodschedules);
    Map<String, Object> map = new HashMap<String, Object>();
    map.put("success", "ok");

    this.resultObj = JSON.parseObject(JSON.toJSONString(map));
    setResultObj(this.resultObj);
  }
  
  public String UpdatePhaseCode() throws Exception {
    int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
    this.SignalperiodscheduleService.updatePhaseCode(Integer.valueOf(id));
    return this.UPDATEMESSAGE;
  }

  protected void DelInAction() throws Exception
  {
  }

  protected void LoadInAction() throws Exception
  {
    SignaldayplanService signaldayplanService = new SignaldayplanService();
    int id = Integer.valueOf(ServletActionContext.getRequest()
      .getParameter("SIGID")).intValue();

    this.signalperiodschedules = this.SignalperiodscheduleService.FindBySingalId(Integer.valueOf(id));

    this.request.setAttribute("signalperiodschedules", this.signalperiodschedules);

    List planlist = signaldayplanService.FindBySingalId(Integer.valueOf(id));

    this.request.setAttribute("dayPlanList", planlist);

    List specialperiodlist = new BasSpecialPeriodService().FindAll();

    this.request.setAttribute("specialperiodlist", specialperiodlist);
  }

  protected void LoadJsonListInAction()
    throws Exception
  {
    int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
    List<Signalperiodschedule> arrlist = this.SignalperiodscheduleService.FindBySingalId(Integer.valueOf(id));

    ArrayList<Object> al = new ArrayList<Object>();
    Map<String, Object> map = new HashMap<String, Object>();
    for (int i = 0; i < arrlist.size(); i++) {
      Map<String, Object> m = new HashMap<String, Object>();
      m.put("itemid", Long.valueOf(((Signalperiodschedule)arrlist.get(i)).getItemid()));
      m.put("name", ((Signalperiodschedule)arrlist.get(i)).getName());

      m.put("schemename", ((Signalperiodschedule)arrlist.get(i)).getSignalscheme() == null ? "" : ((Signalperiodschedule)arrlist.get(i)).getSignalscheme().getName());
      m.put("controlmode", ((Signalperiodschedule)arrlist.get(i)).getSignalscheme() == null ? "" : ((Signalperiodschedule)arrlist.get(i)).getSignalscheme().getControlmode());
      m.put("schemeid", ((Signalperiodschedule)arrlist.get(i)).getSignalscheme() == null ? "" : ((Signalperiodschedule)arrlist.get(i)).getSignalscheme().getSchemeid());

      m.put("startyear", ((Signalperiodschedule)arrlist.get(i)).getYear() == null ? "" : ((Signalperiodschedule)arrlist.get(i)).getYear());
      m.put("startmonth", ((Signalperiodschedule)arrlist.get(i)).getMonth() == null ? "" : ((Signalperiodschedule)arrlist.get(i)).getMonth());
      m.put("startday", ((Signalperiodschedule)arrlist.get(i)).getDay() == null ? "" : ((Signalperiodschedule)arrlist.get(i)).getDay());
      m.put("starthour", ((Signalperiodschedule)arrlist.get(i)).getStarthour() == null ? "" : ((Signalperiodschedule)arrlist.get(i)).getStarthour());
      m.put("startminute", ((Signalperiodschedule)arrlist.get(i)).getStartminute() == null ? "" : ((Signalperiodschedule)arrlist.get(i)).getStartminute());
      m.put("startsecond", ((Signalperiodschedule)arrlist.get(i)).getStartsecond() == null ? "" : ((Signalperiodschedule)arrlist.get(i)).getStartsecond());

      m.put("endyear", ((Signalperiodschedule)arrlist.get(i)).getEndyear() == null ? "" : ((Signalperiodschedule)arrlist.get(i)).getEndyear());
      m.put("endmonth", ((Signalperiodschedule)arrlist.get(i)).getEndmonth() == null ? "" : ((Signalperiodschedule)arrlist.get(i)).getEndmonth());
      m.put("endday", ((Signalperiodschedule)arrlist.get(i)).getEndday() == null ? "" : ((Signalperiodschedule)arrlist.get(i)).getEndday());
      m.put("endhour", ((Signalperiodschedule)arrlist.get(i)).getEndhour() == null ? "" : ((Signalperiodschedule)arrlist.get(i)).getEndhour());
      m.put("endminute", ((Signalperiodschedule)arrlist.get(i)).getEndminute() == null ? "" : ((Signalperiodschedule)arrlist.get(i)).getEndminute());
      m.put("endsecond", ((Signalperiodschedule)arrlist.get(i)).getEndsecond() == null ? "" : ((Signalperiodschedule)arrlist.get(i)).getEndsecond());
      //m.put("schemeno", ((Signalperiodschedule)arrlist.get(i)).getSchemeno().toString());
      m.put("available", ((Signalperiodschedule)arrlist.get(i)).getAvailable());

      al.add(m);
    }
    map.put("total", Integer.valueOf(arrlist.size()));
    map.put("rows", al);
    map.put("success", "ok");

    this.resultObj = JSON.parseObject(JSON.toJSONString(map));
    System.out.println(this.resultObj.toString());
    setResultObj(this.resultObj);
  }

  protected void LoadJsonInitInAction()
    throws Exception
  {
  }

  protected void LoadJsonBusinessInAction()
    throws Exception
  {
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