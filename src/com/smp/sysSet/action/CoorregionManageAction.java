package com.smp.sysSet.action;
 
import com.opensymphony.xwork2.ModelDriven;
import com.smp.base.BaseAction;
import com.smp.common.Common;
import com.smp.sysSet.domain.Coordinationarea;
import com.smp.sysSet.domain.CoordinationareaId;
import com.smp.sysSet.domain.Coorregion;
import com.smp.sysSet.serviceImpl.BasCrossService;
import com.smp.sysSet.serviceImpl.CommonService;
import com.smp.sysSet.serviceImpl.CoorregionService;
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

// Import FastJSON instead of net.sf.json
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.JSON;
 
public class CoorregionManageAction extends BaseAction
  implements ModelDriven<Coorregion>, ServletRequestAware
{
  private static final long serialVersionUID = -2935007868903382201L;
  private CoorregionService CoorregionService = new CoorregionService();
  private Coorregion coorregion = new Coorregion();
  private String name;
  private String direction;
  private List<Coorregion> coorregionlist;
 
  public Coorregion getModel()
  {
    return this.coorregion;
  }
 
  public Coorregion getCoorregion() {
    return this.coorregion;
  }
 
  public void setCoorregion(Coorregion Coorregion) {
    this.coorregion = Coorregion;
  }
 
  public String getName()
  {
    return this.name;
  }
 
  public void setName(String name) {
    this.name = name;
  }
 
  public String getDirection() {
    return this.direction;
  }
 
  public void setDirection(String direction) {
    this.direction = direction;
  }
 
  public List<Coorregion> getCoorregionlist()
  {
    return this.coorregionlist;
  }
 
  public void setCoorregionlist(List<Coorregion> coorregionlist) {
    this.coorregionlist = coorregionlist;
  }
 
  protected void ListpageInAction()
    throws Exception
  {
  }
 
  protected void AddpageInAction()
    throws Exception
  {
  }
 
  protected void EditpageInAction()
    throws Exception
  {
  }
 
  public void PrepareRaintCommitData() throws Exception
  {
    Integer areaid = Integer.valueOf(ServletActionContext.getRequest().getParameter("AREAID"));
    this.CoorregionService.DeleteCross(areaid);
    Coorregion mdl = this.CoorregionService.FindById(areaid);
    mdl.setIsactive("1");
    mdl.setHaswrite("1");
 
    // Convert string to JSONObject using FastJSON
    this.resultObj = JSON.parseObject(getJsonObjects());
    Map<String, Object> map = new HashMap<String, Object>();
    for (String key : this.resultObj.keySet()) {
      map.put(key, this.resultObj.get(key));
    }
 
    // Parse JSON array using FastJSON
    JSONArray array = JSON.parseArray(map.get("coordinationarea").toString());
 
    List<Coordinationarea> list = new ArrayList<Coordinationarea>();
    for (int i = 0; i < array.size(); i++) {
      JSONObject jsonObject = array.getJSONObject(i);
      list.add(new Coordinationarea(new CoordinationareaId(mdl, new BasCrossService().findById(Integer.valueOf(jsonObject.getIntValue("crossid"))))));
    }
    
    Set<Coordinationarea> coordinationareas = new HashSet<Coordinationarea>(0);
    for (int i = 0; i < list.size(); i++) {
      coordinationareas.add(list.get(i));
    }
 
    mdl.setCoordinationareas(coordinationareas);
    this.coorregion = mdl;
  }
 
  private void PrepareCommitData() throws Exception
  {
    Coorregion mdl = new Coorregion();
    mdl.setName(this.coorregion.getName());
    mdl.setIsactive("1");
    mdl.setHaswrite("1");
 
    // Convert string to JSONObject using FastJSON
    this.resultObj = JSON.parseObject(getJsonObjects());
    Map<String, Object> map = new HashMap<String, Object>();
    for (String key : this.resultObj.keySet()) {
      map.put(key, this.resultObj.get(key));
    }
 
    // Parse JSON array using FastJSON
    JSONArray array = JSON.parseArray(map.get("coordinationarea").toString());
 
    List<Coordinationarea> list = new ArrayList<Coordinationarea>();
    for (int i = 0; i < array.size(); i++) {
      JSONObject jsonObject = array.getJSONObject(i);
      list.add(new Coordinationarea(new CoordinationareaId(mdl, new BasCrossService().findById(Integer.valueOf(jsonObject.getIntValue("crossid"))))));
    }
 
    mdl.setCoordinationareas(Common.ListConvertSet(list));
 
    this.coorregion = mdl;
  }
 
  protected void AddInAction() throws Exception
  {
    PrepareCommitData();
    this.CoorregionService.Insert(this.coorregion);
  }
 
  protected void UpdateInAction() throws Exception
  {
    Integer areaid = Integer.valueOf(ServletActionContext.getRequest().getParameter("AREAID"));
    Coorregion mdl = this.CoorregionService.FindById(areaid);
    mdl.setName(this.coorregion.getName());
    this.CoorregionService.Update(mdl);
  }
  
  public String Repaint() throws Exception {
    PrepareRaintCommitData();
    this.CoorregionService.Update(this.coorregion);
    return "repaint";
  }
 
  protected void DelInAction() throws Exception
  {
    Integer areaid = Integer.valueOf(ServletActionContext.getRequest().getParameter("AREAID"));
    Coorregion model = this.CoorregionService.FindById(areaid);
    model.setIsactive("0");
    this.CoorregionService.Update(model);
  }
 
  protected void LoadInAction()
    throws Exception
  {
  }
 
  public List<Object[]> GetList() throws Exception
  {
    String sql = "select rid,name from COORREGION where isactive = '1' ";
    List<Object[]> arrlist = new CommonService().execSQLQuery(sql, null);
    return arrlist;
  }
 
  public String findMainlineNameByIndex(int index) throws Exception {
    try {
      List<Object[]> arrlist = GetList();
      if(index < arrlist.size()) {
        return String.valueOf(arrlist.get(index)[1]);
      }
    } catch(Exception e) {
      
    }
    return "";
  }
   
  protected void LoadJsonListInAction() throws Exception
  {
    List<Object[]> arrlist = GetList();
    ArrayList<Map<String, Object>> al = new ArrayList<Map<String, Object>>();
    Map<String, Object> map = new HashMap<String, Object>();
 
    for (int i = 0; i < arrlist.size(); i++) {
      Map<String, Object> m = new HashMap<String, Object>();
      Object[] obj = arrlist.get(i);
      m.put("rid", String.valueOf(obj[0]));
      m.put("name", String.valueOf(obj[1]));
      al.add(m);
    }
    map.put("total", Integer.valueOf(arrlist.size()));
    map.put("rows", al);
 
    // Convert to JSON using FastJSON
    this.resultObj = (JSONObject) JSON.toJSON(map);
    System.out.println(this.resultObj.toString());
    setResultObj(this.resultObj);
  }
 
  public String LoadJsonListInActionJL() throws Exception
  {
    List<Coorregion> arrlist = this.CoorregionService.FindAll();
    ArrayList<Map<String, Object>> al = new ArrayList<Map<String, Object>>();
    ArrayList<Map<String, Object>> a2 = new ArrayList<Map<String, Object>>();
    Map<String, Object> map = new HashMap<String, Object>();
    
    for (int i = 0; i < arrlist.size(); i++) {
      Map<String, Object> m = new HashMap<String, Object>();
      m.put("rid", arrlist.get(i).getRid());
      m.put("name", arrlist.get(i).getName());
 
      if (!arrlist.get(i).getCoordinationareas().isEmpty()) {
        Iterator<Coordinationarea> iterator = arrlist.get(i).getCoordinationareas().iterator();
        while (iterator.hasNext()) {
          Coordinationarea temp = iterator.next();
          if (temp.getId().getBasCross().getIsactive().equals("1")) {
            Map<String, Object> mp = new HashMap<String, Object>();
            mp.put("crossid", temp.getId().getBasCross().getCrossid());
            mp.put("crossname", temp.getId().getBasCross().getName() == null ? "" : temp.getId().getBasCross().getName());
            mp.put("latitude", temp.getId().getBasCross().getLatitude() == null ? "" : temp.getId().getBasCross().getLatitude());
            mp.put("longtitude", temp.getId().getBasCross().getLongtitude() == null ? "" : temp.getId().getBasCross().getLongtitude());
            a2.add(mp);
          }
        }
      }
      m.put("cross", a2);
 
      al.add(m);
    }
    map.put("total", Integer.valueOf(arrlist.size()));
    map.put("rows", al);
 
    // Convert to JSON using FastJSON
    this.resultObj = (JSONObject) JSON.toJSON(map);
    System.out.println(this.resultObj.toString());
    setResultObj(this.resultObj);
    return "jsonloadlist";
  }
 
  protected void LoadJsonInitInAction()
    throws Exception
  {
  }
 
  protected void LoadJsonBusinessInAction()
    throws Exception
  {
    Integer areaid = Integer.valueOf(ServletActionContext.getRequest().getParameter("AREAID"));
    Coorregion mdl = this.CoorregionService.FindById(areaid);
 
    ArrayList<Map<String, Object>> al = new ArrayList<Map<String, Object>>();
    Map<String, Object> map = new HashMap<String, Object>();
    map.put("rid", mdl.getRid() == null ? "" : mdl.getRid());
    map.put("name", mdl.getName() == null ? "" : mdl.getName());
 
    if (!mdl.getCoordinationareas().isEmpty()) {
      Iterator<Coordinationarea> iterator = mdl.getCoordinationareas().iterator();
      while (iterator.hasNext()) {
        Coordinationarea temp = iterator.next();
        if (temp.getId().getBasCross().getIsactive().equals("1")) {
          Map<String, Object> m = new HashMap<String, Object>();
          m.put("name", temp.getId().getBasCross().getName() == null ? "" : temp.getId().getBasCross().getName());
          m.put("crossid", temp.getId().getBasCross().getCrossid() == null ? "" : temp.getId().getBasCross().getCrossid());
          m.put("latitude", temp.getId().getBasCross().getLatitude() == null ? "" : temp.getId().getBasCross().getLatitude());
          m.put("longtitude", temp.getId().getBasCross().getLongtitude() == null ? "" : temp.getId().getBasCross().getLongtitude());
          al.add(m);
        }
      }
      map.put("rows", al);
    }
    
    // Convert to JSON using FastJSON
    this.resultObj = (JSONObject) JSON.toJSON(map);
    System.out.println(this.resultObj.toString());
    setResultObj(this.resultObj);
  }
 
  protected void LoadListInAction() throws Exception
  {
    this.coorregionlist = this.CoorregionService.FindAll();
  }
 
  protected void LoadInitInAction()
    throws Exception
  {
  }
 
  protected void LoadBusinessInAction()
    throws Exception
  {
    Integer areaid = Integer.valueOf(ServletActionContext.getRequest().getParameter("AREAID"));
    this.coorregion = this.CoorregionService.FindById(areaid);
 
    List<Coordinationarea> coordinationareas = this.CoorregionService.FindItemById(areaid);
    this.coorregion.setCoordinationareas(new HashSet<Coordinationarea>(coordinationareas));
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