package com.smp.userGroup.domain;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

/**
 * SysModule entity. @author MyEclipse Persistence Tools
 */

public class SysModule implements java.io.Serializable {

	// Fields

	private int moduleId;
	private SysModule sysModule;
	private String modulename;
	private String moduleno;
	private BigDecimal seq;
	private String needright;
	private Set sysModules = new HashSet(0);
	private Set pubActorandmodules = new HashSet(0);

	// Constructors

	/** default constructor */
	public SysModule() {
	}

	/** minimal constructor */
	public SysModule(int moduleId, String modulename, BigDecimal seq,
			String needright) {
		this.moduleId = moduleId;
		this.modulename = modulename;
		this.seq = seq;
		this.needright = needright;
	}

	/** full constructor */
	public SysModule(int moduleId, SysModule sysModule,
			String modulename, String moduleno, BigDecimal seq,
			String needright, Set sysModules, Set pubActorandmodules) {
		this.moduleId = moduleId;
		this.sysModule = sysModule;
		this.modulename = modulename;
		this.moduleno = moduleno;
		this.seq = seq;
		this.needright = needright;
		this.sysModules = sysModules;
		this.pubActorandmodules = pubActorandmodules;
	}

	// Property accessors

	public int getModuleId() {
		return this.moduleId;
	}

	public void setModuleId(int moduleId) {
		this.moduleId = moduleId;
	}

	public SysModule getSysModule() {
		return this.sysModule;
	}

	public void setSysModule(SysModule sysModule) {
		this.sysModule = sysModule;
	}

	public String getModulename() {
		return this.modulename;
	}

	public void setModulename(String modulename) {
		this.modulename = modulename;
	}

	public String getModuleno() {
		return this.moduleno;
	}

	public void setModuleno(String moduleno) {
		this.moduleno = moduleno;
	}

	public BigDecimal getSeq() {
		return this.seq;
	}

	public void setSeq(BigDecimal seq) {
		this.seq = seq;
	}

	public String getNeedright() {
		return this.needright;
	}

	public void setNeedright(String needright) {
		this.needright = needright;
	}

	public Set getSysModules() {
		return this.sysModules;
	}

	public void setSysModules(Set sysModules) {
		this.sysModules = sysModules;
	}

	public Set getPubActorandmodules() {
		return this.pubActorandmodules;
	}

	public void setPubActorandmodules(Set pubActorandmodules) {
		this.pubActorandmodules = pubActorandmodules;
	}

}