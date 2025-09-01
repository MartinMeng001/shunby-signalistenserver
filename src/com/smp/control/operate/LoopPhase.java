package com.smp.control.operate;

import java.sql.Date;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

import com.smp.control.domain.Car;
import com.smp.control.domain.Channel;
import com.smp.control.domain.Crossing;
import com.smp.control.domain.Phase;

public class LoopPhase {
	private int useTime;
	private int cancel;
	private long value;
	private Car m_car;
	private List<Crossing> m_listCorssing ;
	int cycle = 40; //周期
	static int cycleTempCounter = 0; //计数器
	static int nowPhase = 0;//当前相位时长
	static int formerPhase=0;//之前的相位总时长
	static Phase curPhase=new Phase();
	public static Car n_car;
	
	


	public LoopPhase()
	{
	}
	
	public void resetcycleTempCounter()
	{
		cycleTempCounter = 0; 
	}

	public List<Crossing> crossReset(List<Crossing> listCorssing)
	{
		
			for(Crossing cros : listCorssing)//信号机循环
	    	{
				
				formerPhase= 0;
	    		for(Phase ph:cros.getLphase())//相位循环
	    		{
	    			
	    			curPhase = ph;	    			
	    			nowPhase = ph.getUseTime();
	    			if(cycleTempCounter<=formerPhase+nowPhase)
	    			{
	    				cros.setCurPhase(curPhase);//设路口当前相位
	    				cros.setInterGreenTime(formerPhase+nowPhase-cycleTempCounter);//更新路口剩余秒数
//	    				System.out.println(cros.getSeq()+"号信号机当前相位："+cros.getCurPhase().getPhaseName());
//	    				System.out.println("相位" +
//	    						"秒数："+cros.getCurPhase().getUseTime());
//	    				System.out.println("剩余秒数："+cros.getInterGreenTime());
//	    				System.out.println("PRE："+formerPhase);
	    			    break;
	    				
	    			}
	    			formerPhase=formerPhase+nowPhase;
	    			
	    		}
	    		
	    		
	    		
	    	}
			cycleTempCounter=cycleTempCounter+1;
			if(cycleTempCounter==cycle)//到一个周期重置计数器
			{
				cycleTempCounter=0;
			}
			return listCorssing;
	}
	
	public Car carReset(Car car,List<Crossing> listCorssing)
	{
		
		return CarPosition(car,car.getNexCrossing().getInterGreenTime(),listCorssing);	
		
	}

	//对信号机及车辆进行调度控制
	public void scheme(Car car,List<Crossing> listCorssing) throws InterruptedException
	{	
		m_car = car;
		m_listCorssing=listCorssing;
		//触发Timer	
		do
		{
			Counter(cycle,m_car,m_listCorssing);
		}while(m_car.getNexCrossing()!=null);
		
	}
	
	public void Counter(int uTime,Car car,List<Crossing> listCorssing) throws InterruptedException
	{
		useTime = uTime;
		final Timer timer = new Timer();
		cancel = 0;
		// 倒计时
		final long end = System.currentTimeMillis() + 1000 * useTime;// end代表计时结束的时刻,10秒以后的时刻

		value = useTime;
		timer.schedule(new TimerTask() {
			public void run() {
				// show 表示剩余时间
				long show = end - System.currentTimeMillis();

				long s = show / 1000 % 60;// 取不够一分钟的秒
				if (s != value)
				{
					value = s;					
					OneStep(m_car,m_listCorssing);
//					System.out.println("周期过了:");
//					System.out.println("" + (useTime-value) + "秒");
				}
			}
		}, 0, 100);
		// 到时间后停止
		timer.schedule(new TimerTask() {
			public void run() {
				
				timer.cancel();
				//System.out.println("time over.");
				cancel = 1;
			}
		}, new Date(end));					
		

		while (cancel != 1)
		{						
			Thread.sleep(100);
			
		}
		
	}
	

	public void OneStep(Car m_car,List<Crossing> listCorssing)
	{
		//信号机调度必须放在车辆调度之前
		crossReset(listCorssing);
		carReset(m_car,listCorssing);
	}
	

	
	//set the next cross
	private Crossing FindNextCross(List<Crossing> listCorssing, Crossing nowcarcross)
	{
		if (nowcarcross.getSeq() == listCorssing.size())
		{	
			return null;
		}
		else{ 
			for(Crossing c :listCorssing)
			 {
				 if(nowcarcross.getSeq()+1==c.getSeq())
				 {
					 return c;
				 }				
			 }
		}
		return null;
		 
	}
	 
	 public Car CarPosition(Car car,float remainTime,List<Crossing> listCorssing )
	 {
		 
		 float rate = car.getRate();
		 float lastdistance = car.getLastCrossingDistance();
		 float nextdistance = car.getNextCrossingDistance();
		 Crossing cros = car.getNexCrossing();
                 //如果距下一路口的距离超出安全车距（），则巡航，直接按照车速更新位置[上一路口、下一路口] 
				 if(nextdistance>cros.getSafeDistance())
				 {
					 car.setLastCrossingDistance(lastdistance+rate);
					 car.setNextCrossingDistance(nextdistance-rate);
					 
					
//					 System.out.println("汽车的速度:"+car.getRate());
//					 System.out.println("汽车距上一路口距离:"+car.getLastCrossingDistance());
//					 System.out.println("汽车距下一路口距离:"+car.getNextCrossingDistance());
//					 System.out.println("下一路口:"+car.getNexCrossing().getCrossingName());
					 
				 }
				 //如果在安全车距内，必须判断是否允许通行（依据绿波放行通道是否开放：所在相位是否有剩余绿灯时间）
				 else
				 {							 
					 //1.判断是否可绿波通行
					 boolean iscurgreen = false;//是否绿波放行
					 boolean hasgreen = false; //是否存在登记为绿波的通道
					 
					 for (Channel ch:cros.getCurPhase().getlChannel())
					 {
					    iscurgreen = ch.isGreenWave()==true;
					    if (iscurgreen)	 {break;}
					 }
					 //如果未得到，则判断是否有没有登记为绿波的通道
					 if (!iscurgreen)
					 {
						 
						 for (Channel ch:cros.getLchannel())
						 {
							 hasgreen = ch.isGreenWave()==true;
							    if (hasgreen)	 {break;}
						 }
						 if (!hasgreen){
							 
							 iscurgreen = true;//因为没有绿波通道，则认为是右转，右转一直放行				
						 }
					 }
					 
					 
					 //2.如果是绿波放行，则计算更新车信息，否则不予计算
					 if (iscurgreen)
					 {
						 if (!hasgreen)//如果右转，直接更新车距，以及下一路口
						 {	
							 Crossing c = FindNextCross(listCorssing, cros);
							 
							 car.setNexCrossing(c); 
							 if (c!=null)
							 {
							 	car.setNextCrossingDistance(c.getLastDistance());
							 	car.setLastCrossingDistance(0);
							 }
							 else{
								car.setNextCrossingDistance(0);
								car.setLastCrossingDistance(0); 
							 }
								
							
							 System.out.println("汽车的速度:"+car.getRate());
							 System.out.println("汽车距上一路口距离:"+car.getLastCrossingDistance());
							 System.out.println("汽车距下一路口距离:"+car.getNextCrossingDistance());
							 if(car.getNexCrossing()!=null)
							 System.out.println("下一路口:"+car.getNexCrossing().getCrossingName());
						 
						 }
						 else{
						 if(remainTime>cros.getSafeDistance()/rate)
						 {
							 //更新下一路口 
							 if(car.getNextCrossingDistance()==0.0)
							 {
								 Crossing c = FindNextCross(listCorssing, cros);
								 
								 car.setNexCrossing(c); 
								 if (c!=null)
								 {
								 	car.setNextCrossingDistance(c.getLastDistance());
								 	car.setLastCrossingDistance(0);
								 }
								 else{
									car.setNextCrossingDistance(0);
									car.setLastCrossingDistance(0); 
								 }
								 
							 }
							 else
							 {
								 float  crossDistance = cros.getLastDistance();
								 if((lastdistance+rate)>crossDistance)
								 {
									 car.setLastCrossingDistance(lastdistance+rate-crossDistance);
									 
									 Crossing c = FindNextCross(listCorssing, cros);
									 
									 car.setNexCrossing(c);
									 if (c!=null)
									 {
										car.setNextCrossingDistance(cros.getLastDistance()-(lastdistance+rate-crossDistance));
									 }
									 else{
										car.setNextCrossingDistance(0);
										car.setLastCrossingDistance(0); 
									 }
									
									 								 }
								 else
								 {
									 car.setLastCrossingDistance(lastdistance+rate);
									 car.setNextCrossingDistance(nextdistance-rate);
								 }
								 
								 
								 
							 }
							 
								 
							 
//							 System.out.println("汽车的速度:"+car.getRate());
//							 System.out.println("汽车距上一路口距离:"+car.getLastCrossingDistance());		
//							 System.out.println("汽车距下一路口距离:"+car.getNextCrossingDistance());
//							 System.out.println("下一路口:"+car.getNexCrossing().getCrossingName());
							 
						 }
					 }
					 }
						
					
				 	}

        n_car = car;
		return car;
		 
	 }


}
