package com.smp.sysSet.action;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.opensymphony.xwork2.ModelDriven;
import com.smp.base.BaseAction;
import com.smp.common.Common;
import com.smp.common.ErrorInfo;
import com.smp.sysSet.domain.Signal;
import com.smp.sysSet.domain.Signaldayplan;
import com.smp.sysSet.domain.Signaldayplanperiod;
import com.smp.sysSet.domain.Signalscheme;
import com.smp.sysSet.serviceImpl.CommonService;
import com.smp.sysSet.serviceImpl.SignaldayplanService;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.servlet.http.HttpServletRequest;
import org.apache.struts2.ServletActionContext;
import org.apache.struts2.interceptor.ServletRequestAware;

public class SignaldayplanAction extends BaseAction
  implements ModelDriven<Signaldayplan>, ServletRequestAware
{
  private static final long serialVersionUID = -2935007868903382201L;
  private SignaldayplanService signaldayplanService = new SignaldayplanService();
  private Signaldayplan signaldayplan = new Signaldayplan();
  private String frontavailable;
  private String sdayplanid;
  private String dayplanname;

  public String getFrontavailable()
  {
    return this.frontavailable;
  }
  public void setFrontavailable(String frontavailable) {
    this.frontavailable = frontavailable;
  }
  public Signaldayplan getModel() {
    return this.signaldayplan;
  }
  public Signaldayplan getSignalscheme() {
    return this.signaldayplan;
  }

  public void setSignalscheme(Signaldayplan stagetable) {
    this.signaldayplan = stagetable;
  }

  public String getSdayplanid()
  {
    return this.sdayplanid;
  }
  public void setSdayplanid(String dayplanid) {
    this.sdayplanid = dayplanid;
  }

  public String getDayplanname()
  {
    return this.dayplanname;
  }
  public void setDayplanname(String dayplanname) {
    this.dayplanname = dayplanname;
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

  public void PrepareCommitData() throws Exception {
    this.resultObj = JSON.parseObject(getJsonObjects());
    Map<String, Object> map = new HashMap<>();
    for (String key : this.resultObj.keySet()) {
      map.put(key, this.resultObj.get(key));
    }

    this.signaldayplan = this.signaldayplanService.FindById(Integer.valueOf(getSdayplanid()));
    if (!this.signaldayplan.getAvailable().equals("1"))
      this.signaldayplan.setHaswrite("2");
    else {
      this.signaldayplan.setHaswrite("1");
    }
    this.signaldayplan.setName(getDayplanname());
    this.signaldayplan.setAvailable(getFrontavailable());

    JSONArray array = JSON.parseArray(map.get("periods").toString());
    Set<Signaldayplanperiod> signaldayplanperiods = new HashSet<>(array.size());
    for (int i = 0; i < array.size(); i++) {
      Signaldayplanperiod planperiod = new Signaldayplanperiod();

      Signalscheme signalscheme = new Signalscheme();
      signalscheme.setSchemeid(Integer.valueOf(array.getJSONObject(i).getIntValue("schemeid")));

      String period = array.getJSONObject(i).getString("period");
      if (!period.equals("")) {
        planperiod.setPeriod(Integer.valueOf(period));
      }
      planperiod.setStarthour(Integer.valueOf(array.getJSONObject(i).getIntValue("starthour")));
      planperiod.setStartminute(Integer.valueOf(array.getJSONObject(i).getIntValue("startminute")));
      planperiod.setStartsecond(Integer.valueOf(array.getJSONObject(i).getIntValue("startsecond")));
      planperiod.setEndhour(Integer.valueOf(array.getJSONObject(i).getIntValue("endhour")));
      planperiod.setEndminute(Integer.valueOf(array.getJSONObject(i).getIntValue("endminute")));
      planperiod.setEndsecond(Integer.valueOf(array.getJSONObject(i).getIntValue("endsecond")));
      planperiod.setControlmode(Integer.valueOf(array.getJSONObject(i).getIntValue("controlmode")));

      planperiod.setSignalscheme(signalscheme);
      planperiod.setSignaldayplan(this.signaldayplan);
      signaldayplanperiods.add(planperiod);
    }
    this.signaldayplan.setSignaldayplanperiods(signaldayplanperiods);
  }

  protected void AddInAction() throws Exception
  {
    this.signaldayplanService.Insert(this.signaldayplan);
  }

  protected void UpdateInAction() throws Exception {
    PrepareCommitData();
    String msg = this.signaldayplanService.Update(this.signaldayplan);
    Map<String, String> map = new HashMap<>();
    map.put("msg", msg);
    System.out.println(msg);
    Common.writeJson(map);
  }

  public String UpdatePhaseCode() throws Exception {
    int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
    this.signaldayplanService.updateSchemeNo(Integer.valueOf(id));
    return this.UPDATEMESSAGE;
  }

  protected void DelInAction() throws Exception
  {
    Signaldayplan model = this.signaldayplanService.FindById(this.signaldayplan.getDayplanid());
    model.setIsactive("0");
    this.signaldayplanService.Update(model);
    LoadJsonListInAction();
  }

  protected void LoadInAction() throws Exception
  {
  }

  public String LoadLastedDayPlan() throws Exception
  {
    int SIGID = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
    List<Object> params = new ArrayList<>();

    params.add(Integer.valueOf(SIGID));
    String newid = "0";
    String sql = "select sigid, min(dayplanid) as dayplanid from signaldayplan  where sigid =? and available = 0 and isactive = 1  group by sigid";

    List<Object[]> siglist = new CommonService().execSQLQuery(sql, params);
    for (int i = 0; i < siglist.size(); i++) {
      Object[] obj = siglist.get(i);
      newid = String.valueOf(obj[1]);
    }
    System.out.println(newid+"hhhhhhhhh");
    Map<String, String> map = new HashMap<>();
    map.put("newid", newid);

    this.resultObj = (JSONObject) JSON.toJSON(map);
    System.out.println(this.resultObj.toString());
    setResultObj(this.resultObj);

    return "ok";
  }

  public String LoadJsonListEx() throws Exception {
    int id = Integer.valueOf(GetParameter("SIGID")).intValue();
    List<Signaldayplan> arrlist = this.signaldayplanService.FindBySingalIdEx(Integer.valueOf(id));
    ArrayList<Map<String, Object>> al = new ArrayList<>();
    Map<String, Object> map = new HashMap<>();
    for (int i = 0; i < arrlist.size(); i++) {
      Map<String, Object> m = new HashMap<>();
      m.put("dayplanid", arrlist.get(i).getDayplanid());
      m.put("signalcode", arrlist.get(i).getSignal().getCode());
      m.put("name", arrlist.get(i).getName());
      m.put("writecode", arrlist.get(i).getWritecode() == null ? "" : arrlist.get(i).getWritecode());
      m.put("isAvailable", arrlist.get(i).getAvailable() == null ? "" : arrlist.get(i).getAvailable());
      al.add(m);
    }
    map.put("total", Integer.valueOf(arrlist.size()));
    map.put("rows", al);

    this.resultObj = (JSONObject) JSON.toJSON(map);
    System.out.println(this.resultObj.toString());
    setResultObj(this.resultObj);
    return this.JSONLOADLISTMESSAGE;
  }

  protected void LoadJsonListInAction() throws Exception
  {
    try
    {
      int id = Integer.valueOf(GetParameter("SIGID")).intValue();
      List<Signaldayplan> arrlist = this.signaldayplanService.FindBySingalId(Integer.valueOf(id));
      ArrayList<Object> al = new ArrayList<Object>();
      Map<String, Object> map = new HashMap<String, Object>();
      for (int i = 0; i < arrlist.size(); i++) {
        if (arrlist.get(i).getAvailable().equals("1")) {
          Map<String, Object> m = new HashMap<String, Object>();
          m.put("dayplanid", arrlist.get(i).getDayplanid());
          m.put("signalcode", arrlist.get(i).getSignal().getCode());
          m.put("name", arrlist.get(i).getName());
          m.put("writecode", arrlist.get(i).getWritecode() == null ? "" : arrlist.get(i).getWritecode());
          m.put("isAvailable", arrlist.get(i).getAvailable() == null ? "" : arrlist.get(i).getAvailable());
          al.add(m);
        }
      }
      map.put("total", Integer.valueOf(al.size()));
      map.put("rows", al);
  
      this.resultObj = (JSONObject) JSON.toJSON(map);
      System.out.println(this.resultObj.toString());
      setResultObj(this.resultObj);
    }
    catch(Exception e)
    {
      System.out.println(e.toString());
    }
  }

  protected void LoadJsonInitInAction()
    throws Exception
  {
  }

  protected void LoadJsonBusinessInAction() throws Exception
  {
    int id = Integer.valueOf(GetParameter("SIGNALPLANID")).intValue();
    Signaldayplan mdl = this.signaldayplanService.FindById(Integer.valueOf(id));
    ArrayList<Map<String, Object>> al = new ArrayList<>();
    Map<String, Object> map = new HashMap<>();
    map.put("dayplanid", mdl.getDayplanid());
    map.put("signalcode", mdl.getSignal().getCode());
    map.put("name", mdl.getName());
    map.put("writecode", mdl.getWritecode() == null ? "" : mdl.getWritecode());
    map.put("isAvailable", mdl.getAvailable() == null ? "" : mdl.getAvailable());
    map.put("signalid", mdl.getSignal().getSigid());
    Set<Signaldayplanperiod> signaldayplanperiods = mdl.getSignaldayplanperiods();
    if (signaldayplanperiods.size() != 0) {
      Iterator<Signaldayplanperiod> iterator = signaldayplanperiods.iterator();
      while (iterator.hasNext()) {
        Signaldayplanperiod temp = iterator.next();
        Map<String, Object> m = new HashMap<>();
        m.put("period", temp.getPeriod() == null ? "" : temp.getPeriod());
        m.put("starthour", temp.getStarthour() == null ? "" : temp.getStarthour());
        m.put("startminute", temp.getStartminute() == null ? "" : temp.getStartminute());
        m.put("startsecond", temp.getStartsecond() == null ? "" : temp.getStartsecond());
        m.put("endhour", temp.getEndhour() == null ? "" : temp.getEndhour());
        m.put("endminute", temp.getEndminute() == null ? "" : temp.getEndminute());
        m.put("endsecond", temp.getEndsecond() == null ? "" : temp.getEndsecond());
        m.put("schemeid", temp.getSignalscheme().getSchemeid() == null ? "" : temp.getSignalscheme().getSchemeid());
        m.put("schemeno", temp.getSignalscheme().getSchemeno() == null ? "" : temp.getSignalscheme().getSchemeno());
        m.put("schemename", temp.getSignalscheme().getName() == null ? "" : temp.getSignalscheme().getName());
        m.put("controlmode", temp.getControlmode() == null ? "" : temp.getControlmode());
        al.add(m);
      }
    }
    map.put("total", Integer.valueOf(signaldayplanperiods.size()));
    Collections.sort(al, new OrderByTwiceProperty());
    map.put("rows", al);

    this.resultObj = (JSONObject) JSON.toJSON(map);
    System.out.println(this.resultObj.toString());
    setResultObj(this.resultObj);
  }

  public String LoadDefaultDayPlayDetail() throws Exception {
    int id = Integer.valueOf(GetParameter("sigid")).intValue();
    List<Signaldayplan> signaldayplanList = this.signaldayplanService.findByPSignalAndAvailable(Integer.valueOf(id));
    if (signaldayplanList.size() > 0) {
      Signaldayplan mdl = this.signaldayplanService.FindById(signaldayplanList.get(0).getDayplanid());
      ArrayList<Map<String, Object>> al = new ArrayList<>();
      Map<String, Object> map = new HashMap<>();
      map.put("dayplanid", mdl.getDayplanid());
      map.put("signalcode", mdl.getSignal().getCode());
      map.put("name", mdl.getName());
      map.put("writecode", mdl.getWritecode() == null ? "" : mdl.getWritecode());
      map.put("isAvailable", mdl.getAvailable() == null ? "" : mdl.getAvailable());
      map.put("signalid", mdl.getSignal().getSigid());
      Set<Signaldayplanperiod> signaldayplanperiods = mdl.getSignaldayplanperiods();
      List<Signaldayplanperiod> list = new ArrayList<>(signaldayplanperiods);
      if (list.size() != 0) {
        for (int i = 0; i < list.size(); i++) {
          Signaldayplanperiod temp = list.get(i);
          Map<String, Object> m = new HashMap<>();
          m.put("period", temp.getPeriod());
          m.put("starthour", temp.getStarthour());
          m.put("startminute", temp.getStartminute());
          m.put("startsecond", temp.getStartsecond());
          m.put("schemeid", temp.getSignalscheme().getSchemeid());
          m.put("schemename", temp.getSignalscheme().getName());
          m.put("trafficfeature", temp.getTrafficfeature() == null ? "" : temp.getTrafficfeature());
          m.put("controlmode", temp.getControlmode() == null ? "" : temp.getControlmode());
          al.add(m);
        }
      }
      map.put("total", Integer.valueOf(signaldayplanperiods.size()));
      map.put("rows", al);
      this.resultObj = (JSONObject) JSON.toJSON(map);
      setResultObj(this.resultObj);
    }
    return this.JSONLOADBUSINESSMESSAGE;
  }

  private void PrepareDefaultDayPlayDetailData() throws Exception {
    this.resultObj = JSON.parseObject(getJsonObjects());
    System.out.println(this.resultObj);
    Map<String, Object> map = new HashMap<>();
    for (String key : this.resultObj.keySet()) {
      map.put(key, this.resultObj.get(key));
    }

    this.signaldayplan = this.signaldayplanService.FindById(Integer.valueOf(getSdayplanid()));

    JSONArray array = JSON.parseArray(map.get("rows").toString());
    Set<Signaldayplanperiod> signaldayplanperiods = new HashSet<>(array.size());
    for (int i = 0; i < array.size(); i++) {
      Signaldayplanperiod planperiod = new Signaldayplanperiod();

      Signalscheme signalscheme = new Signalscheme();
      signalscheme.setSchemeid(Integer.valueOf(array.getJSONObject(i).getIntValue("schemeid")));

      planperiod.setStarthour(Integer.valueOf(array.getJSONObject(i).getIntValue("starthour")));
      planperiod.setStartminute(Integer.valueOf(array.getJSONObject(i).getIntValue("startminute")));
      planperiod.setStartsecond(Integer.valueOf(array.getJSONObject(i).getIntValue("startsecond")));
      System.out.println(planperiod.getStarthour());
      System.out.println(planperiod.getStartminute());
      planperiod.setTrafficfeature(array.getJSONObject(i).getString("trafficfeature") == null ? "" : array.getJSONObject(i).getString("trafficfeature"));
      planperiod.setControlmode(Integer.valueOf(array.getJSONObject(i).getIntValue("controlmode")));

      planperiod.setSignalscheme(signalscheme);
      planperiod.setSignaldayplan(this.signaldayplan);
      signaldayplanperiods.add(planperiod);
    }
    this.signaldayplan.setSignaldayplanperiods(signaldayplanperiods);
  }

  public String UpdateDefaultDayPlayDetailData() throws Exception {
    Map<String, String> rtnmap = new HashMap<>();
    PrepareDefaultDayPlayDetailData();
    String msg = this.signaldayplanService.Update(this.signaldayplan);
    if (msg == ErrorInfo.GetErrorMessage(1))
      rtnmap.put("success", "ok");
    else {
      rtnmap.put("success", "failed");
    }
    this.resultObj = (JSONObject) JSON.toJSON(rtnmap);
    setResultObj(this.resultObj);
    return this.JSONLOADBUSINESSMESSAGE;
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

  protected void LoadGislistInAction() throws Exception {
  }

  public void setServletRequest(HttpServletRequest arg0) {
    this.request = arg0;
  }
}