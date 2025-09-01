package com.smp.sysSet.action;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.opensymphony.xwork2.ModelDriven;
import com.smp.base.BaseAction;
import com.smp.sysSet.domain.AlphaAlarmPhoneNumber;
import com.smp.sysSet.service.IAlarmTypesService;
import com.smp.sysSet.serviceImpl.AlarmTypesServiceImpl;
import com.smp.sysSet.serviceImpl.AlphaAlarmPhoneNumberService;

//extends BaseAction 
public class AlphaAlarmPhoneNumberAction implements ModelDriven<AlphaAlarmPhoneNumber> {
	private static final long serialVersionUID = 1L;
	private AlphaAlarmPhoneNumberService alphaAlarmPhoneNumberService = new AlphaAlarmPhoneNumberService();
	private AlphaAlarmPhoneNumber alarmPhoneNumber = new AlphaAlarmPhoneNumber();
	private IAlarmTypesService alarmTypesService = new AlarmTypesServiceImpl();
	
	int beginIndex = 0;
	int toIndex = 0;
	
	public AlphaAlarmPhoneNumberAction() {
		super();
	}
	
	public String testAdd() throws Exception {
		//System.out.println("AlphaAlarmPhoneNumberAction testAdd");
		AlphaAlarmPhoneNumber aresult = new AlphaAlarmPhoneNumber();
		//aresult.setResultId(1);
		aresult.setAllowCrossList("316396;");
		aresult.setAllowRegionList("315554;");
		aresult.setAllowTypeList("Power;Reboot;5U;4U;HandRemote;");
		aresult.setEnable("1");
		aresult.setNumberId(1);
		aresult.setPhoneNumber("13864423327");
		String sd = alphaAlarmPhoneNumberService.save(aresult);
		//System.out.println("testAdd entered");
		Map<String, Object> map = new HashMap<>();
		map.put("return", sd);
		map.put("result", "ok");//sd.toString()
		//resultObj = JSONObject.fromObject(map);
		//System.out.println(resultObj.toString());
		return "success";
	}
	
	public List<String> getValidPhoneNumberListByCrossIdAndType(int crossid, String alarmtype) throws Exception{
		// 第一步确认该故障类型属于支持的故障类型	
	    boolean isAlarmTypeEnabled = false;
	    try {
	        // 检查报警类型是否被启用
	        isAlarmTypeEnabled = alarmTypesService.isAlarmTypeEnabled(alarmtype);
	        if (!isAlarmTypeEnabled) {
	            System.out.println("报警类型 " + alarmtype + " 未启用或不存在，不会发送通知");
	            return new ArrayList<>();  // 返回空列表，表示没有需要通知的电话号码
	        }
	    } catch (Exception e) {
	        System.out.println("检查报警类型是否启用时发生异常: " + e.getMessage());
	        // 发生异常时继续执行，不中断流程
	    }
		// 第二步列表所有phonenumber
		// 第三步检查每个phonenumber支持的alarmtype，如果匹配则保存该号码
		List<AlphaAlarmPhoneNumber> phonelist = getPhoneNumberList();
		if(phonelist==null) return null;
		List<String> validnumbers = new ArrayList<>();
		for(int i=0;i<phonelist.size();i++) {
			AlphaAlarmPhoneNumber item = phonelist.get(i);
			if(item.getEnableSetting()==false)continue; 
			if(item.checkValidType(alarmtype)==false)continue; 
			if(item.checkValidCrossid(crossid)) { 
				validnumbers.add(item.getPhoneNumber());
			}else {
				BasRegionAction basregion = new BasRegionAction();
				if(item.getAllowRegionList()==null) continue;
				String[] regions = item.getAllowRegionList().split("[;,]");
				for(int j=0;j<regions.length;j++) {
					int regionid = Integer.valueOf(regions[j]);
					if(basregion.getCrossInRegion(regionid, crossid)) { 
						validnumbers.add(item.getPhoneNumber());
						break;
					}
				}
			}
		}
		return validnumbers;
	}
	
	protected List<AlphaAlarmPhoneNumber> getPhoneNumberList() throws Exception{
		List<AlphaAlarmPhoneNumber> resultlist=null;
		try {
			int beginindex = 1;//this.beginIndex;
			int toindex = 50;//this.toIndex;	
			resultlist = alphaAlarmPhoneNumberService.findBetween(beginindex, toindex);
		}catch(Exception e) {
			System.out.println("queryPhoneNumberList exception "+e.toString());
		}
		return resultlist;
	}
	
	public String addAnalysisResult() throws Exception{
//		System.out.println("this.beginDate"+this.beginDate);
//		System.out.println("this.endDate="+this.endDate);
//		System.out.println("this.guardlineId="+this.guardlineId);
//		System.out.println("this.stopNums="+this.stopNums);
//		//System.out.println("this.resultInfo="+this.resultInfo);
//		//System.out.println("this.resultInfo2="+this.resultInfo2);
//		System.out.println("this.abcInfo="+this.abcInfo);
		
		AlphaAlarmPhoneNumber aresult = new AlphaAlarmPhoneNumber();
		//aresult.setResultId(1);
		aresult.setAllowCrossList("");
		aresult.setAllowRegionList("");
		aresult.setAllowTypeList("");
		aresult.setEnable("");
		aresult.setNumberId(0);
		aresult.setPhoneNumber("");
		String sd = alphaAlarmPhoneNumberService.save(aresult);
				
		Map<String, Object> map = new HashMap<>();
		map.put("result", "ok");//
		map.put("resultOrg", sd.toString());
		//resultObj = JSONObject.fromObject(map);
		return "success";
	}
	
	public String queryPhoneNumberList() throws Exception{
//		System.out.println("this.fromDate"+this.fromdate);
//		System.out.println("this.toDate="+this.todate);

		List<AlphaAlarmPhoneNumber> resultlist=null;
		try {//System.out.println("findBetween");
			int beginindex = this.beginIndex;
			int toindex = this.toIndex;	
			resultlist = alphaAlarmPhoneNumberService.findBetween(beginindex, toindex);
		}catch(Exception e) {
			System.out.println("queryPhoneNumberList exception "+e.toString());
		}
		Map<String, Object> map = new HashMap<>();
		ArrayList<Object> temp = new ArrayList<>();
		if(resultlist == null) {
			map.put("result", "");
			map.put("rows", "[]");
		}else {
			try {
				map.put("result", "ok");//
				
				for(int i=0;i<resultlist.size();i++) {
					AlphaAlarmPhoneNumber data = (AlphaAlarmPhoneNumber)resultlist.get(i);
					Map<String, Object> item = new HashMap<>();
					item.put("NumberId", data.getNumberId());
					item.put("Enable", data.getEnable());
					item.put("PhoneNumber", data.getPhoneNumber());
					item.put("CrossList", data.getAllowCrossList());
					item.put("RegionList", data.getAllowRegionList());
					item.put("TypeList", data.getAllowTypeList());
					temp.add(item);
				}
				map.put("rows", temp);
			}catch(Exception e) {
				System.out.println("result exception "+e.toString());
			}
		}
		//resultObj = JSONObject.fromObject(map);
		return "success";
	}
	
	@Override
	public AlphaAlarmPhoneNumber getModel() {
		// TODO Auto-generated method stub
		return this.alarmPhoneNumber;
	}
}
