package com.smp.userGroup.domain;

/**
 * PubActorandmoduleId entity. @author MyEclipse Persistence Tools
 */

public class PubActorandmoduleId implements java.io.Serializable {

	// Fields

	private PubActor pubActor;
	private SysModule sysModule;
	private SysModuleevent sysModuleevent;

	// Constructors

	/** default constructor */
	public PubActorandmoduleId() {
	}

	/** full constructor */
	public PubActorandmoduleId(PubActor pubActor, SysModule sysModule,
			SysModuleevent sysModuleevent) {
		this.pubActor = pubActor;
		this.sysModule = sysModule;
		this.sysModuleevent = sysModuleevent;
	}

	// Property accessors

	public PubActor getPubActor() {
		return this.pubActor;
	}

	public void setPubActor(PubActor pubActor) {
		this.pubActor = pubActor;
	}

	public SysModule getSysModule() {
		return this.sysModule;
	}

	public void setSysModule(SysModule sysModule) {
		this.sysModule = sysModule;
	}

	public SysModuleevent getSysModuleevent() {
		return this.sysModuleevent;
	}

	public void setSysModuleevent(SysModuleevent sysModuleevent) {
		this.sysModuleevent = sysModuleevent;
	}

	public boolean equals(Object other) {
		if ((this == other))
			return true;
		if ((other == null))
			return false;
		if (!(other instanceof PubActorandmoduleId))
			return false;
		PubActorandmoduleId castOther = (PubActorandmoduleId) other;

		return ((this.getPubActor() == castOther.getPubActor()) || (this
				.getPubActor() != null
				&& castOther.getPubActor() != null && this.getPubActor()
				.equals(castOther.getPubActor())))
				&& ((this.getSysModule() == castOther.getSysModule()) || (this
						.getSysModule() != null
						&& castOther.getSysModule() != null && this
						.getSysModule().equals(castOther.getSysModule())))
				&& ((this.getSysModuleevent() == castOther.getSysModuleevent()) || (this
						.getSysModuleevent() != null
						&& castOther.getSysModuleevent() != null && this
						.getSysModuleevent().equals(
								castOther.getSysModuleevent())));
	}

	public int hashCode() {
		int result = 17;

		result = 37 * result
				+ (getPubActor() == null ? 0 : this.getPubActor().hashCode());
		result = 37 * result
				+ (getSysModule() == null ? 0 : this.getSysModule().hashCode());
		result = 37
				* result
				+ (getSysModuleevent() == null ? 0 : this.getSysModuleevent()
						.hashCode());
		return result;
	}

}