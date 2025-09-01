package com.smp.sysSet.domain;

import java.io.Serializable;
import java.util.Date;

public class AlphaGuardLines implements Serializable {
	private long id;
	private String guardLineName;
	private Date guardLineTime;
	private String operator;
	private String result;
	private long guardLineSeqId;

	public AlphaGuardLines() {
		
	}
	public AlphaGuardLines(long id, String guardlinename, Date guardlinetime, String operator, String result, long guardlineseqid) {
		this.id = id;
		this.guardLineName = guardlinename;
		this.guardLineTime = guardlinetime;
		this.operator = operator;
		this.result = result;
		this.guardLineSeqId = guardlineseqid;
	}
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public String getGuardLineName() {
		return guardLineName;
	}
	public void setGuardLineName(String guardLineName) {
		this.guardLineName = guardLineName;
	}
	public Date getGuardLineTime() {
		return guardLineTime;
	}
	public void setGuardLineTime(Date guardLineTime) {
		this.guardLineTime = guardLineTime;
	}
	public String getOperator() {
		return operator;
	}
	public void setOperator(String operator) {
		this.operator = operator;
	}
	public String getResult() {
		return result;
	}
	public void setResult(String result) {
		this.result = result;
	}
	public long getGuardLineSeqId() {
		return guardLineSeqId;
	}
	public void setGuardLineSeqId(long guardLineSeqId) {
		this.guardLineSeqId = guardLineSeqId;
	}

}
