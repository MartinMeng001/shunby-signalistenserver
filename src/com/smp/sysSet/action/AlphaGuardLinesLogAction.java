package com.smp.sysSet.action;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import com.alibaba.fastjson.JSONObject;
import com.opensymphony.xwork2.ModelDriven;
import com.smp.base.BaseAction;
import com.smp.sysSet.domain.AlphaGuardLinesLog;
import com.smp.sysSet.serviceImpl.AlphaGuardLinesLogService;

public class AlphaGuardLinesLogAction extends BaseAction implements ModelDriven<AlphaGuardLinesLog> {
	private static final long serialVersionUID = 1L;
	private HttpServletRequest request;
	private AlphaGuardLinesLogService alphaGuardLinesLogService = new AlphaGuardLinesLogService();
	private AlphaGuardLinesLog alphaGuardLinesLog = new AlphaGuardLinesLog();
	@Override
	public AlphaGuardLinesLog getModel() {
		// TODO Auto-generated method stub
		return this.alphaGuardLinesLog;
	}
	public void addGuardLineLog(AlphaGuardLinesLog guardlinelog) throws Exception{
		alphaGuardLinesLogService.save(guardlinelog);
	}
	public int getRecordsNumbers(long guardlineid) throws Exception{
		List<AlphaGuardLinesLog> resultlist=null;
		try {
			resultlist = alphaGuardLinesLogService.findByGuardLineId(guardlineid);
			if(resultlist==null) return 0;
			return resultlist.size();
		}catch(Exception e) {
			
		}
		return 0;
	}
	public String recordGuardLineLog() throws Exception{
		JSONObject dataobj = JSONObject.parseObject(getJsonObjects());
		AlphaGuardLinesLog guardlinelog = new AlphaGuardLinesLog();
		guardlinelog.setGuardLineId(dataobj.getLong("GuardLineID"));
		guardlinelog.setGuardLineName(dataobj.getString("GuardLineName"));
		guardlinelog.setGuardLineSeries(dataobj.getString("GuardLineSeries"));
		guardlinelog.setGuardLineTime(new Date());
		guardlinelog.setOperator(dataobj.getString("Operator"));
		guardlinelog.setResult(dataobj.getString("Result"));
		guardlinelog.setId(0);
		String info = alphaGuardLinesLogService.save(guardlinelog);
		Map<String, Object> map = ResultInfo(info, 0);
		resultObj = new JSONObject(map);
		return "success";
	}
	public String deleteGuardLineLog() throws Exception{
		JSONObject dataobj = JSONObject.parseObject(getJsonObjects());
		long id = dataobj.getLong("ID");
		String info = alphaGuardLinesLogService.delete((int)id);
		Map<String, Object> map = ResultInfo(info, 0);
		resultObj = new JSONObject(map);
		return "success";
	}
	public String queryAllGuardLinesLog() throws Exception{
		List<AlphaGuardLinesLog> resultlist=null;
		try {
			System.out.println("queryAllGuardLinesLog enter");
			resultlist = alphaGuardLinesLogService.findAll();
			DataList2ResultObj(resultlist);
		}catch(Exception e) {
			System.out.println("queryAllGuardLinesLog Exception "+e.toString());
		}
		return "success";
	}
	public String queryGuardLinesLogByTime() throws Exception{
		JSONObject dataobj = JSONObject.parseObject(getJsonObjects());
		String guardlineBegintime = dataobj.getString("GuardLineBeginTime");
		String guardlineEndtime = dataobj.getString("GuardLineEndTime");
		List<AlphaGuardLinesLog> resultlist=null;
		try {
			Date begindate = String2Date(guardlineBegintime);
			Date enddate = String2Date(guardlineEndtime);
			if(begindate!=null && enddate!=null)
				resultlist = alphaGuardLinesLogService.findBetween(begindate, enddate);
			DataList2ResultObj(resultlist);
		}catch(Exception e) {
			
		}
		return "success";
	}
	public String queryGuardLinesLogByGuardLineId() throws Exception{
		JSONObject dataobj = JSONObject.parseObject(getJsonObjects());
		long guardlineid = dataobj.getLong("GuardLineID");
		List<AlphaGuardLinesLog> resultlist=null;
		try {
			resultlist = alphaGuardLinesLogService.findByGuardLineId(guardlineid);
			DataList2ResultObj(resultlist);
		}catch(Exception e) {
			
		}
		return "success";
	}
	public String queryGuardLinesLogByGuardLineName() throws Exception{
		JSONObject dataobj = JSONObject.parseObject(getJsonObjects());
		String guardlinename = dataobj.getString("GuardLineName");
		List<AlphaGuardLinesLog> resultlist=null;
		try {
			resultlist = alphaGuardLinesLogService.findByGuardLineName(guardlinename);
			DataList2ResultObj(resultlist);
		}catch(Exception e) {
			
		}
		return "success";
	}
	protected void DataList2ResultObj(List<AlphaGuardLinesLog> resultlist) throws Exception{
		try {
			//AlphaGuardLinesLogAction guardlinelog = new AlphaGuardLinesLogAction();
			Map<String, Object> map = new HashMap<>();
			if(resultlist==null) {
				map.put("success", "");
				map.put("rows", "[]");
			}else {
				DateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss"); 
				ArrayList<Object> temp = new ArrayList<>();
				map.put("success", "ok");
				map.put("count", resultlist.size());
				for(int i=0;i<resultlist.size();i++) {
					if(i>1000) break;
					AlphaGuardLinesLog data = (AlphaGuardLinesLog)resultlist.get(i);
					Map<String, Object> item = new HashMap<>();
					item.put("id", data.getId());
					item.put("guardLineId", data.getGuardLineId()); System.out.println("guardLineId");
					item.put("guardLineName", data.getGuardLineName());System.out.println("guardLineName");
					String t1 = df.format(data.getGuardLineTime());
					item.put("guardLineTime", t1);System.out.println("guardLineTime");
					item.put("guardLineSeries", data.getGuardLineSeries());System.out.println("guardLineSeries");
					item.put("operator", data.getOperator());System.out.println("operator");
					item.put("result", data.getResult());System.out.println("result");
					//item.put("count", guardlinelog.getRecordsNumbers(data.getGuardLineId()));
					temp.add(item);
				}
				map.put("rows", temp);
			}
			resultObj = new JSONObject(map);
		}catch(Exception e) {
			
		}
	}
	protected Map<String, Object> ResultInfo(String info, long seqid){
		Map<String, Object> map = new HashMap<>();
		map.put("success", "ok");
		map.put("info", info);
		return map;
	}
	protected Date String2Date(String timedata) {
		try {
			DateFormat df1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss"); 
			return df1.parse(timedata);
		}catch(Exception e) {
			
		}
		return null;
	}
}
