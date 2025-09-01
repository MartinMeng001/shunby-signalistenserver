package com.smp.sysSet.domain;

import java.io.Serializable;
import java.util.Date;

public class AlphaGuardLineCrosses implements Serializable {
	private long id;
	private long guardLineSeqId;
	private long crossid;
	private long seq;
	private String guardDirections;
	private String toGuardDirections;
	private Date planningtime;
	private String result;
	private Date runningtime;
	public AlphaGuardLineCrosses() {
		
	}
	public AlphaGuardLineCrosses(long id, long guardlineseqid, long crossid, long seq, String guarddirections, Date planningtime, String result, Date runningtime) {
		this.id = id;
		this.guardLineSeqId = guardlineseqid;
		this.crossid = crossid;
		this.seq = seq;
		this.guardDirections = guarddirections;
		this.planningtime = planningtime;
		this.result = result;
		this.runningtime = runningtime;
	}
	public AlphaGuardLineCrosses(long id, long guardlineseqid, long crossid, long seq, String guarddirections, String toguarddirections, Date planningtime, String result, Date runningtime) {
		this.id = id;
		this.guardLineSeqId = guardlineseqid;
		this.crossid = crossid;
		this.seq = seq;
		this.guardDirections = guarddirections;
		this.toGuardDirections = toguarddirections;
		this.planningtime = planningtime;
		this.result = result;
		this.runningtime = runningtime;
	}
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public long getGuardLineSeqId() {
		return guardLineSeqId;
	}
	public void setGuardLineSeqId(long guardLineSeqId) {
		this.guardLineSeqId = guardLineSeqId;
	}
	public long getCrossid() {
		return crossid;
	}
	public void setCrossid(long crossid) {
		this.crossid = crossid;
	}
	public long getSeq() {
		return seq;
	}
	public void setSeq(long seq) {
		this.seq = seq;
	}
	public String getGuardDirections() {
		return guardDirections;
	}
	public void setGuardDirections(String guardDirections) {
		this.guardDirections = guardDirections;
	}
	public String getToGuardDirections() {
		return toGuardDirections;
	}
	public void setToGuardDirections(String toGuardDirections) {
		this.toGuardDirections = toGuardDirections;
	}
	public Date getPlanningtime() {
		return planningtime;
	}
	public void setPlanningtime(Date planningtime) {
		this.planningtime = planningtime;
	}
	public String getResult() {
		return result;
	}
	public void setResult(String result) {
		this.result = result;
	}
	public Date getRunningtime() {
		return runningtime;
	}
	public void setRunningtime(Date runningtime) {
		this.runningtime = runningtime;
	}
	
}
