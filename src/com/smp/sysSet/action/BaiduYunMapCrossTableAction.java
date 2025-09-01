package com.smp.sysSet.action;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.opensymphony.xwork2.ModelDriven;
import com.smp.sysSet.domain.BaiduyunmapCrosstable;
import com.smp.sysSet.serviceImpl.BaiduyunmapCrosstableService;

public class BaiduYunMapCrossTableAction implements ModelDriven<BaiduyunmapCrosstable> {
	private static final long serialVersionUID = 1L;
	private BaiduyunmapCrosstableService baiduYunService = new BaiduyunmapCrosstableService();
	private BaiduyunmapCrosstable baiduYunCross = new BaiduyunmapCrosstable();
	
	public BaiduYunMapCrossTableAction() {
		super();
	}

	public String Add(BaiduyunmapCrosstable aresult) throws Exception{
		System.out.println("BaiduYunMapCrossTableAction testAdd");
		String sd = baiduYunService.save(aresult);
		//System.out.println("testAdd entered");
		Map<String, Object> map = new HashMap<>();
		map.put("return", sd);
		map.put("result", "ok");//sd.toString()
		//resultObj = JSONObject.fromObject(map);
		//System.out.println(resultObj.toString());
		return "success";
	}
	public BaiduyunmapCrosstable getBDCrossByCrossid(int crossid) throws Exception{
		List<BaiduyunmapCrosstable>  crosslst = baiduYunService.findByCrossid(crossid);
		if(crosslst==null)System.out.println("getBDCrossByCrossid crossid="+crossid + " result size=null");
		else System.out.println("*getBDCrossByCrossid crossid="+crossid + " result size="+crosslst.size());
		if(crosslst==null) return null;
		return crosslst.get(0);
	}
	
	@Override
	public BaiduyunmapCrosstable getModel() {
		// TODO Auto-generated method stub
		return baiduYunCross;
	}
}
