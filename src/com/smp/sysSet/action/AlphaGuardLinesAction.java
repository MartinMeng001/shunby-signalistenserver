package com.smp.sysSet.action;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import com.alibaba.fastjson.JSONObject;
import com.opensymphony.xwork2.ModelDriven;
import com.smp.sysSet.domain.AlphaGuardLines;
import com.smp.sysSet.serviceImpl.AlphaGuardLinesService;
import com.smp.sysSet.serviceImpl.CommonService;

public class AlphaGuardLinesAction implements ModelDriven<AlphaGuardLines> {
	private static final long serialVersionUID = 1L;
	private HttpServletRequest request;
	private AlphaGuardLinesService alphaGuardLinesService = new AlphaGuardLinesService();
	private AlphaGuardLines alphaGuardLines = new AlphaGuardLines();
	
	// 
	public String addGuardLine() throws Exception{
//		JSONObject dataobj = JSONObject.fromObject(getJsonObjects());
//		String guardlinename = dataobj.getString("GuardLineName");
//		String guardlinetime = dataobj.getString("GuardLineTime");
//		String operator = dataobj.getString("Operator");
//		String result = dataobj.getString("Result");
//		long seqid = maxGuardLinesSeqId();
//		Date guardlineDate = String2Date(guardlinetime);
//		if(guardlineDate==null) {
//			Map<String, Object> map = CanNotAdd("wrong time");
//			resultObj = JSONObject.fromObject(map);
//		}else {
//			AlphaGuardLines item = new AlphaGuardLines(0, guardlinename, guardlineDate, operator==null?"":operator, result==null?"":result, seqid);
//			String info = alphaGuardLinesService.save(item);
//			Map<String, Object> map = ResultInfo(info, seqid);
//			resultObj = JSONObject.fromObject(map);
//		}
		
		return "success";
	}
	public String updateGuardLine() throws Exception{
//		JSONObject dataobj = JSONObject.fromObject(getJsonObjects());
//		long id = dataobj.getLong("ID");
//		String guardlinename = dataobj.getString("GuardLineName");
//		String guardlinetime = dataobj.getString("GuardLineTime");
//		String operator = dataobj.getString("Operator");
//		String result = dataobj.getString("Result");
//		long seqid = dataobj.getLong("SeqID");
//		if(seqid==0) seqid = maxGuardLinesSeqId();
//		Date guardlineDate = String2Date(guardlinetime);
//		if(guardlineDate==null) {
//			Map<String, Object> map = CanNotAdd("wrong time");
//			resultObj = JSONObject.fromObject(map);
//		}else {
//			AlphaGuardLines item = new AlphaGuardLines(id, guardlinename, guardlineDate, operator==null?"":operator, result==null?"":result, seqid);
//			String info = alphaGuardLinesService.Update(item);
//			Map<String, Object> map = ResultInfo(info, seqid);
//			resultObj = JSONObject.fromObject(map);
//		}
		
		return "success";
	}
	public String deleteGuardLine() throws Exception{
//		JSONObject dataobj = JSONObject.fromObject(getJsonObjects());
//		long id = dataobj.getLong("ID");
//		{
//			String info = alphaGuardLinesService.delete((int)id);
//			Map<String, Object> map = ResultInfo(info, 0);
//			resultObj = JSONObject.fromObject(map);
//		}
		
		return "success";
	}

	public JSONObject queryGuardLinesByTime(String guardlineBegintime, String guardlineEndtime){
		
		List<AlphaGuardLines> resultlist=null;
		try {//System.out.println("findBetween");
			Date begindate = String2Date(guardlineBegintime);
			Date enddate = String2Date(guardlineEndtime);	
			AlphaGuardLinesLogAction guardlinelog = new AlphaGuardLinesLogAction();
//			if(begindate==null) {
//				Map<String, Object> map = CanNotAdd("wrong begintime");
//				resultObj = JSONObject.fromObject(map);
//			}else if(enddate==null) {
//				Map<String, Object> map = CanNotAdd("wrong endtime");
//				resultObj = JSONObject.fromObject(map);
//			}else 
			{
				if(begindate!=null && enddate!=null) {
					resultlist = alphaGuardLinesService.findBetween(begindate, enddate);
				}else {
					resultlist = alphaGuardLinesService.findAll();
				}
				Map<String, Object> map = new HashMap<>();
				ArrayList<Object> temp = new ArrayList<>();
				if(resultlist == null) {
					map.put("success", "");
					map.put("rows", "[]");
				}else {
					try {
						//System.out.println(resultlist);
						map.put("success", "ok");//		
						DateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss"); 
						for(int i=0;i<resultlist.size();i++) {
							AlphaGuardLines data = (AlphaGuardLines)resultlist.get(i);
							Map<String, Object> item = new HashMap<>();
							item.put("id", data.getId());//System.out.println("data.getId()="+data.getId());
							item.put("SeqID", data.getGuardLineSeqId());
							item.put("GuardLineName", data.getGuardLineName());	//System.out.println("data.getGuardLineName()="+data.getGuardLineName());						
							String t1 = df.format(data.getGuardLineTime());
							item.put("GuardLineTime", t1);//System.out.println("data.GuardLineTime()="+t1);	
							item.put("Operator", data.getOperator()==null?"":data.getOperator());//System.out.println("data.getOperator()="+data.getOperator());	
							item.put("Result", data.getResult()==null?"":data.getResult());//System.out.println("data.getResult()="+data.getResult());	
							//item.put("guardlineseqid", data.getGuardLineSeqId());System.out.println("data.getGuardLineSeqId()="+data.getGuardLineSeqId());
							item.put("count", guardlinelog.getRecordsNumbers(data.getId()));
							temp.add(item);
						}
						map.put("rows", temp);
						JSONObject ret = new JSONObject();
						ret.putAll(map);
						return ret;
					}catch(Exception e) {
						System.out.println("queryGuardLinesByTime exception "+e.toString());
					}
				}
			}
		}catch(Exception e) {
			System.out.println("queryGuardLinesByTime exception "+e.toString());
		}
		return null;
	}
public JSONObject queryGuardLinesByTimeWithRegionCrosses(String guardlineBegintime, String guardlineEndtime, HashSet<Integer> allcrosses){
		
		List<AlphaGuardLines> resultlist=null;
		try {//System.out.println("findBetween");
			Date begindate = String2Date(guardlineBegintime);
			Date enddate = String2Date(guardlineEndtime);	
			AlphaGuardLinesLogAction guardlinelog = new AlphaGuardLinesLogAction();
//			if(begindate==null) {
//				Map<String, Object> map = CanNotAdd("wrong begintime");
//				resultObj = JSONObject.fromObject(map);
//			}else if(enddate==null) {
//				Map<String, Object> map = CanNotAdd("wrong endtime");
//				resultObj = JSONObject.fromObject(map);
//			}else 
			//System.out.println("AllCrosses:"+allcrosses);
			{
				if(begindate!=null && enddate!=null) {
					resultlist = alphaGuardLinesService.findBetween(begindate, enddate);
				}else {
					resultlist = alphaGuardLinesService.findAll();
				}
				Map<String, Object> map = new HashMap<>();
				ArrayList<Object> temp = new ArrayList<>();
				if(resultlist == null) {
					map.put("success", "");
					map.put("rows", "[]");
				}else {
					try {
						//System.out.println(resultlist);
						map.put("success", "ok");//		
						AlphaGuardLineCrossesAction guardlineCrossesAction = new AlphaGuardLineCrossesAction();
						DateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss"); 
						for(int i=0;i<resultlist.size();i++) {
							AlphaGuardLines data = (AlphaGuardLines)resultlist.get(i);
							if(guardlineCrossesAction.checkGuardLineInRegion((int)data.getGuardLineSeqId(), allcrosses)) {
								Map<String, Object> item = new HashMap<>();
								item.put("id", data.getId());//System.out.println("data.getId()="+data.getId());
								item.put("SeqID", data.getGuardLineSeqId());
								item.put("GuardLineName", data.getGuardLineName());	//System.out.println("data.getGuardLineName()="+data.getGuardLineName());						
								String t1 = df.format(data.getGuardLineTime());
								item.put("GuardLineTime", t1);//System.out.println("data.GuardLineTime()="+t1);	
								item.put("Operator", data.getOperator()==null?"":data.getOperator());//System.out.println("data.getOperator()="+data.getOperator());	
								item.put("Result", data.getResult()==null?"":data.getResult());//System.out.println("data.getResult()="+data.getResult());	
								//item.put("guardlineseqid", data.getGuardLineSeqId());System.out.println("data.getGuardLineSeqId()="+data.getGuardLineSeqId());
								item.put("count", guardlinelog.getRecordsNumbers(data.getId()));
								temp.add(item);
							}
						}
						map.put("rows", temp);
						JSONObject ret = new JSONObject();
						ret.putAll(map);
						return ret;
					}catch(Exception e) {
						System.out.println("queryGuardLinesByTime exception "+e.toString());
					}
				}
			}
		}catch(Exception e) {
			System.out.println("queryGuardLinesByTime exception "+e.toString());
		}
		return null;
	}
	public String queryGuardLinesByTime() throws Exception{
//		JSONObject dataobj = JSONObject.fromObject(getJsonObjects());
//		String guardlineBegintime = dataobj.getString("GuardLineBeginTime");
//		String guardlineEndtime = dataobj.getString("GuardLineEndTime");
//		
//		List<AlphaGuardLines> resultlist=null;
//		try {//System.out.println("findBetween");
//			Date begindate = String2Date(guardlineBegintime);
//			Date enddate = String2Date(guardlineEndtime);	
//			AlphaGuardLinesLogAction guardlinelog = new AlphaGuardLinesLogAction();
////			if(begindate==null) {
////				Map<String, Object> map = CanNotAdd("wrong begintime");
////				resultObj = JSONObject.fromObject(map);
////			}else if(enddate==null) {
////				Map<String, Object> map = CanNotAdd("wrong endtime");
////				resultObj = JSONObject.fromObject(map);
////			}else 
//			{
//				if(begindate!=null && enddate!=null) {
//					resultlist = alphaGuardLinesService.findBetween(begindate, enddate);
//				}else {
//					resultlist = alphaGuardLinesService.findAll();
//				}
//				Map<String, Object> map = new HashMap<>();
//				ArrayList<Object> temp = new ArrayList<>();
//				if(resultlist == null) {
//					map.put("success", "");
//					map.put("rows", "[]");
//				}else {
//					try {
//						//System.out.println(resultlist);
//						map.put("success", "ok");//		
//						DateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss"); 
//						for(int i=0;i<resultlist.size();i++) {
//							AlphaGuardLines data = (AlphaGuardLines)resultlist.get(i);
//							Map<String, Object> item = new HashMap<>();
//							item.put("id", data.getId());//System.out.println("data.getId()="+data.getId());
//							item.put("SeqID", data.getGuardLineSeqId());
//							item.put("GuardLineName", data.getGuardLineName());	//System.out.println("data.getGuardLineName()="+data.getGuardLineName());						
//							String t1 = df.format(data.getGuardLineTime());
//							item.put("GuardLineTime", t1);//System.out.println("data.GuardLineTime()="+t1);	
//							item.put("Operator", data.getOperator()==null?"":data.getOperator());//System.out.println("data.getOperator()="+data.getOperator());	
//							item.put("Result", data.getResult()==null?"":data.getResult());//System.out.println("data.getResult()="+data.getResult());	
//							//item.put("guardlineseqid", data.getGuardLineSeqId());System.out.println("data.getGuardLineSeqId()="+data.getGuardLineSeqId());
//							item.put("count", guardlinelog.getRecordsNumbers(data.getId()));
//							temp.add(item);
//						}
//						map.put("rows", temp);
//					}catch(Exception e) {
//						System.out.println("queryGuardLinesByTime exception "+e.toString());
//					}
//				}
//				resultObj = JSONObject.fromObject(map);
//			}
//		}catch(Exception e) {
//			System.out.println("queryGuardLinesByTime exception "+e.toString());
//		}
		return "success";
	}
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
	protected int maxGuardLinesSeqId() {
		try {
			String sql = "select max(guardlineseqid) from ALPHA_DATA_GUARDLINES";
			List<Object> arrlist = new CommonService().execSQLQuery(sql, null);
			System.out.println("maxGuardLinesSeqId size="+arrlist.size());
			System.out.println(arrlist);
			if(arrlist.size()>0) {
				return Integer.parseInt(String.valueOf(arrlist.get(0)))+1;
				//return (int)arrlist.get(0)+1;
			}
		}catch(Exception e) {
			System.out.println("maxGuardLinesSeqId"+e.toString());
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
	public AlphaGuardLines getModel() {
		// TODO Auto-generated method stub
		return this.alphaGuardLines;
	}
}
