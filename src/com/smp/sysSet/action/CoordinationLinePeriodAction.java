package com.smp.sysSet.action;
 
import com.opensymphony.xwork2.ModelDriven;
import com.smp.base.BaseAction;
import com.smp.common.ClearChild;
import com.smp.sysSet.domain.BasHoliday;
import com.smp.sysSet.domain.BasSpecialperiod;
import com.smp.sysSet.domain.Coordinationcorss;
import com.smp.sysSet.domain.Coordinationline;
import com.smp.sysSet.domain.Coordinationperiod;
import com.smp.sysSet.serviceImpl.BasHolidayService;
import com.smp.sysSet.serviceImpl.BasSpecialPeriodService;
import com.smp.sysSet.serviceImpl.CoordinationLineService;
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
 
public class CoordinationLinePeriodAction extends BaseAction
  implements ModelDriven<Coordinationperiod>, ServletRequestAware
{
  private static final long serialVersionUID = -2935007868903382201L;
  private CoordinationLineService CoordinationLineService = new CoordinationLineService();
  private Coordinationline coordinationline = new Coordinationline();
  private Coordinationperiod coordinationperiod = new Coordinationperiod();
  private String delitemids;
  private String name;
  private String direction;
  private List<Coordinationperiod> coordinationperiodlist;
 
  public Coordinationperiod getCoordinationperiod()
  {
    return this.coordinationperiod;
  }
  public void setCoordinationperiod(Coordinationperiod coordinationperiod) {
    this.coordinationperiod = coordinationperiod;
  }
  public Coordinationperiod getModel() {
    return this.coordinationperiod;
  }
  public Coordinationline getCoordinationLine() {
    return this.coordinationline;
  }
  public void setCoordinationLine(Coordinationline Coordinationline) {
    this.coordinationline = Coordinationline;
  }
 
  public String getDelitemids() {
    return this.delitemids;
  }
  public void setDelitemids(String delitemids) {
    this.delitemids = delitemids;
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
 
  private void PrepareWeekperiodCommitData() throws Exception
  {
    Integer lineid = Integer.valueOf(ServletActionContext.getRequest().getParameter("LINEID"));
    Integer week = Integer.valueOf(ServletActionContext.getRequest().getParameter("week"));
    Coordinationline line = new CoordinationLineService().FindById(lineid);
    
    // Convert string to JSONObject using FastJSON
    this.resultObj = JSON.parseObject(getJsonObjects());
    Map<String, Object> map = new HashMap<String, Object>();
    for (String key : this.resultObj.keySet()) {
      map.put(key, this.resultObj.get(key));
    }
 
    // Parse JSON array using FastJSON
    JSONArray array = JSON.parseArray(map.get("coordinationperiod").toString());
    List<Coordinationperiod> list = new ArrayList<Coordinationperiod>();
    
    for (int i = 0; i < array.size(); i++) {
      JSONObject jsonObject = array.getJSONObject(i);
      Coordinationperiod tmpperiod = new Coordinationperiod();
      tmpperiod.setCoordinationline(line);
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
      tmpperiod.setSpeed(Short.valueOf((short)(int)jsonObject.getDoubleValue("speed")));
      list.add(tmpperiod);
    }
    this.coordinationperiodlist = list;
  }
 
  private void PrepareSpecialperiodCommitData() throws Exception
  {
    Integer lineid = Integer.valueOf(ServletActionContext.getRequest().getParameter("LINEID"));
    Coordinationline line = new CoordinationLineService().FindById(lineid);
    
    // Convert string to JSONObject using FastJSON
    this.resultObj = JSON.parseObject(getJsonObjects());
    Map<String, Object> map = new HashMap<String, Object>();
    for (String key : this.resultObj.keySet()) {
      map.put(key, this.resultObj.get(key));
    }
 
    // Parse JSON array using FastJSON
    JSONArray array = JSON.parseArray(map.get("coordinationperiod").toString());
 
    List<Coordinationperiod> list = new ArrayList<Coordinationperiod>();
    for (int i = 0; i < array.size(); i++) {
      JSONObject jsonObject = array.getJSONObject(i);
      Coordinationperiod tmpperiod = new Coordinationperiod();
      tmpperiod.setCoordinationline(line);
      if (!jsonObject.getString("itemid").isEmpty()) {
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
      tmpperiod.setSpeed(Short.valueOf((short)(int)jsonObject.getDoubleValue("speed")));
      list.add(tmpperiod);
    }
    this.coordinationperiodlist = list;
  }
 
  private void PrepareHolidayperiodCommitData() throws Exception
  {
    Integer lineid = Integer.valueOf(ServletActionContext.getRequest().getParameter("LINEID"));
    Integer holidayid = Integer.valueOf(ServletActionContext.getRequest().getParameter("holidayid"));
    Coordinationline line = new CoordinationLineService().FindById(lineid);
    
    // Convert string to JSONObject using FastJSON
    this.resultObj = JSON.parseObject(getJsonObjects());
    Map<String, Object> map = new HashMap<String, Object>();
    for (String key : this.resultObj.keySet()) {
      map.put(key, this.resultObj.get(key));
    }
 
    // Parse JSON array using FastJSON
    JSONArray array = JSON.parseArray(map.get("coordinationperiod").toString());
    BasHoliday holiday = new BasHolidayService().FindById(holidayid);
    List<Coordinationperiod> list = new ArrayList<Coordinationperiod>();
    
    for (int i = 0; i < array.size(); i++) {
      JSONObject jsonObject = array.getJSONObject(i);
      Coordinationperiod tmpperiod = new Coordinationperiod();
      tmpperiod.setCoordinationline(line);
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
      tmpperiod.setSpeed(Short.valueOf((short)(int)jsonObject.getDoubleValue("speed")));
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
    Integer lineid = Integer.valueOf(ServletActionContext.getRequest().getParameter("LINEID"));
    Integer week = Integer.valueOf(ServletActionContext.getRequest().getParameter("week"));
 
    PrepareWeekperiodCommitData();
    this.CoordinationLineService.SaveWeekPeriod(lineid, week, this.coordinationperiodlist);
    ClearDeleteedData();
 
    Map<String, Object> map = new HashMap<String, Object>();
    map.put("ok", "ok");
    
    // Convert to JSON using FastJSON
    this.resultObj = (JSONObject) JSON.toJSON(map);
    setResultObj(this.resultObj);
 
    return "saveweekperiod";
  }
 
  public String SaveSpecialperiod() throws Exception
  {
    Integer lineid = Integer.valueOf(ServletActionContext.getRequest().getParameter("LINEID"));
    PrepareSpecialperiodCommitData();
    this.CoordinationLineService.SaveSpecialPeriod(lineid, this.coordinationperiodlist);
    ClearDeleteedData();
    
    Map<String, Object> map = new HashMap<String, Object>();
    map.put("ok", "ok");
    
    // Convert to JSON using FastJSON
    this.resultObj = (JSONObject) JSON.toJSON(map);
    return "savespecialperiod";
  }
 
  public String SaveHolidayperiod() throws Exception
  {
    Integer lineid = Integer.valueOf(ServletActionContext.getRequest().getParameter("LINEID"));
    Integer holidayid = Integer.valueOf(ServletActionContext.getRequest().getParameter("holidayid"));
 
    PrepareHolidayperiodCommitData();
 
    this.CoordinationLineService.SaveHolidayPeriod(lineid, holidayid, this.coordinationperiodlist);
    ClearDeleteedData();
    
    Map<String, Object> map = new HashMap<String, Object>();
    map.put("ok", "ok");
    
    // Convert to JSON using FastJSON
    this.resultObj = (JSONObject) JSON.toJSON(map);
    return "saveholidayperiod";
  }
 
  protected void DelInAction() throws Exception
  {
  }
 
  private void ClearDeleteedData() throws Exception
  {
    ClearChild.execsql("delete from CoordinationPeriodControl where itemid in ( " + getDelitemids() + ")");
    ClearChild.execsql("delete from CoordinationPeriod where itemid in ( " + getDelitemids() + ")");
  }
 
  protected void LoadInAction()
    throws Exception
  {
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
 
  protected void LoadJsonInitInAction() throws Exception
  {
    Integer lineid = Integer.valueOf(ServletActionContext.getRequest().getParameter("LINEID"));
    Integer page = Integer.valueOf(ServletActionContext.getRequest().getParameter("page"));
    Coordinationline mdl = this.CoordinationLineService.FindById(lineid);
    ArrayList<Map<String, Object>> al = new ArrayList<Map<String, Object>>();
    Map<String, Object> map = new HashMap<String, Object>();
    map.put("cid", mdl.getCid());
    map.put("name", mdl.getName());
    map.put("direction", mdl.getDirection());
    
    if (!mdl.getCoordinationcorsses().isEmpty()) {
      Iterator<Coordinationcorss> iterator = mdl.getCoordinationcorsses().iterator();
      int roadnum = 0;
      double allcrossnum = Math.ceil(mdl.getCoordinationcorsses().size() / 2);
      double navIndexMax = Math.ceil(allcrossnum / 6.0D);
      
      while (iterator.hasNext()) {
        Coordinationcorss temp = iterator.next();
        if (temp.getBasCross() != null) {
          roadnum++;
          Map<String, Object> m = new HashMap<String, Object>();
          m.put("seq", temp.getId().getSeq());
          m.put("crossname", temp.getBasCross() == null ? "" : temp.getBasCross().getName());
          m.put("crossid", temp.getBasCross() == null ? "" : temp.getBasCross().getCrossid());
          m.put("routename", temp.getBasRoute() == null ? "" : temp.getBasRoute().getName());
          m.put("indirection", temp.getIndirection() == null ? "" : temp.getIndirection());
          m.put("outdirection", temp.getOutdirection() == null ? "" : temp.getOutdirection());
          m.put("inlight", temp.getInlight() == null ? "" : temp.getInlight());
          m.put("outlight", temp.getOutlight() == null ? "" : temp.getOutlight());
          m.put("tonextcrosslength", temp.getTonextcrosslength() == null ? "" : temp.getTonextcrosslength());
          m.put("greenlanerate", temp.getGreenlanerate() == null ? "" : temp.getGreenlanerate());
          m.put("navIndexMax", Double.valueOf(navIndexMax));
          
          switch (page.intValue()) {
            case 0:
              al.add(m);
              break;
            case 1:
              if (roadnum < page.intValue() * 5 + 1) {
                al.add(m);
              }
              break;
            default:
              if ((roadnum > (page.intValue() - 1) * 5) && (roadnum < page.intValue() * 5 + 1)) {
                al.add(m);
              }
              break;
          }
        }
      }
      map.put("coordinationcorss", al);
    }
    map.put("success", "ok");
    
    // Convert to JSON using FastJSON
    this.resultObj = (JSONObject) JSON.toJSON(map);
    System.out.println(this.resultObj.toString());
    setResultObj(this.resultObj);
  }
 
  public String LoadJsonPeriodByWeek() throws Exception
  {
    Integer lineid = Integer.valueOf(ServletActionContext.getRequest().getParameter("LINEID"));
    Integer week = Integer.valueOf(ServletActionContext.getRequest().getParameter("dayweek"));
    List<Coordinationperiod> mdllist = this.CoordinationLineService.FindPeriodByWeek(lineid, week);
 
    ArrayList<Map<String, Object>> al = new ArrayList<Map<String, Object>>();
    Map<String, Object> map = new HashMap<String, Object>();
 
    if (!mdllist.isEmpty()) {
      Iterator<Coordinationperiod> iterator = mdllist.iterator();
      while (iterator.hasNext()) {
        Coordinationperiod temp = iterator.next();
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
        m.put("speed", temp.getSpeed());
 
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
    Integer lineid = Integer.valueOf(ServletActionContext.getRequest().getParameter("LINEID"));
 
    Boolean onlylineperiod = Boolean.valueOf(false);
    if (ServletActionContext.getRequest().getParameter("control") != null) {
      int control = Integer.valueOf(ServletActionContext.getRequest().getParameter("control")).intValue();
      onlylineperiod = Boolean.valueOf(control == 1);
    }
 
    List<BasSpecialperiod> speciallist = new BasSpecialPeriodService().FindAll();
 
    List<Coordinationperiod> mdllist = this.CoordinationLineService.FindPeriodBySpecial(lineid);
 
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
            m.put("speed", mdllist.get(i).getSpeed());
            findcount = 1;
            break;
          }
        }
        
        if (findcount == 0) {
          m.put("itemid", "-1");
          m.put("checked", "0");
          m.put("speed", Integer.valueOf(0));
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
        
        if (((onlylineperiod.booleanValue()) && (findcount == 1)) || (!onlylineperiod.booleanValue())) {
          al.add(m);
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
      map.put("rows", al);
      map.put("total", Integer.valueOf(mdllist.size()));
    }
    
    // Convert to JSON using FastJSON
    this.resultObj = (JSONObject) JSON.toJSON(map);
    System.out.println(this.resultObj.toString());
    setResultObj(this.resultObj);
 
    return "jsonloadinitholiday";
  }
 
  public String LoadJsonInitHolidayForCombox() throws Exception
  {
    List<BasHoliday> mdllist = new BasHolidayService().FindAll();
 
    ArrayList<Map<String, Object>> al = new ArrayList<Map<String, Object>>();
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
    }
 
    // Convert to JSON array using FastJSON
    this.resultArray = JSON.parseArray(JSON.toJSONString(al));
    System.out.println(this.resultArray.toString());
    setResultArray(this.resultArray);
    return this.JSONARRAYSINESSMESSAGE;
  }
 
  public String LoadJsonPeriodByHoliday() throws Exception
  {
    Integer lineid = Integer.valueOf(ServletActionContext.getRequest().getParameter("LINEID"));
    Integer holidayid = Integer.valueOf(ServletActionContext.getRequest().getParameter("holidayid"));
    List<Coordinationperiod> mdllist = this.CoordinationLineService.FindPeriodByHolidayDay(lineid, holidayid);
 
    ArrayList<Map<String, Object>> al = new ArrayList<Map<String, Object>>();
    Map<String, Object> map = new HashMap<String, Object>();
 
    if (!mdllist.isEmpty()) {
      Iterator<Coordinationperiod> iterator = mdllist.iterator();
      while (iterator.hasNext()) {
        Coordinationperiod temp = iterator.next();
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
        m.put("speed", temp.getSpeed());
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