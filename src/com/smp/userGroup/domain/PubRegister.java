package com.smp.userGroup.domain;

import java.math.BigDecimal;
import java.sql.Timestamp;

/**
 * PubRegister entity. @author MyEclipse Persistence Tools
 */

public class PubRegister implements java.io.Serializable {

	// Fields

	private BigDecimal registerId;
	private String productname;
	private String companyname;
	private String registercode;
	private Timestamp registerdate;
	private Timestamp registercodedate;
	private String isactive;

	// Constructors

	/** default constructor */
	public PubRegister() {
	}

	/** full constructor */
	public PubRegister(BigDecimal registerId, String productname,
			String companyname, String registercode, Timestamp registerdate,
			Timestamp registercodedate, String isactive) {
		this.registerId = registerId;
		this.productname = productname;
		this.companyname = companyname;
		this.registercode = registercode;
		this.registerdate = registerdate;
		this.registercodedate = registercodedate;
		this.isactive = isactive;
	}

	// Property accessors

	public BigDecimal getRegisterId() {
		return this.registerId;
	}

	public void setRegisterId(BigDecimal registerId) {
		this.registerId = registerId;
	}

	public String getProductname() {
		return this.productname;
	}

	public void setProductname(String productname) {
		this.productname = productname;
	}

	public String getCompanyname() {
		return this.companyname;
	}

	public void setCompanyname(String companyname) {
		this.companyname = companyname;
	}

	public String getRegistercode() {
		return this.registercode;
	}

	public void setRegistercode(String registercode) {
		this.registercode = registercode;
	}

	public Timestamp getRegisterdate() {
		return this.registerdate;
	}

	public void setRegisterdate(Timestamp registerdate) {
		this.registerdate = registerdate;
	}

	public Timestamp getRegistercodedate() {
		return this.registercodedate;
	}

	public void setRegistercodedate(Timestamp registercodedate) {
		this.registercodedate = registercodedate;
	}

	public String getIsactive() {
		return this.isactive;
	}

	public void setIsactive(String isactive) {
		this.isactive = isactive;
	}

}