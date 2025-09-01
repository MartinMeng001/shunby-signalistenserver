package com.smp.sysSet.action;

import com.opensymphony.xwork2.ModelDriven;
import com.smp.base.BaseAction;
import com.smp.common.ClearChild;
import com.smp.sysSet.domain.Signalexoutput;
import com.smp.sysSet.domain.Signalexoutputtime;
import com.smp.sysSet.serviceImpl.SignalExoutputService;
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

// Replace net.sf.json with FastJSON imports
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;

public class SignalExoutputAction extends BaseAction
  implements ModelDriven<Signalexoutput>, ServletRequestAware
{
  private static final long serialVersionUID = -2935007868903382201L;
  private SignalExoutputService SignalExoutputService = new SignalExoutputService();
  private Signalexoutput signalexoutput = new Signalexoutput();
  private String savailable;
  private List<Signalexoutput> signalexoutputlist;

  public Signalexoutput getModel()
  {
    return this.signalexoutput;
  }
  public Signalexoutput getSignalexoutput() {
    return this.signalexoutput;
  }
  public void setSignalexoutput(Signalexoutput Signalexoutput) {
    this.signalexoutput = Signalexoutput;
  }

  public String getSavailable()
  {
    return this.savailable;
  }
  public void setSavailable(String savailable) {
    this.savailable = savailable;
  }

  public List<Signalexoutput> getSignalexoutputlist()
  {
    return this.signalexoutputlist;
  }

  public void setSignalexoutputlist(List<Signalexoutput> signalexoutputlist) {
    this.signalexoutputlist = signalexoutputlist;
  }

  protected void ListpageInAction()
    throws Exception
  {
  }

  protected void AddpageInAction() throws Exception
  {
  }

  protected void EditpageInAction() throws Exception
  {
  }

  public void PrepareCommitData() throws Exception
  {
    int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
    
    // Replace JSONObject.fromObject with FastJSON parsing
    this.resultObj = JSON.parseObject(getJsonObjects());
    
    Map<String, Object> map = new HashMap<String, Object>();
    for (String key : resultObj.keySet()) {
      map.put(key, this.resultObj.get(key));
    }

    // Parse the "exoutput" array with FastJSON
    JSONArray array = JSON.parseArray(map.get("exoutput").toString());
    this.signalexoutputlist = this.SignalExoutputService.FindBySingalId(Integer.valueOf(id));
    
    for (int i = 0; i < this.signalexoutputlist.size(); i++) {
      JSONObject item = array.getJSONObject(i);
      ((Signalexoutput)this.signalexoutputlist.get(i)).setAvailable(item.getString("available"));

      // Parse the nested "exoutputtime" array
      JSONArray arrayin = JSON.parseArray(array.getJSONObject(0).getString("exoutputtime"));
      Set<Signalexoutputtime> signalexoutputtimes = new HashSet<Signalexoutputtime>();

      for (int j = 0; j < arrayin.size(); j++) {
        JSONObject obj = arrayin.getJSONObject(j);
        Signalexoutput signalexoutput = (Signalexoutput)this.signalexoutputlist.get(i);
        Signalexoutputtime signalexoutputtime = new Signalexoutputtime();
        signalexoutputtime.setSignalexoutput(signalexoutput);
        signalexoutputtime.setStarthour(obj.getInteger("starthour"));
        signalexoutputtime.setStartminute(obj.getInteger("startminute"));
        signalexoutputtime.setStartsecond(obj.getInteger("startsecond"));
        signalexoutputtime.setEndhour(obj.getInteger("endhour"));
        signalexoutputtime.setEndminute(obj.getInteger("endminute"));
        signalexoutputtime.setEndsecond(obj.getInteger("endsecond"));

        signalexoutputtimes.add(signalexoutputtime);
      }
      ((Signalexoutput)this.signalexoutputlist.get(i)).setSignalexoutputtimes(signalexoutputtimes);
    }
  }

  public void PrepareCommitDatatime() throws Exception {
    Integer id = Integer.valueOf(GetParameter("itemid").toString());
    
    // Replace JSONObject.fromObject with FastJSON parsing
    this.resultObj = JSON.parseObject(getJsonObjects());
    
    Map<String, Object> map = new HashMap<String, Object>();
    for (String key : resultObj.keySet()) {
      map.put(key, this.resultObj.get(key));
    }

    // Parse the "exoutputtime" array with FastJSON
    JSONArray array = JSON.parseArray(map.get("exoutputtime").toString());
    this.signalexoutput = this.SignalExoutputService.FindById(id);

    this.signalexoutput.setAvailable(getSavailable());
    Set<Signalexoutputtime> signalexoutputtimes = new HashSet<Signalexoutputtime>();

    for (int j = 0; j < array.size(); j++) {
      JSONObject obj = array.getJSONObject(j);
      Signalexoutputtime signalexoutputtime = new Signalexoutputtime();
      signalexoutputtime.setSignalexoutput(this.signalexoutput);
      signalexoutputtime.setStarthour(obj.getInteger("starthour"));
      signalexoutputtime.setStartminute(obj.getInteger("startminute"));
      signalexoutputtime.setStartsecond(obj.getInteger("startsecond"));
      signalexoutputtime.setEndhour(obj.getInteger("endhour"));
      signalexoutputtime.setEndminute(obj.getInteger("endminute"));
      signalexoutputtime.setEndsecond(obj.getInteger("endsecond"));

      signalexoutputtimes.add(signalexoutputtime);
    }
    this.signalexoutput.setSignalexoutputtimes(signalexoutputtimes);
  }

  protected void AddInAction() throws Exception
  {
    PrepareCommitData();
    this.SignalExoutputService.Update(this.signalexoutputlist);
  }

  protected void UpdateInAction() throws Exception {
    PrepareCommitDatatime();
    ClearChild.Clear(Integer.valueOf(GetParameter("itemid").toString()), "delete from SignalExoutputTime where itemid=");
    this.SignalExoutputService.UpdateOne(this.signalexoutput);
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
    int id = Integer.valueOf(GetParameter("SIGID")).intValue();
    List<Signalexoutput> arrlist = this.SignalExoutputService.FindBySingalId(Integer.valueOf(id));
    ArrayList<Map<String, Object>> al = new ArrayList<Map<String, Object>>();
    Map<String, Object> map = new HashMap<String, Object>();
    
    for (int i = 0; i < arrlist.size(); i++) {
      Map<String, Object> m = new HashMap<String, Object>();
      m.put("itemid", ((Signalexoutput)arrlist.get(i)).getItemid());
      m.put("code", ((Signalexoutput)arrlist.get(i)).getCode() == null ? "" : ((Signalexoutput)arrlist.get(i)).getCode());
      m.put("seq", ((Signalexoutput)arrlist.get(i)).getSeq() == null ? "" : ((Signalexoutput)arrlist.get(i)).getSeq());
      m.put("isvms", ((Signalexoutput)arrlist.get(i)).getIsvms() == null ? "" : ((Signalexoutput)arrlist.get(i)).getIsvms());
      m.put("haswrite", ((Signalexoutput)arrlist.get(i)).getHaswrite() == null ? "" : ((Signalexoutput)arrlist.get(i)).getHaswrite());
      m.put("available", ((Signalexoutput)arrlist.get(i)).getAvailable() == null ? "" : ((Signalexoutput)arrlist.get(i)).getAvailable());
      al.add(m);
    }

    map.put("total", Integer.valueOf(arrlist.size()));
    map.put("rows", al);

    // Replace JSONObject.fromObject with FastJSON conversion
    this.resultObj = (JSONObject) JSON.toJSON(map);
    System.out.println(this.resultObj.toString());
    setResultObj(this.resultObj);
  }

  protected void LoadJsonInitInAction() throws Exception
  {
  }

  protected void LoadJsonBusinessInAction() throws Exception
  {
    Integer id = Integer.valueOf(GetParameter("itemid").toString());
    Signalexoutput mdl = this.SignalExoutputService.FindById(id);
    ArrayList<Map<String, Object>> al = new ArrayList<Map<String, Object>>();
    Map<String, Object> map = new HashMap<String, Object>();

    if (mdl.getSignalexoutputtimes().size() > 0) {
      Iterator<Signalexoutputtime> iterator = mdl.getSignalexoutputtimes().iterator();
      while (iterator.hasNext()) {
        Map<String, Object> m = new HashMap<String, Object>();
        Signalexoutputtime temp = iterator.next();

        m.put("starthour", temp.getStarthour() == null ? "" : temp.getStarthour());
        m.put("startminute", temp.getStartminute() == null ? "" : temp.getStartminute());
        m.put("startsecond", temp.getStartsecond() == null ? "" : temp.getStartsecond());

        m.put("endhour", temp.getEndhour() == null ? "" : temp.getEndhour());
        m.put("endminute", temp.getEndminute() == null ? "" : temp.getEndminute());
        m.put("endsecond", temp.getEndsecond() == null ? "" : temp.getEndsecond());
        al.add(m);
      }
    }

    map.put("total", Integer.valueOf(mdl.getSignalexoutputtimes().size()));
    map.put("rows", al);

    // Replace JSONObject.fromObject with FastJSON conversion
    this.resultObj = (JSONObject) JSON.toJSON(map);
    System.out.println(this.resultObj.toString());
    setResultObj(this.resultObj);
  }

  protected void LoadListInAction() throws Exception {
    int id = Integer.valueOf(GetParameter("SIGID")).intValue();
    this.signalexoutputlist = this.SignalExoutputService.FindBySingalId(Integer.valueOf(id));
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

  protected void LoadGislistInAction() throws Exception
  {
  }

  public void setServletRequest(HttpServletRequest arg0) {
    this.request = arg0;
  }
}