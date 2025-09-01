package com.smp.control.domain;

import java.util.ArrayList;
import java.util.List;

public class CrossSignalControl implements Cloneable  {

	@Override
	public Object clone() throws CloneNotSupportedException {
		CrossSignalControl o=null;    
        try    
         {    
        	o=(CrossSignalControl)super.clone();
         }    
        catch(CloneNotSupportedException e)    
         {    
             System.out.println(e.toString());    
         }   
        List<NewPhase> phaselistclone = new ArrayList();
        for(int i=0;i<phaselist.size();i++)
        {
        	phaselistclone.add((NewPhase)phaselist.get(i).clone());
        }
        o.phaselist = phaselistclone;
        return o;    
	}
	public CrossSignalControl()
	{	}
	
	private NewChannel inCrossChannel;// 路口入口通道，说明：改通道可能在信号机通道表中未设置，未设置表示可
	private NewChannel outCrossChannel;//路口出口通道
	
	private int seq;//路口顺序
	private int sigid;//路口信号机编号
	private String crossingName;//路口名
	private float lastDistance;//距上一路口距离
	private float nextDistance;//距下一路口距离
	private float returnlastDistance;//反方向距上一路口距离
	private float returnnextDistance;//反方向距下一路口距离
	
	private float safeDistance;//安全距离
	private String crossShape;//路口形状
	private float speed; //正方向速度	
	private float returnspeed; //反方向至此的速度
	
	
	private List<NewChannel> channellist; //通道表，如果表内没有正向绿波通道，则认为正向是右转，如果表内没有反向绿波通道，则认为反向是右转
	private List<NewPhase> phaselist;//相位表
	private int cyclesecond;//周期秒数

	private boolean isgreenpass;  //正向是一直放行吗
	private boolean isreturngreenpass;//反方向是一直放行吗
	
	private NewPhase curPhase;//当前相位
	private int interGreenTime;//当前正向绿波相位剩余绿灯时间
	private boolean iscurPhasetoNextGreen;//当前正向车辆放行吗；如果正向右转，则一直放行，否则正向方向相位的绿时内放行；
	private boolean iscurPhasetoLastGreen;//当前反向车辆放行吗；如果反向右转，则一直放行，否则反向方向相位的绿时内放行；
	
	public int getSeq() {
		return seq;
	}
	public void setSeq(int seq) {
		this.seq = seq;
	}
	public int getSigid() {
		return sigid;
	}
	public void setSigid(int sigid) {
		this.sigid = sigid;
	}
	public float getSpeed() {
		return speed;
	}
	public void setSpeed(float speed) {
		this.speed = speed;
	}
	public String getCrossingName() {
		return crossingName;
	}
	public void setCrossingName(String crossingName) {
		this.crossingName = crossingName;
	}
	public float getLastDistance() {
		return lastDistance;
	}
	public void setLastDistance(float lastDistance) {
		this.lastDistance = lastDistance;
	}
	public float getNextDistance() {
		return nextDistance;
	}
	public void setNextDistance(float nextDistance) {
		this.nextDistance = nextDistance;
	}
	public float getSafeDistance() {
		return safeDistance;
	}
	public void setSafeDistance(float safeDistance) {
		this.safeDistance = safeDistance;
	}
	public String getCrossShape() {
		return crossShape;
	}
	public void setCrossShape(String crossShape) {
		this.crossShape = crossShape;
	}
	public float getReturnspeed() {
		return returnspeed;
	}
	public void setReturnspeed(float returnspeed) {
		this.returnspeed = returnspeed;
	}
	public int getInterGreenTime() {
		return interGreenTime;
	}
	public void setInterGreenTime(int interGreenTime) {
		this.interGreenTime = interGreenTime;
	}
	public List<NewChannel> getChannellist() {
		return channellist;
	}
	public void setChannellist(List<NewChannel> channellist) {
		this.channellist = channellist;
	}
	public int getCyclesecond() {
		return cyclesecond;
	}
	public void setCyclesecond(int cyclesecond) {
		this.cyclesecond = cyclesecond;
	}
	public boolean getIsgreenpass() {
		return isgreenpass;
	}
	public void setIsgreenpass(boolean isgreenpass) {
		this.isgreenpass = isgreenpass;
	}
	public boolean getIsreturngreenpass() {
		return isreturngreenpass;
	}
	public void setIsreturngreenpass(boolean isreturngreenpass) {
		this.isreturngreenpass = isreturngreenpass;
	}
	public List<NewPhase> getPhaselist() {
		return phaselist;
	}
	public void setPhaselist(List<NewPhase> phaselist) {
		this.phaselist = phaselist;
	}
	public NewPhase getCurPhase() {
		return curPhase;
	}
	public void setCurPhase(NewPhase curPhase) {
		this.curPhase = curPhase;
	}
	public boolean getIscurPhasetoNextGreen() {
		return iscurPhasetoNextGreen;
	}
	public void setIscurPhasetoNextGreen(boolean iscurPhasetoNextGreen) {
		this.iscurPhasetoNextGreen = iscurPhasetoNextGreen;
	}
	public boolean getIscurPhasetoLastGreen() {
		return iscurPhasetoLastGreen;
	}
	public void setIscurPhasetoLastGreen(boolean iscurPhasetoLastGreen) {
		this.iscurPhasetoLastGreen = iscurPhasetoLastGreen;
	}
	
	public NewChannel getInCrossChannel() {
		return inCrossChannel;
	}
	public void setInCrossChannel(NewChannel inCrossChannel) {
		this.inCrossChannel = inCrossChannel;
	}
	public NewChannel getOutCrossChannel() {
		return outCrossChannel;
	}
	public void setOutCrossChannel(NewChannel outCrossChannel) {
		this.outCrossChannel = outCrossChannel;
	}
	public float getReturnlastDistance() {
		return returnlastDistance;
	}
	public void setReturnlastDistance(float returnlastDistance) {
		this.returnlastDistance = returnlastDistance;
	}
	public float getReturnnextDistance() {
		return returnnextDistance;
	}
	public void setReturnnextDistance(float returnnextDistance) {
		this.returnnextDistance = returnnextDistance;
	}
	
}
