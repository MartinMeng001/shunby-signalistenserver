package com.smp.sysSet.action;
 
import com.opensymphony.xwork2.ModelDriven;
import com.smp.base.BaseAction;
import com.smp.sysSet.domain.BasChannelization;
import com.smp.sysSet.domain.BasCross;
import com.smp.sysSet.domain.BasRoute;
import com.smp.sysSet.domain.BasRoutegeograph;
import com.smp.sysSet.domain.Coordinationcorss;
import com.smp.sysSet.domain.CoordinationcorssId;
import com.smp.sysSet.domain.Coordinationline;
import com.smp.sysSet.serviceImpl.BasCrossService;
import com.smp.sysSet.serviceImpl.BasRouteService;
import com.smp.sysSet.serviceImpl.CommonService;
import com.smp.sysSet.serviceImpl.CoordinationLineService;
import java.io.PrintStream;
import java.math.BigDecimal;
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
 
public class CoordinationLineManageAction extends BaseAction
  implements ModelDriven<Coordinationline>, ServletRequestAware
{
  private static final long serialVersionUID = -2935007868903382201L;
  private CoordinationLineService CoordinationLineService = new CoordinationLineService();
  private Coordinationline coordinationline = new Coordinationline();
  private String name;
  private String direction;
  private List<Coordinationline> coordinationlinelist;

  public Coordinationline getModel()
  {
    return this.coordinationline;
  }
  public Coordinationline getCoordinationLine() {
    return this.coordinationline;
  }
  public void setCoordinationLine(Coordinationline Coordinationline) {
    this.coordinationline = Coordinationline;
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

  public List<Coordinationline> getCoordinationLinelist()
  {
    return this.coordinationlinelist;
  }

  public void setCoordinationLinelist(List<Coordinationline> coordinationlinelist) {
    this.coordinationlinelist = coordinationlinelist;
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

  public String PrepareRaintCommitData() throws Exception
  {
    Integer lineid = Integer.valueOf(ServletActionContext.getRequest().getParameter("LINEID"));
    this.CoordinationLineService.DeleteCrossAndRoute(lineid);
    Coordinationline mdl = this.CoordinationLineService.FindById(lineid);
    mdl.setIsactive("1");
    mdl.setHaswrite("1");

    // Convert string to JSONObject using FastJSON
    this.resultObj = JSON.parseObject(getJsonObjects());
    Map<String, Object> map = new HashMap<String, Object>();
    for (String key : this.resultObj.keySet()) {
      map.put(key, this.resultObj.get(key));
    }

    // Parse JSON array using FastJSON
    JSONArray array = JSON.parseArray(map.get("coordinationcorss").toString());
    String ErrorMessage = "";
    List<Coordinationcorss> list = new ArrayList<Coordinationcorss>();

    String FirstCrossInDirection = map.get("indirection").toString();
    String LastCrossOutDirection = map.get("outdirection").toString();
    if (array.size() < 3)
    {
      ErrorMessage = " 路口的数量不能少于3个。";
    } else if (array.size() > 15) {
      ErrorMessage = " 路口的数量不能大于15个。";
    } else {
      Integer seq = Integer.valueOf(0);

      for (int i = 0; i < array.size(); i++) {
        JSONObject jsonObject = array.getJSONObject(i);
        BasCross cross = new BasCrossService().findById(Integer.valueOf(jsonObject.getIntValue("crossid")));

        if (list.size() == 0) {
          BasRoute route = new BasRoute();

          int findcount = 0;
          Iterator<BasChannelization> initerator = cross.getBasChannelizations().iterator();
          while (initerator.hasNext()) {
            BasChannelization chl = initerator.next();
            if ((chl.getDirection().endsWith(FirstCrossInDirection)) && (chl.getIsin().equals("1")) && (chl.getIsused().equals("1"))) {
              route = chl.getBasRoute();
              list.add(new Coordinationcorss(
                new CoordinationcorssId(mdl, new BigDecimal(seq.intValue())), 
                route, 
                null, 
                null, 
                null));
              findcount = 1;
              break;
            }
          }
          if (findcount == 0) {
            ErrorMessage = ErrorMessage + " 根据设定的第一个路口的驶入方向，找不到通往第一个路口的路段。";
            break;
          }
          seq = Integer.valueOf(seq.intValue() + 1);
          list.add(new Coordinationcorss(
            new CoordinationcorssId(mdl, new BigDecimal(seq.intValue())), 
            null, 
            cross, 
            FirstCrossInDirection, 
            "1"));
        }
        else if (ErrorMessage.equals("")) {
          BasRoute route = new BasRoute();
          int findcount = 0;
          int lastindex = seq.intValue();

          Iterator<BasChannelization> initerator = cross.getBasChannelizations().iterator();
          BasCross precross = list.get(lastindex).getBasCross();
          Iterator<BasChannelization> preiniterator = precross.getBasChannelizations().iterator();

          while (initerator.hasNext()) {
            BasChannelization chl = initerator.next();

            if ((chl.getBasRoute() != null) && (chl.getIsin().equals("1")) && (chl.getIsused().equals("1"))) {
              route = chl.getBasRoute();

              preiniterator = precross.getBasChannelizations().iterator();
              while (preiniterator.hasNext()) {
                BasChannelization prechl = preiniterator.next();
                if ((prechl.getBasRoute().getRouteid().equals(route.getRouteid())) && (prechl.getIsin().equals("0")) && (prechl.getIsused().equals("1"))) {
                  findcount = 1;

                  list.get(lastindex).setOutdirection(prechl.getDirection());

                  seq = Integer.valueOf(seq.intValue() + 1);
                  list.add(new Coordinationcorss(
                    new CoordinationcorssId(mdl, new BigDecimal(seq.intValue())), 
                    route, 
                    null, 
                    null, 
                    null));
                  seq = Integer.valueOf(seq.intValue() + 1);
                  list.add(new Coordinationcorss(
                    new CoordinationcorssId(mdl, new BigDecimal(seq.intValue())), 
                    null, 
                    cross, 
                    chl.getDirection(), 
                    "1"));
                  break;
                }
              }
              if (findcount == 1) {
                break;
              }
            }
          }
          if (findcount == 0) {
            ErrorMessage = ErrorMessage + " 请检查路口(" + list.get(lastindex).getBasCross().getName() + ")及路口(" + cross.getName() + ")，确保他们之间的路段存在，并且路段与路口的设置没有冲突！";
            break;
          }
        }
      }

      if (ErrorMessage.equals("")) {
        BasRoute route = new BasRoute();
        BasCross lastcross = list.get(list.size() - 1).getBasCross();
        int findcount = 0;
        Iterator<BasChannelization> initerator = lastcross.getBasChannelizations().iterator();
        while (initerator.hasNext()) {
          BasChannelization chl = initerator.next();
          if ((chl.getDirection().endsWith(LastCrossOutDirection)) && (chl.getIsin().equals("0")) && (chl.getIsused().equals("1"))) {
            route = chl.getBasRoute();
            list.add(new Coordinationcorss(
              new CoordinationcorssId(mdl, new BigDecimal(seq.intValue())), 
              route, 
              null, 
              null, 
              null));
            list.get(list.size() - 2).setOutdirection(chl.getDirection());
            findcount = 1;
            break;
          }
        }
        if (findcount == 0) {
          ErrorMessage = ErrorMessage + " 根据设定的最后一个路口的驶出方向，找不到驶离该路口的路段。";
        } else {
          Set<Coordinationcorss> coordinationcorsses = new HashSet<Coordinationcorss>(0);
          for (int i = 0; i < list.size(); i++) {
            coordinationcorsses.add(list.get(i));
          }

          mdl.setCoordinationcorsses(coordinationcorsses);
          this.coordinationline = mdl;
        }
      }
    }
    return ErrorMessage;
  }

  public String PrepareCommitData() throws Exception
  {
    Coordinationline mdl = new Coordinationline(); 
    mdl.setDirection(this.coordinationline.getDirection());
    mdl.setName(this.coordinationline.getName());
    mdl.setSpeed(this.coordinationline.getSpeed());
    mdl.setIsactive("1");
    mdl.setHaswrite("1");
    List<Object> tonexLengthCollect = new ArrayList<Object>();
    String ErrorMessage = "";
    
    // Convert string to JSONObject using FastJSON
    this.resultObj = JSON.parseObject(getJsonObjects());
    Map<String, Object> map = new HashMap<String, Object>();
    for (String key : this.resultObj.keySet()) {
      map.put(key, this.resultObj.get(key));
    }
    
    List<Coordinationcorss> list = new ArrayList<Coordinationcorss>();
    
    // Parse JSON array using FastJSON
    JSONArray array = JSON.parseArray(map.get("rows").toString());
    
    Integer seq = Integer.valueOf(0);
    for (int i = 0; i < array.size(); i++) {
      JSONObject jsonObject = array.getJSONObject(i);
      String distance = jsonObject.getString("distance");
      String outdirection = jsonObject.getString("outdirection");
      String indirection = jsonObject.getString("indirection");
      String routeid = jsonObject.getString("routeid");
      String crossid = jsonObject.getString("crossid");

      seq = Integer.valueOf(seq.intValue() + 1);
      BasCross cross = null;
      if (!crossid.equals(""))
        cross = new BasCrossService().findById(Integer.valueOf(Integer.parseInt(crossid)));
      BasRoute route = null;
      if (!routeid.equals("")) {
        route = new BasRouteService().findById(Integer.valueOf(Integer.parseInt(routeid)));
      }
      System.out.println(crossid+ "  distance=" +distance);
      list.add(new Coordinationcorss(new CoordinationcorssId(mdl, new BigDecimal(seq.intValue())), route, cross, indirection, outdirection, new BigDecimal(Integer.valueOf(distance))));
    }
    
    Set<Coordinationcorss> coordinationcorsses = new HashSet<Coordinationcorss>();
    for (int i = 0; i < list.size(); i++) {
      coordinationcorsses.add(list.get(i));
    }
    mdl.setCoordinationcorsses(coordinationcorsses);
    this.coordinationline = mdl;

    return ErrorMessage;
  }

  public String PrepareCrossRoute() throws Exception
  {
    Coordinationline mdl = new Coordinationline();
    mdl.setDirection(this.coordinationline.getDirection());
    mdl.setName(this.coordinationline.getName());
    mdl.setSpeed(this.coordinationline.getSpeed());
    mdl.setIsactive("1");
    mdl.setHaswrite("1");

    // Convert string to JSONObject using FastJSON
    this.resultObj = JSON.parseObject(getJsonObjects());
    String ErrorMessage = "";
    Map<String, Object> map = new HashMap<String, Object>();
    int findcount = 0;
    for (String key : this.resultObj.keySet()) {
      map.put(key, this.resultObj.get(key));
    }
    
    // Parse JSON array using FastJSON
    JSONArray array = JSON.parseArray(map.get("coordinationcorss").toString());
    List<Coordinationcorss> list = new ArrayList<Coordinationcorss>();

    String FirstCrossInDirection = map.get("indirection").toString();
    String LastCrossOutDirection = map.get("outdirection").toString();
    if (array.size() < 3)
    {
      ErrorMessage = " 路口的数量不能少于3个。";
    } 
    else if (array.size() > 15) 
    {
      ErrorMessage = " 路口的数量不能大于15个。";
    } 
    else 
    {
      Integer seq = Integer.valueOf(0);

      for (int i = 0; i < array.size(); i++) 
      {
        JSONObject jsonObject = array.getJSONObject(i);
        BasCross cross = new BasCrossService().findById(Integer.valueOf(jsonObject.getIntValue("crossid")));

        if (list.size() == 0) 
        {
          BasRoute route = new BasRoute();
          
          Iterator<BasChannelization> initerator = cross.getBasChannelizations().iterator();
          while (initerator.hasNext()) 
          {
            BasChannelization chl = initerator.next();
            if ((chl.getDirection().endsWith(FirstCrossInDirection)) && (chl.getIsin().equals("1")) && (chl.getIsused().equals("1"))) 
            {
              route = chl.getBasRoute();
              list.add(new Coordinationcorss(new CoordinationcorssId(mdl, new BigDecimal(seq.intValue())), 
                route, null, null, null));
              findcount = 1;
              break;
            }
          }
          if (findcount == 0) {
            ErrorMessage = ErrorMessage + " 根据设定的第一个路口的驶入方向，找不到通往第一个路口的路段。";
            break;
          }

          seq = Integer.valueOf(seq.intValue() + 1);
          list.add(new Coordinationcorss(new CoordinationcorssId(mdl, new BigDecimal(seq.intValue())), 
            null, cross, FirstCrossInDirection, "1"));
        }
        else if (ErrorMessage.equals("")) 
        {
          BasRoute route = new BasRoute();
          findcount = 0;
          int lastindex = seq.intValue();

          Iterator<BasChannelization> initerator = cross.getBasChannelizations().iterator();
          BasCross precross = list.get(lastindex).getBasCross();
          Iterator<BasChannelization> preiniterator = precross.getBasChannelizations().iterator();

          while (initerator.hasNext()) 
          {
            BasChannelization chl = initerator.next();
            if ((chl.getBasRoute() != null) && (chl.getIsin().equals("1")) && (chl.getIsused().equals("1"))) 
            {
              route = chl.getBasRoute();
              preiniterator = precross.getBasChannelizations().iterator();
              while (preiniterator.hasNext()) 
              {
                BasChannelization prechl = preiniterator.next();
                if((prechl.getBasRoute() == null)) continue;
                if(prechl.getBasRoute().getRouteid().equals(route.getRouteid())==false);
                if(prechl.getIsin().equals("0")==false);
                if(prechl.getIsused().equals("1")==false);
                if ((prechl.getBasRoute() != null) && (prechl.getBasRoute().getRouteid().equals(route.getRouteid())) && (prechl.getIsin().equals("0")) && (prechl.getIsused().equals("1"))) 
                {
                  findcount = 1;
                  list.get(lastindex).setOutdirection(prechl.getDirection());
                  seq = Integer.valueOf(seq.intValue() + 1);
                  list.add(new Coordinationcorss(new CoordinationcorssId(mdl, new BigDecimal(seq.intValue())), 
                    route, null, null, null));
                  seq = Integer.valueOf(seq.intValue() + 1);
                  list.add(new Coordinationcorss(new CoordinationcorssId(mdl, new BigDecimal(seq.intValue())), 
                    null, cross, chl.getDirection(), "1"));
                  break;
                }
              }
              if (findcount == 1) 
              {
                break;
              }
            }
          }
          if (findcount == 0) 
          {
            ErrorMessage = ErrorMessage + " 请检查路口(" + list.get(lastindex).getBasCross().getName() + ")及路口(" + cross.getName() + ")，确保他们之间的路段存在，并且路段与路口的设置没有冲突！";
            break;
          }
        }
      }

      if (findcount == 1)
      {
        BasRoute route = new BasRoute();
        BasCross lastcross = list.get(list.size() - 1).getBasCross();
        findcount = 0;
        Iterator<BasChannelization> initerator = lastcross.getBasChannelizations().iterator();
        while (initerator.hasNext()) {
          BasChannelization chl = initerator.next();
          if ((chl.getDirection().endsWith(LastCrossOutDirection)) && (chl.getIsin().equals("1")) && (chl.getIsused().equals("1"))) 
          {
            route = chl.getBasRoute();
            list.add(new Coordinationcorss(new CoordinationcorssId(mdl, new BigDecimal(seq.intValue())), 
              route, null, null, null));
            list.get(list.size() - 2).setOutdirection(chl.getDirection());
            findcount = 1;
            break;
          }
        }
        if (findcount == 0) 
        {
          ErrorMessage = ErrorMessage + " 根据设定的最后一个路口的驶出方向，找不到驶离该路口的路段。";
        } 
        else 
        {
          Set<Coordinationcorss> coordinationcorsses = new HashSet<Coordinationcorss>(0);
          for (int i = 0; i < list.size(); i++) 
          {
            coordinationcorsses.add(list.get(i));
          }
          mdl.setCoordinationcorsses(coordinationcorsses);
          this.coordinationline = mdl;
        }
      }
      else
      {
        ErrorMessage="路口出口检查条件不成立";
      }
    }

    ArrayList<Map<String, Object>> al = new ArrayList<Map<String, Object>>();
    Map<String, Object> mapr = new HashMap<String, Object>();
    for (int i = 0; i < list.size(); i++) {
      Map<String, Object> m = new HashMap<String, Object>();
      m.put("crossid", list.get(i).getBasCross() == null ? "" : list.get(i).getBasCross().getCrossid().toString());
      m.put("crossname", list.get(i).getBasCross() == null ? "" : list.get(i).getBasCross().getName());
      m.put("routeid", list.get(i).getBasRoute() == null ? "" : list.get(i).getBasRoute().getRouteid().toString());
      m.put("routename", list.get(i).getBasRoute() == null ? "" : list.get(i).getBasRoute().getName());
      m.put("indirection", list.get(i).getIndirection() == null ? "" : list.get(i).getIndirection());
      m.put("outdirection", list.get(i).getOutdirection() == null ? "" : list.get(i).getOutdirection());
      al.add(m);
    }
    mapr.put("total", Integer.valueOf(al.size()));
    mapr.put("rows", al);
    mapr.put("message", ErrorMessage);

    // Convert to JSON using FastJSON
    this.resultObj = (JSONObject) JSON.toJSON(mapr);
    System.out.println(this.resultObj.toString());
    setResultObj(this.resultObj);

    return "preparedata";
  }

  protected void AddInAction() throws Exception
  {
    String message = ""; 
    message = PrepareCommitData();
    Map<String, Object> mapr = new HashMap<String, Object>();
    if (message.equals("")) {
      message = this.CoordinationLineService.Insert(this.coordinationline);
      CommonService cs = new CommonService();
      cs.UpdateCoordinationCorss(this.coordinationline.getCid().intValue());
    }

    mapr.put("message", message);

    // Convert to JSON using FastJSON
    this.resultObj = (JSONObject) JSON.toJSON(mapr);
    System.out.println(this.resultObj.toString());
    setResultObj(this.resultObj);
  }

  protected void UpdateInAction() throws Exception
  {
    Integer lineid = Integer.valueOf(ServletActionContext.getRequest().getParameter("LINEID"));
    Coordinationline br = this.CoordinationLineService.FindById(lineid);
    br.setName(this.coordinationline.getName());

    this.CoordinationLineService.Update(br);
  }

  public String Repaint()
    throws Exception
  {
    String message = "";
    message = PrepareRaintCommitData();
    Map<String, Object> mapr = new HashMap<String, Object>();
    mapr.put("errormessage", message);
    if (message.equals("")) {
      message = this.CoordinationLineService.Update(this.coordinationline);
    }
    mapr.put("message", message);

    // Convert to JSON using FastJSON
    this.resultObj = (JSONObject) JSON.toJSON(mapr);
    System.out.println(this.resultObj.toString());
    setResultObj(this.resultObj);

    return "repaint";
  }

  protected void DelInAction() throws Exception
  {
    this.CoordinationLineService.Delete(this.coordinationline.getCid());
  }

  protected void LoadInAction()
    throws Exception
  {
  }

  public List<Object[]> GetList() throws Exception
  {
    String sql = "select cid,name,direction from COORDINATIONLINE where isactive = '1' ";
    List<Object[]> arrlist = new CommonService().execSQLQuery(sql, null);
    return arrlist;
  }

  protected void LoadJsonListInAction() throws Exception
  {
    List<Object[]> arrlist = GetList();
    ArrayList<Map<String, Object>> al = new ArrayList<Map<String, Object>>();
    Map<String, Object> map = new HashMap<String, Object>();

    for (int i = 0; i < arrlist.size(); i++)
    {
      Map<String, Object> m = new HashMap<String, Object>();
      Object[] obj = arrlist.get(i);
      m.put("cid", String.valueOf(obj[0]));
      m.put("name", String.valueOf(obj[1]));
      m.put("direction", String.valueOf(obj[2]));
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
    List<Coordinationline> arrlist = this.CoordinationLineService.FindAll();
    ArrayList<Map<String, Object>> al = new ArrayList<Map<String, Object>>();
    ArrayList<Map<String, Object>> a2 = new ArrayList<Map<String, Object>>();
    Map<String, Object> map = new HashMap<String, Object>();
    for (int i = 0; i < arrlist.size(); i++) {
      Map<String, Object> m = new HashMap<String, Object>();
      m.put("cid", arrlist.get(i).getCid());
      m.put("name", arrlist.get(i).getName());
      m.put("direction", arrlist.get(i).getDirection());
      if (!arrlist.get(i).getCoordinationcorsses().isEmpty()) {
        Iterator<Coordinationcorss> iterator = arrlist.get(i).getCoordinationcorsses().iterator();
        while (iterator.hasNext()) {
          Coordinationcorss temp = iterator.next();
          Map<String, Object> mp = new HashMap<String, Object>();
          mp.put("seq", temp.getId().getSeq());
          mp.put("crossname", temp.getBasCross() == null ? "" : temp.getBasCross().getName());
          mp.put("routename", temp.getBasRoute() == null ? "" : temp.getBasRoute().getName());
          mp.put("indirection", temp.getIndirection() == null ? "" : temp.getIndirection());
          mp.put("outdirection", temp.getOutdirection() == null ? "" : temp.getOutdirection());
          mp.put("crossid", temp.getBasCross() == null ? "" : temp.getBasCross().getCrossid());
          mp.put("routeid", temp.getBasRoute() == null ? "" : temp.getBasRoute().getRouteid());
          mp.put("distance", temp.getTonextcrosslength());
          a2.add(mp);
        }
      }
      m.put("crossAndRoute", a2);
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
    Integer lineid = Integer.valueOf(ServletActionContext.getRequest().getParameter("LINEID"));
    Coordinationline mdl = this.CoordinationLineService.FindById(lineid);

    ArrayList<Map<String, Object>> al = new ArrayList<Map<String, Object>>();
    Map<String, Object> map = new HashMap<String, Object>();
    map.put("cid", mdl.getCid());
    map.put("name", mdl.getName());
    map.put("direction", mdl.getDirection());
    map.put("speed", mdl.getSpeed());

    if (!mdl.getCoordinationcorsses().isEmpty()) {
      Iterator<Coordinationcorss> iterator = mdl.getCoordinationcorsses().iterator();
      while (iterator.hasNext()) {
        Coordinationcorss temp = iterator.next();
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("seq", temp.getId().getSeq());
        m.put("crossname", temp.getBasCross() == null ? "" : temp.getBasCross().getName());
        m.put("signalIP", temp.getBasCross() == null ? "" : temp.getBasCross().getSignal().getIp());
        m.put("routename", temp.getBasRoute() == null ? "" : temp.getBasRoute().getName());
        m.put("indirection", temp.getIndirection() == null ? "" : temp.getIndirection());
        m.put("outdirection", temp.getOutdirection() == null ? "" : temp.getOutdirection());
        m.put("crossid", temp.getBasCross() == null ? "" : temp.getBasCross().getCrossid());
        m.put("distance", temp.getTonextcrosslength()==null?"0":temp.getTonextcrosslength());
        m.put("routeid", temp.getBasRoute() == null ? "" : temp.getBasRoute().getRouteid());      
        al.add(m);
      
      }
      map.put("rows", al);
      map.put("total", Integer.valueOf(mdl.getCoordinationcorsses().size()));
    }
    // Convert to JSON using FastJSON
    this.resultObj = (JSONObject) JSON.toJSON(map);
    System.out.println(this.resultObj.toString());
    setResultObj(this.resultObj);
  }

  protected void LoadListInAction() throws Exception
  {
    this.coordinationlinelist = this.CoordinationLineService.FindAll();
  }

  protected void LoadInitInAction() throws Exception
  {
  }

  protected void LoadBusinessInAction() throws Exception
  {
    Integer lineid = Integer.valueOf(ServletActionContext.getRequest().getParameter("LINEID"));
    this.coordinationline = this.CoordinationLineService.FindById(lineid);

    List<Coordinationcorss> coordinationcorsses = this.CoordinationLineService.FindItemById(lineid);
    this.coordinationline.setCoordinationcorsses(new HashSet<Coordinationcorss>(coordinationcorsses));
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

  protected void LoadGislistInAction() throws Exception {
  }

  public void setServletRequest(HttpServletRequest arg0) {
    this.request = arg0;
  }

  public String LoadRoute() throws Exception
  {
    Integer lineid = Integer.valueOf(ServletActionContext.getRequest().getParameter("LINEID"));

    List<Coordinationcorss> coordinationcorsses = this.CoordinationLineService.FindItemById(lineid);
    ArrayList<Map<String, Object>> al = new ArrayList<Map<String, Object>>();
    Map<String, Object> map = new HashMap<String, Object>();
    for (int i = 0; i < coordinationcorsses.size(); i++) {
      if (coordinationcorsses.get(i).getBasRoute() != null) {
        BasRoute route = coordinationcorsses.get(i).getBasRoute();
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("id", route.getRouteid() == null ? "" : route.getRouteid());
        m.put("name", route.getName() == null ? "" : route.getName());
        m.put("indirection", route.getIndirection() == null ? "" : route.getIndirection());
        m.put("outdirection", route.getOutdirection() == null ? "" : route.getOutdirection());
        al.add(m);
      }
    }
    map.put("total", Integer.valueOf(al.size()));
    map.put("rows", al);

    // Convert to JSON using FastJSON
    this.resultObj = (JSONObject) JSON.toJSON(map);
    System.out.println(this.resultObj.toString());
    setResultObj(this.resultObj);
    return "ok";
  }

  public String LoadRoute1() throws Exception
  {
    Integer lineid = Integer.valueOf(ServletActionContext.getRequest().getParameter("LINEID"));

    List<Coordinationcorss> coordinationcorsses = this.CoordinationLineService.FindItemById(lineid);
    ArrayList<Map<String, Object>> al = new ArrayList<Map<String, Object>>();
    Map<String, Object> map = new HashMap<String, Object>();
    for (int i = 0; i < coordinationcorsses.size(); i++) {
      if (coordinationcorsses.get(i).getBasRoute() != null) {
        BasRoute route = coordinationcorsses.get(i).getBasRoute();
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("id", route.getRouteid() == null ? "" : route.getRouteid());
        m.put("name", route.getName() == null ? "" : route.getName());
        m.put("indirection", route.getIndirection() == null ? "" : route.getIndirection());
        m.put("outdirection", route.getOutdirection() == null ? "" : route.getOutdirection());
        m.put("routeid", route.getRouteid());
        m.put("length", route.getLength());
        m.put("limitspeed", route.getLimitspeed());
        ArrayList<Map<String, Object>> a2 = new ArrayList<Map<String, Object>>();

        Iterator<BasRoutegeograph> iterator = route.getBasRoutegeographs().iterator();
        while (iterator.hasNext())
        {
          BasRoutegeograph temp = iterator.next();
          Map<String, Object> mm = new HashMap<String, Object>();
          mm.put("latitude", temp.getLatitude());
          mm.put("longtitude", temp.getLongtitude());
          a2.add(mm);
        }
        m.put("routegraph", a2);
        al.add(m);
      }
    }

    map.put("total", Integer.valueOf(al.size()));
    map.put("rows", al);

    // Convert to JSON using FastJSON
    this.resultObj = (JSONObject) JSON.toJSON(map);
    System.out.println(this.resultObj.toString());
    setResultObj(this.resultObj);
    return "ok";
  }
}