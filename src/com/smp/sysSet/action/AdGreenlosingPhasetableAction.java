package com.smp.sysSet.action;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import com.smp.sysSet.domain.AdGreenlosingPhasetable;
import com.smp.sysSet.serviceImpl.AdGreenlosingPhasetableService;

public class AdGreenlosingPhasetableAction {
	private static final long serialVersionUID = 1L;
	//private static Object _sync = new Object();
	private AdGreenlosingPhasetableService greenLosingChannelService = new AdGreenlosingPhasetableService();
	private AdGreenlosingPhasetable greenLosingChannelTable = new AdGreenlosingPhasetable();
	private List<AdGreenlosingPhasetable> greenLosingArray = new ArrayList<>();
	
	public AdGreenlosingPhasetableAction() {
		
	}
	
	public void AddGreenLosingItem(int crossid, int ctrlmode, int schemeid, String phases) throws Exception {
		AdGreenlosingPhasetable aresult = new AdGreenlosingPhasetable();
		//aresult.setResultId(1);
		aresult.setCrossid(crossid);
		aresult.setCtrlmode(ctrlmode);
		aresult.setPhases(phases);
		aresult.setExtendid((long)0);
		aresult.setRecordtime(new Date());
		aresult.setSchemeid(schemeid);

		String sd = greenLosingChannelService.save(aresult);
		//System.out.println("testAdd entered");
//		Map map = new HashMap();
//		map.put("result", "ok");//sd.toString()
//		//resultObj = JSONObject.fromObject(map);
//		return "success";
	}
}
