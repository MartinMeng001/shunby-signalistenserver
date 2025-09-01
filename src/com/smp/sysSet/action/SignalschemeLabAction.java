package com.smp.sysSet.action;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.opensymphony.xwork2.ModelDriven;
import com.smp.base.BaseAction;
import com.smp.common.Common;
import com.smp.sysSet.domain.Signalschemelab;
import com.smp.sysSet.domain.Signalstagetableitem;
import com.smp.sysSet.serviceImpl.SignalschemeLabService;
import java.io.PrintStream;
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

public class SignalschemeLabAction extends BaseAction
  implements ModelDriven<Signalschemelab>, ServletRequestAware
{
  private static final long serialVersionUID = -2935007868903382201L;
  private SignalschemeLabService signalschemeLabService = new SignalschemeLabService();
  private Signalschemelab signalschemelab = new Signalschemelab();

  public Signalschemelab getSignalschemelab() { return this.signalschemelab; }

  public void setSignalschemelab(Signalschemelab signalschemelab)
  {
    this.signalschemelab = signalschemelab;
  }

  public Signalschemelab getModel() {
    return this.signalschemelab;
  }

  protected void AddpageInAction() throws Exception
  {
    Map map = new HashMap();
    map.put("pass", "true");
    Common.writeJson(map);
  }

  protected void EditpageInAction() throws Exception
  {
  }

  protected void LoadJsonListInAction() throws Exception {
    List arrlist = this.signalschemeLabService.FindAll();
    ArrayList al = new ArrayList();
    Map map = new HashMap();
    String shape = "";
    Integer shapeid = Integer.valueOf(10000);
    for (int i = 0; i < arrlist.size(); i++) {
      Map m = new HashMap();
      Map mf = new HashMap();
      if (((Signalschemelab)arrlist.get(i)).getShape().toString().equals(shape.toString())) {
        m.put("id", ((Signalschemelab)arrlist.get(i)).getLabid());
        m.put("name", ((Signalschemelab)arrlist.get(i)).getName());
        m.put("strategytitle", ((Signalschemelab)arrlist.get(i)).getStrategytitle() == null ? "" : ((Signalschemelab)arrlist.get(i)).getStrategytitle());
        m.put("_parentId", shapeid);
        al.add(m);
      } else {
        shape = ((Signalschemelab)arrlist.get(i)).getShape();
        shapeid = Integer.valueOf(shapeid.intValue() + 1);
        mf.put("id", shapeid);
        char myshape = (char)shape.getBytes()[0];
        String shapeText = "";
        switch (myshape)
        {
        case '1':
          shapeText = "十字路口";
          break;
        case '2':
          shapeText = "南丁字路口";
          break;
        case '3':
          shapeText = "北丁字路口";
          break;
        case '4':
          shapeText = "东丁字路口";
          break;
        case '5':
          shapeText = "西丁字路口";
          break;
        case '6':
          shapeText = "南北行人过街路口";
          break;
        case '7':
          shapeText = "东西行人过街路口";
          break;
        case '8':
          shapeText = "自定义";
        }

        mf.put("name", shapeText);
        al.add(mf);

        m.put("id", ((Signalschemelab)arrlist.get(i)).getLabid());
        m.put("name", ((Signalschemelab)arrlist.get(i)).getName());
        m.put("strategytitle", ((Signalschemelab)arrlist.get(i)).getStrategytitle() == null ? "" : ((Signalschemelab)arrlist.get(i)).getStrategytitle());
        m.put("_parentId", shapeid);
        al.add(m);
      }
    }

    map.put("total", Integer.valueOf(arrlist.size()));
    map.put("rows", al);

    this.resultObj = JSON.parseObject(JSON.toJSONString(map));
    System.out.println(this.resultObj.toString());
    setResultObj(this.resultObj);
  }

  public String LoadJsonListSelect() throws Exception {
    List arrlist = this.signalschemeLabService.FindAll();
    ArrayList al = new ArrayList();
    Map map = new HashMap();
    for (int i = 0; i < arrlist.size(); i++) {
      Map m = new HashMap();
      m.put("id", ((Signalschemelab)arrlist.get(i)).getLabid());
      m.put("name", ((Signalschemelab)arrlist.get(i)).getName());
      m.put("strategytitle", ((Signalschemelab)arrlist.get(i)).getStrategytitle() == null ? "" : ((Signalschemelab)arrlist.get(i)).getStrategytitle());
      m.put("title", "方案库");
      m.put("crossshape", ((Signalschemelab)arrlist.get(i)).getShape());
      al.add(m);
    }
    map.put("total", Integer.valueOf(arrlist.size()));
    map.put("rows", al);

    this.resultObj = JSON.parseObject(JSON.toJSONString(map));
    System.out.println(this.resultObj.toString());
    setResultObj(this.resultObj);
    return "select";
  }

  protected void LoadJsonBusinessInAction() throws Exception
  {
    Integer labid = Integer.valueOf(ServletActionContext.getRequest().getParameter("LABID"));

    Signalschemelab mdl = this.signalschemeLabService.FindById(labid);

    ArrayList al = new ArrayList();
    Map map = new HashMap();
    map.put("labid", mdl.getLabid());
    map.put("name", mdl.getName());
    map.put("controlmode", mdl.getControlmode());
    map.put("shape", mdl.getShape() == null ? "" : mdl.getShape());
    map.put("strategytitle", mdl.getStrategytitle());

    if (mdl.getSignalstagetableitems().size() > 0) {
      Iterator iterator = mdl.getSignalstagetableitems().iterator();
      while (iterator.hasNext()) {
        Signalstagetableitem temp = (Signalstagetableitem)iterator.next();
        Map m = new HashMap();
        m.put("stageid", temp.getStageid());
        m.put("nlight", temp.getNlight() == null ? "" : temp.getNlight());
        m.put("elight", temp.getElight() == null ? "" : temp.getElight());
        m.put("slight", temp.getSlight() == null ? "" : temp.getSlight());
        m.put("wlight", temp.getWlight() == null ? "" : temp.getWlight());
        m.put("seq", temp.getSeq());
        m.put("iscoor", temp.getIscoor() == null ? "" : temp.getIscoor());
        m.put("pedearlyend", temp.getPedearlyend() == null ? "" : temp.getPedearlyend());
        m.put("pedgreenflash", temp.getPedgreenflash() == null ? "" : temp.getPedgreenflash());
        m.put("pedgreen", temp.getPedgreen() == null ? "" : temp.getPedgreen());
        m.put("peddalay", temp.getPeddalay() == null ? "" : temp.getPeddalay());
        m.put("allredtime", temp.getAllredtime() == null ? "" : temp.getAllredtime());
        m.put("yellowtime", temp.getYellowtime() == null ? "" : temp.getYellowtime());
        m.put("senseinterval", temp.getSenseinterval() == null ? "" : temp.getSenseinterval());
        m.put("maxgreen", temp.getMaxgreen() == null ? "" : temp.getMaxgreen());
        m.put("mingreen", temp.getMingreen() == null ? "" : temp.getMingreen());
        m.put("greenflashtime", temp.getGreenflashtime() == null ? "" : temp.getGreenflashtime());
        m.put("greentime", temp.getGreentime() == null ? "" : temp.getGreentime());
        m.put("coortime", temp.getCoortime() == null ? "" : temp.getCoortime());
        m.put("personbutton", temp.getPersonbutton() == null ? "" : temp.getPersonbutton());
        m.put("yellowFlashTime", temp.getYellowFlashTime() == null ? "" : temp.getYellowFlashTime());
        m.put("redyellowHintTime", temp.getRedyellowHintTime() == null ? "" : temp.getRedyellowHintTime());
        m.put("isMain", temp.getIsMain() == null ? "" : temp.getIsMain());
        m.put("phaseAdjustStep", temp.getPhaseAdjustStep() == null ? "" : temp.getPhaseAdjustStep());
        m.put("maxcount", temp.getMaxcount() == null ? "" : temp.getMaxcount());
        al.add(m);
      }
    }
    map.put("total", Integer.valueOf(mdl.getSignalstagetableitems().size()));
    map.put("rows", al);
    this.resultObj = JSON.parseObject(JSON.toJSONString(map));
    System.out.println(this.resultObj.toString());
    setResultObj(this.resultObj);
  }

  public String LoadJsonBusinessSelect() throws Exception {
    Integer labid = Integer.valueOf(ServletActionContext.getRequest().getParameter("LABID"));

    Signalschemelab mdl = this.signalschemeLabService.FindById(labid);

    ArrayList al = new ArrayList();
    Map map = new HashMap();
    map.put("labid", mdl.getLabid());
    map.put("name", mdl.getName());
    map.put("controlmode", mdl.getControlmode());
    map.put("shape", mdl.getShape() == null ? "" : mdl.getShape());
    map.put("strategytitle", mdl.getStrategytitle());

    if (mdl.getSignalstagetableitems().size() > 0) {
      Iterator iterator = mdl.getSignalstagetableitems().iterator();
      while (iterator.hasNext()) {
        Signalstagetableitem temp = (Signalstagetableitem)iterator.next();
        Map m = new HashMap();
        m.put("stageid", "");
        m.put("nlight", temp.getNlight() == null ? "" : temp.getNlight());
        m.put("elight", temp.getElight() == null ? "" : temp.getElight());
        m.put("slight", temp.getSlight() == null ? "" : temp.getSlight());
        m.put("wlight", temp.getWlight() == null ? "" : temp.getWlight());
        m.put("seq", temp.getSeq());
        m.put("iscoor", temp.getIscoor() == null ? "" : temp.getIscoor());
        m.put("pedearlyend", temp.getPedearlyend() == null ? "" : temp.getPedearlyend());
        m.put("pedgreenflash", temp.getPedgreenflash() == null ? "" : temp.getPedgreenflash());
        m.put("pedgreen", temp.getPedgreen() == null ? "" : temp.getPedgreen());
        m.put("peddalay", temp.getPeddalay() == null ? "" : temp.getPeddalay());
        m.put("allredtime", temp.getAllredtime() == null ? "" : temp.getAllredtime());
        m.put("yellowtime", temp.getYellowtime() == null ? "" : temp.getYellowtime());
        m.put("senseinterval", temp.getSenseinterval() == null ? "" : temp.getSenseinterval());
        m.put("maxgreen", temp.getMaxgreen() == null ? "" : temp.getMaxgreen());
        m.put("mingreen", temp.getMingreen() == null ? "" : temp.getMingreen());
        m.put("greenflashtime", temp.getGreenflashtime() == null ? "" : temp.getGreenflashtime());
        m.put("greentime", temp.getGreentime() == null ? "" : temp.getGreentime());
        m.put("coortime", temp.getCoortime() == null ? "" : temp.getCoortime());
        m.put("personbutton", temp.getPersonbutton() == null ? "" : temp.getPersonbutton());
        m.put("yellowFlashTime", temp.getYellowFlashTime() == null ? "" : temp.getYellowFlashTime());
        m.put("redyellowHintTime", temp.getRedyellowHintTime() == null ? "" : temp.getRedyellowHintTime());
        m.put("isMain", temp.getIsMain() == null ? "" : temp.getIsMain());
        m.put("phaseAdjustStep", temp.getPhaseAdjustStep() == null ? "" : temp.getPhaseAdjustStep());
        m.put("maxcount", temp.getMaxcount() == null ? "" : temp.getMaxcount());
        al.add(m);
      }
    }
    map.put("total", Integer.valueOf(mdl.getSignalstagetableitems().size()));
    map.put("rows", al);
    this.resultObj = JSON.parseObject(JSON.toJSONString(map));
    System.out.println(this.resultObj.toString());
    setResultObj(this.resultObj);
    return "objselect";
  }

  private void PrepareCommitData(Integer labid) throws Exception {
    if (labid.intValue() > 0)
      this.signalschemelab = this.signalschemeLabService.FindById(labid);
    else {
      this.signalschemelab = new Signalschemelab();
    }

    this.resultObj = JSON.parseObject(getJsonObjects());
    System.out.print(getJsonObjects());
    Map map = new HashMap();
    for (String key : this.resultObj.keySet()) {
      map.put(key, this.resultObj.get(key));
    }

    this.signalschemelab.setShape(this.resultObj.getString("shape"));
    this.signalschemelab.setName(this.resultObj.getString("name"));
    this.signalschemelab.setStrategytitle(this.resultObj.getString("strategytitle"));
    this.signalschemelab.setControlmode(Short.valueOf(this.resultObj.getString("controlmode")));
    this.signalschemelab.setIsactive("1");

    JSONArray array = JSON.parseArray(map.get("signalstagetableitem").toString());
    Set list = new HashSet(0);
    for (int i = 0; i < array.size(); i++) {
      JSONObject jsonObject = array.getJSONObject(i);
      Signalstagetableitem item = JSON.toJavaObject(jsonObject, Signalstagetableitem.class);
      list.add(item);
    }

    for (Iterator iter = list.iterator(); iter.hasNext(); ) {
      ((Signalstagetableitem)iter.next()).setSignalschemelab(this.signalschemelab);
    }
    this.signalschemelab.setSignalstagetableitems(list);
  }

  protected void AddInAction()
    throws Exception
  {
    PrepareCommitData(Integer.valueOf(0));
    this.signalschemeLabService.Insert(this.signalschemelab);
  }

  protected void UpdateInAction() throws Exception
  {
    Integer labid = Integer.valueOf(ServletActionContext.getRequest().getParameter("LABID"));
    PrepareCommitData(labid);
    this.signalschemeLabService.Update(this.signalschemelab);
  }

  protected void DelInAction() throws Exception
  {
    Integer labid = Integer.valueOf(ServletActionContext.getRequest().getParameter("LABID"));
    this.signalschemelab = this.signalschemeLabService.FindById(labid);
    this.signalschemelab.setIsactive("0");
    this.signalschemeLabService.Update(this.signalschemelab);
  }

  public void setServletRequest(HttpServletRequest arg0) {
    this.request = arg0;
  }
}