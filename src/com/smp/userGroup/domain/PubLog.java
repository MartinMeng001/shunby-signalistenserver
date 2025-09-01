package com.smp.userGroup.domain;

import java.math.BigDecimal;
import java.sql.Timestamp;

/**
 * PubLog entity. @author MyEclipse Persistence Tools
 */

public class PubLog implements java.io.Serializable {

	// Fields

	private BigDecimal id;
	private String eventtype;
	private Timestamp eventtime;
	private BigDecimal eventid;
	private BigDecimal eventuserid;
	private String userip;
	private String eventdetail;
	private String eventsource;
	private BigDecimal businessno;

	// Constructors

	/** default constructor */
	public PubLog() {
	}

	/** minimal constructor */
	public PubLog(BigDecimal id, String eventtype, Timestamp eventtime,
			BigDecimal eventid, String userip) {
		this.id = id;
		this.eventtype = eventtype;
		this.eventtime = eventtime;
		this.eventid = eventid;
		this.userip = userip;
	}

	/** full constructor */
	public PubLog(BigDecimal id, String eventtype, Timestamp eventtime,
			BigDecimal eventid, BigDecimal eventuserid, String userip,
			String eventdetail, String eventsource, BigDecimal businessno) {
		this.id = id;
		this.eventtype = eventtype;
		this.eventtime = eventtime;
		this.eventid = eventid;
		this.eventuserid = eventuserid;
		this.userip = userip;
		this.eventdetail = eventdetail;
		this.eventsource = eventsource;
		this.businessno = businessno;
	}

	// Property accessors

	public BigDecimal getId() {
		return this.id;
	}

	public void setId(BigDecimal id) {
		this.id = id;
	}

	public String getEventtype() {
		return this.eventtype;
	}

	public void setEventtype(String eventtype) {
		this.eventtype = eventtype;
	}

	public Timestamp getEventtime() {
		return this.eventtime;
	}

	public void setEventtime(Timestamp eventtime) {
		this.eventtime = eventtime;
	}

	public BigDecimal getEventid() {
		return this.eventid;
	}

	public void setEventid(BigDecimal eventid) {
		this.eventid = eventid;
	}

	public BigDecimal getEventuserid() {
		return this.eventuserid;
	}

	public void setEventuserid(BigDecimal eventuserid) {
		this.eventuserid = eventuserid;
	}

	public String getUserip() {
		return this.userip;
	}

	public void setUserip(String userip) {
		this.userip = userip;
	}

	public String getEventdetail() {
		return this.eventdetail;
	}

	public void setEventdetail(String eventdetail) {
		this.eventdetail = eventdetail;
	}

	public String getEventsource() {
		return this.eventsource;
	}

	public void setEventsource(String eventsource) {
		this.eventsource = eventsource;
	}

	public BigDecimal getBusinessno() {
		return this.businessno;
	}

	public void setBusinessno(BigDecimal businessno) {
		this.businessno = businessno;
	}

}