package com.smp.sysSet.action;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.alibaba.fastjson.JSONObject;
import com.opensymphony.xwork2.ModelDriven;
import com.smp.base.BaseAction;
import com.smp.sysSet.domain.AlphaAnalysisResult;
import com.smp.sysSet.serviceImpl.AlphaAnalysisResultService;

public class AlphaAnalysisResultAction extends BaseAction implements ModelDriven<AlphaAnalysisResult> {
	private static final long serialVersionUID = 1L;
	private AlphaAnalysisResultService alphaAnalysisResultService = new AlphaAnalysisResultService();
	private AlphaAnalysisResult analysisResult = new AlphaAnalysisResult();
	
	// query params
	private String fromdate;
	private String todate;
	// inser params
	private String beginDate;
	private String endDate;
	private String resultInfo;	// can't get data
	private String resultInfo2;	// can't get data
	private String abcInfo;
	
	private int	   guardlineId;
	private int    stopNums;	
	
	public String getAbcInfo() {
		return abcInfo;
	}

	public void setAbcInfo(String abcInfo) {
		this.abcInfo = abcInfo;
	}	
	
	public String getResultInfo2() {
		return resultInfo2;
	}

	public void setResultInfo2(String resultInfo2) {
		this.resultInfo2 = resultInfo2;
	}

	public String getFromdate() {
		return fromdate;
	}

	public void setFromdate(String fromdate) {
		this.fromdate = fromdate;
	}

	public String getTodate() {
		return todate;
	}

	public void setTodate(String todate) {
		this.todate = todate;
	}

	public String getBeginDate() {
		return beginDate;
	}

	public void setBeginDate(String beginDate) {
		this.beginDate = beginDate;
	}

	public String getEndDate() {
		return endDate;
	}

	public void setEndDate(String endDate) {
		this.endDate = endDate;
	}

	public int getGuardlineId() {
		return guardlineId;
	}

	public void setGuardlineId(int guardlineId) {
		this.guardlineId = guardlineId;
	}

	public int getStopNums() {
		return stopNums;
	}

	public void setStopNums(int stopNums) {
		this.stopNums = stopNums;
	}

	public String getResultInfo() {
		return resultInfo;
	}

	public void setResultInfo(String resultInfo) {
		this.resultInfo = resultInfo;
	}

	public String testAdd() throws Exception {
		AlphaAnalysisResult aresult = new AlphaAnalysisResult();
		//aresult.setResultId(1);
		aresult.setStartTime(new Date());
		aresult.setEndTime(new Date());
		aresult.setGuardLineId(1);
		aresult.setStopNums(0);
		aresult.setResultInfo("passed");
		String sd = alphaAnalysisResultService.save(aresult);
		//System.out.println("testAdd entered");
		Map map = new HashMap();
		map.put("result", "ok");//sd.toString()
		resultObj = new JSONObject(map);
		return "success";
	}
	
	public String addAnalysisResult() throws Exception{
//		System.out.println("this.beginDate"+this.beginDate);
//		System.out.println("this.endDate="+this.endDate);
//		System.out.println("this.guardlineId="+this.guardlineId);
//		System.out.println("this.stopNums="+this.stopNums);
		//System.out.println("this.resultInfo="+this.resultInfo);
		//System.out.println("this.resultInfo2="+this.resultInfo2);
		//System.out.println("this.abcInfo="+this.abcInfo);
		
		DateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss"); 
		Date begindate = df.parse(this.beginDate);
		Date enddate = df.parse(this.endDate);
				
		AlphaAnalysisResult aresult = new AlphaAnalysisResult();
		//aresult.setResultId(1);
		aresult.setStartTime(begindate);
		aresult.setEndTime(enddate);
		aresult.setGuardLineId(this.guardlineId);
		aresult.setStopNums(this.stopNums);
		aresult.setResultInfo(this.abcInfo);
		String sd = alphaAnalysisResultService.save(aresult);
				
		Map map = new HashMap();
		map.put("result", "ok");//
		map.put("resultOrg", sd.toString());
		resultObj = new JSONObject(map);
		return "success";
	}
	
	public String queryAnalysisResult() throws Exception{
		System.out.println("this.fromDate"+this.fromdate);
		System.out.println("this.toDate="+this.todate);

		List<AlphaAnalysisResult> resultlist=null;
		try {
			DateFormat df1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss"); 
			Date begindate = df1.parse(this.fromdate);
			Date enddate = df1.parse(this.todate);	
			resultlist = alphaAnalysisResultService.findBetween(begindate, enddate);
		}catch(Exception e) {
			System.out.println("queryAnalysisResult exception "+e.toString());
		}
		Map map = new HashMap();
		ArrayList<Object> temp = new ArrayList();
		if(resultlist == null) {
			map.put("result", "");
			map.put("rows", "[]");
		}else {
			try {
				map.put("result", "ok");//
				
				for(int i=0;i<resultlist.size();i++) {
					AlphaAnalysisResult data = (AlphaAnalysisResult)resultlist.get(i);
					Map<String, Object> item = new HashMap<>();
					DateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss"); resultlist.get(i);
					String t1 = df.format(data.getStartTime());resultlist.get(i);
					item.put("starttime", t1);
					String t2 = df.format(data.getEndTime());resultlist.get(i);
					item.put("endtime", t2);
					item.put("guardlineId", data.getGuardLineId());resultlist.get(i);
					item.put("stopNums", data.getStopNums());resultlist.get(i);
					item.put("resultInfo", data.getResultInfo());resultlist.get(i);
					temp.add(item);
				}
				map.put("rows", temp);
			}catch(Exception e) {
				System.out.println("result exception "+e.toString());
			}
		}
		resultObj = new JSONObject(map);
		return "success";
	}

	@Override
	public AlphaAnalysisResult getModel() {
		// TODO Auto-generated method stub
		return this.analysisResult;
	}
}
