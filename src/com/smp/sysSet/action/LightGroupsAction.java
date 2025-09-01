package com.smp.sysSet.action;

import java.util.List;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.smp.sysSet.domain.Signallights;
import com.smp.sysSet.serviceImpl.SignallightsService;

public class LightGroupsAction {
	public LightGroupsAction() {
		
	}
	private SignallightsService SignallightsService = new SignallightsService();
	
	public List<Signallights> findAllLightsBySigid(int sigid) throws Exception{
	   return this.SignallightsService.FindBySingalId(Integer.valueOf(sigid));
	}
	public JSONArray getGuardChannels(int sigid, JSONArray guardlst) throws Exception{
		JSONArray array = null;
		List<Signallights> lights = this.SignallightsService.FindBySingalId(Integer.valueOf(sigid));
		if(lights==null) return array;
		if(guardlst==null) return array;
		array = new JSONArray();
		for(int i=0;i<guardlst.size();i++) {
			JSONObject item = guardlst.getJSONObject(i);
			int value = Guard_FixedDef(lights, item.getString("Direction"), item.getString("Lane"));
			array.add(value);
		}
		return array;
	}
	public JSONArray getGuardChannels(int sigid, int guardtype) throws Exception{
		JSONArray array = null;
		List<Signallights> lights = this.SignallightsService.FindBySingalId(Integer.valueOf(sigid));
		if(lights==null) return array;
		int value = 0;
		array = new JSONArray();
		switch(guardtype) {
		case 1: // 东西直
			value = Guard_FixedDef(lights, 4, 1); array.add(value);
			value = Guard_FixedDef(lights, 10, 1); array.add(value);
			break;
		case 2:	// 东西左
			value = Guard_FixedDef(lights, 4, 2); array.add(value);
			value = Guard_FixedDef(lights, 10, 2); array.add(value);
			break;
		case 3:	// 东西直左
			value = Guard_FixedDef(lights, 4, 1); array.add(value);
			value = Guard_FixedDef(lights, 10, 1); array.add(value);
			value = Guard_FixedDef(lights, 4, 2); array.add(value);
			value = Guard_FixedDef(lights, 10, 2); array.add(value);
			break;
		case 4:	// 南北直
			value = Guard_FixedDef(lights, 1, 1); array.add(value);
			value = Guard_FixedDef(lights, 7, 1); array.add(value);
			break;
		case 5:	// 南北左
			value = Guard_FixedDef(lights, 1, 2); array.add(value);
			value = Guard_FixedDef(lights, 7, 2); array.add(value);
			break;
		case 6:	// 南北直左
			value = Guard_FixedDef(lights, 1, 1); array.add(value);
			value = Guard_FixedDef(lights, 7, 1); array.add(value);
			value = Guard_FixedDef(lights, 1, 2); array.add(value);
			value = Guard_FixedDef(lights, 7, 2); array.add(value);
			break;
		case 7: // 东全放
			value = Guard_FixedDef(lights, 4, 1); array.add(value);
			value = Guard_FixedDef(lights, 4, 2); array.add(value);
			value = Guard_FixedDef(lights, 4, 3); array.add(value);
			break;
		case 8: // 西全放
			value = Guard_FixedDef(lights, 10, 1); array.add(value);
			value = Guard_FixedDef(lights, 10, 2); array.add(value);
			value = Guard_FixedDef(lights, 10, 3); array.add(value);
			break;
		case 9: // 南全放
			value = Guard_FixedDef(lights, 7, 1); array.add(value);
			value = Guard_FixedDef(lights, 7, 2); array.add(value);
			value = Guard_FixedDef(lights, 7, 3); array.add(value);
			break;
		case 10: // 北全放
			value = Guard_FixedDef(lights, 1, 1); array.add(value);
			value = Guard_FixedDef(lights, 1, 2); array.add(value);
			value = Guard_FixedDef(lights, 1, 3); array.add(value);
			break;
		}
		return array;
	}
	protected int Guard_FixedDef(List<Signallights> lights, int dir, int lane) {
		int ret=0;
		for(int i=0;i<lights.size();i++) {
			Signallights item = lights.get(i);
			if(item.getDirection()==null) continue;
			if("".equals(item.getDirection())) continue;
			if(item.getLights()==null) continue;
			if("".equals(item.getLights())) continue;
			int idx = item.getSeq().intValue();
			int direction = Integer.parseInt(item.getDirection(), 16);
			int light = Integer.parseInt(item.getLights(), 16);
			if(direction==dir && light==lane) {
				ret=idx;
				break;
			}
		}
		System.out.println("[GB2017] dir="+dir+" lane="+lane+" Conved="+ret);
		return ret;
	}
	protected int Guard_FixedDef(List<Signallights> lights, String dir, String lane) {
		int idir = 0, ilane = 0;
		if("North".endsWith(dir))idir=1;
		else if("East".endsWith(dir))idir=4;
		else if("South".endsWith(dir))idir=7;
		else if("West".endsWith(dir))idir=10;
		if(idir==0) return 0;
		if("Go".endsWith(lane))ilane=1;
		else if("Left".endsWith(lane))ilane=2;
		else if("Right".endsWith(lane))ilane=3;
		if(ilane==0) return 0;
		return Guard_FixedDef(lights, idir, ilane);
	}
}
