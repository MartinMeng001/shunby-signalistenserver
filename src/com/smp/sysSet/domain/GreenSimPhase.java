package com.smp.sysSet.domain;

public class GreenSimPhase {
	
	private Integer coutDownTime;
	private Integer phaseSkipe;
	private Integer lastphaseSkipe;
	
	public GreenSimPhase(Integer phaseSkipe,Integer coutDownTime, 
			Integer lastphaseSkipe) {
		super();
		this.coutDownTime = coutDownTime;
		this.phaseSkipe = phaseSkipe;
		this.lastphaseSkipe = lastphaseSkipe;
	}
	
	public Integer getCoutDownTime() {
		return coutDownTime;
	}
	public void setCoutDownTime(Integer coutDownTime) {
		this.coutDownTime = coutDownTime;
	}
	public Integer getPhaseSkipe() {
		return phaseSkipe;
	}
	public void setPhaseSkipe(Integer phaseSkipe) {
		this.phaseSkipe = phaseSkipe;
	}
	public Integer getLastphaseSkipe() {
		return lastphaseSkipe;
	}
	public void setLastphaseSkipe(Integer lastphaseSkipe) {
		this.lastphaseSkipe = lastphaseSkipe;
	}

}
