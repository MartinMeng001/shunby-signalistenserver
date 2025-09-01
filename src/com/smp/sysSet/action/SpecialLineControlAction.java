package com.smp.sysSet.action;
 
import com.opensymphony.xwork2.ModelDriven;
import com.smp.base.BaseAction;
import com.smp.common.Common;
import com.smp.common.TimeHelper;
import com.smp.sysSet.domain.BasCross;
import com.smp.sysSet.domain.BasRoute;
import com.smp.sysSet.domain.Signal;
import com.smp.sysSet.domain.Specialline;
import com.smp.sysSet.domain.Specialservicecontrol;
import com.smp.sysSet.domain.SpecialservicecontrolId;
import com.smp.sysSet.domain.Specialservicecross;
import com.smp.sysSet.domain.SpecialservicecrossId;
import com.smp.sysSet.serviceImpl.CommonService;
import com.smp.sysSet.serviceImpl.SignalService;
import com.smp.sysSet.serviceImpl.SpecialLineService;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;

import java.io.PrintStream;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.servlet.http.HttpServletRequest;
import org.apache.struts2.ServletActionContext;
import org.apache.struts2.interceptor.ServletRequestAware;
 
public class SpecialLineControlAction extends BaseAction
  implements ModelDriven<Specialservicecontrol>, ServletRequestAware
{
  private static final long serialVersionUID = -2935007868903382201L;
  private HttpServletRequest request;
  private SpecialLineService SpeciallineService = new SpecialLineService();
  private Specialservicecontrol specialservicecontrol = new Specialservicecontrol();

  private List<Specialservicecontrol> specialservicecontrollist = null;
  private int sid;
  private String name;
  private String direction;
  private String remark;
  private short speed;
  private Integer passsecond;
  private Date starttime;
  private Date endtime;
  private List<Specialline> speciallinelist;

  public Specialservicecontrol getModel()
  {
    return this.specialservicecontrol;
  }
  public Specialservicecontrol getSpecialservicecontrol() {
    return this.specialservicecontrol;
  }
  public void setSpecialservicecontrol(Specialservicecontrol specialservicecontrol) {
    this.specialservicecontrol = specialservicecontrol;
  }

  public List<Specialservicecontrol> getSpecialservicecontrollist()
  {
    return this.specialservicecontrollist;
  }

  public void setSpecialservicecontrollist(List<Specialservicecontrol> specialservicecontrollist) {
    this.specialservicecontrollist = specialservicecontrollist;
  }

  public int getSid() {
    return this.sid;
  }
  public void setSid(int sid) {
    this.sid = sid;
  }

  public HttpServletRequest getRequest()
  {
    return this.request;
  }
  public void setRequest(HttpServletRequest request) {
    this.request = request;
  }
  public String getRemark() {
    return this.remark;
  }
  public void setRemark(String remark) {
    this.remark = remark;
  }
  public short getSpeed() {
    return this.speed;
  }
  public void setSpeed(short speed) {
    this.speed = speed;
  }
  public Integer getPasssecond() {
    return this.passsecond;
  }
  public void setPasssecond(Integer passsecond) {
    this.passsecond = passsecond;
  }
  public Date getStarttime() {
    return this.starttime;
  }
  public void setStarttime(Date starttime) {
    this.starttime = starttime;
  }
  public Date getEndtime() {
    return this.endtime;
  }
  public void setEndtime(Date endtime) {
    this.endtime = endtime;
  }

  public String getName() {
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

  public List<Specialline> getSpeciallinelist()
  {
    return this.speciallinelist;
  }

  public void setSpeciallinelist(List<Specialline> speciallinelist) {
    this.speciallinelist = speciallinelist;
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

  public String Check() throws Exception
  {
    this.resultObj = JSON.parseObject(getJsonObjects());
    Map<String, Object> map = new HashMap<String, Object>();
    for (String key : this.resultObj.keySet()) {
      map.put(key, this.resultObj.get(key));
    }

    JSONArray array = JSON.parseArray(map.get("specialservicecontrol").toString());
    String checkmsg = "";
    for (int i = 0; i < array.size(); i++) {
      JSONObject jsonObject = array.getJSONObject(i);
      checkmsg = checkmsg + CheckPhase(jsonObject.getIntValue("signalid"), jsonObject.getIntValue("prephaseno"));
    }

    Map<String, Object> rtnmap = new HashMap<String, Object>();
    if (checkmsg.trim().equals(""))
      rtnmap.put("msg", "");
    else {
      rtnmap.put("msg", checkmsg);
    }

    this.resultObj = (JSONObject) JSON.toJSON(rtnmap);
    System.out.println(this.resultObj.toString());
    setResultObj(this.resultObj);
    return "ok";
  }

  private String CheckPhase(int sigid, int phaseno) throws Exception {
    String sql = "select *  from SignalPhase     where available = 1 and sigid=? and phaseNo=? ";

    List<Object> params = new ArrayList<Object>();
    params.add(Integer.valueOf(sigid));
    params.add(Integer.valueOf(phaseno));
    List<Object> arrlist = new CommonService().execSQLQuery(sql, params);
    return arrlist.size() == 0 ? "預設相位" + String.valueOf(phaseno) + "尚未设置，请先设置。" : "";
  }

  public void PrepareCommitData() throws Exception {
    Integer lineid = Integer.valueOf(ServletActionContext.getRequest().getParameter("LINEID"));
    Specialline line = this.SpeciallineService.FindById(lineid);

    this.resultObj = JSON.parseObject(getJsonObjects());
    Map<String, Object> map = new HashMap<String, Object>();
    for (String key : this.resultObj.keySet()) {
      map.put(key, this.resultObj.get(key));
    }

    JSONArray array = JSON.parseArray(map.get("specialservicecontrol").toString());

    List<Specialservicecontrol> list = new ArrayList<Specialservicecontrol>();
    for (int i = 0; i < array.size(); i++) {
      JSONObject jsonObject = array.getJSONObject(i);
      Specialservicecontrol control = new Specialservicecontrol();
      control.setPrephaseno(Short.valueOf((short)jsonObject.getIntValue("prephaseno")));
      control.setPrephasetime(Common.StringToDate(jsonObject.getString("prephasetime"), "yyyy-MM-dd HH:mm:ss"));
      control.setPrephaseclosetime(Common.StringToDate(jsonObject.getString("prephaseclosetime"), "yyyy-MM-dd HH:mm:ss"));

      Signal signal = new SignalService().FindById(Integer.valueOf(jsonObject.getIntValue("signalid")));
      control.setId(new SpecialservicecontrolId(line, signal));
      list.add(control);
    }
    this.specialservicecontrollist = list;
  }

  protected void AddInAction() throws Exception
  {
    Map<String, Object> rtnmap;	
    Boolean success;
    try {
      Integer lineid = Integer.valueOf(ServletActionContext.getRequest()
          .getParameter("LINEID"));
      PrepareCommitData();
      SpeciallineService.InsertControl(lineid, specialservicecontrollist);
      success = true;
    } catch (Exception e) {
      success = false;
    }
    rtnmap = new HashMap<String, Object>();
    rtnmap.put("success", success==true?"ok":"");					
    resultObj = (JSONObject) JSON.toJSON(rtnmap); 
    setResultObj(resultObj); 		
  }

  protected void UpdateInAction() throws Exception {
    Integer lineid = Integer.valueOf(ServletActionContext.getRequest().getParameter("LINEID"));
    PrepareCommitData();
    this.SpeciallineService.InsertControl(lineid, this.specialservicecontrollist);
  }

  protected void DelInAction()
    throws Exception
  {
  }

  protected void LoadInAction() throws Exception
  {
  }

  protected void LoadJsonListInAction() throws Exception
  {
  }

  protected void LoadJsonInitInAction() throws Exception
  {
    Integer lineid = Integer.valueOf(ServletActionContext.getRequest().getParameter("LINEID"));
    Integer page = Integer.valueOf(ServletActionContext.getRequest().getParameter("page"));

    String sql = "select a.crossid, b.sigid, c.shape, d.prephaseno,c.name   from specialservicecross a  join signal b on a.crossid = b.crossid  join bas_cross c on c.crossid = b.crossid  left join specialservicecontrol d on d.sigid=b.sigid and d.sid=a.sid where a.sid=? order by a.seq asc ";

    List<Object> params = new ArrayList<Object>();
    params.add(lineid);
    List<Object> siglist = new CommonService().execSQLQuery(sql, params);

    Specialline mdl = this.SpeciallineService.FindById(lineid);

    double speed = mdl.getSpeed().doubleValue();
    Date starttime = mdl.getStarttime();
    int passsecond = mdl.getPasssecond().intValue();
    int closeappendsecond = passsecond > 30 ? passsecond : 30;

    ArrayList<Map<String, Object>> al = new ArrayList<Map<String, Object>>();
    Map<String, Object> map = new HashMap<String, Object>();
    map.put("cid", mdl.getSid());
    map.put("name", mdl.getName());
    map.put("direction", mdl.getDirection());

    if (!mdl.getSpecialservicecrosses().isEmpty())
    {
      int roadnum = 0;
      double allcrossnum = Math.ceil(mdl.getSpecialservicecrosses().size() / 2.0D);
      double navIndexMax = Math.ceil(allcrossnum / 6.0D);

      int[] crosstonextlength = new int[100];
      int[] crosstobeginlength = new int[100];

      crosstobeginlength[0] = 0;
      int crossindex = 0;
      Iterator<Specialservicecross> iterator = mdl.getSpecialservicecrosses().iterator();
      while (iterator.hasNext()) {
        Specialservicecross temp = (Specialservicecross)iterator.next();
        if (temp.getBasRoute() != null) {
          crosstobeginlength[(crossindex + 1)] = (crosstobeginlength[crossindex] + temp.getBasRoute().getLength().intValue());
          crosstonextlength[crossindex] = temp.getBasRoute().getLength().intValue();
          crossindex++;
        }
      }

      crossindex = 0;
      iterator = mdl.getSpecialservicecrosses().iterator();
      while (iterator.hasNext()) {
        Specialservicecross temp = (Specialservicecross)iterator.next();
        if (temp.getBasCross() != null) {
          roadnum++;
          Map<String, Object> m = new HashMap<String, Object>();
          m.put("seq", temp.getId().getSeq());
          m.put("crossid", temp.getBasCross() == null ? "" : temp.getBasCross().getCrossid());
          m.put("crossname", temp.getBasCross() == null ? "" : temp.getBasCross().getName());
          m.put("routename", temp.getBasRoute() == null ? "" : temp.getBasRoute().getName());
          m.put("indirection", temp.getIndirection() == null ? "" : temp.getIndirection());
          m.put("outdirection", temp.getOutdirection() == null ? "" : temp.getOutdirection());
          m.put("tonextcrosslength", Integer.valueOf(crosstonextlength[crossindex]));
          m.put("tobegincrosslength", Integer.valueOf(crosstobeginlength[(crossindex + 1)]));

          Object[] o = (Object[])siglist.get(crossindex);
          m.put("sigid", String.valueOf(o[1]));
          m.put("shape", String.valueOf(o[2]));
          m.put("phaseno", o[3] == null ? "" : String.valueOf(o[3]));
          m.put("navIndexMax", Double.valueOf(navIndexMax));

          switch (page.intValue()) { 
            case 0:
              al.add(m); 
              break;
            case 1:
              if (roadnum < page.intValue() * 5 + 1) {
                Double appendsecond = Double.valueOf(crosstobeginlength[(crossindex + 1)] / (speed * 1000.0D / 3600.0D));
                m.put("begintime", TimeHelper.format(TimeHelper.getDateFromIntervalDate(starttime, appendsecond.intValue())));
                m.put("endtime", TimeHelper.format(TimeHelper.getDateFromIntervalDate(starttime, appendsecond.intValue() + closeappendsecond)));
                al.add(m); 
              } 
              break;
            default:
              if ((roadnum > (page.intValue() - 1) * 5) && (roadnum < page.intValue() * 5 + 1)) {
                Double appendsecond = Double.valueOf(crosstobeginlength[(crossindex + 1)] / (speed * 1000.0D / 3600.0D));
                m.put("begintime", TimeHelper.format(TimeHelper.getDateFromIntervalDate(starttime, appendsecond.intValue())));
                m.put("endtime", TimeHelper.format(TimeHelper.getDateFromIntervalDate(starttime, appendsecond.intValue() + closeappendsecond)));
                al.add(m);
              }
              break; 
          }
          crossindex++;
        }
      }
      map.put("coordinationcorss", al);
      map.put("crossnum", Double.valueOf(allcrossnum));
    }
    this.resultObj = (JSONObject) JSON.toJSON(map);
    System.out.println(this.resultObj.toString());
    setResultObj(this.resultObj);
  }

  protected void LoadJsonBusinessInAction() throws Exception
  {
    Integer lineid = Integer.valueOf(ServletActionContext.getRequest().getParameter("LINEID"));
    this.specialservicecontrollist = this.SpeciallineService.FindAllControl(lineid);

    ArrayList<Map<String, Object>> al = new ArrayList<Map<String, Object>>();
    Map<String, Object> map = new HashMap<String, Object>();

    Iterator<Specialservicecontrol> iterator = this.specialservicecontrollist.iterator();

    while (iterator.hasNext()) {
      Specialservicecontrol temp = (Specialservicecontrol)iterator.next();
      Map<String, Object> m = new HashMap<String, Object>();
      m.put("sigid", temp.getId().getSignal().getSigid());
      m.put("signalname", temp.getId().getSignal().getCode());
      m.put("prephaseno", temp.getPrephaseno() == null ? "" : temp.getPrephaseno());
      m.put("prephasetime", temp.getPrephasetime() == null ? "" : temp.getPrephasetime().toString());
      m.put("prephaseclosetime", temp.getPrephaseclosetime() == null ? "" : temp.getPrephaseclosetime().toString());
      al.add(m);
    }
    map.put("specialservicecontrol", al);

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

  protected void LoadBusinessInAction() throws Exception
  {
    Integer lineid = Integer.valueOf(ServletActionContext.getRequest().getParameter("LINEID"));
    this.specialservicecontrollist = this.SpeciallineService.FindAllControl(lineid);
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