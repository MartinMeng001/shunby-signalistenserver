package com.smp.sysSet.action;

import java.util.List;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.opensymphony.xwork2.ModelDriven;
import com.smp.sysSet.domain.BasicSignalphase;
import com.smp.sysSet.serviceImpl.BasicSignalphaseService;

public class BasicSignalphaseAction implements ModelDriven<BasicSignalphase>{
	private static final long serialVersionUID = 1L;
	private BasicSignalphaseService phaseService = new BasicSignalphaseService();
	private BasicSignalphase phases = new BasicSignalphase();
	public BasicSignalphaseAction() {
		
	}
	
	// 根据sigid获取相位列表
	public String getPhaseLstAsFmt1BySignalId(int signalid) {
		JSONObject ret = new JSONObject();
		List<BasicSignalphase> phases = getPhasesBySignalId(signalid);
		if(phases==null || phases.size()==0) {
			makeAllPhases(signalid);
			phases = getPhasesBySignalId(signalid);
			if(phases==null) {
				ret.put("success", "");
				return ret.toJSONString();
			}
		}
		ret.put("success", "ok");
		ret.put("total", phases.size());
		ret.put("sigid", signalid);
		JSONArray array = new JSONArray();
		for(int i=0;i<phases.size();i++) {
			JSONObject obj = new JSONObject();
			BasicSignalphase phase = phases.get(i);
			obj.put("PhaseNo", phase.getPhaseno());		
			obj.put("PhaseName", phase.getPhasename());
			obj.put("LaneNoList", phase.getLanenolst());
			obj.put("PedDirList", phase.getPeddirlst());
			obj.put("LightGroup", phase.getChannelno());
			obj.put("Used", phase.getUsed());
			array.add(obj);
		}
		ret.put("rows", array);
		return ret.toJSONString();
	}
	public List<BasicSignalphase> getPhasesBySignalId(int signalid){
		try {
			List<BasicSignalphase> phaselst = phaseService.findBySignalid(signalid);
			return phaselst;
		}catch(Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	// 根据sigid创建相位列表
	public void makeAllPhases(int sigid) {
		addPhaseCommon(sigid, 1, "北直行");
		addPhaseCommon(sigid, 2, "北左转");
		addPhaseCommon(sigid, 3, "北右转");
		addPhaseCommon(sigid, 4, "北人行");
		addPhaseCommon(sigid, 5, "东直行");
		addPhaseCommon(sigid, 6, "东左转");
		addPhaseCommon(sigid, 7, "东右转");
		addPhaseCommon(sigid, 8, "东人行");
		addPhaseCommon(sigid, 9, "南直行");
		addPhaseCommon(sigid, 10, "南左转");
		addPhaseCommon(sigid, 11, "南右转");
		addPhaseCommon(sigid, 12, "南人行");
		addPhaseCommon(sigid, 13, "西直行");
		addPhaseCommon(sigid, 14, "西左转");
		addPhaseCommon(sigid, 15, "西右转");
		addPhaseCommon(sigid, 16, "西人行");
	}
	protected void addPhaseCommon(int sigid, int phaseNo, String phaseName) {
		try {
			BasicSignalphase phase = new BasicSignalphase(0L, sigid, phaseNo, phaseName, "", "", 1);
			phaseService.save(phase);
		} catch(Exception e) {
			System.out.println("PhaseNo:"+phaseNo+" PhaseName:"+phaseName+" sigid:"+sigid);
			e.printStackTrace();
		}
	}
	// 增加相位设置
	public String addPhase(int sigid, JSONObject param) {
		JSONObject ret = new JSONObject();
		try {			
			BasicSignalphase phase = new BasicSignalphase();
			phase.setChannelno(0);
			phase.setLanenolst(param.getString("LaneNoList"));
			phase.setPeddirlst(param.getString("PedDirList"));
			phase.setPhasename(param.getString("PhaseName"));
			phase.setPhaseno(param.getIntValue("PhaseNo"));
			phase.setSigid(sigid);
			phase.setUsed(1);
			phaseService.save(phase);
			ret.put("success", "ok");
		}catch(Exception e) {
			e.printStackTrace();
			ret.put("success", "");
		}
		return ret.toJSONString();
	}
	@Override
	public BasicSignalphase getModel() {
		// TODO Auto-generated method stub
		return this.phases;
	}
}
