package com.smp.userGroup.domain;

/**
 * PubActorandarea entity. @author MyEclipse Persistence Tools
 */

public class PubActorandarea implements java.io.Serializable {

	// Fields

	private PubActorandareaId id;

	// Constructors

	/** default constructor */
	public PubActorandarea() {
	}

	/** full constructor */
	public PubActorandarea(PubActorandareaId id) {
		this.id = id;
	}

	// Property accessors

	public PubActorandareaId getId() {
		return this.id;
	}

	public void setId(PubActorandareaId id) {
		this.id = id;
	}

}