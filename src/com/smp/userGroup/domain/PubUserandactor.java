package com.smp.userGroup.domain;

/**
 * PubUserandactor entity. @author MyEclipse Persistence Tools
 */

public class PubUserandactor implements java.io.Serializable {

	// Fields

	private PubUserandactorId id;

	// Constructors

	/** default constructor */
	public PubUserandactor() {
	}

	/** full constructor */
	public PubUserandactor(PubUserandactorId id) {
		this.id = id;
	}

	// Property accessors

	public PubUserandactorId getId() {
		return this.id;
	}

	public void setId(PubUserandactorId id) {
		this.id = id;
	}

}