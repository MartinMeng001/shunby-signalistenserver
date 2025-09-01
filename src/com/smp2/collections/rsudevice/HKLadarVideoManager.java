package com.smp2.collections.rsudevice;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.context.ApplicationContext;

import com.smp.common.MyApplicationContextUtil;
import com.smp.sysSet.dalImpl.HkradarvideoDevicetableDAO;
import com.smp.sysSet.domain.HkradarvideoDevicetable;
import com.smp.sysSet.serviceImpl.HkradarvideoDevicetableService;

public class HKLadarVideoManager {
	private Map<String, HkradarvideoDevicetable> allLadar= new HashMap<>();
	
	public HKLadarVideoManager() {
		
	}
	public void initAllDevice() {
		try {
			System.out.println("*** HKLadarVideoManager Enter....");
			ApplicationContext context = MyApplicationContextUtil.getContext();
			HkradarvideoDevicetableDAO ladarService = (HkradarvideoDevicetableDAO)context.getBean("HkradarvideoDevicetableDAO");
			List<HkradarvideoDevicetable> ladarlist = ladarService.findAll();
			
			allLadar.clear();
			System.out.println("*** ladarlist size="+ladarlist.size());
			for(HkradarvideoDevicetable item: ladarlist) {
				if(item.getDeviceip()==null) continue;
				if(item.getDeviceip().equals(""))continue;
				if(allLadar.containsKey(item.getDeviceip())) continue;
				System.out.println("Ladar add - "+item.getDeviceip());
				allLadar.put(item.getDeviceip(), item);
			}
		}catch(Exception e) {
			System.out.println("*SignalListenServer* HKLadarVideoManager initAllDevice Exception "+e.toString());
		}
	}
	public int getCrossIdByLadarIP(String ip) {
		if(allLadar.containsKey(ip)) {
			return allLadar.get(ip).getCrossid();
		}
		return 0;
	}
}
