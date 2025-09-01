package com.smp.sysSet.action;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.opensymphony.xwork2.ModelDriven;
import com.smp.base.BaseAction;
import com.smp.sysSet.domain.Signalbrt;
import com.smp.sysSet.serviceImpl.SignalService;
import com.smp.sysSet.serviceImpl.SignalbrtService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.struts2.ServletActionContext;

public class SignalbrtAction extends BaseAction
  implements ModelDriven<Signalbrt>
{
  private static final long serialVersionUID = 1L;
  private SignalbrtService Signalbrtservice = new SignalbrtService();
  private Signalbrt Signalbrt = new Signalbrt();
  private JSONObject resultObj;
  private JSONArray resultArray;

  public JSONArray getResultArray()
  {
    return this.resultArray;
  }

  public void setResultArray(JSONArray resultArray) {
    this.resultArray = resultArray;
  }

  public Signalbrt getModel() {
    return this.Signalbrt;
  }
  public JSONObject getResultObj() {
    return this.resultObj;
  }

  public void setResultObj(JSONObject resultObj) {
    this.resultObj = resultObj;
  }

  private String getMapFieldString(Map map, String filed) {
    return map.get(filed).toString();
  }

  private Integer getMapFieldInt(Map map, String filed) {
    return Integer.valueOf(map.get(filed).toString());
  }

  private Double getMapFieldDouble(Map map, String filed) {
    return Double.valueOf(map.get(filed).toString());
  }

  protected void AddInAction() throws Exception
  {
    Integer sigid = Integer.valueOf(ServletActionContext.getRequest().getParameter("sigid").toString());
    System.out.println(getJsonObjects());
    this.resultObj = JSON.parseObject(getJsonObjects());

    Map<String, Object> map = new HashMap<>();
    for (String key : this.resultObj.keySet()) {
      map.put(key, this.resultObj.get(key));
    }

    this.Signalbrt = new Signalbrt();
    this.Signalbrt.setBrtline(getMapFieldInt(map, "brtline"));
    this.Signalbrt.setDowndirection(getMapFieldString(map, "downdirection"));
    this.Signalbrt.setDowndistance(getMapFieldInt(map, "downdistance"));
    this.Signalbrt.setIsuse(getMapFieldString(map, "isuse"));
    this.Signalbrt.setMingreensecond(getMapFieldInt(map, "mingreensecond"));
    this.Signalbrt.setPriority(getMapFieldInt(map, "priority"));
    this.Signalbrt.setReps(getMapFieldInt(map, "reps"));
    this.Signalbrt.setSamephasededuct(getMapFieldString(map, "samephasededuct"));
    this.Signalbrt.setSpeed(getMapFieldDouble(map, "speed"));
    this.Signalbrt.setStep(getMapFieldInt(map, "step"));
    this.Signalbrt.setSwitchdistance(getMapFieldInt(map, "switchdistance"));
    this.Signalbrt.setUpdirection(getMapFieldString(map, "updirection"));
    this.Signalbrt.setUpdistance(getMapFieldInt(map, "updistance"));
    this.Signalbrt.setSignal(new SignalService().FindById(sigid));

    this.Signalbrtservice.save(this.Signalbrt);
  }

  protected void UpdateInAction() throws Exception
  {
    this.resultObj = JSON.parseObject(getJsonObjects());
    System.out.println(getJsonObjects());
    Map<String, Object> map = new HashMap<>();
    for (String key : this.resultObj.keySet()) {
      map.put(key, this.resultObj.get(key));
    }

    this.Signalbrt = this.Signalbrtservice.findById(getMapFieldInt(map, "signalbrtid"));

    this.Signalbrt.setBrtline(getMapFieldInt(map, "brtline"));
    this.Signalbrt.setDowndirection(getMapFieldString(map, "downdirection"));
    this.Signalbrt.setDowndistance(getMapFieldInt(map, "downdistance"));
    this.Signalbrt.setIsuse(getMapFieldString(map, "isuse"));
    this.Signalbrt.setMingreensecond(getMapFieldInt(map, "mingreensecond"));
    this.Signalbrt.setPriority(getMapFieldInt(map, "priority"));
    this.Signalbrt.setReps(getMapFieldInt(map, "reps"));
    this.Signalbrt.setSamephasededuct(getMapFieldString(map, "samephasededuct"));
    this.Signalbrt.setSpeed(getMapFieldDouble(map, "speed"));
    this.Signalbrt.setStep(getMapFieldInt(map, "step"));
    this.Signalbrt.setSwitchdistance(getMapFieldInt(map, "switchdistance"));
    this.Signalbrt.setUpdirection(getMapFieldString(map, "updirection"));
    this.Signalbrt.setUpdistance(getMapFieldInt(map, "updistance"));

    this.Signalbrtservice.Update(this.Signalbrt);
  }

  protected void DelInAction() throws Exception
  {
    Integer signalbrtid = Integer.valueOf(ServletActionContext.getRequest().getParameter("signalbrtid").toString());

    this.Signalbrtservice.delete(signalbrtid);
  }

  protected void LoadJsonListInAction() throws Exception
  {
    Integer sigid = Integer.valueOf(ServletActionContext.getRequest().getParameter("sigid").toString());
    List<Signalbrt> arrlist = this.Signalbrtservice.findAllWithSignal(sigid);
    ArrayList<Map<String, Object>> al = new ArrayList<>();
    Map<String, Object> map = new HashMap<>();
    for (int i = 0; i < arrlist.size(); i++) {
      Map<String, Object> m = new HashMap<>();
      m.put("signalbrtid", arrlist.get(i).getSignalbrtid());
      m.put("brtline", arrlist.get(i).getBrtline());
      m.put("downdirection", arrlist.get(i).getDowndirection());
      m.put("downdistance", arrlist.get(i).getDowndistance());
      m.put("isuse", arrlist.get(i).getIsuse());
      m.put("mingreensecond", arrlist.get(i).getMingreensecond());
      m.put("priority", arrlist.get(i).getPriority());
      m.put("reps", arrlist.get(i).getReps());
      m.put("samephasededuct", arrlist.get(i).getSamephasededuct());
      m.put("speed", arrlist.get(i).getSpeed());
      m.put("step", arrlist.get(i).getStep());
      m.put("switchdistance", arrlist.get(i).getSwitchdistance());
      m.put("updirection", arrlist.get(i).getUpdirection());
      m.put("updistance", arrlist.get(i).getUpdistance());
      al.add(m);
    }
    map.put("total", arrlist.size());
    map.put("rows", al);

    this.resultObj = (JSONObject) JSON.toJSON(map);
    System.out.println(this.resultObj.toString());
    setResultObj(this.resultObj);
  }

  public String isRouteIdExist() throws Exception {
    Integer sigid = Integer.valueOf(ServletActionContext.getRequest().getParameter("sigid").toString());

    this.resultObj = JSON.parseObject(getJsonObjects());
    Integer signalbrtid = Integer.valueOf(this.resultObj.getString("signalbrtid"));
    Integer brtline = Integer.valueOf(this.resultObj.getString("brtline"));

    boolean isExist = this.Signalbrtservice.isRouteIdExist(sigid, signalbrtid, brtline);

    Map<String, String> result = new HashMap<>();
    result.put("success", "ok");
    result.put("isExist", isExist ? "1" : "0");
    this.resultObj = (JSONObject) JSON.toJSON(result);
    System.out.println(this.resultObj.toString());
    setResultObj(this.resultObj);

    return "jsonbusiness";
  }
}