package com.smp.sysSet.action;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.opensymphony.xwork2.ModelDriven;
import com.smp.base.BaseAction;
import com.smp.sysSet.domain.Signalvmscontent;
import com.smp.sysSet.serviceImpl.SignalVMSContentService;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.servlet.http.HttpServletRequest;
import org.apache.struts2.ServletActionContext;
import org.apache.struts2.interceptor.ServletRequestAware;

public class SignalVMSContentAction extends BaseAction
  implements ModelDriven<Signalvmscontent>, ServletRequestAware
{
  private static final long serialVersionUID = -2935007868903382201L;
  private SignalVMSContentService SignalVMSContentService = new SignalVMSContentService();
  private Signalvmscontent signalvmscontent = new Signalvmscontent();
  private List<Signalvmscontent> signalvmscontentlist;

  public Signalvmscontent getModel()
  {
    return this.signalvmscontent;
  }
  public Signalvmscontent getSignalVideo() {
    return this.signalvmscontent;
  }

  public void setSignalVideo(Signalvmscontent Signalvmscontent) {
    this.signalvmscontent = Signalvmscontent;
  }

  public List<Signalvmscontent> getSignalvmscontentlist()
  {
    return this.signalvmscontentlist;
  }

  public void setSignalvmscontentlist(List<Signalvmscontent> signalvmscontentlist) {
    this.signalvmscontentlist = signalvmscontentlist;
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

  public void PrepareCommitData() throws Exception
  {
    int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
    this.resultObj = JSON.parseObject(getJsonObjects());
    Map<String, Object> map = new HashMap<String, Object>();
    for (String key : this.resultObj.keySet()) {
      map.put(key, this.resultObj.get(key));
    }

    JSONArray array = JSON.parseArray(map.get("vms").toString());

    this.signalvmscontentlist = this.SignalVMSContentService.FindBySingalId(Integer.valueOf(id));
    for (int i = 0; i < this.signalvmscontentlist.size(); i++) {
      String content = array.getJSONObject(i).getString("content");
      String available = array.getJSONObject(i).getString("available");
      if (content.length() > 0) {
        ((Signalvmscontent)this.signalvmscontentlist.get(i)).setContent(content);
        ((Signalvmscontent)this.signalvmscontentlist.get(i)).setAvailable(available.equals("1") ? "1" : "0");
      } else {
        ((Signalvmscontent)this.signalvmscontentlist.get(i)).setContent("");
        ((Signalvmscontent)this.signalvmscontentlist.get(i)).setAvailable("0");
      }
    }
  }

  protected void AddInAction() throws Exception
  {
    PrepareCommitData();
    this.SignalVMSContentService.Update(this.signalvmscontentlist);
  }

  protected void UpdateInAction() throws Exception
  {
    PrepareCommitData();
    this.SignalVMSContentService.Update(this.signalvmscontentlist);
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
    int id = Integer.valueOf(GetParameter("SIGID")).intValue();
    List<Signalvmscontent> arrlist = this.SignalVMSContentService.FindBySingalId(Integer.valueOf(id));
    ArrayList<Map<String, Object>> al = new ArrayList<Map<String, Object>>();
    Map<String, Object> map = new HashMap<String, Object>();
    for (int i = 0; i < arrlist.size(); i++) {
      Map<String, Object> m = new HashMap<String, Object>();
      m.put("itemid", Long.valueOf(((Signalvmscontent)arrlist.get(i)).getItemid()));
      m.put("code", ((Signalvmscontent)arrlist.get(i)).getCode() == null ? "" : ((Signalvmscontent)arrlist.get(i)).getCode());
      m.put("content", ((Signalvmscontent)arrlist.get(i)).getContent() == null ? "" : ((Signalvmscontent)arrlist.get(i)).getContent());
      m.put("haswrite", ((Signalvmscontent)arrlist.get(i)).getHaswrite() == null ? "" : ((Signalvmscontent)arrlist.get(i)).getHaswrite());
      m.put("available", ((Signalvmscontent)arrlist.get(i)).getAvailable() == null ? "" : ((Signalvmscontent)arrlist.get(i)).getAvailable());
      al.add(m);
    }
    map.put("total", Integer.valueOf(arrlist.size()));
    map.put("rows", al);

    this.resultObj = (JSONObject) JSON.toJSON(map);
    System.out.println(this.resultObj.toString());
    setResultObj(this.resultObj);
  }

  protected void LoadJsonInitInAction() throws Exception
  {
  }

  protected void LoadJsonBusinessInAction() throws Exception
  {
  }

  protected void LoadListInAction() throws Exception {
    int id = Integer.valueOf(GetParameter("SIGID")).intValue();
    this.signalvmscontentlist = this.SignalVMSContentService.FindBySingalId(Integer.valueOf(id));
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