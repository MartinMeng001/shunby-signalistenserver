package com.GB2017.CommandPattern.GB2017Objects;

import java.util.ArrayList;
import java.util.List;

import com.GB2017.CommandPattern.BaseClass.GB2017Object;
import com.alibaba.fastjson.JSONObject;

public class TrafficDataSumObject extends GB2017Object {

	public TrafficDataSumObject() {
		super("14.2", "TrafficDataSumObject");
		// TODO Auto-generated constructor stub
	}

	@Override
	public void receive(int type, int index, int value) {
		// TODO Auto-generated method stub
		//System.out.println("[GB2017]TrafficDataSumObject - index="+index+" value="+value +" type="+type);
		
		switch(type) {
		//case 1: tempItem.index = new ObjectBasicItem(name, value); if(beValid==false)beValid=true; break;	
		case 2: tempItem.flowArray.add(new ObjectArrayItem(index, value)); if(beValid==false)beValid=true; break;
		case 3: tempItem.occupyArray.add(new ObjectArrayItem(index, value)); if(beValid==false)beValid=true; break;
		case 4: tempItem.avgSpeedArray.add(new ObjectArrayItem(index, value)); if(beValid==false)beValid=true; break;
		}
	}
	
	@Override
	public JSONObject getResult() {
		// TODO Auto-generated method stub
		JSONObject ret = new JSONObject();
		
		ret.put("FlowArray", tempItem.flowArray);
		ret.put("OccupyArray", tempItem.occupyArray);
		ret.put("SpeedArray", tempItem.avgSpeedArray);
		//System.out.println(ret.toJSONString());
		return ret;
	}
	
	private TrafficSumDataItem tempItem = new TrafficSumDataItem();
	public class TrafficSumDataItem{
		//ObjectBasicItem index;
		List<ObjectArrayItem> flowArray = new ArrayList<>();
		List<ObjectArrayItem> occupyArray = new ArrayList<>();
		List<ObjectArrayItem> avgSpeedArray = new ArrayList<>();
	}
}
