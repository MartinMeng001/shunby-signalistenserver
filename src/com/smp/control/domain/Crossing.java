package com.smp.control.domain;

import java.util.List;

public class Crossing {
	private int seq;//有序
	private String crossingName;//路口名
	private float lastDistance;//距上一路口距离
	private float safeDistance;//安全距离
	private String crossShape;//路口形状
	private List<Channel> lchannel;//通道表、
	private List<Phase> lphase;//相位表
	private Phase curPhase;//当前相位
	private float returnspeed; //反方向至此的速度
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
	private int interGreenTime;//当前剩余绿灯时间
	
	public Phase getCurPhase() {
		return curPhase;
	}
	public void setCurPhase(Phase curPhase) {
		this.curPhase = curPhase;
	}
	
	
	
	public List<Channel> getLchannel() {
		return lchannel;
	}
	public String getCrossShape() {
		return crossShape;
	}
	public void setCrossShape(String crossShape) {
		this.crossShape = crossShape;
	}
	public void setLchannel(List<Channel> lchannel) {
		this.lchannel = lchannel;
	}
	public List<Phase> getLphase() {
		return lphase;
	}
	public void setLphase(List<Phase> lphase) {
		this.lphase = lphase;
	}
	public int getSeq() {
		return seq;
	}
	public void setSeq(int seq) {
		this.seq = seq;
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
	public float getSafeDistance() {
		return safeDistance;
	}
	public void setSafeDistance(float safeDistance) {
		this.safeDistance = safeDistance;
	}
	

}
