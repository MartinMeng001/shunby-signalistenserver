package com.smp.sysSet.action;
 
import com.smp.base.BaseAction;
import com.smp.sysSet.domain.BasMapgeograph;
import com.smp.sysSet.domain.BasRoute;
import com.smp.sysSet.domain.BasRoutemap;
import com.smp.sysSet.domain.BasRoutemapId;
import com.smp.sysSet.service.IBasMapgeographService;
import com.smp.sysSet.service.IBasRouteService;
import com.smp.sysSet.serviceImpl.BasMapgeographService;
import com.smp.sysSet.serviceImpl.BasRouteService;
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

// Import FastJSON instead of net.sf.json
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSON;
 
public class diagramMapAction extends BaseAction
{
  private JSONArray resultArray;
  private List<BasMapgeograph> list;
  private BasRoute route;
  private int routeid;
  private IBasRouteService routeService = new BasRouteService();
  private String gisIDList;
  private IBasMapgeographService mapgraph = new BasMapgeographService();
 
  public String getGisIDList()
  {
    return this.gisIDList;
  }
 
  public void setGisIDList(String gisIDList) {
    this.gisIDList = gisIDList;
  }
 
  public BasRoute getRoute() {
    return this.route;
  }
 
  public void setRoute(BasRoute route) {
    this.route = route;
  }
 
  public int getRouteid() {
    return this.routeid;
  }
 
  public void setRouteid(int routeid) {
    this.routeid = routeid;
  }
 
  public JSONArray getResultArray() {
    return this.resultArray;
  }
 
  public void setResultArray(JSONArray resultArray) {
    this.resultArray = resultArray;
  }
 
  public String MapList()
    throws Exception
  {
    String id = "2";
    ArrayList<Map<String, Object>> al_sel = new ArrayList<Map<String, Object>>();
    if (id != null)
    {
      this.routeid = Integer.parseInt(id);
      this.route = this.routeService.findById(Integer.valueOf(this.routeid));
      Set<BasRoutemap> basRoutemaps = new HashSet<BasRoutemap>(0);
      basRoutemaps = this.route.getBasRoutemaps();
      Iterator<BasRoutemap> i = basRoutemaps.iterator();
      while (i.hasNext()) {
        BasRoutemap basmap = i.next();
        BasRoutemapId mapid = basmap.getId();
        BasMapgeograph graph = mapid.getBasMapgeograph();
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("gisid", String.valueOf(graph.getGisid()));
        m.put("name", String.valueOf(graph.getName()));
        al_sel.add(m);
      }
    }
 
    ArrayList<Map<String, Object>> al = new ArrayList<Map<String, Object>>();
    this.list = this.mapgraph.findAll();
    for (int i = 0; i < this.list.size(); i++) {
      Map<String, Object> m = new HashMap<String, Object>();
      m.put("gisid", String.valueOf(this.list.get(i).getGisid()));
      m.put("name", String.valueOf(this.list.get(i).getName()));
      m.put("select", "0");
      al.add(m);
    }
 
    for (int i = 0; i < al_sel.size(); i++) {
      for (int j = 0; j < al.size(); j++) {
        if (al_sel.get(i).get("gisid").equals(al.get(j).get("gisid"))) {
          al.get(j).put("select", "1");
          break;
        }
      }
    }
 
    // Convert to JSON array using FastJSON
    this.resultArray = JSON.parseArray(JSON.toJSONString(al));
    System.out.println(this.resultArray.toString());
    setResultArray(this.resultArray);
 
    return "success";
  }
 
  public String AddMaping() throws Exception {
    String id = ServletActionContext.getRequest().getParameter("routeid");
    if (id != null) {
      this.routeid = Integer.parseInt(id);
      this.route = this.routeService.findById(Integer.valueOf(this.routeid));
    }
    this.route.setBasRoutemaps(getBasRoutemaps(this.route));
    this.routeService.update(this.route);
    return "routeSuccess";
  }
 
  private Set<BasRoutemap> getBasRoutemaps(BasRoute route)
    throws Exception
  {
    Set<BasRoutemap> basRoutemaps = new HashSet<BasRoutemap>(0);
 
    String[] idlist = this.gisIDList.split(",");
    for (int i = 0; i < idlist.length; i++) {
      int gisid = Integer.valueOf(idlist[i].toString()).intValue();
      BasMapgeograph mapgis = this.mapgraph.findById(Integer.valueOf(gisid));
      BasRoutemapId id = new BasRoutemapId(route, mapgis);
      BasRoutemap basmap = new BasRoutemap();
      basmap.setId(id);
      basRoutemaps.add(basmap);
    }
    return basRoutemaps;
  }
}