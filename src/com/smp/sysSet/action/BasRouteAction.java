package com.smp.sysSet.action;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.servlet.http.HttpServletRequest;

import org.apache.struts2.ServletActionContext;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.opensymphony.xwork2.ModelDriven;
import com.smp.base.BaseAction;
import com.smp.sysSet.domain.BasCross;
import com.smp.sysSet.domain.BasRoute;
import com.smp.sysSet.domain.BasRoutegeograph;
import com.smp.sysSet.domain.BasRoutegeographId;
import com.smp.sysSet.service.IBasCrossService;
import com.smp.sysSet.service.IBasRouteService;
import com.smp.sysSet.serviceImpl.BasCrossService;
import com.smp.sysSet.serviceImpl.BasRouteService;
import com.smp.sysSet.serviceImpl.CommonService;

public class BasRouteAction extends BaseAction implements
ModelDriven<BasRoute>{
	
	
	private BasRoute route = new BasRoute();
	IBasRouteService routeService = new BasRouteService();
	IBasCrossService crossService = new BasCrossService();
	public BasRoute getModel() {
		return route;
	}	
	private static final long serialVersionUID = 1L;
	private BasCross basCrossByOutcrossid;
	private BasCross basCrossByIncrossid;
	private int routeid;
	private String name;
	private String code;
	private int lanenum;
	private int length;
	private Float limitspeed;
	public Float getLimitspeed() {
		return limitspeed;
	}

	public void setLimitspeed(Float limitspeed) {
		this.limitspeed = limitspeed;
	}
	private String geo_longtitude;
	private String geo_latitude;
	private String geo_seq;
	private List<BasCross> lcross;	
	private int InCrossid;
	private int OutCrossid;
	private int indirection;
	private int outdirection;
	private JSONObject resultObj;
	private JSONArray resultArray;
	NetCheckAction netcheck = new NetCheckAction();
	public JSONObject getResultObj() {
		return resultObj;
	}

	public void setResultObj(JSONObject resultObj) {
		this.resultObj = resultObj;
	}

	public JSONArray getResultArray() {
		return resultArray;
	}

	public void setResultArray(JSONArray resultArray) {
		this.resultArray = resultArray;
	}

	protected String msg;

	public String getMsg() {
		return msg;
	}

	public void setMsg(String msg) {
		this.msg = msg;
	}
	
	
	public int getInCrossid() {
		return InCrossid;
	}

	public void setInCrossid(int inCrossid) {
		InCrossid = inCrossid;
	}

	public int getOutCrossid() {
		return OutCrossid;
	}

	public void setOutCrossid(int outCrossid) {
		OutCrossid = outCrossid;
	}

	public BasRoute getRoute() {
		return route;
	}

	public void setRoute(BasRoute route) {
		this.route = route;
	}

	public List<BasCross> getLcross() {
		return lcross;
	}

	public void setLcross(List<BasCross> lcross) {
		this.lcross = lcross;
	}

	public String getGeo_longtitude() {
		return geo_longtitude;
	}

	public void setGeo_longtitude(String geoLongtitude) {
		geo_longtitude = geoLongtitude;
	}

	public String getGeo_latitude() {
		return geo_latitude;
	}

	public void setGeo_latitude(String geoLatitude) {
		geo_latitude = geoLatitude;
	}

	public String getGeo_seq() {
		return geo_seq;
	}

	public void setGeo_seq(String geoSeq) {
		geo_seq = geoSeq;
	}

	public BasCross getBasCrossByOutcrossid() {
		return basCrossByOutcrossid;
	}

	public void setBasCrossByOutcrossid(BasCross basCrossByOutcrossid) {
		this.basCrossByOutcrossid = basCrossByOutcrossid;
	}

	public BasCross getBasCrossByIncrossid() {
		return basCrossByIncrossid;
	}

	public void setBasCrossByIncrossid(BasCross basCrossByIncrossid) {
		this.basCrossByIncrossid = basCrossByIncrossid;
	}

	public int getRouteid() {
		return routeid;
	}

	public void setRouteid(int routeid) {
		this.routeid = routeid;
	}
	
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

	public int getLanenum() {
		return lanenum;
	}

	public void setLanenum(int lanenum) {
		this.lanenum = lanenum;
	}

	public int getLength() {
		return length;
	}

	public void setLength(int length) {
		this.length = length;
	}

	public int getIndirection() {
		return indirection;
	}

	public void setIndirection(int indirection) {
		this.indirection = indirection;
	}

	public int getOutdirection() {
		return outdirection;
	}

	public void setOutdirection(int outdirection) {
		this.outdirection = outdirection;
	}

	
	public String Add ()  throws Exception 
	 {		 
		String isvalid="1";
		String isactive ="1";
		route.setIsvalid(isvalid);
		route.setIsactive(isactive);
		route.setCode("1");
		route.setBasRoutegeographs(getBasRoutegeographs(route));
		route.setIsboundary(route.getIsboundary()==null?"0":route.getIsboundary());
		route.setIsonewaystreet(route.getIsonewaystreet()==null?"0":route.getIsonewaystreet());
		routeService.save(route);
		netcheck.IsValidNetSet();
		return SUCCESS;
	 }
	 
	@SuppressWarnings("unchecked")
	public String InOut() throws Exception {
		String id=ServletActionContext.getRequest().getParameter("routeid");
		routeid = Integer.parseInt(id);		
		BasRoute routedb = routeService.findById(routeid);
		
		resultObj = JSONObject.parseObject(getJsonObjects());
		Map map = new HashMap();
		for (Iterator iter = resultObj.keySet().iterator(); iter.hasNext();) {
			String key = (String) iter.next();
			map.put(key, resultObj.get(key));
		}

		JSONArray array = JSONArray.parseArray(map.get("channelization").toString());
		for (Iterator iter = array.iterator(); iter.hasNext();) {
			JSONObject jsonObject = (JSONObject) iter.next();
			if("1".equals(jsonObject.getString("isin"))){
				InCrossid = Integer.parseInt(jsonObject.getString("crossid"));
				route.setIndirection(jsonObject.getString("direction"));
				basCrossByIncrossid = crossService.findById(Integer.parseInt(jsonObject.getString("crossid")));
				routedb.setBasCrossByIncrossid(basCrossByIncrossid);
				routedb.setIndirection(jsonObject.getString("direction"));
			}else if("0".equals(jsonObject.getString("isin"))){
				OutCrossid = Integer.parseInt(jsonObject.getString("crossid"));
				route.setOutdirection(jsonObject.getString("direction"));
				basCrossByOutcrossid = crossService.findById(Integer.parseInt(jsonObject.getString("crossid")));
				routedb.setBasCrossByOutcrossid(basCrossByOutcrossid);
				routedb.setOutdirection(jsonObject.getString("direction"));
			}
		}
		routeService.update(routedb);
		netcheck.IsValidNetSet();
		
		String sql="";
		CommonService cs = new CommonService();
		sql =" update BAS_Channelization  set routeid=null where ROUTEID =?";
		List<Object> params = new ArrayList();			
		params.add(routeid);
		cs.ExecuteSQLParams(sql, params);
		
		sql=" update BAS_Channelization  set routeid=? where crossid=? and DIRECTION=? and  IsUsed = '1'";
		List<Object> params2 = new ArrayList();
		params2.add(routeid);
		params2.add(InCrossid);
		params2.add(route.getIndirection());
		cs.ExecuteSQLParams(sql, params2);
		
		sql=" update BAS_Channelization  set routeid=? where crossid=? and DIRECTION=? and  IsUsed = '1'";
		List<Object> params3 = new ArrayList();
		params3.add(routeid);
		params3.add(OutCrossid);
		params3.add(route.getOutdirection());
		cs.ExecuteSQLParams(sql, params3);
		return SUCCESS;
	 }
	 
	@SuppressWarnings("unchecked")
	public String crossInit() throws Exception {
		HttpServletRequest request = ServletActionContext.getRequest();
		String id = request.getParameter("routeid");
		if (id != null) {
			routeid = Integer.parseInt(id);
			route = routeService.findById(routeid);
		 	
		 	if("1".equals(route.getIsboundary())){
		 		if(route.getBasCrossByIncrossid()!=null){
			 		request.setAttribute("jsonObjectsA", "{\"crossid\":\""+route.getBasCrossByIncrossid().getCrossid()+"\",\"direction\":\""+route.getIndirection()+"\",\"isin\":\""+1+"\"}");
			 		
			 		String sql="select itemid from bas_channelization t where t.isin=1 and t.routeid = ? and t.crossid=? and t.direction=?";
					List<Object> params = new ArrayList<Object>();
					params.add(route.getRouteid());
					params.add(route.getBasCrossByIncrossid().getCrossid());
					params.add(route.getIndirection());
					List arrlist = new CommonService().execSQLQuery(sql, params);
					if(arrlist!=null&&arrlist.size()>0){
						request.setAttribute("initemid", arrlist.get(0));
					}
			 	}else if(route.getBasCrossByOutcrossid()!=null){
				 	request.setAttribute("jsonObjectsB", "{\"crossid\":\""+route.getBasCrossByOutcrossid().getCrossid()+"\",\"direction\":\""+route.getOutdirection()+"\",\"isin\":\""+0+"\"}");
				 	
				 	String sql="select itemid from bas_channelization t where t.isin=0 and t.routeid = ? and t.crossid=? and t.direction=?";
					List<Object> params = new ArrayList();
					params.add(route.getRouteid());
					params.add(route.getBasCrossByOutcrossid().getCrossid());
					params.add(route.getOutdirection());
					List arrlist = new CommonService().execSQLQuery(sql, params);
					if(arrlist!=null&&arrlist.size()>0){
						request.setAttribute("initemid", arrlist.get(0));
					}
			 	}
		 	}else if("0".equals(route.getIsboundary())){
		 		if(route.getBasCrossByIncrossid()!=null){
			 		request.setAttribute("jsonObjectsA", "{\"crossid\":\""+route.getBasCrossByIncrossid().getCrossid()+"\",\"direction\":\""+route.getIndirection()+"\",\"isin\":\""+1+"\"}");
			 		
			 		String sql="select itemid from bas_channelization t where t.isin=1 and t.routeid = ? and t.crossid=? and t.direction=?";
					List<Object> params = new ArrayList();
					params.add(route.getRouteid());
					params.add(route.getBasCrossByIncrossid().getCrossid());
					params.add(route.getIndirection());
					List arrlist = new CommonService().execSQLQuery(sql, params);
					if(arrlist!=null&&arrlist.size()>0){
						request.setAttribute("initemid", arrlist.get(0));
					}
			 	}
			 	if(route.getBasCrossByOutcrossid()!=null){
				 	request.setAttribute("jsonObjectsB", "{\"crossid\":\""+route.getBasCrossByOutcrossid().getCrossid()+"\",\"direction\":\""+route.getOutdirection()+"\",\"isin\":\""+0+"\"}");
				 	
				 	String sql="select itemid from bas_channelization t where t.isin=0 and t.routeid = ? and t.crossid=? and t.direction=?";
					List<Object> params = new ArrayList();
					params.add(route.getRouteid());
					params.add(route.getBasCrossByOutcrossid().getCrossid());
					params.add(route.getOutdirection());
					List arrlist = new CommonService().execSQLQuery(sql, params);
					if(arrlist!=null&&arrlist.size()>0){
						request.setAttribute("outitemid", arrlist.get(0));
					}
			 	}
			}
		}

		request.setAttribute("route", route);
		return "crossInit";
	}

	@SuppressWarnings("unchecked")
	public String init() throws Exception {
		String id=ServletActionContext.getRequest().getParameter("routeid");
		if (id != null)
		routeid = Integer.parseInt(id);
		route = (BasRoute)routeService.findById(routeid);
		route.setRouteid(routeid);
		
		List<BasRoutegeograph> geolist = new ArrayList();
		HttpServletRequest request = ServletActionContext.getRequest(); 
		Iterator<BasRoutegeograph> iterator = route.getBasRoutegeographs().iterator();
		while (iterator.hasNext()) {
			BasRoutegeograph  temp=iterator.next();
			geolist.add(temp);
		}		
		request.setAttribute("geolist", geolist);

		return "update";
	}
	 
	public String Update() throws Exception {
	    String isvalid="1";
		String isactive="1";
		route.setCode("1");
		route.setIsvalid(isvalid);
		route.setIsactive(isactive);
		route.setIsboundary(route.getIsboundary()==null?"0":route.getIsboundary());
		route.setIsonewaystreet(route.getIsonewaystreet()==null?"0":route.getIsonewaystreet());
	 	routeService.update(route);
	 	netcheck.IsValidNetSet();
		return SUCCESS;
	}
	 
	@SuppressWarnings("unchecked")
	public String Repain() throws Exception {
	 	BasRoute br = routeService.findById(route.getRouteid());
	 	
	 	String[] longtitude = geo_longtitude.split(",");
		String[] latitude = geo_latitude.split(",");
	 	Iterator<BasRoutegeograph>  iterator =  br.getBasRoutegeographs().iterator();
	 	int i=0;
		while (iterator.hasNext()) {
			BasRoutegeograph temp = iterator.next();
			temp.setLatitude(Double.valueOf(latitude[i]));
			temp.setLongtitude(Double.valueOf(longtitude[i]));
			i++;
		}

	 	routeService.update(br);
	    return SUCCESS;   
	}
	
	@SuppressWarnings("unchecked")
	private Set getBasRoutegeographs(BasRoute route) throws Exception {
		int seq;
		double jingdu, weidu;
		Set basRoutegeographs = new HashSet(0);
		BasRoutegeographId id;
		String[] seqlist = geo_seq.split(",");
		String[] longtitude = geo_longtitude.split(",");
		String[] latitude = geo_latitude.split(",");
		for (int i = 0; i < seqlist.length; i++) {  
			seq = Integer.valueOf(seqlist[i].toString());
			jingdu = Double.valueOf(longtitude[i].toString());
			weidu = Double.valueOf(latitude[i].toString());
			id = new BasRoutegeographId(route, new BigDecimal(seq));
			BasRoutegeograph basgeo = new BasRoutegeograph();
			basgeo.setId(id);
			basgeo.setLatitude(weidu);
			basgeo.setLongtitude(jingdu);
			basRoutegeographs.add(basgeo);
		}
		return basRoutegeographs;
	}

	protected void DelInAction() throws Exception {
		routeService.delete(route.getRouteid());
	}
	
	@SuppressWarnings("unchecked")
	public String GetRouteByid() throws Exception {
		String id = GetParameter("id");
		BasRoute basRout = routeService.findById(Integer.valueOf(id));
		Map m = new HashMap();
		m.put("routeid", basRout.getRouteid());
		m.put("name", basRout.getName());
		m.put("length", basRout.getLength());
		m.put("limitspeed", basRout.getLimitspeed());
		m.put("indirection", basRout.getIndirection() == null ? "" : basRout.getIndirection());
		m.put("outdirection", basRout.getOutdirection() == null ? "" : basRout.getOutdirection());
		ArrayList<Map<String, String>> a2 = new ArrayList();

		Iterator<BasRoutegeograph> iterator = basRout.getBasRoutegeographs().iterator();
		while (iterator.hasNext()) {
			BasRoutegeograph temp = iterator.next();
			Map mm = new HashMap();
			mm.put("latitude", temp.getLatitude());
			mm.put("longtitude", temp.getLongtitude());
			a2.add(mm);
		}
		m.put("routegraph", a2);

		resultObj = new JSONObject(m);
		System.out.println(resultObj.toString());
		setResultObj(resultObj);
		return JSONLOADLISTMESSAGE; 
	}
	
	@SuppressWarnings("unchecked")
	public List<Object[]> GetList() throws Exception {
		String sql = "select routeid,name,length,limitspeed from BAS_ROUTE where isactive = '1' ";
		List<Object[]> arrlist = new CommonService().execSQLQuery(sql, null);
		return arrlist;
	}
	
	@SuppressWarnings("unchecked")
	@Override
	protected void LoadJsonListInAction() throws Exception {
		List<Object[]> arrlist = GetList();
		ArrayList<Map<String, String>> al = new ArrayList();
		Map map = new HashMap();
		
		for (int i = 0; i < arrlist.size(); i++) {
			Map m = new HashMap();
			Object[] obj = arrlist.get(i);
			m.put("routeid", String.valueOf(obj[0]));
			m.put("name", String.valueOf(obj[1]));
			m.put("length", String.valueOf(obj[2]));
			m.put("limitspeed", String.valueOf(obj[3]));
			al.add(m);
		}
		map.put("total", arrlist.size());
		map.put("rows", al);

		resultObj = new JSONObject(map);
		System.out.println(resultObj.toString());
		setResultObj(resultObj);
	}
	
	
	@SuppressWarnings("unchecked")
	public String LoadJsonListInActionJL() throws Exception {
		List<BasRoute>  arrlist = routeService.findAll();
		ArrayList<Map<String, String>> al = new ArrayList();
	    Map map = new HashMap();
		for (int i = 0; i < arrlist.size(); i++) {
			Map m = new HashMap();
			m.put("routeid", arrlist.get(i).getRouteid());
			m.put("name", arrlist.get(i).getName());
			m.put("length", arrlist.get(i).getLength());
			m.put("limitspeed", arrlist.get(i).getLimitspeed());
			ArrayList<Map<String, String>> a2 = new ArrayList();
			Iterator<BasRoutegeograph>  iterator =  arrlist.get(i).getBasRoutegeographs().iterator();
			while (iterator.hasNext()) {
				BasRoutegeograph temp = iterator.next();
				Map mm = new HashMap();
				mm.put("latitude", temp.getLatitude());
				mm.put("longtitude", temp.getLongtitude());
				a2.add(mm);
			}
			m.put("geograph", a2);
			al.add(m);
		}
		map.put("total", arrlist.size());
		map.put("rows", al);

		resultObj = new JSONObject(map);
		System.out.println(resultObj.toString());
		setResultObj(resultObj);
		return "jsonloadlist";
	}

	@SuppressWarnings("unchecked")
	public String GetJsonDataForCombox() throws Exception {
	    List<BasRoute> arrlist = routeService.findAll();
	    JSONArray resultArray = new JSONArray();
	    
	    for (BasRoute route : arrlist) {
	        JSONObject jsonObject = new JSONObject();
	        jsonObject.put("routeid", route.getRouteid());
	        jsonObject.put("name", route.getName());
	        jsonObject.put("rname", route.getName());
	        jsonObject.put("length", route.getLength());
	        jsonObject.put("limitspeed", route.getLimitspeed() == null ? "" : route.getLimitspeed());
	        resultArray.add(jsonObject);
	    }
	    
	    String jsonString = resultArray.toJSONString();
	    System.out.println(jsonString);
	    
	    return jsonString;
	}

	@SuppressWarnings("unchecked")
	public String IsUnique() throws Exception {
		String sql = "select * from BAS_ROUTE where ROUTEID <>? and name=? and isactive = '1' ";
		List<Object> params = new ArrayList();
		params.add(route.getRouteid() == null ? 0 : route.getRouteid());
		params.add(route.getName());

		String unique = new CommonService().isunique(sql, params) == true ? "1" : "0";
		Map map = new HashMap();
		map.put("unique", unique);

		resultObj = new JSONObject(map);
		setResultObj(resultObj);
		return "ok";
	}
	 
	@SuppressWarnings("unchecked")
	public String queryInOut() throws Exception {
	 	HttpServletRequest request = ServletActionContext.getRequest();
	 	String isused=request.getParameter("isused");
	 	String isin=request.getParameter("isin");
	 	
	 	String currentcrossdir=request.getParameter("currentcrossdirs");
	 	
	 	//sql先写 之后再换
	 	String sql = "";
	 	if("0".equals(isin)){
	 		//单线
	 		if("1".equals(isused)){
	 			sql = "select b.crossid,b.name,c.itemid,c.direction,c.isin,c.isused,"+
					 		"(select r.name from bas_route r where r.routeid = c.routeid) rname "+
					 	"from bas_cross b, bas_channelization c "+
					 	"where b.crossid = c.crossid "+
					 	"and b.isactive='1' "+
					 	"and c.isused = '0' "+
					 	"and c.isin = 1";
				if(currentcrossdir!=null&&!"".equals(currentcrossdir)){
					sql+=" and c.direction<>'"+currentcrossdir+"'";
				}
	 		}
	 		//双线
	 		else if("0".equals(isused)){
	 			sql = "select b.crossid,b.name,c.itemid,c.direction,c.isin,c.isused,"+
					 		"(select r.name from bas_route r where r.routeid = c.routeid) rname "+
					 	"from bas_cross b, bas_channelization c "+
					 	"where b.crossid = c.crossid "+
					 	"and b.isactive='1' "+
					 	"and c.isused = '1' ";
	 			if(currentcrossdir!=null&&!"".equals(currentcrossdir)){
	 				sql+=" and c.direction<>'"+currentcrossdir+"'";
				}
	 			sql="select * from ("+sql+") tmp where tmp.itemid not in (" +
		 			"select c2.itemid "+
		 			  "from bas_channelization c2, "+
		 			       "(select b1.crossid, c1.direction, c1.itemid "+
		 			          "from bas_cross b1, bas_channelization c1 "+
		 			         "where b1.crossid = c1.crossid "+
		 			           "and b1.isactive = '1' "+
		 			           "and c1.isused = '0') c3 "+
		 			 "where c2.direction = c3.direction "+
		 			   "and c2.crossid = c3.crossid "+
		 			   "and c2.isused = '1' "+
	 					")";
	 		}
	 	}else if("1".equals(isin)){
	 		//单线
	 		if("1".equals(isused)){
	 			sql = "select b.crossid,b.name,c.itemid,c.direction,c.isin,c.isused,"+
					 		"(select r.name from bas_route r where r.routeid = c.routeid) rname "+
					 	"from bas_cross b, bas_channelization c "+
					 	"where b.crossid = c.crossid "+
					 	"and b.isactive='1' "+
					 	"and c.isused = '0' "+
					 	"and c.isin = 0";
				if(currentcrossdir!=null&&!"".equals(currentcrossdir)){
					sql+=" and c.direction<>'"+currentcrossdir+"'";
				}
	 		}
	 		//双线
	 		else if("0".equals(isused)){
	 			sql = "select b.crossid,b.name,c.itemid,c.direction,c.isin,c.isused,"+
					 		"(select r.name from bas_route r where r.routeid = c.routeid) rname "+
					 	"from bas_cross b, bas_channelization c "+
					 	"where b.crossid = c.crossid "+
					 	"and b.isactive='1' "+
					 	"and c.isused = '1' ";
	 			if(currentcrossdir!=null&&!"".equals(currentcrossdir)){
	 				sql+=" and c.direction<>'"+currentcrossdir+"'";
				}
	 			sql="select * from ("+sql+") tmp where tmp.itemid not in (" +
		 			"select c2.itemid "+
		 			  "from bas_channelization c2, "+
		 			       "(select b1.crossid, c1.direction, c1.itemid "+
		 			          "from bas_cross b1, bas_channelization c1 "+
		 			         "where b1.crossid = c1.crossid "+
		 			           "and b1.isactive = '1' "+
		 			           "and c1.isused = '0') c3 "+
		 			 "where c2.direction = c3.direction "+
		 			   "and c2.crossid = c3.crossid "+
		 			   "and c2.isused = '1' "+
	 					")";
	 		}
	 		
	 	}else if("2".equals(isin)){
	 		//单线
	 		if("1".equals(isused)){
	 			sql = "select b.crossid,b.name,c.itemid,c.direction,c.isin,c.isused,"+
					 		"(select r.name from bas_route r where r.routeid = c.routeid) rname "+
					 	"from bas_cross b, bas_channelization c "+
					 	"where b.crossid = c.crossid "+
					 	"and b.isactive='1' "+
					 	"and c.isused = '0' "+
					 	"and c.isin = 0";
	 		}
	 		//双线
	 		else if("0".equals(isused)){
	 			sql = "select b.crossid,b.name,c.itemid,c.direction,c.isin,c.isused,"+
					 		"(select r.name from bas_route r where r.routeid = c.routeid) rname "+
					 	"from bas_cross b, bas_channelization c "+
					 	"where b.crossid = c.crossid "+
					 	"and b.isactive='1' "+
					 	"and c.isused = '1' ";
	 			sql="select * from ("+sql+") tmp where tmp.itemid not in (" +
		 			"select c2.itemid "+
		 			  "from bas_channelization c2, "+
		 			       "(select b1.crossid, c1.direction, c1.itemid "+
		 			          "from bas_cross b1, bas_channelization c1 "+
		 			         "where b1.crossid = c1.crossid "+
		 			           "and b1.isactive = '1' "+
		 			           "and c1.isused = '0') c3 "+
		 			 "where c2.direction = c3.direction "+
		 			   "and c2.crossid = c3.crossid "+
		 			   "and c2.isused = '1' "+
	 					")";
	 		}
	 		
	 	}
		 	
		System.out.println(sql);
		List arrlist = new CommonService().execSQLQuery(sql, null);
		
		ArrayList<Map<String, String>> al = new ArrayList();
	    Map map = new HashMap();
	    
	    List<Object[]> listbak = new ArrayList();
	    int l = arrlist.size();
		for (int i = 0; i < l; i++) {
			Object[] obj = (Object[]) arrlist.get(i);
			//去重：crossid、direction、isused、isin
			Object[] objtmp = new Object[4];
			objtmp[0]=obj[0];
			objtmp[1]=obj[3];
			objtmp[2]=obj[5];
			objtmp[3]=obj[4];
			if(i<1){
				listbak.add(objtmp);
			}else{
				int k = listbak.size();
				int j = 0;
				for(; j < k; j++){
					Object[] objtmp2 = listbak.get(j);
					if(objtmp[0].equals(objtmp2[0])&&objtmp[1].equals(objtmp2[1])&&
							objtmp[2].equals(objtmp2[2])&&objtmp[3].equals(objtmp2[3])){
						break;
					}
				}
				if(j>=k){
					listbak.add(objtmp);
				}else{
					continue;
				}
			}
			
			Map m = new HashMap();
			m.put("crossid", obj[0]);
			m.put("name", obj[1]);
			m.put("itemid", obj[2]);
			m.put("direction", obj[3]);
			m.put("isin", obj[4]);
			m.put("isused", obj[5]);
			m.put("relativeRoute", obj[6]==null?"":obj[6]);
			m.put("isRelativeRoute", obj[6]==null?"0":"1");//0没有  1有
			al.add(m);
		}
	  
		map.put("total", al.size());
		Collections.sort(al,new OrderByCrossName());
		map.put("rows", al);
      
		resultObj=new JSONObject(map); 
		System.out.println(resultObj.toString());
		setResultObj(resultObj); 
		return "jsonloadlist";
	}
}

