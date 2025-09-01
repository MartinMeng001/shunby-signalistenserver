package com.smp.sysSet.action;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.opensymphony.xwork2.ModelDriven;
import com.smp.base.BaseAction;
import com.smp.sysSet.domain.Signalvideo;
import com.smp.sysSet.serviceImpl.SignalVideoService;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.servlet.http.HttpServletRequest;
import org.apache.struts2.ServletActionContext;
import org.apache.struts2.interceptor.ServletRequestAware;

public class SignalVideoAction extends BaseAction
  implements ModelDriven<Signalvideo>, ServletRequestAware
{
  private static final long serialVersionUID = -2935007868903382201L;
  private SignalVideoService SignalVideoService = new SignalVideoService();
  private Signalvideo signalvideo = new Signalvideo();
  private List<Signalvideo> signalvideolist;

  public Signalvideo getModel()
  {
    return this.signalvideo;
  }

  public Signalvideo getSignalVideo() {
    return this.signalvideo;
  }

  public void setSignalVideo(Signalvideo Signalvideo) {
    this.signalvideo = Signalvideo;
  }

  public List<Signalvideo> getSignalvideolist()
  {
    return this.signalvideolist;
  }

  public void setSignalvideolist(List<Signalvideo> signalvideolist) {
    this.signalvideolist = signalvideolist;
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

  public void PrepareCommitData() throws Exception
  {
    int id = Integer.valueOf(ServletActionContext.getRequest()
      .getParameter("SIGID")).intValue();

    this.resultObj = JSON.parseObject(getJsonObjects());
    Map<String, Object> map = new HashMap<>();
    for (String key : resultObj.keySet()) {
      map.put(key, this.resultObj.get(key));
    }
    JSONArray array = JSON.parseArray(map.get("video").toString());
    this.signalvideolist = this.SignalVideoService.FindBySingalId(Integer.valueOf(id));
    for (int i = 0; i < this.signalvideolist.size(); i++) {
      String ip = array.getJSONObject(i).getString("ip");
      if (ip.length() > 0) {
        ((Signalvideo)this.signalvideolist.get(i)).setIp(ip);
        ((Signalvideo)this.signalvideolist.get(i)).setDirection(
          array.getJSONObject(i).getString("direction"));
        ((Signalvideo)this.signalvideolist.get(i)).setAvailable("1");
      } else {
        ((Signalvideo)this.signalvideolist.get(i)).setIp(null);
        ((Signalvideo)this.signalvideolist.get(i)).setAvailable("0");
      }
    }
  }

  protected void AddInAction() throws Exception
  {
    PrepareCommitData();
    this.SignalVideoService.Update(this.signalvideolist);
  }

  protected void UpdateInAction() throws Exception
  {
    PrepareCommitData();
    this.SignalVideoService.Update(this.signalvideolist);
    Map<String, Object> map = new HashMap<String, Object>();
    map.put("success", "ok");
    this.resultObj = JSON.parseObject(JSON.toJSONString(map));
    System.out.println(this.resultObj.toString());
    setResultObj(this.resultObj);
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
    List<Signalvideo> arrlist = this.SignalVideoService.FindBySingalId(Integer.valueOf(id));
    ArrayList<Object> al = new ArrayList<Object>();
    Map<String, Object> map = new HashMap<String, Object>();
    for (int i = 0; i < arrlist.size(); i++) {
      Map<String, Object> m = new HashMap<String, Object>();
      m.put("itemid", Long.valueOf(((Signalvideo)arrlist.get(i)).getItemid()));
      m.put("code", ((Signalvideo)arrlist.get(i)).getCode());
      m.put("direction", ((Signalvideo)arrlist.get(i)).getDirection() == null ? "" : ((Signalvideo)arrlist.get(i)).getDirection());
      m.put("ip", ((Signalvideo)arrlist.get(i)).getIp() == null ? "" : ((Signalvideo)arrlist.get(i)).getIp());
      m.put("mac", ((Signalvideo)arrlist.get(i)).getMac() == null ? "" : ((Signalvideo)arrlist.get(i)).getMac());
      m.put("haswrite", ((Signalvideo)arrlist.get(i)).getHaswrite() == null ? "" : ((Signalvideo)arrlist.get(i)).getHaswrite());
      m.put("isAvailable", ((Signalvideo)arrlist.get(i)).getAvailable());
      al.add(m);
    }
    map.put("total", Integer.valueOf(arrlist.size()));
    map.put("rows", al);

    this.resultObj = JSON.parseObject(JSON.toJSONString(map));
    System.out.println(this.resultObj.toString());
    setResultObj(this.resultObj);
  }

  protected void LoadJsonInitInAction() throws Exception
  {
    int id = Integer.valueOf(GetParameter("SIGID")).intValue();
    List<Signalvideo> arrlist = this.SignalVideoService.FindBySingalId(Integer.valueOf(id));
    ArrayList<Object> al = new ArrayList<Object>();
    Map<String, Object> map = new HashMap<String, Object>();
    for (int i = 0; i < arrlist.size(); i++) {
      Map<String, Object> m = new HashMap<String, Object>();
      m.put("itemid", Long.valueOf(((Signalvideo)arrlist.get(i)).getItemid()));
      m.put("code", ((Signalvideo)arrlist.get(i)).getCode() == null ? "" : 
        ((Signalvideo)arrlist
        .get(i)).getCode());
      m.put("direction", ((Signalvideo)arrlist.get(i)).getDirection() == null ? "" : 
        ((Signalvideo)arrlist.get(i)).getDirection());
      m.put("ip", ((Signalvideo)arrlist.get(i)).getIp() == null ? "" : ((Signalvideo)arrlist.get(i))
        .getIp());
      m.put("mac", ((Signalvideo)arrlist.get(i)).getMac() == null ? "" : ((Signalvideo)arrlist.get(i))
        .getMac());
      m.put("haswrite", ((Signalvideo)arrlist.get(i)).getHaswrite() == null ? "" : 
        ((Signalvideo)arrlist.get(i)).getHaswrite());
      m.put("isAvailable", ((Signalvideo)arrlist.get(i)).getAvailable());
      al.add(m);
    }
    map.put("total", Integer.valueOf(arrlist.size()));
    map.put("rows", al);

    this.resultObj = JSON.parseObject(JSON.toJSONString(map));
    System.out.println(this.resultObj.toString());
    setResultObj(this.resultObj);
  }

  protected void LoadJsonBusinessInAction() throws Exception
  {
    int id = Integer.valueOf(GetParameter("SIGID")).intValue();
    List<Signalvideo> arrlist = this.SignalVideoService.FindBySingalId(Integer.valueOf(id));
    ArrayList<Object> al = new ArrayList<>();
    Map<String, Object> map = new HashMap<>();
    for (int i = 0; i < arrlist.size(); i++) {
      Map<String, Object> m = new HashMap<>();
      m.put("itemid", Long.valueOf(((Signalvideo)arrlist.get(i)).getItemid()));
      m.put("code", ((Signalvideo)arrlist.get(i)).getCode() == null ? "" : 
        ((Signalvideo)arrlist
        .get(i)).getCode());
      m.put("direction", ((Signalvideo)arrlist.get(i)).getDirection() == null ? "" : 
        ((Signalvideo)arrlist.get(i)).getDirection());
      m.put("ip", ((Signalvideo)arrlist.get(i)).getIp() == null ? "" : ((Signalvideo)arrlist.get(i))
        .getIp());
      m.put("mac", ((Signalvideo)arrlist.get(i)).getMac() == null ? "" : ((Signalvideo)arrlist.get(i))
        .getMac());
      m.put("haswrite", ((Signalvideo)arrlist.get(i)).getHaswrite() == null ? "" : 
        ((Signalvideo)arrlist.get(i)).getHaswrite());
      m.put("isAvailable", ((Signalvideo)arrlist.get(i)).getAvailable());
      al.add(m);
    }
    map.put("total", Integer.valueOf(arrlist.size()));
    map.put("rows", al);

    this.resultObj = JSON.parseObject(JSON.toJSONString(map));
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
    int id = Integer.valueOf(GetParameter("SIGID")).intValue();
    this.signalvideolist = this.SignalVideoService.FindBySingalId(Integer.valueOf(id));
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