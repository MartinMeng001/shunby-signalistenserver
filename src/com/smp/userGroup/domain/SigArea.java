package com.smp.userGroup.domain;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

/**
 * SigArea entity. @author MyEclipse Persistence Tools
 */

public class SigArea implements java.io.Serializable {

	// Fields

	private int areaId;
	private String areaname;
	private String remark;
	private String isactive;
	private Set pubActorandareas = new HashSet(0);

	// Constructors

	/** default constructor */
	public SigArea() {
	}

	/** minimal constructor */
	public SigArea(int areaId, String areaname) {
		this.areaId = areaId;
		this.areaname = areaname;
	}

	/** full constructor */
	public SigArea(int areaId, String areaname, String remark,
			String isactive, Set pubActorandareas) {
		this.areaId = areaId;
		this.areaname = areaname;
		this.remark = remark;
		this.isactive = isactive;
		this.pubActorandareas = pubActorandareas;
	}

	// Property accessors

	public int getAreaId() {
		return this.areaId;
	}

	public void setAreaId(int areaId) {
		this.areaId = areaId;
	}

	public String getAreaname() {
		return this.areaname;
	}

	public void setAreaname(String areaname) {
		this.areaname = areaname;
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

	public Set getPubActorandareas() {
		return this.pubActorandareas;
	}

	public void setPubActorandareas(Set pubActorandareas) {
		this.pubActorandareas = pubActorandareas;
	}

}