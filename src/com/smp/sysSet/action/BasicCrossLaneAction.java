package com.smp.sysSet.action;

import java.util.List;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.opensymphony.xwork2.ModelDriven;
import com.smp.sysSet.domain.AlphaAlarmPhoneNumber;
import com.smp.sysSet.domain.BasicCrosslane;
import com.smp.sysSet.serviceImpl.BasicCrossLaneService;

/*
 * 1. 测试数据存储
 * 2. 根据crossid读取数据
 * 3. 提供webservice接口
 */
		
public class BasicCrossLaneAction implements ModelDriven<BasicCrosslane>{
	private static final long serialVersionUID = 1L;
	private BasicCrossLaneService crossLaneService = new BasicCrossLaneService();
	private BasicCrosslane crossLanes = new BasicCrosslane();
	public BasicCrossLaneAction() {
		
	}
	public String testAdd() throws Exception{
		BasicCrosslane crosslane = new BasicCrosslane();
		crosslane.setAttribute(1);
		crosslane.setCrossid(316175);
		crosslane.setDirection(1);
		crosslane.setFeature(1);
		crosslane.setLaneno(1);
		crosslane.setMovement(1);
		crosslane.setUsed(1);
		crossLaneService.save(crosslane);
		return "ok";
	}
	public String getCrossLanesAsFmt1ByCrossId(int crossid) {
		JSONObject ret = new JSONObject();
		List<BasicCrosslane> crosslanes = getCrossLanesByCrossId(crossid);
		if(crosslanes==null) {
			ret.put("success", "");
		}else {
			ret.put("success", "ok");
			ret.put("total", crosslanes.size());
			JSONArray array = new JSONArray();
			for(int i=0;i<crosslanes.size();i++) {
				JSONObject obj = new JSONObject();
				BasicCrosslane crosslane = crosslanes.get(i);
				obj.put("Attribute", crosslane.getAttribute());
				obj.put("CrossId", crosslane.getCrossid());
				obj.put("Direction", crosslane.getDirection());
				obj.put("Feature", crosslane.getFeature());
				obj.put("LaneNo", crosslane.getLaneno());
				obj.put("Movement", crosslane.getMovement());
				obj.put("Used", crosslane.getUsed());
				array.add(obj);
			}
			ret.put("rows", array);
		}
		return ret.toJSONString();
	}
	public List<BasicCrosslane> getCrossLanesByCrossId(int crossid){
		try {
			List<BasicCrosslane> crosslanes = crossLaneService.findByCrossid(crossid);
			return crosslanes;
		}catch(Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	@Override
	public BasicCrosslane getModel() {
		// TODO Auto-generated method stub
		return this.crossLanes;
	}
	
}
