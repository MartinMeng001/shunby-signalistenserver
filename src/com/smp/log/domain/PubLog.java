

package com.smp.log.domain;

import java.util.Date;

/**
 * PubLog entity. @author MyEclipse Persistence Tools
 */

public class PubLog implements java.io.Serializable {

	// Fields

	private Integer id;
	private String eventtype;
	private Date eventtime;
	private Integer eventid;
	private Integer eventuserid;
	private String userip;
	private String eventdetail;
	private String eventsource;
	private Integer businessno;

	// Constructors

	/** default constructor */
	public PubLog() {
	}

	/** minimal constructor */
	public PubLog(String eventtype, Date eventtime, Integer eventid,
			String userip) {
		this.eventtype = eventtype;
		this.eventtime = eventtime;
		this.eventid = eventid;
		this.userip = userip;
	}

	/** full constructor */
	public PubLog(String eventtype, Date eventtime, Integer eventid,
			Integer eventuserid, String userip, String eventdetail,
			String eventsource, Integer businessno) {
		this.eventtype = eventtype;
		this.eventtime = eventtime;
		this.eventid = eventid;
		this.eventuserid = eventuserid;
		this.userip = userip;
		this.eventdetail = eventdetail;
		this.eventsource = eventsource;
		this.businessno = businessno;
	}
	
	public PubLog(String eventtype,Integer eventid, Date eventtime, 
			Integer eventuserid, String userip) {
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

	public Integer getId() {
		return this.id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getEventtype() {
		return this.eventtype;
	}

	public void setEventtype(String eventtype) {
		this.eventtype = eventtype;
	}

	public Date getEventtime() {
		return this.eventtime;
	}

	public void setEventtime(Date eventtime) {
		this.eventtime = eventtime;
	}

	public Integer getEventid() {
		return this.eventid;
	}

	public void setEventid(Integer eventid) {
		this.eventid = eventid;
	}

	public Integer getEventuserid() {
		return this.eventuserid;
	}

	public void setEventuserid(Integer eventuserid) {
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

	public Integer getBusinessno() {
		return this.businessno;
	}

	public void setBusinessno(Integer businessno) {
		this.businessno = businessno;
	}

}