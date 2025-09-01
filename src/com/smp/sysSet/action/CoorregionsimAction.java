package com.smp.sysSet.action;
 
import com.opensymphony.xwork2.ModelDriven;
import com.smp.base.BaseAction;
import com.smp.sysSet.domain.BasCross;
import com.smp.sysSet.domain.Coordinationarea;
import com.smp.sysSet.domain.CoordinationareaId;
import com.smp.sysSet.domain.Coorregion;
import com.smp.sysSet.domain.Coorregionperiod;
import com.smp.sysSet.domain.Coorregionperiodcontrol;
import com.smp.sysSet.domain.CoorregionperiodcontrolId;
import com.smp.sysSet.domain.Coorregionsim;
import com.smp.sysSet.domain.Greenspeed;
import com.smp.sysSet.domain.Signal;
import com.smp.sysSet.serviceImpl.CoorregionService;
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
 
public class CoorregionsimAction extends BaseAction
  implements ModelDriven<Coorregionsim>
{
  private static final long serialVersionUID = -2935007868903382201L;
  private CoorregionService coorregionService = new CoorregionService();
  private Coorregionsim coorregionsim = new Coorregionsim();
  private List<Coorregionperiod> coorregionperiodlist;
 
  public Coorregionsim getCoorregionsim()
  {
    return this.coorregionsim;
  }
  public void setCoorregionsim(Coorregionsim coorregionsim) {
    this.coorregionsim = coorregionsim;
  }
  public Coorregionsim getModel() {
    return this.coorregionsim;
  }
 
  public List<Coorregionperiod> getCoorregionperiodlist()
  {
    return this.coorregionperiodlist;
  }
 
  public void setCoorregionperiodlist(List<Coorregionperiod> coorregionperiodlist) {
    this.coorregionperiodlist = coorregionperiodlist;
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
    Coorregion mdl = this.coorregionService.FindById(lineid);
    this.coorregionsim.setCoorregion(mdl);
    this.coorregionsim.setSimvalue(this.coorregionsim.getSimvalue());
    this.coorregionsim.setSimvalue1(this.coorregionsim.getSimvalue1());
    this.coorregionsim.setSimvalue2(this.coorregionsim.getSimvalue2());
    this.coorregionsim.setSimvalue3(this.coorregionsim.getSimvalue3());
    this.coorregionsim.setSimno(this.coorregionsim.getSimno());
    this.coorregionService.InsertSim(lineid, this.coorregionsim);
  }
 
  protected void LoadJsonListInAction() throws Exception
  {
    List<Coorregion> arrlist = this.coorregionService.FindAll();
    ArrayList<Map<String, Object>> al = new ArrayList<Map<String, Object>>();
    Map<String, Object> map = new HashMap<String, Object>();
    
    for (int i = 0; i < arrlist.size(); i++) {
      Map<String, Object> m = new HashMap<String, Object>();
      m.put("rid", arrlist.get(i).getRid());
      m.put("name", arrlist.get(i).getName());
 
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
    Integer id = Integer.valueOf(ServletActionContext.getRequest().getParameter("REGIONID"));
    Coorregion mdl = this.coorregionService.FindById(id);
 
    ArrayList<Map<String, Object>> al = new ArrayList<Map<String, Object>>();
    Map<String, Object> map = new HashMap<String, Object>();
    map.put("rid", mdl.getRid());
    map.put("name", mdl.getName());
 
    if (!mdl.getCoordinationareas().isEmpty()) {
      Iterator<Coordinationarea> iterator = mdl.getCoordinationareas().iterator();
      while (iterator.hasNext()) {
        Coordinationarea temp = iterator.next();
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("crossname", temp.getId().getBasCross() == null ? "" : temp.getId().getBasCross().getName());
        m.put("crossid", temp.getId().getBasCross() == null ? "" : temp.getId().getBasCross().getCrossid());
        al.add(m);
      }
      map.put("coordinationarea", al);
    }
    
    // Convert to JSON using FastJSON
    this.resultObj = (JSONObject) JSON.toJSON(map);
    System.out.println(this.resultObj.toString());
    setResultObj(this.resultObj);
  }
 
  public String LoadJsonSpeed() throws Exception
  {
    Integer id = Integer.valueOf(ServletActionContext.getRequest().getParameter("REGIONID"));
 
    List<Greenspeed> mdllist = this.coorregionService.FindSpeed(id);
 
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
    Integer id = Integer.valueOf(ServletActionContext.getRequest().getParameter("REGIONID"));
    Integer speed = Integer.valueOf(ServletActionContext.getRequest().getParameter("speed"));
    List<Coorregionperiodcontrol> mdllist = this.coorregionService.FindSchemeBySpeed(id, speed.intValue());
 
    ArrayList<Map<String, Object>> al = new ArrayList<Map<String, Object>>();
    Map<String, Object> map = new HashMap<String, Object>();
    
    Iterator<Coorregionperiodcontrol> iterator = mdllist.iterator();
    while (iterator.hasNext()) {
      Coorregionperiodcontrol temp = iterator.next();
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
    Integer id = Integer.valueOf(ServletActionContext.getRequest().getParameter("REGIONID"));
 
    List<Coorregionsim> mdllist = this.coorregionService.FindAllSim(id);
 
    ArrayList<Map<String, Object>> al = new ArrayList<Map<String, Object>>();
    Map<String, Object> map = new HashMap<String, Object>();
 
    if (!mdllist.isEmpty()) {
      Iterator<Coorregionsim> iterator = mdllist.iterator();
      while (iterator.hasNext()) {
        Coorregionsim temp = iterator.next();
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("simno", temp.getSimno());
        m.put("simvalue", temp.getSimvalue());
        m.put("simvalue1", temp.getSimvalue1());
        m.put("simvalue2", temp.getSimvalue2());
        m.put("simvalue3", temp.getSimvalue3());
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