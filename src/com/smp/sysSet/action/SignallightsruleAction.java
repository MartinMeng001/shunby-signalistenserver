package com.smp.sysSet.action;
 
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.opensymphony.xwork2.ModelDriven;
import com.smp.base.BaseAction;
import com.smp.sysSet.domain.Signal;
import com.smp.sysSet.domain.Signallightsrule;
import com.smp.sysSet.serviceImpl.CommonService;
import com.smp.sysSet.serviceImpl.SignalService;
import com.smp.sysSet.serviceImpl.SignallightsruleService;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.servlet.http.HttpServletRequest;
import org.apache.struts2.ServletActionContext;
import org.apache.struts2.interceptor.ServletRequestAware;
 
public class SignallightsruleAction extends BaseAction
  implements ModelDriven<Signallightsrule>, ServletRequestAware
{
  private static final long serialVersionUID = -2935007868903382201L;
  private SignallightsruleService SignallightsruleService = new SignallightsruleService();
  private Signallightsrule signalPhase = new Signallightsrule();
  private List<Signallightsrule> signallightsrulelist;

  public Signallightsrule getModel()
  {
    return this.signalPhase;
  }
  public Signallightsrule getSignallightsrule() {
    return this.signalPhase;
  }
  public void setSignallightsrule(Signallightsrule Signallightsrule) {
    this.signalPhase = Signallightsrule;
  }

  public List<Signallightsrule> getSignallightsrulelist()
  {
    return this.signallightsrulelist;
  }

  public void setSignallightsrulelist(List<Signallightsrule> signallightsrulelist) {
    this.signallightsrulelist = signallightsrulelist;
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

  public String GetLightValidateRule() throws Exception
  {
    int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
    List params = new ArrayList();
    params.add(Integer.valueOf(id));
    String sql = "select a.direction,a.lights,a.validdirection,a.validlights  from signallightsrule a where a.sigid=?";

    List validlist = new CommonService().execSQLQuery(sql, params);

    ArrayList al = new ArrayList();
    Map map = new HashMap();
    for (int i = 0; i < validlist.size(); i++) {
      Object[] obj = (Object[])validlist.get(i);
      Map m = new HashMap();
      String direction = String.valueOf(obj[0]);
      String light = String.valueOf(obj[1]);
      m.put("direction", direction);
      m.put("light", light);
      m.put("vdirection", direction);
      m.put("vlight", light);
      al.add(m);
    }
    map.put("total", Integer.valueOf(validlist.size()));
    map.put("rows", al);

    this.resultObj = JSON.parseObject(JSON.toJSONString(map));
    System.out.println(this.resultObj.toString());
    setResultObj(this.resultObj);

    return "ok";
  }

  public void PrepareCommitData() throws Exception {
    int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
    this.resultObj = JSON.parseObject(getJsonObjects());
    Map<String, Object> map = new HashMap<>();
    for (String key : this.resultObj.keySet()) {
      map.put(key, this.resultObj.get(key));
    }
    System.out.println(this.resultObj);

    JSONArray array = JSON.parseArray(map.get("signallithts").toString());

    List<Signallightsrule> list = new ArrayList<>();
    for (int i = 0; i < array.size(); i++) {
      JSONObject jsonObject = array.getJSONObject(i);
      list.add(JSON.toJavaObject(jsonObject, Signallightsrule.class));
    }

    Signal signal = new SignalService().FindById(Integer.valueOf(id));
    for (int i = 0; i < list.size(); i++) {
      list.get(i).setSignal(signal);
    }

    this.signallightsrulelist = list;
  }

  protected void AddInAction() throws Exception
  {
    PrepareCommitData();
    this.SignallightsruleService.Set(this.signallightsrulelist);
  }

  protected void UpdateInAction() throws Exception
  {
    PrepareCommitData();
    int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
    this.SignallightsruleService.Clear(Integer.valueOf(id));
    this.SignallightsruleService.Set(this.signallightsrulelist);
  }

  protected void DelInAction()
    throws Exception
  {
  }

  protected void LoadInAction()
    throws Exception
  {
  }

  protected void LoadJsonListInAction() throws Exception
  {
    int id = Integer.valueOf(GetParameter("SIGID")).intValue();
    List<Signallightsrule> arrlist = this.SignallightsruleService.FindBySingalId(Integer.valueOf(id));
    ArrayList al = new ArrayList();
    Map<String, Object> map = new HashMap<String, Object>();
    for (int i = 0; i < arrlist.size(); i++) {
      Map<String, Object> m = new HashMap<String, Object>();
      m.put("itemid", Long.valueOf(arrlist.get(i).getItemid()));
      m.put("lights", arrlist.get(i).getLights() == null ? "" : arrlist.get(i).getLights());
      m.put("direction", arrlist.get(i).getDirection());
      m.put("validlights", arrlist.get(i).getValidlights() == null ? "" : arrlist.get(i).getValidlights());
      m.put("validdirection", arrlist.get(i).getValiddirection() == null ? "" : arrlist.get(i).getValiddirection());

      m.put("haswrite", arrlist.get(i).getHaswrite());

      al.add(m);
    }
    Collections.sort(al, new OrderByCrossDirection());
    map.put("total", Integer.valueOf(arrlist.size()));
    map.put("rows", al);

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

  protected void LoadListInAction() throws Exception
  {
    int id = Integer.valueOf(GetParameter("SIGID")).intValue();
    this.signallightsrulelist = this.SignallightsruleService.FindBySingalId(Integer.valueOf(id));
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