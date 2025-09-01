package com.smp.userGroup.domain;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

/**
 * SysModuleevent entity. @author MyEclipse Persistence Tools
 */

public class SysModuleevent implements java.io.Serializable {

	// Fields

	private int eventId;
	private String event;
	private Set pubActorandmodules = new HashSet(0);

	// Constructors

	/** default constructor */
	public SysModuleevent() {
	}

	/** minimal constructor */
	public SysModuleevent(int eventId, String event) {
		this.eventId = eventId;
		this.event = event;
	}

	/** full constructor */
	public SysModuleevent(int eventId, String event,
			Set pubActorandmodules) {
		this.eventId = eventId;
		this.event = event;
		this.pubActorandmodules = pubActorandmodules;
	}

	// Property accessors

	public int getEventId() {
		return this.eventId;
	}

	public void setEventId(int eventId) {
		this.eventId = eventId;
	}

	public String getEvent() {
		return this.event;
	}

	public void setEvent(String event) {
		this.event = event;
	}

	public Set getPubActorandmodules() {
		return this.pubActorandmodules;
	}

	public void setPubActorandmodules(Set pubActorandmodules) {
		this.pubActorandmodules = pubActorandmodules;
	}

}