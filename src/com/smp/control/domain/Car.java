package com.smp.control.domain;

public class Car {

	private float rate;//速度
	private float lastCrossingDistance;//距上一路口距离
	private float nextCrossingDistance;//距下一路口距离
	private Crossing nexCrossing;//下一个路口
	private boolean isreturn;//是否与绿波方向相反
	
	public boolean getIsreturn() {
		return isreturn;
	}
	public void setIsreturn(boolean isreturn) {
		this.isreturn = isreturn;
	}
	public float getRate() {
		return rate;
	}
	public void setRate(float rate) {
		this.rate = rate;
	}
	public float getLastCrossingDistance() {
		return lastCrossingDistance;
	}
	public void setLastCrossingDistance(float lastCrossingDistance) {
		this.lastCrossingDistance = lastCrossingDistance;
	}
	public float getNextCrossingDistance() {
		return nextCrossingDistance;
	}
	public void setNextCrossingDistance(float nextCrossingDistance) {
		this.nextCrossingDistance = nextCrossingDistance;
	}
	public Crossing getNexCrossing() {
		return nexCrossing;
	}
	public void setNexCrossing(Crossing nexCrossing) {
		this.nexCrossing = nexCrossing;
	}
	
}
