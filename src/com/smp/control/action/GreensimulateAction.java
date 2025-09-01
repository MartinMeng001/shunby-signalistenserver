package com.smp.control.action;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import org.apache.struts2.interceptor.ServletRequestAware;
import org.apache.struts2.ServletActionContext;

import com.alibaba.fastjson.JSONObject;
import com.smp.base.BaseAction;
import com.smp.sysSet.serviceImpl.CommonService;
import com.smp.sysSet.serviceImpl.SignalPhaseService;
import com.smp.control.domain.CrossSignalControl;
import com.smp.control.domain.NewCar;
import com.smp.control.domain.NewChannel;
import com.smp.control.domain.NewPhase;
import com.smp.sysSet.serviceImpl.CoordinationLineService;
import com.smp.sysSet.domain.Coordinationline;

public class GreensimulateAction  extends BaseAction implements ServletRequestAware  {
	private static final long serialVersionUID = -2935007868903382201L;
	private HttpServletRequest request;


	private SignalPhaseService SignalPhaseService = new SignalPhaseService();
	private CoordinationLineService CoordinationLineService = new CoordinationLineService();
	private Coordinationline coordinationline = new Coordinationline();	
	private static List<CrossSignalControl> staticlinesignallist = new ArrayList();
	private static List<CrossSignalControl> consistlinesignallist = new ArrayList();
	private static List<NewCar> staticcarlist = new  ArrayList();
	private static String flag="1";
	private static float maxspeed =0;
	private static int firstbeginsecond = 0;//第一个信号机在设置的第一个相位开始运行，此处记录该相位距离协调相位的时间秒数
	public static List<NewCar> getStaticcarlist() {
		return staticcarlist;
	}

	public static void setStaticcarlist(List<NewCar> staticcarlist) {
		GreensimulateAction.staticcarlist = staticcarlist;
	}

	public static List<CrossSignalControl> getStaticlinesignallist() {
		return staticlinesignallist;
	}

	public static void setStaticlinesignallist(
			List<CrossSignalControl> staticlinesignallist) {
		GreensimulateAction.staticlinesignallist = staticlinesignallist;
	}

	@SuppressWarnings("unchecked")
	private List<NewChannel> GetChannelFromLight(String nlight,String elight,String slight,String wlight) throws Exception{
		List<NewChannel> channellist = new ArrayList(); 
		String light = nlight;
		String Dir = "1";		
		if (light.charAt(0) == '1'){			
			//1：直行；2：左转；3：右转；4：行人；5：非机动车；6：掉头；
			channellist.add(new NewChannel(Dir,"6"));
		}
		if (light.charAt(1) == '1'){			
			channellist.add(new NewChannel(Dir,"2"));
		}
		if (light.charAt(2) == '1'){			
			channellist.add(new NewChannel(Dir,"1"));
		}
		if (light.charAt(3) == '1'){			
			channellist.add(new NewChannel(Dir,"4"));
		}
		if (light.charAt(4) == '1'){			
			channellist.add(new NewChannel(Dir,"5"));
		}
		if (light.charAt(5) == '1'){			
			channellist.add(new NewChannel(Dir,"3"));
		}
		light = elight;
		Dir = "4";		
		if (light.charAt(0) == '1'){			
			channellist.add(new NewChannel(Dir,"6"));
		}
		if (light.charAt(1) == '1'){			
			channellist.add(new NewChannel(Dir,"2"));
		}
		if (light.charAt(2) == '1'){			
			channellist.add(new NewChannel(Dir,"1"));
		}
		if (light.charAt(3) == '1'){			
			channellist.add(new NewChannel(Dir,"4"));
		}
		if (light.charAt(4) == '1'){			
			channellist.add(new NewChannel(Dir,"5"));
		}
		if (light.charAt(5) == '1'){			
			channellist.add(new NewChannel(Dir,"3"));
		}
		light = slight;
		Dir = "7";		
		if (light.charAt(0) == '1'){			
			channellist.add(new NewChannel(Dir,"6"));
		}
		if (light.charAt(1) == '1'){			
			channellist.add(new NewChannel(Dir,"2"));
		}
		if (light.charAt(2) == '1'){			
			channellist.add(new NewChannel(Dir,"1"));
		}
		if (light.charAt(3) == '1'){			
			channellist.add(new NewChannel(Dir,"4"));
		}
		if (light.charAt(4) == '1'){			
			channellist.add(new NewChannel(Dir,"5"));
		}
		if (light.charAt(5) == '1'){			
			channellist.add(new NewChannel(Dir,"3"));
		}
		light = wlight;
		Dir = "A";		
		if (light.charAt(0) == '1'){			
			channellist.add(new NewChannel(Dir,"6"));
		}
		if (light.charAt(1) == '1'){			
			channellist.add(new NewChannel(Dir,"2"));
		}
		if (light.charAt(2) == '1'){			
			channellist.add(new NewChannel(Dir,"1"));
		}
		if (light.charAt(3) == '1'){			
			channellist.add(new NewChannel(Dir,"4"));
		}
		if (light.charAt(4) == '1'){			
			channellist.add(new NewChannel(Dir,"5"));
		}
		if (light.charAt(5) == '1'){			
			channellist.add(new NewChannel(Dir,"3"));
		}
	    return channellist;
	}
	
	private List<NewChannel> GetChannelLight(int sigid) throws Exception{
		List<NewChannel> channellist = new ArrayList(); 
	
		String lightsql ="";
		lightsql+=" select a.direction, a.lights ";
		lightsql+=" from signallights a ";
		lightsql+=" where a.sigid= ? and a.available=1 ";
		lightsql+=" order by a.seq asc ";
		
		List<Object> lightparams = new ArrayList();			
		lightparams.add(sigid);
		List<Object[]>  lightinfo = new CommonService().execSQLQuery(lightsql, lightparams);
		for (int index = 0; index < lightinfo.size(); index++) {	
			Object[] obj= lightinfo.get(index);
			channellist.add(new NewChannel(String.valueOf(obj[0]),String.valueOf(obj[1])));
		}
		return channellist;
	}
	
	private List<NewPhase> GetPhase(int schemeid, NewChannel inchannel, NewChannel outchannel) throws Exception{
		List<NewPhase> phaselist = new ArrayList(); 
	
		String schemesql ="";
		schemesql+=" select (b.greentime+ b.greenflashtime) as greentime, b.yellowtime, b.allredtime, b.iscoor, b.coortime ";
		schemesql+="  ,b.nlight, b.elight, b.slight, b.wlight ";
		schemesql+=" from signalscheme a ";
		schemesql+=" join signalstagetable b on a.schemeid = b.schemeid ";
		schemesql+=" where a.schemeid= ? ";
		schemesql+=" order by b.seq asc ";
		
		List<Object> schemeparams = new ArrayList();			
		schemeparams.add(schemeid);
		List<Object[]>  schemeinfo = new CommonService().execSQLQuery(schemesql, schemeparams);
		for (int index = 0; index < schemeinfo.size(); index++) {	
			Object[] sobj= schemeinfo.get(index);
			NewPhase tmpphase = new NewPhase();
			tmpphase.setSeq(index);
			tmpphase.setGreensecond(Integer.valueOf(String.valueOf(sobj[0])));
			tmpphase.setYellowsecond(Integer.valueOf(String.valueOf(sobj[1])));
			tmpphase.setRedsecond(Integer.valueOf(String.valueOf(sobj[2])));
			tmpphase.setIscoor(String.valueOf(sobj[3]).equals("1")?true:false);				
			tmpphase.setCoorsecond(tmpphase.getIscoor()?Integer.valueOf(String.valueOf(sobj[4])):0);
			tmpphase.setPhasesecond(tmpphase.getGreensecond()+tmpphase.getYellowsecond()+tmpphase.getRedsecond());
			tmpphase.setChanllist(GetChannelFromLight(String.valueOf(sobj[5])
				,String.valueOf(sobj[6])
				,String.valueOf(sobj[7])
				,String.valueOf(sobj[8])));
			tmpphase.setIsgreenpass((tmpphase.getChanllist().indexOf(inchannel)> -1)?true:false);//该相位是否允许正向通过
			tmpphase.setIsreturngreenpass((tmpphase.getChanllist().indexOf(outchannel)> -1)?true:false);//该相位是否允许反向通过
			phaselist.add(tmpphase);
		}
		return phaselist;
	}
	
	private boolean[] HasGreenpassPhase(List<NewPhase> phaselist) throws Exception{
		boolean[] rtn = new boolean[2];
		rtn[0]=false;
		rtn[1]=false;
		for(int i=0;i<phaselist.size();i++){
			if (phaselist.get(i).getIsgreenpass()==true){
				rtn[0]=true;
				break;
			}
		}
		for(int i=0;i<phaselist.size();i++){
			if (phaselist.get(i).getIsreturngreenpass()==true){
				rtn[1]=true;
				break;
			}
		}
		return rtn;
	}
	
	private int GetPhasecycle(List<NewPhase> phaselist) throws Exception{
		int rtn = 0;
		for(int i=0;i<phaselist.size();i++){
			rtn = rtn + phaselist.get(i).getPhasesecond();
			
		}
	
		return rtn;
	}
	
	@SuppressWarnings("unchecked")
	public String PrepareSimulate() throws Exception{
	//根据传入的干线ID， 速度， 准备仿真参数
		
		Integer lineid = Integer.valueOf(ServletActionContext.getRequest().getParameter("lineid"));
		Double speed = Double.valueOf(ServletActionContext.getRequest().getParameter("speed"));
		maxspeed = Float.valueOf(ServletActionContext.getRequest().getParameter("adjustspeed"));
		//maxspeed = Float.valueOf(ServletActionContext.getRequest().getParameter("speed"));
			
		String sql="";
		sql+=" select indirection, inlight, outdirection, outlight, tonextcrosslength, sigid, schemeid, ";
		sql+=" name, shape, returnspeed ";
		sql+=" from(";
		sql+=" select t.indirection, t.inlight, t.outdirection, t.outlight, t.tonextcrosslength, d.sigid, e.schemeid,";
		sql+="         f.name, f.shape, t.seq, c.returnspeed, min(t.crossid) as aaa";
		sql+=" from COORDINATIONCORSS t ";
		sql+=" join COORDINATIONPERIOD b on t.cid=b.cid ";
		sql+=" join COORDINATIONPERIODCONTROL c on b.itemid = c.itemid ";
		sql+=" join signal d on c.sigid=d.sigid and t.crossid = d.crossid ";
		sql+=" join signalscheme e on e.controlmode='4' and e.sigid = d.sigid and e.writecode = c.schemeno ";
		sql+=" join bas_cross f on t.crossid = f.crossid ";
		sql+=" where t.cid = ? and b.speed=? ";
		sql+=" group by t.indirection, t.inlight, t.outdirection, t.outlight, t.tonextcrosslength, d.sigid, e.schemeid, ";
		sql+=" f.name, f.shape,t.seq,c.returnspeed) ";
		sql+=" order by seq asc ";
		
    	//取干线路口、信号机、方案信息
		List<Object> params = new ArrayList();			
		params.add(lineid);
		params.add(speed);
		List<Object[]>  lineinfo = new CommonService().execSQLQuery(sql, params);	
		
		List<CrossSignalControl> linesignallist = new ArrayList();
		for (int i = 0; i < lineinfo.size(); i++) {	
			Object[] obj= lineinfo.get(i);
			CrossSignalControl model = new  CrossSignalControl();
			model.setSeq(i);
			model.setCrossingName(String.valueOf(obj[7]));
			model.setCrossShape(String.valueOf(obj[8]));
			model.setSigid(Integer.valueOf(String.valueOf(obj[5])));

			model.setInCrossChannel(new NewChannel(String.valueOf(obj[0]),String.valueOf(obj[1])));
			model.setOutCrossChannel(new NewChannel(String.valueOf(obj[2]),String.valueOf(obj[3])));
			
			model.setNextDistance((Float.valueOf(String.valueOf(obj[4]))));
			if (i==0){
				model.setLastDistance(0);
			}
			else{
				model.setLastDistance(linesignallist.get(i-1).getNextDistance());
			}
			model.setReturnlastDistance(model.getNextDistance());
			model.setReturnnextDistance(model.getLastDistance());
			
			model.setSafeDistance(maxspeed*1);//设置安全距离为每秒速度+1米
			model.setSpeed(Float.valueOf(String.valueOf(maxspeed))*1000/3600); //转换每小时公里为每秒米
			model.setReturnspeed(Float.valueOf(String.valueOf(obj[9]))*1000/3600);
			int sigid =Integer.valueOf(String.valueOf(obj[5])); 
			int schemeid =Integer.valueOf(String.valueOf(obj[6])); 
			model.setChannellist(GetChannelLight(sigid));
			model.setPhaselist(GetPhase(schemeid, model.getInCrossChannel(),model.getOutCrossChannel()));
			
			boolean[] greenpass= HasGreenpassPhase(model.getPhaselist()); 
			model.setIsgreenpass(greenpass[0]);
			model.setIsreturngreenpass(greenpass[1]);
			
			model.setCyclesecond(GetPhasecycle(model.getPhaselist()));
			
			linesignallist.add(model);
			
		}
		staticlinesignallist = linesignallist;
		for(int i=0; i<linesignallist.size();i++)
		{
			consistlinesignallist.add((CrossSignalControl)linesignallist.get(i).clone());
		}
		
		Map resultMap= new HashMap();
		resultMap.put("success", "ok");
	
        resultObj=new JSONObject(resultMap); 
	    //System.out.println(resultObj.toString());
	    flag="1"; //init flag value;
		return "simu";
	}
	//信号机运行
	private void oneSignalSimulate(CrossSignalControl model,int coindex) throws Exception{
		//更新信号机状态： 
		//1 当前phase、 
		//2 当前绿波相位剩余绿时、
		//3 当前是否允许正向车辆通行、
		//4 当前是否允许反向车辆运行
		NewPhase phase =new NewPhase();

		if (model.getCurPhase()==null){
			if (coindex==0){
				firstbeginsecond = 0;
				for (int i=0;i<model.getPhaselist().size();i++){				
					if (model.getPhaselist().get(i).getIscoor()!=true){
						firstbeginsecond+=model.getPhaselist().get(i).getPhasesecond();
					}else{
						break;
					}
				}	
				//对于各个信号机的开始的计算，先找到协调相位，然后根据协调相位差向前找，找到后继续向前找一个首信号机第一个相位到协调相位的秒数
			}
			
			//获取每个信号机同步运行时的起始相位
			int cyclesecond = model.getCyclesecond();
			for (int i=0;i<model.getPhaselist().size();i++){				
				if (model.getPhaselist().get(i).getIscoor()==true){
					//先找到协调相位，然后依照相位差进行计算得到开始相位
					int coorsecond = model.getPhaselist().get(i).getCoorsecond();
					//if (coorsecond==0 ||coorsecond%cyclesecond==0){
					//	phase = (NewPhase)model.getPhaselist().get(i).clone();						
					if (coindex==0){
						phase = (NewPhase)model.getPhaselist().get(0).clone();	
					}else{
						if (coorsecond>cyclesecond){
							coorsecond = coorsecond%cyclesecond;							
						}
						coorsecond = coorsecond + firstbeginsecond;//协调相位时间 + 第一个信号机开始相位到第一个信号机协调相位之间的时间
						//如果协调相位不是恰好开始，则计算获取开始相位，刷新开始相位绿时、黄时、红时
						int beforesecond=0;
						int aftersecond=0;
						boolean hasfind= false;
						//先计算原有方案协调相位前面的相位是否符合要求，倒序检查
						for (int index=i-1;index>=0;index--){
							NewPhase tmpphase = (NewPhase)model.getPhaselist().get(index).clone();
							beforesecond= beforesecond + tmpphase.getPhasesecond();
							if (beforesecond>= coorsecond){
								phase = tmpphase;
								int tmpsecond = beforesecond-coorsecond;
								if (phase.getGreensecond()> tmpsecond){
									phase.setGreensecond(phase.getGreensecond()- tmpsecond);
								}else{
									tmpsecond = tmpsecond - phase.getGreensecond();
									phase.setGreensecond(0);
									if (phase.getYellowsecond()> tmpsecond){
										phase.setYellowsecond(phase.getYellowsecond() - tmpsecond);
									}else{
										tmpsecond = tmpsecond - phase.getYellowsecond();
										phase.setYellowsecond(0);
										phase.setRedsecond(phase.getRedsecond() - tmpsecond);
									}
								}
								hasfind = true;
								break;
							}
						}//if
						//后计算原有方案协调相位后的相位，是否符合要求，倒序检查，直至协调相位
						if (hasfind==false){
							for (int index=model.getPhaselist().size()-1;index>=i;index--){						
								NewPhase tmpphase = (NewPhase)model.getPhaselist().get(index).clone();
								beforesecond= beforesecond + tmpphase.getPhasesecond();
								if (beforesecond>= coorsecond){
									phase = tmpphase;
									int tmpsecond = beforesecond-coorsecond;
									if (phase.getGreensecond()> tmpsecond){
										phase.setGreensecond(phase.getGreensecond()- tmpsecond);
									}else{
										tmpsecond = tmpsecond - phase.getGreensecond();
										phase.setGreensecond(0);
										if (phase.getYellowsecond()> tmpsecond){
											phase.setYellowsecond(phase.getYellowsecond() - tmpsecond);
										}else{
											tmpsecond = tmpsecond - phase.getYellowsecond();
											phase.setYellowsecond(0);
											phase.setRedsecond(phase.getRedsecond() - tmpsecond);
										}
									}
									hasfind = true;
									break;
								}
							}
						}//if
						
						//说明，之所以增加了下面2个处理，是考虑到增加了第一个信号机开始相位至协调相位的时间后，对比的时间可能超出周期秒数
						//如果没用完，继续向前检查
						if (hasfind==false){
						//计算原有方案协调相位之前的相位是否符合要求，倒序检查
							for (int index=i-1;index>=0;index--){
								NewPhase tmpphase = (NewPhase)model.getPhaselist().get(index).clone();
								beforesecond= beforesecond + tmpphase.getPhasesecond();
								if (beforesecond>= coorsecond){
									phase = tmpphase;
									int tmpsecond = beforesecond-coorsecond;
									if (phase.getGreensecond()> tmpsecond){
										phase.setGreensecond(phase.getGreensecond()- tmpsecond);
									}else{
										tmpsecond = tmpsecond - phase.getGreensecond();
										phase.setGreensecond(0);
										if (phase.getYellowsecond()> tmpsecond){
											phase.setYellowsecond(phase.getYellowsecond() - tmpsecond);
										}else{
											tmpsecond = tmpsecond - phase.getYellowsecond();
											phase.setYellowsecond(0);
											phase.setRedsecond(phase.getRedsecond() - tmpsecond);
										}
									}
									hasfind = true;
									break;
								}
							}
						}//if
						//后计算原有方案协调相位后的相位，是否符合要求，倒序检查，直至协调相位
						if (hasfind==false){
							for (int index=model.getPhaselist().size()-1;index>=i;index--){						
								NewPhase tmpphase = (NewPhase)model.getPhaselist().get(index).clone();
								beforesecond= beforesecond + tmpphase.getPhasesecond();
								if (beforesecond>= coorsecond){
									phase = tmpphase;
									int tmpsecond = beforesecond-coorsecond;
									if (phase.getGreensecond()> tmpsecond){
										phase.setGreensecond(phase.getGreensecond()- tmpsecond);
									}else{
										tmpsecond = tmpsecond - phase.getGreensecond();
										phase.setGreensecond(0);
										if (phase.getYellowsecond()> tmpsecond){
											phase.setYellowsecond(phase.getYellowsecond() - tmpsecond);
										}else{
											tmpsecond = tmpsecond - phase.getYellowsecond();
											phase.setYellowsecond(0);
											phase.setRedsecond(phase.getRedsecond() - tmpsecond);
										}
									}
									hasfind = true;
									break;
								}
							}
						}//if
					}
					break;//找到协调相位
				}
			}
			//设置开始相位
			model.setCurPhase(phase);
		}
		
		//运行后刷新当前相位绿时、黄时、红时，乃至切换相位
		phase = model.getCurPhase();
		if (phase.getGreensecond()>0){
			phase.setGreensecond(phase.getGreensecond()-1);
		}else{ 
			if (phase.getYellowsecond()>0){
				phase.setYellowsecond(phase.getYellowsecond()-1);
			}else{
				if (phase.getRedsecond()>0){
					phase.setRedsecond(phase.getRedsecond()-1);
				}else{
					if(phase.getSeq()==model.getPhaselist().size()-1){
						phase = (NewPhase)consistlinesignallist.get(coindex).getPhaselist().get(0).clone();//model.getPhaselist().get(0);
					}else
					{
						flag ="0";
						phase = (NewPhase)consistlinesignallist.get(coindex).getPhaselist().get(phase.getSeq()).clone();
					}
				}
			}
			
		}
		//运行后刷新绿波相位剩余绿时
		if (phase.getIsgreenpass()==true){
			model.setInterGreenTime(phase.getGreensecond());
		}else{
			model.setInterGreenTime(0);
		}
		
		//运行后刷新正向、反向是否可放行		
		//目前黄灯没有加到可通行的条件内，只判断绿灯
		model.setIscurPhasetoNextGreen(model.getIsgreenpass()==true?true:(phase.getIsgreenpass()==true?phase.getGreensecond()>0:false));
		model.setIscurPhasetoLastGreen(model.getIsreturngreenpass()==true?true:(phase.getIsreturngreenpass()==true?phase.getGreensecond()>0:false));
		
		//更新当前相位信息
		model.setCurPhase(phase);
		
	}
	private void SignalSimulate() throws Exception{
		for (int i=0;i<staticlinesignallist.size();i++){
			oneSignalSimulate(staticlinesignallist.get(i),i);
		}
	}
	
	private void oneCarSimulate(NewCar car) throws Exception{
		if (car.getNexCrossing()==null){
			//开出去的车辆不再维护
		}else{
			 float rate = car.getRate();
			 float lastdistance = car.getLastCrossingDistance();
			 float nextdistance = car.getNextCrossingDistance();
			 CrossSignalControl cros = car.getNexCrossing();
			 int crossindex = cros.getSeq();
			 
             //如果距下一路口的距离超出安全车距（），则巡航，直接按照车速更新位置[上一路口、下一路口] 
			 if(nextdistance>cros.getSafeDistance())
			 {
				 car.setLastCrossingDistance(lastdistance+rate);
				 car.setNextCrossingDistance(nextdistance-rate);
				 
				 //直接驶入下一条道路
				 if (car.getNextCrossingDistance()<=0){
					 if (crossindex==staticlinesignallist.size()-1){
							car.setNexCrossing(null);
					 }
					 else{
							car.setNexCrossing(staticlinesignallist.get(crossindex+1)); 
							car.setRate(cros.getSpeed());
							car.setLastCrossingDistance(rate - nextdistance);
							car.setNextCrossingDistance(cros.getNextDistance() -(rate - nextdistance));
					 }

				 }
			 }
			 //如果在安全车距内，必须判断是否允许通行（依据绿波放行通道是否开放：所在相位是否有剩余绿灯时间）
			 else
			 {							 
				 boolean canpass = cros.getIscurPhasetoNextGreen();						 
				 //如果是绿波放行，则计算更新车信息，否则不予计算
				 if (canpass)
				 {
					if (crossindex==staticlinesignallist.size()-1){
						car.setNexCrossing(null);
					}
					else{
						car.setNexCrossing(staticlinesignallist.get(crossindex+1)); 
						car.setRate(cros.getSpeed());
						car.setLastCrossingDistance(0);
						car.setNextCrossingDistance(cros.getNextDistance());
					}
				 }else{//如果是红灯，则车停止

					 car.setRate(0);
				 }
			 }
		}//else 维护车辆
	}
	
	private void oneReturnCarSimulate(NewCar car) throws Exception{
		if (car.getNexCrossing()==null){
			//开出去的车辆不再维护
		}else{
			 float rate = car.getRate();
			 float lastdistance = car.getLastCrossingDistance();
			 float nextdistance = car.getNextCrossingDistance();
			 CrossSignalControl cros = car.getNexCrossing();
			 int crossindex = cros.getSeq();
			 
             //如果距下一路口的距离超出安全车距（），则巡航，直接按照车速更新位置[上一路口、下一路口] 
			 if(nextdistance>cros.getSafeDistance())
			 {
				 car.setLastCrossingDistance(lastdistance+rate);
				 car.setNextCrossingDistance(nextdistance-rate);
				 
				 //直接驶入下一条道路
				 if (car.getNextCrossingDistance()<=0){
					 if (crossindex==0){
							car.setNexCrossing(null);
					 }
					 else{
							car.setNexCrossing(staticlinesignallist.get(crossindex-1)); 
							car.setRate(car.getNexCrossing().getReturnspeed());
							car.setLastCrossingDistance(rate - nextdistance);
							car.setNextCrossingDistance(car.getNexCrossing().getNextDistance() -(rate - nextdistance));
					 }

				 }
			 }
			 //如果在安全车距内，必须判断是否允许通行（依据绿波放行通道是否开放：所在相位是否有剩余绿灯时间）
			 else
			 {							 
				 boolean canpass = cros.getIsreturngreenpass();						 
				 //如果是绿波放行，则计算更新车信息，否则不予计算
				 if (canpass)
				 {
					if (crossindex==0){
						car.setNexCrossing(null);
					}
					else{
						car.setNexCrossing(staticlinesignallist.get(crossindex-1)); 
						car.setRate(car.getNexCrossing().getSpeed());
						car.setLastCrossingDistance(0);
						car.setNextCrossingDistance(car.getNexCrossing().getNextDistance());
					}
				 }else{//如果是红灯，则车停止

					 car.setRate(0);
				 }
			 }
		}//else 维护车辆
	}
	
	private void CarSimulate() throws Exception{
		//每一个周期产生运行的车辆,每次产生正反向两辆车
		NewPhase  phase=null;
		boolean isequalsofperiod=false;
		if(flag.equals("1")){
			  phase = staticlinesignallist.get(0).getCurPhase();
			  isequalsofperiod= phase.getGreensecond()+phase.getYellowsecond()+phase.getRedsecond()==phase.getPhasesecond()-1;
		}else
		{
			 
			  phase = staticlinesignallist.get(0).getCurPhase();
			  //System.out.println(phase.getSeq());
			  isequalsofperiod = phase.getGreensecond()+phase.getYellowsecond()+phase.getRedsecond()==phase.getPhasesecond();
		}
		if (phase.getIscoor()==true && isequalsofperiod){
			NewCar car = new NewCar();
			car.setId(staticcarlist.size());
			car.setIsreturn(false);
			car.setRate(staticlinesignallist.get(0).getSpeed());
			car.setLastCrossingDistance(0);
			car.setNextCrossingDistance(staticlinesignallist.get(0).getNextDistance());
			car.setNexCrossing(staticlinesignallist.get(1));
			staticcarlist.add(car);
			
			NewCar rcar = new NewCar();
			rcar.setId(staticcarlist.size());
			rcar.setIsreturn(true);
			rcar.setRate(staticlinesignallist.get(staticlinesignallist.size()-1).getReturnspeed());
			rcar.setLastCrossingDistance(0);
			rcar.setNextCrossingDistance(staticlinesignallist.get(staticlinesignallist.size()-1).getNextDistance());
			rcar.setNexCrossing(staticlinesignallist.get(staticlinesignallist.size()-1));
			staticcarlist.add(rcar);
		}
		
		for (int i=0;i<staticcarlist.size();i++){
			if (staticcarlist.get(i).getIsreturn()==false){
				oneCarSimulate(staticcarlist.get(i));
			}else{
				oneReturnCarSimulate(staticcarlist.get(i));
			}
			
		}
	}
	
	//开始
    public String StartSimulate() throws Exception {
    	SignalSimulate();
    	CarSimulate();
    			
		ArrayList<Map<String, String>> al = new ArrayList();
		for (int i=0;i<staticlinesignallist.size();i++){
			CrossSignalControl model = staticlinesignallist.get(i);
			Map m = new HashMap();
			m.put("sigid", model.getSigid());//信号机
			m.put("shape", model.getCrossShape());//路口形状
			m.put("currentLastTime", model.getInterGreenTime());//绿波相位剩余绿时
			NewPhase curphase = model.getCurPhase() ;
			if (curphase.getIsgreenpass()==true){
				String phaseStr="";
				if(curphase.getChanllist().indexOf(new NewChannel("1","1"))>-1){
					String status = "0";
					status = curphase.getRedsecond()>0?"3":status;//red
					status = curphase.getYellowsecond()>0?"2":status;//yellow
					status = curphase.getGreensecond()>0?"1":status;	//green				
					phaseStr = phaseStr + status;
				}else
				{
					phaseStr+="0";
				}
				if(curphase.getChanllist().indexOf(new NewChannel("1","2"))>-1){
					String status = "0";
					status = curphase.getRedsecond()>0?"3":status;//red
					status = curphase.getYellowsecond()>0?"2":status;//yellow
					status = curphase.getGreensecond()>0?"1":status;	//green				
					phaseStr = phaseStr + status;
				}else
				{
					phaseStr+="0";
				}
				if(curphase.getChanllist().indexOf(new NewChannel("4","1"))>-1){
					String status = "0";
					status = curphase.getRedsecond()>0?"3":status;//red
					status = curphase.getYellowsecond()>0?"2":status;//yellow
					status = curphase.getGreensecond()>0?"1":status;	//green				
					phaseStr = phaseStr + status;
				}else
				{
					phaseStr+="0";
				}
				if(curphase.getChanllist().indexOf(new NewChannel("4","2"))>-1){
					String status = "0";
					status = curphase.getRedsecond()>0?"3":status;//red
					status = curphase.getYellowsecond()>0?"2":status;//yellow
					status = curphase.getGreensecond()>0?"1":status;	//green				
					phaseStr = phaseStr + status;
				}else
				{
					phaseStr+="0";
				}
				if(curphase.getChanllist().indexOf(new NewChannel("7","1"))>-1){
					String status = "0";
					status = curphase.getRedsecond()>0?"3":status;//red
					status = curphase.getYellowsecond()>0?"2":status;//yellow
					status = curphase.getGreensecond()>0?"1":status;	//green				
					phaseStr = phaseStr + status;
				}else
				{
					phaseStr+="0";
				}
				if(curphase.getChanllist().indexOf(new NewChannel("7","2"))>-1){
					String status = "0";
					status = curphase.getRedsecond()>0?"3":status;//red
					status = curphase.getYellowsecond()>0?"2":status;//yellow
					status = curphase.getGreensecond()>0?"1":status;	//green				
					phaseStr = phaseStr + status;
				}else
				{
					phaseStr+="0";
				}
				if(curphase.getChanllist().indexOf(new NewChannel("A","1"))>-1){
					String status = "0";
					status = curphase.getRedsecond()>0?"3":status;//red
					status = curphase.getYellowsecond()>0?"2":status;//yellow
					status = curphase.getGreensecond()>0?"1":status;	//green				
					phaseStr = phaseStr + status;
				}else
				{
					phaseStr+="0";
				}
				if(curphase.getChanllist().indexOf(new NewChannel("A","2"))>-1){
					String status = "0";
					status = curphase.getRedsecond()>0?"3":status;//red
					status = curphase.getYellowsecond()>0?"2":status;//yellow
					status = curphase.getGreensecond()>0?"1":status;	//green				
					phaseStr = phaseStr + status;
				}else
				{
					phaseStr+="0";
				}
				m.put("CurrentPhase",phaseStr);//状态，8位分别表示北、东、 南、西的直行、左转
			}else
				 m.put("CurrentPhase","00000000");//
			al.add(m);
		}
		
		ArrayList<Map<String, String>> a2 = new ArrayList();
		for (int i=0;i<staticcarlist.size();i++){
	    	//if (staticcarlist.get(i).getNexCrossing()!=null){
	    		Map map = new HashMap();
	    		map.put("carid", staticcarlist.get(i).getId());
				map.put("rate", staticcarlist.get(i).getRate());
				map.put("nextCrossingDistance", staticcarlist.get(i).getNextCrossingDistance());
				map.put("lastCrossingDistance", staticcarlist.get(i).getLastCrossingDistance());
				map.put("nextCrossing", staticcarlist.get(i).getNexCrossing()==null?"":staticcarlist.get(i).getNexCrossing().getSigid());
				map.put("isreturn", staticcarlist.get(i).getIsreturn());
				a2.add(map);
	    	//}			
		}

		
		Map resultMap= new HashMap();
		resultMap.put("car", a2);
		resultMap.put("phase", al);
		
        resultObj=new JSONObject(resultMap); 
	    //System.out.println(resultObj.toString());
	    
	    return "simu";
	}
    //暂停
    public String RefreshSimulateState()  throws Exception{
    	return "simu";
	}	
    
    //停止
	public String StopSimulate()  throws Exception{
		for (int i=0;i<staticlinesignallist.size();i++){
			staticlinesignallist.get(i).setCurPhase(null);
		}
		staticcarlist.clear();
		
		Map resultMap= new HashMap();
		resultMap.put("success", "ok");
	
        resultObj=new JSONObject(resultMap); 
	    //System.out.println(resultObj.toString());
	    
	    return "simu";
	}
	


	public void setServletRequest(HttpServletRequest arg0) {
		 this.request = arg0;

	}
}

