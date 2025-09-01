package com.smp.sysSet.action;
 
import com.opensymphony.xwork2.ModelDriven;
import com.smp.base.BaseAction;
import com.smp.sysSet.domain.BasHoliday;
import com.smp.sysSet.domain.BasSpecialperiod;
import com.smp.sysSet.domain.Coordinationcorss;
import com.smp.sysSet.domain.Coordinationline;
import com.smp.sysSet.domain.Coordinationperiod;
import com.smp.sysSet.domain.Coordinationperiodcontrol;
import com.smp.sysSet.domain.CoordinationperiodcontrolId;
import com.smp.sysSet.domain.Greenspeed;
import com.smp.sysSet.domain.Signal;
import com.smp.sysSet.serviceImpl.BasHolidayService;
import com.smp.sysSet.serviceImpl.BasSpecialPeriodService;
import com.smp.sysSet.serviceImpl.CommonService;
import com.smp.sysSet.serviceImpl.CoordinationLineService;
import com.smp.sysSet.serviceImpl.SignalService;
import greenwave.entrance;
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
 
public class CoordinationLinePeriodControlAction extends BaseAction
  implements ModelDriven<Coordinationperiodcontrol>, ServletRequestAware
{
  private static final long serialVersionUID = -2935007868903382201L;
  private CoordinationLineService CoordinationLineService = new CoordinationLineService();
  private Coordinationline coordinationline = new Coordinationline();
  private Coordinationperiod coordinationperiod = new Coordinationperiod();
  private Coordinationperiodcontrol coordinationperiodcontrol = new Coordinationperiodcontrol();
  private String name;
  private String direction;
  private List<Coordinationperiod> coordinationperiodlist;
  private List<Coordinationperiodcontrol> coordinationperiodcontrollist;
  private int startPeriod;
  private int endPeriod;
  private int minGreenWaveSpeed;
 
  public Coordinationperiodcontrol getCoordinationperiodcontrol()
  {
    return this.coordinationperiodcontrol;
  }
 
  public void setCoordinationperiodcontrol(Coordinationperiodcontrol coordinationperiodcontrol)
  {
    this.coordinationperiodcontrol = coordinationperiodcontrol;
  }
 
  public Coordinationperiod getCoordinationperiod() {
    return this.coordinationperiod;
  }
 
  public void setCoordinationperiod(Coordinationperiod coordinationperiod) {
    this.coordinationperiod = coordinationperiod;
  }
 
  public Coordinationperiodcontrol getModel() {
    return this.coordinationperiodcontrol;
  }
 
  public Coordinationline getCoordinationLine() {
    return this.coordinationline;
  }
 
  public void setCoordinationLine(Coordinationline Coordinationline) {
    this.coordinationline = Coordinationline;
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
 
  public List<Coordinationperiodcontrol> getCoordinationperiodcontrollist()
  {
    return this.coordinationperiodcontrollist;
  }
 
  public void setCoordinationperiodcontrollist(List<Coordinationperiodcontrol> coordinationperiodcontrollist)
  {
    this.coordinationperiodcontrollist = coordinationperiodcontrollist;
  }
 
  public List<Coordinationperiod> getCoordinationperiodlist() {
    return this.coordinationperiodlist;
  }
 
  public void setCoordinationperiodlist(List<Coordinationperiod> coordinationperiodlist)
  {
    this.coordinationperiodlist = coordinationperiodlist;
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
 
  private void PrepareCommitData() throws Exception
  {
    Integer periodid = Integer.valueOf(ServletActionContext.getRequest().getParameter("periodid"));
    Coordinationperiod period = new CoordinationLineService().FindPeriodByID(periodid);
    
    // Convert string to JSONObject using FastJSON
    this.resultObj = JSON.parseObject(getJsonObjects());
    Map<String, Object> map = new HashMap<String, Object>();
    for (String key : this.resultObj.keySet()) {
      map.put(key, this.resultObj.get(key));
    }
 
    // Parse JSON array using FastJSON
    JSONArray array = JSON.parseArray(map.get("coordinationperiodcontrol").toString());
 
    List<Coordinationperiodcontrol> list = new ArrayList<Coordinationperiodcontrol>();
    for (int i = 0; i < array.size(); i++) {
      JSONObject jsonObject = array.getJSONObject(i);
      Coordinationperiodcontrol tmpperiodcontrol = new Coordinationperiodcontrol();
      tmpperiodcontrol.setschemeno(Short.valueOf((short)jsonObject.getIntValue("schemeno")));
      CoordinationperiodcontrolId Id = new CoordinationperiodcontrolId();
      Id.setCoordinationperiod(period);
      Id.setSignal(new SignalService().FindById(Integer.valueOf(jsonObject.getIntValue("sigid"))));
      tmpperiodcontrol.setId(Id);
 
      list.add(tmpperiodcontrol);
    }
    this.coordinationperiodcontrollist = list;
  }
 
  public void UpdateInAction()
    throws Exception
  {
  }
 
  protected void AddInAction() throws Exception
  {
    Integer lineid = Integer.valueOf(ServletActionContext.getRequest().getParameter("LINEID"));
    PrepareCommitData();
    this.CoordinationLineService.InsertScheme(lineid, this.coordinationperiodcontrollist);
  }
 
  protected void DelInAction()
    throws Exception
  {
  }
 
  protected void LoadInAction()
    throws Exception
  {
  }
 
  protected void LoadJsonListInAction()
    throws Exception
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
        
        if (findcount > 0) {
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
 
  protected void LoadJsonBusinessInAction() throws Exception
  {
    Integer lineid = Integer.valueOf(ServletActionContext.getRequest().getParameter("LINEID"));
    Integer periodid = Integer.valueOf(ServletActionContext.getRequest().getParameter("periodid"));
 
    List<Object[]> mdllist = this.CoordinationLineService.FindSchemeByPeriod(lineid, periodid);
    ArrayList<Map<String, Object>> al = new ArrayList<Map<String, Object>>();
    Map<String, Object> map = new HashMap<String, Object>();
    
    if (mdllist.size() != 0) {
      Iterator<Object[]> iterator = mdllist.iterator();
      while (iterator.hasNext()) {
        Object[] temp = iterator.next();
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("schemeno", ((Coordinationperiodcontrol)temp[0]).getschemeno());
        m.put("signalid", ((Signal)temp[1]).getSigid());
        m.put("signalname", ((Signal)temp[1]).getBasCross().getName() + ((Signal)temp[1]).getIp());
        al.add(m);
      }
      map.put("total", Integer.valueOf(mdllist.size()));
      map.put("rows", al);
    }
    
    // Convert to JSON using FastJSON
    this.resultObj = (JSONObject) JSON.toJSON(map);
    System.out.println(this.resultObj.toString());
    setResultObj(this.resultObj);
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
 
  public String CreateScheme() throws Exception
  {
    CoordinationLineService CoordinationLineService = new CoordinationLineService();
    Integer lineid = Integer.valueOf(ServletActionContext.getRequest().getParameter("LINEID"));
    List<Greenspeed> mdllist = CoordinationLineService.FindSpeed(lineid);
    Coordinationline mdl = CoordinationLineService.FindById(lineid);
    int crossNum = 0;
    List<Double> plengthList = new ArrayList<Double>();
    List<Double> prateList = new ArrayList<Double>();
    
    if (!mdl.getCoordinationcorsses().isEmpty()) {
      Iterator<Coordinationcorss> iterator = mdl.getCoordinationcorsses().iterator();
      while (iterator.hasNext()) {
        Coordinationcorss temp = iterator.next();
        if (temp.getBasCross() != null) {
          crossNum++;
          plengthList.add(Double.valueOf(temp.getTonextcrosslength() == null ? "0" : temp.getTonextcrosslength().toString()));
 
          if (crossNum > 1) {
            prateList.add(Double.valueOf(temp.getGreenlanerate() == null ? "0" : temp.getGreenlanerate().toString()));
          }
        }
      }
    }
 
    for (int i = 0; i < mdllist.size(); i++) {
      double pgreenspeed = mdllist.get(i).getSpeed().doubleValue();
 
      int pmaxIntersection = crossNum - 1;
      double[] plength = new double[15];
      for (int index = 0; index < plength.length; index++) {
        plength[index] = 0.0D;
      }
      for (int index = 0; index < prateList.size(); index++) {
        //plength[index] = plengthList.get(index).doubleValue();
        plength[index] = 5000;
      }
 
      double[] prate = new double[15];
      for (int index = 0; index < prate.length; index++) {
        prate[index] = 0.0D;
      }
 
      for (int index = 0; index < prateList.size(); index++) {
        //prate[index] = prateList.get(index).doubleValue();
        prate[index]=0.6;
      }
 
      double[] pcycle = { this.endPeriod, this.startPeriod };
      double[] pmingreenwave = { this.minGreenWaveSpeed };
      System.out.println("**********CallGreenWave**********");
      String[] greenparam = entrance.CallGreenWave(pgreenspeed, pmaxIntersection, plength, prate, pcycle, pmingreenwave);
 
      CommonService cs = new CommonService();
      // phase diff, speed, cycle
      cs.GreenWaveAlgorithm(lineid.intValue(), pgreenspeed, greenparam[0], greenparam[1], greenparam[2]);
    }
 
    new CommonService().updateCoordinatorIssued(lineid.intValue());
 
    return "ok";
  }
 
  public String UpdateCoordinationCorss() throws Exception {
    Integer lineid = Integer.valueOf(ServletActionContext.getRequest().getParameter("LINEID"));
    CommonService cs = new CommonService();
    cs.UpdateCoordinationCorss(lineid.intValue());
    return this.INSERTMESSAGE;
  }
 
  public int getStartPeriod()
  {
    return this.startPeriod;
  }
 
  public void setStartPeriod(int startPeriod) {
    this.startPeriod = startPeriod;
  }
 
  public int getEndPeriod() {
    return this.endPeriod;
  }
 
  public void setEndPeriod(int endPeriod) {
    this.endPeriod = endPeriod;
  }
 
  public int getMinGreenWaveSpeed() {
    return this.minGreenWaveSpeed;
  }
 
  public void setMinGreenWaveSpeed(int minGreenWaveSpeed) {
    this.minGreenWaveSpeed = minGreenWaveSpeed;
  }
}