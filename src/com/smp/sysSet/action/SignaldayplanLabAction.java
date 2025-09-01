package com.smp.sysSet.action;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.opensymphony.xwork2.ModelDriven;
import com.smp.base.BaseAction;
import com.smp.sysSet.domain.Signaldayplanitem;
import com.smp.sysSet.domain.Signaldayplanlab;
import com.smp.sysSet.domain.Signalschemelab;
import com.smp.sysSet.serviceImpl.SignaldayplanLabService;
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

public class SignaldayplanLabAction extends BaseAction
  implements ModelDriven<Signaldayplanlab>, ServletRequestAware
{
  private static final long serialVersionUID = -2935007868903382201L;
  private HttpServletRequest request;
  private SignaldayplanLabService signaldayplanLabService = new SignaldayplanLabService();
  private Signaldayplanlab signaldayplanlab = new Signaldayplanlab();

  public Signaldayplanlab getSignaldayplanlab() { return this.signaldayplanlab; }

  public void setSignaldayplanlab(Signaldayplanlab signaldayplanlab)
  {
    this.signaldayplanlab = signaldayplanlab;
  }

  public Signaldayplanlab getModel() {
    return this.signaldayplanlab;
  }

  protected void AddpageInAction() throws Exception
  {
  }

  protected void EditpageInAction() throws Exception
  {
  }

  protected void LoadJsonListInAction() throws Exception
  {
    List<Signaldayplanlab> arrlist = this.signaldayplanLabService.FindAll();
    ArrayList<Map<String, Object>> al = new ArrayList<>();
    Map<String, Object> map = new HashMap<>();
    String shape = "";
    Integer shapeid = Integer.valueOf(10000);
    for (int i = 0; i < arrlist.size(); i++) {
      Map<String, Object> m = new HashMap<>();
      Map<String, Object> mf = new HashMap<>();
      if (arrlist.get(i).getShape().toString().equals(shape.toString())) {
        m.put("id", arrlist.get(i).getLabid());
        m.put("name", arrlist.get(i).getName());
        m.put("type", arrlist.get(i).getType() == null ? "" : arrlist.get(i).getType());
        m.put("strategytitle", arrlist.get(i).getStrategytitle() == null ? "" : arrlist.get(i).getStrategytitle());
        m.put("_parentId", shapeid);
        al.add(m);
      } else {
        shape = arrlist.get(i).getShape();
        shapeid = Integer.valueOf(shapeid.intValue() + 1);
        mf.put("id", shapeid);
        mf.put("name", arrlist.get(i).getShape());
        mf.put("type", "");
        mf.put("strategytitle", "");
        al.add(mf);

        m.put("id", arrlist.get(i).getLabid());
        m.put("name", arrlist.get(i).getName());
        m.put("type", arrlist.get(i).getType() == null ? "" : arrlist.get(i).getType());
        m.put("strategytitle", arrlist.get(i).getStrategytitle() == null ? "" : arrlist.get(i).getStrategytitle());
        m.put("_parentId", shapeid);
        al.add(m);
      }
    }
    map.put("total", Integer.valueOf(arrlist.size()));
    map.put("rows", al);

    this.resultObj = (JSONObject) JSON.toJSON(map);
    System.out.println(this.resultObj.toString());
    setResultObj(this.resultObj);
  }

  protected void LoadJsonBusinessInAction() throws Exception
  {
    Integer labid = Integer.valueOf(ServletActionContext.getRequest().getParameter("LABID"));

    Signaldayplanlab mdl = this.signaldayplanLabService.FindById(labid);

    ArrayList<Map<String, Object>> al = new ArrayList<>();
    Map<String, Object> map = new HashMap<>();
    map.put("labid", mdl.getLabid());
    map.put("name", mdl.getName());
    map.put("shape", mdl.getShape() == null ? "" : mdl.getShape());
    map.put("strategytitle", mdl.getStrategytitle());
    map.put("type", mdl.getType());

    if (mdl.getSignaldayplanitems().size() > 0) {
      Iterator<Signaldayplanitem> iterator = mdl.getSignaldayplanitems().iterator();
      while (iterator.hasNext()) {
        Signaldayplanitem temp = iterator.next();
        Map<String, Object> m = new HashMap<>();
        m.put("period", temp.getPeriod());
        m.put("schemeid", temp.getSignalschemelab() == null ? "" : temp.getSignalschemelab().getLabid());
        m.put("starthour", temp.getStarthour());
        m.put("startminute", temp.getStartminute());
        m.put("startsecond", temp.getStartsecond());
        m.put("endhour", temp.getEndhour() == null ? "" : temp.getEndhour());
        m.put("endminute", temp.getEndminute() == null ? "" : temp.getEndminute());
        m.put("endsecond", temp.getEndsecond() == null ? "" : temp.getEndsecond());
        al.add(m);
      }
      map.put("total", Integer.valueOf(mdl.getSignaldayplanitems().size()));
      map.put("rows", al);
    }
    this.resultObj = (JSONObject) JSON.toJSON(map);
    System.out.println(this.resultObj.toString());
    setResultObj(this.resultObj);
  }

  private void PrepareCommitData(Integer labid) throws Exception {
    String onePeriod = null; String oneScheme = null; String onePeriodID = null;
    String[] onePeriodList = null;
    System.out.println(getJsonObjects());
    if (labid.intValue() > 0)
      this.signaldayplanlab = this.signaldayplanLabService.FindById(labid);
    else {
      this.signaldayplanlab = new Signaldayplanlab();
    }
    System.out.println(getJsonObjects());
    this.resultObj = JSON.parseObject(getJsonObjects());
    Map<String, Object> map = new HashMap<>();
    for (String key : this.resultObj.keySet()) {
      map.put(key, this.resultObj.get(key));
    }

    this.signaldayplanlab.setShape(this.resultObj.getString("shape"));
    this.signaldayplanlab.setName(this.resultObj.getString("name"));
    this.signaldayplanlab.setType(this.resultObj.getString("type"));
    this.signaldayplanlab.setIsactive("1");
    this.signaldayplanlab.setStrategytitle(this.resultObj.getString("strategytitle"));

    JSONArray array = JSON.parseArray(map.get("signaldayplanitem").toString());

    Set<Signaldayplanitem> signaldayplanitems = new HashSet<>(array.size());
    for (int i = 0; i < array.size(); i++) {
      Signaldayplanitem planperiod = new Signaldayplanitem();
      onePeriodID = array.getJSONObject(i).getString("myperiodid");
      if (onePeriodID.equals("none"))
        planperiod.setPeriod(null);
      else
        planperiod.setPeriod(Integer.valueOf(onePeriodID));
      onePeriod = array.getJSONObject(i).getString("myperiod");
      oneScheme = array.getJSONObject(i).getString("myscheme");
      onePeriodList = onePeriod.split(":");
      planperiod.setStarthour(Integer.valueOf(onePeriodList[0]));
      planperiod.setStartminute(Integer.valueOf(onePeriodList[1]));
      planperiod.setStartsecond(Integer.valueOf(onePeriodList[2]));
      if (oneScheme.equals("none")) {
        planperiod.setSignalschemelab(null);
      } else {
        Signalschemelab signalscheme = new Signalschemelab();
        signalscheme.setLabid(Integer.valueOf(Integer.parseInt(oneScheme)));
        planperiod.setSignalschemelab(signalscheme);
      }
      planperiod.setSignaldayplanlab(this.signaldayplanlab);
      signaldayplanitems.add(planperiod);
    }
    this.signaldayplanlab.setSignaldayplanitems(signaldayplanitems);
  }

  protected void AddInAction() throws Exception
  {
    PrepareCommitData(Integer.valueOf(0));
    this.signaldayplanLabService.Insert(this.signaldayplanlab);
  }

  protected void UpdateInAction() throws Exception
  {
    Integer labid = Integer.valueOf(ServletActionContext.getRequest().getParameter("LABID"));
    PrepareCommitData(labid);
    this.signaldayplanLabService.Update(this.signaldayplanlab);
  }

  protected void DelInAction() throws Exception
  {
    Integer labid = Integer.valueOf(ServletActionContext.getRequest().getParameter("LABID"));
    this.signaldayplanlab = this.signaldayplanLabService.FindById(labid);
    this.signaldayplanlab.setIsactive("0");
    this.signaldayplanLabService.Update(this.signaldayplanlab);
  }

  public void setServletRequest(HttpServletRequest arg0) {
    setRequest(arg0);
  }

  public void setRequest(HttpServletRequest request) {
    this.request = request;
  }

  public HttpServletRequest getRequest() {
    return this.request;
  }
}