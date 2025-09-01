package com.smp.sysSet.action;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import com.smp.sysSet.domain.A2GreenlosingChanbasic;
import com.smp.sysSet.domain.A2GreenlosingChanextend;
import com.smp.sysSet.domain.AdGreenlosingChanneltable;
import com.smp.sysSet.serviceImpl.A2GreenlosingChanbasicService;
import com.smp.sysSet.serviceImpl.A2GreenlosingChanextendService;
import com.smp.sysSet.serviceImpl.AdGreenlosingChanneltableService;
import com.smp.test.dbsaveSets.GreenLosingChannelInfo.GreenLosingChannelItemBasicV2;

public class AdGreenlosingChanneltableAction {
	private static final long serialVersionUID = 1L;
	private AdGreenlosingChanneltableService greenLosingChannelService = new AdGreenlosingChanneltableService();
	private A2GreenlosingChanextendService greenLosingChannelExtendService = new A2GreenlosingChanextendService();
	private A2GreenlosingChanbasicService greenLosingChannelBasicService = new A2GreenlosingChanbasicService();
	private AdGreenlosingChanneltable greenLosingChannelTable = new AdGreenlosingChanneltable();
	
	public AdGreenlosingChanneltableAction() {
		
	}
	
	public String testQuery() {
		
		try {
			greenLosingChannelBasicService.findBetween(1, 10);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "success";
	}
	public String testAdd() throws Exception {
		AdGreenlosingChanneltable aresult = new AdGreenlosingChanneltable();
		//aresult.setResultId(1);
		aresult.setCrossid(316482);
		aresult.setCtrlmode(0);
		aresult.setEastchannels("1;2;3;4;");
		aresult.setExtendid((long)0);
		aresult.setNorthchannels("1;2;3;4;");
		aresult.setRecordtime(new Date());
		aresult.setSchemeid(1);
		aresult.setSouthchannels("1;2;3;4;");
		aresult.setWestchannels("1;2;3;4;");

		String sd = greenLosingChannelService.save(aresult);
		//System.out.println("testAdd entered");
		Map map = new HashMap();
		map.put("result", "ok");//sd.toString()
		//resultObj = JSONObject.fromObject(map);
		return "success";
	}
	public void AddGreenLosingItem(int crossid, int ctrlmode, int schemeid, int phaseid, String eastchans, String westchans, String southchans, String northchans) throws Exception {
		AdGreenlosingChanneltable aresult = new AdGreenlosingChanneltable();
		//aresult.setResultId(1);
		aresult.setCrossid(crossid);
		aresult.setPhaseid(phaseid);
		aresult.setCtrlmode(ctrlmode);
		aresult.setEastchannels(eastchans);
		aresult.setExtendid((long)0);
		aresult.setNorthchannels(northchans);
		aresult.setRecordtime(new Date());
		aresult.setSchemeid(schemeid);
		aresult.setSouthchannels(southchans);
		aresult.setWestchannels(westchans);

		String sd = greenLosingChannelService.save(aresult);
		
		
		//System.out.println("testQuery");
		testQuery();
	}
	public void AddGreenLosingBasicV2Item(GreenLosingChannelItemBasicV2 itemv2) {
		Long extendid = AddGreenLosingExtendV2Item(itemv2);
		if(extendid==0) {
			System.out.println("No Normal ExtendInfo");
		}
		A2GreenlosingChanbasic item = new A2GreenlosingChanbasic();
		item.setChannel(itemv2.channel);
		item.setCrossid(itemv2.crossid);
		item.setExtendid(extendid);
		item.setGreenloss(itemv2.greenlosingtime);
		item.setGreentime(itemv2.greentime);
		item.setGreenratio(itemv2.greenratio);
		item.setPeriod(itemv2.period);
		item.setRecordtime(itemv2.greenlosingOntime);
		try {
			greenLosingChannelBasicService.save(item);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		//System.out.println("testQuery");
		//testQuery();
	}
	protected Long AddGreenLosingExtendV2Item(GreenLosingChannelItemBasicV2 itemv2) {
		try {
			A2GreenlosingChanextend item = new A2GreenlosingChanextend();
			item.setCtrlmode(itemv2.extendV2.controlmode);
			item.setDayplanid(itemv2.extendV2.dayplan);
			item.setPhaseid(itemv2.extendV2.stage);
			item.setScheduleid(itemv2.extendV2.schedule);
			item.setSchemeid(itemv2.extendV2.scheme);
			return greenLosingChannelExtendService.save2(item);
		}catch(Exception e) {
			e.printStackTrace();
		}
		return 0L;
	}
}
