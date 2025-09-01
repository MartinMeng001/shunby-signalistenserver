package com.smp.sysSet.action;
 
import com.opensymphony.xwork2.ModelDriven;
import com.smp.base.BaseAction;
import com.smp.sysSet.domain.BasHoliday;
import com.smp.sysSet.domain.BasSpecialperiod;
import com.smp.sysSet.domain.Coordinationarea;
import com.smp.sysSet.domain.Coorregion;
import com.smp.sysSet.domain.Coorregionperiod;
import com.smp.sysSet.domain.Coorregionperiodcontrol;
import com.smp.sysSet.domain.CoorregionperiodcontrolId;
import com.smp.sysSet.domain.Signal;
import com.smp.sysSet.serviceImpl.BasHolidayService;
import com.smp.sysSet.serviceImpl.BasSpecialPeriodService;
import com.smp.sysSet.serviceImpl.CommonService;
import com.smp.sysSet.serviceImpl.CoorregionService;
import com.smp.sysSet.serviceImpl.SignalService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.servlet.http.HttpServletRequest;
import org.apache.struts2.ServletActionContext;
import org.apache.struts2.interceptor.ServletRequestAware;

// Import FastJSON instead of net.sf.json
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.JSON;
 
public class CoorregionPeriodControlAction extends BaseAction
  implements ModelDriven<Coorregionperiodcontrol>, ServletRequestAware
{
  private static final long serialVersionUID = -2935007868903382201L;
  private CoorregionService CoorregionService = new CoorregionService();
  private Coorregion coorregion = new Coorregion();
  private Coorregionperiod coorregionperiod = new Coorregionperiod();
  private Coorregionperiodcontrol coorregionperiodcontrol = new Coorregionperiodcontrol();
  private String name;
  private String direction;
  private List<Coorregionperiod> coorregionperiodlist;
  private List<Coorregionperiodcontrol> coorregionperiodcontrollist;
 
  public Coorregionperiodcontrol getCoorregionperiodcontrol()
  {
    return this.coorregionperiodcontrol;
  }
 
  public void setCoorregionperiodcontrol(Coorregionperiodcontrol coorregionperiodcontrol) {
    this.coorregionperiodcontrol = coorregionperiodcontrol;
  }
  public Coorregionperiod getCoorregionperiod() {
    return this.coorregionperiod;
  }
  public void setCoorregionperiod(Coorregionperiod coorregionperiod) {
    this.coorregionperiod = coorregionperiod;
  }
  public Coorregionperiodcontrol getModel() {
    return this.coorregionperiodcontrol;
  }
  public Coorregion getCoorregion() {
    return this.coorregion;
  }
  public void setCoorregion(Coorregion Coorregion) {
    this.coorregion = Coorregion;
  }
 
  public String getName()
  {
    return this.name;
  }
  public void setName(String name) {
    this.name = name;
  }
  public String getDirection() {
    return this.direction;
  }
  public void setDirection(String direction) {
    this.direction = direction;
  }
 
  public List<Coorregionperiodcontrol> getCoorregionperiodcontrollist()
  {
    return this.coorregionperiodcontrollist;
  }
 
  public void setCoorregionperiodcontrollist(List<Coorregionperiodcontrol> coorregionperiodcontrollist) {
    this.coorregionperiodcontrollist = coorregionperiodcontrollist;
  }
  public List<Coorregionperiod> getCoorregionperiodlist() {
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
 
  public String Check() throws Exception
  {
    Map<String, Object> rtnmap = new HashMap<String, Object>();
    rtnmap.put("msg", "");
    
    // Convert to JSON using FastJSON
    this.resultObj = (JSONObject) JSON.toJSON(rtnmap);
    System.out.println(this.resultObj.toString());
    setResultObj(this.resultObj);
    return "ok";
  }
 
  private void PrepareCommitData() throws Exception
  {
    Integer periodid = Integer.valueOf(ServletActionContext.getRequest().getParameter("periodid"));
    Coorregionperiod period = new CoorregionService().FindPeriodByID(periodid);
    
    // Convert string to JSONObject using FastJSON
    this.resultObj = JSON.parseObject(getJsonObjects());
    Map<String, Object> map = new HashMap<String, Object>();
    for (String key : this.resultObj.keySet()) {
      map.put(key, this.resultObj.get(key));
    }
 
    // Parse JSON array using FastJSON
    JSONArray array = JSON.parseArray(map.get("coorregionperiodcontrol").toString());
 
    List<Coorregionperiodcontrol> list = new ArrayList<Coorregionperiodcontrol>();
    for (int i = 0; i < array.size(); i++) {
      JSONObject jsonObject = array.getJSONObject(i);
      Coorregionperiodcontrol tmpperiodcontrol = new Coorregionperiodcontrol();
      tmpperiodcontrol.setschemeno(Short.valueOf((short)jsonObject.getIntValue("schemeno")));
      CoorregionperiodcontrolId Id = new CoorregionperiodcontrolId();
      Id.setCoorregionperiod(period);
      Id.setSignal(new SignalService().FindById(
        Integer.valueOf(jsonObject.getIntValue("sigid"))));
      tmpperiodcontrol.setId(Id);
 
      list.add(tmpperiodcontrol);
    }
 
    this.coorregionperiodcontrollist = list;
  }
 
  public String CreateScheme() throws Exception {
    Integer regionid = Integer.valueOf(ServletActionContext.getRequest().getParameter("REGIONID"));
    new CommonService().updateCoordinatorRegionIssued(regionid.intValue());
    return "jsonbusiness";
  }
 
  public void UpdateInAction()
    throws Exception
  {
  }
 
  protected void AddInAction() throws Exception
  {
    Integer id = Integer.valueOf(ServletActionContext.getRequest().getParameter("REGIONID"));
    PrepareCommitData();
    this.CoorregionService.InsertScheme(id, this.coorregionperiodcontrollist);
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
    List<Coorregion> arrlist = this.CoorregionService.FindAll();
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
    Coorregion mdl = this.CoorregionService.FindById(id);
 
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
 
  public String LoadJsonPeriodByWeek() throws Exception
  {
    Integer id = Integer.valueOf(ServletActionContext.getRequest().getParameter("REGIONID"));
    Integer week = Integer.valueOf(ServletActionContext.getRequest().getParameter("dayweek"));
    List<Coorregionperiod> mdllist = this.CoorregionService.FindPeriodByWeek(id, week);
 
    ArrayList<Map<String, Object>> al = new ArrayList<Map<String, Object>>();
    Map<String, Object> map = new HashMap<String, Object>();
 
    if (!mdllist.isEmpty()) {
      Iterator<Coorregionperiod> iterator = mdllist.iterator();
      while (iterator.hasNext()) {
        Coorregionperiod temp = iterator.next();
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("itemid", temp.getItemid());
        m.put("dayweek", temp.getDayweek());
        m.put("seq", temp.getSeq());
        m.put("starthour", temp.getStarthour());
        m.put("startminute", temp.getStartminute());
        m.put("startsecond", temp.getStartsecond());
        m.put("endhour", temp.getEndhour());
        m.put("endminute", temp.getEndminute());
        m.put("endsecond", temp.getEndsecond());
 
        al.add(m);
      }
      map.put("total", Integer.valueOf(mdllist.size()));
      map.put("rows", al);
    }
 
    // Convert to JSON using FastJSON
    this.resultObj = (JSONObject) JSON.toJSON(map);
    System.out.println(this.resultObj.toString());
    setResultObj(this.resultObj);
 
    return "jsonperiodbyweek";
  }
 
  public String LoadJsonPeriodBySpecial() throws Exception
  {
    Integer id = Integer.valueOf(ServletActionContext.getRequest().getParameter("REGIONID"));
    List<BasSpecialperiod> speciallist = new BasSpecialPeriodService().FindAll();
    List<Coorregionperiod> mdllist = this.CoorregionService.FindPeriodBySpecial(id);
 
    ArrayList<Map<String, Object>> al = new ArrayList<Map<String, Object>>();
    Map<String, Object> map = new HashMap<String, Object>();
 
    if (!speciallist.isEmpty()) {
      Iterator<BasSpecialperiod> iterator = speciallist.iterator();
      while (iterator.hasNext()) {
        BasSpecialperiod temp = iterator.next();
        
        for (int i = 0; i < mdllist.size(); i++) {
          if (mdllist.get(i).getBasSpecialperiod().getSpecialperiodid().equals(temp.getSpecialperiodid())) {
            Map<String, Object> m = new HashMap<String, Object>();
            m.put("itemid", mdllist.get(i).getItemid());
 
            m.put("specialperiodtitle", temp.getSpecialperiodtitle());
            m.put("year", temp.getYear());
            m.put("month", temp.getMonth());
            m.put("day", temp.getDay());
            m.put("specialperiodid", temp.getSpecialperiodid());
            m.put("starthour", temp.getStarthour());
            m.put("startminute", temp.getStartminute());
            m.put("startsecond", temp.getStartsecond());
            m.put("endhour", temp.getEndhour());
            m.put("endminute", temp.getEndminute());
            m.put("endsecond", temp.getEndsecond());
            al.add(m);
            break;
          }
        }
      }
 
      map.put("total", Integer.valueOf(speciallist.size()));
      map.put("rows", al);
    }
    
    // Convert to JSON using FastJSON
    this.resultObj = (JSONObject) JSON.toJSON(map);
    System.out.println(this.resultObj.toString());
    setResultObj(this.resultObj);
 
    return "jsonperiodbyspecial";
  }
 
  public String LoadJsonInitHoliday() throws Exception
  {
    List<BasHoliday> mdllist = new BasHolidayService().FindAll();
 
    ArrayList<Map<String, Object>> al = new ArrayList<Map<String, Object>>();
    Map<String, Object> map = new HashMap<String, Object>();
 
    if (!mdllist.isEmpty()) {
      Iterator<BasHoliday> iterator = mdllist.iterator();
      while (iterator.hasNext()) {
        BasHoliday temp = iterator.next();
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("holidayid", temp.getHolidayid());
        m.put("holidayname", temp.getHolidayname());
        m.put("frommonth", temp.getFrommonth());
        m.put("fromdate", temp.getFromdate());
        m.put("tomonth", temp.getTomonth());
        m.put("todate", temp.getTodate());
 
        al.add(m);
      }
      map.put("total", Integer.valueOf(mdllist.size()));
      map.put("rows", al);
    }
    
    // Convert to JSON using FastJSON
    this.resultObj = (JSONObject) JSON.toJSON(map);
    System.out.println(this.resultObj.toString());
    setResultObj(this.resultObj);
 
    return "jsonloadinitholiday";
  }
 
  public String LoadJsonPeriodByHoliday() throws Exception
  {
    Integer id = Integer.valueOf(ServletActionContext.getRequest().getParameter("REGIONID"));
    Integer holidayid = Integer.valueOf(ServletActionContext.getRequest().getParameter("holidayid"));
    List<Coorregionperiod> mdllist = this.CoorregionService.FindPeriodByHolidayDay(id, holidayid);
 
    ArrayList<Map<String, Object>> al = new ArrayList<Map<String, Object>>();
    Map<String, Object> map = new HashMap<String, Object>();
 
    if (!mdllist.isEmpty()) {
      Iterator<Coorregionperiod> iterator = mdllist.iterator();
      while (iterator.hasNext()) {
        Coorregionperiod temp = iterator.next();
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("itemid", temp.getItemid());
        m.put("holidayname", temp.getBasHoliday().getHolidayname());
        m.put("seq", temp.getSeq());
        m.put("starthour", temp.getStarthour());
        m.put("startminute", temp.getStartminute());
        m.put("startsecond", temp.getStartsecond());
        m.put("endhour", temp.getEndhour());
        m.put("endminute", temp.getEndminute());
        m.put("endsecond", temp.getEndsecond());
        al.add(m);
      }
      map.put("total", Integer.valueOf(mdllist.size()));
      map.put("rows", al);
    }
    
    // Convert to JSON using FastJSON
    this.resultObj = (JSONObject) JSON.toJSON(map);
    System.out.println(this.resultObj.toString());
    setResultObj(this.resultObj);
 
    return "jsonperiodbyholiday";
  }
 
  protected void LoadJsonBusinessInAction() throws Exception
  {
    Integer id = Integer.valueOf(ServletActionContext.getRequest().getParameter("REGIONID"));
    Integer periodid = Integer.valueOf(ServletActionContext.getRequest().getParameter("periodid"));
 
    List<Object[]> mdllist = this.CoorregionService.FindSchemeByPeriod(id, periodid);
    List<Signal> siglist = this.CoorregionService.FindSingnalById(id);
    ArrayList<Map<String, Object>> al = new ArrayList<Map<String, Object>>();
    Map<String, Object> map = new HashMap<String, Object>();
    
    if (siglist.size() != 0) {
      Iterator<Signal> iterator = siglist.iterator();
      while (iterator.hasNext()) {
        int flag = 0;
        Signal temp = iterator.next();
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("signalid", temp.getSigid());
        m.put("signalname", temp.getBasCross().getName() + temp.getIp());
        
        for (int i = 0; i < mdllist.size(); i++) {
          int sid = ((Coorregionperiodcontrol)mdllist.get(i)[0]).getId().getSignal().getSigid().intValue();
          int signalid = temp.getSigid().intValue();
          if (signalid == sid) {
            m.put("schemeno", ((Coorregionperiodcontrol)mdllist.get(i)[0]).getschemeno());
            flag = 1;
            break;
          }
        }
        if (flag == 0) {
          m.put("schemeno", "");
        }
        al.add(m);
      }
      map.put("total", Integer.valueOf(siglist.size()));
      map.put("rows", al);
    }
    
    // Convert to JSON using FastJSON
    this.resultObj = (JSONObject) JSON.toJSON(map);
    System.out.println(this.resultObj.toString());
    setResultObj(this.resultObj);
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