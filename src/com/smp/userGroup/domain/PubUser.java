package com.smp.userGroup.domain;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

/**
 * PubUser entity. @author MyEclipse Persistence Tools
 */

public class PubUser implements java.io.Serializable {

	// Fields

	private int id;
	private String loginname;
	private String pwd;
	private String orgname;
	private String empname;
	private String contactdetail;
	private String isactive;
	private String remark;
	private Set pubUserandactors = new HashSet(0);

	// Constructors

	/** default constructor */
	public PubUser() {
	}

	/** minimal constructor */
	public PubUser(int id, String loginname, String pwd, String isactive) {
		this.id = id;
		this.loginname = loginname;
		this.pwd = pwd;
		this.isactive = isactive;
	}

	/** full constructor */
	public PubUser(int id, String loginname, String pwd, String orgname,
			String empname, String contactdetail, String isactive,
			String remark, Set pubUserandactors) {
		this.id = id;
		this.loginname = loginname;
		this.pwd = pwd;
		this.orgname = orgname;
		this.empname = empname;
		this.contactdetail = contactdetail;
		this.isactive = isactive;
		this.remark = remark;
		this.pubUserandactors = pubUserandactors;
	}

	// Property accessors

	public int getId() {
		return this.id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getLoginname() {
		return this.loginname;
	}

	public void setLoginname(String loginname) {
		this.loginname = loginname;
	}

	public String getPwd() {
		return this.pwd;
	}

	public void setPwd(String pwd) {
		this.pwd = pwd;
	}

	public String getOrgname() {
		return this.orgname;
	}

	public void setOrgname(String orgname) {
		this.orgname = orgname;
	}

	public String getEmpname() {
		return this.empname;
	}

	public void setEmpname(String empname) {
		this.empname = empname;
	}

	public String getContactdetail() {
		return this.contactdetail;
	}

	public void setContactdetail(String contactdetail) {
		this.contactdetail = contactdetail;
	}

	public String getIsactive() {
		return this.isactive;
	}

	public void setIsactive(String isactive) {
		this.isactive = isactive;
	}

	public String getRemark() {
		return this.remark;
	}

	public void setRemark(String remark) {
		this.remark = remark;
	}

	public Set getPubUserandactors() {
		return this.pubUserandactors;
	}

	public void setPubUserandactors(Set pubUserandactors) {
		this.pubUserandactors = pubUserandactors;
	}

}