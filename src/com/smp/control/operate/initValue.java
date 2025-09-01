package com.smp.control.operate;

import java.util.ArrayList;
import java.util.List;

import com.smp.control.domain.Car;
import com.smp.control.domain.Channel;
import com.smp.control.domain.Crossing;
import com.smp.control.domain.Phase;

public class initValue {

	private  List<Crossing> listCorssing = new ArrayList();
	private  List<Channel> listChannel = new ArrayList();
	private  List<Phase> listPhase = new ArrayList();


	
	public initValue(){}
	public Channel PutChannel(int id,String channelName,boolean isgreenWave)
	{
		Channel channel = new Channel();
		channel.setId(id);
		channel.setChannelName(channelName);
		channel.setGreenWave(isgreenWave);
		return channel;
	}
	
	public Phase PutPhase(int seq,String phasename,int useTime,List<Channel> lchannel)
	{
		Phase ph = new Phase();
		ph.setSeq(seq);
		ph.setPhaseName(phasename);
		ph.setUseTime(useTime);
		ph.setlChannel(lchannel);
		return ph;
	}
	
	public Crossing PutCrossing(int seq,String name,String shape,float last,float safe,List<Channel> lc,List<Phase> lp)
	{
		Crossing crossing = new Crossing();
		crossing.setSeq(seq);
		crossing.setCrossingName(name);
		crossing.setCrossShape(shape);
		crossing.setLastDistance(last);
		crossing.setSafeDistance(safe);
		crossing.setLchannel(lc);
		crossing.setLphase(lp);
		return crossing;
	}
	
	@SuppressWarnings("unchecked")
	public  List<Crossing> GetObjectList()
	{
	
		//车道
		listChannel.add(PutChannel(1,"东西",true));
		listChannel.add(PutChannel(2,"南北",false));
	
		//路口1
		List<Channel> lc = new ArrayList();	
		
		
		lc.add(listChannel.get(0));
		listPhase.add(PutPhase(1,"东西",24,lc));	
		lc = new ArrayList();
		lc.add(listChannel.get(1));
		listPhase.add(PutPhase(2,"南北",16,lc));
		listCorssing.add(PutCrossing(1,"路口1","十字路口",0,16,listChannel,listPhase));
	
		
		//路口2
		listPhase = new ArrayList();
		lc = new ArrayList();
		lc.add(listChannel.get(0));	
		listPhase.add(PutPhase(1,"东西",5,lc));
		
		lc = new ArrayList();	
		lc.add(listChannel.get(1));
		listPhase.add(PutPhase(2,"南北",16,lc));
		
		lc = new ArrayList();	
		lc.add(listChannel.get(0));
		listPhase.add(PutPhase(3,"东西",19,lc));
		listCorssing.add(PutCrossing(2,"路口2","十字路口",325,16,listChannel,listPhase));
	
		
		//路口3
		listPhase = new ArrayList();
		lc = new ArrayList();	
		lc.add(listChannel.get(1));
		listPhase.add(PutPhase(1,"南北",2,lc));
		
		lc = new ArrayList();	
		lc.add(listChannel.get(0));
		listPhase.add(PutPhase(2,"东西",24,lc));
		
		lc = new ArrayList();	
		lc.add(listChannel.get(1));
		listPhase.add(PutPhase(3,"南北",14,lc));	
		listCorssing.add(PutCrossing(3,"路口3","十字路口",315,16,listChannel,listPhase));
	
		
		
	
		//路口4	
		listPhase = new ArrayList();
		lc = new ArrayList();	
		lc.add(listChannel.get(0));
		listPhase.add(PutPhase(1,"东西",8,lc));
		
		lc = new ArrayList();	
		lc.add(listChannel.get(1));
		listPhase.add(PutPhase(2,"南北",16,lc));
		
		lc = new ArrayList();	
		lc.add(listChannel.get(0));
		listPhase.add(PutPhase(3,"东西",16,lc));	
		listCorssing.add(PutCrossing(4,"路口4","十字路口",335,16,listChannel,listPhase));
	
		
		
		//路口5
		listPhase = new ArrayList();
		lc = new ArrayList();	
		lc.add(listChannel.get(1));
		listPhase.add(PutPhase(1,"南北",6,lc));
		
		lc = new ArrayList();	
		lc.add(listChannel.get(0));
		listPhase.add(PutPhase(2,"东西",24,lc));
		
		lc = new ArrayList();	
		lc.add(listChannel.get(1));
		listPhase.add(PutPhase(3,"南北",10,lc));	
		listCorssing.add(PutCrossing(5,"路口5","十字路口",340,16,listChannel,listPhase));
	
		
		
		//路口6
		listPhase = new ArrayList();
		
		lc = new ArrayList();	
		lc.add(listChannel.get(0));
		listPhase.add(PutPhase(1,"东西",24,lc));
		
		lc = new ArrayList();	
		lc.add(listChannel.get(1));
		listPhase.add(PutPhase(2,"南北",16,lc));	
		listCorssing.add(PutCrossing(6,"路口6","十字路口",527,16,listChannel,listPhase));
	
		
		
		//路口7
		listPhase = new ArrayList();
		lc = new ArrayList();
		lc.add(listChannel.get(0));	
		listPhase.add(PutPhase(1,"东西",9,lc));
		
		lc = new ArrayList();	
		lc.add(listChannel.get(1));
		listPhase.add(PutPhase(2,"南北",16,lc));
		
		lc = new ArrayList();	
		lc.add(listChannel.get(0));
		listPhase.add(PutPhase(3,"东西",15,lc));
		listCorssing.add(PutCrossing(7,"路口7","十字路口",375,16,listChannel,listPhase));
	
		
		
		//路口8
		listPhase = new ArrayList();
		lc = new ArrayList();	
		lc.add(listChannel.get(1));
		listPhase.add(PutPhase(1,"南北",9,lc));
		
		lc = new ArrayList();	
		lc.add(listChannel.get(0));
		listPhase.add(PutPhase(2,"东西",24,lc));
		
		lc = new ArrayList();	
		lc.add(listChannel.get(1));
		listPhase.add(PutPhase(3,"南北",7,lc));	
		listCorssing.add(PutCrossing(8,"路口8","十字路口",368,16,listChannel,listPhase));
	
		
		//路口9
		listPhase = new ArrayList();
		lc = new ArrayList();	
		lc.add(listChannel.get(0));
		listPhase.add(PutPhase(1,"东西",20,lc));
		
		lc = new ArrayList();	
		lc.add(listChannel.get(1));
		listPhase.add(PutPhase(2,"南北",16,lc));
		
		lc = new ArrayList();	
		lc.add(listChannel.get(0));
		listPhase.add(PutPhase(3,"东西",4,lc));	
		listCorssing.add(PutCrossing(9,"路口9","十字路口",1023,16,listChannel,listPhase));
	
		
		//路口10
		listPhase = new ArrayList();
		lc = new ArrayList();
		lc.add(listChannel.get(0));	
		listPhase.add(PutPhase(1,"东西",18,lc));
		
		lc = new ArrayList();	
		lc.add(listChannel.get(1));
		listPhase.add(PutPhase(2,"南北",16,lc));
		
		lc = new ArrayList();	
		lc.add(listChannel.get(0));
		listPhase.add(PutPhase(3,"东西",6,lc));
		listCorssing.add(PutCrossing(10,"路口10","十字路口",422,16,listChannel,listPhase));
	    return listCorssing;
		
	}
	
	
	public  void main() throws InterruptedException
	{
		GetObjectList();
		
		Car car = getCarInfo(listCorssing);
	
		LoopPhase ph = new LoopPhase();
		ph.scheme(car,listCorssing);
	
	}
	
	public Car getCarInfo(List<Crossing> listCorssing)
	{
		float rate = (float)15.28;
		Car car = new Car();
		car.setRate(rate);
		car.setLastCrossingDistance(0);
		car.setNextCrossingDistance(0);
		car.setNexCrossing(listCorssing.get(0));
		return car;
	}


}