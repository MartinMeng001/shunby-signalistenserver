package com.smp.sysSet.action;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.opensymphony.xwork2.ModelDriven;
import com.smp.base.SignalBaseAction;
import com.smp.sysSet.domain.Signal;
import com.smp.sysSet.domain.Signaldetector;
import com.smp.sysSet.serviceImpl.SignalDetectorService;
import com.smp.sysSet.serviceImpl.SignalService;
import communicate.ownCommand.ownDetectionPeriodEntry;
import communicate.ownCommand.ownDetectorEntry;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.servlet.http.HttpServletRequest;
import org.apache.struts2.ServletActionContext;
import org.apache.struts2.interceptor.ServletRequestAware;

public class SignalDetectorAction extends SignalBaseAction
  implements ModelDriven<Signaldetector>, ServletRequestAware
{
  private static final long serialVersionUID = -2935007868903382201L;
  private SignalDetectorService SignalDetectorService = new SignalDetectorService();
  private Signaldetector signaldetector = new Signaldetector();
  private String cycle;
  private List<Signaldetector> signaldetectorlist;

  public Signaldetector getModel()
  {
    return this.signaldetector;
  }
  public Signaldetector getSignaldetector() {
    return this.signaldetector;
  }
  public void setSignaldetector(Signaldetector Signaldetector) {
    this.signaldetector = Signaldetector;
  }

  public String getCycle()
  {
    return this.cycle;
  }
  public void setCycle(String cycle) {
    this.cycle = cycle;
  }

  public List<Signaldetector> getSignaldetectorlist()
  {
    return this.signaldetectorlist;
  }

  public void setSignaldetectorlist(List<Signaldetector> signaldetectorlist) {
    this.signaldetectorlist = signaldetectorlist;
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

  public void PrepareCommitData() throws Exception {
    try
    {
      int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
      this.resultObj = JSON.parseObject(getJsonObjects());
      Map<String, Object> map = new HashMap<>();
      for (String key : this.resultObj.keySet()) {
        map.put(key, this.resultObj.get(key));
      }

      JSONArray array = JSON.parseArray(map.get("detector").toString());
      List<Signaldetector> list = new ArrayList<>();
      for (int i = 0; i < array.size(); i++) {
        JSONObject jsonObject = array.getJSONObject(i);
        list.add(JSON.toJavaObject(jsonObject, Signaldetector.class));
      }

      Signal signal = new SignalService().FindById(Integer.valueOf(id));
      for (int i = 0; i < list.size(); i++) {
        list.get(i).setSignal(signal);
      }

      this.signaldetectorlist = list;
    }
    catch(Exception e)
    {
      System.out.println(e.toString());
    }
  }

  protected void AddInAction() throws Exception {
    PrepareCommitData();
    this.SignalDetectorService.Update(this.signaldetectorlist);
  }

  protected void UpdateInAction() throws Exception {
    try
    {
      System.out.println("UpdateInAction");
      PrepareCommitData();System.out.println("PrepareCommitData");
      this.SignalDetectorService.Update(this.signaldetectorlist);System.out.println("SignalDetectorService");
      Map<String, Object> rtnmap = new HashMap<>();
      //int id = Integer.valueOf(GetParameter("SIGID")).intValue();
      //Signal signal = new SignalService().FindById(Integer.valueOf(id));
      //signal.setDetectcycle(Integer.valueOf(getCycle()));
      //new SignalService().Update(signal);System.out.println("SignalService");
      rtnmap.put("success", "ok");

      this.resultObj = (JSONObject) JSON.toJSON(rtnmap);
      System.out.println(this.resultObj.toString());
      setResultObj(this.resultObj);     
    }
    catch(Exception e)
    {
      System.out.println(e.toString());
    }
  }

  protected void DelInAction() throws Exception
  {
  }

  protected void LoadInAction() throws Exception
  {
  }

  protected void LoadJsonListInAction() throws Exception
  {
    int id = Integer.valueOf(GetParameter("SIGID")).intValue();
    Signal signal = new SignalService().FindById(Integer.valueOf(id));
    List<Signaldetector> arrlist = this.SignalDetectorService.FindBySingalId(Integer.valueOf(id));
    ArrayList<Object> al = new ArrayList<>();
    Map<String, Object> map = new HashMap<>();
    for (int i = 0; i < arrlist.size(); i++) {
      Map<String, Object> m = new HashMap<>();
      m.put("itemid", Long.valueOf(arrlist.get(i).getItemid()));
      m.put("code", arrlist.get(i).getCode() == null ? "" : arrlist.get(i).getCode());
      m.put("seq", arrlist.get(i).getSeq() == null ? "" : arrlist.get(i).getSeq());
      m.put("type", arrlist.get(i).getType() == null ? "" : arrlist.get(i).getType());
      m.put("feature", arrlist.get(i).getFeature() == null ? "" : arrlist.get(i).getFeature());
      m.put("direction", arrlist.get(i).getDirection() == null ? "" : arrlist.get(i).getDirection());
      m.put("laneno", arrlist.get(i).getLaneno() == null ? "" : arrlist.get(i).getLaneno());
      m.put("lengthtocross", arrlist.get(i).getLengthtocross() == null ? "" : arrlist.get(i).getLengthtocross());
      m.put("haswrite", arrlist.get(i).getHaswrite());
      m.put("available", arrlist.get(i).getAvailable());
      m.put("ip", arrlist.get(i).getIp() == null ? "" : arrlist.get(i).getIp());
      m.put("portno", Integer.valueOf(arrlist.get(i).getPortno() == null ? 0 : arrlist.get(i).getPortno().intValue()));
      m.put("forstopdistance", arrlist.get(i).getLengthtostop() == null ? "" : arrlist.get(i).getLengthtostop());
      m.put("stauratiorate", arrlist.get(i).getSaturationrate() == null ? "" : arrlist.get(i).getSaturationrate());
      m.put("staurationtime", arrlist.get(i).getSaturationsecond() == null ? "" : arrlist.get(i).getSaturationsecond());
      m.put("staurationcount", arrlist.get(i).getSaturationnum() == null ? "" : arrlist.get(i).getSaturationnum());
      al.add(m);
    }
    map.put("total", Integer.valueOf(arrlist.size()));
    map.put("rows", al);
    map.put("cycle", signal.getDetectcycle() == null ? "" : signal.getDetectcycle());

    this.resultObj = (JSONObject) JSON.toJSON(map);
    //System.out.println(this.resultObj.toString());
    setResultObj(this.resultObj);
  }

  protected void LoadJsonInitInAction() throws Exception
  {
  }

  protected void LoadJsonBusinessInAction() throws Exception {
  }

  protected void LoadListInAction() throws Exception {
    int id = Integer.valueOf(GetParameter("SIGID")).intValue();
    this.signaldetectorlist = this.SignalDetectorService.FindBySingalId(Integer.valueOf(id));
  }

  protected void signalreadtoDB() throws Exception {
  }

  protected void signalreadtoView() throws Exception {
    this.resultObj = JSON.parseObject(getJsonObjects());
    Map<String, Object> map = new HashMap<>();
    for (String key : this.resultObj.keySet()) {
      map.put(key, this.resultObj.get(key));
    }

    JSONArray array = JSON.parseArray(map.get("detector").toString());
    List<Signaldetector> list = new ArrayList<>();
    for (int i = 0; i < array.size(); i++) {
      JSONObject jsonObject = array.getJSONObject(i);
      list.add(JSON.toJavaObject(jsonObject, Signaldetector.class));
    }

    list = GetDetectors(list);

    ArrayList<Object> al = new ArrayList<>();
    Map<String, Object> rtnmap = new HashMap<>();
    for (int i = 0; i < list.size(); i++) {
      Map<String, Object> m = new HashMap<>();
      m.put("itemid", Long.valueOf(list.get(i).getItemid()));
      m.put("code", list.get(i).getCode() == null ? "" : list.get(i).getCode());
      m.put("seq", list.get(i).getSeq() == null ? "" : list.get(i).getSeq());
      m.put("type", list.get(i).getType() == null ? "" : list.get(i).getType());
      m.put("feature", list.get(i).getFeature() == null ? "" : list.get(i).getFeature());
      m.put("direction", list.get(i).getDirection() == null ? "" : list.get(i).getDirection());
      m.put("laneno", list.get(i).getLaneno() == null ? "" : list.get(i).getLaneno());
      m.put("lengthtocross", list.get(i).getLengthtocross() == null ? "" : list.get(i).getLengthtocross());
      m.put("haswrite", list.get(i).getHaswrite());
      m.put("available", list.get(i).getAvailable());
      m.put("ip", list.get(i).getIp() == null ? "" : list.get(i).getIp());
      m.put("portno", Integer.valueOf(list.get(i).getPortno() == null ? 0 : list.get(i).getPortno().intValue()));
      m.put("forstopdistance", list.get(i).getLengthtostop() == null ? "" : list.get(i).getLengthtostop());
      m.put("stauratiorate", list.get(i).getSaturationrate() == null ? "" : list.get(i).getSaturationrate());
      m.put("staurationtime", list.get(i).getSaturationsecond() == null ? "" : list.get(i).getSaturationsecond());
      m.put("staurationcount", list.get(i).getSaturationnum() == null ? "" : list.get(i).getSaturationnum());
      al.add(m);
    }
    rtnmap.put("total", Integer.valueOf(al.size()));
    rtnmap.put("rows", al);

    Integer cycle = GetDetectorCycle();
    rtnmap.put("cycle", cycle == null ? "" : cycle);
    rtnmap.put("success", cycle == null ? "" : "ok");

    this.resultObj = (JSONObject) JSON.toJSON(rtnmap);
    setResultObj(this.resultObj);
  }

  private List<Signaldetector> GetDetectors(List<Signaldetector> modellist) {
    int[] Detectors = new int[32];
    ownDetectorEntry rtn = this.ownsignal.getDetector(Detectors);
    if (rtn.getSucceed()) {
      for (int i = 0; i < modellist.size(); i++) {
        modellist.get(i).setDirection("");
        modellist.get(i).setFeature("");
        modellist.get(i).setLaneno(null);
        modellist.get(i).setLengthtocross(Double.valueOf(0.0D));
        modellist.get(i).setType("");
        modellist.get(i).setSeq(new BigDecimal(32));
        modellist.get(i).setAvailable("0");
      }

      for (int i = 0; i < rtn.getDetectorCount(); i++) {
        modellist.get(i).setType(String.valueOf(rtn.detectors.get(i).getDetectorType().getIndex()));
        String DetectorFunction = "";
        if (rtn.detectors.get(i).getDetectorFunction().getPhaseRequest()) DetectorFunction = "1";
        if (rtn.detectors.get(i).getDetectorFunction().getSensingControl()) DetectorFunction = "2";
        if (rtn.detectors.get(i).getDetectorFunction().getCollectionFlow()) DetectorFunction = "3";
        if (rtn.detectors.get(i).getDetectorFunction().getCollectionQueueLength()) DetectorFunction = "4";
        if (rtn.detectors.get(i).getDetectorFunction().getBuspriority()) DetectorFunction = "5";
        if (rtn.detectors.get(i).getDetectorFunction().getSignalPriority()) DetectorFunction = "6";
        modellist.get(i).setFeature(DetectorFunction);

        modellist.get(i).setDirection(String.valueOf(rtn.detectors.get(i).getDetectorPositionDirection().getIndex()));
        modellist.get(i).setLaneno(new BigDecimal(rtn.detectors.get(i).getDetectorPositionLaneNumber()));
        modellist.get(i).setSeq(new BigDecimal(i));
        modellist.get(i).setAvailable("1");
      }
    }
    return modellist;
  }

  private Integer GetDetectorCycle() {
    ownDetectionPeriodEntry rtn = this.ownsignal.getDetectionPeriod();
    if (rtn.getSucceed()) {
      return Integer.valueOf(rtn.Period);
    }
    return null;
  }

  protected void signalwritefromDB() throws Exception
  {
  }

  protected void signalwritefromView() throws Exception
  {
  }

  public void setServletRequest(HttpServletRequest arg0)
  {
    this.request = arg0;
  }
}