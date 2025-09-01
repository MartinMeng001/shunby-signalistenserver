package com.smp.sysSet.action;
 
import com.opensymphony.xwork2.ModelDriven;
import com.smp.base.BaseAction;
import com.smp.sysSet.domain.Signal;
import com.smp.sysSet.domain.Signaldayplan;
import com.smp.sysSet.domain.Signaldayschedule;
import com.smp.sysSet.serviceImpl.SignalWeekscheduleService;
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

// Import FastJSON instead of net.sf.json
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
 
public class SignalWeekscheduleAction extends BaseAction
  implements ModelDriven<Signaldayschedule>, ServletRequestAware
{
  private static final long serialVersionUID = -2935007868903382201L;
  private SignalWeekscheduleService signalWeekscheduleService = new SignalWeekscheduleService();
  private Signaldayschedule signaldayschedule = new Signaldayschedule();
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

  public List<Signaldayschedule> getSignaldayschedules()
  {
    return this.signaldayschedules;
  }

  public void setSignaldayschedules(List<Signaldayschedule> signaldayschedules) {
    this.signaldayschedules = signaldayschedules;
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

  public void PrepareCommitData() throws Exception
  {
    String planid = null;
    System.out.println(getJsonObjects());
    
    // Parse JSON using FastJSON
    this.resultObj = JSON.parseObject(getJsonObjects().toString());
    
    Map<String, Object> map = new HashMap<String, Object>();
    for (String key : resultObj.keySet()) {
      map.put(key, this.resultObj.get(key));
    }
    
    // Parse JSONArray using FastJSON
    JSONArray array = JSON.parseArray(map.get("schedule").toString());

    int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
    this.signaldayschedules = this.signalWeekscheduleService.FindBySingalId(Integer.valueOf(id));
    List<Signaldayplan> signaldayplans = new SignaldayplanService().FindBySingalId(Integer.valueOf(id)); 
    System.out.println(this.signaldayschedules.size());
    for (int i = 0; i < this.signaldayschedules.size(); i++) {
      planid = array.getJSONObject(i).getString("planid");

      if ((planid.length() > 0) && (!planid.equals("none"))) {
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
        System.out.println("============setSourcetype");
        ((Signaldayschedule)this.signaldayschedules.get(i)).setSourcetype(planid);
        System.out.println("============setSourcetype ok");
        ((Signaldayschedule)this.signaldayschedules.get(i)).setAvailable("1");
      } else {
        ((Signaldayschedule)this.signaldayschedules.get(i)).setSignaldayplan(null);
        ((Signaldayschedule)this.signaldayschedules.get(i)).setAvailable("0");
      }
    }
  }

  protected void AddInAction() throws Exception
  {
    PrepareCommitData();
    this.signalWeekscheduleService.Update(this.signaldayschedules);
  }

  protected void UpdateInAction() throws Exception
  {
    PrepareCommitData();
    this.signalWeekscheduleService.Update(this.signaldayschedules);
    Map<String, Object> map = new HashMap<String, Object>();
    map.put("success", "ok");

    // Convert to JSONObject using FastJSON
    this.resultObj = (JSONObject) JSON.toJSON(map);
    setResultObj(this.resultObj);
  }
  
  public String UpdatePhaseCode() throws Exception {
    int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
    this.signalWeekscheduleService.updatePhaseCode(Integer.valueOf(id));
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

    List arrlist = this.signalWeekscheduleService
      .FindBySingalId(Integer.valueOf(id));
    this.request.setAttribute("weekList", arrlist);
    List planlist = signaldayplanService.findByPSignalAndAvailable(Integer.valueOf(id));
    this.request.setAttribute("dayPlanList", planlist);
  }

  protected void LoadJsonListInAction()
    throws Exception
  {
    int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
    List<Signaldayschedule> arrlist = this.signalWeekscheduleService.FindBySingalId(Integer.valueOf(id));
    ArrayList<Object> al = new ArrayList<Object>();
    Map<String, Object> map = new HashMap<String, Object>();
    for (int i = 0; i < arrlist.size(); i++) {
      Map<String, Object> m = new HashMap<String, Object>();
      m.put("itemid", Long.valueOf(((Signaldayschedule)arrlist.get(i)).getItemid()));
      m.put("signalcode", ((Signaldayschedule)arrlist.get(i)).getSignal().getCode()==null?"":((Signaldayschedule)arrlist.get(i)).getSignal().getCode());
      m.put("dayplanid", ((Signaldayschedule)arrlist.get(i)).getSourcetype());
      m.put("name", ((Signaldayschedule)arrlist.get(i)).getName());
      m.put("type", ((Signaldayschedule)arrlist.get(i)).getType() == null ? "" : ((Signaldayschedule)arrlist.get(i)).getType());
      m.put("isAvailable", ((Signaldayschedule)arrlist.get(i)).getAvailable());
      m.put("dayweek", ((Signaldayschedule)arrlist.get(i)).getDayweek() == null ? "" : ((Signaldayschedule)arrlist.get(i)).getDayweek());
      m.put("writetcode", ((Signaldayschedule)arrlist.get(i)).getWritetcode() == null ? "" : ((Signaldayschedule)arrlist.get(i)).getWritetcode());
      al.add(m);
    }
    map.put("success", "ok");
    map.put("total", Integer.valueOf(arrlist.size()));
    map.put("rows", al);

    // Convert to JSONObject using FastJSON
    this.resultObj = (JSONObject) JSON.toJSON(map);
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