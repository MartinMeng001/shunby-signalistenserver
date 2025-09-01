package com.smp.sysSet.action;
 
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.opensymphony.xwork2.ModelDriven;
import com.smp.base.BaseAction;
import com.smp.common.Common;
import com.smp.sysSet.domain.BasCross;
import com.smp.sysSet.domain.Signal;
import com.smp.sysSet.domain.Signalstage;
import com.smp.sysSet.domain.Stagetable;
import com.smp.sysSet.serviceImpl.CommonService;
import com.smp.sysSet.serviceImpl.SignalService;
import com.smp.sysSet.serviceImpl.StagetableService;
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
import org.apache.struts2.interceptor.ServletRequestAware;
 
public class StagetableAction extends BaseAction
  implements ModelDriven<Stagetable>, ServletRequestAware
{
  private static final long serialVersionUID = -2935007868903382201L;
  private StagetableService stagetableService = new StagetableService();
  private StagetableService stagetableLabService = new StagetableService();
  private Stagetable stagetable = new Stagetable();
  private List<Stagetable> stagetablelist;
  private String ID;
  private String sName;
  private String op;

  public Stagetable getModel()
  {
    return this.stagetable;
  }

  public Stagetable getStagetable() {
    return this.stagetable;
  }

  public void setStagetable(Stagetable stagetable) {
    this.stagetable = stagetable;
  }

  public List<Stagetable> getSignalvideolist()
  {
    return this.stagetablelist;
  }

  public void setStagetablelist(List<Stagetable> stagetablelist) {
    this.stagetablelist = stagetablelist;
  }

  public String getOp()
  {
    return this.op;
  }

  public void setOp(String op) {
    this.op = op;
  }

  public String getID() {
    return this.ID;
  }

  public void setID(String iD) {
    this.ID = iD;
  }

  public String getSName() {
    return this.sName;
  }

  public void setSName(String name) {
    this.sName = name;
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

  public String CheckValidate() throws Exception
  {
    boolean isvalid = true;
    int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
    List params = new ArrayList();
    params.add(Integer.valueOf(id));
    String sql = "select a.direction,a.lights,a.validdirection,a.validlights from signallightsrule a where a.sigid=?";

    List validlist = new CommonService().execSQLQuery(sql, params);

    this.resultObj = JSON.parseObject(getJsonObjects());
    Map<String, Object> map = new HashMap<>();
    for (String key : this.resultObj.keySet()) {
      map.put(key, this.resultObj.get(key));
    }
    
    String ErrorMsg = "";
    JSONArray array = JSON.parseArray(map.get("signalstage").toString());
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
    this.resultObj = JSON.parseObject(getJsonObjects());
    Map<String, Object> map = new HashMap<>();
    for (String key : this.resultObj.keySet()) {
      map.put(key, this.resultObj.get(key));
    }
    System.out.println(map.get("path"));

    int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
    Signal signal = new SignalService().FindById(Integer.valueOf(id));
    String tmpid = getID();
    if (tmpid.equals("")) {
      this.stagetable = new Stagetable();
      this.stagetable.setName(getSName());
      this.stagetable.setHaswrite("1");
      this.stagetable.setIsactive("1");
      this.stagetable.setSourcetype("1");
      this.stagetable.setSignal(signal);
    } else {
      this.stagetable = this.stagetableService.FindById(Integer.valueOf(getID()));
      this.stagetable.setName(getSName());
    }

    JSONArray array = JSON.parseArray(map.get("signalstage").toString());
    List<Signalstage> list = new ArrayList<>();
    for (int i = 0; i < array.size(); i++) {
      JSONObject jsonObject = array.getJSONObject(i);
      list.add(JSON.toJavaObject(jsonObject, Signalstage.class));
    }

    Set<Signalstage> signalstages = new HashSet<>(0);
    for (int i = 0; i < list.size(); i++) {
      Signalstage stage = list.get(i);
      stage.setStagetable(this.stagetable);
      signalstages.add(stage);
    }

    this.stagetable.setSignalstages(signalstages);
  }

  protected void AddInAction() throws Exception
  {
    PrepareCommitData();
    this.stagetableService.Update(this.stagetable);
  }

  protected void UpdateInAction() throws Exception {
    PrepareCommitData();

    this.stagetableService.Update(this.stagetable);
  }

  protected void DelInAction() throws Exception
  {
    int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("STAGETABLEID")).intValue();
    this.stagetable = this.stagetableService.FindById(Integer.valueOf(id));
    this.stagetable.setIsactive("0");
    this.stagetableService.Update(this.stagetable);
    LoadJsonListInAction();
  }

  protected void LoadInAction()
    throws Exception
  {
  }

  protected void LoadJsonListInAction() throws Exception
  {
    Integer id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID"));
    List arrlist = this.stagetableService.FindBySignal(id);
    ArrayList al = new ArrayList();
    Map<String, Object> map = new HashMap<>();
    for (int i = 0; i < arrlist.size(); i++) {
      Map<String, Object> m = new HashMap<>();
      m.put("stagetableid", Integer.valueOf(((Stagetable)arrlist.get(i)).getStagetableid()));
      m.put("signalcode", ((Stagetable)arrlist.get(i)).getSignal().getCode() == null ? "" : ((Stagetable)arrlist.get(i)).getSignal().getCode());
      m.put("name", ((Stagetable)arrlist.get(i)).getName());
      al.add(m);
    }
    map.put("total", Integer.valueOf(arrlist.size()));
    map.put("rows", al);

    this.resultObj = (JSONObject) JSON.toJSON(map);
    System.out.println(this.resultObj.toString());
    setResultObj(this.resultObj);
  }

  public String LoadListSelect() throws Exception {
    Integer id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID"));
    List arrlist = this.stagetableService.FindBySignal(id);
    ArrayList al = new ArrayList();
    Map<String, Object> map = new HashMap<>();
    for (int i = 0; i < arrlist.size(); i++) {
      Map<String, Object> m = new HashMap<>();
      m.put("id", Integer.valueOf(((Stagetable)arrlist.get(i)).getStagetableid()));
      m.put("signalcode", ((Stagetable)arrlist.get(i)).getSignal().getCode() == null ? "" : ((Stagetable)arrlist.get(i)).getSignal().getCode());
      m.put("name", ((Stagetable)arrlist.get(i)).getName());
      m.put("title", "相位相序表");
      m.put("crossshape", ((Stagetable)arrlist.get(i)).getSignal().getBasCross().getShape());
      al.add(m);
    }
    map.put("total", Integer.valueOf(arrlist.size()));
    map.put("rows", al);

    this.resultObj = (JSONObject) JSON.toJSON(map);
    System.out.println(this.resultObj.toString());
    setResultObj(this.resultObj);
    return "select";
  }

  protected void LoadJsonInitInAction()
    throws Exception
  {
  }

  protected void LoadJsonBusinessInAction() throws Exception
  {
    int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("STAGETABLEID")).intValue();
    Stagetable mdl = this.stagetableService.FindById(Integer.valueOf(id));
    ArrayList al = new ArrayList();
    Map<String, Object> map = new HashMap<>();
    map.put("stagetableid", Integer.valueOf(mdl.getStagetableid()));
    map.put("name", mdl.getName());
    map.put("signalcode", mdl.getSignal().getCode() == null ? "" : mdl.getSignal().getCode());
    map.put("signalid", mdl.getSignal().getSigid());
    if (mdl.getSignal().getBasCross() != null)
      map.put("crossid", mdl.getSignal().getBasCross().getCrossid());
    else
      map.put("crossid", "-1");
    if (mdl.getSignalstages().size() > 0) {
      Iterator iterator = mdl.getSignalstages().iterator();
      while (iterator.hasNext()) {
        Signalstage temp = (Signalstage)iterator.next();
        Map<String, Object> m = new HashMap<>();
        m.put("stageid", temp.getStageid());
        m.put("phasename", temp.getPhasename() == null ? "" : temp.getPhasename());
        m.put("phaseno", temp.getPhaseno() == null ? "" : temp.getPhaseno());
        m.put("nlight", temp.getNlight() == null ? "" : temp.getNlight());
        m.put("elight", temp.getElight() == null ? "" : temp.getElight());
        m.put("slight", temp.getSlight() == null ? "" : temp.getSlight());
        m.put("wlight", temp.getWlight() == null ? "" : temp.getWlight());
        m.put("seq", temp.getSeq());
        al.add(m);
      }
    }
    map.put("total", Integer.valueOf(mdl.getSignalstages().size()));
    map.put("rows", al);
    this.resultObj = (JSONObject) JSON.toJSON(map);
    System.out.println(this.resultObj.toString());
    setResultObj(this.resultObj);
  }

  public String LoadJsonBusinessSelect() throws Exception
  {
    int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("STAGETABLEID")).intValue();
    Stagetable mdl = this.stagetableService.FindById(Integer.valueOf(id));
    ArrayList al = new ArrayList();
    Map<String, Object> map = new HashMap<>();
    if (mdl.getSignalstages().size() > 0) {
      Iterator iterator = mdl.getSignalstages().iterator();
      while (iterator.hasNext()) {
        Signalstage temp = (Signalstage)iterator.next();
        Map<String, Object> m = new HashMap<>();
        m.put("phasename", temp.getPhasename() == null ? "" : temp.getPhasename());
        m.put("phaseno", temp.getPhaseno() == null ? "" : temp.getPhaseno());
        m.put("nlight", temp.getNlight() == null ? "" : temp.getNlight());
        m.put("elight", temp.getElight() == null ? "" : temp.getElight());
        m.put("slight", temp.getSlight() == null ? "" : temp.getSlight());
        m.put("wlight", temp.getWlight() == null ? "" : temp.getWlight());
        m.put("seq", temp.getSeq());
        al.add(m);
      }
    }
    map.put("total", Integer.valueOf(mdl.getSignalstages().size()));
    map.put("rows", al);
    this.resultObj = (JSONObject) JSON.toJSON(map);
    System.out.println(this.resultObj.toString());
    setResultObj(this.resultObj);
    return "select";
  }

  public String LoadJsonPhase() throws Exception {
    int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("STAGETABLEID")).intValue();
    Stagetable mdl = this.stagetableService.FindById(Integer.valueOf(id));
    Map<String, Object> map = new HashMap<>();
    ArrayList al = new ArrayList();
    if (mdl.getSignalstages().size() > 0) {
      Iterator iterator = mdl.getSignalstages().iterator();
      while (iterator.hasNext()) {
        Signalstage temp = (Signalstage)iterator.next();
        Map<String, Object> m = new HashMap<>();
        m.put("phasename", temp.getPhasename() == null ? "" : temp.getPhasename());
        m.put("phaseno", temp.getPhaseno() == null ? "" : temp.getPhaseno());
        m.put("nlight", temp.getNlight() == null ? "" : temp.getNlight());
        m.put("elight", temp.getElight() == null ? "" : temp.getElight());
        m.put("slight", temp.getSlight() == null ? "" : temp.getSlight());
        m.put("wlight", temp.getWlight() == null ? "" : temp.getWlight());
        m.put("seq", temp.getSeq());
        al.add(m);
      }
      map.put("total", Integer.valueOf(mdl.getSignalstages().size()));
      map.put("rows", al);
      map.put("result", "all");
    } else {
      map.put("result", "none");
    }
    this.resultObj = (JSONObject) JSON.toJSON(map);
    System.out.println(this.resultObj.toString());
    setResultObj(this.resultObj);
    return this.JSONLOADBUSINESSMESSAGE;
  }

  public String LoadJsonPhaseAdd() throws Exception {
    Map<String, Object> map = new HashMap<>();
    ArrayList al = new ArrayList();
    map.put("rows", al);
    this.resultObj = (JSONObject) JSON.toJSON(map);
    System.out.println(this.resultObj.toString());
    setResultObj(this.resultObj);
    return "addphase";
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