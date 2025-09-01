package com.smp.sysSet.action;
 
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.opensymphony.xwork2.ModelDriven;
import com.smp.base.BaseAction;
import com.smp.sysSet.domain.Signalphaselab;
import com.smp.sysSet.serviceImpl.SignalPhaseLabService;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.servlet.http.HttpServletRequest;
import org.apache.struts2.ServletActionContext;
import org.apache.struts2.interceptor.ServletRequestAware;
 
public class SignalLabPhaseAction extends BaseAction
  implements ModelDriven<Signalphaselab>, ServletRequestAware
{
  private static final long serialVersionUID = -2935007868903382201L;
  private SignalPhaseLabService signalphaselabservice = new SignalPhaseLabService();
  private Signalphaselab signalphaselab = new Signalphaselab();

  public Signalphaselab getSignalphaselab() { return this.signalphaselab; }

  public void setSignalphaselab(Signalphaselab signalphaselab)
  {
    this.signalphaselab = signalphaselab;
  }

  public Signalphaselab getModel() {
    return this.signalphaselab;
  }

  protected void AddpageInAction() throws Exception
  {
  }

  protected void EditpageInAction() throws Exception
  {
  }

  protected void LoadJsonListInAction() throws Exception
  {
    List arrlist = this.signalphaselabservice.FindAll();
    ArrayList al = new ArrayList();
    Map map = new HashMap();
    String shape = "";
    Integer shapeid = Integer.valueOf(10000);
    for (int i = 0; i < arrlist.size(); i++) {
      Map m = new HashMap();
      Map mf = new HashMap();
      if (((Signalphaselab)arrlist.get(i)).getShape().toString().equals(shape.toString())) {
        m.put("id", ((Signalphaselab)arrlist.get(i)).getLabid());
        m.put("name", ((Signalphaselab)arrlist.get(i)).getPhasename());
        m.put("nlight", ((Signalphaselab)arrlist.get(i)).getNlight() == null ? "" : ((Signalphaselab)arrlist.get(i)).getNlight());
        m.put("elight", ((Signalphaselab)arrlist.get(i)).getElight() == null ? "" : ((Signalphaselab)arrlist.get(i)).getElight());
        m.put("slight", ((Signalphaselab)arrlist.get(i)).getSlight() == null ? "" : ((Signalphaselab)arrlist.get(i)).getSlight());
        m.put("wlight", ((Signalphaselab)arrlist.get(i)).getWlight() == null ? "" : ((Signalphaselab)arrlist.get(i)).getWlight());
        m.put("_parentId", shapeid);
        al.add(m);
      } else {
        shape = ((Signalphaselab)arrlist.get(i)).getShape();
        shapeid = Integer.valueOf(shapeid.intValue() + 1);
        mf.put("id", shapeid);
        mf.put("name", ((Signalphaselab)arrlist.get(i)).getShape());
        al.add(mf);

        m.put("id", ((Signalphaselab)arrlist.get(i)).getLabid());
        m.put("name", ((Signalphaselab)arrlist.get(i)).getPhasename());
        m.put("nlight", ((Signalphaselab)arrlist.get(i)).getNlight() == null ? "" : ((Signalphaselab)arrlist.get(i)).getNlight());
        m.put("elight", ((Signalphaselab)arrlist.get(i)).getElight() == null ? "" : ((Signalphaselab)arrlist.get(i)).getElight());
        m.put("slight", ((Signalphaselab)arrlist.get(i)).getSlight() == null ? "" : ((Signalphaselab)arrlist.get(i)).getSlight());
        m.put("wlight", ((Signalphaselab)arrlist.get(i)).getWlight() == null ? "" : ((Signalphaselab)arrlist.get(i)).getWlight());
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

    this.signalphaselab = this.signalphaselabservice.FindById(labid);
    Map map = new HashMap();

    map.put("id", this.signalphaselab.getLabid());
    map.put("name", this.signalphaselab.getPhasename());
    map.put("nlight", this.signalphaselab.getNlight() == null ? "" : this.signalphaselab.getNlight());
    map.put("elight", this.signalphaselab.getElight() == null ? "" : this.signalphaselab.getElight());
    map.put("slight", this.signalphaselab.getSlight() == null ? "" : this.signalphaselab.getSlight());
    map.put("wlight", this.signalphaselab.getWlight() == null ? "" : this.signalphaselab.getWlight());

    this.resultObj = (JSONObject) JSON.toJSON(map);
    System.out.println(this.resultObj.toString());
    setResultObj(this.resultObj);
  }

  private void PrepareCommitData(Integer labid) throws Exception {
    if (labid.intValue() > 0)
      this.signalphaselab = this.signalphaselabservice.FindById(labid);
    else {
      this.signalphaselab = new Signalphaselab();
    }

    this.resultObj = JSON.parseObject(getJsonObjects());
    Map map = new HashMap();
    for (String key : ((JSONObject)this.resultObj).keySet()) {
      map.put(key, ((JSONObject)this.resultObj).get(key));
    }

    this.signalphaselab.setShape(((JSONObject)this.resultObj).getString("shape"));
    this.signalphaselab.setPhasename(((JSONObject)this.resultObj).getString("phasename"));
    this.signalphaselab.setIsactive("1");

    if (((JSONObject)this.resultObj).getString("nlight").equals(""))
      this.signalphaselab.setNlight(null);
    else {
      this.signalphaselab.setNlight(String.valueOf(((JSONObject)this.resultObj).getString("nlight")));
    }
    if (((JSONObject)this.resultObj).getString("elight").equals(""))
      this.signalphaselab.setElight(null);
    else {
      this.signalphaselab.setElight(String.valueOf(((JSONObject)this.resultObj).getString("elight")));
    }
    if (((JSONObject)this.resultObj).getString("slight").equals(""))
      this.signalphaselab.setSlight(null);
    else {
      this.signalphaselab.setSlight(String.valueOf(((JSONObject)this.resultObj).getString("slight")));
    }
    if (((JSONObject)this.resultObj).getString("wlight").equals(""))
      this.signalphaselab.setWlight(null);
    else
      this.signalphaselab.setWlight(String.valueOf(((JSONObject)this.resultObj).getString("wlight")));
  }

  protected void AddInAction()
    throws Exception
  {
    PrepareCommitData(Integer.valueOf(0));
    this.signalphaselabservice.Insert(this.signalphaselab);
  }

  protected void UpdateInAction() throws Exception
  {
    Integer labid = Integer.valueOf(ServletActionContext.getRequest().getParameter("LABID"));
    PrepareCommitData(labid);
    this.signalphaselabservice.Update(this.signalphaselab);
  }

  protected void DelInAction() throws Exception
  {
    Integer labid = Integer.valueOf(ServletActionContext.getRequest().getParameter("LABID"));
    this.signalphaselab = this.signalphaselabservice.FindById(labid);
    this.signalphaselab.setIsactive("0");
    this.signalphaselabservice.Update(this.signalphaselab);
  }

  public void setServletRequest(HttpServletRequest arg0) {
    this.request = arg0;
  }
}