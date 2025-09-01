package com.smp.sysSet.action;
 
import com.opensymphony.xwork2.ModelDriven;
import com.smp.base.BaseAction;
import com.smp.common.ClearChild;
import com.smp.sysSet.domain.BasCross;
import com.smp.sysSet.domain.BasHoliday;
import com.smp.sysSet.domain.BasSpecialperiod;
import com.smp.sysSet.domain.Coordinationarea;
import com.smp.sysSet.domain.CoordinationareaId;
import com.smp.sysSet.domain.Coorregion;
import com.smp.sysSet.domain.Coorregionperiod;
import com.smp.sysSet.serviceImpl.BasHolidayService;
import com.smp.sysSet.serviceImpl.BasSpecialPeriodService;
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
import org.apache.struts2.interceptor.ServletRequestAware;

// Import FastJSON instead of net.sf.json
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.JSON;
 
public class CoorregionPeriodAction extends BaseAction
  implements ModelDriven<Coorregionperiod>, ServletRequestAware
{
  private static final long serialVersionUID = -2935007868903382201L;
  private String delitemids;
  private CoorregionService CoorregionService = new CoorregionService();
  private Coorregion coorregion = new Coorregion();
  private Coorregionperiod coordinationperiod = new Coorregionperiod();
  private String name;
  private String direction;
  private List<Coorregionperiod> coordinationperiodlist;
 
  public String getDelitemids()
  {
    return this.delitemids;
  }
  public void setDelitemids(String delitemids) {
    this.delitemids = delitemids;
  }
 
  public Coorregionperiod getCoorregionperiod()
  {
    return this.coordinationperiod;
  }
  public void setCoorregionperiod(Coorregionperiod coordinationperiod) {
    this.coordinationperiod = coordinationperiod;
  }
  public Coorregionperiod getModel() {
    return this.coordinationperiod;
  }
  public Coorregion getcoorregion() {
    return this.coorregion;
  }
  public void setcoorregion(Coorregion Coorregion) {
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
 
  public List<Coorregionperiod> getCoorregionperiodlist()
  {
    return this.coordinationperiodlist;
  }
 
  public void setCoorregionperiodlist(List<Coorregionperiod> coordinationperiodlist) {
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
 
  private void PrepareWeekperiodCommitData() throws Exception
  {
    Integer id = Integer.valueOf(ServletActionContext.getRequest().getParameter("REGIONID"));
    Integer week = Integer.valueOf(ServletActionContext.getRequest().getParameter("week"));
    Coorregion region = new CoorregionService().FindById(id);
    
    // Convert string to JSONObject using FastJSON
    this.resultObj = JSON.parseObject(getJsonObjects());
    Map<String, Object> map = new HashMap<String, Object>();
    for (String key : this.resultObj.keySet()) {
      map.put(key, this.resultObj.get(key));
    }
 
    // Parse JSON array using FastJSON
    JSONArray array = JSON.parseArray(map.get("coordinationperiod").toString());
    List<Coorregionperiod> list = new ArrayList<Coorregionperiod>();
    
    for (int i = 0; i < array.size(); i++) {
      JSONObject jsonObject = array.getJSONObject(i);
      Coorregionperiod tmpperiod = new Coorregionperiod();
      tmpperiod.setCoorregion(region);
      if (!jsonObject.getString("itemid").isEmpty()) {
        tmpperiod.setItemid(Integer.valueOf(jsonObject.getIntValue("itemid")));
      }
      tmpperiod.setDayweek(week);
      tmpperiod.setSeq(Integer.valueOf(jsonObject.getIntValue("seq")));
      tmpperiod.setStarthour(Integer.valueOf(jsonObject.getIntValue("starthour")));
      tmpperiod.setStartminute(Integer.valueOf(jsonObject.getIntValue("startminute")));
      tmpperiod.setStartsecond(Integer.valueOf(jsonObject.getIntValue("startsecond")));
      tmpperiod.setEndhour(Integer.valueOf(jsonObject.getIntValue("endhour")));
      tmpperiod.setEndminute(Integer.valueOf(jsonObject.getIntValue("endminute")));
      tmpperiod.setEndsecond(Integer.valueOf(jsonObject.getIntValue("endsecond")));
      list.add(tmpperiod);
    }
    this.coordinationperiodlist = list;
  }
 
  private void PrepareSpecialperiodCommitData() throws Exception
  {
    Integer id = Integer.valueOf(ServletActionContext.getRequest().getParameter("REGIONID"));
    Coorregion region = new CoorregionService().FindById(id);
    
    // Convert string to JSONObject using FastJSON
    this.resultObj = JSON.parseObject(getJsonObjects());
    Map<String, Object> map = new HashMap<String, Object>();
    for (String key : this.resultObj.keySet()) {
      map.put(key, this.resultObj.get(key));
    }
 
    // Parse JSON array using FastJSON
    JSONArray array = JSON.parseArray(map.get("coordinationperiod").toString());
 
    List<Coorregionperiod> list = new ArrayList<Coorregionperiod>();
    for (int i = 0; i < array.size(); i++) {
      JSONObject jsonObject = array.getJSONObject(i);
      Coorregionperiod tmpperiod = new Coorregionperiod();
      tmpperiod.setCoorregion(region);
      if ((!jsonObject.getString("itemid").equals("-1")) && 
        (!jsonObject.getString("itemid").equals("")) && 
        (!jsonObject.getString("itemid").equals("0"))) {
        tmpperiod.setItemid(Integer.valueOf(jsonObject.getIntValue("itemid")));
      }
      tmpperiod.setBasSpecialperiod(new BasSpecialPeriodService().FindById(Integer.valueOf(jsonObject.getIntValue("specialperiodid"))));
      tmpperiod.setSeq(Integer.valueOf(jsonObject.getIntValue("seq")));
      tmpperiod.setStarthour(Integer.valueOf(jsonObject.getIntValue("starthour")));
      tmpperiod.setStartminute(Integer.valueOf(jsonObject.getIntValue("startminute")));
      tmpperiod.setStartsecond(Integer.valueOf(jsonObject.getIntValue("startsecond")));
      tmpperiod.setEndhour(Integer.valueOf(jsonObject.getIntValue("endhour")));
      tmpperiod.setEndminute(Integer.valueOf(jsonObject.getIntValue("endminute")));
      tmpperiod.setEndsecond(Integer.valueOf(jsonObject.getIntValue("endsecond")));
      list.add(tmpperiod);
    }
    this.coordinationperiodlist = list;
  }
 
  private void PrepareHolidayperiodCommitData() throws Exception
  {
    Integer id = Integer.valueOf(ServletActionContext.getRequest().getParameter("REGIONID"));
    Integer holidayid = Integer.valueOf(ServletActionContext.getRequest().getParameter("holidayid"));
    Coorregion region = new CoorregionService().FindById(id);
    
    // Convert string to JSONObject using FastJSON
    this.resultObj = JSON.parseObject(getJsonObjects());
    Map<String, Object> map = new HashMap<String, Object>();
    for (String key : this.resultObj.keySet()) {
      map.put(key, this.resultObj.get(key));
    }
 
    // Parse JSON array using FastJSON
    JSONArray array = JSON.parseArray(map.get("coordinationperiod").toString());
    BasHoliday holiday = new BasHolidayService().FindById(holidayid);
    List<Coorregionperiod> list = new ArrayList<Coorregionperiod>();
    
    for (int i = 0; i < array.size(); i++) {
      JSONObject jsonObject = array.getJSONObject(i);
      Coorregionperiod tmpperiod = new Coorregionperiod();
      tmpperiod.setCoorregion(region);
      if (!jsonObject.getString("itemid").isEmpty()) {
        tmpperiod.setItemid(Integer.valueOf(jsonObject.getIntValue("itemid")));
      }
      tmpperiod.setBasHoliday(holiday);
      tmpperiod.setSeq(Integer.valueOf(jsonObject.getIntValue("seq")));
      tmpperiod.setStarthour(Integer.valueOf(jsonObject.getIntValue("starthour")));
      tmpperiod.setStartminute(Integer.valueOf(jsonObject.getIntValue("startminute")));
      tmpperiod.setStartsecond(Integer.valueOf(jsonObject.getIntValue("startsecond")));
      tmpperiod.setEndhour(Integer.valueOf(jsonObject.getIntValue("endhour")));
      tmpperiod.setEndminute(Integer.valueOf(jsonObject.getIntValue("endminute")));
      tmpperiod.setEndsecond(Integer.valueOf(jsonObject.getIntValue("endsecond")));
      list.add(tmpperiod);
    }
    this.coordinationperiodlist = list;
  }
 
  protected void AddInAction()
    throws Exception
  {
  }
 
  public void UpdateInAction() throws Exception
  {
  }
 
  public String SaveWeekperiod() throws Exception
  {
    Integer id = Integer.valueOf(ServletActionContext.getRequest().getParameter("REGIONID"));
    Integer week = Integer.valueOf(ServletActionContext.getRequest().getParameter("week"));
 
    PrepareWeekperiodCommitData();
 
    this.CoorregionService.SaveWeekPeriod(id, week, this.coordinationperiodlist);
    ClearDeleteedData();
    return "saveweekperiod";
  }
 
  public String SaveSpecialperiod() throws Exception {
    Integer id = Integer.valueOf(ServletActionContext.getRequest().getParameter("REGIONID"));
    PrepareSpecialperiodCommitData();
    this.CoorregionService.SaveSpecialPeriod(id, this.coordinationperiodlist);
    ClearDeleteedData();
    return "savespecialperiod";
  }
 
  public String SaveHolidayperiod() throws Exception {
    Integer id = Integer.valueOf(ServletActionContext.getRequest().getParameter("REGIONID"));
    Integer holidayid = Integer.valueOf(ServletActionContext.getRequest().getParameter("holidayid"));
 
    PrepareHolidayperiodCommitData();
 
    this.CoorregionService.SaveHolidayPeriod(id, holidayid, this.coordinationperiodlist);
    ClearDeleteedData();
 
    return "saveholidayperiod";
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
 
  private void ClearDeleteedData() throws Exception {
    ClearChild.execsql("delete from CoorregionPeriodControl where itemid in ( " + getDelitemids() + ")");
    ClearChild.execsql("delete from coorregionPeriod where itemid in ( " + getDelitemids() + ")");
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
      map.put("coordinationcorss", al);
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
 
        m.put("startTime", temp.getStarthour() + ":" + temp.getStartminute() + ":" + temp.getStartsecond());
        m.put("endTime", temp.getEndhour() + ":" + temp.getEndminute() + ":" + temp.getEndsecond());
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
    int findcount = 0;
    
    if (!speciallist.isEmpty()) {
      Iterator<BasSpecialperiod> iterator = speciallist.iterator();
      while (iterator.hasNext()) {
        BasSpecialperiod temp = iterator.next();
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("specialperiodtitle", temp.getSpecialperiodtitle());
        m.put("year", temp.getYear());
        m.put("month", temp.getMonth());
        m.put("day", temp.getDay());
        findcount = 0;
        
        for (int i = 0; i < mdllist.size(); i++) {
          if (mdllist.get(i).getBasSpecialperiod().getSpecialperiodid().equals(temp.getSpecialperiodid())) {
            m.put("itemid", mdllist.get(i).getItemid());
            findcount = 1;
            break;
          }
        }
        
        if (findcount == 0) {
          m.put("itemid", "-1");
          m.put("checked", "0");
        } else {
          m.put("checked", "1");
        }
        
        m.put("specialperiodid", temp.getSpecialperiodid());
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
      map.put("rows", al);
      map.put("total", Integer.valueOf(mdllist.size()));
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