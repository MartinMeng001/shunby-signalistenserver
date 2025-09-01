package com.smp.sysSet.action;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.struts2.ServletActionContext;

import com.opensymphony.xwork2.ModelDriven;
import com.smp.base.BaseAction;
import com.smp.common.ClearChild;
import com.smp.common.Common;
import com.smp.sysSet.domain.BasCross;
import com.smp.sysSet.domain.BasRegion;
import com.smp.sysSet.domain.BasRegionandcross;
import com.smp.sysSet.domain.BasRegionandcrossId;
import com.smp.sysSet.domain.Signal;
import com.smp.sysSet.serviceImpl.BasCrossService;
import com.smp.sysSet.serviceImpl.BasRegionService;
import com.smp.sysSet.serviceImpl.CommonService;

@SuppressWarnings("serial")
public class BasRegionAction implements ModelDriven<BasRegion> {
   
	private BasRegion basRegion = new BasRegion();
	public BasRegion getBasRegion() {
		return basRegion;
	}
	public void setBasRegion(BasRegion basRegion) {
		this.basRegion = basRegion;
	}

	private BasRegionService sw = new BasRegionService();
	private BasCrossService basCrossService = new BasCrossService();
	private String objcrossID;
	private Integer TableID;
	
	public Integer getTableID() {
		return TableID;
	}
	public void setTableID(Integer tableID) {
		TableID = tableID;
	}
	public String getObjcrossID() {
		return objcrossID;
	}
	public void setObjcrossID(String objcrossID) {
		this.objcrossID = objcrossID;
	}
	public BasRegion getModel() {
		return basRegion;
	}
	@SuppressWarnings("unchecked")
	protected void AddpageInAction() throws Exception {
		Map map = new HashMap();
		map.put("pass", "true");
		Common.writeJson(map);
	}
	
	
	@SuppressWarnings("unchecked")
	protected void EditpageInAction() throws Exception {
		Map map = new HashMap();
		map.put("pass", "true");
		Common.writeJson(map);
	}

	protected void AddInAction() throws Exception {
		basRegion.setBasRegionandcrosses(getBasRegionAndCross(basRegion));
		sw.Insert(basRegion);
	}
	
	@SuppressWarnings("unchecked")
	private Set<BasRegionandcross> getBasRegionAndCross(BasRegion region) throws Exception {
                try{
	     BasCross basCross=new BasCross(); 
		 String[] crossidArray = objcrossID.split(",");
		 Set<String> crossIdSet = new HashSet<String>(Arrays.asList(crossidArray));
		 
		 int crossid;
		 Set<BasRegionandcross> basRegionandcrosses = new HashSet<BasRegionandcross>(crossIdSet.size());
		 for(String crossId : crossIdSet) { 
			 BasRegionandcrossId id;
			 if(crossId != null) {
				 crossid =Integer.valueOf(crossId);
				 basCross = basCrossService.findById(crossid);
			 }
			 id = new BasRegionandcrossId(region,basCross);
			 BasRegionandcross bas= new BasRegionandcross();
			 bas.setId(id);
			 
			 basRegionandcrosses.add(bas);	
		 } 
		 return basRegionandcrosses;
                } catch(Exception e) {
                        System.out.println(e.toString());
                }
                return null;
	 }

	protected void UpdateInAction() throws Exception {
		BasRegion bs = sw.FindById(basRegion.getId());
		ClearChild.execsql("delete from bas_regionandcross where id = "+String.valueOf(bs.getId()));
		bs.setBasRegionandcrosses(getBasRegionAndCross(basRegion));
		bs.setName(basRegion.getName());
		sw.Update(bs);
	}

	protected void DelInAction() throws Exception {
		BasRegion bs = sw.FindById(basRegion.getId());
		ClearChild.execsql("delete from bas_regionandcross where id = "+String.valueOf(bs.getId()));
		bs.setIsactive("0");
		sw.Update(bs);
	}

	protected void LoadInAction() throws Exception {
		sw.FindAll();
	}
	
	@SuppressWarnings("unchecked")
	public String LoadJsonListInActionJL() throws Exception {
		
		List<BasRegion>  arrlist = sw.FindAll();
		ArrayList<Map<String, String>> al = new ArrayList<Map<String, String>>();
	    Map map = new HashMap();
		for (int i = 0; i < arrlist.size(); i++) {
			Map m = new HashMap();
			m.put("id", arrlist.get(i).getId());
			m.put("name", arrlist.get(i).getName());
			m.put("remark", arrlist.get(i).getRemark()==null?"":arrlist.get(i).getRemark());
			
			
			Iterator iterator = arrlist.get(i).getBasRegionandcrosses().iterator();//先迭代出来   
			ArrayList<Map<String, String>> a2 = new ArrayList<>();
			while (iterator.hasNext()) {//遍历   
				BasRegionandcross dtl = (BasRegionandcross) iterator.next();
				if (dtl.getId().getBasCross() != null) {
					if (dtl.getId().getBasCross().getIsactive().equals("1")) {
						BasCross cross = dtl.getId().getBasCross();
						Map m2 = new HashMap();
						m2.put("id", cross.getCrossid());
						m2.put("name", cross.getName() == null ? "" : cross.getName());
						m2.put("latitude", cross.getLatitude() == null ? "" : cross.getLatitude());
						m2.put("longtitude", cross.getLongtitude() == null ? "" : cross.getLongtitude());
						a2.add(m2);
					}
				}
			}  
			m.put("cross", a2);
			al.add(m);
		}
		map.put("total", arrlist.size());
		map.put("rows", al);

		//resultObj = JSONObject.fromObject(map);
		//System.out.println(resultObj.toString());
		//setResultObj(resultObj);
		return "jsonloadlist";
	}
	
	@SuppressWarnings("unchecked")
	public String LoadCross() throws Exception{		
		List<BasRegion>  arrlist = sw.FindAll();
		ArrayList<Map<String, String>> al = new ArrayList<>();
	    Map map = new HashMap();
	    Integer treeid = 1000000;
		for (int i = 0; i < arrlist.size(); i++) {
			Map m = new HashMap();
			Integer parentid = treeid + arrlist.get(i).getId();
			m.put("id", parentid);
			m.put("name", "["+arrlist.get(i).getName() + "]");
			al.add(m);
			
			Iterator iterator = arrlist.get(i).getBasRegionandcrosses().iterator();//先迭代出来   
         
			while (iterator.hasNext()) {// 遍历
				BasRegionandcross dtl = (BasRegionandcross) iterator.next();
				if (dtl.getId().getBasCross() != null) {
					if (dtl.getId().getBasCross().getIsactive().equals("1")) {
						BasCross cross = dtl.getId().getBasCross();
						Map m2 = new HashMap();				
						m2.put("id", parentid.toString()+cross.getCrossid().toString());
						m2.put("name", cross.getName() + "["  + Common.GetCrossShape(cross.getShape())+"]");
						m2.put("crossid", cross.getCrossid());
						m2.put("_parentId", parentid);
						m2.put("latitude", cross.getLatitude());
						m2.put("longtitude", cross.getLongtitude());
						al.add(m2);
					}
				}
			}
		}
		map.put("total", arrlist.size());
		map.put("rows", al);

//		resultObj = JSONObject.fromObject(map);
//		System.out.println(resultObj.toString());
//		setResultObj(resultObj); 
		return "jsonloadlist";
	}
	
	@SuppressWarnings("unchecked")
	public String LoadSignalAndRegionTree() throws Exception {
		//权限区域限制
		String sql = "select a.id from pub_userandactor ua,pub_user u,pub_actorandarea a where ua.id=u.id and ua.actor_id=a.actor_id and u.loginname=?";
		ArrayList<Object> params = new ArrayList<>();
		params.add(ServletActionContext.getRequest().getSession(true).getAttribute("username"));
		List<Object[]> idlist = new CommonService().execSQLQuery(sql, params);
		StringBuffer paramValue = new StringBuffer();
		for (int i = 0; i < idlist.size(); i++) {
			if (i == 0) {
				paramValue.append(idlist.get(i) == null ? "" : idlist.get(i));
			} else {
				if (idlist.get(i) != null) {
					paramValue.append(",");
					paramValue.append(idlist.get(i));
				}
			}
		}
		
		List<BasRegion>  arrlist = sw.FindAuthorityAll(paramValue.toString());
		List<Map<String, String>> arrayList = new ArrayList<Map<String, String>>();
		
	    Integer treeid = 1000000;
		for (int i = 0; i < arrlist.size(); i++) {
			Map m = new HashMap();
			Integer parentid = treeid + arrlist.get(i).getId();
			m.put("id", parentid);
			m.put("text", arrlist.get(i).getName() );
			
			ArrayList<Map<String, String>> al = new ArrayList<>();			
			Iterator iterator = arrlist.get(i).getBasRegionandcrosses().iterator();//先迭代出来   
         
			while (iterator.hasNext()) {// 遍历
				BasRegionandcross dtl = (BasRegionandcross) iterator.next();
				if (dtl.getId().getBasCross() != null) {
					if (dtl.getId().getBasCross().getIsactive().equals("1")) {
						BasCross cross = dtl.getId().getBasCross();
						//Iterator iteratorsignal =  cross.getCrosssignal().iterator(); 
						Signal signal = cross.getSignal();
						Map m2 = new HashMap();					
						m2.put("id", signal.getSigid()+":"+cross.getCrossid());	
						String leaftext= cross.getName()==null?"":cross.getName();
						leaftext+= "--";
						leaftext+=  signal.getIp()==null?"":signal.getIp()+"";
						m2.put("text", leaftext);
						m2.put("ip", signal.getIp()==null?"":signal.getIp());
						m2.put("sidid", signal.getSigid());
						al.add(m2);
					}
				}
			}
			m.put("children", al);
			arrayList.add(m);
		}
		
//		resultArray = JSONArray.fromObject(arrayList);
//		System.out.println(resultArray.toString());
//		setResultArray(resultArray); 
	      
		return "jsonloadtree";
	}
	
	public Map<String, Object> getCrossMapByRegionId(int id) throws Exception{
		basRegion = sw.FindById(id);
		Map<String, Object> map = new HashMap<>();
		Iterator<BasRegionandcross> iterator = basRegion.getBasRegionandcrosses().iterator();
		while(iterator.hasNext()) {
			BasRegionandcross dtl = (BasRegionandcross) iterator.next();
			if(dtl.getId().getBasCross().getIsactive().equals("1")) {
				BasCross cross = dtl.getId().getBasCross();
				map.put(String.valueOf(cross.getCrossid()), cross.getName());
			}
		}
		return map;
	}
	
	public boolean getCrossInRegion(int regionid, int crossid) throws Exception{
		Map<String, Object> regionmap = getCrossMapByRegionId(regionid);
		if(regionmap.size()==0) return false;
		if(regionmap.containsKey(String.valueOf(crossid))) return true;
		return false;
	}
	
	@SuppressWarnings("unchecked")
	protected void LoadBusinessInAction() throws Exception {
//		String id = GetParameter("id");
//		if(id!=null)
//		basRegion=sw.FindById(Integer.parseInt(id));
//	    Map map = new HashMap();
//	    map.put("regionname", basRegion.getName());
//		Iterator iterator = basRegion.getBasRegionandcrosses().iterator();//先迭代出来   
//		ArrayList<Map<String, String>> a2 = new ArrayList<>();
//		while (iterator.hasNext()) {// 遍历  
//			BasRegionandcross dtl = (BasRegionandcross) iterator.next();
//			if (dtl.getId().getBasCross() != null) {
//				if (dtl.getId().getBasCross().getIsactive().equals("1")) {
//					BasCross cross = dtl.getId().getBasCross();
//					Map m2 = new HashMap();					
//					m2.put("crossid", cross.getCrossid());
//					m2.put("name", cross.getName());
//					m2.put("latitude", cross.getLatitude());
//					m2.put("longtitude", cross.getLongtitude());
//					m2.put("shap", cross.getShape());
//					a2.add(m2);
//				}
//			}
//		}
//		map.put("total", a2.size());
//		map.put("rows", a2);
//		resultObj = JSONObject.fromObject(map);
//		System.out.println(resultObj.toString());
//		setResultObj(resultObj);  
	}
	
	@SuppressWarnings("unchecked")
	public List<Object[]> GetList() throws Exception {
		String sql = "select id,name,remark from BAS_REGION where isactive = '1' ";
		List<Object[]> arrlist = new CommonService().execSQLQuery(sql, null);
		return arrlist;
	}
	
//	@SuppressWarnings("unchecked")
//	@Override
//	protected void LoadJsonListInAction() throws Exception {
//		List<Object[]> arrlist = GetList();
//		ArrayList<Map<String, String>> al = new ArrayList<>();
//		Map map = new HashMap();
//		
//		for (int i = 0; i < arrlist.size(); i++) {
//			Map m = new HashMap();
//			Object[] obj = arrlist.get(i);
//			m.put("id", String.valueOf(obj[0]));
//			m.put("name", String.valueOf(obj[1]));
//			m.put("remark",obj[2]==null ? "" : String.valueOf(obj[2]));
//			al.add(m);
//		}
//		map.put("total", arrlist.size());
//		map.put("rows", al);
//
////		resultObj = JSONObject.fromObject(map);
////		System.out.println(resultObj.toString());
////		setResultObj(resultObj);
//	}
	
	@SuppressWarnings("unchecked")
	public String findRegionNameByIndex(int index) throws Exception{
		List<BasRegion>  arrlist = sw.FindAll();
		if(index < arrlist.size()) {
			return arrlist.get(index).getName();
		}else {
			return "";
		}
	}
	
	@SuppressWarnings("unchecked")
	public String findRegionForCombox() throws Exception {
		List<BasRegion>  arrlist = sw.FindAll();
		ArrayList<Map<String, String>> al = new ArrayList<>();
		for (int i = 0; i < arrlist.size(); i++) {
			Map m = new HashMap();
			m.put("id", arrlist.get(i).getId());
			m.put("name", arrlist.get(i).getName());
			m.put("remark", arrlist.get(i).getRemark()==null?"":arrlist.get(i).getRemark());
			al.add(m);
		}
		return "";
//		resultArray = JSONArray.fromObject(al);
//		System.out.println(resultArray.toString());
//		setResultArray(resultArray);
//		return JSONARRAYSINESSMESSAGE;
	}
	
	@SuppressWarnings("unchecked")
	public String ModelList() throws Exception {     
		int actorID = basRegion.getId();
		ArrayList<BasRegion> arrlistCked = sw.GetListByActorID(actorID);
		List<BasRegion> arrlist = sw.FindAll();
		ArrayList<Map<String, String>> arrayList = new ArrayList<>();
		for (int i = 0; i < arrlist.size(); i++) {
			Map m = new HashMap();
			m.put("id", String.valueOf(arrlist.get(i).getId()));
			m.put("text", String.valueOf(arrlist.get(i).getName()));
			if (arrlistCked != null) {
				for (int j = 0; j < arrlistCked.size(); j++) {
					if (arrlist.get(i).getId().equals(
							arrlistCked.get(j).getId())) {
						m.put("checked", "true");
					}
				}
			}
			arrayList.add(m);
		}
	     
//		resultArray = JSONArray.fromObject(arrayList);
//		System.out.println(resultArray.toString());
//		setResultArray(resultArray);
		return "success";
	}
	
	@SuppressWarnings("unchecked")
	public String IsUnique() throws Exception {
		//Integer id = Integer.valueOf(GetParameter("id").toString());
//		String sql = "select * from BAS_region where ID <>? and name=? and isactive = '1' ";
//		List<Object> params = new ArrayList<>();
//		params.add(id);
//		params.add(basRegion.getName());
//
//		String unique = new CommonService().isunique(sql, params) == true ? "1" : "0";
//		Map map = new HashMap();
//		map.put("unique", unique);
//
//		resultObj = JSONObject.fromObject(map);
//		setResultObj(resultObj);
		return "ok";
	}
}
