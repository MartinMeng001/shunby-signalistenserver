package com.smp.userGroup.domain;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

/**
 * PubActor entity. @author MyEclipse Persistence Tools
 */

public class PubActor implements java.io.Serializable {

	// Fields

	private int actorId;
	private String actorname;
	private String remark;
	private String isactive;
	private Set pubActorandmodules = new HashSet(0);
	private Set pubUserandactors = new HashSet(0);
	private Set pubActorandareas = new HashSet(0);

	// Constructors

	/** default constructor */
	public PubActor() {
	}

	/** minimal constructor */
	public PubActor(int actorId, String actorname, String isactive) {
		this.actorId = actorId;
		this.actorname = actorname;
		this.isactive = isactive;
	}

	/** full constructor */
	public PubActor(int actorId, String actorname, String remark,
			String isactive, Set pubActorandmodules, Set pubUserandactors,
			Set pubActorandareas) {
		this.actorId = actorId;
		this.actorname = actorname;
		this.remark = remark;
		this.isactive = isactive;
		this.pubActorandmodules = pubActorandmodules;
		this.pubUserandactors = pubUserandactors;
		this.pubActorandareas = pubActorandareas;
	}

	// Property accessors

	public int getActorId() {
		return this.actorId;
	}

	public void setActorId(int actorId) {
		this.actorId = actorId;
	}

	public String getActorname() {
		return this.actorname;
	}

	public void setActorname(String actorname) {
		this.actorname = actorname;
	}

	public String getRemark() {
		return this.remark;
	}

	public void setRemark(String remark) {
		this.remark = remark;
	}

	public String getIsactive() {
		return this.isactive;
	}

	public void setIsactive(String isactive) {
		this.isactive = isactive;
	}

	public Set getPubActorandmodules() {
		return this.pubActorandmodules;
	}

	public void setPubActorandmodules(Set pubActorandmodules) {
		this.pubActorandmodules = pubActorandmodules;
	}

	public Set getPubUserandactors() {
		return this.pubUserandactors;
	}

	public void setPubUserandactors(Set pubUserandactors) {
		this.pubUserandactors = pubUserandactors;
	}

	public Set getPubActorandareas() {
		return this.pubActorandareas;
	}

	public void setPubActorandareas(Set pubActorandareas) {
		this.pubActorandareas = pubActorandareas;
	}

}