package com.smp.userGroup.domain;

/**
 * PubActorandmodule entity. @author MyEclipse Persistence Tools
 */

public class PubActorandmodule implements java.io.Serializable {

	// Fields

	private PubActorandmoduleId id;

	// Constructors

	/** default constructor */
	public PubActorandmodule() {
	}

	/** full constructor */
	public PubActorandmodule(PubActorandmoduleId id) {
		this.id = id;
	}

	// Property accessors

	public PubActorandmoduleId getId() {
		return this.id;
	}

	public void setId(PubActorandmoduleId id) {
		this.id = id;
	}

}