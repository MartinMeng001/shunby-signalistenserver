package com.smp.sysSet.domain;

import java.io.Serializable;
import java.util.Date;

public class AlphaGuardLinesLog implements Serializable {
	private long id;
	private long guardLineId;
	private Date guardLineTime;
	private String guardLineName;
	private String operator;
	private String guardLineSeries;
	private String result;
	
	public AlphaGuardLinesLog() {
		
	}
	public AlphaGuardLinesLog(long id, long guardlineid, Date guardlinetime,
			String guardlinename, String operator, String guardlineseries, String result) {
		this.id = id;
		this.guardLineId = guardlineid;
		this.guardLineTime = guardlinetime;
		this.guardLineName = guardlinename;
		this.operator = operator;
		this.guardLineSeries = guardlineseries;
		this.result = result;
	}
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public long getGuardLineId() {
		return guardLineId;
	}
	public void setGuardLineId(long guardLineId) {
		this.guardLineId = guardLineId;
	}
	public Date getGuardLineTime() {
		return guardLineTime;
	}
	public void setGuardLineTime(Date guardLineTime) {
		this.guardLineTime = guardLineTime;
	}
	public String getGuardLineName() {
		if(guardLineName==null) return "";
		return guardLineName;
	}
	public void setGuardLineName(String guardLineName) {
		this.guardLineName = guardLineName;
	}
	public String getOperator() {
		if(operator==null) return "";
		return operator;
	}
	public void setOperator(String operator) {
		this.operator = operator;
	}
	public String getGuardLineSeries() {
		if(guardLineSeries==null) return "";
		return guardLineSeries;
	}
	public void setGuardLineSeries(String guardLineSeries) {
		this.guardLineSeries = guardLineSeries;
	}
	public String getResult() {
		if(result==null) return "";
		return result;
	}
	public void setResult(String result) {
		this.result = result;
	}
	
}
