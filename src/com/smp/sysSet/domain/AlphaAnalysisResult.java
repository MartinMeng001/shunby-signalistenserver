package com.smp.sysSet.domain;

import java.io.Serializable;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;

public class AlphaAnalysisResult implements Serializable {
	private long resultId;
	private Date	startTime;
	private Date	endTime;
	private Integer guardLineId;
	private Integer stopNums;
	private String  resultInfo;
	private Set AlphaAnalysisResultitems = new HashSet(0);
	public AlphaAnalysisResult(long resultId, Date startTime, Date endTime, Integer guardLineId, Integer stopNums, String resultInfo) {
		this.resultId = resultId;
		this.startTime = startTime;
		this.endTime = endTime;
		this.guardLineId = guardLineId;
		this.stopNums = stopNums;
		this.resultInfo = resultInfo;
	}
	public AlphaAnalysisResult() {
		
	}
	public long getResultId() {
		return resultId;
	}
	public Set getAlphaAnalysisResultitems() {
		return AlphaAnalysisResultitems;
	}
	public void setAlphaAnalysisResultitems(Set alphaAnalysisResultitems) {
		AlphaAnalysisResultitems = alphaAnalysisResultitems;
	}
	public void setResultId(long resultId) {
		this.resultId = resultId;
	}
	public Date getStartTime() {
		return startTime;
	}
	public void setStartTime(Date startTime) {
		this.startTime = startTime;
	}
	public Date getEndTime() {
		return endTime;
	}
	public void setEndTime(Date endTime) {
		this.endTime = endTime;
	}
	public Integer getGuardLineId() {
		return guardLineId;
	}
	public void setGuardLineId(Integer guardLineId) {
		this.guardLineId = guardLineId;
	}
	public Integer getStopNums() {
		return stopNums;
	}
	public void setStopNums(Integer stopNums) {
		this.stopNums = stopNums;
	}
	public String getResultInfo() {
		return resultInfo;
	}
	public void setResultInfo(String resultInfo) {
		this.resultInfo = resultInfo;
	}
}
