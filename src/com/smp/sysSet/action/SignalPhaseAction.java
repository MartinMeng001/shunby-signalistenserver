package com.smp.sysSet.action;
 
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.opensymphony.xwork2.ModelDriven;
import com.smp.base.BaseAction;
import com.smp.common.Common;
import com.smp.sysSet.domain.Signal;
import com.smp.sysSet.domain.Signalphase;
import com.smp.sysSet.serviceImpl.CommonService;
import com.smp.sysSet.serviceImpl.SignalPhaseService;
import com.smp.sysSet.serviceImpl.SignalService;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.servlet.http.HttpServletRequest;
import org.apache.struts2.ServletActionContext;
import org.apache.struts2.interceptor.ServletRequestAware;
 
public class SignalPhaseAction extends BaseAction
  implements ModelDriven<Signalphase>, ServletRequestAware
{
  private static final long serialVersionUID = -2935007868903382201L;
  private SignalPhaseService SignalPhaseService = new SignalPhaseService();
  private Signalphase signalPhase = new Signalphase();
  private List<Signalphase> signalphaselist;

  public Signalphase getModel()
  {
    return this.signalPhase;
  }
  public Signalphase getSignalphase() {
    return this.signalPhase;
  }
  public void setSignalphase(Signalphase SignalPhase) {
    this.signalPhase = SignalPhase;
  }

  public List<Signalphase> getSignalphaselist()
  {
    return this.signalphaselist;
  }

  public void setSignalphaselist(List<Signalphase> signalphaselist) {
    this.signalphaselist = signalphaselist;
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

  public String CheckValidate() throws Exception
  {
    boolean isvalid = true;
    int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
    List params = new ArrayList();
    params.add(Integer.valueOf(id));
    String sql = "select a.direction,a.lights,a.validdirection,a.validlights  from signallightsrule a where a.sigid=?";

    List validlist = new CommonService().execSQLQuery(sql, params);

    this.resultObj = JSON.parseObject(getJsonObjects());
    Map<String, Object> map = new HashMap<>();
    for (String key : this.resultObj.keySet()) {
      map.put(key, this.resultObj.get(key));
    }
    String ErrorMsg = "";
    JSONArray array = JSON.parseArray(map.get("signallithts").toString());
    for (int i = 0; i < array.size(); i++)
    {
      JSONObject jsonObject = array.getJSONObject(i);
      ErrorMsg = Common.isvalid(jsonObject.getString("nlight"), jsonObject.getString("elight"), jsonObject.getString("slight"), jsonObject.getString("wlight"), validlist);
      isvalid = ErrorMsg.equals("");
      if (!isvalid)
      {
        break;
      }
    }
    Map<String, String> rtnmap = new HashMap<>();
    rtnmap.put("pass", isvalid ? "" : ErrorMsg);

    this.resultObj = (JSONObject) JSON.toJSON(rtnmap);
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

    JSONArray array = JSON.parseArray(map.get("signallithts").toString());

    List<Signalphase> list = new ArrayList<>();
    for (int i = 0; i < array.size(); i++) {
      JSONObject jsonObject = array.getJSONObject(i);
      list.add(JSON.toJavaObject(jsonObject, Signalphase.class));
      System.out.println();
    }

    Signal signal = new SignalService().FindById(Integer.valueOf(id));
    for (int i = 0; i < list.size(); i++) {
      list.get(i).setSignal(signal);
    }

    this.signalphaselist = list;
  }

  protected void AddInAction() throws Exception
  {
    PrepareCommitData();
    this.SignalPhaseService.Update(this.signalphaselist);
  }

  protected void UpdateInAction() throws Exception
  {
    PrepareCommitData();
    this.SignalPhaseService.Update(this.signalphaselist);
  }

  protected void DelInAction() throws Exception
  {
  }

  public String UpdatePhaseCode() throws Exception
  {
    int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
    this.SignalPhaseService.updatePhaseCode(Integer.valueOf(id));
    return this.UPDATEMESSAGE;
  }

  protected void LoadInAction()
    throws Exception
  {
  }

  protected void LoadJsonListInAction() throws Exception
  {
    int id = Integer.valueOf(GetParameter("SIGID")).intValue();
    List arrlist = this.SignalPhaseService.FindBySingalId(Integer.valueOf(id));
    ArrayList al = new ArrayList();
    Map<String, Object> map = new HashMap<>();
    for (int i = 0; i < arrlist.size(); i++) {
      Map<String, Object> m = new HashMap<>();
      m.put("itemid", Long.valueOf(((Signalphase)arrlist.get(i)).getItemid()));
      m.put("phaseno", ((Signalphase)arrlist.get(i)).getPhaseno() == null ? "" : ((Signalphase)arrlist.get(i)).getPhaseno());
      m.put("phasename", ((Signalphase)arrlist.get(i)).getPhasename() == null ? "" : ((Signalphase)arrlist.get(i)).getPhasename());
      m.put("nlight", ((Signalphase)arrlist.get(i)).getNlight() == null ? "" : ((Signalphase)arrlist.get(i)).getNlight());
      m.put("elight", ((Signalphase)arrlist.get(i)).getElight() == null ? "" : ((Signalphase)arrlist.get(i)).getElight());
      m.put("slight", ((Signalphase)arrlist.get(i)).getSlight() == null ? "" : ((Signalphase)arrlist.get(i)).getSlight());
      m.put("wlight", ((Signalphase)arrlist.get(i)).getWlight() == null ? "" : ((Signalphase)arrlist.get(i)).getWlight());
      m.put("nlight2", "");
      m.put("elight2", "");
      m.put("slight2", "");
      m.put("wlight2", "");
      m.put("haswrite", ((Signalphase)arrlist.get(i)).getHaswrite() == null ? "" : ((Signalphase)arrlist.get(i)).getHaswrite());
      m.put("available", ((Signalphase)arrlist.get(i)).getAvailable() == null ? "" : ((Signalphase)arrlist.get(i)).getAvailable());
      al.add(m);
    }
    map.put("total", Integer.valueOf(arrlist.size()));
    map.put("rows", al);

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

  protected void LoadListInAction() throws Exception
  {
    int id = Integer.valueOf(GetParameter("SIGID")).intValue();
    this.signalphaselist = this.SignalPhaseService.FindBySingalId(Integer.valueOf(id));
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