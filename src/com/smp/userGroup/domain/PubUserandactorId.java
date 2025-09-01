package com.smp.userGroup.domain;

/**
 * PubUserandactorId entity. @author MyEclipse Persistence Tools
 */

public class PubUserandactorId implements java.io.Serializable {

	// Fields

	private PubUser pubUser;
	private PubActor pubActor;

	// Constructors

	/** default constructor */
	public PubUserandactorId() {
	}

	/** full constructor */
	public PubUserandactorId(PubUser pubUser, PubActor pubActor) {
		this.pubUser = pubUser;
		this.pubActor = pubActor;
	}

	// Property accessors

	public PubUser getPubUser() {
		return this.pubUser;
	}

	public void setPubUser(PubUser pubUser) {
		this.pubUser = pubUser;
	}

	public PubActor getPubActor() {
		return this.pubActor;
	}

	public void setPubActor(PubActor pubActor) {
		this.pubActor = pubActor;
	}

	public boolean equals(Object other) {
		if ((this == other))
			return true;
		if ((other == null))
			return false;
		if (!(other instanceof PubUserandactorId))
			return false;
		PubUserandactorId castOther = (PubUserandactorId) other;

		return ((this.getPubUser() == castOther.getPubUser()) || (this
				.getPubUser() != null
				&& castOther.getPubUser() != null && this.getPubUser().equals(
				castOther.getPubUser())))
				&& ((this.getPubActor() == castOther.getPubActor()) || (this
						.getPubActor() != null
						&& castOther.getPubActor() != null && this
						.getPubActor().equals(castOther.getPubActor())));
	}

	public int hashCode() {
		int result = 17;

		result = 37 * result
				+ (getPubUser() == null ? 0 : this.getPubUser().hashCode());
		result = 37 * result
				+ (getPubActor() == null ? 0 : this.getPubActor().hashCode());
		return result;
	}

}