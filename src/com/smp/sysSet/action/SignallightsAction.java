package com.smp.sysSet.action;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.opensymphony.xwork2.ModelDriven;
import com.smp.base.BaseAction;
import com.smp.sysSet.domain.Signal;
import com.smp.sysSet.domain.Signallights;
import com.smp.sysSet.serviceImpl.CommonService;
import com.smp.sysSet.serviceImpl.SignalService;
import com.smp.sysSet.serviceImpl.SignallightsService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.servlet.http.HttpServletRequest;
import org.apache.struts2.ServletActionContext;
import org.apache.struts2.interceptor.ServletRequestAware;

public class SignallightsAction extends BaseAction
  implements ModelDriven<Signallights>, ServletRequestAware
{
  private static final long serialVersionUID = -2935007868903382201L;
  private SignallightsService SignallightsService = new SignallightsService();
  private Signallights signallights = new Signallights();
  private List<Signallights> signallightslist;

  public Signallights getModel()
  {
    return this.signallights;
  }
  public Signallights getSignallights() {
    return this.signallights;
  }
  public void setSignallights(Signallights Signallights) {
    this.signallights = Signallights;
  }

  public List<Signallights> getSignallightslist()
  {
    return this.signallightslist;
  }

  public void setSignallightslist(List<Signallights> signallightslist) {
    this.signallightslist = signallightslist;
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
    this.resultObj = JSON.parseObject(getJsonObjects());
    Map<String, Object> map = new HashMap<String, Object>();
    for (String key : this.resultObj.keySet()) {
      map.put(key, this.resultObj.get(key));
    }

    JSONArray array = JSON.parseArray(map.get("signallithts").toString());

    List<Signallights> list = new ArrayList<Signallights>();
    for (int i = 0; i < array.size(); i++) {
      JSONObject jsonObject = array.getJSONObject(i);
      list.add(JSON.toJavaObject(jsonObject, Signallights.class));
    }

    Signal signal = new SignalService().FindById(Integer.valueOf(id));
    for (int i = 0; i < list.size(); i++) {
      if(i==32)break;
      ((Signallights)list.get(i)).setSignal(signal);
    }

    this.signallightslist = list;
  }

  protected void AddInAction() throws Exception
  {
    PrepareCommitData();
    this.SignallightsService.Update(this.signallightslist);
  }

  protected void UpdateInAction() throws Exception
  {
     Map<String, Object> m = new HashMap<String, Object>();     
     try{
       PrepareCommitData();
       this.SignallightsService.Update(this.signallightslist);
       m.put("success", "ok");
     }catch(Exception e){
       m.put("success", "");
     }
     this.resultObj = (JSONObject)JSON.toJSON(m);
     setResultObj(this.resultObj);
  }

  protected void DelInAction()
    throws Exception
  {
  }

  protected void LoadInAction() throws Exception
  {
  }

  public String HasPersonlights() throws Exception
  {
    int id = Integer.valueOf(GetParameter("SIGID")).intValue();
    List<Signallights> arrlist = this.SignallightsService.FindBySingalId(Integer.valueOf(id));
    String haveperson = "";
    Map<String, Object> map = new HashMap<String, Object>();
    for (int i = 0; i < arrlist.size(); i++) 
    {
      String light = ((Signallights)arrlist.get(i)).getLights() == null ? "" : ((Signallights)arrlist.get(i)).getLights();
      if (light.equals("4")) 
      {
        haveperson = "1"; break;
      }
    }
    map.put("haveperson", haveperson);

    this.resultObj = (JSONObject)JSON.toJSON(map);
    System.out.println(this.resultObj.toString());
    setResultObj(this.resultObj);

    return "personlight";
  }

  protected void LoadJsonListInAction() throws Exception
  {
    int id = Integer.valueOf(GetParameter("SIGID")).intValue();

    String type = GetParameter("TYPE");

    ArrayList<Map<String, Object>> al = new ArrayList<Map<String, Object>>();
    Map<String, Object> map = new HashMap<String, Object>();
    String nlight = "";
    String elight = "";
    String slight = "";
    String wlight = "";
    String nl = "0";
    String el = "0";
    String sl = "0";
    String wl = "0";
    String ns = "0";
    String es = "0";
    String ss = "0";
    String ws = "0";

    String sql = "select itemid, code,lights, direction, seq, haswrite, available from signallights where sigid=? order by seq ";
    List<Object> params = new ArrayList<Object>();
    params.add(Integer.valueOf(id));

    List<Object[]> arrlist = new CommonService().execSQLQuery(sql, params);
    for (int i = 0; i < arrlist.size(); i++) {
      if(i==32)break;
      Object[] obj = (Object[])arrlist.get(i);

      String itemid = String.valueOf(obj[0]);
      String code = obj[1] == null ? "" : String.valueOf(obj[1]);
      String lights = obj[2] == null ? "" : String.valueOf(obj[2]);
      String direction = obj[3] == null ? "" : String.valueOf(obj[3]);
      String seq = obj[4] == null ? "" : String.valueOf(obj[4]);
      String haswrite = obj[5] == null ? "" : String.valueOf(obj[5]);
      String available = obj[6] == null ? "" : String.valueOf(obj[6]);

      Map<String, Object> m = new HashMap<String, Object>();
      m.put("itemid", itemid);
      m.put("code", code);
      m.put("seq", seq);
      m.put("lights", lights);
      m.put("direction", direction);
      m.put("haswrite", haswrite);
      m.put("available", available);

      al.add(m);

      if (available.equals("1")) {
        if ((direction.equals("1")) || (direction.equals("2"))) {
          nlight = nlight + lights;
          ns = lights.endsWith("1") ? "1" : ns;
          nl = lights.endsWith("2") ? "1" : nl;
        }
        if ((direction.equals("4")) || (direction.equals("5"))) {
          elight = elight + lights;
          es = lights.endsWith("1") ? "1" : es;
          el = lights.endsWith("2") ? "1" : el;
        }
        if ((direction.equals("7")) || (direction.equals("8"))) {
          slight = slight + lights;
          ss = lights.endsWith("1") ? "1" : ss;
          sl = lights.endsWith("2") ? "1" : sl;
        }
        if ((direction.equals("A")) || (direction.equals("B"))) {
          wlight = wlight + lights;
          ws = lights.endsWith("1") ? "1" : ws;
          wl = lights.endsWith("2") ? "1" : wl;
        }
      }
    }

    map.put("total", Integer.valueOf(arrlist.size()));
    map.put("rows", al);
    map.put("nlight", nlight);
    map.put("elight", elight);
    map.put("slight", slight);
    map.put("wlight", wlight);

    map.put("nl", nl);
    map.put("el", el);
    map.put("sl", sl);
    map.put("wl", wl);
    map.put("ns", ns);
    map.put("es", es);
    map.put("ss", ss);
    map.put("ws", ws);

    this.resultObj = (JSONObject)JSON.toJSON(map);
    System.out.println(this.resultObj.toString());
    setResultObj(this.resultObj);
  }

  protected void LoadJsonInitInAction()
    throws Exception
  {
  }

  protected void LoadJsonBusinessInAction() throws Exception
  {
  }

  protected void LoadListInAction() throws Exception
  {
    int id = Integer.valueOf(GetParameter("SIGID")).intValue();
    this.signallightslist = this.SignallightsService.FindBySingalId(Integer.valueOf(id));
  }
  
  public List<Signallights> findAllLightsBySigid(int sigid) throws Exception{
    return this.SignallightsService.FindBySingalId(Integer.valueOf(sigid));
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