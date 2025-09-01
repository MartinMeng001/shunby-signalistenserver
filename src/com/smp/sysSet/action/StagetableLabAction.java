package com.smp.sysSet.action;
 
import com.opensymphony.xwork2.ModelDriven;
import com.smp.base.BaseAction;
import com.smp.sysSet.domain.Signalschemelab;
import com.smp.sysSet.domain.Stagetableitem;
import com.smp.sysSet.domain.Stagetablelab;
import com.smp.sysSet.serviceImpl.CommonService;
import com.smp.sysSet.serviceImpl.StagetableLabService;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.servlet.http.HttpServletRequest;
// Replace JSON library imports with Fastjson
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import org.apache.struts2.ServletActionContext;
import org.apache.struts2.interceptor.ServletRequestAware;

public class StagetableLabAction extends BaseAction
  implements ModelDriven<Stagetablelab>, ServletRequestAware
{
  private static final long serialVersionUID = -2935007868903382201L;
  private HttpServletRequest request;
  private StagetableLabService stagetableLabService = new StagetableLabService();
  private Stagetablelab stagetablelab = new Stagetablelab();

  public Stagetablelab getStagetablelab() { return this.stagetablelab; }

  public void setStagetablelab(Stagetablelab stagetablelab)
  {
    this.stagetablelab = stagetablelab;
  }

  public Stagetablelab getModel() {
    return this.stagetablelab;
  }

  protected void AddpageInAction() throws Exception
  {
  }

  protected void EditpageInAction() throws Exception
  {
  }

  protected void LoadJsonListInAction() throws Exception
  {
    List arrlist = this.stagetableLabService.FindAll();
    ArrayList al = new ArrayList();
    Map map = new HashMap();
    String shape = "";
    Integer shapeid = Integer.valueOf(10000);
    for (int i = 0; i < arrlist.size(); i++) {
      Map m = new HashMap();
      Map mf = new HashMap();
      if (((Stagetablelab)arrlist.get(i)).getShape().toString().equals(shape.toString())) {
        m.put("id", ((Stagetablelab)arrlist.get(i)).getLabid());
        m.put("name", ((Stagetablelab)arrlist.get(i)).getName());
        m.put("strategytitle", ((Stagetablelab)arrlist.get(i)).getStrategytitle() == null ? "" : ((Stagetablelab)arrlist.get(i)).getStrategytitle());
        m.put("_parentId", shapeid);
        al.add(m);
      } else {
        shape = ((Stagetablelab)arrlist.get(i)).getShape();
        shapeid = Integer.valueOf(shapeid.intValue() + 1);
        mf.put("id", shapeid);
        char myshape = (char)shape.getBytes()[0];
        String shapeText = "";
        switch (myshape) {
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

        m.put("id", ((Stagetablelab)arrlist.get(i)).getLabid());
        m.put("name", ((Stagetablelab)arrlist.get(i)).getName());
        m.put("strategytitle", ((Stagetablelab)arrlist.get(i)).getStrategytitle() == null ? "" : ((Stagetablelab)arrlist.get(i)).getStrategytitle());
        m.put("_parentId", shapeid);
        al.add(m);
      }
    }
    map.put("total", Integer.valueOf(arrlist.size()));
    map.put("rows", al);

    // Convert to JSONObject using Fastjson
    this.resultObj = (JSONObject) JSON.toJSON(map);
    System.out.println(this.resultObj.toString());
    setResultObj(this.resultObj);
  }
  
  public String LoadJsonAllListSelect() throws Exception {
    List arrlist = this.stagetableLabService.FindAll();
    ArrayList al = new ArrayList();
    Map map = new HashMap();
    for (int i = 0; i < arrlist.size(); i++) {
      Map m = new HashMap();
      m.put("id", ((Stagetablelab)arrlist.get(i)).getLabid());
      m.put("name", ((Stagetablelab)arrlist.get(i)).getName());
      m.put("title", "相序表");
      m.put("crossshape", ((Stagetablelab)arrlist.get(i)).getShape());

      al.add(m);
    }

    map.put("total", Integer.valueOf(arrlist.size()));
    map.put("rows", al);

    // Convert to JSONObject using Fastjson
    this.resultObj = (JSONObject) JSON.toJSON(map);
    System.out.println(this.resultObj.toString());
    setResultObj(this.resultObj);
    return "select";
  }
  
  public String LoadJsonListSelect() throws Exception {
    String shape = ServletActionContext.getRequest().getParameter("shape");
    List arrlist = this.stagetableLabService.FindByShape(shape);
    ArrayList al = new ArrayList();
    Map map = new HashMap();
    for (int i = 0; i < arrlist.size(); i++) {
      Map m = new HashMap();
      m.put("id", ((Stagetablelab)arrlist.get(i)).getLabid());
      m.put("name", ((Stagetablelab)arrlist.get(i)).getName());
      m.put("strategytitle", ((Stagetablelab)arrlist.get(i)).getStrategytitle() == null ? "" : ((Stagetablelab)arrlist.get(i)).getStrategytitle());
      al.add(m);
    }

    map.put("total", Integer.valueOf(arrlist.size()));
    map.put("rows", al);

    // Convert to JSONObject using Fastjson
    this.resultObj = (JSONObject) JSON.toJSON(map);
    System.out.println(this.resultObj.toString());
    setResultObj(this.resultObj);
    return "select";
  }

  protected void LoadJsonBusinessInAction() throws Exception
  {
    Integer labid = Integer.valueOf(ServletActionContext.getRequest().getParameter("LABID"));

    Stagetablelab mdl = this.stagetableLabService.FindById(labid);

    ArrayList al = new ArrayList();
    Map map = new HashMap();
    map.put("labid", mdl.getLabid());
    map.put("name", mdl.getName());
    map.put("shape", mdl.getShape() == null ? "" : mdl.getShape());
    map.put("strategytitle", mdl.getStrategytitle());

    if (mdl.getStagetableitems().size() > 0) {
      Iterator iterator = mdl.getStagetableitems().iterator();
      while (iterator.hasNext()) {
        Stagetableitem temp = (Stagetableitem)iterator.next();
        Map m = new HashMap();
        m.put("stageid", temp.getStageid());
        m.put("nlight", temp.getNlight() == null ? "" : temp.getNlight());
        m.put("elight", temp.getElight() == null ? "" : temp.getElight());
        m.put("slight", temp.getSlight() == null ? "" : temp.getSlight());
        m.put("wlight", temp.getWlight() == null ? "" : temp.getWlight());
        m.put("seq", temp.getSeq() == null ? "" : temp.getSeq());
        al.add(m);
      }
      map.put("total", Integer.valueOf(mdl.getStagetableitems().size()));
      map.put("rows", al);
      map.put("result", "all");
    } else {
      map.put("result", "none");
    }
    // Convert to JSONObject using Fastjson
    this.resultObj = (JSONObject) JSON.toJSON(map);
    System.out.println(this.resultObj.toString());
    setResultObj(this.resultObj);
  }

  public String LoadJsonBusinessSelect() throws Exception {
    Integer labid = Integer.valueOf(ServletActionContext.getRequest().getParameter("LABID"));

    Stagetablelab mdl = this.stagetableLabService.FindById(labid);

    ArrayList al = new ArrayList();
    Map map = new HashMap();
    map.put("labid", mdl.getLabid());
    map.put("name", mdl.getName());
    map.put("shape", mdl.getShape() == null ? "" : mdl.getShape());
    map.put("strategytitle", mdl.getStrategytitle());

    if (mdl.getStagetableitems().size() > 0) {
      Iterator iterator = mdl.getStagetableitems().iterator();
      while (iterator.hasNext()) {
        Stagetableitem temp = (Stagetableitem)iterator.next();
        Map m = new HashMap();
        m.put("stageid", "");
        m.put("nlight", temp.getNlight() == null ? "" : temp.getNlight());
        m.put("elight", temp.getElight() == null ? "" : temp.getElight());
        m.put("slight", temp.getSlight() == null ? "" : temp.getSlight());
        m.put("wlight", temp.getWlight() == null ? "" : temp.getWlight());
        m.put("seq", temp.getSeq() == null ? "" : temp.getSeq());
       
        m.put("iscoor", "");
        m.put("pedearlyend", "");
        m.put("pedgreenflash", "");
        m.put("pedgreen", "");
        m.put("peddalay", "");
        m.put("allredtime","");
        m.put("yellowtime", "");
        m.put("senseinterval", "");
        m.put("maxgreen", "");
        m.put("mingreen", "");
        m.put("greenflashtime", "");
        m.put("greentime","");
        m.put("coortime", "");
        m.put("personbutton", "");
        m.put("yellowFlashTime", "");
        m.put("redyellowHintTime", "");
        m.put("isMain", "");
        m.put("phaseAdjustStep", "");
        m.put("maxcount", "");
        al.add(m);
      }
      map.put("total", Integer.valueOf(mdl.getStagetableitems().size()));
      map.put("rows", al);
      map.put("result", "all");
    } else {
      map.put("result", "none");
    }
    // Convert to JSONObject using Fastjson
    this.resultObj = (JSONObject) JSON.toJSON(map);
    System.out.println(this.resultObj.toString());
    setResultObj(this.resultObj);
    return "objselect";
  }

  private void PrepareCommitData(Integer labid) throws Exception {
    if (labid.intValue() > 0)
      this.stagetablelab = this.stagetableLabService.FindById(labid);
    else {
      this.stagetablelab = new Stagetablelab();
    }
    System.out.println(getJsonObjects());
    // Parse JSON string to JSONObject using Fastjson
    this.resultObj = JSON.parseObject(getJsonObjects());
    
    this.stagetablelab.setShape(this.resultObj.getString("shape"));
    this.stagetablelab.setName(this.resultObj.getString("name"));
    this.stagetablelab.setIsactive("1");
    this.stagetablelab.setStrategytitle(this.resultObj.getString("strategytitle"));
    
    // Parse JSON array from the resultObj using Fastjson
    JSONArray array = this.resultObj.getJSONArray("stagetableitem");
    Set list = new HashSet(0);
    
    for (int i = 0; i < array.size(); i++) {
      JSONObject jsonObject = array.getJSONObject(i);
      // Convert JSONObject to Stagetableitem using Fastjson
      Stagetableitem item = JSON.toJavaObject(jsonObject, Stagetableitem.class);
      list.add(item);
    }

    for (Iterator iter = list.iterator(); iter.hasNext(); ) {
      ((Stagetableitem)iter.next()).setStagetablelab(this.stagetablelab);
    }

    this.stagetablelab.setStagetableitems(list);
  }

  protected void AddInAction() throws Exception
  {
    PrepareCommitData(Integer.valueOf(0));
    this.stagetableLabService.Insert(this.stagetablelab);
  }

  protected void UpdateInAction() throws Exception
  {
    Integer labid = Integer.valueOf(ServletActionContext.getRequest().getParameter("LABID"));
    PrepareCommitData(labid);
    this.stagetableLabService.Update(this.stagetablelab);
  }

  protected void DelInAction() throws Exception
  {
    Integer labid = Integer.valueOf(ServletActionContext.getRequest().getParameter("LABID"));
    this.stagetablelab = this.stagetableLabService.FindById(labid);
    this.stagetablelab.setIsactive("0");
    this.stagetableLabService.Update(this.stagetablelab);
  }

  public String DelSelStage() throws Exception {
    String statgeids = ServletActionContext.getRequest().getParameter("statgeids");
    String[] ids = statgeids.split(",");

    for (int i = 0; i < ids.length; i++) {
      String sql = "delete from stagetableitem where STAGEID = '" + ids[i] + "'";
      System.out.println(sql);
      new CommonService().execSQL(sql);
    }
    return "delete";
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