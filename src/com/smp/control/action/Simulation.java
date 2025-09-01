package com.smp.control.action;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.alibaba.fastjson.JSONObject;
import com.opensymphony.xwork2.ActionSupport;
import com.smp.control.domain.Car;
import com.smp.control.domain.Crossing;
import com.smp.control.operate.LoopPhase;
import com.smp.control.operate.initValue;



public class Simulation extends ActionSupport {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private JSONObject resultObj;
	public JSONObject getResultObj() {
		return resultObj;
	}
	public void setResultObj(JSONObject resultObj) {
		this.resultObj = resultObj;
	}
	
	public String Reset()
	{
		LoopPhase lp = new LoopPhase();
		lp.resetcycleTempCounter();	
		return "success";
	}
	
	//返回仿真信息，包括车信息，各路口相位信息
	public String BeatSimulationBase() throws Exception {
		
		 
		LoopPhase lp = new LoopPhase();	
		 
		List<Crossing> clist = GetCrossList();
		clist = lp.crossReset(clist);
		Car car = new Car();
		if(LoopPhase.n_car==null)
			car = GetCarInfo(clist);
		else car =  LoopPhase.n_car;

		
		car = lp.carReset(car, clist);
		
		 
		Map map = new HashMap();
		map.put("rate", car.getRate());
		map.put("nextCrossingDistance", car.getNextCrossingDistance());
		map.put("lastCrossingDistance", car.getLastCrossingDistance());
		map.put("nextCrossing", car.getNexCrossing());
		map.put("nextCrossingname", car.getNexCrossing().getCrossingName());
		
		
		ArrayList<Map<String, String>> al = new ArrayList();
		/*for(int i=0;i<clist.size();i++)
		{
			Map m = new HashMap();
			m.put("curentPhase", "相位"+1);//调用陈获取当前相位的方法
			m.put("currentLastTime",50+i);//调取陈当前剩余描述的方法
			m.put("curentPhasetype",i);
			al.add(m);
		}*/
		for(Crossing cors : clist)
		{
			Map m = new HashMap();
			m.put("curentPhase", cors.getCurPhase().getPhaseName());//调用陈获取当前相位的方法
			m.put("currentLastTime",cors.getInterGreenTime());//调取陈当前剩余描述的方法
			m.put("curentPhasetype",cors.getCurPhase().getSeq());
			al.add(m);
		}
		
		Map resultMap= new HashMap();
		resultMap.put("car", map);
		resultMap.put("phase", al);
		
        resultObj=new JSONObject(resultMap); 
	    //System.out.println(resultObj.toString());
	    return "success";
	}
	
	//
	public String BeatSimulationBase2() throws Exception {
		
		LoopPhase lp = new LoopPhase();
		
		List<Crossing> clist = GetCrossList();
		clist = lp.crossReset(clist);
		
		Car car = GetCarInfo(clist);		
		
		car = lp.carReset(car, clist);
		
		Map map = new HashMap();
		map.put("rate", car.getRate());
		map.put("nextCrossingDistance", car.getNextCrossingDistance()-20);
		map.put("lastCrossingDistance", car.getLastCrossingDistance()+20);
		map.put("nextCrossingname", car.getNexCrossing().getCrossingName()+"flag");
		
		//List<Crossing> clist = GetCrossList();
		ArrayList<Map<String, String>> al = new ArrayList();
		/*for(int i=0;i<clist.size();i++)
		{
			Map m = new HashMap();
			m.put("curentPhase", "相位demo"+1);//调用陈获取当前相位的方法
			m.put("currentLastTime",30+i);//调取陈当前剩余描述的方法
			m.put("curentPhasetype",i+1);
			al.add(m);
		}*/
		
		for(Crossing cors : clist)
		{
			Map m = new HashMap();
			m.put("curentPhase", "相位"+cors.getCurPhase().getPhaseName());//调用陈获取当前相位的方法
			m.put("currentLastTime",cors.getInterGreenTime());//调取陈当前剩余描述的方法
			m.put("curentPhasetype",cors.getCurPhase().getSeq());
			al.add(m);
		}
		
		Map resultMap= new HashMap();
		resultMap.put("car", map);
		resultMap.put("phase", al);
		
        resultObj=new JSONObject(resultMap); 
	    //System.out.println(resultObj.toString());
	    return "success";
	}
	
	//返回初始值，包括车信息和各路口名称信息等
	
	public String SimulationBase() throws Exception {
	       
		    List<Crossing> clist = GetCrossList();
		    Car car = GetCarInfo(clist);
		    
			Map map = new HashMap();
			map.put("rate", car.getRate());
			map.put("nextCrossingDistance", car.getNextCrossingDistance());
			map.put("lastCrossingDistance", car.getLastCrossingDistance());
			map.put("nextCrossingname", car.getNexCrossing().getCrossingName());
			
			
			ArrayList<Map<String, String>> al = new ArrayList();
			for(int i=0;i<clist.size();i++)
			{
				Map m = new HashMap();
				m.put("crossingName", clist.get(i).getCrossingName());
				m.put("crossShape", clist.get(i).getCrossShape() );
				al.add(m);
			}
			
			Map resultMap= new HashMap();
			resultMap.put("car", map);
			resultMap.put("crossing", al);
			
	        resultObj=new JSONObject(resultMap); 
		    //System.out.println(resultObj.toString());
		    return "success";
		  }
		  
	public Car GetCarInfo(List<Crossing> clist)
	{
		initValue init = new initValue();		
		Car car = init.getCarInfo(clist);//new Car();
		/*car.setRate(100);
		car.setLastCrossingDistance(100);
		car.setNextCrossingDistance(100);
	   
		Crossing crossion = new Crossing();
		crossion.setCrossingName("知春路");
		
		car.setNexCrossing(crossion);*/
		
		return car;
	}
	
	//获取路口数据
	public List<Crossing> GetCrossList()
	{
		 initValue init = new initValue();
		 List<Crossing> clist = new ArrayList();
		 clist = init.GetObjectList();
		 
		 
		 /*for(int i=0;i<7;i++)
		 {
			 Crossing cross = new Crossing();
			 cross.setCrossingName("测试数据"+i);
			 cross.setCrossShape("十字路口");
			 cross.setLastDistance(100);
			 clist.add(cross);
		 }*/
		 return clist;
	}
}
