package com.smp.userGroup.domain;

import com.smp.sysSet.domain.BasRegion;
import com.smp.userGroup.domain.PubActor;


/**
 * PubActorandareaId entity. @author MyEclipse Persistence Tools
 */

public class PubActorandareaId implements java.io.Serializable {

	// Fields

	private PubActor pubActor;
	private BasRegion basRegion;

	// Constructors

	/** default constructor */
	public PubActorandareaId() {
	}

	/** full constructor */
	public PubActorandareaId(PubActor pubActor, BasRegion basRegion) {
		this.pubActor = pubActor;
		this.basRegion = basRegion;
	}

	// Property accessors

	public PubActor getPubActor() {
		return this.pubActor;
	}

	public void setPubActor(PubActor pubActor) {
		this.pubActor = pubActor;
	}

	public BasRegion getBasRegion() {
		return this.basRegion;
	}

	public void setBasRegion(BasRegion basRegion) {
		this.basRegion = basRegion;
	}

	public boolean equals(Object other) {
		if ((this == other))
			return true;
		if ((other == null))
			return false;
		if (!(other instanceof PubActorandareaId))
			return false;
		PubActorandareaId castOther = (PubActorandareaId) other;

		return ((this.getPubActor() == castOther.getPubActor()) || (this
				.getPubActor() != null
				&& castOther.getPubActor() != null && this.getPubActor()
				.equals(castOther.getPubActor())))
				&& ((this.getBasRegion() == castOther.getBasRegion()) || (this
						.getBasRegion() != null
						&& castOther.getBasRegion() != null && this
						.getBasRegion().equals(castOther.getBasRegion())));
	}

	public int hashCode() {
		int result = 17;

		result = 37 * result
				+ (getPubActor() == null ? 0 : this.getPubActor().hashCode());
		result = 37 * result
				+ (getBasRegion() == null ? 0 : this.getBasRegion().hashCode());
		return result;
	}

}