package com.smp.sysSet.action;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.opensymphony.xwork2.ModelDriven;
import com.smp.sysSet.domain.AlphaGuardLineCrosses;
import com.smp.sysSet.serviceImpl.AlphaGuardLineCrossesService;
import com.smp.sysSet.serviceImpl.CommonService;

public class AlphaGuardLineCrossesAction implements ModelDriven<AlphaGuardLineCrosses> {
	private AlphaGuardLineCrossesService alphaGuardLineCrossesService = new AlphaGuardLineCrossesService();
	private AlphaGuardLineCrosses alphaGuardLineCrosses = new AlphaGuardLineCrosses();

//	public String addGuardLineCrosses() throws Exception{
//		JSONObject dataobj = JSONObject.fromObject(getJsonObjects());
//		JSONArray array = dataobj.getJSONArray("rows");
//		long lineseq = dataobj.getLong("seqID");//System.out.println("addGuardLineCrosses delete by ID="+lineseq);
//		deleteAllItemByGuardLineSeqId(lineseq);
//		for(int i=0;i<array.size();i++) {
//			JSONObject item = array.getJSONObject(i);
//			addGuardLineCrossesItem(item);
//			//System.out.println("addGuardLineCrosses additem by ID="+lineseq);
//			//System.out.println(item);
//		}
//		Map<String, Object> map = ResultInfo("", lineseq);
//		resultObj = JSONObject.fromObject(map);
//		return "success";
//	}
//	public String updateGuardResult() {
//		try {
//			JSONObject dataobj = JSONObject.fromObject(getJsonObjects());
//			long id = dataobj.getLong("id");
//			AlphaGuardLineCrosses crossitem = alphaGuardLineCrossesService.findById(id);
//			if(crossitem==null) {
//				Map<String, Object> map = CanNotAdd("can't find item");
//				resultObj = JSONObject.fromObject(map);
//			}else {
//				String result = dataobj.getString("result")==null?"":dataobj.getString("result");
//				Date now = new Date();
//				crossitem.setResult(result);
//				crossitem.setRunningtime(now);
//				alphaGuardLineCrossesService.Update(crossitem);
//				Map<String, Object> map = ResultInfo("", crossitem.getSeq());
//				resultObj = JSONObject.fromObject(map);
//			}
//		}catch(Exception e) {
//			
//		}
//		return "success";
//	}
//	public String updateDirections() {
//		try {
//			JSONObject dataobj = JSONObject.fromObject(getJsonObjects());
//			long id = dataobj.getLong("id");
//			AlphaGuardLineCrosses crossitem = alphaGuardLineCrossesService.findById(id);
//			if(crossitem==null) {
//				Map<String, Object> map = CanNotAdd("can't find item");
//				resultObj = JSONObject.fromObject(map);
//			}else {
//				String result = dataobj.getString("guardDirection")==null?"":dataobj.getString("guardDirection");
//				crossitem.setGuardDirections(result);
//				alphaGuardLineCrossesService.Update(crossitem);
//				Map<String, Object> map = ResultInfo("", crossitem.getSeq());
//				resultObj = JSONObject.fromObject(map);
//			}
//		}catch(Exception e) {
//			
//		}
//		return "success";
//	}
//	protected Date String2Date(String timedata) {
//		try {
//			DateFormat df1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss"); 
//			return df1.parse(timedata);
//		}catch(Exception e) {
//			
//		}
//		return null;
//	}
	protected String Date2String(Date timedata) {
		try {
			SimpleDateFormat df1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss"); 
			return df1.format(timedata);
		}catch(Exception e) {
			
		}
		return "";
	}
	public boolean checkGuardLineInRegion(int seqid, HashSet<Integer> allcrosses) {
		try {
			//System.out.println("checkGuardLineInRegion seqID="+seqid);
			List<AlphaGuardLineCrosses> items = alphaGuardLineCrossesService.findByGuardLineSeqId(seqid);
			if(items==null) return false;
			if(allcrosses==null) return false;
			for(int i=0;i<items.size();i++) {
				AlphaGuardLineCrosses item = items.get(i);
				if(allcrosses.contains((int)item.getCrossid())==false) {
					System.out.println("Invalid Crossid:"+item.getCrossid()+" return false");
					return false;
				}
			}
			return true;
		}catch(Exception e) {
			e.printStackTrace();
		}
		return false;
	}
	public JSONObject findByGuardLineSeqId(int seqid) {
		try {

			System.out.println("findByGuardLineSeqId seqID="+seqid);
			List<AlphaGuardLineCrosses> items = alphaGuardLineCrossesService.findByGuardLineSeqId(seqid);
			
			//Map<String, Object> map = new HashMap<>();
			BasCrossAction cross = new BasCrossAction();
			SignalAction signal = new SignalAction();
			JSONArray temp = new JSONArray();
			if(items==null) {
				return null;
			}else {
				System.out.println("findByGuardLineSeqId items="+items.size());

				for(int i=0;i<items.size();i++) {
					AlphaGuardLineCrosses crossitem = items.get(i);
					JSONObject item = new JSONObject();
					item.put("id", crossitem.getId());
					item.put("seqID", crossitem.getGuardLineSeqId());	// 警卫路线ID
					item.put("crossid", crossitem.getCrossid());
					item.put("seq", crossitem.getSeq());				// 排序
					item.put("guardDirection", crossitem.getGuardDirections()==null?"":crossitem.getGuardDirections());
					item.put("toGuardDirection", crossitem.getToGuardDirections()==null?"":crossitem.getToGuardDirections());
					//DateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss"); 
					JSONObject obj = cross.getCrossById((int)crossitem.getCrossid());
					item.put("longtitude", obj.getDouble("longtitude"));
					item.put("latitude", obj.getDouble("latitude"));
					item.put("ip", signal.GetSignalIPByCrossid(String.valueOf(crossitem.getCrossid())));
					String t1 = Date2String(crossitem.getPlanningtime());
					String t2 = Date2String(crossitem.getRunningtime());
					item.put("planningTime", t1);
					item.put("Result", crossitem.getResult()==null?"":crossitem.getResult());
					item.put("runningTime", t2);
					//temp.add(item);
					addItemSorted(temp, item);
				}
				//map.put("rows", temp);
				JSONObject ret = new JSONObject();
				ret.put("rows", temp);
				//ret.putAll(map);
				return ret;
			}
			//resultObj = JSONObject.fromObject(map);
		}catch(Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	
	protected void addItemSorted(JSONArray array, JSONObject obj) {
		if(array.size()==0) { array.add(obj); return; }
		for(int i=0;i<array.size();i++){
			if(obj.getIntValue("seq")<array.getJSONObject(i).getIntValue("seq")){
				array.add(i, obj);
				return;
			}
		}
		array.add(obj);
	}
	public JSONObject findByGuardLineSeqId2(int seqid) {
		try {
//			JSONObject dataobj = JSONObject.fromObject(getJsonObjects());
//			long seqid = dataobj.getLong("seqID");
			System.out.println("findByGuardLineSeqId2 seqID="+seqid);
			ArrayList<Object> params = new ArrayList<>();
			params.add(seqid);
			//String sql = "select b.id, b.guardlineseqid, b.crossid, b.seq, b.planningtime, b.guarddirections, b.result, b.runningtime, a.name from bas_cross a join ALPHA_DATA_GUARDLINECROSSSEQS b on a.crossid = b.crossid where b.guardlineseqid=? order by seq asc";
			String sql = "select b.id, b.guardlineseqid, b.crossid, b.seq, b.planningtime, b.guarddirections, b.result, b.runningtime, a.name, c.guardlinename, d.sigid from ALPHA_DATA_GUARDLINECROSSSEQS b right join bas_cross a on a.crossid = b.crossid left join ALPHA_DATA_GUARDLINES c on c.guardlineseqid = b.guardlineseqid left join signal d on d.crossid = b.crossid where b.guardlineseqid=? order by seq asc";
			List<Object> arrlist = new CommonService().execSQLQuery(sql, params);
			Map<String, Object> map = new HashMap<>();
			ArrayList<Object> temp = new ArrayList<>();
			if(arrlist!=null) {
				System.out.println(arrlist);
				System.out.println("findByGuardLineSeqId2 items="+arrlist.size());
				//map.put("success", "ok");
				for (int i = 0; i < arrlist.size(); i++) {
					Object[] obj = (Object[]) arrlist.get(i);
	
					Map<String, Object> m = new HashMap<>();
					m.put("id", obj[0] == null ? "" : String.valueOf(obj[0]));
					m.put("seqID", obj[1] == null ? "" : String.valueOf(obj[1]));
					m.put("crossid", obj[2] == null ? "" : String.valueOf(obj[2]));
					m.put("seq", obj[3] == null ? "" : String.valueOf(obj[3]));
					Date t2 = (Date)obj[7];
					Date t1 = (Date)obj[4];		
					String t11 = Date2String(t1);
					String t21 = Date2String(t2);
					m.put("planningTime", t11 == null ? "" : t11);
					m.put("guardDirection", obj[5] == null ? "" : String.valueOf(obj[5]));
					m.put("Result", obj[6] == null ? "" : String.valueOf(obj[6]));
					m.put("runningTime", t21 == null ? "" : t21);
					m.put("name", obj[8] == null ? "" : String.valueOf(obj[8]));
					m.put("GuardLineName", obj[9] == null ? "" : String.valueOf(obj[9]));
					m.put("sigid", obj[10] == null ? "" : String.valueOf(obj[10]));
					temp.add(m);
				}
				map.put("rows", temp);
			}else {
				System.out.println("findByGuardLineSeqId2 items=null");
				map.put("success", "ok");
				map.put("rows", "[]");
			}

			JSONObject ret = new JSONObject();
			ret.putAll(map);

			return ret;
		}catch(Exception e) {
			
		}
		return null;
	}
	
//	protected int addGuardLineCrossesItem(JSONObject item) {
//		try {
//			long guardlineseqid = item.getLong("seqID");
//			long crossid = item.getLong("crossid");
//			long seq = item.getLong("seq");
//			String directions = item.getString("guardDirections")==null?"":item.getString("guardDirections");
//			String planningtime = item.getString("planningTime");
//			String result = item.getString("result")==null?"":item.getString("result");
//			String runningtime = item.getString("runningTime");
//			Date plantime = String2Date(planningtime);
//			Date runtime = String2Date(runningtime);
//			if(plantime==null) plantime = new Date();
//			//if(runtime==null) return 0;
//			AlphaGuardLineCrosses linecrosses = new AlphaGuardLineCrosses(0, guardlineseqid, crossid, seq, directions, plantime, result, runtime);
//			alphaGuardLineCrossesService.save(linecrosses);
//		}catch(Exception e) {
//			System.out.println("addGuardLineCrossesItem Exception="+e.toString());
//		}
//		return 1;
//	}
	protected Map<String, Object> CanNotAdd(String info){
		Map<String, Object> map = new HashMap<>();
		map.put("success", "");
		map.put("info", info);
		return map;
	}	
	protected Map<String, Object> ResultInfo(String info, long seqid){
		Map<String, Object> map = new HashMap<>();
		map.put("success", "ok");
		map.put("SeqID", seqid);
		map.put("info", info);
		return map;
	}
	protected int deleteAllItemByGuardLineSeqId(long seqid) {
		try {
			ArrayList<Object> params = new ArrayList<>();
			params.add(seqid);
			String sql = "delete from ALPHA_DATA_GUARDLINECROSSSEQS a where a.guardlineseqid=?";
			new CommonService().ExecuteSQLParams(sql, params);
		}catch(Exception e) {
			
		}
		return 0;
	}
	protected Date String2Date(String timedata) {
		try {
			DateFormat df1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss"); 
			return df1.parse(timedata);
		}catch(Exception e) {
			
		}
		return null;
	}
	@Override
	public AlphaGuardLineCrosses getModel() {
		// TODO Auto-generated method stub
		return this.alphaGuardLineCrosses;
	}
}
