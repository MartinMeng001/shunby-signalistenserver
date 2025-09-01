package com.smp.sysSet.action;
 
import com.opensymphony.xwork2.ModelDriven;
import com.smp.base.BaseAction;
import com.smp.sysSet.domain.BasCross;
import com.smp.sysSet.domain.BasRoute;
import com.smp.sysSet.domain.Coordinationcorss;
import com.smp.sysSet.domain.CoordinationcorssId;
import com.smp.sysSet.domain.Coordinationline;
import com.smp.sysSet.domain.Coordinationlinesim;
import com.smp.sysSet.domain.Coordinationperiod;
import com.smp.sysSet.domain.Coordinationperiodcontrol;
import com.smp.sysSet.domain.CoordinationperiodcontrolId;
import com.smp.sysSet.domain.Greenspeed;
import com.smp.sysSet.domain.Signal;
import com.smp.sysSet.serviceImpl.CoordinationLineService;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.servlet.http.HttpServletRequest;
import org.apache.struts2.ServletActionContext;

// Import FastJSON instead of net.sf.json
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.JSON;
 
public class CoordinationLinesimAction extends BaseAction
  implements ModelDriven<Coordinationlinesim>
{
  private static final long serialVersionUID = -2935007868903382201L;
  private CoordinationLineService CoordinationLineService = new CoordinationLineService();
  private Coordinationlinesim coordinationlinesim = new Coordinationlinesim();
  private List<Coordinationperiod> coordinationperiodlist;
 
  public Coordinationlinesim getCoordinationlinesim()
  {
    return this.coordinationlinesim;
  }
  public void setCoordinationlinesim(Coordinationlinesim coordinationlinesim) {
    this.coordinationlinesim = coordinationlinesim;
  }
  public Coordinationlinesim getModel() {
    return this.coordinationlinesim;
  }
 
  public List<Coordinationperiod> getCoordinationperiodlist()
  {
    return this.coordinationperiodlist;
  }
 
  public void setCoordinationperiodlist(List<Coordinationperiod> coordinationperiodlist) {
    this.coordinationperiodlist = coordinationperiodlist;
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
 
  public String Simanalysispage() throws Exception {
    return "simanalysis";
  }
 
  protected void AddInAction() throws Exception
  {
    Integer lineid = Integer.valueOf(ServletActionContext.getRequest().getParameter("LINEID"));
    Coordinationline mdl = this.CoordinationLineService.FindById(lineid);
    this.coordinationlinesim.setCoordinationline(mdl);
    this.coordinationlinesim.setSimvalue(this.coordinationlinesim.getSimvalue());
    this.coordinationlinesim.setSimvalue1(this.coordinationlinesim.getSimvalue1());
    this.coordinationlinesim.setSimvalue2(this.coordinationlinesim.getSimvalue2());
    this.coordinationlinesim.setSimvalue3(this.coordinationlinesim.getSimvalue3());
    this.coordinationlinesim.setSpeed(this.coordinationlinesim.getSpeed());
    this.coordinationlinesim.setSimno(this.coordinationlinesim.getSimno());
    this.CoordinationLineService.InsertSim(lineid, this.coordinationlinesim);
  }
 
  protected void LoadJsonListInAction() throws Exception
  {
    List<Coordinationline> arrlist = this.CoordinationLineService.FindAll();
    ArrayList<Map<String, Object>> al = new ArrayList<Map<String, Object>>();
    Map<String, Object> map = new HashMap<String, Object>();
    for (int i = 0; i < arrlist.size(); i++) {
      Map<String, Object> m = new HashMap<String, Object>();
      m.put("cid", arrlist.get(i).getCid());
      m.put("name", arrlist.get(i).getName());
      m.put("direction", arrlist.get(i).getDirection());
      al.add(m);
    }
    map.put("total", Integer.valueOf(arrlist.size()));
    map.put("rows", al);
 
    // Convert to JSON using FastJSON
    this.resultObj = (JSONObject) JSON.toJSON(map);
    System.out.println(this.resultObj.toString());
    setResultObj(this.resultObj);
  }
 
  protected void LoadJsonInitInAction()
    throws Exception
  {
    Integer lineid = Integer.valueOf(ServletActionContext.getRequest().getParameter("LINEID"));
    Coordinationline mdl = this.CoordinationLineService.FindById(lineid);
 
    ArrayList<Map<String, Object>> al = new ArrayList<Map<String, Object>>();
    Map<String, Object> map = new HashMap<String, Object>();
    map.put("cid", mdl.getCid());
    map.put("name", mdl.getName());
    map.put("direction", mdl.getDirection());
 
    if (!mdl.getCoordinationcorsses().isEmpty()) {
      Iterator<Coordinationcorss> iterator = mdl.getCoordinationcorsses().iterator();
      while (iterator.hasNext()) {
        Coordinationcorss temp = iterator.next();
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("seq", temp.getId().getSeq());
        m.put("crossname", temp.getBasCross() == null ? "" : temp.getBasCross().getName());
        m.put("routename", temp.getBasRoute() == null ? "" : temp.getBasRoute().getName());
        m.put("indirection", temp.getIndirection() == null ? "" : temp.getIndirection());
        m.put("outdirection", temp.getOutdirection() == null ? "" : temp.getOutdirection());
        al.add(m);
      }
      map.put("coordinationcorss", al);
    }
    
    // Convert to JSON using FastJSON
    this.resultObj = (JSONObject) JSON.toJSON(map);
    System.out.println(this.resultObj.toString());
    setResultObj(this.resultObj);
  }
 
  public String LoadJsonSpeed() throws Exception
  {
    Integer lineid = Integer.valueOf(ServletActionContext.getRequest().getParameter("LINEID"));
 
    List<Greenspeed> mdllist = this.CoordinationLineService.FindSpeed(lineid);
 
    ArrayList<Map<String, Object>> al = new ArrayList<Map<String, Object>>();
    if (!mdllist.isEmpty()) {
      int i = 1;
      Iterator<Greenspeed> iterator = mdllist.iterator();
      while (iterator.hasNext()) {
        Greenspeed temp = iterator.next();
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("speed", temp.getSpeed());
        m.put("id", Integer.valueOf(i));
        al.add(m);
        i++;
      }
    }
    
    // Convert to JSON array using FastJSON
    this.resultArray = JSON.parseArray(JSON.toJSONString(al));
    System.out.println(this.resultArray.toString());
    setResultArray(this.resultArray);
 
    return "jsonloadspeed";
  }
 
  public String LoadJsonControl() throws Exception
  {
    Integer lineid = Integer.valueOf(ServletActionContext.getRequest().getParameter("LINEID"));
    Integer speed = Integer.valueOf(ServletActionContext.getRequest().getParameter("speed"));
    List<Coordinationperiodcontrol> mdllist = this.CoordinationLineService.FindSchemeBySpeed(lineid, speed.intValue());
 
    ArrayList<Map<String, Object>> al = new ArrayList<Map<String, Object>>();
    Map<String, Object> map = new HashMap<String, Object>();
    Iterator<Coordinationperiodcontrol> iterator = mdllist.iterator();
    while (iterator.hasNext()) {
      Coordinationperiodcontrol temp = iterator.next();
      Map<String, Object> m = new HashMap<String, Object>();
      m.put("signalid", temp.getId().getSignal().getSigid());
      m.put("schemeno", temp.getschemeno());
      al.add(m);
    }
 
    map.put("control", al);
 
    // Convert to JSON using FastJSON
    this.resultObj = (JSONObject) JSON.toJSON(map);
    System.out.println(this.resultObj.toString());
    setResultObj(this.resultObj);
 
    return "jsonloadcontrol";
  }
 
  public String LoadJsonsim() throws Exception
  {
    Integer lineid = Integer.valueOf(ServletActionContext.getRequest().getParameter("LINEID"));
    List<Coordinationlinesim> mdllist = this.CoordinationLineService.FindAllSim(lineid);
 
    ArrayList<Map<String, Object>> al = new ArrayList<Map<String, Object>>();
    Map<String, Object> map = new HashMap<String, Object>();
 
    if (!mdllist.isEmpty()) {
      Iterator<Coordinationlinesim> iterator = mdllist.iterator();
      while (iterator.hasNext()) {
        Coordinationlinesim temp = iterator.next();
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("simno", temp.getSimno());
        m.put("simvalue", temp.getSimvalue());
        m.put("simvalue1", temp.getSimvalue1());
        m.put("simvalue2", temp.getSimvalue2());
        m.put("simvalue3", temp.getSimvalue3());
        m.put("speed", temp.getSpeed());
        al.add(m);
      }
      map.put("sim", al);
    }
    
    // Convert to JSON using FastJSON
    this.resultObj = (JSONObject) JSON.toJSON(map);
    System.out.println(this.resultObj.toString());
    setResultObj(this.resultObj);
 
    return "jsonloadsim";
  }
}